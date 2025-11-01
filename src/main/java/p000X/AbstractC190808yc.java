package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.8yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC190808yc implements Iterator {
    public int A00;
    public C179848cr A01 = null;
    public C179848cr A02;
    public final /* synthetic */ C179838cq A03;

    public AbstractC190808yc(C179838cq c179838cq) {
        this.A03 = c179838cq;
        this.A02 = c179838cq.header.A02;
        this.A00 = c179838cq.modCount;
    }

    public final C179848cr A00() {
        C179848cr c179848cr = this.A02;
        C179838cq c179838cq = this.A03;
        if (c179848cr == c179838cq.header) {
            throw new NoSuchElementException();
        }
        if (c179838cq.modCount != this.A00) {
            throw new ConcurrentModificationException();
        }
        this.A02 = c179848cr.A02;
        this.A01 = c179848cr;
        return c179848cr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A02 != this.A03.header;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C179848cr c179848cr = this.A01;
        if (c179848cr == null) {
            throw new IllegalStateException();
        }
        C179838cq c179838cq = this.A03;
        c179838cq.A05(c179848cr, true);
        this.A01 = null;
        this.A00 = c179838cq.modCount;
    }
}
