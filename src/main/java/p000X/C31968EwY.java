package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.EwY */
/* loaded from: classes7.dex */
public final class C31968EwY extends C1H4 {
    public final EnumC34131dQ A00;
    public final EnumC34131dQ A01;
    public final UBW A02;
    public final MigColorScheme A03;
    public final String A04;
    public final String A05;

    public C31968EwY(EnumC34131dQ enumC34131dQ, EnumC34131dQ enumC34131dQ2, UBW ubw, MigColorScheme migColorScheme, String str, String str2) {
        C24750yX.A0G(migColorScheme, 1);
        this.A03 = migColorScheme;
        this.A05 = str;
        this.A04 = str2;
        this.A01 = enumC34131dQ;
        this.A00 = enumC34131dQ2;
        this.A02 = ubw;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165637oT.A12(c41681s6.A0C);
        C58H c58hA05 = C58G.A05(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        MigColorScheme migColorScheme = this.A03;
        c1083656wA0c.A05(migColorScheme);
        EnumC34131dQ enumC34131dQ = this.A01;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        c1083656wA0c.A03 = AbstractC27714D0z.A01("", c45761zkA0O.A05(enumC34131dQ, enumC45771zl), migColorScheme.Aoq(), migColorScheme.B7P());
        c1083656wA0c.A04(EnumC1083756x.MEDIUM);
        c1083656wA0c.A08(this.A05);
        c1083656wA0c.A07(this.A04);
        c1083656wA0c.A04 = this.A02;
        EnumC34131dQ enumC34131dQ2 = this.A00;
        if (enumC34131dQ2 != null) {
            AbstractC22355AkG.A1S(c1083656wA0c, AbstractC22601AoK.A00(enumC34131dQ2, enumC45771zl, EnumC45781zm.A0K, migColorScheme, ""));
        }
        c58hA05.A2P(AbstractC22353AkE.A0W(c1083656wA0c));
        return c58hA05.A2N();
    }
}
