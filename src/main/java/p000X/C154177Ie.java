package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;

/* renamed from: X.7Ie */
/* loaded from: classes4.dex */
public final class C154177Ie extends AbstractC36457HTv {
    public int A00;
    public int A01;
    public int A02;
    public Paint A03;

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("montage-blur-");
        sbA0k.append(this.A01);
        sbA0k.append(this.A00);
        return new L7M(AbstractC93734aB.A1A(sbA0k, this.A02));
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        boolean zA0U = C24750yX.A0U(bitmap, c4ku);
        int width = bitmap.getWidth() * bitmap.getHeight();
        int i = this.A02;
        double dSqrt = width > i ? Math.sqrt(i / width) : 1.0d;
        C2D2 c2d2A03 = c4ku.A03((int) (bitmap.getWidth() * dSqrt), (int) (bitmap.getHeight() * dSqrt));
        try {
            Bitmap bitmap2 = (Bitmap) c2d2A03.A09();
            new Canvas(bitmap2).drawBitmap(bitmap, (Rect) null, AbstractC93754aD.A0G(bitmap2, zA0U ? 1 : 0), this.A03);
            NativeBlurFilter.iterativeBoxBlur(bitmap2, this.A00, this.A01);
            C2D2 c2d2A08 = c2d2A03.A08();
            if (c2d2A08 == null) {
                c2d2A08 = c2d2A03;
            }
            c2d2A03.close();
            return c2d2A08;
        } catch (Throwable th) {
            C2D2.A04(c2d2A03);
            throw th;
        }
    }
}
