package p000X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.3Jh */
/* loaded from: classes2.dex */
public final class C70103Jh {
    public final C273418w A00 = C18N.A0L();

    public final List A00() {
        try {
            String strBGH = C273418w.A0B(this.A00).BGH(C1DM.A2o);
            if (strBGH == null) {
                strBGH = "[]";
            }
            JSONArray jSONArray = new JSONArray(strBGH);
            int length = jSONArray.length();
            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
            for (int i = 0; i < length; i++) {
                arrayListA0u.add(jSONArray.getString(i));
            }
            return arrayListA0u;
        } catch (JSONException e) {
            e.getMessage();
            return C17700kr.A00;
        }
    }

    public final void A01(List list) {
        try {
            C48c c48cA0A = C273418w.A0A(this.A00);
            c48cA0A.CkF(C1DM.A2o, new JSONArray((Collection) list).toString());
            c48cA0A.commit();
        } catch (JSONException e) {
            e.getMessage();
        }
    }
}
