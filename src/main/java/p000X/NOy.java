package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethod$Result;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Result;
import com.facebook.account.recovery.common.protocol.OpenIDConnectAccountRecoveryMethodResult;
import com.facebook.account.twofac.protocol.CheckApprovedMachineMethod$ApprovalStatus;
import com.facebook.account.twofac.protocol.CheckApprovedMachineMethod$Result;
import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.protocol.MsgrDeviceSharingFilterResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.endtoend.EndToEnd;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountlogin.fragment.operation.FirstPartySsoContextResult;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecAccountSearch;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatchLogin;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOFacebook;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSilent;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSplash;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import com.facebook.messaging.accountlogin.p021ui.AutoIdentificationAccountSelectDialogFragment;
import com.facebook.messaging.accountswitch.switchoneclick.SwitchOneClickActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NOy {
    public OperationResult A00;
    public ServiceException A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public String A05;
    public boolean A06;
    public final LL8 A07;
    public final String A08;
    public final String A09;
    public final C62082rd A0A;
    public final AbstractC90684La A0B = new C45182LWc(this, 0);
    public final NM3 A0C;
    public final MWQ A0D;
    public final MMk A0E;
    public final String A0F;

    public NOy(C62082rd c62082rd, NM3 nm3, MWQ mwq, MMk mMk, String str, String str2, String str3, boolean z) {
        this.A0A = c62082rd;
        this.A08 = str;
        this.A0F = str2;
        this.A09 = str3;
        this.A0D = mwq;
        this.A0E = mMk;
        this.A07 = AbstractC44811L6q.A08(c62082rd, str2);
        this.A06 = z;
        this.A0C = nm3;
    }

    public static Intent A00(Parcelable parcelable) {
        Intent intent = new Intent(ECE.A00(142));
        Bundle bundle = new Bundle();
        bundle.putParcelable(ECE.A00(133), parcelable);
        intent.putExtras(bundle);
        return intent;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:658:0x0459, code lost:
    
        if (r5 == null) goto L522;
     */
    /* JADX WARN: Code restructure failed: missing block: B:894:0x0b86, code lost:
    
        if (r0.equals(r3) == false) goto L522;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:535:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x0b88  */
    /* JADX WARN: Type inference failed for: r3v59, types: [X.LEr, X.LtE] */
    /* JADX WARN: Type inference failed for: r3v61, types: [X.LEr, X.LtH, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v11, types: [X.Lsv] */
    /* JADX WARN: Type inference failed for: r4v15, types: [X.LEr] */
    /* JADX WARN: Type inference failed for: r4v28, types: [X.Lso] */
    /* JADX WARN: Type inference failed for: r4v30, types: [X.LEr, X.Lso] */
    /* JADX WARN: Type inference failed for: r4v45, types: [X.Lt0] */
    /* JADX WARN: Type inference failed for: r4v52, types: [X.LEr, X.LtD] */
    /* JADX WARN: Type inference failed for: r4v58, types: [X.Lt4] */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v9, types: [X.Lsx] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(OperationResult operationResult, NOy nOy) {
        NPK npkA0J;
        EnumC46611MHt enumC46611MHt;
        EnumC46585MGs enumC46585MGs;
        C46188Lsy c46188Lsy;
        String str;
        String str2;
        String str3;
        ViewerContext viewerContextAx1;
        User user;
        String str4;
        HashSet hashSet;
        User user2;
        FirstPartySsoContextResult firstPartySsoContextResult;
        int[] iArr;
        C62112rg c62112rgA01;
        HashMap mapA0w;
        EnumC46611MHt enumC46611MHt2;
        LtJ ltJ;
        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData;
        AccountCandidateModel accountCandidateModel;
        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData2;
        AccountCandidateModel accountCandidateModel2;
        LtJ ltJ2;
        EnumC46585MGs enumC46585MGs2;
        LtJ ltJ3;
        LtJ ltJ4;
        C46188Lsy c46188Lsy2;
        NPK npkA0K;
        EnumC46611MHt enumC46611MHt3;
        ?? r4;
        AccountRecoverySearchAccountMethod$Result accountRecoverySearchAccountMethod$Result;
        C48639NDr c48639NDr;
        C48702NLo c48702NLoA00;
        Integer num;
        C62112rg c62112rgA012;
        String strA0Z;
        NM3 nm3 = nOy.A0C;
        if (nm3 != null && (strA0Z = nOy.A05) != null) {
            if (!AbstractC44810L6p.A1a("_success", strA0Z)) {
                strA0Z = AbstractC10760Rg.A0Z(strA0Z, "_success");
            }
            nm3.A04(strA0Z);
            nOy.A05 = null;
        }
        MMk mMk = nOy.A0E;
        if (mMk != null) {
            String str5 = nOy.A0F;
            if (!str5.equals("ig_sso_from_account_switcher_user_info_fetch") && !str5.equals("ig_sso_user_info_fetch")) {
                Parcelable parcelable = (Parcelable) operationResult.A0A();
                C46211LtP c46211LtP = (C46211LtP) mMk;
                switch (c46211LtP.f2767$t) {
                    case 0:
                        ?? r42 = (C46185Lsv) c46211LtP.A00;
                        r42.A01 = false;
                        AbstractC44810L6p.A0J(r42.A02).A0E(EnumC46611MHt.A1z, r42.A1e());
                        C48702NLo c48702NLo = (C48702NLo) r42.A04.get();
                        AnonymousClass066.A00(r42.A00);
                        c48702NLo.A02(C0RG.A03);
                        c46188Lsy2 = r42;
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 1:
                        c46188Lsy2 = (AbstractC44967LEr) c46211LtP.A00;
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 2:
                        C46193Lt3 c46193Lt3 = (C46193Lt3) c46211LtP.A00;
                        C28051Cd c28051Cd = C46193Lt3.A0x;
                        C48669NFw c48669NFw = (C48669NFw) c46193Lt3.A0U.get();
                        AbstractC93744aC.A0O(c48669NFw.A01).flowEndSuccess(c48669NFw.A00);
                        c48669NFw.A00 = 0L;
                        if (!"auth_operation".equals(str5)) {
                            if ("auth_open_id_operation".equals(str5) || "auth_open_id_switch_account_operation".equals(str5)) {
                                boolean z = c46193Lt3.A0D;
                                NPK npkA0J2 = AbstractC44810L6p.A0J(c46193Lt3.A0S);
                                if (z) {
                                    npkA0J2.A0E(EnumC46611MHt.A1r, null);
                                    AbstractC22359AkK.A1Q(C18P.A0V(c46193Lt3.A0W), C46193Lt3.A0x);
                                } else {
                                    npkA0J2.A0E(((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0A.endsWith("@gmail.com") ^ true ? EnumC46611MHt.A1b : EnumC46611MHt.A1z, null);
                                }
                                if ("auth_open_id_switch_account_operation".equals(str5)) {
                                    AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = (AccountSwitchingAuthenticationResult) parcelable;
                                    if (accountSwitchingAuthenticationResult == null || !c46193Lt3.isAdded()) {
                                        c46193Lt3.requireActivity().setResult(0);
                                    } else {
                                        AbstractC44810L6p.A0J(c46193Lt3.A0S).A0J(EnumC46611MHt.A3J, accountSwitchingAuthenticationResult.A01);
                                        c46193Lt3.requireActivity().setResult(-1, A00(accountSwitchingAuthenticationResult));
                                    }
                                    AbstractC22353AkE.A1B(c46193Lt3);
                                }
                            } else if ("account_switch_native_sso_operation".equals(str5)) {
                                C3LI.A00((C3LI) c46193Lt3.A0c.get(), "native_sso_account_switch_success", null);
                                ((C37931kS) c46193Lt3.A0R.get()).A07(EnumC46611MHt.A1Q);
                                AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult2 = (AccountSwitchingAuthenticationResult) parcelable;
                                if (accountSwitchingAuthenticationResult2 != null) {
                                    C34201GCe c34201GCe = c46193Lt3.A0A;
                                    Preconditions.checkNotNull(c34201GCe);
                                    c34201GCe.A00(accountSwitchingAuthenticationResult2);
                                    c46193Lt3.A0A.A01(((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt3).A02).A0J);
                                }
                                C47920MqV c47920MqV = c46193Lt3.A08;
                                Preconditions.checkNotNull(c47920MqV);
                                AbstractC22359AkK.A1Q(C18P.A0V(c47920MqV.A00), ((C30721Ph) c47920MqV.A01.get()).A01());
                            } else if (!"account_switch_operation".equals(str5)) {
                                if ("auto_identification_device_email_search_account".equals(str5) && (accountRecoverySearchAccountMethod$Result = (AccountRecoverySearchAccountMethod$Result) parcelable) != null && (c48639NDr = c46193Lt3.A07) != null) {
                                    ImmutableList immutableListA00 = accountRecoverySearchAccountMethod$Result.A00();
                                    String str6 = c46193Lt3.A0B;
                                    if (immutableListA00.isEmpty()) {
                                        C48639NDr.A00(c48639NDr).A03(C0RG.A00);
                                        C46193Lt3 c46193Lt32 = c48639NDr.A07.A00;
                                        View view = c46193Lt32.mView;
                                        if (view != null) {
                                            C40986JaG c40986JaGA00 = C40986JaG.A00(view, c46193Lt32.getString(2132018862));
                                            c40986JaGA00.A03(5);
                                            c40986JaGA00.A01();
                                        }
                                    } else {
                                        if (immutableListA00.size() == 1) {
                                            AccountCandidateModel accountCandidateModel3 = (AccountCandidateModel) C18N.A0p(immutableListA00);
                                            accountCandidateModel3.A03();
                                            boolean zEndsWith = C48639NDr.A01(accountCandidateModel3.A00(), str6).endsWith("@gmail.com");
                                            c48702NLoA00 = C48639NDr.A00(c48639NDr);
                                            if (zEndsWith) {
                                                c48702NLoA00.A03(C0RG.A0C);
                                                C46193Lt3 c46193Lt33 = c48639NDr.A07.A00;
                                                AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt33).A02;
                                                accountLoginSegueCredentials.A01 = accountCandidateModel3;
                                                accountLoginSegueCredentials.A09 = c46193Lt33.A0B;
                                                c46193Lt33.A1b(EnumC46585MGs.A02);
                                            } else {
                                                num = C0RG.A0N;
                                            }
                                        } else {
                                            c48702NLoA00 = C48639NDr.A00(c48639NDr);
                                            num = C0RG.A01;
                                        }
                                        c48702NLoA00.A03(num);
                                        C46193Lt3 c46193Lt34 = c48639NDr.A07.A00;
                                        ((C48702NLo) c46193Lt34.A0a.get()).A02(C0RG.A0j);
                                        String str7 = c46193Lt34.A0B;
                                        Bundle bundleA0G = C18N.A0G();
                                        bundleA0G.putParcelableArrayList(AbstractC36434HSp.A00(264), AnonymousClass001.A0v(immutableListA00));
                                        bundleA0G.putString("device_emails", str7);
                                        AutoIdentificationAccountSelectDialogFragment autoIdentificationAccountSelectDialogFragment = new AutoIdentificationAccountSelectDialogFragment();
                                        autoIdentificationAccountSelectDialogFragment.setArguments(bundleA0G);
                                        autoIdentificationAccountSelectDialogFragment.A02 = c46193Lt34.A0k;
                                        C0X0 c0x0 = c46193Lt34.mFragmentManager;
                                        if (c0x0 != null) {
                                            autoIdentificationAccountSelectDialogFragment.A0x(c0x0, LtJ.__redex_internal_original_name);
                                        }
                                    }
                                }
                            }
                            ((C4N9) c46193Lt3.A0d.get()).A01(c46193Lt3.A03);
                            NPK npkA0J3 = AbstractC44810L6p.A0J(c46193Lt3.A0S);
                            int i = c46193Lt3.A01;
                            int i2 = c46193Lt3.A00;
                            c62112rgA012 = NPK.A01(npkA0J3);
                            if (c62112rgA012.isSampled()) {
                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                NHM.A02(C0RG.A0U, mapA0w2, i);
                                NHM.A02(C0RG.A0T, mapA0w2, i2);
                                NPK.A05(npkA0J3, mapA0w2);
                                c62112rgA012.A6Z("extra", mapA0w2);
                                AbstractC44811L6q.A0x(c62112rgA012, EnumC46611MHt.A2H.name);
                                break;
                            }
                        } else {
                            N2V n2v = c46193Lt3.A09;
                            if (n2v != null) {
                                C48c c48cA0V = C18P.A0V(n2v.A03);
                                c48cA0V.Ck8(AbstractC37941kT.A0L, 0);
                                c48cA0V.commit();
                                n2v.A01.A00("login_success");
                            }
                            if (c46193Lt3.A0J) {
                                ((C48702NLo) c46193Lt3.A0a.get()).A02(C0RG.A1O);
                            }
                        }
                        c46193Lt3.A1b(EnumC46585MGs.A09);
                        ((C4N9) c46193Lt3.A0d.get()).A01(c46193Lt3.A03);
                        NPK npkA0J32 = AbstractC44810L6p.A0J(c46193Lt3.A0S);
                        int i3 = c46193Lt3.A01;
                        int i22 = c46193Lt3.A00;
                        c62112rgA012 = NPK.A01(npkA0J32);
                        if (c62112rgA012.isSampled()) {
                        }
                        break;
                    case 3:
                        if ("auth_browser_to_native_sso_operation".equals(str5)) {
                            AbstractC46194Lt4 abstractC46194Lt4 = (AbstractC46194Lt4) c46211LtP.A00;
                            npkA0K = AbstractC44810L6p.A0K(abstractC46194Lt4.A08);
                            enumC46611MHt3 = EnumC46611MHt.A1D;
                            r4 = abstractC46194Lt4;
                        } else if ("auth_nonce_operation".equals(str5)) {
                            AbstractC46194Lt4 abstractC46194Lt42 = (AbstractC46194Lt4) c46211LtP.A00;
                            npkA0K = AbstractC44810L6p.A0K(abstractC46194Lt42.A08);
                            enumC46611MHt3 = EnumC46611MHt.A1E;
                            r4 = abstractC46194Lt42;
                        }
                        NPK.A03(r4, enumC46611MHt3, npkA0K);
                        c46188Lsy2 = r4;
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 4:
                        if ("logout_operation".equals(str5)) {
                            ((AbstractC44967LEr) c46211LtP.A00).A1Z();
                            break;
                        }
                        break;
                    case 5:
                        ?? r43 = (C46187Lsx) c46211LtP.A00;
                        npkA0J = AbstractC44810L6p.A0J(r43.A02);
                        enumC46611MHt = EnumC46611MHt.A0p;
                        c46188Lsy = r43;
                        npkA0J.A0A(enumC46611MHt);
                        c46188Lsy2 = c46188Lsy;
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 6:
                        if (!"confirm_code".equals(str5)) {
                            if (!"send_code".equals(str5)) {
                                if ("auth_open_id_operation".equals(str5)) {
                                    AbstractC46186Lsw abstractC46186Lsw = (AbstractC46186Lsw) c46211LtP.A00;
                                    if (abstractC46186Lsw instanceof C46203LtD) {
                                        ?? r44 = (C46203LtD) abstractC46186Lsw;
                                        NPK npkA0J4 = AbstractC44810L6p.A0J(r44.A02);
                                        AnonymousClass066.A00(r44.A01);
                                        npkA0J4.A0E(EnumC46611MHt.A1b, "recovery_select_account_");
                                        if (parcelable != null) {
                                            accountLoginSegueRecBaseData2 = (AccountLoginSegueRecBaseData) r44.A02;
                                            accountLoginSegueRecBaseData2.A09 = false;
                                            accountLoginSegueRecBaseData2.A07 = ((OpenIDConnectAccountRecoveryMethodResult) parcelable).mNonce;
                                            accountCandidateModel2 = r44.A00;
                                            ltJ4 = r44;
                                            accountLoginSegueRecBaseData2.A02 = accountCandidateModel2;
                                            enumC46585MGs2 = EnumC46585MGs.A0M;
                                            ltJ3 = ltJ4;
                                        } else {
                                            accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) r44.A02;
                                            accountCandidateModel = r44.A00;
                                            ltJ2 = r44;
                                            accountLoginSegueRecBaseData.A02 = accountCandidateModel;
                                            enumC46585MGs2 = EnumC46585MGs.A0I;
                                            ltJ3 = ltJ2;
                                        }
                                    } else if (abstractC46186Lsw instanceof LtJ) {
                                        LtJ ltJ5 = (LtJ) abstractC46186Lsw;
                                        NPK npkA0J5 = AbstractC44810L6p.A0J(ltJ5.A07);
                                        AnonymousClass066.A00(ltJ5.A01);
                                        npkA0J5.A0E(EnumC46611MHt.A1b, "recovery_select_method_");
                                        if (parcelable != null) {
                                            accountLoginSegueRecBaseData2 = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ5).A02;
                                            accountLoginSegueRecBaseData2.A09 = false;
                                            accountLoginSegueRecBaseData2.A07 = ((OpenIDConnectAccountRecoveryMethodResult) parcelable).mNonce;
                                            accountCandidateModel2 = ltJ5.A00;
                                            ltJ4 = ltJ5;
                                            accountLoginSegueRecBaseData2.A02 = accountCandidateModel2;
                                            enumC46585MGs2 = EnumC46585MGs.A0M;
                                            ltJ3 = ltJ4;
                                        } else {
                                            accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ5).A02;
                                            accountCandidateModel = ltJ5.A00;
                                            ltJ2 = ltJ5;
                                            accountLoginSegueRecBaseData.A02 = accountCandidateModel;
                                            enumC46585MGs2 = EnumC46585MGs.A0I;
                                            ltJ3 = ltJ2;
                                        }
                                    }
                                    ltJ3.A1b(enumC46585MGs2);
                                    break;
                                }
                            } else {
                                AbstractC46186Lsw abstractC46186Lsw2 = (AbstractC46186Lsw) c46211LtP.A00;
                                boolean z2 = abstractC46186Lsw2 instanceof C46207LtH;
                                AbstractC46186Lsw abstractC46186Lsw3 = abstractC46186Lsw2;
                                if (z2) {
                                    abstractC46186Lsw3.A1d();
                                    break;
                                } else if (abstractC46186Lsw2 instanceof C46206LtG) {
                                    C46206LtG c46206LtG = (C46206LtG) abstractC46186Lsw2;
                                    c46206LtG.A1b(EnumC46585MGs.A0K);
                                    C46206LtG.A03(c46206LtG, EnumC46611MHt.A2b);
                                    break;
                                } else if (abstractC46186Lsw2 instanceof LtI) {
                                    LtI ltI = (LtI) abstractC46186Lsw2;
                                    ltI.A00 = C18P.A0D(ltI.A05);
                                    abstractC46186Lsw3 = ltI;
                                    abstractC46186Lsw3.A1d();
                                }
                            }
                        } else {
                            AbstractC46186Lsw abstractC46186Lsw4 = (AbstractC46186Lsw) c46211LtP.A00;
                            if (!(abstractC46186Lsw4 instanceof C46207LtH)) {
                                if (!(abstractC46186Lsw4 instanceof LtI)) {
                                    if (abstractC46186Lsw4 instanceof C46204LtE) {
                                        ?? r3 = (C46204LtE) abstractC46186Lsw4;
                                        if (((AccountLoginSegueRecBaseData) r3.A02).A03 == null) {
                                            InterfaceC50408ORj interfaceC50408ORj = r3.A01;
                                            if (interfaceC50408ORj != null) {
                                                NM3 nm32 = ((AccountLoginActivity) interfaceC50408ORj).A04;
                                                AnonymousClass066.A00(nm32);
                                                nm32.A01();
                                                break;
                                            }
                                        } else {
                                            enumC46585MGs = EnumC46585MGs.A06;
                                            ltJ = r3;
                                        }
                                    }
                                } else {
                                    LtI ltI2 = (LtI) abstractC46186Lsw4;
                                    if (parcelable != null) {
                                        AccountRecoveryValidateCodeMethod$Result accountRecoveryValidateCodeMethod$Result = (AccountRecoveryValidateCodeMethod$Result) parcelable;
                                        boolean z3 = accountRecoveryValidateCodeMethod$Result.mMsgrGrowthAndroidShowSkipPasswordReset;
                                        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData3 = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltI2).A02;
                                        accountLoginSegueRecBaseData3.A09 = z3;
                                        accountLoginSegueRecBaseData3.A08 = accountRecoveryValidateCodeMethod$Result.mSmartLockSaveAfterPwResetGroup;
                                    }
                                    if (ltI2.A03) {
                                        AbstractC22355AkG.A1V(ECF.A10(ltI2.A06), ltI2.getString(2132017817));
                                    }
                                    ltI2.A1b(EnumC46585MGs.A0M);
                                    LtI.A04(ltI2, EnumC46611MHt.A2g);
                                    break;
                                }
                            } else {
                                ?? r32 = (C46207LtH) abstractC46186Lsw4;
                                if (parcelable != null) {
                                    ((AccountLoginSegueRecBaseData) r32.A02).A09 = ((AccountRecoveryValidateCodeMethod$Result) parcelable).mMsgrGrowthAndroidShowSkipPasswordReset;
                                }
                                if (r32.A02) {
                                    AbstractC22355AkG.A1V(ECF.A10(r32.A07), r32.getString(2132017817));
                                }
                                r32.A06.get();
                                ((C48669NFw) r32.A05.get()).A00(ECJ.A09(r32), C0RG.A02, r32.A02 ? C0RG.A00 : C0RG.A01);
                                enumC46585MGs = EnumC46585MGs.A0M;
                                ltJ = r32;
                            }
                            ltJ.A1b(enumC46585MGs);
                            break;
                        }
                        break;
                    case 7:
                        AccountRecoverySearchAccountMethod$Result accountRecoverySearchAccountMethod$Result2 = (AccountRecoverySearchAccountMethod$Result) parcelable;
                        if (accountRecoverySearchAccountMethod$Result2 != null && !accountRecoverySearchAccountMethod$Result2.A00().isEmpty()) {
                            LtJ ltJ6 = (LtJ) c46211LtP.A00;
                            ltJ6.A04 = "";
                            ltJ6.A05 = false;
                            if (accountRecoverySearchAccountMethod$Result2.A00().size() > 1) {
                                ((AccountLoginSegueRecAccountSearch) ((AbstractC44967LEr) ltJ6).A02).A00 = accountRecoverySearchAccountMethod$Result2.A00();
                                enumC46585MGs = EnumC46585MGs.A0H;
                                ltJ = ltJ6;
                            } else {
                                AccountCandidateModel accountCandidateModel4 = (AccountCandidateModel) accountRecoverySearchAccountMethod$Result2.A00().get(0);
                                ltJ6.A00 = accountCandidateModel4;
                                accountCandidateModel4.A03();
                                String str8 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ6).A02).A06;
                                HTL htl = (HTL) ltJ6.A09.get();
                                FbUserSession fbUserSession = ltJ6.A01;
                                AnonymousClass066.A00(fbUserSession);
                                NNZ nnzA0F = htl.A0F(ltJ6.getActivity(), fbUserSession, ltJ6.A0B, C0RG.A15, C0RG.A00, str8, "", "recovery_select_method_");
                                AnonymousClass066.A00(ltJ6.A01);
                                nnzA0F.A03();
                                ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ6).A02).A02 = ltJ6.A00;
                                enumC46585MGs = EnumC46585MGs.A0I;
                                ltJ = ltJ6;
                            }
                            ltJ.A1b(enumC46585MGs);
                            break;
                        } else {
                            LtJ ltJ7 = (LtJ) c46211LtP.A00;
                            ltJ7.A05 = true;
                            ltJ7.A04 = ltJ7.getString(2132017831);
                            ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ7).A02).A04 = null;
                            ltJ7.A1d();
                            LtJ.A04(ltJ7, EnumC46611MHt.A2N);
                            break;
                        }
                        break;
                    case 8:
                        if (!"register_operation".equals(str5)) {
                            str3 = "auth_bypass_operation";
                            break;
                        }
                        break;
                    case 9:
                        if (!"softmatch_auth_operation".equals(str5)) {
                            if ("account_switch_operation".equals(str5)) {
                                AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult3 = (AccountSwitchingAuthenticationResult) parcelable;
                                if (accountSwitchingAuthenticationResult3 != null) {
                                    C46190Lt0 c46190Lt0 = (C46190Lt0) c46211LtP.A00;
                                    C34201GCe c34201GCe2 = c46190Lt0.A02;
                                    AnonymousClass066.A00(c34201GCe2);
                                    AnonymousClass066.A00(c46190Lt0.A00);
                                    c34201GCe2.A00(accountSwitchingAuthenticationResult3);
                                    C34201GCe c34201GCe3 = c46190Lt0.A02;
                                    AnonymousClass066.A00(c34201GCe3);
                                    c34201GCe3.A01(((AccountLoginSegueRegSoftMatchLogin) ((AbstractC44967LEr) c46190Lt0).A02).A0B);
                                }
                                ?? r45 = (C46190Lt0) c46211LtP.A00;
                                C47920MqV c47920MqV2 = r45.A01;
                                AnonymousClass066.A00(c47920MqV2);
                                AnonymousClass066.A00(r45.A00);
                                AbstractC22359AkK.A1Q(C18P.A0V(c47920MqV2.A00), ((C30721Ph) c47920MqV2.A01.get()).A01());
                                c46188Lsy2 = r45;
                            }
                        }
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 10:
                        if (!"sso_login".equals(str5)) {
                            if ("fetch_badge".equals(str5) && (parcelable instanceof FirstPartySsoContextResult) && (iArr = (firstPartySsoContextResult = (FirstPartySsoContextResult) parcelable).A00) != null) {
                                int length = iArr.length;
                                C46192Lt2 c46192Lt2 = (C46192Lt2) c46211LtP.A00;
                                int size = c46192Lt2.A02.size();
                                if (size == 1) {
                                    if (length == 1) {
                                        ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) c46192Lt2).A02).A00 = iArr[0];
                                        NPK npkA0I = AbstractC44813L6s.A0I(c46192Lt2);
                                        int i4 = iArr[0];
                                        C62112rg c62112rgA013 = NPK.A01(npkA0I);
                                        if (c62112rgA013.isSampled()) {
                                            HashMap mapA0w3 = AnonymousClass001.A0w();
                                            NHM.A02(C0RG.A01, mapA0w3, 1);
                                            NHM.A02(C0RG.A0C, mapA0w3, i4);
                                            AbstractC44813L6s.A0z(c62112rgA013, EnumC46611MHt.A3E.name, mapA0w3);
                                        }
                                        c46192Lt2.A1d();
                                        break;
                                    }
                                } else if (size > 1 && length == size) {
                                    int i5 = 0;
                                    do {
                                        AbstractC44811L6q.A07(c46192Lt2, i5).A02 = 0;
                                        AbstractC44811L6q.A07(c46192Lt2, i5).A01 = 0;
                                        AbstractC44811L6q.A07(c46192Lt2, i5).A03 = 0;
                                        AbstractC44811L6q.A07(c46192Lt2, i5).A00 = 0;
                                        int[] iArr2 = firstPartySsoContextResult.A03;
                                        if (iArr2 == null || iArr2[i5] <= 0) {
                                            int[] iArr3 = firstPartySsoContextResult.A02;
                                            if (iArr3 == null || iArr3[i5] <= 0) {
                                                int[] iArr4 = firstPartySsoContextResult.A04;
                                                if (iArr4 == null || iArr4[i5] <= 0) {
                                                    int[] iArr5 = firstPartySsoContextResult.A01;
                                                    if (iArr5 != null && iArr5[i5] > 0) {
                                                        AbstractC44811L6q.A07(c46192Lt2, i5).A00 = iArr5[i5];
                                                        NPK npkA0I2 = AbstractC44813L6s.A0I(c46192Lt2);
                                                        int i6 = i5 + 1;
                                                        int i7 = iArr5[i5];
                                                        c62112rgA01 = NPK.A01(npkA0I2);
                                                        if (c62112rgA01.isSampled()) {
                                                            mapA0w = AnonymousClass001.A0w();
                                                            NHM.A02(C0RG.A01, mapA0w, i6);
                                                            NHM.A02(C0RG.A0u, mapA0w, i7);
                                                            enumC46611MHt2 = EnumC46611MHt.A3B;
                                                            AbstractC44813L6s.A0z(c62112rgA01, enumC46611MHt2.name, mapA0w);
                                                        }
                                                    }
                                                    i5++;
                                                } else {
                                                    AbstractC44811L6q.A07(c46192Lt2, i5).A03 = iArr4[i5];
                                                    NPK npkA0I3 = AbstractC44813L6s.A0I(c46192Lt2);
                                                    int i8 = i5 + 1;
                                                    int i9 = iArr4[i5];
                                                    c62112rgA01 = NPK.A01(npkA0I3);
                                                    if (c62112rgA01.isSampled()) {
                                                        mapA0w = AnonymousClass001.A0w();
                                                        NHM.A02(C0RG.A01, mapA0w, i8);
                                                        NHM.A02(C0RG.A0j, mapA0w, i9);
                                                        enumC46611MHt2 = EnumC46611MHt.A3H;
                                                        AbstractC44813L6s.A0z(c62112rgA01, enumC46611MHt2.name, mapA0w);
                                                    }
                                                    i5++;
                                                }
                                            } else {
                                                AbstractC44811L6q.A07(c46192Lt2, i5).A01 = iArr3[i5];
                                                NPK npkA0I4 = AbstractC44813L6s.A0I(c46192Lt2);
                                                int i10 = i5 + 1;
                                                int i11 = iArr3[i5];
                                                c62112rgA01 = NPK.A01(npkA0I4);
                                                if (c62112rgA01.isSampled()) {
                                                    mapA0w = AnonymousClass001.A0w();
                                                    NHM.A02(C0RG.A01, mapA0w, i10);
                                                    NHM.A02(C0RG.A0N, mapA0w, i11);
                                                    enumC46611MHt2 = EnumC46611MHt.A3F;
                                                    AbstractC44813L6s.A0z(c62112rgA01, enumC46611MHt2.name, mapA0w);
                                                }
                                                i5++;
                                            }
                                        } else {
                                            AbstractC44811L6q.A07(c46192Lt2, i5).A02 = iArr2[i5];
                                            NPK npkA0J6 = AbstractC44810L6p.A0J(c46192Lt2.A06);
                                            int i12 = i5 + 1;
                                            int i13 = iArr2[i5];
                                            c62112rgA01 = NPK.A01(npkA0J6);
                                            if (c62112rgA01.isSampled()) {
                                                mapA0w = AnonymousClass001.A0w();
                                                NHM.A02(C0RG.A01, mapA0w, i12);
                                                NHM.A02(C0RG.A0Y, mapA0w, i13);
                                                enumC46611MHt2 = EnumC46611MHt.A3G;
                                                AbstractC44813L6s.A0z(c62112rgA01, enumC46611MHt2.name, mapA0w);
                                            }
                                            i5++;
                                        }
                                    } while (i5 < size);
                                    c46192Lt2.A1d();
                                }
                            }
                        }
                        c46188Lsy2 = (AbstractC44967LEr) c46211LtP.A00;
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 11:
                        C46188Lsy c46188Lsy3 = (C46188Lsy) c46211LtP.A00;
                        c46188Lsy3.A02 = false;
                        npkA0J = AbstractC44810L6p.A0J(c46188Lsy3.A03);
                        enumC46611MHt = EnumC46611MHt.A39;
                        c46188Lsy = c46188Lsy3;
                        npkA0J.A0A(enumC46611MHt);
                        c46188Lsy2 = c46188Lsy;
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 12:
                        str3 = "authenticateOperation";
                        break;
                    case 13:
                        C46179Lsp c46179Lsp = (C46179Lsp) c46211LtP.A00;
                        int iA00 = C44955LEa.A00((C44955LEa) c46179Lsp.A09.get(), MJG.A0X);
                        C0M4 c0m4 = c46179Lsp.A05;
                        AbstractC44810L6p.A0J(c0m4).A0Q("login_silent", "gatekeeper", iA00);
                        AbstractC44810L6p.A0J(c0m4).A0Q("login_silent", "mobile_config", iA00);
                        if ("login_operation".equals(str5)) {
                            C0M4 c0m42 = c46179Lsp.A01;
                            if (c0m42 != null && c0m42.get() != null) {
                                C104804vY c104804vY = (C104804vY) c46179Lsp.A01.get();
                                FbUserSession fbUserSession2 = c46179Lsp.A00;
                                AnonymousClass066.A00(fbUserSession2);
                                c104804vY.A00(fbUserSession2, "login");
                            }
                            C0M4 c0m43 = c46179Lsp.A04;
                            if (c0m43 != null && c0m43.get() != null) {
                                C37931kS c37931kS = (C37931kS) c0m43.get();
                                AnonymousClass066.A00(c46179Lsp.A00);
                                AbstractC93754aD.A1A((InterfaceC17960lN) c37931kS.A03.get(), C18P.A0V(c37931kS.A04), AbstractC37941kT.A0B);
                            }
                            C0M4 c0m44 = c46179Lsp.A08;
                            if (c0m44 != null && c0m44.get() != null) {
                                ((C48390N2d) c0m44.get()).A02((short) 2);
                            }
                            AbstractC36435HSq.A0s(672).A0G(c46179Lsp.getActivity(), C0RG.A0C);
                            C4MP c4mp = (C4MP) AbstractC272018e.A05(673);
                            FragmentActivity activity = c46179Lsp.getActivity();
                            AbstractC272018e.A0F(c4mp);
                            try {
                                MSE mse = new MSE();
                                mse.A02 = C271818c.A00(132345);
                                mse.A01 = (JKF) C272118f.A01(114736);
                                mse.A00 = activity;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                AbstractC272018e.A0D();
                                AccountLoginSegueSilent accountLoginSegueSilent = (AccountLoginSegueSilent) ((AbstractC44967LEr) c46179Lsp).A02;
                                String str9 = accountLoginSegueSilent.A00;
                                String str10 = accountLoginSegueSilent.A01;
                                if (AbstractC29281Ij.A0D(str9, str10)) {
                                    C0M4 c0m45 = mse.A02;
                                    MQZ mqz = ((C48251My1) c0m45.get()).A00;
                                    str9 = mqz == null ? null : mqz.A01;
                                    MQZ mqz2 = ((C48251My1) c0m45.get()).A00;
                                    str10 = mqz2 == null ? null : mqz2.A00;
                                }
                                if (AbstractC29281Ij.A0A(str9) && (user2 = (User) AbstractC272018e.A05(66265)) != null) {
                                    str9 = user2.A1Y;
                                }
                                ((C48251My1) mse.A02.get()).A00 = null;
                                if (str9 != null && !str9.isEmpty() && str10 != null && !str10.isEmpty()) {
                                    ((Handler) mse.A01.A00.getValue()).post(new O71(new O87(mse)));
                                }
                                ((C49Y) c46179Lsp.A07.get()).Cus("com.facebook.orca.accountlogin.ACTION_MESSENGER_LOGIN");
                                InterfaceC12750aj interfaceC12750aj = c46179Lsp.A03;
                                if (interfaceC12750aj != null && (user = (User) interfaceC12750aj.get()) != null && (str4 = user.A17) != null && (hashSet = ((AccountLoginSegueSilent) ((AbstractC44967LEr) c46179Lsp).A02).A02) != null) {
                                    ((AbstractC44967LEr) c46179Lsp).A01.A04((hashSet.contains(str4) ? EnumC46611MHt.A0A : EnumC46611MHt.A0B).name);
                                }
                                if (c46179Lsp.A1V()) {
                                    C0M4 c0m46 = c46179Lsp.A0A;
                                    if (c0m46.get() != null) {
                                        C48203Mvs c48203Mvs = (C48203Mvs) c0m46.get();
                                        FbUserSession fbUserSession3 = c46179Lsp.A00;
                                        AnonymousClass066.A00(fbUserSession3);
                                        DialogInterfaceOnClickListenerC48749NQv dialogInterfaceOnClickListenerC48749NQvA01 = DialogInterfaceOnClickListenerC48749NQv.A01(c46179Lsp, 11);
                                        if (!EndToEnd.isRunningEndToEndTest()) {
                                            c48203Mvs.A0A.get();
                                            if (AbstractC28351Dx.A01) {
                                                dialogInterfaceOnClickListenerC48749NQvA01.onClick(null, 0);
                                            } else {
                                                C0M4 c0m47 = c48203Mvs.A06;
                                                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m47);
                                                C28051Cd c28051Cd2 = C30721Ph.A03;
                                                if (fbSharedPreferencesA0Q.BRj(c28051Cd2)) {
                                                    C2LH c2lh = c48203Mvs.A0C;
                                                    if (c2lh.A00.Ac4(18312284556319943L) && C18N.A0Q(c0m47).Ac7(c28051Cd2, false)) {
                                                        C48203Mvs.A00(fbUserSession3, c48203Mvs);
                                                    }
                                                    if (c2lh.A00.Ac4(18312284556385480L)) {
                                                        AbstractC93754aD.A1G(C18N.A0Q(c0m47), c28051Cd2);
                                                    }
                                                } else {
                                                    C0M4 c0m48 = c48203Mvs.A07;
                                                    User userAwz = ((C4BJ) c0m48.get()).Awz();
                                                    if (userAwz != null && ((viewerContextAx1 = ((InterfaceC89084Dk) c0m48.get()).Ax1()) == ViewerContext.A01 || !viewerContextAx1.mIsPageContext)) {
                                                        User userAwz2 = ((C4BJ) c0m48.get()).Awz();
                                                        Preconditions.checkNotNull(userAwz2);
                                                        if (userAwz2.A17 == null || ((C4BJ) c0m48.get()).BLl() == null || ((C4BJ) c0m48.get()).Awz().A17.equals(((C4BJ) c0m48.get()).BLl())) {
                                                            C0M4 c0m49 = c48203Mvs.A07;
                                                            if (!(c0m49.get() instanceof AnonymousClass497)) {
                                                                C18960nH.A0F("SaveAccountHelper", AbstractC10760Rg.A0k("Expecting the AuthDataStore to be of type LoggedInUserSessionManager but got ", AnonymousClass001.A0Y(c0m49.get()), " unable to determine if account is multi-network"));
                                                            } else if (((AnonymousClass497) c0m49.get()).Aa9() != C0RG.A00) {
                                                            }
                                                            C37981kX c37981kX = (C37981kX) c48203Mvs.A05.get();
                                                            String str11 = userAwz.A17;
                                                            DblLiteCredentials dblLiteCredentialsA01 = c37981kX.A01(str11);
                                                            if (dblLiteCredentialsA01 == null || AbstractC29281Ij.A0A(dblLiteCredentialsA01.nonce)) {
                                                                if (!c48203Mvs.A0C.A00.Ac4(18312284556254406L)) {
                                                                    if (C18P.A0D(c48203Mvs.A03) - C18O.A06(C18N.A0Q(c48203Mvs.A06), C18N.A0S(AbstractC37941kT.A0K, str11)) > 604800000) {
                                                                    }
                                                                }
                                                                C1YE c1yeA00 = NCD.A00();
                                                                c1yeA00.A05("messaging.accountlogin.accesstoken.AccessTokenRetrieverSpec", "shouldSkipSavingAccount");
                                                                c1yeA00.A00();
                                                                C23061AwO c23061AwOA04 = ((C93784aG) c48203Mvs.A01.get()).A04(AbstractC44810L6p.A05(c48203Mvs.A04));
                                                                c23061AwOA04.A0M(2132024907);
                                                                c23061AwOA04.A05(2132019625);
                                                                c23061AwOA04.A0D(new NQi(2, dialogInterfaceOnClickListenerC48749NQvA01, userAwz, c48203Mvs, fbUserSession3), 2132024906);
                                                                c23061AwOA04.A0B(new NQi(1, dialogInterfaceOnClickListenerC48749NQvA01, userAwz, c48203Mvs, fbUserSession3), 2132021611);
                                                                c23061AwOA04.A0K(false);
                                                                AbstractC22355AkG.A17(c23061AwOA04);
                                                                if (!c48203Mvs.A0C.A00.Ac4(18312284556254406L)) {
                                                                    AbstractC93754aD.A1A((InterfaceC17960lN) c48203Mvs.A03.get(), C18P.A0V(c48203Mvs.A06), C18N.A0S(AbstractC37941kT.A0K, str11));
                                                                }
                                                                ((NMC) c48203Mvs.A09.get()).A04(C18M.A00(909), "account_switch_login_save_dialog");
                                                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "msgr_account_login_flow");
                                                                if (c62112rgA0A.isSampled()) {
                                                                    AbstractC44811L6q.A0x(c62112rgA0A, "save_account_dialog_seen");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                dialogInterfaceOnClickListenerC48749NQvA01.onClick(null, 0);
                                            }
                                        }
                                    } else {
                                        c46179Lsp.A1b(EnumC46585MGs.A0F);
                                    }
                                    C32943Ffd c32943Ffd = (C32943Ffd) c46179Lsp.A06.get();
                                    FbUserSession fbUserSession4 = c46179Lsp.A00;
                                    AnonymousClass066.A00(fbUserSession4);
                                    c32943Ffd.A00(fbUserSession4);
                                    break;
                                }
                            } catch (Throwable th) {
                                AbstractC272018e.A0D();
                                throw th;
                            }
                        }
                        break;
                    case 14:
                        C46183Lst c46183Lst = (C46183Lst) c46211LtP.A00;
                        c46183Lst.A0B = false;
                        c46183Lst.A1b(EnumC46585MGs.A09);
                        AbstractC44810L6p.A0J(c46183Lst.A01).A0C(EnumC46611MHt.A2D);
                        break;
                    case 15:
                        boolean z4 = false;
                        if (!"sso_login".equals(str5)) {
                            if (!"session_expired_auto_login".equals(str5)) {
                                if ("check_device_sharing".equals(str5)) {
                                    MsgrDeviceSharingFilterResult msgrDeviceSharingFilterResult = (MsgrDeviceSharingFilterResult) parcelable;
                                    C46178Lso c46178Lso = (C46178Lso) c46211LtP.A00;
                                    FirstPartySsoSessionInfo firstPartySsoSessionInfo = ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso).A02).A04;
                                    if (firstPartySsoSessionInfo != null) {
                                        String str12 = firstPartySsoSessionInfo.A08;
                                        if (msgrDeviceSharingFilterResult == null || !msgrDeviceSharingFilterResult.A00) {
                                            C28051Cd c28051Cd3 = C46178Lso.A0W;
                                            NPK.A04(c46178Lso, EnumC46611MHt.A1V, AbstractC44810L6p.A0J(c46178Lso.A07), str12);
                                            c46178Lso.A1b(EnumC46585MGs.A08);
                                        } else {
                                            C46178Lso.A08(c46178Lso.A05, firstPartySsoSessionInfo.A05);
                                            NPK.A04(c46178Lso, EnumC46611MHt.A1X, AbstractC44810L6p.A0J(c46178Lso.A07), str12);
                                        }
                                    }
                                }
                                if ("sso_like_oauth_search".equals(str5)) {
                                    C46178Lso c46178Lso2 = (C46178Lso) c46211LtP.A00;
                                    C28051Cd c28051Cd4 = C46178Lso.A0W;
                                    C0M4 c0m410 = c46178Lso2.A07;
                                    AbstractC44812L6r.A0a(c0m410, c46178Lso2).A0I(EnumC46611MHt.A0g, "one_click_oauth_");
                                    AccountRecoverySearchAccountMethod$Result accountRecoverySearchAccountMethod$Result3 = (AccountRecoverySearchAccountMethod$Result) parcelable;
                                    if (accountRecoverySearchAccountMethod$Result3 != null) {
                                        ImmutableList immutableListA002 = accountRecoverySearchAccountMethod$Result3.A00();
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        Iterator it = immutableListA002.iterator();
                                        while (it.hasNext()) {
                                            AccountCandidateModel accountCandidateModel5 = (AccountCandidateModel) it.next();
                                            accountCandidateModel5.A03();
                                            if (C48639NDr.A01(accountCandidateModel5.A00(), ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso2).A02).A06).endsWith("@gmail.com")) {
                                                arrayListA0t.add(accountCandidateModel5);
                                            }
                                        }
                                        if (arrayListA0t.size() == 1 && ((AccountCandidateModel) arrayListA0t.get(0)).enableSSOLikeOauth) {
                                            ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso2).A02).A00 = (AccountCandidateModel) arrayListA0t.get(0);
                                            c46178Lso2.A0N.set(true);
                                        }
                                        NPK npkA0J7 = AbstractC44810L6p.A0J(c0m410);
                                        int size2 = arrayListA0t.size();
                                        int size3 = immutableListA002.size() - arrayListA0t.size();
                                        C62112rg c62112rgA00 = NPK.A00(npkA0J7);
                                        if (c62112rgA00.isSampled()) {
                                            HashMap mapA0w4 = AnonymousClass001.A0w();
                                            NHM.A02(C0RG.A0W, mapA0w4, size2);
                                            NHM.A02(C0RG.A0X, mapA0w4, size3);
                                            c62112rgA00.A6Z("extra", mapA0w4);
                                            AbstractC44811L6q.A0x(c62112rgA00, EnumC46611MHt.A34.name);
                                        }
                                    }
                                    c46178Lso2.A0L.set(true);
                                    C46178Lso.A04(c46178Lso2);
                                    break;
                                }
                            } else {
                                ?? r46 = (C46178Lso) c46211LtP.A00;
                                C28051Cd c28051Cd5 = C46178Lso.A0W;
                                AbstractC44812L6r.A0a(r46.A07, r46).A0G(EnumC46611MHt.A2t, null);
                                c46188Lsy2 = r46;
                            }
                        } else {
                            ?? r47 = (C46178Lso) c46211LtP.A00;
                            C28051Cd c28051Cd6 = C46178Lso.A0W;
                            C0M4 c0m411 = r47.A0C;
                            C18N.A1I(C18P.A0V(c0m411), AbstractC37941kT.A0M, true);
                            if (((AccountLoginSegueSplash) r47.A02).A0A.size() > 1) {
                                z4 = true;
                                C18N.A1I(C18P.A0V(c0m411), C46178Lso.A0V, true);
                            }
                            FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = ((AccountLoginSegueSplash) r47.A02).A04;
                            c46188Lsy2 = r47;
                            if (firstPartySsoSessionInfo2 != null) {
                                NPK.A04(r47, z4 ? EnumC46611MHt.A1W : EnumC46611MHt.A2w, AbstractC44810L6p.A0J(r47.A07), ((AccountLoginSegueSplash) r47.A02).A04.A08);
                                c46188Lsy2 = r47;
                            }
                        }
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 16:
                        if (!"auth_operation".equals(str5)) {
                            if (!"auth_operation_account_switch".equals(str5)) {
                                if ("poll_operation".equals(str5)) {
                                    AnonymousClass066.A00(parcelable);
                                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) ((CheckApprovedMachineMethod$Result) parcelable).A00);
                                    if (immutableListCopyOf.size() >= 1 && ((CheckApprovedMachineMethod$ApprovalStatus) immutableListCopyOf.get(0)).A00.booleanValue()) {
                                        C46191Lt1 c46191Lt1 = (C46191Lt1) c46211LtP.A00;
                                        Handler handler = c46191Lt1.A00;
                                        AnonymousClass066.A00(handler);
                                        handler.removeCallbacks(c46191Lt1.A0D);
                                        LoginErrorData loginErrorData = ((AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02).A00;
                                        c46191Lt1.A1a();
                                        NOy nOy2 = c46191Lt1.A03;
                                        AnonymousClass066.A00(loginErrorData);
                                        nOy2.A06(new PasswordCredentials(String.valueOf(loginErrorData.A00), C0RG.A0C, loginErrorData.A02), "action_auth_two_fac_after_remote_confirmation", 2132017811);
                                        break;
                                    }
                                }
                            } else {
                                Fragment fragment = (Fragment) c46211LtP.A00;
                                if (parcelable == null || !fragment.isAdded()) {
                                    fragment.requireActivity().setResult(0);
                                } else {
                                    fragment.requireActivity().setResult(-1, A00(parcelable));
                                }
                                AbstractC22353AkE.A1B(fragment);
                                break;
                            }
                        }
                        c46188Lsy2 = (AbstractC44967LEr) c46211LtP.A00;
                        c46188Lsy2.A1b(EnumC46585MGs.A09);
                        break;
                    case 17:
                        InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) c46211LtP.A00;
                        if (interfaceC89104Dm.BV1()) {
                            interfaceC89104Dm.resumeWith(C46202LtC.A00);
                            break;
                        }
                        break;
                    case 18:
                        if ("operation_identify_user".equals(str5)) {
                            F4O f4o = (F4O) c46211LtP.A00;
                            CallerContext callerContext = F4O.A14;
                            C0M4 c0m412 = f4o.A0S.A00;
                            AbstractC44810L6p.A0K(c0m412).A0L(EnumC46611MHt.A3o, "", "");
                            AuthIdentifyUserResult authIdentifyUserResult = (AuthIdentifyUserResult) parcelable;
                            if (authIdentifyUserResult != null && (authIdentifyUserResult.A04 || authIdentifyUserResult.A05)) {
                                Context context = f4o.getContext();
                                FragmentActivity activity2 = f4o.getActivity();
                                String str13 = authIdentifyUserResult.A01;
                                if (str13 != null && str13.length() != 0 && (str = authIdentifyUserResult.A02) != null && str.length() != 0 && (str2 = authIdentifyUserResult.A03) != null && str2.length() != 0 && context != null && activity2 != null) {
                                    f4o.A02 = authIdentifyUserResult;
                                    Intent intentA0E = C18N.A0E(context, SwitchOneClickActivity.class);
                                    intentA0E.putExtra("auth_identify_user", authIdentifyUserResult);
                                    AbstractC10200Or.A06(activity2, intentA0E, 3);
                                    break;
                                } else {
                                    F4O.A0D(f4o);
                                    break;
                                }
                            } else {
                                F4O.A0D(f4o);
                                AbstractC44810L6p.A0K(c0m412).A0L(EnumC46611MHt.A3n, "", "");
                                break;
                            }
                        }
                        break;
                    case 19:
                        if ("login_operation".equals(str5)) {
                            LTM ltm = (LTM) c46211LtP.A00;
                            ((C49Y) ECJ.A0d(ltm.A04)).Cus("com.facebook.orca.accountlogin.ACTION_MESSENGER_LOGIN");
                            AbstractC10200Or.A09(ltm.requireContext(), ((C34155G9s) C273418w.A0D(ltm.A02)).A00());
                            C32943Ffd c32943Ffd2 = (C32943Ffd) ECJ.A0d(ltm.A03);
                            FbUserSession fbUserSession5 = ltm.A00;
                            if (fbUserSession5 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c32943Ffd2.A00(fbUserSession5);
                            ltm.requireActivity().finishAffinity();
                            break;
                        }
                        break;
                    default:
                        C46245Lum c46245Lum = (C46245Lum) c46211LtP.A00;
                        NPK npkA0b = AbstractC44812L6r.A0b(c46245Lum.A04);
                        EnumC46611MHt enumC46611MHt4 = EnumC46611MHt.A3i;
                        C62112rg c62112rgA002 = NPK.A00(npkA0b);
                        if (c62112rgA002.isSampled()) {
                            AbstractC44813L6s.A0z(c62112rgA002, enumC46611MHt4.name, null);
                        }
                        Intent intentA00 = A00(parcelable);
                        if (c46245Lum.A00 != null) {
                            AbstractC22359AkK.A1Q(C273418w.A0A(c46245Lum.A05), AbstractC37941kT.A0D);
                            C34425GQr c34425GQr = c46245Lum.A00;
                            if (c34425GQr == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c34425GQr.A05(intentA00);
                            break;
                        }
                        break;
                }
            } else {
                ArrayList arrayListA0E = operationResult.A0E();
                C46211LtP c46211LtP2 = (C46211LtP) mMk;
                if (15 - c46211LtP2.f2767$t == 0) {
                    if ("ig_sso_user_info_fetch".equals(str5)) {
                        C46178Lso c46178Lso3 = (C46178Lso) c46211LtP2.A00;
                        C28051Cd c28051Cd7 = C46178Lso.A0W;
                        C0M4 c0m413 = c46178Lso3.A07;
                        AbstractC44812L6r.A0a(c0m413, c46178Lso3).A0I(EnumC46611MHt.A0g, "ig_sso_");
                        if (arrayListA0E != null) {
                            AbstractC44810L6p.A0J(c0m413).A0A(EnumC46611MHt.A0t);
                            LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = (LinkedFbUserFromIgSessionInfo) arrayListA0E.get(0);
                            if (linkedFbUserFromIgSessionInfo.A07 && !linkedFbUserFromIgSessionInfo.A06) {
                                AbstractC44810L6p.A0J(c0m413).A0A(EnumC46611MHt.A0l);
                                ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso3).A02).A03 = linkedFbUserFromIgSessionInfo;
                                c46178Lso3.A0M.set(true);
                            }
                        }
                        c46178Lso3.A0K.set(true);
                        C46178Lso.A04(c46178Lso3);
                    }
                    if ("ig_sso_from_account_switcher_user_info_fetch".equals(str5)) {
                        C46178Lso c46178Lso4 = (C46178Lso) c46211LtP2.A00;
                        C28051Cd c28051Cd8 = C46178Lso.A0W;
                        C0M4 c0m414 = c46178Lso4.A07;
                        AbstractC44812L6r.A0a(c0m414, c46178Lso4).A0I(EnumC46611MHt.A0g, "ig_sso_");
                        if (arrayListA0E != null && !arrayListA0E.isEmpty()) {
                            AbstractC44810L6p.A0J(c0m414).A0A(EnumC46611MHt.A0n);
                            Iterator it2 = arrayListA0E.iterator();
                            while (it2.hasNext()) {
                                Parcelable parcelable2 = (Parcelable) it2.next();
                                AccountLoginSegueSplash accountLoginSegueSplash = (AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso4).A02;
                                LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo2 = (LinkedFbUserFromIgSessionInfo) parcelable2;
                                SSOAccountModel sSOAccountModel = new SSOAccountModel();
                                String str14 = linkedFbUserFromIgSessionInfo2.A02;
                                sSOAccountModel.A06 = str14;
                                sSOAccountModel.A03 = linkedFbUserFromIgSessionInfo2.A03;
                                sSOAccountModel.A04 = linkedFbUserFromIgSessionInfo2.A01;
                                sSOAccountModel.A08 = linkedFbUserFromIgSessionInfo2.A07;
                                sSOAccountModel.A07 = linkedFbUserFromIgSessionInfo2.A06;
                                sSOAccountModel.A00 = linkedFbUserFromIgSessionInfo2.A00;
                                Preconditions.checkNotNull(str14);
                                Preconditions.checkNotNull(sSOAccountModel.A03);
                                Preconditions.checkNotNull(sSOAccountModel.A04);
                                if (sSOAccountModel.A00()) {
                                    accountLoginSegueSplash.A0B.add(sSOAccountModel);
                                }
                            }
                            c46178Lso4.A0M.set(true);
                        }
                        c46178Lso4.A0K.set(true);
                        C46178Lso.A04(c46178Lso4);
                    }
                }
            }
        }
        nOy.A0A.A1U(nOy.A0B);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v22, types: [X.LEr, X.LtH, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v14, types: [X.Lsp] */
    /* JADX WARN: Type inference failed for: r4v19, types: [X.LEr, X.LtD] */
    /* JADX WARN: Type inference failed for: r4v23, types: [X.LEr] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.Lsy, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.LEr, X.Lso] */
    public static void A02(ServiceException serviceException, NOy nOy) {
        EnumC46585MGs enumC46585MGs;
        NPK npkA0J;
        EnumC46611MHt enumC46611MHt;
        String message;
        String strA1e;
        C46191Lt1 c46191Lt1;
        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData;
        AccountCandidateModel accountCandidateModel;
        LtJ ltJ;
        C46183Lst c46183Lst;
        NPK npkA0K;
        EnumC46611MHt enumC46611MHt2;
        String strA0e;
        ApiErrorResult apiErrorResultA0A;
        StringBuilder sbA0n;
        String str;
        NM3 nm3 = nOy.A0C;
        if (nm3 != null && (strA0e = nOy.A05) != null) {
            if (!AbstractC44810L6p.A1a("_failure", strA0e)) {
                strA0e = AbstractC10760Rg.A0Z(strA0e, "_failure");
            }
            if (serviceException != null) {
                EnumC37701k2 enumC37701k2 = serviceException.errorCode;
                C0M4 c0m4 = nm3.A03.A00;
                ((UserFlowLogger) c0m4.get()).flowMarkError(nm3.A00, TraceFieldType.ErrorCode, enumC37701k2.toString());
                if (enumC37701k2 == EnumC37701k2.API_ERROR && (apiErrorResultA0A = AbstractC44811L6q.A0A(serviceException)) != null) {
                    int iA00 = apiErrorResultA0A.A00();
                    if (iA00 != 405) {
                        if (iA00 == 406) {
                            sbA0n = AnonymousClass001.A0n(strA0e);
                            str = "_two_fac_required";
                        }
                        ((UserFlowLogger) c0m4.get()).flowMarkError(nm3.A00, "api_error_code", String.valueOf(iA00));
                    } else {
                        sbA0n = AnonymousClass001.A0n(strA0e);
                        str = "_checkpoint_required";
                    }
                    strA0e = AnonymousClass001.A0e(str, sbA0n);
                    ((UserFlowLogger) c0m4.get()).flowMarkError(nm3.A00, "api_error_code", String.valueOf(iA00));
                }
            }
            nm3.A04(strA0e);
            nOy.A05 = null;
        }
        MWQ mwq = nOy.A0D;
        if (mwq != null) {
            ((Handler) AbstractC272018e.A05(16396)).post(new ODU(AbstractC93754aD.A0N(mwq.A00), serviceException, mwq));
        }
        MMk mMk = nOy.A0E;
        if (mMk != null) {
            String str2 = nOy.A0F;
            C46211LtP c46211LtP = (C46211LtP) mMk;
            switch (c46211LtP.f2767$t) {
                case 0:
                    C46185Lsv c46185Lsv = (C46185Lsv) c46211LtP.A00;
                    c46185Lsv.A01 = false;
                    npkA0J = AbstractC44810L6p.A0J(c46185Lsv.A02);
                    enumC46611MHt = EnumC46611MHt.A1y;
                    message = serviceException.getMessage();
                    strA1e = c46185Lsv.A1e();
                    npkA0J.A0M(enumC46611MHt, message, strA1e);
                    break;
                case 2:
                    if (!"account_switch_native_sso_operation".equals(str2)) {
                        if (!"auth_open_id_operation".equals(str2) && !"auth_open_id_switch_account_operation".equals(str2)) {
                            if ("auto_identification_device_email_search_account".equals(str2)) {
                                C46193Lt3 c46193Lt3 = (C46193Lt3) c46211LtP.A00;
                                C28051Cd c28051Cd = C46193Lt3.A0x;
                                npkA0J = AbstractC44810L6p.A0J(c46193Lt3.A0S);
                                enumC46611MHt = EnumC46611MHt.A09;
                                message = serviceException.getMessage();
                                strA1e = ECE.A00(436);
                                npkA0J.A0M(enumC46611MHt, message, strA1e);
                                break;
                            }
                        } else {
                            C46193Lt3 c46193Lt32 = (C46193Lt3) c46211LtP.A00;
                            C28051Cd c28051Cd2 = C46193Lt3.A0x;
                            AbstractC44810L6p.A0J(c46193Lt32.A0S).A0M(c46193Lt32.A0D ? EnumC46611MHt.A1q : ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c46193Lt32).A02).A0A.endsWith("@gmail.com") ^ true ? EnumC46611MHt.A1a : EnumC46611MHt.A1y, serviceException.getMessage(), null);
                            break;
                        }
                    } else {
                        C46193Lt3 c46193Lt33 = (C46193Lt3) c46211LtP.A00;
                        C28051Cd c28051Cd3 = C46193Lt3.A0x;
                        C3LI.A00((C3LI) c46193Lt33.A0c.get(), "native_sso_account_switch_fail", null);
                        ((C37931kS) c46193Lt33.A0R.get()).A07(EnumC46611MHt.A1P);
                        break;
                    }
                    break;
                case 3:
                    AbstractC46194Lt4 abstractC46194Lt4 = (AbstractC46194Lt4) c46211LtP.A00;
                    C18N.A0I(abstractC46194Lt4.A09).DBI(str2, serviceException.toString());
                    if ("auth_browser_to_native_sso_operation".equals(str2)) {
                        npkA0K = AbstractC44810L6p.A0K(abstractC46194Lt4.A08);
                        enumC46611MHt2 = EnumC46611MHt.A14;
                    } else if ("auth_nonce_operation".equals(str2)) {
                        npkA0K = AbstractC44810L6p.A0K(abstractC46194Lt4.A08);
                        enumC46611MHt2 = EnumC46611MHt.A15;
                    }
                    NPK.A03(abstractC46194Lt4, enumC46611MHt2, npkA0K);
                    break;
                case 4:
                    if ("logout_operation".equals(str2)) {
                        ?? r4 = (AbstractC44967LEr) c46211LtP.A00;
                        enumC46585MGs = EnumC46585MGs.A0F;
                        c46183Lst = r4;
                        c46183Lst.A1b(enumC46585MGs);
                        break;
                    }
                    break;
                case 5:
                    C46187Lsx.A03((C46187Lsx) c46211LtP.A00, "sso_login_failed");
                    break;
                case 6:
                    if (!"confirm_code".equals(str2)) {
                        if (!"send_code".equals(str2)) {
                            if ("auth_open_id_operation".equals(str2)) {
                                AbstractC46186Lsw abstractC46186Lsw = (AbstractC46186Lsw) c46211LtP.A00;
                                if (abstractC46186Lsw instanceof C46203LtD) {
                                    ?? r42 = (C46203LtD) abstractC46186Lsw;
                                    AbstractC44810L6p.A0J(r42.A02).A0M(EnumC46611MHt.A1a, serviceException.getMessage(), "recovery_select_account_");
                                    accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) r42.A02;
                                    accountCandidateModel = r42.A00;
                                    ltJ = r42;
                                } else if (abstractC46186Lsw instanceof LtJ) {
                                    LtJ ltJ2 = (LtJ) abstractC46186Lsw;
                                    AbstractC44810L6p.A0J(ltJ2.A07).A0M(EnumC46611MHt.A1a, serviceException.getMessage(), "recovery_select_method_");
                                    accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ2).A02;
                                    accountCandidateModel = ltJ2.A00;
                                    ltJ = ltJ2;
                                }
                                accountLoginSegueRecBaseData.A02 = accountCandidateModel;
                                ltJ.A1b(EnumC46585MGs.A0I);
                                break;
                            }
                        } else {
                            AbstractC46186Lsw abstractC46186Lsw2 = (AbstractC46186Lsw) c46211LtP.A00;
                            if (abstractC46186Lsw2 instanceof C46206LtG) {
                                C46206LtG.A03((C46206LtG) abstractC46186Lsw2, EnumC46611MHt.A2X);
                                break;
                            }
                        }
                    } else {
                        AbstractC46186Lsw abstractC46186Lsw3 = (AbstractC46186Lsw) c46211LtP.A00;
                        if (!(abstractC46186Lsw3 instanceof C46207LtH)) {
                            if (abstractC46186Lsw3 instanceof LtI) {
                                LtI ltI = (LtI) abstractC46186Lsw3;
                                ltI.A03 = false;
                                ltI.A08.A00 = "";
                                ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltI).A02).A05 = "";
                                ltI.A1d();
                                LtI.A04(ltI, EnumC46611MHt.A2d);
                                break;
                            }
                        } else {
                            ?? r2 = (C46207LtH) abstractC46186Lsw3;
                            r2.A06.get();
                            ((C48669NFw) r2.A05.get()).A00(ECJ.A09(r2), C0RG.A1O, r2.A02 ? C0RG.A00 : C0RG.A01);
                            r2.A09.A00 = "";
                            ((AccountLoginSegueRecBaseData) r2.A02).A05 = "";
                            c46191Lt1 = r2;
                            c46191Lt1.A1d();
                            break;
                        }
                    }
                    break;
                case 10:
                    C18N.A0I(((C46192Lt2) c46211LtP.A00).A08).DBI(str2, serviceException.toString());
                    break;
                case 11:
                    ?? r43 = (C46188Lsy) c46211LtP.A00;
                    r43.A02 = false;
                    String str3 = EnumC46611MHt.A38.name;
                    NPK npkA0J2 = AbstractC44810L6p.A0J(r43.A03);
                    String strA0k = AbstractC10760Rg.A0k(C46188Lsy.A03(r43), "sso_", str3);
                    C62112rg c62112rgA00 = NPK.A00(npkA0J2);
                    if (c62112rgA00.isSampled()) {
                        AbstractC44811L6q.A0x(c62112rgA00, strA0k);
                    }
                    View view = r43.mView;
                    if (view != null) {
                        C40986JaG c40986JaGA00 = C40986JaG.A00(view, r43.getString(2132033365));
                        c40986JaGA00.A03(5);
                        c40986JaGA00.A01();
                    }
                    enumC46585MGs = EnumC46585MGs.A07;
                    c46183Lst = r43;
                    c46183Lst.A1b(enumC46585MGs);
                    break;
                case 13:
                    if ("login_operation".equals(str2)) {
                        ?? r44 = (C46179Lsp) c46211LtP.A00;
                        ((C48390N2d) r44.A08.get()).A02((short) 3);
                        ((AccountSwitchPerfLogger) C272118f.A01(131476)).A04(serviceException);
                        ((NFx) AbstractC272018e.A05(101383)).A01(r44.A00, serviceException, C0RG.A00);
                        enumC46585MGs = EnumC46585MGs.A0E;
                        c46183Lst = r44;
                        c46183Lst.A1b(enumC46585MGs);
                        break;
                    }
                    break;
                case 14:
                    C46183Lst c46183Lst2 = (C46183Lst) c46211LtP.A00;
                    c46183Lst2.A0B = false;
                    enumC46585MGs = EnumC46585MGs.A07;
                    c46183Lst = c46183Lst2;
                    c46183Lst.A1b(enumC46585MGs);
                    break;
                case 15:
                    if ("ig_sso_user_info_fetch".equals(str2)) {
                        C46178Lso c46178Lso = (C46178Lso) c46211LtP.A00;
                        C28051Cd c28051Cd4 = C46178Lso.A0W;
                        C0M4 c0m42 = c46178Lso.A07;
                        AbstractC44812L6r.A0a(c0m42, c46178Lso).A0I(EnumC46611MHt.A0d, "ig_sso_");
                        AbstractC44810L6p.A0J(c0m42).A0A(EnumC46611MHt.A0s);
                        c46178Lso.A0K.set(true);
                        C46178Lso.A04(c46178Lso);
                    }
                    if ("ig_sso_from_account_switcher_user_info_fetch".equals(str2)) {
                        C46178Lso c46178Lso2 = (C46178Lso) c46211LtP.A00;
                        C28051Cd c28051Cd5 = C46178Lso.A0W;
                        C0M4 c0m43 = c46178Lso2.A07;
                        AbstractC44812L6r.A0a(c0m43, c46178Lso2).A0I(EnumC46611MHt.A0d, "ig_sso_");
                        AbstractC44810L6p.A0J(c0m43).A0A(EnumC46611MHt.A0m);
                        c46178Lso2.A0K.set(true);
                        C46178Lso.A04(c46178Lso2);
                    }
                    if ("sso_login".equals(str2)) {
                        C46178Lso c46178Lso3 = (C46178Lso) c46211LtP.A00;
                        C28051Cd c28051Cd6 = C46178Lso.A0W;
                        C18N.A0I(c46178Lso3.A0A).DBI(str2, serviceException.toString());
                        if (((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso3).A02).A04 != null) {
                            NPK.A04(c46178Lso3, ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso3).A02).A0A.size() > 1 ? EnumC46611MHt.A1Y : EnumC46611MHt.A2y, AbstractC44810L6p.A0J(c46178Lso3.A07), ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso3).A02).A04.A08);
                        }
                        c46178Lso3.A1b(((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso3).A02).A0A.size() == 1 ? EnumC46585MGs.A0A : EnumC46585MGs.A08);
                    }
                    if (!"session_expired_auto_login".equals(str2)) {
                        if ("check_device_sharing".equals(str2)) {
                            C46178Lso c46178Lso4 = (C46178Lso) c46211LtP.A00;
                            if (((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso4).A02).A04 != null) {
                                C28051Cd c28051Cd7 = C46178Lso.A0W;
                                NPK.A04(c46178Lso4, EnumC46611MHt.A1T, AbstractC44810L6p.A0J(c46178Lso4.A07), ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso4).A02).A04.A08);
                            }
                            c46178Lso4.A1b(EnumC46585MGs.A08);
                        }
                        if ("sso_like_oauth_search".equals(str2)) {
                            C46178Lso c46178Lso5 = (C46178Lso) c46211LtP.A00;
                            C28051Cd c28051Cd8 = C46178Lso.A0W;
                            AbstractC44812L6r.A0a(c46178Lso5.A07, c46178Lso5).A0I(EnumC46611MHt.A0d, "one_click_oauth_");
                            c46178Lso5.A0L.set(true);
                            C46178Lso.A04(c46178Lso5);
                            break;
                        }
                    } else {
                        ?? r45 = (C46178Lso) c46211LtP.A00;
                        C28051Cd c28051Cd9 = C46178Lso.A0W;
                        AbstractC44812L6r.A0a(r45.A07, r45).A0G(EnumC46611MHt.A2r, null);
                        C18N.A0I(r45.A0A).DBI(str2, serviceException.toString());
                        if (((AccountLoginSegueSplash) r45.A02).A0A.size() == 1) {
                            enumC46585MGs = EnumC46585MGs.A0A;
                            c46183Lst = r45;
                        } else {
                            enumC46585MGs = EnumC46585MGs.A08;
                            c46183Lst = r45;
                        }
                        c46183Lst.A1b(enumC46585MGs);
                        break;
                    }
                    break;
                case 16:
                    C46191Lt1 c46191Lt12 = (C46191Lt1) c46211LtP.A00;
                    c46191Lt12.A0A.A00 = "";
                    ((AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt12).A02).A03 = "";
                    c46191Lt1 = c46191Lt12;
                    c46191Lt1.A1d();
                    break;
                case 17:
                    C24750yX.A0G(serviceException, 1);
                    C18960nH.A0Q("VrFbSsoLoginOperation", serviceException, "Failed to run SSO Auto Login operation");
                    InterfaceC89104Dm interfaceC89104Dm = (InterfaceC89104Dm) c46211LtP.A00;
                    if (interfaceC89104Dm.BV1()) {
                        interfaceC89104Dm.resumeWith(C46198Lt8.A00);
                        break;
                    }
                    break;
                case 18:
                    C24750yX.A0G(str2, 0);
                    if ("operation_identify_user".equals(str2)) {
                        F4O f4o = (F4O) c46211LtP.A00;
                        CallerContext callerContext = F4O.A14;
                        AbstractC44812L6r.A0b(f4o.A0S).A0L(EnumC46611MHt.A3m, "", "");
                        F4O.A0D(f4o);
                        break;
                    }
                    break;
                case 19:
                    C24750yX.A0I(str2, serviceException);
                    if ("login_operation".equals(str2)) {
                        LTM ltm = (LTM) c46211LtP.A00;
                        ((AccountSwitchPerfLogger) C272118f.A01(131476)).A04(serviceException);
                        ((NFx) AbstractC272018e.A05(101383)).A01(ltm.A00, serviceException, C0RG.A00);
                        break;
                    }
                    break;
                case 20:
                    C24750yX.A0G(serviceException, 1);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    AbstractC93744aC.A1M(serviceException, NHM.A00(C0RG.A0R), mapA0w);
                    C46245Lum c46245Lum = (C46245Lum) c46211LtP.A00;
                    NPK npkA0b = AbstractC44812L6r.A0b(c46245Lum.A04);
                    EnumC46611MHt enumC46611MHt3 = EnumC46611MHt.A3h;
                    C62112rg c62112rgA002 = NPK.A00(npkA0b);
                    if (c62112rgA002.isSampled()) {
                        AbstractC44813L6s.A0z(c62112rgA002, enumC46611MHt3.name, mapA0w);
                    }
                    AbstractC272018e.A05(68401);
                    Context context = c46245Lum.getContext();
                    if (context == null) {
                        throw AnonymousClass001.A0O();
                    }
                    MigColorScheme migColorSchemeA1a = c46245Lum.A1a();
                    C24750yX.A0C(migColorSchemeA1a);
                    C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA1a);
                    c23061AwO.A0K(true);
                    c23061AwO.A0P(c46245Lum.requireContext().getString(2132023212));
                    c23061AwO.A0J(c46245Lum.requireContext().getString(2132023194));
                    c23061AwO.A0A(new GUS(c46245Lum, 5));
                    c23061AwO.A0H(new GUU(c46245Lum, 0));
                    c23061AwO.A03();
                    break;
            }
        }
        nOy.A0A.A1U(nOy.A0B);
    }

    public static void A03(NOy nOy) {
        N1H.A00(nOy.A07, nOy, 3);
    }

    public static void A04(NOy nOy, String str, int i) {
        C62082rd c62082rd = nOy.A0A;
        c62082rd.A1T(nOy.A0B);
        nOy.A02 = c62082rd.isResumed();
        NM3 nm3 = nOy.A0C;
        if (nm3 != null && str != null && !TextUtils.isEmpty(str)) {
            nOy.A05 = str;
            if (!AbstractC44810L6p.A1a("_request", str)) {
                str = AbstractC10760Rg.A0Z(str, "_request");
            }
            nm3.A04(str);
        }
        Context context = c62082rd.getContext();
        if (i == 0 || context == null) {
            return;
        }
        nOy.A07.A1S(nOy.A06 ? new C34820Gfu(context, i) : new C30629EYo(context, i));
    }

    public boolean A05(Bundle bundle, String str, int i) {
        LL8 ll8 = this.A07;
        if (ll8.A1T()) {
            return false;
        }
        String str2 = this.A08;
        if (str2.isEmpty()) {
            return false;
        }
        A04(this, str, i);
        Context context = this.A0A.getContext();
        if (context == null) {
            context = FbInjector.A00();
        }
        ll8.A1R(bundle, AbstractC93754aD.A0N(context), str2);
        return true;
    }

    public boolean A06(Parcelable parcelable, String str, int i) {
        Bundle bundleA0G = C18N.A0G();
        String str2 = this.A09;
        if (str2 != null && !str2.isEmpty()) {
            bundleA0G.putParcelable(str2, parcelable);
        }
        return A05(bundleA0G, str, i);
    }
}
