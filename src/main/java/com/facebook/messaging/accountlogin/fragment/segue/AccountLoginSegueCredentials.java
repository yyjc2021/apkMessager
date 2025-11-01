package com.facebook.messaging.accountlogin.fragment.segue;

import android.os.Parcel;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountlogin.helper.SSOAccountModel;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import java.util.ArrayList;
import java.util.HashSet;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C271818c;
import p000X.C44955LEa;
import p000X.C47919MqU;
import p000X.C48639NDr;
import p000X.EnumC46585MGs;
import p000X.MHA;
import p000X.MJG;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class AccountLoginSegueCredentials extends AccountLoginSegueBase {
    public int A00;
    public AccountCandidateModel A01;
    public LoginErrorData A02;
    public FirstPartySsoSessionInfo A03;
    public C0M4 A04;
    public C0M4 A05;
    public C47919MqU A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public HashSet A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;

    public AccountLoginSegueCredentials(boolean z) {
        super(EnumC46585MGs.A07, z);
        this.A05 = C271818c.A00(132345);
        this.A0A = "";
        this.A0D = "";
        this.A0G = "";
        this.A0F = "";
        this.A0E = "";
        this.A09 = "";
        this.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase
    public AccountLoginSegueBase A03(EnumC46585MGs enumC46585MGs) {
        AccountLoginSegueSilent accountLoginSegueSilent;
        AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs;
        EnumC46585MGs enumC46585MGs2 = EnumC46585MGs.A09;
        if (enumC46585MGs == enumC46585MGs2) {
            HashSet hashSet = this.A0I;
            String str = this.A0A;
            String str2 = this.A0D;
            accountLoginSegueSilent = new AccountLoginSegueSilent(enumC46585MGs2, false);
            accountLoginSegueSilent.A00 = str;
            accountLoginSegueSilent.A01 = str2;
            if (hashSet != null) {
                accountLoginSegueSilent.A02 = hashSet;
            }
        } else {
            EnumC46585MGs enumC46585MGs3 = EnumC46585MGs.A0L;
            accountLoginSegueSilent = null;
            if (enumC46585MGs == enumC46585MGs3) {
                AccountLoginSegueRecAccountSearch accountLoginSegueRecAccountSearch = new AccountLoginSegueRecAccountSearch(this, enumC46585MGs3, this.A0A);
                accountLoginSegueRecAccountSearch.A00 = AnonymousClass001.A0t();
                accountLoginSegueRecAccountSearch.A01 = true;
                return accountLoginSegueRecAccountSearch;
            }
            if (enumC46585MGs == EnumC46585MGs.A0T) {
                AnonymousClass066.A00(this.A02);
                return new AccountLoginSegueTwoFacAuth(this.A02, this.A0A, this.A0D, this.A0C, this.A0B, this.A0K);
            }
            if (enumC46585MGs == EnumC46585MGs.A04) {
                String str3 = this.A08;
                if (str3 != null) {
                    return new AccountLoginSegueCheckpoint(str3, this.A07);
                }
            } else {
                EnumC46585MGs enumC46585MGs4 = EnumC46585MGs.A0Q;
                if (enumC46585MGs == enumC46585MGs4) {
                    AnonymousClass066.A00(this.A02);
                    LoginErrorData loginErrorData = this.A02;
                    AccountLoginSegueRecSmartAuthPin accountLoginSegueRecSmartAuthPin = new AccountLoginSegueRecSmartAuthPin(this, enumC46585MGs4, this.A0A);
                    ((AccountLoginSegueRecBaseData) accountLoginSegueRecSmartAuthPin).A02 = loginErrorData.A01;
                    return accountLoginSegueRecSmartAuthPin;
                }
                EnumC46585MGs enumC46585MGs5 = EnumC46585MGs.A02;
                if (enumC46585MGs == enumC46585MGs5) {
                    if (this.A01 != null) {
                        if (((C44955LEa) this.A04.get()).A01(MJG.A0Z) == 1) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            arrayListA0t.add(new SSOAccountModel(this.A01, C48639NDr.A01(this.A01.A00(), this.A09)));
                            AccountLoginSegueSSO accountLoginSegueSSO = new AccountLoginSegueSSO(EnumC46585MGs.A0R, false);
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            accountLoginSegueSSO.A06 = arrayListA0t2;
                            arrayListA0t2.addAll(arrayListA0t);
                            accountLoginSegueAutoIdentificationOauthContinueAs = accountLoginSegueSSO;
                        } else {
                            AccountCandidateModel accountCandidateModel = this.A01;
                            String strA01 = C48639NDr.A01(accountCandidateModel.A00(), this.A09);
                            AccountLoginSegueAutoIdentificationOauthContinueAs accountLoginSegueAutoIdentificationOauthContinueAs2 = new AccountLoginSegueAutoIdentificationOauthContinueAs(enumC46585MGs5, true);
                            accountLoginSegueAutoIdentificationOauthContinueAs2.A01 = accountCandidateModel;
                            accountLoginSegueAutoIdentificationOauthContinueAs2.A08 = strA01;
                            accountLoginSegueAutoIdentificationOauthContinueAs2.A03 = MHA.AUTO_IDENTIFICATION_WITH_DEVICE_EMAIL;
                            accountLoginSegueAutoIdentificationOauthContinueAs2.A00 = 25;
                            accountLoginSegueAutoIdentificationOauthContinueAs = accountLoginSegueAutoIdentificationOauthContinueAs2;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return accountLoginSegueAutoIdentificationOauthContinueAs;
                    }
                } else if (enumC46585MGs == EnumC46585MGs.A0O) {
                    FirstPartySsoSessionInfo firstPartySsoSessionInfo = this.A03;
                    if (firstPartySsoSessionInfo == null) {
                        return new AccountLoginSegueMainScreen();
                    }
                    String str4 = firstPartySsoSessionInfo.A08;
                    return new AccountLoginSegueRegSoftMatchLogin(new RecoveredAccount(str4, "", "", firstPartySsoSessionInfo.A06, StringFormatUtil.formatStrLocaleSafe("https://graph.facebook.com/%s/picture?type=small&access_token=3140702482705885|0070f6a4ace25c284262d8b2cccb4cdf", str4), 0, false), C0RG.A01, "");
                }
            }
        }
        return accountLoginSegueSilent;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 2;
    }

    @Override // com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0A);
        parcel.writeString(this.A0D);
        parcel.writeString(this.A0G);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0E);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A0B);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeString(this.A0C);
    }

    public AccountLoginSegueCredentials() {
        super(EnumC46585MGs.A07, true);
        this.A05 = C271818c.A00(132345);
        this.A0G = "";
        this.A0F = "";
        this.A0E = "";
        this.A09 = "";
        this.A00 = 0;
        this.A0H = "";
        this.A0A = "";
        this.A0D = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
