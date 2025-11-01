package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2i9 */
/* loaded from: classes2.dex */
public final class C57662i9 {
    public C45R A00;
    public int A01;
    public AtomicReference A02;
    public final InterfaceC90164Io A03 = C1CO.A08();
    public final C0Js A07 = (C0Js) C272118f.A01(65750);
    public volatile boolean A08 = false;
    public final AtomicReference A05 = new AtomicReference(EnumC57652i8.A07);
    public final List A04 = new ArrayList();
    public final double[] A06 = new double[8];

    private double A00() {
        double[] dArr = this.A06;
        double d = dArr[3];
        if (d != 0.0d) {
            return d;
        }
        double dAxJ = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987353769L, 2000L);
        dArr[3] = dAxJ;
        return dAxJ;
    }

    private double A01() {
        double[] dArr = this.A06;
        double d = dArr[2];
        if (d != 0.0d) {
            return d;
        }
        double dAxJ = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987288232L, 550L);
        dArr[2] = dAxJ;
        return dAxJ;
    }

    private double A02() {
        double[] dArr = this.A06;
        double d = dArr[1];
        if (d != 0.0d) {
            return d;
        }
        double dAxJ = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987222695L, 150L);
        dArr[1] = dAxJ;
        return dAxJ;
    }

    private synchronized EnumC57652i8 A03() {
        EnumC57652i8 enumC57652i8;
        C45R c45r = this.A00;
        if (c45r == null) {
            enumC57652i8 = EnumC57652i8.A07;
        } else {
            double dAal = c45r.Aal();
            if (dAal < 0.0d) {
                enumC57652i8 = EnumC57652i8.A07;
            } else {
                double[] dArr = this.A06;
                double dAxJ = dArr[0];
                if (dAxJ == 0.0d) {
                    dAxJ = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987746991L, 2L);
                    dArr[0] = dAxJ;
                }
                enumC57652i8 = dAal < dAxJ ? EnumC57652i8.A02 : dAal < A02() ? EnumC57652i8.A06 : dAal < A01() ? EnumC57652i8.A05 : dAal < A00() ? EnumC57652i8.A04 : EnumC57652i8.A03;
            }
        }
        return enumC57652i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0124 A[PHI: r8
      0x0124: PHI (r8v9 long) = (r8v8 long), (r8v12 long) binds: [B:144:0x011c, B:146:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0155 A[PHI: r6
      0x0155: PHI (r6v14 long) = (r6v13 long), (r6v15 long) binds: [B:155:0x014d, B:157:0x0153] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A04(long j, long j2) {
        double dAxJ;
        double dAxJ2;
        List list;
        ArrayList arrayListA02;
        if (j2 <= 0) {
            throw AnonymousClass001.A0L("timeInMs must be positive");
        }
        double d = ((j * 1.0d) / j2) * 8.0d;
        C45R c61412qT = this.A00;
        if (c61412qT == null) {
            double[] dArr = this.A06;
            double dAxJ3 = dArr[4];
            if (dAxJ3 == 0.0d) {
                dAxJ3 = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987091621L, 0L) * 0.01d;
                dArr[4] = dAxJ3;
            }
            c61412qT = new C61412qT(dAxJ3);
            this.A00 = c61412qT;
        }
        c61412qT.A6f(d);
        this.A07.now();
        if (this.A08) {
            this.A01++;
            if (A03() != this.A02.get()) {
                this.A08 = false;
                this.A01 = 1;
            }
            int i = this.A01;
            double[] dArr2 = this.A06;
            double dAxJ4 = dArr2[5];
            if (dAxJ4 == 0.0d) {
                dAxJ4 = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819986960547L, 5L);
                dArr2[5] = dAxJ4;
            }
            if (i >= ((int) dAxJ4) && this.A00 != null) {
                AtomicReference atomicReference = this.A05;
                int iOrdinal = ((EnumC57652i8) atomicReference.get()).ordinal();
                if (iOrdinal == 0) {
                    dAxJ = dArr2[0];
                    if (dAxJ == 0.0d) {
                        dAxJ = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987746991L, 2L);
                        dArr2[0] = dAxJ;
                    }
                    dAxJ2 = 0.0d;
                } else if (iOrdinal == 1) {
                    dAxJ2 = dArr2[0];
                    if (dAxJ2 == 0.0d) {
                        dAxJ2 = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987746991L, 2L);
                        dArr2[0] = dAxJ2;
                    }
                    dAxJ = A02();
                } else if (iOrdinal == 2) {
                    dAxJ2 = A02();
                    dAxJ = A01();
                } else if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        dAxJ2 = A00();
                        dAxJ = 3.4028234663852886E38d;
                    }
                    this.A08 = false;
                    this.A01 = 1;
                    atomicReference.set((EnumC57652i8) this.A02.get());
                    list = this.A04;
                    synchronized (list) {
                        try {
                            arrayListA02 = AbstractC29301Ir.A02(list);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = arrayListA02.iterator();
                    while (it.hasNext()) {
                        ((C4M0) it.next()).Br4((EnumC57652i8) atomicReference.get());
                    }
                } else {
                    dAxJ2 = A01();
                    dAxJ = A00();
                }
                double dAal = this.A00.Aal();
                if (dAal > dAxJ) {
                    double d2 = dArr2[6];
                    if (d2 == 0.0d) {
                        long jAxJ = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987615917L, 20L);
                        long j3 = 0;
                        if (jAxJ >= 0) {
                            j3 = 99;
                            if (jAxJ > 99) {
                                jAxJ = j3;
                            }
                            d2 = 100.0d / (100.0d - jAxJ);
                            dArr2[6] = d2;
                        }
                    }
                    if (dAal > dAxJ * d2) {
                        this.A08 = false;
                        this.A01 = 1;
                        atomicReference.set((EnumC57652i8) this.A02.get());
                        list = this.A04;
                        synchronized (list) {
                        }
                    }
                } else {
                    double d3 = dArr2[7];
                    if (d3 == 0.0d) {
                        long jAxJ2 = ((MobileConfigUnsafeContext) this.A03).AxJ(36591819987615917L, 20L);
                        long j4 = 0;
                        if (jAxJ2 >= 0) {
                            j4 = 99;
                            if (jAxJ2 > 99) {
                                jAxJ2 = j4;
                            }
                            d3 = (100.0d - jAxJ2) / 100.0d;
                            dArr2[7] = d3;
                        }
                    }
                    if (dAal < dAxJ2 * d3) {
                        this.A08 = false;
                        this.A01 = 1;
                        atomicReference.set((EnumC57652i8) this.A02.get());
                        list = this.A04;
                        synchronized (list) {
                        }
                    }
                }
            }
        } else if (this.A05.get() != A03()) {
            this.A08 = true;
            this.A02 = new AtomicReference(A03());
        }
    }
}
