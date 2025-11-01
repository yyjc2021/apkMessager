package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.PbY;

/* loaded from: classes8.dex */
public final class AppLinksDevice$startDataXChannel$channel$1$1 extends C0RQ implements Function0 {
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$startDataXChannel$channel$1$1(AppLinksDevice appLinksDevice) {
        super(0);
        this.this$0 = appLinksDevice;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m577invoke() {
        AppLinksDevice appLinksDevice = this.this$0;
        appLinksDevice.onDebugStats.invoke("DataX channel closed", appLinksDevice);
        this.this$0.logTracing("[DataX] onClosed");
        AppLinksDevice appLinksDevice2 = this.this$0;
        Integer num = appLinksDevice2.remoteNodeId;
        if (num != null) {
            int iIntValue = num.intValue();
            appLinksDevice2.transportEventLogger.C0N(null, appLinksDevice2.deviceIdentifier, appLinksDevice2.config.deviceSerial, false);
            appLinksDevice2.remoteNodeId = null;
            appLinksDevice2.onRemoteAvailability.invoke(Integer.valueOf(iIntValue), false, appLinksDevice2, appLinksDevice2.getLinkType());
            appLinksDevice2.isAppLinksConnected = false;
            appLinksDevice2.logAppLinksConnectedEvent(false, "DataX channel closed");
            appLinksDevice2.setState(new PbY(null));
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m577invoke();
        return C0Es.A00;
    }
}
