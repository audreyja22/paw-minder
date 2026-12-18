package ui.widget;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import ui.UI;

public class PixelStepper extends JPanel {
   private int value;
   private final int min;
   private final int max;
   private final int step;
   private final boolean wrap;
   private final String fmt;
   private final PixelLabel lbl;
   private Runnable onChange;

   public PixelStepper(int min, int max, int step, boolean wrap, int init, String fmt, int width) {
      this.min = min;
      this.max = max;
      this.step = step;
      this.wrap = wrap;
      this.fmt = fmt;
      this.setOpaque(false);
      this.setLayout(new FlowLayout(0, 4, 0));
      PixelButton minus = (new PixelButton("-", UI.YELLOW)).small();
      PixelButton plus = (new PixelButton("+", UI.YELLOW)).small();
      this.lbl = PixelLabel.body("", 24.0F, UI.CREAM);
      this.lbl.setHorizontalAlignment(0);
      this.lbl.setPreferredSize(new Dimension(width, 28));
      this.hold(minus, -1);
      this.hold(plus, 1);
      this.lbl.addMouseWheelListener((e) -> this.bump(-e.getWheelRotation()));
      this.add(minus);
      this.add(this.lbl);
      this.add(plus);
      this.setValue(init);
   }

   public int getValue() {
      return this.value;
   }

   public void setValue(int v) {
      this.value = Math.max(this.min, Math.min(this.max, v));
      this.lbl.setText(String.format(this.fmt, this.value));
   }

   private void bump(int dir) {
      int v = this.value + dir * this.step;
      if (v > this.max) {
         v = this.wrap ? this.min : this.max;
      }

      if (v < this.min) {
         v = this.wrap ? this.max : this.min;
      }

      this.setValue(v);
      if (this.onChange != null) {
         this.onChange.run();
      }

   }

   public void setOnChange(Runnable r) {
      this.onChange = r;
   }

   private void hold(PixelButton b, final int dir) {
      final Timer rep = new Timer(60, (e) -> this.bump(dir));
      final Timer delay = new Timer(400, (e) -> rep.start());
      delay.setRepeats(false);
      b.addMouseListener(new MouseAdapter() {
         public void mousePressed(MouseEvent e) {
            if (SwingUtilities.isLeftMouseButton(e)) {
               PixelStepper.this.bump(dir);
               delay.restart();
            }
         }

         public void mouseReleased(MouseEvent e) {
            delay.stop();
            rep.stop();
         }

         public void mouseExited(MouseEvent e) {
            delay.stop();
            rep.stop();
         }
      });
   }
}
