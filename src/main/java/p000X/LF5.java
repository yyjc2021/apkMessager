package p000X;

import android.animation.ValueAnimator;
import android.view.View;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollActionBehavior;
import com.facebook.messaging.threadview.overscroll.p069ui.OverScrollIndicator;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LF5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2700$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public LF5(Object obj, Object obj2, int i) {
        this.f2700$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TC7 tc7;
        switch (this.f2700$t) {
            case 3:
                C24750yX.A0G(valueAnimator, 0);
                float fA00 = AbstractC22361AkM.A00(valueAnimator);
                OverScrollActionBehavior overScrollActionBehavior = (OverScrollActionBehavior) this.A01;
                overScrollActionBehavior.A05((int) (-(overScrollActionBehavior.A04 - fA00)));
                ((View) this.A00).setY(fA00);
                float fMin = Math.min(1.0f, (overScrollActionBehavior.A04 - fA00) / overScrollActionBehavior.A06);
                overScrollActionBehavior.A0A = fMin;
                OverScrollIndicator overScrollIndicator = overScrollActionBehavior.A0H;
                if (overScrollIndicator == null) {
                    throw AnonymousClass001.A0O();
                }
                overScrollIndicator.A03(fMin);
                return;
            case 4:
                ((NMD) this.A00).A02.D0x(AnonymousClass001.A01(valueAnimator.getAnimatedValue()));
                return;
            case 5:
                C24750yX.A0G(valueAnimator, 0);
                float fA002 = AbstractC22361AkM.A00(valueAnimator);
                C56359S3c c56359S3c = (C56359S3c) this.A01;
                C57222Sj8 c57222Sj8 = (C57222Sj8) this.A00;
                C56359S3c.A02(c57222Sj8, c56359S3c, fA002);
                if (fA002 <= 0.95f || (tc7 = c57222Sj8.A0D) == null || c56359S3c.A01.hasMessages(1, c57222Sj8)) {
                    return;
                }
                C56359S3c.A04(c57222Sj8, c56359S3c, tc7);
                return;
            default:
                C24750yX.A0G(valueAnimator, 0);
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A04(valueAnimator, 0);
                AbstractC36680HbT.A00((C36624HaZ) this.A00, c36443HSz.A01(), (InterfaceC44543KyP) this.A01);
                return;
        }
    }
}
