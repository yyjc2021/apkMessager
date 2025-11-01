package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IOF extends C1H4 {
    public boolean A00 = false;

    public IOF() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA04 = AbstractC22352AkD.A04(this.A00 ? 56.0f : 1.0f);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA04);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context context = c41681s62.A0C;
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 1.0f / C18N.A0F(context).getDisplayMetrics().density, zA1b ? 1 : 0);
        Integer num2 = C0RG.A00;
        AbstractC22355AkG.A1K(c41681s62, c2h4A0V, AbstractC22362AkN.A0f(AbstractC22362AkN.A0Q(AbstractC165637oT.A0P(c29xA0O, num2, zA1b ? 1 : 0), 16.0d, zA1b ? 1 : 0), num2, AbstractC22353AkE.A03(context, EnumC41571rt.A0f)));
        return C2H5.A0Z(c41681s6, c2h4A0V, c29xA00);
    }
}
