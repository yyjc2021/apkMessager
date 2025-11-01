package p000X;

import com.facebook.common.util.TriState;
import com.facebook.p014gk.store.GatekeeperWriter;
import java.util.ArrayList;

/* renamed from: X.1A9 */
/* loaded from: classes2.dex */
public final class C1A9 implements GatekeeperWriter {
    public C19T A00;
    public C3GK A01;
    public C1BV A02;
    public boolean A03 = false;
    public final C1AD A04;
    public final C19Y A05;
    public final C45H A06;
    public final C1A8 A07;
    public final C19K A08;
    public final C19R A09;

    public C1A9(C19T c19t, C19R c19r, C19Y c19y, C45H c45h, C1A8 c1a8, C19K c19k) {
        this.A06 = c45h;
        this.A05 = c19y;
        this.A09 = c19r;
        this.A00 = c19t;
        this.A08 = c19k;
        this.A07 = c1a8;
        this.A04 = new C1AD(c45h.B2l());
    }

    public static int A00(C1A9 c1a9, String str) {
        C3GK c3gk;
        int iIntValue;
        synchronized (c1a9) {
            c3gk = c1a9.A01;
            if (c3gk == null) {
                c3gk = new C3GK(c1a9.A06);
                c1a9.A01 = c3gk;
            }
        }
        Number numberA0m = C18N.A0m(str, c3gk.A00);
        if (numberA0m == null || (iIntValue = numberA0m.intValue()) == -1) {
            throw AbstractC10760Rg.A04("Unknown gatekeeper: ", str);
        }
        return iIntValue;
    }

    public static void A01(C1A9 c1a9) {
        C19T c19t = c1a9.A00;
        if (c19t != null) {
            c19t.A00.add(new AnonymousClass428());
        }
        if (c1a9.A03) {
            return;
        }
        c1a9.A03 = true;
        C19K c19k = c1a9.A08;
        if (c19k != null) {
            C02M.A07("%s.load", c19k.A00, 464810741);
        }
        try {
            c1a9.A05.A02(c1a9.A04);
            C19R c19r = c1a9.A09;
            if (c19r != null) {
                c19r.A00.A01();
            }
        } finally {
            if (c19k != null) {
                C02M.A00(-1085128165);
            }
        }
    }

    public static void A02(C1A9 c1a9, TriState[] triStateArr, TriState[] triStateArr2, boolean z) {
        ArrayList arrayList;
        C1BV c1bv;
        synchronized (c1a9) {
            A01(c1a9);
            arrayList = new ArrayList();
            int length = triStateArr.length;
            for (int i = 0; i < length; i++) {
                C1AD c1ad = c1a9.A04;
                TriState triStateA01 = c1ad.A01(i);
                TriState triState = triStateArr[i];
                if (triState != null) {
                    if (triState == TriState.UNSET) {
                        c1ad.A03(i);
                    } else {
                        boolean zAsBoolean = triState.asBoolean(false);
                        synchronized (c1ad) {
                            try {
                                c1ad.A02[i] = TriState.valueOf(zAsBoolean);
                                C1AD.A00(c1ad, i);
                            } finally {
                            }
                        }
                    }
                }
                TriState triState2 = triStateArr2[i];
                if (triState2 != null) {
                    if (triState2 == TriState.UNSET) {
                        c1ad.A02(i);
                    } else {
                        boolean zAsBoolean2 = triState2.asBoolean(false);
                        synchronized (c1ad) {
                            try {
                                c1ad.A01[i] = TriState.valueOf(zAsBoolean2);
                                C1AD.A00(c1ad, i);
                            } finally {
                            }
                        }
                    }
                }
                if (z && triStateA01 != c1ad.A01(i)) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            C19K c19k = c1a9.A08;
            if (c19k != null) {
                C02M.A07("%s.save", c19k.A00, 22522486);
            }
            try {
                c1a9.A05.A03(c1a9.A04);
                if (c19k != null) {
                    C02M.A00(-571548417);
                }
            } catch (Throwable th) {
                if (c19k == null) {
                    throw th;
                }
                C02M.A00(-571548417);
                throw th;
            }
        }
        synchronized (c1a9) {
            c1bv = c1a9.A02;
        }
        if (c1bv != null) {
            c1bv.A00.A05(c1a9, arrayList, c1bv.A01);
        }
    }

    public synchronized TriState A03(int i) {
        A01(this);
        return this.A04.A01(i);
    }

    @Deprecated
    public synchronized TriState A04(String str) {
        return A03(A00(this, str));
    }

    public synchronized void A05() {
        int length;
        C1AD c1ad = this.A04;
        synchronized (c1ad) {
            length = c1ad.A02.length;
            for (int i = 0; i < length; i++) {
                c1ad.A03(i);
            }
        }
        for (int i2 = 0; i2 < length; i2++) {
            c1ad.A02(i2);
        }
        this.A05.A03(c1ad);
    }

    public synchronized boolean A06(int i, boolean z) {
        A01(this);
        return this.A04.A01(i).asBoolean(z);
    }
}
