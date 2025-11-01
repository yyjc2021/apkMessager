package p000X;

import android.view.ViewPropertyAnimator;
import android.widget.ImageButton;
import android.widget.ProgressBar;

/* renamed from: X.RTe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54925RTe implements Runnable {
    public static final String __redex_internal_original_name = "DefaultCaptureOverlayFragment$setShutterEnabled$1";
    public final /* synthetic */ C39017Iep A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;

    public RunnableC54925RTe(C39017Iep c39017Iep, boolean z, boolean z2) {
        this.A00 = c39017Iep;
        this.A02 = z;
        this.A01 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        C39017Iep c39017Iep = this.A00;
        ImageButton imageButton = c39017Iep.A03;
        C24750yX.A0F(imageButton);
        boolean z = this.A02;
        imageButton.setEnabled(z);
        if (!z) {
            ImageButton imageButton2 = c39017Iep.A03;
            C24750yX.A0F(imageButton2);
            if (imageButton2.getVisibility() != 0) {
                boolean z2 = this.A01;
                ProgressBar progressBar = c39017Iep.A07;
                if (!z2) {
                    ECH.A1C(progressBar);
                    return;
                } else {
                    C24750yX.A0F(progressBar);
                    viewPropertyAnimatorWithEndAction = progressBar.animate().alpha(0.0f).withEndAction(new RNM(c39017Iep));
                }
            } else {
                if (((P4h) c39017Iep).A05 || ((P4h) c39017Iep).A04) {
                    return;
                }
                ProgressBar progressBar2 = c39017Iep.A07;
                C24750yX.A0F(progressBar2);
                progressBar2.setVisibility(0);
                if (!this.A01) {
                    return;
                }
                ProgressBar progressBar3 = c39017Iep.A07;
                C24750yX.A0F(progressBar3);
                viewPropertyAnimatorWithEndAction = progressBar3.animate().alpha(1.0f);
            }
        }
        viewPropertyAnimatorWithEndAction.start();
    }
}
