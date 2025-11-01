package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;

/* loaded from: classes8.dex */
public final class IKK extends C1H4 {
    public MetaAiPsiMessageModel A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = AbstractC165617oR.A05();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A1O, zA1b ? 1 : 0, jA05);
        Integer num = C0RG.A00;
        C29X c29xA0P = AbstractC165637oT.A0P(c29xA00, num, zA1b ? 1 : 0);
        long jA0C = AbstractC165627oS.A0C();
        C29X c29xA0T = AbstractC22360AkL.A0T(c29xA0P, zA1b ? 1 : 0, jA0C);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        MetaAiPsiMessageModel metaAiPsiMessageModel = this.A00;
        String str = metaAiPsiMessageModel.A01;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0E;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(42.0d);
        Integer num2 = C0RG.A09;
        C29X c29xA003 = C61682qx.A00(null, num2, zA1b ? 1 : 0, jDoubleToRawLongBits);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V2.A00(new IQY(null, c29xA003, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str, null, null, null, 1, zA1b ? 1 : 0, zA1b));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(metaAiPsiMessageModel.A02, null);
        long jA0C2 = AbstractC36440HSv.A0C();
        C29X c29xA004 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA0C2);
        Integer num3 = C0RG.A0C;
        c2h4A0V3.A00(new IPE(interfaceC162197iLA02, AbstractC22361AkM.A0M(c29xA004, AbstractC165607oQ.A0s(num3, zA1b ? 1 : 0, jA0C2), num3, 0.0f, 1), null, null));
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(zA1b ? 1 : 0);
        AbstractC42038JuL.A0C(gradientDrawableA09, c2h4A0V3, EnumC40033Iyx.A1y);
        Context contextA09 = AbstractC22353AkE.A09(c2h4A0V3);
        C24750yX.A0G(contextA09, 1);
        gradientDrawableA09.setCornerRadius(18.0f * AbstractC36438HSt.A05(contextA09));
        String str2 = metaAiPsiMessageModel.A00;
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A02;
        AbstractC22359AkK.A1I(new IQY(null, C61672qw.A00(C61682qx.A00(C61692qy.A01(AbstractC22362AkN.A0P(C61692qy.A01(null, num, gradientDrawableA09, 2), 8.0d, zA1b ? 1 : 0), num, C28u.FLEX_START, 1), num2, zA1b ? 1 : 0, jA0C), C0RG.A0N, 85.0f, zA1b ? 1 : 0), enumC65342xb, null, EnumC40033Iyx.A2Q, enumC40028Iys2, c39687ItF, str2, null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b), c41681s63, c2h4A0V3, c2h4A0V2);
        c2h4A0V2.A00(new IQY(null, C61682qx.A00(null, num2, zA1b ? 1 : 0, jDoubleToRawLongBits), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, metaAiPsiMessageModel.A03, null, null, null, 1, zA1b ? 1 : 0, zA1b));
        AbstractC165627oS.A1I(C2H5.A0Q(c41681s63, AbstractC165637oT.A0Q(AbstractC165637oT.A0P(AbstractC22362AkN.A0X(AbstractC165637oT.A0O(null, num3, 1.0d, zA1b ? 1 : 0), AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, jDoubleToRawLongBits), zA1b ? 1 : 0, jA05), num, zA1b ? 1 : 0), num, AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A3B, null), 2)), c41681s62, c2h4A0V2, c2h4A0V, c29xA002);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0T);
    }
}
