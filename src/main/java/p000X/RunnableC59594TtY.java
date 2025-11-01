package p000X;

/* renamed from: X.TtY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59594TtY implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$8";
    public final /* synthetic */ C57140Sgs A00;

    public RunnableC59594TtY(C57140Sgs c57140Sgs) {
        this.A00 = c57140Sgs;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A00;
        if (c57140Sgs.A02) {
            return;
        }
        c57140Sgs.A00.stopConnectingIfConnectNotSent();
    }
}
