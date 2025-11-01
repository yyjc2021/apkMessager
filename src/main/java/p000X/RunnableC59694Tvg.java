package p000X;

/* renamed from: X.Tvg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59694Tvg implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$3";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C57140Sgs A01;
    public final /* synthetic */ String[] A02;

    public RunnableC59694Tvg(C57140Sgs c57140Sgs, String[] strArr, int i) {
        this.A01 = c57140Sgs;
        this.A02 = strArr;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A01;
        if (c57140Sgs.A02) {
            C18960nH.A0F("ThreadSafeMqttClient", "unsubscribe ignored as client has been closed");
        } else {
            c57140Sgs.A00.unSubscribe(this.A02, this.A00);
        }
    }
}
