package p000X;

import java.util.Map;
import java.util.Map.Entry;

/* loaded from: classes11.dex */
public abstract class U03<E extends Map.Entry<? extends K, ? extends V>, K, V> extends AbstractC22560ta<E> {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        return TIV.A00(entry, this instanceof U5K ? ((U5K) this).A00 : ((U5J) this).A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        return this instanceof U5K ? ((U5K) this).A00.remove(entry.getKey(), entry.getValue()) : ((U5J) this).A00.remove(entry.getKey(), entry.getValue());
    }
}
