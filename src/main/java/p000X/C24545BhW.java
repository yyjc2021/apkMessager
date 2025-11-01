package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BhW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24545BhW extends C1H4 {
    public FbUserSession A00;
    public C273418w A01;
    public CJZ A02;
    public MigColorScheme A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String strA08 = AbstractC480029j.A08(c479229a, 2132030409);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A6j;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        MigColorScheme migColorScheme = this.A03;
        C57C c57cA02 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme, strA08, 0);
        C58H c58hA05 = C58G.A05(c479229a.A06);
        DAl dAlA01 = DAl.A01();
        DAl.A03(dAlA01, c479229a, 2132030415);
        dAlA01.A06 = CJ8.MEDIUM;
        dAlA01.A03 = c57cA02;
        String strA082 = AbstractC480029j.A08(c479229a, 2132030409);
        MigColorScheme migColorScheme2 = this.A03;
        C24750yX.A0G(migColorScheme2, 0);
        dAlA01.A05 = AbstractC22601AoK.A01(enumC45771zl, migColorScheme2, strA082);
        dAlA01.A07 = migColorScheme;
        dAlA01.A04 = new DRR(c479229a, this, 29);
        return DAl.A00(c58hA05, dAlA01);
    }
}
