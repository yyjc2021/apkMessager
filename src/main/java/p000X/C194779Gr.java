package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;

/* renamed from: X.9Gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194779Gr extends AbstractC36457HTv {
    public float A00;
    public float A01;
    public Paint A02;

    public static final Bitmap A00(Bitmap bitmap, C4KU c4ku, int i, int i2) {
        C2D2 c2d2A05 = c4ku.A05(bitmap, 0, i, bitmap.getWidth(), i2);
        try {
            NativeBlurFilter.iterativeBoxBlur((Bitmap) c2d2A05.A09(), 2, 30);
            Object objA09 = c2d2A05.A07().A09();
            C24750yX.A0F(objA09);
            Bitmap bitmap2 = (Bitmap) objA09;
            c2d2A05.close();
            return bitmap2;
        } catch (Throwable th) {
            C2D2.A04(c2d2A05);
            throw th;
        }
    }

    private final Bitmap A01(Bitmap bitmap, C4KU c4ku, int i, boolean z) {
        int i2 = z ? 80 : 0;
        C2D2 c2d2A05 = c4ku.A05(bitmap, 0, z ? bitmap.getHeight() - i : 0, bitmap.getWidth(), i);
        try {
            Bitmap bitmap2 = (Bitmap) c2d2A05.A09();
            Canvas canvas = new Canvas(bitmap2);
            Rect rect = new Rect(0, 0, bitmap2.getWidth(), i);
            Paint paint = this.A02;
            canvas.drawBitmap(bitmap2, (Rect) null, rect, paint);
            Bitmap bitmapA00 = A00(bitmap2, c4ku, i2, bitmap2.getHeight() - 80);
            C2D2 c2d2A03 = c4ku.A03(bitmap2.getWidth(), i);
            Bitmap bitmap3 = (Bitmap) c2d2A03.A09();
            Canvas canvas2 = new Canvas(bitmap3);
            canvas2.drawBitmap(bitmapA00, (Rect) null, new Rect(0, i2, bitmap3.getWidth(), z ? bitmap3.getHeight() : bitmap3.getHeight() - 80), paint);
            Bitmap bitmapA002 = A00(bitmap3, c4ku, 0, bitmap3.getHeight());
            canvas2.drawBitmap(bitmapA002, (Rect) null, new Rect(0, i2, bitmap3.getWidth(), bitmap3.getHeight()), paint);
            c2d2A03.close();
            canvas.drawBitmap(bitmapA002, (Rect) null, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), paint);
            Object objA09 = c2d2A05.A07().A09();
            C24750yX.A0F(objA09);
            Bitmap bitmap4 = (Bitmap) objA09;
            c2d2A05.close();
            return bitmap4;
        } catch (Throwable th) {
            C2D2.A04(c2d2A05);
            throw th;
        }
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        boolean zA0Q = C24750yX.A0Q(0, bitmap, c4ku);
        C2D2 c2d2A03 = c4ku.A03((int) (bitmap.getWidth() / 1.0f), (int) (bitmap.getHeight() / 1.0f));
        try {
            Bitmap bitmap2 = (Bitmap) c2d2A03.A09();
            Canvas canvas = new Canvas(bitmap2);
            Rect rect = new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
            Paint paint = this.A02;
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
            int height = ((int) (this.A00 * bitmap.getHeight())) + 80;
            int height2 = ((int) (this.A01 * bitmap.getHeight())) + 80;
            if (height > 80 && bitmap.getHeight() > 80) {
                canvas.drawBitmap(A01(bitmap, c4ku, height, zA0Q), (Rect) null, new Rect(0, bitmap2.getHeight() - height, bitmap.getWidth(), bitmap.getHeight()), paint);
            }
            if (height2 > 80 && bitmap.getHeight() > 80) {
                canvas.drawBitmap(A01(bitmap, c4ku, height2, false), (Rect) null, new Rect(0, 0, bitmap.getWidth(), height2), paint);
            }
            C2D2 c2d2A07 = c2d2A03.A07();
            C24750yX.A0F(c2d2A07);
            c2d2A03.close();
            return c2d2A07;
        } catch (Throwable th) {
            C2D2.A04(c2d2A03);
            throw th;
        }
    }
}
