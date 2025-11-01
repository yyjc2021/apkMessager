package com.facebook.messaging.accountlogin.fragment.segue;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountlogin.AccountLoginActivity;
import com.facebook.messaging.accountlogin.fragment.AccountLoginFbAccessTokenFromPluginFragment;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import p000X.AbstractC10200Or;
import p000X.AbstractC272018e;
import p000X.AbstractC33022Fia;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44967LEr;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0C4;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C34155G9s;
import p000X.C46177Lsm;
import p000X.C46178Lso;
import p000X.C46179Lsp;
import p000X.C46180Lsq;
import p000X.C46182Lss;
import p000X.C46183Lst;
import p000X.C46184Lsu;
import p000X.C46185Lsv;
import p000X.C46187Lsx;
import p000X.C46188Lsy;
import p000X.C46190Lt0;
import p000X.C46191Lt1;
import p000X.C46192Lt2;
import p000X.C46193Lt3;
import p000X.C46203LtD;
import p000X.C46204LtE;
import p000X.C46205LtF;
import p000X.C46206LtG;
import p000X.C46207LtH;
import p000X.C46211LtP;
import p000X.C47734MnJ;
import p000X.C47919MqU;
import p000X.C48251My1;
import p000X.C49550NqR;
import p000X.C49551NqS;
import p000X.C96464fU;
import p000X.ECF;
import p000X.EnumC46585MGs;
import p000X.G07;
import p000X.GTB;
import p000X.HVy;
import p000X.InterfaceC50460OTs;
import p000X.LtI;
import p000X.LtJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class AccountLoginSegueBase implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(24);
    public boolean A00;
    public final EnumC46585MGs A01;
    public final boolean A02;

    public AccountLoginSegueBase(Parcel parcel) {
        this.A02 = C18P.A1S(parcel);
        this.A01 = (EnumC46585MGs) parcel.readSerializable();
    }

    public static boolean A01(AbstractC44967LEr abstractC44967LEr, AccountLoginSegueBase accountLoginSegueBase, InterfaceC50460OTs interfaceC50460OTs) {
        return accountLoginSegueBase.A08(abstractC44967LEr, interfaceC50460OTs, true);
    }

    private boolean A08(AbstractC44967LEr abstractC44967LEr, InterfaceC50460OTs interfaceC50460OTs, boolean z) {
        Bundle bundle = abstractC44967LEr.mArguments;
        if (bundle != null) {
            bundle.putParcelable("segue_params", this);
        } else {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("segue_params", this);
            abstractC44967LEr.setArguments(bundleA0G);
        }
        String strA0Y = AnonymousClass001.A0Y(abstractC44967LEr);
        C0X0 c0x0BH4 = interfaceC50460OTs.BH4();
        boolean z2 = this.A02;
        boolean z3 = true;
        if (!z2) {
            int i = 0;
            while (i < c0x0BH4.A0T()) {
                c0x0BH4.A0v();
                i++;
                z3 = false;
            }
        } else if (strA0Y != null && !A05() && z) {
            for (int iA0T = c0x0BH4.A0T() - 1; iA0T >= 0; iA0T--) {
                if (strA0Y.equals(((C0A7) c0x0BH4.A0d(iA0T)).A0A)) {
                    c0x0BH4.A1O(((C0A7) c0x0BH4.A0d(iA0T)).A0A, 0);
                    return false;
                }
            }
        }
        C0A7 c0a7A0F = ECF.A0F(interfaceC50460OTs.BH4());
        if (!this.A00) {
            c0a7A0F.A0F(z2 ? R.anim._name_removed__res_0x7f01008b : 0, R.anim._name_removed__res_0x7f01008f, R.anim._name_removed__res_0x7f01008a, R.anim._name_removed__res_0x7f010090);
        }
        c0a7A0F.A0P(abstractC44967LEr, R.id._name_removed__res_0x7f0b08f6);
        c0a7A0F.A0X(strA0Y);
        c0a7A0F.A06();
        return z3;
    }

    public int A02() {
        if (this instanceof AccountLoginSegueMainScreen) {
            return 1;
        }
        return this instanceof AccountLoginSegueCheckpoint ? 2 : 0;
    }

    public abstract AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs);

    /* JADX WARN: Removed duplicated region for block: B:87:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(AccountLoginSegueBase accountLoginSegueBase) {
        String str;
        String str2;
        if (this instanceof AccountLoginSegueRegSoftMatchLogin) {
            AccountLoginSegueRegSoftMatchLogin accountLoginSegueRegSoftMatchLogin = (AccountLoginSegueRegSoftMatchLogin) this;
            if (accountLoginSegueBase instanceof AccountLoginSegueRecPassword) {
                AccountLoginSegueRecPassword accountLoginSegueRecPassword = (AccountLoginSegueRecPassword) accountLoginSegueBase;
                if (!TextUtils.isEmpty(accountLoginSegueRecPassword.A00)) {
                    RecoveredAccount recoveredAccount = accountLoginSegueRecPassword.A04;
                    if (!TextUtils.isEmpty(recoveredAccount != null ? recoveredAccount.A01 : "")) {
                        RecoveredAccount recoveredAccount2 = accountLoginSegueRecPassword.A04;
                        str2 = recoveredAccount2 != null ? recoveredAccount2.A01 : "";
                    }
                } else if (TextUtils.isEmpty(accountLoginSegueRecPassword.A00) || TextUtils.isEmpty(accountLoginSegueRecPassword.A06)) {
                    return;
                } else {
                    str2 = accountLoginSegueRecPassword.A06;
                }
                accountLoginSegueRegSoftMatchLogin.A09 = str2;
                accountLoginSegueRegSoftMatchLogin.A0A = accountLoginSegueRecPassword.A00;
                return;
            }
            return;
        }
        if (this instanceof AccountLoginSegueRecBaseData) {
            AccountLoginSegueRecBaseData accountLoginSegueRecBaseData = (AccountLoginSegueRecBaseData) this;
            if (accountLoginSegueBase instanceof AccountLoginSegueRecBaseData) {
                AccountLoginSegueRecBaseData accountLoginSegueRecBaseData2 = (AccountLoginSegueRecBaseData) accountLoginSegueBase;
                accountLoginSegueRecBaseData.A03 = accountLoginSegueRecBaseData2.A03;
                accountLoginSegueRecBaseData.A06 = accountLoginSegueRecBaseData2.A06;
                accountLoginSegueRecBaseData.A04 = accountLoginSegueRecBaseData2.A04;
                accountLoginSegueRecBaseData.A00 = accountLoginSegueRecBaseData2.A00;
                accountLoginSegueRecBaseData.A01 = accountLoginSegueRecBaseData2.A01;
                accountLoginSegueRecBaseData.A02 = accountLoginSegueRecBaseData2.A02;
                accountLoginSegueRecBaseData.A05 = accountLoginSegueRecBaseData2.A05;
                accountLoginSegueRecBaseData.A09 = accountLoginSegueRecBaseData2.A09;
                accountLoginSegueRecBaseData.A07 = accountLoginSegueRecBaseData2.A07;
                return;
            }
            return;
        }
        if (this instanceof AccountLoginSegueCredentials) {
            AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) this;
            if (accountLoginSegueBase instanceof AccountLoginSegueRecPassword) {
                AccountLoginSegueRecPassword accountLoginSegueRecPassword2 = (AccountLoginSegueRecPassword) accountLoginSegueBase;
                RecoveredAccount recoveredAccount3 = accountLoginSegueRecPassword2.A04;
                if (TextUtils.isEmpty(recoveredAccount3 != null ? recoveredAccount3.A01 : "") || TextUtils.isEmpty(accountLoginSegueRecPassword2.A00)) {
                    if (!TextUtils.isEmpty(accountLoginSegueRecPassword2.A06) && !TextUtils.isEmpty(accountLoginSegueRecPassword2.A00)) {
                        str = accountLoginSegueRecPassword2.A06;
                    }
                    if (TextUtils.isEmpty(accountLoginSegueRecPassword2.A00) && "smartlock_save_after_ar".equals(accountLoginSegueRecPassword2.A08)) {
                        ((C48251My1) accountLoginSegueCredentials.A05.get()).A00(accountLoginSegueRecPassword2.A06, accountLoginSegueRecPassword2.A00);
                        return;
                    }
                }
                RecoveredAccount recoveredAccount4 = accountLoginSegueRecPassword2.A04;
                str = recoveredAccount4 != null ? recoveredAccount4.A01 : "";
                accountLoginSegueCredentials.A0G = str;
                accountLoginSegueCredentials.A0F = accountLoginSegueRecPassword2.A00;
                accountLoginSegueCredentials.A0E = "account_recovery";
                if (TextUtils.isEmpty(accountLoginSegueRecPassword2.A00)) {
                }
            }
        }
    }

    public boolean A05() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean A06(FbUserSession fbUserSession, InterfaceC50460OTs interfaceC50460OTs) {
        if (this instanceof AccountLoginSegueCheckpoint) {
            AccountLoginSegueCheckpoint accountLoginSegueCheckpoint = (AccountLoginSegueCheckpoint) this;
            G07 g07 = (G07) AbstractC272018e.A05(101311);
            accountLoginSegueCheckpoint.A00 = g07;
            boolean z = accountLoginSegueCheckpoint.A03;
            Preconditions.checkNotNull(g07);
            try {
                if (z) {
                    Context context = (Context) interfaceC50460OTs;
                    String str = accountLoginSegueCheckpoint.A02;
                    String str2 = accountLoginSegueCheckpoint.A01;
                    Activity activity = (Activity) interfaceC50460OTs;
                    C24750yX.A0G(fbUserSession, 0);
                    if (str == null) {
                        return true;
                    }
                    Uri uriA04 = C0C4.A04(str);
                    if (uriA04 != null) {
                        GTB.A03(activity, context, null, uriA04, fbUserSession, (GTB) C273418w.A0D(g07.A00), null, AbstractC33022Fia.A00(str2), 1, false);
                    }
                } else {
                    Context context2 = (Context) interfaceC50460OTs;
                    String str3 = accountLoginSegueCheckpoint.A02;
                    String str4 = accountLoginSegueCheckpoint.A01;
                    C24750yX.A0G(fbUserSession, 0);
                    if (str3 == null) {
                        return true;
                    }
                    Uri uriA042 = C0C4.A04(str3);
                    if (uriA042 != null) {
                        ((GTB) C273418w.A0D(g07.A00)).A0E(context2, uriA042, fbUserSession, AbstractC33022Fia.A00(str4));
                    }
                }
                return true;
            } catch (SecurityException | UnsupportedOperationException unused) {
                return true;
            }
        }
        if (this instanceof AccountLoginSegueSilent) {
            return A01(new C46179Lsp(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueTOSAcceptance) {
            return A01(new C46182Lss(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueSplash) {
            AccountLoginSegueSplash accountLoginSegueSplash = (AccountLoginSegueSplash) this;
            accountLoginSegueSplash.A05 = C271918d.A00(131282);
            return A01(new C46178Lso(), accountLoginSegueSplash, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueMainScreen) {
            AccountLoginSegueMainScreen accountLoginSegueMainScreen = (AccountLoginSegueMainScreen) this;
            accountLoginSegueMainScreen.A00 = (C34155G9s) C272118f.A01(98400);
            AccountSwitchPerfLogger.A01(AbstractC44810L6p.A08(accountLoginSegueMainScreen.A01), "MainActivityLaunched");
            AbstractC93764aE.A0g();
            if (C18N.A1X(C1CO.A08(), 36315009345201488L) && (interfaceC50460OTs instanceof Activity)) {
                try {
                    ((C96464fU) C1C7.A04(C18O.A0C().A03((Activity) interfaceC50460OTs), 49566)).A02();
                } catch (Exception e) {
                    C18960nH.A0H("PFT_Account_switcher", "Exception with launching PFT during account switch: %s", e);
                }
            }
            C34155G9s c34155G9s = accountLoginSegueMainScreen.A00;
            Preconditions.checkNotNull(c34155G9s);
            AbstractC10200Or.A09((Context) interfaceC50460OTs, c34155G9s.A00());
            return true;
        }
        if (this instanceof AccountLoginSegueLogout) {
            return A01(new C46177Lsm(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueTwoFacAuth) {
            return A01(new C46191Lt1(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueSmartlock) {
            C46183Lst c46183Lst = new C46183Lst();
            c46183Lst.A01 = AbstractC44811L6q.A0G();
            c46183Lst.A03 = AbstractC44814L6t.A0K(c46183Lst);
            c46183Lst.A04 = C271918d.A00(670);
            c46183Lst.A05 = C271918d.A00(16396);
            c46183Lst.A02 = new C27801Bb(c46183Lst, 49309);
            c46183Lst.A06 = new C47734MnJ(c46183Lst);
            c46183Lst.A08 = new C49551NqS(c46183Lst, 5);
            c46183Lst.A09 = new C46211LtP(c46183Lst, 14);
            c46183Lst.A07 = new C49550NqR(c46183Lst, 5);
            c46183Lst.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return A01(c46183Lst, this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueSSOInstagram) {
            return A01(new C46184Lsu(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueSSOFacebook) {
            return A01(new C46192Lt2(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueSSO) {
            return A01(new C46188Lsy(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRegSoftMatchLogin) {
            return A01(new C46190Lt0(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRecSmartAuthPin) {
            return A01(new C46207LtH(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRecSecurity) {
            return A01(new C46205LtF(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRecPin) {
            return A01(new LtI(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRecPassword) {
            return A01(new C46204LtE(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRecMethodSelection) {
            return A01(new C46206LtG(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRecAccountSelection) {
            return A01(new C46203LtD(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueRecAccountSearch) {
            return A01(new LtJ(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueNewSSOInstagram) {
            return A01(new C46187Lsx(), this, interfaceC50460OTs);
        }
        if (this instanceof AccountLoginSegueFbAccessTokenFromPlugin) {
            return A01(new AccountLoginFbAccessTokenFromPluginFragment(), this, interfaceC50460OTs);
        }
        if (!(this instanceof AccountLoginSegueCredentials)) {
            return this instanceof AccountLoginSegueClearCheckpoint ? A01(new C46180Lsq(), this, interfaceC50460OTs) : A08(new C46185Lsv(), interfaceC50460OTs, false);
        }
        AccountLoginSegueCredentials accountLoginSegueCredentials = (AccountLoginSegueCredentials) this;
        accountLoginSegueCredentials.A06 = (C47919MqU) AbstractC272018e.A05(132362);
        accountLoginSegueCredentials.A04 = C271918d.A00(131282);
        C46193Lt3 c46193Lt3 = new C46193Lt3();
        AccountLoginActivity accountLoginActivity = (AccountLoginActivity) interfaceC50460OTs;
        AccountLoginSegueBase accountLoginSegueBase = accountLoginActivity.A05;
        if (accountLoginSegueBase != null && accountLoginSegueBase.A01 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString(AbstractC56223RyW.A00(15), accountLoginActivity.A05.A01.toString());
            c46193Lt3.setArguments(bundleA0G);
        }
        return A01(c46193Lt3, accountLoginSegueCredentials, interfaceC50460OTs);
    }

    public boolean A07(AbstractC44967LEr abstractC44967LEr, InterfaceC50460OTs interfaceC50460OTs) {
        return A01(abstractC44967LEr, this, interfaceC50460OTs);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(describeContents());
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeSerializable(this.A01);
    }

    public AccountLoginSegueBase(EnumC46585MGs enumC46585MGs, boolean z) {
        this.A01 = enumC46585MGs;
        this.A02 = z;
    }
}
