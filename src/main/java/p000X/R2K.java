package p000X;

import com.facebook.rsys.camera.gen.CameraApi;
import com.facebook.rsys.litecamera.LiteCameraProxy;

/* loaded from: classes10.dex */
public final class R2K implements InterfaceC55901Rs3 {
    public final /* synthetic */ LiteCameraProxy A00;

    public R2K(LiteCameraProxy liteCameraProxy) {
        this.A00 = liteCameraProxy;
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsl(Exception exc) {
        C18960nH.A0H("LiteCameraProxy", "onCameraError", exc);
        LiteCameraProxy liteCameraProxy = this.A00;
        String message = exc.getMessage() != null ? exc.getMessage() : "No reason given for camera eviction";
        CameraApi cameraApi = liteCameraProxy.A04;
        if (cameraApi != null) {
            cameraApi.handleCameraEviction(message);
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsp() {
        CameraApi cameraApi = this.A00.A04;
        if (cameraApi != null) {
            cameraApi.setCameraState(2);
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bst(String str, String str2) {
        CameraApi cameraApi = this.A00.A04;
        if (cameraApi != null) {
            cameraApi.handleCameraEviction(str2);
        }
    }

    @Override // p000X.InterfaceC55901Rs3
    public void Bsx() {
    }
}
