package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.List;

/* renamed from: X.Bky */
/* loaded from: classes6.dex */
public final class C24759Bky extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public C26812Cjx A02;
    public C44941yE A03;
    public C4KC A04;
    public MigColorScheme A05;
    public List A06;
    public boolean A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CharSequence charSequenceA08;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num, true, 2), num, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A05;
        int iBHB = migColorScheme.BHB();
        Integer num2 = C0RG.A00;
        C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA0a, num2, iBHB, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num2, C29963E3e.A00(this, 6));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V2);
        int i = D9Y.A00;
        int i2 = D9Y.A01;
        LightColorScheme.A00();
        MigColorScheme migColorScheme2 = this.A05;
        C24750yX.A0G(migColorScheme2, zA1b ? 1 : 0);
        boolean z = this.A07;
        if (z) {
            AbstractC30254EFd abstractC30254EFdA01 = AbstractC165627oS.A0p().A01(AbstractC480329m.A00(c2h4A0V2), this.A00, this.A05, num2);
            C0DK c0dkA0H = AbstractC165637oT.A0H(AbstractC480329m.A00(c2h4A0V2));
            c0dkA0H.A02(this.A08 ? 2132033617 : 2132033616);
            c0dkA0H.A06(abstractC30254EFdA01, "[[learn more]]", AbstractC480029j.A08(c2h4A0V2, 2132033621), 33);
            charSequenceA08 = c0dkA0H.A00();
        } else {
            charSequenceA08 = AbstractC480029j.A08(c2h4A0V2, this.A08 ? 2132033615 : 2132033622);
        }
        CharSequence charSequence = charSequenceA08;
        C24750yX.A0G(charSequence, zA1b ? 1 : 0);
        c58hA0X.A2P(D9Y.A00(C29V.A0B, C29T.A02, migColorScheme2, charSequence, i2, i, i2, -1L, z));
        AbstractC165627oS.A1H(c58hA0X.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y);
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        c2SdA05.A2a(true);
        AbstractC22352AkD.A1I(c41681s62);
        C45151ya c45151ya = new C45151ya();
        c45151ya.A06 = migColorScheme;
        c45151ya.A00 = this.A01;
        c45151ya.A09 = this.A06;
        c45151ya.A02 = this.A03;
        c45151ya.A07 = C96P.A00;
        c45151ya.A03 = this.A04;
        c2SdA05.A2W(c45151ya);
        c2SdA05.A0J();
        return AbstractC165607oQ.A0Y(c2SdA05.A2N(), c41681s6, c2h4A0V, c29xA0Q);
    }
}
