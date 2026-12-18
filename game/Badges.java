package game;

import app.Lang;
import java.awt.Color;
import java.util.function.Function;
import java.util.function.Predicate;
import ui.UI;

public final class Badges {
   public static final Badge[] ALL;

   static {
      ALL = new Badge[]{new Badge("b.first", UI.GREEN, Badges.Icon.QUEST, (s) -> s.getDone() >= 1, (s) -> s.getDone() + " / 1"), new Badge("b.ten", UI.BLUE, Badges.Icon.QUEST, (s) -> s.getDone() >= 10, (s) -> s.getDone() + " / 10"), new Badge("b.fifty", UI.PURPLE, Badges.Icon.QUEST, (s) -> s.getDone() >= 50, (s) -> s.getDone() + " / 50"), new Badge("b.s3", UI.YELLOW, Badges.Icon.STREAK, (s) -> s.getBestStreak() >= 3, (s) -> s.getBestStreak() + " / 3"), new Badge("b.s7", UI.PINK, Badges.Icon.STREAK, (s) -> s.getBestStreak() >= 7, (s) -> s.getBestStreak() + " / 7"), new Badge("b.l3", UI.GREEN, Badges.Icon.LEVEL, (s) -> s.getLevel() >= 3, (s) -> "Lv." + s.getLevel() + " / 3"), new Badge("b.l5", UI.BLUE, Badges.Icon.LEVEL, (s) -> s.getLevel() >= 5, (s) -> "Lv." + s.getLevel() + " / 5"), new Badge("b.f1", UI.YELLOW, Badges.Icon.FOCUS, (s) -> s.getFocusDone() >= 1, (s) -> s.getFocusDone() + " / 1"), new Badge("b.f5", UI.PINK, Badges.Icon.FOCUS, (s) -> s.getFocusDone() >= 5, (s) -> s.getFocusDone() + " / 5"), new Badge("b.c100", UI.YELLOW, Badges.Icon.COIN, (s) -> s.getTotalCoinsEarned() >= 100, (s) -> s.getTotalCoinsEarned() + " / 100"), new Badge("b.c500", UI.BLUE, Badges.Icon.COIN, (s) -> s.getTotalCoinsEarned() >= 500, (s) -> s.getTotalCoinsEarned() + " / 500"), new Badge("b.m1", UI.PINK, Badges.Icon.MONSTER, (s) -> s.getMonstersDefeated() >= 1, (s) -> s.getMonstersDefeated() + " / 1"), new Badge("b.m5", UI.PURPLE, Badges.Icon.MONSTER, (s) -> s.getMonstersDefeated() >= 5, (s) -> s.getMonstersDefeated() + " / 5")};
   }

   private Badges() {
   }

   public static int unlockedCount(Stats s) {
      int n = 0;

      Badge[] var5;
      for(Badge b : var5 = ALL) {
         if (b.isUnlocked(s)) {
            ++n;
         }
      }

      return n;
   }

   public static enum Icon {
      QUEST,
      STREAK,
      LEVEL,
      FOCUS,
      COIN,
      MONSTER;
   }

   public static final class Badge {
      public final String key;
      public final Color color;
      public final Icon icon;
      private final Predicate<Stats> unlocked;
      private final Function<Stats, String> progress;

      Badge(String key, Color color, Icon icon, Predicate<Stats> unlocked, Function<Stats, String> progress) {
         this.key = key;
         this.color = color;
         this.icon = icon;
         this.unlocked = unlocked;
         this.progress = progress;
      }

      public String getName() {
         return Lang.t(this.key);
      }

      public String getDescription() {
         return Lang.t(this.key + ".d");
      }

      public boolean isUnlocked(Stats s) {
         return this.unlocked.test(s);
      }

      public boolean hasProgress() {
         return this.progress != null;
      }

      public String getProgress(Stats s) {
         return !this.unlocked.test(s) && this.progress != null ? (String)this.progress.apply(s) : null;
      }
   }
}
