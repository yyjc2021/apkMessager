package p000X;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.common.api.Status;
import redex.C$StoreFenceHelper;

/* renamed from: X.MwR */
/* loaded from: classes9.dex */
public final class C48227MwR {
    public AuthorizationResult A00(Context context, Intent intent) throws C682739i {
        C24750yX.A0G(context, 0);
        new M89(context, new O25(), M89.A01, C33561cF.A02).A00 = NB7.A00();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (intent == null) {
            throw new C682739i(Status.A06);
        }
        Status status = (Status) AbstractC44813L6s.A0Q(intent, Status.CREATOR, "status");
        if (status == null) {
            throw new C682739i(Status.A04);
        }
        if (status.A00 > 0) {
            throw new C682739i(status);
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) AbstractC44813L6s.A0Q(intent, AuthorizationResult.CREATOR, "authorization_result");
        if (authorizationResult != null) {
            return authorizationResult;
        }
        throw new C682739i(Status.A06);
    }
}
