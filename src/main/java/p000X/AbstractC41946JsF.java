package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.orca.R$color.C01872;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.JsF */
/* loaded from: classes8.dex */
public abstract class AbstractC41946JsF {
    public static final long A00 = Double.doubleToRawLongBits(78.0d);

    public static final GradientDrawable A00(InterfaceC881248q interfaceC881248q) {
        C24750yX.A0G(interfaceC881248q, 0);
        long jA04 = AbstractC42038JuL.A04(interfaceC881248q, EnumC40024Iyo.A0B);
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(0);
        gradientDrawableA09.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawableA09.setColors(new int[]{interfaceC881248q.BAl().A03(C01872._name_removed__res_0x7f180350), interfaceC881248q.BAl().A03(C01872._name_removed__res_0x7f180351), interfaceC881248q.BAl().A03(C01872._name_removed__res_0x7f180351), interfaceC881248q.BAl().A03(C01872._name_removed__res_0x7f180352), interfaceC881248q.BAl().A03(C01872._name_removed__res_0x7f180353)});
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, AbstractC22356AkH.A02(interfaceC881248q, jA04), AbstractC22356AkH.A02(interfaceC881248q, jA04), AbstractC22356AkH.A02(interfaceC881248q, jA04), AbstractC22356AkH.A02(interfaceC881248q, jA04)};
        AbstractC22353AkE.A1W(fArr, 0.0f, 0, 1, 2);
        gradientDrawableA09.setCornerRadii(fArr);
        return gradientDrawableA09;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C26T A01(Drawable drawable, C479229a c479229a, C39457IpL c39457IpL, boolean z) {
        String str;
        int i;
        String str2;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165637oT.A0O(C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, 0), C0RG.A0Y, C2GD.ABSOLUTE, 1), num2, 0.0d, 1), num, drawable);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0K = AbstractC165637oT.A0K(AbstractC22360AkL.A0T(C61672qw.A00(null, num, 100.0f, 0), 0, AbstractC165617oR.A05()), AbstractC22353AkE.A0l(0, AbstractC165627oS.A0D()), 0, AbstractC165627oS.A0B());
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String str3 = c39457IpL.A04;
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A04;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2S;
        long jA0F = AbstractC165627oS.A0F();
        C39688ItG c39688ItGA00 = C39688ItG.A00(jA0F);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        c2h4A0V2.A00(new IQY(null, c29y, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39688ItGA00, str3, null, null, null, 1, 0, false));
        if (!z) {
            if (c39457IpL.A00 == 0 && ((str2 = c39457IpL.A0B) == null || str2.length() == 0)) {
                i = 2132018450;
                if (!c39457IpL.A0E) {
                }
                c2h4A0V2.A00(new IQY(null, C61682qx.A00(null, C0RG.A0A, 0, jA0F), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A06, C39688ItG.A00(jA0F), AbstractC480029j.A09(c2h4A0V2, c39457IpL.A03, i), null, null, null, 1, 0, false));
            } else {
                i = 2132018454;
                c2h4A0V2.A00(new IQY(null, C61682qx.A00(null, C0RG.A0A, 0, jA0F), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A06, C39688ItG.A00(jA0F), AbstractC480029j.A09(c2h4A0V2, c39457IpL.A03, i), null, null, null, 1, 0, false));
            }
        }
        int i2 = c39457IpL.A00;
        if (i2 > 0 || ((str = c39457IpL.A0B) != null && str.length() != 0)) {
            boolean z2 = c39457IpL.A0E;
            String strA09 = c39457IpL.A0B;
            if (strA09 == null || strA09.length() == 0) {
                Resources resourcesA0F = C18N.A0F(AbstractC480329m.A00(c2h4A0V2));
                if (i2 < 1000) {
                    strA09 = AbstractC480029j.A08(c2h4A0V2, z2 ? 2132018449 : 2132018442);
                } else {
                    strA09 = AbstractC480029j.A09(c2h4A0V2, C0RB.A00(resourcesA0F, Integer.valueOf(i2), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), false, true, false), z2 ? 2132018451 : 2132018455);
                }
            }
            c2h4A0V2.A00(new IQY(null, C61682qx.A00(null, C0RG.A0A, 0, jA0F), enumC65342xb, null, enumC40033Iyx, EnumC40028Iys.A06, C39688ItG.A00(jA0F), strA09, null, null, null, 1, 0, false));
        }
        c2h4A0V.A00(C2H5.A05(c41681s62, c2h4A0V2, c29xA0K));
        return C2H5.A05(c41681s6, c2h4A0V, c29xA0T);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0046 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map A02(List list) {
        C29Y c29y;
        C29X c29xA00;
        boolean z;
        C24750yX.A0G(list, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            JSK jsk = (JSK) obj;
            C29X c29x = null;
            if (jsk instanceof C39457IpL) {
                z = ((C39457IpL) jsk).A0D;
            } else if (jsk instanceof C39455IpJ) {
                z = ((C39455IpJ) jsk).A06;
            } else {
                c29y = C29X.A02;
                c29xA00 = c29y;
                C61672qw c61672qwA0f = AbstractC22355AkG.A0f(C0RG.A00, 0);
                if (c29xA00 == c29y) {
                    c29x = c29xA00;
                }
                AbstractC22356AkH.A1V(jsk.A00, AbstractC165607oQ.A0d(c29x, c61672qwA0f), arrayListA1R);
                i = i2;
            }
            c29y = C29X.A02;
            c29xA00 = C61682qx.A00(null, z ? C0RG.A1G : C0RG.A02, 0, AbstractC165617oR.A05());
            C61672qw c61672qwA0f2 = AbstractC22355AkG.A0f(C0RG.A00, 0);
            if (c29xA00 == c29y) {
            }
            AbstractC22356AkH.A1V(jsk.A00, AbstractC165607oQ.A0d(c29x, c61672qwA0f2), arrayListA1R);
            i = i2;
        }
        return C05A.A08(arrayListA1R);
    }
}
