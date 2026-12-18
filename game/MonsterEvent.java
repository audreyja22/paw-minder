package game;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.Timer;
import reminder.DeadlineReminder;
import reminder.Reminder;
import reminder.ReminderManager;

public class MonsterEvent {
   private static final int MIN_PENDING = 3;
   private static final long PENDING_AGE_HOURS = 2L;
   private static final int MAX_DAILY_SNOOZE = 2;
   private static final long TIMEOUT_MS = 1800000L;
   private final ReminderManager manager;
   private final Listener listener;
   private final Timer checkTimer;
   private final Timer abandonTimer;
   private final Map<Reminder, LocalDateTime> pendingSince = new LinkedHashMap();
   private boolean active = false;
   private int monsterHp = 0;
   private List<Reminder> battleQuests = new ArrayList();
   private int currentQuestIndex = 0;
   private LocalDate lastMonsterDate = null;
   private LocalDate snoozeDate = null;
   private int dailySnoozes = 0;
   private long postponeUntil = 0L;

   public MonsterEvent(ReminderManager manager, Listener listener) {
      this.manager = manager;
      this.listener = listener;
      this.checkTimer = new Timer(300000, (e) -> this.check());
      this.abandonTimer = new Timer(1800000, (e) -> this.onAbandonTimeout());
      this.abandonTimer.setRepeats(false);
   }

   public void start() {
      this.checkTimer.start();
   }

   public void stop() {
      this.checkTimer.stop();
      this.abandonTimer.stop();
   }

   public boolean isActive() {
      return this.active;
   }

   public int getMonsterHp() {
      return this.monsterHp;
   }

   public void addPending(Reminder r) {
      if (r != null) {
         this.pendingSince.putIfAbsent(r, LocalDateTime.now());
      }

   }

   public void clearPending(Reminder r) {
      this.pendingSince.remove(r);
   }

   public int getPendingCount() {
      return this.pendingSince.size();
   }

   private boolean isCrunchTime(LocalDateTime now) {
      for(Reminder r : this.manager.getReminders()) {
         if (r.isEnabled() && r instanceof DeadlineReminder) {
            Duration left = Duration.between(now, ((DeadlineReminder)r).getDeadline());
            if (!left.isNegative() && left.toHours() <= 24L) {
               return true;
            }
         }
      }

      return false;
   }

   private List<Reminder> findEligiblePending(LocalDateTime now) {
      List<Reminder> list = new ArrayList();

      for(Map.Entry<Reminder, LocalDateTime> e : this.pendingSince.entrySet()) {
         Reminder r = (Reminder)e.getKey();
         if (r.isEnabled() && Duration.between((Temporal)e.getValue(), now).toHours() >= 2L) {
            list.add(r);
         }
      }

      return list;
   }

   private void check() {
      if (!this.active) {
         if (!this.manager.isDoNotDisturb() && !this.manager.isFocusMode()) {
            long nowMs = System.currentTimeMillis();
            if (nowMs >= this.postponeUntil) {
               LocalDate today = LocalDate.now();
               if (!today.equals(this.lastMonsterDate)) {
                  LocalDateTime now = LocalDateTime.now();
                  if (!this.isCrunchTime(now)) {
                     List<Reminder> eligible = this.findEligiblePending(now);
                     if (eligible.size() >= 3) {
                        this.lastMonsterDate = today;
                        this.startWarning(eligible);
                     }
                  }
               }
            }
         }
      }
   }

   public void forceCheck() {
      if (!this.active) {
         List<Reminder> list = new ArrayList(this.pendingSince.keySet());
         if (list.isEmpty()) {
            for(Reminder r : this.manager.getReminders()) {
               if (r.isEnabled()) {
                  list.add(r);
               }
            }
         }

         if (!list.isEmpty()) {
            this.startWarning(list);
         }

      }
   }

   private void startWarning(List<Reminder> quests) {
      this.active = true;
      this.battleQuests = new ArrayList(quests);
      this.currentQuestIndex = 0;
      this.monsterHp = this.battleQuests.size();
      this.abandonTimer.restart();
      LocalDate today = LocalDate.now();
      if (!today.equals(this.snoozeDate)) {
         this.snoozeDate = today;
         this.dailySnoozes = 0;
      }

      this.listener.onMonsterWarning(this.monsterHp, this.dailySnoozes < 2);
   }

   public void acceptBattle() {
      if (this.active) {
         this.abandonTimer.restart();
         this.nextChallenge();
      }
   }

   public void postponeBattle() {
      if (this.active) {
         this.abandonTimer.stop();
         this.active = false;
         ++this.dailySnoozes;
         this.postponeUntil = System.currentTimeMillis() + 7200000L;
         this.lastMonsterDate = null;
         this.listener.onMonsterPostponed();
      }
   }

   public void questCompleted() {
      if (this.active) {
         this.abandonTimer.restart();
         if (this.currentQuestIndex < this.battleQuests.size()) {
            this.pendingSince.remove(this.battleQuests.get(this.currentQuestIndex));
         }

         --this.monsterHp;
         ++this.currentQuestIndex;
         if (this.monsterHp > 0 && this.currentQuestIndex < this.battleQuests.size()) {
            this.listener.onMonsterDamaged(this.monsterHp, this.battleQuests.size());
            this.scheduleNextChallenge(1800);
         } else {
            this.abandonTimer.stop();
            this.active = false;
            this.listener.onMonsterDefeated();
         }

      }
   }

   public void questSnoozed() {
      if (this.active) {
         this.abandonTimer.restart();
         this.listener.onMonsterAttack();
         ++this.currentQuestIndex;
         if (this.currentQuestIndex >= this.battleQuests.size()) {
            this.abandonTimer.stop();
            this.active = false;
            this.scheduleFlee(1600);
         } else {
            this.scheduleNextChallenge(1800);
         }

      }
   }

   public void nextChallenge() {
      if (this.active && this.currentQuestIndex < this.battleQuests.size()) {
         Reminder r = (Reminder)this.battleQuests.get(this.currentQuestIndex);
         this.listener.onMonsterChallenge(r, this.battleQuests.size() - this.currentQuestIndex, this.monsterHp);
      }
   }

   private void onAbandonTimeout() {
      if (this.active) {
         this.active = false;
         this.listener.onMonsterFled();
      }
   }

   private void scheduleNextChallenge(int delayMs) {
      Timer t = new Timer(delayMs, (e) -> this.nextChallenge());
      t.setRepeats(false);
      t.start();
   }

   private void scheduleFlee(int delayMs) {
      Timer t = new Timer(delayMs, (e) -> this.listener.onMonsterFled());
      t.setRepeats(false);
      t.start();
   }

   public void cancel() {
      if (this.active) {
         this.abandonTimer.stop();
         this.active = false;
         this.listener.onMonsterPostponed();
      }

   }

   public interface Listener {
      void onMonsterWarning(int var1, boolean var2);

      void onMonsterChallenge(Reminder var1, int var2, int var3);

      void onMonsterDamaged(int var1, int var2);

      void onMonsterDefeated();

      void onMonsterAttack();

      void onMonsterFled();

      void onMonsterPostponed();
   }
}
