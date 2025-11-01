package p000X;

/* loaded from: classes5.dex */
public final class AQI implements Runnable {
    public static final String __redex_internal_original_name = "SelfVideoParticipantPresenter$showLoadingRunnable$1";
    public final /* synthetic */ C8KY A00;

    public AQI(C8KY c8ky) {
        this.A00 = c8ky;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8KY c8ky = this.A00;
        if (C8r3.A0S(c8ky)) {
            C207999u3 c207999u3A00 = C8KY.A00(c8ky);
            c207999u3A00.A04 = true;
            c8ky.A0a(new C21230ADl(c207999u3A00));
        }
    }
}
