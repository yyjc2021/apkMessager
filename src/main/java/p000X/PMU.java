package p000X;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class PMU extends RXP implements ListIterator {
    public final /* synthetic */ PMW A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PMU(PMW pmw) {
        super(pmw);
        this.A00 = pmw;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        PMW pmw = this.A00;
        boolean zIsEmpty = pmw.isEmpty();
        A00();
        ((ListIterator) this.A01).add(obj);
        pmw.A00.A00++;
        if (zIsEmpty) {
            pmw.A00();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        A00();
        return ((ListIterator) this.A01).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        A00();
        return ((ListIterator) this.A01).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        A00();
        return ((ListIterator) this.A01).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        A00();
        return ((ListIterator) this.A01).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        A00();
        ((ListIterator) this.A01).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PMU(PMW pmw, int i) {
        super(pmw, ((List) ((AbstractC55212Rcc) pmw).A00).listIterator(i));
        this.A00 = pmw;
    }
}
