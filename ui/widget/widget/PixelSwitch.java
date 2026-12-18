package ui.widget;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JToggleButton;
import ui.UI;

public class PixelSwitch extends JToggleButton {
   public PixelSwitch(boolean on) {
      this.setSelected(on);
      UI.initButton(this);
   }

   public Dimension getPreferredSize() {
      return new Dimension(54, 28);
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      UI.box(g, 0, 0, 52, 26, 3, UI.INK, this.isSelected() ? UI.GREEN : UI.PANEL2);
      int kx = this.isSelected() ? 30 : 6;
      g.setColor(UI.INK);
      g.fillRect(kx - 2, 3, 20, 20);
      g.setColor(UI.CREAM);
      g.fillRect(kx, 5, 16, 16);
      g.dispose();
   }
}
