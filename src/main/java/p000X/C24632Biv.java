package p000X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Biv, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24632Biv extends C1H4 {
    public FbUserSession A00;
    public C57162hE A01;
    public BSW A02;
    public MigColorScheme A03;
    public Function1 A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0u, zA1b ? 1 : 0, Double.doubleToRawLongBits(52.0d));
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA00, AbstractC22353AkE.A0l(zA1b ? 1 : 0, C18O.A05(enumC45451zD)), zA1b ? 1 : 0, C18O.A05(EnumC45451zD.A07));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C271818c c271818cA00 = C271818c.A00(66287);
        ShapeDrawable shapeDrawableA0G = AbstractC22358AkJ.A0G();
        Paint paint = shapeDrawableA0G.getPaint();
        MigColorScheme migColorScheme = this.A03;
        paint.setColor(migColorScheme.B7V());
        C29X c29xA0Q = AbstractC22362AkN.A0Q(null, AbstractC22353AkE.A02(), zA1b ? 1 : 0);
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0Q, num, AbstractC165607oQ.A0f(iBHB), 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(null, num, shapeDrawableA0G, 2), this.A04, 2);
        long jA0A = AbstractC22357AkI.A0A();
        C29X c29xA002 = C61682qx.A00(c29xA0W, num, zA1b ? 1 : 0, jA0A);
        Integer num2 = C0RG.A0C;
        C29X c29xA003 = C61672qw.A00(C61682qx.A00(c29xA002, num2, zA1b ? 1 : 0, jA0A), num2, 0.0f, 1);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c271818cA00.get();
        BSW bsw = this.A02;
        String str = bsw.A02;
        int i = AbstractC143086mX.A00;
        Drawable drawableAlc = ((C2IP) interfaceC77103i2).Alc(str, i);
        if (drawableAlc == null) {
            InterfaceC77103i2 interfaceC77103i22 = (InterfaceC77103i2) c271818cA00.get();
            C57152hC c57152hC = InterfaceC77103i2.A00;
            drawableAlc = ((C2IP) interfaceC77103i22).Alc(C57152hC.A01, i);
            if (drawableAlc == null) {
                throw AnonymousClass001.A0O();
            }
        }
        AbstractC22363AkO.A0w(drawableAlc, c2h4A0V3.A00, c2h4A0V3, AbstractC22362AkN.A0P(null, 8.0d, zA1b ? 1 : 0), zA1b ? 1 : 0);
        AbstractC22354AkF.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA003);
        C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0s(num2, zA1b ? 1 : 0, jA0A), num, zA1b ? 1 : 0);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C24072BZt c24072BZtA05 = C25503Bxf.A05(c2h4A0V4.A00);
        c24072BZtA05.A2S(migColorScheme);
        C24072BZt.A07(c24072BZtA05, c2h4A0V4, 2132027509);
        C25503Bxf c25503Bxf = c24072BZtA05.A01;
        c25503Bxf.A0R = true;
        c25503Bxf.A04 = 1;
        c24072BZtA05.A1m(this.A01);
        c24072BZtA05.A0K();
        AbstractC165617oR.A1H(c24072BZtA05, enumC45451zD);
        c24072BZtA05.A01.A0M = bsw.A03;
        C24072BZt.A08(c24072BZtA05, C22690Apq.A01(this, 25));
        c24072BZtA05.A01.A0T = true;
        AbstractC165627oS.A1I(c24072BZtA05.A2N(), c41681s63, c2h4A0V4, c2h4A0V2, c29xA0a);
        return AbstractC165607oQ.A0Y(C2H5.A0W(c41681s62, c2h4A0V2, c29xA01), c41681s6, c2h4A0V, c29xA0K);
    }
}
