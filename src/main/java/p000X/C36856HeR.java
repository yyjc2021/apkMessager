package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.widget.FrameLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HeR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36856HeR implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2180$t;
    public final int A00;
    public final Object A01;

    @NeverInline
    public C36856HeR(int i, int i2, Object obj) {
        this.f2180$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2180$t) {
            case 0:
                int iA02 = AbstractC36439HSu.A02(valueAnimator);
                AbstractC37346HoO abstractC37346HoO = (AbstractC37346HoO) this.A01;
                abstractC37346HoO.A00 = AnonymousClass001.A1P(iA02, this.A00);
                super/*android.widget.ProgressBar*/.setProgress(iA02);
                return;
            case 1:
                int iA022 = AbstractC36439HSu.A02(valueAnimator);
                LDY ldy = (LDY) this.A01;
                FrameLayout frameLayout = ldy.A05;
                if (frameLayout != null) {
                    frameLayout.setForeground(AbstractC22352AkD.A06(iA022));
                }
                if (iA022 == this.A00) {
                    ldy.A00 = iA022;
                    return;
                }
                return;
            default:
                C24750yX.A0G(valueAnimator, 0);
                C36854HeP c36854HeP = (C36854HeP) this.A01;
                TimeInterpolator timeInterpolator = C36854HeP.A09;
                Paint paint = c36854HeP.A01;
                int i = this.A00;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    throw C0RU.createAndThrow();
                }
                paint.setColor(AbstractC36835He4.A00(i, ((Number) animatedValue).floatValue()));
                c36854HeP.invalidateSelf();
                return;
        }
    }
}
