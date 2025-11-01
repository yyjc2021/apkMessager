package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.StandardTable;
import java.util.Map;
import java.util.Set;

/* renamed from: X.InF */
/* loaded from: classes8.dex */
public final class C39334InF<C, R, V> extends C4EO<R, Map<C, V>> {
    public final /* synthetic */ StandardTable A00;

    public C39334InF(final StandardTable this$0) {
        this.A00 = this$0;
    }

    @Override // p000X.C4EO
    public Set A03() {
        return new C39335InG(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        StandardTable standardTable = this.A00;
        if (key == null) {
            return false;
        }
        Map map = standardTable.backingMap;
        Preconditions.checkNotNull(map);
        try {
            return map.containsKey(key);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object key) {
        StandardTable standardTable = this.A00;
        if (key == null) {
            return null;
        }
        Map map = standardTable.backingMap;
        Preconditions.checkNotNull(map);
        try {
            if (map.containsKey(key)) {
                return new C39333InE(standardTable, key);
            }
            return null;
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object key) {
        if (key == null) {
            return null;
        }
        return this.A00.backingMap.remove(key);
    }
}
