package p000X;

/* loaded from: classes10.dex */
public final class RLV implements Runnable {
    public static final String __redex_internal_original_name = "BleScannerImpl$1";
    public final /* synthetic */ Object A00;

    public RLV(Object obj) {
        this.A00 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Object obj = this.A00;
            synchronized (obj) {
                obj.notify();
            }
        } catch (Exception unused) {
        }
    }
}
