package p000X;

import android.util.Pair;
import android.view.ViewStructure;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NP7 {
    public static final NP7 A00 = new NP7();
    public static final C0K4 A01;
    public static final C0K4 A02;
    public static final C0K4 A03;
    public static final C0K4 A04;
    public static final C0K4 A05;
    public static final C0K4 A06;
    public static final C0K4 A07;
    public static final C0K4 A08;
    public static final C0K4 A09;
    public static final C0K4 A0A;
    public static final C0K4 A0B;
    public static final C0K4 A0C;

    static {
        Integer num = C0RG.A0C;
        A05 = AnonymousClass016.A00(num, ON4.A00);
        A0B = AnonymousClass016.A00(num, ONA.A00);
        A0A = AnonymousClass016.A00(num, ON9.A00);
        A0C = AnonymousClass016.A00(num, C43412Kf3.A00);
        A01 = AnonymousClass016.A00(num, ON0.A00);
        A04 = AnonymousClass016.A00(num, ON3.A00);
        A06 = AnonymousClass016.A00(num, ON5.A00);
        A08 = AnonymousClass016.A00(num, ON7.A00);
        A07 = AnonymousClass016.A00(num, ON6.A00);
        A09 = AnonymousClass016.A00(num, ON8.A00);
        A02 = AnonymousClass016.A00(num, ON1.A00);
        A03 = AnonymousClass016.A00(num, ON2.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01be A[PHI: r3
      0x01be: PHI (r3v8 java.lang.String) = (r3v3 java.lang.String), (r3v14 java.lang.String) binds: [B:97:0x01b6, B:99:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0247 A[EDGE_INSN: B:189:0x0247->B:139:0x0247 BREAK  A[LOOP:2: B:101:0x01cd->B:190:0x01cd], PHI: r3
      0x0247: PHI (r3v5 java.lang.String) = (r3v10 java.lang.String), (r3v12 java.lang.String), (r3v14 java.lang.String) binds: [B:138:0x0245, B:189:0x0247, B:99:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x024d A[PHI: r3
      0x024d: PHI (r3v7 java.lang.String) = (r3v5 java.lang.String), (r3v10 java.lang.String) binds: [B:140:0x024b, B:138:0x0245] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b8 A[PHI: r3
      0x01b8: PHI (r3v14 java.lang.String) = (r3v3 java.lang.String), (r3v15 java.lang.String) binds: [B:97:0x01b6, B:66:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(LJ5 lj5) {
        String strA0h;
        Iterator itA0v;
        String strA0t;
        List<Pair<String, String>> attributes;
        ViewStructure.HtmlInfo htmlInfo = lj5.A03;
        if ((htmlInfo == null || htmlInfo.getAttributes() == null) && lj5.A05 == null) {
            return null;
        }
        ArrayList arrayListA1E = AbstractC16250gj.A1E("", "", AbstractC93744aC.A0r(String.valueOf(lj5.A05)), "", "", "", "");
        NP7 np7 = A00;
        ArrayList arrayListA1E2 = AbstractC16250gj.A1E("", "", A02(C24750yX.A04(AbstractC93744aC.A0r(String.valueOf(lj5.A05)))), "", "", "", "");
        ViewStructure.HtmlInfo htmlInfo2 = lj5.A03;
        if (htmlInfo2 != null && (attributes = htmlInfo2.getAttributes()) != null && (r14 = attributes.iterator()) != null) {
            for (Pair<String, String> pair : attributes) {
                String str = (String) pair.first;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != 3355) {
                        if (iHashCode != 3373707) {
                            if (iHashCode != 3575610) {
                                if (iHashCode == 102727412 && str.equals("label")) {
                                    Object obj = pair.second;
                                    C24750yX.A0B(obj);
                                    arrayListA1E.set(5, obj);
                                    Object obj2 = pair.second;
                                    C24750yX.A0B(obj2);
                                    arrayListA1E2.set(5, A02((String) obj2));
                                }
                            } else if (str.equals("type")) {
                                A03(pair, np7, arrayListA1E, arrayListA1E2, 3);
                            }
                        } else if (str.equals("name")) {
                            A03(pair, np7, arrayListA1E, arrayListA1E2, 0);
                        }
                    } else if (AbstractC44810L6p.A1V(str)) {
                        A03(pair, np7, arrayListA1E, arrayListA1E2, 1);
                    }
                }
                Object obj3 = pair.first;
                C24750yX.A0B(obj3);
                if (AbstractC18130li.A0V((CharSequence) obj3, "autofill-hints", true)) {
                    Object obj4 = pair.second;
                    C24750yX.A0B(obj4);
                    arrayListA1E.set(4, obj4);
                }
            }
        }
        C0K4 c0k4 = A04;
        Object value = c0k4.getValue();
        C24750yX.A0C(value);
        Iterator itA0v2 = C18O.A0v((Map) value);
        while (itA0v2.hasNext()) {
            strA0h = AnonymousClass001.A0h(itA0v2);
            Object objA0f = AbstractC44815L6u.A0f(strA0h, c0k4);
            if (objA0f == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C03L c03l = (C03L) objA0f;
            C03L c03l2 = (C03L) AbstractC44815L6u.A0f(strA0h, A02);
            if (A04(arrayListA1E, c03l, 0) || A04(arrayListA1E, c03l, 1) || A04(arrayListA1E, c03l, 2)) {
                if (c03l2 == null || (!A04(arrayListA1E, c03l2, 0) && !A04(arrayListA1E, c03l2, 1) && !A04(arrayListA1E, c03l2, 2))) {
                    if (strA0h == null || strA0h.length() == 0) {
                        C0K4 c0k42 = A06;
                        itA0v = C18O.A0v((Map) c0k42.getValue());
                        while (itA0v.hasNext()) {
                            String strA0h2 = AnonymousClass001.A0h(itA0v);
                            Object obj5 = ((Map) c0k42.getValue()).get(strA0h2);
                            if (obj5 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C03L c03l3 = (C03L) obj5;
                            C03L c03l4 = (C03L) AbstractC44815L6u.A0f(strA0h2, A09);
                            if (!AbstractC44813L6s.A1Q(arrayListA1E2.get(0), c03l3) && !A04(arrayListA1E2, c03l3, 1) && !A04(arrayListA1E2, c03l3, 2)) {
                                int i = lj5.A00;
                                if (i == 1 || i == 3 || i == 4) {
                                    if (!A04(arrayListA1E2, c03l3, 5)) {
                                        continue;
                                    }
                                }
                            }
                            if (c03l4 == null || (!A04(arrayListA1E2, c03l4, 0) && !A04(arrayListA1E2, c03l4, 1) && !A04(arrayListA1E2, c03l4, 2) && !A04(arrayListA1E2, c03l4, 5))) {
                                strA0h = strA0h2;
                                break;
                            }
                        }
                        if (strA0h == null) {
                            if (strA0h.length() == 0) {
                                C0K4 c0k43 = A01;
                                Object value2 = c0k43.getValue();
                                C24750yX.A0C(value2);
                                Iterator itA0v3 = C18O.A0v((Map) value2);
                                while (itA0v3.hasNext()) {
                                    String strA0h3 = AnonymousClass001.A0h(itA0v3);
                                    Object objA0f2 = AbstractC44815L6u.A0f(strA0h3, c0k43);
                                    if (objA0f2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    C03L c03l5 = (C03L) objA0f2;
                                    C03L c03l6 = (C03L) AbstractC44815L6u.A0f(strA0h3, A03);
                                    if (!A04(arrayListA1E, c03l5, 0) && !A04(arrayListA1E, c03l5, 1) && !A04(arrayListA1E, c03l5, 2)) {
                                        Iterator it = arrayListA1E.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            String strA0h4 = AnonymousClass001.A0h(it);
                                            if (strA0h4.length() > 0) {
                                                Object objA0f3 = AbstractC44815L6u.A0f(strA0h3, c0k43);
                                                if (objA0f3 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                if (((C03L) objA0f3).A07(strA0h4)) {
                                                    strA0h = strA0h3;
                                                    break;
                                                }
                                            }
                                        }
                                    } else if (c03l6 == null || (!A04(arrayListA1E, c03l6, 0) && !A04(arrayListA1E, c03l6, 1) && !A04(arrayListA1E, c03l6, 2))) {
                                        strA0h = strA0h3;
                                        break;
                                    }
                                    if (strA0h != null && strA0h.length() != 0) {
                                        break;
                                    }
                                }
                                if (strA0h != null) {
                                    if (strA0h.length() == 0) {
                                        String str2 = lj5.A06;
                                        if (str2 != null && AbstractC18130li.A0V(str2, "alibaba.com", false)) {
                                            String strA0t2 = AbstractC44810L6p.A0t(arrayListA1E, 2);
                                            if (strA0t2 != null && strA0t2.equalsIgnoreCase("Please enter") && (strA0t = AbstractC44810L6p.A0t(arrayListA1E, 3)) != null && strA0t.equalsIgnoreCase("tel")) {
                                                return "cc-number";
                                            }
                                            String strA0t3 = AbstractC44810L6p.A0t(arrayListA1E, 3);
                                            if (strA0t3 != null && strA0t3.equalsIgnoreCase("number") && AbstractC18130li.A0V((CharSequence) arrayListA1E.get(4), "PHONE_HOME_CITY_AND_NUMBER", true)) {
                                                return "cc-csc";
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return strA0h;
                }
            }
        }
        strA0h = null;
        C0K4 c0k422 = A06;
        itA0v = C18O.A0v((Map) c0k422.getValue());
        while (itA0v.hasNext()) {
        }
        if (strA0h == null) {
        }
        return strA0h;
    }

    private final String A01(String str) {
        return ((C03L) A0B.getValue()).A01(((C03L) A05.getValue()).A01(AbstractC93744aC.A0r(str), ""), "");
    }

    public static final String A02(String str) {
        return ((C03L) A0A.getValue()).A01(C24750yX.A04(AbstractC93744aC.A0r(str)), "");
    }

    public static void A03(Pair pair, NP7 np7, AbstractList abstractList, AbstractList abstractList2, int i) {
        Object obj = pair.second;
        C24750yX.A0B(obj);
        abstractList.set(i, np7.A01((String) obj));
        Object obj2 = pair.second;
        C24750yX.A0B(obj2);
        abstractList2.set(i, A02((String) obj2));
    }

    public static boolean A04(AbstractList abstractList, C03L c03l, int i) {
        return c03l.A07((CharSequence) abstractList.get(i));
    }
}
