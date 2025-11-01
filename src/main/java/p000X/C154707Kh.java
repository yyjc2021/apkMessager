package p000X;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.7Kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154707Kh extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC93754aD.A0S(num, 100.0f, zA1b ? 1 : 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA01 = C61692qy.A01(C61692qy.A01(new C29X(C61682qx.A00(C61682qx.A00(c29xA0S, C0RG.A06, zA1b ? 1 : 0, C18O.A05(enumC45451zD)), C0RG.A07, zA1b ? 1 : 0, C18O.A05(enumC45451zD)), new C80U(C0RG.A1O, C18O.A05(EnumC45451zD.A04))), num, new C480229l(this.A01.AeB()), 2), C0RG.A05, ViewOutlineProvider.BOUNDS, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A2Q();
        AbstractC93744aC.A1D(c2heA05, EnumC45451zD.A03);
        String str = this.A04;
        String str2 = this.A02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str).append((CharSequence) System.getProperty(C18M.A00(28))).append((CharSequence) str2);
        spannableStringBuilder.setSpan(new StyleSpan(1), zA1b ? 1 : 0, str != null ? str.length() : 0, 17);
        c2heA05.A2q(spannableStringBuilder);
        c2heA05.A2p(this.A01);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        String str3 = this.A03;
        C24068BZp c24068BZpA05 = C25458Bww.A05(c41681s62);
        c24068BZpA05.A2Q(this.A00);
        c24068BZpA05.A0q(100.0f);
        c24068BZpA05.A2T(str3);
        AbstractC93744aC.A1E(c24068BZpA05, enumC45451zD);
        c24068BZpA05.A2R(this.A01);
        c24068BZpA05.A1a(new C49332Fj(new C29971E3m(18, c2h4A00, this)));
        C25458Bww c25458BwwA2N = c24068BZpA05.A2N();
        C24750yX.A0C(c25458BwwA2N);
        c2h4A00.A00(c25458BwwA2N);
        return C2H5.A0E(c41681s6, c2h4A00, c29xA01);
    }
}
