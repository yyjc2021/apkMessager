package p000X;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KZ0 implements Runnable {
    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C4N1 A03;
    public final /* synthetic */ C96114ek A04;

    public KZ0(C4N1 c4n1, C96114ek c96114ek, int i, long j, long j2) {
        this.A04 = c96114ek;
        this.A03 = c4n1;
        this.A02 = j;
        this.A01 = j2;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4N1 c4n1 = this.A03;
        int iA00 = C96114ek.A00(c4n1);
        String str = c4n1.A03;
        C96114ek c96114ek = this.A04;
        C18N.A0U(c96114ek.A06).markerStart(25821186, iA00, "PROPS_NAME", str, this.A02, TimeUnit.MILLISECONDS);
        C96114ek.A03(c96114ek, "prepareForNavigation", iA00, this.A01);
        Iterator it = c96114ek.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC44591KzB) it.next()).CVu(c4n1, this.A00);
        }
    }
}
