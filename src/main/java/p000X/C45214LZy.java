package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.login.p006ui.LogoutFragment;
import com.facebook.auth.login.p006ui.PasswordCredentialsFragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationConfirmNumberFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationLoginFragment;
import com.facebook.messaging.zombification.PhoneReconfirmationReactivatingAccountFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.RegularImmutableMap;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;

/* renamed from: X.LZy */
/* loaded from: classes9.dex */
public final class C45214LZy extends N1H {

    /* renamed from: $t */
    public final int f2749$t;
    public final Object A00;

    public C45214LZy(Object obj, int i) {
        this.f2749$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0369  */
    @Override // p000X.N1H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(ServiceException serviceException) throws JSONException, Resources.NotFoundException {
        ApiErrorResult apiErrorResultA0A;
        C125865w9 c125865w9;
        GRP grpA04;
        ApiErrorResult apiErrorResultA0A2;
        GD1 gd1;
        ApiErrorResult apiErrorResultA0A3;
        Dialog dialogA00;
        String string;
        int i;
        int i2;
        C23061AwO c23061AwOA0b;
        GraphQLError graphQLErrorFromException;
        ApiErrorResult apiErrorResultA0A4;
        switch (this.f2749$t) {
            case 0:
                LogoutFragment logoutFragment = (LogoutFragment) this.A00;
                EnumC37701k2 enumC37701k2 = serviceException.errorCode;
                EnumC37701k2 enumC37701k22 = EnumC37701k2.CONNECTION_FAILURE;
                if (enumC37701k2 == enumC37701k22) {
                    String string2 = AbstractC93744aC.A05(logoutFragment).getString(2132024914);
                    C0M4 c0m4 = logoutFragment.A03;
                    AnonymousClass066.A00(c0m4);
                    AbstractC22355AkG.A1V(ECF.A10(c0m4), string2);
                }
                if (serviceException.errorCode != enumC37701k22) {
                    ECF.A0y(logoutFragment.A05).flowEndFail(logoutFragment.A00, serviceException.errorCode.name(), serviceException.toString());
                }
                logoutFragment.A1b();
                throw C0RU.createAndThrow();
            case 1:
                PasswordCredentialsFragment passwordCredentialsFragment = (PasswordCredentialsFragment) this.A00;
                int iA00 = 0;
                if (serviceException.errorCode == EnumC37701k2.API_ERROR && (apiErrorResultA0A3 = AbstractC44811L6q.A0A(serviceException)) != null) {
                    iA00 = apiErrorResultA0A3.A00();
                    if (iA00 == 406) {
                        ApiErrorResult apiErrorResultA0A5 = AbstractC44811L6q.A0A(serviceException);
                        if (apiErrorResultA0A5 != null) {
                            LoginErrorData loginErrorDataA01 = LoginErrorData.A01(apiErrorResultA0A5.A02());
                            if (!AbstractC29281Ij.A09(loginErrorDataA01.A06)) {
                                C0M4 c0m42 = passwordCredentialsFragment.A09;
                                if (AbstractC29281Ij.A09(AbstractC44812L6r.A11(c0m42))) {
                                    ((C59362mL) c0m42.get()).A03(loginErrorDataA01.A06, "PasswordCredentialsFragment", null, null);
                                }
                            }
                            passwordCredentialsFragment.A1b();
                            throw C0RU.createAndThrow();
                        }
                        return;
                    }
                    if (iA00 == 405) {
                        if (apiErrorResultA0A3.A02() != null) {
                            try {
                                AbstractC38141kx abstractC38141kxA0F = ((C47P) passwordCredentialsFragment.A0A.get()).A0F(apiErrorResultA0A3.A02());
                                String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0F, "url", "");
                                String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0F, "flow_id", "");
                                if (TextUtils.isEmpty(strA0q) || TextUtils.isEmpty(strA0q2)) {
                                    C18960nH.A0N(PasswordCredentialsFragment.A0D, "error response contains invalid data, url=%s, flowId=s%", strA0q, strA0q2);
                                }
                            } catch (IOException e) {
                                C18960nH.A0H(PasswordCredentialsFragment.A0D, "failed to parse checkpoint error", e);
                            }
                        }
                    } else if (iA00 == 400 || iA00 == 401 || iA00 == 613) {
                        PasswordCredentialsFragment.A01(passwordCredentialsFragment, serviceException, iA00);
                        passwordCredentialsFragment.A00++;
                        int i3 = passwordCredentialsFragment.A06.booleanValue() ? 2132030085 : 2132024892;
                        C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(passwordCredentialsFragment.getContext());
                        c37893HzjA0T.A02(i3);
                        c37893HzjA0T.A05(new GTN(), 2132021612);
                        dialogA00 = DialogInterfaceOnClickListenerC48749NQv.A00(c37893HzjA0T, passwordCredentialsFragment, 1, 2132024891);
                        dialogA00.show();
                        return;
                    }
                }
                PasswordCredentialsFragment.A01(passwordCredentialsFragment, serviceException, iA00);
                c125865w9 = passwordCredentialsFragment.A05;
                gd1 = new GD1(AbstractC93744aC.A05(passwordCredentialsFragment));
                gd1.A03 = serviceException;
                grpA04 = new GRP(gd1);
                c125865w9.A02(grpA04);
                return;
            case 2:
                N1H n1h = ((LL8) this.A00).A00;
                if (n1h != null) {
                    n1h.A02(serviceException);
                    return;
                }
                return;
            case 3:
                NOy nOy = (NOy) this.A00;
                if (nOy.A02) {
                    NOy.A02(serviceException, nOy);
                    return;
                } else {
                    nOy.A01 = serviceException;
                    nOy.A03 = true;
                    return;
                }
            case 4:
                LT7 lt7 = (LT7) this.A00;
                if (lt7.isAdded()) {
                    C47746MnV c47746MnV = lt7.A04;
                    AnonymousClass066.A00(lt7.A01);
                    Throwable cause = serviceException.getCause();
                    if (!(cause instanceof ExecutionException) || GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(cause.getCause()) == null) {
                        EnumC37701k2 enumC37701k23 = serviceException.errorCode;
                        if (enumC37701k23 != null) {
                            String string3 = enumC37701k23.toString();
                            if (enumC37701k23 == EnumC37701k2.API_ERROR) {
                                serviceException.result.A0A();
                            }
                            if (string3 == null) {
                                c47746MnV.A00.A0R();
                            }
                        }
                        dialogA00.show();
                        return;
                    }
                    NCI nci = lt7.A07;
                    Context contextA04 = AbstractC44810L6p.A04(lt7, lt7.A01);
                    DialogInterface.OnDismissListener onDismissListener = lt7.A0B;
                    C18P.A1I(contextA04, serviceException);
                    Throwable cause2 = serviceException.getCause();
                    String string4 = null;
                    if (cause2 instanceof ExecutionException) {
                        Throwable cause3 = cause2.getCause();
                        if (!GraphServicesExceptionMigrationAdapter.isGraphServicesError(cause3) || (graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(cause3)) == null) {
                            string = null;
                            i = 0;
                        } else {
                            i = graphQLErrorFromException.code;
                            string = graphQLErrorFromException.description;
                        }
                        if (!nci.A00.A0R()) {
                            i2 = 2132029019;
                        } else if (i == 1604007 || i == 1604006) {
                            string4 = contextA04.getString(2132021621);
                            i2 = 2132021618;
                        } else if (i == 1340001) {
                            string4 = contextA04.getString(2132021619);
                            i2 = 2132021616;
                        } else if (i == 1604008) {
                            string4 = contextA04.getString(2132021620);
                            i2 = 2132021617;
                        } else {
                            if (string == null) {
                                i2 = 2132023194;
                            }
                            c23061AwOA0b = AbstractC165637oT.A0b(contextA04);
                            c23061AwOA0b.A0J(string);
                            c23061AwOA0b.A0K(false);
                            c23061AwOA0b.A0A(DialogInterfaceOnClickListenerC48744NQn.A00);
                            if (string4 != null) {
                                c23061AwOA0b.A0P(string4);
                            }
                            if (onDismissListener != null) {
                                c23061AwOA0b.A0H(onDismissListener);
                            }
                            dialogA00 = c23061AwOA0b.A0L();
                        }
                        string = contextA04.getString(i2);
                        c23061AwOA0b = AbstractC165637oT.A0b(contextA04);
                        c23061AwOA0b.A0J(string);
                        c23061AwOA0b.A0K(false);
                        c23061AwOA0b.A0A(DialogInterfaceOnClickListenerC48744NQn.A00);
                        if (string4 != null) {
                        }
                        if (onDismissListener != null) {
                        }
                        dialogA00 = c23061AwOA0b.A0L();
                    }
                    dialogA00.show();
                    return;
                }
                return;
            case 5:
                C24750yX.A0G(serviceException, 0);
                BaseLoadingActionDialogFragment baseLoadingActionDialogFragment = (BaseLoadingActionDialogFragment) this.A00;
                C2OL c2olA0A = BaseLoadingActionDialogFragment.A0A(baseLoadingActionDialogFragment);
                if (baseLoadingActionDialogFragment.A05 == null) {
                    throw AnonymousClass001.A0O();
                }
                c2olA0A.A01(serviceException.getMessage());
                AccountSwitchPerfLogger accountSwitchPerfLogger = (AccountSwitchPerfLogger) C272118f.A01(131476);
                NFx nFx = (NFx) AbstractC272018e.A05(101383);
                ApiErrorResult apiErrorResultA0A6 = AbstractC44811L6q.A0A(serviceException);
                if (apiErrorResultA0A6 != null) {
                    int iA002 = apiErrorResultA0A6.A00();
                    if (Integer.valueOf(iA002) == null || !(iA002 == 400 || iA002 == 401 || iA002 == 405 || iA002 == 407 || iA002 == 6101 || iA002 == 6100 || iA002 == 406 || iA002 == 190)) {
                        nFx.A01(baseLoadingActionDialogFragment.A05, serviceException, C0RG.A0C);
                        accountSwitchPerfLogger.A04(serviceException);
                    } else {
                        nFx.A01(baseLoadingActionDialogFragment.A05, serviceException, C0RG.A01);
                        int iA003 = N4J.A00(serviceException);
                        String strA01 = N4J.A01(serviceException);
                        if (((C39511nr) C273418w.A0D(accountSwitchPerfLogger.A05)).A00.Ac4(18311940959198255L) && accountSwitchPerfLogger.A06()) {
                            AccountSwitchPerfLogger.A00(accountSwitchPerfLogger).markerAnnotate(2293791, "ACCOUNT_SWITCH_OPERATION_USER_ERROR_CODE", iA003);
                            AccountSwitchPerfLogger.A00(accountSwitchPerfLogger).markerAnnotate(2293791, "ACCOUNT_SWITCH_OPERATION_USER_ERROR", strA01);
                            AccountSwitchPerfLogger.A02(accountSwitchPerfLogger, (short) 4);
                        }
                    }
                }
                if (baseLoadingActionDialogFragment.A1g(serviceException)) {
                    return;
                }
                baseLoadingActionDialogFragment.A1Z(serviceException);
                baseLoadingActionDialogFragment.A1W();
                return;
            case 6:
                ConfirmPhoneFragment confirmPhoneFragment = (ConfirmPhoneFragment) this.A00;
                N3U n3u = confirmPhoneFragment.A07;
                AbstractC44814L6t.A1G(confirmPhoneFragment, n3u);
                n3u.A02(serviceException, "confirm_phone_result", RegularImmutableMap.A03);
                NMC nmc = confirmPhoneFragment.A0O;
                FbUserSession fbUserSession = confirmPhoneFragment.A03;
                AnonymousClass066.A00(fbUserSession);
                nmc.A01(fbUserSession, serviceException, "confirm_phone", "phone_confirmation_request_code_failure", AbstractC44815L6u.A0n(fbUserSession));
                ApiErrorResult apiErrorResultA0A7 = AbstractC44811L6q.A0A(serviceException);
                if (apiErrorResultA0A7 != null) {
                    C18960nH.A0C(ConfirmPhoneFragment.class, "Error: %d (%s)", Integer.valueOf(apiErrorResultA0A7.A00()), apiErrorResultA0A7.A03());
                }
                C125865w9 c125865w92 = confirmPhoneFragment.A0C;
                if (c125865w92 != null) {
                    c125865w92.A02((apiErrorResultA0A7 == null || apiErrorResultA0A7.A00() != 3301) ? c125865w92.A04(serviceException) : c125865w92.A03(2132029676));
                }
                confirmPhoneFragment.A0D = null;
                confirmPhoneFragment.A0N.A00 = "";
                ConfirmPhoneFragment.A01(confirmPhoneFragment);
                return;
            case 7:
                PhoneReconfirmationConfirmNumberFragment phoneReconfirmationConfirmNumberFragment = (PhoneReconfirmationConfirmNumberFragment) this.A00;
                phoneReconfirmationConfirmNumberFragment.A0B.A02();
                NGg nGg = phoneReconfirmationConfirmNumberFragment.A09;
                C0CO.A02(phoneReconfirmationConfirmNumberFragment.A03);
                nGg.A01(serviceException, phoneReconfirmationConfirmNumberFragment.AYw(), "phone_reconfirmation_fb_auth_result");
                if (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A2 = AbstractC44811L6q.A0A(serviceException)) == null || apiErrorResultA0A2.A00() != 401) {
                    c125865w9 = phoneReconfirmationConfirmNumberFragment.A0A;
                    grpA04 = c125865w9.A04(serviceException);
                    c125865w9.A02(grpA04);
                    return;
                } else {
                    c125865w9 = phoneReconfirmationConfirmNumberFragment.A0A;
                    gd1 = new GD1(AbstractC93744aC.A05(phoneReconfirmationConfirmNumberFragment));
                    gd1.A00(2132024869);
                    grpA04 = new GRP(gd1);
                    c125865w9.A02(grpA04);
                    return;
                }
            case 8:
                PhoneReconfirmationLoginFragment phoneReconfirmationLoginFragment = (PhoneReconfirmationLoginFragment) this.A00;
                C18O.A0C().A05(phoneReconfirmationLoginFragment);
                phoneReconfirmationLoginFragment.A09.A01(serviceException, "phone_reconfirmation_fb_login_screen", "phone_reconfirmation_fb_auth_result");
                if (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) == null) {
                    C125865w9 c125865w93 = phoneReconfirmationLoginFragment.A0A;
                    c125865w93.A02(c125865w93.A04(serviceException));
                } else {
                    int iA004 = apiErrorResultA0A.A00();
                    if (iA004 == 406) {
                        String str = phoneReconfirmationLoginFragment.A0B.A17;
                        Bundle bundleA0G = C18N.A0G();
                        if (str != null) {
                            bundleA0G.putString("identifier", str);
                        }
                        bundleA0G.putBoolean("for_login_approvals", true);
                        NEZ nez = new NEZ(PhoneReconfirmationConfirmNumberFragment.class);
                        nez.A00.putExtra("com.facebook.fragment.PUSH_BACK_STACK", true);
                        Intent intent = nez.A00;
                        intent.putExtras(bundleA0G);
                        phoneReconfirmationLoginFragment.A1Y(intent);
                    } else if (iA004 == 400 || iA004 == 401) {
                        Context context = phoneReconfirmationLoginFragment.getContext();
                        if (context != null) {
                            AbstractC272018e.A05(68401);
                            MigColorScheme migColorSchemeA0v = ECF.A0v(phoneReconfirmationLoginFragment.A0F);
                            C24750yX.A0I(context, migColorSchemeA0v);
                            C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0v);
                            c23061AwO.A05(2132024892);
                            c23061AwO.A0A(new GTN());
                            c23061AwO.A0B(DialogInterfaceOnClickListenerC48749NQv.A01(phoneReconfirmationLoginFragment, 34), 2132024891);
                            AbstractC22355AkG.A17(c23061AwO);
                        }
                    }
                }
                phoneReconfirmationLoginFragment.A07 = null;
                return;
            default:
                PhoneReconfirmationReactivatingAccountFragment phoneReconfirmationReactivatingAccountFragment = (PhoneReconfirmationReactivatingAccountFragment) this.A00;
                if (serviceException.errorCode == EnumC37701k2.API_ERROR && (apiErrorResultA0A4 = AbstractC44811L6q.A0A(serviceException)) != null && apiErrorResultA0A4.A00() == 2018032) {
                    PhoneReconfirmationReactivatingAccountFragment.A01(phoneReconfirmationReactivatingAccountFragment);
                    return;
                }
                C18O.A0C().A05(phoneReconfirmationReactivatingAccountFragment);
                phoneReconfirmationReactivatingAccountFragment.A02.A01(serviceException, "phone_reconfirmation_reactivating_account_screen", "phone_reconfirmation_reactivate_account_result");
                Context context2 = phoneReconfirmationReactivatingAccountFragment.getContext();
                if (context2 != null) {
                    String strA00 = ((C125875wA) phoneReconfirmationReactivatingAccountFragment.A07.get()).A00(serviceException, false, true);
                    c23061AwOA0b = ((C93784aG) AbstractC272018e.A05(68401)).A04(context2);
                    c23061AwOA0b.A0J(strA00);
                    DialogInterfaceOnClickListenerC48749NQv.A02(c23061AwOA0b, phoneReconfirmationReactivatingAccountFragment, 35, 2132034698);
                    c23061AwOA0b.A0K(false);
                    dialogA00 = c23061AwOA0b.A0L();
                    dialogA00.show();
                    return;
                }
                return;
        }
    }
}
