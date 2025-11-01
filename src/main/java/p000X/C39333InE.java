package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators$EmptyModifiableIterator;
import com.google.common.collect.StandardTable;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.InE */
/* loaded from: classes8.dex */
public final class C39333InE<C, V> extends AbstractC160247fA<C, V> {
    public Map A00;
    public final Object A01;
    public final /* synthetic */ StandardTable A02;

    public C39333InE(final StandardTable this$0, Object rowKey) {
        this.A02 = this$0;
        Preconditions.checkNotNull(rowKey);
        this.A01 = rowKey;
    }

    private final void A00() {
        Map map = this.A00;
        if (map == null || (map.isEmpty() && this.A02.backingMap.containsKey(this.A01))) {
            this.A00 = C18N.A12(this.A01, this.A02.backingMap);
        }
    }

    @Override // p000X.AbstractC160247fA
    public Iterator A01() {
        A00();
        Map map = this.A00;
        return map == null ? Iterators$EmptyModifiableIterator.A01 : new RXR(this, AnonymousClass001.A12(map), 2);
    }

    public void A02() {
        A00();
        Map map = this.A00;
        if (map == null || !map.isEmpty()) {
            return;
        }
        this.A02.backingMap.remove(this.A01);
        this.A00 = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        A00();
        Map map = this.A00;
        if (map != null) {
            map.clear();
        }
        A02();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        Map map;
        A00();
        if (key == null || (map = this.A00) == null) {
            return false;
        }
        try {
            return map.containsKey(key);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        Map map;
        A00();
        if (key == null || (map = this.A00) == null) {
            return null;
        }
        try {
            return map.get(key);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(value);
        Map map = this.A00;
        return (map == null || map.isEmpty()) ? this.A02.A03(this.A01, key, value) : this.A00.put(key, value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object key) {
        Object objRemove;
        A00();
        Map map = this.A00;
        if (map == null) {
            return null;
        }
        try {
            objRemove = map.remove(key);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        A02();
        return objRemove;
    }

    @Override // p000X.AbstractC160247fA, java.util.AbstractMap, java.util.Map
    public int size() {
        A00();
        Map map = this.A00;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
