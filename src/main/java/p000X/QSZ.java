package p000X;

import android.media.MediaDrm;
import android.media.metrics.LogSessionId;

/* loaded from: classes10.dex */
public abstract class QSZ {
    public static void A00(MediaDrm mediaDrm, C6M5 c6m5, byte[] bArr) {
        LogSessionId logSessionIdA00 = c6m5.A00();
        if (logSessionIdA00.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
        AbstractC116205dI.A01(playbackComponent);
        playbackComponent.setLogSessionId(logSessionIdA00);
    }

    public static boolean A01(MediaDrm mediaDrm, String str) {
        return mediaDrm.requiresSecureDecoder(str);
    }
}
