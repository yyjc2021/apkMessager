package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.RegularImmutableSortedSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

/* renamed from: X.3sW */
/* loaded from: classes3.dex */
public final class C82683sW extends ImmutableMap.Builder {
    public final Comparator A00;
    public transient Object[] A01;
    public transient Object[] A02;

    public C82683sW(Comparator comparator) {
        if (comparator == null) {
            Preconditions.checkNotNull(comparator);
            throw C0RU.createAndThrow();
        }
        this.A00 = comparator;
        this.A01 = new Object[4];
        this.A02 = new Object[4];
    }

    public static ImmutableSortedMap A00(C82683sW c82683sW) {
        int i = c82683sW.size;
        if (i == 0) {
            return ImmutableSortedMap.A04(c82683sW.A00);
        }
        if (i == 1) {
            Comparator comparator = c82683sW.A00;
            Object obj = c82683sW.A01[0];
            obj.getClass();
            Object obj2 = c82683sW.A02[0];
            obj2.getClass();
            return ImmutableSortedMap.A01(obj, obj2, comparator);
        }
        Object[] objArrCopyOf = Arrays.copyOf(c82683sW.A01, i);
        Comparator comparator2 = c82683sW.A00;
        Arrays.sort(objArrCopyOf, comparator2);
        Object[] objArr = new Object[c82683sW.size];
        for (int i2 = 0; i2 < c82683sW.size; i2++) {
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (comparator2.compare(objArrCopyOf[i3], objArrCopyOf[i2]) == 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("keys required to be distinct but compared as equal: ");
                    sbA0k.append(objArrCopyOf[i3]);
                    sbA0k.append(" and ");
                    throw AnonymousClass001.A0L(AnonymousClass001.A0b(objArrCopyOf[i2], sbA0k));
                }
            }
            Object obj3 = c82683sW.A01[i2];
            obj3.getClass();
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, comparator2);
            Object obj4 = c82683sW.A02[i2];
            obj4.getClass();
            objArr[iBinarySearch] = obj4;
        }
        ImmutableSortedMap immutableSortedMap = ImmutableSortedMap.A03;
        RegularImmutableSortedSet regularImmutableSortedSet = RegularImmutableSortedSet.A01;
        return new ImmutableSortedMap(ImmutableList.asImmutableList(objArr), null, new RegularImmutableSortedSet(ImmutableList.asImmutableList(objArrCopyOf), comparator2));
    }

    public void A01(Map map) {
        super.putAll(map);
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap build() {
        return A00(this);
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap buildOrThrow() {
        return A00(this);
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap.Builder put(Map.Entry entry) {
        super.put(entry);
        return this;
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap.Builder putAll(Iterable entries) {
        super.putAll(entries);
        return this;
    }

    @Override // com.google.common.collect.ImmutableMap.Builder
    public /* bridge */ /* synthetic */ ImmutableMap.Builder put(Object key, Object value) {
        int i = this.size + 1;
        Object[] objArr = this.A01;
        int length = objArr.length;
        if (i > length) {
            int iA00 = C1C4.A00(length, i);
            this.A01 = Arrays.copyOf(objArr, iA00);
            this.A02 = Arrays.copyOf(this.A02, iA00);
        }
        L76.A01(key, value);
        Object[] objArr2 = this.A01;
        int i2 = this.size;
        objArr2[i2] = key;
        this.A02[i2] = value;
        this.size = i2 + 1;
        return this;
    }
}
