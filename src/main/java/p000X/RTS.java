package p000X;

/* loaded from: classes10.dex */
public final class RTS implements Runnable {
    public static final String __redex_internal_original_name = "SingleEntityMessagesSyncInitializationHandler$3";
    public final /* synthetic */ C47g A00;
    public final /* synthetic */ C52449PnZ A01;
    public final /* synthetic */ C96534fd A02;

    public RTS(C47g c47g, C52449PnZ c52449PnZ, C96534fd c96534fd) {
        this.A02 = c96534fd;
        this.A01 = c52449PnZ;
        this.A00 = c47g;
    }

    @Override // java.lang.Runnable
    public void run() {
        C52449PnZ c52449PnZ = this.A01;
        C47g c47g = this.A00;
        synchronized (c52449PnZ.A00) {
            c52449PnZ.A01.remove(c47g);
        }
    }
}
