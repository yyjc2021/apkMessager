package p000X;

/* loaded from: classes9.dex */
public final class O92 implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceManager$7";
    public final /* synthetic */ O0T A00;

    public O92(O0T o0t) {
        this.A00 = o0t;
    }

    @Override // java.lang.Runnable
    public void run() {
        O0T o0t = this.A00;
        if (o0t.A0Y) {
            o0t.A0Y = false;
            C142556le c142556le = o0t.A05;
            c142556le.A01.execute(new C77g(c142556le, 1));
        }
    }
}
