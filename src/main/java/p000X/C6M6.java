package p000X;

import android.media.metrics.LogSessionId;

/* renamed from: X.6M6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6M6 {
    public LogSessionId A00 = LogSessionId.LOG_SESSION_ID_NONE;

    public void A00(LogSessionId logSessionId) {
        boolean zEquals = this.A00.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (zEquals) {
            this.A00 = logSessionId;
        } else {
            AbstractC116205dI.A06(zEquals);
            throw C0RU.createAndThrow();
        }
    }
}
