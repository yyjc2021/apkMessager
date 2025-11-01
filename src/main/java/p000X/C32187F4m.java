package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* renamed from: X.F4m */
/* loaded from: classes7.dex */
public final class C32187F4m extends GSH {
    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 0);
        C48c c48cA0A = C273418w.A0A(((AnonymousClass466) AbstractC272018e.A07(context, 67062)).A01);
        c48cA0A.CkF(AnonymousClass466.A02, "");
        c48cA0A.commit();
        return ECF.A18(GSH.success(null));
    }

    @Override // p000X.GSH
    public boolean shouldCheckUserId() {
        return false;
    }
}
