package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BnM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24907BnM extends C1H4 {
    public FbUserSession A00;
    public S2B A01;
    public MigColorScheme A02;

    private final InterfaceC163557ke A05(EnumC34131dQ enumC34131dQ, String str, String str2) {
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        EnumC45781zm enumC45781zm = EnumC45781zm.A0I;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 0);
        c1083656wA0c.A03 = new C57C(enumC34131dQ, enumC45771zl, enumC45781zm, migColorScheme, "", 0);
        C5DG c5dgA00 = AbstractC113435Tt.A00(str);
        if (c5dgA00 == null) {
            throw AnonymousClass001.A0O();
        }
        c1083656wA0c.A03(c5dgA00);
        AbstractC22743Aqr.A02(c1083656wA0c, str2);
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A06(ImmutableList.m410of());
        return AbstractC22353AkE.A0W(c1083656wA0c);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Object objA00 = C2J4.A00(c479229a, C29277Dq2.A00, AbstractC22355AkG.A1b(c479229a));
        C24750yX.A0C(objA00);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c479229a.A06);
        c22957AuUA05.A0T();
        AbstractC93744aC.A1D(c22957AuUA05, EnumC45451zD.A05);
        String strA08 = AbstractC480029j.A08(c479229a, 2132030009);
        String strA082 = AbstractC480029j.A08(c479229a, 2132030008);
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(migColorScheme, 3);
        C5AQ c5aq = new C5AQ();
        c5aq.A02 = strA08;
        c5aq.A01 = strA082;
        c5aq.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC163557ke interfaceC163557keA05 = A05(EnumC34131dQ.A6q, AbstractC480029j.A08(c479229a, 2132030013), AbstractC480029j.A08(c479229a, 2132030012));
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        float fA02 = AbstractC165607oQ.A02(enumC45451zD);
        C59Y c59y = new C59Y();
        c59y.A00 = fA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC163557ke interfaceC163557keA052 = A05(EnumC34131dQ.A47, AbstractC480029j.A08(c479229a, 2132030011), AbstractC480029j.A08(c479229a, 2132030010));
        float fA022 = AbstractC165607oQ.A02(enumC45451zD);
        C59Y c59y2 = new C59Y();
        c59y2.A00 = fA022;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC163557ke interfaceC163557keA053 = A05(EnumC34131dQ.A03, AbstractC480029j.A08(c479229a, 2132030015), AbstractC480029j.A08(c479229a, 2132030014));
        float fA023 = AbstractC165607oQ.A02(enumC45451zD);
        C59Y c59y3 = new C59Y();
        c59y3.A00 = fA023;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA083 = AbstractC480029j.A08(c479229a, 2132029486);
        S2B s2b = this.A01;
        C24750yX.A0G(s2b, 4);
        C5AS c5as = new C5AS();
        c5as.A02 = strA083;
        c5as.A03 = true;
        c5as.A01 = migColorScheme;
        c5as.A00 = s2b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c22957AuUA05.A2O(ImmutableList.m418of((Object) c5aq, (Object) interfaceC163557keA05, (Object) c59y, (Object) interfaceC163557keA052, (Object) c59y2, (Object) interfaceC163557keA053, (Object) c59y3, (Object) c5as));
        c22957AuUA05.A01.A02 = (C51982Sb) objA00;
        c22957AuUA05.A0D();
        return c22957AuUA05.A01;
    }
}
