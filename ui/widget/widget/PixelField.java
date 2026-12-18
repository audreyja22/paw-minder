package ui.widget;

import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import ui.UI;

public class PixelField extends JTextField {
   public PixelField(String text, int cols) {
      super(text, cols);
      this.setFont(UI.body(24.0F));
      this.setForeground(UI.INK);
      this.setBackground(UI.CREAM);
      this.setCaretColor(UI.INK);
      this.setSelectionColor(UI.YELLOW);
      this.setSelectedTextColor(UI.INK);
      this.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UI.INK, 3), new EmptyBorder(6, 8, 6, 8)));
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      super.paintComponent(g);
      g.dispose();
   }
}
