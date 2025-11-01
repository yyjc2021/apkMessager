package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.1ut */
/* loaded from: classes2.dex */
public class C43121ut implements InterfaceC43091uq {
    public final int A00;
    public volatile /* synthetic */ Object _closeCause$volatile;
    public volatile /* synthetic */ long bufferEnd$volatile;
    public volatile /* synthetic */ Object bufferEndSegment$volatile;
    public volatile /* synthetic */ Object closeHandler$volatile;
    public volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public volatile /* synthetic */ Object receiveSegment$volatile;
    public volatile /* synthetic */ long receivers$volatile;
    public volatile /* synthetic */ Object sendSegment$volatile;
    public volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public static final /* synthetic */ AtomicLongFieldUpdater A04 = AtomicLongFieldUpdater.newUpdater(C43121ut.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A03 = AtomicLongFieldUpdater.newUpdater(C43121ut.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A01 = AtomicLongFieldUpdater.newUpdater(C43121ut.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater A02 = AtomicLongFieldUpdater.newUpdater(C43121ut.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A09 = AtomicReferenceFieldUpdater.newUpdater(C43121ut.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A08 = AtomicReferenceFieldUpdater.newUpdater(C43121ut.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A06 = AtomicReferenceFieldUpdater.newUpdater(C43121ut.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A05 = AtomicReferenceFieldUpdater.newUpdater(C43121ut.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A07 = AtomicReferenceFieldUpdater.newUpdater(C43121ut.class, Object.class, "closeHandler$volatile");

    public C43121ut(int i) {
        this.A00 = i;
        if (i < 0) {
            throw AbstractC10760Rg.A05("Invalid channel capacity: ", ", should be >=0", i);
        }
        int i2 = AbstractC43131uu.A01;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = A01.get(this);
        C43141uv c43141uv = new C43141uv(this, null, 3, 0L);
        this.sendSegment$volatile = c43141uv;
        this.receiveSegment$volatile = c43141uv;
        this.bufferEndSegment$volatile = A0D() ? AbstractC43131uu.A02 : c43141uv;
        this._closeCause$volatile = AbstractC43131uu.A0C;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0017, code lost:
    
        if (r11.A0E(r14) != false) goto L80;
     */
    /* JADX WARN: Path cross not found for [B:76:0x0009, B:138:?], limit reached: 66 */
    /* JADX WARN: Removed duplicated region for block: B:135:0x004b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x0081 -> B:89:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x0048 -> B:80:0x0019). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x004f -> B:81:0x001f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A00(Object obj, Object obj2, C43121ut c43121ut, C43141uv c43141uv, int i, long j, boolean z) {
        boolean z2;
        Object obj3;
        int i2;
        AtomicReferenceArray atomicReferenceArray = c43141uv.A01;
        int i3 = i * 2;
        atomicReferenceArray.set(i3, obj);
        if (!z) {
            int i4 = i3 + 1;
            Object obj4 = atomicReferenceArray.get(i4);
            z2 = true;
            i2 = 1;
            if (obj4 != null) {
                if (obj4 instanceof InterfaceC88844Cg) {
                    atomicReferenceArray.set(i3, null);
                    if (c43121ut.A0F(obj4, obj)) {
                        atomicReferenceArray.set(i4, AbstractC43131uu.A07);
                        return 0;
                    }
                    C0AO c0ao = AbstractC43131uu.A09;
                    if (atomicReferenceArray.getAndSet(i4, c0ao) == c0ao) {
                        return 5;
                    }
                }
                c43141uv.A09(i, z2);
                return 5;
            }
            obj3 = null;
        }
        do {
            int i5 = i3 + 1;
            Object obj5 = atomicReferenceArray.get(i5);
            z2 = true;
            i2 = 1;
            i2 = 1;
            if (obj5 == null) {
                if (obj5 != AbstractC43131uu.A0B) {
                    C0AO c0ao2 = AbstractC43131uu.A09;
                    if (obj5 == c0ao2 || obj5 == AbstractC43131uu.A0E) {
                        atomicReferenceArray.set(i3, null);
                        return 5;
                    }
                    if (obj5 == AbstractC43131uu.A04) {
                        atomicReferenceArray.set(i3, null);
                        c43121ut.BVu();
                        return 4;
                    }
                    atomicReferenceArray.set(i3, null);
                    if (obj5 instanceof C5LJ) {
                        obj5 = ((C5LJ) obj5).A00;
                    }
                    if (c43121ut.A0F(obj5, obj)) {
                        atomicReferenceArray.set(i5, AbstractC43131uu.A07);
                        return 0;
                    }
                    if (atomicReferenceArray.getAndSet(i5, c0ao2) == c0ao2) {
                        return 5;
                    }
                    c43141uv.A09(i, z2);
                    return 5;
                }
                boolean zA0A = c43141uv.A0A(i, obj5, AbstractC43131uu.A03);
                if (zA0A) {
                    return i2;
                }
                int i52 = i3 + 1;
                Object obj52 = atomicReferenceArray.get(i52);
                z2 = true;
                i2 = 1;
                i2 = 1;
                if (obj52 == null) {
                    obj3 = null;
                    if (c43121ut.A0E(j)) {
                        if (!z) {
                            zA0A = c43141uv.A0A(i, obj3, AbstractC43131uu.A03);
                            if (zA0A) {
                            }
                            int i522 = i3 + 1;
                            Object obj522 = atomicReferenceArray.get(i522);
                            z2 = true;
                            i2 = 1;
                            i2 = 1;
                            if (obj522 == null) {
                            }
                        }
                    } else if (!z) {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c43141uv.A0A(i, obj3, obj2)) {
                            return 2;
                        }
                        int i5222 = i3 + 1;
                        Object obj5222 = atomicReferenceArray.get(i5222);
                        z2 = true;
                        i2 = 1;
                        i2 = 1;
                        if (obj5222 == null) {
                        }
                    }
                }
            }
        } while (!c43141uv.A0A(i, null, AbstractC43131uu.A0A));
        c43141uv.A05();
        return 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x009c, code lost:
    
        if (r9 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x009e, code lost:
    
        r0 = r11.A0A(r12, r6, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0042, code lost:
    
        if (r11.A0A(r12, r5, p000X.AbstractC43131uu.A07) != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0036, code lost:
    
        r10.A07();
        r1 = r4.get(r3);
        r4.set(r3, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0041, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x009e -> B:82:0x0022). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Object obj, C43121ut c43121ut, C43141uv c43141uv, int i, long j) {
        AtomicReferenceArray atomicReferenceArray = c43141uv.A01;
        int i2 = i * 2;
        int i3 = i2 + 1;
        Object obj2 = atomicReferenceArray.get(i3);
        if (obj2 == null) {
            if (j >= (A04.get(c43121ut) & 1152921504606846975L)) {
                if (obj != null) {
                    boolean zA0A = c43141uv.A0A(i, obj2, obj);
                    if (zA0A) {
                        c43121ut.A07();
                        return AbstractC43131uu.A0H;
                    }
                }
                return AbstractC43131uu.A0I;
            }
        } else if (obj2 == AbstractC43131uu.A03) {
        }
        while (true) {
            Object obj3 = atomicReferenceArray.get(i3);
            if (obj3 == null || obj3 == AbstractC43131uu.A0B) {
                if (j >= (A04.get(c43121ut) & 1152921504606846975L)) {
                    break;
                }
                if (c43141uv.A0A(i, obj3, AbstractC43131uu.A0E)) {
                    break;
                }
            } else if (obj3 != AbstractC43131uu.A03) {
                C0AO c0ao = AbstractC43131uu.A0A;
                if (obj3 == c0ao || obj3 == AbstractC43131uu.A0E) {
                    break;
                }
                if (obj3 == AbstractC43131uu.A04) {
                    break;
                }
                if (obj3 != AbstractC43131uu.A0F && c43141uv.A0A(i, obj3, AbstractC43131uu.A0G)) {
                    boolean z = obj3 instanceof C5LJ;
                    if (z) {
                        obj3 = ((C5LJ) obj3).A00;
                    }
                    if (c43121ut.A0G(obj3, c43141uv, i)) {
                        atomicReferenceArray.set(i3, AbstractC43131uu.A07);
                    } else {
                        atomicReferenceArray.set(i3, c0ao);
                        c43141uv.A05();
                        if (z) {
                            break;
                        }
                    }
                }
            } else if (c43141uv.A0A(i, obj3, AbstractC43131uu.A07)) {
                break;
            }
        }
        c43121ut.A07();
        return AbstractC43131uu.A08;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A02(InterfaceC09350Kg interfaceC09350Kg, C43121ut c43121ut) {
        C43211v8 c43211v8;
        if (interfaceC09350Kg instanceof C43211v8) {
            c43211v8 = (C43211v8) interfaceC09350Kg;
            int i = c43211v8.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43211v8.label = i - Integer.MIN_VALUE;
            } else {
                c43211v8 = new C43211v8(interfaceC09350Kg, c43121ut);
            }
        }
        Object obj = c43211v8.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c43211v8.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            return ((C43241vC) obj).A00;
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        C43141uv c43141uv = (C43141uv) A08.get(c43121ut);
        while (!A0I(c43121ut, A04.get(c43121ut), true)) {
            long andIncrement = A03.getAndIncrement(c43121ut);
            long j = AbstractC43131uu.A01;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (((AbstractC878247c) c43141uv).A00 != j2) {
                C43141uv c43141uvA05 = A05(c43121ut, c43141uv, j2);
                if (c43141uvA05 != null) {
                    c43141uv = c43141uvA05;
                } else {
                    continue;
                }
            }
            Object objA01 = A01(null, c43121ut, c43141uv, i3, andIncrement);
            if (objA01 == AbstractC43131uu.A0H) {
                throw AnonymousClass001.A0P("unexpected");
            }
            if (objA01 != AbstractC43131uu.A08) {
                if (objA01 != AbstractC43131uu.A0I) {
                    c43141uv.A01();
                    return objA01;
                }
                c43211v8.label = 1;
                Object objA03 = A03(c43211v8, c43121ut, c43141uv, i3, andIncrement);
                return objA03 == c0ay ? c0ay : objA03;
            }
            if (andIncrement < c43121ut.A0K()) {
                c43141uv.A01();
            }
        }
        return new C103774tF(C18O.A0o(c43121ut));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(InterfaceC09350Kg interfaceC09350Kg, C43121ut c43121ut, C43141uv c43141uv, int i, long j) {
        C43221v9 c43221v9;
        C43241vC c43241vC;
        if (interfaceC09350Kg instanceof C43221v9) {
            c43221v9 = (C43221v9) interfaceC09350Kg;
            int i2 = c43221v9.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43221v9.label = i2 - Integer.MIN_VALUE;
            } else {
                c43221v9 = new C43221v9(interfaceC09350Kg, c43121ut);
            }
        }
        Object objA0F = c43221v9.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c43221v9.label;
        if (i3 == 0) {
            C0AX.A01(objA0F);
            c43221v9.L$0 = c43121ut;
            c43221v9.L$1 = c43141uv;
            c43221v9.I$0 = i;
            c43221v9.J$0 = j;
            c43221v9.label = 1;
            C42811uK c42811uKA00 = AbstractC43171uy.A00(C0AV.A02(c43221v9));
            try {
                C24750yX.A0K(c42811uKA00, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$38>>");
                C43231vA c43231vA = new C43231vA(c42811uKA00);
                Object objA01 = A01(c43231vA, c43121ut, c43141uv, i, j);
                C0AO c0ao = AbstractC43131uu.A0H;
                if (objA01 == c0ao) {
                    c43231vA.BUs(c43141uv, i);
                    objA0F = c42811uKA00.A0F();
                    if (objA0F == c0ay) {
                        return c0ay;
                    }
                } else {
                    C0AO c0ao2 = AbstractC43131uu.A08;
                    if (objA01 == c0ao2) {
                        if (j < c43121ut.A0K()) {
                            c43141uv.A01();
                        }
                        c43141uv = (C43141uv) A08.get(c43121ut);
                        while (!A0I(c43121ut, A04.get(c43121ut), true)) {
                            long andIncrement = A03.getAndIncrement(c43121ut);
                            long j2 = AbstractC43131uu.A01;
                            long j3 = andIncrement / j2;
                            i = (int) (andIncrement % j2);
                            if (((AbstractC878247c) c43141uv).A00 != j3) {
                                C43141uv c43141uvA05 = A05(c43121ut, c43141uv, j3);
                                if (c43141uvA05 != null) {
                                    c43141uv = c43141uvA05;
                                } else {
                                    continue;
                                }
                            }
                            Object objA012 = A01(c43231vA, c43121ut, c43141uv, i, andIncrement);
                            if (objA012 == c0ao) {
                                c43231vA.BUs(c43141uv, i);
                                break;
                            }
                            if (objA012 == c0ao2) {
                                if (andIncrement < c43121ut.A0K()) {
                                    c43141uv.A01();
                                }
                            } else {
                                if (objA012 == AbstractC43131uu.A0I) {
                                    throw AnonymousClass001.A0P("unexpected");
                                }
                                c43141uv.A01();
                                c43241vC = new C43241vC(objA012);
                            }
                        }
                        c42811uKA00.resumeWith(new C43241vC(new C103774tF(C18O.A0o(c43121ut))));
                        objA0F = c42811uKA00.A0F();
                        if (objA0F == c0ay) {
                        }
                    } else {
                        c43141uv.A01();
                        c43241vC = new C43241vC(objA01);
                    }
                    c42811uKA00.CsY(c43241vC, null);
                    objA0F = c42811uKA00.A0F();
                    if (objA0F == c0ay) {
                    }
                }
            } catch (Throwable th) {
                c42811uKA00.A0I();
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA0F);
        }
        return ((C43241vC) objA0F).A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x010d, code lost:
    
        r0 = (p000X.C43141uv) ((p000X.C4E8) p000X.C4E8.A01.get(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0117, code lost:
    
        if (r0 != null) goto L207;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C43141uv A04(long j) {
        Object obj;
        Object obj2 = A06.get(this);
        C43141uv c43141uv = (C43141uv) A09.get(this);
        if (((AbstractC878247c) c43141uv).A00 > ((AbstractC878247c) obj2).A00) {
            obj2 = c43141uv;
        }
        C43141uv c43141uv2 = (C43141uv) A08.get(this);
        if (((AbstractC878247c) c43141uv2).A00 > ((AbstractC878247c) obj2).A00) {
            obj2 = c43141uv2;
        }
        C4E8 c4e8 = (C4E8) obj2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4E8.A00;
            Object obj3 = atomicReferenceFieldUpdater.get(c4e8);
            C0AO c0ao = AbstractC43181uz.A00;
            if (obj3 == c0ao) {
                break;
            }
            C4E8 c4e82 = (C4E8) obj3;
            if (c4e82 == null) {
                if (AbstractC42711uA.A00(c4e8, null, c0ao, atomicReferenceFieldUpdater)) {
                    break;
                }
            } else {
                c4e8 = c4e82;
            }
        }
        C43141uv c43141uv3 = (C43141uv) c4e8;
        if (A0N()) {
            C43141uv c43141uv4 = c43141uv3;
            loop1: while (true) {
                int i = AbstractC43131uu.A01;
                while (true) {
                    i--;
                    if (-1 >= i) {
                        break;
                    }
                    long j2 = (((AbstractC878247c) c43141uv4).A00 * i) + i;
                    if (j2 < A03.get(this)) {
                        break loop1;
                    }
                    while (true) {
                        Object obj4 = c43141uv4.A01.get((i * 2) + 1);
                        if (obj4 == null || obj4 == AbstractC43131uu.A0B) {
                            if (c43141uv4.A0A(i, obj4, AbstractC43131uu.A04)) {
                                c43141uv4.A05();
                                break;
                            }
                        } else if (obj4 == AbstractC43131uu.A03) {
                            if (j2 != -1) {
                                A09(this, j2);
                            }
                        }
                    }
                }
            }
        }
        Object obj5 = null;
        loop4: for (C43141uv c43141uv5 = c43141uv3; c43141uv5 != null; c43141uv5 = (C43141uv) ((C4E8) C4E8.A01.get(c43141uv5))) {
            int i2 = AbstractC43131uu.A01;
            for (int i3 = i2 - 1; -1 < i3; i3--) {
                if ((((AbstractC878247c) c43141uv5).A00 * i2) + i3 < j) {
                    break loop4;
                }
                while (true) {
                    obj = c43141uv5.A01.get((i3 * 2) + 1);
                    if (obj != null && obj != AbstractC43131uu.A0B) {
                        if (!(obj instanceof C5LJ)) {
                            if (!(obj instanceof InterfaceC88844Cg)) {
                                break;
                            }
                            if (c43141uv5.A0A(i3, obj, AbstractC43131uu.A04)) {
                                break;
                            }
                        } else {
                            if (c43141uv5.A0A(i3, obj, AbstractC43131uu.A04)) {
                                obj = ((C5LJ) obj).A00;
                                break;
                            }
                        }
                    } else {
                        if (c43141uv5.A0A(i3, obj, AbstractC43131uu.A04)) {
                            c43141uv5.A05();
                            break;
                        }
                    }
                }
                if (obj5 == null) {
                    obj5 = obj;
                } else if (obj5 instanceof ArrayList) {
                    ((AbstractCollection) obj5).add(obj);
                } else {
                    ArrayList arrayListA0u = AnonymousClass001.A0u(4);
                    arrayListA0u.add(obj5);
                    arrayListA0u.add(obj);
                    obj5 = arrayListA0u;
                }
                c43141uv5.A09(i3, true);
            }
        }
        if (obj5 != null) {
            if (obj5 instanceof ArrayList) {
                AbstractList abstractList = (AbstractList) obj5;
                for (int size = abstractList.size() - 1; -1 < size; size--) {
                    A08((InterfaceC88844Cg) abstractList.get(size), true);
                }
            } else {
                A08((InterfaceC88844Cg) obj5, true);
            }
        }
        return c43141uv3;
    }

    public static final C43141uv A05(C43121ut c43121ut, C43141uv c43141uv, long j) {
        Object objA00;
        boolean z;
        long j2;
        long j3;
        long jA0K;
        C43141uv c43141uv2 = c43141uv;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A08;
        int i = AbstractC43131uu.A01;
        C74813bu c74813bu = C74813bu.A00;
        loop0: while (true) {
            objA00 = AbstractC43181uz.A00(c74813bu, c43141uv2, j);
            z = true;
            if (objA00 == AbstractC43181uz.A00) {
                break;
            }
            z = false;
            AbstractC878247c abstractC878247cA00 = AbstractC126795y8.A00(objA00);
            while (true) {
                AbstractC878247c abstractC878247c = (AbstractC878247c) atomicReferenceFieldUpdater.get(c43121ut);
                if (abstractC878247c.A00 >= abstractC878247cA00.A00) {
                    break loop0;
                }
                if (abstractC878247cA00.A08()) {
                    if (AbstractC42711uA.A00(c43121ut, abstractC878247c, abstractC878247cA00, atomicReferenceFieldUpdater)) {
                        A0C(abstractC878247c);
                        break loop0;
                    }
                    A0C(abstractC878247cA00);
                }
            }
        }
        if (z) {
            c43121ut.BVu();
            j2 = ((AbstractC878247c) c43141uv2).A00 * AbstractC43131uu.A01;
            jA0K = c43121ut.A0K();
        } else {
            c43141uv2 = (C43141uv) AbstractC126795y8.A00(objA00);
            if (!c43121ut.A0D() && j <= A01.get(c43121ut) / AbstractC43131uu.A01) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = A06;
                while (true) {
                    AbstractC878247c abstractC878247c2 = (AbstractC878247c) atomicReferenceFieldUpdater2.get(c43121ut);
                    if (abstractC878247c2.A00 >= ((AbstractC878247c) c43141uv2).A00 || !c43141uv2.A08()) {
                        break;
                    }
                    if (AbstractC42711uA.A00(c43121ut, abstractC878247c2, c43141uv2, atomicReferenceFieldUpdater2)) {
                        A0C(abstractC878247c2);
                        break;
                    }
                    A0C(c43141uv2);
                }
            }
            long j4 = ((AbstractC878247c) c43141uv2).A00;
            if (j4 <= j) {
                return c43141uv2;
            }
            j2 = j4 * AbstractC43131uu.A01;
            AtomicLongFieldUpdater atomicLongFieldUpdater = A03;
            do {
                j3 = atomicLongFieldUpdater.get(c43121ut);
                if (j3 >= j2) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c43121ut, j3, j2));
            jA0K = c43121ut.A0K();
        }
        if (j2 < jA0K) {
            c43141uv2.A01();
        }
        return null;
    }

    public static final C43141uv A06(C43121ut c43121ut, C43141uv c43141uv, long j) {
        Object objA00;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        C43141uv c43141uv2 = c43141uv;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A09;
        int i = AbstractC43131uu.A01;
        C74813bu c74813bu = C74813bu.A00;
        loop0: while (true) {
            objA00 = AbstractC43181uz.A00(c74813bu, c43141uv2, j);
            z = true;
            if (objA00 == AbstractC43181uz.A00) {
                break;
            }
            z = false;
            AbstractC878247c abstractC878247cA00 = AbstractC126795y8.A00(objA00);
            while (true) {
                AbstractC878247c abstractC878247c = (AbstractC878247c) atomicReferenceFieldUpdater.get(c43121ut);
                if (abstractC878247c.A00 >= abstractC878247cA00.A00) {
                    break loop0;
                }
                if (abstractC878247cA00.A08()) {
                    if (AbstractC42711uA.A00(c43121ut, abstractC878247c, abstractC878247cA00, atomicReferenceFieldUpdater)) {
                        A0C(abstractC878247c);
                        break loop0;
                    }
                    A0C(abstractC878247cA00);
                }
            }
        }
        if (z) {
            c43121ut.BVu();
            j2 = ((AbstractC878247c) c43141uv2).A00 * AbstractC43131uu.A01;
            j5 = A03.get(c43121ut);
        } else {
            c43141uv2 = (C43141uv) AbstractC126795y8.A00(objA00);
            long j6 = ((AbstractC878247c) c43141uv2).A00;
            if (j6 <= j) {
                return c43141uv2;
            }
            j2 = j6 * AbstractC43131uu.A01;
            AtomicLongFieldUpdater atomicLongFieldUpdater = A04;
            do {
                j3 = atomicLongFieldUpdater.get(c43121ut);
                j4 = 1152921504606846975L & j3;
                if (j4 >= j2) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c43121ut, j3, (((int) (j3 >> 60)) << 60) + j4));
            j5 = A03.get(c43121ut);
        }
        if (j2 < j5) {
            c43141uv2.A01();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0034 A[EDGE_INSN: B:109:0x0034->B:72:0x0034 BREAK  A[LOOP:0: B:66:0x0010->B:110:0x0010], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A07() {
        long j;
        Object objA00;
        if (A0D()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A06;
        C43141uv c43141uv = (C43141uv) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = A01;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = AbstractC43131uu.A01;
            long j3 = andIncrement / j2;
            long jA0K = A0K();
            long j4 = ((AbstractC878247c) c43141uv).A00;
            if (jA0K > andIncrement) {
                if (j4 != j3) {
                    C74813bu c74813bu = C74813bu.A00;
                    while (true) {
                        objA00 = AbstractC43181uz.A00(c74813bu, c43141uv, j3);
                        if (objA00 == AbstractC43181uz.A00) {
                            BVu();
                            A0B(c43141uv, j3);
                            break;
                        }
                        AbstractC878247c abstractC878247cA00 = AbstractC126795y8.A00(objA00);
                        while (true) {
                            AbstractC878247c abstractC878247c = (AbstractC878247c) atomicReferenceFieldUpdater.get(this);
                            if (abstractC878247c.A00 >= abstractC878247cA00.A00) {
                                break;
                            }
                            if (abstractC878247cA00.A08()) {
                                if (AbstractC42711uA.A00(this, abstractC878247c, abstractC878247cA00, atomicReferenceFieldUpdater)) {
                                    A0C(abstractC878247c);
                                    break;
                                }
                                A0C(abstractC878247cA00);
                            }
                        }
                    }
                    C43141uv c43141uv2 = (C43141uv) AbstractC126795y8.A00(objA00);
                    long j5 = ((AbstractC878247c) c43141uv2).A00;
                    if (j5 > j3) {
                        long j6 = j2 * j5;
                        j = atomicLongFieldUpdater.compareAndSet(this, andIncrement + 1, j6) ? j6 - andIncrement : 1L;
                    } else {
                        c43141uv = c43141uv2;
                        if (A0J(c43141uv, (int) (andIncrement % j2), andIncrement)) {
                            break;
                        }
                    }
                } else {
                    if (A0J(c43141uv, (int) (andIncrement % j2), andIncrement)) {
                    }
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = A02;
                if ((atomicLongFieldUpdater2.addAndGet(this, j) & 4611686018427387904L) != 0) {
                    while ((atomicLongFieldUpdater2.get(this) & 4611686018427387904L) != 0) {
                    }
                }
            } else if (j4 < j3 && c43141uv.A00() != null) {
                A0B(c43141uv, j3);
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater3 = A02;
        if ((atomicLongFieldUpdater3.addAndGet(this, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater3.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    private final void A08(InterfaceC88844Cg interfaceC88844Cg, boolean z) {
        InterfaceC09350Kg interfaceC09350Kg;
        Object c43241vC;
        Throwable thA0L;
        if (interfaceC88844Cg instanceof InterfaceC89104Dm) {
            interfaceC09350Kg = (InterfaceC09350Kg) interfaceC88844Cg;
            if (z) {
                thA0L = C18O.A0o(this);
                if (thA0L == null) {
                    thA0L = new C74733bg("Channel was closed");
                }
            } else {
                thA0L = A0L();
            }
            c43241vC = C0AX.A00(thA0L);
        } else {
            if (!(interfaceC88844Cg instanceof C43231vA)) {
                if (!(interfaceC88844Cg instanceof C43161ux)) {
                    if (!(interfaceC88844Cg instanceof C1vB)) {
                        throw C18P.A0d(interfaceC88844Cg, "Unexpected waiter: ", AnonymousClass001.A0k());
                    }
                    C1vB.A00(this, AbstractC43131uu.A04, (C1vB) interfaceC88844Cg);
                    return;
                }
                C43161ux c43161ux = (C43161ux) interfaceC88844Cg;
                C42811uK c42811uK = c43161ux.A01;
                C24750yX.A0F(c42811uK);
                c43161ux.A01 = null;
                c43161ux.A00 = AbstractC43131uu.A04;
                Throwable thA0o = C18O.A0o(c43161ux.A02);
                c42811uK.resumeWith(thA0o == null ? C18N.A0g() : new C0AK(thA0o));
                return;
            }
            interfaceC09350Kg = ((C43231vA) interfaceC88844Cg).A00;
            c43241vC = new C43241vC(new C103774tF(C18O.A0o(this)));
        }
        interfaceC09350Kg.resumeWith(c43241vC);
    }

    public static final void A09(C43121ut c43121ut, long j) {
        C43141uv c43141uv = (C43141uv) A08.get(c43121ut);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = A03;
            long j2 = atomicLongFieldUpdater.get(c43121ut);
            if (j < Math.max(c43121ut.A00 + j2, A01.get(c43121ut))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(c43121ut, j2, j2 + 1)) {
                long j3 = AbstractC43131uu.A01;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (((AbstractC878247c) c43141uv).A00 != j4) {
                    C43141uv c43141uvA05 = A05(c43121ut, c43141uv, j4);
                    if (c43141uvA05 != null) {
                        c43141uv = c43141uvA05;
                    }
                }
                if (A01(null, c43121ut, c43141uv, i, j2) != AbstractC43131uu.A08 || j2 < c43121ut.A0K()) {
                    c43141uv.A01();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0019, code lost:
    
        r11.A01 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x001b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0A(C43121ut c43121ut, C1vB c1vB) {
        Object objA01;
        C43141uv c43141uv = (C43141uv) A08.get(c43121ut);
        while (true) {
            if (A0I(c43121ut, A04.get(c43121ut), true)) {
                objA01 = AbstractC43131uu.A04;
                break;
            }
            long andIncrement = A03.getAndIncrement(c43121ut);
            long j = AbstractC43131uu.A01;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (((AbstractC878247c) c43141uv).A00 != j2) {
                C43141uv c43141uvA05 = A05(c43121ut, c43141uv, j2);
                if (c43141uvA05 != null) {
                    c43141uv = c43141uvA05;
                } else {
                    continue;
                }
            }
            objA01 = A01(c1vB, c43121ut, c43141uv, i, andIncrement);
            if (objA01 == AbstractC43131uu.A0H) {
                if (!(c1vB instanceof InterfaceC88844Cg) || c1vB == null) {
                    return;
                }
                c1vB.BUs(c43141uv, i);
                return;
            }
            if (objA01 == AbstractC43131uu.A08) {
                if (andIncrement < c43121ut.A0K()) {
                    c43141uv.A01();
                }
            } else {
                if (objA01 == AbstractC43131uu.A0I) {
                    throw AnonymousClass001.A0P("unexpected");
                }
                c43141uv.A01();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0010, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.47c] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.47c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0B(C43141uv c43141uv, long j) {
        ?? r0;
        ?? r02;
        while (((AbstractC878247c) c43141uv).A00 < j && (r02 = (AbstractC878247c) c43141uv.A00()) != 0) {
            c43141uv = r02;
        }
        while (true) {
            if (!c43141uv.A03() || (r0 = (AbstractC878247c) c43141uv.A00()) == 0) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A06;
                while (true) {
                    AbstractC878247c abstractC878247c = (AbstractC878247c) atomicReferenceFieldUpdater.get(this);
                    if (abstractC878247c.A00 >= ((AbstractC878247c) c43141uv).A00) {
                        return;
                    }
                    if (c43141uv.A08()) {
                        if (AbstractC42711uA.A00(this, abstractC878247c, c43141uv, atomicReferenceFieldUpdater)) {
                            if (abstractC878247c.A07()) {
                                abstractC878247c.A02();
                                return;
                            }
                            return;
                        }
                        A0C(c43141uv);
                    }
                }
            } else {
                c43141uv = r0;
            }
        }
    }

    @NeverInline
    public static void A0C(AbstractC878247c abstractC878247c) {
        if (abstractC878247c.A07()) {
            abstractC878247c.A02();
        }
    }

    private final boolean A0D() {
        long j = A01.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    private final boolean A0E(long j) {
        return j < A01.get(this) || j < A03.get(this) + ((long) this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0F(Object obj, Object obj2) {
        InterfaceC89104Dm interfaceC89104Dm;
        Object objDG9;
        String str;
        if (obj instanceof C1vB) {
            return C1vB.A00(this, obj2, (C1vB) obj) == 0;
        }
        if (obj instanceof C43231vA) {
            str = "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>";
            if (obj != null) {
                interfaceC89104Dm = ((C43231vA) obj).A00;
                C43241vC c43241vC = new C43241vC(obj2);
                int i = AbstractC43131uu.A01;
                objDG9 = interfaceC89104Dm.DG9(c43241vC, null);
                if (objDG9 != null) {
                    return false;
                }
                interfaceC89104Dm.AHA();
                return true;
            }
            C24750yX.A0K(obj, str);
        } else {
            if (obj instanceof C43161ux) {
                str = "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>";
                if (obj != null) {
                    C43161ux c43161ux = (C43161ux) obj;
                    interfaceC89104Dm = c43161ux.A01;
                    if (interfaceC89104Dm == null) {
                        C24750yX.A08();
                    } else {
                        c43161ux.A01 = null;
                        c43161ux.A00 = obj2;
                        int i2 = AbstractC43131uu.A01;
                        objDG9 = interfaceC89104Dm.DG9(true, null);
                    }
                } else {
                    C24750yX.A0K(obj, str);
                }
            } else {
                if (!(obj instanceof InterfaceC89104Dm)) {
                    throw C18P.A0d(obj, "Unexpected receiver type: ", AnonymousClass001.A0k());
                }
                C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                interfaceC89104Dm = (InterfaceC89104Dm) obj;
                int i3 = AbstractC43131uu.A01;
                objDG9 = interfaceC89104Dm.DG9(obj2, null);
            }
            if (objDG9 != null) {
            }
        }
        throw C0RU.createAndThrow();
    }

    private final boolean A0G(Object obj, C43141uv c43141uv, int i) {
        if (!(obj instanceof InterfaceC89104Dm)) {
            if (!(obj instanceof C1vB)) {
                throw C18P.A0d(obj, "Unexpected waiter: ", AnonymousClass001.A0k());
            }
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            int iA00 = C1vB.A00(this, C0Es.A00, (C1vB) obj);
            Integer num = iA00 != 0 ? iA00 != 1 ? iA00 != 2 ? C0RG.A0N : C0RG.A0C : C0RG.A01 : C0RG.A00;
            if (num == C0RG.A01) {
                c43141uv.A01.set(i * 2, null);
            }
            return num == C0RG.A00;
        }
        if (obj == null) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            throw C0RU.createAndThrow();
        }
        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) obj;
        C0Es c0Es = C0Es.A00;
        int i2 = AbstractC43131uu.A01;
        if (interfaceC89104Dm.DG9(c0Es, null) == null) {
            return false;
        }
        interfaceC89104Dm.AHA();
        return true;
    }

    private boolean A0H(Throwable th, boolean z) {
        long j;
        long j2;
        int i;
        Object obj;
        long j3;
        long j4;
        if (z) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = A04;
            do {
                j4 = atomicLongFieldUpdater.get(this);
                if (((int) (j4 >> 60)) != 0) {
                    break;
                }
                int i2 = AbstractC43131uu.A01;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j4, (1 << 60) + (1152921504606846975L & j4)));
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A05;
        boolean zA00 = AbstractC42711uA.A00(this, AbstractC43131uu.A0C, th, atomicReferenceFieldUpdater);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = A04;
        if (z) {
            do {
                j3 = atomicLongFieldUpdater2.get(this);
            } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, (3 << 60) + (1152921504606846975L & j3)));
        } else {
            do {
                j = atomicLongFieldUpdater2.get(this);
                int i3 = (int) (j >> 60);
                if (i3 == 0) {
                    j2 = j & 1152921504606846975L;
                    i = 2;
                } else {
                    if (i3 != 1) {
                        break;
                    }
                    j2 = j & 1152921504606846975L;
                    i = 3;
                }
            } while (!atomicLongFieldUpdater2.compareAndSet(this, j, (i << 60) + j2));
        }
        BVu();
        if (zA00) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = A07;
            do {
                obj = atomicReferenceFieldUpdater2.get(this);
            } while (!AbstractC42711uA.A00(this, obj, obj == null ? AbstractC43131uu.A05 : AbstractC43131uu.A06, atomicReferenceFieldUpdater2));
            if (obj != null) {
                C07260Aa.A04(obj, 1);
                ((Function1) obj).invoke(atomicReferenceFieldUpdater.get(this));
            }
        }
        return zA00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:175:0x0050, code lost:
    
        r0.A01.set(r8 * 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0058, code lost:
    
        r0.A05();
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0142, code lost:
    
        r0 = (p000X.C43141uv) ((p000X.C4E8) p000X.C4E8.A01.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0I(C43121ut c43121ut, long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw C18O.A0V("unexpected close status: ", i);
                }
                C43141uv c43141uvA04 = c43121ut.A04(j & 1152921504606846975L);
                Object obj = null;
                loop0: do {
                    int i2 = AbstractC43131uu.A01;
                    int i3 = i2 - 1;
                    while (true) {
                        if (-1 >= i3) {
                            break;
                        }
                        long j2 = (((AbstractC878247c) c43141uvA04).A00 * i2) + i3;
                        while (true) {
                            Object obj2 = c43141uvA04.A01.get((i3 * 2) + 1);
                            if (obj2 == AbstractC43131uu.A07) {
                                break loop0;
                            }
                            if (obj2 == AbstractC43131uu.A03) {
                                if (j2 < A03.get(c43121ut)) {
                                    break loop0;
                                }
                                if (c43141uvA04.A0A(i3, obj2, AbstractC43131uu.A04)) {
                                    break;
                                }
                            } else if (obj2 == AbstractC43131uu.A0B || obj2 == null) {
                                if (c43141uvA04.A0A(i3, obj2, AbstractC43131uu.A04)) {
                                    break;
                                }
                            } else if (!(obj2 instanceof InterfaceC88844Cg) && !(obj2 instanceof C5LJ)) {
                                C0AO c0ao = AbstractC43131uu.A0F;
                                if (obj2 == c0ao || obj2 == AbstractC43131uu.A0G) {
                                    break loop0;
                                }
                                if (obj2 != c0ao) {
                                    break;
                                }
                            } else {
                                if (j2 < A03.get(c43121ut)) {
                                    break loop0;
                                }
                                Object obj3 = obj2;
                                if (obj2 instanceof C5LJ) {
                                    obj3 = ((C5LJ) obj3).A00;
                                }
                                if (c43141uvA04.A0A(i3, obj2, AbstractC43131uu.A04)) {
                                    if (obj == null) {
                                        obj = obj3;
                                    } else if (obj instanceof ArrayList) {
                                        ((AbstractCollection) obj).add(obj3);
                                    } else {
                                        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
                                        arrayListA0u.add(obj);
                                        arrayListA0u.add(obj3);
                                        obj = arrayListA0u;
                                    }
                                }
                            }
                        }
                        i3--;
                    }
                } while (c43141uvA04 != null);
                if (obj == null) {
                    return true;
                }
                if (!(obj instanceof ArrayList)) {
                    c43121ut.A08((InterfaceC88844Cg) obj, false);
                    return true;
                }
                AbstractList abstractList = (AbstractList) obj;
                for (int size = abstractList.size() - 1; -1 < size; size--) {
                    c43121ut.A08((InterfaceC88844Cg) abstractList.get(size), false);
                }
                return true;
            }
            c43121ut.A04(j & 1152921504606846975L);
            if (!z) {
                return true;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A08;
                C43141uv c43141uvA05 = (C43141uv) atomicReferenceFieldUpdater.get(c43121ut);
                AtomicLongFieldUpdater atomicLongFieldUpdater = A03;
                long j3 = atomicLongFieldUpdater.get(c43121ut);
                if (c43121ut.A0K() <= j3) {
                    return true;
                }
                long j4 = AbstractC43131uu.A01;
                long j5 = j3 / j4;
                if (((AbstractC878247c) c43141uvA05).A00 == j5 || (c43141uvA05 = A05(c43121ut, c43141uvA05, j5)) != null) {
                    c43141uvA05.A01();
                    int i4 = (int) (j3 % j4);
                    while (true) {
                        Object obj4 = c43141uvA05.A01.get((i4 * 2) + 1);
                        if (obj4 != null && obj4 != AbstractC43131uu.A0B) {
                            if (obj4 == AbstractC43131uu.A03 || (obj4 != AbstractC43131uu.A0A && obj4 != AbstractC43131uu.A04 && obj4 != AbstractC43131uu.A07 && obj4 != AbstractC43131uu.A0E && (obj4 == AbstractC43131uu.A0F || (obj4 != AbstractC43131uu.A0G && j3 == atomicLongFieldUpdater.get(c43121ut))))) {
                                break;
                            }
                        } else {
                            if (c43141uvA05.A0A(i4, obj4, AbstractC43131uu.A0E)) {
                                c43121ut.A07();
                                break;
                            }
                        }
                    }
                    atomicLongFieldUpdater.compareAndSet(c43121ut, j3, 1 + j3);
                } else if (((AbstractC878247c) atomicReferenceFieldUpdater.get(c43121ut)).A00 < j5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0030 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0J(C43141uv c43141uv, int i, long j) {
        Object obj;
        AtomicReferenceArray atomicReferenceArray = c43141uv.A01;
        int i2 = (i * 2) + 1;
        Object obj2 = atomicReferenceArray.get(i2);
        if (!(obj2 instanceof InterfaceC88844Cg) || j < A03.get(this) || !c43141uv.A0A(i, obj2, AbstractC43131uu.A0F)) {
            while (true) {
                Object obj3 = atomicReferenceArray.get(i2);
                if (obj3 instanceof InterfaceC88844Cg) {
                    if (j < A03.get(this)) {
                        C5LJ c5lj = new C5LJ();
                        c5lj.A00 = (InterfaceC88844Cg) obj3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        obj = c5lj;
                        if (!c43141uv.A0A(i, obj3, obj)) {
                            return true;
                        }
                    } else if (c43141uv.A0A(i, obj3, AbstractC43131uu.A0F)) {
                        if (!A0G(obj3, c43141uv, i)) {
                            atomicReferenceArray.set(i2, AbstractC43131uu.A0A);
                            c43141uv.A05();
                            return false;
                        }
                    }
                } else {
                    if (obj3 == AbstractC43131uu.A0A) {
                        return false;
                    }
                    if (obj3 == null) {
                        obj = AbstractC43131uu.A0B;
                        if (!c43141uv.A0A(i, obj3, obj)) {
                        }
                    } else {
                        if (obj3 == AbstractC43131uu.A03 || obj3 == AbstractC43131uu.A0E || obj3 == AbstractC43131uu.A07 || obj3 == AbstractC43131uu.A09 || obj3 == AbstractC43131uu.A04) {
                            return true;
                        }
                        if (obj3 != AbstractC43131uu.A0G) {
                            throw C18P.A0d(obj3, "Unexpected cell state: ", AnonymousClass001.A0k());
                        }
                    }
                }
            }
        } else if (!A0G(obj2, c43141uv, i)) {
            atomicReferenceArray.set(i2, AbstractC43131uu.A0A);
            c43141uv.A05();
            return false;
        }
        atomicReferenceArray.set(i2, AbstractC43131uu.A03);
        return true;
    }

    public final long A0K() {
        return A04.get(this) & 1152921504606846975L;
    }

    public final Throwable A0L() {
        Throwable thA0o = C18O.A0o(this);
        return thA0o == null ? new C683039l("Channel was closed") : thA0o;
    }

    public final void A0M(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        if (A0D()) {
            return;
        }
        do {
            atomicLongFieldUpdater = A01;
        } while (atomicLongFieldUpdater.get(this) <= j);
        int i = AbstractC43131uu.A00;
        for (int i2 = 0; i2 < i; i2++) {
            long j4 = atomicLongFieldUpdater.get(this);
            if (j4 == (A02.get(this) & 4611686018427387903L) && j4 == atomicLongFieldUpdater.get(this)) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = A02;
        do {
            j2 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j2, 4611686018427387904L + (j2 & 4611686018427387903L)));
        while (true) {
            long j5 = atomicLongFieldUpdater.get(this);
            long j6 = atomicLongFieldUpdater2.get(this);
            long j7 = j6 & 4611686018427387903L;
            boolean zA1N = AnonymousClass001.A1N(((4611686018427387904L & j6) > 0L ? 1 : ((4611686018427387904L & j6) == 0L ? 0 : -1)));
            if (j5 == j7 && j5 == atomicLongFieldUpdater.get(this)) {
                break;
            } else if (!zA1N) {
                atomicLongFieldUpdater2.compareAndSet(this, j6, 4611686018427387904L + j7);
            }
        }
        do {
            j3 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, j3 & 4611686018427387903L));
    }

    public boolean A0N() {
        return false;
    }

    @Override // p000X.C4CZ
    public final void ADv(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        A0H(cancellationException, true);
    }

    @Override // p000X.InterfaceC89424Fb
    public boolean AGG(Throwable th) {
        return A0H(th, false);
    }

    @Override // p000X.C4CZ
    public C126905yS B3G() {
        AXG axg = AXG.A00;
        C24750yX.A0K(axg, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        C07260Aa.A04(axg, 3);
        C74823bv c74823bv = C74823bv.A00;
        C24750yX.A0K(c74823bv, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        C07260Aa.A04(c74823bv, 3);
        return new C126905yS(this, axg, c74823bv);
    }

    @Override // p000X.C4CZ
    public C126905yS B3H() {
        C171767zy c171767zy = C171767zy.A00;
        C07260Aa.A04(c171767zy, 3);
        C171777zz c171777zz = C171777zz.A00;
        C07260Aa.A04(c171777zz, 3);
        return new C126905yS(this, c171767zy, c171777zz);
    }

    @Override // p000X.InterfaceC89424Fb
    public void BUt(Function1 function1) {
        C0AO c0ao;
        C0AO c0ao2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A07;
        if (AbstractC42711uA.A00(this, null, function1, atomicReferenceFieldUpdater)) {
            return;
        }
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c0ao = AbstractC43131uu.A05;
            c0ao2 = AbstractC43131uu.A06;
            if (obj != c0ao) {
                if (obj != c0ao2) {
                    throw C18P.A0d(obj, "Another handler is already registered: ", AnonymousClass001.A0k());
                }
                throw AnonymousClass001.A0P("Another handler was already registered and successfully invoked");
            }
        } while (!AbstractC42711uA.A00(this, c0ao, c0ao2, atomicReferenceFieldUpdater));
        function1.invoke(A05.get(this));
    }

    @Override // p000X.InterfaceC89424Fb
    public boolean BVu() {
        return A0I(this, A04.get(this), false);
    }

    @Override // p000X.C4CZ
    public C43161ux Bcq() {
        return new C43161ux(this);
    }

    @Override // p000X.C4CZ
    public Object ClB(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A08;
        C43141uv c43141uv = (C43141uv) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = A04;
            if (A0I(this, atomicLongFieldUpdater.get(this), true)) {
                Throwable thA0o = C18O.A0o(this);
                if (thA0o == null) {
                    thA0o = new C74733bg("Channel was closed");
                }
                StackTraceElement stackTraceElement = AbstractC69363Fl.A00;
                throw thA0o;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = A03;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j = AbstractC43131uu.A01;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (((AbstractC878247c) c43141uv).A00 != j2) {
                C43141uv c43141uvA05 = A05(this, c43141uv, j2);
                if (c43141uvA05 != null) {
                    c43141uv = c43141uvA05;
                } else {
                    continue;
                }
            }
            Object objA01 = A01(null, this, c43141uv, i, andIncrement);
            C0AO c0ao = AbstractC43131uu.A0H;
            if (objA01 == c0ao) {
                throw AnonymousClass001.A0P("unexpected");
            }
            C0AO c0ao2 = AbstractC43131uu.A08;
            if (objA01 != c0ao2) {
                C0AO c0ao3 = AbstractC43131uu.A0I;
                if (objA01 != c0ao3) {
                    c43141uv.A01();
                    return objA01;
                }
                C42811uK c42811uKA00 = AbstractC43171uy.A00(C0AV.A02(interfaceC09350Kg));
                try {
                    Object objA012 = A01(c42811uKA00, this, c43141uv, i, andIncrement);
                    if (objA012 == c0ao) {
                        c42811uKA00.BUs(c43141uv, i);
                    } else {
                        if (objA012 != c0ao2) {
                            c43141uv.A01();
                            c42811uKA00.CsY(objA012, null);
                        } else {
                            if (andIncrement < A0K()) {
                                c43141uv.A01();
                            }
                            c43141uv = (C43141uv) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (A0I(this, atomicLongFieldUpdater.get(this), true)) {
                                    Throwable thA0o2 = C18O.A0o(this);
                                    if (thA0o2 == null) {
                                        thA0o2 = new C74733bg("Channel was closed");
                                    }
                                    c42811uKA00.resumeWith(new C0AK(thA0o2));
                                } else {
                                    long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                    long j3 = andIncrement2 / j;
                                    int i2 = (int) (andIncrement2 % j);
                                    if (((AbstractC878247c) c43141uv).A00 != j3) {
                                        C43141uv c43141uvA052 = A05(this, c43141uv, j3);
                                        if (c43141uvA052 != null) {
                                            c43141uv = c43141uvA052;
                                        } else {
                                            continue;
                                        }
                                    }
                                    objA012 = A01(c42811uKA00, this, c43141uv, i2, andIncrement2);
                                    if (objA012 == c0ao) {
                                        C42811uK c42811uK = c42811uKA00 instanceof InterfaceC88844Cg ? c42811uKA00 : null;
                                        if (c42811uK != null) {
                                            c42811uK.BUs(c43141uv, i2);
                                        }
                                    } else if (objA012 == c0ao2) {
                                        if (andIncrement2 < A0K()) {
                                            c43141uv.A01();
                                        }
                                    } else if (objA012 == c0ao3) {
                                        throw AnonymousClass001.A0P("unexpected");
                                    }
                                }
                            }
                        }
                    }
                    return c42811uKA00.A0F();
                } catch (Throwable th) {
                    c42811uKA00.A0I();
                    throw th;
                }
            }
            if (andIncrement < A0K()) {
                c43141uv.A01();
            }
        }
    }

    @Override // p000X.C4CZ
    public Object ClE(InterfaceC09350Kg interfaceC09350Kg) {
        return A02(interfaceC09350Kg, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0037, code lost:
    
        r0 = p000X.C42811uK.__redex_internal_original_name;
        r1 = new p000X.C42811uK(1, p000X.C0AV.A02(r38));
        r1.A0G();
        r1.resumeWith(p000X.C0AX.A00(A0L()));
        r1 = r1.A0F();
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0055, code lost:
    
        r0 = p000X.C0AY.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0057, code lost:
    
        if (r1 == r0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0059, code lost:
    
        r1 = p000X.C0Es.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x005b, code lost:
    
        if (r1 != r0) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x005d, code lost:
    
        return r1;
     */
    @Override // p000X.InterfaceC89424Fb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Cuo(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00;
        C43141uv c43141uvA06;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A09;
        C43141uv c43141uv = (C43141uv) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = A04;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zA0I = A0I(this, andIncrement, false);
            int i = AbstractC43131uu.A01;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (((AbstractC878247c) c43141uv).A00 != j3) {
                C43141uv c43141uvA062 = A06(this, c43141uv, j3);
                if (c43141uvA062 != null) {
                    c43141uv = c43141uvA062;
                } else if (zA0I) {
                    break;
                }
            }
            int iA00 = A00(obj, null, this, c43141uv, i2, j, zA0I);
            if (iA00 == 0) {
                c43141uv.A01();
                break;
            }
            if (iA00 == 1) {
                break;
            }
            if (iA00 != 2) {
                if (iA00 == 3) {
                    C42811uK c42811uKA00 = AbstractC43171uy.A00(C0AV.A02(interfaceC09350Kg));
                    try {
                        int iA002 = A00(obj, c42811uKA00, this, c43141uv, i2, j, false);
                        if (iA002 == 0) {
                            c43141uv.A01();
                            objA00 = C0Es.A00;
                        } else if (iA002 != 1) {
                            if (iA002 != 2) {
                                if (iA002 != 4) {
                                    if (iA002 != 5) {
                                        throw AnonymousClass001.A0P("unexpected");
                                    }
                                    c43141uv.A01();
                                    C43141uv c43141uv2 = (C43141uv) atomicReferenceFieldUpdater.get(this);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j4 = andIncrement2 & 1152921504606846975L;
                                        boolean zA0I2 = A0I(this, andIncrement2, false);
                                        long j5 = j4 / j2;
                                        int i3 = (int) (j4 % j2);
                                        if (((AbstractC878247c) c43141uv2).A00 != j5) {
                                            c43141uvA06 = A06(this, c43141uv2, j5);
                                            if (c43141uvA06 == null) {
                                                if (zA0I2) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            c43141uvA06 = c43141uv2;
                                        }
                                        int iA003 = A00(obj, c42811uKA00, this, c43141uvA06, i3, j4, zA0I2);
                                        if (iA003 == 0) {
                                            c43141uvA06.A01();
                                            objA00 = C0Es.A00;
                                            break;
                                        }
                                        if (iA003 == 1) {
                                            objA00 = C0Es.A00;
                                            break;
                                        }
                                        if (iA003 != 2) {
                                            if (iA003 == 3) {
                                                throw AnonymousClass001.A0P("unexpected");
                                            }
                                            if (iA003 != 4) {
                                                c43141uvA06.A01();
                                                c43141uv2 = c43141uvA06;
                                            } else if (j4 < A03.get(this)) {
                                                c43141uvA06.A01();
                                            }
                                        } else if (zA0I2) {
                                            c43141uvA06.A05();
                                        } else {
                                            C42811uK c42811uK = c42811uKA00 instanceof InterfaceC88844Cg ? c42811uKA00 : null;
                                            if (c42811uK != null) {
                                                c42811uK.BUs(c43141uvA06, i3 + i);
                                            }
                                        }
                                    }
                                } else if (j < A03.get(this)) {
                                    c43141uv.A01();
                                }
                                objA00 = C0AX.A00(A0L());
                            } else {
                                c42811uKA00.BUs(c43141uv, i2 + i);
                            }
                            Object objA0F = c42811uKA00.A0F();
                        } else {
                            objA00 = C0Es.A00;
                        }
                        c42811uKA00.resumeWith(objA00);
                        Object objA0F2 = c42811uKA00.A0F();
                    } catch (Throwable th) {
                        c42811uKA00.A0I();
                        throw th;
                    }
                } else if (iA00 != 4) {
                    c43141uv.A01();
                } else if (j < A03.get(this)) {
                    c43141uv.A01();
                }
            } else if (zA0I) {
                c43141uv.A05();
            }
        }
        return C0Es.A00;
    }

    @Override // p000X.C4CZ
    public Object DG8() {
        InterfaceC88844Cg interfaceC88844Cg;
        AtomicLongFieldUpdater atomicLongFieldUpdater = A03;
        long j = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = A04;
        long j2 = atomicLongFieldUpdater2.get(this);
        if (!A0I(this, j2, true)) {
            if (j < (j2 & 1152921504606846975L)) {
                Object obj = AbstractC43131uu.A09;
                C43141uv c43141uv = (C43141uv) A08.get(this);
                while (!A0I(this, atomicLongFieldUpdater2.get(this), true)) {
                    long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                    long j3 = AbstractC43131uu.A01;
                    long j4 = andIncrement / j3;
                    int i = (int) (andIncrement % j3);
                    if (((AbstractC878247c) c43141uv).A00 != j4) {
                        C43141uv c43141uvA05 = A05(this, c43141uv, j4);
                        if (c43141uvA05 != null) {
                            c43141uv = c43141uvA05;
                        } else {
                            continue;
                        }
                    }
                    Object objA01 = A01(obj, this, c43141uv, i, andIncrement);
                    if (objA01 == AbstractC43131uu.A0H) {
                        if ((obj instanceof InterfaceC88844Cg) && (interfaceC88844Cg = (InterfaceC88844Cg) obj) != null) {
                            interfaceC88844Cg.BUs(c43141uv, i);
                        }
                        A0M(andIncrement);
                        c43141uv.A05();
                    } else {
                        if (objA01 != AbstractC43131uu.A08) {
                            if (objA01 == AbstractC43131uu.A0I) {
                                throw AnonymousClass001.A0P("unexpected");
                            }
                            c43141uv.A01();
                            return objA01;
                        }
                        if (andIncrement < A0K()) {
                            c43141uv.A01();
                        }
                    }
                }
            }
            return C43241vC.A01;
        }
        return new C103774tF(C18O.A0o(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x00a3, code lost:
    
        return p000X.C0Es.A00;
     */
    @Override // p000X.InterfaceC89424Fb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DGA(Object obj) {
        C43141uv c43141uvA06;
        InterfaceC88844Cg interfaceC88844Cg;
        AtomicLongFieldUpdater atomicLongFieldUpdater = A04;
        if (A0I(this, atomicLongFieldUpdater.get(this), false) || !(!A0E(r2 & 1152921504606846975L))) {
            Object obj2 = AbstractC43131uu.A0A;
            C43141uv c43141uv = (C43141uv) A09.get(this);
            while (true) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j = andIncrement & 1152921504606846975L;
                boolean zA0I = A0I(this, andIncrement, false);
                int i = AbstractC43131uu.A01;
                long j2 = i;
                long j3 = j / j2;
                int i2 = (int) (j % j2);
                if (((AbstractC878247c) c43141uv).A00 != j3) {
                    c43141uvA06 = A06(this, c43141uv, j3);
                    if (c43141uvA06 == null) {
                        if (zA0I) {
                            break;
                        }
                    }
                } else {
                    c43141uvA06 = c43141uv;
                }
                int iA00 = A00(obj, obj2, this, c43141uvA06, i2, j, zA0I);
                if (iA00 == 0) {
                    c43141uvA06.A01();
                    break;
                }
                if (iA00 == 1) {
                    break;
                }
                if (iA00 != 2) {
                    if (iA00 == 3) {
                        throw AnonymousClass001.A0P("unexpected");
                    }
                    if (iA00 != 4) {
                        c43141uvA06.A01();
                        c43141uv = c43141uvA06;
                    } else if (j < A03.get(this)) {
                        c43141uvA06.A01();
                    }
                } else if (zA0I) {
                    c43141uvA06.A05();
                } else {
                    if ((obj2 instanceof InterfaceC88844Cg) && (interfaceC88844Cg = (InterfaceC88844Cg) obj2) != null) {
                        interfaceC88844Cg.BUs(c43141uvA06, i2 + i);
                    }
                    c43141uvA06.A05();
                }
            }
            return new C103774tF(A0L());
        }
        return C43241vC.A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x018f, code lost:
    
        r6 = (p000X.C43141uv) r6.A00();
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        Iterator it;
        String string;
        StringBuilder sbA0n;
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = (int) (A04.get(this) >> 60);
        if (i != 2) {
            str = i == 3 ? "cancelled," : "closed,";
            sbA0k.append(AbstractC10760Rg.A0R(AnonymousClass000.A00(214), ',', this.A00));
            sbA0k.append("data=[");
            List listA1H = AbstractC16250gj.A1H((C43141uv) A08.get(this), (C43141uv) A09.get(this), (C43141uv) A06.get(this));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA1H) {
                if (obj != AbstractC43131uu.A02) {
                    arrayListA0t.add(obj);
                }
            }
            it = arrayListA0t.iterator();
            if (it.hasNext()) {
                throw AnonymousClass001.A14();
            }
            Object next = it.next();
            if (it.hasNext()) {
                long j = ((AbstractC878247c) next).A00;
                do {
                    Object next2 = it.next();
                    long j2 = ((AbstractC878247c) next2).A00;
                    if (j > j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it.hasNext());
            }
            C43141uv c43141uv = (C43141uv) next;
            long j3 = A03.get(this);
            long jA0K = A0K();
            loop2: do {
                int i2 = AbstractC43131uu.A01;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    long j4 = (((AbstractC878247c) c43141uv).A00 * i2) + i3;
                    if (j4 >= jA0K && j4 >= j3) {
                        break loop2;
                    }
                    AtomicReferenceArray atomicReferenceArray = c43141uv.A01;
                    int i4 = i3 * 2;
                    Object obj2 = atomicReferenceArray.get(i4 + 1);
                    Object obj3 = atomicReferenceArray.get(i4);
                    if (obj2 instanceof InterfaceC89104Dm) {
                        string = (j4 >= j3 || j4 < jA0K) ? (j4 >= jA0K || j4 < j3) ? "cont" : "send" : "receive";
                    } else if (obj2 instanceof C1vB) {
                        string = (j4 >= j3 || j4 < jA0K) ? (j4 >= jA0K || j4 < j3) ? "select" : "onSend" : "onReceive";
                    } else if (obj2 instanceof C43231vA) {
                        string = "receiveCatching";
                    } else if (obj2 instanceof C5LJ) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("EB(");
                        string = AnonymousClass001.A0a(obj2, sbA0k2);
                    } else if (C24750yX.areEqual(obj2, AbstractC43131uu.A0G) || C24750yX.areEqual(obj2, AbstractC43131uu.A0F)) {
                        string = "resuming_sender";
                    } else if (obj2 == null || obj2.equals(AbstractC43131uu.A0B) || obj2.equals(AbstractC43131uu.A07) || obj2.equals(AbstractC43131uu.A0E) || obj2.equals(AbstractC43131uu.A09) || obj2.equals(AbstractC43131uu.A0A) || obj2.equals(AbstractC43131uu.A04)) {
                        i3++;
                    } else {
                        string = obj2.toString();
                    }
                    if (obj3 != null) {
                        sbA0n = AnonymousClass001.A0k();
                        sbA0n.append('(');
                        sbA0n.append(string);
                        sbA0n.append(',');
                        sbA0n.append(obj3);
                        sbA0n.append("),");
                    } else {
                        sbA0n = AnonymousClass001.A0n(string);
                        sbA0n.append(',');
                    }
                    AnonymousClass001.A1H(sbA0k, sbA0n);
                    i3++;
                }
            } while (c43141uv != null);
            if (C0CQ.A00(sbA0k) == ',') {
                sbA0k.deleteCharAt(sbA0k.length() - 1);
            }
            return AnonymousClass001.A0e("]", sbA0k);
        }
        sbA0k.append(str);
        sbA0k.append(AbstractC10760Rg.A0R(AnonymousClass000.A00(214), ',', this.A00));
        sbA0k.append("data=[");
        List listA1H2 = AbstractC16250gj.A1H((C43141uv) A08.get(this), (C43141uv) A09.get(this), (C43141uv) A06.get(this));
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        while (r2.hasNext()) {
        }
        it = arrayListA0t2.iterator();
        if (it.hasNext()) {
        }
    }
}
