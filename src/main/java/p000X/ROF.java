package p000X;

/* loaded from: classes10.dex */
public final class ROF implements Runnable {
    public static final String __redex_internal_original_name = "GrootBaseTextureViewListenerImpl$onSurfaceTextureDestroyed$1";
    public final /* synthetic */ Runnable A00;

    public ROF(Runnable runnable) {
        this.A00 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.A00;
        if (AbstractC165637oT.A1V()) {
            runnable.run();
        } else {
            AbstractC53312QBt.A00.post(runnable);
        }
    }
}
