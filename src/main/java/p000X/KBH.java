package p000X;

/* loaded from: classes8.dex */
public final class KBH implements InterfaceC44266Ktn {
    public final /* synthetic */ C38821Iab A00;

    public KBH(C38821Iab c38821Iab) {
        this.A00 = c38821Iab;
    }

    @Override // p000X.InterfaceC44266Ktn
    public void C5R(long j, boolean z) {
        C38821Iab c38821Iab = this.A00;
        C0M4 c0m4 = c38821Iab.A06;
        C0M4 c0m42 = ((C41736Jmh) c0m4.get()).A00;
        boolean zAc7 = C18N.A0Q(c0m42).Ac7(C41736Jmh.A01, false);
        long jA06 = C18O.A06(C18N.A0Q(c0m42), C41736Jmh.A02);
        if (zAc7 == z && jA06 == j) {
            return;
        }
        ((C41736Jmh) c0m4.get()).A01(z, j);
        c38821Iab.A04 = ((C41736Jmh) c0m4.get()).A02();
        c38821Iab.A1d();
    }
}
