package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final /* synthetic */ class OEQ implements Runnable {
    public static final String __redex_internal_original_name = "AuthLogoutCommonHelper$$ExternalSyntheticLambda0";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C48411N3u A01;
    public final /* synthetic */ Runnable A02;
    public final /* synthetic */ AtomicBoolean A03;

    public /* synthetic */ OEQ(C48411N3u c48411N3u, Runnable runnable, AtomicBoolean atomicBoolean, int i) {
        this.A01 = c48411N3u;
        this.A02 = runnable;
        this.A03 = atomicBoolean;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A05(this.A02, this.A03, this.A00);
    }
}
