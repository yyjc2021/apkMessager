package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170747y7 extends C1H4 {
    public final int A00;
    public final Drawable A01;
    public final C29X A02;
    public final C29X A03;
    public final String A04;
    public final String A05;
    public final Function0 A06;

    public C170747y7(Drawable drawable, C29X c29x, C29X c29x2, String str, String str2, Function0 function0, int i) {
        C24750yX.A0G(drawable, 1);
        C24750yX.A0G(str, 2);
        this.A01 = drawable;
        this.A04 = str;
        this.A05 = str2;
        this.A00 = i;
        this.A02 = c29x;
        this.A03 = c29x2;
        this.A06 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C2IK c2ikA2N = null;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A01, "android.widget.Button", 0));
        Drawable drawable = this.A01;
        Integer num = C0RG.A00;
        C29X c29x2 = new C29X(c29x, new C61692qy(num, drawable, 2));
        String str = this.A04;
        if (str != null) {
            c29x2 = new C29X(c29x2, new C61692qy(C0RG.A0N, str, 0));
        }
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190058);
        long jA052 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190058);
        Integer num2 = C0RG.A1G;
        C29X c29xA00 = new C29X(new C29X(c29x2, new C61682qx(num2, 0, jA05)), new C61682qx(C0RG.A02, 0, jA052)).A00(this.A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00((C1GB) this.A06.invoke());
        String str2 = this.A05;
        if (str2 != null && str2.length() != 0) {
            C29X c29xA002 = new C29X(new C29X(new C29X(null, new C61682qx(num2, 0, AbstractC480029j.A05(c2h4, 2132344911))), new C61682qx(C0RG.A03, 0, AbstractC480029j.A05(c2h4, C01882._name_removed__res_0x7f19002f))), new C61692qy(num, c28u, 1)).A00(this.A03);
            C29W c29w = C29W.A02;
            int i = this.A00;
            long jA053 = AbstractC480029j.A05(c2h4, C01882._name_removed__res_0x7f190030);
            Typeface typeface = Typeface.DEFAULT;
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
            C2IM c2imA05 = C2IK.A05(c2h4.A00, 0);
            c2imA05.A34(str2);
            c2imA05.A2z(null);
            c2imA05.A2o(i);
            c2imA05.A2s(C2H6.A00(AbstractC480329m.A01(c2h4), jA053));
            c2imA05.A2u(0);
            c2imA05.A2v(typeface);
            c2imA05.A2n(-7829368);
            c2imA05.A2g(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
            c2imA05.A2c(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
            c2imA05.A2e(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
            c2imA05.A2b(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
            c2imA05.A30(c29w);
            c2imA05.A2k(0);
            c2imA05.A31(enumC49722Gy);
            c2imA05.A2h(1.0f);
            c2imA05.A37(false);
            c2imA05.A2m(0);
            c2imA05.A2l(Integer.MAX_VALUE);
            c2imA05.A33(null);
            c2imA05.A32(null);
            c2imA05.A2Y(C2H6.A00(AbstractC480329m.A01(c2h4), jDoubleToRawLongBits));
            c2imA05.A2Z(0.0f);
            c2imA05.A39(true);
            c2imA05.A35(false);
            c2imA05.A38(false);
            c2imA05.A36(true);
            c2imA05.A1m(null);
            c2imA05.A2y(null);
            AbstractC49322Fi.A00(c2imA05, c29xA002);
            c2ikA2N = c2imA05.A2N();
        }
        c2h4.A00(c2ikA2N);
        return C2H5.A0g(c41681s6, c2h4, c29xA00, null, null, c28u, null, null, false);
    }
}
