package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Deprecated;

/* renamed from: X.02A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02A {
    public static C02A A02;
    public static final C02B A03 = new C02B();
    public final C02G A00;
    public final C02C A01 = C02C.A06.A00();

    public final Integer A00(String str) {
        Integer num;
        C24750yX.A0G(str, 0);
        int iA00 = AbstractC066707j.A00(str);
        if (iA00 < 0) {
            iA00 = -3;
        }
        if (!(iA00 >= 0)) {
            return C0RG.A01;
        }
        C02C c02c = this.A01;
        synchronized (c02c) {
            num = c02c.A04[iA00];
        }
        return num;
    }

    @Deprecated(message = "")
    public final String A01(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        C02G c02g = this.A00;
        int iA00 = AbstractC066707j.A00(str);
        if (iA00 < 0) {
            iA00 = -3;
        }
        synchronized (c02g) {
            str2 = null;
            if (iA00 != -3 && iA00 != -2 && iA00 != -1) {
                str2 = c02g.A05[iA00];
            }
        }
        return str2;
    }

    public final void A02(InterfaceC09220Jm interfaceC09220Jm) {
        C24750yX.A0G(interfaceC09220Jm, 0);
        C02C c02c = this.A01;
        synchronized (c02c) {
            Iterator it = c02c.A01.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                Object next = it.next();
                C24750yX.A0C(next);
                if (((C08250Eh) next).A00 == interfaceC09220Jm) {
                    it.remove();
                }
            }
        }
    }

    public final void A03(InterfaceC09220Jm interfaceC09220Jm, Executor executor) {
        C24750yX.A0G(executor, 0);
        C24750yX.A0G(interfaceC09220Jm, 1);
        C02C c02c = this.A01;
        synchronized (c02c) {
            C08250Eh c08250Eh = new C08250Eh(interfaceC09220Jm, executor);
            c02c.A01.add(c08250Eh);
            int i = c02c.A00;
            for (int i2 = 0; i2 < i; i2++) {
                Integer[] numArr = c02c.A04;
                if (numArr[i2] != C0RG.A00) {
                    String strA01 = C0OB.A01(i2);
                    Integer num = numArr[i2];
                    C24750yX.A0G(strA01, 0);
                    C24750yX.A0G(num, 1);
                    c08250Eh.A01.execute(new C0OY(c08250Eh, num, strA01));
                }
                if (c02c.A02.get(i2)) {
                    String strA012 = C0OB.A01(i2);
                    C24750yX.A0G(strA012, 0);
                    c08250Eh.A01.execute(new RunnableC10180Op(c08250Eh, strA012));
                }
            }
        }
    }

    public final boolean A04(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.A03(context);
    }

    public final boolean A05(Context context, String str) {
        boolean zA04;
        C24750yX.A0G(context, 1);
        C02G c02g = this.A00;
        synchronized (c02g) {
            c02g.A03(context);
            zA04 = c02g.A04(str);
        }
        return zA04;
    }

    public final boolean A06(String str) {
        C24750yX.A0G(str, 0);
        return this.A00.A04(str);
    }

    public final boolean A07(String str) {
        boolean z = false;
        C24750yX.A0G(str, 0);
        int iA00 = AbstractC066707j.A00(str);
        if (iA00 >= 0) {
            C02C c02c = this.A01;
            synchronized (c02c) {
                z = c02c.A02.get(iA00);
            }
        }
        return z;
    }

    @Deprecated(message = "")
    public final boolean A08(String str) {
        Integer num;
        C24750yX.A0G(str, 0);
        int iA00 = AbstractC066707j.A00(str);
        if (iA00 < 0) {
            return false;
        }
        C02C c02c = this.A01;
        synchronized (c02c) {
            num = c02c.A04[iA00];
        }
        return new Integer[]{num}[0] == C0RG.A0C;
    }

    public C02A() {
        C02G c02g;
        synchronized (C02G.A07) {
            c02g = C02G.A06;
            if (c02g == null) {
                c02g = new C02G();
                C02G.A06 = c02g;
            }
        }
        this.A00 = c02g;
    }
}
