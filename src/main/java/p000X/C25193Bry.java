package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bry */
/* loaded from: classes6.dex */
public final class C25193Bry extends C1H4 {
    public final Uri A00;
    public final Uri A01;
    public final FbUserSession A02;
    public final Function0 A03;
    public final Function0 A04;
    public final C1GB A05;
    public final String A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C25193Bry(Uri uri, Uri uri2, FbUserSession fbUserSession, C1GB c1gb, String str, String str2, Function0 function0, Function0 function02, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A06 = str;
        this.A07 = str2;
        this.A00 = uri;
        this.A01 = uri2;
        this.A0A = z;
        this.A09 = z2;
        this.A08 = z3;
        this.A05 = c1gb;
        this.A03 = function0;
        this.A04 = function02;
    }

    public static final C2IK A05(C41681s6 c41681s6, InterfaceC881248q interfaceC881248q, C29X c29x, String str) {
        Context context = c41681s6.A0C;
        Typeface typefaceA01 = C43911wQ.A01(context, C0RG.A0C);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        int color = context.getColor(C01872._name_removed__res_0x7f180095);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(interfaceC881248q.AgU(), str, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(color);
        AbstractC165627oS.A1M(c2imA0h, interfaceC881248q.BAl(), 0, jA0A);
        AbstractC165647oU.A0s(typefaceA01, c2imA0h, interfaceC881248q, jA04);
        AbstractC165627oS.A1L(c2imA0h, null, 0);
        c2imA0h.A2V();
        c2imA0h.A37(true);
        c2imA0h.A2m(0);
        c2imA0h.A2T();
        c2imA0h.A33(null);
        c2imA0h.A32(null);
        AbstractC165647oU.A17(c2imA0h, AbstractC22356AkH.A02(interfaceC881248q, jA04), true, false);
        return AbstractC165627oS.A0Z(c29x, c2imA0h);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        double d;
        C29X c29xA00;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A0A;
        C29Y c29y = C29X.A02;
        if (z) {
            c29xA00 = AbstractC165637oT.A0S(C61682qx.A00(null, C0RG.A0B, 0, AbstractC22358AkJ.A08()), C0RG.A00, C28u.FLEX_END);
        } else {
            if (this.A08) {
                d = 10.0d;
            } else {
                d = this.A09 ? 68 : 20;
            }
            c29xA00 = C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(d));
        }
        Integer num = C0RG.A0C;
        C29X c29xA002 = C61672qw.A00(null, num, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A05);
        C29X c29xA003 = c29xA00.A00(AbstractC22361AkM.A0I(null));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA004 = C61672qw.A00(null, num, 0.0f, 1);
        C22403Al3 c22403Al3A02 = C22403Al3.A02(this, c2h4A0V2, 11);
        Integer num2 = C0RG.A1G;
        C29X c29xA005 = c29xA004.A00(C61692qy.A01(null, num2, c22403Al3A02, 2));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        String str = this.A06;
        long jA03 = AbstractC165617oR.A03();
        long jA0F = AbstractC165627oS.A0F();
        Integer num3 = C0RG.A0A;
        C29X c29xA006 = C61682qx.A00(null, num3, 0, jA03);
        Integer num4 = C0RG.A0D;
        AbstractC165627oS.A1H(A05(c41681s64, c2h4A0V3, C61682qx.A00(c29xA006, num4, 0, jA0F), str), c41681s63, c2h4A0V3, c2h4A0V2, c29xA005);
        C29X c29xA007 = C61672qw.A00(null, num, 0.0f, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        AbstractC165627oS.A1H(A05(c2h4A0V4.A00, c2h4A0V4, C61682qx.A00(C61682qx.A00(null, num3, 0, jA03), num4, 0, jA0F), " \u00b7 "), c41681s63, c2h4A0V4, c2h4A0V2, c29xA007);
        C29X c29xA008 = C61672qw.A00(null, num, 0.0f, 1).A00(C61692qy.A01(null, num2, C22403Al3.A02(this, c2h4A0V2, 12), 2));
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
        AbstractC165627oS.A1H(A05(c2h4A0V5.A00, c2h4A0V5, C61682qx.A00(C61682qx.A00(null, num3, 0, jA03), num4, 0, jA0F), this.A07), c41681s63, c2h4A0V5, c2h4A0V2, c29xA008);
        return AbstractC165607oQ.A0Y(C2H5.A0Y(c41681s62, c2h4A0V2, c29xA003), c41681s6, c2h4A0V, c29xA002);
    }
}
