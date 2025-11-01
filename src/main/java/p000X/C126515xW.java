package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;

/* renamed from: X.5xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126515xW extends AbstractC36457HTv {
    public static final Matrix A04 = new Matrix();
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC90034Hy A03;

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return this.A03;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public synchronized C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        C2D2 c2d2A04;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = this.A01;
        float f2 = width;
        float f3 = height;
        Matrix matrix = A04;
        matrix.setScale(f / f2, f / f3);
        RectF rectF = new RectF(0.0f, 0.0f, f2, f3);
        RectF rectF2 = new RectF();
        matrix.mapRect(rectF2, rectF);
        c2d2A04 = c4ku.A04(bitmap.getConfig() != null ? bitmap.getConfig() : AbstractC36457HTv.A01, Math.round(rectF2.width()), Math.round(rectF2.height()));
        Bitmap bitmap2 = (Bitmap) c2d2A04.A09();
        if (bitmap.hasAlpha()) {
            bitmap2.eraseColor(0);
        }
        bitmap2.setDensity(bitmap.getDensity());
        bitmap2.setHasAlpha(bitmap.hasAlpha());
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmap2);
        Paint paint = new Paint();
        int i = this.A02;
        if (i != 0) {
            paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        int i2 = this.A00;
        if (i2 != 0) {
            Paint paint2 = new Paint();
            paint2.setColor(i2);
            canvas.drawRect(rectF2, paint2);
        }
        canvas.drawBitmap(bitmap, matrix, paint);
        return c2d2A04;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public String getName() {
        return "ScalingTintingPostprocessor";
    }
}
