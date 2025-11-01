package p000X;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D8T {
    public CZ7 A00;
    public C4D0 A01;
    public InterfaceC880948m A02;
    public C0WC A03;
    public C0WF A04;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(D8T d8t) {
        boolean z;
        String strA05;
        long j;
        Object value;
        String str;
        String str2;
        int i;
        CZ7 cz7 = d8t.A00;
        if (cz7 == null) {
            return 0L;
        }
        String str3 = cz7.A01;
        if (str3.length() <= 0 || (i = cz7.A00) < 0) {
            z = false;
            strA05 = null;
            j = 0;
        } else {
            List list = cz7.A03;
            if (i < AbstractC22353AkE.A05(list, 1)) {
                z = true;
                int i2 = i + 1;
                CYy cYy = (CYy) list.get(i2);
                int iMin = Math.min(cYy.A00, str3.length());
                String str4 = cz7.A02;
                String str5 = cz7.A01;
                List list2 = cz7.A03;
                AbstractC22360AkL.A0x(0, 1, str4, str5, list2);
                CZ7 cz72 = new CZ7();
                cz72.A02 = str4;
                cz72.A01 = str5;
                cz72.A00 = i2;
                cz72.A03 = list2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                d8t.A00 = cz72;
                strA05 = C24750yX.A05(str3, 0, iMin);
                j = cYy.A01;
            }
        }
        C0WC c0wc = d8t.A03;
        do {
            value = c0wc.getValue();
            str = cz7.A02;
            str2 = strA05;
            if (strA05 == null) {
                str2 = str3;
            }
        } while (!c0wc.AH4(value, new D5T(str, str2, z)));
        return j;
    }

    public static final void A01(D8T d8t, String str, List list) {
        int length;
        List list2;
        CZ7 cz7;
        Object value;
        String str2;
        String str3;
        int length2;
        int iA0A = AbstractC165627oS.A0A(str, list, 1);
        CZ7 cz72 = d8t.A00;
        if (!C24750yX.areEqual(cz72 != null ? cz72.A02 : null, "")) {
            d8t.A00 = null;
        }
        if (list.size() <= 1) {
            String strA0Y = AbstractC18140lj.A0Y(str, " <pause>", "");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int i = 0;
            while (true) {
                length = strA0Y.length();
                if (i >= length) {
                    break;
                }
                if (C05B.A00(strA0Y.charAt(i))) {
                    A02(arrayListA0t, i, 300L);
                }
                i++;
            }
            A02(arrayListA0t, length, 300L);
            list2 = arrayListA0t;
        } else if (list.isEmpty()) {
            list2 = C17700kr.A00;
        } else {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                it.next();
                AbstractC12100Xa.A0a(list, 1);
                E3I e3i = E3I.A00;
                C24750yX.A0G(e3i, 4);
                int length3 = "".length();
                int i2 = 0;
                ArrayList arrayListA0u = AnonymousClass001.A0u((length3 / 1) + (length3 % 1 == 0 ? 0 : 1));
                while (i2 < length3) {
                    int i3 = i2 + 7;
                    if (i3 >= 0 && i3 <= length3) {
                        arrayListA0u.add(e3i.invoke("".subSequence(i2, i3)));
                        i2++;
                        if (i2 < 0) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                AbstractC12100Xa.A0F(arrayListA0u);
                throw AnonymousClass001.A0R("getEndTimestamp");
            }
            CYy cYy = (CYy) AbstractC12100Xa.A0X(arrayListA0t2);
            int i4 = cYy != null ? cYy.A00 : 0;
            int length4 = str.length();
            if (i4 < length4) {
                String strA18 = AbstractC93734aB.A18(str, i4);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                int i5 = 0;
                while (true) {
                    length2 = strA18.length();
                    if (i5 >= length2) {
                        break;
                    }
                    if (C05B.A00(strA18.charAt(i5))) {
                        A02(arrayListA0t3, i5, 300L);
                    }
                    i5++;
                }
                A02(arrayListA0t3, length2, 300L);
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t3);
                Iterator it2 = arrayListA0t3.iterator();
                while (it2.hasNext()) {
                    CYy cYy2 = (CYy) it2.next();
                    A02(arrayListA1R, cYy2.A00 + i4, cYy2.A01);
                }
                arrayListA0t2.addAll(arrayListA1R);
                list2 = arrayListA0t2;
            } else {
                A02(arrayListA0t2, length4, 300L);
                list2 = arrayListA0t2;
            }
        }
        CZ7 cz73 = d8t.A00;
        if (cz73 != null) {
            String str4 = cz73.A02;
            int i6 = cz73.A00;
            C24750yX.A0G(str4, 0);
            cz7 = new CZ7();
            cz7.A02 = str4;
            cz7.A01 = str;
            cz7.A00 = i6;
            cz7.A03 = list2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            cz7 = new CZ7();
            cz7.A02 = "";
            cz7.A01 = str;
            cz7.A00 = 0;
            cz7.A03 = list2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        d8t.A00 = cz7;
        if (cz7.A00 >= 0) {
            InterfaceC880948m interfaceC880948m = d8t.A02;
            if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
                d8t.A02 = AbstractC42681u7.A02(null, null, new C22587Ao6(d8t, null), d8t.A01, iA0A);
                return;
            }
            return;
        }
        InterfaceC880948m interfaceC880948m2 = d8t.A02;
        if (interfaceC880948m2 != null) {
            interfaceC880948m2.ADv(null);
        }
        d8t.A02 = null;
        C0WC c0wc = d8t.A03;
        do {
            value = c0wc.getValue();
            CZ7 cz74 = d8t.A00;
            if (cz74 != null) {
                str2 = cz74.A02;
                str3 = cz74.A01;
            } else {
                str2 = null;
                str3 = null;
            }
        } while (!c0wc.AH4(value, new D5T(str2, str3, false)));
        d8t.A00 = null;
    }

    public static void A02(AbstractCollection abstractCollection, int i, long j) {
        CYy cYy = new CYy();
        cYy.A00 = i;
        cYy.A01 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(cYy);
    }
}
