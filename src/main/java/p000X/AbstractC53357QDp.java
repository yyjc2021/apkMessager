package p000X;

import com.meta.hera.engine.device.DeviceActions$NapDevice;
import com.meta.hera.engine.device.DeviceActions$RegisterDevice;
import com.meta.hera.engine.device.DeviceActions$SearchDevices;
import com.meta.hera.engine.device.DeviceActions$UnregisterDevice;
import com.meta.hera.engine.device.DeviceActions$UpdateConnectionType;
import com.meta.hera.engine.device.DeviceActions$UpdatePeripheralState;
import com.meta.hera.engine.device.DeviceActions$WakeUpDevice;

/* renamed from: X.QDp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53357QDp {
    public static final C51218OnL A00 = C51218OnL.A00(DeviceActions$RegisterDevice.DEFAULT_INSTANCE, "DeviceActions.RegisterDevice");
    public static final C51218OnL A05 = C51218OnL.A00(DeviceActions$UnregisterDevice.DEFAULT_INSTANCE, "DeviceActions.UnregisterDevice");
    public static final C51218OnL A03 = C51218OnL.A00(DeviceActions$NapDevice.DEFAULT_INSTANCE, "DeviceActions.NapDevice");
    public static final C51218OnL A06 = C51218OnL.A00(DeviceActions$WakeUpDevice.DEFAULT_INSTANCE, "DeviceActions.WakeUpDevice");
    public static final C51218OnL A04 = C51218OnL.A00(DeviceActions$SearchDevices.DEFAULT_INSTANCE, "DeviceActions.SearchDevices");
    public static final C51218OnL A02 = C51218OnL.A00(DeviceActions$UpdatePeripheralState.DEFAULT_INSTANCE, "DeviceActions.UpdatePeripheralState");
    public static final C51218OnL A01 = C51218OnL.A00(DeviceActions$UpdateConnectionType.DEFAULT_INSTANCE, "DeviceActions.UpdateConnectionType");
}
