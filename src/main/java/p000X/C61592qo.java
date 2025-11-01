package p000X;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.auth.credentials.UserTokenCredentials;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.dsp.core.ColorData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.communitymessaging.communitycontainers.model.SingleUnreadCommunityChannelMetadata;
import com.facebook.messaging.communitymessaging.communitynotificationsettings.threadsummary.model.CommunityMutedMetadata;
import com.facebook.messaging.communitymessaging.enablement.threadsummary.model.CommunityEnablementMetadata;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.communitymessaging.selectivesync.threadlist.eventhandler.SelectiveSyncThreadListHandler$SavedSyncStateData;
import com.facebook.messaging.communitymessaging.takedown.threadsummary.model.CommunityTakeDownMetadata;
import com.facebook.messaging.communitymessaging.threadfull.model.ThreadFullnessState;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.inbox.impressiontracker.model.InboxSourceLoggingData;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.AttachmentImageMap;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageBucketLooperLoggingItem;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.surfaceoptions.model.MigUpButtonConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.threadview.surfaceoptions.model.UpButtonConfig;
import com.facebook.messaging.tray.model.metadata.montage.TrayListItemMontageMetadata;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotePromptsMetadata;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteMentionEntry;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserEmailAddress;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.UserMsysPkIdentifier;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.user.profilepic.ProfilePicUriWithFilePath;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.businessthreadinitiator.BusinessThreadInitiatorMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ephemeralitytype.EphemeralityTypeMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.invitestatus.CommunityInviteStatusMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.limitsharing.LimitSharingMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.marketplace.trustsignal.ratings.MarketplaceRatingsMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.marketplace.trustsignal.responsiveness.MarketplaceBuyerResponsivenessMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import com.facebook.xapp.messaging.participant.verified.threadsummary.metadata.VerifiedAttributionMetadata;
import com.facebook.xapp.messaging.threadlist.snippetattribution.threadsummary.metadata.SnippetAttributionMetadata;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.zero.common.ZeroToken;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.zzk;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.2qo */
/* loaded from: classes2.dex */
public final class C61592qo implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f90$t;

    public C61592qo(int i) {
        this.f90$t = i;
    }

    @NeverInline
    public static final TrayListItemNotePromptsMetadata A00(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = TrayListItemNotePromptsMetadata.CREATOR;
        NotePrompt notePrompt = (NotePrompt) C18O.A07(parcel, TrayListItemNotePromptsMetadata.class);
        C24750yX.A0G(notePrompt, 1);
        TrayListItemNotePromptsMetadata trayListItemNotePromptsMetadata = new TrayListItemNotePromptsMetadata();
        trayListItemNotePromptsMetadata.A00 = notePrompt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return trayListItemNotePromptsMetadata;
    }

    @NeverInline
    public static final MarketplaceRatingsMetadata A01(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = MarketplaceRatingsMetadata.CREATOR;
        double d = parcel.readDouble();
        int i = parcel.readInt();
        MarketplaceRatingsMetadata marketplaceRatingsMetadata = new MarketplaceRatingsMetadata();
        marketplaceRatingsMetadata.A00 = d;
        marketplaceRatingsMetadata.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return marketplaceRatingsMetadata;
    }

    @NeverInline
    public static final MarketplaceBuyerResponsivenessMetadata A02(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = MarketplaceBuyerResponsivenessMetadata.CREATOR;
        double d = parcel.readDouble();
        int i = parcel.readInt();
        MarketplaceBuyerResponsivenessMetadata marketplaceBuyerResponsivenessMetadata = new MarketplaceBuyerResponsivenessMetadata();
        marketplaceBuyerResponsivenessMetadata.A00 = d;
        marketplaceBuyerResponsivenessMetadata.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return marketplaceBuyerResponsivenessMetadata;
    }

    @NeverInline
    public static final SnippetAttributionMetadata A03(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        Parcelable.Creator creator = SnippetAttributionMetadata.CREATOR;
        String string = parcel.readString();
        C24750yX.A0G(string, 1);
        SnippetAttributionMetadata snippetAttributionMetadata = new SnippetAttributionMetadata();
        snippetAttributionMetadata.A00 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return snippetAttributionMetadata;
    }

    public static Object A04(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        long j = parcel.readLong();
        long j2 = parcel.readLong();
        Emoji emoji = (Emoji) C18O.A07(parcel, Note.class);
        String string = parcel.readString();
        Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
        long j3 = parcel.readLong();
        float f = parcel.readFloat();
        long j4 = parcel.readLong();
        boolean zA1S = C18P.A1S(parcel);
        boolean zA1S2 = C18P.A1S(parcel);
        double d = parcel.readDouble();
        String string2 = parcel.readString();
        NoteTypeEnum noteTypeEnum = (NoteTypeEnum) NoteTypeEnum.CREATOR.createFromParcel(parcel);
        long j5 = parcel.readLong();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        long j6 = parcel.readLong();
        String string6 = parcel.readString();
        long j7 = parcel.readLong();
        long j8 = parcel.readLong();
        boolean zA1S3 = C18P.A1S(parcel);
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        for (int i2 = 0; i2 != i; i2++) {
            arrayListA0u.add(NoteMentionEntry.CREATOR.createFromParcel(parcel));
        }
        LightweightInteractions lightweightInteractions = (LightweightInteractions) (parcel.readInt() == 0 ? null : LightweightInteractions.CREATOR.createFromParcel(parcel));
        boolean zA1S4 = C18P.A1S(parcel);
        Note note = new Note((GIFMetadata) (parcel.readInt() == 0 ? null : GIFMetadata.CREATOR.createFromParcel(parcel)), lightweightInteractions, noteTypeEnum, (NotePresentation) C18O.A07(parcel, Note.class), emoji, (Capabilities) C18O.A07(parcel, Note.class), lA0a, string, string2, string3, string4, string5, string6, arrayListA0u, d, f, j, j2, j3, j4, j5, j6, j7, j8, zA1S, zA1S2, zA1S3, zA1S4, C18P.A1S(parcel));
        synchronized (AnonymousClass085.A00) {
        }
        return note;
    }

    public static Object A05(Parcel parcel) {
        Integer num;
        C24750yX.A0G(parcel, 0);
        String string = parcel.readString();
        if (parcel.readInt() == 0) {
            num = null;
        } else {
            String string2 = parcel.readString();
            if (string2.equals("THREAD_LIST")) {
                num = C0RG.A00;
            } else if (string2.equals("SEE_MORE")) {
                num = C0RG.A01;
            } else if (string2.equals("PLATFORM_TAB")) {
                num = C0RG.A0C;
            } else if (string2.equals("PLATFORM_TAB_CATEGORY")) {
                num = C0RG.A0N;
            } else if (string2.equals("DISCOVER_TAB_M4")) {
                num = C0RG.A0Y;
            } else if (string2.equals("GROUPS_TAB")) {
                num = C0RG.A0j;
            } else if (string2.equals("WORKCHAT_DISCOVERY_TAB")) {
                num = C0RG.A0u;
            } else if (string2.equals("MORE_DRAWER_BROWSE")) {
                num = C0RG.A15;
            } else if (string2.equals("RECENT_THREAD_LIST")) {
                num = C0RG.A1G;
            } else if (string2.equals("BUSINESS_TAB")) {
                num = C0RG.A1O;
            } else if (string2.equals("MESSAGE_REQUEST_LIST")) {
                num = C0RG.A02;
            } else if (string2.equals("FILTERED_REQUEST_LIST")) {
                num = C0RG.A03;
            } else {
                if (!string2.equals("FOLDER_THREAD_LIST")) {
                    throw AnonymousClass001.A0L(string2);
                }
                num = C0RG.A04;
            }
        }
        InboxSourceLoggingData inboxSourceLoggingData = new InboxSourceLoggingData(string, num, parcel.readString());
        synchronized (AnonymousClass085.A00) {
        }
        return inboxSourceLoggingData;
    }

    public static Object A06(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        UserKey userKey = (UserKey) C18O.A07(parcel, UserKey.class);
        if (userKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MontageBucketKey montageBucketKey = (MontageBucketKey) C18O.A07(parcel, MontageBucketKey.class);
        if (montageBucketKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MontageCard montageCard = (MontageCard) C18O.A07(parcel, MontageCard.class);
        if (montageCard == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListA03 = C51T.A03(parcel, MontageUser.class);
        String string = parcel.readString();
        boolean zA0L = C51T.A0L(parcel);
        boolean zA0L2 = C51T.A0L(parcel);
        int i = parcel.readInt();
        MontageBucketLooperLoggingItem montageBucketLooperLoggingItem = (MontageBucketLooperLoggingItem) C18O.A07(parcel, MontageBucketLooperLoggingItem.class);
        int i2 = parcel.readInt();
        MontageBucketPreview montageBucketPreview = new MontageBucketPreview(montageBucketKey, montageBucketLooperLoggingItem, montageCard, userKey, immutableListA03, AbstractC70523Lj.A00(String.valueOf(parcel.readInt())), string, parcel.readString(), parcel.readString(), i, i2, zA0L, zA0L2, C51T.A0L(parcel), C51T.A0L(parcel), C51T.A0L(parcel));
        synchronized (AnonymousClass085.A00) {
        }
        return montageBucketPreview;
    }

    public static Object A07(Parcel parcel) {
        VideoData videoData = new VideoData();
        videoData.A08 = parcel.readInt();
        videoData.A05 = parcel.readInt();
        videoData.A07 = parcel.readInt();
        videoData.A03 = parcel.readInt();
        videoData.A02 = parcel.readInt();
        videoData.A06 = parcel.readInt();
        videoData.A0D = EnumC55022cq.valueOf(parcel.readString());
        videoData.A0B = (Uri) C18O.A07(parcel, Uri.class);
        videoData.A0G = parcel.readString();
        videoData.A0C = (Uri) C18O.A07(parcel, Uri.class);
        videoData.A0A = (Uri) C18O.A07(parcel, Uri.class);
        videoData.A0F = parcel.readString();
        videoData.A01 = parcel.readInt();
        videoData.A04 = parcel.readInt();
        videoData.A00 = parcel.readInt();
        videoData.A09 = (Uri) C18O.A07(parcel, Uri.class);
        videoData.A0E = parcel.readString();
        synchronized (AnonymousClass085.A00) {
        }
        return videoData;
    }

    public static Object A08(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = new MultiSelectBroadcastReceiver$BulkActionsConfig(parcel.readInt(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
        synchronized (AnonymousClass085.A00) {
        }
        return multiSelectBroadcastReceiver$BulkActionsConfig;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Object msysThreadTypeMetadata;
        switch (this.f90$t) {
            case 0:
                LinearLayoutManager.SavedState savedState = new LinearLayoutManager.SavedState();
                savedState.A01 = parcel.readInt();
                savedState.A00 = parcel.readInt();
                savedState.A02 = parcel.readInt() == 1;
                msysThreadTypeMetadata = savedState;
                break;
            case 1:
                msysThreadTypeMetadata = new SwipeRefreshLayout.SavedState(parcel);
                break;
            case 2:
                msysThreadTypeMetadata = new UserTokenCredentials(parcel.readString(), parcel.readString());
                break;
            case 3:
                C24750yX.A0G(parcel, 0);
                C19p c19p = (C19p) C272118f.A01(66011);
                String string = parcel.readString();
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                Object objA00 = c19p.A02.A00(string);
                C24750yX.A0K(objA00, "null cannot be cast to non-null type com.facebook.auth.usersession.manager.FbUserSessionImpl");
                msysThreadTypeMetadata = objA00;
                break;
            case 4:
                msysThreadTypeMetadata = new ViewerContext(parcel);
                break;
            case 5:
                msysThreadTypeMetadata = new CallerContext(parcel);
                break;
            case 6:
                msysThreadTypeMetadata = new DblLiteCredentials(parcel);
                break;
            case 7:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new ColorData(parcel.readInt(), parcel.readInt());
                break;
            case 8:
                msysThreadTypeMetadata = new DataFetchDisposition(parcel);
                break;
            case 9:
                OperationResult operationResult = new OperationResult();
                operationResult.success = C18P.A1S(parcel);
                operationResult.resultDataString = parcel.readString();
                operationResult.resultDataBundle = parcel.readBundle(C18O.A0Q(operationResult));
                operationResult.errorCode = EnumC37701k2.valueOf(parcel.readString());
                operationResult.errorDescription = parcel.readString();
                operationResult.errorThrowable = (Throwable) parcel.readSerializable();
                msysThreadTypeMetadata = operationResult;
                break;
            case 10:
                ServiceException serviceException = new ServiceException();
                serviceException.errorCode = (EnumC37701k2) parcel.readSerializable();
                serviceException.result = (OperationResult) C18O.A07(parcel, OperationResult.class);
                msysThreadTypeMetadata = serviceException;
                break;
            case 11:
                String string2 = parcel.readString();
                try {
                    msysThreadTypeMetadata = RequestPriority.valueOf(string2);
                    break;
                } catch (IllegalArgumentException unused) {
                    Object obj = RequestPriority.A00;
                    C18960nH.A0B(RequestPriority.class, "Do not recognize priority %s. Defaulting to %s.", string2, "NON_INTERACTIVE");
                    msysThreadTypeMetadata = obj;
                    break;
                }
            case 12:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new InterstitialTrigger(parcel);
                break;
            case 13:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new InterstitialTriggerContext(parcel);
                break;
            case 14:
                InboxAdsItem inboxAdsItem = new InboxAdsItem(parcel);
                Parcelable parcelableA07 = C18O.A07(parcel, InboxAdsData.class);
                Preconditions.checkNotNull(parcelableA07);
                inboxAdsItem.A00 = (InboxAdsData) parcelableA07;
                msysThreadTypeMetadata = inboxAdsItem;
                break;
            case 15:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator = SingleUnreadCommunityChannelMetadata.CREATOR;
                msysThreadTypeMetadata = new SingleUnreadCommunityChannelMetadata((ThreadSummary) C18O.A07(parcel, SingleUnreadCommunityChannelMetadata.class));
                break;
            case 16:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator2 = CommunityMutedMetadata.CREATOR;
                msysThreadTypeMetadata = new CommunityMutedMetadata(parcel.readLong());
                break;
            case 17:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator3 = CommunityEnablementMetadata.CREATOR;
                msysThreadTypeMetadata = new CommunityEnablementMetadata(EnumC50832Ma.valueOf(parcel.readString()), C18P.A1S(parcel));
                break;
            case 18:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = MessengerJoinRequestApprovalSetting.valueOf(parcel.readString());
                break;
            case 19:
                C24750yX.A0G(parcel, 0);
                long j = parcel.readLong();
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(EnumC28201Db.valueOf(parcel.readString()), C18O.A0a(parcel));
                }
                msysThreadTypeMetadata = new SelectiveSyncThreadListHandler$SavedSyncStateData(linkedHashMap, j);
                break;
            case 20:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator4 = CommunityTakeDownMetadata.CREATOR;
                msysThreadTypeMetadata = new CommunityTakeDownMetadata(EnumC50842Md.valueOf(parcel.readString()));
                break;
            case 21:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = ThreadFullnessState.valueOf(parcel.readString());
                break;
            case 22:
                msysThreadTypeMetadata = new RankingLoggingItem(parcel);
                break;
            case 23:
                return A05(parcel);
            case 24:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new InboxTrackableItem(parcel);
                break;
            case 25:
                msysThreadTypeMetadata = new StaticUnitConfig(parcel);
                break;
            case 26:
                msysThreadTypeMetadata = new Attachment(parcel);
                break;
            case 27:
                msysThreadTypeMetadata = new AttachmentImageMap(parcel);
                break;
            case 28:
                msysThreadTypeMetadata = new ImageData(parcel);
                break;
            case 29:
                ImageUrl imageUrl = new ImageUrl();
                imageUrl.A01 = parcel.readInt();
                imageUrl.A00 = parcel.readInt();
                imageUrl.A02 = parcel.readString();
                msysThreadTypeMetadata = imageUrl;
                break;
            case 30:
                return A07(parcel);
            case 31:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new FolderCounts(parcel);
                break;
            case 32:
                msysThreadTypeMetadata = new MessageDraft(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                msysThreadTypeMetadata = new ParticipantInfo(parcel);
                break;
            case 34:
                msysThreadTypeMetadata = new PendingSendQueueKey(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C2M9 c2m9ValueOf = C2M9.valueOf(parcel.readString());
                int iOrdinal = c2m9ValueOf.ordinal();
                if (iOrdinal == 6 || iOrdinal == 10 || iOrdinal == 11) {
                    C1BN.A0D(FbInjector.A00());
                }
                msysThreadTypeMetadata = new ThreadKey(c2m9ValueOf, parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readByte() != 0);
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new GroupApprovalInfo(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new GroupThreadData(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new JoinableInfo(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0G(parcel, 0);
                ImmutableMap immutableMapCopyOf = null;
                String string3 = parcel.readInt() != 0 ? parcel.readString() : null;
                if (parcel.readInt() != 0) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    C51T.A0I(parcel, mapA0w);
                    immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
                }
                NicknamesMap nicknamesMap = new NicknamesMap();
                nicknamesMap.A01 = string3;
                nicknamesMap.A00 = immutableMapCopyOf;
                msysThreadTypeMetadata = nicknamesMap;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new NotificationSetting(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new ThreadCustomization(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                msysThreadTypeMetadata = new ThreadParticipant(parcel);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new ThreadRtcCallInfoData(parcel);
                break;
            case 44:
                msysThreadTypeMetadata = new ThreadSummary(parcel);
                break;
            case 45:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new ThreadsCollection(parcel);
                break;
            case 46:
                msysThreadTypeMetadata = new StoryBackgroundInfo(parcel);
                break;
            case 47:
                msysThreadTypeMetadata = new MontageBucketKey(parcel.readLong());
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return A06(parcel);
            case 49:
                msysThreadTypeMetadata = new MontageCard(parcel);
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                msysThreadTypeMetadata = new MontageUser(parcel);
                break;
            case 51:
                msysThreadTypeMetadata = new MontageAttributionData(parcel);
                break;
            case 52:
                msysThreadTypeMetadata = new MontageActorInfo(parcel);
                break;
            case 53:
                msysThreadTypeMetadata = new MontageMetadata(parcel);
                break;
            case 54:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new UnifiedPresenceViewLoggerItem(parcel);
                break;
            case 55:
                msysThreadTypeMetadata = new FetchMoreThreadsParams(parcel);
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                msysThreadTypeMetadata = new FetchThreadListParams(parcel);
                break;
            case 57:
                msysThreadTypeMetadata = new FetchThreadListResult(parcel);
                break;
            case 58:
                return A08(parcel);
            case 59:
                msysThreadTypeMetadata = new MigUpButtonConfig(parcel);
                break;
            case 60:
                msysThreadTypeMetadata = new ThreadViewSurfaceOptions(parcel);
                break;
            case 61:
                msysThreadTypeMetadata = new UpButtonConfig(parcel);
                break;
            case 62:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator5 = TrayListItemMontageMetadata.CREATOR;
                msysThreadTypeMetadata = new TrayListItemMontageMetadata((MontageBucketPreview) C18O.A07(parcel, TrayListItemMontageMetadata.class));
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                msysThreadTypeMetadata = A00(parcel);
                break;
            case 64:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator6 = TrayListItemNotesMetadata.CREATOR;
                msysThreadTypeMetadata = new TrayListItemNotesMetadata((Note) C18O.A07(parcel, TrayListItemNotesMetadata.class));
                break;
            case 65:
                Object obj2 = DarkColorScheme.A00;
                msysThreadTypeMetadata = obj2;
                if (obj2 == null) {
                    DarkColorScheme darkColorScheme = new DarkColorScheme();
                    DarkColorScheme.A00 = darkColorScheme;
                    msysThreadTypeMetadata = darkColorScheme;
                    break;
                }
                break;
            case 66:
                msysThreadTypeMetadata = LightColorScheme.A00();
                break;
            case 67:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new GIFMetadata((Uri) C18O.A07(parcel, GIFMetadata.class), parcel.readInt(), parcel.readInt());
                break;
            case 68:
                return A04(parcel);
            case 69:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new NoteMentionEntry(parcel.readLong(), parcel.readLong(), parcel.readLong());
                break;
            case 70:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = NoteTypeEnum.valueOf(parcel.readString());
                break;
            case 71:
                C24750yX.A0G(parcel, 0);
                msysThreadTypeMetadata = new BasicEmoji(parcel);
                break;
            case 72:
                msysThreadTypeMetadata = new Name(parcel);
                break;
            case 73:
                msysThreadTypeMetadata = new User(parcel);
                break;
            case 74:
                msysThreadTypeMetadata = new UserEmailAddress(parcel);
                break;
            case 75:
                msysThreadTypeMetadata = new UserFbidIdentifier(parcel);
                break;
            case 76:
                msysThreadTypeMetadata = new UserKey(EnumC27841Bf.valueOf(parcel.readString()), parcel.readString());
                break;
            case 77:
                msysThreadTypeMetadata = new UserMsysPkIdentifier(parcel);
                break;
            case 78:
                msysThreadTypeMetadata = new WorkUserForeignEntityInfo(parcel);
                break;
            case 79:
                msysThreadTypeMetadata = new PicSquare(parcel);
                break;
            case 80:
                msysThreadTypeMetadata = new PicSquareUrlWithSize(parcel);
                break;
            case 81:
                msysThreadTypeMetadata = new ProfilePicUriWithFilePath(parcel);
                break;
            case 82:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator7 = Capabilities.CREATOR;
                byte[] bArrCreateByteArray = parcel.createByteArray();
                if (bArrCreateByteArray == null) {
                    bArrCreateByteArray = new byte[0];
                }
                int length = bArrCreateByteArray.length;
                if (length == 0) {
                    msysThreadTypeMetadata = Capabilities.A02;
                    break;
                } else {
                    BitSet bitSet = new BitSet(length * 8);
                    int i3 = 0;
                    do {
                        byte b = bArrCreateByteArray[i3];
                        int i4 = 0;
                        do {
                            if (((1 << i4) & b) != 0) {
                                bitSet.set((i3 * 8) + i4);
                            }
                            i4++;
                        } while (i4 < 8);
                        i3++;
                    } while (i3 < length);
                    msysThreadTypeMetadata = new Capabilities(bitSet);
                    break;
                }
            case 83:
                C24750yX.A0G(parcel, 0);
                C06A c06a = new C06A(0);
                parcel.readMap(c06a, HeterogeneousMap.A01.getClass().getClassLoader());
                msysThreadTypeMetadata = new HeterogeneousMap(c06a);
                break;
            case 84:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator8 = BusinessThreadInitiatorMetadata.CREATOR;
                msysThreadTypeMetadata = new BusinessThreadInitiatorMetadata(parcel.readString());
                break;
            case 85:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator9 = EphemeralityTypeMetadata.CREATOR;
                msysThreadTypeMetadata = new EphemeralityTypeMetadata(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                break;
            case 86:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator10 = CommunityInviteStatusMetadata.CREATOR;
                msysThreadTypeMetadata = new CommunityInviteStatusMetadata(parcel.readInt() == 0 ? null : C18O.A0a(parcel), parcel.readInt());
                break;
            case 87:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator11 = LimitSharingMetadata.CREATOR;
                msysThreadTypeMetadata = new LimitSharingMetadata(C18P.A1S(parcel));
                break;
            case 88:
                msysThreadTypeMetadata = A01(parcel);
                break;
            case 89:
                msysThreadTypeMetadata = A02(parcel);
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator12 = PendingJoinRequestsCountMetadata.CREATOR;
                msysThreadTypeMetadata = new PendingJoinRequestsCountMetadata(parcel.readLong());
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator13 = MsysThreadTypeMetadata.CREATOR;
                msysThreadTypeMetadata = new MsysThreadTypeMetadata(parcel.readInt());
                break;
            case 92:
                C24750yX.A0G(parcel, 0);
                parcel.readInt();
                msysThreadTypeMetadata = VerifiedAttributionMetadata.A01;
                break;
            case 93:
                msysThreadTypeMetadata = A03(parcel);
                break;
            case 94:
                msysThreadTypeMetadata = new CompositeThreadThemeInfo(parcel);
                break;
            case 95:
                msysThreadTypeMetadata = new ThreadThemeInfo(parcel);
                break;
            case 96:
                msysThreadTypeMetadata = new ZeroToken(parcel);
                break;
            case 97:
                int iA00 = C2HF.A00(parcel);
                String strA05 = null;
                PendingIntent pendingIntent = null;
                ConnectionResult connectionResult = null;
                int i5 = 0;
                while (parcel.dataPosition() < iA00) {
                    int i6 = parcel.readInt();
                    char c = (char) i6;
                    if (c == 1) {
                        C2HF.A0D(parcel, i6, 4);
                        i5 = parcel.readInt();
                    } else if (c == 2) {
                        strA05 = C2HF.A05(parcel, i6);
                    } else if (c == 3) {
                        pendingIntent = (PendingIntent) C2HF.A04(parcel, PendingIntent.CREATOR, i6);
                    } else if (c != 4) {
                        C2HF.A09(parcel, i6);
                    } else {
                        connectionResult = (ConnectionResult) C2HF.A04(parcel, ConnectionResult.CREATOR, i6);
                    }
                }
                C2HF.A08(parcel, iA00);
                msysThreadTypeMetadata = new Status(pendingIntent, connectionResult, strA05, i5);
                break;
            case 98:
                int iA002 = C2HF.A00(parcel);
                int i7 = 0;
                boolean zA0E = false;
                boolean zA0E2 = false;
                int i8 = 0;
                int i9 = 0;
                while (parcel.dataPosition() < iA002) {
                    int i10 = parcel.readInt();
                    char c2 = (char) i10;
                    if (c2 == 1) {
                        C2HF.A0D(parcel, i10, 4);
                        i7 = parcel.readInt();
                    } else if (c2 == 2) {
                        zA0E = C2HF.A0E(parcel, i10);
                    } else if (c2 == 3) {
                        zA0E2 = C2HF.A0E(parcel, i10);
                    } else if (c2 == 4) {
                        C2HF.A0D(parcel, i10, 4);
                        i8 = parcel.readInt();
                    } else if (c2 != 5) {
                        C2HF.A09(parcel, i10);
                    } else {
                        C2HF.A0D(parcel, i10, 4);
                        i9 = parcel.readInt();
                    }
                }
                C2HF.A08(parcel, iA002);
                msysThreadTypeMetadata = new RootTelemetryConfiguration(i7, i8, i9, zA0E, zA0E2);
                break;
            case 99:
                int iA003 = C2HF.A00(parcel);
                Bundle bundleA02 = null;
                Feature[] featureArr = null;
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
                int i11 = 0;
                while (parcel.dataPosition() < iA003) {
                    int i12 = parcel.readInt();
                    char c3 = (char) i12;
                    if (c3 == 1) {
                        bundleA02 = C2HF.A02(parcel, i12);
                    } else if (c3 == 2) {
                        featureArr = (Feature[]) C2HF.A0G(parcel, Feature.CREATOR, i12);
                    } else if (c3 == 3) {
                        C2HF.A0D(parcel, i12, 4);
                        i11 = parcel.readInt();
                    } else if (c3 != 4) {
                        C2HF.A09(parcel, i12);
                    } else {
                        connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) C2HF.A04(parcel, ConnectionTelemetryConfiguration.CREATOR, i12);
                    }
                }
                C2HF.A08(parcel, iA003);
                zzk zzkVar = new zzk();
                zzkVar.A01 = bundleA02;
                zzkVar.A03 = featureArr;
                zzkVar.A00 = i11;
                zzkVar.A02 = connectionTelemetryConfiguration;
                msysThreadTypeMetadata = zzkVar;
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return msysThreadTypeMetadata;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f90$t) {
            case 0:
                return new LinearLayoutManager.SavedState[i];
            case 1:
                return new SwipeRefreshLayout.SavedState[i];
            case 2:
                return new UserTokenCredentials[i];
            case 3:
                return new FbUserSessionImpl[i];
            case 4:
                return new ViewerContext[i];
            case 5:
                return new CallerContext[i];
            case 6:
                return new DblLiteCredentials[i];
            case 7:
                return new ColorData[i];
            case 8:
                return new DataFetchDisposition[i];
            case 9:
                return new OperationResult[i];
            case 10:
                return new ServiceException[i];
            case 11:
                return new RequestPriority[i];
            case 12:
                return new InterstitialTrigger[i];
            case 13:
                return new InterstitialTriggerContext[i];
            case 14:
                return new InboxAdsItem[i];
            case 15:
                return new SingleUnreadCommunityChannelMetadata[i];
            case 16:
                return new CommunityMutedMetadata[i];
            case 17:
                return new CommunityEnablementMetadata[i];
            case 18:
                return new MessengerJoinRequestApprovalSetting[i];
            case 19:
                return new SelectiveSyncThreadListHandler$SavedSyncStateData[i];
            case 20:
                return new CommunityTakeDownMetadata[i];
            case 21:
                return new ThreadFullnessState[i];
            case 22:
                return new RankingLoggingItem[i];
            case 23:
                return new InboxSourceLoggingData[i];
            case 24:
                return new InboxTrackableItem[i];
            case 25:
                return new StaticUnitConfig[i];
            case 26:
                return new Attachment[i];
            case 27:
                return new AttachmentImageMap[i];
            case 28:
                return new ImageData[i];
            case 29:
                return new ImageUrl[i];
            case 30:
                return new VideoData[i];
            case 31:
                return new FolderCounts[i];
            case 32:
                return new MessageDraft[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new ParticipantInfo[i];
            case 34:
                return new PendingSendQueueKey[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ThreadKey[i];
            case 36:
                return new GroupApprovalInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new GroupThreadData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new JoinableInfo[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new NicknamesMap[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new NotificationSetting[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new ThreadCustomization[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new ThreadParticipant[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new ThreadRtcCallInfoData[i];
            case 44:
                return new ThreadSummary[i];
            case 45:
                return new ThreadsCollection[i];
            case 46:
                return new StoryBackgroundInfo[i];
            case 47:
                return new MontageBucketKey[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new MontageBucketPreview[i];
            case 49:
                return new MontageCard[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new MontageUser[i];
            case 51:
                return new MontageAttributionData[i];
            case 52:
                return new MontageActorInfo[i];
            case 53:
                return new MontageMetadata[i];
            case 54:
                return new UnifiedPresenceViewLoggerItem[i];
            case 55:
                return new FetchMoreThreadsParams[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new FetchThreadListParams[i];
            case 57:
                return new FetchThreadListResult[i];
            case 58:
                return new MultiSelectBroadcastReceiver$BulkActionsConfig[i];
            case 59:
                return new MigUpButtonConfig[i];
            case 60:
                return new ThreadViewSurfaceOptions[i];
            case 61:
                return new UpButtonConfig[i];
            case 62:
                return new TrayListItemMontageMetadata[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new TrayListItemNotePromptsMetadata[i];
            case 64:
                return new TrayListItemNotesMetadata[i];
            case 65:
                return new DarkColorScheme[i];
            case 66:
                return new LightColorScheme[i];
            case 67:
                return new GIFMetadata[i];
            case 68:
                return new Note[i];
            case 69:
                return new NoteMentionEntry[i];
            case 70:
                return new NoteTypeEnum[i];
            case 71:
                return new Emoji[i];
            case 72:
                return new Name[i];
            case 73:
                return new User[i];
            case 74:
                return new UserEmailAddress[i];
            case 75:
                return new UserFbidIdentifier[i];
            case 76:
                return new UserKey[i];
            case 77:
                return new UserMsysPkIdentifier[i];
            case 78:
                return new WorkUserForeignEntityInfo[i];
            case 79:
                return new PicSquare[i];
            case 80:
                return new PicSquareUrlWithSize[i];
            case 81:
                return new ProfilePicUriWithFilePath[i];
            case 82:
                return new Capabilities[i];
            case 83:
                return new HeterogeneousMap[i];
            case 84:
                return new BusinessThreadInitiatorMetadata[i];
            case 85:
                return new EphemeralityTypeMetadata[i];
            case 86:
                return new CommunityInviteStatusMetadata[i];
            case 87:
                return new LimitSharingMetadata[i];
            case 88:
                return new MarketplaceRatingsMetadata[i];
            case 89:
                return new MarketplaceBuyerResponsivenessMetadata[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new PendingJoinRequestsCountMetadata[i];
            case 91:
                return new MsysThreadTypeMetadata[i];
            case 92:
                return new VerifiedAttributionMetadata[i];
            case 93:
                return new SnippetAttributionMetadata[i];
            case 94:
                return new CompositeThreadThemeInfo[i];
            case 95:
                return new ThreadThemeInfo[i];
            case 96:
                return new ZeroToken[0];
            case 97:
                return new Status[i];
            case 98:
                return new RootTelemetryConfiguration[i];
            case 99:
                return new zzk[i];
            default:
                return C18N.A1Z();
        }
    }
}
