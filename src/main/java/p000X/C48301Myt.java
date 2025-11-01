package p000X;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Myt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48301Myt {
    public final FbUserSession A00;
    public final /* synthetic */ LV3 A01;

    public C48301Myt(FbUserSession fbUserSession, LV3 lv3) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = lv3;
        this.A00 = fbUserSession;
    }

    @JavascriptInterface
    public final void onDomChange(String str, String str2, String str3, String str4) throws JSONException {
        C24750yX.A0G(str, 0);
        C18Q.A0W(str2, str3, str4);
        LV3 lv3 = this.A01;
        CallerContext callerContext = LV3.A0C;
        lv3.A06 = str4;
        Uri uri = lv3.A00;
        String queryParameter = uri.getQueryParameter("extra_data");
        if (queryParameter == null || queryParameter.length() == 0) {
            C18960nH.A0F("P2M_DEBUG", "onDomChange: extra_data parameter is null or empty");
            return;
        }
        JSONObject jSONObjectA18 = C18N.A18(queryParameter);
        jSONObjectA18.put("payment_account_number", str2);
        jSONObjectA18.put("bank_code", str);
        jSONObjectA18.put("payment_amount", str3);
        jSONObjectA18.put("external_id", str4);
        Map map = lv3.A09;
        jSONObjectA18.put("bsp_type", map.get("bsp_type"));
        Uri.Builder builderAppendQueryParameter = uri.buildUpon().clearQuery().appendQueryParameter("order_ref", uri.getQueryParameter("order_ref")).appendQueryParameter("redirect_url", uri.getQueryParameter("redirect_url")).appendQueryParameter("seller_id", uri.getQueryParameter("seller_id"));
        String strA00 = AbstractC93724aA.A00(1498);
        AbstractC93734aB.A1S(AbstractC22356AkH.A0A(builderAppendQueryParameter.appendQueryParameter(strA00, uri.getQueryParameter(strA00)).appendQueryParameter("action_type", uri.getQueryParameter("action_type")).appendQueryParameter("entry_point", uri.getQueryParameter("entry_point")), "extra_data", jSONObjectA18.toString()), "extra_p2m_deeplink", map);
        AnonymousClass001.A09().post(new RunnableC50038OAc(this, lv3));
    }
}
