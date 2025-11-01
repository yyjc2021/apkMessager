package p000X;

/* loaded from: classes8.dex */
public final class KSW implements Runnable {
    public static final String __redex_internal_original_name = "SetupCompleteFragment$1";
    public final /* synthetic */ C37781HxN A00;

    public KSW(C37781HxN c37781HxN) {
        this.A00 = c37781HxN;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37781HxN c37781HxN = this.A00;
        if (c37781HxN.A00 != null && c37781HxN.A1V()) {
            c37781HxN.A00.A02.A03();
        }
        c37781HxN.A01 = true;
    }
}
