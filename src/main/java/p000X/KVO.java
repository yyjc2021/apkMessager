package p000X;

/* loaded from: classes8.dex */
public final class KVO implements Runnable {
    public static final String __redex_internal_original_name = "SubtitlesRequestAPI$onRequestFailed$1";
    public final /* synthetic */ InterfaceC44537KyJ A00;
    public final /* synthetic */ Throwable A01;

    public KVO(InterfaceC44537KyJ interfaceC44537KyJ, Throwable th) {
        this.A00 = interfaceC44537KyJ;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC44537KyJ interfaceC44537KyJ = this.A00;
        if (interfaceC44537KyJ != null) {
            interfaceC44537KyJ.CPh();
        }
    }
}
