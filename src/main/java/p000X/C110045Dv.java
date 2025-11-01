package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Dv */
/* loaded from: classes4.dex */
public final class C110045Dv implements InterfaceC163607kj {
    @Override // p000X.InterfaceC163607kj
    public /* bridge */ /* synthetic */ C1GB AKk(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162297iV interfaceC162297iV, C5CH c5ch) {
        C110055Dw c110055Dw = (C110055Dw) interfaceC162297iV;
        AbstractC93764aE.A13(fbUserSession, c41681s6, c110055Dw);
        C24750yX.A0C(c41681s6.A0C);
        Ev5 ev5 = new Ev5();
        ev5.A00 = fbUserSession;
        ev5.A01 = c110055Dw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ev5;
    }

    @Override // p000X.InterfaceC163607kj
    public Class BH9() {
        return C110055Dw.class;
    }
}
