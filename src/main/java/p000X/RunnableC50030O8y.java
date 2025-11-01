package p000X;

/* renamed from: X.O8y */
/* loaded from: classes9.dex */
public final class RunnableC50030O8y implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceManager$2";
    public final /* synthetic */ O0T A00;

    public RunnableC50030O8y(O0T o0t) {
        this.A00 = o0t;
    }

    @Override // java.lang.Runnable
    public void run() {
        O0T o0t = this.A00;
        if (!o0t.A03) {
            o0t.A03 = true;
            o0t.A0S.D1s(o0t);
        }
        o0t.A04.AQK(o0t.A0R, "onCreateView");
    }
}
