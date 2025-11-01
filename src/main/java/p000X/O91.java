package p000X;

/* loaded from: classes9.dex */
public final class O91 implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceManager$6";
    public final /* synthetic */ O0T A00;

    public O91(O0T o0t) {
        this.A00 = o0t;
    }

    @Override // java.lang.Runnable
    public void run() {
        O0T o0t = this.A00;
        if (o0t.A0Y) {
            return;
        }
        o0t.A0Y = true;
        try {
            if (o0t.A0H.get() != o0t.A0I.get() || o0t.A0F.get()) {
                o0t.A0B.run();
            }
        } finally {
            o0t.A05.A00();
        }
    }
}
