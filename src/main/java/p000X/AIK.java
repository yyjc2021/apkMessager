package p000X;

/* loaded from: classes5.dex */
public final class AIK implements InterfaceC162937jd {

    /* renamed from: $t */
    public final int f812$t;
    public final Object A00;

    public AIK(Object obj, int i) {
        this.f812$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162937jd
    public final void Ca2() {
        A5v a5v;
        switch (this.f812$t) {
            case 0:
                C5OC c5oc = (C5OC) this.A00;
                AnonymousClass289 anonymousClass289 = C5OC.A0B;
                ((C82Y) C273418w.A0D(c5oc.A04)).A00();
                return;
            case 1:
                C171167ys c171167ys = (C171167ys) this.A00;
                C171167ys.A00(c171167ys);
                ((C64I) C273418w.A0D(c171167ys.A04)).A00(C171167ys.A00(c171167ys));
                c171167ys.A0D();
                return;
            case 2:
                C171157yr c171157yr = (C171157yr) this.A00;
                AnonymousClass289 anonymousClass2892 = C171157yr.A0B;
                a5v = (A5v) C273418w.A0D(c171157yr.A02);
                long jA0x = c171157yr.A04.A0x();
                synchronized (a5v) {
                    Long lA01 = A5v.A01(a5v);
                    if (lA01 != null && jA0x == lA01.longValue() && A2d.A02((Integer) ((C195009Hp) a5v.A04.getValue()).A00)) {
                        a5v.A06 = true;
                        A5v.A04(a5v, null, jA0x);
                        break;
                    }
                }
                break;
            default:
                C171157yr c171157yr2 = (C171157yr) this.A00;
                AnonymousClass289 anonymousClass2893 = C171157yr.A0B;
                a5v = (A5v) C273418w.A0D(c171157yr2.A02);
                long jA0x2 = c171157yr2.A04.A0x();
                synchronized (a5v) {
                    Long lA012 = A5v.A01(a5v);
                    if (lA012 != null && jA0x2 == lA012.longValue() && A2d.A02((Integer) ((C195009Hp) a5v.A04.getValue()).A01)) {
                        a5v.A06 = true;
                        A5v.A03(a5v, jA0x2);
                        break;
                    }
                }
                break;
        }
    }
}
