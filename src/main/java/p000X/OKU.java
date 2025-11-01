package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OKU extends Thread {
    public static final String __redex_internal_original_name = "AutofillControllerBase$1";
    public final /* synthetic */ LV2 A00;

    public OKU(LV2 lv2) {
        this.A00 = lv2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws JSONException {
        ArrayList arrayListA0t;
        Map mapA0E;
        NG9 ng9 = this.A00.A00;
        BTK btk = ng9.A07.A0K;
        C99454kk c99454kk = ng9.A05;
        try {
            JSONArray jSONArray = new JSONArray(AbstractC99654l4.A00(c99454kk.A00, c99454kk.A0E, "[]"));
            C066307b c066307bA09 = AbstractC066207a.A09(0, jSONArray.length());
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it = c066307bA09.iterator();
            while (it.hasNext()) {
                String string = jSONArray.getString(AbstractC22352AkD.A03(it));
                C24750yX.A0F(string);
                C24750yX.A0G(string, 0);
                try {
                    JSONObject jSONObjectA18 = C18N.A18(string);
                    Iterator<String> itKeys = jSONObjectA18.keys();
                    C24750yX.A0C(itKeys);
                    C07990De c07990DeA0C = C0K9.A0C(itKeys);
                    mapA0E = C18N.A10();
                    Iterator it2 = c07990DeA0C.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        mapA0E.put(next, jSONObjectA18.optString((String) next));
                    }
                } catch (JSONException unused) {
                    mapA0E = C05A.A0E();
                }
                arrayListA0t.add(C100314mH.A01(mapA0E));
            }
        } catch (Exception unused2) {
            arrayListA0t = AnonymousClass001.A0t();
        }
        btk.A02 = arrayListA0t;
    }
}
