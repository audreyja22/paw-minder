package game;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Properties;
import java.util.Set;
import pet.Pet;

public class Stats {
   public static final int XP_PER_LEVEL = 50;
   public static final int SNACK_PRICE = 10;
   private int xp;
   private int streak;
   private int bestStreak;
   private int done;
   private int focusDone;
   private int coins;
   private int monstersDefeated;
   private int totalCoinsEarned;
   private final Set<String> unlockedAccessories = new HashSet();
   private String equippedAccessory;
   private LocalDate firstDay;

   public Stats() {
      this.equippedAccessory = Pet.Accessory.NONE.name();
      this.firstDay = LocalDate.now();
      this.unlockedAccessories.add(Pet.Accessory.NONE.name());
   }

   public int getXp() {
      return this.xp;
   }

   public int getDaysTogether(LocalDate today) {
      return (int)ChronoUnit.DAYS.between(this.firstDay, today) + 1;
   }

   public int getLevel() {
      return 1 + this.xp / 50;
   }

   public int getXpInLevel() {
      return this.xp % 50;
   }

   public int getStreak() {
      return this.streak;
   }

   public int getBestStreak() {
      return this.bestStreak;
   }

   public int getDone() {
      return this.done;
   }

   public int getFocusDone() {
      return this.focusDone;
   }

   public int getCoins() {
      return this.coins;
   }

   public int getMonstersDefeated() {
      return this.monstersDefeated;
   }

   public int getTotalCoinsEarned() {
      return this.totalCoinsEarned;
   }

   public boolean hasAccessory(Pet.Accessory a) {
      return a == Pet.Accessory.NONE || this.unlockedAccessories.contains(a.name());
   }

   public Pet.Accessory getEquippedAccessory() {
      return Pet.Accessory.fromKey(this.equippedAccessory);
   }

   public void setEquippedAccessory(Pet.Accessory a) {
      if (a != null && this.hasAccessory(a)) {
         this.equippedAccessory = a.name();
      }

   }

   public boolean buyAccessory(Pet.Accessory a) {
      if (a != null && !this.hasAccessory(a)) {
         if (!this.spend(a.price)) {
            return false;
         } else {
            this.unlockedAccessories.add(a.name());
            this.equippedAccessory = a.name();
            return true;
         }
      } else {
         return true;
      }
   }

   public boolean complete() {
      int before = this.getLevel();
      int bonus = Math.min(this.streak, 5) * 2;
      this.xp += 10 + bonus;
      int earned = 10 + bonus;
      this.coins += earned;
      this.totalCoinsEarned += earned;
      ++this.streak;
      ++this.done;
      this.bestStreak = Math.max(this.bestStreak, this.streak);
      return this.getLevel() > before;
   }

   public boolean completeFocus() {
      int before = this.getLevel();
      this.xp += 15;
      this.coins += 15;
      this.totalCoinsEarned += 15;
      ++this.focusDone;
      return this.getLevel() > before;
   }

   public boolean completeMonsterTask() {
      int before = this.getLevel();
      this.xp += 15;
      int earned = 20;
      this.coins += earned;
      this.totalCoinsEarned += earned;
      ++this.streak;
      ++this.done;
      this.bestStreak = Math.max(this.bestStreak, this.streak);
      return this.getLevel() > before;
   }

   public void defeatMonster() {
      ++this.monstersDefeated;
      this.xp += 25;
      int bonus = 50;
      this.coins += bonus;
      this.totalCoinsEarned += bonus;
   }

   public void monsterDamage() {
      this.streak = 0;
      int penalty = Math.min(this.coins, Math.max(5, this.coins / 10));
      this.coins = Math.max(0, this.coins - penalty);
   }

   public void breakStreak() {
      this.streak = 0;
   }

   public boolean spend(int amount) {
      if (this.coins < amount) {
         return false;
      } else {
         this.coins -= amount;
         return true;
      }
   }

   public void save(Properties p) {
      p.setProperty("stats.xp", String.valueOf(this.xp));
      p.setProperty("stats.streak", String.valueOf(this.streak));
      p.setProperty("stats.best", String.valueOf(this.bestStreak));
      p.setProperty("stats.done", String.valueOf(this.done));
      p.setProperty("stats.focus", String.valueOf(this.focusDone));
      p.setProperty("stats.coins", String.valueOf(this.coins));
      p.setProperty("stats.monsters", String.valueOf(this.monstersDefeated));
      p.setProperty("stats.totalCoins", String.valueOf(this.totalCoinsEarned));
      p.setProperty("stats.acc.unlocked", String.join(",", this.unlockedAccessories));
      p.setProperty("stats.acc.equipped", this.equippedAccessory);
      p.setProperty("stats.firstDay", this.firstDay.toString());
   }

   public void load(Properties p) {
      this.xp = num(p, "stats.xp");
      this.streak = num(p, "stats.streak");
      this.bestStreak = num(p, "stats.best");
      this.done = num(p, "stats.done");
      this.focusDone = num(p, "stats.focus");
      this.coins = num(p, "stats.coins");
      this.monstersDefeated = num(p, "stats.monsters");
      this.totalCoinsEarned = num(p, "stats.totalCoins");
      this.unlockedAccessories.clear();
      this.unlockedAccessories.add(Pet.Accessory.NONE.name());
      String raw = p.getProperty("stats.acc.unlocked", "");

      String[] var6;
      for(String s : var6 = raw.split(",")) {
         if (!s.isBlank()) {
            this.unlockedAccessories.add(s.trim());
         }
      }

      this.equippedAccessory = p.getProperty("stats.acc.equipped", Pet.Accessory.NONE.name());

      try {
         this.firstDay = LocalDate.parse(p.getProperty("stats.firstDay", LocalDate.now().toString()));
      } catch (RuntimeException var7) {
         this.firstDay = LocalDate.now();
      }

      if (!this.unlockedAccessories.contains(this.equippedAccessory)) {
         this.equippedAccessory = Pet.Accessory.NONE.name();
      }

   }

   private static int num(Properties p, String key) {
      try {
         return Math.max(0, Integer.parseInt(p.getProperty(key, "0")));
      } catch (NumberFormatException var3) {
         return 0;
      }
   }
}
