package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.5Km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC111445Km {
    public static final void A00(Throwable th, C4CZ c4cz) {
        CancellationException cancellationException = null;
        if (th != null && (!(th instanceof CancellationException) || (cancellationException = (CancellationException) th) == null)) {
            cancellationException = new CancellationException("Channel was consumed, consumer had failed");
            cancellationException.initCause(th);
        }
        c4cz.ADv(cancellationException);
    }
}
