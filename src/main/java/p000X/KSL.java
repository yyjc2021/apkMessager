package p000X;

import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class KSL implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewVideoAttachmentView$enterFullScreenWithoutAnimation$1";
    public final /* synthetic */ C138126dU A00;

    public KSL(C138126dU c138126dU) {
        this.A00 = c138126dU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C138126dU c138126dU = this.A00;
        CallerContext callerContext = C138126dU.A1h;
        C113475Ty c113475Ty = c138126dU.A0v;
        if (c113475Ty == null) {
            str = "fullScreenSpring";
        } else {
            c113475Ty.A07(1.0d);
            c113475Ty.A06(1.0d);
            c113475Ty.A02();
            c138126dU.A1B = true;
            Handler handler = c138126dU.A07;
            if (handler == null) {
                return;
            }
            Runnable runnable = c138126dU.A16;
            if (runnable != null) {
                handler.post(runnable);
                return;
            }
            str = "updateVideoProgressRunnable";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
