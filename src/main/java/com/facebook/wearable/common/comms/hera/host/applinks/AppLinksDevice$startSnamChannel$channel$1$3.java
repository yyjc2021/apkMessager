package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C79433mZ;

/* loaded from: classes8.dex */
public final class AppLinksDevice$startSnamChannel$channel$1$3 extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $awaitSnamForDataX;
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$startSnamChannel$channel$1$3(boolean z, AppLinksDevice appLinksDevice) {
        super(1);
        this.$awaitSnamForDataX = z;
        this.this$0 = appLinksDevice;
    }

    public final void invoke(C79433mZ c79433mZ) {
        C24750yX.A0G(c79433mZ, 0);
        if (this.$awaitSnamForDataX) {
            this.this$0.logErrorAndRetry(AppLinksDevice.ERROR_MESSAGE_SNAM_DATAX_ERROR, AppLinksDevice.ERROR_MESSAGE_SNAM_DATAX_ERROR, c79433mZ.getMessage(), false);
        } else {
            this.this$0.logTracing("[SNAM] Snam channel onError ignored.");
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C79433mZ) obj);
        return C0Es.A00;
    }
}
