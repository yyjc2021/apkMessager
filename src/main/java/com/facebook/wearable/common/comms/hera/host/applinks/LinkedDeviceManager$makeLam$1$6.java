package com.facebook.wearable.common.comms.hera.host.applinks;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC22356AkH;
import p000X.C0Es;
import p000X.C0L1;

/* loaded from: classes8.dex */
public final /* synthetic */ class LinkedDeviceManager$makeLam$1$6 extends C0L1 implements Function1 {
    public LinkedDeviceManager$makeLam$1$6(Object obj) {
        super(1, obj, LinkedDeviceManager.class, "onDeviceConfig", "onDeviceConfig(Ljava/util/List;)V", 0);
    }

    public final void invoke(List list) {
        ((LinkedDeviceManager) AbstractC22356AkH.A0o(list, this)).onDeviceConfig(list);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List) obj);
        return C0Es.A00;
    }
}
