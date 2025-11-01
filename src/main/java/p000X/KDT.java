package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class KDT implements InterfaceC44578Kyy {
    public C2D2 A00;

    @Override // p000X.InterfaceC44578Kyy
    public void APZ(Canvas canvas) {
        C2D2 c2d2 = this.A00;
        if (c2d2 != null) {
            Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2);
            if (bitmapA0D != null) {
                try {
                    canvas.drawBitmap(bitmapA0D, 0.0f, 0.0f, (Paint) null);
                } finally {
                    C2D2.A04(this.A00);
                    this.A00 = null;
                }
            }
        }
    }

    @Override // p000X.InterfaceC44578Kyy
    public void APa(Canvas canvas) {
    }

    @Override // p000X.InterfaceC44578Kyy
    public Bitmap.Config AbW() {
        C2D2 c2d2 = this.A00;
        if (c2d2 != null) {
            c2d2.A09();
        }
        return Bitmap.Config.ARGB_8888;
    }

    @Override // p000X.InterfaceC44578Kyy
    public int getHeight() {
        Bitmap bitmapA0D;
        C2D2 c2d2 = this.A00;
        if (c2d2 == null || (bitmapA0D = AbstractC22353AkE.A0D(c2d2)) == null) {
            return 0;
        }
        return bitmapA0D.getHeight();
    }

    @Override // p000X.InterfaceC44578Kyy
    public int getWidth() {
        Bitmap bitmapA0D;
        C2D2 c2d2 = this.A00;
        if (c2d2 == null || (bitmapA0D = AbstractC22353AkE.A0D(c2d2)) == null) {
            return 0;
        }
        return bitmapA0D.getWidth();
    }
}
