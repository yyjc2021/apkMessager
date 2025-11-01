package p000X;

/* renamed from: X.RMu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54776RMu implements Runnable {
    public static final String __redex_internal_original_name = "RendererSurfacePipeComponent$2";
    public final /* synthetic */ C51776P2h A00;

    public RunnableC54776RMu(C51776P2h c51776P2h) {
        this.A00 = c51776P2h;
    }

    @Override // java.lang.Runnable
    public void run() {
        C51776P2h c51776P2h = this.A00;
        C54110QpV c54110QpV = c51776P2h.A0K;
        c51776P2h.A0K = null;
        if (c54110QpV != null) {
            c54110QpV.A01();
        }
    }
}
