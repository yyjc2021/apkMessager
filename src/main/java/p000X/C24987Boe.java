package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Boe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24987Boe extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public Function0 A04;

    private final AnonymousClass271 A05(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, String str, String str2) {
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, jA06);
        C28u c28u = C28u.FLEX_START;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, c28u, 1);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        Drawable drawableA0A = AbstractC93754aD.A0O().A0A(enumC34131dQ, this.A01.B2r());
        C29X c29xA002 = C61672qw.A00(C61692qy.A01(null, num, C28u.CENTER, 1), C0RG.A01, 1.0f, 1);
        long jA0D = AbstractC165627oS.A0D();
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA002, C0RG.A0j, 0, jA0D), C0RG.A15, 0, jA0D);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C24750yX.A0F(drawableA0A);
        AbstractC165607oQ.A1Q(c2h4A0V2, AbstractC165637oT.A0X(drawableA0A, c2h4A0V2.A00));
        c2h4A0V.A00(C2H5.A0G(c41681s6, c2h4A0V2, c29xA003));
        long jA08 = AbstractC22358AkJ.A08();
        C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(null, C0RG.A0H, 0, jA08), AbstractC22354AkF.A0o(0, jA06), 0, AbstractC165627oS.A0E());
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A01;
        C29T c29t = C29T.A0D;
        C29V c29v = C29V.A09;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, str, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A03, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false), c41681s6, c2h4A0V3, c2h4A0V, c29xA0M);
        return C2H5.A0d(c41681s6AgU, c2h4A0V, c29xA01);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, C22557Anc.A01(this, 43));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, C22557Anc.A01(this, 42));
        Function1 function1A013 = AbstractC76923hg.A01(c479229a, C22557Anc.A01(this, 41));
        C29Y c29y = C29X.A02;
        int iBHB = this.A01.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C28u c28u = C28u.SPACE_EVENLY;
        long jA0G = AbstractC165627oS.A0G();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(29.0d);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A09, 0, jA0G);
        Integer num2 = C0RG.A0A;
        C29X c29xA003 = C61682qx.A00(c29xA002, num2, 0, jDoubleToRawLongBits);
        Integer num3 = C0RG.A0D;
        C29X c29xA004 = C61682qx.A00(c29xA003, num3, 0, jA0G);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MigColorScheme migColorScheme = this.A01;
        Integer num4 = C0RG.A1G;
        c2h4A0V2.A00(new C9NO(null, C61692qy.A01(null, num4, function1A013, 2), C9YR.A03, migColorScheme, null, true));
        c2h4A0V.A00(C2H5.A0I(c41681s62, c2h4A0V2, c29xA004, c28u));
        long jA04 = AbstractC165617oR.A04();
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        int iA03 = AbstractC22359AkK.A0T().A03(COA.A0S, this.A01);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(177.0d);
        Integer num5 = C0RG.A0C;
        c2h4A0V3.A00(new C24935Bno(AbstractC165637oT.A0O(C61682qx.A00(null, num5, 0, jDoubleToRawLongBits2), num, 240.0d, 0), 0.0f, iA03, 0));
        String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132032399);
        MigColorScheme migColorScheme2 = this.A01;
        C29T c29t = C29T.A06;
        C29V c29v = C29V.A09;
        long jA0D = AbstractC165627oS.A0D();
        long jA0A = AbstractC22357AkI.A0A();
        Integer num6 = C0RG.A0G;
        C29X c29xA005 = C61682qx.A00(C61682qx.A00(null, num6, 0, jA0A), num2, 0, jA0D);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA005, null, enumC49722Gy, c29v, null, c29t, migColorScheme2, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, true, false));
        C29X c29xA006 = C61672qw.A00(null, num5, 0.0f, 1);
        long jA0E = AbstractC165627oS.A0E();
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA007 = C61682qx.A00(C61682qx.A00(c29xA006, num6, 0, jA06), num2, 0, jA0E);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        c2h4A0V4.A00(A05(EnumC34131dQ.A70, c2h4A0V4, AbstractC480029j.A08(c2h4A0V4, 2132032233), AbstractC480029j.A08(c2h4A0V4, 2132032232)));
        c2h4A0V4.A00(A05(EnumC34131dQ.A5d, c2h4A0V4, AbstractC480029j.A08(c2h4A0V4, 2132032235), AbstractC480029j.A08(c2h4A0V4, 2132032234)));
        AbstractC22359AkK.A1K(A05(EnumC34131dQ.A28, c2h4A0V4, AbstractC480029j.A08(c2h4A0V4, 2132032238), AbstractC480029j.A08(c2h4A0V4, 2132032237)), c41681s63, c2h4A0V4, c2h4A0V3, c29xA007);
        c2h4A0V.A00(new C22828AsM(C2H5.A01(c41681s62, c2h4A0V3), null, null, null, null, null, jA04, jA04, false, false, false, true, true, true));
        C29X c29xA0Q = AbstractC165637oT.A0Q(AbstractC22362AkN.A0W(AbstractC22362AkN.A0V(null, AbstractC22357AkI.A0c(), 1, jA04), AbstractC165607oQ.A0s(num6, 0, jA06), 0, jA0G), num, this.A01.BHB(), 2);
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
        String strA0t = AbstractC22356AkH.A0t(c2h4A0V5, AbstractC480029j.A08(c2h4A0V5, 2132032222), AbstractC480029j.A08(c2h4A0V5, 2132032221), 2132032230);
        Context context = c2h4A0V5.A00.A0C;
        C0DK c0dkA0D = AbstractC22361AkM.A0D(context, strA0t);
        String strA0t2 = C18N.A0t(context, 2132032222);
        String strA00 = C18M.A00(1392);
        AbstractC30254EFd abstractC30254EFdA01 = ((EFW) AbstractC272018e.A05(101105)).A01(context, new ViewOnClickListenerC27916DEp(context, this, strA00, 1), this.A01, num);
        String strA0t3 = C18N.A0t(context, 2132032221);
        String strA002 = C18M.A00(201);
        AbstractC30254EFd abstractC30254EFdA012 = ((EFW) AbstractC272018e.A05(101105)).A01(context, new ViewOnClickListenerC27916DEp(context, this, strA002, 1), this.A01, num);
        c0dkA0D.A06(abstractC30254EFdA01, strA0t2, strA0t2, 33);
        c0dkA0D.A06(abstractC30254EFdA012, strA0t3, strA0t3, 33);
        SpannableString spannableStringA00 = c0dkA0D.A00();
        MigColorScheme migColorScheme3 = this.A01;
        C29T c29t2 = C29T.A04;
        C29V c29v2 = C29V.A0B;
        c2h4A0V5.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, null, C29W.A02, enumC49722Gy, c29v2, null, c29t2, migColorScheme3, null, spannableStringA00, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        String strA082 = AbstractC480029j.A08(c2h4A0V5, 2132019577);
        MigColorScheme migColorScheme4 = this.A01;
        C29X c29xA0M = AbstractC22361AkM.A0M(C61692qy.A01(null, num4, function1A01, 2), AbstractC165607oQ.A0s(C0RG.A0H, 0, jA06), num5, 0.0f, 1);
        String strA083 = AbstractC480029j.A08(c2h4A0V5, 2132032236);
        EnumC112645Ps enumC112645Ps = EnumC112645Ps.A03;
        EnumC94054aj enumC94054aj = EnumC94054aj.A02;
        c2h4A0V5.A00(new C25080Bq9(null, c29xA0M, enumC112645Ps, enumC94054aj, migColorScheme4, strA082, strA083, true));
        String strA084 = AbstractC480029j.A08(c2h4A0V5, 2132032231);
        AbstractC22359AkK.A1K(new C25040BpV(AbstractC165607oQ.A0b(C22557Anc.A01(function1A012, 40)), C61682qx.A00(null, num3, 0, jA06), enumC94054aj, this.A01, strA084, AbstractC480029j.A08(c2h4A0V5, 2132032239), true), c41681s62, c2h4A0V5, c2h4A0V, c29xA0Q);
        return C2H5.A06(c41681s6, c2h4A0V, c29xA00);
    }
}
