package p000X;

import java.util.Iterator;

/* loaded from: classes11.dex */
public abstract class Tx9 implements Iterator, C0SI {
    public int A00;
    public int A01;
    public Object[] A02 = TW8.A04.A02;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01 < this.A00;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
