package p000X;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class L7z implements Runnable {
    public static final String __redex_internal_original_name = "zze";
    public final /* synthetic */ C44840L7y A00;
    public final /* synthetic */ AnonymousClass416 A01;

    public L7z(C44840L7y c44840L7y, AnonymousClass416 anonymousClass416) {
        this.A00 = c44840L7y;
        this.A01 = anonymousClass416;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C44840L7y c44840L7y = this.A00;
            AnonymousClass416 anonymousClass416 = (AnonymousClass416) c44840L7y.A00.DEt(this.A01);
            if (anonymousClass416 == null) {
                c44840L7y.onFailure(AnonymousClass001.A0R("Continuation returned null"));
                return;
            }
            Executor executor = C41O.A01;
            anonymousClass416.A03(c44840L7y, executor);
            anonymousClass416.A0B(c44840L7y, executor);
            anonymousClass416.A07(c44840L7y, executor);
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
