package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.OpenIDConnectAccountRecoveryMethodParams;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import java.util.ArrayList;

/* renamed from: X.NqR */
/* loaded from: classes9.dex */
public final class C49550NqR implements OZR {

    /* renamed from: $t */
    public final int f2894$t;
    public final Object A00;

    public C49550NqR(Object obj, int i) {
        this.f2894$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OZR
    public boolean AH9(Bundle bundle) {
        boolean z;
        Bundle bundleA07;
        NOy nOy;
        AccountCandidateModel accountCandidateModel;
        String str;
        String str2;
        NOy nOy2;
        boolean z2;
        String str3;
        String str4;
        String str5;
        C46210LtO c46210LtO;
        MMk mMk;
        C46188Lsy c46188Lsy;
        switch (this.f2894$t) {
            case 0:
                C46185Lsv c46185Lsv = (C46185Lsv) this.A00;
                Context context = c46185Lsv.getContext();
                C0X0 c0x0 = c46185Lsv.mFragmentManager;
                boolean zA05 = false;
                if (context != null && C0A8.A01(c0x0) && !c46185Lsv.A01) {
                    c46185Lsv.A01 = true;
                    try {
                        NOy nOy3 = new NOy(c46185Lsv, ((AbstractC44967LEr) c46185Lsv).A01, new C46210LtO(context, c46185Lsv.A0A), c46185Lsv.A0B, "open_id_auth", "auth_open_id_operation", "openIDCredentials", false);
                        NOy.A03(nOy3);
                        zA05 = nOy3.A05(bundle, "action_auth_with_open_id", 2132017811);
                        return zA05;
                    } catch (IllegalStateException unused) {
                    }
                }
                return zA05;
            case 1:
                C46193Lt3 c46193Lt3 = (C46193Lt3) this.A00;
                Context context2 = c46193Lt3.getContext();
                C0X0 c0x02 = c46193Lt3.mFragmentManager;
                if (context2 == null || !C0A8.A01(c0x02)) {
                    return false;
                }
                C28051Cd c28051Cd = C46193Lt3.A0x;
                C46210LtO c46210LtO2 = new C46210LtO(context2, c46193Lt3.A0o);
                MMk mMk2 = c46193Lt3.A0p;
                NM3 nm3 = ((AbstractC44967LEr) c46193Lt3).A01;
                if (c46193Lt3.A1X() == MGO.A06) {
                    str = "auth_open_id_switch_account_operation";
                    str2 = "open_id_auth_switch_accounts";
                } else {
                    str = "auth_open_id_operation";
                    str2 = "open_id_auth";
                }
                nOy2 = new NOy(c46193Lt3, nm3, c46210LtO2, mMk2, str2, str, "openIDCredentials", false);
                NOy.A03(nOy2);
                c46193Lt3.A06 = nOy2;
                return nOy2.A05(bundle, "action_auth_with_open_id", 2132017811);
            case 2:
                LtJ ltJ = (LtJ) this.A00;
                z = false;
                if (ltJ.getContext() != null) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("device_emails");
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("openid_tokens");
                    if (stringArrayList != null && !stringArrayList.isEmpty() && !ltJ.A00.A00().isEmpty()) {
                        String str6 = ltJ.A00.f3498id;
                        Integer num = C0RG.A15;
                        OpenIDConnectAccountRecoveryMethodParams openIDConnectAccountRecoveryMethodParams = new OpenIDConnectAccountRecoveryMethodParams();
                        openIDConnectAccountRecoveryMethodParams.A01 = str6;
                        openIDConnectAccountRecoveryMethodParams.A02 = stringArrayList;
                        openIDConnectAccountRecoveryMethodParams.A03 = stringArrayList2;
                        openIDConnectAccountRecoveryMethodParams.A00 = num;
                        openIDConnectAccountRecoveryMethodParams.A04 = false;
                        bundleA07 = ECG.A07();
                        bundleA07.putParcelable("openIDConnectAccountRecoveryParamsKey", openIDConnectAccountRecoveryMethodParams);
                        nOy = new NOy(ltJ, ((AbstractC44967LEr) ltJ).A01, null, ((AbstractC46186Lsw) ltJ).A05, C18M.A00(225), "auth_open_id_operation", "openIDCredentials", false);
                        NOy.A03(nOy);
                        ltJ.A03 = nOy;
                        return nOy.A05(bundleA07, "action_auth_with_open_id", 2132017811);
                    }
                    NPK npkA0J = AbstractC44810L6p.A0J(ltJ.A07);
                    AnonymousClass066.A00(ltJ.A01);
                    npkA0J.A0E(EnumC46611MHt.A1f, "recovery_select_method_");
                }
                return z;
            case 3:
                C46203LtD c46203LtD = (C46203LtD) this.A00;
                z = false;
                if (c46203LtD.getContext() != null) {
                    ArrayList<String> stringArrayList3 = bundle.getStringArrayList("device_emails");
                    ArrayList<String> stringArrayList4 = bundle.getStringArrayList("openid_tokens");
                    if (stringArrayList4 != null && stringArrayList3 != null && !stringArrayList3.isEmpty() && (accountCandidateModel = c46203LtD.A00) != null && !accountCandidateModel.A00().isEmpty()) {
                        String str7 = c46203LtD.A00.f3498id;
                        Integer num2 = C0RG.A15;
                        OpenIDConnectAccountRecoveryMethodParams openIDConnectAccountRecoveryMethodParams2 = new OpenIDConnectAccountRecoveryMethodParams();
                        openIDConnectAccountRecoveryMethodParams2.A01 = str7;
                        openIDConnectAccountRecoveryMethodParams2.A02 = stringArrayList3;
                        openIDConnectAccountRecoveryMethodParams2.A03 = stringArrayList4;
                        openIDConnectAccountRecoveryMethodParams2.A00 = num2;
                        openIDConnectAccountRecoveryMethodParams2.A04 = false;
                        bundleA07 = ECG.A07();
                        bundleA07.putParcelable("openIDConnectAccountRecoveryParamsKey", openIDConnectAccountRecoveryMethodParams2);
                        nOy = new NOy(c46203LtD, ((AbstractC44967LEr) c46203LtD).A01, null, ((AbstractC46186Lsw) c46203LtD).A05, C18M.A00(225), "auth_open_id_operation", "openIDCredentials", false);
                        NOy.A03(nOy);
                        return nOy.A05(bundleA07, "action_auth_with_open_id", 2132017811);
                    }
                }
                return z;
            case 4:
                C46188Lsy c46188Lsy2 = (C46188Lsy) this.A00;
                Context context3 = c46188Lsy2.getContext();
                C0X0 c0x03 = c46188Lsy2.mFragmentManager;
                z2 = false;
                if (context3 == null || !C0A8.A01(c0x03) || c46188Lsy2.A02) {
                    return false;
                }
                c46188Lsy2.A02 = true;
                str3 = "auth_open_id_operation";
                str4 = "open_id_auth";
                str5 = "openIDCredentials";
                c46210LtO = new C46210LtO(context3, c46188Lsy2.A0A);
                mMk = c46188Lsy2.A0B;
                c46188Lsy = c46188Lsy2;
                nOy2 = new NOy(c46188Lsy, ((AbstractC44967LEr) c46188Lsy).A01, c46210LtO, mMk, str4, str3, str5, z2);
                NOy.A03(nOy2);
                return nOy2.A05(bundle, "action_auth_with_open_id", 2132017811);
            case 5:
                C46183Lst c46183Lst = (C46183Lst) this.A00;
                Context context4 = c46183Lst.getContext();
                C0X0 c0x04 = c46183Lst.mFragmentManager;
                z2 = false;
                if (context4 == null || !C0A8.A01(c0x04) || c46183Lst.A0B) {
                    return false;
                }
                c46183Lst.A0B = true;
                str3 = "auth_open_id_operation";
                str4 = "open_id_auth";
                str5 = "openIDCredentials";
                c46210LtO = new C46210LtO(context4, c46183Lst.A08);
                mMk = c46183Lst.A09;
                c46188Lsy = c46183Lst;
                nOy2 = new NOy(c46188Lsy, ((AbstractC44967LEr) c46188Lsy).A01, c46210LtO, mMk, str4, str3, str5, z2);
                NOy.A03(nOy2);
                return nOy2.A05(bundle, "action_auth_with_open_id", 2132017811);
            case 6:
                ArrayList<String> stringArrayList5 = bundle.getStringArrayList("openid_tokens");
                if (stringArrayList5 != null) {
                    F4O f4o = (F4O) this.A00;
                    CallerContext callerContext = F4O.A14;
                    f4o.A0D = stringArrayList5;
                }
                return true;
            default:
                z = false;
                AddAccountDialogFragment addAccountDialogFragment = (AddAccountDialogFragment) this.A00;
                if (addAccountDialogFragment.getContext() != null) {
                    boolean z3 = AddAccountDialogFragment.A0H;
                    addAccountDialogFragment.A1Y(bundle);
                    addAccountDialogFragment.A1e(addAccountDialogFragment.A09 ? "open_id_auth_switch_accounts_auto_login" : "open_id_auth_switch_accounts", bundle);
                    return true;
                }
                return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OZR
    public void CI9(int i) {
        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData;
        AccountCandidateModel accountCandidateModel;
        LtJ ltJ;
        EnumC46585MGs enumC46585MGs;
        LtJ ltJ2;
        Handler handlerA0I;
        Runnable odq;
        switch (this.f2894$t) {
            case 0:
                C46185Lsv c46185Lsv = (C46185Lsv) this.A00;
                Context context = c46185Lsv.getContext();
                if (context != null) {
                    handlerA0I = AbstractC93734aB.A0I(c46185Lsv.A07);
                    odq = new ODQ(context, this, i);
                    handlerA0I.post(odq);
                    break;
                }
                break;
            case 1:
                C46193Lt3 c46193Lt3 = (C46193Lt3) this.A00;
                String string = c46193Lt3.getString(i);
                C28051Cd c28051Cd = C46193Lt3.A0x;
                c46193Lt3.A0F = true;
                c46193Lt3.A0C = string;
                c46193Lt3.A1d();
                break;
            case 2:
                LtJ ltJ3 = (LtJ) this.A00;
                AbstractC44810L6p.A0J(ltJ3.A07).A0M(EnumC46611MHt.A1a, null, "recovery_select_method_");
                accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ3).A02;
                accountCandidateModel = ltJ3.A00;
                ltJ = ltJ3;
                accountLoginSegueRecBaseData.A02 = accountCandidateModel;
                enumC46585MGs = EnumC46585MGs.A0I;
                ltJ2 = ltJ;
                ltJ2.A1b(enumC46585MGs);
                break;
            case 3:
                C46203LtD c46203LtD = (C46203LtD) this.A00;
                AbstractC44810L6p.A0J(c46203LtD.A02).A0M(EnumC46611MHt.A1a, null, "recovery_select_account_");
                accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46203LtD).A02;
                accountCandidateModel = c46203LtD.A00;
                ltJ = c46203LtD;
                accountLoginSegueRecBaseData.A02 = accountCandidateModel;
                enumC46585MGs = EnumC46585MGs.A0I;
                ltJ2 = ltJ;
                ltJ2.A1b(enumC46585MGs);
                break;
            case 4:
                C46188Lsy c46188Lsy = (C46188Lsy) this.A00;
                Context context2 = c46188Lsy.getContext();
                if (context2 != null) {
                    handlerA0I = AbstractC93734aB.A0I(c46188Lsy.A07);
                    odq = new ODR(context2, this, i);
                    handlerA0I.post(odq);
                    break;
                }
                break;
            case 5:
                C46183Lst c46183Lst = (C46183Lst) this.A00;
                Context context3 = c46183Lst.getContext();
                if (context3 != null) {
                    AbstractC93734aB.A0I(c46183Lst.A05).post(new ODS(context3, this, i));
                }
                enumC46585MGs = EnumC46585MGs.A07;
                ltJ2 = c46183Lst;
                ltJ2.A1b(enumC46585MGs);
                break;
            case 6:
                break;
            default:
                AddAccountDialogFragment addAccountDialogFragment = (AddAccountDialogFragment) this.A00;
                boolean z = AddAccountDialogFragment.A0H;
                handlerA0I = AbstractC93754aD.A0I(addAccountDialogFragment.A0E);
                odq = new OBN(addAccountDialogFragment, i);
                handlerA0I.post(odq);
                break;
        }
    }
}
