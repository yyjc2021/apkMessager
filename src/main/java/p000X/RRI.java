package p000X;

import android.widget.ProgressBar;

/* loaded from: classes10.dex */
public final class RRI implements Runnable {
    public static final String __redex_internal_original_name = "DefaultCaptureOverlayFragment$setDownloadingUiEnabled$1";
    public final /* synthetic */ C39017Iep A00;
    public final /* synthetic */ boolean A01;

    public RRI(C39017Iep c39017Iep, boolean z) {
        this.A01 = z;
        this.A00 = c39017Iep;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProgressBar progressBar;
        boolean z = this.A01;
        C39017Iep c39017Iep = this.A00;
        if (z) {
            ProgressBar progressBar2 = c39017Iep.A06;
            C24750yX.A0F(progressBar2);
            progressBar2.setVisibility(0);
            progressBar = c39017Iep.A07;
        } else {
            progressBar = c39017Iep.A06;
        }
        C24750yX.A0F(progressBar);
        progressBar.setVisibility(8);
    }
}
