package p000X;

import android.content.Context;
import android.util.LruCache;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.fbavatar.sticker.repository.messaging.artifacto.AvatarStickerArtifactoMediator;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob;
import com.facebook.fxwaffleholdoutgating.startup.FXFBWaffleHoldoutGatingAppJob;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotEnhancedCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.services.AiBotImmersivePreviewFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.insights.ugcinsightsfragment.AiBotInsightsService;
import com.facebook.messaging.aibot.botpicker.ugcbot.remix.service.AiBotRemixService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;
import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import com.facebook.messaging.aibot.memory.graphql.ManageAiMemoryService;
import com.facebook.messaging.aibot.rpg.ScenesRPGInfoLoader;
import com.facebook.messaging.aibot.voice.viewcreator.setting.AiVoiceSettingFetchAndMutateService;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.avatar.avatardetail.repository.PoseRepository;
import com.facebook.messaging.avatar.avatardetail.usecases.CreateAvatarDetailsImageHelper;
import com.facebook.messaging.avatar.avatardetail.usecases.FetchUserAvatarDetail;
import com.facebook.messaging.avatar.avatardetail.usecases.SendAvatarDetailMessage;
import com.facebook.messaging.avatar.stickersuggestions.datasource.IntentStickerFetcher;
import com.facebook.messaging.avatar.stickersuggestions.datasource.TheOneStickerFetcher;
import com.facebook.messaging.avatar.stickersuggestions.repository.StickerSuggestionsRepository;
import com.facebook.messaging.bubbles.intent.BubblesAppNotificationSettingsIntentHandler;
import com.facebook.messaging.bubbles.intent.SamsungFloatingNotificationsSettingsIntentHandler;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.communitymessaging.intent.CommunityChannelIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunityCreationIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunityPinnedMessagesIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunitySubThreadIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunitySuggestChatIntentHandler;
import com.facebook.messaging.communitymessaging.intent.CommunityTabIntentHandler;
import com.facebook.messaging.contacts.cache.ContactsServiceListener;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.encryptedbackups.autobackup.restore.AutoBackupRestoreManager;
import com.facebook.messaging.encryptedbackups.autobackup.setup.AutoBackupSetupManager;
import com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellPinHardBlockSetupFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.EotrPinCodeSetupFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmDeleteAndResetPinFragment;
import com.facebook.messaging.encryptedbackups.intenthandler.EncryptedBackupDeeplinkIntentHandler;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationAskQRCodeFragment;
import com.facebook.messaging.encryptedbackups.networkverification.fragment.NetworkVerificationScanFriendCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenResetBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbEvergreenRestoreNuxFragment;
import com.facebook.messaging.encryptedbackups.nux.evergreenrestore.fragment.EbResetBackupAndCreatePinFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbHardNuxSetupBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNoticeSetupBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbPinSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.AutoEbSecondNoticeSetupBackupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbGDriveLeakageHardNuxSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbInvalidPinResetInterstitialFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNewUserOnboardingOptOutSettingFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbNuxPinSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxMoreOptionFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupNuxRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupOptOutFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbTransientAutoRestoreFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsGDriveSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsPinCreationFailureEbResetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveHardNuxSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveIntroFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.NuxLoadingFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.passkey.appjob.EbPasskeyAutoLinkJob;
import com.facebook.messaging.encryptedbackups.passkey.p046ui.setup.EbPasskeySetupFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbPinCodeFreshlyCreatedRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreOptionsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinDisabledFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinResetYourPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinTryAgainFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtherStepsToRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsResetYourRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadBackupResetFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadNoBackupsFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadResetBackupUsingPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.HighFrictionRestoreIntroFragment;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.familycenter.screentime.tracker.MessengerSupervisionScreenTimeTracker;
import com.facebook.messaging.familycenter.supervision.appjob.SupervisionEdgeAppJob;
import com.facebook.messaging.games.emojipong.emojipongappjob.EmojiPongLoadAvatarJob;
import com.facebook.messaging.highlightstab.logging.HTSessionManager;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.loader.HTMomentCardMetadataManager;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.inbox.jewel.data.datasource.JewelClientNotificationDataSource;
import com.facebook.messaging.inbox.jewel.data.datasource.JewelServerNotificationDataSource;
import com.facebook.messaging.marketplace.unread.badgecontroller.MarketplaceBadgeController;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.messaging.memories.intent.MemoriesConsentIntentHandler;
import com.facebook.messaging.memories.intent.MemoriesSettingsIntentHandler;
import com.facebook.messaging.memories.intent.MemoriesViewerIntentHandler;
import com.facebook.messaging.mentions.xma.data.datasource.ReshareStoryDetailsDataSourceImpl;
import com.facebook.messaging.mentions.xma.data.repository.ReshareStoryDetailsRepositoryImpl;
import com.facebook.messaging.messageexpiration.appjob.FBMMessageExpirationNUXToggleStateSync;
import com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModGenerateImageService;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import com.facebook.messaging.montage.data.creation.datasource.MessengerStoryCreationDataSourceImpl;
import com.facebook.messaging.montage.data.music.repository.MessengerMusicListDataRepositoryImpl;
import com.facebook.messaging.montage.domain.creation.MessengerStoryCreationUseCase;
import com.facebook.messaging.montage.viewer.MontageViewerIntenHandler;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.msys.thread.aibot.immersivethread.colorscheme.UgcImmersiveColorScheme;
import com.facebook.messaging.msys.thread.composer.discover.MessengerMetaAiPromptGalleryDeeplinkHandler;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;
import com.facebook.messaging.muteng.engine.logger.MutationEngineLoggerImpl;
import com.facebook.messaging.notify.backgroundaccount.graphql.BackgroundAccountNotifNuxQueryHelper;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapAudienceDataSourceImpl;
import com.facebook.messaging.quicksnap.data.datasource.MsgrQuicksnapCreationDataSource;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapAudienceRepositoryImpl;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapBucketMapper;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapCreationRepositoryImpl;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapThreadkeyRepositoryImpl;
import com.facebook.messaging.search.repository.local.contacts.ContactsMailboxFetcher;
import com.facebook.messaging.search.repository.local.threads.ThreadsMailboxFetcher;
import com.facebook.messaging.sounds.audiosystemstream.MessengerStreamVolCacheJob;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.plugins.floatingpill.aiactionsuggestions.AiActionSuggestionsManager;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.upsell.AddPhoneNumberNuxIntentHandler;
import com.facebook.messenger.notification.engine.MSGNotificationEngineContext;
import com.facebook.messenger.notification.engine.NotificationEngineValueProviderGetterCompletionCallback;
import com.facebook.messenger.notification.engine.NotificationEngineValueProviderSetterCompletionCallback;
import com.facebook.messenger.notification.engine.NotificationEngineValueType;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.odinusecases.metaai.intentclassifier.m4a.M4AIntentClassifierMLAppJob;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.oxygen.preloads.integration.install.fb4a.silverstone.viewmodel.SilverstoneSocialProofRepository;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.loader.AiNotesLoader;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.msys.customaudience.MsysNotesCustomAudienceFetcher;
import com.facebook.presence.note.msys.customaudience.MsysNotesCustomAudienceMutator;
import com.facebook.presence.note.music.lyrics.LyricSuggestionsFetcher;
import com.facebook.presence.note.music.musicpicker.fetcher.MusicListGraphQLOptimalFetcher;
import com.facebook.presence.note.mutator.NotePromptMutator;
import com.facebook.presence.note.p096ui.consumption.reactions.ReactionsUtils;
import com.facebook.presence.note.p096ui.consumption.suggestedreplies.NoteSuggestedRepliesFetcher;
import com.facebook.presence.note.p096ui.creation.NotesCreationIntentHandler;
import com.facebook.presence.note.p096ui.creation.inspiration.NoteCreationInspirationFetcher;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.facebook.presence.note.presentation.fetch.NoteEasterEggCreationTriggerFetcher;
import com.facebook.presence.note.settings.util.NotesCustomAudienceParser;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.e2ee.genericimpl.store.EncryptedSharedPreferencesFactory;
import com.facebook.push.constants.PushProperty;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.quickpromotion.bottomsheet.QPBottomSheet;
import com.facebook.rtc.screenshare.casttofriends.StartCastCallUseCase;
import com.facebook.security.detectkitv2.m4a.DetectController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.timeline.componenthelper.TimelineUriMapHelper;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.traffic.ttrc.C0265MC;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.wearable.common.comms.hera.shared.permissions.PermissionsManager;
import com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.datasource.MusicSongDetailsDataSourceImpl;
import com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.text.Collator;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aka, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22374Aka {
    public static Object A00(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 701:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                ScenesRPGInfoLoader scenesRPGInfoLoader = new ScenesRPGInfoLoader();
                scenesRPGInfoLoader.A00 = fbUserSessionA0A;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return scenesRPGInfoLoader;
            case 702:
                return new NotesCustomAudienceParser();
            case 703:
                return new AvatarArtifactMsys((FbUserSession) obj);
            case 704:
                return BPF.A00(obj);
            case 705:
                return new CreateAvatarDetailsImageHelper();
            case 706:
                return new FetchUserAvatarDetail();
            case 707:
                return new SendAvatarDetailMessage();
            case 708:
                return new C26284Cat();
            case 709:
                return new C27682Czr();
            case 710:
                return new C22655ApH();
            case 711:
                return new C22625Aon();
            case 712:
                return new C27655CzQ();
            case 713:
                return new AvatarArtifactRepository((FbUserSession) obj);
            case 714:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                CS3 cs3 = new CS3();
                cs3.A00 = fbUserSessionA0A2;
                cs3.A01 = AbstractC29061Hl.A02(fbUserSessionA0A2, 82624);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cs3;
            case 715:
                return new C26236CZt();
            case 716:
                return AbstractC154257Im.A00(obj);
            case 717:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass473, 1);
                C124485tY c124485tY = new C124485tY();
                c124485tY.A00 = AbstractC29061Hl.A02(anonymousClass473, 82636);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c124485tY;
            case 718:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                C5t2 c5t2 = new C5t2();
                c5t2.A00 = AbstractC29061Hl.A02(anonymousClass473A0V, 82637);
                c5t2.A01 = new AtomicReference();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5t2;
            case 719:
                return new C22627Aop((FbUserSession) obj);
            case 720:
                return new CBG(AbstractC22362AkN.A0l(obj));
            case 721:
                return new AiBotInsightsService();
            case 722:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                CS9 cs9 = new CS9();
                cs9.A00 = fbUserSessionA0A3;
                cs9.A01 = (AiBotInsightsService) AbstractC272018e.A05(82641);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cs9;
            case 723:
                return new C26258CaT();
            case 724:
                return new C27851D9w();
            case 725:
                return new C27626Cys();
            case 726:
                return new C26280Cap();
            case 727:
                return new C27099Coq();
            case 728:
                return new C26754Cj1();
            case 729:
                return new C26283Cas();
            case 730:
                return new C27683Czs();
            case 731:
                return new C26606CgV();
            case 732:
                return new C26605CgU();
            case 733:
                return new C26603CgS();
            case 734:
                return new C26604CgT();
            case 735:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                CUN cun = new CUN();
                cun.A00 = fbUserSessionA0A4;
                cun.A01 = C273318u.A00(82651);
                cun.A02 = AbstractC29061Hl.A02(fbUserSessionA0A4, 16585);
                cun.A03 = C22462Am2.A07(C0RG.A0C, cun, 21);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cun;
            case 736:
                return new C122915qV();
            case 737:
                return new Cn8();
            case 738:
                return new C143036mS(AbstractC93764aE.A0D(c45u));
            case 739:
                return new C27385Cu3();
            case 740:
                return new C27145Cpc();
            case 741:
                return new C27146Cpd();
            case 742:
                return new C26454Cdl();
            case 743:
                return new C27457CvR();
            case 744:
                return new C26267Cac();
            case 745:
                return new UgcAiBotPickerFetchSectionService();
            case 746:
                return new UgcAiBotPickerFetchService();
            case 747:
                return new UgcAiBotSearchService();
            case 748:
                return new M4AIntentClassifierMLAppJob();
            case 749:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                C26152CUh c26152CUh = new C26152CUh();
                c26152CUh.A00 = fbUserSessionA0A5;
                c26152CUh.A02 = AbstractC165607oQ.A0J();
                c26152CUh.A01 = C273318u.A00(67996);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26152CUh;
            case 750:
                return new C27819D5u();
            case 751:
                return new C27363CtS();
            case 752:
                return new C26926Clp();
            case 753:
                return new C27354CtI();
            case 754:
                return AbstractC154307Ir.A00(obj);
            case 755:
                return new C42261tN((Context) obj);
            case 756:
                return new C45421zA();
            case 757:
                AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                CXW cxw = new CXW();
                cxw.A01 = AbstractC29061Hl.A02(anonymousClass473A0V2, 82655);
                cxw.A04 = AnonymousClass016.A01(new C22462Am2(anonymousClass473A0V2, 15));
                cxw.A02 = C273518x.A00(69345);
                cxw.A03 = new ConcurrentHashMap();
                cxw.A06 = AnonymousClass016.A01(new C22462Am2(anonymousClass473A0V2, 17));
                cxw.A00 = C273318u.A00(68572);
                cxw.A05 = C22462Am2.A07(C0RG.A0C, cxw, 16);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cxw;
            case 758:
                return new MusicSongDetailsDataSourceImpl();
            case 759:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                AiBotImmersivePreviewFetchService aiBotImmersivePreviewFetchService = new AiBotImmersivePreviewFetchService();
                aiBotImmersivePreviewFetchService.A00 = fbUserSessionA0A6;
                aiBotImmersivePreviewFetchService.A01 = AbstractC22354AkF.A0G();
                aiBotImmersivePreviewFetchService.A02 = C273518x.A00(16437);
                aiBotImmersivePreviewFetchService.A04 = AbstractC165607oQ.A0J();
                aiBotImmersivePreviewFetchService.A03 = AbstractC29061Hl.A02(fbUserSessionA0A6, 82613);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return aiBotImmersivePreviewFetchService;
            case 760:
                return new C26908ClX();
            case 761:
                AnonymousClass473 anonymousClass473A0V3 = AbstractC165647oU.A0V(obj);
                C27497Cw9 c27497Cw9 = new C27497Cw9();
                c27497Cw9.A00 = AbstractC29061Hl.A02(anonymousClass473A0V3, 65701);
                c27497Cw9.A01 = C273518x.A00(68564);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27497Cw9;
            case 762:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                C27305CsL c27305CsL = new C27305CsL();
                c27305CsL.A00 = fbUserSessionA0A7;
                c27305CsL.A01 = AbstractC29061Hl.A02(fbUserSessionA0A7, 16585);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27305CsL;
            case 763:
                return new C27593CyE();
            case 764:
                return new NotePromptMutator();
            case 765:
                return new C27467Cvb();
            case 766:
                return new D0B();
            case 767:
                return new C26771CjI();
            case 768:
                return new C27684Czt();
            case 769:
                return new C26285Cau();
            case 770:
                return new D3J();
            case 771:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                C25648C0d c25648C0d = new C25648C0d();
                c25648C0d.A00 = fbUserSessionA0A8;
                C2S9 c2s9 = (C2S9) C1C7.A05(fbUserSessionA0A8, 65705);
                c25648C0d.A01 = c2s9;
                c25648C0d.A02 = new CB2(c2s9.mMailboxApiHandleMetaProvider);
                c25648C0d.A03 = AbstractC43061un.A02(AbstractC43031uk.A00());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c25648C0d;
            case 772:
                FbUserSession fbUserSessionA0A9 = AbstractC93764aE.A0A(obj);
                C32701FYi c32701FYi = new C32701FYi();
                c32701FYi.A00 = fbUserSessionA0A9;
                c32701FYi.A01 = C18N.A0L();
                c32701FYi.A02 = AbstractC22354AkF.A0A();
                c32701FYi.A03 = new AtomicReference(null);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c32701FYi;
            case 773:
                return new C26790Cjb();
            case 774:
                return new C27436Cv4();
            case 775:
                FbUserSession fbUserSessionA0A10 = AbstractC93764aE.A0A(obj);
                D4P d4p = new D4P();
                d4p.A00 = fbUserSessionA0A10;
                d4p.A01 = C18P.A0i();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d4p;
            case 776:
                return new C27458CvS();
            case 777:
                return new JewelServerNotificationDataSource();
            case 778:
                return new C28140DNp();
            case 779:
                return new JewelClientNotificationDataSource();
            case 780:
                return AbstractC154297Iq.A00(obj);
            case 781:
                FbUserSession fbUserSessionA0A11 = AbstractC93764aE.A0A(obj);
                HTMomentCardMetadataManager hTMomentCardMetadataManager = new HTMomentCardMetadataManager();
                hTMomentCardMetadataManager.A00 = fbUserSessionA0A11;
                hTMomentCardMetadataManager.A01 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return hTMomentCardMetadataManager;
            case 782:
                return new C27520Cwc();
            case 783:
                return new AddYoursPromptEditSettingsRepositoryImpl();
            case 784:
                return new C26453Cdk();
            case 785:
                return new C25686C4b();
            case 786:
                return new MessengerStoryCreationUseCase();
            case 787:
                return new JTQ();
            case 788:
                return new C27697D0h();
            case 789:
                return new C27147Cpe();
            case 790:
                return new MessengerMusicListDataRepositoryImpl();
            case 791:
                return new C27287Cs1();
            case 792:
                return new C27242CrG();
            case 793:
                return new MsgrQuicksnapAudienceDataSourceImpl();
            case 794:
                return new C27162Cpt();
            case 795:
                return new CxB();
            case 796:
                return new C27163Cpu();
            case 797:
                return new C27164Cpv();
            case 798:
                return new MsgrQuicksnapCreationDataSource();
            case 799:
                return new ReshareStoryDetailsDataSourceImpl();
            case 800:
                FbUserSession fbUserSessionA0A12 = AbstractC93764aE.A0A(obj);
                MsgrQuicksnapAudienceRepositoryImpl msgrQuicksnapAudienceRepositoryImpl = new MsgrQuicksnapAudienceRepositoryImpl();
                msgrQuicksnapAudienceRepositoryImpl.A00 = fbUserSessionA0A12;
                msgrQuicksnapAudienceRepositoryImpl.A01 = C273318u.A00(82713);
                msgrQuicksnapAudienceRepositoryImpl.A02 = C273318u.A00(82723);
                msgrQuicksnapAudienceRepositoryImpl.A03 = C273318u.A00(82714);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return msgrQuicksnapAudienceRepositoryImpl;
            case 801:
                return new C27709D0u();
            case 802:
                return new C26987Cmp();
            case 803:
                return new C27708D0t();
            case 804:
                return C1C7.A05(AbstractC165617oR.A0i(obj), 82732);
            case 805:
                return new MsgrQuicksnapBucketMapper();
            case 806:
                return new C26485CeK();
            case 807:
                return new C26988Cmq();
            case 808:
                FbUserSession fbUserSessionA0A13 = AbstractC93764aE.A0A(obj);
                C27340Csz c27340Csz = new C27340Csz();
                c27340Csz.A00 = fbUserSessionA0A13;
                c27340Csz.A04 = C273318u.A00(82712);
                c27340Csz.A03 = C273318u.A00(82711);
                c27340Csz.A01 = C273318u.A00(82722);
                c27340Csz.A06 = AbstractC07270Ab.A00(C17700kr.A00);
                c27340Csz.A02 = C273318u.A00(82721);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27340Csz;
            case 809:
                FbUserSession fbUserSessionA0A14 = AbstractC93764aE.A0A(obj);
                C27788D4f c27788D4f = new C27788D4f();
                c27788D4f.A00 = fbUserSessionA0A14;
                c27788D4f.A04 = C273318u.A00(82716);
                c27788D4f.A03 = C273318u.A00(82715);
                c27788D4f.A02 = C273318u.A00(82726);
                c27788D4f.A01 = C273318u.A00(82725);
                c27788D4f.A05 = AbstractC07270Ab.A00(C23921BQy.A02);
                c27788D4f.A06 = AbstractC07270Ab.A00(C17700kr.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27788D4f;
            case 810:
                FbUserSession fbUserSessionA0A15 = AbstractC93764aE.A0A(obj);
                MsgrQuicksnapCreationRepositoryImpl msgrQuicksnapCreationRepositoryImpl = new MsgrQuicksnapCreationRepositoryImpl();
                msgrQuicksnapCreationRepositoryImpl.A00 = fbUserSessionA0A15;
                msgrQuicksnapCreationRepositoryImpl.A02 = C273318u.A00(82718);
                msgrQuicksnapCreationRepositoryImpl.A01 = C273318u.A00(82713);
                msgrQuicksnapCreationRepositoryImpl.A03 = C273318u.A00(82727);
                msgrQuicksnapCreationRepositoryImpl.A04 = C273318u.A00(82711);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return msgrQuicksnapCreationRepositoryImpl;
            case 811:
                FbUserSession fbUserSessionA0A16 = AbstractC93764aE.A0A(obj);
                CX5 cx5 = new CX5();
                cx5.A00 = fbUserSessionA0A16;
                cx5.A02 = C273318u.A00(82717);
                cx5.A01 = C18N.A0L();
                cx5.A03 = AbstractC29061Hl.A02(fbUserSessionA0A16, 131496);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cx5;
            case 812:
                FbUserSession fbUserSessionA0A17 = AbstractC93764aE.A0A(obj);
                MsgrQuicksnapThreadkeyRepositoryImpl msgrQuicksnapThreadkeyRepositoryImpl = new MsgrQuicksnapThreadkeyRepositoryImpl();
                msgrQuicksnapThreadkeyRepositoryImpl.A00 = fbUserSessionA0A17;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return msgrQuicksnapThreadkeyRepositoryImpl;
            case 813:
                return C1C7.A05(AbstractC165617oR.A0i(obj), 82730);
            case 814:
                return C1C7.A05(AbstractC165617oR.A0i(obj), 82729);
            case 815:
                return C1C7.A05(AbstractC165617oR.A0i(obj), 82731);
            case 816:
                return C1C7.A05(AbstractC165617oR.A0i(obj), 82728);
            case 817:
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4732, 1);
                C124915uM c124915uM = new C124915uM();
                c124915uM.A06 = C22603AoM.A00(C0RG.A0C, anonymousClass4732, 27);
                c124915uM.A01 = C273518x.A00(16437);
                c124915uM.A02 = AbstractC29061Hl.A02(anonymousClass4732, 82738);
                c124915uM.A00 = C18N.A0L();
                c124915uM.A03 = (C124925uN) C1C7.A05(anonymousClass4732, 82742);
                C0VW c0vwA16 = AbstractC22357AkI.A16(true);
                c124915uM.A07 = c0vwA16;
                c124915uM.A09 = c0vwA16;
                C0VW c0vwA00 = AbstractC07270Ab.A00(Boolean.valueOf(((C124935uO) C273418w.A0D(c124915uM.A02)).A01()));
                c124915uM.A08 = c0vwA00;
                c124915uM.A0A = c0vwA00;
                c124915uM.A05 = new DUF(c124915uM, 4);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c124915uM;
            case 818:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C28061Ce c28061Ce = C124935uO.A04;
                C24750yX.A0G(fbUserSession, 1);
                C124935uO c124935uO = new C124935uO();
                c124935uO.A00 = fbUserSession;
                c124935uO.A02 = C18N.A0L();
                c124935uO.A03 = AbstractC29061Hl.A02(fbUserSession, 67461);
                c124935uO.A01 = AbstractC93734aB.A0d();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c124935uO;
            case 819:
                return new C105284wz();
            case 820:
                return new C105274wx();
            case 821:
                return new C105254wv();
            case 822:
                FbUserSession fbUserSessionA0A18 = AbstractC93764aE.A0A(obj);
                C124925uN c124925uN = new C124925uN();
                c124925uN.A00 = fbUserSessionA0A18;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c124925uN;
            case 823:
                return new C97114gh();
            case 824:
                return new C118445hi(AbstractC22362AkN.A0l(obj));
            case 825:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                D8U d8u = new D8U();
                d8u.A01 = c1AeA0D;
                d8u.A02 = C273518x.A00(82749);
                d8u.A05 = C273518x.A00(68632);
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
                d8u.A00 = context;
                d8u.A04 = C27791Ba.A00(context, 65619);
                d8u.A03 = C273318u.A03(interfaceC76673fl, 66203);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d8u;
            case 826:
                return new C27110Cp1();
            case 827:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                D3K d3k = new D3K();
                d3k.A00 = c1AeA0D2;
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D2.A00.A00;
                d3k.A02 = C273318u.A03(interfaceC76673fl2, 82745);
                d3k.A01 = C273318u.A03(interfaceC76673fl2, 83122);
                d3k.A04 = C273318u.A03(interfaceC76673fl2, 100212);
                d3k.A03 = C273318u.A03(interfaceC76673fl2, 67133);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d3k;
            case 828:
                AnonymousClass473 anonymousClass473A0V4 = AbstractC165647oU.A0V(obj);
                C27361CtQ c27361CtQ = new C27361CtQ();
                c27361CtQ.A02 = AbstractC22354AkF.A0F();
                c27361CtQ.A04 = AbstractC29061Hl.A02(anonymousClass473A0V4, 66145);
                c27361CtQ.A03 = AbstractC29061Hl.A02(anonymousClass473A0V4, 65699);
                c27361CtQ.A06 = C273518x.A00(16431);
                c27361CtQ.A01 = C273518x.A00(82749);
                c27361CtQ.A05 = AbstractC22354AkF.A0J();
                c27361CtQ.A00 = AbstractC22352AkD.A0A();
                c27361CtQ.A09 = new C22497Amb(c27361CtQ, 6);
                c27361CtQ.A08 = new C22497Amb(c27361CtQ, 5);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27361CtQ;
            case 829:
                return new D4S();
            case 830:
                C26187CWz c26187CWz = new C26187CWz();
                c26187CWz.A00 = AbstractC93734aB.A0X();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26187CWz;
            case 831:
                return new C26989Cmr();
            case 832:
                return new C26986Cmo();
            case 833:
                return new C27577Cxv();
            case 834:
                return new C27844D9j();
            case 835:
                return new C26990Cms();
            case 836:
                return new QP3();
            case 837:
                return new D8H();
            case 838:
                return new C27570Cxo();
            case 839:
                return new C65U(AbstractC22362AkN.A0l(obj));
            case 840:
                return new C34P(AbstractC22362AkN.A0l(obj));
            case 841:
                return new C22677Apd();
            case 842:
                return new EK8();
            case 843:
                return new C26734Cih();
            case 844:
                return new C34049G1v();
            case 845:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                C26175CWb c26175CWb = new C26175CWb();
                c26175CWb.A00 = contextA0C;
                c26175CWb.A01 = AbstractC22354AkF.A0U(contextA0C);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26175CWb;
            case 846:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                CZQ czq = new CZQ();
                czq.A00 = c1AeA0D3;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D3.A00.A00;
                czq.A01 = C273318u.A03(interfaceC76673fl3, 100080);
                czq.A03 = C273318u.A03(interfaceC76673fl3, 100081);
                czq.A02 = C273518x.A00(16587);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return czq;
            case 847:
                return new GAN();
            case 848:
                return new C27293Cs7();
            case 849:
                return new C56580SIu(AbstractC22362AkN.A0l(obj));
            case 850:
                return new C27540Cww();
            case 851:
                return C3L6.A00(obj);
            case 852:
                return new D3C();
            case 853:
                return new C27394CuH();
            case 854:
                return new C22806As0();
            case 855:
                return new C26809Cju();
            case 856:
                return new MessengerMetaAiPromptGalleryDeeplinkHandler();
            case 857:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                C26124CSv c26124CSv = new C26124CSv();
                c26124CSv.A00 = c1AeA0D4;
                c26124CSv.A01 = AbstractC165647oU.A0L(c1AeA0D4, 66026);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26124CSv;
            case 858:
                return new C26817Ck2();
            case 859:
                return new C26353Cc5();
            case 860:
                return new C27227Cqw();
            case 861:
                return new DHV();
            case 862:
                return new DHW();
            case 863:
                return new C34651Gd3();
            case 864:
                return new C27212Cqh();
            case 865:
                return new C27335Cst();
            case 866:
                return new C27473Cvh();
            case 867:
                return new C145666r4();
            case 868:
                return new MontageViewerIntenHandler();
            case 869:
                return new C27280Crt();
            case 870:
                AnonymousClass473 anonymousClass473A0V5 = AbstractC165647oU.A0V(obj);
                CSL csl = new CSL();
                csl.A00 = AbstractC29061Hl.A02(anonymousClass473A0V5, 65699);
                csl.A01 = AbstractC29061Hl.A02(anonymousClass473A0V5, 99775);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csl;
            case 871:
                FbUserSession fbUserSessionA0A19 = AbstractC93764aE.A0A(obj);
                Cw1 cw1 = new Cw1();
                cw1.A00 = fbUserSessionA0A19;
                cw1.A01 = C18N.A10();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cw1;
            case 872:
                return new C33737Fum();
            case 873:
                FbUserSession fbUserSessionA0A20 = AbstractC93764aE.A0A(obj);
                CXE cxe = new CXE();
                cxe.A00 = fbUserSessionA0A20;
                cxe.A02 = AbstractC29061Hl.A02(fbUserSessionA0A20, 82791);
                cxe.A01 = C273518x.A00(69537);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cxe;
            case 874:
                return new C26956CmK();
            case 875:
                return new C26927Clq();
            case 876:
                FbUserSession fbUserSessionA0A21 = AbstractC93764aE.A0A(obj);
                NoteSuggestedRepliesFetcher noteSuggestedRepliesFetcher = new NoteSuggestedRepliesFetcher();
                noteSuggestedRepliesFetcher.A00 = fbUserSessionA0A21;
                noteSuggestedRepliesFetcher.A01 = AbstractC22354AkF.A0P();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return noteSuggestedRepliesFetcher;
            case 877:
                return new C27186CqH();
            case 878:
                return new C27753D2o();
            case 879:
                CallerContext callerContext = C22491AmV.A06;
                return new C22491AmV(AbstractC93764aE.A0D(c45u));
            case 880:
                return new C118305hR();
            case 881:
                return new C148316vo(AbstractC93764aE.A0D(c45u));
            case 882:
                return new C26768CjF();
            case 883:
                return new G9G();
            case 884:
                return new C26769CjG();
            case 885:
                CR9 cr9 = new CR9();
                cr9.A00 = AnonymousClass001.A0x();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cr9;
            case 886:
                return new C26365CcH();
            case 887:
                return new GET();
            case 888:
                return new C125525vW();
            case 889:
                return new C26314CbN();
            case 890:
                return new C26313CbM();
            case 891:
                return new C34158G9v();
            case 892:
                return new C27498CwB();
            case 893:
                return new C27055Co6();
            case 894:
                return new C167887tK();
            case 895:
                return new C26761Cj8();
            case 896:
                return new C26289Cay();
            case 897:
                return new C27686Czv();
            case 898:
                return new C26288Cax();
            case 899:
                return new C27505CwK();
            case 900:
                return new C179308bp();
            case 901:
                return new C26287Caw();
            case 902:
                return new C27685Czu();
            case 903:
                return new C3HW();
            case 904:
                return new AddPhoneNumberNuxIntentHandler();
            case 905:
                return new C34433GRo();
            case 906:
                return new C183838kv();
            case 907:
                return new C65712yJ();
            case 908:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                DGN dgn = new DGN();
                dgn.A00 = c1AeA0D5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dgn;
            case 909:
                C1Ae c1Ae = new C1Ae(c45u, new int[0]);
                C23126Axd c23126Axd = new C23126Axd();
                c23126Axd.A02 = c1Ae;
                c23126Axd.A06 = C22396Akw.A00(c1Ae, 37);
                c23126Axd.A04 = C22396Akw.A00(c1Ae, 35);
                c23126Axd.A07 = C22396Akw.A00(c1Ae, 38);
                c23126Axd.A03 = AnonymousClass016.A01(C29234DpL.A00);
                c23126Axd.A05 = C22396Akw.A00(c1Ae, 36);
                c23126Axd.A00 = AbstractC22352AkD.A0B(CK5.A04);
                c23126Axd.A01 = AbstractC22352AkD.A0D(false);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23126Axd;
            case 910:
                return new C27433Cv1();
            case 911:
                return new C27742D2d();
            case 912:
                return new C27100Cor();
            case 913:
                return new C26756Cj3();
            case 914:
                return new C141576jp();
            case 915:
                return new C112495Pa();
            case 916:
                return new C5TS();
            case 917:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                CSD csd = new CSD();
                csd.A00 = c1AeA0D6;
                csd.A01 = C273518x.A00(16437);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csd;
            case 918:
                C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                CTC ctc = new CTC();
                ctc.A00 = c1AeA0D7;
                ctc.A02 = AbstractC165647oU.A0L(c1AeA0D7, 49455);
                ctc.A01 = AbstractC22354AkF.A0A();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ctc;
            case 919:
                return new C26755Cj2();
            case 920:
                C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                C26075CQs c26075CQs = new C26075CQs();
                c26075CQs.A00 = c1AeA0D8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26075CQs;
            case 921:
                return new F87(AbstractC22362AkN.A0l(obj));
            case 922:
                return new D8Q();
            case 923:
                return new C26758Cj5();
            case 924:
                return new C1718480g();
            case 925:
                FbUserSession fbUserSessionA0A22 = AbstractC93764aE.A0A(obj);
                IntentStickerFetcher intentStickerFetcher = new IntentStickerFetcher();
                intentStickerFetcher.A01 = fbUserSessionA0A22;
                intentStickerFetcher.A04 = AbstractC165607oQ.A0L();
                intentStickerFetcher.A05 = C273318u.A00(82844);
                intentStickerFetcher.A03 = AbstractC93734aB.A0d();
                intentStickerFetcher.A0A = new ConcurrentHashMap();
                intentStickerFetcher.A08 = new C27488Cvx();
                intentStickerFetcher.A07 = new C27488Cvx();
                intentStickerFetcher.A06 = C273318u.A00(67870);
                intentStickerFetcher.A00 = C18N.A0D();
                intentStickerFetcher.A02 = AbstractC29061Hl.A02(fbUserSessionA0A22, 67685);
                intentStickerFetcher.A09 = "";
                intentStickerFetcher.A0B = new ConcurrentHashMap();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return intentStickerFetcher;
            case 926:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession2, 1);
                TheOneStickerFetcher theOneStickerFetcher = new TheOneStickerFetcher();
                theOneStickerFetcher.A01 = fbUserSession2;
                theOneStickerFetcher.A04 = AbstractC165607oQ.A0L();
                theOneStickerFetcher.A09 = AbstractC43031uk.A04(true);
                theOneStickerFetcher.A05 = C273318u.A00(82844);
                theOneStickerFetcher.A08 = AbstractC93744aC.A10();
                theOneStickerFetcher.A03 = AbstractC93734aB.A0d();
                theOneStickerFetcher.A07 = new ConcurrentHashMap();
                theOneStickerFetcher.A06 = C273318u.A00(67870);
                theOneStickerFetcher.A02 = AbstractC29061Hl.A02(fbUserSession2, 67685);
                theOneStickerFetcher.A00 = FbInjector.A00();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return theOneStickerFetcher;
            case 927:
                return new C27756D2r();
            case 928:
                FbUserSession fbUserSessionA0A23 = AbstractC93764aE.A0A(obj);
                C26081CQy c26081CQy = new C26081CQy();
                c26081CQy.A00 = fbUserSessionA0A23;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26081CQy;
            case 929:
                return new C21082A5y();
            case 930:
                return new C26293Cb2();
            case 931:
                return new C27849D9s();
            case 932:
                return new C84103vV();
            case 933:
                FbUserSession fbUserSessionA0A24 = AbstractC93764aE.A0A(obj);
                CVP cvp = new CVP();
                cvp.A03 = fbUserSessionA0A24;
                cvp.A04 = AbstractC22354AkF.A0F();
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                cvp.A02 = mutableLiveDataA0A;
                cvp.A00 = FbInjector.A00();
                cvp.A05 = AbstractC29061Hl.A02(fbUserSessionA0A24, 82855);
                cvp.A01 = mutableLiveDataA0A;
                cvp.A06 = new C26901ClQ(cvp);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cvp;
            case 934:
                return new C26899ClO();
            case 935:
                FbUserSession fbUserSessionA0A25 = AbstractC93764aE.A0A(obj);
                CTv cTv = new CTv();
                cTv.A00 = fbUserSessionA0A25;
                cTv.A01 = C273518x.A00(82854);
                cTv.A03 = new AtomicReference(null);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cTv;
            case 936:
                return new C28122DMx();
            case 937:
                return new C27776D3o();
            case 938:
                return new C26921Clk();
            case 939:
                return new MarketplaceBadgeController();
            case 940:
                FbUserSession fbUserSessionA0A26 = AbstractC93764aE.A0A(obj);
                C124365tM c124365tM = new C124365tM();
                c124365tM.A00 = fbUserSessionA0A26;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c124365tM;
            case 941:
                return new C27101Cos();
            case 942:
                return new CBE(AbstractC22362AkN.A0l(obj));
            case 943:
                return new DMw();
            case 944:
                return new C27581Cxz();
            case 945:
                return new C26321CbU();
            case 946:
                return new C27224Cqt();
            case 947:
                C1Ae c1AeA0D9 = AbstractC93764aE.A0D(c45u);
                C27304CsK c27304CsK = new C27304CsK();
                c27304CsK.A00 = c1AeA0D9;
                c27304CsK.A03 = C273518x.A00(98402);
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D9.A00.A00;
                c27304CsK.A04 = C273318u.A03(interfaceC76673fl4, 100516);
                c27304CsK.A01 = C273318u.A03(interfaceC76673fl4, 100503);
                c27304CsK.A02 = C273318u.A03(interfaceC76673fl4, 83077);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27304CsK;
            case 948:
                return new D37();
            case 949:
                return new D3B();
            case 950:
                return new C27835D8s();
            case 951:
                return new DAA();
            case 952:
                return new C26310CbJ();
            case 953:
                return new C105324x4();
            case 954:
                return new C105344x6();
            case 955:
                return new C27705D0p();
            case 956:
                return new C27364CtT();
            case 957:
                return new C27784D4a();
            case 958:
                return new C27790D4i();
            case 959:
                return new C27456CvP();
            case AppLinksTransportProvider.DATAX_OUTGOING_MTU /* 960 */:
                return new C26934Clx();
            case 961:
                return new C27143Cpa();
            case 962:
                return new C27142CpZ();
            case 963:
                return new D8K();
            case 964:
                return new C26451Cdi();
            case 965:
                return new C41109JcI();
            case 966:
                return new QPBottomSheet();
            case 967:
                return new MagicModGenerateImageService();
            case 968:
                return new MagicModUploadImageService();
            case 969:
                return new BitmapUtil();
            case 970:
                FbUserSession fbUserSessionA0A27 = AbstractC93764aE.A0A(obj);
                CV4 cv4 = new CV4();
                cv4.A00 = fbUserSessionA0A27;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cv4;
            case 971:
                return new C22447Aln();
            case 972:
                C24750yX.A0G(obj, 1);
                C27233Cr7 c27233Cr7 = new C27233Cr7();
                c27233Cr7.A01 = C29674DwT.A00(C0RG.A01, obj, 6);
                c27233Cr7.A00 = new ConcurrentHashMap();
                c27233Cr7.A02 = AbstractC42831uN.A02(new C42451tj(null).plus(AbstractC43031uk.A02(C0RG.A0N)));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27233Cr7;
            case 973:
                return new C119485kD((FbUserSession) obj);
            case 974:
                return BPY.A01(obj);
            case 975:
                return new C119475kC((FbUserSession) obj);
            case 976:
                FbUserSession fbUserSessionA0A28 = AbstractC93764aE.A0A(obj);
                C28036DJh c28036DJh = new C28036DJh();
                c28036DJh.A00 = fbUserSessionA0A28;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c28036DJh;
            case 977:
                return BPY.A00(obj);
            case 978:
                FbUserSession fbUserSessionA0A29 = AbstractC93764aE.A0A(obj);
                C1737589k c1737589k = new C1737589k();
                c1737589k.A00 = fbUserSessionA0A29;
                c1737589k.A05 = "get_live_location_sharers";
                c1737589k.A04 = "get_live_location_sessions";
                c1737589k.A03 = AbstractC29061Hl.A02(fbUserSessionA0A29, 65708);
                c1737589k.A01 = AbstractC29061Hl.A02(fbUserSessionA0A29, 82895);
                c1737589k.A02 = C273518x.A00(67921);
                c1737589k.A07 = AnonymousClass001.A0w();
                c1737589k.A06 = AnonymousClass001.A0w();
                C4GJ mailboxProvider = AbstractC22357AkI.A0Z(c1737589k.A03).getMailboxProvider();
                C24750yX.A0F(mailboxProvider);
                mailboxProvider.A09(new C187208rO(c1737589k, 6));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c1737589k;
            case 979:
                FbUserSession fbUserSessionA0A30 = AbstractC93764aE.A0A(obj);
                C28039DJk c28039DJk = new C28039DJk();
                c28039DJk.A00 = fbUserSessionA0A30;
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA0A30, 65708);
                c28039DJk.A01 = c273418wA02;
                c28039DJk.A03 = "MESSENGER_ANDROID_LOCATION_SHARING";
                c28039DJk.A04 = "get_location_addresses";
                c28039DJk.A05 = AbstractC42501to.A00;
                c28039DJk.A06 = AbstractC42631u1.A00;
                C4GJ mailboxProvider2 = AbstractC22357AkI.A0Z(c273418wA02).getMailboxProvider();
                C24750yX.A0F(mailboxProvider2);
                C22388Ako.A05(mailboxProvider2, c28039DJk, 81);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c28039DJk;
            case 980:
                C28037DJi c28037DJi = new C28037DJi();
                c28037DJi.A00 = FbInjector.A00();
                c28037DJi.A03 = C271818c.A00(16421);
                c28037DJi.A04 = AnonymousClass001.A0w();
                c28037DJi.A01 = (FbUserSession) obj;
                c28037DJi.A02 = C271918d.A00(82532);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c28037DJi;
            case 981:
                C1Ed c1EdA06 = C1CO.A06();
                boolean zAc4 = c1EdA06.Ac4(18311425562794786L);
                boolean zAc42 = c1EdA06.Ac4(18311425562860323L);
                String strBGD = c1EdA06.BGD(18874375516325686L);
                C24750yX.A0C(strBGD);
                String strBGD2 = c1EdA06.BGD(18874375516391223L);
                C24750yX.A0C(strBGD2);
                return new C85033xJ(strBGD, strBGD2, zAc4, false, false, zAc42);
            case 982:
                C1Ae c1AeA0D10 = AbstractC93764aE.A0D(c45u);
                C26184CWs c26184CWs = new C26184CWs();
                c26184CWs.A01 = c1AeA0D10;
                Context context2 = (Context) AbstractC93744aC.A0f(c1AeA0D10, 66026);
                c26184CWs.A00 = context2;
                c26184CWs.A02 = C27791Ba.A00(context2, 68269);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26184CWs;
            case 983:
                C1Ae c1AeA0D11 = AbstractC93764aE.A0D(c45u);
                C28182DPg c28182DPg = new C28182DPg();
                c28182DPg.A00 = c1AeA0D11;
                c28182DPg.A01 = C273518x.A00(131141);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c28182DPg;
            case 984:
                C1Ae c1AeA0D12 = AbstractC93764aE.A0D(c45u);
                C28183DPh c28183DPh = new C28183DPh();
                c28183DPh.A00 = c1AeA0D12;
                c28183DPh.A01 = AbstractC165647oU.A0L(c1AeA0D12, 100472);
                c28183DPh.A02 = C273518x.A00(131141);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c28183DPh;
            case 985:
                return new GLY();
            case 986:
                AnonymousClass473 anonymousClass473A0V6 = AbstractC165647oU.A0V(obj);
                CWZ cwz = new CWZ();
                cwz.A01 = AbstractC29061Hl.A02(anonymousClass473A0V6, 68006);
                cwz.A00 = C18N.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwz;
            case 987:
                return new C27098Cop();
            case 988:
                return new C145176q9();
            case 989:
                return new C27740D2b();
            case 990:
                FbUserSession fbUserSessionA0A31 = AbstractC93764aE.A0A(obj);
                C199449bc c199449bc = new C199449bc();
                c199449bc.A00 = fbUserSessionA0A31;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c199449bc;
            case 991:
                return new D4R();
            case 992:
                return new C112695Px(AbstractC93764aE.A0D(c45u));
            case 993:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                C33750Fuz c33750Fuz = new C33750Fuz();
                c33750Fuz.A00 = contextA0C2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c33750Fuz;
            case 994:
                return new D0N();
            case 995:
                return new C61T((FbUserSession) obj);
            case 996:
                return new C61U((FbUserSession) obj);
            case 997:
                FbUserSession fbUserSessionA0A32 = AbstractC93764aE.A0A(obj);
                CH1 ch1 = new CH1();
                ch1.A00 = fbUserSessionA0A32;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ch1;
            case 998:
                return new C61S((FbUserSession) obj);
            case 999:
                return new AnonymousClass610((FbUserSession) obj);
            case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                C1Ae c1AeA0D13 = AbstractC93764aE.A0D(c45u);
                C27277Crq c27277Crq = new C27277Crq();
                c27277Crq.A00 = c1AeA0D13;
                c27277Crq.A03 = C273518x.A00(16963);
                c27277Crq.A01 = AbstractC165647oU.A0L(c1AeA0D13, 66203);
                c27277Crq.A02 = AbstractC165607oQ.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27277Crq;
            case 1001:
                return new GPT();
            case 1002:
                return new BubblesAppNotificationSettingsIntentHandler(AbstractC93764aE.A0D(c45u));
            case 1003:
                C1Ae c1AeA0D14 = AbstractC93764aE.A0D(c45u);
                SamsungFloatingNotificationsSettingsIntentHandler samsungFloatingNotificationsSettingsIntentHandler = new SamsungFloatingNotificationsSettingsIntentHandler();
                samsungFloatingNotificationsSettingsIntentHandler.A00 = c1AeA0D14;
                samsungFloatingNotificationsSettingsIntentHandler.A01 = AbstractC165647oU.A0L(c1AeA0D14, 67037);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return samsungFloatingNotificationsSettingsIntentHandler;
            case 1004:
                FbUserSession fbUserSessionA0A33 = AbstractC93764aE.A0A(obj);
                AiActionSuggestionsManager aiActionSuggestionsManager = new AiActionSuggestionsManager();
                C26731Cie c26731Cie = (C26731Cie) C1Y5.A00("com_facebook_xapp_messaging_tee_plugins_interfaces_intf_TeePluginSpec", "TeePluginImplementations", new Object[0]);
                C26090CRj c26090CRj = new C26090CRj();
                c26090CRj.A00 = c26731Cie;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aiActionSuggestionsManager.A05 = c26090CRj;
                C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSessionA0A33, 68870);
                aiActionSuggestionsManager.A01 = c273418wA022;
                aiActionSuggestionsManager.A00 = 20;
                int iA08 = C18N.A08(AbstractC165617oR.A0Q(c273418wA022), 72624937743681258L);
                int iA082 = C18N.A08(AbstractC165617oR.A0Q(aiActionSuggestionsManager.A01), 72624937743550184L);
                int iA083 = C18N.A08(AbstractC165617oR.A0Q(aiActionSuggestionsManager.A01), 72624937743746795L);
                long jA04 = AbstractC22355AkG.A04(C18N.A08(AbstractC165617oR.A0Q(aiActionSuggestionsManager.A01), 72624937743484647L));
                BQ5 bq5 = new BQ5();
                bq5.A00 = iA08;
                bq5.A01 = iA082;
                bq5.A02 = iA083;
                bq5.A03 = jA04;
                if (iA08 < iA082 || iA082 < iA083 || iA083 < 0) {
                    throw AnonymousClass001.A0L("Rate limits must follow: day >= hour >= minute >= 0");
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aiActionSuggestionsManager.A02 = bq5;
                int iA084 = C18N.A08(AbstractC165617oR.A0Q(aiActionSuggestionsManager.A01), 72624937743615721L);
                BQ5 bq52 = new BQ5();
                bq52.A00 = iA084;
                bq52.A01 = 0;
                bq52.A02 = 0;
                bq52.A03 = 0L;
                if (iA084 < 0) {
                    throw AnonymousClass001.A0L("Rate limits must follow: day >= hour >= minute >= 0");
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aiActionSuggestionsManager.A03 = bq52;
                aiActionSuggestionsManager.A04 = new D9k(bq52, ((FbUserSessionImpl) fbUserSessionA0A33).A02, "ai_action_suggestions");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return aiActionSuggestionsManager;
            case 1005:
                return new DTP();
            case 1006:
                return new C22751Ar2();
            case 1007:
                return new C27838D8y();
            case 1008:
                return new D8M();
            case 1009:
                return new C27658CzT();
            case 1010:
                Context context3 = (Context) obj;
                CXK cxk = new CXK();
                cxk.A04 = C271818c.A00(16518);
                cxk.A05 = C271818c.A00(69256);
                cxk.A02 = C271918d.A00(131885);
                cxk.A03 = C271818c.A00(164037);
                cxk.A00 = context3;
                cxk.A01 = new C27801Bb(context3, 82932);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cxk;
            case 1011:
                return new C26735Cii();
            case 1012:
                return new C27351CtD();
            case 1013:
                return new C26366CcI();
            case 1014:
                CWE cwe = new CWE();
                cwe.A00 = Collections.synchronizedMap(AnonymousClass001.A0w());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwe;
            case 1015:
                C1Ae c1AeA0D15 = AbstractC93764aE.A0D(c45u);
                CWj cWj = new CWj();
                cWj.A00 = c1AeA0D15;
                cWj.A01 = AbstractC165607oQ.A0K();
                cWj.A02 = AbstractC165647oU.A0L(c1AeA0D15, 66026);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cWj;
            case 1016:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                CX9 cx9 = new CX9();
                cx9.A00 = contextA0C3;
                cx9.A01 = AbstractC165607oQ.A0K();
                cx9.A03 = C273518x.A00(81950);
                cx9.A02 = AbstractC165607oQ.A0O();
                cx9.A04 = (C36705Hbs) C28231Dh.A01(contextA0C3, 114764);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cx9;
            case 1017:
                return new C53672QWe();
            case 1018:
                return new C27574Cxs();
            case 1019:
                return new C48223MwL();
            case 1020:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                CUP cup = new CUP();
                cup.A00 = contextA0C4;
                cup.A01 = AbstractC165607oQ.A0K();
                cup.A03 = C273518x.A00(81950);
                cup.A02 = AbstractC165607oQ.A0O();
                cup.A04 = (C36705Hbs) C28231Dh.A01(contextA0C4, 114764);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cup;
            case 1021:
                Context contextA0C5 = AbstractC165647oU.A0C(obj);
                CUQ cuq = new CUQ();
                cuq.A00 = contextA0C5;
                cuq.A01 = AbstractC165607oQ.A0K();
                cuq.A03 = C273518x.A00(81950);
                cuq.A02 = AbstractC165607oQ.A0O();
                cuq.A04 = (C36705Hbs) C28231Dh.A01(contextA0C5, 114764);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cuq;
            case 1022:
                return new C35561GuO();
            case 1023:
                FbUserSession fbUserSessionA0A34 = AbstractC93764aE.A0A(obj);
                AdvancedCryptoThreadOpener advancedCryptoThreadOpener = new AdvancedCryptoThreadOpener();
                advancedCryptoThreadOpener.A01 = fbUserSessionA0A34;
                Context contextA00 = FbInjector.A00();
                advancedCryptoThreadOpener.A00 = contextA00;
                C24750yX.A0C(contextA00);
                advancedCryptoThreadOpener.A08 = C27791Ba.A00(contextA00, 68269);
                advancedCryptoThreadOpener.A03 = AbstractC29061Hl.A02(fbUserSessionA0A34, 68027);
                advancedCryptoThreadOpener.A06 = AbstractC22354AkF.A09();
                advancedCryptoThreadOpener.A04 = C273518x.A00(82921);
                advancedCryptoThreadOpener.A07 = AbstractC29061Hl.A02(fbUserSessionA0A34, 65548);
                advancedCryptoThreadOpener.A09 = C273318u.A00(67523);
                advancedCryptoThreadOpener.A05 = AbstractC165607oQ.A0L();
                advancedCryptoThreadOpener.A02 = C273518x.A00(68630);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return advancedCryptoThreadOpener;
            case 1024:
                FbUserSession fbUserSessionA0A35 = AbstractC93764aE.A0A(obj);
                CTP ctp = new CTP();
                ctp.A00 = fbUserSessionA0A35;
                ctp.A01 = AbstractC29061Hl.A02(fbUserSessionA0A35, 82000);
                ctp.A02 = AbstractC22358AkJ.A0h();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ctp;
            case 1025:
                FbUserSession fbUserSessionA0A36 = AbstractC93764aE.A0A(obj);
                C27282Crv c27282Crv = new C27282Crv();
                c27282Crv.A01 = fbUserSessionA0A36;
                c27282Crv.A02 = C273318u.A00(67996);
                c27282Crv.A00 = AbstractC76803hP.A01(fbUserSessionA0A36);
                c27282Crv.A03 = AbstractC22358AkJ.A0h();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27282Crv;
            case 1026:
                Context contextA0C6 = AbstractC165647oU.A0C(obj);
                D9D d9d = new D9D();
                d9d.A00 = contextA0C6;
                d9d.A04 = C273318u.A00(69108);
                d9d.A05 = C273518x.A00(66230);
                d9d.A07 = AbstractC22358AkJ.A0g();
                d9d.A06 = C273318u.A00(82883);
                Integer num = C0RG.A0C;
                d9d.A0A = AnonymousClass016.A00(num, C29342Dr5.A00);
                d9d.A0B = AnonymousClass016.A00(num, C29343Dr6.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d9d;
            case 1027:
                return new C149176xI((FbUserSession) obj);
            case 1028:
                return new C147796up();
            case 1029:
                return new C140996id();
            case 1030:
                return new GIT();
            case 1031:
                return new C34185GBj();
            case 1032:
                return new C69K();
            case 1033:
                return new C27240CrE();
            case 1034:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession3, 1);
                C26144CTz c26144CTz = new C26144CTz();
                C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 1, 0);
                c26144CTz.A02 = c07370AoA00;
                c26144CTz.A03 = new C07380Ap(null, c07370AoA00);
                c26144CTz.A01 = AnonymousClass001.A0t();
                c26144CTz.A00 = new CAh(fbUserSession3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26144CTz;
            case 1035:
                FbUserSession fbUserSessionA0A37 = AbstractC93764aE.A0A(obj);
                CFW cfw = new CFW();
                cfw.A00 = fbUserSessionA0A37;
                cfw.A01 = new C40901JXe();
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                cfw.A03 = interfaceC90164IoA08;
                cfw.A04 = C18N.A1X(interfaceC90164IoA08, 36320455364198791L);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cfw;
            case 1036:
                return new CFY();
            case 1037:
                return new C135156Vl((Context) obj);
            case 1038:
                return new C26523Cew();
            case 1039:
                return new C119785km((FbUserSession) obj);
            case 1040:
                return new C26242CaD();
            case 1041:
                return new C26445Cdc();
            case 1042:
                return new C26446Cdd();
            case 1043:
                return new C26444Cdb();
            case 1044:
                return new C124325tI();
            case 1045:
                return new C27696D0f();
            case 1046:
                return new C26447Cde();
            case 1047:
                return new GC4();
            case 1048:
                return new MemoriesConsentIntentHandler();
            case 1049:
                return new MemoriesSettingsIntentHandler();
            case 1050:
                return new MemoriesViewerIntentHandler();
            default:
                return A05(obj, c45u, i2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.facebook.messaging.encryptedbackups.blockstore.setup.BlockStoreSetupManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v394 */
    /* JADX WARN: Type inference failed for: r0v395 */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.D8b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.CVj, java.lang.Object] */
    public static Object A01(int i, int i2, C45U c45u, Object obj) {
        Object d8b;
        THD thd;
        U9X u9x;
        switch (i) {
            case 350:
                return new C27131CpN();
            case 351:
                return new C3KE();
            case 352:
                return new C124065sl();
            case 353:
                return new C105214wm();
            case 354:
                return new SupervisionEdgeAppJob();
            case 355:
                return new C34134G8l();
            case 356:
                return new C27175Cq6();
            case 357:
                return new D4J();
            case 358:
                return new C26957CmL();
            case 359:
                return new C47766Mnq();
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return new CuY();
            case 361:
                return new C27750D2l();
            case 362:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                C27640CzA c27640CzA = new C27640CzA();
                c27640CzA.A00 = c1AeA0D;
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                c27640CzA.A01 = C273318u.A03(interfaceC76673fl, 66203);
                c27640CzA.A02 = C273318u.A03(interfaceC76673fl, 68401);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27640CzA;
            case 363:
            case 364:
                return C18N.A0g();
            case 365:
                return new C27210Cqf();
            case 366:
                return C272118f.A01(132068);
            case 367:
                return new C34312GHq();
            case 368:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C26120CSr c26120CSr = new C26120CSr();
                c26120CSr.A00 = c1AeA0D2;
                c26120CSr.A01 = (MigColorScheme) AbstractC93744aC.A0f(c1AeA0D2, 66203);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26120CSr;
            case 369:
                return new CAk(AbstractC22362AkN.A0l(obj));
            case 370:
                return new CBM(AbstractC22362AkN.A0l(obj));
            case 371:
                return new CBD(AbstractC22362AkN.A0l(obj));
            case 372:
                return new CB9(AbstractC22362AkN.A0l(obj));
            case 373:
                return new C4FY(AbstractC22362AkN.A0l(obj));
            case 374:
                return new CB0(AbstractC22362AkN.A0l(obj));
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return new C25735CAz(AbstractC22362AkN.A0l(obj));
            case 376:
                return new C25733CAx(AbstractC22362AkN.A0l(obj));
            case 377:
                return new CAp(AbstractC22362AkN.A0l(obj));
            case 378:
                return new C96944gP(AbstractC22362AkN.A0l(obj));
            case 379:
                return new CBF(AbstractC22362AkN.A0l(obj));
            case 380:
                return new CBA(AbstractC22362AkN.A0l(obj));
            case 381:
                return new CB7(AbstractC22362AkN.A0l(obj));
            case 382:
                return new C25729CAt(AbstractC22362AkN.A0l(obj));
            case 383:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = new EncryptedBackupsSettingFragmentViewData();
                encryptedBackupsSettingFragmentViewData.A01 = fbUserSessionA0A;
                encryptedBackupsSettingFragmentViewData.A08 = AbstractC22354AkF.A0E();
                encryptedBackupsSettingFragmentViewData.A07 = C273518x.A00(67221);
                encryptedBackupsSettingFragmentViewData.A0D = AbstractC29061Hl.A02(fbUserSessionA0A, 67913);
                encryptedBackupsSettingFragmentViewData.A0L = AbstractC23750vr.A07(C21n.A06, C21n.A04, C21n.A03);
                C42 c42 = C42.A00;
                C46 c46 = C46.A00;
                C44 c44 = C44.A00;
                encryptedBackupsSettingFragmentViewData.A0M = AbstractC23750vr.A07(c42, c46, c44, C45.A00, C48.A00, C47.A00);
                encryptedBackupsSettingFragmentViewData.A06 = AbstractC22363AkO.A0G(fbUserSessionA0A);
                encryptedBackupsSettingFragmentViewData.A0H = AbstractC22354AkF.A09();
                encryptedBackupsSettingFragmentViewData.A0C = AbstractC22354AkF.A0T();
                encryptedBackupsSettingFragmentViewData.A0F = AbstractC165607oQ.A0L();
                encryptedBackupsSettingFragmentViewData.A0I = C273518x.A00(32777);
                encryptedBackupsSettingFragmentViewData.A05 = AbstractC22354AkF.A0K();
                encryptedBackupsSettingFragmentViewData.A03 = C273318u.A00(163843);
                encryptedBackupsSettingFragmentViewData.A09 = C273518x.A00(67421);
                encryptedBackupsSettingFragmentViewData.A0B = AbstractC93754aD.A0Q(131125);
                encryptedBackupsSettingFragmentViewData.A0A = AbstractC29061Hl.A02(fbUserSessionA0A, 131124);
                encryptedBackupsSettingFragmentViewData.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 67910);
                encryptedBackupsSettingFragmentViewData.A0E = C273318u.A00(164078);
                encryptedBackupsSettingFragmentViewData.A02 = C273318u.A00(82263);
                encryptedBackupsSettingFragmentViewData.A0G = AbstractC29061Hl.A02(fbUserSessionA0A, 82163);
                encryptedBackupsSettingFragmentViewData.A0J = AbstractC29061Hl.A02(fbUserSessionA0A, 82162);
                encryptedBackupsSettingFragmentViewData.A0N = AnonymousClass016.A00(C0RG.A0C, C29686Dwf.A01(encryptedBackupsSettingFragmentViewData, 48));
                C43121ut c43121utA00 = AbstractC43111us.A00(C0RG.A00, 0);
                encryptedBackupsSettingFragmentViewData.A0O = c43121utA00;
                encryptedBackupsSettingFragmentViewData.A0P = AbstractC07450Ay.A03(c43121utA00);
                encryptedBackupsSettingFragmentViewData.A0R = AbstractC07270Ab.A00(Boolean.valueOf(((CZS) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A0B)).A04()));
                encryptedBackupsSettingFragmentViewData.A0S = AbstractC07270Ab.A00(c44);
                encryptedBackupsSettingFragmentViewData.A0Q = AbstractC07270Ab.A00(null);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return encryptedBackupsSettingFragmentViewData;
            case 384:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                CXh cXh = new CXh();
                cXh.A00 = fbUserSessionA0A2;
                cXh.A09 = AbstractC29061Hl.A02(fbUserSessionA0A2, 82163);
                cXh.A05 = AbstractC22363AkO.A0G(fbUserSessionA0A2);
                cXh.A07 = AbstractC22354AkF.A0F();
                cXh.A0A = AbstractC22354AkF.A09();
                cXh.A03 = AbstractC29061Hl.A02(fbUserSessionA0A2, 82328);
                cXh.A08 = AbstractC22354AkF.A0T();
                cXh.A04 = C273518x.A00(82209);
                cXh.A06 = AbstractC22354AkF.A0E();
                cXh.A01 = AbstractC22352AkD.A0D(C18N.A0g());
                cXh.A02 = AbstractC22352AkD.A0D(C25685C3z.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cXh;
            case 385:
                return new C27627Cyt();
            case 386:
                return new C27606CyT();
            case 387:
                return new C27585Cy6();
            case 388:
                return new C27171Cq2();
            case 389:
                return new C7E();
            case 390:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                C7F c7f = new C7F();
                c7f.A01 = AbstractC29061Hl.A02(anonymousClass473A0V, 82313);
                c7f.A00 = AbstractC22354AkF.A0A();
                c7f.A02 = CLK.A02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7f;
            case 391:
                AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                C7D c7d = new C7D();
                c7d.A00 = C273318u.A00(82130);
                c7d.A02 = AbstractC29061Hl.A02(anonymousClass473A0V2, 82313);
                c7d.A01 = AbstractC22354AkF.A0A();
                c7d.A03 = CLK.A05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7d;
            case 392:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                d8b = new CVj();
                d8b.A00 = fbUserSessionA0A3;
                d8b.A05 = AbstractC29061Hl.A02(fbUserSessionA0A3, 82310);
                d8b.A06 = AbstractC29061Hl.A02(fbUserSessionA0A3, 82311);
                d8b.A03 = C273318u.A00(82309);
                List<AbstractC26205CYm> listA1H = AbstractC16250gj.A1H((AbstractC26205CYm) C273418w.A0D(d8b.A05), (AbstractC26205CYm) C273418w.A0D(d8b.A06), (AbstractC26205CYm) C273418w.A0D(d8b.A03));
                d8b.A07 = listA1H;
                d8b.A02 = AbstractC22352AkD.A0D(AnonymousClass001.A0t());
                d8b.A01 = AbstractC22352AkD.A0D(C18O.A0Z());
                d8b.A04 = AbstractC22354AkF.A0F();
                for (AbstractC26205CYm abstractC26205CYm : listA1H) {
                    C23J c23j = d8b.A02;
                    List list = (List) c23j.getValue();
                    list.add(abstractC26205CYm);
                    AbstractC22357AkI.A0G(d8b.A04).A01(c23j, list);
                    abstractC26205CYm.A02(d8b.A00, new C22386Akm(d8b, 10));
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d8b;
            case 393:
                AnonymousClass473 anonymousClass473A0V3 = AbstractC165647oU.A0V(obj);
                CWL cwl = new CWL();
                cwl.A00 = (C99364kY) C1C7.A05(anonymousClass473A0V3, 82610);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwl;
            case 394:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                D8N d8n = new D8N();
                d8n.A01 = fbUserSessionA0A4;
                d8n.A00 = (C99364kY) C1C7.A05(fbUserSessionA0A4, 82610);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d8n;
            case 395:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                C26197CYd c26197CYd = new C26197CYd();
                c26197CYd.A02 = fbUserSessionA0A5;
                c26197CYd.A03 = AbstractC22354AkF.A0F();
                c26197CYd.A04 = AbstractC22354AkF.A0A();
                c26197CYd.A05 = AbstractC29061Hl.A02(fbUserSessionA0A5, 82314);
                c26197CYd.A06 = C273318u.A00(82316);
                c26197CYd.A07 = C273518x.A00(82308);
                c26197CYd.A00 = AbstractC22352AkD.A0B(C17700kr.A00);
                c26197CYd.A01 = AbstractC22352AkD.A0B(EnumC25924CJw.A05);
                c26197CYd.A08 = CLZ.A02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26197CYd;
            case 396:
                return new C27504CwJ();
            case 397:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                C26119CSq c26119CSq = new C26119CSq();
                c26119CSq.A00 = fbUserSessionA0A6;
                c26119CSq.A01 = C273518x.A00(68564);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26119CSq;
            case 398:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                C27853DAg c27853DAg = new C27853DAg();
                c27853DAg.A00 = fbUserSessionA0A7;
                c27853DAg.A01 = AbstractC29061Hl.A02(fbUserSessionA0A7, 82610);
                c27853DAg.A02 = C273518x.A00(65573);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27853DAg;
            case 399:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                d8b = new D8b();
                d8b.A02 = fbUserSessionA0A8;
                d8b.A08 = AbstractC22354AkF.A0F();
                Context contextA0D = C18N.A0D();
                d8b.A00 = contextA0D;
                d8b.A09 = AbstractC22354AkF.A0L();
                d8b.A06 = AbstractC29061Hl.A02(fbUserSessionA0A8, 82198);
                d8b.A05 = C273318u.A00(82239);
                d8b.A04 = C273318u.A00(163843);
                d8b.A07 = AbstractC22363AkO.A0G(fbUserSessionA0A8);
                d8b.A0A = AbstractC29061Hl.A02(fbUserSessionA0A8, 82163);
                d8b.A0B = AbstractC22354AkF.A0M();
                d8b.A03 = AbstractC22352AkD.A0D(CLF.A03);
                if (((C066807l) C273418w.A0D(d8b.A04)).A00(contextA0D)) {
                    thd = (THD) C1C7.A05(fbUserSessionA0A8, 163940);
                    d8b.A01 = thd;
                    if (thd != null) {
                        u9x = (DMQ) C273418w.A0D(d8b.A05);
                        d8b = d8b;
                        C24750yX.A0G(u9x, 0);
                        thd.A03 = u9x;
                    }
                    C24750yX.A0O("localStorageManager");
                    throw C0RU.createAndThrow();
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d8b;
            case 400:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C48M c48m = BlockStoreSetupManager.A07;
                C24750yX.A0G(anonymousClass473, 1);
                d8b = new BlockStoreSetupManager();
                d8b.A03 = C273318u.A00(82238);
                d8b.A04 = C273318u.A00(82264);
                Context contextA0D2 = C18N.A0D();
                d8b.A00 = contextA0D2;
                d8b.A02 = C273318u.A00(163843);
                d8b.A05 = AbstractC22363AkO.A0G(anonymousClass473);
                d8b.A06 = AbstractC22354AkF.A0M();
                if (((C066807l) C273418w.A0D(d8b.A02)).A00(contextA0D2)) {
                    thd = (THD) C1C7.A05(anonymousClass473, 163940);
                    d8b.A01 = thd;
                    if (thd != null) {
                        u9x = (DMT) C273418w.A0D(d8b.A03);
                        d8b = d8b;
                        C24750yX.A0G(u9x, 0);
                        thd.A03 = u9x;
                    }
                    C24750yX.A0O("localStorageManager");
                    throw C0RU.createAndThrow();
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d8b;
            case 401:
                return new C48227MwR();
            case 402:
                DMU dmu = (DMU) C272118f.A01(82187);
                C24750yX.A0G(dmu, 1);
                CRA cra = new CRA();
                cra.A00 = dmu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C27443CvC c27443CvC = new C27443CvC();
                c27443CvC.A00 = cra;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27443CvC;
            case 403:
                return new C27841D9g();
            case 404:
                Context contextA0D3 = C18N.A0D();
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                C24750yX.A0G(interfaceC17960lNA0P, 2);
                C48302Myu c48302Myu = new C48302Myu();
                c48302Myu.A01 = interfaceC17960lNA0P;
                c48302Myu.A00 = EncryptedSharedPreferencesFactory.createEncryptedSharedPrefs(contextA0D3, "passkey_secret_manager");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c48302Myu;
            case 405:
                return new EbPasskeyAutoLinkJob();
            case 406:
                return new JewelDataProvider((FbUserSession) obj);
            case 407:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession, 0);
                Context contextA00 = FbInjector.A00();
                C22A c22a = (C22A) C1C7.A05(fbUserSession, 66213);
                C21y c21y = (C21y) C1C7.A05(fbUserSession, 82163);
                C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
                C27590CyB c27590CyB = (C27590CyB) C272118f.A01(82471);
                DMP dmp = (DMP) AbstractC272018e.A05(82235);
                DMR dmrA0a = AbstractC22359AkK.A0a();
                C26369CcL c26369CcL = (C26369CcL) AbstractC272018e.A05(82329);
                D9G d9g = (D9G) C1C7.A05(fbUserSession, 82198);
                C24750yX.A0F(contextA00);
                C18P.A1J(contextA00, c22a);
                AbstractC93764aE.A14(c30851Pw, c27590CyB, dmp);
                C24750yX.A0G(c26369CcL, 9);
                AutoBackupRestoreManager autoBackupRestoreManager = new AutoBackupRestoreManager();
                autoBackupRestoreManager.A00 = contextA00;
                autoBackupRestoreManager.A02 = fbUserSession;
                autoBackupRestoreManager.A01 = c22a;
                autoBackupRestoreManager.A09 = c21y;
                autoBackupRestoreManager.A03 = c30851Pw;
                autoBackupRestoreManager.A06 = c27590CyB;
                autoBackupRestoreManager.A05 = dmp;
                autoBackupRestoreManager.A08 = dmrA0a;
                autoBackupRestoreManager.A04 = c26369CcL;
                autoBackupRestoreManager.A07 = d9g;
                autoBackupRestoreManager.A0A = AbstractC22352AkD.A10(CK7.A03);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return autoBackupRestoreManager;
            case 408:
                C22A c22a2 = (C22A) C1C7.A05(AbstractC165617oR.A0i(obj), 66213);
                C30851Pw c30851Pw2 = (C30851Pw) C272118f.A01(114698);
                C27590CyB c27590CyB2 = (C27590CyB) C272118f.A01(82471);
                DMS dms = (DMS) AbstractC272018e.A05(82236);
                AbstractC22363AkO.A1U(c22a2, c30851Pw2, c27590CyB2, dms);
                AutoBackupSetupManager autoBackupSetupManager = new AutoBackupSetupManager();
                autoBackupSetupManager.A00 = c22a2;
                autoBackupSetupManager.A01 = c30851Pw2;
                autoBackupSetupManager.A03 = c27590CyB2;
                autoBackupSetupManager.A02 = dms;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return autoBackupSetupManager;
            case 409:
                return new C26369CcL();
            case 410:
                FbUserSession fbUserSessionA0A9 = AbstractC93764aE.A0A(obj);
                CST cst = new CST();
                cst.A00 = fbUserSessionA0A9;
                cst.A01 = AbstractC29061Hl.A02(fbUserSessionA0A9, 65700);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cst;
            case 411:
                FbUserSession fbUserSessionA0A10 = AbstractC93764aE.A0A(obj);
                InteropAppRepository interopAppRepository = new InteropAppRepository();
                interopAppRepository.A00 = fbUserSessionA0A10;
                interopAppRepository.A01 = AbstractC29061Hl.A02(fbUserSessionA0A10, 82333);
                C0VW c0vwA00 = AbstractC07270Ab.A00(C17700kr.A00);
                interopAppRepository.A04 = c0vwA00;
                interopAppRepository.A05 = AbstractC22356AkH.A12(c0vwA00);
                C43121ut c43121utA002 = AbstractC43111us.A00(C0RG.A00, 0);
                interopAppRepository.A02 = c43121utA002;
                interopAppRepository.A03 = AbstractC07450Ay.A03(c43121utA002);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return interopAppRepository;
            case 412:
                return new CBS(AbstractC22362AkN.A0l(obj));
            case 413:
                AnonymousClass473 anonymousClass473A0V4 = AbstractC165647oU.A0V(obj);
                CuckooApiManager cuckooApiManager = new CuckooApiManager();
                cuckooApiManager.A02 = AbstractC29061Hl.A02(anonymousClass473A0V4, 82332);
                cuckooApiManager.A01 = AbstractC29061Hl.A02(anonymousClass473A0V4, 81934);
                cuckooApiManager.A00 = AbstractC22354AkF.A0N();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cuckooApiManager;
            case 414:
                FbUserSession fbUserSessionA0A11 = AbstractC93764aE.A0A(obj);
                CIN cin = new CIN();
                cin.A00 = fbUserSessionA0A11;
                cin.A01 = C18N.A0L();
                cin.A04 = C273318u.A00(82336);
                cin.A03 = C273318u.A00(67718);
                cin.A02 = C273318u.A00(82335);
                cin.A06 = new ConcurrentHashMap();
                cin.A05 = C18N.A10();
                C43081up c43081upA10 = AbstractC93754aD.A10();
                cin.A07 = c43081upA10;
                AbstractC42681u7.A02(null, null, new C22458Aly(cin, null, 42), c43081upA10, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cin;
            case 415:
                return new C27764D2z();
            case 416:
                return new C27447CvG();
            case 417:
                FbUserSession fbUserSessionA0A12 = AbstractC93764aE.A0A(obj);
                CIM cim = new CIM();
                cim.A00 = fbUserSessionA0A12;
                cim.A01 = AbstractC29061Hl.A02(fbUserSessionA0A12, 82334);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cim;
            case 418:
                C48227MwR c48227MwR = (C48227MwR) AbstractC272018e.A05(82321);
                C24750yX.A0G(c48227MwR, 1);
                GoogleAuthController googleAuthController = new GoogleAuthController();
                googleAuthController.A01 = c48227MwR;
                googleAuthController.A03 = AbstractC43111us.A00(C0RG.A00, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return googleAuthController;
            case 419:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession2, 1);
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = new ThirdPartyAppsSettingsRepository();
                thirdPartyAppsSettingsRepository.A02 = fbUserSession2;
                thirdPartyAppsSettingsRepository.A03 = AbstractC29061Hl.A02(fbUserSession2, 82333);
                thirdPartyAppsSettingsRepository.A04 = AbstractC29061Hl.A02(fbUserSession2, 66145);
                C0VW c0vwA10 = AbstractC22352AkD.A10(C18N.A0g());
                thirdPartyAppsSettingsRepository.A0D = c0vwA10;
                C0VW c0vwA002 = AbstractC07270Ab.A00(C17700kr.A00);
                thirdPartyAppsSettingsRepository.A0C = c0vwA002;
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                thirdPartyAppsSettingsRepository.A01 = mutableLiveDataA0A;
                thirdPartyAppsSettingsRepository.A00 = mutableLiveDataA0A;
                thirdPartyAppsSettingsRepository.A0F = AbstractC22352AkD.A0z(c0vwA10);
                thirdPartyAppsSettingsRepository.A0E = AbstractC22352AkD.A0z(c0vwA002);
                thirdPartyAppsSettingsRepository.A0A = C05A.A0E();
                thirdPartyAppsSettingsRepository.A06 = CJN.A03;
                thirdPartyAppsSettingsRepository.A05 = new BTL((Object) null, (String) null, 3, true);
                thirdPartyAppsSettingsRepository.A08 = new C22497Amb(thirdPartyAppsSettingsRepository, 3);
                thirdPartyAppsSettingsRepository.A07 = new C22497Amb(thirdPartyAppsSettingsRepository, 2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return thirdPartyAppsSettingsRepository;
            case 420:
                return new D4L();
            case 421:
                return new D4M();
            case 422:
                return new C3M4();
            case 423:
                AnonymousClass473 anonymousClass473A0V5 = AbstractC165647oU.A0V(obj);
                AnonymousClass533 anonymousClass533 = new AnonymousClass533();
                anonymousClass533.A01 = AbstractC29061Hl.A02(anonymousClass473A0V5, 82344);
                anonymousClass533.A00 = C273318u.A00(67975);
                C0VW c0vwA003 = AbstractC07270Ab.A00(C17700kr.A00);
                anonymousClass533.A03 = c0vwA003;
                anonymousClass533.A02 = AbstractC22352AkD.A10(C18N.A0g());
                C0WF c0wfA02 = c0vwA003;
                if (C18N.A1X(AbstractC165617oR.A0Q(anonymousClass533.A00), 72343535780636675L)) {
                    C22440Alf c22440AlfA00 = C22440Alf.A00(anonymousClass533, c0vwA003, 14);
                    c0wfA02 = AbstractC07350Aj.A02(((CWG) C273418w.A0D(anonymousClass533.A01)).A00((List) c0vwA003.getValue()), AbstractC93754aD.A10(), c22440AlfA00, C07320Ag.A00);
                }
                anonymousClass533.A04 = c0wfA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return anonymousClass533;
            case 424:
                FbUserSession fbUserSessionA0A13 = AbstractC93764aE.A0A(obj);
                CWG cwg = new CWG();
                cwg.A00 = fbUserSessionA0A13;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwg;
            case 425:
                C4GJ c4gjA0l = AbstractC22362AkN.A0l(obj);
                C24750yX.A0G(c4gjA0l, 1);
                CBR cbr = new CBR(c4gjA0l);
                C26064CQh c26064CQh = new C26064CQh();
                c26064CQh.A00 = cbr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26064CQh;
            case 426:
                return new C65352xc();
            case 427:
                return new C27494Cw4();
            case 428:
                return new C27576Cxu();
            case 429:
                return new D9J();
            case 430:
                return new DA3();
            case 431:
                return new D9Z();
            case 432:
                return new D8F();
            case 433:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                CU9 cu9 = new CU9();
                cu9.A00 = c1AeA0D3;
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D3.A00.A00;
                cu9.A02 = C273318u.A03(interfaceC76673fl2, 101283);
                cu9.A03 = C273318u.A03(interfaceC76673fl2, 67082);
                cu9.A01 = AbstractC22354AkF.A0C();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cu9;
            case 434:
                return new C27763D2y();
            case 435:
                return new D0W();
            case 436:
                return new D3L();
            case 437:
                FbUserSession fbUserSessionA0A14 = AbstractC93764aE.A0A(obj);
                C27024Cna c27024Cna = new C27024Cna();
                c27024Cna.A00 = fbUserSessionA0A14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27024Cna;
            case 438:
                return new C27448CvH();
            case 439:
                return new C26410Cd1();
            case 440:
                return new C26902ClR();
            case 441:
                return new C27402CuP();
            case 442:
                return new C27747D2i();
            case 443:
                return new C26411Cd2();
            case 444:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                CTQ ctq = new CTQ();
                ctq.A00 = c1AeA0D4;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D4.A00.A00;
                ctq.A01 = (C36341hb) AbstractC272018e.A09(interfaceC76673fl3, 67996);
                ctq.A02 = (MigColorScheme) AbstractC272018e.A09(interfaceC76673fl3, 66203);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ctq;
            case 445:
                return new C27141CpX();
            case 446:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                C26108CSb c26108CSb = new C26108CSb();
                c26108CSb.A01 = c1AeA0D5;
                c26108CSb.A00 = (Context) AbstractC93744aC.A0f(c1AeA0D5, 66026);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26108CSb;
            case 447:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                C26185CWt c26185CWt = new C26185CWt();
                c26185CWt.A00 = contextA0C;
                c26185CWt.A01 = C273518x.A00(16397);
                c26185CWt.A02 = AnonymousClass001.A0x();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26185CWt;
            case 448:
                return new C27688Czx();
            case 449:
                return new C27502CwF();
            case 450:
                return new C26389Ccf();
            case 451:
                return new C26384Cca();
            case 452:
                return new Cr1();
            case 453:
                return new C27349Ct9();
            case 454:
                return new C26383CcZ();
            case 455:
                return new C26391Cch();
            case 456:
                return new C26394Cck();
            case 457:
                return new C26385Ccb();
            case 458:
                return new C26387Ccd();
            case 459:
                return new C26390Ccg();
            case 460:
                return new C27279Crs();
            case 461:
                return new C26393Ccj();
            case 462:
                return new C26388Cce();
            case 463:
                return new C26392Cci();
            case 464:
                return new C26386Ccc();
            case 465:
                return BPL.A00(obj);
            case 466:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                CTg cTg = new CTg();
                cTg.A00 = contextA0C2;
                cTg.A01 = C273518x.A00(16437);
                cTg.A02 = C273518x.A00(16397);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cTg;
            case 467:
                return new D8L();
            case 468:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                CYZ cyz = new CYZ();
                cyz.A04 = C27791Ba.A00(contextA0C3, 82386);
                cyz.A03 = AbstractC22354AkF.A0F();
                cyz.A02 = AbstractC22352AkD.A0A();
                cyz.A01 = AbstractC22352AkD.A0B(C18N.A0g());
                cyz.A05 = new C120855mo();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cyz;
            case 469:
                FbUserSession fbUserSessionA0A15 = AbstractC93764aE.A0A(obj);
                CT4 ct4 = new CT4();
                ct4.A00 = fbUserSessionA0A15;
                ct4.A01 = AbstractC165607oQ.A0K();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ct4;
            case 470:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                CWI cwi = new CWI();
                cwi.A00 = C273318u.A01(contextA0C4, 65696);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwi;
            case 471:
                return new C27690Czz();
            case 472:
                return new C27111Cp2();
            case 473:
                return new C41107JcG();
            case 474:
                return new C26463Cdx();
            case 475:
                return new GEY();
            case 476:
                return new C27566Cxk();
            case 477:
                return new C26307CbG();
            case 478:
                return new C28075DKu();
            case 479:
                return new C26308CbH();
            case 480:
                return new C27619Cyk();
            case 481:
                return new C28055DKa();
            case 482:
                return new C28056DKb();
            case 483:
                return AbstractC272018e.A05(82401);
            case 484:
                return AbstractC272018e.A05(82402);
            case 485:
                return new D32();
            case 486:
                AnonymousClass473 anonymousClass473A0V6 = AbstractC165647oU.A0V(obj);
                C26079CQw c26079CQw = new C26079CQw();
                c26079CQw.A00 = AbstractC29061Hl.A02(anonymousClass473A0V6, 65699);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26079CQw;
            case 487:
                return new C113205Sr((FbUserSession) obj);
            case 488:
                FbUserSession fbUserSessionA0A16 = AbstractC93764aE.A0A(obj);
                C22607AoR c22607AoR = new C22607AoR();
                c22607AoR.A00 = fbUserSessionA0A16;
                c22607AoR.A01 = AnonymousClass016.A00(C0RG.A00, C29675DwU.A00(c22607AoR, 3));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c22607AoR;
            case 489:
                return new C27399CuM();
            case 490:
                CU4 cu4 = new CU4();
                cu4.A01 = AbstractC93734aB.A0d();
                cu4.A02 = C273318u.A00(82412);
                cu4.A03 = C273318u.A00(82411);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cu4;
            case 491:
                return new D0r();
            case 492:
                return new C27523Cwf();
            case 493:
                return new C26474Ce9();
            case 494:
                C26112CSg c26112CSg = new C26112CSg();
                c26112CSg.A01 = AbstractC22354AkF.A0B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26112CSg;
            case 495:
                return new C34307GHl();
            case 496:
                return new C121655o7();
            case 497:
                return new D3F();
            case 498:
                return new C27594CyF();
            case 499:
                return new C27470Cve();
            case 500:
                return new C22693Apt((FbUserSession) obj);
            case 501:
                return new C27427Cuu();
            case 502:
                return new C48253My5();
            case 503:
                return new C27614Cyd();
            case 504:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                HT1 ht1 = (HT1) C272118f.A01(65574);
                C2NL c2nl = (C2NL) C272118f.A01(16776);
                InterfaceC17960lN interfaceC17960lNA0P2 = C18P.A0P();
                AbstractC93764aE.A0k(2, ht1, c2nl, interfaceC17960lNA0P2);
                CUC cuc = new CUC();
                cuc.A02 = ht1;
                cuc.A03 = c2nl;
                cuc.A00 = interfaceC17960lNA0P2;
                cuc.A01 = c1AeA0D6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cuc;
            case 505:
                return AbstractC272018e.A05(82424);
            case 506:
                return new C27439Cv8();
            case 507:
                return new D02();
            case 508:
                return new C26304CbD();
            case 509:
                return AbstractC46065LpE.A00();
            case 510:
                return AbstractC46065LpE.A01(c45u);
            case 511:
                return new C3JH();
            case 512:
                return new CAj(AbstractC22362AkN.A0l(obj));
            case 513:
                return new C122585pq(AbstractC22362AkN.A0l(obj));
            case 514:
                return new CBC(AbstractC22362AkN.A0l(obj));
            case 515:
                return new CB6(AbstractC22362AkN.A0l(obj));
            case 516:
                return new C56577SIr(AbstractC22362AkN.A0l(obj));
            case 517:
                return new CBP(AbstractC22362AkN.A0l(obj));
            case 518:
                return new CBB(AbstractC22362AkN.A0l(obj));
            case 519:
                return new C25732CAw(AbstractC22362AkN.A0l(obj));
            case 520:
                return new F84(AbstractC22362AkN.A0l(obj));
            case 521:
                return new G6O();
            case 522:
                return BPG.A00(c45u);
            case 523:
                return new C26797Cji();
            case 524:
                return new C27563Cxd();
            case 525:
                return new D04();
            case 526:
                return new C27390CuD();
            case 527:
                return new C27798D4t();
            case 528:
                return new C27524Cwg();
            case 529:
                return new C1086158i();
            case 530:
                C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                C27302CsH c27302CsH = new C27302CsH();
                c27302CsH.A00 = c1AeA0D7;
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D7.A00.A00;
                c27302CsH.A03 = C273318u.A03(interfaceC76673fl4, 83111);
                c27302CsH.A04 = C273318u.A03(interfaceC76673fl4, 83117);
                c27302CsH.A02 = C273318u.A03(interfaceC76673fl4, 83110);
                c27302CsH.A01 = C273318u.A03(interfaceC76673fl4, 83113);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27302CsH;
            case 531:
                return new C26772CjJ();
            case 532:
                C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                C26118CSp c26118CSp = new C26118CSp();
                c26118CSp.A00 = c1AeA0D8;
                c26118CSp.A01 = AbstractC165647oU.A0L(c1AeA0D8, 68195);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26118CSp;
            case 533:
                return new C120075lL(AbstractC93764aE.A0D(c45u));
            case 534:
                FbUserSession fbUserSessionA0A17 = AbstractC93764aE.A0A(obj);
                CXT cxt = new CXT();
                cxt.A01 = fbUserSessionA0A17;
                cxt.A03 = C273518x.A00(68619);
                cxt.A04 = AbstractC29061Hl.A02(fbUserSessionA0A17, 99766);
                cxt.A02 = AbstractC93734aB.A0W();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cxt;
            case 535:
                FbUserSession fbUserSessionA0A18 = AbstractC93764aE.A0A(obj);
                D9E d9e = new D9E();
                d9e.A06 = fbUserSessionA0A18;
                d9e.A07 = AbstractC22354AkF.A0F();
                d9e.A0A = AbstractC22354AkF.A0A();
                d9e.A03 = AbstractC22352AkD.A0B(C17700kr.A00);
                d9e.A04 = AbstractC22352AkD.A0B(AnonymousClass001.A0t());
                d9e.A0F = AnonymousClass001.A0t();
                d9e.A05 = AbstractC22352AkD.A0B(CKC.A05);
                d9e.A01 = AbstractC22352AkD.A0B(EnumC25947CKt.A02);
                d9e.A08 = AbstractC29061Hl.A02(fbUserSessionA0A18, 82318);
                d9e.A09 = C273518x.A00(82306);
                d9e.A0B = C273518x.A00(66081);
                d9e.A02 = AbstractC22352AkD.A0B(EnumC25923CJv.A03);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d9e;
            case 536:
                return new C34240GEj();
            case 537:
                return new C26494CeT();
            case 538:
                FbUserSession fbUserSessionA0A19 = AbstractC93764aE.A0A(obj);
                C27610CyY c27610CyY = new C27610CyY();
                c27610CyY.A00 = fbUserSessionA0A19;
                c27610CyY.A01 = C273318u.A00(82459);
                c27610CyY.A05 = new C27052Co3(c27610CyY);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27610CyY;
            case 539:
                return new C27761D2w();
            case 540:
                FbUserSession fbUserSessionA0A20 = AbstractC93764aE.A0A(obj);
                CWK cwk = new CWK();
                cwk.A00 = fbUserSessionA0A20;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwk;
            case 541:
                return new C209929yn();
            case 542:
                return new C26489CeO();
            case 543:
                return "MESSENGER_INTERFACE";
            case 544:
                FbUserSession fbUserSessionA0A21 = AbstractC93764aE.A0A(obj);
                C27515CwX c27515CwX = new C27515CwX();
                c27515CwX.A00 = fbUserSessionA0A21;
                c27515CwX.A01 = AbstractC165607oQ.A0K();
                c27515CwX.A02 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27515CwX;
            case 545:
                FbUserSession fbUserSessionA0A22 = AbstractC93764aE.A0A(obj);
                C27514CwW c27514CwW = new C27514CwW();
                c27514CwW.A00 = fbUserSessionA0A22;
                c27514CwW.A01 = AbstractC165607oQ.A0K();
                c27514CwW.A02 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27514CwW;
            case 546:
                return new C209049we((FbUserSession) obj);
            case 547:
                FbUserSession fbUserSessionA0A23 = AbstractC93764aE.A0A(obj);
                C26180CWl c26180CWl = new C26180CWl();
                c26180CWl.A00 = fbUserSessionA0A23;
                c26180CWl.A01 = AbstractC165607oQ.A0K();
                c26180CWl.A02 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26180CWl;
            case 548:
                return new C97Q((FbUserSession) obj);
            case 549:
                return new C27676Czl();
            case 550:
                return new C26827CkC();
            case 551:
                return new C27590CyB();
            case 552:
                return new F80(AbstractC22362AkN.A0l(obj));
            case 553:
                C1Ae c1AeA0D9 = AbstractC93764aE.A0D(c45u);
                GDQ gdq = new GDQ();
                gdq.A01 = c1AeA0D9;
                gdq.A00 = (HTL) AbstractC93744aC.A0f(c1AeA0D9, 417);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gdq;
            case 554:
                DHT dht = new DHT();
                dht.A02 = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
                dht.A03 = (C5LB) AbstractC272018e.A05(49277);
                dht.A00 = FbInjector.A00();
                dht.A01 = (FbUserSession) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dht;
            case 555:
                return new C22695Apv(AbstractC93764aE.A0D(c45u));
            case 556:
                CTX ctx = new CTX();
                ctx.A00 = C18N.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ctx;
            case 557:
                return new C26491CeQ();
            case 558:
                C1Ae c1AeA0D10 = AbstractC93764aE.A0D(c45u);
                C26176CWc c26176CWc = new C26176CWc();
                c26176CWc.A00 = c1AeA0D10;
                c26176CWc.A01 = AbstractC165647oU.A0L(c1AeA0D10, 114961);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26176CWc;
            case 559:
                return new CBL(AbstractC22362AkN.A0l(obj));
            case 560:
                return new BackgroundAccountNotifNuxQueryHelper();
            case 561:
                return new C81343q8((FbUserSession) obj);
            case 562:
                return new C27290Cs4();
            case 563:
                return new C27330Cso();
            case 564:
                FbUserSession fbUserSessionA0A24 = AbstractC93764aE.A0A(obj);
                NoteEasterEggManager noteEasterEggManager = new NoteEasterEggManager();
                noteEasterEggManager.A00 = fbUserSessionA0A24;
                noteEasterEggManager.A02 = C17700kr.A00;
                noteEasterEggManager.A01 = new Object();
                noteEasterEggManager.A03 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return noteEasterEggManager;
            case 565:
                return new C26760Cj7();
            case 566:
                return new D4G();
            case 567:
                return new C26823Ck8();
            case 568:
                return new C22620Aog();
            case 569:
                return new D9H();
            case 570:
                return new D5P();
            case 571:
                AbstractC90674Kz abstractC90674Kz = (AbstractC90674Kz) obj;
                C24750yX.A0G(abstractC90674Kz, 0);
                return abstractC90674Kz.A00(82489);
            case 572:
                return new DLC();
            case 573:
                return new DLB();
            case 574:
                return new EmojiPongLoadAvatarJob();
            case 575:
                return new C26912Clb();
            case 576:
                return new C26890ClE();
            case 577:
                return new C27400CuN();
            case 578:
                return new MessengerSupervisionScreenTimeTracker();
            case 579:
                return new C477828k((FbUserSession) obj);
            case 580:
                return new C21D((FbUserSession) obj);
            case 581:
                FbUserSession fbUserSessionA0A25 = AbstractC93764aE.A0A(obj);
                C4B c4b = new C4B(fbUserSessionA0A25);
                c4b.A00 = fbUserSessionA0A25;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4b;
            case 582:
                return new C37371jP();
            case 583:
                return new C27754D2p();
            case 584:
                return new C37611jp();
            case 585:
                return new C22583Ao2();
            case 586:
                return new C27565Cxi();
            case 587:
                return new DAB();
            case 588:
                return new D0X();
            case 589:
                return new C26406Ccx();
            case 590:
                return new C26405Ccw();
            case 591:
                Context contextA0C5 = AbstractC165647oU.A0C(obj);
                C124375tN c124375tN = new C124375tN();
                c124375tN.A00 = contextA0C5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c124375tN;
            case 592:
                return new C22833AsR();
            case 593:
                return G8N.A00();
            case 594:
                return new C26979Cmh();
            case 595:
                return new C22813As7();
            case 596:
                return new D8J();
            case 597:
                return new C27428Cuv();
            case 598:
                return new C27749D2k();
            case 599:
                return new CBK(AbstractC22362AkN.A0l(obj));
            case 600:
                return new C27848D9r();
            case 601:
                return AbstractC154347Iv.A00(c45u);
            case 602:
                return new C27264Crc();
            case 603:
                return new C26750Cix();
            case 604:
                FbUserSession fbUserSessionA0A26 = AbstractC93764aE.A0A(obj);
                CWU cwu = new CWU();
                cwu.A00 = fbUserSessionA0A26;
                cwu.A01 = C18N.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwu;
            case 605:
                return new C27641CzB();
            case 606:
                return new C27675Czk();
            case 607:
                FbUserSession fbUserSessionA0A27 = AbstractC93764aE.A0A(obj);
                CWw cWw = new CWw();
                cWw.A00 = fbUserSessionA0A27;
                cWw.A02 = (UgcAiBotPickerFetchService) AbstractC272018e.A05(82666);
                cWw.A01 = (UgcAiBotPickerFetchSectionService) AbstractC272018e.A05(82665);
                cWw.A03 = (UgcAiBotSearchService) AbstractC272018e.A05(82667);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cWw;
            case 608:
                return new C27821D5x();
            case 609:
                return new C27589CyA();
            case 610:
                return AbstractC31715ErG.A00(obj);
            case 611:
                return new C27462CvW();
            case 612:
                return new C41593Jk9();
            case 613:
                return new DAU();
            case 614:
                return new D3p();
            case 615:
                C1Ae c1AeA0D11 = AbstractC93764aE.A0D(c45u);
                CYL cyl = new CYL();
                cyl.A00 = c1AeA0D11;
                cyl.A01 = C18N.A0L();
                cyl.A02 = AbstractC165647oU.A0L(c1AeA0D11, 65552);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cyl;
            case 616:
                FbUserSession fbUserSessionA0A28 = AbstractC93764aE.A0A(obj);
                C27221Cqq c27221Cqq = new C27221Cqq();
                c27221Cqq.A00 = fbUserSessionA0A28;
                c27221Cqq.A01 = AbstractC165607oQ.A0K();
                c27221Cqq.A02 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27221Cqq;
            case 617:
                return new C27230Cqz();
            case 618:
                return new C27751D2m();
            case 619:
                return new C5S9();
            case 620:
                return new C26237CZv();
            case 621:
                return new C22646Ap8();
            case 622:
                FbUserSession fbUserSessionA0A29 = AbstractC93764aE.A0A(obj);
                CS5 cs5 = new CS5();
                cs5.A00 = fbUserSessionA0A29;
                cs5.A01 = AnonymousClass016.A00(C0RG.A0C, new C50366OOc(cs5, 12));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cs5;
            case 623:
                FbUserSession fbUserSessionA0A30 = AbstractC93764aE.A0A(obj);
                AvatarStickerArtifactoMediator avatarStickerArtifactoMediator = new AvatarStickerArtifactoMediator();
                avatarStickerArtifactoMediator.A03 = C273318u.A00(82540);
                avatarStickerArtifactoMediator.A02 = AbstractC93754aD.A0Q(99300);
                avatarStickerArtifactoMediator.A04 = ((FbUserSessionImpl) fbUserSessionA0A30).A00;
                C273418w.A0G(avatarStickerArtifactoMediator.A03);
                avatarStickerArtifactoMediator.A00 = new C27601CyO(fbUserSessionA0A30);
                C273418w.A0G(avatarStickerArtifactoMediator.A03);
                avatarStickerArtifactoMediator.A01 = new C27601CyO(fbUserSessionA0A30);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return avatarStickerArtifactoMediator;
            case 624:
                return new CZu();
            case 625:
                Context contextA0C6 = AbstractC165647oU.A0C(obj);
                CS4 cs4 = new CS4();
                cs4.A00 = contextA0C6;
                cs4.A01 = AnonymousClass016.A00(C0RG.A0C, new C50366OOc(cs4, 8));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cs4;
            case 626:
                Context contextA0C7 = AbstractC165647oU.A0C(obj);
                C27482Cvr c27482Cvr = new C27482Cvr();
                c27482Cvr.A00 = C273318u.A00(82544);
                c27482Cvr.A01 = C27791Ba.A00(contextA0C7, 82545);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27482Cvr;
            case 627:
                return new C27580Cxy();
            case 628:
                return new C26799Cjk();
            case 629:
                return new C34366GKc();
            case 630:
                return BPI.A00(c45u);
            case 631:
                return new C22937Au9();
            case 632:
                return new Cx1();
            case 633:
                return G37.A00(c45u);
            case 634:
                return new C124505tc();
            case 635:
                return new D03();
            case 636:
                return new D0K();
            case 637:
                return new GGG();
            case 638:
                C1Ae c1AeA0D12 = AbstractC93764aE.A0D(c45u);
                CVF cvf = new CVF();
                cvf.A01 = c1AeA0D12;
                cvf.A04 = C273518x.A00(65894);
                cvf.A03 = AbstractC165647oU.A0L(c1AeA0D12, 488);
                cvf.A02 = AbstractC22354AkF.A0F();
                cvf.A00 = AbstractC22352AkD.A0A();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cvf;
            case 639:
                Context contextA0C8 = AbstractC165647oU.A0C(obj);
                C27525Cwh c27525Cwh = new C27525Cwh();
                c27525Cwh.A00 = contextA0C8;
                c27525Cwh.A01 = AbstractC93754aD.A0Y(contextA0C8);
                c27525Cwh.A02 = (HT1) C272118f.A01(65574);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27525Cwh;
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT /* 640 */:
                C1Ae c1AeA0D13 = AbstractC93764aE.A0D(c45u);
                CTE cte = new CTE();
                cte.A00 = c1AeA0D13;
                cte.A02 = AbstractC165647oU.A0L(c1AeA0D13, 488);
                cte.A01 = AbstractC22354AkF.A0F();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cte;
            case 641:
                return new D07();
            case 642:
                return new D06();
            case 643:
                return G38.A00(c45u);
            case 644:
                return new D05();
            case 645:
                FbUserSession fbUserSessionA0A31 = AbstractC93764aE.A0A(obj);
                CTF ctf = new CTF();
                ctf.A00 = fbUserSessionA0A31;
                ctf.A02 = AbstractC165607oQ.A0K();
                ctf.A01 = C273518x.A00(82564);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ctf;
            case 646:
                FbUserSession fbUserSessionA0A32 = AbstractC93764aE.A0A(obj);
                CSH csh = new CSH();
                csh.A00 = fbUserSessionA0A32;
                csh.A01 = AbstractC29061Hl.A02(fbUserSessionA0A32, 82565);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csh;
            case 647:
                return new ManageAiMemoryService();
            case 648:
                return new C27441CvA();
            case 649:
                AbstractC272018e.A0E(49419);
                C271918d c271918d = new C271918d((InterfaceC76673fl) null, 66026);
                AbstractC93744aC.A17((Context) c271918d.get());
                new C271918d((InterfaceC76673fl) null, 115286).get();
                c271918d.get();
                throw new UnsupportedOperationException(AbstractC36434HSp.A00(34));
            case 650:
                C1Ae c1AeA0D14 = AbstractC93764aE.A0D(c45u);
                CWy cWy = new CWy();
                cWy.A01 = c1AeA0D14;
                Context context = (Context) AbstractC93744aC.A0f(c1AeA0D14, 66026);
                cWy.A00 = context;
                cWy.A03 = C27791Ba.A00(context, 68269);
                cWy.A02 = C27791Ba.A00(context, 131209);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cWy;
            case 651:
                return new C27689Czy();
            case 652:
                return new C22651ApD();
            case 653:
                FbUserSession fbUserSessionA0A33 = AbstractC93764aE.A0A(obj);
                C27352CtE c27352CtE = new C27352CtE();
                c27352CtE.A00 = fbUserSessionA0A33;
                c27352CtE.A04 = C273518x.A00(82645);
                c27352CtE.A03 = C273318u.A00(82649);
                c27352CtE.A01 = AbstractC29061Hl.A02(fbUserSessionA0A33, 82633);
                c27352CtE.A02 = AbstractC29061Hl.A02(fbUserSessionA0A33, 82576);
                c27352CtE.A06 = new ConcurrentHashMap();
                C0VW c0vwA004 = AbstractC07270Ab.A00(C17700kr.A00);
                c27352CtE.A07 = c0vwA004;
                c27352CtE.A08 = c0vwA004;
                Context contextA002 = FbInjector.A00();
                AbstractC272018e.A05(101085);
                c27352CtE.A05 = new C148406vx(contextA002);
                C22429AlT.A0D(c27352CtE, AbstractC93754aD.A10(), 33);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27352CtE;
            case 654:
                FbUserSession fbUserSessionA0A34 = AbstractC93764aE.A0A(obj);
                PoseRepository poseRepository = new PoseRepository();
                poseRepository.A00 = fbUserSessionA0A34;
                poseRepository.A03 = C273518x.A00(82645);
                poseRepository.A02 = C273318u.A00(82650);
                poseRepository.A01 = AbstractC29061Hl.A02(fbUserSessionA0A34, 82633);
                poseRepository.A05 = AnonymousClass016.A00(C0RG.A0C, new C22396Akw(poseRepository, 17));
                poseRepository.A04 = ((FbUserSessionImpl) fbUserSessionA0A34).A00;
                C0VW c0vwA005 = AbstractC07270Ab.A00(C17700kr.A00);
                poseRepository.A06 = c0vwA005;
                poseRepository.A07 = c0vwA005;
                C22429AlT.A0D(poseRepository, AbstractC93754aD.A10(), 35);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return poseRepository;
            case 655:
                FbUserSession fbUserSessionA0A35 = AbstractC93764aE.A0A(obj);
                AvatarDetailConfigRepository avatarDetailConfigRepository = new AvatarDetailConfigRepository();
                avatarDetailConfigRepository.A00 = fbUserSessionA0A35;
                avatarDetailConfigRepository.A02 = AbstractC29061Hl.A02(fbUserSessionA0A35, 82576);
                avatarDetailConfigRepository.A04 = AbstractC29061Hl.A02(fbUserSessionA0A35, 82574);
                avatarDetailConfigRepository.A03 = AbstractC29061Hl.A02(fbUserSessionA0A35, 82573);
                avatarDetailConfigRepository.A01 = C273318u.A00(82648);
                avatarDetailConfigRepository.A05 = new ConcurrentHashMap();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return avatarDetailConfigRepository;
            case 656:
                return BPH.A00(obj);
            case 657:
                FbUserSession fbUserSessionA0A36 = AbstractC93764aE.A0A(obj);
                CSC csc = new CSC();
                csc.A00 = fbUserSessionA0A36;
                csc.A01 = AnonymousClass016.A00(C0RG.A0C, new C22396Akw(csc, 18));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csc;
            case 658:
                FbUserSession fbUserSessionA0A37 = AbstractC93764aE.A0A(obj);
                CT1 ct1 = new CT1();
                ct1.A00 = fbUserSessionA0A37;
                ct1.A01 = AbstractC29061Hl.A02(fbUserSessionA0A37, 65699);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ct1;
            case 659:
                FbUserSession fbUserSessionA0A38 = AbstractC93764aE.A0A(obj);
                CWP cwp = new CWP();
                cwp.A00 = fbUserSessionA0A38;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwp;
            case 660:
                return new DMv();
            case 661:
                return new C28123DMy();
            case 662:
                return new C35119Gkt();
            case 663:
                return new AiVoiceSettingFetchAndMutateService();
            case 664:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession3, 1);
                C26198CYe c26198CYe = new C26198CYe();
                c26198CYe.A00 = fbUserSession3;
                C0VW c0vwA16 = AbstractC22357AkI.A16(true);
                c26198CYe.A02 = c0vwA16;
                C0VW c0vwA006 = AbstractC07270Ab.A00(null);
                c26198CYe.A04 = c0vwA006;
                C0VW c0vwA007 = AbstractC07270Ab.A00(C17700kr.A00);
                c26198CYe.A05 = c0vwA007;
                C0VW c0vwA008 = AbstractC07270Ab.A00(C25867CHn.A00);
                c26198CYe.A03 = c0vwA008;
                c26198CYe.A06 = c0vwA16;
                c26198CYe.A08 = c0vwA006;
                c26198CYe.A09 = c0vwA007;
                c26198CYe.A07 = c0vwA008;
                c26198CYe.A01 = C273318u.A00(82583);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26198CYe;
            case 665:
                return new C5MJ();
            case 666:
                return new C120335lm();
            case 667:
                return new MetaAIDigestFetchService();
            case 668:
                return new UgcImmersiveColorScheme();
            case 669:
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession4, 1);
                StickerSuggestionsRepository stickerSuggestionsRepository = new StickerSuggestionsRepository();
                stickerSuggestionsRepository.A00 = fbUserSession4;
                stickerSuggestionsRepository.A03 = AbstractC43031uk.A04(true);
                stickerSuggestionsRepository.A01 = C273318u.A00(67870);
                stickerSuggestionsRepository.A02 = AnonymousClass016.A00(C0RG.A0C, new C22445All(stickerSuggestionsRepository, 29));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return stickerSuggestionsRepository;
            case 670:
                FbUserSession fbUserSession5 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession5, 1);
                C26186CWx c26186CWx = new C26186CWx();
                c26186CWx.A00 = fbUserSession5;
                c26186CWx.A01 = (AiBotCreationService) AbstractC272018e.A05(82619);
                c26186CWx.A02 = (AiBotEnhancedCreationService) AbstractC272018e.A05(82620);
                c26186CWx.A03 = AbstractC22352AkD.A10(new C23936BRn(null, null, null, null, null, null, C17700kr.A00, true));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26186CWx;
            case 671:
                FbUserSession fbUserSession6 = (FbUserSession) obj;
                C28061Ce c28061Ce = C27512CwT.A02;
                C24750yX.A0G(fbUserSession6, 1);
                C27512CwT c27512CwT = new C27512CwT();
                c27512CwT.A00 = fbUserSession6;
                c27512CwT.A01 = C18N.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27512CwT;
            case 672:
                return new CaB();
            case 673:
                return new C26363CcF();
            case 674:
                return new C27431Cuy();
            case 675:
                return new C26952CmG();
            case 676:
                return new C27150Cph();
            case 677:
                return new C27694D0d();
            case 678:
                return new C27236CrA();
            case 679:
                C1Ae c1AeA0D15 = AbstractC93764aE.A0D(c45u);
                CRP crp = new CRP();
                crp.A00 = c1AeA0D15;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return crp;
            case 680:
                C1Ae c1AeA0D16 = AbstractC93764aE.A0D(c45u);
                C3IN c3in = new C3IN();
                c3in.A00 = c1AeA0D16;
                c3in.A03 = C273518x.A00(284);
                c3in.A01 = AbstractC165647oU.A0L(c1AeA0D16, 66203);
                c3in.A02 = C273518x.A00(66149);
                c3in.A04 = new String[]{"UNSET_OR_UNRECOGNIZED_ENUM_VALUE", "COLOR_GRADIENT", "THEME", "THIRD_PARTY", "INTERACTIVE", "IGD_CHANNEL_CUSTOMIZED_THEME", "AI_AGENT", "AI_GENERATED_THEME", "AI_STUDIO_GENERATED_THEME", "AI_INTERACTIVE_THEME", "AI_INTERACTIVE_THEME_GENERATED", "MSGR_CUSTOM_THEME"};
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3in;
            case 681:
                return new C27522Cwe();
            case 682:
                C1Ae c1AeA0D17 = AbstractC93764aE.A0D(c45u);
                CXQ cxq = new CXQ();
                cxq.A00 = c1AeA0D17;
                cxq.A01 = AbstractC93734aB.A0W();
                cxq.A03 = C273518x.A00(100075);
                cxq.A02 = C273518x.A00(82593);
                InterfaceC76673fl interfaceC76673fl5 = c1AeA0D17.A00.A00;
                cxq.A04 = C273318u.A03(interfaceC76673fl5, 82603);
                cxq.A05 = C273318u.A03(interfaceC76673fl5, 67082);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cxq;
            case 683:
                return new C27199CqU();
            case 684:
                return new D4N();
            case 685:
                return new C147386u9();
            case 686:
                return new C27741D2c();
            case 687:
                FbUserSession fbUserSessionA0A39 = AbstractC93764aE.A0A(obj);
                CZ3 cz3 = new CZ3();
                cz3.A01 = fbUserSessionA0A39;
                cz3.A02 = AbstractC22354AkF.A0G();
                cz3.A00 = new LruCache(20);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cz3;
            case 688:
                FbUserSession fbUserSessionA0A40 = AbstractC93764aE.A0A(obj);
                C27840D9e c27840D9e = new C27840D9e();
                c27840D9e.A00 = fbUserSessionA0A40;
                c27840D9e.A05 = (AiBotImmersivePreviewFetchService) C1C7.A05(fbUserSessionA0A40, 82679);
                c27840D9e.A02 = AbstractC165607oQ.A0P();
                c27840D9e.A01 = AbstractC22354AkF.A0G();
                c27840D9e.A03 = AbstractC29061Hl.A02(fbUserSessionA0A40, 82613);
                c27840D9e.A0A = AbstractC165607oQ.A1B();
                c27840D9e.A09 = C18N.A10();
                c27840D9e.A08 = AnonymousClass001.A0t();
                c27840D9e.A07 = "";
                c27840D9e.A06 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27840D9e;
            case 689:
                FbUserSession fbUserSessionA0A41 = AbstractC93764aE.A0A(obj);
                AiBotImmersiveRepository aiBotImmersiveRepository = new AiBotImmersiveRepository();
                aiBotImmersiveRepository.A00 = fbUserSessionA0A41;
                aiBotImmersiveRepository.A01 = FbInjector.A00;
                aiBotImmersiveRepository.A05 = (AiBotImmersivePreviewFetchService) C1C7.A02(null, fbUserSessionA0A41, 82679);
                aiBotImmersiveRepository.A02 = AbstractC29061Hl.A02(fbUserSessionA0A41, 65769);
                aiBotImmersiveRepository.A04 = (CZ3) C1C7.A02(null, fbUserSessionA0A41, 82607);
                aiBotImmersiveRepository.A03 = AbstractC29061Hl.A02(fbUserSessionA0A41, 82613);
                aiBotImmersiveRepository.A06 = C18P.A0i();
                C0VW c0vwA102 = AbstractC22352AkD.A10(new BTP((E6D) null, (List) null, 7));
                aiBotImmersiveRepository.A0B = c0vwA102;
                aiBotImmersiveRepository.A0C = AbstractC22352AkD.A0z(c0vwA102);
                aiBotImmersiveRepository.A08 = AbstractC165607oQ.A1B();
                aiBotImmersiveRepository.A07 = C18N.A10();
                aiBotImmersiveRepository.A09 = AbstractC165607oQ.A1B();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return aiBotImmersiveRepository;
            case 690:
                return new C99364kY(AbstractC22362AkN.A0l(obj));
            case 691:
                FbUserSession fbUserSessionA0A42 = AbstractC93764aE.A0A(obj);
                CSA csa = new CSA();
                csa.A00 = fbUserSessionA0A42;
                csa.A01 = (AiBotRemixService) AbstractC272018e.A05(82612);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return csa;
            case 692:
                return new AiBotRemixService();
            case 693:
                return new C81093pf((FbUserSession) obj);
            case 694:
                FbUserSession fbUserSessionA0A43 = AbstractC93764aE.A0A(obj);
                C27862DAx c27862DAx = new C27862DAx();
                c27862DAx.A00 = fbUserSessionA0A43;
                c27862DAx.A01 = C29684Dwd.A00(C0RG.A0C, c27862DAx, 32);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27862DAx;
            case 695:
                return new C27430Cux();
            case 696:
                return new G6H();
            case 697:
                return new C146176s7();
            case 698:
                return new CAq(AbstractC22362AkN.A0l(obj));
            case 699:
                return new AiBotCreationService();
            case 700:
                return new AiBotEnhancedCreationService();
            default:
                return A00(i, i2, c45u, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A02(int i, int i2, C45U c45u, Object obj) {
        C5U c5u;
        switch (i) {
            case 217:
                return new C1087858z();
            case 218:
                return new C5E0();
            case 219:
                return new C5CY();
            case 220:
                return new C27796D4r();
            case 221:
                return new C48784Naw();
            case 222:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                C5U c5u2 = new C5U();
                c5u2.A00 = c1AeA0D;
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                c5u2.A02 = C273318u.A03(interfaceC76673fl, 66204);
                c5u2.A01 = C273318u.A03(interfaceC76673fl, 66427);
                c5u = c5u2;
                break;
            case 223:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                CVA cva = new CVA();
                cva.A00 = c1AeA0D2;
                cva.A04 = C273518x.A00(65574);
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D2.A00.A00;
                cva.A01 = C273318u.A03(interfaceC76673fl2, 66203);
                cva.A02 = C273318u.A03(interfaceC76673fl2, 101105);
                cva.A05 = C273318u.A03(interfaceC76673fl2, 101073);
                cva.A03 = C273518x.A00(67656);
                c5u = cva;
                break;
            case 224:
                return new Cf9();
            case 225:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                CVW cvw = new CVW();
                cvw.A02 = c1AeA0D3;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D3.A00.A00;
                cvw.A03 = C273318u.A03(interfaceC76673fl3, 66203);
                cvw.A04 = C273318u.A03(interfaceC76673fl3, 82143);
                c5u = cvw;
                break;
            case 226:
                return new Cf7();
            case 227:
                return new GGI();
            case 228:
                return new AnonymousClass645(AbstractC93764aE.A0D(c45u));
            case 229:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                C64F c64f = new C64F();
                c64f.A00 = AbstractC29061Hl.A02(anonymousClass473A0V, 100809);
                c5u = c64f;
                break;
            case 230:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                C26082CRa c26082CRa = new C26082CRa();
                c26082CRa.A00 = c1AeA0D4;
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D4.A00.A00;
                C273318u.A03(interfaceC76673fl4, 131782);
                C273318u.A03(interfaceC76673fl4, 98745);
                c5u = c26082CRa;
                break;
            case 231:
                return AbstractC154337Iu.A00(c45u);
            case 232:
                return new C30389EKx(AbstractC93764aE.A0D(c45u));
            case 233:
                return AbstractC154197Ig.A00(c45u);
            case 234:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                C26131CTc c26131CTc = new C26131CTc();
                c26131CTc.A00 = c1AeA0D5;
                c26131CTc.A01 = AbstractC165647oU.A0L(c1AeA0D5, 66026);
                c26131CTc.A02 = C273518x.A00(101306);
                c5u = c26131CTc;
                break;
            case 235:
                return AbstractC93754aD.A0l(82154);
            case 236:
                return new C94574bg(AbstractC93764aE.A0D(c45u));
            case 237:
                final C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                return new Object(c1AeA0D6) { // from class: X.4bJ
                    public final C1Ae A00;

                    {
                        this.A00 = c1AeA0D6;
                        InterfaceC76673fl interfaceC76673fl5 = c1AeA0D6.A00.A00;
                        C273318u.A03(interfaceC76673fl5, 65552);
                        C273318u.A03(interfaceC76673fl5, 100516);
                    }
                };
            case 238:
                return new C64E(AbstractC93764aE.A0D(c45u));
            case 239:
                return new C142926mH(AbstractC93764aE.A0D(c45u));
            case 240:
                C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                C26141CTs c26141CTs = new C26141CTs();
                c26141CTs.A01 = c1AeA0D7;
                C273318u.A03(c1AeA0D7.A00.A00, 65552);
                AbstractC165637oT.A12(FbInjector.A00());
                c26141CTs.A03 = C18O.A0k(C1CO.A08(), 36884766821385780L);
                c26141CTs.A02 = C273518x.A00(16422);
                c5u = c26141CTs;
                break;
            case 241:
                return AbstractC154327It.A00(c45u);
            case 242:
                return new C469124m((FbUserSession) obj);
            case 243:
                return new C21y((FbUserSession) obj);
            case 244:
                return new C26854Cke();
            case 245:
                return new C27398CuL();
            case 246:
                return new EncryptedBackupDeeplinkIntentHandler();
            case 247:
                return new C78603ky();
            case 248:
                return new C26852Ckc();
            case 249:
                return new C26737Cik();
            case 250:
                return new C27442CvB();
            case 251:
                return new C26906ClV();
            case 252:
                return new C470124x();
            case 253:
                return new C26370CcM();
            case 254:
                return new C27133CpP();
            case 255:
                AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                CTL ctl = new CTL();
                ctl.A02 = AbstractC23750vr.A07(EbInvalidPinResetInterstitialFragment.class, EbInvalidPinResetFragment.class);
                ctl.A01 = C273318u.A00(82178);
                ctl.A00 = AbstractC29061Hl.A02(anonymousClass473A0V2, 82199);
                c5u = ctl;
                break;
            case 256:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                C27769D3e c27769D3e = new C27769D3e();
                c27769D3e.A00 = fbUserSessionA0A;
                c27769D3e.A0C = AbstractC16250gj.A1H(EbRestoreRecoveryCodeFragment.class, EbOneTimeCodeWaitFragment.class, EbOneTimeCodeRestoreFragment.class, EncryptedBackupsGDriveRestoreFragment.class, EncryptedBackupsHsmPinCodeRestoreFragment.class, EncryptedBackupsOtcFirstGreetingFragment.class, EncryptedBackupsHsmPinDisabledFragment.class, EncryptedBackupsHsmPinResetYourPinFragment.class, EncryptedBackupsHsmPinTryAgainFragment.class, EncryptedBackupsOtherStepsToRestoreFragment.class, EncryptedBackupsResetYourRecoveryCodeFragment.class, EbTransientAutoRestoreFragment.class, EbRestoreOptionsFragment.class, HighFrictionRestoreIntroFragment.class, EbEvergreenRestoreNuxFragment.class, EncryptedBackupsGdriveRestoreFailureFragment.class, EbEvergreenResetBackupFragment.class, EndOfTheRoadBackupResetFragment.class, EndOfTheRoadNoBackupsFragment.class, EbPinCodeFreshlyCreatedRestoreFragment.class, EotrPinCodeSetupFragment.class, NetworkVerificationAskQRCodeFragment.class, NetworkVerificationScanFriendCodeFragment.class, HsmDeleteAndResetPinFragment.class, EndOfTheRoadResetBackupUsingPinFragment.class, EbResetBackupAndCreatePinFragment.class);
                c27769D3e.A03 = AbstractC22354AkF.A0E();
                c27769D3e.A06 = C273318u.A00(82178);
                c27769D3e.A07 = AbstractC22354AkF.A0L();
                c27769D3e.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 82199);
                c27769D3e.A0B = AbstractC29061Hl.A02(fbUserSessionA0A, 82162);
                c27769D3e.A08 = C273518x.A00(82226);
                c27769D3e.A09 = C273318u.A00(82133);
                c27769D3e.A01 = AbstractC22363AkO.A0G(fbUserSessionA0A);
                c27769D3e.A05 = AbstractC29061Hl.A02(fbUserSessionA0A, 82217);
                c27769D3e.A0A = AbstractC93734aB.A0W();
                c27769D3e.A02 = C273518x.A00(67221);
                c5u = c27769D3e;
                break;
            case 257:
                AnonymousClass473 anonymousClass473A0V3 = AbstractC165647oU.A0V(obj);
                C26148CUd c26148CUd = new C26148CUd();
                c26148CUd.A04 = AbstractC23750vr.A07(EncryptedBackupsGDriveSetupFragment.class, EncryptedBackupsSetupFragment.class, EbSetupNuxMoreOptionFragment.class, EbSetupOptOutFragment.class, EbNuxPinSetupFragment.class, EbSetupNuxRecoveryCodeFragment.class, EbIntroFragment.class, GDriveIntroFragment.class, GDriveHardNuxSetupFragment.class, EncryptedBackupsPinCreationFailureEbResetFragment.class, EbGDriveLeakageHardNuxSetupFragment.class, EbPasskeySetupFragment.class, EbDefaultUpsellFragment.class, EbDefaultUpsellPinHardBlockSetupFragment.class, EbNewUserOnboardingOptOutSettingFragment.class, AutoEbHardNuxSetupBackupFragment.class, AutoEbNoticeSetupBackupFragment.class, AutoEbSecondNoticeSetupBackupFragment.class, AutoEbNuxPinSetupFragment.class, AutoEbPinSetupNuxMoreOptionFragment.class);
                c26148CUd.A01 = C273318u.A00(82178);
                c26148CUd.A03 = C273518x.A00(82227);
                c26148CUd.A02 = C273318u.A00(82133);
                c26148CUd.A00 = AbstractC29061Hl.A02(anonymousClass473A0V3, 82199);
                c5u = c26148CUd;
                break;
            case 258:
                return new DAP();
            case 259:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                D54 d54 = new D54();
                d54.A00 = fbUserSessionA0A2;
                d54.A01 = AbstractC22354AkF.A0E();
                d54.A02 = C273318u.A00(82178);
                d54.A06 = AbstractC29061Hl.A02(fbUserSessionA0A2, 82177);
                d54.A05 = AbstractC29061Hl.A02(fbUserSessionA0A2, 82176);
                d54.A04 = AbstractC29061Hl.A02(fbUserSessionA0A2, 82175);
                d54.A03 = AbstractC29061Hl.A02(fbUserSessionA0A2, 82174);
                d54.A07 = AnonymousClass177.A1T(AbstractC16250gj.A1H(C24750yX.A07(NuxLoadingFragment.class), ((C26148CUd) C273418w.A0D(d54.A06)).A04, ((C27769D3e) C273418w.A0D(d54.A05)).A0C, ((CTL) C273418w.A0D(d54.A04)).A02, ((C27133CpP) C273418w.A0D(d54.A03)).A01));
                c5u = d54;
                break;
            case 260:
                return new C26379CcV();
            case 261:
                AnonymousClass473 anonymousClass473A0V4 = AbstractC165647oU.A0V(obj);
                CRC crc = new CRC();
                crc.A00 = AbstractC29061Hl.A02(anonymousClass473A0V4, 82179);
                c5u = crc;
                break;
            case 262:
                return AbstractC29061Hl.A06(C18P.A0K(), 82181);
            case 263:
                return new C77473il();
            case 264:
                return new C100544mo();
            case 265:
                return new C468224d();
            case 266:
                return new D92();
            case 267:
                AbstractC272018e.A05(82189);
                return new DMU(231354803);
            case 268:
                return new C26374CcQ();
            case 269:
                return new C26375CcR();
            case 270:
                AbstractC272018e.A05(82189);
                return new DMU(231354321);
            case 271:
                AbstractC272018e.A05(82189);
                return new DMU(231346707);
            case 272:
                AbstractC272018e.A05(82189);
                return new DMU(231350270);
            case 273:
                AbstractC272018e.A05(82189);
                return new DMU(231345684);
            case 274:
                return new C27634Cz1();
            case 275:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                CX2 cx2 = new CX2();
                cx2.A00 = fbUserSessionA0A3;
                cx2.A02 = AbstractC22354AkF.A0K();
                cx2.A01 = AbstractC29061Hl.A02(fbUserSessionA0A3, 82186);
                c5u = cx2;
                break;
            case 276:
                return new DMR();
            case 277:
                return new C27130CpM();
            case 278:
                return new D9G();
            case 279:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                C27845D9m c27845D9m = new C27845D9m();
                c27845D9m.A01 = fbUserSessionA0A4;
                c27845D9m.A03 = AbstractC22354AkF.A0B();
                c27845D9m.A04 = C273318u.A00(82133);
                c27845D9m.A02 = AbstractC22354AkF.A0E();
                c5u = c27845D9m;
                break;
            case 280:
                return new C27582Cy0();
            case 281:
                AbstractC272018e.A05(82188);
                return new C27535Cwr((DMU) C272118f.A01(82187), false);
            case 282:
                return new C27127CpJ();
            case 283:
                return new C27645CzG();
            case 284:
                AbstractC272018e.A05(82188);
                return new C27535Cwr((DMU) C272118f.A01(82190), true);
            case 285:
                AbstractC272018e.A05(82188);
                return new C27535Cwr((DMU) C272118f.A01(82191), true);
            case 286:
                AbstractC272018e.A05(82188);
                return new C27535Cwr((DMU) C272118f.A01(82192), true);
            case 287:
                AbstractC272018e.A05(82188);
                return new C27535Cwr((DMU) C272118f.A01(82193), true);
            case 288:
                return new D4Q();
            case 289:
                return new C27643CzE();
            case 290:
                return new C27128CpK();
            case 291:
                return new C27126CpI();
            case 292:
                return new C27129CpL();
            case 293:
                return new Cw6();
            case 294:
                return new C26373CcP();
            case 295:
                return new D0O();
            case 296:
                return new C26837CkM();
            case 297:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                CRB crb = new CRB();
                crb.A00 = fbUserSessionA0A5;
                c5u = crb;
                break;
            case 298:
                return new C468924k();
            case 299:
                return new C22466Am6();
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                return new C28105DMb();
            case 301:
                return new C22469Am9();
            case 302:
                return new C22468Am8();
            case 303:
                return new D8R();
            case 304:
                return new D9b();
            case 305:
                return new C27278Crr();
            case 306:
                return new C22465Am5();
            case 307:
                return new C27546Cx8();
            case 308:
                return new C24o();
            case 309:
                return new C468824j((FbUserSession) obj);
            case 310:
                return new C26853Ckd();
            case 311:
                return new C5LG();
            case 312:
                return new C27065CoG();
            case 313:
                return new C27528Cwk();
            case 314:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                C104924w1 c104924w1 = new C104924w1();
                c104924w1.A00 = fbUserSessionA0A6;
                c104924w1.A02 = C1CO.A08();
                c104924w1.A01 = C1DO.A07;
                c5u = c104924w1;
                break;
            case 315:
                return new DMP();
            case 316:
                return new DMS();
            case 317:
                return new C158747cU();
            case 318:
                return new DMT();
            case 319:
                return new DMQ();
            case 320:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                CWF cwf = new CWF();
                cwf.A00 = fbUserSessionA0A7;
                c5u = cwf;
                break;
            case 321:
                return new D8P();
            case 322:
                return new C122485pf(AbstractC22362AkN.A0l(obj));
            case 323:
                return new CB4(AbstractC22362AkN.A0l(obj));
            case 324:
                return new C25734CAy(AbstractC22362AkN.A0l(obj));
            case 325:
                C4GJ c4gjA0l = AbstractC22362AkN.A0l(obj);
                C24750yX.A0G(c4gjA0l, 1);
                C5LI c5li = new C5LI(c4gjA0l);
                C22C c22c = new C22C(c4gjA0l);
                C5LH c5lh = new C5LH();
                c5lh.A02 = c5li;
                c5lh.A00 = c22c;
                c5u = c5lh;
                break;
            case 326:
                return new C27464CvY();
            case 327:
                return C7J2.A00(obj);
            case 328:
                return new C122525pk();
            case 329:
                return new C34367GKd();
            case 330:
                return new C27491Cw0();
            case 331:
                return new D0E();
            case 332:
                return new C6FD(AbstractC22362AkN.A0l(obj));
            case 333:
                return new CBI(AbstractC22362AkN.A0l(obj));
            case 334:
                return new C25728CAs(AbstractC22362AkN.A0l(obj));
            case 335:
                return new CB3(AbstractC22362AkN.A0l(obj));
            case 336:
                return new CBJ(AbstractC22362AkN.A0l(obj));
            case 337:
                return new C53690QWy();
            case 338:
                return new C3LC();
            case 339:
                return new C27426Cut();
            case 340:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                NP1 np1 = new NP1();
                np1.A00 = fbUserSessionA0A8;
                np1.A04 = C273318u.A00(67220);
                np1.A01 = AbstractC93734aB.A0d();
                np1.A02 = C18N.A0L();
                np1.A03 = AbstractC22354AkF.A0E();
                c5u = np1;
                break;
            case 341:
                return new C462021k((FbUserSession) obj);
            case 342:
                FbUserSession fbUserSessionA0A9 = AbstractC93764aE.A0A(obj);
                C27382Cty c27382Cty = new C27382Cty();
                c27382Cty.A00 = fbUserSessionA0A9;
                c27382Cty.A07 = AbstractC22363AkO.A0G(fbUserSessionA0A9);
                c27382Cty.A0D = AbstractC29061Hl.A02(fbUserSessionA0A9, 82245);
                c27382Cty.A0G = AbstractC29061Hl.A02(fbUserSessionA0A9, 82163);
                c27382Cty.A0J = AbstractC29061Hl.A02(fbUserSessionA0A9, 82162);
                c27382Cty.A0A = AbstractC22354AkF.A0O();
                c27382Cty.A0B = AbstractC29061Hl.A02(fbUserSessionA0A9, 100890);
                c27382Cty.A03 = C273318u.A00(82185);
                c27382Cty.A09 = AbstractC29061Hl.A02(fbUserSessionA0A9, 163940);
                c27382Cty.A01 = C273318u.A00(82263);
                c27382Cty.A02 = C273318u.A00(82265);
                c27382Cty.A04 = C273318u.A00(82264);
                c27382Cty.A0I = AbstractC22354AkF.A0M();
                c27382Cty.A0H = C273518x.A00(82227);
                c27382Cty.A0F = AbstractC22354AkF.A09();
                c27382Cty.A0K = AbstractC29061Hl.A02(fbUserSessionA0A9, 163995);
                c27382Cty.A0E = AbstractC29061Hl.A02(fbUserSessionA0A9, 82260);
                c27382Cty.A08 = C273318u.A00(67914);
                c27382Cty.A05 = AbstractC93734aB.A0d();
                c27382Cty.A0C = AbstractC29061Hl.A02(fbUserSessionA0A9, 82240);
                c27382Cty.A06 = AbstractC29061Hl.A02(fbUserSessionA0A9, 67910);
                c27382Cty.A0L = C29687Dwg.A00(C0RG.A0C, c27382Cty, 24);
                c5u = c27382Cty;
                break;
            case 343:
                return new C100514mk();
            case 344:
                return new Cr0();
            case 345:
                return new C105174wg();
            case 346:
                return new C5H1();
            case 347:
                return new C26808Cjt();
            case 348:
                return new C4O0((FbUserSession) obj);
            case 349:
                return new C866941r((FbUserSession) obj);
            default:
                return A01(i, i2, c45u, obj);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5u;
    }

    public static Object A03(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 190:
                return new C7Y8();
            case 191:
                return new C27193CqO();
            case 192:
                return new C27054Co5();
            case 193:
                return new C27192CqN();
            case 194:
                return new D0G();
            case 195:
                return new D9a();
            case 196:
                return new C27139CpV();
            case 197:
                return C272118f.A01(49722);
            case 198:
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                C28920Div c28920Div = C28920Div.A00;
                boolean zA1U = AnonymousClass001.A1U(C272118f.A01(131142));
                return Boolean.valueOf(AbstractC118775ib.A00(C1BN.A02(), fbSharedPreferencesA0W, C18P.A0Y(), c28920Div, zA1U));
            case 199:
                return new C26814Cjz();
            case 200:
                return new D3H();
            case 201:
                return new C27500CwD();
            case 202:
                return new C26456Cdn();
            case 203:
                return new C113365Tm();
            case 204:
                return new Cu5();
            case 205:
                Context contextA00 = FbInjector.A00();
                C1D3 c1d3A0E = AbstractC22364AkP.A0E();
                C24750yX.A0F(contextA00);
                return new C4Cr(contextA00, c1d3A0E);
            case 206:
                return new C27758D2t();
            case 207:
                return new D4I();
            case 208:
                return new C27452CvL();
            case 209:
                return new C100264mA((FbUserSession) obj);
            case 210:
                return new C119605kR();
            case 211:
                return new NL1();
            case 212:
                return new C26380CcW();
            case 213:
                C24750yX.A0C(FbInjector.A00());
                return new C26401Ccs();
            case 214:
                return new C23875BPc();
            case 215:
                return new C23874BPb();
            case 216:
                return new C23876BPd();
            default:
                return A02(i, i2, c45u, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:349:0x05f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(int i, C45U c45u, Object obj) {
        Object obj2;
        int i2;
        boolean zAcD;
        int i3 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i3) {
            case 0:
                return Boolean.valueOf(AbstractC118775ib.A00(AbstractC165637oT.A0G(C18P.A0H()), C18P.A0W(), C18P.A0Y(), new InterfaceC12750aj() { // from class: X.5ia
                    @Override // p000X.InterfaceC12750aj
                    public /* bridge */ /* synthetic */ Object get() {
                        return AbstractC272018e.A05(66275);
                    }
                }, AnonymousClass001.A1U(C272118f.A01(131142))));
            case 1:
                return BPW.A00();
            case 2:
                return new C26496CeV();
            case 3:
                return new C26497CeW();
            case 4:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass473, 0);
                return new C5Y4((C4GJ) C1C7.A05(anonymousClass473, 16585));
            case 5:
                return new C27419Cuk();
            case 6:
                return new C25B();
            case 7:
                return new C110905Ic();
            case 8:
                return new D8S(0);
            case 9:
                return new C5R();
            case 10:
                return new C5Q();
            case 11:
                return TimeZone.getDefault();
            case 12:
                return BPQ.A00(obj);
            case 13:
                return BPS.A00(obj);
            case 14:
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4732, 0);
                return new C1XD((C4GJ) C1C7.A05(anonymousClass4732, 16585));
            case 15:
                return new C26935Cly();
            case 16:
                return new C26936Clz();
            case 17:
                return new MutationEngineLoggerImpl();
            case 18:
                return new C27403CuQ();
            case 19:
                return new MessengerStoryCreationDataSourceImpl();
            case 20:
                return new ReshareStoryDetailsRepositoryImpl();
            case 21:
                return new C27573Cxr();
            case 22:
                return BPN.A00(obj);
            case 23:
                return new C27410CuX();
            case 24:
                return BPJ.A00(obj);
            case 25:
                return new G86();
            case 26:
                return new C147966v7();
            case 27:
                return new D3m();
            case 28:
                return new C48572Bz();
            case 29:
                return new B6Q(0);
            case 30:
                return new C84883x4();
            case 31:
                return new G6F();
            case 32:
                return new C475027a();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C28079DKz();
            case 34:
                return AbstractC272018e.A05(81955);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314377984483722L) ? TriState.YES : TriState.NO;
            case 36:
                return new C99104k4();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return C272118f.A01(81956);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C27499CwC();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C24750yX.A0G(obj, 0);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C85013xH c85013xH = C85013xH.A00;
                if (AbstractC85023xI.A00 == null) {
                    AbstractC85023xI.A00 = c85013xH;
                }
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36315829684611371L);
                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36315829685070129L);
                boolean zAc43 = mobileConfigUnsafeContext.Ac4(36315829683956006L);
                boolean zAc44 = mobileConfigUnsafeContext.Ac4(36315829685397812L);
                String strBGD = mobileConfigUnsafeContext.BGD(36878779637236634L);
                C24750yX.A0C(strBGD);
                String strBGD2 = mobileConfigUnsafeContext.BGD(36878779637302171L);
                C24750yX.A0C(strBGD2);
                return new C85033xJ(strBGD, strBGD2, zAc4, zAc42, zAc44, zAc43);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C146756t5(new C1Ae(c45u, new int[0]));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C43421vW();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C94364bI c94364bI = (C94364bI) AbstractC272018e.A06(82978);
                C94374bJ c94374bJ = (C94374bJ) AbstractC272018e.A06(82157);
                C94384bK c94384bK = (C94384bK) AbstractC272018e.A06(81968);
                C78773lK c78773lK = (C78773lK) C272118f.A01(81983);
                C94394bL c94394bL = (C94394bL) AbstractC272018e.A06(81969);
                C82823sl c82823sl = (C82823sl) C272118f.A01(82986);
                C94424bR c94424bR = (C94424bR) AbstractC272018e.A06(82985);
                C94434bS c94434bS = (C94434bS) AbstractC272018e.A06(82979);
                Object objA06 = AbstractC272018e.A06(81971);
                Object objA062 = AbstractC272018e.A06(82982);
                Object objA063 = AbstractC272018e.A06(82981);
                Object objA064 = AbstractC272018e.A06(82983);
                Object objA065 = AbstractC272018e.A06(82984);
                Object objA066 = AbstractC272018e.A06(82980);
                Object objA067 = AbstractC272018e.A06(81970);
                return new C94584bh(c94374bJ, (C94574bg) AbstractC272018e.A06(82156), c94384bK, c94394bL, c94434bS, c94364bI, c94424bR, c82823sl, c78773lK, (C52532Vl) AbstractC272018e.A06(16797), AbstractC16250gj.A1H((InterfaceC165377nr) objA067, (InterfaceC165377nr) objA066, (InterfaceC165377nr) objA06, new C94514ba(), (InterfaceC165377nr) objA065, (InterfaceC165377nr) AbstractC272018e.A06(81963), (InterfaceC165377nr) AbstractC272018e.A06(81966), (InterfaceC165377nr) AbstractC272018e.A06(81964), (InterfaceC165377nr) AbstractC272018e.A06(81967), (InterfaceC165377nr) AbstractC272018e.A06(81965)), AbstractC16250gj.A1H((InterfaceC165387ns) objA062, (InterfaceC165387ns) objA063, (InterfaceC165387ns) objA064));
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C94524bb();
            case 44:
                return new C94534bc();
            case 45:
                return new C94564bf();
            case 46:
                return new C94544bd();
            case 47:
                return new C94554be();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new C94384bK(new C1Ae(c45u, new int[0]));
            case 49:
                final C1Ae c1Ae = new C1Ae(c45u, new int[0]);
                return new Object(c1Ae) { // from class: X.4bL
                    public final Context A00;
                    public final C1Ae A01;

                    {
                        this.A01 = c1Ae;
                        C273318u.A03(c1Ae.A00.A00, 98383);
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA00);
                        this.A00 = contextA00;
                    }
                };
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new C94504bZ();
            case 51:
                return new C94444bT();
            case 52:
                return BPM.A00(obj);
            case 53:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession, 0);
                C272118f.A01(67791);
                C272118f.A01(67791);
                C1C7.A02(null, fbUserSession, 67460);
                if (!C6XX.A00(fbUserSession)) {
                    i2 = C18N.A1X(C1CO.A03(), 72341426952149905L) ? 81974 : 148197;
                }
                E7E e7e = (E7E) C1C7.A02(null, fbUserSession, i2);
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
                C135546Xa c135546Xa = (C135546Xa) C272118f.A01(81976);
                C48522Bt c48522Bt = (C48522Bt) C272118f.A01(65888);
                C135556Xb c135556Xb = new C135556Xb();
                if (c48522Bt.A04) {
                    zAcD = c48522Bt.A03;
                } else {
                    zAcD = ((MobileConfigUnsafeContext) c48522Bt.A0M).AcD(C1DO.A09, 36314846140507006L);
                    c48522Bt.A03 = zAcD;
                    c48522Bt.A04 = true;
                }
                c135556Xb.A01 = zAcD;
                return new C6Xc(null, interfaceC17960lN, c135556Xb, c135546Xa, e7e, c48522Bt);
            case 54:
                return new C6XZ((FbUserSession) obj);
            case 55:
                AnonymousClass473 anonymousClass4733 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4733, 0);
                C6Xc c6Xc = (C6Xc) C1C7.A05(anonymousClass4733, 81973);
                return new C135586Xg(c6Xc.A02, c6Xc);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new C135546Xa();
            case 57:
                return new G6t();
            case 58:
                return new C27417Cuh();
            case 59:
                return BPP.A00(c45u);
            case 60:
                return new C26440CdV();
            case 61:
                return new C26923Clm();
            case 62:
                return new C81393qD();
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return C272118f.A01(81985);
            case 64:
                return C272118f.A01(81986);
            case 65:
                return new C78773lK();
            case 66:
                return new C126545xa();
            case 67:
                return new C27072CoP();
            case 68:
            case 69:
            case 79:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
                return C272118f.A01(81990);
            case 70:
                return new C26501Cea();
            case 71:
                return new C5T();
            case 72:
                return BPO.A00(obj);
            case 73:
                return new ContactsServiceListener();
            case 74:
                AnonymousClass473 anonymousClass4734 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4734, 0);
                return new C140326hQ((C4GJ) C1C7.A05(anonymousClass4734, 16585));
            case 75:
                return new C123265rE();
            case 76:
                return C30400ELj.A00();
            case 77:
                return new EMK();
            case 78:
                return new C123115qu((FbUserSession) obj);
            case 80:
                AnonymousClass473 anonymousClass4735 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4735, 0);
                return new C119675ka((C4GJ) C1C7.A05(anonymousClass4735, 16585));
            case 81:
                return new C85O();
            case 82:
                return new C148716wU();
            case 83:
                return new C123245rB((FbUserSession) obj);
            case 84:
                return C272118f.A01(32777);
            case 85:
                return new C36507HWh((FbUserSession) obj);
            case 86:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                return new C60002nv(contextA00, contextA00.getPackageManager());
            case 87:
                return new C22931Au3();
            case 88:
                return new C5BG();
            case 89:
                return new C5BI();
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new C5BK();
            case 91:
                return new C5BM();
            case 92:
                return new C109575Ca();
            case 93:
                return new C5BO();
            case 94:
                return new C109515Bu();
            case 95:
                return new CxC();
            case 96:
                return new C27539Cwv();
            case 97:
                return new C22839AsX();
            case 98:
                return new C52944Pw6();
            case 99:
                return new C26228CZk();
            case 100:
                return C272118f.A01(82019);
            case 101:
                return AbstractC272018e.A05(82022);
            case 102:
                return new C26231CZn();
            case 103:
                return new Ca2();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return AbstractC272018e.A05(82023);
            case 105:
                return new Ca7();
            case 106:
                return AbstractC272018e.A05(82025);
            case 107:
                return new C26361CcD();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return AbstractC272018e.A05(82027);
            case 109:
                return new C26415Cd6();
            case 110:
                return AbstractC272018e.A05(82029);
            case 111:
                return new C26419CdA();
            case 112:
                return AbstractC272018e.A05(82031);
            case 113:
                return new C26418Cd9();
            case 114:
                return AbstractC272018e.A05(82033);
            case 115:
                return new C26439CdU();
            case 116:
                return AbstractC272018e.A05(82035);
            case 117:
                return C272118f.A01(82038);
            case 118:
                return new C123645rx();
            case 119:
                return new C26492CeR();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return AbstractC272018e.A05(82039);
            case 121:
                return new C26498CeX();
            case 122:
                return AbstractC272018e.A05(82041);
            case 123:
                return new C26495CeU();
            case 124:
                return AbstractC272018e.A05(82043);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return new C26493CeS();
            case 126:
                return AbstractC272018e.A05(82045);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return new C26488CeN();
            case 128:
                return AbstractC272018e.A05(82047);
            case 129:
                return new C26500CeZ();
            case 130:
                return AbstractC272018e.A05(82049);
            case 140:
                return new C26502Ceb();
            case 141:
                return AbstractC272018e.A05(82060);
            case 142:
                return AbstractC272018e.A05(82063);
            case 143:
                return new C26503Cec();
            case 144:
                return new C26522Cev();
            case 145:
                return AbstractC272018e.A05(82064);
            case 146:
                return new C26524Cex();
            case 147:
                return AbstractC272018e.A05(82066);
            case 148:
                return new C26525Cey();
            case 149:
                return AbstractC272018e.A05(82068);
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new C26526Cez();
            case 151:
                return AbstractC272018e.A05(82070);
            case 152:
                return new C26575Cfy();
            case 153:
                return AbstractC272018e.A05(82072);
            case 154:
                return AnonymousClass001.A0K();
            case 155:
                return new TimelineUriMapHelper();
            case 156:
                return AbstractC154377Iy.A00(obj);
            case 157:
                return new D51();
            case 158:
                return new C27538Cwu();
            case 159:
                return new C7YH();
            case 160:
                return new C7YG();
            case 161:
                return new C25837CGf(AbstractC165647oU.A0C(obj).getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c));
            case 162:
                return new C142936mI();
            case 163:
                return new C27088Cof();
            case 164:
                return new D3I();
            case 165:
                return new C27195CqQ();
            case 166:
                return AbstractC272018e.A07(FbInjector.A00(), 82975);
            case 167:
                return new AdvancedSpamFilteringControlsSyncManager();
            case 168:
                return new C4S5();
            case 169:
                return AbstractC272018e.A05(82091);
            case 170:
                return new C27752D2n();
            case 171:
                return new C7YK();
            case 172:
                return new C27671Czg();
            case 173:
                return new C27251CrP();
            case 174:
                return AbstractC29061Hl.A06(C18P.A0K(), 131935);
            case 175:
                return new C27744D2f();
            case 176:
                return new C27739D2a();
            case 177:
                return new C26969CmX();
            case 178:
                return new C28081DLb();
            case 179:
                return new C28082DLc();
            case 180:
                return new D01();
            case 181:
                return new C70423Kx();
            case 182:
                return new C26519Ces();
            case 183:
                return new C27035Cnl();
            case 184:
                AnonymousClass473 anonymousClass473A0i = AbstractC165617oR.A0i(obj);
                C272118f.A01(68015);
                return C1C7.A05(anonymousClass473A0i, C18N.A1X(C1CO.A03(), 72341693240909311L) ? 99517 : 99074);
            case 185:
                AnonymousClass473 anonymousClass473A0i2 = AbstractC165617oR.A0i(obj);
                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(anonymousClass473A0i2, 100602);
                C29931Lm c29931Lm = new C29931Lm(anonymousClass473A0i2, 100628);
                if (C18P.A1P(98344)) {
                    if (!C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990783888184L)) {
                        obj2 = c29931LmA0L.get();
                    }
                    return (GLE) obj2;
                }
                C272118f.A01(67887);
                obj2 = c29931Lm.get();
                return (GLE) obj2;
            case 186:
                return new C157617aK();
            case 187:
                return new D11();
            case 188:
                return new C27824D8e();
            case 189:
                return new C3JE();
            default:
                return A03(i3, i, c45u, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v75, types: [com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v77, types: [X.FUd, java.lang.Object] */
    public static Object A05(Object obj, C45U c45u, int i, int i2) {
        C27276Crp c27276Crp;
        CWQ cwq;
        Object messengerMetaAiRealTimeSessionController;
        switch (i2) {
            case 1051:
                return new C35116Gkq();
            case 1052:
                return new CRF();
            case 1053:
                return C1C7.A05(AbstractC165617oR.A0i(obj), 82972);
            case 1054:
                return new C27432Cuz();
            case 1055:
                return C69863Hu.A00(c45u);
            case 1056:
                return new C157807ae();
            case 1057:
                return new C94654bz();
            case 1058:
                return new C94364bI();
            case 1059:
                return new C94434bS();
            case 1060:
                return new InterfaceC165377nr() { // from class: X.4bY
                    public final C273418w A02 = C273318u.A00(82985);
                    public final C273418w A00 = C273318u.A00(100471);
                    public final C273418w A01 = C273518x.A00(100669);
                    public final C273418w A03 = C273518x.A00(32876);

                    @Override // p000X.InterfaceC165377nr
                    public String Av1() {
                        return "shouldBeSuppressedByClientDedupAndroid";
                    }

                    @Override // p000X.InterfaceC165377nr
                    public NotificationEngineValueType BMn() {
                        return NotificationEngineValueType.NOTIFICATION_ENGINE_VALUE_TYPE_BOOLEAN;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:53:0x01dd, code lost:
                    
                        if (r3 != null) goto L30;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x00db  */
                    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderGetterCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void getValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, NotificationEngineValueProviderGetterCompletionCallback notificationEngineValueProviderGetterCompletionCallback) {
                        String str2;
                        boolean zA0Q = C24750yX.A0Q(0, mSGNotificationEngineContext, str);
                        C24750yX.A0G(notificationEngineValueProviderGetterCompletionCallback, 2);
                        Map notificationContextDict = mSGNotificationEngineContext.getNotificationContextDict();
                        Number numberA0m = C18N.A0m("appSelectorSetting", notificationContextDict);
                        Integer num = (Integer) notificationContextDict.get("notification.channelType");
                        Boolean bool = (Boolean) notificationContextDict.get("notification.is_secure_message");
                        Number numberA0m2 = C18N.A0m("notification.thread_type", notificationContextDict);
                        if (numberA0m2 == null || 5 != numberA0m2.longValue() || !C18N.A1X(AbstractC93744aC.A0L(((GAO) C273418w.A0D(this.A01)).A02), 2342161252670518922L)) {
                            Boolean boolValueOf = Boolean.valueOf(zA0Q);
                            if (C24750yX.areEqual(bool, boolValueOf)) {
                                String strA0t = AbstractC93744aC.A0t("notification.message_id", notificationContextDict);
                                String strA0t2 = AbstractC93744aC.A0t("notification.notificationId", notificationContextDict);
                                notificationEngineValueProviderGetterCompletionCallback.success(mSGNotificationEngineContext, boolValueOf);
                                FbUserSession fbUserSessionA02 = C1BN.A02();
                                C82913sv.A02((C82913sv) C273418w.A0D(this.A03), null, C0RG.A0H, null, strA0t, strA0t2, null, "SuppressedE2eeNotificationsAsItIsNotSupportedByEngine", null);
                                ((C4A1) AbstractC29061Hl.A06(fbUserSessionA02, 98567)).A02(null, null, false, "SuppressedE2eeNotificationsAsItIsNotSupportedByEngine");
                                return;
                            }
                            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93754aD.A0l(65552));
                            if (!C24750yX.areEqual(bool, boolValueOf)) {
                                GAO gao = (GAO) C273418w.A0D(this.A01);
                                C24750yX.A0G(fbUserSessionA08, 0);
                                if (C18N.A1X(AbstractC93744aC.A0L(gao.A02), 36316881953566445L) && gao.A00(fbUserSessionA08)) {
                                    if (C24750yX.areEqual(bool, boolValueOf)) {
                                        GAO gao2 = (GAO) C273418w.A0D(this.A01);
                                        C24750yX.A0G(fbUserSessionA08, 0);
                                        if (!gao2.A00(fbUserSessionA08) || !C18N.A1X(AbstractC93744aC.A0L(gao2.A02), 36318243456169602L) || numberA0m == null) {
                                            numberA0m = 2;
                                        }
                                        if (num == null) {
                                            num = 2;
                                        }
                                    } else if (numberA0m != null) {
                                    }
                                    String strA0c = AnonymousClass001.A0c("notification.message_id", notificationContextDict);
                                    String strA0c2 = AnonymousClass001.A0c("notification.notificationId", notificationContextDict);
                                    Pair pair = new Pair(false, ECE.A00(303));
                                    int iIntValue = num.intValue();
                                    if (iIntValue == 2) {
                                        pair = GSV.A00(fbUserSessionA08, (GSV) C273418w.A0D(this.A00), num, strA0c, strA0c2, numberA0m.intValue(), bool != null ? bool.booleanValue() : false, false);
                                    } else if (iIntValue == 0) {
                                        pair = GSV.A01(fbUserSessionA08, (GSV) C273418w.A0D(this.A00), num, strA0c, strA0c2, numberA0m.intValue(), zA0Q, bool != null ? bool.booleanValue() : false);
                                    }
                                    if (AnonymousClass001.A1U(pair.first)) {
                                        if (C24750yX.areEqual(bool, boolValueOf)) {
                                            FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC93754aD.A0l(65552));
                                            C82913sv.A02((C82913sv) C273418w.A0D(this.A03), null, C0RG.A0H, null, strA0c, strA0c2, null, (String) pair.second, null);
                                            ((C4A1) AbstractC29061Hl.A06(fbUserSessionA06, 98567)).A02(null, null, false, (String) pair.second);
                                            str2 = "secure_message";
                                        } else {
                                            str2 = "open_message";
                                        }
                                        ((C94424bR) C273418w.A0D(this.A02)).A03(C5JR.A01(num), str2, "notif_suppressed", strA0c, strA0c2, (String) pair.second);
                                    }
                                    notificationEngineValueProviderGetterCompletionCallback.success(mSGNotificationEngineContext, pair.first);
                                    return;
                                }
                            }
                        }
                        notificationEngineValueProviderGetterCompletionCallback.success(mSGNotificationEngineContext, false);
                    }
                };
            case 1061:
                return new InterfaceC165387ns() { // from class: X.4bV
                    public final C273418w A00 = C273318u.A00(82976);

                    @Override // p000X.InterfaceC165387ns
                    public String Av1() {
                        return "handleNotifAbnormalLogging";
                    }

                    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderSetterCallback
                    public void setValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, Object obj2, NotificationEngineValueProviderSetterCompletionCallback notificationEngineValueProviderSetterCompletionCallback) {
                        Boolean bool;
                        AbstractC93764aE.A0j(0, mSGNotificationEngineContext, obj2, notificationEngineValueProviderSetterCompletionCallback);
                        String string = obj2.toString();
                        Map notificationContextDict = mSGNotificationEngineContext.getNotificationContextDict();
                        FbUserSession fbUserSessionA02 = C1BN.A02();
                        C157807ae c157807ae = (C157807ae) C273418w.A0D(this.A00);
                        C24750yX.A0G(fbUserSessionA02, 0);
                        C24750yX.A0H(string, 1, notificationContextDict);
                        C03R c03rA00 = C157807ae.A00(notificationContextDict);
                        PushProperty pushProperty = (PushProperty) c03rA00.first;
                        Object obj3 = c03rA00.second;
                        if (pushProperty == null) {
                            bool = false;
                        } else {
                            obj3 = null;
                            AbstractC93744aC.A0K(c157807ae.A00).A0O(pushProperty, string, null);
                            bool = true;
                        }
                        String str2 = (String) obj3;
                        if (bool.booleanValue()) {
                            notificationEngineValueProviderSetterCompletionCallback.success(mSGNotificationEngineContext);
                        } else {
                            notificationEngineValueProviderSetterCompletionCallback.failure(mSGNotificationEngineContext, AnonymousClass001.A0T(str2));
                        }
                    }
                };
            case 1062:
                return new InterfaceC165387ns() { // from class: X.4bU
                    public final C273418w A00 = C273318u.A00(82976);

                    @Override // p000X.InterfaceC165387ns
                    public String Av1() {
                        return "handleNotifDebugLogging";
                    }

                    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderSetterCallback
                    public void setValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, Object obj2, NotificationEngineValueProviderSetterCompletionCallback notificationEngineValueProviderSetterCompletionCallback) {
                        Boolean boolValueOf;
                        AbstractC93764aE.A0j(0, mSGNotificationEngineContext, obj2, notificationEngineValueProviderSetterCompletionCallback);
                        String string = obj2.toString();
                        Map notificationContextDict = mSGNotificationEngineContext.getNotificationContextDict();
                        C157807ae c157807ae = (C157807ae) C273418w.A0D(this.A00);
                        boolean zA0Q = C24750yX.A0Q(0, string, notificationContextDict);
                        C03R c03rA00 = C157807ae.A00(notificationContextDict);
                        PushProperty pushProperty = (PushProperty) c03rA00.first;
                        Object obj3 = c03rA00.second;
                        if (pushProperty == null) {
                            boolValueOf = false;
                        } else {
                            obj3 = null;
                            C82823sl.A07(AbstractC93744aC.A0K(c157807ae.A00), pushProperty, string, null);
                            boolValueOf = Boolean.valueOf(zA0Q);
                        }
                        String str2 = (String) obj3;
                        if (boolValueOf.booleanValue()) {
                            notificationEngineValueProviderSetterCompletionCallback.success(mSGNotificationEngineContext);
                        } else {
                            notificationEngineValueProviderSetterCompletionCallback.failure(mSGNotificationEngineContext, AnonymousClass001.A0T(str2));
                        }
                    }
                };
            case 1063:
                return new InterfaceC165387ns() { // from class: X.4bW
                    public final C273418w A00 = C273318u.A00(82976);

                    @Override // p000X.InterfaceC165387ns
                    public String Av1() {
                        return "handlePushBugReportLogging";
                    }

                    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderSetterCallback
                    public void setValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, Object obj2, NotificationEngineValueProviderSetterCompletionCallback notificationEngineValueProviderSetterCompletionCallback) {
                        AbstractC93764aE.A0j(0, mSGNotificationEngineContext, obj2, notificationEngineValueProviderSetterCompletionCallback);
                        String string = obj2.toString();
                        C157807ae c157807ae = (C157807ae) C273418w.A0D(this.A00);
                        C24750yX.A0G(string, 0);
                        c157807ae.A01.Bes(string);
                        notificationEngineValueProviderSetterCompletionCallback.success(mSGNotificationEngineContext);
                    }
                };
            case 1064:
                return new InterfaceC165377nr() { // from class: X.4bX
                    public final C273418w A00 = C273518x.A00(100669);

                    @Override // p000X.InterfaceC165377nr
                    public String Av1() {
                        return "notification.showMessagePrefix";
                    }

                    @Override // p000X.InterfaceC165377nr
                    public NotificationEngineValueType BMn() {
                        return NotificationEngineValueType.NOTIFICATION_ENGINE_VALUE_TYPE_BOOLEAN;
                    }

                    @Override // com.facebook.messenger.notification.engine.MSGNotificationEngineValueProvider.ProviderGetterCallback
                    public void getValueForKey(MSGNotificationEngineContext mSGNotificationEngineContext, String str, NotificationEngineValueProviderGetterCompletionCallback notificationEngineValueProviderGetterCompletionCallback) {
                        AbstractC93754aD.A1K(mSGNotificationEngineContext, notificationEngineValueProviderGetterCompletionCallback);
                        C1BN.A0A();
                        notificationEngineValueProviderGetterCompletionCallback.success(mSGNotificationEngineContext, Boolean.valueOf(!C18N.A1X(AbstractC93744aC.A0L(((GAO) C273418w.A0D(this.A00)).A02), 36316881953238762L)));
                    }
                };
            case 1065:
                return new C94424bR();
            case 1066:
                return new C82823sl();
            case 1067:
                CWQ cwq2 = new CWQ();
                cwq2.A00 = Collections.synchronizedMap(AnonymousClass001.A0w());
                cwq = cwq2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1068:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                DB5 db5 = new DB5();
                db5.A01 = c1AeA0D;
                db5.A05 = C273518x.A00(69125);
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                db5.A08 = C273318u.A03(interfaceC76673fl, 82989);
                db5.A00 = FbInjector.A00();
                db5.A04 = C273318u.A03(interfaceC76673fl, 66203);
                db5.A03 = AbstractC93734aB.A0d();
                db5.A0A = C273318u.A03(interfaceC76673fl, 68400);
                db5.A09 = C273318u.A03(interfaceC76673fl, 67750);
                db5.A07 = C273518x.A00(66953);
                db5.A02 = C273518x.A00(66944);
                db5.A06 = C273318u.A03(interfaceC76673fl, 82505);
                cwq = db5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1069:
                return new C27137CpT();
            case 1070:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                C112705Py c112705Py = new C112705Py();
                c112705Py.A00 = AbstractC29061Hl.A02(anonymousClass473A0V, 66406);
                cwq = c112705Py;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1071:
                AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                CRO cro = new CRO();
                cro.A00 = AbstractC29061Hl.A02(anonymousClass473A0V2, 65701);
                cwq = cro;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1072:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                NoteCreationInspirationFetcher noteCreationInspirationFetcher = new NoteCreationInspirationFetcher();
                noteCreationInspirationFetcher.A00 = fbUserSessionA0A;
                noteCreationInspirationFetcher.A01 = AbstractC22354AkF.A0P();
                cwq = noteCreationInspirationFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1073:
                return C272118f.A01(49620);
            case 1074:
                return new C26965CmT();
            case 1075:
                return new C27286Cs0();
            case 1076:
                return new C26470Ce5();
            case 1077:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                C27559CxY c27559CxY = new C27559CxY();
                c27559CxY.A00 = fbUserSessionA0A2;
                c27559CxY.A02 = C273318u.A00(83150);
                C0VW c0vwA00 = AbstractC07270Ab.A00(null);
                c27559CxY.A06 = c0vwA00;
                c27559CxY.A07 = AbstractC22352AkD.A0z(c0vwA00);
                c27559CxY.A03 = C0RG.A00;
                c27559CxY.A01 = C273518x.A00(66949);
                cwq = c27559CxY;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1078:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                CWn cWn = new CWn();
                cWn.A00 = fbUserSessionA0A3;
                cWn.A01 = C273518x.A00(65608);
                cWn.A02 = AbstractC29061Hl.A02(fbUserSessionA0A3, 16670);
                cwq = cWn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1079:
                return new C27802D5c();
            case 1080:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                CU3 cu3 = new CU3();
                cu3.A00 = fbUserSessionA0A4;
                cu3.A02 = AbstractC22354AkF.A0A();
                cu3.A01 = AbstractC165607oQ.A0J();
                cu3.A03 = (C26464Cdy) AbstractC272018e.A05(83003);
                cwq = cu3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1081:
                return new C56582SIw(AbstractC22362AkN.A0l(obj));
            case 1082:
                return new C27460CvU();
            case 1083:
                return new C26464Cdy();
            case 1084:
                return new C26963CmR();
            case 1085:
                return new C27149Cpg();
            case 1086:
                return new C27148Cpf();
            case 1087:
                return new C148926wp();
            case 1088:
                return new D0M();
            case 1089:
                return new C145426qg((FbUserSession) obj);
            case 1090:
                return new C26944Cm7();
            case 1091:
                return new C27591CyC();
            case 1092:
                return new D8I();
            case 1093:
                return new D4T();
            case 1094:
                return C1C7.A05(AbstractC165617oR.A0i(obj), 163928);
            case 1095:
                return new C27704D0o();
            case 1096:
                return new C27476Cvk();
            case 1097:
                return new C27475Cvj();
            case 1098:
                return new C27508CwP();
            case 1099:
                return new C27588Cy9();
            case 1100:
                return new C27474Cvi();
            case 1101:
                return new C27509CwQ();
            case 1102:
                return new C27510CwR();
            case 1103:
                return new D8Y();
            case 1104:
                return new C30394ELd();
            case 1105:
                return new DPA();
            case 1106:
                return new DP9();
            case 1107:
                return new C41141r1();
            case 1108:
                return new C41131r0();
            case 1109:
                return new C41121qz();
            case 1110:
                return new GFP();
            case 1111:
                return new C22489AmT();
            case 1112:
                return new C26352Cc4();
            case 1113:
                return new AnonymousClass648((FbUserSession) obj);
            case 1114:
                return new D38();
            case 1115:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession, 1);
                CX7 cx7 = new CX7();
                cx7.A00 = fbUserSession;
                C273418w c273418wA00 = C273318u.A00(83279);
                cx7.A01 = c273418wA00;
                Object objA0D = C273418w.A0D(c273418wA00);
                C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(B7D.class, null, "AvatarQuestsMetadataQuery", null, "fbandroid", null, -202116018, 0, 817578363L, 817578363L, false, true));
                C95214d3 c95214d3A08 = AbstractC22354AkF.A08(null);
                C24750yX.A0F(c84793wtA0F);
                C22440Alf c22440AlfA00 = C22440Alf.A00(objA0D, C0G6.A00(new C22684Apk(c84793wtA0F, objA0D, c95214d3A08, fbUserSession, (InterfaceC09350Kg) null, 38, 42)), 38);
                Integer num = C0RG.A00;
                C43081up c43081upA02 = AbstractC43061un.A02(AbstractC43031uk.A02(num));
                TimeUnit timeUnit = TimeUnit.MINUTES;
                cx7.A02 = AbstractC07350Aj.A02(C17700kr.A00, c43081upA02, c22440AlfA00, new C07410As(timeUnit.toMillis(1L)));
                C27196CqR c27196CqR = (C27196CqR) C273418w.A0D(cx7.A01);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                AbstractC22357AkI.A1B(graphQlQueryParamSetA0U, 5);
                graphQlQueryParamSetA0U.A06("filter", "LOCKED_ONLY");
                C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(B7J.class, null, "AvatarQuestsQuery", null, "fbandroid", null, -1797908716, 0, 555828937L, 555828937L, false, true));
                D90 d90 = (D90) C273418w.A0D(c27196CqR.A01);
                if (C273418w.A0C(d90.A02).isMarkerOn(755121316)) {
                    C273418w.A0C(d90.A02).markerPoint(755121316, "fetch_locked_stickers_start");
                }
                C95214d3 c95214d3A082 = AbstractC22354AkF.A08(null);
                C24750yX.A0F(c84793wtA0F2);
                cx7.A03 = AbstractC07350Aj.A02(null, AbstractC43061un.A02(AbstractC43031uk.A02(num)), C22440Alf.A00(c27196CqR, C0G6.A00(new C22684Apk(c84793wtA0F2, c27196CqR, c95214d3A082, fbUserSession, (InterfaceC09350Kg) null, 38, 42)), 39), new C07410As(timeUnit.toMillis(1L)));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cx7;
            case 1116:
                return new C109495Bs();
            case 1117:
                return new C27154Cpl();
            case 1118:
                return new C26465Cdz();
            case 1119:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                C22750Ar1 c22750Ar1 = new C22750Ar1();
                c22750Ar1.A00 = contextA0C;
                c22750Ar1.A05 = AbstractC22354AkF.A0J();
                c22750Ar1.A02 = C273518x.A00(82551);
                c22750Ar1.A03 = C18N.A0L();
                c22750Ar1.A04 = C273518x.A00(101295);
                c22750Ar1.A08 = C18N.A10();
                c22750Ar1.A07 = C18N.A10();
                c22750Ar1.A06 = C18N.A10();
                c22750Ar1.A01 = C273318u.A00(82444);
                c22750Ar1.A09 = AbstractC93744aC.A10();
                cwq = c22750Ar1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1120:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                DB8 db8 = new DB8();
                db8.A01 = c1AeA0D2;
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D2.A00.A00;
                db8.A02 = C273318u.A03(interfaceC76673fl2, 83053);
                db8.A07 = C273518x.A00(147651);
                db8.A03 = C273318u.A03(interfaceC76673fl2, 83122);
                db8.A06 = C273318u.A03(interfaceC76673fl2, 99486);
                db8.A04 = C273318u.A03(interfaceC76673fl2, 82747);
                db8.A05 = C273518x.A00(99993);
                db8.A09 = C273318u.A03(interfaceC76673fl2, 100212);
                db8.A08 = C273318u.A03(interfaceC76673fl2, 67133);
                Context contextA0D = C18N.A0D();
                db8.A0A = (C27618Cyj) C272118f.A01(83061);
                db8.A0B = (C41121qz) C272118f.A01(83029);
                db8.A0C = AbstractC93754aD.A0Y(contextA0D);
                db8.A00 = (HTL) AbstractC272018e.A09(interfaceC76673fl2, 477);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return db8;
            case 1121:
                return new CommunityChannelIntentHandler();
            case 1122:
                return new CommunityCreationIntentHandler();
            case 1123:
                return new CommunityPinnedMessagesIntentHandler();
            case 1124:
                return new CommunitySubThreadIntentHandler();
            case 1125:
                return new CommunitySuggestChatIntentHandler();
            case 1126:
                return new CommunityTabIntentHandler();
            case 1127:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                C27276Crp c27276Crp2 = new C27276Crp();
                c27276Crp2.A00 = c1AeA0D3;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D3.A00.A00;
                c27276Crp2.A01 = C273318u.A03(interfaceC76673fl3, 100503);
                c27276Crp2.A03 = C273518x.A00(98402);
                c27276Crp2.A02 = C273318u.A03(interfaceC76673fl3, 83077);
                c27276Crp = c27276Crp2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1128:
                return new C22724AqU();
            case 1129:
                return new Cxj();
            case 1130:
                return new C26782CjT();
            case 1131:
                return new C27800D4x();
            case 1132:
                return new C27757D2s();
            case 1133:
                return new D8z();
            case 1134:
                return C7J4.A00(obj);
            case 1135:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                C0M4 c0m4 = ((C26743Ciq) C28231Dh.A01(context, 83109)).A00.A00;
                InterfaceC17960lN interfaceC17960lN = ((C6Xc) c0m4.get()).A02;
                ((C6Xc) c0m4.get()).A03(new C28040DJl());
                return new C135586Xg(interfaceC17960lN, (C6Xc) c0m4.get());
            case 1136:
                return new C1088059b();
            case 1137:
                return new C8X8();
            case 1138:
                messengerMetaAiRealTimeSessionController = new C32661FUd();
                C273418w c273418wA002 = C273318u.A00(83106);
                messengerMetaAiRealTimeSessionController.A00 = c273418wA002;
                messengerMetaAiRealTimeSessionController.A01 = C273318u.A00(83106);
                Iterator itA0z = AbstractC22356AkH.A0z(new C6Xc[]{(C6Xc) C273418w.A0D(c273418wA002), (C6Xc) C273418w.A0D(messengerMetaAiRealTimeSessionController.A01)});
                while (itA0z.hasNext()) {
                    C6Xc c6Xc = (C6Xc) itA0z.next();
                    Integer num2 = C0RG.A01;
                    C24750yX.A0G(num2, 2);
                    C135556Xb c135556Xb = new C135556Xb();
                    c135556Xb.A02 = true;
                    c135556Xb.A00 = num2;
                    synchronized (c6Xc) {
                        c6Xc.A03.A01 = c135556Xb;
                    }
                    c6Xc.A06("messenger_graph");
                    c6Xc.A03(new C28040DJl());
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return messengerMetaAiRealTimeSessionController;
            case 1139:
                return new G28();
            case 1140:
                return new DAX();
            case 1141:
                return new C27618Cyj();
            case 1142:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                CY6 cy6 = new CY6();
                cy6.A00 = fbUserSessionA0A5;
                cy6.A01 = AbstractC29061Hl.A02(fbUserSessionA0A5, 67855);
                cwq = cy6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1143:
                return new D0F();
            case 1144:
                return new C34441GSb();
            case 1145:
                return new C27743D2e();
            case 1146:
                return new C27745D2g();
            case 1147:
                return new C27815D5q();
            case 1148:
                return new D00();
            case 1149:
                return new DA9();
            case 1150:
                return new D8d();
            case 1151:
                return new G7i();
            case 1152:
                return new C5JW();
            case 1153:
                return new C26329Cbg();
            case 1154:
                return new D0C();
            case 1155:
                return new C26326Cbd();
            case 1156:
                return new C26798Cjj();
            case 1157:
                Context contextA00 = FbInjector.A00();
                C24750yX.A0F(contextA00);
                return C273318u.A05(contextA00, 100504);
            case 1158:
                return new C27639Cz9();
            case 1159:
                return new D39();
            case 1160:
                return new D31();
            case 1161:
                return new C26473Ce8();
            case 1162:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                C26169CVr c26169CVr = new C26169CVr();
                c26169CVr.A00 = c1AeA0D4;
                c26169CVr.A03 = AbstractC22354AkF.A0F();
                c26169CVr.A05 = C273518x.A00(66644);
                c26169CVr.A06 = C273518x.A00(81950);
                c26169CVr.A08 = C273518x.A00(16758);
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D4.A00.A00;
                c26169CVr.A01 = C273318u.A03(interfaceC76673fl4, 98513);
                c26169CVr.A04 = C273318u.A03(interfaceC76673fl4, 66265);
                c26169CVr.A07 = C273318u.A03(interfaceC76673fl4, 83081);
                c26169CVr.A02 = C273318u.A03(interfaceC76673fl4, 66026);
                c27276Crp = c26169CVr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1163:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                C26110CSd c26110CSd = new C26110CSd();
                c26110CSd.A01 = c1AeA0D5;
                Context context2 = (Context) AbstractC93744aC.A0f(c1AeA0D5, 66026);
                c26110CSd.A00 = context2;
                C27791Ba.A00(context2, 131210);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26110CSd;
            case 1164:
                return BPK.A00(c45u);
            case 1165:
                return new C5WG();
            case 1166:
                return new C3L1();
            case 1167:
                return new C3LJ();
            case C0251MC.android_payment.CONFIG_ID /* 1168 */:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                C28045DJq c28045DJq = new C28045DJq();
                c28045DJq.A01 = fbUserSessionA0A6;
                c28045DJq.A00 = C18N.A0D();
                c28045DJq.A02 = C273518x.A00(83094);
                cwq = c28045DJq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1169:
                return new C7XW();
            case 1170:
                return new C27693D0c();
            case 1171:
                return new C26416Cd7();
            case 1172:
                return new C26417Cd8();
            case 1173:
                return new C34386GLc();
            case 1174:
                return new C22711AqC();
            case 1175:
                return new C22710AqA();
            case 1176:
                return new C27138CpU();
            case 1177:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                C27306CsM c27306CsM = new C27306CsM();
                c27306CsM.A01 = fbUserSessionA0A7;
                c27306CsM.A03 = AbstractC165607oQ.A0L();
                c27306CsM.A02 = AbstractC165607oQ.A0P();
                c27306CsM.A04 = AbstractC93744aC.A10();
                c27306CsM.A00 = -1L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27306CsM;
            case 1178:
                return new C27496Cw8();
            case 1179:
                return new HTSessionManager();
            case 1180:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                C27307CsN c27307CsN = new C27307CsN();
                c27307CsN.A00 = fbUserSessionA0A8;
                c27307CsN.A02 = AbstractC22354AkF.A0J();
                c27307CsN.A01 = AbstractC93734aB.A0d();
                c27307CsN.A04 = C18N.A10();
                c27307CsN.A03 = AnonymousClass001.A0t();
                cwq = c27307CsN;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1181:
                return new GF6();
            case 1182:
                return new C27017CnT();
            case 1183:
                return new C26513Cem();
            case 1184:
                return new C117625fw();
            case 1185:
                return new C27506CwL();
            case 1186:
                C272118f.A01(83108);
                return new C6Xc((C1PT) C272118f.A01(65814), C18P.A0P(), new C135556Xb(), (C135546Xa) C272118f.A01(81976), (R5G) AbstractC272018e.A05(83107), (C48522Bt) C272118f.A01(65888));
            case 1187:
                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                C24750yX.A0G(interfaceC12540aGA0K, 1);
                C29064DmZ c29064DmZ = C29064DmZ.A00;
                C29143Dnq c29143Dnq = C29143Dnq.A00;
                C29144Dnr c29144Dnr = C29144Dnr.A00;
                AbstractC93764aE.A0k(2, c29064DmZ, c29143Dnq, c29144Dnr);
                R5G r5g = new R5G();
                r5g.A00 = interfaceC12540aGA0K;
                r5g.A04 = c29064DmZ;
                r5g.A03 = c29143Dnq;
                r5g.A02 = c29144Dnr;
                r5g.A01 = AnonymousClass001.A0t();
                cwq = r5g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1188:
                return new C26241CaA();
            case 1189:
                return new C26743Ciq();
            case 1190:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                C26139CTn c26139CTn = new C26139CTn();
                c26139CTn.A01 = c1AeA0D6;
                InterfaceC76673fl interfaceC76673fl5 = c1AeA0D6.A00.A00;
                Context context3 = (Context) AbstractC272018e.A09(interfaceC76673fl5, 66026);
                c26139CTn.A00 = context3;
                c26139CTn.A03 = C27791Ba.A00(context3, 69572);
                c26139CTn.A02 = C273318u.A03(interfaceC76673fl5, 83118);
                c27276Crp = c26139CTn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1191:
                C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                C27839D9c c27839D9c = new C27839D9c();
                c27839D9c.A01 = c1AeA0D7;
                c27839D9c.A00 = C18N.A0D();
                InterfaceC76673fl interfaceC76673fl6 = c1AeA0D7.A00.A00;
                c27839D9c.A02 = C273318u.A03(interfaceC76673fl6, 83112);
                c27839D9c.A03 = C273318u.A03(interfaceC76673fl6, 83115);
                c27276Crp = c27839D9c;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1192:
                return new C27273Crl();
            case 1193:
                return new C26296Cb5();
            case 1194:
                C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                C22991Av2 c22991Av2 = new C22991Av2();
                c22991Av2.A01 = c1AeA0D8;
                c22991Av2.A00 = FbInjector.A00();
                c22991Av2.A02 = AbstractC165607oQ.A0O();
                c22991Av2.A03 = AbstractC165647oU.A0L(c1AeA0D8, 49277);
                cwq = c22991Av2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1195:
                C1Ae c1AeA0D9 = AbstractC93764aE.A0D(c45u);
                CSG csg = new CSG();
                csg.A00 = c1AeA0D9;
                csg.A01 = AbstractC165647oU.A0L(c1AeA0D9, 69063);
                cwq = csg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1196:
                return new C27105Cow();
            case 1197:
                return new D36();
            case 1198:
                return new C27801D4z();
            case 1199:
                return new C26546CfU();
            case 1200:
                return new C27038Cnp();
            case 1201:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                CSY csy = new CSY();
                csy.A00 = contextA0C2;
                cwq = csy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1202:
                return new G9L();
            case 1203:
                return new C28057DKc();
            case 1204:
                return new C27687Czw();
            case 1205:
                return new C27106Cox();
            case 1206:
                return AbstractC272018e.A07((Context) obj, 83125);
            case 1207:
                return new C27107Coy();
            case 1208:
                C1Ae c1AeA0D10 = AbstractC93764aE.A0D(c45u);
                CUH cuh = new CUH();
                cuh.A00 = c1AeA0D10;
                InterfaceC76673fl interfaceC76673fl7 = c1AeA0D10.A00.A00;
                cuh.A01 = C273318u.A03(interfaceC76673fl7, 83124);
                cuh.A02 = C273318u.A03(interfaceC76673fl7, 83127);
                cuh.A03 = AbstractC165607oQ.A0K();
                c27276Crp = cuh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1209:
                final Context context4 = (Context) obj;
                return new InterfaceC44355KvI(context4) { // from class: X.72w
                    public final Context A00;

                    {
                        C24750yX.A0G(context4, 1);
                        this.A00 = context4;
                    }

                    @Override // p000X.InterfaceC44355KvI
                    public String AVV(long j) {
                        Context context5;
                        int i3;
                        Object[] objArr;
                        Long lValueOf;
                        long j2 = j / 86400;
                        long j3 = j / 3600;
                        long j4 = (j % 3600) / 60;
                        long j5 = j % 60;
                        if (j2 > 1) {
                            context5 = this.A00;
                            i3 = 2132034545;
                            objArr = new Object[1];
                            lValueOf = Long.valueOf(j2);
                        } else if (j3 > 0) {
                            context5 = this.A00;
                            i3 = 2132034552;
                            objArr = new Object[1];
                            lValueOf = Long.valueOf(j3);
                        } else {
                            context5 = this.A00;
                            if (j4 > 0) {
                                i3 = 2132034558;
                                objArr = new Object[1];
                                lValueOf = Long.valueOf(j4);
                            } else {
                                i3 = 2132034565;
                                objArr = new Object[1];
                                lValueOf = Long.valueOf(j5);
                            }
                        }
                        objArr[0] = lValueOf;
                        String string = context5.getString(i3, objArr);
                        C24750yX.A0C(string);
                        return string;
                    }
                };
            case 1210:
                AnonymousClass473 anonymousClass473A0V3 = AbstractC165647oU.A0V(obj);
                CXy cXy = new CXy();
                cXy.A00 = AbstractC29061Hl.A02(anonymousClass473A0V3, 83211);
                cwq = cXy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1211:
                return new ReactionsUtils();
            case 1212:
                return new DAV();
            case 1213:
                return new C78U();
            case 1214:
                return new C145376qb();
            case 1215:
                return new C145416qf((FbUserSession) obj);
            case 1216:
                return new C55C();
            case 1217:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                C26117CSo c26117CSo = new C26117CSo();
                c26117CSo.A00 = contextA0C3;
                c26117CSo.A01 = C273318u.A01(contextA0C3, 65696);
                cwq = c26117CSo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1218:
                return new C114685aL();
            case 1219:
                return new MessengerStreamVolCacheJob();
            case 1220:
                return C7J7.A00(obj);
            case 1221:
                FbUserSession fbUserSessionA0A9 = AbstractC93764aE.A0A(obj);
                C26183CWr c26183CWr = new C26183CWr();
                c26183CWr.A00 = fbUserSessionA0A9;
                c26183CWr.A01 = C273318u.A00(16419);
                c26183CWr.A02 = AbstractC47238Mel.A00(fbUserSessionA0A9);
                cwq = c26183CWr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1222:
                return new C176938Pv();
            case 1223:
                return new C27414Cue();
            case 1224:
                FbUserSession fbUserSessionA0A10 = AbstractC93764aE.A0A(obj);
                C26115CSm c26115CSm = new C26115CSm();
                c26115CSm.A00 = fbUserSessionA0A10;
                c26115CSm.A01 = AnonymousClass001.A0w();
                cwq = c26115CSm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1225:
                return new C27846D9n();
            case 1226:
                return new C27167Cpy();
            case 1227:
                return new Cn7();
            case 1228:
                FbUserSession fbUserSessionA0A11 = AbstractC93764aE.A0A(obj);
                LyricSuggestionsFetcher lyricSuggestionsFetcher = new LyricSuggestionsFetcher();
                lyricSuggestionsFetcher.A00 = fbUserSessionA0A11;
                cwq = lyricSuggestionsFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1229:
                return new C27571Cxp();
            case 1230:
                return new C26964CmS();
            case 1231:
                return new C2AX();
            case 1232:
                return new D8O();
            case 1233:
                return new C144876pX();
            case 1234:
                return new C71G();
            case 1235:
                FbUserSession fbUserSessionA0A12 = AbstractC93764aE.A0A(obj);
                NoteEasterEggCreationTriggerFetcher noteEasterEggCreationTriggerFetcher = new NoteEasterEggCreationTriggerFetcher();
                noteEasterEggCreationTriggerFetcher.A00 = fbUserSessionA0A12;
                cwq = noteEasterEggCreationTriggerFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1236:
                return new C27760D2v();
            case 1237:
                return BPR.A00(obj);
            case 1238:
                FbUserSession fbUserSessionA0A13 = AbstractC93764aE.A0A(obj);
                CT5 ct5 = new CT5();
                ct5.A00 = fbUserSessionA0A13;
                ct5.A01 = AbstractC29061Hl.A00(C18N.A0D(), fbUserSessionA0A13, 99767);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ct5;
            case 1239:
                return new C22551AnW();
            case 1240:
                return new C1280061e((FbUserSession) obj);
            case 1241:
                return new C27112Cp3();
            case 1242:
                C1Ae c1AeA0D11 = AbstractC93764aE.A0D(c45u);
                C26181CWp c26181CWp = new C26181CWp();
                c26181CWp.A00 = c1AeA0D11;
                InterfaceC76673fl interfaceC76673fl8 = c1AeA0D11.A00.A00;
                c26181CWp.A02 = C273318u.A03(interfaceC76673fl8, 65552);
                c26181CWp.A01 = C273318u.A03(interfaceC76673fl8, 66735);
                c27276Crp = c26181CWp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1243:
                return new C26996Cmy();
            case 1244:
                C1Ae c1AeA0D12 = AbstractC93764aE.A0D(c45u);
                C27555CxQ c27555CxQ = new C27555CxQ();
                c27555CxQ.A01 = c1AeA0D12;
                InterfaceC76673fl interfaceC76673fl9 = c1AeA0D12.A00.A00;
                c27555CxQ.A02 = C273318u.A03(interfaceC76673fl9, 83168);
                c27555CxQ.A03 = AbstractC93734aB.A0W();
                c27555CxQ.A07 = AbstractC93734aB.A0x();
                c27555CxQ.A06 = AbstractC93734aB.A0x();
                c27555CxQ.A08 = "";
                c27555CxQ.A00 = C27791Ba.A00((Context) AbstractC272018e.A09(interfaceC76673fl9, 66026), 49494);
                c27276Crp = c27555CxQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1245:
                C1Ae c1AeA0D13 = AbstractC93764aE.A0D(c45u);
                C208179uU c208179uU = new C208179uU();
                c208179uU.A01 = c1AeA0D13;
                InterfaceC76673fl interfaceC76673fl10 = c1AeA0D13.A00.A00;
                c208179uU.A02 = C273318u.A03(interfaceC76673fl10, 66714);
                c208179uU.A03 = C273318u.A03(interfaceC76673fl10, 148004);
                c208179uU.A00 = AbstractC165627oS.A0N();
                c208179uU.A09 = AnonymousClass001.A0w();
                HashMap mapA0w = AnonymousClass001.A0w();
                c208179uU.A08 = mapA0w;
                c208179uU.A07 = "PHOTO_AND_VIDEO";
                c208179uU.A06 = (C133746Pz) AbstractC165627oS.A12((Context) AbstractC272018e.A09(interfaceC76673fl10, 66026), 49494);
                mapA0w.put("PHOTO_AND_VIDEO", "");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c208179uU;
            case 1246:
                C1Ae c1AeA0D14 = AbstractC93764aE.A0D(c45u);
                C26158CUo c26158CUo = new C26158CUo();
                c26158CUo.A00 = c1AeA0D14;
                c26158CUo.A01 = AbstractC22354AkF.A0D();
                InterfaceC76673fl interfaceC76673fl11 = c1AeA0D14.A00.A00;
                c26158CUo.A04 = (C40321pS) AbstractC272018e.A09(interfaceC76673fl11, 16689);
                c26158CUo.A03 = C273318u.A03(interfaceC76673fl11, 67373);
                c26158CUo.A02 = C273318u.A03(interfaceC76673fl11, 67372);
                c27276Crp = c26158CUo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1247:
                return new G1A();
            case 1248:
                C1Ae c1AeA0D15 = AbstractC93764aE.A0D(c45u);
                CUG cug = new CUG();
                cug.A01 = c1AeA0D15;
                cug.A00 = C18N.A0D();
                InterfaceC76673fl interfaceC76673fl12 = c1AeA0D15.A00.A00;
                cug.A03 = C273318u.A03(interfaceC76673fl12, 49277);
                cug.A02 = C273318u.A03(interfaceC76673fl12, 66026);
                c27276Crp = cug;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1249:
                return new D0L();
            case 1250:
                return new D3D();
            case 1251:
                return new C175548Hi();
            case 1252:
                return new C27418Cui();
            case 1253:
                return new C26511Cek();
            case 1254:
                return new C22470AmA();
            case 1255:
                AnonymousClass473 anonymousClass473A0V4 = AbstractC165647oU.A0V(obj);
                C26182CWq c26182CWq = new C26182CWq();
                c26182CWq.A00 = C273518x.A00(16414);
                c26182CWq.A01 = AbstractC29061Hl.A02(anonymousClass473A0V4, 82862);
                c26182CWq.A02 = AbstractC29061Hl.A02(anonymousClass473A0V4, 66406);
                cwq = c26182CWq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1256:
                FbUserSession fbUserSessionA0A14 = AbstractC93764aE.A0A(obj);
                CUF cuf = new CUF();
                cuf.A00 = fbUserSessionA0A14;
                cuf.A03 = AbstractC165607oQ.A0J();
                cuf.A01 = AbstractC22354AkF.A0N();
                cuf.A02 = C273318u.A00(83174);
                cwq = cuf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1257:
                FbUserSession fbUserSessionA0A15 = AbstractC93764aE.A0A(obj);
                C27358CtM c27358CtM = new C27358CtM();
                c27358CtM.A00 = fbUserSessionA0A15;
                c27358CtM.A01 = C273518x.A00(16414);
                c27358CtM.A03 = AbstractC29061Hl.A02(fbUserSessionA0A15, 82862);
                c27358CtM.A05 = C273518x.A00(66715);
                c27358CtM.A04 = AbstractC29061Hl.A02(fbUserSessionA0A15, 66406);
                c27358CtM.A06 = C273518x.A00(68528);
                c27358CtM.A02 = C273318u.A00(101086);
                c27358CtM.A08 = AnonymousClass016.A00(C0RG.A0C, C29476DtF.A00);
                c27358CtM.A07 = C273318u.A00(98419);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27358CtM;
            case 1258:
                FbUserSession fbUserSessionA0A16 = AbstractC93764aE.A0A(obj);
                C27359CtN c27359CtN = new C27359CtN();
                c27359CtN.A00 = fbUserSessionA0A16;
                c27359CtN.A01 = C273518x.A00(16414);
                c27359CtN.A03 = AbstractC29061Hl.A02(fbUserSessionA0A16, 82862);
                c27359CtN.A05 = C273518x.A00(66715);
                c27359CtN.A04 = AbstractC29061Hl.A02(fbUserSessionA0A16, 66406);
                c27359CtN.A06 = C273518x.A00(68528);
                c27359CtN.A02 = C273318u.A00(101086);
                c27359CtN.A08 = AnonymousClass016.A00(C0RG.A0C, C29477DtG.A00);
                c27359CtN.A07 = C273318u.A00(98419);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27359CtN;
            case 1259:
                return new C81463qK();
            case 1260:
                return new C40850JVc();
            case 1261:
                return new C127335zE();
            case 1262:
                return new D21();
            case 1263:
                C1Ae c1AeA0D16 = AbstractC93764aE.A0D(c45u);
                C26107CSa c26107CSa = new C26107CSa();
                c26107CSa.A00 = c1AeA0D16;
                c26107CSa.A01 = AbstractC165647oU.A0L(c1AeA0D16, 65696);
                cwq = c26107CSa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1264:
                return new C23205Ayx();
            case 1265:
                return C9H5.A01(obj);
            case 1266:
                C1Ae c1AeA0D17 = AbstractC93764aE.A0D(c45u);
                CZC czc = new CZC();
                czc.A00 = c1AeA0D17;
                InterfaceC76673fl interfaceC76673fl13 = c1AeA0D17.A00.A00;
                czc.A02 = C273318u.A03(interfaceC76673fl13, 83191);
                czc.A03 = C273318u.A03(interfaceC76673fl13, 131615);
                czc.A01 = C273318u.A03(interfaceC76673fl13, 65696);
                czc.A04 = AbstractC93734aB.A0W();
                c27276Crp = czc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1267:
                return C9H5.A00();
            case 1268:
                return new C135296Vz();
            case 1269:
                return new C135286Vy(AbstractC93764aE.A0D(c45u));
            case 1270:
                return new C26427CdI();
            case 1271:
                C1Ae c1AeA0D18 = AbstractC93764aE.A0D(c45u);
                D9C d9c = new D9C();
                d9c.A00 = c1AeA0D18;
                InterfaceC76673fl interfaceC76673fl14 = c1AeA0D18.A00.A00;
                d9c.A01 = C273318u.A03(interfaceC76673fl14, 83188);
                d9c.A02 = C273318u.A03(interfaceC76673fl14, 67969);
                d9c.A03 = C273318u.A03(interfaceC76673fl14, 68887);
                c27276Crp = d9c;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1272:
                return new C26428CdJ();
            case 1273:
                return new NCJ();
            case 1274:
                return new C104494uz();
            case 1275:
                C1Ae c1AeA0D19 = AbstractC93764aE.A0D(c45u);
                FBMMessageExpirationNUXToggleStateSync fBMMessageExpirationNUXToggleStateSync = new FBMMessageExpirationNUXToggleStateSync();
                fBMMessageExpirationNUXToggleStateSync.A00 = c1AeA0D19;
                InterfaceC76673fl interfaceC76673fl15 = c1AeA0D19.A00.A00;
                fBMMessageExpirationNUXToggleStateSync.A02 = C273318u.A03(interfaceC76673fl15, 131125);
                fBMMessageExpirationNUXToggleStateSync.A01 = C273518x.A00(67421);
                fBMMessageExpirationNUXToggleStateSync.A03 = C273318u.A03(interfaceC76673fl15, 98703);
                c27276Crp = fBMMessageExpirationNUXToggleStateSync;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1276:
                C1Ae c1AeA0D20 = AbstractC93764aE.A0D(c45u);
                MessageExpirationHandler messageExpirationHandler = new MessageExpirationHandler();
                messageExpirationHandler.A00 = c1AeA0D20;
                InterfaceC76673fl interfaceC76673fl16 = c1AeA0D20.A00.A00;
                messageExpirationHandler.A04 = C273318u.A03(interfaceC76673fl16, 131125);
                messageExpirationHandler.A01 = C273318u.A03(interfaceC76673fl16, 82130);
                messageExpirationHandler.A02 = C273518x.A00(67421);
                messageExpirationHandler.A05 = C273518x.A00(16431);
                messageExpirationHandler.A03 = C273518x.A00(83197);
                c27276Crp = messageExpirationHandler;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1277:
                return new D9I();
            case 1278:
                return new C22948AuL();
            case 1279:
                FbUserSession fbUserSessionA0A17 = AbstractC93764aE.A0A(obj);
                messengerMetaAiRealTimeSessionController = new MessengerMetaAiRealTimeSessionController();
                messengerMetaAiRealTimeSessionController.A00 = fbUserSessionA0A17;
                messengerMetaAiRealTimeSessionController.A03 = AbstractC165607oQ.A0O();
                messengerMetaAiRealTimeSessionController.A05 = AbstractC165607oQ.A0M();
                messengerMetaAiRealTimeSessionController.A01 = C273518x.A00(67782);
                messengerMetaAiRealTimeSessionController.A04 = C273318u.A00(67477);
                Integer num3 = C0RG.A0C;
                messengerMetaAiRealTimeSessionController.A0C = AbstractC22363AkO.A0t(num3, messengerMetaAiRealTimeSessionController, 8);
                C25819CEh c25819CEh = new C25819CEh();
                c25819CEh.A00 = fbUserSessionA0A17;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                messengerMetaAiRealTimeSessionController.A08 = c25819CEh;
                messengerMetaAiRealTimeSessionController.A0D = AnonymousClass016.A00(num3, C29569Dum.A00);
                Integer num4 = C0RG.A00;
                messengerMetaAiRealTimeSessionController.A0A = AbstractC22363AkO.A0t(num4, messengerMetaAiRealTimeSessionController, 6);
                messengerMetaAiRealTimeSessionController.A0B = AbstractC22363AkO.A0t(num4, messengerMetaAiRealTimeSessionController, 7);
                messengerMetaAiRealTimeSessionController.A0E = AbstractC22363AkO.A0t(num4, messengerMetaAiRealTimeSessionController, 9);
                messengerMetaAiRealTimeSessionController.A0F = AbstractC22363AkO.A0t(num4, messengerMetaAiRealTimeSessionController, 10);
                messengerMetaAiRealTimeSessionController.A07 = AbstractC29061Hl.A02(fbUserSessionA0A17, 66035);
                messengerMetaAiRealTimeSessionController.A06 = AbstractC29061Hl.A02(fbUserSessionA0A17, 69091);
                messengerMetaAiRealTimeSessionController.A02 = C273318u.A00(68208);
                messengerMetaAiRealTimeSessionController.A0G = AbstractC22363AkO.A0t(num4, messengerMetaAiRealTimeSessionController, 11);
                if (C18N.A1X(C1CO.A08(), 36325665159797432L)) {
                    MetaAiRsysSdk metaAiRsysSdk = (MetaAiRsysSdk) messengerMetaAiRealTimeSessionController.A0F.getValue();
                    C24750yX.A0G(metaAiRsysSdk, 2);
                    D9q d9q = new D9q();
                    d9q.A01 = fbUserSessionA0A17;
                    d9q.A06 = metaAiRsysSdk;
                    d9q.A02 = AbstractC29061Hl.A02(fbUserSessionA0A17, 82584);
                    d9q.A09 = "";
                    d9q.A03 = AbstractC165607oQ.A0L();
                    d9q.A04 = (C166767qn) C1C7.A05(fbUserSessionA0A17, 68006);
                    d9q.A0B = AbstractC22363AkO.A0t(num3, d9q, 13);
                    d9q.A0C = AbstractC22363AkO.A0t(num3, d9q, 14);
                    d9q.A05 = new C27578Cxw(d9q);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    messengerMetaAiRealTimeSessionController.A09 = d9q;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return messengerMetaAiRealTimeSessionController;
            case 1280:
                return Collator.getInstance((Locale) AbstractC272018e.A06(98392));
            case 1281:
                Collator collator = Collator.getInstance((Locale) AbstractC272018e.A06(98392));
                collator.setStrength(0);
                collator.setDecomposition(1);
                return collator;
            case 1282:
                Locale locale = (Locale) AbstractC272018e.A06(98392);
                String string = locale.toString();
                if ("ja".equalsIgnoreCase(string) || "ja_JP".equalsIgnoreCase(string)) {
                    locale = new Locale("ja@collation=phonebook");
                }
                return Collator.getInstance(locale);
            case 1283:
                return new C27712D0x();
            case 1284:
                FbUserSession fbUserSessionA0A18 = AbstractC93764aE.A0A(obj);
                C96934gO c96934gO = new C96934gO();
                c96934gO.A00 = fbUserSessionA0A18;
                c96934gO.A01 = AbstractC29061Hl.A02(fbUserSessionA0A18, 82298);
                c96934gO.A04 = new ReentrantReadWriteLock();
                c96934gO.A03 = AbstractC165607oQ.A1B();
                c96934gO.A02 = new C22497Amb(c96934gO, 14);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c96934gO;
            case 1285:
                return BPV.A00(c45u);
            case 1286:
                return new C31951Xi(AbstractC93764aE.A0D(c45u));
            case 1287:
                FbUserSession fbUserSessionA0A19 = AbstractC93764aE.A0A(obj);
                C26178CWh c26178CWh = new C26178CWh();
                c26178CWh.A00 = C18N.A0L();
                c26178CWh.A01 = ((FbUserSessionImpl) fbUserSessionA0A19).A00;
                cwq = c26178CWh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1288:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                C28061Ce c28061Ce = C126815yE.A05;
                C24750yX.A0G(fbUserSession2, 1);
                C126815yE c126815yE = new C126815yE();
                c126815yE.A00 = fbUserSession2;
                c126815yE.A01 = C18N.A0L();
                cwq = c126815yE;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1289:
                return new C81333q7((FbUserSession) obj);
            case 1290:
                FbUserSession fbUserSessionA0A20 = AbstractC93764aE.A0A(obj);
                C26132CTd c26132CTd = new C26132CTd();
                c26132CTd.A00 = fbUserSessionA0A20;
                c26132CTd.A02 = AbstractC29061Hl.A02(fbUserSessionA0A20, 65710);
                c26132CTd.A01 = AbstractC22354AkF.A0P();
                cwq = c26132CTd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1291:
                return new C81433qH((FbUserSession) obj);
            case 1292:
                return new C27185CqG();
            case 1293:
                return new C81443qI((FbUserSession) obj);
            case 1294:
                return new C62R();
            case 1295:
                return new D4K();
            case 1296:
                return new C27041Cns();
            case 1297:
                return new C27184CqF();
            case 1298:
                return new C56672gK();
            case 1299:
                return new StartCastCallUseCase();
            case 1300:
                return new C26574Cfx();
            case 1301:
                return new SilverstoneSocialProofRepository();
            case 1302:
                return new C81453qJ((FbUserSession) obj);
            case 1303:
                return new DetectController();
            case 1304:
                return new C27831D8n();
            case 1305:
                FbUserSession fbUserSessionA0A21 = AbstractC93764aE.A0A(obj);
                CXF cxf = new CXF();
                cxf.A00 = fbUserSessionA0A21;
                cxf.A03 = AnonymousClass001.A0w();
                cxf.A04 = new ReentrantReadWriteLock();
                cxf.A02 = (C112695Px) AbstractC93754aD.A0l(82912);
                cxf.A01 = AbstractC22354AkF.A0A();
                cwq = cxf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1306:
                return new D15();
            case 1307:
                return new NotesCreationIntentHandler();
            case 1308:
                return new C27621Cym();
            case 1309:
                return new C27056Co7();
            case 1310:
                FbUserSession fbUserSessionA0A22 = AbstractC93764aE.A0A(obj);
                OnDeviceMemoriesController onDeviceMemoriesController = new OnDeviceMemoriesController();
                onDeviceMemoriesController.A00 = fbUserSessionA0A22;
                onDeviceMemoriesController.A09 = AnonymousClass016.A00(C0RG.A0C, C29338Dr1.A00);
                onDeviceMemoriesController.A05 = C273318u.A00(67997);
                onDeviceMemoriesController.A06 = C273318u.A00(82883);
                onDeviceMemoriesController.A04 = C273518x.A00(66715);
                onDeviceMemoriesController.A03 = C273518x.A00(131927);
                onDeviceMemoriesController.A02 = C273518x.A00(16691);
                onDeviceMemoriesController.A08 = AbstractC93744aC.A10();
                onDeviceMemoriesController.A01 = C273518x.A00(98397);
                cwq = onDeviceMemoriesController;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1311:
                return new C28389DZa();
            case 1312:
                return new C22572Anr();
            case 1313:
                return new C141056il();
            case 1314:
                return new C146386sU();
            case 1315:
                return new C147436uE();
            case 1316:
                return new C26919Cli();
            case 1317:
                return new C30263EFq((FbUserSession) obj);
            case 1318:
                return new C71T();
            case 1319:
                return new C146616sr();
            case 1320:
                return new C146886tJ();
            case 1321:
                return new C5QW();
            case 1322:
                return new C40900JXd();
            case 1323:
                return ((HTL) AbstractC272018e.A06(145)).A1R(FbInjector.A00().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c));
            case 1324:
                return new C26596CgL();
            case 1325:
                return new C26597CgM();
            case 1326:
                return new C21267AEw();
            case 1327:
                C1Ae c1AeA0D21 = AbstractC93764aE.A0D(c45u);
                CUO cuo = new CUO();
                cuo.A01 = c1AeA0D21;
                cuo.A00 = C18N.A0D();
                InterfaceC76673fl interfaceC76673fl17 = c1AeA0D21.A00.A00;
                cuo.A04 = C273318u.A03(interfaceC76673fl17, 49277);
                cuo.A02 = C273318u.A03(interfaceC76673fl17, 83246);
                cuo.A03 = C273318u.A03(interfaceC76673fl17, 66026);
                c27276Crp = cuo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1328:
                C1Ae c1AeA0D22 = AbstractC93764aE.A0D(c45u);
                CTZ ctz = new CTZ();
                ctz.A00 = c1AeA0D22;
                InterfaceC76673fl interfaceC76673fl18 = c1AeA0D22.A00.A00;
                ctz.A02 = C273318u.A03(interfaceC76673fl18, 82658);
                ctz.A01 = C273318u.A03(interfaceC76673fl18, 69308);
                c27276Crp = ctz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1329:
                FbUserSession fbUserSessionA0A23 = AbstractC93764aE.A0A(obj);
                CUM cum = new CUM();
                cum.A00 = fbUserSessionA0A23;
                cum.A01 = C273518x.A00(16445);
                cum.A02 = AbstractC29061Hl.A02(fbUserSessionA0A23, 83282);
                cum.A03 = AbstractC93744aC.A10();
                cwq = cum;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1330:
                return new C27182CqD();
            case 1331:
                return new DHX();
            case 1332:
                return new C48280MyX();
            case 1333:
                return C1C7.A05(AbstractC165617oR.A0i(obj), ((C41321rL) C272118f.A01(66086)).A04() ? 83255 : 83254);
            case 1334:
                FbUserSession fbUserSessionA0A24 = AbstractC93764aE.A0A(obj);
                ContactsMailboxFetcher contactsMailboxFetcher = new ContactsMailboxFetcher();
                contactsMailboxFetcher.A00 = fbUserSessionA0A24;
                contactsMailboxFetcher.A02 = AbstractC29061Hl.A02(fbUserSessionA0A24, 82003);
                contactsMailboxFetcher.A01 = AbstractC29061Hl.A02(fbUserSessionA0A24, 99116);
                contactsMailboxFetcher.A03 = C273318u.A00(83290);
                contactsMailboxFetcher.A04 = C273518x.A00(66086);
                cwq = contactsMailboxFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1335:
                FbUserSession fbUserSessionA0A25 = AbstractC93764aE.A0A(obj);
                DQD dqd = new DQD();
                dqd.A01 = fbUserSessionA0A25;
                Context contextA0D2 = C18N.A0D();
                dqd.A00 = contextA0D2;
                dqd.A04 = AbstractC29061Hl.A02(fbUserSessionA0A25, 99461);
                dqd.A02 = AbstractC29061Hl.A02(fbUserSessionA0A25, 83256);
                dqd.A05 = ((GCH) C273418w.A0D(dqd.A04)).A01(contextA0D2);
                dqd.A03 = C273318u.A00(83290);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dqd;
            case 1336:
                FbUserSession fbUserSessionA0A26 = AbstractC93764aE.A0A(obj);
                Ff5 ff5 = new Ff5();
                ff5.A01 = fbUserSessionA0A26;
                ff5.A02 = C273518x.A00(284);
                ff5.A03 = AbstractC29061Hl.A02(fbUserSessionA0A26, 65851);
                ff5.A04 = C273518x.A00(66086);
                ff5.A00 = C18N.A0D();
                cwq = ff5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1337:
                FbUserSession fbUserSessionA0A27 = AbstractC93764aE.A0A(obj);
                C122855qP c122855qP = new C122855qP();
                c122855qP.A00 = fbUserSessionA0A27;
                c122855qP.A02 = AbstractC29061Hl.A02(fbUserSessionA0A27, 83253);
                c122855qP.A01 = C273318u.A00(81995);
                c122855qP.A03 = C273518x.A00(82656);
                C271918d.A00(99459).get();
                c122855qP.A04 = new C122875qR(fbUserSessionA0A27);
                c122855qP.A06 = C0RG.A0C;
                c122855qP.A05 = ((C122885qS) AbstractC93734aB.A0L(fbUserSessionA0A27, 82076).get()).A00();
                cwq = c122855qP;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1338:
                return new C123135qw();
            case 1339:
                return C1C7.A05(AbstractC165617oR.A0i(obj), ((C41321rL) C272118f.A01(66086)).A04() ? 83261 : 83260);
            case 1340:
                FbUserSession fbUserSessionA0A28 = AbstractC93764aE.A0A(obj);
                ThreadsMailboxFetcher threadsMailboxFetcher = new ThreadsMailboxFetcher();
                threadsMailboxFetcher.A00 = fbUserSessionA0A28;
                threadsMailboxFetcher.A02 = AbstractC29061Hl.A02(fbUserSessionA0A28, 81998);
                threadsMailboxFetcher.A01 = AbstractC29061Hl.A02(fbUserSessionA0A28, 99116);
                threadsMailboxFetcher.A03 = C273318u.A00(83290);
                threadsMailboxFetcher.A04 = C273518x.A00(66086);
                cwq = threadsMailboxFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1341:
                FbUserSession fbUserSessionA0A29 = AbstractC93764aE.A0A(obj);
                DQE dqe = new DQE();
                dqe.A01 = fbUserSessionA0A29;
                Context contextA0D3 = C18N.A0D();
                dqe.A00 = contextA0D3;
                dqe.A03 = AbstractC29061Hl.A02(fbUserSessionA0A29, 99461);
                dqe.A04 = AbstractC29061Hl.A02(fbUserSessionA0A29, 83262);
                dqe.A05 = ((GCH) C273418w.A0D(dqe.A03)).A02(contextA0D3);
                dqe.A02 = C273318u.A00(83290);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return dqe;
            case 1342:
                FbUserSession fbUserSessionA0A30 = AbstractC93764aE.A0A(obj);
                C32910Fed c32910Fed = new C32910Fed();
                c32910Fed.A00 = fbUserSessionA0A30;
                c32910Fed.A03 = C273518x.A00(68565);
                c32910Fed.A01 = C273318u.A00(82657);
                c32910Fed.A02 = C273518x.A00(66086);
                cwq = c32910Fed;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1343:
                FbUserSession fbUserSessionA0A31 = AbstractC93764aE.A0A(obj);
                C122925qY c122925qY = new C122925qY();
                c122925qY.A00 = fbUserSessionA0A31;
                c122925qY.A03 = AbstractC29061Hl.A02(fbUserSessionA0A31, 83259);
                c122925qY.A01 = C273518x.A00(82656);
                c122925qY.A02 = C273318u.A00(83258);
                C271918d.A00(99459).get();
                c122925qY.A04 = new C122875qR(fbUserSessionA0A31);
                c122925qY.A06 = C0RG.A0C;
                c122925qY.A05 = ((C122885qS) AbstractC93734aB.A0L(fbUserSessionA0A31, 82076).get()).A00();
                cwq = c122925qY;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1344:
                AnonymousClass473 anonymousClass473A0V5 = AbstractC165647oU.A0V(obj);
                MsysNotesCustomAudienceFetcher msysNotesCustomAudienceFetcher = new MsysNotesCustomAudienceFetcher();
                msysNotesCustomAudienceFetcher.A00 = AbstractC29061Hl.A02(anonymousClass473A0V5, 65710);
                cwq = msysNotesCustomAudienceFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1345:
                FbUserSession fbUserSessionA0A32 = AbstractC93764aE.A0A(obj);
                MsysNotesCustomAudienceMutator msysNotesCustomAudienceMutator = new MsysNotesCustomAudienceMutator();
                msysNotesCustomAudienceMutator.A00 = fbUserSessionA0A32;
                msysNotesCustomAudienceMutator.A01 = AbstractC29061Hl.A02(fbUserSessionA0A32, 65710);
                cwq = msysNotesCustomAudienceMutator;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1346:
                return new AnonymousClass804();
            case 1347:
                return new C27151Cpi();
            case 1348:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession3, 0);
                C28295DTp c28295DTp = new C28295DTp();
                c28295DTp.A00 = fbUserSession3;
                c28295DTp.A01 = C1CO.A03();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C26129CTa c26129CTa = new C26129CTa();
                c26129CTa.A00 = fbUserSession3;
                c26129CTa.A01 = c28295DTp;
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                if (qPLInstance == null) {
                    throw AnonymousClass001.A0O();
                }
                c26129CTa.A02 = qPLInstance;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                CYC cyc = new CYC();
                cyc.A01 = c26129CTa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cyc;
            case 1349:
                return new D34();
            case 1350:
                return new C27532Cwo();
            case 1351:
                return new C26938Cm1();
            case 1352:
                return new WriteWithAiService();
            case C0265MC.android_traffic_qoe.__CONFIG__ /* 1353 */:
                return new C27759D2u();
            case 1354:
                return new C27157Cpo();
            case 1355:
                return new C27355CtJ();
            case 1356:
                return new Cn6();
            case 1357:
                return new C27049Co0();
            case 1358:
                return new PermissionsManager();
            case 1359:
                return new C27196CqR();
            case 1360:
                return new D3A();
            case 1361:
                return new C27074CoR();
            case 1362:
                FbUserSession fbUserSessionA0A33 = AbstractC93764aE.A0A(obj);
                CRi cRi = new CRi();
                cRi.A00 = fbUserSessionA0A33;
                cwq = cRi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1363:
                return new C27755D2q();
            case 1364:
                return new C25836CGe(AbstractC165647oU.A0C(obj).getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009c));
            case 1365:
                return new C27063CoE();
            case 1366:
                return new CZw();
            case 1367:
                return new C27656CzR();
            case 1368:
                return new C26238CZx();
            case 1369:
                return new AnonymousClass535();
            case 1370:
                return new C118565i9();
            case 1371:
                return new D0Y();
            case 1372:
                return new C27405CuS();
            case 1373:
                return new C152377Au();
            case 1374:
                return new GFE();
            case 1375:
                return new C61M();
            case 1376:
                return new C26471Ce6();
            case 1377:
                return new C27706D0q();
            case 1378:
                return new C111525Ku();
            case 1379:
                return new D16();
            case 1380:
                return new C26560Cfj();
            case 1381:
                return new CFZ();
            case 1382:
                return new D1E();
            case 1383:
                return new C61K((FbUserSession) obj);
            case 1384:
                return new C27569Cxn();
            case 1385:
                return new C34297GHb();
            case 1386:
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession4, 1);
                C27362CtR c27362CtR = new C27362CtR();
                c27362CtR.A01 = fbUserSession4;
                Context contextA0D4 = C18N.A0D();
                c27362CtR.A00 = contextA0D4;
                c27362CtR.A03 = C27791Ba.A00(contextA0D4, 65619);
                c27362CtR.A04 = C273318u.A01(contextA0D4, 99300);
                c27362CtR.A06 = AbstractC29061Hl.A02(fbUserSession4, 82892);
                c27362CtR.A05 = AbstractC29061Hl.A02(fbUserSession4, 65768);
                c27362CtR.A09 = AbstractC42831uN.A02(AbstractC42501to.A00);
                c27362CtR.A07 = new ConcurrentHashMap();
                c27362CtR.A08 = C22475AmF.A06(C0RG.A01, c27362CtR, 46);
                C1Dq c1DqA00 = C1Dq.A00(C273418w.A0D(c27362CtR.A03));
                c1DqA00.A05(new C28352DVv(c27362CtR, 1), C18M.A00(10));
                c27362CtR.A02 = c1DqA00.A02();
                c27276Crp = c27362CtR;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27276Crp;
            case 1387:
                return new FXFBAccessLibrarySSOAndRegFlagAppJob();
            case 1388:
                return new FXFBWaffleHoldoutGatingAppJob();
            case 1389:
                C27486Cvv c27486Cvv = new C27486Cvv();
                c27486Cvv.A00 = AbstractC93734aB.A0X();
                cwq = c27486Cvv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1390:
                return new C22539AnJ();
            case 1391:
                return new C26818Ck3();
            case 1392:
                FbUserSession fbUserSessionA0A34 = AbstractC93764aE.A0A(obj);
                NotePromptsLoader notePromptsLoader = new NotePromptsLoader();
                notePromptsLoader.A01 = fbUserSessionA0A34;
                notePromptsLoader.A03 = C273518x.A00(67028);
                notePromptsLoader.A04 = AbstractC29061Hl.A02(fbUserSessionA0A34, 100762);
                notePromptsLoader.A07 = (C27184CqF) C1C7.A05(fbUserSessionA0A34, 83217);
                notePromptsLoader.A05 = AbstractC22354AkF.A0P();
                Integer num5 = C0RG.A0C;
                notePromptsLoader.A0A = C29681Dwa.A00(num5, notePromptsLoader, 19);
                notePromptsLoader.A09 = C29681Dwa.A00(num5, notePromptsLoader, 18);
                notePromptsLoader.A02 = AbstractC93734aB.A0d();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return notePromptsLoader;
            case 1393:
                return new C26550CfY();
            case 1394:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                AiNotesLoader aiNotesLoader = new AiNotesLoader();
                aiNotesLoader.A00 = contextA0C4;
                aiNotesLoader.A02 = (C56662gH) C272118f.A01(16824);
                aiNotesLoader.A03 = AbstractC93734aB.A0d();
                cwq = aiNotesLoader;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1395:
                return new C36221hO((Context) obj);
            case 1396:
                FbUserSession fbUserSessionA0A35 = AbstractC93764aE.A0A(obj);
                MusicListGraphQLOptimalFetcher musicListGraphQLOptimalFetcher = new MusicListGraphQLOptimalFetcher();
                musicListGraphQLOptimalFetcher.A00 = fbUserSessionA0A35;
                musicListGraphQLOptimalFetcher.A05 = AnonymousClass001.A0t();
                musicListGraphQLOptimalFetcher.A03 = (C27455CvO) C272118f.A01(100977);
                musicListGraphQLOptimalFetcher.A02 = C273518x.A00(83212);
                musicListGraphQLOptimalFetcher.A01 = AbstractC22354AkF.A0P();
                cwq = musicListGraphQLOptimalFetcher;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cwq;
            case 1397:
                return new C27178Cq9();
            case 1398:
                return new C27970DGs();
            case 1399:
                return new C27181CqC();
            case 1400:
                return new C27360CtO();
            case 1401:
                return new C27253CrR();
            default:
                throw AnonymousClass001.A0T(AnonymousClass000.A00(5).concat(String.valueOf(i)));
        }
    }
}
