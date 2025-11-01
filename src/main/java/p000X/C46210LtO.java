package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import java.io.IOException;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.LtO */
/* loaded from: classes9.dex */
public class C46210LtO extends MWQ {
    public final OY4 A00;
    public final Context A01;

    public C46210LtO(Context context, OY4 oy4) {
        super.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = context;
        this.A00 = oy4;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x003c A[PHI: r3
      0x003c: PHI (r3v8 boolean) = (r3v4 boolean), (r3v5 boolean), (r3v6 boolean) binds: [B:92:0x0027, B:146:0x003c, B:94:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.MWQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A00(FbUserSession fbUserSession, ServiceException serviceException, int i) throws JSONException {
        ApiErrorResult apiErrorResultA0A;
        String str;
        OY4 oy4;
        OY4 oy42;
        String strA04;
        String str2 = null;
        if (i == 406) {
            ApiErrorResult apiErrorResultA0A2 = AbstractC44811L6q.A0A(serviceException);
            if (apiErrorResultA0A2 == null) {
                return false;
            }
            LoginErrorData loginErrorDataA01 = LoginErrorData.A01(apiErrorResultA0A2.A02());
            ((C48310Mz3) AbstractC272018e.A05(132361)).A00(loginErrorDataA01);
            OY4 oy43 = this.A00;
            if (oy43 == null) {
                return false;
            }
            String str3 = apiErrorResultA0A2.mJsonResponse;
            boolean z = false;
            if (str3 != null) {
                try {
                    z = C18N.A18(str3).getJSONObject("error").getBoolean("error_should_update_two_factor_content");
                } catch (JSONException unused) {
                }
                if (z) {
                    str2 = apiErrorResultA0A2.mErrorUserTitle;
                    strA04 = apiErrorResultA0A2.A04();
                } else {
                    strA04 = apiErrorResultA0A2.A03();
                }
            }
            return oy43.Cbs(loginErrorDataA01, str2, strA04, z);
        }
        if (i == 400) {
            ApiErrorResult apiErrorResultA0A3 = AbstractC44811L6q.A0A(serviceException);
            if (apiErrorResultA0A3 == null || (oy42 = this.A00) == null) {
                return false;
            }
            return oy42.CDH(apiErrorResultA0A3.A03());
        }
        if (i == 401) {
            ApiErrorResult apiErrorResultA0A4 = AbstractC44811L6q.A0A(serviceException);
            if (apiErrorResultA0A4 == null || (oy4 = this.A00) == null) {
                return false;
            }
            return oy4.CJH(LoginErrorData.A01(apiErrorResultA0A4.A02()), apiErrorResultA0A4.A03());
        }
        if (i == 405) {
            ApiErrorResult apiErrorResultA0A5 = AbstractC44811L6q.A0A(serviceException);
            if (apiErrorResultA0A5 == null) {
                return false;
            }
            try {
                C47P c47p = (C47P) AbstractC272018e.A05(98420);
                AnonymousClass066.A04(AnonymousClass001.A1S(apiErrorResultA0A5.A02()));
                AbstractC38141kx abstractC38141kxA0F = c47p.A0F(apiErrorResultA0A5.A02());
                String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0F, "url", "");
                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0F, "flow_id", "");
                if (TextUtils.isEmpty(strA0q) || TextUtils.isEmpty(strA0q2)) {
                    return false;
                }
                AbstractC272018e.A05(147693);
                AbstractC272018e.A05(101386);
                C48452N5s.A00(this.A01, new C49566Nqh(apiErrorResultA0A5, this, strA0q, strA0q2), null, null, null).show();
                return true;
            } catch (IOException e) {
                e = e;
                str = "failed to parse checkpoint error";
            }
        } else {
            if (i != 368 || (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) == null) {
                return false;
            }
            try {
                C47P c47p2 = (C47P) AbstractC272018e.A05(98420);
                AnonymousClass066.A04(AnonymousClass001.A1S(apiErrorResultA0A.A02()));
                AbstractC38141kx abstractC38141kxA0F2 = c47p2.A0F(apiErrorResultA0A.A02());
                String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0F2, "url", "");
                String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0F2, "flow_id", "");
                String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0F2, "error_title_string", null);
                String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0F2, "error_message_string", null);
                String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0F2, "error_button_string", null);
                if (TextUtils.isEmpty(strA0q3) || !strA0q4.equals("pre_authentication")) {
                    return false;
                }
                AbstractC272018e.A05(147693);
                AbstractC272018e.A05(101386);
                C48452N5s.A00(this.A01, new C49567Nqi(apiErrorResultA0A, this, strA0q3, strA0q4), strA0q5, strA0q6, strA0q7).show();
                return true;
            } catch (IOException e2) {
                e = e2;
                str = "failed to parse sentry block error";
            }
        }
        C18960nH.A0H("AuthErrorHandler", str, e);
        return false;
    }
}
