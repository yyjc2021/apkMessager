package p000X;

import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Jl0 */
/* loaded from: classes8.dex */
public final class C41644Jl0 {
    public static C77173i9 A00(String str) throws JSONException {
        String string;
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("ei", str);
            string = jSONObjectA15.toString();
        } catch (JSONException unused) {
            string = null;
        }
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        c77173i9.A0i(string);
        return c77173i9;
    }

    public C77173i9 A01(Object obj) {
        String str;
        if (obj instanceof SingleMontageAd) {
            str = ((SingleMontageAd) obj).A08;
        } else {
            if (!(obj instanceof InboxAdsMediaInfo)) {
                return null;
            }
            str = ((InboxAdsMediaInfo) obj).A0C;
        }
        return A00(str);
    }
}
