package p000X;

import android.os.Bundle;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueClearCheckpoint;

/* renamed from: X.Lsq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46180Lsq extends AbstractC46181Lsr implements CallerContextable {
    public static final String __redex_internal_original_name = "AccountLoginClearCheckpointFragment";
    public NOy A00;
    public final MMk A01 = new C46211LtP(this, 1);

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        NOy nOy = new NOy(this, super.A01, AbstractC44967LEr.A01(this), this.A01, "auth_password", "auth_operation", "passwordCredentials", false);
        NOy.A03(nOy);
        this.A00 = nOy;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-232476291);
        super.onResume();
        AccountLoginSegueClearCheckpoint accountLoginSegueClearCheckpoint = (AccountLoginSegueClearCheckpoint) this.A02;
        this.A00.A06(new PasswordCredentials(accountLoginSegueClearCheckpoint.A01, accountLoginSegueClearCheckpoint.A00, C0RG.A0P, "login"), "action_auth_with_credentials", 2132017811);
        C0DX.A08(-1939703468, iA02);
    }
}
