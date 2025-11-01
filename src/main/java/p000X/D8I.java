package p000X;

import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class D8I {
    public static final C28051Cd A01 = C18O.A0K(AbstractC28041Cc.A04, "business_response_feedback_sent_state");
    public final C273418w A00 = C18N.A0L();

    public static final Map A00(D8I d8i) {
        String strBGH = C273418w.A0B(d8i.A00).BGH(A01);
        if (strBGH == null) {
            strBGH = "";
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        if (strBGH.equals("")) {
            return mapA0w;
        }
        try {
            Object objA07 = new Gson().A07(strBGH, new C32429FJw().type);
            C24750yX.A0F(objA07);
            return (Map) objA07;
        } catch (JSONException unused) {
            return mapA0w;
        }
    }
}
