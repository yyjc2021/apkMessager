package p000X;

import android.graphics.Typeface;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Jz */
/* loaded from: classes5.dex */
public final class C195529Jz extends C1H4 {
    public MigColorScheme A00;
    public List A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0H, zA1b ? 1 : 0, AbstractC165627oS.A0G());
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(C61692qy.A01(c29xA00, num, c28u, 1), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = this.A01;
        int i = 0;
        for (Object obj : AbstractC12100Xa.A0p(list, 4)) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorScheme = this.A00;
            String strA03 = C24750yX.A03(obj);
            C24750yX.A0G(migColorScheme, 1);
            C9LO c9lo = new C9LO();
            c9lo.A03 = migColorScheme;
            c9lo.A04 = strA03;
            c9lo.A01 = 80;
            c9lo.A00 = 80;
            c9lo.A02 = CallerContext.A0B("SharedAlbumSinglePhotoComponent");
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C29X c29xA003 = C61682qx.A00(null, C0RG.A0G, zA1b ? 1 : 0, AbstractC165627oS.A0F());
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            if (i == 3) {
                c2h4A0V2.A00(c9lo);
                if (list.size() > 4) {
                    int size = list.size() - 4;
                    C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165647oU.A0P(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), num, zA1b ? 1 : 0, Double.doubleToRawLongBits(80.0d)), num, AbstractC480329m.A00(c2h4A0V2).getDrawable(C01903.overflow_photo_overlay));
                    C41681s6 c41681s63 = c2h4A0V2.A00;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                    String strA08 = AbstractC10760Rg.A08('+', size);
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(20.0d);
                    int iBOd = this.A00.BOd();
                    Typeface typeface = Typeface.DEFAULT;
                    long jA04 = AbstractC165617oR.A04();
                    C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V3.A00, strA08, zA1b ? 1 : 0, iBOd);
                    AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y, 1, jDoubleToRawLongBits);
                    AbstractC165647oU.A0r(typeface, c2h4A0V3, c2imA0Y, jA04);
                    AbstractC165637oT.A1G(c2imA0Y, null, zA1b);
                    c2imA0Y.A2T();
                    c2imA0Y.A33(null);
                    AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y, jA04), true, zA1b);
                    AbstractC165627oS.A1K(c2h4A0V3, c2imA0Y);
                    c2h4A0V2.A00(C2H5.A0Z(c41681s63, c2h4A0V3, c29xA0T));
                }
            } else {
                c2h4A0V2.A00(c9lo);
            }
            c2h4A0V.A00(C2H5.A0Y(c41681s62, c2h4A0V2, c29xA003));
            i = i2;
        }
        return C2H5.A0a(c41681s6, c2h4A0V, c29xA002);
    }
}
