package p000X;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Rcz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55233Rcz extends AbstractSet {
    public final /* synthetic */ C55226Rcr A00;

    public C55233Rcz(C55226Rcr c55226Rcr) {
        this.A00 = c55226Rcr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.A00.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C55226Rcr c55226Rcr = this.A00;
        Map mapA03 = c55226Rcr.A03();
        return mapA03 != null ? C18O.A0v(mapA03) : new C51894PMb(c55226Rcr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C55226Rcr c55226Rcr = this.A00;
        Map mapA03 = c55226Rcr.A03();
        return mapA03 != null ? mapA03.keySet().remove(obj) : C55226Rcr.A02(c55226Rcr, obj) != C55226Rcr.A09;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A00.size();
    }
}
