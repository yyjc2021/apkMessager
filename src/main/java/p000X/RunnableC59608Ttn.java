package p000X;

/* renamed from: X.Ttn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59608Ttn implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceStartPlayout$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59608Ttn(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TFD tfd = this.A00;
        C78333kU.A01("AndroidAudioStateManager", "startPlayoutInternal::begin");
        tfd.A03.startPlayout();
        C78333kU.A01("AndroidAudioStateManager", "startPlayoutInternal::end");
    }
}
