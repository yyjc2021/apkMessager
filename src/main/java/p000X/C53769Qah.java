package p000X;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Qah, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53769Qah {
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final PfG A04;
    public final File A05;
    public final String A06;

    public C53769Qah(JSONObject jSONObject) throws JSONException {
        this.A05 = AnonymousClass001.A0G(jSONObject.getString("filePath"));
        this.A02 = AbstractC50866Og1.A0J("mFileSize", jSONObject);
        int iA0B = AbstractC50866Og1.A0B("mSegmentType", jSONObject);
        this.A04 = iA0B != 1 ? iA0B != 2 ? PfG.A03 : PfG.A04 : PfG.A02;
        this.A00 = AbstractC50866Og1.A0B("mSegmentId", jSONObject);
        this.A06 = jSONObject.getString("mMimeType");
        this.A03 = AbstractC50866Og1.A0J("mSegmentStartOffset", jSONObject);
        this.A01 = AbstractC50866Og1.A0J("mEstimatedFileSize", jSONObject);
    }

    public final JSONObject A00() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("filePath", this.A05.getPath());
        jSONObjectA15.put("mFileSize", this.A02);
        jSONObjectA15.put("mMimeType", this.A06);
        jSONObjectA15.put("mSegmentType", this.A04.value);
        jSONObjectA15.put("mSegmentId", this.A00);
        jSONObjectA15.put("mSegmentStartOffset", this.A03);
        jSONObjectA15.put("mEstimatedFileSize", this.A01);
        return jSONObjectA15;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C53769Qah c53769Qah = (C53769Qah) obj;
                long j = this.A02;
                long j2 = c53769Qah.A02;
                if ((j == -1 || j2 == -1 || j == j2) && this.A03 == c53769Qah.A03 && C24750yX.areEqual(this.A05.getPath(), c53769Qah.A05.getPath()) && this.A04 == c53769Qah.A04 && this.A00 == c53769Qah.A00 && C24750yX.areEqual(this.A06, c53769Qah.A06) && this.A01 == c53769Qah.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, this.A04, Integer.valueOf(this.A00), this.A06, Long.valueOf(this.A03), Long.valueOf(this.A01)});
    }

    public String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("mSegmentType", this.A04.name());
        mapA0w.put("mSegmentId", String.valueOf(this.A00));
        mapA0w.put("filePath", this.A05.getPath());
        mapA0w.put("mFileSize", String.valueOf(this.A02));
        mapA0w.put("mMimeType", this.A06);
        mapA0w.put("mSegmentStartOffset", String.valueOf(this.A03));
        mapA0w.put("mEstimatedFileSize", String.valueOf(this.A01));
        return mapA0w.toString();
    }

    public C53769Qah(PfG pfG, File file, String str, int i, long j, long j2, long j3) {
        C18P.A1J(file, pfG);
        C24750yX.A0G(str, 5);
        this.A05 = file;
        this.A02 = j;
        this.A04 = pfG;
        this.A00 = i;
        this.A06 = str;
        this.A03 = j2;
        this.A01 = j3;
    }
}
