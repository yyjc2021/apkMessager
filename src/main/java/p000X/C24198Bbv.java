package p000X;

import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bbv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24198Bbv extends C1H4 {
    public int A00;
    public int A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(17.0d);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(AbstractC22361AkM.A0Q(num, zA1b ? 1 : 0, jDoubleToRawLongBits), C0RG.A01, 1.0f, 1), num, C28u.CENTER, 1);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C28u c28u = C28u.FLEX_END;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = this.A01;
        for (int i2 = 0; i2 < i; i2++) {
            boolean zA1P = AnonymousClass001.A1P(i2, this.A00);
            MigColorScheme migColorScheme = this.A02;
            int iAWt = zA1P ? migColorScheme.AWt() : migColorScheme.B2r();
            ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
            shapeDrawableA0G.getPaint().setColor(iAWt);
            shapeDrawableA0G.getPaint().setStyle(Paint.Style.FILL);
            long jA03 = AbstractC165617oR.A03();
            shapeDrawableA0G.setIntrinsicHeight(AbstractC165617oR.A02(c2h4A0V, jA03));
            shapeDrawableA0G.setIntrinsicWidth(AbstractC165617oR.A02(c2h4A0V, jA03));
            AbstractC165607oQ.A1Q(c2h4A0V, AbstractC165607oQ.A0g(shapeDrawableA0G, c2h4A0V.A00, zA1b ? 1 : 0));
        }
        return C2H5.A0m(c41681s6, c2h4A0V, c29xA01, c28u, enumC49622Gn);
    }
}
