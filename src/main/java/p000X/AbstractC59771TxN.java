package p000X;

import java.util.ListIterator;

/* renamed from: X.TxN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59771TxN implements ListIterator, C0SI {
    public int A00;
    public int A01;

    @Override // java.util.ListIterator
    public void add(Object obj) {
        if (!(this instanceof C56404S4y)) {
            throw AnonymousClass002.A0B();
        }
        C56404S4y c56404S4y = (C56404S4y) this;
        C56404S4y.A00(c56404S4y);
        c56404S4y.A02.add(((AbstractC59771TxN) c56404S4y).A00, obj);
        ((AbstractC59771TxN) c56404S4y).A00++;
        C59925Tzy c59925Tzy = c56404S4y.A02;
        ((AbstractC59771TxN) c56404S4y).A01 = c59925Tzy.size();
        c56404S4y.A00 = c59925Tzy.A0P();
        c56404S4y.A01 = -1;
        C56404S4y.A01(c56404S4y);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A01;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.A00 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        C56403S4x c56403S4x;
        Object[] objArr;
        int i;
        C56402S4w c56402S4w;
        if (this instanceof C56403S4x) {
            C56403S4x c56403S4x2 = (C56403S4x) this;
            if (!c56403S4x2.hasNext()) {
                throw AnonymousClass001.A14();
            }
            int i2 = ((AbstractC59771TxN) c56403S4x2).A00 & 31;
            Object obj = c56403S4x2.A02[c56403S4x2.A00 - 1];
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
            Object obj2 = ((Object[]) obj)[i2];
            int i3 = ((AbstractC59771TxN) c56403S4x2).A00 + 1;
            ((AbstractC59771TxN) c56403S4x2).A00 = i3;
            if (i3 == ((AbstractC59771TxN) c56403S4x2).A01) {
                c56403S4x2.A01 = true;
            } else {
                int i4 = 0;
                while (((i3 >> i4) & 31) == 0) {
                    i4 += 5;
                }
                if (i4 > 0) {
                    C56403S4x.A00(c56403S4x2, i3, ((c56403S4x2.A00 - 1) - (i4 / 5)) + 1);
                    return obj2;
                }
            }
            return obj2;
        }
        if (this instanceof C56401S4v) {
            C56401S4v c56401S4v = (C56401S4v) this;
            if (!c56401S4v.hasNext()) {
                throw AnonymousClass001.A14();
            }
            ((AbstractC59771TxN) c56401S4v).A00++;
            return c56401S4v.A00;
        }
        if (this instanceof C56404S4y) {
            C56404S4y c56404S4y = (C56404S4y) this;
            C56404S4y.A00(c56404S4y);
            if (!c56404S4y.hasNext()) {
                throw AnonymousClass001.A14();
            }
            i = ((AbstractC59771TxN) c56404S4y).A00;
            c56404S4y.A01 = i;
            c56403S4x = c56404S4y.A03;
            if (c56403S4x == null) {
                Object[] objArr2 = c56404S4y.A02.A04;
                ((AbstractC59771TxN) c56404S4y).A00 = i + 1;
                return objArr2[i];
            }
            if (c56403S4x.hasNext()) {
                ((AbstractC59771TxN) c56404S4y).A00 = i + 1;
                return c56403S4x.next();
            }
            objArr = c56404S4y.A02.A04;
            c56402S4w = c56404S4y;
        } else {
            if (!(this instanceof C56402S4w)) {
                C56400S4u c56400S4u = (C56400S4u) this;
                if (!c56400S4u.hasNext()) {
                    throw AnonymousClass001.A14();
                }
                Object[] objArr3 = c56400S4u.A00;
                int i5 = ((AbstractC59771TxN) c56400S4u).A00;
                ((AbstractC59771TxN) c56400S4u).A00 = i5 + 1;
                return objArr3[i5];
            }
            C56402S4w c56402S4w2 = (C56402S4w) this;
            if (!c56402S4w2.hasNext()) {
                throw AnonymousClass001.A14();
            }
            c56403S4x = c56402S4w2.A00;
            if (c56403S4x.hasNext()) {
                ((AbstractC59771TxN) c56402S4w2).A00++;
                return c56403S4x.next();
            }
            objArr = c56402S4w2.A01;
            i = ((AbstractC59771TxN) c56402S4w2).A00;
            c56402S4w = c56402S4w2;
        }
        ((AbstractC59771TxN) c56402S4w).A00 = i + 1;
        return objArr[i - ((AbstractC59771TxN) c56403S4x).A01];
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.A00;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.A00 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        if (!(this instanceof C56404S4y)) {
            throw AnonymousClass002.A0B();
        }
        C56404S4y c56404S4y = (C56404S4y) this;
        C56404S4y.A00(c56404S4y);
        int i = c56404S4y.A01;
        if (i == -1) {
            throw new IllegalStateException();
        }
        c56404S4y.A02.remove(i);
        int i2 = c56404S4y.A01;
        if (i2 < ((AbstractC59771TxN) c56404S4y).A00) {
            ((AbstractC59771TxN) c56404S4y).A00 = i2;
        }
        C59925Tzy c59925Tzy = c56404S4y.A02;
        ((AbstractC59771TxN) c56404S4y).A01 = c59925Tzy.size();
        c56404S4y.A00 = c59925Tzy.A0P();
        c56404S4y.A01 = -1;
        C56404S4y.A01(c56404S4y);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        if (!(this instanceof C56404S4y)) {
            throw AnonymousClass002.A0B();
        }
        C56404S4y c56404S4y = (C56404S4y) this;
        C56404S4y.A00(c56404S4y);
        int i = c56404S4y.A01;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C59925Tzy c59925Tzy = c56404S4y.A02;
        c59925Tzy.set(i, obj);
        c56404S4y.A00 = c59925Tzy.A0P();
        C56404S4y.A01(c56404S4y);
    }
}
