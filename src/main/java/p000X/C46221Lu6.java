package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Lu6 */
/* loaded from: classes9.dex */
public final class C46221Lu6 extends C4C0 {
    public final C273418w A00 = C18N.A0L();
    public final C4GU A01 = new Ny6(this, 1);

    public static final void A00(C46221Lu6 c46221Lu6) {
        c46221Lu6.A05(C273418w.A0B(c46221Lu6.A00).Ac7(C23A.A0o, true) ? new C42271tO(1, "RED_DOT") : C42271tO.A02);
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C273418w.A0B(this.A00).CmX(this.A01, C23A.A0o);
        A00(this);
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        C273418w.A0B(this.A00).DH1(this.A01, C23A.A0o);
    }
}
