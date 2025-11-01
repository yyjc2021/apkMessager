package p000X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.1JJ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1JJ {
    public static C1JK A00;

    public static C1JK A00(ExecutorService executorService) {
        C1JK c1jk = A00;
        if (c1jk == null) {
            c1jk = new C1JK();
            A00 = c1jk;
        }
        if (executorService != null) {
            synchronized (c1jk) {
                c1jk.A01 = executorService;
            }
        }
        return A00;
    }
}
