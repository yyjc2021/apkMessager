package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* renamed from: X.F4l */
/* loaded from: classes7.dex */
public final class C32186F4l extends GSH {
    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 0);
        return ECF.A18(GSH.success(String.valueOf(((AnonymousClass466) AbstractC272018e.A07(context, 67062)).A01())));
    }

    @Override // p000X.GSH
    public boolean shouldCheckUserId() {
        return false;
    }
}
