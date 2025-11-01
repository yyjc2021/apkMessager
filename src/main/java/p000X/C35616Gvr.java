package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gvr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35616Gvr implements HOE {
    public final /* synthetic */ C34106G5n A00;

    public C35616Gvr(C34106G5n c34106G5n) {
        this.A00 = c34106G5n;
    }

    @Override // p000X.HOE
    public final void CBX() throws NumberFormatException {
        F4F f4f = this.A00.A09;
        Uri uriA0G = AbstractC93734aB.A0G("https://www.facebook.com/help/messenger-app/2258699540867663?ref=learn_more_message_settings");
        C140926iV c140926iVA0K = ECH.A0K(f4f.A0D);
        FbUserSession fbUserSession = f4f.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c140926iVA0K.A0M(f4f.requireContext(), uriA0G, fbUserSession, "ReachabilitySettingDeliveryFragment.openLearnMorePage");
    }
}
