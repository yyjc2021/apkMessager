package p000X;

import com.google.common.base.Throwables;
import com.google.common.p123io.Closeables;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;

/* renamed from: X.4oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101574oZ implements Closeable {
    public static final C101584oa A03 = new Object() { // from class: X.4oa
    };
    public Throwable A00;
    public final C101584oa A01;
    public final Deque A02 = new ArrayDeque(4);

    public C101574oZ(C101584oa suppressor) {
        this.A01 = suppressor;
    }

    public void A00(Closeable closeable) {
        if (closeable != null) {
            this.A02.addFirst(closeable);
        }
    }

    public void A01(Throwable e) throws Throwable {
        this.A00 = e;
        Throwables.throwIfInstanceOf(e, IOException.class);
        Throwables.throwIfUnchecked(e);
        throw AnonymousClass001.A0U(e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Throwable th = this.A00;
        while (true) {
            Deque deque = this.A02;
            if (deque.isEmpty()) {
                break;
            }
            Closeable closeable = (Closeable) deque.removeFirst();
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else if (th != th2) {
                    try {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    } catch (Throwable unused) {
                        Closeables.A00.log(Level.WARNING, AnonymousClass001.A0Z(closeable, "Suppressing exception thrown when closing ", AnonymousClass001.A0k()), th2);
                    }
                }
            }
        }
        if (this.A00 != null || th == null) {
            return;
        }
        Throwables.throwIfInstanceOf(th, IOException.class);
        Throwables.throwIfUnchecked(th);
        throw new AssertionError(th);
    }
}
