package game;

import javax.swing.Timer;
import reminder.ReminderManager;

public class FocusTimer {
   private final ReminderManager manager;
   private final Listener listener;
   private final Timer timer;
   private long endAt;
   private int totalSeconds;
   private boolean running;

   public FocusTimer(ReminderManager manager, Listener listener) {
      this.manager = manager;
      this.listener = listener;
      this.timer = new Timer(500, (e) -> this.tick());
   }

   public boolean isRunning() {
      return this.running;
   }

   public int getTotalSeconds() {
      return this.totalSeconds;
   }

   public int getRemainingSeconds() {
      return !this.running ? 0 : (int)Math.max(0L, (this.endAt - System.currentTimeMillis() + 999L) / 1000L);
   }

   public void start(int minutes) {
      if (!this.running) {
         this.running = true;
         this.totalSeconds = minutes * 60;
         this.endAt = System.currentTimeMillis() + (long)this.totalSeconds * 1000L;
         this.manager.setFocusMode(true);
         this.timer.start();
         this.listener.onStart(minutes);
      }
   }

   public void cancel() {
      if (this.running) {
         this.stopInternal();
         this.listener.onCancel();
      }
   }

   private void tick() {
      if (this.running && System.currentTimeMillis() >= this.endAt) {
         this.stopInternal();
         this.listener.onFinish();
      }

   }

   private void stopInternal() {
      this.running = false;
      this.timer.stop();
      this.manager.setFocusMode(false);
   }

   public static String format(int seconds) {
      return String.format("%02d:%02d", seconds / 60, seconds % 60);
   }

   public interface Listener {
      void onStart(int var1);

      void onFinish();

      void onCancel();
   }
}
