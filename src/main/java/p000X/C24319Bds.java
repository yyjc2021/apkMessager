package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bds, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24319Bds extends C1H4 {
    public FbUserSession A00;
    public AbstractC27651CzM A01;
    public MigColorScheme A02;
    public ImmutableList A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132018250);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A27;
        MigColorScheme migColorScheme = this.A02;
        C1083656w c1083656wA00 = AbstractC27822D5y.A00(enumC34131dQ, migColorScheme, strA08);
        AbstractC22354AkF.A1U(c1083656wA00, c479229a, 2132018252);
        c1083656wA00.A05(migColorScheme);
        c1083656wA00.A06(this.A03);
        AnonymousClass574 anonymousClass574A0j = AbstractC22362AkN.A0j(c1083656wA00);
        FbUserSession fbUserSession = this.A00;
        return C5E0.A00(fbUserSession, C1087858z.A00(fbUserSession, c479229a.A06, anonymousClass574A0j), AbstractC22364AkP.A0V(DRS.A00(this, 5), migColorScheme));
    }
}
