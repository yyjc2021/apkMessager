package p000X;

/* loaded from: classes5.dex */
public final class ARH implements Runnable {
    public static final String __redex_internal_original_name = "MediaPipelineController$3$3";
    public final /* synthetic */ C209389xU A00;
    public final /* synthetic */ Throwable A01;

    public ARH(C209389xU c209389xU, Throwable th) {
        this.A00 = c209389xU;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.BtW(new C51784P2p("Failed to capture using PhotoOutput", this.A01));
    }
}
