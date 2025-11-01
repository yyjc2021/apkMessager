package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$4 extends C0RQ implements Function1 {
    public static final AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$4 INSTANCE = new AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$4();

    public AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$4() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AppLinksDevice appLinksDevice = (AppLinksDevice) obj;
        C24750yX.A0G(appLinksDevice, 0);
        return appLinksDevice.deviceStatus.uuid;
    }

    public final Comparable invoke(AppLinksDevice appLinksDevice) {
        C24750yX.A0G(appLinksDevice, 0);
        return appLinksDevice.deviceStatus.uuid;
    }
}
