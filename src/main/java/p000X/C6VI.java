package p000X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.DisplayMetrics;

/* renamed from: X.6VI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6VI implements InterfaceC84623wX {
    public final int A00;
    public final DisplayMetrics A01;

    public C6VI(DisplayMetrics displayMetrics, int i) {
        this.A00 = i;
        this.A01 = displayMetrics;
    }

    @Override // p000X.InterfaceC84623wX
    public String Ajd() {
        return "BackgroundImageScaleType";
    }

    @Override // p000X.InterfaceC84623wX
    public void BKr(Matrix matrix, Rect rect, float f, float f2, int i, int i2) {
        float fHeight;
        DisplayMetrics displayMetrics = this.A01;
        float f3 = i;
        float f4 = displayMetrics.widthPixels / f3;
        float f5 = i2;
        float f6 = displayMetrics.heightPixels / f5;
        float f7 = f4;
        if (f4 < f6) {
            f7 = f6;
        }
        float fWidth = rect.left;
        if (f4 > f6) {
            fHeight = rect.top + ((rect.height() - (f5 * f7)) * 0.5f);
        } else {
            fWidth += (rect.width() - (f3 * f7)) * 0.5f;
            fHeight = rect.top - this.A00;
        }
        matrix.setScale(f7, f7);
        matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
    }
}
