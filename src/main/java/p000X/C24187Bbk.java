package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bbk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24187Bbk extends C1H4 {
    public FbUserSession A00;
    public C4N A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C58H c58hA05 = C58G.A05(AbstractC165617oR.A0I(c479229a));
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = -48277356L;
        AbstractC22354AkF.A1U(c1083656wA0c, c479229a, 2132030296);
        c1083656wA0c.A01();
        C23919BQw c23919BQw = this.A01.A02;
        c1083656wA0c.A07(AbstractC22355AkG.A0t(c479229a, c23919BQw.A00, 2132030300));
        MigColorScheme migColorScheme = this.A02;
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A02(new C5EA(migColorScheme.BCk(), c23919BQw.A01 > 0 ? 0.0f : AbstractC81593qX.A04(AbstractC22358AkJ.A0E(r7), 10.0f), AbstractC81593qX.A04(AbstractC22358AkJ.A0E(r7), 10.0f)));
        AbstractC22601AoK.A02(c58hA05, c1083656wA0c, migColorScheme, ImmutableList.builder(), AbstractC480029j.A08(c479229a, 2132030297));
        AbstractC165617oR.A1H(c58hA05, EnumC45451zD.A03);
        AbstractC165617oR.A1L(c58hA05, new C29969E3k(29, c479229a, this));
        c58hA05.A1d(AbstractC165607oQ.A0b(C29964E3f.A00(this, 32)));
        return c58hA05.A2N();
    }
}
