package p000X;

import com.facebook.rsys.camera.gen.CameraProxy;
import com.facebook.rsys.camera.gen.CameraStallHandler;

/* loaded from: classes10.dex */
public final class P4B extends CameraStallHandler {
    public final /* synthetic */ C51730OzX A00;

    public P4B(C51730OzX c51730OzX) {
        this.A00 = c51730OzX;
    }

    @Override // com.facebook.rsys.camera.gen.CameraStallHandler
    public void onCameraStallDetected() {
        C78343kV.A03.A05("DevXAgentCameraProxy", "Camera Stall Detected - restarting camera", new Object[0]);
        CameraProxy cameraProxy = this.A00.A00;
        cameraProxy.setCameraOn(false, 0);
        cameraProxy.setCameraOn(true, 0);
    }

    @Override // com.facebook.rsys.camera.gen.CameraStallHandler
    public void onCameraStallRecovered() {
        C78343kV.A03.A05("DevXAgentCameraProxy", "Camera Stall Recovered", C18N.A1Z());
    }
}
