package p000X;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: X.Rcp */
/* loaded from: classes10.dex */
public class C55225Rcp<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public boolean A02;
    public final int A04;
    public volatile Rd0 A05;
    public List A00 = Collections.emptyList();
    public Map A01 = Collections.emptyMap();
    public Map A03 = Collections.emptyMap();

    public C55225Rcp(int arraySize) {
        this.A04 = arraySize;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A00(Comparable key) {
        int i;
        int i2;
        int iA05 = AnonymousClass001.A05(this.A00);
        if (iA05 < 0) {
            i = 0;
            while (i <= iA05) {
                int i3 = (i + iA05) / 2;
                int iCompareTo = key.compareTo(((C55017RXe) this.A00.get(i3)).A01);
                if (iCompareTo < 0) {
                    iA05 = i3 - 1;
                } else {
                    if (iCompareTo <= 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = key.compareTo(((C55017RXe) this.A00.get(iA05)).A01);
            if (iCompareTo2 > 0) {
                i2 = iA05 + 2;
            } else {
                if (iCompareTo2 == 0) {
                    return iA05;
                }
                i = 0;
                while (i <= iA05) {
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public static Object A01(C55225Rcp c55225Rcp, int i) {
        A03(c55225Rcp);
        Object value = ((C55017RXe) c55225Rcp.A00.remove(i)).getValue();
        if (!c55225Rcp.A01.isEmpty()) {
            Iterator it = c55225Rcp.A02().entrySet().iterator();
            List list = c55225Rcp.A00;
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            list.add(new C55017RXe(c55225Rcp, (Comparable) entryA13.getKey(), entryA13.getValue()));
            it.remove();
        }
        return value;
    }

    private SortedMap A02() {
        A03(this);
        if (this.A01.isEmpty() && !(this.A01 instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.A01 = treeMap;
            this.A03 = treeMap.descendingMap();
        }
        return (SortedMap) this.A01;
    }

    public static void A03(C55225Rcp c55225Rcp) {
        if (c55225Rcp.A02) {
            throw AnonymousClass001.A0p();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: A04 */
    public Object put(Comparable key, Object value) {
        A03(this);
        int iA00 = A00(key);
        if (iA00 >= 0) {
            return ((C55017RXe) this.A00.get(iA00)).setValue(value);
        }
        A03(this);
        if (this.A00.isEmpty() && !(this.A00 instanceof ArrayList)) {
            this.A00 = AnonymousClass001.A0u(this.A04);
        }
        int i = -(iA00 + 1);
        int i2 = this.A04;
        if (i >= i2) {
            return A02().put(key, value);
        }
        if (this.A00.size() == i2) {
            C55017RXe c55017RXe = (C55017RXe) this.A00.remove(i2 - 1);
            A02().put(c55017RXe.A01, c55017RXe.getValue());
        }
        this.A00.add(i, new C55017RXe(this, key, value));
        return null;
    }

    public void A05() {
        if (this.A02) {
            return;
        }
        this.A01 = this.A01.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.A01);
        this.A03 = this.A03.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.A03);
        this.A02 = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        A03(this);
        if (!this.A00.isEmpty()) {
            this.A00.clear();
        }
        if (this.A01.isEmpty()) {
            return;
        }
        this.A01.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object o) {
        Comparable comparable = (Comparable) o;
        return A00(comparable) >= 0 || this.A01.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.A05 == null) {
            this.A05 = new Rd0(this);
        }
        return this.A05;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof C55225Rcp)) {
            return super.equals(o);
        }
        C55225Rcp c55225Rcp = (C55225Rcp) o;
        int size = size();
        if (size != c55225Rcp.size()) {
            return false;
        }
        int size2 = this.A00.size();
        if (size2 != c55225Rcp.A00.size()) {
            return entrySet().equals(c55225Rcp.entrySet());
        }
        for (int i = 0; i < size2; i++) {
            if (!((Map.Entry) this.A00.get(i)).equals(c55225Rcp.A00.get(i))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.A01.equals(c55225Rcp.A01);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object o) {
        Comparable comparable = (Comparable) o;
        int iA00 = A00(comparable);
        return iA00 >= 0 ? ((C55017RXe) this.A00.get(iA00)).getValue() : this.A01.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int size = this.A00.size();
        int iA07 = 0;
        for (int i = 0; i < size; i++) {
            iA07 = C18N.A07(this.A00.get(i), iA07);
        }
        return this.A01.size() > 0 ? iA07 + this.A01.hashCode() : iA07;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object o) {
        A03(this);
        Comparable comparable = (Comparable) o;
        int iA00 = A00(comparable);
        if (iA00 >= 0) {
            return A01(this, iA00);
        }
        if (this.A01.isEmpty()) {
            return null;
        }
        return this.A01.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.A00.size() + this.A01.size();
    }
}
