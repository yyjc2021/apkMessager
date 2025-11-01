package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7zs */
/* loaded from: classes5.dex */
public final class C171717zs {
    public FbUserSession A00;
    public C171737zu A01;
    public InterfaceC17960lN A02;
    public C273418w A03;
    public C273418w A04;
    public C171727zt A05;
    public C28051Cd A06;
    public C28051Cd A07;
    public C28051Cd A08;
    public C28051Cd A09;

    public final void A00() {
        C171737zu c171737zu = this.A01;
        C171727zt c171727zt = new C171727zt(c171737zu.A03, c171737zu.A04, c171737zu.A05);
        if (C24750yX.areEqual(this.A05, c171727zt)) {
            return;
        }
        this.A05 = c171727zt;
        C48c c48cA0A = C273418w.A0A(this.A03);
        c48cA0A.Ck8(this.A07, this.A05.A00);
        c48cA0A.Ck8(this.A09, this.A05.A01);
        c48cA0A.CkB(this.A06, this.A05.A02);
        c48cA0A.commit();
    }
}
