package p000X;

import android.graphics.Rect;
import android.net.Uri;
import android.widget.ImageView;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQC extends C1H4 {
    public static final Integer A08 = C0RG.A0Y;
    public float A00;
    public int A01;
    public AnonymousClass473 A02;
    public C42864KOm A03;
    public JAK A04;
    public Function2 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43688KjW.A00);
        C29X c29x = (C29X) C2J4.A00(c479229a, C43754Kkc.A00(c479229a, this, 49), AbstractC93744aC.A1a(this.A07));
        C42864KOm c42864KOm = this.A03;
        boolean z = this.A06;
        C29Y c29y = C29X.A02;
        long jA04 = AbstractC22352AkD.A04(this.A00);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA04);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0).A00(c29x);
        C41767JnC c41767JnC = c42864KOm.A01;
        String strA00 = C41767JnC.A00(c41767JnC);
        if (strA00 == null) {
            strA00 = "";
        }
        Uri uriA0F = AbstractC93734aB.A0F(strA00);
        JAK jak = this.A04;
        C41731sB c41731sBA01 = AbstractC480329m.A01(c479229a);
        C53V c53vA01 = C53U.A01(C2H6.A00(c41731sBA01, AbstractC22352AkD.A04(jak.A02)), C2H6.A00(c41731sBA01, AbstractC22352AkD.A04(jak.A03)), C2H6.A00(c41731sBA01, AbstractC22352AkD.A04(jak.A01)), C2H6.A00(c41731sBA01, AbstractC22352AkD.A04(jak.A00)));
        int iA05 = AbstractC165637oT.A05(c479229a, this.A00);
        float f = (iA05 * c41767JnC.A01) / c41767JnC.A00;
        boolean zA0E = AbstractC42038JuL.A0E(c479229a, EnumC40025Iyp.A0U);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        boolean z2 = false;
        c2h4A0V.A00(new C38594IRl(null, null, null, ImageView.ScaleType.CENTER_CROP, new C42428K7e(c479229a, c2jgA00, zA0E), c53vA01, C5LL.A01(uriA0F, AbstractC93754aD.A0y("meta_ai_max_width", Float.valueOf(f), C18O.A0y("meta_ai_max_height", iA05))), null, null, "MetaAIMediaGridItemComponent", 0, true, AbstractC42038JuL.A0E(c2h4A0V, EnumC40025Iyp.A0I)));
        Integer num3 = c42864KOm.A03;
        if (num3 == num2 && C18N.A1X(C1CO.A0B(this.A02, 0), 36325351627512110L)) {
            z2 = true;
        }
        if (AbstractC165627oS.A1Y(c2jgA00) || z2) {
            C29X c29xA0Q = AbstractC22363AkO.A0Q(AbstractC36441HSw.A05(AbstractC22361AkM.A0L(null, 1)), num2, 100.0f, 0);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            Float fValueOf = Float.valueOf(100.0f);
            float[] fArr = c53vA01.A04;
            if (fArr == null) {
                fArr = new float[8];
                int i = 0;
                do {
                    fArr[i] = 0.0f;
                    i++;
                } while (i < 8);
            }
            AbstractC165627oS.A1I(new C38574IQq(null, fValueOf, fValueOf, fArr), c41681s62, c2h4A0V2, c2h4A0V, c29xA0Q);
        }
        if (num3 == num && C18N.A1X(C1CO.A0B(this.A02, 0), 36325351627512110L)) {
            Rect rect = ION.A01;
            C24750yX.A0G(c53vA01, 1);
            ION ion = new ION();
            ion.A00 = c53vA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(ion);
        }
        if (z) {
            int i2 = this.A01;
            C38514IOh c38514IOh = new C38514IOh();
            c38514IOh.A00 = i2;
            c38514IOh.A01 = c53vA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c38514IOh);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA002);
    }
}
