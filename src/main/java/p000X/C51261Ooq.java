package p000X;

import com.meta.hera.engine.device.DeviceActions$UpdatePeripheralState;

/* renamed from: X.Ooq */
/* loaded from: classes10.dex */
public final class C51261Ooq extends AbstractC51198OmT implements InterfaceC55762Ro6 {
    public C51261Ooq() {
        super(DeviceActions$UpdatePeripheralState.DEFAULT_INSTANCE);
    }

    public void A03(C51232Ons c51232Ons) {
        DeviceActions$UpdatePeripheralState deviceActions$UpdatePeripheralState = (DeviceActions$UpdatePeripheralState) AbstractC51198OmT.A00(this);
        AbstractC51181Om7 abstractC51181Om7A01 = c51232Ons.A01();
        int i = DeviceActions$UpdatePeripheralState.DEVICE_ID_FIELD_NUMBER;
        deviceActions$UpdatePeripheralState.delta_ = abstractC51181Om7A01;
        deviceActions$UpdatePeripheralState.deltaCase_ = 3;
    }
}
