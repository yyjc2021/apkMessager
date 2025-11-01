package p000X;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.locale.Country;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.ipc.media.MediaItem;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.pages.app.message.p2p.markaspaid.model.PagesMarkAsPaidP2pPaymentData;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.payments.contactinfo.model.ContactInfoType;
import com.facebook.payments.contactinfo.model.EmailContactInfo;
import com.facebook.payments.contactinfo.model.EmailInfoCheckoutParams;
import com.facebook.payments.contactinfo.model.PhoneNumberContactInfo;
import com.facebook.payments.contactinfo.picker.ContactInfoPickerScreenConfig;
import com.facebook.payments.contactinfo.protocol.model.ContactInfoProtocolResult;
import com.facebook.payments.contactinfo.protocol.model.GetEmailContactInfoResult;
import com.facebook.payments.contactinfo.protocol.model.GetPhoneNumberContactInfoResult;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.form.model.AmountFormData;
import com.facebook.payments.form.model.CouponFormData;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.FormRowDefinition;
import com.facebook.payments.form.model.ItemFormData;
import com.facebook.payments.form.model.NoteFormData;
import com.facebook.payments.form.model.PaymentsFormData;
import com.facebook.payments.form.model.PaymentsFormDecoratorParams;
import com.facebook.payments.form.model.PaymentsFormParams;
import com.facebook.payments.form.model.ShippingMethodFormData;
import com.facebook.payments.invoice.creation.p087v2.model.ImageData;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.invoice.creation.p087v2.model.SourcedImagesData;
import com.facebook.payments.invoice.protocol.InvoiceCartScreenConfigFetchParams;
import com.facebook.payments.invoice.protocol.InvoiceConfigParams;
import com.facebook.payments.invoice.protocol.InvoiceConfigResult;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.MediaGridTextLayoutParams;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarStyle;
import com.facebook.payments.p093ui.titlebar.model.PaymentsTitleBarTitleStyle;
import com.facebook.payments.p2m.attachreceipt.models.BankAccountDetail;
import com.facebook.payments.p2m.attachreceipt.models.BankDetailsComponent;
import com.facebook.payments.p2m.attachreceipt.models.ConfirmButtonComponent;
import com.facebook.payments.p2m.attachreceipt.models.OffsiteBankTransferScreen;
import com.facebook.payments.p2m.attachreceipt.models.PhotoUploadComponent;
import com.facebook.payments.p2m.buyershipping.models.ShippingAddress;
import com.facebook.payments.p2m.invoicecreation.config.shared.P2mPaymentConfig;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.payments.p2m.nux.model.P2mNuxModel;
import com.facebook.payments.p2m.nux.model.P2mNuxValuePropModel;
import com.facebook.payments.p2p.datamodel.GeneralP2pPaymentCustomConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.datamodel.P2pPaymentMemoViewConfig;
import com.facebook.payments.p2p.form.PaymentSectionsParams;
import com.facebook.payments.p2p.interfaces.P2pPaymentCustomConfig;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorConfiguration;
import com.facebook.payments.p2p.messenger.common.idv.IdvPhaseLifecycleData;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryLoaderResult;
import com.facebook.payments.p2p.messenger.core.share.PaymentEligibleShareExtras;
import com.facebook.payments.p2p.messenger.utils.sync.delta.PaymentsPrefetchedSyncData;
import com.facebook.payments.p2p.model.Address;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.model.CommerceOrder;
import com.facebook.payments.p2p.model.MarketplaceTransactionDisclaimerScreenDataParcelable;
import com.facebook.payments.p2p.model.P2pCreditCard;
import com.facebook.payments.p2p.model.P2pCreditCardWrapper;
import com.facebook.payments.p2p.model.P2pPromotionScreenInfoParcelable;
import com.facebook.payments.p2p.model.P2pThemeOrGiftWrap;
import com.facebook.payments.p2p.model.PartialPaymentCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.model.PaymentTransaction;
import com.facebook.payments.p2p.model.Receiver;
import com.facebook.payments.p2p.model.Sender;
import com.facebook.payments.p2p.model.VerificationFollowUpAction;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.facebook.payments.p2p.model.verification.UserInput;
import com.facebook.payments.p2p.paypal.P2pPaypalFundingOptionsParams;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionData;
import com.facebook.payments.p2p.paypal.PaypalFundingOptionPaymentMethod;
import com.facebook.payments.p2p.phases.PaymentPhaseWrapper;
import com.facebook.payments.p2p.protocol.theme.Themeable;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardParams;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardResult;
import com.facebook.payments.p2p.service.model.cards.DeletePaymentCardParams;
import com.facebook.payments.p2p.service.model.cards.EditPaymentCardParams;
import com.facebook.payments.p2p.service.model.cards.FetchPaymentCardsResult;
import com.facebook.payments.p2p.service.model.cards.SetPrimaryCardParams;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityParams;
import com.facebook.payments.p2p.service.model.eligibility.FetchP2PSendEligibilityResult;
import com.facebook.payments.p2p.service.model.moneypenny.MoneyPennyPlaceOrderParams;
import com.facebook.payments.p2p.service.model.moneypenny.MoneyPennyPlaceOrderResult;
import com.facebook.payments.p2p.service.model.request.CancelPaymentRequestParams;
import com.facebook.payments.p2p.service.model.request.CreateGroupRequestParams;
import com.facebook.payments.p2p.service.model.request.CreateGroupRequestResult;
import com.facebook.payments.p2p.service.model.request.CreatePaymentRequestParams;
import com.facebook.payments.p2p.service.model.request.DeclinePaymentRequestParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsParams;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsResult;
import com.facebook.payments.p2p.service.model.sync.FetchIrisSequenceIdResult;
import com.facebook.payments.p2p.service.model.transactions.CancelPaymentTransactionParams;
import com.facebook.payments.p2p.service.model.transactions.DeclinePaymentParams;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsParams;
import com.facebook.payments.p2p.service.model.transactions.FetchMoreTransactionsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchPaymentTransactionParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListParams;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListResult;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionPaymentCardParams;
import com.facebook.payments.p2p.service.model.transactions.MutatePaymentPlatformContextParams;
import com.facebook.payments.p2p.service.model.transactions.PostTransactionScreenData;
import com.facebook.payments.p2p.service.model.transactions.SendCampaignPaymentMessageParams;
import com.facebook.payments.p2p.service.model.transactions.SendCampaignPaymentMessageResult;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageParams;
import com.facebook.payments.p2p.service.model.transactions.SendPaymentMessageResult;
import com.facebook.payments.p2p.service.model.verification.VerifyPaymentParams;
import com.facebook.payments.p2p.service.model.verification.VerifyPaymentResult;
import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.picker.model.PickerScreenCommonConfig;
import com.facebook.payments.picker.model.RowItemLaunchMode;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.NRt */
/* loaded from: classes9.dex */
public final class C48759NRt implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2811$t;

    public C48759NRt(int i) {
        this.f2811$t = i;
    }

    public static C48759NRt A00(int i) {
        return new C48759NRt(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:962:0x1372 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Optional optionalM407of;
        Parcelable parcelable;
        Parcelable paymentsPrefetchedSyncData;
        switch (this.f2811$t) {
            case 0:
                ContactInfoPickerScreenConfig contactInfoPickerScreenConfig = new ContactInfoPickerScreenConfig();
                contactInfoPickerScreenConfig.pickerScreenCommonParams = (PickerScreenCommonConfig) C18O.A07(parcel, PickerScreenCommonConfig.class);
                contactInfoPickerScreenConfig.A01 = C51T.A05(parcel, ContactInfoType.class.getClassLoader());
                contactInfoPickerScreenConfig.rowItemLaunchMode = (RowItemLaunchMode) C51T.A06(parcel, RowItemLaunchMode.class);
                contactInfoPickerScreenConfig.A00 = (EmailInfoCheckoutParams) C18O.A07(parcel, EmailInfoCheckoutParams.class);
                parcelable = contactInfoPickerScreenConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                return paymentsPrefetchedSyncData;
            case 1:
                ContactInfoProtocolResult contactInfoProtocolResult = new ContactInfoProtocolResult();
                contactInfoProtocolResult.mContactInfoId = parcel.readString();
                parcelable = contactInfoProtocolResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                GetEmailContactInfoResult getEmailContactInfoResult = new GetEmailContactInfoResult();
                getEmailContactInfoResult.A00 = ECI.A0j(parcel, EmailContactInfo.class);
                parcelable = getEmailContactInfoResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                GetPhoneNumberContactInfoResult getPhoneNumberContactInfoResult = new GetPhoneNumberContactInfoResult();
                getPhoneNumberContactInfoResult.A00 = ECI.A0j(parcel, PhoneNumberContactInfo.class);
                parcelable = getPhoneNumberContactInfoResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                Parcelable.Creator creator = CurrencyAmount.CREATOR;
                paymentsPrefetchedSyncData = new CurrencyAmount(parcel.readString(), (BigDecimal) parcel.readSerializable());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                PaymentsDecoratorParams paymentsDecoratorParams = new PaymentsDecoratorParams();
                paymentsDecoratorParams.paymentsDecoratorAnimation = (PaymentsDecoratorAnimation) C51T.A06(parcel, PaymentsDecoratorAnimation.class);
                paymentsDecoratorParams.paymentsTitleBarStyle = (PaymentsTitleBarStyle) C51T.A06(parcel, PaymentsTitleBarStyle.class);
                paymentsDecoratorParams.paymentsTitleBarTitleStyle = (PaymentsTitleBarTitleStyle) C51T.A06(parcel, PaymentsTitleBarTitleStyle.class);
                paymentsDecoratorParams.paymentsTitleBarButtonText = parcel.readString();
                paymentsDecoratorParams.paymentsPayBarButtonText = parcel.readString();
                int i = parcel.readInt();
                if (i == 0) {
                    optionalM407of = null;
                } else if (i == 1) {
                    optionalM407of = Absent.INSTANCE;
                } else {
                    if (i != 2) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("Invalid state of the parcel to read Optional from: ", i));
                    }
                    Integer numA07 = C51T.A07(parcel);
                    Preconditions.checkNotNull(numA07);
                    optionalM407of = Optional.m407of(numA07);
                }
                paymentsDecoratorParams.A00 = optionalM407of;
                paymentsDecoratorParams.isFullScreenModal = C51T.A0L(parcel);
                parcelable = paymentsDecoratorParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                AmountFormData amountFormData = new AmountFormData();
                ClassLoader classLoaderA0Q = C18O.A0Q(amountFormData);
                amountFormData.A03 = parcel.readString();
                if (parcel.readInt() == 0) {
                    amountFormData.A02 = null;
                } else {
                    amountFormData.A02 = (FormFieldAttributes) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    amountFormData.A04 = null;
                } else {
                    amountFormData.A04 = parcel.readString();
                }
                amountFormData.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    amountFormData.A00 = null;
                } else {
                    amountFormData.A00 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    amountFormData.A01 = null;
                } else {
                    amountFormData.A01 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q);
                }
                amountFormData.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                amountFormData.A08 = C18P.A1T(parcel);
                amountFormData.A09 = ECI.A1Z(parcel);
                amountFormData.A06 = C18P.A0j(parcel);
                parcelable = amountFormData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                CouponFormData couponFormData = new CouponFormData();
                couponFormData.A00 = (FormFieldAttributes) C18O.A07(parcel, couponFormData.getClass());
                parcelable = couponFormData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                FormFieldAttributes formFieldAttributes = new FormFieldAttributes();
                formFieldAttributes.A01 = (ML6) C51T.A06(parcel, ML6.class);
                formFieldAttributes.A05 = parcel.readString();
                formFieldAttributes.A03 = (FormFieldProperty) C51T.A06(parcel, FormFieldProperty.class);
                formFieldAttributes.A02 = (ML7) C51T.A06(parcel, ML7.class);
                formFieldAttributes.A00 = parcel.readInt();
                formFieldAttributes.A08 = parcel.readString();
                formFieldAttributes.A04 = parcel.readString();
                formFieldAttributes.A07 = parcel.readString();
                formFieldAttributes.A06 = parcel.readString();
                parcelable = formFieldAttributes;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                FormRowDefinition formRowDefinition = new FormRowDefinition();
                formRowDefinition.A00 = ECI.A0j(parcel, FormFieldAttributes.class);
                parcelable = formRowDefinition;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                ItemFormData itemFormData = new ItemFormData();
                itemFormData.A01 = parcel.readInt();
                itemFormData.A00 = parcel.readInt();
                itemFormData.A03 = (MediaGridTextLayoutParams) C18O.A07(parcel, C38969IdQ.class);
                itemFormData.A02 = C18O.A07(parcel, itemFormData.getClass());
                itemFormData.A04 = C51T.A04(parcel);
                parcelable = itemFormData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                NoteFormData noteFormData = new NoteFormData();
                noteFormData.A00 = (FormFieldAttributes) C18O.A07(parcel, noteFormData.getClass());
                parcelable = noteFormData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                PaymentsFormDecoratorParams paymentsFormDecoratorParams = new PaymentsFormDecoratorParams();
                paymentsFormDecoratorParams.shouldHideFooter = C51T.A0L(parcel);
                paymentsFormDecoratorParams.shouldHideProgressSpinner = C51T.A0L(parcel);
                paymentsFormDecoratorParams.shouldHideTitleBar = C51T.A0L(parcel);
                paymentsFormDecoratorParams.shouldStripPadding = C51T.A0L(parcel);
                parcelable = paymentsFormDecoratorParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                PaymentsFormParams paymentsFormParams = new PaymentsFormParams();
                paymentsFormParams.A01 = (MGR) C51T.A06(parcel, MGR.class);
                paymentsFormParams.A05 = parcel.readString();
                paymentsFormParams.A00 = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                paymentsFormParams.A07 = C51T.A0L(parcel);
                paymentsFormParams.A02 = (PaymentsFormData) C18O.A07(parcel, PaymentsFormData.class);
                paymentsFormParams.A06 = parcel.readString();
                paymentsFormParams.A03 = (PaymentsLoggingSessionData) C18O.A07(parcel, PaymentsLoggingSessionData.class);
                paymentsFormParams.A04 = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                parcelable = paymentsFormParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                ShippingMethodFormData shippingMethodFormData = new ShippingMethodFormData();
                shippingMethodFormData.A00 = (Currency) parcel.readSerializable();
                parcelable = shippingMethodFormData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                ImageData imageData = new ImageData();
                imageData.A01 = ECI.A0x(parcel, imageData);
                imageData.A02 = parcel.readString();
                imageData.A04 = ECI.A1X(parcel);
                imageData.A00 = parcel.readInt() == 0 ? null : (MediaItem) MediaItem.CREATOR.createFromParcel(parcel);
                imageData.A03 = parcel.readString();
                parcelable = imageData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                InvoiceData invoiceData = new InvoiceData();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(invoiceData);
                int i2 = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
                int iA01 = 0;
                while (iA01 < i2) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q2, arrayListA0u, iA01);
                }
                invoiceData.A03 = ImmutableList.copyOf((Collection) arrayListA0u);
                invoiceData.A04 = parcel.readString();
                invoiceData.A05 = parcel.readString();
                if (parcel.readInt() == 0) {
                    invoiceData.A06 = null;
                } else {
                    invoiceData.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    invoiceData.A07 = null;
                } else {
                    invoiceData.A07 = parcel.readString();
                }
                invoiceData.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    invoiceData.A09 = null;
                } else {
                    invoiceData.A09 = parcel.readString();
                }
                invoiceData.A0A = parcel.readString();
                invoiceData.A0B = parcel.readString();
                if (parcel.readInt() == 0) {
                    invoiceData.A02 = null;
                } else {
                    invoiceData.A02 = (SourcedImagesData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    invoiceData.A01 = null;
                } else {
                    invoiceData.A01 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    invoiceData.A0C = null;
                } else {
                    invoiceData.A0C = parcel.readString();
                }
                invoiceData.A00 = parcel.readInt() != 0 ? (ViewerContext) ViewerContext.CREATOR.createFromParcel(parcel) : null;
                parcelable = invoiceData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                SourcedImagesData sourcedImagesData = new SourcedImagesData();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(sourcedImagesData);
                int i3 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i3);
                int iA012 = 0;
                int iA013 = 0;
                while (iA013 < i3) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u2, iA013);
                }
                sourcedImagesData.A00 = ImmutableList.copyOf((Collection) arrayListA0u2);
                int i4 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i4);
                int iA014 = 0;
                while (iA014 < i4) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u3, iA014);
                }
                sourcedImagesData.A01 = ImmutableList.copyOf((Collection) arrayListA0u3);
                int i5 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i5);
                while (iA012 < i5) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u4, iA012);
                }
                sourcedImagesData.A02 = ImmutableList.copyOf((Collection) arrayListA0u4);
                parcelable = sourcedImagesData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                InvoiceCartScreenConfigFetchParams invoiceCartScreenConfigFetchParams = new InvoiceCartScreenConfigFetchParams();
                invoiceCartScreenConfigFetchParams.A00 = parcel.readLong();
                parcelable = invoiceCartScreenConfigFetchParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                InvoiceConfigParams invoiceConfigParams = new InvoiceConfigParams();
                AbstractC22353AkE.A1T(invoiceConfigParams);
                invoiceConfigParams.A00 = parcel.readLong();
                invoiceConfigParams.A01 = SY0.values()[parcel.readInt()];
                invoiceConfigParams.A02 = ECJ.A0h(parcel);
                parcelable = invoiceConfigParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                InvoiceConfigResult invoiceConfigResult = new InvoiceConfigResult();
                invoiceConfigResult.A01 = (SimpleCartScreenConfig) C18O.A07(parcel, SimpleCartScreenConfig.class);
                invoiceConfigResult.A00 = (Uri) C18O.A07(parcel, Uri.class);
                parcelable = invoiceConfigResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                PaymentsLoggingSessionData paymentsLoggingSessionData = new PaymentsLoggingSessionData();
                paymentsLoggingSessionData.paymentsFlowName = (PaymentsFlowName) C51T.A06(parcel, PaymentsFlowName.class);
                paymentsLoggingSessionData.sessionId = parcel.readString();
                paymentsLoggingSessionData.source = parcel.readString();
                paymentsLoggingSessionData.externalSessionId = parcel.readString();
                paymentsLoggingSessionData.loggingExtraData = C51T.A04(parcel);
                parcelable = paymentsLoggingSessionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                BankAccountDetail bankAccountDetail = new BankAccountDetail();
                bankAccountDetail.A00 = ECI.A03(parcel, bankAccountDetail) != 0 ? parcel.readString() : null;
                bankAccountDetail.A01 = parcel.readString();
                bankAccountDetail.A02 = C18P.A0j(parcel);
                bankAccountDetail.A03 = parcel.readString();
                bankAccountDetail.A04 = parcel.readString();
                parcelable = bankAccountDetail;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                BankDetailsComponent bankDetailsComponent = new BankDetailsComponent();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(bankDetailsComponent);
                int i6 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i6);
                int iA015 = 0;
                while (iA015 < i6) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q4, arrayListA0u5, iA015);
                }
                bankDetailsComponent.A00 = ImmutableList.copyOf((Collection) arrayListA0u5);
                bankDetailsComponent.A01 = parcel.readString();
                bankDetailsComponent.A02 = parcel.readString();
                parcelable = bankDetailsComponent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                ConfirmButtonComponent confirmButtonComponent = new ConfirmButtonComponent();
                confirmButtonComponent.A00 = ECI.A0x(parcel, confirmButtonComponent);
                confirmButtonComponent.A01 = parcel.readString();
                parcelable = confirmButtonComponent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                OffsiteBankTransferScreen offsiteBankTransferScreen = new OffsiteBankTransferScreen();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(offsiteBankTransferScreen);
                offsiteBankTransferScreen.A00 = (BankDetailsComponent) parcel.readParcelable(classLoaderA0Q5);
                offsiteBankTransferScreen.A01 = (ConfirmButtonComponent) parcel.readParcelable(classLoaderA0Q5);
                offsiteBankTransferScreen.A02 = (PhotoUploadComponent) parcel.readParcelable(classLoaderA0Q5);
                parcelable = offsiteBankTransferScreen;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                PhotoUploadComponent photoUploadComponent = new PhotoUploadComponent();
                photoUploadComponent.A00 = ECI.A0x(parcel, photoUploadComponent);
                photoUploadComponent.A01 = parcel.readString();
                parcelable = photoUploadComponent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                ShippingAddress shippingAddress = new ShippingAddress();
                shippingAddress.A00 = ECI.A0x(parcel, shippingAddress);
                shippingAddress.A01 = parcel.readString();
                shippingAddress.A02 = parcel.readString();
                shippingAddress.A03 = parcel.readString();
                shippingAddress.A04 = parcel.readString();
                shippingAddress.A05 = parcel.readString();
                shippingAddress.A06 = parcel.readString();
                shippingAddress.A07 = parcel.readString();
                parcelable = shippingAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                P2mPaymentConfig p2mPaymentConfig = new P2mPaymentConfig();
                int iA02 = 0;
                p2mPaymentConfig.A02 = AnonymousClass001.A1P(ECI.A03(parcel, p2mPaymentConfig), 1);
                p2mPaymentConfig.A03 = C18P.A1T(parcel);
                p2mPaymentConfig.A04 = ECI.A1Y(parcel);
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    p2mPaymentConfig.A01 = null;
                } else {
                    p2mPaymentConfig.A01 = parcel.readString();
                }
                if (parcel.readInt() != 0) {
                    int i7 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i7);
                    while (iA02 < i7) {
                        iA02 = C18O.A02(parcel, arrayListA0u6, iA02);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                p2mPaymentConfig.A00 = immutableListCopyOf;
                parcelable = p2mPaymentConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                McomThreadIds mcomThreadIds = new McomThreadIds();
                mcomThreadIds.A01 = ECI.A03(parcel, mcomThreadIds) != 0 ? parcel.readString() : null;
                mcomThreadIds.A00 = parcel.readInt();
                mcomThreadIds.A02 = parcel.readString();
                mcomThreadIds.A03 = parcel.readString();
                mcomThreadIds.A04 = parcel.readString();
                mcomThreadIds.A05 = C18P.A0j(parcel);
                mcomThreadIds.A06 = parcel.readString();
                parcelable = mcomThreadIds;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                P2mNuxModel p2mNuxModel = new P2mNuxModel();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(p2mNuxModel);
                p2mNuxModel.A02 = parcel.readString();
                p2mNuxModel.A03 = parcel.readString();
                p2mNuxModel.A00 = parcel.readInt();
                p2mNuxModel.A04 = parcel.readString();
                p2mNuxModel.A05 = parcel.readString();
                int i8 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i8);
                int iA016 = 0;
                while (iA016 < i8) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u7, iA016);
                }
                p2mNuxModel.A01 = ImmutableList.copyOf((Collection) arrayListA0u7);
                parcelable = p2mNuxModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                P2mNuxValuePropModel p2mNuxValuePropModel = new P2mNuxValuePropModel();
                p2mNuxValuePropModel.A00 = ECI.A03(parcel, p2mNuxValuePropModel);
                p2mNuxValuePropModel.A01 = EnumC34131dQ.values()[parcel.readInt()];
                p2mNuxValuePropModel.A02 = parcel.readString();
                p2mNuxValuePropModel.A03 = parcel.readString();
                parcelable = p2mNuxValuePropModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                GeneralP2pPaymentCustomConfig generalP2pPaymentCustomConfig = new GeneralP2pPaymentCustomConfig();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(generalP2pPaymentCustomConfig);
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A00 = null;
                } else {
                    generalP2pPaymentCustomConfig.A00 = (Country) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A07 = null;
                } else {
                    generalP2pPaymentCustomConfig.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A08 = null;
                } else {
                    generalP2pPaymentCustomConfig.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A05 = null;
                } else {
                    int i9 = parcel.readInt();
                    ArrayList arrayListA0u8 = AnonymousClass001.A0u(i9);
                    int iA022 = 0;
                    while (iA022 < i9) {
                        iA022 = C18O.A02(parcel, arrayListA0u8, iA022);
                    }
                    generalP2pPaymentCustomConfig.A05 = ImmutableList.copyOf((Collection) arrayListA0u8);
                }
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A01 = null;
                } else {
                    generalP2pPaymentCustomConfig.A01 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A02 = null;
                } else {
                    generalP2pPaymentCustomConfig.A02 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A03 = null;
                } else {
                    generalP2pPaymentCustomConfig.A03 = (MarketplaceTransactionDisclaimerScreenDataParcelable) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() == 0) {
                    generalP2pPaymentCustomConfig.A04 = null;
                } else {
                    generalP2pPaymentCustomConfig.A04 = (P2pPromotionScreenInfoParcelable) parcel.readParcelable(classLoaderA0Q7);
                }
                if (parcel.readInt() != 0) {
                    int i10 = parcel.readInt();
                    ArrayList arrayListA0u9 = AnonymousClass001.A0u(i10);
                    int iA023 = 0;
                    while (iA023 < i10) {
                        iA023 = C18O.A02(parcel, arrayListA0u9, iA023);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u9);
                }
                generalP2pPaymentCustomConfig.A06 = immutableListCopyOf2;
                generalP2pPaymentCustomConfig.A09 = AbstractC165627oS.A1V(parcel.readInt());
                parcelable = generalP2pPaymentCustomConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                P2pPaymentConfig p2pPaymentConfig = new P2pPaymentConfig();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(p2pPaymentConfig);
                int iA024 = 0;
                p2pPaymentConfig.A0P = AnonymousClass001.A1P(parcel.readInt(), 1);
                p2pPaymentConfig.A0F = parcel.readString();
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A09 = null;
                } else {
                    p2pPaymentConfig.A09 = (P2pPaymentCustomConfig) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A05 = null;
                } else {
                    p2pPaymentConfig.A05 = PaymentsDecoratorAnimation.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0G = null;
                } else {
                    p2pPaymentConfig.A0G = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0C = null;
                } else {
                    int i11 = parcel.readInt();
                    ArrayList arrayListA0u10 = AnonymousClass001.A0u(i11);
                    int iA025 = 0;
                    while (iA025 < i11) {
                        iA025 = C18O.A02(parcel, arrayListA0u10, iA025);
                    }
                    p2pPaymentConfig.A0C = ImmutableList.copyOf((Collection) arrayListA0u10);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0D = null;
                } else {
                    int i12 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i12);
                    int iA026 = 0;
                    while (iA026 < i12) {
                        iA026 = C18O.A02(parcel, arrayListA0u11, iA026);
                    }
                    p2pPaymentConfig.A0D = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0H = null;
                } else {
                    p2pPaymentConfig.A0H = parcel.readString();
                }
                p2pPaymentConfig.A0Q = C18P.A1T(parcel);
                p2pPaymentConfig.A07 = LBG.values()[parcel.readInt()];
                p2pPaymentConfig.A0I = parcel.readString();
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A03 = null;
                } else {
                    p2pPaymentConfig.A03 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A08 = null;
                } else {
                    p2pPaymentConfig.A08 = (P2pPaymentMemoViewConfig) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A04 = null;
                } else {
                    p2pPaymentConfig.A04 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q8);
                }
                p2pPaymentConfig.A06 = MGg.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0A = null;
                } else {
                    p2pPaymentConfig.A0A = (MarketplaceTransactionDisclaimerScreenDataParcelable) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0B = null;
                } else {
                    p2pPaymentConfig.A0B = (P2pPromotionScreenInfoParcelable) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0J = null;
                } else {
                    p2pPaymentConfig.A0J = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A00 = null;
                } else {
                    p2pPaymentConfig.A00 = EnumC39957Ixe.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0K = null;
                } else {
                    p2pPaymentConfig.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0L = null;
                } else {
                    p2pPaymentConfig.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0M = null;
                } else {
                    p2pPaymentConfig.A0M = parcel.readString();
                }
                p2pPaymentConfig.A0N = parcel.readString();
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A01 = null;
                } else {
                    p2pPaymentConfig.A01 = TriState.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentConfig.A0E = null;
                } else {
                    p2pPaymentConfig.A0E = Boolean.valueOf(ECI.A1Y(parcel));
                }
                p2pPaymentConfig.A02 = parcel.readInt() != 0 ? (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel) : null;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i13 = parcel.readInt();
                while (iA024 < i13) {
                    iA024 = C18O.A02(parcel, hashSetA0x, iA024);
                }
                p2pPaymentConfig.A0O = Collections.unmodifiableSet(hashSetA0x);
                parcelable = p2pPaymentConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                P2pPaymentData p2pPaymentData = new P2pPaymentData();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(p2pPaymentData);
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A01 = null;
                } else {
                    p2pPaymentData.A01 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A08 = null;
                } else {
                    p2pPaymentData.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A09 = null;
                } else {
                    p2pPaymentData.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A04 = null;
                } else {
                    p2pPaymentData.A04 = (PaymentMethod) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A02 = null;
                } else {
                    p2pPaymentData.A02 = (InvoiceData) parcel.readParcelable(classLoaderA0Q9);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A0A = null;
                } else {
                    p2pPaymentData.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A05 = null;
                } else {
                    p2pPaymentData.A05 = (MediaResource) MediaResource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A0B = null;
                } else {
                    p2pPaymentData.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A00 = null;
                } else {
                    p2pPaymentData.A00 = (PagesMarkAsPaidP2pPaymentData) PagesMarkAsPaidP2pPaymentData.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A0C = null;
                } else {
                    p2pPaymentData.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A0D = null;
                } else {
                    p2pPaymentData.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    p2pPaymentData.A0E = null;
                } else {
                    p2pPaymentData.A0E = parcel.readString();
                }
                int i14 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i14);
                int iA027 = 0;
                int iA017 = 0;
                while (iA017 < i14) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u12, iA017);
                }
                p2pPaymentData.A06 = ImmutableList.copyOf((Collection) arrayListA0u12);
                p2pPaymentData.A03 = parcel.readInt() != 0 ? (P2pThemeOrGiftWrap) P2pThemeOrGiftWrap.CREATOR.createFromParcel(parcel) : null;
                p2pPaymentData.A07 = ECJ.A0c(parcel);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i15 = parcel.readInt();
                while (iA027 < i15) {
                    iA027 = C18O.A02(parcel, hashSetA0x2, iA027);
                }
                p2pPaymentData.A0F = Collections.unmodifiableSet(hashSetA0x2);
                parcelable = p2pPaymentData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                P2pPaymentMemoViewConfig p2pPaymentMemoViewConfig = new P2pPaymentMemoViewConfig();
                p2pPaymentMemoViewConfig.A00 = ECI.A03(parcel, p2pPaymentMemoViewConfig);
                p2pPaymentMemoViewConfig.A01 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    p2pPaymentMemoViewConfig.A02 = null;
                } else {
                    p2pPaymentMemoViewConfig.A02 = AbstractC93744aC.A0W(parcel);
                }
                p2pPaymentMemoViewConfig.A03 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i16 = parcel.readInt();
                int iA028 = 0;
                while (iA028 < i16) {
                    iA028 = C18O.A02(parcel, hashSetA0x3, iA028);
                }
                p2pPaymentMemoViewConfig.A04 = Collections.unmodifiableSet(hashSetA0x3);
                parcelable = p2pPaymentMemoViewConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                PaymentSectionsParams paymentSectionsParams = new PaymentSectionsParams();
                AbstractC22353AkE.A1T(paymentSectionsParams);
                paymentSectionsParams.A00 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                parcelable = paymentSectionsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                PaymentContactSelectorConfiguration paymentContactSelectorConfiguration = new PaymentContactSelectorConfiguration();
                paymentContactSelectorConfiguration.A00 = ECI.A0x(parcel, paymentContactSelectorConfiguration);
                paymentContactSelectorConfiguration.A01 = ECI.A1X(parcel);
                parcelable = paymentContactSelectorConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                IdvPhaseLifecycleData idvPhaseLifecycleData = new IdvPhaseLifecycleData();
                AbstractC22353AkE.A1T(idvPhaseLifecycleData);
                idvPhaseLifecycleData.A01 = ECI.A1X(parcel);
                idvPhaseLifecycleData.A00 = parcel.readString();
                parcelable = idvPhaseLifecycleData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                MessengerPayHistoryLoaderResult messengerPayHistoryLoaderResult = new MessengerPayHistoryLoaderResult();
                messengerPayHistoryLoaderResult.A01 = ECI.A0j(parcel, PaymentTransaction.class);
                messengerPayHistoryLoaderResult.A00 = AbstractC93764aE.A0S(NQ3.A05(parcel));
                messengerPayHistoryLoaderResult.A02 = C51T.A0L(parcel);
                parcelable = messengerPayHistoryLoaderResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                PaymentEligibleShareExtras paymentEligibleShareExtras = new PaymentEligibleShareExtras();
                paymentEligibleShareExtras.A01 = parcel.readInt();
                paymentEligibleShareExtras.A06 = parcel.readString();
                paymentEligibleShareExtras.A05 = parcel.readString();
                paymentEligibleShareExtras.A03 = (Amount) C18O.A07(parcel, Amount.class);
                paymentEligibleShareExtras.A04 = parcel.readString();
                paymentEligibleShareExtras.A00 = parcel.readInt();
                paymentEligibleShareExtras.A02 = parcel.readLong();
                parcelable = paymentEligibleShareExtras;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                paymentsPrefetchedSyncData = new PaymentsPrefetchedSyncData();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Address address = new Address();
                address.mPostalCode = parcel.readString();
                parcelable = address;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                Amount amount = new Amount();
                amount.mCurrency = parcel.readString();
                amount.mOffset = parcel.readInt();
                amount.mAmountWithOffset = parcel.readInt();
                String str = amount.mCurrency;
                if (str == null) {
                    str = "USD";
                }
                amount.mCurrency = str;
                parcelable = amount;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                CommerceOrder commerceOrder = new CommerceOrder();
                commerceOrder.mId = parcel.readString();
                commerceOrder.mName = parcel.readString();
                commerceOrder.mDescription = parcel.readString();
                commerceOrder.mSellerInfo = parcel.readString();
                commerceOrder.mImageUrl = parcel.readString();
                paymentsPrefetchedSyncData = commerceOrder;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                MarketplaceTransactionDisclaimerScreenDataParcelable marketplaceTransactionDisclaimerScreenDataParcelable = new MarketplaceTransactionDisclaimerScreenDataParcelable();
                Tree treeA01 = NQ3.A01(parcel);
                Preconditions.checkNotNull(treeA01);
                marketplaceTransactionDisclaimerScreenDataParcelable.A00 = (Li0) treeA01;
                parcelable = marketplaceTransactionDisclaimerScreenDataParcelable;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                P2pCreditCard p2pCreditCard = new P2pCreditCard();
                p2pCreditCard.mCredentialId = parcel.readString();
                p2pCreditCard.mLastFourDigits = parcel.readString();
                p2pCreditCard.mExpirationMonth = parcel.readInt();
                p2pCreditCard.mExpirationYear = parcel.readInt();
                p2pCreditCard.mAddress = (Address) C18O.A07(parcel, Address.class);
                p2pCreditCard.mAssociation = parcel.readString();
                parcelable = p2pCreditCard;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                P2pCreditCardWrapper p2pCreditCardWrapper = new P2pCreditCardWrapper();
                p2pCreditCardWrapper.mId = parcel.readString();
                p2pCreditCardWrapper.mP2pCreditCard = (P2pCreditCard) C18O.A07(parcel, P2pCreditCard.class);
                p2pCreditCardWrapper.mIsMobileCSCVerified = C51T.A0L(parcel);
                p2pCreditCardWrapper.mIsWebCSCVerified = C51T.A0L(parcel);
                p2pCreditCardWrapper.mIsZipVerified = C51T.A0L(parcel);
                p2pCreditCardWrapper.mMethodCategory = parcel.readString();
                p2pCreditCardWrapper.mCommercePaymentEligible = C51T.A0L(parcel);
                p2pCreditCardWrapper.mPersonalTransferEligible = C51T.A0L(parcel);
                p2pCreditCardWrapper.mIsDefaultReceiving = C51T.A0L(parcel);
                parcelable = p2pCreditCardWrapper;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                P2pPromotionScreenInfoParcelable p2pPromotionScreenInfoParcelable = new P2pPromotionScreenInfoParcelable();
                p2pPromotionScreenInfoParcelable.A00 = (C45672LiD) NQ3.A01(parcel);
                parcelable = p2pPromotionScreenInfoParcelable;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                P2pThemeOrGiftWrap p2pThemeOrGiftWrap = new P2pThemeOrGiftWrap();
                p2pThemeOrGiftWrap.A00 = parcel.readInt();
                Enum enumA06 = C51T.A06(parcel, MFR.class);
                Preconditions.checkNotNull(enumA06);
                p2pThemeOrGiftWrap.A05 = (MFR) enumA06;
                p2pThemeOrGiftWrap.A04 = (Uri) C18O.A07(parcel, Uri.class);
                p2pThemeOrGiftWrap.A07 = parcel.readString();
                p2pThemeOrGiftWrap.A01 = (Uri) C18O.A07(parcel, Uri.class);
                p2pThemeOrGiftWrap.A03 = (Uri) C18O.A07(parcel, Uri.class);
                p2pThemeOrGiftWrap.A02 = (Uri) C18O.A07(parcel, Uri.class);
                p2pThemeOrGiftWrap.A06 = parcel.readString();
                parcelable = p2pThemeOrGiftWrap;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                paymentsPrefetchedSyncData = new PartialPaymentCard(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                paymentsPrefetchedSyncData = new PaymentCard(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                PaymentTransaction paymentTransaction = new PaymentTransaction();
                paymentTransaction.A0B = parcel.readString();
                paymentTransaction.A04 = (EnumC46606MHo) C51T.A06(parcel, EnumC46606MHo.class);
                paymentTransaction.A0A = parcel.readString();
                paymentTransaction.A07 = (EnumC56819SXd) parcel.readSerializable();
                paymentTransaction.A0D = parcel.readString();
                paymentTransaction.A09 = parcel.readString();
                paymentTransaction.A06 = (Sender) C18O.A07(parcel, Sender.class);
                paymentTransaction.A05 = (Receiver) C18O.A07(parcel, Receiver.class);
                paymentTransaction.A01 = (Amount) C18O.A07(parcel, Amount.class);
                paymentTransaction.A02 = (Amount) C18O.A07(parcel, Amount.class);
                paymentTransaction.A00 = (C58462jc) NQ3.A01(parcel);
                paymentTransaction.A08 = (C45678LiJ) NQ3.A01(parcel);
                paymentTransaction.A03 = (CommerceOrder) C18O.A07(parcel, CommerceOrder.class);
                paymentTransaction.A0C = parcel.readString();
                paymentTransaction.A0E = C51T.A0L(parcel);
                PaymentTransaction.A01(paymentTransaction);
                parcelable = paymentTransaction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                Receiver receiver = new Receiver();
                receiver.mId = parcel.readString();
                receiver.mName = parcel.readString();
                receiver.mIsMessengerUser = C51T.A0L(parcel);
                String str2 = receiver.mId;
                if (str2 == null) {
                    str2 = ConstantsKt.CAMERA_ID_FRONT;
                }
                receiver.mId = str2;
                String str3 = receiver.mName;
                if (str3 == null) {
                    str3 = "";
                }
                receiver.mName = str3;
                parcelable = receiver;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                Sender sender = new Sender();
                sender.mId = parcel.readString();
                sender.mName = parcel.readString();
                sender.mIsMessengerUser = C51T.A0L(parcel);
                sender.mThumbnailResId = parcel.readInt();
                String str4 = sender.mId;
                if (str4 == null) {
                    str4 = ConstantsKt.CAMERA_ID_FRONT;
                }
                sender.mId = str4;
                String str5 = sender.mName;
                if (str5 == null) {
                    str5 = "";
                }
                sender.mName = str5;
                parcelable = sender;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                VerificationFollowUpAction verificationFollowUpAction = new VerificationFollowUpAction();
                verificationFollowUpAction.A02 = parcel.readString();
                verificationFollowUpAction.A01 = parcel.readString();
                verificationFollowUpAction.A03 = parcel.readString();
                verificationFollowUpAction.A00 = parcel.readString();
                parcelable = verificationFollowUpAction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                ScreenData screenData = new ScreenData();
                screenData.mIntroReason = parcel.readString();
                screenData.mFirstName = parcel.readString();
                screenData.mLastName = parcel.readString();
                screenData.mSenderShortName = parcel.readString();
                screenData.mCardIssuer = parcel.readString();
                screenData.mCardLastFour = parcel.readString();
                screenData.mErrorMessage = parcel.readString();
                screenData.mDobYear = parcel.readInt();
                screenData.mDobMonth = parcel.readInt();
                screenData.mDobDay = parcel.readInt();
                screenData.mIsSender = C51T.A0L(parcel);
                screenData.mPreviousAttemptFailed = C51T.A0L(parcel);
                screenData.mHasThrownException = C51T.A0L(parcel);
                screenData.mVerificationSucceeded = C51T.A0L(parcel);
                parcelable = screenData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                UserInput userInput = new UserInput();
                userInput.mFirstName = parcel.readString();
                userInput.mLastName = parcel.readString();
                userInput.mCardFirstSix = parcel.readString();
                userInput.mDobYear = parcel.readString();
                userInput.mDobMonth = parcel.readString();
                userInput.mDobDay = parcel.readString();
                userInput.mSsnLastFour = parcel.readString();
                parcelable = userInput;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                P2pPaypalFundingOptionsParams p2pPaypalFundingOptionsParams = new P2pPaypalFundingOptionsParams();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(p2pPaypalFundingOptionsParams);
                p2pPaypalFundingOptionsParams.A00 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q10);
                p2pPaypalFundingOptionsParams.A01 = parcel.readInt() == 0 ? null : (PaymentsDecoratorParams) parcel.readParcelable(classLoaderA0Q10);
                p2pPaypalFundingOptionsParams.A02 = parcel.readString();
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i17 = parcel.readInt();
                int iA029 = 0;
                while (iA029 < i17) {
                    iA029 = C18O.A02(parcel, hashSetA0x4, iA029);
                }
                p2pPaypalFundingOptionsParams.A03 = Collections.unmodifiableSet(hashSetA0x4);
                parcelable = p2pPaypalFundingOptionsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                PaypalFundingOptionData paypalFundingOptionData = new PaypalFundingOptionData();
                ClassLoader classLoaderA0Q11 = C18O.A0Q(paypalFundingOptionData);
                if (parcel.readInt() == 0) {
                    paypalFundingOptionData.A00 = null;
                } else {
                    paypalFundingOptionData.A00 = (CurrencyAmount) parcel.readParcelable(classLoaderA0Q11);
                }
                paypalFundingOptionData.A02 = parcel.readString();
                paypalFundingOptionData.A03 = parcel.readString();
                paypalFundingOptionData.A01 = parcel.readInt() != 0 ? (CurrencyAmount) parcel.readParcelable(classLoaderA0Q11) : null;
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i18 = parcel.readInt();
                int iA0210 = 0;
                while (iA0210 < i18) {
                    iA0210 = C18O.A02(parcel, hashSetA0x5, iA0210);
                }
                paypalFundingOptionData.A04 = Collections.unmodifiableSet(hashSetA0x5);
                parcelable = paypalFundingOptionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                PaypalFundingOptionPaymentMethod paypalFundingOptionPaymentMethod = new PaypalFundingOptionPaymentMethod();
                paypalFundingOptionPaymentMethod.A00 = (PaypalFundingOptionData) C18O.A07(parcel, PaypalFundingOptionData.class);
                paypalFundingOptionPaymentMethod.A01 = (PayPalBillingAgreement) C18O.A07(parcel, PayPalBillingAgreement.class);
                parcelable = paypalFundingOptionPaymentMethod;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                PaymentPhaseWrapper paymentPhaseWrapper = new PaymentPhaseWrapper();
                paymentPhaseWrapper.A01 = parcel.readInt() == 0 ? null : (IdvPhaseLifecycleData) parcel.readParcelable(C18O.A0Q(paymentPhaseWrapper));
                paymentPhaseWrapper.A00 = (C58462jc) NQ3.A01(parcel);
                parcelable = paymentPhaseWrapper;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                C24750yX.A0G(parcel, 0);
                Themeable themeable = new Themeable();
                ArrayList arrayListA05 = NQ3.A05(parcel);
                if (arrayListA05 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                themeable.A01 = ImmutableList.copyOf((Collection) arrayListA05);
                ArrayList arrayListA052 = NQ3.A05(parcel);
                if (arrayListA052 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                themeable.A00 = ImmutableList.copyOf((Collection) arrayListA052);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return themeable;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AddPaymentCardParams addPaymentCardParams = new AddPaymentCardParams();
                String string = parcel.readString();
                AddPaymentCardParams.A00(string, "cardNumber");
                addPaymentCardParams.A04 = string;
                addPaymentCardParams.A00 = parcel.readInt();
                addPaymentCardParams.A01 = parcel.readInt();
                String string2 = parcel.readString();
                AddPaymentCardParams.A00(string2, "securityCode");
                addPaymentCardParams.A0A = string2;
                String string3 = parcel.readString();
                AddPaymentCardParams.A00(string3, "billingZip");
                addPaymentCardParams.A03 = string3;
                String string4 = parcel.readString();
                AddPaymentCardParams.A00(string4, "billingCountry");
                addPaymentCardParams.A02 = string4;
                String string5 = parcel.readString();
                AddPaymentCardParams.A00(string5, "userId");
                addPaymentCardParams.A0B = string5;
                String string6 = parcel.readString();
                AddPaymentCardParams.A00(string6, "productType");
                addPaymentCardParams.A09 = string6;
                addPaymentCardParams.A08 = parcel.readString();
                String string7 = parcel.readString();
                AddPaymentCardParams.A00(string7, "platFormTrustToken");
                addPaymentCardParams.A07 = string7;
                String string8 = parcel.readString();
                AddPaymentCardParams.A00(string8, "creditCardNumberFirst6");
                addPaymentCardParams.A05 = string8;
                String string9 = parcel.readString();
                AddPaymentCardParams.A00(string9, "creditCardNumberLast4");
                addPaymentCardParams.A06 = string9;
                parcelable = addPaymentCardParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                AddPaymentCardResult addPaymentCardResult = new AddPaymentCardResult();
                addPaymentCardResult.credentialId = parcel.readString();
                addPaymentCardResult.encodedCredentialId = parcel.readString();
                addPaymentCardResult.followUpActionType = parcel.readString();
                addPaymentCardResult.followUpActionText = parcel.readString();
                addPaymentCardResult.followUpActionUrl = parcel.readString();
                addPaymentCardResult.followUpActionButtonText = parcel.readString();
                addPaymentCardResult.isMoneyTransferEnabled = ECI.A1X(parcel);
                ArrayList arrayListA0p = C18O.A0p(parcel, ArrayList.class);
                addPaymentCardResult.authTicketsWithPttKidFilteringIds = arrayListA0p != null ? ImmutableList.copyOf((Collection) arrayListA0p) : null;
                parcelable = addPaymentCardResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                DeletePaymentCardParams deletePaymentCardParams = new DeletePaymentCardParams();
                deletePaymentCardParams.A00 = parcel.readString();
                parcelable = deletePaymentCardParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                EditPaymentCardParams editPaymentCardParams = new EditPaymentCardParams();
                String string10 = parcel.readString();
                Preconditions.checkNotNull(string10, AbstractC10760Rg.A0k("null ", "credentialId", " when attempting to edit a card"));
                editPaymentCardParams.A03 = string10;
                editPaymentCardParams.A00 = parcel.readInt();
                editPaymentCardParams.A01 = parcel.readInt();
                String string11 = parcel.readString();
                Preconditions.checkNotNull(string11, AbstractC10760Rg.A0k("null ", "securityCode", " when attempting to edit a card"));
                editPaymentCardParams.A05 = string11;
                editPaymentCardParams.A02 = parcel.readString();
                String string12 = parcel.readString();
                Preconditions.checkNotNull(string12, AbstractC10760Rg.A0k("null ", "platformTrustToken", " when attempting to edit a card"));
                editPaymentCardParams.A04 = string12;
                parcelable = editPaymentCardParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                FetchPaymentCardsResult fetchPaymentCardsResult = new FetchPaymentCardsResult();
                fetchPaymentCardsResult.A00 = (PaymentCard) C18O.A07(parcel, PaymentCard.class);
                fetchPaymentCardsResult.A01 = ECI.A0j(parcel, PaymentCard.class);
                parcelable = fetchPaymentCardsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                SetPrimaryCardParams setPrimaryCardParams = new SetPrimaryCardParams();
                setPrimaryCardParams.A00 = parcel.readString();
                setPrimaryCardParams.A01 = parcel.readString();
                parcelable = setPrimaryCardParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                FetchP2PSendEligibilityParams fetchP2PSendEligibilityParams = new FetchP2PSendEligibilityParams();
                fetchP2PSendEligibilityParams.A00 = (EnumC28211Dd) parcel.readSerializable();
                fetchP2PSendEligibilityParams.A01 = parcel.readString();
                parcelable = fetchP2PSendEligibilityParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                FetchP2PSendEligibilityResult fetchP2PSendEligibilityResult = new FetchP2PSendEligibilityResult();
                fetchP2PSendEligibilityResult.mCanSend = C51T.A0L(parcel);
                parcelable = fetchP2PSendEligibilityResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                MoneyPennyPlaceOrderParams moneyPennyPlaceOrderParams = new MoneyPennyPlaceOrderParams();
                moneyPennyPlaceOrderParams.A02 = (CurrencyAmount) C18O.A07(parcel, CurrencyAmount.class);
                moneyPennyPlaceOrderParams.A05 = parcel.readString();
                moneyPennyPlaceOrderParams.A04 = parcel.readString();
                moneyPennyPlaceOrderParams.A03 = parcel.readString();
                moneyPennyPlaceOrderParams.A01 = parcel.readLong();
                moneyPennyPlaceOrderParams.A00 = parcel.readLong();
                moneyPennyPlaceOrderParams.A06 = parcel.readString();
                parcelable = moneyPennyPlaceOrderParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                MoneyPennyPlaceOrderResult moneyPennyPlaceOrderResult = new MoneyPennyPlaceOrderResult();
                moneyPennyPlaceOrderResult.mTransactionId = parcel.readString();
                parcelable = moneyPennyPlaceOrderResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                CancelPaymentRequestParams cancelPaymentRequestParams = new CancelPaymentRequestParams();
                cancelPaymentRequestParams.A00 = parcel.readString();
                parcelable = cancelPaymentRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                CreateGroupRequestParams createGroupRequestParams = new CreateGroupRequestParams();
                AbstractC22353AkE.A1T(createGroupRequestParams);
                HashMap mapA0w = AnonymousClass001.A0w();
                int i19 = parcel.readInt();
                for (int i20 = 0; i20 < i19; i20++) {
                    AbstractC44814L6t.A17(parcel, parcel.readString(), mapA0w);
                }
                createGroupRequestParams.A01 = ImmutableMap.copyOf((Map) mapA0w);
                if (parcel.readInt() == 0) {
                    createGroupRequestParams.A02 = null;
                } else {
                    createGroupRequestParams.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createGroupRequestParams.A03 = null;
                } else {
                    createGroupRequestParams.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createGroupRequestParams.A00 = null;
                } else {
                    createGroupRequestParams.A00 = (MediaResource) MediaResource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    createGroupRequestParams.A04 = null;
                } else {
                    createGroupRequestParams.A04 = parcel.readString();
                }
                createGroupRequestParams.A05 = parcel.readString();
                if (parcel.readInt() == 0) {
                    createGroupRequestParams.A06 = null;
                } else {
                    createGroupRequestParams.A06 = parcel.readString();
                }
                createGroupRequestParams.A07 = parcel.readInt() != 0 ? parcel.readString() : null;
                createGroupRequestParams.A08 = C18P.A0j(parcel);
                parcelable = createGroupRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                CreateGroupRequestResult createGroupRequestResult = new CreateGroupRequestResult();
                createGroupRequestResult.A01 = ECI.A03(parcel, createGroupRequestResult) == 0 ? null : EnumC37701k2.values()[parcel.readInt()];
                createGroupRequestResult.A02 = parcel.readString();
                createGroupRequestResult.A03 = parcel.readString();
                createGroupRequestResult.A00 = parcel.readLong();
                parcelable = createGroupRequestResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                CreatePaymentRequestParams createPaymentRequestParams = new CreatePaymentRequestParams();
                createPaymentRequestParams.A01 = parcel.readString();
                createPaymentRequestParams.A05 = parcel.readString();
                createPaymentRequestParams.A06 = parcel.readString();
                createPaymentRequestParams.A04 = parcel.readString();
                createPaymentRequestParams.A03 = parcel.readString();
                createPaymentRequestParams.A07 = parcel.readString();
                createPaymentRequestParams.A08 = parcel.readString();
                createPaymentRequestParams.A02 = parcel.readString();
                createPaymentRequestParams.A00 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                parcelable = createPaymentRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                DeclinePaymentRequestParams declinePaymentRequestParams = new DeclinePaymentRequestParams();
                declinePaymentRequestParams.A00 = parcel.readString();
                parcelable = declinePaymentRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                FetchPaymentRequestParams fetchPaymentRequestParams = new FetchPaymentRequestParams();
                fetchPaymentRequestParams.A00 = parcel.readString();
                parcelable = fetchPaymentRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                FetchPaymentRequestsParams fetchPaymentRequestsParams = new FetchPaymentRequestsParams();
                fetchPaymentRequestsParams.A00 = (MFS) parcel.readSerializable();
                parcelable = fetchPaymentRequestsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                FetchPaymentRequestsResult fetchPaymentRequestsResult = new FetchPaymentRequestsResult();
                fetchPaymentRequestsResult.A00 = NQ3.A05(parcel);
                parcelable = fetchPaymentRequestsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                FetchIrisSequenceIdResult fetchIrisSequenceIdResult = new FetchIrisSequenceIdResult();
                fetchIrisSequenceIdResult.mIrisSequenceId = parcel.readString();
                parcelable = fetchIrisSequenceIdResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                CancelPaymentTransactionParams cancelPaymentTransactionParams = new CancelPaymentTransactionParams();
                cancelPaymentTransactionParams.A00 = parcel.readString();
                parcelable = cancelPaymentTransactionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                DeclinePaymentParams declinePaymentParams = new DeclinePaymentParams();
                declinePaymentParams.A01 = parcel.readString();
                declinePaymentParams.A00 = parcel.readString();
                parcelable = declinePaymentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                FetchMoreTransactionsParams fetchMoreTransactionsParams = new FetchMoreTransactionsParams();
                fetchMoreTransactionsParams.A01 = (MJ0) parcel.readSerializable();
                fetchMoreTransactionsParams.A00 = parcel.readLong();
                parcelable = fetchMoreTransactionsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                FetchMoreTransactionsResult fetchMoreTransactionsResult = new FetchMoreTransactionsResult();
                fetchMoreTransactionsResult.A00 = ECI.A0j(parcel, PaymentTransaction.class);
                fetchMoreTransactionsResult.A01 = C51T.A0L(parcel);
                parcelable = fetchMoreTransactionsResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                FetchPaymentTransactionParams fetchPaymentTransactionParams = new FetchPaymentTransactionParams();
                fetchPaymentTransactionParams.A01 = parcel.readString();
                fetchPaymentTransactionParams.A00 = (EnumC28211Dd) parcel.readSerializable();
                parcelable = fetchPaymentTransactionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                FetchTransactionListParams fetchTransactionListParams = new FetchTransactionListParams();
                fetchTransactionListParams.A01 = (MJ0) parcel.readSerializable();
                fetchTransactionListParams.A00 = parcel.readInt();
                parcelable = fetchTransactionListParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                FetchTransactionListResult fetchTransactionListResult = new FetchTransactionListResult();
                fetchTransactionListResult.A00 = ECI.A0j(parcel, PaymentTransaction.class);
                fetchTransactionListResult.A01 = C51T.A0L(parcel);
                parcelable = fetchTransactionListResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                FetchTransactionPaymentCardParams fetchTransactionPaymentCardParams = new FetchTransactionPaymentCardParams();
                Preconditions.checkNotNull(parcel);
                fetchTransactionPaymentCardParams.A00 = parcel.readString();
                parcelable = fetchTransactionPaymentCardParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                MutatePaymentPlatformContextParams mutatePaymentPlatformContextParams = new MutatePaymentPlatformContextParams();
                mutatePaymentPlatformContextParams.A00 = (EnumC46590MGy) parcel.readSerializable();
                mutatePaymentPlatformContextParams.A01 = parcel.readString();
                parcelable = mutatePaymentPlatformContextParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                PostTransactionScreenData postTransactionScreenData = new PostTransactionScreenData();
                postTransactionScreenData.title = parcel.readString();
                postTransactionScreenData.body = parcel.readString();
                postTransactionScreenData.confirmButtonText = parcel.readString();
                parcelable = postTransactionScreenData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                SendCampaignPaymentMessageParams sendCampaignPaymentMessageParams = new SendCampaignPaymentMessageParams();
                sendCampaignPaymentMessageParams.A00 = ECI.A0j(parcel, Long.class);
                sendCampaignPaymentMessageParams.A01 = parcel.readString();
                sendCampaignPaymentMessageParams.A02 = parcel.readString();
                sendCampaignPaymentMessageParams.A03 = parcel.readString();
                parcelable = sendCampaignPaymentMessageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                SendCampaignPaymentMessageResult sendCampaignPaymentMessageResult = new SendCampaignPaymentMessageResult();
                sendCampaignPaymentMessageResult.A00 = ECI.A0j(parcel, String.class);
                parcelable = sendCampaignPaymentMessageResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                SendPaymentMessageParams sendPaymentMessageParams = new SendPaymentMessageParams();
                sendPaymentMessageParams.A00 = (CurrencyAmount) C18O.A07(parcel, CurrencyAmount.class);
                sendPaymentMessageParams.A0J = parcel.readString();
                sendPaymentMessageParams.A0H = parcel.readString();
                sendPaymentMessageParams.A0B = parcel.readString();
                sendPaymentMessageParams.A0D = parcel.readString();
                sendPaymentMessageParams.A0G = parcel.readString();
                sendPaymentMessageParams.A07 = parcel.readString();
                sendPaymentMessageParams.A0A = parcel.readString();
                sendPaymentMessageParams.A0C = parcel.readString();
                sendPaymentMessageParams.A0E = parcel.readString();
                sendPaymentMessageParams.A01 = (LBG) parcel.readSerializable();
                sendPaymentMessageParams.A0K = parcel.readString();
                sendPaymentMessageParams.A0L = parcel.readString();
                sendPaymentMessageParams.A0I = parcel.readString();
                sendPaymentMessageParams.A0M = parcel.readString();
                sendPaymentMessageParams.A0N = parcel.readString();
                sendPaymentMessageParams.A09 = parcel.readString();
                sendPaymentMessageParams.A03 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                sendPaymentMessageParams.A06 = parcel.readString();
                sendPaymentMessageParams.A02 = (ML4) parcel.readSerializable();
                sendPaymentMessageParams.A08 = parcel.readString();
                sendPaymentMessageParams.A0O = C51T.A0L(parcel);
                sendPaymentMessageParams.A05 = parcel.readString();
                sendPaymentMessageParams.A04 = parcel.readString();
                sendPaymentMessageParams.A0F = parcel.readString();
                parcelable = sendPaymentMessageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                SendPaymentMessageResult sendPaymentMessageResult = new SendPaymentMessageResult();
                sendPaymentMessageResult.f3803id = parcel.readString();
                sendPaymentMessageResult.riskResult = parcel.readString();
                sendPaymentMessageResult.verificationUrl = parcel.readString();
                sendPaymentMessageResult.mOpenWebviewData = (SendPaymentMessageResult.OpenWebviewData) C18O.A07(parcel, SendPaymentMessageResult.OpenWebviewData.class);
                sendPaymentMessageResult.mDynamicAuthentication = (SendPaymentMessageResult.DynamicAuthentication) C18O.A07(parcel, SendPaymentMessageResult.DynamicAuthentication.class);
                sendPaymentMessageResult.mPostTransactionScreenData = (PostTransactionScreenData) C18O.A07(parcel, PostTransactionScreenData.class);
                parcelable = sendPaymentMessageResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                SendPaymentMessageResult.DynamicAuthentication dynamicAuthentication = new SendPaymentMessageResult.DynamicAuthentication();
                dynamicAuthentication.f3804id = parcel.readString();
                dynamicAuthentication.authType = parcel.readString();
                dynamicAuthentication.errorCode = parcel.readString();
                dynamicAuthentication.credentialId = parcel.readString();
                dynamicAuthentication.cardAssociation = parcel.readString();
                dynamicAuthentication.cardAssociationImageUrl = parcel.readString();
                dynamicAuthentication.cardLastFour = parcel.readString();
                dynamicAuthentication.expirationMonth = parcel.readString();
                dynamicAuthentication.expirationYear = parcel.readString();
                dynamicAuthentication.flowStep = parcel.readString();
                dynamicAuthentication.authCurrency = parcel.readString();
                dynamicAuthentication.authAmount = parcel.readString();
                dynamicAuthentication.descriptorPrefix = parcel.readString();
                dynamicAuthentication.dynamicDescriptorResolutionStatus = parcel.readString();
                parcelable = dynamicAuthentication;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                SendPaymentMessageResult.OpenWebviewData openWebviewData = new SendPaymentMessageResult.OpenWebviewData();
                openWebviewData.params = parcel.readString();
                openWebviewData.webviewUrl = parcel.readString();
                openWebviewData.successUrl = parcel.readString();
                openWebviewData.failUrl = parcel.readString();
                openWebviewData.httpMethod = parcel.readString();
                parcelable = openWebviewData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                VerifyPaymentParams verifyPaymentParams = new VerifyPaymentParams();
                verifyPaymentParams.A03 = parcel.readString();
                verifyPaymentParams.A02 = parcel.readString();
                verifyPaymentParams.A01 = parcel.readString();
                verifyPaymentParams.A04 = parcel.readString();
                verifyPaymentParams.A00 = (UserInput) C18O.A07(parcel, UserInput.class);
                parcelable = verifyPaymentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                VerifyPaymentResult verifyPaymentResult = new VerifyPaymentResult();
                verifyPaymentResult.mFallbackMSite = C51T.A0L(parcel);
                verifyPaymentResult.mFallbackUri = parcel.readString();
                verifyPaymentResult.mScreen = parcel.readString();
                verifyPaymentResult.mScreenData = (ScreenData) C18O.A07(parcel, ScreenData.class);
                parcelable = verifyPaymentResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                paymentsPrefetchedSyncData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2811$t) {
            case 0:
                return new ContactInfoPickerScreenConfig[i];
            case 1:
                return new ContactInfoProtocolResult[i];
            case 2:
                return new GetEmailContactInfoResult[i];
            case 3:
                return new GetPhoneNumberContactInfoResult[i];
            case 4:
                return new CurrencyAmount[i];
            case 5:
                return new PaymentsDecoratorParams[i];
            case 6:
                return new AmountFormData[i];
            case 7:
                return new CouponFormData[i];
            case 8:
                return new FormFieldAttributes[i];
            case 9:
                return new FormRowDefinition[i];
            case 10:
                return new ItemFormData[i];
            case 11:
                return new NoteFormData[i];
            case 12:
                return new PaymentsFormDecoratorParams[i];
            case 13:
                return new PaymentsFormParams[i];
            case 14:
                return new ShippingMethodFormData[i];
            case 15:
                return new ImageData[i];
            case 16:
                return new InvoiceData[i];
            case 17:
                return new SourcedImagesData[i];
            case 18:
                return new InvoiceCartScreenConfigFetchParams[i];
            case 19:
                return new InvoiceConfigParams[i];
            case 20:
                return new InvoiceConfigResult[i];
            case 21:
                return new PaymentsLoggingSessionData[i];
            case 22:
                return new BankAccountDetail[i];
            case 23:
                return new BankDetailsComponent[i];
            case 24:
                return new ConfirmButtonComponent[i];
            case 25:
                return new OffsiteBankTransferScreen[i];
            case 26:
                return new PhotoUploadComponent[i];
            case 27:
                return new ShippingAddress[i];
            case 28:
                return new P2mPaymentConfig[i];
            case 29:
                return new McomThreadIds[i];
            case 30:
                return new P2mNuxModel[i];
            case 31:
                return new P2mNuxValuePropModel[i];
            case 32:
                return new GeneralP2pPaymentCustomConfig[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new P2pPaymentConfig[i];
            case 34:
                return new P2pPaymentData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new P2pPaymentMemoViewConfig[i];
            case 36:
                return new PaymentSectionsParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new PaymentContactSelectorConfiguration[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new IdvPhaseLifecycleData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MessengerPayHistoryLoaderResult[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new PaymentEligibleShareExtras[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new PaymentsPrefetchedSyncData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new Address[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new Amount[i];
            case 44:
                return new CommerceOrder[i];
            case 45:
                return new MarketplaceTransactionDisclaimerScreenDataParcelable[i];
            case 46:
                return new P2pCreditCard[i];
            case 47:
                return new P2pCreditCardWrapper[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new P2pPromotionScreenInfoParcelable[i];
            case 49:
                return new P2pThemeOrGiftWrap[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new PartialPaymentCard[i];
            case 51:
                return new PaymentCard[i];
            case 52:
                return new PaymentTransaction[i];
            case 53:
                return new Receiver[i];
            case 54:
                return new Sender[i];
            case 55:
                return new VerificationFollowUpAction[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new ScreenData[i];
            case 57:
                return new UserInput[i];
            case 58:
                return new P2pPaypalFundingOptionsParams[i];
            case 59:
                return new PaypalFundingOptionData[i];
            case 60:
                return new PaypalFundingOptionPaymentMethod[i];
            case 61:
                return new PaymentPhaseWrapper[i];
            case 62:
                return new Themeable[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new AddPaymentCardParams[i];
            case 64:
                return new AddPaymentCardResult[i];
            case 65:
                return new DeletePaymentCardParams[i];
            case 66:
                return new EditPaymentCardParams[i];
            case 67:
                return new FetchPaymentCardsResult[i];
            case 68:
                return new SetPrimaryCardParams[i];
            case 69:
                return new FetchP2PSendEligibilityParams[i];
            case 70:
                return new FetchP2PSendEligibilityResult[i];
            case 71:
                return new MoneyPennyPlaceOrderParams[i];
            case 72:
                return new MoneyPennyPlaceOrderResult[i];
            case 73:
                return new CancelPaymentRequestParams[i];
            case 74:
                return new CreateGroupRequestParams[i];
            case 75:
                return new CreateGroupRequestResult[i];
            case 76:
                return new CreatePaymentRequestParams[i];
            case 77:
                return new DeclinePaymentRequestParams[i];
            case 78:
                return new FetchPaymentRequestParams[i];
            case 79:
                return new FetchPaymentRequestsParams[i];
            case 80:
                return new FetchPaymentRequestsResult[i];
            case 81:
                return new FetchIrisSequenceIdResult[i];
            case 82:
                return new CancelPaymentTransactionParams[i];
            case 83:
                return new DeclinePaymentParams[i];
            case 84:
                return new FetchMoreTransactionsParams[i];
            case 85:
                return new FetchMoreTransactionsResult[i];
            case 86:
                return new FetchPaymentTransactionParams[i];
            case 87:
                return new FetchTransactionListParams[i];
            case 88:
                return new FetchTransactionListResult[i];
            case 89:
                return new FetchTransactionPaymentCardParams[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new MutatePaymentPlatformContextParams[i];
            case 91:
                return new PostTransactionScreenData[i];
            case 92:
                return new SendCampaignPaymentMessageParams[i];
            case 93:
                return new SendCampaignPaymentMessageResult[i];
            case 94:
                return new SendPaymentMessageParams[i];
            case 95:
                return new SendPaymentMessageResult[i];
            case 96:
                return new SendPaymentMessageResult.DynamicAuthentication[i];
            case 97:
                return new SendPaymentMessageResult.OpenWebviewData[i];
            case 98:
                return new VerifyPaymentParams[i];
            case 99:
                return new VerifyPaymentResult[i];
            default:
                return C18N.A1Z();
        }
    }
}
