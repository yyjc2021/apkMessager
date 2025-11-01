package p000X;

import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.6JB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6JB {
    public final C17340kF A00;
    public final long A01;
    public final C0Js A02;

    public C6JB(C0Js c0Js, int i, long j) {
        C24750yX.A0G(c0Js, 1);
        this.A02 = c0Js;
        this.A01 = j;
        this.A00 = new C17340kF(i);
    }

    public final long A00(String str) {
        long j = 0;
        C17340kF c17340kF = this.A00;
        synchronized (c17340kF) {
            C7T5 c7t5 = (C7T5) c17340kF.A03(str);
            if (c7t5 != null) {
                long j2 = c7t5.A00;
                long jNow = c7t5.A03.now();
                long j3 = c7t5.A01;
                j = j2 + (j3 >= 0 ? jNow - j3 : 0L);
            }
        }
        return j;
    }

    public final void A01(String str) {
        if (str != null) {
            C17340kF c17340kF = this.A00;
            synchronized (c17340kF) {
                C7T5 c7t5 = (C7T5) c17340kF.A03(str);
                if (c7t5 != null) {
                    c7t5.A00 = 0L;
                    c7t5.A01 = -1L;
                    c17340kF.A04(str);
                }
            }
        }
    }

    public final void A02(String str) {
        if (str != null) {
            C17340kF c17340kF = this.A00;
            synchronized (c17340kF) {
                Iterator itA10 = AnonymousClass001.A10(c17340kF.A06());
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    C7T5 c7t5 = (C7T5) entryA13.getValue();
                    if (!str.equals(strA0j)) {
                        c7t5.A00();
                    }
                }
                C7T5 c7t52 = (C7T5) c17340kF.A03(str);
                if (c7t52 == null) {
                    C0Js c0Js = this.A02;
                    long j = this.A01;
                    c7t52 = new C7T5();
                    c7t52.A03 = c0Js;
                    c7t52.A02 = j;
                    c7t52.A00 = 0L;
                    c7t52.A01 = -1L;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c17340kF.A05(str, c7t52);
                }
                if (c7t52.A01 < 0) {
                    c7t52.A01 = c7t52.A03.now();
                }
            }
        }
    }

    public final void A03(String str) {
        if (str != null) {
            C17340kF c17340kF = this.A00;
            synchronized (c17340kF) {
                C7T5 c7t5 = (C7T5) c17340kF.A03(str);
                if (c7t5 != null) {
                    c7t5.A00();
                }
            }
        }
    }

    public C6JB() {
        this((C0Js) C272118f.A01(65750), 20, 0L);
    }
}
