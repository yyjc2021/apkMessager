package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.243 */
/* loaded from: classes2.dex */
public final class AnonymousClass243 {
    public static final Map A05;
    public final AtomicInteger A00;
    public final boolean A01;
    public final AnonymousClass242 A02;
    public final InterfaceC89564Ft A03;
    public final ConcurrentLinkedQueue A04;

    static {
        C03R c03r = new C03R("application_init", new AnonymousClass244[]{AnonymousClass244.A0I});
        AnonymousClass244 anonymousClass244 = AnonymousClass244.A0J;
        AnonymousClass244 anonymousClass2442 = AnonymousClass244.A0N;
        C03R c03r2 = new C03R("native_newsfeed_enter", new AnonymousClass244[]{anonymousClass244, anonymousClass2442});
        AnonymousClass244 anonymousClass2443 = AnonymousClass244.A0O;
        C03R c03r3 = new C03R("native_newsfeed_exit", new AnonymousClass244[]{anonymousClass244, anonymousClass2443});
        AnonymousClass244 anonymousClass2444 = AnonymousClass244.A0H;
        A05 = C05A.A0D(c03r, c03r2, c03r3, new C03R("app_foregrounded", new AnonymousClass244[]{anonymousClass2444, anonymousClass2442}), new C03R("app_backgrounded", new AnonymousClass244[]{anonymousClass2444, anonymousClass2443}));
    }

    public AnonymousClass243(AnonymousClass242 anonymousClass242, InterfaceC89564Ft interfaceC89564Ft, boolean z) {
        C24750yX.A0G(interfaceC89564Ft, 1);
        C24750yX.A0G(anonymousClass242, 3);
        this.A03 = interfaceC89564Ft;
        this.A01 = z;
        this.A02 = anonymousClass242;
        this.A00 = new AtomicInteger();
        this.A04 = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Removed duplicated region for block: B:743:0x02ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        String str;
        AnonymousClass244[] anonymousClass244Arr;
        AnonymousClass244 anonymousClass244;
        AnonymousClass244 anonymousClass2442;
        AnonymousClass244 anonymousClass2443;
        AnonymousClass244 anonymousClass2444;
        Object objPeek = this.A04.peek();
        C468424f c468424f = (C468424f) objPeek;
        if (c468424f != null) {
            AbstractC63322tj abstractC63322tj = c468424f.A01;
            ArrayList arrayList = new ArrayList();
            C468524g c468524g = new C468524g(c468424f, this);
            int[] iArr = c468424f.A03;
            int length = iArr.length;
            synchronized (objPeek) {
                c468424f.A00 = new HashSet(length);
            }
            for (int i : iArr) {
                HashSet hashSet = c468424f.A00;
                if (hashSet == null) {
                    throw AnonymousClass001.A0O();
                }
                hashSet.add(Integer.valueOf(i));
                String str2 = c468424f.A02;
                boolean z = abstractC63322tj.A00;
                C468724i c468724i = new C468724i(0);
                switch (i) {
                    case 0:
                        str = "com.facebook.account.common.logging.AccountSwitchPerfLogger#onAppBackgroundedMarker";
                        break;
                    case 1:
                        str = "com.facebook.acradi.criticaldata.setter.AcraCriticalDataController#init";
                        break;
                    case 2:
                        str = "com.facebook.apk_testing.ApkTestingExposureLogger#init";
                        break;
                    case 3:
                        str = "com.facebook.appcomponentmanager.appinit.PreTosAppInit#enableFlagClear";
                        break;
                    case 4:
                        str = "com.facebook.appperf.timeout.apps.M4aTimeoutConfigInitializer#firstAppForeground";
                        break;
                    case 5:
                        str = "com.facebook.appperf.timeout.apps.M4aTimeoutConfigInitializer#appInit";
                        break;
                    case 6:
                        str = "com.facebook.appperf.ttrc.TTRCTraceAppJob#backgroundedImmediate";
                        break;
                    case 7:
                        str = "com.facebook.art.dexlogger.fb4a.ReportAndroidDexInfoAppJob#run";
                        break;
                    case 8:
                        str = "com.facebook.audience.wearable.cache.WearablesDeviceInfoCacheAppJob#loadWearablesDeviceInfoCache";
                        break;
                    case 9:
                        str = "com.facebook.base.startup.injectionreporter.impl.EarlyInjectionReporterImpl#sendReports";
                        break;
                    case 10:
                        str = "com.facebook.battery.animatorleakdetector.fbimpl.FbAnimatorLeakDetector#init";
                        break;
                    case 11:
                        str = "com.facebook.battery.animatorleakdetector.fbimpl.FbAnimatorLeakDetector#onBackgroundAppJob";
                        break;
                    case 12:
                        str = "com.facebook.battery.samsunglegacy.SamsungWarningNotificationLogger#init";
                        break;
                    case 13:
                        str = "com.facebook.battery.samsunglegacy.SamsungWarningNotificationLogger#onTransition";
                        break;
                    case 14:
                        str = "com.facebook.browser.lite.extensions.autofill.facebook.datamanager.FBAutofillDataManagerInit#init";
                        break;
                    case 15:
                        str = "com.facebook.common.coldstartexperiments.writer.module.FbColdStartExperimentsWriter#init";
                        break;
                    case 16:
                        str = "com.facebook.common.i18n.zawgyi.ZawgyiFontDetectorIntegration#onUserEnteredApp";
                        break;
                    case 17:
                        str = "com.facebook.common.i18n.zawgyi.ZawgyiFontDetectorIntegration#onUserLeftApp";
                        break;
                    case 18:
                        str = "com.facebook.common.init.impl.FbSharedPreferenceInitializer#syncStartupCacheForNextColdStart";
                        break;
                    case 19:
                        str = "com.facebook.common.lsplugins.accountchangecachecleaner.AccountChangeCacheCleaner#onLoginQueriesComplete";
                        break;
                    case 20:
                        str = "com.facebook.common.memory.frameworkoemleakfix.di.FrameworkOemLeakFixHelper#init";
                        break;
                    case 21:
                        str = "com.facebook.common.netchecker.AndroidNetChecker#init";
                        break;
                    case 22:
                        str = "com.facebook.common.netchecker.AndroidNetChecker#onForegroundAppJob";
                        break;
                    case 23:
                        str = "com.facebook.common.netchecker.NetChecker#init";
                        break;
                    case 24:
                        str = "com.facebook.common.netchecker.NetChecker#onForegroundAppJob";
                        break;
                    case 25:
                        str = "com.facebook.common.network.FbNetworkManager#init";
                        break;
                    case 26:
                        str = "com.facebook.common.networkmonitor.NetworkConnectionMonitor#init";
                        break;
                    case 27:
                        str = "com.facebook.common.startupconfig.init.StartupConfigsIniter#init";
                        break;
                    case 28:
                        str = "com.facebook.composer.media.picker.iggallerycard.IGGalleryCardBackgroundedAppJob#onAppBackgrounded";
                        break;
                    case 29:
                        str = "com.facebook.composer.media.picker.sfvToReel.SfvToReelsRetrieveOptInStateAppJob#onFirstAppForegroundeded";
                        break;
                    case 30:
                        str = "com.facebook.composer.media.picker.sfvToReel.SfvToReelsRetrieveOptInStateAppJob#onLoginComplete";
                        break;
                    case 31:
                        str = "com.facebook.composer.publish.PendingStoryRestoreCoordinator#onAppInit";
                        break;
                    case 32:
                        str = "com.facebook.composer.publish.PendingStoryRestoreCoordinator#onAppBackgrounded";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        str = "com.facebook.composer.publish.PendingStoryRestoreCoordinator#onAppForegrounded";
                        break;
                    case 34:
                        str = "com.facebook.composer.publish.StoriesTrayVisibilityChangeLogger#onFirstAppForegrounded";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                        str = "com.facebook.composer.publish.StoriesTrayVisibilityChangeLogger#onLoginComplete";
                        break;
                    case 36:
                        str = "com.facebook.composer.publish.cache.pendingstory.voltron.PendingStoryStoreAppJobForMessenger#init";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                        str = "com.facebook.crossappvalue.FBMMessengerExposures#init";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                        str = "com.facebook.crossposting.configManager.FBUnifiedXpostingConfigsInit#firstAppForegroundedInit";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                        str = "com.facebook.darts.DartsLoggerAppJob#onAppBackgroundedTrigger";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                        str = "com.facebook.darts.FileDartsLoggerAppJob#onAppForegroundedImmediateTrigger";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                        str = "com.facebook.darts.FileDartsLoggerAppJob#onAppBackgroundedTrigger";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                        str = "com.facebook.darts.MLDWDartsLoggerAppJob#onAppForegroundedImmediateTrigger";
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                        str = "com.facebook.database.olddbcleaner.OldDatabasesCleaner#init";
                        break;
                    case 44:
                        str = "com.facebook.debug.perfoverlay.PerfOverlayAppJob#onJobEnter";
                        break;
                    case 45:
                        str = "com.facebook.debug.perfoverlay.PerfOverlayAppJob#onJobExit";
                        break;
                    case 46:
                        str = "com.facebook.debug.saddataoverlay.SadDataOverlayAppJob#onJobEnter";
                        break;
                    case 47:
                        str = "com.facebook.debug.saddataoverlay.SadDataOverlayAppJob#onJobExit";
                        break;
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        str = "com.facebook.device_id.UniqueFamilyDeviceIdBroadcastSender#onAppBackgrounded";
                        break;
                    case 49:
                        str = "com.facebook.dialtone.carrierinsights.CarrierInsightsDialog#onAppForeground";
                        break;
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        str = "com.facebook.fbavatar.avatarstatusjob.FBAvatarStatusAppJob#fetchAvatarAssetsConfig";
                        break;
                    case 51:
                        str = "com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig#onUserLogin";
                        break;
                    case 52:
                        str = "com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig#initFromAppJob";
                        break;
                    case 53:
                        str = "com.facebook.fbshorts.analytics.interruption.FbShortsInterruptionStateManager#onLeaveApp";
                        break;
                    case 54:
                        str = "com.facebook.fbui.fonts.prefetch.FontPrefetcher#init";
                        break;
                    case 55:
                        str = "com.facebook.fbui.uitracker.logger.UITrackerLoggingInitializer#onForeground";
                        break;
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                        str = "com.facebook.fbui.uitracker.logger.UITrackerLoggingInitializer#onBackground";
                        break;
                    case 57:
                        str = "com.facebook.fds.errorstate.FDSFailedLoadingStatePreloadImagesAppJob#onSimpleJobEnter";
                        break;
                    case 58:
                        str = "com.facebook.feed.logging.waterfall.VpvWaterfallLogger#onAppBackground";
                        break;
                    case 59:
                        str = "com.facebook.feed.video.inline.sound.api.BackgroundAudioStateManager#onUserEnteredApp";
                        break;
                    case 60:
                        str = "com.facebook.feed.video.inline.sound.api.BackgroundAudioStateManager#onUserLeftApp";
                        break;
                    case 61:
                        str = "com.facebook.feedback.reactions.info.FeedbackReactionsCleaner#init";
                        break;
                    case 62:
                        str = "com.facebook.feedback.reactions.info.FeedbackReactionsDownloader#init";
                        break;
                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                        str = "com.facebook.fixie.apps.messenger.MessengerFixieOps#init";
                        break;
                    case 64:
                        str = "com.facebook.fxcal.upsell.common.FxFbAppBackgroundedNativeAuthLoggingUtil#coldStartInit";
                        break;
                    case 65:
                        str = "com.facebook.fxcal.upsell.common.FxFbAppStartNativeAuthLoggingUtil#coldStartInit";
                        break;
                    case 66:
                        str = "com.facebook.fxcal.upsell.common.FxFbAppStartServerImpressionMigrationUtil#coldStartInit";
                        break;
                    case 67:
                        str = "com.facebook.fxcal.upsell.common.PymkUnitUpsellAppStartNativeAuthUtil#coldStartInit";
                        break;
                    case 68:
                        str = "com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob#coldAndWarmStartAppJob";
                        break;
                    case 69:
                        str = "com.facebook.fxwaffleholdoutgating.startup.FXFBWaffleHoldoutGatingAppJob#coldAndWarmStartAppJob";
                        break;
                    case 70:
                        str = "com.facebook.gk.appjob.GatekeeperUsageReporterAppJob#sendReport";
                        break;
                    case 71:
                        str = "com.facebook.growth.sem.SemColdStartLogger#OnUserEnteredApp";
                        break;
                    case 72:
                        str = "com.facebook.imagepipeline.internal.CacheEmergencyDeleter#init";
                        break;
                    case 73:
                        str = "com.facebook.inject.nullability.NullableInjectionsLogger#onAppBackground";
                        break;
                    case 74:
                        str = "com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage#onLoginComplete";
                        break;
                    case 75:
                        str = "com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage#onFirstAppForeground";
                        break;
                    case 76:
                        str = "com.facebook.inspiration.messenger.editor.appjob.MessengerInspirationAppJob#init";
                        break;
                    case 77:
                        str = "com.facebook.inspiration.messenger.prefetch.InspirationMessengerAppJob#prefetchInspirationMessenger";
                        break;
                    case 78:
                        str = "com.facebook.location.foreground.ForegroundLocationFrameworkController#onUserEnteredApp";
                        break;
                    case 79:
                        str = "com.facebook.location.foreground.ForegroundLocationFrameworkController#onUserLeftApp";
                        break;
                    case 80:
                        str = "com.facebook.media.upload.photo.MultiStepResumeJob#onResumePersistedUploads";
                        break;
                    case 81:
                        str = "com.facebook.messaging.accountswitch.accountprovider.FetchSOAPAccountsAppJob#fetchSOAPAccounts";
                        break;
                    case 82:
                        str = "com.facebook.messaging.accountswitch.appjobs.AccountSwitchAppJob#onAccountsStoredInAccountSwitcher";
                        break;
                    case 83:
                        str = "com.facebook.messaging.accountswitch.appjobs.SwitchAccountUnseenFetchJob#init";
                        break;
                    case 84:
                        str = "com.facebook.messaging.additionalprofiles.drawer.gating.appjob.AccountAwareDrawerGatingSharedPrefsWriter#onAppInit";
                        break;
                    case 85:
                        str = "com.facebook.messaging.advancedcrypto.thread.events.handler.disappearingmessage.adminmessage.CleanDisappearingMessagePrefKeyAppJob#cleanFbSharedPrefKeys";
                        break;
                    case 86:
                        str = "com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingScheduler#init";
                        break;
                    case 87:
                        str = "com.facebook.messaging.analytics.perf.MessagingInteractionStateManager#cancelAllMarkersWhenUserLeavesApp";
                        break;
                    case 88:
                        str = "com.facebook.messaging.analytics.perf.MessagingPerformanceLogger#waMsysConnected";
                        break;
                    case 89:
                        str = "com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger#onAppInitialized";
                        break;
                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                        str = "com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger#onEnterForeground";
                        break;
                    case 91:
                        str = "com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger#onEnterBackground";
                        break;
                    case 92:
                        str = "com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger#onEnterForeground";
                        break;
                    case 93:
                        str = "com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger#onEnterForeground";
                        break;
                    case 94:
                        str = "com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger#onEnterBackground";
                        break;
                    case 95:
                        str = "com.facebook.messaging.analytics.reliability.orca.OneTraceIdAppStateManager#onAppForeGround";
                        break;
                    case 96:
                        str = "com.facebook.messaging.analytics.reliability.orca.OneTraceIdAppStateManager#onAppBackground";
                        break;
                    case 97:
                        str = "com.facebook.messaging.appswitch.msgrtofb.securecontext.plugin.AppSwitchMsgrToFbIntentSecureContextPluginInitializer#init";
                        break;
                    case 98:
                        str = "com.facebook.messaging.archivedchats.subscription.ArchivedFolderStartupSubscriber#subscribeArchivedFolder";
                        break;
                    case 99:
                        str = "com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob#appBackgrounded";
                        break;
                    case 100:
                        str = "com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob#appForegrounded";
                        break;
                    case 101:
                        str = "com.facebook.messaging.baselinechecking.BaselineProfileAppJob#onAppInit";
                        break;
                    case 102:
                        str = "com.facebook.messaging.bubbles.settings.BubblesSettingsManager#onApplicationInit";
                        break;
                    case 103:
                        str = "com.facebook.messaging.bugreporter.search.MessagingSearchDebugDataTrackerAppJob#initTrigger";
                        break;
                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                        str = "com.facebook.messaging.business.plugins.adcreation.data.MessagingAdsWarmUpAppJob#warmupBloksLWI";
                        break;
                    case 105:
                        str = "com.facebook.messaging.business.bizrtc.appjobs.BiiMActorIdFetchJob#init";
                        break;
                    case 106:
                        str = "com.facebook.messaging.captiveportal.CaptivePortalNotificationManager#init";
                        break;
                    case 107:
                        str = "com.facebook.messaging.communitymessaging.mobileconfig.observer.GroupMCSubscriptionJob#onAppForeground";
                        break;
                    case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                        str = "com.facebook.messaging.communitymessaging.mobileconfig.observer.GroupMCSubscriptionJob#onAppBackground";
                        break;
                    case 109:
                        str = "com.facebook.messaging.contacts.cache.ContactsServiceListener#init";
                        break;
                    case 110:
                        str = "com.facebook.messaging.contacts.loader.nonwork.ContactObserversRegistrationHandler#registerWhenUserEntersApp";
                        break;
                    case 111:
                        str = "com.facebook.messaging.contacts.loader.nonwork.ContactObserversRegistrationHandler#unregisterWhenUserLeavesApp";
                        break;
                    case 112:
                        str = "com.facebook.messaging.contacts.ranking.featurewallet.task.FeatureFetchScheduler#onAppBackground";
                        break;
                    case 113:
                        str = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlBackgroundScheduler#onAppBackgrounded";
                        break;
                    case 114:
                        str = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRankingScheduler#onAppBackgrounded";
                        break;
                    case 115:
                        str = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRerankerScheduler#onAppBackgrounded";
                        break;
                    case 116:
                        str = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRerankerScheduler#onAppForegrounded";
                        break;
                    case 117:
                        str = "com.facebook.messaging.cutover.secretconversations.appjob.SecretConversationBackgroundLogger#onAppInitialization";
                        break;
                    case 118:
                        str = "com.facebook.messaging.encryptedbackups.appjob.AutoEbUpsellTypeFetchJob#onForeground";
                        break;
                    case 119:
                        str = "com.facebook.messaging.encryptedbackups.appjob.DefaultEbStartupJob#onForeground";
                        break;
                    case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                        str = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupAutoOnboardingJob#onLoginComplete";
                        break;
                    case 121:
                        str = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupAutoOnboardingJob#onAppForegrounded";
                        break;
                    case 122:
                        str = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupNuxFlagResetJob#onForeground";
                        break;
                    case 123:
                        str = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupOmnistoreRegisterJob#onForeground";
                        break;
                    case 124:
                        str = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsAutoRestoreStartupJob#onForeground";
                        break;
                    case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                        str = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsTriggerOtcDialogJob#onForeground";
                        break;
                    case 126:
                        str = "com.facebook.messaging.encryptedbackups.appjob.IntegrityCheckStartupJob#onForeground";
                        break;
                    case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                        str = "com.facebook.messaging.exposurebalancer.ExposureBalancerAppJob#onLoginComplete";
                        break;
                    case 128:
                        str = "com.facebook.messaging.familycenter.dailytimelimit.appjob.DailyTimeLimitManagerAppJob#onAppForegroundedTrigger";
                        break;
                    case 129:
                        str = "com.facebook.messaging.familycenter.dailytimelimit.appjob.DailyTimeLimitManagerAppJob#onLoginCompleteTrigger";
                        break;
                    case 130:
                        str = "com.facebook.messaging.familycenter.dailytimelimit.appjob.DailyTimeLimitManagerAppJob#onAppBackgroundedTrigger";
                        break;
                    case 131:
                        str = "com.facebook.messaging.familycenter.scheduledbreaks.appjob.ScheduledBreaksManagerAppJob#onAppForegroundedTrigger";
                        break;
                    case 132:
                        str = "com.facebook.messaging.familycenter.scheduledbreaks.appjob.ScheduledBreaksManagerAppJob#onLoginCompleteTrigger";
                        break;
                    case 133:
                        str = "com.facebook.messaging.familycenter.scheduledbreaks.appjob.ScheduledBreaksManagerAppJob#onAppBackgroundedTrigger";
                        break;
                    case 134:
                        str = "com.facebook.messaging.familycenter.screentime.tracker.MessengerSupervisionScreenTimeTracker#onLoginComplete";
                        break;
                    case 135:
                        str = "com.facebook.messaging.familycenter.screentime.tracker.MessengerSupervisionScreenTimeTracker#onAppForegrounded";
                        break;
                    case 136:
                        str = "com.facebook.messaging.familycenter.screentime.tracker.MessengerSupervisionScreenTimeTracker#onAppBackgrounded";
                        break;
                    case 137:
                        str = "com.facebook.messaging.familycenter.supervision.appjob.SupervisionEdgeAppJob#onAppForegroundedOrLoginTrigger";
                        break;
                    case 138:
                        str = "com.facebook.messaging.followup.sessiontracker.InboxFollowupAppStateTrackerAppJob#onForeground";
                        break;
                    case 139:
                        str = "com.facebook.messaging.games.emojipong.emojipongappjob.EmojiPongLoadAvatarJob#onAppForeground";
                        break;
                    case 140:
                        str = "com.facebook.messaging.highlightstab.logging.HTSessionManager#listenToAppBackgrounds";
                        break;
                    case 141:
                        str = "com.facebook.messaging.inbox.jewel.appjob.JewelClientNotificationGeneratorAppJob#onAppForegrounded";
                        break;
                    case 142:
                        str = "com.facebook.messaging.inbox.jewel.appjob.JewelClientNotificationGeneratorAppJob#onLoginQueriesComplete";
                        break;
                    case 143:
                        str = "com.facebook.messaging.inbox.tab.badging.InboxBadgeController#init";
                        break;
                    case 144:
                        str = "com.facebook.messaging.inbox.unread.calculator.UnreadInboxItemsCalculatorAppJob#initTrigger";
                        break;
                    case 145:
                        str = "com.facebook.messaging.lockchat.auth.AuthLockChatState#onBackgroundApp";
                        break;
                    case 146:
                        str = "com.facebook.messaging.login.RemoteLogoutBroadcastReceiver#init";
                        break;
                    case 147:
                        str = "com.facebook.messaging.logout.appjob.MessengerLogoutAppJob#onAppForeground";
                        break;
                    case 148:
                        str = "com.facebook.messaging.marketplace.unread.badgecontroller.MarketplaceBadgeController#init";
                        break;
                    case 149:
                        str = "com.facebook.messaging.media.upload.MediaUploadManagerAppJob#initTrigger";
                        break;
                    case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                        str = "com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler#onLoginComplete";
                        break;
                    case 151:
                        str = "com.facebook.messaging.messengerprefs.sync.NotificationPreferenceLoginSync#onLoginComplete";
                        break;
                    case 152:
                        str = "com.facebook.messaging.montage.gating.MontageTabGatingUtil#onLoginQueriesComplete";
                        break;
                    case 153:
                        str = "com.facebook.messaging.montage.init.MontageMessageExpirationCoordinator#init";
                        break;
                    case 154:
                        str = "com.facebook.messaging.montage.msys.MontageMsysThreadListBroadcastListener#initialWarmUp";
                        break;
                    case 155:
                        str = "com.facebook.messaging.montage.viewer.logging.MontageViewerActivityListener#onAppBackgrounded";
                        break;
                    case 156:
                        str = "com.facebook.messaging.msys.appstatecache.AppStateTracker#onEnterForeground";
                        break;
                    case 157:
                        str = "com.facebook.messaging.msys.appstatecache.AppStateTracker#onEnterBackground";
                        break;
                    case 158:
                        str = "com.facebook.messaging.msys.notificationengine.jobs.NotificationEngineOpenPathPushNotificationCleaner#cleanUpOldPushNotifications";
                        break;
                    case 159:
                        str = "com.facebook.messaging.msys.pushnotifications.cleaner.MsysPushNotificationCleanerAppJob#onEnterBackground";
                        break;
                    case 160:
                        str = "com.facebook.messaging.msys.pushnotifications.presence.NotificationPresenceAppJob#onFirstAppForegrounded";
                        break;
                    case 161:
                        str = "com.facebook.messaging.msys.thread.aibot.prefetcher.MetaAiBotInit#prefetchMetaAiTabData";
                        break;
                    case 162:
                        str = "com.facebook.messaging.muteng.appjob.MutationEngineAppStartJob#onAppForegrounded";
                        break;
                    case 163:
                        str = "com.facebook.messaging.nativepagereply.auth.cache.BusinessInboxUserStorageKeyPrefetcher#init";
                        break;
                    case 164:
                        str = "com.facebook.messaging.nativepagereply.badgeupdate.init.BusinessInboxBadgingInitializer#init";
                        break;
                    case 165:
                        str = "com.facebook.messaging.nativepagereply.faq.data.prefetcher.BusinessInboxFAQPrefetchAppJob#fetchFAQDetails";
                        break;
                    case 166:
                        str = "com.facebook.messaging.nativepagereply.filters.appjob.BusinessInboxFiltersResetAppJob#resetFilterSelection";
                        break;
                    case 167:
                        str = "com.facebook.messaging.navigation.home.tabs.logging.M4TabLoggerAppJob#clearContentOnBackgroundTrigger";
                        break;
                    case 168:
                        str = "com.facebook.messaging.neue.nux.messenger.ndx.M4ANDXEligibilityFetcher#fetchNDXFlow";
                        break;
                    case 169:
                        str = "com.facebook.messaging.newfriendbump.turnonsetting.appjob.NewFriendBumpTurnOnSettingAppJob#callNewFriendBumpTurnOnSettingGraphql";
                        break;
                    case 170:
                        str = "com.facebook.messaging.notify.activenotificationstracker.ActiveNotificationsTrackerAppJobListener#onUserLeftApp";
                        break;
                    case 171:
                        str = "com.facebook.messaging.notify.backgroundaccount.manager.AccountStatusHandler#onLoginComplete";
                        break;
                    case 172:
                        str = "com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNuxUpdateAppJob#onLoginComplete";
                        break;
                    case 173:
                        str = "com.facebook.messaging.notify.channel.MessengerNotificationChannelInitializer#init";
                        break;
                    case 174:
                        str = "com.facebook.messaging.notify.fbm.FbmExposureInitializer#init";
                        break;
                    case 175:
                        str = "com.facebook.messaging.notify.logging.conditionalworkerimpl.PushSettingsReporter#handleUserEnteredApp";
                        break;
                    case 176:
                        str = "com.facebook.messaging.notify.wantratesurvey.data.WRSNotificationRemovalAppJob#initTrigger";
                        break;
                    case 177:
                        str = "com.facebook.messaging.pagereply.init.PageReplyInitializer#init";
                        break;
                    case 178:
                        str = "com.facebook.messaging.peopletab.segments.activenow.loader.ActiveNowPrefetcher#startLoader";
                        break;
                    case 179:
                        str = "com.facebook.messaging.phonebookintegration.contactschangeobserver.ContactChangeObserverRegistrationHandler#maybeSyncPhonebookContacts";
                        break;
                    case 180:
                        str = "com.facebook.messaging.phonebookintegration.contactschangeobserver.ContactChangeObserverRegistrationHandler#unregisterWhenUserLeavesApp";
                        break;
                    case 181:
                        str = "com.facebook.messaging.professionalmode.businesstools.statemanager.ProModeMessagingToolsStatePrefetcher#init";
                        break;
                    case 182:
                        str = "com.facebook.messaging.push.dedup.appjob.MuteStatusUpdateAppJob#updateStatus";
                        break;
                    case 183:
                        str = "com.facebook.messaging.push.dedup.appjob.MuteStatusUpdateAppJob#setAppInactiveOnBackgrounded";
                        break;
                    case 184:
                        str = "com.facebook.messaging.push.dedup.appjob.cleanup.MuteStatusCleanUpAppJob#clearMuteStatusIfUserNotLoggedIn";
                        break;
                    case 185:
                        str = "com.facebook.messaging.push.dedup.appjob.cleanup.MuteStatusCleanUpAppJob#cleanUpMuteStatusRows";
                        break;
                    case 186:
                        str = "com.facebook.messaging.quicksnap.appjob.MsgrQuicksnapAppJob#onAppForegrounded";
                        break;
                    case 187:
                        str = "com.facebook.messaging.quicksnap.appjob.MsgrQuicksnapAppJob#onAppBackgrounded";
                        break;
                    case 188:
                        str = "com.facebook.messaging.responsiveness.touch.loom.MessengerTouchResponsivenessLoomTracer#onUserLeftApp";
                        break;
                    case 189:
                        str = "com.facebook.messaging.rtc.logging.connectfunnel.appjob.xplat.OrcaConnectFunnelXplatAppJob#runAppJob";
                        break;
                    case 190:
                        str = "com.facebook.messaging.screenshotdetection.ThreadScreenshotDetector#onForegroundAppJob";
                        break;
                    case 191:
                        str = "com.facebook.messaging.screenshotdetection.ThreadScreenshotDetector#onBackgroundAppJob";
                        break;
                    case 192:
                        str = "com.facebook.messaging.screensignaldetection.ScreenSecureActionRegistrationAppJob#onAppInitialized";
                        break;
                    case 193:
                        str = "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob#onLoginCompleteTrigger";
                        break;
                    case 194:
                        str = "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob#onAppForegroundedImmediateTrigger";
                        break;
                    case 195:
                        str = "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob#onAppForeground";
                        break;
                    case 196:
                        str = "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob#onAppBackgroundedTrigger";
                        break;
                    case 197:
                        str = "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob#onLogoutCompleteTrigger";
                        break;
                    case 198:
                        str = "com.facebook.messaging.sounds.accessibility.MessengerAccessibilityChatSoundsDownloader#init";
                        break;
                    case 199:
                        str = "com.facebook.messaging.sounds.audiosystemstream.MessengerStreamVolCacheJob#onForeground";
                        break;
                    case 200:
                        str = "com.facebook.messaging.sounds.notification.NotificationSoundInitializer#ensureNotificationSoundsAreSavedToSystem";
                        break;
                    case 201:
                        str = "com.facebook.messaging.sup.appjob.SUPVideoCallingAppJob#onAppInit";
                        break;
                    case 202:
                        str = "com.facebook.messaging.sup.appjob.SUPVideoCallingAppJob#onAppForegrounded";
                        break;
                    case 203:
                        str = "com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.impl.MsgrBackgroundSyncAppJob#sendForegroundUserChangedBroadcast";
                        break;
                    case 204:
                        str = "com.facebook.messaging.wearable.plugins.appjob.WarpPluginAppJob#onAppForegrounded";
                        break;
                    case 205:
                        str = "com.facebook.messaging.wearable.plugins.appjob.WarpPluginAppJob#onLogoutComplete";
                        break;
                    case 206:
                        str = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.actions.inboxfolderrollback.MessageRequestFolderInboxRollbackHandler#rollbackMessageRequestFolderExperiment";
                        break;
                    case 207:
                        str = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.badge.msys.PendingFolderStartupSubscriber#subscribePendingFolder";
                        break;
                    case 208:
                        str = "com.facebook.messagingconnectivitylogger.mclbase.MCLAppJobDelegate#foregrounded";
                        break;
                    case 209:
                        str = "com.facebook.messagingconnectivitylogger.mclbase.MCLAppJobDelegate#backgrounded";
                        break;
                    case 210:
                        str = "com.facebook.messaginginblue.logging.MibLoggingExperimentExposure#init";
                        break;
                    case 211:
                        str = "com.facebook.messenger.app.lacrima.LacrimaConfigController#triggerNoncriticalInit";
                        break;
                    case 212:
                        str = "com.facebook.messenger.app.preload.MessengerLightSharedPreferencesCache#onApplicationInit";
                        break;
                    case 213:
                        str = "com.facebook.messenger.app.update.InAppUpdater#checkUpdateAvailability";
                        break;
                    case 214:
                        str = "com.facebook.messenger.crashloop.CrashLoopDetectorConfigController#init";
                        break;
                    case 215:
                        str = "com.facebook.messenger.crashloop.CriticalAuthDataSetter#init";
                        break;
                    case 216:
                        str = "com.facebook.messenger.msys.appstate.MsysAppStateHandler#onEnterForeground";
                        break;
                    case 217:
                        str = "com.facebook.messenger.msys.appstate.MsysAppStateHandler#onEnterBackground";
                        break;
                    case 218:
                        str = "com.facebook.mobileconfig.init.applifecycle.fb.FbMobileConfigLifecycleRegistrar#onAppInitCompleted";
                        break;
                    case 219:
                        str = "com.facebook.mqttbypass.implementation.di.MqttBypassAppJobDi#permitConnectionCreation";
                        break;
                    case 220:
                        str = "com.facebook.mqttbypass.implementation.di.MqttBypassAppJobDi#blockConnectionCreation";
                        break;
                    case 221:
                        str = "com.facebook.notifications.channels.NotificationChannelsManager#init";
                        break;
                    case 222:
                        str = "com.facebook.odinusecases.metaai.intentclassifier.m4a.M4AIntentClassifierMLAppJob#init";
                        break;
                    case 223:
                        str = "com.facebook.odinusecases.metaai.ner.m4a.M4ANERAppJob#init";
                        break;
                    case 224:
                        str = "com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob#init";
                        break;
                    case 225:
                        str = "com.facebook.partneranalytics.marketinsights.FBLastUsedTimeJob#onForegroundAppJob";
                        break;
                    case 226:
                        str = "com.facebook.partneranalytics.simcarrier.SimCarrierInfoLogWorkerAppJob#initTrigger";
                        break;
                    case 227:
                        str = "com.facebook.photos.base.debug.DebugImageTracker#onAppBackgrounded";
                        break;
                    case 228:
                        str = "com.facebook.photos.upload.manager.UploadCrashMonitorImpl#doInit";
                        break;
                    case 229:
                        str = "com.facebook.photos.upload.manager.UploadManagerImpl.AppJobs#onForegroundAppJob";
                        break;
                    case 230:
                        str = "com.facebook.photos.upload.manager.UploadManagerImpl.AppJobs#onBackgroundAppJob";
                        break;
                    case 231:
                        str = "com.facebook.photos.upload.videolite.FbUploadManager#init";
                        break;
                    case 232:
                        str = "com.facebook.powermanagement.RadioPowerManagerInstaller#init";
                        break;
                    case 233:
                        str = "com.facebook.ppml.usecases.ondeviceinstallreferrer.ODIRPurgeJob#purgeODIRStorage";
                        break;
                    case 234:
                        str = "com.facebook.prefs.shared.heavy.HeavyNodeInstrumentation#reportHeaviestPreferenceNodes";
                        break;
                    case 235:
                        str = "com.facebook.prefs.shared.impl.AdjustExternalValueStorageAppJob#adjustExternalValues";
                        break;
                    case 236:
                        str = "com.facebook.prefs.shared.impl.FbSharedPreferencesWriteLatch#init";
                        break;
                    case 237:
                        str = "com.facebook.preloader.ExperimentalPreloadManagerAppJob#onAppForegroundTrigger";
                        break;
                    case 238:
                        str = "com.facebook.preloader.ExperimentalPreloadManagerAppJob#onAppBackgroundTrigger";
                        break;
                    case 239:
                        str = "com.facebook.preloader.PreloadManagerAppJob#onAppForegroundTrigger";
                        break;
                    case 240:
                        str = "com.facebook.preloader.PreloadManagerAppJob#onLoginCompleteTrigger";
                        break;
                    case 241:
                        str = "com.facebook.preloader.PreloadManagerAppJob#onNewsFeedEnterTrigger";
                        break;
                    case 242:
                        str = "com.facebook.preloader.PreloadManagerAppJob#moveToForegroundImmediateTrigger";
                        break;
                    case 243:
                        str = "com.facebook.preloader.PreloadManagerAppJob#onAppBackgroundTrigger";
                        break;
                    case 244:
                        str = "com.facebook.presence.DefaultPresenceManager#onAppJobLoginComplete";
                        break;
                    case 245:
                        str = "com.facebook.presence.DefaultPresenceManager#onAppJobLogoutComplete";
                        break;
                    case 246:
                        str = "com.facebook.presence.PresenceAfterUILoadedInitializer#init";
                        break;
                    case 247:
                        str = "com.facebook.privacy.uiidetection.appjob.UiiDetectorInitAppJob#init";
                        break;
                    case 248:
                        str = "com.facebook.publisher.init.PublisherInitializer#init";
                        break;
                    case 249:
                        str = "com.facebook.quicklog.reliability.InitUserFlowJSI#onFirstAppForegrounded";
                        break;
                    case 250:
                        str = "com.facebook.quickpromotion.event.QuickPromotionEventManager#init";
                        break;
                    case 251:
                        str = "com.facebook.quickpromotion.interstitialondemand.QpBatchFetchAppJob#onAppForegrounded";
                        break;
                    case 252:
                        str = "com.facebook.quickpromotion.interstitialondemand.QpBatchFetchAppJob#onLoginQueriesCompleted";
                        break;
                    case 253:
                        str = "com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector#onForegroundAppJob";
                        break;
                    case 254:
                        str = "com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector#onBackgroundAppJob";
                        break;
                    case 255:
                        str = "com.facebook.realtime.pulsar.PulsarAppJob#onPulsarAppJobEnter";
                        break;
                    case 256:
                        str = "com.facebook.realtime.pulsar.PulsarAppJob#onPulsarAppJobExit";
                        break;
                    case 257:
                        str = "com.facebook.resources.impl.OptionalStringResourcesAppJob#init";
                        break;
                    case 258:
                        str = "com.facebook.resources.impl.StringResourcesFetcher#refreshUserGender";
                        break;
                    case 259:
                        str = "com.facebook.resources.impl.logger.DrawableCounterLogger#onUserLeftApp";
                        break;
                    case 260:
                        str = "com.facebook.resources.impl.qt.loading.QTLanguagePackPreloader#init";
                        break;
                    case 261:
                        str = "com.facebook.rtc.fbwebrtc.pytorchmodelloader.PytorchModelLoadManager#initDownload";
                        break;
                    case 262:
                        str = "com.facebook.rtc.helpers.rtcinitializer.RtcInitializerAppJob#onInitLogin";
                        break;
                    case 263:
                        str = "com.facebook.rtc.helpers.rtcinitializer.dgwplatformizedsignalingproxyinit.DgwPlatformizedSignalingProxyInitializerAppJob#onInitLogin";
                        break;
                    case 264:
                        str = "com.facebook.rtc.logging.persistence.fbimpl.LogPersistenceAppJob#init";
                        break;
                    case 265:
                        str = "com.facebook.screenshot.ScreenRecordContentObserver#onForegroundAppJob";
                        break;
                    case 266:
                        str = "com.facebook.screenshot.ScreenRecordContentObserver#onBackgroundAppJob";
                        break;
                    case 267:
                        str = "com.facebook.screenshot.ScreenshotContentObserver#onForegroundAppJob";
                        break;
                    case 268:
                        str = "com.facebook.screenshot.ScreenshotContentObserver#onBackgroundAppJob";
                        break;
                    case 269:
                        str = "com.facebook.secure.files.TempFilesCleanerJob#purgeTempFiles";
                        break;
                    case 270:
                        str = "com.facebook.security.detectkitv2.m4a.DetectController#onBackgrounded";
                        break;
                    case 271:
                        str = "com.facebook.security.detectkitv2.m4a.DetectController#onForegrounded";
                        break;
                    case 272:
                        str = "com.facebook.security.hooks.m4a.HookController#init_hooks";
                        break;
                    case 273:
                        str = "com.facebook.storage.analytics.FBFileMonitorScheduler#init";
                        break;
                    case 274:
                        str = "com.facebook.storage.cask.fbapps.FBCask#requestCleanup";
                        break;
                    case 275:
                        str = "com.facebook.storage.cask.fbapps.adhoc.FBAppAdHocCaskRegisters#registerAdhocPaths";
                        break;
                    case 276:
                        str = "com.facebook.storage.external.fbapps.ExternalStoragePathDebugConnection#onForeground";
                        break;
                    case 277:
                        str = "com.facebook.storage.ionic.fbapps.IonicFBAppConnection#onAppForeground";
                        break;
                    case 278:
                        str = "com.facebook.storage.ionic.fbapps.IonicFBAppConnection#onAppBackground";
                        break;
                    case 279:
                        str = "com.facebook.storage.keystats.fbapps.KeyStatsConditionalWorker#reportEverythingPending";
                        break;
                    case 280:
                        str = "com.facebook.storage.monitor.fbapps.FBAppsStorageResourceMonitor#onAppForeground";
                        break;
                    case 281:
                        str = "com.facebook.storage.monitor.fbapps.FBAppsStorageResourceMonitor#onAppBackground";
                        break;
                    case 282:
                        str = "com.facebook.storage.trash.fbapps.FbTrashManager#onAppBackground";
                        break;
                    case 283:
                        str = "com.facebook.tigon.internal.TigonStartupLogger#onInit";
                        break;
                    case 284:
                        str = "com.facebook.tigon.nativeservice.common.fb.NativeFBPlatformContextHolder#onForegroundAppJob";
                        break;
                    case 285:
                        str = "com.facebook.tigon.nativeservice.common.fb.NativeFBPlatformContextHolder#onBackgroundAppJob";
                        break;
                    case 286:
                        str = "com.facebook.tigon.reliablemedia.FBReliableMediaMonitor#foreground";
                        break;
                    case 287:
                        str = "com.facebook.tigon.reliablemedia.FBReliableMediaMonitor#foregroundImmediate";
                        break;
                    case 288:
                        str = "com.facebook.tigon.reliablemedia.FBReliableMediaMonitor#background";
                        break;
                    case 289:
                        str = "com.facebook.tools.dextr.runtime.fbdetourappjob.FBProcessDetourAppJob#init";
                        break;
                    case 290:
                        str = "com.facebook.ui.browser.clickidconfig.ClickIDHelper#refreshClickIds";
                        break;
                    case 291:
                        str = "com.facebook.ui.browser.clickidconfig.ClickIDHelper#refreshEpdStatus";
                        break;
                    case 292:
                        str = "com.facebook.ui.legacynavbar.abtest.WhiteChromeActivityStack#onSimpleJobEnter";
                        break;
                    case 293:
                        str = "com.facebook.video.bgaudio.BgAudioPlayerService#onAppForegrounded";
                        break;
                    case 294:
                        str = "com.facebook.video.exoserviceclient.FbVpsController#onForegroundAppJob";
                        break;
                    case 295:
                        str = "com.facebook.video.exoserviceclient.FbVpsController#onBackgroundAppJob";
                        break;
                    case 296:
                        str = "com.facebook.video.exoserviceclient.FbVpsController#onLogoutComplete";
                        break;
                    case 297:
                        str = "com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobForeground#init";
                        break;
                    case 298:
                        str = "com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobForeground#appForegrounded";
                        break;
                    case 299:
                        str = "com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobInit#onApplicationInit";
                        break;
                    case MapboxConstants.ANIMATION_DURATION /* 300 */:
                        str = "com.facebook.video.fbgrootplayer.VideoAudioVolumeObserversManager#onRegisterWhenUserEnterApp";
                        break;
                    case 301:
                        str = "com.facebook.video.fbgrootplayer.VideoAudioVolumeObserversManager#onUnregisterWhenUserLeaveApp";
                        break;
                    case 302:
                        str = "com.facebook.video.plugins.AutoplayIntentSignalMonitor#onForegroundAppJob";
                        break;
                    case 303:
                        str = "com.facebook.voltron.fbdownloader.FbAppJobScheduledPrefetcher#prefetch";
                        break;
                    case 304:
                        str = "com.facebook.voltron.fbdownloader.LanguagePackCleanJob#clean";
                        break;
                    case 305:
                        str = "com.facebook.voltron.longtail.uploader.UploadLongtailClassLoadsAppJob#uploadLongtailClassLoads";
                        break;
                    case 306:
                        str = "com.facebook.voltron.runtimemodule.VoltronInitHandler#init";
                        break;
                    case 307:
                        str = "com.facebook.workchat.tagbots.loader.TagBotsLoader#onAppForegrounded";
                        break;
                    case 308:
                        str = "com.facebook.workchat.tagbots.loader.TagBotsLoader#onUserLoggedOut";
                        break;
                    case 309:
                        str = "com.facebook.xapp.messaging.audio.repository.msys.MsysVoiceMessagesProgressBackgroundAppJob#deleteStaleVoiceMessageProgress";
                        break;
                    case 310:
                        str = "com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager#fetchAndSubscribe";
                        break;
                    case 311:
                        str = "com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager#unsubscribe";
                        break;
                    case 312:
                        str = "com.facebook.zero.easydogfooding.ZeroEasyDogfoodController#appForegrounded";
                        break;
                    case 313:
                        str = "com.facebook.zero.easydogfooding.ZeroEasyDogfoodController#onLogout";
                        break;
                    case 314:
                        str = "com.facebook.zero.easydogfooding.ZeroEasyDogfoodController#onLoginQueriesCompleteAppJob";
                        break;
                    case 315:
                        str = "com.facebook.zero.easydogfooding.ZeroEasyDogfoodController#onLoginCompleteAppJob";
                        break;
                    case 316:
                        str = "com.facebook.zero.messenger.semi.ZeroMessengerNuxManager#init";
                        break;
                    case 317:
                        str = "com.facebook.zero.messenger.zerobalance.ZeroBalanceMessengerInit#initZeroBalanceForMessenger";
                        break;
                    case 318:
                        str = "com.facebook.zero.statechange.ZeroStateChangeReporter#initImmediately";
                        break;
                    case 319:
                        str = "com.facebook.zero.trigger.ZeroBalanceForegroundTrigger#onForegroundAppJob";
                        break;
                    case 320:
                        str = "com.facebook.zero.triggerv2.ZeroBalanceForegroundTriggerV2#onForegroundAppJob";
                        break;
                    case 321:
                        str = "com.facebook.zero.triggerv2.ZeroBalanceForegroundTriggerV2#onLoginAppJob";
                        break;
                    case 322:
                        str = "com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController#onForegroundAppJob";
                        break;
                    case 323:
                        str = "com.facebook.zero.zerobalance.ui.ZeroOptInPrefetchManager#onForegroundAppJob";
                        break;
                    case 324:
                        str = "com.meta.analytics.dsp.correlation.fb.impl.FbDspCorrelationManagerImpl#onAppForeground";
                        break;
                    case 325:
                        str = "com.meta.fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob#onForegrounded";
                        break;
                    case 326:
                        str = "com.meta.fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob#onBackground";
                        break;
                    case 327:
                        str = "com.meta.fb.fborphansignalprovider.FBOrphanSignalProvider#onApplicationInit";
                        break;
                    case 328:
                        str = "com.meta.fb.fborphansignalprovider.FBScreenshotDetectorAppJob#onForegrounded";
                        break;
                    case 329:
                        str = "com.meta.fb.fborphansignalprovider.FBScreenshotDetectorAppJob#onBackgrounded";
                        break;
                    case 330:
                        str = "com.facebook.abtest.qe.cache.QuickExperimentMemoryCacheObserverManager#init";
                        break;
                    case 331:
                        str = "com.facebook.accessibility.logging.TouchExplorationStateChangeDetector#onForegroundAppJob";
                        break;
                    case 332:
                        str = "com.facebook.accessibility.logging.TouchExplorationStateChangeDetector#onBackgroundAppJob";
                        break;
                    case 333:
                        str = "com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister#getValidLocalAuthData";
                        break;
                    case 334:
                        str = "com.facebook.analytics.ClientPeriodicEventReporterManager#init";
                        break;
                    case 335:
                        str = "com.facebook.analytics.NavigationLoggerChatHeadCoreController#foregroundedImmediate";
                        break;
                    case 336:
                        str = "com.facebook.analytics.NavigationLoggerChatHeadCoreController#backgroundedImmediate";
                        break;
                    case 337:
                        str = "com.facebook.analytics.counterlogger.CommunicationScheduler#onForegroundAppJob";
                        break;
                    case 338:
                        str = "com.facebook.analytics.counterlogger.CommunicationScheduler#onBackgroundAppJob";
                        break;
                    case 339:
                        str = "com.facebook.analytics.NetworkDataCategorizer#init";
                        break;
                    case 340:
                        str = "com.facebook.analytics.analyticsmodule.DeviceInfoHelper#init";
                        break;
                    case 341:
                        str = "com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl#sendAllDeferredLogsAppJob";
                        break;
                    case 342:
                        str = "com.facebook.appperf.messagequeue.apps.M4aMessageQueueDoctorInitializer#init";
                        break;
                    case 343:
                        str = "com.facebook.attribution.LatStatusJob#onForegroundLatStatusJob";
                        break;
                    case 344:
                        str = "com.facebook.battery.cpuspin.di.FbCpuSpinScheduler#onAppInit";
                        break;
                    case 345:
                        str = "com.facebook.battery.cpuspin.di.FbCpuSpinScheduler#onAppForeground";
                        break;
                    case 346:
                        str = "com.facebook.battery.cpuspin.di.FbCpuSpinScheduler#onAppBackground";
                        break;
                    case 347:
                        str = "com.facebook.battery.instrumentation.BatteryMetricsController#onAppForeground";
                        break;
                    case 348:
                        str = "com.facebook.battery.instrumentation.BatteryMetricsController#onApplicationInit";
                        break;
                    case 349:
                        str = "com.facebook.battery.instrumentation.BatteryMetricsReporter#onForegroundAppJob";
                        break;
                    case 350:
                        str = "com.facebook.battery.instrumentation.BatteryMetricsReporter#onBackgroundAppJob";
                        break;
                    case 351:
                        str = "com.facebook.battery.pie.RestrictedModeLogger#onAppInitialized";
                        break;
                    case 352:
                        str = "com.facebook.breakpad.BreakpadFlagsController#init";
                        break;
                    case 353:
                        str = "com.facebook.cloudseeder.TransientNetworkTraceLateInit#onForegroundAppJob";
                        break;
                    case 354:
                        str = "com.facebook.cloudseeder.TransientNetworkTraceLateInit#onBackgroundAppJob";
                        break;
                    case 355:
                        str = "com.facebook.common.activitycleaner.ActivityStackManager#onAppForeground";
                        break;
                    case 356:
                        str = "com.facebook.common.activitycleaner.ActivityStackManager#onAppBackground";
                        break;
                    case 357:
                        str = "com.facebook.common.activitycleaner.ActivityStackResetter#onForegroundAppJob";
                        break;
                    case 358:
                        str = "com.facebook.common.activitycleaner.ActivityStackResetter#onBackgroundAppJob";
                        break;
                    case 359:
                        str = "com.facebook.common.appchoreographer.USLTaskInstrumentation#init";
                        break;
                    case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                        str = "com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolAsyncInit#init";
                        break;
                    case 361:
                        str = "com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolLoggerAppStateListener#onForegroundAppJob";
                        break;
                    case 362:
                        str = "com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolLoggerAppStateListener#onBackgroundAppJob";
                        break;
                    case 363:
                        str = "com.facebook.common.connectionstatus.FbDataConnectionManager#onBackgroundAppJob";
                        break;
                    case 364:
                        str = "com.facebook.common.connectionstatus.FbDataConnectionManager#init";
                        break;
                    case 365:
                        str = "com.facebook.common.dextricksdi.ClassLoadsRecorderJob#startWriting";
                        break;
                    case 366:
                        str = "com.facebook.common.dextricksdi.ColdstartExperimentsController#init";
                        break;
                    case 367:
                        str = "com.facebook.common.dextricksdi.ErrorReporter#reportPendingSoftErrors";
                        break;
                    case 368:
                        str = "com.facebook.common.dextricksdi.MlockModule#onAppForegrounded";
                        break;
                    case 369:
                        str = "com.facebook.common.dextricksdi.MlockModule#onAppBackgrounded";
                        break;
                    case 370:
                        str = "com.facebook.common.lyradi.LyraFlagsController#init";
                        break;
                    case 371:
                        str = "com.facebook.common.userinteraction.UserInteractionHistory#saveLastUsedTimeAppJob";
                        break;
                    case 372:
                        str = "com.facebook.conditionalworker.ConditionalWorkerJobScheduler#init";
                        break;
                    case 373:
                        str = "com.facebook.conditionalworker.ConditionalWorkerManager#init";
                        break;
                    case 374:
                        str = "com.facebook.conditionalworker.ConditionalWorkerManager#onForegroundAppJob";
                        break;
                    case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                        str = "com.facebook.conditionalworker.ConditionalWorkerManager#onBackgroundAppJob";
                        break;
                    case 376:
                        str = "com.facebook.config.background.impl.ConfigurationConditionalWorker#init";
                        break;
                    case 377:
                        str = "com.facebook.config.background.impl.ConfigurationConditionalWorkerInfo#updateUserLeftApp";
                        break;
                    case 378:
                        str = "com.facebook.contacts.properties.CollationChangedTracker#init";
                        break;
                    case 379:
                        str = "com.facebook.deadcode.DeadCodeConfigSync#init";
                        break;
                    case 380:
                        str = "com.facebook.delayedworker.DelayedWorkerExecutionTimeManager#maybeCleanUpOldPrefs";
                        break;
                    case 381:
                        str = "com.facebook.device.DeviceConditionHelper#init";
                        break;
                    case 382:
                        str = "com.facebook.device.resourcemonitor.ResourceManager#onTransitionAppJob";
                        break;
                    case 383:
                        str = "com.facebook.device.resourcemonitor.ResourceMonitor#onForegroundAppJob";
                        break;
                    case 384:
                        str = "com.facebook.device.resourcemonitor.ResourceMonitor#onBackgroundAppJob";
                        break;
                    case 385:
                        str = "com.facebook.dialtone.ZeroToggleStickyModeManager#init";
                        break;
                    case 386:
                        str = "com.facebook.distribgw.client.di.AppStateSyncerProvider#onAppForegrounded";
                        break;
                    case 387:
                        str = "com.facebook.distribgw.client.di.AppStateSyncerProvider#onAppForegroundedIdle";
                        break;
                    case 388:
                        str = "com.facebook.distribgw.client.di.AppStateSyncerProvider#onAppBackgrounded";
                        break;
                    case 389:
                        str = "com.facebook.distribgw.client.di.AppStateSyncerProvider#onNetworkConnectivityChanged";
                        break;
                    case 390:
                        str = "com.facebook.errorreporting.lacrima.sender.resumable.uploader.LacrimaReportUploader#init";
                        break;
                    case 391:
                        str = "com.facebook.graphql.executor.OfflineMutationsManager#initTrigger";
                        break;
                    case 392:
                        str = "com.facebook.graphql.executor.OfflineMutationsManager#onConnectivityChange";
                        break;
                    case 393:
                        str = "com.facebook.http.config.proxies.ProxyDetector#init";
                        break;
                    case 394:
                        str = "com.facebook.http.networkstatelogger.NetworkStateLogger#initialize";
                        break;
                    case 395:
                        str = "com.facebook.http.networkstatelogger.NetworkStateLogger#onSessionStart";
                        break;
                    case 396:
                        str = "com.facebook.http.networkstatelogger.NetworkStateLogger#onSessionEnd";
                        break;
                    case 397:
                        str = "com.facebook.keyframes.fb.FbKeyframesAppStateManager#onForegroundAppJob";
                        break;
                    case 398:
                        str = "com.facebook.keyframes.fb.FbKeyframesAppStateManager#onBackgroundAppJob";
                        break;
                    case 399:
                        str = "com.facebook.location.providers.FbLocationStatusMonitor#init";
                        break;
                    case 400:
                        str = "com.facebook.memory.fbmemorymanager.FBMemoryManager#init";
                        break;
                    case 401:
                        str = "com.facebook.memory.fbmemorymanager.FBMemoryManagerHooks#onForegroundAppJob";
                        break;
                    case 402:
                        str = "com.facebook.memory.fbmemorymanager.FBMemoryManagerHooks#onBackgroundAppJob";
                        break;
                    case 403:
                        str = "com.facebook.memory.surfacemetrics.enabler.m4a.M4aMemoryProgramInitializer#onAppInit";
                        break;
                    case 404:
                        str = "com.facebook.memorytimeline.di.enabler.MemoryTimelineEnabler#startTrackingMemory";
                        break;
                    case 405:
                        str = "com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger#init";
                        break;
                    case 406:
                        str = "com.facebook.messaging.app.init.OrcaCrashLoopDrill#init";
                        break;
                    case 407:
                        str = "com.facebook.messaging.business.plugins.suggestedreply.control.UserSuggestedReplyPrefetchAppJob#init";
                        break;
                    case 408:
                        str = "com.facebook.messaging.connectivity.ConnectionStatusMonitorInitializer#init";
                        break;
                    case 409:
                        str = "com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer#onAppForegrounded";
                        break;
                    case 410:
                        str = "com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer#onFirstAppForegrounded";
                        break;
                    case 411:
                        str = "com.facebook.messaging.database.analytics.DatabaseDeltaLogger#logDatabaseDelta";
                        break;
                    case 412:
                        str = "com.facebook.messaging.database.analytics.DatabaseStatsLogger#init";
                        break;
                    case 413:
                        str = "com.facebook.messaging.filelogger.MessagingFileLogger#maybeClearExpiredLogsWhenIdle";
                        break;
                    case 414:
                        str = "com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger#onLoginComplete";
                        break;
                    case 415:
                        str = "com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger#onFirstAppForegrounded";
                        break;
                    case 416:
                        str = "com.facebook.messaging.ipc.MessengerUserUtilsCacheInvalidator#onAppInit";
                        break;
                    case 417:
                        str = "com.facebook.messaging.livelocation.bindings.MessengerLiveLocationInitializer#initImpl";
                        break;
                    case 418:
                        str = "com.facebook.messaging.msys.core.MsysThreadListObserverAppStateManager#onAppForeground";
                        break;
                    case 419:
                        str = "com.facebook.messaging.msys.core.MsysThreadListObserverAppStateManager#onAppBackground";
                        break;
                    case 420:
                        str = "com.facebook.messaging.msys.errornotifications.MsysErrorNotificationHandlerAppJob#onEnterBackgroundTrigger";
                        break;
                    case 421:
                        str = "com.facebook.messaging.nativepagereply.analytics.BusinessInboxMessagingUserFlowLogger#onLogout";
                        break;
                    case 422:
                        str = "com.facebook.messaging.nativepagereply.badgeupdate.logging.ProfileBadgeImpressionLogger#reportBadgeImpressionOnAppForegrounded";
                        break;
                    case 423:
                        str = "com.facebook.messaging.nativepagereply.notification.logging.BusinessInboxNotificationLoggerInitJob#initTrigger";
                        break;
                    case 424:
                        str = "com.facebook.messaging.nativepagereply.shortcuts.updatereciever.CurrentAccountInboxBadgeUpdateReceiver#init";
                        break;
                    case 425:
                        str = "com.facebook.messaging.read.ReadThreadInitializer#init";
                        break;
                    case 426:
                        str = "com.facebook.messaging.send.client.SendFailureNotificationsCleaner#init";
                        break;
                    case 427:
                        str = "com.facebook.messaging.send.client.StartupRetryInitializer#init";
                        break;
                    case 428:
                        str = "com.facebook.messaging.stella.contacts.StellaContactBroadcastReceiver.AppJobHelper#init";
                        break;
                    case 429:
                        str = "com.facebook.messaging.sync.MessagesSyncLogger#onEnterForeground";
                        break;
                    case 430:
                        str = "com.facebook.messaging.sync.MessagesSyncLogger#onEnterBackground";
                        break;
                    case 431:
                        str = "com.facebook.messaging.sync.connection.MessagesSyncLoggedInUserFetcher#init";
                        break;
                    case 432:
                        str = "com.facebook.messenger.app.OrcaLibPhoneNumberInitializer#init";
                        break;
                    case 433:
                        str = "com.facebook.messenger.warmup.EarliestPossibleColdStartClassPreloadStarterOrca.ExperimentUpdater#init";
                        break;
                    case 434:
                        str = "com.facebook.messenger.msys.logging.MessengerMsysBackgroundLoggerAppJob#onBackgroundAppJobTrigger";
                        break;
                    case 435:
                        str = "com.facebook.messenger.msys.logging.MessengerMsysBackgroundLoggerAppJob#onForegroundAppJobTrigger";
                        break;
                    case 436:
                        str = "com.facebook.mobileboost.apps.extra.BoostAppJob#initAppJob";
                        break;
                    case 437:
                        str = "com.facebook.multiusermqtt.utils.ClientSubscriptionCollector#init";
                        break;
                    case 438:
                        str = "com.facebook.nativetemplates.fb.state.NTStateJSVM#init";
                        break;
                    case 439:
                        str = "com.facebook.offlineexperimentbase.fdid.fb.FdidOfflineExperimentAATester#onAppBackgrounded";
                        break;
                    case 440:
                        str = "com.facebook.orca.notify.MessagesNotificationManager#init";
                        break;
                    case 441:
                        str = "com.facebook.orca.notify.MessengerLauncherBadgesControllerAppJob#initTrigger";
                        break;
                    case 442:
                        str = "com.facebook.papaya.fb.messenger.MessengerPapayaBackgroundJob#onAppBackgrounded";
                        break;
                    case 443:
                        str = "com.facebook.papaya.fb.messenger.MessengerPapayaBatchEngineBackgroundJob#onAppBackgrounded";
                        break;
                    case 444:
                        str = "com.facebook.papaya.fb.messenger.MessengerPapayaFADoubleLoggingBackgroundJob#onAppBackgrounded";
                        break;
                    case 445:
                        str = "com.facebook.papaya.fb.messenger.MessengerPapayaLightweightEngineBackgroundJob#onAppBackgrounded";
                        break;
                    case 446:
                        str = "com.facebook.papaya.fb.messenger.MessengerPapayaSyntheticLoggingBackgroundJob#onAppBackgrounded";
                        break;
                    case 447:
                        str = "com.facebook.payments.dcp.DcpColdStartSynchronization#init";
                        break;
                    case 448:
                        str = "com.facebook.perf.startupstatemachine.StartupStateMachine#appJobClearStartupWhenUserLeavesApp";
                        break;
                    case 449:
                        str = "com.facebook.platformlogger.PlatformLoggerInit#init";
                        break;
                    case 450:
                        str = "com.facebook.privacyflowtrigger.PrivacyFlowTriggerAppJob#onNewLoggedInSession";
                        break;
                    case 451:
                        str = "com.facebook.privacyflowtrigger.PrivacyFlowTriggerAppJob#onAppForegrounded";
                        break;
                    case 452:
                        str = "com.facebook.privacypermissionsnapshots.fb.PrivacyPermissionSnapshotsLoggerController#logPermissionsSnapshots";
                        break;
                    case 453:
                        str = "com.facebook.push.init.PushInitializer#init";
                        break;
                    case 454:
                        str = "com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber#init";
                        break;
                    case 455:
                        str = "com.facebook.quicklog.dataproviders.IoStatsProvider#onBackgroundAppJob";
                        break;
                    case 456:
                        str = "com.facebook.quicklog.module.QPLOnAppBackgroundedJob#onAppBackgrounded";
                        break;
                    case 457:
                        str = "com.facebook.quicklog.module.QPLOnApplicationInit#onApplicationInit";
                        break;
                    case 458:
                        str = "com.facebook.quicklog.module.QplHealthCountersLifecycleJob#onAppForegrounded";
                        break;
                    case 459:
                        str = "com.facebook.quicklog.module.QplHealthCountersLifecycleJob#onAppBackgrounded";
                        break;
                    case 460:
                        str = "com.facebook.redex.dynamicanalysis.support.DynamicAnalysisConfigSync#init";
                        break;
                    case 461:
                        str = "com.facebook.resources.impl.loading.downloader.voltron.VoltronResourcePreloader#init";
                        break;
                    case 462:
                        str = "com.facebook.rtc.expression.RtcVideoExpressionInitializer#init";
                        break;
                    case 463:
                        str = "com.facebook.rti.orca.FbnsLiteInitializer#init";
                        break;
                    case 464:
                        str = "com.facebook.secure.intentlogger.BumpUpLogEndpointMobileConfigListener#init";
                        break;
                    case 465:
                        str = "com.facebook.secure.intentlogger.IntentLoggerMobileConfigListener#init";
                        break;
                    case 466:
                        str = "com.facebook.secure.intentswitchoff.IntentSwitchOffMobileConfigDI#init";
                        break;
                    case 467:
                        str = "com.facebook.storage.bigfoot.apps.fbapps.FBAppsAvailableSpaceMonitor#onAppForeground";
                        break;
                    case 468:
                        str = "com.facebook.surfaces.fb.PrewarmingJobsQueue#moveToForegroundImmediate";
                        break;
                    case 469:
                        str = "com.facebook.surfaces.fb.PrewarmingJobsQueue#moveToForeground";
                        break;
                    case 470:
                        str = "com.facebook.surfaces.fb.PrewarmingJobsQueue#moveToBackground";
                        break;
                    case 471:
                        str = "com.facebook.sync.SyncInitializer#init";
                        break;
                    case 472:
                        str = "com.facebook.sync.SyncInitializer#onForegroundAppJobImmediate";
                        break;
                    case 473:
                        str = "com.facebook.tigon.analyticslog.AppNetSessionIdLogger#onInit";
                        break;
                    case 474:
                        str = "com.facebook.ui.media.cache.FileCacheDelayedWorkerScheduler#init";
                        break;
                    case 475:
                        str = "com.facebook.xanalytics.provider.NativeXAnalyticsLowPriorityInit#init";
                        break;
                    case 476:
                        str = "com.facebook.xanalytics.provider.NativeXAnalyticsProvider#onForegroundAppJob";
                        break;
                    case 477:
                        str = "com.facebook.xanalytics.provider.NativeXAnalyticsProvider#onBackgroundAppJob";
                        break;
                    case 478:
                        str = "com.facebook.zero.LocalZeroTokenManagerReceiverRegistration#onForegroundAppJob";
                        break;
                    case 479:
                        str = "com.facebook.zero.service.ZeroInterstitialEligibilityManager#onForegroundAppJob";
                        break;
                    case 480:
                        str = "com.facebook.zero.service.ZeroInterstitialEligibilityManager#onLoginQueryCompleteAppJob";
                        break;
                    case 481:
                        str = "com.facebook.zero.service.ZeroInterstitialEligibilityManager#onLoginQueryCompleteImmediateAppJob";
                        break;
                    case 482:
                        str = "com.facebook.zero.cms.ZeroCmsUtil#init";
                        break;
                    case 483:
                        str = "com.facebook.zero.sdk.fb4a.AppStateListener#onForegroundAppJob";
                        break;
                    case 484:
                        str = "com.facebook.zero.sdk.fb4a.AppStateListener#onBackgroundedAppJob";
                        break;
                    case 485:
                        str = "com.facebook.zero.sdk.fb4a.AppStateListener#onNetworkConnectivityChanged";
                        break;
                    case 486:
                        str = "com.facebook.zero.sdk.fb4a.AppStateListener#onUserLogin";
                        break;
                    case 487:
                        str = "com.facebook.zero.sdk.fb4a.AppStateListener#onUserLogout";
                        break;
                    case 488:
                        str = "com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider#maybeInitFullStore";
                        break;
                    case 489:
                        str = "com.facebook.zero.zerobalance.ping.ZeroBalancePingController#onNetworkConnectivityChanged";
                        break;
                    case 490:
                        str = "com.facebook.zero.zerobalance.ping.ZeroPaidPingManager#onNetworkConnectivityChanged";
                        break;
                    case 491:
                        str = "com.facebook.profilo.blackbox.breakpad.BreakpadDumpProcessJob#processDumpsOnAppStartup";
                        break;
                    case 492:
                        str = "com.facebook.profilo.blackbox.manager.BlackBoxAppStateAwareManager#onAppForegrounded";
                        break;
                    case 493:
                        str = "com.facebook.profilo.blackbox.manager.BlackBoxAppStateAwareManager#onAppBackgrounded";
                        break;
                    case 494:
                        str = "com.facebook.profilo.mmapbuf.MmapBufferProcessJob#cleanupMmapBuffersOnAppStartup";
                        break;
                    case 495:
                        str = "com.facebook.profilo.module.AfterColdStartInitializer#init";
                        break;
                    case 496:
                        str = "com.facebook.profilo.module.AfterColdStartInitializer#initAfterLoginQueriesComplete";
                        break;
                    case 497:
                        str = "com.facebook.profilo.module.AfterColdStartInitializer#initAfterLogin";
                        break;
                    case 498:
                        str = "com.facebook.profilo.module.NotificationControls#init";
                        break;
                    case 499:
                        str = "com.facebook.composer.media.picker.iggallerycard.IGGalleryCardForegroundedAppJob#onAppForegrounded";
                        break;
                    case 500:
                        str = "com.facebook.katana.activity.paneldefinition.panelnux.SlidingPanelEntryPointNuxAppJob#maybeShowSlidingPanelNux";
                        break;
                    case 501:
                        str = "com.facebook.messaging.encryptedbackups.appjob.InfiniteRetroactiveBackupsStartupJob#onFirstForegroundAppJob";
                        break;
                    case 502:
                        str = "com.facebook.messaging.encryptedbackups.passkey.appjob.EbPasskeyAutoLinkJob#onForeground";
                        break;
                    case 503:
                        str = "com.facebook.messaging.messageexpiration.appjob.FBMMessageExpirationNUXToggleStateSync#onAppStartup";
                        break;
                    case 504:
                        str = "com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler#onAppStartup";
                        break;
                    case 505:
                        str = "com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler#onForegroundAppJob";
                        break;
                    case 506:
                        str = "com.facebook.messaging.storagemanagement.appjob.StorageManagementAppJob#onForegroundAppJob";
                        break;
                    case 507:
                        str = "com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji#init";
                        break;
                    case 508:
                        str = "com.facebook.quickpromotion.QpClientMetadataAppJob#logClientMetadata";
                        break;
                    case 509:
                        str = "com.facebook.rp.platform.metaai.rsys.pregeneratesdp.appjob.PregenerateSdpAppJob#initOnAppStartIfLoggedIn";
                        break;
                    case 510:
                        str = "com.facebook.rp.platform.metaai.rsys.pregeneratesdp.appjob.PregenerateSdpAppJob#initOnLogin";
                        break;
                    case 511:
                        str = "com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener#onAppInit";
                        break;
                    default:
                        str = "";
                        break;
                }
                c468724i.A04 = StringFormatUtil.formatStrLocaleSafe(str, new Object[0]);
                c468724i.A03 = new Runnable(abstractC63322tj, i) { // from class: X.24l
                    public static final String __redex_internal_original_name = "AppJobsSchedulerTriggersQueue$AppJobsRunnable";
                    public final int A00;
                    public final AbstractC63322tj A01;

                    public RunnableC469024l(AbstractC63322tj abstractC63322tj2, int i2) {
                        this.A01 = abstractC63322tj2;
                        this.A00 = i2;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to find 'out' block for switch in B:1136:0x0063. Please report as an issue. */
                    /* JADX WARN: Failed to find 'out' block for switch in B:2218:0x10c1. Please report as an issue. */
                    /* JADX WARN: Removed duplicated region for block: B:1514:0x063d  */
                    /* JADX WARN: Removed duplicated region for block: B:1515:0x063e  */
                    /* JADX WARN: Removed duplicated region for block: B:2056:0x0e6e A[FALL_THROUGH] */
                    /* JADX WARN: Removed duplicated region for block: B:2205:0x109e  */
                    /* JADX WARN: Removed duplicated region for block: B:2220:0x10c6 A[PHI: r5
                      0x10c6: PHI (r5v4 java.lang.String) = 
                      (r5v3 java.lang.String)
                      (r5v3 java.lang.String)
                      (r5v3 java.lang.String)
                      (r5v7 java.lang.String)
                      (r5v7 java.lang.String)
                      (r5v7 java.lang.String)
                      (r5v8 java.lang.String)
                     binds: [B:2204:0x109c, B:2210:0x10aa, B:2212:0x10ae, B:2214:0x10b8, B:2216:0x10bc, B:2217:0x10be, B:2219:0x10c4] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() {
                        String str3;
                        C62112rg c62112rgA00;
                        Integer numValueOf;
                        String strA00;
                        boolean zA0i;
                        QuickPerformanceLogger quickPerformanceLogger;
                        int i2;
                        AbstractC63322tj abstractC63322tj2 = this.A01;
                        int i3 = this.A00;
                        C468124c c468124c = (C468124c) abstractC63322tj2;
                        try {
                            if (c468124c.A05.compareAndSet(true, false)) {
                                AnonymousClass242 anonymousClass242 = (AnonymousClass242) c468124c.A01.A00.get();
                                String str4 = ((AbstractC63322tj) c468124c).A04;
                                if (!((AbstractC63322tj) c468124c).A00) {
                                    if (str4.equals("application_init")) {
                                        quickPerformanceLogger = (QuickPerformanceLogger) anonymousClass242.A03.A00.get();
                                        i2 = 3997702;
                                    } else if (str4.equals("first_app_foregrounded")) {
                                        quickPerformanceLogger = (QuickPerformanceLogger) anonymousClass242.A03.A00.get();
                                        i2 = 3997701;
                                    }
                                    quickPerformanceLogger.markerStart(i2);
                                }
                            }
                            C0M4 c0m4 = c468124c.A04.A00;
                            long jNow = ((C0Js) c0m4.get()).now();
                            C0M4 c0m42 = c468124c.A02.A00;
                            c0m42.get();
                            C94974cW c94974cW = (C94974cW) c468124c.A00.A00.get();
                            String str5 = "com.facebook.distribgw.client.di.AppStateSyncerProvider";
                            String str6 = "com.facebook.distribgw.client.di.AppStateSyncerProvider";
                            boolean z2 = true;
                            switch (i3) {
                                case 0:
                                    str5 = "com.facebook.account.common.logging.AccountSwitchPerfLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                        break;
                                    } else {
                                        z2 = false;
                                        break;
                                    }
                                case 1:
                                    str5 = "com.facebook.acradi.criticaldata.setter.AcraCriticalDataController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 2:
                                    str5 = "com.facebook.apk_testing.ApkTestingExposureLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 3:
                                    str5 = "com.facebook.appcomponentmanager.appinit.PreTosAppInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 4:
                                case 5:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 31:
                                case 32:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                case 134:
                                case 135:
                                case 136:
                                case 239:
                                case 240:
                                case 241:
                                case 242:
                                case 243:
                                case 286:
                                case 287:
                                case 288:
                                case 294:
                                case 295:
                                case 296:
                                case 312:
                                case 313:
                                case 314:
                                case 315:
                                case 373:
                                case 374:
                                case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                                case 468:
                                case 469:
                                case 470:
                                case 479:
                                case 480:
                                case 481:
                                case 483:
                                case 484:
                                case 485:
                                case 486:
                                case 487:
                                case 495:
                                case 496:
                                case 497:
                                    break;
                                case 6:
                                    str5 = "com.facebook.appperf.ttrc.TTRCTraceAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 7:
                                    str5 = "com.facebook.art.dexlogger.fb4a.ReportAndroidDexInfoAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 8:
                                    str5 = "com.facebook.audience.wearable.cache.WearablesDeviceInfoCacheAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 9:
                                    str5 = "com.facebook.base.startup.injectionreporter.impl.EarlyInjectionReporterImpl";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 14:
                                    str5 = "com.facebook.browser.lite.extensions.autofill.facebook.datamanager.FBAutofillDataManagerInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 15:
                                    str5 = "com.facebook.common.coldstartexperiments.writer.module.FbColdStartExperimentsWriter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 16:
                                case 17:
                                    str5 = "com.facebook.common.i18n.zawgyi.ZawgyiFontDetectorIntegration";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 18:
                                    str5 = "com.facebook.common.init.impl.FbSharedPreferenceInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 19:
                                    str5 = "com.facebook.common.lsplugins.accountchangecachecleaner.AccountChangeCacheCleaner";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 20:
                                    str5 = "com.facebook.common.memory.frameworkoemleakfix.di.FrameworkOemLeakFixHelper";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 21:
                                case 22:
                                    str5 = "com.facebook.common.netchecker.AndroidNetChecker";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 23:
                                case 24:
                                    str5 = "com.facebook.common.netchecker.NetChecker";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 25:
                                    str5 = "com.facebook.common.network.FbNetworkManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 26:
                                    str5 = "com.facebook.common.networkmonitor.NetworkConnectionMonitor";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 27:
                                    str5 = "com.facebook.common.startupconfig.init.StartupConfigsIniter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 28:
                                    str5 = "com.facebook.composer.media.picker.iggallerycard.IGGalleryCardBackgroundedAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 29:
                                case 30:
                                    str5 = "com.facebook.composer.media.picker.sfvToReel.SfvToReelsRetrieveOptInStateAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 34:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    str5 = "com.facebook.composer.publish.StoriesTrayVisibilityChangeLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 36:
                                    str5 = "com.facebook.composer.publish.cache.pendingstory.voltron.PendingStoryStoreAppJobForMessenger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                    str5 = "com.facebook.crossappvalue.FBMMessengerExposures";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                    str5 = "com.facebook.crossposting.configManager.FBUnifiedXpostingConfigsInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                    str5 = "com.facebook.darts.DartsLoggerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                    str5 = "com.facebook.darts.FileDartsLoggerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                    str5 = "com.facebook.darts.MLDWDartsLoggerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                    str5 = "com.facebook.database.olddbcleaner.OldDatabasesCleaner";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 44:
                                case 45:
                                    str5 = "com.facebook.debug.perfoverlay.PerfOverlayAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 46:
                                case 47:
                                    str5 = "com.facebook.debug.saddataoverlay.SadDataOverlayAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                    str5 = "com.facebook.device_id.UniqueFamilyDeviceIdBroadcastSender";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 49:
                                    str5 = "com.facebook.dialtone.carrierinsights.CarrierInsightsDialog";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                    str5 = "com.facebook.fbavatar.avatarstatusjob.FBAvatarStatusAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 51:
                                case 52:
                                    str5 = "com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 53:
                                    str5 = "com.facebook.fbshorts.analytics.interruption.FbShortsInterruptionStateManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 54:
                                    str5 = "com.facebook.fbui.fonts.prefetch.FontPrefetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 55:
                                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                    str5 = "com.facebook.fbui.uitracker.logger.UITrackerLoggingInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 57:
                                    str5 = "com.facebook.fds.errorstate.FDSFailedLoadingStatePreloadImagesAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 58:
                                    str5 = "com.facebook.feed.logging.waterfall.VpvWaterfallLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 59:
                                case 60:
                                    str5 = "com.facebook.feed.video.inline.sound.api.BackgroundAudioStateManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 61:
                                    str5 = "com.facebook.feedback.reactions.info.FeedbackReactionsCleaner";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 62:
                                    str5 = "com.facebook.feedback.reactions.info.FeedbackReactionsDownloader";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                    str5 = "com.facebook.fixie.apps.messenger.MessengerFixieOps";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 64:
                                    str5 = "com.facebook.fxcal.upsell.common.FxFbAppBackgroundedNativeAuthLoggingUtil";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 65:
                                    str5 = "com.facebook.fxcal.upsell.common.FxFbAppStartNativeAuthLoggingUtil";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 66:
                                    str5 = "com.facebook.fxcal.upsell.common.FxFbAppStartServerImpressionMigrationUtil";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 67:
                                    str5 = "com.facebook.fxcal.upsell.common.PymkUnitUpsellAppStartNativeAuthUtil";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 68:
                                    str5 = "com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 69:
                                    str5 = "com.facebook.fxwaffleholdoutgating.startup.FXFBWaffleHoldoutGatingAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 70:
                                    str5 = "com.facebook.gk.appjob.GatekeeperUsageReporterAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 71:
                                    str5 = "com.facebook.growth.sem.SemColdStartLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 72:
                                    str5 = "com.facebook.imagepipeline.internal.CacheEmergencyDeleter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 73:
                                    str5 = "com.facebook.inject.nullability.NullableInjectionsLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 74:
                                case 75:
                                    str5 = "com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 76:
                                    str5 = "com.facebook.inspiration.messenger.editor.appjob.MessengerInspirationAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 77:
                                    str5 = "com.facebook.inspiration.messenger.prefetch.InspirationMessengerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 78:
                                case 79:
                                    str5 = "com.facebook.location.foreground.ForegroundLocationFrameworkController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 80:
                                    str5 = "com.facebook.media.upload.photo.MultiStepResumeJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 81:
                                    str5 = "com.facebook.messaging.accountswitch.accountprovider.FetchSOAPAccountsAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 82:
                                    str5 = "com.facebook.messaging.accountswitch.appjobs.AccountSwitchAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 83:
                                    str5 = "com.facebook.messaging.accountswitch.appjobs.SwitchAccountUnseenFetchJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 84:
                                    str5 = "com.facebook.messaging.additionalprofiles.drawer.gating.appjob.AccountAwareDrawerGatingSharedPrefsWriter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 85:
                                    str5 = "com.facebook.messaging.advancedcrypto.thread.events.handler.disappearingmessage.adminmessage.CleanDisappearingMessagePrefKeyAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 86:
                                    str5 = "com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 87:
                                    str5 = "com.facebook.messaging.analytics.perf.MessagingInteractionStateManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 88:
                                    str5 = "com.facebook.messaging.analytics.perf.MessagingPerformanceLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 89:
                                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                                case 91:
                                    zA0i = MessagingStateChangePerformanceLogger.A0X.A01(c94974cW);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 92:
                                    str5 = "com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 93:
                                case 94:
                                    str5 = "com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 95:
                                case 96:
                                    str5 = "com.facebook.messaging.analytics.reliability.orca.OneTraceIdAppStateManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 97:
                                    str5 = "com.facebook.messaging.appswitch.msgrtofb.securecontext.plugin.AppSwitchMsgrToFbIntentSecureContextPluginInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 98:
                                    str5 = "com.facebook.messaging.archivedchats.subscription.ArchivedFolderStartupSubscriber";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 99:
                                case 100:
                                    str5 = "com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 101:
                                    str5 = "com.facebook.messaging.baselinechecking.BaselineProfileAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 102:
                                    str5 = "com.facebook.messaging.bubbles.settings.BubblesSettingsManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 103:
                                    str5 = "com.facebook.messaging.bugreporter.search.MessagingSearchDebugDataTrackerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                    str5 = "com.facebook.messaging.business.plugins.adcreation.data.MessagingAdsWarmUpAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 105:
                                    str5 = "com.facebook.messaging.business.bizrtc.appjobs.BiiMActorIdFetchJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 106:
                                    str5 = "com.facebook.messaging.captiveportal.CaptivePortalNotificationManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 107:
                                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                                    str5 = "com.facebook.messaging.communitymessaging.mobileconfig.observer.GroupMCSubscriptionJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 109:
                                    str5 = "com.facebook.messaging.contacts.cache.ContactsServiceListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 110:
                                case 111:
                                    str5 = "com.facebook.messaging.contacts.loader.nonwork.ContactObserversRegistrationHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 112:
                                    str5 = "com.facebook.messaging.contacts.ranking.featurewallet.task.FeatureFetchScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 113:
                                    str5 = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlBackgroundScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 114:
                                    str5 = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRankingScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 115:
                                case 116:
                                    str5 = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRerankerScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 117:
                                    str5 = "com.facebook.messaging.cutover.secretconversations.appjob.SecretConversationBackgroundLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 118:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.AutoEbUpsellTypeFetchJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 119:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.DefaultEbStartupJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                case 121:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupAutoOnboardingJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 122:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupNuxFlagResetJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 123:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupOmnistoreRegisterJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 124:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsAutoRestoreStartupJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsTriggerOtcDialogJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 126:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.IntegrityCheckStartupJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                                    str5 = "com.facebook.messaging.exposurebalancer.ExposureBalancerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 128:
                                case 129:
                                case 130:
                                    zA0i = C94944cT.A0i(c94974cW, "com.facebook.messaging.familycenter.dailytimelimit.appjob.DailyTimeLimitManagerAppJob");
                                    if (!zA0i) {
                                    }
                                    break;
                                case 131:
                                case 132:
                                case 133:
                                    zA0i = C94944cT.A0i(c94974cW, "com.facebook.messaging.familycenter.scheduledbreaks.appjob.ScheduledBreaksManagerAppJob");
                                    if (!zA0i) {
                                    }
                                    break;
                                case 137:
                                    str5 = "com.facebook.messaging.familycenter.supervision.appjob.SupervisionEdgeAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 138:
                                    str5 = "com.facebook.messaging.followup.sessiontracker.InboxFollowupAppStateTrackerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 139:
                                    str5 = "com.facebook.messaging.games.emojipong.emojipongappjob.EmojiPongLoadAvatarJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 140:
                                    str5 = "com.facebook.messaging.highlightstab.logging.HTSessionManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 141:
                                case 142:
                                    str5 = "com.facebook.messaging.inbox.jewel.appjob.JewelClientNotificationGeneratorAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 143:
                                    str5 = "com.facebook.messaging.inbox.tab.badging.InboxBadgeController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 144:
                                    str5 = "com.facebook.messaging.inbox.unread.calculator.UnreadInboxItemsCalculatorAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 145:
                                    str5 = "com.facebook.messaging.lockchat.auth.AuthLockChatState";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 146:
                                    str5 = "com.facebook.messaging.login.RemoteLogoutBroadcastReceiver";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 147:
                                    str5 = "com.facebook.messaging.logout.appjob.MessengerLogoutAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 148:
                                    str5 = "com.facebook.messaging.marketplace.unread.badgecontroller.MarketplaceBadgeController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 149:
                                    str5 = "com.facebook.messaging.media.upload.MediaUploadManagerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                                    str5 = "com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 151:
                                    str5 = "com.facebook.messaging.messengerprefs.sync.NotificationPreferenceLoginSync";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 152:
                                    str5 = "com.facebook.messaging.montage.gating.MontageTabGatingUtil";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 153:
                                    str5 = "com.facebook.messaging.montage.init.MontageMessageExpirationCoordinator";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 154:
                                    str5 = "com.facebook.messaging.montage.msys.MontageMsysThreadListBroadcastListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 155:
                                    str5 = "com.facebook.messaging.montage.viewer.logging.MontageViewerActivityListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 156:
                                case 157:
                                    str5 = "com.facebook.messaging.msys.appstatecache.AppStateTracker";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 158:
                                    str5 = "com.facebook.messaging.msys.notificationengine.jobs.NotificationEngineOpenPathPushNotificationCleaner";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 159:
                                    str5 = "com.facebook.messaging.msys.pushnotifications.cleaner.MsysPushNotificationCleanerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 160:
                                    str5 = "com.facebook.messaging.msys.pushnotifications.presence.NotificationPresenceAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 161:
                                    str5 = "com.facebook.messaging.msys.thread.aibot.prefetcher.MetaAiBotInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 162:
                                    str5 = "com.facebook.messaging.muteng.appjob.MutationEngineAppStartJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 163:
                                    str5 = "com.facebook.messaging.nativepagereply.auth.cache.BusinessInboxUserStorageKeyPrefetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 164:
                                    str5 = "com.facebook.messaging.nativepagereply.badgeupdate.init.BusinessInboxBadgingInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 165:
                                    str5 = "com.facebook.messaging.nativepagereply.faq.data.prefetcher.BusinessInboxFAQPrefetchAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 166:
                                    str5 = "com.facebook.messaging.nativepagereply.filters.appjob.BusinessInboxFiltersResetAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 167:
                                    str5 = "com.facebook.messaging.navigation.home.tabs.logging.M4TabLoggerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 168:
                                    str5 = "com.facebook.messaging.neue.nux.messenger.ndx.M4ANDXEligibilityFetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 169:
                                    str5 = "com.facebook.messaging.newfriendbump.turnonsetting.appjob.NewFriendBumpTurnOnSettingAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 170:
                                    str5 = "com.facebook.messaging.notify.activenotificationstracker.ActiveNotificationsTrackerAppJobListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 171:
                                    str5 = "com.facebook.messaging.notify.backgroundaccount.manager.AccountStatusHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 172:
                                    str5 = "com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNuxUpdateAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 173:
                                    str5 = "com.facebook.messaging.notify.channel.MessengerNotificationChannelInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 174:
                                    str5 = "com.facebook.messaging.notify.fbm.FbmExposureInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 175:
                                    str5 = "com.facebook.messaging.notify.logging.conditionalworkerimpl.PushSettingsReporter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 176:
                                    str5 = "com.facebook.messaging.notify.wantratesurvey.data.WRSNotificationRemovalAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 177:
                                    str5 = "com.facebook.messaging.pagereply.init.PageReplyInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 178:
                                    str5 = "com.facebook.messaging.peopletab.segments.activenow.loader.ActiveNowPrefetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 179:
                                case 180:
                                    str5 = "com.facebook.messaging.phonebookintegration.contactschangeobserver.ContactChangeObserverRegistrationHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 181:
                                    str5 = "com.facebook.messaging.professionalmode.businesstools.statemanager.ProModeMessagingToolsStatePrefetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 182:
                                case 183:
                                    str5 = "com.facebook.messaging.push.dedup.appjob.MuteStatusUpdateAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 184:
                                case 185:
                                    str5 = "com.facebook.messaging.push.dedup.appjob.cleanup.MuteStatusCleanUpAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 186:
                                case 187:
                                    str5 = "com.facebook.messaging.quicksnap.appjob.MsgrQuicksnapAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 188:
                                    str5 = "com.facebook.messaging.responsiveness.touch.loom.MessengerTouchResponsivenessLoomTracer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 189:
                                    str5 = "com.facebook.messaging.rtc.logging.connectfunnel.appjob.xplat.OrcaConnectFunnelXplatAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 190:
                                case 191:
                                    str5 = "com.facebook.messaging.screenshotdetection.ThreadScreenshotDetector";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 192:
                                    str5 = "com.facebook.messaging.screensignaldetection.ScreenSecureActionRegistrationAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 193:
                                case 194:
                                case 195:
                                case 196:
                                case 197:
                                    zA0i = C94944cT.A0i(c94974cW, "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob");
                                    if (!zA0i) {
                                    }
                                    break;
                                case 198:
                                    str5 = "com.facebook.messaging.sounds.accessibility.MessengerAccessibilityChatSoundsDownloader";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 199:
                                    str5 = "com.facebook.messaging.sounds.audiosystemstream.MessengerStreamVolCacheJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 200:
                                    str5 = "com.facebook.messaging.sounds.notification.NotificationSoundInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 201:
                                case 202:
                                    str5 = "com.facebook.messaging.sup.appjob.SUPVideoCallingAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 203:
                                    str5 = "com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.impl.MsgrBackgroundSyncAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 204:
                                case 205:
                                    str5 = "com.facebook.messaging.wearable.plugins.appjob.WarpPluginAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 206:
                                    str5 = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.actions.inboxfolderrollback.MessageRequestFolderInboxRollbackHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 207:
                                    str5 = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.badge.msys.PendingFolderStartupSubscriber";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 208:
                                case 209:
                                    str5 = "com.facebook.messagingconnectivitylogger.mclbase.MCLAppJobDelegate";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 210:
                                    str5 = "com.facebook.messaginginblue.logging.MibLoggingExperimentExposure";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 211:
                                    str5 = "com.facebook.messenger.app.lacrima.LacrimaConfigController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 212:
                                    str5 = "com.facebook.messenger.app.preload.MessengerLightSharedPreferencesCache";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 213:
                                    str5 = "com.facebook.messenger.app.update.InAppUpdater";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 214:
                                    str5 = "com.facebook.messenger.crashloop.CrashLoopDetectorConfigController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 215:
                                    str5 = "com.facebook.messenger.crashloop.CriticalAuthDataSetter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 216:
                                case 217:
                                    str5 = "com.facebook.messenger.msys.appstate.MsysAppStateHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 218:
                                    str5 = "com.facebook.mobileconfig.init.applifecycle.fb.FbMobileConfigLifecycleRegistrar";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 219:
                                case 220:
                                    str5 = "com.facebook.mqttbypass.implementation.di.MqttBypassAppJobDi";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 221:
                                    str5 = "com.facebook.notifications.channels.NotificationChannelsManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 222:
                                    str5 = "com.facebook.odinusecases.metaai.intentclassifier.m4a.M4AIntentClassifierMLAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 223:
                                    str5 = "com.facebook.odinusecases.metaai.ner.m4a.M4ANERAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 224:
                                    str5 = "com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 225:
                                    str5 = "com.facebook.partneranalytics.marketinsights.FBLastUsedTimeJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 226:
                                    str5 = "com.facebook.partneranalytics.simcarrier.SimCarrierInfoLogWorkerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 227:
                                    str5 = "com.facebook.photos.base.debug.DebugImageTracker";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 228:
                                    str5 = "com.facebook.photos.upload.manager.UploadCrashMonitorImpl";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 229:
                                case 230:
                                    str5 = "com.facebook.photos.upload.manager.UploadManagerImpl.AppJobs";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 231:
                                    str5 = "com.facebook.photos.upload.videolite.FbUploadManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 232:
                                    str5 = "com.facebook.powermanagement.RadioPowerManagerInstaller";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 233:
                                    str5 = "com.facebook.ppml.usecases.ondeviceinstallreferrer.ODIRPurgeJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 234:
                                    str5 = "com.facebook.prefs.shared.heavy.HeavyNodeInstrumentation";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 235:
                                    str5 = "com.facebook.prefs.shared.impl.AdjustExternalValueStorageAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 236:
                                    str5 = "com.facebook.prefs.shared.impl.FbSharedPreferencesWriteLatch";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 237:
                                case 238:
                                    str5 = "com.facebook.preloader.ExperimentalPreloadManagerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 244:
                                case 245:
                                    str5 = "com.facebook.presence.DefaultPresenceManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 246:
                                    str5 = "com.facebook.presence.PresenceAfterUILoadedInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 247:
                                    str5 = "com.facebook.privacy.uiidetection.appjob.UiiDetectorInitAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 248:
                                    str5 = "com.facebook.publisher.init.PublisherInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 249:
                                    str5 = "com.facebook.quicklog.reliability.InitUserFlowJSI";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 250:
                                    str5 = "com.facebook.quickpromotion.event.QuickPromotionEventManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 251:
                                case 252:
                                    str5 = "com.facebook.quickpromotion.interstitialondemand.QpBatchFetchAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 253:
                                case 254:
                                    str5 = "com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 255:
                                case 256:
                                    str5 = "com.facebook.realtime.pulsar.PulsarAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 257:
                                    str5 = "com.facebook.resources.impl.OptionalStringResourcesAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 258:
                                    str5 = "com.facebook.resources.impl.StringResourcesFetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 259:
                                    str5 = "com.facebook.resources.impl.logger.DrawableCounterLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 260:
                                    str5 = "com.facebook.resources.impl.qt.loading.QTLanguagePackPreloader";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 261:
                                    str5 = "com.facebook.rtc.fbwebrtc.pytorchmodelloader.PytorchModelLoadManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 262:
                                    str5 = "com.facebook.rtc.helpers.rtcinitializer.RtcInitializerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 263:
                                    str5 = "com.facebook.rtc.helpers.rtcinitializer.dgwplatformizedsignalingproxyinit.DgwPlatformizedSignalingProxyInitializerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 264:
                                    str5 = "com.facebook.rtc.logging.persistence.fbimpl.LogPersistenceAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 265:
                                case 266:
                                    str5 = "com.facebook.screenshot.ScreenRecordContentObserver";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 267:
                                case 268:
                                    str5 = "com.facebook.screenshot.ScreenshotContentObserver";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 269:
                                    str5 = "com.facebook.secure.files.TempFilesCleanerJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 270:
                                case 271:
                                    str5 = "com.facebook.security.detectkitv2.m4a.DetectController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 272:
                                    str5 = "com.facebook.security.hooks.m4a.HookController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 273:
                                    str5 = "com.facebook.storage.analytics.FBFileMonitorScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 274:
                                    str5 = "com.facebook.storage.cask.fbapps.FBCask";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 275:
                                    str5 = "com.facebook.storage.cask.fbapps.adhoc.FBAppAdHocCaskRegisters";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 276:
                                    str5 = "com.facebook.storage.external.fbapps.ExternalStoragePathDebugConnection";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 277:
                                case 278:
                                    str5 = "com.facebook.storage.ionic.fbapps.IonicFBAppConnection";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 279:
                                    str5 = "com.facebook.storage.keystats.fbapps.KeyStatsConditionalWorker";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 280:
                                case 281:
                                    str5 = "com.facebook.storage.monitor.fbapps.FBAppsStorageResourceMonitor";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 282:
                                    str5 = "com.facebook.storage.trash.fbapps.FbTrashManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 283:
                                    str5 = "com.facebook.tigon.internal.TigonStartupLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 284:
                                case 285:
                                    str5 = "com.facebook.tigon.nativeservice.common.fb.NativeFBPlatformContextHolder";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 289:
                                    str5 = "com.facebook.tools.dextr.runtime.fbdetourappjob.FBProcessDetourAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 290:
                                case 291:
                                    str5 = "com.facebook.ui.browser.clickidconfig.ClickIDHelper";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 292:
                                    str5 = "com.facebook.ui.legacynavbar.abtest.WhiteChromeActivityStack";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 293:
                                    str5 = "com.facebook.video.bgaudio.BgAudioPlayerService";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 297:
                                case 298:
                                    str5 = "com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobForeground";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 299:
                                    str5 = "com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case MapboxConstants.ANIMATION_DURATION /* 300 */:
                                case 301:
                                    str5 = "com.facebook.video.fbgrootplayer.VideoAudioVolumeObserversManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 302:
                                    str5 = "com.facebook.video.plugins.AutoplayIntentSignalMonitor";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 303:
                                    str5 = "com.facebook.voltron.fbdownloader.FbAppJobScheduledPrefetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 304:
                                    str5 = "com.facebook.voltron.fbdownloader.LanguagePackCleanJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 305:
                                    str5 = "com.facebook.voltron.longtail.uploader.UploadLongtailClassLoadsAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 306:
                                    str5 = "com.facebook.voltron.runtimemodule.VoltronInitHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 307:
                                case 308:
                                    str5 = "com.facebook.workchat.tagbots.loader.TagBotsLoader";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 309:
                                    str5 = "com.facebook.xapp.messaging.audio.repository.msys.MsysVoiceMessagesProgressBackgroundAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 310:
                                case 311:
                                    str5 = "com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 316:
                                    str5 = "com.facebook.zero.messenger.semi.ZeroMessengerNuxManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 317:
                                    str5 = "com.facebook.zero.messenger.zerobalance.ZeroBalanceMessengerInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 318:
                                    str5 = "com.facebook.zero.statechange.ZeroStateChangeReporter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 319:
                                    str5 = "com.facebook.zero.trigger.ZeroBalanceForegroundTrigger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 320:
                                case 321:
                                    str5 = "com.facebook.zero.triggerv2.ZeroBalanceForegroundTriggerV2";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 322:
                                    str5 = "com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 323:
                                    str5 = "com.facebook.zero.zerobalance.ui.ZeroOptInPrefetchManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 324:
                                    str5 = "com.meta.analytics.dsp.correlation.fb.impl.FbDspCorrelationManagerImpl";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 325:
                                case 326:
                                    str5 = "com.meta.fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 327:
                                    str5 = "com.meta.fb.fborphansignalprovider.FBOrphanSignalProvider";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 328:
                                case 329:
                                    str5 = "com.meta.fb.fborphansignalprovider.FBScreenshotDetectorAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 330:
                                    str5 = "com.facebook.abtest.qe.cache.QuickExperimentMemoryCacheObserverManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 331:
                                case 332:
                                    str5 = "com.facebook.accessibility.logging.TouchExplorationStateChangeDetector";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 333:
                                    str5 = "com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 334:
                                    str5 = "com.facebook.analytics.ClientPeriodicEventReporterManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 335:
                                case 336:
                                    str5 = "com.facebook.analytics.NavigationLoggerChatHeadCoreController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 337:
                                case 338:
                                    str5 = "com.facebook.analytics.counterlogger.CommunicationScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 339:
                                    str5 = "com.facebook.analytics.NetworkDataCategorizer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 340:
                                    str5 = "com.facebook.analytics.analyticsmodule.DeviceInfoHelper";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 341:
                                    str5 = "com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 342:
                                    str5 = "com.facebook.appperf.messagequeue.apps.M4aMessageQueueDoctorInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 343:
                                    str5 = "com.facebook.attribution.LatStatusJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 344:
                                case 345:
                                case 346:
                                    zA0i = C94944cT.A0i(c94974cW, "com.facebook.battery.cpuspin.di.FbCpuSpinScheduler");
                                    if (!zA0i) {
                                    }
                                    break;
                                case 347:
                                case 348:
                                    str5 = "com.facebook.battery.instrumentation.BatteryMetricsController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 349:
                                case 350:
                                    str5 = "com.facebook.battery.instrumentation.BatteryMetricsReporter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 351:
                                    str5 = "com.facebook.battery.pie.RestrictedModeLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 352:
                                    str5 = "com.facebook.breakpad.BreakpadFlagsController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 353:
                                case 354:
                                    str5 = "com.facebook.cloudseeder.TransientNetworkTraceLateInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 355:
                                case 356:
                                    str5 = "com.facebook.common.activitycleaner.ActivityStackManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 357:
                                case 358:
                                    str5 = "com.facebook.common.activitycleaner.ActivityStackResetter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 359:
                                    str5 = "com.facebook.common.appchoreographer.USLTaskInstrumentation";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                                    str5 = "com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolAsyncInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 361:
                                case 362:
                                    str5 = "com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolLoggerAppStateListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 363:
                                case 364:
                                    str5 = "com.facebook.common.connectionstatus.FbDataConnectionManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 365:
                                    str5 = "com.facebook.common.dextricksdi.ClassLoadsRecorderJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 366:
                                    str5 = "com.facebook.common.dextricksdi.ColdstartExperimentsController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 367:
                                    str5 = "com.facebook.common.dextricksdi.ErrorReporter";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 368:
                                case 369:
                                    str5 = "com.facebook.common.dextricksdi.MlockModule";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 370:
                                    str5 = "com.facebook.common.lyradi.LyraFlagsController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 371:
                                    str5 = "com.facebook.common.userinteraction.UserInteractionHistory";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 372:
                                    str5 = "com.facebook.conditionalworker.ConditionalWorkerJobScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 376:
                                    str5 = "com.facebook.config.background.impl.ConfigurationConditionalWorker";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 377:
                                    str5 = "com.facebook.config.background.impl.ConfigurationConditionalWorkerInfo";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 378:
                                    str5 = "com.facebook.contacts.properties.CollationChangedTracker";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 379:
                                    str5 = "com.facebook.deadcode.DeadCodeConfigSync";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 380:
                                    str5 = "com.facebook.delayedworker.DelayedWorkerExecutionTimeManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 381:
                                    str5 = "com.facebook.device.DeviceConditionHelper";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 382:
                                    str5 = "com.facebook.device.resourcemonitor.ResourceManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 383:
                                case 384:
                                    str5 = "com.facebook.device.resourcemonitor.ResourceMonitor";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 385:
                                    str5 = "com.facebook.dialtone.ZeroToggleStickyModeManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 386:
                                case 387:
                                case 388:
                                case 389:
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 390:
                                    str5 = "com.facebook.errorreporting.lacrima.sender.resumable.uploader.LacrimaReportUploader";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 391:
                                case 392:
                                    str5 = "com.facebook.graphql.executor.OfflineMutationsManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 393:
                                    str5 = "com.facebook.http.config.proxies.ProxyDetector";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 394:
                                case 395:
                                case 396:
                                    zA0i = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310684314961104L);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 397:
                                case 398:
                                    str5 = "com.facebook.keyframes.fb.FbKeyframesAppStateManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 399:
                                    str5 = "com.facebook.location.providers.FbLocationStatusMonitor";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 400:
                                    str5 = "com.facebook.memory.fbmemorymanager.FBMemoryManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 401:
                                case 402:
                                    str5 = "com.facebook.memory.fbmemorymanager.FBMemoryManagerHooks";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 403:
                                    str5 = "com.facebook.memory.surfacemetrics.enabler.m4a.M4aMemoryProgramInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 404:
                                    str5 = "com.facebook.memorytimeline.di.enabler.MemoryTimelineEnabler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 405:
                                    str5 = "com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 406:
                                    str5 = "com.facebook.messaging.app.init.OrcaCrashLoopDrill";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 407:
                                    str5 = "com.facebook.messaging.business.plugins.suggestedreply.control.UserSuggestedReplyPrefetchAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 408:
                                    str5 = "com.facebook.messaging.connectivity.ConnectionStatusMonitorInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 409:
                                case 410:
                                    str5 = "com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 411:
                                    str5 = "com.facebook.messaging.database.analytics.DatabaseDeltaLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 412:
                                    str5 = "com.facebook.messaging.database.analytics.DatabaseStatsLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 413:
                                    str5 = "com.facebook.messaging.filelogger.MessagingFileLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 414:
                                case 415:
                                    str5 = "com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 416:
                                    str5 = "com.facebook.messaging.ipc.MessengerUserUtilsCacheInvalidator";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 417:
                                    str5 = "com.facebook.messaging.livelocation.bindings.MessengerLiveLocationInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 418:
                                case 419:
                                    str5 = "com.facebook.messaging.msys.core.MsysThreadListObserverAppStateManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 420:
                                    str5 = "com.facebook.messaging.msys.errornotifications.MsysErrorNotificationHandlerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 421:
                                    str5 = "com.facebook.messaging.nativepagereply.analytics.BusinessInboxMessagingUserFlowLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 422:
                                    str5 = "com.facebook.messaging.nativepagereply.badgeupdate.logging.ProfileBadgeImpressionLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 423:
                                    str5 = "com.facebook.messaging.nativepagereply.notification.logging.BusinessInboxNotificationLoggerInitJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 424:
                                    str5 = "com.facebook.messaging.nativepagereply.shortcuts.updatereciever.CurrentAccountInboxBadgeUpdateReceiver";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 425:
                                    str5 = "com.facebook.messaging.read.ReadThreadInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 426:
                                    str5 = "com.facebook.messaging.send.client.SendFailureNotificationsCleaner";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 427:
                                    str5 = "com.facebook.messaging.send.client.StartupRetryInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 428:
                                    str5 = "com.facebook.messaging.stella.contacts.StellaContactBroadcastReceiver.AppJobHelper";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 429:
                                case 430:
                                    str5 = "com.facebook.messaging.sync.MessagesSyncLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 431:
                                    str5 = "com.facebook.messaging.sync.connection.MessagesSyncLoggedInUserFetcher";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 432:
                                    str5 = "com.facebook.messenger.app.OrcaLibPhoneNumberInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 433:
                                    str5 = "com.facebook.messenger.warmup.EarliestPossibleColdStartClassPreloadStarterOrca.ExperimentUpdater";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 434:
                                case 435:
                                    str5 = "com.facebook.messenger.msys.logging.MessengerMsysBackgroundLoggerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 436:
                                    str5 = "com.facebook.mobileboost.apps.extra.BoostAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 437:
                                    str5 = "com.facebook.multiusermqtt.utils.ClientSubscriptionCollector";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 438:
                                    str5 = "com.facebook.nativetemplates.fb.state.NTStateJSVM";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 439:
                                    str5 = "com.facebook.offlineexperimentbase.fdid.fb.FdidOfflineExperimentAATester";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 440:
                                    str5 = "com.facebook.orca.notify.MessagesNotificationManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 441:
                                    str5 = "com.facebook.orca.notify.MessengerLauncherBadgesControllerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 442:
                                    str5 = "com.facebook.papaya.fb.messenger.MessengerPapayaBackgroundJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 443:
                                    str5 = "com.facebook.papaya.fb.messenger.MessengerPapayaBatchEngineBackgroundJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 444:
                                    str5 = "com.facebook.papaya.fb.messenger.MessengerPapayaFADoubleLoggingBackgroundJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 445:
                                    str5 = "com.facebook.papaya.fb.messenger.MessengerPapayaLightweightEngineBackgroundJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 446:
                                    str5 = "com.facebook.papaya.fb.messenger.MessengerPapayaSyntheticLoggingBackgroundJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 447:
                                    str5 = "com.facebook.payments.dcp.DcpColdStartSynchronization";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 448:
                                    str5 = "com.facebook.perf.startupstatemachine.StartupStateMachine";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 449:
                                    str5 = "com.facebook.platformlogger.PlatformLoggerInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 450:
                                case 451:
                                    str5 = "com.facebook.privacyflowtrigger.PrivacyFlowTriggerAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 452:
                                    str5 = "com.facebook.privacypermissionsnapshots.fb.PrivacyPermissionSnapshotsLoggerController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 453:
                                    str5 = "com.facebook.push.init.PushInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 454:
                                    str5 = "com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 455:
                                    str5 = "com.facebook.quicklog.dataproviders.IoStatsProvider";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 456:
                                    str5 = "com.facebook.quicklog.module.QPLOnAppBackgroundedJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 457:
                                    str5 = "com.facebook.quicklog.module.QPLOnApplicationInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 458:
                                case 459:
                                    str5 = "com.facebook.quicklog.module.QplHealthCountersLifecycleJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 460:
                                    str5 = "com.facebook.redex.dynamicanalysis.support.DynamicAnalysisConfigSync";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 461:
                                    str5 = "com.facebook.resources.impl.loading.downloader.voltron.VoltronResourcePreloader";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 462:
                                    str5 = "com.facebook.rtc.expression.RtcVideoExpressionInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 463:
                                    str5 = "com.facebook.rti.orca.FbnsLiteInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 464:
                                    str5 = "com.facebook.secure.intentlogger.BumpUpLogEndpointMobileConfigListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 465:
                                    str5 = "com.facebook.secure.intentlogger.IntentLoggerMobileConfigListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 466:
                                    str5 = "com.facebook.secure.intentswitchoff.IntentSwitchOffMobileConfigDI";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 467:
                                    str5 = "com.facebook.storage.bigfoot.apps.fbapps.FBAppsAvailableSpaceMonitor";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 471:
                                case 472:
                                    str5 = "com.facebook.sync.SyncInitializer";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 473:
                                    str5 = "com.facebook.tigon.analyticslog.AppNetSessionIdLogger";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 474:
                                    str5 = "com.facebook.ui.media.cache.FileCacheDelayedWorkerScheduler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 475:
                                    str5 = "com.facebook.xanalytics.provider.NativeXAnalyticsLowPriorityInit";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 476:
                                case 477:
                                    str5 = "com.facebook.xanalytics.provider.NativeXAnalyticsProvider";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 478:
                                    str5 = "com.facebook.zero.LocalZeroTokenManagerReceiverRegistration";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 482:
                                    str5 = "com.facebook.zero.cms.ZeroCmsUtil";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 488:
                                    str5 = "com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 489:
                                    str5 = "com.facebook.zero.zerobalance.ping.ZeroBalancePingController";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 490:
                                    str5 = "com.facebook.zero.zerobalance.ping.ZeroPaidPingManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 491:
                                    str5 = "com.facebook.profilo.blackbox.breakpad.BreakpadDumpProcessJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 492:
                                case 493:
                                    str5 = "com.facebook.profilo.blackbox.manager.BlackBoxAppStateAwareManager";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 494:
                                    str5 = "com.facebook.profilo.mmapbuf.MmapBufferProcessJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 498:
                                    str5 = "com.facebook.profilo.module.NotificationControls";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 499:
                                    str5 = "com.facebook.composer.media.picker.iggallerycard.IGGalleryCardForegroundedAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 500:
                                    str5 = "com.facebook.katana.activity.paneldefinition.panelnux.SlidingPanelEntryPointNuxAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 501:
                                    str5 = "com.facebook.messaging.encryptedbackups.appjob.InfiniteRetroactiveBackupsStartupJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 502:
                                    str5 = "com.facebook.messaging.encryptedbackups.passkey.appjob.EbPasskeyAutoLinkJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 503:
                                    str5 = "com.facebook.messaging.messageexpiration.appjob.FBMMessageExpirationNUXToggleStateSync";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 504:
                                case 505:
                                    str5 = "com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 506:
                                    str5 = "com.facebook.messaging.storagemanagement.appjob.StorageManagementAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 507:
                                    str5 = "com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 508:
                                    str5 = "com.facebook.quickpromotion.QpClientMetadataAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 509:
                                case 510:
                                    str5 = "com.facebook.rp.platform.metaai.rsys.pregeneratesdp.appjob.PregenerateSdpAppJob";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                case 511:
                                    str5 = "com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener";
                                    zA0i = C94944cT.A0i(c94974cW, str5);
                                    if (!zA0i) {
                                    }
                                    break;
                                default:
                                    z2 = false;
                                    break;
                            }
                            int iNow = (int) (((C0Js) c0m4.get()).now() - jNow);
                            c0m42.get();
                            switch (i3) {
                                case 0:
                                    str3 = "AccountSwitchPerfLogger.onAppBackgroundedMarker";
                                    break;
                                case 1:
                                    str3 = "AcraCriticalDataController.init";
                                    break;
                                case 2:
                                    str3 = "ApkTestingExposureLogger.init";
                                    break;
                                case 3:
                                    str3 = "PreTosAppInit.enableFlagClear";
                                    break;
                                case 4:
                                    str3 = "M4aTimeoutConfigInitializer.firstAppForeground";
                                    break;
                                case 5:
                                    str3 = "M4aTimeoutConfigInitializer.appInit";
                                    break;
                                case 6:
                                    str3 = "TTRCTraceAppJob.backgroundedImmediate";
                                    break;
                                case 7:
                                    str3 = "ReportAndroidDexInfoAppJob.run";
                                    break;
                                case 8:
                                    str3 = "WearablesDeviceInfoCacheAppJob.loadWearablesDeviceInfoCache";
                                    break;
                                case 9:
                                    str3 = "EarlyInjectionReporterImpl.sendReports";
                                    break;
                                case 10:
                                    str3 = "FbAnimatorLeakDetector.init";
                                    break;
                                case 11:
                                    str3 = "FbAnimatorLeakDetector.onBackgroundAppJob";
                                    break;
                                case 12:
                                    str3 = "SamsungWarningNotificationLogger.init";
                                    break;
                                case 13:
                                    str3 = "SamsungWarningNotificationLogger.onTransition";
                                    break;
                                case 14:
                                    str3 = "FBAutofillDataManagerInit.init";
                                    break;
                                case 15:
                                    str3 = "FbColdStartExperimentsWriter.init";
                                    break;
                                case 16:
                                    str3 = "ZawgyiFontDetectorIntegration.onUserEnteredApp";
                                    break;
                                case 17:
                                    str3 = "ZawgyiFontDetectorIntegration.onUserLeftApp";
                                    break;
                                case 18:
                                    str3 = "FbSharedPreferenceInitializer.syncStartupCacheForNextColdStart";
                                    break;
                                case 19:
                                    str3 = "AccountChangeCacheCleaner.onLoginQueriesComplete";
                                    break;
                                case 20:
                                    str3 = "FrameworkOemLeakFixHelper.init";
                                    break;
                                case 21:
                                    str3 = "AndroidNetChecker.init";
                                    break;
                                case 22:
                                    str3 = "AndroidNetChecker.onForegroundAppJob";
                                    break;
                                case 23:
                                    str3 = "NetChecker.init";
                                    break;
                                case 24:
                                    str3 = "NetChecker.onForegroundAppJob";
                                    break;
                                case 25:
                                    str3 = "FbNetworkManager.init";
                                    break;
                                case 26:
                                    str3 = "NetworkConnectionMonitor.init";
                                    break;
                                case 27:
                                    str3 = "StartupConfigsIniter.init";
                                    break;
                                case 28:
                                    str3 = "IGGalleryCardBackgroundedAppJob.onAppBackgrounded";
                                    break;
                                case 29:
                                    str3 = "SfvToReelsRetrieveOptInStateAppJob.onFirstAppForegroundeded";
                                    break;
                                case 30:
                                    str3 = "SfvToReelsRetrieveOptInStateAppJob.onLoginComplete";
                                    break;
                                case 31:
                                    str3 = "PendingStoryRestoreCoordinator.onAppInit";
                                    break;
                                case 32:
                                    str3 = "PendingStoryRestoreCoordinator.onAppBackgrounded";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                    str3 = "PendingStoryRestoreCoordinator.onAppForegrounded";
                                    break;
                                case 34:
                                    str3 = "StoriesTrayVisibilityChangeLogger.onFirstAppForegrounded";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    str3 = "StoriesTrayVisibilityChangeLogger.onLoginComplete";
                                    break;
                                case 36:
                                    str3 = "PendingStoryStoreAppJobForMessenger.init";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                    str3 = "FBMMessengerExposures.init";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                    str3 = "FBUnifiedXpostingConfigsInit.firstAppForegroundedInit";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                    str3 = "DartsLoggerAppJob.onAppBackgroundedTrigger";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                    str3 = "FileDartsLoggerAppJob.onAppForegroundedImmediateTrigger";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                    str3 = "FileDartsLoggerAppJob.onAppBackgroundedTrigger";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                    str3 = "MLDWDartsLoggerAppJob.onAppForegroundedImmediateTrigger";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                    str3 = "OldDatabasesCleaner.init";
                                    break;
                                case 44:
                                    str3 = "PerfOverlayAppJob.onJobEnter";
                                    break;
                                case 45:
                                    str3 = "PerfOverlayAppJob.onJobExit";
                                    break;
                                case 46:
                                    str3 = "SadDataOverlayAppJob.onJobEnter";
                                    break;
                                case 47:
                                    str3 = "SadDataOverlayAppJob.onJobExit";
                                    break;
                                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                                    str3 = "UniqueFamilyDeviceIdBroadcastSender.onAppBackgrounded";
                                    break;
                                case 49:
                                    str3 = "CarrierInsightsDialog.onAppForeground";
                                    break;
                                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                    str3 = "FBAvatarStatusAppJob.fetchAvatarAssetsConfig";
                                    break;
                                case 51:
                                    str3 = "FBPayMessengerConfig.onUserLogin";
                                    break;
                                case 52:
                                    str3 = "FBPayMessengerConfig.initFromAppJob";
                                    break;
                                case 53:
                                    str3 = "FbShortsInterruptionStateManager.onLeaveApp";
                                    break;
                                case 54:
                                    str3 = "FontPrefetcher.init";
                                    break;
                                case 55:
                                    str3 = "UITrackerLoggingInitializer.onForeground";
                                    break;
                                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                                    str3 = "UITrackerLoggingInitializer.onBackground";
                                    break;
                                case 57:
                                    str3 = "FDSFailedLoadingStatePreloadImagesAppJob.onSimpleJobEnter";
                                    break;
                                case 58:
                                    str3 = "VpvWaterfallLogger.onAppBackground";
                                    break;
                                case 59:
                                    str3 = "BackgroundAudioStateManager.onUserEnteredApp";
                                    break;
                                case 60:
                                    str3 = "BackgroundAudioStateManager.onUserLeftApp";
                                    break;
                                case 61:
                                    str3 = "FeedbackReactionsCleaner.init";
                                    break;
                                case 62:
                                    str3 = "FeedbackReactionsDownloader.init";
                                    break;
                                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                                    str3 = "MessengerFixieOps.init";
                                    break;
                                case 64:
                                    str3 = "FxFbAppBackgroundedNativeAuthLoggingUtil.coldStartInit";
                                    break;
                                case 65:
                                    str3 = "FxFbAppStartNativeAuthLoggingUtil.coldStartInit";
                                    break;
                                case 66:
                                    str3 = "FxFbAppStartServerImpressionMigrationUtil.coldStartInit";
                                    break;
                                case 67:
                                    str3 = "PymkUnitUpsellAppStartNativeAuthUtil.coldStartInit";
                                    break;
                                case 68:
                                    str3 = "FXFBAccessLibrarySSOAndRegFlagAppJob.coldAndWarmStartAppJob";
                                    break;
                                case 69:
                                    str3 = "FXFBWaffleHoldoutGatingAppJob.coldAndWarmStartAppJob";
                                    break;
                                case 70:
                                    str3 = "GatekeeperUsageReporterAppJob.sendReport";
                                    break;
                                case 71:
                                    str3 = "SemColdStartLogger.OnUserEnteredApp";
                                    break;
                                case 72:
                                    str3 = "CacheEmergencyDeleter.init";
                                    break;
                                case 73:
                                    str3 = "NullableInjectionsLogger.onAppBackground";
                                    break;
                                case 74:
                                    str3 = "InspirationSproutSurfaceDiskStorage.onLoginComplete";
                                    break;
                                case 75:
                                    str3 = "InspirationSproutSurfaceDiskStorage.onFirstAppForeground";
                                    break;
                                case 76:
                                    str3 = "MessengerInspirationAppJob.init";
                                    break;
                                case 77:
                                    str3 = "InspirationMessengerAppJob.prefetchInspirationMessenger";
                                    break;
                                case 78:
                                    str3 = "ForegroundLocationFrameworkController.onUserEnteredApp";
                                    break;
                                case 79:
                                    str3 = "ForegroundLocationFrameworkController.onUserLeftApp";
                                    break;
                                case 80:
                                    str3 = "MultiStepResumeJob.onResumePersistedUploads";
                                    break;
                                case 81:
                                    str3 = "FetchSOAPAccountsAppJob.fetchSOAPAccounts";
                                    break;
                                case 82:
                                    str3 = "AccountSwitchAppJob.onAccountsStoredInAccountSwitcher";
                                    break;
                                case 83:
                                    str3 = "SwitchAccountUnseenFetchJob.init";
                                    break;
                                case 84:
                                    str3 = "AccountAwareDrawerGatingSharedPrefsWriter.onAppInit";
                                    break;
                                case 85:
                                    str3 = "CleanDisappearingMessagePrefKeyAppJob.cleanFbSharedPrefKeys";
                                    break;
                                case 86:
                                    str3 = "M4APsiIndexingScheduler.init";
                                    break;
                                case 87:
                                    str3 = "MessagingInteractionStateManager.cancelAllMarkersWhenUserLeavesApp";
                                    break;
                                case 88:
                                    str3 = "MessagingPerformanceLogger.waMsysConnected";
                                    break;
                                case 89:
                                    str3 = "MessagingStateChangePerformanceLogger.onAppInitialized";
                                    break;
                                case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                                    str3 = "MessagingStateChangePerformanceLogger.onEnterForeground";
                                    break;
                                case 91:
                                    str3 = "MessagingStateChangePerformanceLogger.onEnterBackground";
                                    break;
                                case 92:
                                    str3 = "MessagingConnectionBlackoutLogger.onEnterForeground";
                                    break;
                                case 93:
                                    str3 = "MessagingConnectionTimelineLogger.onEnterForeground";
                                    break;
                                case 94:
                                    str3 = "MessagingConnectionTimelineLogger.onEnterBackground";
                                    break;
                                case 95:
                                    str3 = "OneTraceIdAppStateManager.onAppForeGround";
                                    break;
                                case 96:
                                    str3 = "OneTraceIdAppStateManager.onAppBackground";
                                    break;
                                case 97:
                                    str3 = "AppSwitchMsgrToFbIntentSecureContextPluginInitializer.init";
                                    break;
                                case 98:
                                    str3 = "ArchivedFolderStartupSubscriber.subscribeArchivedFolder";
                                    break;
                                case 99:
                                    str3 = "ConnectionStatusAppJob.appBackgrounded";
                                    break;
                                case 100:
                                    str3 = "ConnectionStatusAppJob.appForegrounded";
                                    break;
                                case 101:
                                    str3 = "BaselineProfileAppJob.onAppInit";
                                    break;
                                case 102:
                                    str3 = "BubblesSettingsManager.onApplicationInit";
                                    break;
                                case 103:
                                    str3 = "MessagingSearchDebugDataTrackerAppJob.initTrigger";
                                    break;
                                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                                    str3 = "MessagingAdsWarmUpAppJob.warmupBloksLWI";
                                    break;
                                case 105:
                                    str3 = "BiiMActorIdFetchJob.init";
                                    break;
                                case 106:
                                    str3 = "CaptivePortalNotificationManager.init";
                                    break;
                                case 107:
                                    str3 = "GroupMCSubscriptionJob.onAppForeground";
                                    break;
                                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                                    str3 = "GroupMCSubscriptionJob.onAppBackground";
                                    break;
                                case 109:
                                    str3 = "ContactsServiceListener.init";
                                    break;
                                case 110:
                                    str3 = "ContactObserversRegistrationHandler.registerWhenUserEntersApp";
                                    break;
                                case 111:
                                    str3 = "ContactObserversRegistrationHandler.unregisterWhenUserLeavesApp";
                                    break;
                                case 112:
                                    str3 = "FeatureFetchScheduler.onAppBackground";
                                    break;
                                case 113:
                                    str3 = "OdmlBackgroundScheduler.onAppBackgrounded";
                                    break;
                                case 114:
                                    str3 = "OdmlRankingScheduler.onAppBackgrounded";
                                    break;
                                case 115:
                                    str3 = "OdmlRerankerScheduler.onAppBackgrounded";
                                    break;
                                case 116:
                                    str3 = "OdmlRerankerScheduler.onAppForegrounded";
                                    break;
                                case 117:
                                    str3 = "SecretConversationBackgroundLogger.onAppInitialization";
                                    break;
                                case 118:
                                    str3 = "AutoEbUpsellTypeFetchJob.onForeground";
                                    break;
                                case 119:
                                    str3 = "DefaultEbStartupJob.onForeground";
                                    break;
                                case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                                    str3 = "EncryptedBackupAutoOnboardingJob.onLoginComplete";
                                    break;
                                case 121:
                                    str3 = "EncryptedBackupAutoOnboardingJob.onAppForegrounded";
                                    break;
                                case 122:
                                    str3 = "EncryptedBackupNuxFlagResetJob.onForeground";
                                    break;
                                case 123:
                                    str3 = "EncryptedBackupOmnistoreRegisterJob.onForeground";
                                    break;
                                case 124:
                                    str3 = "EncryptedBackupsAutoRestoreStartupJob.onForeground";
                                    break;
                                case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                                    str3 = "EncryptedBackupsTriggerOtcDialogJob.onForeground";
                                    break;
                                case 126:
                                    str3 = "IntegrityCheckStartupJob.onForeground";
                                    break;
                                case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                                    str3 = "ExposureBalancerAppJob.onLoginComplete";
                                    break;
                                case 128:
                                    str3 = "DailyTimeLimitManagerAppJob.onAppForegroundedTrigger";
                                    break;
                                case 129:
                                    str3 = "DailyTimeLimitManagerAppJob.onLoginCompleteTrigger";
                                    break;
                                case 130:
                                    str3 = "DailyTimeLimitManagerAppJob.onAppBackgroundedTrigger";
                                    break;
                                case 131:
                                    str3 = "ScheduledBreaksManagerAppJob.onAppForegroundedTrigger";
                                    break;
                                case 132:
                                    str3 = "ScheduledBreaksManagerAppJob.onLoginCompleteTrigger";
                                    break;
                                case 133:
                                    str3 = "ScheduledBreaksManagerAppJob.onAppBackgroundedTrigger";
                                    break;
                                case 134:
                                    str3 = "MessengerSupervisionScreenTimeTracker.onLoginComplete";
                                    break;
                                case 135:
                                    str3 = "MessengerSupervisionScreenTimeTracker.onAppForegrounded";
                                    break;
                                case 136:
                                    str3 = "MessengerSupervisionScreenTimeTracker.onAppBackgrounded";
                                    break;
                                case 137:
                                    str3 = "SupervisionEdgeAppJob.onAppForegroundedOrLoginTrigger";
                                    break;
                                case 138:
                                    str3 = "InboxFollowupAppStateTrackerAppJob.onForeground";
                                    break;
                                case 139:
                                    str3 = "EmojiPongLoadAvatarJob.onAppForeground";
                                    break;
                                case 140:
                                    str3 = "HTSessionManager.listenToAppBackgrounds";
                                    break;
                                case 141:
                                    str3 = "JewelClientNotificationGeneratorAppJob.onAppForegrounded";
                                    break;
                                case 142:
                                    str3 = "JewelClientNotificationGeneratorAppJob.onLoginQueriesComplete";
                                    break;
                                case 143:
                                    str3 = "InboxBadgeController.init";
                                    break;
                                case 144:
                                    str3 = "UnreadInboxItemsCalculatorAppJob.initTrigger";
                                    break;
                                case 145:
                                    str3 = "AuthLockChatState.onBackgroundApp";
                                    break;
                                case 146:
                                    str3 = "RemoteLogoutBroadcastReceiver.init";
                                    break;
                                case 147:
                                    str3 = "MessengerLogoutAppJob.onAppForeground";
                                    break;
                                case 148:
                                    str3 = "MarketplaceBadgeController.init";
                                    break;
                                case 149:
                                    str3 = "MediaUploadManagerAppJob.initTrigger";
                                    break;
                                case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                                    str3 = "NotifSettingsUpdateHandler.onLoginComplete";
                                    break;
                                case 151:
                                    str3 = "NotificationPreferenceLoginSync.onLoginComplete";
                                    break;
                                case 152:
                                    str3 = "MontageTabGatingUtil.onLoginQueriesComplete";
                                    break;
                                case 153:
                                    str3 = "MontageMessageExpirationCoordinator.init";
                                    break;
                                case 154:
                                    str3 = "MontageMsysThreadListBroadcastListener.initialWarmUp";
                                    break;
                                case 155:
                                    str3 = "MontageViewerActivityListener.onAppBackgrounded";
                                    break;
                                case 156:
                                    str3 = "AppStateTracker.onEnterForeground";
                                    break;
                                case 157:
                                    str3 = "AppStateTracker.onEnterBackground";
                                    break;
                                case 158:
                                    str3 = "NotificationEngineOpenPathPushNotificationCleaner.cleanUpOldPushNotifications";
                                    break;
                                case 159:
                                    str3 = "MsysPushNotificationCleanerAppJob.onEnterBackground";
                                    break;
                                case 160:
                                    str3 = "NotificationPresenceAppJob.onFirstAppForegrounded";
                                    break;
                                case 161:
                                    str3 = "MetaAiBotInit.prefetchMetaAiTabData";
                                    break;
                                case 162:
                                    str3 = "MutationEngineAppStartJob.onAppForegrounded";
                                    break;
                                case 163:
                                    str3 = "BusinessInboxUserStorageKeyPrefetcher.init";
                                    break;
                                case 164:
                                    str3 = "BusinessInboxBadgingInitializer.init";
                                    break;
                                case 165:
                                    str3 = "BusinessInboxFAQPrefetchAppJob.fetchFAQDetails";
                                    break;
                                case 166:
                                    str3 = "BusinessInboxFiltersResetAppJob.resetFilterSelection";
                                    break;
                                case 167:
                                    str3 = "M4TabLoggerAppJob.clearContentOnBackgroundTrigger";
                                    break;
                                case 168:
                                    str3 = "M4ANDXEligibilityFetcher.fetchNDXFlow";
                                    break;
                                case 169:
                                    str3 = "NewFriendBumpTurnOnSettingAppJob.callNewFriendBumpTurnOnSettingGraphql";
                                    break;
                                case 170:
                                    str3 = "ActiveNotificationsTrackerAppJobListener.onUserLeftApp";
                                    break;
                                case 171:
                                    str3 = "AccountStatusHandler.onLoginComplete";
                                    break;
                                case 172:
                                    str3 = "BackgroundAccountNuxUpdateAppJob.onLoginComplete";
                                    break;
                                case 173:
                                    str3 = "MessengerNotificationChannelInitializer.init";
                                    break;
                                case 174:
                                    str3 = "FbmExposureInitializer.init";
                                    break;
                                case 175:
                                    str3 = "PushSettingsReporter.handleUserEnteredApp";
                                    break;
                                case 176:
                                    str3 = "WRSNotificationRemovalAppJob.initTrigger";
                                    break;
                                case 177:
                                    str3 = "PageReplyInitializer.init";
                                    break;
                                case 178:
                                    str3 = "ActiveNowPrefetcher.startLoader";
                                    break;
                                case 179:
                                    str3 = "ContactChangeObserverRegistrationHandler.maybeSyncPhonebookContacts";
                                    break;
                                case 180:
                                    str3 = "ContactChangeObserverRegistrationHandler.unregisterWhenUserLeavesApp";
                                    break;
                                case 181:
                                    str3 = "ProModeMessagingToolsStatePrefetcher.init";
                                    break;
                                case 182:
                                    str3 = "MuteStatusUpdateAppJob.updateStatus";
                                    break;
                                case 183:
                                    str3 = "MuteStatusUpdateAppJob.setAppInactiveOnBackgrounded";
                                    break;
                                case 184:
                                    str3 = "MuteStatusCleanUpAppJob.clearMuteStatusIfUserNotLoggedIn";
                                    break;
                                case 185:
                                    str3 = "MuteStatusCleanUpAppJob.cleanUpMuteStatusRows";
                                    break;
                                case 186:
                                    str3 = "MsgrQuicksnapAppJob.onAppForegrounded";
                                    break;
                                case 187:
                                    str3 = "MsgrQuicksnapAppJob.onAppBackgrounded";
                                    break;
                                case 188:
                                    str3 = "MessengerTouchResponsivenessLoomTracer.onUserLeftApp";
                                    break;
                                case 189:
                                    str3 = "OrcaConnectFunnelXplatAppJob.runAppJob";
                                    break;
                                case 190:
                                    str3 = "ThreadScreenshotDetector.onForegroundAppJob";
                                    break;
                                case 191:
                                    str3 = "ThreadScreenshotDetector.onBackgroundAppJob";
                                    break;
                                case 192:
                                    str3 = "ScreenSecureActionRegistrationAppJob.onAppInitialized";
                                    break;
                                case 193:
                                    str3 = "M4AScreenTimeSyncAppJob.onLoginCompleteTrigger";
                                    break;
                                case 194:
                                    str3 = "M4AScreenTimeSyncAppJob.onAppForegroundedImmediateTrigger";
                                    break;
                                case 195:
                                    str3 = "M4AScreenTimeSyncAppJob.onAppForeground";
                                    break;
                                case 196:
                                    str3 = "M4AScreenTimeSyncAppJob.onAppBackgroundedTrigger";
                                    break;
                                case 197:
                                    str3 = "M4AScreenTimeSyncAppJob.onLogoutCompleteTrigger";
                                    break;
                                case 198:
                                    str3 = "MessengerAccessibilityChatSoundsDownloader.init";
                                    break;
                                case 199:
                                    str3 = "MessengerStreamVolCacheJob.onForeground";
                                    break;
                                case 200:
                                    str3 = "NotificationSoundInitializer.ensureNotificationSoundsAreSavedToSystem";
                                    break;
                                case 201:
                                    str3 = "SUPVideoCallingAppJob.onAppInit";
                                    break;
                                case 202:
                                    str3 = "SUPVideoCallingAppJob.onAppForegrounded";
                                    break;
                                case 203:
                                    str3 = "MsgrBackgroundSyncAppJob.sendForegroundUserChangedBroadcast";
                                    break;
                                case 204:
                                    str3 = "WarpPluginAppJob.onAppForegrounded";
                                    break;
                                case 205:
                                    str3 = "WarpPluginAppJob.onLogoutComplete";
                                    break;
                                case 206:
                                    str3 = "MessageRequestFolderInboxRollbackHandler.rollbackMessageRequestFolderExperiment";
                                    break;
                                case 207:
                                    str3 = "PendingFolderStartupSubscriber.subscribePendingFolder";
                                    break;
                                case 208:
                                    str3 = "MCLAppJobDelegate.foregrounded";
                                    break;
                                case 209:
                                    str3 = "MCLAppJobDelegate.backgrounded";
                                    break;
                                case 210:
                                    str3 = "MibLoggingExperimentExposure.init";
                                    break;
                                case 211:
                                    str3 = "LacrimaConfigController.triggerNoncriticalInit";
                                    break;
                                case 212:
                                    str3 = "MessengerLightSharedPreferencesCache.onApplicationInit";
                                    break;
                                case 213:
                                    str3 = "InAppUpdater.checkUpdateAvailability";
                                    break;
                                case 214:
                                    str3 = "CrashLoopDetectorConfigController.init";
                                    break;
                                case 215:
                                    str3 = "CriticalAuthDataSetter.init";
                                    break;
                                case 216:
                                    str3 = "MsysAppStateHandler.onEnterForeground";
                                    break;
                                case 217:
                                    str3 = "MsysAppStateHandler.onEnterBackground";
                                    break;
                                case 218:
                                    str3 = "FbMobileConfigLifecycleRegistrar.onAppInitCompleted";
                                    break;
                                case 219:
                                    str3 = "MqttBypassAppJobDi.permitConnectionCreation";
                                    break;
                                case 220:
                                    str3 = "MqttBypassAppJobDi.blockConnectionCreation";
                                    break;
                                case 221:
                                    str3 = "NotificationChannelsManager.init";
                                    break;
                                case 222:
                                    str3 = "M4AIntentClassifierMLAppJob.init";
                                    break;
                                case 223:
                                    str3 = "M4ANERAppJob.init";
                                    break;
                                case 224:
                                    str3 = "M4APSIAppJob.init";
                                    break;
                                case 225:
                                    str3 = "FBLastUsedTimeJob.onForegroundAppJob";
                                    break;
                                case 226:
                                    str3 = "SimCarrierInfoLogWorkerAppJob.initTrigger";
                                    break;
                                case 227:
                                    str3 = "DebugImageTracker.onAppBackgrounded";
                                    break;
                                case 228:
                                    str3 = "UploadCrashMonitorImpl.doInit";
                                    break;
                                case 229:
                                    str3 = "AppJobs.onForegroundAppJob";
                                    break;
                                case 230:
                                    str3 = "AppJobs.onBackgroundAppJob";
                                    break;
                                case 231:
                                    str3 = "FbUploadManager.init";
                                    break;
                                case 232:
                                    str3 = "RadioPowerManagerInstaller.init";
                                    break;
                                case 233:
                                    str3 = "ODIRPurgeJob.purgeODIRStorage";
                                    break;
                                case 234:
                                    str3 = "HeavyNodeInstrumentation.reportHeaviestPreferenceNodes";
                                    break;
                                case 235:
                                    str3 = "AdjustExternalValueStorageAppJob.adjustExternalValues";
                                    break;
                                case 236:
                                    str3 = "FbSharedPreferencesWriteLatch.init";
                                    break;
                                case 237:
                                    str3 = "ExperimentalPreloadManagerAppJob.onAppForegroundTrigger";
                                    break;
                                case 238:
                                    str3 = "ExperimentalPreloadManagerAppJob.onAppBackgroundTrigger";
                                    break;
                                case 239:
                                    str3 = "PreloadManagerAppJob.onAppForegroundTrigger";
                                    break;
                                case 240:
                                    str3 = "PreloadManagerAppJob.onLoginCompleteTrigger";
                                    break;
                                case 241:
                                    str3 = "PreloadManagerAppJob.onNewsFeedEnterTrigger";
                                    break;
                                case 242:
                                    str3 = "PreloadManagerAppJob.moveToForegroundImmediateTrigger";
                                    break;
                                case 243:
                                    str3 = "PreloadManagerAppJob.onAppBackgroundTrigger";
                                    break;
                                case 244:
                                    str3 = "DefaultPresenceManager.onAppJobLoginComplete";
                                    break;
                                case 245:
                                    str3 = "DefaultPresenceManager.onAppJobLogoutComplete";
                                    break;
                                case 246:
                                    str3 = "PresenceAfterUILoadedInitializer.init";
                                    break;
                                case 247:
                                    str3 = "UiiDetectorInitAppJob.init";
                                    break;
                                case 248:
                                    str3 = "PublisherInitializer.init";
                                    break;
                                case 249:
                                    str3 = "InitUserFlowJSI.onFirstAppForegrounded";
                                    break;
                                case 250:
                                    str3 = "QuickPromotionEventManager.init";
                                    break;
                                case 251:
                                    str3 = "QpBatchFetchAppJob.onAppForegrounded";
                                    break;
                                case 252:
                                    str3 = "QpBatchFetchAppJob.onLoginQueriesCompleted";
                                    break;
                                case 253:
                                    str3 = "QuicksilverScreenshotDetector.onForegroundAppJob";
                                    break;
                                case 254:
                                    str3 = "QuicksilverScreenshotDetector.onBackgroundAppJob";
                                    break;
                                case 255:
                                    str3 = "PulsarAppJob.onPulsarAppJobEnter";
                                    break;
                                case 256:
                                    str3 = "PulsarAppJob.onPulsarAppJobExit";
                                    break;
                                case 257:
                                    str3 = "OptionalStringResourcesAppJob.init";
                                    break;
                                case 258:
                                    str3 = "StringResourcesFetcher.refreshUserGender";
                                    break;
                                case 259:
                                    str3 = "DrawableCounterLogger.onUserLeftApp";
                                    break;
                                case 260:
                                    str3 = "QTLanguagePackPreloader.init";
                                    break;
                                case 261:
                                    str3 = "PytorchModelLoadManager.initDownload";
                                    break;
                                case 262:
                                    str3 = "RtcInitializerAppJob.onInitLogin";
                                    break;
                                case 263:
                                    str3 = "DgwPlatformizedSignalingProxyInitializerAppJob.onInitLogin";
                                    break;
                                case 264:
                                    str3 = "LogPersistenceAppJob.init";
                                    break;
                                case 265:
                                    str3 = "ScreenRecordContentObserver.onForegroundAppJob";
                                    break;
                                case 266:
                                    str3 = "ScreenRecordContentObserver.onBackgroundAppJob";
                                    break;
                                case 267:
                                    str3 = "ScreenshotContentObserver.onForegroundAppJob";
                                    break;
                                case 268:
                                    str3 = "ScreenshotContentObserver.onBackgroundAppJob";
                                    break;
                                case 269:
                                    str3 = "TempFilesCleanerJob.purgeTempFiles";
                                    break;
                                case 270:
                                    str3 = "DetectController.onBackgrounded";
                                    break;
                                case 271:
                                    str3 = "DetectController.onForegrounded";
                                    break;
                                case 272:
                                    str3 = "HookController.init_hooks";
                                    break;
                                case 273:
                                    str3 = "FBFileMonitorScheduler.init";
                                    break;
                                case 274:
                                    str3 = "FBCask.requestCleanup";
                                    break;
                                case 275:
                                    str3 = "FBAppAdHocCaskRegisters.registerAdhocPaths";
                                    break;
                                case 276:
                                    str3 = "ExternalStoragePathDebugConnection.onForeground";
                                    break;
                                case 277:
                                    str3 = "IonicFBAppConnection.onAppForeground";
                                    break;
                                case 278:
                                    str3 = "IonicFBAppConnection.onAppBackground";
                                    break;
                                case 279:
                                    str3 = "KeyStatsConditionalWorker.reportEverythingPending";
                                    break;
                                case 280:
                                    str3 = "FBAppsStorageResourceMonitor.onAppForeground";
                                    break;
                                case 281:
                                    str3 = "FBAppsStorageResourceMonitor.onAppBackground";
                                    break;
                                case 282:
                                    str3 = "FbTrashManager.onAppBackground";
                                    break;
                                case 283:
                                    str3 = "TigonStartupLogger.onInit";
                                    break;
                                case 284:
                                    str3 = "NativeFBPlatformContextHolder.onForegroundAppJob";
                                    break;
                                case 285:
                                    str3 = "NativeFBPlatformContextHolder.onBackgroundAppJob";
                                    break;
                                case 286:
                                    str3 = "FBReliableMediaMonitor.foreground";
                                    break;
                                case 287:
                                    str3 = "FBReliableMediaMonitor.foregroundImmediate";
                                    break;
                                case 288:
                                    str3 = "FBReliableMediaMonitor.background";
                                    break;
                                case 289:
                                    str3 = "FBProcessDetourAppJob.init";
                                    break;
                                case 290:
                                    str3 = "ClickIDHelper.refreshClickIds";
                                    break;
                                case 291:
                                    str3 = "ClickIDHelper.refreshEpdStatus";
                                    break;
                                case 292:
                                    str3 = "WhiteChromeActivityStack.onSimpleJobEnter";
                                    break;
                                case 293:
                                    str3 = "BgAudioPlayerService.onAppForegrounded";
                                    break;
                                case 294:
                                    str3 = "FbVpsController.onForegroundAppJob";
                                    break;
                                case 295:
                                    str3 = "FbVpsController.onBackgroundAppJob";
                                    break;
                                case 296:
                                    str3 = "FbVpsController.onLogoutComplete";
                                    break;
                                case 297:
                                    str3 = "HeroServiceInitializerAppJobForeground.init";
                                    break;
                                case 298:
                                    str3 = "HeroServiceInitializerAppJobForeground.appForegrounded";
                                    break;
                                case 299:
                                    str3 = "HeroServiceInitializerAppJobInit.onApplicationInit";
                                    break;
                                case MapboxConstants.ANIMATION_DURATION /* 300 */:
                                    str3 = "VideoAudioVolumeObserversManager.onRegisterWhenUserEnterApp";
                                    break;
                                case 301:
                                    str3 = "VideoAudioVolumeObserversManager.onUnregisterWhenUserLeaveApp";
                                    break;
                                case 302:
                                    str3 = "AutoplayIntentSignalMonitor.onForegroundAppJob";
                                    break;
                                case 303:
                                    str3 = "FbAppJobScheduledPrefetcher.prefetch";
                                    break;
                                case 304:
                                    str3 = "LanguagePackCleanJob.clean";
                                    break;
                                case 305:
                                    str3 = "UploadLongtailClassLoadsAppJob.uploadLongtailClassLoads";
                                    break;
                                case 306:
                                    str3 = "VoltronInitHandler.init";
                                    break;
                                case 307:
                                    str3 = "TagBotsLoader.onAppForegrounded";
                                    break;
                                case 308:
                                    str3 = "TagBotsLoader.onUserLoggedOut";
                                    break;
                                case 309:
                                    str3 = "MsysVoiceMessagesProgressBackgroundAppJob.deleteStaleVoiceMessageProgress";
                                    break;
                                case 310:
                                    str3 = "AdvancedSpamFilteringControlsSyncManager.fetchAndSubscribe";
                                    break;
                                case 311:
                                    str3 = "AdvancedSpamFilteringControlsSyncManager.unsubscribe";
                                    break;
                                case 312:
                                    str3 = "ZeroEasyDogfoodController.appForegrounded";
                                    break;
                                case 313:
                                    str3 = "ZeroEasyDogfoodController.onLogout";
                                    break;
                                case 314:
                                    str3 = "ZeroEasyDogfoodController.onLoginQueriesCompleteAppJob";
                                    break;
                                case 315:
                                    str3 = "ZeroEasyDogfoodController.onLoginCompleteAppJob";
                                    break;
                                case 316:
                                    str3 = "ZeroMessengerNuxManager.init";
                                    break;
                                case 317:
                                    str3 = "ZeroBalanceMessengerInit.initZeroBalanceForMessenger";
                                    break;
                                case 318:
                                    str3 = "ZeroStateChangeReporter.initImmediately";
                                    break;
                                case 319:
                                    str3 = "ZeroBalanceForegroundTrigger.onForegroundAppJob";
                                    break;
                                case 320:
                                    str3 = "ZeroBalanceForegroundTriggerV2.onForegroundAppJob";
                                    break;
                                case 321:
                                    str3 = "ZeroBalanceForegroundTriggerV2.onLoginAppJob";
                                    break;
                                case 322:
                                    str3 = "ZeroBalanceResultForPreFetchRecommendationsController.onForegroundAppJob";
                                    break;
                                case 323:
                                    str3 = "ZeroOptInPrefetchManager.onForegroundAppJob";
                                    break;
                                case 324:
                                    str3 = "FbDspCorrelationManagerImpl.onAppForeground";
                                    break;
                                case 325:
                                    str3 = "FBAppSessionForegroundTimeMarkAppJob.onForegrounded";
                                    break;
                                case 326:
                                    str3 = "FBAppSessionForegroundTimeMarkAppJob.onBackground";
                                    break;
                                case 327:
                                    str3 = "FBOrphanSignalProvider.onApplicationInit";
                                    break;
                                case 328:
                                    str3 = "FBScreenshotDetectorAppJob.onForegrounded";
                                    break;
                                case 329:
                                    str3 = "FBScreenshotDetectorAppJob.onBackgrounded";
                                    break;
                                case 330:
                                    str3 = "QuickExperimentMemoryCacheObserverManager.init";
                                    break;
                                case 331:
                                    str3 = "TouchExplorationStateChangeDetector.onForegroundAppJob";
                                    break;
                                case 332:
                                    str3 = "TouchExplorationStateChangeDetector.onBackgroundAppJob";
                                    break;
                                case 333:
                                    str3 = "DeviceBasedLoginSessionPersister.getValidLocalAuthData";
                                    break;
                                case 334:
                                    str3 = "ClientPeriodicEventReporterManager.init";
                                    break;
                                case 335:
                                    str3 = "NavigationLoggerChatHeadCoreController.foregroundedImmediate";
                                    break;
                                case 336:
                                    str3 = "NavigationLoggerChatHeadCoreController.backgroundedImmediate";
                                    break;
                                case 337:
                                    str3 = "CommunicationScheduler.onForegroundAppJob";
                                    break;
                                case 338:
                                    str3 = "CommunicationScheduler.onBackgroundAppJob";
                                    break;
                                case 339:
                                    str3 = "NetworkDataCategorizer.init";
                                    break;
                                case 340:
                                    str3 = "DeviceInfoHelper.init";
                                    break;
                                case 341:
                                    str3 = "MobileConfigSampledAccessListenerImpl.sendAllDeferredLogsAppJob";
                                    break;
                                case 342:
                                    str3 = "M4aMessageQueueDoctorInitializer.init";
                                    break;
                                case 343:
                                    str3 = "LatStatusJob.onForegroundLatStatusJob";
                                    break;
                                case 344:
                                    str3 = "FbCpuSpinScheduler.onAppInit";
                                    break;
                                case 345:
                                    str3 = "FbCpuSpinScheduler.onAppForeground";
                                    break;
                                case 346:
                                    str3 = "FbCpuSpinScheduler.onAppBackground";
                                    break;
                                case 347:
                                    str3 = "BatteryMetricsController.onAppForeground";
                                    break;
                                case 348:
                                    str3 = "BatteryMetricsController.onApplicationInit";
                                    break;
                                case 349:
                                    str3 = "BatteryMetricsReporter.onForegroundAppJob";
                                    break;
                                case 350:
                                    str3 = "BatteryMetricsReporter.onBackgroundAppJob";
                                    break;
                                case 351:
                                    str3 = "RestrictedModeLogger.onAppInitialized";
                                    break;
                                case 352:
                                    str3 = "BreakpadFlagsController.init";
                                    break;
                                case 353:
                                    str3 = "TransientNetworkTraceLateInit.onForegroundAppJob";
                                    break;
                                case 354:
                                    str3 = "TransientNetworkTraceLateInit.onBackgroundAppJob";
                                    break;
                                case 355:
                                    str3 = "ActivityStackManager.onAppForeground";
                                    break;
                                case 356:
                                    str3 = "ActivityStackManager.onAppBackground";
                                    break;
                                case 357:
                                    str3 = "ActivityStackResetter.onForegroundAppJob";
                                    break;
                                case 358:
                                    str3 = "ActivityStackResetter.onBackgroundAppJob";
                                    break;
                                case 359:
                                    str3 = "USLTaskInstrumentation.init";
                                    break;
                                case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                                    str3 = "CombinedThreadPoolAsyncInit.init";
                                    break;
                                case 361:
                                    str3 = "CombinedThreadPoolLoggerAppStateListener.onForegroundAppJob";
                                    break;
                                case 362:
                                    str3 = "CombinedThreadPoolLoggerAppStateListener.onBackgroundAppJob";
                                    break;
                                case 363:
                                    str3 = "FbDataConnectionManager.onBackgroundAppJob";
                                    break;
                                case 364:
                                    str3 = "FbDataConnectionManager.init";
                                    break;
                                case 365:
                                    str3 = "ClassLoadsRecorderJob.startWriting";
                                    break;
                                case 366:
                                    str3 = "ColdstartExperimentsController.init";
                                    break;
                                case 367:
                                    str3 = "ErrorReporter.reportPendingSoftErrors";
                                    break;
                                case 368:
                                    str3 = "MlockModule.onAppForegrounded";
                                    break;
                                case 369:
                                    str3 = "MlockModule.onAppBackgrounded";
                                    break;
                                case 370:
                                    str3 = "LyraFlagsController.init";
                                    break;
                                case 371:
                                    str3 = "UserInteractionHistory.saveLastUsedTimeAppJob";
                                    break;
                                case 372:
                                    str3 = "ConditionalWorkerJobScheduler.init";
                                    break;
                                case 373:
                                    str3 = "ConditionalWorkerManager.init";
                                    break;
                                case 374:
                                    str3 = "ConditionalWorkerManager.onForegroundAppJob";
                                    break;
                                case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                                    str3 = "ConditionalWorkerManager.onBackgroundAppJob";
                                    break;
                                case 376:
                                    str3 = "ConfigurationConditionalWorker.init";
                                    break;
                                case 377:
                                    str3 = "ConfigurationConditionalWorkerInfo.updateUserLeftApp";
                                    break;
                                case 378:
                                    str3 = "CollationChangedTracker.init";
                                    break;
                                case 379:
                                    str3 = "DeadCodeConfigSync.init";
                                    break;
                                case 380:
                                    str3 = "DelayedWorkerExecutionTimeManager.maybeCleanUpOldPrefs";
                                    break;
                                case 381:
                                    str3 = "DeviceConditionHelper.init";
                                    break;
                                case 382:
                                    str3 = "ResourceManager.onTransitionAppJob";
                                    break;
                                case 383:
                                    str3 = "ResourceMonitor.onForegroundAppJob";
                                    break;
                                case 384:
                                    str3 = "ResourceMonitor.onBackgroundAppJob";
                                    break;
                                case 385:
                                    str3 = "ZeroToggleStickyModeManager.init";
                                    break;
                                case 386:
                                    str3 = "AppStateSyncerProvider.onAppForegrounded";
                                    break;
                                case 387:
                                    str3 = "AppStateSyncerProvider.onAppForegroundedIdle";
                                    break;
                                case 388:
                                    str3 = "AppStateSyncerProvider.onAppBackgrounded";
                                    break;
                                case 389:
                                    str3 = "AppStateSyncerProvider.onNetworkConnectivityChanged";
                                    break;
                                case 390:
                                    str3 = "LacrimaReportUploader.init";
                                    break;
                                case 391:
                                    str3 = "OfflineMutationsManager.initTrigger";
                                    break;
                                case 392:
                                    str3 = "OfflineMutationsManager.onConnectivityChange";
                                    break;
                                case 393:
                                    str3 = "ProxyDetector.init";
                                    break;
                                case 394:
                                    str3 = "NetworkStateLogger.initialize";
                                    break;
                                case 395:
                                    str3 = "NetworkStateLogger.onSessionStart";
                                    break;
                                case 396:
                                    str3 = "NetworkStateLogger.onSessionEnd";
                                    break;
                                case 397:
                                    str3 = "FbKeyframesAppStateManager.onForegroundAppJob";
                                    break;
                                case 398:
                                    str3 = "FbKeyframesAppStateManager.onBackgroundAppJob";
                                    break;
                                case 399:
                                    str3 = "FbLocationStatusMonitor.init";
                                    break;
                                case 400:
                                    str3 = "FBMemoryManager.init";
                                    break;
                                case 401:
                                    str3 = "FBMemoryManagerHooks.onForegroundAppJob";
                                    break;
                                case 402:
                                    str3 = "FBMemoryManagerHooks.onBackgroundAppJob";
                                    break;
                                case 403:
                                    str3 = "M4aMemoryProgramInitializer.onAppInit";
                                    break;
                                case 404:
                                    str3 = "MemoryTimelineEnabler.startTrackingMemory";
                                    break;
                                case 405:
                                    str3 = "AggregatedReliabilityLogger.init";
                                    break;
                                case 406:
                                    str3 = "OrcaCrashLoopDrill.init";
                                    break;
                                case 407:
                                    str3 = "UserSuggestedReplyPrefetchAppJob.init";
                                    break;
                                case 408:
                                    str3 = "ConnectionStatusMonitorInitializer.init";
                                    break;
                                case 409:
                                    str3 = "PpmlInitializer.onAppForegrounded";
                                    break;
                                case 410:
                                    str3 = "PpmlInitializer.onFirstAppForegrounded";
                                    break;
                                case 411:
                                    str3 = "DatabaseDeltaLogger.logDatabaseDelta";
                                    break;
                                case 412:
                                    str3 = "DatabaseStatsLogger.init";
                                    break;
                                case 413:
                                    str3 = "MessagingFileLogger.maybeClearExpiredLogsWhenIdle";
                                    break;
                                case 414:
                                    str3 = "MsgrGrowthChatHeadsEnabledLogger.onLoginComplete";
                                    break;
                                case 415:
                                    str3 = "MsgrGrowthChatHeadsEnabledLogger.onFirstAppForegrounded";
                                    break;
                                case 416:
                                    str3 = "MessengerUserUtilsCacheInvalidator.onAppInit";
                                    break;
                                case 417:
                                    str3 = "MessengerLiveLocationInitializer.initImpl";
                                    break;
                                case 418:
                                    str3 = "MsysThreadListObserverAppStateManager.onAppForeground";
                                    break;
                                case 419:
                                    str3 = "MsysThreadListObserverAppStateManager.onAppBackground";
                                    break;
                                case 420:
                                    str3 = "MsysErrorNotificationHandlerAppJob.onEnterBackgroundTrigger";
                                    break;
                                case 421:
                                    str3 = "BusinessInboxMessagingUserFlowLogger.onLogout";
                                    break;
                                case 422:
                                    str3 = "ProfileBadgeImpressionLogger.reportBadgeImpressionOnAppForegrounded";
                                    break;
                                case 423:
                                    str3 = "BusinessInboxNotificationLoggerInitJob.initTrigger";
                                    break;
                                case 424:
                                    str3 = "CurrentAccountInboxBadgeUpdateReceiver.init";
                                    break;
                                case 425:
                                    str3 = "ReadThreadInitializer.init";
                                    break;
                                case 426:
                                    str3 = "SendFailureNotificationsCleaner.init";
                                    break;
                                case 427:
                                    str3 = "StartupRetryInitializer.init";
                                    break;
                                case 428:
                                    str3 = "AppJobHelper.init";
                                    break;
                                case 429:
                                    str3 = "MessagesSyncLogger.onEnterForeground";
                                    break;
                                case 430:
                                    str3 = "MessagesSyncLogger.onEnterBackground";
                                    break;
                                case 431:
                                    str3 = "MessagesSyncLoggedInUserFetcher.init";
                                    break;
                                case 432:
                                    str3 = "OrcaLibPhoneNumberInitializer.init";
                                    break;
                                case 433:
                                    str3 = "ExperimentUpdater.init";
                                    break;
                                case 434:
                                    str3 = "MessengerMsysBackgroundLoggerAppJob.onBackgroundAppJobTrigger";
                                    break;
                                case 435:
                                    str3 = "MessengerMsysBackgroundLoggerAppJob.onForegroundAppJobTrigger";
                                    break;
                                case 436:
                                    str3 = "BoostAppJob.initAppJob";
                                    break;
                                case 437:
                                    str3 = "ClientSubscriptionCollector.init";
                                    break;
                                case 438:
                                    str3 = "NTStateJSVM.init";
                                    break;
                                case 439:
                                    str3 = "FdidOfflineExperimentAATester.onAppBackgrounded";
                                    break;
                                case 440:
                                    str3 = "MessagesNotificationManager.init";
                                    break;
                                case 441:
                                    str3 = "MessengerLauncherBadgesControllerAppJob.initTrigger";
                                    break;
                                case 442:
                                    str3 = "MessengerPapayaBackgroundJob.onAppBackgrounded";
                                    break;
                                case 443:
                                    str3 = "MessengerPapayaBatchEngineBackgroundJob.onAppBackgrounded";
                                    break;
                                case 444:
                                    str3 = "MessengerPapayaFADoubleLoggingBackgroundJob.onAppBackgrounded";
                                    break;
                                case 445:
                                    str3 = "MessengerPapayaLightweightEngineBackgroundJob.onAppBackgrounded";
                                    break;
                                case 446:
                                    str3 = "MessengerPapayaSyntheticLoggingBackgroundJob.onAppBackgrounded";
                                    break;
                                case 447:
                                    str3 = "DcpColdStartSynchronization.init";
                                    break;
                                case 448:
                                    str3 = "StartupStateMachine.appJobClearStartupWhenUserLeavesApp";
                                    break;
                                case 449:
                                    str3 = "PlatformLoggerInit.init";
                                    break;
                                case 450:
                                    str3 = "PrivacyFlowTriggerAppJob.onNewLoggedInSession";
                                    break;
                                case 451:
                                    str3 = "PrivacyFlowTriggerAppJob.onAppForegrounded";
                                    break;
                                case 452:
                                    str3 = "PrivacyPermissionSnapshotsLoggerController.logPermissionsSnapshots";
                                    break;
                                case 453:
                                    str3 = "PushInitializer.init";
                                    break;
                                case 454:
                                    str3 = "ClientSubscriptionAutoSubscriber.init";
                                    break;
                                case 455:
                                    str3 = "IoStatsProvider.onBackgroundAppJob";
                                    break;
                                case 456:
                                    str3 = "QPLOnAppBackgroundedJob.onAppBackgrounded";
                                    break;
                                case 457:
                                    str3 = "QPLOnApplicationInit.onApplicationInit";
                                    break;
                                case 458:
                                    str3 = "QplHealthCountersLifecycleJob.onAppForegrounded";
                                    break;
                                case 459:
                                    str3 = "QplHealthCountersLifecycleJob.onAppBackgrounded";
                                    break;
                                case 460:
                                    str3 = "DynamicAnalysisConfigSync.init";
                                    break;
                                case 461:
                                    str3 = "VoltronResourcePreloader.init";
                                    break;
                                case 462:
                                    str3 = "RtcVideoExpressionInitializer.init";
                                    break;
                                case 463:
                                    str3 = "FbnsLiteInitializer.init";
                                    break;
                                case 464:
                                    str3 = "BumpUpLogEndpointMobileConfigListener.init";
                                    break;
                                case 465:
                                    str3 = "IntentLoggerMobileConfigListener.init";
                                    break;
                                case 466:
                                    str3 = "IntentSwitchOffMobileConfigDI.init";
                                    break;
                                case 467:
                                    str3 = "FBAppsAvailableSpaceMonitor.onAppForeground";
                                    break;
                                case 468:
                                    str3 = "PrewarmingJobsQueue.moveToForegroundImmediate";
                                    break;
                                case 469:
                                    str3 = "PrewarmingJobsQueue.moveToForeground";
                                    break;
                                case 470:
                                    str3 = "PrewarmingJobsQueue.moveToBackground";
                                    break;
                                case 471:
                                    str3 = "SyncInitializer.init";
                                    break;
                                case 472:
                                    str3 = "SyncInitializer.onForegroundAppJobImmediate";
                                    break;
                                case 473:
                                    str3 = "AppNetSessionIdLogger.onInit";
                                    break;
                                case 474:
                                    str3 = "FileCacheDelayedWorkerScheduler.init";
                                    break;
                                case 475:
                                    str3 = "NativeXAnalyticsLowPriorityInit.init";
                                    break;
                                case 476:
                                    str3 = "NativeXAnalyticsProvider.onForegroundAppJob";
                                    break;
                                case 477:
                                    str3 = "NativeXAnalyticsProvider.onBackgroundAppJob";
                                    break;
                                case 478:
                                    str3 = "LocalZeroTokenManagerReceiverRegistration.onForegroundAppJob";
                                    break;
                                case 479:
                                    str3 = "ZeroInterstitialEligibilityManager.onForegroundAppJob";
                                    break;
                                case 480:
                                    str3 = "ZeroInterstitialEligibilityManager.onLoginQueryCompleteAppJob";
                                    break;
                                case 481:
                                    str3 = "ZeroInterstitialEligibilityManager.onLoginQueryCompleteImmediateAppJob";
                                    break;
                                case 482:
                                    str3 = "ZeroCmsUtil.init";
                                    break;
                                case 483:
                                    str3 = "AppStateListener.onForegroundAppJob";
                                    break;
                                case 484:
                                    str3 = "AppStateListener.onBackgroundedAppJob";
                                    break;
                                case 485:
                                    str3 = "AppStateListener.onNetworkConnectivityChanged";
                                    break;
                                case 486:
                                    str3 = "AppStateListener.onUserLogin";
                                    break;
                                case 487:
                                    str3 = "AppStateListener.onUserLogout";
                                    break;
                                case 488:
                                    str3 = "ZeroSDKServiceProvider.maybeInitFullStore";
                                    break;
                                case 489:
                                    str3 = "ZeroBalancePingController.onNetworkConnectivityChanged";
                                    break;
                                case 490:
                                    str3 = "ZeroPaidPingManager.onNetworkConnectivityChanged";
                                    break;
                                case 491:
                                    str3 = "BreakpadDumpProcessJob.processDumpsOnAppStartup";
                                    break;
                                case 492:
                                    str3 = "BlackBoxAppStateAwareManager.onAppForegrounded";
                                    break;
                                case 493:
                                    str3 = "BlackBoxAppStateAwareManager.onAppBackgrounded";
                                    break;
                                case 494:
                                    str3 = "MmapBufferProcessJob.cleanupMmapBuffersOnAppStartup";
                                    break;
                                case 495:
                                    str3 = "AfterColdStartInitializer.init";
                                    break;
                                case 496:
                                    str3 = "AfterColdStartInitializer.initAfterLoginQueriesComplete";
                                    break;
                                case 497:
                                    str3 = "AfterColdStartInitializer.initAfterLogin";
                                    break;
                                case 498:
                                    str3 = "NotificationControls.init";
                                    break;
                                case 499:
                                    str3 = "IGGalleryCardForegroundedAppJob.onAppForegrounded";
                                    break;
                                case 500:
                                    str3 = "SlidingPanelEntryPointNuxAppJob.maybeShowSlidingPanelNux";
                                    break;
                                case 501:
                                    str3 = "InfiniteRetroactiveBackupsStartupJob.onFirstForegroundAppJob";
                                    break;
                                case 502:
                                    str3 = "EbPasskeyAutoLinkJob.onForeground";
                                    break;
                                case 503:
                                    str3 = "FBMMessageExpirationNUXToggleStateSync.onAppStartup";
                                    break;
                                case 504:
                                    str3 = "MessageExpirationHandler.onAppStartup";
                                    break;
                                case 505:
                                    str3 = "MessageExpirationHandler.onForegroundAppJob";
                                    break;
                                case 506:
                                    str3 = "StorageManagementAppJob.onForegroundAppJob";
                                    break;
                                case 507:
                                    str3 = "NotesAnimatedEmoji.init";
                                    break;
                                case 508:
                                    str3 = "QpClientMetadataAppJob.logClientMetadata";
                                    break;
                                case 509:
                                    str3 = "PregenerateSdpAppJob.initOnAppStartIfLoggedIn";
                                    break;
                                case 510:
                                    str3 = "PregenerateSdpAppJob.initOnLogin";
                                    break;
                                case 511:
                                    str3 = "MessengerAccountCustomDataListener.onAppInit";
                                    break;
                                default:
                                    str3 = "";
                                    break;
                            }
                            if (z2) {
                                C467123s c467123s = (C467123s) c468124c.A03.A00.get();
                                c467123s.A02.A00.get();
                                if (i3 != 284 && i3 != 285 && i3 != 302 && i3 != 392 && i3 != 361 && i3 != 362 && i3 != 397 && i3 != 398 && i3 != 476 && i3 != 477) {
                                    switch (i3) {
                                        default:
                                            switch (i3) {
                                                case 355:
                                                case 356:
                                                case 357:
                                                case 358:
                                                    break;
                                                default:
                                                    c467123s.A04.A00.get();
                                                    String strA002 = "s_fb4a_stories_editor_fb4a_stories_homebase";
                                                    if (i3 == 38) {
                                                    }
                                                    break;
                                            }
                                        case 294:
                                        case 295:
                                        case 296:
                                            break;
                                    }
                                } else {
                                    switch (i3) {
                                        case 284:
                                        case 285:
                                            str6 = "com.facebook.tigon.nativeservice.common.fb.NativeFBPlatformContextHolder";
                                            break;
                                        case 286:
                                        case 287:
                                        case 288:
                                            str6 = "com.facebook.tigon.reliablemedia.FBReliableMediaMonitor";
                                            break;
                                        case 289:
                                            str6 = "com.facebook.tools.dextr.runtime.fbdetourappjob.FBProcessDetourAppJob";
                                            break;
                                        case 290:
                                        case 291:
                                            str6 = "com.facebook.ui.browser.clickidconfig.ClickIDHelper";
                                            break;
                                        case 292:
                                            str6 = "com.facebook.ui.legacynavbar.abtest.WhiteChromeActivityStack";
                                            break;
                                        case 293:
                                            str6 = "com.facebook.video.bgaudio.BgAudioPlayerService";
                                            break;
                                        case 294:
                                        case 295:
                                        case 296:
                                            str6 = "com.facebook.video.exoserviceclient.FbVpsController";
                                            break;
                                        case 297:
                                        case 298:
                                            str6 = "com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobForeground";
                                            break;
                                        case 299:
                                            str6 = "com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobInit";
                                            break;
                                        case MapboxConstants.ANIMATION_DURATION /* 300 */:
                                        case 301:
                                            str6 = "com.facebook.video.fbgrootplayer.VideoAudioVolumeObserversManager";
                                            break;
                                        case 302:
                                            str6 = "com.facebook.video.plugins.AutoplayIntentSignalMonitor";
                                            break;
                                        case 303:
                                            str6 = "com.facebook.voltron.fbdownloader.FbAppJobScheduledPrefetcher";
                                            break;
                                        case 304:
                                            str6 = "com.facebook.voltron.fbdownloader.LanguagePackCleanJob";
                                            break;
                                        case 305:
                                            str6 = "com.facebook.voltron.longtail.uploader.UploadLongtailClassLoadsAppJob";
                                            break;
                                        case 306:
                                            str6 = "com.facebook.voltron.runtimemodule.VoltronInitHandler";
                                            break;
                                        case 307:
                                        case 308:
                                            str6 = "com.facebook.workchat.tagbots.loader.TagBotsLoader";
                                            break;
                                        case 309:
                                            str6 = "com.facebook.xapp.messaging.audio.repository.msys.MsysVoiceMessagesProgressBackgroundAppJob";
                                            break;
                                        case 310:
                                        case 311:
                                            str6 = "com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager";
                                            break;
                                        case 312:
                                        case 313:
                                        case 314:
                                        case 315:
                                            str6 = "com.facebook.zero.easydogfooding.ZeroEasyDogfoodController";
                                            break;
                                        case 316:
                                            str6 = "com.facebook.zero.messenger.semi.ZeroMessengerNuxManager";
                                            break;
                                        case 317:
                                            str6 = "com.facebook.zero.messenger.zerobalance.ZeroBalanceMessengerInit";
                                            break;
                                        case 318:
                                            str6 = "com.facebook.zero.statechange.ZeroStateChangeReporter";
                                            break;
                                        case 319:
                                            str6 = "com.facebook.zero.trigger.ZeroBalanceForegroundTrigger";
                                            break;
                                        case 320:
                                        case 321:
                                            str6 = "com.facebook.zero.triggerv2.ZeroBalanceForegroundTriggerV2";
                                            break;
                                        case 322:
                                            str6 = "com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController";
                                            break;
                                        case 323:
                                            str6 = "com.facebook.zero.zerobalance.ui.ZeroOptInPrefetchManager";
                                            break;
                                        case 324:
                                            str6 = "com.meta.analytics.dsp.correlation.fb.impl.FbDspCorrelationManagerImpl";
                                            break;
                                        case 325:
                                        case 326:
                                            str6 = "com.meta.fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob";
                                            break;
                                        case 327:
                                            str6 = "com.meta.fb.fborphansignalprovider.FBOrphanSignalProvider";
                                            break;
                                        case 328:
                                        case 329:
                                            str6 = "com.meta.fb.fborphansignalprovider.FBScreenshotDetectorAppJob";
                                            break;
                                        case 330:
                                            str6 = "com.facebook.abtest.qe.cache.QuickExperimentMemoryCacheObserverManager";
                                            break;
                                        case 331:
                                        case 332:
                                            str6 = "com.facebook.accessibility.logging.TouchExplorationStateChangeDetector";
                                            break;
                                        case 333:
                                            str6 = "com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister";
                                            break;
                                        case 334:
                                            str6 = "com.facebook.analytics.ClientPeriodicEventReporterManager";
                                            break;
                                        case 335:
                                        case 336:
                                            str6 = "com.facebook.analytics.NavigationLoggerChatHeadCoreController";
                                            break;
                                        case 337:
                                        case 338:
                                            str6 = "com.facebook.analytics.counterlogger.CommunicationScheduler";
                                            break;
                                        case 339:
                                            str6 = "com.facebook.analytics.NetworkDataCategorizer";
                                            break;
                                        case 340:
                                            str6 = "com.facebook.analytics.analyticsmodule.DeviceInfoHelper";
                                            break;
                                        case 341:
                                            str6 = "com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl";
                                            break;
                                        case 342:
                                            str6 = "com.facebook.appperf.messagequeue.apps.M4aMessageQueueDoctorInitializer";
                                            break;
                                        case 343:
                                            str6 = "com.facebook.attribution.LatStatusJob";
                                            break;
                                        case 344:
                                        case 345:
                                        case 346:
                                            str6 = "com.facebook.battery.cpuspin.di.FbCpuSpinScheduler";
                                            break;
                                        case 347:
                                        case 348:
                                            str6 = "com.facebook.battery.instrumentation.BatteryMetricsController";
                                            break;
                                        case 349:
                                        case 350:
                                            str6 = "com.facebook.battery.instrumentation.BatteryMetricsReporter";
                                            break;
                                        case 351:
                                            str6 = "com.facebook.battery.pie.RestrictedModeLogger";
                                            break;
                                        case 352:
                                            str6 = "com.facebook.breakpad.BreakpadFlagsController";
                                            break;
                                        case 353:
                                        case 354:
                                            str6 = "com.facebook.cloudseeder.TransientNetworkTraceLateInit";
                                            break;
                                        case 355:
                                        case 356:
                                            str6 = "com.facebook.common.activitycleaner.ActivityStackManager";
                                            break;
                                        case 357:
                                        case 358:
                                            str6 = "com.facebook.common.activitycleaner.ActivityStackResetter";
                                            break;
                                        case 359:
                                            str6 = "com.facebook.common.appchoreographer.USLTaskInstrumentation";
                                            break;
                                        case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                                            str6 = "com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolAsyncInit";
                                            break;
                                        case 361:
                                        case 362:
                                            str6 = "com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolLoggerAppStateListener";
                                            break;
                                        case 363:
                                        case 364:
                                            str6 = "com.facebook.common.connectionstatus.FbDataConnectionManager";
                                            break;
                                        case 365:
                                            str6 = "com.facebook.common.dextricksdi.ClassLoadsRecorderJob";
                                            break;
                                        case 366:
                                            str6 = "com.facebook.common.dextricksdi.ColdstartExperimentsController";
                                            break;
                                        case 367:
                                            str6 = "com.facebook.common.dextricksdi.ErrorReporter";
                                            break;
                                        case 368:
                                        case 369:
                                            str6 = "com.facebook.common.dextricksdi.MlockModule";
                                            break;
                                        case 370:
                                            str6 = "com.facebook.common.lyradi.LyraFlagsController";
                                            break;
                                        case 371:
                                            str6 = "com.facebook.common.userinteraction.UserInteractionHistory";
                                            break;
                                        case 372:
                                            str6 = "com.facebook.conditionalworker.ConditionalWorkerJobScheduler";
                                            break;
                                        case 373:
                                        case 374:
                                        case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                                            str6 = "com.facebook.conditionalworker.ConditionalWorkerManager";
                                            break;
                                        case 376:
                                            str6 = "com.facebook.config.background.impl.ConfigurationConditionalWorker";
                                            break;
                                        case 377:
                                            str6 = "com.facebook.config.background.impl.ConfigurationConditionalWorkerInfo";
                                            break;
                                        case 378:
                                            str6 = "com.facebook.contacts.properties.CollationChangedTracker";
                                            break;
                                        case 379:
                                            str6 = "com.facebook.deadcode.DeadCodeConfigSync";
                                            break;
                                        case 380:
                                            str6 = "com.facebook.delayedworker.DelayedWorkerExecutionTimeManager";
                                            break;
                                        case 381:
                                            str6 = "com.facebook.device.DeviceConditionHelper";
                                            break;
                                        case 382:
                                            str6 = "com.facebook.device.resourcemonitor.ResourceManager";
                                            break;
                                        case 383:
                                        case 384:
                                            str6 = "com.facebook.device.resourcemonitor.ResourceMonitor";
                                            break;
                                        case 385:
                                            str6 = "com.facebook.dialtone.ZeroToggleStickyModeManager";
                                            break;
                                        case 390:
                                            str6 = "com.facebook.errorreporting.lacrima.sender.resumable.uploader.LacrimaReportUploader";
                                            break;
                                        case 391:
                                        case 392:
                                            str6 = "com.facebook.graphql.executor.OfflineMutationsManager";
                                            break;
                                        case 393:
                                            str6 = "com.facebook.http.config.proxies.ProxyDetector";
                                            break;
                                        case 394:
                                        case 395:
                                        case 396:
                                            str6 = "com.facebook.http.networkstatelogger.NetworkStateLogger";
                                            break;
                                        case 397:
                                        case 398:
                                            str6 = "com.facebook.keyframes.fb.FbKeyframesAppStateManager";
                                            break;
                                        case 399:
                                            str6 = "com.facebook.location.providers.FbLocationStatusMonitor";
                                            break;
                                        case 400:
                                            str6 = "com.facebook.memory.fbmemorymanager.FBMemoryManager";
                                            break;
                                        case 401:
                                        case 402:
                                            str6 = "com.facebook.memory.fbmemorymanager.FBMemoryManagerHooks";
                                            break;
                                        case 403:
                                            str6 = "com.facebook.memory.surfacemetrics.enabler.m4a.M4aMemoryProgramInitializer";
                                            break;
                                        case 404:
                                            str6 = "com.facebook.memorytimeline.di.enabler.MemoryTimelineEnabler";
                                            break;
                                        case 405:
                                            str6 = "com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger";
                                            break;
                                        case 406:
                                            str6 = "com.facebook.messaging.app.init.OrcaCrashLoopDrill";
                                            break;
                                        case 407:
                                            str6 = "com.facebook.messaging.business.plugins.suggestedreply.control.UserSuggestedReplyPrefetchAppJob";
                                            break;
                                        case 408:
                                            str6 = "com.facebook.messaging.connectivity.ConnectionStatusMonitorInitializer";
                                            break;
                                        case 409:
                                        case 410:
                                            str6 = "com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer";
                                            break;
                                        case 411:
                                            str6 = "com.facebook.messaging.database.analytics.DatabaseDeltaLogger";
                                            break;
                                        case 412:
                                            str6 = "com.facebook.messaging.database.analytics.DatabaseStatsLogger";
                                            break;
                                        case 413:
                                            str6 = "com.facebook.messaging.filelogger.MessagingFileLogger";
                                            break;
                                        case 414:
                                        case 415:
                                            str6 = "com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger";
                                            break;
                                        case 416:
                                            str6 = "com.facebook.messaging.ipc.MessengerUserUtilsCacheInvalidator";
                                            break;
                                        case 417:
                                            str6 = "com.facebook.messaging.livelocation.bindings.MessengerLiveLocationInitializer";
                                            break;
                                        case 418:
                                        case 419:
                                            str6 = "com.facebook.messaging.msys.core.MsysThreadListObserverAppStateManager";
                                            break;
                                        case 420:
                                            str6 = "com.facebook.messaging.msys.errornotifications.MsysErrorNotificationHandlerAppJob";
                                            break;
                                        case 421:
                                            str6 = "com.facebook.messaging.nativepagereply.analytics.BusinessInboxMessagingUserFlowLogger";
                                            break;
                                        case 422:
                                            str6 = "com.facebook.messaging.nativepagereply.badgeupdate.logging.ProfileBadgeImpressionLogger";
                                            break;
                                        case 423:
                                            str6 = "com.facebook.messaging.nativepagereply.notification.logging.BusinessInboxNotificationLoggerInitJob";
                                            break;
                                        case 424:
                                            str6 = "com.facebook.messaging.nativepagereply.shortcuts.updatereciever.CurrentAccountInboxBadgeUpdateReceiver";
                                            break;
                                        case 425:
                                            str6 = "com.facebook.messaging.read.ReadThreadInitializer";
                                            break;
                                        case 426:
                                            str6 = "com.facebook.messaging.send.client.SendFailureNotificationsCleaner";
                                            break;
                                        case 427:
                                            str6 = "com.facebook.messaging.send.client.StartupRetryInitializer";
                                            break;
                                        case 428:
                                            str6 = "com.facebook.messaging.stella.contacts.StellaContactBroadcastReceiver.AppJobHelper";
                                            break;
                                        case 429:
                                        case 430:
                                            str6 = "com.facebook.messaging.sync.MessagesSyncLogger";
                                            break;
                                        case 431:
                                            str6 = "com.facebook.messaging.sync.connection.MessagesSyncLoggedInUserFetcher";
                                            break;
                                        case 432:
                                            str6 = "com.facebook.messenger.app.OrcaLibPhoneNumberInitializer";
                                            break;
                                        case 433:
                                            str6 = "com.facebook.messenger.warmup.EarliestPossibleColdStartClassPreloadStarterOrca.ExperimentUpdater";
                                            break;
                                        case 434:
                                        case 435:
                                            str6 = "com.facebook.messenger.msys.logging.MessengerMsysBackgroundLoggerAppJob";
                                            break;
                                        case 436:
                                            str6 = "com.facebook.mobileboost.apps.extra.BoostAppJob";
                                            break;
                                        case 437:
                                            str6 = "com.facebook.multiusermqtt.utils.ClientSubscriptionCollector";
                                            break;
                                        case 438:
                                            str6 = "com.facebook.nativetemplates.fb.state.NTStateJSVM";
                                            break;
                                        case 439:
                                            str6 = "com.facebook.offlineexperimentbase.fdid.fb.FdidOfflineExperimentAATester";
                                            break;
                                        case 440:
                                            str6 = "com.facebook.orca.notify.MessagesNotificationManager";
                                            break;
                                        case 441:
                                            str6 = "com.facebook.orca.notify.MessengerLauncherBadgesControllerAppJob";
                                            break;
                                        case 442:
                                            str6 = "com.facebook.papaya.fb.messenger.MessengerPapayaBackgroundJob";
                                            break;
                                        case 443:
                                            str6 = "com.facebook.papaya.fb.messenger.MessengerPapayaBatchEngineBackgroundJob";
                                            break;
                                        case 444:
                                            str6 = "com.facebook.papaya.fb.messenger.MessengerPapayaFADoubleLoggingBackgroundJob";
                                            break;
                                        case 445:
                                            str6 = "com.facebook.papaya.fb.messenger.MessengerPapayaLightweightEngineBackgroundJob";
                                            break;
                                        case 446:
                                            str6 = "com.facebook.papaya.fb.messenger.MessengerPapayaSyntheticLoggingBackgroundJob";
                                            break;
                                        case 447:
                                            str6 = "com.facebook.payments.dcp.DcpColdStartSynchronization";
                                            break;
                                        case 448:
                                            str6 = "com.facebook.perf.startupstatemachine.StartupStateMachine";
                                            break;
                                        case 449:
                                            str6 = "com.facebook.platformlogger.PlatformLoggerInit";
                                            break;
                                        case 450:
                                        case 451:
                                            str6 = "com.facebook.privacyflowtrigger.PrivacyFlowTriggerAppJob";
                                            break;
                                        case 452:
                                            str6 = "com.facebook.privacypermissionsnapshots.fb.PrivacyPermissionSnapshotsLoggerController";
                                            break;
                                        case 453:
                                            str6 = "com.facebook.push.init.PushInitializer";
                                            break;
                                        case 454:
                                            str6 = "com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber";
                                            break;
                                        case 455:
                                            str6 = "com.facebook.quicklog.dataproviders.IoStatsProvider";
                                            break;
                                        case 456:
                                            str6 = "com.facebook.quicklog.module.QPLOnAppBackgroundedJob";
                                            break;
                                        case 457:
                                            str6 = "com.facebook.quicklog.module.QPLOnApplicationInit";
                                            break;
                                        case 458:
                                        case 459:
                                            str6 = "com.facebook.quicklog.module.QplHealthCountersLifecycleJob";
                                            break;
                                        case 460:
                                            str6 = "com.facebook.redex.dynamicanalysis.support.DynamicAnalysisConfigSync";
                                            break;
                                        case 461:
                                            str6 = "com.facebook.resources.impl.loading.downloader.voltron.VoltronResourcePreloader";
                                            break;
                                        case 462:
                                            str6 = "com.facebook.rtc.expression.RtcVideoExpressionInitializer";
                                            break;
                                        case 463:
                                            str6 = "com.facebook.rti.orca.FbnsLiteInitializer";
                                            break;
                                        case 464:
                                            str6 = "com.facebook.secure.intentlogger.BumpUpLogEndpointMobileConfigListener";
                                            break;
                                        case 465:
                                            str6 = "com.facebook.secure.intentlogger.IntentLoggerMobileConfigListener";
                                            break;
                                        case 466:
                                            str6 = "com.facebook.secure.intentswitchoff.IntentSwitchOffMobileConfigDI";
                                            break;
                                        case 467:
                                            str6 = "com.facebook.storage.bigfoot.apps.fbapps.FBAppsAvailableSpaceMonitor";
                                            break;
                                        case 468:
                                        case 469:
                                        case 470:
                                            str6 = "com.facebook.surfaces.fb.PrewarmingJobsQueue";
                                            break;
                                        case 471:
                                        case 472:
                                            str6 = "com.facebook.sync.SyncInitializer";
                                            break;
                                        case 473:
                                            str6 = "com.facebook.tigon.analyticslog.AppNetSessionIdLogger";
                                            break;
                                        case 474:
                                            str6 = "com.facebook.ui.media.cache.FileCacheDelayedWorkerScheduler";
                                            break;
                                        case 475:
                                            str6 = "com.facebook.xanalytics.provider.NativeXAnalyticsLowPriorityInit";
                                            break;
                                        case 476:
                                        case 477:
                                            str6 = "com.facebook.xanalytics.provider.NativeXAnalyticsProvider";
                                            break;
                                    }
                                    if (AbstractC96434fP.A00.contains(str6)) {
                                        c467123s.A04.A00.get();
                                        String strA0022 = "s_fb4a_stories_editor_fb4a_stories_homebase";
                                        if (i3 == 38) {
                                            String str7 = "fb4a_stories_editor";
                                            if (i3 != 80 && i3 != 248) {
                                                if (i3 != 61 && i3 != 62) {
                                                    strA0022 = AnonymousClass000.A00(302);
                                                    if (i3 != 499 && i3 != 500) {
                                                        switch (i3) {
                                                            case 28:
                                                                break;
                                                            case 29:
                                                            case 30:
                                                            case 31:
                                                            case 32:
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                                            case 34:
                                                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                                            case 36:
                                                                break;
                                                            default:
                                                                switch (i3) {
                                                                    case 228:
                                                                    case 229:
                                                                    case 230:
                                                                    case 231:
                                                                        break;
                                                                    default:
                                                                        strA0022 = "";
                                                                        str7 = strA0022;
                                                                        break;
                                                                }
                                                        }
                                                    }
                                                } else {
                                                    str7 = strA0022;
                                                }
                                            }
                                            if (str7.length() <= 0 || C02A.A03.A00().A07(str7)) {
                                                long jNow2 = ((C0Js) c0m4.get()).now();
                                                int i4 = (int) (jNow2 - ((AbstractC63322tj) c468124c).A01);
                                                C0M4 c0m43 = c468124c.A01.A00;
                                                AnonymousClass242 anonymousClass2422 = (AnonymousClass242) c0m43.get();
                                                String str8 = ((AbstractC63322tj) c468124c).A04;
                                                C1NF c1nf = (C1NF) ((InterfaceC12540aG) anonymousClass2422.A02.A00.get());
                                                C1OD c1od = C1OD.A02;
                                                C62112rg c62112rgA002 = C1NF.A00(c1nf, c1od, "appjobs_android_job_started");
                                                if (c62112rgA002.isSampled()) {
                                                    c62112rgA002.A7f("trigger_name", str8);
                                                    c62112rgA002.A7f("job_name", str3);
                                                    c62112rgA002.A69("wait_time", Integer.valueOf(i4));
                                                    c62112rgA002.A69("is_needed_time", Integer.valueOf(iNow));
                                                    c62112rgA002.Beo();
                                                }
                                                C02M.A07("AppJob#%s", str3, -1734126966);
                                                try {
                                                    ((C3CL) c0m42.get()).A0j(i3);
                                                    C02M.A00(571514479);
                                                    AnonymousClass242 anonymousClass2423 = (AnonymousClass242) c0m43.get();
                                                    int iNow2 = (int) (((C0Js) c0m4.get()).now() - jNow2);
                                                    c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) anonymousClass2423.A02.A00.get()), c1od, "appjobs_android_job_finished");
                                                    if (c62112rgA00.isSampled()) {
                                                        c62112rgA00.A7f("trigger_name", str8);
                                                        c62112rgA00.A7f("job_name", str3);
                                                        c62112rgA00.A69("wait_time", Integer.valueOf(i4));
                                                        numValueOf = Integer.valueOf(iNow2);
                                                        strA00 = AbstractC93724aA.A00(1135);
                                                        c62112rgA00.A69(strA00, numValueOf);
                                                        c62112rgA00.Beo();
                                                    }
                                                } catch (Throwable th) {
                                                    C02M.A00(347662885);
                                                    c0m43.get();
                                                    ((C0Js) c0m4.get()).now();
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                AnonymousClass242 anonymousClass2424 = (AnonymousClass242) c468124c.A01.A00.get();
                                String str9 = ((AbstractC63322tj) c468124c).A04;
                                c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) anonymousClass2424.A02.A00.get()), C1OD.A02, "appjobs_android_job_skipped");
                                if (c62112rgA00.isSampled()) {
                                    c62112rgA00.A7f("trigger_name", str9);
                                    c62112rgA00.A7f("job_name", str3);
                                    numValueOf = Integer.valueOf(iNow);
                                    strA00 = "is_needed_time";
                                    c62112rgA00.A69(strA00, numValueOf);
                                    c62112rgA00.Beo();
                                }
                            }
                        } finally {
                            ((AbstractC63322tj) c468124c).A02.A02(((AbstractC63322tj) c468124c).A04, i3);
                        }
                    }
                };
                c468724i.A01 = abstractC63322tj2.A03;
                c468724i.A02 = Integer.valueOf(i2);
                switch (i2) {
                    case 1:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0b;
                        anonymousClass244Arr[1] = AnonymousClass244.A05;
                        anonymousClass244 = AnonymousClass244.A0R;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                            AnonymousClass244 anonymousClass2445 = AnonymousClass244.A0B;
                            if (AbstractC061004r.A0I(anonymousClass2445, anonymousClass244Arr)) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                int length2 = anonymousClass244Arr.length;
                                int i2 = 0;
                                do {
                                    AnonymousClass244 anonymousClass2446 = anonymousClass244Arr[i2];
                                    if (anonymousClass2446 != anonymousClass2445) {
                                        arrayListA0t.add(anonymousClass2446);
                                    }
                                    i2++;
                                } while (i2 < length2);
                                anonymousClass244Arr = (AnonymousClass244[]) arrayListA0t.toArray(new AnonymousClass244[0]);
                                break;
                            }
                        }
                        break;
                    case 2:
                    case 3:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 16:
                    case 17:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 31:
                    case 32:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    case 34:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    case 36:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    case 51:
                    case 52:
                    case 53:
                    case 55:
                    case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    case 70:
                    case 71:
                    case 72:
                    case 73:
                    case 74:
                    case 76:
                    case 77:
                    case 83:
                    case 87:
                    case 89:
                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                    case 94:
                    case 95:
                    case 96:
                    case 97:
                    case 103:
                    case 106:
                    case 109:
                    case 110:
                    case 111:
                    case 117:
                    case 130:
                    case 133:
                    case 139:
                    case 143:
                    case 146:
                    case 148:
                    case 149:
                    case 153:
                    case 156:
                    case 160:
                    case 164:
                    case 167:
                    case 170:
                    case 175:
                    case 179:
                    case 180:
                    case 181:
                    case 190:
                    case 191:
                    case 192:
                    case 194:
                    case 195:
                    case 196:
                    case 198:
                    case 205:
                    case 212:
                    case 215:
                    case 218:
                    case 227:
                    case 228:
                    case 229:
                    case 230:
                    case 232:
                    case 237:
                    case 238:
                    case 241:
                    case 242:
                    case 243:
                    case 244:
                    case 245:
                    case 247:
                    case 248:
                    case 249:
                    case 250:
                    case 255:
                    case 256:
                    case 257:
                    case 259:
                    case 267:
                    case 268:
                    case 273:
                    case 274:
                    case 276:
                    case 277:
                    case 278:
                    case 280:
                    case 281:
                    case 282:
                    case 283:
                    case 284:
                    case 285:
                    case 286:
                    case 287:
                    case 288:
                    case 289:
                    case 292:
                    case 294:
                    case 295:
                    case 296:
                    case 297:
                    case 299:
                    case MapboxConstants.ANIMATION_DURATION /* 300 */:
                    case 301:
                    case 302:
                    case 303:
                    case 311:
                    case 312:
                    case 313:
                    case 316:
                    case 323:
                    case 324:
                    case 327:
                    case 329:
                    case 330:
                    case 331:
                    case 332:
                    case 334:
                    case 335:
                    case 336:
                    case 337:
                    case 338:
                    case 339:
                    case 341:
                    case 344:
                    case 345:
                    case 346:
                    case 351:
                    case 354:
                    case 355:
                    case 356:
                    case 357:
                    case 358:
                    case 359:
                    case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                    case 361:
                    case 362:
                    case 363:
                    case 364:
                    case 368:
                    case 369:
                    case 371:
                    case 372:
                    case 373:
                    case 374:
                    case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                    case 376:
                    case 377:
                    case 381:
                    case 382:
                    case 383:
                    case 384:
                    case 385:
                    case 392:
                    case 393:
                    case 394:
                    case 395:
                    case 396:
                    case 397:
                    case 398:
                    case 399:
                    case 401:
                    case 402:
                    case 403:
                    case 404:
                    case 405:
                    case 408:
                    case 413:
                    case 414:
                    case 415:
                    case 416:
                    case 417:
                    case 418:
                    case 419:
                    case 423:
                    case 424:
                    case 425:
                    case 429:
                    case 430:
                    case 432:
                    case 434:
                    case 435:
                    case 436:
                    case 437:
                    case 438:
                    case 441:
                    case 448:
                    case 449:
                    case 452:
                    case 453:
                    case 454:
                    case 455:
                    case 456:
                    case 458:
                    case 459:
                    case 460:
                    case 462:
                    case 463:
                    case 464:
                    case 465:
                    case 466:
                    case 468:
                    case 469:
                    case 470:
                    case 471:
                    case 472:
                    case 473:
                    case 474:
                    case 476:
                    case 477:
                    case 478:
                    case 479:
                    case 480:
                    case 481:
                    case 482:
                    case 483:
                    case 484:
                    case 485:
                    case 486:
                    case 487:
                    case 488:
                    case 491:
                    case 492:
                    case 493:
                    case 494:
                    case 498:
                    default:
                        anonymousClass244Arr = new AnonymousClass244[0];
                        break;
                    case 4:
                    case 5:
                    case 211:
                    case 342:
                    case 367:
                    case 390:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A05;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 7:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A03;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 8:
                        anonymousClass244Arr = new AnonymousClass244[4];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = AnonymousClass244.A0Y;
                        anonymousClass244Arr[2] = AnonymousClass244.A08;
                        anonymousClass2444 = AnonymousClass244.A0E;
                        anonymousClass244Arr[3] = anonymousClass2444;
                        if (!z) {
                        }
                        break;
                    case 14:
                    case 29:
                    case 30:
                    case 162:
                    case 186:
                    case 187:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A08;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 15:
                    case 406:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass2442 = AnonymousClass244.A05;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 18:
                    case 85:
                    case 177:
                    case 210:
                    case 234:
                    case 235:
                    case 236:
                    case 333:
                    case 340:
                    case 380:
                    case 426:
                    case 431:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0b;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 19:
                    case 28:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    case 49:
                    case 59:
                    case 60:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                    case 69:
                    case 78:
                    case 79:
                    case 88:
                    case 98:
                    case 99:
                    case 100:
                    case 112:
                    case 113:
                    case 114:
                    case 115:
                    case 116:
                    case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                    case 121:
                    case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                    case 140:
                    case 144:
                    case 145:
                    case 147:
                    case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                    case 152:
                    case 155:
                    case 161:
                    case 166:
                    case 168:
                    case 172:
                    case 174:
                    case 176:
                    case 178:
                    case 182:
                    case 183:
                    case 188:
                    case 193:
                    case 201:
                    case 202:
                    case 203:
                    case 204:
                    case 206:
                    case 207:
                    case 221:
                    case 222:
                    case 225:
                    case 226:
                    case 231:
                    case 239:
                    case 240:
                    case 246:
                    case 253:
                    case 254:
                    case 258:
                    case 262:
                    case 263:
                    case 265:
                    case 269:
                    case 270:
                    case 271:
                    case 290:
                    case 291:
                    case 293:
                    case 298:
                    case 309:
                    case 310:
                    case 314:
                    case 315:
                    case 317:
                    case 319:
                    case 320:
                    case 321:
                    case 322:
                    case 325:
                    case 326:
                    case 328:
                    case 343:
                    case 353:
                    case 409:
                    case 410:
                    case 422:
                    case 428:
                    case 443:
                    case 444:
                    case 445:
                    case 446:
                    case 489:
                    case 490:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0S;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 26:
                    case 57:
                    case 197:
                    case 199:
                    case 208:
                    case 209:
                    case 219:
                    case 220:
                    case 266:
                    case 305:
                    case 386:
                    case 388:
                    case 389:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0R;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 27:
                    case 214:
                    case 366:
                    case 370:
                    case 433:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass2442 = AnonymousClass244.A07;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    case 75:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A08;
                        anonymousClass2442 = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    case 101:
                    case 107:
                    case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                    case 135:
                    case 138:
                    case 158:
                    case 159:
                    case 279:
                    case 306:
                    case 365:
                    case 379:
                    case 400:
                    case 412:
                    case 420:
                    case 440:
                    case 496:
                    case 497:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0X;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        anonymousClass244Arr = new AnonymousClass244[4];
                        anonymousClass244Arr[0] = AnonymousClass244.A08;
                        anonymousClass244Arr[1] = AnonymousClass244.A0E;
                        anonymousClass244Arr[2] = AnonymousClass244.A0S;
                        anonymousClass2444 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[3] = anonymousClass2444;
                        if (!z) {
                        }
                        break;
                    case 54:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass2442 = AnonymousClass244.A0E;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 58:
                    case 163:
                    case 173:
                    case 461:
                    case 475:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 61:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass2442 = AnonymousClass244.A04;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 62:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A08;
                        anonymousClass2442 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 80:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0Y;
                        anonymousClass244Arr[1] = AnonymousClass244.A0b;
                        anonymousClass244 = AnonymousClass244.A03;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 81:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = AnonymousClass244.A0X;
                        anonymousClass244 = AnonymousClass244.A0b;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 82:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0P;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 84:
                        anonymousClass244Arr = new AnonymousClass244[4];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass244Arr[1] = AnonymousClass244.A0S;
                        anonymousClass244Arr[2] = AnonymousClass244.A0b;
                        anonymousClass2444 = AnonymousClass244.A05;
                        anonymousClass244Arr[3] = anonymousClass2444;
                        if (!z) {
                        }
                        break;
                    case 86:
                    case 134:
                    case 200:
                    case 223:
                    case 224:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass2442 = AnonymousClass244.A0X;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 91:
                    case 157:
                    case 217:
                    case 427:
                    case 442:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass2442 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 92:
                    case 93:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0H;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 102:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0b;
                        anonymousClass2442 = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                    case 261:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0E;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 105:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A08;
                        anonymousClass244Arr[1] = AnonymousClass244.A0E;
                        anonymousClass244 = AnonymousClass244.A0b;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 118:
                    case 122:
                    case 171:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass2442 = AnonymousClass244.A0b;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 119:
                    case 124:
                    case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                    case 126:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = AnonymousClass244.A0b;
                        anonymousClass244 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 123:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = AnonymousClass244.A0Y;
                        anonymousClass244 = AnonymousClass244.A0b;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 128:
                    case 129:
                    case 131:
                    case 132:
                    case 137:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0b;
                        anonymousClass244Arr[1] = AnonymousClass244.A0S;
                        anonymousClass244 = AnonymousClass244.A08;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 136:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0O;
                        anonymousClass2442 = AnonymousClass244.A0X;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 141:
                    case 142:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = AnonymousClass244.A0X;
                        anonymousClass244 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 151:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A08;
                        anonymousClass2442 = AnonymousClass244.A0b;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 154:
                    case 189:
                    case 264:
                    case 378:
                    case 411:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass2442 = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 165:
                    case 407:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A08;
                        anonymousClass2442 = AnonymousClass244.A0E;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 169:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass244Arr[1] = AnonymousClass244.A08;
                        anonymousClass244 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 184:
                    case 185:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0T;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 213:
                    case 260:
                    case 447:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass2442 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 216:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0B;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 233:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0I;
                        anonymousClass2442 = AnonymousClass244.A04;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 251:
                    case 252:
                    case 450:
                    case 451:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0H;
                        anonymousClass244Arr[1] = AnonymousClass244.A08;
                        anonymousClass244 = AnonymousClass244.A0S;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 272:
                    case 457:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0I;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 275:
                    case 304:
                    case 421:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A04;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 307:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0Y;
                        anonymousClass244Arr[1] = AnonymousClass244.A08;
                        anonymousClass244 = AnonymousClass244.A0S;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 308:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A04;
                        anonymousClass2442 = AnonymousClass244.A0T;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 318:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0R;
                        anonymousClass2442 = AnonymousClass244.A0b;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 347:
                    case 348:
                    case 349:
                    case 350:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0C;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 352:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A05;
                        anonymousClass2442 = AnonymousClass244.A0X;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 387:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0R;
                        anonymousClass2442 = AnonymousClass244.A0Y;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 391:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0X;
                        anonymousClass2442 = AnonymousClass244.A08;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 439:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A07;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 467:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0H;
                        anonymousClass244Arr[1] = AnonymousClass244.A0b;
                        anonymousClass244 = AnonymousClass244.A0R;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 495:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0Y;
                        anonymousClass2442 = AnonymousClass244.A0X;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                    case 499:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A08;
                        anonymousClass244Arr[1] = AnonymousClass244.A0S;
                        anonymousClass244 = AnonymousClass244.A0G;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 500:
                    case 508:
                    case 510:
                    case 511:
                        anonymousClass244Arr = new AnonymousClass244[1];
                        anonymousClass2443 = AnonymousClass244.A0G;
                        anonymousClass244Arr[0] = anonymousClass2443;
                        if (!z) {
                        }
                        break;
                    case 501:
                    case 503:
                    case 504:
                    case 505:
                    case 506:
                        anonymousClass244Arr = new AnonymousClass244[3];
                        anonymousClass244Arr[0] = AnonymousClass244.A0b;
                        anonymousClass244Arr[1] = AnonymousClass244.A0S;
                        anonymousClass244 = AnonymousClass244.A0G;
                        anonymousClass244Arr[2] = anonymousClass244;
                        if (!z) {
                        }
                        break;
                    case 502:
                        anonymousClass244Arr = new AnonymousClass244[]{AnonymousClass244.A08, AnonymousClass244.A0S, AnonymousClass244.A0Y, AnonymousClass244.A0b, AnonymousClass244.A0G};
                        if (!z) {
                        }
                        break;
                    case 507:
                    case 509:
                        anonymousClass244Arr = new AnonymousClass244[2];
                        anonymousClass244Arr[0] = AnonymousClass244.A0S;
                        anonymousClass2442 = AnonymousClass244.A0G;
                        anonymousClass244Arr[1] = anonymousClass2442;
                        if (!z) {
                        }
                        break;
                }
                c468724i.A01((AnonymousClass244[]) Arrays.copyOf(anonymousClass244Arr, anonymousClass244Arr.length));
                AnonymousClass244[] anonymousClass244Arr2 = (AnonymousClass244[]) A05.get(str2);
                if (anonymousClass244Arr2 == null) {
                    anonymousClass244Arr2 = new AnonymousClass244[0];
                }
                c468724i.A01((AnonymousClass244[]) Arrays.copyOf(anonymousClass244Arr2, anonymousClass244Arr2.length));
                c468724i.A07 = !z;
                c468724i.A00 = c468524g;
                arrayList.add(c468724i.A00());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C469424q) next).A06.contains(AnonymousClass244.A0C)) {
                    arrayList2.add(next);
                } else {
                    arrayList3.add(next);
                }
            }
            InterfaceC89564Ft interfaceC89564Ft = this.A03;
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayList3, arrayList2);
            C467223t c467223t = (C467223t) interfaceC89564Ft;
            if (arrayListA0e.isEmpty()) {
                return;
            }
            arrayListA0e.size();
            Iterator it2 = arrayListA0e.iterator();
            boolean z2 = false;
            boolean z3 = false;
            while (it2.hasNext()) {
                C469424q c469424q = (C469424q) it2.next();
                EnumSet enumSet = c469424q.A06;
                if (enumSet == null || !enumSet.contains(AnonymousClass244.A0B)) {
                    z3 = true;
                } else {
                    z2 = true;
                }
                C467223t.A00(c467223t, c469424q, false);
            }
            if (z2) {
                c467223t.A02.A01();
            }
            if (z3) {
                c467223t.A01.A01();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(C467924a c467924a, String str, int i, long j) {
        int[] iArr;
        int i2;
        boolean zIsEmpty;
        C24750yX.A0G(c467924a, 0);
        if (i != 0) {
            ReqContext reqContextA04 = C03H.A04(str, ReqContextTypeResolver.sProvider == null ? 0 : 4);
            reqContextA04.close();
            AbstractC272018e.A05(67027);
            C468124c c468124c = new C468124c(this, reqContextA04, str, j);
            boolean z = this.A01;
            ((AbstractC63322tj) c468124c).A00 = z;
            int iHashCode = str.hashCode();
            if (!z) {
                switch (iHashCode) {
                    case -1548185592:
                        if (str.equals("login_queries_complete")) {
                            iArr = new int[]{50, StringTreeSet.OFFSET_BASE_ENCODING, 142, 165, 172, 252, 314, 407, 480, 496};
                            break;
                        }
                        break;
                    case -1466853626:
                        if (str.equals("action_network_connectivity_changed")) {
                            iArr = new int[]{389, 392};
                            break;
                        }
                        break;
                    case -1210009265:
                        if (str.equals("login_complete")) {
                            iArr = new int[]{30, 35, 37, 38, 65, 66, 67, 68, 74, 81, 83, 86, 98, 105, 129, 132, 137, 144, MapboxConstants.ANIMATION_DURATION_SHORT, 151, 164, 168, 171, 177, 178, 182, 203, 207, 222, 223, 224, 231, 240, 244, 251, 252, 258, 262, 263, 290, 291, 307, 315, 340, 343, 414, 423, 450, 497, 510};
                            break;
                        }
                        break;
                    case -1007622066:
                        if (str.equals("logout_complete")) {
                            iArr = new int[]{185, 205, 245, 296, 308, 421};
                            break;
                        }
                        break;
                    case -240517244:
                        if (str.equals("native_newsfeed_exit")) {
                            iArr = new int[1];
                            i2 = 365;
                            iArr[0] = i2;
                            break;
                        }
                        iArr = new int[0];
                        break;
                    case 453279:
                        if (str.equals("application_init")) {
                            iArr = new int[]{1, 2, 3, 5, 9, 10, 12, 15, 18, 20, 21, 23, 25, 26, 27, 31, 36, 248, 50, 57, 63, 76, 80, 84, 85, 89, 97, 101, 102, 117, StringTreeSet.OFFSET_BASE_ENCODING, 139, 143, 148, 149, 165, 172, 173, 176, 182, 192, 199, 200, 201, 211, 212, 214, 215, 218, 228, 231, 232, 234, 235, 236, 247, 261, 262, 263, 272, 283, 289, 299, 304, 327, 334, 340, 341, 342, 344, 348, 351, 352, 359, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH, 364, 366, 370, 372, 373, 376, 380, 381, 391, 394, 399, 400, 403, 404, 406, 408, 416, 417, 423, 424, 425, 427, 428, 431, 433, 436, 437, 441, 144, 453, 454, 457, 463, 464, 465, 466, 471, 473, 488, 491, 494, 495, 500, 509, 511};
                            break;
                        }
                        break;
                    case 130218923:
                        if (str.equals("app_backgrounded")) {
                            iArr = new int[]{7, 11, 13, 17, 28, 32, 39, 41, 45, 47, 48, 53, 56, 58, 60, 64, 69, 73, 79, 87, 91, 94, 96, 99, MinidumpReader.MODULE_FULL_SIZE, 111, 112, 113, 114, 115, 130, 133, 140, 145, 157, 158, 159, 166, 167, 180, 183, 187, 188, 191, 209, 217, 220, 227, 230, 238, 243, 254, 256, 259, 260, 266, 268, 269, 270, 274, 278, 279, 281, 282, 285, 288, 295, 301, 305, 309, 311, 332, 346, 354, 356, 358, 362, 363, 367, 369, 371, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS, 377, 382, 384, 396, 398, 402, 413, 419, 420, 430, 434, 439, 442, 443, 444, 445, 446, 452, 459, 470, 477, 493};
                            break;
                        }
                        break;
                    case 566124160:
                        if (str.equals("app_foregrounded")) {
                            iArr = new int[]{13, 16, 22, 24, 33, 44, 46, 55, 59, 68, 70, 71, 82, 83, 88, 92, 93, 95, 100, 107, 110, 116, 121, 124, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 137, 141, 162, 164, 174, 175, 179, 182, 184, 186, 190, 195, 219, 223, 225, 229, 237, 239, 251, 253, 255, 257, 265, 267, 280, 284, 286, 290, 291, 292, 293, 294, 298, MapboxConstants.ANIMATION_DURATION, 302, 303, 305, 310, 323, 331, 343, 345, 357, 361, 368, 371, 374, 382, 383, 395, 397, 401, 409, 422, 429, 435, 450, 455, 458, 461, 469, 476, 478, 479, 492, 499, 505, 506};
                            break;
                        }
                        break;
                    case 1133612338:
                        if (str.equals("native_newsfeed_enter")) {
                            iArr = new int[1];
                            i2 = 241;
                            iArr[0] = i2;
                            break;
                        }
                        iArr = new int[0];
                        break;
                    case 1887609903:
                        if (str.equals("first_app_foregrounded")) {
                            iArr = new int[]{4, 14, 29, 34, 37, 38, 43, 50, 54, 61, 62, 65, 66, 67, 72, 75, 77, 81, 86, 98, 103, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 105, 106, 109, 118, 119, 122, 123, 126, 146, 153, 154, 160, 163, 169, 177, 178, 181, 189, 198, 206, 207, 210, 221, 222, 224, 226, 233, 246, 249, 250, 264, 273, 275, 276, 277, 297, 306, 307, 316, 330, 333, 339, 378, 379, 385, 387, 390, 393, 405, 410, 411, 412, 415, 426, 432, 438, 440, 447, 449, 460, 462, 467, 474, 475, 482, 498, 501, 502, 503, 504, 507, 508};
                            break;
                        }
                        break;
                }
            } else {
                switch (iHashCode) {
                    case -1548185592:
                        if (!str.equals("login_queries_complete")) {
                            iArr = new int[0];
                            break;
                        } else {
                            iArr = new int[]{19, 152, 481};
                            break;
                        }
                    case -1466853626:
                        if (str.equals("action_network_connectivity_changed")) {
                            iArr = new int[]{485, 489, 490};
                            break;
                        }
                        break;
                    case -1210009265:
                        if (str.equals("login_complete")) {
                            iArr = new int[]{8, 51, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, 134, 193, 204, 321, 451, 486};
                            break;
                        }
                        break;
                    case -1007622066:
                        if (str.equals("logout_complete")) {
                            iArr = new int[]{197, 313, 487};
                            break;
                        }
                        break;
                    case -494931790:
                        if (str.equals("app_foregrounded_immediate")) {
                            iArr = new int[]{8, 40, 42, 49, 52, 78, 90, 128, 131, 135, 138, 147, 156, 161, 194, 202, 204, 208, 213, 216, 242, 271, 287, 312, 317, 318, 319, 320, 322, 324, 325, 328, 335, 337, 347, 349, 353, 355, 386, 418, 451, 468, 472, 483};
                            break;
                        }
                        break;
                    case 130218923:
                        if (str.equals("app_backgrounded")) {
                            iArr = new int[]{0, 6, 136, 155, 170, 196, 326, 329, 336, 338, 350, 388, 448, 456, 484};
                            break;
                        }
                        break;
                }
            }
            C468424f c468424f = new C468424f(c468124c, str, iArr);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.A04;
            synchronized (concurrentLinkedQueue) {
                zIsEmpty = concurrentLinkedQueue.isEmpty();
                concurrentLinkedQueue.add(c468424f);
            }
            if (zIsEmpty) {
                A00();
            }
            if (z) {
                return;
            }
            if ("app_foregrounded".equals(str) || "app_backgrounded".equals(str)) {
                this.A00.incrementAndGet();
            }
        }
    }

    public void A02(String str, int i) {
        int size;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.A04;
        C468424f c468424f = (C468424f) concurrentLinkedQueue.peek();
        if (c468424f != null) {
            String str2 = c468424f.A02;
            if (C24750yX.areEqual(str2, str)) {
                synchronized (c468424f) {
                    HashSet hashSet = c468424f.A00;
                    if (hashSet == null) {
                        throw AnonymousClass001.A0O();
                    }
                    hashSet.remove(Integer.valueOf(i));
                    HashSet hashSet2 = c468424f.A00;
                    if (hashSet2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    size = hashSet2.size();
                }
                if (size == 0) {
                    final AnonymousClass242 anonymousClass242 = this.A02;
                    boolean z = this.A01;
                    if (!z) {
                        if (str.equals("application_init")) {
                            C24750yX.A0F(((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0N, C0RG.A01, new Runnable() { // from class: X.5gY
                                public static final String __redex_internal_original_name = "AppJobLogger$logTriggerCompleted$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AnonymousClass242 anonymousClass2422 = anonymousClass242;
                                    Iterator it = ((C117875gZ) C273418w.A0D(anonymousClass2422.A00)).A00.iterator();
                                    if (it.hasNext()) {
                                        it.next();
                                        throw AnonymousClass001.A0R("onNonCriticalAfterColdStartComplete");
                                    }
                                    C273418w.A0C(anonymousClass2422.A03).markerEnd(3997702, (short) 2);
                                }
                            }, "AppJobLogger"));
                        } else if (str.equals("first_app_foregrounded")) {
                            C273418w.A0C(anonymousClass242.A03).markerEnd(3997701, (short) 2);
                        }
                    }
                    concurrentLinkedQueue.poll();
                    A00();
                    if (z) {
                        return;
                    }
                    if ("app_foregrounded".equals(str2) || "app_backgrounded".equals(str2)) {
                        this.A00.decrementAndGet();
                    }
                }
            }
        }
    }
}
