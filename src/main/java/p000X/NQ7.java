package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class NQ7 {
    public static final CardDetails A00(ContactValuesModel contactValuesModel, BSQ bsq) {
        return A01(contactValuesModel, bsq.A00, bsq.A01, bsq.A02, bsq.A03, bsq.A04);
    }

    public static final CardDetails A01(ContactValuesModel contactValuesModel, String str, String str2, String str3, String str4, String str5) {
        String string;
        NE6 ne6 = new NE6();
        if (str != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                AbstractC22364AkP.A19(str, sbA0k, i);
            }
            string = sbA0k.toString();
            if (string != null) {
                if (string.length() > 4) {
                    ne6.A0D = AbstractC93734aB.A18(str, length - 4);
                }
                String str6 = NMg.A02(string).mPaymentCardType.association;
                C24750yX.A0C(str6);
                ne6.A07 = str6;
            }
        } else {
            string = null;
        }
        if (str3 != null && str3.length() != 0) {
            C03R c03rA01 = AbstractC48417N4f.A01(str3);
            if (c03rA01 != null) {
                ne6.A04 = (Integer) c03rA01.first;
                ne6.A05 = (Integer) c03rA01.second;
            }
        } else if (str4 != null && str4.length() != 0 && str5 != null && str5.length() != 0) {
            ne6.A04 = ECG.A0n(str4);
            ne6.A05 = AbstractC48417N4f.A00(ECG.A0n(str5));
        }
        ne6.A0A = string;
        ne6.A0C = str2 != null ? AbstractC93744aC.A0r(str2) : null;
        if (contactValuesModel != null) {
            ne6.A00 = AbstractC100254m8.A04(contactValuesModel);
        }
        return new CardDetails(ne6);
    }

    public static final CardDetails A02(NG9 ng9, CardDetails cardDetails) {
        Integer numA00;
        C03R c03rA01;
        C24750yX.A0G(cardDetails, 1);
        NE6 ne6 = new NE6();
        BSQ bsq = ng9.A07.A02.A02;
        if (bsq != null) {
            String strA0o = bsq.A01;
            if (strA0o != null) {
                int iA03 = AbstractC44810L6p.A03(strA0o, 1);
                int i = 0;
                boolean z = false;
                while (i <= iA03) {
                    int i2 = iA03;
                    if (!z) {
                        i2 = i;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(strA0o, i2);
                    if (z) {
                        if (!zA1K) {
                            break;
                        }
                        iA03--;
                    } else if (zA1K) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                strA0o = AbstractC93754aD.A0o(iA03, i, strA0o);
            }
            ne6.A0C = strA0o;
            String str = bsq.A02;
            if (str == null || str.length() == 0 || (c03rA01 = AbstractC48417N4f.A01(str)) == null) {
                String str2 = bsq.A03;
                Integer numValueOf = null;
                if (str2 != null) {
                    try {
                        numValueOf = Integer.valueOf(Integer.parseInt(str2));
                    } catch (NumberFormatException unused) {
                    }
                }
                ne6.A04 = numValueOf;
                String str3 = bsq.A04;
                Integer numValueOf2 = null;
                if (str3 != null) {
                    try {
                        numValueOf2 = Integer.valueOf(Integer.parseInt(str3));
                    } catch (NumberFormatException unused2) {
                    }
                }
                numA00 = AbstractC48417N4f.A00(numValueOf2);
            } else {
                ne6.A04 = (Integer) c03rA01.first;
                numA00 = (Integer) c03rA01.second;
            }
            ne6.A05 = numA00;
        }
        CardDetails cardDetails2 = new CardDetails(ne6);
        Integer num = cardDetails.A04;
        Integer num2 = cardDetails.A05;
        String str4 = cardDetails.A0C;
        NE6 ne62 = new NE6(cardDetails);
        if (num == null) {
            num = cardDetails2.A04;
        }
        ne62.A04 = num;
        if (num2 == null) {
            num2 = cardDetails2.A05;
        }
        ne62.A05 = num2;
        if (str4 == null) {
            str4 = cardDetails2.A0C;
        }
        ne62.A0C = str4;
        return new CardDetails(ne62);
    }

    public static final CardDetails A03(CardDetails cardDetails, List list) {
        C24750yX.A0G(cardDetails, 1);
        Object obj = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            CardDetails cardDetails2 = (CardDetails) next;
            if (C24750yX.areEqual(cardDetails2.A0D, cardDetails.A0D) && C24750yX.areEqual(cardDetails2.A05, cardDetails.A05) && C24750yX.areEqual(cardDetails2.A04, cardDetails.A04)) {
                obj = next;
                break;
            }
        }
        return (CardDetails) obj;
    }

    public static final LinkedHashMap A04(CardDetails cardDetails) {
        String string;
        String strA0x;
        Integer num = cardDetails.A04;
        String strA0x2 = num != null ? C18N.A0x(Locale.US, "%02d", Arrays.copyOf(AnonymousClass001.A1Z(num.intValue() % 100), 1)) : null;
        Integer num2 = cardDetails.A05;
        String strA0b = null;
        if (num2 != null) {
            string = num2.toString();
            strA0x = C18N.A0x(Locale.US, "%02d", Arrays.copyOf(AnonymousClass001.A1Z(num2.intValue() % 100), 1));
        } else {
            string = null;
            strA0x = null;
        }
        if (strA0x2 != null && strA0x != null) {
            strA0b = AbstractC10760Rg.A0b(strA0x2, strA0x, '/');
        }
        Map mapA0D = C05A.A0D(C18N.A17("cc-number", cardDetails.A0A), C18N.A17("cc-csc", cardDetails.A0C), C18N.A17("cc-exp-month", strA0x2), C18N.A17("cc-exp-year", string), C18N.A17("cc-exp", strA0b));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(mapA0D);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (entryA13.getValue() != null) {
                AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
            }
        }
        return linkedHashMapA10;
    }

    public static final Map A05(CardDetails cardDetails) {
        Object objA0a;
        Object objA0a2;
        List listA0w;
        if (cardDetails == null) {
            return C05A.A0E();
        }
        String str = cardDetails.A08;
        if (str == null || (listA0w = C18O.A0w(str, " ", 0)) == null) {
            objA0a = null;
            objA0a2 = null;
        } else {
            objA0a = AbstractC12100Xa.A0a(listA0w, 0);
            objA0a2 = AbstractC12100Xa.A0a(listA0w, 1);
        }
        Address address = cardDetails.A00;
        Map mapA0D = C05A.A0D(C18N.A17("name", address != null ? address.A00 : null), C18N.A17("given-name", objA0a), C18N.A17("family-name", objA0a2), C18N.A17("address-line1", address != null ? address.A05 : null), C18N.A17("address-line2", address != null ? address.A06 : null), C18N.A17("address-level1", address != null ? address.A04 : null), C18N.A17("address-level2", address != null ? address.A01 : null), C18N.A17("country", address != null ? address.A02 : null), C18N.A17("postal-code", address != null ? address.A07 : null));
        LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(mapA0D);
        Iterator itA12 = AnonymousClass001.A12(mapA0D);
        while (itA12.hasNext()) {
            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA12);
            linkedHashMapA10.put(AbstractC10760Rg.A0Z("billing ", AnonymousClass001.A0j(entryA0z)), entryA0z.getValue());
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (entryA13.getValue() != null) {
                AbstractC93754aD.A1P(linkedHashMapA102, entryA13);
            }
        }
        return linkedHashMapA102;
    }

    public static final boolean A06(CardDetails cardDetails) {
        String str;
        String str2 = cardDetails.A0A;
        return (str2 == null || !AbstractC47412Mhh.A00(str2) || (str = cardDetails.A07) == null || str.length() == 0) ? false : true;
    }

    public static final boolean A07(CardDetails cardDetails) {
        Integer num;
        return A06(cardDetails) && A0A(cardDetails) && (num = cardDetails.A05) != null && num.intValue() >= 2000 && A08(cardDetails) && A09(cardDetails);
    }

    public static final boolean A08(CardDetails cardDetails) {
        String str = cardDetails.A0C;
        if (str == null) {
            return false;
        }
        int length = str.length();
        return length == 3 || length == 4;
    }

    public static final boolean A09(CardDetails cardDetails) {
        C24750yX.A0G(cardDetails, 0);
        Integer num = cardDetails.A04;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = cardDetails.A05;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                Calendar calendar = Calendar.getInstance();
                calendar.set(2, iIntValue - 1);
                calendar.set(1, iIntValue2);
                return !calendar.before(Calendar.getInstance());
            }
        }
        return false;
    }

    public static final boolean A0A(CardDetails cardDetails) {
        int iIntValue;
        Integer num = cardDetails.A04;
        return num != null && 1 <= (iIntValue = num.intValue()) && iIntValue < 13;
    }

    public static final boolean A0B(CardDetails cardDetails, String str) {
        boolean zA0Q = C24750yX.A0Q(0, cardDetails, str);
        if (AbstractC22352AkD.A0y("^\\d{3,4}$").A08(str) && Integer.parseInt(NEL.A00(cardDetails.A07).securityCodeLength) == str.length()) {
            return zA0Q;
        }
        return false;
    }

    public static final boolean A0C(CardDetails cardDetails, String str) {
        String str2;
        C24750yX.A0G(cardDetails, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            AbstractC22364AkP.A19(str, sbA0k, i);
        }
        String string = sbA0k.toString();
        if (!AbstractC47412Mhh.A00(string) || (str2 = cardDetails.A0D) == null || string.length() < 4) {
            return false;
        }
        return str2.equals(C0CQ.A03(string, 4));
    }
}
