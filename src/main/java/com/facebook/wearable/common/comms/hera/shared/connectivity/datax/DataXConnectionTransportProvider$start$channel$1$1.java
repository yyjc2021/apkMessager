package com.facebook.wearable.common.comms.hera.shared.connectivity.datax;

import com.facebook.wearable.datax.TypedBuffer;
import kotlin.jvm.functions.Function1;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class DataXConnectionTransportProvider$start$channel$1$1 extends C0RQ implements Function1 {
    public final /* synthetic */ DataXConnectionTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataXConnectionTransportProvider$start$channel$1$1(DataXConnectionTransportProvider dataXConnectionTransportProvider) {
        super(1);
        this.this$0 = dataXConnectionTransportProvider;
    }

    public final void invoke(TypedBuffer typedBuffer) {
        C24750yX.A0G(typedBuffer, 0);
        this.this$0.handleIncomingBuffer(typedBuffer);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TypedBuffer) obj);
        return C0Es.A00;
    }
}
