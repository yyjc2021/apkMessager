package p000X;

import java.util.Iterator;

/* renamed from: X.095, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass095 extends C0M2 implements Iterator {
    public C07F A00;
    public boolean A01 = true;
    public final /* synthetic */ C0SG A02;

    public AnonymousClass095(C0SG c0sg) {
        this.A02 = c0sg;
    }

    @Override // p000X.C0M2
    public void A00(C07F c07f) {
        C07F c07f2 = this.A00;
        if (c07f == c07f2) {
            C07F c07f3 = c07f2.A01;
            this.A00 = c07f3;
            this.A01 = c07f3 == null;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        C07F c07f;
        if (this.A01) {
            c07f = this.A02.A02;
        } else {
            C07F c07f2 = this.A00;
            if (c07f2 == null) {
                return false;
            }
            c07f = c07f2.A00;
        }
        return c07f != null;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        C07F c07f;
        if (this.A01) {
            this.A01 = false;
            c07f = this.A02.A02;
        } else {
            C07F c07f2 = this.A00;
            c07f = c07f2 != null ? c07f2.A00 : null;
        }
        this.A00 = c07f;
        return c07f;
    }
}
