package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.6k8 */
/* loaded from: classes4.dex */
public final class C141756k8 {
    public boolean A00;
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A02 = C273318u.A00(98344);

    public final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey) {
        if (((FbSharedPreferences) this.A01.A00.get()).Ac7(C1DM.A0G, false)) {
            return;
        }
        this.A00 = true;
        ((C5Rw) AbstractC272018e.A07(context, 99300)).A02(threadKey).A03(new C190788yZ(1, context, c0x0, fbUserSession, this));
    }
}
