package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0tN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22450tN implements Iterator, C0SI {
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A03;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i = this.A01;
        if (i != this.A00) {
            this.A01 = this.A02 + i;
        } else {
            if (!this.A03) {
                throw AnonymousClass001.A14();
            }
            this.A03 = false;
        }
        return Character.valueOf((char) i);
    }

    public C22450tN() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
