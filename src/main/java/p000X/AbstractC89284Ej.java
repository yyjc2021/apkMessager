package p000X;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* renamed from: X.4Ej */
/* loaded from: classes3.dex */
public abstract class AbstractC89284Ej extends C4H6 {
    public static final C3CS A00;
    public static final C28161Cw A01 = new C28161Cw(AbstractC89284Ej.class);
    public volatile int remaining;
    public volatile Set seenExceptions;

    static {
        C3CS c679337u;
        Throwable th = null;
        try {
            c679337u = new C1RD(AtomicIntegerFieldUpdater.newUpdater(AbstractC89284Ej.class, "remaining"), AtomicReferenceFieldUpdater.newUpdater(AbstractC89284Ej.class, Set.class, "seenExceptions"));
        } catch (Throwable th2) {
            th = th2;
            c679337u = new C679337u();
        }
        A00 = c679337u;
        if (th != null) {
            A01.A00().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
