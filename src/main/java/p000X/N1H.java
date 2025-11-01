package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.login.p006ui.FirstPartySsoFragment;
import com.facebook.auth.login.p006ui.LogoutFragment;
import com.facebook.auth.login.p006ui.PasswordCredentialsFragment;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.contacts.upload.ContactsUploadRunner;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.messaging.accountswitch.fragment.OneClickAddAccountDialogFragment;
import com.facebook.messaging.accountswitch.fragment.SsoDialogFragment;
import com.facebook.messaging.accountswitch.fragment.SwitchSavedAccountDialogFragment;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.messaging.phoneconfirmation.protocol.CheckConfirmationCodeResult;
import com.facebook.messaging.phoneconfirmation.protocol.PhoneNumberParam;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.messaging.zombification.PhoneReconfirmationConfirmNumberFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationLoginFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationReactivatingAccountFragment;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.user.model.User;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;

/* loaded from: classes9.dex */
public abstract class N1H {
    public static void A00(LL8 ll8, Object obj, int i) {
        ll8.A00 = new C45214LZy(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(OperationResult operationResult) {
        Bundle bundleA0G;
        Class cls;
        RecoveredAccount recoveredAccount;
        Intent intentA08;
        String str;
        String string;
        String string2;
        LogoutFragment logoutFragment;
        if (this instanceof C45214LZy) {
            C45214LZy c45214LZy = (C45214LZy) this;
            switch (c45214LZy.f2749$t) {
                case 0:
                    LogoutFragment logoutFragment2 = (LogoutFragment) c45214LZy.A00;
                    C46960MYe c46960MYe = logoutFragment2.A01;
                    AnonymousClass066.A00(c46960MYe);
                    AnonymousClass066.A00(logoutFragment2.A02);
                    c46960MYe.A01();
                    intentA08 = AnonymousClass001.A08("com.facebook.orca.login.AuthStateMachineMonitor.LOGOUT_COMPLETE");
                    Bundle bundle = logoutFragment2.mArguments;
                    if (bundle != null) {
                        intentA08.putExtra("com.facebook.orca.login.AuthStateMachineMonitor.EXTRAS", bundle.getBundle("logout_extras"));
                    }
                    ECF.A0y(logoutFragment2.A05).flowEndSuccess(logoutFragment2.A00);
                    logoutFragment = logoutFragment2;
                    logoutFragment.A1Y(intentA08);
                    return;
                case 1:
                    PasswordCredentialsFragment passwordCredentialsFragment = (PasswordCredentialsFragment) c45214LZy.A00;
                    LZ3 lz3 = new LZ3(passwordCredentialsFragment.requireContext(), 0);
                    lz3.A00 = 0;
                    Iterator it = lz3.iterator();
                    if (!it.hasNext()) {
                        C46960MYe c46960MYe2 = passwordCredentialsFragment.A02;
                        AnonymousClass066.A00(passwordCredentialsFragment.A03);
                        c46960MYe2.A00();
                        intentA08 = AnonymousClass001.A08("com.facebook.orca.login.AuthStateMachineMonitor.AUTH_COMPLETE");
                        logoutFragment = passwordCredentialsFragment;
                        logoutFragment.A1Y(intentA08);
                        return;
                    }
                    AbstractC44815L6u.A1R(it);
                    break;
                case 2:
                    N1H n1h = ((LL8) c45214LZy.A00).A00;
                    if (n1h != null) {
                        n1h.A01(operationResult);
                        return;
                    }
                    return;
                case 3:
                    NOy nOy = (NOy) c45214LZy.A00;
                    if (nOy.A02) {
                        NOy.A01(operationResult, nOy);
                        return;
                    } else {
                        nOy.A00 = operationResult;
                        nOy.A04 = true;
                        return;
                    }
                case 4:
                    LT7 lt7 = (LT7) c45214LZy.A00;
                    if (lt7.isAdded()) {
                        AnonymousClass066.A00(lt7.A01);
                        Context contextA04 = AbstractC44810L6p.A04(lt7, lt7.A01);
                        boolean z = lt7.A06.A04;
                        DialogInterface.OnDismissListener onDismissListener = lt7.A0C;
                        C24750yX.A0G(contextA04, 1);
                        String strA0t = C18N.A0t(contextA04, 2132018603);
                        if (z) {
                            string = contextA04.getString(2132021623);
                            string2 = contextA04.getString(2132021622);
                        } else {
                            string = contextA04.getString(2132021615);
                            string2 = C18O.A0f(contextA04, strA0t, 2132021614);
                        }
                        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(contextA04);
                        c23061AwOA0b.A0P(string);
                        c23061AwOA0b.A0J(string2);
                        c23061AwOA0b.A0A(NQo.A00);
                        if (onDismissListener != null) {
                            c23061AwOA0b.A0H(onDismissListener);
                        }
                        AbstractC22355AkG.A17(c23061AwOA0b);
                        return;
                    }
                    return;
                case 5:
                    BaseLoadingActionDialogFragment baseLoadingActionDialogFragment = (BaseLoadingActionDialogFragment) c45214LZy.A00;
                    if (baseLoadingActionDialogFragment.A08 != null) {
                        if (baseLoadingActionDialogFragment instanceof SsoDialogFragment) {
                            SsoDialogFragment ssoDialogFragment = (SsoDialogFragment) baseLoadingActionDialogFragment;
                            boolean z2 = ssoDialogFragment.A03;
                            NPK npkA0b = AbstractC44812L6r.A0b(ssoDialogFragment.A0D);
                            if (z2) {
                                npkA0b.A09(EnumC46611MHt.A0Y);
                            } else {
                                npkA0b.A0H(EnumC46611MHt.A3W, ssoDialogFragment.A01);
                            }
                        } else if (baseLoadingActionDialogFragment instanceof SwitchSavedAccountDialogFragment) {
                            SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = (SwitchSavedAccountDialogFragment) baseLoadingActionDialogFragment;
                            if (switchSavedAccountDialogFragment.A0B.A00.Ac4(18312284556385480L)) {
                                CheckBox checkBox = switchSavedAccountDialogFragment.A00;
                                if (checkBox == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C18N.A1I(C273418w.A0A(switchSavedAccountDialogFragment.A0E), C30721Ph.A03, checkBox.isChecked());
                            }
                        } else if (baseLoadingActionDialogFragment instanceof OneClickAddAccountDialogFragment) {
                            OneClickAddAccountDialogFragment oneClickAddAccountDialogFragment = (OneClickAddAccountDialogFragment) baseLoadingActionDialogFragment;
                            if (oneClickAddAccountDialogFragment.A00 != null) {
                                NPK npkA0b2 = AbstractC44812L6r.A0b(oneClickAddAccountDialogFragment.A0D);
                                EnumC46611MHt enumC46611MHt = EnumC46611MHt.A3r;
                                String str2 = oneClickAddAccountDialogFragment.A01;
                                AuthIdentifyUserResult authIdentifyUserResult = oneClickAddAccountDialogFragment.A00;
                                if (authIdentifyUserResult == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                npkA0b2.A0L(enumC46611MHt, str2, authIdentifyUserResult.A03);
                            }
                        } else if (baseLoadingActionDialogFragment instanceof AddAccountDialogFragment) {
                            AddAccountDialogFragment addAccountDialogFragment = (AddAccountDialogFragment) baseLoadingActionDialogFragment;
                            if (!addAccountDialogFragment.A0G.A00.Ac4(18312284556385480L)) {
                                if (addAccountDialogFragment.A09) {
                                    AbstractC22359AkK.A1Q(C273418w.A0A(addAccountDialogFragment.A0B), AddAccountDialogFragment.A0I);
                                }
                                if (addAccountDialogFragment.A06 != null) {
                                    EditText editText = addAccountDialogFragment.A03;
                                    if (editText == null) {
                                        str = "usernameInput";
                                    } else {
                                        String strA0p = AbstractC22356AkH.A0p(editText);
                                        EditText editText2 = addAccountDialogFragment.A02;
                                        if (editText2 == null) {
                                            str = "passwordInput";
                                        } else {
                                            String strA0p2 = AbstractC22356AkH.A0p(editText2);
                                            N2V n2v = addAccountDialogFragment.A06;
                                            if (n2v == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            ((C48251My1) C272118f.A01(132345)).A00(strA0p, strA0p2);
                                            C48c c48cA0V = C18P.A0V(n2v.A03);
                                            c48cA0V.Ck8(AbstractC37941kT.A0L, 0);
                                            c48cA0V.commit();
                                            n2v.A01.A00("login_success");
                                        }
                                    }
                                    C24750yX.A0O(str);
                                    break;
                                }
                            } else {
                                CheckBox checkBox2 = addAccountDialogFragment.A01;
                                if (checkBox2 == null) {
                                    str = "requirePasswordCheckbox";
                                    C24750yX.A0O(str);
                                } else {
                                    C18N.A1I(C273418w.A0A(((BaseLoadingActionDialogFragment) addAccountDialogFragment).A0E), C30721Ph.A03, checkBox2.isChecked());
                                    if (addAccountDialogFragment.A09) {
                                    }
                                    if (addAccountDialogFragment.A06 != null) {
                                    }
                                }
                            }
                        }
                        C34368GKe c34368GKe = baseLoadingActionDialogFragment.A07;
                        if (c34368GKe == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c34368GKe.A02("_op_success", baseLoadingActionDialogFragment.AYw(), null);
                        AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = (AccountSwitchingAuthenticationResult) operationResult.A09();
                        Intent intentA082 = AnonymousClass001.A08(ECE.A00(142));
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putParcelable(ECE.A00(133), accountSwitchingAuthenticationResult);
                        bundleA0G2.putString("operation_type", baseLoadingActionDialogFragment.A0A);
                        intentA082.putExtras(bundleA0G2);
                        C34425GQr c34425GQr = baseLoadingActionDialogFragment.A08;
                        if (c34425GQr == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c34425GQr.A05(intentA082);
                        return;
                    }
                    return;
                case 6:
                    ConfirmPhoneFragment confirmPhoneFragment = (ConfirmPhoneFragment) c45214LZy.A00;
                    String str3 = confirmPhoneFragment.A0F;
                    if ("messenger_android_pna".equals(str3) || "messenger_android_pnu".equals(str3) || "messenger_android_pna_device_prefill".equals(str3)) {
                        ECH.A1T(ECF.A10(confirmPhoneFragment.A0M), 2132024975);
                    }
                    N3U n3u = confirmPhoneFragment.A07;
                    AbstractC44814L6t.A1G(confirmPhoneFragment, n3u);
                    n3u.A04("confirm_phone_result", RegularImmutableMap.A03);
                    confirmPhoneFragment.A0O.A04("confirm_phone", "phone_confirmation_confirm_code_success");
                    C48395N2m c48395N2m = confirmPhoneFragment.A0P;
                    AnonymousClass066.A00(confirmPhoneFragment.A03);
                    c48395N2m.A02(C0RG.A01);
                    confirmPhoneFragment.A1e(null, "nux_phone_confirmation_submit_code");
                    return;
                case 7:
                    PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment = (PhoneReconfirmationConfirmNumberFragment) c45214LZy.A00;
                    C46960MYe c46960MYe3 = phoneReconfirmationConfirmNumberFragment.A02;
                    C0CO.A02(phoneReconfirmationConfirmNumberFragment.A03);
                    c46960MYe3.A00();
                    NGg nGg = phoneReconfirmationConfirmNumberFragment.A09;
                    C0CO.A02(phoneReconfirmationConfirmNumberFragment.A03);
                    nGg.A04(phoneReconfirmationConfirmNumberFragment.AYw(), "phone_reconfirmation_fb_auth_result", null);
                    intentA08 = AnonymousClass001.A08("phone_reconfirmation_complete");
                    intentA08.putExtra("complete_method", "fb_login");
                    intentA08.putExtra("should_redirect_to_login", true);
                    logoutFragment = phoneReconfirmationConfirmNumberFragment;
                    logoutFragment.A1Y(intentA08);
                    return;
                case 8:
                    PhoneReconfirmationLoginFragment phoneReconfirmationLoginFragment = (PhoneReconfirmationLoginFragment) c45214LZy.A00;
                    C18O.A0C().A05(phoneReconfirmationLoginFragment);
                    phoneReconfirmationLoginFragment.A05.A00();
                    phoneReconfirmationLoginFragment.A09.A04("phone_reconfirmation_fb_login_screen", "phone_reconfirmation_fb_auth_result", null);
                    Intent intentA083 = AnonymousClass001.A08("phone_reconfirmation_complete");
                    intentA083.putExtra("complete_method", "fb_login");
                    intentA083.putExtra("should_redirect_to_login", true);
                    phoneReconfirmationLoginFragment.A1Y(intentA083);
                    phoneReconfirmationLoginFragment.A07 = null;
                    return;
                default:
                    PhoneReconfirmationReactivatingAccountFragment.A01((PhoneReconfirmationReactivatingAccountFragment) c45214LZy.A00);
                    return;
            }
        } else {
            if (!(this instanceof C45213LZx)) {
                C45212LZw c45212LZw = (C45212LZw) this;
                c45212LZw.A01.afterResendCodeSuccess(c45212LZw.A02);
                return;
            }
            C45213LZx c45213LZx = (C45213LZx) this;
            switch (c45213LZx.f2748$t) {
                case 0:
                    FirstPartySsoFragment firstPartySsoFragment = (FirstPartySsoFragment) c45213LZx.A00;
                    LZ3 lz32 = new LZ3(firstPartySsoFragment.requireContext(), 0);
                    lz32.A00 = 0;
                    Iterator it2 = lz32.iterator();
                    if (!it2.hasNext()) {
                        C46960MYe c46960MYe4 = firstPartySsoFragment.A00;
                        AnonymousClass066.A00(firstPartySsoFragment.A02);
                        c46960MYe4.A00();
                        firstPartySsoFragment.A1Y(AnonymousClass001.A08("com.facebook.orca.login.AuthStateMachineMonitor.AUTH_COMPLETE"));
                        return;
                    }
                    AbstractC44815L6u.A1R(it2);
                    break;
                case 1:
                    ((ContactsUploadRunner) ((C48033MsT) c45213LZx.A00).A01.get()).A01();
                    C47768Mns c47768Mns = (C47768Mns) c45213LZx.A01;
                    if (c47768Mns != null) {
                        NeueNuxContactImportFragment neueNuxContactImportFragment = c47768Mns.A00;
                        RequestPermissionsConfig requestPermissionsConfig = NeueNuxContactImportFragment.A0N;
                        neueNuxContactImportFragment.A1e(null, null);
                        return;
                    }
                    return;
                default:
                    MSW msw = (MSW) c45213LZx.A00;
                    if (msw.A01 != null) {
                        CheckConfirmationCodeResult checkConfirmationCodeResult = (CheckConfirmationCodeResult) operationResult.A09();
                        PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment2 = msw.A01.A00;
                        if (checkConfirmationCodeResult == null || (recoveredAccount = checkConfirmationCodeResult.A00) == null) {
                            String str4 = checkConfirmationCodeResult.A02;
                            PhoneNumberParam phoneNumberParam = phoneReconfirmationConfirmNumberFragment2.A07;
                            C0CO.A02(phoneNumberParam);
                            C0CO.A02(str4);
                            bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("phoneNumber", phoneNumberParam);
                            bundleA0G.putString("confirmationCode", str4);
                            cls = PhoneReconfirmationReactivatingAccountFragment.class;
                        } else {
                            C1CP c1cp = new C1CP();
                            c1cp.A04(recoveredAccount.A01);
                            c1cp.A0w = recoveredAccount.A02;
                            c1cp.A0y = recoveredAccount.A04;
                            c1cp.A1U = recoveredAccount.A06;
                            User user = new User(c1cp);
                            PhoneNumberParam phoneNumberParam2 = phoneReconfirmationConfirmNumberFragment2.A07;
                            String str5 = checkConfirmationCodeResult.A02;
                            bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("matched_facebook_user", user);
                            bundleA0G.putBoolean("should_allow_account_reactivation_key", true);
                            if (phoneNumberParam2 != null) {
                                bundleA0G.putParcelable("phone_number", phoneNumberParam2);
                            }
                            if (str5 != null) {
                                bundleA0G.putString("confirmation_code", str5);
                            }
                            cls = PhoneReconfirmationLoginFragment.class;
                        }
                        NEZ.A00(bundleA0G, phoneReconfirmationConfirmNumberFragment2, cls);
                        phoneReconfirmationConfirmNumberFragment2.A0B.A02();
                        NGg nGg2 = phoneReconfirmationConfirmNumberFragment2.A09;
                        C0CO.A02(phoneReconfirmationConfirmNumberFragment2.A03);
                        nGg2.A04(phoneReconfirmationConfirmNumberFragment2.AYw(), "phone_reconfirmation_send_code_result", null);
                        return;
                    }
                    return;
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(ServiceException serviceException) {
        ApiErrorResult apiErrorResultA0A;
        C125865w9 c125865w9;
        GRP grpA04;
        if (!(this instanceof C45213LZx)) {
            C45212LZw c45212LZw = (C45212LZw) this;
            c45212LZw.A01.afterResendCodeError(c45212LZw.A02, serviceException, c45212LZw.A00);
            return;
        }
        C45213LZx c45213LZx = (C45213LZx) this;
        switch (c45213LZx.f2748$t) {
            case 0:
                FirstPartySsoFragment firstPartySsoFragment = (FirstPartySsoFragment) c45213LZx.A00;
                C0M4 c0m4 = (C0M4) c45213LZx.A01;
                int iA00 = (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) == null) ? 0 : apiErrorResultA0A.A00();
                LZ3 lz3 = new LZ3(firstPartySsoFragment.requireContext(), 0);
                lz3.A00 = 0;
                Iterator it = lz3.iterator();
                if (it.hasNext()) {
                    AbstractC44815L6u.A1R(it);
                    throw C0RU.createAndThrow();
                }
                if (iA00 != 190) {
                    Bundle bundle = firstPartySsoFragment.mArguments;
                    if (bundle == null || !bundle.getBoolean("show-bizapp-sso-generic-message", false)) {
                        C125865w9 c125865w92 = firstPartySsoFragment.A05;
                        FragmentActivity activity = firstPartySsoFragment.getActivity();
                        GD1 gd1 = new GD1(AbstractC93744aC.A05(firstPartySsoFragment));
                        gd1.A03 = serviceException;
                        c125865w92.A01(activity, new GRP(gd1));
                        return;
                    }
                    C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(firstPartySsoFragment.requireContext());
                    c37893HzjA0T.A0A(AbstractC93744aC.A05(firstPartySsoFragment).getString(2132019222));
                    c37893HzjA0T.A08(DialogInterfaceOnClickListenerC48749NQv.A01(firstPartySsoFragment, 0), AbstractC93744aC.A05(firstPartySsoFragment).getString(2132019224));
                    c37893HzjA0T.A06(new NQW(0), AbstractC93744aC.A05(firstPartySsoFragment).getString(2132019223));
                    AbstractC44810L6p.A1E(c37893HzjA0T);
                    return;
                }
                NEZ nez = new NEZ(PasswordCredentialsFragment.class);
                InterfaceC50503OVu interfaceC50503OVu = firstPartySsoFragment.A01;
                if (interfaceC50503OVu != null) {
                    interfaceC50503OVu.setCustomAnimations(nez);
                }
                if (FirstPartySsoFragment.A03(firstPartySsoFragment, c0m4)) {
                    nez.A00.putExtra("com.facebook.fragment.PUSH_BACK_STACK", true);
                }
                Intent intent = nez.A00;
                FirstPartySsoSessionInfo firstPartySsoSessionInfo = firstPartySsoFragment.A04;
                if (firstPartySsoSessionInfo != null) {
                    String str = firstPartySsoSessionInfo.A08;
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        extras = C18N.A0G();
                    }
                    FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = firstPartySsoFragment.A04;
                    String str2 = firstPartySsoSessionInfo2.A06;
                    String str3 = firstPartySsoSessionInfo2.A07;
                    extras.putString("orca:authparam:phone", str);
                    extras.putString("orca:authparam:name", str2);
                    extras.putString("orca:authparam:photourl", str3);
                    intent.putExtras(extras);
                }
                firstPartySsoFragment.A1Y(intent);
                return;
            case 1:
                C47768Mns c47768Mns = (C47768Mns) c45213LZx.A01;
                if (c47768Mns != null) {
                    NeueNuxContactImportFragment neueNuxContactImportFragment = c47768Mns.A00;
                    RequestPermissionsConfig requestPermissionsConfig = NeueNuxContactImportFragment.A0N;
                    ECH.A1T(ECF.A10(neueNuxContactImportFragment.A0I), 2132020779);
                    return;
                }
                return;
            default:
                MSW msw = (MSW) c45213LZx.A00;
                ApiErrorResult apiErrorResultA0A2 = AbstractC44811L6q.A0A(serviceException);
                if (apiErrorResultA0A2 != null) {
                    C18960nH.A0B(MSW.class, "Confirmation Failure %s %s", Integer.valueOf(apiErrorResultA0A2.A00()), apiErrorResultA0A2.A03());
                    if (apiErrorResultA0A2.A00() == 3301) {
                        InterfaceC12750aj interfaceC12750aj = msw.A02;
                        c125865w9 = (C125865w9) interfaceC12750aj.get();
                        grpA04 = ((C125865w9) interfaceC12750aj.get()).A03(2132029759);
                    } else {
                        InterfaceC12750aj interfaceC12750aj2 = msw.A02;
                        c125865w9 = (C125865w9) interfaceC12750aj2.get();
                        grpA04 = ((C125865w9) interfaceC12750aj2.get()).A04(serviceException);
                    }
                }
                c125865w9.A02(grpA04);
                C47784MoC c47784MoC = msw.A01;
                if (c47784MoC != null) {
                    PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment = c47784MoC.A00;
                    phoneReconfirmationConfirmNumberFragment.A0B.A02();
                    NGg nGg = phoneReconfirmationConfirmNumberFragment.A09;
                    C0CO.A02(phoneReconfirmationConfirmNumberFragment.A03);
                    nGg.A01(serviceException, phoneReconfirmationConfirmNumberFragment.AYw(), "phone_reconfirmation_send_code_result");
                    C125865w9 c125865w93 = phoneReconfirmationConfirmNumberFragment.A0A;
                    c125865w93.A02(c125865w93.A04(serviceException));
                    return;
                }
                return;
        }
    }
}
