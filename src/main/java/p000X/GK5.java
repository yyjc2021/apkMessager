package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GK5 {
    public static final CallerContext A03 = CallerContext.A0B("EphemeralMediaOptimisticWriteHelper");
    public final C273418w A00 = C273318u.A00(65947);
    public final C273418w A02 = AbstractC165607oQ.A0J();
    public final C273418w A01 = ECF.A0b();

    public final void A00(FbUserSession fbUserSession, EphemeralMediaState ephemeralMediaState, ThreadKey threadKey, ImmutableList immutableList) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, immutableList);
        if (C0DB.A00(immutableList)) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putStringArrayList("updated_attachments_list", AnonymousClass001.A0v(immutableList));
            ECF.A1K(bundleA0G, threadKey);
            bundleA0G.putString("updated_view_state", ephemeralMediaState.toString());
            C1EZ c1ezA09 = ECG.A09(C1EO.A01(bundleA0G, fbUserSession, A03, ECH.A0A(this.A00), C18M.A00(605), 0, 486085985), zA0Q);
            C273418w.A0J(this.A02, new H8B(fbUserSession, this), c1ezA09);
        }
    }
}
