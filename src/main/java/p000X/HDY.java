package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.SwitchAccountActivity;

/* loaded from: classes7.dex */
public final class HDY implements Runnable {
    public static final String __redex_internal_original_name = "SwitchAccountActivity$fetchIGSSOFromAccountSwitcherAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ SwitchAccountActivity A01;
    public final /* synthetic */ ED8 A02;

    public HDY(FbUserSession fbUserSession, SwitchAccountActivity switchAccountActivity, ED8 ed8) {
        this.A01 = switchAccountActivity;
        this.A00 = fbUserSession;
        this.A02 = ed8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SwitchAccountActivity switchAccountActivity = this.A01;
        C28051Cd c28051Cd = SwitchAccountActivity.A0G;
        C2AC c2acA00 = ((N24) C273418w.A0D(switchAccountActivity.A03)).A00(this.A00);
        C273418w.A0J(switchAccountActivity.A04, this.A02, c2acA00);
    }
}
