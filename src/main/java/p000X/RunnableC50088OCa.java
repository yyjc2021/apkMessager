package p000X;

/* renamed from: X.OCa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50088OCa implements Runnable {
    public static final String __redex_internal_original_name = "zzk";
    public final /* synthetic */ C5L0 A00;
    public final /* synthetic */ AnonymousClass416 A01;

    public RunnableC50088OCa(C5L0 c5l0, AnonymousClass416 anonymousClass416) {
        this.A00 = c5l0;
        this.A01 = anonymousClass416;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5L0 c5l0 = this.A00;
        synchronized (c5l0.A01) {
            OVU ovu = c5l0.A00;
            Exception excA04 = this.A01.A04();
            C1ZW.A02(excA04);
            ovu.onFailure(excA04);
        }
    }
}
