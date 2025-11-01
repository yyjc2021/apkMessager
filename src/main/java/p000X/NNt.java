package p000X;

import android.util.SparseArray;
import android.view.autofill.AutofillValue;
import com.facebook.common.stringformat.StringFormatUtil;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class NNt {
    public static final Set A00;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(C18N.A0y(AbstractC16250gj.A1E("https://checkout.us.shopifycs.com/", "https://checkout.shopifycs.com/")));
        C24750yX.A0C(setUnmodifiableSet);
        A00 = setUnmodifiableSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0122 A[LOOP:3: B:40:0x00cc->B:55:0x0122, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013e A[ADDED_TO_REGION, LOOP:2: B:62:0x013e->B:89:0x01a4, LOOP_START, PHI: r2
      0x013e: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:61:0x013c, B:89:0x01a4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SparseArray A00(LJ5 lj5, C99424kh c99424kh, Map map) throws NumberFormatException {
        C0Es c0Es;
        int length;
        Map map2;
        boolean z;
        boolean z2;
        int i;
        Integer numValueOf;
        int iIntValue;
        Integer numA01;
        C24750yX.A0G(c99424kh, 2);
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        if (lj5 != null && !map.isEmpty()) {
            Set set = NMz.A04;
            List listUnmodifiableList = Collections.unmodifiableList(lj5.A0A);
            ArrayList<LJ5> arrayListA0y = AbstractC22356AkH.A0y(listUnmodifiableList);
            for (Object obj : listUnmodifiableList) {
                LJ5 lj52 = (LJ5) obj;
                C24750yX.A0F(lj52);
                String strA00 = AbstractC48504N7v.A00(lj52, c99424kh, set, null);
                AutofillValue autofillValue = lj52.A04;
                Object obj2 = map.get(strA00);
                if (AnonymousClass001.A1O(lj52.A02) || !AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A00)) {
                    if (strA00 != null && map.containsKey(strA00) && obj2 != null && autofillValue != null) {
                        arrayListA0y.add(obj);
                    }
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0y);
            for (LJ5 lj53 : arrayListA0y) {
                C24750yX.A0F(lj53);
                String strA002 = AbstractC48504N7v.A00(lj53, c99424kh, set, null);
                AutofillValue autofillValue2 = lj53.A04;
                if (strA002 == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA0t = AbstractC93744aC.A0t(strA002, map);
                AutofillValue autofillValueForText = null;
                if (autofillValue2 != null && strA0t != null) {
                    if (autofillValue2.isList()) {
                        int listValue = autofillValue2.getListValue();
                        CharSequence[] charSequenceArr = lj53.A08;
                        if (charSequenceArr != null && listValue < (length = charSequenceArr.length)) {
                            String strA04 = NQJ.A04(strA002);
                            if (C24750yX.areEqual(strA04, "address-level1") || C24750yX.areEqual(strA04, "country")) {
                                if (C18N.A1V(C1DO.A0A, c99424kh.A00, 36311728004861707L)) {
                                    for (int i2 = 0; i2 < length; i2++) {
                                        String string = charSequenceArr[i2].toString();
                                        if (C24750yX.areEqual(strA04, "address-level1")) {
                                            C24750yX.A0G(string, 0);
                                            map2 = AbstractC58290T8b.A01;
                                        } else {
                                            if (C24750yX.areEqual(strA04, "country")) {
                                                C24750yX.A0G(string, 0);
                                                map2 = AbstractC58290T8b.A00;
                                            }
                                            if (!z) {
                                                autofillValueForText = AutofillValue.forList(i2);
                                                break;
                                            }
                                        }
                                        String strA0Y = AbstractC18140lj.A0Y(AbstractC93744aC.A0r(string), " ", "");
                                        Locale locale = Locale.ROOT;
                                        String strA0c = AnonymousClass001.A0c(AbstractC93734aB.A1B(locale, strA0Y), map2);
                                        if (strA0c == null) {
                                            strA0c = AbstractC44810L6p.A0u(locale, AbstractC93744aC.A0r(string));
                                        }
                                        z = strA0t.equalsIgnoreCase(strA0c);
                                        if (!z) {
                                        }
                                    }
                                    if (NMz.A0E.contains(strA002)) {
                                        for (int i3 = 0; i3 < length; i3++) {
                                            String string2 = charSequenceArr[i3].toString();
                                            boolean z3 = true;
                                            if (!strA0t.equalsIgnoreCase(string2)) {
                                                if ("cc-exp-month".equals(strA002)) {
                                                    Integer numA012 = A01(string2);
                                                    if (numA012 != null) {
                                                        iIntValue = numA012.intValue();
                                                        try {
                                                            numA01 = ECG.A0n(strA0t);
                                                        } catch (NumberFormatException unused) {
                                                        }
                                                        if (numA01 != null || iIntValue != numA01.intValue()) {
                                                            z3 = false;
                                                        }
                                                    }
                                                    z3 = false;
                                                } else if ("cc-exp-year".equals(strA002)) {
                                                    try {
                                                        i = Integer.parseInt(strA0t);
                                                        numValueOf = Integer.valueOf(i);
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    if (numValueOf == null || i < 1000 || i > 9999) {
                                                        z3 = false;
                                                    } else {
                                                        iIntValue = i % 100;
                                                        numA01 = A01(string2);
                                                        if (!numValueOf.equals(numA01)) {
                                                            if (numA01 != null) {
                                                                z3 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (!z3) {
                                                String string3 = charSequenceArr[i3].toString();
                                                boolean z4 = true;
                                                if (strA0t.equalsIgnoreCase(string3)) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                    if ("cc-exp-month".equals(strA002)) {
                                                        try {
                                                            int i4 = Integer.parseInt(strA0t);
                                                            if (Integer.valueOf(i4) != null && i4 <= 12 && i4 >= 1) {
                                                                DateFormatSymbols dateFormatSymbols = new DateFormatSymbols();
                                                                String[] months = dateFormatSymbols.getMonths();
                                                                String[] shortMonths = dateFormatSymbols.getShortMonths();
                                                                if ((months == null || !C24750yX.areEqual(months[i4 - 1], string3)) && (shortMonths == null || !C24750yX.areEqual(shortMonths[i4 - 1], string3))) {
                                                                    z4 = false;
                                                                }
                                                                z2 = z4;
                                                            }
                                                        } catch (NumberFormatException | MissingResourceException unused3) {
                                                        }
                                                    }
                                                }
                                                if (!z2) {
                                                }
                                            }
                                            autofillValueForText = AutofillValue.forList(i3);
                                            break;
                                        }
                                    }
                                } else if (NMz.A0E.contains(strA002)) {
                                }
                            }
                        }
                    } else if (autofillValue2.isText() && (autofillValue2.getTextValue().toString().length() == 0 || NMz.A0E.contains(strA002))) {
                        autofillValueForText = AutofillValue.forText(strA0t);
                    }
                }
                if (autofillValueForText != null) {
                    sparseArrayA0f.put(lj53.A01, autofillValueForText);
                    c0Es = C0Es.A00;
                } else {
                    c0Es = null;
                }
                arrayListA1R.add(c0Es);
            }
        }
        return sparseArrayA0f;
    }

    public static final Integer A01(String str) {
        C24750yX.A0G(str, 0);
        String strA0r = AbstractC93744aC.A0r(str);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = strA0r.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strA0r.charAt(i);
            if (!Character.isDigit(cCharAt)) {
                break;
            }
            sbA0k.append(cCharAt);
        }
        try {
            return ECG.A0n(C24750yX.A03(sbA0k));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        if (r2 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        return r2.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
    
        if (r1 <= 12) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(String str, String str2) {
        String str3;
        String str4;
        Integer numA01;
        C24750yX.A0G(str2, 1);
        switch (str.hashCode()) {
            case -1604886767:
                str3 = "ml-cc-exp-month";
                if (str.equals(str3)) {
                    numA01 = A01(str2);
                    if (numA01 != null) {
                        int iIntValue = numA01.intValue();
                        if (iIntValue >= 1) {
                            break;
                        }
                    }
                    return null;
                }
                return str2;
            case -1502393158:
                str4 = "cc-exp-year";
                if (str.equals(str4)) {
                    numA01 = A01(str2);
                    break;
                }
                return str2;
            case -882707060:
                str4 = "ml-cc-exp-year";
                if (str.equals(str4)) {
                }
                return str2;
            case 659680675:
                str3 = "cc-exp-month";
                if (str.equals(str3)) {
                }
                return str2;
            default:
                return str2;
        }
    }

    public static final LinkedHashMap A03(LJ5 lj5, C99424kh c99424kh, Set set) {
        String string;
        Object obj;
        String strValueOf;
        String str;
        Object obj2;
        Object obj3;
        C24750yX.A0G(c99424kh, 2);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (lj5 != null) {
            for (LJ5 lj52 : Collections.unmodifiableList(lj5.A0A)) {
                AutofillValue autofillValue = lj52.A04;
                String strA00 = AbstractC48504N7v.A00(lj52, c99424kh, set, null);
                if (strA00 != null && autofillValue != null) {
                    if (autofillValue.isText()) {
                        if (NMz.A0G.contains(strA00) && (obj2 = NMz.A01.get(strA00)) != null) {
                            AbstractC93734aB.A1S(autofillValue.getTextValue(), obj2, linkedHashMapA10);
                        }
                        CharSequence textValue = autofillValue.getTextValue();
                        C24750yX.A0C(textValue);
                        if (textValue.length() != 0) {
                            C03R c03rA01 = AbstractC48417N4f.A01(autofillValue.getTextValue().toString());
                            if (c03rA01 != null && (obj = c03rA01.first) != null && c03rA01.second != null) {
                                if ("cc-exp".equals(strA00)) {
                                    linkedHashMapA10.put("cc-exp-month", String.valueOf(AnonymousClass001.A01(obj)));
                                    strValueOf = String.valueOf(c03rA01.second);
                                    str = "cc-exp-year";
                                } else if ("ml-cc-exp".equals(strA00)) {
                                    linkedHashMapA10.put("ml-cc-exp-month", String.valueOf(AnonymousClass001.A01(obj)));
                                    strValueOf = String.valueOf(c03rA01.second);
                                    str = "ml-cc-exp-year";
                                }
                                linkedHashMapA10.put(str, strValueOf);
                            }
                            if (A02(strA00, autofillValue.getTextValue().toString()) != null) {
                                string = autofillValue.getTextValue().toString();
                                linkedHashMapA10.put(strA00, string);
                            }
                        }
                    } else if (autofillValue.isList()) {
                        int listValue = autofillValue.getListValue();
                        CharSequence[] charSequenceArr = lj52.A08;
                        if (charSequenceArr != null && listValue < charSequenceArr.length) {
                            if (NMz.A0G.contains(strA00) && (obj3 = NMz.A01.get(strA00)) != null) {
                                AbstractC93734aB.A1S(charSequenceArr[listValue], obj3, linkedHashMapA10);
                            }
                            string = A02(strA00, charSequenceArr[listValue].toString());
                            if (string != null || ("cc-exp-month".equals(strA00) && listValue > 0 && listValue <= 12 && (string = StringFormatUtil.formatStrLocaleSafe("%02d", Integer.valueOf(listValue))) != null)) {
                                linkedHashMapA10.put(strA00, string);
                            }
                        }
                    }
                }
            }
            String strA17 = AbstractC93734aB.A17("cc-number", linkedHashMapA10);
            if (AbstractC12100Xa.A15(A00, lj5.A06) && strA17 != null) {
                linkedHashMapA10.put("cc-number", AbstractC47056Mba.A00(strA17));
            }
        }
        return linkedHashMapA10;
    }
}
