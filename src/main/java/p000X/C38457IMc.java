package p000X;

import android.graphics.Typeface;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.IMc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38457IMc extends C1H4 {
    public NG9 A00;
    public Function0 A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A02, 1, AbstractC165627oS.A0B());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A04) {
            C29X c29xA0P = AbstractC22361AkM.A0P(null, new C43985Koc(this, 40));
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            String strA08 = AbstractC480029j.A08(c2h4A0V2, R.string._name_removed__res_0x7f1400a3);
            long jA0A = AbstractC165637oT.A0A(15.0f);
            int iA00 = JV7.A00(this.A00.A0G, EnumC41571rt.A1H);
            Typeface typeface = Typeface.DEFAULT;
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA08, zA1b ? 1 : 0, iA00);
            AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 1, jA0A);
            AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
            c2imA0Y.A30(null);
            AbstractC165647oU.A18(c2imA0Y, zA1b);
            AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, zA1b);
            AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s62, c2h4A0V2, c2h4A0V, c29xA0P);
            if (this.A03) {
                NG9 ng9 = this.A00;
                long jA0F = AbstractC165627oS.A0F();
                C24750yX.A0G(ng9, 1);
                IKS iks = new IKS();
                iks.A01 = ng9;
                iks.A00 = jA0F;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V.A00(iks);
            }
        }
        if (this.A03) {
            C29X c29xA0P2 = AbstractC22361AkM.A0P(null, new C43985Koc(this, 41));
            C41681s6 c41681s63 = c2h4A0V.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            String strA082 = AbstractC480029j.A08(c2h4A0V3, R.string._name_removed__res_0x7f140002);
            long jA0A2 = AbstractC165637oT.A0A(15.0f);
            int iA002 = JV7.A00(this.A00.A0G, EnumC41571rt.A1H);
            Typeface typeface2 = Typeface.DEFAULT;
            long jA042 = AbstractC165617oR.A04();
            C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c2h4A0V3.A00, strA082, zA1b ? 1 : 0, iA002);
            AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y2, 1, jA0A2);
            AbstractC165647oU.A0r(typeface2, c2h4A0V3, c2imA0Y2, jA042);
            c2imA0Y2.A30(null);
            AbstractC165647oU.A18(c2imA0Y2, zA1b);
            AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y2, jA042), true, zA1b);
            AbstractC165627oS.A1I(AbstractC165607oQ.A0i(null, c2imA0Y2), c41681s63, c2h4A0V3, c2h4A0V, c29xA0P2);
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA00);
    }
}
