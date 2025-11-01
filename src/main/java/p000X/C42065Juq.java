package p000X;

import android.animation.ValueAnimator;

/* renamed from: X.Juq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42065Juq implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C45441zC A01;
    public final /* synthetic */ C45441zC A02;
    public final /* synthetic */ C38519IOm A03;

    public C42065Juq(C45441zC c45441zC, C45441zC c45441zC2, C38519IOm c38519IOm, int i) {
        this.A02 = c45441zC;
        this.A03 = c38519IOm;
        this.A00 = i;
        this.A01 = c45441zC2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        float fA00 = AbstractC22361AkM.A00(valueAnimator);
        C45441zC c45441zC = this.A02;
        EnumC39872IwH enumC39872IwH = this.A03.A01;
        float f = enumC39872IwH.multiplier * (1.0f - fA00);
        float f2 = this.A00;
        AbstractC22354AkF.A1M(c45441zC, f * f2);
        AbstractC22354AkF.A1M(this.A01, enumC39872IwH.multiplier * (-fA00) * f2);
    }
}
