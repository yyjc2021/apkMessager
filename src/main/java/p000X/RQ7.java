package p000X;

/* loaded from: classes10.dex */
public final class RQ7 implements Runnable {
    public static final String __redex_internal_original_name = "StateCallbackNotifier$2";
    public final /* synthetic */ InterfaceC22086AfT A00;
    public final /* synthetic */ Throwable A01;

    public RQ7(InterfaceC22086AfT interfaceC22086AfT, Throwable th) {
        this.A00 = interfaceC22086AfT;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.onError(this.A01);
    }
}
