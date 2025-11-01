package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import com.meta.wearable.warp.core.utils.logging.WarpLog;

/* renamed from: X.P6v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51862P6v extends AbstractC54591RCk {
    public void A01(C52407Pmn c52407Pmn) {
        C51860P6t c51860P6t = (C51860P6t) this;
        VideoFrame videoFrame = c52407Pmn.A00;
        if (videoFrame == null) {
            WarpLog.Companion.m486w("Hera.FrameVideoInput", "Dropping frame. Only HeraCoreVideoFrame is supported at the moment.", (Throwable) null);
        } else {
            videoFrame.retain();
            c51860P6t.A01.A04.A01().post(new RSF(videoFrame, c51860P6t));
        }
    }
}
