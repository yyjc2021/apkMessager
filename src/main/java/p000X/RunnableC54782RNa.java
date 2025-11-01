package p000X;

/* renamed from: X.RNa */
/* loaded from: classes10.dex */
public final class RunnableC54782RNa implements Runnable {
    public static final String __redex_internal_original_name = "FbHeroPlayer$SurfaceUnavailableCallbackRunnable$run$1";
    public final /* synthetic */ RunnableC54720RKd A00;

    public RunnableC54782RNa(RunnableC54720RKd runnableC54720RKd) {
        this.A00 = runnableC54720RKd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC55704Rn5 interfaceC55704Rn5 = this.A00.A01;
        if (interfaceC55704Rn5 != null) {
            interfaceC55704Rn5.AUp();
        }
    }
}
