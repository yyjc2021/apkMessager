package p000X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Queue;
import java.util.Set;

/* renamed from: X.4Gc */
/* loaded from: classes3.dex */
public abstract class AbstractC89634Gc implements C4F3 {
    public final SparseArray A00;
    public final AnonymousClass456 A01;
    public final C2DW A02;
    public final C2DW A03;
    public final C2AW A04;
    public final Set A05;
    public final InterfaceC876946j A06;
    public final String A07;

    public AbstractC89634Gc(AnonymousClass456 anonymousClass456, C2AW c2aw, InterfaceC876946j interfaceC876946j) {
        C24750yX.A0G(anonymousClass456, 1);
        C24750yX.A0G(c2aw, 2);
        C24750yX.A0G(interfaceC876946j, 3);
        this.A07 = getClass().getSimpleName();
        this.A01 = anonymousClass456;
        this.A04 = c2aw;
        this.A00 = new SparseArray();
        this.A06 = interfaceC876946j;
        A00(new SparseIntArray(0));
        this.A05 = Collections.newSetFromMap(new IdentityHashMap());
        this.A02 = new C2DW();
        this.A03 = new C2DW();
    }

    private final synchronized void A00(SparseIntArray sparseIntArray) {
        SparseArray sparseArray = this.A00;
        sparseArray.clear();
        SparseIntArray sparseIntArray2 = this.A04.A02;
        int size = sparseIntArray2.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseIntArray2.keyAt(i);
            sparseArray.put(iKeyAt, new C2DV(iKeyAt, sparseIntArray2.valueAt(i), sparseIntArray.get(iKeyAt, 0)));
        }
    }

    public abstract int A01(int i);

    public int A02(Object obj) {
        C4JE c4je = (C4JE) obj;
        if (c4je != null) {
            return c4je.getSize();
        }
        C0CO.A02(c4je);
        throw C0RU.createAndThrow();
    }

    public abstract Object A03(int i);

    public synchronized Object A04(C2DV c2dv) {
        Object objPoll;
        objPoll = c2dv.A02.poll();
        if (objPoll != null) {
            c2dv.A00++;
        }
        return objPoll;
    }

    public void A05(Object obj) {
        C4JE c4je = (C4JE) obj;
        if (c4je != null) {
            c4je.close();
        } else {
            C0CO.A02(c4je);
            throw C0RU.createAndThrow();
        }
    }

    public boolean A06(Object obj) {
        return true;
    }

    @Override // p000X.C4F3, p000X.C4AP
    public void Cml(Object obj) {
        C24750yX.A0G(obj, 0);
        int iA02 = A02(obj);
        synchronized (this) {
            try {
                C2DV c2dv = (C2DV) this.A00.get(iA02);
                if (!this.A05.remove(obj)) {
                    AbstractC17300kB.A0A(this.A07, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iA02));
                    A05(obj);
                } else if (c2dv != null) {
                    int i = c2dv.A00;
                    Queue queue = c2dv.A02;
                    if (i + queue.size() > c2dv.A01 || !A06(obj)) {
                        int i2 = c2dv.A00;
                        if (i2 <= 0) {
                            C0CO.A04(false);
                            throw C0RU.createAndThrow();
                        }
                        c2dv.A00 = i2 - 1;
                        A05(obj);
                        this.A03.A00(iA02);
                    } else {
                        int i3 = c2dv.A00;
                        if (i3 > 0) {
                            c2dv.A00 = i3 - 1;
                            queue.add(obj);
                        } else {
                            AbstractC17300kB.A0A("BUCKET", "Tried to release value %s from an empty bucket!", obj);
                        }
                        C2DW c2dw = this.A02;
                        c2dw.A00++;
                        c2dw.A01 += iA02;
                        this.A03.A00(iA02);
                    }
                } else {
                    A05(obj);
                    this.A03.A00(iA02);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        int i;
        ArrayList arrayList;
        synchronized (this) {
            SparseArray sparseArray = this.A00;
            arrayList = new ArrayList(sparseArray.size());
            SparseIntArray sparseIntArray = new SparseIntArray();
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object objValueAt = sparseArray.valueAt(i2);
                if (objValueAt == null) {
                    throw AnonymousClass001.A0O();
                }
                C2DV c2dv = (C2DV) objValueAt;
                if (c2dv.A02.size() > 0) {
                    arrayList.add(c2dv);
                }
                sparseIntArray.put(sparseArray.keyAt(i2), c2dv.A00);
            }
            A00(sparseIntArray);
            C2DW c2dw = this.A02;
            c2dw.A00 = 0;
            c2dw.A01 = 0;
        }
        int size2 = arrayList.size();
        for (i = 0; i < size2; i++) {
            C2DV c2dv2 = (C2DV) arrayList.get(i);
            while (true) {
                Object objPoll = c2dv2.A02.poll();
                if (objPoll == null) {
                    break;
                } else {
                    A05(objPoll);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0035 A[Catch: all -> 0x00aa, TryCatch #2 {, blocks: (B:65:0x0010, B:67:0x0016, B:69:0x001e, B:105:0x00a5, B:106:0x00a9, B:70:0x0035, B:72:0x0044, B:92:0x0082, B:100:0x0097, B:77:0x0052, B:80:0x005d, B:82:0x0062, B:83:0x0066), top: B:114:0x0010 }] */
    @Override // p000X.C4F3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object get(int i) throws Throwable {
        Object objA04;
        int iA01 = A01(i);
        synchronized (this) {
            try {
                SparseArray sparseArray = this.A00;
                C2DV c2dv = (C2DV) sparseArray.get(iA01);
                if (c2dv != null) {
                    objA04 = A04(c2dv);
                    if (objA04 == null) {
                        C2DW c2dw = this.A03;
                        c2dw.A00++;
                        c2dw.A01 += iA01;
                        if (c2dv != null) {
                            c2dv.A00++;
                        }
                        try {
                            objA04 = A03(iA01);
                        } catch (Throwable th) {
                            synchronized (this) {
                                c2dw.A00(iA01);
                                C2DV c2dv2 = (C2DV) sparseArray.get(iA01);
                                if (c2dv2 != null) {
                                    int i2 = c2dv2.A00;
                                    if (i2 <= 0) {
                                        C0CO.A04(false);
                                        throw C0RU.createAndThrow();
                                    }
                                    c2dv2.A00 = i2 - 1;
                                }
                                Class cls = Error.class;
                                if (!cls.isInstance(th)) {
                                    cls = RuntimeException.class;
                                    if (!cls.isInstance(th)) {
                                        objA04 = null;
                                    }
                                }
                                throw ((Throwable) cls.cast(th));
                            }
                        }
                        synchronized (this) {
                            if (!this.A05.add(objA04)) {
                                throw C18N.A0k();
                            }
                        }
                        if (objA04 == null) {
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                    } else {
                        if (!this.A05.add(objA04)) {
                            throw C18N.A0k();
                        }
                        int iA02 = A02(objA04);
                        C2DW c2dw2 = this.A03;
                        c2dw2.A00++;
                        c2dw2.A01 += iA02;
                        this.A02.A00(iA02);
                    }
                }
                return objA04;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
