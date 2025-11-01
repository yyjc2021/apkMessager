package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.4UV */
/* loaded from: classes3.dex */
public final class C4UV {
    public final C0M4 A00 = C271818c.A00(66069);
    public final C0M4 A01 = C271818c.A00(115532);

    public void A00(Context context, Intent intent, FbUserSession fbUserSession) {
        C40341pU c40341pU = (C40341pU) this.A00.get();
        C24750yX.A0G(fbUserSession, 0);
        if (C40341pU.A01(fbUserSession, c40341pU, "messenger_orca_800_live_location") != null) {
            ((C78873lZ) this.A01.get()).A00(intent, context);
        } else {
            C18960nH.A0E("LiveLocationForegroundServiceLauncher", "can not start foreground service due to invalid notification channel");
        }
    }
}
