package p000X;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Rca, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55210Rca extends AbstractCollection {
    public final /* synthetic */ C55226Rcr A00;

    public C55210Rca(C55226Rcr c55226Rcr) {
        this.A00 = c55226Rcr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        C55226Rcr c55226Rcr = this.A00;
        Map mapA03 = c55226Rcr.A03();
        return mapA03 != null ? C18O.A0u(mapA03) : new C51896PMd(c55226Rcr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.A00.size();
    }
}
