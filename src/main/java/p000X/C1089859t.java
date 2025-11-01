package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.59t */
/* loaded from: classes4.dex */
public final class C1089859t implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1089959u c1089959u = (C1089959u) interfaceC163557ke;
        int iA04 = AbstractC93754aD.A04(c41681s6, c1089959u, 1);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(anonymousClass273A01, C61682qx.A00(null, C0RG.A07, 0, C18O.A05(EnumC45451zD.A07)));
        MigColorScheme migColorScheme = c1089959u.A01;
        BQQ bqq = c1089959u.A00;
        C24750yX.A0G(fbUserSessionA09, 1);
        C18O.A1L(migColorScheme, iA04, bqq);
        C24288BdN c24288BdN = new C24288BdN();
        c24288BdN.A00 = fbUserSessionA09;
        c24288BdN.A02 = migColorScheme;
        c24288BdN.A01 = bqq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass273A01.A2P(c24288BdN);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1089959u.class;
    }
}
