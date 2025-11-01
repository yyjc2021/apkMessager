package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.BaX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24112BaX extends C1H4 {
    public BTR A00;
    public AbstractC26204CYl A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC22362AkN.A0F(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, zA1b ? 1 : 0, AbstractC22358AkJ.A08()), AbstractC22353AkE.A0m(zA1b ? 1 : 0, Double.doubleToRawLongBits(57.0d)), zA1b ? 1 : 0, AbstractC165617oR.A05())), C29965E3g.A00(this, 35));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BTR btr = this.A00;
        Uri uri = btr != null ? (Uri) btr.A00 : null;
        Float fValueOf = Float.valueOf(12.0f);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        C24971BoO c24971BoO = new C24971BoO();
        c24971BoO.A00 = uri;
        c24971BoO.A02 = null;
        c24971BoO.A03 = fValueOf;
        c24971BoO.A01 = interfaceC84623wX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0a(c24971BoO, c41681s6, c2h4A0V, c29xA0P);
    }
}
