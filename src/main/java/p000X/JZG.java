package p000X;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class JZG {
    public EnumC40004IyT A00;
    public EnumC40016Iyf A01;
    public Boolean A02;
    public Double A03;

    public static EnumC40016Iyf A00(Iterator it, JSONArray jSONArray) throws JSONException {
        JZG jzg = (JZG) it.next();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_similar", jzg.A02);
        jSONObject.put("orientation", jzg.A00);
        jSONObject.put("similarity_score", jzg.A03);
        String strA00 = AbstractC56223RyW.A00(231);
        EnumC40016Iyf enumC40016Iyf = jzg.A01;
        jSONObject.put(strA00, enumC40016Iyf);
        jSONArray.put(jSONObject);
        return enumC40016Iyf;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZG) {
                JZG jzg = (JZG) obj;
                if (!C24750yX.areEqual(this.A02, jzg.A02) || this.A00 != jzg.A00 || !C24750yX.areEqual(this.A03, jzg.A03) || this.A01 != jzg.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AnonymousClass001.A00(this.A02) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MEmuExtendedCaptureVerificationResult(isSimilar=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC165597oP.A00(29));
        sbA0k.append(this.A00);
        sbA0k.append(", similarityScore=");
        sbA0k.append(this.A03);
        sbA0k.append(", verificationStatus=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
