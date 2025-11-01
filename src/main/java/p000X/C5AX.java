package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5AX */
/* loaded from: classes4.dex */
public final class C5AX implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AY c5ay = (C5AY) interfaceC163557ke;
        C24750yX.A0I(fbUserSession, c41681s6);
        C24750yX.A0G(c5ay, 2);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0T();
        List list = c5ay.A04;
        MigColorScheme migColorScheme = c5ay.A03;
        InterfaceC30150EAk interfaceC30150EAk = c5ay.A02;
        boolean z = c5ay.A05;
        int i = c5ay.A00;
        ThreadKey threadKey = c5ay.A01;
        AbstractC93764aE.A0k(2, list, migColorScheme, interfaceC30150EAk);
        C24750yX.A0G(threadKey, 7);
        C24696Bjx c24696Bjx = new C24696Bjx();
        c24696Bjx.A01 = fbUserSession;
        c24696Bjx.A05 = list;
        c24696Bjx.A04 = migColorScheme;
        c24696Bjx.A03 = interfaceC30150EAk;
        c24696Bjx.A06 = z;
        c24696Bjx.A00 = i;
        c24696Bjx.A02 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA00.A2P(c24696Bjx);
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AY.class;
    }
}
