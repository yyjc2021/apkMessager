package p000X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.INj */
/* loaded from: classes8.dex */
public final class C38490INj extends C1H4 {
    public int A00;
    public C29X A01;
    public C27806D5g A02;
    public C37448Hqp A03;
    public Function1 A04;
    public Function1 A05;
    public Function1 A06;
    public Function2 A07;
    public InterfaceC60216UDy A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        JZP jzp;
        C24750yX.A0G(c479229a, 0);
        C39450IpE c39450IpE = (C39450IpE) C43757Kkf.A00(c479229a, this, new Object[]{this.A08}, 0);
        List list = (List) C43757Kkf.A00(c479229a, c39450IpE, new Object[]{c39450IpE}, 3);
        Boolean bool = (Boolean) C43757Kkf.A00(c479229a, c39450IpE, new Object[]{c39450IpE != null ? c39450IpE.A00 : null}, 1);
        boolean zBooleanValue = bool.booleanValue();
        Object objA00 = C43757Kkf.A00(c479229a, c39450IpE, new Object[]{c39450IpE != null ? c39450IpE.A00 : null}, 2);
        String str2 = (c39450IpE == null || (jzp = c39450IpE.A00) == null) ? null : jzp.A01;
        Object objA002 = C2J4.A00(c479229a, C43751KkZ.A00(list, this, 7), new Object[]{list});
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43757Kkf.A01(this, 4));
        int i = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        C39456IpK c39456IpK = (C39456IpK) C2J4.A00(c479229a, C43751KkZ.A00(list, this, 6), new Object[]{numValueOf, list});
        C2JI.A00(c479229a, new C43395Keh(c39450IpE, this, list, objA00, str2, 2, zBooleanValue), new Object[]{numValueOf, list, bool, objA00, str2});
        C2JI.A00(c479229a, new HU8(41, c39456IpK, c1075453gA00, this), new Object[]{numValueOf});
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43757Kkf.A01(c479229a, 5), new Object[0]);
        Drawable drawableA002 = AbstractC41132Jch.A00(c479229a, C43759Kkh.A01(c479229a, 48), new Object[0]);
        Drawable drawableA01 = AbstractC41132Jch.A01(c479229a, C43757Kkf.A01(c39456IpK, 6), new Object[]{c39456IpK != null ? ((JSK) c39456IpK).A00 : null});
        Drawable drawableA003 = AbstractC41132Jch.A00(c479229a, C43759Kkh.A01(c479229a, 49), new Object[0]);
        C29X c29x = this.A01;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C36486HVd c36486HVd = new C36486HVd(5, objA002, c2h4A0V, this);
        C43863KmZ c43863KmZ = C43863KmZ.A00;
        C43983Koa c43983KoaA00 = C43983Koa.A00(this, 13);
        C24750yX.A0G(list, 1);
        C24750yX.A0G(c29x, 2);
        C38494INn c38494INn = new C38494INn();
        c38494INn.A04 = list;
        c38494INn.A03 = c29x;
        c38494INn.A00 = i;
        c38494INn.A08 = c36486HVd;
        c38494INn.A02 = null;
        c38494INn.A01 = 2147483646;
        c38494INn.A09 = true;
        c38494INn.A06 = c43863KmZ;
        c38494INn.A07 = c43983KoaA00;
        c38494INn.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38494INn);
        if (objA00 == EnumC39956Ixd.A04 || objA00 == EnumC39956Ixd.A08) {
            C29Y c29y = C29X.A02;
            C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC22361AkM.A0L(null, 1), C0RG.A00, 100.0f, 0);
            IKD ikd = new IKD();
            ikd.A00 = c29xA0Q;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(ikd);
        }
        C29Y c29y2 = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num, c2gd, 1);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A0N, 1, Double.doubleToRawLongBits(60.0d)), num, 1, jA06);
        long jA07 = AbstractC22358AkJ.A07();
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA07);
        Integer num3 = C0RG.A0C;
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA002, AbstractC165607oQ.A0s(num3, 0, jA07), num2, drawableA00, 2);
        C43983Koa c43983KoaA002 = C43983Koa.A00(this, 14);
        Integer num4 = C0RG.A1G;
        C29X c29xA012 = C61692qy.A01(c29xA0N, num4, c43983KoaA002, 2);
        Integer num5 = C0RG.A08;
        C29X c29xA013 = C61692qy.A01(c29xA012, num5, "search", 2);
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        AbstractC22358AkJ.A1C(new IQG(EnumC40077Izr.A0D, null, EnumC40078Izs.SIZE_24, EnumC40080Izu.OUTLINE, null, num, AbstractC480029j.A08(c2h4A0V2, 2132032658), null, true), c41681s62, c2h4A0V2, c2h4A0V, c29xA013);
        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC165637oT.A0I(AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0t(num, c2gd, 1), num2, 0), 0.0d, 1), 32.0d, 0);
        Integer num6 = C0RG.A0D;
        C29X c29xA014 = C61692qy.A01(c29xA0I, num6, "composer", 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        if (c39456IpK == null || (str = c39456IpK.A04) == null) {
            str = "";
        }
        String strA09 = AbstractC480029j.A09(c2h4A0V4, str, 2132018345);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A0b;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        C29X c29xA0O = AbstractC22362AkN.A0O(AbstractC22361AkM.A0I(null), 10.0d, 0);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA015 = C61692qy.A01(C61692qy.A01(C61692qy.A01(AbstractC22362AkN.A0U(C61682qx.A00(c29xA0O, C0RG.A07, 0, jA0G), AbstractC165607oQ.A0s(num4, 0, jA06), 0, AbstractC22356AkH.A05()), num2, drawableA002, 2), num5, "ai_persona_start_text", 2), num4, C36646Hav.A00(this, c39456IpK, 21), 2);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V4.A00(new IQY(truncateAt, c29xA015, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, strA09, null, null, null, 1, 0, false));
        C29X c29xA003 = C61672qw.A00(null, num3, 0.0f, 1);
        if (drawableA01 == null) {
            drawableA01 = drawableA003;
        }
        C29X c29xA016 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61692qy.A01(c29xA003, num2, drawableA01, 2), num5, 0, jA0G), num5, "ai_persona_start_voice", 2), num4, C36646Hav.A00(this, c39456IpK, 22), 2);
        C41681s6 c41681s64 = c2h4A0V4.A00;
        C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s64);
        EnumC40032Iyw enumC40032Iyw = (c39456IpK == null || !c39456IpK.A0C) ? EnumC40032Iyw.A1G : EnumC40032Iyw.A21;
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, num2, 0, jA0E), num3, 0, jA0E);
        EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A2S;
        AbstractC36440HSv.A16(c2h4A0V5, c29xA004, enumC40032Iyw, AbstractC42038JuL.A0B(c2h4A0V5, enumC40033Iyx2, null));
        AbstractC22359AkK.A1J(new IQY(null, AbstractC22362AkN.A0H(C61672qw.A00(null, num3, 0.0f, 1), 4.0d, 0), EnumC65342xb.CENTER, null, enumC40033Iyx2, enumC40028Iys, c39687ItF, AbstractC480029j.A08(c2h4A0V5, 2132018344), null, null, null, 0, 0, false), c41681s64, c2h4A0V5, c2h4A0V4, c29xA016);
        c2h4A0V3.A00(C2H5.A0T(c41681s63, c2h4A0V4));
        C29X c29xA017 = C61692qy.A01(C61682qx.A00(C61692qy.A01(null, num2, c28u, 1), C0RG.A0H, 0, AbstractC165627oS.A0B()), num6, "paginationDots", 2);
        C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA005 = C61682qx.A00(null, num3, 0, jA0E);
        int size = list.size();
        int iA03 = AbstractC42038JuL.A03(c2h4A0V6, EnumC40033Iyx.A2B, null);
        int iA032 = AbstractC42038JuL.A03(c2h4A0V6, EnumC40033Iyx.A2C, null);
        CZE cze = new CZE();
        cze.A05 = 2;
        cze.A04 = 4;
        cze.A03 = 6;
        cze.A01 = 4;
        cze.A00 = iA03;
        cze.A02 = iA032;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24451Bg0 c24451Bg0 = new C24451Bg0();
        c24451Bg0.A01 = size;
        c24451Bg0.A00 = i;
        c24451Bg0.A03 = cze;
        c24451Bg0.A02 = c29xA005;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c24451Bg0, c41681s63, c2h4A0V6, c2h4A0V3, c29xA017);
        return AbstractC165607oQ.A0Y(C2H5.A05(c41681s62, c2h4A0V3, c29xA014), c41681s6, c2h4A0V, c29x);
    }
}
