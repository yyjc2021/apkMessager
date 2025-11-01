package p000X;

import android.content.Context;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ILX extends C1H4 {
    public C40674JNr A00;
    public C6J9 A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C167227rv c167227rv = new C167227rv(null);
        c167227rv.A0b = true;
        C88Z c88zA05 = C88Y.A05(c479229a.A06);
        C6J9 c6j9 = this.A01;
        c88zA05.A2Q(c6j9.A01);
        Context contextA00 = AbstractC480329m.A00(c479229a);
        boolean z = this.A02;
        KHG khg = new KHG();
        khg.A00 = contextA00;
        khg.A0A = z;
        khg.A04 = C273318u.A00(114946);
        khg.A08 = C273318u.A00(114999);
        khg.A07 = C273318u.A00(115014);
        khg.A03 = C273318u.A00(115052);
        khg.A05 = C273318u.A00(82956);
        khg.A06 = C273318u.A00(115028);
        khg.A02 = C273318u.A01(contextA00, 98721);
        khg.A09 = C273318u.A00(115053);
        khg.A01 = C273318u.A00(115000);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA07 = C24750yX.A07(khg);
        C88Y c88y = c88zA05.A01;
        c88y.A0M = listA07;
        c88zA05.A2T(new C39096IgT());
        c88zA05.A2R(C6I3.A09);
        c88zA05.A2S(C41723JmT.A0E);
        c88zA05.A2U(c6j9);
        c88y.A0E = null;
        c88zA05.A2P((float) c6j9.A00);
        c88y.A07 = C6I4.A04;
        c88y.A0W = true;
        c88y.A0V = true;
        c88zA05.A1l(AbstractC165607oQ.A0b(new C22538AnI(9, c479229a, this)));
        c88y.A0A = c167227rv;
        return c88zA05.A2N();
    }
}
