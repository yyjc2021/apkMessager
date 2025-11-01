package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9LC */
/* loaded from: classes5.dex */
public final class C9LC extends C1H4 {
    public Uri A00;
    public FbUserSession A01;
    public C1GB A02;
    public String A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 0.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A02);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A09, zA1b ? 1 : 0, AbstractC165627oS.A0G()).A00(C61672qw.A00(C61672qw.A00(null, C0RG.A01, 1.0f, 1), num, 0.0f, 1).A00(AbstractC165637oT.A0T(null, C0RG.A1G, new C22403Al3(14, this, c2h4A0V))));
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        String str = this.A03;
        C29X c29xA0d2 = AbstractC165607oQ.A0d(C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, AbstractC165617oR.A03()), AbstractC165607oQ.A0s(C0RG.A0D, zA1b ? 1 : 0, AbstractC165627oS.A0F()));
        Context context = c41681s63.A0C;
        Typeface typefaceA01 = C43911wQ.A01(context, num);
        long jA0A = AbstractC165637oT.A0A(12.0f);
        int color = context.getColor(C01872._name_removed__res_0x7f180095);
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, str, zA1b ? 1 : 0, color);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, zA1b ? 1 : 0, jA0A);
        AbstractC165647oU.A0r(typefaceA01, c2h4A0V2, c2imA0Y, jA04);
        AbstractC165627oS.A1L(c2imA0Y, null, zA1b ? 1 : 0);
        c2imA0Y.A2h(1.0f);
        c2imA0Y.A37(true);
        c2imA0Y.A2m(zA1b ? 1 : 0);
        c2imA0Y.A2T();
        c2imA0Y.A33(null);
        c2imA0Y.A2Y(AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04));
        c2imA0Y.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y, zA1b);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA0d2, c2imA0Y);
        return AbstractC165607oQ.A0Y(C2H5.A0Y(c41681s62, c2h4A0V2, c29xA00), c41681s6, c2h4A0V, c29xA0d);
    }
}
