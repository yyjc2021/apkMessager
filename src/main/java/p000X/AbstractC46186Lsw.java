package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Params;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lsw */
/* loaded from: classes9.dex */
public abstract class AbstractC46186Lsw extends AbstractC46195Lt5 {
    public static final String __redex_internal_original_name = "AccountLoginRecBaseFragment";
    public NOy A00;
    public FbUserSession A01;
    public NOy A02;
    public InterfaceC50460OTs A03;
    public final C0M4 A06 = C271918d.A00(32885);
    public final MMk A05 = new C46211LtP(this, 6);
    public final C30841Pv A04 = AbstractC44812L6r.A0O();

    @Override // p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = ECJ.A09(this);
        MMk mMk = this.A05;
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, AbstractC44967LEr.A01(this), mMk, "account_recovery_send_code", "send_code", "accountRecoverySendCodeParamsKey", false);
        NOy.A03(nOy);
        this.A02 = nOy;
        NM3 nm3 = ((AbstractC44967LEr) this).A01;
        Context context = getContext();
        C46209LtN c46209LtN = new C46209LtN();
        ((MWQ) c46209LtN).A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c46209LtN.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NOy nOy2 = new NOy(this, nm3, c46209LtN, mMk, "account_recovery_validate_code", "confirm_code", "accountRecoveryValidateCodeParamsKey", false);
        NOy.A03(nOy2);
        this.A00 = nOy2;
    }

    public void A1e(String str) {
        ImmutableList immutableListA01;
        A1a();
        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02;
        AccountCandidateModel accountCandidateModel = accountLoginSegueRecBaseData.A02;
        if (accountCandidateModel != null) {
            int i = accountLoginSegueRecBaseData.A00;
            if (i == 1) {
                immutableListA01 = AbstractC44813L6s.A0S(accountCandidateModel.A04);
            } else if (i != 2) {
                return;
            } else {
                immutableListA01 = accountCandidateModel.A01();
            }
            this.A02.A06(new AccountRecoverySendConfirmationCodeMethod$Params(((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02).A02.f3498id, immutableListA01, "messenger_account_login"), str, 2132023203);
        }
    }

    public boolean A1f(String str, String str2, boolean z, boolean z2) {
        String str3 = str2;
        A1a();
        String str4 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02).A05;
        if (TextUtils.isEmpty(str4)) {
            str4 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02).A07;
        }
        if (((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02).A02 == null || TextUtils.isEmpty(str4)) {
            return false;
        }
        String str5 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) this).A02).A02.f3498id;
        int i = z2 ? 2132017818 : 2132023203;
        NOy nOy = this.A00;
        if (str2 == null) {
            str3 = "";
        }
        return nOy.A06(new AccountRecoveryValidateCodeMethod$Params(str5, str4, str3, z2 ? "google_sms_retriever" : "manual", z), str, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC44967LEr, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof InterfaceC50460OTs) {
            this.A03 = (InterfaceC50460OTs) context;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0022 A[PHI: r2
      0x0022: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v0 java.lang.String) binds: [B:30:0x0049, B:23:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        int iA02 = C0DX.A02(345973808);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            String str = "is_msite_sso_eligible";
            if (!intent.hasExtra("is_msite_sso_eligible") || !AbstractC44811L6q.A1Z("is_msite_sso_eligible", intent)) {
                str = "is_msite_sso_uri";
                if (intent.hasExtra("is_msite_sso_uri")) {
                    C83943vC c83943vC = (C83943vC) this.A06.get();
                    AnonymousClass066.A00(this.A01);
                    if (c83943vC.A00(intent.getStringExtra("is_msite_sso_uri"), intent)) {
                        intent.removeExtra(str);
                    }
                }
            }
        }
        C0DX.A08(-645559050, iA02);
    }
}
