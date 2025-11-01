package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48992Ea {
    public final C0Js A00;
    public final C0M4 A01;
    public final String A02;
    public final C28441Es A04;
    public final Map A05 = new HashMap();
    public final ThreadLocal A03 = new ThreadLocal();

    public C48992Ea(C0Js c0Js, C0M4 c0m4, C28441Es c28441Es, String str) {
        this.A01 = c0m4;
        this.A02 = str;
        this.A04 = c28441Es;
        this.A00 = c0Js;
    }

    public static void A00(C48992Ea c48992Ea, Integer num, long j) {
        if (A01(c48992Ea)) {
            ((AbstractC63452u2) c48992Ea.A01.get()).A06(c48992Ea.A02(num), j);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.2Ea) */
    public static synchronized boolean A01(C48992Ea c48992Ea) {
        boolean z;
        synchronized (c48992Ea) {
            C28441Es c28441Es = c48992Ea.A04;
            if (c28441Es.A00 == null) {
                C28441Es.A00(c28441Es);
            }
            z = c28441Es.A00 == C0RG.A0C;
        }
        return z;
    }

    @NeverInline
    public synchronized String A02(Integer num) {
        String strA0c;
        String strA00 = C3D1.A00(num);
        Map map = this.A05;
        if (!map.containsKey(strA00)) {
            map.put(strA00, AbstractC10760Rg.A0k(this.A02, "_", strA00));
        }
        strA0c = AnonymousClass001.A0c(strA00, map);
        Preconditions.checkNotNull(strA0c);
        return strA0c;
    }

    public void A03(Integer num, int i, long j) {
        Integer num2;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                A00(this, C0RG.A0Y, 1L);
                A00(this, C0RG.A0j, i);
                num2 = C0RG.A0u;
            } else if (iIntValue == 1) {
                A00(this, C0RG.A15, 1L);
                A00(this, C0RG.A1G, i);
                num2 = C0RG.A1O;
            } else if (iIntValue == 2) {
                A00(this, C0RG.A02, 1L);
                A00(this, C0RG.A03, i);
                num2 = C0RG.A04;
            } else {
                if (iIntValue != 3) {
                    return;
                }
                A00(this, C0RG.A05, 1L);
                A00(this, C0RG.A06, i);
                num2 = C0RG.A07;
            }
            A00(this, num2, j);
        }
    }
}
