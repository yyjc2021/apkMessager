package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class R35 implements InterfaceC55636Rlz {
    public final C51698OyQ A00;
    public final QN8 A01;

    static {
        Map map = C08O.A03;
        AbstractC069208n.A01(R35.class);
    }

    public R35() {
        QN8 qn8 = new QN8();
        this.A01 = qn8;
        this.A00 = new C51698OyQ(this, qn8);
    }

    @Override // p000X.InterfaceC55636Rlz
    public void AOG(JSONObject jSONObject) throws JSONException {
        try {
            String string = jSONObject.getString("type");
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            if (C24750yX.areEqual(string, "avatar_fetch_event")) {
                C24750yX.A0F(jSONObject2);
                jSONObject2.getString(TraceFieldType.AdhocEventName);
            } else if (C24750yX.areEqual(string, "avatar_animation_event")) {
                C24750yX.A0F(jSONObject2);
                jSONObject2.getString(TraceFieldType.AdhocEventName);
            }
        } catch (JSONException unused) {
        }
    }
}
