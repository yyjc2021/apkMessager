package p000X;

import android.graphics.Point;
import android.view.View;

/* loaded from: classes10.dex */
public final class QNT {
    public float A00;
    public float A01;

    public QNT() {
        Integer num = C0RG.A0C;
        this.A00 = QB8.A00(num);
        this.A01 = QB8.A00(num);
    }

    public Point A00(int i, int i2, int i3, int i4) {
        int defaultSize = View.getDefaultSize(Integer.MAX_VALUE, i);
        int defaultSize2 = View.getDefaultSize(Integer.MAX_VALUE, i2);
        if (i3 == 0 || i4 == 0 || defaultSize == 0 || defaultSize2 == 0) {
            return new Point(defaultSize, defaultSize2);
        }
        float f = i3 / i4;
        float f2 = defaultSize;
        float f3 = defaultSize2;
        float f4 = C18O.A1T((f > 1.0f ? 1 : (f == 1.0f ? 0 : -1))) == (f2 / f3 > 1.0f) ? this.A00 : this.A01;
        Point point = (f4 == 0.0f || f == 0.0f) ? new Point(defaultSize, defaultSize2) : new Point(Math.min(defaultSize, AbstractC36435HSq.A0A(f3 / f4, f)), Math.min(defaultSize2, AbstractC50863Ofy.A03(f2 / f4, f)));
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            point.x = defaultSize;
        }
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            point.y = defaultSize2;
        }
        return point;
    }
}
