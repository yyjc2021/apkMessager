package p000X;

/* renamed from: X.DfE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28691DfE implements Runnable {
    public static final String __redex_internal_original_name = "StreamTokenImpl$2";
    public final /* synthetic */ C118805ie A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC28691DfE(C118805ie c118805ie, Throwable th) {
        this.A00 = c118805ie;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A02.onFailure(this.A01);
    }
}
