package p000X;

/* loaded from: classes5.dex */
public final class AUZ implements Runnable {
    public static final String __redex_internal_original_name = "AudioMessageWaveformsPlayerView$runUpdateProgressOnUiThread$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C8tG A02;

    public AUZ(C8tG c8tG, float f, long j) {
        this.A02 = c8tG;
        this.A01 = j;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A06(this.A01, this.A00);
    }
}
