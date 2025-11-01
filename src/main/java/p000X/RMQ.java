package p000X;

/* loaded from: classes10.dex */
public final class RMQ implements Runnable {
    public static final String __redex_internal_original_name = "KAnimatedDrawable2$invalidateRunnable$1";
    public final /* synthetic */ C51336Or0 A00;

    public RMQ(C51336Or0 c51336Or0) {
        this.A00 = c51336Or0;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51336Or0 c51336Or0 = this.A00;
        c51336Or0.unscheduleSelf(this);
        c51336Or0.invalidateSelf();
    }
}
