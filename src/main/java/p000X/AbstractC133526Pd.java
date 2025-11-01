package p000X;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* renamed from: X.6Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC133526Pd {
    public static void A00(AudioTrack audioTrack, C6M5 c6m5) {
        LogSessionId logSessionIdA00 = c6m5.A00();
        if (logSessionIdA00.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        audioTrack.setLogSessionId(logSessionIdA00);
    }
}
