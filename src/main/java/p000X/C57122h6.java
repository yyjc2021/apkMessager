package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.2h6 */
/* loaded from: classes2.dex */
public final class C57122h6 extends C4C0 {
    public InterfaceC880948m A00;
    public final C273418w A01;
    public final C0WC A02;
    public final FbUserSession A03;

    public C57122h6(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A02 = new C0VW(0);
        this.A01 = C273318u.A00(67974);
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A00 == null) {
            this.A00 = AbstractC42681u7.A02(null, null, new C22550AnU(this, C18N.A1X(C273418w.A09(this.A01), 36323646526017921L) ? "RED_WITH_TEXT" : "RED_DOT", null, 30), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 3);
        }
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        InterfaceC880948m interfaceC880948m = this.A00;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A00 = null;
    }
}
