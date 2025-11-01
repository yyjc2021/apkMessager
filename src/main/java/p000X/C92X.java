package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.92X */
/* loaded from: classes5.dex */
public final class C92X {
    public AnonymousClass469 A00;
    public Executor A01;
    public Executor A02;
    public final C273418w A03 = AbstractC165607oQ.A0J();

    public static final void A00(C92X c92x) {
        if (c92x.A00 == null || c92x.A02 == null || c92x.A01 == null) {
            synchronized (c92x) {
                if (c92x.A00 == null || c92x.A02 == null || c92x.A01 == null) {
                    AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16406);
                    c92x.A00 = anonymousClass469;
                    c92x.A02 = anonymousClass469;
                    c92x.A01 = C273418w.A0E(c92x.A03);
                }
            }
        }
    }
}
