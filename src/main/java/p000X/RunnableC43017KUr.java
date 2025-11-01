package p000X;

/* renamed from: X.KUr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43017KUr implements Runnable {
    public static final String __redex_internal_original_name = "MessengerLiteCameraController$ViewStateRunnable";
    public int A00;
    public final /* synthetic */ C41793Jng A01;

    public RunnableC43017KUr(C41793Jng c41793Jng, int i) {
        this.A01 = c41793Jng;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C39193IiO c39193IiO = this.A01.A0T;
        if (c39193IiO != null) {
            c39193IiO.A0V(this.A00);
        }
    }
}
