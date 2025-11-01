package p000X;

/* loaded from: classes9.dex */
public final class O98 implements Runnable {
    public static final String __redex_internal_original_name = "SmoothScheduler$scheduleUrgent$1";
    public final /* synthetic */ C46880MUe A00;

    public O98(C46880MUe c46880MUe) {
        this.A00 = c46880MUe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C46880MUe c46880MUe = this.A00;
        c46880MUe.A01.run();
        c46880MUe.A04.set(0);
        c46880MUe.A03.set(false);
    }
}
