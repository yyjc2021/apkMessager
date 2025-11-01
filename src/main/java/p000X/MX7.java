package p000X;

import android.webkit.JavascriptInterface;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MX7 {
    public long A00;
    public String A01;
    public String A02;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    @JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void postMessage(String str) {
        String str2;
        String strOptString;
        C24750yX.A0G(str, 0);
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            String strOptString2 = jSONObjectA18.optString("messageCode", "UNKNOWN_ERROR");
            C48710NLy c48710NLy = NBY.A01;
            C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0x("Received message ", str, ", with code ", strOptString2));
            C48706NLt c48706NLt = C48706NLt.A08;
            if (c48706NLt != null) {
                if (strOptString2 != null) {
                    switch (strOptString2.hashCode()) {
                        case -1747592519:
                            if (!strOptString2.equals("OPEN_EXTERNAL_LINK")) {
                                C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0Z("Cannot handle received code ", strOptString2));
                                break;
                            } else {
                                NOT.A03(NOT.A00(), "BWP_OPEN_EXTERNAL_LINK", jSONObjectA18.optString("url", ""), 1);
                                break;
                            }
                        case -1694626987:
                            if (strOptString2.equals("REFRESH_TOKEN")) {
                                C48710NLy.A01(c48710NLy, "Refreshing access token");
                                str2 = "BWP_REFRESH_TOKEN";
                                NOT.A03(NOT.A00(), str2, "", 1);
                                strOptString = jSONObjectA18.optString("url", "");
                                if (strOptString == null) {
                                    strOptString = "";
                                }
                                C48706NLt.A09 = strOptString;
                                break;
                            }
                            C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0Z("Cannot handle received code ", strOptString2));
                            break;
                        case -1546851156:
                            if (strOptString2.equals("CLOSE_VIEW")) {
                                strOptString = "";
                                NOT.A03(NOT.A00(), "BWP_RETURN_TO_FEED", "", 1);
                                C48706NLt.A09 = strOptString;
                                break;
                            }
                            C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0Z("Cannot handle received code ", strOptString2));
                            break;
                        case -256569643:
                            if (strOptString2.equals("AUTHENTICATE")) {
                                C48710NLy.A01(c48710NLy, "Invoking login");
                                str2 = "BWP_START_LOGIN";
                                NOT.A03(NOT.A00(), str2, "", 1);
                                strOptString = jSONObjectA18.optString("url", "");
                                if (strOptString == null) {
                                }
                                C48706NLt.A09 = strOptString;
                                break;
                            }
                            C48710NLy.A01(c48710NLy, AbstractC10760Rg.A0Z("Cannot handle received code ", strOptString2));
                            break;
                    }
                }
                HashMap mapA03 = C05A.A03(AbstractC44812L6r.A1a("media_id", this.A02, C18N.A17("messageCode", strOptString2), C18N.A17("is_organic", String.valueOf(c48706NLt.A06)), C18N.A17("token_expiry_time", String.valueOf(c48706NLt.A00.A00))));
                NOT.A00().A09("JS_MESSAGE_RECEIVED", this.A01, mapA03, this.A00);
            }
        } catch (JSONException unused) {
            NBY.A01.A04("BwPMessageHandler", "Ill formatted message %s", str);
        }
    }
}
