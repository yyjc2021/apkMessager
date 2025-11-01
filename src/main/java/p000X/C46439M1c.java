package p000X;

import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.M1c */
/* loaded from: classes9.dex */
public final class C46439M1c extends AbstractC46985MZg {
    public final List A02;
    public final C0M4 A01 = C271918d.A00(98392);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    public C46439M1c() throws JSONException {
        ArrayList arrayListA0t;
        try {
            AbstractC93744aC.A17(FbInjector.A00());
            JSONArray jSONArray = new JSONArray(C18N.A0v(C1CO.A08(), 36875734506275419L));
            arrayListA0t = AnonymousClass001.A0t();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("id");
                String string2 = jSONObject.getString("name");
                MRV mrv = new MRV();
                mrv.A00 = string;
                mrv.A01 = string2;
                arrayListA0t.add(mrv);
            }
        } catch (JSONException e) {
            C18N.A0I(this.A00).softReport("HashtagOfflineDataSource: JSON Parsing Exception", e);
            arrayListA0t = AnonymousClass001.A0t();
        }
        this.A02 = arrayListA0t;
    }
}
