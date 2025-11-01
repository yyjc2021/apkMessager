package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import com.facebook.orca.R$dimen.C01882;
import kotlin.jvm.functions.Function2;

/* renamed from: X.CxE */
/* loaded from: classes6.dex */
public final class C27547CxE {
    public boolean A00;
    public ValueAnimator A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final C45441zC A05;

    public C27547CxE(Context context, long j, long j2, long j3) {
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190071);
        this.A03 = dimensionPixelSize;
        float f = dimensionPixelSize / j;
        this.A04 = f;
        this.A02 = j3 * f;
        this.A05 = new C45441zC(Float.valueOf(j2 * f));
    }

    public final void A00(Function2 function2, float f, boolean z) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        float f2 = this.A03 - this.A02;
        if (f > f2) {
            f = f2;
        }
        ValueAnimator valueAnimator = this.A01;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.A01 = null;
        if (!z) {
            C45441zC c45441zC = this.A05;
            Float fValueOf = Float.valueOf(f);
            c45441zC.A00(fValueOf);
            if (function2 != null) {
                AbstractC22354AkF.A1Y(fValueOf, function2, true);
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(C18N.A00(this.A05.A00), f);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(new C43511vg());
        valueAnimatorOfFloat.addUpdateListener(new DBJ(function2, this, 7));
        valueAnimatorOfFloat.addListener(new DBF(valueAnimatorOfFloat, function2, 6));
        valueAnimatorOfFloat.addListener(new DBF(valueAnimatorOfFloat, function2, 5));
        C0ID.A00(valueAnimatorOfFloat);
        this.A01 = valueAnimatorOfFloat;
    }
}
