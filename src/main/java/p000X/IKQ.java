package p000X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKQ extends C1H4 {
    public C23154Ay6 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IQY iqy;
        InterfaceC44222Kt4 interfaceC44222Kt4A02 = AbstractC41986JtH.A02(c479229a);
        InterfaceC44803L6i interfaceC44803L6iA00 = C41837JqI.A00(interfaceC44222Kt4A02);
        boolean zBWM = interfaceC44222Kt4A02.BWM();
        C2JG c2jgA00 = C2JB.A00(c479229a, C43721Kk3.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43720Kk2.A00);
        J9K j9k = (J9K) AbstractC51082Nu.A00(c479229a, this.A00.A0W);
        Handler handlerA09 = AnonymousClass001.A09();
        Boolean bool = (Boolean) c2jgA002.A00();
        C2JI.A00(c479229a, new C22431AlV(31, handlerA09, c2jgA00, bool.booleanValue()), new Object[]{bool, Float.valueOf(AbstractC22358AkJ.A02(c2jgA00))});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2GD c2gd = C2GD.RELATIVE;
        Integer num2 = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num2, c2gd, 1);
        C28u c28u = C28u.CENTER;
        Integer num3 = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(c29xA01, num3, c28u, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if ("Voice Wave Form Animation".length() > 0) {
            iqy = new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0i, C39687ItF.A00, AbstractC10760Rg.A0O("Voice Wave Form Animation", '[', ']'), null, null, null, 0, 0, false);
        } else {
            iqy = null;
        }
        AbstractC165627oS.A1H(iqy, c41681s62, c2h4A0V2, c2h4A0V, c29xA012);
        C29X c29xA00 = C61672qw.A00(null, num, 1.0f, 1);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C43745KkT c43745KkTA00 = C43745KkT.A00(c2jgA002, 32);
        Integer numA0n = AbstractC36436HSr.A0n();
        c2h4A0V3.A00(new C38563IQe(null, null, null, null, null, null, null, "Randome slow volume updates", num, num3, num3, numA0n, numA0n, c43745KkTA00, true));
        String strA0U = AbstractC10760Rg.A0U("RANDOM Audio Level: ", AbstractC22358AkJ.A02(c2jgA00));
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0i;
        C29X c29xA013 = C61692qy.A01(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num, 1.0f, 1), num2, c2gd, 1), num3, c28u, 1);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V3.A00(new IQY(null, c29xA013, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA0U, null, null, null, 0, 0, false));
        C24750yX.A0K(j9k, "null cannot be cast to non-null type com.meta.metaai.components.voice.uieffect.MetaAIVoiceAudioLevelEffect.AudioLevel");
        c2h4A0V3.A00(new IQY(null, C61692qy.A01(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num, 1.0f, 1), num2, c2gd, 1), num3, c28u, 1), enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, AbstractC10760Rg.A0U("User INPUTE audio Level: ", j9k.A01), null, null, null, 0, 0, false));
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_AROUND;
        C29X c29xA0a = AbstractC22362AkN.A0a(C61672qw.A00(C61672qw.A00(null, num, 1.0f, 1), num2, 2.0f, 1), AbstractC165607oQ.A0t(num2, C2GD.ABSOLUTE, 1), num3, 0);
        Integer num4 = C0RG.A0C;
        C29X c29xA0I = AbstractC165637oT.A0I(C61672qw.A00(c29xA0a, num4, 0.0f, 1), 14.0d, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(50.0d);
        C29X c29xA002 = C61682qx.A00(c29xA0I, num4, 0, jDoubleToRawLongBits);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2G;
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2O;
        int iAGo = interfaceC44803L6iA00.AGo(enumC40033Iyx2, zBWM);
        C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num4, 0.0f, 1);
        long jA07 = AbstractC22357AkI.A07();
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(c29xA0Q, num3, 0, jA07), num4, 0, jA07);
        long jA0F = AbstractC165627oS.A0F();
        Integer num5 = C0RG.A08;
        C29X c29xA004 = C61682qx.A00(c29xA003, num5, 0, jA0F);
        long jA05 = AbstractC165617oR.A05();
        Integer num6 = C0RG.A0I;
        C29X c29xA005 = C61682qx.A00(c29xA004, num6, 0, jA05);
        Integer num7 = C0RG.A0N;
        C29X c29xA014 = C61692qy.A01(c29xA005, num7, "contentDescription", 0);
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
        gradientDrawableA09.setCornerRadius(AbstractC22358AkJ.A01(c2h4A0V4, jDoubleToRawLongBits));
        gradientDrawableA09.setColor(Color.argb(46, 255, 255, 255));
        c2h4A0V4.A00(new IQN(C61692qy.A01(c29xA014, num3, gradientDrawableA09, 2), enumC40032Iyw, null, null, Integer.valueOf(iAGo), "test this", null, 12, true));
        float fA02 = AbstractC22358AkJ.A02(c2jgA00);
        long jA0H = AbstractC165627oS.A0H();
        float fA01 = AbstractC22358AkJ.A01(c2h4A0V4, jA0H);
        float fA012 = AbstractC22358AkJ.A01(c2h4A0V4, jA0H);
        int iAGo2 = interfaceC44803L6iA00.AGo(enumC40033Iyx2, zBWM);
        C29X c29xA006 = C61682qx.A00(null, num4, 0, jDoubleToRawLongBits);
        GradientDrawable gradientDrawableA092 = AbstractC22355AkG.A09(0);
        gradientDrawableA092.setCornerRadius(AbstractC22358AkJ.A01(c2h4A0V4, jDoubleToRawLongBits));
        gradientDrawableA092.setColor(Color.argb(46, 255, 255, 255));
        C29X c29xA0O = AbstractC22361AkM.A0O(C61692qy.A01(c29xA006, num3, gradientDrawableA092, 2), num, 1);
        C43361Ke9 c43361Ke9 = new C43361Ke9(fA02, 4);
        C38587IRd c38587IRd = new C38587IRd();
        c38587IRd.A00 = fA02;
        c38587IRd.A03 = fA01;
        c38587IRd.A01 = fA012;
        c38587IRd.A04 = iAGo2;
        c38587IRd.A05 = 18;
        c38587IRd.A02 = 0.6f;
        c38587IRd.A06 = c29xA0O;
        c38587IRd.A07 = c43361Ke9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V4.A00(c38587IRd);
        EnumC40032Iyw enumC40032Iyw2 = EnumC40032Iyw.A0q;
        int iAGo3 = interfaceC44803L6iA00.AGo(enumC40033Iyx2, zBWM);
        C29X c29xA0N = AbstractC165637oT.A0N(C61682qx.A00(C61682qx.A00(C61682qx.A00(AbstractC165647oU.A0Q(null, num, num4, 0.0f, 1), num3, 0, jA07), num4, 0, jA07), num5, 0, jA0F), AbstractC165607oQ.A0s(num6, 0, jA05), num7, "contentDescription", 0);
        GradientDrawable gradientDrawableA093 = AbstractC22355AkG.A09(1);
        gradientDrawableA093.setCornerRadius(AbstractC22358AkJ.A01(c2h4A0V4, jDoubleToRawLongBits));
        gradientDrawableA093.setColor(Color.argb(255, 255, 73, 66));
        c2h4A0V4.A00(new IQN(C61692qy.A01(c29xA0N, num3, gradientDrawableA093, 2), enumC40032Iyw2, null, null, Integer.valueOf(iAGo3), "test this", null, 12, true));
        AbstractC165627oS.A1I(C2H5.A0n(c41681s63, c2h4A0V4, c29xA002, enumC49622Gn), c41681s62, c2h4A0V3, c2h4A0V, c29xA00);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
