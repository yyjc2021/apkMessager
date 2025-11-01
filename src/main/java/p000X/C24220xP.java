package p000X;

import java.util.Iterator;

/* renamed from: X.0xP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24220xP implements Iterator, C0SI {

    /* renamed from: $t */
    public final int f18$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    public C24220xP(C19290np c19290np) {
        this.f18$t = 1;
        this.A03 = c19290np;
        this.A01 = c19290np.A01.iterator();
        this.A00 = -1;
    }

    private final void A00() {
        Iterator it = (Iterator) this.A01;
        if (it.hasNext()) {
            Object next = it.next();
            if (AnonymousClass001.A1U(((C19290np) this.A03).A00.invoke(next))) {
                this.A00 = 1;
                this.A02 = next;
                return;
            }
        }
        this.A00 = 0;
    }

    private final boolean A01() {
        Iterator it;
        Iterator it2 = (Iterator) this.A01;
        if (it2 == null || !it2.hasNext()) {
            do {
                Iterator it3 = (Iterator) this.A02;
                if (!it3.hasNext()) {
                    this.A00 = 2;
                    this.A01 = null;
                    return false;
                }
                Object next = it3.next();
                C20840qc c20840qc = (C20840qc) this.A03;
                it = (Iterator) c20840qc.A00.invoke(c20840qc.A01.invoke(next));
            } while (!it.hasNext());
            this.A01 = it;
        }
        this.A00 = 1;
        return true;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        boolean z;
        int i = this.f18$t;
        int i2 = this.A00;
        if (i != 0) {
            if (i2 == -1) {
                A00();
            }
            z = true;
            if (this.A00 != 1) {
                return false;
            }
        } else {
            z = true;
            if (i2 != 1) {
                if (i2 != 2) {
                    return A01();
                }
                return false;
            }
        }
        return z;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f18$t != 0) {
            if (this.A00 == -1) {
                A00();
            }
            if (this.A00 == 0) {
                throw AnonymousClass001.A14();
            }
            Object obj = this.A02;
            this.A02 = null;
            this.A00 = -1;
            return obj;
        }
        int i = this.A00;
        if (i == 2) {
            throw AnonymousClass001.A14();
        }
        if (i == 0 && !A01()) {
            throw AnonymousClass001.A14();
        }
        this.A00 = 0;
        Iterator it = (Iterator) this.A01;
        C24750yX.A0F(it);
        return it.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        int i = this.f18$t;
        throw AnonymousClass002.A0B();
    }

    public C24220xP(C20840qc c20840qc) {
        this.f18$t = 0;
        this.A03 = c20840qc;
        this.A02 = c20840qc.A02.iterator();
    }
}
