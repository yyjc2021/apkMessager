package p000X;

/* loaded from: classes11.dex */
public final class TtX implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$7";
    public final /* synthetic */ C57140Sgs A00;

    public TtX(C57140Sgs c57140Sgs) {
        this.A00 = c57140Sgs;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A00;
        if (c57140Sgs.A02) {
            C18960nH.A0F("ThreadSafeMqttClient", "sendPingResponse ignored as client has been closed");
        } else {
            c57140Sgs.A00.sendPingResponse();
        }
    }
}
