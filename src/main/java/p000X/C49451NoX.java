package p000X;

import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.util.TriState;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoX */
/* loaded from: classes9.dex */
public final class C49451NoX implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticatePageAdminMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("fields", "user_storage_key"), arrayListA0t);
        c864640tA0M.A0D = "authenticate";
        c864640tA0M.A0F = "me";
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A0E = "GET";
        return AbstractC44811L6q.A0B(c864640tA0M);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        String strA0q = AbstractC93744aC.A0q(ECG.A0h(c867842a), "user_storage_key", null);
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
        String str = viewerContext.mUserId;
        return new AuthenticationResultImpl(new FacebookCredentials(str, viewerContext.mAuthToken, null, null, viewerContext.mSessionCookiesString, viewerContext.mSessionSecret, viewerContext.mSessionKey, viewerContext.mUsername, viewerContext.A00, false), TriState.UNSET, str, null, strA0q, null);
    }
}
