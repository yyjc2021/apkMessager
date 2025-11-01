package p000X;

import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecPin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecSmartAuthPin;

/* loaded from: classes9.dex */
public final class OBH implements Runnable {
    public static final String __redex_internal_original_name = "AccountLoginActivity$4";
    public final /* synthetic */ AccountLoginActivity A00;
    public final /* synthetic */ EnumC46585MGs A01;

    public OBH(AccountLoginActivity accountLoginActivity, EnumC46585MGs enumC46585MGs) {
        this.A00 = accountLoginActivity;
        this.A01 = enumC46585MGs;
    }

    @Override // java.lang.Runnable
    public void run() {
        AccountLoginActivity accountLoginActivity = this.A00;
        AccountLoginSegueBase accountLoginSegueBase = accountLoginActivity.A05;
        if (accountLoginSegueBase != null) {
            if (!accountLoginActivity.A0D) {
                accountLoginActivity.A0E = true;
                accountLoginActivity.A0A = this.A01;
                return;
            }
            EnumC46585MGs enumC46585MGs = this.A01;
            AccountLoginSegueBase accountLoginSegueBaseA03 = accountLoginSegueBase.A03(enumC46585MGs);
            EnumC46585MGs enumC46585MGs2 = accountLoginActivity.A05.A01;
            if (accountLoginSegueBaseA03 == null) {
                C18960nH.A0N("AccountLoginActivity", "onTransitionToNewState: invalid transition, %s -> %s", enumC46585MGs2, enumC46585MGs);
                return;
            }
            C47919MqU c47919MqU = accountLoginActivity.A03;
            AnonymousClass066.A00(c47919MqU);
            if (C18N.A1W(C273418w.A0B(c47919MqU.A00), AbstractC37941kT.A0J)) {
                AccountLoginActivity.A1D(accountLoginActivity);
            }
            AccountLoginSegueBase accountLoginSegueBase2 = accountLoginActivity.A05;
            if ((accountLoginSegueBase2 instanceof AccountLoginSegueRecSmartAuthPin) || (accountLoginSegueBase2 instanceof AccountLoginSegueRecPin)) {
                C0X0 c0x0BH4 = accountLoginActivity.BH4();
                if (c0x0BH4.A0T() > 0) {
                    c0x0BH4.A0v();
                }
            }
            if (!accountLoginSegueBaseA03.A06(accountLoginActivity.A2g(), accountLoginActivity)) {
                accountLoginActivity.A06 = accountLoginActivity.A05;
            }
            int iA02 = accountLoginSegueBaseA03.A02();
            if (iA02 == 1) {
                NM3 nm3 = accountLoginActivity.A04;
                AnonymousClass066.A00(nm3);
                accountLoginActivity.A2g();
                nm3.A03(accountLoginSegueBaseA03);
                NM3 nm32 = accountLoginActivity.A04;
                AnonymousClass066.A00(nm32);
                nm32.A01();
                accountLoginActivity.finish();
                return;
            }
            if (iA02 != 2) {
                accountLoginActivity.A09 = accountLoginSegueBaseA03.A01;
                return;
            }
            NM3 nm33 = accountLoginActivity.A04;
            AnonymousClass066.A00(nm33);
            accountLoginActivity.A2g();
            nm33.A03(accountLoginSegueBaseA03);
            accountLoginActivity.A06 = accountLoginSegueBaseA03;
        }
    }
}
