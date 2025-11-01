package p000X;

/* loaded from: classes10.dex */
public final class RMW implements Runnable {
    public static final String __redex_internal_original_name = "AudioClipPlayer$updatePositionRunnable$1";
    public final /* synthetic */ C54003QlR A00;

    public RMW(C54003QlR c54003QlR) {
        this.A00 = c54003QlR;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54003QlR c54003QlR = this.A00;
        C54003QlR.A02(c54003QlR, C0RG.A0Y);
        c54003QlR.A08.postDelayed(this, 25L);
    }
}
