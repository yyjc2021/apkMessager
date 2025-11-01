package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function2;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$1 extends C0RQ implements Function2 {
    public final /* synthetic */ AppLinksTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$1(AppLinksTransportProvider appLinksTransportProvider) {
        super(2);
        this.this$0 = appLinksTransportProvider;
    }

    public final void invoke(String str, AppLinksDevice appLinksDevice) {
        C24750yX.A0I(str, appLinksDevice);
        AppLinksTransportProvider appLinksTransportProvider = this.this$0;
        synchronized (appLinksTransportProvider.deviceDebugStats) {
            appLinksTransportProvider.deviceDebugStats.put(appLinksDevice, str);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (AppLinksDevice) obj2);
        return C0Es.A00;
    }
}
