package p000X;

/* loaded from: classes10.dex */
public final class RMV implements Runnable {
    public static final String __redex_internal_original_name = "AudioClipPlayer$resetMediaPlayer$1";
    public final /* synthetic */ C54003QlR A00;

    public RMV(C54003QlR c54003QlR) {
        this.A00 = c54003QlR;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C54003QlR c54003QlR = this.A00;
        C273418w.A07(c54003QlR.A09).A00();
        c54003QlR.A08.removeCallbacks(c54003QlR.A0H);
        QHY qhy = c54003QlR.A0F;
        synchronized (qhy) {
            qhy.A00 = null;
        }
        InterfaceC56007RuB interfaceC56007RuB = c54003QlR.A02;
        if (interfaceC56007RuB != null) {
            c54003QlR.A02 = null;
            interfaceC56007RuB.release();
        }
    }
}
