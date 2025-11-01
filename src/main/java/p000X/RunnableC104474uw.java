package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.4uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC104474uw implements Runnable {
    public static final String __redex_internal_original_name = "PeerProcessManagerImpl$3";
    public final /* synthetic */ C104434us A00;

    public RunnableC104474uw(C104434us c104434us) {
        this.A00 = c104434us;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent;
        C104434us c104434us = this.A00;
        if (c104434us.A0E) {
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) c104434us.A0D.get());
            String str = fbUserSessionImpl.A00;
            if (fbUserSessionImpl.A04 || (intent = c104434us.A00) == null) {
                return;
            } else {
                intent.putExtra("__KEY_LOGGED_USER_ID__", str);
            }
        }
        C104434us.A03(c104434us);
        c104434us.A01.postDelayed(c104434us.A08, 1000L);
    }
}
