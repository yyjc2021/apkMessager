package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5R8 */
/* loaded from: classes4.dex */
public final class C5R8 {
    public String A02 = null;
    public int A01 = 0;
    public int A00 = 0;
    public AtomicBoolean A03 = new AtomicBoolean(true);
    public volatile boolean A06 = true;
    public volatile boolean A05 = false;
    public final C105114wV A04 = (C105114wV) C272118f.A01(49466);

    public synchronized void A00() {
        if (C18N.A1X(C1CO.A08(), 36316345080163374L)) {
            this.A06 = true;
            AtomicBoolean atomicBoolean = this.A03;
            synchronized (atomicBoolean) {
                atomicBoolean.notifyAll();
            }
        }
    }

    public void A01(int i, int i2) {
        if (this.A02 != null) {
            if (!this.A05) {
                this.A04.A02(this.A02, null, i, i2, 0);
            }
            if (i2 == 84 || i2 == 85) {
                A02(null);
                this.A05 = false;
            }
        }
    }

    public synchronized void A02(String str) {
        this.A02 = str;
        if (C18N.A1X(C1CO.A08(), 36316345080163374L)) {
            AtomicBoolean atomicBoolean = this.A03;
            synchronized (atomicBoolean) {
                atomicBoolean.notifyAll();
            }
            this.A06 = true;
        }
        this.A01 = 0;
        this.A00 = 0;
    }
}
