package p000X;

import android.media.metrics.LogSessionId;

/* renamed from: X.6PK, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6PK {
    public static void A00(C6M5 c6m5, C6PI c6pi) {
        LogSessionId logSessionIdA00 = c6m5.A00();
        if (logSessionIdA00.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        c6pi.A01.setString("log-session-id", logSessionIdA00.getStringId());
    }
}
