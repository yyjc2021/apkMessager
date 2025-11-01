package p000X;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public final class KQZ implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenNativeLoadingViewHandler$hideLoadingView$1";
    public final /* synthetic */ JSS A00;

    public KQZ(JSS jss) {
        this.A00 = jss;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.A00.A02;
        if (frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(frameLayout);
                frameLayout.removeAllViews();
            }
        }
    }
}
