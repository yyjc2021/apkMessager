package p000X;

/* renamed from: X.ASh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21583ASh implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioProxy$setAudioOn$runnable$1";
    public final /* synthetic */ C9U0 A00;
    public final /* synthetic */ boolean A01;

    public RunnableC21583ASh(C9U0 c9u0, boolean z) {
        this.A00 = c9u0;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9U0 c9u0 = this.A00;
        boolean z = this.A01;
        AbstractC12320Yq.A01("AndroidAudioProxy.setAudioOn");
        try {
            if (c9u0.A0A != z) {
                if (!c9u0.A0F) {
                    if (z) {
                        c9u0.A02.A01(c9u0.A0G);
                    } else {
                        c9u0.A02.A00();
                    }
                }
                RunnableC21582ASg runnableC21582ASg = new RunnableC21582ASg(c9u0, z);
                if (c9u0.A01 != null) {
                    runnableC21582ASg.run();
                } else {
                    c9u0.A07.add(runnableC21582ASg);
                }
                c9u0.A0A = z;
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
