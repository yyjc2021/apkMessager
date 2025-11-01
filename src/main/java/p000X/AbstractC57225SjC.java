package p000X;

import android.graphics.RectF;

/* renamed from: X.SjC */
/* loaded from: classes11.dex */
public abstract class AbstractC57225SjC {
    public TNO A00() {
        float f;
        float f2;
        float f3;
        float f4;
        if (this instanceof S6S) {
            TN6 tn6 = ((S6S) this).A00;
            f = tn6.A01;
            f2 = tn6.A03;
            f3 = tn6.A02;
            f4 = tn6.A00;
        } else {
            if (this instanceof S6R) {
                return ((S6R) this).A00;
            }
            C58657TaU c58657TaU = (C58657TaU) ((S6Q) this).A00;
            RectF rectF = c58657TaU.A01;
            if (rectF == null) {
                rectF = new RectF();
                c58657TaU.A01 = rectF;
            }
            c58657TaU.A00.computeBounds(rectF, true);
            f = rectF.left;
            f2 = rectF.top;
            f3 = rectF.right;
            f4 = rectF.bottom;
        }
        return new TNO(f, f2, f3, f4);
    }
}
