package p000X;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class Q8Q {
    public static final JSONObject A00(C53733QZw c53733QZw, C54044Qmv c54044Qmv) throws JSONException {
        HashMap map;
        Integer numValueOf = null;
        try {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            if (c54044Qmv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            PfR pfR = PfR.A05;
            HashMap map2 = (c53733QZw == null || (map = c53733QZw.A0K) == null) ? null : (HashMap) map.get(pfR);
            if (map2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int millis = (int) timeUnit.toMillis(AbstractC54082QoB.A04(pfR, c54044Qmv, map2));
            Integer numValueOf2 = Integer.valueOf(millis);
            if (c53733QZw != null && AbstractC54082QoB.A07(c53733QZw)) {
                PfR pfR2 = PfR.A02;
                HashMap map3 = c53733QZw.A0K;
                numValueOf = Integer.valueOf((int) timeUnit.toMillis(AbstractC54082QoB.A04(pfR2, c54044Qmv, map3 != null ? (HashMap) map3.get(pfR2) : null)));
            }
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("spec_version", 1);
            if (numValueOf2 != null) {
                jSONObjectA15.put("video_dur_ms", millis);
            }
            if (numValueOf != null) {
                jSONObjectA15.put("audio_dur_ms", numValueOf.intValue());
            }
            return jSONObjectA15;
        } catch (Exception unused) {
            return null;
        }
    }
}
