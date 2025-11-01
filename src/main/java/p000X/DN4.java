package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DN4 implements EAV {
    public final /* synthetic */ C23333B4d A00;

    public DN4(C23333B4d c23333B4d) {
        this.A00 = c23333B4d;
    }

    @Override // p000X.EAV
    public void BtD(String str) throws NumberFormatException {
        String str2;
        C24750yX.A0G(str, 0);
        C23333B4d c23333B4d = this.A00;
        C27809D5j c27809D5j = c23333B4d.A01;
        if (c27809D5j == null) {
            str2 = "actionHandler";
        } else {
            FbUserSession fbUserSession = c23333B4d.A00;
            if (fbUserSession != null) {
                C27809D5j.A00(fbUserSession, c27809D5j, str, "PYMK_MESSENGER_ONBOARDING_SIGN_IN", 9);
                return;
            }
            str2 = "fbUserSession";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAV
    public void CAS(String str) {
    }

    @Override // p000X.EAV
    public void CAY(C22614AoY c22614AoY, MigColorScheme migColorScheme) {
    }

    @Override // p000X.EAV
    public void CPl(C22614AoY c22614AoY, String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        C23333B4d c23333B4d = this.A00;
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23333B4d.A0F);
        String str2 = "fbUserSession";
        if (c23333B4d.A00 != null) {
            long j = Long.parseLong(str);
            C21D c21d = c23333B4d.A03;
            if (c21d == null) {
                str2 = "inboxPymkRepository";
            } else {
                c22833AsRA0R.A08("pymk_messenger_onboarding_app_launch", AbstractC22355AkG.A0s(c21d), j);
                C27809D5j c27809D5j = c23333B4d.A01;
                if (c27809D5j == null) {
                    str2 = "actionHandler";
                } else {
                    FbUserSession fbUserSession = c23333B4d.A00;
                    if (fbUserSession != null) {
                        C27809D5j.A01(fbUserSession, c27809D5j, str, "PYMK_MESSENGER_ONBOARDING_SIGN_IN", 9);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
