package p000X;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.2ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63392ts extends AbstractC63382tr implements Closeable, AutoCloseable {
    public static final C42531tr A00 = new C0LU() { // from class: X.1tr
        {
            C42521tq c42521tq = AbstractC63382tr.Key;
            new C62822sq(1);
        }
    };

    public Executor A00() {
        return this instanceof C42511tp ? ((C42511tp) this).A00 : ((C43051um) this).A00;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ExecutorService executorService;
        if (this instanceof C42511tp) {
            throw AnonymousClass001.A0q("Dispatchers.Default cannot be closed");
        }
        Executor executor = ((C43051um) this).A00;
        if (!(executor instanceof ExecutorService) || (executorService = (ExecutorService) executor) == null) {
            return;
        }
        executorService.shutdown();
    }
}
