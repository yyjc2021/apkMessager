package p000X;

import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import java.util.concurrent.Callable;
import org.webrtc.legacy.SurfaceTextureHelper;
import org.webrtc.legacy.videoengine.ARGBBuffer;
import org.webrtc.legacy.videoengine.NV21Buffer;
import org.webrtc.legacy.videoengine.YUV420888Buffer;

/* renamed from: X.AiE, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC22235AiE {
    void D0J(Callable callable);

    SurfaceTextureHelper getSurfaceTextureHelper();

    boolean hasSharedGlContext();

    void onCapturedFrameARGB(ARGBBuffer aRGBBuffer, int i, int i2);

    void onCapturedFrameNV21(NV21Buffer nV21Buffer);

    void onCapturedFrameTex(int i, int i2, float[] fArr, int i3, long j, boolean z);

    void onCapturedFrameYUV(YUV420888Buffer yUV420888Buffer);

    void setCamera(RtcCameraViewCoordinator rtcCameraViewCoordinator);
}
