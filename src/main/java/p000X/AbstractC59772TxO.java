package p000X;

import java.util.ListIterator;

/* renamed from: X.TxO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59772TxO implements ListIterator, C0SI {
    public int A00;
    public int A01;

    @Override // java.util.ListIterator
    public void add(Object obj) {
        if (!(this instanceof U5G)) {
            throw AnonymousClass002.A0B();
        }
        U5G u5g = (U5G) this;
        U5G.A00(u5g);
        u5g.A02.add(((AbstractC59772TxO) u5g).A00, obj);
        ((AbstractC59772TxO) u5g).A00++;
        C59926Tzz c59926Tzz = u5g.A02;
        ((AbstractC59772TxO) u5g).A01 = c59926Tzz.size();
        u5g.A00 = c59926Tzz.A0P();
        u5g.A01 = -1;
        U5G.A01(u5g);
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
        U5F u5f;
        Object[] objArr;
        int i;
        int i2;
        U5E u5e;
        U5E u5e2;
        if (this instanceof U5C) {
            U5C u5c = (U5C) this;
            if (!u5c.hasNext()) {
                throw AnonymousClass001.A14();
            }
            Object[] objArr2 = u5c.A00;
            int i3 = ((AbstractC59772TxO) u5c).A00;
            ((AbstractC59772TxO) u5c).A00 = i3 + 1;
            return objArr2[i3];
        }
        if (this instanceof U5F) {
            U5F u5f2 = (U5F) this;
            if (!u5f2.hasNext()) {
                throw AnonymousClass001.A14();
            }
            int i4 = ((AbstractC59772TxO) u5f2).A00 & 31;
            Object obj = u5f2.A02[u5f2.A00 - 1];
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
            Object obj2 = ((Object[]) obj)[i4];
            int i5 = ((AbstractC59772TxO) u5f2).A00 + 1;
            ((AbstractC59772TxO) u5f2).A00 = i5;
            if (i5 == ((AbstractC59772TxO) u5f2).A01) {
                u5f2.A01 = true;
            } else {
                int i6 = 0;
                while (((i5 >> i6) & 31) == 0) {
                    i6 += 5;
                }
                if (i6 > 0) {
                    U5F.A00(u5f2, i5, ((u5f2.A00 - 1) - (i6 / 5)) + 1);
                    return obj2;
                }
            }
            return obj2;
        }
        if (this instanceof U5D) {
            U5D u5d = (U5D) this;
            if (!u5d.hasNext()) {
                throw AnonymousClass001.A14();
            }
            ((AbstractC59772TxO) u5d).A00++;
            return u5d.A00;
        }
        if (this instanceof U5G) {
            U5G u5g = (U5G) this;
            U5G.A00(u5g);
            if (!u5g.hasNext()) {
                throw AnonymousClass001.A14();
            }
            i = ((AbstractC59772TxO) u5g).A00;
            u5g.A01 = i;
            u5f = u5g.A03;
            if (u5f == null) {
                objArr = u5g.A02.A05;
                ((AbstractC59772TxO) u5g).A00 = i + 1;
            } else {
                if (u5f.hasNext()) {
                    i2 = i + 1;
                    u5e2 = u5g;
                    ((AbstractC59772TxO) u5e2).A00 = i2;
                    return u5f.next();
                }
                objArr = u5g.A02.A05;
                u5e = u5g;
                ((AbstractC59772TxO) u5e).A00 = i + 1;
                i -= ((AbstractC59772TxO) u5f).A01;
            }
        } else {
            U5E u5e3 = (U5E) this;
            if (!u5e3.hasNext()) {
                throw AnonymousClass001.A14();
            }
            u5f = u5e3.A00;
            if (u5f.hasNext()) {
                i2 = ((AbstractC59772TxO) u5e3).A00 + 1;
                u5e2 = u5e3;
                ((AbstractC59772TxO) u5e2).A00 = i2;
                return u5f.next();
            }
            objArr = u5e3.A01;
            i = ((AbstractC59772TxO) u5e3).A00;
            u5e = u5e3;
            ((AbstractC59772TxO) u5e).A00 = i + 1;
            i -= ((AbstractC59772TxO) u5f).A01;
        }
        return objArr[i];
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
        if (!(this instanceof U5G)) {
            throw AnonymousClass002.A0B();
        }
        U5G u5g = (U5G) this;
        U5G.A00(u5g);
        int i = u5g.A01;
        if (i == -1) {
            throw new IllegalStateException();
        }
        u5g.A02.remove(i);
        int i2 = u5g.A01;
        if (i2 < ((AbstractC59772TxO) u5g).A00) {
            ((AbstractC59772TxO) u5g).A00 = i2;
        }
        C59926Tzz c59926Tzz = u5g.A02;
        ((AbstractC59772TxO) u5g).A01 = c59926Tzz.size();
        u5g.A00 = c59926Tzz.A0P();
        u5g.A01 = -1;
        U5G.A01(u5g);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        if (!(this instanceof U5G)) {
            throw AnonymousClass002.A0B();
        }
        U5G u5g = (U5G) this;
        U5G.A00(u5g);
        int i = u5g.A01;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C59926Tzz c59926Tzz = u5g.A02;
        c59926Tzz.set(i, obj);
        u5g.A00 = c59926Tzz.A0P();
        U5G.A01(u5g);
    }
}
