package p000X;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.09U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C09U implements Iterator, C0SI {
    public int A00;
    public final Object[] A01;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A01.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.A01;
            int i = this.A00;
            this.A00 = i + 1;
            return objArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.A00--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public C09U(Object[] objArr) {
        this.A01 = objArr;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
