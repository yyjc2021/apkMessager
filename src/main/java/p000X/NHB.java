package p000X;

import android.content.Context;
import android.util.Pair;
import android.view.ViewStructure;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import kotlin.enums.EnumEntries;

/* loaded from: classes9.dex */
public abstract class NHB {
    public static final void A00(LJ5 lj5, NG9 ng9) {
        LinkedHashMap linkedHashMapA10;
        int length;
        C46103LqF c46103LqF = ng9.A07.A04;
        C99424kh c99424kh = ng9.A0D;
        Set set = NNt.A00;
        C24750yX.A0G(c99424kh, 1);
        if (lj5 == null) {
            linkedHashMapA10 = null;
        } else {
            linkedHashMapA10 = C18N.A10();
            boolean z = false;
            for (LJ5 lj52 : Collections.unmodifiableList(lj5.A0A)) {
                AutofillValue autofillValue = lj52.A04;
                String strA00 = AbstractC48504N7v.A00(lj52, c99424kh, NMz.A0E, null);
                if (lj52.A00 > 0) {
                    int i = lj52.A01;
                    boolean z2 = false;
                    boolean z3 = false;
                    int length2 = 0;
                    String str = strA00 != null ? strA00 : null;
                    ViewStructure.HtmlInfo htmlInfo = lj52.A03;
                    if (htmlInfo != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        List<Pair<String, String>> attributes = htmlInfo.getAttributes();
                        if (attributes != null) {
                            for (Pair<String, String> pair : attributes) {
                                mapA0w.put(pair.first, pair.second);
                            }
                        }
                        if (!mapA0w.isEmpty()) {
                            String[] strArr = lj52.A09;
                            String str2 = (strArr == null || (length = strArr.length) <= 0) ? null : (String) AbstractC16250gj.A1H(Arrays.copyOf(strArr, length)).stream().collect(Collectors.joining(" "));
                            CharSequence charSequence = lj52.A05;
                            String string = charSequence != null ? charSequence.toString() : null;
                            String strA17 = AbstractC93734aB.A17("label", mapA0w);
                            String strA172 = AbstractC93734aB.A17("type", mapA0w);
                            String strA173 = AbstractC93734aB.A17("id", mapA0w);
                            String strA174 = AbstractC93734aB.A17("name", mapA0w);
                            String strA175 = AbstractC93734aB.A17("ua-autofill-hints", mapA0w);
                            String str3 = (strA175 == null || strA175.length() == 0) ? "Failed" : "Succeeded";
                            AutofillValue autofillValue2 = lj52.A04;
                            if (autofillValue2 != null && autofillValue2.isText()) {
                                CharSequence textValue = autofillValue2.getTextValue();
                                C24750yX.A0C(textValue);
                                if (textValue.length() != 0) {
                                    int length3 = textValue.length();
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= length3) {
                                            z2 = true;
                                            break;
                                        } else if (!Character.isDigit(textValue.charAt(i2)) && textValue.charAt(i2) != ' ') {
                                            break;
                                        } else {
                                            i2++;
                                        }
                                    }
                                    length2 = textValue.length();
                                }
                                if (AbstractC47412Mhh.A00(AbstractC44812L6r.A15(textValue.toString(), " "))) {
                                    z3 = true;
                                }
                            }
                            N16 n16 = new N16();
                            n16.A04 = str2;
                            n16.A09 = string;
                            n16.A03 = str3;
                            n16.A07 = strA172;
                            n16.A05 = strA173;
                            n16.A06 = strA174;
                            n16.A01 = strA175;
                            n16.A08 = strA17;
                            n16.A0C = z3;
                            n16.A00 = length2;
                            n16.A0A = z2;
                            n16.A0B = z3;
                            n16.A02 = str;
                            linkedHashMapA10.putIfAbsent(Integer.valueOf(i), n16);
                        }
                    }
                    if (autofillValue != null && autofillValue.isText() && AbstractC47412Mhh.A00(AbstractC18140lj.A0Y(autofillValue.getTextValue().toString(), " ", ""))) {
                        z = true;
                    }
                }
            }
            if (!z || linkedHashMapA10.isEmpty()) {
                linkedHashMapA10 = null;
            }
        }
        c46103LqF.A07 = linkedHashMapA10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0317  */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v13, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(LJ5 lj5, NG9 ng9, BTP btp, boolean z) {
        Integer num;
        int iIntValue;
        boolean zA02;
        boolean zEquals;
        boolean zA1W;
        Set set;
        ?? A0t;
        int length;
        Set set2 = NMz.A04;
        C99424kh c99424kh = ng9.A0D;
        LinkedHashMap linkedHashMapA03 = NNt.A03(lj5, c99424kh, set2);
        Set set3 = NMz.A0C;
        LinkedHashMap linkedHashMapA05 = C05A.A05(NNt.A03(lj5, c99424kh, set3), linkedHashMapA03);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C24750yX.A0G(c48213Mw2, 0);
        c48213Mw2.A0J.A00 = linkedHashMapA05;
        boolean zA07 = (linkedHashMapA05.containsKey("cc-number") && (linkedHashMapA05.containsKey("cc-exp") || (linkedHashMapA05.containsKey("cc-exp-month") && linkedHashMapA05.containsKey("cc-exp-year"))) && linkedHashMapA05.containsKey("cc-csc")) ? NQ7.A07(NQ7.A01(null, AbstractC44811L6q.A0g("cc-number", linkedHashMapA05), AbstractC44811L6q.A0g("cc-csc", linkedHashMapA05), AbstractC44811L6q.A0g("cc-exp", linkedHashMapA05), AbstractC44811L6q.A0g("cc-exp-month", linkedHashMapA05), AbstractC44811L6q.A0g("cc-exp-year", linkedHashMapA05))) : false;
        C24750yX.A0G(c99424kh, 0);
        C46104LqI c46104LqI = (C46104LqI) c48213Mw2.A0J.A01;
        if (c46104LqI != null && c46104LqI.A00.size() < 100) {
            Map map = c48213Mw2.A02.A09;
            C24750yX.A0G(map, 1);
            EnumEntries<MFY> enumEntries = MFY.A00;
            ArrayList arrayListA1R = AnonymousClass177.A1R(enumEntries);
            for (MFY mfy : enumEntries) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (linkedHashMapA05.isEmpty()) {
                    A0t = C17700kr.A00;
                } else {
                    int iOrdinal = mfy.ordinal();
                    if (iOrdinal == 2) {
                        set = NMz.A0E;
                    } else if (iOrdinal == 1) {
                        set = AbstractC44811L6q.A1V(c99424kh) ? NMz.A0A : NMz.A06;
                    } else {
                        if (iOrdinal != 0) {
                            throw C18N.A16();
                        }
                        set = set3;
                    }
                    A0t = AnonymousClass001.A0t();
                    for (Object obj : set) {
                        String strA0c = AnonymousClass001.A0c(obj, map);
                        String strA17 = AbstractC93734aB.A17(obj, linkedHashMapA05);
                        if (strA17 != null && strA17.length() != 0 && (strA0c == null || (length = strA0c.length()) == 0 || (length > 0 && !strA0c.equals(strA17)))) {
                            A0t.add(obj);
                        }
                    }
                }
                arrayListA1R.add(new BT2(mfy, (List) A0t, jCurrentTimeMillis));
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : arrayListA1R) {
                if (((List) ((BT2) obj2).A02).size() >= 2) {
                    arrayListA0t.add(obj2);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0t);
                arrayListA0v.addAll(c46104LqI.A00);
                c48213Mw2.A0J.A01 = new C46104LqI(arrayListA0v, zA07);
            }
        }
        c48213Mw2.A02.A01 = new BSQ(AbstractC44811L6q.A0g("cc-number", linkedHashMapA03), AbstractC44811L6q.A0g("cc-csc", linkedHashMapA03), AbstractC44811L6q.A0g("cc-exp-month", linkedHashMapA03), AbstractC44811L6q.A0g("cc-exp-year", linkedHashMapA03), AbstractC44811L6q.A0g("cc-exp", linkedHashMapA03), 0);
        c48213Mw2.A02.A02 = new BSQ(AbstractC44811L6q.A0g("cc-number", linkedHashMapA03), AbstractC44811L6q.A0g("ml-cc-csc", linkedHashMapA03), AbstractC44811L6q.A0g("ml-cc-exp-month", linkedHashMapA03), AbstractC44811L6q.A0g("ml-cc-exp-year", linkedHashMapA03), AbstractC44811L6q.A0g("ml-cc-exp", linkedHashMapA03), 0);
        c48213Mw2.A02.A03 = new BSQ(AbstractC44811L6q.A0g("raw-cc-number", linkedHashMapA03), AbstractC44811L6q.A0g("raw-cc-csc", linkedHashMapA03), AbstractC44811L6q.A0g("raw-cc-exp-month", linkedHashMapA03), AbstractC44811L6q.A0g("raw-cc-exp-year", linkedHashMapA03), AbstractC44811L6q.A0g("raw-cc-exp", linkedHashMapA03), 0);
        c48213Mw2.A02.A00 = AbstractC100254m8.A03(AbstractC100254m8.A07(c99424kh, linkedHashMapA03));
        C46100LqB c46100LqB = c48213Mw2.A02;
        String str = c46100LqB.A06;
        String str2 = c46100LqB.A07;
        BSQ bsq = c46100LqB.A01;
        BSQ bsq2 = c46100LqB.A03;
        BSQ bsq3 = c46100LqB.A02;
        ContactValuesModel contactValuesModel = c46100LqB.A00;
        Map map2 = c46100LqB.A09;
        Long l = c46100LqB.A04;
        Long l2 = c46100LqB.A05;
        Map map3 = c46100LqB.A08;
        boolean z2 = c46100LqB.A0A;
        C18O.A1O(str, 0, map2);
        C24750yX.A0G(map3, 9);
        C46100LqB c46100LqB2 = new C46100LqB();
        c46100LqB2.A06 = str;
        c46100LqB2.A07 = str2;
        c46100LqB2.A01 = bsq;
        c46100LqB2.A03 = bsq2;
        c46100LqB2.A02 = bsq3;
        c46100LqB2.A00 = contactValuesModel;
        c46100LqB2.A09 = map2;
        c46100LqB2.A04 = l;
        c46100LqB2.A05 = l2;
        c46100LqB2.A08 = map3;
        c46100LqB2.A0A = z2;
        c48213Mw2.A01 = c46100LqB2;
        C46100LqB c46100LqB3 = c48213Mw2.A02;
        c46100LqB3.A09 = C05A.A05(c46100LqB3.A09, linkedHashMapA05);
        C24750yX.A0G(btp, 1);
        switch (((EnumC46581MGk) btp.A01).ordinal()) {
            case 0:
            case 1:
                num = null;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                num = C0RG.A01;
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                num = C0RG.A00;
                break;
            default:
                throw C18N.A16();
        }
        String strA0v = C18N.A0v(ng9.A0D.A00, 36874677958803879L);
        C24750yX.A0F(strA0v);
        Integer num2 = C0RG.A00;
        if (!C24750yX.areEqual(strA0v, AbstractC48415N4c.A00(num2)) || A02(ng9.A07)) {
            if (num == null || (iIntValue = num.intValue()) == -1) {
                NHD.A02(ng9.A0N, "action type is null while trying to suppress system autofill");
            } else {
                if (iIntValue == 1) {
                    zA02 = A02(ng9.A07);
                } else {
                    if (iIntValue != 0) {
                        throw C18N.A16();
                    }
                    C99424kh c99424kh2 = ng9.A0D;
                    String strA0v2 = C18N.A0v(c99424kh2.A00, 36874677958803879L);
                    C24750yX.A0F(strA0v2);
                    if (!C24750yX.areEqual(strA0v2, AbstractC48415N4c.A00(num2))) {
                        if (C24750yX.areEqual(strA0v2, AbstractC48415N4c.A00(C0RG.A01)) || C24750yX.areEqual(strA0v2, AbstractC48415N4c.A00(C0RG.A0N))) {
                            Set setA0A = NQJ.A0A(ng9.A07, btp);
                            if (setA0A != null && !setA0A.isEmpty()) {
                                zEquals = setA0A.equals(C18N.A13("email"));
                            }
                        } else {
                            if (C24750yX.areEqual(strA0v2, AbstractC48415N4c.A00(C0RG.A0C))) {
                                zEquals = ng9.A07.A02.A0A;
                            }
                            C48213Mw2 c48213Mw22 = ng9.A07;
                            C46082Lpj c46082Lpj = c48213Mw22.A05;
                            MHL mhl = c46082Lpj.A02;
                            MHL mhl2 = MHL.A04;
                            zA1W = C18O.A1W(mhl, mhl2);
                            boolean zA1W2 = C18O.A1W(c46082Lpj.A04, mhl2);
                            boolean zIsEmpty = ((List) c48213Mw22.A0K.A01).isEmpty();
                            boolean zA0A = NQC.A0A(c48213Mw22, c99424kh2);
                            if (zA1W) {
                                zA02 = zIsEmpty ? false : true;
                                if (!zA1W2) {
                                    boolean z3 = zA0A;
                                    int iOrdinal2 = NQJ.A00(c48213Mw22, c99424kh2).ordinal();
                                    if (iOrdinal2 != 0) {
                                        if (iOrdinal2 == 1) {
                                            zA02 = z3;
                                        } else if (iOrdinal2 == 3 && (zA02 || z3)) {
                                        }
                                    }
                                }
                            }
                        }
                        if (!zEquals) {
                            C48213Mw2 c48213Mw222 = ng9.A07;
                            C46082Lpj c46082Lpj2 = c48213Mw222.A05;
                            MHL mhl3 = c46082Lpj2.A02;
                            MHL mhl22 = MHL.A04;
                            zA1W = C18O.A1W(mhl3, mhl22);
                            boolean zA1W22 = C18O.A1W(c46082Lpj2.A04, mhl22);
                            boolean zIsEmpty2 = ((List) c48213Mw222.A0K.A01).isEmpty();
                            boolean zA0A2 = NQC.A0A(c48213Mw222, c99424kh2);
                            if (zA1W) {
                            }
                        }
                    }
                }
                if (zA02) {
                }
            }
            Context context = ng9.A00;
            C24750yX.A0G(context, 0);
            ((AutofillManager) context.getSystemService(AutofillManager.class)).cancel();
        }
        if (z) {
            linkedHashMapA03.get("cc-number");
        }
    }

    public static final boolean A02(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        Map map = c48213Mw2.A02.A09;
        CharSequence charSequence = (CharSequence) map.get("raw-cc-number");
        if (charSequence != null && charSequence.length() != 0) {
            return true;
        }
        CharSequence charSequence2 = (CharSequence) map.get("cc-number");
        return (charSequence2 == null || charSequence2.length() == 0) ? false : true;
    }
}
