package p000X;

import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.meta.hera.engine.device.DevicePeripheralState;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.OoV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51250OoV implements IHeraCallEngineStateListener.IDeviceStateListener {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;

    public C51250OoV(HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        this.A00 = heraMessengerPluginImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.IDeviceStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDeviceStateChanged(List list) {
        Device device;
        C24750yX.A0G(list, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.meta.hera.engine.device.Device device2 = (com.meta.hera.engine.device.Device) it.next();
            if (device2 != null) {
                DevicePeripheralState devicePeripheralState = device2.peripheralStateCase_ == 6 ? (DevicePeripheralState) device2.peripheralState_ : DevicePeripheralState.DEFAULT_INSTANCE;
                String str = device2.id_;
                if (str != null && !str.equals(ConstantsKt.DEVICE_ID_HOST)) {
                    HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
                    if (!str.equals(heraMessengerPluginImplementation.A0A)) {
                        int i = devicePeripheralState.bitField0_;
                        if ((i & 2) != 0 || (i & 1) != 0) {
                            C51240OoF c51240OoF = (C51240OoF) heraMessengerPluginImplementation.A0a.getValue();
                            if (c51240OoF != null) {
                                c51240OoF.A06(devicePeripheralState);
                            }
                        }
                        Transport transport = heraMessengerPluginImplementation.A09;
                        if (transport == null) {
                            continue;
                        } else {
                            EnumC51230Onq enumC51230OnqForNumber = EnumC51230Onq.forNumber(device2.role_);
                            if (enumC51230OnqForNumber == null) {
                                enumC51230OnqForNumber = EnumC51230Onq.UNRECOGNIZED;
                            }
                            if (enumC51230OnqForNumber == EnumC51230Onq.DEVICE_ROLE_CLIENT) {
                                String str2 = device2.id_;
                                C24750yX.A0C(str2);
                                Integer numA0e = AbstractC18180ln.A0e(str2);
                                if (numA0e != null) {
                                    int iIntValue = numA0e.intValue();
                                    EnumC52265PjX enumC52265PjXForNumber = EnumC52265PjX.forNumber(devicePeripheralState.glassesHingeState_);
                                    if (enumC52265PjXForNumber == null) {
                                        enumC52265PjXForNumber = EnumC52265PjX.UNRECOGNIZED;
                                    }
                                    boolean zA1X = AbstractC93744aC.A1X(enumC52265PjXForNumber, EnumC52265PjX.GLASSES_HINGE_STATE_CLOSED);
                                    Map map = transport.A08;
                                    synchronized (map) {
                                        device = (Device) map.get(numA0e);
                                    }
                                    if (device == null) {
                                        WarpLog.Companion.m481e("WARP.ACDCTransport", AbstractC10760Rg.A0R("High Bandwith update ignored: No linked device found for ", '.', iIntValue), new String[0]);
                                    } else if (device.A0L.getAndSet(zA1X) != zA1X) {
                                        AbstractC42681u7.A02(null, null, new C43336Kdd(device, null, 42), device.A0P, 3);
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        }
    }
}
