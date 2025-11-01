package p000X;

/* loaded from: classes10.dex */
public final class RRB implements Runnable {
    public static final String __redex_internal_original_name = "PresenceDgwManager$getStreamConnectionCallback$1$onTransportDisconnected$1";
    public final /* synthetic */ C1YM A00;
    public final /* synthetic */ C51039Oiz A01;

    public RRB(C1YM c1ym, C51039Oiz c51039Oiz) {
        this.A01 = c51039Oiz;
        this.A00 = c1ym;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A07(this.A00);
    }
}
