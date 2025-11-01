package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* renamed from: X.NNn */
/* loaded from: classes9.dex */
public abstract class AbstractC48725NNn {
    public static final String A00(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        List list = (List) c48213Mw2.A0K.A01;
        ArrayList<ContactEntryModel> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((ContactEntryModel) obj).A04 != null) {
                arrayListA0t.add(obj);
            }
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t));
        for (ContactEntryModel contactEntryModel : arrayListA0t) {
            linkedHashMapA0s.put(contactEntryModel.A04, AbstractC47057Mbb.A00(AbstractC100254m8.A06(contactEntryModel.A00).keySet()));
        }
        return linkedHashMapA0s.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A01(NG9 ng9) {
        List listA03;
        Set setA0x;
        Set setA0x2;
        C48213Mw2 c48213Mw2 = ng9.A07;
        BTP btp = c48213Mw2.A08.A00;
        if (NQJ.A0G(c48213Mw2, (Integer) btp.A00) && AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0O)) {
            C46103LqF c46103LqF = c48213Mw2.A04;
            Set set = c46103LqF.A0H;
            Set setA0x3 = null;
            if (set != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : set) {
                    if (AbstractC18130li.A0V((String) obj, "email", false)) {
                        arrayListA0t.add(obj);
                    }
                }
                setA0x = AbstractC12100Xa.A0x(arrayListA0t);
            } else {
                setA0x = null;
            }
            c46103LqF.A0H = setA0x;
            Set set2 = c46103LqF.A0G;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj2 : set2) {
                if (AbstractC18130li.A0V((String) obj2, "email", false)) {
                    arrayListA0t2.add(obj2);
                }
            }
            c46103LqF.A0G = AbstractC12100Xa.A0x(arrayListA0t2);
            Set set3 = c46103LqF.A0J;
            if (set3 != null) {
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                for (Object obj3 : set3) {
                    if (AbstractC18130li.A0V(((BRZ) obj3).A01, "email", false)) {
                        arrayListA0t3.add(obj3);
                    }
                }
                setA0x2 = AbstractC12100Xa.A0x(arrayListA0t3);
            } else {
                setA0x2 = null;
            }
            c46103LqF.A0J = setA0x2;
            Set set4 = c46103LqF.A0I;
            if (set4 != null) {
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                for (Object obj4 : set4) {
                    if (AbstractC18130li.A0V(((BRZ) obj4).A01, "email", false)) {
                        arrayListA0t4.add(obj4);
                    }
                }
                setA0x3 = AbstractC12100Xa.A0x(arrayListA0t4);
            }
            c46103LqF.A0I = setA0x3;
        }
        Integer num = (Integer) btp.A00;
        C24750yX.A0G(num, 1);
        C48213Mw2 c48213Mw22 = ng9.A07;
        if (NQJ.A0H(c48213Mw22, num) && c48213Mw22.A05.A04 == MHL.A03 && AbstractC44811L6q.A1V(ng9.A0D) && AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A07)) {
            listA03 = A03(ng9, num, NPe.A03(ng9.A07, ng9.A0D));
            if (listA03.isEmpty()) {
            }
        } else {
            listA03 = A03(ng9, num, A02(ng9, num));
        }
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        Iterator it = listA03.iterator();
        while (it.hasNext()) {
            ContactEntryModel contactEntryModelA00 = C100314mH.A00((ContactEntryModel) it.next(), ng9, num);
            if (contactEntryModelA00 != null) {
                arrayListA0t5.add(contactEntryModelA00);
            }
        }
        return arrayListA0t5;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A02(NG9 ng9, Integer num) {
        boolean z;
        boolean z2;
        ContactValuesModel contactValuesModel;
        String str;
        C24750yX.A0G(num, 1);
        C48213Mw2 c48213Mw2 = ng9.A07;
        Set setA0B = NQJ.A0B(c48213Mw2, num);
        if (setA0B != null) {
            z = setA0B.contains("address-line1");
        }
        BTK btk = c48213Mw2.A0K;
        boolean zIsEmpty = ((List) btk.A01).isEmpty();
        if (!zIsEmpty) {
            z2 = C100314mH.A08((List) btk.A01);
        }
        ContactEntryModel contactEntryModel = (ContactEntryModel) AbstractC12100Xa.A0a((List) btk.A02, 0);
        boolean z3 = contactEntryModel == null || (contactValuesModel = contactEntryModel.A00) == null || (str = contactValuesModel.A07) == null || str.length() == 0;
        return (List) ((z && ((zIsEmpty && !z3 && AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0A)) || (z2 && !z3 && AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0B)))) ? btk.A02 : btk.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A03(NG9 ng9, Integer num, List list) {
        boolean z;
        C18P.A1I(num, list);
        C48213Mw2 c48213Mw2 = ng9.A07;
        String strA02 = NQJ.A02(c48213Mw2, num);
        if (strA02 == null) {
            return C17700kr.A00;
        }
        String strA04 = NQJ.A04(strA02);
        ContactValuesModel contactValuesModel = c48213Mw2.A02.A00;
        Object obj = contactValuesModel != null ? AbstractC100254m8.A06(contactValuesModel).get(strA04) : null;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            ContactValuesModel contactValuesModel2 = ((ContactEntryModel) obj2).A00;
            C24750yX.A0G(contactValuesModel2, 0);
            if (AbstractC100254m8.A06(contactValuesModel2).get(strA04) != null) {
                arrayListA0t.add(obj2);
            }
        }
        List listA00 = C50194OGc.A00(arrayListA0t, 6);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj3 : listA00) {
            if (hashSetA0x.add(AbstractC100254m8.A01(((ContactEntryModel) obj3).A00, ng9))) {
                arrayListA0t2.add(obj3);
            }
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ContactValuesModel contactValuesModel3 = ((ContactEntryModel) next).A00;
            C24750yX.A0G(contactValuesModel3, 0);
            boolean zA1S = AnonymousClass001.A1S(AbstractC100254m8.A06(contactValuesModel3).get(strA04));
            if (c48213Mw2.A08.A05) {
                z = AbstractC44813L6s.A1D(ng9.A0D);
            }
            boolean zA04 = AbstractC48726NNo.A04(ng9);
            boolean zAreEqual = C24750yX.areEqual(AbstractC100254m8.A06(contactValuesModel3).get(strA04), obj);
            if (zA1S && ((!z && !zA04) || !zAreEqual)) {
                arrayListA0t3.add(next);
            }
        }
        return arrayListA0t3;
    }

    public static final boolean A04(ContactEntryModel contactEntryModel, NG9 ng9) {
        List list = (List) ng9.A07.A0K.A01;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC100254m8.A0A(((ContactEntryModel) it.next()).A00, contactEntryModel.A00)) {
                    return true;
                }
            }
        }
        return false;
    }
}
