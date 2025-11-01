package p000X;

/* loaded from: classes10.dex */
public final class RTP implements Runnable {
    public static final String __redex_internal_original_name = "EncryptedMediaNetworkFetcher$fetch$attachmentCallback$1$onStreamDataAvailable$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC55861RrF A01;
    public final /* synthetic */ C51029Oin A02;

    public RTP(InterfaceC55861RrF interfaceC55861RrF, C51029Oin c51029Oin, long j) {
        this.A01 = interfaceC55861RrF;
        this.A02 = c51029Oin;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.CQ5(this.A02.A00, (int) this.A00);
    }
}
