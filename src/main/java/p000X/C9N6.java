package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9N6 */
/* loaded from: classes5.dex */
public final class C9N6 extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C29X A02;
    public C4H5 A03;

    public C9N6(FbUserSession fbUserSession, C29X c29x, C4H5 c4h5, int i) {
        C18O.A1M(fbUserSession, 1, c4h5);
        this.A01 = fbUserSession;
        this.A02 = c29x;
        this.A00 = i;
        this.A03 = c4h5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA01 = AnonymousClass001.A01(C2J4.A00(c479229a, AZ3.A00, new Object[0]));
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        C29X c29x = this.A02;
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2ggA05, c29x.A00(AbstractC165637oT.A0V(C0RG.A1G, new C187238rR(this, 43), 2)));
        c2ggA05.A2P(this.A00);
        c2ggA05.A2S(iA01);
        return AbstractC165617oR.A0C(c2ggA05);
    }
}
