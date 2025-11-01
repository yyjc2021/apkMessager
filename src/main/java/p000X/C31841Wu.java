package p000X;

import java.util.AbstractQueue;
import java.util.Iterator;

/* renamed from: X.1Wu */
/* loaded from: classes2.dex */
public final class C31841Wu<K, V> extends AbstractQueue<AnonymousClass441<K, V>> {
    public final AnonymousClass441 A00 = new C4DU() { // from class: X.1Wv
        public AnonymousClass441 A00 = this;
        public AnonymousClass441 A01 = this;

        public C1Wv() {
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public long AWv() {
            return Long.MAX_VALUE;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public AnonymousClass441 B1y() {
            return this.A00;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public AnonymousClass441 B7F() {
            return this.A01;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public void Cvw(long time) {
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public void D1m(AnonymousClass441 next) {
            this.A00 = next;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public void D3V(AnonymousClass441 previous) {
            this.A01 = previous;
        }
    };

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1y = anonymousClass441.B1y();
        while (anonymousClass441B1y != anonymousClass441) {
            AnonymousClass441 anonymousClass441B1y2 = anonymousClass441B1y.B1y();
            EnumC54762cJ enumC54762cJ = EnumC54762cJ.A01;
            anonymousClass441B1y.D1m(enumC54762cJ);
            anonymousClass441B1y.D3V(enumC54762cJ);
            anonymousClass441B1y = anonymousClass441B1y2;
        }
        anonymousClass441.D1m(anonymousClass441);
        anonymousClass441.D3V(anonymousClass441);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object o) {
        return ((AnonymousClass441) o).B1y() != EnumC54762cJ.A01;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        AnonymousClass441 anonymousClass441 = this.A00;
        return anonymousClass441.B1y() == anonymousClass441;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1y = anonymousClass441.B1y();
        if (anonymousClass441B1y == anonymousClass441) {
            anonymousClass441B1y = null;
        }
        return new C37X(this, anonymousClass441B1y);
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ boolean offer(Object entry) {
        AnonymousClass441 anonymousClass441 = (AnonymousClass441) entry;
        AnonymousClass441 anonymousClass441B7F = anonymousClass441.B7F();
        AnonymousClass441 anonymousClass441B1y = anonymousClass441.B1y();
        anonymousClass441B7F.D1m(anonymousClass441B1y);
        anonymousClass441B1y.D3V(anonymousClass441B7F);
        AnonymousClass441 anonymousClass4412 = this.A00;
        AnonymousClass441 anonymousClass441B7F2 = anonymousClass4412.B7F();
        anonymousClass441B7F2.D1m(anonymousClass441);
        anonymousClass441.D3V(anonymousClass441B7F2);
        anonymousClass441.D1m(anonymousClass4412);
        anonymousClass4412.D3V(anonymousClass441);
        return true;
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ Object peek() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1y = anonymousClass441.B1y();
        if (anonymousClass441B1y == anonymousClass441) {
            return null;
        }
        return anonymousClass441B1y;
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ Object poll() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1y = anonymousClass441.B1y();
        if (anonymousClass441B1y == anonymousClass441) {
            return null;
        }
        remove(anonymousClass441B1y);
        return anonymousClass441B1y;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object o) {
        AnonymousClass441 anonymousClass441 = (AnonymousClass441) o;
        AnonymousClass441 anonymousClass441B7F = anonymousClass441.B7F();
        AnonymousClass441 anonymousClass441B1y = anonymousClass441.B1y();
        anonymousClass441B7F.D1m(anonymousClass441B1y);
        anonymousClass441B1y.D3V(anonymousClass441B7F);
        EnumC54762cJ enumC54762cJ = EnumC54762cJ.A01;
        anonymousClass441.D1m(enumC54762cJ);
        anonymousClass441.D3V(enumC54762cJ);
        return anonymousClass441B1y != enumC54762cJ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        AnonymousClass441 anonymousClass441 = this.A00;
        int i = 0;
        for (AnonymousClass441 anonymousClass441B1y = anonymousClass441.B1y(); anonymousClass441B1y != anonymousClass441; anonymousClass441B1y = anonymousClass441B1y.B1y()) {
            i++;
        }
        return i;
    }
}
