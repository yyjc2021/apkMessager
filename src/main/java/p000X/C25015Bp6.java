package p000X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bp6 */
/* loaded from: classes6.dex */
public final class C25015Bp6 extends C1H4 {
    public final Function0 A00;
    public final C1GB A01;
    public final MigColorScheme A02;
    public final Integer A03;
    public final String A04;
    public final boolean A05;

    public C25015Bp6(C1GB c1gb, MigColorScheme migColorScheme, Integer num, String str, Function0 function0, boolean z) {
        C18O.A1O(num, 4, function0);
        this.A04 = str;
        this.A01 = c1gb;
        this.A02 = migColorScheme;
        this.A03 = num;
        this.A05 = z;
        this.A00 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float[] fArr;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A05;
        int iBHB = z ? this.A02.BHB() : c479229a.A06.A0C.getColor(C01872._name_removed__res_0x7f180058);
        MigColorScheme migColorScheme = this.A02;
        int iAz7 = z ? migColorScheme.Az7() : migColorScheme.AeB();
        C2JG c2jgA00 = C2JB.A00(c479229a, new C43362KeA(iBHB, 1));
        C29713Dx6 c29713Dx6 = new C29713Dx6(c2jgA00, iAz7, iBHB, 1);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165617oR.A06()), 0, AbstractC165617oR.A05());
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        Integer num = this.A03;
        C24750yX.A0G(num, 2);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        float fA05 = AbstractC165637oT.A05(c479229a, AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0011));
        c62oA0T.setShape(0);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 3) {
                    fArr = new float[8];
                    AbstractC22353AkE.A1W(fArr, fA05, 0, 1, 2);
                    fArr[3] = fA05;
                }
                c62oA0T.setColor(iA08);
                Integer num2 = C0RG.A00;
                C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0N(AbstractC165637oT.A0R(AbstractC165637oT.A0O(C61692qy.A01(c29xA0L, num2, c62oA0T, 2), num2, AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0012), 0), C0RG.A01, 2, true), AbstractC165607oQ.A0t(C0RG.A1G, C29967E3i.A00(this, 35), 2), num2, c28u, 1), C0RG.A04, c29713Dx6, 2);
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0J(C61682qx.A00(C61692qy.A01(null, num2, c28u, 1), C0RG.A0F, 0, AbstractC165627oS.A0B()), AbstractC22363AkO.A02(c2h4A0V, R.integer._name_removed__res_0x7f0c0010), 0), num2, AbstractC22363AkO.A02(c2h4A0V, R.integer._name_removed__res_0x7f0c0010), 0);
                C41681s6 c41681s62 = c2h4A0V.A00;
                AbstractC22358AkJ.A1C(this.A01, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA0O);
                String str = this.A04;
                int iB7S = migColorScheme.B7S();
                C29X c29xA0N = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num2, 0, AbstractC22352AkD.A05(AbstractC22363AkO.A02(c2h4A0V, R.integer._name_removed__res_0x7f0c0013))), num2, c28u, 1);
                long jA0A = AbstractC165637oT.A0A(16.0f);
                Typeface typeface = Typeface.DEFAULT;
                long jA04 = AbstractC165617oR.A04();
                C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, str, 0, iB7S);
                AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
                AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
                c2imA0Y.A30(null);
                AbstractC165647oU.A16(c2imA0Y, 2, false);
                AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
                c2imA0Y.A2Z(0.0f);
                AbstractC165637oT.A1I(c2imA0Y, false);
                AbstractC165637oT.A14(null, c2h4A0V, c29xA0N, c2imA0Y);
                return C2H5.A0Z(c41681s6, c2h4A0V, c29xA01);
            }
            fArr = new float[8];
            AbstractC22353AkE.A1W(fArr, 0.0f, 0, 1, 2);
            fArr[3] = 0.0f;
            AbstractC22353AkE.A1W(fArr, fA05, 4, 5, 6);
            fArr[7] = fA05;
        } else {
            fArr = new float[8];
            AbstractC22353AkE.A1W(fArr, fA05, 0, 1, 2);
            fArr[3] = fA05;
            AbstractC22353AkE.A1W(fArr, 0.0f, 4, 5, 6);
            fArr[7] = 0.0f;
        }
        c62oA0T.setCornerRadii(fArr);
        c62oA0T.setColor(iA08);
        Integer num22 = C0RG.A00;
        C29X c29xA012 = C61692qy.A01(AbstractC165637oT.A0N(AbstractC165637oT.A0R(AbstractC165637oT.A0O(C61692qy.A01(c29xA0L, num22, c62oA0T, 2), num22, AbstractC22363AkO.A02(c479229a, R.integer._name_removed__res_0x7f0c0012), 0), C0RG.A01, 2, true), AbstractC165607oQ.A0t(C0RG.A1G, C29967E3i.A00(this, 35), 2), num22, c28u, 1), C0RG.A04, c29713Dx6, 2);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA0O2 = AbstractC165637oT.A0O(AbstractC165637oT.A0J(C61682qx.A00(C61692qy.A01(null, num22, c28u, 1), C0RG.A0F, 0, AbstractC165627oS.A0B()), AbstractC22363AkO.A02(c2h4A0V2, R.integer._name_removed__res_0x7f0c0010), 0), num22, AbstractC22363AkO.A02(c2h4A0V2, R.integer._name_removed__res_0x7f0c0010), 0);
        C41681s6 c41681s622 = c2h4A0V2.A00;
        AbstractC22358AkJ.A1C(this.A01, c41681s622, AbstractC165627oS.A0V(c41681s622), c2h4A0V2, c29xA0O2);
        String str2 = this.A04;
        int iB7S2 = migColorScheme.B7S();
        C29X c29xA0N2 = AbstractC165637oT.A0N(null, AbstractC165607oQ.A0s(num22, 0, AbstractC22352AkD.A05(AbstractC22363AkO.A02(c2h4A0V2, R.integer._name_removed__res_0x7f0c0013))), num22, c28u, 1);
        long jA0A2 = AbstractC165637oT.A0A(16.0f);
        Typeface typeface2 = Typeface.DEFAULT;
        long jA042 = AbstractC165617oR.A04();
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s622, str2, 0, iB7S2);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, 0, jA0A2);
        AbstractC165647oU.A0r(typeface2, c2h4A0V2, c2imA0Y2, jA042);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A16(c2imA0Y2, 2, false);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA042);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, false);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA0N2, c2imA0Y2);
        return C2H5.A0Z(c41681s63, c2h4A0V2, c29xA012);
    }
}
