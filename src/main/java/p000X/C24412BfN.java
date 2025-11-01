package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BfN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24412BfN extends C1H4 {
    public MigColorScheme A00;
    public User A01;
    public Function1 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29672DwR c29672DwRA00 = C29672DwR.A00(this, 46);
        C41681s6 c41681s6 = c479229a.A06;
        User user = this.A01;
        MigColorScheme migColorScheme = this.A00;
        boolean z = this.A03;
        C58H c58hA05 = C58G.A05(c41681s6);
        C109815Cy c109815Cy = new C109815Cy(user.A04(), AbstractC480029j.A08(c479229a, 2132027506), 0);
        C5BN c5bnA00 = AbstractC26530CfE.A00(migColorScheme, AbstractC480029j.A08(c479229a, 2132027483), z);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A08(String.valueOf(user.A0a.displayName));
        c1083656wA0c.A03 = c109815Cy;
        c1083656wA0c.A0A = AbstractC480029j.A08(c479229a, 2132027507);
        AbstractC22355AkG.A1S(c1083656wA0c, c5bnA00);
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A04 = new DRA(c29672DwRA00, 2);
        c58hA05.A2P(AbstractC22353AkE.A0W(c1083656wA0c));
        return c58hA05.A2N();
    }
}
