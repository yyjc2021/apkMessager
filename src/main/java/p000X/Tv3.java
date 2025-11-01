package p000X;

/* loaded from: classes11.dex */
public final class Tv3 implements Runnable {
    public static final String __redex_internal_original_name = "AndroidAudioStateManager$enableBuiltInAec$1";
    public final /* synthetic */ TFD A00;
    public final /* synthetic */ boolean A01;

    public Tv3(TFD tfd, boolean z) {
        this.A00 = tfd;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A03.enableBuiltInAec(this.A01);
    }
}
