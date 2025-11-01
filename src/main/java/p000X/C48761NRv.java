package p000X;

import android.accounts.Account;
import android.app.PendingIntent;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.locale.Country;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.zero.protocol.results.ZeroOptinResult;
import com.facebook.zero.protocol.results.ZeroOptoutResult;
import com.facebook.zero.sdk.fb4a.statusupdate.notifyserver.NotifyServerUserAckedParams;
import com.facebookpay.common.models.CurrencyAmount;
import com.facebookpay.expresscheckout.logging.ComponentLoggingData;
import com.facebookpay.expresscheckout.models.AuthScreenStyle;
import com.facebookpay.expresscheckout.models.CheckoutSetupKeyValue;
import com.facebookpay.expresscheckout.models.FulfillmentOptions;
import com.facebookpay.expresscheckout.models.PaymentReceiverInfo;
import com.facebookpay.expresscheckout.models.PickupInfo;
import com.facebookpay.expresscheckout.models.PriceInfo;
import com.facebookpay.expresscheckout.models.PromoCodeList;
import com.facebookpay.expresscheckout.models.ShippingOption;
import com.facebookpay.expresscheckout.models.ShippingOptions;
import com.facebookpay.expresscheckout.models.TransactionInfo;
import com.facebookpay.form.cell.text.TextValidatorParams;
import com.facebookpay.form.model.AddressFormFieldsConfig;
import com.facebookpay.form.model.FormCountry;
import com.facebookpay.form.model.FormField;
import com.facebookpay.logging.ClientSuppressionPolicy;
import com.facebookpay.logging.FBPayLoggerData;
import com.facebookpay.logging.LoggingContext;
import com.facebookpay.logging.LoggingPolicy;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import com.facebookpay.paypal.model.LinkableTextParams;
import com.facebookpay.paypal.model.PaypalConsentLaunchParams;
import com.fbpay.hub.common.link.LinkParams;
import com.fbpay.hub.contactinfo.address.api.FBPayAddress;
import com.fbpay.hub.paymentmethods.api.FbPayAdditionalField;
import com.fbpay.hub.paymentmethods.api.FbPayBankAccount;
import com.fbpay.hub.paymentmethods.api.FbPayCreditCard;
import com.fbpay.hub.paymentmethods.api.FbPayNewCreditCardOption;
import com.fbpay.hub.paymentmethods.api.FbPayNewPayPalOption;
import com.fbpay.hub.paymentmethods.api.FbPayPayPal;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentDefaultInfo;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentMethod;
import com.fbpay.hub.paymentmethods.api.FbPayShopPay;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.Contact;
import com.fbpay.w3c.Email;
import com.fbpay.w3c.Phone;
import com.fbpay.w3c.W3CCardDetail;
import com.github.mikephil.charting.data.Entry;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.auth.api.identity.SignInPassword;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.blockstore.RetrieveBytesRequest;
import com.google.android.gms.auth.blockstore.RetrieveBytesResponse;
import com.google.android.gms.auth.blockstore.StoreBytesData;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.zat;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import com.google.android.gms.fido.fido2.api.common.UserVerificationRequirement;
import com.google.android.gms.fido.fido2.api.common.zzab;
import com.google.android.gms.fido.fido2.api.common.zzad;
import com.google.android.gms.fido.fido2.api.common.zzag;
import com.google.android.gms.fido.fido2.api.common.zzai;
import com.google.android.gms.fido.fido2.api.common.zzak;
import com.google.android.gms.fido.fido2.api.common.zzaw;
import com.google.android.gms.fido.fido2.api.common.zzz;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.NRv */
/* loaded from: classes9.dex */
public final class C48761NRv implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2813$t;

    public C48761NRv(int i) {
        this.f2813$t = i;
    }

    public static PendingIntent A00(PendingIntent pendingIntent, Parcel parcel) {
        int i = parcel.readInt();
        if (((char) i) == 1) {
            return (PendingIntent) C2HF.A04(parcel, PendingIntent.CREATOR, i);
        }
        C2HF.A09(parcel, i);
        return pendingIntent;
    }

    public static C48761NRv A01(int i) {
        return new C48761NRv(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2717:0x134f  */
    /* JADX WARN: Removed duplicated region for block: B:2721:0x1359 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:2727:0x137a  */
    /* JADX WARN: Removed duplicated region for block: B:3043:0x1b2e A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Integer num2;
        Integer num3;
        ArrayList arrayListA0u;
        ArrayList arrayListA0u2;
        TextValidatorParams textValidatorParams;
        boolean z;
        Object addressFormFieldsConfig;
        zzaw zzawVar;
        switch (this.f2813$t) {
            case 0:
                ZeroOptinResult zeroOptinResult = new ZeroOptinResult();
                zeroOptinResult.mStatus = parcel.readString();
                zzawVar = zeroOptinResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                return addressFormFieldsConfig;
            case 1:
                ZeroOptoutResult zeroOptoutResult = new ZeroOptoutResult();
                zeroOptoutResult.mStatus = parcel.readString();
                zzawVar = zeroOptoutResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                NotifyServerUserAckedParams notifyServerUserAckedParams = new NotifyServerUserAckedParams();
                notifyServerUserAckedParams.A00 = parcel.readString();
                zzawVar = notifyServerUserAckedParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string = parcel.readString();
                C18P.A1I(strA15, string);
                CurrencyAmount currencyAmount = new CurrencyAmount();
                currencyAmount.A00 = strA15;
                currencyAmount.A01 = string;
                textValidatorParams = currencyAmount;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string2 = parcel.readString();
                ImmutableMap immutableMap = (ImmutableMap) parcel.readSerializable();
                C18P.A1I(strA152, string2);
                ComponentLoggingData componentLoggingData = new ComponentLoggingData();
                componentLoggingData.A01 = strA152;
                componentLoggingData.A02 = string2;
                componentLoggingData.A00 = immutableMap;
                textValidatorParams = componentLoggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                int iA01 = ECI.A01(parcel);
                AuthScreenStyle authScreenStyle = new AuthScreenStyle();
                authScreenStyle.A00 = iA01;
                textValidatorParams = authScreenStyle;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                String strA153 = AbstractC165627oS.A15(parcel);
                String string3 = parcel.readString();
                C18P.A1I(strA153, string3);
                CheckoutSetupKeyValue checkoutSetupKeyValue = new CheckoutSetupKeyValue();
                checkoutSetupKeyValue.A00 = strA153;
                checkoutSetupKeyValue.A01 = string3;
                textValidatorParams = checkoutSetupKeyValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                String strA154 = AbstractC165627oS.A15(parcel);
                int i = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i);
                int iA012 = 0;
                while (iA012 != i) {
                    iA012 = C18O.A01(parcel, FulfillmentOptions.class.getClassLoader(), arrayListA0u3, iA012);
                }
                FulfillmentOptions fulfillmentOptions = new FulfillmentOptions();
                fulfillmentOptions.A00 = strA154;
                fulfillmentOptions.A01 = arrayListA0u3;
                textValidatorParams = fulfillmentOptions;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                String strA155 = AbstractC165627oS.A15(parcel);
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                PaymentReceiverInfo paymentReceiverInfo = new PaymentReceiverInfo();
                paymentReceiverInfo.A02 = strA155;
                paymentReceiverInfo.A03 = string4;
                paymentReceiverInfo.A01 = string5;
                paymentReceiverInfo.A00 = string6;
                textValidatorParams = paymentReceiverInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                String strA156 = AbstractC165627oS.A15(parcel);
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                PickupInfo pickupInfo = new PickupInfo();
                pickupInfo.A04 = strA156;
                pickupInfo.A01 = string7;
                pickupInfo.A00 = string8;
                pickupInfo.A03 = string9;
                pickupInfo.A02 = string10;
                textValidatorParams = pickupInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                C24750yX.A0G(parcel, 0);
                CurrencyAmount currencyAmount2 = (CurrencyAmount) C18O.A07(parcel, PriceInfo.class);
                String string11 = parcel.readString();
                EnumC46602MHk enumC46602MHkValueOf = parcel.readInt() == 0 ? null : EnumC46602MHk.valueOf(parcel.readString());
                MHT mhtValueOf = parcel.readInt() == 0 ? null : MHT.valueOf(parcel.readString());
                Integer numA0W = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                C18P.A1I(currencyAmount2, string11);
                PriceInfo priceInfo = new PriceInfo();
                priceInfo.A00 = currencyAmount2;
                priceInfo.A06 = string11;
                priceInfo.A02 = enumC46602MHkValueOf;
                priceInfo.A01 = mhtValueOf;
                priceInfo.A03 = numA0W;
                priceInfo.A05 = string12;
                priceInfo.A07 = string13;
                priceInfo.A04 = string14;
                textValidatorParams = priceInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                C24750yX.A0G(parcel, 0);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                C24750yX.A0G(arrayListCreateStringArrayList, 1);
                PromoCodeList promoCodeList = new PromoCodeList();
                promoCodeList.A00 = arrayListCreateStringArrayList;
                textValidatorParams = promoCodeList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                String strA157 = AbstractC165627oS.A15(parcel);
                Integer numA00 = AbstractC47400MhV.A00(parcel.readString());
                String string15 = parcel.readString();
                CurrencyAmount currencyAmount3 = (CurrencyAmount) C18O.A07(parcel, ShippingOption.class);
                String string16 = parcel.readString();
                AbstractC22363AkO.A1U(strA157, numA00, string15, currencyAmount3);
                C24750yX.A0G(string16, 5);
                ShippingOption shippingOption = new ShippingOption();
                shippingOption.A03 = strA157;
                shippingOption.A01 = numA00;
                shippingOption.A04 = string15;
                shippingOption.A00 = currencyAmount3;
                shippingOption.A02 = string16;
                textValidatorParams = shippingOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                String strA158 = AbstractC165627oS.A15(parcel);
                int i2 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i2);
                int iA02 = 0;
                while (iA02 != i2) {
                    iA02 = ECI.A02(parcel, ShippingOption.CREATOR, arrayListA0u4, iA02);
                }
                ShippingOptions shippingOptions = new ShippingOptions();
                shippingOptions.A00 = strA158;
                shippingOptions.A01 = arrayListA0u4;
                textValidatorParams = shippingOptions;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string17 = parcel.readString();
                int iA022 = 0;
                if (parcel.readInt() == 0) {
                    arrayListA0u = null;
                } else {
                    int i3 = parcel.readInt();
                    arrayListA0u = AnonymousClass001.A0u(i3);
                    int iA023 = 0;
                    while (iA023 != i3) {
                        iA023 = ECI.A02(parcel, PriceInfo.CREATOR, arrayListA0u, iA023);
                    }
                }
                if (parcel.readInt() == 0) {
                    arrayListA0u2 = null;
                } else {
                    int i4 = parcel.readInt();
                    arrayListA0u2 = AnonymousClass001.A0u(i4);
                    while (iA022 != i4) {
                        iA022 = ECI.A02(parcel, PriceInfo.CREATOR, arrayListA0u2, iA022);
                    }
                }
                ShippingOptions shippingOptions2 = (ShippingOptions) (parcel.readInt() == 0 ? null : ShippingOptions.CREATOR.createFromParcel(parcel));
                FulfillmentOptions fulfillmentOptions2 = (FulfillmentOptions) (parcel.readInt() == 0 ? null : FulfillmentOptions.CREATOR.createFromParcel(parcel));
                PromoCodeList promoCodeList2 = (PromoCodeList) (parcel.readInt() == 0 ? null : PromoCodeList.CREATOR.createFromParcel(parcel));
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                String string18 = parcel.readString();
                Integer numA002 = parcel.readInt() == 0 ? null : AbstractC47400MhV.A00(parcel.readString());
                Object objCreateFromParcel = parcel.readInt() != 0 ? PickupInfo.CREATOR.createFromParcel(parcel) : null;
                C24750yX.A0G(strA159, 1);
                TransactionInfo transactionInfo = new TransactionInfo();
                transactionInfo.A06 = strA159;
                transactionInfo.A05 = string17;
                transactionInfo.A09 = arrayListA0u;
                transactionInfo.A08 = arrayListA0u2;
                transactionInfo.A03 = shippingOptions2;
                transactionInfo.A00 = fulfillmentOptions2;
                transactionInfo.A02 = promoCodeList2;
                transactionInfo.A0A = arrayListCreateStringArrayList2;
                transactionInfo.A07 = string18;
                transactionInfo.A04 = numA002;
                transactionInfo.A01 = (PickupInfo) objCreateFromParcel;
                textValidatorParams = transactionInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                C24750yX.A0G(parcel, 0);
                TextValidatorParams textValidatorParams2 = new TextValidatorParams();
                String string19 = parcel.readString();
                if (string19 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (string19.equals("MIN_LENGTH")) {
                    num3 = C0RG.A00;
                } else if (string19.equals("MAX_LENGTH")) {
                    num3 = C0RG.A01;
                } else if (string19.equals("EXACT_LENGTH")) {
                    num3 = C0RG.A0C;
                } else if (string19.equals("REGEX")) {
                    num3 = C0RG.A0N;
                } else if (string19.equals("EMPTY")) {
                    num3 = C0RG.A0Y;
                } else if (string19.equals("US_STATE")) {
                    num3 = C0RG.A0j;
                } else if (string19.equals("DATE")) {
                    num3 = C0RG.A0u;
                } else if (string19.equals("CARD")) {
                    num3 = C0RG.A15;
                } else if (string19.equals("CARD_TYPE")) {
                    num3 = C0RG.A1G;
                } else if (string19.equals("US_PHONE")) {
                    num3 = C0RG.A1O;
                } else {
                    if (!string19.equals("PHONE")) {
                        throw AnonymousClass001.A0L(string19);
                    }
                    num3 = C0RG.A02;
                }
                textValidatorParams2.A02 = num3;
                String string20 = parcel.readString();
                if (string20 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                textValidatorParams2.A04 = string20;
                textValidatorParams2.A03 = parcel.readString();
                textValidatorParams2.A01 = parcel.readInt();
                textValidatorParams2.A00 = parcel.readInt();
                textValidatorParams = textValidatorParams2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                C24750yX.A0G(parcel, 0);
                Country country = (Country) C18O.A07(parcel, AddressFormFieldsConfig.class);
                int i5 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i5);
                int iA024 = 0;
                while (iA024 != i5) {
                    iA024 = ECI.A02(parcel, FormCountry.CREATOR, arrayListA0u5, iA024);
                }
                addressFormFieldsConfig = new AddressFormFieldsConfig(country, arrayListA0u5);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                Country country2 = (Country) C18O.A07(parcel, FormCountry.class);
                int i6 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i6);
                int iA025 = 0;
                while (iA025 != i6) {
                    iA025 = ECI.A02(parcel, FormField.CREATOR, arrayListA0u6, iA025);
                }
                C18P.A1I(country2, arrayListA0u6);
                FormCountry formCountry = new FormCountry();
                formCountry.A00 = country2;
                formCountry.A01 = arrayListA0u6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = formCountry;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                String strA1510 = AbstractC165627oS.A15(parcel);
                String string21 = parcel.readString();
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                int iA013 = 0;
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                int i7 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i7);
                while (iA013 != i7) {
                    iA013 = C18O.A01(parcel, FormField.class.getClassLoader(), arrayListA0u7, iA013);
                }
                String string24 = parcel.readString();
                if (string24.equals("ALPHA_NUMERIC")) {
                    num2 = C0RG.A00;
                } else if (string24.equals("ALPHA_NUMERIC_UPPERCASE")) {
                    num2 = C0RG.A01;
                } else if (string24.equals("NUMERICAL")) {
                    num2 = C0RG.A0C;
                } else if (string24.equals("STRING")) {
                    num2 = C0RG.A0N;
                } else if (string24.equals("STRING_UPPERCASE")) {
                    num2 = C0RG.A0Y;
                } else if (string24.equals("PHONE")) {
                    num2 = C0RG.A0j;
                } else {
                    if (!string24.equals(PaymentDetailChangeTypes$Companion.EMAIL)) {
                        throw AnonymousClass001.A0L(string24);
                    }
                    num2 = C0RG.A0u;
                }
                C18Q.A0W(strA1510, string21, string22);
                C24750yX.A0G(num2, 7);
                FormField formField = new FormField();
                formField.A02 = strA1510;
                formField.A03 = string21;
                formField.A04 = string22;
                formField.A01 = string23;
                formField.A06 = zA1N;
                formField.A05 = arrayListA0u7;
                formField.A00 = num2;
                textValidatorParams = formField;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                String strA1511 = AbstractC165627oS.A15(parcel);
                EnumC46644MJa enumC46644MJaValueOf = parcel.readInt() == 0 ? null : EnumC46644MJa.valueOf(parcel.readString());
                String string25 = parcel.readString();
                if (string25.equals("UNSET_OR_UNRECOGNIZED_ENUM_VALUE")) {
                    num = C0RG.A00;
                } else if (string25.equals("EVENT")) {
                    num = C0RG.A01;
                } else {
                    if (!string25.equals("PAYLOAD_FIELD")) {
                        throw AnonymousClass001.A0L(string25);
                    }
                    num = C0RG.A0C;
                }
                C24750yX.A0G(num, 3);
                ClientSuppressionPolicy clientSuppressionPolicy = new ClientSuppressionPolicy();
                clientSuppressionPolicy.A02 = strA1511;
                clientSuppressionPolicy.A00 = enumC46644MJaValueOf;
                clientSuppressionPolicy.A01 = num;
                textValidatorParams = clientSuppressionPolicy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                FBPayLoggerData fBPayLoggerData = new FBPayLoggerData();
                if (ECI.A03(parcel, fBPayLoggerData) == 0) {
                    fBPayLoggerData.A00 = null;
                } else {
                    fBPayLoggerData.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayLoggerData.A01 = null;
                } else {
                    fBPayLoggerData.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayLoggerData.A02 = null;
                } else {
                    fBPayLoggerData.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayLoggerData.A03 = null;
                } else {
                    fBPayLoggerData.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayLoggerData.A04 = null;
                } else {
                    fBPayLoggerData.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayLoggerData.A05 = null;
                } else {
                    fBPayLoggerData.A05 = parcel.readString();
                }
                fBPayLoggerData.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                fBPayLoggerData.A07 = C18P.A0j(parcel);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i8 = parcel.readInt();
                int iA026 = 0;
                while (iA026 < i8) {
                    iA026 = C18O.A02(parcel, hashSetA0x, iA026);
                }
                fBPayLoggerData.A08 = Collections.unmodifiableSet(hashSetA0x);
                zzawVar = fBPayLoggerData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                String strA1512 = AbstractC165627oS.A15(parcel);
                long j = parcel.readLong();
                LoggingPolicy loggingPolicy = (LoggingPolicy) (parcel.readInt() == 0 ? null : LoggingPolicy.CREATOR.createFromParcel(parcel));
                int i9 = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i9);
                int iA027 = 0;
                while (iA027 != i9) {
                    iA027 = C18O.A02(parcel, linkedHashSet, iA027);
                }
                int i10 = parcel.readInt();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(i10);
                int iA028 = 0;
                while (iA028 != i10) {
                    iA028 = C18O.A02(parcel, linkedHashSet2, iA028);
                }
                boolean zA1S = C18P.A1S(parcel);
                C24750yX.A0G(strA1512, 1);
                LoggingContext loggingContext = new LoggingContext();
                loggingContext.A02 = strA1512;
                loggingContext.A00 = j;
                loggingContext.A01 = loggingPolicy;
                loggingContext.A03 = linkedHashSet;
                loggingContext.A04 = linkedHashSet2;
                loggingContext.A05 = zA1S;
                textValidatorParams = loggingContext;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                String strA1513 = AbstractC165627oS.A15(parcel);
                int i11 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i11);
                int iA029 = 0;
                while (iA029 != i11) {
                    iA029 = ECI.A02(parcel, ClientSuppressionPolicy.CREATOR, arrayListA0u8, iA029);
                }
                C24750yX.A0G(strA1513, 1);
                LoggingPolicy loggingPolicy2 = new LoggingPolicy();
                loggingPolicy2.A00 = strA1513;
                loggingPolicy2.A01 = arrayListA0u8;
                textValidatorParams = loggingPolicy2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                String strA1514 = AbstractC165627oS.A15(parcel);
                int i12 = parcel.readInt();
                int i13 = parcel.readInt();
                String string26 = parcel.readString();
                AbstractC22360AkL.A1N(strA1514, string26);
                LinkableTextParams linkableTextParams = new LinkableTextParams();
                linkableTextParams.A02 = strA1514;
                linkableTextParams.A00 = i12;
                linkableTextParams.A01 = i13;
                linkableTextParams.A03 = string26;
                textValidatorParams = linkableTextParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                String strA1515 = AbstractC165627oS.A15(parcel);
                String string27 = parcel.readString();
                String string28 = parcel.readString();
                LoggingPolicy loggingPolicy3 = (LoggingPolicy) C18O.A07(parcel, PaypalConsentLaunchParams.class);
                String string29 = parcel.readString();
                Object objCreateFromParcel2 = parcel.readInt() == 0 ? null : LinkableTextParams.CREATOR.createFromParcel(parcel);
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                boolean zA1S2 = C18P.A1S(parcel);
                C18Q.A0W(strA1515, string27, string28);
                PaypalConsentLaunchParams paypalConsentLaunchParams = new PaypalConsentLaunchParams();
                paypalConsentLaunchParams.A09 = strA1515;
                paypalConsentLaunchParams.A07 = string27;
                paypalConsentLaunchParams.A05 = string28;
                paypalConsentLaunchParams.A00 = loggingPolicy3;
                paypalConsentLaunchParams.A02 = string29;
                paypalConsentLaunchParams.A01 = (LinkableTextParams) objCreateFromParcel2;
                paypalConsentLaunchParams.A03 = string30;
                paypalConsentLaunchParams.A0A = string31;
                paypalConsentLaunchParams.A04 = string32;
                paypalConsentLaunchParams.A06 = string33;
                paypalConsentLaunchParams.A08 = string34;
                paypalConsentLaunchParams.A0B = zA1S2;
                textValidatorParams = paypalConsentLaunchParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = textValidatorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                LinkParams linkParams = new LinkParams();
                linkParams.A00 = ECI.A03(parcel, linkParams);
                linkParams.A01 = parcel.readInt();
                linkParams.A02 = parcel.readInt();
                linkParams.A03 = parcel.readString();
                linkParams.A04 = parcel.readString();
                linkParams.A05 = ECI.A1X(parcel);
                zzawVar = linkParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                FBPayAddress fBPayAddress = new FBPayAddress();
                if (ECI.A03(parcel, fBPayAddress) == 0) {
                    fBPayAddress.A00 = null;
                } else {
                    fBPayAddress.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayAddress.A01 = null;
                } else {
                    fBPayAddress.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayAddress.A02 = null;
                } else {
                    fBPayAddress.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayAddress.A03 = null;
                } else {
                    fBPayAddress.A03 = parcel.readString();
                }
                fBPayAddress.A09 = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    fBPayAddress.A04 = null;
                } else {
                    fBPayAddress.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayAddress.A05 = null;
                } else {
                    fBPayAddress.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fBPayAddress.A06 = null;
                } else {
                    fBPayAddress.A06 = parcel.readString();
                }
                fBPayAddress.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                fBPayAddress.A08 = C18P.A0j(parcel);
                zzawVar = fBPayAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                FbPayAdditionalField fbPayAdditionalField = new FbPayAdditionalField();
                fbPayAdditionalField.A01 = ECI.A0x(parcel, fbPayAdditionalField);
                int i14 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i14);
                for (int i15 = 0; i15 < i14; i15++) {
                    arrayListA0u9.add(MG9.values()[parcel.readInt()]);
                }
                fbPayAdditionalField.A00 = ImmutableList.copyOf((Collection) arrayListA0u9);
                zzawVar = fbPayAdditionalField;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                FbPayBankAccount fbPayBankAccount = new FbPayBankAccount();
                fbPayBankAccount.A00 = ECI.A0x(parcel, fbPayBankAccount);
                zzawVar = fbPayBankAccount;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                FbPayCreditCard fbPayCreditCard = new FbPayCreditCard();
                ClassLoader classLoaderA0Q = C18O.A0Q(fbPayCreditCard);
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A00 = null;
                } else {
                    fbPayCreditCard.A00 = (FBPayAddress) FBPayAddress.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A03 = null;
                } else {
                    int i16 = parcel.readInt();
                    ArrayList arrayListA0u10 = AnonymousClass001.A0u(i16);
                    int iA0210 = 0;
                    while (iA0210 < i16) {
                        iA0210 = C18O.A02(parcel, arrayListA0u10, iA0210);
                    }
                    fbPayCreditCard.A03 = ImmutableList.copyOf((Collection) arrayListA0u10);
                }
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A05 = null;
                } else {
                    fbPayCreditCard.A05 = parcel.readString();
                }
                fbPayCreditCard.A02 = MIC.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A06 = null;
                } else {
                    fbPayCreditCard.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A07 = null;
                } else {
                    fbPayCreditCard.A07 = parcel.readString();
                }
                fbPayCreditCard.A08 = parcel.readString();
                fbPayCreditCard.A09 = parcel.readString();
                fbPayCreditCard.A0A = parcel.readString();
                fbPayCreditCard.A0B = parcel.readString();
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A04 = null;
                } else {
                    fbPayCreditCard.A04 = Boolean.valueOf(C18P.A1T(parcel));
                }
                fbPayCreditCard.A0I = C18P.A1T(parcel);
                fbPayCreditCard.A0J = C18P.A1T(parcel);
                fbPayCreditCard.A0K = ECI.A1Z(parcel);
                fbPayCreditCard.A0C = parcel.readString();
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A0D = null;
                } else {
                    fbPayCreditCard.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A0E = null;
                } else {
                    fbPayCreditCard.A0E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A0F = null;
                } else {
                    fbPayCreditCard.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbPayCreditCard.A0G = null;
                } else {
                    fbPayCreditCard.A0G = parcel.readString();
                }
                fbPayCreditCard.A01 = parcel.readInt() != 0 ? (FbPayPaymentDefaultInfo) parcel.readParcelable(classLoaderA0Q) : null;
                fbPayCreditCard.A0H = C18P.A0j(parcel);
                zzawVar = fbPayCreditCard;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                FbPayNewCreditCardOption fbPayNewCreditCardOption = new FbPayNewCreditCardOption();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(fbPayNewCreditCardOption);
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    fbPayNewCreditCardOption.A00 = null;
                } else {
                    int i17 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i17);
                    int iA014 = 0;
                    while (iA014 < i17) {
                        iA014 = C18O.A01(parcel, classLoaderA0Q2, arrayListA0u11, iA014);
                    }
                    fbPayNewCreditCardOption.A00 = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                if (parcel.readInt() == 0) {
                    fbPayNewCreditCardOption.A03 = null;
                } else {
                    fbPayNewCreditCardOption.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbPayNewCreditCardOption.A01 = null;
                } else {
                    int i18 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i18);
                    for (int i19 = 0; i19 < i18; i19++) {
                        arrayListA0u12.add(MHH.values()[parcel.readInt()]);
                    }
                    fbPayNewCreditCardOption.A01 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                if (parcel.readInt() != 0) {
                    int i20 = parcel.readInt();
                    ArrayList arrayListA0u13 = AnonymousClass001.A0u(i20);
                    for (int i21 = 0; i21 < i20; i21++) {
                        arrayListA0u13.add(MIC.values()[parcel.readInt()]);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u13);
                }
                fbPayNewCreditCardOption.A02 = immutableListCopyOf;
                fbPayNewCreditCardOption.A04 = C18P.A0j(parcel);
                zzawVar = fbPayNewCreditCardOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                FbPayNewPayPalOption fbPayNewPayPalOption = new FbPayNewPayPalOption();
                fbPayNewPayPalOption.A00 = ECI.A03(parcel, fbPayNewPayPalOption) != 0 ? parcel.readString() : null;
                fbPayNewPayPalOption.A01 = C18P.A0j(parcel);
                zzawVar = fbPayNewPayPalOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                FbPayPayPal fbPayPayPal = new FbPayPayPal();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(fbPayPayPal);
                if (parcel.readInt() == 0) {
                    fbPayPayPal.A01 = null;
                } else {
                    fbPayPayPal.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbPayPayPal.A02 = null;
                } else {
                    fbPayPayPal.A02 = parcel.readString();
                }
                fbPayPayPal.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    fbPayPayPal.A03 = null;
                } else {
                    fbPayPayPal.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    fbPayPayPal.A04 = null;
                } else {
                    fbPayPayPal.A04 = parcel.readString();
                }
                fbPayPayPal.A05 = parcel.readString();
                fbPayPayPal.A06 = parcel.readString();
                fbPayPayPal.A07 = parcel.readString();
                fbPayPayPal.A09 = ECI.A1Z(parcel);
                fbPayPayPal.A00 = parcel.readInt() != 0 ? (FbPayPaymentDefaultInfo) parcel.readParcelable(classLoaderA0Q3) : null;
                zzawVar = fbPayPayPal;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                FbPayPaymentDefaultInfo fbPayPaymentDefaultInfo = new FbPayPaymentDefaultInfo();
                fbPayPaymentDefaultInfo.A00 = AnonymousClass001.A1P(ECI.A03(parcel, fbPayPaymentDefaultInfo), 1);
                fbPayPaymentDefaultInfo.A01 = C18P.A1T(parcel);
                fbPayPaymentDefaultInfo.A02 = C18P.A1T(parcel);
                fbPayPaymentDefaultInfo.A03 = ECI.A1Z(parcel);
                zzawVar = fbPayPaymentDefaultInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                FbPayPaymentMethod fbPayPaymentMethod = new FbPayPaymentMethod();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(fbPayPaymentMethod);
                if (parcel.readInt() == 0) {
                    fbPayPaymentMethod.A02 = null;
                } else {
                    fbPayPaymentMethod.A02 = (FbPayBankAccount) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    fbPayPaymentMethod.A03 = null;
                } else {
                    fbPayPaymentMethod.A03 = (FbPayCreditCard) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    fbPayPaymentMethod.A06 = null;
                } else {
                    fbPayPaymentMethod.A06 = (FbPayPayPal) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    fbPayPaymentMethod.A07 = null;
                } else {
                    fbPayPaymentMethod.A07 = (FbPayShopPay) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    fbPayPaymentMethod.A01 = null;
                } else {
                    fbPayPaymentMethod.A01 = (Uri) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    fbPayPaymentMethod.A04 = null;
                } else {
                    fbPayPaymentMethod.A04 = (FbPayNewCreditCardOption) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    fbPayPaymentMethod.A05 = null;
                } else {
                    fbPayPaymentMethod.A05 = (FbPayNewPayPalOption) parcel.readParcelable(classLoaderA0Q4);
                }
                fbPayPaymentMethod.A08 = parcel.readInt() != 0 ? parcel.readString() : null;
                fbPayPaymentMethod.A09 = C18P.A0j(parcel);
                fbPayPaymentMethod.A00 = parcel.readInt();
                zzawVar = fbPayPaymentMethod;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                FbPayShopPay fbPayShopPay = new FbPayShopPay();
                AbstractC22353AkE.A1T(fbPayShopPay);
                fbPayShopPay.A00 = parcel.readLong();
                fbPayShopPay.A01 = parcel.readString();
                fbPayShopPay.A04 = ECI.A1X(parcel);
                fbPayShopPay.A02 = parcel.readString();
                fbPayShopPay.A03 = parcel.readString();
                zzawVar = fbPayShopPay;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                Address address = new Address();
                if (ECI.A03(parcel, address) == 0) {
                    address.A00 = null;
                } else {
                    address.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    address.A01 = null;
                } else {
                    address.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    address.A02 = null;
                } else {
                    address.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    address.A03 = null;
                } else {
                    address.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    address.A04 = null;
                } else {
                    address.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    address.A05 = null;
                } else {
                    address.A05 = parcel.readString();
                }
                address.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                address.A07 = C18P.A0j(parcel);
                zzawVar = address;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                CardDetails cardDetails = new CardDetails();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(cardDetails);
                if (parcel.readInt() == 0) {
                    cardDetails.A06 = null;
                } else {
                    cardDetails.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A00 = null;
                } else {
                    cardDetails.A00 = (Address) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A01 = null;
                } else {
                    int i22 = parcel.readInt();
                    ArrayList arrayListA0u14 = AnonymousClass001.A0u(i22);
                    int iA0211 = 0;
                    while (iA0211 < i22) {
                        iA0211 = C18O.A02(parcel, arrayListA0u14, iA0211);
                    }
                    cardDetails.A01 = ImmutableList.copyOf((Collection) arrayListA0u14);
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A07 = null;
                } else {
                    cardDetails.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A08 = null;
                } else {
                    cardDetails.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A09 = null;
                } else {
                    cardDetails.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A0A = null;
                } else {
                    cardDetails.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A0B = null;
                } else {
                    cardDetails.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A0C = null;
                } else {
                    cardDetails.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A04 = null;
                } else {
                    cardDetails.A04 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A05 = null;
                } else {
                    cardDetails.A05 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    cardDetails.A02 = null;
                } else {
                    cardDetails.A02 = Boolean.valueOf(C18P.A1T(parcel));
                }
                cardDetails.A03 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1Z(parcel)) : null;
                cardDetails.A0D = C18P.A0j(parcel);
                zzawVar = cardDetails;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Contact contact = new Contact();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(contact);
                int i23 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i23);
                int iA015 = 0;
                int iA016 = 0;
                while (iA016 < i23) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u15, iA016);
                }
                contact.A00 = ImmutableList.copyOf((Collection) arrayListA0u15);
                contact.A02 = ECJ.A0h(parcel);
                int i24 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i24);
                while (iA015 < i24) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u16, iA015);
                }
                contact.A01 = ImmutableList.copyOf((Collection) arrayListA0u16);
                zzawVar = contact;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Email email = new Email();
                if (ECI.A03(parcel, email) == 0) {
                    email.A01 = null;
                } else {
                    email.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    email.A02 = null;
                } else {
                    email.A02 = parcel.readString();
                }
                email.A00 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1X(parcel)) : null;
                zzawVar = email;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Phone phone = new Phone();
                if (ECI.A03(parcel, phone) == 0) {
                    phone.A01 = null;
                } else {
                    phone.A01 = parcel.readString();
                }
                phone.A00 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1X(parcel)) : null;
                phone.A02 = C18P.A0j(parcel);
                zzawVar = phone;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                W3CCardDetail w3CCardDetail = new W3CCardDetail();
                w3CCardDetail.A00 = (CardDetails) C18O.A07(parcel, w3CCardDetail.getClass());
                w3CCardDetail.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    w3CCardDetail.A01 = null;
                } else {
                    w3CCardDetail.A01 = Boolean.valueOf(ECI.A1Z(parcel));
                }
                w3CCardDetail.A02 = parcel.readString();
                if (parcel.readInt() == 0) {
                    w3CCardDetail.A03 = null;
                } else {
                    w3CCardDetail.A03 = parcel.readString();
                }
                w3CCardDetail.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                w3CCardDetail.A05 = C18P.A0j(parcel);
                zzawVar = w3CCardDetail;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Entry entry = new Entry(0);
                entry.A00 = 0.0f;
                entry.A00 = parcel.readFloat();
                entry.A01 = parcel.readFloat();
                addressFormFieldsConfig = entry;
                if (parcel.readInt() == 1) {
                    entry.A02 = C18O.A07(parcel, Object.class);
                    addressFormFieldsConfig = entry;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                SR2 sr2 = new SR2();
                sr2.A00 = 0.0f;
                sr2.A01 = 0.0f;
                sr2.A00 = parcel.readFloat();
                sr2.A01 = parcel.readFloat();
                addressFormFieldsConfig = sr2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                int iA00 = C2HF.A00(parcel);
                ArrayList arrayListA07 = null;
                String strA05 = null;
                Account account = null;
                String strA052 = null;
                String strA053 = null;
                Bundle bundleA02 = null;
                boolean zA0E = false;
                boolean zA0E2 = false;
                boolean zA0E3 = false;
                boolean zA0E4 = false;
                while (parcel.dataPosition() < iA00) {
                    int i25 = parcel.readInt();
                    switch ((char) i25) {
                        case 1:
                            arrayListA07 = C2HF.A07(parcel, Scope.CREATOR, i25);
                            break;
                        case 2:
                            strA05 = C2HF.A05(parcel, i25);
                            break;
                        case 3:
                            zA0E = C2HF.A0E(parcel, i25);
                            break;
                        case 4:
                            zA0E2 = C2HF.A0E(parcel, i25);
                            break;
                        case 5:
                            account = (Account) C2HF.A04(parcel, Account.CREATOR, i25);
                            break;
                        case 6:
                            strA052 = C2HF.A05(parcel, i25);
                            break;
                        case 7:
                            strA053 = C2HF.A05(parcel, i25);
                            break;
                        case '\b':
                            zA0E3 = C2HF.A0E(parcel, i25);
                            break;
                        case '\t':
                            bundleA02 = C2HF.A02(parcel, i25);
                            break;
                        case '\n':
                            zA0E4 = C2HF.A0E(parcel, i25);
                            break;
                        default:
                            C2HF.A09(parcel, i25);
                            break;
                    }
                }
                C2HF.A08(parcel, iA00);
                addressFormFieldsConfig = new AuthorizationRequest(account, bundleA02, strA05, strA052, strA053, arrayListA07, zA0E, zA0E2, zA0E3, zA0E4);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                int iA002 = C2HF.A00(parcel);
                String strA054 = null;
                String strA055 = null;
                String strA056 = null;
                ArrayList arrayListA06 = null;
                GoogleSignInAccount googleSignInAccount = null;
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < iA002) {
                    int i26 = parcel.readInt();
                    switch ((char) i26) {
                        case 1:
                            strA054 = C2HF.A05(parcel, i26);
                            break;
                        case 2:
                            strA055 = C2HF.A05(parcel, i26);
                            break;
                        case 3:
                            strA056 = C2HF.A05(parcel, i26);
                            break;
                        case 4:
                            arrayListA06 = C2HF.A06(parcel, i26);
                            break;
                        case 5:
                            googleSignInAccount = (GoogleSignInAccount) C2HF.A04(parcel, GoogleSignInAccount.CREATOR, i26);
                            break;
                        case 6:
                            pendingIntent = (PendingIntent) C2HF.A04(parcel, PendingIntent.CREATOR, i26);
                            break;
                        default:
                            C2HF.A09(parcel, i26);
                            break;
                    }
                }
                C2HF.A08(parcel, iA002);
                AuthorizationResult authorizationResult = new AuthorizationResult();
                authorizationResult.A02 = strA054;
                authorizationResult.A03 = strA055;
                authorizationResult.A04 = strA056;
                C1ZW.A02(arrayListA06);
                authorizationResult.A05 = arrayListA06;
                authorizationResult.A00 = pendingIntent;
                authorizationResult.A01 = googleSignInAccount;
                zzawVar = authorizationResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                int iA003 = C2HF.A00(parcel);
                BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = null;
                BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = null;
                String strA057 = null;
                BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = null;
                BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = null;
                boolean zA0E5 = false;
                int iA017 = 0;
                boolean zA0E6 = false;
                while (parcel.dataPosition() < iA003) {
                    int i27 = parcel.readInt();
                    switch ((char) i27) {
                        case 1:
                            passwordRequestOptions = (BeginSignInRequest.PasswordRequestOptions) C2HF.A04(parcel, BeginSignInRequest.PasswordRequestOptions.CREATOR, i27);
                            break;
                        case 2:
                            googleIdTokenRequestOptions = (BeginSignInRequest.GoogleIdTokenRequestOptions) C2HF.A04(parcel, BeginSignInRequest.GoogleIdTokenRequestOptions.CREATOR, i27);
                            break;
                        case 3:
                            strA057 = C2HF.A05(parcel, i27);
                            break;
                        case 4:
                            zA0E5 = C2HF.A0E(parcel, i27);
                            break;
                        case 5:
                            iA017 = AbstractC44813L6s.A01(parcel, i27);
                            break;
                        case 6:
                            passkeysRequestOptions = (BeginSignInRequest.PasskeysRequestOptions) C2HF.A04(parcel, BeginSignInRequest.PasskeysRequestOptions.CREATOR, i27);
                            break;
                        case 7:
                            passkeyJsonRequestOptions = (BeginSignInRequest.PasskeyJsonRequestOptions) C2HF.A04(parcel, BeginSignInRequest.PasskeyJsonRequestOptions.CREATOR, i27);
                            break;
                        case '\b':
                            zA0E6 = C2HF.A0E(parcel, i27);
                            break;
                        default:
                            C2HF.A09(parcel, i27);
                            break;
                    }
                }
                C2HF.A08(parcel, iA003);
                addressFormFieldsConfig = new BeginSignInRequest(googleIdTokenRequestOptions, passkeyJsonRequestOptions, passkeysRequestOptions, passwordRequestOptions, strA057, iA017, zA0E5, zA0E6);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                int iA004 = C2HF.A00(parcel);
                PendingIntent pendingIntentA00 = null;
                while (parcel.dataPosition() < iA004) {
                    pendingIntentA00 = A00(pendingIntentA00, parcel);
                }
                C2HF.A08(parcel, iA004);
                BeginSignInResult beginSignInResult = new BeginSignInResult();
                C1ZW.A02(pendingIntentA00);
                beginSignInResult.A00 = pendingIntentA00;
                zzawVar = beginSignInResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                int iA005 = C2HF.A00(parcel);
                String strA058 = null;
                String strA059 = null;
                String strA0510 = null;
                String strA0511 = null;
                boolean zA0E7 = false;
                int iA018 = 0;
                while (parcel.dataPosition() < iA005) {
                    int i28 = parcel.readInt();
                    switch ((char) i28) {
                        case 1:
                            strA058 = C2HF.A05(parcel, i28);
                            break;
                        case 2:
                            strA059 = C2HF.A05(parcel, i28);
                            break;
                        case 3:
                            strA0510 = C2HF.A05(parcel, i28);
                            break;
                        case 4:
                            strA0511 = C2HF.A05(parcel, i28);
                            break;
                        case 5:
                            zA0E7 = C2HF.A0E(parcel, i28);
                            break;
                        case 6:
                            iA018 = AbstractC44813L6s.A01(parcel, i28);
                            break;
                        default:
                            C2HF.A09(parcel, i28);
                            break;
                    }
                }
                C2HF.A08(parcel, iA005);
                GetSignInIntentRequest getSignInIntentRequest = new GetSignInIntentRequest();
                C1ZW.A02(strA058);
                getSignInIntentRequest.A01 = strA058;
                getSignInIntentRequest.A02 = strA059;
                getSignInIntentRequest.A03 = strA0510;
                getSignInIntentRequest.A04 = strA0511;
                getSignInIntentRequest.A05 = zA0E7;
                getSignInIntentRequest.A00 = iA018;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = getSignInIntentRequest;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                int iA006 = C2HF.A00(parcel);
                String strA0512 = null;
                String strA0513 = null;
                String strA0514 = null;
                ArrayList arrayListA062 = null;
                boolean zA0E8 = false;
                boolean zA0E9 = false;
                boolean zA0E10 = false;
                while (parcel.dataPosition() < iA006) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case 1:
                            zA0E8 = C2HF.A0E(parcel, i29);
                            break;
                        case 2:
                            strA0512 = C2HF.A05(parcel, i29);
                            break;
                        case 3:
                            strA0513 = C2HF.A05(parcel, i29);
                            break;
                        case 4:
                            zA0E9 = C2HF.A0E(parcel, i29);
                            break;
                        case 5:
                            strA0514 = C2HF.A05(parcel, i29);
                            break;
                        case 6:
                            arrayListA062 = C2HF.A06(parcel, i29);
                            break;
                        case 7:
                            zA0E10 = C2HF.A0E(parcel, i29);
                            break;
                        default:
                            C2HF.A09(parcel, i29);
                            break;
                    }
                }
                C2HF.A08(parcel, iA006);
                addressFormFieldsConfig = new BeginSignInRequest.GoogleIdTokenRequestOptions(strA0512, strA0513, strA0514, arrayListA062, zA0E8, zA0E9, zA0E10);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                int iA007 = C2HF.A00(parcel);
                String strA0g = null;
                boolean zA0E11 = false;
                while (parcel.dataPosition() < iA007) {
                    int i30 = parcel.readInt();
                    char c = (char) i30;
                    if (c != 1) {
                        strA0g = AbstractC44815L6u.A0g(parcel, strA0g, c, i30);
                    } else {
                        zA0E11 = C2HF.A0E(parcel, i30);
                    }
                }
                C2HF.A08(parcel, iA007);
                addressFormFieldsConfig = new BeginSignInRequest.PasskeyJsonRequestOptions(zA0E11, strA0g);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                int iA008 = C2HF.A00(parcel);
                byte[] bArrA0F = null;
                String strA0j = null;
                boolean zA0E12 = false;
                while (parcel.dataPosition() < iA008) {
                    int i31 = parcel.readInt();
                    char c2 = (char) i31;
                    if (c2 == 1) {
                        zA0E12 = C2HF.A0E(parcel, i31);
                    } else if (c2 != 2) {
                        strA0j = AbstractC44814L6t.A0j(parcel, strA0j, c2, 3, i31);
                    } else {
                        bArrA0F = C2HF.A0F(parcel, i31);
                    }
                }
                C2HF.A08(parcel, iA008);
                addressFormFieldsConfig = new BeginSignInRequest.PasskeysRequestOptions(strA0j, bArrA0F, zA0E12);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                int iA009 = C2HF.A00(parcel);
                boolean zA1V = false;
                while (parcel.dataPosition() < iA009) {
                    zA1V = AbstractC44815L6u.A1V(parcel, zA1V);
                }
                C2HF.A08(parcel, iA009);
                addressFormFieldsConfig = new BeginSignInRequest.PasswordRequestOptions(zA1V);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                int iA0010 = C2HF.A00(parcel);
                int iA019 = 0;
                SignInPassword signInPassword = null;
                String strA0515 = null;
                while (parcel.dataPosition() < iA0010) {
                    int i32 = parcel.readInt();
                    char c3 = (char) i32;
                    if (c3 == 1) {
                        signInPassword = (SignInPassword) C2HF.A04(parcel, SignInPassword.CREATOR, i32);
                    } else if (c3 == 2) {
                        strA0515 = C2HF.A05(parcel, i32);
                    } else if (c3 != 3) {
                        C2HF.A09(parcel, i32);
                    } else {
                        iA019 = AbstractC44813L6s.A01(parcel, i32);
                    }
                }
                C2HF.A08(parcel, iA0010);
                addressFormFieldsConfig = new SavePasswordRequest(signInPassword, strA0515, iA019);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                int iA0011 = C2HF.A00(parcel);
                PendingIntent pendingIntentA002 = null;
                while (parcel.dataPosition() < iA0011) {
                    pendingIntentA002 = A00(pendingIntentA002, parcel);
                }
                C2HF.A08(parcel, iA0011);
                SavePasswordResult savePasswordResult = new SavePasswordResult();
                C1ZW.A02(pendingIntentA002);
                savePasswordResult.A00 = pendingIntentA002;
                zzawVar = savePasswordResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                int iA0012 = C2HF.A00(parcel);
                String strA0516 = null;
                String strA0517 = null;
                String strA0518 = null;
                String strA0519 = null;
                Uri uri = null;
                String strA0520 = null;
                String strA0521 = null;
                String strA0522 = null;
                PublicKeyCredential publicKeyCredential = null;
                while (parcel.dataPosition() < iA0012) {
                    int i33 = parcel.readInt();
                    switch ((char) i33) {
                        case 1:
                            strA0516 = C2HF.A05(parcel, i33);
                            break;
                        case 2:
                            strA0517 = C2HF.A05(parcel, i33);
                            break;
                        case 3:
                            strA0518 = C2HF.A05(parcel, i33);
                            break;
                        case 4:
                            strA0519 = C2HF.A05(parcel, i33);
                            break;
                        case 5:
                            uri = (Uri) C2HF.A04(parcel, Uri.CREATOR, i33);
                            break;
                        case 6:
                            strA0520 = C2HF.A05(parcel, i33);
                            break;
                        case 7:
                            strA0521 = C2HF.A05(parcel, i33);
                            break;
                        case '\b':
                            strA0522 = C2HF.A05(parcel, i33);
                            break;
                        case '\t':
                            publicKeyCredential = (PublicKeyCredential) C2HF.A04(parcel, PublicKeyCredential.CREATOR, i33);
                            break;
                        default:
                            C2HF.A09(parcel, i33);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0012);
                SignInCredential signInCredential = new SignInCredential();
                C1ZW.A02(strA0516);
                signInCredential.A02 = strA0516;
                signInCredential.A03 = strA0517;
                signInCredential.A04 = strA0518;
                signInCredential.A05 = strA0519;
                signInCredential.A00 = uri;
                signInCredential.A06 = strA0520;
                signInCredential.A07 = strA0521;
                signInCredential.A08 = strA0522;
                signInCredential.A01 = publicKeyCredential;
                zzawVar = signInCredential;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                int iA0013 = C2HF.A00(parcel);
                String strA0523 = null;
                String strA0g2 = null;
                while (parcel.dataPosition() < iA0013) {
                    int i34 = parcel.readInt();
                    char c4 = (char) i34;
                    if (c4 != 1) {
                        strA0g2 = AbstractC44815L6u.A0g(parcel, strA0g2, c4, i34);
                    } else {
                        strA0523 = C2HF.A05(parcel, i34);
                    }
                }
                C2HF.A08(parcel, iA0013);
                addressFormFieldsConfig = new SignInPassword(strA0523, strA0g2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                int iA0014 = C2HF.A00(parcel);
                Bundle bundleA022 = null;
                int iA0110 = 0;
                int iA0111 = 0;
                while (parcel.dataPosition() < iA0014) {
                    int i35 = parcel.readInt();
                    char c5 = (char) i35;
                    if (c5 == 1) {
                        iA0110 = AbstractC44813L6s.A01(parcel, i35);
                    } else if (c5 == 2) {
                        iA0111 = AbstractC44813L6s.A01(parcel, i35);
                    } else if (c5 != 3) {
                        C2HF.A09(parcel, i35);
                    } else {
                        bundleA022 = C2HF.A02(parcel, i35);
                    }
                }
                C2HF.A08(parcel, iA0014);
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = new GoogleSignInOptionsExtensionParcelable();
                googleSignInOptionsExtensionParcelable.A00 = iA0110;
                googleSignInOptionsExtensionParcelable.A01 = iA0111;
                googleSignInOptionsExtensionParcelable.A02 = bundleA022;
                zzawVar = googleSignInOptionsExtensionParcelable;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                int iA0015 = C2HF.A00(parcel);
                String strA0524 = null;
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < iA0015) {
                    int i36 = parcel.readInt();
                    char c6 = (char) i36;
                    if (c6 == 2) {
                        strA0524 = C2HF.A05(parcel, i36);
                    } else if (c6 != 5) {
                        C2HF.A09(parcel, i36);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) C2HF.A04(parcel, GoogleSignInOptions.CREATOR, i36);
                    }
                }
                C2HF.A08(parcel, iA0015);
                SignInConfiguration signInConfiguration = new SignInConfiguration();
                C1ZW.A04(strA0524);
                signInConfiguration.A01 = strA0524;
                signInConfiguration.A00 = googleSignInOptions;
                zzawVar = signInConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                int iA0016 = C2HF.A00(parcel);
                String strA0525 = null;
                String strA0526 = null;
                String strA0527 = null;
                String strA0528 = null;
                Uri uri2 = null;
                String strA0529 = null;
                String strA0530 = null;
                ArrayList arrayListA072 = null;
                String strA0531 = null;
                String strA0532 = null;
                long jA06 = 0;
                int iA0112 = 0;
                while (parcel.dataPosition() < iA0016) {
                    int i37 = parcel.readInt();
                    switch ((char) i37) {
                        case 1:
                            iA0112 = AbstractC44813L6s.A01(parcel, i37);
                            break;
                        case 2:
                            strA0525 = C2HF.A05(parcel, i37);
                            break;
                        case 3:
                            strA0526 = C2HF.A05(parcel, i37);
                            break;
                        case 4:
                            strA0527 = C2HF.A05(parcel, i37);
                            break;
                        case 5:
                            strA0528 = C2HF.A05(parcel, i37);
                            break;
                        case 6:
                            uri2 = (Uri) C2HF.A04(parcel, Uri.CREATOR, i37);
                            break;
                        case 7:
                            strA0529 = C2HF.A05(parcel, i37);
                            break;
                        case '\b':
                            jA06 = AbstractC44814L6t.A06(parcel, i37);
                            break;
                        case '\t':
                            strA0530 = C2HF.A05(parcel, i37);
                            break;
                        case '\n':
                            arrayListA072 = C2HF.A07(parcel, Scope.CREATOR, i37);
                            break;
                        case 11:
                            strA0531 = C2HF.A05(parcel, i37);
                            break;
                        case '\f':
                            strA0532 = C2HF.A05(parcel, i37);
                            break;
                        default:
                            C2HF.A09(parcel, i37);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0016);
                GoogleSignInAccount googleSignInAccount2 = new GoogleSignInAccount();
                googleSignInAccount2.A0C = AnonymousClass001.A0x();
                googleSignInAccount2.A00 = iA0112;
                googleSignInAccount2.A03 = strA0525;
                googleSignInAccount2.A04 = strA0526;
                googleSignInAccount2.A05 = strA0527;
                googleSignInAccount2.A06 = strA0528;
                googleSignInAccount2.A02 = uri2;
                googleSignInAccount2.A07 = strA0529;
                googleSignInAccount2.A01 = jA06;
                googleSignInAccount2.A08 = strA0530;
                googleSignInAccount2.A0B = arrayListA072;
                googleSignInAccount2.A09 = strA0531;
                googleSignInAccount2.A0A = strA0532;
                zzawVar = googleSignInAccount2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                int iA0017 = C2HF.A00(parcel);
                ArrayList arrayListA073 = null;
                Account account2 = null;
                String strA0533 = null;
                String strA0534 = null;
                ArrayList arrayListA074 = null;
                String strA0535 = null;
                int iA0113 = 0;
                boolean zA0E13 = false;
                boolean zA0E14 = false;
                boolean zA0E15 = false;
                while (parcel.dataPosition() < iA0017) {
                    int i38 = parcel.readInt();
                    switch ((char) i38) {
                        case 1:
                            iA0113 = AbstractC44813L6s.A01(parcel, i38);
                            break;
                        case 2:
                            arrayListA073 = C2HF.A07(parcel, Scope.CREATOR, i38);
                            break;
                        case 3:
                            account2 = (Account) C2HF.A04(parcel, Account.CREATOR, i38);
                            break;
                        case 4:
                            zA0E13 = C2HF.A0E(parcel, i38);
                            break;
                        case 5:
                            zA0E14 = C2HF.A0E(parcel, i38);
                            break;
                        case 6:
                            zA0E15 = C2HF.A0E(parcel, i38);
                            break;
                        case 7:
                            strA0533 = C2HF.A05(parcel, i38);
                            break;
                        case '\b':
                            strA0534 = C2HF.A05(parcel, i38);
                            break;
                        case '\t':
                            arrayListA074 = C2HF.A07(parcel, GoogleSignInOptionsExtensionParcelable.CREATOR, i38);
                            break;
                        case '\n':
                            strA0535 = C2HF.A05(parcel, i38);
                            break;
                        default:
                            C2HF.A09(parcel, i38);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0017);
                Parcelable.Creator creator = GoogleSignInOptions.CREATOR;
                HashMap mapA0w = AnonymousClass001.A0w();
                if (arrayListA074 != null) {
                    Iterator it = arrayListA074.iterator();
                    while (it.hasNext()) {
                        GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable2 = (GoogleSignInOptionsExtensionParcelable) it.next();
                        mapA0w.put(Integer.valueOf(googleSignInOptionsExtensionParcelable2.A01), googleSignInOptionsExtensionParcelable2);
                    }
                }
                addressFormFieldsConfig = new GoogleSignInOptions(account2, strA0533, strA0534, strA0535, arrayListA073, mapA0w, iA0113, zA0E13, zA0E14, zA0E15);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                int iA0018 = C2HF.A00(parcel);
                String strA0536 = "";
                GoogleSignInAccount googleSignInAccount3 = null;
                String strA0j2 = "";
                while (parcel.dataPosition() < iA0018) {
                    int i39 = parcel.readInt();
                    char c7 = (char) i39;
                    if (c7 == 4) {
                        strA0536 = C2HF.A05(parcel, i39);
                    } else if (c7 != 7) {
                        strA0j2 = AbstractC44814L6t.A0j(parcel, strA0j2, c7, 8, i39);
                    } else {
                        googleSignInAccount3 = (GoogleSignInAccount) C2HF.A04(parcel, GoogleSignInAccount.CREATOR, i39);
                    }
                }
                C2HF.A08(parcel, iA0018);
                addressFormFieldsConfig = new SignInAccount(strA0536, googleSignInAccount3, strA0j2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                int iA0019 = C2HF.A00(parcel);
                byte[] bArrA0F2 = null;
                String strA0g3 = null;
                while (parcel.dataPosition() < iA0019) {
                    int i40 = parcel.readInt();
                    char c8 = (char) i40;
                    if (c8 != 1) {
                        strA0g3 = AbstractC44815L6u.A0g(parcel, strA0g3, c8, i40);
                    } else {
                        bArrA0F2 = C2HF.A0F(parcel, i40);
                    }
                }
                C2HF.A08(parcel, iA0019);
                RetrieveBytesResponse.BlockstoreData blockstoreData = new RetrieveBytesResponse.BlockstoreData();
                blockstoreData.A01 = bArrA0F2;
                blockstoreData.A00 = strA0g3;
                zzawVar = blockstoreData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                int iA0020 = C2HF.A00(parcel);
                boolean zA1T = false;
                ArrayList arrayListA063 = null;
                while (parcel.dataPosition() < iA0020) {
                    int i41 = parcel.readInt();
                    char c9 = (char) i41;
                    if (c9 != 1) {
                        zA1T = AbstractC44814L6t.A1T(parcel, c9, 2, i41, zA1T);
                    } else {
                        arrayListA063 = C2HF.A06(parcel, i41);
                    }
                }
                C2HF.A08(parcel, iA0020);
                addressFormFieldsConfig = new RetrieveBytesRequest(arrayListA063, zA1T);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                int iA0021 = C2HF.A00(parcel);
                Bundle bundleA023 = null;
                ArrayList arrayListA075 = null;
                while (parcel.dataPosition() < iA0021) {
                    int i42 = parcel.readInt();
                    char c10 = (char) i42;
                    if (c10 == 1) {
                        bundleA023 = C2HF.A02(parcel, i42);
                    } else if (c10 != 2) {
                        C2HF.A09(parcel, i42);
                    } else {
                        arrayListA075 = C2HF.A07(parcel, RetrieveBytesResponse.BlockstoreData.CREATOR, i42);
                    }
                }
                C2HF.A08(parcel, iA0021);
                RetrieveBytesResponse retrieveBytesResponse = new RetrieveBytesResponse();
                retrieveBytesResponse.A00 = bundleA023;
                retrieveBytesResponse.A01 = arrayListA075;
                HashMap mapA0w2 = AnonymousClass001.A0w();
                Iterator it2 = arrayListA075.iterator();
                while (it2.hasNext()) {
                    RetrieveBytesResponse.BlockstoreData blockstoreData2 = (RetrieveBytesResponse.BlockstoreData) it2.next();
                    mapA0w2.put(blockstoreData2.A00, blockstoreData2);
                }
                retrieveBytesResponse.A02 = mapA0w2;
                zzawVar = retrieveBytesResponse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                int iA0022 = C2HF.A00(parcel);
                String strA0j3 = "com.google.android.gms.auth.blockstore.DEFAULT_BYTES_DATA_KEY";
                boolean zA0E16 = false;
                byte[] bArrA0F3 = null;
                while (parcel.dataPosition() < iA0022) {
                    int i43 = parcel.readInt();
                    char c11 = (char) i43;
                    if (c11 == 1) {
                        bArrA0F3 = C2HF.A0F(parcel, i43);
                    } else if (c11 != 2) {
                        strA0j3 = AbstractC44814L6t.A0j(parcel, strA0j3, c11, 3, i43);
                    } else {
                        zA0E16 = C2HF.A0E(parcel, i43);
                    }
                }
                C2HF.A08(parcel, iA0022);
                StoreBytesData storeBytesData = new StoreBytesData();
                storeBytesData.A02 = bArrA0F3;
                storeBytesData.A01 = zA0E16;
                storeBytesData.A00 = strA0j3;
                zzawVar = storeBytesData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                int iA0023 = C2HF.A00(parcel);
                Long lA0a = null;
                String strA0537 = null;
                ArrayList arrayListA064 = null;
                String strA0538 = null;
                int iA0114 = 0;
                boolean zA0E17 = false;
                boolean zA0E18 = false;
                while (parcel.dataPosition() < iA0023) {
                    int i44 = parcel.readInt();
                    switch ((char) i44) {
                        case 1:
                            iA0114 = AbstractC44813L6s.A01(parcel, i44);
                            break;
                        case 2:
                            strA0537 = C2HF.A05(parcel, i44);
                            break;
                        case 3:
                            int iA0115 = C2HF.A01(parcel, i44);
                            if (iA0115 == 0) {
                                lA0a = null;
                                break;
                            } else {
                                C2HF.A0C(parcel, iA0115, 8);
                                lA0a = C18O.A0a(parcel);
                                break;
                            }
                        case 4:
                            zA0E17 = C2HF.A0E(parcel, i44);
                            break;
                        case 5:
                            zA0E18 = C2HF.A0E(parcel, i44);
                            break;
                        case 6:
                            arrayListA064 = C2HF.A06(parcel, i44);
                            break;
                        case 7:
                            strA0538 = C2HF.A05(parcel, i44);
                            break;
                        default:
                            C2HF.A09(parcel, i44);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0023);
                TokenData tokenData = new TokenData();
                tokenData.A00 = iA0114;
                C1ZW.A04(strA0537);
                tokenData.A02 = strA0537;
                tokenData.A01 = lA0a;
                tokenData.A05 = zA0E17;
                tokenData.A06 = zA0E18;
                tokenData.A04 = arrayListA064;
                tokenData.A03 = strA0538;
                zzawVar = tokenData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                int iA0024 = C2HF.A00(parcel);
                String strA0g4 = null;
                int iA0116 = 0;
                while (parcel.dataPosition() < iA0024) {
                    int i45 = parcel.readInt();
                    char c12 = (char) i45;
                    if (c12 != 1) {
                        strA0g4 = AbstractC44815L6u.A0g(parcel, strA0g4, c12, i45);
                    } else {
                        iA0116 = AbstractC44813L6s.A01(parcel, i45);
                    }
                }
                C2HF.A08(parcel, iA0024);
                Scope scope = new Scope();
                C1ZW.A06(strA0g4, C18M.A00(2098));
                scope.A00 = iA0116;
                scope.A01 = strA0g4;
                zzawVar = scope;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                int iA0025 = C2HF.A00(parcel);
                String[] strArrA0H = null;
                CursorWindow[] cursorWindowArr = null;
                Bundle bundleA024 = null;
                int iA0117 = 0;
                int iA0118 = 0;
                while (parcel.dataPosition() < iA0025) {
                    int i46 = parcel.readInt();
                    char c13 = (char) i46;
                    if (c13 == 1) {
                        strArrA0H = C2HF.A0H(parcel, i46);
                    } else if (c13 == 2) {
                        cursorWindowArr = (CursorWindow[]) C2HF.A0G(parcel, CursorWindow.CREATOR, i46);
                    } else if (c13 == 3) {
                        iA0118 = AbstractC44813L6s.A01(parcel, i46);
                    } else if (c13 == 4) {
                        bundleA024 = C2HF.A02(parcel, i46);
                    } else if (c13 != '\u03e8') {
                        C2HF.A09(parcel, i46);
                    } else {
                        iA0117 = AbstractC44813L6s.A01(parcel, i46);
                    }
                }
                C2HF.A08(parcel, iA0025);
                DataHolder dataHolder = new DataHolder(bundleA024, cursorWindowArr, strArrA0H, iA0117, iA0118);
                dataHolder.A01 = C18N.A0G();
                int i47 = 0;
                while (true) {
                    String[] strArr = dataHolder.A08;
                    if (i47 < strArr.length) {
                        dataHolder.A01.putInt(strArr[i47], i47);
                        i47++;
                    } else {
                        CursorWindow[] cursorWindowArr2 = dataHolder.A07;
                        int length = cursorWindowArr2.length;
                        dataHolder.A03 = new int[length];
                        int numRows = 0;
                        for (int i48 = 0; i48 < length; i48++) {
                            dataHolder.A03[i48] = numRows;
                            numRows += cursorWindowArr2[i48].getNumRows() - (numRows - cursorWindowArr2[i48].getStartPosition());
                        }
                        dataHolder.A00 = numRows;
                        addressFormFieldsConfig = dataHolder;
                        synchronized (AnonymousClass085.A00) {
                        }
                    }
                }
                break;
            case 69:
                int iA0026 = C2HF.A00(parcel);
                String strA0g5 = null;
                int iA0119 = 0;
                while (parcel.dataPosition() < iA0026) {
                    int i49 = parcel.readInt();
                    char c14 = (char) i49;
                    if (c14 != 1) {
                        strA0g5 = AbstractC44815L6u.A0g(parcel, strA0g5, c14, i49);
                    } else {
                        iA0119 = AbstractC44813L6s.A01(parcel, i49);
                    }
                }
                C2HF.A08(parcel, iA0026);
                ClientIdentity clientIdentity = new ClientIdentity();
                clientIdentity.A00 = iA0119;
                clientIdentity.A01 = strA0g5;
                zzawVar = clientIdentity;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                int iA0027 = C2HF.A00(parcel);
                ArrayList arrayListA076 = null;
                int iA0120 = 0;
                while (parcel.dataPosition() < iA0027) {
                    int i50 = parcel.readInt();
                    char c15 = (char) i50;
                    if (c15 == 1) {
                        iA0120 = AbstractC44813L6s.A01(parcel, i50);
                    } else if (c15 != 2) {
                        C2HF.A09(parcel, i50);
                    } else {
                        arrayListA076 = C2HF.A07(parcel, MethodInvocation.CREATOR, i50);
                    }
                }
                C2HF.A08(parcel, iA0027);
                addressFormFieldsConfig = new TelemetryData(arrayListA076, iA0120);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                int iA0028 = C2HF.A00(parcel);
                String strA0539 = null;
                String strA0540 = null;
                long jA062 = 0;
                long jA063 = 0;
                int iA0121 = 0;
                int iA0122 = 0;
                int iA0123 = 0;
                int iA0124 = 0;
                int iA0125 = -1;
                while (parcel.dataPosition() < iA0028) {
                    int i51 = parcel.readInt();
                    switch ((char) i51) {
                        case 1:
                            iA0121 = AbstractC44813L6s.A01(parcel, i51);
                            break;
                        case 2:
                            iA0122 = AbstractC44813L6s.A01(parcel, i51);
                            break;
                        case 3:
                            iA0123 = AbstractC44813L6s.A01(parcel, i51);
                            break;
                        case 4:
                            jA062 = AbstractC44814L6t.A06(parcel, i51);
                            break;
                        case 5:
                            jA063 = AbstractC44814L6t.A06(parcel, i51);
                            break;
                        case 6:
                            strA0539 = C2HF.A05(parcel, i51);
                            break;
                        case 7:
                            strA0540 = C2HF.A05(parcel, i51);
                            break;
                        case '\b':
                            iA0124 = AbstractC44813L6s.A01(parcel, i51);
                            break;
                        case '\t':
                            iA0125 = AbstractC44813L6s.A01(parcel, i51);
                            break;
                        default:
                            C2HF.A09(parcel, i51);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0028);
                MethodInvocation methodInvocation = new MethodInvocation();
                methodInvocation.A00 = iA0121;
                methodInvocation.A01 = iA0122;
                methodInvocation.A02 = iA0123;
                methodInvocation.A05 = jA062;
                methodInvocation.A06 = jA063;
                methodInvocation.A07 = strA0539;
                methodInvocation.A08 = strA0540;
                methodInvocation.A03 = iA0124;
                methodInvocation.A04 = iA0125;
                zzawVar = methodInvocation;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                int iA0029 = C2HF.A00(parcel);
                Account account3 = null;
                GoogleSignInAccount googleSignInAccount4 = null;
                int iA0126 = 0;
                int iA0127 = 0;
                while (parcel.dataPosition() < iA0029) {
                    int i52 = parcel.readInt();
                    char c16 = (char) i52;
                    if (c16 == 1) {
                        iA0126 = AbstractC44813L6s.A01(parcel, i52);
                    } else if (c16 == 2) {
                        account3 = (Account) C2HF.A04(parcel, Account.CREATOR, i52);
                    } else if (c16 == 3) {
                        iA0127 = AbstractC44813L6s.A01(parcel, i52);
                    } else if (c16 != 4) {
                        C2HF.A09(parcel, i52);
                    } else {
                        googleSignInAccount4 = (GoogleSignInAccount) C2HF.A04(parcel, GoogleSignInAccount.CREATOR, i52);
                    }
                }
                C2HF.A08(parcel, iA0029);
                zat zatVar = new zat();
                zatVar.A00 = iA0126;
                zatVar.A02 = account3;
                zatVar.A01 = iA0127;
                zatVar.A03 = googleSignInAccount4;
                zzawVar = zatVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                int iA0030 = C2HF.A00(parcel);
                IBinder iBinderA03 = null;
                ConnectionResult connectionResult = null;
                int iA0128 = 0;
                boolean zA0E19 = false;
                boolean zA1T2 = false;
                while (parcel.dataPosition() < iA0030) {
                    int i53 = parcel.readInt();
                    char c17 = (char) i53;
                    if (c17 == 1) {
                        iA0128 = AbstractC44813L6s.A01(parcel, i53);
                    } else if (c17 == 2) {
                        iBinderA03 = C2HF.A03(parcel, i53);
                    } else if (c17 == 3) {
                        connectionResult = (ConnectionResult) C2HF.A04(parcel, ConnectionResult.CREATOR, i53);
                    } else if (c17 != 4) {
                        zA1T2 = AbstractC44814L6t.A1T(parcel, c17, 5, i53, zA1T2);
                    } else {
                        zA0E19 = C2HF.A0E(parcel, i53);
                    }
                }
                C2HF.A08(parcel, iA0030);
                zav zavVar = new zav();
                zavVar.A00 = iA0128;
                zavVar.A01 = iBinderA03;
                zavVar.A02 = connectionResult;
                zavVar.A03 = zA0E19;
                zavVar.A04 = zA1T2;
                zzawVar = zavVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                int iA0031 = C2HF.A00(parcel);
                ArrayList arrayListA077 = null;
                String strA0541 = null;
                String strA0j4 = null;
                boolean zA0E20 = false;
                while (parcel.dataPosition() < iA0031) {
                    int i54 = parcel.readInt();
                    char c18 = (char) i54;
                    if (c18 == 1) {
                        arrayListA077 = C2HF.A07(parcel, Feature.CREATOR, i54);
                    } else if (c18 == 2) {
                        zA0E20 = C2HF.A0E(parcel, i54);
                    } else if (c18 != 3) {
                        strA0j4 = AbstractC44814L6t.A0j(parcel, strA0j4, c18, 4, i54);
                    } else {
                        strA0541 = C2HF.A05(parcel, i54);
                    }
                }
                C2HF.A08(parcel, iA0031);
                ApiFeatureRequest apiFeatureRequest = new ApiFeatureRequest();
                C1ZW.A02(arrayListA077);
                apiFeatureRequest.A02 = arrayListA077;
                apiFeatureRequest.A03 = zA0E20;
                apiFeatureRequest.A00 = strA0541;
                apiFeatureRequest.A01 = strA0j4;
                zzawVar = apiFeatureRequest;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                int iA0032 = C2HF.A00(parcel);
                boolean zA0E21 = false;
                int iA0129 = 0;
                while (parcel.dataPosition() < iA0032) {
                    int i55 = parcel.readInt();
                    char c19 = (char) i55;
                    if (c19 == 1) {
                        zA0E21 = C2HF.A0E(parcel, i55);
                    } else if (c19 != 2) {
                        C2HF.A09(parcel, i55);
                    } else {
                        iA0129 = AbstractC44813L6s.A01(parcel, i55);
                    }
                }
                C2HF.A08(parcel, iA0032);
                ModuleAvailabilityResponse moduleAvailabilityResponse = new ModuleAvailabilityResponse();
                moduleAvailabilityResponse.A01 = zA0E21;
                moduleAvailabilityResponse.A00 = iA0129;
                zzawVar = moduleAvailabilityResponse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                int iA0033 = C2HF.A00(parcel);
                PendingIntent pendingIntentA003 = null;
                while (parcel.dataPosition() < iA0033) {
                    pendingIntentA003 = A00(pendingIntentA003, parcel);
                }
                C2HF.A08(parcel, iA0033);
                ModuleInstallIntentResponse moduleInstallIntentResponse = new ModuleInstallIntentResponse();
                moduleInstallIntentResponse.A00 = pendingIntentA003;
                zzawVar = moduleInstallIntentResponse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                int iA0034 = C2HF.A00(parcel);
                int iA0130 = 0;
                boolean zA1T3 = false;
                while (parcel.dataPosition() < iA0034) {
                    int i56 = parcel.readInt();
                    char c20 = (char) i56;
                    if (c20 != 1) {
                        zA1T3 = AbstractC44814L6t.A1T(parcel, c20, 2, i56, zA1T3);
                    } else {
                        iA0130 = AbstractC44813L6s.A01(parcel, i56);
                    }
                }
                C2HF.A08(parcel, iA0034);
                ModuleInstallResponse moduleInstallResponse = new ModuleInstallResponse();
                moduleInstallResponse.A00 = iA0130;
                moduleInstallResponse.A01 = zA1T3;
                zzawVar = moduleInstallResponse;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                try {
                    addressFormFieldsConfig = Transport.A00(parcel.readString());
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (C46680MLi e) {
                    RuntimeException runtimeExceptionA0U = AnonymousClass001.A0U(e);
                    synchronized (AnonymousClass085.A00) {
                        throw runtimeExceptionA0U;
                    }
                }
                break;
            case 79:
                try {
                    addressFormFieldsConfig = Attachment.A00(parcel.readString());
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (MLj e2) {
                    RuntimeException runtimeExceptionA0U2 = AnonymousClass001.A0U(e2);
                    synchronized (AnonymousClass085.A00) {
                        throw runtimeExceptionA0U2;
                    }
                }
                break;
            case 80:
                int iA0035 = C2HF.A00(parcel);
                boolean zA1V2 = false;
                while (parcel.dataPosition() < iA0035) {
                    zA1V2 = AbstractC44815L6u.A1V(parcel, zA1V2);
                }
                C2HF.A08(parcel, iA0035);
                zzz zzzVar = new zzz();
                Boolean boolValueOf = Boolean.valueOf(zA1V2);
                C1ZW.A02(boolValueOf);
                zzzVar.A00 = boolValueOf.booleanValue();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzzVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                int iA0036 = C2HF.A00(parcel);
                long jA064 = 0;
                while (parcel.dataPosition() < iA0036) {
                    int i57 = parcel.readInt();
                    if (((char) i57) != 1) {
                        C2HF.A09(parcel, i57);
                    } else {
                        jA064 = AbstractC44814L6t.A06(parcel, i57);
                    }
                }
                C2HF.A08(parcel, iA0036);
                zzab zzabVar = new zzab();
                Long lValueOf = Long.valueOf(jA064);
                C1ZW.A02(lValueOf);
                zzabVar.A00 = lValueOf.longValue();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzabVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                int iA0037 = C2HF.A00(parcel);
                boolean zA1V3 = false;
                while (parcel.dataPosition() < iA0037) {
                    zA1V3 = AbstractC44815L6u.A1V(parcel, zA1V3);
                }
                C2HF.A08(parcel, iA0037);
                zzad zzadVar = new zzad();
                Boolean boolValueOf2 = Boolean.valueOf(zA1V3);
                C1ZW.A02(boolValueOf2);
                zzadVar.A00 = boolValueOf2.booleanValue();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzadVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                int iA0038 = C2HF.A00(parcel);
                boolean zA1V4 = false;
                while (parcel.dataPosition() < iA0038) {
                    zA1V4 = AbstractC44815L6u.A1V(parcel, zA1V4);
                }
                C2HF.A08(parcel, iA0038);
                GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = new GoogleThirdPartyPaymentExtension();
                googleThirdPartyPaymentExtension.A00 = zA1V4;
                zzawVar = googleThirdPartyPaymentExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                int iA0039 = C2HF.A00(parcel);
                String strA0j5 = null;
                while (parcel.dataPosition() < iA0039) {
                    int i58 = parcel.readInt();
                    strA0j5 = AbstractC44814L6t.A0j(parcel, strA0j5, (char) i58, 1, i58);
                }
                C2HF.A08(parcel, iA0039);
                zzag zzagVar = new zzag();
                C1ZW.A02(strA0j5);
                zzagVar.A00 = strA0j5;
                zzawVar = zzagVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                int iA0040 = C2HF.A00(parcel);
                byte[] bArrA0F4 = null;
                byte[] bArrA0F5 = null;
                byte[] bArrA0F6 = null;
                int iA0131 = 0;
                while (parcel.dataPosition() < iA0040) {
                    int i59 = parcel.readInt();
                    char c21 = (char) i59;
                    if (c21 == 1) {
                        bArrA0F4 = C2HF.A0F(parcel, i59);
                    } else if (c21 == 2) {
                        bArrA0F5 = C2HF.A0F(parcel, i59);
                    } else if (c21 == 3) {
                        bArrA0F6 = C2HF.A0F(parcel, i59);
                    } else if (c21 != 4) {
                        C2HF.A09(parcel, i59);
                    } else {
                        iA0131 = AbstractC44814L6t.A01(parcel, i59);
                    }
                }
                C2HF.A08(parcel, iA0040);
                PMQ pmqA01 = bArrA0F4 == null ? null : RKU.A01(bArrA0F4, bArrA0F4.length);
                PMQ pmqA012 = bArrA0F5 == null ? null : RKU.A01(bArrA0F5, bArrA0F5.length);
                PMQ pmqA013 = bArrA0F6 != null ? RKU.A01(bArrA0F6, bArrA0F6.length) : null;
                zzai zzaiVar = new zzai();
                zzaiVar.A01 = pmqA01;
                zzaiVar.A02 = pmqA012;
                zzaiVar.A03 = pmqA013;
                zzaiVar.A00 = iA0131;
                zzawVar = zzaiVar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                int iA0041 = C2HF.A00(parcel);
                while (true) {
                    byte[][] bArr = null;
                    while (parcel.dataPosition() < iA0041) {
                        int i60 = parcel.readInt();
                        if (((char) i60) != 1) {
                            C2HF.A09(parcel, i60);
                        } else {
                            int iA0132 = C2HF.A01(parcel, i60);
                            int iDataPosition = parcel.dataPosition();
                            if (iA0132 != 0) {
                                int i61 = parcel.readInt();
                                bArr = new byte[i61][];
                                for (int i62 = 0; i62 < i61; i62++) {
                                    bArr[i62] = parcel.createByteArray();
                                }
                                parcel.setDataPosition(iDataPosition + iA0132);
                            }
                        }
                    }
                    C2HF.A08(parcel, iA0041);
                    addressFormFieldsConfig = new zzak(bArr);
                    synchronized (AnonymousClass085.A00) {
                    }
                }
                break;
            case 87:
                int iA0042 = C2HF.A00(parcel);
                PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = null;
                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = null;
                byte[] bArrA0F7 = null;
                ArrayList arrayListA078 = null;
                Double dValueOf = null;
                ArrayList arrayListA079 = null;
                AuthenticatorSelectionCriteria authenticatorSelectionCriteria = null;
                Integer numA0W2 = null;
                TokenBinding tokenBinding = null;
                String strA0542 = null;
                AuthenticationExtensions authenticationExtensions = null;
                String strA0543 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < iA0042) {
                    int i63 = parcel.readInt();
                    switch ((char) i63) {
                        case 2:
                            publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) C2HF.A04(parcel, PublicKeyCredentialRpEntity.CREATOR, i63);
                            break;
                        case 3:
                            publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) C2HF.A04(parcel, PublicKeyCredentialUserEntity.CREATOR, i63);
                            break;
                        case 4:
                            bArrA0F7 = C2HF.A0F(parcel, i63);
                            break;
                        case 5:
                            arrayListA078 = C2HF.A07(parcel, PublicKeyCredentialParameters.CREATOR, i63);
                            break;
                        case 6:
                            int iA0133 = C2HF.A01(parcel, i63);
                            if (iA0133 == 0) {
                                dValueOf = null;
                                break;
                            } else {
                                C2HF.A0C(parcel, iA0133, 8);
                                dValueOf = Double.valueOf(parcel.readDouble());
                                break;
                            }
                        case 7:
                            arrayListA079 = C2HF.A07(parcel, PublicKeyCredentialDescriptor.CREATOR, i63);
                            break;
                        case '\b':
                            authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) C2HF.A04(parcel, AuthenticatorSelectionCriteria.CREATOR, i63);
                            break;
                        case '\t':
                            int iA0134 = C2HF.A01(parcel, i63);
                            if (iA0134 == 0) {
                                numA0W2 = null;
                                break;
                            } else {
                                C2HF.A0C(parcel, iA0134, 4);
                                numA0W2 = AbstractC93744aC.A0W(parcel);
                                break;
                            }
                        case '\n':
                            tokenBinding = (TokenBinding) C2HF.A04(parcel, TokenBinding.CREATOR, i63);
                            break;
                        case 11:
                            strA0542 = C2HF.A05(parcel, i63);
                            break;
                        case '\f':
                            authenticationExtensions = (AuthenticationExtensions) C2HF.A04(parcel, AuthenticationExtensions.CREATOR, i63);
                            break;
                        case '\r':
                            strA0543 = C2HF.A05(parcel, i63);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) C2HF.A04(parcel, ResultReceiver.CREATOR, i63);
                            break;
                        default:
                            C2HF.A09(parcel, i63);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0042);
                addressFormFieldsConfig = new PublicKeyCredentialCreationOptions(resultReceiver, authenticationExtensions, authenticatorSelectionCriteria, publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, tokenBinding, dValueOf, numA0W2, strA0542, strA0543, arrayListA078, arrayListA079, bArrA0F7);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                int iA0043 = C2HF.A00(parcel);
                String strA0544 = null;
                String strA0545 = null;
                byte[] bArrA0F8 = null;
                AuthenticatorAttestationResponse authenticatorAttestationResponse = null;
                AuthenticatorAssertionResponse authenticatorAssertionResponse = null;
                AuthenticatorErrorResponse authenticatorErrorResponse = null;
                AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = null;
                String strA0546 = null;
                while (parcel.dataPosition() < iA0043) {
                    int i64 = parcel.readInt();
                    switch ((char) i64) {
                        case 1:
                            strA0544 = C2HF.A05(parcel, i64);
                            break;
                        case 2:
                            strA0545 = C2HF.A05(parcel, i64);
                            break;
                        case 3:
                            bArrA0F8 = C2HF.A0F(parcel, i64);
                            break;
                        case 4:
                            authenticatorAttestationResponse = (AuthenticatorAttestationResponse) C2HF.A04(parcel, AuthenticatorAttestationResponse.CREATOR, i64);
                            break;
                        case 5:
                            authenticatorAssertionResponse = (AuthenticatorAssertionResponse) C2HF.A04(parcel, AuthenticatorAssertionResponse.CREATOR, i64);
                            break;
                        case 6:
                            authenticatorErrorResponse = (AuthenticatorErrorResponse) C2HF.A04(parcel, AuthenticatorErrorResponse.CREATOR, i64);
                            break;
                        case 7:
                            authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) C2HF.A04(parcel, AuthenticationExtensionsClientOutputs.CREATOR, i64);
                            break;
                        case '\b':
                            strA0546 = C2HF.A05(parcel, i64);
                            break;
                        case '\t':
                            C2HF.A05(parcel, i64);
                            break;
                        default:
                            C2HF.A09(parcel, i64);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0043);
                PMQ pmqA014 = bArrA0F8 == null ? null : RKU.A01(bArrA0F8, bArrA0F8.length);
                PublicKeyCredential publicKeyCredential2 = new PublicKeyCredential();
                boolean z2 = true;
                if (authenticatorAttestationResponse != null) {
                    if (authenticatorAssertionResponse == null) {
                        if (authenticatorErrorResponse == null) {
                            z = true;
                        }
                        C1ZW.A08(z, "Must provide a response object.");
                        if (authenticatorErrorResponse == null && (strA0544 == null || pmqA014 == null)) {
                            z2 = false;
                        }
                        C1ZW.A08(z2, "Must provide id and rawId if not an error response.");
                        publicKeyCredential2.A05 = strA0544;
                        publicKeyCredential2.A06 = strA0545;
                        publicKeyCredential2.A04 = pmqA014;
                        publicKeyCredential2.A02 = authenticatorAttestationResponse;
                        publicKeyCredential2.A01 = authenticatorAssertionResponse;
                        publicKeyCredential2.A03 = authenticatorErrorResponse;
                        publicKeyCredential2.A00 = authenticationExtensionsClientOutputs;
                        publicKeyCredential2.A07 = strA0546;
                        zzawVar = publicKeyCredential2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        addressFormFieldsConfig = zzawVar;
                    }
                    z = false;
                    C1ZW.A08(z, "Must provide a response object.");
                    if (authenticatorErrorResponse == null) {
                        z2 = false;
                    }
                    C1ZW.A08(z2, "Must provide id and rawId if not an error response.");
                    publicKeyCredential2.A05 = strA0544;
                    publicKeyCredential2.A06 = strA0545;
                    publicKeyCredential2.A04 = pmqA014;
                    publicKeyCredential2.A02 = authenticatorAttestationResponse;
                    publicKeyCredential2.A01 = authenticatorAssertionResponse;
                    publicKeyCredential2.A03 = authenticatorErrorResponse;
                    publicKeyCredential2.A00 = authenticationExtensionsClientOutputs;
                    publicKeyCredential2.A07 = strA0546;
                    zzawVar = publicKeyCredential2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    addressFormFieldsConfig = zzawVar;
                } else {
                    if (authenticatorAssertionResponse == null) {
                        if (authenticatorErrorResponse == null) {
                            z = false;
                        }
                    }
                    C1ZW.A08(z, "Must provide a response object.");
                    if (authenticatorErrorResponse == null) {
                    }
                    C1ZW.A08(z2, "Must provide id and rawId if not an error response.");
                    publicKeyCredential2.A05 = strA0544;
                    publicKeyCredential2.A06 = strA0545;
                    publicKeyCredential2.A04 = pmqA014;
                    publicKeyCredential2.A02 = authenticatorAttestationResponse;
                    publicKeyCredential2.A01 = authenticatorAssertionResponse;
                    publicKeyCredential2.A03 = authenticatorErrorResponse;
                    publicKeyCredential2.A00 = authenticationExtensionsClientOutputs;
                    publicKeyCredential2.A07 = strA0546;
                    zzawVar = publicKeyCredential2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    addressFormFieldsConfig = zzawVar;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                int iA0044 = C2HF.A00(parcel);
                String strA0547 = null;
                byte[] bArrA0F9 = null;
                ArrayList arrayListA0710 = null;
                while (parcel.dataPosition() < iA0044) {
                    int i65 = parcel.readInt();
                    char c22 = (char) i65;
                    if (c22 == 2) {
                        strA0547 = C2HF.A05(parcel, i65);
                    } else if (c22 == 3) {
                        bArrA0F9 = C2HF.A0F(parcel, i65);
                    } else if (c22 != 4) {
                        C2HF.A09(parcel, i65);
                    } else {
                        arrayListA0710 = C2HF.A07(parcel, Transport.CREATOR, i65);
                    }
                }
                C2HF.A08(parcel, iA0044);
                addressFormFieldsConfig = new PublicKeyCredentialDescriptor(bArrA0F9, strA0547, arrayListA0710);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                int iA0045 = C2HF.A00(parcel);
                String strA0548 = null;
                Integer numA0W3 = null;
                while (parcel.dataPosition() < iA0045) {
                    int i66 = parcel.readInt();
                    char c23 = (char) i66;
                    if (c23 == 2) {
                        strA0548 = C2HF.A05(parcel, i66);
                    } else if (c23 != 3) {
                        C2HF.A09(parcel, i66);
                    } else {
                        int iA0135 = C2HF.A01(parcel, i66);
                        if (iA0135 == 0) {
                            numA0W3 = null;
                        } else {
                            C2HF.A0C(parcel, iA0135, 4);
                            numA0W3 = AbstractC93744aC.A0W(parcel);
                        }
                    }
                }
                C2HF.A08(parcel, iA0045);
                addressFormFieldsConfig = new PublicKeyCredentialParameters(strA0548, numA0W3.intValue());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                int iA0046 = C2HF.A00(parcel);
                byte[] bArrA0F10 = null;
                Double dValueOf2 = null;
                String strA0549 = null;
                ArrayList arrayListA0711 = null;
                Integer numA0W4 = null;
                TokenBinding tokenBinding2 = null;
                String strA0550 = null;
                AuthenticationExtensions authenticationExtensions2 = null;
                Long lA0a2 = null;
                String strA0551 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < iA0046) {
                    int i67 = parcel.readInt();
                    switch ((char) i67) {
                        case 2:
                            bArrA0F10 = C2HF.A0F(parcel, i67);
                            break;
                        case 3:
                            int iA0136 = C2HF.A01(parcel, i67);
                            if (iA0136 == 0) {
                                dValueOf2 = null;
                                break;
                            } else {
                                C2HF.A0C(parcel, iA0136, 8);
                                dValueOf2 = Double.valueOf(parcel.readDouble());
                                break;
                            }
                        case 4:
                            strA0549 = C2HF.A05(parcel, i67);
                            break;
                        case 5:
                            arrayListA0711 = C2HF.A07(parcel, PublicKeyCredentialDescriptor.CREATOR, i67);
                            break;
                        case 6:
                            int iA0137 = C2HF.A01(parcel, i67);
                            if (iA0137 == 0) {
                                numA0W4 = null;
                                break;
                            } else {
                                C2HF.A0C(parcel, iA0137, 4);
                                numA0W4 = AbstractC93744aC.A0W(parcel);
                                break;
                            }
                        case 7:
                            tokenBinding2 = (TokenBinding) C2HF.A04(parcel, TokenBinding.CREATOR, i67);
                            break;
                        case '\b':
                            strA0550 = C2HF.A05(parcel, i67);
                            break;
                        case '\t':
                            authenticationExtensions2 = (AuthenticationExtensions) C2HF.A04(parcel, AuthenticationExtensions.CREATOR, i67);
                            break;
                        case '\n':
                            int iA0138 = C2HF.A01(parcel, i67);
                            if (iA0138 == 0) {
                                lA0a2 = null;
                                break;
                            } else {
                                C2HF.A0C(parcel, iA0138, 8);
                                lA0a2 = C18O.A0a(parcel);
                                break;
                            }
                        case 11:
                            strA0551 = C2HF.A05(parcel, i67);
                            break;
                        case '\f':
                            resultReceiver2 = (ResultReceiver) C2HF.A04(parcel, ResultReceiver.CREATOR, i67);
                            break;
                        default:
                            C2HF.A09(parcel, i67);
                            break;
                    }
                }
                C2HF.A08(parcel, iA0046);
                PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = new PublicKeyCredentialRequestOptions();
                publicKeyCredentialRequestOptions.A00 = resultReceiver2;
                if (strA0551 != null) {
                    O39.A01.A00.DNf();
                    NC8.A0A.DNf();
                    throw C0RU.createAndThrow();
                }
                C1ZW.A02(bArrA0F10);
                publicKeyCredentialRequestOptions.A09 = bArrA0F10;
                publicKeyCredentialRequestOptions.A04 = dValueOf2;
                C1ZW.A02(strA0549);
                publicKeyCredentialRequestOptions.A07 = strA0549;
                publicKeyCredentialRequestOptions.A08 = arrayListA0711;
                publicKeyCredentialRequestOptions.A05 = numA0W4;
                publicKeyCredentialRequestOptions.A02 = tokenBinding2;
                publicKeyCredentialRequestOptions.A06 = lA0a2;
                if (strA0550 != null) {
                    try {
                        publicKeyCredentialRequestOptions.A03 = UserVerificationRequirement.A00(strA0550);
                    } catch (C46686MLq e3) {
                        throw new IllegalArgumentException(e3);
                    }
                }
                publicKeyCredentialRequestOptions.A01 = authenticationExtensions2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = publicKeyCredentialRequestOptions;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                int iA0047 = C2HF.A00(parcel);
                String strA0552 = null;
                String strA0553 = null;
                String strA0j6 = null;
                while (parcel.dataPosition() < iA0047) {
                    int i68 = parcel.readInt();
                    char c24 = (char) i68;
                    if (c24 == 2) {
                        strA0552 = C2HF.A05(parcel, i68);
                    } else if (c24 != 3) {
                        strA0j6 = AbstractC44814L6t.A0j(parcel, strA0j6, c24, 4, i68);
                    } else {
                        strA0553 = C2HF.A05(parcel, i68);
                    }
                }
                C2HF.A08(parcel, iA0047);
                addressFormFieldsConfig = new PublicKeyCredentialRpEntity(strA0552, strA0553, strA0j6);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                try {
                    addressFormFieldsConfig = PublicKeyCredentialType.A00(parcel.readString());
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (C46683MLn e4) {
                    RuntimeException runtimeExceptionA0U3 = AnonymousClass001.A0U(e4);
                    synchronized (AnonymousClass085.A00) {
                        throw runtimeExceptionA0U3;
                    }
                }
                break;
            case 94:
                int iA0048 = C2HF.A00(parcel);
                byte[] bArrA0F11 = null;
                String strA0554 = null;
                String strA0555 = null;
                String strA0j7 = null;
                while (parcel.dataPosition() < iA0048) {
                    int i69 = parcel.readInt();
                    char c25 = (char) i69;
                    if (c25 == 2) {
                        bArrA0F11 = C2HF.A0F(parcel, i69);
                    } else if (c25 == 3) {
                        strA0554 = C2HF.A05(parcel, i69);
                    } else if (c25 != 4) {
                        strA0j7 = AbstractC44814L6t.A0j(parcel, strA0j7, c25, 5, i69);
                    } else {
                        strA0555 = C2HF.A05(parcel, i69);
                    }
                }
                C2HF.A08(parcel, iA0048);
                addressFormFieldsConfig = new PublicKeyCredentialUserEntity(bArrA0F11, strA0554, strA0555, strA0j7);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                String string35 = parcel.readString();
                if (string35 == null) {
                    string35 = "";
                }
                try {
                    addressFormFieldsConfig = ResidentKeyRequirement.A00(string35);
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (C46684MLo e5) {
                    RuntimeException runtimeExceptionA0U4 = AnonymousClass001.A0U(e5);
                    synchronized (AnonymousClass085.A00) {
                        throw runtimeExceptionA0U4;
                    }
                }
                break;
            case 96:
                int iA0049 = C2HF.A00(parcel);
                String strA0j8 = null;
                while (parcel.dataPosition() < iA0049) {
                    int i70 = parcel.readInt();
                    strA0j8 = AbstractC44814L6t.A0j(parcel, strA0j8, (char) i70, 1, i70);
                }
                C2HF.A08(parcel, iA0049);
                zzaw zzawVar2 = new zzaw();
                zzawVar2.A00 = strA0j8;
                zzawVar = zzawVar2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                addressFormFieldsConfig = zzawVar;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                try {
                    addressFormFieldsConfig = TokenBinding.TokenBindingStatus.A00(parcel.readString());
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (C46685MLp e6) {
                    RuntimeException runtimeExceptionA0U5 = AnonymousClass001.A0U(e6);
                    synchronized (AnonymousClass085.A00) {
                        throw runtimeExceptionA0U5;
                    }
                }
                break;
            case 98:
                int iA0050 = C2HF.A00(parcel);
                String strA0556 = null;
                String strA0j9 = null;
                while (parcel.dataPosition() < iA0050) {
                    int i71 = parcel.readInt();
                    char c26 = (char) i71;
                    if (c26 != 2) {
                        strA0j9 = AbstractC44814L6t.A0j(parcel, strA0j9, c26, 3, i71);
                    } else {
                        strA0556 = C2HF.A05(parcel, i71);
                    }
                }
                C2HF.A08(parcel, iA0050);
                addressFormFieldsConfig = new TokenBinding(strA0556, strA0j9);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                try {
                    addressFormFieldsConfig = AttestationConveyancePreference.A00(parcel.readString());
                    synchronized (AnonymousClass085.A00) {
                    }
                } catch (C46681MLk e7) {
                    RuntimeException runtimeExceptionA0U6 = AnonymousClass001.A0U(e7);
                    synchronized (AnonymousClass085.A00) {
                        throw runtimeExceptionA0U6;
                    }
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2813$t) {
            case 0:
                return new ZeroOptinResult[i];
            case 1:
                return new ZeroOptoutResult[i];
            case 2:
                return new NotifyServerUserAckedParams[i];
            case 3:
                return new CurrencyAmount[i];
            case 4:
                return new ComponentLoggingData[i];
            case 5:
                return new AuthScreenStyle[i];
            case 6:
                return new CheckoutSetupKeyValue[i];
            case 7:
                return new FulfillmentOptions[i];
            case 8:
                return new PaymentReceiverInfo[i];
            case 9:
                return new PickupInfo[i];
            case 10:
                return new PriceInfo[i];
            case 11:
                return new PromoCodeList[i];
            case 12:
                return new ShippingOption[i];
            case 13:
                return new ShippingOptions[i];
            case 14:
                return new TransactionInfo[i];
            case 15:
                return new TextValidatorParams[i];
            case 16:
                return new AddressFormFieldsConfig[i];
            case 17:
                return new FormCountry[i];
            case 18:
                return new FormField[i];
            case 19:
                return new ClientSuppressionPolicy[i];
            case 20:
                return new FBPayLoggerData[i];
            case 21:
                return new LoggingContext[i];
            case 22:
                return new LoggingPolicy[i];
            case 23:
                return new LinkableTextParams[i];
            case 24:
                return new PaypalConsentLaunchParams[i];
            case 25:
                return new LinkParams[i];
            case 26:
                return new FBPayAddress[i];
            case 27:
                return new FbPayAdditionalField[i];
            case 28:
                return new FbPayBankAccount[i];
            case 29:
                return new FbPayCreditCard[i];
            case 30:
                return new FbPayNewCreditCardOption[i];
            case 31:
                return new FbPayNewPayPalOption[i];
            case 32:
                return new FbPayPayPal[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new FbPayPaymentDefaultInfo[i];
            case 34:
                return new FbPayPaymentMethod[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new FbPayShopPay[i];
            case 36:
                return new Address[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new CardDetails[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new Contact[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new Email[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new Phone[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new W3CCardDetail[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new Entry[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new SR2[i];
            case 44:
                return new AuthorizationRequest[i];
            case 45:
                return new AuthorizationResult[i];
            case 46:
                return new BeginSignInRequest[i];
            case 47:
                return new BeginSignInResult[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new GetSignInIntentRequest[i];
            case 49:
                return new BeginSignInRequest.GoogleIdTokenRequestOptions[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new BeginSignInRequest.PasskeyJsonRequestOptions[i];
            case 51:
                return new BeginSignInRequest.PasskeysRequestOptions[i];
            case 52:
                return new BeginSignInRequest.PasswordRequestOptions[i];
            case 53:
                return new SavePasswordRequest[i];
            case 54:
                return new SavePasswordResult[i];
            case 55:
                return new SignInCredential[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new SignInPassword[i];
            case 57:
                return new GoogleSignInOptionsExtensionParcelable[i];
            case 58:
                return new SignInConfiguration[i];
            case 59:
                return new GoogleSignInAccount[i];
            case 60:
                return new GoogleSignInOptions[i];
            case 61:
                return new SignInAccount[i];
            case 62:
                return new RetrieveBytesResponse.BlockstoreData[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new RetrieveBytesRequest[i];
            case 64:
                return new RetrieveBytesResponse[i];
            case 65:
                return new StoreBytesData[i];
            case 66:
                return new TokenData[i];
            case 67:
                return new Scope[i];
            case 68:
                return new DataHolder[i];
            case 69:
                return new ClientIdentity[i];
            case 70:
                return new TelemetryData[i];
            case 71:
                return new MethodInvocation[i];
            case 72:
                return new zat[i];
            case 73:
                return new zav[i];
            case 74:
                return new ApiFeatureRequest[i];
            case 75:
                return new ModuleAvailabilityResponse[i];
            case 76:
                return new ModuleInstallIntentResponse[i];
            case 77:
                return new ModuleInstallResponse[i];
            case 78:
                return new Transport[i];
            case 79:
                return new Attachment[i];
            case 80:
                return new zzz[i];
            case 81:
                return new zzab[i];
            case 82:
                return new zzad[i];
            case 83:
                return new GoogleThirdPartyPaymentExtension[i];
            case 84:
                return new zzag[i];
            case 85:
                return new zzai[i];
            case 86:
                return new zzak[i];
            case 87:
                return new PublicKeyCredentialCreationOptions[i];
            case 88:
                return new PublicKeyCredential[i];
            case 89:
                return new PublicKeyCredentialDescriptor[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new PublicKeyCredentialParameters[i];
            case 91:
                return new PublicKeyCredentialRequestOptions[i];
            case 92:
                return new PublicKeyCredentialRpEntity[i];
            case 93:
                return new PublicKeyCredentialType[i];
            case 94:
                return new PublicKeyCredentialUserEntity[i];
            case 95:
                return new ResidentKeyRequirement[i];
            case 96:
                return new zzaw[i];
            case 97:
                return new TokenBinding.TokenBindingStatus[i];
            case 98:
                return new TokenBinding[i];
            case 99:
                return new AttestationConveyancePreference[i];
            default:
                return C18N.A1Z();
        }
    }
}
