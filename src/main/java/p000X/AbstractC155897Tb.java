package p000X;

import android.media.metrics.LogSessionId;

/* renamed from: X.7Tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC155897Tb {
    public static void A00(C6M5 c6m5, C6PI c6pi) {
        LogSessionId logSessionIdA00 = c6m5.A00();
        if (logSessionIdA00.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        c6pi.A01.setString("log-session-id", logSessionIdA00.getStringId());
    }
}
