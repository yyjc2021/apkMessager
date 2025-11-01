package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ew4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31938Ew4 extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public C35465Gsm A02;
    public C33939FyU A03;
    public MigColorScheme A04;
    public Boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA02 = AbstractC29061Hl.A02(this.A00, 99855);
        boolean z = this.A06;
        EnumC45781zm enumC45781zm = z ? EnumC45781zm.A0J : EnumC45781zm.A0G;
        C5DG c5dgA01 = AbstractC113435Tt.A01(AbstractC480029j.A08(c479229a, 2132033400), 2);
        if (c5dgA01 == null) {
            throw AnonymousClass001.A0O();
        }
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A03(c5dgA01);
        c1083656wA0c.A0A = AbstractC480029j.A08(c479229a, 2132033401);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3d;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        MigColorScheme migColorScheme = this.A04;
        C24750yX.A0G(migColorScheme, 0);
        c1083656wA0c.A03 = new C57C(enumC34131dQ, enumC45771zl, enumC45781zm, migColorScheme, "", 0);
        AbstractC22355AkG.A1S(c1083656wA0c, AbstractC22601AoK.A00(EnumC34131dQ.A1u, enumC45771zl, enumC45781zm, migColorScheme, ""));
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A0C = z;
        Gv2.A00(c1083656wA0c, c273418wA02, this, 24);
        InterfaceC163557ke interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
        C58H c58hA05 = C58G.A05(c479229a.A06);
        c58hA05.A2P(interfaceC163557keA0W);
        AbstractC22355AkG.A1H(c58hA05, new ED7(0, c273418wA02, this));
        return c58hA05.A2N();
    }
}
