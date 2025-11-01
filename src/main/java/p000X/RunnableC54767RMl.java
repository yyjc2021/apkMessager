package p000X;

/* renamed from: X.RMl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54767RMl implements Runnable {
    public static final String __redex_internal_original_name = "StateCallback2Notifier$1";
    public final /* synthetic */ InterfaceC55800Rpu A00;

    public RunnableC54767RMl(InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A00 = interfaceC55800Rpu;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.onSuccess();
    }
}
