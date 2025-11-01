package p000X;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: X.Qli, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54009Qli {
    public static final ThreadLocal A01 = new C55202RcQ();
    public static final ThreadLocal A02 = new C55203RcR();
    public static final C55206RcU A00 = new C55206RcU();

    public static final float A00(Point point, Point point2) {
        C24750yX.A0I(point, point2);
        return (float) Math.sqrt(Math.pow(point.x - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d));
    }

    public static final Matrix A01(int i, int i2, int i3, int i4) {
        Object obj = A01.get();
        C24750yX.A0F(obj);
        A02((Rect) obj, i, i2, i3, i4);
        float f = i;
        float f2 = i2;
        float fMax = Math.max(f / r6.width(), f2 / r6.height());
        Matrix matrix = A00.get();
        matrix.postTranslate(-r6.left, -r6.top);
        matrix.postScale(fMax, fMax);
        matrix.postScale(-1.0f, 1.0f, f / 2.0f, f2 / 2.0f);
        return matrix;
    }

    public static final void A02(Rect rect, int i, int i2, int i3, int i4) {
        C24750yX.A0G(rect, 0);
        if (i > i2) {
            i2 = i;
            i = i2;
        }
        if (i3 > i4) {
            i4 = i3;
            i3 = i4;
        }
        float f = i3;
        float f2 = i4;
        float f3 = i;
        float f4 = i2;
        if (f / f2 > f3 / f4) {
            int i5 = (i3 - ((int) (f3 * (f2 / f4)))) / 2;
            rect.set(i5, 0, i3 - i5, i4);
        } else {
            int i6 = (i4 - ((int) (f4 * (f / f3)))) / 2;
            rect.set(0, i6, i3, i4 - i6);
        }
    }

    public static final void A03(Rect rect, int i, int i2, int i3, int i4) {
        Matrix matrixA01 = A01(i, i2, i3, i4);
        Object obj = A02.get();
        C24750yX.A0F(obj);
        RectF rectF = (RectF) obj;
        rectF.set(rect);
        matrixA01.mapRect(rectF);
        rect.left = (int) rectF.left;
        rect.top = (int) rectF.top;
        rect.right = (int) rectF.right;
        rect.bottom = (int) rectF.bottom;
    }
}
