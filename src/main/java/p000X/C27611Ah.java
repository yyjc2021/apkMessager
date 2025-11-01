package p000X;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1Ah */
/* loaded from: classes2.dex */
public class C27611Ah<T> extends AbstractCollection<T> implements Set<T> {
    public static final Object A07 = new Object();
    public Object[] A01;
    public final C45U A02;
    public final int[] A04;
    public volatile boolean A06 = true;
    public final ThreadLocal A03 = new ThreadLocal();
    public int A00 = 0;
    public volatile C4IS A05 = new C4IS() { // from class: X.1Ai
        public C27621Ai() {
        }

        @Override // p000X.C4IS
        public Object get(int i) {
            return C17L.A03(i, this.A00.A02, null);
        }
    };

    public C27611Ah(C45U c45u, int[] iArr) {
        this.A02 = c45u.BBz();
        this.A04 = iArr;
        this.A01 = new Object[iArr.length];
    }

    public int[] A01() {
        return this.A04;
    }

    public C4IS A02(int i) {
        return this.A05;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (obj == null) {
                if (next == null) {
                    return true;
                }
            } else if (obj.equals(next)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new Iterator() { // from class: X.1Al
            public final AtomicInteger A00 = new AtomicInteger(0);

            public C27651Al() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.A00.get() < this.A01.size();
            }

            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:94:0x0076
                	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                */
            @Override // java.util.Iterator
            public java.lang.Object next() {
                /*
                    r8 = this;
                    X.1Ah r7 = r8.A01
                    java.util.concurrent.atomic.AtomicInteger r0 = r8.A00
                    int r6 = r0.getAndIncrement()
                    int r0 = r7.size()
                    if (r6 >= r0) goto La2
                    java.lang.Object[] r5 = r7.A01
                    monitor-enter(r5)
                    int r1 = r7.A00     // Catch: java.lang.Throwable -> L9f
                    if (r6 < r1) goto L79
                    java.lang.Object r0 = p000X.C27611Ah.A07     // Catch: java.lang.Throwable -> L9f
                    r5[r6] = r0     // Catch: java.lang.Throwable -> L9f
                    int r0 = r1 + 1
                    r7.A00 = r0     // Catch: java.lang.Throwable -> L9f
                    java.lang.ThreadLocal r4 = r7.A03     // Catch: java.lang.Throwable -> L9f
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L9f
                    r4.set(r0)     // Catch: java.lang.Throwable -> L9f
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L9f
                    r3 = 0
                    X.4IS r1 = r7.A02(r6)     // Catch: java.lang.Throwable -> L40 java.lang.IllegalArgumentException -> L51
                    int[] r0 = r7.A04     // Catch: java.lang.Throwable -> L40 java.lang.IllegalArgumentException -> L51
                    r0 = r0[r6]     // Catch: java.lang.Throwable -> L40 java.lang.IllegalArgumentException -> L51
                    java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L40 java.lang.IllegalArgumentException -> L51
                    monitor-enter(r5)
                    r4.set(r3)     // Catch: java.lang.Throwable -> L3d
                    r5[r6] = r1     // Catch: java.lang.Throwable -> L3d
                    r5.notifyAll()     // Catch: java.lang.Throwable -> L3d
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L3d
                    return r1
                L3d:
                    r0 = move-exception
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L3d
                    throw r0
                L40:
                    r2 = move-exception
                    java.lang.String r1 = "Exception thrown while injecting bindingId "
                    int[] r0 = r7.A04     // Catch: java.lang.Throwable -> L6a
                    r0 = r0[r6]     // Catch: java.lang.Throwable -> L6a
                    java.lang.String r0 = p000X.AbstractC10760Rg.A0V(r1, r0)     // Catch: java.lang.Throwable -> L6a
                    X.3b6 r1 = new X.3b6     // Catch: java.lang.Throwable -> L6a
                    r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L6a
                    goto L69
                L51:
                    r2 = move-exception
                    java.lang.String r1 = "Invalid binding id %d"
                    int[] r0 = r7.A04     // Catch: java.lang.Throwable -> L6a
                    r0 = r0[r6]     // Catch: java.lang.Throwable -> L6a
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L6a
                    java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L6a
                    java.lang.String r0 = java.lang.String.format(r1, r0)     // Catch: java.lang.Throwable -> L6a
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L6a
                    r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L6a
                L69:
                    throw r1     // Catch: java.lang.Throwable -> L6a
                L6a:
                    r0 = move-exception
                    monitor-enter(r5)
                    r4.set(r3)     // Catch: java.lang.Throwable -> L76
                    r5[r6] = r3     // Catch: java.lang.Throwable -> L76
                    r5.notifyAll()     // Catch: java.lang.Throwable -> L76
                L74:
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
                    goto L78
                L76:
                    r0 = move-exception
                    goto L74
                L78:
                    throw r0
                L79:
                    r1 = r5[r6]     // Catch: java.lang.Throwable -> L9f
                    java.lang.Object r0 = p000X.C27611Ah.A07     // Catch: java.lang.Throwable -> L9f
                    if (r1 != r0) goto L9d
                    java.lang.ThreadLocal r0 = r7.A03     // Catch: java.lang.Throwable -> L9f
                    java.lang.Object r1 = r0.get()     // Catch: java.lang.Throwable -> L9f
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L9f
                    if (r1 == r0) goto L96
                    r5.wait()     // Catch: java.lang.InterruptedException -> L8d java.lang.Throwable -> L9f
                    goto L79
                L8d:
                    r0 = move-exception
                    p000X.AnonymousClass001.A16()     // Catch: java.lang.Throwable -> L9f
                    java.lang.RuntimeException r0 = p000X.AnonymousClass001.A0U(r0)     // Catch: java.lang.Throwable -> L9f
                    goto L9c
                L96:
                    java.lang.String r0 = "Circular dependency detected while injecting an ultralight set."
                    java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0P(r0)     // Catch: java.lang.Throwable -> L9f
                L9c:
                    throw r0     // Catch: java.lang.Throwable -> L9f
                L9d:
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L9f
                    return r1
                L9f:
                    r0 = move-exception
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L9f
                    throw r0
                La2:
                    java.util.NoSuchElementException r0 = p000X.AnonymousClass001.A14()
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: p000X.C27651Al.next():java.lang.Object");
            }

            @Override // java.util.Iterator
            public void remove() {
                throw AnonymousClass001.A0p();
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A01.length;
    }
}
