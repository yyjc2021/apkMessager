package p000X;

import java.util.Iterator;

/* loaded from: classes9.dex */
public final class MBs extends AbstractC46505MBw {
    public transient Object A00;

    @Override // p000X.AbstractC50297OKs, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.A00.equals(obj);
    }

    @Override // p000X.AbstractC46505MBw, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.A00.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        Object obj = this.A00;
        MC1 mc1 = new MC1();
        mc1.A00 = obj;
        return mc1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC10760Rg.A0k("[", this.A00.toString(), "]");
    }
}
