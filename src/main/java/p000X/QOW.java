package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class QOW {
    public Canvas A00;
    public C2D2 A01;
    public final int A02;
    public final int A03;
    public final C2D2 A04;
    public final C273418w A05 = C273518x.A00(114692);
    public final C273418w A06 = C273518x.A00(32821);
    public final Drawable A07;

    public QOW(C2D2 c2d2) {
        this.A04 = c2d2;
        if (!(c2d2.A09() instanceof C5H0)) {
            throw AnonymousClass001.A0P("Trying to init AnimatedImageDrawableHolder on a non-animated image");
        }
        Object objA09 = c2d2.A09();
        C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableAnimatedImage");
        C5H0 c5h0 = (C5H0) objA09;
        Drawable drawableAK8 = ((C54J) C273418w.A0D(this.A05)).AK8(c5h0);
        if (drawableAK8 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A07 = drawableAK8;
        this.A03 = c5h0.getWidth();
        this.A02 = c5h0.getHeight();
    }

    public final C2D2 A00(long j) {
        int millis = (int) (TimeUnit.MICROSECONDS.toMillis(j) % 10001);
        Drawable drawable = this.A07;
        drawable.setLevel(millis);
        C2D2 c2d2 = this.A01;
        if (c2d2 == null || !c2d2.A0A()) {
            C2D2 c2d2A03 = ((C4KU) C273418w.A0D(this.A06)).A03(this.A03, this.A02);
            this.A01 = c2d2A03;
            this.A00 = AbstractC22360AkL.A0D(c2d2A03);
        }
        C2D2 c2d22 = this.A01;
        if (c2d22 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC22353AkE.A0D(c2d22).eraseColor(0);
        Canvas canvas = this.A00;
        if (canvas == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        drawable.draw(canvas);
        C2D2 c2d23 = this.A01;
        if (c2d23 != null) {
            return c2d23.A07();
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
