package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC40465JFk;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C53919Qis;
import p000X.C79433mZ;

/* loaded from: classes8.dex */
public final class AppLinksDevice$startDataXChannel$channel$1$3 extends C0RQ implements Function1 {
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$startDataXChannel$channel$1$3(AppLinksDevice appLinksDevice) {
        super(1);
        this.this$0 = appLinksDevice;
    }

    public final void invoke(C79433mZ c79433mZ) {
        C24750yX.A0G(c79433mZ, 0);
        C53919Qis c53919Qis = c79433mZ.error;
        if (c53919Qis.A00 == AbstractC40465JFk.A00(C0RG.A0j)) {
            this.this$0.logWarning("Got DataX message overflow error. This is most likely due to an old device build trying to send messages exceeding MTU. Ignoring.");
        } else {
            this.this$0.logErrorAndRetry(AppLinksDevice.ERROR_MESSAGE_DATAX_ERROR, AnonymousClass001.A0Z(c53919Qis, "Reconnecting due to DataX error: ", AnonymousClass001.A0k()), c79433mZ.getMessage(), false);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C79433mZ) obj);
        return C0Es.A00;
    }
}
