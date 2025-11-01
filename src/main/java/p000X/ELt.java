package p000X;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.messaging.encryptedbackups.model.DeviceInfo;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.BottomSheetState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.Lce;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.encryptedbackups.utils.lce.Lce;
import com.facebook.messaging.encryptedbackups.utils.lce.MaybeRetryableError;
import com.facebook.messaging.events.model.EventData;
import com.facebook.messaging.events.notifications.EventReminderNotification;
import com.facebook.messaging.events.reminder.model.EventReminderEditTimeParams;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.familycenter.notifs.notifications.FamilyCenterNotification;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.friending.notifications.FriendRequestNotification;
import com.facebook.messaging.games.extension.discovery.GamesDiscoveryExtensionParams;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.games.model.InstantGameChannel;
import com.facebook.messaging.games.pushnotification.model.GamesPushNotificationSettings;
import com.facebook.messaging.games.pushnotification.model.InstantGamePushNotificationState;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.messaging.groups.create.model.GroupCreationParams;
import com.facebook.messaging.groups.create.model.LoggingParams;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.groups.members.component.seeall.GroupMemberSeeAllRowItem;
import com.facebook.messaging.groups.members.model.EmptyStateDecorImage;
import com.facebook.messaging.highlightstab.loader.HighlightsTabFeedLoaderState;
import com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsEventContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsGenAiContent;
import com.facebook.messaging.highlightstab.model.HighlightsImmersiveMessageContent;
import com.facebook.messaging.highlightstab.model.HighlightsMemberContent;
import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import com.facebook.messaging.highlightstab.model.HighlightsReplyMessageContent;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel;
import com.facebook.messaging.inboxfolders.model.FoldersEmptyStateDecorImage;
import com.facebook.messaging.inboxfolders.plugins.interfaces.menu.model.FolderMenuParentSurface;
import com.facebook.messaging.integrity.frx.messagepicker.model.MessagePickerPageData;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.BlockPage;
import com.facebook.messaging.integrity.frx.model.CustomButton;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FRXReportConfirmationPrompt;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.model.FeedbackTag;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.model.InfoItem;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningAdditionalActionsPageConfig;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningParams;
import com.facebook.messaging.integrity.frx.p050ui.nav.FRXNavState;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.invites.notifications.MessengerContactInviteNotification;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.locationpermission.LocationPermissionRequest;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.marketingmessages.MarketingMessagesUnreadOptinReminderNotification;
import com.facebook.messaging.marketplace.banner.messagingcommerce.ShippingCarrier;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.download.params.DownloadVideoParams;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.messaging.media.download.params.SaveMultipleMediaParams;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.messaging.media.folder.LoadFolderParams;
import com.facebook.messaging.media.folder.LocalMediaFolderResult;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.messaging.media.mediapicker.dialog.params.CropImageParams;
import com.facebook.messaging.media.mediapicker.dialog.params.PickMediaDialogParams;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.media.resharehub.model.ReshareHubExtensionParams;
import com.facebook.messaging.media.resharehub.model.ReshareHubPreviewModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadEventReminder;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.push.constants.PushProperty;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.secure.file.FileLocationScopeParcelable;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ELt implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f1685$t;

    public ELt(int i) {
        this.f1685$t = i;
    }

    public static ELt A00(int i) {
        return new ELt(i);
    }

    public static Integer A01(Parcel parcel) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return Integer.valueOf(parcel.readInt());
    }

    public static Long A02(Parcel parcel) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return Long.valueOf(parcel.readLong());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1860:0x1ed0 A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Integer num;
        Object next;
        Integer num2;
        Integer num3;
        Parcelable parcelable;
        Integer num4;
        Parcelable groupPresenceInfo;
        UserAction.User.Self self;
        switch (this.f1685$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                groupPresenceInfo = new UserAction((UserAction.Action) C18O.A07(parcel, UserAction.class), (UserAction.User) C18O.A07(parcel, UserAction.class));
                synchronized (AnonymousClass085.A00) {
                }
                return groupPresenceInfo;
            case 1:
                groupPresenceInfo = new UserAction.User.Other(AbstractC165627oS.A15(parcel), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                String strA15 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA15, 1);
                UserAction.User.Self self2 = new UserAction.User.Self();
                self2.A00 = strA15;
                self = self2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                groupPresenceInfo = new DeviceInfo(ECJ.A0b(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                int iA01 = ECI.A01(parcel);
                BottomSheetState.Error error = new BottomSheetState.Error();
                error.A00 = iA01;
                self = error;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                ECH.A1B(parcel);
                groupPresenceInfo = BottomSheetState.Hidden.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                ECH.A1B(parcel);
                groupPresenceInfo = BottomSheetState.LoadingDeviceList.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                int iA012 = ECI.A01(parcel);
                ArrayList arrayListA0u = AnonymousClass001.A0u(iA012);
                int iA013 = 0;
                while (iA013 != iA012) {
                    iA013 = C18O.A01(parcel, BottomSheetState.Visible.class.getClassLoader(), arrayListA0u, iA013);
                }
                boolean zA1S = C18P.A1S(parcel);
                boolean z = parcel.readInt() != 0;
                BottomSheetState.Visible visible = new BottomSheetState.Visible();
                visible.A00 = arrayListA0u;
                visible.A02 = zA1S;
                visible.A01 = z;
                self = visible;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                C24750yX.A0G(parcel, 0);
                Object objA0d = AbstractC93744aC.A0d(parcel, Lce.Content.class);
                Lce.Content content = new Lce.Content();
                content.A00 = objA0d;
                self = content;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                C24750yX.A0G(parcel, 0);
                Object objA0d2 = AbstractC93744aC.A0d(parcel, Lce.Failure.class);
                Lce.Failure failure = new Lce.Failure();
                failure.A00 = objA0d2;
                self = failure;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                ECH.A1B(parcel);
                groupPresenceInfo = Lce.Loading.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                String strA152 = AbstractC165627oS.A15(parcel);
                if (strA152.equals("WrongCode")) {
                    num = C0RG.A00;
                } else if (strA152.equals("RetryCountReached")) {
                    num = C0RG.A01;
                } else if (strA152.equals("SessionExpired")) {
                    num = C0RG.A0C;
                } else if (strA152.equals("NoSession")) {
                    num = C0RG.A0N;
                } else if (strA152.equals("NoValidDevices")) {
                    num = C0RG.A0Y;
                } else {
                    if (!strA152.equals("Unknown")) {
                        throw AnonymousClass001.A0L(strA152);
                    }
                    num = C0RG.A0j;
                }
                groupPresenceInfo = new ViewState.Error(num);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                ECH.A1B(parcel);
                groupPresenceInfo = ViewState.Init.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                ECH.A1B(parcel);
                groupPresenceInfo = ViewState.Loading.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                ECH.A1B(parcel);
                groupPresenceInfo = ViewState.Success.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                C24750yX.A0G(parcel, 0);
                Object objA0d3 = AbstractC93744aC.A0d(parcel, Lce.Content.class);
                Lce.Content content2 = new Lce.Content();
                content2.A00 = objA0d3;
                self = content2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                C24750yX.A0G(parcel, 0);
                Object objA0d4 = AbstractC93744aC.A0d(parcel, Lce.Error.class);
                Lce.Error error2 = new Lce.Error();
                error2.A00 = objA0d4;
                self = error2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                ECH.A1B(parcel);
                groupPresenceInfo = Lce.Loading.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                groupPresenceInfo = new MaybeRetryableError(AbstractC165627oS.A15(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                EventData eventData = new EventData();
                AbstractC22353AkE.A1T(eventData);
                eventData.A00 = parcel.readLong();
                eventData.A01 = parcel.readLong();
                parcelable = eventData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                EventReminderNotification eventReminderNotification = new EventReminderNotification(parcel);
                eventReminderNotification.A04 = parcel.readString();
                eventReminderNotification.A02 = parcel.readString();
                eventReminderNotification.A05 = parcel.readString();
                eventReminderNotification.A06 = C51T.A0L(parcel);
                eventReminderNotification.A00 = (EnumC32494FMm) EnumHelper.A00(parcel.readString(), EnumC32494FMm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                eventReminderNotification.A01 = ECI.A0M(parcel);
                eventReminderNotification.A03 = parcel.readString();
                parcelable = eventReminderNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 21:
                C24750yX.A0G(parcel, 0);
                EventReminderEditTimeParams eventReminderEditTimeParams = new EventReminderEditTimeParams();
                eventReminderEditTimeParams.A00 = parcel.readInt();
                eventReminderEditTimeParams.A06 = parcel.readString();
                eventReminderEditTimeParams.A0C = parcel.readString();
                eventReminderEditTimeParams.A0B = parcel.readString();
                eventReminderEditTimeParams.A0A = parcel.readString();
                eventReminderEditTimeParams.A09 = parcel.readString();
                eventReminderEditTimeParams.A08 = parcel.readString();
                eventReminderEditTimeParams.A04 = ECI.A0M(parcel);
                eventReminderEditTimeParams.A05 = (ThreadEventReminder) C18O.A07(parcel, ThreadEventReminder.class);
                eventReminderEditTimeParams.A03 = (EnumC32494FMm) C51T.A06(parcel, EnumC32494FMm.class);
                eventReminderEditTimeParams.A01 = parcel.readLong();
                eventReminderEditTimeParams.A02 = parcel.readLong();
                eventReminderEditTimeParams.A07 = parcel.readString();
                self = eventReminderEditTimeParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                ExtensionIconModel extensionIconModel = new ExtensionIconModel();
                extensionIconModel.A02 = ECI.A03(parcel, extensionIconModel) == 0 ? null : EnumC84673wg.values()[parcel.readInt()];
                extensionIconModel.A01 = EnumC34141dR.values()[parcel.readInt()];
                extensionIconModel.A00 = parcel.readInt();
                parcelable = extensionIconModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                C24750yX.A0G(parcel, 0);
                ExtensionParams extensionParams = new ExtensionParams();
                int i = parcel.readInt();
                Iterator<E> it = EnumC32538FOo.A00.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((EnumC32538FOo) next).f1748id == i) {
                        }
                    } else {
                        next = null;
                    }
                }
                extensionParams.A06 = (EnumC32538FOo) next;
                extensionParams.A01 = parcel.readInt();
                extensionParams.A02 = parcel.readInt();
                extensionParams.A00 = parcel.readInt();
                extensionParams.A03 = C18O.A07(parcel, extensionParams.getClass());
                extensionParams.A05 = (EnumC32436FKd) EnumC32436FKd.A00.get(parcel.readInt());
                extensionParams.A07 = ECI.A0M(parcel);
                extensionParams.A0A = AnonymousClass001.A1P(parcel.readInt(), 1);
                extensionParams.A0C = C18P.A1T(parcel);
                extensionParams.A09 = parcel.readString();
                extensionParams.A0B = ECI.A1Z(parcel);
                extensionParams.A08 = (ThreadViewColorScheme) C18O.A07(parcel, ThreadViewColorScheme.class);
                extensionParams.A04 = (ExtensionIconModel) C18O.A07(parcel, ExtensionIconModel.class);
                self = extensionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                String strA153 = AbstractC165627oS.A15(parcel);
                String string = parcel.readString();
                String string2 = parcel.readString();
                PushProperty pushProperty = (PushProperty) C18O.A07(parcel, FamilyCenterNotification.class);
                EnumC83273tb enumC83273tbValueOf = EnumC83273tb.valueOf(parcel.readString());
                C18Q.A0W(strA153, string, string2);
                C24750yX.A0G(enumC83273tbValueOf, 5);
                FamilyCenterNotification familyCenterNotification = new FamilyCenterNotification(enumC83273tbValueOf, pushProperty);
                familyCenterNotification.A03 = strA153;
                familyCenterNotification.A02 = string;
                familyCenterNotification.A04 = string2;
                familyCenterNotification.A01 = pushProperty;
                familyCenterNotification.A00 = enumC83273tbValueOf;
                self = familyCenterNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                FontAsset fontAsset = new FontAsset();
                fontAsset.A00 = parcel.readString();
                fontAsset.A02 = parcel.readString();
                fontAsset.A01 = parcel.readString();
                parcelable = fontAsset;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                String strA154 = AbstractC165627oS.A15(parcel);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                PushProperty pushProperty2 = (PushProperty) C18O.A07(parcel, FriendRequestNotification.class);
                boolean zA1S2 = C18P.A1S(parcel);
                C24750yX.A0G(strA154, 1);
                AbstractC22363AkO.A1V(string3, string4, string5, string6, string7);
                C24750yX.A0G(string8, 7);
                FriendRequestNotification friendRequestNotification = new FriendRequestNotification(EnumC83273tb.A1h, pushProperty2);
                friendRequestNotification.A07 = strA154;
                friendRequestNotification.A02 = string3;
                friendRequestNotification.A01 = string4;
                friendRequestNotification.A04 = string5;
                friendRequestNotification.A05 = string6;
                friendRequestNotification.A03 = string7;
                friendRequestNotification.A06 = string8;
                friendRequestNotification.A00 = pushProperty2;
                friendRequestNotification.A08 = zA1S2;
                self = friendRequestNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                groupPresenceInfo = new GamesDiscoveryExtensionParams((ThreadKey) C18O.A07(parcel, GamesDiscoveryExtensionParams.class), AnonymousClass001.A1N(parcel.readInt()), C18P.A1S(parcel), parcel.readInt() != 0);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                C24750yX.A0G(parcel, 0);
                GamesStartConfig gamesStartConfig = new GamesStartConfig();
                gamesStartConfig.A0C = parcel.readString();
                gamesStartConfig.A01 = ECI.A0M(parcel);
                gamesStartConfig.A0G = parcel.readString();
                gamesStartConfig.A0E = parcel.readString();
                gamesStartConfig.A09 = parcel.readString();
                gamesStartConfig.A0M = AnonymousClass001.A1P(parcel.readByte(), 1);
                gamesStartConfig.A0L = parcel.readByte() == 1;
                gamesStartConfig.A0K = parcel.readString();
                gamesStartConfig.A0J = parcel.readString();
                HashMap mapA0w = AnonymousClass001.A0w();
                parcel.readMap(mapA0w, HashMap.class.getClassLoader());
                gamesStartConfig.A03 = ImmutableMap.copyOf((Map) mapA0w);
                gamesStartConfig.A02 = (ImmutableList) AbstractC93744aC.A0d(parcel, ImmutableList.class);
                gamesStartConfig.A00 = null;
                gamesStartConfig.A0D = parcel.readString();
                gamesStartConfig.A0F = parcel.readString();
                gamesStartConfig.A0H = parcel.readString();
                gamesStartConfig.A06 = parcel.readString();
                gamesStartConfig.A07 = parcel.readString();
                gamesStartConfig.A08 = parcel.readString();
                gamesStartConfig.A05 = parcel.readString();
                gamesStartConfig.A04 = parcel.readString();
                gamesStartConfig.A0A = parcel.readString();
                gamesStartConfig.A0B = parcel.readString();
                gamesStartConfig.A0I = parcel.readString();
                self = gamesStartConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                C24750yX.A0G(parcel, 0);
                InstantGameChannel instantGameChannel = new InstantGameChannel();
                instantGameChannel.applicationId = parcel.readString();
                instantGameChannel.privacyText = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                instantGameChannel.permissionList = arrayListCreateStringArrayList != null ? ImmutableList.copyOf((Collection) arrayListCreateStringArrayList) : null;
                self = instantGameChannel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                C24750yX.A0G(parcel, 0);
                GamesPushNotificationSettings gamesPushNotificationSettings = new GamesPushNotificationSettings();
                gamesPushNotificationSettings.muteUntilSeconds = parcel.readLong();
                ArrayList arrayListA0p = C18O.A0p(parcel, InstantGamePushNotificationState.class);
                gamesPushNotificationSettings.pushNotificationStates = arrayListA0p != null ? ImmutableList.copyOf((Collection) arrayListA0p) : null;
                self = gamesPushNotificationSettings;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                C24750yX.A0G(parcel, 0);
                InstantGamePushNotificationState instantGamePushNotificationState = new InstantGamePushNotificationState();
                instantGamePushNotificationState.muteUntilSeconds = parcel.readLong();
                instantGamePushNotificationState.gameId = parcel.readString();
                self = instantGamePushNotificationState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                CreateCustomizableGroupParams createCustomizableGroupParams = new CreateCustomizableGroupParams();
                ClassLoader classLoaderA0Q = C18O.A0Q(createCustomizableGroupParams);
                int iA02 = 0;
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A09 = null;
                } else {
                    int i2 = parcel.readInt();
                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
                    int iA014 = 0;
                    while (iA014 < i2) {
                        iA014 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u2, iA014);
                    }
                    createCustomizableGroupParams.A09 = ImmutableList.copyOf((Collection) arrayListA0u2);
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A02 = null;
                } else {
                    createCustomizableGroupParams.A02 = TriState.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A0B = null;
                } else {
                    createCustomizableGroupParams.A0B = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A0C = null;
                } else {
                    createCustomizableGroupParams.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A06 = null;
                } else {
                    createCustomizableGroupParams.A06 = (FbTraceNode) FbTraceNode.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A0D = null;
                } else {
                    createCustomizableGroupParams.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A0E = null;
                } else {
                    createCustomizableGroupParams.A0E = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A08 = null;
                } else {
                    createCustomizableGroupParams.A08 = (MediaResource) MediaResource.CREATOR.createFromParcel(parcel);
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A0F = null;
                } else {
                    createCustomizableGroupParams.A0F = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A01 = null;
                } else {
                    createCustomizableGroupParams.A01 = EnumC32486FMe.values()[parcel.readInt()];
                }
                createCustomizableGroupParams.A0K = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A03 = null;
                } else {
                    createCustomizableGroupParams.A03 = TriState.values()[parcel.readInt()];
                }
                createCustomizableGroupParams.A0L = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A04 = null;
                } else {
                    createCustomizableGroupParams.A04 = TriState.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A07 = null;
                } else {
                    createCustomizableGroupParams.A07 = (LoggingParams) parcel.readParcelable(classLoaderA0Q);
                }
                createCustomizableGroupParams.A00 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A0A = null;
                } else {
                    int i3 = parcel.readInt();
                    ArrayList arrayListA0u3 = AnonymousClass001.A0u(i3);
                    int iA015 = 0;
                    while (iA015 < i3) {
                        iA015 = C18O.A01(parcel, classLoaderA0Q, arrayListA0u3, iA015);
                    }
                    createCustomizableGroupParams.A0A = ImmutableList.copyOf((Collection) arrayListA0u3);
                }
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A05 = null;
                } else {
                    createCustomizableGroupParams.A05 = TriState.values()[parcel.readInt()];
                }
                createCustomizableGroupParams.A0M = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    createCustomizableGroupParams.A0G = null;
                } else {
                    createCustomizableGroupParams.A0G = parcel.readString();
                }
                createCustomizableGroupParams.A0H = parcel.readInt() != 0 ? parcel.readString() : null;
                createCustomizableGroupParams.A0I = C18P.A0j(parcel);
                createCustomizableGroupParams.A0N = ECI.A1Y(parcel);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                int i4 = parcel.readInt();
                while (iA02 < i4) {
                    iA02 = C18O.A02(parcel, hashSetA0x, iA02);
                }
                createCustomizableGroupParams.A0J = Collections.unmodifiableSet(hashSetA0x);
                parcelable = createCustomizableGroupParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CreateGroupFragmentParams createGroupFragmentParams = new CreateGroupFragmentParams();
                createGroupFragmentParams.A07 = parcel.readString();
                createGroupFragmentParams.A0C = parcel.readString();
                createGroupFragmentParams.A0G = parcel.readString();
                createGroupFragmentParams.A0E = parcel.readString();
                createGroupFragmentParams.A0A = parcel.readString();
                createGroupFragmentParams.A09 = parcel.readString();
                createGroupFragmentParams.A06 = parcel.readString();
                createGroupFragmentParams.A0F = parcel.readString();
                createGroupFragmentParams.A0B = parcel.readString();
                createGroupFragmentParams.A0I = parcel.readString();
                createGroupFragmentParams.A0K = parcel.readString();
                createGroupFragmentParams.A0J = parcel.readString();
                createGroupFragmentParams.A08 = parcel.readString();
                createGroupFragmentParams.A04 = ECI.A0j(parcel, User.class);
                createGroupFragmentParams.A05 = ECI.A0j(parcel, String.class);
                createGroupFragmentParams.A02 = (FKD) C51T.A06(parcel, FKD.class);
                createGroupFragmentParams.A00 = (EnumC36031h3) C51T.A06(parcel, EnumC36031h3.class);
                createGroupFragmentParams.A01 = (EnumC36031h3) C51T.A06(parcel, EnumC36031h3.class);
                createGroupFragmentParams.A0D = parcel.readString();
                createGroupFragmentParams.A0L = C51T.A0L(parcel);
                createGroupFragmentParams.A0M = C51T.A0L(parcel);
                createGroupFragmentParams.A0H = parcel.readString();
                createGroupFragmentParams.A03 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                parcelable = createGroupFragmentParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                GroupCreationParams groupCreationParams = new GroupCreationParams();
                groupCreationParams.A0C = AnonymousClass001.A0t();
                groupCreationParams.A0A = parcel.readString();
                groupCreationParams.A0B = parcel.readString();
                groupCreationParams.A07 = ECI.A0j(parcel, ParticipantInfo.class);
                groupCreationParams.A03 = parcel.readInt();
                groupCreationParams.A06 = (MediaResource) C18O.A07(parcel, MediaResource.class);
                groupCreationParams.A01 = parcel.readInt();
                groupCreationParams.A02 = parcel.readInt();
                groupCreationParams.A00 = parcel.readInt();
                groupCreationParams.A05 = (FKD) C51T.A06(parcel, FKD.class);
                groupCreationParams.A08 = parcel.readString();
                groupCreationParams.A09 = parcel.readString();
                groupCreationParams.A04 = (EnumC32486FMe) EnumHelper.A00(parcel.readString(), EnumC32486FMe.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                parcelable = groupCreationParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                LoggingParams loggingParams = new LoggingParams();
                AbstractC22353AkE.A1T(loggingParams);
                loggingParams.A00 = TriState.values()[parcel.readInt()];
                loggingParams.A01 = ECJ.A0h(parcel);
                parcelable = loggingParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                GroupInviteLinkData groupInviteLinkData = new GroupInviteLinkData();
                ClassLoader classLoaderA0Q2 = C18O.A0Q(groupInviteLinkData);
                int iA022 = 0;
                groupInviteLinkData.A0I = AnonymousClass001.A1P(parcel.readInt(), 1);
                groupInviteLinkData.A0J = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A07 = null;
                } else {
                    groupInviteLinkData.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A08 = null;
                } else {
                    groupInviteLinkData.A08 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A09 = null;
                } else {
                    groupInviteLinkData.A09 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A0A = null;
                } else {
                    groupInviteLinkData.A0A = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A0B = null;
                } else {
                    groupInviteLinkData.A0B = parcel.readString();
                }
                groupInviteLinkData.A01 = parcel.readLong();
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A0C = null;
                } else {
                    groupInviteLinkData.A0C = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A0D = null;
                } else {
                    groupInviteLinkData.A0D = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A03 = null;
                } else {
                    groupInviteLinkData.A03 = (Uri) parcel.readParcelable(classLoaderA0Q2);
                }
                groupInviteLinkData.A0K = C18P.A1T(parcel);
                groupInviteLinkData.A0L = C18P.A1T(parcel);
                groupInviteLinkData.A0M = C18P.A1T(parcel);
                groupInviteLinkData.A02 = parcel.readLong();
                groupInviteLinkData.A0E = parcel.readString();
                groupInviteLinkData.A04 = FLX.values()[parcel.readInt()];
                groupInviteLinkData.A00 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A0F = null;
                } else {
                    groupInviteLinkData.A0F = parcel.readString();
                }
                groupInviteLinkData.A0N = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    groupInviteLinkData.A05 = null;
                } else {
                    groupInviteLinkData.A05 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                }
                groupInviteLinkData.A06 = parcel.readInt() != 0 ? C2MT.values()[parcel.readInt()] : null;
                groupInviteLinkData.A0G = parcel.readString();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                int i5 = parcel.readInt();
                while (iA022 < i5) {
                    iA022 = C18O.A02(parcel, hashSetA0x2, iA022);
                }
                groupInviteLinkData.A0H = Collections.unmodifiableSet(hashSetA0x2);
                parcelable = groupInviteLinkData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                String strA155 = AbstractC165627oS.A15(parcel);
                String string9 = parcel.readString();
                Uri uri = (Uri) C18O.A07(parcel, GroupMemberSeeAllRowItem.class);
                UserKey userKey = (UserKey) C18O.A07(parcel, GroupMemberSeeAllRowItem.class);
                Integer numA0W = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                C2MG c2mgValueOf = parcel.readInt() != 0 ? C2MG.valueOf(parcel.readString()) : null;
                AbstractC22363AkO.A1U(strA155, string9, uri, userKey);
                GroupMemberSeeAllRowItem groupMemberSeeAllRowItem = new GroupMemberSeeAllRowItem();
                groupMemberSeeAllRowItem.A04 = strA155;
                groupMemberSeeAllRowItem.A05 = string9;
                groupMemberSeeAllRowItem.A00 = uri;
                groupMemberSeeAllRowItem.A02 = userKey;
                groupMemberSeeAllRowItem.A03 = numA0W;
                groupMemberSeeAllRowItem.A01 = c2mgValueOf;
                self = groupMemberSeeAllRowItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                EmptyStateDecorImage emptyStateDecorImage = new EmptyStateDecorImage();
                emptyStateDecorImage.A00 = ECI.A03(parcel, emptyStateDecorImage);
                emptyStateDecorImage.A01 = parcel.readInt();
                emptyStateDecorImage.A02 = parcel.readInt();
                emptyStateDecorImage.A03 = parcel.readInt();
                parcelable = emptyStateDecorImage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                String strA156 = AbstractC165627oS.A15(parcel);
                if (strA156.equals("LOADING")) {
                    num2 = C0RG.A00;
                } else {
                    if (!strA156.equals("LOADED")) {
                        throw AnonymousClass001.A0L(strA156);
                    }
                    num2 = C0RG.A01;
                }
                groupPresenceInfo = new HighlightsTabFeedLoaderState(parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel)), num2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(parcel, 0);
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) HighlightsFeedContent.CREATOR.createFromParcel(parcel);
                long j = parcel.readLong();
                int i6 = parcel.readInt();
                int i7 = parcel.readInt();
                EnumC51172Oe enumC51172OeValueOf = EnumC51172Oe.valueOf(parcel.readString());
                C18O.A1N(highlightsFeedContent, 1, enumC51172OeValueOf);
                ChatWithFriendsRecViewModel chatWithFriendsRecViewModel = new ChatWithFriendsRecViewModel();
                chatWithFriendsRecViewModel.A03 = highlightsFeedContent;
                chatWithFriendsRecViewModel.A02 = j;
                chatWithFriendsRecViewModel.A00 = i6;
                chatWithFriendsRecViewModel.A01 = i7;
                chatWithFriendsRecViewModel.A04 = enumC51172OeValueOf;
                self = chatWithFriendsRecViewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String strA157 = AbstractC165627oS.A15(parcel);
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                Integer numA0W2 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W3 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W4 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                Long lA0a = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                Integer numA0W5 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                Integer numA0W6 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                C18P.A1I(strA157, string10);
                C24750yX.A0G(string17, 12);
                HighlightsAttachmentContent highlightsAttachmentContent = new HighlightsAttachmentContent();
                highlightsAttachmentContent.A0B = strA157;
                highlightsAttachmentContent.A06 = string10;
                highlightsAttachmentContent.A0C = string11;
                highlightsAttachmentContent.A0E = string12;
                highlightsAttachmentContent.A0D = string13;
                highlightsAttachmentContent.A04 = numA0W2;
                highlightsAttachmentContent.A01 = numA0W3;
                highlightsAttachmentContent.A03 = numA0W4;
                highlightsAttachmentContent.A08 = string14;
                highlightsAttachmentContent.A0I = string15;
                highlightsAttachmentContent.A0H = string16;
                highlightsAttachmentContent.A0F = string17;
                highlightsAttachmentContent.A07 = string18;
                highlightsAttachmentContent.A0G = string19;
                highlightsAttachmentContent.A05 = lA0a;
                highlightsAttachmentContent.A02 = numA0W5;
                highlightsAttachmentContent.A0A = string20;
                highlightsAttachmentContent.A09 = string21;
                highlightsAttachmentContent.A00 = numA0W6;
                self = highlightsAttachmentContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                String strA158 = AbstractC165627oS.A15(parcel);
                String string22 = parcel.readString();
                long j2 = parcel.readLong();
                long j3 = parcel.readLong();
                String string23 = parcel.readString();
                Long lA0b = ECJ.A0b(parcel);
                String string24 = parcel.readString();
                C18P.A1I(strA158, string22);
                C24750yX.A0G(string24, 7);
                HighlightsEventContent highlightsEventContent = new HighlightsEventContent();
                highlightsEventContent.A04 = strA158;
                highlightsEventContent.A05 = string22;
                highlightsEventContent.A00 = j2;
                highlightsEventContent.A01 = j3;
                highlightsEventContent.A06 = string23;
                highlightsEventContent.A02 = lA0b;
                highlightsEventContent.A03 = string24;
                self = highlightsEventContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                String strA159 = AbstractC165627oS.A15(parcel);
                String string25 = parcel.readString();
                int i8 = parcel.readInt();
                String string26 = parcel.readString();
                String string27 = parcel.readString();
                String string28 = parcel.readString();
                Long lA02 = A02(parcel);
                String string29 = parcel.readString();
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                Long lA022 = A02(parcel);
                Integer numA01 = A01(parcel);
                Integer numA012 = A01(parcel);
                Long lA023 = A02(parcel);
                Long lA024 = A02(parcel);
                String string32 = parcel.readString();
                Integer numA013 = A01(parcel);
                Integer numA014 = A01(parcel);
                Integer numA015 = A01(parcel);
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                String string35 = parcel.readString();
                Long lA025 = A02(parcel);
                String string36 = parcel.readString();
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel));
                String string37 = parcel.readString();
                String string38 = parcel.readString();
                Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
                int i9 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i9);
                int iA023 = 0;
                while (iA023 != i9) {
                    iA023 = ECI.A02(parcel, HighlightsReactionContent.CREATOR, arrayListA0u4, iA023);
                }
                int i10 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i10);
                int iA024 = 0;
                while (iA024 != i10) {
                    iA024 = ECI.A02(parcel, HighlightsReplyMessageContent.CREATOR, arrayListA0u5, iA024);
                }
                int i11 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i11);
                int iA025 = 0;
                while (iA025 != i11) {
                    iA025 = ECI.A02(parcel, HighlightsImmersiveMessageContent.CREATOR, arrayListA0u6, iA025);
                }
                int i12 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i12);
                int iA026 = 0;
                while (iA026 != i12) {
                    iA026 = ECI.A02(parcel, HighlightsAttachmentContent.CREATOR, arrayListA0u7, iA026);
                }
                int i13 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i13);
                int iA027 = 0;
                while (iA027 != i13) {
                    iA027 = ECI.A02(parcel, HighlightsAttachmentContent.CREATOR, arrayListA0u8, iA027);
                }
                int i14 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i14);
                int iA028 = 0;
                while (iA028 != i14) {
                    iA028 = ECI.A02(parcel, HighlightsMemberContent.CREATOR, arrayListA0u9, iA028);
                }
                int i15 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i15);
                int iA029 = 0;
                while (iA029 != i15) {
                    iA029 = ECI.A02(parcel, HighlightsGenAiContent.CREATOR, arrayListA0u10, iA029);
                }
                int i16 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i16);
                int iA0210 = 0;
                while (iA0210 != i16) {
                    iA0210 = ECI.A02(parcel, HighlightsEventContent.CREATOR, arrayListA0u11, iA0210);
                }
                Long lA026 = A02(parcel);
                String string39 = parcel.readString();
                Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel));
                Integer numA016 = A01(parcel);
                Long lA027 = A02(parcel);
                Long lA028 = A02(parcel);
                Integer numA017 = A01(parcel);
                String string40 = parcel.readString();
                int i17 = parcel.readInt();
                Long lA029 = A02(parcel);
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                Long lA0210 = A02(parcel);
                String string43 = parcel.readString();
                boolean zA1S3 = C18P.A1S(parcel);
                boolean zA1S4 = C18P.A1S(parcel);
                C47R[] c47rArr = HighlightsFeedContent.A0t;
                C18P.A1I(strA159, string25);
                HighlightsFeedContent highlightsFeedContent2 = new HighlightsFeedContent();
                highlightsFeedContent2.A0O = strA159;
                highlightsFeedContent2.A0Y = string25;
                highlightsFeedContent2.A01 = i8;
                highlightsFeedContent2.A0d = string26;
                highlightsFeedContent2.A0U = string27;
                highlightsFeedContent2.A0P = string28;
                highlightsFeedContent2.A0L = lA02;
                highlightsFeedContent2.A0f = string29;
                highlightsFeedContent2.A0N = string30;
                highlightsFeedContent2.A0c = string31;
                highlightsFeedContent2.A0F = lA022;
                highlightsFeedContent2.A06 = numA01;
                highlightsFeedContent2.A05 = numA012;
                highlightsFeedContent2.A0H = lA023;
                highlightsFeedContent2.A0G = lA024;
                highlightsFeedContent2.A0M = string32;
                highlightsFeedContent2.A07 = numA013;
                highlightsFeedContent2.A09 = numA014;
                highlightsFeedContent2.A08 = numA015;
                highlightsFeedContent2.A0V = string33;
                highlightsFeedContent2.A0T = string34;
                highlightsFeedContent2.A0W = string35;
                highlightsFeedContent2.A0I = lA025;
                highlightsFeedContent2.A0S = string36;
                highlightsFeedContent2.A03 = boolValueOf;
                highlightsFeedContent2.A0Z = string37;
                highlightsFeedContent2.A0a = string38;
                highlightsFeedContent2.A04 = dValueOf;
                highlightsFeedContent2.A0m = arrayListA0u4;
                highlightsFeedContent2.A0n = arrayListA0u5;
                highlightsFeedContent2.A0j = arrayListA0u6;
                highlightsFeedContent2.A0g = arrayListA0u7;
                highlightsFeedContent2.A0l = arrayListA0u8;
                highlightsFeedContent2.A0k = arrayListA0u9;
                highlightsFeedContent2.A0h = arrayListA0u10;
                highlightsFeedContent2.A0i = arrayListA0u11;
                highlightsFeedContent2.A0J = lA026;
                highlightsFeedContent2.A0Q = string39;
                highlightsFeedContent2.A02 = boolValueOf2;
                highlightsFeedContent2.A0B = numA016;
                highlightsFeedContent2.A0E = lA027;
                highlightsFeedContent2.A0K = lA028;
                highlightsFeedContent2.A0A = numA017;
                highlightsFeedContent2.A0b = string40;
                highlightsFeedContent2.A00 = i17;
                highlightsFeedContent2.A0C = lA029;
                highlightsFeedContent2.A0R = string41;
                highlightsFeedContent2.A0e = string42;
                highlightsFeedContent2.A0D = lA0210;
                highlightsFeedContent2.A0X = string43;
                highlightsFeedContent2.A0r = zA1S3;
                highlightsFeedContent2.A0s = zA1S4;
                ECL.A0N(highlightsFeedContent2);
                groupPresenceInfo = highlightsFeedContent2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                String strA1510 = AbstractC165627oS.A15(parcel);
                String string44 = parcel.readString();
                int i18 = parcel.readInt();
                String string45 = parcel.readString();
                int i19 = parcel.readInt();
                AbstractC165637oT.A1P(strA1510, string44, string45);
                HighlightsGenAiContent highlightsGenAiContent = new HighlightsGenAiContent();
                highlightsGenAiContent.A03 = strA1510;
                highlightsGenAiContent.A02 = string44;
                highlightsGenAiContent.A00 = i18;
                highlightsGenAiContent.A04 = string45;
                highlightsGenAiContent.A01 = i19;
                self = highlightsGenAiContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                String strA1511 = AbstractC165627oS.A15(parcel);
                long j4 = parcel.readLong();
                String string46 = parcel.readString();
                String string47 = parcel.readString();
                long j5 = parcel.readLong();
                String string48 = parcel.readString();
                String string49 = parcel.readString();
                boolean zA1S5 = C18P.A1S(parcel);
                Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
                int i20 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i20);
                int iA0211 = 0;
                while (iA0211 != i20) {
                    iA0211 = ECI.A02(parcel, HighlightsReactionContent.CREATOR, arrayListA0u12, iA0211);
                }
                int i21 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i21);
                int iA0212 = 0;
                while (iA0212 != i21) {
                    iA0212 = ECI.A02(parcel, HighlightsAttachmentContent.CREATOR, arrayListA0u13, iA0212);
                }
                int i22 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i22);
                int iA0213 = 0;
                while (iA0213 != i22) {
                    iA0213 = ECI.A02(parcel, HighlightsAttachmentContent.CREATOR, arrayListA0u14, iA0213);
                }
                HighlightsImmersiveMessageContent highlightsImmersiveMessageContent = new HighlightsImmersiveMessageContent();
                highlightsImmersiveMessageContent.A05 = strA1511;
                highlightsImmersiveMessageContent.A01 = j4;
                highlightsImmersiveMessageContent.A03 = string46;
                highlightsImmersiveMessageContent.A04 = string47;
                highlightsImmersiveMessageContent.A00 = j5;
                highlightsImmersiveMessageContent.A06 = string48;
                highlightsImmersiveMessageContent.A07 = string49;
                highlightsImmersiveMessageContent.A0B = zA1S5;
                highlightsImmersiveMessageContent.A02 = dValueOf2;
                highlightsImmersiveMessageContent.A09 = arrayListA0u12;
                highlightsImmersiveMessageContent.A0A = arrayListA0u13;
                highlightsImmersiveMessageContent.A08 = arrayListA0u14;
                self = highlightsImmersiveMessageContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                String strA1512 = AbstractC165627oS.A15(parcel);
                long j6 = parcel.readLong();
                String string50 = parcel.readString();
                String string51 = parcel.readString();
                Long lA0a2 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                String string52 = parcel.readString();
                String string53 = parcel.readString();
                String string54 = parcel.readString();
                Integer numA0W7 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W8 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                C18P.A1J(strA1512, string50);
                HighlightsMemberContent highlightsMemberContent = new HighlightsMemberContent();
                highlightsMemberContent.A04 = strA1512;
                highlightsMemberContent.A00 = j6;
                highlightsMemberContent.A07 = string50;
                highlightsMemberContent.A06 = string51;
                highlightsMemberContent.A03 = lA0a2;
                highlightsMemberContent.A05 = string52;
                highlightsMemberContent.A08 = string53;
                highlightsMemberContent.A09 = string54;
                highlightsMemberContent.A01 = numA0W7;
                highlightsMemberContent.A02 = numA0W8;
                self = highlightsMemberContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                String strA1513 = AbstractC165627oS.A15(parcel);
                boolean zA1S6 = C18P.A1S(parcel);
                long j7 = parcel.readLong();
                int i23 = parcel.readInt();
                long j8 = parcel.readLong();
                C24750yX.A0G(strA1513, 1);
                HighlightsReactionContent highlightsReactionContent = new HighlightsReactionContent();
                highlightsReactionContent.A03 = strA1513;
                highlightsReactionContent.A04 = zA1S6;
                highlightsReactionContent.A02 = j7;
                highlightsReactionContent.A00 = i23;
                highlightsReactionContent.A01 = j8;
                self = highlightsReactionContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                String strA1514 = AbstractC165627oS.A15(parcel);
                String string55 = parcel.readString();
                long j9 = parcel.readLong();
                String string56 = parcel.readString();
                String string57 = parcel.readString();
                long j10 = parcel.readLong();
                String string58 = parcel.readString();
                String string59 = parcel.readString();
                boolean zA1S7 = C18P.A1S(parcel);
                String string60 = parcel.readString();
                String string61 = parcel.readString();
                String string62 = parcel.readString();
                String string63 = parcel.readString();
                Integer numA0W9 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W10 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                String string64 = parcel.readString();
                Long lA0a3 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                String string65 = parcel.readString();
                String string66 = parcel.readString();
                String string67 = parcel.readString();
                Long lA0a4 = parcel.readInt() == 0 ? null : C18O.A0a(parcel);
                String string68 = parcel.readString();
                Integer numA0W11 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                Long lA0c = ECJ.A0c(parcel);
                String string69 = parcel.readString();
                String string70 = parcel.readString();
                String string71 = parcel.readString();
                HighlightsReplyMessageContent highlightsReplyMessageContent = new HighlightsReplyMessageContent();
                highlightsReplyMessageContent.A0M = strA1514;
                highlightsReplyMessageContent.A0P = string55;
                highlightsReplyMessageContent.A01 = j9;
                highlightsReplyMessageContent.A0C = string56;
                highlightsReplyMessageContent.A0L = string57;
                highlightsReplyMessageContent.A00 = j10;
                highlightsReplyMessageContent.A0N = string58;
                highlightsReplyMessageContent.A0O = string59;
                highlightsReplyMessageContent.A0Q = zA1S7;
                highlightsReplyMessageContent.A0D = string60;
                highlightsReplyMessageContent.A0E = string61;
                highlightsReplyMessageContent.A0I = string62;
                highlightsReplyMessageContent.A0F = string63;
                highlightsReplyMessageContent.A04 = numA0W9;
                highlightsReplyMessageContent.A03 = numA0W10;
                highlightsReplyMessageContent.A0J = string64;
                highlightsReplyMessageContent.A07 = lA0a3;
                highlightsReplyMessageContent.A0K = string65;
                highlightsReplyMessageContent.A0G = string66;
                highlightsReplyMessageContent.A0H = string67;
                highlightsReplyMessageContent.A06 = lA0a4;
                highlightsReplyMessageContent.A08 = string68;
                highlightsReplyMessageContent.A02 = numA0W11;
                highlightsReplyMessageContent.A05 = lA0c;
                highlightsReplyMessageContent.A0B = string69;
                highlightsReplyMessageContent.A0A = string70;
                highlightsReplyMessageContent.A09 = string71;
                self = highlightsReplyMessageContent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                AnonymousClass636 anonymousClass636ValueOf = AnonymousClass636.valueOf(AbstractC165627oS.A15(parcel));
                String string72 = parcel.readString();
                Long lA0b2 = ECJ.A0b(parcel);
                CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                String string73 = parcel.readString();
                String string74 = parcel.readString();
                String string75 = parcel.readString();
                String string76 = parcel.readString();
                String string77 = parcel.readString();
                String string78 = parcel.readString();
                String string79 = parcel.readString();
                float f = parcel.readFloat();
                int i24 = parcel.readInt();
                int i25 = parcel.readInt();
                int i26 = parcel.readInt();
                float f2 = parcel.readFloat();
                float f3 = parcel.readFloat();
                float f4 = parcel.readFloat();
                float f5 = parcel.readFloat();
                String string80 = parcel.readString();
                float f6 = parcel.readFloat();
                float f7 = parcel.readFloat();
                float f8 = parcel.readFloat();
                float f9 = parcel.readFloat();
                float f10 = parcel.readFloat();
                String string81 = parcel.readString();
                if (string81.equals("WHITE")) {
                    num3 = C0RG.A00;
                } else if (string81.equals("BLACK")) {
                    num3 = C0RG.A01;
                } else if (string81.equals("AZURE")) {
                    num3 = C0RG.A0C;
                } else if (string81.equals("TURQUOISE")) {
                    num3 = C0RG.A0N;
                } else if (string81.equals("YELLOW")) {
                    num3 = C0RG.A0Y;
                } else if (string81.equals("RED")) {
                    num3 = C0RG.A0j;
                } else if (string81.equals("SALMON")) {
                    num3 = C0RG.A0u;
                } else if (string81.equals("CRANBERRY")) {
                    num3 = C0RG.A15;
                } else if (string81.equals("VIOLET")) {
                    num3 = C0RG.A1G;
                } else if (string81.equals("DARK_BLUE")) {
                    num3 = C0RG.A1O;
                } else if (string81.equals("SKY_BLUE")) {
                    num3 = C0RG.A02;
                } else if (string81.equals("LIME")) {
                    num3 = C0RG.A03;
                } else if (string81.equals("GREEN")) {
                    num3 = C0RG.A04;
                } else if (string81.equals("ORANGE")) {
                    num3 = C0RG.A05;
                } else if (string81.equals("PINK")) {
                    num3 = C0RG.A06;
                } else if (string81.equals("RASPBERRY")) {
                    num3 = C0RG.A07;
                } else if (string81.equals("BLUE_GRAY")) {
                    num3 = C0RG.A08;
                } else if (string81.equals("BEIGE")) {
                    num3 = C0RG.A09;
                } else if (string81.equals("PEACH")) {
                    num3 = C0RG.A0A;
                } else if (string81.equals("MAROON")) {
                    num3 = C0RG.A0B;
                } else if (string81.equals("DARK_BROWN")) {
                    num3 = C0RG.A0D;
                } else if (string81.equals(AbstractC93724aA.A00(754))) {
                    num3 = C0RG.A0E;
                } else if (string81.equals("SILVER")) {
                    num3 = C0RG.A0F;
                } else if (string81.equals("GREY")) {
                    num3 = C0RG.A0G;
                } else if (string81.equals("DUSTY_GREY")) {
                    num3 = C0RG.A0H;
                } else if (string81.equals("DOVE_GRAY")) {
                    num3 = C0RG.A0I;
                } else if (string81.equals("DARK_GREY")) {
                    num3 = C0RG.A0J;
                } else {
                    if (!string81.equals(AbstractC93724aA.A00(571))) {
                        throw AnonymousClass001.A0L(string81);
                    }
                    num3 = C0RG.A0K;
                }
                int i27 = parcel.readInt();
                boolean zA1S8 = C18P.A1S(parcel);
                int[] iArrCreateIntArray = parcel.createIntArray();
                int i28 = parcel.readInt();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                C24750yX.A0G(anonymousClass636ValueOf, 1);
                C24750yX.A0G(num3, 26);
                HighlightsMomentData highlightsMomentData = new HighlightsMomentData();
                highlightsMomentData.A0F = anonymousClass636ValueOf;
                highlightsMomentData.A0O = string72;
                highlightsMomentData.A0I = lA0b2;
                highlightsMomentData.A0G = charSequence;
                highlightsMomentData.A0K = string73;
                highlightsMomentData.A0J = string74;
                highlightsMomentData.A0Q = string75;
                highlightsMomentData.A0P = string76;
                highlightsMomentData.A0N = string77;
                highlightsMomentData.A0L = string78;
                highlightsMomentData.A0M = string79;
                highlightsMomentData.A00 = f;
                highlightsMomentData.A0C = i24;
                highlightsMomentData.A0A = i25;
                highlightsMomentData.A0B = i26;
                highlightsMomentData.A03 = f2;
                highlightsMomentData.A04 = f3;
                highlightsMomentData.A02 = f4;
                highlightsMomentData.A01 = f5;
                highlightsMomentData.A0R = string80;
                highlightsMomentData.A06 = f6;
                highlightsMomentData.A07 = f7;
                highlightsMomentData.A08 = f8;
                highlightsMomentData.A05 = f9;
                highlightsMomentData.A09 = f10;
                highlightsMomentData.A0H = num3;
                highlightsMomentData.A0E = i27;
                highlightsMomentData.A0T = zA1S8;
                highlightsMomentData.A0U = iArrCreateIntArray;
                highlightsMomentData.A0D = i28;
                highlightsMomentData.A0S = arrayListCreateStringArrayList2;
                self = highlightsMomentData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                groupPresenceInfo = HighlightsTabComposerMode.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                groupPresenceInfo = new GroupPresenceInfo(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                groupPresenceInfo = new FolderEntryPointDataModel(CKX.valueOf(AbstractC165627oS.A15(parcel)));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                FoldersEmptyStateDecorImage foldersEmptyStateDecorImage = new FoldersEmptyStateDecorImage();
                foldersEmptyStateDecorImage.A00 = ECI.A03(parcel, foldersEmptyStateDecorImage);
                foldersEmptyStateDecorImage.A01 = parcel.readInt();
                parcelable = foldersEmptyStateDecorImage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                C24750yX.A0G(parcel, 0);
                String string82 = parcel.readString();
                C24750yX.A0G(string82, 0);
                FolderMenuParentSurface folderMenuParentSurface = new FolderMenuParentSurface();
                folderMenuParentSurface.A00 = string82;
                parcelable = folderMenuParentSurface;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                groupPresenceInfo = new MessagePickerPageData(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                AdditionalAction additionalAction = new AdditionalAction();
                if (ECI.A03(parcel, additionalAction) == 0) {
                    additionalAction.A01 = null;
                } else {
                    additionalAction.A01 = FLF.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    additionalAction.A02 = null;
                } else {
                    additionalAction.A02 = parcel.readString();
                }
                additionalAction.A03 = parcel.readString();
                int iA0214 = 0;
                additionalAction.A08 = AnonymousClass001.A1P(parcel.readInt(), 1);
                additionalAction.A09 = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    additionalAction.A00 = null;
                } else {
                    additionalAction.A00 = EnumC34141dR.values()[parcel.readInt()];
                }
                additionalAction.A04 = parcel.readInt() != 0 ? parcel.readString() : null;
                additionalAction.A05 = parcel.readString();
                additionalAction.A06 = C18P.A0j(parcel);
                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                int i29 = parcel.readInt();
                while (iA0214 < i29) {
                    iA0214 = C18O.A02(parcel, hashSetA0x3, iA0214);
                }
                additionalAction.A07 = Collections.unmodifiableSet(hashSetA0x3);
                parcelable = additionalAction;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                AdditionalActionsPage additionalActionsPage = new AdditionalActionsPage();
                ClassLoader classLoaderA0Q3 = C18O.A0Q(additionalActionsPage);
                if (parcel.readInt() == 0) {
                    additionalActionsPage.A05 = null;
                } else {
                    additionalActionsPage.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    additionalActionsPage.A06 = null;
                } else {
                    additionalActionsPage.A06 = parcel.readString();
                }
                int i30 = parcel.readInt();
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(i30);
                int iA0215 = 0;
                int iA016 = 0;
                while (iA016 < i30) {
                    iA016 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u15, iA016);
                }
                additionalActionsPage.A01 = ImmutableList.copyOf((Collection) arrayListA0u15);
                int i31 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i31);
                int iA017 = 0;
                while (iA017 < i31) {
                    iA017 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u16, iA017);
                }
                additionalActionsPage.A02 = ImmutableList.copyOf((Collection) arrayListA0u16);
                if (parcel.readInt() == 0) {
                    additionalActionsPage.A07 = null;
                } else {
                    additionalActionsPage.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    additionalActionsPage.A03 = null;
                } else {
                    int i32 = parcel.readInt();
                    ArrayList arrayListA0u17 = AnonymousClass001.A0u(i32);
                    int iA018 = 0;
                    while (iA018 < i32) {
                        iA018 = C18O.A01(parcel, classLoaderA0Q3, arrayListA0u17, iA018);
                    }
                    additionalActionsPage.A03 = ImmutableList.copyOf((Collection) arrayListA0u17);
                }
                if (parcel.readInt() == 0) {
                    additionalActionsPage.A04 = null;
                } else {
                    additionalActionsPage.A04 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    additionalActionsPage.A00 = null;
                } else {
                    additionalActionsPage.A00 = (ProactiveWarningAdditionalActionsPageConfig) parcel.readParcelable(classLoaderA0Q3);
                }
                additionalActionsPage.A0C = AnonymousClass001.A1P(parcel.readInt(), 1);
                additionalActionsPage.A0D = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    additionalActionsPage.A08 = null;
                } else {
                    additionalActionsPage.A08 = parcel.readString();
                }
                additionalActionsPage.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                additionalActionsPage.A0A = C18P.A0j(parcel);
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                int i33 = parcel.readInt();
                while (iA0215 < i33) {
                    iA0215 = C18O.A02(parcel, hashSetA0x4, iA0215);
                }
                additionalActionsPage.A0B = Collections.unmodifiableSet(hashSetA0x4);
                parcelable = additionalActionsPage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                BlockPage blockPage = new BlockPage();
                ClassLoader classLoaderA0Q4 = C18O.A0Q(blockPage);
                if (parcel.readInt() == 0) {
                    blockPage.A02 = null;
                } else {
                    blockPage.A02 = parcel.readString();
                }
                int iA0216 = 0;
                blockPage.A05 = AnonymousClass001.A1P(parcel.readInt(), 1);
                blockPage.A06 = C18P.A1T(parcel);
                blockPage.A07 = C18P.A1T(parcel);
                blockPage.A08 = C18P.A1T(parcel);
                blockPage.A09 = ECI.A1Y(parcel);
                blockPage.A00 = (User) parcel.readParcelable(classLoaderA0Q4);
                blockPage.A01 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                blockPage.A03 = parcel.readString();
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                int i34 = parcel.readInt();
                while (iA0216 < i34) {
                    iA0216 = C18O.A02(parcel, hashSetA0x5, iA0216);
                }
                blockPage.A04 = Collections.unmodifiableSet(hashSetA0x5);
                parcelable = blockPage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                CustomButton customButton = new CustomButton();
                customButton.A00 = ECI.A0x(parcel, customButton);
                customButton.A01 = parcel.readString();
                parcelable = customButton;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                EvidencePage evidencePage = new EvidencePage();
                ClassLoader classLoaderA0Q5 = C18O.A0Q(evidencePage);
                if (parcel.readInt() == 0) {
                    evidencePage.A05 = null;
                } else {
                    evidencePage.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    evidencePage.A00 = null;
                } else {
                    evidencePage.A00 = FLV.values()[parcel.readInt()];
                }
                if (parcel.readInt() == 0) {
                    evidencePage.A06 = null;
                } else {
                    evidencePage.A06 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    evidencePage.A07 = null;
                } else {
                    evidencePage.A07 = parcel.readString();
                }
                int iA0217 = 0;
                if (parcel.readInt() == 0) {
                    evidencePage.A02 = null;
                } else {
                    int i35 = parcel.readInt();
                    ArrayList arrayListA0u18 = AnonymousClass001.A0u(i35);
                    int iA019 = 0;
                    while (iA019 < i35) {
                        iA019 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u18, iA019);
                    }
                    evidencePage.A02 = ImmutableList.copyOf((Collection) arrayListA0u18);
                }
                evidencePage.A09 = AnonymousClass001.A1P(parcel.readInt(), 1);
                evidencePage.A0A = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    evidencePage.A04 = null;
                } else {
                    evidencePage.A04 = AbstractC93744aC.A0W(parcel);
                }
                evidencePage.A01 = parcel.readInt() != 0 ? (User) parcel.readParcelable(classLoaderA0Q5) : null;
                int i36 = parcel.readInt();
                ArrayList arrayListA0u19 = AnonymousClass001.A0u(i36);
                int iA0110 = 0;
                while (iA0110 < i36) {
                    iA0110 = C18O.A01(parcel, classLoaderA0Q5, arrayListA0u19, iA0110);
                }
                evidencePage.A03 = ImmutableList.copyOf((Collection) arrayListA0u19);
                HashSet hashSetA0x6 = AnonymousClass001.A0x();
                int i37 = parcel.readInt();
                while (iA0217 < i37) {
                    iA0217 = C18O.A02(parcel, hashSetA0x6, iA0217);
                }
                evidencePage.A08 = Collections.unmodifiableSet(hashSetA0x6);
                parcelable = evidencePage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                EvidenceSearchPage evidenceSearchPage = new EvidenceSearchPage();
                if (ECI.A03(parcel, evidenceSearchPage) == 0) {
                    evidenceSearchPage.A02 = null;
                } else {
                    evidenceSearchPage.A02 = parcel.readString();
                }
                evidenceSearchPage.A01 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                int i38 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i38);
                int iA0218 = 0;
                for (int i39 = 0; i39 < i38; i39++) {
                    arrayListA0u20.add(EnumC32448FKq.values()[parcel.readInt()]);
                }
                evidenceSearchPage.A00 = ImmutableList.copyOf((Collection) arrayListA0u20);
                evidenceSearchPage.A03 = C18P.A0j(parcel);
                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                int i40 = parcel.readInt();
                while (iA0218 < i40) {
                    iA0218 = C18O.A02(parcel, hashSetA0x7, iA0218);
                }
                evidenceSearchPage.A04 = Collections.unmodifiableSet(hashSetA0x7);
                parcelable = evidenceSearchPage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                FRXEvidencePrompt fRXEvidencePrompt = new FRXEvidencePrompt();
                if (ECI.A03(parcel, fRXEvidencePrompt) == 0) {
                    fRXEvidencePrompt.A00 = null;
                } else {
                    fRXEvidencePrompt.A00 = FLV.values()[parcel.readInt()];
                }
                int i41 = parcel.readInt();
                ArrayList arrayListA0u21 = AnonymousClass001.A0u(i41);
                int iA0219 = 0;
                for (int i42 = 0; i42 < i41; i42++) {
                    arrayListA0u21.add(EnumC32448FKq.values()[parcel.readInt()]);
                }
                fRXEvidencePrompt.A01 = ImmutableList.copyOf((Collection) arrayListA0u21);
                fRXEvidencePrompt.A02 = parcel.readInt() != 0 ? parcel.readString() : null;
                fRXEvidencePrompt.A03 = C18P.A0j(parcel);
                HashSet hashSetA0x8 = AnonymousClass001.A0x();
                int i43 = parcel.readInt();
                while (iA0219 < i43) {
                    iA0219 = C18O.A02(parcel, hashSetA0x8, iA0219);
                }
                fRXEvidencePrompt.A04 = Collections.unmodifiableSet(hashSetA0x8);
                parcelable = fRXEvidencePrompt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C24750yX.A0G(parcel, 0);
                FRXPage fRXPage = new FRXPage();
                fRXPage.A05 = (FeedbackPage) C18O.A07(parcel, FeedbackPage.class);
                fRXPage.A07 = (MarketplaceFeedbackPage) C18O.A07(parcel, MarketplaceFeedbackPage.class);
                fRXPage.A01 = (AdditionalActionsPage) C18O.A07(parcel, AdditionalActionsPage.class);
                fRXPage.A02 = (BlockPage) C18O.A07(parcel, BlockPage.class);
                fRXPage.A06 = (GroupMembersPage) C18O.A07(parcel, GroupMembersPage.class);
                fRXPage.A03 = (EvidencePage) C18O.A07(parcel, EvidencePage.class);
                fRXPage.A04 = (EvidenceSearchPage) C18O.A07(parcel, EvidenceSearchPage.class);
                fRXPage.A00 = parcel.readInt();
                fRXPage.A08 = parcel.readString();
                self = fRXPage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                FRXParams fRXParams = new FRXParams();
                ClassLoader classLoaderA0Q6 = C18O.A0Q(fRXParams);
                if (parcel.readInt() == 0) {
                    fRXParams.A0C = null;
                } else {
                    fRXParams.A0C = parcel.readString();
                }
                int iA0220 = 0;
                fRXParams.A0F = AnonymousClass001.A1P(parcel.readInt(), 1);
                fRXParams.A06 = (MigColorScheme) parcel.readParcelable(classLoaderA0Q6);
                fRXParams.A09 = EnumC113315Th.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    fRXParams.A01 = null;
                } else {
                    fRXParams.A01 = (FRXEvidencePrompt) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    fRXParams.A0B = null;
                } else {
                    fRXParams.A0B = AbstractC22359AkK.A0u(parcel, 6);
                }
                if (parcel.readInt() == 0) {
                    fRXParams.A0A = null;
                } else {
                    int i44 = parcel.readInt();
                    ArrayList arrayListA0u22 = AnonymousClass001.A0u(i44);
                    int iA0111 = 0;
                    while (iA0111 < i44) {
                        iA0111 = C18O.A01(parcel, classLoaderA0Q6, arrayListA0u22, iA0111);
                    }
                    fRXParams.A0A = ImmutableList.copyOf((Collection) arrayListA0u22);
                }
                fRXParams.A0G = C18P.A1T(parcel);
                fRXParams.A00 = EnumC113335Tj.values()[parcel.readInt()];
                if (parcel.readInt() == 0) {
                    fRXParams.A03 = null;
                } else {
                    fRXParams.A03 = (Message) Message.CREATOR.createFromParcel(parcel);
                }
                fRXParams.A0D = parcel.readString();
                if (parcel.readInt() == 0) {
                    fRXParams.A07 = null;
                } else {
                    fRXParams.A07 = (User) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    fRXParams.A08 = null;
                } else {
                    fRXParams.A08 = (UserKey) parcel.readParcelable(classLoaderA0Q6);
                }
                if (parcel.readInt() == 0) {
                    fRXParams.A02 = null;
                } else {
                    fRXParams.A02 = (ProactiveWarningParams) parcel.readParcelable(classLoaderA0Q6);
                }
                fRXParams.A0H = C18P.A1T(parcel);
                fRXParams.A0I = C18P.A1T(parcel);
                fRXParams.A0J = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    fRXParams.A04 = null;
                } else {
                    fRXParams.A04 = (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                }
                fRXParams.A05 = parcel.readInt() != 0 ? (ThreadSummary) ThreadSummary.CREATOR.createFromParcel(parcel) : null;
                fRXParams.A0K = ECI.A1Y(parcel);
                HashSet hashSetA0x9 = AnonymousClass001.A0x();
                int i45 = parcel.readInt();
                while (iA0220 < i45) {
                    iA0220 = C18O.A02(parcel, hashSetA0x9, iA0220);
                }
                fRXParams.A0E = Collections.unmodifiableSet(hashSetA0x9);
                parcelable = fRXParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                FRXReportConfirmationPrompt fRXReportConfirmationPrompt = new FRXReportConfirmationPrompt();
                fRXReportConfirmationPrompt.A00 = ECI.A0x(parcel, fRXReportConfirmationPrompt);
                fRXReportConfirmationPrompt.A01 = parcel.readString();
                fRXReportConfirmationPrompt.A02 = parcel.readString();
                fRXReportConfirmationPrompt.A03 = parcel.readString();
                parcelable = fRXReportConfirmationPrompt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                FeedbackPage feedbackPage = new FeedbackPage();
                ClassLoader classLoaderA0Q7 = C18O.A0Q(feedbackPage);
                if (parcel.readInt() == 0) {
                    feedbackPage.A02 = null;
                } else {
                    feedbackPage.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    feedbackPage.A03 = null;
                } else {
                    feedbackPage.A03 = parcel.readString();
                }
                int i46 = parcel.readInt();
                ArrayList arrayListA0u23 = AnonymousClass001.A0u(i46);
                int iA0221 = 0;
                int iA0112 = 0;
                while (iA0112 < i46) {
                    iA0112 = C18O.A01(parcel, classLoaderA0Q7, arrayListA0u23, iA0112);
                }
                feedbackPage.A00 = ImmutableList.copyOf((Collection) arrayListA0u23);
                feedbackPage.A09 = AnonymousClass001.A1P(parcel.readInt(), 1);
                feedbackPage.A0A = ECI.A1Y(parcel);
                if (parcel.readInt() == 0) {
                    feedbackPage.A04 = null;
                } else {
                    feedbackPage.A04 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    feedbackPage.A01 = null;
                } else {
                    feedbackPage.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    feedbackPage.A05 = null;
                } else {
                    feedbackPage.A05 = parcel.readString();
                }
                feedbackPage.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                feedbackPage.A07 = C18P.A0j(parcel);
                HashSet hashSetA0x10 = AnonymousClass001.A0x();
                int i47 = parcel.readInt();
                while (iA0221 < i47) {
                    iA0221 = C18O.A02(parcel, hashSetA0x10, iA0221);
                }
                feedbackPage.A08 = Collections.unmodifiableSet(hashSetA0x10);
                parcelable = feedbackPage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                FeedbackSubmissionResult feedbackSubmissionResult = new FeedbackSubmissionResult();
                ClassLoader classLoaderA0Q8 = C18O.A0Q(feedbackSubmissionResult);
                int i48 = parcel.readInt();
                ArrayList arrayListA0u24 = AnonymousClass001.A0u(i48);
                int iA0113 = 0;
                int iA0114 = 0;
                while (iA0114 < i48) {
                    iA0114 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u24, iA0114);
                }
                feedbackSubmissionResult.A02 = ImmutableList.copyOf((Collection) arrayListA0u24);
                int i49 = parcel.readInt();
                ArrayList arrayListA0u25 = AnonymousClass001.A0u(i49);
                int iA0115 = 0;
                while (iA0115 < i49) {
                    iA0115 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u25, iA0115);
                }
                feedbackSubmissionResult.A03 = ImmutableList.copyOf((Collection) arrayListA0u25);
                if (parcel.readInt() == 0) {
                    feedbackSubmissionResult.A00 = null;
                } else {
                    feedbackSubmissionResult.A00 = (FRXEvidencePrompt) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    feedbackSubmissionResult.A01 = null;
                } else {
                    feedbackSubmissionResult.A01 = (FRXReportConfirmationPrompt) parcel.readParcelable(classLoaderA0Q8);
                }
                if (parcel.readInt() == 0) {
                    feedbackSubmissionResult.A05 = null;
                } else {
                    feedbackSubmissionResult.A05 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    feedbackSubmissionResult.A04 = null;
                } else {
                    int i50 = parcel.readInt();
                    ArrayList arrayListA0u26 = AnonymousClass001.A0u(i50);
                    while (iA0113 < i50) {
                        iA0113 = C18O.A01(parcel, classLoaderA0Q8, arrayListA0u26, iA0113);
                    }
                    feedbackSubmissionResult.A04 = ImmutableList.copyOf((Collection) arrayListA0u26);
                }
                feedbackSubmissionResult.A06 = parcel.readString();
                if (parcel.readInt() == 0) {
                    feedbackSubmissionResult.A07 = null;
                } else {
                    feedbackSubmissionResult.A07 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    feedbackSubmissionResult.A08 = null;
                } else {
                    feedbackSubmissionResult.A08 = parcel.readString();
                }
                feedbackSubmissionResult.A09 = parcel.readInt() != 0 ? parcel.readString() : null;
                feedbackSubmissionResult.A0A = C18P.A0j(parcel);
                parcelable = feedbackSubmissionResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                FeedbackTag feedbackTag = new FeedbackTag();
                ClassLoader classLoaderA0Q9 = C18O.A0Q(feedbackTag);
                int i51 = parcel.readInt();
                ArrayList arrayListA0u27 = AnonymousClass001.A0u(i51);
                int iA0116 = 0;
                while (iA0116 < i51) {
                    iA0116 = C18O.A01(parcel, classLoaderA0Q9, arrayListA0u27, iA0116);
                }
                feedbackTag.A00 = ImmutableList.copyOf((Collection) arrayListA0u27);
                feedbackTag.A04 = AnonymousClass001.A1P(parcel.readInt(), 1);
                feedbackTag.A05 = C18P.A1T(parcel);
                feedbackTag.A06 = ECI.A1Z(parcel);
                feedbackTag.A01 = ECJ.A0h(parcel);
                feedbackTag.A02 = parcel.readString();
                feedbackTag.A03 = parcel.readString();
                parcelable = feedbackTag;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                GroupMembersPage groupMembersPage = new GroupMembersPage();
                ClassLoader classLoaderA0Q10 = C18O.A0Q(groupMembersPage);
                if (parcel.readInt() == 0) {
                    groupMembersPage.A04 = null;
                } else {
                    groupMembersPage.A04 = parcel.readString();
                }
                int i52 = parcel.readInt();
                ArrayList arrayListA0u28 = AnonymousClass001.A0u(i52);
                int iA0222 = 0;
                int iA0117 = 0;
                while (iA0117 < i52) {
                    iA0117 = C18O.A01(parcel, classLoaderA0Q10, arrayListA0u28, iA0117);
                }
                groupMembersPage.A00 = ImmutableList.copyOf((Collection) arrayListA0u28);
                if (parcel.readInt() == 0) {
                    groupMembersPage.A02 = null;
                } else {
                    groupMembersPage.A02 = AbstractC93744aC.A0W(parcel);
                }
                int i53 = parcel.readInt();
                ArrayList arrayListA0u29 = AnonymousClass001.A0u(i53);
                int iA0223 = 0;
                while (iA0223 < i53) {
                    iA0223 = C18O.A02(parcel, arrayListA0u29, iA0223);
                }
                groupMembersPage.A01 = ImmutableList.copyOf((Collection) arrayListA0u29);
                groupMembersPage.A03 = parcel.readInt() != 0 ? AbstractC22359AkK.A0u(parcel, 3) : null;
                HashSet hashSetA0x11 = AnonymousClass001.A0x();
                int i54 = parcel.readInt();
                while (iA0222 < i54) {
                    iA0222 = C18O.A02(parcel, hashSetA0x11, iA0222);
                }
                groupMembersPage.A05 = Collections.unmodifiableSet(hashSetA0x11);
                parcelable = groupMembersPage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                InfoItem infoItem = new InfoItem();
                infoItem.A00 = ECI.A0x(parcel, infoItem);
                infoItem.A01 = parcel.readString();
                parcelable = infoItem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                MarketplaceFeedbackPage marketplaceFeedbackPage = new MarketplaceFeedbackPage();
                ClassLoader classLoaderA0Q11 = C18O.A0Q(marketplaceFeedbackPage);
                if (parcel.readInt() == 0) {
                    marketplaceFeedbackPage.A02 = null;
                } else {
                    marketplaceFeedbackPage.A02 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    marketplaceFeedbackPage.A03 = null;
                } else {
                    marketplaceFeedbackPage.A03 = parcel.readString();
                }
                int i55 = parcel.readInt();
                ArrayList arrayListA0u30 = AnonymousClass001.A0u(i55);
                int iA0224 = 0;
                int iA0118 = 0;
                while (iA0118 < i55) {
                    iA0118 = C18O.A01(parcel, classLoaderA0Q11, arrayListA0u30, iA0118);
                }
                marketplaceFeedbackPage.A00 = ImmutableList.copyOf((Collection) arrayListA0u30);
                if (parcel.readInt() == 0) {
                    marketplaceFeedbackPage.A04 = null;
                } else {
                    marketplaceFeedbackPage.A04 = parcel.readString();
                }
                marketplaceFeedbackPage.A09 = AnonymousClass001.A1P(parcel.readInt(), 1);
                marketplaceFeedbackPage.A0A = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    marketplaceFeedbackPage.A01 = null;
                } else {
                    marketplaceFeedbackPage.A01 = AbstractC93744aC.A0W(parcel);
                }
                if (parcel.readInt() == 0) {
                    marketplaceFeedbackPage.A05 = null;
                } else {
                    marketplaceFeedbackPage.A05 = parcel.readString();
                }
                marketplaceFeedbackPage.A0B = ECI.A1Y(parcel);
                marketplaceFeedbackPage.A06 = parcel.readInt() != 0 ? parcel.readString() : null;
                marketplaceFeedbackPage.A07 = C18P.A0j(parcel);
                HashSet hashSetA0x12 = AnonymousClass001.A0x();
                int i56 = parcel.readInt();
                while (iA0224 < i56) {
                    iA0224 = C18O.A02(parcel, hashSetA0x12, iA0224);
                }
                marketplaceFeedbackPage.A08 = Collections.unmodifiableSet(hashSetA0x12);
                parcelable = marketplaceFeedbackPage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfig = new ProactiveWarningAdditionalActionsPageConfig();
                ClassLoader classLoaderA0Q12 = C18O.A0Q(proactiveWarningAdditionalActionsPageConfig);
                if (parcel.readInt() == 0) {
                    proactiveWarningAdditionalActionsPageConfig.A00 = null;
                } else {
                    proactiveWarningAdditionalActionsPageConfig.A00 = (User) parcel.readParcelable(classLoaderA0Q12);
                }
                proactiveWarningAdditionalActionsPageConfig.A01 = parcel.readInt() != 0 ? (User) parcel.readParcelable(classLoaderA0Q12) : null;
                proactiveWarningAdditionalActionsPageConfig.A02 = AnonymousClass001.A1P(parcel.readInt(), 1);
                proactiveWarningAdditionalActionsPageConfig.A03 = C18P.A1T(parcel);
                proactiveWarningAdditionalActionsPageConfig.A04 = C18P.A1T(parcel);
                proactiveWarningAdditionalActionsPageConfig.A05 = ECI.A1Z(parcel);
                parcelable = proactiveWarningAdditionalActionsPageConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                ProactiveWarningParams proactiveWarningParams = new ProactiveWarningParams();
                proactiveWarningParams.A00 = ECI.A03(parcel, proactiveWarningParams) == 0 ? null : parcel.readString();
                proactiveWarningParams.A01 = parcel.readString();
                proactiveWarningParams.A02 = parcel.readString();
                parcelable = proactiveWarningParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                ProactiveWarningInfo proactiveWarningInfo = new ProactiveWarningInfo();
                proactiveWarningInfo.A02 = ECI.A0x(parcel, proactiveWarningInfo);
                if (parcel.readInt() == 0) {
                    proactiveWarningInfo.A03 = null;
                } else {
                    proactiveWarningInfo.A03 = parcel.readString();
                }
                if (parcel.readInt() == 0) {
                    proactiveWarningInfo.A04 = null;
                } else {
                    proactiveWarningInfo.A04 = parcel.readString();
                }
                proactiveWarningInfo.A05 = parcel.readString();
                proactiveWarningInfo.A01 = parcel.readInt() != 0 ? (QuickPromotionDefinition) QuickPromotionDefinition.CREATOR.createFromParcel(parcel) : null;
                proactiveWarningInfo.A06 = C18P.A0j(parcel);
                proactiveWarningInfo.A07 = parcel.readString();
                proactiveWarningInfo.A08 = parcel.readString();
                proactiveWarningInfo.A00 = parcel.readInt();
                parcelable = proactiveWarningInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                C24750yX.A0G(parcel, 0);
                FRXNavState fRXNavState = new FRXNavState();
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(FRXPage.CREATOR);
                if (arrayListCreateTypedArrayList == null) {
                    arrayListCreateTypedArrayList = AnonymousClass001.A0t();
                }
                fRXNavState.A00 = arrayListCreateTypedArrayList;
                self = fRXNavState;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                String strA1515 = AbstractC165627oS.A15(parcel);
                String string83 = parcel.readString();
                String string84 = parcel.readString();
                String string85 = parcel.readString();
                String string86 = parcel.readString();
                String string87 = parcel.readString();
                PushProperty pushProperty3 = (PushProperty) C18O.A07(parcel, MessengerContactInviteNotification.class);
                boolean zA1S9 = C18P.A1S(parcel);
                C24750yX.A0G(strA1515, 1);
                AbstractC22363AkO.A1V(string83, string84, string85, string86, string87);
                MessengerContactInviteNotification messengerContactInviteNotification = new MessengerContactInviteNotification(EnumC83273tb.A2a, pushProperty3);
                messengerContactInviteNotification.A06 = strA1515;
                messengerContactInviteNotification.A01 = string83;
                messengerContactInviteNotification.A03 = string84;
                messengerContactInviteNotification.A04 = string85;
                messengerContactInviteNotification.A02 = string86;
                messengerContactInviteNotification.A05 = string87;
                messengerContactInviteNotification.A00 = pushProperty3;
                messengerContactInviteNotification.A07 = zA1S9;
                self = messengerContactInviteNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                C24750yX.A0G(parcel, 0);
                LiveLocationParams liveLocationParams = new LiveLocationParams();
                liveLocationParams.A01 = parcel.readString();
                Parcelable parcelableA07 = C18O.A07(parcel, ThreadKey.class);
                if (parcelableA07 == null) {
                    throw AnonymousClass001.A0O();
                }
                liveLocationParams.A00 = (ThreadKey) parcelableA07;
                self = liveLocationParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                String strA1516 = AbstractC165627oS.A15(parcel);
                String string88 = parcel.readString();
                String string89 = parcel.readString();
                Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
                Double dValueOf4 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
                String string90 = parcel.readString();
                String string91 = parcel.readString();
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                boolean zA1S10 = C18P.A1S(parcel);
                boolean zA1S11 = C18P.A1S(parcel);
                boolean z2 = parcel.readInt() != 0;
                String string92 = parcel.readString();
                Double dValueOf5 = parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null;
                NearbyPlace nearbyPlace = new NearbyPlace();
                nearbyPlace.A06 = strA1516;
                nearbyPlace.A07 = string88;
                nearbyPlace.A08 = string89;
                nearbyPlace.A01 = dValueOf3;
                nearbyPlace.A02 = dValueOf4;
                nearbyPlace.A04 = string90;
                nearbyPlace.A05 = string91;
                nearbyPlace.A0A = zA1N;
                nearbyPlace.A09 = zA1S10;
                nearbyPlace.A0B = zA1S11;
                nearbyPlace.A0C = z2;
                nearbyPlace.A03 = string92;
                nearbyPlace.A00 = dValueOf5;
                groupPresenceInfo = nearbyPlace;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                LocationPermissionRequest locationPermissionRequest = new LocationPermissionRequest();
                locationPermissionRequest.A02 = AbstractC93754aD.A1R(ECI.A03(parcel, locationPermissionRequest));
                locationPermissionRequest.A01 = ECJ.A0h(parcel);
                locationPermissionRequest.A00 = AbstractC22359AkK.A0u(parcel, 2);
                parcelable = locationPermissionRequest;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                groupPresenceInfo = new MagicWord(parcel);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                MagicWordRange magicWordRange = new MagicWordRange();
                ClassLoader classLoaderA0Q13 = C18O.A0Q(magicWordRange);
                magicWordRange.A03 = ECI.A1X(parcel);
                magicWordRange.A00 = parcel.readInt();
                magicWordRange.A02 = parcel.readInt() == 0 ? null : (MagicWord) parcel.readParcelable(classLoaderA0Q13);
                magicWordRange.A01 = parcel.readInt();
                parcelable = magicWordRange;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                String strA1517 = AbstractC165627oS.A15(parcel);
                String string93 = parcel.readString();
                ThreadKey threadKey = (ThreadKey) C18O.A07(parcel, MarketingMessagesUnreadOptinReminderNotification.class);
                PushProperty pushProperty4 = (PushProperty) C18O.A07(parcel, MarketingMessagesUnreadOptinReminderNotification.class);
                C18Q.A0W(strA1517, string93, threadKey);
                MarketingMessagesUnreadOptinReminderNotification marketingMessagesUnreadOptinReminderNotification = new MarketingMessagesUnreadOptinReminderNotification(EnumC83273tb.A1m, pushProperty4);
                marketingMessagesUnreadOptinReminderNotification.A03 = strA1517;
                marketingMessagesUnreadOptinReminderNotification.A02 = string93;
                marketingMessagesUnreadOptinReminderNotification.A00 = threadKey;
                marketingMessagesUnreadOptinReminderNotification.A01 = pushProperty4;
                self = marketingMessagesUnreadOptinReminderNotification;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                ShippingCarrier shippingCarrier = new ShippingCarrier();
                shippingCarrier.A00 = ECI.A03(parcel, shippingCarrier) != 0 ? parcel.readString() : null;
                shippingCarrier.A01 = C18P.A0j(parcel);
                parcelable = shippingCarrier;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 84:
                C24750yX.A0G(parcel, 0);
                groupPresenceInfo = new DownloadPhotosParams((ImmutableList) parcel.readSerializable(), AbstractC209789yZ.A00(parcel.readString()), AnonymousClass001.A1N(parcel.readInt()), parcel.readInt() != 0);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 85:
                C24750yX.A0G(parcel, 0);
                VideoAttachmentData videoAttachmentData = (VideoAttachmentData) C18O.A07(parcel, DownloadVideoParams.class);
                Integer numA00 = parcel.readInt() == 0 ? null : AbstractC209789yZ.A00(parcel.readString());
                DownloadVideoParams downloadVideoParams = new DownloadVideoParams();
                downloadVideoParams.A00 = videoAttachmentData;
                downloadVideoParams.A01 = numA00;
                self = downloadVideoParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                groupPresenceInfo = new PhotoToDownload((ThreadKey) C18O.A07(parcel, PhotoToDownload.class), parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel)), AbstractC165627oS.A15(parcel), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                Integer numA002 = ECI.A01(parcel) == 0 ? null : AbstractC209789yZ.A00(parcel.readString());
                Uri uri2 = (Uri) C18O.A07(parcel, SaveMediaParams.class);
                FileLocationScopeParcelable fileLocationScopeParcelable = (FileLocationScopeParcelable) C18O.A07(parcel, SaveMediaParams.class);
                boolean zA1N2 = AnonymousClass001.A1N(parcel.readInt());
                boolean z3 = parcel.readInt() != 0;
                String string94 = parcel.readString();
                String string95 = parcel.readString();
                SaveMediaParams saveMediaParams = new SaveMediaParams();
                saveMediaParams.A02 = numA002;
                saveMediaParams.A00 = uri2;
                saveMediaParams.A01 = fileLocationScopeParcelable;
                saveMediaParams.A05 = zA1N2;
                saveMediaParams.A06 = z3;
                saveMediaParams.A04 = string94;
                saveMediaParams.A03 = string95;
                self = saveMediaParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                int iA0119 = ECI.A01(parcel);
                ArrayList arrayListA0u31 = AnonymousClass001.A0u(iA0119);
                int iA0225 = 0;
                while (iA0225 != iA0119) {
                    iA0225 = ECI.A02(parcel, SaveMediaParams.CREATOR, arrayListA0u31, iA0225);
                }
                Integer numA003 = AbstractC209789yZ.A00(parcel.readString());
                boolean z4 = parcel.readInt() != 0;
                C24750yX.A0G(numA003, 2);
                SaveMultipleMediaParams saveMultipleMediaParams = new SaveMultipleMediaParams();
                saveMultipleMediaParams.A01 = arrayListA0u31;
                saveMultipleMediaParams.A00 = numA003;
                saveMultipleMediaParams.A02 = z4;
                self = saveMultipleMediaParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                String strA1518 = AbstractC165627oS.A15(parcel);
                if (strA1518.equals("DOWNLOADED")) {
                    num4 = C0RG.A00;
                } else if (strA1518.equals("PRE_EXISTING")) {
                    num4 = C0RG.A01;
                } else if (strA1518.equals("FAILURE")) {
                    num4 = C0RG.A0C;
                } else {
                    if (!strA1518.equals("NO_PERMISSION")) {
                        throw AnonymousClass001.A0L(strA1518);
                    }
                    num4 = C0RG.A0N;
                }
                groupPresenceInfo = new DownloadedMedia((Uri) C18O.A07(parcel, DownloadedMedia.class), num4);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                String strA1519 = AbstractC165627oS.A15(parcel);
                if (strA1519 == null) {
                    strA1519 = "";
                }
                String string96 = parcel.readString();
                String str = string96 != null ? string96 : "";
                Uri uriFromFile = (Uri) C18O.A07(parcel, Uri.class);
                if (uriFromFile == null) {
                    uriFromFile = Uri.fromFile(null);
                    C24750yX.A0C(uriFromFile);
                }
                groupPresenceInfo = new Folder(uriFromFile, strA1519, str, parcel.readInt(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                C24750yX.A0G(parcel, 0);
                boolean zA0L = C51T.A0L(parcel);
                boolean zA0L2 = C51T.A0L(parcel);
                LoadFolderParams loadFolderParams = new LoadFolderParams();
                loadFolderParams.A00 = zA0L;
                loadFolderParams.A01 = zA0L2;
                self = loadFolderParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                C24750yX.A0G(parcel, 0);
                LocalMediaFolderResult localMediaFolderResult = new LocalMediaFolderResult();
                localMediaFolderResult.A00 = C51T.A00(parcel, Folder.CREATOR);
                self = localMediaFolderResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                LocalMediaLoaderParams localMediaLoaderParams = new LocalMediaLoaderParams();
                localMediaLoaderParams.A05 = C51T.A0L(parcel);
                localMediaLoaderParams.A04 = C51T.A0L(parcel);
                localMediaLoaderParams.A06 = C51T.A0L(parcel);
                localMediaLoaderParams.A00 = parcel.readInt();
                localMediaLoaderParams.A03 = parcel.readString();
                Parcelable parcelableA072 = C18O.A07(parcel, MediaResourceSendSource.class);
                Preconditions.checkNotNull(parcelableA072);
                localMediaLoaderParams.A02 = (MediaResourceSendSource) parcelableA072;
                localMediaLoaderParams.A01 = parcel.readLong();
                parcelable = localMediaLoaderParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 94:
                C24750yX.A0G(parcel, 0);
                CropImageParams cropImageParams = new CropImageParams();
                cropImageParams.A02 = parcel.readInt();
                cropImageParams.A03 = parcel.readInt();
                cropImageParams.A00 = parcel.readInt();
                cropImageParams.A01 = parcel.readInt();
                cropImageParams.A04 = C51T.A0L(parcel);
                self = cropImageParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 95:
                C24750yX.A0G(parcel, 0);
                PickMediaDialogParams pickMediaDialogParams = new PickMediaDialogParams();
                Serializable serializable = parcel.readSerializable();
                if (serializable == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                pickMediaDialogParams.A01 = (FKM) serializable;
                Parcelable parcelableA073 = C18O.A07(parcel, CropImageParams.class);
                if (parcelableA073 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                pickMediaDialogParams.A00 = (CropImageParams) parcelableA073;
                pickMediaDialogParams.A04 = C51T.A0L(parcel);
                pickMediaDialogParams.A05 = C51T.A0L(parcel);
                Serializable serializable2 = parcel.readSerializable();
                if (serializable2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                pickMediaDialogParams.A02 = (ImmutableSet) serializable2;
                String string97 = parcel.readString();
                pickMediaDialogParams.A03 = (string97 == null || string97.length() == 0) ? null : parcel.readString();
                self = pickMediaDialogParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 96:
                C24750yX.A0G(parcel, 0);
                PhotoQuality photoQuality = new PhotoQuality();
                photoQuality.A01 = parcel.readInt();
                photoQuality.A00 = parcel.readInt();
                self = photoQuality;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = self;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 97:
                XMACacheData xMACacheData = new XMACacheData();
                xMACacheData.dashManifest = parcel.readString();
                xMACacheData.progressiveUrl = parcel.readString();
                xMACacheData.timeStamp = parcel.readLong();
                parcelable = xMACacheData;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 98:
                ReshareHubExtensionParams reshareHubExtensionParams = new ReshareHubExtensionParams();
                AbstractC22353AkE.A1T(reshareHubExtensionParams);
                reshareHubExtensionParams.A01 = AbstractC22359AkK.A0u(parcel, 2);
                reshareHubExtensionParams.A02 = parcel.readString();
                reshareHubExtensionParams.A00 = parcel.readInt() == 0 ? null : (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                parcelable = reshareHubExtensionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 99:
                ReshareHubPreviewModel reshareHubPreviewModel = new ReshareHubPreviewModel();
                reshareHubPreviewModel.A05 = ECI.A0x(parcel, reshareHubPreviewModel);
                reshareHubPreviewModel.A00 = parcel.readInt();
                reshareHubPreviewModel.A06 = parcel.readString();
                reshareHubPreviewModel.A07 = parcel.readString();
                reshareHubPreviewModel.A08 = parcel.readString();
                reshareHubPreviewModel.A01 = parcel.readInt();
                reshareHubPreviewModel.A09 = parcel.readString();
                reshareHubPreviewModel.A0A = parcel.readString();
                reshareHubPreviewModel.A02 = parcel.readInt();
                reshareHubPreviewModel.A0B = parcel.readString();
                reshareHubPreviewModel.A0C = parcel.readString();
                reshareHubPreviewModel.A03 = FLJ.values()[parcel.readInt()];
                reshareHubPreviewModel.A04 = parcel.readInt() == 0 ? null : (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel);
                parcelable = reshareHubPreviewModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                groupPresenceInfo = parcelable;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f1685$t) {
            case 0:
                return new UserAction[i];
            case 1:
                return new UserAction.User.Other[i];
            case 2:
                return new UserAction.User.Self[i];
            case 3:
                return new DeviceInfo[i];
            case 4:
                return new BottomSheetState.Error[i];
            case 5:
                return new BottomSheetState.Hidden[i];
            case 6:
                return new BottomSheetState.LoadingDeviceList[i];
            case 7:
                return new BottomSheetState.Visible[i];
            case 8:
                return new Lce.Content[i];
            case 9:
                return new Lce.Failure[i];
            case 10:
                return new Lce.Loading[i];
            case 11:
                return new ViewState.Error[i];
            case 12:
                return new ViewState.Init[i];
            case 13:
                return new ViewState.Loading[i];
            case 14:
                return new ViewState.Success[i];
            case 15:
                return new Lce.Content[i];
            case 16:
                return new Lce.Error[i];
            case 17:
                return new Lce.Loading[i];
            case 18:
                return new MaybeRetryableError[i];
            case 19:
                return new EventData[i];
            case 20:
                return new EventReminderNotification[i];
            case 21:
                return new EventReminderEditTimeParams[i];
            case 22:
                return new ExtensionIconModel[i];
            case 23:
                return new ExtensionParams[i];
            case 24:
                return new FamilyCenterNotification[i];
            case 25:
                return new FontAsset[i];
            case 26:
                return new FriendRequestNotification[i];
            case 27:
                return new GamesDiscoveryExtensionParams[i];
            case 28:
                return new GamesStartConfig[i];
            case 29:
                return new InstantGameChannel[i];
            case 30:
                return new GamesPushNotificationSettings[i];
            case 31:
                return new InstantGamePushNotificationState[i];
            case 32:
                return new CreateCustomizableGroupParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new CreateGroupFragmentParams[i];
            case 34:
                return new GroupCreationParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new LoggingParams[i];
            case 36:
                return new GroupInviteLinkData[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new GroupMemberSeeAllRowItem[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new EmptyStateDecorImage[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new HighlightsTabFeedLoaderState[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new ChatWithFriendsRecViewModel[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new HighlightsAttachmentContent[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new HighlightsEventContent[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new HighlightsFeedContent[i];
            case 44:
                return new HighlightsGenAiContent[i];
            case 45:
                return new HighlightsImmersiveMessageContent[i];
            case 46:
                return new HighlightsMemberContent[i];
            case 47:
                return new HighlightsReactionContent[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new HighlightsReplyMessageContent[i];
            case 49:
                return new HighlightsMomentData[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new HighlightsTabComposerMode[i];
            case 51:
                return new GroupPresenceInfo[i];
            case 52:
                return new FolderEntryPointDataModel[i];
            case 53:
                return new FoldersEmptyStateDecorImage[i];
            case 54:
                return new FolderMenuParentSurface[i];
            case 55:
                return new MessagePickerPageData[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new AdditionalAction[i];
            case 57:
                return new AdditionalActionsPage[i];
            case 58:
                return new BlockPage[i];
            case 59:
                return new CustomButton[i];
            case 60:
                return new EvidencePage[i];
            case 61:
                return new EvidenceSearchPage[i];
            case 62:
                return new FRXEvidencePrompt[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new FRXPage[i];
            case 64:
                return new FRXParams[i];
            case 65:
                return new FRXReportConfirmationPrompt[i];
            case 66:
                return new FeedbackPage[i];
            case 67:
                return new FeedbackSubmissionResult[i];
            case 68:
                return new FeedbackTag[i];
            case 69:
                return new GroupMembersPage[i];
            case 70:
                return new InfoItem[i];
            case 71:
                return new MarketplaceFeedbackPage[i];
            case 72:
                return new ProactiveWarningAdditionalActionsPageConfig[i];
            case 73:
                return new ProactiveWarningParams[i];
            case 74:
                return new ProactiveWarningInfo[i];
            case 75:
                return new FRXNavState[i];
            case 76:
                return new MessengerContactInviteNotification[i];
            case 77:
                return new LiveLocationParams[i];
            case 78:
                return new NearbyPlace[i];
            case 79:
                return new LocationPermissionRequest[i];
            case 80:
                return new MagicWord[i];
            case 81:
                return new MagicWordRange[i];
            case 82:
                return new MarketingMessagesUnreadOptinReminderNotification[i];
            case 83:
                return new ShippingCarrier[i];
            case 84:
                return new DownloadPhotosParams[i];
            case 85:
                return new DownloadVideoParams[i];
            case 86:
                return new PhotoToDownload[i];
            case 87:
                return new SaveMediaParams[i];
            case 88:
                return new SaveMultipleMediaParams[i];
            case 89:
                return new DownloadedMedia[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new Folder[i];
            case 91:
                return new LoadFolderParams[i];
            case 92:
                return new LocalMediaFolderResult[i];
            case 93:
                return new LocalMediaLoaderParams[i];
            case 94:
                return new CropImageParams[i];
            case 95:
                return new PickMediaDialogParams[i];
            case 96:
                return new PhotoQuality[i];
            case 97:
                return new XMACacheData[i];
            case 98:
                return new ReshareHubExtensionParams[i];
            case 99:
                return new ReshareHubPreviewModel[i];
            default:
                return C18N.A1Z();
        }
    }
}
