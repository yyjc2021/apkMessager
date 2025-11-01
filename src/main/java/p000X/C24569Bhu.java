package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bhu */
/* loaded from: classes6.dex */
public final class C24569Bhu extends C1H4 {
    public Drawable A00;
    public C29X A01;
    public C29X A02;
    public C39455IpJ A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C39455IpJ c39455IpJ = this.A03;
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(c39455IpJ.A02, null);
        C29X c29x = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC22352AkD.A04(AbstractC42038JuL.A00(c2h4A0V, EnumC40024Iyo.A0B));
        Drawable drawable = this.A00;
        long j = AbstractC41946JsF.A00;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165637oT.A0O(C61692qy.A01(C61672qw.A00(c29xA00, num2, 100.0f, 0), C0RG.A0Y, C2GD.ABSOLUTE, 1), num2, 0.0d, 1), num, drawable);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(C61672qw.A00(null, num, 100.0f, 0), 0, AbstractC165617oR.A05()), AbstractC22353AkE.A0l(0, AbstractC165627oS.A0D()), 0, AbstractC165627oS.A0B());
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        String str = c39455IpJ.A03;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2S;
        long jA0F = AbstractC165627oS.A0F();
        C39688ItG c39688ItG = new C39688ItG(jA0F, jA0F);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        c2h4A0V3.A00(new IQY(null, c29y, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItG, str, null, null, null, 1, 0, false));
        c2h4A0V3.A00(new IQY(null, C61682qx.A00(null, C0RG.A0A, 0, jA0F), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A06, new C39688ItG(jA0F, jA0F), "Scene", null, null, null, 1, 0, false));
        c2h4A0V2.A00(C2H5.A05(c41681s62, c2h4A0V3, c29xA0K));
        C26T c26tA05 = C2H5.A05(c41681s6, c2h4A0V2, c29xA0T);
        C29X c29x2 = this.A01;
        C43757Kkf c43757Kkf = new C43757Kkf(this, 16);
        E3F e3f = E3F.A00;
        return AbstractC22354AkF.A0b(new IR8(ImageView.ScaleType.CENTER_CROP, interfaceC162197iLA02, c26tA05, c29x2, interfaceC162197iLA02 != null ? KP0.A00 : C42877KOz.A00, null, null, null, c43757Kkf, null, null, e3f, MapboxConstants.ANIMATION_DURATION_SHORT, jA04, true, false), c41681s6, c2h4A0V, c29x);
    }
}
