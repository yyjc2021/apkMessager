package p000X;

import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7v1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7v1 extends C1H4 {
    public final List A00;
    public final Function0 A01;
    public final int A02;
    public final int A03;
    public final boolean A04;

    public C7v1(List list, Function0 function0, int i, int i2, boolean z) {
        this.A00 = list;
        this.A02 = i;
        this.A03 = i2;
        this.A04 = z;
        this.A01 = function0;
    }

    public static final C51932Rw A05(String str) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, str);
        c51932RwA00.A03(C2IU.A07);
        EnumC125495vT enumC125495vT = EnumC125495vT.A0A;
        c51932RwA00.A02 = new C2S0(enumC125495vT.A00());
        c51932RwA00.A03(C2IU.A03);
        c51932RwA00.A01(0.0f);
        c51932RwA00.A02 = new C2S0(enumC125495vT.A00());
        c51932RwA00.A02(0.0f);
        c51932RwA00.A02 = new C2S0(enumC125495vT.A00());
        return c51932RwA00;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String simpleName;
        String simpleName2;
        C24750yX.A0G(c479229a, 0);
        List list = this.A00;
        C1GB c1gb = (C1GB) AbstractC12100Xa.A0a(list, 0);
        String str = "additional_buttons_animation_key";
        if (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) {
            simpleName = "additional_buttons_animation_key";
        }
        C1GB c1gb2 = (C1GB) AbstractC12100Xa.A0a(list, 1);
        if (c1gb2 != null && (simpleName2 = c1gb2.getSimpleName()) != null) {
            str = simpleName2;
        }
        C2S1.A00(c479229a, A05(simpleName));
        C2S1.A00(c479229a, A05(str));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(AbstractC43351vP.A05(this.A03, this.A02));
        boolean z = this.A04;
        boolean z2 = z && list.size() > 1;
        C29Y c29y = C29X.A02;
        C186658qP c186658qP = new C186658qP(3, this, z2);
        Integer num = C0RG.A02;
        C29X c29x = new C29X(null, new C61692qy(num, c186658qP, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C1GB c1gb3 = (C1GB) obj;
            String simpleName3 = c1gb3.getSimpleName();
            C24750yX.A0C(simpleName3);
            C29X c29x2 = new C29X(null, new C61682qx(C0RG.A09, 0, Double.doubleToRawLongBits((i == 0 || !z) ? 0.0d : -27.0d)));
            C41681s6 c41681s62 = c2h4.A00;
            C29X c29x3 = new C29X(new C29X(c29x2, new C123305rI(c41681s62, EnumC51922Rv.LOCAL, simpleName3)), new C61692qy(num, new C169117vO(this, i, z2), 2));
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
            C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h42.A00, 0);
            c49312FhA05.A2S(shapeDrawable);
            c49312FhA05.A0p(23.0f);
            c49312FhA05.A0a(23.0f);
            c49312FhA05.A25(C2GD.ABSOLUTE);
            c49312FhA05.A1o(C28u.CENTER);
            c2h42.A00(c49312FhA05.A2N());
            c2h42.A00(c1gb3);
            C26T c26tA0H = C2H5.A0H(c41681s62, c2h42, c29x3, null, null, null, enumC49622Gn, null, false);
            AbstractC138016dJ.A01(c26tA0H, simpleName3);
            c2h4.A00(c26tA0H);
            i = i2;
        }
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
