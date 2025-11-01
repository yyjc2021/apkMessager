package p000X;

import com.facebook.http.protocol.ApiErrorResult;
import com.google.common.base.Function;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4C implements Function {
    public static final O4C A00 = new O4C();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Throwable th = (Throwable) obj;
        boolean z = th instanceof C79183m8;
        MFU mfu = MFU.A02;
        if (!z) {
            M7K m7k = new M7K(-1, "", "");
            m7k.appTag = mfu;
            m7k.title = null;
            m7k.userMessage = null;
            m7k.attemptsRemaining = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return m7k;
        }
        ApiErrorResult apiErrorResult = ((C79183m8) th).result;
        int iA00 = apiErrorResult.A00();
        String str = apiErrorResult.mErrorUserTitle;
        String strA04 = apiErrorResult.A04();
        String strA02 = apiErrorResult.A02();
        String str2 = str;
        if (str == null) {
            str2 = "";
        }
        M7K m7k2 = new M7K(iA00, str2, strA04 != null ? strA04 : "");
        m7k2.appTag = mfu;
        m7k2.title = str;
        m7k2.userMessage = strA04;
        m7k2.attemptsRemaining = 1;
        if (strA02 != null) {
            try {
                JSONObject jSONObjectA18 = C18N.A18(strA02);
                m7k2.attemptsDone = jSONObjectA18.optInt("attempts_done", 0);
                m7k2.attemptsRemaining = jSONObjectA18.optInt("attempts_remaining", 1);
            } catch (JSONException unused) {
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m7k2;
    }
}
