package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BrK */
/* loaded from: classes6.dex */
public final class C25153BrK extends C1H4 {
    public static final C29X A03;
    public static final C29X A04;
    public FbUserSession A00;
    public HO4 A01;
    public boolean A02;

    static {
        C29Y c29y = C29X.A02;
        A03 = C61682qx.A00(null, C0RG.A06, 0, AbstractC165617oR.A05());
        long jA0G = AbstractC165627oS.A0G();
        A04 = AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, jA0G), 0, AbstractC165617oR.A06());
    }

    public static final C2IK A05(InterfaceC881248q interfaceC881248q, C29X c29x, int i, int i2) {
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        CharSequence charSequenceA0K = c41681s6AgU.A0K(i);
        long jA06 = AbstractC165617oR.A06();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61692qy.A01(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), C0RG.A00, C28u.CENTER, 1).A00(c29x);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6AgU, charSequenceA0K, 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(i2);
        AbstractC165627oS.A1M(c2imA0h, interfaceC881248q.BAl(), 0, jA06);
        AbstractC165647oU.A0s(typeface, c2imA0h, interfaceC881248q, jA04);
        AbstractC165637oT.A1G(c2imA0h, null, false);
        c2imA0h.A2l(1);
        c2imA0h.A33(null);
        c2imA0h.A32(null);
        AbstractC165647oU.A17(c2imA0h, AbstractC22356AkH.A02(interfaceC881248q, jA04), true, false);
        return AbstractC165627oS.A0Z(c29xA00, c2imA0h);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22359AkK.A0n(C0RG.A01));
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(250.0d);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA0d, num, 0, jDoubleToRawLongBits), C0RG.A0C, 0, !this.A02 ? Double.doubleToRawLongBits(154.0d) : Double.doubleToRawLongBits(198.0d));
        Drawable drawableMutate = new GradientDrawable().mutate();
        C24750yX.A0K(drawableMutate, AbstractC36434HSp.A00(1));
        GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
        gradientDrawable.setColors(new int[]{migColorSchemeA0d.Az7(), migColorSchemeA0d.Az7()});
        gradientDrawable.setCornerRadius(20.0f);
        C29X c29xA002 = c29xA00.A00(C61692qy.A01(null, num, gradientDrawable, 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C29X c29x = A03;
        C22439Ald c22439Ald = new C22439Ald(this, 19);
        Integer num2 = C0RG.A1G;
        C29X c29xA003 = c29x.A00(C61692qy.A01(null, num2, c22439Ald, 2));
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        int iB7S = migColorSchemeA0d.B7S();
        C29X c29x2 = A04;
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(A05(c2h4A0V3, c29x2, 2132030422, iB7S), c2h4A0V3);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5X;
        int iB7S2 = migColorSchemeA0d.B7S();
        C2GG c2ggA05 = C2GF.A05(c41681s6A0M);
        AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zkA0O);
        c2ggA05.A0Y(0.0f);
        c2ggA05.A2P(iB7S2);
        c2ggA05.A0G();
        AbstractC165627oS.A1H(AbstractC165617oR.A0C(c2ggA05), c41681s62, c2h4A0V3, c2h4A0V2, c29xA003);
        C29X c29xA004 = c29x.A00(C61692qy.A01(null, num2, new C22439Ald(this, 20), 2));
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s6A0M2 = AbstractC22352AkD.A0M(A05(c2h4A0V4, c29x2, 2132030425, migColorSchemeA0d.B7S()), c2h4A0V4);
        EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A50;
        int iB7S3 = migColorSchemeA0d.B7S();
        C2GG c2ggA052 = C2GF.A05(c41681s6A0M2);
        AbstractC165617oR.A16(c2ggA052, enumC34131dQ2, c45761zkA0O);
        c2ggA052.A0Y(0.0f);
        c2ggA052.A2P(iB7S3);
        c2ggA052.A0G();
        AbstractC165627oS.A1H(AbstractC165617oR.A0C(c2ggA052), c41681s62, c2h4A0V4, c2h4A0V2, c29xA004);
        if (this.A02) {
            C29X c29xA005 = c29x.A00(C61692qy.A01(null, num2, new C22439Ald(this, 21), 2));
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s6A0M3 = AbstractC22352AkD.A0M(A05(c2h4A0V5, c29x2, 2132030424, migColorSchemeA0d.B7S()), c2h4A0V5);
            int iB7S4 = migColorSchemeA0d.B7S();
            C2GG c2ggA053 = C2GF.A05(c41681s6A0M3);
            AbstractC165617oR.A16(c2ggA053, enumC34131dQ, c45761zkA0O);
            c2ggA053.A0Y(0.0f);
            c2ggA053.A2P(iB7S4);
            c2ggA053.A0G();
            AbstractC165627oS.A1H(AbstractC165617oR.A0C(c2ggA053), c41681s62, c2h4A0V5, c2h4A0V2, c29xA005);
        }
        C29X c29xA006 = c29x.A00(C61692qy.A01(null, num2, new C22439Ald(this, 22), 2));
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s6A0M4 = AbstractC22352AkD.A0M(A05(c2h4A0V6, c29x2, 2132030423, migColorSchemeA0d.B7S()), c2h4A0V6);
        EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A2H;
        int iB7S5 = migColorSchemeA0d.B7S();
        C2GG c2ggA054 = C2GF.A05(c41681s6A0M4);
        AbstractC165617oR.A16(c2ggA054, enumC34131dQ3, c45761zkA0O);
        c2ggA054.A0Y(0.0f);
        c2ggA054.A2P(iB7S5);
        c2ggA054.A0G();
        AbstractC165627oS.A1H(AbstractC165617oR.A0C(c2ggA054), c41681s62, c2h4A0V6, c2h4A0V2, c29xA006);
        return AbstractC165607oQ.A0Y(C2H5.A03(c41681s6, c2h4A0V2), c41681s6, c2h4A0V, c29xA002);
    }
}
