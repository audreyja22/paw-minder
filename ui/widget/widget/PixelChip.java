package ui.widget;

import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JToggleButton;
import ui.UI;

public class PixelChip extends JToggleButton {
   private boolean large;

   public PixelChip(String text) {
      super(text);
      this.setFont(UI.hasDigit(text) ? UI.body(24.0F) : UI.font(16.0F));
      UI.initButton(this);
   }

   public PixelChip large() {
      this.setFont(UI.font(20.0F));
      this.large = true;
      return this;
   }

   public Dimension getPreferredSize() {
      FontMetrics fm = this.getFontMetrics(this.getFont());
      return this.large ? new Dimension(Math.max(110, fm.stringWidth(this.getText()) + 44 + 3), fm.getHeight() + 22 + 3) : new Dimension(fm.stringWidth(this.getText()) + 28 + 3, fm.getHeight() + 12 + 3);
   }

   public Dimension getMinimumSize() {
      return this.getPreferredSize();
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      boolean on = this.isSelected();
      UI.paintButton(g, this, this.getText(), on ? UI.YELLOW : UI.PANEL2, on ? UI.INK : UI.CREAM, this.getModel().isPressed(), this.getModel().isRollover(), this.isEnabled());
      g.dispose();
   }
}
