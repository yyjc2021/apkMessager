package p000X;

/* renamed from: X.RQl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54860RQl implements Runnable {
    public static final String __redex_internal_original_name = "StateCallback2Notifier$2";
    public final /* synthetic */ AbstractC52316PkX A00;
    public final /* synthetic */ InterfaceC55800Rpu A01;

    public RunnableC54860RQl(AbstractC52316PkX abstractC52316PkX, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A01 = interfaceC55800Rpu;
        this.A00 = abstractC52316PkX;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.C3H(this.A00);
    }
}
