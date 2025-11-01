package p000X;

/* renamed from: X.TwV, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59734TwV implements Runnable {
    public static final String __redex_internal_original_name = "ThreadSafeMqttClient$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C57140Sgs A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ byte[] A05;

    public RunnableC59734TwV(C57140Sgs c57140Sgs, String str, byte[] bArr, int i, int i2, boolean z) {
        this.A02 = c57140Sgs;
        this.A03 = str;
        this.A01 = i;
        this.A05 = bArr;
        this.A00 = i2;
        this.A04 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57140Sgs c57140Sgs = this.A02;
        if (c57140Sgs.A02) {
            C18960nH.A0F("ThreadSafeMqttClient", "connect ignored as client has been closed");
        } else {
            c57140Sgs.A00.connect(this.A03, this.A01, this.A05, 0, this.A00, this.A04);
        }
    }
}
