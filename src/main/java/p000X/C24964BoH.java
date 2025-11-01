package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R$dimen.C01882;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BoH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24964BoH extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public C24964BoH(int i, int i2, int i3, int i4) {
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
        this.A03 = i4;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Context context = c41681s6A0N.A0C;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
        int i = this.A01;
        int i2 = ((C18O.A08(context).widthPixels - (dimensionPixelSize2 * 2)) - ((i - 1) * dimensionPixelSize)) / i;
        C64X c64x = new C64X(resources.getDimensionPixelSize(2132344837), this.A02);
        int i3 = i2 + dimensionPixelSize;
        int i4 = this.A03;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0)), num2, 0, (i3 * i4) | 9221401712017801216L);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        Iterator it = AbstractC066207a.A09(0, i4).iterator();
        while (it.hasNext()) {
            ((AbstractC09700Me) it).A00();
            long j = dimensionPixelSize | 9221401712017801216L;
            C29X c29xA0K = AbstractC165637oT.A0K(C61682qx.A00(C61672qw.A00(null, num, 100.0f, 0), num2, 0, i3 | 9221401712017801216L), AbstractC165607oQ.A0r(0, dimensionPixelSize2 | 9221401712017801216L), 0, j);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0N);
            Iterator it2 = AbstractC066207a.A09(0, i).iterator();
            while (it2.hasNext()) {
                ((AbstractC09700Me) it2).A00();
                long j2 = i2 | 9221401712017801216L;
                C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(null, C0RG.A0Y, 0, j2), AbstractC165607oQ.A0s(num2, 0, j2), 0, j);
                C41681s6 c41681s6 = c2h4A0V2.A00;
                C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
                int i5 = this.A00;
                C24448Bfx c24448Bfx = new C24448Bfx();
                c24448Bfx.A02 = i2;
                c24448Bfx.A03 = c64x;
                c24448Bfx.A00 = 24.0f;
                c24448Bfx.A01 = i5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC165627oS.A1H(c24448Bfx, c41681s6, c2h4A0V3, c2h4A0V2, c29xA0M);
            }
            AbstractC22353AkE.A1J(c41681s6A0N, c2h4A0V2, c2h4A0V, c29xA0K);
        }
        return C2H5.A0F(c41681s6A0N, c2h4A0V, c29xA00);
    }
}
