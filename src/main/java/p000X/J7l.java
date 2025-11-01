package p000X;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes8.dex */
public final class J7l {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public View A08;
    public View A09;
    public C40995JaQ A0A;
    public JMP A0B;
    public C41971Jsi A0C;
    public boolean A0D;
    public AnimatorSet A0E;

    public final void A00(boolean z) {
        ValueAnimator valueAnimatorA0R;
        int i;
        int i2;
        int i3;
        int i4;
        ValueAnimator valueAnimatorA0R2;
        int i5;
        int i6;
        View viewA01;
        View viewA012;
        int iA04;
        int iA042;
        AnimatorSet animatorSet = this.A0E;
        if (animatorSet == null || !animatorSet.isRunning()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C40995JaQ c40995JaQ = this.A0A;
            if (c40995JaQ == null || (viewA012 = c40995JaQ.A01(c40995JaQ.A03.A0I())) == null) {
                valueAnimatorA0R = null;
            } else {
                boolean z2 = !z;
                if (z2) {
                    iA04 = 0;
                    iA042 = AbstractC165627oS.A04(viewA012.getContext());
                } else {
                    iA04 = AbstractC165627oS.A04(viewA012.getContext());
                    iA042 = 0;
                }
                valueAnimatorA0R = AbstractC36437HSs.A0R(iA04, iA042);
                valueAnimatorA0R.setDuration(250L);
                C36458HTw.A03(valueAnimatorA0R, viewA012, 18);
                valueAnimatorA0R.addListener(new C42043JuU(2, viewA012, z2));
            }
            arrayListA0t.add(valueAnimatorA0R);
            C40995JaQ c40995JaQ2 = this.A0A;
            ValueAnimator valueAnimatorOfFloat = null;
            if (c40995JaQ2 != null && (viewA01 = c40995JaQ2.A01(c40995JaQ2.A03.A0I())) != null) {
                float f = 1.0f;
                float f2 = 0.0f;
                if (z) {
                    f2 = 1.0f;
                    f = 0.0f;
                }
                float[] fArrA1a = AbstractC36436HSr.A1a(f2, 2);
                fArrA1a[1] = f;
                valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1a);
                valueAnimatorOfFloat.setDuration(250L);
                valueAnimatorOfFloat.addUpdateListener(new C42058Juj(viewA01, this, z));
                valueAnimatorOfFloat.addListener(new C42047JuY(1, viewA01, this, z));
            }
            arrayListA0t.add(valueAnimatorOfFloat);
            if (z) {
                i = this.A06;
                i2 = this.A05;
                i3 = -16777216;
                i4 = -16777216;
            } else {
                i = -16777216;
                i2 = -16777216;
                i3 = this.A06;
                i4 = this.A05;
            }
            ArgbEvaluator argbEvaluator = new ArgbEvaluator();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(250L);
            valueAnimatorOfFloat2.addUpdateListener(new C42066Jur(argbEvaluator, this, i, i3, i2, i4));
            arrayListA0t.add(valueAnimatorOfFloat2);
            if (this.A09 != null) {
                if (z) {
                    i5 = this.A07;
                    i6 = 0;
                } else {
                    i5 = 0;
                    i6 = this.A07;
                }
                valueAnimatorA0R2 = AbstractC36437HSs.A0R(i5, i6);
                valueAnimatorA0R2.setDuration(250L);
                C36458HTw.A03(valueAnimatorA0R2, this, 17);
                valueAnimatorA0R2.addListener(new C42043JuU(1, this, z));
            } else {
                valueAnimatorA0R2 = null;
            }
            arrayListA0t.add(valueAnimatorA0R2);
            float f3 = 1.0f;
            float f4 = 0.0f;
            if (z) {
                f4 = 1.0f;
                f3 = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f4, f3);
            valueAnimatorOfFloat3.setDuration(250L);
            C36458HTw.A03(valueAnimatorOfFloat3, this, 16);
            valueAnimatorOfFloat3.addListener(new C42043JuU(0, this, z));
            arrayListA0t.add(valueAnimatorOfFloat3);
            Set setSingleton = Collections.singleton(null);
            C24750yX.A0C(setSingleton);
            arrayListA0t.removeAll(setSingleton);
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            this.A0E = animatorSetA0Q;
            animatorSetA0Q.playTogether(arrayListA0t);
            AnimatorSet animatorSet2 = this.A0E;
            C24750yX.A0F(animatorSet2);
            C0ID.A00(animatorSet2);
        }
    }
}
