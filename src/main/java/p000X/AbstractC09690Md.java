package p000X;

import java.util.Iterator;

/* renamed from: X.0Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09690Md implements Iterator, C0SI {
    public int A00;
    public int A01;
    public boolean A02;

    public abstract Object A00(int i);

    public abstract void A01(int i);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01 < this.A00;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.A02) {
            throw AnonymousClass001.A0P("Call next() before removing an element.");
        }
        int i = this.A01 - 1;
        this.A01 = i;
        A01(i);
        this.A00--;
        this.A02 = false;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        Object objA00 = A00(this.A01);
        this.A01++;
        this.A02 = true;
        return objA00;
    }
}
