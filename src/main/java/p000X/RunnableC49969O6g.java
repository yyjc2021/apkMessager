package p000X;

/* renamed from: X.O6g */
/* loaded from: classes9.dex */
public final /* synthetic */ class RunnableC49969O6g implements Runnable {
    public static final String __redex_internal_original_name = "zzl";
    public /* synthetic */ AnonymousClass415 A00;
    public /* synthetic */ MXT A01;

    @Override // java.lang.Runnable
    public final void run() {
        MXT mxt = this.A01;
        AnonymousClass415 anonymousClass415 = this.A00;
        int iDecrementAndGet = mxt.A02.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException();
        }
        if (iDecrementAndGet == 0) {
            SST sst = (SST) mxt;
            synchronized (sst) {
                SST.A04 = true;
                sst.A02.DNu();
            }
            mxt.A01.set(false);
        }
        O61.A00.clear();
        Mk0.A00.clear();
        anonymousClass415.A02(null);
    }
}
