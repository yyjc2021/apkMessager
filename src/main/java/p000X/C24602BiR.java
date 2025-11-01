package p000X;

import android.text.SpannableStringBuilder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.BiR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24602BiR extends C1H4 {
    public int A00;
    public long A01;
    public C273418w A02;
    public C26873Ckx A03;
    public MigColorScheme A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25014Bp5 c25014Bp5;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A04)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22362AkN.A1T(this.A04, c93934aXA05, zA1b);
        C28261DSh.A01(c2h4A0V, c93934aXA05, this, 131);
        boolean z = this.A05;
        MigColorScheme migColorScheme = this.A04;
        String strA09 = AbstractC480029j.A09(c2h4A0V, AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(this.A02), C0RG.A0V, this.A01), 2132023631);
        CAZ cazA00 = CAZ.A00(COA.A0u, null);
        if (z) {
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s62), this.A00, R.plurals._name_removed__res_0x7f12004c)).append((CharSequence) "\n\n").append((CharSequence) AbstractC480029j.A08(c2h4A0V, 2132023616));
            C24750yX.A0C(spannableStringBuilderAppend);
            c25014Bp5 = new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, 154), null, AbstractC480029j.A08(c2h4A0V, 2132023632), null), cazA00, spannableStringBuilderAppend, null, strA09, null, zA1b, true), null, migColorScheme, zA1b);
        } else {
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5S;
            String strA0r = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s62), this.A00, R.plurals._name_removed__res_0x7f12004c);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            c25014Bp5 = new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFG.A00(this, 155), null, AbstractC480029j.A08(c2h4A0V, 2132022278), null), cazA00, null, null, strA09, AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA0r), BSR.A00(EnumC34131dQ.A24, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022279)), BSR.A00(EnumC34131dQ.A7h, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022280))), zA1b, true), null, migColorScheme, zA1b);
        }
        return AbstractC165607oQ.A0Y(c25014Bp5, c41681s6, c2h4A0V, c29xA00);
    }
}
