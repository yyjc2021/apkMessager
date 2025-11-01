package p000X;

/* renamed from: X.KUj */
/* loaded from: classes8.dex */
public final class RunnableC43009KUj implements Runnable {
    public static final String __redex_internal_original_name = "MaskAssetManager$DownloadCallback$onFailure$2";
    public final /* synthetic */ MMH A00;
    public final /* synthetic */ K46 A01;

    public RunnableC43009KUj(MMH mmh, K46 k46) {
        this.A01 = k46;
        this.A00 = mmh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.setException(this.A00);
    }
}
