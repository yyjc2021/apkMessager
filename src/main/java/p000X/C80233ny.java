package p000X;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.3ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80233ny implements InterfaceC89094Dl {
    public static boolean A00(Context context) {
        return C80243nz.A00();
    }

    @Override // p000X.InterfaceC89094Dl
    public C48K AJc(C47B c47b, C1MI c1mi) {
        int[] iArrAcF = c47b.AcF(c1mi);
        if (iArrAcF.length == 0) {
            return null;
        }
        C80243nz c80243nz = new C80243nz();
        C4QY c4qy = new C4QY(c1mi.A00, iArrAcF);
        c4qy.A00 = c80243nz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4qy;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5t() {
        return 2;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5u() {
        return 1;
    }

    public String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", "qualcomm");
            jSONObject.put("framework", "Codeaurora");
            jSONObject.put("extra", "");
            jSONObject.put("access", C80243nz.A02.A04());
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
