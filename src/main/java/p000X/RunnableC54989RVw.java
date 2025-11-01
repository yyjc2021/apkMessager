package p000X;

import java.util.Iterator;

/* renamed from: X.RVw */
/* loaded from: classes10.dex */
public final class RunnableC54989RVw implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$7";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ C6JQ A02;
    public final /* synthetic */ C6JP A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public RunnableC54989RVw(C50921Oh3 c50921Oh3, C6JQ c6jq, C6JP c6jp, String str, long j, boolean z, boolean z2) {
        this.A01 = c50921Oh3;
        this.A03 = c6jp;
        this.A02 = c6jq;
        this.A06 = z;
        this.A05 = z2;
        this.A00 = j;
        this.A04 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6JP c6jp = this.A03;
            C6JQ c6jq = this.A02;
            boolean z = this.A06;
            boolean z2 = this.A05;
            interfaceC56032Rue.CVq(c6jq, c6jp, this.A04, this.A00, z, z2);
        }
    }
}
