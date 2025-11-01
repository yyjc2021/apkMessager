package com.facebook.wearable.common.comms.hera.shared.connectivity.datax;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class DataXConnectionTransportProvider$start$channel$1$3 extends C0RQ implements Function0 {
    public final /* synthetic */ DataXConnectionTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataXConnectionTransportProvider$start$channel$1$3(DataXConnectionTransportProvider dataXConnectionTransportProvider) {
        super(0);
        this.this$0 = dataXConnectionTransportProvider;
    }

    /* renamed from: invoke */
    public final void m579invoke() {
        DataXConnectionTransportProvider dataXConnectionTransportProvider = this.this$0;
        Integer num = dataXConnectionTransportProvider.remoteNodeId;
        if (num != null) {
            Function3 function3 = dataXConnectionTransportProvider.onRemoteAvailability;
            if (function3 == null) {
                C24750yX.A0O("onRemoteAvailability");
                throw C0RU.createAndThrow();
            }
            function3.invoke(num, C18N.A0g(), dataXConnectionTransportProvider.linkType);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m579invoke();
        return C0Es.A00;
    }
}
