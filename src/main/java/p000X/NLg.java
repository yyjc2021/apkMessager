package p000X;

import android.webkit.JavascriptInterface;
import com.facebook.browser.lite.extensions.autofill.base.jsbridge.AutofillSharedJSBridgeProxy;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NLg {
    public static final Object A05 = AnonymousClass001.A0S();
    public static volatile NLg A06;
    public String A00;
    public String A01;
    public ExecutorService A02;
    public final ConcurrentHashMap A04 = new ConcurrentHashMap();
    public final WeakHashMap A03 = new WeakHashMap();

    public static final void A00(NLg nLg, String str) {
        JSONObject jSONObjectA18;
        ORP orp;
        try {
            jSONObjectA18 = C18N.A18(str);
        } catch (JSONException | Exception unused) {
        }
        if (!C24750yX.areEqual(jSONObjectA18.optString("nonce"), nLg.A00) || nLg.A00 == null || (orp = (ORP) nLg.A04.get(jSONObjectA18.getString("method"))) == null) {
            return;
        }
        JSONObject jSONObjectA13 = AbstractC44810L6p.A13("payload", jSONObjectA18);
        C49040NfW c49040NfW = (C49040NfW) orp;
        switch (c49040NfW.f2871$t) {
            case 0:
                C47899Mq9 c47899Mq9 = (C47899Mq9) c49040NfW.A00;
                try {
                    jSONObjectA13.optLong("timestamp", System.currentTimeMillis());
                    jSONObjectA13.optString("url", XplatRemoteAsset.UNKNOWN);
                    jSONObjectA13.optInt("originalSize", 0);
                    jSONObjectA13.optInt("trimmedSize", 0);
                    jSONObjectA13.optString("trimmedHtml", "");
                    List list = c47899Mq9.A01;
                    synchronized (list) {
                        list.size();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            it.next();
                            try {
                                throw AnonymousClass001.A0R("onHtmlTrimmed");
                                break;
                            } catch (Exception e) {
                                C18960nH.A0H("HtmlTrimmerBridge", "Error in HTML trimmer callback", e);
                            }
                        }
                    }
                    return;
                } catch (Exception e2) {
                    C18960nH.A0H("HtmlTrimmerBridge", "Error processing HTML trimmer message", e2);
                    return;
                }
            case 1:
                ((AutofillSharedJSBridgeProxy) c49040NfW.A00).initializeCallbackHandler(jSONObjectA13.getString("message"));
                return;
            case 2:
                AutofillSharedJSBridgeProxy.A08((AutofillSharedJSBridgeProxy) c49040NfW.A00, jSONObjectA13.getJSONObject("message"));
                return;
            case 3:
                AutofillSharedJSBridgeProxy.A07((AutofillSharedJSBridgeProxy) c49040NfW.A00, jSONObjectA13.getJSONObject("message"));
                return;
            case 4:
                AutofillSharedJSBridgeProxy.A03((AutofillSharedJSBridgeProxy) c49040NfW.A00);
                return;
            case 5:
                AutofillSharedJSBridgeProxy.A09((AutofillSharedJSBridgeProxy) c49040NfW.A00, jSONObjectA13.getJSONObject("message"));
                return;
            case 6:
                AutofillSharedJSBridgeProxy autofillSharedJSBridgeProxy = (AutofillSharedJSBridgeProxy) c49040NfW.A00;
                JSONObject jSONObject = jSONObjectA13.getJSONObject("message");
                if (AutofillSharedJSBridgeProxy.A0C(autofillSharedJSBridgeProxy)) {
                    NG9 ng9 = autofillSharedJSBridgeProxy.A03;
                    if (NQJ.A0H(ng9.A07, C0RG.A00) && AbstractC44811L6q.A1V(ng9.A0D)) {
                        return;
                    }
                    AutofillSharedJSBridgeProxy.A06(autofillSharedJSBridgeProxy, null, jSONObject);
                    return;
                }
                return;
            case 7:
            default:
                return;
            case 8:
                AutofillSharedJSBridgeProxy.A04((AutofillSharedJSBridgeProxy) c49040NfW.A00, null, jSONObjectA13.getJSONObject("message"));
                return;
        }
    }

    public final void A01(ORP orp, String str) {
        C24750yX.A0G(orp, 1);
        this.A04.put(str, orp);
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        C24750yX.A0G(str, 0);
        ExecutorService executorService = this.A02;
        if (executorService != null) {
            executorService.execute(new OAD(this, str));
        } else {
            A00(this, str);
        }
    }
}
