package p000X;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KY5 implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$3";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C4N1 A02;
    public final /* synthetic */ C96114ek A03;

    public KY5(C4N1 c4n1, C96114ek c96114ek, int i, long j) {
        this.A03 = c96114ek;
        this.A02 = c4n1;
        this.A01 = j;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C96114ek c96114ek = this.A03;
        C4N1 c4n1 = this.A02;
        C96114ek.A02(c4n1, c96114ek, AbstractC93724aA.A00(1470), this.A01);
        Iterator it = c96114ek.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44591KzB) it.next()).CJA(c4n1, this.A00);
        }
    }
}
