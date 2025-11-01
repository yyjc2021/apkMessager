package p000X;

import java.util.AbstractQueue;
import java.util.Iterator;

/* renamed from: X.2XA */
/* loaded from: classes2.dex */
public final class C2XA<K, V> extends AbstractQueue<AnonymousClass441<K, V>> {
    public final AnonymousClass441 A00 = new C4DU() { // from class: X.2XB
        public AnonymousClass441 A00 = this;
        public AnonymousClass441 A01 = this;

        public C2XB() {
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public AnonymousClass441 B1z() {
            return this.A00;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public AnonymousClass441 B7G() {
            return this.A01;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public long BP8() {
            return Long.MAX_VALUE;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public void D1n(AnonymousClass441 next) {
            this.A00 = next;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public void D3W(AnonymousClass441 previous) {
            this.A01 = previous;
        }

        @Override // p000X.C4DU, p000X.AnonymousClass441
        public void D6u(long time) {
        }
    };

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1z = anonymousClass441.B1z();
        while (anonymousClass441B1z != anonymousClass441) {
            AnonymousClass441 anonymousClass441B1z2 = anonymousClass441B1z.B1z();
            EnumC54762cJ enumC54762cJ = EnumC54762cJ.A01;
            anonymousClass441B1z.D1n(enumC54762cJ);
            anonymousClass441B1z.D3W(enumC54762cJ);
            anonymousClass441B1z = anonymousClass441B1z2;
        }
        anonymousClass441.D1n(anonymousClass441);
        anonymousClass441.D3W(anonymousClass441);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object o) {
        return ((AnonymousClass441) o).B1z() != EnumC54762cJ.A01;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        AnonymousClass441 anonymousClass441 = this.A00;
        return anonymousClass441.B1z() == anonymousClass441;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1z = anonymousClass441.B1z();
        if (anonymousClass441B1z == anonymousClass441) {
            anonymousClass441B1z = null;
        }
        return new C37X(this, anonymousClass441B1z);
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ boolean offer(Object entry) {
        AnonymousClass441 anonymousClass441 = (AnonymousClass441) entry;
        AnonymousClass441 anonymousClass441B7G = anonymousClass441.B7G();
        AnonymousClass441 anonymousClass441B1z = anonymousClass441.B1z();
        anonymousClass441B7G.D1n(anonymousClass441B1z);
        anonymousClass441B1z.D3W(anonymousClass441B7G);
        AnonymousClass441 anonymousClass4412 = this.A00;
        AnonymousClass441 anonymousClass441B7G2 = anonymousClass4412.B7G();
        anonymousClass441B7G2.D1n(anonymousClass441);
        anonymousClass441.D3W(anonymousClass441B7G2);
        anonymousClass441.D1n(anonymousClass4412);
        anonymousClass4412.D3W(anonymousClass441);
        return true;
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ Object peek() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1z = anonymousClass441.B1z();
        if (anonymousClass441B1z == anonymousClass441) {
            return null;
        }
        return anonymousClass441B1z;
    }

    @Override // java.util.Queue
    public /* bridge */ /* synthetic */ Object poll() {
        AnonymousClass441 anonymousClass441 = this.A00;
        AnonymousClass441 anonymousClass441B1z = anonymousClass441.B1z();
        if (anonymousClass441B1z == anonymousClass441) {
            return null;
        }
        remove(anonymousClass441B1z);
        return anonymousClass441B1z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object o) {
        AnonymousClass441 anonymousClass441 = (AnonymousClass441) o;
        AnonymousClass441 anonymousClass441B7G = anonymousClass441.B7G();
        AnonymousClass441 anonymousClass441B1z = anonymousClass441.B1z();
        anonymousClass441B7G.D1n(anonymousClass441B1z);
        anonymousClass441B1z.D3W(anonymousClass441B7G);
        EnumC54762cJ enumC54762cJ = EnumC54762cJ.A01;
        anonymousClass441.D1n(enumC54762cJ);
        anonymousClass441.D3W(enumC54762cJ);
        return anonymousClass441B1z != enumC54762cJ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        AnonymousClass441 anonymousClass441 = this.A00;
        int i = 0;
        for (AnonymousClass441 anonymousClass441B1z = anonymousClass441.B1z(); anonymousClass441B1z != anonymousClass441; anonymousClass441B1z = anonymousClass441B1z.B1z()) {
            i++;
        }
        return i;
    }
}
