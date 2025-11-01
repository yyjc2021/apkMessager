package com.facebook.wearable.common.comms.hera.host.applinks;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$onDeviceGoneListener$1 extends C0RQ implements Function1 {
    public final /* synthetic */ AppLinksTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksTransportProvider$onDeviceGoneListener$1(AppLinksTransportProvider appLinksTransportProvider) {
        super(1);
        this.this$0 = appLinksTransportProvider;
    }

    public final void invoke(AppLinksDeviceConfig appLinksDeviceConfig) {
        boolean zContainsKey;
        AppLinksDevice appLinksDevice;
        C24750yX.A0G(appLinksDeviceConfig, 0);
        this.this$0.logTracing(AnonymousClass001.A0Z(appLinksDeviceConfig, "Got gone device from LDM: ", AnonymousClass001.A0k()));
        AppLinksTransportProvider appLinksTransportProvider = this.this$0;
        synchronized (appLinksTransportProvider.linkedDevices) {
            zContainsKey = appLinksTransportProvider.linkedDevices.containsKey(appLinksDeviceConfig.BtcAddress);
        }
        AppLinksTransportProvider appLinksTransportProvider2 = this.this$0;
        if (!zContainsKey) {
            appLinksTransportProvider2.logTracing(AbstractC10760Rg.A0Z("Ignored gone device, device does not exist: ", appLinksDeviceConfig.BtcAddress));
            return;
        }
        appLinksTransportProvider2.logTracing(AbstractC10760Rg.A0Z("Stopping and removing device: ", appLinksDeviceConfig.BtcAddress));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AppLinksTransportProvider appLinksTransportProvider3 = this.this$0;
        synchronized (appLinksTransportProvider3.linkedDevices) {
            appLinksDevice = (AppLinksDevice) appLinksTransportProvider3.linkedDevices.remove(appLinksDeviceConfig.BtcAddress);
            if (appLinksDevice != null) {
                arrayListA0t.add(appLinksDeviceConfig);
            }
        }
        if (appLinksDevice != null) {
            appLinksDevice.stop();
        }
        this.this$0.reconfigure();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AppLinksDeviceConfig) obj);
        return C0Es.A00;
    }
}
