package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.2DO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2DO implements InterfaceC88864Cj, InterfaceC88984Cy {
    public C2DR A00;
    public long A01;
    public final C2DQ A02;
    public final C2DQ A03;
    public final Map A04 = new WeakHashMap();
    public final boolean A05;
    public final InterfaceC90384Js A06;
    public final InterfaceC88644Bd A07;
    public final C4C6 A08;
    public final C4JU A09;
    public final boolean A0A;

    public C2DO(InterfaceC90384Js interfaceC90384Js, InterfaceC88644Bd interfaceC88644Bd, C4C6 c4c6, final C4JU c4ju, boolean z, boolean z2) {
        this.A09 = c4ju;
        this.A03 = new C2DQ(new C4JU() { // from class: X.2DP
            @Override // p000X.C4JU
            public /* bridge */ /* synthetic */ int BEJ(Object obj) {
                C2L5 c2l5 = (C2L5) obj;
                return this.A00.A05 ? c2l5.A02 : c4ju.BEJ(c2l5.A04.A09());
            }
        });
        this.A02 = new C2DQ(new C4JU() { // from class: X.2DP
            @Override // p000X.C4JU
            public /* bridge */ /* synthetic */ int BEJ(Object obj) {
                C2L5 c2l5 = (C2L5) obj;
                return this.A00.A05 ? c2l5.A02 : c4ju.BEJ(c2l5.A04.A09());
            }
        });
        this.A08 = c4c6;
        this.A06 = interfaceC90384Js;
        Object obj = interfaceC90384Js.get();
        if (obj == null) {
            C0CO.A03(obj, "mMemoryCacheParamsSupplier returned null");
            throw C0RU.createAndThrow();
        }
        this.A00 = (C2DR) obj;
        this.A01 = SystemClock.uptimeMillis();
        this.A07 = interfaceC88644Bd;
        this.A05 = z;
        this.A0A = z2;
    }

    private synchronized C2D2 A00(final C2L5 c2l5) {
        boolean z = !c2l5.A03;
        if (!z) {
            C0CO.A04(z);
            throw C0RU.createAndThrow();
        }
        c2l5.A01++;
        return C2D2.A00(C2D2.A05, new C4AP() { // from class: X.2bu
            @Override // p000X.C4AP
            public void Cml(Object obj) {
                boolean z2;
                C2D2 c2d2A01;
                InterfaceC88644Bd interfaceC88644Bd;
                C2DO c2do = this;
                C2L5 c2l52 = c2l5;
                synchronized (c2do) {
                    int i = c2l52.A01;
                    if (i <= 0) {
                        C0CO.A04(false);
                        throw C0RU.createAndThrow();
                    }
                    int i2 = i - 1;
                    c2l52.A01 = i2;
                    if (c2l52.A03 || i2 != 0) {
                        z2 = false;
                    } else {
                        c2do.A03.A06(c2l52.A06, c2l52);
                        z2 = true;
                    }
                    c2d2A01 = C2DO.A01(c2l52, c2do);
                }
                C2D2.A04(c2d2A01);
                if (z2 && (interfaceC88644Bd = c2l52.A05) != null) {
                    interfaceC88644Bd.C3s(c2l52.A06, true);
                }
                C2DO.A05(c2do);
                C2DO.A04(c2do);
            }
        }, c2l5.A04.A09());
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2DO) */
    public static synchronized C2D2 A01(C2L5 c2l5, C2DO c2do) {
        C2D2 c2d2;
        synchronized (c2do) {
            if (c2l5 == null) {
                C0CO.A02(c2l5);
                throw C0RU.createAndThrow();
            }
            c2d2 = (c2l5.A03 && c2l5.A01 == 0) ? c2l5.A04 : null;
        }
        return c2d2;
    }

    private synchronized ArrayList A02(int i, int i2) {
        int iMax = Math.max(i, 0);
        int iMax2 = Math.max(i2, 0);
        C2DQ c2dq = this.A03;
        if (c2dq.A00() <= iMax && c2dq.A01() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (c2dq.A00() <= iMax && c2dq.A01() <= iMax2) {
                break;
            }
            Object objA02 = c2dq.A02();
            if (objA02 != null) {
                c2dq.A03(objA02);
                arrayList.add((C2L5) this.A02.A03(objA02));
            } else {
                if (!this.A0A) {
                    throw AnonymousClass001.A0P(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(c2dq.A00()), Integer.valueOf(c2dq.A01())));
                }
                synchronized (c2dq) {
                    try {
                        if (c2dq.A02.isEmpty()) {
                            c2dq.A00 = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return arrayList;
    }

    public static void A03(C2L5 c2l5) {
        InterfaceC88644Bd interfaceC88644Bd;
        if (c2l5 == null || (interfaceC88644Bd = c2l5.A05) == null) {
            return;
        }
        interfaceC88644Bd.C3s(c2l5.A06, false);
    }

    public static void A04(C2DO c2do) {
        ArrayList arrayListA02;
        synchronized (c2do) {
            C2DR c2dr = c2do.A00;
            int iMin = Math.min(c2dr.A03, c2dr.A00 - (c2do.A02.A00() - c2do.A03.A00()));
            C2DR c2dr2 = c2do.A00;
            arrayListA02 = c2do.A02(iMin, Math.min(c2dr2.A04, c2dr2.A02 - c2do.Asj()));
            c2do.A08(arrayListA02);
        }
        c2do.A06(arrayListA02);
        A07(arrayListA02);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.2DO) */
    public static synchronized void A05(C2DO c2do) {
        synchronized (c2do) {
            if (c2do.A01 + c2do.A00.A05 <= SystemClock.uptimeMillis()) {
                c2do.A01 = SystemClock.uptimeMillis();
                C2DR c2dr = (C2DR) c2do.A06.get();
                if (c2dr == null) {
                    C0CO.A03(c2dr, "mMemoryCacheParamsSupplier returned null");
                    throw C0RU.createAndThrow();
                }
                c2do.A00 = c2dr;
            }
        }
    }

    private void A06(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2D2.A04(A01((C2L5) it.next(), this));
            }
        }
    }

    public static void A07(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                A03((C2L5) it.next());
            }
        }
    }

    private synchronized void A08(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2L5 c2l5 = (C2L5) it.next();
                if (c2l5 != null) {
                    boolean z = !c2l5.A03;
                    if (z) {
                        c2l5.A03 = true;
                    } else {
                        C0CO.A04(z);
                    }
                } else {
                    C0CO.A02(c2l5);
                }
                throw C0RU.createAndThrow();
            }
        }
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 ACv(C2D2 c2d2, Object obj) {
        return ACw(c2d2, this.A07, obj);
    }

    @Override // p000X.InterfaceC88984Cy
    public C2D2 ACw(C2D2 c2d2, InterfaceC88644Bd interfaceC88644Bd, Object obj) {
        C2L5 c2l5;
        C2D2 c2d2A00;
        C2D2 c2d2A01;
        if (obj == null) {
            C0CO.A02(obj);
            throw C0RU.createAndThrow();
        }
        A05(this);
        synchronized (this) {
            C2DQ c2dq = this.A03;
            c2l5 = (C2L5) c2dq.A03(obj);
            C2DQ c2dq2 = this.A02;
            C2L5 c2l52 = (C2L5) c2dq2.A03(obj);
            c2d2A00 = null;
            if (c2l52 != null) {
                boolean z = !c2l52.A03;
                if (!z) {
                    C0CO.A04(z);
                    throw C0RU.createAndThrow();
                }
                c2l52.A03 = true;
                c2d2A01 = A01(c2l52, this);
            } else {
                c2d2A01 = null;
            }
            int iBEJ = this.A09.BEJ(c2d2.A09());
            if (iBEJ <= this.A00.A01) {
                try {
                    if (c2dq2.A00() - c2dq.A00() <= this.A00.A00 - 1 && Asj() <= this.A00.A02 - iBEJ) {
                        C2L5 c2l53 = this.A05 ? new C2L5(c2d2, interfaceC88644Bd, obj, iBEJ) : new C2L5(c2d2, interfaceC88644Bd, obj, -1);
                        c2dq2.A06(obj, c2l53);
                        c2d2A00 = A00(c2l53);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C2D2.A04(c2d2A01);
        A03(c2l5);
        A04(this);
        return c2d2A00;
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized boolean AI2(InterfaceC75593dJ interfaceC75593dJ) {
        return !this.A02.A04(interfaceC75593dJ).isEmpty();
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 AW5(Object obj) {
        C2L5 c2l5;
        Object obj2;
        C2D2 c2d2A00;
        if (obj == null) {
            C0CO.A02(obj);
            throw C0RU.createAndThrow();
        }
        synchronized (this) {
            c2l5 = (C2L5) this.A03.A03(obj);
            C2DQ c2dq = this.A02;
            synchronized (c2dq) {
                obj2 = c2dq.A02.get(obj);
            }
            C2L5 c2l52 = (C2L5) obj2;
            c2d2A00 = c2l52 != null ? A00(c2l52) : null;
        }
        A03(c2l5);
        A05(this);
        A04(this);
        return c2d2A00;
    }

    @Override // p000X.InterfaceC88984Cy
    public synchronized int An4() {
        return this.A03.A00();
    }

    @Override // p000X.InterfaceC88984Cy
    public synchronized int An5() {
        return this.A03.A01();
    }

    @Override // p000X.InterfaceC88984Cy
    public synchronized int Asj() {
        return this.A02.A01() - this.A03.A01();
    }

    @Override // p000X.InterfaceC88984Cy
    public C2DR Ayo() {
        return this.A00;
    }

    @Override // p000X.InterfaceC88864Cj
    public int Co9(InterfaceC75593dJ interfaceC75593dJ) {
        ArrayList arrayListA05;
        ArrayList arrayListA052;
        synchronized (this) {
            arrayListA05 = this.A03.A05(interfaceC75593dJ);
            arrayListA052 = this.A02.A05(interfaceC75593dJ);
            A08(arrayListA052);
        }
        A06(arrayListA052);
        A07(arrayListA05);
        A05(this);
        A04(this);
        return arrayListA052.size();
    }

    @Override // p000X.InterfaceC88984Cy
    public C2D2 Csn(Object obj) {
        C2L5 c2l5;
        boolean z;
        C2D2 c2d2;
        C0CO.A02(obj);
        synchronized (this) {
            c2l5 = (C2L5) this.A03.A03(obj);
            if (c2l5 != null) {
                C2L5 c2l52 = (C2L5) this.A02.A03(obj);
                C0CO.A02(c2l52);
                C0CO.A04(c2l52.A01 == 0);
                c2d2 = c2l52.A04;
                z = true;
            } else {
                c2d2 = null;
            }
        }
        if (z) {
            A03(c2l5);
        }
        return c2d2;
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        ArrayList arrayListA02;
        double dBLC = this.A08.BLC(c4k0);
        synchronized (this) {
            arrayListA02 = A02(Integer.MAX_VALUE, Math.max(0, ((int) (this.A02.A01() * (1.0d - dBLC))) - Asj()));
            A08(arrayListA02);
        }
        A06(arrayListA02);
        A07(arrayListA02);
        A05(this);
        A04(this);
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized boolean contains(Object obj) {
        boolean zContainsKey;
        C2DQ c2dq = this.A02;
        synchronized (c2dq) {
            zContainsKey = c2dq.A02.containsKey(obj);
        }
        return zContainsKey;
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized int getCount() {
        return this.A02.A00();
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized int getSizeInBytes() {
        return this.A02.A01();
    }
}
