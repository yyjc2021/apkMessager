package com.facebook.wearable.common.comms.hera.host.applinks;

import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18180ln;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C46119Lqo;
import p000X.C4D0;
import p000X.InterfaceC44401Kw4;
import p000X.InterfaceC44402Kw5;
import p000X.InterfaceC44618Kzc;
import p000X.J1K;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$onDeviceDiscoveredListener$1 extends C0RQ implements Function1 {
    public final /* synthetic */ AppLinksTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksTransportProvider$onDeviceDiscoveredListener$1(AppLinksTransportProvider appLinksTransportProvider) {
        super(1);
        this.this$0 = appLinksTransportProvider;
    }

    public final void invoke(AppLinksDeviceConfig appLinksDeviceConfig) {
        boolean zContainsKey;
        String strA0c;
        C24750yX.A0G(appLinksDeviceConfig, 0);
        this.this$0.logTracing(AbstractC10760Rg.A0x("Got discovered device from LDM: ", appLinksDeviceConfig.deviceType.deviceName, " : ", appLinksDeviceConfig.deviceSerial));
        WarpLog.Companion.m483i(AppLinksTransportProviderKt.TAG, AnonymousClass001.A0Z(appLinksDeviceConfig, "Got discovered device from LDM: ", AnonymousClass001.A0k()));
        AppLinksTransportProvider appLinksTransportProvider = this.this$0;
        synchronized (appLinksTransportProvider.linkedDevices) {
            zContainsKey = appLinksTransportProvider.linkedDevices.containsKey(appLinksDeviceConfig.BtcAddress);
        }
        AppLinksTransportProvider appLinksTransportProvider2 = this.this$0;
        if (zContainsKey) {
            appLinksTransportProvider2.logTracing(AbstractC10760Rg.A0Z("Ignored discovered device, device already exists: ", appLinksDeviceConfig.BtcAddress));
            return;
        }
        appLinksTransportProvider2.transportEventLogger.C0O(appLinksDeviceConfig.toDeviceConfig(), C24750yX.A03(appLinksDeviceConfig.serviceUUID), appLinksDeviceConfig.deviceSerial);
        UUID uuid = appLinksDeviceConfig.serviceUUID;
        AppLinksTransportProvider appLinksTransportProvider3 = this.this$0;
        Integer num = appLinksTransportProvider3.dataXServiceId;
        Integer num2 = appLinksTransportProvider3.snAppId;
        C4D0 c4d0 = appLinksTransportProvider3.coroutineScope;
        int i = appLinksTransportProvider3.localNodeId;
        InterfaceC44402Kw5 interfaceC44402Kw5 = appLinksTransportProvider3.inQueue;
        Long lA0g = null;
        if (interfaceC44402Kw5 == null) {
            C24750yX.A0O("inQueue");
            throw C0RU.createAndThrow();
        }
        LinkedDeviceManager linkedDeviceManager = appLinksTransportProvider3.linkedDeviceManager;
        AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$1 appLinksTransportProvider$onDeviceDiscoveredListener$1$device$1 = new AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$1(appLinksTransportProvider3);
        AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$2 appLinksTransportProvider$onDeviceDiscoveredListener$1$device$2 = new AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$2(appLinksTransportProvider3);
        InterfaceC44618Kzc interfaceC44618Kzc = appLinksTransportProvider3.transportEventLogger;
        Map map = appLinksTransportProvider3.minFirmwareVersionsForWifiDirect;
        if (map != null && (strA0c = AnonymousClass001.A0c(appLinksDeviceConfig.deviceType, map)) != null) {
            lA0g = AbstractC18180ln.A0g(strA0c);
        }
        AppLinksTransportProvider appLinksTransportProvider4 = this.this$0;
        AppLinksDevice appLinksDevice = new AppLinksDevice(AppLinksTransportProvider.DATAX_INCOMING_MTU, AppLinksTransportProvider.DATAX_OUTGOING_MTU, uuid, appLinksDeviceConfig, num, num2, c4d0, i, interfaceC44402Kw5, linkedDeviceManager, appLinksTransportProvider$onDeviceDiscoveredListener$1$device$1, appLinksTransportProvider$onDeviceDiscoveredListener$1$device$2, interfaceC44618Kzc, lA0g, appLinksTransportProvider4.versionEnforcing, appLinksTransportProvider4.initWithWifiDirect);
        final AppLinksTransportProvider appLinksTransportProvider5 = this.this$0;
        appLinksDevice.onDeviceStateChanged = new InterfaceC44401Kw4() { // from class: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$3$1
            @Override // p000X.InterfaceC44401Kw4
            public final void invoke(C46119Lqo c46119Lqo, J1K j1k) {
                C24750yX.A0I(c46119Lqo, j1k);
                AppLinksTransportProvider appLinksTransportProvider6 = appLinksTransportProvider5;
                synchronized (appLinksTransportProvider6.onDeviceStateChangedListeners) {
                    Iterator it = appLinksTransportProvider6.onDeviceStateChangedListeners.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC44401Kw4) it.next()).invoke(c46119Lqo, j1k);
                    }
                }
            }
        };
        AppLinksDeviceStatus currentStatusForDevice = appLinksTransportProvider5.linkedDeviceManager.getCurrentStatusForDevice(appLinksDevice.appLinkUUID);
        if (currentStatusForDevice != null) {
            appLinksDevice.setDeviceStatus(currentStatusForDevice);
        }
        AppLinksTransportProvider appLinksTransportProvider6 = this.this$0;
        synchronized (appLinksTransportProvider6.linkedDevices) {
            if (!appLinksTransportProvider6.linkedDevices.containsKey(appLinksDeviceConfig.BtcAddress)) {
                appLinksTransportProvider6.linkedDevices.put(appLinksDeviceConfig.BtcAddress, appLinksDevice);
            }
        }
        this.this$0.reconfigure();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AppLinksDeviceConfig) obj);
        return C0Es.A00;
    }
}
