package ui.widget;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Insets;

public class WrapLayout extends FlowLayout {
   public WrapLayout(int align, int hgap, int vgap) {
      super(align, hgap, vgap);
   }

   public Dimension preferredLayoutSize(Container t) {
      return this.measure(t, true);
   }

   public Dimension minimumLayoutSize(Container t) {
      Dimension d = this.measure(t, false);
      d.width -= this.getHgap() + 1;
      return d;
   }

   private Dimension measure(Container target, boolean preferred) {
      synchronized(target.getTreeLock()) {
         Container c;
         for(c = target; c.getWidth() == 0 && c.getParent() != null; c = c.getParent()) {
         }

         int avail = c.getWidth() == 0 ? Integer.MAX_VALUE : c.getWidth();
         Insets in = target.getInsets();
         int maxW = avail - in.left - in.right - this.getHgap() * 2;
         int w = 0;
         int h = 0;
         int rowW = 0;
         int rowH = 0;

         Component[] var15;
         for(Component m : var15 = target.getComponents()) {
            if (m.isVisible()) {
               Dimension d = preferred ? m.getPreferredSize() : m.getMinimumSize();
               if (rowW > 0 && rowW + this.getHgap() + d.width > maxW) {
                  w = Math.max(w, rowW);
                  h += rowH + this.getVgap();
                  rowW = 0;
                  rowH = 0;
               }

               rowW += (rowW > 0 ? this.getHgap() : 0) + d.width;
               rowH = Math.max(rowH, d.height);
            }
         }

         w = Math.max(w, rowW);
         h += rowH;
         return new Dimension(w + in.left + in.right + this.getHgap() * 2, h + in.top + in.bottom + this.getVgap() * 2);
      }
   }
}
