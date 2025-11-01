package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* loaded from: classes7.dex */
public final class F5A extends AbstractC35722Gzq {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        String str;
        C35780H1w c35780H1w = (C35780H1w) C32393FEv.A00((C32393FEv) c34199GCc.A02, 91);
        FbUserSession fbUserSession = this.A01;
        if (!((FbUserSessionImpl) fbUserSession).A02.equals(c35780H1w.fbid.toString())) {
            C18960nH.A0G("DeltaGlobalNotificationSettingControlHandler", "Delta not for the current logged in user is received.");
        }
        EnumC32547FOx enumC32547FOx = c35780H1w.type;
        if (enumC32547FOx != null) {
            int iOrdinal = enumC32547FOx.ordinal();
            if (iOrdinal == 0) {
                Long l = c35780H1w.globalMuteUntil;
                if (!C18P.A1Q(98344)) {
                    if (l == null) {
                        C18960nH.A0G("DeltaGlobalNotificationSettingControlHandler", "Expect a nonnull global mute until value for non-page user");
                        return;
                    }
                    C48c c48cA0V = C18P.A0V(this.A02);
                    c48cA0V.CkB(C1DM.A4a, l.longValue());
                    c48cA0V.commit();
                    ((C100874nQ) this.A03.get()).A00(fbUserSession);
                    return;
                }
            } else if (iOrdinal != 1) {
                str = "Global notification setting control type is not supported";
            } else if (!C18P.A1Q(98344)) {
                return;
            }
            ((C32905FeV) this.A04.get()).A00(fbUserSession);
            return;
        }
        str = "Global notification setting control type can't be null";
        C18960nH.A0E("DeltaGlobalNotificationSettingControlHandler", str);
    }
}
