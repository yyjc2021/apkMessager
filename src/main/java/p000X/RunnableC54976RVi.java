package p000X;

import java.util.Iterator;

/* renamed from: X.RVi */
/* loaded from: classes10.dex */
public final class RunnableC54976RVi implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$14";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C50921Oh3 A04;
    public final /* synthetic */ String A05;

    public RunnableC54976RVi(C50921Oh3 c50921Oh3, String str, long j, long j2, long j3, long j4) {
        this.A04 = c50921Oh3;
        this.A00 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A01 = j4;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A04);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).CBO(this.A05, this.A00, this.A03, this.A02, this.A01);
        }
    }
}
