package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BhV */
/* loaded from: classes6.dex */
public final class C24544BhV extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public Cn2 A02;
    public MigColorScheme A03;
    public ImmutableList A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16670);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        BZC bzcA05 = C25466Bx4.A05(c41681s62);
        bzcA05.A2P(fbUserSession);
        bzcA05.A01.A07 = AbstractC22352AkD.A0p(bzcA05, 2132032343);
        bzcA05.A02.set(1);
        C25466Bx4 c25466Bx4 = bzcA05.A01;
        c25466Bx4.A08 = true;
        c25466Bx4.A09 = true;
        CY9 cy9 = new CY9();
        cy9.A00 = 0;
        cy9.A01 = 2132031975;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CY9 cy92 = new CY9();
        cy92.A00 = 1;
        cy92.A01 = 2132032262;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) cy9, (Object) cy92);
        C24750yX.A0C(immutableListM412of);
        C25466Bx4 c25466Bx42 = bzcA05.A01;
        c25466Bx42.A04 = immutableListM412of;
        c25466Bx42.A02 = new C27942DFp(this, c2h4A0V, 0);
        c2h4A0V.A00(bzcA05.A2N());
        ImmutableList immutableList = this.A04;
        Cn2 cn2 = this.A02;
        MigColorScheme migColorScheme = this.A03;
        C36571hz c36571hz = (C36571hz) C273418w.A0D(c273418wA02);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s62);
        c22957AuUA05.A0K();
        c22957AuUA05.A0T();
        c22957AuUA05.A0s(12.0f);
        ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableList.size());
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            BT1 bt1 = (BT1) c4ggA0e.next();
            String str = bt1.A00;
            String str2 = bt1.A01;
            if (str2 == null || str2.length() == 0) {
                C78343kV.A03.A05("ViewJoinRequestsComponentSpec", "Skipping participant %s since name is not available", str);
            } else {
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A00 = Long.parseLong(str);
                c1083656wA0c.A08 = c36571hz.A0K(C18N.A0a(str));
                c1083656wA0c.A08(str2);
                EnumC34141dR enumC34141dR = EnumC34141dR.A0t;
                C2JK c2jk = C2JK.SIZE_32;
                ImmutableList immutableListM412of2 = ImmutableList.m412of((Object) DAC.A00(enumC34141dR, c2jk, new DS4(cn2, str, 0), migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132031978)), (Object) DAC.A00(EnumC34141dR.A14, c2jk, new DS4(cn2, str, 1), migColorScheme, AbstractC480029j.A08(c2h4A0V, 2132032265)));
                C24750yX.A0C(immutableListM412of2);
                c1083656wA0c.A06(immutableListM412of2);
                c1083656wA0c.A05(migColorScheme);
                c1083656wA0c.A04 = new DRF(str, cn2, 3);
                AbstractC22354AkF.A1V(c1083656wA0c, builderBuilderWithExpectedSize);
            }
        }
        C22957AuU.A07(c22957AuUA05, builderBuilderWithExpectedSize);
        return AbstractC165607oQ.A0Y(C22957AuU.A06(c22957AuUA05), c41681s6, c2h4A0V, c29x);
    }
}
