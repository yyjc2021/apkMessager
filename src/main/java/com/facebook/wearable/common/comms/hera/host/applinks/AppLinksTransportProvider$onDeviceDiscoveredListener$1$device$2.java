package com.facebook.wearable.common.comms.hera.host.applinks;

import java.util.Map;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C08Q;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.EnumC39789Iuw;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$2 extends C0RQ implements C08Q {
    public final /* synthetic */ AppLinksTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksTransportProvider$onDeviceDiscoveredListener$1$device$2(AppLinksTransportProvider appLinksTransportProvider) {
        super(4);
        this.this$0 = appLinksTransportProvider;
    }

    public final void invoke(int i, boolean z, AppLinksDevice appLinksDevice, EnumC39789Iuw enumC39789Iuw) {
        Integer numValueOf;
        C24750yX.A0J(appLinksDevice, enumC39789Iuw);
        AppLinksTransportProvider appLinksTransportProvider = this.this$0;
        synchronized (appLinksTransportProvider.remoteNodeIdToLinkedDevices) {
            if (z) {
                numValueOf = Integer.valueOf(i);
                appLinksTransportProvider.remoteNodeIdToLinkedDevices.put(numValueOf, appLinksDevice);
            } else {
                Map map = appLinksTransportProvider.remoteNodeIdToLinkedDevices;
                numValueOf = Integer.valueOf(i);
                map.remove(numValueOf);
            }
        }
        Function3 function3 = this.this$0.onRemoteAvailability;
        if (function3 == null) {
            C24750yX.A0O("onRemoteAvailability");
            throw C0RU.createAndThrow();
        }
        function3.invoke(numValueOf, Boolean.valueOf(z), enumC39789Iuw);
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke(AnonymousClass001.A01(obj), AnonymousClass001.A1U(obj2), (AppLinksDevice) obj3, (EnumC39789Iuw) obj4);
        return C0Es.A00;
    }
}
