package p000X;

import java.util.Iterator;

/* renamed from: X.RVx */
/* loaded from: classes10.dex */
public final class RunnableC54990RVx implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$8";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C50921Oh3 A02;
    public final /* synthetic */ C6JP A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public RunnableC54990RVx(C50921Oh3 c50921Oh3, C6JP c6jp, long j, long j2, boolean z, boolean z2, boolean z3) {
        this.A02 = c50921Oh3;
        this.A03 = c6jp;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = z;
        this.A06 = z2;
        this.A05 = z3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A02);
        while (itA00.hasNext()) {
            ((InterfaceC56032Rue) itA00.next()).CWy(this.A03, this.A01, this.A00, this.A04, this.A06, this.A05);
        }
    }
}
