package p000X;

import android.os.Handler;
import com.facebook.account.twofac.protocol.CheckApprovedMachineParams;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.proxygen.LigerSamplePolicy;

/* loaded from: classes9.dex */
public final class O85 implements Runnable {
    public static final String __redex_internal_original_name = "AccountLoginTwoFacAuthFragment$5";
    public final /* synthetic */ C46191Lt1 A00;

    public O85(C46191Lt1 c46191Lt1) {
        this.A00 = c46191Lt1;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46191Lt1 c46191Lt1 = this.A00;
        LoginErrorData loginErrorData = ((AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02).A00;
        AnonymousClass066.A00(loginErrorData);
        long j = loginErrorData.A00;
        String strA11 = loginErrorData.A06;
        if (strA11 == null) {
            C48310Mz3 c48310Mz3 = c46191Lt1.A05;
            AnonymousClass066.A00(c48310Mz3);
            strA11 = AbstractC44812L6r.A11(c48310Mz3.A00);
        }
        NOy nOy = c46191Lt1.A04;
        CheckApprovedMachineParams checkApprovedMachineParams = new CheckApprovedMachineParams();
        checkApprovedMachineParams.A00 = j;
        checkApprovedMachineParams.A01 = strA11;
        nOy.A06(checkApprovedMachineParams, null, 0);
        Handler handler = c46191Lt1.A00;
        AnonymousClass066.A00(handler);
        handler.postDelayed(c46191Lt1.A0D, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }
}
