package p000X;

/* renamed from: X.LCp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC44922LCp implements Runnable {
    public static final String __redex_internal_original_name = "TransitionalWakeLockHandler$ensureTransitionWakeLocks$1$1";
    public final /* synthetic */ C49W A00;
    public final /* synthetic */ C48058Mss A01;

    public RunnableC44922LCp(C49W c49w, C48058Mss c48058Mss) {
        this.A00 = c49w;
        this.A01 = c48058Mss;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA1N = AnonymousClass001.A1N(((C40531pn) this.A00).A00);
        C48058Mss c48058Mss = this.A01;
        ((C97354h6) C273418w.A0D(c48058Mss.A01)).A00(zA1N);
        if (!zA1N) {
            ((C8CD) C273418w.A0D(c48058Mss.A00)).A00();
        }
        C8CD c8cd = (C8CD) C273418w.A0D(c48058Mss.A00);
        synchronized (c8cd) {
            c8cd.A03 = false;
        }
    }
}
