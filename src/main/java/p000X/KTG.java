package p000X;

/* loaded from: classes8.dex */
public final class KTG implements Runnable {
    public static final String __redex_internal_original_name = "DebugConsolePlugin$keepUpdateBufferedPositionWithInterval$1";
    public final /* synthetic */ C39158Ihb A00;

    public KTG(C39158Ihb c39158Ihb) {
        this.A00 = c39158Ihb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39158Ihb c39158Ihb = this.A00;
        C39158Ihb.A01(c39158Ihb);
        c39158Ihb.A06.sendEmptyMessageDelayed(1, 1000L);
    }
}
