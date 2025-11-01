package com.facebook.businessextension.jscalls;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.InterfaceC50572OaN;
import p000X.NBY;
import p000X.NRx;

/* loaded from: classes9.dex */
public final class RequestAutofillJSBridgeCall extends BusinessExtensionJSBridgeCall {
    public static final InterfaceC50572OaN CREATOR = new NRx(21);

    public static HashMap A00(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectA18 = C18N.A18(jSONObject.getString("selectedFieldIdAndValue"));
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator<String> itKeys = jSONObjectA18.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                mapA0w.put(strA0h, jSONObjectA18.getString(strA0h));
            }
            return mapA0w;
        } catch (Exception e) {
            NBY.A01.A02("RequestAutofillJSBridgeCall", "Failed to parseSelectedFieldIdAndValue", e, e);
            return null;
        }
    }

    public static HashMap A01(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectA18 = C18N.A18(jSONObject.getString("tagToIdsAndValueMap"));
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator<String> itKeys = jSONObjectA18.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                JSONArray jSONArray = jSONObjectA18.getJSONArray(strA0h);
                HashMap mapA0w2 = AnonymousClass001.A0w();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String strOptString = jSONObject2.optString("uid", null);
                    String strOptString2 = jSONObject2.optString("value", null);
                    if (strOptString != null) {
                        mapA0w2.put(strOptString, strOptString2);
                    }
                }
                mapA0w.put(strA0h, mapA0w2);
            }
            return mapA0w;
        } catch (Exception e) {
            NBY.A01.A02("RequestAutofillJSBridgeCall", "Failed to parseTagToIdsAndValueMap", e, e);
            return null;
        }
    }
}
