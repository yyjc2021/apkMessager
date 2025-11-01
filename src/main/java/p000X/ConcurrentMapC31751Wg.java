package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Ticker;
import com.google.common.cache.LocalCache$Segment;
import com.google.common.collect.RegularImmutableSet;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;

/* renamed from: X.1Wg */
/* loaded from: classes2.dex */
public final class ConcurrentMapC31751Wg<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    public Collection A00;
    public Set A01;
    public Set A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final Equivalence A0A;
    public final Equivalence A0B;
    public final Ticker A0C;
    public final InterfaceC90194Is A0D;
    public final C3Jf A0E;
    public final C1Ws A0F;
    public final EnumC31791Wm A0G;
    public final EnumC31791Wm A0H;
    public final C4LO A0I;
    public final InterfaceC75483d8 A0J;
    public final Queue A0K;
    public final LocalCache$Segment[] A0L;
    public static final Logger A0O = Logger.getLogger(ConcurrentMapC31751Wg.class.getName());
    public static final InterfaceC89394Ex A0M = new InterfaceC89394Ex() { // from class: X.1Wh
        @Override // p000X.InterfaceC89394Ex
        public InterfaceC89394Ex AId(AnonymousClass441 queue, Object value, ReferenceQueue entry) {
            return this;
        }

        @Override // p000X.InterfaceC89394Ex
        public AnonymousClass441 AmT() {
            return null;
        }

        @Override // p000X.InterfaceC89394Ex
        public int BOZ() {
            return 0;
        }

        @Override // p000X.InterfaceC89394Ex
        public boolean BV1() {
            return false;
        }

        @Override // p000X.InterfaceC89394Ex
        public boolean BYo() {
            return false;
        }

        @Override // p000X.InterfaceC89394Ex
        public void BmX(Object newValue) {
        }

        @Override // p000X.InterfaceC89394Ex
        public Object DLH() {
            return null;
        }

        @Override // p000X.InterfaceC89394Ex
        public Object get() {
            return null;
        }
    };
    public static final Queue A0N = new AbstractQueue<Object>() { // from class: X.1Wl
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return RegularImmutableSet.A05.iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object o) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:166:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ConcurrentMapC31751Wg(C31701Wa builder, C3Jf loader) {
        boolean z;
        char c;
        boolean z2;
        int i = builder.A00;
        this.A03 = Math.min(i == -1 ? 4 : i, 65536);
        EnumC31791Wm enumC31791Wm = builder.A0A;
        EnumC31791Wm enumC31791Wm2 = enumC31791Wm;
        EnumC31791Wm enumC31791Wm3 = EnumC31791Wm.A00;
        enumC31791Wm = enumC31791Wm == null ? enumC31791Wm3 : enumC31791Wm;
        this.A0G = enumC31791Wm;
        EnumC31791Wm enumC31791Wm4 = builder.A0B;
        EnumC31791Wm enumC31791Wm5 = enumC31791Wm4;
        this.A0H = enumC31791Wm4 == null ? enumC31791Wm3 : enumC31791Wm4;
        Equivalence equivalence = builder.A06;
        this.A0A = equivalence != null ? equivalence : (enumC31791Wm2 == null ? enumC31791Wm3 : enumC31791Wm2).A00();
        Equivalence equivalence2 = builder.A07;
        this.A0B = equivalence2 != null ? equivalence2 : (enumC31791Wm5 == null ? enumC31791Wm3 : enumC31791Wm5).A00();
        long j = builder.A02;
        long j2 = 0;
        if (j != 0 && builder.A01 != 0) {
            j2 = builder.A0D == null ? builder.A03 : builder.A04;
        }
        this.A08 = j2;
        InterfaceC75483d8 interfaceC75483d8 = builder.A0D;
        EnumC31821Wq enumC31821Wq = EnumC31821Wq.A01;
        this.A0J = interfaceC75483d8 == null ? enumC31821Wq : interfaceC75483d8;
        long j3 = builder.A01;
        this.A06 = j3 == -1 ? 0L : j3;
        this.A07 = j == -1 ? 0L : j;
        this.A09 = 0L;
        C4LO c4lo = builder.A0C;
        EnumC31831Wr enumC31831Wr = EnumC31831Wr.A01;
        c4lo = c4lo == null ? enumC31831Wr : c4lo;
        this.A0I = c4lo;
        this.A0K = c4lo == enumC31831Wr ? A0N : new ConcurrentLinkedQueue();
        long j4 = this.A07;
        if (j4 > 0 || this.A09 > 0) {
            z = true;
        } else {
            z = false;
            if (this.A06 > 0) {
            }
        }
        Ticker ticker = builder.A09;
        this.A0C = ticker == null ? z ? Ticker.SYSTEM_TICKER : C31701Wa.A0G : ticker;
        if (this.A06 <= 0) {
            c = this.A08 >= 0 ? (char) 1 : (char) 0;
        }
        if (j4 <= 0) {
            z2 = this.A09 > 0;
        }
        C1Ws[] c1WsArr = C1Ws.A00;
        this.A0F = C1Ws.A00[(enumC31791Wm == EnumC31791Wm.A01 ? (char) 4 : (char) 0) | c | (z2 ? (char) 2 : (char) 0)];
        Supplier supplier = builder.A08;
        this.A0D = (InterfaceC90194Is) supplier.get();
        this.A0E = loader;
        int iMin = Math.min(16, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        long j5 = this.A08;
        boolean z3 = false;
        if (j5 >= 0) {
            z3 = true;
            if (this.A0J == enumC31821Wq) {
                iMin = (int) Math.min(iMin, j2);
            }
        }
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i4 < this.A03 && (!z3 || i4 * 20 <= j5)) {
            i5++;
            i4 <<= 1;
        }
        this.A05 = 32 - i5;
        this.A04 = i4 - 1;
        this.A0L = new LocalCache$Segment[i4];
        int i6 = iMin / i4;
        while (i3 < (i6 * i4 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        if (z3) {
            long j6 = i4;
            long j7 = (j5 / j6) + 1;
            long j8 = j5 % j6;
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr = this.A0L;
                if (i2 >= localCache$SegmentArr.length) {
                    return;
                }
                if (i2 == j8) {
                    j7--;
                }
                localCache$SegmentArr[i2] = new LocalCache$Segment((InterfaceC90194Is) supplier.get(), this, i3, j7);
                i2++;
            }
        } else {
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr2 = this.A0L;
                if (i2 >= localCache$SegmentArr2.length) {
                    return;
                }
                localCache$SegmentArr2[i2] = new LocalCache$Segment((InterfaceC90194Is) supplier.get(), this, i3, -1L);
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ConcurrentMapC31751Wg(Supplier supplier, Ticker ticker, C3Jf c3Jf, C4LO c4lo, long j, long j2) {
        char c;
        boolean z;
        long j3 = j2;
        long j4 = j;
        this.A03 = Math.min(4, 65536);
        EnumC31791Wm enumC31791Wm = EnumC31791Wm.A00;
        this.A0G = enumC31791Wm;
        this.A0H = enumC31791Wm;
        this.A0A = enumC31791Wm.A00();
        this.A0B = enumC31791Wm.A00();
        long j5 = j != 0 ? 10L : 0L;
        this.A08 = j5;
        EnumC31821Wq enumC31821Wq = EnumC31821Wq.A01;
        this.A0J = enumC31821Wq;
        this.A06 = 0L;
        this.A07 = j == -1 ? 0L : j4;
        this.A09 = j2 == -1 ? 0L : j3;
        EnumC31831Wr enumC31831Wr = EnumC31831Wr.A01;
        this.A0I = c4lo;
        this.A0K = c4lo == enumC31831Wr ? A0N : new ConcurrentLinkedQueue();
        long j6 = this.A07;
        int i = (j6 > 0L ? 1 : (j6 == 0L ? 0 : -1));
        this.A0C = ticker;
        if (this.A06 <= 0) {
            c = this.A08 >= 0 ? (char) 1 : (char) 0;
        }
        if (j6 <= 0) {
            z = this.A09 > 0;
        }
        this.A0F = C1Ws.A00[0 | c | (z ? (char) 2 : (char) 0)];
        this.A0D = (InterfaceC90194Is) supplier.get();
        this.A0E = c3Jf;
        int iMin = Math.min(16, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        long j7 = this.A08;
        boolean z2 = false;
        if (j7 >= 0) {
            z2 = true;
            if (this.A0J == enumC31821Wq) {
                iMin = (int) Math.min(iMin, j5);
            }
        }
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i4 < this.A03 && (!z2 || i4 * 20 <= j7)) {
            i5++;
            i4 <<= 1;
        }
        this.A05 = 32 - i5;
        this.A04 = i4 - 1;
        this.A0L = new LocalCache$Segment[i4];
        int i6 = iMin / i4;
        while (i3 < (i6 * i4 < iMin ? i6 + 1 : i6)) {
            i3 <<= 1;
        }
        if (z2) {
            long j8 = i4;
            long j9 = (j7 / j8) + 1;
            long j10 = j7 % j8;
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr = this.A0L;
                if (i2 >= localCache$SegmentArr.length) {
                    return;
                }
                if (i2 == j10) {
                    j9--;
                }
                localCache$SegmentArr[i2] = new LocalCache$Segment((InterfaceC90194Is) supplier.get(), this, i3, j9);
                i2++;
            }
        } else {
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr2 = this.A0L;
                if (i2 >= localCache$SegmentArr2.length) {
                    return;
                }
                localCache$SegmentArr2[i2] = new LocalCache$Segment((InterfaceC90194Is) supplier.get(), this, i3, -1L);
                i2++;
            }
        }
    }

    public static int A00(ConcurrentMapC31751Wg concurrentMapC31751Wg, Object obj) {
        int iDoHash = obj == null ? 0 : concurrentMapC31751Wg.A0A.doHash(obj);
        int i = iDoHash + ((iDoHash << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = i4 + (i4 << 2) + (i4 << 14);
        return i5 ^ (i5 >>> 16);
    }

    public static LocalCache$Segment A01(ConcurrentMapC31751Wg concurrentMapC31751Wg, int i) {
        return concurrentMapC31751Wg.A0L[(i >>> concurrentMapC31751Wg.A05) & concurrentMapC31751Wg.A04];
    }

    public boolean A02(AnonymousClass441 entry, long now) {
        long j = this.A06;
        if ((j > 0) && now - entry.AWv() >= j) {
            return true;
        }
        long j2 = this.A07;
        return j2 > 0 && now - entry.BP8() >= j2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        LocalCache$Segment[] localCache$SegmentArr = this.A0L;
        int length = localCache$SegmentArr.length;
        for (int i = 0; i < length; i++) {
            LocalCache$Segment localCache$Segment = localCache$SegmentArr[i];
            if (localCache$Segment.count != 0) {
                localCache$Segment.lock();
                try {
                    LocalCache$Segment.A0D(localCache$Segment, localCache$Segment.map.A0C.read());
                    AtomicReferenceArray atomicReferenceArray = localCache$Segment.table;
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        for (AnonymousClass441 anonymousClass441B1s = (AnonymousClass441) atomicReferenceArray.get(i2); anonymousClass441B1s != null; anonymousClass441B1s = anonymousClass441B1s.B1s()) {
                            if (anonymousClass441B1s.BMl().BV1()) {
                                Object key = anonymousClass441B1s.getKey();
                                Object obj = anonymousClass441B1s.BMl().get();
                                EnumC55982el enumC55982el = (key == null || obj == null) ? EnumC55982el.A00 : EnumC55982el.A02;
                                anonymousClass441B1s.ArC();
                                LocalCache$Segment.A0I(localCache$Segment, enumC55982el, key, obj, anonymousClass441B1s.BMl().BOZ());
                            }
                        }
                    }
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        atomicReferenceArray.set(i3, null);
                    }
                    EnumC31791Wm enumC31791Wm = localCache$Segment.map.A0G;
                    EnumC31791Wm enumC31791Wm2 = EnumC31791Wm.A00;
                    if (enumC31791Wm != enumC31791Wm2) {
                        while (localCache$Segment.keyReferenceQueue.poll() != null) {
                        }
                    }
                    if (localCache$Segment.map.A0H != enumC31791Wm2) {
                        while (localCache$Segment.valueReferenceQueue.poll() != null) {
                        }
                    }
                    localCache$Segment.writeQueue.clear();
                    localCache$Segment.accessQueue.clear();
                    localCache$Segment.readCount.set(0);
                    localCache$Segment.modCount++;
                    localCache$Segment.count = 0;
                } finally {
                    localCache$Segment.unlock();
                    LocalCache$Segment.A0C(localCache$Segment);
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        AnonymousClass441 anonymousClass441A02;
        if (key == null) {
            return false;
        }
        int iA00 = A00(this, key);
        LocalCache$Segment localCache$SegmentA01 = A01(this, iA00);
        try {
            boolean z = false;
            if (localCache$SegmentA01.count != 0 && (anonymousClass441A02 = LocalCache$Segment.A02(localCache$SegmentA01, key, iA00, localCache$SegmentA01.map.A0C.read())) != null) {
                if (anonymousClass441A02.BMl().get() != null) {
                    z = true;
                }
            }
            return z;
        } finally {
            localCache$SegmentA01.A0P();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        if (value == null) {
            return false;
        }
        long j = this.A0C.read();
        LocalCache$Segment[] localCache$SegmentArr = this.A0L;
        long j2 = -1;
        int i = 0;
        do {
            long j3 = 0;
            for (LocalCache$Segment localCache$Segment : localCache$SegmentArr) {
                AtomicReferenceArray atomicReferenceArray = localCache$Segment.table;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    for (AnonymousClass441 anonymousClass441B1s = (AnonymousClass441) atomicReferenceArray.get(i2); anonymousClass441B1s != null; anonymousClass441B1s = anonymousClass441B1s.B1s()) {
                        Object objA0N = localCache$Segment.A0N(anonymousClass441B1s, j);
                        if (objA0N != null && this.A0B.equivalent(value, objA0N)) {
                            return true;
                        }
                    }
                }
                j3 += localCache$Segment.modCount;
            }
            if (j3 == j2) {
                return false;
            }
            i++;
            j2 = j3;
        } while (i < 3);
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.A01;
        if (set != null) {
            return set;
        }
        ConcurrentMapC31751Wg<K, V>.AbstractCacheSet<Map.Entry<K, V>> abstractCacheSet = new ConcurrentMapC31751Wg<K, V>.AbstractCacheSet<Map.Entry<K, V>>() { // from class: X.37P
            {
                super(this.A00);
            }

            public boolean contains(Object o) {
                Map.Entry entry;
                Object key;
                ConcurrentMapC31751Wg concurrentMapC31751Wg;
                V v;
                return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && (v = (concurrentMapC31751Wg = this.A00).get(key)) != null && concurrentMapC31751Wg.A0B.equivalent(entry.getValue(), v);
            }

            public Iterator iterator() {
                final ConcurrentMapC31751Wg concurrentMapC31751Wg = this.A00;
                return new AbstractC64412vv() { // from class: X.37Q
                    {
                        super(this.A00);
                    }
                };
            }

            public boolean remove(Object o) {
                Map.Entry entry;
                Object key;
                return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && this.A00.remove(key, entry.getValue());
            }
        };
        this.A01 = abstractCacheSet;
        return abstractCacheSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        if (key == null) {
            return null;
        }
        int iA00 = A00(this, key);
        return A01(this, iA00).A0O(key, iA00);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object getOrDefault(Object key, Object defaultValue) {
        V v = get(key);
        return v != null ? v : defaultValue;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        LocalCache$Segment[] localCache$SegmentArr = this.A0L;
        int length = localCache$SegmentArr.length;
        long j = 0;
        int i = 0;
        while (true) {
            if (i >= length) {
                if (j != 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (localCache$SegmentArr[i2].count != 0) {
                                break;
                            }
                            j -= r1.modCount;
                            i2++;
                        } else if (j == 0) {
                        }
                    }
                }
                return true;
            }
            if (localCache$SegmentArr[i].count != 0) {
                break;
            }
            j += r1.modCount;
            i++;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.A02;
        if (set != null) {
            return set;
        }
        ConcurrentMapC31751Wg<K, V>.AbstractCacheSet<K> abstractCacheSet = new ConcurrentMapC31751Wg<K, V>.AbstractCacheSet<K>() { // from class: X.567
            {
                super(this.A00);
            }

            public boolean contains(Object o) {
                return this.A00.containsKey(o);
            }

            public Iterator iterator() {
                final ConcurrentMapC31751Wg concurrentMapC31751Wg = this.A00;
                return new AbstractC64412vv() { // from class: X.568
                    {
                        super(this.A00);
                    }

                    @Override // p000X.AbstractC64412vv, java.util.Iterator
                    public Object next() {
                        C123555rh c123555rh = this.A04;
                        if (c123555rh == null) {
                            throw new NoSuchElementException();
                        }
                        this.A03 = c123555rh;
                        AbstractC64412vv.A00(this);
                        return this.A03.getKey();
                    }
                };
            }

            public boolean remove(Object o) {
                return this.A00.remove(o) != 0;
            }
        };
        this.A02 = abstractCacheSet;
        return abstractCacheSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        if (key == null) {
            Preconditions.checkNotNull(key);
        } else {
            if (value != null) {
                int iA00 = A00(this, key);
                return A01(this, iA00).A0L(iA00, key, value, false);
            }
            Preconditions.checkNotNull(value);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map m) {
        Iterator itA12 = AnonymousClass001.A12(m);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            put(entryA13.getKey(), entryA13.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object key, Object value) {
        if (key == null) {
            Preconditions.checkNotNull(key);
        } else {
            if (value != null) {
                int iA00 = A00(this, key);
                return A01(this, iA00).A0L(iA00, key, value, true);
            }
            Preconditions.checkNotNull(value);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0043, code lost:
    
        r6 = r8.BMl();
        r11 = r6.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x004b, code lost:
    
        if (r11 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004d, code lost:
    
        r9 = p000X.EnumC55982el.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x004f, code lost:
    
        com.google.common.cache.LocalCache$Segment.A0B(r5);
        r1 = com.google.common.cache.LocalCache$Segment.A00(r5, r6, r7, r8, r9, r10, r11);
        r0 = r5.count - 1;
        r3.set(r2, r1);
        r5.count = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0064, code lost:
    
        if (r6.BV1() == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0066, code lost:
    
        r9 = p000X.EnumC55982el.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0074, code lost:
    
        return r11;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object remove(Object key) {
        if (key == null) {
            return null;
        }
        int iA00 = A00(this, key);
        LocalCache$Segment localCache$SegmentA01 = A01(this, iA00);
        localCache$SegmentA01.lock();
        try {
            LocalCache$Segment.A0D(localCache$SegmentA01, localCache$SegmentA01.map.A0C.read());
            AtomicReferenceArray atomicReferenceArray = localCache$SegmentA01.table;
            int length = (atomicReferenceArray.length() - 1) & iA00;
            AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
            AnonymousClass441 anonymousClass441B1s = anonymousClass441;
            while (true) {
                if (anonymousClass441B1s == null) {
                    break;
                }
                Object key2 = anonymousClass441B1s.getKey();
                if (anonymousClass441B1s.ArC() == iA00 && key2 != null && localCache$SegmentA01.map.A0A.equivalent(key, key2)) {
                    break;
                }
                anonymousClass441B1s = anonymousClass441B1s.B1s();
            }
            return null;
        } finally {
            localCache$SegmentA01.unlock();
            LocalCache$Segment.A0C(localCache$SegmentA01);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0093, code lost:
    
        return null;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object replace(Object key, Object value) {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(value);
        int iA00 = A00(this, key);
        LocalCache$Segment localCache$SegmentA01 = A01(this, iA00);
        localCache$SegmentA01.lock();
        try {
            long j = localCache$SegmentA01.map.A0C.read();
            LocalCache$Segment.A0D(localCache$SegmentA01, j);
            AtomicReferenceArray atomicReferenceArray = localCache$SegmentA01.table;
            int length = iA00 & (atomicReferenceArray.length() - 1);
            AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
            AnonymousClass441 anonymousClass441B1s = anonymousClass441;
            while (true) {
                if (anonymousClass441B1s == null) {
                    break;
                }
                Object key2 = anonymousClass441B1s.getKey();
                if (anonymousClass441B1s.ArC() == iA00 && key2 != null && localCache$SegmentA01.map.A0A.equivalent(key, key2)) {
                    InterfaceC89394Ex interfaceC89394ExBMl = anonymousClass441B1s.BMl();
                    Object obj = interfaceC89394ExBMl.get();
                    if (obj != null) {
                        LocalCache$Segment.A0B(localCache$SegmentA01);
                        LocalCache$Segment.A0I(localCache$SegmentA01, EnumC55982el.A03, key, obj, interfaceC89394ExBMl.BOZ());
                        LocalCache$Segment.A0H(localCache$SegmentA01, anonymousClass441B1s, value, j);
                        LocalCache$Segment.A0E(localCache$SegmentA01, anonymousClass441B1s);
                        return obj;
                    }
                    if (interfaceC89394ExBMl.BV1()) {
                        LocalCache$Segment.A0B(localCache$SegmentA01);
                        AnonymousClass441 anonymousClass441A00 = LocalCache$Segment.A00(localCache$SegmentA01, interfaceC89394ExBMl, anonymousClass441, anonymousClass441B1s, EnumC55982el.A00, key2, obj);
                        int i = localCache$SegmentA01.count - 1;
                        atomicReferenceArray.set(length, anonymousClass441A00);
                        localCache$SegmentA01.count = i;
                    }
                } else {
                    anonymousClass441B1s = anonymousClass441B1s.B1s();
                }
            }
        } finally {
            localCache$SegmentA01.unlock();
            LocalCache$Segment.A0C(localCache$SegmentA01);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long jMax = 0;
        for (int i = 0; i < this.A0L.length; i++) {
            jMax += Math.max(0, r7[i].count);
        }
        return C1TD.A01(jMax);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.A00;
        if (collection != null) {
            return collection;
        }
        AbstractCollection<V> abstractCollection = new AbstractCollection<V>() { // from class: X.3bW
            @Override // java.util.AbstractCollection, java.util.Collection
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean contains(Object o) {
                return this.A00.containsValue(o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                return new AbstractC64412vv() { // from class: X.37R
                    public C37R() {
                        super(this.A00);
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public int size() {
                return this.A00.size();
            }
        };
        this.A00 = abstractCollection;
        return abstractCollection;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0042, code lost:
    
        r7 = r9.BMl();
        r12 = r7.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0052, code lost:
    
        if (r6.map.A0B.equivalent(r15, r12) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0054, code lost:
    
        r10 = p000X.EnumC55982el.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0056, code lost:
    
        com.google.common.cache.LocalCache$Segment.A0B(r6);
        r1 = com.google.common.cache.LocalCache$Segment.A00(r6, r7, r8, r9, r10, r11, r12);
        r0 = r6.count - 1;
        r3.set(r2, r1);
        r6.count = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0068, code lost:
    
        if (r12 != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x006e, code lost:
    
        if (r7.BV1() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0070, code lost:
    
        r10 = p000X.EnumC55982el.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0078, code lost:
    
        if (r10 == p000X.EnumC55982el.A02) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x007a, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0081, code lost:
    
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean remove(Object key, Object value) {
        if (key != null && value != null) {
            int iA00 = A00(this, key);
            LocalCache$Segment localCache$SegmentA01 = A01(this, iA00);
            localCache$SegmentA01.lock();
            try {
                LocalCache$Segment.A0D(localCache$SegmentA01, localCache$SegmentA01.map.A0C.read());
                AtomicReferenceArray atomicReferenceArray = localCache$SegmentA01.table;
                boolean z = true;
                int length = (atomicReferenceArray.length() - 1) & iA00;
                AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
                AnonymousClass441 anonymousClass441B1s = anonymousClass441;
                while (true) {
                    if (anonymousClass441B1s == null) {
                        break;
                    }
                    Object key2 = anonymousClass441B1s.getKey();
                    if (anonymousClass441B1s.ArC() == iA00 && key2 != null && localCache$SegmentA01.map.A0A.equivalent(key, key2)) {
                        break;
                    }
                    anonymousClass441B1s = anonymousClass441B1s.B1s();
                }
                return false;
            } finally {
                localCache$SegmentA01.unlock();
                LocalCache$Segment.A0C(localCache$SegmentA01);
            }
        }
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object key, Object oldValue, Object newValue) {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(newValue);
        if (oldValue != null) {
            int iA00 = A00(this, key);
            LocalCache$Segment localCache$SegmentA01 = A01(this, iA00);
            localCache$SegmentA01.lock();
            try {
                long j = localCache$SegmentA01.map.A0C.read();
                LocalCache$Segment.A0D(localCache$SegmentA01, j);
                AtomicReferenceArray atomicReferenceArray = localCache$SegmentA01.table;
                int length = (atomicReferenceArray.length() - 1) & iA00;
                AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
                AnonymousClass441 anonymousClass441B1s = anonymousClass441;
                while (true) {
                    if (anonymousClass441B1s == null) {
                        break;
                    }
                    Object key2 = anonymousClass441B1s.getKey();
                    if (anonymousClass441B1s.ArC() == iA00 && key2 != null && localCache$SegmentA01.map.A0A.equivalent(key, key2)) {
                        InterfaceC89394Ex interfaceC89394ExBMl = anonymousClass441B1s.BMl();
                        Object obj = interfaceC89394ExBMl.get();
                        if (obj == null) {
                            if (interfaceC89394ExBMl.BV1()) {
                                LocalCache$Segment.A0B(localCache$SegmentA01);
                                AnonymousClass441 anonymousClass441A00 = LocalCache$Segment.A00(localCache$SegmentA01, interfaceC89394ExBMl, anonymousClass441, anonymousClass441B1s, EnumC55982el.A00, key2, obj);
                                int i = localCache$SegmentA01.count - 1;
                                atomicReferenceArray.set(length, anonymousClass441A00);
                                localCache$SegmentA01.count = i;
                            }
                        } else {
                            if (localCache$SegmentA01.map.A0B.equivalent(oldValue, obj)) {
                                LocalCache$Segment.A0B(localCache$SegmentA01);
                                LocalCache$Segment.A0I(localCache$SegmentA01, EnumC55982el.A03, key, obj, interfaceC89394ExBMl.BOZ());
                                LocalCache$Segment.A0H(localCache$SegmentA01, anonymousClass441B1s, newValue, j);
                                LocalCache$Segment.A0E(localCache$SegmentA01, anonymousClass441B1s);
                                return true;
                            }
                            LocalCache$Segment.A0F(localCache$SegmentA01, anonymousClass441B1s, j);
                        }
                    } else {
                        anonymousClass441B1s = anonymousClass441B1s.B1s();
                    }
                }
                return false;
            } finally {
                localCache$SegmentA01.unlock();
                LocalCache$Segment.A0C(localCache$SegmentA01);
            }
        }
        return false;
    }
}
