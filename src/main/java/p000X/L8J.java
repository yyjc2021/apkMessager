package p000X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.locale.Country;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inspiration.contextualmetadata.model.InspirationContextualFeatureInfo;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetFragmentParams;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.DeliverySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.MultiIgSetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySection;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsProposedChanges;
import com.facebook.messaging.zombification.model.PhoneReconfirmationInfo;
import com.facebook.messaginginblue.threadview.data.model.messages.metadata.QuickReply;
import com.facebook.messaginginblue.threadview.data.model.messages.metadata.QuickReplyApiMetadata;
import com.facebook.messaginginblue.threadview.data.model.messages.metadata.QuickReplyContentType;
import com.facebook.messenger.neue.settings.namojieditflow.NamojiCustomizationPickerParams;
import com.facebook.mig.input.phonenumber.countrypicker.CountryIsoList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.delegating.DelegatingMigColorScheme;
import com.facebook.mqtt.service.ipc.SubscriptionParcelable;
import com.facebook.musicpicker.download.MusicPickerCategoryQueryParamsInput;
import com.facebook.musicpicker.download.MusicPickerQueryParamsInput;
import com.facebook.musicpicker.models.MusicBeatModel;
import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.musicpicker.models.MusicLyricsLineWordOffsetsModel;
import com.facebook.navigation.tabbar.state.NavigationConfig;
import com.facebook.navigation.tabbar.state.TabTag;
import com.facebook.neko.directinstall.installer.DirectInstallDownloadEvent;
import com.facebook.openidconnect.model.OpenIDCredential;
import com.facebook.orca.notify.LoggedOutNotification;
import com.facebook.orca.notify.SwitchToFbAccountNotification;
import com.facebook.oxygen.preloads.integration.install.layout.LayoutFeatures;
import com.facebook.oxygen.preloads.integration.install.layout.OpenAppConfig;
import com.facebook.oxygen.preloads.integration.install.profile.ProfileData;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.pages.app.commshub.ipc.CommsHubNavigationSource;
import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionActionExtraModel;
import com.facebook.pages.app.commshub.suggestions.model.ContextualSuggestionModel;
import com.facebook.pages.app.composer.activity.xytag.model.TagItem;
import com.facebook.pages.app.message.p2p.markaspaid.model.PagesMarkAsPaidP2pPaymentData;
import com.facebook.pages.app.search.labels.model.CustomerLabel;
import com.facebook.pages.bizapp.config.model.BizAppBusinessPermissions;
import com.facebook.pages.bizapp.config.model.BizAppConfigNode;
import com.facebook.pages.bizapp.config.model.BusinessProfileAddress;
import com.facebook.pages.bizapp.config.model.additional.BizAppAdditionalConfigNode;
import com.facebook.pages.bizapp.config.model.businessscoping.BizAppAsset;
import com.facebook.pages.bizapp.config.model.businessscoping.BizAppAssetSummary;
import com.facebook.pages.bizapp.config.model.businessscoping.BizAppGlobalScope;
import com.facebook.pages.bizapp.config.model.businessscoping.BizAppGlobalScopeSummary;
import com.facebook.pairingmanager.api.BluetoothDeviceState;
import com.facebook.pairingmanager.api.BluetoothPairingType;
import com.facebook.pairingmanager.api.PairingType;
import com.facebook.pairingmanager.api.SimplePairedStateData;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.BioPromptContent;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;
import com.facebook.payments.auth.model.NuxFollowUpAction;
import com.facebook.payments.auth.pin.model.DeletePaymentPinParams;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.payments.auth.pin.model.PaymentPinStatus;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.params.CreateFingerprintNonceParams;
import com.facebook.payments.auth.pin.params.VerifyFingerprintNonceParams;
import com.facebook.payments.auth.settings.PaymentPinSettingsParams;
import com.facebook.payments.cart.model.CatalogItemsConfig;
import com.facebook.payments.cart.model.CustomItemsConfig;
import com.facebook.payments.cart.model.InvoiceConfirmationCreationConfig;
import com.facebook.payments.cart.model.PaymentsCartParams;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.payments.checkout.configuration.model.CheckoutConfigPrice;
import com.facebook.payments.checkout.configuration.model.CheckoutConfiguration;
import com.facebook.payments.checkout.configuration.model.CheckoutContentConfiguration;
import com.facebook.payments.checkout.configuration.model.CheckoutCustomOption;
import com.facebook.payments.checkout.configuration.model.CheckoutEntity;
import com.facebook.payments.checkout.configuration.model.CheckoutEntityScreenComponent;
import com.facebook.payments.checkout.configuration.model.CheckoutInfoCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.CheckoutInformation;
import com.facebook.payments.checkout.configuration.model.CheckoutItem;
import com.facebook.payments.checkout.configuration.model.CheckoutOption;
import com.facebook.payments.checkout.configuration.model.CheckoutOptionsPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.CheckoutPayActionContent;
import com.facebook.payments.checkout.configuration.model.CheckoutPaymentInfo;
import com.facebook.payments.checkout.configuration.model.CheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.MemoCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.NotesCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.PaymentMethodCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.PaymentParticipant;
import com.facebook.payments.checkout.configuration.model.PriceAmountInputCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.SimpleCheckoutPurchaseInfoExtension;
import com.facebook.payments.checkout.configuration.model.bubble.BubbleComponent;
import com.facebook.payments.checkout.errors.model.CallToAction;
import com.facebook.payments.checkout.errors.model.PaymentsError;
import com.facebook.payments.checkout.model.CheckoutAnalyticsParams;
import com.facebook.payments.checkout.model.CheckoutCommonParams;
import com.facebook.payments.checkout.model.CheckoutCommonParamsCore;
import com.facebook.payments.common.country.PaymentsCountrySelectorViewParams;
import com.facebook.payments.confirmation.ConfirmationCommonParams;
import com.facebook.payments.confirmation.ConfirmationCommonParamsCore;
import com.facebook.payments.confirmation.ConfirmationMessageParams;
import com.facebook.payments.confirmation.ConfirmationViewParams;
import com.facebook.payments.confirmation.HeroImageParams;
import com.facebook.payments.confirmation.InviteFriendsActionData;
import com.facebook.payments.confirmation.PostPurchaseAction;
import com.facebook.payments.confirmation.PostPurchaseActionSpec$PostPurchaseActionData;
import com.facebook.payments.confirmation.ProductConfirmationData;
import com.facebook.payments.confirmation.SimpleConfirmationData;
import com.facebook.payments.confirmation.SubscriptionConfirmationViewParam;
import com.facebook.payments.confirmation.ViewPurchasedItemsActionData;
import com.facebook.payments.contactinfo.model.ContactInfoType;
import com.facebook.payments.contactinfo.model.EmailContactInfo;
import com.facebook.payments.contactinfo.model.EmailInfoCheckoutParams;
import com.facebook.payments.contactinfo.model.PhoneNumberContactInfo;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.form.model.AmountFormData;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.form.model.FormRowDefinition;
import com.facebook.payments.invoice.protocol.InvoiceCartScreenConfigFetchParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.countdowntimer.model.PaymentsCountdownTimerParams;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L8J implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2655$t;

    public L8J(int i) {
        this.f2655$t = i;
    }

    public static L8J A00(int i) {
        return new L8J(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1808:0x1b16 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:956:0x0140 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:984:0x01f6 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        AbstractC38141kx abstractC38141kxA0F;
        AbstractC38141kx abstractC38141kxA0F2;
        DeliverySetting deliverySetting;
        DeliverySetting deliverySetting2;
        SubscriptionParcelable subscriptionParcelable;
        Integer num;
        Parcelable restrictUserBottomSheetUserModel;
        Parcelable parcelable;
        switch (this.f2655$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel2 = (RestrictUserBottomSheetUserModel) RestrictUserBottomSheetUserModel.CREATOR.createFromParcel(parcel);
                FNA fnaValueOf = FNA.valueOf(parcel.readString());
                EnumC32502FMu enumC32502FMuValueOf = parcel.readInt() == 0 ? null : EnumC32502FMu.valueOf(parcel.readString());
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, RestrictUserBottomSheetFragmentParams.class);
                Long lA0a = parcel.readInt() != 0 ? C18O.A0a(parcel) : null;
                C18P.A1I(restrictUserBottomSheetUserModel2, fnaValueOf);
                RestrictUserBottomSheetFragmentParams restrictUserBottomSheetFragmentParams = new RestrictUserBottomSheetFragmentParams();
                restrictUserBottomSheetFragmentParams.A03 = restrictUserBottomSheetUserModel2;
                restrictUserBottomSheetFragmentParams.A01 = fnaValueOf;
                restrictUserBottomSheetFragmentParams.A02 = enumC32502FMuValueOf;
                restrictUserBottomSheetFragmentParams.A00 = threadKey;
                restrictUserBottomSheetFragmentParams.A04 = lA0a;
                parcelable = restrictUserBottomSheetFragmentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                restrictUserBottomSheetUserModel = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                return restrictUserBottomSheetUserModel;
            case 1:
                C24750yX.A0G(parcel, 0);
                restrictUserBottomSheetUserModel = new RestrictUserBottomSheetUserModel((User) C18O.A07(parcel, RestrictUserBottomSheetUserModel.class), (UserKey) C18O.A07(parcel, RestrictUserBottomSheetUserModel.class), parcel.readString(), parcel.readLong(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                DeliverySetting deliverySetting3 = new DeliverySetting();
                deliverySetting3.A00 = ECI.A0x(parcel, deliverySetting3);
                deliverySetting3.A01 = parcel.readString();
                deliverySetting = deliverySetting3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                return deliverySetting2;
            case 3:
                MultiIgSetting multiIgSetting = new MultiIgSetting();
                multiIgSetting.A00 = (DeliverySetting) C18O.A07(parcel, multiIgSetting.getClass());
                multiIgSetting.A01 = parcel.readString();
                deliverySetting = multiIgSetting;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                ReachabilitySection reachabilitySection = new ReachabilitySection();
                reachabilitySection.A01 = ECI.A0x(parcel, reachabilitySection);
                reachabilitySection.A00 = MIL.values()[parcel.readInt()];
                deliverySetting = reachabilitySection;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                ReachabilitySetting reachabilitySetting = new ReachabilitySetting();
                ClassLoader classLoaderA0Q = C18O.A0Q(reachabilitySetting);
                if (parcel.readInt() == 0) {
                    reachabilitySetting.A01 = null;
                } else {
                    reachabilitySetting.A01 = EnumC32498FMq.values()[parcel.readInt()];
                }
                reachabilitySetting.A06 = parcel.readString();
                reachabilitySetting.A02 = (DeliverySetting) parcel.readParcelable(classLoaderA0Q);
                reachabilitySetting.A07 = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i);
                int iA02 = 0;
                int iA01 = 0;
                while (iA01 < i) {
                    iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u, iA01);
                }
                reachabilitySetting.A03 = ImmutableList.copyOf((Collection) arrayListA0u);
                if (parcel.readInt() == 0) {
                    reachabilitySetting.A08 = null;
                } else {
                    reachabilitySetting.A08 = parcel.readString();
                }
                int i2 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
                int iA012 = 0;
                while (iA012 < i2) {
                    iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u2, iA012);
                }
                reachabilitySetting.A04 = ImmutableList.copyOf((Collection) arrayListA0u2);
                reachabilitySetting.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                reachabilitySetting.A0A = C18P.A0j(parcel);
                int i3 = parcel.readInt();
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(i3);
                int iA013 = 0;
                while (iA013 < i3) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u3, iA013);
                }
                reachabilitySetting.A05 = ImmutableList.copyOf((Collection) arrayListA0u3);
                reachabilitySetting.A00 = MIL.values()[parcel.readInt()];
                reachabilitySetting.A0B = parcel.readString();
                reachabilitySetting.A0C = parcel.readString();
                reachabilitySetting.A0D = parcel.readString();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                while (iA02 < i4) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                reachabilitySetting.A0E = Collections.unmodifiableSet(hashSetA0x);
                deliverySetting = reachabilitySetting;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                C24750yX.A0G(parcel, 0);
                ReachabilitySettingsData reachabilitySettingsData = new ReachabilitySettingsData();
                ImmutableList immutableListA03 = C51T.A03(parcel, ReachabilitySection.class);
                if (immutableListA03 == null) {
                    immutableListA03 = C18N.A0c();
                }
                reachabilitySettingsData.A00 = immutableListA03;
                ImmutableList immutableListA032 = C51T.A03(parcel, ReachabilitySetting.class);
                if (immutableListA032 == null) {
                    immutableListA032 = C18N.A0c();
                }
                reachabilitySettingsData.A01 = immutableListA032;
                String string = parcel.readString();
                if (string == null) {
                    string = "";
                }
                reachabilitySettingsData.A02 = string;
                parcelable = reachabilitySettingsData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                restrictUserBottomSheetUserModel = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                ReachabilitySettingsProposedChanges reachabilitySettingsProposedChanges = new ReachabilitySettingsProposedChanges();
                if (ECI.A03(parcel, reachabilitySettingsProposedChanges) == 0) {
                    reachabilitySettingsProposedChanges.A00 = null;
                } else {
                    reachabilitySettingsProposedChanges.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    reachabilitySettingsProposedChanges.A01 = null;
                } else {
                    reachabilitySettingsProposedChanges.A01 = parcel.readString();
                }
                reachabilitySettingsProposedChanges.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                reachabilitySettingsProposedChanges.A03 = C18P.A0j(parcel);
                deliverySetting = reachabilitySettingsProposedChanges;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                PhoneReconfirmationInfo phoneReconfirmationInfo = new PhoneReconfirmationInfo();
                phoneReconfirmationInfo.isDeactivatedUser = C51T.A0L(parcel);
                phoneReconfirmationInfo.viewerUserId = parcel.readString();
                phoneReconfirmationInfo.matchingFacebookUserId = parcel.readString();
                phoneReconfirmationInfo.matchingFacebookUserDisplayName = parcel.readString();
                phoneReconfirmationInfo.matchingFacebookUserPicSquare = (PicSquare) C18O.A07(parcel, PicSquare.class);
                deliverySetting = phoneReconfirmationInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                QuickReply quickReply = new QuickReply();
                if (ECI.A03(parcel, quickReply) == 0) {
                    quickReply.A01 = null;
                } else {
                    quickReply.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    quickReply.A02 = null;
                } else {
                    quickReply.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    quickReply.A03 = null;
                } else {
                    quickReply.A03 = parcel.readString();
                }
                quickReply.A00 = parcel.readInt() != 0 ? QuickReplyContentType.values()[parcel.readInt()] : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i5 = parcel.readInt();
                int iA022 = 0;
                while (iA022 < i5) {
                    iA022 = C18O.A02(parcel, hashSetA0x2, iA022);
                }
                quickReply.A04 = Collections.unmodifiableSet(hashSetA0x2);
                deliverySetting = quickReply;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                QuickReplyApiMetadata quickReplyApiMetadata = new QuickReplyApiMetadata();
                AbstractC22353AkE.A1T(quickReplyApiMetadata);
                quickReplyApiMetadata.A00 = ECJ.A0h(parcel);
                deliverySetting = quickReplyApiMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                NamojiCustomizationPickerParams namojiCustomizationPickerParams = new NamojiCustomizationPickerParams();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(namojiCustomizationPickerParams);
                int i6 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i6);
                int iA023 = 0;
                while (iA023 < i6) {
                    iA023 = ECI.A02(parcel, EmojiSet.CREATOR, arrayListA0u4, iA023);
                }
                namojiCustomizationPickerParams.A01 = ImmutableList.copyOf((Collection) arrayListA0u4);
                namojiCustomizationPickerParams.A00 = parcel.readInt() == 0 ? null : (Emoji) parcel.readParcelable(classLoaderA0Q2);
                deliverySetting = namojiCustomizationPickerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                CountryIsoList countryIsoList = new CountryIsoList();
                int iA03 = ECI.A03(parcel, countryIsoList);
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(iA03);
                int iA024 = 0;
                while (iA024 < iA03) {
                    iA024 = C18O.A02(parcel, arrayListA0u5, iA024);
                }
                countryIsoList.A00 = ImmutableList.copyOf((Collection) arrayListA0u5);
                deliverySetting = countryIsoList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                C24750yX.A0G(parcel, 0);
                Parcelable parcelableA07 = C18O.A07(parcel, MigColorScheme.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0O();
                }
                restrictUserBottomSheetUserModel = new DelegatingMigColorScheme((MigColorScheme) parcelableA07);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                C24750yX.A0G(parcel, 0);
                SubscriptionParcelable subscriptionParcelable2 = new SubscriptionParcelable();
                subscriptionParcelable2.A01 = "";
                String string2 = parcel.readString();
                if (string2 == null) {
                    string2 = "";
                }
                subscriptionParcelable2.A01 = string2;
                subscriptionParcelable2.A00 = parcel.readInt();
                subscriptionParcelable = subscriptionParcelable2;
                synchronized (AnonymousClass085.A00) {
                }
                return subscriptionParcelable;
            case 15:
                MusicPickerCategoryQueryParamsInput musicPickerCategoryQueryParamsInput = new MusicPickerCategoryQueryParamsInput();
                if (ECI.A03(parcel, musicPickerCategoryQueryParamsInput) == 0) {
                    musicPickerCategoryQueryParamsInput.A00 = null;
                } else {
                    musicPickerCategoryQueryParamsInput.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicPickerCategoryQueryParamsInput.A01 = null;
                } else {
                    musicPickerCategoryQueryParamsInput.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicPickerCategoryQueryParamsInput.A02 = null;
                } else {
                    musicPickerCategoryQueryParamsInput.A02 = parcel.readString();
                }
                musicPickerCategoryQueryParamsInput.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                musicPickerCategoryQueryParamsInput.A04 = C18P.A0j(parcel);
                deliverySetting = musicPickerCategoryQueryParamsInput;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                MusicPickerQueryParamsInput musicPickerQueryParamsInput = new MusicPickerQueryParamsInput();
                if (ECI.A03(parcel, musicPickerQueryParamsInput) == 0) {
                    musicPickerQueryParamsInput.A02 = null;
                } else {
                    musicPickerQueryParamsInput.A02 = parcel.readString();
                }
                int iA025 = 0;
                if (parcel.readInt() == 0) {
                    musicPickerQueryParamsInput.A00 = null;
                } else {
                    int i7 = parcel.readInt();
                    ArrayList arrayListA0u6 = AnonymousClass001.A0u(i7);
                    int iA026 = 0;
                    while (iA026 < i7) {
                        iA026 = ECI.A02(parcel, InspirationContextualFeatureInfo.CREATOR, arrayListA0u6, iA026);
                    }
                    musicPickerQueryParamsInput.A00 = ImmutableList.copyOf((Collection) arrayListA0u6);
                }
                musicPickerQueryParamsInput.A08 = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    musicPickerQueryParamsInput.A03 = null;
                } else {
                    musicPickerQueryParamsInput.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicPickerQueryParamsInput.A04 = null;
                } else {
                    musicPickerQueryParamsInput.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    musicPickerQueryParamsInput.A01 = null;
                } else {
                    int i8 = parcel.readInt();
                    ArrayList arrayListA0u7 = AnonymousClass001.A0u(i8);
                    while (iA025 < i8) {
                        iA025 = C18O.A02(parcel, arrayListA0u7, iA025);
                    }
                    musicPickerQueryParamsInput.A01 = ImmutableList.copyOf((Collection) arrayListA0u7);
                }
                if (parcel.readInt() == 0) {
                    musicPickerQueryParamsInput.A05 = null;
                } else {
                    musicPickerQueryParamsInput.A05 = parcel.readString();
                }
                musicPickerQueryParamsInput.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                musicPickerQueryParamsInput.A07 = C18P.A0j(parcel);
                deliverySetting = musicPickerQueryParamsInput;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                MusicBeatModel musicBeatModel = new MusicBeatModel();
                musicBeatModel.A01 = AnonymousClass001.A1P(ECI.A03(parcel, musicBeatModel), 1);
                musicBeatModel.A02 = C18P.A1T(parcel);
                musicBeatModel.A03 = C18P.A1T(parcel);
                musicBeatModel.A04 = ECI.A1Z(parcel);
                musicBeatModel.A00 = parcel.readInt();
                deliverySetting = musicBeatModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                MusicLyricsLineModel musicLyricsLineModel = new MusicLyricsLineModel();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(musicLyricsLineModel);
                musicLyricsLineModel.A00 = parcel.readInt();
                musicLyricsLineModel.A01 = parcel.readInt();
                musicLyricsLineModel.A03 = ECJ.A0h(parcel);
                int i9 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i9);
                int iA014 = 0;
                while (iA014 < i9) {
                    iA014 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u8, iA014);
                }
                musicLyricsLineModel.A02 = ImmutableList.copyOf((Collection) arrayListA0u8);
                deliverySetting = musicLyricsLineModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = new MusicLyricsLineWordOffsetsModel();
                musicLyricsLineWordOffsetsModel.A00 = ECI.A03(parcel, musicLyricsLineWordOffsetsModel);
                musicLyricsLineWordOffsetsModel.A01 = parcel.readInt();
                musicLyricsLineWordOffsetsModel.A02 = parcel.readInt();
                musicLyricsLineWordOffsetsModel.A03 = parcel.readInt();
                musicLyricsLineWordOffsetsModel.A04 = parcel.readInt();
                deliverySetting = musicLyricsLineWordOffsetsModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                C24750yX.A0G(parcel, 0);
                NavigationConfig navigationConfig = new NavigationConfig();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                parcel.readList(arrayListA0t, TabTag.class.getClassLoader());
                navigationConfig.A01 = ImmutableList.copyOf((Collection) arrayListA0t);
                navigationConfig.A00 = parcel.readInt();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                subscriptionParcelable = navigationConfig;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                DirectInstallDownloadEvent directInstallDownloadEvent = new DirectInstallDownloadEvent();
                String string3 = parcel.readString();
                Preconditions.checkNotNull(string3);
                directInstallDownloadEvent.A01 = SUS.valueOf(string3);
                directInstallDownloadEvent.A02 = (Double) AbstractC93744aC.A0d(parcel, Double.class);
                deliverySetting = directInstallDownloadEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                OpenIDCredential openIDCredential = new OpenIDCredential();
                openIDCredential.A01 = parcel.readString();
                String string4 = parcel.readString();
                if (!string4.equals("GOOGLE")) {
                    throw AnonymousClass001.A0L(string4);
                }
                openIDCredential.A00 = C0RG.A00;
                openIDCredential.A02 = parcel.readString();
                deliverySetting2 = openIDCredential;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                LoggedOutNotification loggedOutNotification = new LoggedOutNotification(parcel);
                loggedOutNotification.A02 = parcel.readString();
                loggedOutNotification.A00 = parcel.readString();
                loggedOutNotification.A01 = parcel.readString();
                loggedOutNotification.A03 = C51T.A0L(parcel);
                deliverySetting = loggedOutNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                SwitchToFbAccountNotification switchToFbAccountNotification = new SwitchToFbAccountNotification(parcel);
                switchToFbAccountNotification.A02 = parcel.readString();
                switchToFbAccountNotification.A01 = parcel.readString();
                switchToFbAccountNotification.A00 = parcel.readString();
                switchToFbAccountNotification.A03 = C51T.A0L(parcel);
                deliverySetting = switchToFbAccountNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = LayoutFeatures.CREATOR;
                String string5 = parcel.readString();
                if (string5.equals("SHOW_ALWAYS")) {
                    num = C0RG.A00;
                } else {
                    if (!string5.equals(AbstractC22351AkC.A00(392))) {
                        throw AnonymousClass001.A0L(string5);
                    }
                    num = C0RG.A01;
                }
                String string6 = parcel.readString();
                boolean zA1S = C18P.A1S(parcel);
                OpenAppConfig openAppConfig = (OpenAppConfig) OpenAppConfig.CREATOR.createFromParcel(parcel);
                AbstractC22360AkL.A1N(num, openAppConfig);
                LayoutFeatures layoutFeatures = new LayoutFeatures();
                layoutFeatures.A01 = num;
                layoutFeatures.A02 = string6;
                layoutFeatures.A03 = zA1S;
                layoutFeatures.A00 = openAppConfig;
                parcelable = layoutFeatures;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                restrictUserBottomSheetUserModel = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                C24750yX.A0G(parcel, 0);
                long j = parcel.readLong();
                long j2 = parcel.readLong();
                int i10 = parcel.readInt();
                OpenAppConfig openAppConfig2 = new OpenAppConfig();
                openAppConfig2.A01 = j;
                openAppConfig2.A02 = j2;
                openAppConfig2.A00 = i10;
                parcelable = openAppConfig2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                restrictUserBottomSheetUserModel = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                restrictUserBottomSheetUserModel = new ProfileData((PicSquare) C18O.A07(parcel, ProfileData.class), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                restrictUserBottomSheetUserModel = CommsHubNavigationSource.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                ContextualSuggestionActionExtraModel contextualSuggestionActionExtraModel = new ContextualSuggestionActionExtraModel();
                AbstractC22353AkE.A1T(contextualSuggestionActionExtraModel);
                contextualSuggestionActionExtraModel.A00 = ECJ.A0h(parcel);
                deliverySetting = contextualSuggestionActionExtraModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                ContextualSuggestionModel contextualSuggestionModel = new ContextualSuggestionModel();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(contextualSuggestionModel);
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A01 = null;
                } else {
                    contextualSuggestionModel.A01 = (ContextualSuggestionActionExtraModel) parcel.readParcelable(classLoaderA0Q4);
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A02 = null;
                } else {
                    contextualSuggestionModel.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A03 = null;
                } else {
                    contextualSuggestionModel.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A04 = null;
                } else {
                    contextualSuggestionModel.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A05 = null;
                } else {
                    contextualSuggestionModel.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A06 = null;
                } else {
                    contextualSuggestionModel.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A07 = null;
                } else {
                    contextualSuggestionModel.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A08 = null;
                } else {
                    contextualSuggestionModel.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A09 = null;
                } else {
                    contextualSuggestionModel.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    contextualSuggestionModel.A00 = null;
                } else {
                    contextualSuggestionModel.A00 = MII.values()[parcel.readInt()];
                }
                contextualSuggestionModel.A0A = parcel.readInt() != 0 ? parcel.readString() : null;
                contextualSuggestionModel.A0B = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i11 = parcel.readInt();
                int iA027 = 0;
                while (iA027 < i11) {
                    iA027 = C18O.A02(parcel, hashSetA0x3, iA027);
                }
                contextualSuggestionModel.A0C = Collections.unmodifiableSet(hashSetA0x3);
                deliverySetting = contextualSuggestionModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                TagItem tagItem = new TagItem();
                if (ECI.A03(parcel, tagItem) == 0) {
                    tagItem.A04 = null;
                } else {
                    tagItem.A04 = parcel.readString();
                }
                tagItem.A05 = parcel.readString();
                tagItem.A06 = parcel.readString();
                int iA028 = 0;
                tagItem.A0B = AnonymousClass001.A1P(parcel.readInt(), 1);
                tagItem.A0C = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    tagItem.A03 = null;
                } else {
                    tagItem.A03 = Boolean.valueOf(ECI.A1Y(parcel));
                }
                tagItem.A07 = parcel.readString();
                if (parcel.readInt() == 0) {
                    tagItem.A08 = null;
                } else {
                    tagItem.A08 = parcel.readString();
                }
                tagItem.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    tagItem.A09 = null;
                } else {
                    tagItem.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    tagItem.A02 = null;
                } else {
                    tagItem.A02 = EnumC46616MHy.values()[parcel.readInt()];
                }
                tagItem.A01 = parcel.readInt() != 0 ? MJ4.values()[parcel.readInt()] : null;
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i12 = parcel.readInt();
                while (iA028 < i12) {
                    iA028 = C18O.A02(parcel, hashSetA0x4, iA028);
                }
                tagItem.A0A = Collections.unmodifiableSet(hashSetA0x4);
                deliverySetting = tagItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                PagesMarkAsPaidP2pPaymentData pagesMarkAsPaidP2pPaymentData = new PagesMarkAsPaidP2pPaymentData();
                pagesMarkAsPaidP2pPaymentData.A00 = ECI.A03(parcel, pagesMarkAsPaidP2pPaymentData) != 0 ? parcel.readString() : null;
                pagesMarkAsPaidP2pPaymentData.A01 = C18P.A0j(parcel);
                deliverySetting = pagesMarkAsPaidP2pPaymentData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CustomerLabel customerLabel = new CustomerLabel();
                if (ECI.A03(parcel, customerLabel) == 0) {
                    customerLabel.A03 = null;
                } else {
                    customerLabel.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    customerLabel.A02 = null;
                } else {
                    customerLabel.A02 = FMF.values()[parcel.readInt()];
                }
                customerLabel.A00 = parcel.readLong();
                int iA029 = 0;
                customerLabel.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                customerLabel.A07 = C18P.A1T(parcel);
                customerLabel.A08 = C18P.A1T(parcel);
                customerLabel.A09 = C18P.A1T(parcel);
                customerLabel.A0A = C18P.A1T(parcel);
                customerLabel.A0B = ECI.A1Y(parcel);
                customerLabel.A04 = parcel.readString();
                customerLabel.A01 = parcel.readInt() != 0 ? FML.values()[parcel.readInt()] : null;
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i13 = parcel.readInt();
                while (iA029 < i13) {
                    iA029 = C18O.A02(parcel, hashSetA0x5, iA029);
                }
                customerLabel.A05 = Collections.unmodifiableSet(hashSetA0x5);
                deliverySetting = customerLabel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                BizAppBusinessPermissions bizAppBusinessPermissions = new BizAppBusinessPermissions();
                bizAppBusinessPermissions.A00 = AnonymousClass001.A1P(ECI.A03(parcel, bizAppBusinessPermissions), 1);
                bizAppBusinessPermissions.A01 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A02 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A03 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A04 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A05 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A06 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A07 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A08 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A09 = C18P.A1T(parcel);
                bizAppBusinessPermissions.A0A = C18P.A1T(parcel);
                bizAppBusinessPermissions.A0B = ECI.A1Z(parcel);
                deliverySetting = bizAppBusinessPermissions;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                BizAppConfigNode bizAppConfigNode = new BizAppConfigNode();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(bizAppConfigNode);
                int iA0210 = 0;
                ImmutableList immutableListCopyOf = null;
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0I = null;
                } else {
                    bizAppConfigNode.A0I = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0D = null;
                } else {
                    bizAppConfigNode.A0D = (BizAppBusinessPermissions) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0J = null;
                } else {
                    bizAppConfigNode.A0J = parcel.readString();
                }
                bizAppConfigNode.A00 = parcel.readInt();
                bizAppConfigNode.A0Z = C18P.A1T(parcel);
                bizAppConfigNode.A0a = C18P.A1T(parcel);
                bizAppConfigNode.A0b = C18P.A1T(parcel);
                bizAppConfigNode.A0c = C18P.A1T(parcel);
                bizAppConfigNode.A0d = C18P.A1T(parcel);
                bizAppConfigNode.A01 = parcel.readLong();
                bizAppConfigNode.A0e = C18P.A1T(parcel);
                bizAppConfigNode.A0f = C18P.A1T(parcel);
                bizAppConfigNode.A0g = C18P.A1T(parcel);
                bizAppConfigNode.A02 = parcel.readLong();
                bizAppConfigNode.A03 = parcel.readLong();
                bizAppConfigNode.A04 = parcel.readLong();
                bizAppConfigNode.A05 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0K = null;
                } else {
                    bizAppConfigNode.A0K = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0L = null;
                } else {
                    bizAppConfigNode.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0M = null;
                } else {
                    bizAppConfigNode.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0N = null;
                } else {
                    bizAppConfigNode.A0N = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0O = null;
                } else {
                    bizAppConfigNode.A0O = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0P = null;
                } else {
                    bizAppConfigNode.A0P = parcel.readString();
                }
                bizAppConfigNode.A06 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0Q = null;
                } else {
                    bizAppConfigNode.A0Q = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0R = null;
                } else {
                    bizAppConfigNode.A0R = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0S = null;
                } else {
                    bizAppConfigNode.A0S = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0E = null;
                } else {
                    bizAppConfigNode.A0E = (BusinessProfileAddress) parcel.readParcelable(classLoaderA0Q5);
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0T = null;
                } else {
                    bizAppConfigNode.A0T = parcel.readString();
                }
                bizAppConfigNode.A07 = parcel.readLong();
                bizAppConfigNode.A08 = parcel.readLong();
                bizAppConfigNode.A0U = parcel.readString();
                bizAppConfigNode.A0V = parcel.readString();
                bizAppConfigNode.A09 = parcel.readLong();
                bizAppConfigNode.A0A = parcel.readLong();
                int i14 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i14);
                int iA0211 = 0;
                while (iA0211 < i14) {
                    iA0211 = C18O.A02(parcel, arrayListA0u9, iA0211);
                }
                bizAppConfigNode.A0F = ImmutableList.copyOf((Collection) arrayListA0u9);
                bizAppConfigNode.A0B = parcel.readLong();
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0W = null;
                } else {
                    bizAppConfigNode.A0W = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppConfigNode.A0C = null;
                } else {
                    bizAppConfigNode.A0C = MIG.values()[parcel.readInt()];
                }
                bizAppConfigNode.A0h = ECI.A1Y(parcel);
                int i15 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i15);
                int iA0212 = 0;
                while (iA0212 < i15) {
                    iA0212 = C18O.A02(parcel, arrayListA0u10, iA0212);
                }
                bizAppConfigNode.A0G = ImmutableList.copyOf((Collection) arrayListA0u10);
                if (parcel.readInt() != 0) {
                    int i16 = parcel.readInt();
                    ArrayList arrayListA0u11 = AnonymousClass001.A0u(i16);
                    int iA0213 = 0;
                    while (iA0213 < i16) {
                        iA0213 = C18O.A02(parcel, arrayListA0u11, iA0213);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u11);
                }
                bizAppConfigNode.A0H = immutableListCopyOf;
                bizAppConfigNode.A0X = C18P.A0j(parcel);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i17 = parcel.readInt();
                while (iA0210 < i17) {
                    iA0210 = C18O.A02(parcel, hashSetA0x6, iA0210);
                }
                bizAppConfigNode.A0Y = Collections.unmodifiableSet(hashSetA0x6);
                deliverySetting = bizAppConfigNode;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                BusinessProfileAddress businessProfileAddress = new BusinessProfileAddress();
                if (ECI.A03(parcel, businessProfileAddress) == 0) {
                    businessProfileAddress.A00 = null;
                } else {
                    businessProfileAddress.A00 = Double.valueOf(parcel.readDouble());
                }
                businessProfileAddress.A01 = parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null;
                businessProfileAddress.A02 = C18P.A0j(parcel);
                deliverySetting = businessProfileAddress;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                BizAppAdditionalConfigNode bizAppAdditionalConfigNode = new BizAppAdditionalConfigNode();
                if (ECI.A03(parcel, bizAppAdditionalConfigNode) == 0) {
                    bizAppAdditionalConfigNode.A03 = null;
                } else {
                    bizAppAdditionalConfigNode.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A04 = null;
                } else {
                    bizAppAdditionalConfigNode.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A05 = null;
                } else {
                    bizAppAdditionalConfigNode.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A02 = null;
                } else {
                    bizAppAdditionalConfigNode.A02 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A06 = null;
                } else {
                    bizAppAdditionalConfigNode.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A07 = null;
                } else {
                    bizAppAdditionalConfigNode.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A08 = null;
                } else {
                    bizAppAdditionalConfigNode.A08 = parcel.readString();
                }
                bizAppAdditionalConfigNode.A00 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A09 = null;
                } else {
                    bizAppAdditionalConfigNode.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A0A = null;
                } else {
                    bizAppAdditionalConfigNode.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A0B = null;
                } else {
                    bizAppAdditionalConfigNode.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAdditionalConfigNode.A0C = null;
                } else {
                    bizAppAdditionalConfigNode.A0C = parcel.readString();
                }
                bizAppAdditionalConfigNode.A0D = parcel.readInt() != 0 ? parcel.readString() : null;
                bizAppAdditionalConfigNode.A01 = parcel.readLong();
                bizAppAdditionalConfigNode.A0E = C18P.A0j(parcel);
                bizAppAdditionalConfigNode.A0F = ECI.A1Z(parcel);
                deliverySetting = bizAppAdditionalConfigNode;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                BizAppAsset bizAppAsset = new BizAppAsset();
                AbstractC22353AkE.A1T(bizAppAsset);
                bizAppAsset.A01 = parcel.readLong();
                bizAppAsset.A06 = parcel.readString();
                ImmutableList immutableListCopyOf2 = null;
                if (parcel.readInt() == 0) {
                    bizAppAsset.A03 = null;
                } else {
                    bizAppAsset.A03 = SXU.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    bizAppAsset.A04 = null;
                } else {
                    bizAppAsset.A04 = (BizAppConfigNode) BizAppConfigNode.CREATOR.createFromParcel(parcel);
                }
                bizAppAsset.A00 = parcel.readInt();
                bizAppAsset.A07 = parcel.readString();
                int iA0214 = 0;
                bizAppAsset.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                bizAppAsset.A0B = ECI.A1Y(parcel);
                bizAppAsset.A08 = parcel.readString();
                bizAppAsset.A02 = parcel.readLong();
                if (parcel.readInt() != 0) {
                    int i18 = parcel.readInt();
                    ArrayList arrayListA0u12 = AnonymousClass001.A0u(i18);
                    while (iA0214 < i18) {
                        iA0214 = C18O.A02(parcel, arrayListA0u12, iA0214);
                    }
                    immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0u12);
                }
                bizAppAsset.A05 = immutableListCopyOf2;
                bizAppAsset.A09 = parcel.readString();
                deliverySetting = bizAppAsset;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                BizAppAssetSummary bizAppAssetSummary = new BizAppAssetSummary();
                AbstractC22353AkE.A1T(bizAppAssetSummary);
                bizAppAssetSummary.A00 = parcel.readLong();
                bizAppAssetSummary.A07 = parcel.readString();
                if (parcel.readInt() == 0) {
                    bizAppAssetSummary.A02 = null;
                } else {
                    bizAppAssetSummary.A02 = SXU.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    bizAppAssetSummary.A08 = null;
                } else {
                    bizAppAssetSummary.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    bizAppAssetSummary.A03 = null;
                } else {
                    bizAppAssetSummary.A03 = C18O.A0a(parcel);
                }
                bizAppAssetSummary.A0B = AnonymousClass001.A1P(parcel.readInt(), 1);
                bizAppAssetSummary.A0C = C18P.A1T(parcel);
                bizAppAssetSummary.A0D = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    bizAppAssetSummary.A04 = null;
                } else {
                    bizAppAssetSummary.A04 = C18O.A0a(parcel);
                }
                if (parcel.readInt() == 0) {
                    bizAppAssetSummary.A09 = null;
                } else {
                    bizAppAssetSummary.A09 = parcel.readString();
                }
                bizAppAssetSummary.A0E = C18P.A1T(parcel);
                bizAppAssetSummary.A0F = C18P.A1T(parcel);
                bizAppAssetSummary.A0G = ECI.A1Z(parcel);
                bizAppAssetSummary.A05 = parcel.readInt() != 0 ? C18O.A0a(parcel) : null;
                bizAppAssetSummary.A0A = parcel.readString();
                bizAppAssetSummary.A01 = parcel.readLong();
                bizAppAssetSummary.A06 = ECJ.A0c(parcel);
                deliverySetting = bizAppAssetSummary;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                BizAppGlobalScope bizAppGlobalScope = new BizAppGlobalScope();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(bizAppGlobalScope);
                int i19 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i19);
                int iA015 = 0;
                while (iA015 < i19) {
                    iA015 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u13, iA015);
                }
                bizAppGlobalScope.A02 = ImmutableList.copyOf((Collection) arrayListA0u13);
                bizAppGlobalScope.A00 = parcel.readLong();
                bizAppGlobalScope.A03 = parcel.readString();
                bizAppGlobalScope.A01 = parcel.readInt() == 0 ? null : MIF.values()[parcel.readInt()];
                deliverySetting = bizAppGlobalScope;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                BizAppGlobalScopeSummary bizAppGlobalScopeSummary = new BizAppGlobalScopeSummary();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(bizAppGlobalScopeSummary);
                bizAppGlobalScopeSummary.A00 = parcel.readInt();
                int i20 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i20);
                int iA016 = 0;
                while (iA016 < i20) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u14, iA016);
                }
                bizAppGlobalScopeSummary.A03 = ImmutableList.copyOf((Collection) arrayListA0u14);
                bizAppGlobalScopeSummary.A01 = parcel.readLong();
                bizAppGlobalScopeSummary.A04 = parcel.readString();
                bizAppGlobalScopeSummary.A02 = parcel.readInt() == 0 ? null : MIF.values()[parcel.readInt()];
                deliverySetting = bizAppGlobalScopeSummary;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                String strA15 = AbstractC165627oS.A15(parcel);
                PairingType pairingTypeValueOf = PairingType.valueOf(parcel.readString());
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                boolean z = parcel.readInt() != 0;
                BluetoothPairingType bluetoothPairingTypeValueOf = BluetoothPairingType.valueOf(parcel.readString());
                BluetoothDeviceState bluetoothDeviceStateValueOf = BluetoothDeviceState.valueOf(parcel.readString());
                C18P.A1I(strA15, pairingTypeValueOf);
                AbstractC93754aD.A1M(bluetoothPairingTypeValueOf, bluetoothDeviceStateValueOf);
                SimplePairedStateData simplePairedStateData = new SimplePairedStateData();
                simplePairedStateData.A03 = strA15;
                simplePairedStateData.A02 = pairingTypeValueOf;
                simplePairedStateData.A05 = zA1N;
                simplePairedStateData.A04 = z;
                simplePairedStateData.A01 = bluetoothPairingTypeValueOf;
                simplePairedStateData.A00 = bluetoothDeviceStateValueOf;
                parcelable = simplePairedStateData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                restrictUserBottomSheetUserModel = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AuthenticationParams authenticationParams = new AuthenticationParams();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(authenticationParams);
                if (parcel.readInt() == 0) {
                    authenticationParams.A00 = null;
                } else {
                    authenticationParams.A00 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    authenticationParams.A01 = null;
                } else {
                    authenticationParams.A01 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    authenticationParams.A02 = null;
                } else {
                    authenticationParams.A02 = (BioPromptContent) parcel.readParcelable(classLoaderA0Q8);
                }
                authenticationParams.A06 = parcel.readString();
                authenticationParams.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                authenticationParams.A09 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    authenticationParams.A07 = null;
                } else {
                    authenticationParams.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    authenticationParams.A04 = null;
                } else {
                    authenticationParams.A04 = AbstractC44814L6t.A0Y(parcel);
                }
                if (parcel.readInt() == 0) {
                    authenticationParams.A03 = null;
                } else {
                    authenticationParams.A03 = (PaymentsLoggingSessionData) parcel.readParcelable(classLoaderA0Q8);
                }
                authenticationParams.A05 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1Z(parcel)) : null;
                deliverySetting = authenticationParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                BioPromptContent bioPromptContent = new BioPromptContent();
                bioPromptContent.A00 = ECI.A0x(parcel, bioPromptContent);
                bioPromptContent.A01 = parcel.readString();
                bioPromptContent.A02 = parcel.readString();
                bioPromptContent.A03 = parcel.readString();
                deliverySetting = bioPromptContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                DynamicDescriptorParams dynamicDescriptorParams = new DynamicDescriptorParams();
                dynamicDescriptorParams.A03 = parcel.readString();
                dynamicDescriptorParams.A04 = parcel.readString();
                dynamicDescriptorParams.A06 = parcel.readString();
                dynamicDescriptorParams.A0C = parcel.readString();
                dynamicDescriptorParams.A05 = parcel.readString();
                dynamicDescriptorParams.A01 = parcel.readString();
                dynamicDescriptorParams.A08 = parcel.readString();
                dynamicDescriptorParams.A0B = parcel.readString();
                dynamicDescriptorParams.A00 = parcel.readString();
                dynamicDescriptorParams.A07 = parcel.readString();
                dynamicDescriptorParams.A0E = parcel.readString();
                dynamicDescriptorParams.A0D = parcel.readString();
                dynamicDescriptorParams.A02 = parcel.readString();
                dynamicDescriptorParams.A0A = parcel.readString();
                dynamicDescriptorParams.A09 = parcel.readString();
                deliverySetting2 = dynamicDescriptorParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                C24750yX.A0G(parcel, 0);
                NuxFollowUpAction nuxFollowUpAction = new NuxFollowUpAction();
                nuxFollowUpAction.A02 = C51T.A0L(parcel);
                nuxFollowUpAction.A03 = C51T.A0L(parcel);
                nuxFollowUpAction.A01 = C51T.A0L(parcel);
                nuxFollowUpAction.A00 = C51T.A0L(parcel);
                parcelable = nuxFollowUpAction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                restrictUserBottomSheetUserModel = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                DeletePaymentPinParams deletePaymentPinParams = new DeletePaymentPinParams();
                deletePaymentPinParams.A01 = parcel.readString();
                deletePaymentPinParams.A00 = parcel.readLong();
                deletePaymentPinParams.A02 = C51T.A0L(parcel);
                deliverySetting = deletePaymentPinParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                FbpayPin fbpayPin = new FbpayPin();
                fbpayPin.A00 = parcel.readString();
                deliverySetting = fbpayPin;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                PaymentPin paymentPin = new PaymentPin();
                String string7 = parcel.readString();
                paymentPin.mPinId = string7.equals(StrictModeDI.empty) ? null : C18O.A0c(string7);
                paymentPin.mFBPayPinStatus = parcel.readString();
                deliverySetting = paymentPin;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                PaymentPinStatus paymentPinStatus = new PaymentPinStatus();
                paymentPinStatus.A02 = parcel.readString();
                paymentPinStatus.A03 = C51T.A0L(parcel);
                paymentPinStatus.A00 = AbstractC44813L6s.A0R(parcel);
                paymentPinStatus.A01 = AbstractC44813L6s.A0R(parcel);
                deliverySetting = paymentPinStatus;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                PaymentPinParams paymentPinParams = new PaymentPinParams();
                paymentPinParams.A06 = (EnumC46577MGe) C51T.A06(parcel, EnumC46577MGe.class);
                paymentPinParams.A08 = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                paymentPinParams.A05 = (PaymentPin) C18O.A07(parcel, PaymentPin.class);
                paymentPinParams.A01 = (Intent) C18O.A07(parcel, Intent.class);
                paymentPinParams.A0E = parcel.readString();
                paymentPinParams.A0G = C51T.A0L(parcel);
                paymentPinParams.A0F = C51T.A0L(parcel);
                paymentPinParams.A00 = parcel.readFloat();
                paymentPinParams.A09 = (PaymentsLoggingSessionData) C18O.A07(parcel, PaymentsLoggingSessionData.class);
                paymentPinParams.A0A = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                Class<?> cls = paymentPinParams.getClass();
                paymentPinParams.A02 = parcel.readBundle(cls.getClassLoader());
                paymentPinParams.A0D = parcel.readString();
                paymentPinParams.A07 = (EnumC46577MGe) C51T.A06(parcel, EnumC46577MGe.class);
                paymentPinParams.A04 = (FbpayPin) C18O.A07(parcel, FbpayPin.class);
                paymentPinParams.A0C = parcel.readString();
                paymentPinParams.A03 = parcel.readBundle(cls.getClassLoader());
                paymentPinParams.A0B = parcel.readString();
                deliverySetting = paymentPinParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                CreateFingerprintNonceParams createFingerprintNonceParams = new CreateFingerprintNonceParams();
                createFingerprintNonceParams.A00 = parcel.readString();
                deliverySetting = createFingerprintNonceParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                VerifyFingerprintNonceParams verifyFingerprintNonceParams = new VerifyFingerprintNonceParams();
                verifyFingerprintNonceParams.A00 = parcel.readString();
                deliverySetting = verifyFingerprintNonceParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                PaymentPinSettingsParams paymentPinSettingsParams = new PaymentPinSettingsParams();
                paymentPinSettingsParams.A01 = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                paymentPinSettingsParams.A00 = (Intent) C18O.A07(parcel, Intent.class);
                paymentPinSettingsParams.A02 = AbstractC93754aD.A1V(parcel);
                deliverySetting = paymentPinSettingsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                CatalogItemsConfig catalogItemsConfig = new CatalogItemsConfig();
                catalogItemsConfig.A00 = C51T.A0L(parcel);
                deliverySetting = catalogItemsConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                CustomItemsConfig customItemsConfig = new CustomItemsConfig();
                customItemsConfig.A02 = parcel.readString();
                customItemsConfig.A00 = parcel.readInt();
                customItemsConfig.A01 = C51T.A04(parcel);
                deliverySetting = customItemsConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                CurrencyAmount currencyAmount = (CurrencyAmount) C18O.A07(parcel, CurrencyAmount.class);
                InvoiceConfirmationCreationConfig invoiceConfirmationCreationConfig = new InvoiceConfirmationCreationConfig();
                invoiceConfirmationCreationConfig.A02 = string8;
                invoiceConfirmationCreationConfig.A01 = string9;
                invoiceConfirmationCreationConfig.A00 = currencyAmount;
                deliverySetting = invoiceConfirmationCreationConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                PaymentsCartParams paymentsCartParams = new PaymentsCartParams();
                paymentsCartParams.A03 = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                paymentsCartParams.A02 = (PaymentsLoggingSessionData) C18O.A07(parcel, PaymentsLoggingSessionData.class);
                paymentsCartParams.A01 = (InvoiceCartScreenConfigFetchParams) C18O.A07(parcel, InvoiceCartScreenConfigFetchParams.class);
                paymentsCartParams.A06 = parcel.readString();
                paymentsCartParams.A00 = (PaymentsDecoratorParams) C18O.A07(parcel, PaymentsDecoratorParams.class);
                paymentsCartParams.A05 = parcel.readString();
                paymentsCartParams.A04 = parcel.readString();
                deliverySetting = paymentsCartParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                SimpleCartItem simpleCartItem = new SimpleCartItem();
                simpleCartItem.A04 = parcel.readString();
                simpleCartItem.A02 = (MHQ) C51T.A06(parcel, MHQ.class);
                simpleCartItem.A08 = parcel.readString();
                simpleCartItem.A07 = parcel.readString();
                simpleCartItem.A06 = parcel.readString();
                simpleCartItem.A03 = (CurrencyAmount) C18O.A07(parcel, CurrencyAmount.class);
                simpleCartItem.A00 = parcel.readInt();
                simpleCartItem.A01 = parcel.readInt();
                simpleCartItem.A05 = parcel.readString();
                deliverySetting = simpleCartItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                SimpleCartScreenConfig simpleCartScreenConfig = new SimpleCartScreenConfig();
                simpleCartScreenConfig.A06 = parcel.readString();
                simpleCartScreenConfig.A05 = parcel.readString();
                simpleCartScreenConfig.A00 = parcel.readInt();
                simpleCartScreenConfig.A03 = (CustomItemsConfig) C18O.A07(parcel, CustomItemsConfig.class);
                simpleCartScreenConfig.A02 = (CatalogItemsConfig) C18O.A07(parcel, CatalogItemsConfig.class);
                simpleCartScreenConfig.A04 = (InvoiceConfirmationCreationConfig) C18O.A07(parcel, InvoiceConfirmationCreationConfig.class);
                simpleCartScreenConfig.A01 = C18O.A07(parcel, simpleCartScreenConfig.getClass());
                deliverySetting = simpleCartScreenConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                CheckoutConfigPrice checkoutConfigPrice = new CheckoutConfigPrice();
                checkoutConfigPrice.A03 = parcel.readString();
                checkoutConfigPrice.A02 = C51T.A03(parcel, CheckoutConfigPrice.class);
                checkoutConfigPrice.A01 = (CurrencyAmount) C18O.A07(parcel, CurrencyAmount.class);
                checkoutConfigPrice.A04 = parcel.readString();
                checkoutConfigPrice.A00 = (CheckoutItem) C18O.A07(parcel, CheckoutItem.class);
                deliverySetting = checkoutConfigPrice;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                CheckoutConfiguration checkoutConfiguration = new CheckoutConfiguration();
                checkoutConfiguration.A03 = parcel.readString();
                checkoutConfiguration.A01 = (CheckoutPaymentInfo) C18O.A07(parcel, CheckoutPaymentInfo.class);
                checkoutConfiguration.A02 = (ML5) C51T.A06(parcel, ML5.class);
                checkoutConfiguration.A00 = (CheckoutContentConfiguration) C18O.A07(parcel, CheckoutContentConfiguration.class);
                deliverySetting = checkoutConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                CheckoutContentConfiguration checkoutContentConfiguration = new CheckoutContentConfiguration();
                checkoutContentConfiguration.A01 = (CheckoutEntity) C18O.A07(parcel, CheckoutEntity.class);
                checkoutContentConfiguration.A04 = C51T.A03(parcel, CheckoutItem.class);
                checkoutContentConfiguration.A03 = C51T.A03(parcel, CheckoutConfigPrice.class);
                checkoutContentConfiguration.A05 = C51T.A03(parcel, CheckoutPurchaseInfoExtension.class);
                checkoutContentConfiguration.A02 = (CheckoutPayActionContent) C18O.A07(parcel, CheckoutPayActionContent.class);
                checkoutContentConfiguration.A00 = (CheckoutConfigPrice) C18O.A07(parcel, CheckoutConfigPrice.class);
                deliverySetting = checkoutContentConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                CheckoutCustomOption checkoutCustomOption = new CheckoutCustomOption();
                checkoutCustomOption.A03 = parcel.readString();
                checkoutCustomOption.A01 = parcel.readString();
                checkoutCustomOption.A00 = ECI.A0j(parcel, FormRowDefinition.class);
                checkoutCustomOption.A02 = parcel.readString();
                deliverySetting = checkoutCustomOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                CheckoutEntity checkoutEntity = new CheckoutEntity();
                checkoutEntity.A00 = (PaymentParticipant) C18O.A07(parcel, PaymentParticipant.class);
                checkoutEntity.A01 = parcel.readString();
                deliverySetting = checkoutEntity;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                CheckoutEntityScreenComponent checkoutEntityScreenComponent = new CheckoutEntityScreenComponent();
                if (ECI.A03(parcel, checkoutEntityScreenComponent) == 0) {
                    checkoutEntityScreenComponent.A01 = null;
                } else {
                    checkoutEntityScreenComponent.A01 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    checkoutEntityScreenComponent.A00 = null;
                } else {
                    checkoutEntityScreenComponent.A00 = (Lf3) NQ3.A01(parcel);
                }
                checkoutEntityScreenComponent.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                checkoutEntityScreenComponent.A03 = parcel.readString();
                checkoutEntityScreenComponent.A04 = C18P.A0j(parcel);
                checkoutEntityScreenComponent.A05 = parcel.readString();
                deliverySetting = checkoutEntityScreenComponent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                CheckoutInfoCheckoutPurchaseInfoExtension checkoutInfoCheckoutPurchaseInfoExtension = new CheckoutInfoCheckoutPurchaseInfoExtension();
                checkoutInfoCheckoutPurchaseInfoExtension.A02 = parcel.readString();
                checkoutInfoCheckoutPurchaseInfoExtension.A01 = parcel.readString();
                checkoutInfoCheckoutPurchaseInfoExtension.A03 = C51T.A0L(parcel);
                checkoutInfoCheckoutPurchaseInfoExtension.A00 = (PgD) C51T.A06(parcel, PgD.class);
                deliverySetting = checkoutInfoCheckoutPurchaseInfoExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                CheckoutInformation checkoutInformation = new CheckoutInformation();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(checkoutInformation);
                if (parcel.readInt() == 0) {
                    checkoutInformation.A01 = null;
                } else {
                    checkoutInformation.A01 = (BubbleComponent) BubbleComponent.CREATOR.createFromParcel(parcel);
                }
                checkoutInformation.A00 = parcel.readInt() != 0 ? (CheckoutEntityScreenComponent) parcel.readParcelable(classLoaderA0Q9) : null;
                int i21 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i21);
                int iA0215 = 0;
                while (iA0215 < i21) {
                    iA0215 = C18O.A02(parcel, arrayListA0u15, iA0215);
                }
                checkoutInformation.A02 = ImmutableList.copyOf((Collection) arrayListA0u15);
                checkoutInformation.A03 = C18P.A0j(parcel);
                checkoutInformation.A04 = parcel.readString();
                deliverySetting = checkoutInformation;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                CheckoutItem checkoutItem = new CheckoutItem();
                checkoutItem.A04 = parcel.readString();
                checkoutItem.A03 = parcel.readString();
                checkoutItem.A02 = parcel.readString();
                checkoutItem.A01 = parcel.readString();
                checkoutItem.A00 = parcel.readString();
                deliverySetting = checkoutItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                CheckoutOption checkoutOption = new CheckoutOption();
                checkoutOption.A01 = parcel.readString();
                checkoutOption.A02 = parcel.readString();
                checkoutOption.A03 = C51T.A0L(parcel);
                checkoutOption.A00 = C51T.A03(parcel, CheckoutConfigPrice.class);
                deliverySetting = checkoutOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                CheckoutOptionsPurchaseInfoExtension checkoutOptionsPurchaseInfoExtension = new CheckoutOptionsPurchaseInfoExtension();
                checkoutOptionsPurchaseInfoExtension.A05 = parcel.readString();
                checkoutOptionsPurchaseInfoExtension.A06 = parcel.readString();
                checkoutOptionsPurchaseInfoExtension.A03 = parcel.readString();
                checkoutOptionsPurchaseInfoExtension.A04 = parcel.readString();
                checkoutOptionsPurchaseInfoExtension.A02 = ECI.A0j(parcel, String.class);
                checkoutOptionsPurchaseInfoExtension.A01 = ECI.A0j(parcel, CheckoutOption.class);
                checkoutOptionsPurchaseInfoExtension.A07 = C51T.A0L(parcel);
                checkoutOptionsPurchaseInfoExtension.A08 = C51T.A0L(parcel);
                checkoutOptionsPurchaseInfoExtension.A00 = (CheckoutCustomOption) C18O.A07(parcel, CheckoutCustomOption.class);
                checkoutOptionsPurchaseInfoExtension.A09 = C51T.A0L(parcel);
                deliverySetting = checkoutOptionsPurchaseInfoExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                CheckoutPayActionContent checkoutPayActionContent = new CheckoutPayActionContent();
                checkoutPayActionContent.A00 = parcel.readString();
                checkoutPayActionContent.A01 = parcel.readString();
                checkoutPayActionContent.A02 = parcel.readString();
                checkoutPayActionContent.A03 = parcel.readString();
                checkoutPayActionContent.A04 = parcel.readString();
                deliverySetting = checkoutPayActionContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                CheckoutPaymentInfo checkoutPaymentInfo = new CheckoutPaymentInfo();
                checkoutPaymentInfo.A00 = (PaymentItemType) C51T.A06(parcel, PaymentItemType.class);
                checkoutPaymentInfo.A03 = parcel.readString();
                checkoutPaymentInfo.A02 = parcel.readString();
                try {
                    abstractC38141kxA0F = new C47P().A0F(parcel.readString());
                } catch (Exception unused) {
                    abstractC38141kxA0F = null;
                }
                checkoutPaymentInfo.A01 = (C2L6) abstractC38141kxA0F;
                deliverySetting = checkoutPaymentInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                MemoCheckoutPurchaseInfoExtension memoCheckoutPurchaseInfoExtension = new MemoCheckoutPurchaseInfoExtension();
                memoCheckoutPurchaseInfoExtension.A00 = (FormFieldAttributes) C18O.A07(parcel, ML6.class);
                deliverySetting = memoCheckoutPurchaseInfoExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                NotesCheckoutPurchaseInfoExtension notesCheckoutPurchaseInfoExtension = new NotesCheckoutPurchaseInfoExtension();
                notesCheckoutPurchaseInfoExtension.A01 = (FormFieldAttributes) C18O.A07(parcel, ML6.class);
                notesCheckoutPurchaseInfoExtension.A00 = MLD.A00(parcel.readString());
                deliverySetting = notesCheckoutPurchaseInfoExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                PaymentMethodCheckoutPurchaseInfoExtension paymentMethodCheckoutPurchaseInfoExtension = new PaymentMethodCheckoutPurchaseInfoExtension();
                paymentMethodCheckoutPurchaseInfoExtension.A00 = C51T.A0L(parcel);
                deliverySetting = paymentMethodCheckoutPurchaseInfoExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                PaymentParticipant paymentParticipant = new PaymentParticipant();
                paymentParticipant.A02 = parcel.readString();
                paymentParticipant.A01 = parcel.readString();
                paymentParticipant.A00 = parcel.readString();
                deliverySetting = paymentParticipant;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                PriceAmountInputCheckoutPurchaseInfoExtension priceAmountInputCheckoutPurchaseInfoExtension = new PriceAmountInputCheckoutPurchaseInfoExtension();
                priceAmountInputCheckoutPurchaseInfoExtension.A00 = (AmountFormData) C18O.A07(parcel, ML6.class);
                deliverySetting = priceAmountInputCheckoutPurchaseInfoExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                SimpleCheckoutPurchaseInfoExtension simpleCheckoutPurchaseInfoExtension = new SimpleCheckoutPurchaseInfoExtension();
                simpleCheckoutPurchaseInfoExtension.A00 = (MLD) C51T.A06(parcel, MLD.class);
                deliverySetting = simpleCheckoutPurchaseInfoExtension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                BubbleComponent bubbleComponent = new BubbleComponent();
                if (ECI.A03(parcel, bubbleComponent) == 0) {
                    bubbleComponent.A00 = null;
                } else {
                    bubbleComponent.A00 = (Lf3) NQ3.A01(parcel);
                }
                bubbleComponent.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                bubbleComponent.A02 = C18P.A0j(parcel);
                deliverySetting = bubbleComponent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                CallToAction callToAction = new CallToAction();
                callToAction.A01 = ECI.A0x(parcel, callToAction);
                if (parcel.readInt() == 0) {
                    callToAction.A02 = null;
                } else {
                    callToAction.A02 = parcel.readString();
                }
                callToAction.A00 = parcel.readInt() != 0 ? EnumC46672MKy.values()[parcel.readInt()] : null;
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i22 = parcel.readInt();
                int iA0216 = 0;
                while (iA0216 < i22) {
                    iA0216 = C18O.A02(parcel, hashSetA0x7, iA0216);
                }
                callToAction.A03 = Collections.unmodifiableSet(hashSetA0x7);
                deliverySetting = callToAction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                PaymentsError paymentsError = new PaymentsError();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(paymentsError);
                paymentsError.A00 = parcel.readInt();
                paymentsError.A05 = parcel.readString();
                paymentsError.A06 = parcel.readString();
                if (parcel.readInt() == 0) {
                    paymentsError.A07 = null;
                } else {
                    paymentsError.A07 = parcel.readString();
                }
                paymentsError.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    paymentsError.A03 = null;
                } else {
                    paymentsError.A03 = EnumC46669MKv.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    paymentsError.A04 = null;
                } else {
                    paymentsError.A04 = AbstractC44814L6t.A0Y(parcel);
                }
                if (parcel.readInt() == 0) {
                    paymentsError.A01 = null;
                } else {
                    paymentsError.A01 = (CallToAction) parcel.readParcelable(classLoaderA0Q10);
                }
                paymentsError.A02 = parcel.readInt() != 0 ? (CallToAction) parcel.readParcelable(classLoaderA0Q10) : null;
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i23 = parcel.readInt();
                int iA0217 = 0;
                while (iA0217 < i23) {
                    iA0217 = C18O.A02(parcel, hashSetA0x8, iA0217);
                }
                paymentsError.A09 = Collections.unmodifiableSet(hashSetA0x8);
                deliverySetting = paymentsError;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                CheckoutAnalyticsParams checkoutAnalyticsParams = new CheckoutAnalyticsParams();
                ClassLoader classLoaderA0Q11 = C18O.A0Q(checkoutAnalyticsParams);
                if (parcel.readInt() == 0) {
                    checkoutAnalyticsParams.A00 = null;
                } else {
                    checkoutAnalyticsParams.A00 = PaymentsFlowStep.values()[parcel.readInt()];
                }
                checkoutAnalyticsParams.A01 = parcel.readInt() != 0 ? PaymentsFlowStep.values()[parcel.readInt()] : null;
                checkoutAnalyticsParams.A02 = (PaymentsLoggingSessionData) parcel.readParcelable(classLoaderA0Q11);
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i24 = parcel.readInt();
                int iA0218 = 0;
                while (iA0218 < i24) {
                    iA0218 = C18O.A02(parcel, hashSetA0x9, iA0218);
                }
                checkoutAnalyticsParams.A03 = Collections.unmodifiableSet(hashSetA0x9);
                deliverySetting = checkoutAnalyticsParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                CheckoutCommonParams checkoutCommonParams = new CheckoutCommonParams();
                checkoutCommonParams.A05 = C51T.A05(parcel, EnumC46582MGm.class.getClassLoader());
                checkoutCommonParams.A06 = (Currency) parcel.readSerializable();
                JSONObject jSONObjectA18 = null;
                try {
                    String string10 = parcel.readString();
                    if (string10 != null) {
                        jSONObjectA18 = C18N.A18(string10);
                    }
                } catch (JSONException unused2) {
                }
                checkoutCommonParams.A07 = jSONObjectA18;
                JSONObject jSONObjectA182 = null;
                try {
                    String string11 = parcel.readString();
                    if (string11 != null) {
                        jSONObjectA182 = C18N.A18(string11);
                    }
                } catch (JSONException unused3) {
                }
                checkoutCommonParams.A08 = jSONObjectA182;
                checkoutCommonParams.A04 = C51T.A05(parcel, ContactInfoType.class.getClassLoader());
                try {
                    abstractC38141kxA0F2 = new C47P().A0F(parcel.readString());
                } catch (Exception unused4) {
                    abstractC38141kxA0F2 = null;
                }
                checkoutCommonParams.A03 = (C2L6) abstractC38141kxA0F2;
                Class<?> cls2 = checkoutCommonParams.getClass();
                checkoutCommonParams.A00 = C18O.A07(parcel, cls2);
                checkoutCommonParams.A02 = (CheckoutCommonParamsCore) C18O.A07(parcel, CheckoutCommonParamsCore.class);
                checkoutCommonParams.A01 = C18O.A07(parcel, cls2);
                deliverySetting = checkoutCommonParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                CheckoutCommonParamsCore checkoutCommonParamsCore = new CheckoutCommonParamsCore();
                ClassLoader classLoaderA0Q12 = C18O.A0Q(checkoutCommonParamsCore);
                int iA0219 = 0;
                checkoutCommonParamsCore.A0S = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A00 = null;
                } else {
                    checkoutCommonParamsCore.A00 = (Intent) parcel.readParcelable(classLoaderA0Q12);
                }
                checkoutCommonParamsCore.A0B = (CheckoutAnalyticsParams) parcel.readParcelable(classLoaderA0Q12);
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0G = null;
                } else {
                    int i25 = parcel.readInt();
                    ArrayList arrayListA0u16 = AnonymousClass001.A0u(i25);
                    int iA0220 = 0;
                    while (iA0220 < i25) {
                        iA0220 = ECI.A02(parcel, CheckoutConfigPrice.CREATOR, arrayListA0u16, iA0220);
                    }
                    checkoutCommonParamsCore.A0G = ImmutableList.copyOf((Collection) arrayListA0u16);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A04 = null;
                } else {
                    checkoutCommonParamsCore.A04 = (CheckoutEntity) parcel.readParcelable(classLoaderA0Q12);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A05 = null;
                } else {
                    checkoutCommonParamsCore.A05 = (CheckoutInfoCheckoutPurchaseInfoExtension) parcel.readParcelable(classLoaderA0Q12);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A06 = null;
                } else {
                    checkoutCommonParamsCore.A06 = (CheckoutInformation) CheckoutInformation.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0H = null;
                } else {
                    int i26 = parcel.readInt();
                    ArrayList arrayListA0u17 = AnonymousClass001.A0u(i26);
                    int iA0221 = 0;
                    while (iA0221 < i26) {
                        iA0221 = ECI.A02(parcel, CheckoutItem.CREATOR, arrayListA0u17, iA0221);
                    }
                    checkoutCommonParamsCore.A0H = ImmutableList.copyOf((Collection) arrayListA0u17);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0I = null;
                } else {
                    int i27 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i27);
                    int iA0222 = 0;
                    while (iA0222 < i27) {
                        iA0222 = ECI.A02(parcel, CheckoutOptionsPurchaseInfoExtension.CREATOR, arrayListA0u18, iA0222);
                    }
                    checkoutCommonParamsCore.A0I = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                checkoutCommonParamsCore.A0J = AbstractC22359AkK.A0u(parcel, 20);
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A03 = null;
                } else {
                    checkoutCommonParamsCore.A03 = (CheckoutConfigPrice) CheckoutConfigPrice.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A01 = null;
                } else {
                    checkoutCommonParamsCore.A01 = (Intent) parcel.readParcelable(classLoaderA0Q12);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0L = null;
                } else {
                    checkoutCommonParamsCore.A0L = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0C = null;
                } else {
                    checkoutCommonParamsCore.A0C = (EmailInfoCheckoutParams) EmailInfoCheckoutParams.CREATOR.createFromParcel(parcel);
                }
                checkoutCommonParamsCore.A0T = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0U = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A07 = null;
                } else {
                    checkoutCommonParamsCore.A07 = (MemoCheckoutPurchaseInfoExtension) parcel.readParcelable(classLoaderA0Q12);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0M = null;
                } else {
                    checkoutCommonParamsCore.A0M = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A08 = null;
                } else {
                    checkoutCommonParamsCore.A08 = (NotesCheckoutPurchaseInfoExtension) parcel.readParcelable(classLoaderA0Q12);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0N = null;
                } else {
                    checkoutCommonParamsCore.A0N = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A09 = null;
                } else {
                    checkoutCommonParamsCore.A09 = ML5.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0O = null;
                } else {
                    checkoutCommonParamsCore.A0O = parcel.readString();
                }
                checkoutCommonParamsCore.A0E = AbstractC44814L6t.A0Y(parcel);
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0P = null;
                } else {
                    checkoutCommonParamsCore.A0P = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0F = null;
                } else {
                    checkoutCommonParamsCore.A0F = (PaymentsCountdownTimerParams) PaymentsCountdownTimerParams.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0D = null;
                } else {
                    checkoutCommonParamsCore.A0D = (PaymentsDecoratorParams) parcel.readParcelable(classLoaderA0Q12);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0A = null;
                } else {
                    checkoutCommonParamsCore.A0A = (PriceAmountInputCheckoutPurchaseInfoExtension) parcel.readParcelable(classLoaderA0Q12);
                }
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A0Q = null;
                } else {
                    checkoutCommonParamsCore.A0Q = parcel.readString();
                }
                checkoutCommonParamsCore.A0V = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0W = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0X = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0Y = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0Z = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0a = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0b = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0c = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    checkoutCommonParamsCore.A02 = null;
                } else {
                    checkoutCommonParamsCore.A02 = (Intent) parcel.readParcelable(classLoaderA0Q12);
                }
                checkoutCommonParamsCore.A0K = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                checkoutCommonParamsCore.A0d = C18P.A1T(parcel);
                checkoutCommonParamsCore.A0e = ECI.A1Y(parcel);
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i28 = parcel.readInt();
                while (iA0219 < i28) {
                    iA0219 = C18O.A02(parcel, hashSetA0x10, iA0219);
                }
                checkoutCommonParamsCore.A0R = Collections.unmodifiableSet(hashSetA0x10);
                deliverySetting = checkoutCommonParamsCore;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                PaymentsCountrySelectorViewParams paymentsCountrySelectorViewParams = new PaymentsCountrySelectorViewParams();
                ClassLoader classLoaderA0Q13 = C18O.A0Q(paymentsCountrySelectorViewParams);
                paymentsCountrySelectorViewParams.A01 = AbstractC44814L6t.A0Y(parcel);
                paymentsCountrySelectorViewParams.A00 = parcel.readInt() == 0 ? null : (Country) parcel.readParcelable(classLoaderA0Q13);
                HashSet hashSetA0x11 = AnonymousClass001.A0x();
                int i29 = parcel.readInt();
                int iA0223 = 0;
                while (iA0223 < i29) {
                    iA0223 = C18O.A02(parcel, hashSetA0x11, iA0223);
                }
                paymentsCountrySelectorViewParams.A02 = Collections.unmodifiableSet(hashSetA0x11);
                deliverySetting = paymentsCountrySelectorViewParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                ConfirmationCommonParams confirmationCommonParams = new ConfirmationCommonParams();
                Class<?> cls3 = confirmationCommonParams.getClass();
                confirmationCommonParams.A01 = C18O.A07(parcel, cls3);
                confirmationCommonParams.A00 = (Intent) C18O.A07(parcel, cls3);
                confirmationCommonParams.A02 = (ConfirmationCommonParamsCore) C18O.A07(parcel, ConfirmationCommonParamsCore.class);
                confirmationCommonParams.A03 = parcel.readString();
                confirmationCommonParams.A04 = parcel.readString();
                deliverySetting = confirmationCommonParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                ConfirmationCommonParamsCore confirmationCommonParamsCore = new ConfirmationCommonParamsCore();
                ClassLoader classLoaderA0Q14 = C18O.A0Q(confirmationCommonParamsCore);
                confirmationCommonParamsCore.A01 = EnumC46578MGf.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    confirmationCommonParamsCore.A02 = null;
                } else {
                    confirmationCommonParamsCore.A02 = (ConfirmationViewParams) parcel.readParcelable(classLoaderA0Q14);
                }
                confirmationCommonParamsCore.A06 = AbstractC44814L6t.A0Y(parcel);
                if (parcel.readInt() == 0) {
                    confirmationCommonParamsCore.A07 = null;
                } else {
                    confirmationCommonParamsCore.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    confirmationCommonParamsCore.A08 = null;
                } else {
                    confirmationCommonParamsCore.A08 = parcel.readString();
                }
                confirmationCommonParamsCore.A04 = (PaymentsDecoratorParams) parcel.readParcelable(classLoaderA0Q14);
                if (parcel.readInt() == 0) {
                    confirmationCommonParamsCore.A05 = null;
                } else {
                    confirmationCommonParamsCore.A05 = (PaymentsLoggingSessionData) parcel.readParcelable(classLoaderA0Q14);
                }
                confirmationCommonParamsCore.A0A = ECI.A1X(parcel);
                confirmationCommonParamsCore.A03 = parcel.readInt() != 0 ? (SubscriptionConfirmationViewParam) parcel.readParcelable(classLoaderA0Q14) : null;
                confirmationCommonParamsCore.A00 = parcel.readInt();
                confirmationCommonParamsCore.A09 = C18P.A0j(parcel);
                deliverySetting = confirmationCommonParamsCore;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                ConfirmationMessageParams confirmationMessageParams = new ConfirmationMessageParams();
                if (ECI.A03(parcel, confirmationMessageParams) == 0) {
                    confirmationMessageParams.A01 = null;
                } else {
                    int i30 = parcel.readInt();
                    ArrayList arrayListA0u19 = AnonymousClass001.A0u(i30);
                    for (int i31 = 0; i31 < i30; i31++) {
                        AnonymousClass001.A1J(arrayListA0u19, parcel.readInt());
                    }
                    confirmationMessageParams.A01 = ImmutableList.copyOf((Collection) arrayListA0u19);
                }
                confirmationMessageParams.A02 = AbstractC22359AkK.A0u(parcel, 2);
                if (parcel.readInt() == 0) {
                    confirmationMessageParams.A03 = null;
                } else {
                    confirmationMessageParams.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    confirmationMessageParams.A04 = null;
                } else {
                    confirmationMessageParams.A04 = parcel.readString();
                }
                confirmationMessageParams.A00 = parcel.readInt() != 0 ? (Lf3) NQ3.A01(parcel) : null;
                confirmationMessageParams.A05 = C18P.A0j(parcel);
                deliverySetting = confirmationMessageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                ConfirmationViewParams confirmationViewParams = new ConfirmationViewParams();
                ClassLoader classLoaderA0Q15 = C18O.A0Q(confirmationViewParams);
                ImmutableList immutableListCopyOf3 = null;
                if (parcel.readInt() == 0) {
                    confirmationViewParams.A00 = null;
                } else {
                    confirmationViewParams.A00 = (C58462jc) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    confirmationViewParams.A01 = null;
                } else {
                    confirmationViewParams.A01 = (ConfirmationMessageParams) parcel.readParcelable(classLoaderA0Q15);
                }
                if (parcel.readInt() == 0) {
                    confirmationViewParams.A02 = null;
                } else {
                    confirmationViewParams.A02 = (ConfirmationMessageParams) parcel.readParcelable(classLoaderA0Q15);
                }
                if (parcel.readInt() == 0) {
                    confirmationViewParams.A03 = null;
                } else {
                    confirmationViewParams.A03 = (HeroImageParams) parcel.readParcelable(classLoaderA0Q15);
                }
                if (parcel.readInt() == 0) {
                    confirmationViewParams.A04 = null;
                } else {
                    confirmationViewParams.A04 = (PostPurchaseAction) parcel.readParcelable(classLoaderA0Q15);
                }
                if (parcel.readInt() != 0) {
                    int i32 = parcel.readInt();
                    ArrayList arrayListA0u20 = AnonymousClass001.A0u(i32);
                    int iA017 = 0;
                    while (iA017 < i32) {
                        iA017 = C18O.A01(parcel, classLoaderA0Q15, arrayListA0u20, iA017);
                    }
                    immutableListCopyOf3 = ImmutableList.copyOf((Collection) arrayListA0u20);
                }
                confirmationViewParams.A05 = immutableListCopyOf3;
                deliverySetting = confirmationViewParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                HeroImageParams heroImageParams = new HeroImageParams();
                heroImageParams.A00 = ECI.A03(parcel, heroImageParams) == 0 ? null : AbstractC22359AkK.A0u(parcel, 3);
                heroImageParams.A01 = parcel.readString();
                HashSet hashSetA0x12 = AnonymousClass001.A0x();
                int i33 = parcel.readInt();
                int iA0224 = 0;
                while (iA0224 < i33) {
                    iA0224 = C18O.A02(parcel, hashSetA0x12, iA0224);
                }
                heroImageParams.A02 = Collections.unmodifiableSet(hashSetA0x12);
                deliverySetting = heroImageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                InviteFriendsActionData inviteFriendsActionData = new InviteFriendsActionData();
                inviteFriendsActionData.A00 = ECI.A0x(parcel, inviteFriendsActionData);
                deliverySetting = inviteFriendsActionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                PostPurchaseAction postPurchaseAction = new PostPurchaseAction();
                ClassLoader classLoaderA0Q16 = C18O.A0Q(postPurchaseAction);
                if (parcel.readInt() == 0) {
                    postPurchaseAction.A02 = null;
                } else {
                    postPurchaseAction.A02 = parcel.readString();
                }
                postPurchaseAction.A00 = parcel.readInt() != 0 ? (PostPurchaseActionSpec$PostPurchaseActionData) parcel.readParcelable(classLoaderA0Q16) : null;
                postPurchaseAction.A01 = AbstractC22359AkK.A0u(parcel, 4);
                deliverySetting = postPurchaseAction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                SimpleConfirmationData simpleConfirmationData = new SimpleConfirmationData();
                simpleConfirmationData.A01 = C51T.A05(parcel, MGl.class.getClassLoader());
                parcel.readParcelable(ProductConfirmationData.class.getClassLoader());
                simpleConfirmationData.A00 = (ConfirmationCommonParams) C18O.A07(parcel, ConfirmationCommonParams.class);
                deliverySetting = simpleConfirmationData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                SubscriptionConfirmationViewParam subscriptionConfirmationViewParam = new SubscriptionConfirmationViewParam();
                if (ECI.A03(parcel, subscriptionConfirmationViewParam) == 0) {
                    subscriptionConfirmationViewParam.A02 = null;
                } else {
                    subscriptionConfirmationViewParam.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    subscriptionConfirmationViewParam.A03 = null;
                } else {
                    subscriptionConfirmationViewParam.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    subscriptionConfirmationViewParam.A00 = null;
                } else {
                    subscriptionConfirmationViewParam.A00 = (Lf3) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    subscriptionConfirmationViewParam.A01 = null;
                } else {
                    subscriptionConfirmationViewParam.A01 = (Lf3) NQ3.A01(parcel);
                }
                if (parcel.readInt() == 0) {
                    subscriptionConfirmationViewParam.A04 = null;
                } else {
                    subscriptionConfirmationViewParam.A04 = parcel.readString();
                }
                subscriptionConfirmationViewParam.A05 = parcel.readInt() != 0 ? parcel.readString() : null;
                subscriptionConfirmationViewParam.A06 = C18P.A0j(parcel);
                deliverySetting = subscriptionConfirmationViewParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                ViewPurchasedItemsActionData viewPurchasedItemsActionData = new ViewPurchasedItemsActionData();
                viewPurchasedItemsActionData.A00 = ECI.A03(parcel, viewPurchasedItemsActionData);
                deliverySetting = viewPurchasedItemsActionData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                EmailContactInfo emailContactInfo = new EmailContactInfo();
                emailContactInfo.A01 = parcel.readString();
                emailContactInfo.A00 = parcel.readString();
                emailContactInfo.A02 = C51T.A0L(parcel);
                deliverySetting2 = emailContactInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                EmailInfoCheckoutParams emailInfoCheckoutParams = new EmailInfoCheckoutParams();
                if (ECI.A03(parcel, emailInfoCheckoutParams) == 0) {
                    emailInfoCheckoutParams.A00 = null;
                } else {
                    emailInfoCheckoutParams.A00 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    emailInfoCheckoutParams.A01 = null;
                } else {
                    emailInfoCheckoutParams.A01 = parcel.readString();
                }
                emailInfoCheckoutParams.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                emailInfoCheckoutParams.A03 = C18P.A0j(parcel);
                deliverySetting = emailInfoCheckoutParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                deliverySetting2 = deliverySetting;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                PhoneNumberContactInfo phoneNumberContactInfo = new PhoneNumberContactInfo();
                phoneNumberContactInfo.A01 = parcel.readString();
                phoneNumberContactInfo.A02 = parcel.readString();
                phoneNumberContactInfo.A00 = parcel.readString();
                phoneNumberContactInfo.A03 = C51T.A0L(parcel);
                deliverySetting2 = phoneNumberContactInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2655$t) {
            case 0:
                return new RestrictUserBottomSheetFragmentParams[i];
            case 1:
                return new RestrictUserBottomSheetUserModel[i];
            case 2:
                return new DeliverySetting[i];
            case 3:
                return new MultiIgSetting[i];
            case 4:
                return new ReachabilitySection[i];
            case 5:
                return new ReachabilitySetting[i];
            case 6:
                return new ReachabilitySettingsData[i];
            case 7:
                return new ReachabilitySettingsProposedChanges[i];
            case 8:
                return new PhoneReconfirmationInfo[i];
            case 9:
                return new QuickReply[i];
            case 10:
                return new QuickReplyApiMetadata[i];
            case 11:
                return new NamojiCustomizationPickerParams[i];
            case 12:
                return new CountryIsoList[i];
            case 13:
                return new DelegatingMigColorScheme[i];
            case 14:
                return new SubscriptionParcelable[i];
            case 15:
                return new MusicPickerCategoryQueryParamsInput[i];
            case 16:
                return new MusicPickerQueryParamsInput[i];
            case 17:
                return new MusicBeatModel[i];
            case 18:
                return new MusicLyricsLineModel[i];
            case 19:
                return new MusicLyricsLineWordOffsetsModel[i];
            case 20:
                return new NavigationConfig[i];
            case 21:
                return new DirectInstallDownloadEvent[i];
            case 22:
                return new OpenIDCredential[i];
            case 23:
                return new LoggedOutNotification[i];
            case 24:
                return new SwitchToFbAccountNotification[i];
            case 25:
                return new LayoutFeatures[i];
            case 26:
                return new OpenAppConfig[i];
            case 27:
                return new ProfileData[i];
            case 28:
                return new CommsHubNavigationSource[i];
            case 29:
                return new ContextualSuggestionActionExtraModel[i];
            case 30:
                return new ContextualSuggestionModel[i];
            case 31:
                return new TagItem[i];
            case 32:
                return new PagesMarkAsPaidP2pPaymentData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new CustomerLabel[i];
            case 34:
                return new BizAppBusinessPermissions[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new BizAppConfigNode[i];
            case 36:
                return new BusinessProfileAddress[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new BizAppAdditionalConfigNode[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new BizAppAsset[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new BizAppAssetSummary[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new BizAppGlobalScope[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new BizAppGlobalScopeSummary[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new SimplePairedStateData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new AuthenticationParams[i];
            case 44:
                return new BioPromptContent[i];
            case 45:
                return new DynamicDescriptorParams[i];
            case 46:
                return new NuxFollowUpAction[i];
            case 47:
                return new DeletePaymentPinParams[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new FbpayPin[i];
            case 49:
                return new PaymentPin[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new PaymentPinStatus[i];
            case 51:
                return new PaymentPinParams[i];
            case 52:
                return new CreateFingerprintNonceParams[i];
            case 53:
                return new VerifyFingerprintNonceParams[i];
            case 54:
                return new PaymentPinSettingsParams[i];
            case 55:
                return new CatalogItemsConfig[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new CustomItemsConfig[i];
            case 57:
                return new InvoiceConfirmationCreationConfig[i];
            case 58:
                return new PaymentsCartParams[i];
            case 59:
                return new SimpleCartItem[i];
            case 60:
                return new SimpleCartScreenConfig[i];
            case 61:
                return new CheckoutConfigPrice[i];
            case 62:
                return new CheckoutConfiguration[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new CheckoutContentConfiguration[i];
            case 64:
                return new CheckoutCustomOption[i];
            case 65:
                return new CheckoutEntity[i];
            case 66:
                return new CheckoutEntityScreenComponent[i];
            case 67:
                return new CheckoutInfoCheckoutPurchaseInfoExtension[i];
            case 68:
                return new CheckoutInformation[i];
            case 69:
                return new CheckoutItem[i];
            case 70:
                return new CheckoutOption[i];
            case 71:
                return new CheckoutOptionsPurchaseInfoExtension[i];
            case 72:
                return new CheckoutPayActionContent[i];
            case 73:
                return new CheckoutPaymentInfo[i];
            case 74:
                return new MemoCheckoutPurchaseInfoExtension[i];
            case 75:
                return new NotesCheckoutPurchaseInfoExtension[i];
            case 76:
                return new PaymentMethodCheckoutPurchaseInfoExtension[i];
            case 77:
                return new PaymentParticipant[i];
            case 78:
                return new PriceAmountInputCheckoutPurchaseInfoExtension[i];
            case 79:
                return new SimpleCheckoutPurchaseInfoExtension[i];
            case 80:
                return new BubbleComponent[i];
            case 81:
                return new CallToAction[i];
            case 82:
                return new PaymentsError[i];
            case 83:
                return new CheckoutAnalyticsParams[i];
            case 84:
                return new CheckoutCommonParams[i];
            case 85:
                return new CheckoutCommonParamsCore[i];
            case 86:
                return new PaymentsCountrySelectorViewParams[i];
            case 87:
                return new ConfirmationCommonParams[i];
            case 88:
                return new ConfirmationCommonParamsCore[i];
            case 89:
                return new ConfirmationMessageParams[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new ConfirmationViewParams[i];
            case 91:
                return new HeroImageParams[i];
            case 92:
                return new InviteFriendsActionData[i];
            case 93:
                return new PostPurchaseAction[i];
            case 94:
                return new SimpleConfirmationData[i];
            case 95:
                return new SubscriptionConfirmationViewParam[i];
            case 96:
                return new ViewPurchasedItemsActionData[i];
            case 97:
                return new EmailContactInfo[i];
            case 98:
                return new EmailInfoCheckoutParams[i];
            case 99:
                return new PhoneNumberContactInfo[i];
            default:
                return C18N.A1Z();
        }
    }
}
