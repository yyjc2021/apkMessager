package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;

/* loaded from: classes9.dex */
public abstract class Ma7 {
    @NeverInline
    public static final void A00(Throwable th) {
        C24750yX.A0G(th, 0);
        if ((th instanceof VirtualMachineError) || (th instanceof ThreadDeath) || (th instanceof InterruptedException) || (th instanceof LinkageError) || !(!(th instanceof CancellationException))) {
            throw th;
        }
    }
}
