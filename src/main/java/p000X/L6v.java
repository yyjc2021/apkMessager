package p000X;

import android.content.res.Resources;
import android.webkit.WebView;
import android.widget.TextView;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.orca.R;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.HashSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class L6v {
    public static String A00(Object obj, Throwable th) {
        String strA0k = AbstractC10760Rg.A0k(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strA0k), th);
        return AbstractC10760Rg.A12("<", strA0k, " threw ", th.getClass().getName(), ">");
    }

    public static HashSet A01() {
        return AbstractC23750vr.A05("BIO", "CRYPTO_AUTH_TOKEN", "CSC", "DOCUMENT_UPLOAD", "EMAIL_OTP", "FB_ACCESS_TOKEN", "IG_ACCESS_TOKEN", "MFT_RECOVERY_CODE", "MFT_SMS_OTP", "MFT_TRUSTED_DEVICE", "PAN", "PASSKEY", "PAYMENT_DEVICE", "PAYMENT_RECOVERY_CODE", "PAYPAL_ACCESS_TOKEN", "PAYPAL_BA", "PIN", "SDC", "SMS_OTP", "SYSTEM_SERVICE", "THREE_DS", "THREE_DS_ROW_ID", "TRUSTED_DEVICE", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
    }

    public static C57E A02(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getJSONObject("profile").getString("uid");
        C24750yX.A0C(string);
        C57I c57i = new C57I(string, null, null);
        String string2 = jSONObject.getString("access_token");
        C24750yX.A0C(string2);
        return new C57E(string2, c57i);
    }

    public static C57E A03(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        String strOptString2 = jSONObject.optString("name");
        String strOptString3 = jSONObject.optString("profilePicUrl");
        String strOptString4 = jSONObject.optString("accessToken");
        String strOptString5 = jSONObject.optString("sso_settings_v2");
        C24750yX.A0F(strOptString);
        C57I c57i = new C57I(strOptString, strOptString2, strOptString3);
        C57K c57kA00 = AbstractC156537Vn.A00(C0RG.A00, strOptString5);
        C24750yX.A0F(strOptString4);
        return new C57E(strOptString4, c57i, c57kA00);
    }

    public static void A04(int i, Object obj) {
        System.arraycopy(new String[]{"NAMETAG", "OCR2GOCREDITCARD", "PYTORCHTEST", "RECOGNITION", "RINGTRYON", "SAFECHAT", "SALIENCY", "SCENEDEPTH", "SCENEDEPTHWITHFALLBACK", "SCENEUNDERSTANDING", "SEGMENTANYTHING", "SEGMENTATION", "SKYSEGMENTATION", "TARGETRECOGNITION", "UTWONET", "VIDEOHIGHLIGHTS", "VIDEOHIGHLIGHTSTEMPORAL", "XRAY"}, i, obj, 27, 18);
    }

    public static void A05(Resources resources, BaseLoadingActionDialogFragment baseLoadingActionDialogFragment, Object obj) throws Resources.NotFoundException {
        String string = resources.getString(2132029794, obj);
        C24750yX.A0C(string);
        baseLoadingActionDialogFragment.A1b(string);
        TextView textView = (TextView) AbstractC07540Bh.A02(baseLoadingActionDialogFragment.mView, R.id._name_removed__res_0x7f0b06a2);
        textView.setTextColor(baseLoadingActionDialogFragment.A09.BCT());
        textView.setText(resources.getString(2132029793));
        baseLoadingActionDialogFragment.A1c(resources.getString(2132021598));
        baseLoadingActionDialogFragment.A1d(resources.getString(2132021593));
    }

    public static void A06(WebView webView) {
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(false);
    }

    public static String[] A07() {
        return new String[]{"BIBYTEDOC", "BIDEEPTEXT", "BIXRAY", "BODYTRACKER", "BODYTRACKING", "BODYTRACKING3D", "CONVO2EMOTION", "DEPTHESTIMATION", "EGODETECTORTRACKER", "ENLIGHTENGAN", "FACEEXPRESSIONFITTING", "FACEEXPRESSIONFITTINGRTRRETARGETING", "FACEWAVE", "FACETRACKER", "GAZECORRECTION", "HAIRSEGMENTATION", "HANDGESTURE", "HANDTRACKER", "IGREELSXRAY", "IIFACETRACKER", "IIIDDETECTOR", "IIREDUCEDFACETRACKER", "MSUGGESTIONSCORE", "METADETTRACK", "MOBILEVISIONIMAGEUNDERSTANDING", "MULTICLASSSEGMENTATION", "MULTITASKPEOPLESEGMENTATION"};
    }

    public static String[] A08() {
        return new String[]{"CANCEL_OUT_OF_FLOW", "CHANGE_PIN_USING_OLD_PIN", "CONNECT_FROM_CHECKOUT_CVV_VERIFICATION", "CONNECT_FROM_CHECKOUT_PAYPAL_VERIFICATION", "CONNECT_FROM_CHECKOUT_PIN_VERIFICATION", "CONNECT_FROM_HUB_CVV_VERIFICATION", "CONNECT_FROM_HUB_PAYPAL_VERIFICATION", "CONNECT_FROM_HUB_PIN_VERIFICATION", "CONNECT_WITH_CVV_AFTER_PIN_FAILURE_FROM_CHECKOUT_DIALOG", "CONNECT_WITH_CVV_AFTER_PIN_FAILURE_FROM_HUB_DIALOG", "CONNECT_WITH_PAYPAL_AFTER_PIN_FAILURE_FROM_CHECKOUT_DIALOG", "CONNECT_WITH_PAYPAL_AFTER_PIN_FAILURE_FROM_HUB_DIALOG", "CREATE_PIN_FROM_HUB", "CREATE_PIN_FROM_PAYMENT", "FORGOT_PIN_RECOVER_WITH_PASSWORD_HUB", "LEAVE_WITHOUT_ENTERING_CVV_TO_CONNECT_DIALOG", "LEAVE_WITHOUT_ENTERING_PIN_TO_CONNECT_DIALOG", "LEAVE_WITHOUT_LOG_IN_PAYPAL_TO_CONNECT_DIALOG", "LOCKED_PIN_RECOVER_WITH_PASSWORD_HUB", "LOCKED_PIN_RECOVER_WITH_PASSWORD_TO_PAY", "RESET_PIN_FROM_LEAVE_WITHOUT_RESETTING_DIALOG", "SETUP_PIN_TO_CREATE_BIO_HUB", "UNABLE_TO_CONNECT_FROM_CHECKOUT", "UNABLE_TO_CONNECT_FROM_HUB", "VERIFY_BIO_TO_DISABLE_BIO_HUB", "VERIFY_BIO_TO_PAY", "VERIFY_PIN_TO_CHECKOUT"};
    }
}
