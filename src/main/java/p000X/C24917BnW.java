package p000X;

import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.BnW */
/* loaded from: classes6.dex */
public final class C24917BnW extends C1H4 {
    public final C140666i4 A00;
    public final MigColorScheme A01;
    public final C29X A02;

    public C24917BnW(C29X c29x, C140666i4 c140666i4, MigColorScheme migColorScheme) {
        C18Q.A0W(c29x, migColorScheme, c140666i4);
        this.A02 = c29x;
        this.A01 = migColorScheme;
        this.A00 = c140666i4;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C51932Rw c51932RwA02;
        C1GB c2h1;
        C24750yX.A0G(c479229a, 0);
        C140666i4 c140666i4 = this.A00;
        C22571Anq c22571Anq = (C22571Anq) AbstractC51082Nu.A00(c479229a, c140666i4.A08);
        Object objA00 = AbstractC51082Nu.A00(c479229a, c140666i4.A07);
        int iA00 = AbstractC22359AkK.A00(c479229a, new C22443Alj(c479229a, 22), new Object[0]);
        int iA002 = AbstractC22359AkK.A00(c479229a, new C22443Alj(c479229a, 21), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C43362KeA(iA002, 3));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29484DtN.A00);
        C2JI.A00(c479229a, new C43389Keb(c2jgA00, c2jgA002, objA00, iA00, iA002, 0), new Object[]{objA00});
        MigColorScheme migColorScheme = this.A01;
        Object objA002 = C2J4.A00(c479229a, new C22371AkX(32, c479229a, this), new Object[]{migColorScheme});
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29485DtO.A00, new Object[0]);
        C22439Ald c22439Ald = new C22439Ald(C2J4.A00(c479229a, new C29121DnU(iA002, iA00, 1, c479229a, c2jgA002, c2jgA00, this), new Object[0]), 33);
        if (AbstractC165627oS.A1Y(c2jgA002)) {
            c51932RwA02 = null;
        } else {
            c51932RwA02 = AbstractC51872Rq.A02("FLOATING_PILL_TRANSITION_KEY");
            c51932RwA02.A03(C2IU.A08);
            c51932RwA02.A03(C2IU.A06);
            c51932RwA02.A02 = AbstractC51872Rq.A03;
        }
        C2S1.A00(c479229a, c51932RwA02);
        C23931BRi c23931BRi = (C23931BRi) c22571Anq.A00;
        if (c23931BRi == null) {
            return C2H5.A0R(c479229a.A06);
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC22361AkM.A0K(C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190004)), 0);
        long jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190015);
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(c29xA0K, num, 0, jA05);
        Integer num2 = C0RG.A0N;
        C29X c29xA002 = C80U.A00(C61692qy.A01(c29xA00, num2, false, 2), C0RG.A1O, AbstractC480029j.A05(c479229a, 2132344911));
        C41681s6 c41681s6 = c479229a.A06;
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
        C29X c29xA01 = C61692qy.A01(c29xA002, C0RG.A05, dimensionPixelSize == 0 ? C2OD.A00() : C2OD.A02(dimensionPixelSize), 2);
        C28u c28u = C28u.CENTER;
        Integer num3 = C0RG.A00;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, AbstractC165637oT.A0N(C61692qy.A01(c29xA01, num3, c28u, 1), AbstractC165607oQ.A0t(num3, objA002, 2), num3, c28u, 1), EnumC51922Rv.GLOBAL, "FLOATING_PILL_TRANSITION_KEY");
        long jA052 = AbstractC480029j.A05(c479229a, EnumC45451zD.A06.sizeRes);
        Integer num4 = C0RG.A0G;
        C29X c29xA0R = AbstractC22362AkN.A0R(c29xA0X, AbstractC165607oQ.A0s(num4, 0, jA052));
        C2H6 c2h6 = (C2H6) c2jgA00.A00();
        if (c2h6 != null) {
            c29xA0R = C61682qx.A00(c29xA0R, num2, 1, c2h6.A00);
        }
        C29X c29xA003 = c29xA0R.A00(this.A02);
        String str = c23931BRi.A03;
        if (str != null) {
            C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num2, str, 0);
            if (c29xA003 == c29y) {
                c29xA003 = null;
            }
            c29xA003 = AbstractC165607oQ.A0d(c29xA003, c61692qyA0t);
        }
        C61692qy c61692qyA0t2 = AbstractC165607oQ.A0t(C0RG.A1G, new C22439Ald(this, 31), 2);
        if (c29xA003 == c29y) {
            c29xA003 = null;
        }
        C29X c29xA012 = C61692qy.A01(AbstractC165607oQ.A0d(c29xA003, c61692qyA0t2), C0RG.A04, new C22439Ald(c22439Ald, 32), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A2T(ImageView.ScaleType.CENTER);
        c49312FhA05.A2S(c41681s62.A0C.getDrawable(c45761zk.A04((EnumC34131dQ) c23931BRi.A01)));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        if (objA00 instanceof D5O) {
            C29X c29xA0O = AbstractC165637oT.A0O(AbstractC165637oT.A0O(AbstractC22362AkN.A0c(C61692qy.A01(null, num3, c28u, 1), EnumC45451zD.A07, num4, 0), num, 20.0d, 0), num3, 160.0d, 0);
            float[] fArr = new float[16];
            int i = 0;
            do {
                fArr[i] = 4.0f;
                i++;
            } while (i < 16);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
            shapeDrawable.getPaint().setColor(migColorScheme.BCT());
            c2h1 = C2H5.A0q(c41681s62, C61692qy.A01(c29xA0O, num3, shapeDrawable, 2));
        } else {
            String str2 = c23931BRi.A05;
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0c(C61692qy.A01(null, num3, c28u, 1), EnumC45451zD.A07, num4, 0), null, EnumC49722Gy.A04, C29V.A09, null, C29T.A0E, migColorScheme, null, str2, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
        }
        c2h4A0V.A00(c2h1);
        return C2H5.A0c(c41681s6, c2h4A0V, c29xA012);
    }
}
