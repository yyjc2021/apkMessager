package p000X;

import android.content.Context;
import com.facebook.privacy.e2ee.E2eeLoggingConstants;
import dalvik.annotation.optimization.NeverInline;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.TgJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58988TgJ implements InterfaceC89094Dl {
    public static boolean A00;

    @NeverInline
    public static boolean A00(Context context) {
        boolean zA03 = TUH.A03();
        if (!zA03) {
            return zA03;
        }
        A00 = TUH.A02();
        return zA03;
    }

    @Override // p000X.InterfaceC89094Dl
    public C48K AJc(C47B c47b, C1MI c1mi) {
        int[] iArrAcF = c47b.AcF(c1mi);
        if (iArrAcF.length == 0) {
            return null;
        }
        boolean z = false;
        if (iArrAcF[0] > 50 && A00) {
            z = true;
        }
        C1MD c1md = TUH.A01;
        C56575SIm c56575SIm = new C56575SIm(c1mi.A00);
        c56575SIm.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56575SIm;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5t() {
        return 4;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5u() {
        return 2;
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("name", "samsung");
            jSONObjectA15.put("framework", "DVFSHelper");
            jSONObjectA15.put("extra", A00 ? E2eeLoggingConstants.PARTIAL_FAIL : "");
            jSONObjectA15.put("access", TUH.A00.A04());
            return jSONObjectA15.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
