package p000X;

import com.facebook.rsys.rtc.RSVideoFrame;
import org.webrtc.VideoFrame;

/* renamed from: X.AbX, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21858AbX extends VideoFrame {
    public RSVideoFrame A00;

    @Override // org.webrtc.VideoFrame, org.webrtc.RefCounted
    public void release() {
        this.A00.release();
    }

    @Override // org.webrtc.VideoFrame, org.webrtc.RefCounted
    public void retain() {
        this.A00.retain();
    }
}
