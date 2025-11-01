package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class N4V {
    public static final LinkedHashMap A00(Context context, C46101LqC c46101LqC, C48213Mw2 c48213Mw2, C99424kh c99424kh, BTK btk, String str, String str2) {
        String strA02;
        String str3;
        Set setA07;
        Set setA08;
        EnumC99524kr enumC99524kr;
        EnumC99524kr enumC99524kr2;
        EnumC99524kr enumC99524kr3;
        EnumC99524kr enumC99524kr4;
        boolean zA1a = AbstractC22361AkM.A1a(context, c48213Mw2, c99424kh);
        C24750yX.A0G(str2, 4);
        Map mapA0E = c46101LqC.A0A;
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        LinkedHashMap linkedHashMapA05 = C05A.A05(mapA0E, AbstractC93754aD.A0y("is_dark_mode", String.valueOf(JGK.A00(context)), C18N.A17("locale", AbstractC47065Mbj.A00().toString())));
        C03R[] c03rArr = new C03R[28];
        C03R c03rA17 = C18N.A17("action", "BrowserLiteIntent.IAB_AUTOFILL_INTERACTION");
        C03R c03rA172 = C18N.A17("user_action", str);
        C03R c03rA173 = C18N.A17("type", str2);
        C22571Anq c22571Anq = c48213Mw2.A0F;
        C03R c03rA174 = C18N.A17("payment_credential_ids", AbstractC47057Mbb.A00(NQC.A03((List) c22571Anq.A00)));
        C03R c03rA175 = C18N.A17("with_ads_disclosure", String.valueOf(c46101LqC.A0B));
        C03R c03rA176 = C18N.A17("form_completion_duration", String.valueOf(c46101LqC.A03));
        C03R c03rA177 = C18N.A17("event_times", String.valueOf(c46101LqC.A02));
        C03R c03rA178 = C18N.A17("time_spend", String.valueOf(c46101LqC.A01));
        C03R c03rA179 = C18N.A17("index", String.valueOf(c46101LqC.A00));
        C03R c03rA1710 = C18N.A17("enhanced_regex_new_fields_metadata", AbstractC44811L6q.A0j(linkedHashMapA05));
        C46082Lpj c46082Lpj = c48213Mw2.A05;
        MHL mhl = c46082Lpj.A04;
        MHL mhl2 = MHL.A03;
        C03R c03rA1711 = C18N.A17("is_payment_opt_in", String.valueOf(mhl == mhl2));
        C03R c03rA1712 = C18N.A17("is_contact_opt_in", String.valueOf(C18O.A1W(c46082Lpj.A02, mhl2)));
        C46081Lpi c46081Lpi = c48213Mw2.A03;
        C03R c03rA1713 = C18N.A17("ad_id", c46081Lpi.A02);
        String str4 = c46081Lpi.A03;
        C03R c03rA1714 = C18N.A17("iab_session_id", str4);
        C03R c03rA1715 = C18N.A17("iab_session_id", str4);
        C03R c03rA1716 = C18N.A17("iab_checkout_model_id", null);
        C03R c03rA1717 = C18N.A17("iab_navigation_id", null);
        if (btk == null || (enumC99524kr4 = (EnumC99524kr) btk.A01) == null || enumC99524kr4.ordinal() != 0) {
            strA02 = c48213Mw2.A04.A04;
        } else {
            int iA01 = AnonymousClass001.A01(btk.A00);
            if (iA01 == zA1a) {
                strA02 = c48213Mw2.A04.A03;
            } else {
                if (iA01 != 0) {
                    throw C18N.A16();
                }
                strA02 = NQJ.A02(c48213Mw2, (Integer) c48213Mw2.A08.A00.A00);
            }
        }
        C03R c03rA1718 = C18N.A17("selected_field_tag", strA02);
        C03R c03rA1719 = C18N.A17("current_url", c48213Mw2.A0O.A01);
        if (btk == null || (enumC99524kr3 = (EnumC99524kr) btk.A01) == null || enumC99524kr3.ordinal() != 0) {
            str3 = c48213Mw2.A02.A06;
        } else {
            int iA012 = AnonymousClass001.A01(btk.A00);
            if (iA012 != zA1a) {
                if (iA012 != 0) {
                    throw C18N.A16();
                }
                int iA0E = AbstractC36436HSr.A0E((Number) c48213Mw2.A08.A00.A00, zA1a ? 1 : 0);
                if (iA0E != zA1a) {
                    if (iA0E != 0) {
                        throw C18N.A16();
                    }
                }
                str3 = c48213Mw2.A02.A06;
            }
            str3 = c48213Mw2.A02.A07;
        }
        C03R c03rA1720 = C18N.A17("form_session_id", str3);
        C03R c03rA1721 = C18N.A17("experiments", AbstractC44811L6q.A0j(AbstractC48418N4g.A01(c99424kh)));
        C03R c03rA1722 = C18N.A17("user_credentials_status", AbstractC44815L6u.A1W(c22571Anq) ? "credit_card_nux" : "credit_card_pux");
        C03R c03rA1723 = C18N.A17("has_helium", String.valueOf(false));
        if (btk == null || (enumC99524kr2 = (EnumC99524kr) btk.A01) == null || enumC99524kr2.ordinal() != 0) {
            setA07 = NQJ.A07(c48213Mw2);
            if (setA07 == null) {
                setA07 = c48213Mw2.A04.A0A;
            }
        } else {
            int iA013 = AnonymousClass001.A01(btk.A00);
            if (iA013 == zA1a) {
                setA07 = c48213Mw2.A04.A0C;
            } else {
                if (iA013 != 0) {
                    throw C18N.A16();
                }
                setA07 = NQJ.A0A(c48213Mw2, c48213Mw2.A08.A00);
            }
        }
        C03R c03rA1724 = C18N.A17("all_fields", AbstractC47057Mbb.A00(setA07));
        if (btk == null || (enumC99524kr = (EnumC99524kr) btk.A01) == null || enumC99524kr.ordinal() != 0) {
            setA08 = NQJ.A08(c48213Mw2);
        } else {
            int iA014 = AnonymousClass001.A01(btk.A00);
            if (iA014 == zA1a) {
                setA08 = c48213Mw2.A04.A0C;
            } else {
                if (iA014 != 0) {
                    throw C18N.A16();
                }
                setA08 = NQJ.A0B(c48213Mw2, (Integer) c48213Mw2.A08.A00.A00);
            }
        }
        System.arraycopy(new C03R[]{c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, c03rA1710, c03rA1711, c03rA1712, c03rA1713, c03rA1714, c03rA1715, c03rA1716, c03rA1717, c03rA1718, c03rA1719, c03rA1720, c03rA1721, c03rA1722, c03rA1723, c03rA1724, C18N.A17("requested_fields", AbstractC47057Mbb.A00(setA08)), C18N.A17("available_fields", c46101LqC.A04), C18N.A17("origin_host", c46101LqC.A08)}, 0, c03rArr, 0, 27);
        System.arraycopy(AbstractC93754aD.A1b("prompt_autofill_type", c46101LqC.A09), 0, c03rArr, 27, zA1a ? 1 : 0);
        Map mapA0D = C05A.A0D(c03rArr);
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

    public static final Map A01(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        C03R c03rA17 = C18N.A17("used_logger_v2", "true");
        String strA00 = XplatRemoteAsset.UNKNOWN;
        try {
            Context context = c48213Mw2.A0P;
            if (context != null) {
                strA00 = BlueDeviceInfoProvider.A00(context).A00();
            }
        } catch (Exception unused) {
        }
        return AbstractC165637oT.A0z("has_ads_context", String.valueOf(c48213Mw2.A03.A05), c03rA17, C18N.A17("family_device_id", strA00));
    }
}
