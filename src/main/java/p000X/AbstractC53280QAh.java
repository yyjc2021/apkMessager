package p000X;

import android.media.MediaDrm;
import android.media.metrics.LogSessionId;

/* renamed from: X.QAh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53280QAh {
    public static void A00(MediaDrm mediaDrm, QQp qQp, byte[] bArr) {
        LogSessionId logSessionIdA00 = qQp.A00();
        if (logSessionIdA00.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
        AbstractC116205dI.A01(playbackComponent);
        playbackComponent.setLogSessionId(logSessionIdA00);
    }
}
