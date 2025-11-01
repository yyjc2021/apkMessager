package p000X;

import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.shared.connectivity.RemoteRtcEndpointsMux;
import com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeDataChannelHost;
import com.meta.hera.engine.device.DeviceActions$UpdateConnectionType;
import com.meta.wearable.warp.core.utils.logging.WarpLog;

/* renamed from: X.Oms, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51212Oms implements InterfaceC55741Rnh {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;

    public C51212Oms(HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        this.A00 = heraMessengerPluginImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    @Override // p000X.InterfaceC55741Rnh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onRemoteAvailability(int i, boolean z, BTR btr) {
        EnumC52269Pjb enumC52269Pjb;
        HeraHostSharedImpl heraHostSharedImpl;
        int iOrdinal;
        C24750yX.A0G(btr, 2);
        WarpLog.Companion companion = WarpLog.Companion;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OnRemoteAvailability remoteId=");
        sbA0k.append(i);
        sbA0k.append(" available=");
        sbA0k.append(z);
        sbA0k.append(" linkType=");
        EnumC39789Iuw enumC39789Iuw = (EnumC39789Iuw) btr.A00;
        companion.m483i("Hera.MsgrPluginImpl", AnonymousClass001.A0b(enumC39789Iuw, sbA0k));
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
        NativeDataChannelHost nativeDataChannelHost = heraMessengerPluginImplementation.A07;
        if (nativeDataChannelHost != null) {
            nativeDataChannelHost.onRemoteAvailability(i, z);
        }
        if (!z || (iOrdinal = enumC39789Iuw.ordinal()) == 0) {
            enumC52269Pjb = EnumC52269Pjb.DEVICE_CONNECTION_TYPE_UNSPECIFIED;
        } else if (iOrdinal == 3) {
            enumC52269Pjb = EnumC52269Pjb.DEVICE_CONNECTION_TYPE_ENGINE;
        } else if (iOrdinal == 1) {
            enumC52269Pjb = EnumC52269Pjb.DEVICE_CONNECTION_TYPE_BLUETOOTH_CLASSIC;
        } else if (iOrdinal == 2) {
            enumC52269Pjb = EnumC52269Pjb.DEVICE_CONNECTION_TYPE_WIFI_DIRECT;
        }
        IHeraHost iHeraHost = heraMessengerPluginImplementation.A05;
        if ((iHeraHost instanceof HeraHostSharedImpl) && (heraHostSharedImpl = (HeraHostSharedImpl) iHeraHost) != null) {
            IHeraHostCallEngine engine = heraHostSharedImpl.getEngine();
            PVI pviNewBuilder = DeviceActions$UpdateConnectionType.newBuilder();
            ((DeviceActions$UpdateConnectionType) AbstractC51198OmT.A00(pviNewBuilder)).deviceId_ = String.valueOf(i);
            ((DeviceActions$UpdateConnectionType) AbstractC51198OmT.A00(pviNewBuilder)).connectionType_ = enumC52269Pjb.getNumber();
            engine.dispatchBlocking(AbstractC53357QDp.A01.A01(pviNewBuilder.A01()));
        }
        InterfaceC55741Rnh interfaceC55741Rnh = heraMessengerPluginImplementation.A0M.A00;
        if (interfaceC55741Rnh != null) {
            interfaceC55741Rnh.onRemoteAvailability(i, z, btr);
        }
        RemoteRtcEndpointsMux remoteRtcEndpointsMux = heraMessengerPluginImplementation.A06;
        if (remoteRtcEndpointsMux == null) {
            C24750yX.A0O("rtcMux");
            throw C0RU.createAndThrow();
        }
        remoteRtcEndpointsMux.setEndpointAvailability(0, i, z, btr);
    }
}
