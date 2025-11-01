package p000X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IOw */
/* loaded from: classes8.dex */
public final class C38529IOw extends C1H4 {
    public CZP A00;
    public boolean A01;
    public boolean A02;

    public static final IQN A05(InterfaceC881248q interfaceC881248q, C29X c29x, EnumC40032Iyw enumC40032Iyw, Integer num, String str, Function0 function0) {
        return new IQN(c29x, enumC40032Iyw, null, num, AbstractC42038JuL.A0B(interfaceC881248q, EnumC40033Iyx.A2O, null), str, AbstractC36435HSq.A1N(function0, 8), 50, true);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43763Kkl.A00(c479229a, this, 46), AbstractC22352AkD.A1a());
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0R = AbstractC22362AkN.A0R(null, AbstractC165617oR.A0S(num, drawableA00));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0V = AbstractC22362AkN.A0V(c29xA0R, AbstractC165607oQ.A0s(C0RG.A1G, 1, jA06), 1, jA06);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(68.0d);
        Integer num2 = C0RG.A0C;
        C29X c29xA0P = AbstractC22362AkN.A0P(C61682qx.A00(c29xA0V, num2, 0, jDoubleToRawLongBits), 12.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(A05(c2h4A0V, null, EnumC40032Iyw.A28, null, AbstractC480029j.A08(c2h4A0V, 2132026839), AbstractC36435HSq.A1N(this, 9)));
        c2h4A0V.A00(A05(c2h4A0V, null, this.A01 ? EnumC40032Iyw.A02 : EnumC40032Iyw.A03, null, AbstractC480029j.A08(c2h4A0V, 2132026830), AbstractC36435HSq.A1N(this, 10)));
        c2h4A0V.A00(A05(c2h4A0V, null, this.A02 ? EnumC40032Iyw.A2H : EnumC40032Iyw.A2G, null, AbstractC480029j.A08(c2h4A0V, 2132026807), AbstractC36435HSq.A1N(this, 11)));
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0y;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026832);
        Integer numA0B = AbstractC42038JuL.A0B(c2h4A0V, EnumC40033Iyx.A1I, null);
        long jA08 = AbstractC22357AkI.A08();
        c2h4A0V.A00(A05(c2h4A0V, C61682qx.A00(C61682qx.A00(null, num2, 0, jA08), num, 0, jA08), enumC40032Iyw, numA0B, strA08, AbstractC36435HSq.A1N(this, 12)));
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA0P);
    }
}
