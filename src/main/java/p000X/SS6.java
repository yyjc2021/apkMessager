package p000X;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class SS6 extends SS7 {
    public transient int A00;
    public transient C59778TxV A01;
    public transient Object[] A02;

    @Override // p000X.AbstractC59894TzS, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.A01.get(key));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        SS4 ss1 = super.A00;
        if (ss1 == null) {
            ss1 = new SS1(this);
            super.A00 = ss1;
        }
        return ss1.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A00;
    }
}
