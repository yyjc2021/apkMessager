package p000X;

import android.app.Notification;
import android.graphics.Bitmap;
import android.location.Location;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.os.IResultReceiver;
import android.support.v4.os.IResultReceiver$Stub$Proxy;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.AppCompatSpinner$SavedState;
import androidx.compose.foundation.lazy.layout.DefaultLazyKey;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.core.widget.NestedScrollView;
import androidx.media3.common.DrmInitData;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.SeekBarPreference;
import androidx.preference.TwoStatePreference;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
import androidx.versionedparcelable.ParcelImpl;
import androidx.work.multiprocess.parcelable.ParcelableConstraints;
import androidx.work.multiprocess.parcelable.ParcelableData;
import androidx.work.multiprocess.parcelable.ParcelableForegroundRequestInfo;
import androidx.work.multiprocess.parcelable.ParcelableInterruptRequest;
import androidx.work.multiprocess.parcelable.ParcelableRemoteWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableResult;
import androidx.work.multiprocess.parcelable.ParcelableRuntimeExtras;
import androidx.work.multiprocess.parcelable.ParcelableUpdateRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkContinuationImpl;
import androidx.work.multiprocess.parcelable.ParcelableWorkInfo;
import androidx.work.multiprocess.parcelable.ParcelableWorkInfos;
import androidx.work.multiprocess.parcelable.ParcelableWorkQuery;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequests;
import androidx.work.multiprocess.parcelable.ParcelableWorkerParameters;
import com.airbnb.lottie.LottieAnimationView;
import com.bloks.stdlib.components.bkcomponentscollection.StickyHeadersLinearLayoutManager;
import com.encryptedbackups.storagemanagers.otc.model.OneTimeCodeDevice;
import com.facebook.abtest.p003qe.protocol.sync.QuickExperimentLoggingParams;
import com.facebook.abtest.p003qe.protocol.sync.SyncMultiQuickExperimentParams;
import com.facebook.abtest.p003qe.protocol.sync.SyncQuickExperimentParams;
import com.facebook.abtest.p003qe.protocol.sync.user.SyncMultiQuickExperimentUserInfoResult;
import com.facebook.abtest.p003qe.protocol.sync.user.SyncQuickExperimentUserInfoResult;
import com.facebook.account.common.model.ContactPointSuggestion;
import com.facebook.account.common.model.ContactPointSuggestions;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchMethod$Params;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchResult;
import com.facebook.account.login.model.DeviceEmailSoftMatchData;
import com.facebook.account.recovery.common.model.AccountCandidateContactPoint;
import com.facebook.account.recovery.common.model.AccountCandidateContactPointList;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.account.recovery.common.model.AccountCandidatesSummary;
import com.facebook.account.recovery.common.protocol.AccountRecoveryActivationsParams;
import com.facebook.account.recovery.common.protocol.AccountRecoveryLaraEndpointMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryLaraEndpointMethod$Result;
import com.facebook.account.recovery.common.protocol.AccountRecoveryLoginHelpNotifMethodResult;
import com.facebook.account.recovery.common.protocol.AccountRecoveryNewEmailsMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryNewEmailsMethodResult;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethod$Result;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;
import com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Result;
import com.facebook.account.recovery.common.protocol.AccountRecoveryShortUrlHandlerMethodResult;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Result;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateFlashCallMethod$Params;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateFlashCallMethod$Result;
import com.facebook.account.recovery.common.protocol.OpenIDConnectAccountRecoveryMethodParams;
import com.facebook.account.recovery.common.protocol.OpenIDConnectAccountRecoveryMethodResult;
import com.facebook.account.simplerecovery.flashcall.model.FlashCallCliFilter;
import com.facebook.account.twofac.protocol.CheckApprovedMachineMethod$ApprovalStatus;
import com.facebook.account.twofac.protocol.CheckApprovedMachineMethod$Result;
import com.facebook.account.twofac.protocol.CheckApprovedMachineParams;
import com.facebook.account.twofac.protocol.LoginApprovalNotificationData;
import com.facebook.account.twofac.protocol.LoginApprovalResendCodeParams;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadInput;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadParams;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.advancedcryptotransport.model.SecurityAlert;
import com.facebook.android.instantexperiences.autofill.model.AddressAutofillData;
import com.facebook.android.instantexperiences.autofill.model.EmailAutofillData;
import com.facebook.android.instantexperiences.autofill.model.NameAutofillData;
import com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.api.feedtype.FeedType;
import com.facebook.api.growth.contactimporter.PhonebookLookupResultContact;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.NRu */
/* loaded from: classes9.dex */
public final class C48760NRu implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2812$t;

    public C48760NRu(int i) {
        this.f2812$t = i;
    }

    public static C48760NRu A00(int i) {
        return new C48760NRu(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x1197 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.facebook.api.feedtype.FeedType, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v101, types: [android.support.v4.media.session.MediaSessionCompat$QueueItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v102, types: [android.support.v4.media.MediaMetadataCompat, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105, types: [android.support.v4.media.MediaBrowserCompat$MediaItem, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.facebook.android.maps.StaticMapView$StaticMapOptions] */
    /* JADX WARN: Type inference failed for: r2v25, types: [com.facebook.api.growth.contactimporter.PhonebookLookupResultContact, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.facebook.android.maps.model.LatLngBounds, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27, types: [com.facebook.android.maps.model.LatLng, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.facebook.android.maps.model.CameraPosition, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v29, types: [com.facebook.advancedcryptotransport.model.SecurityAlert, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData, com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData] */
    /* JADX WARN: Type inference failed for: r2v30, types: [com.facebook.advancedcryptotransport.model.PeerDevice, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v32, types: [com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadInput, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33, types: [com.facebook.activation.otms.model.OTMSContextualEntrypoint, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v41, types: [com.facebook.account.recovery.common.protocol.OpenIDConnectAccountRecoveryMethodParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v45, types: [com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Params, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v47, types: [com.facebook.account.recovery.common.protocol.AccountRecoveryShortUrlHandlerMethodResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49, types: [com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Params, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v50, types: [com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v52, types: [com.facebook.account.recovery.common.protocol.AccountRecoveryNewEmailsMethodResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v53, types: [com.facebook.account.recovery.common.protocol.AccountRecoveryNewEmailsMethod$Params, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v57, types: [com.facebook.account.recovery.common.protocol.AccountRecoveryActivationsParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v59, types: [com.facebook.account.recovery.common.model.AccountCandidateModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v62, types: [com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v63, types: [com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchMethod$Params, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v65, types: [com.facebook.abtest.qe.protocol.sync.user.SyncMultiQuickExperimentUserInfoResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v66, types: [com.facebook.abtest.qe.protocol.sync.SyncMultiQuickExperimentParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v67, types: [com.facebook.abtest.qe.protocol.sync.QuickExperimentLoggingParams, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v70, types: [androidx.work.multiprocess.parcelable.ParcelableWorkRequests, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v71, types: [androidx.work.multiprocess.parcelable.ParcelableWorkRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v72, types: [androidx.work.multiprocess.parcelable.ParcelableWorkQuery, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v73, types: [androidx.work.multiprocess.parcelable.ParcelableWorkInfos, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v74, types: [androidx.work.multiprocess.parcelable.ParcelableWorkInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v76, types: [androidx.work.multiprocess.parcelable.ParcelableUpdateRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v78, types: [androidx.work.multiprocess.parcelable.ParcelableResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v79, types: [androidx.work.multiprocess.parcelable.ParcelableRemoteWorkRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v80, types: [androidx.work.multiprocess.parcelable.ParcelableForegroundRequestInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v81, types: [androidx.work.multiprocess.parcelable.ParcelableConstraints, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v82, types: [androidx.versionedparcelable.ParcelImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v92, types: [androidx.media3.common.DrmInitData$SchemeData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v93, types: [androidx.media3.common.DrmInitData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v97, types: [android.support.v4.media.session.PlaybackStateCompat$CustomAction, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v98, types: [android.support.v4.media.session.PlaybackStateCompat, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.support.v4.os.IResultReceiver] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Parcelable parcelable;
        Parcelable nameAutofillData;
        Uri mediaUri;
        ?? phonebookLookupResultContact;
        MWH c111405Ki;
        IResultReceiver$Stub$Proxy iResultReceiver$Stub$Proxy;
        switch (this.f2812$t) {
            case 0:
                phonebookLookupResultContact = new MediaBrowserCompat$MediaItem();
                phonebookLookupResultContact.A00 = parcel.readInt();
                phonebookLookupResultContact.A01 = (MediaDescriptionCompat) MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                return nameAutofillData;
            case 1:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                nameAutofillData = null;
                Bundle bundle = null;
                if (objCreateFromParcel != null) {
                    MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                    String mediaId = mediaDescription.getMediaId();
                    CharSequence title = mediaDescription.getTitle();
                    CharSequence subtitle = mediaDescription.getSubtitle();
                    CharSequence description = mediaDescription.getDescription();
                    Bitmap iconBitmap = mediaDescription.getIconBitmap();
                    Uri iconUri = mediaDescription.getIconUri();
                    Bundle extras = mediaDescription.getExtras();
                    if (extras != null) {
                        AbstractC44810L6p.A17(extras, MMM.class);
                        try {
                            extras.isEmpty();
                        } catch (BadParcelableException unused) {
                            Log.e("MediaSessionCompat", "Could not unparcel the data.");
                            extras = null;
                        }
                    }
                    if (extras != null) {
                        mediaUri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (mediaUri != null) {
                            if (!extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || extras.size() != 2) {
                                extras.remove("android.support.v4.media.description.MEDIA_URI");
                                extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            }
                            MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat();
                            mediaDescriptionCompat.A08 = mediaId;
                            mediaDescriptionCompat.A07 = title;
                            mediaDescriptionCompat.A06 = subtitle;
                            mediaDescriptionCompat.A05 = description;
                            mediaDescriptionCompat.A00 = iconBitmap;
                            mediaDescriptionCompat.A02 = iconUri;
                            mediaDescriptionCompat.A04 = bundle;
                            mediaDescriptionCompat.A03 = mediaUri;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            nameAutofillData = mediaDescriptionCompat;
                            mediaDescriptionCompat.A01 = mediaDescription;
                        }
                    } else {
                        mediaUri = null;
                    }
                    bundle = extras;
                    if (mediaUri == null) {
                        mediaUri = mediaDescription.getMediaUri();
                    }
                    MediaDescriptionCompat mediaDescriptionCompat2 = new MediaDescriptionCompat();
                    mediaDescriptionCompat2.A08 = mediaId;
                    mediaDescriptionCompat2.A07 = title;
                    mediaDescriptionCompat2.A06 = subtitle;
                    mediaDescriptionCompat2.A05 = description;
                    mediaDescriptionCompat2.A00 = iconBitmap;
                    mediaDescriptionCompat2.A02 = iconUri;
                    mediaDescriptionCompat2.A04 = bundle;
                    mediaDescriptionCompat2.A03 = mediaUri;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    nameAutofillData = mediaDescriptionCompat2;
                    mediaDescriptionCompat2.A01 = mediaDescription;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                phonebookLookupResultContact = new MediaMetadataCompat();
                phonebookLookupResultContact.A00 = parcel.readBundle(MMM.class.getClassLoader());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                int i = parcel.readInt();
                float f = parcel.readFloat();
                RatingCompat ratingCompat = new RatingCompat();
                ratingCompat.A01 = i;
                ratingCompat.A00 = f;
                parcelable = ratingCompat;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                phonebookLookupResultContact = new MediaSessionCompat$QueueItem();
                phonebookLookupResultContact.A01 = (MediaDescriptionCompat) MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                phonebookLookupResultContact.A00 = parcel.readLong();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                mediaSessionCompat$ResultReceiverWrapper.A00 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                nameAutofillData = mediaSessionCompat$ResultReceiverWrapper;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                Parcelable parcelable2 = parcel.readParcelable(null);
                MediaSessionCompat$Token mediaSessionCompat$Token = new MediaSessionCompat$Token();
                mediaSessionCompat$Token.A00 = parcelable2;
                parcelable = mediaSessionCompat$Token;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.A04 = parcel.readInt();
                parcelableVolumeInfo.A01 = parcel.readInt();
                parcelableVolumeInfo.A03 = parcel.readInt();
                parcelableVolumeInfo.A02 = parcel.readInt();
                parcelableVolumeInfo.A00 = parcel.readInt();
                nameAutofillData = parcelableVolumeInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                phonebookLookupResultContact = new PlaybackStateCompat();
                phonebookLookupResultContact.A02 = parcel.readInt();
                phonebookLookupResultContact.A06 = parcel.readLong();
                phonebookLookupResultContact.A00 = parcel.readFloat();
                phonebookLookupResultContact.A07 = parcel.readLong();
                phonebookLookupResultContact.A05 = parcel.readLong();
                phonebookLookupResultContact.A03 = parcel.readLong();
                phonebookLookupResultContact.A09 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                phonebookLookupResultContact.A0A = parcel.createTypedArrayList(PlaybackStateCompat.CustomAction.CREATOR);
                phonebookLookupResultContact.A04 = parcel.readLong();
                phonebookLookupResultContact.A08 = parcel.readBundle(MMM.class.getClassLoader());
                phonebookLookupResultContact.A01 = parcel.readInt();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                phonebookLookupResultContact = new PlaybackStateCompat.CustomAction();
                phonebookLookupResultContact.A03 = parcel.readString();
                phonebookLookupResultContact.A02 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                phonebookLookupResultContact.A00 = parcel.readInt();
                phonebookLookupResultContact.A01 = parcel.readBundle(MMM.class.getClassLoader());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                android.support.v4.os.ResultReceiver resultReceiver = new android.support.v4.os.ResultReceiver();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    iResultReceiver$Stub$Proxy = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(IResultReceiver.A00);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IResultReceiver)) {
                        IResultReceiver$Stub$Proxy iResultReceiver$Stub$Proxy2 = new IResultReceiver$Stub$Proxy();
                        int iA03 = C0DX.A03(-719786202);
                        iResultReceiver$Stub$Proxy2.A00 = strongBinder;
                        C0DX.A09(-735258490, iA03);
                        iResultReceiver$Stub$Proxy = iResultReceiver$Stub$Proxy2;
                    } else {
                        iResultReceiver$Stub$Proxy = (IResultReceiver) iInterfaceQueryLocalInterface;
                    }
                }
                resultReceiver.A00 = iResultReceiver$Stub$Proxy;
                nameAutofillData = resultReceiver;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                AppCompatSpinner$SavedState appCompatSpinner$SavedState = new AppCompatSpinner$SavedState(parcel);
                appCompatSpinner$SavedState.A00 = AbstractC93754aD.A1V(parcel);
                nameAutofillData = appCompatSpinner$SavedState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                int i2 = parcel.readInt();
                DefaultLazyKey defaultLazyKey = new DefaultLazyKey();
                defaultLazyKey.A00 = i2;
                parcelable = defaultLazyKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                nameAutofillData = new ParcelableSnapshotMutableFloatState(parcel.readFloat());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                nameAutofillData = new ParcelableSnapshotMutableIntState(parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                nameAutofillData = new ParcelableSnapshotMutableLongState(parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                NestedScrollView.SavedState savedState = new NestedScrollView.SavedState(parcel);
                savedState.A00 = parcel.readInt();
                nameAutofillData = savedState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                phonebookLookupResultContact = new DrmInitData();
                phonebookLookupResultContact.A01 = parcel.readString();
                DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) parcel.createTypedArray(DrmInitData.SchemeData.CREATOR);
                phonebookLookupResultContact.A02 = schemeDataArr;
                phonebookLookupResultContact.A00 = schemeDataArr.length;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                phonebookLookupResultContact = new DrmInitData.SchemeData();
                phonebookLookupResultContact.A02 = new UUID(parcel.readLong(), parcel.readLong());
                phonebookLookupResultContact.A00 = parcel.readString();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A03 = parcel.createByteArray();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                EditTextPreference.SavedState savedState2 = new EditTextPreference.SavedState(parcel);
                savedState2.A00 = parcel.readString();
                nameAutofillData = savedState2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                ListPreference.SavedState savedState3 = new ListPreference.SavedState(parcel);
                savedState3.A00 = parcel.readString();
                nameAutofillData = savedState3;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                MultiSelectListPreference.SavedState savedState4 = new MultiSelectListPreference.SavedState(parcel);
                int i3 = parcel.readInt();
                savedState4.A00 = AnonymousClass001.A0x();
                String[] strArr = new String[i3];
                parcel.readStringArray(strArr);
                Collections.addAll(savedState4.A00, strArr);
                nameAutofillData = savedState4;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                nameAutofillData = new Preference.BaseSavedState(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                PreferenceGroup.SavedState savedState5 = new PreferenceGroup.SavedState(parcel);
                savedState5.A00 = parcel.readInt();
                nameAutofillData = savedState5;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                SeekBarPreference.SavedState savedState6 = new SeekBarPreference.SavedState(parcel);
                savedState6.A02 = parcel.readInt();
                savedState6.A01 = parcel.readInt();
                savedState6.A00 = parcel.readInt();
                nameAutofillData = savedState6;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                TwoStatePreference.SavedState savedState7 = new TwoStatePreference.SavedState(parcel);
                savedState7.A00 = ECI.A1X(parcel);
                nameAutofillData = savedState7;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A01 = parcel.readInt();
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A00 = parcel.readInt();
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A02 = ECI.A1X(parcel);
                int i4 = parcel.readInt();
                nameAutofillData = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
                if (i4 > 0) {
                    int[] iArr = new int[i4];
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.A03 = iArr;
                    parcel.readIntArray(iArr);
                    nameAutofillData = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                StaggeredGridLayoutManager.SavedState savedState8 = new StaggeredGridLayoutManager.SavedState();
                savedState8.A00 = parcel.readInt();
                savedState8.A03 = parcel.readInt();
                int i5 = parcel.readInt();
                savedState8.A02 = i5;
                if (i5 > 0) {
                    int[] iArr2 = new int[i5];
                    savedState8.A09 = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i6 = parcel.readInt();
                savedState8.A01 = i6;
                if (i6 > 0) {
                    int[] iArr3 = new int[i6];
                    savedState8.A08 = iArr3;
                    parcel.readIntArray(iArr3);
                }
                savedState8.A07 = AnonymousClass001.A1P(parcel.readInt(), 1);
                savedState8.A05 = C18P.A1T(parcel);
                savedState8.A06 = ECI.A1Z(parcel);
                savedState8.A04 = C18O.A0p(parcel, StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class);
                nameAutofillData = savedState8;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                phonebookLookupResultContact = new ParcelImpl();
                phonebookLookupResultContact.A00 = new LMN(parcel).A04();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                phonebookLookupResultContact = new ParcelableConstraints();
                C101784pC c101784pC = new C101784pC();
                c101784pC.A02(AbstractC103324sN.A05(parcel.readInt()));
                c101784pC.A05 = ECI.A1X(parcel);
                c101784pC.A06 = ECI.A1X(parcel);
                c101784pC.A08 = ECI.A1X(parcel);
                c101784pC.A07 = ECI.A1X(parcel);
                if (parcel.readInt() == 1) {
                    for (C7ZX c7zx : AbstractC103324sN.A07(parcel.createByteArray())) {
                        Uri uri = c7zx.A00;
                        boolean z = c7zx.A01;
                        C24750yX.A0G(uri, 0);
                        Set set = c101784pC.A04;
                        C7ZX c7zx2 = new C7ZX();
                        c7zx2.A00 = uri;
                        c7zx2.A01 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        set.add(c7zx2);
                    }
                }
                long j = parcel.readLong();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c101784pC.A00 = timeUnit.toMillis(j);
                c101784pC.A01 = timeUnit.toMillis(parcel.readLong());
                if (parcel.readInt() == 1) {
                    c101784pC.A01(Ma5.A00(parcel.createIntArray(), parcel.createIntArray()), C0RG.A00);
                }
                phonebookLookupResultContact.A00 = c101784pC.A00();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                C24750yX.A0G(parcel, 0);
                nameAutofillData = new ParcelableData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                phonebookLookupResultContact = new ParcelableForegroundRequestInfo();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A00 = new C48402N2u(parcel.readInt(), (Notification) C18O.A07(parcel, phonebookLookupResultContact.getClass()), parcel.readInt());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                String strA15 = AbstractC165627oS.A15(parcel);
                C24750yX.A0F(strA15);
                int i7 = parcel.readInt();
                C24750yX.A0G(strA15, 1);
                ParcelableInterruptRequest parcelableInterruptRequest = new ParcelableInterruptRequest();
                parcelableInterruptRequest.A01 = strA15;
                parcelableInterruptRequest.A00 = i7;
                parcelable = parcelableInterruptRequest;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                phonebookLookupResultContact = new ParcelableRemoteWorkRequest();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A00 = new ParcelableWorkerParameters(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                phonebookLookupResultContact = new ParcelableResult();
                int i8 = parcel.readInt();
                C101854pJ c101854pJ = new ParcelableData(parcel).A00;
                if (i8 == 1) {
                    c111405Ki = new C45050LMd();
                } else if (i8 == 2) {
                    c111405Ki = new C111405Ki(c101854pJ);
                } else {
                    if (i8 != 3) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A0V("Unknown result type ", i8));
                    }
                    C45051LMe c45051LMe = new C45051LMe();
                    c45051LMe.A00 = c101854pJ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c111405Ki = c45051LMe;
                }
                phonebookLookupResultContact.A00 = c111405Ki;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                nameAutofillData = new ParcelableRuntimeExtras(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                phonebookLookupResultContact = new ParcelableUpdateRequest();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A00 = new ParcelableData(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ParcelableWorkContinuationImpl parcelableWorkContinuationImpl = new ParcelableWorkContinuationImpl();
                ArrayList arrayListA0u = null;
                String string = ECI.A1X(parcel) ? parcel.readString() : null;
                Integer num2 = ParcelableWorkContinuationImpl.A01[parcel.readInt()];
                int i9 = parcel.readInt();
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(i9);
                ClassLoader classLoaderA0Q = C18O.A0Q(parcelableWorkContinuationImpl);
                for (int i10 = 0; i10 < i9; i10++) {
                    arrayListA0u2.add(((ParcelableWorkRequest) parcel.readParcelable(classLoaderA0Q)).A00);
                }
                if (parcel.readInt() == 1) {
                    int i11 = parcel.readInt();
                    arrayListA0u = AnonymousClass001.A0u(i11);
                    for (int i12 = 0; i12 < i11; i12++) {
                        arrayListA0u.add(((ParcelableWorkContinuationImpl) parcel.readParcelable(classLoaderA0Q)).A00);
                    }
                }
                C48080MtH c48080MtH = new C48080MtH();
                c48080MtH.A01 = string;
                c48080MtH.A00 = num2;
                c48080MtH.A03 = arrayListA0u2;
                c48080MtH.A02 = arrayListA0u;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                parcelableWorkContinuationImpl.A00 = c48080MtH;
                nameAutofillData = parcelableWorkContinuationImpl;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                phonebookLookupResultContact = new ParcelableWorkInfo();
                UUID uuidFromString = UUID.fromString(parcel.readString());
                EnumC101844pI enumC101844pIA02 = AbstractC103324sN.A02(parcel.readInt());
                C101854pJ c101854pJ2 = new ParcelableData(parcel).A00;
                HashSet hashSetA0y = AnonymousClass001.A0y(parcel.createStringArray());
                C101854pJ c101854pJ3 = new ParcelableData(parcel).A00;
                int i13 = parcel.readInt();
                int i14 = parcel.readInt();
                C18P.A1I(uuidFromString, enumC101844pIA02);
                C101884pM c101884pM = C101884pM.A09;
                C123915sQ c123915sQ = new C123915sQ();
                c123915sQ.A0B = uuidFromString;
                c123915sQ.A09 = enumC101844pIA02;
                c123915sQ.A0A = hashSetA0y;
                c123915sQ.A06 = c101854pJ2;
                c123915sQ.A07 = c101854pJ3;
                c123915sQ.A01 = i13;
                c123915sQ.A00 = i14;
                c123915sQ.A05 = c101884pM;
                c123915sQ.A03 = 0L;
                c123915sQ.A08 = null;
                c123915sQ.A04 = Long.MAX_VALUE;
                c123915sQ.A02 = -256;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                phonebookLookupResultContact.A00 = c123915sQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                phonebookLookupResultContact = new ParcelableWorkInfos();
                Parcelable[] parcelableArray = parcel.readParcelableArray(C18O.A0Q(phonebookLookupResultContact));
                phonebookLookupResultContact.A00 = AnonymousClass001.A0u(parcelableArray.length);
                for (Parcelable parcelable3 : parcelableArray) {
                    phonebookLookupResultContact.A00.add(((ParcelableWorkInfo) parcelable3).A00);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                phonebookLookupResultContact = new ParcelableWorkQuery();
                ?? EmptyList = Collections.emptyList();
                int i15 = parcel.readInt();
                int i16 = 0;
                if (i15 > 0) {
                    EmptyList = AnonymousClass001.A0u(i15);
                    int i17 = 0;
                    do {
                        EmptyList.add(UUID.fromString(parcel.readString()));
                        i17++;
                    } while (i17 < i15);
                }
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                ?? EmptyList2 = Collections.emptyList();
                int i18 = parcel.readInt();
                if (i18 > 0) {
                    EmptyList2 = AnonymousClass001.A0u(i18);
                    do {
                        EmptyList2.add(AbstractC103324sN.A02(parcel.readInt()));
                        i16++;
                    } while (i16 < i18);
                }
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(EmptyList, 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                AbstractC11850Vz.A05(EmptyList, arrayListA0v);
                C24750yX.A0G(arrayListCreateStringArrayList, 0);
                AbstractC11850Vz.A05(arrayListCreateStringArrayList, arrayListA0t);
                C24750yX.A0G(arrayListCreateStringArrayList2, 0);
                AbstractC11850Vz.A05(arrayListCreateStringArrayList2, arrayListA0t2);
                C24750yX.A0G(EmptyList2, 0);
                AbstractC11850Vz.A05(EmptyList2, arrayListA0t3);
                if (arrayListA0v.isEmpty() && arrayListA0t.isEmpty() && arrayListA0t2.isEmpty() && arrayListA0t3.isEmpty()) {
                    throw AnonymousClass001.A0L("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
                }
                C48079MtG c48079MtG = new C48079MtG();
                c48079MtG.A00 = arrayListA0v;
                c48079MtG.A03 = arrayListA0t;
                c48079MtG.A02 = arrayListA0t2;
                c48079MtG.A01 = arrayListA0t3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                phonebookLookupResultContact.A00 = c48079MtG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                phonebookLookupResultContact = new ParcelableWorkRequest();
                String string2 = parcel.readString();
                HashSet hashSetA0y2 = C18N.A0y(parcel.createStringArrayList());
                C101824pG c101824pG = new C101824pG(string2, parcel.readString());
                c101824pG.A0H = parcel.readString();
                c101824pG.A0E = AbstractC103324sN.A02(parcel.readInt());
                c101824pG.A0C = new ParcelableData(parcel).A00;
                c101824pG.A0D = new ParcelableData(parcel).A00;
                c101824pG.A05 = parcel.readLong();
                c101824pG.A06 = parcel.readLong();
                c101824pG.A04 = parcel.readLong();
                c101824pG.A02 = parcel.readInt();
                c101824pG.A0B = ((ParcelableConstraints) C18O.A07(parcel, phonebookLookupResultContact.getClass())).A00;
                c101824pG.A0F = AbstractC103324sN.A04(parcel.readInt());
                c101824pG.A03 = parcel.readLong();
                c101824pG.A08 = parcel.readLong();
                c101824pG.A0A = parcel.readLong();
                c101824pG.A0K = ECI.A1X(parcel);
                c101824pG.A0G = AbstractC103324sN.A06(parcel.readInt());
                c101824pG.A0I = parcel.readString();
                phonebookLookupResultContact.A00 = new LMj(c101824pG, hashSetA0y2, UUID.fromString(string2));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                phonebookLookupResultContact = new ParcelableWorkRequests();
                Parcelable[] parcelableArray2 = parcel.readParcelableArray(C18O.A0Q(phonebookLookupResultContact));
                phonebookLookupResultContact.A00 = AnonymousClass001.A0u(parcelableArray2.length);
                for (Parcelable parcelable4 : parcelableArray2) {
                    phonebookLookupResultContact.A00.add(((ParcelableWorkRequest) parcelable4).A00);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                nameAutofillData = new ParcelableWorkerParameters(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                LottieAnimationView.SavedState savedState9 = new LottieAnimationView.SavedState(parcel);
                savedState9.A04 = parcel.readString();
                savedState9.A00 = parcel.readFloat();
                savedState9.A06 = ECI.A1X(parcel);
                savedState9.A05 = parcel.readString();
                savedState9.A03 = parcel.readInt();
                savedState9.A02 = parcel.readInt();
                nameAutofillData = savedState9;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                C24750yX.A0G(parcel, 0);
                nameAutofillData = new StickyHeadersLinearLayoutManager.SavedState(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                C24750yX.A0G(strA152, 1);
                OneTimeCodeDevice oneTimeCodeDevice = new OneTimeCodeDevice();
                oneTimeCodeDevice.A00 = strA152;
                oneTimeCodeDevice.A01 = string3;
                oneTimeCodeDevice.A02 = string4;
                oneTimeCodeDevice.A04 = string5;
                oneTimeCodeDevice.A03 = string6;
                parcelable = oneTimeCodeDevice;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                phonebookLookupResultContact = new QuickExperimentLoggingParams();
                phonebookLookupResultContact.A02 = parcel.readString();
                phonebookLookupResultContact.A04 = parcel.readString();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A00 = parcel.readString();
                phonebookLookupResultContact.A03 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                phonebookLookupResultContact = new SyncMultiQuickExperimentParams();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A02 = ECI.A1X(parcel);
                ImmutableList.Builder builder = ImmutableList.builder();
                while (parcel.dataAvail() > 0) {
                    String string7 = parcel.readString();
                    Preconditions.checkNotNull(string7);
                    String string8 = parcel.readString();
                    SyncQuickExperimentParams syncQuickExperimentParams = new SyncQuickExperimentParams();
                    Preconditions.checkNotNull(string7);
                    syncQuickExperimentParams.A00 = string7;
                    syncQuickExperimentParams.A01 = string8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) syncQuickExperimentParams);
                }
                phonebookLookupResultContact.A00 = builder.build();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                phonebookLookupResultContact = new SyncMultiQuickExperimentUserInfoResult();
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                while (parcel.dataAvail() > 0) {
                    arrayListA0t4.add(new SyncQuickExperimentUserInfoResult(parcel));
                }
                phonebookLookupResultContact.A00 = arrayListA0t4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                nameAutofillData = new SyncQuickExperimentUserInfoResult(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                C24750yX.A0G(parcel, 0);
                ContactPointSuggestion contactPointSuggestion = new ContactPointSuggestion();
                contactPointSuggestion.contactPointTypeString = parcel.readString();
                contactPointSuggestion.contactPoint = parcel.readString();
                contactPointSuggestion.source = parcel.readString();
                parcelable = contactPointSuggestion;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                C24750yX.A0G(parcel, 0);
                ContactPointSuggestions contactPointSuggestions = new ContactPointSuggestions();
                Parcelable.Creator creator = ContactPointSuggestion.CREATOR;
                contactPointSuggestions.prefillContactPoints = parcel.createTypedArrayList(creator);
                contactPointSuggestions.autocompleteContactPoints = parcel.createTypedArrayList(creator);
                parcelable = contactPointSuggestions;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                phonebookLookupResultContact = new PasswordEncryptionKeyFetchMethod$Params();
                String string9 = parcel.readString();
                Preconditions.checkNotNull(string9);
                phonebookLookupResultContact.A01 = MHU.valueOf(string9);
                phonebookLookupResultContact.A00 = parcel.readInt();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                phonebookLookupResultContact = new PasswordEncryptionKeyFetchResult();
                phonebookLookupResultContact.mKeyId = parcel.readInt();
                String string10 = parcel.readString();
                Preconditions.checkNotNull(string10);
                phonebookLookupResultContact.mPublicKey = string10;
                phonebookLookupResultContact.mSecondsToLive = parcel.readLong();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                C24750yX.A0G(parcel, 0);
                DeviceEmailSoftMatchData deviceEmailSoftMatchData = new DeviceEmailSoftMatchData();
                String string11 = parcel.readString();
                if (string11 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                deviceEmailSoftMatchData.matchedDeviceEmail = string11;
                String string12 = parcel.readString();
                if (string12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                deviceEmailSoftMatchData.accountName = string12;
                String string13 = parcel.readString();
                if (string13 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                deviceEmailSoftMatchData.accountFirstName = string13;
                String string14 = parcel.readString();
                if (string14 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                deviceEmailSoftMatchData.profilePicUrl = string14;
                deviceEmailSoftMatchData.designTestGroup = parcel.readInt();
                nameAutofillData = deviceEmailSoftMatchData;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                AccountCandidateContactPoint accountCandidateContactPoint = new AccountCandidateContactPoint();
                accountCandidateContactPoint.f3497id = parcel.readString();
                accountCandidateContactPoint.displayContactInfo = parcel.readString();
                accountCandidateContactPoint.contactType = parcel.readString();
                nameAutofillData = accountCandidateContactPoint;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                AccountCandidateContactPointList accountCandidateContactPointList = new AccountCandidateContactPointList();
                accountCandidateContactPointList.candidateContactPoints = parcel.createTypedArrayList(AccountCandidateContactPoint.CREATOR);
                nameAutofillData = accountCandidateContactPointList;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                phonebookLookupResultContact = new AccountCandidateModel();
                AbstractC44813L6s.A0u(phonebookLookupResultContact);
                phonebookLookupResultContact.f3498id = parcel.readString();
                phonebookLookupResultContact.name = parcel.readString();
                phonebookLookupResultContact.networkName = parcel.readString();
                phonebookLookupResultContact.profilePictureUri = parcel.readString();
                phonebookLookupResultContact.contactPoints = (AccountCandidateContactPointList) C18O.A07(parcel, AccountCandidateContactPointList.class);
                phonebookLookupResultContact.skipInitiateView = Boolean.valueOf(AnonymousClass001.A1P(parcel.readInt(), 1));
                phonebookLookupResultContact.fdrNonce = parcel.readString();
                phonebookLookupResultContact.arSkipResetPasswordGroup = parcel.readString();
                phonebookLookupResultContact.buttonShowIcon = Boolean.valueOf(C18P.A1T(parcel));
                phonebookLookupResultContact.whatsAppFirst = Boolean.valueOf(C18P.A1T(parcel));
                phonebookLookupResultContact.isLowPriForCpl = Boolean.valueOf(C18P.A1T(parcel));
                phonebookLookupResultContact.A07 = C51T.A0L(parcel);
                phonebookLookupResultContact.firstName = parcel.readString();
                phonebookLookupResultContact.loginInArGroup = parcel.readInt();
                phonebookLookupResultContact.inlineCplGroup = parcel.readInt();
                phonebookLookupResultContact.smartAuthGroup = parcel.readInt();
                phonebookLookupResultContact.smartAuthGroupNew = parcel.readInt();
                phonebookLookupResultContact.emailAboveSmsGroup = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.earIdUploadEligible = Boolean.valueOf(C18P.A1T(parcel));
                phonebookLookupResultContact.earOldPasswordEligible = Boolean.valueOf(C18P.A1T(parcel));
                phonebookLookupResultContact.passwordResetNonceLength = parcel.readInt();
                phonebookLookupResultContact.sharedPhoneNonceLength = parcel.readInt();
                phonebookLookupResultContact.cplSmsRetrieverAutoSubmitTestGroup = parcel.readString();
                phonebookLookupResultContact.nonceSendStatus = parcel.readInt();
                phonebookLookupResultContact.xsContentVariant = parcel.readString();
                phonebookLookupResultContact.laraAuthMethod = parcel.readInt();
                phonebookLookupResultContact.sharedPhoneNumber = parcel.readString();
                phonebookLookupResultContact.msgrSsoGroup = parcel.readString();
                phonebookLookupResultContact.showDblCplInterstitial = C51T.A0L(parcel);
                phonebookLookupResultContact.assistiveLoginGroup = parcel.readString();
                phonebookLookupResultContact.flashCallGroup = parcel.readString();
                phonebookLookupResultContact.enableSSOLikeOauth = ECI.A1Z(parcel);
                phonebookLookupResultContact.isPasswordAsIdentifier = C51T.A0L(parcel);
                phonebookLookupResultContact.initiateViewLithoMigration = parcel.readString();
                phonebookLookupResultContact.recoveryAssistiveIdFlow = parcel.readString();
                phonebookLookupResultContact.arCodeEntryLithoMigration = parcel.readString();
                phonebookLookupResultContact.shouldCallLaraEndpoint = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.laraArUpdateMsgrSsoUI = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.laraArUpdateInitiateViewUI = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.laraArEnableRandomRec = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.laraArEnableStrongRec = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.laraArDecision = parcel.readString();
                phonebookLookupResultContact.uidForOAuth = parcel.readString();
                phonebookLookupResultContact.canShowProfilePicAndName = C51T.A0L(parcel);
                phonebookLookupResultContact.enableMsgrSsoArBypassOtherAuthMethods = C51T.A0L(parcel);
                phonebookLookupResultContact.enableAutoConf = C51T.A0L(parcel);
                phonebookLookupResultContact.shouldSkipResetPasswordAfterArBypass = C51T.A0L(parcel);
                phonebookLookupResultContact.shouldShowPNSeparateChoices = C51T.A0L(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                AccountCandidatesSummary accountCandidatesSummary = new AccountCandidatesSummary();
                accountCandidatesSummary.totalCount = parcel.readInt();
                accountCandidatesSummary.isSharedPhoneNoSignal = C51T.A0L(parcel);
                nameAutofillData = accountCandidatesSummary;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                phonebookLookupResultContact = new AccountRecoveryActivationsParams();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A00 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                AccountRecoveryLaraEndpointMethod$Params accountRecoveryLaraEndpointMethod$Params = new AccountRecoveryLaraEndpointMethod$Params();
                accountRecoveryLaraEndpointMethod$Params.A00 = parcel.readString();
                accountRecoveryLaraEndpointMethod$Params.A03 = parcel.readString();
                accountRecoveryLaraEndpointMethod$Params.A01 = parcel.readString();
                accountRecoveryLaraEndpointMethod$Params.A02 = parcel.readString();
                nameAutofillData = accountRecoveryLaraEndpointMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                AccountRecoveryLaraEndpointMethod$Result accountRecoveryLaraEndpointMethod$Result = new AccountRecoveryLaraEndpointMethod$Result();
                accountRecoveryLaraEndpointMethod$Result.mLaraDecision = parcel.readString();
                nameAutofillData = accountRecoveryLaraEndpointMethod$Result;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AccountRecoveryLoginHelpNotifMethodResult accountRecoveryLoginHelpNotifMethodResult = new AccountRecoveryLoginHelpNotifMethodResult();
                accountRecoveryLoginHelpNotifMethodResult.mEligible = C51T.A0L(parcel);
                accountRecoveryLoginHelpNotifMethodResult.mAccountId = parcel.readString();
                accountRecoveryLoginHelpNotifMethodResult.mName = parcel.readString();
                accountRecoveryLoginHelpNotifMethodResult.mProfilePicUri = parcel.readString();
                accountRecoveryLoginHelpNotifMethodResult.mContactpoint = parcel.readString();
                nameAutofillData = accountRecoveryLoginHelpNotifMethodResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                phonebookLookupResultContact = new AccountRecoveryNewEmailsMethod$Params();
                phonebookLookupResultContact.A02 = parcel.readString();
                phonebookLookupResultContact.A00 = parcel.readString();
                phonebookLookupResultContact.A01 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                phonebookLookupResultContact = new AccountRecoveryNewEmailsMethodResult();
                phonebookLookupResultContact.mEarAttemptId = C18O.A0a(parcel);
                phonebookLookupResultContact.mSessionId = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                AccountRecoverySearchAccountMethod$Result accountRecoverySearchAccountMethod$Result = new AccountRecoverySearchAccountMethod$Result();
                accountRecoverySearchAccountMethod$Result.mAccountCandidates = parcel.createTypedArrayList(AccountCandidateModel.CREATOR);
                nameAutofillData = accountRecoverySearchAccountMethod$Result;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                phonebookLookupResultContact = new AccountRecoverySearchAccountMethodParams();
                phonebookLookupResultContact.A0E = parcel.readString();
                phonebookLookupResultContact.A04 = parcel.readString();
                phonebookLookupResultContact.A06 = parcel.readString();
                phonebookLookupResultContact.A07 = parcel.readString();
                phonebookLookupResultContact.A02 = parcel.readString();
                phonebookLookupResultContact.A0A = parcel.readString();
                phonebookLookupResultContact.A0B = parcel.readString();
                phonebookLookupResultContact.A0C = parcel.readString();
                phonebookLookupResultContact.A0I = parcel.createStringArrayList();
                phonebookLookupResultContact.A0D = parcel.readString();
                phonebookLookupResultContact.A0M = C51T.A0L(parcel);
                phonebookLookupResultContact.A0J = C51T.A0L(parcel);
                phonebookLookupResultContact.A0K = C51T.A0L(parcel);
                phonebookLookupResultContact.A08 = parcel.readString();
                phonebookLookupResultContact.A09 = parcel.readString();
                phonebookLookupResultContact.A00 = parcel.readInt();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A0F = parcel.createStringArrayList();
                phonebookLookupResultContact.A0L = C51T.A0L(parcel);
                phonebookLookupResultContact.A0H = parcel.createStringArrayList();
                phonebookLookupResultContact.A0G = parcel.createStringArrayList();
                phonebookLookupResultContact.A03 = parcel.readString();
                phonebookLookupResultContact.A05 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                phonebookLookupResultContact = new AccountRecoverySendConfirmationCodeMethod$Params();
                phonebookLookupResultContact.A08 = parcel.readString();
                phonebookLookupResultContact.A0B = parcel.createStringArrayList();
                phonebookLookupResultContact.A0A = parcel.readString();
                phonebookLookupResultContact.A07 = parcel.readString();
                phonebookLookupResultContact.A01 = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.A03 = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.A09 = parcel.readString();
                phonebookLookupResultContact.A04 = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.A05 = parcel.readString();
                phonebookLookupResultContact.A06 = parcel.readString();
                phonebookLookupResultContact.A02 = AbstractC44811L6q.A0P(parcel);
                phonebookLookupResultContact.A00 = parcel.readInt();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                AccountRecoverySendConfirmationCodeMethod$Result accountRecoverySendConfirmationCodeMethod$Result = new AccountRecoverySendConfirmationCodeMethod$Result();
                accountRecoverySendConfirmationCodeMethod$Result.mSuccess = AbstractC44811L6q.A0P(parcel);
                accountRecoverySendConfirmationCodeMethod$Result.mFlashCallCliFilters = C18O.A0p(parcel, FlashCallCliFilter.class);
                accountRecoverySendConfirmationCodeMethod$Result.mAutoConfVerifiedContactPoint = parcel.readString();
                accountRecoverySendConfirmationCodeMethod$Result.mAutoConfAuthChallenge = parcel.readString();
                accountRecoverySendConfirmationCodeMethod$Result.mAutoConfFlowType = parcel.readString();
                accountRecoverySendConfirmationCodeMethod$Result.mHasOtherSessions = AbstractC44811L6q.A0P(parcel);
                accountRecoverySendConfirmationCodeMethod$Result.mRedesignLogoutViewGroup = parcel.readString();
                accountRecoverySendConfirmationCodeMethod$Result.mAutoConfAuthServerStartMessage = parcel.readString();
                accountRecoverySendConfirmationCodeMethod$Result.mAutoConfMetadata = parcel.readString();
                nameAutofillData = accountRecoverySendConfirmationCodeMethod$Result;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                phonebookLookupResultContact = new AccountRecoveryShortUrlHandlerMethodResult();
                ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                parcel.readTypedList(arrayListA0t5, AccountRecoveryShortUrlHandlerMethodResult.UrlHandlerResult.CREATOR);
                phonebookLookupResultContact.mUrlHandlerResultList = ImmutableList.copyOf((Collection) arrayListA0t5);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                AccountRecoveryShortUrlHandlerMethodResult.UrlHandlerResult urlHandlerResult = new AccountRecoveryShortUrlHandlerMethodResult.UrlHandlerResult();
                urlHandlerResult.mLongUrl = parcel.readString();
                urlHandlerResult.mIsCodeValid = Boolean.valueOf(ECI.A1X(parcel));
                nameAutofillData = urlHandlerResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                phonebookLookupResultContact = new AccountRecoveryValidateCodeMethod$Params();
                phonebookLookupResultContact.A0C = parcel.readString();
                phonebookLookupResultContact.A09 = parcel.readString();
                phonebookLookupResultContact.A0D = parcel.readString();
                phonebookLookupResultContact.A0B = parcel.readString();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A00 = parcel.readString();
                phonebookLookupResultContact.A08 = parcel.readString();
                phonebookLookupResultContact.A0E = parcel.readString();
                phonebookLookupResultContact.A03 = parcel.readString();
                phonebookLookupResultContact.A05 = parcel.readString();
                phonebookLookupResultContact.A0A = parcel.readString();
                phonebookLookupResultContact.A02 = parcel.readString();
                phonebookLookupResultContact.A06 = parcel.readString();
                phonebookLookupResultContact.A04 = parcel.readString();
                phonebookLookupResultContact.A07 = parcel.readString();
                phonebookLookupResultContact.A0F = C51T.A0L(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                AccountRecoveryValidateCodeMethod$Result accountRecoveryValidateCodeMethod$Result = new AccountRecoveryValidateCodeMethod$Result();
                accountRecoveryValidateCodeMethod$Result.mId = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mNonceIsPassword = C51T.A0L(parcel);
                accountRecoveryValidateCodeMethod$Result.mPasswordEducationGroup = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mPasswordResetHintGroup = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mLogoutOtherSessionGroup = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mSpAfterArGroup = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mArContactPoint = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mSkipPasswordResetGroup = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mSmartLockSaveAfterPwResetGroup = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mHasOtherSessions = C51T.A0L(parcel);
                accountRecoveryValidateCodeMethod$Result.mRedesignLogoutView = C51T.A0L(parcel);
                accountRecoveryValidateCodeMethod$Result.mRedesignLogoutViewGroup = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mMsgrGrowthAndroidShowSkipPasswordReset = C51T.A0L(parcel);
                accountRecoveryValidateCodeMethod$Result.mNonceTypeIsCsl = C51T.A0L(parcel);
                accountRecoveryValidateCodeMethod$Result.mAutoConfShouldShowConsent = C51T.A0L(parcel);
                accountRecoveryValidateCodeMethod$Result.mAutoConfRegisterStartMessage = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mAutoConfNonce = parcel.readString();
                accountRecoveryValidateCodeMethod$Result.mAutoConfShouldShowV2Content = C51T.A0L(parcel);
                accountRecoveryValidateCodeMethod$Result.mAutoConfConsentContentType = parcel.readString();
                nameAutofillData = accountRecoveryValidateCodeMethod$Result;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                AccountRecoveryValidateFlashCallMethod$Params accountRecoveryValidateFlashCallMethod$Params = new AccountRecoveryValidateFlashCallMethod$Params();
                accountRecoveryValidateFlashCallMethod$Params.A01 = parcel.readString();
                accountRecoveryValidateFlashCallMethod$Params.A02 = C18O.A0p(parcel, C49448NoS.class);
                accountRecoveryValidateFlashCallMethod$Params.A00 = parcel.readString();
                nameAutofillData = accountRecoveryValidateFlashCallMethod$Params;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                AccountRecoveryValidateFlashCallMethod$Result accountRecoveryValidateFlashCallMethod$Result = new AccountRecoveryValidateFlashCallMethod$Result();
                accountRecoveryValidateFlashCallMethod$Result.mNonce = parcel.readString();
                accountRecoveryValidateFlashCallMethod$Result.mSkipLogoutPwResetGroup = parcel.readString();
                nameAutofillData = accountRecoveryValidateFlashCallMethod$Result;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                phonebookLookupResultContact = new OpenIDConnectAccountRecoveryMethodParams();
                phonebookLookupResultContact.A01 = parcel.readString();
                phonebookLookupResultContact.A02 = parcel.createStringArrayList();
                phonebookLookupResultContact.A03 = parcel.createStringArrayList();
                phonebookLookupResultContact.A00 = NHP.A00(parcel.readString());
                String string15 = parcel.readString();
                if (!string15.equals("GOOGLE")) {
                    throw AnonymousClass001.A0L(string15);
                }
                phonebookLookupResultContact.A04 = C51T.A0L(parcel);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                OpenIDConnectAccountRecoveryMethodResult openIDConnectAccountRecoveryMethodResult = new OpenIDConnectAccountRecoveryMethodResult();
                openIDConnectAccountRecoveryMethodResult.mId = parcel.readString();
                openIDConnectAccountRecoveryMethodResult.mNonce = parcel.readString();
                openIDConnectAccountRecoveryMethodResult.mSmartLockSaveAfterPwResetGroup = parcel.readString();
                openIDConnectAccountRecoveryMethodResult.mHasOtherSessions = C51T.A0L(parcel);
                openIDConnectAccountRecoveryMethodResult.mRedesignLogoutView = C51T.A0L(parcel);
                openIDConnectAccountRecoveryMethodResult.mRedesignLogoutViewGroup = parcel.readString();
                openIDConnectAccountRecoveryMethodResult.mSmartLockSaveCp = parcel.readString();
                openIDConnectAccountRecoveryMethodResult.mOauthSkipPwResetAfterIncorrectCp = C51T.A0L(parcel);
                nameAutofillData = openIDConnectAccountRecoveryMethodResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                FlashCallCliFilter flashCallCliFilter = new FlashCallCliFilter();
                flashCallCliFilter.mCliFilter = parcel.readString();
                flashCallCliFilter.mEncryptedPhoneNumber = parcel.readString();
                nameAutofillData = flashCallCliFilter;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                CheckApprovedMachineMethod$ApprovalStatus checkApprovedMachineMethod$ApprovalStatus = new CheckApprovedMachineMethod$ApprovalStatus();
                checkApprovedMachineMethod$ApprovalStatus.A00 = Boolean.valueOf(AbstractC93754aD.A1V(parcel));
                nameAutofillData = checkApprovedMachineMethod$ApprovalStatus;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                CheckApprovedMachineMethod$Result checkApprovedMachineMethod$Result = new CheckApprovedMachineMethod$Result();
                parcel.readTypedList(checkApprovedMachineMethod$Result.A00, CheckApprovedMachineMethod$ApprovalStatus.CREATOR);
                nameAutofillData = checkApprovedMachineMethod$Result;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                CheckApprovedMachineParams checkApprovedMachineParams = new CheckApprovedMachineParams();
                checkApprovedMachineParams.A00 = parcel.readLong();
                checkApprovedMachineParams.A01 = parcel.readString();
                nameAutofillData = checkApprovedMachineParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                LoginApprovalNotificationData loginApprovalNotificationData = new LoginApprovalNotificationData();
                loginApprovalNotificationData.A05 = parcel.readString();
                loginApprovalNotificationData.A01 = parcel.readString();
                loginApprovalNotificationData.A03 = parcel.readString();
                loginApprovalNotificationData.A02 = parcel.readString();
                loginApprovalNotificationData.A00 = (MHV) parcel.readSerializable();
                loginApprovalNotificationData.A06 = parcel.readString();
                loginApprovalNotificationData.A04 = parcel.readString();
                loginApprovalNotificationData.A07 = parcel.readString();
                nameAutofillData = loginApprovalNotificationData;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                LoginApprovalResendCodeParams loginApprovalResendCodeParams = new LoginApprovalResendCodeParams();
                loginApprovalResendCodeParams.A00 = parcel.readLong();
                loginApprovalResendCodeParams.A01 = parcel.readString();
                nameAutofillData = loginApprovalResendCodeParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                phonebookLookupResultContact = new OTMSContextualEntrypoint();
                AbstractC22353AkE.A1T(phonebookLookupResultContact);
                phonebookLookupResultContact.A00 = EnumC56751SUl.values()[parcel.readInt()];
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                phonebookLookupResultContact = new AddressTypeAheadInput();
                phonebookLookupResultContact.A0A = AnonymousClass001.A1P(parcel.readByte(), 1);
                phonebookLookupResultContact.A07 = parcel.readString();
                phonebookLookupResultContact.A02 = (AddressTypeAheadParams) C18O.A07(parcel, AddressTypeAheadParams.class);
                phonebookLookupResultContact.A01 = (Location) C18O.A07(parcel, Location.class);
                phonebookLookupResultContact.A06 = parcel.readString();
                String string16 = parcel.readString();
                if (string16 == null) {
                    string16 = "STREET_PLACE_TYPEAHEAD";
                }
                phonebookLookupResultContact.A05 = string16;
                String string17 = parcel.readString();
                if (string17 == null) {
                    string17 = "MESSENGER_TRANSPORTATION_ANDROID";
                }
                phonebookLookupResultContact.A04 = string17;
                phonebookLookupResultContact.A03 = AbstractC44813L6s.A0R(parcel);
                phonebookLookupResultContact.A00 = parcel.readInt();
                phonebookLookupResultContact.A09 = AnonymousClass001.A1P(parcel.readByte(), 1);
                phonebookLookupResultContact.A08 = parcel.readByte() == 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                AddressTypeAheadParams addressTypeAheadParams = new AddressTypeAheadParams();
                addressTypeAheadParams.A01 = parcel.readString();
                addressTypeAheadParams.A00 = parcel.readBundle(AddressTypeAheadParams.class.getClassLoader());
                nameAutofillData = addressTypeAheadParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                phonebookLookupResultContact = new PeerDevice();
                if (ECI.A03(parcel, phonebookLookupResultContact) == 0) {
                    phonebookLookupResultContact.A02 = null;
                } else {
                    phonebookLookupResultContact.A02 = AbstractC22359AkK.A0u(parcel, 2);
                }
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A07 = null;
                } else {
                    phonebookLookupResultContact.A07 = parcel.readString();
                }
                phonebookLookupResultContact.A04 = C18O.A0a(parcel);
                phonebookLookupResultContact.A08 = parcel.readString();
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A09 = null;
                } else {
                    phonebookLookupResultContact.A09 = parcel.readString();
                }
                int iA02 = 0;
                phonebookLookupResultContact.A0E = AbstractC93754aD.A1R(parcel.readInt());
                phonebookLookupResultContact.A05 = C18O.A0a(parcel);
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A00 = null;
                } else {
                    phonebookLookupResultContact.A00 = Double.valueOf(parcel.readDouble());
                }
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A0A = null;
                } else {
                    phonebookLookupResultContact.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A01 = null;
                } else {
                    phonebookLookupResultContact.A01 = Double.valueOf(parcel.readDouble());
                }
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A0B = null;
                } else {
                    phonebookLookupResultContact.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A0C = null;
                } else {
                    phonebookLookupResultContact.A0C = parcel.readString();
                }
                phonebookLookupResultContact.A03 = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 4) : null;
                phonebookLookupResultContact.A06 = C18O.A0a(parcel);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i19 = parcel.readInt();
                while (iA02 < i19) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                phonebookLookupResultContact.A0D = Collections.unmodifiableSet(hashSetA0x);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                phonebookLookupResultContact = new SecurityAlert();
                AbstractC22353AkE.A1T(phonebookLookupResultContact);
                phonebookLookupResultContact.A04 = C18O.A0a(parcel);
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A00 = null;
                } else {
                    phonebookLookupResultContact.A00 = AbstractC22359AkK.A0u(parcel, 4);
                }
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A01 = null;
                } else {
                    phonebookLookupResultContact.A01 = AbstractC22359AkK.A0u(parcel, 2);
                }
                phonebookLookupResultContact.A02 = AbstractC93744aC.A0W(parcel);
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A05 = null;
                } else {
                    phonebookLookupResultContact.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    phonebookLookupResultContact.A06 = null;
                } else {
                    phonebookLookupResultContact.A06 = parcel.readString();
                }
                phonebookLookupResultContact.A03 = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 4) : null;
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i20 = parcel.readInt();
                int iA022 = 0;
                while (iA022 < i20) {
                    iA022 = C18O.A02(parcel, hashSetA0x2, iA022);
                }
                phonebookLookupResultContact.A07 = Collections.unmodifiableSet(hashSetA0x2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                C24750yX.A0G(parcel, 0);
                nameAutofillData = new AddressAutofillData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C24750yX.A0G(parcel, 0);
                nameAutofillData = new EmailAutofillData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                nameAutofillData = new NameAutofillData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                C24750yX.A0G(parcel, 0);
                ?? telephoneAutofillData = new TelephoneAutofillData(parcel);
                telephoneAutofillData.A00 = parcel.readString();
                parcelable = telephoneAutofillData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                ?? staticMapView$StaticMapOptions = new StaticMapView$StaticMapOptions(parcel.readString());
                staticMapView$StaticMapOptions.A04 = parcel.readString();
                staticMapView$StaticMapOptions.A0B = parcel.readString();
                staticMapView$StaticMapOptions.A02 = parcel.readString();
                staticMapView$StaticMapOptions.A0A = parcel.readString();
                staticMapView$StaticMapOptions.A03 = parcel.readString();
                staticMapView$StaticMapOptions.A05 = parcel.readString();
                staticMapView$StaticMapOptions.A06 = parcel.readString();
                staticMapView$StaticMapOptions.A07 = parcel.readString();
                staticMapView$StaticMapOptions.A00 = parcel.readFloat();
                staticMapView$StaticMapOptions.A01 = parcel.readFloat();
                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                staticMapView$StaticMapOptions.A0C = arrayListA0t6;
                parcel.readStringList(arrayListA0t6);
                staticMapView$StaticMapOptions.A09 = parcel.readString();
                nameAutofillData = staticMapView$StaticMapOptions;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                phonebookLookupResultContact = new CameraPosition();
                phonebookLookupResultContact.A03 = (LatLng) C18O.A07(parcel, LatLng.class);
                phonebookLookupResultContact.A02 = parcel.readFloat();
                phonebookLookupResultContact.A01 = parcel.readFloat();
                phonebookLookupResultContact.A00 = parcel.readFloat();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                phonebookLookupResultContact = new LatLng();
                phonebookLookupResultContact.A00 = parcel.readDouble();
                phonebookLookupResultContact.A01 = parcel.readDouble();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                phonebookLookupResultContact = new LatLngBounds();
                phonebookLookupResultContact.A00 = (LatLng) C18O.A07(parcel, LatLng.class);
                phonebookLookupResultContact.A01 = (LatLng) C18O.A07(parcel, LatLng.class);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                C24750yX.A0G(parcel, 0);
                ?? feedType = new FeedType();
                Object objA01 = parcel.readInt() == 1 ? NQ3.A01(parcel) : parcel.readValue(C18O.A0Q(feedType));
                if (objA01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                feedType.A01 = objA01;
                Parcelable parcelableA07 = C18O.A07(parcel, FeedType.Name.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                feedType.A00 = (FeedType.Name) parcelableA07;
                String string18 = parcel.readString();
                if (string18 == null) {
                    string18 = C18M.A00(100);
                }
                feedType.A02 = string18;
                parcelable = feedType;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                C24750yX.A0G(parcel, 0);
                FeedType.Name name = new FeedType.Name();
                String string19 = parcel.readString();
                if (string19 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                name.A01 = string19;
                String string20 = parcel.readString();
                if (string20 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (string20.equals("DISK_AND_MEMORY_CACHE")) {
                    num = C0RG.A00;
                } else if (string20.equals("MEMORY_ONLY_CACHE")) {
                    num = C0RG.A01;
                } else {
                    if (!string20.equals("NO_CACHE")) {
                        throw AnonymousClass001.A0L(string20);
                    }
                    num = C0RG.A0C;
                }
                name.A00 = num;
                parcelable = name;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                phonebookLookupResultContact = new PhonebookLookupResultContact();
                phonebookLookupResultContact.name = parcel.readString();
                phonebookLookupResultContact.recordId = parcel.readLong();
                phonebookLookupResultContact.email = parcel.readString();
                phonebookLookupResultContact.phone = parcel.readString();
                phonebookLookupResultContact.userId = parcel.readLong();
                phonebookLookupResultContact.isFriend = AbstractC93754aD.A1V(parcel);
                phonebookLookupResultContact.profilePic = parcel.readString();
                phonebookLookupResultContact.ordinal = parcel.readLong();
                phonebookLookupResultContact.nativeName = parcel.readString();
                phonebookLookupResultContact.mutualFriends = parcel.readInt();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                nameAutofillData = phonebookLookupResultContact;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2812$t) {
            case 0:
                return new MediaBrowserCompat$MediaItem[i];
            case 1:
                return new MediaDescriptionCompat[i];
            case 2:
                return new MediaMetadataCompat[i];
            case 3:
                return new RatingCompat[i];
            case 4:
                return new MediaSessionCompat$QueueItem[i];
            case 5:
                return new MediaSessionCompat$ResultReceiverWrapper[i];
            case 6:
                return new MediaSessionCompat$Token[i];
            case 7:
                return new ParcelableVolumeInfo[i];
            case 8:
                return new PlaybackStateCompat[i];
            case 9:
                return new PlaybackStateCompat.CustomAction[i];
            case 10:
                return new android.support.v4.os.ResultReceiver[i];
            case 11:
                return new AppCompatSpinner$SavedState[i];
            case 12:
                return new DefaultLazyKey[i];
            case 13:
                return new ParcelableSnapshotMutableFloatState[i];
            case 14:
                return new ParcelableSnapshotMutableIntState[i];
            case 15:
                return new ParcelableSnapshotMutableLongState[i];
            case 16:
                return new NestedScrollView.SavedState[i];
            case 17:
                return new DrmInitData[i];
            case 18:
                return new DrmInitData.SchemeData[i];
            case 19:
                return new EditTextPreference.SavedState[i];
            case 20:
                return new ListPreference.SavedState[i];
            case 21:
                return new MultiSelectListPreference.SavedState[i];
            case 22:
                return new Preference.BaseSavedState[i];
            case 23:
                return new PreferenceGroup.SavedState[i];
            case 24:
                return new SeekBarPreference.SavedState[i];
            case 25:
                return new TwoStatePreference.SavedState[i];
            case 26:
                return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i];
            case 27:
                return new StaggeredGridLayoutManager.SavedState[i];
            case 28:
                return new ParcelImpl[i];
            case 29:
                return new ParcelableConstraints[i];
            case 30:
                return new ParcelableData[i];
            case 31:
                return new ParcelableForegroundRequestInfo[i];
            case 32:
                return new ParcelableInterruptRequest[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new ParcelableRemoteWorkRequest[i];
            case 34:
                return new ParcelableResult[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ParcelableRuntimeExtras[i];
            case 36:
                return new ParcelableUpdateRequest[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new ParcelableWorkContinuationImpl[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new ParcelableWorkInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new ParcelableWorkInfos[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new ParcelableWorkQuery[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new ParcelableWorkRequest[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new ParcelableWorkRequests[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new ParcelableWorkerParameters[i];
            case 44:
                return new LottieAnimationView.SavedState[i];
            case 45:
                return new StickyHeadersLinearLayoutManager.SavedState[i];
            case 46:
                return new OneTimeCodeDevice[i];
            case 47:
                return new QuickExperimentLoggingParams[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new SyncMultiQuickExperimentParams[i];
            case 49:
                return new SyncMultiQuickExperimentUserInfoResult[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new SyncQuickExperimentUserInfoResult[i];
            case 51:
                return new ContactPointSuggestion[i];
            case 52:
                return new ContactPointSuggestions[i];
            case 53:
                return new PasswordEncryptionKeyFetchMethod$Params[i];
            case 54:
                return new PasswordEncryptionKeyFetchResult[i];
            case 55:
                return new DeviceEmailSoftMatchData[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new AccountCandidateContactPoint[i];
            case 57:
                return new AccountCandidateContactPointList[i];
            case 58:
                return new AccountCandidateModel[i];
            case 59:
                return new AccountCandidatesSummary[i];
            case 60:
                return new AccountRecoveryActivationsParams[i];
            case 61:
                return new AccountRecoveryLaraEndpointMethod$Params[i];
            case 62:
                return new AccountRecoveryLaraEndpointMethod$Result[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new AccountRecoveryLoginHelpNotifMethodResult[i];
            case 64:
                return new AccountRecoveryNewEmailsMethod$Params[i];
            case 65:
                return new AccountRecoveryNewEmailsMethodResult[i];
            case 66:
                return new AccountRecoverySearchAccountMethod$Result[i];
            case 67:
                return new AccountRecoverySearchAccountMethodParams[i];
            case 68:
                return new AccountRecoverySendConfirmationCodeMethod$Params[i];
            case 69:
                return new AccountRecoverySendConfirmationCodeMethod$Result[i];
            case 70:
                return new AccountRecoveryShortUrlHandlerMethodResult[i];
            case 71:
                return new AccountRecoveryShortUrlHandlerMethodResult.UrlHandlerResult[i];
            case 72:
                return new AccountRecoveryValidateCodeMethod$Params[i];
            case 73:
                return new AccountRecoveryValidateCodeMethod$Result[i];
            case 74:
                return new AccountRecoveryValidateFlashCallMethod$Params[i];
            case 75:
                return new AccountRecoveryValidateFlashCallMethod$Result[i];
            case 76:
                return new OpenIDConnectAccountRecoveryMethodParams[i];
            case 77:
                return new OpenIDConnectAccountRecoveryMethodResult[i];
            case 78:
                return new FlashCallCliFilter[i];
            case 79:
                return new CheckApprovedMachineMethod$ApprovalStatus[i];
            case 80:
                return new CheckApprovedMachineMethod$Result[i];
            case 81:
                return new CheckApprovedMachineParams[i];
            case 82:
                return new LoginApprovalNotificationData[i];
            case 83:
                return new LoginApprovalResendCodeParams[i];
            case 84:
                return new OTMSContextualEntrypoint[i];
            case 85:
                return new AddressTypeAheadInput[i];
            case 86:
                return new AddressTypeAheadParams[i];
            case 87:
                return new PeerDevice[i];
            case 88:
                return new SecurityAlert[i];
            case 89:
                return new AddressAutofillData[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new EmailAutofillData[i];
            case 91:
                return new NameAutofillData[i];
            case 92:
                return new TelephoneAutofillData[i];
            case 93:
                return new StaticMapView$StaticMapOptions[i];
            case 94:
                return new CameraPosition[i];
            case 95:
                return new LatLng[i];
            case 96:
                return new LatLngBounds[i];
            case 97:
                return new FeedType[i];
            case 98:
                return new FeedType.Name[i];
            case 99:
                return new PhonebookLookupResultContact[i];
            default:
                return C18N.A1Z();
        }
    }
}
