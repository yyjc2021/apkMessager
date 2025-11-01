package p000X;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class PNS extends C59932no implements ListIterator {
    public final /* synthetic */ C50873OgA A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNS(final C50873OgA this$1) {
        super(this$1);
        this.A00 = this$1;
    }

    @Override // java.util.ListIterator
    public void add(Object value) {
        C50873OgA c50873OgA = this.A00;
        boolean zIsEmpty = c50873OgA.isEmpty();
        C59932no.A00(this);
        ((ListIterator) this.A01).add(value);
        c50873OgA.A00.A00++;
        if (zIsEmpty) {
            c50873OgA.A00();
        }
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        C59932no.A00(this);
        return ((ListIterator) this.A01).hasPrevious();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        C59932no.A00(this);
        return ((ListIterator) this.A01).nextIndex();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        C59932no.A00(this);
        return ((ListIterator) this.A01).previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        C59932no.A00(this);
        return ((ListIterator) this.A01).previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object value) {
        C59932no.A00(this);
        ((ListIterator) this.A01).set(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PNS(final C50873OgA this$1, int index) {
        super(this$1, ((List) this$1.A00).listIterator(index));
        this.A00 = this$1;
    }
}
