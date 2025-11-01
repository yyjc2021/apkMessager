package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.facebook.api.growth.contactimporter.UsersInviteResult;
import com.facebook.api.growth.contactimporter.UsersInviteResults;
import com.facebook.api.negativefeedback.NegativeFeedbackActionMethod$Params;
import com.facebook.api.reportableentity.NegativeFeedbackActionOnReportableEntityMethod$Params;
import com.facebook.audience.model.interfaces.DirectShareAudience;
import com.facebook.audience.model.interfaces.FanWallStoryData;
import com.facebook.audience.model.interfaces.GroupStoryData;
import com.facebook.audience.model.interfaces.MomentsStoryData;
import com.facebook.audience.model.interfaces.SharesheetPageStoryData;
import com.facebook.audience.model.interfaces.StoryDestinationConfiguration;
import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.component.ReauthResult;
import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.BrowserToNativeSSOCredentials;
import com.facebook.auth.credentials.CBLFacebookCredentials;
import com.facebook.auth.credentials.CloudBasedLoginCredentials;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.auth.credentials.DBLLocalAuthCredentials;
import com.facebook.auth.credentials.DeviceBasedLoginCredentials;
import com.facebook.auth.credentials.FacebookAccountCredentials;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.credentials.NonceCredentials;
import com.facebook.auth.credentials.OpenIDLoginCredentials;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.credentials.PreviouslyAuthenticatedNonceFacebookCredentials;
import com.facebook.auth.credentials.RoomGuestCredentials;
import com.facebook.auth.credentials.TwoFactorCredentials;
import com.facebook.auth.credentials.WorkUserSwitchCredentials;
import com.facebook.auth.login.p006ui.AuthFragmentConfig;
import com.facebook.auth.login.p006ui.LoginErrorData;
import com.facebook.auth.protocol.AuthCredentialCheckResult;
import com.facebook.auth.protocol.AuthExpireWorkSessionResult;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.protocol.CreateMessengerAccountCredentials;
import com.facebook.auth.protocol.FacebookAccountInfoResult;
import com.facebook.auth.protocol.GetLoggedInUserGraphQLResult;
import com.facebook.auth.protocol.InstagramPasswordCredentials;
import com.facebook.auth.protocol.InstagramPasswordUserInfo;
import com.facebook.auth.protocol.InstagramSSOUserInfo;
import com.facebook.auth.protocol.InstagramUserInfo;
import com.facebook.auth.protocol.LinkedFbUserFromIgSessionInfo;
import com.facebook.auth.protocol.MsgrDeviceSharingFilterResult;
import com.facebook.auth.protocol.SuggestedFacebookAccountInfo;
import com.facebook.auth.protocol.UserTypeResult;
import com.facebook.auth.protocol.WorkCommunityPeekResult;
import com.facebook.auth.protocol.messengeraccountlogin.ConfirmedMessengerCredentials;
import com.facebook.auth.protocol.messengeronlyaccountlogin.ConfirmedMessengerOnlyUserCredentials;
import com.facebook.authenticity.idv.upload.AuthenticitySubmissionStatusesMethodResult;
import com.facebook.authenticity.idv.upload.AuthenticityUploadsMethod$Params;
import com.facebook.authenticity.idv.upload.AuthenticityUploadsMethodResult;
import com.facebook.avatar.autogen.download.MsgrModelDownloader;
import com.facebook.avatar.autogen.flow.AESelfieCaptureConfig;
import com.facebook.base.fragment.NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry;
import com.facebook.bitmaps.Dimension;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.browser.iabcontext.IABIconConfig;
import com.facebook.browser.iabcontext.IABUIConfig;
import com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel;
import com.facebook.browser.lite.extensions.autofill.model.AutofillSettings;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browser.lite.ipc.PrefetchCacheEntry;
import com.facebook.browserextensions.ipc.MailingAddressInfo;
import com.facebook.browserextensions.ipc.UserCredentialInfo;
import com.facebook.browsertonativesso.BrowserToNativeSSOTokens;
import com.facebook.bugreporter.ConstBugReporterConfig;
import com.facebook.bugreporter.activity.categorylist.CategoryInfo;
import com.facebook.bugreporter.activity.chooser.ChooserOption;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.bugreporter.core.model.BugReportExtraData;
import com.facebook.bugreporter.core.model.BugReportExtraDataInternal;
import com.facebook.businessextension.core.BusinessExtensionParameters;
import com.facebook.businessextension.jscalls.InitJSBridgeCallData;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCallData;
import com.facebook.businessextension.jscalls.SaveAutofillDataJSBridgeCallData;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestEffect;
import com.facebook.cameracore.ardelivery.model.SparkVisionCapability;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.detection.BlurDetectionFilter;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.detection.DefectDetectionFilter;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TypedParameterMap;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.ColorFilter;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.ExternalRenderFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterGroup;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.transition.ValueMapTransitionFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.CameraConfig;
import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.DeviceConfig;
import com.facebook.camerarollprocessor.model.ContextualFeatureConcept;
import com.facebook.camerarollprocessor.model.Dof;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fblibraries.fblogin.InstagramSSOSessionInfo;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.openidconnect.model.OpenIDCredential;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.user.model.User;
import com.facebook.workshared.auth.community.WorkCommunity;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Failed;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Skipped;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L85 implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2650$t;

    public L85(int i) {
        this.f2650$t = i;
    }

    public static L85 A00(int i) {
        return new L85(i);
    }

    public static Integer A01(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return AbstractC110395Fj.A00(parcel.readString());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1094:0x1439 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r14v100 */
    /* JADX WARN: Type inference failed for: r14v101 */
    /* JADX WARN: Type inference failed for: r14v102 */
    /* JADX WARN: Type inference failed for: r14v103 */
    /* JADX WARN: Type inference failed for: r14v104 */
    /* JADX WARN: Type inference failed for: r14v105 */
    /* JADX WARN: Type inference failed for: r14v106 */
    /* JADX WARN: Type inference failed for: r14v107 */
    /* JADX WARN: Type inference failed for: r14v108 */
    /* JADX WARN: Type inference failed for: r14v109 */
    /* JADX WARN: Type inference failed for: r14v110 */
    /* JADX WARN: Type inference failed for: r14v111 */
    /* JADX WARN: Type inference failed for: r14v112 */
    /* JADX WARN: Type inference failed for: r14v113 */
    /* JADX WARN: Type inference failed for: r14v114 */
    /* JADX WARN: Type inference failed for: r14v115 */
    /* JADX WARN: Type inference failed for: r14v116 */
    /* JADX WARN: Type inference failed for: r14v117 */
    /* JADX WARN: Type inference failed for: r14v118 */
    /* JADX WARN: Type inference failed for: r14v119 */
    /* JADX WARN: Type inference failed for: r14v120 */
    /* JADX WARN: Type inference failed for: r14v121 */
    /* JADX WARN: Type inference failed for: r14v122 */
    /* JADX WARN: Type inference failed for: r14v123 */
    /* JADX WARN: Type inference failed for: r14v124 */
    /* JADX WARN: Type inference failed for: r14v125 */
    /* JADX WARN: Type inference failed for: r14v126 */
    /* JADX WARN: Type inference failed for: r14v127 */
    /* JADX WARN: Type inference failed for: r14v128 */
    /* JADX WARN: Type inference failed for: r14v129 */
    /* JADX WARN: Type inference failed for: r14v130 */
    /* JADX WARN: Type inference failed for: r14v131 */
    /* JADX WARN: Type inference failed for: r14v132 */
    /* JADX WARN: Type inference failed for: r14v133 */
    /* JADX WARN: Type inference failed for: r14v134 */
    /* JADX WARN: Type inference failed for: r14v135 */
    /* JADX WARN: Type inference failed for: r14v136 */
    /* JADX WARN: Type inference failed for: r14v137 */
    /* JADX WARN: Type inference failed for: r14v138 */
    /* JADX WARN: Type inference failed for: r14v139 */
    /* JADX WARN: Type inference failed for: r14v140 */
    /* JADX WARN: Type inference failed for: r14v141 */
    /* JADX WARN: Type inference failed for: r14v142 */
    /* JADX WARN: Type inference failed for: r14v143 */
    /* JADX WARN: Type inference failed for: r14v144 */
    /* JADX WARN: Type inference failed for: r14v145 */
    /* JADX WARN: Type inference failed for: r14v146 */
    /* JADX WARN: Type inference failed for: r14v147 */
    /* JADX WARN: Type inference failed for: r14v148 */
    /* JADX WARN: Type inference failed for: r14v149 */
    /* JADX WARN: Type inference failed for: r14v150 */
    /* JADX WARN: Type inference failed for: r14v17, types: [com.facebook.auth.credentials.PasswordCredentials] */
    /* JADX WARN: Type inference failed for: r14v19, types: [com.facebook.auth.credentials.PasswordCredentials, com.facebook.auth.credentials.TwoFactorCredentials] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22, types: [com.facebook.auth.login.ui.LoginErrorData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v30, types: [com.facebook.auth.protocol.InstagramPasswordCredentials, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v33, types: [com.facebook.auth.protocol.InstagramUserInfo] */
    /* JADX WARN: Type inference failed for: r14v42, types: [com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall] */
    /* JADX WARN: Type inference failed for: r14v43, types: [com.facebook.browser.lite.ipc.PrefetchCacheEntry, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v54, types: [com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling] */
    /* JADX WARN: Type inference failed for: r14v55, types: [com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset] */
    /* JADX WARN: Type inference failed for: r14v56, types: [com.facebook.cameracore.ardelivery.model.ARRequestAsset] */
    /* JADX WARN: Type inference failed for: r14v58, types: [com.facebook.cameracore.ardelivery.model.SparkVisionCapability, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v65 */
    /* JADX WARN: Type inference failed for: r14v69, types: [com.facebook.browser.lite.bridge.BrowserLiteJSBridgeProxy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v75, types: [com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel] */
    /* JADX WARN: Type inference failed for: r14v83, types: [com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain] */
    /* JADX WARN: Type inference failed for: r14v84 */
    /* JADX WARN: Type inference failed for: r14v86 */
    /* JADX WARN: Type inference failed for: r14v9, types: [com.facebook.auth.component.ReauthResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v90, types: [com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams] */
    /* JADX WARN: Type inference failed for: r14v91 */
    /* JADX WARN: Type inference failed for: r14v92 */
    /* JADX WARN: Type inference failed for: r14v93 */
    /* JADX WARN: Type inference failed for: r14v94 */
    /* JADX WARN: Type inference failed for: r14v95 */
    /* JADX WARN: Type inference failed for: r14v96 */
    /* JADX WARN: Type inference failed for: r14v97 */
    /* JADX WARN: Type inference failed for: r14v98 */
    /* JADX WARN: Type inference failed for: r14v99 */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) throws IllegalAccessException, IllegalArgumentException {
        Object reauthResult;
        Parcelable parcelable;
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        Parcelable.Creator creator3;
        Parcelable.Creator creator4;
        Parcelable mSGBloksBottomSheetBehavior;
        switch (this.f2650$t) {
            case 0:
                UsersInviteResult usersInviteResult = new UsersInviteResult();
                usersInviteResult.email = parcel.readString();
                usersInviteResult.inviteStatus = parcel.readString();
                usersInviteResult.normalizedId = parcel.readString();
                usersInviteResult.userId = parcel.readLong();
                reauthResult = usersInviteResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return reauthResult;
            case 1:
                UsersInviteResults usersInviteResults = new UsersInviteResults();
                ArrayList<UsersInviteResult> arrayListCreateTypedArrayList = parcel.createTypedArrayList(UsersInviteResult.CREATOR);
                if (arrayListCreateTypedArrayList == null) {
                    arrayListCreateTypedArrayList = AnonymousClass001.A0t();
                }
                usersInviteResults.result = arrayListCreateTypedArrayList;
                reauthResult = usersInviteResults;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                C24750yX.A0G(parcel, 0);
                NegativeFeedbackActionMethod$Params negativeFeedbackActionMethod$Params = new NegativeFeedbackActionMethod$Params();
                String string = parcel.readString();
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                negativeFeedbackActionMethod$Params.A00 = string;
                mSGBloksBottomSheetBehavior = negativeFeedbackActionMethod$Params;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                NegativeFeedbackActionOnReportableEntityMethod$Params negativeFeedbackActionOnReportableEntityMethod$Params = new NegativeFeedbackActionOnReportableEntityMethod$Params();
                String string2 = parcel.readString();
                if (string2 == null) {
                    throw AnonymousClass001.A0O();
                }
                negativeFeedbackActionOnReportableEntityMethod$Params.A00 = (SXZ) EnumHelper.A00(string2, SXZ.A0N);
                negativeFeedbackActionOnReportableEntityMethod$Params.A02 = parcel.readString();
                negativeFeedbackActionOnReportableEntityMethod$Params.A01 = parcel.readString();
                negativeFeedbackActionOnReportableEntityMethod$Params.A03 = AbstractC44815L6u.A1U(parcel);
                mSGBloksBottomSheetBehavior = negativeFeedbackActionOnReportableEntityMethod$Params;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                DirectShareAudience directShareAudience = new DirectShareAudience();
                ClassLoader classLoaderA0Q = C18O.A0Q(directShareAudience);
                if (parcel.readInt() == 0) {
                    directShareAudience.A00 = null;
                } else {
                    directShareAudience.A00 = (FanWallStoryData) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    directShareAudience.A01 = null;
                } else {
                    directShareAudience.A01 = (GroupStoryData) parcel.readParcelable(classLoaderA0Q);
                }
                if (parcel.readInt() == 0) {
                    directShareAudience.A02 = null;
                } else {
                    directShareAudience.A02 = (MomentsStoryData) parcel.readParcelable(classLoaderA0Q);
                }
                directShareAudience.A03 = parcel.readInt() != 0 ? (SharesheetPageStoryData) parcel.readParcelable(classLoaderA0Q) : null;
                directShareAudience.A05 = ECI.A1X(parcel);
                directShareAudience.A04 = parcel.readString();
                reauthResult = directShareAudience;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                FanWallStoryData fanWallStoryData = new FanWallStoryData();
                fanWallStoryData.A00 = ECI.A0x(parcel, fanWallStoryData);
                reauthResult = fanWallStoryData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                GroupStoryData groupStoryData = new GroupStoryData();
                groupStoryData.A00 = ECI.A0x(parcel, groupStoryData);
                reauthResult = groupStoryData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                MomentsStoryData momentsStoryData = new MomentsStoryData();
                momentsStoryData.A00 = ECI.A0x(parcel, momentsStoryData);
                reauthResult = momentsStoryData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                SharesheetPageStoryData sharesheetPageStoryData = new SharesheetPageStoryData();
                sharesheetPageStoryData.A00 = ECI.A03(parcel, sharesheetPageStoryData) != 0 ? parcel.readString() : null;
                sharesheetPageStoryData.A01 = parcel.readString();
                sharesheetPageStoryData.A02 = parcel.readString();
                sharesheetPageStoryData.A03 = C18P.A0j(parcel);
                reauthResult = sharesheetPageStoryData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                StoryDestinationConfiguration storyDestinationConfiguration = new StoryDestinationConfiguration();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(storyDestinationConfiguration);
                if (parcel.readInt() == 0) {
                    storyDestinationConfiguration.A00 = null;
                } else {
                    storyDestinationConfiguration.A00 = (FanWallStoryData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    storyDestinationConfiguration.A01 = null;
                } else {
                    storyDestinationConfiguration.A01 = (GroupStoryData) parcel.readParcelable(classLoaderA0Q2);
                }
                if (parcel.readInt() == 0) {
                    storyDestinationConfiguration.A02 = null;
                } else {
                    storyDestinationConfiguration.A02 = (MomentsStoryData) parcel.readParcelable(classLoaderA0Q2);
                }
                storyDestinationConfiguration.A03 = parcel.readInt() != 0 ? (SharesheetPageStoryData) parcel.readParcelable(classLoaderA0Q2) : null;
                storyDestinationConfiguration.A04 = AnonymousClass001.A1P(parcel.readInt(), 1);
                storyDestinationConfiguration.A05 = C18P.A1T(parcel);
                storyDestinationConfiguration.A06 = ECI.A1Z(parcel);
                reauthResult = storyDestinationConfiguration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = new AccountSwitchingAuthenticationResult();
                accountSwitchingAuthenticationResult.A01 = parcel.readString();
                accountSwitchingAuthenticationResult.A02 = parcel.readString();
                accountSwitchingAuthenticationResult.A00 = (AuthenticationResult) C18O.A07(parcel, AuthenticationResult.class);
                reauthResult = accountSwitchingAuthenticationResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                reauthResult = new ReauthResult();
                reauthResult.A02 = parcel.readString();
                reauthResult.A00 = parcel.readLong();
                reauthResult.A01 = parcel.readLong();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                BrowserToNativeSSOCredentials browserToNativeSSOCredentials = new BrowserToNativeSSOCredentials();
                browserToNativeSSOCredentials.A02 = parcel.readString();
                browserToNativeSSOCredentials.A01 = parcel.readString();
                browserToNativeSSOCredentials.A00 = (EnumC46586MGt) parcel.readSerializable();
                reauthResult = browserToNativeSSOCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                String string3 = parcel.readString();
                int i = parcel.readInt();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zA0L = C51T.A0L(parcel);
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                boolean zA0L2 = C51T.A0L(parcel);
                CBLFacebookCredentials cBLFacebookCredentials = new CBLFacebookCredentials();
                cBLFacebookCredentials.mUserId = string3;
                cBLFacebookCredentials.mTime = i;
                cBLFacebookCredentials.mName = string4;
                cBLFacebookCredentials.mFullName = string5;
                cBLFacebookCredentials.mUsername = string6;
                cBLFacebookCredentials.mPicUrl = string7;
                cBLFacebookCredentials.mNonce = string8;
                cBLFacebookCredentials.mIsPinSet = Boolean.valueOf(zA0L);
                cBLFacebookCredentials.mAlternativeAccessToken = string9;
                cBLFacebookCredentials.mLopNonce = string10;
                cBLFacebookCredentials.mIsPrimaryTestUser = Boolean.valueOf(zA0L2);
                parcelable = cBLFacebookCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = parcelable;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                CloudBasedLoginCredentials cloudBasedLoginCredentials = new CloudBasedLoginCredentials();
                cloudBasedLoginCredentials.A01 = parcel.readString();
                cloudBasedLoginCredentials.A02 = parcel.readString();
                cloudBasedLoginCredentials.A00 = (EnumC46587MGu) parcel.readSerializable();
                reauthResult = cloudBasedLoginCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                String string11 = parcel.readString();
                int i2 = parcel.readInt();
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                boolean zA0L3 = C51T.A0L(parcel);
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                boolean zA0L4 = C51T.A0L(parcel);
                DBLFacebookCredentials dBLFacebookCredentials = new DBLFacebookCredentials();
                dBLFacebookCredentials.mUserId = string11;
                dBLFacebookCredentials.mTime = i2;
                dBLFacebookCredentials.mName = string12;
                dBLFacebookCredentials.mFullName = string13;
                dBLFacebookCredentials.mUsername = string14;
                dBLFacebookCredentials.mPicUrl = string15;
                dBLFacebookCredentials.mNonce = string16;
                dBLFacebookCredentials.mIsPinSet = Boolean.valueOf(zA0L3);
                dBLFacebookCredentials.mAlternativeAccessToken = string17;
                dBLFacebookCredentials.mLopNonce = string18;
                dBLFacebookCredentials.mIsPrimaryTestUser = Boolean.valueOf(zA0L4);
                parcelable = dBLFacebookCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = parcelable;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                String string24 = parcel.readString();
                String string25 = parcel.readString();
                int i3 = parcel.readInt();
                String string26 = parcel.readString();
                DBLLocalAuthCredentials dBLLocalAuthCredentials = new DBLLocalAuthCredentials();
                dBLLocalAuthCredentials.uid = string19;
                dBLLocalAuthCredentials.accessToken = string20;
                dBLLocalAuthCredentials.sessionCookieString = string21;
                dBLLocalAuthCredentials.secret = string22;
                dBLLocalAuthCredentials.sessionKey = string23;
                dBLLocalAuthCredentials.username = string24;
                dBLLocalAuthCredentials.machineId = string25;
                dBLLocalAuthCredentials.confirmationStatus = i3;
                dBLLocalAuthCredentials.analyticsClaim = string26;
                parcelable = dBLLocalAuthCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = parcelable;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                DeviceBasedLoginCredentials deviceBasedLoginCredentials = new DeviceBasedLoginCredentials();
                deviceBasedLoginCredentials.A01 = parcel.readString();
                deviceBasedLoginCredentials.A02 = parcel.readString();
                deviceBasedLoginCredentials.A03 = parcel.readString();
                deviceBasedLoginCredentials.A00 = (EnumC46588MGv) parcel.readSerializable();
                reauthResult = deviceBasedLoginCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                FacebookAccountCredentials facebookAccountCredentials = new FacebookAccountCredentials();
                facebookAccountCredentials.A02 = parcel.readString();
                facebookAccountCredentials.A00 = parcel.readString();
                facebookAccountCredentials.A01 = parcel.readString();
                reauthResult = facebookAccountCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                FacebookCredentials facebookCredentials = new FacebookCredentials();
                facebookCredentials.A07 = parcel.readString();
                facebookCredentials.A06 = parcel.readString();
                facebookCredentials.A00 = parcel.readString();
                facebookCredentials.A01 = parcel.readString();
                facebookCredentials.A03 = parcel.readString();
                facebookCredentials.A05 = parcel.readString();
                facebookCredentials.A04 = parcel.readString();
                facebookCredentials.A08 = parcel.readString();
                facebookCredentials.A02 = parcel.readString();
                facebookCredentials.A09 = ECI.A1X(parcel);
                reauthResult = facebookCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                NonceCredentials nonceCredentials = new NonceCredentials();
                nonceCredentials.A04 = parcel.readString();
                nonceCredentials.A06 = parcel.readString();
                nonceCredentials.A07 = parcel.readString();
                nonceCredentials.A00 = (EnumC46591MGz) parcel.readSerializable();
                nonceCredentials.A01 = parcel.readString();
                nonceCredentials.A02 = parcel.readString();
                nonceCredentials.A09 = parcel.readString();
                nonceCredentials.A05 = parcel.readString();
                nonceCredentials.A08 = parcel.readString();
                nonceCredentials.A03 = parcel.readString();
                reauthResult = nonceCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                OpenIDLoginCredentials openIDLoginCredentials = new OpenIDLoginCredentials();
                openIDLoginCredentials.A02 = parcel.readString();
                openIDLoginCredentials.A01 = (OpenIDCredential) C18O.A07(parcel, OpenIDCredential.class);
                openIDLoginCredentials.A00 = (MGw) parcel.readSerializable();
                reauthResult = openIDLoginCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                reauthResult = new PasswordCredentials(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                String string27 = parcel.readString();
                String string28 = parcel.readString();
                int i4 = parcel.readInt();
                PreviouslyAuthenticatedNonceFacebookCredentials previouslyAuthenticatedNonceFacebookCredentials = new PreviouslyAuthenticatedNonceFacebookCredentials();
                previouslyAuthenticatedNonceFacebookCredentials.mNonce = string27;
                previouslyAuthenticatedNonceFacebookCredentials.mUserId = string28;
                previouslyAuthenticatedNonceFacebookCredentials.mTime = i4;
                mSGBloksBottomSheetBehavior = previouslyAuthenticatedNonceFacebookCredentials;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                RoomGuestCredentials roomGuestCredentials = new RoomGuestCredentials(parcel);
                roomGuestCredentials.A01 = parcel.readString();
                roomGuestCredentials.A00 = parcel.readString();
                reauthResult = roomGuestCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                reauthResult = new TwoFactorCredentials(parcel);
                reauthResult.A02 = parcel.readString();
                reauthResult.A01 = parcel.readString();
                reauthResult.A00 = parcel.readString();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                WorkUserSwitchCredentials workUserSwitchCredentials = new WorkUserSwitchCredentials();
                workUserSwitchCredentials.A02 = parcel.readString();
                workUserSwitchCredentials.A01 = parcel.readString();
                workUserSwitchCredentials.A00 = parcel.readString();
                reauthResult = workUserSwitchCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                reauthResult = 0;
                try {
                    AuthFragmentConfig authFragmentConfig = new AuthFragmentConfig();
                    authFragmentConfig.A01 = Class.forName(parcel.readString());
                    authFragmentConfig.A00 = (Bundle) parcel.readParcelable(null);
                    parcelable = authFragmentConfig;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    mSGBloksBottomSheetBehavior = parcelable;
                    reauthResult = mSGBloksBottomSheetBehavior;
                } catch (ClassNotFoundException unused) {
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                reauthResult = new LoginErrorData();
                reauthResult.A00 = parcel.readLong();
                reauthResult.A02 = parcel.readString();
                reauthResult.A06 = parcel.readString();
                reauthResult.A05 = parcel.readString();
                reauthResult.A04 = parcel.readString();
                reauthResult.A09 = C51T.A0L(parcel);
                reauthResult.A08 = C51T.A0L(parcel);
                reauthResult.A0A = C51T.A0L(parcel);
                reauthResult.A07 = parcel.readString();
                reauthResult.A03 = parcel.readString();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                AuthCredentialCheckResult authCredentialCheckResult = new AuthCredentialCheckResult();
                authCredentialCheckResult.A03 = AnonymousClass001.A1P(parcel.readByte(), 1);
                authCredentialCheckResult.A05 = AnonymousClass001.A1P(parcel.readByte(), 1);
                authCredentialCheckResult.A04 = parcel.readByte() == 1;
                authCredentialCheckResult.A01 = parcel.readString();
                authCredentialCheckResult.A02 = parcel.readString();
                authCredentialCheckResult.A00 = parcel.readString();
                reauthResult = authCredentialCheckResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                AuthExpireWorkSessionResult authExpireWorkSessionResult = new AuthExpireWorkSessionResult();
                authExpireWorkSessionResult.A01 = AbstractC93754aD.A1R(parcel.readByte());
                authExpireWorkSessionResult.A00 = parcel.readString();
                reauthResult = authExpireWorkSessionResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                AuthIdentifyUserResult authIdentifyUserResult = new AuthIdentifyUserResult();
                authIdentifyUserResult.A05 = AnonymousClass001.A1P(parcel.readByte(), 1);
                authIdentifyUserResult.A04 = parcel.readByte() == 1;
                authIdentifyUserResult.A00 = parcel.readString();
                authIdentifyUserResult.A02 = parcel.readString();
                authIdentifyUserResult.A01 = parcel.readString();
                authIdentifyUserResult.A03 = parcel.readString();
                reauthResult = authIdentifyUserResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                AuthenticationResultImpl authenticationResultImpl = new AuthenticationResultImpl();
                authenticationResultImpl.A05 = parcel.readString();
                authenticationResultImpl.A00 = (FacebookCredentials) C18O.A07(parcel, FacebookCredentials.class);
                authenticationResultImpl.A04 = parcel.readString();
                authenticationResultImpl.A03 = parcel.readString();
                authenticationResultImpl.A01 = TriState.fromDbValue(parcel.readInt());
                authenticationResultImpl.A06 = parcel.readString();
                authenticationResultImpl.A07 = parcel.readString();
                authenticationResultImpl.A02 = AbstractC93744aC.A0W(parcel);
                reauthResult = authenticationResultImpl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CreateMessengerAccountCredentials createMessengerAccountCredentials = new CreateMessengerAccountCredentials();
                createMessengerAccountCredentials.A02 = parcel.readString();
                createMessengerAccountCredentials.A00 = parcel.readString();
                createMessengerAccountCredentials.A01 = parcel.readString();
                reauthResult = createMessengerAccountCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                FacebookAccountInfoResult facebookAccountInfoResult = new FacebookAccountInfoResult();
                facebookAccountInfoResult.A02 = parcel.readString();
                facebookAccountInfoResult.A00 = parcel.readString();
                facebookAccountInfoResult.A01 = parcel.readString();
                reauthResult = facebookAccountInfoResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                GetLoggedInUserGraphQLResult getLoggedInUserGraphQLResult = new GetLoggedInUserGraphQLResult(parcel);
                getLoggedInUserGraphQLResult.A00 = (User) C18O.A07(parcel, User.class);
                reauthResult = getLoggedInUserGraphQLResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                reauthResult = new InstagramPasswordCredentials();
                reauthResult.A00 = parcel.readString();
                reauthResult.A01 = parcel.readString();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InstagramPasswordUserInfo instagramPasswordUserInfo = new InstagramPasswordUserInfo(parcel);
                instagramPasswordUserInfo.A00 = (InstagramPasswordCredentials) C18O.A07(parcel, InstagramPasswordCredentials.class);
                reauthResult = instagramPasswordUserInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                InstagramSSOUserInfo instagramSSOUserInfo = new InstagramSSOUserInfo(parcel);
                instagramSSOUserInfo.A00 = (InstagramSSOSessionInfo) C18O.A07(parcel, InstagramSSOSessionInfo.class);
                reauthResult = instagramSSOUserInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                reauthResult = new InstagramUserInfo(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                LinkedFbUserFromIgSessionInfo linkedFbUserFromIgSessionInfo = new LinkedFbUserFromIgSessionInfo();
                String string29 = parcel.readString();
                Preconditions.checkNotNull(string29);
                linkedFbUserFromIgSessionInfo.A02 = string29;
                String string30 = parcel.readString();
                Preconditions.checkNotNull(string30);
                linkedFbUserFromIgSessionInfo.A03 = string30;
                linkedFbUserFromIgSessionInfo.A07 = AnonymousClass001.A1P(parcel.readByte(), 1);
                linkedFbUserFromIgSessionInfo.A06 = parcel.readByte() == 1;
                linkedFbUserFromIgSessionInfo.A05 = parcel.readString();
                linkedFbUserFromIgSessionInfo.A00 = parcel.readInt();
                linkedFbUserFromIgSessionInfo.A01 = parcel.readString();
                linkedFbUserFromIgSessionInfo.A04 = parcel.readString();
                reauthResult = linkedFbUserFromIgSessionInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                MsgrDeviceSharingFilterResult msgrDeviceSharingFilterResult = new MsgrDeviceSharingFilterResult();
                msgrDeviceSharingFilterResult.A00 = AbstractC93754aD.A1R(parcel.readByte());
                reauthResult = msgrDeviceSharingFilterResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                int i5 = parcel.readInt();
                com.facebook.auth.protocol.PreviouslyAuthenticatedNonceFacebookCredentials previouslyAuthenticatedNonceFacebookCredentials2 = new com.facebook.auth.protocol.PreviouslyAuthenticatedNonceFacebookCredentials();
                previouslyAuthenticatedNonceFacebookCredentials2.mNonce = string31;
                previouslyAuthenticatedNonceFacebookCredentials2.mUserId = string32;
                previouslyAuthenticatedNonceFacebookCredentials2.mTime = i5;
                mSGBloksBottomSheetBehavior = previouslyAuthenticatedNonceFacebookCredentials2;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                SuggestedFacebookAccountInfo suggestedFacebookAccountInfo = new SuggestedFacebookAccountInfo();
                suggestedFacebookAccountInfo.A00 = parcel.readString();
                suggestedFacebookAccountInfo.A01 = parcel.readString();
                suggestedFacebookAccountInfo.A02 = parcel.readString();
                suggestedFacebookAccountInfo.A03 = parcel.readString();
                reauthResult = suggestedFacebookAccountInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                UserTypeResult userTypeResult = new UserTypeResult();
                userTypeResult.A00 = parcel.readString();
                userTypeResult.A02 = parcel.readString();
                userTypeResult.A07 = parcel.readString();
                userTypeResult.A03 = parcel.readString();
                userTypeResult.A08 = parcel.readString();
                userTypeResult.A06 = parcel.readString();
                userTypeResult.A01 = parcel.readString();
                userTypeResult.A04 = parcel.readString();
                userTypeResult.A05 = parcel.readString();
                userTypeResult.A09 = AbstractC93754aD.A1V(parcel);
                reauthResult = userTypeResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                WorkCommunityPeekResult workCommunityPeekResult = new WorkCommunityPeekResult(parcel);
                workCommunityPeekResult.A02 = AbstractC93754aD.A1R(parcel.readByte());
                workCommunityPeekResult.A00 = (WorkCommunity) C18O.A07(parcel, WorkCommunity.class);
                workCommunityPeekResult.A01 = AbstractC33001Fhc.A00(C18O.A0p(parcel, WorkCommunity.class));
                reauthResult = workCommunityPeekResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                C24750yX.A0G(parcel, 0);
                ConfirmedMessengerCredentials confirmedMessengerCredentials = new ConfirmedMessengerCredentials();
                confirmedMessengerCredentials.A02 = parcel.readString();
                confirmedMessengerCredentials.A04 = parcel.readString();
                confirmedMessengerCredentials.A01 = parcel.readString();
                confirmedMessengerCredentials.A00 = parcel.readString();
                confirmedMessengerCredentials.A03 = parcel.readString();
                confirmedMessengerCredentials.A05 = (Calendar) parcel.readSerializable();
                parcelable = confirmedMessengerCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = parcelable;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                C24750yX.A0G(parcel, 0);
                ConfirmedMessengerOnlyUserCredentials confirmedMessengerOnlyUserCredentials = new ConfirmedMessengerOnlyUserCredentials();
                confirmedMessengerOnlyUserCredentials.A01 = parcel.readString();
                confirmedMessengerOnlyUserCredentials.A02 = parcel.readString();
                confirmedMessengerOnlyUserCredentials.A00 = parcel.readString();
                parcelable = confirmedMessengerOnlyUserCredentials;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = parcelable;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0G(parcel, 0);
                AuthenticitySubmissionStatusesMethodResult authenticitySubmissionStatusesMethodResult = new AuthenticitySubmissionStatusesMethodResult();
                authenticitySubmissionStatusesMethodResult.status = (String) AbstractC93744aC.A0d(parcel, String.class);
                authenticitySubmissionStatusesMethodResult.message = (String) AbstractC93744aC.A0d(parcel, String.class);
                mSGBloksBottomSheetBehavior = authenticitySubmissionStatusesMethodResult;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                C24750yX.A0G(parcel, 0);
                AuthenticityUploadsMethod$Params authenticityUploadsMethod$Params = new AuthenticityUploadsMethod$Params();
                authenticityUploadsMethod$Params.A02 = parcel.readString();
                authenticityUploadsMethod$Params.A00 = parcel.readLong();
                authenticityUploadsMethod$Params.A03 = parcel.readString();
                authenticityUploadsMethod$Params.A05 = parcel.readString();
                authenticityUploadsMethod$Params.A09 = C51T.A0L(parcel);
                authenticityUploadsMethod$Params.A0A = C51T.A0L(parcel);
                authenticityUploadsMethod$Params.A08 = parcel.readString();
                authenticityUploadsMethod$Params.A06 = parcel.readString();
                authenticityUploadsMethod$Params.A07 = parcel.readString();
                authenticityUploadsMethod$Params.A04 = parcel.readString();
                long j = parcel.readLong();
                authenticityUploadsMethod$Params.A01 = j != -1 ? Long.valueOf(j) : null;
                parcelable = authenticityUploadsMethod$Params;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = parcelable;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C24750yX.A0G(parcel, 0);
                AuthenticityUploadsMethodResult authenticityUploadsMethodResult = new AuthenticityUploadsMethodResult();
                authenticityUploadsMethodResult.success = C51T.A0L(parcel);
                authenticityUploadsMethodResult.entId1 = (String) AbstractC93744aC.A0d(parcel, String.class);
                authenticityUploadsMethodResult.entId2 = (String) AbstractC93744aC.A0d(parcel, String.class);
                authenticityUploadsMethodResult.apSubmissionEntId = parcel.readLong();
                authenticityUploadsMethodResult.apSubmissionEntCreationError = (String) AbstractC93744aC.A0d(parcel, String.class);
                mSGBloksBottomSheetBehavior = authenticityUploadsMethodResult;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                C24750yX.A0G(parcel, 0);
                Context context = (Context) AbstractC93744aC.A0d(parcel, MsgrModelDownloader.class);
                C24750yX.A0G(context, 1);
                MsgrModelDownloader msgrModelDownloader = new MsgrModelDownloader();
                msgrModelDownloader.A00 = context;
                msgrModelDownloader.A01 = AbstractC36436HSr.A0f(context);
                msgrModelDownloader.A02 = AbstractC93734aB.A1F(16436);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = msgrModelDownloader;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                AESelfieCaptureConfig aESelfieCaptureConfig = new AESelfieCaptureConfig();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(aESelfieCaptureConfig);
                if (parcel.readInt() == 0) {
                    aESelfieCaptureConfig.A02 = null;
                } else {
                    aESelfieCaptureConfig.A02 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    aESelfieCaptureConfig.A00 = null;
                } else {
                    aESelfieCaptureConfig.A00 = (FaceTrackerModelsProvider) parcel.readParcelable(classLoaderA0Q3);
                }
                if (parcel.readInt() == 0) {
                    aESelfieCaptureConfig.A03 = null;
                } else {
                    aESelfieCaptureConfig.A03 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    aESelfieCaptureConfig.A01 = null;
                } else {
                    aESelfieCaptureConfig.A01 = (DefaultResourcesProvider) parcel.readParcelable(classLoaderA0Q3);
                }
                aESelfieCaptureConfig.A04 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1Z(parcel)) : null;
                aESelfieCaptureConfig.A05 = C18P.A0j(parcel);
                reauthResult = aESelfieCaptureConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry navigableFragmentControllerBackStackHandler$ShadowBackstackEntry = new NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry();
                navigableFragmentControllerBackStackHandler$ShadowBackstackEntry.A00 = parcel.readString();
                navigableFragmentControllerBackStackHandler$ShadowBackstackEntry.A01 = ECI.A1X(parcel);
                reauthResult = navigableFragmentControllerBackStackHandler$ShadowBackstackEntry;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                Dimension dimension = new Dimension();
                dimension.A00 = parcel.readInt();
                dimension.A01 = parcel.readInt();
                reauthResult = dimension;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                mSGBloksBottomSheetBehavior = new MSGBloksBottomSheetBehavior(AnonymousClass001.A1N(ECI.A01(parcel)), C18P.A1S(parcel), parcel.readInt() != 0);
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C24750yX.A0G(parcel, 0);
                boolean zA1S = C18P.A1S(parcel);
                String string33 = parcel.readString();
                if (!string33.equals("LEFT_SECONDARY")) {
                    throw AnonymousClass001.A0L(string33);
                }
                Integer num = C0RG.A00;
                String string34 = parcel.readString();
                if (!string34.equals("MINIMIZE")) {
                    throw AnonymousClass001.A0L(string34);
                }
                C24750yX.A0G(num, 2);
                IABIconConfig iABIconConfig = new IABIconConfig();
                iABIconConfig.A02 = zA1S;
                iABIconConfig.A01 = num;
                iABIconConfig.A00 = num;
                reauthResult = iABIconConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                Object objCreateFromParcel = ECI.A01(parcel) == 0 ? null : IABIconConfig.CREATOR.createFromParcel(parcel);
                IABUIConfig iABUIConfig = new IABUIConfig();
                iABUIConfig.A00 = (IABIconConfig) objCreateFromParcel;
                reauthResult = iABUIConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                C24750yX.A0G(parcel, 0);
                reauthResult = new BrowserLiteJSBridgeProxy();
                String string35 = parcel.readString();
                if (string35 != null) {
                    reauthResult.A03 = string35;
                    reauthResult.A00 = parcel.readBundle();
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                C24750yX.A0G(parcel, 0);
                mSGBloksBottomSheetBehavior = new ContactEntryModel((ContactValuesModel) ContactValuesModel.CREATOR.createFromParcel(parcel), (ContactValuesSourceModel) (parcel.readInt() == 0 ? null : ContactValuesSourceModel.CREATOR.createFromParcel(parcel)), EnumC99904lX.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                mSGBloksBottomSheetBehavior = new ContactValuesModel(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                reauthResult = new ContactValuesSourceModel(ECI.A01(parcel) == 0 ? null : AbstractC110395Fj.A00(parcel.readString()), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), A01(parcel), parcel.readInt() != 0 ? AbstractC110395Fj.A00(parcel.readString()) : null);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                int iA01 = ECI.A01(parcel);
                boolean zA1S2 = C18P.A1S(parcel);
                int i6 = parcel.readInt();
                boolean zA1S3 = C18P.A1S(parcel);
                boolean zA1S4 = C18P.A1S(parcel);
                boolean zA1S5 = C18P.A1S(parcel);
                boolean zA1S6 = C18P.A1S(parcel);
                boolean zA1S7 = C18P.A1S(parcel);
                boolean zA1S8 = C18P.A1S(parcel);
                int i7 = parcel.readInt();
                AutofillSettings autofillSettings = new AutofillSettings();
                autofillSettings.A01 = iA01;
                autofillSettings.A03 = zA1S2;
                autofillSettings.A02 = i6;
                autofillSettings.A09 = zA1S3;
                autofillSettings.A04 = zA1S4;
                autofillSettings.A05 = zA1S5;
                autofillSettings.A07 = zA1S6;
                autofillSettings.A08 = zA1S7;
                autofillSettings.A06 = zA1S8;
                autofillSettings.A00 = i7;
                reauthResult = autofillSettings;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                reauthResult = new BrowserLiteJSBridgeCall(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                reauthResult = new PrefetchCacheEntry();
                reauthResult.A03 = parcel.readString();
                reauthResult.A01 = parcel.readString();
                reauthResult.A02 = parcel.readString();
                reauthResult.A00 = parcel.readString();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                MailingAddressInfo mailingAddressInfo = new MailingAddressInfo();
                mailingAddressInfo.A02 = parcel.readString();
                mailingAddressInfo.A06 = parcel.readString();
                mailingAddressInfo.A07 = parcel.readString();
                mailingAddressInfo.A00 = parcel.readString();
                mailingAddressInfo.A03 = parcel.readString();
                mailingAddressInfo.A05 = parcel.readString();
                mailingAddressInfo.A04 = parcel.readString();
                mailingAddressInfo.A01 = parcel.readString();
                reauthResult = mailingAddressInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                UserCredentialInfo userCredentialInfo = new UserCredentialInfo();
                userCredentialInfo.A04 = parcel.readString();
                userCredentialInfo.A03 = parcel.readString();
                userCredentialInfo.A02 = parcel.readString();
                userCredentialInfo.A01 = parcel.readString();
                userCredentialInfo.A00 = (MailingAddressInfo) C18O.A07(parcel, MailingAddressInfo.class);
                reauthResult = userCredentialInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                BrowserToNativeSSOTokens browserToNativeSSOTokens = new BrowserToNativeSSOTokens();
                browserToNativeSSOTokens.plainTextToken = parcel.readString();
                browserToNativeSSOTokens.encryptedToken = parcel.readString();
                reauthResult = browserToNativeSSOTokens;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                ConstBugReporterConfig constBugReporterConfig = new ConstBugReporterConfig();
                constBugReporterConfig.A00 = AbstractC93764aE.A0S(parcel.createTypedArrayList(CategoryInfo.CREATOR));
                constBugReporterConfig.A01 = ImmutableList.copyOf(parcel.createTypedArray(ChooserOption.CREATOR));
                constBugReporterConfig.A04 = parcel.readString();
                constBugReporterConfig.A05 = parcel.readString();
                constBugReporterConfig.A02 = Boolean.valueOf(AnonymousClass001.A1N(parcel.readByte()));
                constBugReporterConfig.A06 = parcel.readString();
                constBugReporterConfig.A03 = Boolean.valueOf(AbstractC93754aD.A1V(parcel));
                constBugReporterConfig.A08 = AbstractC93754aD.A1V(parcel);
                constBugReporterConfig.A07 = parcel.readByte() != 0;
                reauthResult = constBugReporterConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                CategoryInfo categoryInfo = new CategoryInfo();
                String string36 = parcel.readString();
                if (string36 == null) {
                    string36 = "";
                }
                categoryInfo.A01 = string36;
                String string37 = parcel.readString();
                categoryInfo.A03 = string37 != null ? string37 : "";
                categoryInfo.A00 = parcel.readLong();
                boolean[] zArr = new boolean[1];
                parcel.readBooleanArray(zArr);
                categoryInfo.A05 = zArr[0];
                categoryInfo.A02 = parcel.readString();
                boolean[] zArr2 = new boolean[1];
                parcel.readBooleanArray(zArr2);
                categoryInfo.A04 = zArr2[0];
                reauthResult = categoryInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                ChooserOption chooserOption = new ChooserOption();
                chooserOption.A02 = parcel.readInt();
                chooserOption.A01 = parcel.readInt();
                chooserOption.A04 = parcel.readString();
                chooserOption.A03 = (EnumC46610MHs) parcel.readSerializable();
                chooserOption.A05 = AbstractC93754aD.A1V(parcel);
                chooserOption.A00 = parcel.readInt();
                reauthResult = chooserOption;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                C24750yX.A0G(parcel, 0);
                BugReport bugReport = new BugReport();
                Uri uri = Uri.EMPTY;
                C24750yX.A0D(uri);
                bugReport.A09 = uri;
                ClassLoader classLoaderA0Q4 = C18O.A0Q(bugReport);
                Uri uriA06 = (Uri) parcel.readParcelable(classLoaderA0Q4);
                if (uriA06 == null) {
                    uriA06 = ECG.A06(new Uri.Builder());
                }
                bugReport.A09 = uriA06;
                bugReport.A0c = parcel.readString();
                bugReport.A08 = (Uri) parcel.readParcelable(classLoaderA0Q4);
                bugReport.A0m = parcel.readString();
                bugReport.A0W = parcel.readString();
                bugReport.A0d = parcel.readString();
                bugReport.A0h = parcel.readString();
                bugReport.A0U = parcel.readString();
                bugReport.A0V = parcel.readString();
                bugReport.A0g = parcel.readString();
                bugReport.A0l = parcel.readString();
                bugReport.A0k = parcel.readString();
                bugReport.A0B = (FN1) parcel.readSerializable();
                bugReport.A0a = parcel.readString();
                bugReport.A10 = parcel.readString();
                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                int i8 = parcel.readInt();
                for (int i9 = 0; i9 < i8; i9++) {
                    String string38 = parcel.readString();
                    String string39 = parcel.readString();
                    if (string38 != null && string39 != null) {
                        builder.put(string38, string39);
                    }
                }
                bugReport.A0J = AbstractC93744aC.A0R(builder);
                ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
                int i10 = parcel.readInt();
                for (int i11 = 0; i11 < i10; i11++) {
                    String string40 = parcel.readString();
                    String string41 = parcel.readString();
                    if (string40 != null && string41 != null) {
                        builder2.put(string40, string41);
                    }
                }
                bugReport.A0I = AbstractC93744aC.A0R(builder2);
                HashMap mapA0w = AnonymousClass001.A0w();
                parcel.readMap(mapA0w, BugReport.class.getClassLoader());
                bugReport.A0K = ImmutableMap.copyOf((Map) mapA0w);
                bugReport.A03 = parcel.readInt();
                bugReport.A11 = parcel.readString();
                bugReport.A0S = parcel.readString();
                bugReport.A14 = C51T.A0L(parcel);
                bugReport.A0T = parcel.readString();
                bugReport.A0Z = parcel.readString();
                bugReport.A0i = parcel.readString();
                bugReport.A0n = parcel.readString();
                bugReport.A0z = parcel.readString();
                bugReport.A12 = C51T.A0L(parcel);
                bugReport.A0q = parcel.readString();
                bugReport.A0r = parcel.readString();
                bugReport.A0u = parcel.readString();
                bugReport.A0s = parcel.readString();
                bugReport.A0t = parcel.readString();
                bugReport.A05 = parcel.readLong();
                bugReport.A0A = (BugReportExtraData) C18O.A07(parcel, BugReportExtraData.class);
                bugReport.A02 = parcel.readInt();
                bugReport.A01 = parcel.readInt();
                bugReport.A00 = parcel.readInt();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                parcel.readMap(mapA0w2, BugReport.class.getClassLoader());
                bugReport.A0L = ImmutableMap.copyOf((Map) mapA0w2);
                bugReport.A0e = parcel.readString();
                bugReport.A0j = parcel.readString();
                bugReport.A0f = parcel.readString();
                bugReport.A0b = parcel.readString();
                bugReport.A0v = parcel.readString();
                bugReport.A0w = parcel.readString();
                bugReport.A0y = parcel.readString();
                bugReport.A0x = parcel.readString();
                bugReport.A0R = parcel.readInt() == 1 ? AbstractC44811L6q.A0P(parcel) : null;
                bugReport.A15 = C51T.A0L(parcel);
                bugReport.A0X = parcel.readString();
                bugReport.A13 = C51T.A0L(parcel);
                bugReport.A06 = parcel.readLong();
                bugReport.A0Y = parcel.readString();
                bugReport.A04 = parcel.readLong();
                bugReport.A07 = parcel.readLong();
                bugReport.A0M = (AttachmentCounter) C18O.A07(parcel, AttachmentCounter.class);
                bugReport.A0N = (AttachmentCounter) C18O.A07(parcel, AttachmentCounter.class);
                bugReport.A0O = (AttachmentCounter) C18O.A07(parcel, AttachmentCounter.class);
                bugReport.A0P = (AttachmentCounter) C18O.A07(parcel, AttachmentCounter.class);
                LinkedList linkedListA11 = C18N.A11();
                Object obj = BugReportAttachment.class.getDeclaredField("CREATOR").get(null);
                if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
                    throw AbstractC22361AkM.A0i(BugReportAttachment.class);
                }
                parcel.readTypedList(linkedListA11, creator);
                bugReport.A0D = ImmutableList.copyOf((Collection) linkedListA11);
                LinkedList linkedListA112 = C18N.A11();
                Object obj2 = BugReportAttachment.class.getDeclaredField("CREATOR").get(null);
                if (!(obj2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) obj2) == null) {
                    throw AbstractC22361AkM.A0i(BugReportAttachment.class);
                }
                parcel.readTypedList(linkedListA112, creator2);
                bugReport.A0H = ImmutableList.copyOf((Collection) linkedListA112);
                bugReport.A0Q = (BugReportAttachment) C18O.A07(parcel, BugReportAttachment.class);
                LinkedList linkedListA113 = C18N.A11();
                Object obj3 = BugReportAttachmentResult$Skipped.class.getDeclaredField("CREATOR").get(null);
                if (!(obj3 instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) obj3) == null) {
                    throw AbstractC22361AkM.A0i(BugReportAttachmentResult$Skipped.class);
                }
                parcel.readTypedList(linkedListA113, creator3);
                bugReport.A0E = ImmutableList.copyOf((Collection) linkedListA113);
                LinkedList linkedListA114 = C18N.A11();
                Object obj4 = BugReportAttachmentResult$Failed.class.getDeclaredField("CREATOR").get(null);
                if (!(obj4 instanceof Parcelable.Creator) || (creator4 = (Parcelable.Creator) obj4) == null) {
                    throw AbstractC22361AkM.A0i(BugReportAttachmentResult$Failed.class);
                }
                parcel.readTypedList(linkedListA114, creator4);
                bugReport.A0C = ImmutableList.copyOf((Collection) linkedListA114);
                bugReport.A0p = parcel.readString();
                bugReport.A0o = parcel.readString();
                mSGBloksBottomSheetBehavior = bugReport;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                C24750yX.A0G(parcel, 0);
                BugReportExtraData bugReportExtraData = new BugReportExtraData();
                BugReportExtraDataInternal bugReportExtraDataInternal = (BugReportExtraDataInternal) C18O.A07(parcel, BugReportExtraData.class);
                if (bugReportExtraDataInternal == null) {
                    bugReportExtraDataInternal = new BugReportExtraDataInternal();
                    bugReportExtraDataInternal.A00 = null;
                    bugReportExtraDataInternal.A01 = null;
                    bugReportExtraDataInternal.A02 = null;
                    bugReportExtraDataInternal.A03 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                bugReportExtraData.A00 = bugReportExtraDataInternal;
                reauthResult = bugReportExtraData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                BugReportExtraDataInternal bugReportExtraDataInternal2 = new BugReportExtraDataInternal();
                if (ECI.A03(parcel, bugReportExtraDataInternal2) == 0) {
                    bugReportExtraDataInternal2.A00 = null;
                } else {
                    bugReportExtraDataInternal2.A00 = Boolean.valueOf(C18P.A1T(parcel));
                }
                if (parcel.readInt() == 0) {
                    bugReportExtraDataInternal2.A01 = null;
                } else {
                    bugReportExtraDataInternal2.A01 = Boolean.valueOf(C18P.A1T(parcel));
                }
                bugReportExtraDataInternal2.A02 = parcel.readInt() != 0 ? Boolean.valueOf(ECI.A1Z(parcel)) : null;
                bugReportExtraDataInternal2.A03 = C18P.A0j(parcel);
                reauthResult = bugReportExtraDataInternal2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                C24750yX.A0G(parcel, 0);
                BusinessExtensionParameters businessExtensionParameters = new BusinessExtensionParameters();
                businessExtensionParameters.A00 = parcel.readLong();
                businessExtensionParameters.A06 = C51T.A0L(parcel);
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                businessExtensionParameters.A02 = arrayListCreateStringArrayList == null ? RegularImmutableSet.A05 : ImmutableSet.A08(arrayListCreateStringArrayList);
                businessExtensionParameters.A04 = parcel.readString();
                businessExtensionParameters.A05 = parcel.readString();
                businessExtensionParameters.A03 = parcel.readString();
                businessExtensionParameters.A01 = (Uri) C18O.A07(parcel, Uri.class);
                mSGBloksBottomSheetBehavior = businessExtensionParameters;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                InitJSBridgeCallData initJSBridgeCallData = new InitJSBridgeCallData();
                initJSBridgeCallData.A00 = parcel.readString();
                reauthResult = initJSBridgeCallData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData = new RequestAutofillJSBridgeCallData();
                requestAutofillJSBridgeCallData.A01 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
                requestAutofillJSBridgeCallData.A03 = arrayListCreateStringArrayList2 != null ? new LinkedHashSet(arrayListCreateStringArrayList2) : AbstractC165607oQ.A1B();
                requestAutofillJSBridgeCallData.A02 = arrayListCreateStringArrayList3 != null ? new LinkedHashSet(arrayListCreateStringArrayList3) : AbstractC165607oQ.A1B();
                requestAutofillJSBridgeCallData.A00 = parcel.readString();
                requestAutofillJSBridgeCallData.A04 = AnonymousClass001.A0w();
                requestAutofillJSBridgeCallData.A05 = AnonymousClass001.A0w();
                reauthResult = requestAutofillJSBridgeCallData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                SaveAutofillDataJSBridgeCallData saveAutofillDataJSBridgeCallData = new SaveAutofillDataJSBridgeCallData();
                saveAutofillDataJSBridgeCallData.A00 = ImmutableMap.copyOf((Map) parcel.readHashMap(SaveAutofillDataJSBridgeCallData.class.getClassLoader()));
                reauthResult = saveAutofillDataJSBridgeCallData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                reauthResult = new ARCapabilityMinVersionModeling(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                reauthResult = new AREffectAsyncAsset(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                reauthResult = new ARRequestAsset(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                ARRequestEffect aRRequestEffect = new ARRequestEffect();
                aRRequestEffect.A00 = (ARRequestAsset) C18O.A07(parcel, ARRequestAsset.class);
                aRRequestEffect.A02 = parcel.readString();
                aRRequestEffect.A05 = parcel.createTypedArrayList(ARRequestAsset.CREATOR);
                aRRequestEffect.A04 = parcel.readString();
                aRRequestEffect.A03 = parcel.readString();
                aRRequestEffect.A01 = AbstractC22359AkK.A0u(parcel, 2);
                reauthResult = aRRequestEffect;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                reauthResult = new SparkVisionCapability();
                reauthResult.mIdentifiers = null;
                reauthResult.mIdentifiers = (List) AbstractC93744aC.A0d(parcel, List.class);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                C24750yX.A0G(parcel, 0);
                float f = BlurDetectionFilter.BLURRINESS_SCORE_THRESHOLD;
                mSGBloksBottomSheetBehavior = new BlurDetectionFilter(parcel.readString(), C18P.A1S(parcel));
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator5 = DefectDetectionFilter.CREATOR;
                mSGBloksBottomSheetBehavior = new DefectDetectionFilter(parcel.readString());
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                int iA012 = ECI.A01(parcel);
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(iA012);
                for (int i12 = 0; i12 != iA012; i12++) {
                    AbstractC44810L6p.A1L(parcel.readString(), concurrentHashMap, parcel.readFloat());
                }
                int i13 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    concurrentHashMap2.put(parcel.readString(), parcel.createFloatArray());
                }
                int i15 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    AnonymousClass001.A1E(parcel.readString(), concurrentHashMap3, parcel.readInt());
                }
                int i17 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    AbstractC93734aB.A1U(parcel.readString(), concurrentHashMap4, C18P.A1S(parcel));
                }
                int i19 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap5 = new ConcurrentHashMap(i19);
                for (int i20 = 0; i20 != i19; i20++) {
                    AbstractC44814L6t.A17(parcel, parcel.readString(), concurrentHashMap5);
                }
                int i21 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap6 = new ConcurrentHashMap(i21);
                for (int i22 = 0; i22 != i21; i22++) {
                    AbstractC44814L6t.A17(parcel, parcel.readString(), concurrentHashMap6);
                }
                int i23 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap7 = new ConcurrentHashMap(i23);
                for (int i24 = 0; i24 != i23; i24++) {
                    AbstractC44814L6t.A17(parcel, parcel.readString(), concurrentHashMap7);
                }
                int i25 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap8 = new ConcurrentHashMap(i25);
                for (int i26 = 0; i26 != i25; i26++) {
                    AbstractC44814L6t.A17(parcel, parcel.readString(), concurrentHashMap8);
                }
                int i27 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap9 = new ConcurrentHashMap(i27);
                for (int i28 = 0; i28 != i27; i28++) {
                    concurrentHashMap9.put(parcel.readString(), C18O.A07(parcel, TypedParameterMap.class));
                }
                int i29 = parcel.readInt();
                ConcurrentHashMap concurrentHashMap10 = new ConcurrentHashMap(i29);
                for (int i30 = 0; i30 != i29; i30++) {
                    String string42 = parcel.readString();
                    int i31 = parcel.readInt();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(i31);
                    for (int i32 = 0; i32 != i31; i32++) {
                        arrayListA0u.add(parcel.createFloatArray());
                    }
                    concurrentHashMap10.put(string42, arrayListA0u);
                }
                TypedParameterMap typedParameterMap = new TypedParameterMap();
                typedParameterMap.A04 = concurrentHashMap;
                typedParameterMap.A03 = concurrentHashMap2;
                typedParameterMap.A06 = concurrentHashMap3;
                typedParameterMap.A00 = concurrentHashMap4;
                typedParameterMap.A08 = concurrentHashMap5;
                typedParameterMap.A09 = concurrentHashMap6;
                typedParameterMap.A01 = concurrentHashMap7;
                typedParameterMap.A05 = concurrentHashMap8;
                typedParameterMap.A02 = concurrentHashMap9;
                typedParameterMap.A07 = concurrentHashMap10;
                reauthResult = typedParameterMap;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                mSGBloksBottomSheetBehavior = new ValueMapFilterModel((TypedParameterMap) TypedParameterMap.CREATOR.createFromParcel(parcel), (TransformMatrixParams) C18O.A07(parcel, ValueMapFilterModel.class), AbstractC165627oS.A15(parcel), parcel.createFloatArray(), parcel.createFloatArray(), C18P.A1S(parcel), C18P.A1S(parcel));
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                String strA15 = AbstractC165627oS.A15(parcel);
                float[] fArrCreateFloatArray = parcel.createFloatArray();
                float[] fArrCreateFloatArray2 = parcel.createFloatArray();
                float f2 = parcel.readFloat();
                boolean zA1S9 = C18P.A1S(parcel);
                boolean zA1S10 = C18P.A1S(parcel);
                boolean zA1S11 = C18P.A1S(parcel);
                TransformMatrixParams transformMatrixParams = (TransformMatrixParams) C18O.A07(parcel, ColorFilter.class);
                String string43 = parcel.readString();
                boolean zA1S12 = C18P.A1S(parcel);
                C18Q.A0W(strA15, fArrCreateFloatArray, fArrCreateFloatArray2);
                C24750yX.A0G(transformMatrixParams, 8);
                ColorFilter colorFilter = new ColorFilter();
                colorFilter.A02 = strA15;
                colorFilter.A09 = fArrCreateFloatArray;
                colorFilter.A08 = fArrCreateFloatArray2;
                colorFilter.A00 = f2;
                colorFilter.A04 = zA1S9;
                colorFilter.A07 = zA1S10;
                colorFilter.A05 = zA1S11;
                colorFilter.A01 = transformMatrixParams;
                colorFilter.A03 = string43;
                colorFilter.A06 = zA1S12;
                reauthResult = colorFilter;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string44 = parcel.readString();
                float[] fArrCreateFloatArray3 = parcel.createFloatArray();
                float[] fArrCreateFloatArray4 = parcel.createFloatArray();
                boolean zA1S13 = C18P.A1S(parcel);
                TransformMatrixParams transformMatrixParams2 = (TransformMatrixParams) C18O.A07(parcel, ExternalRenderFilterModel.class);
                boolean zA1S14 = C18P.A1S(parcel);
                AbstractC22363AkO.A1U(strA152, string44, fArrCreateFloatArray3, fArrCreateFloatArray4);
                C24750yX.A0G(transformMatrixParams2, 6);
                ExternalRenderFilterModel externalRenderFilterModel = new ExternalRenderFilterModel();
                externalRenderFilterModel.A01 = strA152;
                externalRenderFilterModel.A02 = string44;
                externalRenderFilterModel.A06 = fArrCreateFloatArray3;
                externalRenderFilterModel.A05 = fArrCreateFloatArray4;
                externalRenderFilterModel.A03 = zA1S13;
                externalRenderFilterModel.A00 = transformMatrixParams2;
                externalRenderFilterModel.A04 = zA1S14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mSGBloksBottomSheetBehavior = externalRenderFilterModel;
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                int iA013 = ECI.A01(parcel);
                SparseArray sparseArray = new SparseArray(iA013);
                while (iA013 != 0) {
                    sparseArray.put(parcel.readInt(), C18O.A07(parcel, FilterChain.class));
                    iA013--;
                }
                int i33 = parcel.readInt();
                SparseArray sparseArray2 = new SparseArray(i33);
                while (i33 != 0) {
                    sparseArray2.put(parcel.readInt(), C18O.A07(parcel, FilterChain.class));
                    i33--;
                }
                reauthResult = new FilterChain(sparseArray, sparseArray2, (TransformMatrixParams) C18O.A07(parcel, FilterChain.class), parcel.readString(), parcel.createFloatArray(), parcel.createFloatArray(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                int iA014 = ECI.A01(parcel);
                SparseArray sparseArray3 = new SparseArray(iA014);
                while (iA014 != 0) {
                    sparseArray3.put(parcel.readInt(), C18O.A07(parcel, FilterGroup.class));
                    iA014--;
                }
                int i34 = parcel.readInt();
                SparseArray sparseArray4 = new SparseArray(i34);
                while (i34 != 0) {
                    sparseArray4.put(parcel.readInt(), C18O.A07(parcel, FilterGroup.class));
                    i34--;
                }
                String string45 = parcel.readString();
                boolean zA1S15 = C18P.A1S(parcel);
                float[] fArrCreateFloatArray5 = parcel.createFloatArray();
                float[] fArrCreateFloatArray6 = parcel.createFloatArray();
                TransformMatrixParams transformMatrixParams3 = (TransformMatrixParams) C18O.A07(parcel, FilterGroup.class);
                boolean zA1S16 = C18P.A1S(parcel);
                C24750yX.A0G(string45, 3);
                AbstractC93754aD.A1M(fArrCreateFloatArray5, fArrCreateFloatArray6);
                C24750yX.A0G(transformMatrixParams3, 7);
                FilterGroup filterGroup = new FilterGroup();
                filterGroup.A00 = sparseArray3;
                filterGroup.A01 = sparseArray4;
                filterGroup.A03 = string45;
                filterGroup.A04 = zA1S15;
                filterGroup.A07 = fArrCreateFloatArray5;
                filterGroup.A06 = fArrCreateFloatArray6;
                filterGroup.A02 = transformMatrixParams3;
                filterGroup.A05 = zA1S16;
                reauthResult = filterGroup;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                mSGBloksBottomSheetBehavior = new ValueMapTransitionFilterModel((TypedParameterMap) C18O.A07(parcel, ValueMapTransitionFilterModel.class), (TransformMatrixParams) C18O.A07(parcel, ValueMapTransitionFilterModel.class), AbstractC165627oS.A15(parcel), parcel.createFloatArray(), parcel.createFloatArray(), C18P.A1S(parcel));
                reauthResult = mSGBloksBottomSheetBehavior;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                C24750yX.A0G(parcel, 0);
                reauthResult = new TransformMatrixParams(AbstractC52942Pw4.A00(parcel.readString()), AbstractC52942Pw4.A00(parcel.readString()), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                EffectAttribution effectAttribution = new EffectAttribution();
                effectAttribution.mLicenses = (EffectAttribution.License[]) parcel.createTypedArray(EffectAttribution.License.CREATOR);
                reauthResult = effectAttribution;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                EffectAttribution.AttributedAsset attributedAsset = new EffectAttribution.AttributedAsset();
                attributedAsset.mAssetIdentifier = parcel.readString();
                attributedAsset.mTitle = parcel.readString();
                attributedAsset.mAuthor = parcel.readString();
                attributedAsset.mAssetURL = parcel.readString();
                attributedAsset.mNotes = parcel.readString();
                reauthResult = attributedAsset;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                EffectAttribution.License license = new EffectAttribution.License();
                license.mIdentifier = parcel.readString();
                license.mName = parcel.readString();
                license.mUrl = parcel.readString();
                license.mAttributedAssets = (EffectAttribution.AttributedAsset[]) parcel.createTypedArray(EffectAttribution.AttributedAsset.CREATOR);
                reauthResult = license;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                CameraConfig cameraConfig = new CameraConfig();
                cameraConfig.A00 = parcel.readDouble();
                cameraConfig.A01 = parcel.readDouble();
                cameraConfig.A02 = parcel.readDouble();
                cameraConfig.A03 = parcel.readDouble();
                cameraConfig.A04 = parcel.readDouble();
                reauthResult = cameraConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                DeviceConfig deviceConfig = new DeviceConfig();
                deviceConfig.imuFromLandscapeCameraX = parcel.readDouble();
                deviceConfig.imuFromLandscapeCameraY = parcel.readDouble();
                deviceConfig.imuFromLandscapeCameraZ = parcel.readDouble();
                deviceConfig.skipAttitudeInput = AnonymousClass001.A1N(parcel.readByte());
                deviceConfig.attitudeTimeDelay = parcel.readDouble();
                deviceConfig.useVisionOnlySlam = AbstractC93754aD.A1V(parcel);
                deviceConfig.isSlamCapable = AbstractC93754aD.A1V(parcel);
                deviceConfig.slamConfigurationParams = parcel.readString();
                deviceConfig.mCameraConfig = (CameraConfig) C18O.A07(parcel, CameraConfig.class);
                deviceConfig.isCalibratedDeviceConfig = parcel.readByte() != 0;
                reauthResult = deviceConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                ContextualFeatureConcept contextualFeatureConcept = new ContextualFeatureConcept();
                contextualFeatureConcept.A01 = ECI.A03(parcel, contextualFeatureConcept);
                contextualFeatureConcept.A02 = parcel.readString();
                contextualFeatureConcept.A00 = parcel.readDouble();
                reauthResult = contextualFeatureConcept;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                Dof dof = new Dof();
                AbstractC22353AkE.A1T(dof);
                dof.A00 = parcel.readFloat();
                dof.A01 = parcel.readFloat();
                dof.A02 = parcel.readFloat();
                dof.A03 = parcel.readFloat();
                dof.A04 = parcel.readFloat();
                dof.A05 = parcel.readFloat();
                reauthResult = dof;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2650$t) {
            case 0:
                return new UsersInviteResult[i];
            case 1:
                return new UsersInviteResults[i];
            case 2:
                return new NegativeFeedbackActionMethod$Params[i];
            case 3:
                return new NegativeFeedbackActionOnReportableEntityMethod$Params[i];
            case 4:
                return new DirectShareAudience[i];
            case 5:
                return new FanWallStoryData[i];
            case 6:
                return new GroupStoryData[i];
            case 7:
                return new MomentsStoryData[i];
            case 8:
                return new SharesheetPageStoryData[i];
            case 9:
                return new StoryDestinationConfiguration[i];
            case 10:
                return new AccountSwitchingAuthenticationResult[i];
            case 11:
                return new ReauthResult[i];
            case 12:
                return new BrowserToNativeSSOCredentials[i];
            case 13:
                return new CBLFacebookCredentials[i];
            case 14:
                return new CloudBasedLoginCredentials[i];
            case 15:
                return new DBLFacebookCredentials[i];
            case 16:
                return new DBLLocalAuthCredentials[i];
            case 17:
                return new DeviceBasedLoginCredentials[i];
            case 18:
                return new FacebookAccountCredentials[i];
            case 19:
                return new FacebookCredentials[i];
            case 20:
                return new NonceCredentials[i];
            case 21:
                return new OpenIDLoginCredentials[i];
            case 22:
                return new PasswordCredentials[i];
            case 23:
                return new PreviouslyAuthenticatedNonceFacebookCredentials[i];
            case 24:
                return new RoomGuestCredentials[i];
            case 25:
                return new TwoFactorCredentials[i];
            case 26:
                return new WorkUserSwitchCredentials[i];
            case 27:
                return new AuthFragmentConfig[i];
            case 28:
                return new LoginErrorData[i];
            case 29:
                return new AuthCredentialCheckResult[i];
            case 30:
                return new AuthExpireWorkSessionResult[i];
            case 31:
                return new AuthIdentifyUserResult[i];
            case 32:
                return new AuthenticationResult[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new CreateMessengerAccountCredentials[i];
            case 34:
                return new FacebookAccountInfoResult[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new GetLoggedInUserGraphQLResult[i];
            case 36:
                return new InstagramPasswordCredentials[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new InstagramPasswordUserInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new InstagramSSOUserInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new InstagramUserInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new LinkedFbUserFromIgSessionInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new MsgrDeviceSharingFilterResult[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new com.facebook.auth.protocol.PreviouslyAuthenticatedNonceFacebookCredentials[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new SuggestedFacebookAccountInfo[i];
            case 44:
                return new UserTypeResult[i];
            case 45:
                return new WorkCommunityPeekResult[i];
            case 46:
                return new ConfirmedMessengerCredentials[i];
            case 47:
                return new ConfirmedMessengerOnlyUserCredentials[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new AuthenticitySubmissionStatusesMethodResult[i];
            case 49:
                return new AuthenticityUploadsMethod$Params[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new AuthenticityUploadsMethodResult[i];
            case 51:
                return new MsgrModelDownloader[i];
            case 52:
                return new AESelfieCaptureConfig[i];
            case 53:
                return new NavigableFragmentControllerBackStackHandler$ShadowBackstackEntry[i];
            case 54:
                return new Dimension[i];
            case 55:
                return new MSGBloksBottomSheetBehavior[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new IABIconConfig[i];
            case 57:
                return new IABUIConfig[i];
            case 58:
                return new BrowserLiteJSBridgeProxy[i];
            case 59:
                return new ContactEntryModel[i];
            case 60:
                return new ContactValuesModel[i];
            case 61:
                return new ContactValuesSourceModel[i];
            case 62:
                return new AutofillSettings[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new BrowserLiteJSBridgeCall[i];
            case 64:
                return new PrefetchCacheEntry[i];
            case 65:
                return new MailingAddressInfo[i];
            case 66:
                return new UserCredentialInfo[i];
            case 67:
                return new BrowserToNativeSSOTokens[i];
            case 68:
                return new ConstBugReporterConfig[i];
            case 69:
                return new CategoryInfo[i];
            case 70:
                return new ChooserOption[i];
            case 71:
                return new BugReport[i];
            case 72:
                return new BugReportExtraData[i];
            case 73:
                return new BugReportExtraDataInternal[i];
            case 74:
                return new BusinessExtensionParameters[i];
            case 75:
                return new InitJSBridgeCallData[i];
            case 76:
                return new RequestAutofillJSBridgeCallData[i];
            case 77:
                return new SaveAutofillDataJSBridgeCallData[i];
            case 78:
                return new ARCapabilityMinVersionModeling[i];
            case 79:
                return new AREffectAsyncAsset[i];
            case 80:
                return new ARRequestAsset[i];
            case 81:
                return new ARRequestEffect[i];
            case 82:
                return new SparkVisionCapability[i];
            case 83:
                return new BlurDetectionFilter[i];
            case 84:
                return new DefectDetectionFilter[i];
            case 85:
                return new TypedParameterMap[i];
            case 86:
                return new ValueMapFilterModel[i];
            case 87:
                return new ColorFilter[i];
            case 88:
                return new ExternalRenderFilterModel[i];
            case 89:
                return new FilterChain[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new FilterGroup[i];
            case 91:
                return new ValueMapTransitionFilterModel[i];
            case 92:
                return new TransformMatrixParams[i];
            case 93:
                return new EffectAttribution[i];
            case 94:
                return new EffectAttribution.AttributedAsset[i];
            case 95:
                return new EffectAttribution.License[i];
            case 96:
                return new CameraConfig[i];
            case 97:
                return new DeviceConfig[i];
            case 98:
                return new ContextualFeatureConcept[i];
            case 99:
                return new Dof[i];
            default:
                return C18N.A1Z();
        }
    }
}
