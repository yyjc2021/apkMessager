package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.ModifyThreadParams;

/* renamed from: X.GdC */
/* loaded from: classes7.dex */
public final class C34658GdC implements CallerContextable {
    public static final String __redex_internal_original_name = "SaveThreadNameHelper";
    public final C273418w A00 = C273318u.A00(65947);

    public final C1EZ A00(FbUserSession fbUserSession, C34820Gfu c34820Gfu, ThreadKey threadKey, String str, String str2) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(fbUserSession, 0);
        bundleA0C.putParcelable("modifyThreadParams", new ModifyThreadParams(threadKey, null, null, null, str, str2, false, false, true, false));
        C1ER c1erA00 = C1EO.A00(bundleA0C, fbUserSession, CallerContext.A06(C34658GdC.class), ECH.A0A(this.A00), "modify_thread", 26292878);
        C24750yX.A0C(c1erA00);
        if (c34820Gfu != null) {
            c1erA00.A05(c34820Gfu);
        }
        return ECG.A09(c1erA00, true);
    }
}
