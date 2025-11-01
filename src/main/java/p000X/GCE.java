package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class GCE {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = AbstractC22354AkF.A0C();

    public final void A00(ThreadKey threadKey, boolean z) {
        C24750yX.A0G(threadKey, 0);
        String str = ((FbUserSessionImpl) C273418w.A05(this.A01)).A00;
        C28051Cd c28051Cd = C1DM.A08;
        String strEncode = Uri.encode(threadKey.toString());
        C28061Ce c28061Ce = C1DM.A7U;
        C24750yX.A0F(strEncode);
        C18P.A14(this.A00.A00, C28061Ce.A01.A03(c28061Ce.A06(strEncode).A06("/reactions_muted"), str), z);
    }

    public final boolean A01(ThreadKey threadKey) {
        String str = ((FbUserSessionImpl) C273418w.A05(this.A01)).A00;
        C28051Cd c28051Cd = C1DM.A08;
        String strEncode = Uri.encode(threadKey.toString());
        C28061Ce c28061Ce = C1DM.A7U;
        C24750yX.A0F(strEncode);
        C28061Ce c28061CeA03 = C28061Ce.A01.A03(c28061Ce.A06(strEncode).A06("/reactions_muted"), str);
        C0M4 c0m4 = this.A00.A00;
        boolean zBRj = C18N.A0R(c0m4).BRj(c28061CeA03);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        if (zBRj) {
            return fbSharedPreferences.Ac7(c28061CeA03, false);
        }
        return fbSharedPreferences.Ac7(C18O.A0K(C1DM.A3S.A06(Uri.encode(threadKey.toString())), "/reactions_muted"), false);
    }
}
