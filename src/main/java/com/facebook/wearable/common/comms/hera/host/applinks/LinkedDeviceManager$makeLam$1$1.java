package com.facebook.wearable.common.comms.hera.host.applinks;

import com.facebook.wearable.common.comms.hera.host.applinks.LinkedDeviceManager;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class LinkedDeviceManager$makeLam$1$1 extends C0RQ implements Function1 {
    public final /* synthetic */ LinkedDeviceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkedDeviceManager$makeLam$1$1(LinkedDeviceManager linkedDeviceManager) {
        super(1);
        this.this$0 = linkedDeviceManager;
    }

    public final void invoke(UUID uuid) {
        C24750yX.A0G(uuid, 0);
        LinkedDeviceManager linkedDeviceManager = this.this$0;
        LinkedDeviceManager.Companion companion = LinkedDeviceManager.Companion;
        linkedDeviceManager.debugStat = "App Linked. Awaiting device config.";
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("App Linked with uuid=");
        sbA0k.append(uuid);
        linkedDeviceManager.logTracing(AnonymousClass001.A0e(". Awaiting device config.", sbA0k));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((UUID) obj);
        return C0Es.A00;
    }
}
