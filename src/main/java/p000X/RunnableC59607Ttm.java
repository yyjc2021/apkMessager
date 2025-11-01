package p000X;

/* renamed from: X.Ttm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59607Ttm implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$audioDeviceReleaseRecording$1";
    public final /* synthetic */ TFD A00;

    public RunnableC59607Ttm(TFD tfd) {
        this.A00 = tfd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A03.releaseRecording();
    }
}
