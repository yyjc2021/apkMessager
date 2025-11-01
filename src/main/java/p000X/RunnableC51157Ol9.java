package p000X;

import java.util.Iterator;

/* renamed from: X.Ol9 */
/* loaded from: classes10.dex */
public final class RunnableC51157Ol9 implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$24";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public RunnableC51157Ol9(C50921Oh3 c50921Oh3, String str, long j, boolean z) {
        this.A01 = c50921Oh3;
        this.A02 = str;
        this.A03 = z;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).Bzc(this.A00, this.A02, this.A03);
        }
    }
}
