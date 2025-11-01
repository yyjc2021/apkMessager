package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.browserextensions.ipc.GetUserIDJSBridgeCall;
import com.facebook.browserextensions.ipc.HasCapabilityJSBridgeCall;
import com.facebook.browserextensions.ipc.ProcessPaymentJSBridgeCall;
import com.facebook.browserextensions.ipc.RequestAuthorizedCredentialsJSBridgeCall;
import com.facebook.browserextensions.ipc.RequestCloseBrowserJSBridgeCall;
import com.facebook.browserextensions.ipc.RequestCredentialsJSBridgeCall;
import com.facebook.browserextensions.ipc.commerce.PurchaseCompleteJSBridgeCall;
import com.facebook.browserextensions.ipc.commerce.ResetCartJSBridgeCall;
import com.facebook.browserextensions.ipc.commerce.UpdateCartJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetContextJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetEnvironmentJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetSupportedFeaturesJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.GetVersionJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.permission.AskPermissionJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.permission.GetGrantedPermissionsJSBridgeCall;
import com.facebook.browserextensions.ipc.payments.CanMakePaymentJSBridgeCall;
import com.facebook.browserextensions.ipc.payments.PaymentsChargeRequestCall;
import com.facebook.browserextensions.ipc.payments.PaymentsCheckoutJSBridgeCall;
import com.facebook.browserextensions.ipc.payments.PaymentsShippingChangeCall;
import com.facebook.businessextension.jscalls.GetUserContextJSBridgeCall;
import com.facebook.businessextension.jscalls.InitJSBridgeCall;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCall;
import com.facebook.businessextension.jscalls.SaveAutofillDataJSBridgeCall;
import com.facebook.businessextension.jscalls.promoautofill.GetPromoExtensionNonceJSBridgeCall;
import com.facebook.businessextension.jscalls.promoautofill.RequestPromoExtensionPromoCodeAutofillJSBridgeCall;

/* loaded from: classes9.dex */
public final class NRx implements Parcelable.Creator, InterfaceC50572OaN {

    /* renamed from: $t */
    public final int f2815$t;

    public NRx(int i) {
        this.f2815$t = i;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        switch (this.f2815$t) {
            case 0:
                GetUserIDJSBridgeCall getUserIDJSBridgeCall = new GetUserIDJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getUserIDJSBridgeCall;
            case 1:
                HasCapabilityJSBridgeCall hasCapabilityJSBridgeCall = new HasCapabilityJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return hasCapabilityJSBridgeCall;
            case 2:
                ProcessPaymentJSBridgeCall processPaymentJSBridgeCall = new ProcessPaymentJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return processPaymentJSBridgeCall;
            case 3:
                RequestAuthorizedCredentialsJSBridgeCall requestAuthorizedCredentialsJSBridgeCall = new RequestAuthorizedCredentialsJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return requestAuthorizedCredentialsJSBridgeCall;
            case 4:
                RequestCloseBrowserJSBridgeCall requestCloseBrowserJSBridgeCall = new RequestCloseBrowserJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return requestCloseBrowserJSBridgeCall;
            case 5:
                RequestCredentialsJSBridgeCall requestCredentialsJSBridgeCall = new RequestCredentialsJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return requestCredentialsJSBridgeCall;
            case 6:
                PurchaseCompleteJSBridgeCall purchaseCompleteJSBridgeCall = new PurchaseCompleteJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return purchaseCompleteJSBridgeCall;
            case 7:
                ResetCartJSBridgeCall resetCartJSBridgeCall = new ResetCartJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return resetCartJSBridgeCall;
            case 8:
                UpdateCartJSBridgeCall updateCartJSBridgeCall = new UpdateCartJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return updateCartJSBridgeCall;
            case 9:
                GetContextJSBridgeCall getContextJSBridgeCall = new GetContextJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getContextJSBridgeCall;
            case 10:
                GetEnvironmentJSBridgeCall getEnvironmentJSBridgeCall = new GetEnvironmentJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getEnvironmentJSBridgeCall;
            case 11:
                GetSupportedFeaturesJSBridgeCall getSupportedFeaturesJSBridgeCall = new GetSupportedFeaturesJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getSupportedFeaturesJSBridgeCall;
            case 12:
                GetVersionJSBridgeCall getVersionJSBridgeCall = new GetVersionJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getVersionJSBridgeCall;
            case 13:
                AskPermissionJSBridgeCall askPermissionJSBridgeCall = new AskPermissionJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return askPermissionJSBridgeCall;
            case 14:
                GetGrantedPermissionsJSBridgeCall getGrantedPermissionsJSBridgeCall = new GetGrantedPermissionsJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getGrantedPermissionsJSBridgeCall;
            case 15:
                CanMakePaymentJSBridgeCall canMakePaymentJSBridgeCall = new CanMakePaymentJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return canMakePaymentJSBridgeCall;
            case 16:
                PaymentsChargeRequestCall paymentsChargeRequestCall = new PaymentsChargeRequestCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return paymentsChargeRequestCall;
            case 17:
                PaymentsCheckoutJSBridgeCall paymentsCheckoutJSBridgeCall = new PaymentsCheckoutJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return paymentsCheckoutJSBridgeCall;
            case 18:
                PaymentsShippingChangeCall paymentsShippingChangeCall = new PaymentsShippingChangeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return paymentsShippingChangeCall;
            case 19:
                GetUserContextJSBridgeCall getUserContextJSBridgeCall = new GetUserContextJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getUserContextJSBridgeCall;
            case 20:
                InitJSBridgeCall initJSBridgeCall = new InitJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return initJSBridgeCall;
            case 21:
                RequestAutofillJSBridgeCall requestAutofillJSBridgeCall = new RequestAutofillJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return requestAutofillJSBridgeCall;
            case 22:
                SaveAutofillDataJSBridgeCall saveAutofillDataJSBridgeCall = new SaveAutofillDataJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return saveAutofillDataJSBridgeCall;
            case 23:
                C24750yX.A0G(parcel, 0);
                GetPromoExtensionNonceJSBridgeCall getPromoExtensionNonceJSBridgeCall = new GetPromoExtensionNonceJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return getPromoExtensionNonceJSBridgeCall;
            case 24:
                C24750yX.A0G(parcel, 0);
                RequestPromoExtensionPromoCodeAutofillJSBridgeCall requestPromoExtensionPromoCodeAutofillJSBridgeCall = new RequestPromoExtensionPromoCodeAutofillJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                return requestPromoExtensionPromoCodeAutofillJSBridgeCall;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2815$t) {
            case 0:
                return new GetUserIDJSBridgeCall[i];
            case 1:
                return new HasCapabilityJSBridgeCall[i];
            case 2:
                return new ProcessPaymentJSBridgeCall[i];
            case 3:
                return new RequestAuthorizedCredentialsJSBridgeCall[i];
            case 4:
                return new RequestCloseBrowserJSBridgeCall[i];
            case 5:
                return new RequestCredentialsJSBridgeCall[i];
            case 6:
                return new PurchaseCompleteJSBridgeCall[i];
            case 7:
                return new ResetCartJSBridgeCall[i];
            case 8:
                return new UpdateCartJSBridgeCall[i];
            case 9:
                return new GetContextJSBridgeCall[i];
            case 10:
                return new GetEnvironmentJSBridgeCall[i];
            case 11:
                return new GetSupportedFeaturesJSBridgeCall[i];
            case 12:
                return new GetVersionJSBridgeCall[i];
            case 13:
                return new AskPermissionJSBridgeCall[i];
            case 14:
                return new GetGrantedPermissionsJSBridgeCall[i];
            case 15:
                return new CanMakePaymentJSBridgeCall[i];
            case 16:
                return new PaymentsChargeRequestCall[i];
            case 17:
                return new PaymentsCheckoutJSBridgeCall[i];
            case 18:
                return new PaymentsShippingChangeCall[i];
            case 19:
                return new GetUserContextJSBridgeCall[i];
            case 20:
                return new InitJSBridgeCall[i];
            case 21:
                return new RequestAutofillJSBridgeCall[i];
            case 22:
                return new SaveAutofillDataJSBridgeCall[i];
            case 23:
                return new GetPromoExtensionNonceJSBridgeCall[i];
            case 24:
                return new RequestPromoExtensionPromoCodeAutofillJSBridgeCall[i];
            default:
                return C18N.A1Z();
        }
    }
}
