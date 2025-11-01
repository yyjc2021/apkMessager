package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class LtJ extends AbstractC46186Lsw {
    public static final String __redex_internal_original_name = "AccountLoginRecSearchAccountFragment";
    public AccountCandidateModel A00;
    public FbUserSession A01;
    public C34820Gfu A02;
    public NOy A03;
    public boolean A05;
    public NOy A06;
    public final C0M4 A09 = C271918d.A00(670);
    public final C0M4 A0D = AbstractC36436HSr.A0X();
    public final C0M4 A07 = AbstractC44811L6q.A0G();
    public final C0M4 A08 = AbstractC44814L6t.A0K(this);
    public final C47727MnC A0A = new C47727MnC(this);
    public final OZR A0B = new C49550NqR(this, 2);
    public final MMk A0E = new C46211LtP(this, 7);
    public final C47736MnL A0C = new C47736MnL();
    public String A04 = "";

    public static void A03(LtJ ltJ) {
        C0M4 c0m4 = ltJ.A0D;
        AbstractC44815L6u.A1F(c0m4, C18N.A0V(c0m4), 725096220);
        ltJ.A1a();
        C34820Gfu c34820Gfu = ltJ.A02;
        if (c34820Gfu == null) {
            c34820Gfu = new C34820Gfu(ltJ.getContext(), 2132023203);
            ltJ.A02 = c34820Gfu;
        }
        c34820Gfu.ABM();
        C1E6.A0D(LFk.A00(ltJ, 11), ((C44965LEo) AbstractC272018e.A07(ltJ.requireContext(), 66710)).A00("account_recovery"));
    }

    public static void A04(LtJ ltJ, EnumC46611MHt enumC46611MHt) {
        String strA00;
        String str;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str2 = ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02).A06;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        Integer num = C0RG.A05;
        if (zIsEmpty) {
            mapA0w.put(NHM.A00(num), "");
        } else {
            String strA002 = NHM.A00(num);
            mapA0w.put(strA002, str2);
            if (C18O.A1V(str2, Patterns.EMAIL_ADDRESS)) {
                strA00 = NHM.A00(C0RG.A06);
                str = "email";
            } else {
                boolean zA1V = C18O.A1V(str2, Patterns.PHONE);
                strA00 = NHM.A00(C0RG.A06);
                str = zA1V ? "phone" : "not_email_or_phone";
            }
            mapA0w.put(strA00, str);
            mapA0w.put(strA002, str2);
        }
        NPK npkA0J = AbstractC44810L6p.A0J(ltJ.A07);
        AnonymousClass066.A00(ltJ.A01);
        npkA0J.A0O(enumC46611MHt, mapA0w);
    }

    public static void A05(LtJ ltJ, String str) {
        AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams;
        String strA0T;
        AccountLoginSegueRecBaseData accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltJ).A02;
        RecoveredAccount recoveredAccount = accountLoginSegueRecBaseData.A04;
        String str2 = recoveredAccount != null ? recoveredAccount.A01 : "";
        String str3 = accountLoginSegueRecBaseData.A06;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        C30841Pv c30841Pv = ((AbstractC46186Lsw) ltJ).A04;
        C1QL c1ql = C1QL.A2V;
        if (zIsEmpty) {
            String strA04 = c30841Pv.A04(c1ql);
            if (strA04 == null) {
                strA04 = "";
            }
            accountRecoverySearchAccountMethodParams = new AccountRecoverySearchAccountMethodParams(str3, null, str, strA04);
        } else {
            String strA042 = c30841Pv.A04(c1ql);
            if (strA042 == null) {
                strA042 = "";
            }
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) str2);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("mcuid", immutableListM411of);
            try {
                strA0T = C37991kY.A00().A0T(mapA0w);
            } catch (AbstractC79203mA e) {
                C18960nH.A05(AccountRecoverySearchAccountMethodParams.class, "jsonEncode search assisted data failed", e);
                strA0T = null;
            }
            accountRecoverySearchAccountMethodParams = new AccountRecoverySearchAccountMethodParams();
            accountRecoverySearchAccountMethodParams.A0E = "";
            accountRecoverySearchAccountMethodParams.A04 = "";
            accountRecoverySearchAccountMethodParams.A06 = strA0T;
            accountRecoverySearchAccountMethodParams.A07 = str;
            accountRecoverySearchAccountMethodParams.A02 = strA042;
            accountRecoverySearchAccountMethodParams.A0A = "";
            accountRecoverySearchAccountMethodParams.A0B = "";
            accountRecoverySearchAccountMethodParams.A0C = "messenger_cuid";
            accountRecoverySearchAccountMethodParams.A0I = null;
            accountRecoverySearchAccountMethodParams.A0D = "";
            AbstractC44815L6u.A16(accountRecoverySearchAccountMethodParams);
        }
        ltJ.A06.A06(accountRecoverySearchAccountMethodParams, "action_recovery_search_account", 2132023203);
    }

    @Override // p000X.AbstractC883449r
    public void A16() {
        C18N.A0V(this.A0D).markerEnd(725105460, (short) 2);
    }

    @Override // p000X.AbstractC46186Lsw, p000X.AbstractC44967LEr, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A01 = fbUserSessionA09;
        AnonymousClass066.A00(fbUserSessionA09);
        C62112rg.A0A(AbstractC93754aD.A0K(), C18M.A00(2102));
        NOy nOy = new NOy(this, ((AbstractC44967LEr) this).A01, AbstractC44967LEr.A01(this), this.A0E, "account_recovery_search_account", "search_account", "accountRecoverySearchAccountParamsKey", false);
        NOy.A03(nOy);
        this.A06 = nOy;
    }
}
