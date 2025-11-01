package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC22358AkJ;
import p000X.C0RO;
import p000X.C24750yX;
import p000X.InterfaceC09210Jk;

/* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProviderKt$sam$com_facebook_wearable_common_comms_hera_host_applinks_AppLinksDeviceConfigListener$0 */
/* loaded from: classes8.dex */
public final /* synthetic */ class C0277x35086570 implements InterfaceC09210Jk, AppLinksDeviceConfigListener {
    public final /* synthetic */ Function1 function;

    public C0277x35086570(Function1 function1) {
        C24750yX.A0G(function1, 1);
        this.function = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof AppLinksDeviceConfigListener) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, this.function);
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return this.function.hashCode();
    }

    @Override // com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDeviceConfigListener
    public final /* synthetic */ void invoke(AppLinksDeviceConfig appLinksDeviceConfig) {
        this.function.invoke(appLinksDeviceConfig);
    }
}
