package p000X;

/* loaded from: classes8.dex */
public final class HUW implements Runnable {
    public static final String __redex_internal_original_name = "AnimatedDrawable2$invalidateRunnable$1";
    public final /* synthetic */ C6F9 A00;

    public HUW(C6F9 c6f9) {
        this.A00 = c6f9;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6F9 c6f9 = this.A00;
        c6f9.unscheduleSelf(this);
        c6f9.invalidateSelf();
    }
}
