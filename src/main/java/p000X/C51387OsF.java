package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.OsF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51387OsF extends ViewGroup {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Paint A04;
    public View A05;
    public Bitmap A06;

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        Bitmap bitmap = this.A06;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f = i3 - i;
        float f2 = i4 - i2;
        int i5 = this.A03;
        float f3 = i5;
        if (i5 == 0) {
            f3 = f;
        }
        int i6 = this.A02;
        float f4 = i6;
        if (i6 == 0) {
            f4 = f2;
        }
        int i7 = this.A01;
        if (i7 == 90 || i7 == 270) {
            float f5 = f4;
            f4 = f3;
            f3 = f5;
        }
        float f6 = f / f3;
        float f7 = f2 / f4;
        float f8 = f / 2.0f;
        float f9 = (f3 * f6) / 2.0f;
        float f10 = f2 / 2.0f;
        float f11 = (f4 * f7) / 2.0f;
        this.A05.layout((int) (f8 - f9), (int) (f10 - f11), (int) (f8 + f9), (int) (f10 + f11));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1764765391);
        if (i > 0 && i2 > 0 && (i != i3 || i2 != i4)) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            C24750yX.A0C(bitmapCreateBitmap);
            Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
            bitmapCreateBitmap.eraseColor(0);
            canvasA0S.drawColor(this.A00);
            canvasA0S.drawCircle(i * 0.5f, i2 * 0.5f, Math.min(i, i2) * 0.5f, this.A04);
            this.A06 = bitmapCreateBitmap;
        }
        super.onSizeChanged(i, i2, i3, i4);
        C0DX.A0C(-1106023430, iA06);
    }
}
