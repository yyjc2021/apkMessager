package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;

/* loaded from: classes9.dex */
public final class OBJ implements Runnable {
    public static final String __redex_internal_original_name = "AccountLoginSplashFragment$13";
    public final /* synthetic */ AccountRecoverySearchAccountMethodParams A00;
    public final /* synthetic */ C46178Lso A01;

    public OBJ(AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams, C46178Lso c46178Lso) {
        this.A01 = c46178Lso;
        this.A00 = accountRecoverySearchAccountMethodParams;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46178Lso c46178Lso = this.A01;
        C28051Cd c28051Cd = C46178Lso.A0W;
        NOy nOy = c46178Lso.A01;
        if (nOy != null) {
            nOy.A06(this.A00, "sso_like_oauth_search", 0);
            AbstractC44812L6r.A0a(c46178Lso.A07, c46178Lso).A0F(EnumC46611MHt.A35, null);
        }
    }
}
