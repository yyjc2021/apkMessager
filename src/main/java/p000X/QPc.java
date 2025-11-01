package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QPc {
    public PeU A00;
    public C52653Pr1 A01;
    public List A02;

    public QPc(PeU peU, C52653Pr1 c52653Pr1, List list) {
        C24750yX.A0J(peU, list);
        this.A01 = c52653Pr1;
        this.A00 = peU;
        this.A02 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final JSONObject A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        C52653Pr1 c52653Pr1 = this.A01;
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("startResponse", c52653Pr1.A01.A00);
        jSONObjectA152.put("endResponse", c52653Pr1.A00.A00);
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        Iterator itA12 = AnonymousClass001.A12(c52653Pr1.A03);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C53769Qah c53769Qah = (C53769Qah) entryA13.getKey();
            C53928Qj7 c53928Qj7 = (C53928Qj7) entryA13.getValue();
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            jSONObjectA153.put("segment", c53769Qah.A00());
            jSONObjectA153.put("uploadResult", c53928Qj7.A02());
            jSONArrayA12.put(jSONObjectA153);
        }
        jSONObjectA152.put("transferResults", jSONArrayA12);
        jSONObjectA152.putOpt("creativeToolsCommand", c52653Pr1.A02);
        jSONObjectA152.put("isEdited", c52653Pr1.A04);
        jSONObjectA15.put("uploadProtocolResponses", jSONObjectA152);
        jSONObjectA15.put("uploadMode", this.A00.name());
        List list = this.A02;
        JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
        for (Object obj : list) {
            if (obj instanceof C53774Qan) {
                jSONArrayA122.put(((C53774Qan) obj).A00());
            }
        }
        jSONObjectA15.put("transcodeResults", jSONArrayA122);
        return jSONObjectA15;
    }

    public String toString() {
        try {
            return C24750yX.A03(A00());
        } catch (JSONException unused) {
            return super.toString();
        }
    }
}
