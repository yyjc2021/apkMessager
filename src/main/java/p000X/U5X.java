package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class U5X extends Tx8 implements Iterator, C0SI {
    public int A00;
    public Object A01;
    public U05 A02;
    public boolean A03;

    @Override // p000X.Tx8, java.util.Iterator
    public Object next() {
        if (this.A02.A02.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        Object next = super.next();
        this.A01 = next;
        this.A03 = true;
        return next;
    }
}
