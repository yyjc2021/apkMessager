package p000X;

/* renamed from: X.Df0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28677Df0 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadEmbodimentViewHolder$1$onAttachVideoView$1$1";
    public final /* synthetic */ C27204CqZ A00;

    public RunnableC28677Df0(C27204CqZ c27204CqZ) {
        this.A00 = c27204CqZ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27785D4c c27785D4c = this.A00.A01;
        c27785D4c.A05 = true;
        C27636Cz3 c27636Cz3 = c27785D4c.A02;
        if (c27636Cz3 != null) {
            c27785D4c.A01(c27636Cz3, true);
        }
    }
}
