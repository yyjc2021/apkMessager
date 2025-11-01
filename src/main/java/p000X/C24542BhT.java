package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BhT */
/* loaded from: classes6.dex */
public final class C24542BhT extends C1H4 {
    public FbUserSession A00;
    public C41681s6 A01;
    public Cn0 A02;
    public BW1 A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = this.A01;
        BZC bzcA05 = C25466Bx4.A05(c41681s6);
        bzcA05.A2P(this.A00);
        bzcA05.A2Q(AbstractC480029j.A08(c479229a, 2132032154));
        AbstractC165617oR.A1G(bzcA05, EnumC45451zD.A03);
        bzcA05.A01.A08 = true;
        C25466Bx4 c25466Bx4A2N = bzcA05.A2N();
        C24750yX.A0C(c25466Bx4A2N);
        ImmutableList.Builder builder = ImmutableList.builder();
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        MigColorScheme migColorScheme = this.A04;
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A00 = 12L;
        AbstractC22354AkF.A1U(c1083656wA0c, c479229a, 2132032633);
        boolean z = this.A03.A00;
        c1083656wA0c.A03 = Cf0.A00(migColorScheme, z);
        c1083656wA0c.A0A = AbstractC480029j.A08(c479229a, 2132032633);
        c1083656wA0c.A04 = new DRA(this, 7);
        AbstractC22354AkF.A1V(c1083656wA0c, builder);
        C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
        c1083656wA0W.A00 = 13L;
        AbstractC22354AkF.A1U(c1083656wA0W, c479229a, 2132032634);
        c1083656wA0W.A03 = Cf0.A00(migColorScheme, !z);
        c1083656wA0W.A0A = AbstractC480029j.A08(c479229a, 2132032634);
        c1083656wA0W.A04 = new DRA(this, 8);
        AbstractC22354AkF.A1V(c1083656wA0W, builder);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c25466Bx4A2N, c41681s62);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        c22957AuUA05.A0Z(1.0f);
        c22957AuUA05.A0Y(1.0f);
        c22957AuUA05.A01.A04 = false;
        c22957AuUA05.A2O(builder.build());
        c22957AuUA05.A0D();
        return AbstractC165617oR.A0H(c22957AuUA05.A01, c41681s62, c2h4A0O);
    }
}
