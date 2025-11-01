package p000X;

import java.io.File;
import java.net.URL;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.PvD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52891PvD {
    public int A00;
    public long A01;
    public long A02;
    public C51764P1g A03;
    public C52857Pud A04;

    public final C53897QiD A00() {
        C52857Pud c52857Pud = this.A04;
        C53897QiD c53897QiD = new C53897QiD(c52857Pud.A01);
        URL url = c52857Pud.A02;
        C52857Pud c52857Pud2 = c53897QiD.A04;
        c52857Pud2.A02 = url;
        c53897QiD.A03 = this.A03;
        c53897QiD.A02 = this.A02;
        c53897QiD.A00 = this.A00;
        c53897QiD.A01 = this.A01;
        PeT peT = c52857Pud.A00;
        C24750yX.A0G(peT, 0);
        c52857Pud2.A00 = peT;
        return c53897QiD;
    }

    public final JSONObject A01() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        C52857Pud c52857Pud = this.A04;
        File file = c52857Pud.A01;
        if (file != null) {
            jSONObjectA15.put("mSourceFile", file.getPath());
        }
        URL url = c52857Pud.A02;
        if (url != null) {
            jSONObjectA15.put("mUrl", String.valueOf(url));
        }
        jSONObjectA15.put("mSourceTimeRange", this.A03.A03());
        jSONObjectA15.put("mPhotoDurationUs", this.A02);
        jSONObjectA15.put("mMediaOriginalDurationMs", this.A01);
        jSONObjectA15.put("mOutputFps", this.A00);
        jSONObjectA15.put("mInputMediaType", c52857Pud.A00.name());
        return jSONObjectA15;
    }

    public final boolean A02() {
        return this.A04.A00 == PeT.A03;
    }

    public final boolean A03(boolean z) {
        File file = this.A04.A01;
        return file != null && "image/gif".equals(C7VD.A00(file.getPath(), "video/mp4", z));
    }

    public final boolean A04(boolean z) {
        File file = this.A04.A01;
        if (file != null) {
            return this.A02 >= 0 || AbstractC18130li.A0V(C7VD.A00(file.getPath(), "video/mp4", z), "image", false);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C52891PvD c52891PvD = (C52891PvD) obj;
                if (this.A02 != c52891PvD.A02 || this.A01 != c52891PvD.A01 || this.A00 != c52891PvD.A00 || !this.A04.equals(c52891PvD.A04) || !this.A03.equals(c52891PvD.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        C52857Pud c52857Pud = this.A04;
        return Arrays.hashCode(new Object[]{c52857Pud.A01, c52857Pud.A02, null, this.A03, Long.valueOf(this.A02), Long.valueOf(this.A01), Integer.valueOf(this.A00), c52857Pud.A00});
    }

    public String toString() {
        try {
            return C24750yX.A03(A01());
        } catch (JSONException e) {
            AbstractC19000nL.A04("MediaTrackSegment", "Failed to convert MediaTrackSegment to JSON", e);
            return "";
        }
    }
}
