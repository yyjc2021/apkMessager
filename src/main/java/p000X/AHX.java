package p000X;

import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import java.util.concurrent.Callable;
import org.webrtc.legacy.SurfaceTextureHelper;
import org.webrtc.legacy.videoengine.ARGBBuffer;
import org.webrtc.legacy.videoengine.NV21Buffer;
import org.webrtc.legacy.videoengine.YUV420888Buffer;

/* loaded from: classes5.dex */
public final class AHX implements InterfaceC22235AiE {
    public final C273418w A01 = C273318u.A00(67258);
    public final C0K4 A04 = AnonymousClass016.A01(AXS.A00);
    public final C0K4 A03 = AnonymousClass016.A01(AXR.A00);
    public final C273418w A00 = C273518x.A00(16406);
    public final C0K4 A02 = AnonymousClass016.A01(new C50366OOc(this, 2));

    @Override // p000X.InterfaceC22235AiE
    public /* synthetic */ void D0J(Callable callable) {
    }

    @Override // p000X.InterfaceC22235AiE
    public SurfaceTextureHelper getSurfaceTextureHelper() {
        return (SurfaceTextureHelper) this.A03.getValue();
    }

    @Override // p000X.InterfaceC22235AiE
    public boolean hasSharedGlContext() {
        return false;
    }

    @Override // p000X.InterfaceC22235AiE
    public void onCapturedFrameARGB(ARGBBuffer aRGBBuffer, int i, int i2) {
    }

    @Override // p000X.InterfaceC22235AiE
    public void onCapturedFrameNV21(NV21Buffer nV21Buffer) {
    }

    @Override // p000X.InterfaceC22235AiE
    public void onCapturedFrameTex(int i, int i2, float[] fArr, int i3, long j, boolean z) {
        C273418w.A0E(this.A00).execute(new AV1(this, fArr, i, i2, i3));
    }

    @Override // p000X.InterfaceC22235AiE
    public void onCapturedFrameYUV(YUV420888Buffer yUV420888Buffer) {
    }

    @Override // p000X.InterfaceC22235AiE
    public void setCamera(RtcCameraViewCoordinator rtcCameraViewCoordinator) {
    }
}
