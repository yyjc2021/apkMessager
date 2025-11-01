package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.format.DateUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196199Mo extends C1H4 {
    public MigColorScheme A00;
    public C190438xx A01;

    private final C56832gd A05(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, C28u c28u, String str, List list, int i, int i2) {
        C56812gb c56812gb = new C56812gb(list, null);
        C56842ge c56842geA0m = AbstractC165607oQ.A0m(fbUserSession, interfaceC881248q.AgU());
        MigColorScheme migColorScheme = this.A00;
        c56842geA0m.A2U(migColorScheme);
        c56842geA0m.A2R(24.0f);
        C56832gd c56832gd = c56842geA0m.A01;
        c56832gd.A00 = i;
        c56842geA0m.A1o(c28u);
        c56842geA0m.A2S(i2);
        c56842geA0m.A2V(c56812gb);
        c56832gd.A0B = true;
        c56842geA0m.A2W(true);
        c56832gd.A01 = migColorScheme.AlR();
        c56842geA0m.A2H(true);
        c56842geA0m.A2L(str);
        c56842geA0m.A0L();
        return c56842geA0m.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0Z;
        C9KC c9kc;
        C26T c26tA0Y;
        C2H9 c2h9A2N;
        int i;
        C2H9 c2h9A2N2;
        C1GB c1gbA05;
        C9KB c9kb;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C190438xx c190438xx = this.A01;
        C28u c28u = c190438xx.A0A;
        EnumC49622Gn enumC49622Gn = c190438xx.A0B;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, 0);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA002, AbstractC165607oQ.A0s(C0RG.A08, 0, jA0G), 0, AbstractC165617oR.A06());
        String str = c190438xx.A0G;
        C9HD c9hd = c190438xx.A08;
        if (c9hd != null) {
            long seconds = c9hd.A00 - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
            strA0Z = seconds > 0 ? AbstractC10760Rg.A0Z(AbstractC480029j.A08(c479229a, 2132031882), DateUtils.formatElapsedTime(seconds)) : "";
        } else {
            strA0Z = null;
        }
        String strA0Z2 = AbstractC10760Rg.A0Z(str, strA0Z);
        if (strA0Z2 != null) {
            c29xA0K = AbstractC165637oT.A0U(c29xA0K, strA0Z2, 0);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C9HD c9hd2 = this.A01.A08;
        if (c9hd2 == null) {
            c9kc = null;
        } else {
            MigColorScheme migColorScheme = this.A00;
            C24750yX.A0G(migColorScheme, 1);
            c9kc = new C9KC();
            c9kc.A00 = migColorScheme;
            c9kc.A01 = c9hd2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2h4A0V.A00(c9kc);
        String str2 = this.A01.A0J;
        if (str2 == null) {
            c26tA0Y = null;
        } else {
            C29X c29xA003 = C61682qx.A00(null, C0RG.A0D, 0, AbstractC165627oS.A0B());
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c26tA0Y = AbstractC165607oQ.A0Y(A05(fbUserSessionA0G, c2h4A0V2, C28u.FLEX_START, AbstractC480029j.A08(c2h4A0V2, 2132033089), C24750yX.A07(str2), 1, 1), c41681s62, c2h4A0V2, c29xA003);
        }
        C190438xx c190438xx2 = this.A01;
        String str3 = c190438xx2.A0M;
        if (str3 == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            c2heA0p.A2q(str3);
            c2heA0p.A2L(str3);
            c2heA0p.A2p(this.A00);
            c2heA0p.A2X();
            c2heA0p.A2U();
            c2heA0p.A2O(this.A01.A0A.ordinal() == 1 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER);
            c2heA0p.A0v(0.0f);
            Context contextA00 = AbstractC480329m.A00(c2h4A0V);
            int iMin = c190438xx2.A02;
            double d = AbstractC165617oR.A0A(contextA00).fontScale;
            if (d < 1.5d) {
                i = d >= 1.2d ? 3 : 2;
                c2heA0p.A2g(iMin);
                c2h9A2N = c2heA0p.A2N();
            }
            iMin = Math.min(i, iMin);
            c2heA0p.A2g(iMin);
            c2h9A2N = c2heA0p.A2N();
        }
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V3.A00(c26tA0Y);
        AbstractC165627oS.A1G(c2h9A2N, c41681s63, c2h4A0V3, c2h4A0V);
        String str4 = this.A01.A0L;
        if (str4 == null) {
            c2h9A2N2 = null;
        } else {
            C2HE c2heA05 = C2H9.A05(c41681s63, 0);
            c2heA05.A2q(str4);
            c2heA05.A2L(str4);
            c2heA05.A2p(this.A00);
            c2heA05.A2Z();
            c2heA05.A2V();
            c2heA05.A2O(this.A01.A0A.ordinal() == 1 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER);
            c2heA05.A0v(0.0f);
            c2heA05.A2g(1);
            c2h9A2N2 = c2heA05.A2N();
        }
        c2h4A0V.A00(c2h9A2N2);
        C190438xx c190438xx3 = this.A01;
        Integer num3 = c190438xx3.A0F;
        if (num3 == num2) {
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s63);
            c22876At8A05.A2Q(this.A00);
            c22876At8A05.A2P(24.0f);
            c22876At8A05.A0G();
            c22876At8A05.A0r(12.0f);
            c1gbA05 = c22876At8A05.A2N();
        } else if (num3 == num) {
            C28u c28u2 = C28u.CENTER;
            C29X c29xA004 = C61682qx.A00(C61692qy.A01(null, num2, c28u2, 1), C0RG.A0D, 0, jA0G);
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
            Drawable drawableA0A = AbstractC93754aD.A0O().A0A(EnumC34131dQ.A2x, this.A00.Ajl());
            C41681s6 c41681s64 = c2h4A0V4.A00;
            C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA0A, c41681s64, 0);
            c49312FhA0g.A0a(22.0f);
            c49312FhA0g.A0p(22.0f);
            c49312FhA0g.A0t(2.0f);
            c49312FhA0g.A2T(ImageView.ScaleType.FIT_XY);
            c49312FhA0g.A1o(c28u2);
            AbstractC165607oQ.A1Q(c2h4A0V4, c49312FhA0g);
            C2HE c2heA052 = C2H9.A05(c41681s64, 0);
            c2heA052.A2X();
            c2heA052.A2n(C29V.A06);
            c2heA052.A2O(Layout.Alignment.ALIGN_NORMAL);
            c2heA052.A1o(c28u2);
            c2heA052.A2p(this.A00);
            c2heA052.A01.A0X = false;
            AbstractC165607oQ.A1S(c2heA052, c2h4A0V4, 2132033088);
            c2heA052.A2g(1);
            c2heA052.A2R();
            AbstractC93744aC.A1H(c2h4A0V4, c2heA052);
            c1gbA05 = C2H5.A0Y(c41681s63, c2h4A0V4, c29xA004);
        } else {
            List list = c190438xx3.A0N;
            c1gbA05 = !list.isEmpty() ? A05(fbUserSessionA0G, c2h4A0V, C28u.CENTER, this.A01.A0H, list, c190438xx3.A01, 3) : null;
        }
        c2h4A0V.A00(c1gbA05);
        AnonymousClass834 anonymousClass834 = this.A01.A05;
        if (anonymousClass834 == null) {
            c9kb = null;
        } else {
            String strValueOf = String.valueOf(anonymousClass834.A00);
            MigColorScheme migColorScheme2 = this.A00;
            C24750yX.A0G(migColorScheme2, 2);
            c9kb = new C9KB();
            c9kb.A01 = anonymousClass834;
            c9kb.A00 = migColorScheme2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC138016dJ.A01(c9kb, strValueOf);
        }
        c2h4A0V.A00(c9kb);
        return C2H5.A0L(c41681s6, c2h4A0V, c29xA0K, c28u, enumC49622Gn);
    }
}
