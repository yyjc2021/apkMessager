package p000X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* renamed from: X.IaM */
/* loaded from: classes8.dex */
public final class C38807IaM extends AbstractC190188xX {

    /* renamed from: $t */
    public final int f2257$t;
    public final Object A00;

    public C38807IaM(Object obj, int i) {
        this.f2257$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC190188xX
    public void A01() {
        int i;
        int i2;
        float translationY;
        if (this.f2257$t == 0) {
            C41637Jkt c41637Jkt = (C41637Jkt) this.A00;
            C0M4 c0m4 = c41637Jkt.A01;
            if (((C8J7) c0m4.get()).A0C || c41637Jkt.A00 == null) {
                return;
            }
            Integer num = ((C8J7) c0m4.get()).A07;
            C41723JmT c41723JmT = c41637Jkt.A00;
            C24750yX.A0F(c41723JmT);
            C6IC c6icA01 = c41723JmT.A01();
            if (num != C0RG.A00 || c6icA01 == null) {
                return;
            }
            c6icA01.A0A(new C6IH(false));
            return;
        }
        AbstractC39237Ik9 abstractC39237Ik9 = (AbstractC39237Ik9) this.A00;
        boolean z = abstractC39237Ik9.A0L.A07.intValue() != 0;
        AnimatorSet animatorSet = abstractC39237Ik9.A06;
        if (animatorSet == null || !animatorSet.isRunning()) {
            if (abstractC39237Ik9.A0O) {
                if (!z) {
                    return;
                }
            } else if (z) {
                return;
            }
            AbstractC39237Ik9.A03(abstractC39237Ik9, true);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (!z) {
                i = 0;
                i2 = abstractC39237Ik9.A01;
            } else {
                i = abstractC39237Ik9.A01;
                i2 = 0;
            }
            ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(i, i2);
            C36458HTw.A03(valueAnimatorA0R, abstractC39237Ik9, 38);
            arrayListA0t.add(valueAnimatorA0R);
            float f = 1.0f;
            float f2 = 0.0f;
            if (z) {
                f2 = 1.0f;
                f = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
            valueAnimatorOfFloat.setDuration(250L);
            C36458HTw.A03(valueAnimatorOfFloat, abstractC39237Ik9, 39);
            arrayListA0t.add(valueAnimatorOfFloat);
            int i3 = abstractC39237Ik9.A00;
            int i4 = ((C8GR) abstractC39237Ik9.A0J).A06 + abstractC39237Ik9.A0L.A00 + abstractC39237Ik9.A02;
            int i5 = i3 < i4 ? ((i4 - i3) / 2) - abstractC39237Ik9.A05 : 0;
            float f3 = 0.0f;
            if (z) {
                translationY = abstractC39237Ik9.A08.getTranslationY();
            } else {
                translationY = 0.0f;
                f3 = i5;
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(translationY, f3);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.addUpdateListener(new C42061Jum(valueAnimatorOfFloat2, abstractC39237Ik9, 2));
            arrayListA0t.add(valueAnimatorOfFloat2);
            float f4 = 0.55f;
            float f5 = 0.0f;
            if (z) {
                f5 = 0.55f;
                f4 = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f5, f4);
            valueAnimatorOfFloat3.setDuration(250L);
            valueAnimatorOfFloat3.addUpdateListener(new C42060Jul(2, abstractC39237Ik9, z));
            arrayListA0t.add(valueAnimatorOfFloat3);
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            abstractC39237Ik9.A06 = animatorSetA0Q;
            animatorSetA0Q.playTogether(arrayListA0t);
            AnimatorSet animatorSet2 = abstractC39237Ik9.A06;
            if (animatorSet2 != null) {
                animatorSet2.setDuration(250L);
            }
            AnimatorSet animatorSet3 = abstractC39237Ik9.A06;
            if (animatorSet3 != null) {
                animatorSet3.addListener(new C42043JuU(3, abstractC39237Ik9, z));
            }
            AnimatorSet animatorSet4 = abstractC39237Ik9.A06;
            if (animatorSet4 != null) {
                C0ID.A00(animatorSet4);
            }
        }
    }
}
