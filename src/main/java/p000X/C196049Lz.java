package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196049Lz extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public EnumC179428c2 A02;
    public C181488gO A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        C24750yX.A0G(c479229a, 0);
        EnumC179428c2 enumC179428c2 = this.A02;
        boolean z = enumC179428c2.isForSelfMessage;
        EnumC49622Gn enumC49622Gn = z ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START;
        C29Y c29y = C29X.A02;
        long jA04 = z ? AbstractC165617oR.A04() : AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043);
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165637oT.A0M(C61682qx.A00(null, C0RG.A09, 0, jA04), AbstractC165607oQ.A0s(C0RG.A0A, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190008)), 0, enumC179428c2.isForSelfMessage ? AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009) : AbstractC165617oR.A04()), C0RG.A1G, new ED7(15, c479229a, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str2 = this.A05;
        if (str2 != null) {
            MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c2h4A0V.A00.A0C, 66203);
            String str3 = this.A06;
            SpannableStringBuilder spannableStringBuilderAppend = AbstractC165607oQ.A0A(str3).append((CharSequence) AbstractC10760Rg.A0N(str2, ' '));
            StyleSpan styleSpan = new StyleSpan(1);
            int length = str3.length();
            AbstractC165607oQ.A1H(spannableStringBuilderAppend, new ForegroundColorSpan(migColorSchemeA0Z.AwF()), length, AbstractC165627oS.A06(spannableStringBuilderAppend, styleSpan, length));
            str = spannableStringBuilderAppend;
        } else {
            str = this.A06;
        }
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2W();
        c2heA0p.A2V();
        c2heA0p.A2p(this.A04);
        c2heA0p.A2q(str);
        c2heA0p.A2m(EnumC49722Gy.A03);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0o(c41681s6, c2h4A0V, c29xA0T, enumC49622Gn);
    }
}
