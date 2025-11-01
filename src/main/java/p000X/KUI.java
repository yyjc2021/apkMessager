package p000X;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public final class KUI implements Runnable {
    public static final String __redex_internal_original_name = "ImageFetchSubscriber$onNewResult$1";
    public final /* synthetic */ C1075753k A00;
    public final /* synthetic */ K59 A01;

    public KUI(C1075753k c1075753k, K59 k59) {
        this.A01 = k59;
        this.A00 = c1075753k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37127Hiy c37127Hiy = this.A01.A02;
        C41970Jsh c41970Jsh = c37127Hiy.A0L;
        int i = this.A00.A03.A01;
        ValueAnimator valueAnimator = c41970Jsh.A00;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        if (i == 0) {
            c41970Jsh.A0A.setAlpha(255);
        } else {
            int[] iArrA1Z = AbstractC36435HSq.A1Z();
            // fill-array-data instruction
            iArrA1Z[0] = 0;
            iArrA1Z[1] = 255;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArrA1Z);
            valueAnimatorOfInt.setDuration(i);
            valueAnimatorOfInt.addUpdateListener(c41970Jsh.A09);
            C0ID.A00(valueAnimatorOfInt);
            c41970Jsh.A00 = valueAnimatorOfInt;
        }
        C41970Jsh c41970Jsh2 = c37127Hiy.A0N;
        ValueAnimator valueAnimator2 = c41970Jsh2.A00;
        if (valueAnimator2 != null) {
            valueAnimator2.end();
        }
        if (i == 0) {
            c41970Jsh2.A0A.setAlpha(0);
            return;
        }
        int[] iArrA1Z2 = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z2[0] = 255;
        iArrA1Z2[1] = 0;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iArrA1Z2);
        valueAnimatorOfInt2.setDuration(i);
        valueAnimatorOfInt2.addUpdateListener(c41970Jsh2.A09);
        C36896Hf6.A00(valueAnimatorOfInt2, c41970Jsh2, 9);
        C0ID.A00(valueAnimatorOfInt2);
        c41970Jsh2.A00 = valueAnimatorOfInt2;
    }
}
