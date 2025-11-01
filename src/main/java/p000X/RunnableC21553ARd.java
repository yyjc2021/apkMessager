package p000X;

/* renamed from: X.ARd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21553ARd implements Runnable {
    public static final String __redex_internal_original_name = "PostTransactionListener$2";
    public final /* synthetic */ C119545kJ A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC21553ARd(C119545kJ c119545kJ, Throwable th) {
        this.A00 = c119545kJ;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.onError(this.A01);
    }
}
