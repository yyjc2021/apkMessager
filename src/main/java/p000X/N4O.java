package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import com.fbpay.w3c.W3CCardDetail;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes9.dex */
public abstract class N4O {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x02de, code lost:
    
        r3.put(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x032f, code lost:
    
        r0 = p000X.AbstractC47622MlR.A00;
        r12 = r7.A00;
        r11 = p000X.C1DO.A0A;
        r2 = r12.AcC(r0, r11);
        r0 = p000X.C18N.A1V(r11, r12, 36323972941435964L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0342, code lost:
    
        if (r2 != false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0344, code lost:
    
        if (r0 == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0346, code lost:
    
        r0 = r25.A05;
        r1 = java.lang.String.valueOf(p000X.AbstractC99654l4.A05(r0.A00, r0.A09));
        r0 = "has_preselected_checkbox_for_passkey_creation";
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:189:0x0237. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x029e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C48389N2c A00(NG9 ng9, String str, String str2) {
        boolean zEquals;
        boolean zEquals2;
        String str3;
        Map map;
        boolean zEquals3;
        boolean zEquals4;
        boolean zEquals5;
        C24750yX.A0G(str, 1);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C99424kh c99424kh = ng9.A0D;
        String str4 = NQJ.A00(c48213Mw2, c99424kh).value;
        C46081Lpi c46081Lpi = c48213Mw2.A03;
        C48389N2c c48389N2cA00 = C48389N2c.A00(c46081Lpi.A03, str);
        c48389N2cA00.A06 = c48213Mw2.A02.A06;
        c48389N2cA00.A05 = c48213Mw2.A0O.A01;
        c48389N2cA00.A08 = AbstractC47057Mbb.A00(c48213Mw2.A03.A04);
        EnumC46581MGk enumC46581MGk = EnumC46581MGk.A0A;
        Integer num = C0RG.A01;
        c48389N2cA00.A03 = AbstractC47057Mbb.A00(NQJ.A0A(c48213Mw2, new BTP(enumC46581MGk, num)));
        c48389N2cA00.A04 = AbstractC47055MbZ.A00(c48213Mw2, c99424kh);
        c48389N2cA00.A0D = str4;
        c48389N2cA00.A0B = AbstractC47057Mbb.A00(NQJ.A0B(c48213Mw2, num));
        c48389N2cA00.A0H = AbstractC48418N4g.A01(c99424kh);
        C22571Anq c22571Anq = c48213Mw2.A0F;
        TreeSet treeSet = new TreeSet(AbstractC12100Xa.A0w(NQC.A03((List) c22571Anq.A00)));
        treeSet.removeAll(Mb7.A00());
        String strJoin = TextUtils.join(", ", treeSet);
        C24750yX.A0C(strJoin);
        c48389N2cA00.A09 = strJoin;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("is_bloks_screen", "false");
        if (C24750yX.areEqual(str4, "PAYMENT_AUTOFILL")) {
            mapA0w.put("has_name_on_payment_form", String.valueOf(AbstractC44814L6t.A1V(NQJ.A05(c48213Mw2), NMz.A07)));
            mapA0w.put("has_zip_code_on_payment_form", String.valueOf(NQJ.A05(c48213Mw2).contains("postal-code")));
        }
        String strA00 = XplatRemoteAsset.UNKNOWN;
        try {
            Context context = c48213Mw2.A0P;
            if (context != null) {
                strA00 = BlueDeviceInfoProvider.A00(context).A00();
            }
        } catch (Exception unused) {
        }
        mapA0w.put("family_device_id", strA00);
        int iHashCode = str.hashCode();
        String str5 = "PROMPTED_SAVE";
        switch (iHashCode) {
            case -1824420039:
                zEquals = str.equals("PROMPTED_SAVE");
                if (zEquals) {
                    mapA0w.put("meta_pay_account_payment_method_status", AbstractC44815L6u.A1W(c22571Anq) ? "credit_card_nux" : "credit_card_pux");
                    break;
                }
                break;
            case -1745715671:
                zEquals = str.equals("PROMPTED_ADD_NEW_CARD");
                if (zEquals) {
                }
                break;
            case -1099895954:
                if (str.equals("PROMPTED_AUTOFILL")) {
                }
                break;
            case -144590650:
                zEquals = str.equals("FIRST_FORM_INTERACTION");
                if (zEquals) {
                }
                break;
        }
        switch (iHashCode) {
            case -2017877686:
                zEquals2 = str.equals("ACCEPTED_AUTOFILL");
                if (zEquals2) {
                    mapA0w.put("DECLINED_AUTOFILL_COUNT", String.valueOf(c46081Lpi.A00));
                    mapA0w.put("cc_num_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A0Y));
                    mapA0w.put("cc_csc_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A1G));
                    mapA0w.put("cc_exp_month_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A0u));
                    mapA0w.put("cc_exp_year_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A15));
                    mapA0w.put("cc_exp_from_ml_regex_used", NQJ.A03(c48213Mw2, C0RG.A0j));
                    mapA0w.put("presented_end_of_session", String.valueOf(c46081Lpi.A07));
                    break;
                }
                break;
            case -1993895147:
                str5 = "ACCEPTED_SAVE";
                zEquals2 = str.equals(str5);
                if (zEquals2) {
                }
                break;
            case -1824420039:
                zEquals2 = str.equals(str5);
                if (zEquals2) {
                }
                break;
            case -1796214034:
                str5 = "DECLINED_SAVE";
                zEquals2 = str.equals(str5);
                if (zEquals2) {
                }
                break;
            case -1745715671:
                zEquals2 = str.equals("PROMPTED_ADD_NEW_CARD");
                if (zEquals2) {
                }
                break;
            case -1238602589:
                if (str.equals("DECLINED_AUTOFILL")) {
                }
                break;
            case -1099895954:
                zEquals2 = str.equals("PROMPTED_AUTOFILL");
                if (zEquals2) {
                }
                break;
            case 1458592990:
                str5 = "DECLINED_ADD_NEW_CARD";
                zEquals2 = str.equals(str5);
                if (zEquals2) {
                }
                break;
            case 2146756101:
                str5 = "ACCEPTED_ADD_NEW_CARD";
                zEquals2 = str.equals(str5);
                if (zEquals2) {
                }
                break;
        }
        switch (iHashCode) {
            case -1149808528:
                if (str.equals("NO_PROMPTED_AUTOFILL")) {
                    mapA0w.put("FIX_CONTACT_DATA_FETCH", String.valueOf(C18N.A1V(C1DO.A0A, c99424kh.A00, 36311727997259452L)));
                    map = c48213Mw2.A0A.A08;
                    mapA0w.putAll(map);
                    break;
                }
                break;
            case -642333381:
                str3 = "NO_PROMPTED_SAVE";
                if (str.equals(str3)) {
                    map = c48213Mw2.A09.A02;
                    mapA0w.putAll(map);
                    break;
                }
                break;
            case -398818369:
                str3 = "AUTOFILL_ALL_NAVIGATION";
                if (str.equals(str3)) {
                }
                break;
            case 1256485686:
                str3 = "AUTOFILL_IAB_CLOSE";
                if (str.equals(str3)) {
                }
                break;
            case 1268169524:
                str3 = "AUTOFILL_IAB_PAUSE";
                if (str.equals(str3)) {
                }
                break;
        }
        List<W3CCardDetail> list = (List) c22571Anq.A00;
        C24750yX.A0G(list, 0);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        for (W3CCardDetail w3CCardDetail : list) {
            String str6 = w3CCardDetail.A00.A0B;
            if (str6 != null && str6.length() != 0) {
                linkedHashMapA10.put(str6, NQC.A01(w3CCardDetail));
            }
        }
        if (str.equals("NO_PROMPTED_AUTOFILL") || str.equals("PROMPTED_AUTOFILL")) {
            try {
                mapA0w.put("saved_credentials_availability", new Gson().A09(linkedHashMapA10, new MEB().type));
            } catch (Exception e) {
                NHD.A02(ng9.A0N, AnonymousClass001.A0Z(e, "unable to log saved credentials availability:\n ", AnonymousClass001.A0k()));
            }
        }
        switch (iHashCode) {
            case -2017877686:
                zEquals5 = str.equals("ACCEPTED_AUTOFILL");
                if (zEquals5) {
                    zEquals4 = str.equals("ACCEPTED_AUTOFILL");
                    if (zEquals4 && AbstractC44811L6q.A1W(c99424kh, AbstractC47622MlR.A01)) {
                        C48688NKo c48688NKo = c48213Mw2.A06.A00;
                        C24750yX.A0G(c48688NKo, 0);
                        mapA0w.putAll(AbstractC165637oT.A0w("bio_type", C48688NKo.A00(c48688NKo), C18N.A17("bio_permission", C48688NKo.A01(c48688NKo))));
                        break;
                    }
                }
                break;
            case -1238602589:
                zEquals5 = str.equals("DECLINED_AUTOFILL");
                if (zEquals5) {
                }
                break;
            case -1099895954:
                zEquals3 = str.equals("PROMPTED_AUTOFILL");
                if (zEquals3) {
                    zEquals4 = str.equals("PROMPTED_AUTOFILL");
                    if (zEquals4) {
                        List list2 = (List) c22571Anq.A00;
                        C24750yX.A0G(list2, 0);
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else {
                                Object next = it.next();
                                if (C18O.A1Y(((W3CCardDetail) next).A01, true)) {
                                    if (next != null) {
                                        if (c99424kh.A01(false)) {
                                            C99454kk c99454kk = ng9.A05;
                                            String strValueOf = String.valueOf(AbstractC99654l4.A05(c99454kk.A00, c99454kk.A09));
                                            String str7 = "HAS_PASSKEY_CONTENT";
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (AbstractC44811L6q.A1W(c99424kh, AbstractC99644l3.A0G)) {
                        C46082Lpj c46082Lpj = c48213Mw2.A05;
                        mapA0w.put("is_payment_autofill_pux_personalization_flag_available", String.valueOf(c46082Lpj.A05.A00));
                        mapA0w.put("payment_autofill_pux_personalization_flag", String.valueOf(c46082Lpj.A05.A01));
                    }
                    if (zEquals4) {
                        C48688NKo c48688NKo2 = c48213Mw2.A06.A00;
                        C24750yX.A0G(c48688NKo2, 0);
                        mapA0w.putAll(AbstractC165637oT.A0w("bio_type", C48688NKo.A00(c48688NKo2), C18N.A17("bio_permission", C48688NKo.A01(c48688NKo2))));
                        break;
                    }
                }
                break;
            case -144590650:
                zEquals3 = str.equals("FIRST_FORM_INTERACTION");
                if (zEquals3) {
                }
                break;
        }
        LinkedHashMap linkedHashMapA00 = AbstractC47060Mbe.A00(c48213Mw2);
        if (linkedHashMapA00 != null) {
            AbstractC93744aC.A1M(linkedHashMapA00, "suppress_strategy", mapA0w);
        }
        c48389N2cA00.A0G = mapA0w;
        c48389N2cA00.A0F = AbstractC44815L6u.A1W(c22571Anq) ? "credit_card_nux" : "credit_card_pux";
        C46082Lpj c46082Lpj2 = c48213Mw2.A05;
        MHL mhl = c46082Lpj2.A02;
        MHL mhl2 = MHL.A03;
        c48389N2cA00.A0I = C18O.A1W(mhl, mhl2);
        c48389N2cA00.A0J = c46082Lpj2.A04 == mhl2;
        c48389N2cA00.A02 = c46081Lpi.A02;
        c48389N2cA00.A02("has_ads_context", String.valueOf(c46081Lpi.A05));
        if (str2 != null) {
            c48389N2cA00.A0D = str2;
        }
        return c48389N2cA00;
    }

    public static final void A01(EnumC99524kr enumC99524kr, NG9 ng9, Integer num, String str) {
        boolean zA1Y = AbstractC22357AkI.A1Y(num);
        if (AbstractC18130li.A0V(str, "SHOW_", zA1Y) && AbstractC18130li.A0V(str, "_DIALOG", zA1Y)) {
            String strA0Z = AbstractC18130li.A0V(str, "OPT_IN", zA1Y) ? "SUPPRESSED_SAVE" : AbstractC10760Rg.A0Z("SUPPRESSED_", AbstractC18140lj.A0Y(AbstractC18140lj.A0Y(str, "SHOW_", ""), "_DIALOG", ""));
            Map mapA0x = C18O.A0x("suppress_strategy_type", AbstractC22351AkC.A00(409));
            C48389N2c c48389N2cA00 = A00(ng9, strA0Z, null);
            c48389N2cA00.A0A = enumC99524kr.value;
            Map mapA0w = c48389N2cA00.A0G;
            if (mapA0w == null) {
                mapA0w = AnonymousClass001.A0w();
                c48389N2cA00.A0G = mapA0w;
            }
            mapA0w.putAll(mapA0x);
            AbstractC48422N4k.A00(ng9, c48389N2cA00);
        }
    }
}
