package com.facebook.wearable.common.comms.hera.host.applinks;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.Pg1;

/* loaded from: classes8.dex */
public final class LinkedDeviceManager$makeLam$1$7 extends C0RQ implements Function1 {
    public final /* synthetic */ LinkedDeviceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedDeviceManager$makeLam$1$7(LinkedDeviceManager linkedDeviceManager) {
        super(1);
        this.this$0 = linkedDeviceManager;
    }

    public final void invoke(Pg1 pg1) {
        C24750yX.A0G(pg1, 0);
        this.this$0.logError(AbstractC10760Rg.A0V("Applink error ", pg1.error), pg1.message);
        LinkedDeviceManager linkedDeviceManager = this.this$0;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("App Link Error: ");
        int i = pg1.error;
        sbA0k.append(i);
        sbA0k.append(' ');
        String str = pg1.message;
        linkedDeviceManager.debugStat = AnonymousClass001.A0e(str, sbA0k);
        Function2 function2 = linkedDeviceManager.applinkErrorCallback;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), str);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Pg1) obj);
        return C0Es.A00;
    }
}
