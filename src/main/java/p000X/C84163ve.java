package p000X;

/* renamed from: X.3ve */
/* loaded from: classes3.dex */
public final class C84163ve {
    public C0SN A00;
    public boolean A01;
    public final C273418w A02 = C273518x.A00(16424);

    public final void A00() {
        synchronized (this) {
            this.A01 = true;
        }
        C0SN c0sn = this.A00;
        if (c0sn == null) {
            return;
        }
        int size = c0sn.size();
        int i = 0;
        while (true) {
            C0SN c0sn2 = this.A00;
            if (i >= size) {
                C24750yX.A0F(c0sn2);
                c0sn2.clear();
                return;
            } else {
                C24750yX.A0F(c0sn2);
                ((C4J4) c0sn2.A02[i]).A04();
                i++;
            }
        }
    }

    public final synchronized void A01(final C4J4 c4j4) {
        C24750yX.A0G(c4j4, 0);
        if (this.A01) {
            ((C1CI) C273418w.A0D(this.A02)).A04(new Runnable() { // from class: X.4XX
                public static final String __redex_internal_original_name = "DisposableContextHelper$registerDisposable$1";

                @Override // java.lang.Runnable
                public final void run() {
                    c4j4.A04();
                }
            });
        } else {
            C0SN c0sn = this.A00;
            if (c0sn == null) {
                c0sn = new C0SN(0);
                this.A00 = c0sn;
            }
            c0sn.add(c4j4);
            c4j4.A05(new InterfaceC93274Yn() { // from class: X.4Vy
                @Override // p000X.InterfaceC93274Yn
                public final void Bm0(C4J4 c4j42) {
                    C84163ve c84163ve = this.A00;
                    synchronized (c84163ve) {
                        if (!c84163ve.A01) {
                            C0SN c0sn2 = c84163ve.A00;
                            C24750yX.A0F(c0sn2);
                            c0sn2.remove(c4j42);
                        }
                    }
                }
            });
        }
    }
}
