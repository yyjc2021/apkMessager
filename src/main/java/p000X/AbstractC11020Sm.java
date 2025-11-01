package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Sm */
/* loaded from: classes.dex */
public abstract class AbstractC11020Sm {
    public static final Object A00;
    public static final Object A01;
    public static final Object A02;
    public static final Object A03;
    public static final Object A04;
    public static final Comparator A05;

    public static final int A02(THU thu, int i, int i2) {
        int i3 = 0;
        while (i > 0 && i != i2) {
            i = thu.A0E(i);
            i3++;
        }
        return i3;
    }

    static {
        C11030Sn c11030Sn = new C11030Sn();
        c11030Sn.A00 = "provider";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c11030Sn;
        C11030Sn c11030Sn2 = new C11030Sn();
        c11030Sn2.A00 = "provider";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c11030Sn2;
        C11030Sn c11030Sn3 = new C11030Sn();
        c11030Sn3.A00 = "compositionLocalMap";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c11030Sn3;
        C11030Sn c11030Sn4 = new C11030Sn();
        c11030Sn4.A00 = "providers";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = c11030Sn4;
        C11030Sn c11030Sn5 = new C11030Sn();
        c11030Sn5.A00 = "reference";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c11030Sn5;
        A05 = new C270617p(0);
    }

    public static final int A03(THU thu, int i, int i2, int i3) {
        if (i != i2) {
            if (i == i3 || i2 == i3) {
                return i3;
            }
            int iA0E = thu.A0E(i);
            if (iA0E == i2) {
                return i2;
            }
            int iA0E2 = thu.A0E(i2);
            if (iA0E2 != i) {
                if (iA0E == iA0E2) {
                    return iA0E;
                }
                int iA02 = A02(thu, i, i3);
                int iA022 = A02(thu, i2, i3);
                int i4 = iA02 - iA022;
                for (int i5 = 0; i5 < i4; i5++) {
                    i = thu.A0E(i);
                }
                int i6 = iA022 - iA02;
                for (int i7 = 0; i7 < i6; i7++) {
                    i2 = thu.A0E(i2);
                }
                while (i != i2) {
                    i = thu.A0E(i);
                    i2 = thu.A0E(i2);
                }
            }
        }
        return i;
    }

    public static final C0Es A0A(UA6 ua6, TWI twi, Object obj, int i) {
        if (obj instanceof U95) {
            ua6.AMY((U95) obj);
        } else if (obj instanceof TEg) {
            TEg tEg = (TEg) obj;
            if (!(tEg.A00() instanceof InterfaceC60168UBy)) {
                A0G(twi, obj, i);
                ua6.AVR(tEg);
            }
        } else if (obj instanceof C58610TZj) {
            A0G(twi, obj, i);
            ((C58610TZj) obj).A03();
        }
        return C0Es.A00;
    }

    public static final C0Es A0C(UA6 ua6, Object obj) {
        if (obj instanceof U95) {
            ua6.Cn6((U95) obj);
        }
        if (obj instanceof TEg) {
            ua6.AVR((TEg) obj);
        }
        if (obj instanceof C58610TZj) {
            ((C58610TZj) obj).A03();
        }
        return C0Es.A00;
    }

    public static final void A0H(String str) {
        throw new C56856SYy(AbstractC10760Rg.A0k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void A0I(String str) {
        throw new C56856SYy(AbstractC10760Rg.A0k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    @NeverInline
    public static final int A00(THK thk, THK thk2) {
        return C24750yX.A00(thk.A00(), thk2.A00());
    }

    public static final int A05(List list, int i) {
        int iA05 = AnonymousClass001.A05(list);
        int i2 = 0;
        while (i2 <= iA05) {
            int i3 = (i2 + iA05) >>> 1;
            int iA00 = C24750yX.A00(((THK) list.get(i3)).A00(), i);
            if (iA00 < 0) {
                i2 = i3 + 1;
            } else {
                if (iA00 <= 0) {
                    return i3;
                }
                iA05 = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final THK A06(List list, int i) {
        int iA05 = A05(list, i);
        if (iA05 >= 0) {
            return (THK) list.remove(iA05);
        }
        return null;
    }

    public static final THK A08(List list, int i, int i2) {
        int iA05 = A05(list, i);
        if (iA05 < 0) {
            iA05 = -(iA05 + 1);
        }
        if (iA05 >= list.size()) {
            return null;
        }
        THK thk = (THK) list.get(iA05);
        if (thk.A00() < i2) {
            return thk;
        }
        return null;
    }

    public static final void A0E(C58610TZj c58610TZj, Object obj, List list, int i) {
        int iA05 = A05(list, i);
        if (iA05 < 0) {
            int i2 = -(iA05 + 1);
            if (!(obj instanceof UC0)) {
                obj = null;
            }
            list.add(i2, new THK(c58610TZj, obj, i));
            return;
        }
        THK thk = (THK) list.get(iA05);
        if (!(obj instanceof UC0)) {
            thk.A04(null);
            return;
        }
        Object objA02 = thk.A02();
        if (objA02 == null) {
            thk.A04(obj);
        } else if (objA02 instanceof C2JQ) {
            ((C2JQ) objA02).A0C(obj);
        } else {
            thk.A04(C2JP.A01(objA02, obj));
        }
    }

    public static final void A0G(TWI twi, Object obj, int i) {
        Object objA0Q = twi.A0Q(i);
        if (obj == objA0Q) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Slot table is out of sync (expected ");
        sbA0k.append(obj);
        sbA0k.append(", got ");
        A0H(AnonymousClass001.A0a(objA0Q, sbA0k));
        throw C0RU.createAndThrow();
    }

    public static final void A0J(List list, int i, int i2) {
        int iA05 = A05(list, i);
        if (iA05 < 0) {
            iA05 = -(iA05 + 1);
        }
        while (iA05 < list.size() && ((THK) list.get(iA05)).A00() < i2) {
            list.remove(iA05);
        }
    }

    public static final boolean A0K(THU thu) {
        return thu.A02() > thu.A06() + 1;
    }

    public static final boolean A0L(TWI twi) {
        return twi.A0L() > twi.A0M() + 1;
    }
}
