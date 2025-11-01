package p000X;

import android.content.res.Resources;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.IOp */
/* loaded from: classes8.dex */
public final class C38522IOp extends C1H4 {
    public final C39457IpL A00;
    public final Function1 A01;
    public final boolean A02;

    public C38522IOp(C39457IpL c39457IpL, Function1 function1, boolean z) {
        C24750yX.A0G(c39457IpL, 1);
        this.A00 = c39457IpL;
        this.A01 = function1;
        this.A02 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        int i2;
        String strA09;
        C24750yX.A0G(c479229a, 0);
        Integer num = C0RG.A01;
        Integer num2 = C0RG.A0N;
        Integer num3 = C0RG.A0C;
        KKZ kkz = new KKZ(num, num2, num3);
        C39457IpL c39457IpL = this.A00;
        boolean z = this.A02;
        C24750yX.A0G(c39457IpL, 1);
        C29Y c29y = C29X.A02;
        Integer num4 = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num4, 100.0f, 0));
        long jA08 = AbstractC22358AkJ.A08();
        long jA0B = AbstractC165627oS.A0B();
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA0d, AbstractC165607oQ.A0r(0, jA08), 0, jA0B);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC162197iL interfaceC162197iLA02 = C5LL.A02(c39457IpL.A07, null);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(64.0d);
        c2h4A0V.A00(new IPE(interfaceC162197iLA02, AbstractC22360AkL.A0U(C61682qx.A00(C61682qx.A00(null, num4, 0, jDoubleToRawLongBits), num3, 0, jDoubleToRawLongBits), num3, 1), null, null));
        C29X c29xA0Q = AbstractC22362AkN.A0Q(AbstractC165647oU.A0Q(null, num, num3, 1.0f, 1), 14.0d, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA00 = C61672qw.A00(null, num4, 100.0f, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        String str = c39457IpL.A04;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        long jA0F = AbstractC165627oS.A0F();
        C39688ItG c39688ItGA00 = C39688ItG.A00(jA0F);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        c2h4A0V3.A00(new IQY(null, c29y, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItGA00, str, null, null, null, 1, 0, false));
        if (c39457IpL.A0G) {
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A2C;
            long jA06 = AbstractC165617oR.A06();
            AbstractC36440HSv.A16(c2h4A0V3, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num4, 0, jA06), num3, 0, jA06), C0RG.A09, 0, jA0B), enumC40032Iyw, AbstractC42038JuL.A0B(c2h4A0V3, EnumC40033Iyx.A2O, null));
        }
        c2h4A0V2.A00(C2H5.A0W(c41681s63, c2h4A0V3, c29xA00));
        String str2 = c39457IpL.A09;
        if (str2 != null) {
            c2h4A0V2.A00(new IQY(null, AbstractC22362AkN.A0K(null, 2.0d, 0), enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A06, C39688ItG.A00(jA0F), str2, null, null, null, 1, 0, false));
        }
        int i3 = c39457IpL.A00;
        Resources resourcesA0F = C18N.A0F(AbstractC480329m.A00(c2h4A0V2));
        long j = AbstractC41946JsF.A00;
        String strA00 = i3 < 1000 ? null : C0RB.A00(resourcesA0F, Integer.valueOf(i3), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false, true, false);
        if (c39457IpL.A0E) {
            if (strA00 != null) {
                i2 = 2132018453;
                strA09 = AbstractC22356AkH.A0t(c2h4A0V2, c39457IpL.A03, strA00, i2);
            } else {
                i = 2132018452;
                strA09 = AbstractC480029j.A09(c2h4A0V2, c39457IpL.A03, i);
            }
        } else if (strA00 != null) {
            i2 = 2132018482;
            strA09 = AbstractC22356AkH.A0t(c2h4A0V2, c39457IpL.A03, strA00, i2);
        } else {
            i = 2132018481;
            strA09 = AbstractC480029j.A09(c2h4A0V2, c39457IpL.A03, i);
        }
        AbstractC165627oS.A1I(new IQY(null, AbstractC22362AkN.A0K(null, 2.0d, 0), enumC65342xb, null, EnumC40033Iyx.A2w, EnumC40028Iys.A0B, C39688ItG.A00(jA0F), strA09, null, null, null, 1, 0, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        if (z) {
            AbstractC36440HSv.A16(c2h4A0V, AbstractC22361AkM.A0M(C61682qx.A00(null, num4, 0, jA08), AbstractC165607oQ.A0s(num3, 0, jA08), num3, 0.0f, 1), EnumC40032Iyw.A0e, AbstractC42038JuL.A0B(c2h4A0V, EnumC40033Iyx.A2u, null));
        }
        return AbstractC36435HSq.A16(C2H5.A0W(c41681s6, c2h4A0V, c29xA0L), c29y, kkz, C43757Kkf.A01(this, 18), null);
    }
}
