package ui.widget;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JButton;
import ui.UI;

public class PixelButton extends JButton {
   private Color fill;
   private boolean small;
   private int minW = 0;

   public PixelButton(String text, Color fill) {
      super(text);
      this.fill = fill;
      this.setFont(UI.hasDigit(text) ? UI.body(24.0F) : UI.font(16.0F));
      UI.initButton(this);
   }

   public PixelButton small() {
      this.setFont(UI.hasDigit(this.getText()) ? UI.body(22.0F) : UI.font(16.0F));
      this.small = true;
      return this;
   }

   public PixelButton uniform() {
      this.setFont(UI.font(18.0F));
      return this;
   }

   public PixelButton minWidth(int w) {
      this.minW = w;
      return this;
   }

   public void setFill(Color c) {
      this.fill = c;
      this.repaint();
   }

   public Dimension getMinimumSize() {
      return this.getPreferredSize();
   }

   public Dimension getMaximumSize() {
      return this.getPreferredSize();
   }

   public Dimension getPreferredSize() {
      FontMetrics fm = this.getFontMetrics(this.getFont());
      Dimension d = this.small ? new Dimension(fm.stringWidth(this.getText()) + 24 + 3, fm.getHeight() + 10 + 3) : new Dimension(fm.stringWidth(this.getText()) + 40 + 3, fm.getHeight() + 18 + 3);
      d.width = Math.max(d.width, this.minW);
      return d;
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      UI.paintButton(g, this, this.getText(), this.fill, UI.INK, this.getModel().isPressed(), this.getModel().isRollover(), this.isEnabled());
      g.dispose();
   }
}
