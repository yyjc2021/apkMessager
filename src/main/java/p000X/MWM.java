package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MWM {
    public Context A00;

    public final void A00(FbUserSession fbUserSession, Runnable runnable, Runnable runnable2, String str, String str2) {
        C24750yX.A0G(fbUserSession, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            JSONObject jSONObjectA18 = C18N.A18(str2);
            Iterator<String> itKeys = jSONObjectA18.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                mapA0w.put(strA0h, jSONObjectA18.get(strA0h));
            }
        } catch (JSONException unused) {
        }
        HashMap mapA01 = C3K5.A01(mapA0w);
        C42739KJm c42739KJm = new C42739KJm(runnable, runnable2, 0);
        Context context = this.A00;
        LAo lAoA00 = AbstractC44889LAi.A00(context, fbUserSession);
        C46941MXf c46941MXfA00 = AbstractC47438Mi8.A00(str);
        c46941MXfA00.A03 = mapA01;
        c46941MXfA00.A00 = c42739KJm;
        c46941MXfA00.A00(context, lAoA00);
    }
}
