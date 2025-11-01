package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.LinkedListMultimap;
import java.util.ListIterator;

/* renamed from: X.RXc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55015RXc implements ListIterator {
    public int A00;
    public PNZ A01;
    public PNZ A02;
    public PNZ A03;
    public final Object A04;
    public final /* synthetic */ LinkedListMultimap A05;

    public C55015RXc(final LinkedListMultimap this$0, Object key) {
        this.A05 = this$0;
        this.A04 = key;
        C52557PpQ c52557PpQ = (C52557PpQ) this$0.A04.get(key);
        this.A02 = c52557PpQ == null ? null : c52557PpQ.A01;
    }

    @Override // java.util.ListIterator
    public void add(Object value) {
        this.A03 = LinkedListMultimap.A00(this.A02, this.A05, this.A04, value);
        this.A00++;
        this.A01 = null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.A02 != null;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.A03 != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        PNZ pnz = this.A02;
        if (pnz == null) {
            throw AnonymousClass001.A14();
        }
        this.A01 = pnz;
        this.A03 = pnz;
        this.A02 = pnz.A01;
        this.A00++;
        return pnz.A05;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.A00;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        PNZ pnz = this.A03;
        if (pnz == null) {
            throw AnonymousClass001.A14();
        }
        this.A01 = pnz;
        this.A02 = pnz;
        this.A03 = pnz.A03;
        this.A00--;
        return pnz.A05;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.A00 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        Preconditions.checkState(AnonymousClass001.A1S(this.A01), "no calls to next() since the last call to remove()");
        PNZ pnz = this.A01;
        if (pnz != this.A02) {
            this.A03 = pnz.A03;
            this.A00--;
        } else {
            this.A02 = pnz.A01;
        }
        LinkedListMultimap.A01(pnz, this.A05);
        this.A01 = null;
    }

    @Override // java.util.ListIterator
    public void set(Object value) {
        PNZ pnz = this.A01;
        Preconditions.checkState(AnonymousClass001.A1S(pnz));
        pnz.A05 = value;
    }

    public C55015RXc(final LinkedListMultimap this$0, Object key, int index) {
        int i;
        PNZ pnz;
        PNZ pnz2;
        this.A05 = this$0;
        C52557PpQ c52557PpQ = (C52557PpQ) this$0.A04.get(key);
        if (c52557PpQ == null) {
            i = 0;
        } else {
            i = c52557PpQ.A00;
        }
        Preconditions.checkPositionIndex(index, i);
        if (index >= i / 2) {
            if (c52557PpQ == null) {
                pnz2 = null;
            } else {
                pnz2 = c52557PpQ.A02;
            }
            this.A03 = pnz2;
            this.A00 = i;
            while (true) {
                int i2 = index + 1;
                if (index >= i) {
                    break;
                }
                previous();
                index = i2;
            }
        } else {
            if (c52557PpQ == null) {
                pnz = null;
            } else {
                pnz = c52557PpQ.A01;
            }
            this.A02 = pnz;
            while (true) {
                int i3 = index - 1;
                if (index <= 0) {
                    break;
                }
                next();
                index = i3;
            }
        }
        this.A04 = key;
        this.A01 = null;
    }
}
