package com.facebook.wearable.common.comms.hera.host.applinks;

import com.facebook.wearable.common.comms.hera.host.applinks.LinkedDeviceManager;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;

/* loaded from: classes8.dex */
public final class LinkedDeviceManager$makeLam$1$2 extends C0RQ implements Function1 {
    public final /* synthetic */ LinkedDeviceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedDeviceManager$makeLam$1$2(LinkedDeviceManager linkedDeviceManager) {
        super(1);
        this.this$0 = linkedDeviceManager;
    }

    public final void invoke(Throwable th) {
        LinkedDeviceManager linkedDeviceManager = this.this$0;
        String strA0Z = AnonymousClass001.A0Z(th, "App Disconnected - Error: ", AnonymousClass001.A0k());
        LinkedDeviceManager.Companion companion = LinkedDeviceManager.Companion;
        linkedDeviceManager.debugStat = strA0Z;
        if (th != null) {
            this.this$0.logTracing("App Disconnected without error");
        } else {
            this.this$0.logError("App Disconnected with error", String.valueOf(th));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return C0Es.A00;
    }
}
