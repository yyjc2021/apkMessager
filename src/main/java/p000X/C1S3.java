package p000X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1S3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1S3 implements C4KT, InterfaceC881348r {
    public final boolean A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public static final C1S3 A05 = new C1S3(true, false, true, false, false);
    public static final C1S3 A08 = new C1S3(true, true, true, false, false);
    public static final C1S3 A09 = new C1S3(true, true, false, false, false);
    public static final C1S3 A0B = new C1S3(false, false, false, false, false);
    public static final C1S3 A06 = new C1S3(true, false, true, true, false);
    public static final C1S3 A0A = new C1S3(true, false, false, false, false);
    public static final C1S3 A07 = new C1S3(true, false, true, true, true);

    public C1S3(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A02 = z;
        this.A01 = z2;
        this.A00 = z3;
        this.A03 = z4;
        this.A04 = z5;
    }

    @Override // p000X.InterfaceC881348r
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_user_scoped", this.A02);
        jSONObject.put("is_underlying_account_scoped", this.A01);
        jSONObject.put("keep_data_between_sessions", this.A03);
        jSONObject.put("userid_in_path", this.A00);
        jSONObject.put("keep_data_on_account_removal", this.A04);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1S3)) {
            return false;
        }
        C1S3 c1s3 = (C1S3) obj;
        return c1s3.A00 == this.A00 && c1s3.A02 == this.A02 && c1s3.A01 == this.A01 && c1s3.A03 == this.A03 && c1s3.A04 == this.A04;
    }

    @Override // p000X.C4KT
    public String getIdentifier() {
        return "user_scope";
    }

    public int hashCode() {
        return Arrays.hashCode(new boolean[]{this.A00, this.A02, this.A01, this.A03, this.A04});
    }
}
