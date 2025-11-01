package com.facebook.wearable.common.comms.hera.host.applinks;

import com.facebook.wearable.datax.TypedBuffer;
import kotlin.jvm.functions.Function1;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AppLinksDevice$startSnamChannel$channel$1$2 extends C0RQ implements Function1 {
    public final /* synthetic */ boolean $awaitSnamForDataX;
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$startSnamChannel$channel$1$2(boolean z, AppLinksDevice appLinksDevice) {
        super(1);
        this.$awaitSnamForDataX = z;
        this.this$0 = appLinksDevice;
    }

    public final void invoke(TypedBuffer typedBuffer) {
        C24750yX.A0G(typedBuffer, 0);
        if (this.$awaitSnamForDataX) {
            this.this$0.handleSnamResponse(typedBuffer);
        } else {
            this.this$0.logTracing("[SNAM] Snam channel onReceived ignored.");
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TypedBuffer) obj);
        return C0Es.A00;
    }
}
