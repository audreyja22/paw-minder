package ui.widget;

import java.awt.Dimension;
import java.awt.Rectangle;
import javax.swing.JPanel;
import javax.swing.JViewport;
import javax.swing.Scrollable;

public class ScrollPanel extends JPanel implements Scrollable {
   private final int minWidth;

   public ScrollPanel(int minWidth) {
      this.minWidth = minWidth;
      this.setOpaque(false);
   }

   public Dimension getPreferredScrollableViewportSize() {
      return this.getPreferredSize();
   }

   public int getScrollableUnitIncrement(Rectangle r, int o, int d) {
      return 20;
   }

   public int getScrollableBlockIncrement(Rectangle r, int o, int d) {
      return Math.max(40, r.height - 30);
   }

   public boolean getScrollableTracksViewportWidth() {
      return !(this.getParent() instanceof JViewport) || this.getParent().getWidth() >= this.minWidth;
   }

   public boolean getScrollableTracksViewportHeight() {
      return this.getParent() instanceof JViewport && this.getParent().getHeight() > this.getPreferredSize().height;
   }
}
