package p000X;

import android.animation.ObjectAnimator;
import android.widget.ProgressBar;

/* loaded from: classes8.dex */
public final class KVB implements Runnable {
    public static final String __redex_internal_original_name = "DefaultCaptureOverlayFragment$setShutterProgressEnabled$1";
    public final /* synthetic */ C39017Iep A00;
    public final /* synthetic */ boolean A01;

    public KVB(C39017Iep c39017Iep, boolean z) {
        this.A01 = z;
        this.A00 = c39017Iep;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A01;
        C39017Iep c39017Iep = this.A00;
        if (!z) {
            ProgressBar progressBar = c39017Iep.A08;
            C24750yX.A0F(progressBar);
            AbstractC165627oS.A0I(progressBar).start();
            ObjectAnimator objectAnimator = c39017Iep.A00;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                ObjectAnimator objectAnimator2 = c39017Iep.A00;
                C24750yX.A0F(objectAnimator2);
                objectAnimator2.removeAllUpdateListeners();
                return;
            }
            return;
        }
        ProgressBar progressBar2 = c39017Iep.A08;
        C24750yX.A0F(progressBar2);
        progressBar2.setProgress(0);
        ProgressBar progressBar3 = c39017Iep.A08;
        C24750yX.A0F(progressBar3);
        AbstractC36438HSt.A0W(progressBar3).start();
        ObjectAnimator objectAnimator3 = c39017Iep.A00;
        if (objectAnimator3 != null) {
            objectAnimator3.addListener(c39017Iep.A0E);
            ObjectAnimator objectAnimator4 = c39017Iep.A00;
            C24750yX.A0F(objectAnimator4);
            C0ID.A00(objectAnimator4);
        }
    }
}
