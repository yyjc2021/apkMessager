package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class NHH {
    public static final ContactEntryModel A00(ContactEntryModel contactEntryModel, NG9 ng9, Integer num) {
        Set setA06;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            C48213Mw2 c48213Mw2 = ng9.A07;
            setA06 = NQJ.A06(c48213Mw2);
            if (setA06 == null) {
                setA06 = c48213Mw2.A04.A0B;
            }
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            C48213Mw2 c48213Mw22 = ng9.A07;
            setA06 = NQJ.A07(c48213Mw22);
            if (setA06 == null) {
                setA06 = c48213Mw22.A04.A0A;
            }
        }
        if (setA06 != null) {
            Map mapA06 = AbstractC100254m8.A06(contactEntryModel.A00);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA12 = AnonymousClass001.A12(mapA06);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA10, entryA13, setA06);
            }
            ContactValuesModel contactValuesModelA03 = AbstractC100254m8.A03(linkedHashMapA10);
            if (!AbstractC100254m8.A09(contactValuesModelA03)) {
                String str = contactEntryModel.A04;
                String str2 = contactEntryModel.A08;
                String str3 = contactEntryModel.A05;
                ContactValuesSourceModel contactValuesSourceModel = contactEntryModel.A01;
                EnumC99904lX enumC99904lX = contactEntryModel.A02;
                String str4 = contactEntryModel.A06;
                String str5 = contactEntryModel.A07;
                String str6 = contactEntryModel.A03;
                C24750yX.A0G(enumC99904lX, 5);
                return new ContactEntryModel(contactValuesModelA03, contactValuesSourceModel, enumC99904lX, str, str2, str3, str4, str5, str6);
            }
        }
        return null;
    }

    public static final ContactEntryModel A01(NG9 ng9, Integer num) {
        String str;
        Object next;
        C24750yX.A0G(num, 1);
        C48213Mw2 c48213Mw2 = ng9.A07;
        Map map = c48213Mw2.A08.A03;
        if (map == null || (str = c48213Mw2.A0O.A01) == null || !map.containsKey(str)) {
            return null;
        }
        Iterator itA10 = AbstractC22353AkE.A10(c48213Mw2.A0K.A01);
        while (true) {
            if (!itA10.hasNext()) {
                next = null;
                break;
            }
            next = itA10.next();
            if (C24750yX.areEqual(((ContactEntryModel) next).A04, map.get(str))) {
                break;
            }
        }
        ContactEntryModel contactEntryModel = (ContactEntryModel) next;
        if (contactEntryModel != null) {
            return A00(contactEntryModel, ng9, num);
        }
        return null;
    }

    public static final boolean A02(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        C24750yX.A0I(c99424kh, c48213Mw2);
        if (AbstractC44811L6q.A1V(c99424kh)) {
            C46097Lq7 c46097Lq7 = c48213Mw2.A08;
            if (NQJ.A0H(c48213Mw2, (Integer) c46097Lq7.A00.A00)) {
                return c46097Lq7.A06;
            }
        }
        return c48213Mw2.A08.A05;
    }
}
