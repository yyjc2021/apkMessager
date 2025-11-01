package p000X;

import java.util.HashMap;
import java.util.Stack;

/* renamed from: X.Ohi */
/* loaded from: classes10.dex */
public final class C50962Ohi {
    public final C273418w A00 = C273518x.A00(114767);
    public final Stack A01;

    public C50962Ohi() {
        Stack stack = new Stack();
        this.A01 = stack;
        stack.push(new C50976Ohw(C51009OiT.A00));
    }

    public static final C50976Ohw A00(C50962Ohi c50962Ohi) {
        Object objPeek = c50962Ohi.A01.peek();
        if (objPeek != null) {
            return (C50976Ohw) objPeek;
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.Ohi) */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized boolean A01(C50962Ohi c50962Ohi, String str) {
        boolean z;
        synchronized (c50962Ohi) {
            C50976Ohw c50976OhwA00 = A00(c50962Ohi);
            z = true;
            if (c50976OhwA00.A01 == null || !c50976OhwA00.A04.contains(str)) {
                z = false;
            } else {
                HashMap map = c50976OhwA00.A03;
                if (!map.containsKey(str)) {
                    c50976OhwA00.A01(str);
                }
                if (map.containsKey(str)) {
                }
            }
        }
        return z;
    }

    public final synchronized int A02(String str) {
        C50976Ohw c50976OhwA00;
        c50976OhwA00 = A00(this);
        return c50976OhwA00.A01 != null ? c50976OhwA00.A00(str) : -1;
    }
}
