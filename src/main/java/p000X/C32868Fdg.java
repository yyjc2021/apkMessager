package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fdg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32868Fdg {
    public C28471Ev A00;
    public ImmutableMap A01;

    public String A00(Context context, FbUserSession fbUserSession, C30384EKr c30384EKr, String str) throws JSONException {
        FN3 fn3;
        int iOptInt;
        TimeUnit timeUnit;
        try {
            try {
                JSONObject jSONObjectA18 = C18N.A18(str);
                String string = jSONObjectA18.getString("action");
                JSONObject jSONObjectOptJSONObject = jSONObjectA18.optJSONObject("header");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectA18.optJSONObject("payload");
                if (!C1CO.A08().Ac6(this.A00)) {
                    c30384EKr.A04(C0RG.A0I, C0RG.A0l);
                    return GSH.error(FN3.A08);
                }
                if (jSONObjectOptJSONObject == null || TextUtils.isEmpty(string)) {
                    Integer num = C0RG.A0K;
                    c30384EKr.A04(num, num);
                    return GSH.error(FN3.A0B);
                }
                try {
                    FLG flgValueOf = FLG.valueOf(string);
                    GSH gsh = (GSH) this.A01.get(flgValueOf);
                    if (gsh == null) {
                        c30384EKr.A05(C0RG.A0b, string, true);
                        return GSH.error(FN3.A0M);
                    }
                    ListenableFuture listenableFutureHandleRequest = gsh.handleRequest(context, flgValueOf, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, c30384EKr, fbUserSession);
                    if (jSONObjectOptJSONObject2 == null || (iOptInt = jSONObjectOptJSONObject2.optInt("await_e2e_share_status_ms")) <= 0) {
                        iOptInt = 15;
                        timeUnit = TimeUnit.SECONDS;
                    } else {
                        timeUnit = TimeUnit.MILLISECONDS;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return (String) listenableFutureHandleRequest.get(iOptInt, timeUnit);
                } catch (IllegalArgumentException e) {
                    c30384EKr.A05(C0RG.A0T, e.getMessage(), true);
                    return GSH.error(FN3.A0M);
                }
            } catch (ExecutionException e2) {
                C18960nH.A0H("StellaRequestDispatcher", "Operation execution failed", e2);
                String message = e2.getMessage();
                c30384EKr.A05(C0RG.A0H, message, true);
                int i = 0;
                FN3[] fn3Arr = (FN3[]) FN3.A00.toArray(new FN3[0]);
                int length = fn3Arr.length;
                while (true) {
                    if (i >= length) {
                        fn3 = null;
                        break;
                    }
                    fn3 = fn3Arr[i];
                    if (C24750yX.areEqual(fn3.message, message)) {
                        break;
                    }
                    i++;
                }
                if (fn3 == null) {
                    fn3 = FN3.A0X;
                }
                return GSH.error(fn3);
            } catch (TimeoutException e3) {
                C18960nH.A0H("StellaRequestDispatcher", "Operation timed out", e3);
                c30384EKr.A05(C0RG.A0Z, e3.getMessage(), true);
                return GSH.error(FN3.A0V);
            }
        } catch (InterruptedException | JSONException e4) {
            C18960nH.A0H("StellaRequestDispatcher", "Operation failed", e4);
            c30384EKr.A05(C0RG.A0H, e4.getMessage(), true);
            fn3 = FN3.A0X;
            return GSH.error(fn3);
        }
    }
}
