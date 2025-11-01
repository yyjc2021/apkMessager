package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.HashBiMap;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* loaded from: classes10.dex */
public final class PO8<K, V> extends AbstractC55231Rcx<K, V, Map.Entry<K, V>> {
    public final /* synthetic */ HashBiMap A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PO8(final HashBiMap this$0) {
        super(this$0);
        this.A00 = this$0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (!(o instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) o;
        Object key = entry.getKey();
        Object value = entry.getValue();
        HashBiMap hashBiMap = this.A00;
        int iA0C = hashBiMap.A0C(key, C1AH.A02(key));
        return iA0C != -1 && Objects.equal(value, hashBiMap.A0C[iA0C]);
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
        int iA0C = hashBiMap.A0C(key, iA02);
        if (iA0C == -1 || !Objects.equal(value, hashBiMap.A0C[iA0C])) {
            return false;
        }
        HashBiMap.A09(hashBiMap, iA0C, iA02, C1AH.A02(hashBiMap.A0C[iA0C]));
        return true;
    }
}
