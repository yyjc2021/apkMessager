package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.util.TriState;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Npm */
/* loaded from: classes9.dex */
public final class C49513Npm implements InterfaceC93664a3 {
    public static final String[] A04 = {"user_storage_key", "accounts.limit(100){access_token}"};
    public static final String __redex_internal_original_name = "AuthenticatePageAccountMethod";
    public final C0M4 A02 = ECG.A0M();
    public final AnonymousClass497 A01 = (AnonymousClass497) C272118f.A01(65648);
    public final C0M4 A03 = C271818c.A00(68228);
    public final Context A00 = AbstractC272018e.A00();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("fields", TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, A04)), arrayListA0t);
        c864640tA0M.A0D = "authenticate";
        c864640tA0M.A0F = "me";
        c864640tA0M.A0J = arrayListA0t;
        c864640tA0M.A0E = "GET";
        return AbstractC44811L6q.A0B(c864640tA0M);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        String str = (String) obj;
        String strA0J = C0FA.A0J(ECG.A0h(c867842a).A0G("user_storage_key"), null);
        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(AbstractC93734aB.A0u(c867842a.A01(), "accounts"), "data");
        int i = 0;
        while (true) {
            if (i >= abstractC38141kxA0u.A08()) {
                break;
            }
            AbstractC38141kx abstractC38141kxA0E = abstractC38141kxA0u.A0E(i);
            if (abstractC38141kxA0E == null || !str.equals(AbstractC93744aC.A0q(abstractC38141kxA0E, "id", null))) {
                i++;
            } else {
                String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0u.A0E(i), "access_token", null);
                if (strA0q != null) {
                    Context context = this.A00;
                    FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
                    ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A07(context, 66264);
                    ViewerContext viewerContextBLm = this.A01.BLm();
                    if (!((C469524r) this.A03.get()).A04(fbUserSessionA0N) || viewerContextBLm == null) {
                        if (viewerContext != null && viewerContext.mIsPageContext) {
                            viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
                        }
                        viewerContextBLm = viewerContext;
                    }
                    return new AuthenticationResultImpl(new FacebookCredentials(str, strA0q, viewerContextBLm.mUserId, viewerContextBLm.mAuthToken, C18N.A1X(C18N.A0N(this.A02), 18298927209520154L) ? viewerContextBLm.mSessionCookiesString : null, null, null, null, viewerContextBLm.A00, false), TriState.UNSET, str, null, strA0J, null);
                }
            }
        }
        throw AnonymousClass001.A0L("User not authorized for page id");
    }
}
