package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class IM9 extends C1H4 {
    public int A00;
    public Drawable A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 1.0f, 1));
        Integer num2 = C0RG.A00;
        C29X c29xA0Q = AbstractC165647oU.A0Q(c29xA0d, num2, num, 100.0f, zA1b ? 1 : 0);
        int i = this.A00;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(c29xA0Q, num2, i == 0 ? null : c479229a.A06.A0C.getDrawable(i), 2), new C43994Kop(12, c479229a, this), 2);
        C29X c29xA0R = AbstractC165637oT.A0R(null, num, 2, true);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V.A00, zA1b ? 1 : 0);
        c49312FhA05.A2S(this.A01);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER_CROP);
        c49312FhA05.A0V(1.0f);
        AbstractC49322Fi.A00(c49312FhA05, c29xA0W);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0R);
    }
}
