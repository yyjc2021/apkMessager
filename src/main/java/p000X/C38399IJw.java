package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ProgressBar;

/* renamed from: X.IJw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38399IJw extends C1H4 {
    public NG9 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, zA1b ? 1 : 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, zA1b ? 1 : 0);
        NG9 ng9 = this.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC22360AkL.A0W(C61692qy.A01(c29xA002, num, new C480229l(JV7.A00(ng9.A0G, EnumC41571rt.A0G)), 2), C43815Kln.A00, 2), num2, "android.widget.ProgressBar", zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA003 = C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        long jA0A = AbstractC22357AkI.A0A();
        ProgressBar progressBar = new ProgressBar(ng9.A00);
        progressBar.setIndeterminate(true);
        int iA01 = AbstractC22356AkH.A01(c41681s63, jA0A);
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        C24750yX.A0C(indeterminateDrawable);
        C1071951t c1071951tA05 = C1071851s.A05(c41681s63, zA1b ? 1 : 0);
        c1071951tA05.A1J(iA01);
        c1071951tA05.A01.A01 = indeterminateDrawable;
        c1071951tA05.A0D();
        C1071851s c1071851s = c1071951tA05.A01;
        C24750yX.A0C(c1071851s);
        AbstractC22358AkJ.A1D(c1071851s, c41681s62, c2h4A0V2, c2h4A0V, c29xA003);
        return C2H5.A08(c41681s6, c2h4A0V, c29xA01);
    }
}
