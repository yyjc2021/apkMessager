package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.meta.warp.core.api.engine.camera.CameraHardware;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;

/* loaded from: classes7.dex */
public final class FK5 extends FeatureCameraProviderProxy {
    public final /* synthetic */ RsysBridge A00;

    public FK5(RsysBridge rsysBridge) {
        this.A00 = rsysBridge;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy
    public void switchCamera2(String str, CameraHardware cameraHardware, CameraHardware cameraHardware2) {
        if (cameraHardware == null || cameraHardware2 == null || !C24750yX.areEqual(cameraHardware.deviceId_, ConstantsKt.DEVICE_ID_HOST) || !C24750yX.areEqual(cameraHardware2.deviceId_, ConstantsKt.DEVICE_ID_HOST) || C24750yX.areEqual(cameraHardware.cameraId_, cameraHardware2.cameraId_)) {
            return;
        }
        String str2 = cameraHardware.cameraId_;
        RsysBridge rsysBridge = this.A00;
        if (C24750yX.areEqual(str2, rsysBridge.A01())) {
            C273418w.A0E(rsysBridge.A07).execute(new HBM(rsysBridge));
        }
    }
}
