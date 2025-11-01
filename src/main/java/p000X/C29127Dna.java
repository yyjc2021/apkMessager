package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dna */
/* loaded from: classes6.dex */
public final class C29127Dna extends C0RQ implements Function0 {
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29127Dna(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, boolean z) {
        super(0);
        this.A06 = obj;
        this.A05 = obj2;
        this.A07 = z;
        this.A03 = obj3;
        this.A02 = obj4;
        this.A04 = obj5;
        this.A00 = obj6;
        this.A01 = obj7;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.A07) {
            if (((C25106BqZ) this.A06).A08) {
                C25106BqZ.A05((C45441zC) this.A00, (C45441zC) this.A03, (C45441zC) this.A04, (C1075453g) this.A01, (C1075453g) this.A02, (C479229a) this.A05, 500L, 0L);
            } else {
                C45441zC c45441zC = (C45441zC) this.A00;
                C1075453g c1075453g = (C1075453g) this.A01;
                AbstractC22361AkM.A1K(c1075453g);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setStartDelay(0L);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.addUpdateListener(new C22808As2(c45441zC, 16));
                c1075453g.A01(valueAnimatorOfFloat);
                Animator animator = (Animator) AbstractC22352AkD.A0m(c1075453g);
                if (animator != null) {
                    C0ID.A00(animator);
                }
            }
        }
        return AbstractC22352AkD.A0K(C29679DwY.A00(this.A02, this.A01, 44));
    }
}
