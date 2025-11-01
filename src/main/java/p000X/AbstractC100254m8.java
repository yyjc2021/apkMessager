package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.fbpay.w3c.Address;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.4m8 */
/* loaded from: classes4.dex */
public abstract class AbstractC100254m8 {
    /* JADX WARN: Removed duplicated region for block: B:115:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ContactValuesModel A00(ContactValuesModel contactValuesModel) {
        String strA04;
        C24750yX.A0G(contactValuesModel, 0);
        String str = contactValuesModel.A0C;
        if (str != null) {
            strA04 = C24750yX.A04(str);
            if (!C18O.A1V(strA04, NMz.A0N)) {
                strA04 = null;
            }
        }
        String str2 = contactValuesModel.A01;
        String str3 = str2;
        if (str2 == null || AbstractC18130li.A0Q(str3)) {
            str3 = null;
        }
        String str4 = contactValuesModel.A00;
        String str5 = str4;
        if (str4 == null || AbstractC18130li.A0Q(str5)) {
            str5 = null;
        }
        String str6 = contactValuesModel.A02;
        String str7 = str6;
        if (str6 == null || AbstractC18130li.A0Q(str7)) {
            str7 = null;
        }
        String str8 = contactValuesModel.A07;
        String str9 = str8;
        if (str8 == null || AbstractC18130li.A0Q(str9)) {
            str9 = null;
        }
        String str10 = contactValuesModel.A08;
        if (str10 == null || AbstractC18130li.A0Q(str10)) {
            str10 = null;
        }
        String str11 = contactValuesModel.A09;
        if (str11 == null || AbstractC18130li.A0Q(str11)) {
            str11 = null;
        }
        String str12 = contactValuesModel.A03;
        if (str12 == null || AbstractC18130li.A0Q(str12)) {
            str12 = null;
        }
        String str13 = contactValuesModel.A04;
        if (str13 == null || AbstractC18130li.A0Q(str13)) {
            str13 = null;
        }
        String str14 = contactValuesModel.A05;
        if (str14 == null || AbstractC18130li.A0Q(str14)) {
            str14 = null;
        }
        String str15 = contactValuesModel.A06;
        if (str15 == null || AbstractC18130li.A0Q(str15)) {
            str15 = null;
        }
        String str16 = contactValuesModel.A0D;
        if (str16 == null || AbstractC18130li.A0Q(str16)) {
            str16 = null;
        }
        String str17 = contactValuesModel.A0E;
        if (str17 == null || AbstractC18130li.A0Q(str17)) {
            str17 = null;
        }
        String strA05 = A05(contactValuesModel.A0F);
        String str18 = contactValuesModel.A0G;
        if (str18 == null || AbstractC18130li.A0Q(str18)) {
            str18 = null;
        }
        String str19 = contactValuesModel.A0H;
        if (str19 == null || AbstractC18130li.A0Q(str19)) {
            str19 = null;
        }
        String str20 = contactValuesModel.A0I;
        if (str20 == null || AbstractC18130li.A0Q(str20)) {
            str20 = null;
        }
        String str21 = contactValuesModel.A0J;
        if (str21 == null || AbstractC18130li.A0Q(str21)) {
            str21 = null;
        }
        String str22 = contactValuesModel.A0K;
        if (str22 == null || AbstractC18130li.A0Q(str22)) {
            str22 = null;
        }
        String str23 = contactValuesModel.A0L;
        if (str23 == null || AbstractC18130li.A0Q(str23)) {
            str23 = null;
        }
        String str24 = contactValuesModel.A0A;
        if (str24 == null || AbstractC18130li.A0Q(str24)) {
            str24 = null;
        }
        String str25 = contactValuesModel.A0B;
        if (str25 == null || AbstractC18130li.A0Q(str25)) {
            str25 = null;
        }
        return new ContactValuesModel(strA04, str3, str5, str7, str9, str10, str11, str12, str13, str14, str15, str16, str17, strA05, str18, str19, str20, str21, str22, str23, str24, str25);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ContactValuesModel A01(ContactValuesModel contactValuesModel, NG9 ng9) {
        boolean z;
        Set setA0C;
        Set setA0C2;
        AbstractCollection abstractCollectionA1R;
        C24750yX.A0G(contactValuesModel, 1);
        C99424kh c99424kh = ng9.A0D;
        C48213Mw2 c48213Mw2 = ng9.A07;
        if (NHH.A02(c48213Mw2, c99424kh)) {
            z = C18N.A1X(c99424kh.A00, 36311728008335157L);
        }
        boolean zA04 = AbstractC48726NNo.A04(ng9);
        if (z || zA04) {
            Integer num = C0RG.A00;
            setA0C = NQJ.A0C(c48213Mw2, num, NQJ.A04(String.valueOf(NQJ.A02(c48213Mw2, num))));
            if (setA0C == null) {
                setA0C = C18170lm.A00;
            }
            Integer num2 = C0RG.A01;
            setA0C2 = NQJ.A0C(c48213Mw2, num2, NQJ.A04(String.valueOf(NQJ.A02(c48213Mw2, num2))));
        } else {
            setA0C = NQJ.A0B(c48213Mw2, C0RG.A00);
            if (setA0C == null) {
                setA0C = C18170lm.A00;
            }
            setA0C2 = NQJ.A0B(c48213Mw2, C0RG.A01);
        }
        if (setA0C2 == null) {
            setA0C2 = C18170lm.A00;
        }
        AbstractCollection abstractCollectionA00 = AbstractC061104s.A00(setA0C2, setA0C);
        if (c99424kh.A00.Ac6(AbstractC99644l3.A06)) {
            abstractCollectionA1R = AnonymousClass177.A1R(abstractCollectionA00);
            Iterator it = abstractCollectionA00.iterator();
            while (it.hasNext()) {
                abstractCollectionA1R.add(NQJ.A04(AnonymousClass001.A0h(it)));
            }
        } else {
            abstractCollectionA1R = abstractCollectionA00;
        }
        Set setA0x = AbstractC12100Xa.A0x(abstractCollectionA1R);
        Map mapA06 = A06(contactValuesModel);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(mapA06);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (setA0x.contains(entryA13.getKey())) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        ContactValuesModel contactValuesModelA03 = A03(linkedHashMapA10);
        if (A09(contactValuesModelA03)) {
            return null;
        }
        return contactValuesModelA03;
    }

    public static final ContactValuesModel A02(Address address) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        List listA0w;
        String str10 = null;
        if (address == null || (str9 = address.A00) == null || (listA0w = C18O.A0w(str9, " ", 0)) == null) {
            str = null;
            str2 = null;
            if (address == null) {
                str3 = null;
                str4 = null;
                str5 = null;
                str6 = null;
                str7 = null;
                str8 = null;
            }
            return new ContactValuesModel(null, str, str2, str3, str4, str5, null, str6, str7, null, null, str8, null, null, null, null, null, null, null, null, str10, null);
        }
        str = (String) AbstractC12100Xa.A0a(listA0w, 0);
        str2 = (String) AbstractC12100Xa.A0a(listA0w, 1);
        str3 = address.A00;
        str4 = address.A05;
        str5 = address.A06;
        str6 = address.A04;
        str7 = address.A01;
        str8 = address.A07;
        str10 = address.A02;
        return new ContactValuesModel(null, str, str2, str3, str4, str5, null, str6, str7, null, null, str8, null, null, null, null, null, null, null, null, str10, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0040 A[PHI: r2
      0x0040: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v2 java.lang.String) binds: [B:40:0x002c, B:42:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ContactValuesModel A03(Map map) {
        ?? A0a;
        ?? A0a2;
        String str;
        String strA0c = AnonymousClass001.A0c("given-name", map);
        if (strA0c != null) {
            int length = strA0c.length();
            A0a = strA0c;
            if (length <= 0) {
                A0a = 0;
            }
        }
        String strA0c2 = AnonymousClass001.A0c("family-name", map);
        if (strA0c2 != null) {
            int length2 = strA0c2.length();
            A0a2 = strA0c2;
            if (length2 <= 0) {
                A0a2 = 0;
            }
        }
        String strA0c3 = AnonymousClass001.A0c("name", map);
        if (strA0c3 == null) {
            strA0c3 = C18O.A0j(" ", AbstractC93734aB.A1E(new String[]{A0a, A0a2}), null);
            str = strA0c3.length() > 0 ? strA0c3 : null;
        }
        if ((A0a == 0 || A0a.length() == 0) && ((A0a2 == 0 || A0a2.length() == 0) && str != null && str.length() != 0)) {
            List listA0w = C18O.A0w(str, " ", 0);
            A0a = AbstractC12100Xa.A0a(listA0w, 0);
            A0a2 = AbstractC12100Xa.A0a(listA0w, 1);
        }
        return new ContactValuesModel(AbstractC93744aC.A0t("email", map), (String) A0a, (String) A0a2, str, AbstractC93744aC.A0t("address-line1", map), AbstractC93744aC.A0t("address-line2", map), AbstractC93744aC.A0t("address-line3", map), AbstractC93744aC.A0t("address-level1", map), AbstractC93744aC.A0t("address-level2", map), AbstractC93744aC.A0t("address-level3", map), AbstractC93744aC.A0t("address-level4", map), AbstractC93744aC.A0t("postal-code", map), AbstractC93744aC.A0t("street-address", map), AbstractC93744aC.A0t("tel", map), AbstractC93744aC.A0t("tel-area-code", map), AbstractC93744aC.A0t("tel-country-code", map), AbstractC93744aC.A0t("tel-local", map), AbstractC93744aC.A0t("tel-local-prefix", map), AbstractC93744aC.A0t("tel-local-suffix", map), AbstractC93744aC.A0t("tel-national", map), AbstractC93744aC.A0t("country", map), AbstractC93744aC.A0t("country-name", map));
    }

    public static final Address A04(ContactValuesModel contactValuesModel) {
        String strA0j = C18O.A0j(" ", AbstractC93734aB.A1E(new String[]{contactValuesModel.A01, contactValuesModel.A00}), null);
        if (strA0j.length() == 0) {
            strA0j = contactValuesModel.A02;
        }
        String str = contactValuesModel.A07;
        String str2 = contactValuesModel.A08;
        String str3 = contactValuesModel.A03;
        return new Address(strA0j, contactValuesModel.A04, contactValuesModel.A0A, null, str3, str, str2, contactValuesModel.A0D);
    }

    public static final String A05(String str) {
        if (str != null) {
            String strA01 = new C03L("(?<!^)\\+").A01(new C03L("[^\\d+]").A01(str, ""), "");
            if (C18O.A1V(strA01, NMz.A0O)) {
                return strA01;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0038 A[PHI: r8
      0x0038: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String) binds: [B:62:0x0024, B:64:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ab  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Map A06(ContactValuesModel contactValuesModel) {
        Object objA0a;
        Object objA0a2;
        String str;
        if (contactValuesModel == null) {
            return C05A.A0E();
        }
        String str2 = contactValuesModel.A01;
        if (str2 != null) {
            int length = str2.length();
            objA0a = str2;
            if (length <= 0) {
                objA0a = 0;
            }
        }
        String str3 = contactValuesModel.A00;
        if (str3 != null) {
            int length2 = str3.length();
            objA0a2 = str3;
            if (length2 <= 0) {
                objA0a2 = 0;
            }
        }
        String strA0j = contactValuesModel.A02;
        if (strA0j == null) {
            strA0j = C18O.A0j(" ", AbstractC93734aB.A1E(new String[]{objA0a, objA0a2}), null);
            str = strA0j.length() > 0 ? strA0j : null;
        }
        if ((objA0a == 0 || objA0a.length() == 0) && ((objA0a2 == 0 || objA0a2.length() == 0) && str != null && str.length() != 0)) {
            List listA0w = C18O.A0w(str, " ", 0);
            objA0a = AbstractC12100Xa.A0a(listA0w, 0);
            objA0a2 = AbstractC12100Xa.A0a(listA0w, 1);
        }
        Map mapA0D = C05A.A0D(new C03R("email", contactValuesModel.A0C), new C03R("given-name", objA0a), new C03R("family-name", objA0a2), new C03R("name", str), new C03R("address-line1", contactValuesModel.A07), new C03R("address-line2", contactValuesModel.A08), new C03R("address-line3", contactValuesModel.A09), new C03R("address-level1", contactValuesModel.A03), new C03R("address-level2", contactValuesModel.A04), new C03R("address-level3", contactValuesModel.A05), new C03R("address-level4", contactValuesModel.A06), new C03R("postal-code", contactValuesModel.A0D), new C03R("street-address", contactValuesModel.A0E), new C03R("tel", contactValuesModel.A0F), new C03R("tel-area-code", contactValuesModel.A0G), new C03R("tel-country-code", contactValuesModel.A0H), new C03R("tel-local", contactValuesModel.A0I), new C03R("tel-local-prefix", contactValuesModel.A0J), new C03R("tel-local-suffix", contactValuesModel.A0K), new C03R("tel-national", contactValuesModel.A0L), new C03R("country", contactValuesModel.A0A), new C03R("country-name", contactValuesModel.A0B));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapA0D.entrySet()) {
            String str4 = (String) entry.getValue();
            if (str4 != null && str4.length() != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final Map A07(C99424kh c99424kh, Map map) {
        if (c99424kh.A00.Ac6(AbstractC99644l3.A06)) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                if (!AbstractC18140lj.A0d(AnonymousClass001.A0j(entryA13), "billing", false)) {
                    AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                }
            }
            map = new LinkedHashMap(C03S.A00(linkedHashMapA10.size()));
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entry = (Map.Entry) itA10.next();
                map.put(NQJ.A04(AnonymousClass001.A0j(entry)), entry.getValue());
            }
        }
        return map;
    }

    public static final boolean A08(ContactValuesModel contactValuesModel) {
        String str = contactValuesModel.A01;
        if (str != null && str.length() != 0) {
            return true;
        }
        String str2 = contactValuesModel.A00;
        if (str2 != null && str2.length() != 0) {
            return true;
        }
        String str3 = contactValuesModel.A07;
        return (str3 == null || str3.length() == 0) ? false : true;
    }

    public static final boolean A09(ContactValuesModel contactValuesModel) {
        C24750yX.A0G(contactValuesModel, 0);
        List<String> listA1H = AbstractC16250gj.A1H(contactValuesModel.A0C, contactValuesModel.A01, contactValuesModel.A00, contactValuesModel.A02, contactValuesModel.A07, contactValuesModel.A08, contactValuesModel.A09, contactValuesModel.A03, contactValuesModel.A04, contactValuesModel.A05, contactValuesModel.A06, contactValuesModel.A0D, contactValuesModel.A0E, contactValuesModel.A0F, contactValuesModel.A0G, contactValuesModel.A0H, contactValuesModel.A0I, contactValuesModel.A0J, contactValuesModel.A0K, contactValuesModel.A0L, contactValuesModel.A0A, contactValuesModel.A0B);
        if (!(listA1H instanceof Collection) || !listA1H.isEmpty()) {
            for (String str : listA1H) {
                if (str != null && str.length() != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean A0A(ContactValuesModel contactValuesModel, ContactValuesModel contactValuesModel2) {
        boolean zA0Q = C24750yX.A0Q(0, contactValuesModel, contactValuesModel2);
        Map mapA06 = A06(contactValuesModel);
        Map mapA062 = A06(contactValuesModel2);
        if (!mapA062.isEmpty()) {
            Iterator itA12 = AnonymousClass001.A12(mapA062);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                Object key = entryA13.getKey();
                String strA0i = AnonymousClass001.A0i(entryA13);
                String strA0c = AnonymousClass001.A0c(key, mapA06);
                if (!C24750yX.areEqual(strA0c != null ? C24750yX.A04(strA0c) : null, C24750yX.A04(strA0i))) {
                    return false;
                }
            }
        }
        return zA0Q;
    }
}
