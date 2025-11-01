package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38447ILs extends C1H4 {
    public C29X A00;
    public Integer A01;
    public Function0 A02;

    /* JADX WARN: Removed duplicated region for block: B:9:0x00d0  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43746KkU.A00(c479229a, 24), new Object[]{C2J0.A03});
        Drawable drawableA002 = AbstractC41132Jch.A00(c479229a, C43746KkU.A00(c479229a, 23), new Object[]{C2J0.A02});
        Drawable drawableA003 = AbstractC41132Jch.A00(c479229a, C43746KkU.A00(c479229a, 25), new Object[]{C2J0.A04});
        C29X c29x = this.A00;
        Integer num = C0RG.A00;
        C61672qw c61672qwA0q = AbstractC165607oQ.A0q(num, 100.0f, 0);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29x, c61672qwA0q);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(C61672qw.A00(null, num, 100.0f, 0), num2, 46.0f, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(55.0d);
        long jA05 = AbstractC165617oR.A05();
        Integer num3 = C0RG.A0A;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jDoubleToRawLongBits);
        Integer num4 = C0RG.A0D;
        C29X c29xA004 = C61682qx.A00(c29xA003, num4, 0, jA05);
        C38586IRc c38586IRc = new C38586IRc();
        c38586IRc.A05 = c29xA004;
        c38586IRc.A03 = drawableA00;
        c38586IRc.A02 = drawableA002;
        c38586IRc.A04 = drawableA003;
        c38586IRc.A01 = AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
        c38586IRc.A00 = 238;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38586IRc);
        C29X c29xA0d2 = AbstractC165607oQ.A0d(AbstractC165637oT.A0P(null, num, 0), AbstractC22355AkG.A0d(num2));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA005 = C61682qx.A00(null, num3, 0, jA0E);
        Integer num5 = this.A01;
        if (num5 != num2) {
            i = num5 == C0RG.A0C ? 2132025629 : 2132025642;
        }
        String strA08 = AbstractC480029j.A08(c2h4A0V2, i);
        EnumC65342xb enumC65342xb = EnumC65342xb.CENTER;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2Q;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0R;
        long jA03 = AbstractC165617oR.A03();
        c2h4A0V2.A00(new IQY(null, c29xA005, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, C39688ItG.A00(jA03), strA08, null, null, null, 0, 0, false));
        long jA0F = AbstractC165627oS.A0F();
        long jA0G = AbstractC165627oS.A0G();
        Integer num6 = C0RG.A0G;
        C29X c29xA006 = C61682qx.A00(C61682qx.A00(null, num6, 0, jA0G), num3, 0, jA0F);
        Integer num7 = C0RG.A0C;
        String strA082 = AbstractC480029j.A08(c2h4A0V2, num5 == num7 ? 2132025593 : 2132025586);
        EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A02;
        c2h4A0V2.A00(new IQY(null, c29xA006, enumC65342xb, null, enumC40033Iyx, enumC40028Iys2, C39688ItG.A00(jA03), strA082, null, null, null, 4, 0, false));
        AbstractC165627oS.A1I(new IQY(null, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num6, 0, jA0G), num3, 0, AbstractC165627oS.A0B()), num4, 0, jA0E), enumC65342xb, null, enumC40033Iyx, enumC40028Iys2, C39688ItG.A00(jA03), AbstractC480029j.A08(c2h4A0V2, 2132025626), null, null, null, 2, 0, false), c41681s62, c2h4A0V2, c2h4A0V, c29xA0d2);
        if (num5 == num2 || num5 == num7) {
            C29X c29xA0a = AbstractC22362AkN.A0a(C61682qx.A00(C61682qx.A00(null, num6, 0, AbstractC36440HSv.A0C()), num4, 0, AbstractC22358AkJ.A08()), AbstractC165607oQ.A0s(num7, 0, Double.doubleToRawLongBits(42.0d)), num, 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            AbstractC22358AkJ.A1B(new C38563IQe(new C29X(null, null).A00(C61682qx.A00(null, C0RG.A0I, 0, jA05)), null, EnumC40033Iyx.A2H, EnumC40033Iyx.A2K, null, null, EnumC40028Iys.A0G, AbstractC480029j.A08(c2h4A0V3, 2132025627), num, num, num, 4, 4, C43746KkU.A00(this, 22), true), c41681s62, c2h4A0V3, c2h4A0V, c29xA0a);
        }
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
