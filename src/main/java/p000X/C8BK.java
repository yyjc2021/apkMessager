package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.8BK */
/* loaded from: classes5.dex */
public final class C8BK {
    public final C273418w A00 = C273518x.A00(16494);

    public final void A00(ThreadKey threadKey, String str) {
        C0M4 c0m4 = this.A00.A00;
        ((QuickPerformanceLogger) c0m4.get()).markerStart(431690632);
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(431690632, "entry_point_clicked", str);
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(431690632, "thread_type", ThreadKey.A0Y(threadKey) ? "e2ee" : "open");
    }
}
