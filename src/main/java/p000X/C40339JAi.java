package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.JAi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40339JAi {
    public Animator A00;
    public C36871Heg A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public List A06;
    public List A07;

    public final void A00() {
        Animator animator = this.A00;
        if (animator != null) {
            C0ID.A00(animator);
        }
    }

    public final void A01(C118825ig c118825ig) {
        Object objA0E;
        Object objA0E2;
        Animator animator;
        C24750yX.A0G(c118825ig, 0);
        String str = this.A05;
        C24750yX.A0G(str, 0);
        Map map = JIG.A00;
        C36871Heg c36871Heg = (C36871Heg) map.get(str);
        if (c36871Heg == null || (objA0E = c36871Heg.A00(null, C44871L9k.A01)) == null) {
            objA0E = C05A.A0E();
        }
        String str2 = this.A03;
        C24750yX.A0G(str2, 0);
        C36871Heg c36871Heg2 = (C36871Heg) map.get(str2);
        if (c36871Heg2 == null || (objA0E2 = c36871Heg2.A00(null, C44871L9k.A01)) == null) {
            objA0E2 = C05A.A0E();
        }
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(objA0E, 0);
        c36443HSz.A03(objA0E2);
        C44871L9k c44871L9kA00 = C36443HSz.A00(c36443HSz);
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        try {
            Object objA00 = this.A01.A00(null, c44871L9kA00);
            if (!(objA00 instanceof Animator) || (animator = (Animator) objA00) == null) {
                AbstractC36971HgL.A02("BloksScreenTransition", AbstractC10760Rg.A12("Failed to create transition animator from ", this.A04, " to ", this.A02, ". The expression returned null."));
                animator = valueAnimatorOfFloat;
            }
            C24750yX.A0F(animator);
        } catch (RuntimeException e) {
            String strA12 = AbstractC10760Rg.A12("Failed to create transition animator from ", this.A04, " to ", this.A02, " due to exception.");
            C36624HaZ c36624HaZ = this.A01.A00;
            AbstractC36971HgL.A00(c36624HaZ != null ? c36624HaZ.A03 : null, "BloksScreenTransition", strA12, e);
            C24750yX.A0F(valueAnimatorOfFloat);
            animator = valueAnimatorOfFloat;
        }
        this.A00 = animator;
        animator.addListener(new Hh5(1, c118825ig, this, c118825ig.A02.Abr().AZ8()));
    }

    public final void A02(Function0 function0) {
        this.A06.add(function0);
    }
}
