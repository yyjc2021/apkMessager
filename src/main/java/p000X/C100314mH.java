package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.4mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100314mH {
    public static final C100314mH A00 = new C100314mH();

    public static final ContactEntryModel A00(ContactEntryModel contactEntryModel, NG9 ng9, Integer num) {
        AbstractC93764aE.A13(ng9, contactEntryModel, num);
        ContactValuesModel contactValuesModelA01 = AbstractC100254m8.A01(contactEntryModel.A00, ng9);
        if (contactValuesModelA01 == null) {
            return null;
        }
        String str = contactEntryModel.A04;
        String str2 = contactEntryModel.A08;
        String str3 = contactEntryModel.A05;
        ContactValuesSourceModel contactValuesSourceModel = contactEntryModel.A01;
        EnumC99904lX enumC99904lX = contactEntryModel.A02;
        String str4 = contactEntryModel.A06;
        String str5 = contactEntryModel.A07;
        String str6 = contactEntryModel.A03;
        C24750yX.A0G(enumC99904lX, 5);
        return new ContactEntryModel(contactValuesModelA01, contactValuesSourceModel, enumC99904lX, str, str2, str3, str4, str5, str6);
    }

    public static final ContactEntryModel A01(Map map) {
        if (map.isEmpty()) {
            return new ContactEntryModel(new ContactValuesModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null), null, EnumC99904lX.A03, null, null, null, null, null, null);
        }
        ContactValuesSourceModel contactValuesSourceModel = new ContactValuesSourceModel(A02("email", map), A02("given-name", map), A02("family-name", map), A02("name", map), A02("address-line1", map), A02("address-line2", map), A02("address-line3", map), A02("address-level1", map), A02("address-level2", map), A02("address-level3", map), A02("address-level4", map), A02("postal-code", map), A02("street-address", map), A02("tel", map), A02("tel-area-code", map), A02("tel-country-code", map), A02("tel-local", map), A02("tel-local-prefix", map), A02("tel-local-suffix", map), A02("tel-national", map), A02("country", map), A02("country-name", map));
        ContactValuesModel contactValuesModelA03 = AbstractC100254m8.A03(map);
        String strA0t = AbstractC93744aC.A0t("ent_id", map);
        String strA0t2 = AbstractC93744aC.A0t("email_ent_id", map);
        String strA0t3 = AbstractC93744aC.A0t("phone_ent_id", map);
        String strA0t4 = AbstractC93744aC.A0t("mailing_address_ent_id", map);
        return new ContactEntryModel(contactValuesModelA03, contactValuesSourceModel, EnumC99904lX.A03, strA0t, AbstractC93744aC.A0t("usage_frequency", map), AbstractC93744aC.A0t("id", map), strA0t4, strA0t3, strA0t2);
    }

    public static final Integer A02(String str, Map map) {
        String strA0c = AnonymousClass001.A0c(AbstractC10760Rg.A0Z(str, "_source"), map);
        if (strA0c == null) {
            return null;
        }
        return AbstractC110395Fj.A00(strA0c);
    }

    public static final HashMap A03(JSONObject jSONObject) {
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("raw_autofill_data");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                mapA0w.put(strA0h, jSONObject2.getJSONArray(strA0h).getString(0));
            }
            return mapA0w;
        } catch (JSONException e) {
            C18960nH.A0H("ContactEntryTransform", "Save autofill JSON wrongly formatted", e);
            return mapA0w;
        }
    }

    public static final LinkedHashMap A04(ContactEntryModel contactEntryModel) {
        Map mapA0D;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Integer num11;
        Integer num12;
        Integer num13;
        Integer num14;
        Integer num15;
        Integer num16;
        Integer num17;
        Integer num18;
        Integer num19;
        Integer num20;
        Integer num21;
        Integer num22;
        if (contactEntryModel == null) {
            mapA0D = C05A.A0E();
        } else {
            C03R[] c03rArr = new C03R[50];
            ContactValuesModel contactValuesModel = contactEntryModel.A00;
            System.arraycopy(new C03R[]{new C03R("email", contactValuesModel.A0C), new C03R("given-name", contactValuesModel.A01), new C03R("family-name", contactValuesModel.A00), new C03R("name", contactValuesModel.A02), new C03R("address-line1", contactValuesModel.A07), new C03R("address-line2", contactValuesModel.A08), new C03R("address-line3", contactValuesModel.A09), new C03R("address-level1", contactValuesModel.A03), new C03R("address-level2", contactValuesModel.A04), new C03R("address-level3", contactValuesModel.A05), new C03R("address-level4", contactValuesModel.A06), new C03R("postal-code", contactValuesModel.A0D), new C03R("street-address", contactValuesModel.A0E), new C03R("tel", contactValuesModel.A0F), new C03R("tel-area-code", contactValuesModel.A0G), new C03R("tel-country-code", contactValuesModel.A0H), new C03R("tel-local", contactValuesModel.A0I), new C03R("tel-local-prefix", contactValuesModel.A0J), new C03R("tel-local-suffix", contactValuesModel.A0K), new C03R("tel-national", contactValuesModel.A0L), new C03R("country", contactValuesModel.A0A), new C03R("country-name", contactValuesModel.A0B), new C03R("ent_id", contactEntryModel.A04), new C03R("usage_frequency", contactEntryModel.A08), new C03R("id", contactEntryModel.A05), new C03R("email_ent_id", contactEntryModel.A03), new C03R("phone_ent_id", contactEntryModel.A07)}, 0, c03rArr, 0, 27);
            C03R c03r = new C03R("mailing_address_ent_id", contactEntryModel.A06);
            ContactValuesSourceModel contactValuesSourceModel = contactEntryModel.A01;
            String strA01 = null;
            C03R c03r2 = new C03R("email_source", (contactValuesSourceModel == null || (num22 = contactValuesSourceModel.A09) == null) ? null : AbstractC110395Fj.A01(num22));
            C03R c03r3 = new C03R("given-name_source", (contactValuesSourceModel == null || (num21 = contactValuesSourceModel.A0B) == null) ? null : AbstractC110395Fj.A01(num21));
            C03R c03r4 = new C03R("family-name_source", (contactValuesSourceModel == null || (num20 = contactValuesSourceModel.A0A) == null) ? null : AbstractC110395Fj.A01(num20));
            C03R c03r5 = new C03R("name_source", (contactValuesSourceModel == null || (num19 = contactValuesSourceModel.A0C) == null) ? null : AbstractC110395Fj.A01(num19));
            C03R c03r6 = new C03R("address-line1_source", (contactValuesSourceModel == null || (num18 = contactValuesSourceModel.A04) == null) ? null : AbstractC110395Fj.A01(num18));
            C03R c03r7 = new C03R("address-line2_source", (contactValuesSourceModel == null || (num17 = contactValuesSourceModel.A05) == null) ? null : AbstractC110395Fj.A01(num17));
            C03R c03r8 = new C03R("address-line3_source", (contactValuesSourceModel == null || (num16 = contactValuesSourceModel.A06) == null) ? null : AbstractC110395Fj.A01(num16));
            C03R c03r9 = new C03R("address-level1_source", (contactValuesSourceModel == null || (num15 = contactValuesSourceModel.A00) == null) ? null : AbstractC110395Fj.A01(num15));
            C03R c03r10 = new C03R("address-level2_source", (contactValuesSourceModel == null || (num14 = contactValuesSourceModel.A01) == null) ? null : AbstractC110395Fj.A01(num14));
            C03R c03r11 = new C03R("address-level3_source", (contactValuesSourceModel == null || (num13 = contactValuesSourceModel.A02) == null) ? null : AbstractC110395Fj.A01(num13));
            C03R c03r12 = new C03R("address-level4_source", (contactValuesSourceModel == null || (num12 = contactValuesSourceModel.A03) == null) ? null : AbstractC110395Fj.A01(num12));
            C03R c03r13 = new C03R("postal-code_source", (contactValuesSourceModel == null || (num11 = contactValuesSourceModel.A0D) == null) ? null : AbstractC110395Fj.A01(num11));
            C03R c03r14 = new C03R("street-address_source", (contactValuesSourceModel == null || (num10 = contactValuesSourceModel.A0E) == null) ? null : AbstractC110395Fj.A01(num10));
            C03R c03r15 = new C03R("tel_source", (contactValuesSourceModel == null || (num9 = contactValuesSourceModel.A0F) == null) ? null : AbstractC110395Fj.A01(num9));
            C03R c03r16 = new C03R("tel-area-code_source", (contactValuesSourceModel == null || (num8 = contactValuesSourceModel.A0G) == null) ? null : AbstractC110395Fj.A01(num8));
            C03R c03r17 = new C03R("tel-country-code_source", (contactValuesSourceModel == null || (num7 = contactValuesSourceModel.A0H) == null) ? null : AbstractC110395Fj.A01(num7));
            C03R c03r18 = new C03R("tel-local_source", (contactValuesSourceModel == null || (num6 = contactValuesSourceModel.A0I) == null) ? null : AbstractC110395Fj.A01(num6));
            C03R c03r19 = new C03R("tel-local-prefix_source", (contactValuesSourceModel == null || (num5 = contactValuesSourceModel.A0J) == null) ? null : AbstractC110395Fj.A01(num5));
            C03R c03r20 = new C03R("tel-local-suffix_source", (contactValuesSourceModel == null || (num4 = contactValuesSourceModel.A0K) == null) ? null : AbstractC110395Fj.A01(num4));
            C03R c03r21 = new C03R("tel-national_source", (contactValuesSourceModel == null || (num3 = contactValuesSourceModel.A0L) == null) ? null : AbstractC110395Fj.A01(num3));
            C03R c03r22 = new C03R("country_source", (contactValuesSourceModel == null || (num2 = contactValuesSourceModel.A07) == null) ? null : AbstractC110395Fj.A01(num2));
            if (contactValuesSourceModel != null && (num = contactValuesSourceModel.A08) != null) {
                strA01 = AbstractC110395Fj.A01(num);
            }
            System.arraycopy(new C03R[]{c03r, c03r2, c03r3, c03r4, c03r5, c03r6, c03r7, c03r8, c03r9, c03r10, c03r11, c03r12, c03r13, c03r14, c03r15, c03r16, c03r17, c03r18, c03r19, c03r20, c03r21, c03r22, new C03R("country-name_source", strA01)}, 0, c03rArr, 27, 23);
            mapA0D = C05A.A0D(c03rArr);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapA0D.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final List A05(NG9 ng9, List list) {
        C0NX c0nx;
        if (list == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            ContactEntryModel contactEntryModelA01 = null;
            if (strA0h != null) {
                try {
                    JSONObject jSONObjectA18 = C18N.A18(strA0h);
                    Iterator<String> itKeys = jSONObjectA18.keys();
                    C24750yX.A0C(itKeys);
                    C0MR<C03R> c0mrA08 = C09O.A08(new L9C(jSONObjectA18, 43), C0K9.A0C(itKeys));
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    for (C03R c03r : c0mrA08) {
                        linkedHashMapA10.put(c03r.first, c03r.second);
                    }
                    contactEntryModelA01 = A01(linkedHashMapA10);
                } catch (JSONException e) {
                    if (ng9 != null && (c0nx = ng9.A0N) != null) {
                        NHD.A02(c0nx, AnonymousClass001.A0Z(e, "Cannot parse contact entry from JSON for autofill ", AnonymousClass001.A0k()));
                    }
                }
            }
            if (contactEntryModelA01 != null) {
                arrayListA0t.add(contactEntryModelA01);
            }
        }
        return arrayListA0t;
    }

    public static final Map A06(List list) {
        C24750yX.A0G(list, 0);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ContactEntryModel contactEntryModel = (ContactEntryModel) it.next();
            String str = contactEntryModel.A04;
            if (str != null) {
                arrayList.add(new C03R(str, AbstractC12100Xa.A0m(AbstractC100254m8.A06(contactEntryModel.A00).keySet())));
            }
        }
        return C05A.A08(arrayList);
    }

    public static final boolean A07(ContactEntryModel contactEntryModel) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C24750yX.A0G(contactEntryModel, 0);
        ContactValuesModel contactValuesModel = contactEntryModel.A00;
        String str6 = contactValuesModel.A01;
        return (((str6 == null || str6.length() == 0) && ((str = contactValuesModel.A00) == null || str.length() == 0)) || (str2 = contactValuesModel.A07) == null || str2.length() == 0 || (str3 = contactValuesModel.A03) == null || str3.length() == 0 || (str4 = contactValuesModel.A04) == null || str4.length() == 0 || (str5 = contactValuesModel.A0D) == null || str5.length() == 0) ? false : true;
    }

    public static final boolean A08(List list) {
        C24750yX.A0G(list, 0);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((ContactEntryModel) it.next()).A00.A07;
                if (str != null && str.length() > 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public final LinkedHashMap A09(ContactEntryModel contactEntryModel, String str) {
        StringBuilder sbA0k;
        String str2 = "billing";
        if (!C24750yX.A0W("billing", 1, str)) {
            str2 = "shipping";
            if (!C24750yX.A0W("shipping", 1, str)) {
                str2 = null;
            }
        }
        LinkedHashMap linkedHashMapA04 = A04(contactEntryModel);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA04);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Object value = entryA13.getValue();
            if (str2 == null || !NMz.A0A.contains(strA0j) || C24750yX.areEqual(strA0j, "tel")) {
                linkedHashMapA10.put(strA0j, value);
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("shipping ");
            } else {
                sbA0k = AnonymousClass001.A0n(str2);
                sbA0k.append(' ');
            }
            linkedHashMapA10.put(AnonymousClass001.A0e(strA0j, sbA0k), value);
        }
        return linkedHashMapA10;
    }
}
