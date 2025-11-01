package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.42L */
/* loaded from: classes3.dex */
public abstract class C42L {
    public int A00;
    public Object A01;
    public final Object A02;
    public final /* synthetic */ C40X A03;

    public C42L(C40X c40x, Object obj) {
        this.A03 = c40x;
        this.A02 = obj;
    }

    public String A00() {
        return "InProcessBatchLock";
    }

    public void A01() {
    }

    public void A02() {
        C42M c42m = (C42M) this;
        synchronized (c42m) {
            c42m.A00 = true;
        }
    }

    public void A03() {
    }

    public void A04() {
    }

    public void A05() {
        C40X c40x = this.A03;
        synchronized (c40x) {
            int i = this.A00 - 1;
            this.A00 = i;
            if (i < 0) {
                throw AnonymousClass001.A0P("Unbalance calls to acquire/release");
            }
            if (i == 0) {
                A03();
                c40x.A00.remove(this.A02);
            }
        }
    }

    public synchronized void A06(Object obj) {
        A07(obj);
        try {
            A04();
        } finally {
            this.A01 = null;
            notifyAll();
        }
    }

    public final synchronized void A07(Object obj) {
        if (this.A01 != obj) {
            throw new IllegalMonitorStateException("Lock is not held by the provided owner");
        }
    }

    public boolean A08() {
        return true;
    }

    public boolean A09() {
        boolean z;
        C42M c42m = (C42M) this;
        synchronized (c42m) {
            z = c42m.A00;
        }
        return z;
    }

    public final synchronized boolean A0A(Object obj) {
        if (this.A01 == obj) {
            throw AnonymousClass001.A0P("Trying to re-enter the lock");
        }
        if (A09() || this.A01 != null) {
            return false;
        }
        boolean zA08 = A08();
        if (zA08) {
            this.A01 = obj;
        }
        return zA08;
    }

    public synchronized String toString() {
        StringBuilder sbA0k;
        Object obj = this.A01;
        String string = obj != null ? obj.toString() : StrictModeDI.empty;
        sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[key=");
        sbA0k.append(this.A02);
        sbA0k.append(",refCount=");
        sbA0k.append(this.A00);
        sbA0k.append(",lockOwner=");
        sbA0k.append(string);
        sbA0k.append(",isDeleted=");
        sbA0k.append(A09());
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
