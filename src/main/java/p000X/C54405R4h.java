package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.R4h */
/* loaded from: classes10.dex */
public final class C54405R4h implements InterfaceC88984Cy {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public InterfaceC90384Js A05;
    public C53462QIl A06;
    public C2DQ A07;
    public C2DQ A08;
    public C2DQ A09;
    public C4C6 A0A;
    public C2DR A0B;
    public C4JU A0C;
    public ArrayList A0D;

    private synchronized int A00() {
        return (this.A07.A00() - this.A08.A00()) - this.A09.A00();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.R4h) */
    public static synchronized C2D2 A01(C54405R4h c54405R4h, C2L5 c2l5) {
        C2D2 c2d2;
        synchronized (c54405R4h) {
            C0CO.A02(c2l5);
            c2d2 = (c2l5.A03 && c2l5.A01 == 0) ? c2l5.A04 : null;
        }
        return c2d2;
    }

    private synchronized C2D2 A02(C2L5 c2l5) {
        boolean z = !c2l5.A03;
        C0CO.A04(z);
        c2l5.A01++;
        C0CO.A04(z);
        c2l5.A00++;
        return C2D2.A00(C2D2.A05, new C54391R3r(this, c2l5), c2l5.A04.A09());
    }

    private synchronized ArrayList A03(C2DQ c2dq, Integer num, int i, int i2) {
        Object obj;
        int iMax = Math.max(i, 0);
        int iMax2 = Math.max(i2, 0);
        if (c2dq.A00() <= iMax && c2dq.A01() <= iMax2) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (true) {
            if (c2dq.A00() <= iMax && c2dq.A01() <= iMax2) {
                return arrayListA0t;
            }
            Object objA02 = c2dq.A02();
            C0CO.A02(objA02);
            synchronized (c2dq) {
                try {
                    obj = c2dq.A02.get(objA02);
                } catch (Throwable th) {
                    throw th;
                }
            }
            C2L5 c2l5 = (C2L5) obj;
            C0CO.A02(c2l5);
            int i3 = c2l5.A00;
            try {
                if (num == C0RG.A00) {
                    C53462QIl c53462QIl = this.A06;
                    Integer numValueOf = Integer.valueOf(i3);
                    ArrayList arrayList = c53462QIl.A00;
                    if (arrayList.size() == 20) {
                        arrayList.remove(0);
                        c53462QIl.A01.remove(0);
                    }
                    arrayList.add(objA02);
                    c53462QIl.A01.add(numValueOf);
                } else {
                    ArrayList arrayList2 = this.A0D;
                    if (arrayList2.size() == this.A02) {
                        arrayList2.remove(0);
                    }
                    arrayList2.add(objA02);
                }
                c2dq.A03(objA02);
                arrayListA0t.add((C2L5) this.A07.A03(objA02));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void A04(C54405R4h c54405R4h) {
        ArrayList arrayListA03;
        ArrayList arrayListA032;
        synchronized (c54405R4h) {
            C2DR c2dr = c54405R4h.A0B;
            int iA07 = AbstractC50863Ofy.A07(c2dr.A00, c54405R4h.A00(), c2dr.A03);
            C2DR c2dr2 = c54405R4h.A0B;
            int iA072 = AbstractC50863Ofy.A07(c2dr2.A02, c54405R4h.Asj(), c2dr2.A04);
            long j = c54405R4h.A03;
            int i = (int) ((iA07 * j) / 1000);
            int i2 = (int) ((iA072 * j) / 1000);
            arrayListA03 = c54405R4h.A03(c54405R4h.A08, C0RG.A00, i, i2);
            arrayListA032 = c54405R4h.A03(c54405R4h.A09, C0RG.A01, iA07 - i, iA072 - i2);
            c54405R4h.A09(arrayListA03);
            c54405R4h.A09(arrayListA032);
        }
        c54405R4h.A07(arrayListA03);
        c54405R4h.A07(arrayListA032);
        A08(arrayListA03);
        A08(arrayListA032);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.R4h) */
    public static synchronized void A05(C54405R4h c54405R4h) {
        synchronized (c54405R4h) {
            if (c54405R4h.A04 + c54405R4h.A0B.A05 <= SystemClock.uptimeMillis()) {
                c54405R4h.A04 = SystemClock.uptimeMillis();
                C2DR c2dr = (C2DR) c54405R4h.A05.get();
                C0CO.A03(c2dr, "mMemoryCacheParamsSupplier returned null");
                c54405R4h.A0B = c2dr;
            }
        }
    }

    public static void A06(C2L5 c2l5) {
        InterfaceC88644Bd interfaceC88644Bd;
        if (c2l5 == null || (interfaceC88644Bd = c2l5.A05) == null) {
            return;
        }
        interfaceC88644Bd.C3s(c2l5.A06, false);
    }

    private void A07(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2D2.A04(A01(this, (C2L5) it.next()));
            }
        }
    }

    public static void A08(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                A06((C2L5) it.next());
            }
        }
    }

    private synchronized void A09(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2L5 c2l5 = (C2L5) it.next();
                C0CO.A02(c2l5);
                C0CO.A04(!c2l5.A03);
                c2l5.A03 = true;
            }
        }
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 ACv(C2D2 c2d2, Object obj) {
        return ACw(c2d2, null, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0021  */
    @Override // p000X.InterfaceC88984Cy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D2 ACw(C2D2 c2d2, InterfaceC88644Bd interfaceC88644Bd, Object obj) {
        C2L5 c2l5;
        C2L5 c2l52;
        C2D2 c2d2A02;
        C2D2 c2d2A01;
        Integer num;
        C0CO.A02(obj);
        C0CO.A02(c2d2);
        A05(this);
        synchronized (this) {
            c2l5 = (C2L5) this.A08.A03(obj);
            c2l52 = (C2L5) this.A09.A03(obj);
            int iIntValue = 0;
            if (c2l5 != null) {
                boolean z = c2l52 == null;
                C0CO.A04(z);
                C2DQ c2dq = this.A07;
                C2L5 c2l53 = (C2L5) c2dq.A03(obj);
                c2d2A02 = null;
                if (c2l53 != null) {
                    C0CO.A04(!c2l53.A03);
                    c2l53.A03 = true;
                    c2d2A01 = A01(this, c2l53);
                } else {
                    c2d2A01 = null;
                }
                int iBEJ = this.A0C.BEJ(c2d2.A09());
                if (iBEJ <= this.A0B.A01 && A00() <= this.A0B.A00 - 1) {
                    if (Asj() <= this.A0B.A02 - iBEJ) {
                        C2L5 c2l54 = new C2L5(c2d2, interfaceC88644Bd, obj, -1);
                        C53462QIl c53462QIl = this.A06;
                        int iIndexOf = c53462QIl.A00.indexOf(obj);
                        if (iIndexOf >= 0 && (num = (Integer) c53462QIl.A01.get(iIndexOf)) != null) {
                            iIntValue = num.intValue();
                        }
                        c2l54.A00 = iIntValue;
                        c2dq.A06(obj, c2l54);
                        c2d2A02 = A02(c2l54);
                    }
                }
            }
        }
        C2D2.A04(c2d2A01);
        A06(c2l5);
        A06(c2l52);
        A04(this);
        return c2d2A02;
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized boolean AI2(InterfaceC75593dJ interfaceC75593dJ) {
        return AbstractC50863Ofy.A1T(this.A07.A04(interfaceC75593dJ));
    }

    @Override // p000X.InterfaceC88864Cj
    public C2D2 AW5(Object obj) {
        C2L5 c2l5;
        C2L5 c2l52;
        Object obj2;
        C2D2 c2d2A02;
        C0CO.A02(obj);
        synchronized (this) {
            c2l5 = (C2L5) this.A08.A03(obj);
            c2l52 = (C2L5) this.A09.A03(obj);
            C2DQ c2dq = this.A07;
            synchronized (c2dq) {
                try {
                    obj2 = c2dq.A02.get(obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            C2L5 c2l53 = (C2L5) obj2;
            if (c2l53 != null) {
                c2d2A02 = A02(c2l53);
            } else {
                try {
                    C53462QIl c53462QIl = this.A06;
                    if (c53462QIl.A00.contains(obj)) {
                        int i = this.A03 + this.A00;
                        if (i <= 900) {
                            this.A03 = i;
                        }
                        ArrayList arrayList = c53462QIl.A00;
                        int iIndexOf = arrayList.indexOf(obj);
                        if (iIndexOf >= 0) {
                            ArrayList arrayList2 = c53462QIl.A01;
                            Integer numValueOf = Integer.valueOf(((Integer) arrayList2.get(iIndexOf)).intValue() + 1);
                            if (iIndexOf == 19) {
                                arrayList2.set(19, numValueOf);
                            } else {
                                arrayList.remove(iIndexOf);
                                arrayList2.remove(iIndexOf);
                                arrayList.add(obj);
                                arrayList2.add(numValueOf);
                            }
                        }
                    } else {
                        int i2 = this.A03;
                        int i3 = this.A00;
                        if (i2 - i3 >= 100 && this.A0D.contains(obj)) {
                            this.A03 -= i3;
                        }
                    }
                    c2d2A02 = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        A06(c2l5);
        A06(c2l52);
        A05(this);
        A04(this);
        return c2d2A02;
    }

    @Override // p000X.InterfaceC88984Cy
    public synchronized int An4() {
        return this.A08.A00() + this.A09.A00();
    }

    @Override // p000X.InterfaceC88984Cy
    public synchronized int An5() {
        return this.A08.A01() + this.A09.A01();
    }

    @Override // p000X.InterfaceC88984Cy
    public synchronized int Asj() {
        return (this.A07.A01() - this.A08.A01()) - this.A09.A01();
    }

    @Override // p000X.InterfaceC88984Cy
    public C2DR Ayo() {
        return this.A0B;
    }

    @Override // p000X.InterfaceC88864Cj
    public int Co9(InterfaceC75593dJ interfaceC75593dJ) {
        ArrayList arrayListA05;
        ArrayList arrayListA052;
        ArrayList arrayListA053;
        synchronized (this) {
            arrayListA05 = this.A08.A05(interfaceC75593dJ);
            arrayListA052 = this.A09.A05(interfaceC75593dJ);
            arrayListA053 = this.A07.A05(interfaceC75593dJ);
            A09(arrayListA053);
        }
        A07(arrayListA053);
        A08(arrayListA05);
        A08(arrayListA052);
        A05(this);
        A04(this);
        return arrayListA053.size();
    }

    @Override // p000X.InterfaceC88984Cy
    public C2D2 Csn(Object obj) {
        C2L5 c2l5;
        boolean z;
        C2D2 c2d2;
        C0CO.A02(obj);
        synchronized (this) {
            c2l5 = (C2L5) this.A08.A03(obj);
            if (c2l5 == null) {
                c2l5 = (C2L5) this.A09.A03(obj);
            }
            if (c2l5 != null) {
                C2L5 c2l52 = (C2L5) this.A07.A03(obj);
                C0CO.A02(c2l52);
                C0CO.A04(c2l52.A01 == 0);
                c2d2 = c2l52.A04;
                z = true;
            } else {
                c2d2 = null;
            }
        }
        if (z) {
            A06(c2l5);
        }
        return c2d2;
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        ArrayList arrayListA03;
        ArrayList arrayListA032;
        double dBLC = this.A0A.BLC(c4k0);
        synchronized (this) {
            int i = 0;
            int iMax = Math.max(0, ((int) (this.A07.A01() * (1.0d - dBLC))) - Asj());
            C2DQ c2dq = this.A09;
            int iA01 = c2dq.A01();
            int iMax2 = Math.max(0, iMax - iA01);
            if (iMax > iA01) {
                iMax = iA01;
                i = iMax2;
            }
            arrayListA03 = A03(this.A08, C0RG.A00, Integer.MAX_VALUE, i);
            arrayListA032 = A03(c2dq, C0RG.A01, Integer.MAX_VALUE, iMax);
            A09(arrayListA03);
            A09(arrayListA032);
        }
        A07(arrayListA03);
        A07(arrayListA032);
        A08(arrayListA03);
        A08(arrayListA032);
        A05(this);
        A04(this);
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized boolean contains(Object obj) {
        boolean zContainsKey;
        C2DQ c2dq = this.A07;
        synchronized (c2dq) {
            zContainsKey = c2dq.A02.containsKey(obj);
        }
        return zContainsKey;
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized int getCount() {
        return this.A07.A00();
    }

    @Override // p000X.InterfaceC88864Cj
    public synchronized int getSizeInBytes() {
        return this.A07.A01();
    }
}
