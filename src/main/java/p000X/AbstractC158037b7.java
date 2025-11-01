package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.7b7 */
/* loaded from: classes4.dex */
public abstract class AbstractC158037b7 {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary, Integer num, String str) {
        C18O.A1M(str, 2, num);
        EnumC113335Tj enumC113335TjA00 = ((C113325Ti) AbstractC272018e.A05(67969)).A00(fbUserSession, threadSummary, num);
        if (enumC113335TjA00 == null) {
            return false;
        }
        C272118f.A01(67132);
        return A03(C18O.A0k(C1CO.A08(), 36882524848326017L), enumC113335TjA00.serverLocation, str);
    }

    public static final boolean A01(FbUserSession fbUserSession, String str, String str2) {
        AbstractC93764aE.A0j(0, fbUserSession, str, str2);
        C272118f.A01(67132);
        return A03(C18O.A0k(C1CO.A08(), A02(str) ? 36882524848260480L : 36881240653104192L), str, str2);
    }

    public static final boolean A02(String str) {
        C24750yX.A0G(str, 0);
        return str.equals(EnumC113335Tj.A0g.serverLocation) || str.equals(EnumC113335Tj.A0h.serverLocation) || str.equals(EnumC113335Tj.A0G.serverLocation) || str.equals(EnumC113335Tj.A0E.serverLocation) || str.equals(EnumC113335Tj.A0H.serverLocation) || str.equals(EnumC113335Tj.A0F.serverLocation);
    }

    public static final boolean A03(String str, String str2, String str3) throws JSONException {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strA03 = C24750yX.A03(jSONObject.getJSONArray("loc"));
                String strA032 = C24750yX.A03(jSONObject.getJSONArray("ep"));
                Locale locale = Locale.ROOT;
                boolean zA0V = AbstractC18130li.A0V(strA032, AbstractC93734aB.A1B(locale, str3), false);
                if (AbstractC18130li.A0V(strA03, AbstractC93734aB.A1B(locale, str2), false) && zA0V) {
                    return true;
                }
            }
            return false;
        } catch (JSONException e) {
            C18P.A0O().softReport("FRXFragmentEligibilityLauncher", "Unexpected exception while parsing Bloks Supported Types Json", e);
            return false;
        }
    }
}
