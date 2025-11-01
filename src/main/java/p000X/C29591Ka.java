package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29591Ka {
    public int A01;
    public int A04;
    public int[] A0C = {-1, -1};
    public int[] A0A = {-1, -1};
    public int[] A0D = {-1, -1};
    public int[] A0B = {-1, -1};
    public int A00 = 0;
    public int A05 = 0;
    public int A03 = 0;
    public int A06 = 0;
    public int A02 = 0;
    public boolean A07 = false;
    public boolean A08 = false;
    public boolean A09 = false;
    public int A0F = 0;
    public int A0E = 0;

    private boolean A00(int[] iArr, int i) {
        int i2;
        this.A0E = i;
        int i3 = iArr[0];
        if (i3 <= 0 || (i2 = iArr[1]) <= 0) {
            this.A0F = 3;
        } else {
            this.A0F = 4;
            if (i3 <= i2) {
                return true;
            }
        }
        return false;
    }

    public boolean A01() {
        if (this.A02 <= 0) {
            this.A0F = 1;
        } else {
            if (!this.A07) {
                return A00(this.A0B, 0);
            }
            if (A00(this.A0C, 1) && A00(this.A0A, 2)) {
                return true;
            }
        }
        return false;
    }

    public String toString() throws JSONException {
        if (!A01()) {
            return AbstractC10760Rg.A0C(this.A0F, this.A0E, "invalid_", "_");
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("cores", this.A02);
            jSONObjectA15.put("is_biglittle", this.A07);
            if (this.A07) {
                jSONObjectA15.put("little_freq_min", this.A0C[0]);
                jSONObjectA15.put("little_freq_max", this.A0C[1]);
                jSONObjectA15.put("big_freq_min", this.A0A[0]);
                jSONObjectA15.put("big_freq_max", this.A0A[1]);
                jSONObjectA15.put("little_cores", this.A03);
                jSONObjectA15.put("big_cores", this.A00);
                int i = this.A05;
                if (i != 0) {
                    jSONObjectA15.put("mid_cores", i);
                }
                jSONObjectA15.put("little_index", this.A04);
                jSONObjectA15.put("big_index", this.A01);
            } else {
                jSONObjectA15.put("freq_min", this.A0B[0]);
                jSONObjectA15.put("freq_max", this.A0B[1]);
            }
            jSONObjectA15.put("prebuild", this.A09);
            return jSONObjectA15.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
