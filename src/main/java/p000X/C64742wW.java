package p000X;

import java.io.Closeable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.2wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64742wW implements Closeable {
    public boolean A00;
    public boolean A01;
    public final Object A02 = AnonymousClass001.A0S();
    public final List A03 = AnonymousClass001.A0t();
    public final ScheduledExecutorService A04 = C53812aV.A03.A02;

    public boolean A00() {
        boolean z;
        synchronized (this.A02) {
            if (this.A01) {
                throw AnonymousClass001.A0P("Object already closed");
            }
            z = this.A00;
        }
        return z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.A02) {
            if (!this.A01) {
                List list = this.A03;
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    it.next();
                    throw AnonymousClass001.A0R("close");
                }
                list.clear();
                this.A01 = true;
            }
        }
    }

    public String toString() {
        return String.format(Locale.US, "%s@%s[cancellationRequested=%s]", AnonymousClass001.A0Y(this), Integer.toHexString(hashCode()), Boolean.toString(A00()));
    }
}
