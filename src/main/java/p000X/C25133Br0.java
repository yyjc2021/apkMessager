package p000X;

import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Br0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25133Br0 extends C1H4 {
    public static final long A0D = Double.doubleToRawLongBits(150.0d);
    public static final long A0E = Double.doubleToRawLongBits(200.0d);
    public int A00;
    public long A01;
    public C0X0 A02;
    public FbUserSession A03;
    public CRS A04;
    public C23082Awn A05;
    public C26986Cmo A06;
    public MigColorScheme A07;
    public List A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29672DwR.A00(this, 12));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29672DwR.A00(this, 13));
        C2JG c2jgA003 = C2JB.A00(c479229a, C29672DwR.A00(this, 14));
        int i = this.A00;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC93754aD.A0S(num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0S, num2, 100.0f, 0);
        C23197Ayp c23197Ayp = new C23197Ayp(i, 0, AbstractC480329m.A00(c479229a));
        E55 e55 = new E55(4, c2jgA00, this);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120895ms c120895ms = new C120895ms(c41681s6);
        C29X c29xA0S2 = AbstractC93754aD.A0S(num, 100.0f, 0);
        C28u c28u = C28u.CENTER;
        C29X c29xA01 = C61692qy.A01(c29xA0S2, num, c28u, 1);
        C41681s6 c41681s62 = c120895ms.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132027469);
        C29T c29t = C29T.A03;
        MigColorScheme migColorScheme = this.A07;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29V c29v = C29V.A0B;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        C120895ms.A01(AbstractC165607oQ.A0Y(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s62, c2h4A0V, c29xA01), c120895ms, Integer.valueOf(i), null, false, false);
        List list = this.A08;
        C120895ms.A04(c120895ms, list, E10.A00, new E47(1, this, c2jgA003, AbstractC165627oS.A1Y(c2jgA002)));
        C120995n2 c120995n2 = new C120995n2(c4fk, c23197Ayp, null, null, null, c29xA00, null, AnonymousClass657.A00(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), i, z), c120895ms.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e55, true, true, true, true, true, true, false);
        C27160Cpr c27160Cpr = new C27160Cpr(c2jgA003, this);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s63);
        AbstractC22357AkI.A1L(migColorScheme, c93934aXA05, false);
        c93934aXA05.A2V(new C28262DSi(this.A0A, 10));
        AbstractC22354AkF.A1W(c93934aXA05, c2h4A0V2, 2132027480);
        c93934aXA05.A2b(true);
        int i2 = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(null);
        c141436jZ.A00(migColorScheme);
        c141436jZ.A00 = C01903.fb_ic_copy_24;
        c141436jZ.A09 = AbstractC165607oQ.A1b(list);
        AbstractC22359AkK.A1M(c2h4A0V2, c93934aXA05, AbstractC22354AkF.A0m(new DS7(14, c2jgA003, c2jgA002, this), c141436jZ));
        c2h4A0V2.A00(c120995n2);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            C29X c29xA0R = AbstractC22362AkN.A0R(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), AbstractC165607oQ.A0t(num, c28u, 1));
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C1071951t c1071951tA05 = C1071851s.A05(c2h4A0V3.A00, 0);
            c1071951tA05.A0p(48.0f);
            c1071951tA05.A0a(48.0f);
            c1071951tA05.A1o(c28u);
            c1071951tA05.A0D();
            AbstractC22358AkJ.A1C(c1071951tA05.A01, c41681s63, c2h4A0V3, c2h4A0V2, c29xA0R);
        } else if (list.isEmpty()) {
            C29X c29xA0R2 = AbstractC22362AkN.A0R(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), AbstractC165607oQ.A0t(num, c28u, 1));
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            long jA05 = AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f190027);
            long jA052 = AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f190014);
            long jA053 = AbstractC480029j.A05(c2h4A0V4, C01882._name_removed__res_0x7f19000a);
            C29X c29xA012 = C61692qy.A01(AbstractC165647oU.A0Q(null, num, num2, 100.0f, 0), num, c28u, 1);
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
            long j = A0D;
            Integer num3 = C0RG.A0C;
            C29X c29xA002 = C61682qx.A00(null, num3, 0, j);
            C41681s6 c41681s65 = c2h4A0V5.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
            long j2 = A0E;
            AbstractC165627oS.A1I(new C25014Bp5(AbstractC165637oT.A0N(C61682qx.A00(null, num, 0, j2), AbstractC165607oQ.A0s(num3, 0, j2), num, c28u, 1), CJ9.A02, null, new BW6(null, null, null, new CAX(COA.A12, 1.6981132f, false), null, "", null, null, null, null, true, true), migColorScheme, false), c41681s65, c2h4A0V6, c2h4A0V5, c29xA002);
            String strA082 = AbstractC480029j.A08(c2h4A0V5, 2132027471);
            C29T c29t2 = C29T.A0C;
            Layout.Alignment alignment2 = Layout.Alignment.ALIGN_CENTER;
            C29V c29v2 = C29V.A09;
            long jA0F = AbstractC165627oS.A0F();
            Integer num4 = C0RG.A0A;
            C29X c29xA003 = C61682qx.A00(null, num4, 0, jA0F);
            Integer num5 = C0RG.A0D;
            c2h4A0V5.A00(new C2H1(alignment2, truncateAt, interfaceC90634Ku, null, C61682qx.A00(c29xA003, num5, 0, jA0F), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, strA082, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
            C2H4 c2h4A0P = AbstractC22360AkL.A0P(new C2H1(alignment2, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(null, num4, 0, jA0F), num5, 0, jA0F), null, enumC49722Gy, c29v2, null, C29T.A02, migColorScheme, null, AbstractC480029j.A08(c2h4A0V5, 2132027470), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false), c41681s65, c2h4A0V5);
            C29672DwR c29672DwRA00 = C29672DwR.A00(this, 11);
            C4A4 c4a4 = new C4A4(ImageView.ScaleType.CENTER_INSIDE, EnumC34131dQ.A68, EnumC45771zl.SIZE_36, null, EnumC45781zm.A0J, migColorScheme, num2);
            C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(C61682qx.A00(AbstractC165637oT.A0M(C61682qx.A00(C61682qx.A00(null, num, 0, jA05), num3, 0, jA05), AbstractC165607oQ.A0s(num4, 0, jA052), 0, jA04), C0RG.A08, 0, jA053), num, AbstractC480029j.A07(c2h4A0P, C01903.msgr_quicksnap_consumption_reaction_background), 2), C22690Apq.A01(c29672DwRA00, 12), 2);
            C41681s6 c41681s66 = c2h4A0P.A00;
            AbstractC165627oS.A1I(c4a4, c41681s66, AbstractC165627oS.A0V(c41681s66), c2h4A0P, c29xA0W);
            AbstractC165627oS.A1I(AbstractC22355AkG.A0I(C2H5.A0U(c41681s65, c2h4A0P), c41681s64, c2h4A0V5, c29xA012), c41681s63, c2h4A0V4, c2h4A0V2, c29xA0R2);
        }
        if (AbstractC165627oS.A1Y(c2jgA002) && !list.isEmpty()) {
            C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s63, migColorScheme);
            c93934aXA0l.A2a(false);
            c93934aXA0l.A2U(EnumC34121dP.A06);
            c93934aXA0l.A2V(InterfaceC36401HRb.A01);
            c93934aXA0l.A2X(AbstractC22355AkG.A0t(c2h4A0V2, ((Set) c2jgA003.A00()).size(), 2132027482));
            c93934aXA0l.A2b(true);
            C141436jZ c141436jZ2 = new C141436jZ(null);
            c141436jZ2.A00(migColorScheme);
            c141436jZ2.A00 = C01903.fb_ic_dots_3_horizontal_24;
            c141436jZ2.A09 = !((Collection) c2jgA003.A00()).isEmpty();
            AbstractC22359AkK.A1M(c2h4A0V2, c93934aXA0l, AbstractC22354AkF.A0m(new DS7(15, c2jgA003, c27160Cpr, this), c141436jZ2));
        }
        return C2H5.A03(c41681s6, c2h4A0V2);
    }
}
