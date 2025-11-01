package p000X;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5MT, reason: invalid class name */
/* loaded from: classes4.dex */
public class C5MT {
    public static final C5MT A03 = new C5MT() { // from class: X.5MU
    };
    public long A00;
    public long A01;
    public boolean A02;

    public long A00() {
        if (this.A02) {
            return this.A01;
        }
        throw AnonymousClass001.A0P("No deadline");
    }

    public C5MT A01() {
        this.A02 = false;
        return this;
    }

    public C5MT A02() {
        this.A00 = 0L;
        return this;
    }

    public C5MT A03(long j) {
        if (!(this instanceof C5MU)) {
            this.A02 = true;
            this.A01 = j;
        }
        return this;
    }

    public C5MT A04(TimeUnit timeUnit, long j) {
        if (!(this instanceof C5MU)) {
            if (j < 0) {
                throw AbstractC93754aD.A0k("timeout < 0: ", j);
            }
            this.A00 = timeUnit.toNanos(j);
        }
        return this;
    }

    public void A05() throws InterruptedIOException {
        if (Thread.interrupted()) {
            AnonymousClass001.A16();
            throw new InterruptedIOException("interrupted");
        }
        if (this.A02 && this.A01 - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public boolean A06() {
        return this.A02;
    }
}
