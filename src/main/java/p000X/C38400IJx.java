package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.IJx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38400IJx extends C1H4 {
    public NG9 A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA03 = AbstractC165617oR.A03();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A02, 1, jA03);
        NG9 ng9 = this.A00;
        JV7 jv7 = ng9.A0G;
        EnumC41571rt enumC41571rt = EnumC41571rt.A0f;
        Context context = jv7.A00;
        C41611rx c41611rx = C41601rw.A02;
        int iA03 = c41611rx.A03(context, enumC41571rt);
        Integer numValueOf = Integer.valueOf(iA03);
        long jA07 = AbstractC22356AkH.A07();
        C41681s6 c41681s6 = c479229a.A06;
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, zA1b ? 1 : 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
        AbstractC22355AkG.A1B(c1287564uA0K, AbstractC22359AkK.A0o(c1287564uA0K, c479229a, anonymousClass277, numValueOf, iA03), anonymousClass277, jA07);
        c1287564uA0K.A04(AbstractC165617oR.A02(c479229a, jA03));
        C29X c29xA01 = C61692qy.A01(c29xA00, C0RG.A01, c1287564uA0K.A01(), 1);
        long jA0G = AbstractC165627oS.A0G();
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA01, AbstractC165607oQ.A0r(zA1b ? 1 : 0, jA0G), zA1b ? 1 : 0, AbstractC165627oS.A0B());
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        long jA0C = AbstractC165627oS.A0C();
        c2h4A0V.A00(AbstractC41926Jrr.A03(ng9, c41681s62, Integer.valueOf(c41611rx.A03(jv7.A00, EnumC41571rt.A1G)), null, 0.0f, C01892.fb_ic_badge_moderator_filled_24, jA0C, jA0C));
        String strA08 = AbstractC480029j.A08(c2h4A0V, R.string._name_removed__res_0x7f140103);
        int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA08, zA1b ? 1 : 0, iA00);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A30(null);
        AbstractC165647oU.A18(c2imA0Y, zA1b);
        AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA0L);
    }
}
