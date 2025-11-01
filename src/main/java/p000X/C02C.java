package p000X;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;

/* renamed from: X.02C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02C {
    public static C02C A05;
    public static final C02D A06 = new C02D();
    public final int A00;
    public final ArrayList A01;
    public final BitSet A02;
    public final C02F[] A03;
    public final Integer[] A04;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.02C) */
    public static final synchronized void A00(C02C c02c, Integer num, int i) {
        synchronized (c02c) {
            Integer[] numArr = c02c.A04;
            if (numArr[i] != num) {
                String strA01 = C0OB.A01(i);
                numArr[i] = num;
                Iterator it = c02c.A01.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    Object next = it.next();
                    C24750yX.A0C(next);
                    C08250Eh c08250Eh = (C08250Eh) next;
                    C24750yX.A0G(strA01, 0);
                    c08250Eh.A01.execute(new C0OY(c08250Eh, num, strA01));
                }
            }
        }
    }

    public final void A01(String str, Integer num) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(num, 1);
        int iA00 = C0OB.A00(str);
        if (C0OB.A02(iA00)) {
            A00(this, num, iA00);
        }
    }

    public C02C() {
        int size = C02E.A00.size() * 93;
        this.A00 = size;
        Integer[] numArr = new Integer[size];
        for (int i = 0; i < size; i++) {
            numArr[i] = C0RG.A00;
        }
        this.A04 = numArr;
        this.A02 = new BitSet(size);
        this.A01 = new ArrayList();
        this.A03 = new C02F[size];
        for (int i2 = 0; i2 < size; i2++) {
            numArr[i2] = C0RG.A00;
        }
    }
}
