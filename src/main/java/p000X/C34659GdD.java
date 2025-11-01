package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchUnreadMessageParams;
import redex.C$StoreFenceHelper;

/* renamed from: X.GdD */
/* loaded from: classes7.dex */
public final class C34659GdD implements CallerContextable {
    public static final String __redex_internal_original_name = "StellaFetchUnreadMessageIntentHandler";
    public final C0M4 A01 = ECK.A0P();
    public final C0M4 A00 = ECG.A0C();

    public C2AH A00(FbUserSession fbUserSession, ThreadKey threadKey, int i) {
        Bundle bundleA0G = C18N.A0G();
        FetchUnreadMessageParams fetchUnreadMessageParams = new FetchUnreadMessageParams();
        fetchUnreadMessageParams.A01 = threadKey;
        fetchUnreadMessageParams.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("fetchUnreadMessageParams", fetchUnreadMessageParams);
        C1EZ c1ezA04 = C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C34659GdD.class), (BlueServiceOperationFactory) this.A01.get(), C18M.A00(427), -134001421).A04();
        return ECI.A0o(this.A00, ECW.A00(this, 58), c1ezA04);
    }
}
