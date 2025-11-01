package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* renamed from: X.F4n */
/* loaded from: classes7.dex */
public final class C32188F4n extends GSH {
    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        C24750yX.A0I(context, c32759Fb1);
        AnonymousClass466 anonymousClass466 = (AnonymousClass466) AbstractC272018e.A07(context, 67062);
        C48c c48cA0A = C273418w.A0A(anonymousClass466.A01);
        c48cA0A.CkF(AnonymousClass466.A02, "");
        c48cA0A.commit();
        anonymousClass466.A00(c32759Fb1.A04);
        return ECF.A18(GSH.success(null));
    }

    @Override // p000X.GSH
    public int maxProtocolVersion(C32759Fb1 c32759Fb1) {
        C24750yX.A0G(c32759Fb1, 0);
        return FLG.A05 == c32759Fb1.A02 ? 2 : 2147483646;
    }

    @Override // p000X.GSH
    public int minProtocolVersion(C32759Fb1 c32759Fb1) {
        C24750yX.A0G(c32759Fb1, 0);
        return 2;
    }

    @Override // p000X.GSH
    public boolean shouldCheckUserId() {
        return false;
    }
}
