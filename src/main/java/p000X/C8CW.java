package p000X;

import java.util.List;

/* renamed from: X.8CW */
/* loaded from: classes5.dex */
public final class C8CW {
    public final C177158Rg A00;

    public C8CW(C177158Rg c177158Rg) {
        C24750yX.A0G(c177158Rg, 1);
        this.A00 = c177158Rg;
    }

    public static final int A00(C8CW c8cw, int i) {
        boolean z = true;
        if (i != 1 && i != 3) {
            z = false;
        }
        C177158Rg c177158Rg = c8cw.A00;
        if (z) {
            return c177158Rg.A01();
        }
        C174358Cc c174358Cc = c177158Rg.A00;
        return c174358Cc == null ? c177158Rg.A02() : c174358Cc.A02;
    }

    public static final int A01(C8CW c8cw, int i) {
        boolean z = true;
        if (i != 1 && i != 3) {
            z = false;
        }
        C177158Rg c177158Rg = c8cw.A00;
        if (!z) {
            return c177158Rg.A01();
        }
        C174358Cc c174358Cc = c177158Rg.A00;
        return c174358Cc == null ? c177158Rg.A02() : c174358Cc.A02;
    }

    public static C174378Ce A02(C8CW c8cw, List list, int i) {
        return AbstractC52986Pwo.A00(list, A01(c8cw, i), A00(c8cw, i));
    }
}
