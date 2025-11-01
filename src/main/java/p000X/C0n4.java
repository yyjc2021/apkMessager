package p000X;

import java.io.Writer;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0n4, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0n4 {
    public C0n4 A00;
    public AnonymousClass067 A01;
    public InterfaceC09200Jj A02;
    public C0JM A03;
    public boolean A05;
    public final AtomicInteger A06 = new AtomicInteger(0);
    public boolean A04 = false;

    public abstract void A05();

    public abstract void A06();

    public abstract void A07();

    public abstract void A08();

    private void A01() {
        if (this.A06.get() != 0) {
            throw AnonymousClass001.A0P("Releasing object with non-zero refCount.");
        }
        A08();
        if (this.A01 != null) {
            A06();
        }
        A05();
        this.A05 = false;
        this.A04 = false;
        this.A02 = null;
        this.A00 = null;
        this.A03 = null;
        if (this.A01 != null) {
            A07();
        }
    }

    public void A02() {
        int iDecrementAndGet = this.A06.decrementAndGet();
        if (iDecrementAndGet != 1) {
            if (iDecrementAndGet < 0) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("release() has been called with refCount < 0. Ref count: ", iDecrementAndGet));
            }
            C0n4 c0n4 = this.A00;
            if (c0n4 != null) {
                throw AnonymousClass001.A0P(AnonymousClass001.A0Z(c0n4, "Trying to release, when added to ", AnonymousClass001.A0k()));
            }
            A01();
        }
    }

    public void A03() {
        if (this.A04) {
            throw AnonymousClass001.A0P("Attempting to re-attach a detached ParamsCollection");
        }
        C0n4 c0n4 = this.A00;
        if (c0n4 != null) {
            throw AnonymousClass001.A0P(AnonymousClass001.A0Z(c0n4, "Already added to ", AnonymousClass001.A0k()));
        }
    }

    public void A04() {
        int iDecrementAndGet = this.A06.decrementAndGet();
        if (iDecrementAndGet == 1) {
            this.A04 = true;
            this.A00 = null;
            this.A03 = null;
        } else {
            if (iDecrementAndGet < 0) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("releaseFromParent() has been called with refCount < 0. Ref count: ", iDecrementAndGet));
            }
            A01();
        }
    }

    public void A09(AnonymousClass067 anonymousClass067) {
        int iIncrementAndGet = this.A06.incrementAndGet();
        if (iIncrementAndGet != 1) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("Acquired object with non-zero initial refCount current = ", iIncrementAndGet));
        }
        this.A01 = anonymousClass067;
        if (this.A05) {
            throw AnonymousClass001.A0P("Internal bug, expected object to be immutable");
        }
        this.A05 = true;
    }

    public void A0B(Writer writer) {
        InterfaceC09200Jj interfaceC09200Jj = this.A02;
        if (interfaceC09200Jj == null) {
            throw AnonymousClass001.A0J("No encoder set, please call setEncoder() first!");
        }
        interfaceC09200Jj.AQq(this, writer);
    }

    public void A0A(InterfaceC09200Jj interfaceC09200Jj) {
        this.A02 = interfaceC09200Jj;
    }
}
