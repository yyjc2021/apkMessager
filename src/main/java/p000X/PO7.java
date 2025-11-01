package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.HashBiMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class PO7<K, V> extends AbstractC55231Rcx<K, V, Map.Entry<V, K>> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (!(o instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) o;
        Object key = entry.getKey();
        Object value = entry.getValue();
        HashBiMap hashBiMap = this.A00;
        int iA0D = hashBiMap.A0D(key, C1AH.A02(key));
        return iA0D != -1 && Objects.equal(hashBiMap.A0B[iA0D], value);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (!(o instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) o;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iA02 = C1AH.A02(key);
        HashBiMap hashBiMap = this.A00;
        int iA0D = hashBiMap.A0D(key, iA02);
        if (iA0D == -1 || !Objects.equal(hashBiMap.A0B[iA0D], value)) {
            return false;
        }
        hashBiMap.A0F(iA0D, iA02);
        return true;
    }
}
