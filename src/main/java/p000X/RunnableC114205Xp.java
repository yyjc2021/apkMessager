package p000X;

import android.view.View;
import android.view.ViewManager;
import java.lang.ref.WeakReference;

/* renamed from: X.5Xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC114205Xp implements Runnable {
    public static final String __redex_internal_original_name = "PerfOverlayController$disposeOverlay$1";
    public final /* synthetic */ C104954w8 A00;

    public RunnableC114205Xp(C104954w8 c104954w8) {
        this.A00 = c104954w8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C104954w8 c104954w8 = this.A00;
        WeakReference weakReference = c104954w8.A00;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ViewManager viewManager = (ViewManager) C273418w.A0D(c104954w8.A05);
        WeakReference weakReference2 = c104954w8.A00;
        viewManager.removeView(weakReference2 != null ? (View) weakReference2.get() : null);
        c104954w8.A00 = null;
    }
}
