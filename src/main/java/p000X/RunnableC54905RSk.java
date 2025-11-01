package p000X;

/* renamed from: X.RSk */
/* loaded from: classes10.dex */
public final class RunnableC54905RSk implements Runnable {
    public static final String __redex_internal_original_name = "CallbackWithHandler$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C53364QDy A01;
    public final /* synthetic */ C52747Psh A02;

    public RunnableC54905RSk(C53364QDy c53364QDy, C52747Psh c52747Psh, int i) {
        this.A02 = c52747Psh;
        this.A01 = c53364QDy;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C53364QDy c53364QDy = this.A01;
        int i = this.A00;
        C0TO c0to = c53364QDy.A00;
        if (c0to != null) {
            c0to.A01(i);
        }
    }
}
