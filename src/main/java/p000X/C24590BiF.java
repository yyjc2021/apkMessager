package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BiF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24590BiF extends C1H4 {
    public MigColorScheme A00;
    public String A01;
    public Function0 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = -1169327739L;
        AbstractC22354AkF.A1U(c1083656wA0c, c479229a, 2132020345);
        AbstractC22743Aqr.A02(c1083656wA0c, this.A01);
        boolean z = this.A05;
        boolean z2 = this.A04;
        MigColorScheme migColorScheme = this.A00;
        AbstractC22355AkG.A1S(c1083656wA0c, D12.A01(migColorScheme, "REQUEST_TO_JOIN_TOGGLE_ID", AbstractC480029j.A08(c479229a, 2132031689), z, z2));
        c1083656wA0c.A05(migColorScheme);
        C41681s6 c41681s6 = c479229a.A06;
        c1083656wA0c.A0A = c41681s6.A0P(z ? 2132031691 : 2132031690);
        if (z2) {
            DRS.A02(c1083656wA0c, this, 44);
        }
        C58H c58hA05 = C58G.A05(c41681s6);
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
        C29Y c29y = C29X.A02;
        AbstractC22360AkL.A1D(c58hA05, null, C0RG.A00, C29964E3f.A00(this, 7));
        return c58hA05.A2N();
    }
}
