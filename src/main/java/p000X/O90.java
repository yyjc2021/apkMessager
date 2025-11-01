package p000X;

/* loaded from: classes9.dex */
public final class O90 implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceManager$4";
    public final /* synthetic */ O0T A00;

    public O90(O0T o0t) {
        this.A00 = o0t;
    }

    @Override // java.lang.Runnable
    public void run() {
        O0T o0t = this.A00;
        if (AbstractC139986gr.A00(o0t.A0R, 0L) == 0) {
            o0t.A0S.destroy();
        }
        if (o0t.A0E.get()) {
            o0t.A0Q.A08();
        }
        o0t.A04.AQK(o0t.A0R, "onDestroy");
    }
}
