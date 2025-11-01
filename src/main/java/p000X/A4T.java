package p000X;

import java.io.File;

/* loaded from: classes5.dex */
public final class A4T {
    public C10070Od A00;
    public C15130ej A01;
    public final C0M4 A04 = C271818c.A00(131136);
    public final C0M4 A02 = C271818c.A00(66335);
    public final C0M4 A03 = C271918d.A00(132863);

    public static File A00(A4T a4t) {
        return new File(((C46H) a4t.A04.get()).AZS(818073748), "main_process");
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.A4T) */
    public static synchronized void A01(A4T a4t) {
        synchronized (a4t) {
            A00(a4t).delete();
        }
    }
}
