package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes9.dex */
public final class NEY {
    public final C0M4 A00 = C271918d.A00(101383);

    public static final NEY A00() {
        return new NEY();
    }

    public void A01(List list) throws Throwable {
        Iterator it = list.iterator();
        RuntimeException runtimeException = null;
        while (it.hasNext()) {
            try {
                try {
                    ((Future) it.next()).get();
                } catch (InterruptedException e) {
                    throw AnonymousClass001.A0U(e);
                } catch (ExecutionException e2) {
                    boolean z = e2.getCause() instanceof RuntimeException;
                    Throwable cause = e2.getCause();
                    if (!z) {
                        throw AnonymousClass001.A0U(cause);
                    }
                    throw cause;
                }
            } catch (RuntimeException e3) {
                ((NFx) this.A00.get()).A01(null, e3, C0RG.A0N);
                if (runtimeException == null) {
                    runtimeException = e3;
                } else {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(runtimeException, e3);
                }
            }
        }
        if (runtimeException != null) {
            throw runtimeException;
        }
    }
}
