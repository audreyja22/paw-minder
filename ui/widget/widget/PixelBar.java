package ui.widget;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;
import ui.UI;

public class PixelBar extends JComponent {
   private int value;
   private int max = 100;
   private final Color color;
   private String text = "";

   public PixelBar(Color color) {
      this.color = color;
      this.setFont(UI.body(22.0F));
   }

   public void set(int value, int max, String text) {
      this.value = value;
      this.max = Math.max(1, max);
      this.text = text;
      this.repaint();
   }

   public Dimension getPreferredSize() {
      return new Dimension(200, 30);
   }

   public Dimension getMaximumSize() {
      return new Dimension(Integer.MAX_VALUE, 30);
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      int w = this.getWidth();
      int h = this.getHeight();
      UI.box(g, 0, 0, w, h, 3, UI.INK, UI.PANEL);
      int seg = 8;
      int gap = 2;
      int count = (w - 12) / (seg + gap);
      int filled = Math.round((float)count * (float)this.value / (float)this.max);
      g.setColor(this.color);

      for(int i = 0; i < filled; ++i) {
         g.fillRect(6 + i * (seg + gap), 6, seg, h - 12);
      }

      g.setFont(this.getFont());
      FontMetrics fm = g.getFontMetrics();
      int tx = (w - fm.stringWidth(this.text)) / 2;
      int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
      g.setColor(UI.INK);
      g.drawString(this.text, tx + 1, ty + 1);
      g.setColor(UI.CREAM);
      g.drawString(this.text, tx, ty);
      g.dispose();
   }
}
