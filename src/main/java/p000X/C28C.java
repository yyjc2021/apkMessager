package p000X;

/* renamed from: X.28C */
/* loaded from: classes2.dex */
public final class C28C {
    public final C273418w A00 = C273518x.A00(16567);
    public final C273418w A01 = C273518x.A00(16426);
    public final Object A02 = new Object();
    public volatile boolean A04 = true;
    public final Runnable A03 = new Runnable() { // from class: X.28D
        public static final String __redex_internal_original_name = "ThreadListLoadingSignalSender$endSignalRunnable$1";

        public C28D() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.A00.A00();
        }
    };

    public final void A00() {
        if (this.A04) {
            return;
        }
        this.A04 = true;
        ((C30041Ly) this.A00.A00.get()).A02(this.A02);
    }
}
