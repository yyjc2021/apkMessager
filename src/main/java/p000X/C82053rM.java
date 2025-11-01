package p000X;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.3rM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82053rM implements InterfaceC89094Dl {
    public static boolean A00(Context context) {
        return C82063rN.A00();
    }

    @Override // p000X.InterfaceC89094Dl
    public C48K AJc(C47B c47b, C1MI c1mi) {
        int[] iArrAcF = c47b.AcF(c1mi);
        if (iArrAcF.length == 0) {
            return null;
        }
        iArrAcF[0] = iArrAcF[0] >= 90 ? 4099 : 4112;
        C82063rN c82063rN = new C82063rN();
        C4QX c4qx = new C4QX(c1mi.A00, iArrAcF);
        c4qx.A00 = c82063rN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4qx;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5t() {
        return 6;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5u() {
        return 8;
    }

    public String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", AnonymousClass000.A00(130));
            jSONObject.put("framework", "UniPerf");
            jSONObject.put("extra", "");
            jSONObject.put("access", C82063rN.A02.A04());
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
