package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.business.bmcconversionfoundations.pdp.params.PdpInitParams;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.notify.type.ProductExtras;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.ECk */
/* loaded from: classes7.dex */
public final class C30193ECk {
    public C061704y A00;
    public final C273418w A01 = AbstractC165607oQ.A0O();
    public final C273418w A02;

    public C30193ECk() {
        C061604x c061604x = new C061604x();
        c061604x.A01 = AbstractC061404v.A00();
        c061604x.A00 |= 16;
        this.A00 = c061604x.A00();
        this.A02 = C273318u.A00(82985);
    }

    public static final void A00(G39 g39, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            if ("ref".equals(nameValuePair.getName())) {
                g39.A00 = nameValuePair.getValue();
            } else if ("ref_source".equals(nameValuePair.getName()) || Property.SYMBOL_Z_ORDER_SOURCE.equals(nameValuePair.getName())) {
                g39.A01 = nameValuePair.getValue();
            } else if ("source_id".equals(nameValuePair.getName())) {
                g39.A02 = nameValuePair.getValue();
            } else if ("metadata".equals(nameValuePair.getName())) {
                try {
                    String value = nameValuePair.getValue();
                    C24750yX.A0C(value);
                    JSONObject jSONObjectA18 = C18N.A18(AbstractC18140lj.A0Y(value, "\\", ""));
                    if (jSONObjectA18.has("referer_uri")) {
                        g39.A03 = jSONObjectA18.getString("referer_uri");
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static final void A01(ECm eCm, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NameValuePair nameValuePair = (NameValuePair) it.next();
            if ("partnertoken".equals(nameValuePair.getName())) {
                eCm.A0J = nameValuePair.getValue();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:280:0x0256, code lost:
    
        r1 = r2.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x025a, code lost:
    
        if (r1 == null) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x027b, code lost:
    
        if (r1.length() == 0) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x027f, code lost:
    
        if (r21 == null) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0281, code lost:
    
        r3.A0F = r1;
        r3.A07 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x03a9, code lost:
    
        r2.getValue();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ThreadViewMessagesInitParams A02(Context context, Intent intent, ThreadKey threadKey) throws C0FX {
        String queryParameter;
        Uri uriA04;
        String stringExtra;
        Uri uriA00;
        Uri uriA002;
        ECm eCm = new ECm();
        C061704y c061704y = this.A00;
        boolean zA04 = c061704y.A04(context, intent, null);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        Bundle extras = intent.getExtras();
        C24750yX.A0G(fbUserSessionA08, 0);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "m4a_thread_view_messages_intent_parser");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5N("pass_trust_caller_check", Boolean.valueOf(zA04));
            c62112rgA0A.A7a("incoming_intent_extras_keyset", extras != null ? extras.keySet() : null);
            c62112rgA0A.Beo();
        }
        if (!zA04 && C18N.A1X(C1CO.A08(), 36320541262496270L)) {
            try {
                C061704y.A00(context, intent, null, c061704y);
            } catch (SecurityException e) {
                ((C94424bR) C273418w.A0D(this.A02)).A02(C0RG.A0N, "open_message", null, null, e.getMessage());
            }
        }
        if (intent.getBooleanExtra("show_composer", false)) {
            eCm.A06 = EN3.A00(intent);
        }
        try {
            List<NameValuePair> list = URLEncodedUtils.parse(new URI(String.valueOf(intent.getData())), "UTF-8");
            C24750yX.A0C(list);
            G39 g39 = new G39();
            A00(g39, list);
            if (intent.getDataString() != null && (uriA002 = AbstractC30194ECl.A00(intent.getDataString())) != null) {
                List<NameValuePair> list2 = URLEncodedUtils.parse(new URI(uriA002.toString()), "UTF-8");
                C24750yX.A0C(list2);
                A00(g39, list2);
            }
            eCm.A04 = new PlatformRefParams(g39);
        } catch (URISyntaxException unused) {
            C273418w.A06(this.A01).DBI("maybeAddIntentParamsForCTAPostbackRefCodeParam", StringFormatUtil.formatStrLocaleSafe("Unable to parse the uri %s", String.valueOf(intent.getData())));
        }
        try {
            List<NameValuePair> list3 = URLEncodedUtils.parse(new URI(String.valueOf(intent.getData())), "UTF-8");
            C24750yX.A0C(list3);
            A01(eCm, list3);
            if (intent.getDataString() != null && (uriA00 = AbstractC30194ECl.A00(intent.getDataString())) != null) {
                List<NameValuePair> list4 = URLEncodedUtils.parse(new URI(uriA00.toString()), "UTF-8");
                C24750yX.A0C(list4);
                A01(eCm, list4);
            }
        } catch (URISyntaxException unused2) {
            C273418w.A06(this.A01).DBI("maybeAddIntentParamsForCTAPostbackRefCodeParam", StringFormatUtil.formatStrLocaleSafe("Unable to parse the uri %s", String.valueOf(intent.getData())));
        }
        if (zA04 || !C18N.A1X(C1CO.A08(), 36319523355245950L)) {
            Uri data = intent.getData();
            if (AbstractC18130li.A0V(String.valueOf(data), "game", false) || AbstractC18130li.A0V(String.valueOf(data), "action_type", false)) {
                try {
                    List<NameValuePair> list5 = URLEncodedUtils.parse(new URI(String.valueOf(data)), "UTF-8");
                    C24750yX.A0C(list5);
                    Iterator<NameValuePair> it = list5.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        NameValuePair next = it.next();
                        if (next.getName().equals("target_url")) {
                            list5 = URLEncodedUtils.parse(new URI(next.getValue()), "UTF-8");
                            break;
                        }
                    }
                    Iterator<NameValuePair> it2 = list5.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        NameValuePair next2 = it2.next();
                        if ("game".equals(next2.getName())) {
                            break;
                        }
                        if ("action_type".equals(next2.getName()) || "action_ref".equals(next2.getName())) {
                            next2.getValue();
                        }
                    }
                } catch (URISyntaxException unused3) {
                    C273418w.A06(this.A01).DBI("getUriParams", StringFormatUtil.formatStrLocaleSafe("Unable to parse the uri %s", String.valueOf(data)));
                }
            }
            String stringExtra2 = intent.getStringExtra("group_commerce_sell_options_id");
            if (stringExtra2 != null && stringExtra2.length() != 0) {
                eCm.A0G = stringExtra2;
            }
            if (intent.hasExtra("send_failure_reason")) {
                Serializable serializableExtra = intent.getSerializableExtra("send_failure_reason");
                C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.notify.FailedToSendMessageNotification.FailureReason");
                eCm.A09 = (C4IE) serializableExtra;
            }
            Intent intent2 = (Intent) intent.getParcelableExtra("extra_delegated_intent");
            if (intent2 != null) {
                eCm.A00 = intent2;
            }
            CallToAction callToAction = (CallToAction) intent.getParcelableExtra("extra_call_to_action");
            CallToActionContextParams callToActionContextParams = (CallToActionContextParams) intent.getParcelableExtra("extra_call_to_action_param");
            if (callToAction != null) {
                eCm.A03 = callToAction;
            }
            if (callToActionContextParams != null) {
                eCm.A02 = callToActionContextParams;
            }
            if (!"messenger_link_handler".equals(intent.getStringExtra("extra_mdotme_source"))) {
                Uri data2 = intent.getData();
                if (data2 == null || (stringExtra = data2.getQueryParameter("nav")) == null || stringExtra.length() == 0) {
                    stringExtra = intent.getStringExtra("extra_thread_deeplink_back_navigation");
                }
                eCm.A0E = stringExtra;
            }
            eCm.A0N = intent.getBooleanExtra("should_skip_null_state", false);
            eCm.A0L = intent.getBooleanExtra("should_finish_activity_when_leave_thread", false);
            GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = (GroupThreadAssociatedFbGroup) intent.getParcelableExtra("pending_group_general_thread");
            if (groupThreadAssociatedFbGroup != null) {
                eCm.A08 = groupThreadAssociatedFbGroup;
            }
            String stringExtra3 = intent.getStringExtra("extra_launch_uri");
            if (stringExtra3 != null && stringExtra3.length() != 0) {
                try {
                    uriA04 = C0C4.A04(stringExtra3);
                } catch (SecurityException | UnsupportedOperationException unused4) {
                }
                if (uriA04 != null) {
                    try {
                        queryParameter = uriA04.getQueryParameter(AbstractC50862Ofx.A00(294));
                    } catch (UnsupportedOperationException e2) {
                        C18960nH.A0H("ThreadViewMessagesIntentParser", "Failed to get query parameter for URI_TRACKING_CODE", e2);
                    }
                } else {
                    queryParameter = null;
                }
                eCm.A0K = queryParameter;
            }
            Uri data3 = intent.getData();
            String value = null;
            String value2 = null;
            if (AbstractC18130li.A0V(String.valueOf(data3), "game", false) || AbstractC18130li.A0V(String.valueOf(data3), "action_type", false)) {
                try {
                    List<NameValuePair> list6 = URLEncodedUtils.parse(new URI(String.valueOf(data3)), "UTF-8");
                    C24750yX.A0C(list6);
                    Iterator<NameValuePair> it3 = list6.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        NameValuePair next3 = it3.next();
                        if (next3.getName().equals("target_url")) {
                            list6 = URLEncodedUtils.parse(new URI(next3.getValue()), "UTF-8");
                            break;
                        }
                    }
                    Iterator<NameValuePair> it4 = list6.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        NameValuePair next4 = it4.next();
                        if ("game".equals(next4.getName())) {
                            break;
                        }
                        if ("action_type".equals(next4.getName())) {
                            value2 = next4.getValue();
                        } else if ("action_ref".equals(next4.getName())) {
                            value = next4.getValue();
                        }
                    }
                } catch (URISyntaxException unused5) {
                    C273418w.A06(this.A01).DBI("getUriParams", StringFormatUtil.formatStrLocaleSafe("Unable to parse the uri %s", String.valueOf(data3)));
                }
                if (value2 != null && value2.length() != 0) {
                    eCm.A0D = value2;
                    eCm.A0C = value;
                }
            }
            String stringExtra4 = intent.getStringExtra("chat_plugin_hashed_id");
            if (stringExtra4 != null && stringExtra4.length() != 0) {
                eCm.A0H = intent.getStringExtra("chat_plugin_hashed_id");
            }
            eCm.A0A = AbstractC30191ECi.A00(intent);
            String stringExtra5 = intent.getStringExtra("pdp_merchant_id");
            if (stringExtra5 != null && stringExtra5.length() != 0) {
                eCm.A01 = new PdpInitParams(stringExtra5, ECI.A10(intent.getStringExtra("pdp_product_id"), null), ECI.A10(intent.getStringExtra("from_referrer"), null), ECI.A10(intent.getStringExtra("pdp_variant_product_item_id"), null));
            }
            eCm.A0M = intent.getBooleanExtra("EXTRA_VOIP_START_CALL_WITH_CONFIRMATION", false);
            String stringExtra6 = intent.getStringExtra("extra_tracking_codes");
            if (stringExtra6 != null) {
                eCm.A0K = stringExtra6;
            }
            if (intent.hasExtra("notification_product_extras")) {
                ProductExtras productExtras = (ProductExtras) intent.getParcelableExtra("notification_product_extras");
                if ((productExtras != null ? productExtras.A00 : null) == C0RG.A00) {
                    eCm.A0I = productExtras.A01;
                }
            }
        }
        return eCm.A00();
    }
}
