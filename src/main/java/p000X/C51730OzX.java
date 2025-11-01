package p000X;

import com.facebook.rsys.camera.gen.Camera;
import com.facebook.rsys.camera.gen.CameraApi;
import com.facebook.rsys.camera.gen.CameraProxy;
import java.util.ArrayList;

/* renamed from: X.OzX */
/* loaded from: classes10.dex */
public final class C51730OzX extends C8PE {
    public final CameraProxy A00;

    public C51730OzX(CameraProxy cameraProxy) {
        this.A00 = cameraProxy;
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public ArrayList createAvailableCameras() {
        ArrayList arrayListCreateAvailableCameras = this.A00.createAvailableCameras();
        C24750yX.A0C(arrayListCreateAvailableCameras);
        return arrayListCreateAvailableCameras;
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public void release() {
        this.A00.release();
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public void setApi(CameraApi cameraApi) {
        C24750yX.A0G(cameraApi, 0);
        super.A00 = cameraApi;
        this.A00.setApi(cameraApi);
        cameraApi.setCameraStallHandler(new P4B(this));
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public void setCamera(Camera camera) {
        this.A00.setCamera(camera);
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public void setCameraMode(int i) {
        this.A00.setCameraMode(i);
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public void setCameraOn(boolean z, int i) {
        this.A00.setCameraOn(z, i);
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public void setTargetCaptureResolution(int i, int i2) {
        this.A00.setTargetCaptureResolution(i, i2);
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public int setTargetCaptureSettings(int i, int i2, int i3) {
        return this.A00.setTargetCaptureSettings(i, i2, i3);
    }

    @Override // p000X.C8PE, com.facebook.rsys.camera.gen.CameraProxy
    public void setTargetFps(int i) {
        this.A00.setTargetFps(i);
    }
}
