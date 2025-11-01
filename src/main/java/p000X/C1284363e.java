package p000X;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: X.63e */
/* loaded from: classes4.dex */
public final class C1284363e<K, V1, V2> extends AbstractC160247fA<K, V2> {
    public final InterfaceC163327kG A00;
    public final Map A01;

    public C1284363e(InterfaceC163327kG fromMap, Map transformer) {
        Preconditions.checkNotNull(transformer);
        this.A01 = transformer;
        this.A00 = fromMap;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.A01.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return this.A01.containsKey(key);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Map map = this.A01;
        Object obj = map.get(key);
        if (obj != null || map.containsKey(key)) {
            return this.A00.DFl(key, obj);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.A01.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        Map map = this.A01;
        if (map.containsKey(key)) {
            return this.A00.DFl(key, map.remove(key));
        }
        return null;
    }

    @Override // p000X.AbstractC160247fA, java.util.AbstractMap, java.util.Map
    public int size() {
        return this.A01.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        return new C122995qh(this);
    }
}
