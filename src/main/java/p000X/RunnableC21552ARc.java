package p000X;

/* renamed from: X.ARc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21552ARc implements Runnable {
    public static final String __redex_internal_original_name = "PostNullableTransactionListener$2";
    public final /* synthetic */ C8A0 A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC21552ARc(C8A0 c8a0, Throwable th) {
        this.A00 = c8a0;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.onError(this.A01);
    }
}
