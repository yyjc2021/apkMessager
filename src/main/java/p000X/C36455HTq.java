package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.pairingmanager.api.SimplePairedStateData;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.videocodec.effects.model.DoodleLineMetadata;
import com.facebook.videocodec.effects.model.MotionEffectGLConfig;
import com.facebook.videocodec.effects.model.MsqrdGLConfig;
import com.facebook.videocodec.effects.model.TransformFunction;
import com.facebook.videocodec.effects.model.TransformStatusNode;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.facebook.videocodec.policy.VideoTranscodeProfileLevelParams;
import com.facebook.videolite.transcoder.base.SphericalMetadata;
import com.facebook.wearable.applinks.AppLinkDeviceConnectionStatus;
import com.facebook.wearable.applinks.AppLinkDeviceHardwareState;
import com.facebook.wearable.applinks.AppLinkDeviceMountState;
import com.facebook.wearable.applinks.AppLinkDevicePeakPowerState;
import com.facebook.wearable.applinks.AppLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo;
import com.facebook.wearable.companion.connectivity.interfaces.data.CustomDeviceInfo;
import com.facebook.wearable.companion.connectivity.interfaces.data.DeviceRecord;
import com.facebook.widget.checkedimagebutton.CheckedImageButton;
import com.facebook.widget.loadingindicator.LoadingIndicatorState;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.facebook.workchat.threadview.message.subthreadmetadata.WorkChatSubthreadMetadata;
import com.facebook.workshared.auth.community.WorkCommunity;
import com.facebook.workshared.syncedgroups.model.WorkSyncGroupModelData;
import com.facebook.xapp.messaging.activation.messagepostauthor.model.MessageFetchedXMAData;
import com.facebook.xapp.messaging.activation.messagepostauthor.model.MessagePostAuthorItem;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeAttachment;
import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeParams;
import com.facebook.xapp.messaging.aibot.initparams.AiComposerPreviewMetadata;
import com.facebook.xapp.messaging.aibot.initparams.AudioPromptMetadata;
import com.facebook.xapp.messaging.aibot.initparams.PhotoPromptMetadata;
import com.facebook.xapp.messaging.aibot.initparams.SkipInlineNuxMetadata;
import com.facebook.xapp.messaging.aibot.initparams.XmaPreviewMetadata;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.facebook.xapp.messaging.business.feedback.model.BusinessResponseFeedbackParams;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.composer.hotlike.model.LikeIconCustomizationPickerParams;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.MetaAiE2eeEntrypointMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.PSIQueryDataMetadata;
import com.facebook.xapp.messaging.composer.theme.customization.model.ThemeCustomizationPickerParams;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.feature.communitymessaging.threadinitparamsmetadata.MessengerCommunityThreadInitParamsMetadata;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.facebook.xapp.messaging.matchedmessage.MessageMatchRange;
import com.facebook.xapp.messaging.mentions.model.TextMentionRange;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import com.facebook.xapp.messaging.polls.model.PollVoter;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.model.ReactionSet;
import com.facebook.xapp.messaging.reactions.reactors.model.MessageReactor;
import com.facebook.xapp.messaging.reactions.sendbar.colorstrategy.ReactionsBarColorStrategyParams;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarParams;
import com.facebook.xapp.messaging.storyreply.model.Story;
import com.facebook.xapp.messaging.tee.data.TEEMessageForRequest;
import com.facebook.xapp.messaging.threadview.initparams.model.ComposerFocusOnLoad;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.PSIQueryPlan;
import com.facebook.xapp.messaging.threadview.model.businessfeedback.BusinessFeedbackMetadata;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabBirthdayReplyMetadata;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.UndefinedEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.getinfo.AiBotGetInfoEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.subscriptions.AiBotSubscriptionsEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.task.ContextualMessageInlineEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.threadsurfing.AiBotThreadSurfingEntity;
import com.facebook.xapp.messaging.threadview.model.mustache.MustacheActionMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.photo.RefreshableMedia;
import com.facebook.xapp.messaging.threadview.model.storyreply.StoryReplyMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.facebook.xapp.messaging.threadview.model.xma.logging.XmaContentLoggingMetadata;
import com.facebook.xapp.messaging.threadview.renderer.photo.components.FullScreenPhotoParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.GradientBackground;
import com.facebook.xapp.messaging.threadview.theme.custom.model.GradientParams;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayload;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.facebook.zero.common.ZeroIndicatorData;
import com.facebook.zero.protocol.params.FetchZeroDualTokenRequestParams;
import com.facebook.zero.protocol.params.FetchZeroIndicatorRequestParams;
import com.facebook.zero.protocol.params.FetchZeroInterstitialContentParams;
import com.facebook.zero.protocol.params.FetchZeroInterstitialEligibilityParams;
import com.facebook.zero.protocol.params.FetchZeroOptinContentRequestParams;
import com.facebook.zero.protocol.params.ZeroOptinParams;
import com.facebook.zero.protocol.params.ZeroOptoutParams;
import com.facebook.zero.protocol.results.FetchZeroInterstitialContentResult;
import com.facebook.zero.protocol.results.FetchZeroInterstitialEligibilityResult;
import com.facebook.zero.protocol.results.FetchZeroOptinContentRequestResult;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.HTq */
/* loaded from: classes8.dex */
public final class C36455HTq implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2115$t;

    public C36455HTq(int i) {
        this.f2115$t = i;
    }

    public static C36455HTq A00(int i) {
        return new C36455HTq(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1220:0x14b2 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        ArrayList arrayListA0u;
        Integer num2;
        ArrayList arrayListA0u2;
        Integer num3;
        Integer num4;
        LinkedHashMap linkedHashMapA0s;
        Integer num5;
        Integer num6;
        Integer num7;
        Parcelable parcelable;
        Parcelable aISearchSource;
        FetchZeroOptinContentRequestResult fetchZeroOptinContentRequestResult;
        switch (this.f2115$t) {
            case 0:
                DoodleLineMetadata doodleLineMetadata = new DoodleLineMetadata();
                doodleLineMetadata.A02 = ECI.A03(parcel, doodleLineMetadata) == 0 ? null : EnumC40020Iyj.values()[parcel.readInt()];
                doodleLineMetadata.A01 = parcel.readInt();
                doodleLineMetadata.A00 = parcel.readFloat();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i = parcel.readInt();
                int iA02 = 0;
                while (iA02 < i) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                doodleLineMetadata.A03 = Collections.unmodifiableSet(hashSetA0x);
                fetchZeroOptinContentRequestResult = doodleLineMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                return aISearchSource;
            case 1:
                MotionEffectGLConfig motionEffectGLConfig = new MotionEffectGLConfig();
                ClassLoader classLoaderA0Q = C18O.A0Q(motionEffectGLConfig);
                ImmutableList immutableListCopyOf = null;
                int iA01 = 0;
                if (parcel.readInt() == 0) {
                    motionEffectGLConfig.A00 = null;
                } else {
                    int i2 = parcel.readInt();
                    ArrayList arrayListA0u3 = AnonymousClass001.A0u(i2);
                    int iA012 = 0;
                    while (iA012 < i2) {
                        iA012 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u3, iA012);
                    }
                    motionEffectGLConfig.A00 = ImmutableList.copyOf((Collection) arrayListA0u3);
                }
                if (parcel.readInt() != 0) {
                    int i3 = parcel.readInt();
                    ArrayList arrayListA0u4 = AnonymousClass001.A0u(i3);
                    while (iA01 < i3) {
                        iA01 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u4, iA01);
                    }
                    immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0u4);
                }
                motionEffectGLConfig.A01 = immutableListCopyOf;
                fetchZeroOptinContentRequestResult = motionEffectGLConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                MsqrdGLConfig msqrdGLConfig = new MsqrdGLConfig();
                AbstractC22353AkE.A1T(msqrdGLConfig);
                msqrdGLConfig.A00 = parcel.readFloat();
                if (parcel.readInt() == 0) {
                    msqrdGLConfig.A04 = null;
                } else {
                    msqrdGLConfig.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    msqrdGLConfig.A02 = null;
                } else {
                    msqrdGLConfig.A02 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                }
                int iA022 = 0;
                msqrdGLConfig.A0C = AnonymousClass001.A1P(parcel.readInt(), 1);
                msqrdGLConfig.A0D = C18P.A1T(parcel);
                msqrdGLConfig.A05 = parcel.readString();
                if (parcel.readInt() == 0) {
                    msqrdGLConfig.A06 = null;
                } else {
                    msqrdGLConfig.A06 = parcel.readString();
                }
                msqrdGLConfig.A03 = ImmutableList.copyOf((Collection) NQ3.A05(parcel));
                msqrdGLConfig.A0E = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    msqrdGLConfig.A07 = null;
                } else {
                    msqrdGLConfig.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    msqrdGLConfig.A01 = null;
                } else {
                    msqrdGLConfig.A01 = (I8A) NQ3.A01(parcel);
                }
                msqrdGLConfig.A08 = parcel.readInt() != 0 ? parcel.readString() : null;
                msqrdGLConfig.A09 = C18P.A0j(parcel);
                msqrdGLConfig.A0A = parcel.readString();
                msqrdGLConfig.A0F = C18P.A1T(parcel);
                msqrdGLConfig.A0G = C18P.A1T(parcel);
                msqrdGLConfig.A0H = C18P.A1T(parcel);
                msqrdGLConfig.A0I = C18P.A1T(parcel);
                msqrdGLConfig.A0J = C18P.A1T(parcel);
                msqrdGLConfig.A0K = C18P.A1T(parcel);
                msqrdGLConfig.A0L = C18P.A1T(parcel);
                msqrdGLConfig.A0M = ECI.A1Y(parcel);
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                while (iA022 < i4) {
                    iA022 = C18O.A02(parcel, hashSetA0x2, iA022);
                }
                msqrdGLConfig.A0B = Collections.unmodifiableSet(hashSetA0x2);
                fetchZeroOptinContentRequestResult = msqrdGLConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                TransformFunction transformFunction = new TransformFunction();
                int iA03 = ECI.A03(parcel, transformFunction);
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(iA03);
                for (int i5 = 0; i5 < iA03; i5++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u5);
                }
                transformFunction.A01 = ImmutableList.copyOf((Collection) arrayListA0u5);
                transformFunction.A00 = parcel.readLong();
                fetchZeroOptinContentRequestResult = transformFunction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                TransformStatusNode transformStatusNode = new TransformStatusNode();
                AbstractC22353AkE.A1T(transformStatusNode);
                transformStatusNode.A00 = parcel.readFloat();
                transformStatusNode.A01 = parcel.readFloat();
                transformStatusNode.A02 = parcel.readFloat();
                transformStatusNode.A03 = parcel.readFloat();
                fetchZeroOptinContentRequestResult = transformStatusNode;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                PersistedGLRenderer persistedGLRenderer = new PersistedGLRenderer();
                persistedGLRenderer.A00 = ECI.A0x(parcel, persistedGLRenderer);
                persistedGLRenderer.A01 = parcel.readString();
                fetchZeroOptinContentRequestResult = persistedGLRenderer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                C24750yX.A0G(parcel, 0);
                VideoTranscodeProfileLevelParams videoTranscodeProfileLevelParams = new VideoTranscodeProfileLevelParams();
                videoTranscodeProfileLevelParams.A01 = parcel.readInt();
                videoTranscodeProfileLevelParams.A00 = parcel.readInt();
                parcelable = videoTranscodeProfileLevelParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                C24750yX.A0G(parcel, 0);
                SphericalMetadata sphericalMetadata = new SphericalMetadata();
                String string = parcel.readString();
                if (string == null) {
                    string = "";
                }
                sphericalMetadata.A00 = string;
                String string2 = parcel.readString();
                sphericalMetadata.A01 = string2 != null ? string2 : "";
                parcelable = sphericalMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                aISearchSource = AppLinkDeviceConnectionStatus.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                aISearchSource = AppLinkDeviceHardwareState.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                aISearchSource = AppLinkDeviceMountState.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                aISearchSource = AppLinkDevicePeakPowerState.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                aISearchSource = AppLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo.values()[parcel.readInt()];
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                ECH.A1B(parcel);
                aISearchSource = CustomDeviceInfo.MockDevice.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = CustomDeviceInfo.WiredDevice.CREATOR;
                String string3 = parcel.readString();
                int i6 = parcel.readInt();
                int i7 = parcel.readInt();
                int i8 = parcel.readInt();
                int i9 = parcel.readInt();
                C24750yX.A0G(string3, 1);
                CustomDeviceInfo.WiredDevice wiredDevice = new CustomDeviceInfo.WiredDevice();
                wiredDevice.A04 = string3;
                wiredDevice.A02 = i6;
                wiredDevice.A00 = i7;
                wiredDevice.A01 = i8;
                wiredDevice.A03 = i9;
                parcelable = wiredDevice;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                C24750yX.A0G(parcel, 0);
                C47R[] c47rArr = DeviceRecord.A09;
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                int i10 = parcel.readInt();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                SimplePairedStateData simplePairedStateData = (SimplePairedStateData) C18O.A07(parcel, DeviceRecord.class);
                boolean zA1S = C18P.A1S(parcel);
                String string6 = parcel.readString();
                CustomDeviceInfo customDeviceInfo = (CustomDeviceInfo) C18O.A07(parcel, DeviceRecord.class);
                int i11 = parcel.readInt();
                C18P.A1I(string4, string5);
                DeviceRecord deviceRecord = new DeviceRecord();
                deviceRecord.A05 = string4;
                deviceRecord.A06 = string5;
                deviceRecord.A01 = i10;
                deviceRecord.A07 = arrayListCreateStringArrayList;
                deviceRecord.A02 = simplePairedStateData;
                deviceRecord.A08 = zA1S;
                deviceRecord.A04 = string6;
                deviceRecord.A03 = customDeviceInfo;
                deviceRecord.A00 = i11;
                parcelable = deviceRecord;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                C24750yX.A0G(parcel, 0);
                CheckedImageButton.SavedState savedState = new CheckedImageButton.SavedState(parcel);
                savedState.A00 = AbstractC93754aD.A1V(parcel);
                aISearchSource = savedState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                LoadingIndicatorState loadingIndicatorState = new LoadingIndicatorState();
                loadingIndicatorState.A01 = AbstractC22354AkF.A1b()[parcel.readInt()];
                loadingIndicatorState.A02 = parcel.readString();
                loadingIndicatorState.A03 = parcel.readString();
                loadingIndicatorState.A00 = parcel.readInt();
                aISearchSource = loadingIndicatorState;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                C24750yX.A0G(parcel, 0);
                TitleBarButtonSpec titleBarButtonSpec = new TitleBarButtonSpec();
                titleBarButtonSpec.A04 = -1;
                titleBarButtonSpec.A06 = parcel.readInt();
                titleBarButtonSpec.A09 = null;
                titleBarButtonSpec.A0L = C51T.A0L(parcel);
                titleBarButtonSpec.A0G = C51T.A0L(parcel);
                titleBarButtonSpec.A0A = parcel.readString();
                titleBarButtonSpec.A05 = parcel.readInt();
                titleBarButtonSpec.A0E = parcel.readString();
                titleBarButtonSpec.A01 = parcel.readInt();
                titleBarButtonSpec.A0C = parcel.readString();
                titleBarButtonSpec.A03 = parcel.readInt();
                titleBarButtonSpec.A02 = parcel.readInt();
                titleBarButtonSpec.A0N = C51T.A0L(parcel);
                titleBarButtonSpec.A04 = parcel.readInt();
                titleBarButtonSpec.A0P = C51T.A0L(parcel);
                titleBarButtonSpec.A0H = C51T.A0L(parcel);
                titleBarButtonSpec.A07 = parcel.readInt();
                titleBarButtonSpec.A08 = parcel.readInt();
                titleBarButtonSpec.A0K = C51T.A0L(parcel);
                titleBarButtonSpec.A0I = C51T.A0L(parcel);
                titleBarButtonSpec.A0O = C51T.A0L(parcel);
                titleBarButtonSpec.A0D = parcel.readString();
                titleBarButtonSpec.A0M = C51T.A0L(parcel);
                titleBarButtonSpec.A0J = C51T.A0L(parcel);
                titleBarButtonSpec.A00 = parcel.readInt();
                titleBarButtonSpec.A0B = parcel.readString();
                titleBarButtonSpec.A0F = parcel.readString();
                parcelable = titleBarButtonSpec;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                String strA15 = AbstractC165627oS.A15(parcel);
                Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Integer numA0W = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                ImmutableList immutableList = (ImmutableList) parcel.readSerializable();
                C24750yX.A0G(strA15, 1);
                WorkChatSubthreadMetadata workChatSubthreadMetadata = new WorkChatSubthreadMetadata();
                workChatSubthreadMetadata.A03 = strA15;
                workChatSubthreadMetadata.A02 = lA0a;
                workChatSubthreadMetadata.A01 = numA0W;
                workChatSubthreadMetadata.A00 = immutableList;
                parcelable = workChatSubthreadMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                String strA152 = AbstractC165627oS.A15(parcel);
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                WorkCommunity workCommunity = new WorkCommunity();
                workCommunity.A03 = strA152;
                workCommunity.A00 = string7;
                workCommunity.A02 = string8;
                workCommunity.A01 = string9;
                parcelable = workCommunity;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                WorkSyncGroupModelData workSyncGroupModelData = new WorkSyncGroupModelData();
                workSyncGroupModelData.A00 = ECI.A03(parcel, workSyncGroupModelData);
                if (parcel.readInt() == 0) {
                    workSyncGroupModelData.A04 = null;
                } else {
                    workSyncGroupModelData.A04 = parcel.readString();
                }
                workSyncGroupModelData.A02 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    workSyncGroupModelData.A05 = null;
                } else {
                    workSyncGroupModelData.A05 = parcel.readString();
                }
                workSyncGroupModelData.A03 = parcel.readInt() != 0 ? PgQ.values()[parcel.readInt()] : null;
                workSyncGroupModelData.A01 = parcel.readInt();
                fetchZeroOptinContentRequestResult = workSyncGroupModelData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                MessageFetchedXMAData messageFetchedXMAData = new MessageFetchedXMAData();
                messageFetchedXMAData.A00 = ECI.A0x(parcel, messageFetchedXMAData);
                messageFetchedXMAData.A01 = parcel.readString();
                fetchZeroOptinContentRequestResult = messageFetchedXMAData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                MessagePostAuthorItem messagePostAuthorItem = new MessagePostAuthorItem();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(messagePostAuthorItem);
                messagePostAuthorItem.A01 = parcel.readString();
                messagePostAuthorItem.A02 = parcel.readString();
                if (parcel.readInt() == 0) {
                    messagePostAuthorItem.A03 = null;
                } else {
                    messagePostAuthorItem.A03 = parcel.readString();
                }
                messagePostAuthorItem.A04 = parcel.readString();
                messagePostAuthorItem.A0A = ECI.A1X(parcel);
                if (parcel.readInt() == 0) {
                    messagePostAuthorItem.A05 = null;
                } else {
                    messagePostAuthorItem.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    messagePostAuthorItem.A00 = null;
                } else {
                    messagePostAuthorItem.A00 = (MessageFetchedXMAData) parcel.readParcelable(classLoaderA0Q2);
                }
                messagePostAuthorItem.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                messagePostAuthorItem.A07 = parcel.readString();
                messagePostAuthorItem.A08 = C18P.A0j(parcel);
                messagePostAuthorItem.A09 = parcel.readString();
                fetchZeroOptinContentRequestResult = messagePostAuthorItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                String strA153 = AbstractC165627oS.A15(parcel);
                if (parcel.readInt() == 0) {
                    num7 = null;
                } else {
                    String string10 = parcel.readString();
                    if (string10.equals("INLINE_FEEDBACK")) {
                        num7 = C0RG.A00;
                    } else if (string10.equals("MESSAGE_MENU")) {
                        num7 = C0RG.A01;
                    } else if (string10.equals("IMAGINED_FOR_YOU")) {
                        num7 = C0RG.A0C;
                    } else if (string10.equals("WRITE_WITH_AI")) {
                        num7 = C0RG.A0N;
                    } else if (string10.equals("MSGR_UNIVERSAL_SEARCH")) {
                        num7 = C0RG.A0Y;
                    } else if (string10.equals("MEMORY")) {
                        num7 = C0RG.A0j;
                    } else if (string10.equals("IGD_AI_SUMMARY")) {
                        num7 = C0RG.A0u;
                    } else {
                        if (!string10.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                            throw AnonymousClass001.A0L(string10);
                        }
                        num7 = C0RG.A15;
                    }
                }
                aISearchSource = new AiBotFeedbackParams(strA153, num7, parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                aISearchSource = new AiBotGetInfoModel(parcel.readInt() != 0 ? PhH.valueOf(parcel.readString()) : null, parcel.readInt() == 0 ? null : PhD.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                aISearchSource = new EditWithAiE2eeAttachment(ECJ.A0b(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                aISearchSource = new EditWithAiE2eeParams((EditWithAiE2eeAttachment) EditWithAiE2eeAttachment.CREATOR.createFromParcel(parcel), ECJ.A0b(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                String strA154 = AbstractC165627oS.A15(parcel);
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Uri uri = (Uri) C18O.A07(parcel, AiComposerPreviewMetadata.class);
                String string13 = parcel.readString();
                Integer numA0W2 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                if (string16.equals("DIGEST")) {
                    num6 = C0RG.A00;
                } else {
                    if (!string16.equals("LOOKUP")) {
                        throw AnonymousClass001.A0L(string16);
                    }
                    num6 = C0RG.A01;
                }
                aISearchSource = new AiComposerPreviewMetadata(uri, numA0W2, num6, strA154, string11, string12, string13, string14, string15);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                C24750yX.A0G(parcel, 0);
                Uri uri2 = (Uri) C18O.A07(parcel, AudioPromptMetadata.class);
                long j = parcel.readLong();
                WaveformData waveformData = (WaveformData) C18O.A07(parcel, AudioPromptMetadata.class);
                C24750yX.A0G(uri2, 1);
                AudioPromptMetadata audioPromptMetadata = new AudioPromptMetadata();
                audioPromptMetadata.A01 = uri2;
                audioPromptMetadata.A00 = j;
                audioPromptMetadata.A02 = waveformData;
                parcelable = audioPromptMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                C24750yX.A0G(parcel, 0);
                aISearchSource = new PhotoPromptMetadata((Photo) C18O.A07(parcel, PhotoPromptMetadata.class));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                ECH.A1B(parcel);
                aISearchSource = SkipInlineNuxMetadata.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                String strA155 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA155, 1);
                XmaPreviewMetadata xmaPreviewMetadata = new XmaPreviewMetadata();
                xmaPreviewMetadata.A00 = strA155;
                parcelable = xmaPreviewMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = new MessengerInAppBrowserLaunchParam();
                messengerInAppBrowserLaunchParam.A04 = (MessengerWebViewParams) C18O.A07(parcel, MessengerWebViewParams.class);
                messengerInAppBrowserLaunchParam.A0E = AnonymousClass001.A1N(parcel.readInt());
                messengerInAppBrowserLaunchParam.A03 = EnumC93794aH.valueOf(parcel.readString());
                messengerInAppBrowserLaunchParam.A0B = parcel.readString();
                messengerInAppBrowserLaunchParam.A0D = parcel.readString();
                messengerInAppBrowserLaunchParam.A0C = parcel.readString();
                messengerInAppBrowserLaunchParam.A06 = parcel.readString();
                messengerInAppBrowserLaunchParam.A05 = parcel.readString();
                messengerInAppBrowserLaunchParam.A07 = parcel.readString();
                messengerInAppBrowserLaunchParam.A0A = parcel.readString();
                messengerInAppBrowserLaunchParam.A08 = parcel.readString();
                messengerInAppBrowserLaunchParam.A09 = parcel.readString();
                messengerInAppBrowserLaunchParam.A00 = parcel.readBundle(C18O.A0Q(messengerInAppBrowserLaunchParam));
                messengerInAppBrowserLaunchParam.A0F = C18P.A1S(parcel);
                messengerInAppBrowserLaunchParam.A0G = parcel.readInt() != 0;
                messengerInAppBrowserLaunchParam.A02 = (ZonePolicy) C18O.A07(parcel, ZonePolicy.class);
                messengerInAppBrowserLaunchParam.A01 = (IabCommonTrait) C18O.A07(parcel, IabCommonTrait.class);
                fetchZeroOptinContentRequestResult = messengerInAppBrowserLaunchParam;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                String strA156 = AbstractC165627oS.A15(parcel);
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                if (string18.equals("POSITIVE")) {
                    num5 = C0RG.A00;
                } else {
                    if (!string18.equals("NEGATIVE")) {
                        throw AnonymousClass001.A0L(string18);
                    }
                    num5 = C0RG.A01;
                }
                aISearchSource = new BusinessResponseFeedbackParams(strA156, num5, string17);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CommunityCategory communityCategory = new CommunityCategory();
                AbstractC22353AkE.A1T(communityCategory);
                communityCategory.A00 = parcel.readLong();
                communityCategory.A01 = parcel.readString();
                fetchZeroOptinContentRequestResult = communityCategory;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                aISearchSource = new SendTamXMAMessageParams(parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), ECI.A01(parcel), parcel.readInt(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                LikeIconCustomizationPickerParams likeIconCustomizationPickerParams = new LikeIconCustomizationPickerParams();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(likeIconCustomizationPickerParams);
                likeIconCustomizationPickerParams.A00 = parcel.readInt();
                int i12 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i12);
                int iA023 = 0;
                while (iA023 < i12) {
                    iA023 = ECI.A02(parcel, EmojiSet.CREATOR, arrayListA0u6, iA023);
                }
                likeIconCustomizationPickerParams.A03 = ImmutableList.copyOf((Collection) arrayListA0u6);
                likeIconCustomizationPickerParams.A04 = AnonymousClass001.A1P(parcel.readInt(), 1);
                likeIconCustomizationPickerParams.A05 = C18P.A1T(parcel);
                likeIconCustomizationPickerParams.A02 = parcel.readInt() == 0 ? null : (Emoji) parcel.readParcelable(classLoaderA0Q3);
                likeIconCustomizationPickerParams.A06 = C18P.A1T(parcel);
                likeIconCustomizationPickerParams.A07 = C18P.A1T(parcel);
                likeIconCustomizationPickerParams.A08 = ECI.A1Z(parcel);
                likeIconCustomizationPickerParams.A01 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                fetchZeroOptinContentRequestResult = likeIconCustomizationPickerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                aISearchSource = new GenAIPromptContextMetadata(parcel.readInt() != 0 ? Boolean.valueOf(C18P.A1S(parcel)) : null, parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                String strA157 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA157, 1);
                MetaAiE2eeEntrypointMetadata metaAiE2eeEntrypointMetadata = new MetaAiE2eeEntrypointMetadata();
                metaAiE2eeEntrypointMetadata.A00 = strA157;
                parcelable = metaAiE2eeEntrypointMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (ECI.A01(parcel) == 0) {
                    linkedHashMapA0s = null;
                } else {
                    int i13 = parcel.readInt();
                    linkedHashMapA0s = AbstractC22352AkD.A0s(i13);
                    for (int i14 = 0; i14 != i13; i14++) {
                        String string19 = parcel.readString();
                        int i15 = parcel.readInt();
                        ArrayList arrayListA0u7 = AnonymousClass001.A0u(i15);
                        for (int i16 = 0; i16 != i15; i16++) {
                            int i17 = parcel.readInt();
                            LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(i17);
                            for (int i18 = 0; i18 != i17; i18++) {
                                linkedHashMapA0s2.put(parcel.readString(), parcel.readValue(PSIQueryDataMetadata.class.getClassLoader()));
                            }
                            arrayListA0u7.add(linkedHashMapA0s2);
                        }
                        linkedHashMapA0s.put(string19, arrayListA0u7);
                    }
                }
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                Long lA0a2 = parcel.readInt() != 0 ? C18O.A0a(parcel) : null;
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                C24750yX.A0J(string20, string21);
                PSIQueryDataMetadata pSIQueryDataMetadata = new PSIQueryDataMetadata();
                pSIQueryDataMetadata.A05 = linkedHashMapA0s;
                pSIQueryDataMetadata.A01 = string20;
                pSIQueryDataMetadata.A03 = string21;
                pSIQueryDataMetadata.A00 = lA0a2;
                pSIQueryDataMetadata.A02 = string22;
                pSIQueryDataMetadata.A04 = string23;
                parcelable = pSIQueryDataMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ThemeCustomizationPickerParams themeCustomizationPickerParams = new ThemeCustomizationPickerParams();
                if (ECI.A03(parcel, themeCustomizationPickerParams) == 0) {
                    themeCustomizationPickerParams.A02 = null;
                } else {
                    themeCustomizationPickerParams.A02 = (ThreadThemeInfo) ThreadThemeInfo.CREATOR.createFromParcel(parcel);
                }
                themeCustomizationPickerParams.A00 = parcel.readLong();
                int i19 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i19);
                int iA024 = 0;
                while (iA024 < i19) {
                    iA024 = ECI.A02(parcel, ThreadThemeInfo.CREATOR, arrayListA0u8, iA024);
                }
                themeCustomizationPickerParams.A03 = ImmutableList.copyOf((Collection) arrayListA0u8);
                themeCustomizationPickerParams.A01 = parcel.readInt() != 0 ? (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel) : null;
                fetchZeroOptinContentRequestResult = themeCustomizationPickerParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                MessengerExternalMediaResource messengerExternalMediaResource = new MessengerExternalMediaResource();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(messengerExternalMediaResource);
                messengerExternalMediaResource.A04 = parcel.readString();
                if (parcel.readInt() == 0) {
                    messengerExternalMediaResource.A05 = null;
                } else {
                    messengerExternalMediaResource.A05 = parcel.readString();
                }
                messengerExternalMediaResource.A00 = parcel.readLong();
                int i20 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i20);
                int iA025 = 0;
                while (iA025 < i20) {
                    iA025 = ECI.A02(parcel, MediaResource.CREATOR, arrayListA0u9, iA025);
                }
                messengerExternalMediaResource.A03 = ImmutableList.copyOf((Collection) arrayListA0u9);
                messengerExternalMediaResource.A06 = parcel.readString();
                messengerExternalMediaResource.A02 = parcel.readInt() != 0 ? (MediaResource) MediaResource.CREATOR.createFromParcel(parcel) : null;
                messengerExternalMediaResource.A01 = AbstractC36438HSt.A0R(parcel, classLoaderA0Q4);
                fetchZeroOptinContentRequestResult = messengerExternalMediaResource;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(parcel, 0);
                C03R c03r = (C03R) parcel.readSerializable();
                String string24 = parcel.readString();
                if (string24.equals("DATETIME")) {
                    num4 = C0RG.A00;
                } else if (string24.equals("LOCATION")) {
                    num4 = C0RG.A01;
                } else {
                    if (!string24.equals("PHONENUMBER")) {
                        throw AnonymousClass001.A0L(string24);
                    }
                    num4 = C0RG.A0C;
                }
                aISearchSource = new ContextualMessageEntity(num4, (Date) parcel.readSerializable(), c03r);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                MessengerCommunityThreadInitParamsMetadata messengerCommunityThreadInitParamsMetadata = new MessengerCommunityThreadInitParamsMetadata();
                AbstractC22353AkE.A1T(messengerCommunityThreadInitParamsMetadata);
                messengerCommunityThreadInitParamsMetadata.A00 = ECJ.A0b(parcel);
                fetchZeroOptinContentRequestResult = messengerCommunityThreadInitParamsMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                aISearchSource = new GalleryMediaItem(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                MessageMatchRange messageMatchRange = new MessageMatchRange();
                messageMatchRange.A00 = ECI.A03(parcel, messageMatchRange);
                messageMatchRange.A01 = parcel.readInt();
                fetchZeroOptinContentRequestResult = messageMatchRange;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                TextMentionRange textMentionRange = new TextMentionRange();
                textMentionRange.A03 = ECI.A0x(parcel, textMentionRange);
                int iA026 = 0;
                textMentionRange.A07 = AbstractC93754aD.A1R(parcel.readInt());
                textMentionRange.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    textMentionRange.A02 = null;
                } else {
                    textMentionRange.A02 = EnumC134246Ry.values()[parcel.readInt()];
                }
                textMentionRange.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                textMentionRange.A01 = parcel.readInt();
                textMentionRange.A05 = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i21 = parcel.readInt();
                while (iA026 < i21) {
                    iA026 = C18O.A02(parcel, hashSetA0x3, iA026);
                }
                textMentionRange.A06 = Collections.unmodifiableSet(hashSetA0x3);
                fetchZeroOptinContentRequestResult = textMentionRange;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ImmutableMap immutableMapA04 = C51T.A04(parcel);
                ParcelableSecondaryData parcelableSecondaryData = new ParcelableSecondaryData();
                parcelableSecondaryData.A00 = immutableMapA04;
                parcelable = parcelableSecondaryData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                PollDetails pollDetails = new PollDetails();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(pollDetails);
                int iA013 = 0;
                pollDetails.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                pollDetails.A0B = ECI.A1Y(parcel);
                pollDetails.A02 = parcel.readLong();
                pollDetails.A08 = parcel.readString();
                pollDetails.A07 = parcel.readInt() != 0 ? C18O.A0a(parcel) : null;
                pollDetails.A09 = C18P.A0j(parcel);
                pollDetails.A03 = parcel.readLong();
                pollDetails.A00 = parcel.readInt();
                pollDetails.A01 = parcel.readInt();
                int i22 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i22);
                int iA027 = 0;
                while (iA027 < i22) {
                    iA027 = C18O.A02(parcel, arrayListA0u10, iA027);
                }
                pollDetails.A04 = ImmutableList.copyOf((Collection) arrayListA0u10);
                int i23 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i23);
                int iA028 = 0;
                while (iA028 < i23) {
                    iA028 = C18O.A02(parcel, arrayListA0u11, iA028);
                }
                pollDetails.A05 = ImmutableList.copyOf((Collection) arrayListA0u11);
                int i24 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i24);
                while (iA013 < i24) {
                    iA013 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u12, iA013);
                }
                pollDetails.A06 = ImmutableList.copyOf((Collection) arrayListA0u12);
                fetchZeroOptinContentRequestResult = pollDetails;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                PollVoter pollVoter = new PollVoter();
                AbstractC22353AkE.A1T(pollVoter);
                pollVoter.A00 = parcel.readLong();
                pollVoter.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                pollVoter.A01 = parcel.readLong();
                pollVoter.A02 = parcel.readLong();
                pollVoter.A05 = C18P.A0j(parcel);
                pollVoter.A03 = parcel.readLong();
                fetchZeroOptinContentRequestResult = pollVoter;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData();
                contextualProfileLoggingData.A02 = ECI.A0x(parcel, contextualProfileLoggingData);
                contextualProfileLoggingData.A03 = parcel.readString();
                contextualProfileLoggingData.A04 = AbstractC93754aD.A1R(parcel.readInt());
                HashMap mapA0w = AnonymousClass001.A0w();
                int i25 = parcel.readInt();
                for (int i26 = 0; i26 < i25; i26++) {
                    mapA0w.put(parcel.readString(), parcel.readString());
                }
                contextualProfileLoggingData.A01 = ImmutableMap.copyOf((Map) mapA0w);
                contextualProfileLoggingData.A00 = parcel.readInt() == 0 ? null : (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                fetchZeroOptinContentRequestResult = contextualProfileLoggingData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                String strA158 = AbstractC165627oS.A15(parcel);
                if (strA158 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String string25 = parcel.readString();
                if (string25 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String string26 = parcel.readString();
                if (string26 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String string27 = parcel.readString();
                if (string27 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String string28 = parcel.readString();
                if (string28 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String string29 = parcel.readString();
                if (string29 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String string30 = parcel.readString();
                if (string30 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                String string31 = parcel.readString();
                if (string31 == null) {
                    throw AnonymousClass001.A0L("Required value was null.");
                }
                ProfileDirectorySummary profileDirectorySummary = new ProfileDirectorySummary();
                profileDirectorySummary.A03 = strA158;
                profileDirectorySummary.A02 = string25;
                profileDirectorySummary.A01 = string26;
                profileDirectorySummary.A07 = string27;
                profileDirectorySummary.A06 = string28;
                profileDirectorySummary.A04 = string29;
                profileDirectorySummary.A00 = string30;
                profileDirectorySummary.A05 = string31;
                parcelable = profileDirectorySummary;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                aISearchSource = new PromptArgs((ThreadKey) C18O.A07(parcel, PromptArgs.class), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readLong(), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                C24750yX.A0G(parcel, 0);
                ReactionSet reactionSet = new ReactionSet();
                Parcelable parcelableA07 = C18O.A07(parcel, ReactionSet.Metadata.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0O();
                }
                reactionSet.A03 = (ReactionSet.Metadata) parcelableA07;
                reactionSet.A01 = parcel.readInt();
                reactionSet.A00 = parcel.readInt();
                reactionSet.A02 = parcel.readInt();
                parcelable = reactionSet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                C24750yX.A0G(parcel, 0);
                ReactionSet.Metadata metadata = new ReactionSet.Metadata();
                String string32 = parcel.readString();
                metadata.A00 = string32 != null ? EnumC681738u.valueOf(string32) : EnumC681738u.A08;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                metadata.A01 = arrayListA0t;
                parcel.readList(arrayListA0t, Reaction.class.getClassLoader());
                parcelable = metadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                MessageReactor messageReactor = new MessageReactor();
                messageReactor.A04 = ECI.A0x(parcel, messageReactor);
                messageReactor.A05 = parcel.readString();
                messageReactor.A06 = parcel.readString();
                messageReactor.A00 = parcel.readLong();
                messageReactor.A07 = parcel.readString();
                messageReactor.A01 = parcel.readLong();
                messageReactor.A02 = parcel.readLong();
                messageReactor.A03 = parcel.readLong();
                fetchZeroOptinContentRequestResult = messageReactor;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                int iA014 = ECI.A01(parcel);
                int i27 = parcel.readInt();
                ReactionsBarColorStrategyParams reactionsBarColorStrategyParams = new ReactionsBarColorStrategyParams();
                reactionsBarColorStrategyParams.A00 = iA014;
                reactionsBarColorStrategyParams.A01 = i27;
                parcelable = reactionsBarColorStrategyParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                int iA015 = ECI.A01(parcel);
                LinkedHashSet linkedHashSet = new LinkedHashSet(iA015);
                int iA029 = 0;
                while (iA029 != iA015) {
                    iA029 = C18O.A02(parcel, linkedHashSet, iA029);
                }
                int i28 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i28);
                int iA016 = 0;
                while (iA016 != i28) {
                    iA016 = C18O.A01(parcel, ReactionsBarParams.class.getClassLoader(), arrayListA0u13, iA016);
                }
                int i29 = parcel.readInt();
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                if (string34.equals("NONE")) {
                    num3 = C0RG.A00;
                } else if (string34.equals(AbstractC22351AkC.A00(223))) {
                    num3 = C0RG.A01;
                } else if (string34.equals(AbstractC22351AkC.A00(388))) {
                    num3 = C0RG.A0C;
                } else {
                    if (!string34.equals(AbstractC22351AkC.A00(387))) {
                        throw AnonymousClass001.A0L(string34);
                    }
                    num3 = C0RG.A0N;
                }
                aISearchSource = new ReactionsBarParams((ReactionsBarColorStrategyParams) C18O.A07(parcel, ReactionsBarParams.class), num3, string33, (EnumMap) parcel.readSerializable(), arrayListA0u13, linkedHashSet, i29, parcel.readInt(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string35 = parcel.readString();
                boolean zA1S2 = C18P.A1S(parcel);
                String string36 = parcel.readString();
                Photo photo = (Photo) C18O.A07(parcel, Story.class);
                Long lA0b = ECJ.A0b(parcel);
                String string37 = parcel.readString();
                C18P.A1I(strA159, string35);
                Story story = new Story();
                story.A04 = strA159;
                story.A05 = string35;
                story.A06 = zA1S2;
                story.A02 = string36;
                story.A00 = photo;
                story.A01 = lA0b;
                story.A03 = string37;
                parcelable = story;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                aISearchSource = new TEEMessageForRequest(parcel.readLong(), AbstractC165627oS.A15(parcel), parcel.readInt(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                int iA017 = ECI.A01(parcel);
                EnumEntries enumEntries = ComposerFocusOnLoad.A00;
                aISearchSource = iA017 < enumEntries.size() ? enumEntries.get(iA017) : ComposerFocusOnLoad.A02;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                AttributionApp attributionApp = new AttributionApp();
                attributionApp.A00 = ECI.A0x(parcel, attributionApp);
                attributionApp.A01 = parcel.readString();
                attributionApp.A02 = parcel.readString();
                attributionApp.A03 = parcel.readString();
                fetchZeroOptinContentRequestResult = attributionApp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                aISearchSource = new WaveformData(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                C24750yX.A0G(parcel, 0);
                aISearchSource = new AIImagineMediaInfo(EnumC198359Yq.valueOf(parcel.readString()), ECJ.A0b(parcel), parcel.readString(), AnonymousClass001.A1N(parcel.readInt()), parcel.readInt() != 0);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                String strA1510 = AbstractC165627oS.A15(parcel);
                String string38 = parcel.readString();
                if (string38.equals("NONE")) {
                    num2 = C0RG.A00;
                } else {
                    if (!string38.equals(AbstractC93724aA.A00(838))) {
                        throw AnonymousClass001.A0L(string38);
                    }
                    num2 = C0RG.A01;
                }
                String string39 = parcel.readString();
                String string40 = parcel.readString();
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                ImmutableList immutableList2 = (ImmutableList) parcel.readSerializable();
                EnumC198319Ym enumC198319YmValueOf = parcel.readInt() == 0 ? null : EnumC198319Ym.valueOf(parcel.readString());
                Long lA0a3 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                EnumC142706lu enumC142706luValueOf = parcel.readInt() == 0 ? null : EnumC142706lu.valueOf(parcel.readString());
                EnumC142716lv enumC142716lvValueOf = parcel.readInt() == 0 ? null : EnumC142716lv.valueOf(parcel.readString());
                String string43 = parcel.readString();
                boolean zA1S3 = C18P.A1S(parcel);
                if (parcel.readInt() == 0) {
                    arrayListA0u2 = null;
                } else {
                    int i30 = parcel.readInt();
                    arrayListA0u2 = AnonymousClass001.A0u(i30);
                    int iA0210 = 0;
                    while (iA0210 != i30) {
                        iA0210 = ECI.A02(parcel, AIImagineMediaInfo.CREATOR, arrayListA0u2, iA0210);
                    }
                }
                aISearchSource = new BotResponseMetadata(enumC142706luValueOf, enumC198319YmValueOf, enumC142716lvValueOf, (PSIQueryPlan) (parcel.readInt() == 0 ? null : PSIQueryPlan.CREATOR.createFromParcel(parcel)), immutableList2, num2, parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), lA0a3, strA1510, string39, string40, string41, string42, string43, parcel.readString(), parcel.readString(), parcel.readString(), arrayListA0u2, zA1S3);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                C24750yX.A0G(parcel, 0);
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
                Long lA0a4 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Long lA0a5 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Integer numA0W3 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W4 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W5 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
                Integer numA0W6 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W7 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W8 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W9 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                String string44 = parcel.readString();
                C18P.A1I(arrayListCreateStringArrayList2, arrayListCreateStringArrayList3);
                C24750yX.A0G(string44, 13);
                PSIQueryPlan pSIQueryPlan = new PSIQueryPlan();
                pSIQueryPlan.A0B = arrayListCreateStringArrayList2;
                pSIQueryPlan.A0C = arrayListCreateStringArrayList3;
                pSIQueryPlan.A09 = lA0a4;
                pSIQueryPlan.A08 = lA0a5;
                pSIQueryPlan.A04 = numA0W3;
                pSIQueryPlan.A05 = numA0W4;
                pSIQueryPlan.A07 = numA0W5;
                pSIQueryPlan.A00 = dValueOf;
                pSIQueryPlan.A01 = numA0W6;
                pSIQueryPlan.A02 = numA0W7;
                pSIQueryPlan.A03 = numA0W8;
                pSIQueryPlan.A06 = numA0W9;
                pSIQueryPlan.A0A = string44;
                parcelable = pSIQueryPlan;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                C24750yX.A0G(parcel, 0);
                aISearchSource = new BusinessFeedbackMetadata(C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                Doc doc = new Doc();
                doc.A02 = (Uri) C18O.A07(parcel, doc.getClass());
                doc.A03 = parcel.readString();
                doc.A01 = parcel.readLong();
                doc.A04 = parcel.readString();
                doc.A00 = parcel.readInt();
                doc.A05 = parcel.readString();
                fetchZeroOptinContentRequestResult = doc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                Integer numA0W10 = ECI.A01(parcel) == 0 ? null : AbstractC93744aC.A0W(parcel);
                HighlightsTabBirthdayReplyMetadata highlightsTabBirthdayReplyMetadata = new HighlightsTabBirthdayReplyMetadata();
                highlightsTabBirthdayReplyMetadata.A00 = numA0W10;
                parcelable = highlightsTabBirthdayReplyMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                aISearchSource = new ImagineMetadata(CKZ.valueOf(AbstractC165627oS.A15(parcel)));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                int iA018 = ECI.A01(parcel);
                LinkedHashMap linkedHashMapA0s3 = AbstractC22352AkD.A0s(iA018);
                for (int i31 = 0; i31 != iA018; i31++) {
                    Serializable serializable = parcel.readSerializable();
                    int i32 = parcel.readInt();
                    ArrayList arrayListA0u14 = AnonymousClass001.A0u(i32);
                    int iA019 = 0;
                    while (iA019 != i32) {
                        iA019 = C18O.A01(parcel, InlineEntityMetadata.class.getClassLoader(), arrayListA0u14, iA019);
                    }
                    linkedHashMapA0s3.put(serializable, arrayListA0u14);
                }
                aISearchSource = new InlineEntityMetadata(linkedHashMapA0s3, parcel.readInt() != 0);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                ECH.A1B(parcel);
                aISearchSource = UndefinedEntity.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                String strA1511 = AbstractC165627oS.A15(parcel);
                String string45 = parcel.readString();
                String string46 = parcel.readString();
                String string47 = parcel.readString();
                Integer numA0W11 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                PhD phDValueOf = parcel.readInt() == 0 ? null : PhD.valueOf(parcel.readString());
                PhH phHValueOf = parcel.readInt() != 0 ? PhH.valueOf(parcel.readString()) : null;
                C24750yX.A0G(strA1511, 1);
                AiBotGetInfoEntity aiBotGetInfoEntity = new AiBotGetInfoEntity();
                aiBotGetInfoEntity.A05 = strA1511;
                aiBotGetInfoEntity.A06 = string45;
                aiBotGetInfoEntity.A03 = string46;
                aiBotGetInfoEntity.A04 = string47;
                aiBotGetInfoEntity.A02 = numA0W11;
                aiBotGetInfoEntity.A01 = phDValueOf;
                aiBotGetInfoEntity.A00 = phHValueOf;
                parcelable = aiBotGetInfoEntity;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                String strA1512 = AbstractC165627oS.A15(parcel);
                AiBotSubscriptionsEntity aiBotSubscriptionsEntity = new AiBotSubscriptionsEntity();
                aiBotSubscriptionsEntity.A00 = strA1512;
                parcelable = aiBotSubscriptionsEntity;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                C24750yX.A0G(parcel, 0);
                aISearchSource = new ContextualMessageInlineEntity((ContextualMessageEntity) C18O.A07(parcel, ContextualMessageInlineEntity.class));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                String strA1513 = AbstractC165627oS.A15(parcel);
                if (parcel.readInt() == 0) {
                    arrayListA0u = null;
                } else {
                    int i33 = parcel.readInt();
                    arrayListA0u = AnonymousClass001.A0u(i33);
                    for (int i34 = 0; i34 != i33; i34++) {
                        arrayListA0u.add(parcel.readSerializable());
                    }
                }
                aISearchSource = new AiBotThreadSurfingEntity(strA1513, arrayListA0u);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                String strA1514 = AbstractC165627oS.A15(parcel);
                String string48 = parcel.readString();
                String string49 = parcel.readString();
                if (string49.equals("NONE")) {
                    num = C0RG.A00;
                } else {
                    if (!string49.equals("XMA_WEB_URL")) {
                        throw AnonymousClass001.A0L(string49);
                    }
                    num = C0RG.A01;
                }
                aISearchSource = new MustacheActionMetadata(strA1514, num, string48);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                C24750yX.A0G(parcel, 0);
                aISearchSource = new NoteMetadata((C190878yk) parcel.readValue(NoteMetadata.class.getClassLoader()));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                RefreshableMedia refreshableMedia = new RefreshableMedia();
                if (ECI.A03(parcel, refreshableMedia) == 0) {
                    refreshableMedia.A00 = null;
                } else {
                    refreshableMedia.A00 = C18O.A0a(parcel);
                }
                refreshableMedia.A01 = parcel.readInt() != 0 ? parcel.readString() : null;
                refreshableMedia.A02 = C18P.A0j(parcel);
                fetchZeroOptinContentRequestResult = refreshableMedia;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                String strA1515 = AbstractC165627oS.A15(parcel);
                String string50 = parcel.readString();
                String string51 = parcel.readString();
                StoryReplyMetadata storyReplyMetadata = new StoryReplyMetadata();
                storyReplyMetadata.A01 = strA1515;
                storyReplyMetadata.A00 = string50;
                storyReplyMetadata.A02 = string51;
                parcelable = storyReplyMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                aISearchSource = new WearablesAttributionMessageMetadata(ECI.A01(parcel), parcel.readString(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                aISearchSource = new AISearchSource(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                String strA1516 = AbstractC165627oS.A15(parcel);
                C9DD c9dd = strA1516 == null ? null : new C9DD(C18N.A18(strA1516));
                XmaContentLoggingMetadata xmaContentLoggingMetadata = new XmaContentLoggingMetadata();
                xmaContentLoggingMetadata.A00 = c9dd;
                parcelable = xmaContentLoggingMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                FullScreenPhotoParams fullScreenPhotoParams = new FullScreenPhotoParams();
                fullScreenPhotoParams.A05 = AnonymousClass001.A1P(ECI.A03(parcel, fullScreenPhotoParams), 1);
                fullScreenPhotoParams.A06 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    fullScreenPhotoParams.A00 = null;
                } else {
                    fullScreenPhotoParams.A00 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                }
                fullScreenPhotoParams.A01 = parcel.readString();
                fullScreenPhotoParams.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                fullScreenPhotoParams.A03 = parcel.readString();
                fullScreenPhotoParams.A07 = ECI.A1Z(parcel);
                fullScreenPhotoParams.A04 = C18P.A0j(parcel);
                fetchZeroOptinContentRequestResult = fullScreenPhotoParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                GradientBackground gradientBackground = new GradientBackground();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(gradientBackground);
                int i35 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i35);
                int iA0110 = 0;
                while (iA0110 < i35) {
                    iA0110 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u15, iA0110);
                }
                gradientBackground.A02 = ImmutableList.copyOf((Collection) arrayListA0u15);
                gradientBackground.A00 = parcel.readInt();
                gradientBackground.A01 = parcel.readInt();
                fetchZeroOptinContentRequestResult = gradientBackground;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                GradientParams gradientParams = new GradientParams();
                int iA032 = ECI.A03(parcel, gradientParams);
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(iA032);
                int iA0211 = 0;
                while (iA0211 < iA032) {
                    iA0211 = C18O.A02(parcel, arrayListA0u16, iA0211);
                }
                gradientParams.A05 = ImmutableList.copyOf((Collection) arrayListA0u16);
                gradientParams.A00 = parcel.readFloat();
                gradientParams.A01 = parcel.readFloat();
                int i36 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i36);
                for (int i37 = 0; i37 < i36; i37++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u17);
                }
                gradientParams.A06 = ImmutableList.copyOf((Collection) arrayListA0u17);
                gradientParams.A02 = parcel.readFloat();
                gradientParams.A03 = parcel.readFloat();
                gradientParams.A04 = parcel.readFloat();
                gradientParams.A07 = parcel.readString();
                fetchZeroOptinContentRequestResult = gradientParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                ThreadThemePayload threadThemePayload = new ThreadThemePayload();
                AbstractC22353AkE.A1T(threadThemePayload);
                threadThemePayload.A00 = parcel.readLong();
                threadThemePayload.A02 = parcel.readString();
                threadThemePayload.A01 = parcel.readLong();
                threadThemePayload.A03 = parcel.readString();
                fetchZeroOptinContentRequestResult = threadThemePayload;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                ThreadThemeReactionAssetInfo threadThemeReactionAssetInfo = new ThreadThemeReactionAssetInfo();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(threadThemeReactionAssetInfo);
                threadThemeReactionAssetInfo.A03 = parcel.readString();
                if (parcel.readInt() == 0) {
                    threadThemeReactionAssetInfo.A00 = null;
                } else {
                    threadThemeReactionAssetInfo.A00 = (Uri) parcel.readParcelable(classLoaderA0Q7);
                }
                threadThemeReactionAssetInfo.A01 = parcel.readInt() != 0 ? (Uri) parcel.readParcelable(classLoaderA0Q7) : null;
                threadThemeReactionAssetInfo.A04 = parcel.readString();
                threadThemeReactionAssetInfo.A02 = AbstractC36438HSt.A0R(parcel, classLoaderA0Q7);
                fetchZeroOptinContentRequestResult = threadThemeReactionAssetInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                ZeroIndicatorData zeroIndicatorData = new ZeroIndicatorData();
                zeroIndicatorData.A03 = parcel.readString();
                zeroIndicatorData.A04 = parcel.readString();
                zeroIndicatorData.A02 = parcel.readString();
                zeroIndicatorData.A00 = parcel.readString();
                zeroIndicatorData.A01 = parcel.readString();
                fetchZeroOptinContentRequestResult = zeroIndicatorData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                FetchZeroDualTokenRequestParams fetchZeroDualTokenRequestParams = new FetchZeroDualTokenRequestParams(parcel);
                fetchZeroDualTokenRequestParams.A03 = AnonymousClass001.A1N(parcel.readByte());
                fetchZeroDualTokenRequestParams.A04 = parcel.readByte() != 0;
                fetchZeroDualTokenRequestParams.A00 = parcel.readString();
                fetchZeroDualTokenRequestParams.A01 = parcel.readString();
                fetchZeroDualTokenRequestParams.A02 = parcel.readString();
                aISearchSource = fetchZeroDualTokenRequestParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                FetchZeroIndicatorRequestParams fetchZeroIndicatorRequestParams = new FetchZeroIndicatorRequestParams(parcel);
                fetchZeroIndicatorRequestParams.A00 = parcel.readString();
                fetchZeroOptinContentRequestResult = fetchZeroIndicatorRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                FetchZeroInterstitialContentParams fetchZeroInterstitialContentParams = new FetchZeroInterstitialContentParams(parcel);
                fetchZeroInterstitialContentParams.A01 = parcel.readString();
                fetchZeroInterstitialContentParams.A02 = parcel.readString();
                fetchZeroInterstitialContentParams.A00 = parcel.readString();
                fetchZeroOptinContentRequestResult = fetchZeroInterstitialContentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                aISearchSource = new FetchZeroInterstitialEligibilityParams(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                FetchZeroOptinContentRequestParams fetchZeroOptinContentRequestParams = new FetchZeroOptinContentRequestParams(parcel);
                fetchZeroOptinContentRequestParams.A00 = parcel.readString();
                fetchZeroOptinContentRequestResult = fetchZeroOptinContentRequestParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                ZeroOptinParams zeroOptinParams = new ZeroOptinParams(parcel);
                zeroOptinParams.A00 = parcel.readString();
                fetchZeroOptinContentRequestResult = zeroOptinParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                aISearchSource = new ZeroOptoutParams(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                FetchZeroInterstitialContentResult fetchZeroInterstitialContentResult = new FetchZeroInterstitialContentResult();
                fetchZeroInterstitialContentResult.mTitle = parcel.readString();
                fetchZeroInterstitialContentResult.mSubTitle = parcel.readString();
                fetchZeroInterstitialContentResult.mDescriptionText = parcel.readString();
                fetchZeroInterstitialContentResult.mImageUrl = C0C4.A04(parcel.readString());
                fetchZeroInterstitialContentResult.mShouldUseDefaultImage = AnonymousClass001.A1N(parcel.readByte());
                fetchZeroInterstitialContentResult.mFacepileText = parcel.readString();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                parcel.readStringList(arrayListA0t2);
                fetchZeroInterstitialContentResult.mProfilePictureUrls = ImmutableList.copyOf((Collection) arrayListA0t2);
                fetchZeroInterstitialContentResult.mDetailText = parcel.readString();
                fetchZeroInterstitialContentResult.mClickableLinkText = parcel.readString();
                fetchZeroInterstitialContentResult.mClickableLinkUrl = C0C4.A04(parcel.readString());
                fetchZeroInterstitialContentResult.mPrimaryButtonText = parcel.readString();
                fetchZeroInterstitialContentResult.mPrimaryButtonIntentUrl = parcel.readString();
                fetchZeroInterstitialContentResult.mPrimaryButtonStep = parcel.readString();
                fetchZeroInterstitialContentResult.mPrimaryButtonAction = parcel.readString();
                fetchZeroInterstitialContentResult.mSecondaryButtonText = parcel.readString();
                fetchZeroInterstitialContentResult.mSecondaryButtonIntentUrl = parcel.readString();
                fetchZeroInterstitialContentResult.mSecondaryButtonStep = parcel.readString();
                fetchZeroInterstitialContentResult.mSecondaryButtonAction = parcel.readString();
                fetchZeroInterstitialContentResult.mSecondaryButtonOverrideBackOnly = parcel.readByte() != 0;
                fetchZeroInterstitialContentResult.mCampaignTokenToRefreshType = parcel.readString();
                fetchZeroOptinContentRequestResult = fetchZeroInterstitialContentResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                FetchZeroInterstitialEligibilityResult fetchZeroInterstitialEligibilityResult = new FetchZeroInterstitialEligibilityResult();
                fetchZeroInterstitialEligibilityResult.mCampaignId = parcel.readString();
                fetchZeroInterstitialEligibilityResult.mType = parcel.readString();
                fetchZeroInterstitialEligibilityResult.mTtl = parcel.readInt();
                fetchZeroInterstitialEligibilityResult.mDelayInterval = parcel.readInt();
                fetchZeroOptinContentRequestResult = fetchZeroInterstitialEligibilityResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                FetchZeroOptinContentRequestResult fetchZeroOptinContentRequestResult2 = new FetchZeroOptinContentRequestResult();
                fetchZeroOptinContentRequestResult2.mTitle = parcel.readString();
                fetchZeroOptinContentRequestResult2.mDescriptionText = parcel.readString();
                fetchZeroOptinContentRequestResult2.mLogoUrl = C0C4.A04(parcel.readString());
                fetchZeroOptinContentRequestResult2.mFriendsText = parcel.readString();
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                parcel.readStringList(arrayListA0t3);
                fetchZeroOptinContentRequestResult2.mProfilePictureUrls = ImmutableList.copyOf((Collection) arrayListA0t3);
                fetchZeroOptinContentRequestResult2.mLegalDisclaimerText = parcel.readString();
                fetchZeroOptinContentRequestResult2.mLearnMoreText = parcel.readString();
                fetchZeroOptinContentRequestResult2.mLearnMoreUrl = C0C4.A04(parcel.readString());
                fetchZeroOptinContentRequestResult2.mOptinDeclineTitle = parcel.readString();
                fetchZeroOptinContentRequestResult2.mOptinDeclineConfirmText = parcel.readString();
                fetchZeroOptinContentRequestResult2.mOptinDeclineButtonConfirmText = parcel.readString();
                fetchZeroOptinContentRequestResult2.mOptinDeclineButtonCancelText = parcel.readString();
                fetchZeroOptinContentRequestResult2.mOptinConfirmButtonText = parcel.readString();
                fetchZeroOptinContentRequestResult2.mOptinDeclineButtonText = parcel.readString();
                fetchZeroOptinContentRequestResult = fetchZeroOptinContentRequestResult2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aISearchSource = fetchZeroOptinContentRequestResult;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2115$t) {
            case 0:
                return new DoodleLineMetadata[i];
            case 1:
                return new MotionEffectGLConfig[i];
            case 2:
                return new MsqrdGLConfig[i];
            case 3:
                return new TransformFunction[i];
            case 4:
                return new TransformStatusNode[i];
            case 5:
                return new PersistedGLRenderer[i];
            case 6:
                return new VideoTranscodeProfileLevelParams[i];
            case 7:
                return new SphericalMetadata[i];
            case 8:
                return new AppLinkDeviceConnectionStatus[i];
            case 9:
                return new AppLinkDeviceHardwareState[i];
            case 10:
                return new AppLinkDeviceMountState[i];
            case 11:
                return new AppLinkDevicePeakPowerState[i];
            case 12:
                return new AppLinkDeviceVideoCallingWifiDirectPeakPowerThrottlingInfo[i];
            case 13:
                return new CustomDeviceInfo.MockDevice[i];
            case 14:
                return new CustomDeviceInfo.WiredDevice[i];
            case 15:
                return new DeviceRecord[i];
            case 16:
                return new CheckedImageButton.SavedState[i];
            case 17:
                return new LoadingIndicatorState[i];
            case 18:
                return new TitleBarButtonSpec[i];
            case 19:
                return new WorkChatSubthreadMetadata[i];
            case 20:
                return new WorkCommunity[i];
            case 21:
                return new WorkSyncGroupModelData[i];
            case 22:
                return new MessageFetchedXMAData[i];
            case 23:
                return new MessagePostAuthorItem[i];
            case 24:
                return new AiBotFeedbackParams[i];
            case 25:
                return new AiBotGetInfoModel[i];
            case 26:
                return new EditWithAiE2eeAttachment[i];
            case 27:
                return new EditWithAiE2eeParams[i];
            case 28:
                return new AiComposerPreviewMetadata[i];
            case 29:
                return new AudioPromptMetadata[i];
            case 30:
                return new PhotoPromptMetadata[i];
            case 31:
                return new SkipInlineNuxMetadata[i];
            case 32:
                return new XmaPreviewMetadata[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new MessengerInAppBrowserLaunchParam[i];
            case 34:
                return new BusinessResponseFeedbackParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new CommunityCategory[i];
            case 36:
                return new SendTamXMAMessageParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new LikeIconCustomizationPickerParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new GenAIPromptContextMetadata[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MetaAiE2eeEntrypointMetadata[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new PSIQueryDataMetadata[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new ThemeCustomizationPickerParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new MessengerExternalMediaResource[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new ContextualMessageEntity[i];
            case 44:
                return new MessengerCommunityThreadInitParamsMetadata[i];
            case 45:
                return new GalleryMediaItem[i];
            case 46:
                return new MessageMatchRange[i];
            case 47:
                return new TextMentionRange[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new ParcelableSecondaryData[i];
            case 49:
                return new PollDetails[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new PollVoter[i];
            case 51:
                return new ContextualProfileLoggingData[i];
            case 52:
                return new ProfileDirectorySummary[i];
            case 53:
                return new PromptArgs[i];
            case 54:
                return new ReactionSet[i];
            case 55:
                return new ReactionSet.Metadata[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new MessageReactor[i];
            case 57:
                return new ReactionsBarColorStrategyParams[i];
            case 58:
                return new ReactionsBarParams[i];
            case 59:
                return new Story[i];
            case 60:
                return new TEEMessageForRequest[i];
            case 61:
                return new ComposerFocusOnLoad[i];
            case 62:
                return new AttributionApp[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new WaveformData[i];
            case 64:
                return new AIImagineMediaInfo[i];
            case 65:
                return new BotResponseMetadata[i];
            case 66:
                return new PSIQueryPlan[i];
            case 67:
                return new BusinessFeedbackMetadata[i];
            case 68:
                return new Doc[i];
            case 69:
                return new HighlightsTabBirthdayReplyMetadata[i];
            case 70:
                return new ImagineMetadata[i];
            case 71:
                return new InlineEntityMetadata[i];
            case 72:
                return new UndefinedEntity[i];
            case 73:
                return new AiBotGetInfoEntity[i];
            case 74:
                return new AiBotSubscriptionsEntity[i];
            case 75:
                return new ContextualMessageInlineEntity[i];
            case 76:
                return new AiBotThreadSurfingEntity[i];
            case 77:
                return new MustacheActionMetadata[i];
            case 78:
                return new NoteMetadata[i];
            case 79:
                return new RefreshableMedia[i];
            case 80:
                return new StoryReplyMetadata[i];
            case 81:
                return new WearablesAttributionMessageMetadata[i];
            case 82:
                return new AISearchSource[i];
            case 83:
                return new XmaContentLoggingMetadata[i];
            case 84:
                return new FullScreenPhotoParams[i];
            case 85:
                return new GradientBackground[i];
            case 86:
                return new GradientParams[i];
            case 87:
                return new ThreadThemePayload[i];
            case 88:
                return new ThreadThemeReactionAssetInfo[i];
            case 89:
                return new ZeroIndicatorData[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new FetchZeroDualTokenRequestParams[i];
            case 91:
                return new FetchZeroIndicatorRequestParams[i];
            case 92:
                return new FetchZeroInterstitialContentParams[i];
            case 93:
                return new FetchZeroInterstitialEligibilityParams[i];
            case 94:
                return new FetchZeroOptinContentRequestParams[i];
            case 95:
                return new ZeroOptinParams[i];
            case 96:
                return new ZeroOptoutParams[i];
            case 97:
                return new FetchZeroInterstitialContentResult[i];
            case 98:
                return new FetchZeroInterstitialEligibilityResult[i];
            case 99:
                return new FetchZeroOptinContentRequestResult[i];
            default:
                return C18N.A1Z();
        }
    }
}
