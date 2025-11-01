package com.facebook.browser.lite.extensions.promoautofill.base;

import android.content.Context;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import com.facebook.businessextension.jscalls.promoautofill.GetPromoExtensionNonceJSBridgeCall;
import com.facebook.businessextension.jscalls.promoautofill.RequestPromoExtensionPromoCodeAutofillJSBridgeCall;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC066207a;
import p000X.AbstractC069208n;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C066307b;
import p000X.C07990De;
import p000X.C08O;
import p000X.C0K9;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.LV6;
import p000X.LVK;
import p000X.MXV;
import p000X.OFK;

/* loaded from: classes9.dex */
public final class PromoAutofillJSBridgeProxy extends BrowserLiteJSBridgeProxy {
    public static final String A04;
    public LV6 A00;
    public LVK A01;
    public String A02;
    public String A03;

    static {
        Map map = C08O.A03;
        String strA01 = AbstractC069208n.A01(PromoAutofillJSBridgeProxy.class);
        if (strA01 == null) {
            strA01 = "PromoAutofillJSBridgeProxy";
        }
        A04 = strA01;
    }

    public static final LinkedHashMap A00(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        C24750yX.A0C(itKeys);
        C07990De c07990DeA0C = C0K9.A0C(itKeys);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = c07990DeA0C.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Object objA00 = jSONObject.get((String) next);
            if (objA00 instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objA00;
                C066307b c066307bA09 = AbstractC066207a.A09(0, jSONArray.length());
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(c066307bA09));
                Iterator it2 = c066307bA09.iterator();
                while (it2.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it2);
                    linkedHashMapA0s.put(String.valueOf(iA03), jSONArray.get(iA03));
                }
                objA00 = AbstractC12100Xa.A0m(A00(new JSONObject(linkedHashMapA0s)).values());
            } else if (objA00 instanceof JSONObject) {
                objA00 = A00((JSONObject) objA00);
            } else if (C24750yX.areEqual(objA00, JSONObject.NULL)) {
                objA00 = null;
            }
            linkedHashMapA10.put(next, objA00);
        }
        return linkedHashMapA10;
    }

    private final void A01(Bundle bundle, BrowserLiteJSBridgeCall browserLiteJSBridgeCall) {
        MXV mxvA02;
        String str = browserLiteJSBridgeCall.A05;
        if (C24750yX.areEqual(str, "getPromoExtensionNonce") || C24750yX.areEqual(str, "requestPromoExtensionPromoCodeAutofill")) {
            mxvA02 = BusinessExtensionJSBridgeCall.A02(bundle, this.A02);
        } else {
            C18960nH.A0E(A04, AbstractC10760Rg.A0a("PromoAutofillJSBridgeProxy - No valid callback found for call: ", str, ' '));
            mxvA02 = null;
        }
        String str2 = this.A02;
        C24750yX.A0G(str2, 1);
        LVK lvkA0D = BrowserLiteJSBridgeProxy.A0D(this);
        if (lvkA0D == null || mxvA02 == null) {
            return;
        }
        lvkA0D.A0B(new OFK(this, mxvA02, browserLiteJSBridgeCall, lvkA0D, str2));
    }

    @JavascriptInterface
    public final void getPromoExtensionNonce(String str) throws JSONException {
        C24750yX.A0G(str, 0);
        LVK lvkA0D = BrowserLiteJSBridgeProxy.A0D(this);
        if (lvkA0D != null) {
            Context contextA03 = lvkA0D.A03();
            String strA0F = A0F();
            if (strA0F != null) {
                String str2 = GetPromoExtensionNonceJSBridgeCall.A00;
                String str3 = super.A03;
                if (str3 == null) {
                    C24750yX.A0O("name");
                    throw C0RU.createAndThrow();
                }
                Bundle bundleA0E = A0E();
                JSONObject jSONObjectA18 = C18N.A18(str);
                Bundle bundleA0G = C18N.A0G();
                if (jSONObjectA18.has("callbackID")) {
                    AbstractC44813L6s.A0q(bundleA0G, "callbackID", jSONObjectA18);
                }
                GetPromoExtensionNonceJSBridgeCall getPromoExtensionNonceJSBridgeCall = new GetPromoExtensionNonceJSBridgeCall(contextA03, bundleA0E, bundleA0G, str3, "getPromoExtensionNonce", strA0F);
                this.A03 = C18P.A0i();
                String strAdQ = getPromoExtensionNonceJSBridgeCall.AdQ();
                String str4 = this.A03;
                boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(this.A00.A01), 36310576965550699L);
                C24750yX.A0G(str4, 1);
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    jSONObjectA15.put("nonce", str4);
                    jSONObjectA15.put("isDebug", zA1X);
                    jSONObjectA15.put("performAutofillAction", false);
                    jSONObjectA15.put("configsInJSON", "");
                } catch (JSONException e) {
                    C18960nH.A0K(GetPromoExtensionNonceJSBridgeCall.A00, "Failed to set RETURN_PARM result", e, e);
                }
                Bundle bundleA09 = AbstractC44814L6t.A09(strAdQ);
                AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
                A01(bundleA09, getPromoExtensionNonceJSBridgeCall);
            }
        }
    }

    @JavascriptInterface
    public final void initializePromoExtensionCallbackHandler(String str) {
        C24750yX.A0G(str, 0);
        try {
            this.A02 = C18N.A18(str).getString("name");
        } catch (JSONException e) {
            C18960nH.A0H(A04, "PromoAutofillJSBridgeProxy - Exception parsing initializePromoExtensionCallbackHandler call", e);
        }
    }

    @JavascriptInterface
    public final void requestPromoExtensionPromoCodeAutofill(String str) throws JSONException {
        LVK lvkA0D;
        C24750yX.A0G(str, 0);
        try {
            if (!C24750yX.areEqual(C18N.A18(str).optString("nonce"), this.A03) || (lvkA0D = BrowserLiteJSBridgeProxy.A0D(this)) == null) {
                return;
            }
            Context contextA03 = lvkA0D.A03();
            String strA0F = A0F();
            if (strA0F != null) {
                String str2 = RequestPromoExtensionPromoCodeAutofillJSBridgeCall.A00;
                String str3 = super.A03;
                if (str3 == null) {
                    C24750yX.A0O("name");
                    throw C0RU.createAndThrow();
                }
                Bundle bundleA0E = A0E();
                JSONObject jSONObjectA18 = C18N.A18(str);
                Bundle bundleA0G = C18N.A0G();
                if (jSONObjectA18.has("callbackID")) {
                    AbstractC44813L6s.A0q(bundleA0G, "callbackID", jSONObjectA18);
                }
                RequestPromoExtensionPromoCodeAutofillJSBridgeCall requestPromoExtensionPromoCodeAutofillJSBridgeCall = new RequestPromoExtensionPromoCodeAutofillJSBridgeCall(contextA03, bundleA0E, bundleA0G, str3, "requestPromoExtensionPromoCodeAutofill", strA0F);
                String strAdQ = requestPromoExtensionPromoCodeAutofillJSBridgeCall.AdQ();
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                try {
                    jSONObjectA15.put("promoCode", "");
                } catch (JSONException e) {
                    C18960nH.A0H(RequestPromoExtensionPromoCodeAutofillJSBridgeCall.A00, "Failed to set RETURN_PARM result", e);
                }
                Bundle bundleA09 = AbstractC44814L6t.A09(strAdQ);
                AbstractC44814L6t.A13(bundleA09, jSONObjectA15, "callback_result");
                A01(bundleA09, requestPromoExtensionPromoCodeAutofillJSBridgeCall);
            }
        } catch (JSONException e2) {
            C18960nH.A0H(A04, "PromoAutofillJSBridgeProxy - Request Param is NOT valid - ", e2);
        }
    }

    @JavascriptInterface
    public final void sendPromoExtensionPromoCodeAutofillResult(String str) throws JSONException {
        C24750yX.A0G(str, 0);
        A00(C18N.A18(str));
    }
}
