package p000X;

/* renamed from: X.AQj */
/* loaded from: classes5.dex */
public final class RunnableC21533AQj implements Runnable {
    public static final String __redex_internal_original_name = "RtcAudioOutputManagerImpl$cleanAudioStates$1";
    public final /* synthetic */ C8C3 A00;

    public RunnableC21533AQj(C8C3 c8c3) {
        this.A00 = c8c3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C8C3 c8c3 = this.A00;
            C56952gp c56952gp = (C56952gp) c8c3.A09.getValue();
            if (c56952gp != null) {
                c56952gp.A09(c8c3.A00, 0);
            }
        } catch (IllegalStateException e) {
            throw e;
        }
    }
}
