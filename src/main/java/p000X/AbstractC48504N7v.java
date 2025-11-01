package p000X;

import android.util.Pair;
import android.view.ViewStructure;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: X.N7v */
/* loaded from: classes9.dex */
public abstract class AbstractC48504N7v {
    public static final Map A00 = C05A.A0D(C18N.A17("NAME_FULL", "name"), C18N.A17("NAME_FIRST", "given-name"), C18N.A17("NAME_LAST", "family-name"), C18N.A17("EMAIL_ADDRESS", "email"), C18N.A17("address1", "address-line1"), C18N.A17("ADDRESS_HOME_LINE1", "address-line1"), C18N.A17("ADDRESS_HOME_LINE2", "address-line2"), C18N.A17("ADDRESS_HOME_STATE", "address-level1"), C18N.A17("ADDRESS_HOME_CITY", "address-level2"), C18N.A17("ADDRESS_HOME_ZIP", "postal-code"), C18N.A17("PHONE_HOME_WHOLE_NUMBER", "tel"), C18N.A17("CREDIT_CARD_NAME_FULL", "cc-name"), C18N.A17("CREDIT_CARD_NUMBER", "cc-number"), C18N.A17("CREDIT_CARD_EXP_MONTH", "cc-exp-month"), C18N.A17("CREDIT_CARD_EXP_DATE_2_DIGIT_YEAR", "cc-exp-year"), C18N.A17("CREDIT_CARD_EXP_4_DIGIT_YEAR", "cc-exp-year"), C18N.A17("CREDIT_CARD_VERIFICATION_CODE", "cc-csc"));

    /* JADX WARN: Code restructure failed: missing block: B:465:0x01ba, code lost:
    
        if (p000X.NMz.A0D.contains(r1) == false) goto L415;
     */
    /* JADX WARN: Removed duplicated region for block: B:409:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0375 A[PHI: r2
      0x0375: PHI (r2v4 java.lang.String) = 
      (r2v1 java.lang.String)
      (r2v1 java.lang.String)
      (r2v1 java.lang.String)
      (r2v1 java.lang.String)
      (r2v3 java.lang.String)
      (r2v1 java.lang.String)
      (r2v1 java.lang.String)
     binds: [B:533:0x0348, B:537:0x0354, B:541:0x0360, B:545:0x036c, B:547:0x0373, B:529:0x033c, B:525:0x0330] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x016f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(LJ5 lj5, C99424kh c99424kh, Set set, Set set2) {
        CharSequence charSequence;
        ViewStructure.HtmlInfo htmlInfo;
        String strA0v;
        String str;
        ViewStructure.HtmlInfo htmlInfo2;
        String strA05;
        ViewStructure.HtmlInfo htmlInfo3;
        Object obj;
        Iterator itA0v;
        List<Pair<String, String>> attributes;
        String strA00;
        String strA0r;
        String str2;
        List<Pair<String, String>> attributes2;
        Iterator<Pair<String, String>> it;
        Pair<String, String> next;
        Pair<String, String> pair;
        CharSequence charSequence2;
        int length;
        List<Pair<String, String>> attributes3;
        Pair<String, String> next2;
        String str3;
        List listA0N;
        CharSequence charSequence3;
        C24750yX.A0G(lj5, 0);
        String[] strArr = lj5.A09;
        if (strArr == null || (length = strArr.length) == 0) {
            charSequence = lj5.A05;
            if (charSequence != null && "MM/YY".equals(AbstractC18140lj.A0Y(String.valueOf(charSequence), " ", ""))) {
                strA00 = "cc-exp";
                if (!set.contains("cc-exp")) {
                }
                return strA00;
            }
            htmlInfo = lj5.A03;
            if (htmlInfo != null && (attributes2 = htmlInfo.getAttributes()) != null) {
                for (Pair<String, String> pair2 : attributes2) {
                    if ("label".equals(pair2.first)) {
                        String str4 = (String) pair2.second;
                        C24750yX.A0F(str4);
                        if ("MM/YY".equals(AbstractC18140lj.A0Y(str4, " ", "")) && set.contains("cc-exp")) {
                            return "cc-exp";
                        }
                    }
                }
                it = attributes2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Pair<String, String> pair3 = next;
                    if (C24750yX.areEqual(pair3.first, "ua-autofill-hints") && (charSequence2 = (CharSequence) pair3.second) != null && charSequence2.length() != 0 && AbstractC12100Xa.A15(set, A00.get(pair3.second))) {
                        break;
                    }
                }
                pair = next;
                if (pair != null) {
                    String strA0t = AbstractC93744aC.A0t(pair.second, A00);
                    if (strA0t != null) {
                        return strA0t;
                    }
                }
            }
            strA0v = C18N.A0v(c99424kh.A00, 36874677949039000L);
            C24750yX.A0F(strA0v);
            str = "V1";
            if (strA0v != null && strA0v.length() != 0) {
                strA0r = AbstractC93744aC.A0r(strA0v);
                str2 = "ML";
                if (strA0r != null || !strA0r.equalsIgnoreCase("ML")) {
                    str2 = "V1_ML";
                    if (strA0r != null && strA0r.equalsIgnoreCase("V1_ML")) {
                    }
                }
                str = str2;
            }
            if (!str.equals("ML")) {
                if (!str.equals("V1_ML")) {
                    return NP7.A00(lj5);
                }
                strA00 = NP7.A00(lj5);
                if (strA00 != null) {
                    if (strA00.length() != 0) {
                    }
                }
            }
            C0K4 c0k4 = NP7.A0C;
            htmlInfo2 = lj5.A03;
            strA05 = null;
            if ((htmlInfo2 == null && htmlInfo2.getAttributes() != null) || lj5.A05 != null) {
                LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC44812L6r.A1a("html_label", "", C18N.A17("html_input_name", ""), C18N.A17("html_input_id", ""), C18N.A17("html_placeholder", "")));
                String strA0r2 = AbstractC93744aC.A0r(String.valueOf(lj5.A05));
                Locale locale = Locale.ROOT;
                linkedHashMapA07.put("html_placeholder", NP7.A02(AbstractC93734aB.A1B(locale, strA0r2)));
                LinkedHashMap linkedHashMapA072 = C05A.A07(AbstractC44812L6r.A1a("html_label", "", C18N.A17("html_input_name", ""), C18N.A17("html_input_id", ""), C18N.A17("html_placeholder", "")));
                linkedHashMapA072.put("html_placeholder", AbstractC93734aB.A1B(locale, AbstractC93744aC.A0r(String.valueOf(lj5.A05))));
                htmlInfo3 = lj5.A03;
                if (htmlInfo3 != null && (attributes = htmlInfo3.getAttributes()) != null && (r13 = attributes.iterator()) != null) {
                    for (Pair<String, String> pair4 : attributes) {
                        String str5 = (String) pair4.first;
                        if (str5 != null) {
                            int iHashCode = str5.hashCode();
                            if (iHashCode != 3355) {
                                if (iHashCode != 3373707) {
                                    if (iHashCode == 102727412 && str5.equals("label")) {
                                        Object obj2 = pair4.second;
                                        C24750yX.A0B(obj2);
                                        linkedHashMapA072.put("html_label", AbstractC93734aB.A1B(locale, AbstractC93744aC.A0r((String) obj2)));
                                        Object obj3 = pair4.second;
                                        C24750yX.A0B(obj3);
                                        linkedHashMapA07.put("html_label", NP7.A02((String) obj3));
                                    }
                                } else if (str5.equals("name")) {
                                    Object obj4 = pair4.second;
                                    C24750yX.A0B(obj4);
                                    linkedHashMapA072.put("html_input_name", AbstractC93734aB.A1B(locale, AbstractC93744aC.A0r((String) obj4)));
                                    Object obj5 = pair4.second;
                                    C24750yX.A0B(obj5);
                                    linkedHashMapA07.put("html_input_name", NP7.A02((String) obj5));
                                }
                            } else if (AbstractC44810L6p.A1V(str5)) {
                                Object obj6 = pair4.second;
                                C24750yX.A0B(obj6);
                                linkedHashMapA072.put("html_input_id", AbstractC93734aB.A1B(locale, AbstractC93744aC.A0r((String) obj6)));
                                Object obj7 = pair4.second;
                                C24750yX.A0B(obj7);
                                linkedHashMapA07.put("html_input_id", NP7.A02((String) obj7));
                            }
                        }
                    }
                }
                C0K4 c0k42 = NP7.A08;
                obj = ((Map) c0k42.getValue()).get("cc-number");
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C03L c03l = (C03L) obj;
                C0K4 c0k43 = NP7.A07;
                Object objA0f = AbstractC44815L6u.A0f("cc-number", c0k43);
                if (objA0f == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C03L c03l2 = (C03L) objA0f;
                Object obj8 = linkedHashMapA072.get("html_input_name");
                if (obj8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (AbstractC44813L6s.A1Q(obj8, c03l)) {
                    Object obj9 = linkedHashMapA072.get("html_input_name");
                    if (obj9 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (AbstractC44813L6s.A1Q(obj9, c03l2)) {
                        itA0v = C18O.A0v((Map) c0k42.getValue());
                        while (itA0v.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(itA0v);
                            if (!C24750yX.areEqual(strA0h, "cc-number")) {
                                Object obj10 = ((Map) c0k42.getValue()).get(strA0h);
                                if (obj10 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                C03L c03l3 = (C03L) obj10;
                                C03L c03l4 = (C03L) AbstractC44815L6u.A0f(strA0h, c0k43);
                                Object obj11 = linkedHashMapA07.get("html_input_name");
                                if (obj11 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (!AbstractC44813L6s.A1Q(obj11, c03l3)) {
                                    Object obj12 = linkedHashMapA07.get("html_input_id");
                                    if (obj12 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    if (!AbstractC44813L6s.A1Q(obj12, c03l3)) {
                                        Object obj13 = linkedHashMapA07.get("html_placeholder");
                                        if (obj13 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (!AbstractC44813L6s.A1Q(obj13, c03l3)) {
                                            int i = lj5.A00;
                                            if (i == 1 || i == 3 || i == 4) {
                                                Object obj14 = linkedHashMapA07.get("html_label");
                                                if (obj14 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                if (!AbstractC44813L6s.A1Q(obj14, c03l3)) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (c03l4 != null) {
                                    Object obj15 = linkedHashMapA07.get("html_input_name");
                                    if (obj15 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    if (AbstractC44813L6s.A1Q(obj15, c03l4)) {
                                        continue;
                                    } else {
                                        Object obj16 = linkedHashMapA07.get("html_input_id");
                                        if (obj16 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (AbstractC44813L6s.A1Q(obj16, c03l4)) {
                                            continue;
                                        } else {
                                            Object obj17 = linkedHashMapA07.get("html_placeholder");
                                            if (obj17 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            if (AbstractC44813L6s.A1Q(obj17, c03l4)) {
                                                continue;
                                            } else {
                                                Object obj18 = linkedHashMapA07.get("html_label");
                                                if (obj18 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                if (AbstractC44813L6s.A1Q(obj18, c03l4)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                strA05 = strA0h;
                                break;
                            }
                        }
                    } else {
                        Object obj19 = linkedHashMapA072.get("html_input_id");
                        if (obj19 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!AbstractC44813L6s.A1Q(obj19, c03l2)) {
                            Object obj20 = linkedHashMapA072.get("html_placeholder");
                            if (obj20 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (!AbstractC44813L6s.A1Q(obj20, c03l2)) {
                                Object obj21 = linkedHashMapA072.get("html_label");
                                if (obj21 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (!AbstractC44813L6s.A1Q(obj21, c03l2)) {
                                    strA05 = "cc-number";
                                    if ("cc-number".length() == 0) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Object obj22 = linkedHashMapA072.get("html_input_id");
                    if (obj22 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (!AbstractC44813L6s.A1Q(obj22, c03l)) {
                        Object obj23 = linkedHashMapA072.get("html_placeholder");
                        if (obj23 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!AbstractC44813L6s.A1Q(obj23, c03l)) {
                            int i2 = lj5.A00;
                            if (i2 == 1 || i2 == 3 || i2 == 4) {
                                Object obj24 = linkedHashMapA072.get("html_label");
                                if (obj24 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (AbstractC44813L6s.A1Q(obj24, c03l)) {
                                }
                            }
                            itA0v = C18O.A0v((Map) c0k42.getValue());
                            while (itA0v.hasNext()) {
                            }
                        }
                    }
                }
            }
            if (set2 != null && strA05 != null && strA05.length() != 0) {
                set2.add(strA05);
                return strA05;
            }
        } else {
            int i3 = 0;
            while (true) {
                strA05 = strArr[i3];
                if (set.contains(strA05)) {
                    break;
                }
                i3++;
                if (i3 >= length) {
                    strA05 = null;
                    break;
                }
            }
            if (AbstractC44811L6q.A1V(c99424kh)) {
                if (strA05 == null) {
                    ViewStructure.HtmlInfo htmlInfo4 = lj5.A03;
                    if (htmlInfo4 != null && (attributes3 = htmlInfo4.getAttributes()) != null) {
                        Iterator<Pair<String, String>> it2 = attributes3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                            Pair<String, String> pair5 = next2;
                            if (C24750yX.areEqual(pair5.first, "id") && (charSequence3 = (CharSequence) pair5.second) != null && charSequence3.length() != 0) {
                                Object obj25 = pair5.second;
                                C24750yX.A0B(obj25);
                                if (AbstractC18140lj.A0d((String) obj25, "shipping", false)) {
                                    break;
                                }
                                Object obj26 = pair5.second;
                                C24750yX.A0B(obj26);
                                if (AbstractC18140lj.A0d((String) obj26, "billing", false)) {
                                    break;
                                }
                            }
                        }
                        Pair<String, String> pair6 = next2;
                        if (pair6 != null && (str3 = (String) pair6.second) != null && (listA0N = AbstractC18130li.A0N(str3, new String[]{"-"}, 0)) != null) {
                            strA05 = C18O.A0j(" ", AbstractC16250gj.A1I((String) AbstractC12100Xa.A0V(listA0N), AnonymousClass001.A0c(AbstractC12100Xa.A0X(listA0N), A00)), null);
                        }
                    }
                    charSequence = lj5.A05;
                    if (charSequence != null) {
                        strA00 = "cc-exp";
                        if (!set.contains("cc-exp")) {
                        }
                        return strA00;
                    }
                    htmlInfo = lj5.A03;
                    if (htmlInfo != null) {
                        while (r3.hasNext()) {
                        }
                        it = attributes2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        pair = next;
                        if (pair != null) {
                        }
                    }
                    strA0v = C18N.A0v(c99424kh.A00, 36874677949039000L);
                    C24750yX.A0F(strA0v);
                    str = "V1";
                    if (strA0v != null) {
                        strA0r = AbstractC93744aC.A0r(strA0v);
                        str2 = "ML";
                        if (strA0r != null) {
                        }
                        str2 = "V1_ML";
                        if (strA0r != null) {
                            str = str2;
                        }
                    }
                    if (!str.equals("ML")) {
                    }
                    C0K4 c0k44 = NP7.A0C;
                    htmlInfo2 = lj5.A03;
                    strA05 = null;
                    if (htmlInfo2 == null) {
                        LinkedHashMap linkedHashMapA073 = C05A.A07(AbstractC44812L6r.A1a("html_label", "", C18N.A17("html_input_name", ""), C18N.A17("html_input_id", ""), C18N.A17("html_placeholder", "")));
                        String strA0r22 = AbstractC93744aC.A0r(String.valueOf(lj5.A05));
                        Locale locale2 = Locale.ROOT;
                        linkedHashMapA073.put("html_placeholder", NP7.A02(AbstractC93734aB.A1B(locale2, strA0r22)));
                        LinkedHashMap linkedHashMapA0722 = C05A.A07(AbstractC44812L6r.A1a("html_label", "", C18N.A17("html_input_name", ""), C18N.A17("html_input_id", ""), C18N.A17("html_placeholder", "")));
                        linkedHashMapA0722.put("html_placeholder", AbstractC93734aB.A1B(locale2, AbstractC93744aC.A0r(String.valueOf(lj5.A05))));
                        htmlInfo3 = lj5.A03;
                        if (htmlInfo3 != null) {
                            while (r13.hasNext()) {
                            }
                        }
                        C0K4 c0k422 = NP7.A08;
                        obj = ((Map) c0k422.getValue()).get("cc-number");
                        if (obj == null) {
                        }
                    } else {
                        LinkedHashMap linkedHashMapA0732 = C05A.A07(AbstractC44812L6r.A1a("html_label", "", C18N.A17("html_input_name", ""), C18N.A17("html_input_id", ""), C18N.A17("html_placeholder", "")));
                        String strA0r222 = AbstractC93744aC.A0r(String.valueOf(lj5.A05));
                        Locale locale22 = Locale.ROOT;
                        linkedHashMapA0732.put("html_placeholder", NP7.A02(AbstractC93734aB.A1B(locale22, strA0r222)));
                        LinkedHashMap linkedHashMapA07222 = C05A.A07(AbstractC44812L6r.A1a("html_label", "", C18N.A17("html_input_name", ""), C18N.A17("html_input_id", ""), C18N.A17("html_placeholder", "")));
                        linkedHashMapA07222.put("html_placeholder", AbstractC93734aB.A1B(locale22, AbstractC93744aC.A0r(String.valueOf(lj5.A05))));
                        htmlInfo3 = lj5.A03;
                        if (htmlInfo3 != null) {
                        }
                        C0K4 c0k4222 = NP7.A08;
                        obj = ((Map) c0k4222.getValue()).get("cc-number");
                        if (obj == null) {
                        }
                    }
                } else if (NMz.A06.contains(strA05) && strArr.length == 2) {
                    strA05 = AbstractC061004r.A05(" ", "", "", null, strArr);
                }
                if (strA05 == null) {
                }
            } else if (strA05 == null) {
            }
        }
        return strA05;
    }
}
