package com.facebook.oauthaccountlinking;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.msgroauthaccountlinking.MsgrOAuthAccountLinkingActivity;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.spotify.sdk.android.auth.AuthorizationResponse;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36434HSp;
import p000X.AbstractC44812L6r;
import p000X.AbstractC76803hP;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C06T;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C48439N5e;
import p000X.C49425Nns;
import p000X.C99824lL;
import p000X.ECE;
import p000X.ECI;
import p000X.InterfaceC50856OfS;
import p000X.LFk;
import p000X.Nt2;
import p000X.Nt3;

/* loaded from: classes9.dex */
public class OAuthAccountLinkingActivity extends OAuthAccountLinkingActivityBase {
    public boolean A00;
    public boolean A01;

    public static final C49425Nns A0A() throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(C48439N5e.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.oauthaccountlinking.OAuthAccountLinkingGetLoginURLQueryMutation.BuilderForOauthIntegrationId");
            return (C49425Nns) objA0n;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) throws Exception {
        AuthorizationResponse authorizationResponse;
        String strA13;
        Bundle bundleExtra;
        super.onActivityResult(i, i2, intent);
        if (i == 530245) {
            if (i2 != -1 || intent == null || (bundleExtra = intent.getBundleExtra("EXTRA_AUTH_RESPONSE")) == null || bundleExtra.getParcelable("response") == null) {
                authorizationResponse = new AuthorizationResponse(C0RG.A0N, null, null, null, null, null, 0);
            } else {
                authorizationResponse = null;
                Bundle bundleExtra2 = intent.getBundleExtra("EXTRA_AUTH_RESPONSE");
                if (bundleExtra2 != null) {
                    authorizationResponse = (AuthorizationResponse) bundleExtra2.getParcelable("response");
                }
            }
            C24750yX.A0C(authorizationResponse);
            String str = authorizationResponse.A03;
            String str2 = authorizationResponse.A06;
            if (!C24750yX.areEqual(str2, this.A04)) {
                strA13 = AbstractC10760Rg.A13("State mismatch: ", str2, " != ", this.A04, " | Spotify SDK says: ", authorizationResponse.A04);
            } else if (authorizationResponse.A01 == C0RG.A00 && str != null && str.length() != 0) {
                OAuthAccountLinkingActivityBase.A03(this, str, str2, false);
                this.A04 = "";
                return;
            } else {
                strA13 = authorizationResponse.A04;
                if (strA13 == null) {
                    strA13 = str == null ? "Auth code is null" : "Unknown error";
                }
            }
            setResult(0, AbstractC44812L6r.A0A("error", strA13));
            OAuthAccountLinkingActivityBase.A00(this, C0RG.A0C, null, strA13, null);
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cf  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws Exception {
        int i;
        Bundle bundle2;
        C49425Nns c49425NnsA0A;
        C99824lL c99824lLA00;
        int i2;
        Bundle bundle3;
        boolean z;
        int iA00 = C0DX.A00(1116836110);
        super.onCreate(bundle);
        if (this instanceof MsgrOAuthAccountLinkingActivity) {
            this.A02 = new Nt3();
        } else if (this instanceof FbOAuthAccountLinkingActivity) {
            this.A02 = new Nt2();
        }
        if (this.A02 != null) {
            super.A01 = AbstractC93754aD.A0K();
            Intent intent = getIntent();
            if (intent == null || (bundle2 = intent.getBundleExtra("session_parameters")) == null) {
                bundle2 = new Bundle(0);
            }
            super.A00 = bundle2;
            Intent intent2 = getIntent();
            String stringExtra = intent2 != null ? intent2.getStringExtra("oauth_integration_id") : null;
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.A03 = stringExtra;
            Intent intent3 = getIntent();
            boolean booleanExtra = intent3 != null ? intent3.getBooleanExtra(AbstractC36434HSp.A00(399), false) : false;
            if (this.A02 != null) {
                String str = this.A03;
                C24750yX.A0G(str, 1);
                AbstractC165627oS.A0L().A03(this);
                if (AbstractC12100Xa.A0x(C18O.A0w(C18O.A0k(C1CO.A08(), 36887880672741133L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)).contains(str)) {
                    this.A04 = "";
                    if (this.A02 != null) {
                        C49425Nns c49425NnsA0A2 = A0A();
                        String str2 = this.A03;
                        C24750yX.A0G(str2, 0);
                        GraphQlQueryParamSet graphQlQueryParamSet = c49425NnsA0A2.A01;
                        graphQlQueryParamSet.A06("oauth_integration_id", str2);
                        InterfaceC50856OfS interfaceC50856OfS = this.A02;
                        graphQlQueryParamSet.A06("surface", interfaceC50856OfS != null ? interfaceC50856OfS.B2w() : null);
                        c99824lLA00 = C49425Nns.A00(c49425NnsA0A2);
                        i2 = 26;
                        LFk lFkA00 = LFk.A00(this, i2);
                        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
                        getApplicationContext();
                        C1E6.A0E(lFkA00, AbstractC93744aC.A0T(fbUserSessionA0B, c99824lLA00), ECI.A18());
                    }
                    i = 1132725407;
                } else {
                    if (booleanExtra) {
                        Intent intent4 = getIntent();
                        if (intent4 == null || (bundle3 = intent4.getBundleExtra("session_parameters")) == null) {
                            bundle3 = new Bundle(0);
                        }
                        if (this.A02 != null) {
                            c49425NnsA0A = A0A();
                            String str3 = this.A03;
                            C24750yX.A0G(str3, 0);
                            GraphQlQueryParamSet graphQlQueryParamSet2 = c49425NnsA0A.A01;
                            graphQlQueryParamSet2.A06("oauth_integration_id", str3);
                            InterfaceC50856OfS interfaceC50856OfS2 = this.A02;
                            graphQlQueryParamSet2.A06("surface", interfaceC50856OfS2 != null ? interfaceC50856OfS2.B2w() : null);
                            String string = super.A00.getString("ad_id");
                            graphQlQueryParamSet2.A06("ad_id", string != null ? string : "");
                            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                            C06T c06tA02 = null;
                            String strA00 = ECE.A00(79);
                            String string2 = bundle3.getString(strA00);
                            if (string2 == null) {
                                z = false;
                            } else {
                                c06tA02 = anonymousClass067.A02();
                                C06T.A00(c06tA02, string2, strA00);
                                C06T.A00(c06tA02, bundle3.getString("mall_code"), "mall_code");
                                C06T.A00(c06tA02, bundle3.getString("quantity"), "quantity");
                                C06T.A00(c06tA02, bundle3.getString("sku_code"), "sku_code");
                                C06T.A00(c06tA02, bundle3.getString("goods_id"), "goods_id");
                                C06T.A00(c06tA02, bundle3.getString("click_id"), "click_id");
                                z = true;
                            }
                            if (z) {
                                C06T c06tA03 = graphQlQueryParamSet2.A00.A03();
                                if (c06tA02 == null) {
                                    c06tA02 = anonymousClass067.A02();
                                }
                                c06tA03.A0I(c06tA02, "extra_params");
                            }
                            c99824lLA00 = C49425Nns.A00(c49425NnsA0A);
                            i2 = 25;
                            LFk lFkA002 = LFk.A00(this, i2);
                            FbUserSession fbUserSessionA0B2 = AbstractC22361AkM.A0B(this);
                            getApplicationContext();
                            C1E6.A0E(lFkA002, AbstractC93744aC.A0T(fbUserSessionA0B2, c99824lLA00), ECI.A18());
                        }
                    } else if (this.A02 != null) {
                        c49425NnsA0A = A0A();
                        String str4 = this.A03;
                        C24750yX.A0G(str4, 0);
                        GraphQlQueryParamSet graphQlQueryParamSet3 = c49425NnsA0A.A01;
                        graphQlQueryParamSet3.A06("oauth_integration_id", str4);
                        InterfaceC50856OfS interfaceC50856OfS3 = this.A02;
                        graphQlQueryParamSet3.A06("surface", interfaceC50856OfS3 != null ? interfaceC50856OfS3.B2w() : null);
                        String string3 = super.A00.getString("ad_id");
                        graphQlQueryParamSet3.A06("ad_id", string3 != null ? string3 : "");
                        c99824lLA00 = C49425Nns.A00(c49425NnsA0A);
                        i2 = 25;
                        LFk lFkA0022 = LFk.A00(this, i2);
                        FbUserSession fbUserSessionA0B22 = AbstractC22361AkM.A0B(this);
                        getApplicationContext();
                        C1E6.A0E(lFkA0022, AbstractC93744aC.A0T(fbUserSessionA0B22, c99824lLA00), ECI.A18());
                    }
                    i = 1132725407;
                }
            }
        } else {
            finish();
            i = -548617708;
        }
        C0DX.A07(i, iA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNewIntent(Intent intent) throws Exception {
        C24750yX.A0G(intent, 0);
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("code");
        String stringExtra2 = intent.getStringExtra("state");
        String stringExtra3 = intent.getStringExtra("error");
        boolean zAreEqual = C24750yX.areEqual(intent.getStringExtra("savetocart"), ConstantsKt.CAMERA_ID_BACK);
        try {
            intent.getStringExtra("key_uri");
        } catch (Exception e) {
            e.getMessage();
        }
        if (stringExtra3 != null) {
            if (stringExtra3.equals("access_denied")) {
                stringExtra3 = "LOGIN_CANCELLED_BY_USER";
            }
            setResult(0, AbstractC44812L6r.A0A("error", stringExtra3).putExtra(ECE.A00(672), zAreEqual));
            OAuthAccountLinkingActivityBase.A00(this, C0RG.A0C, null, stringExtra3, null);
            finish();
        } else {
            if (stringExtra == null) {
                stringExtra3 = stringExtra2 == null ? "Both authcode and state are null" : "Auth code is null";
            } else if (stringExtra2 == null) {
                stringExtra3 = "State is null";
            } else {
                OAuthAccountLinkingActivityBase.A03(this, stringExtra, stringExtra2, zAreEqual);
            }
            if (stringExtra3.equals("access_denied")) {
            }
            setResult(0, AbstractC44812L6r.A0A("error", stringExtra3).putExtra(ECE.A00(672), zAreEqual));
            OAuthAccountLinkingActivityBase.A00(this, C0RG.A0C, null, stringExtra3, null);
            finish();
        }
        this.A00 = true;
    }

    @Override // android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(-367084873);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        this.A01 = true;
        C0DX.A07(1083572997, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1096345688);
        super.onResume();
        if (this.A01 && !this.A00) {
            setResult(0, AbstractC76803hP.A03().putExtra("error", "LOGIN_CANCELLED_BY_USER"));
            finish();
        }
        C0DX.A07(-487490173, iA00);
    }
}
