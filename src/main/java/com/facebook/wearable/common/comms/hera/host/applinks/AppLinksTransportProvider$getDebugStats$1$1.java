package com.facebook.wearable.common.comms.hera.host.applinks;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0CQ;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$getDebugStats$1$1 extends C0RQ implements Function1 {
    public static final AppLinksTransportProvider$getDebugStats$1$1 INSTANCE = new AppLinksTransportProvider$getDebugStats$1$1();

    public AppLinksTransportProvider$getDebugStats$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Map.Entry entry) {
        C24750yX.A0G(entry, 0);
        AppLinksDevice appLinksDevice = (AppLinksDevice) entry.getKey();
        String strA0i = AnonymousClass001.A0i(entry);
        String str = appLinksDevice.config.deviceName;
        String strA02 = str != null ? C0CQ.A02(str, 4) : null;
        String str2 = appLinksDevice.config.deviceSerial;
        return AbstractC10760Rg.A12("  ", strA02, str2 != null ? C0CQ.A03(str2, 4) : null, ": ", strA0i);
    }
}
