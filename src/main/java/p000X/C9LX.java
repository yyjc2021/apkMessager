package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.9LX */
/* loaded from: classes5.dex */
public final class C9LX extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C4H5 A02;
    public C71W A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C168337u4 c168337u4 = (C168337u4) C188018sx.A01(c479229a, this, new Object[0], 0);
        C41681s6 c41681s6 = c479229a.A06;
        C44101wk c44101wk = new C44101wk(c41681s6);
        C2JG c2jgA00 = C2JB.A00(c479229a, AZE.A00);
        List list = (List) c2jgA00.A00();
        C2JI.A00(c479229a, new C187438rn(49, c2jgA00, this), new Object[]{C0Es.A00});
        if (list.isEmpty()) {
            return C2H5.A00(c41681s6);
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, false, 2));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A1O, 0, Double.doubleToRawLongBits(18.0d)), C0RG.A04, 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        String strA0C = AbstractC480329m.A01(c2h4A0V2).A0C(2132033677);
        long jA0C = AbstractC165627oS.A0C();
        int i = this.A00;
        C29W c29w = C29W.A08;
        Typeface typeface = Typeface.DEFAULT;
        long jA04 = AbstractC165617oR.A04();
        C2IM c2imA0Y = AbstractC165637oT.A0Y(c2h4A0V2.A00, strA0C, 0, i);
        AbstractC165637oT.A1D(c2h4A0V2, c2imA0Y, 1, jA0C);
        AbstractC165647oU.A0r(typeface, c2h4A0V2, c2imA0Y, jA04);
        c2imA0Y.A30(c29w);
        AbstractC165647oU.A18(c2imA0Y, false);
        AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V2, c2imA0Y, jA04), true, false);
        AbstractC165627oS.A1H(AbstractC165607oQ.A0i(null, c2imA0Y), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(-1.0d);
        int i2 = 0;
        C29X c29xA0K = AbstractC165637oT.A0K(C61692qy.A01(null, num, false, 2), AbstractC165607oQ.A0r(0, jA06), 0, AbstractC165617oR.A05());
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            if (i2 != 0) {
                c2h4A0V3.A00(C2H5.A0q(c2h4A0V3.A00, C61682qx.A00(null, C0RG.A00, 0, Double.doubleToRawLongBits(20.0d))));
            }
            C2GO c2goA00 = C2GL.A00(c44101wk);
            C6BA c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            c2goA00.A2P(AbstractC169227va.A00(c44101wk, c6ba, (InterfaceC21908AcS) list.get(i2), c168337u4, list, i2));
            c2h4A0V3.A00(c2goA00.A2N());
            i2 = i3;
        }
        return AbstractC165607oQ.A0Y(new BtZ(C2H5.A0Y(c41681s62, c2h4A0V3, c29xA0K), null, null, null, null, 1, jA04, jDoubleToRawLongBits, false, false), c41681s6, c2h4A0V, c29xA0d);
    }
}
