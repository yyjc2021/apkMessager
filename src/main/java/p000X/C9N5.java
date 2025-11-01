package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9N5 */
/* loaded from: classes5.dex */
public final class C9N5 extends C1H4 {
    public final Drawable A00;
    public final C29X A01;
    public final Integer A02;
    public final String A03;

    public C9N5(Drawable drawable, C29X c29x, Integer num, String str) {
        C24750yX.A0G(str, 1);
        this.A03 = str;
        this.A00 = drawable;
        this.A02 = num;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.Button", 0)), C0RG.A00, AbstractC168877uz.A01(AbstractC480329m.A00(c479229a), this.A02));
        String str = this.A03;
        if (str != null) {
            c29xA0T = AbstractC165637oT.A0U(c29xA0T, str, 0);
        }
        C29X c29xA00 = C61682qx.A00(c29xA0T, C0RG.A07, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19000c)).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V.A00, 0);
        c49312FhA05.A2S(this.A00);
        c49312FhA05.A1K(C01882._name_removed__res_0x7f19000b);
        c49312FhA05.A1A(C01882._name_removed__res_0x7f19000b);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        return new C2YA(C2H5.A0B(c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
