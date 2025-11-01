package p000X;

/* loaded from: classes10.dex */
public final class RMR implements Runnable {
    public static final String __redex_internal_original_name = "SubmitAllPrefetchExecutor$clearQueue$1";
    public final /* synthetic */ C199809cQ A00;

    public RMR(C199809cQ c199809cQ) {
        this.A00 = c199809cQ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C115635cD c115635cD = (C115635cD) this.A00.A01.get();
        if (c115635cD != null) {
            String strA00 = AbstractC165597oP.A00(63);
            C0T6.A01("HeroManager.cancelPrefetchForTag", 1086006941);
            try {
                AbstractC116665e2.A02("cancelPrefetchForTag: %s", strA00);
                C116475dj c116475dj = c115635cD.A0C;
                String strA002 = AbstractC50917Ogz.A00(C0RG.A00);
                C02M.A05("UnifiedPrefetchManager.cancelPrefetchForTag", 2138113966);
                try {
                    c116475dj.A03.A03(new C53576QOv(), strA002);
                    C02M.A00(-143091681);
                    C0T6.A00(-1807405160);
                } catch (Throwable th) {
                    C02M.A00(-1077797099);
                    throw th;
                }
            } catch (Throwable th2) {
                C0T6.A00(603655558);
                throw th2;
            }
        }
    }
}
