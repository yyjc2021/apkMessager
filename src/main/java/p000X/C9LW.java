package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import com.facebook.orca.R$color.C01872;
import redex.C$StoreFenceHelper;

/* renamed from: X.9LW */
/* loaded from: classes5.dex */
public final class C9LW extends C1H4 {
    public float A00;
    public Uri A01;
    public C1GB A02;
    public C28u A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(68570);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZB.A00);
        Boolean bool = (Boolean) c2jgA00.A00();
        Object objA00 = C2J4.A00(c479229a, new C22430AlU(26, c2jgA00, bool.booleanValue()), new Object[]{bool});
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, c2gd, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(130.0d);
        C49302Fg c49302FgA2N = null;
        C29X c29xA0I = AbstractC165637oT.A0I(C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A00, 0, jDoubleToRawLongBits), C0RG.A0C, 0, jDoubleToRawLongBits), -13.0d, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str = this.A04;
        AbstractC165627oS.A1I(new C9O0(str, this.A01), c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        C26T c26tA0O = C2H5.A0O(c41681s6, c2h4A0V, null, enumC49622Gn);
        C2JI.A00(c479229a, new C187348rc(38, objA00, c273418wA00, this), new Object[]{str, objA00});
        C28u c28u = this.A03;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V4.A00(c26tA0O);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V4.A00, 0);
            Context contextA00 = AbstractC480329m.A00(c2h4A0V4);
            float f = this.A00;
            C9WB c9wb = new C9WB();
            GradientDrawable gradientDrawable = new GradientDrawable();
            c9wb.A03 = gradientDrawable;
            c9wb.A02 = ValueAnimator.ofFloat(0.0f, 1.0f);
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(f);
            gradientDrawable.setColor(contextA00.getColor(C01872._name_removed__res_0x7f1802e2));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1B(c9wb, c49312FhA05, c2gd);
            c49302FgA2N = c49312FhA05.A2N();
        }
        c2h4A0V4.A00(c49302FgA2N);
        AbstractC165627oS.A1G(this.A02, c41681s63, c2h4A0V4, c2h4A0V3);
        return C2H5.A0P(c41681s6, c2h4A0V3, c28u);
    }
}
