package p000X;

import com.facebook.widget.framerateprogressbar.FrameRateProgressBar;

/* loaded from: classes9.dex */
public final class O9A implements Runnable {
    public static final String __redex_internal_original_name = "FrameRateProgressBar$invalidateRunnable$1";
    public final /* synthetic */ FrameRateProgressBar A00;

    public O9A(FrameRateProgressBar frameRateProgressBar) {
        this.A00 = frameRateProgressBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameRateProgressBar.A00(this.A00);
    }
}
