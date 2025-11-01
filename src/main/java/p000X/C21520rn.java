package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.0rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21520rn implements Iterator, C0SI {
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A03;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        long j = this.A01;
        if (j != this.A00) {
            this.A01 = this.A02 + j;
        } else {
            if (!this.A03) {
                throw AnonymousClass001.A14();
            }
            this.A03 = false;
        }
        return Long.valueOf(j);
    }

    public C21520rn() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
