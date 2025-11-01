package p000X;

import java.util.Iterator;

/* renamed from: X.4NR */
/* loaded from: classes3.dex */
public final class C4NR extends AbstractC88604Ay {

    /* renamed from: $t */
    public final int f365$t = 0;
    public final Object A00;

    public C4NR(final Iterable[] val$inputs) {
        this.A00 = val$inputs;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        if (this.f365$t == 0) {
            return ((Iterable) this.A00).iterator();
        }
        C4NS c4ns = new C4NS(this, ((Iterable[]) this.A00).length);
        C101604oc c101604oc = new C101604oc();
        c101604oc.A01 = C101614od.A01;
        c101604oc.A02 = c4ns;
        return c101604oc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4NR(Iterable iterable, final Iterable val$iterable) {
        super(iterable);
        this.A00 = val$iterable;
    }
}
