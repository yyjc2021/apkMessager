package p000X;

import com.facebook.browser.lite.extensions.mfa.base.MfaError;
import com.facebook.browser.lite.extensions.mfa.base.MfaJavaScriptMessageRequest;
import com.facebook.browser.lite.extensions.mfa.base.MfaJavaScriptMessageResponse;
import com.google.gson.Gson;

/* renamed from: X.N4l, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48423N4l {
    public static final MfaJavaScriptMessageResponse A00(MfaJavaScriptMessageRequest mfaJavaScriptMessageRequest, MMG mmg) {
        String str;
        C24750yX.A0G(mmg, 0);
        String str2 = mfaJavaScriptMessageRequest != null ? mfaJavaScriptMessageRequest.f3500id : null;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        if (mfaJavaScriptMessageRequest != null && (str = mfaJavaScriptMessageRequest.type) != null) {
            str3 = str;
        }
        return new MfaJavaScriptMessageResponse(str2, str3, System.currentTimeMillis(), null, new MfaError(mmg.error, mmg.message));
    }

    public static final String A01(MfaJavaScriptMessageResponse mfaJavaScriptMessageResponse) {
        C24750yX.A0G(mfaJavaScriptMessageResponse, 0);
        String strA09 = new Gson().A09(mfaJavaScriptMessageResponse, mfaJavaScriptMessageResponse.getClass());
        C24750yX.A0C(strA09);
        return strA09;
    }
}
