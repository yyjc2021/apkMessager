package p000X;

import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;

/* loaded from: classes9.dex */
public final class OBI implements Runnable {
    public static final String __redex_internal_original_name = "AccountLoginCredentialsFragment$8";
    public final /* synthetic */ AccountRecoverySearchAccountMethodParams A00;
    public final /* synthetic */ C46193Lt3 A01;

    public OBI(AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams, C46193Lt3 c46193Lt3) {
        this.A01 = c46193Lt3;
        this.A00 = accountRecoverySearchAccountMethodParams;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46193Lt3 c46193Lt3 = this.A01;
        C28051Cd c28051Cd = C46193Lt3.A0x;
        NOy nOy = c46193Lt3.A05;
        if (nOy != null) {
            nOy.A06(this.A00, "auto_identification_device_email_search_account", 2132018857);
        }
    }
}
