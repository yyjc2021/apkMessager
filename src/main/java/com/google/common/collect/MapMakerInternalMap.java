package com.google.common.collect;

import com.facebook.media.attachment.Kaleidoscope;
import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMakerInternalMap;
import com.google.common.collect.MapMakerInternalMap.Segment;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1TD;
import p000X.C37b;
import p000X.C41431rY;
import p000X.C4CD;
import p000X.InterfaceC461320w;
import p000X.InterfaceC76743fx;
import p000X.InterfaceC88594Ax;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class MapMakerInternalMap<K, V, E extends InterfaceC461320w<K, V, E>, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    public static final C4CD A07 = new C4CD() { // from class: X.1re
        @Override // p000X.C4CD
        public /* bridge */ /* synthetic */ C4CD AIe(InterfaceC461320w queue, ReferenceQueue entry) {
            return this;
        }

        @Override // p000X.C4CD
        public /* bridge */ /* synthetic */ InterfaceC461320w AmU() {
            return null;
        }

        @Override // p000X.C4CD
        public void clear() {
        }

        @Override // p000X.C4CD
        public Object get() {
            return null;
        }
    };
    public static final long serialVersionUID = 5;
    public transient Collection A00;
    public transient Set A01;
    public transient Set A02;
    public final transient int A03;
    public final transient int A04;
    public final transient InterfaceC88594Ax A05;
    public final transient Segment[] A06;
    public final int concurrencyLevel;
    public final Equivalence keyEquivalence;

    public abstract class AbstractSerializationProxy<K, V> extends C37b<K, V> implements Serializable {
        public static final long serialVersionUID = 3;
        public transient ConcurrentMap A00;
        public int concurrencyLevel;
        public Equivalence keyEquivalence;
        public Strength keyStrength;
        public Equivalence valueEquivalence;
        public Strength valueStrength;

        @Override // p000X.C4IG
        public /* bridge */ /* synthetic */ Object A01() {
            return this.A00;
        }
    }

    public abstract class Segment extends ReentrantLock {
        public volatile int count;
        public final MapMakerInternalMap map;
        public int modCount;
        public final AtomicInteger readCount = new AtomicInteger();
        public volatile AtomicReferenceArray table;
        public int threshold;

        public Segment(MapMakerInternalMap map, int initialCapacity) {
            this.map = map;
            AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(initialCapacity);
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            this.table = atomicReferenceArray;
        }

        public static InterfaceC461320w A00(InterfaceC461320w interfaceC461320w, InterfaceC461320w interfaceC461320w2, Segment segment) {
            int i = segment.count;
            InterfaceC461320w interfaceC461320wB1t = interfaceC461320w2.B1t();
            while (interfaceC461320w != interfaceC461320w2) {
                InterfaceC461320w interfaceC461320wAIZ = segment.map.A05.AIZ(interfaceC461320w, interfaceC461320wB1t, segment);
                if (interfaceC461320wAIZ != null) {
                    interfaceC461320wB1t = interfaceC461320wAIZ;
                } else {
                    i--;
                }
                interfaceC461320w = interfaceC461320w.B1t();
            }
            segment.count = i;
            return interfaceC461320wB1t;
        }

        public static void A01(Segment segment) {
            if (segment.tryLock()) {
                try {
                    segment.A06();
                    segment.readCount.set(0);
                } finally {
                    segment.unlock();
                }
            }
        }

        @NeverInline
        public static void A02(Segment segment) {
            if (segment.tryLock()) {
                try {
                    segment.A06();
                } finally {
                    segment.unlock();
                }
            }
        }

        public InterfaceC461320w A03(Object key, int hash) {
            if (this.count == 0) {
                return null;
            }
            for (InterfaceC461320w interfaceC461320wB1t = (InterfaceC461320w) this.table.get((r1.length() - 1) & hash); interfaceC461320wB1t != null; interfaceC461320wB1t = interfaceC461320wB1t.B1t()) {
                if (interfaceC461320wB1t.ArC() == hash) {
                    Object key2 = interfaceC461320wB1t.getKey();
                    if (key2 == null) {
                        A02(this);
                    } else if (this.map.keyEquivalence.equivalent(key, key2)) {
                        return interfaceC461320wB1t;
                    }
                }
            }
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:114:0x00ed, code lost:
        
            return null;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object A04(int key, Object hash, Object value, boolean onlyIfAbsent) {
            lock();
            try {
                A01(this);
                int i = this.count + 1;
                if (i > this.threshold) {
                    AtomicReferenceArray atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    if (length < 1073741824) {
                        int i2 = this.count;
                        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
                        this.threshold = (atomicReferenceArray2.length() * 3) / 4;
                        int length2 = atomicReferenceArray2.length() - 1;
                        for (int i3 = 0; i3 < length; i3++) {
                            InterfaceC461320w interfaceC461320wB1t = (InterfaceC461320w) atomicReferenceArray.get(i3);
                            if (interfaceC461320wB1t != null) {
                                InterfaceC461320w interfaceC461320wB1t2 = interfaceC461320wB1t.B1t();
                                int iArC = interfaceC461320wB1t.ArC() & length2;
                                if (interfaceC461320wB1t2 == null) {
                                    atomicReferenceArray2.set(iArC, interfaceC461320wB1t);
                                } else {
                                    InterfaceC461320w interfaceC461320w = interfaceC461320wB1t;
                                    do {
                                        int iArC2 = interfaceC461320wB1t2.ArC() & length2;
                                        if (iArC2 != iArC) {
                                            interfaceC461320w = interfaceC461320wB1t2;
                                            iArC = iArC2;
                                        }
                                        interfaceC461320wB1t2 = interfaceC461320wB1t2.B1t();
                                    } while (interfaceC461320wB1t2 != null);
                                    atomicReferenceArray2.set(iArC, interfaceC461320w);
                                    while (interfaceC461320wB1t != interfaceC461320w) {
                                        int iArC3 = interfaceC461320wB1t.ArC() & length2;
                                        InterfaceC461320w interfaceC461320wAIZ = this.map.A05.AIZ(interfaceC461320wB1t, (InterfaceC461320w) atomicReferenceArray2.get(iArC3), this);
                                        if (interfaceC461320wAIZ != null) {
                                            atomicReferenceArray2.set(iArC3, interfaceC461320wAIZ);
                                        } else {
                                            i2--;
                                        }
                                        interfaceC461320wB1t = interfaceC461320wB1t.B1t();
                                    }
                                }
                            }
                        }
                        this.table = atomicReferenceArray2;
                        this.count = i2;
                    }
                    i = this.count + 1;
                }
                AtomicReferenceArray atomicReferenceArray3 = this.table;
                int length3 = (atomicReferenceArray3.length() - 1) & key;
                InterfaceC461320w interfaceC461320w2 = (InterfaceC461320w) atomicReferenceArray3.get(length3);
                InterfaceC461320w interfaceC461320wB1t3 = interfaceC461320w2;
                while (true) {
                    if (interfaceC461320wB1t3 == null) {
                        this.modCount++;
                        InterfaceC461320w interfaceC461320wBlF = this.map.A05.BlF(interfaceC461320w2, this, hash, key);
                        this.map.A05.D63(interfaceC461320wBlF, this, value);
                        atomicReferenceArray3.set(length3, interfaceC461320wBlF);
                        this.count = i;
                        break;
                    }
                    Object key2 = interfaceC461320wB1t3.getKey();
                    if (interfaceC461320wB1t3.ArC() == key && key2 != null && this.map.keyEquivalence.equivalent(hash, key2)) {
                        Object value2 = interfaceC461320wB1t3.getValue();
                        if (value2 != null) {
                            if (!onlyIfAbsent) {
                                C18P.A1F(interfaceC461320wB1t3, this, value);
                            }
                            return value2;
                        }
                        C18P.A1F(interfaceC461320wB1t3, this, value);
                        this.count = this.count;
                    } else {
                        interfaceC461320wB1t3 = interfaceC461320wB1t3.B1t();
                    }
                }
            } finally {
                unlock();
            }
        }

        public void A05() {
            if (this instanceof WeakKeyStrongValueSegment) {
                while (((WeakKeyStrongValueSegment) this).queueForKeys.poll() != null) {
                }
            }
        }

        public void A06() {
        }

        public void A07() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                A01(this);
            }
        }

        public void A08(ReferenceQueue keyReferenceQueue) {
            int i = 0;
            do {
                Object objPoll = keyReferenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                InterfaceC461320w interfaceC461320w = (InterfaceC461320w) objPoll;
                MapMakerInternalMap mapMakerInternalMap = this.map;
                int iArC = interfaceC461320w.ArC();
                Segment segmentA01 = MapMakerInternalMap.A01(mapMakerInternalMap, iArC);
                segmentA01.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = segmentA01.table;
                    int length = iArC & (atomicReferenceArray.length() - 1);
                    InterfaceC461320w interfaceC461320w2 = (InterfaceC461320w) atomicReferenceArray.get(length);
                    InterfaceC461320w interfaceC461320wB1t = interfaceC461320w2;
                    while (true) {
                        if (interfaceC461320wB1t == null) {
                            break;
                        }
                        if (interfaceC461320wB1t == interfaceC461320w) {
                            segmentA01.modCount++;
                            InterfaceC461320w interfaceC461320wA00 = A00(interfaceC461320w2, interfaceC461320wB1t, segmentA01);
                            int i2 = segmentA01.count - 1;
                            atomicReferenceArray.set(length, interfaceC461320wA00);
                            segmentA01.count = i2;
                            break;
                        }
                        interfaceC461320wB1t = interfaceC461320wB1t.B1t();
                    }
                    segmentA01.unlock();
                    i++;
                } catch (Throwable th) {
                    segmentA01.unlock();
                    throw th;
                }
            } while (i != 16);
        }

        public void A09(ReferenceQueue valueReferenceQueue) {
            int i = 0;
            do {
                Object objPoll = valueReferenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                C4CD c4cd = (C4CD) objPoll;
                MapMakerInternalMap mapMakerInternalMap = this.map;
                InterfaceC461320w interfaceC461320wAmU = c4cd.AmU();
                int iArC = interfaceC461320wAmU.ArC();
                Segment segmentA01 = MapMakerInternalMap.A01(mapMakerInternalMap, iArC);
                Object key = interfaceC461320wAmU.getKey();
                segmentA01.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = segmentA01.table;
                    int length = (atomicReferenceArray.length() - 1) & iArC;
                    InterfaceC461320w interfaceC461320w = (InterfaceC461320w) atomicReferenceArray.get(length);
                    InterfaceC461320w interfaceC461320wB1t = interfaceC461320w;
                    while (true) {
                        if (interfaceC461320wB1t == null) {
                            break;
                        }
                        Object key2 = interfaceC461320wB1t.getKey();
                        if (interfaceC461320wB1t.ArC() != iArC || key2 == null || !segmentA01.map.keyEquivalence.equivalent(key, key2)) {
                            interfaceC461320wB1t = interfaceC461320wB1t.B1t();
                        } else if (((InterfaceC76743fx) interfaceC461320wB1t).BMm() == c4cd) {
                            segmentA01.modCount++;
                            InterfaceC461320w interfaceC461320wA00 = A00(interfaceC461320w, interfaceC461320wB1t, segmentA01);
                            int i2 = segmentA01.count - 1;
                            atomicReferenceArray.set(length, interfaceC461320wA00);
                            segmentA01.count = i2;
                        }
                    }
                    segmentA01.unlock();
                    i++;
                } catch (Throwable th) {
                    segmentA01.unlock();
                    throw th;
                }
            } while (i != 16);
        }
    }

    public final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        public static final long serialVersionUID = 3;

        /* JADX WARN: Multi-variable type inference failed */
        private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
            in.defaultReadObject();
            int i = in.readInt();
            C41431rY c41431rY = new C41431rY();
            int i2 = c41431rY.A01;
            Preconditions.checkState(AnonymousClass001.A1P(i2, -1), "initial capacity was already set to %s", i2);
            Preconditions.checkArgument(i >= 0);
            c41431rY.A01 = i;
            c41431rY.A01(this.keyStrength);
            c41431rY.A02(this.valueStrength);
            Equivalence equivalence = this.keyEquivalence;
            Equivalence equivalence2 = c41431rY.A02;
            Preconditions.checkState(AnonymousClass001.A1T(equivalence2), "key equivalence was already set to %s", equivalence2);
            Preconditions.checkNotNull(equivalence);
            c41431rY.A02 = equivalence;
            c41431rY.A05 = true;
            int i3 = this.concurrencyLevel;
            int i4 = c41431rY.A00;
            boolean z = i4 == -1;
            if (!z) {
                Preconditions.checkState(z, "concurrency level was already set to %s", i4);
            } else if (i3 > 0) {
                c41431rY.A00 = i3;
                this.A00 = c41431rY.A00();
                while (true) {
                    Object object = in.readObject();
                    if (object == null) {
                        return;
                    } else {
                        this.A00.put(object, in.readObject());
                    }
                }
            } else {
                Preconditions.checkArgument(false);
            }
            throw C0RU.createAndThrow();
        }

        private Object readResolve() {
            return this.A00;
        }

        private void writeObject(ObjectOutputStream out) throws IOException {
            out.defaultWriteObject();
            out.writeInt(this.A00.size());
            Iterator itA12 = AnonymousClass001.A12(this.A00);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                out.writeObject(entryA13.getKey());
                out.writeObject(entryA13.getValue());
            }
            out.writeObject(null);
        }
    }

    public abstract class Strength extends Enum {
        public static final Strength A00 = new Strength() { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
        };
        public static final Strength A01 = new Strength() { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence A00() {
                return Equivalence.Identity.INSTANCE;
            }
        };

        /* renamed from: com.google.common.collect.MapMakerInternalMap$Strength$1 */
        public enum C04101 extends Strength {
        }

        /* renamed from: com.google.common.collect.MapMakerInternalMap$Strength$2 */
        public enum C04112 extends Strength {
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public Equivalence A00() {
                return Equivalence.Identity.INSTANCE;
            }
        }

        public Strength(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public Equivalence A00() {
            return Equivalence.Equals.INSTANCE;
        }
    }

    /* loaded from: classes10.dex */
    public final class StrongKeyStrongValueSegment extends Segment {
    }

    /* loaded from: classes4.dex */
    public final class StrongKeyWeakValueSegment extends Segment {
        public final ReferenceQueue queueForValues;

        public StrongKeyWeakValueSegment(MapMakerInternalMap map, int initialCapacity) {
            super(map, initialCapacity);
            this.queueForValues = new ReferenceQueue();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void A05() {
            while (this.queueForValues.poll() != null) {
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void A06() {
            A09(this.queueForValues);
        }
    }

    /* loaded from: classes10.dex */
    public final class WeakKeyDummyValueSegment extends Segment {
        public ReferenceQueue queueForKeys;

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void A05() {
            while (this.queueForKeys.poll() != null) {
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void A06() {
            A08(this.queueForKeys);
        }
    }

    public final class WeakKeyStrongValueSegment extends Segment {
        public final ReferenceQueue queueForKeys;

        public WeakKeyStrongValueSegment(MapMakerInternalMap map, int initialCapacity) {
            super(map, initialCapacity);
            this.queueForKeys = new ReferenceQueue();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void A06() {
            A08(this.queueForKeys);
        }
    }

    /* loaded from: classes10.dex */
    public final class WeakKeyWeakValueSegment extends Segment {
        public ReferenceQueue queueForKeys;
        public ReferenceQueue queueForValues;

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void A05() {
            while (this.queueForKeys.poll() != null) {
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void A06() {
            A08(this.queueForKeys);
            A09(this.queueForValues);
        }
    }

    public MapMakerInternalMap(C41431rY builder, InterfaceC88594Ax entryHelper) {
        int i = builder.A00;
        int iMin = Math.min(i == -1 ? 4 : i, 65536);
        this.concurrencyLevel = iMin;
        Equivalence equivalence = builder.A02;
        Strength strength = builder.A03;
        this.keyEquivalence = equivalence != null ? equivalence : (strength == null ? Strength.A00 : strength).A00();
        this.A05 = entryHelper;
        int i2 = builder.A01;
        int iMin2 = Math.min(i2 == -1 ? 16 : i2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int i3 = 0;
        int i4 = 1;
        int i5 = 1;
        int i6 = 0;
        while (i5 < iMin) {
            i6++;
            i5 <<= 1;
        }
        this.A04 = 32 - i6;
        this.A03 = i5 - 1;
        this.A06 = new Segment[i5];
        int i7 = iMin2 / i5;
        while (i4 < (i5 * i7 < iMin2 ? i7 + 1 : i7)) {
            i4 <<= 1;
        }
        while (true) {
            Segment[] segmentArr = this.A06;
            if (i3 >= segmentArr.length) {
                return;
            }
            segmentArr[i3] = this.A05.BlM(this, i4);
            i3++;
        }
    }

    public MapMakerInternalMap(Equivalence equivalence, InterfaceC88594Ax interfaceC88594Ax) {
        int iMin = Math.min(4, 65536);
        this.concurrencyLevel = iMin;
        Strength strength = Strength.A01;
        this.keyEquivalence = equivalence;
        this.A05 = interfaceC88594Ax;
        int iMin2 = Math.min(16, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int i = 0;
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i3 < iMin) {
            i4++;
            i3 <<= 1;
        }
        this.A04 = 32 - i4;
        this.A03 = i3 - 1;
        this.A06 = new Segment[i3];
        int i5 = iMin2 / i3;
        while (i2 < (i3 * i5 < iMin2 ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        while (true) {
            Segment[] segmentArr = this.A06;
            if (i >= segmentArr.length) {
                return;
            }
            segmentArr[i] = this.A05.BlM(this, i2);
            i++;
        }
    }

    public static int A00(MapMakerInternalMap mapMakerInternalMap, Object obj) {
        int iDoHash = obj == null ? 0 : mapMakerInternalMap.keyEquivalence.doHash(obj);
        int i = iDoHash + ((iDoHash << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = i4 + (i4 << 2) + (i4 << 14);
        return i5 ^ (i5 >>> 16);
    }

    public static Segment A01(MapMakerInternalMap mapMakerInternalMap, int i) {
        return mapMakerInternalMap.A06[(i >>> mapMakerInternalMap.A04) & mapMakerInternalMap.A03];
    }

    private void readObject(ObjectInputStream in) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Segment[] segmentArr = this.A06;
        int length = segmentArr.length;
        for (int i = 0; i < length; i++) {
            Segment segment = segmentArr[i];
            if (segment.count != 0) {
                segment.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = segment.table;
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    segment.A05();
                    segment.readCount.set(0);
                    segment.modCount++;
                    segment.count = 0;
                } finally {
                    segment.unlock();
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        InterfaceC461320w interfaceC461320wA03;
        if (key == null) {
            return false;
        }
        int iA00 = A00(this, key);
        Segment segmentA01 = A01(this, iA00);
        try {
            boolean z = false;
            if (segmentA01.count != 0 && (interfaceC461320wA03 = segmentA01.A03(key, iA00)) != null) {
                if (interfaceC461320wA03.getValue() != null) {
                    z = true;
                }
            }
            return z;
        } finally {
            segmentA01.A07();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        Object value2;
        if (value == null) {
            return false;
        }
        Segment[] segmentArr = this.A06;
        long j = -1;
        int i = 0;
        do {
            long j2 = 0;
            for (Segment segment : segmentArr) {
                AtomicReferenceArray atomicReferenceArray = segment.table;
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    for (InterfaceC461320w interfaceC461320wB1t = (InterfaceC461320w) atomicReferenceArray.get(i2); interfaceC461320wB1t != null; interfaceC461320wB1t = interfaceC461320wB1t.B1t()) {
                        if (interfaceC461320wB1t.getKey() == null || (value2 = interfaceC461320wB1t.getValue()) == null) {
                            Segment.A02(segment);
                        } else if (this.A05.DKG().A00().equivalent(value, value2)) {
                            return true;
                        }
                    }
                }
                j2 += segment.modCount;
            }
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
        } while (i < 3);
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.A01;
        if (set != null) {
            return set;
        }
        AbstractSet<Map.Entry<K, V>> abstractSet = new AbstractSet<Map.Entry<K, V>>() { // from class: X.3bb
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                Map.Entry entry;
                Object key;
                MapMakerInternalMap mapMakerInternalMap;
                V v;
                return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && (v = (mapMakerInternalMap = this.A00).get(key)) != null && mapMakerInternalMap.A05.DKG().A00().equivalent(entry.getValue(), v);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new AbstractC64172vU() { // from class: X.37j
                    {
                        super(this.A00);
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                Map.Entry entry;
                Object key;
                return (o instanceof Map.Entry) && (key = (entry = (Map.Entry) o).getKey()) != null && this.A00.remove(key, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }
        };
        this.A01 = abstractSet;
        return abstractSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object key) {
        if (key == null) {
            return null;
        }
        int iA00 = A00(this, key);
        Segment segmentA01 = A01(this, iA00);
        try {
            InterfaceC461320w interfaceC461320wA03 = segmentA01.A03(key, iA00);
            if (interfaceC461320wA03 == null) {
                return null;
            }
            Object value = interfaceC461320wA03.getValue();
            if (value == null) {
                Segment.A02(segmentA01);
            }
            return value;
        } finally {
            segmentA01.A07();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] segmentArr = this.A06;
        long j = 0;
        int i = 0;
        while (true) {
            int length = segmentArr.length;
            if (i >= length) {
                if (j != 0) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            if (segmentArr[i2].count != 0) {
                                break;
                            }
                            j -= segmentArr[i2].modCount;
                            i2++;
                        } else if (j == 0) {
                        }
                    }
                }
                return true;
            }
            if (segmentArr[i].count != 0) {
                break;
            }
            j += segmentArr[i].modCount;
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
        AbstractSet<K> abstractSet = new AbstractSet<K>() { // from class: X.4cK
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                return this.A00.containsKey(o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                return this.A00.isEmpty();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                final MapMakerInternalMap mapMakerInternalMap = this.A00;
                return new AbstractC64172vU() { // from class: X.4cL
                    {
                        super(this.A00);
                    }

                    @Override // p000X.AbstractC64172vU, java.util.Iterator
                    public Object next() {
                        C94874cM c94874cM = this.A05;
                        if (c94874cM == null) {
                            throw new NoSuchElementException();
                        }
                        this.A04 = c94874cM;
                        AbstractC64172vU.A00(this);
                        return this.A04.getKey();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                return this.A00.remove(o) != 0;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }
        };
        this.A02 = abstractSet;
        return abstractSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object key, Object value) {
        if (key == null) {
            Preconditions.checkNotNull(key);
        } else {
            if (value != null) {
                int iA00 = A00(this, key);
                return A01(this, iA00).A04(iA00, key, value, false);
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
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(value);
        int iA00 = A00(this, key);
        return A01(this, iA00).A04(iA00, key, value, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x003b, code lost:
    
        r2 = r1.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x003f, code lost:
    
        if (r2 != null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0049, code lost:
    
        if (p000X.AnonymousClass001.A1T(r1.getValue()) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x004b, code lost:
    
        r4.modCount++;
        r1 = com.google.common.collect.MapMakerInternalMap.Segment.A00(r6, r1, r4);
        r0 = r4.count - 1;
        r5.set(r3, r1);
        r4.count = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0067, code lost:
    
        return r2;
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
        Segment segmentA01 = A01(this, iA00);
        segmentA01.lock();
        try {
            Segment.A01(segmentA01);
            AtomicReferenceArray atomicReferenceArray = segmentA01.table;
            int length = (atomicReferenceArray.length() - 1) & iA00;
            InterfaceC461320w interfaceC461320w = (InterfaceC461320w) atomicReferenceArray.get(length);
            InterfaceC461320w interfaceC461320wB1t = interfaceC461320w;
            while (true) {
                if (interfaceC461320wB1t == null) {
                    break;
                }
                Object key2 = interfaceC461320wB1t.getKey();
                if (interfaceC461320wB1t.ArC() == iA00 && key2 != null && segmentA01.map.keyEquivalence.equivalent(key, key2)) {
                    break;
                }
                interfaceC461320wB1t = interfaceC461320wB1t.B1t();
            }
            return null;
        } finally {
            segmentA01.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0071, code lost:
    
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
        Segment segmentA01 = A01(this, iA00);
        segmentA01.lock();
        try {
            Segment.A01(segmentA01);
            AtomicReferenceArray atomicReferenceArray = segmentA01.table;
            int length = (atomicReferenceArray.length() - 1) & iA00;
            InterfaceC461320w interfaceC461320w = (InterfaceC461320w) atomicReferenceArray.get(length);
            InterfaceC461320w interfaceC461320wB1t = interfaceC461320w;
            while (true) {
                if (interfaceC461320wB1t == null) {
                    break;
                }
                Object key2 = interfaceC461320wB1t.getKey();
                if (interfaceC461320wB1t.ArC() == iA00 && key2 != null && segmentA01.map.keyEquivalence.equivalent(key, key2)) {
                    Object value2 = interfaceC461320wB1t.getValue();
                    if (value2 != null) {
                        C18P.A1F(interfaceC461320wB1t, segmentA01, value);
                        return value2;
                    }
                    if (AnonymousClass001.A1T(interfaceC461320wB1t.getValue())) {
                        segmentA01.modCount++;
                        InterfaceC461320w interfaceC461320wA00 = Segment.A00(interfaceC461320w, interfaceC461320wB1t, segmentA01);
                        int i = segmentA01.count - 1;
                        atomicReferenceArray.set(length, interfaceC461320wA00);
                        segmentA01.count = i;
                    }
                } else {
                    interfaceC461320wB1t = interfaceC461320wB1t.B1t();
                }
            }
        } finally {
            segmentA01.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (int i = 0; i < this.A06.length; i++) {
            j += r5[i].count;
        }
        return C1TD.A01(j);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.A00;
        if (collection != null) {
            return collection;
        }
        AbstractCollection<V> abstractCollection = new AbstractCollection<V>() { // from class: X.3bX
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
                return new AbstractC64172vU() { // from class: X.37k
                    public C37k() {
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

    public Object writeReplace() {
        InterfaceC88594Ax interfaceC88594Ax = this.A05;
        Strength strengthBd0 = interfaceC88594Ax.Bd0();
        Strength strengthDKG = interfaceC88594Ax.DKG();
        Equivalence equivalence = this.keyEquivalence;
        Equivalence equivalenceA00 = interfaceC88594Ax.DKG().A00();
        int i = this.concurrencyLevel;
        SerializationProxy serializationProxy = new SerializationProxy();
        serializationProxy.keyStrength = strengthBd0;
        serializationProxy.valueStrength = strengthDKG;
        serializationProxy.keyEquivalence = equivalence;
        serializationProxy.valueEquivalence = equivalenceA00;
        serializationProxy.concurrencyLevel = i;
        serializationProxy.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializationProxy;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x004f, code lost:
    
        if (r3.map.A05.DKG().A00().equivalent(r12, r1.getValue()) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0057, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x005d, code lost:
    
        if (r1.getValue() != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x005f, code lost:
    
        r3.modCount++;
        r1 = com.google.common.collect.MapMakerInternalMap.Segment.A00(r5, r1, r3);
        r0 = r3.count - 1;
        r4.set(r2, r1);
        r3.count = r0;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean remove(Object key, Object value) {
        boolean z;
        if (key != null && value != null) {
            int iA00 = A00(this, key);
            Segment segmentA01 = A01(this, iA00);
            segmentA01.lock();
            try {
                Segment.A01(segmentA01);
                AtomicReferenceArray atomicReferenceArray = segmentA01.table;
                int length = (atomicReferenceArray.length() - 1) & iA00;
                InterfaceC461320w interfaceC461320w = (InterfaceC461320w) atomicReferenceArray.get(length);
                InterfaceC461320w interfaceC461320wB1t = interfaceC461320w;
                while (true) {
                    z = false;
                    if (interfaceC461320wB1t == null) {
                        break;
                    }
                    Object key2 = interfaceC461320wB1t.getKey();
                    if (interfaceC461320wB1t.ArC() == iA00 && key2 != null && segmentA01.map.keyEquivalence.equivalent(key, key2)) {
                        break;
                    }
                    interfaceC461320wB1t = interfaceC461320wB1t.B1t();
                }
                return z;
            } finally {
                segmentA01.unlock();
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0083, code lost:
    
        return false;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean replace(Object key, Object oldValue, Object newValue) {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(newValue);
        if (oldValue != null) {
            int iA00 = A00(this, key);
            Segment segmentA01 = A01(this, iA00);
            segmentA01.lock();
            try {
                Segment.A01(segmentA01);
                AtomicReferenceArray atomicReferenceArray = segmentA01.table;
                int length = (atomicReferenceArray.length() - 1) & iA00;
                InterfaceC461320w interfaceC461320w = (InterfaceC461320w) atomicReferenceArray.get(length);
                InterfaceC461320w interfaceC461320wB1t = interfaceC461320w;
                while (true) {
                    if (interfaceC461320wB1t == null) {
                        break;
                    }
                    Object key2 = interfaceC461320wB1t.getKey();
                    if (interfaceC461320wB1t.ArC() == iA00 && key2 != null && segmentA01.map.keyEquivalence.equivalent(key, key2)) {
                        Object value = interfaceC461320wB1t.getValue();
                        if (value == null) {
                            if (interfaceC461320wB1t.getValue() == null) {
                                segmentA01.modCount++;
                                InterfaceC461320w interfaceC461320wA00 = Segment.A00(interfaceC461320w, interfaceC461320wB1t, segmentA01);
                                int i = segmentA01.count - 1;
                                atomicReferenceArray.set(length, interfaceC461320wA00);
                                segmentA01.count = i;
                            }
                        } else if (segmentA01.map.A05.DKG().A00().equivalent(oldValue, value)) {
                            C18P.A1F(interfaceC461320wB1t, segmentA01, newValue);
                            return true;
                        }
                    } else {
                        interfaceC461320wB1t = interfaceC461320wB1t.B1t();
                    }
                }
            } finally {
                segmentA01.unlock();
            }
        } else {
            return false;
        }
    }
}
