package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Brx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25192Brx extends C1H4 {
    public C45441zC A00;
    public C29X A01;
    public EnumC25911CJj A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public static final CallerContext A0A = CallerContext.A0B("UGCRemixCardComponent");
    public static final int[] A0C = {-466190, -2232834, -2230803};
    public static final int[] A0B = {-16640418, -13303470, -12517322};

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, Integer num) {
        float f;
        int[] iArr = this.A08 ? A0B : A0C;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            f = 250.0f;
            if (iIntValue != 1) {
                f = 350.0f;
            }
        } else {
            f = 150.0f;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0J = AbstractC165637oT.A0J(AbstractC22361AkM.A0J(AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(C0RG.A09, 0, AbstractC165617oR.A04()), 0, AbstractC22359AkK.A06()), f, 0), 32.0d, 0);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        return AbstractC165617oR.A0J(new C25276Btd(this.A00, this.A03, iArr, f), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), c29xA0J);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Uri uriA04;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A09;
        float f = z ? 80.0f : 100.0f;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, f, 0);
        long jA0G = AbstractC165627oS.A0G();
        Integer num3 = C0RG.A0G;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(c29xA00, num3, 0, jA0G), C0RG.A0N, true, 2);
        long jA06 = AbstractC165617oR.A06();
        int iA02 = AbstractC165617oR.A02(c479229a, jA06);
        C29X c29xA012 = C61692qy.A01(c29xA01, C0RG.A05, new C37262Hm3(iA02, iA02, iA02, iA02), 2);
        C53F c53fA0E = AbstractC22363AkO.A0E(InterfaceC84623wX.A01);
        String str = this.A07;
        InterfaceC162197iL interfaceC162197iLA01 = (str == null || (uriA04 = C0C4.A04(str)) == null) ? null : C5LL.A01(uriA04, null);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        MigColorScheme migColorScheme = this.A03;
        C29X c29xA0Q = AbstractC165637oT.A0Q(c29xA012, num, migColorScheme.Ab7(), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53C c53cA0F = null;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (z) {
            C29X c29xA0O = AbstractC165637oT.A0O(null, num3, 32.0d, 0);
            Integer num4 = C0RG.A0A;
            C29X c29xA002 = C61672qw.A00(C61682qx.A00(c29xA0O, num4, 0, jA06), num2, 50.0f, 0);
            Integer num5 = C0RG.A0C;
            C29X c29xA0U = AbstractC22360AkL.A0U(c29xA002, num5, 1);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            AbstractC165627oS.A1H(new C25154BrL(this.A00, 50.0f, 250.0f, this.A03.B7V()), c41681s63, AbstractC165627oS.A0V(c41681s63), c2h4A0V2, c29xA0U);
            C29X c29xA0O2 = AbstractC22361AkM.A0O(C61682qx.A00(null, num4, 0, jA06), num2, 1);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            c2h4A0V3.A00(A05(c2h4A0V3, num2));
            if (this.A02 != EnumC25911CJj.A02) {
                c2h4A0V3.A00(A05(c2h4A0V3, num5));
                c2h4A0V3.A00(A05(c2h4A0V3, num5));
                c2h4A0V3.A00(A05(c2h4A0V3, num));
            }
            AbstractC22354AkF.A1K(c41681s63, c2h4A0V3, c2h4A0V2, c29xA0O2);
        } else {
            if (interfaceC162197iLA01 != null) {
                C53E c53eA0L = AbstractC22360AkL.A0L(c53fA0E, interfaceC162197iLA01, c2h4A0V2);
                c53eA0L.A0s(16.0f);
                c53eA0L.A0u(32.0f);
                c53eA0L.A0V(1.0f);
                c53eA0L.A2T(A0A);
                c53eA0L.A0b(100.0f);
                c53cA0F = AbstractC22352AkD.A0F(c53eA0L);
            }
            c2h4A0V2.A00(c53cA0F);
            String strValueOf = String.valueOf(this.A06);
            C29T c29t = C29T.A08;
            C29V c29v = C29V.A09;
            long jA0B = AbstractC165627oS.A0B();
            C29X c29xA003 = C61682qx.A00(null, num3, 0, jA06);
            Integer num6 = C0RG.A0A;
            C29X c29xA004 = C61682qx.A00(c29xA003, num6, 0, jA0B);
            Integer num7 = C0RG.A0C;
            c2h4A0V2.A00(new C24985Boc(C61672qw.A00(c29xA004, num7, 0.0f, 1), c29v, c29t, migColorScheme, strValueOf));
            String str2 = this.A04;
            c2h4A0V2.A00(str2 != null ? new C24985Boc(AbstractC22361AkM.A0M(C61682qx.A00(null, num3, 0, jA06), AbstractC165607oQ.A0s(num6, 0, jA0B), num7, 0.0f, 1), c29v, C29T.A02, migColorScheme, AbstractC480029j.A09(c2h4A0V2, str2, 2132018403)) : null);
            String str3 = this.A05;
            if (str3 == null) {
                str3 = "";
            }
            c2h4A0V2.A00(new C24985Boc(C61672qw.A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, num3, 0, jA06), AbstractC165607oQ.A0s(num6, 0, jA0B), 0, jA06), num7, 0.0f, 1), C29V.A0B, C29T.A02, migColorScheme, str3));
        }
        return AbstractC165617oR.A0J(C2H5.A0B(c41681s62, c2h4A0V2, c29xA0Q), c41681s6, c2h4A0V, c29x);
    }
}
