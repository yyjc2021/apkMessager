package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BgR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24478BgR extends C1H4 {
    public Context A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0k = C18O.A0k(C1CO.A0B(c479229a, 0), 36889177752799056L);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C2JG c2jgA00 = C2JB.A00(c479229a, C29673DwS.A00(this, 23));
        C41681s6 c41681s6 = c479229a.A06;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        String strA09 = AbstractC480029j.A09(c479229a, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132026910);
        String strA092 = AbstractC480029j.A09(c479229a, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132026896);
        C273418w c273418wA0T = AbstractC22354AkF.A0T();
        EFW efwA0p = AbstractC165627oS.A0p();
        Context contextA00 = AbstractC480329m.A00(c479229a);
        MigColorScheme migColorScheme = this.A02;
        AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, new ViewOnClickListenerC27916DEp(c273418wA0T, this, strA0k, 3), migColorScheme, efwA0p);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) strA09);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) strA092);
        spannableStringBuilder.setSpan(abstractC30254EFdA0h, strA09.length() + 1, spannableStringBuilder.length(), 33);
        DBB dbbA00 = c27464CvYA0k.A00(c41681s6, migColorScheme);
        String strA093 = AbstractC480029j.A09(c479229a, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132026908);
        CharSequence charSequenceA09 = spannableStringBuilder;
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            charSequenceA09 = AbstractC480029j.A09(c479229a, AbstractC93744aC.A0k(resourcesA09, 2132026101), 2132026909);
        }
        CharSequence charSequence = charSequenceA09;
        C24750yX.A0G(charSequence, 0);
        DBB.A06(dbbA00, new C22959AuW(9, c2jgA00, c479229a, this), charSequence, strA093, AbstractC165627oS.A1Y(c2jgA00));
        return dbbA00.A0A();
    }
}
