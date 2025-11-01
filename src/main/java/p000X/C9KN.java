package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.9KN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KN extends C1H4 {
    public FbUserSession A00;
    public C1290065y A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(65813);
        C2JG c2jgA00 = C2JB.A00(c479229a, AY8.A00);
        String str = this.A02;
        C1290065y c1290065y = this.A01;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C22490AmU(27, this, c273418wA00), new Object[]{str, c1290065y});
        Drawable drawable2 = (Drawable) C2J4.A00(c479229a, new C22490AmU(26, this, c273418wA00), new Object[]{str, c1290065y});
        C2JI.A00(c479229a, new C22490AmU(25, this, C2J4.A00(c479229a, new C22590Ao9(c2jgA00, 21), new Object[0])), new Object[]{str});
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0V(C0RG.A0Y, c2gd, 1), C0RG.A01, 1, 9221401712017801216L);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int[] iArr = {AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f1802e1), AbstractC480329m.A00(c2h4A0V).getColor(C01872._name_removed__res_0x7f1802e2)};
        C41681s6 c41681s62 = c2h4A0V.A00;
        C179548cE c179548cEA07 = C179548cE.A07(c41681s62, iArr, 0);
        c179548cEA07.A2Q(this.A01);
        c179548cEA07.A25(c2gd);
        c179548cEA07.A0Q();
        c2h4A0V.A00(c179548cEA07.A2N());
        boolean zA1Y = AbstractC165627oS.A1Y(c2jgA00);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        if (zA1Y) {
            AbstractC165627oS.A1B(drawable, c49312FhA05, c2gd);
        } else {
            AbstractC165627oS.A1B(drawable2, c49312FhA05, c2gd);
        }
        return AbstractC165617oR.A0J(c49312FhA05.A2N(), c41681s6, c2h4A0V, c29xA00);
    }
}
