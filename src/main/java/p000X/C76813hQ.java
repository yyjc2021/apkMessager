package p000X;

import android.content.Context;
import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import com.samsung.android.os.SemPerfManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.3hQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C76813hQ implements InterfaceC89094Dl {
    public static boolean A00;

    public static boolean A00(Context context) {
        boolean zA01 = AbstractC76823hR.A01();
        if (!zA01) {
            return zA01;
        }
        A00 = AbstractC76823hR.A00();
        return zA01;
    }

    @Override // p000X.InterfaceC89094Dl
    public C48K AJc(C47B c47b, C1MI c1mi) {
        int[] iArrAcF = c47b.AcF(c1mi);
        if (iArrAcF.length == 0) {
            return null;
        }
        final boolean z = false;
        if (iArrAcF[0] > 50 && A00) {
            z = true;
        }
        final int i = c1mi.A00;
        return new AbstractC80253o0(i, z) { // from class: X.3hT
            public final boolean A00;

            {
                this.A00 = z;
            }

            @Override // p000X.C48K
            public void A05() {
                if (this.A00) {
                    SemPerfManager.onSmoothScrollEvent(false);
                } else {
                    SemPerfManager.onScrollEvent(false);
                }
            }

            @Override // p000X.C48K
            public final boolean A06() {
                if (this.A00) {
                    SemPerfManager.onSmoothScrollEvent(true);
                    return true;
                }
                SemPerfManager.onScrollEvent(true);
                return true;
            }
        };
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5t() {
        return 3;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5u() {
        return 2;
    }

    public String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", AnonymousClass000.A00(262));
            jSONObject.put("framework", "SemPerfManager");
            jSONObject.put("extra", A00 ? E2eeLoggingConstants.PARTIAL_FAIL : "");
            jSONObject.put("access", AbstractC76823hR.A00.A04());
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
