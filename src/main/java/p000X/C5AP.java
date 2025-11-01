package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AP */
/* loaded from: classes4.dex */
public final class C5AP implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C5AQ c5aq = (C5AQ) interfaceC163557ke;
        C18P.A1I(c41681s6, c5aq);
        C26u c26uA00 = C26D.A00(c41681s6);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        c26uA00.A0y(enumC45451zD.A00());
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        C18O.A13(c26uA00, EnumC45451zD.A06, anonymousClass277);
        AbstractC93744aC.A1D(c26uA00, EnumC45451zD.A05);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2q(c5aq.A02);
        c2heA05.A2a();
        c2heA05.A2U();
        MigColorScheme migColorScheme = c5aq.A00;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        c2heA05.A1s(anonymousClass277, enumC45451zD.A00());
        c26uA00.A2P(c2heA05.A2N());
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2q(c5aq.A01);
        c2heA052.A2Z();
        c2heA052.A2V();
        c2heA052.A2p(migColorScheme);
        c2heA052.A2Q();
        c26uA00.A2P(c2heA052.A2N());
        return c26uA00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C5AQ.class;
    }
}
