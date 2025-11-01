package p000X;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;

/* renamed from: X.LDs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC44948LDs implements Runnable {
    public static final String __redex_internal_original_name = "CdsScreenLoadingViewHandler$hideLoadingView$1";
    public final /* synthetic */ C36858HeT A00;

    public RunnableC44948LDs(C36858HeT c36858HeT) {
        this.A00 = c36858HeT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = this.A00.A00;
        if (frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(frameLayout);
                frameLayout.removeAllViews();
            }
        }
    }
}
