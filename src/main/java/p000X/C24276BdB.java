package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BdB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24276BdB extends C1H4 {
    public FbUserSession A00;
    public C176248Ks A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0W = AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165617oR.A06()), 0, AbstractC165627oS.A0D());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s62, migColorSchemeA0d, 0);
        String str = this.A02;
        if (str == null) {
            str = "";
        }
        c2heA0n.A2q(AbstractC480029j.A09(c2h4A0V, str, 2132021042));
        c2heA0n.A2T();
        c2heA0n.A2c();
        c2heA0n.A2Q();
        c2heA0n.A0x(16.0f);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s62);
        c24067BZoA05.A2P(2132021041);
        c24067BZoA05.A2L("");
        c24067BZoA05.A2R(migColorSchemeA0d);
        AbstractC165617oR.A1L(c24067BZoA05, new C22538AnI(8, c2h4A0V, this));
        c24067BZoA05.A1o(c28u);
        return AbstractC165607oQ.A0Z(c24067BZoA05.A2N(), c41681s6, c2h4A0V, c29xA0W);
    }
}
