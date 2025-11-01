package p000X;

import java.util.AbstractSet;
import java.util.Collection;

/* renamed from: X.Rcw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC55230Rcw extends AbstractSet {
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        return AbstractC53270Q9w.A00(collection, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        if (collection != null) {
            return super.retainAll(collection);
        }
        throw null;
    }
}
