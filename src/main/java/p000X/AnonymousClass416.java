package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: X.416 */
/* loaded from: classes3.dex */
public final class AnonymousClass416 {
    public Exception A00;
    public Object A01;
    public boolean A02;
    public final AnonymousClass417 A03;
    public final Object A04;
    public volatile boolean A05;

    public AnonymousClass416(int i) {
    }

    private final void A00() {
        if (this.A02) {
            if (!A0E()) {
                throw AnonymousClass001.A0P("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excA04 = A04();
            throw new C4ST("Complete with: ".concat(excA04 != null ? "failure" : A0F() ? "result ".concat(String.valueOf(String.valueOf(A05()))) : this.A05 ? "cancellation" : "unknown issue"), excA04);
        }
    }

    public static final void A01(AnonymousClass416 anonymousClass416) {
        synchronized (anonymousClass416.A04) {
            if (anonymousClass416.A02) {
                anonymousClass416.A03.A01(anonymousClass416);
            }
        }
    }

    public final AnonymousClass416 A02(OVS ovs, Executor executor) {
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        this.A03.A00(new L83(ovs, anonymousClass416, executor));
        A01(this);
        return anonymousClass416;
    }

    @NeverInline
    public final AnonymousClass416 A03(InterfaceC163287kC interfaceC163287kC, Executor executor) {
        this.A03.A00(new C5i1(interfaceC163287kC, executor));
        A01(this);
        return this;
    }

    public final Exception A04() {
        Exception exc;
        synchronized (this.A04) {
            exc = this.A00;
        }
        return exc;
    }

    public final Object A05() {
        Object obj;
        synchronized (this.A04) {
            boolean z = this.A02;
            if (!z) {
                C1ZW.A09(z, "Task is not yet complete");
                throw C0RU.createAndThrow();
            }
            if (this.A05) {
                throw new CancellationException("Task is already canceled.");
            }
            Exception exc = this.A00;
            if (exc != null) {
                throw new OK7(exc);
            }
            obj = this.A01;
        }
        return obj;
    }

    public final void A06() {
        synchronized (this.A04) {
            if (this.A02) {
                return;
            }
            this.A02 = true;
            this.A05 = true;
            this.A03.A01(this);
        }
    }

    public final void A07(C4Z3 c4z3, Executor executor) {
        this.A03.A00(new C41S(c4z3, executor));
        A01(this);
    }

    public final void A08(OVT ovt) {
        this.A03.A00(new C1070350y(ovt, C41O.A00));
        A01(this);
    }

    public final void A09(OVT ovt, Executor executor) {
        this.A03.A00(new C1070350y(ovt, executor));
        A01(this);
    }

    public final void A0A(OVU ovu) {
        A0B(ovu, C41O.A00);
    }

    public final void A0B(OVU ovu, Executor executor) {
        this.A03.A00(new C5L0(ovu, executor));
        A01(this);
    }

    public final void A0C(Exception exc) {
        C1ZW.A03(exc, "Exception must not be null");
        synchronized (this.A04) {
            A00();
            this.A02 = true;
            this.A00 = exc;
        }
        this.A03.A01(this);
    }

    public final void A0D(Object obj) {
        synchronized (this.A04) {
            if (this.A02) {
                A00();
            }
            this.A02 = true;
            this.A01 = obj;
        }
        this.A03.A01(this);
    }

    public final boolean A0E() {
        boolean z;
        synchronized (this.A04) {
            z = this.A02;
        }
        return z;
    }

    public final boolean A0F() {
        boolean z;
        synchronized (this.A04) {
            z = false;
            if (this.A02 && !this.A05 && this.A00 == null) {
                z = true;
            }
        }
        return z;
    }

    public final boolean A0G(Object obj) {
        synchronized (this.A04) {
            if (this.A02) {
                return false;
            }
            this.A02 = true;
            this.A01 = obj;
            this.A03.A01(this);
            return true;
        }
    }

    public AnonymousClass416() {
        this.A04 = new Object();
        this.A03 = new AnonymousClass417();
    }
}
