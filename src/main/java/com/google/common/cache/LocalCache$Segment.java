package com.google.common.cache;

import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.cache.LocalCache$Segment;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.ReferenceQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import p000X.AnonymousClass001;
import p000X.AnonymousClass441;
import p000X.C0RU;
import p000X.C1E5;
import p000X.C1FZ;
import p000X.C1Ws;
import p000X.C2XA;
import p000X.C31841Wu;
import p000X.C3Jf;
import p000X.C54712cD;
import p000X.C54772cK;
import p000X.C62382s8;
import p000X.C74453bB;
import p000X.ConcurrentMapC31751Wg;
import p000X.EnumC31791Wm;
import p000X.EnumC31821Wq;
import p000X.EnumC54762cJ;
import p000X.EnumC55982el;
import p000X.InterfaceC89394Ex;
import p000X.InterfaceC90194Is;

/* loaded from: classes2.dex */
public final class LocalCache$Segment extends ReentrantLock {
    public final Queue accessQueue;
    public volatile int count;
    public final ReferenceQueue keyReferenceQueue;
    public final ConcurrentMapC31751Wg map;
    public final long maxSegmentWeight;
    public int modCount;
    public final AtomicInteger readCount = new AtomicInteger();
    public final Queue recencyQueue;
    public final InterfaceC90194Is statsCounter;
    public volatile AtomicReferenceArray table;
    public int threshold;
    public long totalWeight;
    public final ReferenceQueue valueReferenceQueue;
    public final Queue writeQueue;

    public LocalCache$Segment(InterfaceC90194Is map, ConcurrentMapC31751Wg initialCapacity, int maxSegmentWeight, long statsCounter) {
        boolean z;
        Queue concurrentLinkedQueue;
        this.map = initialCapacity;
        this.maxSegmentWeight = statsCounter;
        if (map == null) {
            Preconditions.checkNotNull(map);
            throw C0RU.createAndThrow();
        }
        this.statsCounter = map;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(maxSegmentWeight);
        int length = (atomicReferenceArray.length() * 3) / 4;
        this.threshold = length;
        if (this.map.A0J == EnumC31821Wq.A01 && length == this.maxSegmentWeight) {
            this.threshold = length + 1;
        }
        this.table = atomicReferenceArray;
        EnumC31791Wm enumC31791Wm = initialCapacity.A0G;
        EnumC31791Wm enumC31791Wm2 = EnumC31791Wm.A00;
        this.keyReferenceQueue = enumC31791Wm != enumC31791Wm2 ? new ReferenceQueue() : null;
        this.valueReferenceQueue = initialCapacity.A0H != enumC31791Wm2 ? new ReferenceQueue() : null;
        if (initialCapacity.A06 > 0 || initialCapacity.A08 >= 0) {
            z = true;
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
        } else {
            z = false;
            concurrentLinkedQueue = ConcurrentMapC31751Wg.A0N;
        }
        this.recencyQueue = concurrentLinkedQueue;
        this.writeQueue = initialCapacity.A07 > 0 ? new C2XA() : ConcurrentMapC31751Wg.A0N;
        this.accessQueue = z ? new C31841Wu() : ConcurrentMapC31751Wg.A0N;
    }

    public static AnonymousClass441 A00(LocalCache$Segment first, InterfaceC89394Ex entry, AnonymousClass441 key, AnonymousClass441 hash, EnumC55982el value, Object valueReference, Object cause) {
        A0I(first, value, valueReference, cause, entry.BOZ());
        first.writeQueue.remove(hash);
        first.accessQueue.remove(hash);
        if (entry.BYo()) {
            entry.BmX(null);
            return key;
        }
        int i = first.count;
        AnonymousClass441 anonymousClass441B1s = hash.B1s();
        while (key != hash) {
            AnonymousClass441 anonymousClass441A03 = first.A03(key, anonymousClass441B1s);
            if (anonymousClass441A03 != null) {
                anonymousClass441B1s = anonymousClass441A03;
            } else {
                first.A0J(key);
                i--;
            }
            key = key.B1s();
        }
        first.count = i;
        return anonymousClass441B1s;
    }

    public static AnonymousClass441 A01(LocalCache$Segment localCache$Segment, Object obj, int i) {
        for (AnonymousClass441 anonymousClass441B1s = (AnonymousClass441) localCache$Segment.table.get((r1.length() - 1) & i); anonymousClass441B1s != null; anonymousClass441B1s = anonymousClass441B1s.B1s()) {
            if (anonymousClass441B1s.ArC() == i) {
                Object key = anonymousClass441B1s.getKey();
                if (key == null) {
                    localCache$Segment.A09();
                } else if (localCache$Segment.map.A0A.equivalent(obj, key)) {
                    return anonymousClass441B1s;
                }
            }
        }
        return null;
    }

    public static AnonymousClass441 A02(LocalCache$Segment localCache$Segment, Object obj, int i, long j) {
        AnonymousClass441 anonymousClass441A01 = A01(localCache$Segment, obj, i);
        if (anonymousClass441A01 != null) {
            if (!localCache$Segment.map.A02(anonymousClass441A01, j)) {
                return anonymousClass441A01;
            }
            if (localCache$Segment.tryLock()) {
                try {
                    localCache$Segment.A0A(j);
                    return null;
                } finally {
                    localCache$Segment.unlock();
                }
            }
        }
        return null;
    }

    private AnonymousClass441 A03(AnonymousClass441 original, AnonymousClass441 newNext) {
        InterfaceC89394Ex interfaceC89394ExBMl;
        Object obj;
        Object key = original.getKey();
        if (key == null || ((obj = (interfaceC89394ExBMl = original.BMl()).get()) == null && interfaceC89394ExBMl.BV1())) {
            return null;
        }
        C62382s8 c62382s8 = (C62382s8) this.map.A0F;
        int i = c62382s8.f158$t;
        AnonymousClass441 anonymousClass441A01 = c62382s8.A01(this, newNext, key, original.ArC());
        switch (i) {
            case 1:
            case 5:
                C1Ws.A00(original, anonymousClass441A01);
                break;
            case 3:
            case 7:
                C1Ws.A00(original, anonymousClass441A01);
            case 2:
            case 6:
                anonymousClass441A01.D6u(original.BP8());
                AnonymousClass441 anonymousClass441B7G = original.B7G();
                anonymousClass441B7G.D1n(anonymousClass441A01);
                anonymousClass441A01.D3W(anonymousClass441B7G);
                AnonymousClass441 anonymousClass441B1z = original.B1z();
                anonymousClass441A01.D1n(anonymousClass441B1z);
                anonymousClass441B1z.D3W(anonymousClass441A01);
                EnumC54762cJ enumC54762cJ = EnumC54762cJ.A01;
                original.D1n(enumC54762cJ);
                original.D3W(enumC54762cJ);
                break;
        }
        anonymousClass441A01.D65(interfaceC89394ExBMl.AId(anonymousClass441A01, obj, this.valueReferenceQueue));
        return anonymousClass441A01;
    }

    public static Object A04(C54712cD c54712cD, LocalCache$Segment localCache$Segment, ListenableFuture listenableFuture, Object obj, int i) throws Throwable {
        Object objA00;
        try {
            objA00 = C1FZ.A00(listenableFuture);
        } catch (Throwable th) {
            th = th;
            objA00 = null;
        }
        try {
            if (objA00 == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("CacheLoader returned null for key ");
                sbA0k.append(obj);
                throw new C74453bB(AnonymousClass001.A0e(".", sbA0k));
            }
            Stopwatch stopwatch = c54712cD.A00;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            timeUnit.convert(stopwatch.isRunning ? stopwatch.ticker.read() - stopwatch.startTick : 0L, timeUnit);
            localCache$Segment.lock();
            try {
                long j = localCache$Segment.map.A0C.read();
                A0D(localCache$Segment, j);
                int i2 = localCache$Segment.count + 1;
                if (i2 > localCache$Segment.threshold) {
                    localCache$Segment.A08();
                    i2 = localCache$Segment.count + 1;
                }
                AtomicReferenceArray atomicReferenceArray = localCache$Segment.table;
                int length = i & (atomicReferenceArray.length() - 1);
                AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
                AnonymousClass441 anonymousClass441A01 = anonymousClass441;
                while (true) {
                    if (anonymousClass441A01 != null) {
                        Object key = anonymousClass441A01.getKey();
                        if (anonymousClass441A01.ArC() == i && key != null && localCache$Segment.map.A0A.equivalent(obj, key)) {
                            InterfaceC89394Ex interfaceC89394ExBMl = anonymousClass441A01.BMl();
                            Object obj2 = interfaceC89394ExBMl.get();
                            if (c54712cD == interfaceC89394ExBMl || (obj2 == null && interfaceC89394ExBMl != ConcurrentMapC31751Wg.A0M)) {
                                localCache$Segment.modCount++;
                                if (c54712cD.A02.BV1()) {
                                    A0I(localCache$Segment, obj2 == null ? EnumC55982el.A00 : EnumC55982el.A03, obj, obj2, c54712cD.A02.BOZ());
                                    i2--;
                                }
                                A0H(localCache$Segment, anonymousClass441A01, objA00, j);
                            } else {
                                A0I(localCache$Segment, EnumC55982el.A03, obj, objA00, 0);
                            }
                        } else {
                            anonymousClass441A01 = anonymousClass441A01.B1s();
                        }
                    } else {
                        A0B(localCache$Segment);
                        C1Ws c1Ws = localCache$Segment.map.A0F;
                        if (obj == null) {
                            Preconditions.checkNotNull(obj);
                            throw C0RU.createAndThrow();
                        }
                        anonymousClass441A01 = c1Ws.A01(localCache$Segment, anonymousClass441, obj, i);
                        A0H(localCache$Segment, anonymousClass441A01, objA00, j);
                        atomicReferenceArray.set(length, anonymousClass441A01);
                    }
                }
                localCache$Segment.count = i2;
                A0E(localCache$Segment, anonymousClass441A01);
                return objA00;
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (objA00 == null) {
                Stopwatch stopwatch2 = c54712cD.A00;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                timeUnit2.convert(stopwatch2.isRunning ? stopwatch2.ticker.read() - stopwatch2.startTick : 0L, timeUnit2);
                localCache$Segment.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray2 = localCache$Segment.table;
                    int length2 = (atomicReferenceArray2.length() - 1) & i;
                    AnonymousClass441 anonymousClass441B1s = (AnonymousClass441) atomicReferenceArray2.get(length2);
                    AnonymousClass441 anonymousClass441B1s2 = anonymousClass441B1s;
                    while (true) {
                        if (anonymousClass441B1s2 == null) {
                            break;
                        }
                        Object key2 = anonymousClass441B1s2.getKey();
                        if (anonymousClass441B1s2.ArC() != i || key2 == null || !localCache$Segment.map.A0A.equivalent(obj, key2)) {
                            anonymousClass441B1s2 = anonymousClass441B1s2.B1s();
                        } else if (anonymousClass441B1s2.BMl() == c54712cD) {
                            if (c54712cD.A02.BV1()) {
                                anonymousClass441B1s2.D65(c54712cD.A02);
                            } else {
                                int i3 = localCache$Segment.count;
                                AnonymousClass441 anonymousClass441B1s3 = anonymousClass441B1s2.B1s();
                                while (anonymousClass441B1s != anonymousClass441B1s2) {
                                    AnonymousClass441 anonymousClass441A03 = localCache$Segment.A03(anonymousClass441B1s, anonymousClass441B1s3);
                                    if (anonymousClass441A03 != null) {
                                        anonymousClass441B1s3 = anonymousClass441A03;
                                    } else {
                                        localCache$Segment.A0J(anonymousClass441B1s);
                                        i3--;
                                    }
                                    anonymousClass441B1s = anonymousClass441B1s.B1s();
                                }
                                localCache$Segment.count = i3;
                                atomicReferenceArray2.set(length2, anonymousClass441B1s3);
                            }
                        }
                    }
                } finally {
                    localCache$Segment.unlock();
                    A0C(localCache$Segment);
                }
            }
            throw th;
        }
    }

    public static Object A05(LocalCache$Segment localCache$Segment, InterfaceC89394Ex interfaceC89394Ex, AnonymousClass441 anonymousClass441, Object obj) {
        if (!interfaceC89394Ex.BYo()) {
            throw new AssertionError();
        }
        Preconditions.checkState(!Thread.holdsLock(anonymousClass441), "Recursive load of: %s", obj);
        Object objDLH = interfaceC89394Ex.DLH();
        if (objDLH != null) {
            A0G(localCache$Segment, anonymousClass441, localCache$Segment.map.A0C.read());
            return objDLH;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CacheLoader returned null for key ");
        sbA0k.append(obj);
        throw new C74453bB(AnonymousClass001.A0e(".", sbA0k));
    }

    private void A06() {
        while (true) {
            Object objPoll = this.recencyQueue.poll();
            if (objPoll == null) {
                return;
            }
            if (this.accessQueue.contains(objPoll)) {
                this.accessQueue.add(objPoll);
            }
        }
    }

    private void A07() {
        EnumC31791Wm enumC31791Wm = this.map.A0G;
        EnumC31791Wm enumC31791Wm2 = EnumC31791Wm.A00;
        if (enumC31791Wm != enumC31791Wm2) {
            int i = 0;
            do {
                Object objPoll = this.keyReferenceQueue.poll();
                if (objPoll == null) {
                    break;
                }
                AnonymousClass441 anonymousClass441 = (AnonymousClass441) objPoll;
                ConcurrentMapC31751Wg concurrentMapC31751Wg = this.map;
                int iArC = anonymousClass441.ArC();
                LocalCache$Segment localCache$SegmentA01 = ConcurrentMapC31751Wg.A01(concurrentMapC31751Wg, iArC);
                localCache$SegmentA01.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = localCache$SegmentA01.table;
                    int length = (atomicReferenceArray.length() - 1) & iArC;
                    AnonymousClass441 anonymousClass4412 = (AnonymousClass441) atomicReferenceArray.get(length);
                    AnonymousClass441 anonymousClass441B1s = anonymousClass4412;
                    while (true) {
                        if (anonymousClass441B1s == null) {
                            break;
                        }
                        if (anonymousClass441B1s == anonymousClass441) {
                            A0B(localCache$SegmentA01);
                            AnonymousClass441 anonymousClass441A00 = A00(localCache$SegmentA01, anonymousClass441B1s.BMl(), anonymousClass4412, anonymousClass441B1s, EnumC55982el.A00, anonymousClass441B1s.getKey(), anonymousClass441B1s.BMl().get());
                            int i2 = localCache$SegmentA01.count - 1;
                            atomicReferenceArray.set(length, anonymousClass441A00);
                            localCache$SegmentA01.count = i2;
                            break;
                        }
                        anonymousClass441B1s = anonymousClass441B1s.B1s();
                    }
                    localCache$SegmentA01.unlock();
                    A0C(localCache$SegmentA01);
                    i++;
                } catch (Throwable th) {
                    localCache$SegmentA01.unlock();
                    A0C(localCache$SegmentA01);
                    throw th;
                }
            } while (i != 16);
        }
        if (this.map.A0H != enumC31791Wm2) {
            int i3 = 0;
            do {
                Object objPoll2 = this.valueReferenceQueue.poll();
                if (objPoll2 == null) {
                    return;
                }
                InterfaceC89394Ex interfaceC89394Ex = (InterfaceC89394Ex) objPoll2;
                ConcurrentMapC31751Wg concurrentMapC31751Wg2 = this.map;
                AnonymousClass441 anonymousClass441AmT = interfaceC89394Ex.AmT();
                int iArC2 = anonymousClass441AmT.ArC();
                LocalCache$Segment localCache$SegmentA012 = ConcurrentMapC31751Wg.A01(concurrentMapC31751Wg2, iArC2);
                Object key = anonymousClass441AmT.getKey();
                localCache$SegmentA012.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray2 = localCache$SegmentA012.table;
                    int length2 = (atomicReferenceArray2.length() - 1) & iArC2;
                    AnonymousClass441 anonymousClass4413 = (AnonymousClass441) atomicReferenceArray2.get(length2);
                    AnonymousClass441 anonymousClass441B1s2 = anonymousClass4413;
                    while (true) {
                        if (anonymousClass441B1s2 == null) {
                            break;
                        }
                        Object key2 = anonymousClass441B1s2.getKey();
                        if (anonymousClass441B1s2.ArC() != iArC2 || key2 == null || !localCache$SegmentA012.map.A0A.equivalent(key, key2)) {
                            anonymousClass441B1s2 = anonymousClass441B1s2.B1s();
                        } else if (anonymousClass441B1s2.BMl() == interfaceC89394Ex) {
                            A0B(localCache$SegmentA012);
                            AnonymousClass441 anonymousClass441A002 = A00(localCache$SegmentA012, interfaceC89394Ex, anonymousClass4413, anonymousClass441B1s2, EnumC55982el.A00, key2, interfaceC89394Ex.get());
                            int i4 = localCache$SegmentA012.count - 1;
                            atomicReferenceArray2.set(length2, anonymousClass441A002);
                            localCache$SegmentA012.count = i4;
                        }
                    }
                    i3++;
                } finally {
                    localCache$SegmentA012.unlock();
                    if (!localCache$SegmentA012.isHeldByCurrentThread()) {
                        A0C(localCache$SegmentA012);
                    }
                }
            } while (i3 != 16);
        }
    }

    private void A08() {
        AtomicReferenceArray atomicReferenceArray = this.table;
        int length = atomicReferenceArray.length();
        if (length < 1073741824) {
            int i = this.count;
            AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
            this.threshold = (atomicReferenceArray2.length() * 3) / 4;
            int length2 = atomicReferenceArray2.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                AnonymousClass441 anonymousClass441B1s = (AnonymousClass441) atomicReferenceArray.get(i2);
                if (anonymousClass441B1s != null) {
                    AnonymousClass441 anonymousClass441B1s2 = anonymousClass441B1s.B1s();
                    int iArC = anonymousClass441B1s.ArC() & length2;
                    if (anonymousClass441B1s2 == null) {
                        atomicReferenceArray2.set(iArC, anonymousClass441B1s);
                    } else {
                        AnonymousClass441 anonymousClass441 = anonymousClass441B1s;
                        do {
                            int iArC2 = anonymousClass441B1s2.ArC() & length2;
                            if (iArC2 != iArC) {
                                anonymousClass441 = anonymousClass441B1s2;
                                iArC = iArC2;
                            }
                            anonymousClass441B1s2 = anonymousClass441B1s2.B1s();
                        } while (anonymousClass441B1s2 != null);
                        atomicReferenceArray2.set(iArC, anonymousClass441);
                        while (anonymousClass441B1s != anonymousClass441) {
                            int iArC3 = anonymousClass441B1s.ArC() & length2;
                            AnonymousClass441 anonymousClass441A03 = A03(anonymousClass441B1s, (AnonymousClass441) atomicReferenceArray2.get(iArC3));
                            if (anonymousClass441A03 != null) {
                                atomicReferenceArray2.set(iArC3, anonymousClass441A03);
                            } else {
                                A0J(anonymousClass441B1s);
                                i--;
                            }
                            anonymousClass441B1s = anonymousClass441B1s.B1s();
                        }
                    }
                }
            }
            this.table = atomicReferenceArray2;
            this.count = i;
        }
    }

    @NeverInline
    private void A09() {
        if (tryLock()) {
            try {
                A07();
            } finally {
                unlock();
            }
        }
    }

    private void A0A(long now) {
        AnonymousClass441 anonymousClass441;
        AnonymousClass441 anonymousClass4412;
        A06();
        do {
            anonymousClass441 = (AnonymousClass441) this.writeQueue.peek();
            if (anonymousClass441 == null || !this.map.A02(anonymousClass441, now)) {
                do {
                    anonymousClass4412 = (AnonymousClass441) this.accessQueue.peek();
                    if (anonymousClass4412 == null || !this.map.A02(anonymousClass4412, now)) {
                        return;
                    }
                } while (A0K(anonymousClass4412, EnumC55982el.A01, anonymousClass4412.ArC()));
                throw new AssertionError();
            }
        } while (A0K(anonymousClass441, EnumC55982el.A01, anonymousClass441.ArC()));
        throw new AssertionError();
    }

    @NeverInline
    public static void A0B(LocalCache$Segment localCache$Segment) {
        localCache$Segment.modCount++;
    }

    public static void A0C(LocalCache$Segment localCache$Segment) {
        if (localCache$Segment.isHeldByCurrentThread()) {
            return;
        }
        ConcurrentMapC31751Wg concurrentMapC31751Wg = localCache$Segment.map;
        while (true) {
            C54772cK c54772cK = (C54772cK) concurrentMapC31751Wg.A0K.poll();
            if (c54772cK == null) {
                return;
            }
            try {
                concurrentMapC31751Wg.A0I.CP2(c54772cK);
            } catch (Throwable th) {
                ConcurrentMapC31751Wg.A0O.log(Level.WARNING, "Exception thrown by removal listener", th);
            }
        }
    }

    public static void A0D(LocalCache$Segment localCache$Segment, long j) {
        if (localCache$Segment.tryLock()) {
            try {
                localCache$Segment.A07();
                localCache$Segment.A0A(j);
                localCache$Segment.readCount.set(0);
            } finally {
                localCache$Segment.unlock();
            }
        }
    }

    public static void A0E(LocalCache$Segment localCache$Segment, AnonymousClass441 anonymousClass441) {
        if (localCache$Segment.map.A08 >= 0) {
            localCache$Segment.A06();
            if (anonymousClass441.BMl().BOZ() > localCache$Segment.maxSegmentWeight) {
                if (!localCache$Segment.A0K(anonymousClass441, EnumC55982el.A04, anonymousClass441.ArC())) {
                    throw new AssertionError();
                }
            }
            while (localCache$Segment.totalWeight > localCache$Segment.maxSegmentWeight) {
                for (AnonymousClass441 anonymousClass4412 : localCache$Segment.accessQueue) {
                    if (anonymousClass4412.BMl().BOZ() > 0) {
                        if (!localCache$Segment.A0K(anonymousClass4412, EnumC55982el.A04, anonymousClass4412.ArC())) {
                            throw new AssertionError();
                        }
                    }
                }
                throw new AssertionError();
            }
        }
    }

    public static void A0F(LocalCache$Segment localCache$Segment, AnonymousClass441 anonymousClass441, long j) {
        if (localCache$Segment.map.A06 > 0) {
            anonymousClass441.Cvw(j);
        }
        localCache$Segment.accessQueue.add(anonymousClass441);
    }

    public static void A0G(LocalCache$Segment localCache$Segment, AnonymousClass441 anonymousClass441, long j) {
        if (localCache$Segment.map.A06 > 0) {
            anonymousClass441.Cvw(j);
        }
        localCache$Segment.recencyQueue.add(anonymousClass441);
    }

    public static void A0H(LocalCache$Segment entry, AnonymousClass441 key, Object value, long now) {
        InterfaceC89394Ex interfaceC89394ExBMl = key.BMl();
        key.D65(entry.map.A0H.A01(entry, key, value));
        entry.A06();
        entry.totalWeight++;
        if (entry.map.A06 > 0) {
            key.Cvw(now);
        }
        ConcurrentMapC31751Wg concurrentMapC31751Wg = entry.map;
        if (concurrentMapC31751Wg.A07 > 0 || concurrentMapC31751Wg.A09 > 0) {
            key.D6u(now);
        }
        entry.accessQueue.add(key);
        entry.writeQueue.add(key);
        interfaceC89394ExBMl.BmX(value);
    }

    public static void A0I(LocalCache$Segment key, EnumC55982el hash, Object value, Object weight, int cause) {
        key.totalWeight -= cause;
        if (key.map.A0K != ConcurrentMapC31751Wg.A0N) {
            key.map.A0K.offer(new C54772cK(hash, value, weight));
        }
    }

    @NeverInline
    private void A0J(AnonymousClass441 entry) {
        Object key = entry.getKey();
        entry.ArC();
        A0I(this, EnumC55982el.A00, key, entry.BMl().get(), entry.BMl().BOZ());
        this.writeQueue.remove(entry);
        this.accessQueue.remove(entry);
    }

    private boolean A0K(AnonymousClass441 entry, EnumC55982el hash, int cause) {
        AtomicReferenceArray atomicReferenceArray = this.table;
        int length = (atomicReferenceArray.length() - 1) & cause;
        AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
        for (AnonymousClass441 anonymousClass441B1s = anonymousClass441; anonymousClass441B1s != null; anonymousClass441B1s = anonymousClass441B1s.B1s()) {
            if (anonymousClass441B1s == entry) {
                this.modCount++;
                AnonymousClass441 anonymousClass441A00 = A00(this, anonymousClass441B1s.BMl(), anonymousClass441, anonymousClass441B1s, hash, anonymousClass441B1s.getKey(), anonymousClass441B1s.BMl().get());
                int i = this.count - 1;
                atomicReferenceArray.set(length, anonymousClass441A00);
                this.count = i;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
    
        r9.count = r0;
        A0E(r9, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b7, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0L(int key, Object hash, Object value, boolean onlyIfAbsent) {
        int i;
        lock();
        try {
            long j = this.map.A0C.read();
            A0D(this, j);
            if (this.count + 1 > this.threshold) {
                A08();
            }
            AtomicReferenceArray atomicReferenceArray = this.table;
            int length = key & (atomicReferenceArray.length() - 1);
            AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
            AnonymousClass441 anonymousClass441A01 = anonymousClass441;
            while (true) {
                if (anonymousClass441A01 == null) {
                    this.modCount++;
                    anonymousClass441A01 = this.map.A0F.A01(this, anonymousClass441, hash, key);
                    A0H(this, anonymousClass441A01, value, j);
                    atomicReferenceArray.set(length, anonymousClass441A01);
                    i = this.count + 1;
                    break;
                }
                Object key2 = anonymousClass441A01.getKey();
                if (anonymousClass441A01.ArC() == key && key2 != null && this.map.A0A.equivalent(hash, key2)) {
                    InterfaceC89394Ex interfaceC89394ExBMl = anonymousClass441A01.BMl();
                    Object obj = interfaceC89394ExBMl.get();
                    if (obj != null) {
                        if (onlyIfAbsent) {
                            A0F(this, anonymousClass441A01, j);
                        } else {
                            this.modCount++;
                            A0I(this, EnumC55982el.A03, hash, obj, interfaceC89394ExBMl.BOZ());
                            A0H(this, anonymousClass441A01, value, j);
                            A0E(this, anonymousClass441A01);
                        }
                        return obj;
                    }
                    A0B(this);
                    if (interfaceC89394ExBMl.BV1()) {
                        A0I(this, EnumC55982el.A00, hash, obj, interfaceC89394ExBMl.BOZ());
                        A0H(this, anonymousClass441A01, value, j);
                        i = this.count;
                    } else {
                        A0H(this, anonymousClass441A01, value, j);
                        i = this.count + 1;
                    }
                } else {
                    anonymousClass441A01 = anonymousClass441A01.B1s();
                }
            }
        } finally {
            unlock();
            A0C(this);
        }
    }

    public Object A0M(C3Jf key, final Object hash, final int loader, boolean checkTime) {
        final C54712cD c54712cD;
        lock();
        try {
            long j = this.map.A0C.read();
            A0D(this, j);
            AtomicReferenceArray atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & loader;
            AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
            AnonymousClass441 anonymousClass441B1s = anonymousClass441;
            while (true) {
                if (anonymousClass441B1s != null) {
                    Object key2 = anonymousClass441B1s.getKey();
                    if (anonymousClass441B1s.ArC() == loader && key2 != null && this.map.A0A.equivalent(hash, key2)) {
                        InterfaceC89394Ex interfaceC89394ExBMl = anonymousClass441B1s.BMl();
                        if (!interfaceC89394ExBMl.BYo() && (!checkTime || j - anonymousClass441B1s.BP8() >= this.map.A09)) {
                            this.modCount++;
                            c54712cD = new C54712cD(interfaceC89394ExBMl);
                            anonymousClass441B1s.D65(c54712cD);
                        }
                        unlock();
                        A0C(this);
                        c54712cD = null;
                    } else {
                        anonymousClass441B1s = anonymousClass441B1s.B1s();
                    }
                } else {
                    A0B(this);
                    c54712cD = new C54712cD();
                    C1Ws c1Ws = this.map.A0F;
                    if (hash == null) {
                        Preconditions.checkNotNull(hash);
                        throw C0RU.createAndThrow();
                    }
                    AnonymousClass441 anonymousClass441A01 = c1Ws.A01(this, anonymousClass441, hash, loader);
                    anonymousClass441A01.D65(c54712cD);
                    atomicReferenceArray.set(length, anonymousClass441A01);
                }
            }
            Object objA00 = null;
            if (c54712cD == null) {
                return null;
            }
            final ListenableFuture listenableFutureA00 = c54712cD.A00(key, hash);
            listenableFutureA00.addListener(new Runnable() { // from class: X.2cO
                public static final String __redex_internal_original_name = "LocalCache$Segment$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    LocalCache$Segment localCache$Segment = this;
                    Object obj = hash;
                    int i = loader;
                    C54712cD c54712cD2 = c54712cD;
                    try {
                        LocalCache$Segment.A04(c54712cD2, localCache$Segment, listenableFutureA00, obj, i);
                    } catch (Throwable th) {
                        ConcurrentMapC31751Wg.A0O.log(Level.WARNING, "Exception thrown during refresh", th);
                        c54712cD2.A01.setException(th);
                    }
                }
            }, C1E5.A01);
            if (listenableFutureA00.isDone()) {
                try {
                    objA00 = C1FZ.A00(listenableFutureA00);
                    return objA00;
                } catch (Throwable unused) {
                }
            }
            return objA00;
        } finally {
            unlock();
            A0C(this);
        }
    }

    public Object A0N(AnonymousClass441 entry, long now) {
        Object obj;
        if (entry.getKey() == null || (obj = entry.BMl().get()) == null) {
            A09();
        } else {
            if (!this.map.A02(entry, now)) {
                return obj;
            }
            if (tryLock()) {
                try {
                    A0A(now);
                    return null;
                } finally {
                    unlock();
                }
            }
        }
        return null;
    }

    public Object A0O(Object key, int hash) {
        long j;
        AnonymousClass441 anonymousClass441A02;
        Object objA0M;
        try {
            if (this.count != 0 && (anonymousClass441A02 = A02(this, key, hash, (j = this.map.A0C.read()))) != null) {
                Object obj = anonymousClass441A02.BMl().get();
                if (obj != null) {
                    A0G(this, anonymousClass441A02, j);
                    Object key2 = anonymousClass441A02.getKey();
                    ConcurrentMapC31751Wg concurrentMapC31751Wg = this.map;
                    C3Jf c3Jf = concurrentMapC31751Wg.A0E;
                    if (concurrentMapC31751Wg.A09 <= 0 || j - anonymousClass441A02.BP8() <= this.map.A09 || anonymousClass441A02.BMl().BYo() || (objA0M = A0M(c3Jf, key2, hash, true)) == null) {
                        objA0M = obj;
                    }
                    return objA0M;
                }
                A09();
            }
            return null;
        } finally {
            A0P();
        }
    }

    public void A0P() {
        if ((this.readCount.incrementAndGet() & 63) == 0) {
            A0D(this, this.map.A0C.read());
            A0C(this);
        }
    }
}
