package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.3rg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC82203rg {
    public static final Comparator A00 = new Comparator() { // from class: X.3rh
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            return -Float.compare(((C82443s4) obj).A00, ((C82443s4) obj2).A00);
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableMap A00(C36601i2 c36601i2) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        ImmutableList immutableList = c36601i2.A01;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            C4LD c4ld = (C4LD) immutableList.get(i);
            builder.put(c4ld.A04, c4ld);
        }
        return builder.build();
    }

    public static LinkedHashMap A01(AbstractC877746t abstractC877746t, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
        for (Object obj : list) {
            String strA01 = abstractC877746t.A01(obj);
            if (!linkedHashMap.containsKey(strA01)) {
                linkedHashMap.put(strA01, obj);
            }
        }
        return linkedHashMap;
    }
}
