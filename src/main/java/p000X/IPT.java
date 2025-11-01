package p000X;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPT extends C1H4 {
    public final C39456IpK A00;
    public final Function0 A01;
    public final Function2 A02;
    public final C27806D5g A03;
    public final C41769JnE A04;

    @NeverInline
    public IPT(C27806D5g c27806D5g, C39456IpK c39456IpK, C41769JnE c41769JnE, Function0 function0, Function2 function2) {
        AbstractC22360AkL.A1O(function2, c27806D5g);
        C24750yX.A0G(function0, 6);
        this.A04 = c41769JnE;
        this.A00 = c39456IpK;
        this.A02 = function2;
        this.A03 = c27806D5g;
        this.A01 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0r;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, AbstractC22356AkH.A0D().widthPixels | 9221401712017801216L);
        Integer num2 = C0RG.A08;
        C29X c29xA01 = C61692qy.A01(c29xA00, num2, "ai_studio_hero_thread_preview", 2);
        C43983Koa c43983KoaA00 = C43983Koa.A00(this, 10);
        Integer num3 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(c29xA01, num3, c43983KoaA00, 2);
        C43983Koa c43983KoaA002 = C43983Koa.A00(this, 11);
        Integer num4 = C0RG.A0C;
        C29X c29xA0Y = AbstractC165627oS.A0Y(c29xA012, num4, c43983KoaA002);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41769JnE c41769JnE = this.A04;
        C29X c29xA002 = C61682qx.A00(null, num, zA1b ? 1 : 0, 9221401712017801216L | AbstractC22356AkH.A0D().widthPixels);
        Integer num5 = C0RG.A01;
        c2h4A0V.A00(new C38593IRk(AbstractC165627oS.A0Y(AbstractC165607oQ.A0d(C61672qw.A00(c29xA002, num5, 100.0f, zA1b ? 1 : 0), new C3RB(num5, 0.8f)), num4, C43983Koa.A00(this, 12)), c41769JnE, C29655DwA.A00, C29656DwB.A00, C29657DwC.A00, C29658DwD.A00, E3W.A00));
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num6 = C0RG.A0Y;
        C29X c29xA0I = AbstractC165637oT.A0I(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0t(num6, c2gd, 1), num, 100.0f, zA1b ? 1 : 0), 0.0d, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA013 = C61692qy.A01(AbstractC165647oU.A0Q(null, num, num5, 100.0f, zA1b ? 1 : 0), num6, c2gd, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        int iA03 = AbstractC42038JuL.A03(c2h4A0V3, EnumC40033Iyx.A3J, null);
        Color.alpha(iA03);
        Color.red(iA03);
        Color.green(iA03);
        Color.blue(iA03);
        int[] iArr = {Color.parseColor("#000A1317"), Color.parseColor("#8F121E24"), Color.parseColor("#FF1C2B33")};
        PointF pointF = new PointF(0.0f, 0.0f);
        PointF pointFA0X = AbstractC36435HSq.A0X(0.0f, 1.0f);
        C38591IRi c38591IRi = new C38591IRi();
        c38591IRi.A03 = iArr;
        c38591IRi.A02 = new float[]{0.0f, 0.6f, 1.0f};
        c38591IRi.A01 = pointF;
        c38591IRi.A00 = pointFA0X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c38591IRi, c41681s63, c2h4A0V3, c2h4A0V2, c29xA013);
        C29X c29xA0I2 = AbstractC22362AkN.A0I(null, 40.0d, zA1b ? 1 : 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(110.0d);
        Integer num7 = C0RG.A0D;
        C29X c29xA003 = C61682qx.A00(c29xA0I2, num7, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C39456IpK c39456IpK = this.A00;
        String str = c39456IpK.A04;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0S;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2S;
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        C29X c29xA0O = AbstractC165637oT.A0O(null, num7, 2.0d, zA1b ? 1 : 0);
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V4.A00(new IQY(truncateAt, c29xA0O, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str, null, null, null, 2, zA1b ? 1 : 0, zA1b));
        c2h4A0V4.A00(new IQY(truncateAt, C61692qy.A01(C61692qy.A01(null, num2, c39456IpK.A0D ? "parody_ai_characters_by_creator_name_hybrid" : "ai_characters_by_creator_name_hybrid", 2), num3, C36646Hav.A00(this, c2h4A0V4, 20), 2), enumC65342xb, null, EnumC40033Iyx.A2x, EnumC40028Iys.A02, c39687ItF, AbstractC480029j.A09(c2h4A0V4, AbstractC93744aC.A0r(c39456IpK.A02), c39456IpK.A0D ? 2132030073 : 2132018237), null, null, null, 1, zA1b ? 1 : 0, zA1b));
        String str2 = c39456IpK.A09;
        if (str2 != null && (strA0r = AbstractC93744aC.A0r(str2)) != null) {
            c2h4A0V4.A00(new IQY(null, AbstractC22362AkN.A0K(null, 12.0d, zA1b ? 1 : 0), enumC65342xb, null, EnumC40033Iyx.A07, EnumC40028Iys.A04, c39687ItF, strA0r, null, null, null, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b));
        }
        AbstractC165627oS.A1I(C2H5.A0F(c41681s63, c2h4A0V4, c29xA003), c41681s62, c2h4A0V2, c2h4A0V, c29xA0I);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}
