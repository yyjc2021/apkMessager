package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractMapBasedMultiset;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class RXJ implements Iterator {
    public int A00;
    public int A01;
    public int A02;
    public final /* synthetic */ AbstractMapBasedMultiset A03;

    public RXJ(final AbstractMapBasedMultiset this$0) {
        this.A03 = this$0;
        C1284763i c1284763i = this$0.A01;
        this.A00 = c1284763i.A03();
        this.A02 = -1;
        this.A01 = c1284763i.A00;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.A03.A01.A00 == this.A01) {
            return this.A00 >= 0;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object c1284863m;
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        int i = this.A00;
        if (this instanceof PNW) {
            C1284763i c1284763i = ((PNW) this).A00.A01;
            Preconditions.checkElementIndex(i, c1284763i.A01);
            c1284863m = new C1284863m(c1284763i, i);
        } else {
            C1284763i c1284763i2 = ((PNV) this).A00.A01;
            Preconditions.checkElementIndex(i, c1284763i2.A01);
            c1284863m = c1284763i2.A05[i];
        }
        int i2 = this.A00;
        this.A02 = i2;
        this.A00 = this.A03.A01.A04(i2);
        return c1284863m;
    }

    @Override // java.util.Iterator
    public void remove() {
        AbstractMapBasedMultiset abstractMapBasedMultiset = this.A03;
        if (abstractMapBasedMultiset.A01.A00 != this.A01) {
            throw new ConcurrentModificationException();
        }
        Preconditions.checkState(AbstractC93754aD.A1U(this.A02, -1), "no calls to next() since the last call to remove()");
        long j = abstractMapBasedMultiset.A00;
        C1284763i c1284763i = abstractMapBasedMultiset.A01;
        int i = this.A02;
        abstractMapBasedMultiset.A00 = j - C1284763i.A00(c1284763i, c1284763i.A05[i], (int) (c1284763i.A04[i] >>> 32));
        C1284763i c1284763i2 = abstractMapBasedMultiset.A01;
        this.A00 = c1284763i2.A05(this.A00, this.A02);
        this.A02 = -1;
        this.A01 = c1284763i2.A00;
    }
}
