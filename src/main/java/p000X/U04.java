package p000X;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.AbstractMapBuilderEntries;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U04<K, V> extends AbstractMapBuilderEntries<Map.Entry<K, V>, K, V> {
    public U00 A00;

    public U04() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A01() {
        return this.A00.size();
    }

    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    public void clear() {
        this.A00.clear();
    }

    public final /* bridge */ boolean contains(Object obj) {
        Map.Entry entry;
        if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
            return false;
        }
        U00 u00 = this.A00;
        V v = u00.get(entry.getKey());
        Object value = entry.getValue();
        return v != null ? v.equals(value) : value == null && u00.containsKey(entry.getKey());
    }

    public Iterator iterator() {
        U00 u00 = this.A00;
        C59764Twz c59764Twz = new C59764Twz();
        Tx9[] tx9Arr = new Tx9[8];
        int i = 0;
        do {
            S5A s5a = new S5A();
            s5a.A00 = c59764Twz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tx9Arr[i] = s5a;
            i++;
        } while (i < 8);
        c59764Twz.A00 = new S56(u00, tx9Arr);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59764Twz;
    }

    public final /* bridge */ boolean remove(Object obj) {
        Map.Entry entry;
        if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
            return false;
        }
        return this.A00.remove(entry.getKey(), entry.getValue());
    }
}
