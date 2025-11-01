package p000X;

/* renamed from: X.TwQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59729TwQ implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$4";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C57140Sgs A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ byte[] A04;

    public RunnableC59729TwQ(C57140Sgs c57140Sgs, String str, byte[] bArr, int i, int i2) {
        this.A02 = c57140Sgs;
        this.A03 = str;
        this.A04 = bArr;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A02;
        if (c57140Sgs.A02) {
            C18960nH.A0F("ThreadSafeMqttClient", "publish ignored as client has been closed");
        } else {
            c57140Sgs.A00.publish(this.A03, this.A04, this.A01, this.A00);
        }
    }
}
