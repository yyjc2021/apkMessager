package p000X;

/* loaded from: classes10.dex */
public final class RMT implements Runnable {
    public static final String __redex_internal_original_name = "FbNmeaCollector$2";
    public final /* synthetic */ MYM A00;

    public RMT(MYM mym) {
        this.A00 = mym;
    }

    @Override // java.lang.Runnable
    public void run() {
        MYM mym = this.A00;
        synchronized (mym) {
            mym.A00();
        }
    }
}
