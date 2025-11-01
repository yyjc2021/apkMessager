package p000X;

import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.MWm */
/* loaded from: classes9.dex */
public final class C46923MWm {
    public long A00;
    public String A01;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:78:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String postMessage(String str) {
        JSONObject jSONObjectA18;
        Integer num;
        String str2;
        NOT notA00;
        String str3;
        C24750yX.A0G(str, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            jSONObjectA18 = C18N.A18(str);
        } catch (JSONException unused) {
            NBY.A01.A04("BwIMessageHandler", "Ill formatted message %s", str);
            jSONObjectA18 = null;
        }
        if (jSONObjectA18 == null) {
            num = C0RG.A00;
        } else {
            NG3 ng3 = NG3.A07;
            if (ng3 == null) {
                NBY.A01.A04("BwIMessageHandler", "BwIContext is null", new Object[0]);
            } else {
                String strOptString = jSONObjectA18.optString("messageCode", "UNKNOWN_ERROR");
                C48710NLy c48710NLy = NBY.A01;
                c48710NLy.A05("Received message %s, with code %s", str, strOptString);
                C24750yX.A0F(strOptString);
                C24750yX.A0G(strOptString, 0);
                if (ng3.A01.AYh().contains(strOptString)) {
                    String strOptString2 = jSONObjectA18.optString("url", "");
                    if (strOptString.equals("CLOSE_VIEW") || URLUtil.isValidUrl(strOptString2)) {
                        switch (strOptString.hashCode()) {
                            case -1747592519:
                                if (!strOptString.equals("OPEN_EXTERNAL_LINK")) {
                                    c48710NLy.A05("Cannot handle received code %s", strOptString);
                                    break;
                                } else {
                                    if (strOptString2 == null) {
                                        strOptString2 = "";
                                    }
                                    NG3.A08 = strOptString2;
                                    NOT.A02(NOT.A00(), "BWI_OPEN_EXTERNAL_LINK", 2);
                                    break;
                                }
                            case -1694626987:
                                if (strOptString.equals("REFRESH_TOKEN")) {
                                    C48710NLy.A01(c48710NLy, "Refreshing access token");
                                    notA00 = NOT.A00();
                                    str3 = "BWI_REFRESH_TOKEN";
                                    NOT.A02(notA00, str3, 2);
                                    if (strOptString2 == null) {
                                        strOptString2 = "";
                                    }
                                    NG3.A08 = strOptString2;
                                    break;
                                }
                                c48710NLy.A05("Cannot handle received code %s", strOptString);
                                break;
                            case -1546851156:
                                if (strOptString.equals("CLOSE_VIEW")) {
                                    notA00 = NOT.A00();
                                    str3 = "BWI_RETURN_TO_FEED";
                                    NOT.A02(notA00, str3, 2);
                                    if (strOptString2 == null) {
                                    }
                                    NG3.A08 = strOptString2;
                                    break;
                                }
                                c48710NLy.A05("Cannot handle received code %s", strOptString);
                                break;
                            case -256569643:
                                if (strOptString.equals("AUTHENTICATE")) {
                                    C48710NLy.A01(c48710NLy, "Invoking login");
                                    notA00 = NOT.A00();
                                    str3 = "BWI_START_LOGIN";
                                    NOT.A02(notA00, str3, 2);
                                    if (strOptString2 == null) {
                                    }
                                    NG3.A08 = strOptString2;
                                    break;
                                }
                                c48710NLy.A05("Cannot handle received code %s", strOptString);
                                break;
                        }
                        HashMap mapA0q = AbstractC44811L6q.A0q("messageCode", strOptString);
                        NOT.A00().A08("JS_MESSAGE_RECEIVED", this.A01, mapA0q, this.A00);
                        num = C0RG.A0C;
                    } else {
                        num = C0RG.A01;
                    }
                } else {
                    c48710NLy.A05("Received invalid message code %s", strOptString);
                }
            }
            num = C0RG.A00;
        }
        switch (num.intValue()) {
            case 0:
                str2 = "invalidCode";
                break;
            case 1:
                str2 = "invalidURL";
                break;
            default:
                str2 = "success";
                break;
        }
        mapA0w.put("status", str2);
        return C24750yX.A03(new JSONObject(mapA0w));
    }
}
