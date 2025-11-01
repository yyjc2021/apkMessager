package p000X;

/* renamed from: X.Oi6 */
/* loaded from: classes10.dex */
public final class RunnableC50986Oi6 implements Runnable {
    public static final String __redex_internal_original_name = "AudioFocusManager$maybeReleaseAudioFocusRunnable$1";
    public final /* synthetic */ C50984Oi4 A00;

    public RunnableC50986Oi6(C50984Oi4 c50984Oi4) {
        this.A00 = c50984Oi4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C50984Oi4 c50984Oi4 = this.A00;
        if (c50984Oi4.A01) {
            C82513sD c82513sD = c50984Oi4.A02;
            C125335vC c125335vC = c50984Oi4.A00;
            C24750yX.A0F(c125335vC);
            int iA00 = c82513sD.A00(c125335vC);
            if (iA00 != 1) {
                AbstractC103564sq.A02("AudioFocusManager", AbstractC10760Rg.A0Z(iA00 == 2 ? "Delayed" : "Failed", " to abandon audio focus"), new Object[0]);
                c50984Oi4.A04.C4P(iA00);
            }
        }
        c50984Oi4.A00 = null;
        c50984Oi4.A01 = false;
        c50984Oi4.A0C = 0;
    }
}
