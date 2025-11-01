package p000X;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.1kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ConcurrentMapC38041kn<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    public static final int A03;
    public static final int A04;
    public static final long serialVersionUID = 1;
    public transient Collection A00;
    public transient Set A01;
    public transient Set A02;
    public final AtomicLong capacity;
    public final int concurrencyLevel;
    public final ConcurrentMap data;
    public final AtomicLongArray readBufferDrainAtWriteCount;
    public final long[] readBufferReadCount;
    public final AtomicLongArray readBufferWriteCount;
    public final AtomicReferenceArray readBuffers;
    public final Lock evictionLock = new ReentrantLock();
    public final AtomicLong weightedSize = new AtomicLong();
    public final C38051ko evictionDeque = new C38051ko();
    public final Queue writeBuffer = new ConcurrentLinkedQueue();
    public final AtomicReference drainStatus = new AtomicReference(EnumC38061kp.A01);

    static {
        int iMin = Math.min(4, 1 << (32 - Integer.numberOfLeadingZeros(Runtime.getRuntime().availableProcessors() - 1)));
        A03 = iMin;
        A04 = iMin - 1;
    }

    public ConcurrentMapC38041kn(long j, int i, int i2) {
        this.concurrencyLevel = i;
        this.capacity = new AtomicLong(Math.min(j, 9223372034707292160L));
        this.data = new ConcurrentHashMap(i2, 0.75f, i);
        int i3 = A03;
        this.readBufferReadCount = new long[i3];
        this.readBufferWriteCount = new AtomicLongArray(i3);
        this.readBufferDrainAtWriteCount = new AtomicLongArray(i3);
        this.readBuffers = new AtomicReferenceArray(i3 * 16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object A00(Object obj, Object obj2, boolean z) {
        C39261nC c39261nC;
        int i;
        if (obj == null) {
            throw new NullPointerException();
        }
        if (obj2 == null) {
            throw new NullPointerException();
        }
        C39261nC c39261nC2 = new C39261nC(obj2, 1);
        final C39241nA c39241nA = new C39241nA(c39261nC2, obj);
        while (true) {
            C39241nA c39241nA2 = (C39241nA) this.data.putIfAbsent(c39241nA.key, c39241nA);
            if (c39241nA2 == null) {
                A03(new Runnable(c39241nA, this) { // from class: X.1nD
                    public static final String __redex_internal_original_name = "PrivateMaxEntriesMap$AddTask";
                    public final C39241nA A00;
                    public final /* synthetic */ ConcurrentMapC38041kn A01;

                    {
                        this.A01 = this;
                        this.A00 = c39241nA;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ConcurrentMapC38041kn concurrentMapC38041kn = this.A01;
                        AtomicLong atomicLong = concurrentMapC38041kn.weightedSize;
                        atomicLong.lazySet(atomicLong.get() + 1);
                        C39241nA c39241nA3 = this.A00;
                        if (((C39261nC) c39241nA3.get()).A00 > 0) {
                            C38051ko c38051ko = concurrentMapC38041kn.evictionDeque;
                            if (!c38051ko.A05(c39241nA3)) {
                                C38051ko.A03(c39241nA3, c38051ko);
                            }
                            concurrentMapC38041kn.A04();
                        }
                    }
                });
                return null;
            }
            if (z) {
                A02(c39241nA2);
                c39261nC = (C39261nC) c39241nA2.get();
                break;
            }
            do {
                c39261nC = (C39261nC) c39241nA2.get();
                i = c39261nC.A00;
                if (i > 0) {
                }
            } while (!c39241nA2.compareAndSet(c39261nC, c39261nC2));
            int i2 = 1 - i;
            if (i2 == 0) {
                A02(c39241nA2);
            } else {
                A03(new C3ZU(c39241nA2, this, i2));
            }
        }
        return c39261nC.A01;
    }

    private void A01() {
        if (this.evictionLock.tryLock()) {
            try {
                AtomicReference atomicReference = this.drainStatus;
                EnumC38061kp enumC38061kp = EnumC38061kp.A02;
                atomicReference.lazySet(enumC38061kp);
                int id = (int) Thread.currentThread().getId();
                int i = A03 + id;
                while (id < i) {
                    int i2 = A04 & id;
                    long j = this.readBufferWriteCount.get(i2);
                    int i3 = 0;
                    do {
                        int i4 = (i2 * 16) + ((int) (this.readBufferReadCount[i2] & 15));
                        C39241nA c39241nA = (C39241nA) this.readBuffers.get(i4);
                        if (c39241nA != null) {
                            this.readBuffers.lazySet(i4, null);
                            C38051ko c38051ko = this.evictionDeque;
                            if (c38051ko.A05(c39241nA) && c39241nA != c38051ko.A01) {
                                C38051ko.A04(c39241nA, c38051ko);
                                C38051ko.A03(c39241nA, c38051ko);
                            }
                            long[] jArr = this.readBufferReadCount;
                            jArr[i2] = jArr[i2] + 1;
                            i3++;
                        }
                        this.readBufferDrainAtWriteCount.lazySet(i2, j);
                        id++;
                    } while (i3 < 8);
                    this.readBufferDrainAtWriteCount.lazySet(i2, j);
                    id++;
                }
                int i5 = 0;
                do {
                    Runnable runnable = (Runnable) this.writeBuffer.poll();
                    if (runnable == null) {
                        break;
                    }
                    runnable.run();
                    i5++;
                } while (i5 < 16);
                C1GT.A00(this.drainStatus, enumC38061kp, EnumC38061kp.A01);
                this.evictionLock.unlock();
            } catch (Throwable th) {
                C1GT.A00(this.drainStatus, EnumC38061kp.A02, EnumC38061kp.A01);
                this.evictionLock.unlock();
                throw th;
            }
        }
    }

    private void A02(C39241nA c39241nA) {
        int id = A04 & ((int) Thread.currentThread().getId());
        long j = this.readBufferWriteCount.get(id);
        this.readBufferWriteCount.lazySet(id, 1 + j);
        this.readBuffers.lazySet((id * 16) + ((int) (15 & j)), c39241nA);
        if (((EnumC38061kp) this.drainStatus.get()).A00(j - this.readBufferDrainAtWriteCount.get(id) < 4)) {
            A01();
        }
    }

    private void A03(Runnable runnable) {
        this.writeBuffer.add(runnable);
        this.drainStatus.lazySet(EnumC38061kp.A03);
        A01();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Proxy required");
    }

    public void A04() {
        while (this.weightedSize.get() > this.capacity.get()) {
            C38051ko c38051ko = this.evictionDeque;
            C39241nA c39241nA = (C39241nA) (c38051ko.isEmpty() ? null : C38051ko.A00(c38051ko));
            if (c39241nA == null) {
                return;
            }
            this.data.remove(c39241nA.key, c39241nA);
            A05(c39241nA);
        }
    }

    public void A05(C39241nA c39241nA) {
        C39261nC c39261nC;
        do {
            c39261nC = (C39261nC) c39241nA.get();
        } while (!c39241nA.compareAndSet(c39261nC, new C39261nC(c39261nC.A01, 0)));
        AtomicLong atomicLong = this.weightedSize;
        atomicLong.lazySet(atomicLong.get() - Math.abs(c39261nC.A00));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.evictionLock.lock();
        while (true) {
            try {
                C38051ko c38051ko = this.evictionDeque;
                C39241nA c39241nA = (C39241nA) (c38051ko.isEmpty() ? null : C38051ko.A00(c38051ko));
                if (c39241nA == null) {
                    break;
                }
                this.data.remove(c39241nA.key, c39241nA);
                A05(c39241nA);
            } finally {
                this.evictionLock.unlock();
            }
        }
        for (int i = 0; i < this.readBuffers.length(); i++) {
            this.readBuffers.lazySet(i, null);
        }
        while (true) {
            Runnable runnable = (Runnable) this.writeBuffer.poll();
            if (runnable == null) {
                return;
            } else {
                runnable.run();
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.data.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
        Iterator itA0u = C18O.A0u(this.data);
        while (itA0u.hasNext()) {
            if (((C39261nC) ((AtomicReference) itA0u.next()).get()).A01.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.A01;
        if (set != null) {
            return set;
        }
        AbstractSet<Map.Entry<K, V>> abstractSet = new AbstractSet<Map.Entry<K, V>>() { // from class: X.3tG
            public final ConcurrentMapC38041kn A00;

            {
                this.A00 = this.A01;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public /* bridge */ /* synthetic */ boolean add(Object obj) {
                throw AnonymousClass001.A0q("ConcurrentLinkedHashMap does not allow add to be called on entrySet()");
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                AtomicReference atomicReference = (AtomicReference) this.A00.data.get(entry.getKey());
                return atomicReference != null && ((C39261nC) atomicReference.get()).A01.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                final ConcurrentMapC38041kn concurrentMapC38041kn = this.A01;
                return new Iterator() { // from class: X.3tH
                    public C39241nA A00;
                    public final Iterator A01;

                    {
                        this.A01 = this.A02.data.values().iterator();
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.A01.hasNext();
                    }

                    @Override // java.util.Iterator
                    public /* bridge */ /* synthetic */ Object next() {
                        final C39241nA c39241nA = (C39241nA) this.A01.next();
                        this.A00 = c39241nA;
                        final ConcurrentMapC38041kn concurrentMapC38041kn2 = this.A02;
                        return new AbstractMap.SimpleEntry(c39241nA, concurrentMapC38041kn2) { // from class: X.3tT
                            public static final long serialVersionUID = 1;
                            public final /* synthetic */ ConcurrentMapC38041kn this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c39241nA.key, ((C39261nC) c39241nA.get()).A01);
                                this.this$0 = concurrentMapC38041kn2;
                            }

                            @Override // java.util.AbstractMap.SimpleEntry, java.util.Map.Entry
                            public Object setValue(Object obj) {
                                this.this$0.put(getKey(), obj);
                                return super.setValue(obj);
                            }

                            public Object writeReplace() {
                                return new AbstractMap.SimpleEntry(this);
                            }
                        };
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        C39241nA c39241nA = this.A00;
                        boolean zA1S = AnonymousClass001.A1S(c39241nA);
                        int i = ConcurrentMapC38041kn.A04;
                        if (!zA1S) {
                            throw new IllegalStateException();
                        }
                        this.A02.remove(c39241nA.key);
                        this.A00 = null;
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.A00.remove(entry.getKey(), entry.getValue());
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
    public Object get(Object obj) {
        C39241nA c39241nA = (C39241nA) this.data.get(obj);
        if (c39241nA == null) {
            return null;
        }
        A02(c39241nA);
        return ((C39261nC) c39241nA.get()).A01;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.data.isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        Set set = this.A02;
        if (set != null) {
            return set;
        }
        AbstractSet<K> abstractSet = new AbstractSet<K>() { // from class: X.3bc
            public final ConcurrentMapC38041kn A00;

            {
                this.A00 = this.A01;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return this.A01.containsKey(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new Iterator() { // from class: X.3aY
                    public Object A00;
                    public final Iterator A01;

                    {
                        this.A01 = C18O.A0v(this.A02.data);
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.A01.hasNext();
                    }

                    @Override // java.util.Iterator
                    public Object next() {
                        Object next = this.A01.next();
                        this.A00 = next;
                        return next;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        Object obj = this.A00;
                        boolean zA1S = AnonymousClass001.A1S(obj);
                        int i = ConcurrentMapC38041kn.A04;
                        if (!zA1S) {
                            throw new IllegalStateException();
                        }
                        this.A02.remove(obj);
                        this.A00 = null;
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                return this.A00.remove(obj) != 0;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.A00.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray(Object[] objArr) {
                return this.A00.data.keySet().toArray(objArr);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return this.A00.data.keySet().toArray();
            }
        };
        this.A02 = abstractSet;
        return abstractSet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return A00(obj, obj2, false);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object putIfAbsent(Object obj, Object obj2) {
        return A00(obj, obj2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        C39261nC c39261nC;
        int i;
        C39241nA c39241nA = (C39241nA) this.data.remove(obj);
        if (c39241nA == null) {
            return null;
        }
        do {
            c39261nC = (C39261nC) c39241nA.get();
            i = c39261nC.A00;
            if (i <= 0) {
                break;
            }
        } while (!c39241nA.compareAndSet(c39261nC, new C39261nC(c39261nC.A01, -i)));
        A03(new RunnableC73313Yf(c39241nA, this));
        return ((C39261nC) c39241nA.get()).A01;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public Object replace(Object obj, Object obj2) {
        C39261nC c39261nC;
        int i;
        if (obj == null) {
            throw new NullPointerException();
        }
        if (obj2 == null) {
            throw new NullPointerException();
        }
        C39261nC c39261nC2 = new C39261nC(obj2, 1);
        C39241nA c39241nA = (C39241nA) this.data.get(obj);
        if (c39241nA != null) {
            do {
                c39261nC = (C39261nC) c39241nA.get();
                i = c39261nC.A00;
                if (i > 0) {
                }
            } while (!c39241nA.compareAndSet(c39261nC, c39261nC2));
            int i2 = 1 - i;
            if (i2 == 0) {
                A02(c39241nA);
            } else {
                A03(new C3ZU(c39241nA, this, i2));
            }
            return c39261nC.A01;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.data.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.A00;
        if (collection != null) {
            return collection;
        }
        AbstractCollection<V> abstractCollection = new AbstractCollection<V>() { // from class: X.3bV
            @Override // java.util.AbstractCollection, java.util.Collection
            public void clear() {
                this.A00.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean contains(Object obj) {
                return this.A00.containsValue(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                return new Iterator() { // from class: X.3aZ
                    public C39241nA A00;
                    public final Iterator A01;

                    {
                        this.A01 = C18O.A0u(this.A02.data);
                    }

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.A01.hasNext();
                    }

                    @Override // java.util.Iterator
                    public Object next() {
                        C39241nA c39241nA = (C39241nA) this.A01.next();
                        this.A00 = c39241nA;
                        return ((C39261nC) c39241nA.get()).A01;
                    }

                    @Override // java.util.Iterator
                    public void remove() {
                        C39241nA c39241nA = this.A00;
                        boolean zA1S = AnonymousClass001.A1S(c39241nA);
                        int i = ConcurrentMapC38041kn.A04;
                        if (!zA1S) {
                            throw new IllegalStateException();
                        }
                        this.A02.remove(c39241nA.key);
                        this.A00 = null;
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
        C72623Vm c72623Vm = new C72623Vm();
        c72623Vm.concurrencyLevel = this.concurrencyLevel;
        c72623Vm.data = new HashMap(this);
        c72623Vm.capacity = this.capacity.get();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72623Vm;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        C39241nA c39241nA = (C39241nA) this.data.get(obj);
        if (c39241nA == null || obj2 == null) {
            return false;
        }
        C39261nC c39261nC = (C39261nC) c39241nA.get();
        do {
            Object obj3 = c39261nC.A01;
            if (obj2 != obj3 && !obj3.equals(obj2)) {
                return false;
            }
            int i = c39261nC.A00;
            if (i > 0 && c39241nA.compareAndSet(c39261nC, new C39261nC(c39261nC.A01, -i))) {
                if (!this.data.remove(obj, c39241nA)) {
                    return false;
                }
                A03(new RunnableC73313Yf(c39241nA, this));
                return true;
            }
            c39261nC = (C39261nC) c39241nA.get();
        } while (c39261nC.A00 > 0);
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, Object obj2, Object obj3) {
        C39261nC c39261nC;
        int i;
        Object obj4;
        if (obj != null) {
            if (obj2 != null) {
                if (obj3 != null) {
                    C39261nC c39261nC2 = new C39261nC(obj3, 1);
                    C39241nA c39241nA = (C39241nA) this.data.get(obj);
                    if (c39241nA != null) {
                        do {
                            c39261nC = (C39261nC) c39241nA.get();
                            i = c39261nC.A00;
                            if (i <= 0 || (obj2 != (obj4 = c39261nC.A01) && !obj4.equals(obj2))) {
                            }
                        } while (!c39241nA.compareAndSet(c39261nC, c39261nC2));
                        int i2 = 1 - i;
                        if (i2 == 0) {
                            A02(c39241nA);
                            return true;
                        }
                        A03(new C3ZU(c39241nA, this, i2));
                        return true;
                    }
                    return false;
                }
                throw new NullPointerException();
            }
            throw new NullPointerException();
        }
        throw new NullPointerException();
    }
}
