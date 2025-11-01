package p000X;

import com.google.common.base.Preconditions;
import com.google.common.cache.LocalCache$Segment;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: X.1Ww */
/* loaded from: classes2.dex */
public final class C31851Ww extends C63272te implements C4IN {
    public static final long serialVersionUID = 1;

    private void readObject(ObjectInputStream in) throws InvalidObjectException {
        throw new InvalidObjectException("Use LoadingSerializationProxy");
    }

    @Override // p000X.C4IN
    public Object BLi(Object key) {
        try {
            return get(key);
        } catch (ExecutionException e) {
            throw new C3bL(e.getCause());
        }
    }

    @Override // p000X.C4IN
    public void Clq(Object key) {
        ConcurrentMapC31751Wg concurrentMapC31751Wg = this.localCache;
        int iA00 = ConcurrentMapC31751Wg.A00(concurrentMapC31751Wg, key);
        ConcurrentMapC31751Wg.A01(concurrentMapC31751Wg, iA00).A0M(concurrentMapC31751Wg.A0E, key, iA00, false);
    }

    @Override // p000X.C4IN, com.google.common.base.Function
    public final Object apply(Object key) {
        return BLi(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0069 A[Catch: ExecutionException -> 0x0135, all -> 0x0150, TRY_LEAVE, TryCatch #1 {ExecutionException -> 0x0135, blocks: (B:107:0x0014, B:109:0x0018, B:111:0x001e, B:113:0x002c, B:115:0x0039, B:117:0x0046, B:119:0x0050, B:122:0x0059, B:124:0x0063, B:125:0x0069, B:155:0x010c, B:166:0x0124, B:172:0x0134, B:147:0x00e8, B:171:0x012e), top: B:189:0x0014, outer: #0 }] */
    @Override // p000X.C4IN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object get(Object key) throws ExecutionException {
        C54712cD c54712cD;
        InterfaceC89394Ex interfaceC89394ExBMl;
        boolean z;
        Object objA04;
        Object objA05;
        AnonymousClass441 anonymousClass441A01;
        ConcurrentMapC31751Wg concurrentMapC31751Wg = this.localCache;
        C3Jf c3Jf = concurrentMapC31751Wg.A0E;
        if (key != null) {
            int iA00 = ConcurrentMapC31751Wg.A00(concurrentMapC31751Wg, key);
            LocalCache$Segment localCache$SegmentA01 = ConcurrentMapC31751Wg.A01(concurrentMapC31751Wg, iA00);
            try {
                if (c3Jf != null) {
                    try {
                        if (localCache$SegmentA01.count == 0 || (anonymousClass441A01 = LocalCache$Segment.A01(localCache$SegmentA01, key, iA00)) == null) {
                            localCache$SegmentA01.lock();
                            try {
                                long j = localCache$SegmentA01.map.A0C.read();
                                LocalCache$Segment.A0D(localCache$SegmentA01, j);
                                int i = localCache$SegmentA01.count - 1;
                                AtomicReferenceArray atomicReferenceArray = localCache$SegmentA01.table;
                                int length = iA00 & (atomicReferenceArray.length() - 1);
                                AnonymousClass441 anonymousClass441 = (AnonymousClass441) atomicReferenceArray.get(length);
                                AnonymousClass441 anonymousClass441A012 = anonymousClass441;
                                while (true) {
                                    c54712cD = null;
                                    if (anonymousClass441A012 == null) {
                                        interfaceC89394ExBMl = null;
                                        break;
                                    }
                                    Object key2 = anonymousClass441A012.getKey();
                                    if (anonymousClass441A012.ArC() == iA00 && key2 != null && localCache$SegmentA01.map.A0A.equivalent(key, key2)) {
                                        interfaceC89394ExBMl = anonymousClass441A012.BMl();
                                        if (interfaceC89394ExBMl.BYo()) {
                                            z = false;
                                        } else {
                                            objA05 = interfaceC89394ExBMl.get();
                                            if (objA05 == null) {
                                                LocalCache$Segment.A0I(localCache$SegmentA01, EnumC55982el.A00, key2, objA05, interfaceC89394ExBMl.BOZ());
                                            } else if (localCache$SegmentA01.map.A02(anonymousClass441A012, j)) {
                                                LocalCache$Segment.A0I(localCache$SegmentA01, EnumC55982el.A01, key2, objA05, interfaceC89394ExBMl.BOZ());
                                            } else {
                                                LocalCache$Segment.A0F(localCache$SegmentA01, anonymousClass441A012, j);
                                                localCache$SegmentA01.unlock();
                                                LocalCache$Segment.A0C(localCache$SegmentA01);
                                            }
                                            localCache$SegmentA01.writeQueue.remove(anonymousClass441A012);
                                            localCache$SegmentA01.accessQueue.remove(anonymousClass441A012);
                                            localCache$SegmentA01.count = i;
                                        }
                                    } else {
                                        anonymousClass441A012 = anonymousClass441A012.B1s();
                                    }
                                }
                                z = true;
                                if (z) {
                                    c54712cD = new C54712cD();
                                    if (anonymousClass441A012 == null) {
                                        anonymousClass441A012 = localCache$SegmentA01.map.A0F.A01(localCache$SegmentA01, anonymousClass441, key, iA00);
                                        anonymousClass441A012.D65(c54712cD);
                                        atomicReferenceArray.set(length, anonymousClass441A012);
                                    } else {
                                        anonymousClass441A012.D65(c54712cD);
                                    }
                                }
                                localCache$SegmentA01.unlock();
                                LocalCache$Segment.A0C(localCache$SegmentA01);
                                if (z) {
                                    try {
                                        synchronized (anonymousClass441A012) {
                                            objA04 = LocalCache$Segment.A04(c54712cD, localCache$SegmentA01, c54712cD.A00(c3Jf, key), key, iA00);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                } else {
                                    objA04 = LocalCache$Segment.A05(localCache$SegmentA01, interfaceC89394ExBMl, anonymousClass441A012, key);
                                }
                                objA05 = objA04;
                            } catch (Throwable th2) {
                                localCache$SegmentA01.unlock();
                                LocalCache$Segment.A0C(localCache$SegmentA01);
                                throw th2;
                            }
                        } else {
                            long j2 = localCache$SegmentA01.map.A0C.read();
                            objA04 = localCache$SegmentA01.A0N(anonymousClass441A01, j2);
                            if (objA04 != null) {
                                LocalCache$Segment.A0G(localCache$SegmentA01, anonymousClass441A01, j2);
                                if (localCache$SegmentA01.map.A09 <= 0 || j2 - anonymousClass441A01.BP8() <= localCache$SegmentA01.map.A09 || anonymousClass441A01.BMl().BYo() || (objA05 = localCache$SegmentA01.A0M(c3Jf, key, iA00, true)) == null) {
                                    objA05 = objA04;
                                }
                            } else {
                                InterfaceC89394Ex interfaceC89394ExBMl2 = anonymousClass441A01.BMl();
                                if (interfaceC89394ExBMl2.BYo()) {
                                    objA05 = LocalCache$Segment.A05(localCache$SegmentA01, interfaceC89394ExBMl2, anonymousClass441A01, key);
                                }
                            }
                        }
                        return objA05;
                    } catch (ExecutionException e) {
                        Throwable cause = e.getCause();
                        if (cause instanceof Error) {
                            throw new C39T((Error) cause);
                        }
                        if (cause instanceof RuntimeException) {
                            throw new C3bL(cause);
                        }
                        throw e;
                    }
                }
                Preconditions.checkNotNull(c3Jf);
            } finally {
                localCache$SegmentA01.A0P();
            }
        } else {
            Preconditions.checkNotNull(key);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C63272te
    public Object writeReplace() {
        return new C37S(this.localCache);
    }
}
