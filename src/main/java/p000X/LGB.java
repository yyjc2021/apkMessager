package p000X;

/* loaded from: classes9.dex */
public final class LGB implements Runnable {
    public static final String __redex_internal_original_name = "zzi";
    public final /* synthetic */ C1070350y A00;
    public final /* synthetic */ AnonymousClass416 A01;

    public LGB(C1070350y c1070350y, AnonymousClass416 anonymousClass416) {
        this.A00 = c1070350y;
        this.A01 = anonymousClass416;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1070350y c1070350y = this.A00;
        synchronized (c1070350y.A01) {
            c1070350y.A00.BwU(this.A01);
        }
    }
}
