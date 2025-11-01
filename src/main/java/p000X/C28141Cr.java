package p000X;

/* renamed from: X.1Cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28141Cr extends C4GG {
    public boolean A00;
    public final Object A01;

    public C28141Cr(Object value) {
        this.A01 = value;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return !this.A00;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.A00) {
            throw AnonymousClass001.A14();
        }
        this.A00 = true;
        return this.A01;
    }
}
