package p000X;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KZ1 implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$4";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C4N1 A03;
    public final /* synthetic */ C96114ek A04;

    public KZ1(C4N1 c4n1, C96114ek c96114ek, int i, int i2, long j) {
        this.A04 = c96114ek;
        this.A03 = c4n1;
        this.A02 = j;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4N1 c4n1 = this.A03;
        int iA00 = C96114ek.A00(c4n1);
        String strA03 = c4n1.A03();
        C96114ek c96114ek = this.A04;
        C0M4 c0m4 = c96114ek.A06;
        C18N.A0U(c0m4).markerAnnotate(25821186, iA00, "data_cleanup", "data_cleanup");
        C18N.A0U(c0m4).markerEnd(25821186, iA00, (short) 4, this.A02, TimeUnit.MILLISECONDS);
        ((C145986rb) C1C7.A04(C1BN.A01(), 49380)).A03.remove(strA03);
        Iterator it = c96114ek.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44591KzB) it.next()).BzK(c4n1, this.A01, this.A00);
        }
    }
}
