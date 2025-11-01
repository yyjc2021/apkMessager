package p000X;

import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.intf.Camera;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ooh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51257Ooh implements IHeraCallEngineStateListener.ICameraStateListener {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;

    public C51257Ooh(HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        this.A00 = heraMessengerPluginImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICameraStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActiveCameraChanged(Camera camera) {
        String str;
        Integer numA0e;
        Device device;
        boolean z;
        String str2;
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
        heraMessengerPluginImplementation.A0A = camera != null ? camera.deviceId : null;
        C51240OoF c51240OoF = (C51240OoF) heraMessengerPluginImplementation.A0a.getValue();
        if (c51240OoF != null) {
            if (camera == null || (str2 = camera.deviceId) == null || AbstractC18130li.A0Q(str2)) {
                z = false;
                if (c51240OoF.A02 instanceof Pba) {
                    c51240OoF.A05 = z;
                    WarpLog.Companion.m478d("Warp.WarpToggleButton", AbstractC10760Rg.A1D("Camera toggled during connecting, wasStreamingBeforeConnecting = ", z));
                }
                AbstractC51233Onv pbZ = c51240OoF.A02;
                if (z) {
                    if (pbZ instanceof Pbb) {
                        pbZ = new PbZ(pbZ.A00);
                    }
                } else if (pbZ instanceof PbZ) {
                    pbZ = new Pbb(pbZ.A00);
                }
                C51240OoF.A03(c51240OoF, pbZ);
                C51240OoF.A02(c51240OoF);
            } else {
                z = true;
                if (C24750yX.areEqual(camera.deviceId, ConstantsKt.DEVICE_ID_HOST)) {
                }
                if (c51240OoF.A02 instanceof Pba) {
                }
                AbstractC51233Onv pbZ2 = c51240OoF.A02;
                if (z) {
                }
                C51240OoF.A03(c51240OoF, pbZ2);
                C51240OoF.A02(c51240OoF);
            }
        }
        if (C24750yX.areEqual(camera != null ? camera.deviceId : null, ConstantsKt.DEVICE_ID_HOST) || camera == null || (str = camera.deviceId) == null || (numA0e = AbstractC18180ln.A0e(str)) == null) {
            return;
        }
        int iIntValue = numA0e.intValue();
        WarpLog.Companion companion = WarpLog.Companion;
        companion.m478d("Hera.MsgrPluginImpl", AbstractC10760Rg.A0V("Requesting link switch to wifi direct for device ID ", iIntValue));
        AppLinksTransportProvider appLinksTransportProvider = heraMessengerPluginImplementation.A03;
        if (appLinksTransportProvider != null) {
            appLinksTransportProvider.maybeRequestLinkSwitchToWifiDirect(iIntValue);
        }
        Transport transport = heraMessengerPluginImplementation.A09;
        if (transport != null) {
            Map map = transport.A08;
            synchronized (map) {
                device = (Device) AbstractC93744aC.A0h(map, iIntValue);
            }
            if (device == null) {
                companion.m478d("WARP.ACDCTransport", AbstractC10760Rg.A0R("High Bandwith request ignored: No linked device found for ", '.', iIntValue));
            } else {
                device.A0J();
            }
        }
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICameraStateListener
    public void onAvailableCameraChanged(List list) {
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICameraStateListener
    public void onCameraSwitchComplete(Camera camera) {
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICameraStateListener
    public void onCameraSwitchInProgress(Camera camera, Camera camera2) {
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICameraStateListener
    public void onDesiredCameraChanged(Camera camera) {
    }
}
