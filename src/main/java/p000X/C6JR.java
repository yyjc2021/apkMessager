package p000X;

/* renamed from: X.6JR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6JR {
    public boolean A00;
    public final InterfaceC111315Jt A01;

    public C6JR(InterfaceC111315Jt interfaceC111315Jt) {
        this.A01 = interfaceC111315Jt;
    }

    public synchronized void A00() {
        while (!this.A00) {
            wait();
        }
    }

    public synchronized void A01() {
        boolean z = false;
        while (!this.A00) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            AnonymousClass001.A16();
        }
    }

    public synchronized void A02() {
        this.A00 = false;
    }

    public synchronized boolean A03() {
        if (this.A00) {
            return false;
        }
        this.A00 = true;
        notifyAll();
        return true;
    }

    public C6JR() {
        this(InterfaceC111315Jt.A00);
    }
}
