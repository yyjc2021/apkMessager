package p000X;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.TgI, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58987TgI implements InterfaceC89094Dl {
    public static boolean A00(Context context) {
        return TS5.A00();
    }

    @Override // p000X.InterfaceC89094Dl
    public C48K AJc(C47B c47b, C1MI c1mi) {
        int[] iArrAcF = c47b.AcF(c1mi);
        if (iArrAcF.length == 0) {
            return null;
        }
        iArrAcF[0] = iArrAcF[0] >= 90 ? 4 : 8;
        TS5 ts5 = new TS5();
        C56574SIl c56574SIl = new C56574SIl(c1mi.A00, iArrAcF);
        c56574SIl.A00 = ts5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56574SIl;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5t() {
        return 7;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5u() {
        return 8;
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("name", AnonymousClass000.A00(130));
            jSONObjectA15.put("framework", "PerfHub");
            jSONObjectA15.put("extra", "");
            jSONObjectA15.put("access", TS5.A02.A04());
            return jSONObjectA15.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
