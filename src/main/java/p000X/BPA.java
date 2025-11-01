package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BPA extends AbstractC36457HTv {
    public int A03 = 20;
    public float A00 = 4.0f;
    public float A01 = 0.3f;
    public int A02 = 2;
    public int A04 = 1593835520;

    public BPA() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("fadeawayblur:radius=");
        sbA0k.append(this.A03);
        sbA0k.append(":downscale=");
        sbA0k.append(this.A00);
        return new L7M(sbA0k.toString());
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        boolean zA0Q = C24750yX.A0Q(0, bitmap, c4ku);
        float width = bitmap.getWidth();
        float f = this.A00;
        C2D2 c2d2A03 = c4ku.A03((int) (width / f), (int) (bitmap.getHeight() / f));
        float f2 = 1.0f - this.A01;
        try {
            Paint paint = new Paint(zA0Q ? 1 : 0);
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A03);
            Canvas canvas = new Canvas(bitmapA0C);
            Rect rect = new Rect(0, (int) (bitmapA0C.getHeight() * f2), bitmapA0C.getWidth(), bitmapA0C.getHeight());
            Rect rect2 = new Rect(0, (int) (bitmap.getHeight() * f2), bitmap.getWidth(), bitmap.getHeight());
            paint.setColorFilter(new PorterDuffColorFilter(this.A04, PorterDuff.Mode.SRC_ATOP));
            canvas.drawBitmap(bitmap, rect2, rect, paint);
            NativeBlurFilter.iterativeBoxBlur(bitmapA0C, this.A02, this.A03);
            C2D2 c2d2A07 = c2d2A03.A07();
            C24750yX.A0F(c2d2A07);
            c2d2A03.close();
            return c2d2A07;
        } catch (Throwable th) {
            C2D2.A04(c2d2A03);
            throw th;
        }
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public String getName() {
        Map map = C08O.A03;
        String strA01 = AbstractC069208n.A01(BPA.class);
        return strA01 == null ? "FadeAwayBlurPostprocessor" : strA01;
    }
}
