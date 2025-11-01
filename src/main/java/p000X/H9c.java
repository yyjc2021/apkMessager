package p000X;

import android.widget.ProgressBar;

/* loaded from: classes7.dex */
public final class H9c implements Runnable {
    public static final String __redex_internal_original_name = "MontageAdViewerPageFragment$hideLoadingIndicatorRunnable$1";
    public final /* synthetic */ EWA A00;

    public H9c(EWA ewa) {
        this.A00 = ewa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProgressBar progressBar = this.A00.A02;
        if (progressBar == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        progressBar.setVisibility(8);
    }
}
