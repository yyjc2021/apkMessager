package p000X;

import android.net.Uri;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToActionSimpleTarget;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class GLN {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final int A00(C3jX c3jX) {
        if (c3jX != null) {
            switch (c3jX.ordinal()) {
                case 0:
                    return 49;
                case 6:
                    return 44;
                case 7:
                    return 33;
                case 9:
                    return 32;
                case 15:
                    return 31;
                case 20:
                    return 69;
            }
        }
        return 0;
    }

    public final void A01(Uri uri, String str, String str2, int i) {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(uri, 3);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "ls_url_button_3pic_dialog_action");
        if (c62112rgA0A.isSampled()) {
            AbstractC22363AkO.A1C(new ERP(), c62112rgA0A, str);
            ERO ero = new ERO();
            ero.A07("id", str2);
            c62112rgA0A.A7h(ero, "cta");
            ERQ erq = new ERQ();
            erq.A06("path_length", Long.valueOf((uri.getHost() == null ? 0 : AbstractC22358AkJ.A06(uri.getHost())) + (uri.getPath() != null ? AbstractC22358AkJ.A06(uri.getPath()) : 0)));
            erq.A06("param_length", Long.valueOf(uri.getQuery() == null ? 0L : AbstractC22358AkJ.A06(uri.getQuery())));
            erq.A06("param_num", C18N.A0l(uri.getQueryParameterNames().size()));
            c62112rgA0A.A7h(erq, "url");
            C62112rg.A07(c62112rgA0A, "user_action", i);
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0062 A[PHI: r0 r6
      0x0062: PHI (r0v45 com.facebook.messaging.model.threadkey.ThreadKey) = (r0v43 com.facebook.messaging.model.threadkey.ThreadKey), (r0v57 com.facebook.messaging.model.threadkey.ThreadKey) binds: [B:206:0x00c2, B:179:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r6v5 X.2rg) = (r6v3 X.2rg), (r6v6 X.2rg) binds: [B:206:0x00c2, B:179:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(CallToActionContextParams callToActionContextParams, CallToAction callToAction) {
        String strA0q;
        String strA0q2;
        String strA0q3;
        String strA0q4;
        String strA0q5;
        String str;
        String str2;
        Long lA0j;
        String str3;
        C62112rg c62112rgA0K;
        String str4;
        ThreadKey threadKey;
        String str5;
        String str6;
        if (callToActionContextParams.A0G) {
            String str7 = callToAction.A0E;
            if (str7 == null || str7.length() == 0) {
                CallToActionSimpleTarget callToActionSimpleTarget = callToAction.A08;
                lA0j = null;
                if (callToActionSimpleTarget != null && (str3 = callToActionSimpleTarget.A00) != null && str3.length() != 0) {
                    c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, C273418w.A03(this.A00), "messenger_ads_link_click");
                    if (c62112rgA0K.isSampled()) {
                        Message message = callToActionContextParams.A05;
                        if (message == null || (str4 = message.A1X) == null) {
                            str4 = "";
                        }
                        c62112rgA0K.A7f("ad_client_token", str4);
                        c62112rgA0K.A6X("timestamp", message != null ? Long.valueOf(message.A05) : null);
                        c62112rgA0K.A7f("message_id", message != null ? message.A1f : null);
                        threadKey = callToActionContextParams.A06;
                        if (threadKey != null) {
                            lA0j = AbstractC165617oR.A0j(threadKey);
                        }
                        c62112rgA0K.A6X("page_id", lA0j);
                        c62112rgA0K.Beo();
                    }
                }
            } else {
                CallToActionSimpleTarget callToActionSimpleTarget2 = callToAction.A08;
                lA0j = null;
                if (callToActionSimpleTarget2 != null && (str5 = callToActionSimpleTarget2.A00) != null && str5.length() != 0) {
                    c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, C273418w.A03(this.A00), "messenger_ads_link_click_cta");
                    if (c62112rgA0K.isSampled()) {
                        Message message2 = callToActionContextParams.A05;
                        if (message2 == null || (str6 = message2.A1X) == null) {
                            str6 = "";
                        }
                        c62112rgA0K.A7f("ad_client_token", str6);
                        c62112rgA0K.A7f("action_id", str7);
                        c62112rgA0K.A7f("item_id", str5);
                        c62112rgA0K.A7f("logging_token", callToAction.A0F);
                        c62112rgA0K.A7f("message_id", message2 != null ? message2.A1f : null);
                        threadKey = callToActionContextParams.A06;
                        if (threadKey != null) {
                        }
                        c62112rgA0K.A6X("page_id", lA0j);
                        c62112rgA0K.Beo();
                    }
                }
            }
        }
        String str8 = callToAction.A0C;
        if (str8 != null) {
            strA0q2 = null;
            try {
                AbstractC38141kx abstractC38141kxA0m = ECH.A0m(str8);
                if (abstractC38141kxA0m != null) {
                    strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0m, "notification_message_token", null);
                }
            } catch (IOException unused) {
            }
            strA0q3 = null;
            try {
                AbstractC38141kx abstractC38141kxA0m2 = ECH.A0m(str8);
                if (abstractC38141kxA0m2 != null) {
                    strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0m2, "mbs_mm_campaign_id", null);
                }
            } catch (IOException unused2) {
            }
            strA0q4 = null;
            try {
                AbstractC38141kx abstractC38141kxA0m3 = ECH.A0m(str8);
                if (abstractC38141kxA0m3 != null) {
                    strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0m3, "mm_cta_unique_id", null);
                }
            } catch (IOException unused3) {
            }
            strA0q5 = null;
            try {
                AbstractC38141kx abstractC38141kxA0m4 = ECH.A0m(str8);
                if (abstractC38141kxA0m4 != null) {
                    strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0m4, "mm_impression_token", null);
                }
            } catch (IOException unused4) {
            }
            strA0q = null;
            try {
                AbstractC38141kx abstractC38141kxA0m5 = ECH.A0m(str8);
                if (abstractC38141kxA0m5 != null) {
                    strA0q = AbstractC93744aC.A0q(abstractC38141kxA0m5, "mm_surface", null);
                }
            } catch (IOException unused5) {
            }
        } else {
            strA0q = null;
            strA0q2 = null;
            strA0q3 = null;
            strA0q4 = null;
            strA0q5 = null;
        }
        ThreadKey threadKey2 = callToActionContextParams.A06;
        String strA0g = threadKey2 != null ? C18O.A0g(threadKey2) : "";
        Message message3 = callToActionContextParams.A05;
        if (message3 == null || (str = message3.A1f) == null) {
            str = "";
        }
        CallToActionSimpleTarget callToActionSimpleTarget3 = callToAction.A08;
        if (callToActionSimpleTarget3 == null || (str2 = callToActionSimpleTarget3.A00) == null) {
            str2 = "";
        }
        EnumC32459FLb enumC32459FLb = callToActionContextParams.A03;
        int i = 23;
        if (enumC32459FLb != null) {
            switch (enumC32459FLb.ordinal()) {
                case 0:
                    i = 8;
                    break;
                case 1:
                    i = 11;
                    break;
                case 6:
                    i = 12;
                    break;
                case 7:
                    i = 13;
                    break;
                case 8:
                    i = 14;
                    break;
                case 13:
                    i = 15;
                    break;
                case 14:
                    i = 16;
                    break;
                case 15:
                case 16:
                    i = 2;
                    break;
                case 17:
                    i = 3;
                    break;
                case 20:
                    i = 17;
                    break;
                case 22:
                    i = 18;
                    break;
                case 23:
                    i = 19;
                    break;
                case 25:
                    i = 20;
                    break;
                case 26:
                    i = 21;
                    break;
                case 28:
                    i = 22;
                    break;
            }
        }
        int iA00 = A00(callToAction.A07);
        int i2 = 0;
        if (enumC32459FLb != null) {
            int iOrdinal = enumC32459FLb.ordinal();
            if (iOrdinal == 15) {
                i2 = 1;
            } else if (iOrdinal == 16) {
                i2 = 3;
            }
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "ls_did_tap_call_to_action");
        if (c62112rgA0A.isSampled()) {
            EQK eqk = new EQK();
            eqk.A07("id", strA0g);
            c62112rgA0A.A7h(eqk, "thread");
            EQG eqg = new EQG();
            String str9 = callToAction.A0E;
            if (str9 == null) {
                str9 = "";
            }
            eqg.A07("id", str9);
            AbstractC165607oQ.A1I(eqg, Property.SYMBOL_Z_ORDER_SOURCE, i);
            AbstractC165607oQ.A1I(eqg, "type", iA00);
            if (strA0q4 == null) {
                strA0q4 = "";
            }
            eqg.A07("cta_type_unique_id", strA0q4);
            eqg.A07("name", "");
            c62112rgA0A.A7h(eqg, "action");
            AbstractC22363AkO.A1C(new EQI(), c62112rgA0A, strA0g);
            EQH eqh = new EQH();
            eqh.A07("id", str);
            AbstractC165607oQ.A1I(eqh, "bubble_type", i2);
            if (strA0q2 == null) {
                strA0q2 = "";
            }
            eqh.A07("notification_token", strA0q2);
            if (strA0q3 == null) {
                strA0q3 = "";
            }
            eqh.A07(AbstractC50862Ofx.A00(15), strA0q3);
            if (strA0q5 == null) {
                strA0q5 = "";
            }
            eqh.A07("marketing_message_impression_token", strA0q5);
            if (strA0q == null) {
                strA0q = "";
            }
            eqh.A07("marketing_message_surface", strA0q);
            c62112rgA0A.A7h(eqh, "message");
            EQJ eqj = new EQJ();
            eqj.A07("id", str2);
            c62112rgA0A.A7h(eqj, "target");
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A03(InterfaceC22303AjQ interfaceC22303AjQ) {
        String strA0q;
        String strA0q2;
        String strA0q3;
        String strA0q4;
        C3jX c3jXA00;
        AbstractC38141kx abstractC38141kxA0G;
        HT4 ht4 = (HT4) interfaceC22303AjQ;
        String strA0t = ht4.A0t(-1184643414);
        if (strA0t == null) {
            strA0t = "";
        }
        String strA0t2 = ht4.A0t(-815576439);
        if (strA0t2 == null) {
            String strA0t3 = ht4.A0t(-500227283);
            strA0t2 = null;
            if (strA0t3 != null && (abstractC38141kxA0G = ECH.A0m(strA0t3).A0G("postback")) != null) {
                strA0t2 = AbstractC93744aC.A0q(abstractC38141kxA0G, "cta_id", null);
            }
        }
        String strA0t4 = ht4.A0t(-1151218932);
        String strA0q5 = null;
        if (strA0t4 != null) {
            try {
                AbstractC38141kx abstractC38141kxA0m = ECH.A0m(strA0t4);
                if (abstractC38141kxA0m != null) {
                    strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0m, "notification_message_token", null);
                }
            } catch (IOException unused) {
            }
            strA0q = null;
            try {
                AbstractC38141kx abstractC38141kxA0m2 = ECH.A0m(strA0t4);
                if (abstractC38141kxA0m2 != null) {
                    strA0q = AbstractC93744aC.A0q(abstractC38141kxA0m2, "mbs_mm_campaign_id", null);
                }
            } catch (IOException unused2) {
            }
            strA0q2 = null;
            try {
                AbstractC38141kx abstractC38141kxA0m3 = ECH.A0m(strA0t4);
                if (abstractC38141kxA0m3 != null) {
                    strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0m3, "mm_cta_unique_id", null);
                }
            } catch (IOException unused3) {
            }
            strA0q3 = null;
            try {
                AbstractC38141kx abstractC38141kxA0m4 = ECH.A0m(strA0t4);
                if (abstractC38141kxA0m4 != null) {
                    strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0m4, "mm_impression_token", null);
                }
            } catch (IOException unused4) {
            }
            strA0q4 = null;
            try {
                AbstractC38141kx abstractC38141kxA0m5 = ECH.A0m(strA0t4);
                if (abstractC38141kxA0m5 != null) {
                    strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0m5, "mm_surface", null);
                }
            } catch (IOException unused5) {
            }
        } else {
            strA0q = null;
            strA0q2 = null;
            strA0q3 = null;
            strA0q4 = null;
        }
        String strA0t5 = ht4.A0t(3575610);
        if (strA0t5 == null) {
            c3jXA00 = null;
        } else {
            String strA0Y = AbstractC18140lj.A0Y(strA0t5, "xma_", "");
            Locale locale = Locale.US;
            C24750yX.A0D(locale);
            String upperCase = strA0Y.toUpperCase(locale);
            C24750yX.A0C(upperCase);
            c3jXA00 = AbstractC77843jV.A00(upperCase);
            if (c3jXA00 == null && AbstractC93724aA.A00(217).equals(strA0t5)) {
                c3jXA00 = C3jX.A0H;
            }
        }
        int iA00 = A00(c3jXA00);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "ls_did_tap_call_to_action");
        if (c62112rgA0A.isSampled()) {
            EQK eqk = new EQK();
            eqk.A07("id", strA0t);
            c62112rgA0A.A7h(eqk, "thread");
            EQG eqg = new EQG();
            String str = strA0t2;
            if (strA0t2 == null) {
                str = "";
            }
            eqg.A07("id", str);
            AbstractC165607oQ.A1I(eqg, Property.SYMBOL_Z_ORDER_SOURCE, 2);
            AbstractC165607oQ.A1I(eqg, "type", iA00);
            if (strA0q2 == null) {
                strA0q2 = "";
            }
            eqg.A07("cta_type_unique_id", strA0q2);
            eqg.A07("name", "");
            c62112rgA0A.A7h(eqg, "action");
            AbstractC22363AkO.A1C(new EQI(), c62112rgA0A, strA0t);
            EQH eqh = new EQH();
            eqh.A07("id", AbstractC22356AkH.A0r(ht4, -1690722221));
            AbstractC165607oQ.A1I(eqh, "bubble_type", 1);
            if (strA0q5 == null) {
                strA0q5 = "";
            }
            eqh.A07("notification_token", strA0q5);
            if (strA0q == null) {
                strA0q = "";
            }
            eqh.A07(AbstractC50862Ofx.A00(15), strA0q);
            if (strA0q3 == null) {
                strA0q3 = "";
            }
            eqh.A07("marketing_message_impression_token", strA0q3);
            if (strA0q4 == null) {
                strA0q4 = "";
            }
            eqh.A07("marketing_message_surface", strA0q4);
            c62112rgA0A.A7h(eqh, "message");
            EQJ eqj = new EQJ();
            eqj.A07("id", strA0t2 != null ? strA0t2 : "");
            c62112rgA0A.A7h(eqj, "target");
            c62112rgA0A.Beo();
        }
    }

    public final void A04(String str, Uri uri) {
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "ls_url_button_3pic_dialog_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC22363AkO.A1C(new ERR(), c62112rgA0A, str);
            ERS ers = new ERS();
            ers.A06("path_length", Long.valueOf((uri.getHost() == null ? 0 : AbstractC22358AkJ.A06(uri.getHost())) + (uri.getPath() != null ? AbstractC22358AkJ.A06(uri.getPath()) : 0)));
            ers.A06("param_length", Long.valueOf(uri.getQuery() == null ? 0L : AbstractC22358AkJ.A06(uri.getQuery())));
            ers.A06("param_num", C18N.A0l(uri.getQueryParameterNames().size()));
            c62112rgA0A.A7h(ers, "url");
            c62112rgA0A.Beo();
        }
    }
}
