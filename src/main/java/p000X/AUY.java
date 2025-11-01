package p000X;

/* loaded from: classes5.dex */
public final class AUY implements Runnable {
    public static final String __redex_internal_original_name = "AudioMessagePlayerView$runUpdateProgressOnUiThread$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C9W1 A02;

    public AUY(C9W1 c9w1, float f, long j) {
        this.A02 = c9w1;
        this.A01 = j;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A02(this.A01, this.A00);
    }
}
