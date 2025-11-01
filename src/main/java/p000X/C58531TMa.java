package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.TMa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58531TMa {
    public Object A00;
    public final AtomicReference A02 = new AtomicReference(AbstractC57753Sub.A00);
    public final Object A01 = AnonymousClass001.A0S();

    public static Snapshot A00(C58531TMa c58531TMa, Object obj) {
        Snapshot snapshot = (Snapshot) c58531TMa.A01();
        c58531TMa.A02(obj);
        return snapshot;
    }

    public final Object A01() {
        long id = Thread.currentThread().getId();
        if (id == AbstractC57754Suc.A00) {
            return this.A00;
        }
        TCQ tcq = (TCQ) this.A02.get();
        int iA00 = TCQ.A00(tcq, id);
        if (iA00 >= 0) {
            return tcq.A02[iA00];
        }
        return null;
    }

    public final void A02(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == AbstractC57754Suc.A00) {
            this.A00 = obj;
            return;
        }
        synchronized (this.A01) {
            AtomicReference atomicReference = this.A02;
            TCQ tcq = (TCQ) atomicReference.get();
            int iA00 = TCQ.A00(tcq, id);
            if (iA00 < 0) {
                int i = tcq.A00;
                Object[] objArr = tcq.A02;
                int i2 = 0;
                int i3 = 0;
                for (Object obj2 : objArr) {
                    if (obj2 != null) {
                        i3++;
                    }
                }
                int i4 = i3 + 1;
                long[] jArr = new long[i4];
                Object[] objArr2 = new Object[i4];
                if (i4 > 1) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i) {
                            break;
                        }
                        long j = tcq.A01[i5];
                        Object obj3 = objArr[i5];
                        if (j > id) {
                            jArr[i2] = id;
                            objArr2[i2] = obj;
                            i2++;
                            break;
                        } else {
                            if (obj3 != null) {
                                jArr[i2] = j;
                                objArr2[i2] = obj3;
                                i2++;
                            }
                            i5++;
                            if (i2 >= i4) {
                                break;
                            }
                        }
                    }
                    if (i5 == i) {
                        i2 = i4 - 1;
                        jArr[i2] = id;
                        objArr2[i2] = obj;
                        TCQ tcq2 = new TCQ();
                        tcq2.A00 = i4;
                        tcq2.A01 = jArr;
                        tcq2.A02 = objArr2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        atomicReference.set(tcq2);
                    } else {
                        while (i2 < i4) {
                            long j2 = tcq.A01[i5];
                            Object obj4 = objArr[i5];
                            if (obj4 != null) {
                                jArr[i2] = j2;
                                objArr2[i2] = obj4;
                                i2++;
                            }
                            i5++;
                        }
                        TCQ tcq22 = new TCQ();
                        tcq22.A00 = i4;
                        tcq22.A01 = jArr;
                        tcq22.A02 = objArr2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        atomicReference.set(tcq22);
                    }
                } else {
                    jArr[i2] = id;
                    objArr2[i2] = obj;
                    TCQ tcq222 = new TCQ();
                    tcq222.A00 = i4;
                    tcq222.A01 = jArr;
                    tcq222.A02 = objArr2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    atomicReference.set(tcq222);
                }
            } else {
                tcq.A02[iA00] = obj;
            }
        }
    }
}
