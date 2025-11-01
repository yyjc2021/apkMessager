package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class D4R {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = C273318u.A00(147465);

    public static final Map A00(D4R d4r) {
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(d4r.A01);
        C273418w.A0G(d4r.A00);
        String strBGH = fbSharedPreferencesA0B.BGH(C1DM.A0C);
        if (strBGH == null) {
            strBGH = "";
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        if (strBGH.equals("")) {
            return mapA0w;
        }
        try {
            Object objA07 = new Gson().A07(strBGH, new C32428FJv().type);
            C24750yX.A0F(objA07);
            return (Map) objA07;
        } catch (JSONException unused) {
            return mapA0w;
        }
    }

    public final boolean A01(ThreadKey threadKey, String str) {
        Map mapA00 = A00(this);
        if (mapA00.containsKey(threadKey.toString())) {
            return C24750yX.areEqual(mapA00.get(threadKey.toString()), str);
        }
        return false;
    }
}
