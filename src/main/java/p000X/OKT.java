package p000X;

/* loaded from: classes9.dex */
public final class OKT extends Thread {
    public static final String __redex_internal_original_name = "GrandCentralDispatch$CustomThreadsImplementation$DispatchThread";
    public final /* synthetic */ C48994Nef A00;

    public OKT(C48994Nef c48994Nef) {
        this.A00 = c48994Nef;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        AbstractC13400bm.A00(10, 475738524);
        while (true) {
            try {
                ((OGP) this.A00.A00.take()).run();
            } catch (InterruptedException unused) {
            }
        }
    }
}
