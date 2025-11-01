package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.NNz */
/* loaded from: classes9.dex */
public final class C48730NNz {
    public static int A00;
    public static Integer A01;
    public static String A02;
    public static String A03;
    public static String A04;
    public static String A05;
    public static HashMap A06;
    public static LinkedList A07;
    public static final C48730NNz A08 = new C48730NNz();

    public static final String A00(Integer num, String str, String str2, String str3, HashMap map, LinkedList linkedList, int i) {
        String str4;
        String str5;
        C2L6 c2l6;
        CharSequence charSequence;
        C2L6 c2l6A0w;
        String str6;
        C24750yX.A0G(num, 6);
        if (num == C0RG.A00 && (linkedList == null || map == null)) {
            return null;
        }
        C48730NNz c48730NNz = A08;
        A05 = str;
        A04 = str2;
        A03 = str3;
        A00 = i;
        A07 = linkedList;
        A06 = map;
        A01 = num;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w2.A0r("object", "page");
        C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(c38941mF);
        C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w3.A0r("id", A04);
        c2l6A0w3.A0n("time", A00);
        C77173i9 c77173i9A0W2 = AbstractC44810L6p.A0W(c38941mF);
        C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
        C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w5.A0r("id", A05);
        C2L6 c2l6A0w6 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w6.A0r("id", A04);
        c2l6A0w4.A0i(c2l6A0w5, "sender");
        c2l6A0w4.A0i(c2l6A0w6, "recipient");
        Integer num2 = A01;
        if (num2 != null) {
            switch (num2.intValue()) {
                case 1:
                case 2:
                    str4 = "user_action";
                    break;
                default:
                    str4 = "direct_send";
                    break;
            }
        } else {
            str4 = null;
        }
        if (num2 == C0RG.A01 || num2 == C0RG.A0C) {
            C2L6 c2l6A0w7 = AbstractC93734aB.A0w(c38941mF);
            Integer num3 = A01;
            if (num3 != null) {
                switch (num3.intValue()) {
                    case 1:
                        str5 = "open_secure_form";
                        break;
                    case 2:
                        str5 = "close_secure_form";
                        break;
                    default:
                        str5 = "direct_send";
                        break;
                }
            } else {
                str5 = null;
            }
            c2l6A0w7.A0r("type", str5);
            c2l6 = c2l6A0w7;
        } else {
            C2L6 c2l6A0w8 = AbstractC93734aB.A0w(c38941mF);
            c2l6A0w8.A0r("id", A03);
            String str7 = A02;
            if (str7 == null || str7.length() == 0) {
                c2l6A0w8.A0r("type", "personal_info");
                C77173i9 c77173i9A0W3 = AbstractC44810L6p.A0W(c38941mF);
                LinkedList linkedList2 = A07;
                C24750yX.A0F(linkedList2);
                int size = linkedList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    C2L6 c2l6A0w9 = AbstractC93734aB.A0w(c38941mF);
                    c2l6A0w9.A0n("screen_id", i2);
                    LinkedList linkedList3 = A07;
                    C24750yX.A0F(linkedList3);
                    Object obj = linkedList3.get(i2);
                    C24750yX.A0C(obj);
                    C77173i9 c77173i9A0W4 = AbstractC44810L6p.A0W(c38941mF);
                    Iterator itA0z = C18N.A0z((AbstractCollection) obj);
                    while (itA0z.hasNext()) {
                        String str8 = (String) C18N.A0o(itA0z);
                        HashMap map2 = A06;
                        C24750yX.A0F(map2);
                        AbstractMap abstractMap = (AbstractMap) map2.get(str8);
                        C2L6 c2l6A0w10 = AbstractC93734aB.A0w(c38941mF);
                        if (abstractMap != null && (charSequence = (CharSequence) abstractMap.get("type")) != null && charSequence.length() != 0) {
                            if (AbstractC18140lj.A0a((CharSequence) abstractMap.get("type"), "text")) {
                                c2l6A0w10.A0r(str8, AbstractC93734aB.A17("text", abstractMap));
                            } else {
                                if (AbstractC18140lj.A0a((CharSequence) abstractMap.get("type"), "payment_card")) {
                                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                    A02(c2l6A0w, "name", abstractMap);
                                    A02(c2l6A0w, "number", abstractMap);
                                    A02(c2l6A0w, "expiration", abstractMap);
                                    str6 = "cvv";
                                } else if (AbstractC18140lj.A0a((CharSequence) abstractMap.get("type"), "address")) {
                                    c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                    A02(c2l6A0w, "name", abstractMap);
                                    A02(c2l6A0w, "line_1", abstractMap);
                                    A02(c2l6A0w, "line_2", abstractMap);
                                    A02(c2l6A0w, ServerW3CShippingAddressConstants.CITY, abstractMap);
                                    str6 = "state";
                                }
                                A02(c2l6A0w, str6, abstractMap);
                                A02(c2l6A0w, "zipcode", abstractMap);
                                c2l6A0w10.A0i(c2l6A0w, str8);
                            }
                            c77173i9A0W4.A0h(c2l6A0w10);
                        }
                    }
                    c2l6A0w9.A0i(c77173i9A0W4, "questions");
                    c77173i9A0W3.A0h(c2l6A0w9);
                }
                c2l6A0w8.A0i(c77173i9A0W3, "personal_info");
                c2l6 = c2l6A0w8;
            } else {
                c2l6A0w8.A0r("type", "error");
                c2l6A0w8.A0r("error", A02);
                A02 = null;
                c2l6 = c2l6A0w8;
            }
        }
        c2l6A0w4.A0i(c2l6, str4);
        c77173i9A0W2.A0h(c2l6A0w4);
        c2l6A0w3.A0i(c77173i9A0W2, "messaging");
        c77173i9A0W.A0h(c2l6A0w3);
        c2l6A0w2.A0i(c77173i9A0W, "entry");
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA0P = c2l6A0w2.A0P();
        while (itA0P.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0P);
            AbstractC38141kx abstractC38141kxA0G = c2l6A0w2.A0G(strA0h);
            C24750yX.A0F(strA0h);
            sbA0k.append(c48730NNz.A01(strA0h, abstractC38141kxA0G));
        }
        String string = sbA0k.toString();
        if (string == null || string.length() == 0) {
            return null;
        }
        return sbA0k.substring(0, AbstractC22358AkJ.A06(sbA0k.toString()) - 1);
    }

    private final String A01(String str, Object obj) {
        int length;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (obj instanceof C2L6) {
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) obj;
            Iterator itA0P = abstractC38141kx.A0P();
            while (itA0P.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0P);
                sbA0k.append(A01(AbstractC10760Rg.A0c(str, strA0h, '[', ']'), abstractC38141kx.A0G(strA0h)));
            }
        } else {
            if (obj instanceof C77173i9) {
                C77173i9 c77173i9 = (C77173i9) obj;
                int size = c77173i9._children.size();
                for (int i = 0; i < size; i++) {
                    StringBuilder sbA0n = AnonymousClass001.A0n(str);
                    sbA0n.append('[');
                    sbA0n.append(i);
                    sbA0k.append(A01(AnonymousClass001.A0g(sbA0n, ']'), c77173i9.A0E(i)));
                }
            } else {
                String strValueOf = String.valueOf(obj);
                if (strValueOf != null && (length = strValueOf.length()) >= 2 && C24750yX.A0W("\"", 1, strValueOf) && AbstractC44810L6p.A1a("\"", strValueOf)) {
                    strValueOf = C24750yX.A05(strValueOf, 1, length - 1);
                }
                sbA0k = AnonymousClass001.A0o(AbstractC10760Rg.A0c(str, strValueOf, '=', '&'));
            }
        }
        return C24750yX.A03(sbA0k);
    }

    public static void A02(C2L6 c2l6, String str, AbstractMap abstractMap) {
        c2l6.A0r(str, (String) abstractMap.get(str));
    }
}
