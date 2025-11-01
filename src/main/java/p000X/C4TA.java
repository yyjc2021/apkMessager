package p000X;

import java.util.ArrayList;

/* renamed from: X.4TA, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4TA {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4T7 A00(C91044Mv c91044Mv, C4T7 c4t7, ArrayList arrayList, int i) {
        ArrayList arrayList2;
        C84293vw c84293vw;
        int i2 = i == 0 ? c91044Mv.A07 : c91044Mv.A0X;
        if (i2 == -1) {
            if (c4t7 == null) {
                if (c91044Mv instanceof C4OE) {
                    C4OE c4oe = (C4OE) c91044Mv;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= c4oe.A00) {
                            break;
                        }
                        C91044Mv c91044Mv2 = c4oe.A01[i3];
                        int i4 = i == 0 ? c91044Mv2.A07 : c91044Mv2.A0X;
                        i3++;
                        if (i4 != -1) {
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                c4t7 = (C4T7) arrayList.get(i5);
                                if (c4t7.A00 == i4) {
                                    break;
                                }
                            }
                        }
                    }
                    c4t7 = new C4T7();
                    c4t7.A04 = AnonymousClass001.A0t();
                    c4t7.A03 = null;
                    c4t7.A01 = -1;
                    int i6 = C4T7.A05;
                    C4T7.A05 = i6 + 1;
                    c4t7.A00 = i6;
                    c4t7.A02 = i;
                    arrayList.add(c4t7);
                } else {
                    c4t7 = new C4T7();
                    c4t7.A04 = AnonymousClass001.A0t();
                    c4t7.A03 = null;
                    c4t7.A01 = -1;
                    int i62 = C4T7.A05;
                    C4T7.A05 = i62 + 1;
                    c4t7.A00 = i62;
                    c4t7.A02 = i;
                    arrayList.add(c4t7);
                }
            }
            arrayList2 = c4t7.A04;
            if (!arrayList2.contains(c91044Mv)) {
                arrayList2.add(c91044Mv);
                if (c91044Mv instanceof C125625vi) {
                    C125625vi c125625vi = (C125625vi) c91044Mv;
                    c125625vi.A04.A05(c4t7, arrayList, c125625vi.A01 == 0 ? 1 : 0);
                }
                int i7 = c4t7.A00;
                if (i == 0) {
                    c91044Mv.A07 = i7;
                    c91044Mv.A0e.A05(c4t7, arrayList, i);
                    c84293vw = c91044Mv.A0f;
                } else {
                    c91044Mv.A0X = i7;
                    c91044Mv.A0g.A05(c4t7, arrayList, i);
                    c91044Mv.A0Z.A05(c4t7, arrayList, i);
                    c84293vw = c91044Mv.A0a;
                }
                c84293vw.A05(c4t7, arrayList, i);
                c91044Mv.A0b.A05(c4t7, arrayList, i);
            }
        } else if (c4t7 == null || i2 != c4t7.A00) {
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                C4T7 c4t72 = (C4T7) arrayList.get(i8);
                if (c4t72.A00 == i2) {
                    if (c4t7 != null) {
                        c4t7.A01(c4t72, i);
                        arrayList.remove(c4t7);
                    }
                    c4t7 = c4t72;
                    arrayList2 = c4t7.A04;
                    if (!arrayList2.contains(c91044Mv)) {
                    }
                }
            }
            if (c4t7 == null) {
            }
            arrayList2 = c4t7.A04;
            if (!arrayList2.contains(c91044Mv)) {
            }
        }
        return c4t7;
    }
}
