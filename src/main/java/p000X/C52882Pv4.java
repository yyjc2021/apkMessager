package p000X;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Pv4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52882Pv4 {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public PfG A04;
    public File A05;
    public String A06;

    public final JSONObject A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("filePath", this.A05.getPath());
        jSONObjectA15.put("mFileSize", this.A02);
        jSONObjectA15.put("mSegmentType", this.A04.value);
        jSONObjectA15.put("mMimeType", this.A06);
        jSONObjectA15.put("mSegmentStartOffset", this.A03);
        jSONObjectA15.put("mSegmentId", this.A00);
        jSONObjectA15.put("mEstimatedFileSize", this.A01);
        return jSONObjectA15;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C52882Pv4 c52882Pv4 = (C52882Pv4) obj;
                if (this.A02 != c52882Pv4.A02 || this.A03 != c52882Pv4.A03 || !C24750yX.areEqual(this.A05.getPath(), c52882Pv4.A05.getPath()) || this.A04 != c52882Pv4.A04 || !C24750yX.areEqual(this.A06, c52882Pv4.A06) || this.A00 != c52882Pv4.A00 || this.A01 != c52882Pv4.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, Long.valueOf(this.A02), this.A04, this.A06, Long.valueOf(this.A03), Integer.valueOf(this.A00), Long.valueOf(this.A01)});
    }

    public String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("mSegmentType", this.A04.name());
        mapA0w.put("filePath", this.A05.getPath());
        mapA0w.put("mFileSize", String.valueOf(this.A02));
        mapA0w.put("mMimeType", this.A06);
        mapA0w.put("mSegmentStartOffset", String.valueOf(this.A03));
        mapA0w.put("mSegmentId", String.valueOf(this.A00));
        mapA0w.put("mEstimatedFileSize", String.valueOf(this.A01));
        return mapA0w.toString();
    }
}
