package p000X;

import java.util.List;

/* renamed from: X.Qow */
/* loaded from: classes10.dex */
public abstract class AbstractC54097Qow {
    public static final C53784Qb8 A00;
    public static final C53784Qb8 A01;
    public static final Class A02;

    static {
        Class<?> cls;
        C53784Qb8 c53784Qb8 = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        A02 = cls;
        try {
            Class<?> cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
            if (cls2 != null) {
                c53784Qb8 = (C53784Qb8) AbstractC50864Ofz.A0u(cls2);
            }
        } catch (Throwable unused2) {
        }
        A00 = c53784Qb8;
        A01 = new C53784Qb8();
    }

    public static int A00(InterfaceC55988Rtp interfaceC55988Rtp, Object obj, int i) {
        return C51904PMl.A00(i << 3) + C51904PMl.A02((InterfaceC56188Rxm) obj, interfaceC55988Rtp);
    }

    public static int A01(List list) {
        int iA01;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C51901PMi) {
            C51901PMi c51901PMi = (C51901PMi) list;
            iA01 = 0;
            while (i < size) {
                iA01 += C51904PMl.A01(c51901PMi.A04(i));
                i++;
            }
        } else {
            iA01 = 0;
            while (i < size) {
                iA01 += C51904PMl.A01(AbstractC93754aD.A06(list, i));
                i++;
            }
        }
        return iA01;
    }

    public static int A02(List list) {
        return list.size() * 4;
    }

    public static int A03(List list) {
        return list.size() * 8;
    }

    public static int A04(List list) {
        int iA01;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C51901PMi) {
            C51901PMi c51901PMi = (C51901PMi) list;
            iA01 = 0;
            while (i < size) {
                iA01 += C51904PMl.A01(c51901PMi.A04(i));
                i++;
            }
        } else {
            iA01 = 0;
            while (i < size) {
                iA01 += C51904PMl.A01(AbstractC93754aD.A06(list, i));
                i++;
            }
        }
        return iA01;
    }

    public static int A05(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA01 = 0;
        for (int i = 0; i < size; i++) {
            iA01 += C51904PMl.A01(ECI.A08(list, i));
        }
        return iA01;
    }

    public static int A06(List list) {
        int iA00;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C51901PMi) {
            C51901PMi c51901PMi = (C51901PMi) list;
            iA00 = 0;
            while (i < size) {
                int iA04 = c51901PMi.A04(i);
                iA00 += C51904PMl.A00((iA04 >> 31) ^ (iA04 + iA04));
                i++;
            }
        } else {
            iA00 = 0;
            while (i < size) {
                int iA06 = AbstractC93754aD.A06(list, i);
                iA00 += C51904PMl.A00((iA06 >> 31) ^ (iA06 + iA06));
                i++;
            }
        }
        return iA00;
    }

    public static int A07(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA01 = 0;
        for (int i = 0; i < size; i++) {
            long jA08 = ECI.A08(list, i);
            iA01 += C51904PMl.A01((jA08 >> 63) ^ (jA08 + jA08));
        }
        return iA01;
    }

    public static int A08(List list) {
        int iA00;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof C51901PMi) {
            C51901PMi c51901PMi = (C51901PMi) list;
            iA00 = 0;
            while (i < size) {
                iA00 += C51904PMl.A00(c51901PMi.A04(i));
                i++;
            }
        } else {
            iA00 = 0;
            while (i < size) {
                iA00 += C51904PMl.A00(AbstractC93754aD.A06(list, i));
                i++;
            }
        }
        return iA00;
    }

    public static int A09(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA01 = 0;
        for (int i = 0; i < size; i++) {
            iA01 += C51904PMl.A01(ECI.A08(list, i));
        }
        return iA01;
    }

    public static int A0A(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (QTW.A09(i) + 4);
    }

    public static int A0B(List list, int i) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (QTW.A09(i) + 8);
    }

    public static C53784Qb8 A0C() {
        return A00;
    }

    public static C53784Qb8 A0D() {
        return A01;
    }

    public static Object A0E(C53784Qb8 c53784Qb8, Object obj, Object obj2, int i, int i2) {
        if (obj2 == null) {
            obj2 = c53784Qb8.A03(obj);
        }
        c53784Qb8.A07(obj2, i2, i);
        return obj2;
    }

    public static void A0F(C53784Qb8 c53784Qb8, Object obj, Object obj2) {
        c53784Qb8.A08(obj, c53784Qb8.A04(c53784Qb8.A02(obj), c53784Qb8.A02(obj2)));
    }

    public static void A0G(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DOw(list, i, z);
    }

    public static void A0H(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DND(list, i, z);
    }

    public static void A0I(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DNF(list, i, z);
    }

    public static void A0J(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DNJ(list, i, z);
    }

    public static void A0K(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DNO(list, i, z);
    }

    public static void A0L(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DNQ(list, i, z);
    }

    public static void A0M(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DNy(list, i, z);
    }

    public static void A0N(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DON(list, i, z);
    }

    public static void A0O(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DOb(list, i, z);
    }

    public static void A0P(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DOh(list, i, z);
    }

    public static void A0Q(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DOk(list, i, z);
    }

    public static void A0R(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DOm(list, i, z);
    }

    public static void A0S(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DOq(list, i, z);
    }

    public static void A0T(InterfaceC56031Rud interfaceC56031Rud, List list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC56031Rud.DOs(list, i, z);
    }

    public static void A0U(Class cls) {
        Class cls2;
        if (!PNC.class.isAssignableFrom(cls) && (cls2 = A02) != null && !cls2.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0L("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static boolean A0V(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
