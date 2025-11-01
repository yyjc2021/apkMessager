package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C53914QiW;

/* loaded from: classes8.dex */
public final class LinkedDeviceManager$makeLam$1$4 extends C0RQ implements Function1 {
    public final /* synthetic */ LinkedDeviceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedDeviceManager$makeLam$1$4(LinkedDeviceManager linkedDeviceManager) {
        super(1);
        this.this$0 = linkedDeviceManager;
    }

    public final void invoke(C53914QiW c53914QiW) {
        C24750yX.A0G(c53914QiW, 0);
        this.this$0.logTracing(AnonymousClass001.A0Z(c53914QiW, "Device removed: ", AnonymousClass001.A0k()));
        this.this$0.announceDeviceReadyState(c53914QiW, false);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C53914QiW) obj);
        return C0Es.A00;
    }
}
