package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.platform.common.action.PlatformAppCall;
import com.facebook.proxygen.TraceFieldType;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class N6I {
    public static final Bundle A00(PlatformAppCall platformAppCall, String str, String str2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString((platformAppCall == null || !platformAppCall.A09 || platformAppCall.A00 < 20141107) ? "com.facebook.platform.status.ERROR_TYPE" : "error_type", str);
        bundleA0G.putString((platformAppCall == null || !platformAppCall.A09 || platformAppCall.A00 < 20141107) ? "com.facebook.platform.status.ERROR_DESCRIPTION" : TraceFieldType.Error, str2);
        return bundleA0G;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Bundle A01(PlatformAppCall platformAppCall, String str, Throwable th) throws JSONException {
        String str2;
        ServiceException serviceException;
        OperationResult operationResult;
        Bundle bundleA08;
        C24750yX.A0G(th, 1);
        EnumC37701k2 enumC37701k2A01 = C3K8.A01(th);
        C24750yX.A0C(enumC37701k2A01);
        int iOrdinal = enumC37701k2A01.ordinal();
        String str3 = iOrdinal != 5 ? iOrdinal != 9 ? "ApplicationError" : "UnknownError" : "NetworkError";
        th.getMessage();
        if (!(th instanceof ServiceException) || (operationResult = (serviceException = (ServiceException) th).result) == null || (bundleA08 = operationResult.A08()) == null) {
            str2 = null;
        } else {
            bundleA08.getString(C18M.A00(524));
            if (bundleA08.containsKey("result")) {
                Parcelable parcelable = bundleA08.getParcelable("result");
                str2 = (serviceException.errorCode == EnumC37701k2.API_ERROR && (parcelable instanceof ApiErrorResult)) ? ((ApiErrorResult) parcelable).mJsonResponse : "";
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                if (str2 != null && str2.length() != 0) {
                    try {
                        JSONObject jSONObjectA18 = C18N.A18(str2);
                        if (jSONObjectA18.has(TraceFieldType.ErrorCode)) {
                            jSONObjectA15.put(TraceFieldType.ErrorCode, jSONObjectA18.get(TraceFieldType.ErrorCode));
                        }
                        if (jSONObjectA18.has("error_subcode")) {
                            jSONObjectA15.put("error_subcode", jSONObjectA18.get("error_subcode"));
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        JSONObject jSONObjectA182 = null;
        if (str2 != null) {
            try {
                jSONObjectA182 = C18N.A18(str2);
            } catch (JSONException unused2) {
                return A00(platformAppCall, str3, str);
            }
        }
        if (jSONObjectA182 != null) {
            jSONObjectA182 = jSONObjectA182.getJSONObject("error");
        }
        if (jSONObjectA182 != null) {
            String strA0x = AbstractC10760Rg.A0x("(#", jSONObjectA182.getString("code"), ") ", "fbplatse:");
            String string = jSONObjectA182.getString("message");
            C24750yX.A0F(string);
            if (AbstractC18140lj.A0d(string, strA0x, false)) {
                C24750yX.A0F(string);
                JSONObject jSONObjectA183 = C18N.A18(AbstractC93734aB.A18(string, strA0x.length()));
                if (jSONObjectA183.has("message_android")) {
                    return A00(platformAppCall, str3, jSONObjectA183.getString("message_android"));
                }
                if (jSONObjectA183.has("message")) {
                    return A00(platformAppCall, str3, jSONObjectA183.getString("message"));
                }
            }
        }
        return A00(platformAppCall, str3, str);
    }
}
