package p000X;

/* renamed from: X.RSl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54906RSl implements Runnable {
    public static final String __redex_internal_original_name = "RequestExecutor$ReplyRunnable$1";
    public final /* synthetic */ RunnableC54722RKf A00;
    public final /* synthetic */ C0U1 A01;
    public final /* synthetic */ Object A02;

    public RunnableC54906RSl(RunnableC54722RKf runnableC54722RKf, C0U1 c0u1, Object obj) {
        this.A00 = runnableC54722RKf;
        this.A01 = c0u1;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.accept(this.A02);
    }
}
