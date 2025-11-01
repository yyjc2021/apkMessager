package p000X;

import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver;
import com.meta.warp.core.api.engine.camera.CameraActions$UnregisterCameraHardware;
import com.meta.warp.core.api.engine.camera.CameraHardware;
import java.util.List;

/* renamed from: X.OnY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51223OnY implements ILifecycleObserver.LifecycleListener {
    public final /* synthetic */ WarpMessengerCallEngine A00;

    public C51223OnY(WarpMessengerCallEngine warpMessengerCallEngine) {
        this.A00 = warpMessengerCallEngine;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver.LifecycleListener
    public String getTAG() {
        return "WarpMessengerHostCallEngine";
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver.LifecycleListener
    public void onAppBackgrounded() {
        WarpMessengerCallEngine warpMessengerCallEngine = this.A00;
        List<CameraHardware> list = warpMessengerCallEngine.A08;
        C24750yX.A0G(list, 0);
        list.size();
        for (CameraHardware cameraHardware : list) {
            PVV pvvNewBuilder = CameraActions$UnregisterCameraHardware.newBuilder();
            String str = cameraHardware.cameraId_;
            CameraActions$UnregisterCameraHardware cameraActions$UnregisterCameraHardware = (CameraActions$UnregisterCameraHardware) AbstractC51198OmT.A00(pvvNewBuilder);
            str.getClass();
            cameraActions$UnregisterCameraHardware.bitField0_ |= 1;
            cameraActions$UnregisterCameraHardware.cameraId_ = str;
            String str2 = cameraHardware.deviceId_;
            CameraActions$UnregisterCameraHardware cameraActions$UnregisterCameraHardware2 = (CameraActions$UnregisterCameraHardware) AbstractC51198OmT.A00(pvvNewBuilder);
            str2.getClass();
            cameraActions$UnregisterCameraHardware2.deviceId_ = str2;
            warpMessengerCallEngine.dispatchBlocking(AbstractC53362QDu.A02.A01(pvvNewBuilder.A01()));
        }
        warpMessengerCallEngine.A03 = EnumC51260Oop.PHONE_APPLICATION_LIFECYCLE_STATE_BACKGROUND;
        WarpMessengerCallEngine.A01(warpMessengerCallEngine);
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.lifecycle.ILifecycleObserver.LifecycleListener
    public void onAppForegrounded() {
        WarpMessengerCallEngine warpMessengerCallEngine = this.A00;
        WarpMessengerCallEngine.A03(warpMessengerCallEngine, warpMessengerCallEngine.A08);
        warpMessengerCallEngine.A03 = EnumC51260Oop.PHONE_APPLICATION_LIFECYCLE_STATE_FOREGROUND;
        WarpMessengerCallEngine.A01(warpMessengerCallEngine);
    }
}
