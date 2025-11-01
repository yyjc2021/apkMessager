package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class CZX {
    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public static final CP7 A00(Throwable th) {
        C23220AzE c23220AzE;
        C24750yX.A0G(th, 0);
        if (th instanceof CancellationException) {
            CancellationException cancellationException = (CancellationException) th;
            C24750yX.A0G(cancellationException, 1);
            C23219AzD c23219AzD = new C23219AzD();
            c23219AzD.A00 = cancellationException;
            c23220AzE = c23219AzD;
        } else {
            C23220AzE c23220AzE2 = new C23220AzE();
            c23220AzE2.A00 = th;
            c23220AzE = c23220AzE2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23220AzE;
    }
}
