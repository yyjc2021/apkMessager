package p000X;

/* loaded from: classes9.dex */
public final class L99 implements Runnable {
    public static final String __redex_internal_original_name = "zzc";
    public final /* synthetic */ L83 A00;
    public final /* synthetic */ AnonymousClass416 A01;

    public L99(L83 l83, AnonymousClass416 anonymousClass416) {
        this.A00 = l83;
        this.A01 = anonymousClass416;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass416 anonymousClass416 = this.A01;
        if (anonymousClass416.A05) {
            this.A00.A01.A06();
            return;
        }
        try {
            L83 l83 = this.A00;
            l83.A01.A0D(l83.A00.DEt(anonymousClass416));
        } catch (OK7 e) {
            e = e;
            boolean z = e.getCause() instanceof Exception;
            AnonymousClass416 anonymousClass4162 = this.A00.A01;
            if (z) {
                e = (Exception) e.getCause();
            }
            anonymousClass4162.A0C(e);
        } catch (Exception e2) {
            this.A00.A01.A0C(e2);
        }
    }
}
