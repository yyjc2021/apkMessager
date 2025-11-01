package p000X;

import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class RXT implements Iterator, ListIterator {

    /* renamed from: $t */
    public final int f3212$t = 0;
    public Object A00;
    public final Object A01;

    public RXT(final C55220Rck this$0, final int val$index) {
        this.A01 = this$0;
        this.A00 = this$0.A00.listIterator(val$index);
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void add(Object o) {
        int i = this.f3212$t;
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public boolean hasNext() {
        return ((ListIterator) this.A00).hasNext();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return ((ListIterator) this.A00).hasPrevious();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public /* bridge */ /* synthetic */ Object next() {
        return ((ListIterator) this.A00).next();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return ((ListIterator) this.A00).nextIndex();
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ Object previous() {
        return ((ListIterator) this.A00).previous();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return ((ListIterator) this.A00).previousIndex();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public void remove() {
        int i = this.f3212$t;
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void set(Object o) {
        int i = this.f3212$t;
        throw AnonymousClass001.A0p();
    }

    public RXT(final C55221Rcl this$0, final int val$index) {
        this.A01 = this$0;
        this.A00 = this$0.A00.listIterator(val$index);
    }

    public RXT(final C55218Rci this$0, final int val$index) {
        this.A01 = this$0;
        this.A00 = this$0.A00.listIterator(val$index);
    }
}
