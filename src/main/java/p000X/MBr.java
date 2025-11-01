package p000X;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MBr extends AbstractC50204OGm implements NavigableMap {
    public static final Comparator A03;
    public static final MBr A04;
    public final transient MBq A00;
    public final transient MBv A01;
    public final transient MBr A02;

    static {
        MBz mBz = MBz.A00;
        A03 = mBz;
        MBv mBvA00 = MBv.A00(mBz);
        MC3 mc3 = MBq.A00;
        A04 = new MBr(MBp.A02, null, mBvA00);
    }

    public MBr(MBq mBq, MBr mBr, MBv mBv) {
        this.A01 = mBv;
        this.A00 = mBq;
        this.A02 = mBr;
    }

    private final MBr A00(int i, int i2) {
        if (i == 0) {
            if (i2 == this.A00.size()) {
                return this;
            }
            i = 0;
        }
        if (i == i2) {
            return A03(this.A01.A02);
        }
        MBv mBv = this.A01;
        MBq mBq = this.A00;
        return new MBr(mBq.subList(i, i2), null, mBv.A0B(i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.NavigableMap
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final MBr headMap(Object obj, boolean z) {
        if (obj == null) {
            throw null;
        }
        MBv mBv = this.A01;
        int iBinarySearch = Collections.binarySearch(mBv.A01, obj, mBv.A02);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        } else if (z) {
            iBinarySearch++;
        }
        return A00(0, iBinarySearch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.NavigableMap
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final MBr tailMap(Object obj, boolean z) {
        if (obj == null) {
            throw null;
        }
        MBv mBv = this.A01;
        int iBinarySearch = Collections.binarySearch(mBv.A01, obj, mBv.A02);
        if (iBinarySearch < 0) {
            iBinarySearch ^= -1;
        } else if (!z) {
            iBinarySearch++;
        }
        return A00(iBinarySearch, this.A00.size());
    }

    public static MBr A03(Comparator comparator) {
        if (MBz.A00.equals(comparator)) {
            return A04;
        }
        MBv mBvA00 = MBv.A00(comparator);
        MC3 mc3 = MBq.A00;
        return new MBr(MBp.A02, null, mBvA00);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        Map.Entry entryCeilingEntry = ceilingEntry(obj);
        if (entryCeilingEntry == null) {
            return null;
        }
        return entryCeilingEntry.getKey();
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return this.A01.A02;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.A01.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        OGU ogu;
        OGU ogu2;
        MBr mBr = this.A02;
        if (mBr != null) {
            return mBr;
        }
        boolean zIsEmpty = isEmpty();
        MBv mBv = this.A01;
        if (!zIsEmpty) {
            return new MBr(this.A00.A09(), this, mBv.descendingSet());
        }
        Comparator comparator = mBv.A02;
        if (comparator instanceof OGU) {
            ogu = (OGU) comparator;
        } else {
            C46506MBx c46506MBx = new C46506MBx();
            if (comparator == null) {
                throw null;
            }
            c46506MBx.zza = comparator;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ogu = c46506MBx;
        }
        if (ogu instanceof C46507MBy) {
            ogu2 = ((C46507MBy) ogu).zza;
        } else if (ogu instanceof MC0) {
            ogu2 = MBz.A00;
        } else if (ogu instanceof MBz) {
            ogu2 = MC0.A00;
        } else {
            C46507MBy c46507MBy = new C46507MBy();
            c46507MBy.zza = ogu;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ogu2 = c46507MBy;
        }
        return A03(ogu2);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) C18N.A0p(entrySet().A09());
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.A01.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        Map.Entry entryFloorEntry = floorEntry(obj);
        if (entryFloorEntry == null) {
            return null;
        }
        return entryFloorEntry.getKey();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        Map.Entry entryHigherEntry = higherEntry(obj);
        if (entryHigherEntry == null) {
            return null;
        }
        return entryHigherEntry.getKey();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().A09().get(ECF.A06(this.A00));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.A01.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        Map.Entry entryLowerEntry = lowerEntry(obj);
        if (entryLowerEntry == null) {
            return null;
        }
        return entryLowerEntry.getKey();
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.A01;
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.Map
    public final int size() {
        return this.A00.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw null;
        }
        if (this.A01.A02.compare(obj, obj2) <= 0) {
            return headMap(obj2, false).tailMap(obj, true);
        }
        throw AnonymousClass001.A0L(AbstractC47423Mht.A00("expected fromKey <= toKey but %s > %s", obj, obj2));
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        if (obj != null && obj2 != null) {
            if (this.A01.A02.compare(obj, obj2) <= 0) {
                return headMap(obj2, z2).tailMap(obj, z);
            }
            throw AnonymousClass001.A0L(AbstractC47423Mht.A00("expected fromKey <= toKey but %s > %s", obj, obj2));
        }
        throw null;
    }
}
