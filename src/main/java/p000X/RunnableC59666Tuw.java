package p000X;

/* renamed from: X.Tuw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59666Tuw implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$9";
    public final /* synthetic */ C57140Sgs A00;
    public final /* synthetic */ boolean A01;

    public RunnableC59666Tuw(C57140Sgs c57140Sgs, boolean z) {
        this.A00 = c57140Sgs;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A00;
        if (c57140Sgs.A02) {
            return;
        }
        c57140Sgs.A00.setForeground(this.A01);
    }
}
