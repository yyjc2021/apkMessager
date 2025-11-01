package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GFZ {
    public static final ThreadKey A00(FbUserSession fbUserSession, InterfaceC36419HRz interfaceC36419HRz) {
        C24750yX.A0G(fbUserSession, 0);
        if (interfaceC36419HRz instanceof EYC) {
            return ThreadKey.A0N(AbstractC22358AkJ.A0B(((EYC) interfaceC36419HRz).A06), AbstractC22355AkG.A06(fbUserSession));
        }
        throw C18N.A0k();
    }
}
