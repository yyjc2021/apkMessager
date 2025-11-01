package p000X;

/* loaded from: classes7.dex */
public final class HBF implements Runnable {
    public static final String __redex_internal_original_name = "ThreadListQueryDeduper$2";
    public final /* synthetic */ C32912Fef A00;

    public HBF(C32912Fef c32912Fef) {
        this.A00 = c32912Fef;
    }

    @Override // java.lang.Runnable
    public void run() {
        C32912Fef c32912Fef = this.A00;
        synchronized (c32912Fef) {
            c32912Fef.A03 = null;
            c32912Fef.A02 = null;
        }
    }
}
