package p000X;

import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public final class KQY implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenErrorViewHandler$hideErrorView$1";
    public final /* synthetic */ C36859HeU A00;

    public KQY(C36859HeU c36859HeU) {
        this.A00 = c36859HeU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.A00.A00;
        if (frameLayout != null) {
            AbstractC36439HSu.A1B(frameLayout);
            frameLayout.removeAllViews();
        }
    }
}
