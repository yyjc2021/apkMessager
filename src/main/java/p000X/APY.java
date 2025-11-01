package p000X;

/* loaded from: classes5.dex */
public final class APY implements Runnable {
    public static final String __redex_internal_original_name = "AudioComposerRecorder$updateAmplitudeDataRunnable$1";
    public final /* synthetic */ A4b A00;

    public APY(A4b a4b) {
        this.A00 = a4b;
    }

    @Override // java.lang.Runnable
    public void run() {
        A4b a4b = this.A00;
        if (a4b.A0F) {
            a4b.A0D.add(Double.valueOf(((C139016fC) C273418w.A0D(a4b.A05)).A06()));
            AbstractC93754aD.A0I(a4b.A07).postDelayed(this, a4b.A0E ? 38L : 50L);
        }
    }
}
