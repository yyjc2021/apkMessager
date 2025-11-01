package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Result;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.accountrecovery.MessengerAccountRecoveryActivity;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;

/* renamed from: X.La4, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45220La4 extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f2752$t;
    public final Object A00;
    public final String A01;

    public C45220La4(String str, Object obj, int i) {
        this.f2752$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        if (this.f2752$t == 0) {
            LTO lto = (LTO) this.A00;
            InterfaceC50410ORl interfaceC50410ORl = lto.A04;
            if (interfaceC50410ORl != null) {
                AccountCandidateModel accountCandidateModel = lto.A01;
                Preconditions.checkNotNull(accountCandidateModel);
                String str = accountCandidateModel.f3498id;
                String str2 = this.A01;
                MessengerAccountRecoveryActivity messengerAccountRecoveryActivity = (MessengerAccountRecoveryActivity) interfaceC50410ORl;
                messengerAccountRecoveryActivity.A00 = str;
                messengerAccountRecoveryActivity.A01 = str2;
                if (messengerAccountRecoveryActivity.BH4().A0X(R.id._name_removed__res_0x7f0b0e49) == null) {
                    LSj lSj = new LSj();
                    lSj.A00 = messengerAccountRecoveryActivity;
                    AbstractC44812L6r.A1M(AbstractC22357AkI.A0F(messengerAccountRecoveryActivity), lSj, R.id._name_removed__res_0x7f0b0042);
                    return;
                }
                return;
            }
            return;
        }
        OperationResult operationResult = (OperationResult) obj;
        LTP ltp = (LTP) this.A00;
        if (ltp.A01 != null) {
            AccountRecoveryValidateCodeMethod$Result accountRecoveryValidateCodeMethod$Result = (AccountRecoveryValidateCodeMethod$Result) operationResult.A0A();
            String str3 = accountRecoveryValidateCodeMethod$Result == null ? null : accountRecoveryValidateCodeMethod$Result.mId;
            Object obj2 = ltp.A01;
            String str4 = this.A01;
            FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) obj2;
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("account_user_id", str3);
            intentA03.putExtra("account_password", str4);
            fbFragmentActivity.setResult(-1, intentA03);
            fbFragmentActivity.finish();
            Preconditions.checkNotNull(accountRecoveryValidateCodeMethod$Result);
            if ("smartlock_save_after_ar".equals(accountRecoveryValidateCodeMethod$Result.mSmartLockSaveAfterPwResetGroup)) {
                AbstractC44810L6p.A0J(ltp.A0B).A0C(EnumC46611MHt.A0z);
                ((C48251My1) ltp.A0C.get()).A00(null, str4);
            }
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        C41804Jnv c41804Jnv;
        String string;
        DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA01;
        String string2;
        int i;
        String string3;
        if (this.f2752$t != 0) {
            LTP ltp = (LTP) this.A00;
            if (ltp.A1V()) {
                LTP.A03(ltp, false);
                if (serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE) {
                    string2 = ltp.getString(2132029680);
                    i = 2132029679;
                } else {
                    Throwable th = serviceException.result.errorThrowable;
                    if (th instanceof C79183m8) {
                        string2 = ((C79183m8) th).result.A04();
                        string3 = null;
                        LTP.A02(ltp, string2, string3);
                        return;
                    }
                    string2 = ltp.getString(2132029705);
                    i = 2132029832;
                }
                string3 = ltp.getString(i);
                LTP.A02(ltp, string2, string3);
                return;
            }
            return;
        }
        LTO lto = (LTO) this.A00;
        if (lto.A1V()) {
            LTO.A02(lto, false);
            EnumC37701k2 enumC37701k2 = serviceException.errorCode;
            EnumC37701k2 enumC37701k22 = EnumC37701k2.CONNECTION_FAILURE;
            Context contextRequireContext = lto.requireContext();
            if (enumC37701k2 == enumC37701k22) {
                c41804Jnv = new C41804Jnv(contextRequireContext);
                c41804Jnv.A03(2132029680);
                string = lto.getString(2132021612);
                dialogInterfaceOnClickListenerC48749NQvA01 = null;
            } else {
                c41804Jnv = new C41804Jnv(contextRequireContext);
                c41804Jnv.A03(2132029664);
                string = lto.getString(2132021612);
                dialogInterfaceOnClickListenerC48749NQvA01 = DialogInterfaceOnClickListenerC48749NQv.A01(this, 15);
            }
            c41804Jnv.A08(dialogInterfaceOnClickListenerC48749NQvA01, string);
            c41804Jnv.A01();
        }
    }
}
