package com.facebook.auth.login.p006ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.account.recovery.common.model.AccountCandidateContactPoint;
import com.facebook.account.recovery.common.model.AccountCandidateContactPointList;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC29281Ij;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18N;
import p000X.L85;

/* loaded from: classes9.dex */
public final class LoginErrorData implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(28);
    public long A00;
    public AccountCandidateModel A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static LoginErrorData A00(String str) {
        if (str == null) {
            C18960nH.A02(LoginErrorData.class, "Null CAA TwoFac error response");
            return new LoginErrorData();
        }
        try {
            return A01(A02(str).getJSONObject("error_data").toString());
        } catch (JSONException e) {
            C18960nH.A05(LoginErrorData.class, "JSON Exception", e);
            return new LoginErrorData();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LoginErrorData A01(String str) throws JSONException {
        AccountCandidateModel accountCandidateModel;
        LoginErrorData loginErrorData = new LoginErrorData();
        if (AbstractC29281Ij.A09(str)) {
            return loginErrorData;
        }
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            try {
                loginErrorData.A06 = jSONObjectA18.getString("machine_id");
            } catch (JSONException e) {
                C18960nH.A05(LoginErrorData.class, "JSON Exception", e);
            }
            try {
                loginErrorData.A00 = jSONObjectA18.getLong("uid");
            } catch (JSONException e2) {
                C18960nH.A05(LoginErrorData.class, "JSON Exception", e2);
            }
            try {
                loginErrorData.A02 = jSONObjectA18.getString("auth_token");
            } catch (JSONException e3) {
                C18960nH.A05(LoginErrorData.class, "JSON Exception", e3);
            }
            try {
                loginErrorData.A05 = jSONObjectA18.getString("login_first_factor");
            } catch (JSONException e4) {
                C18960nH.A05(LoginErrorData.class, "JSON Exception", e4);
            }
            try {
                if (jSONObjectA18.has("cpl_info")) {
                    JSONObject jSONObject = jSONObjectA18.getJSONObject("cpl_info");
                    AccountCandidateContactPointList accountCandidateContactPointList = null;
                    if (jSONObject.has("profile_pic_uri")) {
                        String string = jSONObject.getString("profile_pic_uri");
                        if (jSONObject.has("id")) {
                            String string2 = jSONObject.getString("id");
                            if (jSONObject.has("name")) {
                                String string3 = jSONObject.getString("name");
                                if (jSONObject.has("first_name")) {
                                    String string4 = jSONObject.getString("first_name");
                                    int i = jSONObject.has("cpl_group") ? jSONObject.getInt("cpl_group") : 0;
                                    int i2 = jSONObject.has("smart_auth_group") ? jSONObject.getInt("smart_auth_group") : 0;
                                    int i3 = jSONObject.has("password_reset_nonce_length") ? jSONObject.getInt("password_reset_nonce_length") : 6;
                                    if (jSONObject.has("contactpoints")) {
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        JSONObject jSONObject2 = jSONObject.getJSONObject("contactpoints");
                                        for (int i4 = 0; i4 < jSONObject2.length(); i4++) {
                                            JSONObject jSONObject3 = jSONObject2.getJSONObject(Integer.toString(i4));
                                            if (jSONObject3.has("id")) {
                                                String string5 = jSONObject3.getString("id");
                                                if (jSONObject3.has("display")) {
                                                    String string6 = jSONObject3.getString("display");
                                                    if (jSONObject3.has("type")) {
                                                        String string7 = jSONObject3.getString("type");
                                                        AccountCandidateContactPoint accountCandidateContactPoint = new AccountCandidateContactPoint();
                                                        accountCandidateContactPoint.f3497id = string5;
                                                        accountCandidateContactPoint.displayContactInfo = string6;
                                                        accountCandidateContactPoint.contactType = string7;
                                                        arrayListA0t.add(accountCandidateContactPoint);
                                                    }
                                                }
                                            }
                                        }
                                        accountCandidateContactPointList = new AccountCandidateContactPointList();
                                        accountCandidateContactPointList.candidateContactPoints = arrayListA0t;
                                    }
                                    accountCandidateModel = new AccountCandidateModel();
                                    AbstractC44813L6s.A0u(accountCandidateModel);
                                    accountCandidateModel.f3498id = string2;
                                    accountCandidateModel.name = string3;
                                    accountCandidateModel.networkName = null;
                                    accountCandidateModel.profilePictureUri = string;
                                    accountCandidateModel.contactPoints = accountCandidateContactPointList;
                                    accountCandidateModel.skipInitiateView = false;
                                    accountCandidateModel.fdrNonce = null;
                                    accountCandidateModel.arSkipResetPasswordGroup = null;
                                    accountCandidateModel.buttonShowIcon = false;
                                    accountCandidateModel.whatsAppFirst = false;
                                    accountCandidateModel.isLowPriForCpl = false;
                                    accountCandidateModel.A07 = false;
                                    accountCandidateModel.firstName = string4;
                                    accountCandidateModel.loginInArGroup = 0;
                                    accountCandidateModel.inlineCplGroup = i;
                                    accountCandidateModel.smartAuthGroup = i2;
                                    accountCandidateModel.smartAuthGroupNew = 0;
                                    accountCandidateModel.emailAboveSmsGroup = false;
                                    accountCandidateModel.earIdUploadEligible = false;
                                    accountCandidateModel.earOldPasswordEligible = false;
                                    accountCandidateModel.passwordResetNonceLength = i3;
                                    accountCandidateModel.sharedPhoneNonceLength = 6;
                                    accountCandidateModel.cplSmsRetrieverAutoSubmitTestGroup = null;
                                    accountCandidateModel.nonceSendStatus = 0;
                                    accountCandidateModel.xsContentVariant = null;
                                    accountCandidateModel.laraAuthMethod = 0;
                                    accountCandidateModel.sharedPhoneNumber = null;
                                    accountCandidateModel.msgrSsoGroup = null;
                                    accountCandidateModel.showDblCplInterstitial = false;
                                    accountCandidateModel.assistiveLoginGroup = "none";
                                    accountCandidateModel.flashCallGroup = null;
                                    accountCandidateModel.enableSSOLikeOauth = false;
                                    accountCandidateModel.isPasswordAsIdentifier = false;
                                    accountCandidateModel.initiateViewLithoMigration = "";
                                    AbstractC44813L6s.A0v(accountCandidateModel, false);
                                } else {
                                    accountCandidateModel = null;
                                }
                                loginErrorData.A01 = accountCandidateModel;
                            }
                        }
                    }
                }
            } catch (JSONException e5) {
                C18960nH.A05(LoginErrorData.class, "JSON Exception", e5);
            }
            if (jSONObjectA18.has("in_oauth_test")) {
                loginErrorData.A04 = "true";
            }
            if (jSONObjectA18.has("in_auto_login_oauth_test")) {
                loginErrorData.A09 = true;
            }
            if (jSONObjectA18.has("in_auto_login_oauth_switcher_test")) {
                loginErrorData.A08 = true;
            }
            if (jSONObjectA18.has("in_non_gmail_oauth_test")) {
                loginErrorData.A0A = true;
            }
            try {
                loginErrorData.A07 = jSONObjectA18.getString("url");
            } catch (JSONException e6) {
                C18960nH.A05(LoginErrorData.class, "JSON Exception", e6);
            }
            loginErrorData.A03 = jSONObjectA18.getString("flow_id");
            return loginErrorData;
        } catch (JSONException e7) {
            C18960nH.A05(LoginErrorData.class, "JSON Exception", e7);
            return loginErrorData;
        }
    }

    public static JSONObject A02(String str) {
        try {
            return C18N.A18(C18N.A18(str).getString("error"));
        } catch (JSONException e) {
            C18960nH.A05(LoginErrorData.class, "JSON Exception", e);
            return AnonymousClass001.A15();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeString(this.A02);
        parcel.writeString(this.A06);
        parcel.writeString(this.A05);
        parcel.writeString(this.A04);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeString(this.A03);
    }
}
