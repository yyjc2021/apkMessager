package p000X;

import com.facebook.rsys.camera.gen.CameraApi;
import com.facebook.rsys.litecamera.LiteCameraProxy;
import com.facebook.rsys.rtc.RSVideoFrame;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* renamed from: X.RbJ */
/* loaded from: classes10.dex */
public final class C55153RbJ implements VideoSink {
    public final /* synthetic */ LiteCameraProxy A00;

    public C55153RbJ(LiteCameraProxy liteCameraProxy) {
        this.A00 = liteCameraProxy;
    }

    @Override // org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        LiteCameraProxy liteCameraProxy = this.A00;
        CameraApi cameraApi = liteCameraProxy.A04;
        if (cameraApi == null || !liteCameraProxy.A0C) {
            return;
        }
        cameraApi.handleFrame(new RSVideoFrame(videoFrame, true, -1));
    }
}
