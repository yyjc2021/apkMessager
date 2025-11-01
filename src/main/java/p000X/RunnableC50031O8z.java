package p000X;

/* renamed from: X.O8z */
/* loaded from: classes9.dex */
public final class RunnableC50031O8z implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceManager$3";
    public final /* synthetic */ O0T A00;

    public RunnableC50031O8z(O0T o0t) {
        this.A00 = o0t;
    }

    @Override // java.lang.Runnable
    public void run() {
        O0T o0t = this.A00;
        o0t.A03 = false;
        o0t.A0S.Cp7(o0t);
        o0t.A0H.set(null);
        o0t.A0I.set(null);
        o0t.A04.AQK(o0t.A0R, "onDestroyView");
    }
}
