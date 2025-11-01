package p000X;

import java.util.Iterator;

/* loaded from: classes9.dex */
public final class MDD extends MDB {
    public final transient MD9 A00;
    public final transient C50207OGp A01;

    public MDD(MD9 md9, C50207OGp c50207OGp) {
        this.A01 = c50207OGp;
        this.A00 = md9;
    }

    @Override // p000X.AbstractC50298OKt
    public final boolean A07() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC50298OKt
    public final int A08(Object[] objArr) {
        return this.A00.A08(objArr);
    }

    @Override // p000X.MDB, p000X.AbstractC50298OKt
    public final MD9 A09() {
        return this.A00;
    }

    @Override // p000X.AbstractC50298OKt, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.A01.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.A00.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A01.size();
    }
}
