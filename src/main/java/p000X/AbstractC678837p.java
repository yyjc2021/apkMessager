package p000X;

/* renamed from: X.37p */
/* loaded from: classes2.dex */
public abstract class AbstractC678837p extends C4GG {
    public Object A00;

    public Object A00(Object previous) {
        AnonymousClass441 anonymousClass441B1y;
        AnonymousClass441 anonymousClass441;
        C37X c37x = (C37X) this;
        AnonymousClass441 anonymousClass4412 = (AnonymousClass441) previous;
        if (c37x.f294$t != 0) {
            anonymousClass441B1y = anonymousClass4412.B1z();
            anonymousClass441 = ((C2XA) c37x.A00).A00;
        } else {
            anonymousClass441B1y = anonymousClass4412.B1y();
            anonymousClass441 = ((C31841Wu) c37x.A00).A00;
        }
        if (anonymousClass441B1y == anonymousClass441) {
            return null;
        }
        return anonymousClass441B1y;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00 != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.A00;
        if (obj == null) {
            throw AnonymousClass001.A14();
        }
        this.A00 = A00(obj);
        return obj;
    }
}
