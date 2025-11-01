package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;

/* loaded from: classes8.dex */
public final class AppLinksDevice$startSnamChannel$channel$1$1 extends C0RQ implements Function0 {
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$startSnamChannel$channel$1$1(AppLinksDevice appLinksDevice) {
        super(0);
        this.this$0 = appLinksDevice;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m578invoke() {
        AppLinksDevice appLinksDevice = this.this$0;
        appLinksDevice.onDebugStats.invoke("SNAM channel closed", appLinksDevice);
        this.this$0.logTracing("[SNAM DataX] onClosed");
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m578invoke();
        return C0Es.A00;
    }
}
