package ui.widget;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;
import ui.UI;

public class MiniIcon extends JComponent {
   private final Type type;
   // $FF: synthetic field
   private static volatile int[] $SWITCH_TABLE$ui$widget$MiniIcon$Type;

   public MiniIcon(Type type) {
      this.type = type;
      this.setPreferredSize(new Dimension(18, 18));
      this.setMinimumSize(new Dimension(18, 18));
      this.setMaximumSize(new Dimension(18, 18));
      this.setOpaque(false);
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      int s = 2;
      String[] spr;
      switch (this.type) {
         case STREAK -> spr = new String[]{"...R....", "..ROR...", ".ROOOR..", ".ROYYOR.", "ROYYYYOR", "ROYYYYOR", ".ROYYOR.", "..RRRR.."};
         case DONE -> spr = new String[]{"........", "......GG", ".....GGG", ".G..GGG.", "GGGGGG..", ".GGGG...", "..GG....", "........"};
         case COIN -> spr = new String[]{"..KKKK..", ".KYYYYK.", "KYWYYOYK", "KYWKKOYK", "KYWKKOYK", "KYYYYOYK", ".KYYYYK.", "..KKKK.."};
         default -> spr = new String[]{".PP..PP.", "PPPPPPPP", "PPPPPPPP", "PPPPPPPP", ".PPPPPP.", "..PPPP..", "...PP...", "........"};
      }

      for(int r = 0; r < spr.length; ++r) {
         for(int c = 0; c < spr[r].length(); ++c) {
            char ch = spr[r].charAt(c);
            if (ch != '.') {
               switch (ch) {
                  case 'G' -> g.setColor(UI.GREEN);
                  case 'K' -> g.setColor(UI.INK);
                  case 'O' -> g.setColor(new Color(16743168));
                  case 'P' -> g.setColor(UI.PINK);
                  case 'R' -> g.setColor(new Color(16722516));
                  case 'W' -> g.setColor(UI.CREAM);
                  case 'Y' -> g.setColor(UI.YELLOW);
                  default -> g.setColor(UI.CREAM);
               }

               g.fillRect(1 + c * s, 1 + r * s, s, s);
            }
         }
      }

      g.dispose();
   }

   // $FF: synthetic method
   static int[] $SWITCH_TABLE$ui$widget$MiniIcon$Type() {
      int[] var10000 = $SWITCH_TABLE$ui$widget$MiniIcon$Type;
      if (var10000 != null) {
         return var10000;
      } else {
         int[] var0 = new int[MiniIcon.Type.values().length];

         try {
            var0[MiniIcon.Type.COIN.ordinal()] = 3;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[MiniIcon.Type.DONE.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[MiniIcon.Type.PET.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         try {
            var0[MiniIcon.Type.STREAK.ordinal()] = 1;
         } catch (NoSuchFieldError var1) {
         }

         $SWITCH_TABLE$ui$widget$MiniIcon$Type = var0;
         return var0;
      }
   }

   public static enum Type {
      STREAK,
      DONE,
      COIN,
      PET;
   }
}
