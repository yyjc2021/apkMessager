package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchResult;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethod$Result;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.accountrecovery.MessengerAccountRecoveryActivity;
import com.facebook.orca.R;
import com.facebook.payments.p2p.general.input.DeclinePayDialogFragment;

/* renamed from: X.La2, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45218La2 extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f2750$t;
    public final Object A00;

    public C45218La2(Object obj, int i) {
        this.f2750$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        String str;
        MessengerAccountRecoveryActivity messengerAccountRecoveryActivity;
        LSo lSo;
        switch (this.f2750$t) {
            case 0:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult != null) {
                    Object objA09 = operationResult.A09();
                    C24750yX.A0K(objA09, "null cannot be cast to non-null type com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchResult");
                    PasswordEncryptionKeyFetchResult passwordEncryptionKeyFetchResult = (PasswordEncryptionKeyFetchResult) objA09;
                    C47877Mpm c47877Mpm = (C47877Mpm) this.A00;
                    C48120Mu5 c48120Mu5 = new C48120Mu5(passwordEncryptionKeyFetchResult.mKeyId, passwordEncryptionKeyFetchResult.mPublicKey, passwordEncryptionKeyFetchResult.mSecondsToLive);
                    NOB nob = c47877Mpm.A00;
                    if (c48120Mu5.A00 >= 0 && (str = c48120Mu5.A03) != null && str.length() != 0) {
                        nob.A01.A01(c48120Mu5);
                    }
                    NOB.A06.set(false);
                    return;
                }
                return;
            case 1:
                LTO lto = (LTO) this.A00;
                if (lto.A1V()) {
                    LTO.A02(lto, false);
                    return;
                }
                return;
            case 2:
                OperationResult operationResult2 = (OperationResult) obj;
                LTR ltr = (LTR) this.A00;
                AccountRecoverySearchAccountMethod$Result accountRecoverySearchAccountMethod$Result = operationResult2 == null ? null : (AccountRecoverySearchAccountMethod$Result) operationResult2.A0A();
                if (ltr.A1V()) {
                    if (accountRecoverySearchAccountMethod$Result == null || accountRecoverySearchAccountMethod$Result.A00().size() == 0) {
                        AbstractC44813L6s.A13(ltr, 8, 0);
                        LTR.A01(ltr);
                        return;
                    }
                    InterfaceC50411ORm interfaceC50411ORm = ltr.A06;
                    if (interfaceC50411ORm != null) {
                        messengerAccountRecoveryActivity = (MessengerAccountRecoveryActivity) interfaceC50411ORm;
                        if (accountRecoverySearchAccountMethod$Result.A00().size() != 1) {
                            LSo lSo2 = (LSo) messengerAccountRecoveryActivity.BH4().A0X(R.id._name_removed__res_0x7f0b0e37);
                            if (lSo2 == null) {
                                LSo lSo3 = new LSo();
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable("account_search_result", accountRecoverySearchAccountMethod$Result);
                                lSo3.setArguments(bundleA0G);
                                lSo3.A01 = messengerAccountRecoveryActivity;
                                lSo = lSo3;
                                break;
                            } else {
                                lSo2.A00 = accountRecoverySearchAccountMethod$Result;
                                C37500Hrv c37500Hrv = lSo2.A02;
                                c37500Hrv.A04 = accountRecoverySearchAccountMethod$Result.A00();
                                c37500Hrv.A07();
                                return;
                            }
                        } else {
                            messengerAccountRecoveryActivity.BnN((AccountCandidateModel) C18N.A0p(accountRecoverySearchAccountMethod$Result.A00()));
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 3:
                LTQ ltq = (LTQ) this.A00;
                InterfaceC50412ORn interfaceC50412ORn = ltq.A06;
                if (interfaceC50412ORn != null) {
                    AccountCandidateModel accountCandidateModel = ltq.A02;
                    C06D.A02(accountCandidateModel);
                    messengerAccountRecoveryActivity = (MessengerAccountRecoveryActivity) interfaceC50412ORn;
                    messengerAccountRecoveryActivity.A03 = ltq.A09;
                    LTO lto2 = (LTO) messengerAccountRecoveryActivity.BH4().A0X(R.id._name_removed__res_0x7f0b0e35);
                    if (lto2 == null) {
                        LTO lto3 = new LTO();
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putParcelable("selected_account", accountCandidateModel);
                        bundleA0G2.putBoolean("sent_via_email", messengerAccountRecoveryActivity.A03);
                        bundleA0G2.putBoolean("extra_from_switch_account", messengerAccountRecoveryActivity.A02);
                        lto3.setArguments(bundleA0G2);
                        lto3.A04 = messengerAccountRecoveryActivity;
                        lSo = lto3;
                        break;
                    } else {
                        boolean z = messengerAccountRecoveryActivity.A03;
                        lto2.A01 = accountCandidateModel;
                        lto2.A08 = z;
                        LTO.A01(lto2);
                        return;
                    }
                } else {
                    return;
                }
            case 4:
                C47809Moc c47809Moc = ((DeclinePayDialogFragment) this.A00).A01;
                if (c47809Moc != null) {
                    ((M2K) c47809Moc.A00.A00).A00.A05(new C47959MrA(null, C0RG.A00));
                    return;
                }
                return;
            default:
                AbstractC48678NGv abstractC48678NGv = ((C49755Nxi) this.A00).A0I;
                if (abstractC48678NGv != null) {
                    AbstractC48678NGv.A01(abstractC48678NGv);
                    return;
                }
                return;
        }
        AbstractC44812L6r.A1M(AbstractC22357AkI.A0F(messengerAccountRecoveryActivity), lSo, R.id._name_removed__res_0x7f0b0042);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        int i;
        String strA04;
        switch (this.f2750$t) {
            case 0:
                C24750yX.A0G(serviceException, 0);
                NOB.A06.set(false);
                break;
            case 1:
                LTO lto = (LTO) this.A00;
                if (lto.A1V()) {
                    LTO.A02(lto, false);
                    break;
                }
                break;
            case 2:
                LTR ltr = (LTR) this.A00;
                if (ltr.A1V()) {
                    AbstractC44813L6s.A13(ltr, 8, 0);
                    if (serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE) {
                        ltr.A08 = true;
                    }
                    LTR.A01(ltr);
                    break;
                }
                break;
            case 3:
                LTQ ltq = (LTQ) this.A00;
                if (ltq.A1V()) {
                    ltq.A00.setVisibility(8);
                    ltq.A04.setVisibility(0);
                    ltq.A05.setVisibility(0);
                    ltq.A01.setVisibility(0);
                    if (serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE) {
                        i = 2132029680;
                    } else {
                        Throwable th = serviceException.result.errorThrowable;
                        if (th instanceof C79183m8) {
                            strA04 = ((C79183m8) th).result.A04();
                            C41804Jnv c41804Jnv = new C41804Jnv(ltq.requireContext());
                            c41804Jnv.A0B(strA04);
                            c41804Jnv.A08(null, ltq.getString(2132021612));
                            c41804Jnv.A01();
                            break;
                        } else {
                            i = 2132029665;
                        }
                    }
                    strA04 = ltq.getString(i);
                    C41804Jnv c41804Jnv2 = new C41804Jnv(ltq.requireContext());
                    c41804Jnv2.A0B(strA04);
                    c41804Jnv2.A08(null, ltq.getString(2132021612));
                    c41804Jnv2.A01();
                }
                break;
            case 4:
                if (serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE) {
                    DeclinePayDialogFragment declinePayDialogFragment = (DeclinePayDialogFragment) this.A00;
                    FbUserSession fbUserSession = declinePayDialogFragment.A00;
                    Context contextA04 = AbstractC44810L6p.A04(declinePayDialogFragment, fbUserSession);
                    C24750yX.A0G(fbUserSession, 0);
                    AbstractC48732NOf.A02(contextA04, AbstractC48732NOf.A00);
                    break;
                }
                break;
        }
    }
}
