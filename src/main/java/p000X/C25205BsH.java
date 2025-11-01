package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BsH */
/* loaded from: classes6.dex */
public final class C25205BsH extends C1H4 {
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public int A00;
    public Drawable A01;
    public Drawable A02;
    public Drawable A03;
    public View.OnClickListener A04;
    public View.OnClickListener A05;
    public FbUserSession A06;
    public MigColorScheme A07;
    public CharSequence A08;
    public CharSequence A09;
    public CharSequence A0A;
    public CharSequence A0B;
    public CharSequence A0C;
    public CharSequence A0D;
    public CharSequence A0E;
    public CharSequence A0F;
    public String A0G;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        A0K = enumC45451zD.A00() * 2;
        A0H = AbstractC22353AkE.A01();
        A0J = enumC45451zD.A00();
        A0I = enumC45451zD.A00() * 2;
    }

    private final AnonymousClass271 A05(Drawable drawable, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2) {
        C29Y c29y = C29X.A02;
        long jA05 = AbstractC22352AkD.A05(A0I);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, jA05);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2Q();
        c49312FhA05.A2S(drawable);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(null, C0RG.A0H, 0, AbstractC22352AkD.A05(A0J)), C0RG.A09, 0, jA05);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s62, charSequence, false);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2X();
        c2heA0i.A2U();
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V2, c2heA0i, 0);
        c2heA0e.A2v(true);
        c2heA0e.A2q(charSequence2);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2b();
        c2heA0e.A2V();
        AbstractC22361AkM.A1E(c41681s6, c2h4A0V2, c2h4A0V, c29xA002, c2heA0e);
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        MigColorScheme migColorScheme = this.A07;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(migColorScheme));
        Integer num = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = this.A0G;
        int i = this.A00;
        CharSequence charSequence = this.A0E;
        CharSequence charSequence2 = this.A09;
        CharSequence charSequence3 = this.A0B;
        CharSequence charSequence4 = this.A0D;
        CharSequence charSequence5 = this.A08;
        CharSequence charSequence6 = this.A0A;
        Drawable drawable = this.A01;
        Drawable drawable2 = this.A03;
        Drawable drawable3 = this.A02;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s63);
        c24070BZrA05.A2O(i);
        c24070BZrA05.A00.A06 = "business_rtc_nux";
        C24070BZr.A07(c24070BZrA05, 3);
        c24070BZrA05.A0p(275.0f);
        c24070BZrA05.A0a(180.0f);
        c24070BZrA05.A0s(A0K);
        c2h4A0V2.A00(C24070BZr.A06(c24070BZrA05));
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s63, str, zA1b);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2o(C29T.A06);
        c2heA0i.A2U();
        int i2 = A0H;
        c2heA0i.A0s(i2);
        c2heA0i.A0u(58.0f);
        c2heA0i.A2Q();
        AbstractC93744aC.A1H(c2h4A0V2, c2heA0i);
        Integer num2 = C0RG.A0C;
        C29X c29xA0K = AbstractC22362AkN.A0K(C61672qw.A00(null, num2, 0.0f, 1), i2, zA1b ? 1 : 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(26.0d);
        Integer num3 = C0RG.A06;
        C29X c29xA002 = C61682qx.A00(c29xA0K, num3, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V3.A00(A05(drawable, c2h4A0V3, migColorScheme, charSequence, charSequence4));
        c2h4A0V3.A00(A05(drawable2, c2h4A0V3, migColorScheme, charSequence2, charSequence5));
        AbstractC165627oS.A1I(A05(drawable3, c2h4A0V3, migColorScheme, charSequence3, charSequence6), c41681s63, c2h4A0V3, c2h4A0V2, c29xA002);
        C26T c26tA01 = C2H5.A01(c41681s62, c2h4A0V2);
        C29X c29xA003 = C61672qw.A00(null, num, 1.0f, 1);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c2h4A0V4.A00);
        c22826AsKA05.A1o(c28u);
        C22826AsK.A07(c26tA01, c2h4A0V4, c22826AsKA05);
        c2h4A0V.A00(C2H5.A0G(c41681s62, c2h4A0V4, c29xA003));
        CharSequence charSequence7 = this.A0F;
        C29X c29xA004 = C61682qx.A00(C61672qw.A00(null, num2, 0.0f, 1), num3, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V5.A00);
        c22824AsIA05.A0Z(0.0f);
        c22824AsIA05.A2T(charSequence7);
        c22824AsIA05.A2R(migColorScheme);
        c22824AsIA05.A0v(26.0f);
        AbstractC165617oR.A1L(c22824AsIA05, new C29971E3m(5, c2h4A0V5, this));
        AbstractC165627oS.A1I(c22824AsIA05.A2N(), c41681s62, c2h4A0V5, c2h4A0V, c29xA004);
        CharSequence charSequence8 = this.A0C;
        C26T c26tA0Y = null;
        if (charSequence8 != null) {
            C29X c29xA005 = C61682qx.A00(C61672qw.A00(null, num2, 0.0f, 1), num3, zA1b ? 1 : 0, jDoubleToRawLongBits);
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
            c26tA0Y = AbstractC165607oQ.A0Y(new C25040BpV(C29971E3m.A00(c2h4A0V6, this, 4), C61682qx.A00(null, C0RG.A0D, zA1b ? 1 : 0, jDoubleToRawLongBits), EnumC94054aj.A02, migColorScheme, charSequence8, null, true), c41681s62, c2h4A0V6, c29xA005);
        }
        return AbstractC165607oQ.A0Y(c26tA0Y, c41681s6, c2h4A0V, c29xA00);
    }
}
