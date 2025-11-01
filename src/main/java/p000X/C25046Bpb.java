package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bpb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25046Bpb extends C1H4 {
    public FbUserSession A00;
    public C26904ClT A01;
    public MigColorScheme A02;
    public Boolean A03;
    public Integer A04;
    public Integer A05;
    public boolean A06;

    private final AnonymousClass271 A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, String str, String str2, int i, boolean z) {
        MigColorScheme migColorScheme;
        C1GB c1gbA2N;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, true, 2));
        Boolean bool = this.A03;
        C29X c29xA0R = AbstractC165637oT.A0R(c29xA0d, C0RG.A0F, 2, AnonymousClass001.A1T(bool));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        Integer num = this.A05;
        if (num == null || num.intValue() != i) {
            C24059BZg c24059BZgA05 = C25400Bw0.A05(c2h4A0V.A00);
            c24059BZgA05.A2P(fbUserSession);
            c24059BZgA05.A01.A03 = Boolean.valueOf(z);
            migColorScheme = this.A02;
            c24059BZgA05.A2Q(migColorScheme);
            c24059BZgA05.A2M(AnonymousClass001.A1T(bool));
            AbstractC165617oR.A1L(c24059BZgA05, new C22691Apr(i, 9, this));
            c24059BZgA05.A0O();
            c1gbA2N = c24059BZgA05.A2N();
            C24750yX.A0F(c1gbA2N);
        } else {
            migColorScheme = this.A02;
            c1gbA2N = new C24936Bnp(C61682qx.A00(null, C0RG.A0G, 0, AbstractC165617oR.A06()), EnumC45781zm.A02, migColorScheme, Float.valueOf(24.0f));
        }
        c2h4A0V.A00(c1gbA2N);
        C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
        DAl dAlA01 = DAl.A01();
        dAlA01.A07 = migColorScheme;
        dAlA01.A08(str);
        dAlA01.A02 = AbstractC22743Aqr.A00(str2);
        dAlA01.A0A = bool == null;
        AbstractC22359AkK.A1L(c2h4A0V, dAlA01.A05(), c58hA0X);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0R);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0117  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        MigColorScheme migColorScheme;
        C5BJ c5bjA01;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A02.BHB()), 2));
        Integer num = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num, true, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        if (this.A03 != null) {
            migColorScheme = this.A02;
            C5B0 c5b0 = new C5B0();
            c5b0.A01 = migColorScheme;
            c5b0.A00 = 24;
            c5b0.A02 = "";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5bjA01 = c5b0;
        } else {
            boolean z = this.A06;
            boolean zA1T = AnonymousClass001.A1T(this.A05);
            migColorScheme = this.A02;
            c5bjA01 = D12.A01(migColorScheme, "contact_card_component_key", "", z, zA1T);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C58H c58hA05 = C58G.A05(c41681s62);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V, 2132018565);
        AbstractC22355AkG.A1S(c1083656wA0c, c5bjA01);
        c1083656wA0c.A05(migColorScheme);
        DRS.A02(c1083656wA0c, this, MinidumpReader.MODULE_FULL_SIZE);
        c1083656wA0c.A0C = this.A05 == null;
        AbstractC22359AkK.A1L(c2h4A0V, c1083656wA0c.A00(), c58hA05);
        C58H c58hA052 = C58G.A05(c41681s62);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        MigColorScheme migColorScheme2 = this.A02;
        C24750yX.A0G(migColorScheme2, zA1b ? 1 : 0);
        AbstractC22359AkK.A1L(c2h4A0V, D9Y.A02(migColorScheme2, AbstractC480029j.A08(c2h4A0V, 2132018564), i2, i, AbstractC22353AkE.A00()), c58hA052);
        if (this.A06 && this.A04 != null) {
            AbstractC22359AkK.A1L(c2h4A0V, C1087458v.A05.A00(this.A02), C58G.A05(c41681s62));
            EMK emk = (EMK) AbstractC272018e.A05(81997);
            C58H c58hA053 = C58G.A05(c41681s62);
            emk.A04 = this.A02;
            emk.A07 = AbstractC480029j.A08(c2h4A0V, 2132035546);
            AbstractC22359AkK.A1L(c2h4A0V, emk.A01(), c58hA053);
            C29X c29xA012 = C61692qy.A01(null, num, true, 2);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132018596);
            String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132018595);
            Integer num2 = this.A04;
            if (num2 != null) {
                boolean z2 = num2.intValue() == 1;
                c2h4A0V2.A00(A05(fbUserSession, c2h4A0V2, strA08, strA082, 1, z2));
                String strA083 = AbstractC480029j.A08(c2h4A0V2, 2132029575);
                String strA084 = AbstractC480029j.A08(c2h4A0V2, 2132029574);
                if (num2 != null) {
                    boolean z3 = num2.intValue() == 2;
                    AbstractC165627oS.A1I(A05(fbUserSession, c2h4A0V2, strA083, strA084, 2, z3), c41681s62, c2h4A0V2, c2h4A0V, c29xA012);
                }
            }
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
