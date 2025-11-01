package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.IJy */
/* loaded from: classes8.dex */
public final class C38401IJy extends C1H4 {
    public NG9 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, zA1b ? 1 : 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165617oR.A03());
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        NG9 ng9 = this.A00;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        JV7 jv7 = ng9.A0G;
        long jA0C = AbstractC165627oS.A0C();
        c2h4A0V2.A00(AbstractC41926Jrr.A03(ng9, c41681s63, Integer.valueOf(JV7.A00(jv7, EnumC41571rt.A1x)), null, 0.0f, C01892.fb_ic_badge_moderator_filled_24, jA0C, jA0C));
        String strA08 = AbstractC480029j.A08(c2h4A0V2, R.string._name_removed__res_0x7f140104);
        int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA08, zA1b ? 1 : 0, iA00);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165627oS.A1K(c2h4A0V2, c2imA0Y);
        c2h4A0V.A00(C2H5.A0X(c41681s62, c2h4A0V2, c29xA00));
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA0d);
    }
}
