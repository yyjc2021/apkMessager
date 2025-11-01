package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gvs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35617Gvs implements HOE {
    public final /* synthetic */ C33978FzG A00;

    public C35617Gvs(C33978FzG c33978FzG) {
        this.A00 = c33978FzG;
    }

    @Override // p000X.HOE
    public final void CBX() throws NumberFormatException {
        String str;
        GBc gBc = this.A00.A00.A03;
        if (gBc != null) {
            F4E f4e = gBc.A0A;
            Uri uriA0G = AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/2258699540867663?ref=learn_more_message_settings");
            C140926iV c140926iVA0K = ECH.A0K(f4e.A07);
            FbUserSession fbUserSession = f4e.A00;
            if (fbUserSession != null) {
                c140926iVA0K.A0M(f4e.requireContext(), uriA0G, fbUserSession, "ReachabilitySettingsBaseFragment.openLearnMorePage");
                return;
            }
            str = "fbUserSession";
        } else {
            str = "presenter";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
