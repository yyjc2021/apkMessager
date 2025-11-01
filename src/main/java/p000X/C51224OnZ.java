package p000X;

import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.meta.hera.engine.device.Device;
import com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceProxy;

/* renamed from: X.OnZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51224OnZ extends FeatureDeviceProxy {
    public final /* synthetic */ WarpMessengerCallEngine A00;

    public C51224OnZ(WarpMessengerCallEngine warpMessengerCallEngine) {
        this.A00 = warpMessengerCallEngine;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceProxy
    public Device getDevice() {
        return WarpMessengerCallEngine.A00(this.A00);
    }
}
