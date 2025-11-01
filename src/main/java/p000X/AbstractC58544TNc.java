package p000X;

/* renamed from: X.TNc */
/* loaded from: classes11.dex */
public abstract class AbstractC58544TNc {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C42121sv c42121sv, Object obj) {
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        int i3 = (i << 3) + i2;
                        Object obj2 = c42121sv.A04[i3];
                        if (obj2 instanceof C2JQ) {
                            C24750yX.A0K(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            C2JQ c2jq = (C2JQ) obj2;
                            c2jq.A0D(obj);
                            if (c2jq.A01 == 0) {
                                c42121sv.A09(i3);
                            }
                        } else if (obj2 == obj) {
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void A01(C42121sv c42121sv, Object obj, Object obj2) {
        int iA08 = c42121sv.A08(obj);
        if (iA08 < 0) {
            iA08 ^= -1;
            c42121sv.A03[iA08] = obj;
        } else {
            Object obj3 = c42121sv.A04[iA08];
            if (obj3 != null) {
                if (obj3 instanceof C2JQ) {
                    ((C2JQ) obj3).A0C(obj2);
                } else if (obj3 != obj2) {
                    C2JQ c2jqA04 = AbstractC56240Ryp.A04();
                    c2jqA04.A0C(obj3);
                    c2jqA04.A0C(obj2);
                    obj2 = c2jqA04;
                }
                obj2 = obj3;
            }
        }
        c42121sv.A04[iA08] = obj2;
    }

    public static final boolean A02(C42121sv c42121sv, Object obj, Object obj2) {
        Object objA04 = c42121sv.A04(obj);
        boolean zA0D = false;
        if (objA04 != null) {
            if (objA04 instanceof C2JQ) {
                C2JQ c2jq = (C2JQ) objA04;
                zA0D = c2jq.A0D(obj2);
                if (zA0D && c2jq.A01 == 0) {
                    c42121sv.A0A(obj);
                }
            } else if (objA04.equals(obj2)) {
                c42121sv.A0A(obj);
                return true;
            }
        }
        return zA0D;
    }
}
