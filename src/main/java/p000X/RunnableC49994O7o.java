package p000X;

import android.view.View;
import android.view.ViewManager;
import java.lang.ref.WeakReference;

/* renamed from: X.O7o */
/* loaded from: classes9.dex */
public final class RunnableC49994O7o implements Runnable {
    public static final String __redex_internal_original_name = "SadDataOverlayController$disposeOverlay$1";
    public final /* synthetic */ C48378N0w A00;

    public RunnableC49994O7o(C48378N0w c48378N0w) {
        this.A00 = c48378N0w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48378N0w c48378N0w = this.A00;
        WeakReference weakReference = c48378N0w.A00;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ViewManager viewManager = (ViewManager) C273418w.A0D(c48378N0w.A05);
        WeakReference weakReference2 = c48378N0w.A00;
        viewManager.removeView(weakReference2 != null ? (View) weakReference2.get() : null);
        c48378N0w.A00 = null;
    }
}
