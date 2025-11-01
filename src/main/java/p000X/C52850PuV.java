package p000X;

import com.facebook.location.platform.api.Location;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.PuV */
/* loaded from: classes10.dex */
public final class C52850PuV {
    public float A00;
    public C51764P1g A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C52850PuV c52850PuV = (C52850PuV) obj;
                if (Float.compare(c52850PuV.A00, this.A00) != 0 || !C24750yX.areEqual(this.A01, c52850PuV.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Comparable[]{this.A01, Float.valueOf(this.A00)});
    }

    public String toString() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("targetTimeRange", this.A01.A03());
            jSONObjectA15.put(Location.SPEED, this.A00);
            String string = jSONObjectA15.toString();
            C24750yX.A0F(string);
            return string;
        } catch (JSONException e) {
            String message = e.getMessage();
            return message == null ? "" : message;
        }
    }
}
