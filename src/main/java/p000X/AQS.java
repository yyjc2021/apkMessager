package p000X;

/* loaded from: classes5.dex */
public final class AQS implements Runnable {
    public static final String __redex_internal_original_name = "OrcaRsysSdk$handleCallIntent$1$onFailure$1";
    public final /* synthetic */ Throwable A00;

    public AQS(Throwable th) {
        this.A00 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th = this.A00;
        throw new IllegalStateException(AbstractC10760Rg.A1C("Unexpected initCall failure: ", th), th);
    }
}
