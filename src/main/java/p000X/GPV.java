package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes7.dex */
public final class GPV {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public static final QuickPerformanceLogger A00(GPV gpv) {
        return C273418w.A0C(gpv.A00);
    }

    public static final void A01(ThreadKey threadKey, GPV gpv, Integer num) {
        C273418w.A0C(gpv.A00).markerEnd(554175916, (short) 4);
        C273418w.A0C(gpv.A00).markerStart(554175916, true);
        C273418w.A0C(gpv.A00).markerAnnotate(554175916, "thread_key", threadKey.A0z());
        C273418w.A0C(gpv.A00).markerAnnotate(554175916, "launch_type", num.intValue() != 0 ? "fragment" : "activity");
    }
}
