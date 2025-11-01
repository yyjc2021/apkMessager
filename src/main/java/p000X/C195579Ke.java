package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9Ke */
/* loaded from: classes5.dex */
public final class C195579Ke extends C1H4 {
    public FbUserSession A00;
    public Function1 A01;
    public Function1 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190002);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA05);
        long jA052 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190002);
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(C61682qx.A00(c29xA00, num2, zA1b ? 1 : 0, jA052), C0RG.A08, zA1b ? 1 : 0, AbstractC480029j.A04(c479229a)), num2, C28u.CENTER, 1);
        C29X c29xA002 = C61682qx.A00(null, num, zA1b ? 1 : 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190039));
        long jA02 = AbstractC480029j.A02(c479229a);
        long jA022 = AbstractC480029j.A02(c479229a);
        Integer num3 = C0RG.A1G;
        C29X c29xA003 = C61672qw.A00(C61682qx.A00(C61682qx.A00(c29xA002, num3, zA1b ? 1 : 0, jA02), C0RG.A02, zA1b ? 1 : 0, jA022), num, 0.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021296);
        long jA053 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190062);
        C29X c29xA004 = C61682qx.A00(null, C0RG.A09, zA1b ? 1 : 0, AbstractC480029j.A04(c2h4A0V));
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s62, strA08, zA1b ? 1 : 0);
        c2imA0h.A2z(null);
        c2imA0h.A2o(-1);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0h, 1, jA053);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0h, jA04);
        c2imA0h.A30(null);
        AbstractC165647oU.A18(c2imA0h, zA1b);
        c2imA0h.A2Y(AbstractC165627oS.A07(c2h4A0V, c2imA0h, jA04));
        c2imA0h.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0h, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA004, c2imA0h);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s63);
        c2ggA05.A2S(C01892.fb_ic_refresh_left_filled_24);
        c2ggA05.A2P(-1);
        AbstractC49322Fi.A00(c2ggA05, C61692qy.A01(c29xA01, num3, this.A01, 2));
        AbstractC165617oR.A17(c2ggA05, c2h4A0V2);
        C2GG c2ggA052 = C2GF.A05(c41681s63);
        c2ggA052.A2S(C01892.fb_ic_checkmark_filled_24);
        c2ggA052.A2P(-1);
        AbstractC49322Fi.A00(c2ggA052, C61692qy.A01(c29xA01, num3, this.A02, 2));
        AbstractC165617oR.A17(c2ggA052, c2h4A0V2);
        c2h4A0V.A00(C2H5.A0T(c41681s62, c2h4A0V2));
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA003);
    }
}
