package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BbV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24172BbV extends C1H4 {
    public FbUserSession A00;
    public C51286OpT A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C51286OpT c51286OpT = this.A01;
        EnumC34131dQ enumC34131dQ = (EnumC34131dQ) c51286OpT.A02;
        C24750yX.A0G(enumC34131dQ, 0);
        MigColorScheme migColorScheme = this.A02;
        C1083656w c1083656wA00 = AbstractC27822D5y.A00(enumC34131dQ, migColorScheme, "");
        AbstractC22354AkF.A1U(c1083656wA00, c479229a, c51286OpT.A01);
        c1083656wA00.A02 = AbstractC22743Aqr.A01(AbstractC480029j.A08(c479229a, c51286OpT.A00), 3);
        c1083656wA00.A05(migColorScheme);
        return C1087858z.A00(this.A00, c479229a.A06, AbstractC22362AkN.A0j(c1083656wA00));
    }
}
