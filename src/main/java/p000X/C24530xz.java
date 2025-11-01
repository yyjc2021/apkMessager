package p000X;

import java.util.Iterator;

/* renamed from: X.0xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24530xz implements Iterator, C0SI {

    /* renamed from: $t */
    public final int f19$t = 0;
    public int A00;
    public final Object A01;

    public C24530xz(C19460o6 c19460o6) {
        this.A00 = c19460o6.A00;
        this.A01 = c19460o6.A01.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19$t != 0 ? this.A00 > 0 && ((Iterator) this.A01).hasNext() : this.A00 < ((C0AF) this.A01).A00();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.f19$t == 0) {
            C0AF c0af = (C0AF) this.A01;
            int i = this.A00;
            this.A00 = i + 1;
            return c0af.A05(i);
        }
        int i2 = this.A00;
        if (i2 == 0) {
            throw AnonymousClass001.A14();
        }
        this.A00 = i2 - 1;
        return ((Iterator) this.A01).next();
    }

    @Override // java.util.Iterator
    public void remove() {
        int i = this.f19$t;
        throw AnonymousClass002.A0B();
    }

    public C24530xz(C0AF c0af) {
        this.A01 = c0af;
    }
}
