package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function0;
import p000X.C0RQ;
import p000X.C18N;

/* loaded from: classes8.dex */
public final class AppLinksDevice$enableEarlyVersionChecker$2 extends C0RQ implements Function0 {
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$enableEarlyVersionChecker$2(AppLinksDevice appLinksDevice) {
        super(0);
        this.this$0 = appLinksDevice;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        AppLinksDevice appLinksDevice = this.this$0;
        if (appLinksDevice.versionEnforcing != null) {
            appLinksDevice.getVersionEnforcingDevice();
        }
        return C18N.A0g();
    }
}
