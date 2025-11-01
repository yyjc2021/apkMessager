package p000X;

import android.graphics.Typeface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bg7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24458Bg7 extends C1H4 {
    public C1GB A00;
    public MigColorScheme A01;
    public Integer A02;
    public String A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        float[] fArr;
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165617oR.A06()), 0, AbstractC165617oR.A05());
        MigColorScheme migColorScheme = this.A01;
        int iBHB = migColorScheme.BHB();
        Integer num = this.A02;
        C62O c62oA0T = AbstractC22353AkE.A0T();
        float fA05 = AbstractC165637oT.A05(c479229a, 8.0d);
        c62oA0T.setShape(0);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                fArr = new float[8];
                AbstractC22353AkE.A1W(fArr, 0.0f, 0, 1, 2);
                fArr[3] = 0.0f;
                AbstractC22353AkE.A1W(fArr, fA05, 4, 5, 6);
                fArr[7] = fA05;
            }
            c62oA0T.setColor(iBHB);
            Integer num2 = C0RG.A00;
            C29X c29xA0O = AbstractC165637oT.A0O(C61692qy.A01(c29xA0L, num2, c62oA0T, 2), num2, 220.0d, 0);
            long jA08 = AbstractC22357AkI.A08();
            Integer num3 = C0RG.A0C;
            C29X c29xA0N = AbstractC165637oT.A0N(AbstractC165637oT.A0R(C61682qx.A00(c29xA0O, num3, 0, jA08), C0RG.A01, 2, true), AbstractC165607oQ.A0t(C0RG.A1G, C29967E3i.A00(this, 10), 2), num2, c28u, 1);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            String str = this.A03;
            int iB7S = migColorScheme.B7S();
            C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0O(null, num2, 186.0d, 0), num2, C28u.FLEX_START, 1);
            long jA0A = AbstractC165637oT.A0A(16.0f);
            Typeface typeface = Typeface.DEFAULT;
            long jA04 = AbstractC165617oR.A04();
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s62, str, 0, iB7S);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
            AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
            c2imA0Y.A30(null);
            AbstractC165647oU.A16(c2imA0Y, 1, false);
            AbstractC22361AkM.A1M(c2h4A0V, c2imA0Y, jA04);
            c2imA0Y.A2Z(0.0f);
            AbstractC165637oT.A1I(c2imA0Y, false);
            AbstractC165637oT.A14(null, c2h4A0V, c29xA01, c2imA0Y);
            C29X c29xA012 = C61692qy.A01(null, num2, c28u, 1);
            long jA0E = AbstractC165627oS.A0E();
            AbstractC22358AkJ.A1B(this.A00, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, C61682qx.A00(C61682qx.A00(c29xA012, num3, 0, jA0E), num2, 0, jA0E));
            return C2H5.A0Z(c41681s6, c2h4A0V, c29xA0N);
        }
        fArr = new float[8];
        AbstractC22353AkE.A1W(fArr, fA05, 0, 1, 2);
        fArr[3] = fA05;
        AbstractC22353AkE.A1W(fArr, 0.0f, 4, 5, 6);
        fArr[7] = 0.0f;
        c62oA0T.setCornerRadii(fArr);
        c62oA0T.setColor(iBHB);
        Integer num22 = C0RG.A00;
        C29X c29xA0O2 = AbstractC165637oT.A0O(C61692qy.A01(c29xA0L, num22, c62oA0T, 2), num22, 220.0d, 0);
        long jA082 = AbstractC22357AkI.A08();
        Integer num32 = C0RG.A0C;
        C29X c29xA0N2 = AbstractC165637oT.A0N(AbstractC165637oT.A0R(C61682qx.A00(c29xA0O2, num32, 0, jA082), C0RG.A01, 2, true), AbstractC165607oQ.A0t(C0RG.A1G, C29967E3i.A00(this, 10), 2), num22, c28u, 1);
        C41681s6 c41681s63 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        String str2 = this.A03;
        int iB7S2 = migColorScheme.B7S();
        C29X c29xA013 = C61692qy.A01(AbstractC165637oT.A0O(null, num22, 186.0d, 0), num22, C28u.FLEX_START, 1);
        long jA0A2 = AbstractC165637oT.A0A(16.0f);
        Typeface typeface2 = Typeface.DEFAULT;
        long jA042 = AbstractC165617oR.A04();
        C41681s6 c41681s622 = c2h4A0V2.A00;
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s622, str2, 0, iB7S2);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y2, 0, jA0A2);
        AbstractC165647oU.A0r(typeface2, c2h4A0V2, c2imA0Y2, jA042);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A16(c2imA0Y2, 1, false);
        AbstractC22361AkM.A1M(c2h4A0V2, c2imA0Y2, jA042);
        c2imA0Y2.A2Z(0.0f);
        AbstractC165637oT.A1I(c2imA0Y2, false);
        AbstractC165637oT.A14(null, c2h4A0V2, c29xA013, c2imA0Y2);
        C29X c29xA0122 = C61692qy.A01(null, num22, c28u, 1);
        long jA0E2 = AbstractC165627oS.A0E();
        AbstractC22358AkJ.A1B(this.A00, c41681s622, AbstractC165627oS.A0V(c41681s622), c2h4A0V2, C61682qx.A00(C61682qx.A00(c29xA0122, num32, 0, jA0E2), num22, 0, jA0E2));
        return C2H5.A0Z(c41681s63, c2h4A0V2, c29xA0N2);
    }
}
