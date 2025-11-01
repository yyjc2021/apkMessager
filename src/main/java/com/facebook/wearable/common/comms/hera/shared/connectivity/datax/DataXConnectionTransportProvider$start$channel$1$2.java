package com.facebook.wearable.common.comms.hera.shared.connectivity.datax;

import android.util.Log;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C79433mZ;
import p000X.ECI;

/* loaded from: classes8.dex */
public final class DataXConnectionTransportProvider$start$channel$1$2 extends C0RQ implements Function1 {
    public final /* synthetic */ DataXConnectionTransportProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataXConnectionTransportProvider$start$channel$1$2(DataXConnectionTransportProvider dataXConnectionTransportProvider) {
        super(1);
        this.this$0 = dataXConnectionTransportProvider;
    }

    public final void invoke(C79433mZ c79433mZ) {
        StringBuilder sbA13 = ECI.A13(c79433mZ);
        AbstractC36438HSt.A1W("onError: ", sbA13, c79433mZ);
        sbA13.append(' ');
        sbA13.append(c79433mZ.error);
        sbA13.append(' ');
        Log.e(DataXConnectionTransportProvider.TAG, AnonymousClass001.A0b(c79433mZ.getStackTrace(), sbA13));
        this.this$0.onError.invoke(c79433mZ);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C79433mZ) obj);
        return C0Es.A00;
    }
}
