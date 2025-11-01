package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import android.text.TextUtils;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.protocol.UserTypeResult;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import java.util.ArrayList;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C44955LEa;
import p000X.C48639NDr;
import p000X.EnumC46585MGs;
import p000X.MHA;
import p000X.MJG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AccountLoginSegueSplash extends AccountLoginSegueBase {
    public AccountCandidateModel A00;
    public LoginErrorData A01;
    public InstagramSSOUserInfo A02;
    public LinkedFbUserFromIgSessionInfo A03;
    public FirstPartySsoSessionInfo A04;
    public C0M4 A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public List A0A;
    public List A0B;
    public boolean A0C;

    public AccountLoginSegueSplash() {
        super(EnumC46585MGs.A0B, false);
        this.A00 = null;
        this.A0A = AnonymousClass001.A0t();
        this.A0B = AnonymousClass001.A0t();
        this.A06 = "";
        super.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private boolean A00() {
        InstagramSSOUserInfo instagramSSOUserInfo = this.A02;
        if (instagramSSOUserInfo == null) {
            return false;
        }
        UserTypeResult userTypeResult = ((InstagramUserInfo) instagramSSOUserInfo).A00;
        String str = userTypeResult.A01;
        if ((!"instagram".equals(str) && !"facebook".equals(str) && !"messenger_only".equals(str)) || instagramSSOUserInfo.A00.A02 == null || userTypeResult.A03 == null || userTypeResult.A06 == null || TextUtils.isEmpty(userTypeResult.A00) || TextUtils.isEmpty(instagramSSOUserInfo.A00.A02)) {
            return false;
        }
        String str2 = ((InstagramUserInfo) instagramSSOUserInfo).A00.A01;
        return "facebook".equals(str2) || "messenger_only".equals(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        InstagramSSOUserInfo instagramSSOUserInfo;
        FirstPartySsoSessionInfo firstPartySsoSessionInfo;
        String str;
        String str2;
        String str3;
        AccountLoginSegueNewSSOInstagram accountLoginSegueNewSSOInstagram;
        List list;
        if (enumC46585MGs == EnumC46585MGs.A09) {
            return new AccountLoginSegueSilent();
        }
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A0A;
        AccountLoginSegueSSOInstagram accountLoginSegueSSOInstagram = null;
        AccountLoginSegueNewSSOInstagram accountLoginSegueNewSSOInstagram2 = null;
        accountLoginSegueSSOInstagram = null;
        accountLoginSegueSSOInstagram = null;
        if (enumC46585MGs == enumC46585MGs2 || enumC46585MGs == EnumC46585MGs.A08) {
            if (A00()) {
                List list2 = this.A0A;
                if (list2.isEmpty() || (instagramSSOUserInfo = this.A02) == null || (((str = (firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) list2.get(0)).A08) == null || !str.equals(((InstagramUserInfo) instagramSSOUserInfo).A00.A00)) && ((str2 = firstPartySsoSessionInfo.A09) == null || !str2.equals(((InstagramUserInfo) instagramSSOUserInfo).A00.A00)))) {
                    InstagramSSOUserInfo instagramSSOUserInfo2 = this.A02;
                    accountLoginSegueSSOInstagram = new AccountLoginSegueSSOInstagram(EnumC46585MGs.A0D, true);
                    accountLoginSegueSSOInstagram.A01 = instagramSSOUserInfo2;
                }
            }
            List list3 = this.A0A;
            if (list3.size() != 1) {
                enumC46585MGs2 = EnumC46585MGs.A08;
            }
            AccountLoginSegueSSOFacebook accountLoginSegueSSOFacebook = new AccountLoginSegueSSOFacebook(enumC46585MGs2, false);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            accountLoginSegueSSOFacebook.A06 = arrayListA0t;
            arrayListA0t.addAll(list3);
            accountLoginSegueSSOFacebook.A02 = null;
            accountLoginSegueSSOFacebook.A03 = accountLoginSegueSSOInstagram;
            return accountLoginSegueSSOFacebook;
        }
        EnumC46585MGs enumC46585MGs3 = EnumC46585MGs.A0D;
        if (enumC46585MGs == enumC46585MGs3) {
            if (A00()) {
                InstagramSSOUserInfo instagramSSOUserInfo3 = this.A02;
                AccountLoginSegueSSOInstagram accountLoginSegueSSOInstagram2 = new AccountLoginSegueSSOInstagram(enumC46585MGs3, false);
                accountLoginSegueSSOInstagram2.A01 = instagramSSOUserInfo3;
                return accountLoginSegueSSOInstagram2;
            }
        } else if (enumC46585MGs != EnumC46585MGs.A07) {
            if (enumC46585MGs == EnumC46585MGs.A0O) {
                FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = this.A04;
                if (firstPartySsoSessionInfo2 != null) {
                    String str4 = firstPartySsoSessionInfo2.A08;
                    return new AccountLoginSegueRegSoftMatchLogin(new RecoveredAccount(str4, "", "", firstPartySsoSessionInfo2.A06, StringFormatUtil.formatStrLocaleSafe("https://graph.facebook.com/%s/picture?type=large", str4), 0, false), C0RG.A01, "");
                }
            } else {
                if (enumC46585MGs != EnumC46585MGs.A0T) {
                    EnumC46585MGs enumC46585MGs4 = EnumC46585MGs.A02;
                    if (enumC46585MGs != enumC46585MGs4) {
                        EnumC46585MGs enumC46585MGs5 = EnumC46585MGs.A0G;
                        if (enumC46585MGs == enumC46585MGs5) {
                            LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = this.A03;
                            if (linkedFbUserFromIgSessionInfo != null && (str3 = this.A07) != null) {
                                AccountLoginSegueNewSSOInstagram accountLoginSegueNewSSOInstagram3 = new AccountLoginSegueNewSSOInstagram(enumC46585MGs5, false);
                                accountLoginSegueNewSSOInstagram3.A01 = linkedFbUserFromIgSessionInfo;
                                accountLoginSegueNewSSOInstagram3.A02 = str3;
                                accountLoginSegueNewSSOInstagram = accountLoginSegueNewSSOInstagram3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                accountLoginSegueNewSSOInstagram2 = accountLoginSegueNewSSOInstagram;
                            }
                        } else {
                            EnumC46585MGs enumC46585MGs6 = EnumC46585MGs.A0P;
                            if (enumC46585MGs == enumC46585MGs6) {
                                AccountLoginSegueSmartlock accountLoginSegueSmartlock = new AccountLoginSegueSmartlock(enumC46585MGs6, false);
                                accountLoginSegueSmartlock.A01 = null;
                                accountLoginSegueSmartlock.A04 = null;
                                accountLoginSegueSmartlock.A07 = null;
                                return accountLoginSegueSmartlock;
                            }
                            if (enumC46585MGs == EnumC46585MGs.A0R) {
                                list = this.A0B;
                                AccountLoginSegueSSO accountLoginSegueSSO = new AccountLoginSegueSSO(EnumC46585MGs.A0R, false);
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                accountLoginSegueSSO.A06 = arrayListA0t2;
                                arrayListA0t2.addAll(list);
                                accountLoginSegueNewSSOInstagram = accountLoginSegueSSO;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                accountLoginSegueNewSSOInstagram2 = accountLoginSegueNewSSOInstagram;
                            } else if (enumC46585MGs == EnumC46585MGs.A0C) {
                                return new AccountLoginSegueFbAccessTokenFromPlugin();
                            }
                        }
                    } else if (this.A00 != null) {
                        if (((C44955LEa) this.A05.get()).A01(MJG.A0Z) == 1) {
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            arrayListA0t3.add(new SSOAccountModel(this.A00, C48639NDr.A01(this.A00.A00(), this.A06)));
                            list = arrayListA0t3;
                            AccountLoginSegueSSO accountLoginSegueSSO2 = new AccountLoginSegueSSO(EnumC46585MGs.A0R, false);
                            ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                            accountLoginSegueSSO2.A06 = arrayListA0t22;
                            arrayListA0t22.addAll(list);
                            accountLoginSegueNewSSOInstagram = accountLoginSegueSSO2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            accountLoginSegueNewSSOInstagram2 = accountLoginSegueNewSSOInstagram;
                        } else {
                            AccountCandidateModel accountCandidateModel = this.A00;
                            String strA01 = C48639NDr.A01(accountCandidateModel.A00(), this.A06);
                            MHA mha = MHA.SSO_LIKE_OAUTH;
                            AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs = new AccountLoginSegueAutoIdentificationOauthContinueAs(enumC46585MGs4, true);
                            accountLoginSegueAutoIdentificationOauthContinueAs.A01 = accountCandidateModel;
                            accountLoginSegueAutoIdentificationOauthContinueAs.A08 = strA01;
                            accountLoginSegueAutoIdentificationOauthContinueAs.A03 = mha;
                            accountLoginSegueAutoIdentificationOauthContinueAs.A00 = 25;
                            accountLoginSegueNewSSOInstagram = accountLoginSegueAutoIdentificationOauthContinueAs;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            accountLoginSegueNewSSOInstagram2 = accountLoginSegueNewSSOInstagram;
                        }
                    }
                    return accountLoginSegueNewSSOInstagram2;
                }
                if (this.A0A.size() == 1) {
                    return new AccountLoginSegueTwoFacAuth(this.A01, ((FirstPartySsoSessionInfo) this.A0A.get(0)).A05, "", this.A09, this.A08, this.A0C);
                }
            }
            return new AccountLoginSegueMainScreen();
        }
        return new AccountLoginSegueCredentials(false);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 15;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.A02, i);
        parcel.writeTypedList(this.A0A);
    }
}
