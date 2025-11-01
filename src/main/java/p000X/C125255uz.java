package p000X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.5uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125255uz {
    public static final C125265v0 A01 = new C125265v0();
    public static volatile C125255uz A02;
    public final Set A00 = new LinkedHashSet();

    private final Set A00() {
        Set set = this.A00;
        synchronized (set) {
            if (set.isEmpty()) {
                return null;
            }
            return AbstractC12100Xa.A0x(set);
        }
    }

    public void A01(int i, int i2) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A01(i, i2);
            }
        }
    }

    public void A02(int i, int i2, long j) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A02(i, i2, j);
            }
        }
    }

    public void A03(int i, int i2, long j, long j2, short s) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A03(i, i2, j, j2, s);
            }
        }
    }

    public void A04(int i, int i2, String str, double d) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A04(i, i2, str, d);
            }
        }
    }

    public void A05(int i, int i2, String str, int i3) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A05(i, i2, str, i3);
            }
        }
    }

    public void A06(int i, int i2, String str, long j) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A06(i, i2, str, j);
            }
        }
    }

    public void A07(int i, int i2, String str, String str2) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A07(i, i2, str, str2);
            }
        }
    }

    public void A08(int i, int i2, String str, String str2, long j) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A08(i, i2, str, str2, j);
            }
        }
    }

    public void A09(int i, int i2, String str, boolean z) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A09(i, i2, str, z);
            }
        }
    }

    public void A0A(int i, int i2, String str, String[] strArr) {
        Set setA00 = A00();
        if (setA00 != null) {
            Iterator it = setA00.iterator();
            while (it.hasNext()) {
                ((C125255uz) it.next()).A0A(i, i2, str, strArr);
            }
        }
    }
}
