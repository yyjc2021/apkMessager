package p000X;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateInterpolator;

/* renamed from: X.KaH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43173KaH implements Runnable {
    public static final String __redex_internal_original_name = "CyclingComponent$render$1$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ AnimatorListenerAdapter A01;
    public final /* synthetic */ C45441zC A02;
    public final /* synthetic */ C45441zC A03;
    public final /* synthetic */ C45441zC A04;
    public final /* synthetic */ C45441zC A05;
    public final /* synthetic */ C1075453g A06;
    public final /* synthetic */ C1075453g A07;
    public final /* synthetic */ C1075453g A08;
    public final /* synthetic */ C38519IOm A09;

    public RunnableC43173KaH(AnimatorListenerAdapter animatorListenerAdapter, C45441zC c45441zC, C45441zC c45441zC2, C45441zC c45441zC3, C45441zC c45441zC4, C1075453g c1075453g, C1075453g c1075453g2, C1075453g c1075453g3, C38519IOm c38519IOm, int i) {
        this.A09 = c38519IOm;
        this.A08 = c1075453g;
        this.A05 = c45441zC;
        this.A03 = c45441zC2;
        this.A00 = i;
        this.A01 = animatorListenerAdapter;
        this.A06 = c1075453g2;
        this.A04 = c45441zC3;
        this.A07 = c1075453g3;
        this.A02 = c45441zC4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C38519IOm c38519IOm = this.A09;
        C1075453g c1075453g = this.A08;
        C45441zC c45441zC = this.A05;
        C45441zC c45441zC2 = this.A03;
        int i = this.A00;
        AnimatorListenerAdapter animatorListenerAdapter = this.A01;
        AbstractC22361AkM.A1K(c1075453g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        AbstractC36437HSs.A19(valueAnimatorOfFloat);
        valueAnimatorOfFloat.addUpdateListener(new C42065Juq(c45441zC, c45441zC2, c38519IOm, i));
        valueAnimatorOfFloat.addListener(animatorListenerAdapter);
        C0ID.A00(valueAnimatorOfFloat);
        c1075453g.A01(valueAnimatorOfFloat);
        C1075453g c1075453g2 = this.A06;
        C45441zC c45441zC3 = this.A04;
        AbstractC22361AkM.A1K(c1075453g2);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(300L);
        C36458HTw.A03(valueAnimatorOfFloat2, c45441zC3, 50);
        valueAnimatorOfFloat2.setInterpolator(new C43511vg());
        C0ID.A00(valueAnimatorOfFloat2);
        c1075453g2.A01(valueAnimatorOfFloat2);
        C1075453g c1075453g3 = this.A07;
        C45441zC c45441zC4 = this.A02;
        AbstractC22361AkM.A1K(c1075453g3);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(300L);
        C36458HTw.A03(valueAnimatorOfFloat3, c45441zC4, 51);
        valueAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
        C0ID.A00(valueAnimatorOfFloat3);
        c1075453g3.A01(valueAnimatorOfFloat3);
    }
}
