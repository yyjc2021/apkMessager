package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bo7 */
/* loaded from: classes6.dex */
public final class C24954Bo7 extends C1H4 {
    public final Function0 A00;
    public final MigColorScheme A01;
    public final String A02;
    public final String A03;

    public C24954Bo7(MigColorScheme migColorScheme, String str, String str2, Function0 function0) {
        C24750yX.A0G(migColorScheme, 3);
        this.A03 = str;
        this.A02 = str2;
        this.A01 = migColorScheme;
        this.A00 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, zA1b ? 1 : 0, AbstractC22357AkI.A07());
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0P(c29xA00, num, zA1b ? 1 : 0), num, C22597AoG.A00(this, 24));
        long jA05 = AbstractC22356AkH.A05();
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA0Y, AbstractC22353AkE.A0l(zA1b ? 1 : 0, jA05), zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A04));
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA003 = C61682qx.A00(null, C0RG.A1G, zA1b ? 1 : 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        MigColorScheme migColorScheme = this.A01;
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A0B;
        C29W c29w = C29W.A02;
        String str = this.A03;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        AbstractC165627oS.A1I(AbstractC165607oQ.A0c(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA01, c29w, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, true, zA1b), c41681s63, c2h4A0V3, c29xA003), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        String str2 = this.A02;
        if (str2 != null) {
            C29X c29xA004 = C61672qw.A00(null, C0RG.A0C, 0.0f, 1);
            AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, AbstractC165607oQ.A0b(C22597AoG.A00(this, 23)), AbstractC22363AkO.A0J(C61692qy.A01(null, num, c28u, 1), enumC45451zD, zA1b ? 1 : 0), c29w, enumC49722Gy, C29V.A07, null, c29t, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, zA1b, true, zA1b, zA1b, zA1b, zA1b), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA004);
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA0K);
    }
}
