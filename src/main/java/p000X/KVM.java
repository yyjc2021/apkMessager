package p000X;

/* loaded from: classes8.dex */
public final class KVM implements Runnable {
    public static final String __redex_internal_original_name = "DebugConsolePlugin$RichVideoPlayerSpecUpdateSubscriber$handleEvent$1";
    public final /* synthetic */ C197789Va A00;
    public final /* synthetic */ C39158Ihb A01;

    public KVM(C197789Va c197789Va, C39158Ihb c39158Ihb) {
        this.A00 = c197789Va;
        this.A01 = c39158Ihb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C197789Va c197789Va = this.A00;
        C39158Ihb c39158Ihb = this.A01;
        c39158Ihb.A08.putAll(c197789Va.A00);
        C39158Ihb.A01(c39158Ihb);
    }
}
