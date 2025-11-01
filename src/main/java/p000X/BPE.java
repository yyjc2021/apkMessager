package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;

/* loaded from: classes6.dex */
public final class BPE extends AbstractC36457HTv {
    public final float A00;
    public final int A01;
    public final int A02;
    public final Paint A03;
    public final InterfaceC90034Hy A04;

    public /* synthetic */ BPE(int i, int i2, int i3) {
        i = (i3 & 1) != 0 ? 20 : i;
        i2 = (i3 & 4) != 0 ? 335544320 : i2;
        this.A01 = i;
        this.A00 = 4.0f;
        this.A02 = i2;
        this.A03 = new Paint(1);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("tintblur:tint=");
        sbA0k.append(i2);
        sbA0k.append(":radius=");
        sbA0k.append(i);
        sbA0k.append(":downscale=");
        sbA0k.append(4.0f);
        this.A04 = new L7M(sbA0k.toString());
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return this.A04;
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        C18O.A1K(bitmap, 0, c4ku);
        float width = bitmap.getWidth();
        float f = this.A00;
        C2D2 c2d2A03 = c4ku.A03((int) (width / f), (int) (bitmap.getHeight() / f));
        try {
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A03);
            Canvas canvas = new Canvas(bitmapA0C);
            Rect rectA0G = AbstractC93754aD.A0G(bitmapA0C, 0);
            Paint paint = this.A03;
            paint.setColorFilter(new PorterDuffColorFilter(this.A02, PorterDuff.Mode.SRC_ATOP));
            canvas.drawBitmap(bitmap, (Rect) null, rectA0G, paint);
            NativeBlurFilter.iterativeBoxBlur(bitmapA0C, 2, this.A01);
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
        return "MetaAiTintAndBlurPostprocessor";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BPE() {
        int i = 0;
        this(i, i, 7);
    }
}
