package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Cwa */
/* loaded from: classes6.dex */
public final class C27518Cwa {
    public final C22833AsR A00;
    public final C21D A01;
    public final String A02;

    public C27518Cwa(C22833AsR c22833AsR, C21D c21d, String str) {
        C18P.A1I(c21d, c22833AsR);
        this.A01 = c21d;
        this.A00 = c22833AsR;
        this.A02 = str;
    }

    public final void A00(FbUserSession fbUserSession, C22614AoY c22614AoY) throws NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        this.A00.A03(Long.parseLong(c22614AoY.A06), this.A02, r1.A01(AbstractC22359AkK.A04(r1.A01)).indexOf(c22614AoY), AbstractC22355AkG.A0s(this.A01));
    }
}
