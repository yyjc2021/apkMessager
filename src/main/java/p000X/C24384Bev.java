package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bev, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24384Bev extends C1H4 {
    public FbUserSession A00;
    public EnumC198219Yb A01;
    public C26153CUi A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A03, iA1b, AbstractC165627oS.A0D());
        Object objA00 = C29680DwZ.A00(c479229a, this, new Object[iA1b], 44);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, objA00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C29X c29xA0K = AbstractC22362AkN.A0K(AbstractC165637oT.A0P(null, num, iA1b), 40.0d, iA1b);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29691Dwk c29691DwkA01 = C29691Dwk.A01(this, fbUserSession, 26);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V2, iA1b);
        AbstractC165607oQ.A1S(c2heA0p, c2h4A0V2, 2132033922);
        c2heA0p.A2T();
        c2heA0p.A2b();
        AbstractC22355AkG.A1F(c2heA0p, EnumC45451zD.A03);
        c2heA0p.A2g(1);
        c2heA0p.A2p(this.A03);
        c2heA0p.A2Q();
        AbstractC22361AkM.A1D(c2heA0p, null, C0RG.A1G, C29965E3g.A00(c29691DwkA01, 14), 2);
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0p);
        return AbstractC165617oR.A0J(C2H5.A0e(c41681s62, c2h4A0V2, c29xA0K), c41681s6, c2h4A0V, c29xA01);
    }
}
