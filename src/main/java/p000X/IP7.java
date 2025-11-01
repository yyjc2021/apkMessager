package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.orca.R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class IP7 extends C1H4 {
    public List A00;
    public Function2 A01;
    public boolean A02;
    public boolean A03;

    private final IR5 A05(InterfaceC881248q interfaceC881248q, JUH juh, Function0 function0, long j) {
        String strA08 = juh instanceof C39490Ipt ? juh.A03 : AbstractC480029j.A08(interfaceC881248q, juh.A00);
        boolean z = juh.A06;
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22358AkJ.A07();
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A0u, 0, jA07);
        C29X c29xA0Q = !z ? AbstractC22362AkN.A0Q(C61682qx.A00(AbstractC165607oQ.A0d(null, c61682qxA0s), C0RG.A0Y, 0, jA07), 4.0d, 0) : AbstractC22362AkN.A0Q(AbstractC165607oQ.A0d(null, c61682qxA0s), 4.0d, 0);
        String str = juh.A02;
        if (str != null) {
            c29xA0Q = AbstractC165637oT.A0T(c29xA0Q, C0RG.A0D, str);
        }
        C43743KkR c43743KkRA00 = C43743KkR.A00(juh, 9);
        long jA06 = AbstractC42038JuL.A06(interfaceC881248q, EnumC40030Iyu.A0y);
        long jA062 = AbstractC42038JuL.A06(interfaceC881248q, EnumC40030Iyu.A0z);
        String str2 = null;
        if (z) {
            str2 = strA08;
        }
        EnumC40032Iyw enumC40032Iyw = juh.A01;
        EnumC40033Iyx enumC40033Iyx = this.A02 ? EnumC40033Iyx.A2D : EnumC40033Iyx.A26;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0C, 0, j);
        Integer num = C0RG.A00;
        return new IR5(C61682qx.A00(c29xA00, num, 0, j), AbstractC165637oT.A0K(AbstractC22362AkN.A0W(c29xA0Q, AbstractC165607oQ.A0s(C0RG.A1G, 0, jA06), 0, jA062), AbstractC165607oQ.A0s(C0RG.A02, 0, jA06), 0, jA062), enumC40032Iyw, EnumC40033Iyx.A27, enumC40033Iyx, num, str2, strA08, null, c43743KkRA00, C43992Kon.A01(function0, 46), AbstractC42038JuL.A06(interfaceC881248q, EnumC40030Iyu.A1F), juh.A04);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA05;
        C24750yX.A0G(c479229a, 0);
        Function2 function2A02 = AbstractC76923hg.A02(c479229a, C36628Had.A00(this, 28));
        long jA0C = AbstractC36439HSu.A0C(c479229a, C43743KkR.A00(c479229a, 10), new Object[0]);
        C29Y c29y = C29X.A02;
        long jA07 = AbstractC22357AkI.A07();
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA07);
        long jA0F = AbstractC165627oS.A0F();
        C29X c29xA002 = C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A0H, 0, jA0F), C0RG.A1G, 0, AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A10));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A03) {
            long jA0P = AbstractC36437HSs.A0P();
            long jA04 = AbstractC165617oR.A04();
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            for (JUH juh : this.A00) {
                c2h4A0V2.A00(A05(c2h4A0V2, juh, C43753Kkb.A00(function2A02, juh, 17), jA0C));
            }
            c2h4A0V.A00(new BtZ(C2H5.A0U(c41681s62, c2h4A0V2), null, null, null, null, 1, jA04, jA0P, false, false));
        } else {
            for (JUH juh2 : this.A00) {
                if (juh2 instanceof C39495Ipy) {
                    GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
                    AbstractC42038JuL.A0C(gradientDrawableA09, c2h4A0V, this.A02 ? EnumC40033Iyx.A2D : EnumC40033Iyx.A1q);
                    gradientDrawableA09.setCornerRadius(AbstractC165637oT.A05(c2h4A0V, 50.0d));
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(90.0d);
                    Integer num2 = C0RG.A00;
                    C29X c29xA003 = C61682qx.A00(AbstractC165637oT.A0N(C61682qx.A00(null, num2, 0, jDoubleToRawLongBits), AbstractC165607oQ.A0s(num, 0, AbstractC22358AkJ.A07()), num2, gradientDrawableA09, 2), C0RG.A0G, 0, jA0F);
                    C41681s6 c41681s63 = c2h4A0V.A00;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                    Integer numValueOf = Integer.valueOf(R.raw.white_sparkle_anim);
                    Integer numA0B = AbstractC42038JuL.A0B(c2h4A0V3, EnumC40033Iyx.A1t, null);
                    long jA08 = AbstractC22358AkJ.A08();
                    c1gbA05 = AbstractC22354AkF.A0b(new C38589IRf(new C41760Jn5(null, AbstractC120875mq.A00(C61682qx.A00(C61682qx.A00(null, num2, 0, jA08), num, 0, jA08), 1.0f), numValueOf, num2, null, numA0B)), c41681s63, c2h4A0V3, c29xA003);
                } else if (juh2.A05) {
                    C43987Koe c43987KoeA00 = C43987Koe.A00(juh2, function2A02, 11);
                    String str = juh2.A02;
                    if (str == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C41744Jmp c41744JmpA00 = C41744Jmp.A00(str);
                    C57162hE c57162hE = c41744JmpA00.A00;
                    c1gbA05 = A05(c2h4A0V, juh2, C43753Kkb.A00(c43987KoeA00, c41744JmpA00, 16), jA0C);
                    AbstractC138016dJ.A00(c1gbA05, c57162hE);
                } else {
                    c1gbA05 = A05(c2h4A0V, juh2, C43753Kkb.A00(function2A02, juh2, 18), jA0C);
                }
                c2h4A0V.A00(c1gbA05);
            }
        }
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA002);
    }
}
