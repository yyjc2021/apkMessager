package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DSd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28257DSd implements InterfaceC36401HRb {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C27750D2l A02;
    public final /* synthetic */ InterfaceC30121E9h A03;
    public final /* synthetic */ String A04;

    public C28257DSd(FbUserSession fbUserSession, C41681s6 c41681s6, C27750D2l c27750D2l, InterfaceC30121E9h interfaceC30121E9h, String str) {
        this.A02 = c27750D2l;
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A03 = interfaceC30121E9h;
        this.A01 = c41681s6;
    }

    @Override // p000X.InterfaceC36401HRb
    public final void CcD() {
        C27750D2l c27750D2l = this.A02;
        String str = this.A04;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27750D2l.A00), C18M.A00(1668));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
            AbstractC22363AkO.A1B(new B0Z(), c62112rgA0A, str);
        }
        this.A03.C12(this.A01);
    }
}
