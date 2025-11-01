package p000X;

/* renamed from: X.HCn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36045HCn implements Runnable {
    public static final String __redex_internal_original_name = "EventThrottler$onReceivedEvent$1";
    public final /* synthetic */ C1q0 A00;
    public final /* synthetic */ Object A01;

    public RunnableC36045HCn(C1q0 c1q0, Object obj) {
        this.A00 = c1q0;
        this.A01 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1q0 c1q0 = this.A00;
        c1q0.A00 = c1q0.A02.now();
        c1q0.A03.AUq(this.A01);
    }
}
