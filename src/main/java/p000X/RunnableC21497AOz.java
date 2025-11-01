package p000X;

import android.view.MotionEvent;
import androidx.compose.p002ui.platform.AndroidComposeView;

/* renamed from: X.AOz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21497AOz implements Runnable {
    public static final String __redex_internal_original_name = "AndroidComposeView$resendMotionEventRunnable$1";
    public final /* synthetic */ AndroidComposeView A00;

    public RunnableC21497AOz(AndroidComposeView androidComposeView) {
        this.A00 = androidComposeView;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        int i;
        AndroidComposeView androidComposeView = this.A00;
        androidComposeView.removeCallbacks(this);
        MotionEvent motionEvent = androidComposeView.A03;
        if (motionEvent != null) {
            boolean z = motionEvent.getToolType(0) == 3;
            int actionMasked = motionEvent.getActionMasked();
            if ((z && actionMasked == 10) || actionMasked == 1) {
                return;
            }
            if (actionMasked != 7) {
                i = actionMasked == 9 ? 7 : 2;
            }
            AndroidComposeView.A06(motionEvent, androidComposeView, i, androidComposeView.A01, false);
        }
    }
}
