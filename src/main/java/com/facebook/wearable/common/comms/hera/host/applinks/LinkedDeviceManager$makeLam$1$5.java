package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import p000X.AbstractC22356AkH;
import p000X.C0Es;
import p000X.C0L1;
import p000X.C40307J9c;

/* loaded from: classes8.dex */
public final /* synthetic */ class LinkedDeviceManager$makeLam$1$5 extends C0L1 implements Function1 {
    public LinkedDeviceManager$makeLam$1$5(Object obj) {
        super(1, obj, LinkedDeviceManager.class, "onMwaDeviceStatus", "onMwaDeviceStatus(Lcom/meta/wearable/applinks/sdk/LinkedDeviceConnectionStatus;)V", 0);
    }

    public final void invoke(C40307J9c c40307J9c) {
        ((LinkedDeviceManager) AbstractC22356AkH.A0o(c40307J9c, this)).onMwaDeviceStatus(c40307J9c);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C40307J9c) obj);
        return C0Es.A00;
    }
}
