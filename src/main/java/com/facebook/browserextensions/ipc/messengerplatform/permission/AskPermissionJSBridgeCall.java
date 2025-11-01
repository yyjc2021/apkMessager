package com.facebook.browserextensions.ipc.messengerplatform.permission;

import android.os.Bundle;
import com.facebook.businessextension.jscalls.BusinessExtensionJSBridgeCall;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18N;
import p000X.InterfaceC50572OaN;
import p000X.NRx;

/* loaded from: classes9.dex */
public final class AskPermissionJSBridgeCall extends BusinessExtensionJSBridgeCall {
    public static final InterfaceC50572OaN CREATOR = new NRx(13);

    public Bundle A06(String[] strArr) throws JSONException {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("callbackID", AdQ());
        try {
            JSONArray jSONArray = new JSONArray(strArr);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("permissions", jSONArray);
            AbstractC44814L6t.A13(bundleA0G, jSONObjectA15, "callback_result");
            return bundleA0G;
        } catch (JSONException e) {
            C18960nH.A0Q("askPermission", e, "Exception serializing return params!");
            return bundleA0G;
        }
    }
}
