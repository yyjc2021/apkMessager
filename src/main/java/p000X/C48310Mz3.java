package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.inject.FbInjector;

/* renamed from: X.Mz3 */
/* loaded from: classes9.dex */
public final class C48310Mz3 {
    public final C0M4 A00 = C271818c.A00(67732);
    public final Context A01 = FbInjector.A00();

    public void A00(LoginErrorData loginErrorData) {
        if (TextUtils.isEmpty(loginErrorData.A06)) {
            return;
        }
        C0M4 c0m4 = this.A00;
        if (TextUtils.isEmpty(AbstractC44812L6r.A11(c0m4))) {
            ((C59362mL) c0m4.get()).A03(loginErrorData.A06, "TwoFacAuthHelper", null, null);
        }
    }
}
