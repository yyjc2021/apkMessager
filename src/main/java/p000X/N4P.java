package p000X;

import com.fbpay.w3c.CardDetails;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class N4P {
    /* JADX WARN: Removed duplicated region for block: B:235:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(NG9 ng9, BSQ bsq, CardDetails cardDetails, String str) {
        String strA00;
        String str2;
        String str3;
        Integer num;
        C46082Lpj c46082Lpj;
        C22571Anq c22571Anq;
        CardDetails cardDetailsA03;
        C46098Lq8 c46098Lq8;
        String strA03;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        C24750yX.A0G(cardDetails, 1);
        C48213Mw2 c48213Mw2 = ng9.A07;
        if (c48213Mw2.A02.A05 == null && (str.equals("PAGE_START") || str.equals("ALL_NAVIGATION"))) {
            return;
        }
        String str9 = bsq != null ? bsq.A00 : null;
        String str10 = cardDetails.A0A;
        if (str10 == null) {
            if (str9 == null) {
                strA00 = AbstractC47045MbP.A00(C0RG.A0H);
            } else if (str9.length() == 0) {
                strA00 = "FORM_INCOMPLETE_CC_NUMBER";
            }
            AbstractC47053MbX.A00(c48213Mw2, strA00, true);
            break;
        }
        if (!NQ7.A06(cardDetails)) {
            AbstractC47053MbX.A00(c48213Mw2, "INVALID_CC_NUMBER", true);
        }
        if (str10 != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int length = str10.length();
            for (int i = 0; i < length; i++) {
                AbstractC22364AkP.A19(str10, sbA0k, i);
            }
            String string = sbA0k.toString();
            if (string.length() == 15) {
                Iterator it = new C066307b(0, 9).iterator();
                while (it.hasNext()) {
                    if (AbstractC47412Mhh.A00(AbstractC10760Rg.A0V(string, AbstractC22352AkD.A03(it)))) {
                        strA00 = "ANDROID_MISSING_LAST_DIGIT_CARD_NUMBER";
                        AbstractC47053MbX.A00(c48213Mw2, strA00, true);
                        break;
                    }
                }
            }
        }
        String str11 = bsq != null ? bsq.A01 : null;
        String str12 = cardDetails.A0C;
        if (str12 == null) {
            str2 = str11 == null ? "UNDETECTED_CC_CSC" : "FORM_INCOMPLETE_CC_CSC";
            AbstractC47053MbX.A00(c48213Mw2, str2, true);
        } else {
            if (str12.length() != 0 || str11 == null) {
                if (!NQ7.A08(cardDetails)) {
                    str2 = "INVALID_CC_CSC";
                }
            }
            AbstractC47053MbX.A00(c48213Mw2, str2, true);
        }
        boolean z = false;
        boolean z2 = ((bsq != null ? bsq.A03 : null) == null && (bsq == null || bsq.A02 == null)) ? false : true;
        if (bsq != null && (bsq.A04 != null || bsq.A02 != null)) {
            z = true;
        }
        Integer num2 = cardDetails.A04;
        if (num2 == null && ((bsq == null || bsq.A03 == null) && cardDetails.A05 == null && (bsq == null || (bsq.A04 == null && bsq.A02 == null)))) {
            str3 = "UNDETECTED_CC_EXP";
        } else {
            if ((num2 != null || !z2) && (cardDetails.A05 != null || !z)) {
                if (!NQ7.A0A(cardDetails) || (num = cardDetails.A05) == null || num.intValue() < 2000 || !NQ7.A09(cardDetails)) {
                    str3 = "INVALID_CC_EXP";
                }
                if (bsq != null && (str8 = bsq.A03) != null && num2 == null) {
                    try {
                        if (new SimpleDateFormat("MMM", AbstractC47065Mbj.A00()).parse(str8) != null) {
                            AbstractC47053MbX.A00(c48213Mw2, "ANDROID_MISSING_SHORT_MONTH_HANDLING", true);
                        }
                    } catch (NullPointerException | ParseException unused) {
                    }
                }
                c46082Lpj = c48213Mw2.A05;
                int i2 = c46082Lpj.A01;
                if (c46082Lpj.A04 == MHL.A04) {
                    if (i2 != 1000) {
                        str7 = i2 < 1000 ? "USER_OPTED_OUT_FROM_DECLINES" : "USER_OPTED_OUT_FROM_BROWSER_SETTINGS";
                    }
                    AbstractC47053MbX.A00(c48213Mw2, str7, true);
                }
                c22571Anq = c48213Mw2.A0F;
                if (NQ7.A03(cardDetails, NQC.A07((List) c22571Anq.A00)) != null) {
                    AbstractC47053MbX.A00(c48213Mw2, "BOUND_CARD_EXIST", true);
                }
                if (NQ7.A03(cardDetails, NQC.A02((List) c22571Anq.A00)) != null) {
                    AbstractC47053MbX.A00(c48213Mw2, "UNBOUND_CARD_EXIST", true);
                }
                C99424kh c99424kh = ng9.A0D;
                C24750yX.A0G(c99424kh, 0);
                cardDetailsA03 = NQ7.A03(cardDetails, NQC.A05(c48213Mw2, c99424kh));
                if (cardDetailsA03 != null && (str6 = cardDetailsA03.A0B) != null && C24750yX.areEqual(c48213Mw2.A0N.A00, str6)) {
                    AbstractC47053MbX.A00(c48213Mw2, "ACCEPTED_ADS_BILLING_USAGE", true);
                }
                c46098Lq8 = c48213Mw2.A09;
                if (c46098Lq8.A04) {
                    AbstractC47053MbX.A00(c48213Mw2, "DECLINED_SAVE_ONCE", true);
                }
                A01(ng9, "NO_PROMPT_SAVE_REASONS_FOR_INTERNAL_SETTINGS", c46098Lq8.A02);
                strA03 = NQ1.A03(c48213Mw2.A0O.A01);
                if (str.equals("PAGE_START") || c46098Lq8.A02.isEmpty()) {
                    if (!str.equals("ALL_NAVIGATION")) {
                        str4 = "AUTOFILL_ALL_NAVIGATION_FORM_COMPLETE";
                        str5 = "AUTOFILL_ALL_NAVIGATION";
                    } else if (str.equals("IAB_CLOSE")) {
                        str4 = "AUTOFILL_IAB_CLOSE_FORM_COMPLETE";
                        str5 = "AUTOFILL_IAB_CLOSE";
                    } else {
                        if (!str.equals("IAB_PAUSE")) {
                            return;
                        }
                        str4 = "AUTOFILL_IAB_PAUSE_FORM_COMPLETE";
                        str5 = "AUTOFILL_IAB_PAUSE";
                    }
                    C48213Mw2 c48213Mw22 = ng9.A07;
                    c46098Lq8 = c48213Mw22.A09;
                    if (c46098Lq8.A02.isEmpty()) {
                        AbstractC47053MbX.A00(c48213Mw22, str4, false);
                    }
                    C48389N2c c48389N2cA00 = N4O.A00(ng9, str5, null);
                    c48389N2cA00.A08 = strA03;
                    AbstractC48422N4k.A00(ng9, c48389N2cA00);
                } else {
                    C46098Lq8 c46098Lq82 = ng9.A07.A09;
                    c46098Lq82.A02.isEmpty();
                    C48389N2c c48389N2cA002 = N4O.A00(ng9, "NO_PROMPTED_SAVE", null);
                    c48389N2cA002.A08 = strA03;
                    AbstractC48422N4k.A00(ng9, c48389N2cA002);
                    C08540Fu c08540FuA0E = C05A.A0E();
                    C24750yX.A0G(c08540FuA0E, 0);
                    c46098Lq82.A02 = c08540FuA0E;
                }
                C08540Fu c08540FuA0E2 = C05A.A0E();
                C24750yX.A0G(c08540FuA0E2, 0);
                c46098Lq8.A02 = c08540FuA0E2;
            }
            str3 = "FORM_INCOMPLETE_CC_EXP";
        }
        AbstractC47053MbX.A00(c48213Mw2, str3, true);
        if (bsq != null) {
            if (new SimpleDateFormat("MMM", AbstractC47065Mbj.A00()).parse(str8) != null) {
            }
        }
        c46082Lpj = c48213Mw2.A05;
        int i22 = c46082Lpj.A01;
        if (c46082Lpj.A04 == MHL.A04) {
        }
        c22571Anq = c48213Mw2.A0F;
        if (NQ7.A03(cardDetails, NQC.A07((List) c22571Anq.A00)) != null) {
        }
        if (NQ7.A03(cardDetails, NQC.A02((List) c22571Anq.A00)) != null) {
        }
        C99424kh c99424kh2 = ng9.A0D;
        C24750yX.A0G(c99424kh2, 0);
        cardDetailsA03 = NQ7.A03(cardDetails, NQC.A05(c48213Mw2, c99424kh2));
        if (cardDetailsA03 != null) {
            AbstractC47053MbX.A00(c48213Mw2, "ACCEPTED_ADS_BILLING_USAGE", true);
        }
        c46098Lq8 = c48213Mw2.A09;
        if (c46098Lq8.A04) {
        }
        A01(ng9, "NO_PROMPT_SAVE_REASONS_FOR_INTERNAL_SETTINGS", c46098Lq8.A02);
        strA03 = NQ1.A03(c48213Mw2.A0O.A01);
        if (str.equals("PAGE_START")) {
            if (!str.equals("ALL_NAVIGATION")) {
            }
            C48213Mw2 c48213Mw222 = ng9.A07;
            c46098Lq8 = c48213Mw222.A09;
            if (c46098Lq8.A02.isEmpty()) {
            }
            C48389N2c c48389N2cA003 = N4O.A00(ng9, str5, null);
            c48389N2cA003.A08 = strA03;
            AbstractC48422N4k.A00(ng9, c48389N2cA003);
        }
        C08540Fu c08540FuA0E22 = C05A.A0E();
        C24750yX.A0G(c08540FuA0E22, 0);
        c46098Lq8.A02 = c08540FuA0E22;
    }

    public static final void A01(NG9 ng9, String str, Map map) {
        C24750yX.A0G(map, 1);
        if (map.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m("user_action", str, map);
        NOT.A00().A07(ng9.A01, linkedHashMapA0m);
    }
}
