package ui.widget;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JTextArea;
import javax.swing.border.Border;
import ui.UI;

public class PixelText extends JTextArea {
   public PixelText(String text, float size, Color color) {
      super(text);
      this.setFont(UI.body(size));
      this.setForeground(color);
      this.setLineWrap(true);
      this.setWrapStyleWord(true);
      this.setEditable(false);
      this.setFocusable(false);
      this.setOpaque(false);
      this.setBorder((Border)null);
   }

   protected void paintComponent(Graphics g0) {
      Graphics2D g = (Graphics2D)g0.create();
      UI.hints(g);
      super.paintComponent(g);
      g.dispose();
   }
}
