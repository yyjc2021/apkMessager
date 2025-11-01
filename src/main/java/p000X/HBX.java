package p000X;

/* loaded from: classes7.dex */
public final class HBX implements Runnable {
    public static final String __redex_internal_original_name = "SyncConnectionHandler$2";
    public final /* synthetic */ GE1 A00;

    public HBX(GE1 ge1) {
        this.A00 = ge1;
    }

    @Override // java.lang.Runnable
    public void run() {
        GE1 ge1 = this.A00;
        synchronized (ge1) {
            ge1.A0D = false;
        }
    }
}
