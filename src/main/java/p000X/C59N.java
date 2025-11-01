package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.59N */
/* loaded from: classes4.dex */
public final class C59N implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C59O c59o = (C59O) interfaceC163557ke;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(c41681s6, 1, c59o);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        C2SW c2sw = new C2SW();
        c2sw.A01 = 0;
        c2sw.A07 = new C2SX().A00();
        c2SdA05.A2Y(c2sw.ACS());
        new C44101wk(c41681s6);
        C25603BzH c25603BzH = new C25603BzH();
        c25603BzH.A01 = fbUserSession;
        c25603BzH.A00 = c59o.A01;
        c25603BzH.A03 = c59o.A03;
        c25603BzH.A02 = c59o.A02;
        c2SdA05.A2W(c25603BzH);
        c2SdA05.A2a(true);
        c2SdA05.A0K();
        return c2SdA05.A2N();
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C59O.class;
    }
}
