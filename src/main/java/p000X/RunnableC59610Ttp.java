package p000X;

/* renamed from: X.Ttp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59610Ttp implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceStopPlayout$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59610Ttp(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceStopPlayout::begin");
        this.A00.A03.stopPlayout();
        C78333kU.A01("AndroidAudioStateManager", "audioDeviceStopPlayout::end");
    }
}
