package p000X;

import android.util.Log;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Nij, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49180Nij implements InterfaceC21930Aco {
    public C1MV A00;

    @Override // p000X.InterfaceC21930Aco
    public void logEvent(String str, String str2) {
        boolean zA0U = C24750yX.A0U(str, str2);
        C63082tI c63082tIA02 = C1MV.A02(this.A00, C0RG.A00, null, str, zA0U);
        C24750yX.A0C(c63082tIA02);
        if (c63082tIA02.A0F()) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(str2);
                Iterator<String> itKeys = jSONObjectA18.keys();
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    c63082tIA02.A0D(strA0h, jSONObjectA18.get(strA0h).toString());
                }
                c63082tIA02.A09();
            } catch (JSONException e) {
                Log.e("Analytics2LogWriter", "Failed to parse extra json", e);
            }
        }
    }
}
