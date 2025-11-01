package p000X;

/* renamed from: X.ASi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21584ASi implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioProxy$setIsCallActive$runnable$1";
    public final /* synthetic */ C9U0 A00;
    public final /* synthetic */ boolean A01;

    public RunnableC21584ASi(C9U0 c9u0, boolean z) {
        this.A01 = z;
        this.A00 = c9u0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A01;
        C9U0 c9u0 = this.A00;
        AbstractC12320Yq.A01("AndroidAudioProxy.setIsCallActive");
        try {
            if (z != c9u0.A0B) {
                if (!z) {
                    c9u0.A0C = false;
                    c9u0.A02.A00.reset();
                }
                c9u0.A0B = z;
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
