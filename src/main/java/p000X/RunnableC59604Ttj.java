package p000X;

/* renamed from: X.Ttj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59604Ttj implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceInitPlayout$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59604Ttj(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TFD tfd = this.A00;
        C78333kU.A01("AndroidAudioStateManager", "initPlayoutInternal::begin");
        tfd.A03.initPlayout(false);
        C78333kU.A01("AndroidAudioStateManager", "initPlayoutInternal::end");
    }
}
