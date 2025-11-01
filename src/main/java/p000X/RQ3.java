package p000X;

/* loaded from: classes10.dex */
public final class RQ3 implements Runnable {
    public static final String __redex_internal_original_name = "OperationCallbackWrapper$2";
    public final /* synthetic */ P3Z A00;
    public final /* synthetic */ Exception A01;

    public RQ3(P3Z p3z, Exception exc) {
        this.A00 = p3z;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        P3Z.A01(this.A00, this.A01);
    }
}
