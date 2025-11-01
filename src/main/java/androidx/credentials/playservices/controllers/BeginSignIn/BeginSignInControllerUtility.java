package androidx.credentials.playservices.controllers.BeginSignIn;

import android.content.Context;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.PublicKeyCredentialControllerUtility;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C44958LEg;
import p000X.C44959LEi;
import p000X.LEU;
import p000X.LEV;
import p000X.LKT;

/* loaded from: classes9.dex */
public final class BeginSignInControllerUtility {
    public static final long AUTH_MIN_VERSION_JSON_PARSING = 231815000;
    public static final long AUTH_MIN_VERSION_PREFER_IMME_CRED = 241217000;
    public static final Companion Companion = new Companion();
    public static final String TAG = "BeginSignInUtility";

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private final BeginSignInRequest.GoogleIdTokenRequestOptions convertToGoogleIdTokenOption(LKT lkt) {
            throw AnonymousClass001.A0R("getFilterByAuthorizedAccounts");
        }

        private final long determineDeviceGMSVersionCode(Context context) {
            C24750yX.A0C(context.getPackageManager());
            return r2.getPackageInfo(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, 0).versionCode;
        }

        private final boolean needsBackwardsCompatibleRequest(long j) {
            return j < BeginSignInControllerUtility.AUTH_MIN_VERSION_JSON_PARSING;
        }

        /* renamed from: constructBeginSignInRequest$credentials_play_services_auth_release */
        public final BeginSignInRequest m22x545fe152(LEU leu, Context context) throws JSONException {
            boolean zA0Q = C24750yX.A0Q(0, leu, context);
            BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = new BeginSignInRequest.PasswordRequestOptions(false);
            BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = new BeginSignInRequest.GoogleIdTokenRequestOptions(null, null, null, null, false, zA0Q, false);
            BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = new BeginSignInRequest.PasskeysRequestOptions(null, null, false);
            BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = new BeginSignInRequest.PasskeyJsonRequestOptions(false, null);
            long jDetermineDeviceGMSVersionCode = determineDeviceGMSVersionCode(context);
            boolean z = false;
            boolean z2 = false;
            for (LEV lev : leu.A01) {
                if (lev instanceof C44958LEg) {
                    passwordRequestOptions = new BeginSignInRequest.PasswordRequestOptions(zA0Q);
                    if (!z) {
                        z = false;
                        if (lev.A04) {
                        }
                    }
                    z = true;
                } else if ((lev instanceof C44959LEi) && !z2) {
                    boolean zNeedsBackwardsCompatibleRequest = needsBackwardsCompatibleRequest(jDetermineDeviceGMSVersionCode);
                    PublicKeyCredentialControllerUtility.Companion companion = PublicKeyCredentialControllerUtility.Companion;
                    C44959LEi c44959LEi = (C44959LEi) lev;
                    if (zNeedsBackwardsCompatibleRequest) {
                        passkeysRequestOptions = companion.convertToPlayAuthPasskeyRequest(c44959LEi);
                    } else {
                        passkeyJsonRequestOptions = companion.convertToPlayAuthPasskeyJsonRequest(c44959LEi);
                    }
                    z2 = true;
                }
            }
            return new BeginSignInRequest(googleIdTokenRequestOptions, passkeyJsonRequestOptions, passkeysRequestOptions, passwordRequestOptions, null, 0, z, jDetermineDeviceGMSVersionCode > 241217000 ? leu.A02 : false);
        }

        public Companion() {
        }
    }
}
