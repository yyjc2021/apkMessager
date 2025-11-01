package p000X;

import android.util.DisplayMetrics;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IM3 extends C1H4 {
    public C29X A00;
    public AbstractC189058vW A01;
    public KOS A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43687KjV.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43686KjU.A00);
        C120855mo c120855moA00 = AbstractC120835mm.A00(c479229a);
        if (!AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0P)) {
            C29X c29x = this.A00;
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            boolean zBWM = AbstractC41986JtH.A03(c2h4A0V).BWM();
            AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A1v, null);
            AbstractC42038JuL.A03(c2h4A0V, EnumC40033Iyx.A2S, null);
            return AbstractC165607oQ.A0Y(new C25273Bta(null, this.A01, new JHU(), null, null, this.A02.A03, C43683KjR.A00, C43684KjS.A00, C44043Kpf.A00, zBWM), c41681s6, c2h4A0V, c29x);
        }
        boolean zBWM2 = AbstractC41986JtH.A03(c479229a).BWM();
        AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A1v, null);
        AbstractC42038JuL.A03(c479229a, EnumC40033Iyx.A2S, null);
        C41681s6 c41681s62 = c479229a.A06;
        DisplayMetrics displayMetrics = AbstractC22358AkJ.A0E(c41681s62).getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        double d = (int) (i / displayMetrics.density);
        float f = (float) (d * 0.8d);
        float f2 = (float) (d * 0.1d);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        List list = this.A02.A03;
        c2h4A0V2.A00(new C25273Bta(null, null, null, null, (Integer) c2jgA002.A00(), list, C43685KjT.A00, null, new C43997Kos(c2jgA00, c120855moA00, this, 0.1d * i), zBWM2));
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC165637oT.A0P(C61682qx.A00(AbstractC165637oT.A0I(AbstractC22361AkM.A0L(null, 1), 0.0d, 1), C0RG.A0H, 0, AbstractC165617oR.A06()), C0RG.A00, 0);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C43984Kob c43984KobA00 = C43984Kob.A00(c2jgA002, 28);
        C24750yX.A0H(list, 1, c120855moA00);
        INV inv = new INV();
        inv.A05 = list;
        inv.A04 = c120855moA00;
        inv.A03 = f;
        inv.A00 = f2;
        inv.A01 = f2;
        inv.A02 = 8.0f;
        inv.A06 = c43984KobA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(inv, c41681s63, c2h4A0V3, c2h4A0V2, c29xA0P);
        return C2H5.A03(c41681s62, c2h4A0V2);
    }
}
