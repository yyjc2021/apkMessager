package p000X;

/* loaded from: classes9.dex */
public final class OKS extends Thread {
    public static final String __redex_internal_original_name = "zza";

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AbstractC13400bm.A00(19, -1336324536);
        synchronized (this) {
            while (true) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }
}
