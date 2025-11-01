package p000X;

/* loaded from: classes10.dex */
public final class RQD implements Runnable {
    public static final String __redex_internal_original_name = "TexturePreviewOutputController$getPreviewBitmapAsync$1$2";
    public final /* synthetic */ R2P A00;
    public final /* synthetic */ Throwable A01;

    public RQD(R2P r2p, Throwable th) {
        this.A00 = r2p;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.BtV(AbstractC50863Ofy.A0h("Failed to acquire bitmap", this.A01));
    }
}
