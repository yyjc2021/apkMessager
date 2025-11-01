package p000X;

/* renamed from: X.RLf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54735RLf implements Runnable {
    public static final String __redex_internal_original_name = "StateCallbackNotifier$1";
    public final /* synthetic */ InterfaceC22086AfT A00;

    public RunnableC54735RLf(InterfaceC22086AfT interfaceC22086AfT) {
        this.A00 = interfaceC22086AfT;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.onSuccess();
    }
}
