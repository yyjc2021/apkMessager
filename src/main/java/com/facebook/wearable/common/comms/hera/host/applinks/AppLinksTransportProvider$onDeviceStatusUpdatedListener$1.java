package com.facebook.wearable.common.comms.hera.host.applinks;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$onDeviceStatusUpdatedListener$1 extends C0RQ implements Function1 {
    public final /* synthetic */ AppLinksTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksTransportProvider$onDeviceStatusUpdatedListener$1(AppLinksTransportProvider appLinksTransportProvider) {
        super(1);
        this.this$0 = appLinksTransportProvider;
    }

    public final void invoke(AppLinksDeviceStatus appLinksDeviceStatus) {
        Object next;
        C24750yX.A0G(appLinksDeviceStatus, 0);
        this.this$0.logTracing(AnonymousClass001.A0Z(appLinksDeviceStatus, "Device status updated: ", AnonymousClass001.A0k()));
        AppLinksTransportProvider appLinksTransportProvider = this.this$0;
        synchronized (appLinksTransportProvider.linkedDevices) {
            Iterator itA12 = AnonymousClass001.A12(appLinksTransportProvider.linkedDevices);
            while (true) {
                if (!itA12.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = itA12.next();
                    if (C24750yX.areEqual(((AppLinksDevice) ((Map.Entry) next).getValue()).appLinkUUID, appLinksDeviceStatus.uuid)) {
                        break;
                    }
                }
            }
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                ((AppLinksDevice) entry.getValue()).setDeviceStatus(appLinksDeviceStatus);
            }
        }
        this.this$0.reconfigure();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AppLinksDeviceStatus) obj);
        return C0Es.A00;
    }
}
