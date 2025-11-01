package p000X;

import java.util.Iterator;

/* renamed from: X.0KP, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0KP extends C0M2 implements Iterator {
    public C07F A00;
    public C07F A01;

    public abstract C07F A01(C07F c07f);

    public abstract C07F A02(C07F c07f);

    @Override // p000X.C0M2
    public void A00(C07F c07f) {
        C07F c07fA01 = this.A00;
        if (c07fA01 == c07f && c07f == this.A01) {
            c07fA01 = null;
            this.A01 = null;
            this.A00 = null;
        }
        if (c07fA01 == c07f) {
            c07fA01 = A01(c07fA01);
            this.A00 = c07fA01;
        }
        C07F c07f2 = this.A01;
        if (c07f2 == c07f) {
            this.A01 = (c07f2 == c07fA01 || c07fA01 == null) ? null : A02(c07f2);
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A01 != null;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        C07F c07f = this.A01;
        C07F c07f2 = this.A00;
        this.A01 = (c07f == c07f2 || c07f2 == null) ? null : A02(c07f);
        return c07f;
    }
}
