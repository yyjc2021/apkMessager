package p000X;

import android.app.Application;

/* renamed from: X.0t8 */
/* loaded from: classes.dex */
public final class C22320t8 implements InterfaceC21720s7 {
    public final long A00;

    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(num, 0);
        C24750yX.A0G(c20970qr, 1);
        if (num == C0RG.A1O) {
            C269117a c269117a = new C269117a(this, 15);
            C22310t7 c22310t7 = new InterfaceC20940qo() { // from class: X.0t7
                @Override // p000X.InterfaceC20940qo
                public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
                    C24750yX.A0G(c21070r1, 0);
                    Application application = c21070r1.A08;
                    C20000p4 c20000p4 = new C20000p4();
                    c20000p4.A00 = application;
                    return c20000p4;
                }
            };
            EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
            c20970qr.A06(enumC20320pd, c269117a);
            c20970qr.A06(enumC20320pd, c22310t7);
            C269117a c269117a2 = new C269117a(this, 14);
            if (AbstractC20300pb.A00()) {
                enumC20320pd = EnumC20320pd.LARGE_REPORT;
            }
            c20970qr.A06(enumC20320pd, c269117a2);
        }
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
    }

    public C22320t8(long j) {
        this.A00 = j;
    }
}
