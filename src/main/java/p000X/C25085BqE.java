package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BqE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25085BqE extends C1H4 {
    public long A00;
    public EnumC131656Hr A01;
    public FbUserSession A02;
    public C27648CzJ A03;
    public MigColorScheme A04;
    public Integer A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    private final void A05(EnumC81693qi enumC81693qi) {
        ((C22583Ao2) AbstractC272018e.A05(82505)).A01(enumC81693qi, this.A01, C2KO.A0I, this.A06, this.A00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C41681s6 c41681s6;
        C58H c58hA05;
        DAl dAlA01;
        int i;
        C24750yX.A0G(c479229a, 0);
        Integer num = this.A05;
        if (num == C0RG.A0C && !this.A07 && !this.A08) {
            return null;
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132023764);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        MigColorScheme migColorScheme = this.A04;
        C29Y c29y = C29X.A02;
        C29X c29xA0N = AbstractC22363AkO.A0N(null, EnumC45451zD.A05, 0, C18O.A05(EnumC45451zD.A06));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0N, num2, 1.0f, 1);
        c2h4A0V.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, false, false, true, false, false, false, false));
        if (this.A07) {
            A05(EnumC81693qi.A0H);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5X;
            MigColorScheme migColorScheme2 = this.A04;
            C57C c57cA02 = AbstractC27822D5y.A02(enumC34131dQ, migColorScheme2, "", 0);
            C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
            DAl dAlA012 = DAl.A01();
            DAl.A03(dAlA012, c2h4A0V, 2132020878);
            dAlA012.A03 = c57cA02;
            dAlA012.A07 = migColorScheme2;
            DAl.A04(dAlA012, this, 140);
            AbstractC22359AkK.A1L(c2h4A0V, dAlA012.A05(), c58hA0X);
        }
        if (this.A08) {
            A05(EnumC81693qi.A20);
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1U;
            MigColorScheme migColorScheme3 = this.A04;
            C57C c57cA022 = AbstractC27822D5y.A02(enumC34131dQ2, migColorScheme3, "", 0);
            C58H c58hA0X2 = AbstractC22353AkE.A0X(c2h4A0V);
            DAl dAlA013 = DAl.A01();
            DAl.A03(dAlA013, c2h4A0V, 2132020890);
            dAlA013.A03 = c57cA022;
            dAlA013.A07 = migColorScheme3;
            DAl.A04(dAlA013, this, 144);
            AbstractC22359AkK.A1L(c2h4A0V, dAlA013.A05(), c58hA0X2);
        }
        if (num != C0RG.A00) {
            if (num == num2) {
                str = "";
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A2L;
                MigColorScheme migColorScheme4 = this.A04;
                C57C c57cA023 = AbstractC27822D5y.A02(enumC34131dQ3, migColorScheme4, "", 0);
                c41681s6 = c2h4A0V.A00;
                c58hA05 = C58G.A05(c41681s6);
                dAlA01 = DAl.A01();
                DAl.A03(dAlA01, c2h4A0V, 2132023769);
                dAlA01.A03 = c57cA023;
                dAlA01.A07 = migColorScheme4;
                i = 142;
            }
            return C2H5.A03(c41681s62, c2h4A0V);
        }
        A05(EnumC81693qi.A19);
        str = "";
        EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A3o;
        MigColorScheme migColorScheme5 = this.A04;
        C57C c57cA024 = AbstractC27822D5y.A02(enumC34131dQ4, migColorScheme5, "", 0);
        c41681s6 = c2h4A0V.A00;
        c58hA05 = C58G.A05(c41681s6);
        dAlA01 = DAl.A01();
        DAl.A03(dAlA01, c2h4A0V, 2132023768);
        dAlA01.A03 = c57cA024;
        dAlA01.A07 = migColorScheme5;
        i = 141;
        DAl.A04(dAlA01, this, i);
        AbstractC22359AkK.A1L(c2h4A0V, dAlA01.A05(), c58hA05);
        A05(EnumC81693qi.A1S);
        EnumC34131dQ enumC34131dQ5 = EnumC34131dQ.A2L;
        MigColorScheme migColorScheme6 = this.A04;
        C57C c57cA025 = AbstractC27822D5y.A02(enumC34131dQ5, migColorScheme6, str, 0);
        C58H c58hA052 = C58G.A05(c41681s6);
        DAl dAlA014 = DAl.A01();
        DAl.A03(dAlA014, c2h4A0V, 2132023770);
        dAlA014.A03 = c57cA025;
        DAl.A04(dAlA014, this, 143);
        dAlA014.A07 = migColorScheme6;
        AbstractC22359AkK.A1L(c2h4A0V, dAlA014.A05(), c58hA052);
        return C2H5.A03(c41681s62, c2h4A0V);
    }
}
