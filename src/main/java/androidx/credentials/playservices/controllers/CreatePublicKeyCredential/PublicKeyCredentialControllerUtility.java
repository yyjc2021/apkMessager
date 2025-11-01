package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.RequestOptions;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1ZW;
import p000X.C24750yX;
import p000X.C44959LEi;
import p000X.C44975LFe;
import p000X.C45017LKl;
import p000X.C46680MLi;
import p000X.C48379N0y;
import p000X.LFV;
import p000X.LFW;
import p000X.LFX;
import p000X.LFY;
import p000X.LFZ;
import p000X.LFa;
import p000X.LFb;
import p000X.LFc;
import p000X.LFd;
import p000X.LFf;
import p000X.LFg;
import p000X.LFh;
import p000X.LKJ;
import p000X.LKY;
import p000X.LKf;
import p000X.LL3;
import p000X.LL4;
import p000X.MMD;
import p000X.MME;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialControllerUtility {
    public static final long AUTH_MIN_VERSION_JSON_CREATE = 241217000;
    public static final int FLAGS = 11;
    public static final String JSON_KEY_ALG = "alg";
    public static final String JSON_KEY_APPID = "appid";
    public static final String JSON_KEY_ATTESTATION = "attestation";
    public static final String JSON_KEY_ATTESTATION_OBJ = "attestationObject";
    public static final String JSON_KEY_AUTH_ATTACHMENT = "authenticatorAttachment";
    public static final String JSON_KEY_AUTH_DATA = "authenticatorData";
    public static final String JSON_KEY_AUTH_SELECTION = "authenticatorSelection";
    public static final String JSON_KEY_CHALLENGE = "challenge";
    public static final String JSON_KEY_CLIENT_DATA = "clientDataJSON";
    public static final String JSON_KEY_CLIENT_EXTENSION_RESULTS = "clientExtensionResults";
    public static final String JSON_KEY_CRED_PROPS = "credProps";
    public static final String JSON_KEY_DISPLAY_NAME = "displayName";
    public static final String JSON_KEY_EXCLUDE_CREDENTIALS = "excludeCredentials";
    public static final String JSON_KEY_EXTENSTIONS = "extensions";
    public static final String JSON_KEY_ICON = "icon";
    public static final String JSON_KEY_ID = "id";
    public static final String JSON_KEY_KEY_PROTECTION_TYPE = "keyProtectionType";
    public static final String JSON_KEY_MATCHER_PROTECTION_TYPE = "matcherProtectionType";
    public static final String JSON_KEY_NAME = "name";
    public static final String JSON_KEY_PUB_KEY_CRED_PARAMS = "pubKeyCredParams";
    public static final String JSON_KEY_RAW_ID = "rawId";
    public static final String JSON_KEY_REQUIRE_RES_KEY = "requireResidentKey";
    public static final String JSON_KEY_RESPONSE = "response";
    public static final String JSON_KEY_RES_KEY = "residentKey";
    public static final String JSON_KEY_RK = "rk";
    public static final String JSON_KEY_RP = "rp";
    public static final String JSON_KEY_RPID = "rpId";
    public static final String JSON_KEY_SIGNATURE = "signature";
    public static final String JSON_KEY_THIRD_PARTY_PAYMENT = "thirdPartyPayment";
    public static final String JSON_KEY_TIMEOUT = "timeout";
    public static final String JSON_KEY_TRANSPORTS = "transports";
    public static final String JSON_KEY_TYPE = "type";
    public static final String JSON_KEY_USER = "user";
    public static final String JSON_KEY_USER_HANDLE = "userHandle";
    public static final String JSON_KEY_USER_VERIFICATION_METHOD = "userVerificationMethod";
    public static final String TAG = "PublicKeyUtility";
    public static final Companion Companion = new Companion();
    public static final LinkedHashMap orderedErrorCodeToExceptions = C05A.A06(C18N.A17(ErrorCode.UNKNOWN_ERR, new LFZ()), C18N.A17(ErrorCode.ABORT_ERR, new LFV()), C18N.A17(ErrorCode.ATTESTATION_NOT_PRIVATE_ERR, new LFY()), C18N.A17(ErrorCode.CONSTRAINT_ERR, new LFW()), C18N.A17(ErrorCode.DATA_ERR, new LFX()), C18N.A17(ErrorCode.INVALID_STATE_ERR, new LFc()), C18N.A17(ErrorCode.ENCODING_ERR, new LFb()), C18N.A17(ErrorCode.NETWORK_ERR, new LFd()), C18N.A17(ErrorCode.NOT_ALLOWED_ERR, new C44975LFe()), C18N.A17(ErrorCode.NOT_SUPPORTED_ERR, new LFf()), C18N.A17(ErrorCode.SECURITY_ERR, new LFg()), C18N.A17(ErrorCode.TIMEOUT_ERR, new LFh()));

    public final class GetGMSVersion {
        public static final GetGMSVersion INSTANCE = new GetGMSVersion();

        public static final long getVersionLong(PackageInfo packageInfo) {
            C24750yX.A0G(packageInfo, 0);
            return packageInfo.getLongVersionCode();
        }
    }

    public static final PublicKeyCredentialCreationOptions convert(LKJ lkj, Context context) {
        return Companion.convert(lkj, context);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private final byte[] getChallenge(JSONObject jSONObject) throws JSONException {
            String strOptString = jSONObject.optString(PublicKeyCredentialControllerUtility.JSON_KEY_CHALLENGE, "");
            if (AbstractC44810L6p.A01(strOptString) != 0) {
                return AbstractC44810L6p.A1b(strOptString, 11);
            }
            throw new JSONException("Challenge not found in request or is unexpectedly empty");
        }

        private final boolean isDeviceGMSVersionOlderThan(Context context, long j) throws PackageManager.NameNotFoundException {
            if (AbstractC93744aC.A00(context) != 0) {
                return false;
            }
            PackageManager packageManager = context.getPackageManager();
            C24750yX.A0C(packageManager);
            PackageInfo packageInfo = packageManager.getPackageInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0);
            C24750yX.A0C(packageInfo);
            return packageInfo.getLongVersionCode() > j;
        }

        /* renamed from: addAuthenticatorAttestationResponse$credentials_play_services_auth_release */
        public final void m23x55ac6fce(byte[] bArr, byte[] bArr2, String[] strArr, JSONObject jSONObject) throws JSONException {
            C24750yX.A0G(bArr, 0);
            C18Q.A0W(bArr2, strArr, jSONObject);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put(PublicKeyCredentialControllerUtility.JSON_KEY_CLIENT_DATA, AbstractC44811L6q.A0n(bArr, 11));
            jSONObjectA15.put(PublicKeyCredentialControllerUtility.JSON_KEY_ATTESTATION_OBJ, AbstractC44811L6q.A0n(bArr2, 11));
            jSONObjectA15.put(PublicKeyCredentialControllerUtility.JSON_KEY_TRANSPORTS, new JSONArray(strArr));
            jSONObject.put(PublicKeyCredentialControllerUtility.JSON_KEY_RESPONSE, jSONObjectA15);
        }

        public final byte[] b64Decode(String str) {
            C24750yX.A0G(str, 0);
            return AbstractC44810L6p.A1b(str, 11);
        }

        public final String b64Encode(byte[] bArr) {
            C24750yX.A0G(bArr, 0);
            return AbstractC44812L6r.A16(bArr);
        }

        /* renamed from: beginSignInPublicKeyCredentialResponseContainsError$credentials_play_services_auth_release */
        public final MME m24x9b91fc47(ErrorCode errorCode, String str) {
            C24750yX.A0G(errorCode, 0);
            LFa lFa = (LFa) PublicKeyCredentialControllerUtility.orderedErrorCodeToExceptions.get(errorCode);
            return lFa == null ? new LL4(new LFZ(), AbstractC10760Rg.A0Z("unknown fido gms exception - ", str)) : (errorCode == ErrorCode.NOT_ALLOWED_ERR && str != null && AbstractC18130li.A0V(str, "Unable to get sync account", false)) ? new LKf("android.credentials.GetCredentialException.TYPE_USER_CANCELED", "Passkey retrieval was cancelled by the user.") : new LL4(lFa, str);
        }

        public final boolean checkAlgSupported(int i) {
            try {
                COSEAlgorithmIdentifier.A00(i);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        public final PublicKeyCredentialCreationOptions convert(LKJ lkj, Context context) throws PackageManager.NameNotFoundException {
            C24750yX.A0I(lkj, context);
            boolean zIsDeviceGMSVersionOlderThan = isDeviceGMSVersionOlderThan(context, 241217000L);
            String str = lkj.A00;
            if (!zIsDeviceGMSVersionOlderThan) {
                return convertJSON$credentials_play_services_auth_release(C18N.A18(str));
            }
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = new PublicKeyCredentialCreationOptions();
            try {
                RequestOptions.A00(publicKeyCredentialCreationOptions, str);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return publicKeyCredentialCreationOptions;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }

        public final PublicKeyCredentialCreationOptions convertJSON$credentials_play_services_auth_release(JSONObject jSONObject) throws JSONException, LL3 {
            C24750yX.A0G(jSONObject, 0);
            C48379N0y c48379N0y = new C48379N0y();
            m39x2d055f1c(jSONObject, c48379N0y);
            parseRequiredRpAndParams$credentials_play_services_auth_release(jSONObject, c48379N0y);
            m38x81bb96da(jSONObject, c48379N0y);
            parseOptionalTimeout$credentials_play_services_auth_release(jSONObject, c48379N0y);
            m37x4e596641(jSONObject, c48379N0y);
            parseOptionalExtensions$credentials_play_services_auth_release(jSONObject, c48379N0y);
            return c48379N0y.A00();
        }

        public final BeginSignInRequest.PasskeyJsonRequestOptions convertToPlayAuthPasskeyJsonRequest(C44959LEi c44959LEi) {
            C24750yX.A0G(c44959LEi, 0);
            return new BeginSignInRequest.PasskeyJsonRequestOptions(true, c44959LEi.A00);
        }

        @Deprecated(message = "Upgrade GMS version so 'convertToPlayAuthPasskeyJsonRequest' is used")
        public final BeginSignInRequest.PasskeysRequestOptions convertToPlayAuthPasskeyRequest(C44959LEi c44959LEi) throws JSONException {
            C24750yX.A0G(c44959LEi, 0);
            JSONObject jSONObjectA18 = C18N.A18(c44959LEi.A00);
            String strOptString = jSONObjectA18.optString(PublicKeyCredentialControllerUtility.JSON_KEY_RPID, "");
            if (AbstractC44810L6p.A01(strOptString) != 0) {
                return new BeginSignInRequest.PasskeysRequestOptions(strOptString, getChallenge(jSONObjectA18), true);
            }
            throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
        }

        public final String getJSON_KEY_ALG$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ALG;
        }

        public final String getJSON_KEY_APPID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_APPID;
        }

        public final String getJSON_KEY_ATTESTATION$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ATTESTATION;
        }

        /* renamed from: getJSON_KEY_ATTESTATION_OBJ$credentials_play_services_auth_release */
        public final String m25x54c9ae06() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ATTESTATION_OBJ;
        }

        /* renamed from: getJSON_KEY_AUTH_ATTACHMENT$credentials_play_services_auth_release */
        public final String m26x4cbca474() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_ATTACHMENT;
        }

        public final String getJSON_KEY_AUTH_DATA$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_DATA;
        }

        /* renamed from: getJSON_KEY_AUTH_SELECTION$credentials_play_services_auth_release */
        public final String m27xf055c137() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_SELECTION;
        }

        public final String getJSON_KEY_CHALLENGE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CHALLENGE;
        }

        public final String getJSON_KEY_CLIENT_DATA$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CLIENT_DATA;
        }

        /* renamed from: getJSON_KEY_CLIENT_EXTENSION_RESULTS$credentials_play_services_auth_release */
        public final String m28xa1a1c52a() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CLIENT_EXTENSION_RESULTS;
        }

        public final String getJSON_KEY_CRED_PROPS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CRED_PROPS;
        }

        public final String getJSON_KEY_DISPLAY_NAME$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_DISPLAY_NAME;
        }

        /* renamed from: getJSON_KEY_EXCLUDE_CREDENTIALS$credentials_play_services_auth_release */
        public final String m29x174cd597() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_EXCLUDE_CREDENTIALS;
        }

        public final String getJSON_KEY_EXTENSTIONS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_EXTENSTIONS;
        }

        public final String getJSON_KEY_ICON$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ICON;
        }

        public final String getJSON_KEY_ID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ID;
        }

        /* renamed from: getJSON_KEY_KEY_PROTECTION_TYPE$credentials_play_services_auth_release */
        public final String m30x1277f26e() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_KEY_PROTECTION_TYPE;
        }

        /* renamed from: getJSON_KEY_MATCHER_PROTECTION_TYPE$credentials_play_services_auth_release */
        public final String m31x42bd95bb() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_MATCHER_PROTECTION_TYPE;
        }

        public final String getJSON_KEY_NAME$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_NAME;
        }

        /* renamed from: getJSON_KEY_PUB_KEY_CRED_PARAMS$credentials_play_services_auth_release */
        public final String m32x11a7ad79() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_PUB_KEY_CRED_PARAMS;
        }

        public final String getJSON_KEY_RAW_ID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RAW_ID;
        }

        /* renamed from: getJSON_KEY_REQUIRE_RES_KEY$credentials_play_services_auth_release */
        public final String m33xe9a27208() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_REQUIRE_RES_KEY;
        }

        public final String getJSON_KEY_RESPONSE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RESPONSE;
        }

        public final String getJSON_KEY_RES_KEY$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RES_KEY;
        }

        public final String getJSON_KEY_RK$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RK;
        }

        public final String getJSON_KEY_RP$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RP;
        }

        public final String getJSON_KEY_RPID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RPID;
        }

        public final String getJSON_KEY_SIGNATURE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_SIGNATURE;
        }

        /* renamed from: getJSON_KEY_THIRD_PARTY_PAYMENT$credentials_play_services_auth_release */
        public final String m34x55d9bf39() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_THIRD_PARTY_PAYMENT;
        }

        public final String getJSON_KEY_TIMEOUT$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_TIMEOUT;
        }

        public final String getJSON_KEY_TRANSPORTS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_TRANSPORTS;
        }

        public final String getJSON_KEY_TYPE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_TYPE;
        }

        public final String getJSON_KEY_USER$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_USER;
        }

        public final String getJSON_KEY_USER_HANDLE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_USER_HANDLE;
        }

        /* renamed from: getJSON_KEY_USER_VERIFICATION_METHOD$credentials_play_services_auth_release */
        public final String m35xd8020d7b() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_USER_VERIFICATION_METHOD;
        }

        /* renamed from: getOrderedErrorCodeToExceptions$credentials_play_services_auth_release */
        public final LinkedHashMap m36x717581f0() {
            return PublicKeyCredentialControllerUtility.orderedErrorCodeToExceptions;
        }

        /* renamed from: parseOptionalAuthenticatorSelection$credentials_play_services_auth_release */
        public final void m37x4e596641(JSONObject jSONObject, C48379N0y c48379N0y) throws JSONException {
            boolean zA0U = C24750yX.A0U(jSONObject, c48379N0y);
            String str = PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_SELECTION;
            if (jSONObject.has(str)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                boolean zOptBoolean = jSONObject2.optBoolean(PublicKeyCredentialControllerUtility.JSON_KEY_REQUIRE_RES_KEY, zA0U);
                String strOptString = jSONObject2.optString(PublicKeyCredentialControllerUtility.JSON_KEY_RES_KEY, "");
                ResidentKeyRequirement residentKeyRequirementA00 = AbstractC44810L6p.A01(strOptString) > 0 ? ResidentKeyRequirement.A00(strOptString) : null;
                Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
                String strOptString2 = jSONObject2.optString(PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_ATTACHMENT, "");
                Attachment attachmentA00 = AbstractC44810L6p.A01(strOptString2) > 0 ? Attachment.A00(strOptString2) : null;
                c48379N0y.A02 = new AuthenticatorSelectionCriteria(attachmentA00 == null ? null : attachmentA00.toString(), null, boolValueOf, residentKeyRequirementA00 == null ? null : residentKeyRequirementA00.toString());
            }
        }

        public final void parseOptionalExtensions$credentials_play_services_auth_release(JSONObject jSONObject, C48379N0y c48379N0y) throws JSONException {
            boolean zA0Q = C24750yX.A0Q(0, jSONObject, c48379N0y);
            String str = PublicKeyCredentialControllerUtility.JSON_KEY_EXTENSTIONS;
            if (jSONObject.has(str)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                FidoAppIdExtension fidoAppIdExtension = null;
                UserVerificationMethodExtension userVerificationMethodExtension = null;
                GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = null;
                String strOptString = jSONObject2.optString(PublicKeyCredentialControllerUtility.JSON_KEY_APPID, "");
                if (AbstractC44810L6p.A01(strOptString) > 0) {
                    fidoAppIdExtension = new FidoAppIdExtension();
                    C1ZW.A02(strOptString);
                    fidoAppIdExtension.A00 = strOptString;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (jSONObject2.optBoolean(PublicKeyCredentialControllerUtility.JSON_KEY_THIRD_PARTY_PAYMENT, false)) {
                    googleThirdPartyPaymentExtension = new GoogleThirdPartyPaymentExtension();
                    googleThirdPartyPaymentExtension.A00 = zA0Q;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (jSONObject2.optBoolean("uvm", false)) {
                    userVerificationMethodExtension = new UserVerificationMethodExtension();
                    userVerificationMethodExtension.A00 = zA0Q;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                AuthenticationExtensions authenticationExtensions = new AuthenticationExtensions();
                authenticationExtensions.A00 = fidoAppIdExtension;
                authenticationExtensions.A02 = userVerificationMethodExtension;
                authenticationExtensions.A09 = null;
                authenticationExtensions.A0B = null;
                authenticationExtensions.A03 = null;
                authenticationExtensions.A04 = null;
                authenticationExtensions.A0A = null;
                authenticationExtensions.A05 = null;
                authenticationExtensions.A01 = googleThirdPartyPaymentExtension;
                authenticationExtensions.A07 = null;
                authenticationExtensions.A08 = null;
                authenticationExtensions.A06 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c48379N0y.A01 = authenticationExtensions;
            }
        }

        public final void parseOptionalTimeout$credentials_play_services_auth_release(JSONObject jSONObject, C48379N0y c48379N0y) {
            C24750yX.A0I(jSONObject, c48379N0y);
            if (jSONObject.has(PublicKeyCredentialControllerUtility.JSON_KEY_TIMEOUT)) {
                c48379N0y.A05 = Double.valueOf(jSONObject.getLong(r1) / 1000.0d);
            }
        }

        /* renamed from: parseOptionalWithRequiredDefaultsAttestationAndExcludeCredentials$credentials_play_services_auth_release */
        public final void m38x81bb96da(JSONObject jSONObject, C48379N0y c48379N0y) throws JSONException, LL3 {
            ArrayList arrayListA0t;
            C24750yX.A0I(jSONObject, c48379N0y);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            String str = PublicKeyCredentialControllerUtility.JSON_KEY_EXCLUDE_CREDENTIALS;
            if (jSONObject.has(str)) {
                JSONArray jSONArray = jSONObject.getJSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    byte[] bArrA1b = AbstractC44810L6p.A1b(AbstractC44810L6p.A0r(PublicKeyCredentialControllerUtility.JSON_KEY_ID, jSONObject2), 11);
                    String strA0r = AbstractC44810L6p.A0r(PublicKeyCredentialControllerUtility.JSON_KEY_TYPE, jSONObject2);
                    if (strA0r.length() == 0) {
                        throw new JSONException("PublicKeyCredentialDescriptor type value is not found or unexpectedly empty");
                    }
                    if (bArrA1b.length == 0) {
                        throw new JSONException("PublicKeyCredentialDescriptor id value is not found or unexpectedly empty");
                    }
                    String str2 = PublicKeyCredentialControllerUtility.JSON_KEY_TRANSPORTS;
                    if (jSONObject2.has(str2)) {
                        arrayListA0t = AnonymousClass001.A0t();
                        JSONArray jSONArray2 = jSONObject2.getJSONArray(str2);
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            try {
                                arrayListA0t.add(Transport.A00(jSONArray2.getString(i2)));
                            } catch (C46680MLi e) {
                                throw LL3.A00(new LFb(), e.getMessage());
                            }
                        }
                    } else {
                        arrayListA0t = null;
                    }
                    arrayListA0t2.add(new PublicKeyCredentialDescriptor(bArrA1b, strA0r, arrayListA0t));
                }
            }
            c48379N0y.A07 = arrayListA0t2;
            String strOptString = jSONObject.optString(PublicKeyCredentialControllerUtility.JSON_KEY_ATTESTATION, "none");
            c48379N0y.A00 = AttestationConveyancePreference.A00(AbstractC44810L6p.A01(strOptString) != 0 ? strOptString : "none");
        }

        /* renamed from: parseRequiredChallengeAndUser$credentials_play_services_auth_release */
        public final void m39x2d055f1c(JSONObject jSONObject, C48379N0y c48379N0y) throws JSONException {
            C24750yX.A0I(jSONObject, c48379N0y);
            byte[] challenge = getChallenge(jSONObject);
            C1ZW.A02(challenge);
            c48379N0y.A08 = challenge;
            JSONObject jSONObject2 = jSONObject.getJSONObject(PublicKeyCredentialControllerUtility.JSON_KEY_USER);
            byte[] bArrA1b = AbstractC44810L6p.A1b(AbstractC44810L6p.A0r(PublicKeyCredentialControllerUtility.JSON_KEY_ID, jSONObject2), 11);
            String string = jSONObject2.getString(PublicKeyCredentialControllerUtility.JSON_KEY_NAME);
            String string2 = jSONObject2.getString(PublicKeyCredentialControllerUtility.JSON_KEY_DISPLAY_NAME);
            String strOptString = jSONObject2.optString(PublicKeyCredentialControllerUtility.JSON_KEY_ICON, "");
            if (AbstractC44810L6p.A01(string2) == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing displayName or they are unexpectedly empty");
            }
            if (bArrA1b.length == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user id or they are unexpectedly empty");
            }
            if (AbstractC44810L6p.A01(string) == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user name or they are unexpectedly empty");
            }
            c48379N0y.A04 = new PublicKeyCredentialUserEntity(bArrA1b, string, strOptString, string2);
        }

        public final void parseRequiredRpAndParams$credentials_play_services_auth_release(JSONObject jSONObject, C48379N0y c48379N0y) throws JSONException {
            C24750yX.A0I(jSONObject, c48379N0y);
            JSONObject jSONObject2 = jSONObject.getJSONObject(PublicKeyCredentialControllerUtility.JSON_KEY_RP);
            String string = jSONObject2.getString(PublicKeyCredentialControllerUtility.JSON_KEY_ID);
            String strOptString = jSONObject2.optString(PublicKeyCredentialControllerUtility.JSON_KEY_NAME, "");
            String strOptString2 = jSONObject2.optString(PublicKeyCredentialControllerUtility.JSON_KEY_ICON, "");
            C24750yX.A0F(strOptString2);
            if (strOptString2.length() == 0) {
                strOptString2 = null;
            }
            if (AbstractC44810L6p.A01(strOptString) == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions rp name is missing or unexpectedly empty");
            }
            if (AbstractC44810L6p.A01(string) == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions rp ID is missing or unexpectedly empty");
            }
            c48379N0y.A03 = new PublicKeyCredentialRpEntity(string, strOptString, strOptString2);
            JSONArray jSONArray = jSONObject.getJSONArray(PublicKeyCredentialControllerUtility.JSON_KEY_PUB_KEY_CRED_PARAMS);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                int i2 = (int) jSONObject3.getLong(PublicKeyCredentialControllerUtility.JSON_KEY_ALG);
                String strOptString3 = jSONObject3.optString(PublicKeyCredentialControllerUtility.JSON_KEY_TYPE, "");
                if (AbstractC44810L6p.A01(strOptString3) == 0) {
                    throw new JSONException("PublicKeyCredentialCreationOptions PublicKeyCredentialParameter type missing or unexpectedly empty");
                }
                try {
                    COSEAlgorithmIdentifier.A00(i2);
                    arrayListA0t.add(new PublicKeyCredentialParameters(strOptString3, i2));
                } catch (Throwable unused) {
                }
            }
            c48379N0y.A06 = arrayListA0t;
        }

        public final MMD publicKeyCredentialResponseContainsError(PublicKeyCredential publicKeyCredential) {
            C24750yX.A0G(publicKeyCredential, 0);
            SafeParcelable safeParcelable = publicKeyCredential.A02;
            if (safeParcelable == null && (safeParcelable = publicKeyCredential.A01) == null && (safeParcelable = publicKeyCredential.A03) == null) {
                throw AnonymousClass001.A0P("No response set.");
            }
            if (!(safeParcelable instanceof AuthenticatorErrorResponse)) {
                return null;
            }
            AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) safeParcelable;
            ErrorCode errorCode = authenticatorErrorResponse.A01;
            C24750yX.A0C(errorCode);
            LFa lFa = (LFa) PublicKeyCredentialControllerUtility.orderedErrorCodeToExceptions.get(errorCode);
            String str = authenticatorErrorResponse.A02;
            return lFa == null ? LL3.A00(new LFZ(), AbstractC10760Rg.A0Z("unknown fido gms exception - ", str)) : (errorCode == ErrorCode.NOT_ALLOWED_ERR && str != null && AbstractC18130li.A0V(str, "Unable to get sync account", false)) ? new LKY("android.credentials.CreateCredentialException.TYPE_USER_CANCELED", "Passkey registration was cancelled by the user.") : LL3.A00(lFa, str);
        }

        public final String toAssertPasskeyResponse(SignInCredential signInCredential) throws MME {
            Object obj;
            C24750yX.A0G(signInCredential, 0);
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            PublicKeyCredential publicKeyCredential = signInCredential.A01;
            if (publicKeyCredential != null) {
                obj = publicKeyCredential.A02;
                if (obj == null && (obj = publicKeyCredential.A01) == null && (obj = publicKeyCredential.A03) == null) {
                    throw AnonymousClass001.A0P("No response set.");
                }
            } else {
                obj = null;
            }
            C24750yX.A0F(obj);
            if (obj instanceof AuthenticatorErrorResponse) {
                AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
                ErrorCode errorCode = authenticatorErrorResponse.A01;
                C24750yX.A0C(errorCode);
                throw m24x9b91fc47(errorCode, authenticatorErrorResponse.A02);
            }
            if (!(obj instanceof AuthenticatorAssertionResponse)) {
                Log.e(PublicKeyCredentialControllerUtility.TAG, AbstractC10760Rg.A0Z("AuthenticatorResponse expected assertion response but got: ", AnonymousClass001.A0Y(obj)));
                return C24750yX.A03(jSONObjectA15);
            }
            try {
                String strA02 = publicKeyCredential.A02();
                C24750yX.A0C(strA02);
                return strA02;
            } catch (Throwable th) {
                throw C45017LKl.A00(AbstractC10760Rg.A1C("The PublicKeyCredential response json had an unexpected exception when parsing: ", th));
            }
        }

        public Companion() {
        }
    }
}
