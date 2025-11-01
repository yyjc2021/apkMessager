package p000X;

/* loaded from: classes9.dex */
public final class MC1 extends AbstractC50195OGd {
    public static final Object A01 = AnonymousClass001.A0S();
    public Object A00;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.A00 != A01;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.A00;
        Object obj2 = A01;
        if (obj == obj2) {
            throw AnonymousClass001.A14();
        }
        this.A00 = obj2;
        return obj;
    }
}
