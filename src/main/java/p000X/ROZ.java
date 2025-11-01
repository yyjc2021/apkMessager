package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;

/* loaded from: classes10.dex */
public final class ROZ implements Runnable {
    public static final String __redex_internal_original_name = "ConversionKt$toWebrtc$2";
    public final /* synthetic */ VideoFrame.I420Buffer A00;

    public ROZ(VideoFrame.I420Buffer i420Buffer) {
        this.A00 = i420Buffer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.release();
    }
}
