package p000X;

import android.view.inputmethod.InputMethodManager;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;

/* renamed from: X.DgG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28755DgG implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapViewerFragment$onSwipeUp$1";
    public final /* synthetic */ InputMethodManager A00;
    public final /* synthetic */ MsgrQuicksnapViewerFragment A01;

    public RunnableC28755DgG(InputMethodManager inputMethodManager, MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment) {
        this.A00 = inputMethodManager;
        this.A01 = msgrQuicksnapViewerFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputMethodManager inputMethodManager = this.A00;
        MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = this.A01;
        if (inputMethodManager.showSoftInput(msgrQuicksnapViewerFragment.A02, 0)) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 0);
        inputMethodManager.showSoftInput(msgrQuicksnapViewerFragment.A02, 2);
    }
}
