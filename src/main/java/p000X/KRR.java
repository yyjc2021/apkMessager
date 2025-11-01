package p000X;

import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes8.dex */
public final class KRR implements Runnable {
    public static final String __redex_internal_original_name = "ExpandableBottomSheetView$ensurePopOutContainerRemoved$2$viewRemovalRunnable$1";
    public final /* synthetic */ C39187IiC A00;

    public KRR(C39187IiC c39187IiC) {
        this.A00 = c39187IiC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39187IiC c39187IiC = this.A00;
        ViewParent parent = c39187IiC.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(c39187IiC);
        }
    }
}
