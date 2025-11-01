package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IKn */
/* loaded from: classes8.dex */
public final class C38416IKn extends C1H4 {
    public C39454IpI A00;
    public Function1 A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA0r;
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43757Kkf.A01(c479229a, 34), AbstractC22352AkD.A1a());
        C39454IpI c39454IpI = this.A00;
        String str = c39454IpI.A04;
        InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) C43757Kkf.A00(c479229a, this, new Object[]{str}, 33);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        long jA06 = AbstractC22356AkH.A06();
        Integer num2 = C0RG.A0C;
        C29X c29xA0I = AbstractC22362AkN.A0I(C61682qx.A00(c29xA0d, num2, 0, jA06), 20.0d, 0);
        C43983Koa c43983KoaA00 = C43983Koa.A00(this, 36);
        Integer num3 = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA0I, num3, c43983KoaA00, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (str != null) {
            long jA0A = AbstractC22357AkI.A0A();
            c2h4A0V.A00(new C38594IRl(null, drawableA00, null, ImageView.ScaleType.CENTER_CROP, null, C53V.A05, interfaceC162197iL, null, AbstractC22360AkL.A0U(C61682qx.A00(C61682qx.A00(null, num2, 0, jA0A), num, 0, jA0A), num2, 1), "RecentChatItemComponent", 0, false, true));
        }
        Integer num4 = C0RG.A01;
        C29X c29xA0H = AbstractC22362AkN.A0H(C61672qw.A00(null, num4, 1.0f, 1), 10.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str2 = c39454IpI.A02;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A02;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V2.A00(new IQY(null, c29y, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, str2, null, null, null, 1, 0, false));
        String str3 = c39454IpI.A01;
        if (str3 == null || (strA0r = AbstractC93744aC.A0r(str3)) == null) {
            strA0r = "";
        }
        c2h4A0V2.A00(new IQY(null, c29y, enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A06, c39687ItF, strA0r, null, null, null, 1, 0, false));
        AbstractC165627oS.A1I(C2H5.A0Q(c2h4A0V2.A00, AbstractC165637oT.A0Q(C61672qw.A00(AbstractC22362AkN.A0a(AbstractC165637oT.A0O(AbstractC165637oT.A0I(AbstractC22361AkM.A0L(null, 1), 8.0d, 1), num3, 50.0d, 0), AbstractC165607oQ.A0s(num2, 0, AbstractC22356AkH.A07()), num, 0), num4, 1.0f, 1), num, AbstractC42038JuL.A03(c2h4A0V2, EnumC40033Iyx.A03, null), 2)), c41681s62, c2h4A0V2, c2h4A0V, c29xA0H);
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA01);
    }
}
