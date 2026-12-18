package ui.widget;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import ui.UI;

public class PixelCard extends JPanel {
   private final Color fill;
   private final boolean themePanel;

   public PixelCard(Color fill) {
      this.fill = fill;
      this.themePanel = fill == UI.PANEL;
      this.setOpaque(false);
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      int sh = 4;
      int w = this.getWidth() - sh;
      int h = this.getHeight() - sh;
      UI.box(g, sh, sh, w, h, 3, UI.INK, UI.INK);
      UI.box(g, 0, 0, w, h, 3, UI.INK, this.themePanel ? UI.PANEL : this.fill);
      g.dispose();
   }
}
