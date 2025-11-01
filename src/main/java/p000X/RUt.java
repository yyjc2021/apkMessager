package p000X;

/* loaded from: classes10.dex */
public final class RUt implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logPlaybackSpeedChanged$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C50993OiD A02;
    public final /* synthetic */ C6JP A03;

    public RUt(C50993OiD c50993OiD, C6JP c6jp, float f, long j) {
        this.A02 = c50993OiD;
        this.A00 = f;
        this.A01 = j;
        this.A03 = c6jp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A02.BgW(this.A03, this.A00, this.A01);
    }
}
