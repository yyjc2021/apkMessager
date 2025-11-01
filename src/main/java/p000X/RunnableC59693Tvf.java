package p000X;

/* renamed from: X.Tvf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59693Tvf implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$2";
    public final /* synthetic */ C57140Sgs A00;
    public final /* synthetic */ int[] A01;
    public final /* synthetic */ String[] A02;

    public RunnableC59693Tvf(C57140Sgs c57140Sgs, int[] iArr, String[] strArr) {
        this.A00 = c57140Sgs;
        this.A02 = strArr;
        this.A01 = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A00;
        if (c57140Sgs.A02) {
            C18960nH.A0F("ThreadSafeMqttClient", "subscribe ignored as client has been closed");
        } else {
            c57140Sgs.A00.subscribe(this.A02, this.A01);
        }
    }
}
