package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IOj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38516IOj extends C1H4 {
    public final Function0 A00;
    public final NG9 A01;
    public final boolean A02;

    public C38516IOj(NG9 ng9, Function0 function0, boolean z) {
        C18P.A1J(ng9, function0);
        this.A01 = ng9;
        this.A02 = z;
        this.A00 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A1G, new C43985Koc(this, 43)));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        String strA0P = c41681s62.A0P(R.string._name_removed__res_0x7f14004b);
        long jA0A = AbstractC165637oT.A0A(14.0f);
        NG9 ng9 = this.A01;
        JV7 jv7 = ng9.A0G;
        int iA00 = JV7.A00(jv7, EnumC41571rt.A20);
        Typeface typefaceA01 = C41966Jsb.A01(jv7.A00, C41922Jrn.A05, c41681s62);
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, strA0P, zA1b ? 1 : 0, iA00);
        AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V, c2imA0Y, jA04);
        AbstractC165637oT.A1G(c2imA0Y, null, zA1b);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V, c29xA00, c2imA0Y);
        boolean z = this.A02;
        long jA06 = AbstractC165617oR.A06();
        JV7 jv72 = ng9.A0G;
        int i = C01892.fb_ic_chevron_right_outline_24;
        if (z) {
            i = C01892.fb_ic_chevron_left_outline_24;
        }
        return AbstractC165607oQ.A0c(AbstractC41926Jrr.A03(ng9, c41681s62, Integer.valueOf(JV7.A00(jv72, EnumC41571rt.A1x)), null, 90.0f, i, jA06, jA06), c41681s6, c2h4A0V, c29xA0d);
    }
}
