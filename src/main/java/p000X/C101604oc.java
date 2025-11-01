package p000X;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.4oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101604oc implements Iterator {
    public Deque A00;
    public Iterator A01;
    public Iterator A02;
    public Iterator A03;

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        r0 = null;
     */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.A01;
            if (it2 == null) {
                Preconditions.checkNotNull(it2);
                throw C0RU.createAndThrow();
            }
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.A02;
                if (it3 != null && it3.hasNext()) {
                    it = this.A02;
                    break;
                }
                Deque deque = this.A00;
                if (deque == null || deque.isEmpty()) {
                    break;
                }
                this.A02 = (Iterator) this.A00.removeFirst();
            }
            this.A02 = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.A01 = it4;
            if (it4 instanceof C101604oc) {
                C101604oc c101604oc = (C101604oc) it4;
                this.A01 = c101604oc.A01;
                Deque arrayDeque = this.A00;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.A00 = arrayDeque;
                }
                arrayDeque.addFirst(this.A02);
                if (c101604oc.A00 != null) {
                    while (!c101604oc.A00.isEmpty()) {
                        this.A00.addFirst(c101604oc.A00.removeLast());
                    }
                }
                this.A02 = c101604oc.A02;
            }
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Iterator it = this.A01;
        this.A03 = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        Iterator it = this.A03;
        if (it == null) {
            throw AnonymousClass001.A0P(AbstractC50862Ofx.A00(0));
        }
        it.remove();
        this.A03 = null;
    }
}
