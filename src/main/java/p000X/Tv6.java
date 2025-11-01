package p000X;

/* loaded from: classes11.dex */
public final class Tv6 implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$notifyMicrophoneMute$1";
    public final /* synthetic */ TFD A00;
    public final /* synthetic */ boolean A01;

    public Tv6(TFD tfd, boolean z) {
        this.A00 = tfd;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A03.notifyMicrophoneMute(this.A01);
    }
}
