package p000X;

import com.google.common.collect.CompactHashMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.6Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C131236Fl {
    public Comparator A00;
    public Map A01;

    public ImmutableMultimap A00() {
        Map map = this.A01;
        return map == null ? ImmutableListMultimap.A00() : ImmutableListMultimap.A05(map.entrySet(), this.A00);
    }

    public void A01(C4G6 multimap) {
        for (Map.Entry entry : multimap.AA8().entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            if (key == null) {
                throw AnonymousClass001.A0R(AbstractC10760Rg.A0Z(AbstractC44809L6o.A00(484), AbstractC53412Zr.A0A(iterable)));
            }
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                Map compactHashMap = this.A01;
                if (compactHashMap == null) {
                    compactHashMap = new CompactHashMap();
                    this.A01 = compactHashMap;
                }
                C1C4 c1c4BuilderWithExpectedSize = (C1C4) compactHashMap.get(key);
                if (c1c4BuilderWithExpectedSize == null) {
                    c1c4BuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(iterable instanceof Collection ? Math.max(4, ((Collection) iterable).size()) : 4);
                    Map compactHashMap2 = this.A01;
                    if (compactHashMap2 == null) {
                        compactHashMap2 = new CompactHashMap();
                        this.A01 = compactHashMap2;
                    }
                    compactHashMap2.put(key, c1c4BuilderWithExpectedSize);
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next == null) {
                        L76.A01(key, next);
                        throw C0RU.createAndThrow();
                    }
                    c1c4BuilderWithExpectedSize.add(next);
                }
            }
        }
    }

    public void A02(Object key, Object value) {
        if (key == null || value == null) {
            L76.A01(key, value);
        }
        Map compactHashMap = this.A01;
        if (compactHashMap == null) {
            compactHashMap = new CompactHashMap();
            this.A01 = compactHashMap;
        }
        C1C4 c1c4BuilderWithExpectedSize = (C1C4) compactHashMap.get(key);
        if (c1c4BuilderWithExpectedSize == null) {
            c1c4BuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(4);
            Map compactHashMap2 = this.A01;
            if (compactHashMap2 == null) {
                compactHashMap2 = new CompactHashMap();
                this.A01 = compactHashMap2;
            }
            compactHashMap2.put(key, c1c4BuilderWithExpectedSize);
        }
        c1c4BuilderWithExpectedSize.add(value);
    }
}
