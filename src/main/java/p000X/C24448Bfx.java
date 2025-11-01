package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.Bfx */
/* loaded from: classes6.dex */
public final class C24448Bfx extends C1H4 {
    public float A00;
    public int A01;
    public int A02;
    public Drawable A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC165617oR.A07(this.A02);
        Integer num = C0RG.A00;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165647oU.A0P(null, num, 0, jA07), num, this.A03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V.A00, C01942._name_removed__res_0x7f1f06c6);
        c1071951tA05.A1o(c28u);
        float f = this.A00;
        c1071951tA05.A0p(f);
        c1071951tA05.A0a(f);
        c1071951tA05.A2P(this.A01);
        c1071951tA05.A0D();
        return AbstractC22354AkF.A0b(c1071951tA05.A01, c41681s6, c2h4A0V, c29xA0T);
    }
}
