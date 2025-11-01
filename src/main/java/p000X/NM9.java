package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class NM9 {
    public Context A00;
    public ViewerContext A01;
    public C0NH A02;
    public C0M4 A03;
    public C0M4 A04;

    public static ListenableFuture A00(NM9 nm9, String str, String str2, String str3) {
        EZI ezi = new EZI(61);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
        c58472jeA0H.A0A("sensitive_string_value", str);
        ezi.A06(c58472jeA0H, "fbpay_pin");
        ezi.A0A("new_pin_status", str2);
        AbstractC44813L6s.A11(ezi, str3);
        Lag lag = (Lag) AbstractC272018e.A05(131524);
        return A01(lag, nm9).submit(new OHB(3, ezi, lag, nm9));
    }

    public static AnonymousClass469 A01(Lag lag, NM9 nm9) {
        lag.A00 = AbstractC47330MgI.A00();
        return (AnonymousClass469) nm9.A04.get();
    }

    public static void A02(GraphQlCallInput graphQlCallInput, String str, String str2, String str3) {
        graphQlCallInput.A0A(str, str2);
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        graphQlCallInput.A0A("logging_id", str3);
    }

    public C2AH A03(FbUserSession fbUserSession) {
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45655Lhp.class, null, "FBPayFetchPINStatusQuery", null, "fbandroid", null, 131866064, 0, 567260826L, 567260826L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1ob = (C1OB) C1C7.A04(fbUserSession, 16586);
        AbstractC93734aB.A1N(c84793wtA0F, 2009528403206174L);
        return L7T.A00(c1ob.A06(c84793wtA0F), this, 21);
    }

    public ListenableFuture A04(Bundle bundle, String str, String str2, String str3, String str4) {
        String string = bundle != null ? bundle.getString("fbp_experience_type", null) : null;
        String string2 = bundle != null ? bundle.getString("payment_type", "PAYMENT_SETTINGS") : "PAYMENT_SETTINGS";
        String string3 = bundle != null ? bundle.getString("AUTH_CSC", null) : null;
        String string4 = bundle != null ? bundle.getString("CREDENTIAL_ID", null) : null;
        EZI ezi = new EZI(67);
        if (!TextUtils.isEmpty(str)) {
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
            c58472jeA0H.A0A("sensitive_string_value", str);
            ezi.A06(c58472jeA0H, "fbpay_pin");
        }
        if (!TextUtils.isEmpty(str2)) {
            C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
            c58472jeA0H2.A0A("sensitive_string_value", str2);
            ezi.A06(c58472jeA0H2, "fbpay_new_pin");
        }
        if (!TextUtils.isEmpty(str3)) {
            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(97);
            c58472jeA0H3.A0A("sensitive_string_value", str3);
            ezi.A06(c58472jeA0H3, "fbpay_password_bypass_token_proxy");
        }
        if (!TextUtils.isEmpty(string)) {
            ezi.A0A("fbpay_experience_type", string);
        }
        ezi.A0A("payment_type", string2);
        A02(ezi, "actor_id", this.A01.mUserId, str4);
        if (!TextUtils.isEmpty(string3)) {
            C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(97);
            c58472jeA0H4.A0A("sensitive_string_value", string3);
            ezi.A06(c58472jeA0H4, "csc");
        }
        if (!TextUtils.isEmpty(string4)) {
            ezi.A0A("cred_id", string4);
        }
        Lag lag = (Lag) AbstractC272018e.A05(131525);
        return A01(lag, this).submit(new OHB(5, ezi, lag, this));
    }

    public ListenableFuture A05(String str, String str2, String str3) {
        EZI ezi = new EZI(1);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
        c58472jeA0H.A0A("sensitive_string_value", str);
        ezi.A06(c58472jeA0H, "fbpay_pin");
        ezi.A07("payments_protected", true);
        AbstractC44813L6s.A11(ezi, str2);
        A02(ezi, "actor_id", this.A01.mUserId, str3);
        Lag lag = (Lag) AbstractC272018e.A05(131523);
        return A01(lag, this).submit(new OHB(7, lag, ezi, this));
    }

    public ListenableFuture A06(String str, String str2, String str3) {
        EZI ezi = new EZI(69);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
        c58472jeA0H.A0A("sensitive_string_value", str);
        ezi.A06(c58472jeA0H, "fbpay_password_bypass_token_proxy");
        A02(ezi, "payment_type", str2, str3);
        Lag lag = (Lag) AbstractC272018e.A05(131526);
        return A01(lag, this).submit(new OHB(6, ezi, lag, this));
    }

    public ListenableFuture A07(String str, String str2, String str3) {
        EZI ezi = new EZI(69);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
        c58472jeA0H.A0A("sensitive_string_value", str);
        ezi.A06(c58472jeA0H, "fbpay_pin");
        A02(ezi, "payment_type", str2, str3);
        Lag lag = (Lag) AbstractC272018e.A05(131526);
        return A01(lag, this).submit(new OHB(4, ezi, lag, this));
    }
}
