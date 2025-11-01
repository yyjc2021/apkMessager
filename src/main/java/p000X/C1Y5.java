package p000X;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messaging.polling.plugins.interfaces.polldetailsdata.PollDetailsDataInterfaceSpec$DataSourceOverride;
import com.facebook.messaging.polling.plugins.interfaces.pollmutation.PollMutationHandlerInterfaceSpec$MutationHandlerOverride;
import com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec$DataSourceOverride;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata.EnumC0183xc6a3c454;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayloadMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1Y5 */
/* loaded from: classes2.dex */
public abstract class C1Y5 {
    public static int A00 = 1;
    public static String[] A01;
    public static final Object A02 = new Object();
    public static final Object A03 = new Object();
    public static final AtomicInteger A04 = new AtomicInteger();

    public static Object A00(String str, String str2, Object[] objArr) {
        int iHashCode = str.hashCode();
        switch (iHashCode) {
            case -2122262179:
                if (str.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_MessageDecorationInterfaceSpec")) {
                    Context context = (Context) objArr[0];
                    C181488gO c181488gO = (C181488gO) objArr[1];
                    InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) objArr[3];
                    C0X0 c0x0 = (C0X0) objArr[4];
                    AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) objArr[5];
                    C178368a2 c178368a2 = (C178368a2) objArr[6];
                    return new C178828at(context, c0x0, (FbUserSession) objArr[8], abstractC90674Kz, interfaceC187048r6, (InterfaceC22117Afz) objArr[7], c178368a2, c181488gO, str2);
                }
                break;
            case -2110946608:
                if (str.equals("com_facebook_messaging_threadlist_plugins_interfaces_listobserver_ThreadListObserverInterfaceSpec")) {
                    return new C37821kG((Context) objArr[0], (FbUserSession) objArr[1], str2);
                }
                break;
            case -2096469517:
                if (str.equals("com_facebook_messaging_navigation_plugins_interfaces_armadillothreadviewlauncher_ArmadilloThreadViewLauncherSpec")) {
                    return new C41261rF((FbUserSession) objArr[0], str2);
                }
                break;
            case -2050926854:
                if (str.equals("com_facebook_messaging_msys_thread_plugins_interfaces_composer_button_ComposerButtonInterfaceSpec")) {
                    return new C72F(str2);
                }
                break;
            case -2047044413:
                if (str.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_channeleditingcontent_ChannelEditingContentInterfaceSpec")) {
                    return new C26709CiI((Context) objArr[0], str2, ((Boolean) objArr[1]).booleanValue());
                }
                break;
            case -2037920036:
                if (str.equals("com_facebook_messaging_composer_plugins_interfaces_lifecycle_ComposerLifecycleInterfaceSpec")) {
                    Context context2 = (Context) objArr[0];
                    AbstractC90674Kz abstractC90674Kz2 = (AbstractC90674Kz) objArr[1];
                    EBB ebb = (EBB) objArr[2];
                    InterfaceC161447h8 interfaceC161447h8 = (InterfaceC161447h8) objArr[3];
                    InterfaceC161457h9 interfaceC161457h9 = (InterfaceC161457h9) objArr[4];
                    C136706ay c136706ay = (C136706ay) objArr[5];
                    return new C137106be(context2, (C0X0) objArr[6], (LifecycleOwner) objArr[8], (FbUserSession) objArr[9], abstractC90674Kz2, c136706ay, interfaceC161447h8, interfaceC161457h9, ebb, (InterfaceC165107nL) objArr[7], str2);
                }
                break;
            case -2022689280:
                if (str.equals("com_facebook_messaging_notify_plugins_interfaces_suppression_NotificationSuppressionHandlerInterfaceSpec")) {
                    return new C873744u((Context) objArr[0], (FbUserSession) objArr[1], (MessagingNotification) objArr[2], (C1ZI) objArr[3], str2);
                }
                break;
            case -2005665507:
                if (str.equals("com_facebook_messaging_inbox_jewel_plugins_interfaces_aggregation_JewelAggregationInterfaceSpec")) {
                    return new C26723CiW((FbUserSession) objArr[0], str2);
                }
                break;
            case -2003540065:
                if (str.equals("com_facebook_messaging_threadview_plugins_interfaces_rowitemgrouping_RowItemGroupingInterfaceSpec")) {
                    return new C181368gB((FbUserSession) objArr[0], str2);
                }
                break;
            case -1990505911:
                if (str.equals("com_facebook_messaging_search_messages_plugins_interfaces_threadviewopener_ThreadViewOpenerInterfaceSpec")) {
                    Context context3 = (Context) objArr[0];
                    ImmutableList immutableList = (ImmutableList) objArr[2];
                    ThreadKey threadKey = (ThreadKey) objArr[3];
                    String str3 = (String) objArr[4];
                    String str4 = (String) objArr[5];
                    Long l = (Long) objArr[6];
                    return new C33669FtX(context3, (FbUserSession) objArr[8], (C62082rd) objArr[7], threadKey, immutableList, l, (Long) objArr[9], str2, str3, str4);
                }
                break;
            case -1990498851:
                if (str.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_subtitle_TitleBarSubtitleSpec")) {
                    Context context4 = (Context) objArr[0];
                    UserKey userKey = (UserKey) objArr[1];
                    User user = (User) objArr[2];
                    Capabilities capabilities = (Capabilities) objArr[3];
                    ThreadSummary threadSummary = (ThreadSummary) objArr[4];
                    C33901cz c33901cz = (C33901cz) objArr[5];
                    return new C179718ca(context4, (FbUserSession) objArr[7], (AbstractC90674Kz) objArr[6], threadSummary, user, userKey, capabilities, c33901cz, str2);
                }
                break;
            case -1963313122:
                if (str.equals("com_facebook_messaging_msys_thread_plugins_interfaces_actionhandler_CallToActionHandlerInterfaceSpec")) {
                    InterfaceC164637mW interfaceC164637mW = (InterfaceC164637mW) objArr[0];
                    ThreadKey threadKey2 = (ThreadKey) objArr[1];
                    return new C47694Mme((FbUserSession) objArr[3], (C62082rd) objArr[2], threadKey2, interfaceC164637mW, str2);
                }
                break;
            case -1959059565:
                if (str.equals("com_facebook_messaging_notify_plugins_interfaces_notificationeventlistener_NotificationEventListenerInterfaceSpec")) {
                    return new C83513uE((FbUserSession) objArr[0], str2);
                }
                break;
            case -1930892135:
                if (str.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_profilepicture_FoldersFragmentProfileImageClickHandlerInterfaceSpec")) {
                    Context context5 = (Context) objArr[0];
                    ParcelableSecondaryData parcelableSecondaryData = (ParcelableSecondaryData) objArr[1];
                    return new C22793Arl(context5, (FbUserSession) objArr[4], (InterfaceC875145m) objArr[2], (ThreadKey) objArr[3], parcelableSecondaryData, str2);
                }
                break;
            case -1908544306:
                if (str.equals("com_facebook_messaging_analytics_merlin_plugins_interfaces_processor_MessengerMerlinVPVProcessorInterfaceSpec")) {
                    return new C152437Bb((FbUserSession) objArr[0], str2);
                }
                break;
            case -1907571464:
                if (str.equals("com_facebook_messaging_montage_composer_plugins_interfaces_fbpendingstory_MontageFbPendingStoriesHelperSpec")) {
                    return new C7XJ((Context) objArr[1], (FbUserSession) objArr[0], str2);
                }
                break;
            case -1890413186:
                if (str.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_bottomsheet_FoldersBottomSheetInterfaceSpec")) {
                    FbUserSession fbUserSession = (FbUserSession) objArr[0];
                    EnumC35341fo enumC35341fo = (EnumC35341fo) objArr[1];
                    C0X0 c0x02 = (C0X0) objArr[2];
                    EnumC680738j enumC680738j = (EnumC680738j) objArr[3];
                    return new C3GB(c0x02, fbUserSession, (ThreadKey) objArr[4], enumC680738j, (C4CP) objArr[6], enumC35341fo, (ParcelableSecondaryData) objArr[5], str2);
                }
                break;
            case -1878750547:
                if (str.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_manageinboxitemactions_ManageInboxItemActionsInterfaceSpec")) {
                    Context context6 = (Context) objArr[0];
                    InterfaceC875145m interfaceC875145m = (InterfaceC875145m) objArr[1];
                    C0X0 c0x03 = (C0X0) objArr[2];
                    ThreadSummary threadSummary2 = (ThreadSummary) objArr[3];
                    return new T9y(context6, c0x03, (FbUserSession) objArr[5], (CallerContext) objArr[4], interfaceC875145m, threadSummary2, str2);
                }
                break;
            case -1869424179:
                if (str.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_threadviewscrolllistener_ThreadViewScrollListenerInterfaceSpec")) {
                    FbUserSession fbUserSession2 = (FbUserSession) objArr[0];
                    return new C8h5((Context) objArr[1], fbUserSession2, (AbstractC90674Kz) objArr[3], (ThreadKey) objArr[2], str2);
                }
                break;
            case -1833853502:
                if (str.equals("com_facebook_messaging_composer_quickreply_plugins_interfaces_quickreplydataloader_QuickReplyDataLoaderInterfaceSpec")) {
                    return new C137486cM((Context) objArr[0], (FbUserSession) objArr[1], (C137476cL) objArr[2], str2);
                }
                break;
            case -1832077288:
                if (str.equals("com_facebook_messaging_notify_plugins_interfaces_pushdatahandler_NotificationPushDataHandlerInterfaceSpec")) {
                    return new C5x6((Context) objArr[0], (FbUserSession) objArr[1], (C1ZI) objArr[2], (PushInfraMetaData) objArr[3], str2);
                }
                break;
            case -1822475928:
                if (str.equals("com_facebook_messaging_rtc_incall_plugins_interfaces_notification_feature_NotificationFeatureInterfaceSpec")) {
                    return new C1918892f((Context) objArr[0], (FbUserSession) objArr[2], (C8KB) objArr[1], str2, (String) objArr[3]);
                }
                break;
            case -1813958432:
                if (str.equals("com_facebook_messaging_media_editing_plugins_interfaces_defaultlayers_MediaEditingDefaultLayersPreprocessorInterfaceSpec")) {
                    return new JKQ((Context) objArr[0], (FbUserSession) objArr[1], (AnonymousClass636) objArr[3], str2, (List) objArr[2]);
                }
                break;
            case -1806971503:
                if (str.equals("com_facebook_messaging_threadsettings_plugins_interfaces_threadviewentrypoint_longpresshandler_ThreadSettingsButtonLongPressHandlerSpec")) {
                    return new C141396jV((FbUserSession) objArr[0], (ThreadKey) objArr[1], str2);
                }
                break;
            case -1792144078:
                if (str.equals("com_facebook_messaging_composer_plugins_interfaces_entrypoint_ComposerEntryPointInterfaceSpec")) {
                    Context context7 = (Context) objArr[0];
                    FbUserSession fbUserSession3 = (FbUserSession) objArr[1];
                    AbstractC90674Kz abstractC90674Kz3 = (AbstractC90674Kz) objArr[2];
                    EBB ebb2 = (EBB) objArr[3];
                    EnumC179928d3 enumC179928d3 = (EnumC179928d3) objArr[4];
                    ThreadKey threadKey3 = (ThreadKey) objArr[5];
                    ThreadSummary threadSummary3 = (ThreadSummary) objArr[6];
                    Capabilities capabilities2 = (Capabilities) objArr[7];
                    C136746b2 c136746b2 = (C136746b2) objArr[8];
                    return new C179948d5(context7, (C0X0) objArr[9], fbUserSession3, abstractC90674Kz3, c136746b2, (C136756b3) objArr[10], ebb2, enumC179928d3, threadKey3, threadSummary3, (MigColorScheme) objArr[13], (InterfaceC165107nL) objArr[12], capabilities2, str2);
                }
                break;
            case -1754721254:
                if (str.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_memberactions_CommunityActionsMenuItemInterfaceSpec")) {
                    Context context8 = (Context) objArr[0];
                    C26140CTq c26140CTq = (C26140CTq) objArr[1];
                    MigColorScheme migColorScheme = (MigColorScheme) objArr[2];
                    C41681s6 c41681s6 = (C41681s6) objArr[3];
                    EBN ebn = (EBN) objArr[4];
                    User user2 = (User) objArr[5];
                    return new C26715CiO(context8, (C0X0) objArr[6], (LifecycleOwner) objArr[7], (FbUserSession) objArr[9], (InterfaceC875145m) objArr[8], c41681s6, c26140CTq, ebn, migColorScheme, user2, str2);
                }
                break;
            case -1714471680:
                if (str.equals("com_facebook_messaging_business_bmcconsiderationgrowth_buyerpersistentnavigation_plugins_interfaces_buyerpersistentnavigationinterface_BuyerPersistentNavigationInterfaceSpec")) {
                    return new C137846cy((Context) objArr[0], (FbUserSession) objArr[1], (InterfaceC161457h9) objArr[3], (ThreadKey) objArr[2], str2);
                }
                break;
            case -1710566593:
                if (str.equals("com_facebook_messaging_threadsettings_plugins_interfaces_actionbuttonheader_ActionButtonHeaderInterfaceSpec")) {
                    Context context9 = (Context) objArr[0];
                    ThreadKey threadKey4 = (ThreadKey) objArr[1];
                    ThreadSummary threadSummary4 = (ThreadSummary) objArr[2];
                    User user3 = (User) objArr[3];
                    return new C33676Fte(context9, (C0X0) objArr[4], (FbUserSession) objArr[7], threadKey4, threadSummary4, user3, (Capabilities) objArr[5], (C33901cz) objArr[6], str2);
                }
                break;
            case -1695811777:
                if (str.equals("com_facebook_messaging_highlightstab_loader_plugins_interfaces_prefetch_HTFeedContentPrefetcherSpec")) {
                    return new JKP((Context) objArr[0], (FbUserSession) objArr[2], str2, (List) objArr[1]);
                }
                break;
            case -1692837665:
                if (str.equals("com_facebook_rtc_plugins_interfaces_msys_MailboxPluginInterfaceSpec")) {
                    return new C33692Ftu((Context) objArr[1], (FbUserSession) objArr[0], str2);
                }
                break;
            case -1671218263:
                if (str.equals("com_facebook_messaging_threadview_plugins_interfaces_banner_cta_ThreadViewBannerCtaHandlerInterfaceSpec")) {
                    return new C56332S1b((Context) objArr[0], (FbUserSession) objArr[2], (ThreadKey) objArr[3], (InterfaceC165037nE) objArr[1], str2);
                }
                break;
            case -1641162486:
                if (str.equals("com_facebook_messaging_graph_plugins_interfaces_indexrail_IndexRailInterfaceSpec")) {
                    FbUserSession fbUserSession4 = (FbUserSession) objArr[0];
                    return new C33650FtE((Context) objArr[1], fbUserSession4, (C41681s6) objArr[2], (C34116G7o) objArr[7], (MigColorScheme) objArr[3], (ImmutableList) objArr[4], str2, ((Number) objArr[5]).intValue(), ((Boolean) objArr[6]).booleanValue());
                }
                break;
            case -1639545186:
                if (str.equals("com_facebook_messaging_threadview_plugins_interfaces_message_sendertile_click_SenderTileClickInterfaceSpec")) {
                    FbUserSession fbUserSession5 = (FbUserSession) objArr[0];
                    Context context10 = (Context) objArr[1];
                    User user4 = (User) objArr[2];
                    EnumC28011By enumC28011By = (EnumC28011By) objArr[3];
                    return new C205289oc(context10, (C0X0) objArr[4], fbUserSession5, enumC28011By, (Message) objArr[6], (C8YU) objArr[7], (ThreadSummary) objArr[5], user4, str2);
                }
                break;
            case -1624393297:
                if (str.equals("com_facebook_messaging_inbox_jewel_plugins_interfaces_resultstransformer_JewelResultsTransformerInterfaceSpec")) {
                    return new C123185r1((FbUserSession) objArr[0], (C81123pj) objArr[1], str2);
                }
                break;
            case -1595133718:
                if (str.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_stickyfooter_FoldersStickyFooterInterfaceSpec")) {
                    Context context11 = (Context) objArr[0];
                    C0X0 c0x04 = (C0X0) objArr[2];
                    C3GY c3gy = (C3GY) objArr[3];
                    return new TA3(context11, c0x04, (FbUserSession) objArr[4], (LithoView) objArr[5], c3gy, (ThreadKey) objArr[6], (C4CP) objArr[8], (ParcelableSecondaryData) objArr[7], str2);
                }
                break;
            default:
                return A06(str2, str, objArr, iHashCode);
        }
        throw new RuntimeException(AbstractC10760Rg.A0Z(str, " is not a known interface name"));
    }

    public static Object A01(String str, String str2, Object[] objArr, int i) {
        switch (i) {
            case -115920294:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_threadmenuitem_ThreadMenuItemInterfaceSpec")) {
                    Context context = (Context) objArr[0];
                    ThreadSummary threadSummary = (ThreadSummary) objArr[1];
                    C0X0 c0x0 = (C0X0) objArr[2];
                    EnumC35341fo enumC35341fo = (EnumC35341fo) objArr[3];
                    Capabilities capabilities = (Capabilities) objArr[4];
                    FbUserSession fbUserSession = (FbUserSession) objArr[5];
                    CallerContext callerContext = (CallerContext) objArr[6];
                    User user = (User) objArr[7];
                    return new C33675Ftd(context, (AbstractC10740Re) objArr[9], c0x0, fbUserSession, callerContext, (InboxTrackableItem) objArr[8], threadSummary, enumC35341fo, user, capabilities, str);
                }
                break;
            case -69938222:
                if (str2.equals("com_facebook_presence_plugins_interfaces_presenceread_PresenceReadInterfaceSpec")) {
                    return new C51232Ol((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -51619775:
                if (str2.equals("com_facebook_messaging_omnipicker_plugins_interfaces_threadhostprovider_forfragment_OmnipickerThreadHostForFragmentProviderInterfaceSpec")) {
                    return new C33664FtS((Fragment) objArr[0], str);
                }
                break;
            case -50687598:
                if (str2.equals("com_facebook_messaging_rtc_plugins_interfaces_raisehands_entrypoint_RaiseHandsEntryPointInterfaceSpec")) {
                    return new C33668FtW(str);
                }
                break;
            case -33844292:
                if (str2.equals("com_facebook_messaging_montage_viewer_plugins_interfaces_launcher_MontageViewerLauncherSpec")) {
                    return new EE5((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -18516965:
                if (str2.equals("com_facebook_messaging_business_bmcconsiderationgrowth_persistentnavigation_plugins_interfaces_persistentnavigationinterface_PersistentNavigationInterfaceSpec")) {
                    Context context2 = (Context) objArr[0];
                    ThreadSummary threadSummary2 = (ThreadSummary) objArr[1];
                    C48028MsM c48028MsM = (C48028MsM) objArr[2];
                    InterfaceC165037nE interfaceC165037nE = (InterfaceC165037nE) objArr[3];
                    return new C47688MmY(context2, (FbUserSession) objArr[4], c48028MsM, threadSummary2, interfaceC165037nE, (InterfaceC1519378y) objArr[6], (Capabilities) objArr[5], str);
                }
                break;
            case 6853530:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_threadname_ThreadNameInterfaceSpec")) {
                    return new C2T7((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 12291866:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_threadmetadataloader_ThreadMetadataLoaderInterfaceSpec")) {
                    return new C37271jE((Context) objArr[0], (FbUserSession) objArr[1], (InterfaceC89254Ef) objArr[2], str);
                }
                break;
            case 22876219:
                if (str2.equals("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_dozemode_DozeModeHandlerInterfaceSpec")) {
                    return new C2WT((Context) objArr[0], str);
                }
                break;
            case 28958740:
                if (str2.equals("com_facebook_messaging_contacts_picker_plugins_interfaces_viewindexablelist_ViewIndexableListInterfaceSpec")) {
                    return new JKO((InterfaceC36419HRz) objArr[0], str);
                }
                break;
            case 40540420:
                if (str2.equals("com_facebook_messaging_bubbles_plugins_interfaces_statelistener_BubblesStateListenerInterfaceSpec")) {
                    return new C47687MmX(str);
                }
                break;
            case 42655932:
                if (str2.equals("com_facebook_messaging_audio_plugins_interfaces_recording_VoiceClipRecordingListenerInterfaceSpec")) {
                    FbUserSession fbUserSession2 = (FbUserSession) objArr[0];
                    Context context3 = (Context) objArr[1];
                    EBB ebb = (EBB) objArr[2];
                    return new C205229oW(context3, fbUserSession2, (AbstractC90674Kz) objArr[4], (C205599pA) objArr[3], (InterfaceC161457h9) objArr[5], ebb, str);
                }
                break;
            case 59328750:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_hintcardvisibility_HintCardVisibilitySpec")) {
                    return new C6V4((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case 70802262:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_photo_PhotoWrapperDecorationInterfaceSpec")) {
                    FbUserSession fbUserSession3 = (FbUserSession) objArr[0];
                    Context context4 = (Context) objArr[1];
                    C181488gO c181488gO = (C181488gO) objArr[2];
                    C8W2 c8w2 = (C8W2) objArr[4];
                    return new C8Xl(context4, fbUserSession3, (C127185yz) objArr[7], (ImageAttachmentData) objArr[5], c8w2, c181488gO, str, ((Number) objArr[6]).intValue());
                }
                break;
            case 72996854:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_oldmessageslogger_OldMessagesLoggerSpec")) {
                    return new C134386Sm(str);
                }
                break;
            case 83838206:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_data_secondaryload_SecondaryDataLoadInterfaceSpec")) {
                    Context context5 = (Context) objArr[0];
                    FbUserSession fbUserSession4 = (FbUserSession) objArr[1];
                    ThreadKey threadKey = (ThreadKey) objArr[2];
                    C180548eO c180548eO = (C180548eO) objArr[3];
                    InterfaceC165037nE interfaceC165037nE2 = (InterfaceC165037nE) objArr[4];
                    return new C180568eQ(context5, fbUserSession4, (AbstractC90674Kz) objArr[5], threadKey, c180548eO, interfaceC165037nE2, (ThreadViewSurfaceOptions) objArr[7], str, (String) objArr[6]);
                }
                break;
            case 85878427:
                if (str2.equals("com_facebook_ui_media_contentsearch_gif_plugins_interfaces_tincangif_TincanGifInterfaceSpec")) {
                    return new C33693Ftv(str);
                }
                break;
            case 87487678:
                if (str2.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_subheader_FoldersSubheaderInterfaceSpec")) {
                    Context context6 = (Context) objArr[0];
                    EnumC35341fo enumC35341fo2 = (EnumC35341fo) objArr[1];
                    C33780Fvb c33780Fvb = (C33780Fvb) objArr[2];
                    return new C33654FtI(context6, (FbUserSession) objArr[3], (LithoView) objArr[4], c33780Fvb, (ThreadKey) objArr[6], enumC35341fo2, (Long) objArr[5], str);
                }
                break;
            case 122500328:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_itemlistprocessor_ItemListProcessorInterfaceSpec")) {
                    return new C478628s((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 133088161:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_hintcard_HintCardInterfaceSpec")) {
                    Context context7 = (Context) objArr[0];
                    C0X0 c0x02 = (C0X0) objArr[1];
                    String str3 = (String) objArr[2];
                    MigColorScheme migColorScheme = (MigColorScheme) objArr[3];
                    FbUserSession fbUserSession5 = (FbUserSession) objArr[4];
                    ThreadSummary threadSummary3 = (ThreadSummary) objArr[5];
                    User user2 = (User) objArr[6];
                    C60Y c60y = (C60Y) objArr[7];
                    C135196Vp c135196Vp = (C135196Vp) objArr[8];
                    InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) objArr[9];
                    Capabilities capabilities2 = (Capabilities) objArr[10];
                    InterfaceC165037nE interfaceC165037nE3 = (InterfaceC165037nE) objArr[11];
                    ThreadViewParams threadViewParams = (ThreadViewParams) objArr[12];
                    return new C182108hZ(context7, c0x02, fbUserSession5, (AbstractC90674Kz) objArr[14], threadSummary3, c60y, (C60U) objArr[13], interfaceC141096ir, interfaceC165037nE3, c135196Vp, threadViewParams, migColorScheme, user2, capabilities2, str, str3);
                }
                break;
            case 175108077:
                if (str2.equals("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_secondarydata_TabToolbarSecondaryDataInterfaceSpec")) {
                    return new C34741ee((Context) objArr[1], (FbUserSession) objArr[0], (C33961d5) objArr[2], (EnumC34711eb) objArr[3], str);
                }
                break;
            case 189195791:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagelistitem_MessageListItemInterfaceSpec")) {
                    Context context8 = (Context) objArr[0];
                    ThreadKey threadKey2 = (ThreadKey) objArr[1];
                    FbUserSession fbUserSession6 = (FbUserSession) objArr[2];
                    ThreadSummary threadSummary4 = (ThreadSummary) objArr[3];
                    User user3 = (User) objArr[4];
                    C0X0 c0x03 = (C0X0) objArr[5];
                    C0X0 c0x04 = (C0X0) objArr[6];
                    HPX hpx = (HPX) objArr[7];
                    C6T5 c6t5 = (C6T5) objArr[8];
                    InterfaceC21998Adv interfaceC21998Adv = (InterfaceC21998Adv) objArr[9];
                    InterfaceC165037nE interfaceC165037nE4 = (InterfaceC165037nE) objArr[10];
                    InterfaceC22326Ajn interfaceC22326Ajn = (InterfaceC22326Ajn) objArr[11];
                    C6ZV c6zv = (C6ZV) objArr[12];
                    return new C181638gm(context8, (AbstractC10740Re) objArr[15], c0x03, c0x04, fbUserSession6, threadKey2, threadSummary4, (InterfaceC30148EAi) objArr[13], interfaceC165037nE4, c6t5, interfaceC22326Ajn, hpx, interfaceC21998Adv, c6zv, user3, (Capabilities) objArr[14], str);
                }
                break;
            case 204145377:
                if (str2.equals("com_facebook_messaging_tray_plugins_interfaces_loader_TrayListItemLoaderInterfaceSpec")) {
                    return new C35891gn((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 234355279:
                if (str2.equals("com_facebook_messaging_notify_plugins_interfaces_notificationbuilder_NewMessageNotificationBuilderSpec")) {
                    return new C1074452w(str);
                }
                break;
            case 238529389:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messageclickhandler_MessageClickHandlerInterfaceSpec")) {
                    return new C6UR((Context) objArr[0], (C0X0) objArr[4], (AbstractC90674Kz) objArr[1], (InterfaceC875145m) objArr[5], (InterfaceC141096ir) objArr[2], (InterfaceC165037nE) objArr[3], str);
                }
                break;
            case 243249103:
                if (str2.equals("com_facebook_messaging_publicchats_plugins_interfaces_creation_navigation_DiscoverablePublicChatCreationNavigationInterfaceSpec")) {
                    FbUserSession fbUserSession7 = (FbUserSession) objArr[0];
                    return new C26728Cib((Context) objArr[1], fbUserSession7, (InterfaceC875145m) objArr[2], (CJW) objArr[4], str, ((Boolean) objArr[3]).booleanValue());
                }
                break;
            case 257546991:
                if (str2.equals("com_facebook_messaging_highlightstab_components_plugins_interfaces_feedsection_HighlightsTabFeedSectionInterfaceSpec")) {
                    C41681s6 c41681s6 = (C41681s6) objArr[0];
                    MigColorScheme migColorScheme2 = (MigColorScheme) objArr[1];
                    C22487AmR c22487AmR = (C22487AmR) objArr[2];
                    ImmutableList immutableList = (ImmutableList) objArr[3];
                    EAE eae = (EAE) objArr[4];
                    InterfaceC36356HPh interfaceC36356HPh = (InterfaceC36356HPh) objArr[5];
                    C22711AqC c22711AqC = (C22711AqC) objArr[6];
                    BRW brw = (BRW) objArr[7];
                    C22485AmP c22485AmP = (C22485AmP) objArr[8];
                    C120855mo c120855mo = (C120855mo) objArr[9];
                    FbUserSession fbUserSession8 = (FbUserSession) objArr[10];
                    return new TA1((C0X0) objArr[15], (MutableLiveData) objArr[11], (MutableLiveData) objArr[12], fbUserSession8, c41681s6, c120855mo, c22485AmP, brw, c22711AqC, c22487AmR, eae, (C23916BQt) objArr[14], migColorScheme2, interfaceC36356HPh, immutableList, str);
                }
                break;
            case 277722008:
                if (str2.equals("com_facebook_messaging_virtualfolders_plugins_interfaces_webservicehandler_VirtualFolderWebServiceHandlerSpec")) {
                    return new C33689Ftr((Context) objArr[1], (FbUserSession) objArr[0], (C34443GSd) objArr[2], str);
                }
                break;
            case 292043207:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_fragment_lifecycle_FragmentLifecycleInterfaceSpec")) {
                    Context context9 = (Context) objArr[0];
                    AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) objArr[1];
                    C0X0 c0x05 = (C0X0) objArr[2];
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) objArr[3];
                    C4B2 c4b2 = (C4B2) objArr[4];
                    return new C37871kL(context9, (Fragment) objArr[6], c0x05, lifecycleOwner, (FbUserSession) objArr[5], abstractC90674Kz, c4b2, str);
                }
                break;
            case 326224705:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_eventsconfig_ThreadListEventsConfigProviderInterfaceSpec")) {
                    Context context10 = (Context) objArr[0];
                    InterfaceC875945w interfaceC875945w = (InterfaceC875945w) objArr[1];
                    return new C39551ny(context10, (FbUserSession) objArr[3], (AbstractC90674Kz) objArr[2], (ThreadKey) objArr[4], interfaceC875945w, str);
                }
                break;
            case 356174049:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_tabbedextensions_ComposerTabbedExtensionSetConfigInterfaceSpec")) {
                    return new C41W((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case 361010252:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_suggestchatrequestlist_SuggestedChatRequestListInterfaceSpec")) {
                    return new C26716CiP((FbUserSession) objArr[0], (C41681s6) objArr[1], (C27440Cv9) objArr[4], (MigColorScheme) objArr[2], str, (List) objArr[3], ((Number) objArr[5]).longValue());
                }
                break;
            case 369870029:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_sendertile_tileviewparams_TileViewParamsInterfaceSpec")) {
                    Context context11 = (Context) objArr[0];
                    Message message = (Message) objArr[1];
                    UserKey userKey = (UserKey) objArr[2];
                    String str4 = (String) objArr[3];
                    ThreadKey threadKey3 = (ThreadKey) objArr[4];
                    String str5 = (String) objArr[5];
                    String str6 = (String) objArr[6];
                    return new C8XJ(context11, (FbUserSession) objArr[8], message, threadKey3, (ThreadSummary) objArr[7], userKey, str, str4, str5, str6);
                }
                break;
            case 379479903:
                if (str2.equals("com_facebook_messaging_wellbeing_selfremediation_block_plugins_interfaces_blockrow_BlockRowInterfaceSpec")) {
                    FbUserSession fbUserSession9 = (FbUserSession) objArr[0];
                    return new C33691Ftt((Context) objArr[1], (Resources) objArr[2], fbUserSession9, (ThreadSummary) objArr[4], (FNA) objArr[5], (User) objArr[3], (ImmutableMap) objArr[6], str);
                }
                break;
            case 397719346:
                if (str2.equals("com_facebook_messaging_reactions_plugins_interfaces_trayactionbutton_ReactionsTrayActionButtonInterfaceSpec")) {
                    return new C26729Cic((Context) objArr[0], (Integer) objArr[1], str);
                }
                break;
            case 408026669:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_recommendedcommunitieslist_RecommendedCommunitiesListInterfaceSpec")) {
                    C41681s6 c41681s62 = (C41681s6) objArr[0];
                    MigColorScheme migColorScheme3 = (MigColorScheme) objArr[1];
                    List list = (List) objArr[2];
                    return new C58325T9z((Context) objArr[6], (C0X0) objArr[3], c41681s62, (D0A) objArr[4], (InterfaceC88804Cb) objArr[5], migColorScheme3, str, list, (Function0) objArr[7]);
                }
                break;
            default:
                return A03(str, str2, objArr, i);
        }
        throw new RuntimeException(AbstractC10760Rg.A0Z(str2, " is not a known interface name"));
    }

    public static Object A02(String str, String str2, Object[] objArr, int i) {
        switch (i) {
            case 1060406143:
                if (str2.equals("com_facebook_messaging_navigation_home_drawer_components_plugins_interfaces_folderaccessorycomponents_FolderAccessoryComponentsInterfaceSpec")) {
                    Context context = (Context) objArr[0];
                    MigColorScheme migColorScheme = (MigColorScheme) objArr[1];
                    DrawerFolderKey drawerFolderKey = (DrawerFolderKey) objArr[2];
                    return new C23002AvE(context, (FbUserSession) objArr[4], (C26960CmO) objArr[3], drawerFolderKey, migColorScheme, str);
                }
                break;
            case 1061412659:
                if (str2.equals("com_facebook_messaging_profile_plugins_interfaces_lifecycle_ContextualProfileLifecycleInterfaceSpec")) {
                    return new C33667FtV((FbUserSession) objArr[0], str);
                }
                break;
            case 1072408888:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_customtitle_TitleBarCustomTitleInterfaceSpec")) {
                    return new C137976dF((Context) objArr[2], (FbUserSession) objArr[0], (AbstractC90674Kz) objArr[1], str);
                }
                break;
            case 1077765964:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_wrapper_MessageWrapperDecorationInterfaceSpec")) {
                    Context context2 = (Context) objArr[0];
                    C181488gO c181488gO = (C181488gO) objArr[1];
                    EnumC182458iJ enumC182458iJ = (EnumC182458iJ) objArr[2];
                    Capabilities capabilities = (Capabilities) objArr[3];
                    InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) objArr[4];
                    C28u c28u = (C28u) objArr[5];
                    EnumC49622Gn enumC49622Gn = (EnumC49622Gn) objArr[6];
                    C178368a2 c178368a2 = (C178368a2) objArr[7];
                    Sticker sticker = (Sticker) objArr[8];
                    C0X0 c0x0 = (C0X0) objArr[9];
                    AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) objArr[10];
                    C134776Tz c134776Tz = (C134776Tz) objArr[11];
                    InterfaceC165037nE interfaceC165037nE = (InterfaceC165037nE) objArr[12];
                    InterfaceC21980Add interfaceC21980Add = (InterfaceC21980Add) objArr[13];
                    InterfaceC30123E9j interfaceC30123E9j = (InterfaceC30123E9j) objArr[14];
                    InterfaceC22117Afz interfaceC22117Afz = (InterfaceC22117Afz) objArr[15];
                    InterfaceC21989Adm interfaceC21989Adm = (InterfaceC21989Adm) objArr[16];
                    InterfaceC21992Adp interfaceC21992Adp = (InterfaceC21992Adp) objArr[17];
                    InterfaceC21994Adr interfaceC21994Adr = (InterfaceC21994Adr) objArr[18];
                    InterfaceC22326Ajn interfaceC22326Ajn = (InterfaceC22326Ajn) objArr[19];
                    C6T8 c6t8 = (C6T8) objArr[20];
                    return new C178538aL(context2, c0x0, (FbUserSession) objArr[24], abstractC90674Kz, interfaceC187048r6, interfaceC30123E9j, interfaceC21980Add, (InterfaceC141096ir) objArr[21], c134776Tz, interfaceC165037nE, interfaceC22326Ajn, interfaceC22117Afz, interfaceC21989Adm, interfaceC21992Adp, interfaceC21994Adr, c178368a2, c181488gO, enumC182458iJ, c6t8, sticker, capabilities, c28u, enumC49622Gn, str, ((Boolean) objArr[22]).booleanValue(), ((Boolean) objArr[23]).booleanValue());
                }
                break;
            case 1095705086:
                if (str2.equals("com_facebook_messaging_rtc_plugins_interfaces_launcher_RtcLauncherFactoryInterfaceSpec")) {
                    return new C47700Mmk((Context) objArr[0], str);
                }
                break;
            case 1122087314:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_profileimage_TitleBarProfileImageInterfaceSpec")) {
                    return new C138026dK((Context) objArr[2], (FbUserSession) objArr[0], (AbstractC90674Kz) objArr[1], str);
                }
                break;
            case 1133412277:
                if (str2.equals("com_facebook_messaging_games_plugins_interfaces_launcher_GameLauncherInterfaceSpec")) {
                    return new C92374To((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case 1136341286:
                if (str2.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_touchinterceptor_FoldersTouchInterceptorInterfaceSpec")) {
                    return new C47692Mmc((C0X0) objArr[2], (FbUserSession) objArr[0], (ThreadKey) objArr[3], (ParcelableSecondaryData) objArr[4], str);
                }
                break;
            case 1138088272:
                if (str2.equals("com_facebook_messaging_montage_composer_plugins_interfaces_fbhomebase_MontageFbHomebaseLauncherSpec")) {
                    return new JKR((FbUserSession) objArr[0], str);
                }
                break;
            case 1144676048:
                if (str2.equals("com_facebook_messaging_mentions_plugins_interfaces_composer_MentionRowSupplierSpec")) {
                    return new C137706ci((Context) objArr[0], (C0X0) objArr[5], (FbUserSession) objArr[1], (EBB) objArr[2], (InterfaceC187048r6) objArr[6], (ThreadKey) objArr[3], (ThreadSummary) objArr[7], (Capabilities) objArr[4], str);
                }
                break;
            case 1154075892:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_communitycreation_navigation_CommunityCreationNavigationInterfaceSpec")) {
                    return new C26711CiK((Context) objArr[0], (FbUserSession) objArr[2], (InterfaceC875145m) objArr[1], (C4CP) objArr[3], str);
                }
                break;
            case 1164747863:
                if (str2.equals("com_facebook_messaging_messengerprefs_plugins_interfaces_privacysettings_settingitems_PrivacySettingsItemInterfaceSpec")) {
                    return new TA4((Context) objArr[1], (LifecycleOwner) objArr[2], (FbUserSession) objArr[0], (InterfaceC36308HNj) objArr[3], str, (String) objArr[4]);
                }
                break;
            case 1177251967:
                if (str2.equals("com_facebook_xapp_messaging_tee_plugins_interfaces_intf_TeePluginSpec")) {
                    return new C26731Cie(str);
                }
                break;
            case 1195487245:
                if (str2.equals("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_fragmentcreator_HomeDrawerFolderFragmentCreatorInterfaceSpec")) {
                    return new C7XL((FbUserSession) objArr[0], (DrawerFolderKey) objArr[1], str);
                }
                break;
            case 1215621262:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_secondarydata_ThreadSettingsSecondaryDataInterfaceSpec")) {
                    return new C47702Mmm((Context) objArr[0], (FbUserSession) objArr[4], (ThreadKey) objArr[1], (C34131G8i) objArr[2], (ParcelableSecondaryData) objArr[3], str);
                }
                break;
            case 1260238817:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_hotlike_HotLikeExtensionInterfaceSpec")) {
                    Context context3 = (Context) objArr[0];
                    InterfaceC161457h9 interfaceC161457h9 = (InterfaceC161457h9) objArr[1];
                    C136706ay c136706ay = (C136706ay) objArr[2];
                    return new C137186bm(context3, (FbUserSession) objArr[5], (C136716az) objArr[3], c136706ay, interfaceC161457h9, (EBB) objArr[4], str);
                }
                break;
            case 1267300210:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_threadsnippet_ThreadSnippetInterfaceSpec")) {
                    return new C52362Tt((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 1300763714:
                if (str2.equals("com_facebook_messaging_auth_plugins_interfaces_sessionexpiredhandler_SessionExpiredHandlerInterfaceSpec")) {
                    return new C47686MmW((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case 1322630191:
                if (str2.equals("com_facebook_presence_plugins_interfaces_msysmessenger_UnifiedPresenceMsysMessengerMailboxInterfaceSpec")) {
                    return new C47704Mmo((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 1324201903:
                if (str2.equals("com_facebook_presence_plugins_interfaces_msysmessaginginblue_UnifiedPresenceMsysMessagingInBlueMailboxInterfaceSpec")) {
                    return new C47703Mmn((Context) objArr[0], str);
                }
                break;
            case 1378321308:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_appendmessagefield_ComposerAppendMessageFieldsOnSendInterfaceSpec")) {
                    Context context4 = (Context) objArr[0];
                    AbstractC90674Kz abstractC90674Kz2 = (AbstractC90674Kz) objArr[1];
                    InterfaceC161457h9 interfaceC161457h92 = (InterfaceC161457h9) objArr[2];
                    return new C137136bh(context4, (FbUserSession) objArr[4], abstractC90674Kz2, (InterfaceC161447h8) objArr[3], interfaceC161457h92, str);
                }
                break;
            case 1383848961:
                if (str2.equals("com_facebook_messaging_notify_plugins_interfaces_sound_MessageNotificationSoundInterfaceSpec")) {
                    return new C1073452l(str);
                }
                break;
            case 1401332225:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_hintcardoverride_HintCardOverrideInterfaceSpec")) {
                    return new C182228hn((C0X0) objArr[0], (FbUserSession) objArr[3], (InterfaceC187048r6) objArr[2], (C60U) objArr[4], (C182218hm) objArr[5], str);
                }
                break;
            case 1402325322:
                if (str2.equals("com_facebook_messaging_msys_thread_admin_plugins_interfaces_actiongetter_ActionInterfaceSpec")) {
                    return new C6FU((FbUserSession) objArr[0], str);
                }
                break;
            case 1413765964:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_itemviewbinder_ItemViewBinderInterfaceSpec")) {
                    Context context5 = (Context) objArr[0];
                    C41681s6 c41681s6 = (C41681s6) objArr[1];
                    CallerContext callerContext = (CallerContext) objArr[2];
                    String str3 = (String) objArr[3];
                    EnumC35341fo enumC35341fo = (EnumC35341fo) objArr[4];
                    AbstractC90674Kz abstractC90674Kz3 = (AbstractC90674Kz) objArr[5];
                    FbUserSession fbUserSession = (FbUserSession) objArr[6];
                    C44751xt c44751xt = (C44751xt) objArr[7];
                    C44791xx c44791xx = (C44791xx) objArr[8];
                    return new C44951yF(context5, (AbstractC10740Re) objArr[13], (C0X0) objArr[9], (LifecycleOwner) objArr[10], fbUserSession, callerContext, abstractC90674Kz3, (InterfaceC875145m) objArr[11], c41681s6, c44791xx, c44751xt, (InterfaceC88804Cb) objArr[14], enumC35341fo, (InterfaceC875945w) objArr[12], str, str3);
                }
                break;
            case 1417401846:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_contactmenu_MenuItemInterfaceSpec")) {
                    FbUserSession fbUserSession2 = (FbUserSession) objArr[0];
                    return new TAD((Context) objArr[1], (C0X0) objArr[4], fbUserSession2, (InterfaceC875145m) objArr[5], (C60U) objArr[2], (User) objArr[3], str);
                }
                break;
            case 1434802949:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_spannable_MessageTextSpannableInterfaceSpec")) {
                    Spannable spannable = (Spannable) objArr[0];
                    C181488gO c181488gO2 = (C181488gO) objArr[1];
                    Context context6 = (Context) objArr[2];
                    InterfaceC165037nE interfaceC165037nE2 = (InterfaceC165037nE) objArr[3];
                    Capabilities capabilities2 = (Capabilities) objArr[4];
                    return new C178328Zw(context6, spannable, (FbUserSession) objArr[6], (ThreadKey) objArr[5], interfaceC165037nE2, c181488gO2, capabilities2, str);
                }
                break;
            case 1467348082:
                if (str2.equals("com_facebook_messaging_graph_plugins_interfaces_contactmanagement_ContactManagementLifeCycleInterfaceSpec")) {
                    return new C33649FtD((FbUserSession) objArr[0], str);
                }
                break;
            case 1492713981:
                if (str2.equals("com_facebook_messaging_inbox_jewel_plugins_interfaces_clientnotificationgenerator_JewelClientNotificationGeneratorInterfaceSpec")) {
                    return new C47691Mmb((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 1495273577:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_communitycreationaccessory_CommunityCreationInterfaceSpec")) {
                    FbUserSession fbUserSession3 = (FbUserSession) objArr[0];
                    Context context7 = (Context) objArr[1];
                    C41681s6 c41681s62 = (C41681s6) objArr[2];
                    DAT dat = (DAT) objArr[3];
                    InterfaceC875145m interfaceC875145m = (InterfaceC875145m) objArr[4];
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) objArr[5];
                    C0X0 c0x02 = (C0X0) objArr[6];
                    String str4 = (String) objArr[7];
                    return new C26712CiL(context7, c0x02, lifecycleOwner, fbUserSession3, interfaceC875145m, c41681s62, (C26791Cjc) objArr[10], dat, (C4CP) objArr[8], (Long) objArr[9], str, str4);
                }
                break;
            case 1495435180:
                if (str2.equals("com_facebook_messaging_threadview_initparams_plugins_interfaces_threadinitparamsmetadataprovider_ThreadInitParamsMetadataProviderInterfaceSpec")) {
                    return new C1733687m((FbUserSession) objArr[0], str);
                }
                break;
            case 1526019514:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_threaditemdata_ThreadItemDataInterfaceSpec")) {
                    return new C37231jA((Context) objArr[0], (FbUserSession) objArr[2], (EnumC35341fo) objArr[1], str);
                }
                break;
            case 1529591149:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_fragment_navigationlistener_NavigationListenerInterfaceSpec")) {
                    return new C44881y8((Context) objArr[0], (FbUserSession) objArr[1], (AbstractC90674Kz) objArr[2], str);
                }
                break;
            case 1544826311:
                if (str2.equals("com_facebook_messaging_stella_plugins_interfaces_incomingmessageconfig_IncomingMessageConfigInterfaceSpec")) {
                    return new C1074052r(str);
                }
                break;
            case 1576012053:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_hiddencommunitieslist_HiddenCommunitiesListInterfaceSpec")) {
                    MigColorScheme migColorScheme2 = (MigColorScheme) objArr[0];
                    InterfaceC875145m interfaceC875145m2 = (InterfaceC875145m) objArr[1];
                    FbUserSession fbUserSession4 = (FbUserSession) objArr[2];
                    return new C47689MmZ((Context) objArr[4], (C0X0) objArr[3], fbUserSession4, interfaceC875145m2, migColorScheme2, str);
                }
                break;
            case 1601222008:
                if (str2.equals("com_facebook_messaging_contactstab_plugins_interfaces_loader_ContactsTabLoaderInterfaceSpec")) {
                    Context context8 = (Context) objArr[0];
                    C33746Fuv c33746Fuv = (C33746Fuv) objArr[1];
                    return new C33647FtB(context8, (FbUserSession) objArr[3], (C61632qs) objArr[2], c33746Fuv, str);
                }
                break;
            case 1615039989:
                if (str2.equals("com_facebook_messaging_polling_plugins_interfaces_pollmutation_PollMutationHandlerInterfaceSpec")) {
                    Context context9 = (Context) objArr[0];
                    PollMutationHandlerInterfaceSpec$MutationHandlerOverride pollMutationHandlerInterfaceSpec$MutationHandlerOverride = (PollMutationHandlerInterfaceSpec$MutationHandlerOverride) objArr[1];
                    return new TA6(context9, (FbUserSession) objArr[3], (ThreadKey) objArr[2], pollMutationHandlerInterfaceSpec$MutationHandlerOverride, str);
                }
                break;
            case 1651857181:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_impressiontracker_InboxImpressionTrackListenerInterfaceSpec")) {
                    return new C23S((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 1658990889:
                if (str2.equals("com_facebook_messaging_msys_pushnotifications_plugins_interfaces_armadillonotificationclient_ArmadilloNotificationClientInterfaceSpec")) {
                    return new C883049l((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case 1663421645:
                if (str2.equals("com_facebook_messaging_polling_plugins_interfaces_polldetailsdata_PollDetailsDataInterfaceSpec")) {
                    return new TA5((Context) objArr[0], (FbUserSession) objArr[1], (ThreadKey) objArr[5], (PollDetailsDataInterfaceSpec$DataSourceOverride) objArr[2], (Capabilities) objArr[3], (ImmutableList) objArr[4], str);
                }
                break;
            case 1711705563:
                if (str2.equals("com_facebook_messaging_sup_plugins_interfaces_videocalling_SUPVideoCallingSpec")) {
                    return new C95534df((FbUserSession) objArr[0], str);
                }
                break;
            case 1713851233:
                if (str2.equals("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_badge_BadgeHandlerInterfaceSpec")) {
                    return new C66F((FbUserSession) objArr[0], str);
                }
                break;
            case 1731705741:
                if (str2.equals("com_facebook_messaging_highlightstab_activenow_plugins_interfaces_lifecycle_ActiveNowLifeCycleInterfaceSpec")) {
                    return new C33651FtF(str);
                }
                break;
            case 1735129284:
                if (str2.equals("com_facebook_messaging_settings_plugins_interfaces_mesettings_unseencount_MeSettingsUnseenCountProviderSpec")) {
                    return new C124265tA((Context) objArr[0], (FbUserSession) objArr[2], (InterfaceC162487io) objArr[1], str);
                }
                break;
            case 1735804778:
                if (str2.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_emptystate_FoldersEmptyStateInterfaceSpec")) {
                    Context context10 = (Context) objArr[0];
                    InterfaceC875145m interfaceC875145m3 = (InterfaceC875145m) objArr[1];
                    return new C3GC(context10, (C0X0) objArr[2], (FbUserSession) objArr[4], interfaceC875145m3, (C61622qr) objArr[3], (Long) objArr[5], str);
                }
                break;
            case 1738724351:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_actionbutton_ActionButtonInterfaceSpec")) {
                    Context context11 = (Context) objArr[0];
                    ThreadKey threadKey = (ThreadKey) objArr[1];
                    C0X0 c0x03 = (C0X0) objArr[2];
                    User user = (User) objArr[3];
                    Capabilities capabilities3 = (Capabilities) objArr[5];
                    ThreadSummary threadSummary = (ThreadSummary) objArr[6];
                    C33901cz c33901cz = (C33901cz) objArr[7];
                    InterfaceC30126E9m interfaceC30126E9m = (InterfaceC30126E9m) objArr[8];
                    HRZ hrz = (HRZ) objArr[9];
                    InterfaceC30127E9n interfaceC30127E9n = (InterfaceC30127E9n) objArr[10];
                    return new TAA(context11, (AbstractC10740Re) objArr[15], c0x03, (FbUserSession) objArr[12], threadKey, threadSummary, hrz, interfaceC30126E9m, (HPU) objArr[13], interfaceC30127E9n, user, capabilities3, c33901cz, str, ((Number) objArr[14]).longValue());
                }
                break;
            case 1744379448:
                if (str2.equals("com_facebook_messaging_polling_plugins_interfaces_pollvoterslistdata_PollVotersListDataProviderInterfaceSpec")) {
                    Context context12 = (Context) objArr[0];
                    FbUserSession fbUserSession5 = (FbUserSession) objArr[1];
                    String str5 = (String) objArr[2];
                    PollVotersListDataProviderInterfaceSpec$DataSourceOverride pollVotersListDataProviderInterfaceSpec$DataSourceOverride = (PollVotersListDataProviderInterfaceSpec$DataSourceOverride) objArr[3];
                    MigColorScheme migColorScheme3 = (MigColorScheme) objArr[4];
                    PollingPublishedOption pollingPublishedOption = (PollingPublishedOption) objArr[5];
                    return new C26727Cia(context12, (C0X0) objArr[8], fbUserSession5, (EnumC28011By) objArr[6], (ThreadKey) objArr[7], pollingPublishedOption, pollVotersListDataProviderInterfaceSpec$DataSourceOverride, (C27463CvX) objArr[9], migColorScheme3, str, str5);
                }
                break;
            case 1750449791:
                if (str2.equals("com_facebook_messaging_msys_thread_plugins_interfaces_banner_actionhandler_ThreadViewBannerActionHandlerInterfaceSpec")) {
                    Context context13 = (Context) objArr[0];
                    ThreadKey threadKey2 = (ThreadKey) objArr[1];
                    C62082rd c62082rd = (C62082rd) objArr[2];
                    InterfaceC164637mW interfaceC164637mW = (InterfaceC164637mW) objArr[3];
                    return new C47695Mmf(context13, (C0X0) objArr[6], (FbUserSession) objArr[4], c62082rd, threadKey2, (EBH) objArr[5], interfaceC164637mW, str);
                }
                break;
            case 1762701574:
                if (str2.equals("com_facebook_messaging_groups_plugins_interfaces_memberlistconfig_MemberListConfigInterfaceSpec")) {
                    return new C26718CiR((Context) objArr[0], (C0X0) objArr[4], (FbUserSession) objArr[1], (CommunityMemberListSource) objArr[2], (ParcelableSecondaryData) objArr[3], str);
                }
                break;
            case 1772073155:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_participantmetadataprovider_ThreadParticipantMetadataProviderInterfaceSpec")) {
                    return new C5SQ((Context) objArr[0], str);
                }
                break;
            case 1802717441:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_adminmessagewithlink_AdminMessageWithLinkInterfaceSpec")) {
                    Context context14 = (Context) objArr[0];
                    GenericAdminMessageInfo genericAdminMessageInfo = (GenericAdminMessageInfo) objArr[2];
                    String str6 = (String) objArr[3];
                    ThreadKey threadKey3 = (ThreadKey) objArr[5];
                    ThreadSummary threadSummary2 = (ThreadSummary) objArr[6];
                    C0X0 c0x04 = (C0X0) objArr[7];
                    InterfaceC165037nE interfaceC165037nE3 = (InterfaceC165037nE) objArr[8];
                    return new C205269oa(context14, c0x04, (FbUserSession) objArr[10], (InterfaceC187048r6) objArr[9], genericAdminMessageInfo, threadKey3, threadSummary2, interfaceC165037nE3, str, str6);
                }
                break;
            case 1813518800:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_expandableadminmessage_ExpandableAdminMessageWrapperDecorationInterfaceSpec")) {
                    return new C33685Ftn((Context) objArr[0], (InterfaceC187048r6) objArr[3], (C1927196v) objArr[1], (Capabilities) objArr[2], str);
                }
                break;
            case 1859209138:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_backpresshandler_ThreadViewBackpressHandlerInterfaceSpec")) {
                    return new C3GD((Context) objArr[1], (FbUserSession) objArr[0], (ThreadKey) objArr[2], str);
                }
                break;
            case 1865695615:
                if (str2.equals("com_facebook_xapp_messaging_linkhandling_plugins_interfaces_listener_LinkHandlerListenerInterfaceSpec")) {
                    return new TAF((Uri) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case 1869972413:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagelist_freeformtransformation_FreeformListTransformationInterfaceSpec")) {
                    return new C181458gK((Context) objArr[1], (FbUserSession) objArr[0], (C181248fy) objArr[2], (C181298g4) objArr[3], str);
                }
                break;
            case 1892067564:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_promotionbanner_PromotionBannerInterfaceSpec")) {
                    Context context15 = (Context) objArr[0];
                    InterfaceC88964Cw interfaceC88964Cw = (InterfaceC88964Cw) objArr[1];
                    LifecycleOwner lifecycleOwner2 = (LifecycleOwner) objArr[2];
                    return new C44041we(context15, (C0X0) objArr[3], lifecycleOwner2, (FbUserSession) objArr[6], (AbstractC90674Kz) objArr[4], interfaceC88964Cw, (C44031wc) objArr[5], (ParcelableSecondaryData) objArr[7], str);
                }
                break;
            case 1903212208:
                if (str2.equals("com_facebook_mig_scheme_plugins_interfaces_themepreferencesmodesetter_ThemePreferencesModeSetterInterfaceSpec")) {
                    return new C33241bX((FbUserSession) objArr[0], str);
                }
                break;
            case 1904535147:
                if (str2.equals("com_facebook_messaging_contextbanner_plugins_interfaces_fetcher_ContextItemFetcherInterfaceSpec")) {
                    return new C47690Mma((Context) objArr[0], (FbUserSession) objArr[4], (ThreadKey) objArr[1], (ThreadSummary) objArr[2], (User) objArr[3], str);
                }
                break;
            case 1957937253:
                if (str2.equals("com_facebook_messaging_xma_template_plugins_interfaces_media_GenericXmaMediaSpec")) {
                    Context context16 = (Context) objArr[0];
                    C181488gO c181488gO3 = (C181488gO) objArr[1];
                    InterfaceC22305AjS interfaceC22305AjS = (InterfaceC22305AjS) objArr[2];
                    return new C183108jY(context16, (FbUserSession) objArr[3], (InterfaceC187048r6) objArr[4], interfaceC22305AjS, c181488gO3, (C183098jX) objArr[6], (Float) objArr[5], str);
                }
                break;
            case 1979451687:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_channeleditingoperation_ChannelEditingOperationInterfaceSpec")) {
                    Context context17 = (Context) objArr[0];
                    boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                    return new C26710CiJ(context17, (LifecycleOwner) objArr[3], (FbUserSession) objArr[4], (E9M) objArr[2], str, zBooleanValue);
                }
                break;
            case 1983767982:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_imagerequest_ImageRequestTransformerInterfaceSpec")) {
                    return new C8XV((ImageAttachmentData) objArr[0], (C181488gO) objArr[1], str);
                }
                break;
            case 1993277214:
                if (str2.equals("com_facebook_messaging_settings_plugins_interfaces_mesettings_lifecycle_MeSettingsLifecycleInterfaceSpec")) {
                    return new C33670FtY(str);
                }
                break;
            case 2010269199:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_banner_dismissbutton_ThreadViewBannerDismissButtonClickListenerInterfaceSpec")) {
                    return new C82a((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 2014766182:
                if (str2.equals("com_facebook_messaging_groups_plugins_interfaces_memberlistitem_MemberListItemInterfaceSpec")) {
                    Context context18 = (Context) objArr[0];
                    MigColorScheme migColorScheme4 = (MigColorScheme) objArr[1];
                    FbUserSession fbUserSession6 = (FbUserSession) objArr[2];
                    InterfaceC30071E7i interfaceC30071E7i = (InterfaceC30071E7i) objArr[3];
                    EnumC28011By enumC28011By = (EnumC28011By) objArr[4];
                    Integer num = (Integer) objArr[5];
                    ParcelableSecondaryData parcelableSecondaryData = (ParcelableSecondaryData) objArr[6];
                    return new C26721CiU(context18, (C0X0) objArr[7], fbUserSession6, interfaceC30071E7i, enumC28011By, (ThreadSummary) objArr[9], (C28565Dct) objArr[8], migColorScheme4, parcelableSecondaryData, num, str);
                }
                break;
            case 2028571013:
                if (str2.equals("com_facebook_messaging_polling_plugins_interfaces_pollplanningactions_PollDetailsPlanningActionsInterfaceSpec")) {
                    Context context19 = (Context) objArr[0];
                    ThreadKey threadKey4 = (ThreadKey) objArr[1];
                    return new C33666FtU(context19, (View) objArr[2], (FbUserSession) objArr[4], threadKey4, str, (String) objArr[3]);
                }
                break;
            case 2053837081:
                if (str2.equals("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_profileshortcut_ProfileShortcutHandlerInterfaceSpec")) {
                    return new C84043vO((Context) objArr[0], (C0X0) objArr[2], (FbUserSession) objArr[1], str);
                }
                break;
            case 2060635129:
                if (str2.equals("com_facebook_messaging_suggestedkeyboard_plugins_interfaces_suggestionrow_SuggestedRowInterfaceSpec")) {
                    Context context20 = (Context) objArr[0];
                    FbUserSession fbUserSession7 = (FbUserSession) objArr[1];
                    TFW tfw = (TFW) objArr[2];
                    Function0 function0 = (Function0) objArr[3];
                    return new TA9(context20, (EditText) objArr[7], (C0X0) objArr[4], (LifecycleOwner) objArr[5], fbUserSession7, (AbstractC90674Kz) objArr[6], tfw, str, function0);
                }
                break;
            case 2104821006:
                if (str2.equals("com_facebook_messaging_tray_plugins_interfaces_processor_InboxTrayLoaderResultProcessorInterfaceSpec")) {
                    return new C36501hs((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 2107903268:
                if (str2.equals("com_facebook_messaging_business_common_calltoaction_plugins_interfaces_linkhandlingwhitelist_LinkHandlingWhitelistInterfaceSpec")) {
                    return new C33646FtA((Context) objArr[0], (Uri) objArr[2], (FbUserSession) objArr[1], (Message) objArr[3], str);
                }
                break;
            case 2126489604:
                if (str2.equals("com_facebook_messaging_msys_thread_plugins_interfaces_processor_ProcessorMetadataFactoryInterfaceSpec")) {
                    return new C130596Cn((Context) objArr[0], (FbUserSession) objArr[1], (ThreadKey) objArr[2], str);
                }
                break;
            case 2127531995:
                if (str2.equals("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_folderclick_HomeDrawerFolderClickHandlerInterfaceSpec")) {
                    Context context21 = (Context) objArr[0];
                    C33843Fwl c33843Fwl = (C33843Fwl) objArr[1];
                    return new C33657FtL(context21, (C0X0) objArr[3], (FbUserSession) objArr[4], (InterfaceC875145m) objArr[2], c33843Fwl, str);
                }
                break;
        }
        throw new RuntimeException(AbstractC10760Rg.A0Z(str2, " is not a known interface name"));
    }

    public static Object A03(String str, String str2, Object[] objArr, int i) {
        switch (i) {
            case 422251194:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_clickhandler_ClickHandlerInterfaceSpec")) {
                    Context context = (Context) objArr[0];
                    C29B c29b = (C29B) objArr[1];
                    C0X0 c0x0 = (C0X0) objArr[2];
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) objArr[3];
                    InterfaceC875145m interfaceC875145m = (InterfaceC875145m) objArr[4];
                    FbUserSession fbUserSession = (FbUserSession) objArr[5];
                    C77783jP c77783jP = (C77783jP) objArr[6];
                    return new C142086km(context, (AbstractC10740Re) objArr[9], c0x0, lifecycleOwner, fbUserSession, (CallerContext) objArr[7], interfaceC875145m, (InterfaceC88804Cb) objArr[10], c29b, c77783jP, str, (String) objArr[8]);
                }
                break;
            case 445380621:
                if (str2.equals("com_facebook_messaging_powerups_plugins_interfaces_previewwrapper_PowerupPreviewWrapperInterfaceSpec")) {
                    return new C205249oY((FbUserSession) objArr[0], (C200949g7) objArr[1], str);
                }
                break;
            case 480329458:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_textwatcher_ComposerTextWatcherInterfaceSpec")) {
                    Context context2 = (Context) objArr[0];
                    AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) objArr[1];
                    EBB ebb = (EBB) objArr[2];
                    return new C137076bb(context2, (LifecycleOwner) objArr[5], (FbUserSession) objArr[6], abstractC90674Kz, (InterfaceC161447h8) objArr[3], (InterfaceC161457h9) objArr[4], ebb, (ThreadViewParams) objArr[7], str);
                }
                break;
            case 492811293:
                if (str2.equals("com_facebook_messaging_inbox_jewel_plugins_interfaces_impressionhandler_JewelImpressionHandlerInterfaceSpec")) {
                    return new C26724CiX((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 520339157:
                if (str2.equals("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_pushnotificationhandler_SecureMessageOverWAPushNotificationHandlerInterfaceSpec")) {
                    return new C57332hX((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 538607967:
                if (str2.equals("com_facebook_messaging_nativepagereply_plugins_interfaces_toolstabiteminterface_ToolsTabItemInterfaceSpec")) {
                    return new C47696Mmg((Context) objArr[0], (FbUserSession) objArr[1], (GDF) objArr[4], (HNJ) objArr[2], (MigColorScheme) objArr[3], str);
                }
                break;
            case 544969186:
                if (str2.equals("com_facebook_messaging_msys_thread_xma_plugins_interfaces_metadata_XmaMetadataInterfaceSpec")) {
                    return new C138896ew((Context) objArr[0], (FbUserSession) objArr[2], (C6DJ) objArr[1], str, ((Number) objArr[3]).intValue(), ((Number) objArr[4]).intValue());
                }
                break;
            case 549424550:
                if (str2.equals("com_facebook_messaging_groups_plugins_interfaces_memberlistheader_MemberListHeaderInterfaceSpec")) {
                    Context context3 = (Context) objArr[0];
                    FbUserSession fbUserSession2 = (FbUserSession) objArr[1];
                    MigColorScheme migColorScheme = (MigColorScheme) objArr[2];
                    List list = (List) objArr[3];
                    ThreadSummary threadSummary = (ThreadSummary) objArr[4];
                    Integer num = (Integer) objArr[5];
                    return new C26720CiT(context3, (C0X0) objArr[7], fbUserSession2, threadSummary, migColorScheme, (ParcelableSecondaryData) objArr[6], num, str, list);
                }
                break;
            case 599214623:
                if (str2.equals("com_facebook_messaging_accountlogin_plugins_interfaces_accesstoken_AccessTokenRetrieverSpec")) {
                    return new NCD(str);
                }
                break;
            case 659334169:
                if (str2.equals("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_folderitem_HomeDrawerFolderItemInterfaceSpec")) {
                    return new C33658FtM((Context) objArr[0], (FbUserSession) objArr[2], (CKX) objArr[3], (HNK) objArr[1], str);
                }
                break;
            case 693215039:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_menuitem_MenuItemInterfaceSpec")) {
                    Context context4 = (Context) objArr[0];
                    ThreadKey threadKey = (ThreadKey) objArr[1];
                    User user = (User) objArr[2];
                    ThreadSummary threadSummary2 = (ThreadSummary) objArr[3];
                    C33901cz c33901cz = (C33901cz) objArr[4];
                    Capabilities capabilities = (Capabilities) objArr[5];
                    InterfaceC875145m interfaceC875145m2 = (InterfaceC875145m) objArr[6];
                    C0X0 c0x02 = (C0X0) objArr[7];
                    InterfaceC30126E9m interfaceC30126E9m = (InterfaceC30126E9m) objArr[8];
                    InterfaceC30127E9n interfaceC30127E9n = (InterfaceC30127E9n) objArr[9];
                    return new TAB(context4, c0x02, (FbUserSession) objArr[11], interfaceC875145m2, threadKey, threadSummary2, interfaceC30126E9m, (HPU) objArr[10], interfaceC30127E9n, user, capabilities, c33901cz, str);
                }
                break;
            case 696883327:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_bubble_TextBubbleComponentInterfaceSpec")) {
                    return new C8a7((Context) objArr[0], (FbUserSession) objArr[4], (AbstractC90674Kz) objArr[1], (InterfaceC187048r6) objArr[2], (C181488gO) objArr[3], str);
                }
                break;
            case 719752602:
                if (str2.equals("com_facebook_messaging_msys_thread_plugins_interfaces_composer_localcomposerreplacement_LocalComposerReplacementInterfaceSpec")) {
                    return new C78a((FbUserSession) objArr[1], (InterfaceC162797jO) objArr[0], (Capabilities) objArr[2], str);
                }
                break;
            case 723514856:
                if (str2.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_upclickhandler_FoldersFragmentUpClickHandlerInterfaceSpec")) {
                    Context context5 = (Context) objArr[0];
                    ParcelableSecondaryData parcelableSecondaryData = (ParcelableSecondaryData) objArr[1];
                    C4CP c4cp = (C4CP) objArr[2];
                    return new C33655FtJ(context5, (FbUserSession) objArr[3], c4cp, parcelableSecondaryData, (Runnable) objArr[6], str, (Function0) objArr[7], ((Boolean) objArr[4]).booleanValue(), ((Boolean) objArr[5]).booleanValue());
                }
                break;
            case 729960153:
                if (str2.equals("com_facebook_messaging_xma_template_plugins_interfaces_bodyextra_GenericXmaBodyExtraSpec")) {
                    C181488gO c181488gO = (C181488gO) objArr[0];
                    InterfaceC22305AjS interfaceC22305AjS = (InterfaceC22305AjS) objArr[1];
                    return new C183148jd((C0X0) objArr[3], (FbUserSession) objArr[2], interfaceC22305AjS, c181488gO, str);
                }
                break;
            case 733589421:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_externalsharehscrollbutton_ExternalShareHscrollButtonInterfaceSpec")) {
                    MigColorScheme migColorScheme2 = (MigColorScheme) objArr[0];
                    C0X0 c0x03 = (C0X0) objArr[1];
                    ThreadSummary threadSummary3 = (ThreadSummary) objArr[2];
                    String str3 = (String) objArr[3];
                    String str4 = (String) objArr[4];
                    String str5 = (String) objArr[5];
                    String str6 = (String) objArr[6];
                    return new C26713CiM(c0x03, (Pj8) objArr[8], (FbUserSession) objArr[7], threadSummary3, migColorScheme2, str, str3, str4, str5, str6);
                }
                break;
            case 770140741:
                if (str2.equals("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_tabcontent_TabContentInterfaceSpec")) {
                    Context context6 = (Context) objArr[0];
                    C33931d2 c33931d2 = (C33931d2) objArr[1];
                    InterfaceC883249o interfaceC883249o = (InterfaceC883249o) objArr[2];
                    MigColorScheme migColorScheme3 = (MigColorScheme) objArr[3];
                    C33941d3 c33941d3 = (C33941d3) objArr[4];
                    return new C34531e7(context6, (FbUserSession) objArr[5], c33931d2, c33941d3, interfaceC883249o, migColorScheme3, str, ((Number) objArr[7]).intValue(), ((Boolean) objArr[6]).booleanValue());
                }
                break;
            case 786443707:
                if (str2.equals("com_facebook_messaging_sharing_broadcastflow_mutation_loader_plugins_interfaces_sectionsloader_BroadcastFlowSectionsLoaderInterfaceSpec")) {
                    Context context7 = (Context) objArr[0];
                    InterfaceC36313HNo interfaceC36313HNo = (InterfaceC36313HNo) objArr[1];
                    InterfaceC36404HRe interfaceC36404HRe = (InterfaceC36404HRe) objArr[2];
                    FbUserSession fbUserSession3 = (FbUserSession) objArr[3];
                    Set set = (Set) objArr[4];
                    EnumC32463FLf enumC32463FLf = (EnumC32463FLf) objArr[5];
                    ListenableFuture listenableFuture = (ListenableFuture) objArr[6];
                    ListenableFuture listenableFuture2 = (ListenableFuture) objArr[7];
                    ListenableFuture listenableFuture3 = (ListenableFuture) objArr[8];
                    boolean zBooleanValue = ((Boolean) objArr[9]).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) objArr[10]).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) objArr[11]).booleanValue();
                    return new C33673Ftb(context7, fbUserSession3, enumC32463FLf, interfaceC36313HNo, interfaceC36404HRe, (GC2) objArr[14], (ImmutableList.Builder) objArr[12], (ImmutableList.Builder) objArr[13], listenableFuture, listenableFuture2, listenableFuture3, str, (String) objArr[15], set, zBooleanValue, zBooleanValue2, zBooleanValue3);
                }
                break;
            case 812001795:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagelistlongclickoutside_MessageListLongClickOutsideInterfaceSpec")) {
                    return new C6ZR((Context) objArr[1], (C0X0) objArr[2], (FbUserSession) objArr[0], str);
                }
                break;
            case 822776552:
                if (str2.equals("com_facebook_messaging_montage_composer_plugins_interfaces_fbstorieseditor_MontageFbStoriesEditorLauncherSpec")) {
                    return new C33656FtK((FbUserSession) objArr[0], str);
                }
                break;
            case 853955314:
                if (str2.equals("com_facebook_messaging_omnipicker_plugins_interfaces_subtitle_OmnipickerSubtitleInterfaceSpec")) {
                    return new C33663FtR((Context) objArr[1], (FbUserSession) objArr[0], (ThreadSummary) objArr[2], str);
                }
                break;
            case 863906673:
                if (str2.equals("com_facebook_messaging_inbox_jewel_plugins_interfaces_listitemtilerenderer_JewelListItemTileRendererInterfaceSpec")) {
                    FbUserSession fbUserSession4 = (FbUserSession) objArr[0];
                    return new C33652FtG((Context) objArr[1], fbUserSession4, (C5qI) objArr[3], (MigColorScheme) objArr[2], str);
                }
                break;
            case 867884065:
                if (str2.equals("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_skew_TincanOverWAServerAdjustedTimeManagerInterfaceSpec")) {
                    return new JKU((Context) objArr[0], str);
                }
                break;
            case 877380052:
                if (str2.equals("com_facebook_messaging_msys_lifecycle_plugins_interfaces_lifecycle_MsysLifecyclePluginInterfaceSpec")) {
                    return new C2VQ((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case 887456790:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_lifecycle_ThreadSettingsLifecycleInterfaceSpec")) {
                    Context context8 = (Context) objArr[0];
                    LifecycleOwner lifecycleOwner2 = (LifecycleOwner) objArr[1];
                    HPU hpu = (HPU) objArr[2];
                    return new C33678Ftg(context8, lifecycleOwner2, (FbUserSession) objArr[4], (ThreadKey) objArr[3], hpu, str);
                }
                break;
            case 915215874:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_topsheetcontainer_ComposerTopSheetContainerInterfaceSpec")) {
                    Context context9 = (Context) objArr[0];
                    EBB ebb2 = (EBB) objArr[1];
                    InterfaceC161447h8 interfaceC161447h8 = (InterfaceC161447h8) objArr[2];
                    InterfaceC161457h9 interfaceC161457h9 = (InterfaceC161457h9) objArr[3];
                    C136706ay c136706ay = (C136706ay) objArr[4];
                    return new C137566cU(context9, (C0X0) objArr[5], (FbUserSession) objArr[7], (AbstractC90674Kz) objArr[6], c136706ay, interfaceC161447h8, interfaceC161457h9, ebb2, str);
                }
                break;
            case 938074749:
                if (str2.equals("com_facebook_messaging_inbox_jewel_plugins_interfaces_actionhandler_JewelActionHandlerInterfaceSpec")) {
                    Context context10 = (Context) objArr[0];
                    FbUserSession fbUserSession5 = (FbUserSession) objArr[1];
                    InterfaceC875145m interfaceC875145m3 = (InterfaceC875145m) objArr[2];
                    return new TA2(context10, (View) objArr[4], (C0X0) objArr[3], fbUserSession5, interfaceC875145m3, (C27620Cyl) objArr[5], str);
                }
                break;
            case 961296833:
                if (str2.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_menu_FoldersMenuItemInterfaceSpec")) {
                    Context context11 = (Context) objArr[0];
                    ParcelableSecondaryData parcelableSecondaryData2 = (ParcelableSecondaryData) objArr[1];
                    C33901cz c33901cz2 = (C33901cz) objArr[2];
                    EnumC28011By enumC28011By = (EnumC28011By) objArr[3];
                    InterfaceC875145m interfaceC875145m4 = (InterfaceC875145m) objArr[4];
                    return new C65432xk(context11, (AbstractC10740Re) objArr[9], (C0X0) objArr[5], (FbUserSession) objArr[6], interfaceC875145m4, (C3HG) objArr[10], enumC28011By, (ThreadKey) objArr[7], (MultiSelectBroadcastReceiver$BulkActionsConfig) objArr[11], parcelableSecondaryData2, c33901cz2, (Long) objArr[8], str);
                }
                break;
            case 970438352:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_contextmenu_ContextMenuPluginInterfaceSpec")) {
                    Context context12 = (Context) objArr[0];
                    Message message = (Message) objArr[1];
                    Capabilities capabilities2 = (Capabilities) objArr[2];
                    ThreadSummary threadSummary4 = (ThreadSummary) objArr[3];
                    C6U0 c6u0 = (C6U0) objArr[4];
                    InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) objArr[5];
                    C33901cz c33901cz3 = (C33901cz) objArr[6];
                    return new C33684Ftm(context12, (LifecycleOwner) objArr[8], (FbUserSession) objArr[7], interfaceC187048r6, message, threadSummary4, c6u0, capabilities2, c33901cz3, str);
                }
                break;
            case 994305024:
                if (str2.equals("com_facebook_messaging_rtc_plugins_interfaces_activity_RtcInCallActivityClassProviderInterfaceSpec")) {
                    return new C8MH(str);
                }
                break;
            case 1004793673:
                if (str2.equals("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_appplatform_AppPlatformOverriderInterfaceSpec")) {
                    return new C32751ac(str);
                }
                break;
            case 1009127470:
                if (str2.equals("com_facebook_messaging_threadwarning_plugins_interfaces_dialog_ThreadWarningDialogInterfaceSpec")) {
                    return new C134086Rh((Context) objArr[0], (FbUserSession) objArr[3], (ThreadSummary) objArr[1], str, ((Number) objArr[2]).intValue());
                }
                break;
            case 1030017490:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_banner_ThreadViewBannerInterfaceSpec")) {
                    return new C44908LBn((Context) objArr[0], (FbUserSession) objArr[1], (AbstractC90674Kz) objArr[4], (ThreadKey) objArr[2], (InterfaceC165037nE) objArr[3], str);
                }
                break;
            case 1035170789:
                if (str2.equals("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_tabtoolbarbutton_TabToolbarButtonInterfaceSpec")) {
                    Context context13 = (Context) objArr[0];
                    FbUserSession fbUserSession6 = (FbUserSession) objArr[1];
                    return new C45511zJ(context13, (C0X0) objArr[2], fbUserSession6, (InterfaceC875145m) objArr[4], (InterfaceC883249o) objArr[3], (MultiSelectBroadcastReceiver$BulkActionsConfig) objArr[5], (MigColorScheme) objArr[6], (C33901cz) objArr[7], str);
                }
                break;
            case 1054012016:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_threadviewentrypoint_resulthandler_ThreadSettingsResultInterfaceSpec")) {
                    FbUserSession fbUserSession7 = (FbUserSession) objArr[0];
                    Context context14 = (Context) objArr[1];
                    InterfaceC165037nE interfaceC165037nE = (InterfaceC165037nE) objArr[2];
                    return new C7XM(context14, (C0X0) objArr[6], fbUserSession7, (ThreadKey) objArr[3], (C60U) objArr[4], interfaceC165037nE, (MigColorScheme) objArr[5], str);
                }
                break;
            default:
                return A02(str, str2, objArr, i);
        }
        throw new RuntimeException(AbstractC10760Rg.A0Z(str2, " is not a known interface name"));
    }

    public static Object A04(String str, String str2, Object[] objArr, int i) {
        switch (i) {
            case -1137473100:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagelist_secondarydata_MessageListSecondaryDataInterfaceSpec")) {
                    Context context = (Context) objArr[0];
                    Message message = (Message) objArr[1];
                    boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) objArr[3]).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) objArr[4]).booleanValue();
                    return new C8YW(context, (FbUserSession) objArr[7], message, (C181248fy) objArr[5], (C181298g4) objArr[6], str, zBooleanValue, zBooleanValue2, zBooleanValue3);
                }
                break;
            case -1104002982:
                if (str2.equals("com_facebook_messaging_quickpromotion_plugins_interfaces_threadviewattributes_ThreadViewQpTriggerContextAttributesAmenderInterfaceSpec")) {
                    return new C171547zX((Context) objArr[1], (FbUserSession) objArr[0], (ThreadSummary) objArr[2], str);
                }
                break;
            case -1101965886:
                if (str2.equals("com_facebook_messaging_sync_plugins_interfaces_deltamarkreadinterface_DeltaMarkReadInterfaceSpec")) {
                    return new C33674Ftc(str);
                }
                break;
            case -1052881914:
                if (str2.equals("com_facebook_messaging_groups_plugins_interfaces_memberlistactionitem_MemberListActionItemInterfaceSpec")) {
                    FbUserSession fbUserSession = (FbUserSession) objArr[0];
                    Context context2 = (Context) objArr[1];
                    Capabilities capabilities = (Capabilities) objArr[2];
                    return new TEU(context2, (C0X0) objArr[4], fbUserSession, (ThreadKey) objArr[3], (ThreadSummary) objArr[5], capabilities, str);
                }
                break;
            case -1042885722:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_logging_ThreadViewConversionLoggingInterfaceSpec")) {
                    return new C205279ob((ThreadSummary) objArr[0], str);
                }
                break;
            case -1019303630:
                if (str2.equals("com_facebook_presence_plugins_interfaces_presenceupdate_PresenceUpdateInterfaceSpec")) {
                    return new C1Y6((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -1013410639:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_actionbar_ComposerActionBarMaxButtonCountOverrideInterfaceSpec")) {
                    return new C179988d9((ThreadSummary) objArr[0], str);
                }
                break;
            case -1011074909:
                if (str2.equals("com_facebook_messaging_neue_nux_plugins_interfaces_interactions_NeueNuxOnBackSpec")) {
                    return new C47698Mmi((FbUserSession) objArr[0], str);
                }
                break;
            case -991127765:
                if (str2.equals("com_facebook_messaging_virtualfolders_plugins_interfaces_dbthreadsiterator_VirtualFolderDbThreadSummaryIteratorSpec")) {
                    return new C33688Ftq((Context) objArr[0], (C100924nV) objArr[1], str);
                }
                break;
            case -990111060:
                if (str2.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_logging_FoldersItemsLoggingInterfaceSpec")) {
                    return new C33653FtH((Context) objArr[0], (FbUserSession) objArr[2], (ParcelableSecondaryData) objArr[1], str);
                }
                break;
            case -981327272:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagelist_headerfooter_MessageListHeaderFooterInterfaceSpec")) {
                    return new C181308g5((Context) objArr[0], (FbUserSession) objArr[3], (C181248fy) objArr[1], (C181298g4) objArr[2], str);
                }
                break;
            case -956934062:
                if (str2.equals("com_facebook_messaging_tray_plugins_interfaces_itemsupplierstrategy_TrayItemSupplierStrategyInterfaceSpec")) {
                    return new C35711gS((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -938279147:
                if (str2.equals("com_facebook_rtc_plugins_interfaces_calllifecycle_CallLifecyclePluginInterfaceSpec")) {
                    return new C176348Ld((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -926020020:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_keyboard_ComposerKeyboardFactoryInterfaceSpec")) {
                    Context context3 = (Context) objArr[0];
                    AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) objArr[1];
                    InterfaceC165107nL interfaceC165107nL = (InterfaceC165107nL) objArr[2];
                    EBB ebb = (EBB) objArr[3];
                    InterfaceC161447h8 interfaceC161447h8 = (InterfaceC161447h8) objArr[4];
                    InterfaceC161457h9 interfaceC161457h9 = (InterfaceC161457h9) objArr[5];
                    return new C137046bX(context3, (C0X0) objArr[8], (LifecycleOwner) objArr[9], (FbUserSession) objArr[10], abstractC90674Kz, (C136706ay) objArr[6], (C137026bV) objArr[7], interfaceC161447h8, interfaceC161457h9, ebb, interfaceC165107nL, str);
                }
                break;
            case -909305531:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_suggestedcommunitychatslist_SuggestedCommunityChatsListInterfaceSpec")) {
                    return new C26717CiQ((Context) objArr[3], (C0X0) objArr[4], (FbUserSession) objArr[5], (C41681s6) objArr[0], (InterfaceC88804Cb) objArr[6], (EnumC35341fo) objArr[7], (MigColorScheme) objArr[1], str, (List) objArr[2], (Function0) objArr[8]);
                }
                break;
            case -908262894:
                if (str2.equals("com_facebook_messaging_sharedcontent_plugins_interfaces_tabcontent_SharedContentTabContentInterfaceSpec")) {
                    Context context4 = (Context) objArr[0];
                    C41681s6 c41681s6 = (C41681s6) objArr[1];
                    List list = (List) objArr[2];
                    C27465CvZ c27465CvZ = (C27465CvZ) objArr[3];
                    ThreadKey threadKey = (ThreadKey) objArr[4];
                    User user = (User) objArr[5];
                    AbstractC89334Eq abstractC89334Eq = (AbstractC89334Eq) objArr[6];
                    C0X0 c0x0 = (C0X0) objArr[7];
                    CZT czt = (CZT) objArr[8];
                    CKB ckb = (CKB) objArr[9];
                    return new C26730Cid(context4, (View) objArr[11], c0x0, abstractC89334Eq, (FbUserSession) objArr[10], c41681s6, threadKey, c27465CvZ, ckb, czt, user, str, list);
                }
                break;
            case -875911014:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_lifecycle_ThreadViewLifecycleInterfaceSpec")) {
                    Context context5 = (Context) objArr[0];
                    InterfaceC164467mE interfaceC164467mE = (InterfaceC164467mE) objArr[1];
                    InterfaceC163717ku interfaceC163717ku = (InterfaceC163717ku) objArr[2];
                    InterfaceC1519378y interfaceC1519378y = (InterfaceC1519378y) objArr[3];
                    InterfaceC161497hD interfaceC161497hD = (InterfaceC161497hD) objArr[4];
                    InterfaceC50464OTy interfaceC50464OTy = (InterfaceC50464OTy) objArr[5];
                    EAJ eaj = (EAJ) objArr[6];
                    InterfaceC164967n3 interfaceC164967n3 = (InterfaceC164967n3) objArr[7];
                    InterfaceC162517ir interfaceC162517ir = (InterfaceC162517ir) objArr[8];
                    U89 u89 = (U89) objArr[9];
                    InterfaceC165037nE interfaceC165037nE = (InterfaceC165037nE) objArr[10];
                    InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) objArr[11];
                    return new C6VP(context5, (LifecycleOwner) objArr[13], (FbUserSession) objArr[14], (AbstractC90674Kz) objArr[12], u89, interfaceC162517ir, interfaceC141096ir, interfaceC164467mE, interfaceC165037nE, eaj, interfaceC163717ku, interfaceC164967n3, interfaceC1519378y, interfaceC161497hD, interfaceC50464OTy, str);
                }
                break;
            case -866843825:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_adminmessagecta_AdminMessageCtaInterfaceSpec")) {
                    Context context6 = (Context) objArr[0];
                    FbUserSession fbUserSession2 = (FbUserSession) objArr[1];
                    AdminMessageCta adminMessageCta = (AdminMessageCta) objArr[2];
                    String str3 = (String) objArr[3];
                    ThreadKey threadKey2 = (ThreadKey) objArr[4];
                    ThreadSummary threadSummary = (ThreadSummary) objArr[5];
                    return new C8ZQ(context6, (C0X0) objArr[7], fbUserSession2, (InterfaceC187048r6) objArr[6], adminMessageCta, threadKey2, threadSummary, (InterfaceC165037nE) objArr[8], str, str3);
                }
                break;
            case -851098888:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_transitions_MessageTransitionsInterfaceSpec")) {
                    return new C179608cK((FbUserSession) objArr[0], (C2QM) objArr[1], str, ((Boolean) objArr[2]).booleanValue());
                }
                break;
            case -833993927:
                if (str2.equals("com_facebook_messaging_app_plugins_interfaces_lowmemory_OnTrimMemorySpec")) {
                    return new C61292qD(str);
                }
                break;
            case -827741063:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_sectionheader_SectionHeaderInterfaceSpec")) {
                    Context context7 = (Context) objArr[0];
                    InterfaceC30127E9n interfaceC30127E9n = (InterfaceC30127E9n) objArr[1];
                    HRZ hrz = (HRZ) objArr[2];
                    return new C33681Ftj(context7, (FbUserSession) objArr[5], (ThreadKey) objArr[3], (ThreadSummary) objArr[6], hrz, interfaceC30127E9n, (C33901cz) objArr[4], str);
                }
                break;
            case -817233973:
                if (str2.equals("com_facebook_messaging_highlightstab_xsharelibraries_composer_sender_plugins_interfaces_preprocessor_HTMessagePreprocessorInterfaceSpec")) {
                    return new C26722CiV((FbUserSession) objArr[0], (HighlightsFeedContent) objArr[1], str);
                }
                break;
            case -815213449:
                if (str2.equals("com_facebook_stickers_keyboardls_plugins_interfaces_tabs_StickerTabsInterfaceSpec")) {
                    return new TAE((Context) objArr[0], (FbUserSession) objArr[1], (InterfaceC44608KzS) objArr[2], str);
                }
                break;
            case -791398948:
                if (str2.equals("com_facebook_messaging_communitymessaging_threadedreplies_plugins_interfaces_titlebaroptionsmenuitem_ThreadedRepliesTitleBarOptionsMenuItemInterfaceSpec")) {
                    Context context8 = (Context) objArr[0];
                    ThreadSummary threadSummary2 = (ThreadSummary) objArr[1];
                    C0X0 c0x02 = (C0X0) objArr[2];
                    Capabilities capabilities2 = (Capabilities) objArr[3];
                    return new TA0(context8, c0x02, (FbUserSession) objArr[6], threadSummary2, (InterfaceC141096ir) objArr[4], (InterfaceC36401HRb) objArr[5], capabilities2, str);
                }
                break;
            case -788253469:
                if (str2.equals("com_facebook_messaging_xma_template_plugins_interfaces_cta_GenericXmaCtaHandlerSpec")) {
                    return new C183218jk((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case -772628639:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_TitleBarInterfaceSpec")) {
                    return new C136546ah((Context) objArr[2], (ViewGroup) objArr[3], (FbUserSession) objArr[0], (AbstractC90674Kz) objArr[1], (C136536ag) objArr[4], str);
                }
                break;
            case -771792168:
                if (str2.equals("com_facebook_messaging_capability_thread_plugins_interfaces_threadtypecapability_ThreadTypeCapabilitySpec")) {
                    return new C5TG((ThreadSummary) objArr[0], str);
                }
                break;
            case -767252653:
                if (str2.equals("com_facebook_messaging_quickpromotion_plugins_interfaces_threadviewtrigger_ThreadViewQpTriggerInterfaceSpec")) {
                    Context context9 = (Context) objArr[0];
                    ThreadKey threadKey3 = (ThreadKey) objArr[1];
                    return new C44907LBm(context9, (FbUserSession) objArr[3], (AbstractC90674Kz) objArr[2], threadKey3, str);
                }
                break;
            case -767194897:
                if (str2.equals("com_facebook_messaging_linkhandling_plugins_interfaces_linkhandler_LinkHandlerInterfaceSpec")) {
                    return new C7XI((FbUserSession) objArr[0], str);
                }
                break;
            case -703075800:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_contextsubheading_ThreadSettingsContextSubheadingInterfaceSpec")) {
                    return new C33677Ftf((Context) objArr[0], (FbUserSession) objArr[6], (ThreadKey) objArr[1], (ThreadSummary) objArr[2], (User) objArr[3], (Capabilities) objArr[4], (C33901cz) objArr[5], str);
                }
                break;
            case -690692379:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_customxmalayoutwrapper_CustomXMALayoutWrapperDecorationInterfaceSpec")) {
                    Context context10 = (Context) objArr[0];
                    C181488gO c181488gO = (C181488gO) objArr[1];
                    Capabilities capabilities3 = (Capabilities) objArr[2];
                    return new C96N(context10, (C0X0) objArr[4], (FbUserSession) objArr[5], (InterfaceC187048r6) objArr[3], c181488gO, capabilities3, str);
                }
                break;
            case -683890754:
                if (str2.equals("com_facebook_messaging_reactions_plugins_interfaces_datahandlers_ReactionsReactorsDataHandlerInterfaceSpec")) {
                    Context context11 = (Context) objArr[0];
                    FbUserSession fbUserSession3 = (FbUserSession) objArr[1];
                    ThreadKey threadKey4 = (ThreadKey) objArr[2];
                    ThreadSummary threadSummary3 = (ThreadSummary) objArr[3];
                    Capabilities capabilities4 = (Capabilities) objArr[4];
                    C58397TCz c58397TCz = (C58397TCz) objArr[5];
                    return new TA7(context11, fbUserSession3, threadKey4, (ThreadCustomization) objArr[6], threadSummary3, c58397TCz, (InterfaceC60072U6i) objArr[10], capabilities4, (C4LH) objArr[7], str, (String) objArr[8], ((Boolean) objArr[9]).booleanValue());
                }
                break;
            case -647648605:
                if (str2.equals("com_facebook_messaging_omnipicker_plugins_interfaces_threadhostprovider_forthreadkey_OmnipickerThreadHostForThreadKeyProviderInterfaceSpec")) {
                    return new C33665FtT((Context) objArr[0], (FbUserSession) objArr[4], (ThreadKey) objArr[1], (HRH) objArr[2], (NavigationTrigger) objArr[3], str);
                }
                break;
            case -644491361:
                if (str2.equals("com_facebook_messaging_reactions_plugins_interfaces_reactionsactionsdrawer_ReactionsActionsDrawerPresenterSpec")) {
                    Context context12 = (Context) objArr[0];
                    FbUserSession fbUserSession4 = (FbUserSession) objArr[1];
                    MenuDialogParams menuDialogParams = (MenuDialogParams) objArr[2];
                    ThreadSummary threadSummary4 = (ThreadSummary) objArr[3];
                    boolean zBooleanValue4 = ((Boolean) objArr[4]).booleanValue();
                    return new TA8(context12, fbUserSession4, menuDialogParams, threadSummary4, (C205909pl) objArr[6], str, ((Number) objArr[5]).intValue(), zBooleanValue4);
                }
                break;
            case -641754843:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagelist_decorationrow_DecorationRowInterfaceSpec")) {
                    return new C178058Ys((Context) objArr[0], (FbUserSession) objArr[1], (Message) objArr[2], (Message) objArr[3], (Message) objArr[4], (C181248fy) objArr[6], (C181298g4) objArr[7], (InterfaceC22329Ajq) objArr[5], str);
                }
                break;
            default:
                return A05(str, str2, objArr, i);
        }
        throw new RuntimeException(AbstractC10760Rg.A0Z(str2, " is not a known interface name"));
    }

    public static Object A05(String str, String str2, Object[] objArr, int i) {
        switch (i) {
            case -616062855:
                if (str2.equals("com_facebook_messaging_nativepagereply_plugins_interfaces_pageaccounteventlistenerinterface_PageAccountEventListenerInterfaceSpec")) {
                    return new C110145Ef((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case -606984595:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_titleclick_TitleClickInterfaceSpec")) {
                    FbUserSession fbUserSession = (FbUserSession) objArr[0];
                    Context context = (Context) objArr[1];
                    ThreadKey threadKey = (ThreadKey) objArr[2];
                    C60U c60u = (C60U) objArr[3];
                    Capabilities capabilities = (Capabilities) objArr[4];
                    C134296Sd c134296Sd = (C134296Sd) objArr[5];
                    InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) objArr[6];
                    return new C8h2(context, (C0X0) objArr[8], fbUserSession, (AbstractC90674Kz) objArr[7], threadKey, c60u, interfaceC141096ir, c134296Sd, capabilities, str);
                }
                break;
            case -603125941:
                if (str2.equals("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_navigation_HomeDrawerFolderNavigationInterfaceSpec")) {
                    return new C33660FtO((Context) objArr[0], (FbUserSession) objArr[1], (C92394Ts) objArr[2], str);
                }
                break;
            case -600613316:
                if (str2.equals("com_facebook_messaging_mqtt_plugins_interfaces_lifecycle_MessagingMqttLifeCycleInterfaceSpec")) {
                    return new C47693Mmd((FbUserSession) objArr[0], str);
                }
                break;
            case -595926641:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_sendercontext_SenderContextDecorationInterfaceSpec")) {
                    Context context2 = (Context) objArr[0];
                    C181488gO c181488gO = (C181488gO) objArr[1];
                    return new C8b2(context2, (C0X0) objArr[3], (FbUserSession) objArr[4], (InterfaceC187048r6) objArr[2], (InterfaceC165037nE) objArr[5], c181488gO, str);
                }
                break;
            case -577314835:
                if (str2.equals("com_facebook_msys_config_plugins_interfaces_flipper_FlipperPluginInterfaceSpec")) {
                    return new C2U4((Context) objArr[0], str);
                }
                break;
            case -558848724:
                if (str2.equals("com_facebook_messaging_msys_thread_plugins_interfaces_composer_configuration_ComposerConfigurationInterfaceSpec")) {
                    FbUserSession fbUserSession2 = (FbUserSession) objArr[0];
                    return new C147836ut((Context) objArr[1], (Fragment) objArr[2], fbUserSession2, (ThreadKey) objArr[3], (C113775Vj) objArr[5], (C113775Vj) objArr[6], (ImmutableSet) objArr[4], str);
                }
                break;
            case -540373820:
                if (str2.equals("com_facebook_messaging_bubbles_plugins_interfaces_threadviewintentcreator_BubblesThreadViewIntentCreatorInterfaceSpec")) {
                    return new C33645Ft9((FbUserSession) objArr[0], (ThreadKey) objArr[1], str);
                }
                break;
            case -536323939:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_fragment_scrolllistener_FragmentScrollListenerInterfaceSpec")) {
                    return new C44711xo((Context) objArr[0], (FbUserSession) objArr[2], (AbstractC90674Kz) objArr[1], str);
                }
                break;
            case -531487070:
                if (str2.equals("com_facebook_messaging_navigation_plugins_interfaces_drawer_header_HomeDrawerHeaderInterfaceSpec")) {
                    return new C26726CiZ((Context) objArr[0], (FbUserSession) objArr[2], (C22598AoH) objArr[1], str);
                }
                break;
            case -526695554:
                if (str2.equals("com_facebook_messaging_contextbanner_plugins_interfaces_grouppromptaccessory_GroupPromptContextBannerAccessoryInterfaceSpec")) {
                    FbUserSession fbUserSession3 = (FbUserSession) objArr[0];
                    Context context3 = (Context) objArr[1];
                    Capabilities capabilities2 = (Capabilities) objArr[2];
                    ThreadKey threadKey2 = (ThreadKey) objArr[3];
                    return new C97Y(context3, (AbstractC10740Re) objArr[8], (C0X0) objArr[4], (C0X0) objArr[5], fbUserSession3, (InterfaceC187048r6) objArr[6], threadKey2, (ThreadSummary) objArr[7], capabilities2, str);
                }
                break;
            case -519822504:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_content_MessageContentInterfaceSpec")) {
                    Context context4 = (Context) objArr[0];
                    FbUserSession fbUserSession4 = (FbUserSession) objArr[1];
                    AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) objArr[2];
                    C181488gO c181488gO2 = (C181488gO) objArr[3];
                    EnumC182458iJ enumC182458iJ = (EnumC182458iJ) objArr[4];
                    Capabilities capabilities3 = (Capabilities) objArr[5];
                    InterfaceC22325Ajm interfaceC22325Ajm = (InterfaceC22325Ajm) objArr[6];
                    C6ZV c6zv = (C6ZV) objArr[7];
                    C6ZT c6zt = (C6ZT) objArr[8];
                    return new C8ZW(context4, (C0X0) objArr[10], fbUserSession4, abstractC90674Kz, (InterfaceC165037nE) objArr[9], interfaceC22325Ajm, c6zt, c181488gO2, enumC182458iJ, c6zv, capabilities3, str);
                }
                break;
            case -513354211:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_fragment_pulltorefreshlistener_FragmentPullToRefreshListenerInterfaceSpec")) {
                    return new C3GA((Context) objArr[1], (FbUserSession) objArr[0], (AbstractC90674Kz) objArr[2], str);
                }
                break;
            case -499487285:
                if (str2.equals("com_facebook_messaging_userstatus_plugins_interfaces_changelistener_ChangeViewerStatusListenerInterfaceSpec")) {
                    return new C33687Ftp((FbUserSession) objArr[0], str);
                }
                break;
            case -478304578:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_colorscheme_ThreadViewColorSchemeInterfaceSpec")) {
                    FbUserSession fbUserSession5 = (FbUserSession) objArr[0];
                    return new C181208fs((Context) objArr[1], fbUserSession5, (ThreadKey) objArr[2], (ThreadViewSurfaceOptions) objArr[5], (CompositeThreadThemeInfo) objArr[3], (ThreadThemePayloadMap) objArr[4], str);
                }
                break;
            case -434919598:
                if (str2.equals("com_facebook_messaging_badges_plugins_interfaces_orbitbadgeoverlay_OrbitBadgeOverlayInterfaceSpec")) {
                    return new C22784Arb((FbUserSession) objArr[0], (U9Q) objArr[2], (MigColorScheme) objArr[1], str, ((Number) objArr[3]).intValue(), ((Number) objArr[4]).intValue(), ((Number) objArr[5]).intValue());
                }
                break;
            case -405563885:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_subtitlecomponent_TitleBarSubtitleComponentSpec")) {
                    Context context5 = (Context) objArr[0];
                    UserKey userKey = (UserKey) objArr[1];
                    User user = (User) objArr[2];
                    Capabilities capabilities4 = (Capabilities) objArr[3];
                    return new C179748cd(context5, (FbUserSession) objArr[6], (AbstractC90674Kz) objArr[7], (ThreadSummary) objArr[4], user, userKey, capabilities4, (C33901cz) objArr[5], str);
                }
                break;
            case -403918923:
                if (str2.equals("com_facebook_mig_profileimage_plugins_interfaces_badge_BadgeInterfaceSpec")) {
                    return new C5GN((FbUserSession) objArr[0], str);
                }
                break;
            case -383224739:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_sectionfooter_SectionFooterInterfaceSpec")) {
                    return new C33680Fti((Context) objArr[1], (FbUserSession) objArr[0], (ThreadKey) objArr[2], (ThreadSummary) objArr[3], str);
                }
                break;
            case -375570017:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_secondarysurface_SecondarySurfaceInterfaceSpec")) {
                    FbUserSession fbUserSession6 = (FbUserSession) objArr[0];
                    Context context6 = (Context) objArr[1];
                    ThreadKey threadKey3 = (ThreadKey) objArr[2];
                    UserKey userKey2 = (UserKey) objArr[3];
                    boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
                    return new TAC(context6, fbUserSession6, threadKey3, (ThreadSummary) objArr[10], (InterfaceC30151EAl) objArr[5], (InterfaceC30126E9m) objArr[6], (HPU) objArr[7], (InterfaceC30127E9n) objArr[8], userKey2, (Capabilities) objArr[11], str, (String) objArr[9], ((Number) objArr[12]).longValue(), zBooleanValue);
                }
                break;
            case -353479311:
                if (str2.equals("com_facebook_orca_notify_plugins_interfaces_handler_MessagingNotificationHandlerInterfaceSpec")) {
                    return new C7XN((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -353153624:
                if (str2.equals("com_facebook_messaging_aibot_plugins_interfaces_common_intf_AiBotResourceProviderPluginSpec")) {
                    return new C30425EMo(str);
                }
                break;
            case -325777136:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_joiningbottomsheetsubtitle_ChannelJoiningBottomSheetSubtitleInterfaceSpec")) {
                    return new C26714CiN((Context) objArr[0], (ThreadSummary) objArr[1], str, (List) objArr[2]);
                }
                break;
            case -302718742:
                if (str2.equals("com_facebook_messaging_msys_thread_admin_plugins_interfaces_openactiongetter_OpenActionInterfaceSpec")) {
                    return new C7XK((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -298852291:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_attachments_MessageAttachmentInterfaceSpec")) {
                    Context context7 = (Context) objArr[0];
                    EnumC182458iJ enumC182458iJ2 = (EnumC182458iJ) objArr[1];
                    C181488gO c181488gO3 = (C181488gO) objArr[2];
                    Capabilities capabilities5 = (Capabilities) objArr[3];
                    C0X0 c0x0 = (C0X0) objArr[4];
                    C1GB c1gb = (C1GB) objArr[5];
                    C6T5 c6t5 = (C6T5) objArr[6];
                    C4H5 c4h5 = (C4H5) objArr[7];
                    InterfaceC22326Ajn interfaceC22326Ajn = (InterfaceC22326Ajn) objArr[8];
                    InterfaceC22325Ajm interfaceC22325Ajm2 = (InterfaceC22325Ajm) objArr[9];
                    C178178Zh c178178Zh = (C178178Zh) objArr[10];
                    InterfaceC21980Add interfaceC21980Add = (InterfaceC21980Add) objArr[11];
                    InterfaceC22117Afz interfaceC22117Afz = (InterfaceC22117Afz) objArr[12];
                    return new C178188Zi(context7, c0x0, (FbUserSession) objArr[16], c1gb, interfaceC21980Add, c178178Zh, c6t5, (InterfaceC21984Adh) objArr[13], (InterfaceC21985Adi) objArr[14], (InterfaceC22115Afx) objArr[15], interfaceC22326Ajn, interfaceC22325Ajm2, interfaceC22117Afz, c181488gO3, enumC182458iJ2, capabilities5, c4h5, str);
                }
                break;
            case -296266868:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_titlebar_TitleBarItemInterfaceSpec")) {
                    return new C33682Ftk((Context) objArr[0], (FbUserSession) objArr[1], (ThreadKey) objArr[2], (ThreadSummary) objArr[3], (HRZ) objArr[5], (User) objArr[4], (Capabilities) objArr[6], str);
                }
                break;
            case -287891605:
                if (str2.equals("com_facebook_messaging_navigation_home_tabs_plugins_interfaces_tabtoolbartitleshortcut_TabToolbarTitleShortcutHandlerInterfaceSpec")) {
                    return new C47697Mmh((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case -245853044:
                if (str2.equals("com_facebook_messaging_inbox_plugins_interfaces_itemsupplier_ItemSupplierInterfaceSpec")) {
                    return new C35661gM((Context) objArr[0], (FbUserSession) objArr[1], (AbstractC90674Kz) objArr[2], (C35611gH) objArr[3], (C35641gK) objArr[4], str);
                }
                break;
            case -221550900:
                if (str2.equals("com_facebook_messaging_wellbeing_selfremediation_block_plugins_interfaces_blockmemberlistdata_BlockGroupMembersDataProviderInterfaceSpec")) {
                    Context context8 = (Context) objArr[0];
                    ThreadKey threadKey4 = (ThreadKey) objArr[1];
                    C34138G8p c34138G8p = (C34138G8p) objArr[2];
                    C34149G9k c34149G9k = (C34149G9k) objArr[3];
                    return new C33690Fts(context8, (FbUserSession) objArr[6], threadKey4, (FNA) objArr[4], c34138G8p, c34149G9k, (EnumC0183xc6a3c454) objArr[5], str);
                }
                break;
            case -216590549:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_buttons_TitleBarButtonsSpec")) {
                    Context context9 = (Context) objArr[0];
                    FbUserSession fbUserSession7 = (FbUserSession) objArr[1];
                    ThreadKey threadKey5 = (ThreadKey) objArr[2];
                    C60U c60u2 = (C60U) objArr[3];
                    C0X0 c0x02 = (C0X0) objArr[4];
                    Capabilities capabilities6 = (Capabilities) objArr[5];
                    NavigationTrigger navigationTrigger = (NavigationTrigger) objArr[6];
                    ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) objArr[7];
                    C134296Sd c134296Sd2 = (C134296Sd) objArr[8];
                    return new C181848h9(context9, c0x02, fbUserSession7, threadKey5, navigationTrigger, c60u2, (InterfaceC141096ir) objArr[9], threadViewColorScheme, (InterfaceC36401HRb) objArr[11], c134296Sd2, capabilities6, str, (String) objArr[10]);
                }
                break;
            case -209233745:
                if (str2.equals("com_facebook_messaging_rtc_incall_plugins_interfaces_notification_content_NotificationContentPluginInterfaceSpec")) {
                    return new C205259oZ((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -207429224:
                if (str2.equals("com_facebook_messaging_navigation_home_drawer_plugins_interfaces_drawerfoldermetadataprovider_DrawerFolderMetadataProviderInterfaceSpec")) {
                    return new C26725CiY((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -175344165:
                if (str2.equals("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_networkblocked_NetworkBlockedHandlerInterfaceSpec")) {
                    return new C3GE((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            case -170281663:
                if (str2.equals("com_facebook_messaging_settings_plugins_interfaces_mesettings_settingsitem_MeSettingsItemInterfaceSpec")) {
                    Context context10 = (Context) objArr[0];
                    InterfaceC36308HNj interfaceC36308HNj = (InterfaceC36308HNj) objArr[1];
                    C0X0 c0x03 = (C0X0) objArr[2];
                    InterfaceC875145m interfaceC875145m = (InterfaceC875145m) objArr[3];
                    return new C33672Fta(context10, c0x03, (LifecycleOwner) objArr[5], (FbUserSession) objArr[4], interfaceC875145m, interfaceC36308HNj, str);
                }
                break;
            case -162001853:
                if (str2.equals("com_facebook_presence_plugins_interfaces_msysportal_UnifiedPresenceMsysPortalMailboxInterfaceSpec")) {
                    return new C47705Mmp((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -141908774:
                if (str2.equals("com_facebook_presence_plugins_interfaces_colorfilter_ColorFilterInterfaceSpec")) {
                    return new C96894gJ((Context) objArr[1], (FbUserSession) objArr[0], str);
                }
                break;
            default:
                return A01(str, str2, objArr, i);
        }
        throw new RuntimeException(AbstractC10760Rg.A0Z(str2, " is not a known interface name"));
    }

    public static Object A06(String str, String str2, Object[] objArr, int i) {
        switch (i) {
            case -1588504750:
                if (str2.equals("com_facebook_messaging_composer_plugins_interfaces_expression_ComposerExpressionInterfaceSpec")) {
                    FbUserSession fbUserSession = (FbUserSession) objArr[0];
                    Context context = (Context) objArr[1];
                    Capabilities capabilities = (Capabilities) objArr[2];
                    EBB ebb = (EBB) objArr[3];
                    return new C205239oX(context, fbUserSession, (AbstractC90674Kz) objArr[6], (InterfaceC161447h8) objArr[4], (InterfaceC161457h9) objArr[5], ebb, capabilities, str);
                }
                break;
            case -1581665227:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_titlebar_tooltip_TitleTooltipInterfaceSpec")) {
                    return new C182038hS((Context) objArr[0], (C60U) objArr[2], str, ((Boolean) objArr[1]).booleanValue());
                }
                break;
            case -1573476538:
                if (str2.equals("com_facebook_messaging_inboxfolders_plugins_interfaces_interstitials_FolderInterstitialInterfaceSpec")) {
                    return new C22942AuE((Context) objArr[0], (C0X0) objArr[1], (LifecycleOwner) objArr[3], (FbUserSession) objArr[2], (C3GX) objArr[4], (ParcelableSecondaryData) objArr[5], str);
                }
                break;
            case -1543663458:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_topbottom_TopBottomMessageDecorationInterfaceSpec")) {
                    Context context2 = (Context) objArr[0];
                    C181488gO c181488gO = (C181488gO) objArr[1];
                    EnumC182458iJ enumC182458iJ = (EnumC182458iJ) objArr[2];
                    InterfaceC187048r6 interfaceC187048r6 = (InterfaceC187048r6) objArr[3];
                    C0X0 c0x0 = (C0X0) objArr[4];
                    AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) objArr[5];
                    C178368a2 c178368a2 = (C178368a2) objArr[6];
                    Capabilities capabilities2 = (Capabilities) objArr[7];
                    C134776Tz c134776Tz = (C134776Tz) objArr[8];
                    InterfaceC165037nE interfaceC165037nE = (InterfaceC165037nE) objArr[9];
                    InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) objArr[10];
                    boolean zBooleanValue = ((Boolean) objArr[12]).booleanValue();
                    return new C178978bA(context2, c0x0, (FbUserSession) objArr[14], abstractC90674Kz, interfaceC187048r6, interfaceC141096ir, c134776Tz, interfaceC165037nE, (InterfaceC22117Afz) objArr[13], c178368a2, c181488gO, enumC182458iJ, capabilities2, str, zBooleanValue);
                }
                break;
            case -1526561688:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_data_secondarytransform_SecondaryDataTransformInterfaceSpec")) {
                    return new C180618eV((Context) objArr[1], (FbUserSession) objArr[0], (ThreadKey) objArr[2], (ThreadViewSurfaceOptions) objArr[3], str);
                }
                break;
            case -1511956730:
                if (str2.equals("com_facebook_messaging_msys_thread_reactions_reactors_plugins_interfaces_senderfactory_ReactionsSenderFactoryInterfaceSpec")) {
                    Context context3 = (Context) objArr[0];
                    ThreadKey threadKey = (ThreadKey) objArr[1];
                    return new JKS(context3, (FbUserSession) objArr[2], threadKey, (InterfaceC875945w) objArr[4], (HeterogeneousMap) objArr[3], str);
                }
                break;
            case -1489303739:
                if (str2.equals("com_facebook_messaging_capability_plugins_interfaces_accountcapabilitycomputation_AccountCapabilityComputationSpec")) {
                    return new C34451dy((C34441dx) objArr[0], str);
                }
                break;
            case -1486887484:
                if (str2.equals("com_facebook_messaging_capability_thread_plugins_interfaces_threadcapabilitycomputation_ThreadCapabilityComputationSpec")) {
                    return new T9w((Context) objArr[0], (FbUserSession) objArr[3], (ThreadSummary) objArr[1], (User) objArr[4], (C34441dx) objArr[2], (C33901cz) objArr[5], str);
                }
                break;
            case -1472271365:
                if (str2.equals("com_facebook_messaging_notify_wantratesurvey_plugins_interfaces_contentprovider_NotificationContentProviderInterfaceSpec")) {
                    return new C47699Mmj((Notification) objArr[2], (FbUserSession) objArr[0], (MessagingNotification) objArr[1], str);
                }
                break;
            case -1469393592:
                if (str2.equals("com_facebook_auth_login_plugins_interfaces_accountmanager_AccountManagerUtilSpec")) {
                    return new C47684MmU((Context) objArr[0], str);
                }
                break;
            case -1452807894:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_pill_MessagePillDecorationInterfaceSpec")) {
                    Context context4 = (Context) objArr[0];
                    FbUserSession fbUserSession2 = (FbUserSession) objArr[1];
                    C181488gO c181488gO2 = (C181488gO) objArr[2];
                    InterfaceC187048r6 interfaceC187048r62 = (InterfaceC187048r6) objArr[3];
                    return new C178768an(context4, (C0X0) objArr[4], fbUserSession2, (AbstractC90674Kz) objArr[7], interfaceC187048r62, (InterfaceC165037nE) objArr[5], (InterfaceC21989Adm) objArr[6], c181488gO2, (Capabilities) objArr[8], str);
                }
                break;
            case -1428887831:
                if (str2.equals("com_facebook_messaging_navigation_plugins_interfaces_threadviewlauncher_ThreadViewLauncherSpec")) {
                    return new C41221rB((FbUserSession) objArr[0], (InterfaceC875145m) objArr[1], str);
                }
                break;
            case -1424107456:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_threadtimestamp_ThreadTimestampInterfaceSpec")) {
                    return new C2V9((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -1411323231:
                if (str2.equals("com_facebook_messaging_notify_replyreminder_plugins_interfaces_replyreminderprocessor_MessengerE2EEMessageReminderProcessorInterfaceSpec")) {
                    return new C33661FtP((FbUserSession) objArr[0], str);
                }
                break;
            case -1401834497:
                if (str2.equals("com_facebook_presence_plugins_interfaces_perflogging_PresencePerfLoggingInterfaceSpec")) {
                    return new C1YH((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -1382361207:
                if (str2.equals("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_foldersection_HomeDrawerFolderSectionInterfaceSpec")) {
                    return new C33659FtN((Context) objArr[0], (FbUserSession) objArr[2], (CKX) objArr[3], (C22598AoH) objArr[1], str);
                }
                break;
            case -1370745663:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagerowsupplier_MessageRowSupplierInterfaceSpec")) {
                    return new C8YS((Context) objArr[0], (FbUserSession) objArr[3], (Message) objArr[1], (C181248fy) objArr[2], str);
                }
                break;
            case -1362026575:
                if (str2.equals("com_facebook_messaging_neue_plugins_interfaces_inboxtabemptyview_InboxTabEmptyViewInterfaceSpec")) {
                    FbUserSession fbUserSession3 = (FbUserSession) objArr[0];
                    return new C58532jo((Context) objArr[1], fbUserSession3, (C4DF) objArr[3], (MigColorScheme) objArr[2], str);
                }
                break;
            case -1358098343:
                if (str2.equals("com_facebook_messaging_omnipicker_plugins_interfaces_secondaryomnipickercomponent_SecondaryOmnipickerComponentInterfaceSpec")) {
                    Context context5 = (Context) objArr[0];
                    C33723FuY c33723FuY = (C33723FuY) objArr[1];
                    String str3 = (String) objArr[2];
                    String str4 = (String) objArr[3];
                    String str5 = (String) objArr[4];
                    String str6 = (String) objArr[5];
                    MigColorScheme migColorScheme = (MigColorScheme) objArr[6];
                    C41681s6 c41681s6 = (C41681s6) objArr[7];
                    CLR clr = (CLR) objArr[8];
                    ThreadSummary threadSummary = (ThreadSummary) objArr[9];
                    ThreadKey threadKey2 = (ThreadKey) objArr[10];
                    return new C33662FtQ(context5, (C0X0) objArr[11], (FbUserSession) objArr[12], c41681s6, clr, c33723FuY, threadKey2, threadSummary, migColorScheme, (ParcelableSecondaryData) objArr[14], (ImmutableList) objArr[13], str, str3, str4, str5, str6, (String) objArr[15], ((Number) objArr[16]).intValue());
                }
                break;
            case -1347983590:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_threadmetadataprovider_ThreadMetadataProviderInterfaceSpec")) {
                    return new C2UL((Context) objArr[0], (FbUserSession) objArr[1], (EnumC35341fo) objArr[2], str);
                }
                break;
            case -1327684998:
                if (str2.equals("com_facebook_messaging_accountlogin_plugins_interfaces_interactions_AccountLoginExitSpec")) {
                    return new C47685MmV(str);
                }
                break;
            case -1315126452:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_messagelist_inlinevideoplayer_logging_ThreadInlineVideoPlayerLoggingInterfaceSpec")) {
                    return new JKT((FbUserSession) objArr[0], (ThreadKey) objArr[1], str, (String) objArr[2], (String) objArr[3]);
                }
                break;
            case -1302989331:
                if (str2.equals("com_facebook_msys_config_plugins_interfaces_mpl_TTRCPluginInterfaceSpec")) {
                    return new C3GF(str);
                }
                break;
            case -1297235560:
                if (str2.equals("com_facebook_messaging_threadsettings_threadactionhelpers_plugins_interfaces_contactrowmenuitem_MessengerContactRowMenuItemInterfaceSpec")) {
                    return new C33683Ftl((Context) objArr[1], (FbUserSession) objArr[0], (ThreadSummary) objArr[2], (User) objArr[3], str);
                }
                break;
            case -1295159214:
                if (str2.equals("com_facebook_messaging_threadview_plugins_interfaces_surfaceoptions_ThreadViewSurfaceOptionsInterfaceSpec")) {
                    return new C33686Fto((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -1294995339:
                if (str2.equals("com_facebook_messaging_aibot_plugins_interfaces_intf_AiBotPluginSpec")) {
                    return new C30196ECo((FbUserSession) objArr[0], str);
                }
                break;
            case -1281622135:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_row_RowInterfaceSpec")) {
                    Context context6 = (Context) objArr[0];
                    FbUserSession fbUserSession4 = (FbUserSession) objArr[1];
                    ThreadKey threadKey3 = (ThreadKey) objArr[2];
                    Capabilities capabilities3 = (Capabilities) objArr[3];
                    ThreadSummary threadSummary2 = (ThreadSummary) objArr[4];
                    C33901cz c33901cz = (C33901cz) objArr[5];
                    C31759Es8 c31759Es8 = (C31759Es8) objArr[6];
                    C0X0 c0x02 = (C0X0) objArr[7];
                    User user = (User) objArr[8];
                    ImmutableList immutableList = (ImmutableList) objArr[9];
                    HPU hpu = (HPU) objArr[10];
                    return new C47701Mml(context6, c0x02, fbUserSession4, threadKey3, threadSummary2, (HRZ) objArr[13], (InterfaceC30126E9m) objArr[11], hpu, (InterfaceC30127E9n) objArr[12], (MigColorScheme) objArr[14], user, capabilities3, c33901cz, c31759Es8, immutableList, str, (String) objArr[15]);
                }
                break;
            case -1258715768:
                if (str2.equals("com_facebook_messaging_capability_plugins_interfaces_accountcapabilities_AccountCapabilityStoreSpec")) {
                    return new C34361dp((Context) objArr[1], (FbUserSession) objArr[0], str, ((Number) objArr[2]).longValue());
                }
                break;
            case -1254602222:
                if (str2.equals("com_facebook_messaging_threadlist_plugins_interfaces_calltoaction_ThreadListCallToActionInterfaceSpec")) {
                    return new C2ZM((Context) objArr[0], (C0X0) objArr[3], (FbUserSession) objArr[1], (InterfaceC88804Cb) objArr[4], (C29B) objArr[2], str);
                }
                break;
            case -1242897594:
                if (str2.equals("com_facebook_messaging_groups_plugins_interfaces_memberlistemptystateconfig_MemberListEmptyStateConfigInterfaceSpec")) {
                    return new C26719CiS((FbUserSession) objArr[0], (C41681s6) objArr[1], (InterfaceC30040E6d) objArr[3], (MigColorScheme) objArr[2], (ParcelableSecondaryData) objArr[4], str);
                }
                break;
            case -1201603118:
                if (str2.equals("com_facebook_messaging_graph_plugins_interfaces_contactinfomenuitem_ContactInfoMenuItemInterfaceSpec")) {
                    Context context7 = (Context) objArr[0];
                    User user2 = (User) objArr[1];
                    C0X0 c0x03 = (C0X0) objArr[2];
                    int iIntValue = ((Number) objArr[3]).intValue();
                    String str7 = (String) objArr[4];
                    FbUserSession fbUserSession5 = (FbUserSession) objArr[5];
                    C33758FvC c33758FvC = (C33758FvC) objArr[6];
                    C2w4 c2w4 = (C2w4) objArr[7];
                    GBI gbi = (GBI) objArr[9];
                    Note note = (Note) objArr[10];
                    return new C33648FtC(context7, c0x03, c2w4, fbUserSession5, c33758FvC, (C48U) objArr[12], (MontageBucketPreview) objArr[11], gbi, note, user2, str, str7, iIntValue, ((Boolean) objArr[13]).booleanValue());
                }
                break;
            case -1189398699:
                if (str2.equals("com_facebook_messaging_threadview_messagelist_binders_plugins_interfaces_messagecomponentbinder_MessageBinderProviderInterfaceSpec")) {
                    return new C6TA((Context) objArr[0], (AbstractC90674Kz) objArr[1], (C6T8) objArr[2], str);
                }
                break;
            case -1171064329:
                if (str2.equals("com_facebook_messaging_wearable_plugins_interfaces_warp_WarpMessengerPluginInterfaceSpec")) {
                    return new C205299od((Context) objArr[0], (FbUserSession) objArr[1], str);
                }
                break;
            case -1169645868:
                if (str2.equals("com_facebook_messaging_communitymessaging_plugins_interfaces_channelimageediting_ChannelImageProviderInterfaceSpec")) {
                    FbUserSession fbUserSession6 = (FbUserSession) objArr[0];
                    Context context8 = (Context) objArr[1];
                    boolean zBooleanValue2 = ((Boolean) objArr[2]).booleanValue();
                    return new C58324T9x(context8, fbUserSession6, (CJM) objArr[4], (ThreadSummary) objArr[3], str, zBooleanValue2);
                }
                break;
            case -1169221572:
                if (str2.equals("com_facebook_messaging_settings_plugins_interfaces_mesettings_profilesubheading_MeSettingsProfileSubheadingInterfaceSpec")) {
                    Context context9 = (Context) objArr[0];
                    FbUserSession fbUserSession7 = (FbUserSession) objArr[1];
                    InterfaceC36308HNj interfaceC36308HNj = (InterfaceC36308HNj) objArr[2];
                    return new C33671FtZ(context9, (C0X0) objArr[4], fbUserSession7, (InterfaceC875145m) objArr[3], interfaceC36308HNj, str);
                }
                break;
            case -1141845144:
                if (str2.equals("com_facebook_messaging_threadsettings_plugins_interfaces_rowclick_XappRowClickHandlerInterfaceSpec")) {
                    Context context10 = (Context) objArr[0];
                    ThreadKey threadKey4 = (ThreadKey) objArr[1];
                    C0X0 c0x04 = (C0X0) objArr[2];
                    HPU hpu2 = (HPU) objArr[3];
                    return new C33679Fth(context10, c0x04, (FbUserSession) objArr[6], threadKey4, (InterfaceC30126E9m) objArr[4], hpu2, (InterfaceC30127E9n) objArr[5], str);
                }
                break;
            default:
                return A04(str, str2, objArr, i);
        }
        throw new RuntimeException(AbstractC10760Rg.A0Z(str2, " is not a known interface name"));
    }
}
