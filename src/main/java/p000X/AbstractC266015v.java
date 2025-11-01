package p000X;

import java.util.ConcurrentModificationException;

/* renamed from: X.15v */
/* loaded from: classes.dex */
public abstract class AbstractC266015v {
    public int A00;
    public int A01;
    public int A02 = -1;
    public final C0GK A03;

    public final void A00() {
        C0GK c0gk = this.A03;
        C0GK c0gk2 = C0GK.A00;
        if (c0gk.modCount != this.A00) {
            throw new ConcurrentModificationException();
        }
    }

    public final void A01() {
        while (true) {
            int i = this.A01;
            C0GK c0gk = this.A03;
            C0GK c0gk2 = C0GK.A00;
            if (i >= c0gk.length || c0gk.presenceArray[i] >= 0) {
                return;
            } else {
                this.A01 = i + 1;
            }
        }
    }

    public final boolean hasNext() {
        int i = this.A01;
        C0GK c0gk = this.A03;
        C0GK c0gk2 = C0GK.A00;
        return i < c0gk.length;
    }

    public AbstractC266015v(C0GK c0gk) {
        this.A03 = c0gk;
        C0GK c0gk2 = C0GK.A00;
        this.A00 = c0gk.modCount;
        A01();
    }

    public final void remove() {
        A00();
        if (this.A02 == -1) {
            throw AnonymousClass001.A0P("Call next() before removing element from the iterator.");
        }
        C0GK c0gk = this.A03;
        c0gk.A07();
        C0GK.A03(c0gk, this.A02);
        this.A02 = -1;
        this.A00 = c0gk.modCount;
    }
}
