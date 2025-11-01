package p000X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IOW extends C1H4 {
    public Function0 A00;
    public Function0 A01;

    public static final IQN A05(InterfaceC881248q interfaceC881248q, EnumC40032Iyw enumC40032Iyw, String str) {
        int iA03 = AbstractC42038JuL.A03(interfaceC881248q, EnumC40033Iyx.A2O, null);
        C29Y c29y = C29X.A02;
        return new IQN(AbstractC165647oU.A0P(null, C0RG.A00, 0, AbstractC165627oS.A0E()), enumC40032Iyw, null, null, Integer.valueOf(iA03), str, null, 12, true);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iA03 = AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A0f, null);
        Object objA00 = C2J4.A00(c479229a, C43743KkR.A00(c479229a, 5), new Object[0]);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC165637oT.A0I(null, 250.0d, 0);
        long jA06 = AbstractC165617oR.A06();
        long jA08 = AbstractC22358AkJ.A08();
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(c29xA0I, num, 0, jA08);
        Integer num2 = C0RG.A07;
        C29X c29xA002 = C61672qw.A00(C61682qx.A00(c29xA00, num2, 0, jA06), C0RG.A0C, 0.0f, 1);
        C29X c29xA0U = AbstractC36439HSu.A0U(null, C0RG.A05, objA00);
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        gradientDrawableA09.setCornerRadius(12.0f);
        gradientDrawableA09.setColor(iA03);
        gradientDrawableA09.setStroke(AbstractC165637oT.A05(c479229a, 1.0d), 0);
        Integer num3 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0L(C61692qy.A01(c29xA0U, num3, gradientDrawableA09, 2), 8.0d, 0), num3, C28u.FLEX_START, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132026663);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A08;
        c2h4A0V.A00(new IQY(null, C61682qx.A00(C61682qx.A00(null, num, 0, jA08), num2, 0, jA06), EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, enumC40028Iys, C39687ItF.A00, strA08, null, null, null, 0, 0, false));
        c2h4A0V.A00(new IPZ(A05(c2h4A0V, EnumC40032Iyw.A1F, AbstractC480029j.A08(c2h4A0V, 2132026666)), null, c29xA002, AbstractC480029j.A08(c2h4A0V, 2132026664), C43743KkR.A00(this, 3)));
        return AbstractC165607oQ.A0Y(new IPZ(A05(c2h4A0V, EnumC40032Iyw.A2O, AbstractC480029j.A08(c2h4A0V, 2132026354)), null, c29xA002, AbstractC480029j.A08(c2h4A0V, 2132026665), C43743KkR.A00(this, 4)), c41681s6, c2h4A0V, c29xA01);
    }
}
