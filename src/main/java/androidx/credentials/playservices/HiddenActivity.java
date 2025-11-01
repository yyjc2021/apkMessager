package androidx.credentials.playservices;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.common.Feature;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44813L6s;
import p000X.AbstractC47629MlY;
import p000X.AbstractC63332tk;
import p000X.AnonymousClass416;
import p000X.C0DX;
import p000X.C18N;
import p000X.C1ZW;
import p000X.C24750yX;
import p000X.C33561cF;
import p000X.C41O;
import p000X.C49874O2b;
import p000X.C682739i;
import p000X.InterfaceC163287kC;
import p000X.LGF;
import p000X.LGG;
import p000X.M88;
import p000X.M8B;
import p000X.M8C;
import p000X.NB7;
import p000X.O26;
import p000X.O27;
import p000X.O2X;
import p000X.O2Z;
import p000X.O2a;
import p000X.OVU;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class HiddenActivity extends Activity {
    public static final Companion Companion = new Companion();
    public static final int DEFAULT_VALUE = 1;
    public static final String KEY_AWAITING_RESULT = "androidx.credentials.playservices.AWAITING_RESULT";
    public static final String TAG = "HiddenActivity";
    public boolean mWaitingForActivityResult;
    public ResultReceiver resultReceiver;

    private final void handleBeginSignIn() {
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (beginSignInRequest == null) {
            finish();
            return;
        }
        M8B m8b = new M8B(this, this, new O27(), M8B.A01, C33561cF.A02);
        m8b.A00 = NB7.A00();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        new BeginSignInRequest.GoogleIdTokenRequestOptions(null, null, null, null, false, true, false);
        BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = beginSignInRequest.A01;
        C1ZW.A02(googleIdTokenRequestOptions);
        BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = beginSignInRequest.A04;
        C1ZW.A02(passwordRequestOptions);
        BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = beginSignInRequest.A03;
        C1ZW.A02(passkeysRequestOptions);
        BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = beginSignInRequest.A02;
        C1ZW.A02(passkeyJsonRequestOptions);
        boolean z = beginSignInRequest.A06;
        BeginSignInRequest beginSignInRequest2 = new BeginSignInRequest(googleIdTokenRequestOptions, passkeyJsonRequestOptions, passkeysRequestOptions, passwordRequestOptions, m8b.A00, beginSignInRequest.A00, z, beginSignInRequest.A07);
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC44810L6p.A0X("auth_api_credentials_begin_sign_in", 8L)};
        O2a o2a = new O2a();
        o2a.A01 = m8b;
        o2a.A00 = beginSignInRequest2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2a;
        lggA00.A02 = false;
        AnonymousClass416 anonymousClass416A00 = LGG.A00(m8b, lggA00, 1553, 0);
        final HiddenActivity$handleBeginSignIn$1$1 hiddenActivity$handleBeginSignIn$1$1 = new HiddenActivity$handleBeginSignIn$1$1(this, intExtra);
        anonymousClass416A00.A03(new InterfaceC163287kC() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda6
            @Override // p000X.InterfaceC163287kC
            public final void onSuccess(Object obj) {
                HiddenActivity.handleBeginSignIn$lambda$10$lambda$8(hiddenActivity$handleBeginSignIn$1$1, obj);
            }
        }, C41O.A00);
        anonymousClass416A00.A0A(new OVU() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda7
            @Override // p000X.OVU
            public final void onFailure(Exception exc) {
                HiddenActivity.handleBeginSignIn$lambda$10$lambda$9(this.f$0, exc);
            }
        });
    }

    public static final void handleBeginSignIn$lambda$10$lambda$8(Function1 function1, Object obj) {
        C24750yX.A0G(function1, 0);
        function1.invoke(obj);
    }

    public static final void handleBeginSignIn$lambda$10$lambda$9(HiddenActivity hiddenActivity, Exception exc) {
        C24750yX.A0I(hiddenActivity, exc);
        String str = ((exc instanceof C682739i) && AbstractC44813L6s.A1P(exc)) ? CredentialProviderBaseController.GET_INTERRUPTED : CredentialProviderBaseController.GET_NO_CREDENTIALS;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        C24750yX.A0F(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, AbstractC10760Rg.A1C("During begin sign in, failure response from one tap: ", exc));
    }

    private final void handleCreatePassword() {
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (savePasswordRequest == null) {
            finish();
            return;
        }
        M88 m88 = new M88(this, this, new O26(), M88.A00, C33561cF.A02);
        String strA00 = NB7.A00();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SavePasswordRequest savePasswordRequest2 = new SavePasswordRequest(savePasswordRequest.A01, strA00, savePasswordRequest.A00);
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC47629MlY.A04};
        O2Z o2z = new O2Z();
        o2z.A01 = m88;
        o2z.A00 = savePasswordRequest2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2z;
        lggA00.A02 = false;
        AnonymousClass416 anonymousClass416A00 = LGG.A00(m88, lggA00, 1536, 0);
        final HiddenActivity$handleCreatePassword$1$1 hiddenActivity$handleCreatePassword$1$1 = new HiddenActivity$handleCreatePassword$1$1(this, intExtra);
        anonymousClass416A00.A03(new InterfaceC163287kC() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda2
            @Override // p000X.InterfaceC163287kC
            public final void onSuccess(Object obj) {
                HiddenActivity.handleCreatePassword$lambda$14$lambda$12(hiddenActivity$handleCreatePassword$1$1, obj);
            }
        }, C41O.A00);
        anonymousClass416A00.A0A(new OVU() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda3
            @Override // p000X.OVU
            public final void onFailure(Exception exc) {
                HiddenActivity.handleCreatePassword$lambda$14$lambda$13(this.f$0, exc);
            }
        });
    }

    public static final void handleCreatePassword$lambda$14$lambda$12(Function1 function1, Object obj) {
        C24750yX.A0G(function1, 0);
        function1.invoke(obj);
    }

    public static final void handleCreatePassword$lambda$14$lambda$13(HiddenActivity hiddenActivity, Exception exc) {
        C24750yX.A0I(hiddenActivity, exc);
        String str = ((exc instanceof C682739i) && AbstractC44813L6s.A1P(exc)) ? CredentialProviderBaseController.CREATE_INTERRUPTED : CredentialProviderBaseController.CREATE_UNKNOWN;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        C24750yX.A0F(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, AbstractC10760Rg.A1C("During save password, found password failure response from one tap ", exc));
    }

    private final void handleCreatePublicKeyCredential() {
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (publicKeyCredentialCreationOptions == null) {
            Log.w(TAG, "During create public key credential, request is null, so nothing to launch for public key credentials");
            finish();
            return;
        }
        M8C m8c = new M8C(this);
        LGG lggA00 = LGF.A00();
        O2X o2x = new O2X();
        o2x.A00 = m8c;
        o2x.A01 = publicKeyCredentialCreationOptions;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = o2x;
        lggA00.A00 = 5407;
        AnonymousClass416 anonymousClass416A00 = AbstractC63332tk.A00(m8c, lggA00.A01(), 0);
        final HiddenActivity$handleCreatePublicKeyCredential$1$1 hiddenActivity$handleCreatePublicKeyCredential$1$1 = new HiddenActivity$handleCreatePublicKeyCredential$1$1(this, intExtra);
        anonymousClass416A00.A03(new InterfaceC163287kC() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda0
            @Override // p000X.InterfaceC163287kC
            public final void onSuccess(Object obj) {
                HiddenActivity.handleCreatePublicKeyCredential$lambda$2$lambda$0(hiddenActivity$handleCreatePublicKeyCredential$1$1, obj);
            }
        }, C41O.A00);
        anonymousClass416A00.A0A(new OVU() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda1
            @Override // p000X.OVU
            public final void onFailure(Exception exc) {
                HiddenActivity.handleCreatePublicKeyCredential$lambda$2$lambda$1(this.f$0, exc);
            }
        });
    }

    public static final void handleCreatePublicKeyCredential$lambda$2$lambda$0(Function1 function1, Object obj) {
        C24750yX.A0G(function1, 0);
        function1.invoke(obj);
    }

    public static final void handleCreatePublicKeyCredential$lambda$2$lambda$1(HiddenActivity hiddenActivity, Exception exc) {
        C24750yX.A0I(hiddenActivity, exc);
        String str = ((exc instanceof C682739i) && AbstractC44813L6s.A1P(exc)) ? CredentialProviderBaseController.CREATE_INTERRUPTED : CredentialProviderBaseController.CREATE_UNKNOWN;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        C24750yX.A0F(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, AbstractC10760Rg.A1C("During create public key credential, fido registration failure: ", exc));
    }

    private final void handleGetSignInIntent() {
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) getIntent().getParcelableExtra(CredentialProviderBaseController.REQUEST_TAG);
        int intExtra = getIntent().getIntExtra(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, 1);
        if (getSignInIntentRequest == null) {
            finish();
            return;
        }
        M8B m8b = new M8B(this, this, new O27(), M8B.A01, C33561cF.A02);
        String strA00 = NB7.A00();
        m8b.A00 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = getSignInIntentRequest.A01;
        C1ZW.A02(str);
        String str2 = getSignInIntentRequest.A04;
        String str3 = getSignInIntentRequest.A02;
        boolean z = getSignInIntentRequest.A05;
        int i = getSignInIntentRequest.A00;
        GetSignInIntentRequest getSignInIntentRequest2 = new GetSignInIntentRequest();
        C1ZW.A02(str);
        getSignInIntentRequest2.A01 = str;
        getSignInIntentRequest2.A02 = str3;
        getSignInIntentRequest2.A03 = strA00;
        getSignInIntentRequest2.A04 = str2;
        getSignInIntentRequest2.A05 = z;
        getSignInIntentRequest2.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LGG lggA00 = LGF.A00();
        lggA00.A03 = new Feature[]{AbstractC47629MlY.A05};
        C49874O2b c49874O2b = new C49874O2b();
        c49874O2b.A01 = m8b;
        c49874O2b.A00 = getSignInIntentRequest2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lggA00.A01 = c49874O2b;
        AnonymousClass416 anonymousClass416A00 = LGG.A00(m8b, lggA00, 1555, 0);
        final HiddenActivity$handleGetSignInIntent$1$1 hiddenActivity$handleGetSignInIntent$1$1 = new HiddenActivity$handleGetSignInIntent$1$1(this, intExtra);
        anonymousClass416A00.A03(new InterfaceC163287kC() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda4
            @Override // p000X.InterfaceC163287kC
            public final void onSuccess(Object obj) {
                HiddenActivity.handleGetSignInIntent$lambda$6$lambda$4(hiddenActivity$handleGetSignInIntent$1$1, obj);
            }
        }, C41O.A00);
        anonymousClass416A00.A0A(new OVU() { // from class: androidx.credentials.playservices.HiddenActivity$$ExternalSyntheticLambda5
            @Override // p000X.OVU
            public final void onFailure(Exception exc) {
                HiddenActivity.handleGetSignInIntent$lambda$6$lambda$5(this.f$0, exc);
            }
        });
    }

    public static final void handleGetSignInIntent$lambda$6$lambda$4(Function1 function1, Object obj) {
        C24750yX.A0G(function1, 0);
        function1.invoke(obj);
    }

    public static final void handleGetSignInIntent$lambda$6$lambda$5(HiddenActivity hiddenActivity, Exception exc) {
        C24750yX.A0I(hiddenActivity, exc);
        String str = ((exc instanceof C682739i) && AbstractC44813L6s.A1P(exc)) ? CredentialProviderBaseController.GET_INTERRUPTED : CredentialProviderBaseController.GET_NO_CREDENTIALS;
        ResultReceiver resultReceiver = hiddenActivity.resultReceiver;
        C24750yX.A0F(resultReceiver);
        hiddenActivity.setupFailure(resultReceiver, str, AbstractC10760Rg.A1C("During get sign-in intent, failure response from one tap: ", exc));
    }

    private final void restoreState(Bundle bundle) {
        if (bundle != null) {
            this.mWaitingForActivityResult = AbstractC44810L6p.A1S(bundle, KEY_AWAITING_RESULT);
        }
    }

    public final void setupFailure(ResultReceiver resultReceiver, String str, String str2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean(CredentialProviderBaseController.FAILURE_RESPONSE_TAG, true);
        bundleA0G.putString(CredentialProviderBaseController.EXCEPTION_TYPE_TAG, str);
        bundleA0G.putString(CredentialProviderBaseController.EXCEPTION_MESSAGE_TAG, str2);
        resultReceiver.send(Integer.MAX_VALUE, bundleA0G);
        finish();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean(CredentialProviderBaseController.FAILURE_RESPONSE_TAG, false);
        bundleA0G.putInt(CredentialProviderBaseController.ACTIVITY_REQUEST_CODE_TAG, i);
        bundleA0G.putParcelable(CredentialProviderBaseController.RESULT_DATA_TAG, intent);
        ResultReceiver resultReceiver = this.resultReceiver;
        if (resultReceiver != null) {
            resultReceiver.send(i2, bundleA0G);
        }
        this.mWaitingForActivityResult = false;
        finish();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0042  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i;
        int iA00 = C0DX.A00(836628341);
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        String stringExtra = getIntent().getStringExtra(CredentialProviderBaseController.TYPE_TAG);
        ResultReceiver resultReceiver = (ResultReceiver) getIntent().getParcelableExtra(CredentialProviderBaseController.RESULT_RECEIVER_TAG);
        this.resultReceiver = resultReceiver;
        if (resultReceiver == null) {
            finish();
        }
        restoreState(bundle);
        if (this.mWaitingForActivityResult) {
            i = 221249108;
        } else if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -441061071:
                    if (!stringExtra.equals(CredentialProviderBaseController.BEGIN_SIGN_IN_TAG)) {
                        Log.w(TAG, "Activity handed an unsupported type");
                        finish();
                        break;
                    } else {
                        handleBeginSignIn();
                        break;
                    }
                case 15545322:
                    if (stringExtra.equals(CredentialProviderBaseController.CREATE_PUBLIC_KEY_CREDENTIAL_TAG)) {
                        handleCreatePublicKeyCredential();
                        break;
                    }
                    break;
                case 1246634622:
                    if (stringExtra.equals(CredentialProviderBaseController.CREATE_PASSWORD_TAG)) {
                        handleCreatePassword();
                        break;
                    }
                    break;
                case 1980564212:
                    if (stringExtra.equals(CredentialProviderBaseController.SIGN_IN_INTENT_TAG)) {
                        handleGetSignInIntent();
                        break;
                    }
                    break;
            }
            i = -2040202793;
        }
        C0DX.A07(i, iA00);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putBoolean(KEY_AWAITING_RESULT, this.mWaitingForActivityResult);
        super.onSaveInstanceState(bundle);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}
