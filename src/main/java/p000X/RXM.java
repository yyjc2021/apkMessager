package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.LinkedListMultimap;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes10.dex */
public final class RXM implements Iterator {
    public int A00;
    public PNZ A01;
    public PNZ A02;
    public final Set A03;
    public final /* synthetic */ LinkedListMultimap A04;

    public RXM(final LinkedListMultimap this$0) {
        this.A04 = this$0;
        this.A03 = new HashSet(AnonymousClass272.A00(this$0.keySet().size()));
        this.A02 = this$0.A02;
        this.A00 = this$0.A00;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.A04.A00 == this.A00) {
            return this.A02 != null;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public Object next() {
        PNZ pnz;
        if (this.A04.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        PNZ pnz2 = this.A02;
        if (pnz2 == null) {
            throw AnonymousClass001.A14();
        }
        this.A01 = pnz2;
        Set set = this.A03;
        set.add(pnz2.A04);
        do {
            pnz = this.A02.A00;
            this.A02 = pnz;
            if (pnz == null) {
                break;
            }
        } while (!set.add(pnz.A04));
        return this.A01.A04;
    }

    @Override // java.util.Iterator
    public void remove() {
        LinkedListMultimap linkedListMultimap = this.A04;
        if (linkedListMultimap.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        Preconditions.checkState(AnonymousClass001.A1S(this.A01), "no calls to next() since the last call to remove()");
        AbstractC29311Iu.A03(new C55015RXc(linkedListMultimap, this.A01.A04));
        this.A01 = null;
        this.A00 = linkedListMultimap.A00;
    }
}
