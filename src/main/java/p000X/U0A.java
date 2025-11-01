package p000X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class U0A<K, V> extends AbstractC20780qW<Map.Entry<? extends K, ? extends V>> implements ImmutableSet<Map.Entry<? extends K, ? extends V>>, Collection, C0SI {
    public C59919Tzs A00;

    @Override // p000X.AbstractC18270lw
    public int A08() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        Map.Entry entry;
        if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
            return false;
        }
        C59919Tzs c59919Tzs = this.A00;
        Object obj2 = c59919Tzs.get(entry.getKey());
        Object value = entry.getValue();
        return obj2 != null ? obj2.equals(value) : value == null && c59919Tzs.containsKey(entry.getKey());
    }

    @Override // p000X.AbstractC18270lw, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        TW8 tw8 = this.A00.A00;
        Tx9[] tx9Arr = new Tx9[8];
        int i = 0;
        do {
            tx9Arr[i] = new S5B();
            i++;
        } while (i < 8);
        return new S53(tw8, tx9Arr);
    }
}
