package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC22353AkE;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$2 extends C0RQ implements Function1 {
    public static final AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$2 INSTANCE = new AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$2();

    public AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Comparable invoke(AppLinksDevice appLinksDevice) {
        C24750yX.A0G(appLinksDevice, 0);
        return AbstractC22353AkE.A0q(appLinksDevice.deviceStatus.allowSwitchToBTC());
    }
}
