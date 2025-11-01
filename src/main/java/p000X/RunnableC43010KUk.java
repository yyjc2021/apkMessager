package p000X;

/* renamed from: X.KUk */
/* loaded from: classes8.dex */
public final class RunnableC43010KUk implements Runnable {
    public static final String __redex_internal_original_name = "MaskAssetManager$DownloadCallback$onSuccess$2";
    public final /* synthetic */ C52788PtO A00;
    public final /* synthetic */ K46 A01;

    public RunnableC43010KUk(C52788PtO c52788PtO, K46 k46) {
        this.A01 = k46;
        this.A00 = c52788PtO;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.set(this.A00);
    }
}
