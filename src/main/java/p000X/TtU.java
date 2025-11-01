package p000X;

/* loaded from: classes11.dex */
public final class TtU implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$11";
    public final /* synthetic */ C57140Sgs A00;

    public TtU(C57140Sgs c57140Sgs) {
        this.A00 = c57140Sgs;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A00;
        if (c57140Sgs.A02) {
            C18960nH.A0F("ThreadSafeMqttClient", "close ignored as client has been closed");
        } else {
            c57140Sgs.A00.close();
            c57140Sgs.A02 = true;
        }
    }
}
