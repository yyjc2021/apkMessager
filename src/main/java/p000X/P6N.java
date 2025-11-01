package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.Arrays;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class P6N extends MediaEffect {
    public float A00;
    public float A01;
    public C51764P1g A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                P6N p6n = (P6N) obj;
                if (Float.compare(p6n.A01, this.A01) != 0 || Float.compare(p6n.A00, this.A00) != 0 || !C24750yX.areEqual(p6n.A02, this.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Comparable[]{Float.valueOf(this.A01), Float.valueOf(this.A00), this.A02});
    }

    public String toString() {
        try {
            String string = A02().toString();
            C24750yX.A0F(string);
            return string;
        } catch (JSONException e) {
            String message = e.getMessage();
            return message == null ? "JSON Exception. Empty message" : message;
        }
    }
}
