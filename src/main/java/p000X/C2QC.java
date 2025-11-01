package p000X;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.2QC */
/* loaded from: classes2.dex */
public final class C2QC extends C45T {
    public static final C2QD A08 = new C2QD();
    public final C89744Gn A00;
    public final C89744Gn A01;
    public final C44101wk A02;
    public final C2QD A03;
    public final ThreadLocal A04;
    public final List A05;
    public final List A06;
    public final AtomicBoolean A07;

    public C2QC(C44101wk c44101wk, List list, List list2) {
        this.A02 = c44101wk;
        this.A01 = c44101wk.A0V() == null ? null : ((C2Q0) c44101wk.A0V()).A01;
        this.A00 = c44101wk.A0V() == null ? null : ((C2Q0) c44101wk.A0V()).A00;
        this.A06 = list;
        this.A05 = list2;
        this.A04 = new ThreadLocal() { // from class: X.2QE
            public C2QE() {
            }

            @Override // java.lang.ThreadLocal
            public /* bridge */ /* synthetic */ Object initialValue() {
                C2QD c2qd = new C2QD();
                C2QD c2qd2 = C2QC.A08;
                c2qd.A01 = c2qd2.A01;
                c2qd.A00 = c2qd2.A00;
                return c2qd;
            }
        };
        this.A03 = new C2QD();
        this.A07 = new AtomicBoolean(false);
    }

    public static boolean A00(C2QC c2qc, Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        C89744Gn c89744Gn = c2qc.A01;
        if (c89744Gn == null) {
            return obj.equals(obj2);
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        AtomicBoolean atomicBoolean = c2qc.A07;
        boolean zCompareAndSet = atomicBoolean.compareAndSet(false, true);
        C2QD c2qd = zCompareAndSet ? c2qc.A03 : (C2QD) c2qc.A04.get();
        if (AnonymousClass050.reduceMemorySpikeDataDiffSection && c4aq != null && c2qd != null) {
            Object obj3 = c2qd.A01;
            C2QD c2qd2 = A08;
            if (obj3 == c2qd2.A01) {
                c2qd.A01 = obj;
                c2qd.A00 = obj2;
                try {
                    Object objA00 = c89744Gn.A00(c2qd);
                    if (objA00 == null) {
                        return false;
                    }
                    boolean zBooleanValue = ((Boolean) objA00).booleanValue();
                    c2qd.A01 = c2qd2.A01;
                    c2qd.A00 = c2qd2.A00;
                    if (zCompareAndSet) {
                        atomicBoolean.set(false);
                    }
                    return zBooleanValue;
                } finally {
                    c2qd.A01 = c2qd2.A01;
                    c2qd.A00 = c2qd2.A00;
                    if (zCompareAndSet) {
                        atomicBoolean.set(false);
                    }
                }
            }
        }
        C2QD c2qd3 = new C2QD();
        c2qd3.A01 = obj;
        c2qd3.A00 = obj2;
        return AnonymousClass001.A1U(c89744Gn.A00(c2qd3));
    }

    @Override // p000X.C45T
    public int A02() {
        List list = this.A05;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // p000X.C45T
    public int A03() {
        List list = this.A06;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // p000X.C45T
    public boolean A04(int i, int i2) {
        List list;
        List list2 = this.A06;
        if (list2 == null || (list = this.A05) == null) {
            return false;
        }
        Object obj = list2.get(i);
        Object obj2 = list.get(i2);
        if (obj == obj2) {
            return true;
        }
        C89744Gn c89744Gn = this.A00;
        if (c89744Gn == null) {
            return obj.equals(obj2);
        }
        C82803sj c82803sj = new C82803sj();
        c82803sj.A01 = obj;
        c82803sj.A00 = obj2;
        return ((Boolean) c89744Gn.A00(c82803sj)).booleanValue();
    }

    @Override // p000X.C45T
    public boolean A05(int i, int i2) {
        List list;
        List list2 = this.A06;
        if (list2 == null || (list = this.A05) == null) {
            return false;
        }
        return A00(this, list2.get(i), list.get(i2));
    }
}
