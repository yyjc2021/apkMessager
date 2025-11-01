package p000X;

/* renamed from: X.Ttk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59605Ttk implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceInitRecording$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59605Ttk(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TFD tfd = this.A00;
        C78333kU.A01("AndroidAudioStateManager", "initRecordingInternal::begin");
        tfd.A03.initRecording(false);
        C78333kU.A01("AndroidAudioStateManager", "initRecordingInternal::end");
    }
}
