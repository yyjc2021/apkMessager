package p000X;

import android.graphics.ColorFilter;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IMt */
/* loaded from: classes8.dex */
public final class C38474IMt extends C1H4 {
    public int A00;
    public C40343JAm A01;
    public Function1 A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String str;
        ColorFilter colorFilter = (ColorFilter) C2J4.A00(c479229a, C43760Kki.A01(c479229a, 21), AbstractC22352AkD.A1b(c479229a));
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C43760Kki.A01(this, 22));
        long jA04 = AbstractC42038JuL.A04(c479229a, EnumC40024Iyo.A0L);
        long jA042 = AbstractC42038JuL.A04(c479229a, EnumC40024Iyo.A0V);
        boolean z = this.A04;
        Object objA00 = C2J4.A00(c479229a, new C29110DnJ(16, jA042, this, c479229a), AbstractC93744aC.A1a(z));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC165617oR.A03());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(74.0d);
        C40343JAm c40343JAm = this.A01;
        if (c40343JAm != null) {
            C29X c29xA01 = C61692qy.A01(AbstractC22362AkN.A0P(null, 2.0d, 0), C0RG.A01, objA00, 1);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            KKY kky = AbstractC41456Jhw.A00;
            InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(c40343JAm.A03, null);
            if (this.A03) {
                colorFilter = null;
            }
            C29X c29xA0O = AbstractC22361AkM.A0O(AbstractC36438HSt.A0i(null, 0, jDoubleToRawLongBits), C0RG.A0Y, 1);
            if (!z) {
                jA04 = jA042;
            }
            AbstractC165627oS.A1I(AbstractC36435HSq.A16(new C38594IRl(colorFilter, null, null, ImageView.ScaleType.CENTER_CROP, null, null, interfaceC162197iLA02, null, AbstractC36439HSu.A0U(c29xA0O, C0RG.A05, C37262Hm3.A00(c2h4A0V2, jA04)), "ImagineVideoScreen", 0, false, true), c29y, kky, function0A00, null), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
            str = c40343JAm.A01;
            if (str == null) {
            }
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A08;
            return AbstractC36439HSu.A0R(new IQY(null, C61682qx.A00(AbstractC22362AkN.A0M(null, 16.0d, 0), C0RG.A03, 0, AbstractC165627oS.A0H()), EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, enumC40028Iys, C39687ItF.A00, str, null, null, null, 1, 0, false), c41681s6, c2h4A0V, c29xA00);
        }
        c2h4A0V.A00(new IQJ(null, AbstractC22352AkD.A0f(jA042), AbstractC22352AkD.A0f(jDoubleToRawLongBits), AbstractC22352AkD.A0f(jDoubleToRawLongBits), null, null, null, C0RG.A00, this.A00));
        str = "";
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A08;
        return AbstractC36439HSu.A0R(new IQY(null, C61682qx.A00(AbstractC22362AkN.A0M(null, 16.0d, 0), C0RG.A03, 0, AbstractC165627oS.A0H()), EnumC65342xb.CENTER, null, EnumC40033Iyx.A2w, enumC40028Iys2, C39687ItF.A00, str, null, null, null, 1, 0, false), c41681s6, c2h4A0V, c29xA00);
    }
}
