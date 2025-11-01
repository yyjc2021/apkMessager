package p000X;

import android.widget.ProgressBar;

/* loaded from: classes10.dex */
public final class RNP implements Runnable {
    public static final String __redex_internal_original_name = "DefaultPhotoReviewFragment$loadImages$2$1";
    public final /* synthetic */ P4f A00;

    public RNP(P4f p4f) {
        this.A00 = p4f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P4f p4f = this.A00;
        ProgressBar progressBar = p4f.A0K;
        C24750yX.A0F(progressBar);
        progressBar.animate().alpha(0.0f).withEndAction(new RNO(p4f)).start();
    }
}
