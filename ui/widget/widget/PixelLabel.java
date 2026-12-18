package ui.widget;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JLabel;
import ui.UI;

public class PixelLabel extends JLabel {
   private float size;
   private boolean auto = false;

   public PixelLabel(String text, float size, Color color) {
      this.size = size;
      this.auto = true;
      this.setForeground(color);
      this.setText(text);
   }

   public void setText(String t) {
      if (this.auto) {
         this.setFont(UI.hasDigit(t) ? UI.body(this.size * 1.4F) : UI.font(this.size));
      }

      super.setText(t);
   }

   public static PixelLabel body(String text, float size, Color color) {
      PixelLabel l = new PixelLabel(text, size, color);
      l.auto = false;
      l.setFont(UI.body(size));
      return l;
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      super.paintComponent(g);
      g.dispose();
   }
}
