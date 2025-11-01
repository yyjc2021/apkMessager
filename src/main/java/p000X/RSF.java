package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;

/* loaded from: classes10.dex */
public final class RSF implements Runnable {
    public static final String __redex_internal_original_name = "FrameVideoInputImpl$onFrame$1";
    public final /* synthetic */ VideoFrame A00;
    public final /* synthetic */ C51860P6t A01;

    public RSF(VideoFrame videoFrame, C51860P6t c51860P6t) {
        this.A01 = c51860P6t;
        this.A00 = videoFrame;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51860P6t c51860P6t = this.A01;
        if (c51860P6t.A03) {
            VideoFrame videoFrame = c51860P6t.A00;
            if (videoFrame != null) {
                videoFrame.release();
            }
            c51860P6t.A00 = this.A00;
            c51860P6t.A01.A04.A05(c51860P6t, false);
        }
    }
}
