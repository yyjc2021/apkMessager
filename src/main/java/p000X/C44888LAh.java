package p000X;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.locale.Country;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;
import com.facebook.ipc.inspiration.model.zoomcrop.InspirationZoomCropParams;
import com.facebook.ipc.media.data.MediaData;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.musicpicker.models.MusicBeatModel;
import com.facebook.payments.checkout.configuration.model.bubble.BubbleComponent;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.form.model.PaymentsFormDecoratorParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.MediaGridTextLayoutParams;
import com.facebook.payments.p093ui.countdowntimer.model.PaymentsCountdownTimerParams;
import com.facebook.payments.p2p.util.P2pCardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.CardFormStyleParams;
import com.facebook.payments.paymentmethods.cardform.protocol.model.ValidatePaymentCardBinParams;
import com.facebook.payments.paymentmethods.cardform.protocol.model.ValidatePaymentCardBinResult;
import com.facebook.payments.paymentmethods.model.AdditionalFields;
import com.facebook.payments.paymentmethods.model.AltPayPaymentMethod;
import com.facebook.payments.paymentmethods.model.AltPayPricepoint;
import com.facebook.payments.paymentmethods.model.AltpayPaymentOption;
import com.facebook.payments.paymentmethods.model.BankAccount;
import com.facebook.payments.paymentmethods.model.BillingAddress;
import com.facebook.payments.paymentmethods.model.CardFormHeaderParams;
import com.facebook.payments.paymentmethods.model.CreditCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NetBankingMethod;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.NewNetBankingOption;
import com.facebook.payments.paymentmethods.model.NewPayPalOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;
import com.facebook.payments.paymentmethods.model.NewTopLevelNetBankingOption;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PayPalJwtToken;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.model.SendPaymentBankDetails;
import com.facebook.payments.paymentmethods.model.StoredValueAccountPaymentMethod;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsCoreClientData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerScreenFetcherParams;
import com.facebook.payments.paymentmethods.picker.protocol.GetPaymentMethodsInfoParams;
import com.facebook.payments.picker.model.PickerScreenAnalyticsParams;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.PickerScreenFetcherParams;
import com.facebook.payments.picker.model.PickerScreenStyle;
import com.facebook.payments.picker.model.PickerScreenStyleParams;
import com.facebook.payments.picker.model.ProductCoreClientData;
import com.facebook.payments.picker.model.ProductParcelableConfig;
import com.facebook.payments.picker.model.SimplePickerScreenFetcherParams;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import com.facebook.payments.shipping.addresspicker.ShippingAddressPickerRunTimeData;
import com.facebook.payments.shipping.addresspicker.ShippingCoreClientData;
import com.facebook.payments.shipping.addresspicker.ShippingPickerScreenConfig;
import com.facebook.payments.shipping.model.AddressFormConfig;
import com.facebook.payments.shipping.model.AddressFormField;
import com.facebook.payments.shipping.model.AddressFormFieldList;
import com.facebook.payments.shipping.model.MailingAddress;
import com.facebook.payments.shipping.model.PaymentsFormSelectFieldItem;
import com.facebook.payments.shipping.model.PaymentsFormValidationRule;
import com.facebook.payments.shipping.model.ShippingAddressFormInput;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.payments.shipping.model.ShippingOption;
import com.facebook.payments.shipping.model.ShippingParams;
import com.facebook.payments.shipping.model.ShippingSource;
import com.facebook.payments.shipping.model.ShippingStyle;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.payments.shipping.optionpicker.ShippingOptionPickerRunTimeData;
import com.facebook.payments.shipping.optionpicker.ShippingOptionPickerScreenConfig;
import com.facebook.payments.simplescreen.model.EditPayPalScreenExtraData;
import com.facebook.payments.simplescreen.model.PayPalConsentScreenExtraData;
import com.facebook.payments.simplescreen.model.PaymentsSimpleScreenParams;
import com.facebook.payments.simplescreen.model.SimpleScreenExtraData;
import com.facebook.payments.webview.model.PaymentsWebViewOnlinePaymentParams;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.facebook.photos.base.tagging.FaceBox;
import com.facebook.photos.base.tagging.FaceBoxStub;
import com.facebook.photos.base.tagging.Tag;
import com.facebook.photos.base.tagging.TagPoint;
import com.facebook.photos.base.tagging.TagTarget;
import com.facebook.photos.creativeediting.model.AIBackdropParams;
import com.facebook.photos.creativeediting.model.AiImagineParams;
import com.facebook.photos.creativeediting.model.CreativeEditingData;
import com.facebook.photos.creativeediting.model.DoodleParams;
import com.facebook.photos.creativeediting.model.ExternalShareParams;
import com.facebook.photos.creativeediting.model.MusicSaveParams;
import com.facebook.photos.creativeediting.model.MusicTrackParams;
import com.facebook.photos.creativeediting.model.OverlayParamsHolder;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import com.facebook.photos.creativeediting.model.RemixParams;
import com.facebook.photos.creativeediting.model.StickerParams;
import com.facebook.photos.creativeediting.model.StoryBackgroundGradientColor;
import com.facebook.photos.creativeediting.model.SwipeableParams;
import com.facebook.photos.creativeediting.model.TextParams;
import com.facebook.photos.creativeediting.model.VideoTrimParams;
import com.facebook.photos.creativeediting.model.audio.AudioClip;
import com.facebook.photos.creativeediting.model.audio.AudioTrackParams;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.facebook.photos.simplepicker.controller.data.model.Folder;
import com.facebook.photos.simplepicker.controller.data.model.GroupedFolders;
import com.facebook.photos.simplepicker.controller.data.model.GroupedFoldersFieldList;
import com.facebook.platform.common.action.PlatformAppCall;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.facebook.platform.opengraph.model.OpenGraphObject;
import com.facebook.platform.opengraph.server.GetRobotextPreviewMethod$Params;
import com.facebook.platform.opengraph.server.PublishOpenGraphActionMethod$Params;
import com.facebook.platform.opengraph.server.UploadStagingResourcePhotosOperation$Params;
import com.facebook.platform.server.protocol.GetAppNameMethod$Params;
import com.facebook.platform.server.protocol.GetAppPermissionsMethod$Params;
import com.facebook.platform.server.protocol.GetAppPermissionsMethod$Result;
import com.facebook.platform.server.protocol.GetCanonicalProfileIdsMethod$Params;
import com.facebook.platform.server.protocol.ProxiedAppMethodParams;
import com.facebook.platform.server.protocol.ResolveTaggableProfileIdsMethod$Params;
import com.facebook.platform.server.protocol.UploadStagingResourcePhotoMethod$Params;
import com.facebook.presence.api.model.ColorFilterGlobalSetting;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptPaginationInfo;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NotePromptResponseQueryResult;
import com.facebook.presence.api.model.Reaction;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tagging.model.TaggingProfile;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.fbpay.hub.paymentmethods.api.FbPayPaymentDefaultInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.LAh */
/* loaded from: classes9.dex */
public final class C44888LAh implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2680$t;

    public C44888LAh(int i) {
        this.f2680$t = i;
    }

    public static C44888LAh A00(int i) {
        return new C44888LAh(i);
    }

    public static void A01(RectF rectF, Parcel parcel) {
        rectF.left = parcel.readFloat();
        rectF.top = parcel.readFloat();
        rectF.right = parcel.readFloat();
        rectF.bottom = parcel.readFloat();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1505:0x1abd A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Object notePromptResponse;
        ArrayList arrayListA0u;
        ArrayList arrayListA0u2;
        UploadStagingResourcePhotoMethod$Params uploadStagingResourcePhotoMethod$Params;
        List listA0t;
        NotePromptResponseQueryResult notePromptResponseQueryResult;
        byte[] bArr;
        ArrayList arrayListA0t;
        ImmutableList immutableListCopyOf;
        ImmutableList immutableListCopyOf2;
        GroupedFoldersFieldList groupedFoldersFieldList;
        try {
        } catch (IOException unused) {
            notePromptResponse = null;
        }
        switch (this.f2680$t) {
            case 0:
                P2pCardFormParams p2pCardFormParams = new P2pCardFormParams();
                p2pCardFormParams.A02 = parcel.readString();
                p2pCardFormParams.A04 = parcel.readString();
                p2pCardFormParams.A01 = parcel.readString();
                p2pCardFormParams.A03 = parcel.readString();
                p2pCardFormParams.A05 = C51T.A0L(parcel);
                p2pCardFormParams.A00 = (CardFormCommonParams) C18O.A07(parcel, CardFormCommonParams.class);
                p2pCardFormParams.A08 = C51T.A0L(parcel);
                p2pCardFormParams.A09 = C51T.A0L(parcel);
                p2pCardFormParams.A07 = C51T.A0L(parcel);
                p2pCardFormParams.A06 = C51T.A0L(parcel);
                groupedFoldersFieldList = p2pCardFormParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                return notePromptResponse;
            case 1:
                CardFormAnalyticsParams cardFormAnalyticsParams = new CardFormAnalyticsParams();
                cardFormAnalyticsParams.A00 = parcel.readString();
                cardFormAnalyticsParams.paymentsLoggingSessionData = (PaymentsLoggingSessionData) C18O.A07(parcel, PaymentsLoggingSessionData.class);
                cardFormAnalyticsParams.paymentsFlowStep = (PaymentsFlowStep) C51T.A06(parcel, PaymentsFlowStep.class);
                groupedFoldersFieldList = cardFormAnalyticsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                CardFormCommonParams cardFormCommonParams = new CardFormCommonParams();
                cardFormCommonParams.cardFormStyle = (CardFormStyle) C51T.A06(parcel, CardFormStyle.class);
                cardFormCommonParams.cardFormAnalyticsParams = (CardFormAnalyticsParams) C18O.A07(parcel, CardFormAnalyticsParams.class);
                cardFormCommonParams.cardFormStyleParams = (CardFormStyleParams) C18O.A07(parcel, CardFormStyleParams.class);
                cardFormCommonParams.fbPaymentCard = (FbPaymentCard) C18O.A07(parcel, FbPaymentCard.class);
                cardFormCommonParams.paymentItemType = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                cardFormCommonParams.hideCountrySelector = C51T.A0L(parcel);
                cardFormCommonParams.showOnlyErroredFields = C51T.A0L(parcel);
                cardFormCommonParams.shouldNotSubmitFormOnDoneClick = C51T.A0L(parcel);
                cardFormCommonParams.A00 = (Country) C18O.A07(parcel, Country.class);
                cardFormCommonParams.newCreditCardOption = (NewCreditCardOption) C18O.A07(parcel, NewCreditCardOption.class);
                groupedFoldersFieldList = cardFormCommonParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                CardFormStyleParams cardFormStyleParams = new CardFormStyleParams();
                cardFormStyleParams.title = parcel.readString();
                cardFormStyleParams.saveButtonText = parcel.readString();
                cardFormStyleParams.paymentsDecoratorParams = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                cardFormStyleParams.showDeleteButton = C51T.A0L(parcel);
                cardFormStyleParams.showSubmitButton = C51T.A0L(parcel);
                cardFormStyleParams.hidePaymentsFormFooterView = C51T.A0L(parcel);
                cardFormStyleParams.hideLoadingState = C51T.A0L(parcel);
                cardFormStyleParams.hideCardIcon = C51T.A0L(parcel);
                cardFormStyleParams.enableHubTitleBar = C51T.A0L(parcel);
                cardFormStyleParams.shouldStripPadding = C51T.A0L(parcel);
                cardFormStyleParams.showCardholderNameField = C51T.A0L(parcel);
                groupedFoldersFieldList = cardFormStyleParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                ValidatePaymentCardBinParams validatePaymentCardBinParams = new ValidatePaymentCardBinParams();
                validatePaymentCardBinParams.A00 = parcel.readString();
                groupedFoldersFieldList = validatePaymentCardBinParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                ValidatePaymentCardBinResult validatePaymentCardBinResult = new ValidatePaymentCardBinResult();
                validatePaymentCardBinResult.mCardBinId = parcel.readString();
                groupedFoldersFieldList = validatePaymentCardBinResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                AdditionalFields additionalFields = new AdditionalFields();
                HashMap mapA0w = AnonymousClass001.A0w();
                parcel.readMap(mapA0w, C51T.class.getClassLoader());
                ImmutableMap.Builder builderA0O = C18O.A0O();
                Iterator itA10 = AnonymousClass001.A10(mapA0w);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    builderA0O.put(entryA13.getKey(), ImmutableList.copyOf((Collection) entryA13.getValue()));
                }
                additionalFields.A00 = builderA0O.build();
                groupedFoldersFieldList = additionalFields;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                AltPayPaymentMethod altPayPaymentMethod = new AltPayPaymentMethod();
                altPayPaymentMethod.A00 = (AltPayPricepoint) C18O.A07(parcel, AltPayPaymentMethod.class);
                groupedFoldersFieldList = altPayPaymentMethod;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                AltPayPricepoint altPayPricepoint = new AltPayPricepoint();
                ClassLoader classLoaderA0Q = C18O.A0Q(altPayPricepoint);
                altPayPricepoint.A03 = parcel.readString();
                altPayPricepoint.A04 = parcel.readString();
                altPayPricepoint.A00 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q);
                altPayPricepoint.A05 = ECJ.A0h(parcel);
                int i = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i);
                int iA02 = 0;
                int iA022 = 0;
                while (iA022 < i) {
                    iA022 = C18O.A02(parcel, arrayListA0u3, iA022);
                }
                altPayPricepoint.A01 = ImmutableList.copyOf((Collection) arrayListA0u3);
                altPayPricepoint.A06 = parcel.readString();
                altPayPricepoint.A07 = parcel.readString();
                altPayPricepoint.A09 = ECI.A1X(parcel);
                int i2 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i2);
                while (iA02 < i2) {
                    iA02 = C18O.A02(parcel, arrayListA0u4, iA02);
                }
                altPayPricepoint.A02 = ImmutableList.copyOf((Collection) arrayListA0u4);
                altPayPricepoint.A08 = parcel.readString();
                groupedFoldersFieldList = altPayPricepoint;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                String string = parcel.readString();
                Uri uri = (Uri) C18O.A07(parcel, Uri.class);
                String string2 = parcel.readString();
                AltpayPaymentOption altpayPaymentOption = new AltpayPaymentOption();
                altpayPaymentOption.A01 = string;
                altpayPaymentOption.A00 = uri;
                altpayPaymentOption.A02 = string2;
                groupedFoldersFieldList = altpayPaymentOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                BankAccount bankAccount = new BankAccount();
                bankAccount.mId = parcel.readString();
                bankAccount.bankName = parcel.readString();
                bankAccount.lastFourAccountNumber = parcel.readString();
                bankAccount.lastFourRoutingNumber = parcel.readString();
                groupedFoldersFieldList = bankAccount;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                BillingAddress billingAddress = new BillingAddress();
                billingAddress.mZip = parcel.readString();
                billingAddress.A00 = (Country) C18O.A07(parcel, Country.class);
                billingAddress.A01 = parcel.readString();
                billingAddress.A04 = parcel.readString();
                billingAddress.A05 = parcel.readString();
                billingAddress.A02 = parcel.readString();
                billingAddress.A03 = parcel.readString();
                groupedFoldersFieldList = billingAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                CardFormHeaderParams cardFormHeaderParams = new CardFormHeaderParams();
                cardFormHeaderParams.A00 = ECI.A03(parcel, cardFormHeaderParams) != 0 ? parcel.readString() : null;
                cardFormHeaderParams.A01 = C18P.A0j(parcel);
                groupedFoldersFieldList = cardFormHeaderParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                CreditCard creditCard = new CreditCard();
                creditCard.mId = parcel.readString();
                creditCard.mExpiryMonth = parcel.readString();
                creditCard.mExpiryYear = parcel.readString();
                creditCard.mLastFour = parcel.readString();
                creditCard.mCardholderName = parcel.readString();
                creditCard.mFbPaymentCardType = (FbPaymentCardType) C51T.A06(parcel, FbPaymentCardType.class);
                creditCard.mCardAssociationImageURL = parcel.readString();
                creditCard.mAddress = (BillingAddress) C18O.A07(parcel, BillingAddress.class);
                creditCard.mIsSavedWithAuth = C51T.A0L(parcel);
                creditCard.mVerifyFields = C51T.A02(parcel, VerifyField.class);
                creditCard.A01 = parcel.readString();
                creditCard.A00 = (FbPayPaymentDefaultInfo) C18O.A07(parcel, FbPayPaymentDefaultInfo.class);
                creditCard.A05 = C51T.A0L(parcel);
                creditCard.A03 = C51T.A0L(parcel);
                creditCard.A04 = C51T.A0L(parcel);
                creditCard.A02 = C51T.A0L(parcel);
                groupedFoldersFieldList = creditCard;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                NetBankingMethod netBankingMethod = new NetBankingMethod();
                netBankingMethod.A00 = parcel.readString();
                netBankingMethod.A01 = parcel.readString();
                netBankingMethod.A03 = parcel.readString();
                netBankingMethod.A02 = parcel.readString();
                groupedFoldersFieldList = netBankingMethod;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                NewCreditCardOption newCreditCardOption = new NewCreditCardOption();
                newCreditCardOption.mProvider = parcel.readString();
                newCreditCardOption.A02 = C51T.A05(parcel, MHR.class.getClassLoader());
                newCreditCardOption.mAvailableFbPaymentCardTypes = C51T.A02(parcel, FbPaymentCardType.class);
                newCreditCardOption.A01 = (AdditionalFields) C18O.A07(parcel, AdditionalFields.class);
                newCreditCardOption.mTitle = parcel.readString();
                newCreditCardOption.mCountryCode = parcel.readString();
                newCreditCardOption.mHeader = (CardFormHeaderParams) C18O.A07(parcel, CardFormHeaderParams.class);
                newCreditCardOption.A00 = (BubbleComponent) C18O.A07(parcel, BubbleComponent.class);
                newCreditCardOption.A03 = parcel.readString();
                groupedFoldersFieldList = newCreditCardOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                NewNetBankingOption newNetBankingOption = new NewNetBankingOption();
                newNetBankingOption.A02 = parcel.readString();
                newNetBankingOption.A01 = parcel.readString();
                ArrayList arrayListA0p = C18O.A0p(parcel, SendPaymentBankDetails.class);
                newNetBankingOption.A00 = arrayListA0p != null ? ImmutableList.copyOf((Collection) arrayListA0p) : null;
                groupedFoldersFieldList = newNetBankingOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                NewPayPalOption newPayPalOption = new NewPayPalOption();
                newPayPalOption.A02 = parcel.readString();
                newPayPalOption.A01 = parcel.readString();
                newPayPalOption.A00 = parcel.readString();
                groupedFoldersFieldList = newPayPalOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                NewTopLevelNetBankingOption newTopLevelNetBankingOption = new NewTopLevelNetBankingOption();
                newTopLevelNetBankingOption.A02 = parcel.readString();
                newTopLevelNetBankingOption.A01 = parcel.readString();
                newTopLevelNetBankingOption.A00 = (SendPaymentBankDetails) C18O.A07(parcel, SendPaymentBankDetails.class);
                groupedFoldersFieldList = newTopLevelNetBankingOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                PayPalBillingAgreement payPalBillingAgreement = new PayPalBillingAgreement();
                payPalBillingAgreement.f3805id = parcel.readString();
                payPalBillingAgreement.emailId = parcel.readString();
                payPalBillingAgreement.baType = (PayPalBillingAgreement.Type) C51T.A06(parcel, PayPalBillingAgreement.Type.class);
                payPalBillingAgreement.cibConsentText = parcel.readString();
                payPalBillingAgreement.cibTermsUrl = parcel.readString();
                payPalBillingAgreement.isCibConversionNeeded = C51T.A0L(parcel);
                payPalBillingAgreement.A01 = parcel.readString();
                payPalBillingAgreement.A03 = parcel.readString();
                payPalBillingAgreement.A04 = C51T.A0L(parcel);
                payPalBillingAgreement.A00 = (FbPayPaymentDefaultInfo) C18O.A07(parcel, FbPayPaymentDefaultInfo.class);
                payPalBillingAgreement.A05 = C51T.A0L(parcel);
                payPalBillingAgreement.A02 = parcel.readString();
                groupedFoldersFieldList = payPalBillingAgreement;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                PayPalJwtToken payPalJwtToken = new PayPalJwtToken();
                payPalJwtToken.A00 = parcel.readString();
                groupedFoldersFieldList = payPalJwtToken;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                PaymentMethodsInfo paymentMethodsInfo = new PaymentMethodsInfo();
                paymentMethodsInfo.A00 = (Country) C18O.A07(parcel, Country.class);
                paymentMethodsInfo.A04 = parcel.readString();
                paymentMethodsInfo.A05 = parcel.readString();
                paymentMethodsInfo.A03 = ECI.A0j(parcel, PaymentMethod.class);
                paymentMethodsInfo.A02 = ECI.A0j(parcel, NewPaymentOption.class);
                paymentMethodsInfo.A01 = ECI.A0j(parcel, PaymentMethod.class);
                groupedFoldersFieldList = paymentMethodsInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                SendPaymentBankDetails sendPaymentBankDetails = new SendPaymentBankDetails();
                sendPaymentBankDetails.A00 = ECI.A0x(parcel, sendPaymentBankDetails);
                if (parcel.readInt() == 0) {
                    sendPaymentBankDetails.A01 = null;
                } else {
                    sendPaymentBankDetails.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    sendPaymentBankDetails.A02 = null;
                } else {
                    sendPaymentBankDetails.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    sendPaymentBankDetails.A03 = null;
                } else {
                    sendPaymentBankDetails.A03 = parcel.readString();
                }
                sendPaymentBankDetails.A04 = parcel.readString();
                sendPaymentBankDetails.A05 = parcel.readString();
                sendPaymentBankDetails.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                sendPaymentBankDetails.A07 = C18P.A0j(parcel);
                groupedFoldersFieldList = sendPaymentBankDetails;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                StoredValueAccountPaymentMethod storedValueAccountPaymentMethod = new StoredValueAccountPaymentMethod();
                storedValueAccountPaymentMethod.A02 = parcel.readString();
                storedValueAccountPaymentMethod.A03 = parcel.readString();
                storedValueAccountPaymentMethod.A01 = parcel.readString();
                storedValueAccountPaymentMethod.A00 = (CurrencyAmount) parcel.readParcelable(null);
                groupedFoldersFieldList = storedValueAccountPaymentMethod;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                PaymentMethodsPickerScreenConfig paymentMethodsPickerScreenConfig = new PaymentMethodsPickerScreenConfig();
                paymentMethodsPickerScreenConfig.A00 = (PickerScreenCommonConfig) C18O.A07(parcel, PickerScreenCommonConfig.class);
                paymentMethodsPickerScreenConfig.A01 = ECI.A0j(parcel, ML8.class);
                paymentMethodsPickerScreenConfig.A04 = C51T.A0L(parcel);
                paymentMethodsPickerScreenConfig.A02 = parcel.readString();
                paymentMethodsPickerScreenConfig.A03 = parcel.readString();
                groupedFoldersFieldList = paymentMethodsPickerScreenConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                PaymentMethodsCoreClientData paymentMethodsCoreClientData = new PaymentMethodsCoreClientData();
                paymentMethodsCoreClientData.A00 = (PaymentMethodsInfo) C18O.A07(parcel, PaymentMethodsInfo.class);
                parcel.readParcelable(ProductCoreClientData.class.getClassLoader());
                groupedFoldersFieldList = paymentMethodsCoreClientData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                notePromptResponse = new PaymentMethodsPickerRunTimeData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                PaymentMethodsPickerScreenFetcherParams paymentMethodsPickerScreenFetcherParams = new PaymentMethodsPickerScreenFetcherParams();
                paymentMethodsPickerScreenFetcherParams.A03 = C51T.A0L(parcel);
                JSONObject jSONObjectA18 = null;
                try {
                    String string3 = parcel.readString();
                    if (!AbstractC29281Ij.A0A(string3)) {
                        jSONObjectA18 = C18N.A18(string3);
                    }
                } catch (JSONException e) {
                    AbstractC19000nL.A04("PaymentMethodsPickerScreenFetcherParams", "Failed to parse JSON from parcel", e);
                }
                paymentMethodsPickerScreenFetcherParams.A02 = jSONObjectA18;
                paymentMethodsPickerScreenFetcherParams.A01 = parcel.readString();
                paymentMethodsPickerScreenFetcherParams.A00 = (Country) C18O.A07(parcel, Country.class);
                groupedFoldersFieldList = paymentMethodsPickerScreenFetcherParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                GetPaymentMethodsInfoParams getPaymentMethodsInfoParams = new GetPaymentMethodsInfoParams();
                getPaymentMethodsInfoParams.A01 = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                getPaymentMethodsInfoParams.A02 = parcel.readString();
                getPaymentMethodsInfoParams.A03 = parcel.readString();
                JSONObject jSONObjectA182 = null;
                try {
                    String string4 = parcel.readString();
                    if (!AbstractC29281Ij.A0A(string4)) {
                        jSONObjectA182 = C18N.A18(string4);
                    }
                } catch (JSONException e2) {
                    AbstractC19000nL.A04("GetPaymentMethodsInfoParams", "Failed to parse JSON object from parcel", e2);
                }
                getPaymentMethodsInfoParams.A05 = jSONObjectA182;
                getPaymentMethodsInfoParams.A00 = (Country) C18O.A07(parcel, Country.class);
                getPaymentMethodsInfoParams.A04 = parcel.readString();
                groupedFoldersFieldList = getPaymentMethodsInfoParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                PickerScreenAnalyticsParams pickerScreenAnalyticsParams = new PickerScreenAnalyticsParams();
                pickerScreenAnalyticsParams.paymentsFlowStep = (PaymentsFlowStep) C51T.A06(parcel, PaymentsFlowStep.class);
                pickerScreenAnalyticsParams.paymentsLoggingSessionData = (PaymentsLoggingSessionData) C18O.A07(parcel, PaymentsLoggingSessionData.class);
                pickerScreenAnalyticsParams.trigger = parcel.readString();
                groupedFoldersFieldList = pickerScreenAnalyticsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                PickerScreenCommonConfig pickerScreenCommonConfig = new PickerScreenCommonConfig();
                pickerScreenCommonConfig.styleParams = (PickerScreenStyleParams) C18O.A07(parcel, PickerScreenStyleParams.class);
                pickerScreenCommonConfig.analyticsParams = (PickerScreenAnalyticsParams) C18O.A07(parcel, PickerScreenAnalyticsParams.class);
                pickerScreenCommonConfig.pickerScreenStyle = (PickerScreenStyle) C51T.A06(parcel, PickerScreenStyle.class);
                pickerScreenCommonConfig.paymentItemType = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                pickerScreenCommonConfig.title = parcel.readString();
                pickerScreenCommonConfig.pickerScreenFetcherParams = (PickerScreenFetcherParams) C18O.A07(parcel, PickerScreenFetcherParams.class);
                parcel.readParcelable(ProductParcelableConfig.class.getClassLoader());
                pickerScreenCommonConfig.A00 = (PaymentsCountdownTimerParams) C18O.A07(parcel, PaymentsCountdownTimerParams.class);
                pickerScreenCommonConfig.A02 = (parcel.readInt() == 1 ? AbstractC44811L6q.A0P(parcel) : null).booleanValue();
                pickerScreenCommonConfig.A01 = C51T.A0L(parcel);
                groupedFoldersFieldList = pickerScreenCommonConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                PickerScreenStyleParams pickerScreenStyleParams = new PickerScreenStyleParams();
                pickerScreenStyleParams.paymentsDecoratorParams = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                pickerScreenStyleParams.A00 = C51T.A04(parcel);
                groupedFoldersFieldList = pickerScreenStyleParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                SimplePickerScreenFetcherParams simplePickerScreenFetcherParams = new SimplePickerScreenFetcherParams();
                simplePickerScreenFetcherParams.forceFetchData = C51T.A0L(parcel);
                groupedFoldersFieldList = simplePickerScreenFetcherParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ReceiptCommonParams receiptCommonParams = new ReceiptCommonParams();
                receiptCommonParams.A01 = (ReceiptComponentControllerParams) C18O.A07(parcel, ReceiptComponentControllerParams.class);
                receiptCommonParams.A00 = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                receiptCommonParams.A02 = parcel.readString();
                groupedFoldersFieldList = receiptCommonParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                ReceiptComponentControllerParams receiptComponentControllerParams = new ReceiptComponentControllerParams();
                if (ECI.A03(parcel, receiptComponentControllerParams) == 0) {
                    receiptComponentControllerParams.A01 = null;
                } else {
                    receiptComponentControllerParams.A01 = EnumC28211Dd.values()[parcel.readInt()];
                }
                receiptComponentControllerParams.A00 = parcel.readLong();
                receiptComponentControllerParams.A03 = SY0.values()[parcel.readInt()];
                receiptComponentControllerParams.A05 = parcel.readString();
                if (parcel.readInt() == 0) {
                    receiptComponentControllerParams.A04 = null;
                } else {
                    receiptComponentControllerParams.A04 = MG5.values()[parcel.readInt()];
                }
                receiptComponentControllerParams.A02 = parcel.readInt() != 0 ? (C58462jc) NQ3.A01(parcel) : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i3 = parcel.readInt();
                int iA023 = 0;
                while (iA023 < i3) {
                    iA023 = C18O.A02(parcel, hashSetA0x, iA023);
                }
                receiptComponentControllerParams.A06 = Collections.unmodifiableSet(hashSetA0x);
                groupedFoldersFieldList = receiptComponentControllerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                notePromptResponse = new ShippingAddressPickerRunTimeData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                ShippingCoreClientData shippingCoreClientData = new ShippingCoreClientData();
                shippingCoreClientData.A01 = ECI.A0j(parcel, MailingAddress.class);
                shippingCoreClientData.A00 = (AddressFormConfig) C18O.A07(parcel, AddressFormConfig.class);
                groupedFoldersFieldList = shippingCoreClientData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ShippingPickerScreenConfig shippingPickerScreenConfig = new ShippingPickerScreenConfig();
                shippingPickerScreenConfig.pickerScreenCommonParams = (PickerScreenCommonConfig) C18O.A07(parcel, PickerScreenCommonConfig.class);
                shippingPickerScreenConfig.shippingParams = (ShippingParams) C18O.A07(parcel, ShippingParams.class);
                groupedFoldersFieldList = shippingPickerScreenConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AddressFormConfig addressFormConfig = new AddressFormConfig();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(addressFormConfig);
                ImmutableMap immutableMapCopyOf = null;
                if (parcel.readInt() != 0) {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    int i4 = parcel.readInt();
                    for (int i5 = 0; i5 < i4; i5++) {
                        mapA0w2.put(parcel.readString(), parcel.readParcelable(classLoaderA0Q2));
                    }
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w2);
                }
                addressFormConfig.A00 = immutableMapCopyOf;
                addressFormConfig.A01 = C18P.A0j(parcel);
                groupedFoldersFieldList = addressFormConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AddressFormField addressFormField = new AddressFormField();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(addressFormField);
                if (parcel.readInt() == 0) {
                    addressFormField.A02 = null;
                } else {
                    addressFormField.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    addressFormField.A03 = null;
                } else {
                    addressFormField.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    addressFormField.A04 = null;
                } else {
                    addressFormField.A04 = parcel.readString();
                }
                int iA01 = 0;
                addressFormField.A09 = AbstractC93754aD.A1R(parcel.readInt());
                if (parcel.readInt() == 0) {
                    addressFormField.A05 = null;
                } else {
                    addressFormField.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    addressFormField.A06 = null;
                } else {
                    addressFormField.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    addressFormField.A00 = null;
                } else {
                    int i6 = parcel.readInt();
                    ArrayList arrayListA0u5 = AnonymousClass001.A0u(i6);
                    int iA012 = 0;
                    while (iA012 < i6) {
                        iA012 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u5, iA012);
                    }
                    addressFormField.A00 = ImmutableList.copyOf((Collection) arrayListA0u5);
                }
                if (parcel.readInt() == 0) {
                    addressFormField.A01 = null;
                } else {
                    int i7 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i7);
                    while (iA01 < i7) {
                        iA01 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u6, iA01);
                    }
                    addressFormField.A01 = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                addressFormField.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                addressFormField.A08 = C18P.A0j(parcel);
                groupedFoldersFieldList = addressFormField;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AddressFormFieldList addressFormFieldList = new AddressFormFieldList();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(addressFormFieldList);
                if (parcel.readInt() == 0) {
                    immutableListCopyOf2 = null;
                } else {
                    int i8 = parcel.readInt();
                    ArrayList arrayListA0u7 = AnonymousClass001.A0u(i8);
                    int iA013 = 0;
                    while (iA013 < i8) {
                        iA013 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u7, iA013);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u7);
                }
                addressFormFieldList.A00 = immutableListCopyOf2;
                groupedFoldersFieldList = addressFormFieldList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                PaymentsFormSelectFieldItem paymentsFormSelectFieldItem = new PaymentsFormSelectFieldItem();
                paymentsFormSelectFieldItem.A00 = ECI.A03(parcel, paymentsFormSelectFieldItem) != 0 ? parcel.readString() : null;
                paymentsFormSelectFieldItem.A01 = C18P.A0j(parcel);
                groupedFoldersFieldList = paymentsFormSelectFieldItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                PaymentsFormValidationRule paymentsFormValidationRule = new PaymentsFormValidationRule();
                if (ECI.A03(parcel, paymentsFormValidationRule) == 0) {
                    paymentsFormValidationRule.A00 = null;
                } else {
                    paymentsFormValidationRule.A00 = parcel.readString();
                }
                paymentsFormValidationRule.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                paymentsFormValidationRule.A02 = C18P.A0j(parcel);
                groupedFoldersFieldList = paymentsFormValidationRule;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ShippingAddressFormInput shippingAddressFormInput = new ShippingAddressFormInput();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(shippingAddressFormInput);
                shippingAddressFormInput.A01 = parcel.readString();
                if (parcel.readInt() == 0) {
                    shippingAddressFormInput.A02 = null;
                } else {
                    shippingAddressFormInput.A02 = parcel.readString();
                }
                shippingAddressFormInput.A03 = parcel.readString();
                shippingAddressFormInput.A04 = parcel.readString();
                shippingAddressFormInput.A00 = parcel.readInt() != 0 ? (Country) parcel.readParcelable(classLoaderA0Q5) : null;
                int iA024 = 0;
                shippingAddressFormInput.A0A = AbstractC93754aD.A1R(parcel.readInt());
                shippingAddressFormInput.A05 = parcel.readString();
                shippingAddressFormInput.A06 = parcel.readString();
                shippingAddressFormInput.A07 = C18P.A0j(parcel);
                shippingAddressFormInput.A08 = parcel.readString();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i9 = parcel.readInt();
                while (iA024 < i9) {
                    iA024 = C18O.A02(parcel, hashSetA0x2, iA024);
                }
                shippingAddressFormInput.A09 = Collections.unmodifiableSet(hashSetA0x2);
                groupedFoldersFieldList = shippingAddressFormInput;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                ShippingCommonParams shippingCommonParams = new ShippingCommonParams();
                shippingCommonParams.shippingStyle = (ShippingStyle) C51T.A06(parcel, ShippingStyle.class);
                shippingCommonParams.A00 = (Country) C18O.A07(parcel, Country.class);
                shippingCommonParams.zipFieldProperty = (FormFieldProperty) C51T.A06(parcel, FormFieldProperty.class);
                shippingCommonParams.mailingAddress = (MailingAddress) C18O.A07(parcel, MailingAddress.class);
                shippingCommonParams.shippingSource = (ShippingSource) C51T.A06(parcel, ShippingSource.class);
                shippingCommonParams.paymentsDecoratorParams = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                shippingCommonParams.paymentsFormDecoratorParams = (PaymentsFormDecoratorParams) C18O.A07(parcel, PaymentsFormDecoratorParams.class);
                shippingCommonParams.numOfMailingAddresses = parcel.readInt();
                shippingCommonParams.paymentsLoggingSessionData = (PaymentsLoggingSessionData) C18O.A07(parcel, PaymentsLoggingSessionData.class);
                shippingCommonParams.paymentItemType = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                shippingCommonParams.paymentsFlowStep = (PaymentsFlowStep) C51T.A06(parcel, PaymentsFlowStep.class);
                shippingCommonParams.mailingAddresses = C51T.A03(parcel, MailingAddress.class);
                shippingCommonParams.selectedMailingAddress = (MailingAddress) C18O.A07(parcel, MailingAddress.class);
                shippingCommonParams.A01 = (AddressFormConfig) C18O.A07(parcel, AddressFormConfig.class);
                groupedFoldersFieldList = shippingCommonParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                SimpleMailingAddress simpleMailingAddress = new SimpleMailingAddress();
                simpleMailingAddress.mId = parcel.readString();
                simpleMailingAddress.mAddressee = parcel.readString();
                simpleMailingAddress.mStreet = parcel.readString();
                simpleMailingAddress.mBuilding = parcel.readString();
                simpleMailingAddress.mCity = parcel.readString();
                simpleMailingAddress.mPostalCode = parcel.readString();
                simpleMailingAddress.A00 = (Country) C18O.A07(parcel, Country.class);
                simpleMailingAddress.mLabel = parcel.readString();
                simpleMailingAddress.mCityName = parcel.readString();
                simpleMailingAddress.mRegionName = parcel.readString();
                simpleMailingAddress.mIsDefault = C51T.A0L(parcel);
                simpleMailingAddress.A01 = parcel.readString();
                groupedFoldersFieldList = simpleMailingAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                notePromptResponse = new ShippingOptionPickerRunTimeData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                ShippingOptionPickerScreenConfig shippingOptionPickerScreenConfig = new ShippingOptionPickerScreenConfig();
                shippingOptionPickerScreenConfig.A00 = (PickerScreenCommonConfig) C18O.A07(parcel, PickerScreenCommonConfig.class);
                shippingOptionPickerScreenConfig.A01 = ECI.A0j(parcel, ShippingOption.class);
                groupedFoldersFieldList = shippingOptionPickerScreenConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                EditPayPalScreenExtraData editPayPalScreenExtraData = new EditPayPalScreenExtraData();
                int iA025 = 0;
                editPayPalScreenExtraData.A02 = AbstractC93754aD.A1R(ECI.A03(parcel, editPayPalScreenExtraData));
                editPayPalScreenExtraData.A00 = parcel.readInt() == 0 ? null : (PayPalBillingAgreement) PayPalBillingAgreement.CREATOR.createFromParcel(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i10 = parcel.readInt();
                while (iA025 < i10) {
                    iA025 = C18O.A02(parcel, hashSetA0x3, iA025);
                }
                editPayPalScreenExtraData.A01 = Collections.unmodifiableSet(hashSetA0x3);
                groupedFoldersFieldList = editPayPalScreenExtraData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                PayPalConsentScreenExtraData payPalConsentScreenExtraData = new PayPalConsentScreenExtraData();
                payPalConsentScreenExtraData.A00 = (PayPalBillingAgreement) C18O.A07(parcel, PayPalBillingAgreement.class);
                payPalConsentScreenExtraData.A01 = parcel.readString();
                groupedFoldersFieldList = payPalConsentScreenExtraData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                PaymentsSimpleScreenParams paymentsSimpleScreenParams = new PaymentsSimpleScreenParams();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(paymentsSimpleScreenParams);
                int iA026 = 0;
                paymentsSimpleScreenParams.A07 = AbstractC93754aD.A1R(parcel.readInt());
                if (parcel.readInt() == 0) {
                    paymentsSimpleScreenParams.A03 = null;
                } else {
                    paymentsSimpleScreenParams.A03 = AbstractC44814L6t.A0Y(parcel);
                }
                if (parcel.readInt() == 0) {
                    paymentsSimpleScreenParams.A00 = null;
                } else {
                    paymentsSimpleScreenParams.A00 = (PaymentsDecoratorParams) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    paymentsSimpleScreenParams.A01 = null;
                } else {
                    paymentsSimpleScreenParams.A01 = PaymentsFlowStep.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    paymentsSimpleScreenParams.A02 = null;
                } else {
                    paymentsSimpleScreenParams.A02 = (PaymentsLoggingSessionData) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    paymentsSimpleScreenParams.A04 = null;
                } else {
                    paymentsSimpleScreenParams.A04 = (PayPalBillingAgreement) PayPalBillingAgreement.CREATOR.createFromParcel(parcel);
                }
                paymentsSimpleScreenParams.A05 = parcel.readInt() != 0 ? (SimpleScreenExtraData) parcel.readParcelable(classLoaderA0Q6) : null;
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i11 = parcel.readInt();
                while (iA026 < i11) {
                    iA026 = C18O.A02(parcel, hashSetA0x4, iA026);
                }
                paymentsSimpleScreenParams.A06 = Collections.unmodifiableSet(hashSetA0x4);
                groupedFoldersFieldList = paymentsSimpleScreenParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                MediaGridTextLayoutParams mediaGridTextLayoutParams = new MediaGridTextLayoutParams();
                mediaGridTextLayoutParams.A00 = parcel.readInt() == 0 ? null : AbstractC44813L6s.A0R(parcel);
                mediaGridTextLayoutParams.A04 = parcel.readString();
                mediaGridTextLayoutParams.A05 = parcel.readString();
                mediaGridTextLayoutParams.A03 = parcel.readString();
                mediaGridTextLayoutParams.A02 = parcel.readString();
                mediaGridTextLayoutParams.A01 = parcel.readString();
                groupedFoldersFieldList = mediaGridTextLayoutParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                PaymentsCountdownTimerParams paymentsCountdownTimerParams = new PaymentsCountdownTimerParams();
                AbstractC22353AkE.A1T(paymentsCountdownTimerParams);
                paymentsCountdownTimerParams.A00 = parcel.readLong();
                paymentsCountdownTimerParams.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                paymentsCountdownTimerParams.A06 = ECI.A1Z(parcel);
                paymentsCountdownTimerParams.A02 = parcel.readString();
                paymentsCountdownTimerParams.A01 = parcel.readLong();
                paymentsCountdownTimerParams.A03 = ECJ.A0h(parcel);
                paymentsCountdownTimerParams.A04 = parcel.readString();
                groupedFoldersFieldList = paymentsCountdownTimerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                PaymentsWebViewOnlinePaymentParams paymentsWebViewOnlinePaymentParams = new PaymentsWebViewOnlinePaymentParams();
                AbstractC22353AkE.A1T(paymentsWebViewOnlinePaymentParams);
                paymentsWebViewOnlinePaymentParams.A00 = ECJ.A0h(parcel);
                paymentsWebViewOnlinePaymentParams.A01 = parcel.readString();
                paymentsWebViewOnlinePaymentParams.A02 = parcel.readString();
                paymentsWebViewOnlinePaymentParams.A03 = parcel.readString();
                paymentsWebViewOnlinePaymentParams.A04 = parcel.readString();
                paymentsWebViewOnlinePaymentParams.A05 = parcel.readString();
                paymentsWebViewOnlinePaymentParams.A06 = ECI.A1X(parcel);
                groupedFoldersFieldList = paymentsWebViewOnlinePaymentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                PaymentsWebViewParams paymentsWebViewParams = new PaymentsWebViewParams();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(paymentsWebViewParams);
                int iA027 = 0;
                paymentsWebViewParams.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    paymentsWebViewParams.A01 = null;
                } else {
                    paymentsWebViewParams.A01 = AbstractC44814L6t.A0Y(parcel);
                }
                if (parcel.readInt() == 0) {
                    paymentsWebViewParams.A00 = null;
                } else {
                    paymentsWebViewParams.A00 = (PaymentsLoggingSessionData) parcel.readParcelable(classLoaderA0Q7);
                }
                paymentsWebViewParams.A02 = parcel.readInt() != 0 ? (PaymentsWebViewOnlinePaymentParams) parcel.readParcelable(classLoaderA0Q7) : null;
                paymentsWebViewParams.A03 = Boolean.valueOf(C18P.A1T(parcel));
                paymentsWebViewParams.A05 = parcel.readString();
                paymentsWebViewParams.A04 = Boolean.valueOf(ECI.A1Y(parcel));
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i12 = parcel.readInt();
                while (iA027 < i12) {
                    iA027 = C18O.A02(parcel, hashSetA0x5, iA027);
                }
                paymentsWebViewParams.A06 = Collections.unmodifiableSet(hashSetA0x5);
                groupedFoldersFieldList = paymentsWebViewParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                C24750yX.A0G(parcel, 0);
                FaceBox faceBox = new FaceBox();
                faceBox.A07 = MGI.A05;
                String string5 = parcel.readString();
                if (string5 == null) {
                    throw AnonymousClass001.A0O();
                }
                faceBox.A08 = string5;
                RectF rectF = new RectF();
                A01(rectF, parcel);
                faceBox.A06 = rectF;
                RectF rectF2 = new RectF();
                A01(rectF2, parcel);
                faceBox.A05 = rectF2;
                PointF pointF = new PointF();
                pointF.x = parcel.readFloat();
                pointF.y = parcel.readFloat();
                faceBox.A04 = pointF;
                PointF pointF2 = new PointF();
                pointF2.x = parcel.readFloat();
                pointF2.y = parcel.readFloat();
                faceBox.A03 = pointF2;
                faceBox.A0B = C51T.A0L(parcel);
                faceBox.A0C = C51T.A0L(parcel);
                int i13 = parcel.readInt();
                if (i13 != -1) {
                    bArr = new byte[i13];
                    parcel.readByteArray(bArr);
                } else {
                    bArr = null;
                }
                faceBox.A0D = bArr;
                faceBox.A01 = parcel.readInt();
                faceBox.A00 = parcel.readInt();
                int i14 = parcel.readInt();
                if (i14 != 0) {
                    arrayListA0t = AnonymousClass001.A0t();
                    for (int i15 = 0; i15 < i14; i15++) {
                        Parcelable parcelableA07 = C18O.A07(parcel, TaggingProfile.class);
                        if (parcelableA07 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        arrayListA0t.add(parcelableA07);
                    }
                } else {
                    arrayListA0t = null;
                }
                faceBox.A09 = arrayListA0t;
                EnumMap enumMap = new EnumMap(MGh.class);
                int i16 = parcel.readInt();
                for (int i17 = 0; i17 < i16; i17++) {
                    Serializable serializable = parcel.readSerializable();
                    if (serializable == null) {
                        throw AnonymousClass001.A0O();
                    }
                    enumMap.put((EnumMap) serializable, (Serializable) new PointF(parcel.readFloat(), parcel.readFloat()));
                }
                faceBox.A0A = enumMap;
                faceBox.A02 = parcel.readLong();
                notePromptResponseQueryResult = faceBox;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C24750yX.A0G(parcel, 0);
                FaceBoxStub faceBoxStub = new FaceBoxStub();
                Parcelable parcelableA072 = C18O.A07(parcel, FaceBoxStub.class);
                if (parcelableA072 == null) {
                    throw AnonymousClass001.A0O();
                }
                faceBoxStub.A02 = (RectF) parcelableA072;
                PointF pointF3 = new PointF();
                faceBoxStub.A01 = pointF3;
                pointF3.x = parcel.readFloat();
                faceBoxStub.A01.y = parcel.readFloat();
                PointF pointF4 = new PointF();
                faceBoxStub.A00 = pointF4;
                pointF4.x = parcel.readFloat();
                faceBoxStub.A00.y = parcel.readFloat();
                notePromptResponse = faceBoxStub;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                C24750yX.A0G(parcel, 0);
                Tag tag = new Tag();
                tag.A04 = MGI.A05;
                Parcelable parcelableA073 = C18O.A07(parcel, TagTarget.class);
                if (parcelableA073 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                tag.A03 = (TagTarget) parcelableA073;
                Parcelable parcelableA074 = C18O.A07(parcel, Name.class);
                if (parcelableA074 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                tag.A06 = (Name) parcelableA074;
                tag.A00 = parcel.readLong();
                tag.A05 = ((TaggingProfile.Type[]) AbstractC47512MjY.A00.toArray(new TaggingProfile.Type[0]))[parcel.readInt()];
                tag.A0B = C51T.A0L(parcel);
                tag.A0A = C51T.A0L(parcel);
                tag.A09 = new EnumMap(MGh.class);
                int i18 = parcel.readInt();
                for (int i19 = 0; i19 < i18; i19++) {
                    Serializable serializable2 = parcel.readSerializable();
                    if (serializable2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    tag.A09.put(serializable2, new PointF(parcel.readFloat(), parcel.readFloat()));
                }
                tag.A01 = parcel.readLong();
                tag.A08 = parcel.readString();
                tag.A07 = parcel.readString();
                tag.A02 = parcel.readLong();
                notePromptResponseQueryResult = tag;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                C24750yX.A0G(parcel, 0);
                TagPoint tagPoint = new TagPoint();
                RectF rectF3 = new RectF();
                tagPoint.A01 = rectF3;
                A01(rectF3, parcel);
                PointF pointF5 = new PointF();
                tagPoint.A00 = pointF5;
                pointF5.x = parcel.readFloat();
                pointF5.y = parcel.readFloat();
                if (parcel.readInt() == 1) {
                    listA0t = null;
                } else {
                    listA0t = AnonymousClass001.A0t();
                    parcel.readList(listA0t, TaggingProfile.class.getClassLoader());
                }
                tagPoint.A02 = listA0t;
                notePromptResponse = tagPoint;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                AIBackdropParams aIBackdropParams = new AIBackdropParams();
                aIBackdropParams.A00 = ECI.A0x(parcel, aIBackdropParams);
                aIBackdropParams.A02 = AnonymousClass001.A1P(parcel.readInt(), 1);
                aIBackdropParams.A03 = ECI.A1Z(parcel);
                aIBackdropParams.A01 = parcel.readString();
                groupedFoldersFieldList = aIBackdropParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                AiImagineParams aiImagineParams = new AiImagineParams();
                if (ECI.A03(parcel, aiImagineParams) == 0) {
                    aiImagineParams.A01 = null;
                } else {
                    aiImagineParams.A01 = EnumC46553MFe.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    aiImagineParams.A02 = null;
                } else {
                    aiImagineParams.A02 = parcel.readString();
                }
                aiImagineParams.A08 = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    aiImagineParams.A00 = null;
                } else {
                    aiImagineParams.A00 = SXC.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    aiImagineParams.A03 = null;
                } else {
                    aiImagineParams.A03 = parcel.readString();
                }
                aiImagineParams.A04 = parcel.readString();
                if (parcel.readInt() == 0) {
                    aiImagineParams.A05 = null;
                } else {
                    aiImagineParams.A05 = parcel.readString();
                }
                aiImagineParams.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                aiImagineParams.A07 = C18P.A0j(parcel);
                groupedFoldersFieldList = aiImagineParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                CreativeEditingData creativeEditingData = new CreativeEditingData();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(creativeEditingData);
                int i20 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i20);
                int iA028 = 0;
                int iA014 = 0;
                while (iA014 < i20) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u8, iA014);
                }
                creativeEditingData.A09 = ImmutableList.copyOf((Collection) arrayListA0u8);
                if (parcel.readInt() == 0) {
                    creativeEditingData.A04 = null;
                } else {
                    creativeEditingData.A04 = (AIBackdropParams) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0I = null;
                } else {
                    creativeEditingData.A0I = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A05 = null;
                } else {
                    creativeEditingData.A05 = (AiImagineParams) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0A = null;
                } else {
                    int i21 = parcel.readInt();
                    ArrayList arrayListA0u9 = AnonymousClass001.A0u(i21);
                    int iA029 = 0;
                    while (iA029 < i21) {
                        iA029 = C18O.A02(parcel, arrayListA0u9, iA029);
                    }
                    creativeEditingData.A0A = ImmutableList.copyOf((Collection) arrayListA0u9);
                }
                creativeEditingData.A00 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0J = null;
                } else {
                    creativeEditingData.A0J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A08 = null;
                } else {
                    creativeEditingData.A08 = (PersistableRect) PersistableRect.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0K = null;
                } else {
                    creativeEditingData.A0K = parcel.readString();
                }
                int i22 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i22);
                int iA0210 = 0;
                while (iA0210 < i22) {
                    iA0210 = ECI.A02(parcel, DoodleParams.CREATOR, arrayListA0u10, iA0210);
                }
                creativeEditingData.A0B = ImmutableList.copyOf((Collection) arrayListA0u10);
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0L = null;
                } else {
                    creativeEditingData.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A06 = null;
                } else {
                    creativeEditingData.A06 = (ExternalShareParams) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0M = null;
                } else {
                    creativeEditingData.A0M = parcel.readString();
                }
                int i23 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i23);
                int iA0211 = 0;
                while (iA0211 < i23) {
                    iA0211 = ECI.A02(parcel, StickerParams.CREATOR, arrayListA0u11, iA0211);
                }
                creativeEditingData.A0C = ImmutableList.copyOf((Collection) arrayListA0u11);
                creativeEditingData.A0D = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                creativeEditingData.A0Q = AnonymousClass001.A1P(parcel.readInt(), 1);
                creativeEditingData.A0R = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0N = null;
                } else {
                    creativeEditingData.A0N = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0O = null;
                } else {
                    creativeEditingData.A0O = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    creativeEditingData.A0E = null;
                } else {
                    int i24 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i24);
                    int iA0212 = 0;
                    while (iA0212 < i24) {
                        iA0212 = C18O.A02(parcel, arrayListA0u12, iA0212);
                    }
                    creativeEditingData.A0E = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                creativeEditingData.A02 = parcel.readInt();
                creativeEditingData.A01 = parcel.readFloat();
                creativeEditingData.A0S = ECI.A1Y(parcel);
                int i25 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i25);
                int iA0213 = 0;
                while (iA0213 < i25) {
                    iA0213 = ECI.A02(parcel, StickerParams.CREATOR, arrayListA0u13, iA0213);
                }
                creativeEditingData.A0F = ImmutableList.copyOf((Collection) arrayListA0u13);
                int i26 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i26);
                int iA015 = 0;
                while (iA015 < i26) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u14, iA015);
                }
                creativeEditingData.A0G = ImmutableList.copyOf((Collection) arrayListA0u14);
                if (parcel.readInt() == 0) {
                    creativeEditingData.A07 = null;
                } else {
                    creativeEditingData.A07 = (StoryBackgroundGradientColor) parcel.readParcelable(classLoaderA0Q8);
                }
                int i27 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i27);
                int iA0214 = 0;
                while (iA0214 < i27) {
                    iA0214 = ECI.A02(parcel, TextParams.CREATOR, arrayListA0u15, iA0214);
                }
                creativeEditingData.A0H = ImmutableList.copyOf((Collection) arrayListA0u15);
                creativeEditingData.A03 = parcel.readInt() != 0 ? (InspirationZoomCropParams) InspirationZoomCropParams.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i28 = parcel.readInt();
                while (iA028 < i28) {
                    iA028 = C18O.A02(parcel, hashSetA0x6, iA028);
                }
                creativeEditingData.A0P = Collections.unmodifiableSet(hashSetA0x6);
                groupedFoldersFieldList = creativeEditingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                C24750yX.A0G(parcel, 0);
                DoodleParams doodleParams = new DoodleParams();
                doodleParams.f3806id = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                float f = parcel.readFloat();
                float f2 = parcel.readFloat();
                float f3 = parcel.readFloat();
                float f4 = parcel.readFloat();
                float f5 = parcel.readFloat();
                C48675NGk c48675NGk = new C48675NGk();
                c48675NGk.A0A = string6;
                c48675NGk.A08 = string7;
                c48675NGk.A09 = doodleParams.f3806id;
                C48675NGk.A00(c48675NGk, f, f2, f3, f4);
                c48675NGk.A02 = f5;
                doodleParams.overlayParams = new RelativeImageOverlayParams(c48675NGk);
                notePromptResponseQueryResult = doodleParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                ExternalShareParams externalShareParams = new ExternalShareParams();
                AbstractC22353AkE.A1T(externalShareParams);
                externalShareParams.A00 = ECJ.A0h(parcel);
                externalShareParams.A03 = ECI.A1X(parcel);
                externalShareParams.A01 = parcel.readString();
                externalShareParams.A02 = parcel.readString();
                groupedFoldersFieldList = externalShareParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                MusicSaveParams musicSaveParams = new MusicSaveParams();
                AbstractC22353AkE.A1T(musicSaveParams);
                musicSaveParams.A01 = ECJ.A0h(parcel);
                musicSaveParams.A00 = parcel.readInt();
                groupedFoldersFieldList = musicSaveParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                MusicTrackParams musicTrackParams = new MusicTrackParams();
                if (ECI.A03(parcel, musicTrackParams) == 0) {
                    musicTrackParams.A0H = null;
                } else {
                    musicTrackParams.A0H = Pj9.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0P = null;
                } else {
                    musicTrackParams.A0P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0Q = null;
                } else {
                    musicTrackParams.A0Q = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0R = null;
                } else {
                    musicTrackParams.A0R = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0S = null;
                } else {
                    musicTrackParams.A0S = parcel.readString();
                }
                int i29 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i29);
                int iA0215 = 0;
                for (int i30 = 0; i30 < i29; i30++) {
                    AnonymousClass001.A1J(arrayListA0u16, parcel.readInt());
                }
                musicTrackParams.A0J = ImmutableList.copyOf((Collection) arrayListA0u16);
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0K = null;
                } else {
                    int i31 = parcel.readInt();
                    ArrayList arrayListA0u17 = AnonymousClass001.A0u(i31);
                    for (int i32 = 0; i32 < i31; i32++) {
                        arrayListA0u17.add(AbstractC44811L6q.A0R(parcel));
                    }
                    musicTrackParams.A0K = ImmutableList.copyOf((Collection) arrayListA0u17);
                }
                musicTrackParams.A0T = parcel.readString();
                musicTrackParams.A0U = parcel.readString();
                musicTrackParams.A03 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0L = null;
                } else {
                    int i33 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i33);
                    int iA0216 = 0;
                    while (iA0216 < i33) {
                        iA0216 = C18O.A02(parcel, arrayListA0u18, iA0216);
                    }
                    musicTrackParams.A0L = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                musicTrackParams.A0V = parcel.readString();
                musicTrackParams.A04 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0W = null;
                } else {
                    musicTrackParams.A0W = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0X = null;
                } else {
                    musicTrackParams.A0X = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0F = null;
                } else {
                    musicTrackParams.A0F = MJ8.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0Y = null;
                } else {
                    musicTrackParams.A0Y = parcel.readString();
                }
                musicTrackParams.A0j = AnonymousClass001.A1P(parcel.readInt(), 1);
                musicTrackParams.A05 = parcel.readInt();
                musicTrackParams.A06 = parcel.readInt();
                musicTrackParams.A0k = C18P.A1T(parcel);
                musicTrackParams.A0l = C18P.A1T(parcel);
                musicTrackParams.A0m = C18P.A1T(parcel);
                musicTrackParams.A0n = C18P.A1T(parcel);
                musicTrackParams.A0o = C18P.A1T(parcel);
                musicTrackParams.A0p = C18P.A1T(parcel);
                musicTrackParams.A0q = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0N = null;
                } else {
                    musicTrackParams.A0N = Boolean.valueOf(C18P.A1T(parcel));
                }
                musicTrackParams.A0r = C18P.A1T(parcel);
                musicTrackParams.A0s = C18P.A1T(parcel);
                musicTrackParams.A0t = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0Z = null;
                } else {
                    musicTrackParams.A0Z = parcel.readString();
                }
                musicTrackParams.A0a = parcel.readString();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0M = null;
                } else {
                    int i34 = parcel.readInt();
                    ArrayList arrayListA0u19 = AnonymousClass001.A0u(i34);
                    while (iA0215 < i34) {
                        iA0215 = ECI.A02(parcel, MusicBeatModel.CREATOR, arrayListA0u19, iA0215);
                    }
                    musicTrackParams.A0M = ImmutableList.copyOf((Collection) arrayListA0u19);
                }
                musicTrackParams.A00 = parcel.readFloat();
                musicTrackParams.A0b = parcel.readString();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0I = null;
                } else {
                    musicTrackParams.A0I = EnumC26022CNw.values()[parcel.readInt()];
                }
                musicTrackParams.A07 = parcel.readInt();
                musicTrackParams.A08 = parcel.readInt();
                musicTrackParams.A09 = parcel.readInt();
                musicTrackParams.A0A = parcel.readInt();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0c = null;
                } else {
                    musicTrackParams.A0c = parcel.readString();
                }
                musicTrackParams.A0B = parcel.readInt();
                musicTrackParams.A0C = parcel.readInt();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0d = null;
                } else {
                    musicTrackParams.A0d = parcel.readString();
                }
                musicTrackParams.A0D = parcel.readInt();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0e = null;
                } else {
                    musicTrackParams.A0e = parcel.readString();
                }
                musicTrackParams.A01 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0E = null;
                } else {
                    musicTrackParams.A0E = PgT.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0f = null;
                } else {
                    musicTrackParams.A0f = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0O = null;
                } else {
                    musicTrackParams.A0O = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    musicTrackParams.A0g = null;
                } else {
                    musicTrackParams.A0g = parcel.readString();
                }
                musicTrackParams.A0G = parcel.readInt() != 0 ? MJ2.values()[parcel.readInt()] : null;
                musicTrackParams.A0h = parcel.readString();
                musicTrackParams.A0i = C18P.A0j(parcel);
                musicTrackParams.A02 = parcel.readFloat();
                groupedFoldersFieldList = musicTrackParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                OverlayParamsHolder overlayParamsHolder = new OverlayParamsHolder();
                if (ECI.A03(parcel, overlayParamsHolder) == 0) {
                    overlayParamsHolder.A00 = null;
                } else {
                    overlayParamsHolder.A00 = (StickerParams) StickerParams.CREATOR.createFromParcel(parcel);
                }
                overlayParamsHolder.A01 = parcel.readInt() != 0 ? (TextParams) TextParams.CREATOR.createFromParcel(parcel) : null;
                groupedFoldersFieldList = overlayParamsHolder;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                RelativeImageOverlayParams relativeImageOverlayParams = new RelativeImageOverlayParams();
                if (ECI.A03(parcel, relativeImageOverlayParams) == 0) {
                    relativeImageOverlayParams.A05 = null;
                } else {
                    relativeImageOverlayParams.A05 = (InspirationCaptionStickerInfo) InspirationCaptionStickerInfo.CREATOR.createFromParcel(parcel);
                }
                relativeImageOverlayParams.A0B = ECI.A1X(parcel);
                relativeImageOverlayParams.A00 = parcel.readFloat();
                relativeImageOverlayParams.A01 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    relativeImageOverlayParams.A06 = null;
                } else {
                    relativeImageOverlayParams.A06 = (InspirationMusicStickerInfo) InspirationMusicStickerInfo.CREATOR.createFromParcel(parcel);
                }
                relativeImageOverlayParams.A02 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    relativeImageOverlayParams.A08 = null;
                } else {
                    relativeImageOverlayParams.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    relativeImageOverlayParams.A07 = null;
                } else {
                    relativeImageOverlayParams.A07 = (InspirationTimedElementParams) InspirationTimedElementParams.CREATOR.createFromParcel(parcel);
                }
                relativeImageOverlayParams.A03 = parcel.readFloat();
                relativeImageOverlayParams.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                relativeImageOverlayParams.A0A = C18P.A0j(parcel);
                relativeImageOverlayParams.A04 = parcel.readFloat();
                groupedFoldersFieldList = relativeImageOverlayParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                RemixParams remixParams = new RemixParams();
                if (ECI.A03(parcel, remixParams) == 0) {
                    remixParams.A07 = null;
                } else {
                    remixParams.A07 = parcel.readString();
                }
                remixParams.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    remixParams.A08 = null;
                } else {
                    remixParams.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    remixParams.A03 = null;
                } else {
                    remixParams.A03 = (PersistableRect) PersistableRect.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    remixParams.A02 = null;
                } else {
                    remixParams.A02 = (MediaData) MediaData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    remixParams.A04 = null;
                } else {
                    remixParams.A04 = (PersistableRect) PersistableRect.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    remixParams.A05 = null;
                } else {
                    remixParams.A05 = (PersistableRect) PersistableRect.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    remixParams.A06 = null;
                } else {
                    remixParams.A06 = (PersistableRect) PersistableRect.CREATOR.createFromParcel(parcel);
                }
                remixParams.A09 = parcel.readString();
                remixParams.A01 = parcel.readInt() != 0 ? Pg8.values()[parcel.readInt()] : null;
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i35 = parcel.readInt();
                int iA0217 = 0;
                while (iA0217 < i35) {
                    iA0217 = C18O.A02(parcel, hashSetA0x7, iA0217);
                }
                remixParams.A0A = Collections.unmodifiableSet(hashSetA0x7);
                groupedFoldersFieldList = remixParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                C24750yX.A0G(parcel, 0);
                StickerParams stickerParams = new StickerParams();
                stickerParams.f3807id = parcel.readString();
                stickerParams.uniqueId = parcel.readString();
                stickerParams.frameCreditText = parcel.readString();
                float f6 = parcel.readFloat();
                String string8 = parcel.readString();
                float f7 = parcel.readFloat();
                float f8 = parcel.readFloat();
                float f9 = parcel.readFloat();
                float f10 = parcel.readFloat();
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                stickerParams.isFlipped = C18P.A1S(parcel);
                stickerParams.isSelectable = C18P.A1S(parcel);
                stickerParams.isFrameItem = C18P.A1S(parcel);
                InspirationMusicStickerInfo inspirationMusicStickerInfo = parcel.readInt() != 0 ? (InspirationMusicStickerInfo) C18O.A07(parcel, InspirationMusicStickerInfo.class) : null;
                InspirationCaptionStickerInfo inspirationCaptionStickerInfo = parcel.readInt() != 0 ? (InspirationCaptionStickerInfo) C18O.A07(parcel, InspirationCaptionStickerInfo.class) : null;
                InspirationTimedElementParams inspirationTimedElementParams = parcel.readInt() != 0 ? (InspirationTimedElementParams) C18O.A07(parcel, InspirationTimedElementParams.class) : null;
                C48675NGk c48675NGk2 = new C48675NGk();
                c48675NGk2.A0A = string8;
                c48675NGk2.A09 = stickerParams.uniqueId;
                C48675NGk.A00(c48675NGk2, f7, f8, f9, f10);
                c48675NGk2.A02 = f6;
                c48675NGk2.A0B = zA1N;
                c48675NGk2.A06 = inspirationMusicStickerInfo;
                c48675NGk2.A05 = inspirationCaptionStickerInfo;
                c48675NGk2.A07 = inspirationTimedElementParams;
                stickerParams.overlayParams = new RelativeImageOverlayParams(c48675NGk2);
                stickerParams.stickerType = parcel.readString();
                stickerParams.forceStaticBurn = parcel.readInt() != 0;
                notePromptResponseQueryResult = stickerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                StoryBackgroundGradientColor storyBackgroundGradientColor = new StoryBackgroundGradientColor();
                storyBackgroundGradientColor.A00 = ECI.A03(parcel, storyBackgroundGradientColor);
                storyBackgroundGradientColor.A01 = parcel.readInt();
                groupedFoldersFieldList = storyBackgroundGradientColor;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                C24750yX.A0G(parcel, 0);
                SwipeableParams swipeableParams = new SwipeableParams();
                swipeableParams.A02 = "";
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(StickerParams.CREATOR);
                if (arrayListCreateTypedArrayList == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                swipeableParams.A03 = ImmutableList.copyOf((Collection) arrayListCreateTypedArrayList);
                String string9 = parcel.readString();
                if (string9 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                swipeableParams.A02 = string9;
                swipeableParams.A00 = AbstractC22359AkK.A0u(parcel, 4);
                String string10 = parcel.readString();
                if (string10 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                swipeableParams.A01 = string10;
                notePromptResponse = swipeableParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                C24750yX.A0G(parcel, 0);
                TextParams textParams = new TextParams();
                textParams.f3808id = parcel.readString();
                textParams.uniqueId = parcel.readString();
                String string11 = parcel.readString();
                textParams.textString = parcel.readString();
                float f11 = parcel.readFloat();
                float f12 = parcel.readFloat();
                float f13 = parcel.readFloat();
                float f14 = parcel.readFloat();
                float f15 = parcel.readFloat();
                textParams.textColor = parcel.readInt();
                textParams.isSelectable = AnonymousClass001.A1N(parcel.readInt());
                textParams.isFrameItem = parcel.readInt() != 0;
                InspirationTimedElementParams inspirationTimedElementParams2 = parcel.readInt() != 0 ? (InspirationTimedElementParams) C18O.A07(parcel, InspirationTimedElementParams.class) : null;
                C48675NGk c48675NGk3 = new C48675NGk();
                c48675NGk3.A0A = string11;
                c48675NGk3.A09 = textParams.uniqueId;
                C48675NGk.A00(c48675NGk3, f11, f12, f13, f14);
                c48675NGk3.A02 = f15;
                c48675NGk3.A07 = inspirationTimedElementParams2;
                textParams.overlayParams = new RelativeImageOverlayParams(c48675NGk3);
                notePromptResponseQueryResult = textParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                VideoTrimParams videoTrimParams = new VideoTrimParams();
                videoTrimParams.A03 = AnonymousClass001.A1P(ECI.A03(parcel, videoTrimParams), 1);
                videoTrimParams.A04 = C18P.A1T(parcel);
                videoTrimParams.A05 = ECI.A1Z(parcel);
                videoTrimParams.A00 = parcel.readInt();
                videoTrimParams.A01 = parcel.readInt();
                videoTrimParams.A02 = parcel.readInt();
                groupedFoldersFieldList = videoTrimParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                AudioClip audioClip = new AudioClip();
                audioClip.A00 = ECI.A03(parcel, audioClip);
                audioClip.A04 = parcel.readString();
                audioClip.A01 = parcel.readInt();
                audioClip.A02 = parcel.readInt();
                audioClip.A03 = parcel.readInt();
                audioClip.A05 = parcel.readString();
                groupedFoldersFieldList = audioClip;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                AudioTrackParams audioTrackParams = new AudioTrackParams();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(audioTrackParams);
                int i36 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i36);
                int iA016 = 0;
                while (iA016 < i36) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u20, iA016);
                }
                audioTrackParams.A03 = ImmutableList.copyOf((Collection) arrayListA0u20);
                audioTrackParams.A01 = parcel.readInt();
                audioTrackParams.A02 = parcel.readInt();
                audioTrackParams.A05 = AbstractC165627oS.A1V(parcel.readInt());
                audioTrackParams.A04 = ECJ.A0h(parcel);
                audioTrackParams.A00 = parcel.readFloat();
                groupedFoldersFieldList = audioTrackParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                notePromptResponse = new PersistableRect(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                Folder folder = new Folder();
                folder.A01 = ECI.A0x(parcel, folder);
                folder.A02 = parcel.readString();
                folder.A03 = parcel.readString();
                folder.A00 = parcel.readInt();
                folder.A04 = ECI.A1X(parcel);
                groupedFoldersFieldList = folder;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                GroupedFolders groupedFolders = new GroupedFolders();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(groupedFolders);
                ImmutableMap immutableMapCopyOf2 = null;
                int iA0218 = 0;
                if (parcel.readInt() == 0) {
                    groupedFolders.A00 = null;
                } else {
                    int i37 = parcel.readInt();
                    ArrayList arrayListA0u21 = AnonymousClass001.A0u(i37);
                    int iA017 = 0;
                    while (iA017 < i37) {
                        iA017 = C18O.A01(parcel, classLoaderA0Q10, arrayListA0u21, iA017);
                    }
                    groupedFolders.A00 = ImmutableList.copyOf((Collection) arrayListA0u21);
                }
                if (parcel.readInt() != 0) {
                    HashMap mapA0w3 = AnonymousClass001.A0w();
                    int i38 = parcel.readInt();
                    for (int i39 = 0; i39 < i38; i39++) {
                        mapA0w3.put(parcel.readString(), parcel.readParcelable(classLoaderA0Q10));
                    }
                    immutableMapCopyOf2 = ImmutableMap.copyOf((Map) mapA0w3);
                }
                groupedFolders.A01 = immutableMapCopyOf2;
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i40 = parcel.readInt();
                while (iA0218 < i40) {
                    iA0218 = C18O.A02(parcel, hashSetA0x8, iA0218);
                }
                groupedFolders.A02 = Collections.unmodifiableSet(hashSetA0x8);
                groupedFoldersFieldList = groupedFolders;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                GroupedFoldersFieldList groupedFoldersFieldList2 = new GroupedFoldersFieldList();
                if (ECI.A03(parcel, groupedFoldersFieldList2) == 0) {
                    immutableListCopyOf = null;
                } else {
                    int i41 = parcel.readInt();
                    ArrayList arrayListA0u22 = AnonymousClass001.A0u(i41);
                    int iA0219 = 0;
                    while (iA0219 < i41) {
                        iA0219 = C18O.A02(parcel, arrayListA0u22, iA0219);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u22);
                }
                groupedFoldersFieldList2.A00 = immutableListCopyOf;
                groupedFoldersFieldList = groupedFoldersFieldList2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = groupedFoldersFieldList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                C24750yX.A0G(parcel, 0);
                PlatformAppCall platformAppCall = new PlatformAppCall();
                platformAppCall.A05 = parcel.readString();
                platformAppCall.A00 = parcel.readInt();
                platformAppCall.A06 = parcel.readString();
                platformAppCall.A01 = parcel.readString();
                platformAppCall.A04 = parcel.readString();
                platformAppCall.A02 = parcel.readString();
                platformAppCall.A03 = parcel.readString();
                platformAppCall.A07 = parcel.readString();
                platformAppCall.A08 = parcel.readString();
                boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
                if (zArrCreateBooleanArray == null) {
                    throw AnonymousClass001.A0O();
                }
                platformAppCall.A09 = zArrCreateBooleanArray[0];
                notePromptResponseQueryResult = platformAppCall;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                C24750yX.A0G(parcel, 0);
                OpenGraphActionRobotext openGraphActionRobotext = new OpenGraphActionRobotext();
                openGraphActionRobotext.A01 = AnonymousClass001.A0t();
                openGraphActionRobotext.setRobotext(parcel.readString());
                parcel.readList(openGraphActionRobotext.A01, OpenGraphActionRobotext.Span.class.getClassLoader());
                notePromptResponse = openGraphActionRobotext;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                C24750yX.A0G(parcel, 0);
                OpenGraphActionRobotext.Span span = new OpenGraphActionRobotext.Span();
                span.start = parcel.readInt();
                span.length = parcel.readInt();
                notePromptResponseQueryResult = span;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                C24750yX.A0G(parcel, 0);
                OpenGraphObject openGraphObject = new OpenGraphObject();
                openGraphObject.A02 = parcel.readString();
                openGraphObject.A00 = parcel.readString();
                openGraphObject.A01 = parcel.readString();
                notePromptResponseQueryResult = openGraphObject;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                C24750yX.A0G(parcel, 0);
                GetRobotextPreviewMethod$Params getRobotextPreviewMethod$Params = new GetRobotextPreviewMethod$Params();
                getRobotextPreviewMethod$Params.A04 = parcel.readString();
                getRobotextPreviewMethod$Params.A00 = parcel.readString();
                getRobotextPreviewMethod$Params.A01 = parcel.readString();
                getRobotextPreviewMethod$Params.A02 = parcel.readString();
                getRobotextPreviewMethod$Params.A03 = parcel.readString();
                notePromptResponseQueryResult = getRobotextPreviewMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                C24750yX.A0G(parcel, 0);
                PublishOpenGraphActionMethod$Params publishOpenGraphActionMethod$Params = new PublishOpenGraphActionMethod$Params(parcel);
                String string12 = parcel.readString();
                if (string12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                publishOpenGraphActionMethod$Params.A00 = string12;
                Serializable serializable3 = parcel.readSerializable();
                C24750yX.A0K(serializable3, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                publishOpenGraphActionMethod$Params.A05 = (HashMap) serializable3;
                Serializable serializable4 = parcel.readSerializable();
                C24750yX.A0K(serializable4, "null cannot be cast to non-null type java.util.HashSet<kotlin.Long>");
                publishOpenGraphActionMethod$Params.A06 = (HashSet) serializable4;
                publishOpenGraphActionMethod$Params.A04 = parcel.readString();
                publishOpenGraphActionMethod$Params.A03 = parcel.readString();
                publishOpenGraphActionMethod$Params.A02 = parcel.readString();
                publishOpenGraphActionMethod$Params.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                publishOpenGraphActionMethod$Params.A07 = parcel.readInt() == 1;
                String string13 = parcel.readString();
                if (string13 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                publishOpenGraphActionMethod$Params.A01 = string13;
                uploadStagingResourcePhotoMethod$Params = publishOpenGraphActionMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = uploadStagingResourcePhotoMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                C24750yX.A0G(parcel, 0);
                UploadStagingResourcePhotosOperation$Params uploadStagingResourcePhotosOperation$Params = new UploadStagingResourcePhotosOperation$Params();
                Serializable serializable5 = parcel.readSerializable();
                C24750yX.A0K(serializable5, "null cannot be cast to non-null type com.google.common.collect.ImmutableMap<android.net.Uri, android.graphics.Bitmap>");
                uploadStagingResourcePhotosOperation$Params.A00 = (ImmutableMap) serializable5;
                uploadStagingResourcePhotoMethod$Params = uploadStagingResourcePhotosOperation$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = uploadStagingResourcePhotoMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                C24750yX.A0G(parcel, 0);
                GetAppNameMethod$Params getAppNameMethod$Params = new GetAppNameMethod$Params();
                getAppNameMethod$Params.A00 = parcel.readString();
                uploadStagingResourcePhotoMethod$Params = getAppNameMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = uploadStagingResourcePhotoMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                C24750yX.A0G(parcel, 0);
                GetAppPermissionsMethod$Params getAppPermissionsMethod$Params = new GetAppPermissionsMethod$Params();
                getAppPermissionsMethod$Params.A00 = parcel.readString();
                notePromptResponseQueryResult = getAppPermissionsMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                C24750yX.A0G(parcel, 0);
                GetAppPermissionsMethod$Result getAppPermissionsMethod$Result = new GetAppPermissionsMethod$Result();
                getAppPermissionsMethod$Result.A01 = AbstractC93754aD.A1R(parcel.readByte());
                List<String> listA0t2 = AnonymousClass001.A0t();
                getAppPermissionsMethod$Result.A00 = listA0t2;
                parcel.readStringList(listA0t2);
                notePromptResponseQueryResult = getAppPermissionsMethod$Result;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C24750yX.A0G(parcel, 0);
                GetCanonicalProfileIdsMethod$Params getCanonicalProfileIdsMethod$Params = new GetCanonicalProfileIdsMethod$Params();
                getCanonicalProfileIdsMethod$Params.A00 = parcel.createStringArrayList();
                uploadStagingResourcePhotoMethod$Params = getCanonicalProfileIdsMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = uploadStagingResourcePhotoMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                notePromptResponse = new ProxiedAppMethodParams(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                C24750yX.A0G(parcel, 0);
                ResolveTaggableProfileIdsMethod$Params resolveTaggableProfileIdsMethod$Params = new ResolveTaggableProfileIdsMethod$Params();
                resolveTaggableProfileIdsMethod$Params.A00 = parcel.createStringArrayList();
                uploadStagingResourcePhotoMethod$Params = resolveTaggableProfileIdsMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = uploadStagingResourcePhotoMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                C24750yX.A0G(parcel, 0);
                UploadStagingResourcePhotoMethod$Params uploadStagingResourcePhotoMethod$Params2 = new UploadStagingResourcePhotoMethod$Params();
                String string14 = parcel.readString();
                if (string14 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uploadStagingResourcePhotoMethod$Params2.A01 = string14;
                Parcelable parcelable = parcel.readParcelable(null);
                if (parcelable == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                uploadStagingResourcePhotoMethod$Params2.A00 = (Bitmap) parcelable;
                uploadStagingResourcePhotoMethod$Params = uploadStagingResourcePhotoMethod$Params2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = uploadStagingResourcePhotoMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                int iA018 = ECI.A01(parcel);
                ColorFilterGlobalSetting colorFilterGlobalSetting = new ColorFilterGlobalSetting();
                colorFilterGlobalSetting.A00 = iA018;
                notePromptResponseQueryResult = colorFilterGlobalSetting;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                C24750yX.A0G(parcel, 0);
                User user = (User) C18O.A07(parcel, LightweightInteractions.class);
                int i42 = parcel.readInt();
                ArrayList arrayListA0u23 = AnonymousClass001.A0u(i42);
                int iA0220 = 0;
                while (iA0220 != i42) {
                    iA0220 = ECI.A02(parcel, Reaction.CREATOR, arrayListA0u23, iA0220);
                }
                C24750yX.A0G(user, 1);
                LightweightInteractions lightweightInteractions = new LightweightInteractions();
                lightweightInteractions.A00 = user;
                lightweightInteractions.A01 = arrayListA0u23;
                notePromptResponseQueryResult = lightweightInteractions;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                C24750yX.A0G(parcel, 0);
                long j = parcel.readLong();
                User user2 = (User) C18O.A07(parcel, NotePrompt.class);
                String string15 = parcel.readString();
                long j2 = parcel.readLong();
                long j3 = parcel.readLong();
                int i43 = parcel.readInt();
                NotePromptResponse notePromptResponse2 = (NotePromptResponse) (parcel.readInt() == 0 ? null : NotePromptResponse.CREATOR.createFromParcel(parcel));
                NotePromptResponse notePromptResponse3 = (NotePromptResponse) (parcel.readInt() == 0 ? null : NotePromptResponse.CREATOR.createFromParcel(parcel));
                if (parcel.readInt() == 0) {
                    arrayListA0u2 = null;
                } else {
                    int i44 = parcel.readInt();
                    arrayListA0u2 = AnonymousClass001.A0u(i44);
                    int iA0221 = 0;
                    while (iA0221 != i44) {
                        iA0221 = ECI.A02(parcel, NotePromptResponse.CREATOR, arrayListA0u2, iA0221);
                    }
                }
                notePromptResponse = new NotePrompt(notePromptResponse2, notePromptResponse3, user2, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), string15, arrayListA0u2, i43, j, j2, j3, C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                String strA15 = AbstractC165627oS.A15(parcel);
                boolean zA1S = C18P.A1S(parcel);
                NotePromptPaginationInfo notePromptPaginationInfo = new NotePromptPaginationInfo();
                notePromptPaginationInfo.A00 = strA15;
                notePromptPaginationInfo.A01 = zA1S;
                notePromptResponseQueryResult = notePromptPaginationInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                C24750yX.A0G(parcel, 0);
                notePromptResponse = new NotePromptResponse((NotePrompt) NotePrompt.CREATOR.createFromParcel(parcel), (User) C18O.A07(parcel, NotePromptResponse.class), parcel.readString(), parcel.readLong(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                if (ECI.A01(parcel) == 0) {
                    arrayListA0u = null;
                } else {
                    int i45 = parcel.readInt();
                    arrayListA0u = AnonymousClass001.A0u(i45);
                    int iA0222 = 0;
                    while (iA0222 != i45) {
                        iA0222 = ECI.A02(parcel, NotePromptResponse.CREATOR, arrayListA0u, iA0222);
                    }
                }
                NotePromptPaginationInfo notePromptPaginationInfo2 = (NotePromptPaginationInfo) NotePromptPaginationInfo.CREATOR.createFromParcel(parcel);
                C24750yX.A0G(notePromptPaginationInfo2, 2);
                NotePromptResponseQueryResult notePromptResponseQueryResult2 = new NotePromptResponseQueryResult();
                notePromptResponseQueryResult2.A01 = arrayListA0u;
                notePromptResponseQueryResult2.A00 = notePromptPaginationInfo2;
                notePromptResponseQueryResult = notePromptResponseQueryResult2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                notePromptResponse = notePromptResponseQueryResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2680$t) {
            case 0:
                return new P2pCardFormParams[i];
            case 1:
                return new CardFormAnalyticsParams[i];
            case 2:
                return new CardFormCommonParams[i];
            case 3:
                return new CardFormStyleParams[i];
            case 4:
                return new ValidatePaymentCardBinParams[i];
            case 5:
                return new ValidatePaymentCardBinResult[i];
            case 6:
                return new AdditionalFields[i];
            case 7:
                return new AltPayPaymentMethod[i];
            case 8:
                return new AltPayPricepoint[i];
            case 9:
                return new AltpayPaymentOption[i];
            case 10:
                return new BankAccount[i];
            case 11:
                return new BillingAddress[i];
            case 12:
                return new CardFormHeaderParams[i];
            case 13:
                return new CreditCard[i];
            case 14:
                return new NetBankingMethod[i];
            case 15:
                return new NewCreditCardOption[i];
            case 16:
                return new NewNetBankingOption[i];
            case 17:
                return new NewPayPalOption[i];
            case 18:
                return new NewTopLevelNetBankingOption[i];
            case 19:
                return new PayPalBillingAgreement[i];
            case 20:
                return new PayPalJwtToken[i];
            case 21:
                return new PaymentMethodsInfo[i];
            case 22:
                return new SendPaymentBankDetails[i];
            case 23:
                return new StoredValueAccountPaymentMethod[i];
            case 24:
                return new PaymentMethodsPickerScreenConfig[i];
            case 25:
                return new PaymentMethodsCoreClientData[i];
            case 26:
                return new PaymentMethodsPickerRunTimeData[i];
            case 27:
                return new PaymentMethodsPickerScreenFetcherParams[i];
            case 28:
                return new GetPaymentMethodsInfoParams[i];
            case 29:
                return new PickerScreenAnalyticsParams[i];
            case 30:
                return new PickerScreenCommonConfig[i];
            case 31:
                return new PickerScreenStyleParams[i];
            case 32:
                return new SimplePickerScreenFetcherParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new ReceiptCommonParams[i];
            case 34:
                return new ReceiptComponentControllerParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ShippingAddressPickerRunTimeData[i];
            case 36:
                return new ShippingCoreClientData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new ShippingPickerScreenConfig[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new AddressFormConfig[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new AddressFormField[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new AddressFormFieldList[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new PaymentsFormSelectFieldItem[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new PaymentsFormValidationRule[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new ShippingAddressFormInput[i];
            case 44:
                return new ShippingCommonParams[i];
            case 45:
                return new SimpleMailingAddress[i];
            case 46:
                return new ShippingOptionPickerRunTimeData[i];
            case 47:
                return new ShippingOptionPickerScreenConfig[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new EditPayPalScreenExtraData[i];
            case 49:
                return new PayPalConsentScreenExtraData[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new PaymentsSimpleScreenParams[i];
            case 51:
                return new MediaGridTextLayoutParams[i];
            case 52:
                return new PaymentsCountdownTimerParams[i];
            case 53:
                return new PaymentsWebViewOnlinePaymentParams[i];
            case 54:
                return new PaymentsWebViewParams[i];
            case 55:
                return new FaceBox[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new FaceBoxStub[i];
            case 57:
                return new Tag[i];
            case 58:
                return new TagPoint[i];
            case 59:
                return new AIBackdropParams[i];
            case 60:
                return new AiImagineParams[i];
            case 61:
                return new CreativeEditingData[i];
            case 62:
                return new DoodleParams[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new ExternalShareParams[i];
            case 64:
                return new MusicSaveParams[i];
            case 65:
                return new MusicTrackParams[i];
            case 66:
                return new OverlayParamsHolder[i];
            case 67:
                return new RelativeImageOverlayParams[i];
            case 68:
                return new RemixParams[i];
            case 69:
                return new StickerParams[i];
            case 70:
                return new StoryBackgroundGradientColor[i];
            case 71:
                return new SwipeableParams[i];
            case 72:
                return new TextParams[i];
            case 73:
                return new VideoTrimParams[i];
            case 74:
                return new AudioClip[i];
            case 75:
                return new AudioTrackParams[i];
            case 76:
                return new PersistableRect[i];
            case 77:
                return new Folder[i];
            case 78:
                return new GroupedFolders[i];
            case 79:
                return new GroupedFoldersFieldList[i];
            case 80:
                return new PlatformAppCall[i];
            case 81:
                return new OpenGraphActionRobotext[i];
            case 82:
                return new OpenGraphActionRobotext.Span[i];
            case 83:
                return new OpenGraphObject[i];
            case 84:
                return new GetRobotextPreviewMethod$Params[i];
            case 85:
                return new PublishOpenGraphActionMethod$Params[i];
            case 86:
                return new UploadStagingResourcePhotosOperation$Params[i];
            case 87:
                return new GetAppNameMethod$Params[i];
            case 88:
                return new GetAppPermissionsMethod$Params[i];
            case 89:
                return new GetAppPermissionsMethod$Result[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new GetCanonicalProfileIdsMethod$Params[i];
            case 91:
                return new ProxiedAppMethodParams[i];
            case 92:
                return new ResolveTaggableProfileIdsMethod$Params[i];
            case 93:
                return new UploadStagingResourcePhotoMethod$Params[i];
            case 94:
                return new ColorFilterGlobalSetting[i];
            case 95:
                return new LightweightInteractions[i];
            case 96:
                return new NotePrompt[i];
            case 97:
                return new NotePromptPaginationInfo[i];
            case 98:
                return new NotePromptResponse[i];
            case 99:
                return new NotePromptResponseQueryResult[i];
            default:
                return C18N.A1Z();
        }
    }
}
