package p000X;

import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IPd */
/* loaded from: classes8.dex */
public final class C38536IPd extends C1H4 {
    public int A00;
    public DeterministicThreadAIViewModel A01;
    public C39587Ird A02;
    public Function1 A03;
    public boolean A04;
    public static final long A07 = AbstractC165617oR.A06();
    public static final long A05 = AbstractC165617oR.A03();
    public static final long A08 = AbstractC165627oS.A0F();
    public static final long A06 = AbstractC165627oS.A0B();

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43653Kix.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43654Kiy.A00);
        C2JI.A00(c479229a, C43764Kkm.A00(c1075453gA00, c2jgA00, this, 30), new Object[]{c2jgA00.A00(), Boolean.valueOf(this.A04)});
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, A07);
        C43986Kod c43986KodA00 = C43986Kod.A00(this, 44);
        Integer num = C0RG.A0Y;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA00, num, c43986KodA00);
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C28u c28u2 = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA07 = AbstractC22357AkI.A07();
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(null, num2, 0, jA07);
        Integer num3 = C0RG.A0C;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jA07);
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A16;
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        AbstractC42038JuL.A0C(gradientDrawableA09, c2h4A0V, enumC40033Iyx);
        gradientDrawableA09.setCornerRadius(AbstractC22358AkJ.A01(c2h4A0V, A06));
        C29X c29xA01 = C61692qy.A01(c29xA003, num2, gradientDrawableA09, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C39587Ird c39587Ird = this.A02;
        EnumC40032Iyw enumC40032Iyw = c39587Ird.A00;
        Integer numA0B = AbstractC42038JuL.A0B(c2h4A0V2, c39587Ird.A01, null);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(30.0d);
        AbstractC36440HSv.A16(c2h4A0V2, AbstractC165637oT.A0N(C61682qx.A00(null, num3, 0, jDoubleToRawLongBits), AbstractC165607oQ.A0s(num2, 0, jDoubleToRawLongBits), num2, c28u, 1), enumC40032Iyw, numA0B);
        c2h4A0V.A00(C2H5.A07(c41681s62, c2h4A0V2, c29xA01));
        String str = c39587Ird.A03;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        c2h4A0V.A00(new IQY(null, AbstractC165627oS.A0Y(AbstractC22362AkN.A0b(AbstractC22362AkN.A0X(null, AbstractC22354AkF.A0o(0, AbstractC165617oR.A06()), 0, A08), EnumC49692Gu.A06, C0RG.A0j, 0), num, C43987Koe.A00(c2jgA00, this, 34)), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39688ItG.A00(A05), str, null, null, null, this.A00, 0, false));
        return AbstractC36435HSq.A16(C2H5.A0k(c41681s6, c2h4A0V, c29xA0Y, c28u, c28u2, enumC49622Gn), c29y, new KKZ(C0RG.A01, num2, num3), C43744KkS.A00(this, 37), null);
    }
}
