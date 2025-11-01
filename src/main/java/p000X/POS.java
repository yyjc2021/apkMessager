package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* loaded from: classes10.dex */
public final class POS<K, V> extends AbstractC50908Ogo<K, Collection<V>> {
    public final /* synthetic */ POT A00;

    public POS(final POT this$0) {
        this.A00 = this$0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new POh(new C54617RDz(this, 5), this.A00.A00.keySet().iterator());
    }

    @Override // p000X.AbstractC50908Ogo, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (!contains(o)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) o;
        entry.getClass();
        POT pot = this.A00;
        pot.A00.keySet().remove(entry.getKey());
        return true;
    }
}
