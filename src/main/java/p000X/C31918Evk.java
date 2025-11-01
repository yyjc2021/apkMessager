package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31918Evk extends C1H4 {
    public FbUserSession A00;
    public C4EY A01;
    public C45761zk A02;
    public MigColorScheme A03;
    public Integer A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6;
        C2H4 c2h4A00;
        C2HE c2heA05;
        EnumC45781zm enumC45781zm;
        MigColorScheme migColorScheme;
        int i;
        C24750yX.A0G(c479229a, 0);
        Integer num = this.A04;
        Integer num2 = C0RG.A00;
        Float fValueOf = Float.valueOf(16.0f);
        if (num == num2) {
            c41681s6 = c479229a.A06;
            c2h4A00 = C1GB.A00(c41681s6);
            migColorScheme = this.A03;
            enumC45781zm = EnumC45781zm.A04;
            C29Y c29y = C29X.A02;
            c2h4A00.A00(new C24936Bnp(AbstractC22362AkN.A0O(null, this.A01.DBY(C0RG.A0C), 0), enumC45781zm, migColorScheme, fValueOf));
            c2heA05 = AbstractC165607oQ.A0p(c2h4A00, 0);
            i = 2132027404;
        } else {
            if (num == C0RG.A0N || num == C0RG.A0Y) {
                c41681s6 = c479229a.A06;
                c2h4A00 = C1GB.A00(c41681s6);
                C41681s6 c41681s62 = c2h4A00.A00;
                C2GG c2ggA05 = C2GF.A05(c41681s62);
                c2ggA05.A2S(this.A02.A05(EnumC34131dQ.A76, EnumC45771zl.SIZE_16));
                MigColorScheme migColorScheme2 = this.A03;
                c2ggA05.A2P(migColorScheme2.AYk());
                C29Y c29y2 = C29X.A02;
                AbstractC49322Fi.A00(c2ggA05, AbstractC22362AkN.A0O(null, this.A01.DBY(C0RG.A0C), 0));
                c2ggA05.A0D();
                c2h4A00.A00(c2ggA05.A00);
                c2heA05 = C2H9.A05(c41681s62, 0);
                c2heA05.A2q(AbstractC480029j.A08(c2h4A00, 2132027382));
                c2heA05.A2p(migColorScheme2);
                enumC45781zm = EnumC45781zm.A04;
                c2heA05.A2n(enumC45781zm);
                c2heA05.A2W();
                AbstractC93744aC.A1H(c2h4A00, c2heA05);
                return C2H5.A0T(c41681s6, c2h4A00);
            }
            c41681s6 = c479229a.A06;
            c2h4A00 = C1GB.A00(c41681s6);
            migColorScheme = this.A03;
            enumC45781zm = EnumC45781zm.A04;
            C29Y c29y3 = C29X.A02;
            c2h4A00.A00(new C24936Bnp(AbstractC22362AkN.A0O(null, this.A01.DBY(C0RG.A0C), 0), enumC45781zm, migColorScheme, fValueOf));
            c2heA05 = AbstractC165607oQ.A0p(c2h4A00, 0);
            i = 2132027383;
        }
        c2heA05.A2q(AbstractC480029j.A08(c2h4A00, i));
        c2heA05.A2p(migColorScheme);
        c2heA05.A2n(enumC45781zm);
        c2heA05.A2W();
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        return C2H5.A0T(c41681s6, c2h4A00);
    }
}
