package p000X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.animation.Animator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.sqlite.SQLiteException;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.provider.Settings;
import android.system.Os;
import android.system.OsConstants;
import android.util.Pair;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.crossapp.reliablemedia.ReliableMediaMonitor;
import com.encryptedbackups.statemanager.model.UserNotAllowedException;
import com.facebook.abtest.p003qe.cache.QuickExperimentMemoryCacheObserverManager;
import com.facebook.accessibility.logging.TouchExplorationStateChangeDetector;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.acradi.criticaldata.setter.AcraCriticalDataController;
import com.facebook.analytics.ClientPeriodicEventReporterManager;
import com.facebook.analytics.NavigationLoggerChatHeadCoreController;
import com.facebook.analytics.NetworkDataCategorizer;
import com.facebook.analytics.analyticsmodule.DeviceInfoHelper;
import com.facebook.analytics.counterlogger.CommunicationScheduler;
import com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl;
import com.facebook.apk_testing.ApkTestingExposureLogger;
import com.facebook.appperf.messagequeue.apps.M4aMessageQueueDoctorInitializer;
import com.facebook.appperf.timeout.apps.M4aTimeoutConfigInitializer;
import com.facebook.art.dexlogger.fb4a.ReportAndroidDexInfoAppJob;
import com.facebook.attribution.LatStatusJob;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.startup.injectionreporter.impl.EarlyInjectionReporterImpl;
import com.facebook.battery.animatorleakdetector.fbimpl.FbAnimatorLeakDetector;
import com.facebook.battery.cpuspin.p007di.FbCpuSpinScheduler;
import com.facebook.battery.instrumentation.BatteryMetricsController;
import com.facebook.battery.instrumentation.BatteryMetricsReporter;
import com.facebook.battery.pie.RestrictedModeLogger;
import com.facebook.battery.samsunglegacy.SamsungWarningNotificationLogger;
import com.facebook.breakpad.BreakpadFlagsController;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel;
import com.facebook.browser.lite.extensions.autofill.facebook.datamanager.FBAutofillDataManagerInit;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.cloudseeder.TransientNetworkTraceLateInit;
import com.facebook.common.activitycleaner.ActivityStackManager;
import com.facebook.common.activitycleaner.ActivityStackResetter;
import com.facebook.common.appchoreographer.USLTaskInstrumentation;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.coldstartexperiments.writer.module.FbColdStartExperimentsWriter;
import com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolLoggerAppStateListener;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.ClassLoadsRecorder;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.common.dextricks.DexStoreUtils;
import com.facebook.common.dextricks.OreoFileUtils;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.dextricks.classid.ClassId;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLogger;
import com.facebook.common.dextricksdi.ColdstartExperimentsController;
import com.facebook.common.dextricksdi.MlockModule;
import com.facebook.common.i18n.zawgyi.ZawgyiFontDetectorIntegration;
import com.facebook.common.init.impl.FbSharedPreferenceInitializer;
import com.facebook.common.lyradi.LyraFlagsController;
import com.facebook.common.memory.frameworkoemleakfix.p009di.FrameworkOemLeakFixHelper;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.networkmonitor.NetworkConnectionMonitor;
import com.facebook.common.startupconfig.init.StartupConfigsIniter;
import com.facebook.common.userinteraction.UserInteractionHistory;
import com.facebook.common.util.TriState;
import com.facebook.composer.media.picker.iggallerycard.IGGalleryCardBackgroundedAppJob;
import com.facebook.composer.media.picker.iggallerycard.IGGalleryCardForegroundedAppJob;
import com.facebook.composer.media.picker.sfvToReel.SfvToReelsRetrieveOptInStateAppJob;
import com.facebook.composer.publish.PendingStoryRestoreCoordinator;
import com.facebook.composer.publish.StoriesTrayVisibilityChangeLogger;
import com.facebook.composer.publish.cache.pendingstory.voltron.PendingStoryStoreAppJobForMessenger;
import com.facebook.conditionalworker.ConditionalWorkerJobScheduler;
import com.facebook.conditionalworker.ConditionalWorkerManager;
import com.facebook.config.background.impl.ConfigurationConditionalWorker;
import com.facebook.config.background.impl.ConfigurationConditionalWorkerInfo;
import com.facebook.contacts.properties.CollationChangedTracker;
import com.facebook.crossposting.configManager.FBUnifiedXpostingConfigsInit;
import com.facebook.darts.DartsLoggerAppJob;
import com.facebook.darts.FileDartsLoggerAppJob;
import com.facebook.darts.MLDWDartsLoggerAppJob;
import com.facebook.database.olddbcleaner.OldDatabasesCleaner;
import com.facebook.deadcode.DeadCodeConfigSync;
import com.facebook.debug.perfoverlay.PerfOverlayAppJob;
import com.facebook.debug.saddataoverlay.SadDataOverlayAppJob;
import com.facebook.delayedworker.DelayedWorkerExecutionTimeManager;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.device.resourcemonitor.ResourceManager;
import com.facebook.device.resourcemonitor.ResourceMonitor;
import com.facebook.device_id.UniqueFamilyDeviceIdBroadcastSender;
import com.facebook.dialtone.ZeroToggleStickyModeManager;
import com.facebook.dialtone.carrierinsights.CarrierInsightsDialog;
import com.facebook.distribgw.client.p012di.AppStateSyncerProvider;
import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.errorreporting.lacrima.sender.resumable.uploader.LacrimaReportUploader;
import com.facebook.fbavatar.avatarstatusjob.FBAvatarStatusAppJob;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbshorts.analytics.interruption.FbShortsInterruptionStateManager;
import com.facebook.fbui.fonts.prefetch.FontPrefetcher;
import com.facebook.fbui.uitracker.logger.UITrackerLoggingInitializer;
import com.facebook.feed.logging.waterfall.VpvWaterfallLogger;
import com.facebook.feed.video.inline.sound.api.BackgroundAudioStateManager;
import com.facebook.feedback.reactions.info.FeedbackReactionsCleaner;
import com.facebook.feedback.reactions.info.FeedbackReactionsDownloader;
import com.facebook.fixie.apps.messenger.MessengerFixieOps;
import com.facebook.fxcal.upsell.common.FxFbAppBackgroundedNativeAuthLoggingUtil;
import com.facebook.fxcal.upsell.common.FxFbAppStartNativeAuthLoggingUtil;
import com.facebook.fxssocache.startup.FXFBAccessLibrarySSOAndRegFlagAppJob;
import com.facebook.fxwaffleholdoutgating.startup.FXFBWaffleHoldoutGatingAppJob;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.growth.sem.SemColdStartLogger;
import com.facebook.http.config.proxies.ProxyDetector;
import com.facebook.http.internal.tigonengine.TigonHttpClientAdapterImpl;
import com.facebook.http.networkstatelogger.NetworkStateLogger;
import com.facebook.imagepipeline.internal.CacheEmergencyDeleter;
import com.facebook.inject.FbInjector;
import com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage;
import com.facebook.inspiration.messenger.editor.appjob.MessengerInspirationAppJob;
import com.facebook.keyframes.p018fb.FbKeyframesAppStateManager;
import com.facebook.location.foreground.ForegroundLocationFrameworkController;
import com.facebook.location.providers.FbLocationStatusMonitor;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.media.upload.photo.MultiStepResumeJob;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import com.facebook.memory.fbmemorymanager.FBMemoryManagerHooks;
import com.facebook.memory.surfacemetrics.enabler.m4a.M4aMemoryProgramInitializer;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.memorytimeline.p020di.enabler.MemoryTimelineEnabler;
import com.facebook.messaging.accountswitch.accountprovider.FetchSOAPAccountsAppJob;
import com.facebook.messaging.accountswitch.appjobs.AccountSwitchAppJob;
import com.facebook.messaging.accountswitch.appjobs.SwitchAccountUnseenFetchJob;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.additionalprofiles.drawer.gating.appjob.AccountAwareDrawerGatingSharedPrefsWriter;
import com.facebook.messaging.advancedcrypto.thread.events.handler.disappearingmessage.adminmessage.CleanDisappearingMessagePrefKeyAppJob;
import com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingScheduler;
import com.facebook.messaging.analytics.perf.MessagingInteractionStateManager;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger;
import com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger;
import com.facebook.messaging.app.init.OrcaCrashLoopDrill;
import com.facebook.messaging.archivedchats.subscription.ArchivedFolderStartupSubscriber;
import com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob;
import com.facebook.messaging.baselinechecking.BaselineProfileAppJob;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.facebook.messaging.business.bizrtc.appjobs.BiiMActorIdFetchJob;
import com.facebook.messaging.business.plugins.suggestedreply.control.UserSuggestedReplyPrefetchAppJob;
import com.facebook.messaging.captiveportal.CaptivePortalNotificationManager;
import com.facebook.messaging.communitymessaging.mobileconfig.observer.GroupMCSubscriptionJob;
import com.facebook.messaging.connectivity.ConnectionStatusMonitorInitializer;
import com.facebook.messaging.contacts.cache.ContactsServiceListener;
import com.facebook.messaging.contacts.loader.nonwork.ContactObserversRegistrationHandler;
import com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer;
import com.facebook.messaging.contacts.ranking.featurewallet.task.FeatureFetchScheduler;
import com.facebook.messaging.contacts.ranking.featurewallet.task.FeatureFetchWorker;
import com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlBackgroundScheduler;
import com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRankingScheduler;
import com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRankingWorker;
import com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRerankerScheduler;
import com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlRerankerWorker;
import com.facebook.messaging.database.analytics.DatabaseDeltaLogger;
import com.facebook.messaging.database.analytics.DatabaseStatsLogger;
import com.facebook.messaging.encryptedbackups.appjob.DefaultEbStartupJob;
import com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupOmnistoreRegisterJob;
import com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsAutoRestoreStartupJob;
import com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupsTriggerOtcDialogJob;
import com.facebook.messaging.encryptedbackups.appjob.InfiniteRetroactiveBackupsStartupJob;
import com.facebook.messaging.encryptedbackups.appjob.IntegrityCheckStartupJob;
import com.facebook.messaging.filelogger.MessagingFileLogger;
import com.facebook.messaging.games.emojipong.emojipongappjob.EmojiPongLoadAvatarJob;
import com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger;
import com.facebook.messaging.inbox.jewel.appjob.JewelClientNotificationGeneratorAppJob;
import com.facebook.messaging.ipc.MessengerUserUtilsCacheInvalidator;
import com.facebook.messaging.livelocation.bindings.MessengerLiveLocationBooterService;
import com.facebook.messaging.livelocation.bindings.MessengerLiveLocationInitializer;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.logout.appjob.MessengerLogoutAppJob;
import com.facebook.messaging.messageexpiration.appjob.FBMMessageExpirationNUXToggleStateSync;
import com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler;
import com.facebook.messaging.messengerprefs.notif.NotifSettingsUpdateHandler;
import com.facebook.messaging.messengerprefs.sync.NotificationPreferenceLoginSync;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.gating.MontageTabGatingUtil;
import com.facebook.messaging.montage.init.MontageMessageExpirationCoordinator;
import com.facebook.messaging.montage.msys.MontageMsysThreadListBroadcastListener;
import com.facebook.messaging.msys.appstatecache.AppStateTracker;
import com.facebook.messaging.msys.notificationengine.jobs.NotificationEngineOpenPathPushNotificationCleaner;
import com.facebook.messaging.msys.pushnotifications.presence.NotificationPresenceAppJob;
import com.facebook.messaging.msys.thread.aibot.prefetcher.MetaAiBotInit;
import com.facebook.messaging.nativepagereply.analytics.BusinessInboxMessagingUserFlowLogger;
import com.facebook.messaging.nativepagereply.badgeupdate.init.BusinessInboxBadgingInitializer;
import com.facebook.messaging.nativepagereply.badgeupdate.logging.ProfileBadgeImpressionLogger;
import com.facebook.messaging.nativepagereply.faq.data.prefetcher.BusinessInboxFAQPrefetchAppJob;
import com.facebook.messaging.nativepagereply.filters.appjob.BusinessInboxFiltersResetAppJob;
import com.facebook.messaging.neue.nux.messenger.ndx.M4ANDXEligibilityFetcher;
import com.facebook.messaging.newfriendbump.turnonsetting.appjob.NewFriendBumpTurnOnSettingAppJob;
import com.facebook.messaging.notify.activenotificationstracker.ActiveNotificationsTrackerAppJobListener;
import com.facebook.messaging.notify.backgroundaccount.manager.AccountStatusHandler;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.notify.channel.MessengerNotificationChannelInitializer;
import com.facebook.messaging.notify.fbm.FbmExposureInitializer;
import com.facebook.messaging.notify.logging.conditionalworkerimpl.PushSettingsReporter;
import com.facebook.messaging.pagereply.init.PageReplyInitializer;
import com.facebook.messaging.peopletab.segments.activenow.loader.ActiveNowPrefetcher;
import com.facebook.messaging.phonebookintegration.contactschangeobserver.ContactChangeObserverRegistrationHandler;
import com.facebook.messaging.push.dedup.appjob.MuteStatusUpdateAppJob;
import com.facebook.messaging.push.dedup.appjob.cleanup.MuteStatusCleanUpAppJob;
import com.facebook.messaging.quicksnap.appjob.MsgrQuicksnapAppJob;
import com.facebook.messaging.read.ReadThreadInitializer;
import com.facebook.messaging.responsiveness.touch.loom.MessengerTouchResponsivenessLoomTracer;
import com.facebook.messaging.rtc.logging.connectfunnel.appjob.xplat.OrcaConnectFunnelXplatAppJob;
import com.facebook.messaging.screensignaldetection.ScreenSecureActionRegistrationAppJob;
import com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob;
import com.facebook.messaging.send.client.SendFailureNotificationsCleaner;
import com.facebook.messaging.send.client.StartupRetryInitializer;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.sounds.accessibility.MessengerAccessibilityChatSoundsDownloader;
import com.facebook.messaging.sounds.audiosystemstream.MessengerStreamVolCacheJob;
import com.facebook.messaging.sounds.notification.NotificationSoundInitializer;
import com.facebook.messaging.stella.contacts.StellaContactBroadcastReceiver;
import com.facebook.messaging.storagemanagement.appjob.StorageManagementAppJob;
import com.facebook.messaging.sup.appjob.SUPVideoCallingAppJob;
import com.facebook.messaging.sync.MessagesSyncLogger;
import com.facebook.messaging.sync.connection.MessagesSyncLoggedInUserFetcher;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.impl.MsgrBackgroundSyncAppJob;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.badge.msys.PendingFolderStartupSubscriber;
import com.facebook.messagingconnectivitylogger.mclbase.MCLAppJobDelegate;
import com.facebook.messagingconnectivitylogger.mclbase.MessagingConnectivityLogger;
import com.facebook.messenger.app.OrcaLibPhoneNumberInitializer;
import com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener;
import com.facebook.messenger.app.lacrima.LacrimaConfigController;
import com.facebook.messenger.app.preload.MessengerLightSharedPreferencesCache;
import com.facebook.messenger.app.update.InAppUpdater;
import com.facebook.messenger.crashloop.CrashLoopDetectorConfigController;
import com.facebook.messenger.crashloop.CriticalAuthDataSetter;
import com.facebook.messenger.msys.appstate.MsysAppStateHandler;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.messenger.plugins.entityenrichmentplugin.EntityEnrichmentPluginPostmailbox;
import com.facebook.mobileboost.apps.extra.BoostAppJob;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.applifecycle.p077fb.FbMobileConfigLifecycleRegistrar;
import com.facebook.mqttbypass.IMqttBypassClientHolder;
import com.facebook.mqttbypass.implementation.p078di.MqttBypassAppJobDi;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.multiusermqtt.utils.ClientSubscriptionCollector;
import com.facebook.notifications.channels.NotificationChannelsManager;
import com.facebook.odinusecases.metaai.intentclassifier.m4a.M4AIntentClassifierMLAppJob;
import com.facebook.odinusecases.metaai.ner.m4a.M4ANERAppJob;
import com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob;
import com.facebook.offlineexperimentbase.fdid.p081fb.FdidOfflineExperimentAATester;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.orca.notify.MessagesNotificationManager;
import com.facebook.p014gk.appjob.GatekeeperUsageReporterAppJob;
import com.facebook.p104rp.platform.metaai.rsys.pregeneratesdp.PregenerateSdpWrapper;
import com.facebook.p116ui.browser.clickidconfig.ClickIDHelper;
import com.facebook.p116ui.legacynavbar.abtest.WhiteChromeActivityStack;
import com.facebook.p116ui.media.cache.FileCacheDelayedWorker;
import com.facebook.p116ui.media.cache.FileCacheDelayedWorkerScheduler;
import com.facebook.papaya.client.engine.batch.FederatedAnalyticsWorker;
import com.facebook.papaya.mldw.Host;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaBatchFederatedAnalyticsWorker;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFADoubleLoggingBackgroundJob;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebook.partneranalytics.marketinsights.FBLastUsedTimeJob;
import com.facebook.partneranalytics.simcarrier.SimCarrierInfoLogWorker;
import com.facebook.payments.dcp.DcpColdStartSynchronization;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.photos.base.debug.DebugImageTracker;
import com.facebook.photos.upload.manager.UploadCrashMonitorImpl;
import com.facebook.photos.upload.videolite.FbUploadManager;
import com.facebook.platformlogger.PlatformLoggerInit;
import com.facebook.powermanagement.RadioPowerManagerInstaller;
import com.facebook.ppml.usecases.ondeviceinstallreferrer.ODIRPurgeJob;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.prefs.shared.heavy.HeavyNodeInstrumentation;
import com.facebook.prefs.shared.impl.AdjustExternalValueStorageAppJob;
import com.facebook.prefs.shared.impl.FbSharedPreferencesWriteLatch;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.PresenceAfterUILoadedInitializer;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.uiidetection.appjob.UiiDetectorInitAppJob;
import com.facebook.privacyflowtrigger.PrivacyFlowTriggerAppJob;
import com.facebook.privacypermissionsnapshots.p097fb.PrivacyPermissionSnapshotsLoggerController;
import com.facebook.profilo.blackbox.breakpad.BreakpadDumpProcessJob;
import com.facebook.profilo.blackbox.manager.BlackBoxAppStateAwareManager;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.module.AfterColdStartInitializer;
import com.facebook.profilo.module.NotificationControls;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.publisher.init.PublisherInitializer;
import com.facebook.push.init.PushInitializer;
import com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.quicklog.module.QPLOnApplicationInit;
import com.facebook.quicklog.module.QplHealthCountersLifecycleJob;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.InitUserFlowJSI;
import com.facebook.quicklog.reliability.UserFlowJSI;
import com.facebook.quicklog.reliability.UserFlowJSIProvider;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quickpromotion.QpClientMetadataAppJob;
import com.facebook.quickpromotion.event.QuickPromotionEventManager;
import com.facebook.quickpromotion.interstitialondemand.QpBatchFetchAppJob;
import com.facebook.realtime.pulsar.PulsarAppJob;
import com.facebook.resources.impl.OptionalStringResourcesAppJob;
import com.facebook.resources.impl.StringResourcesFetcher;
import com.facebook.resources.impl.loading.downloader.voltron.VoltronResourcePreloader;
import com.facebook.resources.impl.logger.DrawableCounterLogger;
import com.facebook.resources.impl.p102qt.loading.QTLanguagePackPreloader;
import com.facebook.rsys.log.gen.CallSummaryInfo;
import com.facebook.rsys.networkinfo.gen.NetworkInfoProxy;
import com.facebook.rtc.expression.RtcVideoExpressionInitializer;
import com.facebook.rtc.fbwebrtc.pytorchmodelloader.PytorchModelLoadManager;
import com.facebook.rtc.fbwebrtc.pytorchmodelloader.RpVoltronManager;
import com.facebook.rtc.helpers.rtcinitializer.RtcInitializerAppJob;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.rtc.logging.connectfunnel.structuredlogger.StructuredAnalyticsLoggerConverter;
import com.facebook.rtc.logging.persistence.fbimpl.LogPersistenceAppJob;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.facebook.rti.orca.FbnsLiteInitializer;
import com.facebook.screenshot.ScreenRecordContentObserver;
import com.facebook.screenshot.ScreenshotContentObserver;
import com.facebook.secure.files.TempFilesCleanerJob;
import com.facebook.secure.intentlogger.BumpUpLogEndpointMobileConfigListener;
import com.facebook.secure.intentlogger.IntentLoggerMobileConfigListener;
import com.facebook.secure.intentswitchoff.IntentSwitchOffMobileConfigDI;
import com.facebook.security.detectkitv2.m4a.DetectController;
import com.facebook.security.hooks.m4a.HookController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stash.core.Stash;
import com.facebook.storage.analytics.FBFileMonitorScheduler;
import com.facebook.storage.bigfoot.apps.fbapps.FBAppsAvailableSpaceMonitor;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.storage.cask.fbapps.adhoc.FBAppAdHocCaskRegisters;
import com.facebook.storage.ionic.fbapps.IonicFBAppConnection;
import com.facebook.storage.keystats.fbapps.KeyStatsConditionalWorker;
import com.facebook.storage.trash.fbapps.FbTrashManager;
import com.facebook.surfaces.p112fb.PrewarmingJobsQueue;
import com.facebook.sync.SyncInitializer;
import com.facebook.tigon.analyticslog.AppNetSessionIdLogger;
import com.facebook.tigon.appnetsessionid.SessionIdGenerator;
import com.facebook.tigon.internal.TigonStartupLogger;
import com.facebook.tigon.nativeservice.common.p115fb.NativeFBPlatformContextHolder;
import com.facebook.tigon.reliablemedia.FBReliableMediaMonitor;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.ui.legacynavbar.abtest.WhiteChromeActivityStack.WhiteChromeActivityLifecycleCallbacks;
import com.facebook.user.model.User;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobForeground;
import com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobInit;
import com.facebook.video.fbgrootplayer.VideoAudioVolumeObserversManager;
import com.facebook.voltron.fbdownloader.FbAppJobScheduledPrefetcher;
import com.facebook.voltron.fbdownloader.LanguagePackCleanJob;
import com.facebook.voltron.longtail.uploader.UploadLongtailClassLoadsAppJob;
import com.facebook.voltron.runtimemodule.VoltronInitHandler;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.workchat.tagbots.loader.TagBotsLoader;
import com.facebook.xanalytics.XAnalyticsNative;
import com.facebook.xanalytics.provider.NativeXAnalyticsLowPriorityInit;
import com.facebook.xanalytics.provider.NativeXAnalyticsProvider;
import com.facebook.xapp.messaging.audio.repository.msys.MsysVoiceMessagesProgressBackgroundAppJob;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager;
import com.facebook.zero.LocalZeroTokenManagerReceiverRegistration;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.easydogfooding.ZeroEasyDogfoodController;
import com.facebook.zero.messenger.semi.ZeroMessengerNuxManager;
import com.facebook.zero.messenger.zerobalance.ZeroBalanceMessengerInit;
import com.facebook.zero.sdk.fb4a.AppStateListener;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;
import com.facebook.zero.statechange.ZeroStateChangeReporter;
import com.facebook.zero.trigger.ZeroBalanceForegroundTrigger;
import com.facebook.zero.triggerv2.ZeroBalanceForegroundTriggerV2;
import com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController;
import com.facebook.zero.zerobalance.p122ui.ZeroOptInPrefetchManager;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.facebook.zero.zerobalance.ping.ZeroPaidPingManager;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.meta.analytics.dsp.correlation.p126fb.impl.FbDspCorrelationManagerImpl;
import com.meta.p127fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob;
import com.meta.p127fb.fborphansignalprovider.FBScreenshotDetectorAppJob;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Proxy;
import java.net.URL;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.4cT */
/* loaded from: classes4.dex */
public final class C94944cT extends C3CL {
    public static void A00() {
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01() {
        ArrayList arrayList;
        boolean z;
        C117005ed c117005ed = (C117005ed) AbstractC272018e.A05(49680);
        Preconditions.checkNotNull(c117005ed);
        synchronized (C117015ee.class) {
            Preconditions.checkState(AnonymousClass001.A1T(C117015ee.A00));
            C117015ee.A00 = c117005ed;
            arrayList = C117015ee.A01;
            C117015ee.A01 = null;
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C7QT c7qt = (C7QT) it.next();
                String str = c7qt.A00;
                String str2 = c7qt.A01;
                Throwable th = c7qt.A02;
                if (str2 == null) {
                    z = th != null;
                }
                Preconditions.checkArgument(z);
                C0NH c0nhA0D = C18O.A0D();
                if (str2 == null) {
                    c0nhA0D.softReport(str, th);
                } else if (th == null) {
                    c0nhA0D.DBI(str, str2);
                } else {
                    c0nhA0D.softReport(str, str2, th);
                }
            }
        }
        AbstractC93764aE.A0i();
        long jA0B = C18N.A0B(C1CO.A08(), 36592786354537551L);
        if (jA0B > 0 && jA0B <= 2147483647L && ((int) jA0B) > 0) {
            RunnableC117025ef runnableC117025ef = (RunnableC117025ef) AbstractC272018e.A05(49681);
            AbstractC93764aE.A0i();
            long jA0B2 = C18N.A0B(C1CO.A08(), 36592786354537551L);
            int i = 0;
            if (jA0B2 > 0 && jA0B2 <= 2147483647L) {
                i = (int) jA0B2;
            }
            ((ScheduledExecutorService) runnableC117025ef.A00.get()).scheduleWithFixedDelay(runnableC117025ef, new Random().nextInt(i), i, TimeUnit.MINUTES);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A02() {
        boolean z = AbstractC115055bC.A01;
        AbstractC93764aE.A0h();
        AbstractC115055bC.A00 = C18N.A0B(C1CO.A08(), 36605722797022957L);
        AbstractC115055bC.A02 = C18N.A1X(C1CO.A08(), 36324247819933118L);
        AbstractC115055bC.A01 = C18N.A1X(C1CO.A08(), 36324247819867581L);
        AbstractC115055bC.A05.run();
        A00();
    }

    public static void A03() {
        Context contextA00 = FbInjector.A00();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        long jAxI = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(36602389901416667L);
        C24750yX.A0G(contextA00, 0);
        if (jAxI > 0) {
            synchronized (SimCarrierInfoLogWorker.A03) {
                C101784pC c101784pC = new C101784pC();
                c101784pC.A02(C0RG.A01);
                C101814pF c101814pF = new C101814pF(SimCarrierInfoLogWorker.class, TimeUnit.HOURS, jAxI);
                c101814pF.A00.A0B = c101784pC.A00();
                C101904pO c101904pO = (C101904pO) c101814pF.A00();
                C101914pP c101914pPA00 = C101914pP.A00(contextA00);
                C24750yX.A0C(c101914pPA00);
                C1E6.A0E(new C44883L9z(2), C4rV.A00(c101904pO, c101914pPA00, "sim_carrier_info_logging_background_work").A00, C1E5.A01);
                c101904pO.A02.toString();
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A04() {
        String strA00 = C18M.A00(678);
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) C272118f.A01(67219)).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726626433156L)) {
            FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
            if (fbUserSessionA02 == null) {
                C18960nH.A0E(strA00, "No foreground session available");
            } else {
                C22A c22a = (C22A) C1C7.A02(null, fbUserSessionA02, 66213);
                C273418w c273418wA00 = C273318u.A00(67914);
                C22E c22e = c22a.A01;
                C22I c22i = new C22I();
                if (c22e.A04.A00()) {
                    AnonymousClass229 anonymousClass229 = c22e.A03;
                    L9C l9c = new L9C(c22i, 20);
                    L9C l9c2 = new L9C(c22i, 21);
                    GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                    graphQlQueryParamSet.A06("family_device_id", ((C30851Pw) anonymousClass229.A04.A00.get()).A03());
                    C84783ws c84783ws = new C84783ws(C7H7.class, null, "EncryptedBackupsFetchAutoEbUpsellTypeQuery", null, "fbandroid", null, -186181311, 0, 2837860144L, 2837860144L, false, true);
                    c84783ws.A00 = graphQlQueryParamSet;
                    C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                    C24750yX.A0F(c84793wtA00);
                    c84793wtA00.A0F(false);
                    ((AbstractC91064Mx) c84793wtA00).A02 = anonymousClass229.A00;
                    c84793wtA00.A0A(anonymousClass229.A01);
                    ((AbstractC91064Mx) c84793wtA00).A01 = 2;
                    c84793wtA00.A04 = 0L;
                    anonymousClass229.A02.ASc(new C44881L9x(l9c2, 0), new L9K(l9c, 0), c84793wtA00, anonymousClass229.A06);
                } else {
                    c22i.A05(new C23227AzL(new UserNotAllowedException()));
                }
                c22i.A04(new C3OL(c273418wA00, 1));
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A05() {
        C100544mo c100544mo = (C100544mo) AbstractC272018e.A05(82184);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
        C0M4 c0m4 = c100544mo.A02.A00;
        InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) c0m4.get()).A06();
        C1DO c1do = C1DO.A07;
        C24750yX.A0D(c1do);
        if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726607820792L) && C100544mo.A00(c100544mo)) {
            C48c c48cA0A = C273418w.A0A(c100544mo.A01);
            c48cA0A.CkB(AbstractC93754aD.A0a(c100544mo.A04, C1DM.A7O), C273418w.A00(c100544mo.A00));
            c48cA0A.commitImmediately();
            ((C22F) c100544mo.A03.A00.get()).A0H();
        } else if (((MobileConfigUnsafeContext) ((AnonymousClass223) c0m4.get()).A06()).AcD(c1do, 36315726607755255L) && C100544mo.A00(c100544mo)) {
            C48c c48cA0A2 = C273418w.A0A(c100544mo.A01);
            c48cA0A2.CkB(AbstractC93754aD.A0a(c100544mo.A04, C1DM.A7O), C273418w.A00(c100544mo.A00));
            c48cA0A2.commitImmediately();
            C22F c22f = (C22F) c100544mo.A03.A00.get();
            C48c c48cEdit = C22F.A03(c22f).edit();
            Iterator it = AbstractC16250gj.A1H(C1DM.A7K, C1DM.A5v, C1DM.A5w, C1DM.A5r, C1DM.A5t).iterator();
            while (it.hasNext()) {
                c48cEdit.Co4(AbstractC462821t.A01(C22F.A01(c22f), (C28061Ce) it.next()));
            }
            c48cEdit.commitImmediately();
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1119:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:1121:0x05dc A[PHI: r7
      0x05dc: PHI (r7v31 boolean) = (r7v24 boolean), (r7v32 boolean) binds: [B:1120:0x05da, B:1118:0x05d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1123:0x05ec A[PHI: r7
      0x05ec: PHI (r7v30 boolean) = (r7v24 boolean), (r7v31 boolean) binds: [B:1120:0x05da, B:1122:0x05ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1125:0x05ef A[PHI: r7 r8
      0x05ef: PHI (r7v25 boolean) = (r7v30 boolean), (r7v31 boolean) binds: [B:1124:0x05ed, B:1122:0x05ea] A[DONT_GENERATE, DONT_INLINE]
      0x05ef: PHI (r8v17 boolean) = (r8v22 boolean), (r8v23 boolean) binds: [B:1124:0x05ed, B:1122:0x05ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1127:0x05ff A[PHI: r7 r8
      0x05ff: PHI (r7v29 boolean) = (r7v25 boolean), (r7v30 boolean) binds: [B:1126:0x05fd, B:1124:0x05ed] A[DONT_GENERATE, DONT_INLINE]
      0x05ff: PHI (r8v21 boolean) = (r8v17 boolean), (r8v22 boolean) binds: [B:1126:0x05fd, B:1124:0x05ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x0602 A[PHI: r7 r8 r9
      0x0602: PHI (r7v28 boolean) = (r7v25 boolean), (r7v29 boolean) binds: [B:1126:0x05fd, B:1128:0x0600] A[DONT_GENERATE, DONT_INLINE]
      0x0602: PHI (r8v20 boolean) = (r8v17 boolean), (r8v21 boolean) binds: [B:1126:0x05fd, B:1128:0x0600] A[DONT_GENERATE, DONT_INLINE]
      0x0602: PHI (r9v11 boolean) = (r9v8 boolean), (r9v12 boolean) binds: [B:1126:0x05fd, B:1128:0x0600] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1131:0x0612 A[PHI: r7 r8 r9
      0x0612: PHI (r7v26 boolean) = (r7v28 boolean), (r7v29 boolean) binds: [B:1130:0x0610, B:1128:0x0600] A[DONT_GENERATE, DONT_INLINE]
      0x0612: PHI (r8v18 boolean) = (r8v20 boolean), (r8v21 boolean) binds: [B:1130:0x0610, B:1128:0x0600] A[DONT_GENERATE, DONT_INLINE]
      0x0612: PHI (r9v9 boolean) = (r9v11 boolean), (r9v12 boolean) binds: [B:1130:0x0610, B:1128:0x0600] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1412:0x11b6  */
    /* JADX WARN: Removed duplicated region for block: B:1623:0x16bc  */
    /* JADX WARN: Removed duplicated region for block: B:968:0x0252 A[Catch: Exception -> 0x0415, IOException -> 0x041c, all -> 0x042d, TryCatch #32 {Exception -> 0x0415, blocks: (B:947:0x01dc, B:949:0x01e4, B:951:0x0203, B:953:0x0216, B:955:0x0221, B:958:0x022b, B:962:0x023b, B:965:0x0242, B:968:0x0252, B:969:0x0256, B:972:0x0267, B:974:0x0284, B:976:0x02fe, B:977:0x0304, B:979:0x0308, B:980:0x030e, B:982:0x0312, B:983:0x0318, B:985:0x031c, B:986:0x0325, B:988:0x0329, B:989:0x0332, B:991:0x0336, B:992:0x033f, B:994:0x0343, B:995:0x0349, B:997:0x034d, B:998:0x0353, B:1000:0x0357, B:1001:0x035d, B:1003:0x0361, B:1004:0x0367, B:1006:0x036b, B:1007:0x0371, B:1009:0x0375, B:1010:0x037b, B:1012:0x037f, B:1013:0x0385, B:1015:0x0389, B:1016:0x038f, B:1018:0x0393, B:1019:0x0399, B:1021:0x039d, B:1022:0x03a3, B:1024:0x03a7, B:1025:0x03b0, B:1027:0x03b4, B:1028:0x03ba, B:1030:0x03be, B:1031:0x03c4, B:1033:0x03c8, B:1034:0x03ce, B:1036:0x03d2, B:1037:0x03d8, B:1039:0x03dc, B:1040:0x03e2, B:1042:0x03e6, B:1043:0x03ec, B:1045:0x03f0, B:1046:0x03f6, B:1048:0x03fa, B:1049:0x0400, B:1051:0x0404, B:1052:0x040a, B:1053:0x040e, B:1054:0x0414), top: B:1696:0x01dc, outer: #13 }] */
    /* JADX WARN: Type inference failed for: r1v739, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v198, types: [X.4GL] */
    /* JADX WARN: Type inference failed for: r2v208, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v211, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r3v137, types: [X.4GL] */
    /* JADX WARN: Type inference failed for: r3v149, types: [android.database.ContentObserver, com.facebook.screenshot.ScreenshotContentObserver] */
    /* JADX WARN: Type inference failed for: r3v152, types: [android.database.ContentObserver, com.facebook.screenshot.ScreenshotContentObserver] */
    /* JADX WARN: Type inference failed for: r4v76, types: [android.database.ContentObserver, com.facebook.screenshot.ScreenRecordContentObserver] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.facebook.battery.pie.RestrictedModeLogger] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.facebook.deadcode.DeadCodeConfigSync] */
    /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(int i) throws Throwable {
        C48c c48cEdit;
        C28051Cd c28051Cd;
        long jCurrentTimeMillis;
        ?? r7;
        ConditionalWorkerManager conditionalWorkerManager;
        String str;
        String str2;
        int i2;
        ImmutableSet immutableSetA08;
        int i3;
        ?? A1U;
        boolean z;
        boolean z2;
        CountDownLatch countDownLatch;
        FbCpuSpinScheduler fbCpuSpinScheduler;
        boolean zA0I;
        C105924yP c105924yP;
        C105894yM c105894yM;
        C96514fa c96514fa;
        EnumC96304fB enumC96304fB;
        ZeroBalanceForegroundTriggerV2 zeroBalanceForegroundTriggerV2;
        String str3;
        ZeroEasyDogfoodController zeroEasyDogfoodController;
        String str4;
        int i4;
        C115635cD c115635cD;
        C116265dO c116265dO;
        FBReliableMediaMonitor fBReliableMediaMonitor;
        QuickExperimentMemoryCacheObserverManager quickExperimentMemoryCacheObserverManager;
        TransientNetworkTraceLateInit transientNetworkTraceLateInit;
        File[] fileArrListFiles;
        String strA02;
        switch (i) {
            case 257:
                OptionalStringResourcesAppJob optionalStringResourcesAppJob = (OptionalStringResourcesAppJob) C272118f.A01(66375);
                ((C19p) C272118f.A01(66011)).A02();
                C55252dW c55252dW = (C55252dW) optionalStringResourcesAppJob.A00.get();
                if (c55252dW.A00 != null) {
                    c55252dW.A02();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 258:
                StringResourcesFetcher stringResourcesFetcher = (StringResourcesFetcher) C272118f.A01(65577);
                User user = (User) AbstractC272018e.A05(66265);
                stringResourcesFetcher.A00 = Integer.valueOf(user != null ? user.A0E : 0);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 259:
                DrawableCounterLogger.A00((DrawableCounterLogger) C272118f.A01(67277));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 260:
                ((C5YK) ((QTLanguagePackPreloader) C272118f.A01(131362)).A00.A00.get()).A00(((C19p) C272118f.A01(66011)).A02());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 261:
                PytorchModelLoadManager pytorchModelLoadManager = (PytorchModelLoadManager) C272118f.A01(67571);
                FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                boolean z3 = false;
                for (C114925as c114925as : pytorchModelLoadManager.A0C) {
                    ((C114945au) C273418w.A0D(pytorchModelLoadManager.A00)).A00(fbUserSessionA02, c114925as);
                    if (c114925as.A05 && c114925as.A06) {
                        z3 = true;
                    }
                }
                if (z3) {
                    ((RpVoltronManager) C273418w.A0D(pytorchModelLoadManager.A02)).fetchExecuTorchVoltronModule(fbUserSessionA02);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 262:
                ((C8Qg) ((RtcInitializerAppJob) AbstractC272018e.A05(148226)).A00.A00.get()).A02(((C19p) C272118f.A01(66011)).A02(), true);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 263:
                C272118f.A01(148117);
                AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 132604);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 264:
                LogPersistenceAppJob logPersistenceAppJob = (LogPersistenceAppJob) C272118f.A01(68455);
                FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                C24750yX.A0G(fbUserSessionA022, 0);
                logPersistenceAppJob.A02.A00.get();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long jA09 = jCurrentTimeMillis2 - ((C1GO) logPersistenceAppJob.A00.A00.get()).A09();
                C03b c03bA01 = AnonymousClass016.A01(new C186638qM(fbUserSessionA022, 44));
                C0M4 c0m4 = logPersistenceAppJob.A01.A00;
                String strBGH = ((FbSharedPreferences) c0m4.get()).BGH(AbstractC103204s7.A0P);
                if (strBGH == null) {
                    strBGH = "";
                }
                long jAxM = ((FbSharedPreferences) c0m4.get()).AxM(AbstractC103204s7.A0Q, -1L);
                C103234sA c103234sA = (C103234sA) c03bA01.getValue();
                C24750yX.A0G(c103234sA, 5);
                File fileA00 = AbstractC103244sB.A00(fbUserSessionA022);
                long j = jCurrentTimeMillis2 - 172800000;
                if (fileA00 != null && (fileArrListFiles = fileA00.listFiles()) != null) {
                    int length = fileArrListFiles.length;
                    for (int i5 = 0; i5 < length; i5++) {
                        File file = fileArrListFiles[i5];
                        if (file.lastModified() <= jA09) {
                            try {
                                try {
                                    try {
                                        if (file.lastModified() > j) {
                                            String strA00 = C0KJ.A00(file, AnonymousClass062.A05);
                                            String name = file.getName();
                                            C24750yX.A0C(name);
                                            if (!C24750yX.areEqual(AbstractC18130li.A0I(name, ".", name), AbstractC165597oP.A00(431))) {
                                                throw AnonymousClass001.A0L("Invalid log type");
                                                break;
                                            } else {
                                                CallSummaryInfo callSummaryInfo = new CallSummaryInfo(LogPersistenceAppJob.A00(strA00));
                                                CallSummaryInfo.Builder builderA00 = LogPersistenceAppJob.A00(strA00);
                                                Long l = callSummaryInfo.batteryEndLevel;
                                                C0v3 c0v3 = C0v3.A0B;
                                                if (c0v3 != null) {
                                                    strA02 = "psd_null";
                                                    if (c0v3.A03(c0v3.A07) != null) {
                                                        C20390pk c20390pkA01 = C20390pk.A01(c0v3, false);
                                                        if (c20390pkA01.A07) {
                                                            if (l != null) {
                                                                long jLongValue = l.longValue();
                                                                strA02 = (jLongValue < 0 || jLongValue > 1) ? c20390pkA01.A02() : AbstractC10760Rg.A0Z(c20390pkA01.A06 ? "fg_" : "bg_", "battery_death");
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    strA02 = "not_init";
                                                }
                                                builderA00.coldStartReason = strA02;
                                                String str5 = callSummaryInfo.localCallId;
                                                C24750yX.A0B(str5);
                                                long j2 = jAxM;
                                                if (!strBGH.equals(str5)) {
                                                    j2 = -1;
                                                }
                                                builderA00.deviceShutdownTime = Long.valueOf(j2);
                                                CallSummaryInfo callSummaryInfo2 = new CallSummaryInfo(builderA00);
                                                C62112rg c62112rgA0A = C18O.A0A(c103234sA.A00, C18M.A00(1510));
                                                if (c62112rgA0A.isSampled()) {
                                                    c62112rgA0A.A7f("local_call_id", callSummaryInfo2.localCallId);
                                                    c62112rgA0A.A6X("system_time", Long.valueOf(callSummaryInfo2.systemTime));
                                                    c62112rgA0A.A6X("steady_time", Long.valueOf(callSummaryInfo2.steadyTime));
                                                    c62112rgA0A.A6X("call_created_time", Long.valueOf(callSummaryInfo2.callCreatedTime));
                                                    c62112rgA0A.A6X("call_answered_time", Long.valueOf(callSummaryInfo2.callAnsweredTime));
                                                    c62112rgA0A.A6X("call_connected_time", Long.valueOf(callSummaryInfo2.callConnectedTime));
                                                    c62112rgA0A.A6X("call_ended_time", Long.valueOf(callSummaryInfo2.callEndedTime));
                                                    c62112rgA0A.A6X(AbstractC76793hO.A00(78), Long.valueOf(callSummaryInfo2.lastUpdatedTime));
                                                    c62112rgA0A.A7f(AnonymousClass000.A00(43), callSummaryInfo2.callTrigger);
                                                    c62112rgA0A.A5N("is_caller", Boolean.valueOf(callSummaryInfo2.isCaller));
                                                    String str6 = callSummaryInfo2.sharedCallId;
                                                    if (str6 != null) {
                                                        c62112rgA0A.A7f("shared_call_id", str6);
                                                    }
                                                    Long l2 = callSummaryInfo2.engineCreatedTime;
                                                    if (l2 != null) {
                                                        c62112rgA0A.A6X("engine_created_time", l2);
                                                    }
                                                    Long l3 = callSummaryInfo2.joinableCompleteTime;
                                                    if (l3 != null) {
                                                        c62112rgA0A.A6X("joinable_complete_time", l3);
                                                    }
                                                    String str7 = callSummaryInfo2.peerId;
                                                    if (str7 != null) {
                                                        c62112rgA0A.A7f(C18M.A00(107), str7);
                                                    }
                                                    String str8 = callSummaryInfo2.endCallReason;
                                                    if (str8 != null) {
                                                        c62112rgA0A.A7f(AbstractC165597oP.A00(518), str8);
                                                    }
                                                    Boolean bool = callSummaryInfo2.remoteEnded;
                                                    if (bool != null) {
                                                        c62112rgA0A.A5N(AbstractC165597oP.A00(709), bool);
                                                    }
                                                    Boolean bool2 = callSummaryInfo2.inviteRequestedVideo;
                                                    if (bool2 != null) {
                                                        c62112rgA0A.A5N("invite_requested_video", bool2);
                                                    }
                                                    Long l4 = callSummaryInfo2.mediaGateBlockedFrameCount;
                                                    if (l4 != null) {
                                                        c62112rgA0A.A6X("media_gate_blocked_frame_count", l4);
                                                    }
                                                    String str9 = callSummaryInfo2.videoEscalationStatus;
                                                    if (str9 != null) {
                                                        c62112rgA0A.A7f("video_escalation_status", str9);
                                                    }
                                                    Long l5 = callSummaryInfo2.localVideoDuration;
                                                    if (l5 != null) {
                                                        c62112rgA0A.A6X("local_video_duration", l5);
                                                    }
                                                    Long l6 = callSummaryInfo2.remoteVideoDuration;
                                                    if (l6 != null) {
                                                        c62112rgA0A.A6X("remote_video_duration", l6);
                                                    }
                                                    Long l7 = callSummaryInfo2.batteryStartLevel;
                                                    if (l7 != null) {
                                                        c62112rgA0A.A6X("battery_start_level", l7);
                                                    }
                                                    Long l8 = callSummaryInfo2.batteryEndLevel;
                                                    if (l8 != null) {
                                                        c62112rgA0A.A6X("battery_end_level", l8);
                                                    }
                                                    Boolean bool3 = callSummaryInfo2.wasDeviceCharged;
                                                    if (bool3 != null) {
                                                        c62112rgA0A.A5N("was_device_charged", bool3);
                                                    }
                                                    String str10 = callSummaryInfo2.joiningContext;
                                                    if (str10 != null) {
                                                        c62112rgA0A.A7f("joining_context", str10);
                                                    }
                                                    String str11 = callSummaryInfo2.webDeviceId;
                                                    if (str11 != null) {
                                                        c62112rgA0A.A7f("web_device_id", str11);
                                                    }
                                                    String str12 = callSummaryInfo2.endCallSubreason;
                                                    if (str12 != null) {
                                                        c62112rgA0A.A7f(AbstractC165597oP.A00(519), str12);
                                                    }
                                                    String str13 = callSummaryInfo2.coldStartReason;
                                                    if (str13 != null) {
                                                        c62112rgA0A.A7f("cold_start_reason", str13);
                                                    }
                                                    Boolean bool4 = callSummaryInfo2.isConnectedEnd;
                                                    if (bool4 != null) {
                                                        c62112rgA0A.A5N("is_connected_end", bool4);
                                                    }
                                                    Long l9 = callSummaryInfo2.deviceShutdownTime;
                                                    if (l9 != null) {
                                                        c62112rgA0A.A6X("device_shutdown_time", l9);
                                                    }
                                                    Long l10 = callSummaryInfo2.maxConcurrentConnectedParticipant;
                                                    if (l10 != null) {
                                                        c62112rgA0A.A6X("max_concurrent_connected_participant", l10);
                                                    }
                                                    Long l11 = callSummaryInfo2.rtcActorId;
                                                    if (l11 != null) {
                                                        c62112rgA0A.A6X("rtc_actor_id", l11);
                                                    }
                                                    Long l12 = callSummaryInfo2.autoRejoinCount;
                                                    if (l12 != null) {
                                                        c62112rgA0A.A6X("auto_rejoin_count", l12);
                                                    }
                                                    String str14 = callSummaryInfo2.joinMode;
                                                    if (str14 != null) {
                                                        c62112rgA0A.A7f("join_mode", str14);
                                                    }
                                                    Long l13 = callSummaryInfo2.autoRejoinSuccessfulCount;
                                                    if (l13 != null) {
                                                        c62112rgA0A.A6X("auto_rejoin_successful_count", l13);
                                                    }
                                                    String str15 = callSummaryInfo2.webrtcVersion;
                                                    if (str15 != null) {
                                                        c62112rgA0A.A7f("webrtc_version", str15);
                                                    }
                                                    c62112rgA0A.Beo();
                                                }
                                            }
                                        }
                                    } catch (IOException e) {
                                        C18960nH.A0K("AppLogPersistenceAppJobBase", "Unable to upload crashed call summary:\n%s\ncannot be parsed", e, file);
                                    }
                                } catch (Exception e2) {
                                    C18960nH.A0Q("AppLogPersistenceAppJobBase", e2, "Unable to upload crashed call summary");
                                }
                            } finally {
                                file.delete();
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 265:
                ?? r4 = (ScreenRecordContentObserver) C272118f.A01(131260);
                FbUserSession fbUserSessionA023 = ((C19p) C272118f.A01(66011)).A02();
                r4.A01.get();
                C24750yX.A0G(fbUserSessionA023, 0);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342431974171418L)) {
                    synchronized (r4) {
                        boolean z4 = r4.A03;
                        transientNetworkTraceLateInit = r4;
                        if (!z4) {
                            r4.A05.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, r4);
                            r4.A03 = true;
                            transientNetworkTraceLateInit = r4;
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 266:
                ScreenRecordContentObserver screenRecordContentObserver = (ScreenRecordContentObserver) C272118f.A01(131260);
                FbUserSession fbUserSessionA024 = ((C19p) C272118f.A01(66011)).A02();
                screenRecordContentObserver.A01.get();
                C24750yX.A0G(fbUserSessionA024, 0);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342431974171418L)) {
                    synchronized (screenRecordContentObserver) {
                        screenRecordContentObserver.A05.getContentResolver().unregisterContentObserver(screenRecordContentObserver);
                        screenRecordContentObserver.A03 = false;
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 267:
                ?? r3 = (ScreenshotContentObserver) C272118f.A01(131232);
                if (((C105614xb) r3.A06.get()).A00(((C19p) C272118f.A01(66011)).A02())) {
                    synchronized (r3) {
                        boolean z5 = r3.A02;
                        quickExperimentMemoryCacheObserverManager = r3;
                        if (!z5) {
                            r3.A04.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, r3);
                            r3.A02 = true;
                            quickExperimentMemoryCacheObserverManager = r3;
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 268:
                ?? r32 = (ScreenshotContentObserver) C272118f.A01(131232);
                if (((C105614xb) r32.A06.get()).A00(((C19p) C272118f.A01(66011)).A02())) {
                    synchronized (r32) {
                        r32.A04.getContentResolver().unregisterContentObserver(r32);
                        r32.A02 = false;
                        quickExperimentMemoryCacheObserverManager = r32;
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 269:
                TempFilesCleanerJob tempFilesCleanerJob = (TempFilesCleanerJob) C272118f.A01(278);
                ((C19p) C272118f.A01(66011)).A02();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36322963624054329L) && !TempFilesCleanerJob.A01) {
                    try {
                        int iAxI = (int) mobileConfigUnsafeContext.AxI(36604438600817838L);
                        C12190Xj c12190XjA01 = C12190Xj.A01(tempFilesCleanerJob.A00);
                        C12190Xj.A05(c12190XjA01);
                        Iterator itA11 = AnonymousClass001.A11(c12190XjA01.A03);
                        while (itA11.hasNext()) {
                            ((C0QH) itA11.next()).A01(iAxI);
                        }
                        TempFilesCleanerJob.A01 = true;
                    } catch (IOException e3) {
                        C18960nH.A0H("TempFilesCleanerJob", "temp files purging error", e3);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 270:
                DetectController detectController = (DetectController) C272118f.A01(83223);
                AtomicBoolean atomicBoolean = detectController.A05;
                if (atomicBoolean.compareAndSet(false, true)) {
                    A0d(detectController, atomicBoolean);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 271:
                ((DetectController) C272118f.A01(83223)).A05.compareAndSet(true, false);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 272:
                HookController hookController = (HookController) C272118f.A01(68948);
                Object objA01 = C272118f.A01(131141);
                C02P c02p = C02P.A0Q;
                if (objA01 == c02p) {
                    boolean z6 = true;
                    if (!((MobileConfigUnsafeContext) hookController.A00).Ac4(36323092473139058L)) {
                        z6 = false;
                        if (objA01 == c02p) {
                            boolean z7 = true;
                            if (!((MobileConfigUnsafeContext) hookController.A00).Ac4(36323092473204595L)) {
                                z7 = false;
                                if (objA01 == c02p) {
                                    boolean z8 = true;
                                    if (!((MobileConfigUnsafeContext) hookController.A00).Ac4(36323092473335668L)) {
                                        z8 = false;
                                        if (objA01 == c02p) {
                                            boolean z9 = ((MobileConfigUnsafeContext) hookController.A00).Ac4(36323092473401205L);
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) hookController.A00;
                                            hookController.A01.InstallHooks(z6, z7, z8, z9, mobileConfigUnsafeContext2.Ac4(36323092473532278L), (int) mobileConfigUnsafeContext2.AxI(36604567450164466L), (int) mobileConfigUnsafeContext2.AxI(36604567450295539L), mobileConfigUnsafeContext2.Ac4(36323092473991034L));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 273:
                ((FBFileMonitorScheduler) AbstractC272018e.A05(131729)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 274:
                ((FBCask) C272118f.A01(131131)).A05();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 275:
                ((FBAppAdHocCaskRegisters) AbstractC272018e.A05(131249)).registerAdhocPaths();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 276:
                AbstractC272018e.A05(68958);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 277:
                IonicFBAppConnection ionicFBAppConnection = (IonicFBAppConnection) C272118f.A01(68471);
                if (ionicFBAppConnection.A01) {
                    ionicFBAppConnection.onAppForeground();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 278:
                IonicFBAppConnection ionicFBAppConnection2 = (IonicFBAppConnection) C272118f.A01(68471);
                if (ionicFBAppConnection2.A01) {
                    IonicFBAppConnection.A00(ionicFBAppConnection2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 279:
                ((KeyStatsConditionalWorker) AbstractC272018e.A05(148230)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 280:
                ?? r2 = (C4GL) C272118f.A01(65992);
                synchronized (r2) {
                    try {
                        ScheduledFuture scheduledFuture = r2.A01;
                        fBReliableMediaMonitor = r2;
                        if (scheduledFuture == null) {
                            r2.A01 = r2.A07.scheduleWithFixedDelay(r2.A05, 0L, 60000L, TimeUnit.MILLISECONDS);
                            fBReliableMediaMonitor = r2;
                        }
                        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 281:
                ?? r33 = (C4GL) C272118f.A01(65992);
                synchronized (r33) {
                    try {
                        ScheduledFuture scheduledFuture2 = r33.A01;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                        }
                        r33.A01 = null;
                        quickExperimentMemoryCacheObserverManager = r33;
                        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 282:
                ((FbTrashManager) C272118f.A01(131851)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 283:
                ((TigonStartupLogger) C272118f.A01(68467)).A01.A00((LightweightQuickPerformanceLogger) C272118f.A01(16494));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 284:
                NativeFBPlatformContextHolder nativeFBPlatformContextHolder = (NativeFBPlatformContextHolder) C272118f.A01(68476);
                String strA01 = nativeFBPlatformContextHolder.A00.A05.A01();
                C24750yX.A0C(strA01);
                nativeFBPlatformContextHolder.updateAppState(true, strA01);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 285:
                NativeFBPlatformContextHolder nativeFBPlatformContextHolder2 = (NativeFBPlatformContextHolder) C272118f.A01(68476);
                String strA012 = nativeFBPlatformContextHolder2.A00.A05.A01();
                C24750yX.A0C(strA012);
                String strAZL = nativeFBPlatformContextHolder2.A01.AZL();
                if (strAZL != null) {
                    strA012 = strAZL;
                }
                nativeFBPlatformContextHolder2.updateAppState(false, strA012);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 286:
                FBReliableMediaMonitor fBReliableMediaMonitor2 = (FBReliableMediaMonitor) C272118f.A01(131470);
                synchronized (fBReliableMediaMonitor2) {
                    fBReliableMediaMonitor2.A04.A00.get();
                    fBReliableMediaMonitor = fBReliableMediaMonitor2;
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 287:
                FBReliableMediaMonitor fBReliableMediaMonitor3 = (FBReliableMediaMonitor) C272118f.A01(131470);
                synchronized (fBReliableMediaMonitor3) {
                    C273418w.A0G(fBReliableMediaMonitor3.A04);
                    ((ReliableMediaMonitor) fBReliableMediaMonitor3.A05.getValue()).foreground();
                    fBReliableMediaMonitor = fBReliableMediaMonitor3;
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 288:
                FBReliableMediaMonitor fBReliableMediaMonitor4 = (FBReliableMediaMonitor) C272118f.A01(131470);
                synchronized (fBReliableMediaMonitor4) {
                    ((ReliableMediaMonitor) fBReliableMediaMonitor4.A05.getValue()).background();
                    fBReliableMediaMonitor = fBReliableMediaMonitor4;
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 289:
                C272118f.A01(68963);
                ((C19p) C272118f.A01(66011)).A02();
                C10850Rs.A01 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342032542081181L);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341542917577776L)) {
                    C160677ft c160677ft = C160677ft.A00;
                    C24750yX.A0G(c160677ft, 0);
                    C10850Rs.A00 = c160677ft;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 290:
                final C105674xp c105674xp = ((ClickIDHelper) C272118f.A01(99466)).A01;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C105664xo c105664xo = c105674xp.A00;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j3 = c105664xo.A00;
                if (j3 == 0 || jElapsedRealtime - j3 > c105664xo.A01) {
                    c105664xo.A00 = jElapsedRealtime;
                    c105674xp.A01.set(1);
                    final C8sM c8sM = new C8sM(c105674xp, 14);
                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
                    final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    long jAxI = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(36604644759706891L);
                    C1OB c1ob = (C1OB) C1C7.A04(fbUserSessionA06, 16586);
                    GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                    C84783ws c84783ws = new C84783ws(C105694xr.class, null, "FBClickIDConfigQuery", null, "fbandroid", null, -1534597375, 0, 3734134872L, 3734134872L, false, true);
                    c84783ws.A00 = graphQlQueryParamSet;
                    C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                    C24750yX.A0F(c84793wtA00);
                    c84793wtA00.A0B(jAxI);
                    c1ob.ASb(new C158627cG(c8sM, c105674xp, 1), new InterfaceC162207iM() { // from class: X.4xs
                        /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
                        @Override // p000X.InterfaceC162207iM
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void BUf(InterfaceC50532OXf interfaceC50532OXf) {
                            C105794y5 c105794y5;
                            Object objBAr;
                            String strA0t;
                            if (interfaceC50532OXf == null || (objBAr = interfaceC50532OXf.BAr()) == null) {
                                c105794y5 = null;
                            } else {
                                HT4 ht4 = (HT4) objBAr;
                                if (ht4.A0L(1852441839, C105764y1.class, 817923689) != null) {
                                    HT4 ht42 = (HT4) ht4.A0L(1852441839, C105764y1.class, 817923689);
                                    ImmutableList immutableListA0Z = ht42.A0Z(-1964734591);
                                    C24750yX.A0C(immutableListA0Z);
                                    String[] strArr = (String[]) immutableListA0Z.toArray(new String[0]);
                                    ImmutableList immutableListA0Z2 = ht42.A0Z(-1787518756);
                                    C24750yX.A0C(immutableListA0Z2);
                                    String[] strArr2 = (String[]) immutableListA0Z2.toArray(new String[0]);
                                    ImmutableList immutableListA0Z3 = ht42.A0Z(-19590313);
                                    C24750yX.A0C(immutableListA0Z3);
                                    String[] strArr3 = (String[]) immutableListA0Z3.toArray(new String[0]);
                                    long j4 = ClickIDHelper.A04;
                                    HT4 ht43 = (HT4) ht42.A0L(1111636898, C105774y2.class, -1162923933);
                                    if (ht43 == null || ht43.A0t(3024134) == null) {
                                        strA0t = "";
                                    } else {
                                        ht43.getIntValue(1311387925);
                                        ht43.getIntValue(-1889307105);
                                        strA0t = ht43.A0t(3024134);
                                    }
                                    C24750yX.A0G(strA0t, 3);
                                    C105784y4 c105784y4 = new C105784y4();
                                    ImmutableList immutableListA0Z4 = ht42.A0Z(-1005710648);
                                    C24750yX.A0C(immutableListA0Z4);
                                    c105794y5 = new C105794y5(c105784y4, strArr, strArr2, strArr3, (String[]) immutableListA0Z4.toArray(new String[0]));
                                }
                            }
                            c8sM.onSuccess(c105794y5);
                            if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36323169782878191L)) {
                                ClickIDHelper.A00(c105674xp.A03);
                            }
                        }
                    }, c84793wtA00);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 291:
                ClickIDHelper clickIDHelper = (ClickIDHelper) C272118f.A01(99466);
                FbUserSession fbUserSessionA025 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310576952050178L)) {
                    C105664xo c105664xo2 = clickIDHelper.A02;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j4 = c105664xo2.A00;
                    if (j4 == 0 || jElapsedRealtime2 - j4 > c105664xo2.A01) {
                        c105664xo2.A00 = jElapsedRealtime2;
                        ((GAS) clickIDHelper.A00.get()).A00(fbUserSessionA025, new O45(clickIDHelper, 5));
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 292:
                WhiteChromeActivityStack whiteChromeActivityStack = (WhiteChromeActivityStack) C272118f.A01(98714);
                if (!whiteChromeActivityStack.A02) {
                    Context contextA00 = AnonymousClass039.A00((FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getApplicationContext(), Application.class);
                    if (contextA00 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ((Application) contextA00).registerActivityLifecycleCallbacks(whiteChromeActivityStack.new WhiteChromeActivityLifecycleCallbacks());
                    whiteChromeActivityStack.A00 = new WeakReference(null);
                    whiteChromeActivityStack.A01 = new WeakReference(null);
                    whiteChromeActivityStack.A02 = true;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 293:
                for (Map.Entry entry : Collections.unmodifiableMap(new WeakHashMap(AbstractC105714xv.A00)).entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue() && entry.getKey() != null) {
                        entry.getKey();
                        throw new NullPointerException("appStateManager$delegate");
                    }
                }
                return;
            case 294:
                C115635cD c115635cD2 = ((FbVpsController) C272118f.A01(49291)).A0Y;
                if (c115635cD2 != null) {
                    c115635cD2.A0L(false);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 295:
                C115635cD c115635cD3 = ((FbVpsController) C272118f.A01(49291)).A0Y;
                if (c115635cD3 != null) {
                    c115635cD3.A0L(true);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 296:
                FbVpsController fbVpsController = (FbVpsController) C272118f.A01(49291);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06((InterfaceC90234Iy) fbVpsController.A0O.A00.get());
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342154565442932136L) && (c115635cD = fbVpsController.A0Y) != null && (c116265dO = c115635cD.A06) != null) {
                    c116265dO.A02 = null;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 297:
                C0M4 c0m42 = ((HeroServiceInitializerAppJobForeground) C272118f.A01(49445)).A00.A00;
                FbVpsController.A06((FbVpsController) c0m42.get());
                c0m42.get();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 298:
                i4 = 49445;
                C272118f.A01(i4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 299:
                HeroServiceInitializerAppJobInit heroServiceInitializerAppJobInit = (HeroServiceInitializerAppJobInit) C272118f.A01(49675);
                C5GT c5gtA00 = ((C86093zc) heroServiceInitializerAppJobInit.A01.A00.get()).A00();
                if (heroServiceInitializerAppJobInit.A00.A07(C0RG.A00) > 1048576000 && !c5gtA00.A01.lowMemory) {
                    ((FbVpsController) C273418w.A0D(heroServiceInitializerAppJobInit.A02)).A0B();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                C105724xx c105724xx = (C105724xx) ((VideoAudioVolumeObserversManager) C272118f.A01(66890)).A00.A00.get();
                ((Context) c105724xx.A02.get()).getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, c105724xx.A04);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 301:
                C105724xx c105724xx2 = (C105724xx) ((VideoAudioVolumeObserversManager) C272118f.A01(66890)).A00.A00.get();
                ((Context) c105724xx2.A02.get()).getContentResolver().unregisterContentObserver(c105724xx2.A04);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 302:
                i4 = 115005;
                C272118f.A01(i4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 303:
                C105804y6 c105804y6 = ((FbAppJobScheduledPrefetcher) AbstractC272018e.A05(16944)).A00;
                if (c105804y6.A04) {
                    C056302e c056302e = c105804y6.A01;
                    if (c056302e.A00("AppModules::NeedToFallbackDownload").getBoolean("key::NeedFallback", false)) {
                        A0O(c056302e, c105804y6);
                        return;
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 304:
                File[] fileArrListFiles2 = new File(AbstractC10760Rg.A0k(((AnonymousClass027) ((LanguagePackCleanJob) C272118f.A01(16994)).A00.A00.get()).A01.getPath(), File.separator, "languages"), String.valueOf(BuildConstants.A01())).listFiles();
                if (fileArrListFiles2 != null) {
                    C09U c09u = new C09U(fileArrListFiles2);
                    while (c09u.hasNext()) {
                        File file2 = (File) c09u.next();
                        file2.getName();
                        if (!C24750yX.areEqual(String.valueOf(BuildConstants.A01()), file2.getName())) {
                            file2.getName();
                            file2.delete();
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 305:
                InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) ((UploadLongtailClassLoadsAppJob) C272118f.A01(68966)).A00.A00.get();
                C24750yX.A0G(interfaceC12540aG, 1);
                while (true) {
                    Class cls = (Class) C0OZ.A02.poll();
                    if (cls == null) {
                        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                        return;
                    }
                    C56332fO c56332fO = new C56332fO(C18O.A0A(interfaceC12540aG, C18M.A00(1487)), 69);
                    if (C0JZ.A00(c56332fO)) {
                        String name2 = cls.getName();
                        c56332fO.A0B(C18M.A00(70), C18N.A0l(BuildConstants.A01()));
                        c56332fO.A0C("class_name", name2);
                        c56332fO.A0B("class_id", Long.valueOf(ClassId.getClassId(cls)));
                        c56332fO.Beo();
                    }
                }
            case 306:
                try {
                    ((VoltronInitHandler) AbstractC272018e.A05(66393)).A00.A02();
                } catch (IOException e4) {
                    C18960nH.A0S("VoltronInitHandler", e4, "Init failure");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 307:
                TagBotsLoader tagBotsLoader = (TagBotsLoader) C272118f.A01(99707);
                FbUserSession fbUserSessionA026 = ((C19p) tagBotsLoader.A02.A00.get()).A02();
                GraphQlQueryParamSet graphQlQueryParamSet2 = new GraphQlQueryParamSet();
                C84783ws c84783ws2 = new C84783ws(C7I9.class, null, "WorkplaceBotsQuery", null, "fbandroid", null, 1483023960, 0, 2704650612L, 2704650612L, false, true);
                c84783ws2.A00 = graphQlQueryParamSet2;
                C84793wt c84793wtA002 = C84793wt.A00(c84783ws2);
                C24750yX.A0F(c84793wtA002);
                FbInjector.A00();
                C1E6.A0E(new EG8(tagBotsLoader, 8), C1O9.A02(fbUserSessionA026).A06(c84793wtA002), (Executor) tagBotsLoader.A01.A00.get());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 308:
                ((TagBotsLoader) C272118f.A01(99707)).A03 = null;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 309:
                MsysVoiceMessagesProgressBackgroundAppJob msysVoiceMessagesProgressBackgroundAppJob = (MsysVoiceMessagesProgressBackgroundAppJob) AbstractC272018e.A05(99079);
                FbInjector.A00();
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(((C19p) msysVoiceMessagesProgressBackgroundAppJob.A00.A00.get()).A02(), 99115);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - C065606s.A04(AbstractC065506r.A02(C06q.A02, 1));
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new EGZ(3, jCurrentTimeMillis3, mailboxFutureImpl, mailboxFeature))) {
                    mailboxFutureImpl.cancel(false);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 310:
                AdvancedSpamFilteringControlsSyncManager advancedSpamFilteringControlsSyncManager = (AdvancedSpamFilteringControlsSyncManager) C272118f.A01(82087);
                C0M4 c0m43 = advancedSpamFilteringControlsSyncManager.A01.A00;
                if (!((C95214d3) c0m43.get()).A0F("read_advanced_spam_filtering_controls_dummy_settings")) {
                    A0X(c0m43, advancedSpamFilteringControlsSyncManager);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 311:
                AdvancedSpamFilteringControlsSyncManager advancedSpamFilteringControlsSyncManager2 = (AdvancedSpamFilteringControlsSyncManager) C272118f.A01(82087);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341817793781494L)) {
                    ((C95214d3) C273418w.A0D(advancedSpamFilteringControlsSyncManager2.A01)).A0E("read_advanced_spam_filtering_controls_dummy_settings");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 312:
                zeroEasyDogfoodController = (ZeroEasyDogfoodController) C272118f.A01(99558);
                str4 = "app_foregrounded";
                ZeroEasyDogfoodController.A00(zeroEasyDogfoodController, str4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 313:
                zeroEasyDogfoodController = (ZeroEasyDogfoodController) C272118f.A01(99558);
                str4 = "logout_complete";
                ZeroEasyDogfoodController.A00(zeroEasyDogfoodController, str4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 314:
                zeroEasyDogfoodController = (ZeroEasyDogfoodController) C272118f.A01(99558);
                str4 = "login_queries_complete";
                ZeroEasyDogfoodController.A00(zeroEasyDogfoodController, str4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 315:
                zeroEasyDogfoodController = (ZeroEasyDogfoodController) C272118f.A01(99558);
                str4 = "login_complete";
                ZeroEasyDogfoodController.A00(zeroEasyDogfoodController, str4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 316:
                ZeroMessengerNuxManager zeroMessengerNuxManager = (ZeroMessengerNuxManager) C272118f.A01(68589);
                if (ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A05("semi_free_messenger_nux")) {
                    A0e(zeroMessengerNuxManager);
                    return;
                }
                zeroMessengerNuxManager.A00 = new C36503HVx(zeroMessengerNuxManager, 2);
                ((C41771sF) zeroMessengerNuxManager.A01.A00.get()).A0M(zeroMessengerNuxManager.A00);
                ZeroMessengerNuxManager.A03(((C19p) C272118f.A01(66011)).A02(), zeroMessengerNuxManager, C0RG.A01);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 317:
                ZeroBalanceMessengerInit zeroBalanceMessengerInit = (ZeroBalanceMessengerInit) C272118f.A01(68585);
                ((ZeroBalancePingController) zeroBalanceMessengerInit.A00.A00.get()).A06((C48292Aw) zeroBalanceMessengerInit.A01.A00.get());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 318:
                ZeroStateChangeReporter zeroStateChangeReporter = (ZeroStateChangeReporter) C272118f.A01(99559);
                if (!zeroStateChangeReporter.A05) {
                    zeroStateChangeReporter.A05 = true;
                    C1Dq.A01(C1Dq.A00(C273418w.A0D(zeroStateChangeReporter.A02)), new C30203ECw(C18P.A0K(), zeroStateChangeReporter, 13), "com.facebook.zero.ZERO_RATING_STATE_CHANGED");
                    ZeroStateChangeReporter.A00(zeroStateChangeReporter);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 319:
                ZeroBalanceForegroundTrigger zeroBalanceForegroundTrigger = (ZeroBalanceForegroundTrigger) C272118f.A01(69033);
                ((C19p) C272118f.A01(66011)).A02();
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311259841563604L)) {
                    if (C18N.A1X(C1CO.A08(), 36311277022350300L)) {
                        ZeroBalancePingController zeroBalancePingController = (ZeroBalancePingController) C273418w.A0D(zeroBalanceForegroundTrigger.A01);
                        C0M4 c0m44 = zeroBalanceForegroundTrigger.A08.A00;
                        zeroBalancePingController.A06((RDC) c0m44.get());
                        ((C53899QiF) C273418w.A0D(zeroBalanceForegroundTrigger.A09)).A05.add(c0m44.get());
                    }
                    C0M4 c0m45 = zeroBalanceForegroundTrigger.A01.A00;
                    AbstractC93754aD.A0g(c0m45, (ZeroBalanceResultForPreFetchRecommendationsController) C273418w.A0D(zeroBalanceForegroundTrigger.A07), AbstractC93754aD.A0g(c0m45, (C55W) C273418w.A0D(zeroBalanceForegroundTrigger.A05), AbstractC93754aD.A0g(c0m45, (C55T) C273418w.A0D(zeroBalanceForegroundTrigger.A02), AbstractC93754aD.A0g(c0m45, (C55S) C273418w.A0D(zeroBalanceForegroundTrigger.A06), AbstractC93754aD.A0g(c0m45, (C55R) C273418w.A0D(zeroBalanceForegroundTrigger.A04), (ZeroBalancePingController) c0m45.get()))))).A06((C55X) C273418w.A0D(zeroBalanceForegroundTrigger.A00));
                    if (C18N.A1X(C1CO.A08(), 36310632790033456L)) {
                        ((ZeroBalancePingController) c0m45.get()).A06((C55Y) C273418w.A0D(zeroBalanceForegroundTrigger.A03));
                    }
                    ((ZeroBalancePingController) c0m45.get()).A07("app_foreground");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 320:
                zeroBalanceForegroundTriggerV2 = (ZeroBalanceForegroundTriggerV2) C272118f.A01(69034);
                str3 = "app_foreground";
                ZeroBalanceForegroundTriggerV2.A00(zeroBalanceForegroundTriggerV2, str3);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 321:
                zeroBalanceForegroundTriggerV2 = (ZeroBalanceForegroundTriggerV2) C272118f.A01(69034);
                str3 = "on_login";
                ZeroBalanceForegroundTriggerV2.A00(zeroBalanceForegroundTriggerV2, str3);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 322:
                ZeroBalanceResultForPreFetchRecommendationsController zeroBalanceResultForPreFetchRecommendationsController = (ZeroBalanceResultForPreFetchRecommendationsController) C272118f.A01(115168);
                FbUserSession fbUserSessionA027 = ((C19p) C272118f.A01(66011)).A02();
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320631456809586L);
                boolean zA01 = ZeroBalanceResultForPreFetchRecommendationsController.A01(zeroBalanceResultForPreFetchRecommendationsController);
                if (zAc4 && !zA01) {
                    ((TG1) zeroBalanceResultForPreFetchRecommendationsController.A01.get()).A01(fbUserSessionA027, new H71(fbUserSessionA027, zeroBalanceResultForPreFetchRecommendationsController, AnonymousClass000.A00(166)), "prefetch_recommendations");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 323:
                ZeroOptInPrefetchManager.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, (ZeroOptInPrefetchManager) C272118f.A01(115170));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 324:
                FbDspCorrelationManagerImpl fbDspCorrelationManagerImpl = (FbDspCorrelationManagerImpl) C272118f.A01(66151);
                if (((C1PG) fbDspCorrelationManagerImpl.A01.A00.get()).A00()) {
                    C1PM c1pm = fbDspCorrelationManagerImpl.A02;
                    c1pm.A01 = 0;
                    c1pm.A00 = 0;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 325:
                FBAppSessionForegroundTimeMarkAppJob fBAppSessionForegroundTimeMarkAppJob = (FBAppSessionForegroundTimeMarkAppJob) C272118f.A01(148388);
                c96514fa = fBAppSessionForegroundTimeMarkAppJob.A01;
                enumC96304fB = EnumC96304fB.A04;
                Long lValueOf = Long.valueOf(((C0Js) fBAppSessionForegroundTimeMarkAppJob.A00.A00.get()).now());
                if (lValueOf == null || (string = lValueOf.toString()) == null) {
                    String string = "";
                }
                c96514fa.A00(enumC96304fB, string);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 326:
                c96514fa = ((FBAppSessionForegroundTimeMarkAppJob) C272118f.A01(148388)).A01;
                enumC96304fB = EnumC96304fB.A04;
                String string2 = "";
                c96514fa.A00(enumC96304fB, string2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 327:
                AbstractC272018e.A05(148389);
                Context contextA002 = FbInjector.A00();
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324247820391875L)) {
                    A02();
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 328:
                FBScreenshotDetectorAppJob fBScreenshotDetectorAppJob = (FBScreenshotDetectorAppJob) C272118f.A01(148390);
                ScreenshotContentObserver screenshotContentObserver = (ScreenshotContentObserver) fBScreenshotDetectorAppJob.A00.A00.get();
                Object value = fBScreenshotDetectorAppJob.A01.getValue();
                if (value != null) {
                    screenshotContentObserver.A07.add(value);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 329:
                FBScreenshotDetectorAppJob fBScreenshotDetectorAppJob2 = (FBScreenshotDetectorAppJob) C272118f.A01(148390);
                ScreenshotContentObserver screenshotContentObserver2 = (ScreenshotContentObserver) fBScreenshotDetectorAppJob2.A00.A00.get();
                Object value2 = fBScreenshotDetectorAppJob2.A01.getValue();
                if (value2 != null) {
                    screenshotContentObserver2.A07.remove(value2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 330:
                QuickExperimentMemoryCacheObserverManager quickExperimentMemoryCacheObserverManager2 = (QuickExperimentMemoryCacheObserverManager) C272118f.A01(49396);
                synchronized (quickExperimentMemoryCacheObserverManager2) {
                    quickExperimentMemoryCacheObserverManager2.A00 = true;
                    boolean z10 = quickExperimentMemoryCacheObserverManager2.A01;
                    quickExperimentMemoryCacheObserverManager = quickExperimentMemoryCacheObserverManager2;
                    if (z10) {
                        quickExperimentMemoryCacheObserverManager2.A01 = true;
                        Iterator itA0v = C18O.A0v(quickExperimentMemoryCacheObserverManager2.A02);
                        if (itA0v.hasNext()) {
                            itA0v.next();
                            throw AnonymousClass001.A0R("onUpdated");
                        }
                        Iterator it = AbstractC272018e.A0A(406).iterator();
                        quickExperimentMemoryCacheObserverManager = quickExperimentMemoryCacheObserverManager2;
                        if (it.hasNext()) {
                            it.next();
                            throw AnonymousClass001.A0R("onQuickExperimentCacheUpdated");
                        }
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 331:
                TouchExplorationStateChangeDetector touchExplorationStateChangeDetector = (TouchExplorationStateChangeDetector) AbstractC272018e.A05(49428);
                if (AbstractC879047q.A00((Context) touchExplorationStateChangeDetector.A03.get())) {
                    touchExplorationStateChangeDetector.A04.get();
                }
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = touchExplorationStateChangeDetector.A00;
                if (touchExplorationStateChangeListener != null) {
                    ((AccessibilityManager) touchExplorationStateChangeDetector.A02.get()).addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 332:
                TouchExplorationStateChangeDetector touchExplorationStateChangeDetector2 = (TouchExplorationStateChangeDetector) AbstractC272018e.A05(49428);
                AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener2 = touchExplorationStateChangeDetector2.A00;
                if (touchExplorationStateChangeListener2 != null) {
                    ((AccessibilityManager) touchExplorationStateChangeDetector2.A02.get()).removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 333:
                ((DeviceBasedLoginSessionPersister) C272118f.A01(16684)).A03();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 334:
                ((ClientPeriodicEventReporterManager) C272118f.A01(49585)).A08 = true;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 335:
                NavigationLoggerChatHeadCoreController navigationLoggerChatHeadCoreController = (NavigationLoggerChatHeadCoreController) C272118f.A01(49563);
                final FbUserSession fbUserSessionA028 = ((C19p) C272118f.A01(66011)).A02();
                final C96344fG c96344fG = (C96344fG) navigationLoggerChatHeadCoreController.A00.get();
                C02M.A05("NavigationLoggerChatHeadCore.onAppForegrounded", -136469740);
                try {
                    ((ExecutorService) c96344fG.A02.get()).execute(new Runnable() { // from class: X.4fI
                        public static final String __redex_internal_original_name = "NavigationLoggerChatHeadCore$$ExternalSyntheticLambda1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C02M.A05("NavigationLoggerChatHeadCore.isMessenger", 293587949);
                            C02M.A00(268800958);
                        }
                    });
                    i3 = 638820515;
                    C02M.A00(i3);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    i2 = 1584229221;
                    C02M.A00(i2);
                    throw th;
                }
            case 336:
                final C96344fG c96344fG2 = (C96344fG) ((NavigationLoggerChatHeadCoreController) C272118f.A01(49563)).A00.get();
                C02M.A05("NavigationLoggerChatHeadCore.onAppBackgrounded", -1771956765);
                try {
                    ((ExecutorService) c96344fG2.A02.get()).execute(new Runnable() { // from class: X.551
                        public static final String __redex_internal_original_name = "NavigationLoggerChatHeadCore$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    });
                    i3 = -1287252464;
                    C02M.A00(i3);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    i2 = -1698921437;
                    C02M.A00(i2);
                    throw th;
                }
            case 337:
                CommunicationScheduler.A00((CommunicationScheduler) C272118f.A01(16531), true);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 338:
                CommunicationScheduler.A00((CommunicationScheduler) C272118f.A01(16531), false);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 339:
                NetworkDataCategorizer networkDataCategorizer = (NetworkDataCategorizer) AbstractC272018e.A05(32908);
                networkDataCategorizer.A03.CmZ(new C1920593i(networkDataCategorizer, 0), C1E9.A0V);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 340:
                DeviceInfoHelper deviceInfoHelper = (DeviceInfoHelper) C272118f.A01(49590);
                FbUserSession fbUserSessionA029 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314511129518616L)) {
                    GJ1 gj1 = (GJ1) C272118f.A01(99098);
                    C24750yX.A0G(fbUserSessionA029, 0);
                    GJ1.A00(fbUserSessionA029, gj1, true, null, null);
                    ClientPeriodicEventReporterManager.A00((ClientPeriodicEventReporterManager) deviceInfoHelper.A01.get(), -1L);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 341:
                MobileConfigSampledAccessListenerImpl mobileConfigSampledAccessListenerImpl = (MobileConfigSampledAccessListenerImpl) C272118f.A01(16472);
                synchronized (mobileConfigSampledAccessListenerImpl.A01) {
                    mobileConfigSampledAccessListenerImpl.A04 = true;
                    ArrayList arrayList = mobileConfigSampledAccessListenerImpl.A02;
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((Runnable) it2.next()).run();
                    }
                    arrayList.clear();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 342:
                M4aMessageQueueDoctorInitializer m4aMessageQueueDoctorInitializer = (M4aMessageQueueDoctorInitializer) C272118f.A01(0);
                if (!((Boolean) m4aMessageQueueDoctorInitializer.A00.get()).booleanValue()) {
                    m4aMessageQueueDoctorInitializer.A01();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 343:
                final LatStatusJob latStatusJob = (LatStatusJob) C272118f.A01(49603);
                final FbUserSession fbUserSessionA0210 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314485358993893L)) {
                    C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                    C1IT c1it = (C1IT) latStatusJob.A01.get();
                    c1i7.A01 = new Runnable() { // from class: X.AR9
                        public static final String __redex_internal_original_name = "LatStatusJob$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            LatStatusJob.A00(latStatusJob, fbUserSessionA0210);
                        }
                    };
                    c1i7.A03("UpdateAdsTrackingStatus");
                    c1i7.A02("Background");
                    c1it.A03(c1i7.A01(), "ReplaceExisting");
                } else {
                    LatStatusJob.A00(latStatusJob, fbUserSessionA0210);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 344:
                fbCpuSpinScheduler = (FbCpuSpinScheduler) C272118f.A01(49606);
                if (FbCpuSpinScheduler.A04) {
                    zA0I = AbstractC93734aB.A0O(fbCpuSpinScheduler.A03).A0I();
                    if (zA0I) {
                        c105924yP = fbCpuSpinScheduler.A02;
                        c105894yM = fbCpuSpinScheduler.A00;
                        c105924yP.A00(c105894yM);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 345:
                FbCpuSpinScheduler fbCpuSpinScheduler2 = (FbCpuSpinScheduler) C272118f.A01(49606);
                if (FbCpuSpinScheduler.A04) {
                    c105924yP = fbCpuSpinScheduler2.A02;
                    c105894yM = fbCpuSpinScheduler2.A01;
                    c105924yP.A00(c105894yM);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 346:
                fbCpuSpinScheduler = (FbCpuSpinScheduler) C272118f.A01(49606);
                zA0I = FbCpuSpinScheduler.A04;
                if (zA0I) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 347:
                BatteryMetricsController batteryMetricsController = (BatteryMetricsController) C272118f.A01(49552);
                try {
                    BatteryMetricsReporter batteryMetricsReporter = (BatteryMetricsReporter) batteryMetricsController.A00.get();
                    batteryMetricsReporter.A0N = new CountDownLatch(1);
                    countDownLatch = batteryMetricsReporter.A0N;
                    countDownLatch.getClass();
                } catch (Exception unused) {
                    C18960nH.A0G("BatteryMetricsController", "autocloseable's implementation details have changed");
                }
                try {
                    ((C19p) C272118f.A01(66011)).A02();
                    BatteryMetricsController.A00(batteryMetricsController);
                    countDownLatch.countDown();
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } finally {
                }
            case 348:
                BatteryMetricsController batteryMetricsController2 = (BatteryMetricsController) C272118f.A01(49552);
                ((C19p) C272118f.A01(66011)).A02();
                BatteryMetricsController.A00(batteryMetricsController2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 349:
                BatteryMetricsReporter batteryMetricsReporter2 = (BatteryMetricsReporter) C272118f.A01(49554);
                if (!batteryMetricsReporter2.A0O) {
                    try {
                        batteryMetricsReporter2.A0N.await(1L, TimeUnit.SECONDS);
                    } catch (InterruptedException unused2) {
                    }
                }
                if (batteryMetricsReporter2.A0O) {
                    C8MR c8mr = (C8MR) batteryMetricsReporter2.A0C.get();
                    synchronized (c8mr) {
                        z2 = c8mr.A02.A01;
                    }
                    if (!z2) {
                        BatteryMetricsReporter.A01(C18O.A0C().A02(), batteryMetricsReporter2, "background");
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 350:
                BatteryMetricsReporter batteryMetricsReporter3 = (BatteryMetricsReporter) C272118f.A01(49554);
                if (batteryMetricsReporter3.A0O) {
                    C8MR c8mr2 = (C8MR) batteryMetricsReporter3.A0C.get();
                    synchronized (c8mr2) {
                        z = c8mr2.A02.A01;
                    }
                    if (!z) {
                        BatteryMetricsReporter.A01(C18O.A0C().A02(), batteryMetricsReporter3, "foreground");
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 351:
                r7 = (RestrictedModeLogger) C272118f.A01(49676);
                synchronized (r7) {
                    C0M4 c0m46 = r7.A01;
                    c0m46.get();
                    C115535c1 c115535c1 = (C115535c1) r7.A03.get();
                    try {
                        Method method = c115535c1.A01;
                        if (method == null) {
                            method = ActivityManager.class.getMethod("isBackgroundRestricted", null);
                            c115535c1.A01 = method;
                        }
                        Object objInvoke = method.invoke(c115535c1.A02, null);
                        AnonymousClass066.A00(objInvoke);
                        A1U = AnonymousClass001.A1U(objInvoke);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e5) {
                        C18N.A0I(c115535c1.A03).softReport("RestrictedModeChecker", "Unable to check for restricted mode", e5);
                        A1U = 0;
                    }
                    r7.A00.get();
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m46);
                    C28061Ce c28061Ce = RestrictedModeLogger.A05;
                    boolean z11 = false;
                    boolean zAc7 = fbSharedPreferencesA0Q.Ac7(c28061Ce, false);
                    FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m46);
                    C28061Ce c28061Ce2 = RestrictedModeLogger.A04;
                    String strBGI = fbSharedPreferencesA0Q2.BGI(c28061Ce2, null);
                    boolean zA1U = AbstractC93754aD.A1U(A1U, zAc7 ? 1 : 0);
                    if (strBGI != null && !strBGI.equals(BuildConfig.VERSION_NAME)) {
                        z11 = true;
                    }
                    if (zA1U || z11) {
                        C62112rg c62112rgA0K = AbstractC93734aB.A0K(A1U != 0 ? C1OD.A03 : C1OD.A02, AbstractC93734aB.A0J(r7.A02), C18M.A00(938));
                        if (c62112rgA0K.isSampled()) {
                            c62112rgA0K.A5N("restricted_mode_enabled", Boolean.valueOf((boolean) A1U));
                            c62112rgA0K.Beo();
                        }
                        C48c c48cA0V = C18P.A0V(c0m46);
                        c48cA0V.CkF(c28061Ce2, BuildConfig.VERSION_NAME);
                        C18N.A1I(c48cA0V, c28061Ce, A1U);
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 352:
                BreakpadFlagsController breakpadFlagsController = (BreakpadFlagsController) AbstractC272018e.A05(49678);
                ((C19p) C272118f.A01(66011)).A02();
                BreakpadFlagsController.A00(breakpadFlagsController);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 353:
                TransientNetworkTraceLateInit transientNetworkTraceLateInit2 = (TransientNetworkTraceLateInit) C272118f.A01(16555);
                synchronized (transientNetworkTraceLateInit2) {
                    ((C19p) C272118f.A01(66011)).A02();
                    transientNetworkTraceLateInit = transientNetworkTraceLateInit2;
                    if (!C86133zg.A04.A03.get()) {
                        ((QuickPerformanceLogger) transientNetworkTraceLateInit2.A00.get()).markerStart(11862018, false);
                        transientNetworkTraceLateInit = transientNetworkTraceLateInit2;
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 354:
                TransientNetworkTraceLateInit transientNetworkTraceLateInit3 = (TransientNetworkTraceLateInit) C272118f.A01(16555);
                synchronized (transientNetworkTraceLateInit3) {
                    ((C19p) C272118f.A01(66011)).A02();
                    C18N.A0V(transientNetworkTraceLateInit3.A00).markerEnd(11862018, (short) 2);
                    transientNetworkTraceLateInit = transientNetworkTraceLateInit3;
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 355:
                final ActivityStackManager activityStackManager = (ActivityStackManager) C272118f.A01(16698);
                C02M.A05("ActivityStackManager.onAppForeground", -1371157409);
                try {
                    final FbUserSession fbUserSessionA0211 = ((C19p) C272118f.A01(66011)).A02();
                    ((C28371Dz) C272118f.A01(65729)).execute(new Runnable() { // from class: X.3XU
                        public static final String __redex_internal_original_name = "ActivityStackManager$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C28051Cd c28051Cd2 = ActivityStackManager.A06;
                        }
                    });
                    i3 = -1026633863;
                    C02M.A00(i3);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    i2 = 1491715798;
                    C02M.A00(i2);
                    throw th;
                }
            case 356:
                ActivityStackManager activityStackManager2 = (ActivityStackManager) C272118f.A01(16698);
                c48cEdit = ((FbSharedPreferences) activityStackManager2.A03.get()).edit();
                c28051Cd = ActivityStackManager.A06;
                jCurrentTimeMillis = ((C1GO) activityStackManager2.A01.get()).A0g;
                c48cEdit.CkB(c28051Cd, jCurrentTimeMillis);
                c48cEdit.commit();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 357:
                ActivityStackResetter activityStackResetter = (ActivityStackResetter) C272118f.A01(99608);
                ((C19p) C272118f.A01(66011)).A02();
                ActivityStackResetter.A00(activityStackResetter);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 358:
                final ActivityStackResetter activityStackResetter2 = (ActivityStackResetter) C272118f.A01(99608);
                if (activityStackResetter2.A00 != null) {
                    C18O.A0C().A02();
                    final WeakReference weakReference = activityStackResetter2.A00;
                    ActivityStackResetter.A00(activityStackResetter2);
                    C1GT.A00(activityStackResetter2.A04, null, ((AnonymousClass451) activityStackResetter2.A02.get()).schedule(new Runnable() { // from class: X.3XV
                        public static final String __redex_internal_original_name = "ActivityStackResetter$1";

                        @Override // java.lang.Runnable
                        public void run() {
                            ArrayList arrayListA0v;
                            ArrayList arrayListA0v2;
                            Activity activity = (Activity) weakReference.get();
                            if (activity != null) {
                                ActivityStackResetter activityStackResetter3 = activityStackResetter2;
                                C0M4 c0m47 = activityStackResetter3.A01;
                                LinkedList linkedList = ((ActivityStackManager) c0m47.get()).A04;
                                synchronized (linkedList) {
                                    arrayListA0v = AnonymousClass001.A0v(linkedList);
                                }
                                if (arrayListA0v.isEmpty() || ((C461220v) arrayListA0v.get(arrayListA0v.size() - 1)).A01.get() != activity) {
                                    return;
                                }
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                LinkedList linkedList2 = ((ActivityStackManager) c0m47.get()).A04;
                                synchronized (linkedList2) {
                                    arrayListA0v2 = AnonymousClass001.A0v(linkedList2);
                                }
                                Iterator it3 = arrayListA0v2.iterator();
                                while (it3.hasNext()) {
                                    Activity activity2 = (Activity) ((C461220v) it3.next()).A01.get();
                                    if (activity2 != null && (activity2.getComponentName() == null || !activity2.getComponentName().getClassName().contains("ComposerActivity"))) {
                                        arrayListA0t.add(activity2);
                                    }
                                }
                                Iterator it4 = arrayListA0t.iterator();
                                while (it4.hasNext()) {
                                    Activity activity3 = (Activity) it4.next();
                                    ((ActivityStackManager) c0m47.get()).A02(activity3);
                                    activity3.finish();
                                }
                                c0m47.get();
                                activityStackResetter3.A04.getAndSet(null);
                                activity.finish();
                            }
                        }
                    }, TimeUnit.MINUTES, 15L));
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 359:
                USLTaskInstrumentation uSLTaskInstrumentation = (USLTaskInstrumentation) C272118f.A01(148493);
                C02M.A05("USLTaskInstrumentation.init", 807943170);
                try {
                    uSLTaskInstrumentation.A02.get();
                    if (C1E1.A00()) {
                        synchronized (uSLTaskInstrumentation.A04) {
                            uSLTaskInstrumentation.A00 = false;
                            Set set = uSLTaskInstrumentation.A05;
                            immutableSetA08 = ImmutableSet.A08(set);
                            set.clear();
                        }
                        C4GG it3 = immutableSetA08.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                        i3 = 127628709;
                    } else {
                        i3 = 974973234;
                    }
                    C02M.A00(i3);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    i2 = -746723194;
                    C02M.A00(i2);
                    throw th;
                }
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                AbstractC272018e.A05(49679);
                C77933ji c77933ji = (C77933ji) C272118f.A01(16385);
                if (c77933ji != null) {
                    C4UR c4ur = (C4UR) AbstractC272018e.A05(115399);
                    synchronized (c77933ji) {
                        Preconditions.checkState(AnonymousClass001.A1T(c77933ji.A00));
                        Preconditions.checkNotNull(c4ur);
                        c77933ji.A00 = c4ur;
                        HashMap mapA00 = C77933ji.A00(c77933ji, false);
                        if (mapA00 != null) {
                            Preconditions.checkNotNull(c4ur);
                            c4ur.A00(mapA00);
                        }
                    }
                    ((CombinedThreadPoolLoggerAppStateListener) C272118f.A01(69037)).A00 = c77933ji;
                    AbstractC96434fP.A00.add(CombinedThreadPoolLoggerAppStateListener.class.getName());
                }
                A01();
                return;
            case 361:
            case 362:
                C77933ji c77933ji2 = ((CombinedThreadPoolLoggerAppStateListener) C272118f.A01(69037)).A00;
                if (c77933ji2 != null) {
                    synchronized (c77933ji2) {
                        HashMap mapA002 = C77933ji.A00(c77933ji2, true);
                        if (mapA002 != null) {
                            C4UR c4ur2 = c77933ji2.A00;
                            Preconditions.checkNotNull(c4ur2);
                            c4ur2.A00(mapA002);
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 363:
                FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) C272118f.A01(16831);
                ((C19p) C272118f.A01(66011)).A02();
                ((ScheduledExecutorService) fbDataConnectionManager.A08.get()).schedule(fbDataConnectionManager.A02, ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36591819986895010L, 15000L), TimeUnit.MILLISECONDS);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 364:
                ((FbDataConnectionManager) C272118f.A01(16831)).A08();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 365:
                C272118f.A01(164247);
                ClassLoadsRecorder classLoadsRecorder = ClassLoadsRecorder.sInstance;
                if (classLoadsRecorder != null) {
                    classLoadsRecorder.startWriting();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 366:
                ((ColdstartExperimentsController) C272118f.A01(49162)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 367:
                C272118f.A01(49712);
                synchronized (C10340Pf.class) {
                    List list = C10340Pf.A00;
                    if (list == null) {
                        AbstractC16560id.A03("DexTricksErrorReporter", "Attempting to report pending soft errors after processing is complete.", C18N.A1Z());
                    } else if (!list.isEmpty()) {
                        List<C16540iY> list2 = C10340Pf.A00;
                        C10340Pf.A00 = null;
                        for (C16540iY c16540iY : list2) {
                            if (c16540iY != null) {
                                C10340Pf.A00(c16540iY.A00, c16540iY.A01, c16540iY.A02);
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 368:
                C272118f.A01(148424);
                Map map = MlockModule.A00;
                synchronized (AbstractC16650im.A01) {
                    C0HG c0hg = AbstractC16650im.A00;
                    if (c0hg != null) {
                        C0HG.A01(c0hg, true).size();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 369:
                C272118f.A01(148424);
                Map map2 = MlockModule.A00;
                synchronized (AbstractC16650im.A01) {
                    C0HG c0hg2 = AbstractC16650im.A00;
                    if (c0hg2 != null) {
                        c0hg2.A04(EnumC16780iz.ENTER_BACKGROUND).size();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 370:
                LyraFlagsController lyraFlagsController = (LyraFlagsController) AbstractC272018e.A05(49682);
                ((C19p) C272118f.A01(66011)).A02();
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                C1DO c1do = C1DO.A07;
                MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) interfaceC90164IoA082;
                boolean zAcD = mobileConfigUnsafeContext3.AcD(c1do, 36312020047499665L);
                Context context = lyraFlagsController.A00;
                C0w6.A01(context, "android_crash_lyra_hook_cxa_throw", zAcD ? 1 : 0);
                C0w6.A01(context, "android_crash_lyra_enable_backtraces", mobileConfigUnsafeContext3.AcD(c1do, 36312020047434128L) ? 1 : 0);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 371:
                UserInteractionHistory userInteractionHistory = (UserInteractionHistory) C272118f.A01(49206);
                c48cEdit = ((FbSharedPreferences) userInteractionHistory.A00.get()).edit();
                c28051Cd = UserInteractionHistory.A02;
                userInteractionHistory.A01.get();
                jCurrentTimeMillis = System.currentTimeMillis();
                c48cEdit.CkB(c28051Cd, jCurrentTimeMillis);
                c48cEdit.commit();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 372:
                ((ConditionalWorkerJobScheduler) C272118f.A01(49290)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 373:
                ConditionalWorkerManager conditionalWorkerManager2 = (ConditionalWorkerManager) C272118f.A01(49609);
                C105944yT c105944yT = conditionalWorkerManager2.A06;
                c105944yT.A05 = conditionalWorkerManager2;
                if (c105944yT.A00 == null) {
                    c105944yT.A06 = C105944yT.A00(c105944yT);
                    C1Dq c1Dq = new C1Dq((C4DX) c105944yT.A03);
                    c1Dq.A05(new C187628sF(c105944yT, 1), "android.net.conn.CONNECTIVITY_CHANGE");
                    c1Dq.A04(c105944yT.A02);
                    C28301Dr c28301DrA02 = c1Dq.A02();
                    c105944yT.A00 = c28301DrA02;
                    c28301DrA02.Cm1();
                }
                conditionalWorkerManager2.A02.A03(conditionalWorkerManager2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 374:
                conditionalWorkerManager = (ConditionalWorkerManager) C272118f.A01(49609);
                str = "USER_ENTERED_APP";
                str2 = "on_app_foreground";
                if (ConditionalWorkerManager.A00(conditionalWorkerManager, str)) {
                    conditionalWorkerManager.A01(str2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                conditionalWorkerManager = (ConditionalWorkerManager) C272118f.A01(49609);
                str = "USER_LEFT_APP";
                str2 = "on_app_background";
                if (ConditionalWorkerManager.A00(conditionalWorkerManager, str)) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 376:
                ConfigurationConditionalWorker configurationConditionalWorker = (ConfigurationConditionalWorker) AbstractC272018e.A05(49667);
                FbUserSession fbUserSessionA0212 = ((C19p) C272118f.A01(66011)).A02();
                long jAxI2 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36591815692058785L) * 1000;
                long jAxM2 = ((FbSharedPreferences) configurationConditionalWorker.A04.get()).AxM(((C43I) configurationConditionalWorker.A03.get()).A00(), 0L);
                long jNow = ((InterfaceC17960lN) configurationConditionalWorker.A02.get()).now();
                if (jNow < jAxM2 || jNow > jAxM2 + jAxI2) {
                    ConfigurationConditionalWorker.A00(fbUserSessionA0212, configurationConditionalWorker, "init");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 377:
                ((ConfigurationConditionalWorkerInfo) C272118f.A01(49237)).A00.set(1);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 378:
                ((CollationChangedTracker) AbstractC272018e.A05(49400)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 379:
                r7 = (DeadCodeConfigSync) C272118f.A01(49193);
                synchronized (r7) {
                    Context context2 = r7.A02;
                    if (C0OK.A01(context2)) {
                        File cacheDir = context2.getCacheDir();
                        C24750yX.A0G(cacheDir, 0);
                        File file3 = new File(cacheDir, "ClassTraces/");
                        if (file3.exists()) {
                            File fileA002 = C0OK.A00(context2);
                            File[] fileArrListFiles3 = file3.listFiles();
                            if (fileArrListFiles3 != null) {
                                for (File file4 : fileArrListFiles3) {
                                    if (!file4.equals(fileA002)) {
                                        C0PT.A02(file4);
                                    }
                                }
                            }
                        }
                    }
                    r7.A00 = ClassTracingLogger.A01;
                    r7.A00();
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 380:
                C0M4 c0m47 = ((DelayedWorkerExecutionTimeManager) C272118f.A01(49599)).A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m47.get();
                c28051Cd = DelayedWorkerExecutionTimeManager.A01;
                long jAxM3 = fbSharedPreferences.AxM(c28051Cd, -1L);
                jCurrentTimeMillis = 0;
                if (0 != jAxM3) {
                    c48cEdit = C18P.A0V(c0m47);
                    Pattern patternCompile = Pattern.compile("^/X\\..../.*");
                    for (C28051Cd c28051Cd2 : C18N.A0Q(c0m47).AvC(AbstractC28041Cc.A04)) {
                        if (C18O.A1V(c28051Cd2.A01(), patternCompile)) {
                            c48cEdit.Co4(c28051Cd2);
                        }
                    }
                    c48cEdit.CkB(c28051Cd, jCurrentTimeMillis);
                    c48cEdit.commit();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 381:
                DeviceConditionHelper deviceConditionHelper = (DeviceConditionHelper) C272118f.A01(16809);
                FbUserSession fbUserSessionA0213 = ((C19p) C272118f.A01(66011)).A02();
                C187698sN c187698sN = new C187698sN(fbUserSessionA0213, deviceConditionHelper, 0);
                C187698sN c187698sN2 = new C187698sN(fbUserSessionA0213, deviceConditionHelper, 1);
                C187698sN c187698sN3 = new C187698sN(fbUserSessionA0213, deviceConditionHelper, 2);
                C63012tB c63012tB = new C63012tB();
                C0SJ c0sj = new C0SJ(3);
                ((C0ym) c63012tB).A01 = c0sj;
                c0sj.put("android.net.wifi.supplicant.CONNECTION_CHANGE", c187698sN);
                C0SJ c0sj2 = ((C0ym) c63012tB).A01;
                if (c0sj2 == null) {
                    C24750yX.A0O("actionMap");
                    throw C0RU.createAndThrow();
                }
                A0D(c0sj2, c63012tB, deviceConditionHelper, fbUserSessionA0213, c187698sN3, c187698sN2);
                return;
            case 382:
                ResourceManager resourceManager = (ResourceManager) C272118f.A01(49574);
                ((C19p) C272118f.A01(66011)).A02();
                resourceManager.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            default:
                A07(i);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:472:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0909 A[LOOP:4: B:605:0x0907->B:606:0x0909, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0977 A[PHI: r3 r4
      0x0977: PHI (r3v22 com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer) = 
      (r3v21 com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer)
      (r3v24 com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer)
     binds: [B:614:0x0975, B:611:0x0952] A[DONT_GENERATE, DONT_INLINE]
      0x0977: PHI (r4v7 X.0M4) = (r4v6 X.0M4), (r4v8 X.0M4) binds: [B:614:0x0975, B:611:0x0952] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A07(int i) throws Throwable {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA00;
        Runnable runnableC118515i4;
        ResourceMonitor resourceMonitor;
        int i2;
        NetworkStateLogger networkStateLogger;
        PpmlInitializer ppmlInitializer;
        C0M4 c0m4;
        File[] fileArrListFiles;
        C62112rg c62112rgA00;
        MsgrGrowthChatHeadsEnabledLogger msgrGrowthChatHeadsEnabledLogger;
        String str;
        C1Dq c1Dq;
        String str2;
        int i3;
        Object obj;
        String strA0k;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        C56270RzM c56270RzM;
        switch (i) {
            case 383:
                ResourceMonitor resourceMonitor2 = (ResourceMonitor) C272118f.A01(49575);
                resourceMonitor2.A01 = true;
                ResourceMonitor.A00(resourceMonitor2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 384:
                ResourceMonitor resourceMonitor3 = (ResourceMonitor) C272118f.A01(49575);
                resourceMonitor3.A01 = false;
                ((C19p) C272118f.A01(66011)).A02();
                synchronized (resourceMonitor3) {
                    ScheduledFuture scheduledFuture = resourceMonitor3.A00;
                    resourceMonitor = resourceMonitor3;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        resourceMonitor3.A00 = null;
                        resourceMonitor = resourceMonitor3;
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 385:
                ZeroToggleStickyModeManager zeroToggleStickyModeManager = (ZeroToggleStickyModeManager) C272118f.A01(49402);
                ((C41771sF) zeroToggleStickyModeManager.A01.get()).A0M(zeroToggleStickyModeManager);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 386:
                final AppStateSyncerProvider appStateSyncerProvider = (AppStateSyncerProvider) C272118f.A01(16648);
                scheduledThreadPoolExecutorA00 = ((C1VQ) appStateSyncerProvider.A02.get()).A00();
                runnableC118515i4 = new Runnable() { // from class: X.4fW
                    public static final String __redex_internal_original_name = "AppStateSyncerProvider$$ExternalSyntheticLambda2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppStateSyncerProvider appStateSyncerProvider2 = appStateSyncerProvider;
                        try {
                            C02M.A05("DGWAppStateSyncerAppForegrounded", 840475751);
                            ((C36841iS) appStateSyncerProvider2.A01.get()).A00("onAppForegrounded");
                            appStateSyncerProvider2.A06.notifyForegroundStateChange(EnumC96494fX.A03);
                            C02M.A00(883271094);
                        } catch (Throwable th) {
                            C02M.A00(897763692);
                            throw th;
                        }
                    }
                };
                scheduledThreadPoolExecutorA00.execute(runnableC118515i4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 387:
                AppStateSyncerProvider appStateSyncerProvider2 = (AppStateSyncerProvider) C272118f.A01(16648);
                try {
                    C02M.A05("DGWAppStateSyncerAppFirstForegrounded", 1156132538);
                    appStateSyncerProvider2.A01.get();
                    C272118f.A01(16535);
                    if (!((FbUserSessionImpl) C28681Ft.A00()).A04) {
                        ((C1VQ) C272118f.A01(65939)).A00().execute(new Runnable() { // from class: X.4tj
                            public static final String __redex_internal_original_name = "DgwInitProviderModule$$ExternalSyntheticLambda1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set setA02;
                                ((C1VO) C272118f.A01(65938)).A01();
                                synchronized (AbstractC37401jS.class) {
                                    setA02 = AbstractC37401jS.A00;
                                    if (setA02 == null) {
                                        setA02 = C272118f.A02(89);
                                        AbstractC37401jS.A00 = setA02;
                                    }
                                }
                                if (setA02.isEmpty()) {
                                    return;
                                }
                                Iterator it = setA02.iterator();
                                while (it.hasNext()) {
                                    ((C47M) it.next()).BpO();
                                }
                            }
                        });
                    }
                    C02M.A00(1562945902);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } catch (Throwable th) {
                    C02M.A00(137196792);
                    throw th;
                }
            case 388:
                final AppStateSyncerProvider appStateSyncerProvider3 = (AppStateSyncerProvider) C272118f.A01(16648);
                scheduledThreadPoolExecutorA00 = ((C1VQ) appStateSyncerProvider3.A02.get()).A00();
                runnableC118515i4 = new Runnable() { // from class: X.552
                    public static final String __redex_internal_original_name = "AppStateSyncerProvider$$ExternalSyntheticLambda3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppStateSyncerProvider appStateSyncerProvider4 = appStateSyncerProvider3;
                        try {
                            C02M.A05("DGWAppStateSyncerAppBackgrounded", 1295680336);
                            appStateSyncerProvider4.A06.notifyForegroundStateChange(EnumC96494fX.A02);
                            C02M.A00(1251952614);
                        } catch (Throwable th2) {
                            C02M.A00(-77586334);
                            throw th2;
                        }
                    }
                };
                scheduledThreadPoolExecutorA00.execute(runnableC118515i4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 389:
                AppStateSyncerProvider appStateSyncerProvider4 = (AppStateSyncerProvider) C272118f.A01(16648);
                C0M4 c0m42 = appStateSyncerProvider4.A03;
                if (c0m42.get() != null) {
                    A0Q(appStateSyncerProvider4, c0m42);
                    return;
                }
                scheduledThreadPoolExecutorA00 = ((C1VQ) appStateSyncerProvider4.A02.get()).A00();
                runnableC118515i4 = new RunnableC118515i4(appStateSyncerProvider4);
                scheduledThreadPoolExecutorA00.execute(runnableC118515i4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 390:
                final LacrimaReportUploader lacrimaReportUploader = (LacrimaReportUploader) AbstractC272018e.A05(214);
                File file = new File(lacrimaReportUploader.A01.getDir("errorreporting", 0), "reports_upload");
                file.mkdirs();
                final File[] fileArrListFiles2 = file.listFiles();
                C20570q8.A00().execute(new AbstractRunnableC20480pu() { // from class: X.0ON
                    public static final String __redex_internal_original_name = "LacrimaReportUploader$1";

                    @Override // java.lang.Runnable
                    public void run() {
                        LacrimaReportUploader.A01(lacrimaReportUploader, fileArrListFiles2);
                    }
                });
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 391:
                OfflineMutationsManager.A00(((C19p) C272118f.A01(66011)).A02(), (OfflineMutationsManager) C272118f.A01(16593));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 392:
                OfflineMutationsManager offlineMutationsManager = (OfflineMutationsManager) C272118f.A01(16593);
                FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                if (offlineMutationsManager.A04.A0R()) {
                    C1P2 c1p2 = offlineMutationsManager.A06;
                    Integer num = C0RG.A01;
                    FbInjector.A00();
                    c1p2.A03(fbUserSessionA02, num);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 393:
                final ProxyDetector proxyDetector = (ProxyDetector) C272118f.A01(49404);
                C104094ts c104094ts = (C104094ts) proxyDetector.A01.get();
                Runnable runnable = new Runnable() { // from class: X.4tv
                    public static final String __redex_internal_original_name = "ProxyDetector$1";

                    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() {
                        C4u5 c4u5Ckr;
                        boolean z2;
                        C111425Kk c111425Kk;
                        ProxyDetector proxyDetector2 = proxyDetector;
                        C4GG it = proxyDetector2.A02.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                c4u5Ckr = InterfaceC56075RvP.A00;
                                break;
                            }
                            c4u5Ckr = ((InterfaceC56075RvP) it.next()).Ckr();
                            if (c4u5Ckr != null && c4u5Ckr.A03 == null && ((c111425Kk = c4u5Ckr.A01) == null || c111425Kk.A00() != Proxy.Type.SOCKS)) {
                                break;
                            }
                        }
                        synchronized (proxyDetector2) {
                            C4u5 c4u5 = proxyDetector2.A00;
                            if (c4u5 != null) {
                                z2 = c4u5Ckr.equals(c4u5) ? false : true;
                                proxyDetector2.A00 = c4u5Ckr;
                            }
                        }
                        if (z2) {
                            Iterator it2 = proxyDetector2.A03.iterator();
                            if (it2.hasNext()) {
                                it2.next();
                                throw AnonymousClass001.A0R("onProxyConfigChanged");
                            }
                        }
                    }
                };
                C0M4 c0m43 = c104094ts.A00;
                if (c0m43.get() != null) {
                    A0C((ConnectivityManager) c0m43.get(), runnable);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 394:
                NetworkStateLogger networkStateLogger2 = (NetworkStateLogger) C272118f.A01(32903);
                synchronized (networkStateLogger2) {
                    boolean z2 = networkStateLogger2.A0B;
                    networkStateLogger = networkStateLogger2;
                    if (!z2) {
                        networkStateLogger2.A0B = true;
                        int iA08 = C18N.A08((InterfaceC90164Io) networkStateLogger2.A0O.get(), 36592159291605572L);
                        networkStateLogger2.A00 = iA08;
                        networkStateLogger = networkStateLogger2;
                        if (iA08 > 0) {
                            ((TigonHttpClientAdapterImpl) networkStateLogger2.A0Q.get()).addAbortAllListener(new C3QA(networkStateLogger2));
                            C187628sF c187628sF = new C187628sF(networkStateLogger2, 2);
                            C1Dq c1DqA00 = C1Dq.A00(networkStateLogger2.A0L.get());
                            c1DqA00.A05(c187628sF, "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                            C1Dq.A01(c1DqA00, c187628sF, "com.facebook.common.hardware.ACTION_INET_CONDITION_CHANGED");
                            networkStateLogger = networkStateLogger2;
                        }
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 395:
                NetworkStateLogger networkStateLogger3 = (NetworkStateLogger) C272118f.A01(32903);
                synchronized (networkStateLogger3) {
                    boolean z3 = networkStateLogger3.A0E;
                    resourceMonitor = networkStateLogger3;
                    if (!z3) {
                        networkStateLogger3.A0C = false;
                        if (((C5HJ) networkStateLogger3.A0N.get()).A00() && (i2 = networkStateLogger3.A00) > 0 && networkStateLogger3.A0S.nextInt(i2) == 0) {
                            networkStateLogger3.A0C = true;
                            String str3 = AbstractC93734aB.A0O(networkStateLogger3.A0G).A01;
                            networkStateLogger3.A09 = str3;
                            if (str3 == null) {
                                networkStateLogger3.A09 = C18O.A0e();
                            }
                            networkStateLogger3.A01 = 0;
                            networkStateLogger3.A03 = 0L;
                            networkStateLogger3.A02 = -1;
                            networkStateLogger3.A06 = null;
                            networkStateLogger3.A05 = null;
                            networkStateLogger3.A0A = false;
                            networkStateLogger3.A04 = null;
                            networkStateLogger3.A0E = true;
                            networkStateLogger3.A0D = false;
                            networkStateLogger3.A07 = AbstractC76793hO.A00(337);
                            NetworkStateLogger.A00(networkStateLogger3);
                            resourceMonitor = networkStateLogger3;
                        } else {
                            ((SessionIdGenerator) networkStateLogger3.A0P.get()).clearLocationId();
                            networkStateLogger3.A08 = null;
                            resourceMonitor = networkStateLogger3;
                        }
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 396:
                ((NetworkStateLogger) C272118f.A01(32903)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 397:
                FbKeyframesAppStateManager fbKeyframesAppStateManager = (FbKeyframesAppStateManager) C272118f.A01(68660);
                synchronized (fbKeyframesAppStateManager.A01) {
                    Set set = fbKeyframesAppStateManager.A00;
                    if (set != null) {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            final C6QO c6qo = ((C55J) it.next()).A01;
                            if (c6qo != null && !c6qo.isPlaying() && !c6qo.BXc()) {
                                ((C28371Dz) C272118f.A01(65729)).execute(new Runnable() { // from class: X.APU
                                    public static final String __redex_internal_original_name = "FbKeyframesAppStateManager$$ExternalSyntheticLambda1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c6qo.A01();
                                    }
                                });
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 398:
                FbKeyframesAppStateManager fbKeyframesAppStateManager2 = (FbKeyframesAppStateManager) C272118f.A01(68660);
                synchronized (fbKeyframesAppStateManager2.A01) {
                    Set set2 = fbKeyframesAppStateManager2.A00;
                    if (set2 != null) {
                        Iterator it2 = set2.iterator();
                        while (it2.hasNext()) {
                            final C6QO c6qo2 = ((C55J) it2.next()).A01;
                            if (c6qo2 != null && c6qo2.isPlaying()) {
                                ((C28371Dz) C272118f.A01(65729)).execute(new Runnable() { // from class: X.APT
                                    public static final String __redex_internal_original_name = "FbKeyframesAppStateManager$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c6qo2.A00();
                                    }
                                });
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 399:
                FbLocationStatusMonitor fbLocationStatusMonitor = (FbLocationStatusMonitor) C272118f.A01(49683);
                FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                C112915Rb c112915Rb = fbLocationStatusMonitor.A01;
                if (c112915Rb != null) {
                    FbLocationStatusMonitor.A01(c112915Rb, fbLocationStatusMonitor);
                } else {
                    fbLocationStatusMonitor.A01 = fbLocationStatusMonitor.A05.A02(C0RG.A0C, false);
                }
                C28301Dr c28301DrA0N = AbstractC93734aB.A0N(new C1Dq((C4DX) fbLocationStatusMonitor.A03), new C30203ECw(fbLocationStatusMonitor, fbUserSessionA022, 0), "android.location.PROVIDERS_CHANGED");
                fbLocationStatusMonitor.A00 = c28301DrA0N;
                c28301DrA0N.Cm1();
                fbLocationStatusMonitor.A07.CmX(fbLocationStatusMonitor.A06, C18O.A0N().A01("location_interstitial"));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 400:
                ((FBMemoryManager) AbstractC272018e.A05(32838)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 401:
                FBMemoryManagerHooks fBMemoryManagerHooks = (FBMemoryManagerHooks) C272118f.A01(49429);
                ((C19p) C272118f.A01(66011)).A02();
                ((FBMemoryManager) fBMemoryManagerHooks.A00.get()).A01();
                C106724zn c106724znA05 = FBMemoryManager.A0K.A05();
                if (c106724znA05 != null) {
                    c106724znA05.A00(1, null);
                    C0M4 c0m44 = fBMemoryManagerHooks.A01;
                    c0m44.get();
                    long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594195104270412L);
                    c0m44.get();
                    long jAxI2 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594195104335949L);
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    C106784zt c106784zt = new C106784zt();
                    c106784zt.A03 = true;
                    c106784zt.A00 = jAxI;
                    c106784zt.A01 = jAxI2;
                    c106784zt.A02 = timeUnit;
                    c106724znA05.A00(5, c106784zt);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 402:
                FBMemoryManagerHooks fBMemoryManagerHooks2 = (FBMemoryManagerHooks) C272118f.A01(49429);
                ((C19p) C272118f.A01(66011)).A02();
                ((FBMemoryManager) fBMemoryManagerHooks2.A00.get()).A01();
                C106724zn c106724znA052 = FBMemoryManager.A0K.A05();
                if (c106724znA052 != null) {
                    A0N(c106724znA052, fBMemoryManagerHooks2);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 403:
                ((M4aMemoryProgramInitializer) AbstractC272018e.A05(49684)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 404:
                MemoryTimelineEnabler memoryTimelineEnabler = (MemoryTimelineEnabler) C272118f.A01(49688);
                C2AG c2ag = (C2AG) memoryTimelineEnabler.A02.get();
                InterfaceC17600kh interfaceC17600kh = memoryTimelineEnabler.A00;
                C24750yX.A0G(interfaceC17600kh, 0);
                Set set3 = c2ag.A05;
                synchronized (set3) {
                    set3.add(interfaceC17600kh);
                }
                C19510oB.A04(memoryTimelineEnabler, true);
                C80833p0 c80833p0 = (C80833p0) ((MemoryTimeline) memoryTimelineEnabler.A04.get());
                synchronized (c80833p0) {
                    c80833p0.A02 = true;
                }
                C80833p0.A01(c80833p0);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 405:
                AggregatedReliabilityLogger aggregatedReliabilityLogger = (AggregatedReliabilityLogger) C272118f.A01(49409);
                ((C19p) C272118f.A01(66011)).A02();
                synchronized (aggregatedReliabilityLogger) {
                    try {
                        boolean zA03 = AggregatedReliabilityLogger.A03(aggregatedReliabilityLogger);
                        networkStateLogger = aggregatedReliabilityLogger;
                        if (zA03) {
                            AggregatedReliabilityLogger.A01(aggregatedReliabilityLogger);
                            networkStateLogger = aggregatedReliabilityLogger;
                        }
                    } catch (Exception unused) {
                        C18N.A0I(aggregatedReliabilityLogger.A03).DBI("reliability_logger_on_periodic_check_for_stale_data_fail", ECE.A00(311));
                        networkStateLogger = aggregatedReliabilityLogger;
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 406:
                OrcaCrashLoopDrill orcaCrashLoopDrill = (OrcaCrashLoopDrill) C272118f.A01(49689);
                ((C19p) C272118f.A01(66011)).A02();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36311122399267597L)) {
                    A0c(orcaCrashLoopDrill, mobileConfigUnsafeContext);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 407:
                UserSuggestedReplyPrefetchAppJob userSuggestedReplyPrefetchAppJob = (UserSuggestedReplyPrefetchAppJob) AbstractC272018e.A05(115327);
                FbUserSession fbUserSessionA023 = ((C19p) C272118f.A01(66011)).A02();
                G6L g6l = (G6L) C272118f.A01(100668);
                G7d g7d = (G7d) C272118f.A01(101350);
                if (g6l.A00(fbUserSessionA023, false) || g7d.A00(fbUserSessionA023)) {
                    ((C40840JUr) AbstractC272018e.A05(115326)).A00(fbUserSessionA023, userSuggestedReplyPrefetchAppJob.A01);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 408:
                ConnectionStatusMonitorInitializer connectionStatusMonitorInitializer = (ConnectionStatusMonitorInitializer) C272118f.A01(49690);
                FbUserSession fbUserSessionA024 = ((C19p) C272118f.A01(66011)).A02();
                ((C4F2) C272118f.A01(66247)).BTJ(fbUserSessionA024);
                if (AbstractC472425v.A00()) {
                    A0J(fbUserSessionA024, connectionStatusMonitorInitializer);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 409:
                ppmlInitializer = (PpmlInitializer) AbstractC272018e.A05(49413);
                c0m4 = ppmlInitializer.A02;
                if (!((MobileConfigUnsafeContext) C104234uA.A00((C104234uA) c0m4.get())).Ac4(72341444133657513L)) {
                    if (((MobileConfigUnsafeContext) C104234uA.A00((C104234uA) c0m4.get())).Ac4(72341444131625884L)) {
                        ppmlInitializer.A02();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 410:
                ppmlInitializer = (PpmlInitializer) AbstractC272018e.A05(49413);
                c0m4 = ppmlInitializer.A02;
                if (((MobileConfigUnsafeContext) C104234uA.A00((C104234uA) c0m4.get())).Ac4(72341444133657513L)) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 411:
                DatabaseDeltaLogger databaseDeltaLogger = (DatabaseDeltaLogger) AbstractC272018e.A05(49414);
                ((C19p) C272118f.A01(66011)).A02();
                String[] strArrSplit = BuildConfig.VERSION_NAME.split("\\.");
                if (strArrSplit.length > 0) {
                    try {
                        int i4 = Integer.parseInt(strArrSplit[0]);
                        if (i4 != 0) {
                            InterfaceC056402f interfaceC056402fA00 = ((C056302e) databaseDeltaLogger.A01.get()).A00("android_messenger_db_delta_logger");
                            File parentFile = databaseDeltaLogger.A00.getDatabasePath("_dummy_db_name_").getParentFile();
                            if (parentFile == null || !parentFile.exists()) {
                                fileArrListFiles = new File[0];
                                c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) databaseDeltaLogger.A02.get()), C1OD.A02, "android_messenger_db_delta_event");
                                if (c62112rgA00.isSampled()) {
                                    int i5 = interfaceC056402fA00.getInt("last_major_version", 0);
                                    if (i5 != i4 && i5 != 0) {
                                        HashMap mapA0w = AnonymousClass001.A0w();
                                        HashMap mapA0w2 = AnonymousClass001.A0w();
                                        for (File file2 : fileArrListFiles) {
                                            mapA0w.put(file2.getName(), file2);
                                        }
                                        C0M4 c0m45 = databaseDeltaLogger.A03;
                                        long jA0B = C18N.A0B(C18N.A0N(c0m45), 36596660415106520L);
                                        long jA0B2 = C18N.A0B(C18N.A0N(c0m45), 36596660415172057L);
                                        Iterator it3 = interfaceC056402fA00.AYZ().keySet().iterator();
                                        while (it3.hasNext()) {
                                            String strA0h = AnonymousClass001.A0h(it3);
                                            if (!strA0h.equals("last_major_version")) {
                                                long j = interfaceC056402fA00.getLong(strA0h, 0L);
                                                File file3 = (File) mapA0w.get(strA0h);
                                                long length = file3 != null ? file3.length() - j : -j;
                                                if (length < (-jA0B) || length > jA0B2) {
                                                    String strReplaceAll = strA0h.replaceAll("\\d+", "");
                                                    int i6 = 1;
                                                    String strA0h2 = strReplaceAll;
                                                    while (mapA0w2.containsKey(strA0h2)) {
                                                        strA0h2 = AbstractC10760Rg.A0h(strReplaceAll, "_", i6);
                                                        i6++;
                                                    }
                                                    AbstractC93734aB.A1T(strA0h2, mapA0w2, length);
                                                }
                                            }
                                        }
                                        if (!mapA0w2.isEmpty() && c62112rgA00.isSampled()) {
                                            c62112rgA00.A6X("from_version", C18N.A0l(i5));
                                            c62112rgA00.A6X("to_version", C18N.A0l(i4));
                                            c62112rgA00.A6Z("size_delta", mapA0w2);
                                            c62112rgA00.Beo();
                                        }
                                    }
                                }
                                C06F c06fAQD = interfaceC056402fA00.AQD();
                                c06fAQD.A06();
                                for (File file4 : fileArrListFiles) {
                                    c06fAQD.A09(file4.getName(), file4.length());
                                }
                                c06fAQD.A08("last_major_version", i4);
                                c06fAQD.A0D();
                            } else {
                                final String[] strArrSplit2 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) databaseDeltaLogger.A03.get())).BGD(36878135391748983L).split(";");
                                try {
                                    fileArrListFiles = parentFile.listFiles(new FilenameFilter() { // from class: X.4uC
                                        @Override // java.io.FilenameFilter
                                        public boolean accept(File file5, String str4) {
                                            String[] strArr = strArrSplit2;
                                            if (str4.endsWith("-journal") || str4.endsWith("-wal") || str4.endsWith("-shm") || str4.endsWith("-uid")) {
                                                return false;
                                            }
                                            for (String str5 : strArr) {
                                                if (str4.startsWith(str5)) {
                                                    return true;
                                                }
                                            }
                                            return false;
                                        }
                                    });
                                    if (fileArrListFiles != null) {
                                        Arrays.sort(fileArrListFiles);
                                    }
                                } catch (SecurityException e) {
                                    C18960nH.A0R("DatabaseDeltaLogger", e, "Error getting DB files.");
                                }
                                c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) databaseDeltaLogger.A02.get()), C1OD.A02, "android_messenger_db_delta_event");
                                if (c62112rgA00.isSampled()) {
                                }
                                C06F c06fAQD2 = interfaceC056402fA00.AQD();
                                c06fAQD2.A06();
                                while (i < r4) {
                                }
                                c06fAQD2.A08("last_major_version", i4);
                                c06fAQD2.A0D();
                            }
                        }
                    } catch (NumberFormatException e2) {
                        C18960nH.A0L("DatabaseDeltaLogger", "Error parsing version string: %s", e2, BuildConfig.VERSION_NAME);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 412:
                ((DatabaseStatsLogger) AbstractC272018e.A05(49415)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 413:
                C272118f.A01(49713);
                MessagingFileLogger.A01 = true;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 414:
                msgrGrowthChatHeadsEnabledLogger = (MsgrGrowthChatHeadsEnabledLogger) AbstractC272018e.A05(49194);
                ((C19p) C272118f.A01(66011)).A02();
                str = "login_complete";
                MsgrGrowthChatHeadsEnabledLogger.A00(msgrGrowthChatHeadsEnabledLogger, str);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 415:
                msgrGrowthChatHeadsEnabledLogger = (MsgrGrowthChatHeadsEnabledLogger) AbstractC272018e.A05(49194);
                ((C19p) C272118f.A01(66011)).A02();
                str = "first_app_foreground";
                MsgrGrowthChatHeadsEnabledLogger.A00(msgrGrowthChatHeadsEnabledLogger, str);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 416:
                MessengerUserUtilsCacheInvalidator messengerUserUtilsCacheInvalidator = (MessengerUserUtilsCacheInvalidator) AbstractC272018e.A05(49691);
                c1Dq = new C1Dq((C4DX) ((C49Y) messengerUserUtilsCacheInvalidator.A01.get()));
                str2 = "com.facebook.orca.accountlogin.ACTION_MESSENGER_LOGIN";
                i3 = 5;
                obj = messengerUserUtilsCacheInvalidator;
                c1Dq.A05(new C30201ECu(obj, i3), str2);
                c1Dq.A02().Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 417:
                Context context = ((MessengerLiveLocationInitializer) C272118f.A01(49692)).A00;
                Intent intent = new Intent(context, (Class<?>) MessengerLiveLocationInitializer.class);
                intent.setAction("MAYBE_START_LIVE_LOCATION_SHARING_INTENT_ACTION");
                AbstractServiceC21140rA.A01(context, intent, MessengerLiveLocationBooterService.class);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 418:
                AbstractC272018e.A05(49451);
                ((C30401Np) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 16581)).A05(EnumC96444fR.BACKGROUND);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 419:
                AbstractC272018e.A05(49451);
                if (((C1GO) C272118f.A01(65725)).A0I()) {
                    ((C30401Np) C1C7.A04(C18O.A0C().A02(), 16581)).A04(EnumC96444fR.BACKGROUND);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 420:
                AbstractC272018e.A05(49714);
                C37761kA c37761kA = (C37761kA) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 16681);
                if (c37761kA.A03.A05()) {
                    C37781kC c37781kC = c37761kA.A05;
                    C187358rd c187358rd = new C187358rd(c37761kA, 11);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                    int iA00 = AbstractC62092re.A00(c187358rd, c1070751eA07, "runTamClientErrorNotificationsRemoveOld");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new EDH(c1070751eA07, c37781kC, iA00, 6), false), iA00);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 421:
                BusinessInboxMessagingUserFlowLogger businessInboxMessagingUserFlowLogger = (BusinessInboxMessagingUserFlowLogger) C272118f.A01(16790);
                if (businessInboxMessagingUserFlowLogger.A00 != 0) {
                    ((UserFlowLogger) businessInboxMessagingUserFlowLogger.A04.get()).flowEndCancel(businessInboxMessagingUserFlowLogger.A00, CancelReason.USER_CANCELLED);
                }
                businessInboxMessagingUserFlowLogger.A00 = 0L;
                businessInboxMessagingUserFlowLogger.A02 = false;
                businessInboxMessagingUserFlowLogger.A03 = false;
                businessInboxMessagingUserFlowLogger.A01 = false;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 422:
                ProfileBadgeImpressionLogger profileBadgeImpressionLogger = (ProfileBadgeImpressionLogger) C272118f.A01(49431);
                FbUserSession fbUserSessionA025 = ((C19p) C272118f.A01(66011)).A02();
                if (((C2AO) profileBadgeImpressionLogger.A00.get()).A09()) {
                    profileBadgeImpressionLogger.A00(fbUserSessionA025, 0);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 423:
                AbstractC272018e.A05(49693);
                ((C117565fm) ((C117525fi) C272118f.A01(66320)).A01.A00.get()).A0E.add(new C117555fl(((C19p) C272118f.A01(66011)).A02(), (C5JV) C272118f.A01(49272)));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 424:
                Object objA01 = C272118f.A01(49694);
                c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(FbInjector.A00(), 65619)));
                str2 = "com.facebook.orca.ACTION_INBOX_BADGE_COUNT_UPDATED";
                i3 = 6;
                obj = objA01;
                c1Dq.A05(new C30201ECu(obj, i3), str2);
                c1Dq.A02().Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 425:
                ReadThreadInitializer readThreadInitializer = (ReadThreadInitializer) C272118f.A01(49695);
                C1Dq c1Dq2 = new C1Dq((C4DX) readThreadInitializer.A02);
                c1Dq2.A05(new C30201ECu(readThreadInitializer, 7), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
                c1Dq2.A02().Cm1();
                if (readThreadInitializer.A01.BYw() && readThreadInitializer.A03.A03()) {
                    ((C117575fp) C1C7.A04(C18O.A0C().A02(), 49297)).A05();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 426:
                C0M4 c0m46 = ((SendFailureNotificationsCleaner) AbstractC272018e.A05(49416)).A00;
                c0m46.get();
                ImmutableList immutableListM413of = ImmutableList.m413of((Object) C1DM.A2H, (Object) C1DM.A2I, (Object) C1DM.A2J);
                long jCurrentTimeMillis = System.currentTimeMillis();
                int size = immutableListM413of.size();
                for (int i7 = 0; i7 < size; i7++) {
                    C28051Cd c28051Cd = (C28051Cd) immutableListM413of.get(i7);
                    long jAxM = jCurrentTimeMillis - ((FbSharedPreferences) c0m46.get()).AxM(c28051Cd, 0L);
                    if (jAxM < 0 || jAxM > 3600000) {
                        C48c c48cEdit = ((FbSharedPreferences) c0m46.get()).edit();
                        c48cEdit.Co4(c28051Cd);
                        c48cEdit.commit();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 427:
                StartupRetryInitializer startupRetryInitializer = (StartupRetryInitializer) AbstractC272018e.A05(49697);
                if (startupRetryInitializer.A00 != C02P.A0X) {
                    startupRetryInitializer.A01.get();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 428:
                C272118f.A01(49698);
                boolean z4 = ((AnonymousClass466) AbstractC272018e.A07(FbInjector.A00(), 67062)).A01();
                Context contextA00 = FbInjector.A00();
                PackageManager packageManager = contextA00.getPackageManager();
                ComponentName componentName = new ComponentName(contextA00, "com.facebook.messaging.stella.contacts.StellaContactBroadcastReceiver");
                if (packageManager != null) {
                    try {
                        packageManager.setComponentEnabledSetting(componentName, z4 ? 1 : 2, 1);
                    } catch (RuntimeException e3) {
                        C18960nH.A08(StellaContactBroadcastReceiver.class, "RunTimeException", e3, C18N.A1Z());
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 429:
                ((MessagesSyncLogger) C272118f.A01(49432)).A04 = false;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 430:
                ((MessagesSyncLogger) C272118f.A01(49432)).A04 = true;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 431:
                MessagesSyncLoggedInUserFetcher messagesSyncLoggedInUserFetcher = (MessagesSyncLoggedInUserFetcher) AbstractC272018e.A05(49699);
                if (AbstractC272018e.A05(66265) != null && C18N.A1W(C18N.A0Q(messagesSyncLoggedInUserFetcher.A00), C117645fy.A00)) {
                    try {
                        MessagesSyncLoggedInUserFetcher.A00(messagesSyncLoggedInUserFetcher, true);
                    } catch (Exception e4) {
                        C18960nH.A0Q("MessagesSyncLoggedInUserFetcher", e4, "failed to re-fetch user on app init start");
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 432:
                OrcaLibPhoneNumberInitializer orcaLibPhoneNumberInitializer = (OrcaLibPhoneNumberInitializer) AbstractC272018e.A05(49417);
                try {
                    PhoneNumberUtil phoneNumberUtil = (PhoneNumberUtil) orcaLibPhoneNumberInitializer.A01.get();
                    Phonenumber$PhoneNumber phonenumber$PhoneNumber = phoneNumberUtil.parse("2125551212", Locale.US.getCountry());
                    phoneNumberUtil.format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164);
                    phoneNumberUtil.formatInOriginalFormat(phonenumber$PhoneNumber, Locale.getDefault().getCountry());
                } catch (NumberParseException e5) {
                    C18960nH.A06(OrcaLibPhoneNumberInitializer.class, "Failed to initialize lib phonenumber", e5);
                } catch (Exception e6) {
                    String strA0Z = "";
                    C09E c09eA01 = C09D.A01("libphonenumber_loadresources", "");
                    try {
                        strA0Z = AbstractC10760Rg.A0Z((String) AnonymousClass001.A0r(PhoneNumberUtil.class, "currentFilePrefix").get((PhoneNumberUtil) orcaLibPhoneNumberInitializer.A01.get()), "_US");
                        if (strA0Z.startsWith("/")) {
                            strA0k = strA0Z.substring(1);
                        } else {
                            String name = PhoneNumberUtil.class.getName();
                            int iLastIndexOf = name.lastIndexOf(46);
                            strA0k = AbstractC10760Rg.A0k(iLastIndexOf != -1 ? AnonymousClass001.A0d(name, iLastIndexOf).replace('.', '/') : "", "/", strA0Z);
                        }
                        ClassLoader classLoader = PhoneNumberUtil.class.getClassLoader();
                        if (classLoader == null) {
                            classLoader = ClassLoader.getSystemClassLoader();
                        }
                        URL resource = classLoader.getResource(strA0k);
                        C0CO.A02(resource);
                        resource.openStream();
                        c09eA01.A02 = "libphonenumber_loadresources_success_after_failure";
                        c09eA01.A03 = "Successfully loaded resources after initial failure.  Original exception attached below";
                        c09eA01.A04 = e6;
                    } catch (Exception e7) {
                        c09eA01.A02 = "libphonenumber_loadresources_failure";
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Could not load resources from ");
                        sbA0k.append(strA0Z);
                        sbA0k.append(", classloader: ");
                        ClassLoader classLoader2 = PhoneNumberUtil.class.getClassLoader();
                        if (classLoader2 == null) {
                            classLoader2 = ClassLoader.getSystemClassLoader();
                        }
                        c09eA01.A03 = AnonymousClass001.A0b(classLoader2, sbA0k);
                        c09eA01.A04 = e7;
                    }
                    orcaLibPhoneNumberInitializer.A00.DBH(new C09D(c09eA01));
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 433:
                AbstractC272018e.A05(49701);
                C0w6.A02(FbInjector.A00(), "messenger_preload_startup_classes_asap", ((C1A9) C272118f.A01(66220)).A06(29, false));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 434:
                AbstractC272018e.A05(49433);
                C50F c50f = (C50F) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 49434);
                if (((C1GI) c50f.A02.get()).A01(c50f.A01)) {
                    C50G c50gA00 = C50F.A00(c50f);
                    z = false;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c50gA00.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new C56257Rz9(c50gA00, mailboxFutureImplA042, 4), false);
                    interfaceExecutorC879147rA0P = C18N.A0P(c50gA00, 0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    c56270RzM = new C56270RzM(0, c50gA00, mailboxFutureImplA04, false);
                    if (!interfaceExecutorC879147rA0P.CtE(c56270RzM)) {
                        mailboxFutureImplA04.cancel(z);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 435:
                AbstractC272018e.A05(49433);
                C50F c50f2 = (C50F) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 49434);
                if (((C1GI) c50f2.A02.get()).A01(c50f2.A01)) {
                    C50G c50gA002 = C50F.A00(c50f2);
                    z = false;
                    interfaceExecutorC879147rA0P = c50gA002.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA04 = new MailboxFutureImpl(interfaceExecutorC879147rA0P);
                    c56270RzM = new C56270RzM(0, c50gA002, mailboxFutureImplA04, true);
                    if (!interfaceExecutorC879147rA0P.CtE(c56270RzM)) {
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 436:
                ((BoostAppJob) C272118f.A01(49702)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 437:
                final ClientSubscriptionCollector clientSubscriptionCollector = (ClientSubscriptionCollector) C272118f.A01(49703);
                ((Handler) clientSubscriptionCollector.A00.get()).post(new Runnable() { // from class: X.5g3
                    public static final String __redex_internal_original_name = "ClientSubscriptionCollector$2";

                    @Override // java.lang.Runnable
                    public void run() {
                        ClientSubscriptionCollector clientSubscriptionCollector2 = clientSubscriptionCollector;
                        synchronized (clientSubscriptionCollector2) {
                            C0SN c0snA0A = AbstractC93744aC.A0A();
                            ImmutableMap.Builder builderA0O = C18O.A0O();
                            Iterator it4 = ((Set) clientSubscriptionCollector2.A01.get()).iterator();
                            while (it4.hasNext()) {
                                ImmutableMap immutableMap = ((InterfaceC89244Ed) it4.next()).get();
                                C4GG it5 = immutableMap.keySet().iterator();
                                while (it5.hasNext()) {
                                    SubscribeTopic subscribeTopic = (SubscribeTopic) it5.next();
                                    String str4 = subscribeTopic.A01;
                                    if (!c0snA0A.add(str4)) {
                                        throw C18O.A0W(C18M.A00(705), str4);
                                    }
                                    builderA0O.put(subscribeTopic, immutableMap.get(subscribeTopic));
                                }
                            }
                            Set<K> setKeySet = AnonymousClass272.A02(new C8u1(C26O.A03, 2), builderA0O.build()).keySet();
                            Set set4 = clientSubscriptionCollector2.A04;
                            set4.clear();
                            Set set5 = clientSubscriptionCollector2.A03;
                            set4.addAll(C27C.A03(setKeySet, set5));
                            Set set6 = clientSubscriptionCollector2.A05;
                            set6.clear();
                            set6.addAll(C27C.A03(set5, setKeySet));
                            Iterator it6 = clientSubscriptionCollector2.A02.iterator();
                            while (it6.hasNext()) {
                                C57161ShR c57161ShR = ((TB3) it6.next()).A00;
                                c57161ShR.A00.execute(new RunnableC59697Tvj(c57161ShR, ImmutableList.copyOf((Collection) set4), ImmutableList.copyOf((Collection) set6)));
                            }
                            set5.clear();
                            set5.addAll(setKeySet);
                        }
                    }
                });
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 438:
                C272118f.A01(49418);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 439:
                ((FdidOfflineExperimentAATester) C272118f.A01(49715)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 440:
                final MessagesNotificationManager messagesNotificationManager = (MessagesNotificationManager) C272118f.A01(49195);
                FbUserSession fbUserSessionA026 = ((C19p) C272118f.A01(66011)).A02();
                C4uf c4uf = (C4uf) C1C7.A04(fbUserSessionA026, 49198);
                c4uf.A04(C0C4.A04("peer://msg_notification_unread_count/clear_thread"), messagesNotificationManager.A0K);
                c4uf.A04(AbstractC104354uk.A06, messagesNotificationManager.A0J);
                final IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("com.facebook.orca.login.AuthStateMachineMonitor.LOGIN_COMPLETE");
                final Context context2 = messagesNotificationManager.A00;
                new AbstractC63282tf(context2, intentFilter) { // from class: X.4ux
                    @Override // p000X.AbstractC63282tf
                    public void A01(Intent intent2) {
                        if ("com.facebook.orca.login.AuthStateMachineMonitor.LOGIN_COMPLETE".equals(intent2.getAction())) {
                            MessagesNotificationManager messagesNotificationManager2 = messagesNotificationManager;
                            C28051Cd c28051Cd2 = MessagesNotificationManager.A0P;
                            Iterator it4 = ((C1073252j) messagesNotificationManager2.A0D.get()).iterator();
                            while (it4.hasNext()) {
                                ((HRF) it4.next()).AFj(EnumC83273tb.A3j);
                            }
                            C18N.A1I(C18P.A0V(messagesNotificationManager2.A07), MessagesNotificationManager.A0P, false);
                        }
                    }
                }.A00();
                C879747x c879747x = (C879747x) messagesNotificationManager.A01.get();
                C24750yX.A0G(fbUserSessionA026, 0);
                C879747x.A01(c879747x);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 441:
                AbstractC272018e.A05(49704);
                C41361rQ c41361rQ = (C41361rQ) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 16697);
                C30201ECu c30201ECu = new C30201ECu(c41361rQ, 18);
                c1Dq = new C1Dq((C4DX) ((C49Y) c41361rQ.A06.get()));
                c1Dq.A05(c30201ECu, "com.facebook.orca.ACTION_INBOX_BADGE_COUNT_UPDATED");
                c1Dq.A02().Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 442:
                AbstractC272018e.A05(49716);
                C118115h4 c118115h4 = (C118115h4) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 49717);
                c118115h4.A03();
                c118115h4.A02();
                C0M4 c0m47 = c118115h4.A03;
                if (((C118145h7) c0m47.get()).BX8()) {
                    C118115h4.A00((InterfaceC164607mT) c0m47.get(), c118115h4);
                }
                C0M4 c0m48 = c118115h4.A0A;
                if (((C118155h8) c0m48.get()).BX8()) {
                    C118115h4.A00((InterfaceC164607mT) c0m48.get(), c118115h4);
                }
                c118115h4.A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 443:
                AbstractC272018e.A05(164294);
                Context contextA002 = FbInjector.A00();
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                FbUserSession fbUserSessionA027 = ((C19p) C272118f.A01(66011)).A02();
                C48609NCd c48609NCd = (C48609NCd) C272118f.A01(131455);
                long jAxI3 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(36598365521056283L);
                C24750yX.A0G(fbUserSessionA027, 0);
                C24750yX.A0G(contextA002, 1);
                C24750yX.A0G(c48609NCd, 2);
                synchronized (FederatedAnalyticsWorker.LOCK) {
                    String strA00 = AbstractC44809L6o.A00(100);
                    C0M4 c0m49 = c48609NCd.A00;
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m49);
                    C28051Cd c28051Cd2 = C48609NCd.A01;
                    if (!fbSharedPreferencesA0Q.Ac7(C18N.A0S(c28051Cd2, strA00), false) || C18N.A0Q(c0m49).AxM(C18N.A0S(c28051Cd2, "background_job_frequency"), 0L) != jAxI3) {
                        C101784pC c101784pC = new C101784pC();
                        c101784pC.A02(C0RG.A01);
                        C101814pF c101814pF = new C101814pF(MessengerPapayaBatchFederatedAnalyticsWorker.class, TimeUnit.HOURS, jAxI3);
                        c101814pF.A00.A0B = c101784pC.A00();
                        C101904pO c101904pO = (C101904pO) c101814pF.A00();
                        C101914pP c101914pPA00 = C101914pP.A00(contextA002);
                        C24750yX.A0C(c101914pPA00);
                        C1E6.A0D(new C44883L9z(0), C4rV.A00(c101904pO, c101914pPA00, AbstractC44809L6o.A00(419)).A00);
                        C18N.A1I(C18P.A0V(c48609NCd.A00), C18N.A0S(c28051Cd2, strA00), true);
                        C48c c48cA0V = C18P.A0V(c0m49);
                        c48cA0V.CkB(C18N.A0S(c28051Cd2, "background_job_frequency"), jAxI3);
                        c48cA0V.commit();
                        c101904pO.A02.toString();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 444:
                AbstractC272018e.A05(131724);
                MessengerPapayaFADoubleLoggingBackgroundJob.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 445:
                AbstractC272018e.A05(164295);
                Context contextA003 = FbInjector.A00();
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                C48610NCe c48610NCe = (C48610NCe) C272118f.A01(131456);
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA082;
                long jAxI4 = mobileConfigUnsafeContext2.AxI(36598365520597529L);
                boolean zAc4 = mobileConfigUnsafeContext2.Ac4(2342159899757916029L);
                C24750yX.A0G(contextA003, 0);
                C24750yX.A0G(c48610NCe, 1);
                synchronized (com.facebook.papaya.client.engine.lightweight.FederatedAnalyticsWorker.LOCK) {
                    String strA002 = AbstractC44809L6o.A00(100);
                    C0M4 c0m410 = c48610NCe.A00;
                    FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m410);
                    C28051Cd c28051Cd3 = C48610NCe.A01;
                    if (!fbSharedPreferencesA0Q2.Ac7(C18N.A0S(c28051Cd3, strA002), false) || C18N.A0Q(c0m410).AxM(C18N.A0S(c28051Cd3, "background_job_frequency"), 0L) != jAxI4) {
                        C101784pC c101784pC2 = new C101784pC();
                        if (zAc4) {
                            c101784pC2.A07 = true;
                        }
                        c101784pC2.A02(C0RG.A01);
                        C101814pF c101814pF2 = new C101814pF(MessengerPapayaFederatedAnalyticsWorker.class, TimeUnit.HOURS, jAxI4);
                        c101814pF2.A00.A0B = c101784pC2.A00();
                        C101904pO c101904pO2 = (C101904pO) c101814pF2.A00();
                        C101914pP c101914pPA002 = C101914pP.A00(contextA003);
                        C24750yX.A0C(c101914pPA002);
                        C1E6.A0D(new C44883L9z(1), C4rV.A00(c101904pO2, c101914pPA002, AbstractC44809L6o.A00(418)).A00);
                        C18N.A1I(C18P.A0V(c48610NCe.A00), C18N.A0S(c28051Cd3, strA002), true);
                        C48c c48cA0V2 = C18P.A0V(c0m410);
                        c48cA0V2.CkB(C18N.A0S(c28051Cd3, "background_job_frequency"), jAxI4);
                        c48cA0V2.commit();
                        c101904pO2.A02.toString();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            default:
                A08(i);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1107:0x0c05 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:916:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x0a0f  */
    /* JADX WARN: Type inference failed for: r0v108, types: [com.facebook.prefs.shared.FbSharedPreferences] */
    /* JADX WARN: Type inference failed for: r4v85, types: [com.facebook.perf.startupstatemachine.StartupStateMachine] */
    /* JADX WARN: Type inference failed for: r5v11, types: [X.3cz, com.facebook.profilo.module.NotificationControls, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v25, types: [com.facebook.zero.LocalZeroTokenManagerReceiverRegistration] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.AbstractCollection, java.util.AbstractList, java.util.ArrayList, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A08(int i) throws C682139a {
        C78353kW c78353kW;
        Object[] objArr;
        String str;
        String str2;
        ScheduledExecutorService scheduledExecutorServiceA0z;
        Runnable runnableC28737Dfy;
        long j;
        ?? r5;
        C0OP c0opA00;
        File[] fileArrListFiles;
        ?? A0t;
        Buffer buffer;
        TreeSet treeSet;
        ?? EmptyList;
        File[] fileArrListFiles2;
        int length;
        boolean z;
        C1079755c c1079755c;
        C02P c02p;
        C21660s1 c21660s1;
        InterfaceC880948m interfaceC880948m;
        ZeroBalancePingController zeroBalancePingController;
        final int i2 = 1;
        switch (i) {
            case 446:
                AbstractC272018e.A05(164296);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (new Random().nextInt(100) < mobileConfigUnsafeContext.AxI(36598365517320723L)) {
                    FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                    C48270MyN c48270MyN = (C48270MyN) AbstractC272018e.A05(131953);
                    Host host = (Host) C1C7.A04(fbUserSessionA02, 131934);
                    String strBGD = mobileConfigUnsafeContext.BGD(36879840496387048L);
                    long jAxI = mobileConfigUnsafeContext.AxI(36598365519745559L);
                    Long lValueOf = Long.valueOf(jAxI);
                    if (!strBGD.isEmpty() && jAxI > 0) {
                        host.registerFeatures(strBGD, lValueOf.intValue());
                    }
                    c48270MyN.A00(fbUserSessionA02, host, mobileConfigUnsafeContext.BGD(36879840497173483L));
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 447:
                final DcpColdStartSynchronization dcpColdStartSynchronization = (DcpColdStartSynchronization) C272118f.A01(49420);
                C194959Hk c194959Hk = new C194959Hk("ALL_PRODUCTS", null, false);
                c194959Hk.A00 = true;
                C104794vW c104794vW = dcpColdStartSynchronization.A00;
                InterfaceC162697jC interfaceC162697jC = new InterfaceC162697jC() { // from class: X.NvB
                    @Override // p000X.InterfaceC162697jC
                    public final void CU3(MI9 mi9) {
                        int iOrdinal;
                        DcpColdStartSynchronization dcpColdStartSynchronization2 = dcpColdStartSynchronization;
                        if (mi9.isError || (iOrdinal = mi9.ordinal()) == 24 || iOrdinal == 23 || iOrdinal == 13) {
                            dcpColdStartSynchronization2.A00.onDestroy();
                        }
                    }
                };
                Activity activityA0D = (Activity) AnonymousClass039.A00(c104794vW.A00, Activity.class);
                if (activityA0D == null) {
                    activityA0D = ((C1GO) C273518x.A00(65725).A00.get()).A0D();
                }
                c104794vW.A01.DD3(activityA0D, c194959Hk, interfaceC162697jC);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 448:
                ?? r4 = (StartupStateMachine) C272118f.A01(16604);
                synchronized (r4) {
                    if (r4.A00 == 3) {
                        r4.A00 = 2;
                    }
                    if (r4.A02 == 3) {
                        r4.A02 = 2;
                    }
                    if (r4.A03 == 3) {
                        r4.A03 = 2;
                    }
                    int i3 = r4.A01;
                    zeroBalancePingController = r4;
                    if (i3 == 3) {
                        r4.A01 = 2;
                        zeroBalancePingController = r4;
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 449:
                ((PlatformLoggerInit) AbstractC272018e.A05(49421)).A00.A00(((C19p) C272118f.A01(66011)).A02(), "app_launch");
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 450:
                PrivacyFlowTriggerAppJob privacyFlowTriggerAppJob = (PrivacyFlowTriggerAppJob) C272118f.A01(49565);
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315009344873803L) || (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315009344939340L) && C96474fV.A03)) {
                    PrivacyFlowTriggerAppJob.A00(C18O.A0C().A02(), privacyFlowTriggerAppJob);
                    C96474fV.A03 = false;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 451:
                PrivacyFlowTriggerAppJob privacyFlowTriggerAppJob2 = (PrivacyFlowTriggerAppJob) C272118f.A01(49565);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315009344873803L)) {
                    PrivacyFlowTriggerAppJob.A00(((C19p) C272118f.A01(66011)).A02(), privacyFlowTriggerAppJob2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 452:
                ((PrivacyPermissionSnapshotsLoggerController) AbstractC272018e.A05(148570)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 453:
                PushInitializer pushInitializer = (PushInitializer) C272118f.A01(49643);
                synchronized (pushInitializer) {
                    if (!pushInitializer.A00) {
                        pushInitializer.A00 = true;
                        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
                        pushInitializer.A02();
                        pushInitializer.A01();
                        PushInitializer.A00(fbUserSessionA06, pushInitializer);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 454:
                ClientSubscriptionAutoSubscriber clientSubscriptionAutoSubscriber = (ClientSubscriptionAutoSubscriber) C272118f.A01(16737);
                C30203ECw c30203ECw = new C30203ECw(clientSubscriptionAutoSubscriber, ((C19p) C272118f.A01(66011)).A02(), 9);
                C1Dq c1Dq = new C1Dq((C4DX) clientSubscriptionAutoSubscriber.A03);
                c1Dq.A05(c30203ECw, "com.facebook.orca.login.AuthStateMachineMonitor.LOGIN_COMPLETE");
                c1Dq.A04(clientSubscriptionAutoSubscriber.A02);
                c1Dq.A02().Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 455:
                C1U1.A00((C1U1) ((C47U) C272118f.A01(16625)).A00);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 456:
                C272118f.A01(49613);
                Set setA0A = AbstractC272018e.A0A(MapboxConstants.ANIMATION_DURATION);
                C24750yX.A0C(setA0A);
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                quickPerformanceLogger.endAllMarkers((short) 630, true);
                quickPerformanceLogger.markEvent(46333953, "afterEndAllMarkers", 7);
                Iterator it = setA0A.iterator();
                while (it.hasNext()) {
                    ((InterfaceC162727jG) it.next()).CNV();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 457:
                QPLOnApplicationInit qPLOnApplicationInit = (QPLOnApplicationInit) C272118f.A01(49706);
                if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) qPLOnApplicationInit.A00.get())).Ac4(36313729444421191L)) {
                    C0M4 c0m4 = qPLOnApplicationInit.A01;
                    C18N.A0V(c0m4).markEvent(27803336, "app_init", 7);
                    C18N.A0V(c0m4).markerStart(820784828);
                    C18N.A0V(c0m4).markerEnd(820784828, (short) 2);
                }
                C18N.A0V(qPLOnApplicationInit.A01).markEvent(46342759, "app_init", 7);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 458:
                QplHealthCountersLifecycleJob qplHealthCountersLifecycleJob = (QplHealthCountersLifecycleJob) C272118f.A01(49435);
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = (QuickPerformanceLoggerGKs) qplHealthCountersLifecycleJob.A03.get();
                if (quickPerformanceLoggerGKs.enableHealthCounters()) {
                    DUV duv = qplHealthCountersLifecycleJob.A00;
                    if (duv == null) {
                        if (quickPerformanceLoggerGKs.getHealthCountersInitStage() == 3) {
                            C0M4 c0m42 = qplHealthCountersLifecycleJob.A02;
                            if (c0m42.get() instanceof C28781Gf) {
                                ((C28781Gf) c0m42.get()).A0a();
                            }
                        }
                        InterfaceC89454Ff interfaceC89454Ff = (InterfaceC89454Ff) qplHealthCountersLifecycleJob.A01.get();
                        long updatePeriodMs = quickPerformanceLoggerGKs.getUpdatePeriodMs();
                        C1RR c1rrA00 = C1FS.A00();
                        interfaceC89454Ff.getClass();
                        duv = new DUV(new C54499R8h(c1rrA00, new C63842us(interfaceC89454Ff, 12)), updatePeriodMs);
                        qplHealthCountersLifecycleJob.A00 = duv;
                        interfaceC89454Ff.D5x(duv);
                    }
                    InterfaceC880948m interfaceC880948m2 = duv.A00;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    duv.A00 = AbstractC42681u7.A02(null, null, new C22689App(duv, null, 22), duv.A04, 3);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 459:
                QplHealthCountersLifecycleJob qplHealthCountersLifecycleJob2 = (QplHealthCountersLifecycleJob) C272118f.A01(49435);
                if (qplHealthCountersLifecycleJob2.A00 != null) {
                    C0M4 c0m43 = qplHealthCountersLifecycleJob2.A03;
                    if ((!((QuickPerformanceLoggerGKs) c0m43.get()).enableHealthCounters() || !((QuickPerformanceLoggerGKs) c0m43.get()).enableHealthCountersBgUpdate()) && (interfaceC880948m = qplHealthCountersLifecycleJob2.A00.A00) != null) {
                        interfaceC880948m.ADv(null);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 460:
                synchronized (C272118f.A01(49201)) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 461:
                VoltronResourcePreloader voltronResourcePreloader = (VoltronResourcePreloader) C272118f.A01(49436);
                ((C19p) C272118f.A01(66011)).A02();
                voltronResourcePreloader.A00();
                voltronResourcePreloader.A01.get();
                Locale locale = Locale.getDefault();
                String strBGD2 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) voltronResourcePreloader.A02.get())).BGD(36886046721443485L);
                if (strBGD2 != null && Arrays.asList(strBGD2.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)).contains(locale.getLanguage())) {
                    ((C55132dK) voltronResourcePreloader.A00.get()).A01(locale);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 462:
                RtcVideoExpressionInitializer rtcVideoExpressionInitializer = (RtcVideoExpressionInitializer) AbstractC272018e.A05(49423);
                FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                if (!((FbUserSessionImpl) fbUserSessionA022).A04 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310533989728693L)) {
                    rtcVideoExpressionInitializer.A01.get();
                    if (C123995sc.A00() && ((C40531pn) ((C49W) C1C7.A04(fbUserSessionA022, 65713))).A00 == 0) {
                        rtcVideoExpressionInitializer.A00.execute(new AUC(fbUserSessionA022, (C175488Hc) C1C7.A04(fbUserSessionA022, 67691), rtcVideoExpressionInitializer));
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 463:
                final FbnsLiteInitializer fbnsLiteInitializer = (FbnsLiteInitializer) C272118f.A01(273);
                if (C19510oB.A04 != null && (c21660s1 = C19510oB.A04) != null) {
                    c21660s1.A07 = true;
                }
                if (fbnsLiteInitializer.A04.A03()) {
                    final FbUserSession fbUserSessionA023 = C18O.A0C().A02();
                    C18N.A14(fbnsLiteInitializer.A03).execute(new Runnable() { // from class: X.0Pz
                        public static final String __redex_internal_original_name = "FbnsLiteInitializer$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            fbnsLiteInitializer.A09(fbUserSessionA023);
                        }
                    });
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 464:
                BumpUpLogEndpointMobileConfigListener bumpUpLogEndpointMobileConfigListener = (BumpUpLogEndpointMobileConfigListener) C272118f.A01(274);
                ((C19p) C272118f.A01(66011)).A02();
                BumpUpLogEndpointMobileConfigListener.A01(bumpUpLogEndpointMobileConfigListener, ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36875077375099359L));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 465:
                IntentLoggerMobileConfigListener intentLoggerMobileConfigListener = (IntentLoggerMobileConfigListener) C272118f.A01(275);
                ((C19p) C272118f.A01(66011)).A02();
                IntentLoggerMobileConfigListener.A03();
                IntentLoggerMobileConfigListener.A01();
                IntentLoggerMobileConfigListener.A02();
                IntentLoggerMobileConfigListener.A04(intentLoggerMobileConfigListener);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 466:
                IntentSwitchOffMobileConfigDI intentSwitchOffMobileConfigDI = (IntentSwitchOffMobileConfigDI) C272118f.A01(7);
                ((C19p) C272118f.A01(66011)).A02();
                IntentSwitchOffMobileConfigDI.A01(intentSwitchOffMobileConfigDI, intentSwitchOffMobileConfigDI.A02(), intentSwitchOffMobileConfigDI.A03(), intentSwitchOffMobileConfigDI.A04());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 467:
                FBAppsAvailableSpaceMonitor fBAppsAvailableSpaceMonitor = (FBAppsAvailableSpaceMonitor) C272118f.A01(49425);
                ((C19p) C272118f.A01(66011)).A02();
                fBAppsAvailableSpaceMonitor.A00.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311921263710302L)) {
                    ((C4GL) fBAppsAvailableSpaceMonitor.A01.get()).A02(fBAppsAvailableSpaceMonitor);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 468:
                final PrewarmingJobsQueue prewarmingJobsQueue = (PrewarmingJobsQueue) C272118f.A01(49550);
                AtomicReference atomicReference = prewarmingJobsQueue.A08;
                if (atomicReference.get() == null) {
                    InterfaceC165407nu interfaceC165407nu = new InterfaceC165407nu() { // from class: X.4fb
                        @Override // p000X.InterfaceC165407nu
                        public void CYV(C4N1 c4n1) {
                            PrewarmingJobsQueue prewarmingJobsQueue2 = prewarmingJobsQueue;
                            synchronized (prewarmingJobsQueue2.A05) {
                                prewarmingJobsQueue2.A04(c4n1);
                                C06A c06a = prewarmingJobsQueue2.A01;
                                c06a.put(c4n1, Integer.valueOf(((Integer) c06a.getOrDefault(c4n1, 0)).intValue() + 1));
                            }
                        }

                        @Override // p000X.InterfaceC165407nu
                        public void CYk(C4N1 c4n1) {
                            PrewarmingJobsQueue prewarmingJobsQueue2 = prewarmingJobsQueue;
                            synchronized (prewarmingJobsQueue2.A05) {
                                C06A c06a = prewarmingJobsQueue2.A01;
                                int iIntValue = ((Integer) c06a.getOrDefault(c4n1, 1)).intValue() - 1;
                                if (iIntValue == 0) {
                                    c06a.remove(c4n1);
                                } else {
                                    c06a.put(c4n1, Integer.valueOf(iIntValue));
                                }
                            }
                        }
                    };
                    if (C1GT.A00(atomicReference, null, interfaceC165407nu)) {
                        ((C96114ek) prewarmingJobsQueue.A03.get()).A05(interfaceC165407nu);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 469:
                PrewarmingJobsQueue prewarmingJobsQueue2 = (PrewarmingJobsQueue) C272118f.A01(49550);
                if (prewarmingJobsQueue2.A07.compareAndSet(false, true)) {
                    PrewarmingJobsQueue.A02(prewarmingJobsQueue2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 470:
                PrewarmingJobsQueue prewarmingJobsQueue3 = (PrewarmingJobsQueue) C272118f.A01(49550);
                if (prewarmingJobsQueue3.A07.compareAndSet(true, false)) {
                    PrewarmingJobsQueue.A00(prewarmingJobsQueue3);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 471:
                ((SyncInitializer) C272118f.A01(49568)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 472:
                SyncInitializer syncInitializer = (SyncInitializer) C272118f.A01(49568);
                FbUserSession fbUserSessionA024 = ((C19p) C272118f.A01(66011)).A02();
                syncInitializer.A01();
                if (((C96624fn) syncInitializer.A07.get()).A00()) {
                    for (C79a c79a : syncInitializer.A0B) {
                        if (c79a.isEnabled()) {
                            c79a.ARq(fbUserSessionA024, EnumC96604fl.NORMAL);
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 473:
                AppNetSessionIdLogger appNetSessionIdLogger = (AppNetSessionIdLogger) C272118f.A01(49707);
                synchronized (appNetSessionIdLogger) {
                    SessionIdGenerator sessionIdGenerator = (SessionIdGenerator) appNetSessionIdLogger.A01.get();
                    sessionIdGenerator.sessionIdListeners.add(appNetSessionIdLogger);
                    C59372mQ c59372mQ = sessionIdGenerator.latestSessionId;
                    if (c59372mQ != null) {
                        appNetSessionIdLogger.A00(c59372mQ);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 474:
                ((FileCacheDelayedWorkerScheduler) C272118f.A01(49597)).A00.A01(FileCacheDelayedWorker.class, 86400L);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 475:
                NativeXAnalyticsLowPriorityInit nativeXAnalyticsLowPriorityInit = (NativeXAnalyticsLowPriorityInit) C272118f.A01(49600);
                InterfaceC873644t interfaceC873644t = nativeXAnalyticsLowPriorityInit.A02;
                if (interfaceC873644t instanceof NativeXAnalyticsProvider) {
                    NativeXAnalyticsProvider nativeXAnalyticsProvider = (NativeXAnalyticsProvider) interfaceC873644t;
                    XAnalyticsNative xAnalyticsNative = nativeXAnalyticsProvider.A03;
                    xAnalyticsNative.updateMultibatchSize(0);
                    xAnalyticsNative.updateTigonInstance(null, nativeXAnalyticsLowPriorityInit.A00.AqX().build().getHost(), nativeXAnalyticsLowPriorityInit.A01);
                    xAnalyticsNative.resumeUploading(nativeXAnalyticsProvider.A04);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 476:
                NativeXAnalyticsProvider nativeXAnalyticsProvider2 = (NativeXAnalyticsProvider) C272118f.A01(49601);
                nativeXAnalyticsProvider2.A00 = nativeXAnalyticsProvider2.A05.scheduleAtFixedRate(new HBY(nativeXAnalyticsProvider2), LocationComponentOptions.STALE_STATE_DELAY_MS, 180000L, TimeUnit.MILLISECONDS);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 477:
                NativeXAnalyticsProvider nativeXAnalyticsProvider3 = (NativeXAnalyticsProvider) C272118f.A01(49601);
                nativeXAnalyticsProvider3.A03.flush();
                ScheduledFuture scheduledFuture = nativeXAnalyticsProvider3.A00;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 478:
                r5 = (LocalZeroTokenManagerReceiverRegistration) C272118f.A01(49437);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168734501722858L)) {
                    C41771sF c41771sF = (C41771sF) r5.A01.get();
                    synchronized (r5) {
                        if (r5.A00) {
                            ((C59282m8) r5.A03.get()).A01(fbUserSessionA062, "enter_app_with_pending_token_fetch");
                            r5.A00 = false;
                        } else {
                            c41771sF.A0I();
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 479:
                ((ZeroInterstitialEligibilityManager) C272118f.A01(49438)).A02(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, "app_foreground", null);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 480:
            case 481:
                C272118f.A01(49438);
                String str3 = ZeroInterstitialEligibilityManager.A0J;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 482:
                ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) C272118f.A01(49602);
                try {
                    ((C19p) C272118f.A01(66011)).A02();
                    ZeroCmsUtil.A00(zeroCmsUtil);
                    ((C41771sF) zeroCmsUtil.A0A.get()).A0M(new C36503HVx(zeroCmsUtil, 1));
                    ZeroCmsUtil.A00(zeroCmsUtil);
                } catch (RuntimeException unused) {
                    C18N.A0I(zeroCmsUtil.A08).DBI("ZeroCmsUtil", "zero cms init causes runtime exception");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 483:
                AppStateListener appStateListener = (AppStateListener) C272118f.A01(16704);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168734501722858L)) {
                    ZeroSDKServiceProvider zeroSDKServiceProvider = (ZeroSDKServiceProvider) appStateListener.A00.get();
                    zeroSDKServiceProvider.A02();
                    FbUserSession fbUserSessionA0L = AbstractC93754aD.A0L();
                    C55Z c55z = (C55Z) zeroSDKServiceProvider.A02.get();
                    if (!C55Z.A00(c55z)) {
                        C0M4 c0m44 = c55z.A00.A00;
                        if (c0m44.get() != null) {
                            C1079655a c1079655a = (C1079655a) c0m44.get();
                            if (C18N.A1X(AbstractC93764aE.A0K(), 2342168734501722858L) && ((InterfaceC76493fQ) c1079655a.A08.get()).D7d()) {
                                c1079655a.A03(C0RG.A00);
                            }
                        }
                    }
                    C50e c50e = (C50e) zeroSDKServiceProvider.A03.get();
                    if (!c50e.A0H() && ((c02p = (c1079755c = (C1079755c) c50e.A03.get()).A02) == C02P.A0D || c02p == C02P.A0Q)) {
                        synchronized (c1079755c) {
                            if (c1079755c.A01) {
                                c1079755c.A01 = false;
                                C110765Hj c110765Hj = (C110765Hj) C272118f.A01(131185);
                                C110845Hr c110845Hr = c1079755c.A00;
                                if (c110845Hr != null) {
                                    c110845Hr.A01(fbUserSessionA0L, c110765Hj);
                                }
                            }
                        }
                    }
                    InterfaceC78003jp interfaceC78003jp = zeroSDKServiceProvider.A00;
                    if (interfaceC78003jp != null) {
                        interfaceC78003jp.AOu(new C56646SNd());
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 484:
                AppStateListener appStateListener2 = (AppStateListener) C272118f.A01(16704);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168734501722858L)) {
                    ZeroSDKServiceProvider zeroSDKServiceProvider2 = (ZeroSDKServiceProvider) appStateListener2.A00.get();
                    synchronized (zeroSDKServiceProvider2) {
                        if (zeroSDKServiceProvider2.A01) {
                            zeroSDKServiceProvider2.A08.add(new C56645SNc());
                        } else {
                            InterfaceC78003jp interfaceC78003jp2 = zeroSDKServiceProvider2.A00;
                            if (interfaceC78003jp2 != null) {
                                interfaceC78003jp2.AOu(new C56645SNc());
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 485:
                ((AppStateListener) C272118f.A01(16704)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 486:
                AppStateListener appStateListener3 = (AppStateListener) C272118f.A01(16704);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168734501722858L)) {
                    ZeroSDKServiceProvider zeroSDKServiceProvider3 = (ZeroSDKServiceProvider) appStateListener3.A00.get();
                    FbUserSession fbUserSessionA0L2 = AbstractC93754aD.A0L();
                    ZeroSDKServiceProvider.A00(fbUserSessionA0L2, zeroSDKServiceProvider3);
                    InterfaceC78003jp interfaceC78003jp3 = zeroSDKServiceProvider3.A00;
                    if (interfaceC78003jp3 != null) {
                        interfaceC78003jp3.AOu(new C56647SNe());
                    }
                    C50e c50e2 = (C50e) zeroSDKServiceProvider3.A03.get();
                    C50e.A04(fbUserSessionA0L2, c50e2);
                    if (!c50e2.A0H()) {
                        C157827ag c157827ag = (C157827ag) c50e2.A02.get();
                        synchronized (c157827ag) {
                            if (AbstractC93754aD.A1W(c157827ag.A00) && AbstractC93734aB.A0t(c157827ag.A01).A05("enable_logged_in_headers")) {
                                synchronized (C157827ag.class) {
                                    synchronized (C157827ag.A04) {
                                        C02P c02p2 = C157827ag.A03;
                                        if (c02p2 != C02P.A0D) {
                                            z = false;
                                            if (c02p2 == C02P.A0Q) {
                                            }
                                        }
                                        z = true;
                                    }
                                }
                                if (z) {
                                    ((C110765Hj) c157827ag.A02.get()).A00.A06("on_user_login");
                                }
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 487:
                AppStateListener appStateListener4 = (AppStateListener) C272118f.A01(16704);
                FbUserSession fbUserSessionA025 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342168734501722858L)) {
                    ZeroSDKServiceProvider zeroSDKServiceProvider4 = (ZeroSDKServiceProvider) appStateListener4.A00.get();
                    ZeroSDKServiceProvider.A00(fbUserSessionA025, zeroSDKServiceProvider4);
                    InterfaceC78003jp interfaceC78003jp4 = zeroSDKServiceProvider4.A00;
                    if (interfaceC78003jp4 != null) {
                        interfaceC78003jp4.AOu(new C56648SNf());
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 488:
                ((ZeroSDKServiceProvider) C272118f.A01(16582)).A02();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 489:
                ZeroBalancePingController zeroBalancePingController2 = (ZeroBalancePingController) C272118f.A01(16825);
                synchronized (zeroBalancePingController2) {
                    boolean zA1X = C18N.A1X((InterfaceC90164Io) zeroBalancePingController2.A0B.get(), 36311277021367258L);
                    zeroBalancePingController = zeroBalancePingController2;
                    if (zA1X) {
                        String strA01 = ZeroBalancePingController.A01(zeroBalancePingController2);
                        ((InterfaceC76283et) ((strA01.hashCode() == 203206891 && strA01.equals(C18M.A00(579))) ? zeroBalancePingController2.A0H : zeroBalancePingController2.A0G).get()).AE1();
                        zeroBalancePingController = zeroBalancePingController2;
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 490:
                ZeroPaidPingManager zeroPaidPingManager = (ZeroPaidPingManager) C272118f.A01(49646);
                synchronized (zeroPaidPingManager) {
                    if (zeroPaidPingManager.A00 != null) {
                        C18O.A0C().A02();
                        zeroPaidPingManager.A00.A03();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 491:
                BreakpadDumpProcessJob breakpadDumpProcessJob = (BreakpadDumpProcessJob) AbstractC272018e.A05(49708);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314219070693541L) && C01l.A06()) {
                    final C3M6 c3m6 = (C3M6) breakpadDumpProcessJob.A00.get();
                    File fileA00 = C3M6.A00(c3m6);
                    if (fileA00 == null) {
                        EmptyList = Collections.emptyList();
                        if (!EmptyList.isEmpty()) {
                            C01l.A00();
                            if (C055401p.A0C == null) {
                                C18960nH.A04(BreakpadDumpProcessJob.class, "TraceControl is not initialized");
                            } else {
                                Iterator it2 = EmptyList.iterator();
                                while (it2.hasNext()) {
                                    if (C0z0.A00((File) it2.next(), "native_crash", new String[0], false) == null) {
                                        C18960nH.A0E("BreakpadDumpProcessJob", "Trace buffer file processing failed");
                                    }
                                }
                            }
                        }
                    } else {
                        File fileA002 = C3M6.A00(c3m6);
                        if (fileA002 != null && (fileArrListFiles2 = fileA002.listFiles(new FilenameFilter(c3m6, i2) { // from class: X.3Vh

                            /* renamed from: $t */
                            public final int f331$t;
                            public final Object A00;

                            {
                                this.f331$t = i2;
                                this.A00 = c3m6;
                            }

                            @Override // java.io.FilenameFilter
                            public boolean accept(File file, String str4) {
                                int i4 = this.f331$t;
                                boolean zEndsWith = str4.endsWith("_tmp");
                                return i4 == 0 ? !zEndsWith : zEndsWith;
                            }
                        })) != null && (length = fileArrListFiles2.length) >= 2) {
                            Arrays.sort(fileArrListFiles2, C3M6.A02);
                            int i4 = 1;
                            do {
                                fileArrListFiles2[i4].delete();
                                i4++;
                            } while (i4 < length);
                        }
                        EmptyList = AnonymousClass001.A0t();
                        final int i5 = 0;
                        File[] fileArrListFiles3 = fileA00.listFiles(new FilenameFilter(c3m6, i5) { // from class: X.3Vh

                            /* renamed from: $t */
                            public final int f331$t;
                            public final Object A00;

                            {
                                this.f331$t = i5;
                                this.A00 = c3m6;
                            }

                            @Override // java.io.FilenameFilter
                            public boolean accept(File file, String str4) {
                                int i42 = this.f331$t;
                                boolean zEndsWith = str4.endsWith("_tmp");
                                return i42 == 0 ? !zEndsWith : zEndsWith;
                            }
                        });
                        if (fileArrListFiles3 != null) {
                            for (File file : fileArrListFiles3) {
                                if (!file.getName().endsWith(".pdmp") || file.length() == 0) {
                                    file.delete();
                                } else {
                                    EmptyList.add(file);
                                }
                            }
                            if (EmptyList.size() > 5) {
                                Collections.sort(EmptyList, C3M6.A02);
                                while (EmptyList.size() > 5) {
                                    int size = EmptyList.size() - 1;
                                    ((File) EmptyList.get(size)).delete();
                                    EmptyList.remove(size);
                                }
                            }
                        }
                        if (!EmptyList.isEmpty()) {
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 492:
                BlackBoxAppStateAwareManager blackBoxAppStateAwareManager = (BlackBoxAppStateAwareManager) C272118f.A01(16623);
                if (C01l.A06()) {
                    blackBoxAppStateAwareManager.A02 = false;
                    if (blackBoxAppStateAwareManager.A01 == null) {
                        C01Z.A01().A05(C18M.A00(272), "Start on app going into foreground");
                        AbstractC055901z.A08();
                    } else {
                        blackBoxAppStateAwareManager.A01.A09.setForegroundState(true);
                    }
                    ((QuickPerformanceLogger) blackBoxAppStateAwareManager.A00.get()).markEvent(8136209, "fg", 7);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 493:
                BlackBoxAppStateAwareManager blackBoxAppStateAwareManager2 = (BlackBoxAppStateAwareManager) C272118f.A01(16623);
                if (C01l.A06()) {
                    C18N.A0V(blackBoxAppStateAwareManager2.A00).markEvent(8136209, "bg", 7);
                    if (!blackBoxAppStateAwareManager2.A02) {
                        blackBoxAppStateAwareManager2.A02 = true;
                        TraceContext traceContext = blackBoxAppStateAwareManager2.A01;
                        if (traceContext != null) {
                            traceContext.A09.setForegroundState(false);
                            if (traceContext.A08.A02("trace_config.should_pause_in_background", false)) {
                                C01Z.A01().A05(C18M.A00(272), "Abort on app going into background");
                                AbstractC055901z.A05();
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 494:
                AbstractC272018e.A05(49709);
                if (C01l.A06()) {
                    synchronized (AnonymousClass020.class) {
                        if (AnonymousClass020.A01 && (treeSet = AnonymousClass020.A00) != null) {
                            Iterator it3 = treeSet.iterator();
                            while (it3.hasNext()) {
                                C24720yU c24720yU = (C24720yU) it3.next();
                                AnonymousClass020.A00(null, c24720yU.A00, c24720yU.A01, c24720yU.A02);
                            }
                            treeSet.clear();
                        }
                    }
                    C01l c01lA00 = C01l.A00();
                    C055401p c055401p = C055401p.A0C;
                    try {
                        File file2 = new C055301o(c01lA00.A03.A04).A00;
                        if (file2.isDirectory() && file2.exists() && (fileArrListFiles = file2.listFiles()) != null) {
                            if (c055401p == null) {
                                A0t = Collections.emptyList();
                            } else {
                                A0t = AnonymousClass001.A0t();
                                for (TraceContext traceContext2 : c055401p.A0B()) {
                                    if ((traceContext2.A03 & 2) != 0 && (buffer = traceContext2.A09) != null) {
                                        String filePath = buffer.getFilePath();
                                        if (filePath != null) {
                                            A0t.add(filePath);
                                        }
                                        String memoryMappingFilePath = buffer.getMemoryMappingFilePath();
                                        if (memoryMappingFilePath != null) {
                                            A0t.add(memoryMappingFilePath);
                                        }
                                        String localSymbolsFilePath = buffer.getLocalSymbolsFilePath();
                                        if (localSymbolsFilePath != null) {
                                            A0t.add(localSymbolsFilePath);
                                        }
                                    }
                                }
                            }
                            for (File file3 : fileArrListFiles) {
                                if (!A0t.contains(file3.getCanonicalPath())) {
                                    synchronized (C055301o.A01) {
                                        if (file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                }
                            }
                        }
                    } catch (IOException e) {
                        C18960nH.A0H("Profilo/MmapProcessing", "Exception during mmap file cleanup", e);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 495:
                ((AfterColdStartInitializer) C272118f.A01(49710)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 496:
            case 497:
                AfterColdStartInitializer afterColdStartInitializer = (AfterColdStartInitializer) C272118f.A01(49710);
                if (C01l.A06()) {
                    ((C82153rZ) afterColdStartInitializer.A00.get()).A01();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 498:
                r5 = (NotificationControls) C272118f.A01(16624);
                synchronized (r5) {
                    if (C01l.A06()) {
                        C24790yb c24790yb = C0OP.A00().A00;
                        C0M4 c0m45 = r5.A09;
                        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m45);
                        C28051Cd c28051Cd = AbstractC104914vy.A02;
                        boolean z2 = false;
                        boolean zAc7 = fbSharedPreferencesA0Q.Ac7(c28051Cd, false);
                        if (c24790yb != null) {
                            r5.Bwz(c24790yb);
                        } else {
                            if (zAc7) {
                                r5.onSharedPreferenceChanged(C18N.A0Q(c0m45), c28051Cd);
                            }
                            NotificationControls.A01(r5, z2);
                            c0opA00 = C0OP.A00();
                            synchronized (c0opA00) {
                                ArrayList arrayListA0u = c0opA00.A01 == null ? AnonymousClass001.A0u(1) : AnonymousClass001.A0u(c0opA00.A01.size() + 1);
                                if (c0opA00.A01 != null) {
                                    arrayListA0u.addAll(c0opA00.A01);
                                }
                                arrayListA0u.add(r5);
                                c0opA00.A01 = arrayListA0u;
                            }
                            C18N.A0Q(c0m45).CmX(r5, c28051Cd);
                        }
                        z2 = true;
                        NotificationControls.A01(r5, z2);
                        c0opA00 = C0OP.A00();
                        synchronized (c0opA00) {
                        }
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 499:
                ((IGGalleryCardForegroundedAppJob) C272118f.A01(213003)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 500:
                C272118f.A01(213004);
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                AbstractC29061Hl.A06(C1BN.A06(interfaceC90234Iy3), 164041);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340516419016027L) && C18N.A1X(C1CO.A03(), 72340516419999076L)) {
                    C272118f.A01(213000);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 501:
                final InfiniteRetroactiveBackupsStartupJob infiniteRetroactiveBackupsStartupJob = (InfiniteRetroactiveBackupsStartupJob) AbstractC272018e.A05(67217);
                InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) infiniteRetroactiveBackupsStartupJob.A02.A00.get()).A06();
                C1DO c1do = C1DO.A07;
                C24750yX.A0D(c1do);
                if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 36315726624532590L)) {
                    scheduledExecutorServiceA0z = AbstractC93754aD.A0z(infiniteRetroactiveBackupsStartupJob.A03);
                    runnableC28737Dfy = new Runnable() { // from class: X.55q
                        public static final String __redex_internal_original_name = "InfiniteRetroactiveBackupsStartupJob$runIrbAppStartupLogic$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            InfiniteRetroactiveBackupsStartupJob infiniteRetroactiveBackupsStartupJob2 = infiniteRetroactiveBackupsStartupJob;
                            Object obj = infiniteRetroactiveBackupsStartupJob2.A00.A00.get();
                            Integer num = C0RG.A00;
                            AbstractC42681u7.A02(null, null, new C8q5(obj, null, 9), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
                            AbstractC42681u7.A02(null, null, new C8q5(infiniteRetroactiveBackupsStartupJob2, null, 8), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
                        }
                    };
                    j = 1;
                    scheduledExecutorServiceA0z.schedule(runnableC28737Dfy, j, TimeUnit.SECONDS);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 502:
                AbstractC42681u7.A02(null, null, new C22448Alo(AbstractC272018e.A05(82325), null, 24), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 503:
                FBMMessageExpirationNUXToggleStateSync fBMMessageExpirationNUXToggleStateSync = (FBMMessageExpirationNUXToggleStateSync) AbstractC272018e.A05(83195);
                C34402GPq c34402GPq = (C34402GPq) fBMMessageExpirationNUXToggleStateSync.A03.A00.get();
                Context contextA002 = FbInjector.A00();
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
                FbUserSession fbUserSession4 = C19p.A07;
                C1BN.A06(interfaceC90234Iy4);
                C28061Ce c28061CeA00 = C34402GPq.A00(c34402GPq, C34402GPq.A0B, "readMessageExpirationNUXAcceptedValue");
                if (c28061CeA00 != null && C273418w.A0B(c34402GPq.A00).Ac7(c28061CeA00, false)) {
                    CZS czs = (CZS) C273418w.A0D(fBMMessageExpirationNUXToggleStateSync.A02);
                    if (C273418w.A0B(czs.A01).AcA(AbstractC93754aD.A0a(czs.A04, C1DM.A6r)) == TriState.UNSET && ((C22L) C273418w.A0D(fBMMessageExpirationNUXToggleStateSync.A01)).A01()) {
                        ((CZS) C273418w.A0D(fBMMessageExpirationNUXToggleStateSync.A02)).A03(true);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 504:
                MessageExpirationHandler messageExpirationHandler = (MessageExpirationHandler) AbstractC272018e.A05(83196);
                FbUserSession fbUserSessionA026 = ((C19p) C272118f.A01(66011)).A02();
                scheduledExecutorServiceA0z = (ScheduledExecutorService) messageExpirationHandler.A05.A00.get();
                runnableC28737Dfy = new RunnableC59659Tup(fbUserSessionA026, messageExpirationHandler);
                j = 5;
                scheduledExecutorServiceA0z.schedule(runnableC28737Dfy, j, TimeUnit.SECONDS);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 505:
                MessageExpirationHandler messageExpirationHandler2 = (MessageExpirationHandler) AbstractC272018e.A05(83196);
                FbUserSession fbUserSessionA027 = ((C19p) C272118f.A01(66011)).A02();
                scheduledExecutorServiceA0z = (ScheduledExecutorService) messageExpirationHandler2.A05.A00.get();
                runnableC28737Dfy = new RunnableC28737Dfy(fbUserSessionA027, messageExpirationHandler2);
                j = 5;
                scheduledExecutorServiceA0z.schedule(runnableC28737Dfy, j, TimeUnit.SECONDS);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 506:
                StorageManagementAppJob storageManagementAppJob = (StorageManagementAppJob) AbstractC272018e.A05(68793);
                C272118f.A01(66081);
                C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323852682941191L)) {
                    scheduledExecutorServiceA0z = (ScheduledExecutorService) storageManagementAppJob.A00.A00.get();
                    runnableC28737Dfy = new Runnable() { // from class: X.5Xk
                        public static final String __redex_internal_original_name = "StorageManagementAppJob$runStorageUpsellBannerLogic$1";

                        /* JADX WARN: Removed duplicated region for block: B:25:0x017a  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            boolean zAc72;
                            C22M c22m = (C22M) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 68189);
                            C0M4 c0m46 = c22m.A06.A00;
                            c0m46.get();
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323852682285826L)) {
                                c0m46.get();
                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323852682941191L) || C24750yX.areEqual(((C462121l) c22m.A01.A00.get()).A03(), true)) {
                                    zAc72 = false;
                                } else {
                                    double dA01 = ((C119605kR) c22m.A03.A00.get()).A01();
                                    c0m46.get();
                                    if (dA01 < ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37168277613118201L) * 1.0E9d) {
                                        long jA0B = C18N.A0B(C1CO.A09(c0m46), 36605327660293721L) * 3600000;
                                        FbSharedPreferences fbSharedPreferencesA01 = C22M.A01(c22m);
                                        C28061Ce c28061Ce = C1DM.A7h;
                                        long jAxM = fbSharedPreferencesA01.AxM(AbstractC462821t.A01(C22M.A00(c22m), c28061Ce), 0L);
                                        C0M4 c0m47 = c22m.A02.A00;
                                        if (C18P.A0F(c0m47) - jAxM >= jA0B) {
                                            C273418w.A0J(c22m.A04, new C22478AmI(c22m, 3), ((CWL) C273418w.A0D(c22m.A05)).A00(C22M.A09));
                                            long jA0F = C18P.A0F(c0m47);
                                            C48c c48cEdit = C22M.A01(c22m).edit();
                                            c48cEdit.CkB(AbstractC462821t.A01(C22M.A00(c22m), c28061Ce), jA0F);
                                            c48cEdit.commitImmediately();
                                        }
                                        if (C22M.A01(c22m).AxM(AbstractC462821t.A01(C22M.A00(c22m), C1DM.A7d), 0L) >= C18N.A0B(C1CO.A09(c0m46), 36605327660228184L) * 1000000 && !c22m.A04()) {
                                            FbSharedPreferences fbSharedPreferencesA012 = C22M.A01(c22m);
                                            C28061Ce c28061Ce2 = C1DM.A7e;
                                            long jAxM2 = fbSharedPreferencesA012.AxM(AbstractC462821t.A01(C22M.A00(c22m), c28061Ce2), 0L);
                                            if (jAxM2 <= 0 || C18P.A0F(c0m47) >= jAxM2 + (C18N.A0B(C1CO.A09(c0m46), 36605327659769429L) * 1000)) {
                                                long jA0F2 = C18P.A0F(c0m47);
                                                C48c c48cEdit2 = C22M.A01(c22m).edit();
                                                c48cEdit2.CkB(AbstractC462821t.A01(C22M.A00(c22m), c28061Ce2), jA0F2);
                                                c48cEdit2.commitImmediately();
                                                zAc72 = true;
                                            } else {
                                                zAc72 = C22M.A01(c22m).Ac7(AbstractC462821t.A01(C22M.A00(c22m), C1DM.A7f), false);
                                            }
                                        }
                                    }
                                }
                            }
                            c22m.A03(zAc72);
                        }
                    };
                    j = 1;
                    scheduledExecutorServiceA0z.schedule(runnableC28737Dfy, j, TimeUnit.SECONDS);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 507:
                NotesAnimatedEmoji notesAnimatedEmoji = (NotesAnimatedEmoji) C272118f.A01(68417);
                notesAnimatedEmoji.A00 = true;
                List list = notesAnimatedEmoji.A04;
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    Runnable runnable = (Runnable) ((Reference) it4.next()).get();
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                list.clear();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 508:
                ((QpClientMetadataAppJob) C272118f.A01(131694)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 509:
                AbstractC272018e.A05(148111);
                c78353kW = C78343kV.A03;
                objArr = new Object[0];
                str = "PregenerateSdpAppJob";
                str2 = "Initializing PregenerateSdp for logged in app start";
                c78353kW.A05(str, str2, objArr);
                PregenerateSdpWrapper.A01.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 510:
                AbstractC272018e.A05(148111);
                c78353kW = C78343kV.A03;
                objArr = new Object[0];
                str = "PregenerateSdpAppJob";
                str2 = "Initializing PregenerateSdp on login";
                c78353kW.A05(str, str2, objArr);
                PregenerateSdpWrapper.A01.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 511:
                MessengerAccountCustomDataListener messengerAccountCustomDataListener = (MessengerAccountCustomDataListener) C272118f.A01(49711);
                if (((Boolean) AbstractC272018e.A05(66281)).booleanValue()) {
                    C18N.A0Q(messengerAccountCustomDataListener.A04).CmX(messengerAccountCustomDataListener.A06, C1DM.A7S);
                }
                MessengerAccountCustomDataListener.A00(messengerAccountCustomDataListener);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:722:0x0d4f, code lost:
    
        if (p000X.C24750yX.areEqual(r1 != null ? r1.A17 : null, com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt.CAMERA_ID_FRONT) != false) goto L726;
     */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x054a A[Catch: all -> 0x0569, TryCatch #7 {, blocks: (B:561:0x04f7, B:563:0x04fd, B:565:0x0506, B:567:0x0518, B:569:0x0522, B:579:0x0565, B:576:0x054e, B:578:0x0558, B:571:0x052e, B:574:0x054a, B:573:0x0541), top: B:910:0x04f7, inners: #1, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0558 A[Catch: all -> 0x0569, TryCatch #7 {, blocks: (B:561:0x04f7, B:563:0x04fd, B:565:0x0506, B:567:0x0518, B:569:0x0522, B:579:0x0565, B:576:0x054e, B:578:0x0558, B:571:0x052e, B:574:0x054a, B:573:0x0541), top: B:910:0x04f7, inners: #1, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:743:0x0e3e  */
    /* JADX WARN: Removed duplicated region for block: B:777:0x0fc6  */
    /* JADX WARN: Removed duplicated region for block: B:891:0x1402  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A09(int i) throws Throwable {
        C48c c48cEdit;
        C28051Cd c28051Cd;
        C273418w c273418w;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxCallback c49638Nry;
        C1IT c1it;
        C1I7 c1i7;
        String str;
        C1IR c1irA01;
        String str2;
        IMqttBypassClientHolder iMqttBypassClientHolder;
        AtomicBoolean atomicBoolean;
        MessengerPerUserMsysMailbox messengerPerUserMsysMailbox;
        int i2;
        String str3;
        InterfaceC88924Cq interfaceC88924CqA08;
        long j;
        Executor executor;
        Runnable runnableC35986HAg;
        C95754e3 c95754e3;
        String str4;
        String str5;
        C273418w c273418w2;
        M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob;
        C95444dW c95444dWA04;
        String str6;
        C95624dp c95624dpA00;
        Function2 function2;
        Function1 function1;
        MuteStatusCleanUpAppJob muteStatusCleanUpAppJob;
        MailboxFeature mailboxFeature;
        long jA0B;
        int i3;
        ThreadKey threadKey;
        byte[] resourceToMemory;
        List list;
        Iterator it;
        C1Dq c1Dq;
        String str7;
        InterfaceC09450Kv c30203ECw;
        C4d4 c4d4;
        String str8;
        Context applicationContext;
        switch (i) {
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                C272118f.A01(68702);
                FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                C272118f.A01(68701);
                C24750yX.A0G(fbUserSessionA02, 0);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378186356015834999L)) {
                    interfaceC88924CqA08 = C1CO.A03();
                    j = 72343346802075510L;
                    ((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 128:
            case 129:
                AbstractC272018e.A05(99509);
                C95174cw c95174cw = (C95174cw) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 99508);
                if (((C1GO) c95174cw.A03.A00.get()).A0D() != null) {
                    MailboxFeature mailboxFeature2 = (MailboxFeature) AbstractC29061Hl.A06(c95174cw.A02, 69476);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm2, new C22414AlE(mailboxFeature2, mailboxFutureImplA04, 1), false);
                    mailboxFutureImplA04.addResultCallback(new ED3(c95174cw, 3));
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 130:
                AbstractC272018e.A05(99509);
                C95174cw c95174cw2 = (C95174cw) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 99508);
                if (c95174cw2.A06) {
                    C95214d3 c95214d3 = ((G0E) C273418w.A0D(c95174cw2.A04)).A00;
                    if (c95214d3 == null) {
                        str8 = "graphServiceObserverHolder";
                        C24750yX.A0O(str8);
                        throw C0RU.createAndThrow();
                    }
                    c95214d3.A0E("msg_fc_daily_time_limits");
                    c95174cw2.A01.removeCallbacksAndMessages(null);
                    c95174cw2.A07 = false;
                }
                c95174cw2.A00 = 0;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 131:
            case 132:
                C272118f.A01(69502);
                C95204d1 c95204d1 = (C95204d1) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 69501);
                Activity activityA0D = ((C1GO) c95204d1.A01.A00.get()).A0D();
                if (activityA0D != null && (applicationContext = activityA0D.getApplicationContext()) != null) {
                    C110205El c110205El = (C110205El) C273418w.A0D(c95204d1.A04);
                    FbUserSession fbUserSession = c95204d1.A00;
                    C24750yX.A0G(fbUserSession, 1);
                    C95214d3 c95214d32 = (C95214d3) AbstractC272018e.A07(applicationContext, 49455);
                    c110205El.A00 = c95214d32;
                    str8 = "graphServiceObserverHolder";
                    if (c95214d32 != null) {
                        if (!c95214d32.A0F("msg_fc_scheduled_breaks_supervision_status")) {
                            C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C110215Em.class, null, "MessengerSupervisionQuery", null, "fbandroid", null, -317232129, 0, 1789299016L, 1789299016L, false, true));
                            ((AbstractC91064Mx) c84793wtA0F).A03 = 0L;
                            c84793wtA0F.A04 = 0L;
                            c84793wtA0F.A0K = true;
                            C95214d3 c95214d33 = c110205El.A00;
                            if (c95214d33 != null) {
                                c95214d33.A09(fbUserSession, new InterfaceC50456OTm() { // from class: X.5En
                                    @Override // p000X.InterfaceC50456OTm
                                    public final void BUl(Throwable th) {
                                    }
                                }, new C30270EFy(c95204d1, 0), c84793wtA0F, "msg_fc_scheduled_breaks_supervision_status", C273418w.A0E(c110205El.A01));
                            }
                        }
                    }
                    C24750yX.A0O(str8);
                    throw C0RU.createAndThrow();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 133:
                C272118f.A01(69502);
                C95204d1 c95204d12 = (C95204d1) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 69501);
                C95214d3 c95214d34 = ((C110205El) c95204d12.A04.A00.get()).A00;
                if (c95214d34 != null) {
                    c95214d34.A0E("msg_fc_scheduled_breaks_supervision_status");
                }
                C95214d3 c95214d35 = ((C110375Ff) C273418w.A0D(c95204d12.A03)).A00;
                if (c95214d35 != null) {
                    c95214d35.A0E("msg_fc_scheduled_breaks");
                }
                ScheduledFuture scheduledFuture = c95204d12.A05;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                c95204d12.A05 = null;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 134:
                AbstractC272018e.A05(82498);
                FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                c4d4 = (C4d4) AbstractC29061Hl.A06(fbUserSessionA022, 69227);
                C95234d6 c95234d6 = (C95234d6) AbstractC29061Hl.A06(fbUserSessionA022, 69226);
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                long j2 = timeInMillis / 1000;
                if ((timeInMillis ^ 1000) < 0 && 1000 * j2 != timeInMillis) {
                    j2--;
                }
                Long lValueOf = Long.valueOf(j2);
                synchronized (c95234d6) {
                    c95234d6.A03 = lValueOf;
                }
                if (c4d4.A06.compareAndSet(false, true)) {
                    AbstractC93754aD.A0I(c4d4.A05).postDelayed(c4d4.A03, c4d4.A00);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 135:
                AbstractC272018e.A05(82498);
                c4d4 = (C4d4) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 69227);
                if (c4d4.A06.compareAndSet(false, true)) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 136:
                AbstractC272018e.A05(82498);
                FbUserSession fbUserSessionA023 = ((C19p) C272118f.A01(66011)).A02();
                C4d4 c4d42 = (C4d4) AbstractC29061Hl.A06(fbUserSessionA023, 69227);
                C95234d6 c95234d62 = (C95234d6) AbstractC29061Hl.A06(fbUserSessionA023, 69226);
                if (c4d42.A06.compareAndSet(true, false)) {
                    AbstractC93754aD.A0I(c4d42.A05).removeCallbacks(c4d42.A03);
                }
                C95234d6.A00(c95234d62, false);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 137:
                C272118f.A01(82274);
                C105214wm c105214wm = (C105214wm) C272118f.A01(82273);
                FbUserSession fbUserSessionA024 = ((C19p) C272118f.A01(66011)).A02();
                C105224wn c105224wn = (C105224wn) c105214wm.A01.A00.get();
                C24750yX.A0C(FbInjector.A02);
                C24750yX.A0G(fbUserSessionA024, 1);
                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                C84783ws c84783ws = new C84783ws(C105234wo.class, null, "SupervisionEdgeQuery", null, "fbandroid", null, -1327864034, 0, 3940813176L, 3940813176L, false, true);
                c84783ws.A00 = graphQlQueryParamSet;
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                C1OB c1obA02 = C1O9.A02(fbUserSessionA024);
                C24750yX.A0C(c1obA02);
                C1E6.A0E(new C30202ECv(fbUserSessionA024, c105214wm, 2), c1obA02.A06(c84793wtA00), (Executor) c105224wn.A00.A00.get());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 138:
                AbstractC272018e.A05(147791);
                C2AT c2at = (C2AT) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 68239);
                c2at.A03 = null;
                c2at.A02 = null;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 139:
                EmojiPongLoadAvatarJob emojiPongLoadAvatarJob = (EmojiPongLoadAvatarJob) C272118f.A01(82494);
                FbUserSession fbUserSessionA025 = ((C19p) C272118f.A01(66011)).A02();
                C24750yX.A0B(emojiPongLoadAvatarJob.A00);
                C24750yX.A0G(fbUserSessionA025, 1);
                AbstractC68843Dh.A00(fbUserSessionA025, new E3Z(emojiPongLoadAvatarJob, 46), C160597fl.A00);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 140:
                AbstractC272018e.A05(83099);
                C22711AqC c22711AqC = (C22711AqC) C272118f.A01(83094);
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                ((C19p) C272118f.A01(66011)).A02();
                c22711AqC.A00(contextA00).A0F(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 141:
                ((JewelClientNotificationGeneratorAppJob) C272118f.A01(131318)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 142:
                ((JewelClientNotificationGeneratorAppJob) C272118f.A01(131318)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 143:
                Object objA01 = C272118f.A01(67982);
                ((C19p) C272118f.A01(66011)).A02();
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C273418w c273418wA00 = C273518x.A00(65725);
                Context contextA002 = FbInjector.A00();
                C24750yX.A0C(contextA002);
                c1Dq = new C1Dq((C4DX) ((C49Y) C27791Ba.A00(contextA002, 65619).A00.get()));
                str7 = "com.facebook.orca.ACTION_INBOX_BADGE_COUNT_UPDATED";
                c30203ECw = new AnonymousClass792(1, objA01, interfaceC90164IoA08, c273418wA00);
                C1Dq.A01(c1Dq, c30203ECw, str7);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 144:
                AbstractC272018e.A05(69399);
                C117685g6 c117685g6 = (C117685g6) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 66662);
                C0M4 c0m4 = c117685g6.A0D.A00;
                if (c0m4.get() != C02P.A0D) {
                    A0V(c0m4, c117685g6, c117685g6);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 145:
                AtomicReference atomicReference = ((AuthLockChatState) C272118f.A01(99854)).A02;
                if (atomicReference.get() == C24Z.A02) {
                    atomicReference.set(C24Z.A03);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 146:
                BroadcastReceiver broadcastReceiver = (BroadcastReceiver) C272118f.A01(98479);
                Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                if (contextA003 == null) {
                    C24750yX.A0F(contextA003);
                }
                C03Z.A02(broadcastReceiver, contextA003, new IntentFilter("ACTION_MQTT_NO_AUTH"), false);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 147:
                C0M4 c0m42 = ((MessengerLogoutAppJob) C272118f.A01(68705)).A00.A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m42.get();
                C28051Cd c28051Cd2 = C1YC.A0t;
                if (fbSharedPreferences.Ac7(c28051Cd2, false)) {
                    ((FbSharedPreferences) c0m42.get()).edit().putBoolean(c28051Cd2, false).commit();
                    C30771Po c30771Po = (C30771Po) AbstractC272018e.A05(98403);
                    ((C19p) C272118f.A01(66011)).A02();
                    c30771Po.A00();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 148:
                Object objA012 = C272118f.A01(82859);
                FbUserSession fbUserSessionA026 = ((C19p) C272118f.A01(66011)).A02();
                Context contextA004 = FbInjector.A00();
                C24750yX.A0C(contextA004);
                c1Dq = new C1Dq((C4DX) ((C49Y) C27791Ba.A00(contextA004, 65619).A00.get()));
                str7 = "com.facebook.orca.ACTION_INBOX_BADGE_COUNT_UPDATED";
                c30203ECw = new C30203ECw(fbUserSessionA026, objA012, 5);
                C1Dq.A01(c1Dq, c30203ECw, str7);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 149:
                AbstractC272018e.A05(132653);
                C117235fD c117235fD = (C117235fD) C1C7.A02(FbInjector.A00(), ((C19p) C272118f.A01(66011)).A02(), 132620);
                synchronized (c117235fD) {
                    C117515fg c117515fg = c117235fD.A05;
                    Stash stash = c117515fg.A02;
                    if (stash != null) {
                        try {
                            resourceToMemory = stash.readResourceToMemory("phase_two_states_key");
                        } catch (IOException e) {
                            C18960nH.A0H("two_phase", "cache read failed", e);
                        }
                        if (resourceToMemory != null) {
                            try {
                                list = (List) new ObjectInputStream(new ByteArrayInputStream(resourceToMemory)).readObject();
                                if (list != null) {
                                    Iterator it2 = list.iterator();
                                    if (it2.hasNext()) {
                                        it2.next();
                                        throw AnonymousClass001.A0R("mFbid");
                                    }
                                    it = list.iterator();
                                    if (it.hasNext()) {
                                        it.next();
                                        Parcel.obtain();
                                        throw AnonymousClass001.A0R("mMediaResourceAsBytes");
                                    }
                                }
                            } catch (Exception e2) {
                                C18960nH.A0H("two_phase", "two_phase_state_deserialization_failed", e2);
                                c117515fg.A03.clear();
                                stash.removeAll();
                            }
                        } else {
                            list = Collections.EMPTY_LIST;
                            if (list != null) {
                                it = list.iterator();
                                if (it.hasNext()) {
                                }
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                NotifSettingsUpdateHandler notifSettingsUpdateHandler = (NotifSettingsUpdateHandler) C272118f.A01(101364);
                if (notifSettingsUpdateHandler.A01()) {
                    NotifSettingsUpdateHandler.A00(C18P.A0K(), notifSettingsUpdateHandler);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 151:
                ((NotificationPreferenceLoginSync) AbstractC272018e.A05(98791)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 152:
                MontageTabGatingUtil.A00((MontageTabGatingUtil) C272118f.A01(98441));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 153:
                MontageMessageExpirationCoordinator montageMessageExpirationCoordinator = (MontageMessageExpirationCoordinator) AbstractC272018e.A05(67140);
                InterfaceC76673fl interfaceC76673fl = montageMessageExpirationCoordinator.A00.A00.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                if (((C34581eE) montageMessageExpirationCoordinator.A05.A00.get()).A00()) {
                    try {
                        C100654n3 c100654n3 = (C100654n3) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 49382);
                        C101054ni c101054ni = (C101054ni) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 49185);
                        C101144ns c101144ns = (C101144ns) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 100319);
                        EnumC28011By enumC28011By = EnumC28011By.A0Q;
                        long jNow = ((InterfaceC17960lN) montageMessageExpirationCoordinator.A01.A00.get()).now() - 86400000;
                        C0M4 c0m43 = c101054ni.A06;
                        ((C1NX) c0m43.get()).A00("fetch_messages_from_db_start");
                        C02M.A05("DbFetchThreadHandler.fetchMessagesFromDb", 1174087239);
                        try {
                            C101154nt c101154nt = new C101154nt();
                            c101154nt.A03(new C38171l0("folder", enumC28011By.dbName));
                            if (jNow != -1) {
                                c101154nt.A03(new C101164nu("timestamp_ms", Long.toString(jNow), "<="));
                            }
                            LinkedHashMap linkedHashMap = C101054ni.A01(c101154nt, c101054ni, AbstractC10760Rg.A0Z("timestamp_ms", " DESC"), 500, " DESC".contains(" ASC")).A00;
                            ((C1NX) c0m43.get()).A00("fetch_messages_from_db_end");
                            C02M.A00(-802817603);
                            C24750yX.A0C(linkedHashMap);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Iterator it3 = linkedHashMap.entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(it3);
                                if (((C6GH) C273418w.A0D(montageMessageExpirationCoordinator.A04)).A0G((Message) entryA13.getValue())) {
                                    AbstractC93754aD.A1P(linkedHashMap2, entryA13);
                                }
                            }
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            Iterator it4 = linkedHashMap2.values().iterator();
                            while (it4.hasNext()) {
                                Message messageA0h = AbstractC93734aB.A0h(it4);
                                if (messageA0h.A04() != C2A9.A05 && (threadKey = messageA0h.A0V) != null) {
                                    Object objA0t = linkedHashMap3.get(threadKey);
                                    if (objA0t == null) {
                                        objA0t = AnonymousClass001.A0t();
                                        linkedHashMap3.put(threadKey, objA0t);
                                    }
                                    String str9 = messageA0h.A1f;
                                    if (str9 != null) {
                                        ((List) objA0t).add(str9);
                                    }
                                }
                            }
                            ImmutableList.Builder builder = ImmutableList.builder();
                            Iterator it5 = linkedHashMap3.entrySet().iterator();
                            while (it5.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(it5);
                                ThreadKey threadKey2 = (ThreadKey) entryA132.getKey();
                                List list2 = (List) entryA132.getValue();
                                C1F6 c1f6 = new C1F6();
                                c1f6.A07(list2);
                                c101144ns.A02(enumC28011By, c100654n3.A0N(new DeleteMessagesParams(threadKey2, c1f6.build(), C0RG.A01), -1L, true, false));
                                builder.add((Object) threadKey2);
                                ThreadSummary threadSummary = c101054ni.A0F(threadKey2).A05;
                                if (threadSummary != null) {
                                    c101144ns.A03.A0c(threadSummary);
                                    builder.add((Object) threadSummary.A0i);
                                }
                            }
                            ImmutableList immutableListBuild = builder.build();
                            C24750yX.A0C(immutableListBuild);
                            if (!immutableListBuild.isEmpty()) {
                                C0M4 c0m44 = montageMessageExpirationCoordinator.A03.A00;
                                ((C1OF) c0m44.get()).A0A(fbUserSessionA06, immutableListBuild, "MontageMessageExpirationCoordinator");
                                ((C1OF) c0m44.get()).A06();
                            }
                        } catch (Throwable th) {
                            AbstractC93754aD.A1D(c0m43);
                            C02M.A00(-1948812743);
                            throw th;
                        }
                    } catch (Exception e3) {
                        C273418w.A06(montageMessageExpirationCoordinator.A02).softReport("MontageMessageExpirationCoordinator", "Error deleting expired montage messages.", e3);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 154:
                c273418w2 = ((MontageMsysThreadListBroadcastListener) C272118f.A01(68034)).A00;
                c273418w2.A00.get();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 155:
                AbstractC272018e.A05(101120);
                C1079354x c1079354x = (C1079354x) AbstractC272018e.A05(100813);
                HashMap map = new HashMap();
                map.put("exit_action", AbstractC1079454y.A00(C0RG.A06));
                ((C19p) C272118f.A01(66011)).A02();
                C1079354x.A00(c1079354x, "montage_msg_exit", map);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 156:
                ((AppStateTracker) C272118f.A01(68725)).A00 = false;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 157:
                ((AppStateTracker) C272118f.A01(68725)).A00 = true;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 158:
                NotificationEngineOpenPathPushNotificationCleaner notificationEngineOpenPathPushNotificationCleaner = (NotificationEngineOpenPathPushNotificationCleaner) AbstractC272018e.A05(147873);
                FbUserSession fbUserSessionA027 = ((C19p) C272118f.A01(66011)).A02();
                if (((C4GJ) AbstractC29061Hl.A02(fbUserSessionA027, 16585).A00.get()).A05()) {
                    mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSessionA027, 81924);
                    jA0B = notificationEngineOpenPathPushNotificationCleaner.A00;
                    C22406Al6 c22406Al6 = new C22406Al6(notificationEngineOpenPathPushNotificationCleaner, 10);
                    z = false;
                    interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImpl = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22406Al6);
                    i3 = 23;
                    c49638Nry = new Rz1(i3, jA0B, mailboxFeature, mailboxFutureImpl);
                    if (!interfaceExecutorC879147rARm.CtE(c49638Nry)) {
                        mailboxFutureImpl.cancel(z);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 159:
                AbstractC272018e.A05(68719);
                FbUserSession fbUserSessionA028 = ((C19p) C272118f.A01(66011)).A02();
                AbstractC272018e.A05(68718);
                C24750yX.A0G(fbUserSessionA028, 0);
                if (((C4GJ) C1C7.A02(null, fbUserSessionA028, 16585)).A05()) {
                    A0g(fbUserSessionA028);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 160:
                BackgroundStartupDetector.Companion.A06(((NotificationPresenceAppJob) C272118f.A01(100468)).A03);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 161:
                MetaAiBotInit metaAiBotInit = (MetaAiBotInit) C272118f.A01(68717);
                AnonymousClass559 anonymousClass559 = (AnonymousClass559) metaAiBotInit.A01.A00.get();
                Context context = metaAiBotInit.A00;
                FbUserSession fbUserSessionA029 = ((C19p) metaAiBotInit.A02.A00.get()).A02();
                C24750yX.A0G(fbUserSessionA029, 1);
                Object objA02 = C1C7.A02(null, fbUserSessionA029, 82700);
                C0M4 c0m45 = anonymousClass559.A00.A00;
                c0m45.get();
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052369568871L)) {
                    C0M4 c0m46 = anonymousClass559.A01.A00;
                    if (((C55C) c0m46.get()).A00 == null) {
                        C55C c55c = (C55C) c0m46.get();
                        if (C34781ei.A0T()) {
                            C50202Iy c50202Iy = C50202Iy.A01;
                            C24750yX.A0C(c50202Iy);
                            c50202Iy.A06(context, C0RG.A0n);
                        } else {
                            ((InterfaceC164697mc) C273418w.A0D(c55c.A03)).CiJ(AbstractC93734aB.A0F(((C54652c6) (C18N.A1X(C1CO.A03(), 72340821361956756L) ? C5NR.A01 : C5NR.A00)).A00.A02), null, CallerContext.A0B("AiBotDonutAnimationHandler"), "prefetch");
                        }
                    }
                }
                long j3 = Long.parseLong(((FbUserSessionImpl) fbUserSessionA029).A00);
                c0m45.get();
                ThreadKey threadKeyA0K = ThreadKey.A0K(Long.parseLong(C34781ei.A0E(fbUserSessionA029)), j3);
                MailboxThreadSourceKey mailboxThreadSourceKey = new MailboxThreadSourceKey(threadKeyA0K, C5NS.A01(threadKeyA0K));
                C0K4 c0k4 = anonymousClass559.A02;
                AbstractC42681u7.A02(null, null, new C22378Ake(context, mailboxThreadSourceKey, objA02, (InterfaceC09350Kg) null, 35), (C4D0) c0k4.getValue(), 3);
                if (C18N.A1X(C1CO.A09(c0m45), 2342164061585032305L)) {
                    AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A01), new C22380Akg(context, objA02, (InterfaceC09350Kg) null, 27), (C4D0) c0k4.getValue(), 2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 162:
                AbstractC42681u7.A02(null, null, new C8q5(C272118f.A01(68080), null, 11), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 163:
                C272118f.A01(101195);
                C101684om c101684om = (C101684om) C272118f.A01(101194);
                C273418w c273418wA002 = C273518x.A00(66068);
                if (c101684om.A00 == null && ((C2AO) c273418wA002.A00.get()).A09()) {
                    A0h(c101684om);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 164:
                BusinessInboxBadgingInitializer businessInboxBadgingInitializer = (BusinessInboxBadgingInitializer) AbstractC272018e.A05(67145);
                FbUserSession fbUserSessionA0210 = ((C19p) C272118f.A01(66011)).A02();
                if (((C2AO) businessInboxBadgingInitializer.A01.A00.get()).A08()) {
                    ((C5XH) C273418w.A0D(businessInboxBadgingInitializer.A00)).A00(fbUserSessionA0210);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 165:
                AbstractC272018e.A05(68750);
                BusinessInboxFAQPrefetchAppJob.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 166:
                BusinessInboxFiltersResetAppJob businessInboxFiltersResetAppJob = (BusinessInboxFiltersResetAppJob) C272118f.A01(69161);
                FbUserSession fbUserSessionA0211 = ((C19p) C272118f.A01(66011)).A02();
                C0M4 c0m47 = businessInboxFiltersResetAppJob.A02.A00;
                if (((C36711iD) c0m47.get()).A00(fbUserSessionA0211)) {
                    A0W(c0m47, businessInboxFiltersResetAppJob, fbUserSessionA0211);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 167:
                AbstractC272018e.A05(68113);
                C45351z0 c45351z0 = (C45351z0) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 68112);
                c45351z0.A01 = null;
                c45351z0.A00 = 0;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 168:
                M4ANDXEligibilityFetcher m4ANDXEligibilityFetcher = (M4ANDXEligibilityFetcher) AbstractC272018e.A05(132377);
                try {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add(m4ANDXEligibilityFetcher.A01);
                    m4ANDXEligibilityFetcher.A00.A00(AbstractC93744aC.A0C(m4ANDXEligibilityFetcher), null, arrayListA0t, "fetchInterstitials");
                } catch (Exception unused) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 169:
                NewFriendBumpTurnOnSettingAppJob newFriendBumpTurnOnSettingAppJob = (NewFriendBumpTurnOnSettingAppJob) AbstractC272018e.A05(99604);
                FbUserSession fbUserSessionA0212 = ((C19p) C272118f.A01(66011)).A02();
                GraphQlQueryParamSet graphQlQueryParamSet2 = new GraphQlQueryParamSet();
                C84803wu c84803wu = new C84803wu(C153957Hi.class, "MaybeTurnOnNewFriendBumpSettingMutation", null, null, "fbandroid", -653423018, 0, 3641875743L, 3641875743L, false, true);
                ((C84783ws) c84803wu).A00 = graphQlQueryParamSet2;
                C99824lL c99824lL = new C99824lL(c84803wu);
                FbInjector.A00();
                C1O9.A02(fbUserSessionA0212).ASb(new InterfaceC50456OTm() { // from class: X.7cH
                    @Override // p000X.InterfaceC50456OTm
                    public final void BUl(Throwable th2) {
                    }
                }, new C30270EFy(newFriendBumpTurnOnSettingAppJob, 1), c99824lL);
                GQW gqw = (GQW) newFriendBumpTurnOnSettingAppJob.A00.A00.get();
                c48cEdit = GQW.A00(gqw).edit();
                c28051Cd = GQW.A0A;
                c273418w = gqw.A01;
                c48cEdit.CkB(c28051Cd, ((InterfaceC17960lN) c273418w.A00.get()).now());
                c48cEdit.commit();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 170:
                C86203zr c86203zr = (C86203zr) ((ActiveNotificationsTrackerAppJobListener) AbstractC272018e.A05(68737)).A00.A00.get();
                Map map2 = c86203zr.A03;
                map2.clear();
                map2.putAll(c86203zr.A02);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 171:
                ((AccountStatusHandler) C272118f.A01(100221)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 172:
                C272118f.A01(100222);
                FbUserSession fbUserSessionA0213 = ((C19p) C272118f.A01(66011)).A02();
                C24750yX.A0G(fbUserSessionA0213, 0);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343041859593673L)) {
                    A0f(fbUserSessionA0213);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 173:
                MessengerNotificationChannelInitializer messengerNotificationChannelInitializer = (MessengerNotificationChannelInitializer) C272118f.A01(101061);
                messengerNotificationChannelInitializer.A08.schedule(new RunnableC114655aF(((C19p) C272118f.A01(66011)).A02(), messengerNotificationChannelInitializer), 0L, TimeUnit.MILLISECONDS);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 174:
                FbmExposureInitializer fbmExposureInitializer = (FbmExposureInitializer) C272118f.A01(68770);
                Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA005);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA005, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy2);
                fbmExposureInitializer.A00.A00.get();
                C24750yX.A0G(fbUserSessionA062, 0);
                ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36318024411723048L);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 175:
                PushSettingsReporter pushSettingsReporter = (PushSettingsReporter) C272118f.A01(98464);
                pushSettingsReporter.A00();
                pushSettingsReporter.A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 176:
                C272118f.A01(68769);
                FbUserSession fbUserSessionA0214 = ((C19p) C272118f.A01(66011)).A02();
                C272118f.A01(68768);
                z = false;
                C24750yX.A0G(fbUserSessionA0214, 0);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342736916849726L)) {
                    mailboxFeature = (MailboxFeature) C273418w.A0D(AbstractC29061Hl.A02(fbUserSessionA0214, 81924));
                    jA0B = C18N.A0B(C1CO.A03(), 72624211894011470L);
                    MailboxCallback mailboxCallback = new MailboxCallback() { // from class: X.5aI
                        @Override // com.facebook.msys.mca.MailboxCallback
                        public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                        }
                    };
                    interfaceExecutorC879147rARm = C18N.A0P(mailboxFeature, 0);
                    mailboxFutureImpl = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
                    i3 = 22;
                    c49638Nry = new Rz1(i3, jA0B, mailboxFeature, mailboxFutureImpl);
                    if (!interfaceExecutorC879147rARm.CtE(c49638Nry)) {
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 177:
                PageReplyInitializer pageReplyInitializer = (PageReplyInitializer) AbstractC272018e.A05(68764);
                FbUserSession fbUserSessionA0215 = ((C19p) C272118f.A01(66011)).A02();
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA0215, 49614);
                if (pageReplyInitializer.A01.A09()) {
                    A0Y(c273418wA02, pageReplyInitializer, fbUserSessionA0215);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 178:
                ActiveNowPrefetcher activeNowPrefetcher = (ActiveNowPrefetcher) C272118f.A01(68729);
                FbUserSession fbUserSessionA0216 = ((C19p) C272118f.A01(66011)).A02();
                Context contextA006 = FbInjector.A00();
                C24750yX.A0C(contextA006);
                c1it = (C1IT) activeNowPrefetcher.A01.A00.get();
                C1I7 c1i72 = (C1I7) activeNowPrefetcher.A00.A00.get();
                c1i72.A01 = new RunnableC28750DgB(fbUserSessionA0216, contextA006);
                c1i72.A03("InboxPymkRender");
                c1i72.A02(ServerW3CShippingAddressConstants.DEFAULT);
                c1irA01 = c1i72.A01();
                str2 = "KeepExisting";
                c1it.A03(c1irA01, str2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 179:
                ContactChangeObserverRegistrationHandler contactChangeObserverRegistrationHandler = (ContactChangeObserverRegistrationHandler) AbstractC272018e.A05(68744);
                C273418w c273418wA003 = C273518x.A00(65663);
                if (contactChangeObserverRegistrationHandler.A00 == C02P.A0Q && !((FbSharedPreferences) c273418wA003.A00.get()).Ac7(C1DM.A1k, false)) {
                    C5H2 c5h2 = (C5H2) AbstractC93754aD.A0l(131480);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putBoolean("expedited", true);
                    bundleA0G.putBoolean("force", true);
                    bundleA0G.putBoolean("force", true);
                    ContentResolver.requestSync(c5h2.A01(), C18M.A00(79), bundleA0G);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 180:
                AbstractC272018e.A05(68744);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 181:
                C272118f.A01(67909);
                FbUserSession fbUserSessionA0217 = ((C19p) C272118f.A01(66011)).A02();
                C24750yX.A0C(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
                AnonymousClass251.A00((AnonymousClass251) AbstractC29061Hl.A06(fbUserSessionA0217, 67908), null);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 182:
                final MuteStatusUpdateAppJob muteStatusUpdateAppJob = (MuteStatusUpdateAppJob) AbstractC272018e.A05(67150);
                final FbUserSession fbUserSessionA0218 = ((C19p) C272118f.A01(66011)).A02();
                executor = (Executor) muteStatusUpdateAppJob.A02.A00.get();
                runnableC35986HAg = new Runnable() { // from class: X.4xW
                    public static final String __redex_internal_original_name = "MuteStatusUpdateAppJob$updateStatus$1";

                    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x0102  */
                    /* JADX WARN: Removed duplicated region for block: B:42:0x010f A[Catch: SQLiteException -> 0x014c, DeadObjectException -> 0x015b, IllegalArgumentException -> 0x016a, all -> 0x0182, TRY_ENTER, TryCatch #1 {all -> 0x0182, blocks: (B:39:0x0109, B:42:0x010f, B:51:0x0131, B:52:0x013b, B:56:0x014d, B:58:0x015c, B:60:0x016b, B:53:0x013c), top: B:80:0x0109 }] */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x013c A[Catch: SQLiteException -> 0x014c, DeadObjectException -> 0x015b, IllegalArgumentException -> 0x016a, all -> 0x0182, TryCatch #1 {all -> 0x0182, blocks: (B:39:0x0109, B:42:0x010f, B:51:0x0131, B:52:0x013b, B:56:0x014d, B:58:0x015c, B:60:0x016b, B:53:0x013c), top: B:80:0x0109 }] */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x017a  */
                    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() throws Throwable {
                        String str10;
                        String str11;
                        MuteStatusUpdateAppJob muteStatusUpdateAppJob2 = muteStatusUpdateAppJob;
                        Context context2 = muteStatusUpdateAppJob2.A00;
                        String str12 = ((FbUserSessionImpl) fbUserSessionA0218).A00;
                        long jNow2 = muteStatusUpdateAppJob2.A01.now();
                        try {
                            str10 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                        } catch (PackageManager.NameNotFoundException e4) {
                            C18960nH.A0Q("MuteStatusUpdateAppJob", e4, "Exception in getting version name");
                            str10 = null;
                        }
                        C40331pT c40331pT = muteStatusUpdateAppJob2.A04;
                        if (c40331pT.A03()) {
                            context2.getPackageName();
                            "MESSENGER_ANDROID_NATIVE".equals("MESSENGER_ANDROID_NATIVE");
                            str11 = (muteStatusUpdateAppJob2.A03.A00().A02() && c40331pT.A03()) ? "PUSHABLE" : "NON_PUSHABLE";
                        }
                        context2.getPackageName();
                        Uri uri = AbstractC105644xk.A03;
                        ContentProviderClient contentProviderClient = null;
                        try {
                            try {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("UserId", Long.valueOf(Long.parseLong(str12)));
                                contentValues.put("AppId", (Long) 256002347743983L);
                                contentValues.put("MuteStatus", str11);
                                contentValues.put("TimeStamp", Long.valueOf(jNow2));
                                contentValues.put("AppVersion", str10);
                                contentValues.put("IsAppActive", (Boolean) true);
                                if (muteStatusUpdateAppJob2.A05) {
                                    ContentProviderClient contentProviderClientA00 = C09J.A00(context2.getContentResolver(), uri, -1079871031);
                                    if (contentProviderClientA00 == null) {
                                        throw AnonymousClass002.A05(uri, "Failed to acquire provider: ", AnonymousClass001.A0k());
                                    }
                                    try {
                                        contentProviderClientA00.insert(uri, contentValues);
                                        contentProviderClientA00.release();
                                    } catch (SQLiteException e5) {
                                        e = e5;
                                        contentProviderClient = contentProviderClientA00;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("failed to insert push status to uri ");
                                        sb.append(uri);
                                        C18960nH.A0Q("MuteStatusUpdateAppJob", e, sb.toString());
                                        if (contentProviderClient != null) {
                                            contentProviderClient.release();
                                        }
                                        ContentProviderClient contentProviderClient2 = null;
                                        try {
                                            if (muteStatusUpdateAppJob2.A05) {
                                            }
                                        } catch (SQLiteException e6) {
                                            e = e6;
                                        } catch (DeadObjectException e7) {
                                            e = e7;
                                        } catch (IllegalArgumentException e8) {
                                            e = e8;
                                        }
                                    } catch (DeadObjectException e9) {
                                        e = e9;
                                        contentProviderClient = contentProviderClientA00;
                                        C18960nH.A0Q("MuteStatusUpdateAppJob", e, AnonymousClass001.A0Z(uri, "failed to insert push status to uri ", AnonymousClass001.A0k()));
                                        if (contentProviderClient != null) {
                                        }
                                        ContentProviderClient contentProviderClient22 = null;
                                        if (muteStatusUpdateAppJob2.A05) {
                                        }
                                    } catch (IllegalArgumentException e10) {
                                        e = e10;
                                        contentProviderClient = contentProviderClientA00;
                                        C18960nH.A0Q("MuteStatusUpdateAppJob", e, AnonymousClass001.A0Z(uri, "failed to insert push status to uri ", AnonymousClass001.A0k()));
                                        if (contentProviderClient != null) {
                                        }
                                        ContentProviderClient contentProviderClient222 = null;
                                        if (muteStatusUpdateAppJob2.A05) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        contentProviderClient = contentProviderClientA00;
                                        contentProviderClient.release();
                                        throw th;
                                    }
                                } else {
                                    context2.getContentResolver().insert(uri, contentValues);
                                }
                            } catch (SQLiteException e11) {
                                e = e11;
                            } catch (DeadObjectException e12) {
                                e = e12;
                            } catch (IllegalArgumentException e13) {
                                e = e13;
                            }
                            ContentProviderClient contentProviderClient2222 = null;
                            try {
                                if (muteStatusUpdateAppJob2.A05) {
                                    context2.getContentResolver().delete(uri, AbstractC10760Rg.A0W("UserId != ", Long.parseLong(str12)), null);
                                    return;
                                }
                                ContentProviderClient contentProviderClientA002 = C09J.A00(context2.getContentResolver(), uri, -1645681700);
                                if (contentProviderClientA002 == null) {
                                    throw AnonymousClass002.A05(uri, "Failed to acquire provider: ", AnonymousClass001.A0k());
                                }
                                try {
                                    contentProviderClientA002.delete(uri, AbstractC10760Rg.A0W("UserId != ", Long.parseLong(str12)), null);
                                    contentProviderClientA002.release();
                                } catch (SQLiteException e14) {
                                    e = e14;
                                    contentProviderClient2222 = contentProviderClientA002;
                                    C18960nH.A0Q("MuteStatusUpdateAppJob", e, AnonymousClass001.A0Z(uri, "deleteRowsWithOtherUserIds failed for ", AnonymousClass001.A0k()));
                                    if (contentProviderClient2222 != null) {
                                        contentProviderClient2222.release();
                                    }
                                } catch (DeadObjectException e15) {
                                    e = e15;
                                    contentProviderClient2222 = contentProviderClientA002;
                                    C18960nH.A0Q("MuteStatusUpdateAppJob", e, AnonymousClass001.A0Z(uri, "deleteRowsWithOtherUserIds failed for ", AnonymousClass001.A0k()));
                                    if (contentProviderClient2222 != null) {
                                    }
                                } catch (IllegalArgumentException e16) {
                                    e = e16;
                                    contentProviderClient2222 = contentProviderClientA002;
                                    C18960nH.A0Q("MuteStatusUpdateAppJob", e, AnonymousClass001.A0Z(uri, "deleteRowsWithOtherUserIds failed for ", AnonymousClass001.A0k()));
                                    if (contentProviderClient2222 != null) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    contentProviderClient2222 = contentProviderClientA002;
                                    contentProviderClient2222.release();
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                if (0 == 0) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            if (0 == 0) {
                                throw th;
                            }
                        }
                    }
                };
                executor.execute(runnableC35986HAg);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 183:
                MuteStatusUpdateAppJob muteStatusUpdateAppJob2 = (MuteStatusUpdateAppJob) AbstractC272018e.A05(67150);
                Context context2 = muteStatusUpdateAppJob2.A00;
                context2.getPackageName();
                Uri uri = AbstractC105644xk.A03;
                ContentValues contentValues = new ContentValues();
                contentValues.put("IsAppActive", (Boolean) false);
                A0B(contentValues, context2, uri, muteStatusUpdateAppJob2);
                return;
            case 184:
                muteStatusCleanUpAppJob = (MuteStatusCleanUpAppJob) C272118f.A01(98639);
                FYG fyg = (FYG) muteStatusCleanUpAppJob.A02.A00.get();
                C4BJ c4bj = fyg.A00;
                if (c4bj.BYw() && !c4bj.BZ1()) {
                    User user = fyg.A02;
                    break;
                }
                executor = (Executor) muteStatusCleanUpAppJob.A01.A00.get();
                runnableC35986HAg = new RunnableC35986HAg(muteStatusCleanUpAppJob);
                executor.execute(runnableC35986HAg);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 185:
                muteStatusCleanUpAppJob = (MuteStatusCleanUpAppJob) C272118f.A01(98639);
                executor = (Executor) muteStatusCleanUpAppJob.A01.A00.get();
                runnableC35986HAg = new RunnableC35986HAg(muteStatusCleanUpAppJob);
                executor.execute(runnableC35986HAg);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 186:
                C272118f.A01(68779);
                function2 = C105594xY.A00;
                function1 = C105604xZ.A00;
                MsgrQuicksnapAppJob.A00(function1, function2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 187:
                C272118f.A01(68779);
                MsgrQuicksnapAppJob.A00(C5YF.A00, C5YE.A00);
                function2 = C5YG.A00;
                function1 = C5YH.A00;
                MsgrQuicksnapAppJob.A00(function1, function2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 188:
                HandlerC102154pp handlerC102154pp = ((MessengerTouchResponsivenessLoomTracer) C272118f.A01(67466)).A00;
                if (handlerC102154pp != null) {
                    handlerC102154pp.sendEmptyMessage(1);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 189:
                OrcaConnectFunnelXplatAppJob orcaConnectFunnelXplatAppJob = (OrcaConnectFunnelXplatAppJob) AbstractC272018e.A05(68788);
                orcaConnectFunnelXplatAppJob.A02.A00.get();
                Date date = new Date(System.currentTimeMillis() - ((C1GO) orcaConnectFunnelXplatAppJob.A00.A00.get()).A09());
                FbUserSession fbUserSessionA0219 = ((C19p) C272118f.A01(66011)).A02();
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162360770378988L)) {
                    A0K(fbUserSessionA0219, orcaConnectFunnelXplatAppJob, date);
                    return;
                }
                C101704ot c101704ot = StructuredAnalyticsLoggerConverter.Companion;
                McfReference mcfReferenceConvertToMcfReference = new StructuredAnalyticsLoggerConverter(((C28691Fu) orcaConnectFunnelXplatAppJob.A03.A00.get()).A03).convertToMcfReference();
                C78343kV.A03.A05("OrcaConnectFunnelXplatAppJob", "Uploading pending cold-start connect funnel logs, if any exist.", new Object[0]);
                orcaConnectFunnelXplatAppJob.A01.A00.get();
                String strA0Z = AbstractC10760Rg.A0Z("file://", C101714ov.A00(fbUserSessionA0219).getPath());
                C0v3 c0v3 = C0v3.A0B;
                if (c0v3 != null) {
                    String strA02 = "psd_null";
                    if (c0v3.A03(c0v3.A07) != null) {
                        C20390pk c20390pkA01 = C20390pk.A01(c0v3, false);
                        if (c20390pkA01.A07) {
                            strA02 = c20390pkA01.A02();
                        }
                    }
                    if (strA02 == null) {
                        strA02 = XplatRemoteAsset.UNKNOWN;
                    }
                    ConnectFunnel.CProxy.uploadLogsAtColdStartIfNecessary(strA0Z, date, strA02, mcfReferenceConvertToMcfReference, null);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 190:
                ((L8T) C272118f.A01(68798)).A05();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 191:
                ((L8T) C272118f.A01(68798)).A04();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 192:
                ScreenSecureActionRegistrationAppJob screenSecureActionRegistrationAppJob = (ScreenSecureActionRegistrationAppJob) C272118f.A01(132749);
                FbUserSession fbUserSession4 = C19p.A07;
                C1BN.A06((InterfaceC90234Iy) screenSecureActionRegistrationAppJob.A00.A00.get());
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323633639346544L)) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    C03Z.A02(new C63012tB(new C44854L8q(screenSecureActionRegistrationAppJob, 3), new C44854L8q(screenSecureActionRegistrationAppJob, 4), "android.intent.action.SCREEN_ON", "android.intent.action.SCREEN_OFF"), C18N.A0D(), intentFilter, true);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 193:
                m4AScreenTimeSyncAppJob = (M4AScreenTimeSyncAppJob) C272118f.A01(99945);
                C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                c95444dWA04 = m4AScreenTimeSyncAppJob.A04();
                if (c95444dWA04 != null) {
                    M4AScreenTimeSyncAppJob.A02(c95444dWA04, C18O.A1W(ProcessLifecycleOwner.newInstance.getLifecycle().getCurrentState(), Lifecycle.State.RESUMED), false);
                    m4AScreenTimeSyncAppJob.A05();
                    M4AScreenTimeSyncAppJob.A01(c95444dWA04, m4AScreenTimeSyncAppJob);
                    m4AScreenTimeSyncAppJob.A06(c95444dWA04);
                    str6 = "LOGIN";
                    m4AScreenTimeSyncAppJob.A07(c95444dWA04, str6);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 194:
            case 196:
                M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob2 = (M4AScreenTimeSyncAppJob) C272118f.A01(99945);
                ((C19p) C272118f.A01(66011)).A02();
                m4AScreenTimeSyncAppJob2.A05();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 195:
                m4AScreenTimeSyncAppJob = (M4AScreenTimeSyncAppJob) C272118f.A01(99945);
                c95444dWA04 = m4AScreenTimeSyncAppJob.A04();
                if (c95444dWA04 != null && (c95624dpA00 = c95444dWA04.A00()) != null && c95624dpA00.A04) {
                    str6 = "FOREGROUND";
                    m4AScreenTimeSyncAppJob.A07(c95444dWA04, str6);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 197:
                m4AScreenTimeSyncAppJob = (M4AScreenTimeSyncAppJob) C272118f.A01(99945);
                ((C19p) C272118f.A01(66011)).A02();
                c95444dWA04 = m4AScreenTimeSyncAppJob.A04();
                if (c95444dWA04 != null) {
                    str6 = "LOGOUT";
                    m4AScreenTimeSyncAppJob.A07(c95444dWA04, str6);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 198:
                c273418w2 = ((MessengerAccessibilityChatSoundsDownloader) C272118f.A01(68804)).A00;
                c273418w2.A00.get();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 199:
                C114685aL c114685aL = (C114685aL) ((MessengerStreamVolCacheJob) C272118f.A01(83139)).A00.A00.get();
                if (!c114685aL.A01) {
                    C114695aM c114695aM = c114685aL.A04;
                    c114695aM.A00.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, c114695aM);
                    c114695aM.A01.invoke();
                    c114685aL.A01 = true;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 200:
                ((NotificationSoundInitializer) C272118f.A01(68803)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 201:
                C272118f.A01(100017);
                c95754e3 = AbstractC95744e2.A01;
                str4 = "sup:SUPVideoCallingAppJob";
                str5 = "onAppInit";
                c95754e3.A00(str4, str5);
                if (!SUPVideoCallingAppJob.A00.get()) {
                    SUPVideoCallingAppJob.A00();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 202:
                C272118f.A01(100017);
                c95754e3 = AbstractC95744e2.A01;
                str4 = "sup:SUPVideoCallingAppJob";
                str5 = "onAppForegrounded";
                c95754e3.A00(str4, str5);
                if (!SUPVideoCallingAppJob.A00.get()) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 203:
                MsgrBackgroundSyncAppJob msgrBackgroundSyncAppJob = (MsgrBackgroundSyncAppJob) C272118f.A01(132527);
                Context contextA007 = FbInjector.A00();
                C24750yX.A0C(contextA007);
                String str10 = (String) AbstractC272018e.A07(contextA007, 66274);
                Intent intent = new Intent("Armadillo.ACTION_FOREGROUND_SESSION_CHANGED");
                intent.putExtra("Armadillo.EXTRA_FOREGROUND_USER_ID", str10);
                Context context3 = msgrBackgroundSyncAppJob.A00;
                intent.setPackage(context3.getPackageName());
                C09a.A00().A05().A0I(context3, intent);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 204:
                C272118f.A01(68825);
                if (((C95764e4) C272118f.A01(68241)).A01() == null) {
                    C18960nH.A0F("WARP.AppJob", "Failed to load WARP plugin");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 205:
                C272118f.A01(68825);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 206:
                C272118f.A01(148075);
                ((C122585pq) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 82433)).A00(0);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 207:
                PendingFolderStartupSubscriber pendingFolderStartupSubscriber = (PendingFolderStartupSubscriber) C272118f.A01(68888);
                FbUserSession fbUserSessionA0220 = ((C19p) C272118f.A01(66011)).A02();
                if (((C34331dm) pendingFolderStartupSubscriber.A00.A00.get()).A03(fbUserSessionA0220, 1)) {
                    ((C27971Bt) pendingFolderStartupSubscriber.A02.A00.get()).A00(fbUserSessionA0220, CallerContext.A09(PendingFolderStartupSubscriber.class, "fg_pending_prefetch"), (BlueServiceOperationFactory) pendingFolderStartupSubscriber.A01.A00.get(), EnumC28011By.A0V);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 208:
                executor = (Executor) ((MCLAppJobDelegate) C272118f.A01(148220)).A00.A00.get();
                runnableC35986HAg = RunnableC36115HFf.A00;
                executor.execute(runnableC35986HAg);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 209:
                executor = (Executor) ((MCLAppJobDelegate) C272118f.A01(148220)).A00.A00.get();
                runnableC35986HAg = new Runnable() { // from class: X.3aK
                    public static final String __redex_internal_original_name = "MCLAppJobDelegate$backgrounded$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) C1BN.A02();
                        MessagingConnectivityLogger.onAppBackgrounded(fbUserSessionImpl.A04 ? "" : fbUserSessionImpl.A00);
                    }
                };
                executor.execute(runnableC35986HAg);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 210:
                AbstractC272018e.A05(68884);
                ((C19p) C272118f.A01(66011)).A02();
                interfaceC88924CqA08 = C1CO.A08();
                j = 36317801084957643L;
                ((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 211:
                LacrimaConfigController lacrimaConfigController = (LacrimaConfigController) C272118f.A01(294);
                C24260xT c24260xT = C24310xY.A04;
                Context context4 = lacrimaConfigController.A00;
                C24750yX.A0K(context4, "null cannot be cast to non-null type android.app.Application");
                C21070r1 c21070r1 = c24260xT.A01((Application) context4).A00;
                if (c21070r1 != null) {
                    LacrimaConfigController.A00(lacrimaConfigController).A03(C18P.A0K(), c21070r1.A04(), c21070r1);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 212:
                MessengerLightSharedPreferencesCache messengerLightSharedPreferencesCache = (MessengerLightSharedPreferencesCache) C272118f.A01(68339);
                if (messengerLightSharedPreferencesCache.A05.get()) {
                    ((InterfaceC88614Az) C273418w.A0D(messengerLightSharedPreferencesCache.A02)).DDo(C0RG.A0C, C0RG.A01, new RunnableC72923Ws(messengerLightSharedPreferencesCache), AbstractC76793hO.A00(299));
                }
                atomicBoolean = messengerLightSharedPreferencesCache.A04;
                atomicBoolean.set(true);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 213:
                InAppUpdater inAppUpdater = (InAppUpdater) C272118f.A01(100619);
                AnonymousClass416 anonymousClass416AZW = inAppUpdater.A01.AZW();
                C24750yX.A0C(anonymousClass416AZW);
                anonymousClass416AZW.A08(new O3S(inAppUpdater));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 214:
                CrashLoopDetectorConfigController crashLoopDetectorConfigController = (CrashLoopDetectorConfigController) AbstractC272018e.A05(69580);
                ((C19p) C272118f.A01(66011)).A02();
                CrashLoopDetectorConfigController.A00(crashLoopDetectorConfigController);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 215:
                CriticalAuthDataSetter.A00((CriticalAuthDataSetter) C272118f.A01(69579));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 216:
                messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) AbstractC29061Hl.A06(((C19p) ((MsysAppStateHandler) C272118f.A01(68895)).A00.A00.get()).A02(), 16585);
                if (messengerPerUserMsysMailbox.A0C) {
                    str3 = "onEnterForeground";
                    MessengerPerUserMsysMailbox.A01(str3);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } else {
                    synchronized (messengerPerUserMsysMailbox) {
                        messengerPerUserMsysMailbox.A0G = false;
                    }
                    i2 = 3;
                    messengerPerUserMsysMailbox.A09(new C64252vc(messengerPerUserMsysMailbox, i2));
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 217:
                messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) AbstractC29061Hl.A06(((C19p) ((MsysAppStateHandler) C272118f.A01(68895)).A00.A00.get()).A02(), 16585);
                if (messengerPerUserMsysMailbox.A0C) {
                    str3 = "onEnterBackground";
                    MessengerPerUserMsysMailbox.A01(str3);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } else {
                    synchronized (messengerPerUserMsysMailbox) {
                        messengerPerUserMsysMailbox.A0G = true;
                    }
                    i2 = 4;
                    messengerPerUserMsysMailbox.A09(new C64252vc(messengerPerUserMsysMailbox, i2));
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 218:
                ((FbMobileConfigLifecycleRegistrar) C272118f.A01(68924)).A00.A00.get();
                N0U n0u = (N0U) C272118f.A01(147518);
                synchronized (n0u.A02) {
                    List<Pair> list3 = n0u.A03;
                    list3.size();
                    for (Pair pair : list3) {
                        Object obj = pair.first;
                        C24750yX.A0B(obj);
                        Object obj2 = pair.second;
                        C24750yX.A0B(obj2);
                        n0u.A00((String) obj, (String) obj2);
                    }
                    list3.clear();
                }
                atomicBoolean = n0u.A04;
                atomicBoolean.set(true);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 219:
                MqttBypassAppJobDi mqttBypassAppJobDi = (MqttBypassAppJobDi) C272118f.A01(68402);
                synchronized (mqttBypassAppJobDi) {
                    IMqttBypassClientHolder iMqttBypassClientHolder2 = ((C57962if) C273418w.A0D(mqttBypassAppJobDi.A00)).A05;
                    if (iMqttBypassClientHolder2 != null) {
                        iMqttBypassClientHolder2.permitConnectionCreationNative();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 220:
                MqttBypassAppJobDi mqttBypassAppJobDi2 = (MqttBypassAppJobDi) C272118f.A01(68402);
                synchronized (mqttBypassAppJobDi2) {
                    C0M4 c0m48 = mqttBypassAppJobDi2.A00.A00;
                    C80943pN c80943pN = ((C57962if) c0m48.get()).A01;
                    if (Boolean.valueOf(c80943pN != null ? c80943pN.A08 : false).booleanValue() && (iMqttBypassClientHolder = ((C57962if) c0m48.get()).A05) != null) {
                        iMqttBypassClientHolder.blockConnectionCreationNative();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 221:
                ((NotificationChannelsManager) C272118f.A01(131475)).A02();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 222:
                AbstractC272018e.A05(82668);
                M4AIntentClassifierMLAppJob.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 223:
                M4ANERAppJob m4ANERAppJob = (M4ANERAppJob) C272118f.A01(132717);
                FbUserSession fbUserSessionA0221 = ((C19p) C272118f.A01(66011)).A02();
                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341478493658074L)) {
                    M4ANERAppJob.A00(fbUserSessionA0221);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
                c1it = (C1IT) C273418w.A0D(m4ANERAppJob.A01);
                c1i7 = (C1I7) C273418w.A0D(m4ANERAppJob.A00);
                c1i7.A01 = new RunnableC50078OBq(fbUserSessionA0221, m4ANERAppJob);
                str = "MessengerOdinNer";
                c1i7.A03(str);
                c1i7.A02("Background");
                c1irA01 = c1i7.A01();
                str2 = "ReplaceExisting";
                c1it.A03(c1irA01, str2);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 224:
                M4APSIAppJob m4APSIAppJob = (M4APSIAppJob) C272118f.A01(131259);
                FbUserSession fbUserSessionA0222 = ((C19p) C272118f.A01(66011)).A02();
                if (FbInjector.A02 == null) {
                    A0L(fbUserSessionA0222, m4APSIAppJob);
                    return;
                }
                Context context5 = FbInjector.A02;
                C24750yX.A0C(context5);
                C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSessionA0222, 16585);
                int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36607140136886355L);
                int iAxI2 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36607140136820818L);
                long jA05 = m4APSIAppJob.A00.A05() / 1048576;
                C28051Cd c28051CdA00 = new C29071Hm(fbUserSessionA0222).A00("psi _has_indexing_finsihed");
                z = false;
                ((FbSharedPreferences) m4APSIAppJob.A03.A00.get()).edit().putBoolean(c28051CdA00, false).commit();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325665158683311L) || jA05 < iAxI2) {
                    String strA00 = AbstractC40451pf.A00(context5);
                    if (strA00 != null) {
                        L7B l7b = C101754p6.A00;
                        C101754p6 c101754p6 = new C101754p6((C4GJ) c273418wA022.A00.get());
                        interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(2);
                        mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        c49638Nry = new C49638Nry(c101754p6, mailboxFutureImpl, strA00, 1);
                        if (!interfaceExecutorC879147rARm.CtE(c49638Nry)) {
                        }
                    }
                } else if (jA05 > iAxI) {
                    if (C18N.A1X(C1CO.A08(), 36325665159535287L)) {
                        c1it = (C1IT) C273418w.A0D(m4APSIAppJob.A02);
                        c1i7 = (C1I7) C273418w.A0D(m4APSIAppJob.A01);
                        c1i7.A01 = new RunnableC28866Di3(fbUserSessionA0222, c273418wA022, m4APSIAppJob, c28051CdA00);
                        str = "MessengerPSIInitialization";
                        c1i7.A03(str);
                        c1i7.A02("Background");
                        c1irA01 = c1i7.A01();
                        str2 = "ReplaceExisting";
                        c1it.A03(c1irA01, str2);
                    } else {
                        M4APSIAppJob.A00(fbUserSessionA0222, (C4GJ) C273418w.A0D(c273418wA022), m4APSIAppJob, c28051CdA00);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 225:
                FBLastUsedTimeJob fBLastUsedTimeJob = (FBLastUsedTimeJob) C272118f.A01(99405);
                c48cEdit = ((FbSharedPreferences) fBLastUsedTimeJob.A01.A00.get()).edit();
                c28051Cd = FBLastUsedTimeJob.A02;
                c273418w = fBLastUsedTimeJob.A00;
                c48cEdit.CkB(c28051Cd, ((InterfaceC17960lN) c273418w.A00.get()).now());
                c48cEdit.commit();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            default:
                A0A(i);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:428:0x03c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0A(int i) throws Throwable {
        int i2;
        ReentrantLock reentrantLock;
        int i3;
        ImmutableList immutableListM410of;
        FbUserSession fbUserSessionA02;
        int i4;
        final C95934eS c95934eS;
        HashMap map;
        FbUserSession fbUserSession;
        HashMap map2;
        boolean z;
        boolean z2;
        Integer num;
        QpBatchFetchAppJob qpBatchFetchAppJob;
        FbUserSession fbUserSessionA022;
        String str;
        String str2;
        switch (i) {
            case 226:
                C272118f.A01(68941);
                if (FbInjector.A02 == null) {
                    A03();
                    return;
                }
                Context context = FbInjector.A02;
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                if (context == null) {
                    C24750yX.A0F(context);
                }
                long jAxI = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(36602389901416667L);
                C24750yX.A0G(context, 0);
                if (jAxI > 0) {
                    synchronized (SimCarrierInfoLogWorker.A03) {
                        C101784pC c101784pC = new C101784pC();
                        c101784pC.A02(C0RG.A01);
                        C101814pF c101814pF = new C101814pF(SimCarrierInfoLogWorker.class, TimeUnit.HOURS, jAxI);
                        c101814pF.A00.A0B = c101784pC.A00();
                        C101904pO c101904pO = (C101904pO) c101814pF.A00();
                        C101914pP c101914pPA00 = C101914pP.A00(context);
                        C24750yX.A0C(c101914pPA00);
                        C1E6.A0E(new C44883L9z(2), C4rV.A00(c101904pO, c101914pPA00, "sim_carrier_info_logging_background_work").A00, C1E5.A01);
                        c101904pO.A02.toString();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 227:
                DebugImageTracker debugImageTracker = (DebugImageTracker) C272118f.A01(147534);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315013639578964L)) {
                    C18N.A14(debugImageTracker.A01).execute(new KSY(debugImageTracker));
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 228:
                ((UploadCrashMonitorImpl) C272118f.A01(196622)).A0B();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 229:
                AbstractC272018e.A05(196947);
                V75.A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 230:
                AbstractC272018e.A05(196947);
                V75.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 231:
                ((FbUploadManager) C272118f.A01(196933)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 232:
                RadioPowerManagerInstaller radioPowerManagerInstaller = (RadioPowerManagerInstaller) C272118f.A01(68420);
                final C114825ae c114825ae = (C114825ae) radioPowerManagerInstaller.A04.A00.get();
                InterfaceC09450Kv interfaceC09450Kv = new InterfaceC09450Kv() { // from class: X.5af
                    @Override // p000X.InterfaceC09450Kv
                    public void CO9(Context context2, Intent intent, C0NL c0nl) {
                        int i5;
                        int iA00 = C0D8.A00(1443714238);
                        C24750yX.A0G(intent, 1);
                        final int intExtra = intent.getIntExtra("pid", -1);
                        if (intExtra == -1) {
                            i5 = -958327815;
                        } else {
                            if (C24750yX.areEqual(C85873zE.A08, intent.getAction())) {
                                final C114825ae c114825ae2 = c114825ae;
                                synchronized (c114825ae2) {
                                    Map map3 = c114825ae2.A03;
                                    Integer numValueOf = Integer.valueOf(intExtra);
                                    ScheduledFuture scheduledFuture = (ScheduledFuture) map3.remove(numValueOf);
                                    if (scheduledFuture != null) {
                                        scheduledFuture.cancel(false);
                                    }
                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                                    FbUserSession fbUserSession2 = C19p.A07;
                                    C1BN.A06(interfaceC90234Iy);
                                    if (!c114825ae2.A01) {
                                        c114825ae2.A01 = true;
                                        for (NetChecker netChecker : c114825ae2.A04) {
                                            if (netChecker != null && netChecker.A0C == EnumC82853sp.A02 && netChecker.A0D == NetChecker.A0E) {
                                                netChecker.A02();
                                            }
                                        }
                                    }
                                    map3.put(numValueOf, c114825ae2.A05.schedule(new Runnable(intExtra) { // from class: X.5eb
                                        public static final String __redex_internal_original_name = "RadioPowerManager$TimeoutPidRunnable";
                                        public final int A00;

                                        {
                                            this.A00 = intExtra;
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            this.A01.A00(this.A00);
                                        }
                                    }, 120000L, TimeUnit.MILLISECONDS));
                                }
                            } else if (C24750yX.areEqual(C85873zE.A09, intent.getAction())) {
                                c114825ae.A00(intExtra);
                            }
                            i5 = 1490089498;
                        }
                        C0D8.A01(i5, iA00);
                    }
                };
                c114825ae.A00 = interfaceC09450Kv;
                C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) radioPowerManagerInstaller.A03.A00.get()));
                c1Dq.A05(interfaceC09450Kv, C85873zE.A08);
                c1Dq.A05(interfaceC09450Kv, C85873zE.A09);
                radioPowerManagerInstaller.A01 = c1Dq;
                c1Dq.A04(radioPowerManagerInstaller.A02);
                C1Dq c1Dq2 = radioPowerManagerInstaller.A01;
                C24750yX.A0F(c1Dq2);
                c1Dq2.A02().Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 233:
                ODIRPurgeJob oDIRPurgeJob = (ODIRPurgeJob) C272118f.A01(99483);
                FbUserSession fbUserSessionA023 = ((C19p) C272118f.A01(66011)).A02();
                C103044rj c103044rj = ((C103034ri) oDIRPurgeJob.A04.A00.get()).A00;
                if (c103044rj != null) {
                    long j = oDIRPurgeJob.A02;
                    long j2 = oDIRPurgeJob.A00;
                    long j3 = oDIRPurgeJob.A01;
                    C24750yX.A0G(fbUserSessionA023, 0);
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    try {
                        c103044rj.A00.purgeInstallReferrerV3(jCurrentTimeMillis - j, jCurrentTimeMillis - j2, jCurrentTimeMillis - j3);
                    } catch (Exception e) {
                        C103044rj.A00("purgev3", ConstantsKt.CAMERA_ID_FRONT, null, e.getMessage(), -1L);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 234:
                C272118f.A01(68945);
                HeavyNodeInstrumentation.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 235:
                C272118f.A01(66901);
                C28051Cd c28051Cd = AdjustExternalValueStorageAppJob.A00;
                C19A c19a = (C19A) C272118f.A01(68421);
                if (((C02P) c19a.A00.A00.get()).ordinal() == 1) {
                    C19F c19f = (C19F) C272118f.A01(65664);
                    C28051Cd c28051Cd2 = AdjustExternalValueStorageAppJob.A00;
                    long jAxM = c19f.AxM(c28051Cd2, 0L);
                    long jA00 = c19a.A00();
                    if (jA00 == jAxM) {
                        C02M.A05("FbSharedPreferencesImpl.cleanUpOrphanedExternalValues", 375446827);
                        try {
                            C19F.A04(null, c19f, "cleanUpOrphanedExternalValues", false);
                            reentrantLock = C19F.A01(c19f).A0C;
                            reentrantLock.lock();
                            try {
                                final C1F4 c1f4A01 = C19F.A01(c19f);
                                final Set setKeySet = ((C19N) C273418w.A0D(c19f.A01)).A00(C160667fs.A00).keySet();
                                C24750yX.A0G(setKeySet, 0);
                                AbstractC93754aD.A0z(c1f4A01.A06).execute(new Runnable() { // from class: X.3YQ
                                    public static final String __redex_internal_original_name = "PreferenceStorageWriter$scheduleCleanUpOrphanedExternalValues$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i5;
                                        C30741Pk c30741Pk = (C30741Pk) C273418w.A0D(c1f4A01.A07);
                                        Set set = setKeySet;
                                        C02M.A05("PrefsExternalValueStorage.cleanUpOrphanedExternalValues", 1367384861);
                                        try {
                                            if (c30741Pk.A08) {
                                                ReentrantLock reentrantLock2 = c30741Pk.A05;
                                                reentrantLock2.lock();
                                                try {
                                                    Iterator it = AbstractC061104s.A02(set, C30741Pk.A00(c30741Pk)).iterator();
                                                    while (it.hasNext()) {
                                                        C30741Pk.A01(c30741Pk, AnonymousClass001.A0h(it));
                                                    }
                                                    reentrantLock2.unlock();
                                                    i5 = -639262387;
                                                } catch (Throwable th) {
                                                    reentrantLock2.unlock();
                                                    throw th;
                                                }
                                            } else {
                                                i5 = -786075255;
                                            }
                                            C02M.A00(i5);
                                        } catch (Throwable th2) {
                                            C02M.A00(-1623233682);
                                            throw th2;
                                        }
                                    }
                                });
                                reentrantLock.unlock();
                                i3 = 1194771467;
                                C02M.A00(i3);
                            } finally {
                            }
                        } catch (Throwable th) {
                            th = th;
                            i2 = 1192185745;
                            C02M.A00(i2);
                            throw th;
                        }
                    } else {
                        C02M.A05("FbSharedPreferencesImpl.adjustExternalValues", -810477415);
                        try {
                            C19F.A04(null, c19f, "adjustExternalValues", false);
                            reentrantLock = C19F.A01(c19f).A0C;
                            reentrantLock.lock();
                            try {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                C0M4 c0m4 = c19f.A01.A00;
                                Iterator itA10 = AnonymousClass001.A10(((C19N) c0m4.get()).A00(new C29977E3s(c19f, 31)));
                                while (itA10.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                    mapA0w.put(new C28051Cd(AnonymousClass001.A0j(entryA13)), entryA13.getValue());
                                }
                                Iterator itA102 = AnonymousClass001.A10(((C19N) c0m4.get()).A00(C160657fr.A00));
                                while (itA102.hasNext()) {
                                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                    C0M4 c0m42 = c19f.A04.A00;
                                    String strA02 = ((C30741Pk) c0m42.get()).A02(AnonymousClass001.A0j(entryA132));
                                    if (strA02 != null && !((C30741Pk) c0m42.get()).A03(strA02)) {
                                        mapA0w.put(new C28051Cd(AnonymousClass001.A0j(entryA132)), strA02);
                                    }
                                }
                                C19F.A05(c19f, mapA0w, C18170lm.A00, true, false, false);
                                C48c c48cEdit = c19f.edit();
                                c48cEdit.CkB(c28051Cd2, jA00);
                                c48cEdit.commit();
                                reentrantLock.unlock();
                                i3 = -1961515215;
                                C02M.A00(i3);
                            } finally {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i2 = -2129073865;
                            C02M.A00(i2);
                            throw th;
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 236:
                C1F4 c1f4 = (C1F4) ((FbSharedPreferencesWriteLatch) AbstractC272018e.A05(66902)).A00.A00.get();
                c1f4.A0E = true;
                if (c1f4.A0E) {
                    c1f4.A00(true);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 237:
                AbstractC272018e.A05(131246);
                C105634xf c105634xf = (C105634xf) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 131738);
                synchronized (c105634xf.A01) {
                    immutableListM410of = ImmutableList.m410of();
                    C24750yX.A0C(immutableListM410of);
                }
                Iterator<E> it = immutableListM410of.iterator();
                while (it.hasNext()) {
                    AbstractC152327Ap abstractC152327Ap = (AbstractC152327Ap) it.next();
                    C24750yX.A0F(abstractC152327Ap);
                    C105634xf.A00(new C157377Zt(), c105634xf, abstractC152327Ap);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 238:
                AbstractC272018e.A05(131246);
                fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                i4 = 131738;
                AbstractC29061Hl.A06(fbUserSessionA02, i4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 239:
                AbstractC272018e.A05(131247);
                fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                i4 = 131122;
                AbstractC29061Hl.A06(fbUserSessionA02, i4);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 240:
                AbstractC272018e.A05(131247);
                c95934eS = (C95934eS) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 131122);
                fbUserSession = c95934eS.A05;
                if (!C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, ConstantsKt.CAMERA_ID_FRONT)) {
                    synchronized (c95934eS.A0D) {
                        map2 = new HashMap(c95934eS.A0I);
                        z = c95934eS.A02;
                        c95934eS.A02 = true;
                        z2 = c95934eS.A01;
                    }
                    Iterator itA103 = AnonymousClass001.A10(map2);
                    while (itA103.hasNext()) {
                        Map.Entry entryA133 = AnonymousClass001.A13(itA103);
                        AbstractC152327Ap abstractC152327Ap2 = (AbstractC152327Ap) entryA133.getKey();
                        Object value = entryA133.getValue();
                        C273418w.A0G(c95934eS.A0A);
                        C24750yX.A0F(abstractC152327Ap2);
                        if (C24750yX.areEqual(value, "REGISTERED")) {
                            C95934eS.A03(c95934eS, abstractC152327Ap2, "REGISTERED");
                        } else {
                            C24750yX.A0G(abstractC152327Ap2, 0);
                            abstractC152327Ap2.A00(c95934eS.A03, fbUserSession);
                        }
                    }
                    if (!z && !z2) {
                        ((InterfaceC163807l5) C273418w.A0D(c95934eS.A07)).CmW(c95934eS.A0B);
                    }
                    C95934eS.A01(c95934eS);
                    c95934eS.A06();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 241:
                AbstractC272018e.A05(131247);
                FbUserSession fbUserSessionA024 = ((C19p) C272118f.A01(66011)).A02();
                C95934eS c95934eS2 = (C95934eS) AbstractC29061Hl.A06(fbUserSessionA024, 131122);
                C24750yX.A0G(fbUserSessionA024, 0);
                if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c95934eS2.A08.A00.get())).Ac4(36311191119137700L) && !C24750yX.areEqual(((FbUserSessionImpl) fbUserSessionA024).A00, ConstantsKt.CAMERA_ID_FRONT)) {
                    synchronized (c95934eS2.A0D) {
                        map = new HashMap(c95934eS2.A0I);
                    }
                    Iterator itA104 = AnonymousClass001.A10(map);
                    while (itA104.hasNext()) {
                        C24750yX.A0F(AnonymousClass001.A13(itA104).getKey());
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 242:
                AbstractC272018e.A05(131247);
                c95934eS = (C95934eS) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 131122);
                AtomicReference atomicReference = c95934eS.A0J;
                if (atomicReference.get() == null) {
                    InterfaceC165407nu interfaceC165407nu = new InterfaceC165407nu() { // from class: X.4ej
                        @Override // p000X.InterfaceC165407nu
                        public void CYV(final C4N1 c4n1) {
                            C95934eS c95934eS3 = c95934eS;
                            synchronized (c95934eS3.A0C) {
                                C06A c06a = c95934eS3.A04;
                                c06a.put(c4n1, Integer.valueOf(((Number) c06a.getOrDefault(c4n1, 0)).intValue() + 1));
                            }
                            final C96114ek c96114ek = (C96114ek) c95934eS3.A06.A00.get();
                            final int i5 = C95934eS.A00(c95934eS3).A04.get();
                            final int i6 = C95934eS.A00(c95934eS3).A03.get();
                            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c96114ek.A04.get())).Ac4(36311242663136199L)) {
                                C0M4 c0m43 = c96114ek.A07;
                                InterfaceC140006gt interfaceC140006gtA02 = ((C139996gs) c0m43.get()).A02(c4n1);
                                if (interfaceC140006gtA02 != null) {
                                    interfaceC140006gtA02.BiY("bg_prefetch_num", i5);
                                }
                                InterfaceC140006gt interfaceC140006gtA022 = ((C139996gs) c0m43.get()).A02(c4n1);
                                if (interfaceC140006gtA022 != null) {
                                    interfaceC140006gtA022.BiY("bg_prerender_num", i6);
                                }
                                C96114ek.A01(c96114ek).execute(new Runnable() { // from class: X.86B
                                    public static final String __redex_internal_original_name = "QPLDataNavigationLogger$14";

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C0M4 c0m44 = c96114ek.A06;
                                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) c0m44.get();
                                        C4N1 c4n12 = c4n1;
                                        lightweightQuickPerformanceLogger.markerAnnotate(25821186, C96114ek.A00(c4n12), "bg_prefetch_num", i5);
                                        ((LightweightQuickPerformanceLogger) c0m44.get()).markerAnnotate(25821186, C96114ek.A00(c4n12), "bg_prerender_num", i6);
                                    }
                                });
                            }
                        }

                        @Override // p000X.InterfaceC165407nu
                        public void CYk(C4N1 c4n1) {
                            C24750yX.A0G(c4n1, 0);
                            C95934eS c95934eS3 = c95934eS;
                            synchronized (c95934eS3.A0C) {
                                C06A c06a = c95934eS3.A04;
                                int iIntValue = ((Number) c06a.getOrDefault(c4n1, 1)).intValue() - 1;
                                if (iIntValue == 0) {
                                    c06a.remove(c4n1);
                                } else {
                                    c06a.put(c4n1, Integer.valueOf(iIntValue));
                                }
                            }
                        }
                    };
                    if (C1GT.A00(atomicReference, null, interfaceC165407nu)) {
                        ((C96114ek) C273418w.A0D(c95934eS.A06)).A05(interfaceC165407nu);
                    }
                }
                fbUserSession = c95934eS.A05;
                if (!C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, ConstantsKt.CAMERA_ID_FRONT)) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 243:
                AbstractC272018e.A05(131247);
                C95934eS c95934eS3 = (C95934eS) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 131122);
                synchronized (c95934eS3.A0D) {
                    Iterator itA12 = AnonymousClass001.A12(c95934eS3.A0I);
                    while (itA12.hasNext()) {
                        AnonymousClass001.A13(itA12).getKey();
                    }
                }
                synchronized (c95934eS3.A0C) {
                    c95934eS3.A00 = null;
                    c95934eS3.A0G.clear();
                    c95934eS3.A0F.clear();
                }
                Deque deque = c95934eS3.A0E;
                synchronized (deque) {
                    while (!deque.isEmpty()) {
                        Object objPoll = deque.poll();
                        C24750yX.A0C(objPoll);
                        Future future = (Future) ((WeakReference) objPoll).get();
                        if (future != null) {
                            future.cancel(false);
                        }
                    }
                }
                AtomicReference atomicReference2 = c95934eS3.A0J;
                C96104ej c96104ej = (C96104ej) atomicReference2.get();
                if (c96104ej != null && C1GT.A00(atomicReference2, c96104ej, null)) {
                    ((C96114ek) C273418w.A0D(c95934eS3.A06)).A06(c96104ej);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 244:
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) C272118f.A01(65606);
                DefaultPresenceManager.A0D(((C19p) C272118f.A01(66011)).A02(), defaultPresenceManager);
                if (DefaultPresenceManager.A06(defaultPresenceManager).A00() == C0RG.A0Y) {
                    DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "[presence] onAppJobLoginComplete - starting presence session", C18N.A1Z());
                    defaultPresenceManager.A0o.ALR(defaultPresenceManager.A0i);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 245:
                DefaultPresenceManager defaultPresenceManager2 = (DefaultPresenceManager) C272118f.A01(65606);
                if (DefaultPresenceManager.A06(defaultPresenceManager2).A00() == C0RG.A0Y) {
                    DefaultPresenceManager.A02(defaultPresenceManager2).A02("DefaultPresenceManager", "[presence] onAppJobLogoutComplete - starting presence session cleanup", new Object[0]);
                    defaultPresenceManager2.A0o.AFr(C0RG.A03);
                    synchronized (defaultPresenceManager2) {
                        DefaultPresenceManager.A02(defaultPresenceManager2).A02("DefaultPresenceManager", "[presence] Clearing clearPresenceCache dgw transport", new Object[0]);
                        DefaultPresenceManager.A0H(defaultPresenceManager2);
                        DefaultPresenceManager.A0G(defaultPresenceManager2);
                        DefaultPresenceManager.A0N(defaultPresenceManager2, true);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 246:
                ((C46M) ((PresenceAfterUILoadedInitializer) C272118f.A01(66395)).A00.A00.get()).ARs();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 247:
                C272118f.A01(101339);
                UiiDetectorInitAppJob.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 248:
                ((PublisherInitializer) C272118f.A01(196848)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 249:
                UserFlowJSIProvider.userFlowInstance = new UserFlowJSI((UserFlowLogger) ((InitUserFlowJSI) C272118f.A01(68947)).A00.A00.get());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 250:
                QuickPromotionEventManager quickPromotionEventManager = (QuickPromotionEventManager) C272118f.A01(98705);
                C1Dq c1Dq3 = new C1Dq((C4DX) quickPromotionEventManager.A03);
                c1Dq3.A05(new C30201ECu(quickPromotionEventManager, 19), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                quickPromotionEventManager.A01 = c1Dq3.A02();
                FbNetworkManager fbNetworkManager = quickPromotionEventManager.A04;
                if (fbNetworkManager.A0R()) {
                    try {
                        num = fbNetworkManager.A0Q() ? C0RG.A01 : C0RG.A0C;
                    } catch (NoSuchMethodError unused) {
                        num = C0RG.A00;
                    }
                    quickPromotionEventManager.A02 = num;
                }
                C4EB c4eb = quickPromotionEventManager.A01;
                C24750yX.A0F(c4eb);
                c4eb.Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 251:
                qpBatchFetchAppJob = (QpBatchFetchAppJob) C272118f.A01(131665);
                fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314854728082333L)) {
                    str = "AppForeground";
                    QpBatchFetchAppJob.A00(fbUserSessionA022, qpBatchFetchAppJob, str);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 252:
                qpBatchFetchAppJob = (QpBatchFetchAppJob) C272118f.A01(131665);
                fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314854728147870L)) {
                    str = "LoginQueriesComplete";
                    QpBatchFetchAppJob.A00(fbUserSessionA022, qpBatchFetchAppJob, str);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 253:
                ((L8T) C272118f.A01(132818)).A05();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 254:
                ((L8T) C272118f.A01(132818)).A04();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 255:
                PulsarAppJob pulsarAppJob = (PulsarAppJob) C272118f.A01(99095);
                synchronized (pulsarAppJob) {
                    ScheduledFuture scheduledFuture = pulsarAppJob.A00;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                    }
                    String str3 = null;
                    pulsarAppJob.A00 = null;
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                    FbUserSession fbUserSession2 = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    if (mobileConfigUnsafeContext.Ac4(36313622070500844L)) {
                        str3 = "DEFAULT";
                        str2 = "PULSAR_ALL_TRANSPORT";
                    } else if (mobileConfigUnsafeContext.Ac4(36313622070697455L)) {
                        str3 = "LONG_DURATION";
                        str2 = "PULSAR_ALL_TRANSPORT_LONG_DURATION";
                    } else if (mobileConfigUnsafeContext.Ac4(36313622070631918L)) {
                        str3 = "LARGE_PAYLOAD";
                        str2 = "PULSAR_ALL_TRANSPORT_LARGE_PAYLOAD";
                    } else if (mobileConfigUnsafeContext.Ac4(36313622070566381L)) {
                        str3 = "AMENDMENT";
                        str2 = "PULSAR_ALL_TRANSPORT_AMENDMENT";
                    } else {
                        str2 = null;
                    }
                    if (str3 == null || str2 == null) {
                        if (Math.random() <= mobileConfigUnsafeContext.AkJ(37157557374419322L)) {
                            pulsarAppJob.A00 = AbstractC93754aD.A0z(pulsarAppJob.A01).schedule(new HDN(fbUserSessionA06, pulsarAppJob), 30L, TimeUnit.SECONDS);
                        }
                    } else {
                        pulsarAppJob.A00 = AbstractC93754aD.A0z(pulsarAppJob.A01).schedule(new RunnableC36098HEo(fbUserSessionA06, pulsarAppJob, str2, str3), 30L, TimeUnit.SECONDS);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 256:
                PulsarAppJob pulsarAppJob2 = (PulsarAppJob) C272118f.A01(99095);
                synchronized (pulsarAppJob2) {
                    ScheduledFuture scheduledFuture2 = pulsarAppJob2.A00;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(true);
                    }
                    pulsarAppJob2.A00 = null;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            default:
                A06(i);
                return;
        }
    }

    public static void A0B(ContentValues contentValues, Context context, Uri uri, MuteStatusUpdateAppJob muteStatusUpdateAppJob) {
        ContentProviderClient contentProviderClientA00;
        try {
            try {
            } catch (Exception e) {
                e = e;
                contentProviderClientA00 = null;
            }
            if (!muteStatusUpdateAppJob.A05) {
                context.getContentResolver().update(uri, contentValues, null, null);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
            }
            contentProviderClientA00 = C09J.A00(context.getContentResolver(), uri, 1476346014);
            if (contentProviderClientA00 == null) {
                throw AnonymousClass002.A05(uri, "Failed to acquire provider: ", AnonymousClass001.A0k());
            }
            try {
                contentProviderClientA00.update(uri, contentValues, null, null);
            } catch (Exception e2) {
                e = e2;
                C18960nH.A0Q("MuteStatusUpdateAppJob", e, AnonymousClass001.A0Z(uri, "Failed to update isAppActive status for ", AnonymousClass001.A0k()));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
            }
            ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
        } finally {
            if (contentProviderClientA00 != null) {
                contentProviderClientA00.release();
            }
        }
    }

    public static void A0C(ConnectivityManager connectivityManager, Runnable runnable) {
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), new C64332vm(runnable, 1));
    }

    public static void A0D(C0SJ c0sj, C63012tB c63012tB, DeviceConditionHelper deviceConditionHelper, Object obj, Object obj2, Object obj3) {
        c0sj.put("android.net.wifi.STATE_CHANGE", obj3);
        C0SJ c0sj2 = ((C0ym) c63012tB).A01;
        if (c0sj2 == null) {
            C24750yX.A0O("actionMap");
            throw C0RU.createAndThrow();
        }
        c0sj2.put("android.net.conn.CONNECTIVITY_CHANGE", obj2);
        deviceConditionHelper.A00 = c63012tB;
        Context context = deviceConditionHelper.A04;
        C03Z.A00(c63012tB, context, new IntentFilter("android.net.wifi.supplicant.CONNECTION_CHANGE"));
        C03Z.A00(deviceConditionHelper.A00, context, new IntentFilter("android.net.wifi.STATE_CHANGE"));
        C03Z.A00(deviceConditionHelper.A00, context, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        deviceConditionHelper.A01 = new Ny7(obj, deviceConditionHelper, 0);
        C0M4 c0m4 = deviceConditionHelper.A06;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28051Cd c28051Cd = AbstractC117045ei.A00;
        fbSharedPreferencesA0Q.CmX(deviceConditionHelper.A01, c28051Cd);
        deviceConditionHelper.A03 = C18N.A0Q(c0m4).Ac7(c28051Cd, false);
        A00();
    }

    public static void A0E(C62112rg c62112rg, ZawgyiFontDetectorIntegration zawgyiFontDetectorIntegration) {
        A0F(c62112rg, zawgyiFontDetectorIntegration.A00.A00);
        A00();
    }

    public static void A0F(C62112rg c62112rg, C0M4 c0m4) {
        C77443ii c77443iiA01 = ((C77413if) c0m4.get()).A01();
        c62112rg.A69("combined_letters_width", Integer.valueOf(c77443iiA01.A01));
        c0m4.get();
        int iIntValue = C77413if.A00(c77443iiA01).intValue();
        c62112rg.A7f("detected_burmese_font_support", iIntValue != 3 ? iIntValue != 2 ? iIntValue != 1 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "UNICODE" : "ZAWGYI" : "NONE");
        c62112rg.A69("sdk_version", Integer.valueOf(c77443iiA01.A03));
        c62112rg.A69("single_letter_width", Integer.valueOf(c77443iiA01.A02));
        c62112rg.A69("aforementioned_width", Integer.valueOf(c77443iiA01.A00));
        c62112rg.Beo();
    }

    public static void A0G(C1LI c1li, UniqueFamilyDeviceIdBroadcastSender uniqueFamilyDeviceIdBroadcastSender) {
        C273418w c273418wA00 = C273518x.A00(114698);
        C1G8 c1g8A00 = ((C28601Fl) C273418w.A0D(uniqueFamilyDeviceIdBroadcastSender.A04)).A00();
        if (c1g8A00 != null) {
            C5Xr c5Xr = (C5Xr) C273418w.A0D(uniqueFamilyDeviceIdBroadcastSender.A01);
            C273418w.A0E(c5Xr.A01).execute(new RunnableC114225Xs(c5Xr, c1g8A00.A01, ((C30851Pw) C273418w.A0D(c273418wA00)).A03(), c1li.A01()));
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0H(ApkTestingExposureLogger apkTestingExposureLogger, C0M4 c0m4) {
        String installerPackageName;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(apkTestingExposureLogger.A02), C18M.A00(930));
        if (c62112rgA0A.isSampled()) {
            try {
                installerPackageName = ((PackageManager) C273418w.A0D(apkTestingExposureLogger.A03)).getInstallerPackageName((String) C273418w.A0D(apkTestingExposureLogger.A04));
            } catch (IllegalArgumentException unused) {
            }
            if (installerPackageName == null) {
                installerPackageName = "";
            }
            int iA00 = ((C1LI) C273418w.A0D(apkTestingExposureLogger.A01)).A00();
            C1GO c1go = (C1GO) c0m4.get();
            C1GO.A02(c1go);
            int iA07 = (int) AbstractC93734aB.A07(c1go.A0W);
            c62112rgA0A.A69(AnonymousClass000.A00(212), Integer.valueOf(iA00));
            c62112rgA0A.A7f("installer", installerPackageName);
            c62112rgA0A.A69(AbstractC50862Ofx.A00(17), Integer.valueOf(iA07));
            c62112rgA0A.Beo();
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0I(FbUserSession fbUserSession, ZawgyiFontDetectorIntegration zawgyiFontDetectorIntegration) {
        C0M4 c0m4 = zawgyiFontDetectorIntegration.A00.A00;
        Integer numA02 = ((C77413if) c0m4.get()).A02();
        C84803wu c84803wu = new C84803wu() { // from class: X.55r
        };
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        int iIntValue = numA02.intValue();
        GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(anonymousClass067, iIntValue != 3 ? iIntValue != 2 ? iIntValue != 1 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "UNICODE" : "ZAWGYI" : "NONE", "font_capability"), ((C84783ws) c84803wu).A00, "input");
        FbInjector.A00();
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C99824lL c99824lL = new C99824lL(c84803wu);
        AbstractC93734aB.A1N(c99824lL, 881081412356415L);
        C1E6.A0D(new C190358xp(0), c1obA02.A05(c99824lL, C1081055s.A01));
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "myanmar_zawgyi_detection_v2");
        if (c62112rgA0A.isSampled()) {
            A0F(c62112rgA0A, c0m4);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0J(final FbUserSession fbUserSession, final ConnectionStatusMonitorInitializer connectionStatusMonitorInitializer) {
        if (C18N.A1X(C1CO.A08(), 36313287067573230L)) {
            Runnable runnable = new Runnable() { // from class: X.5f7
                public static final String __redex_internal_original_name = "ConnectionStatusMonitorInitializer$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    ((C4F2) C272118f.A01(66246)).BTJ(fbUserSession);
                }
            };
            C1IT c1it = (C1IT) C272118f.A01(67028);
            C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
            c1i7.A01 = runnable;
            c1i7.A03("UnifiedBannerConnectionStatusMonitor");
            c1i7.A02("Background");
            c1it.A03(c1i7.A01(), "KeepExisting");
        } else {
            ((C4F2) C272118f.A01(66246)).BTJ(fbUserSession);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0K(FbUserSession fbUserSession, OrcaConnectFunnelXplatAppJob orcaConnectFunnelXplatAppJob, Date date) {
        String strA02;
        C78343kV.A03.A05("OrcaConnectFunnelXplatAppJob", "Uploading pending cold-start connect funnel logs, if any exist.", new Object[0]);
        orcaConnectFunnelXplatAppJob.A01.A00.get();
        String strA0Z = AbstractC10760Rg.A0Z("file://", C101714ov.A00(fbUserSession).getPath());
        C0v3 c0v3 = C0v3.A0B;
        if (c0v3 != null) {
            strA02 = "psd_null";
            if (c0v3.A03(c0v3.A07) != null) {
                C20390pk c20390pkA01 = C20390pk.A01(c0v3, false);
                if (c20390pkA01.A07) {
                    strA02 = c20390pkA01.A02();
                }
            }
            if (strA02 == null) {
                strA02 = XplatRemoteAsset.UNKNOWN;
            }
        }
        ConnectFunnel.CProxy.uploadLogsAtColdStartIfNecessary(strA0Z, date, strA02, null, null);
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0L(FbUserSession fbUserSession, M4APSIAppJob m4APSIAppJob) throws IOException {
        Context contextA0D = C18N.A0D();
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16585);
        int iA08 = C18N.A08(C1CO.A08(), 36607140136886355L);
        int iA082 = C18N.A08(C1CO.A08(), 36607140136820818L);
        long jA05 = m4APSIAppJob.A00.A05() / 1048576;
        C28051Cd c28051CdA00 = new C29071Hm(fbUserSession).A00("psi _has_indexing_finsihed");
        C18N.A1I(C273418w.A0A(m4APSIAppJob.A03), c28051CdA00, false);
        if (C18N.A1X(C1CO.A08(), 36325665158683311L) || jA05 < iA082) {
            String strA00 = AbstractC40451pf.A00(contextA0D);
            if (strA00 != null) {
                L7B l7b = C101754p6.A00;
                C101754p6 c101754p6 = new C101754p6((C4GJ) c273418wA02.A00.get());
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(2);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C49638Nry(c101754p6, mailboxFutureImpl, strA00, 1))) {
                    mailboxFutureImpl.cancel(false);
                }
            }
        } else if (jA05 > iA08) {
            if (C18N.A1X(C1CO.A08(), 36325665159535287L)) {
                C1IT c1it = (C1IT) C273418w.A0D(m4APSIAppJob.A02);
                C1I7 c1i7 = (C1I7) C273418w.A0D(m4APSIAppJob.A01);
                c1i7.A01 = new RunnableC28866Di3(fbUserSession, c273418wA02, m4APSIAppJob, c28051CdA00);
                c1i7.A03("MessengerPSIInitialization");
                c1i7.A02("Background");
                c1it.A03(c1i7.A01(), "ReplaceExisting");
            } else {
                M4APSIAppJob.A00(fbUserSession, (C4GJ) C273418w.A0D(c273418wA02), m4APSIAppJob, c28051CdA00);
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0M(final C99414kg c99414kg) throws Exception {
        try {
            C99444kj c99444kj = c99414kg.A01;
            OTI oti = new OTI() { // from class: X.4kl
                @Override // p000X.OTI
                public void BzR(List list, boolean z) throws Exception {
                    C24750yX.A0G(list, 0);
                    if (list.size() >= 2 && !C100314mH.A08(list)) {
                        C99454kk c99454kk = c99414kg.A00;
                        AnonymousClass473 anonymousClass473 = c99454kk.A00;
                        AbstractC99654l4.A04(c99454kk.A0E, anonymousClass473);
                        AbstractC99654l4.A04(c99454kk.A0D, anonymousClass473);
                        c99454kk.A02(list);
                        return;
                    }
                    C99414kg c99414kg2 = c99414kg;
                    try {
                        final C99444kj c99444kj2 = c99414kg2.A01;
                        final C99724lB c99724lB = new C99724lB(c99414kg2);
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) "AUTOFILL_DATA");
                        C24750yX.A0C(immutableListM411of);
                        try {
                            Object objInvoke = C99734lC.class.getMethod("create", null).invoke(null, null);
                            if (objInvoke == null) {
                                C24750yX.A0K(objInvoke, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillFetchContactDataQuery.BuilderForDataSources");
                                throw C0RU.createAndThrow();
                            }
                            C99744lD c99744lD = (C99744lD) objInvoke;
                            c99744lD.A01.A07("data_sources", immutableListM411of);
                            InterfaceC89604Fx interfaceC89604FxACR = c99744lD.ACR();
                            AbstractC99534ks.A01(EnumC99524kr.A03, c99444kj2.A02, c99444kj2.A04);
                            AbstractC99564kv.A00(c99444kj2.A00, c99444kj2.A03, C0RG.A0C).ASb(new C44881L9x(c99444kj2, 2), new InterfaceC162207iM() { // from class: X.4lI
                                /* JADX WARN: Type inference failed for: r8v1, types: [com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesSourceModel, java.lang.String] */
                                @Override // p000X.InterfaceC162207iM
                                public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
                                    InterfaceC50780OeA interfaceC50780OeAAaP;
                                    Object next;
                                    String value;
                                    EnumC99904lX enumC99904lX;
                                    ContactEntryModel contactEntryModel;
                                    ContactEntryModel contactEntryModel2;
                                    InterfaceC60195UDa interfaceC60195UDaBOU;
                                    InterfaceC50830Oey interfaceC50830Oey;
                                    InterfaceC50670OcO interfaceC50670OcO = (InterfaceC50670OcO) interfaceC50532OXf.BAr();
                                    if (interfaceC50670OcO == null || (interfaceC50780OeAAaP = interfaceC50670OcO.AaP()) == null) {
                                        C99444kj c99444kj3 = c99444kj2;
                                        C99434ki c99434ki = c99444kj3.A02;
                                        String str = c99444kj3.A04;
                                        EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                                        Integer num = C0RG.A00;
                                        AbstractC99534ks.A00(enumC99524kr, c99434ki, num, num, str, null);
                                        return;
                                    }
                                    Iterator<E> it = interfaceC50780OeAAaP.AaR().iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        } else {
                                            next = it.next();
                                            if (((InterfaceC50779Oe9) next).BEq() == EnumC99874lS.AUTOFILL_DATA) {
                                                break;
                                            }
                                        }
                                    }
                                    InterfaceC50779Oe9 interfaceC50779Oe9 = (InterfaceC50779Oe9) next;
                                    C99444kj c99444kj4 = c99444kj2;
                                    if (interfaceC50779Oe9 == null || (interfaceC50830Oey = (InterfaceC50830Oey) AbstractC12100Xa.A0V(interfaceC50779Oe9.AiR())) == null) {
                                        value = null;
                                        ContactValuesModel contactValuesModel = new ContactValuesModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                                        enumC99904lX = EnumC99904lX.A03;
                                        contactEntryModel = new ContactEntryModel(contactValuesModel, null, enumC99904lX, null, null, null, null, null, null);
                                    } else {
                                        value = null;
                                        ContactValuesModel contactValuesModel2 = new ContactValuesModel(interfaceC50830Oey.AlW(), interfaceC50830Oey.AqF(), interfaceC50830Oey.Anw(), null, interfaceC50830Oey.AY3(), interfaceC50830Oey.AY5(), interfaceC50830Oey.AY7(), interfaceC50830Oey.AXv(), interfaceC50830Oey.AXx(), interfaceC50830Oey.AXz(), interfaceC50830Oey.AY1(), interfaceC50830Oey.B6j(), interfaceC50830Oey.BGB(), interfaceC50830Oey.BI5(), interfaceC50830Oey.BI7(), interfaceC50830Oey.BI9(), interfaceC50830Oey.BIB(), interfaceC50830Oey.BID(), interfaceC50830Oey.BIF(), interfaceC50830Oey.BIH(), interfaceC50830Oey.Agq(), null);
                                        C99424kh c99424kh = c99444kj4.A01;
                                        C28471Ev c28471Ev = AbstractC99644l3.A0R;
                                        InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
                                        C1DO c1do = C1DO.A0A;
                                        String strA03 = interfaceC90164Io.AcC(c28471Ev, c1do) ? C99444kj.A03(interfaceC50830Oey.AlX(), interfaceC50830Oey.B5J(), interfaceC50830Oey.Axi()) : interfaceC50830Oey.AmO();
                                        InterfaceC90164Io interfaceC90164Io2 = c99424kh.A00;
                                        String string = null;
                                        String strAlX = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50830Oey.AlX() : null;
                                        String strB5J = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50830Oey.B5J() : null;
                                        String strAxi = interfaceC90164Io2.AcC(c28471Ev, c1do) ? interfaceC50830Oey.Axi() : null;
                                        int iBMK = interfaceC50830Oey.BMK();
                                        Integer numValueOf = Integer.valueOf(iBMK);
                                        if (iBMK != 0 && numValueOf != null) {
                                            string = numValueOf.toString();
                                        }
                                        enumC99904lX = EnumC99904lX.A03;
                                        contactEntryModel = new ContactEntryModel(contactValuesModel2, null, enumC99904lX, strA03, string, null, strAxi, strB5J, strAlX);
                                    }
                                    if (interfaceC50532OXf.Apw() == EnumC94414bQ.A06) {
                                        C99434ki c99434ki2 = c99444kj4.A02;
                                        String str2 = c99444kj4.A04;
                                        List listSingletonList = Collections.singletonList(contactEntryModel);
                                        C24750yX.A0C(listSingletonList);
                                        AbstractC99534ks.A02(c99434ki2, str2, C100314mH.A06(listSingletonList));
                                    }
                                    InterfaceC50780OeA interfaceC50780OeAAaP2 = interfaceC50670OcO.AaP();
                                    if (interfaceC50780OeAAaP2 == null || (interfaceC60195UDaBOU = interfaceC50780OeAAaP2.BOU()) == null) {
                                        ?? r8 = value;
                                        String str3 = value;
                                        String str4 = value;
                                        String str5 = value;
                                        String str6 = value;
                                        String str7 = value;
                                        contactEntryModel2 = new ContactEntryModel(new ContactValuesModel(null, value, value, r8, value, str3, str4, str5, str6, value, str7, value, value, value, value, value, value, value, value, value, value, value), r8, enumC99904lX, str3, str4, str5, str6, value, str7);
                                    } else {
                                        UDO udoAlV = interfaceC60195UDaBOU.AlV();
                                        String value2 = udoAlV != null ? udoAlV.getValue() : value;
                                        UDQ udqAqE = interfaceC60195UDaBOU.AqE();
                                        String value3 = udqAqE != null ? udqAqE.getValue() : value;
                                        UDP udpAnv = interfaceC60195UDaBOU.Anv();
                                        String value4 = udpAnv != null ? udpAnv.getValue() : value;
                                        UDJ udjAY2 = interfaceC60195UDaBOU.AY2();
                                        String value5 = udjAY2 != null ? udjAY2.getValue() : value;
                                        UDK udkAY4 = interfaceC60195UDaBOU.AY4();
                                        String value6 = udkAY4 != null ? udkAY4.getValue() : value;
                                        UDL udlAY6 = interfaceC60195UDaBOU.AY6();
                                        String value7 = udlAY6 != null ? udlAY6.getValue() : value;
                                        UDF udfAXu = interfaceC60195UDaBOU.AXu();
                                        String value8 = udfAXu != null ? udfAXu.getValue() : value;
                                        UDG udgAXw = interfaceC60195UDaBOU.AXw();
                                        String value9 = udgAXw != null ? udgAXw.getValue() : value;
                                        UDH udhAXy = interfaceC60195UDaBOU.AXy();
                                        if (udhAXy != null) {
                                            value = udhAXy.getValue();
                                        }
                                        UDI udiAY0 = interfaceC60195UDaBOU.AY0();
                                        String value10 = udiAY0 != null ? udiAY0.getValue() : null;
                                        UDR udrB6i = interfaceC60195UDaBOU.B6i();
                                        String value11 = udrB6i != null ? udrB6i.getValue() : null;
                                        UDS udsBGA = interfaceC60195UDaBOU.BGA();
                                        String value12 = udsBGA != null ? udsBGA.getValue() : null;
                                        UDT udtBI4 = interfaceC60195UDaBOU.BI4();
                                        String value13 = udtBI4 != null ? udtBI4.getValue() : null;
                                        UDU uduBI6 = interfaceC60195UDaBOU.BI6();
                                        String value14 = uduBI6 != null ? uduBI6.getValue() : null;
                                        UDV udvBI8 = interfaceC60195UDaBOU.BI8();
                                        String value15 = udvBI8 != null ? udvBI8.getValue() : null;
                                        UDW udwBIA = interfaceC60195UDaBOU.BIA();
                                        String value16 = udwBIA != null ? udwBIA.getValue() : null;
                                        UDX udxBIC = interfaceC60195UDaBOU.BIC();
                                        String value17 = udxBIC != null ? udxBIC.getValue() : null;
                                        UDY udyBIE = interfaceC60195UDaBOU.BIE();
                                        String value18 = udyBIE != null ? udyBIE.getValue() : null;
                                        UDZ udzBIG = interfaceC60195UDaBOU.BIG();
                                        String value19 = udzBIG != null ? udzBIG.getValue() : null;
                                        UDM udmAgp = interfaceC60195UDaBOU.Agp();
                                        String value20 = udmAgp != null ? udmAgp.getValue() : null;
                                        UDN udnAgs = interfaceC60195UDaBOU.Ags();
                                        ContactValuesModel contactValuesModel3 = new ContactValuesModel(value2, value3, value4, null, value5, value6, value7, value8, value9, value, value10, value11, value12, value13, value14, value15, value16, value17, value18, value19, value20, udnAgs != null ? udnAgs.getValue() : null);
                                        UDO udoAlV2 = interfaceC60195UDaBOU.AlV();
                                        Integer numA01 = C99444kj.A01(udoAlV2 != null ? udoAlV2.BEq() : null);
                                        UDQ udqAqE2 = interfaceC60195UDaBOU.AqE();
                                        Integer numA012 = C99444kj.A01(udqAqE2 != null ? udqAqE2.BEq() : null);
                                        UDP udpAnv2 = interfaceC60195UDaBOU.Anv();
                                        Integer numA013 = C99444kj.A01(udpAnv2 != null ? udpAnv2.BEq() : null);
                                        UDJ udjAY22 = interfaceC60195UDaBOU.AY2();
                                        Integer numA014 = C99444kj.A01(udjAY22 != null ? udjAY22.BEq() : null);
                                        UDK udkAY42 = interfaceC60195UDaBOU.AY4();
                                        Integer numA015 = C99444kj.A01(udkAY42 != null ? udkAY42.BEq() : null);
                                        UDL udlAY62 = interfaceC60195UDaBOU.AY6();
                                        Integer numA016 = C99444kj.A01(udlAY62 != null ? udlAY62.BEq() : null);
                                        UDF udfAXu2 = interfaceC60195UDaBOU.AXu();
                                        Integer numA017 = C99444kj.A01(udfAXu2 != null ? udfAXu2.BEq() : null);
                                        UDG udgAXw2 = interfaceC60195UDaBOU.AXw();
                                        Integer numA018 = C99444kj.A01(udgAXw2 != null ? udgAXw2.BEq() : null);
                                        UDH udhAXy2 = interfaceC60195UDaBOU.AXy();
                                        Integer numA019 = C99444kj.A01(udhAXy2 != null ? udhAXy2.BEq() : null);
                                        UDI udiAY02 = interfaceC60195UDaBOU.AY0();
                                        Integer numA0110 = C99444kj.A01(udiAY02 != null ? udiAY02.BEq() : null);
                                        UDR udrB6i2 = interfaceC60195UDaBOU.B6i();
                                        Integer numA0111 = C99444kj.A01(udrB6i2 != null ? udrB6i2.BEq() : null);
                                        UDS udsBGA2 = interfaceC60195UDaBOU.BGA();
                                        Integer numA0112 = C99444kj.A01(udsBGA2 != null ? udsBGA2.BEq() : null);
                                        UDT udtBI42 = interfaceC60195UDaBOU.BI4();
                                        Integer numA0113 = C99444kj.A01(udtBI42 != null ? udtBI42.BEq() : null);
                                        UDU uduBI62 = interfaceC60195UDaBOU.BI6();
                                        Integer numA0114 = C99444kj.A01(uduBI62 != null ? uduBI62.BEq() : null);
                                        UDV udvBI82 = interfaceC60195UDaBOU.BI8();
                                        Integer numA0115 = C99444kj.A01(udvBI82 != null ? udvBI82.BEq() : null);
                                        UDW udwBIA2 = interfaceC60195UDaBOU.BIA();
                                        Integer numA0116 = C99444kj.A01(udwBIA2 != null ? udwBIA2.BEq() : null);
                                        UDX udxBIC2 = interfaceC60195UDaBOU.BIC();
                                        Integer numA0117 = C99444kj.A01(udxBIC2 != null ? udxBIC2.BEq() : null);
                                        UDY udyBIE2 = interfaceC60195UDaBOU.BIE();
                                        Integer numA0118 = C99444kj.A01(udyBIE2 != null ? udyBIE2.BEq() : null);
                                        UDZ udzBIG2 = interfaceC60195UDaBOU.BIG();
                                        Integer numA0119 = C99444kj.A01(udzBIG2 != null ? udzBIG2.BEq() : null);
                                        UDM udmAgp2 = interfaceC60195UDaBOU.Agp();
                                        Integer numA0120 = C99444kj.A01(udmAgp2 != null ? udmAgp2.BEq() : null);
                                        UDN udnAgs2 = interfaceC60195UDaBOU.Ags();
                                        contactEntryModel2 = new ContactEntryModel(contactValuesModel3, new ContactValuesSourceModel(numA01, numA012, numA013, null, numA014, numA015, numA016, numA017, numA018, numA019, numA0110, numA0111, numA0112, numA0113, numA0114, numA0115, numA0116, numA0117, numA0118, numA0119, numA0120, C99444kj.A01(udnAgs2 != null ? udnAgs2.BEq() : null)), enumC99904lX, null, null, null, null, null, null);
                                    }
                                    C99454kk c99454kk2 = c99724lB.A00.A00;
                                    AnonymousClass473 anonymousClass4732 = c99454kk2.A00;
                                    String str8 = c99454kk2.A0E;
                                    AbstractC99654l4.A04(str8, anonymousClass4732);
                                    AbstractC99654l4.A04(c99454kk2.A0D, anonymousClass4732);
                                    List listSingletonList2 = Collections.singletonList(contactEntryModel);
                                    C24750yX.A0C(listSingletonList2);
                                    c99454kk2.A02(listSingletonList2);
                                    if (AbstractC100254m8.A09(contactEntryModel2.A00)) {
                                        return;
                                    }
                                    AbstractC99654l4.A02(anonymousClass4732, str8, new JSONArray(AbstractC99654l4.A00(anonymousClass4732, str8, "[]")).put(new JSONObject(C100314mH.A04(contactEntryModel2)).toString()).toString());
                                }
                            }, interfaceC89604FxACR);
                        } catch (Exception e) {
                            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                                throw e;
                            }
                            throw AnonymousClass001.A0U(e);
                        }
                    } catch (Exception e2) {
                        C18960nH.A0H("AutofillDataManager", "Error creating query autofill request", e2);
                    }
                }
            };
            try {
                Object objA0n = AbstractC93754aD.A0n(C99474km.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillFetchContactDataMultipleEntriesQuery.Builder");
                InterfaceC89604Fx interfaceC89604FxACR = ((C99484kn) objA0n).ACR();
                AbstractC99534ks.A01(EnumC99524kr.A03, c99444kj.A02, c99444kj.A04);
                C99444kj.A00(c99444kj).ASb(new C158627cG(c99444kj, oti, 0), new C44880L9w(c99444kj, oti, 0), interfaceC89604FxACR);
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw AnonymousClass001.A0U(e);
            }
        } catch (Exception e2) {
            C18960nH.A0H("AutofillDataManager", "Error creating query multiple entries autofill request", e2);
        }
        C99424kh c99424kh = c99414kg.A05;
        if (c99424kh.A00.AcC(AbstractC99644l3.A0N, C1DO.A0A)) {
            c99414kg.A00(null);
        }
        if (c99424kh.A02(false)) {
            c99414kg.A00(null);
        }
        C99454kk c99454kk = c99414kg.A00;
        AnonymousClass473 anonymousClass473 = c99454kk.A00;
        if (!AbstractC99654l4.A05(anonymousClass473, c99454kk.A04)) {
            if (C18P.A0W().Atr(((C29071Hm) AbstractC29061Hl.A06(anonymousClass473, 131496)).A00(c99454kk.A05), 0) != -1) {
                c99414kg.A01.A04(new LA4() { // from class: X.4l5
                    @Override // p000X.LA4
                    public void A01(int i) {
                        C99454kk c99454kk2 = c99414kg.A00;
                        AnonymousClass473 anonymousClass4732 = c99454kk2.A00;
                        AbstractC99654l4.A01(anonymousClass4732, c99454kk2.A05, i);
                        AbstractC99654l4.A03(anonymousClass4732, c99454kk2.A04, true);
                    }
                }, "SYNC", "CONTACT_AUTOFILL", false);
            } else {
                c99414kg.A00(null);
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0N(C106724zn c106724zn, FBMemoryManagerHooks fBMemoryManagerHooks) {
        int i;
        C106784zt c106784zt = null;
        c106724zn.A00(2, null);
        C0M4 c0m4 = fBMemoryManagerHooks.A01;
        if (C18N.A0B(C1CO.A09(c0m4), 36594195104401486L) <= 0) {
            i = 6;
        } else {
            long jA0B = C18N.A0B(C1CO.A09(c0m4), 36594195104270412L);
            long jA0B2 = C18N.A0B(C1CO.A09(c0m4), 36594195104401486L);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c106784zt = new C106784zt();
            c106784zt.A03 = false;
            c106784zt.A00 = jA0B;
            c106784zt.A01 = jA0B2;
            c106784zt.A02 = timeUnit;
            i = 5;
        }
        c106724zn.A00(i, c106784zt);
        A00();
    }

    public static void A0O(C056302e c056302e, final C105804y6 c105804y6) {
        c105804y6.A00 = false;
        HashMap mapAYZ = c056302e.A00(AnonymousClass000.A00(274)).AYZ();
        final HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = mapAYZ.keySet().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (mapAYZ.get(strA0h) instanceof Boolean) {
                Boolean bool = (Boolean) mapAYZ.get(strA0h);
                C24750yX.A0F(bool);
                if (bool.booleanValue()) {
                    C24750yX.A0F(strA0h);
                    if (AbstractC066707j.A00(strA0h) != -1) {
                        C24750yX.A0F(strA0h);
                        hashSetA0x.add(strA0h);
                    }
                }
            }
        }
        if (C18960nH.A01.BYv(3)) {
            Iterator it2 = hashSetA0x.iterator();
            boolean z = true;
            while (it2.hasNext()) {
                it2.next();
                if (z) {
                    z = false;
                }
            }
        }
        if (hashSetA0x.isEmpty()) {
            C105804y6.A00(c105804y6);
        } else {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            C2pS c2pS = new C2pS(c105804y6.A02, EnumC60882pR.A03);
            Iterator it3 = hashSetA0x.iterator();
            while (it3.hasNext()) {
                c2pS.A01(AnonymousClass001.A0h(it3));
            }
            c2pS.A00().A06(new InterfaceC75983eJ() { // from class: X.3U2
                @Override // p000X.InterfaceC75983eJ
                public void Bwb(C60942pY c60942pY) {
                    C60962pa c60962pa;
                    C24750yX.A0G(c60942pY, 0);
                    if (!c60942pY.A09() || (c60962pa = (C60962pa) c60942pY.A04()) == null || !c60962pa.A04) {
                        c105804y6.A00 = true;
                    }
                    Set set = hashSetA0x;
                    set.size();
                    Iterator it4 = set.iterator();
                    while (it4.hasNext()) {
                        it4.next();
                    }
                    CountDownLatch countDownLatch2 = countDownLatch;
                    countDownLatch2.countDown();
                    if (countDownLatch2.getCount() == 0) {
                        C105804y6 c105804y62 = c105804y6;
                        if (c105804y62.A00) {
                            return;
                        }
                        C105804y6.A00(c105804y62);
                    }
                }
            }, c105804y6.A03);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0P(C104954w8 c104954w8) {
        SortedMap sortedMap = c104954w8.A07;
        if (!sortedMap.isEmpty()) {
            Iterator it = c104954w8.A06.iterator();
            while (it.hasNext()) {
                for (C23943BRu c23943BRu : ((C3LF) it.next()).A00()) {
                    if (((FbSharedPreferences) c104954w8.A02.A00.get()).Ac7(C1KA.A00(c23943BRu), false)) {
                        String str = c23943BRu.A02;
                        Object obj = sortedMap.get(str);
                        if (obj == null) {
                            obj = "";
                        }
                        sortedMap.put(str, obj);
                    }
                }
            }
            ((Handler) c104954w8.A03.A00.get()).post(new RunnableC49993O7n(c104954w8));
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0Q(final AppStateSyncerProvider appStateSyncerProvider, C0M4 c0m4) {
        String strA0G = ((FbNetworkManager) c0m4.get()).A0G();
        if (strA0G != null && strA0G.contains("WIFI") && !appStateSyncerProvider.A00) {
            C0M4 c0m42 = appStateSyncerProvider.A04;
            if (c0m42.get() != null) {
                C18N.A0V(c0m42).markerStart(76221508, false);
                appStateSyncerProvider.A00 = true;
                ((C1VQ) appStateSyncerProvider.A02.get()).A00().schedule(new Runnable() { // from class: X.5i3
                    public static final String __redex_internal_original_name = "AppStateSyncerProvider$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppStateSyncerProvider appStateSyncerProvider2 = appStateSyncerProvider;
                        try {
                            C02M.A05("DGWAppStateSyncerNetworkConnectivityChangedQPL", 687424114);
                            C0M4 c0m43 = appStateSyncerProvider2.A04;
                            if (C18N.A0V(c0m43).isMarkerOn(76221508)) {
                                C18N.A0V(c0m43).markerEnd(76221508, (short) 2);
                            }
                            appStateSyncerProvider2.A00 = false;
                            C02M.A00(-2072457001);
                        } catch (Throwable th) {
                            C02M.A00(-211042300);
                            throw th;
                        }
                    }
                }, 120L, TimeUnit.SECONDS);
            }
        }
        ((C1VQ) appStateSyncerProvider.A02.get()).A00().execute(new RunnableC118515i4(appStateSyncerProvider));
        A00();
    }

    public static void A0R(FbShortsInterruptionStateManager fbShortsInterruptionStateManager) {
        C41639Jkv c41639Jkv = (C41639Jkv) fbShortsInterruptionStateManager.A00.A00.get();
        C0M4 c0m4 = c41639Jkv.A05.A00;
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(594094608, "cancel_reason", "leave_app");
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(594094608, "cancel_reason_arg", "");
        C41639Jkv.A00(c41639Jkv);
        ((QuickPerformanceLogger) c0m4.get()).markerEnd(594094608, (short) 4);
        ((C40707JPa) c41639Jkv.A03.A00.get()).A00.incrementAndGet();
        JRH jrh = c41639Jkv.A01;
        long jCurrentMonotonicTimestamp = ((QuickPerformanceLogger) c0m4.get()).currentMonotonicTimestamp();
        jrh.A01.markerAnnotate(1012337920, jrh.A00, "end_reason", "leave_app");
        JRH.A00(jrh, jCurrentMonotonicTimestamp, (short) 4);
        if (c41639Jkv.A06) {
            JYA jya = c41639Jkv.A00;
            int i = jya.A01;
            int i2 = jya.A00;
            InterfaceC17960lN interfaceC17960lN = jya.A03;
            if (interfaceC17960lN == null) {
                C24750yX.A0O("clock");
                throw C0RU.createAndThrow();
            }
            jya.A01(i, i2, interfaceC17960lN.now(), "leave_app");
        }
        ((C4C8) fbShortsInterruptionStateManager.A01.A00.get()).CoO(fbShortsInterruptionStateManager.A02);
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0S(C100264mA c100264mA, Collection collection) {
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(collection);
        C24750yX.A0C(immutableListCopyOf);
        graphQlQueryParamSet.A07("upsell_names", immutableListCopyOf);
        C84803wu c84803wu = new C84803wu(C7HD.class, "FxFbMigrateClientImpressionForACUpsell", null, null, "fbandroid", -1214420579, 0, 1885055704L, 1885055704L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSet;
        C1E6.A0E(new C30202ECv(c100264mA, collection, 0), C1O9.A02(c100264mA.A01).A06(new C99824lL(c84803wu)), (Executor) c100264mA.A03.A00.get());
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0T(FXFBWaffleHoldoutGatingAppJob fXFBWaffleHoldoutGatingAppJob) throws JSONException {
        JSONObject jSONObjectA15;
        C58E c58e = C58E.A04;
        AccountManager accountManager = AccountManager.get(FbInjector.A00().getApplicationContext());
        Account[] accountsByType = accountManager.getAccountsByType("com.facebook.auth.login");
        C24750yX.A0C(accountsByType);
        for (Account account : accountsByType) {
            try {
                String userData = accountManager.getUserData(account, "sso_data");
                if (userData != null && userData.length() != 0) {
                    String userData2 = accountManager.getUserData(account, "waffle_holdout");
                    if (userData2 == null || userData2.length() == 0) {
                        jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put("timestamp", -1);
                    } else {
                        jSONObjectA15 = C18N.A18(userData2);
                    }
                    long jOptLong = jSONObjectA15.optLong("timestamp", -1L);
                    long jA00 = C273418w.A00(fXFBWaffleHoldoutGatingAppJob.A00);
                    if (jA00 - jOptLong > 3888000000L) {
                        jSONObjectA15.put("waffle_holdout_status", c58e);
                        jSONObjectA15.put("timestamp", jA00);
                        accountManager.setUserData(account, "waffle_holdout", jSONObjectA15.toString());
                    }
                }
            } catch (Exception e) {
                C18960nH.A0H("FXFBAccessLibrarySSOAndRegFlagAppJob", "Waffle Holdout status fetch failed", e);
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0U(FXFBWaffleHoldoutGatingAppJob fXFBWaffleHoldoutGatingAppJob) throws JSONException {
        JSONObject jSONObjectA15;
        C58E c58e = C58E.A02;
        AccountManager accountManager = AccountManager.get(FbInjector.A00().getApplicationContext());
        Account[] accountsByType = accountManager.getAccountsByType("com.facebook.auth.login");
        C24750yX.A0C(accountsByType);
        for (Account account : accountsByType) {
            try {
                String userData = accountManager.getUserData(account, "sso_data");
                if (userData != null && userData.length() != 0) {
                    String userData2 = accountManager.getUserData(account, "waffle_holdout");
                    if (userData2 == null || userData2.length() == 0) {
                        jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put("timestamp", -1);
                    } else {
                        jSONObjectA15 = C18N.A18(userData2);
                    }
                    long jOptLong = jSONObjectA15.optLong("timestamp", -1L);
                    long jA00 = C273418w.A00(fXFBWaffleHoldoutGatingAppJob.A00);
                    if (jA00 - jOptLong > 3888000000L) {
                        jSONObjectA15.put("waffle_holdout_status", c58e);
                        jSONObjectA15.put("timestamp", jA00);
                        accountManager.setUserData(account, "waffle_holdout", jSONObjectA15.toString());
                    }
                }
            } catch (Exception e) {
                C18960nH.A0H("FXFBAccessLibrarySSOAndRegFlagAppJob", "Waffle Holdout status fetch failed", e);
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0V(C0M4 c0m4, C117685g6 c117685g6, Object obj) {
        if (c0m4.get() != C02P.A0X) {
            synchronized (obj) {
                if (c117685g6.A00 == null) {
                    C187628sF c187628sF = new C187628sF(c117685g6, 5);
                    C1Dq c1DqA00 = C1Dq.A00(C273418w.A0D(c117685g6.A08));
                    c1DqA00.A05(c187628sF, "com.facebook.orca.ACTION_INBOX_BADGE_COUNT_STALE");
                    c1DqA00.A05(c187628sF, "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
                    c1DqA00.A05(c187628sF, "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
                    c1DqA00.A04(AbstractC93754aD.A0I(c117685g6.A04));
                    C28301Dr c28301DrA02 = c1DqA00.A02();
                    c117685g6.A00 = c28301DrA02;
                    c28301DrA02.Cm1();
                }
            }
            C117685g6.A02(c117685g6, "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0W(C0M4 c0m4, BusinessInboxFiltersResetAppJob businessInboxFiltersResetAppJob, Object obj) {
        if (((C35331fn) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 69567)).A00 != EnumC28201Db.A02) {
            ScheduledFuture scheduledFuture = businessInboxFiltersResetAppJob.A00;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                businessInboxFiltersResetAppJob.A00 = null;
            }
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) businessInboxFiltersResetAppJob.A03.A00.get();
            RunnableC21504APg runnableC21504APg = new RunnableC21504APg(businessInboxFiltersResetAppJob);
            c0m4.get();
            C24750yX.A0G(obj, 0);
            businessInboxFiltersResetAppJob.A00 = scheduledExecutorService.schedule(runnableC21504APg, ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36597802877456495L), TimeUnit.SECONDS);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0X(C0M4 c0m4, AdvancedSpamFilteringControlsSyncManager advancedSpamFilteringControlsSyncManager) {
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        C84783ws c84783ws = new C84783ws(C7IA.class, null, "AdvancedSpamFilteringControlsReadDummySettingsQuery", null, "fbandroid", null, 740657387, 0, 3099490996L, 3099490996L, false, true);
        c84783ws.A00 = graphQlQueryParamSet;
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        C24750yX.A0F(c84793wtA00);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341817793978104L)) {
            c84793wtA00.A0K = true;
        }
        ((C95214d3) c0m4.get()).A09(fbUserSessionA02, new InterfaceC50456OTm() { // from class: X.7cI
            @Override // p000X.InterfaceC50456OTm
            public final void BUl(Throwable th) {
            }
        }, new InterfaceC162207iM() { // from class: X.7cJ
            @Override // p000X.InterfaceC162207iM
            public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
            }
        }, c84793wtA00, "read_advanced_spam_filtering_controls_dummy_settings", (Executor) advancedSpamFilteringControlsSyncManager.A00.A00.get());
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0Y(C273418w c273418w, PageReplyInitializer pageReplyInitializer, AnonymousClass473 anonymousClass473) {
        C0M4 c0m4 = c273418w.A00;
        if (c0m4.get() != null) {
            C273418w c273418wA02 = AbstractC29061Hl.A02(anonymousClass473, 100859);
            C0M4 c0m42 = pageReplyInitializer.A00.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
            C28051Cd c28051Cd = C1DM.A3x;
            ((C48Q) c0m4.get()).DCN(ECE.A00(!fbSharedPreferencesA0R.Ac7(c28051Cd, false) || ((C1080155h) C273418w.A0D(c273418wA02)).A02(EnumC1080255i.A04) ? 23 : 130));
            C18P.A14(c0m42, c28051Cd, true);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0Z(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger) {
        C157757aZ c157757aZ = C157757aZ.A01;
        synchronized (c157757aZ) {
            c157757aZ.A00 = null;
        }
        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerEnd(5509469, (short) 4);
        messagingStateChangePerformanceLogger.A0R = "Warm Start";
        messagingStateChangePerformanceLogger.A02 = false;
        if (!messagingStateChangePerformanceLogger.A0W) {
            messagingStateChangePerformanceLogger.A0V = false;
        }
        ScheduledFuture scheduledFuture = messagingStateChangePerformanceLogger.A0T;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        messagingStateChangePerformanceLogger.A0T = null;
        C273418w.A07(messagingStateChangePerformanceLogger.A0B).A06(new RunnableC114255Xz(C18P.A0K(), messagingStateChangePerformanceLogger));
        A00();
    }

    public static void A0a(MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger) {
        MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerEnd(5509469, (short) 4);
        messagingStateChangePerformanceLogger.A0R = "Warm Start";
        messagingStateChangePerformanceLogger.A02 = false;
        if (!messagingStateChangePerformanceLogger.A0W) {
            messagingStateChangePerformanceLogger.A0V = false;
        }
        ScheduledFuture scheduledFuture = messagingStateChangePerformanceLogger.A0T;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        messagingStateChangePerformanceLogger.A0T = null;
        C273418w.A07(messagingStateChangePerformanceLogger.A0B).A06(new RunnableC114255Xz(C18P.A0K(), messagingStateChangePerformanceLogger));
        A00();
    }

    public static void A0b(MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger) {
        boolean z;
        FbUserSession fbUserSessionA0K = C18P.A0K();
        boolean zA0T = MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger).A0T();
        if (zA0T) {
            C06W c06wA00 = C06V.A00();
            synchronized (c06wA00.A01) {
                z = c06wA00.A00;
            }
            if (!z) {
                MessagingConnectionBlackoutLogger.A05(fbUserSessionA0K, messagingConnectionBlackoutLogger.A0H, messagingConnectionBlackoutLogger, "start_reason_app_foreground", null, null, "", "", null, 1, -1);
            }
            if (!C1SM.A00().A02()) {
                MessagingConnectionBlackoutLogger.A05(fbUserSessionA0K, messagingConnectionBlackoutLogger.A0F, messagingConnectionBlackoutLogger, "start_reason_app_foreground", null, null, "", "", null, 2, -1);
            }
        }
        String str = ((FbUserSessionImpl) C273418w.A05(messagingConnectionBlackoutLogger.A08)).A00;
        if (messagingConnectionBlackoutLogger.A0L && zA0T && str.length() > 0 && ((C1SO) C273418w.A0D(messagingConnectionBlackoutLogger.A07)).A00(str) != 1) {
            MessagingConnectionBlackoutLogger.A05(fbUserSessionA0K, messagingConnectionBlackoutLogger.A0G, messagingConnectionBlackoutLogger, "start_reason_app_foreground", null, null, "", "", null, 3, -1);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0c(OrcaCrashLoopDrill orcaCrashLoopDrill, MobileConfigUnsafeContext mobileConfigUnsafeContext) throws IOException {
        String str;
        long jAxI = mobileConfigUnsafeContext.AxI(36592597376041993L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36592597376107530L);
        if (jAxI2 == 0 || jAxI2 >= jAxI) {
            long jNow = ((InterfaceC17960lN) orcaCrashLoopDrill.A02.get()).now();
            if (jAxI > jNow) {
                File file = orcaCrashLoopDrill.A00;
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (IOException e) {
                        C18960nH.A0I("OrcaCrashLoopDrill", "Unable to create file.", e);
                    }
                }
            } else if (jAxI2 != 0 && jAxI2 < jNow) {
                File file2 = orcaCrashLoopDrill.A00;
                if (file2.exists()) {
                    if (!file2.delete()) {
                        str = "Unable to delete crash drill file";
                    }
                }
            } else if (orcaCrashLoopDrill.A00.exists()) {
                ((C1CI) orcaCrashLoopDrill.A01.get()).A04(new APW(orcaCrashLoopDrill));
            } else {
                str = "No file found";
            }
            ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
        }
        str = "Crash drill timestamps in wrong order.";
        C18960nH.A0F("OrcaCrashLoopDrill", str);
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0d(DetectController detectController, AtomicBoolean atomicBoolean) {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        boolean zA1X = C18N.A1X(C1CO.A08(), 36323092473925497L);
        detectController.A01 = zA1X;
        if (zA1X) {
            Integer num = C0RG.A00;
            detectController.A04.setIgnoreHashes((List) AnonymousClass016.A00(num, new C22688Apo(26, fbUserSessionA0K, detectController)).getValue());
            AbstractC42681u7.A02(null, null, new C22689App(detectController, null, 48), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
        } else {
            atomicBoolean.compareAndSet(true, false);
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0e(ZeroMessengerNuxManager zeroMessengerNuxManager) {
        if (!ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06("semi_free_messenger_nux")) {
            C40691qE c40691qEA01 = ZeroMessengerNuxManager.A01(zeroMessengerNuxManager);
            String strA00 = C18M.A00(189);
            if (!c40691qEA01.A05(strA00) || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06(strA00) || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A05("free_messenger_optout_nux") || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06(C18M.A00(242)) || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06(C18M.A00(190)) || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06("auto_messenger_nux")) {
                zeroMessengerNuxManager.A00 = new C36503HVx(zeroMessengerNuxManager, 2);
                ((C41771sF) zeroMessengerNuxManager.A01.A00.get()).A0M(zeroMessengerNuxManager.A00);
                ZeroMessengerNuxManager.A03(((C19p) C272118f.A01(66011)).A02(), zeroMessengerNuxManager, C0RG.A01);
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0f(AnonymousClass473 anonymousClass473) {
        Context contextA00 = FbInjector.A00();
        BackgroundAccountNotificationManager backgroundAccountNotificationManager = (BackgroundAccountNotificationManager) AbstractC29061Hl.A06(anonymousClass473, 100220);
        C24750yX.A0F(contextA00);
        C24750yX.A0G(contextA00, 0);
        C0M4 c0m4 = backgroundAccountNotificationManager.A03.A00;
        if (C18N.A0R(c0m4).Ac7(backgroundAccountNotificationManager.A07, false)) {
            FbUserSession fbUserSession = backgroundAccountNotificationManager.A00;
            if (C273418w.A00(backgroundAccountNotificationManager.A02) - C18O.A06(C18N.A0R(c0m4), AbstractC93744aC.A0N(C28061Ce.A01, C1DM.A5N, "nux_server_sync_timestamp", ((FbUserSessionImpl) fbUserSession).A00)) > C18N.A0B(C1CO.A03(), 72624516836361865L) * 86400000) {
                BackgroundAccountNotificationManager.A00(contextA00, backgroundAccountNotificationManager);
            }
        }
        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
    }

    public static void A0g(AnonymousClass473 anonymousClass473) {
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(anonymousClass473, 82293);
        C5Y8 c5y8 = new MailboxCallback() { // from class: X.5Y8
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c5y8);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C56257Rz9(mailboxFeature, mailboxFutureImplA06, 5), false);
        C4GJ c4gj = (C4GJ) C1C7.A05(anonymousClass473, 16585);
        Executor executorA1F = AbstractC93734aB.A1F(16436);
        C5Y9 c5y9 = new C5Y9(c4gj);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c5y9, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P2, new C30190ECh(c5y9, mailboxFutureImplA04, 11), false);
        mailboxFutureImplA04.addResultCallback(executorA1F, new MailboxCallback() { // from class: X.5YA
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        });
        A00();
    }

    public static void A0h(Object obj) {
        Executor executorA1F = AbstractC93734aB.A1F(16422);
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A05(98345);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C1079955f.class, null, "BiiMUserStorageKey", null, "fbandroid", null, -1627380533, 0, 3369824834L, 3369824834L, false, true));
        if (viewerContext != null) {
            c84793wtA0F.A00 = viewerContext;
        }
        C19p c19p = (C19p) C272118f.A01(66011);
        FbUserSession fbUserSessionA06 = viewerContext != null ? c19p.A06(viewerContext) : c19p.A02();
        FbInjector.A00();
        C1E6.A0E(new EG8(obj, 3), AbstractC93744aC.A0T(fbUserSessionA06, c84793wtA0F), executorA1F);
        A00();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:857:0x0109, code lost:
    
        if (((com.facebook.mobileconfig.factory.MobileConfigUnsafeContext) p000X.C1CO.A08()).Ac4(36315606345066381L) != false) goto L1071;
     */
    /* JADX WARN: Code restructure failed: missing block: B:980:0x045b, code lost:
    
        if (r4 == false) goto L1562;
     */
    /* JADX WARN: Removed duplicated region for block: B:1008:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:1036:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:1041:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:1052:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:1059:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:1066:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:1083:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:1094:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:1103:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:1120:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:1146:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:1160:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:1167:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:1177:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:1184:0x0926  */
    /* JADX WARN: Removed duplicated region for block: B:1197:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:1203:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:1217:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:1221:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:1242:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:1252:0x0b0c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1256:0x0b16  */
    /* JADX WARN: Removed duplicated region for block: B:1259:0x0b20 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1269:0x0b58  */
    /* JADX WARN: Removed duplicated region for block: B:1276:0x0b88  */
    /* JADX WARN: Removed duplicated region for block: B:1286:0x0bb0  */
    /* JADX WARN: Removed duplicated region for block: B:1295:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:1304:0x0c16  */
    /* JADX WARN: Removed duplicated region for block: B:1317:0x0c71  */
    /* JADX WARN: Removed duplicated region for block: B:1324:0x0c9f  */
    /* JADX WARN: Removed duplicated region for block: B:1336:0x0cf4  */
    /* JADX WARN: Removed duplicated region for block: B:1346:0x0d3c  */
    /* JADX WARN: Removed duplicated region for block: B:1367:0x0dbf  */
    /* JADX WARN: Removed duplicated region for block: B:1372:0x0de3  */
    /* JADX WARN: Removed duplicated region for block: B:1381:0x0e17  */
    /* JADX WARN: Removed duplicated region for block: B:1385:0x0e2b  */
    /* JADX WARN: Removed duplicated region for block: B:1393:0x0e88  */
    /* JADX WARN: Removed duplicated region for block: B:1400:0x0eaf  */
    /* JADX WARN: Removed duplicated region for block: B:1407:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:1452:0x0fd6  */
    /* JADX WARN: Removed duplicated region for block: B:1460:0x1008  */
    /* JADX WARN: Removed duplicated region for block: B:1467:0x1041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1472:0x104e  */
    /* JADX WARN: Removed duplicated region for block: B:1475:0x1067 A[PHI: r5
      0x1067: PHI (r5v70 boolean) = 
      (r5v12 boolean)
      (r5v19 boolean)
      (r5v19 boolean)
      (r5v23 boolean)
      (r5v23 boolean)
      (r5v25 boolean)
      (r5v31 boolean)
      (r5v31 boolean)
      (r5v31 boolean)
      (r5v32 boolean)
      (r5v33 boolean)
      (r5v56 boolean)
      (r5v57 boolean)
      (r5v58 boolean)
      (r5v64 boolean)
      (r5v64 boolean)
      (r5v71 boolean)
     binds: [B:1337:0x0d08, B:1296:0x0c00, B:1298:0x0c06, B:1243:0x0ae4, B:1245:0x0af7, B:1223:0x0a57, B:1191:0x0979, B:1186:0x0950, B:1188:0x095d, B:1392:0x0e86, B:1389:0x0e56, B:1000:0x04d6, B:1466:0x103f, B:1464:0x1033, B:919:0x02b1, B:921:0x02b7, B:1474:0x1058] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1480:0x1075  */
    /* JADX WARN: Removed duplicated region for block: B:1487:0x10a3  */
    /* JADX WARN: Removed duplicated region for block: B:1498:0x10fb  */
    /* JADX WARN: Removed duplicated region for block: B:1504:0x112b  */
    /* JADX WARN: Removed duplicated region for block: B:1513:0x115b  */
    /* JADX WARN: Removed duplicated region for block: B:1521:0x117b  */
    /* JADX WARN: Removed duplicated region for block: B:1528:0x11a8  */
    /* JADX WARN: Removed duplicated region for block: B:1535:0x11d1  */
    /* JADX WARN: Removed duplicated region for block: B:1548:0x121d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1552:0x1227  */
    /* JADX WARN: Removed duplicated region for block: B:1556:0x1239  */
    /* JADX WARN: Removed duplicated region for block: B:1563:0x1273 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1575:0x129c  */
    /* JADX WARN: Removed duplicated region for block: B:1577:0x12a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1581:0x12b0  */
    /* JADX WARN: Removed duplicated region for block: B:1612:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1625:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1627:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1628:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:819:0x0008 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:825:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:832:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:844:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:865:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:870:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:893:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:918:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:927:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:933:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:942:0x032c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:947:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:952:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:958:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:976:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:992:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x04bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0i(C94974cW c94974cW, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        InterfaceC88924Cq interfaceC88924CqA03;
        long j;
        String str9;
        String str10;
        Object obj;
        Object obj2;
        String str11;
        String str12;
        String str13;
        boolean zAcD;
        String str14;
        InterfaceC88924Cq interfaceC88924CqA032;
        long j2;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        InterfaceC88924Cq interfaceC88924CqA033;
        long j3;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        boolean z;
        boolean zAc4;
        String str26;
        C1DO c1do;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        boolean zAc42;
        String str37;
        String str38;
        String str39;
        String str40;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        C28061Ce c28061CeA03;
        long j4;
        long jAxI;
        FbSharedPreferences fbSharedPreferencesA0W;
        InterfaceC17960lN interfaceC17960lNA0P;
        String str41;
        String str42;
        String str43;
        String str44;
        C02P c02p;
        C02P c02p2;
        String str45;
        InterfaceC90164Io interfaceC90164IoA08;
        long j5;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51;
        String str52;
        String str53;
        String str54;
        String str55;
        String str56;
        String str57;
        String str58;
        String str59;
        boolean zAc5;
        String str60;
        InterfaceC90164Io interfaceC90164IoA082;
        long j6;
        C1DO c1do2;
        String str61;
        String str62;
        String str63;
        String str64;
        String str65;
        String str66;
        String str67;
        String str68;
        String str69;
        String str70;
        String str71;
        String str72;
        String str73;
        String str74;
        C95754e3 c95754e3;
        String strA0Z;
        String str75;
        String str76;
        String str77;
        String str78;
        String str79;
        switch (str.hashCode()) {
            case -2143129356:
                str79 = "com.facebook.quickpromotion.interstitialondemand.QpBatchFetchAppJob.Companion";
                if (str.equals(str79)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36314854728213407L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -2119651067:
                str78 = "com.facebook.messaging.accountswitch.accountprovider.FetchSOAPAccountsAppJob";
                if (str.equals(str78)) {
                    C24750yX.A0G(c94974cW, 0);
                    Context contextA00 = FbInjector.A00();
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    if (C02P.A0Q != c94974cW.A00) {
                        return false;
                    }
                    zAcD = ((C469524r) C272118f.A01(68228)).A03(fbUserSessionA06);
                    return zAcD;
                }
            case -2099007165:
                if (str.equals("com.facebook.http.networkstatelogger.NetworkStateLogger")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36310684314961104L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -2094657576:
                str77 = "com.facebook.messaging.peopletab.segments.activenow.loader.ActiveNowPrefetcher";
                if (str.equals(str77)) {
                    C34841eo c34841eo = (C34841eo) C272118f.A01(66949);
                    MontageTabGatingUtil montageTabGatingUtil = (MontageTabGatingUtil) C272118f.A01(98441);
                    FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                    if (!((C46M) C272118f.A01(65608)).BZJ() || !montageTabGatingUtil.A02()) {
                        return false;
                    }
                    Object obj3 = ((C57582i0) AbstractC29061Hl.A06(fbUserSessionA02, 68095)).A00.base.get();
                    if (obj3 != EnumC57592i1.A03 && obj3 != EnumC57592i1.A04) {
                        return false;
                    }
                    zAcD = c34841eo.A04(fbUserSessionA02);
                    if (zAcD) {
                    }
                }
            case -2011667131:
                str66 = "com.facebook.messaging.sync.MessagesSyncLogger";
                if (!str.equals(str66)) {
                    return true;
                }
                obj = c94974cW.A00;
                obj2 = C02P.A0Q;
                return obj == obj2;
            case -2011363884:
                str76 = "com.facebook.messaging.games.emojipong.emojipongappjob.EmojiPongLoadAvatarJob.Companion";
                if (str.equals(str76)) {
                    C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                    interfaceC88924CqA03 = C1CO.A03();
                    j = 72343896558151932L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -2007786838:
                str75 = "com.facebook.photos.base.debug.DebugImageTracker";
                if (str.equals(str75)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36315013639578964L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1980958679:
                str15 = "com.facebook.messaging.wearable.plugins.appjob.WarpPluginAppJob.Companion";
                if (str.equals(str15)) {
                    z = false;
                    C24750yX.A0G(c94974cW, 0);
                    C02P c02p3 = c94974cW.A00;
                    if (c02p3 != C02P.A0Q) {
                        C18960nH.A0F("WARP.AppJob", AnonymousClass001.A0Z(c02p3, "AppJob not needed for product type ", AnonymousClass001.A0k()));
                        return z;
                    }
                }
            case -1967332380:
                str74 = "com.facebook.messaging.sup.appjob.SUPVideoCallingAppJob.Companion";
                if (str.equals(str74)) {
                    C24750yX.A0G(c94974cW, 0);
                    C02P c02p4 = c94974cW.A00;
                    if (c02p4 != C02P.A0Q) {
                        c95754e3 = AbstractC95744e2.A01;
                        strA0Z = AnonymousClass001.A0Z(c02p4, "AppJob not needed for product type ", AnonymousClass001.A0k());
                    } else {
                        C95364dN.A00(((C19p) C272118f.A01(66011)).A02()).A01();
                        c95754e3 = AbstractC95744e2.A01;
                        strA0Z = "SUPVideoCalling Plugin is not enabled";
                    }
                    c95754e3.A00("sup:SUPVideoCallingAppJob", strA0Z);
                    return false;
                }
            case -1917198404:
                str73 = "com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger.Companion";
                if (str.equals(str73)) {
                    interfaceC88924CqA03 = (InterfaceC90164Io) MessagingConnectionBlackoutLogger.A0Q.A00.get();
                    j = 36313287066393572L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1894050633:
                str5 = "com.facebook.messaging.encryptedbackups.appjob.InfiniteRetroactiveBackupsStartupJob";
                if (str.equals(str5)) {
                    C24750yX.A0G(c94974cW, 0);
                    obj = c94974cW.A00;
                    obj2 = C02P.A0Q;
                    if (obj == obj2) {
                    }
                }
            case -1850673806:
                str72 = "com.facebook.messaging.phonebookintegration.contactschangeobserver.ContactChangeObserverRegistrationHandler.Companion";
                if (str.equals(str72)) {
                    C272118f.A01(68747);
                    C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36323517674901788L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1831640589:
                str3 = "com.facebook.fbshorts.analytics.interruption.FbShortsInterruptionStateManager.Companion";
                if (str.equals(str3)) {
                    C24750yX.A0G(c94974cW, 0);
                    obj = c94974cW.A00;
                    obj2 = C02P.A0D;
                    if (obj == obj2) {
                    }
                }
            case -1820759568:
                str71 = "com.facebook.privacy.uiidetection.appjob.UiiDetectorInitAppJob.Companion";
                if (str.equals(str71)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36597347609939757L) > 0;
                }
            case -1792277794:
                str5 = "com.facebook.messaging.notify.activenotificationstracker.ActiveNotificationsTrackerAppJobListener";
                if (str.equals(str5)) {
                }
            case -1765036820:
                str6 = "com.facebook.papaya.fb.messenger.MessengerPapayaBatchEngineBackgroundJob";
                zAc42 = str.equals(str6);
                return !zAc42;
            case -1693959000:
                str5 = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.badge.msys.PendingFolderStartupSubscriber.Companion";
                if (str.equals(str5)) {
                }
            case -1692802234:
                str70 = "com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob.Companion";
                if (str.equals(str70)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325665158486702L)) {
                        interfaceC88924CqA032 = C1CO.A08();
                        j2 = 36325665158683311L;
                        zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                        if (zAcD) {
                        }
                    }
                }
            case -1679347933:
                str69 = "com.facebook.messaging.responsiveness.touch.loom.MessengerTouchResponsivenessLoomTracer.Companion";
                if (str.equals(str69)) {
                    z = false;
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317345807348065L) && c94974cW.A00 == C02P.A0Q) {
                        return true;
                    }
                    return z;
                }
            case -1674479649:
                str68 = "com.facebook.partneranalytics.marketinsights.FBLastUsedTimeJob";
                if (str.equals(str68)) {
                    C28051Cd c28051Cd = FBLastUsedTimeJob.A02;
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36326257863973904L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1659728882:
                str5 = "com.facebook.messaging.screensignaldetection.ScreenSecureActionRegistrationAppJob.Companion";
                if (str.equals(str5)) {
                }
            case -1608170173:
                str78 = "com.facebook.messaging.accountswitch.accountprovider.FetchSOAPAccountsAppJob.Companion";
                if (str.equals(str78)) {
                }
            case -1555012919:
                str67 = "com.facebook.fxcal.upsell.common.PymkUnitUpsellAppStartNativeAuthUtil";
                if (str.equals(str67)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A03();
                    j = 72343505716193267L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1527777176:
                if (str.equals("com.facebook.messaging.neue.nux.messenger.ndx.M4ANDXEligibilityFetcher")) {
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36316873360486095L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -1525189005:
                str66 = "com.facebook.messaging.nativepagereply.badgeupdate.logging.ProfileBadgeImpressionLogger";
                if (!str.equals(str66)) {
                }
                obj = c94974cW.A00;
                obj2 = C02P.A0Q;
                if (obj == obj2) {
                }
                break;
            case -1517869854:
                str65 = "com.facebook.rtc.helpers.rtcinitializer.dgwplatformizedsignalingproxyinit.DgwPlatformizedSignalingProxyInitializerAppJob";
                if (str.equals(str65)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36321121086096692L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1500628645:
                str64 = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlBackgroundScheduler.Companion";
                if (str.equals(str64)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A03();
                    j = 72341444132608928L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1498278685:
                str5 = "com.facebook.messaging.additionalprofiles.drawer.gating.appjob.AccountAwareDrawerGatingSharedPrefsWriter";
                if (str.equals(str5)) {
                }
            case -1471224881:
                str63 = "com.facebook.messenger.app.update.InAppUpdater";
                if (str.equals(str63)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    if (!C95794e9.A00().getBoolean(ECE.A00(215), true) && C95794e9.A00().contains("appupdater_timestamp")) {
                        InterfaceC056402f interfaceC056402fA00 = C95794e9.A00();
                        C0M4 c0m4 = InAppUpdater.A02.A00;
                        if (C18P.A0F(c0m4) - interfaceC056402fA00.getLong("appupdater_timestamp", C18P.A0F(c0m4)) < TimeUnit.DAYS.toMillis(1L)) {
                            return false;
                        }
                    }
                    zAcD = C18N.A1X(C1CO.A08(), 36314725877949187L);
                    if (zAcD) {
                    }
                }
            case -1467364775:
                if (str.equals("com.facebook.messaging.msys.core.MsysThreadListObserverAppStateManager")) {
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36316997914603472L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -1462031092:
                str62 = "com.facebook.messaging.msys.pushnotifications.presence.NotificationPresenceAppJob";
                if (str.equals(str62)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36324466862610014L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1460988741:
                if (str.equals("com.facebook.privacypermissionsnapshots.fb.PrivacyPermissionSnapshotsLoggerController")) {
                    boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312058702139815L);
                    zAcD = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312058702270888L);
                    break;
                }
            case -1444272809:
                if (str.equals("com.facebook.messaging.database.analytics.DatabaseDeltaLogger")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36315185438271036L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1422178532:
                if (str.equals("com.facebook.papaya.fb.messenger.MessengerPapayaSyntheticLoggingBackgroundJob")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36316890540552044L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1392879113:
                str61 = "com.facebook.rtc.helpers.rtcinitializer.RtcInitializerAppJob.Companion";
                if (str.equals(str61)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36323509085098256L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1386774685:
                str60 = "com.facebook.messaging.push.dedup.appjob.MuteStatusUpdateAppJob";
                if (str.equals(str60)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    int iOrdinal = c94974cW.A00.ordinal();
                    z = false;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 0) {
                            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313789578157698L)) {
                                InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
                                c1do2 = C1DO.A0A;
                                if (!C18N.A1V(c1do2, interfaceC90164IoA083, 36318024411723048L)) {
                                    interfaceC90164IoA082 = C1CO.A08();
                                    j6 = 36318024412116269L;
                                    if (!C18N.A1V(c1do2, interfaceC90164IoA082, j6)) {
                                        zAc4 = C18N.A1V(c1do2, C1CO.A08(), 36318024411657511L);
                                        if (!zAc4) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (!C18N.A1X(C1CO.A08(), 36313789578157698L)) {
                        interfaceC90164IoA082 = C1CO.A08();
                        j6 = 36318024411723048L;
                        c1do2 = C1DO.A0A;
                        if (!C18N.A1V(c1do2, interfaceC90164IoA082, j6)) {
                        }
                    }
                    return z;
                }
            case -1383271687:
                str59 = "com.facebook.messaging.accountswitch.appjobs.AccountSwitchAppJob.APP_JOB_OBJECT";
                if (str.equals(str59)) {
                    zAc5 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36323938587005900L, false);
                    return !zAc5;
                }
            case -1352091477:
                str58 = "com.facebook.messaging.familycenter.dailytimelimit.appjob.DailyTimeLimitManagerAppJob";
                if (str.equals(str58)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36323229912027156L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -1331636370:
                str57 = "com.facebook.messaging.rtc.logging.connectfunnel.appjob.xplat.OrcaConnectFunnelXplatAppJob";
                if (str.equals(str57)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 2342162360770313451L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1324469548:
                str5 = "com.facebook.messaging.analytics.perf.MessagingPerformanceLogger";
                if (str.equals(str5)) {
                }
            case -1323386769:
                str56 = "com.facebook.storage.analytics.FBFileMonitorScheduler";
                if (str.equals(str56)) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36311109514496777L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1308007774:
                str55 = "com.facebook.security.hooks.m4a.HookController.Companion";
                if (str.equals(str55)) {
                    C24750yX.A0G(c94974cW, 0);
                    zAcD = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323092473073521L);
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    if (zAcD) {
                    }
                }
            case -1225434638:
                str71 = "com.facebook.privacy.uiidetection.appjob.UiiDetectorInitAppJob";
                if (str.equals(str71)) {
                }
            case -1220682399:
                str5 = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupAutoOnboardingJob.Companion";
                if (str.equals(str5)) {
                }
            case -1199325736:
                if (str.equals("com.facebook.papaya.fb.messenger.MessengerPapayaLightweightEngineBackgroundJob")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36316890543959931L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1197180053:
                str54 = "com.facebook.darts.DartsLoggerAppJob";
                if (str.equals(str54)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0D) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36320317926424778L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -1173280476:
                str55 = "com.facebook.security.hooks.m4a.HookController";
                if (str.equals(str55)) {
                }
            case -1171624919:
                str53 = "com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingScheduler";
                if (str.equals(str53)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA032 = C1CO.A08();
                    if (!((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(36325665158486702L)) {
                        return false;
                    }
                    j2 = 36325665161042629L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -1168970075:
                str52 = "com.facebook.messaging.familycenter.supervision.appjob.SupervisionEdgeAppJob";
                if (str.equals(str52)) {
                    zAcD = ((Boolean) AnonymousClass016.A01(C105204wk.A00).getValue()).booleanValue();
                    if (zAcD) {
                    }
                }
            case -1153612451:
                if (str.equals("com.facebook.messaging.storagemanagement.appjob.StorageManagementAppJob")) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323852682285826L)) {
                        return false;
                    }
                    obj = c94974cW.A00;
                    obj2 = C02P.A0Q;
                    if (obj == obj2) {
                    }
                }
            case -1149989641:
                str51 = "com.facebook.darts.MLDWDartsLoggerAppJob.Companion";
                if (str.equals(str51)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0D) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36320317924458685L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -1148447947:
                str50 = "com.facebook.partneranalytics.simcarrier.SimCarrierInfoLogWorkerAppJob.Companion";
                if (str.equals(str50)) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 2342163924138345429L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1144858942:
                str49 = "com.facebook.zero.trigger.ZeroBalanceForegroundTrigger";
                if (str.equals(str49)) {
                    Context contextA002 = FbInjector.A00();
                    C24750yX.A0C(contextA002);
                    InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
                    FbUserSession fbUserSession2 = C19p.A07;
                    C1BN.A06(interfaceC90234Iy2);
                    return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36311259840121811L);
                }
            case -1122830834:
                str48 = "com.facebook.messaging.inbox.jewel.appjob.JewelClientNotificationGeneratorAppJob.Companion";
                if (str.equals(str48)) {
                    AbstractC272018e.A05(67974);
                    C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36323646525493628L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -1089339915:
                if (str.equals("com.facebook.composer.media.picker.iggallerycard.IGGalleryCardForegroundedAppJob")) {
                    return IGGalleryCardForegroundedAppJob.A00(c94974cW);
                }
            case -1074595186:
                str47 = "com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager.Companion";
                if (str.equals(str47)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A03();
                    j2 = 72341817793715957L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -1067439425:
                str66 = "com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger";
                if (!str.equals(str66)) {
                }
                obj = c94974cW.A00;
                obj2 = C02P.A0Q;
                if (obj == obj2) {
                }
                break;
            case -1029994443:
                str5 = "com.facebook.messaging.messengerprefs.sync.NotificationPreferenceLoginSync.Companion";
                if (str.equals(str5)) {
                }
            case -967329615:
                if (str.equals("com.facebook.composer.media.picker.iggallerycard.IGGalleryCardForegroundedAppJob.ForegroundedCompanion")) {
                    return W0q.A00(c94974cW);
                }
            case -961547574:
                str46 = "com.facebook.feedback.reactions.info.FeedbackReactionsDownloader.Companion";
                if (str.equals(str46)) {
                    C06E c06e = FeedbackReactionsDownloader.A0A;
                    return false;
                }
            case -911367030:
                str62 = "com.facebook.messaging.msys.pushnotifications.presence.NotificationPresenceAppJob.Companion";
                if (str.equals(str62)) {
                }
            case -909206527:
                str45 = "com.facebook.mqttbypass.implementation.di.MqttBypassAppJobDi";
                if (str.equals(str45)) {
                    Object objA01 = C272118f.A01(131141);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (objA01 == C02P.A0D) {
                        if (!C18N.A1X(C1CO.A08(), 36322048796019225L)) {
                            return false;
                        }
                        interfaceC90164IoA08 = C1CO.A08();
                        j5 = 36322048796609052L;
                    } else {
                        if (objA01 != C02P.A0Q || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323182667649019L)) {
                            return false;
                        }
                        interfaceC90164IoA08 = C1CO.A08();
                        j5 = 36323182667386871L;
                    }
                    return C18N.A1X(interfaceC90164IoA08, j5);
                }
            case -868191383:
                str6 = "com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case -846301545:
                str33 = "com.facebook.composer.publish.cache.pendingstory.voltron.PendingStoryStoreAppJobForMessenger.Companion";
                if (str.equals(str33)) {
                    C24750yX.A0G(c94974cW, 0);
                    c02p = c94974cW.A00;
                    c02p2 = C02P.A0D;
                    return c02p != c02p2;
                }
            case -835059356:
                str44 = "com.facebook.messaging.nativepagereply.filters.appjob.BusinessInboxFiltersResetAppJob.Companion";
                if (str.equals(str44)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36316327900556319L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -827790863:
                str6 = "com.facebook.odinusecases.metaai.intentclassifier.m4a.M4AIntentClassifierMLAppJob";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case -757836374:
                str6 = "com.facebook.messaging.accountswitch.appjobs.SwitchAccountUnseenFetchJob.UNSEEN_FETCH_JOB_OBJECT";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case -755384689:
                if (str.equals("com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobInit")) {
                    C24750yX.A0G(c94974cW, 0);
                    if (c94974cW.A00 == C02P.A02) {
                        return false;
                    }
                }
            case -751592513:
                str43 = "com.facebook.messaging.followup.sessiontracker.InboxFollowupAppStateTrackerAppJob.Companion";
                if (str.equals(str43)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36321962897525197L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -676220246:
                str5 = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.badge.msys.PendingFolderStartupSubscriber";
                if (str.equals(str5)) {
                }
            case -620335881:
                str6 = "com.facebook.video.plugins.AutoplayIntentSignalMonitor";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case -602663216:
                str42 = "com.facebook.workchat.tagbots.loader.TagBotsLoader";
                if (str.equals(str42)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36315859748596034L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case -595831182:
                str33 = "com.facebook.messaging.contacts.cache.ContactsServiceListener.Companion";
                if (str.equals(str33)) {
                }
            case -585935496:
                str5 = "com.facebook.messaging.business.bizrtc.appjobs.BiiMActorIdFetchJob.Companion";
                if (str.equals(str5)) {
                }
            case -575749219:
                str68 = "com.facebook.partneranalytics.marketinsights.FBLastUsedTimeJob.Companion";
                if (str.equals(str68)) {
                }
            case -573105185:
                str54 = "com.facebook.darts.DartsLoggerAppJob.DartsAppJobCompanion";
                if (str.equals(str54)) {
                }
            case -551798127:
                if (str.equals("com.facebook.composer.media.picker.iggallerycard.IGGalleryCardBackgroundedAppJob.BackgroundedCompanion")) {
                    return W0o.A00(c94974cW);
                }
            case -515384844:
                str41 = "com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger.Companion";
                if (str.equals(str41)) {
                    return MessagingStateChangePerformanceLogger.A0X.A01(c94974cW);
                }
            case -498053372:
                str40 = "com.facebook.fxcal.upsell.common.FxFbAppStartNativeAuthLoggingUtil";
                if (str.equals(str40)) {
                    z = false;
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    InterfaceC90164Io interfaceC90164IoA084 = C1CO.A08();
                    String str80 = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
                    int iOrdinal2 = c94974cW.A00.ordinal();
                    if (iOrdinal2 == 1) {
                        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA084;
                        if (mobileConfigUnsafeContext.Ac4(36319265657404578L)) {
                            c28061CeA03 = C28061Ce.A01.A03(AbstractC100274mB.A04, str80);
                            j4 = 36600740634236448L;
                            jAxI = mobileConfigUnsafeContext.AxI(j4);
                            fbSharedPreferencesA0W = C18P.A0W();
                            interfaceC17960lNA0P = C18P.A0P();
                            if (TimeUnit.MILLISECONDS.toDays(interfaceC17960lNA0P.now() - C18O.A06(fbSharedPreferencesA0W, c28061CeA03)) >= jAxI) {
                            }
                        }
                    } else if (iOrdinal2 == 0) {
                        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA084;
                        if (mobileConfigUnsafeContext.Ac4(36319265657470115L)) {
                            c28061CeA03 = C28061Ce.A01.A03(AbstractC100274mB.A0C, str80);
                            j4 = 36600740634301985L;
                            jAxI = mobileConfigUnsafeContext.AxI(j4);
                            fbSharedPreferencesA0W = C18P.A0W();
                            interfaceC17960lNA0P = C18P.A0P();
                            if (TimeUnit.MILLISECONDS.toDays(interfaceC17960lNA0P.now() - C18O.A06(fbSharedPreferencesA0W, c28061CeA03)) >= jAxI) {
                                AbstractC93754aD.A1A(interfaceC17960lNA0P, fbSharedPreferencesA0W.edit(), c28061CeA03);
                                return true;
                            }
                        }
                    }
                    return z;
                }
            case -450398502:
                str39 = "com.facebook.messenger.app.preload.MessengerLightSharedPreferencesCache";
                if (str.equals(str39)) {
                    Context contextA003 = FbInjector.A00();
                    C24750yX.A0C(contextA003);
                    return C16320gt.A01(contextA003).A4Z;
                }
            case -429668109:
                str38 = "com.facebook.messaging.newfriendbump.turnonsetting.appjob.NewFriendBumpTurnOnSettingAppJob.Companion";
                if (str.equals(str38)) {
                    FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                    C272118f.A01(66945);
                    C24750yX.A0G(fbUserSessionA022, 0);
                    if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341349643066180L)) {
                        return false;
                    }
                    GQW gqw = (GQW) C272118f.A01(99605);
                    long jAxM = GQW.A00(gqw).AxM(GQW.A0A, 0L);
                    return GQW.A00(gqw).Ac7(GQW.A09, false) || jAxM == 0 || jAxM + TimeUnit.DAYS.toMillis(1L) <= C273418w.A00(gqw.A01);
                }
            case -393037469:
                str37 = "com.facebook.security.detectkitv2.m4a.DetectController.Companion";
                if (str.equals(str37)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    z = false;
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323092473925497L)) {
                        zAc4 = C18N.A1X(C1CO.A08(), 36323092473728887L);
                        if (c94974cW.A00 == C02P.A0Q) {
                            if (!zAc4) {
                            }
                        }
                    }
                    return z;
                }
            case -387635345:
                str36 = "com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig";
                if (str.equals(str36) && ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A04) {
                    zAc42 = ((C4MQ) C272118f.A01(131090)).Ac4(18310940231817502L);
                    if (!zAc42) {
                    }
                }
            case -380727430:
                str5 = "com.facebook.messaging.business.bizrtc.appjobs.BiiMActorIdFetchJob";
                if (str.equals(str5)) {
                }
            case -366845081:
                str53 = "com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingScheduler.Companion";
                if (str.equals(str53)) {
                }
            case -347000203:
                if (str.equals("com.meta.analytics.dsp.correlation.fb.impl.FbDspCorrelationManagerImpl.Companion")) {
                    return ((C1PG) C272118f.A01(66150)).A00();
                }
            case -303369628:
                str35 = "com.facebook.rp.platform.metaai.rsys.pregeneratesdp.appjob.PregenerateSdpAppJob.Companion";
                if (str.equals(str35)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    boolean zAc44 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323509085163793L);
                    z = false;
                    C78343kV.A03.A05("PregenerateSdpAppJob", AbstractC10760Rg.A1D("isPregenSdpAppJobDisabled: ", zAc44), new Object[0]);
                    if (!zAc44 && C18N.A0B(C1CO.A08(), 36605289004539459L) == 1) {
                        return true;
                    }
                }
            case -284635773:
                str3 = "com.facebook.composer.media.picker.sfvToReel.SfvToReelsRetrieveOptInStateAppJob.Companion";
                if (str.equals(str3)) {
                }
            case -271097059:
                str64 = "com.facebook.messaging.contacts.ranking.featurewallet.task.OdmlBackgroundScheduler";
                if (str.equals(str64)) {
                }
            case -229325950:
                str34 = "com.facebook.messaging.media.upload.MediaUploadManagerAppJob";
                if (!str.equals(str34)) {
                    return true;
                }
                c02p = c94974cW.A00;
                c02p2 = C02P.A0D;
                if (c02p != c02p2) {
                }
                break;
            case -228665951:
                if (str.equals("com.facebook.messaging.messageexpiration.appjob.FBMMessageExpirationNUXToggleStateSync")) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0D) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36321297177724370L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case -150626980:
                str32 = "com.facebook.inspiration.messenger.editor.appjob.MessengerInspirationAppJob.Companion";
                if (str.equals(str32)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    return ((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36314781714555709L);
                }
            case -149666001:
                str6 = "com.facebook.odinusecases.metaai.intentclassifier.m4a.M4AIntentClassifierMLAppJob.Companion";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case -139144734:
                str31 = "com.facebook.messaging.bubbles.settings.BubblesSettingsManager";
                if (str.equals(str31)) {
                    return BubblesSettingsManager.A06.A00(c94974cW);
                }
            case -131212487:
                if (str.equals("com.facebook.common.appchoreographer.USLTaskInstrumentation")) {
                    obj = c94974cW.A00;
                    obj2 = C02P.A0D;
                    if (obj == obj2) {
                    }
                }
            case -127392600:
                str75 = "com.facebook.photos.base.debug.DebugImageTracker.Companion";
                if (str.equals(str75)) {
                }
            case -103647693:
                str3 = "com.facebook.crossposting.configManager.FBUnifiedXpostingConfigsInit.Companion";
                if (str.equals(str3)) {
                }
            case -44951640:
                str30 = "com.facebook.odinusecases.metaai.ner.m4a.M4ANERAppJob";
                if (str.equals(str30)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA032 = C1CO.A03();
                    if (!((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(72341478492150736L)) {
                        j2 = 72341478493461464L;
                        zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                        if (zAcD) {
                        }
                    }
                }
            case -28124196:
                str5 = "com.facebook.messaging.notify.activenotificationstracker.ActiveNotificationsTrackerAppJobListener.Companion";
                if (str.equals(str5)) {
                }
            case 39659245:
                str6 = "com.facebook.messaging.highlightstab.logging.HTSessionManager.Companion";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case 42404570:
                str29 = "com.facebook.messaging.sounds.notification.NotificationSoundInitializer.Companion";
                if (str.equals(str29)) {
                    z = false;
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 == C02P.A0Q && Build.VERSION.SDK_INT >= 29) {
                        return true;
                    }
                }
            case 76054479:
                str28 = "com.facebook.darts.FileDartsLoggerAppJob";
                if (str.equals(str28)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0D) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36320317927407827L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case 96822458:
                if (str.equals("com.facebook.prefs.shared.heavy.HeavyNodeInstrumentation.Companion")) {
                    if (((C02P) ((C19A) C272118f.A01(68421)).A00.A00.get()).ordinal() == 1) {
                        return C16320gt.A01(C18N.A0D()).A8e;
                    }
                    return false;
                }
            case 104723970:
                str27 = "com.facebook.inspiration.messenger.prefetch.InspirationMessengerAppJob";
                if (str.equals(str27)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36314781714424635L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 200735364:
                str5 = "com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.impl.MsgrBackgroundSyncAppJob.Companion";
                if (str.equals(str5)) {
                }
            case 224275976:
                str34 = "com.facebook.orca.notify.MessengerLauncherBadgesControllerAppJob";
                if (!str.equals(str34)) {
                }
                c02p = c94974cW.A00;
                c02p2 = C02P.A0D;
                if (c02p != c02p2) {
                }
                break;
            case 227838487:
                str28 = "com.facebook.darts.FileDartsLoggerAppJob.FileDartsAppJobCompanion";
                if (str.equals(str28)) {
                }
            case 235191736:
                str26 = "com.facebook.messaging.cutover.secretconversations.appjob.SecretConversationBackgroundLogger";
                if (str.equals(str26)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA033 = C1CO.A08();
                    j3 = 36324758920386430L;
                    c1do = C1DO.A07;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA033).AcD(c1do, j3);
                    if (zAcD) {
                    }
                }
            case 262575958:
                if (str.equals("com.facebook.papaya.fb.messenger.MessengerPapayaBackgroundJob")) {
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316890541797233L)) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36316890543697785L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case 314652508:
                str29 = "com.facebook.messaging.sounds.notification.NotificationSoundInitializer";
                if (str.equals(str29)) {
                }
            case 327892726:
                str41 = "com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger";
                if (str.equals(str41)) {
                }
            case 335163904:
                str27 = "com.facebook.inspiration.messenger.prefetch.InspirationMessengerAppJob.Companion";
                if (str.equals(str27)) {
                }
            case 338715193:
                str25 = "com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob";
                if (str.equals(str25)) {
                    z = false;
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 == C02P.A0Q) {
                        zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287069735936L);
                        if (!zAc4) {
                        }
                    }
                    return z;
                }
            case 354866800:
                if (str.equals("com.facebook.zero.zerobalance.ping.ZeroPaidPingManager")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36311277021039577L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 356141375:
                str24 = "com.meta.fb.fborphansignalprovider.FBScreenshotDetectorAppJob";
                if (str.equals(str24)) {
                    Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA004);
                    InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA004, 65552);
                    FbUserSession fbUserSession3 = C19p.A07;
                    C1BN.A06(interfaceC90234Iy3);
                    return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324247820654022L);
                }
            case 358450409:
                if (str.equals("com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler")) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    boolean zAc45 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321297176741323L);
                    boolean zAc46 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320661521646225L);
                    if (zAc45 && c94974cW.A00 == C02P.A0D) {
                        return true;
                    }
                    return zAc46 && c94974cW.A00 == C02P.A0Q;
                }
            case 380368966:
                str23 = "com.facebook.messaging.lockchat.auth.AuthLockChatState";
                if (str.equals(str23)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36322070270855716L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 385332704:
                str31 = "com.facebook.messaging.bubbles.settings.BubblesSettingsManager.Companion";
                if (str.equals(str31)) {
                }
            case 392430145:
                str22 = "com.meta.fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob.FBAppSessionForegroundTimeMarkAppJobStatic";
                if (str.equals(str22)) {
                    Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA005);
                    InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA005, 65552);
                    FbUserSession fbUserSession4 = C19p.A07;
                    C1BN.A06(interfaceC90234Iy4);
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36324247820719559L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 398087865:
                str61 = "com.facebook.rtc.helpers.rtcinitializer.RtcInitializerAppJob";
                if (str.equals(str61)) {
                }
            case 408250517:
                str21 = "com.facebook.ppml.usecases.ondeviceinstallreferrer.ODIRPurgeJob.Companion";
                if (str.equals(str21)) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36320781780796207L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 433519331:
                str52 = "com.facebook.messaging.familycenter.supervision.appjob.SupervisionEdgeAppJob.Companion";
                if (str.equals(str52)) {
                }
            case 453162804:
                str20 = "com.facebook.fxcal.upsell.common.FxFbAppBackgroundedNativeAuthLoggingUtil.LOG_ON_APP_BACKGROUND";
                if (str.equals(str20)) {
                    C24750yX.A0G(c94974cW, 0);
                    FbUserSession fbUserSessionA023 = ((C19p) C272118f.A01(66011)).A02();
                    mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    z = false;
                    if (!mobileConfigUnsafeContext.Ac4(36319265657928869L)) {
                        return false;
                    }
                    int iOrdinal3 = c94974cW.A00.ordinal();
                    if (iOrdinal3 != 1) {
                        if (iOrdinal3 == 0) {
                            c28061CeA03 = C28061Ce.A01.A03(AbstractC100274mB.A0B, ((FbUserSessionImpl) fbUserSessionA023).A00);
                            j4 = 36600740634760740L;
                        }
                        return z;
                    }
                    c28061CeA03 = C28061Ce.A01.A03(AbstractC100274mB.A03, ((FbUserSessionImpl) fbUserSessionA023).A00);
                    j4 = 36600740634826277L;
                    jAxI = mobileConfigUnsafeContext.AxI(j4);
                    fbSharedPreferencesA0W = C18P.A0W();
                    interfaceC17960lNA0P = C18P.A0P();
                    if (TimeUnit.MILLISECONDS.toDays(interfaceC17960lNA0P.now() - C18O.A06(fbSharedPreferencesA0W, c28061CeA03)) >= jAxI) {
                    }
                    return z;
                }
            case 476955636:
                str19 = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.actions.inboxfolderrollback.MessageRequestFolderInboxRollbackHandler.Companion";
                if (str.equals(str19)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA033 = C1CO.A03();
                    j3 = 72339859288755418L;
                    c1do = C1DO.A0A;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA033).AcD(c1do, j3);
                    if (zAcD) {
                    }
                }
            case 484269554:
                str18 = "com.facebook.quickpromotion.QpClientMetadataAppJob";
                if (str.equals(str18)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36314854727885724L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 487289573:
                str69 = "com.facebook.messaging.responsiveness.touch.loom.MessengerTouchResponsivenessLoomTracer";
                if (str.equals(str69)) {
                }
            case 495412936:
                str70 = "com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob";
                if (str.equals(str70)) {
                }
            case 502957272:
                str39 = "com.facebook.messenger.app.preload.MessengerLightSharedPreferencesCache.Companion";
                if (str.equals(str39)) {
                }
            case 510840101:
                str37 = "com.facebook.security.detectkitv2.m4a.DetectController";
                if (str.equals(str37)) {
                }
            case 534587115:
                if (str.equals("com.facebook.zero.zerobalance.ping.ZeroBalancePingController")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36311277021367258L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 538681588:
                str33 = "com.facebook.messaging.contacts.cache.ContactsServiceListener";
                if (str.equals(str33)) {
                }
            case 540455994:
                str5 = "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob";
                if (str.equals(str5)) {
                }
            case 565695680:
                if (str.equals("com.facebook.memory.surfacemetrics.enabler.m4a.M4aMemoryProgramInitializer") && !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310456681628015L)) {
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36310456681890162L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case 620098788:
                if (str.equals("com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger")) {
                    C28051Cd c28051Cd2 = AggregatedReliabilityLogger.A08;
                    c02p = c94974cW.A00;
                    c02p2 = C02P.A0D;
                    if (c02p != c02p2) {
                    }
                }
            case 622285023:
                str2 = "com.facebook.xapp.messaging.audio.repository.msys.MsysVoiceMessagesProgressBackgroundAppJob";
                if (str.equals(str2)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    return false;
                }
            case 655937248:
                if (str.equals("com.facebook.composer.media.picker.iggallerycard.IGGalleryCardBackgroundedAppJob")) {
                    return IGGalleryCardBackgroundedAppJob.A00(c94974cW);
                }
            case 668556445:
                str2 = "com.facebook.xapp.messaging.audio.repository.msys.MsysVoiceMessagesProgressBackgroundAppJob.Companion";
                if (str.equals(str2)) {
                }
            case 691115683:
                return (str.equals("com.facebook.distribgw.client.di.AppStateSyncerProvider") && C1XO.A01()) ? false : true;
            case 704344791:
                str21 = "com.facebook.ppml.usecases.ondeviceinstallreferrer.ODIRPurgeJob";
                if (str.equals(str21)) {
                }
            case 763015298:
                str40 = "com.facebook.fxcal.upsell.common.FxFbAppStartNativeAuthLoggingUtil.Companion";
                if (str.equals(str40)) {
                }
            case 764250437:
                str3 = "com.facebook.composer.media.picker.sfvToReel.SfvToReelsRetrieveOptInStateAppJob";
                if (str.equals(str3)) {
                }
            case 825489013:
                if (str.equals("com.facebook.papaya.fb.messenger.MessengerPapayaFADoubleLoggingBackgroundJob")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36316890544091004L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 834338804:
                str72 = "com.facebook.messaging.phonebookintegration.contactschangeobserver.ContactChangeObserverRegistrationHandler";
                if (str.equals(str72)) {
                }
            case 834425616:
                if (str.equals("com.facebook.payments.dcp.DcpColdStartSynchronization")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36314262020825277L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 836015918:
                if (str.equals("com.facebook.errorreporting.lacrima.sender.resumable.uploader.LacrimaReportUploader")) {
                    obj = C19510oB.A04 == null ? C0RG.A00 : C0RG.A01;
                    obj2 = C0RG.A01;
                    if (obj == obj2) {
                    }
                }
            case 852765012:
                str59 = "com.facebook.messaging.accountswitch.appjobs.AccountSwitchAppJob";
                if (str.equals(str59)) {
                }
            case 919961905:
                str20 = "com.facebook.fxcal.upsell.common.FxFbAppBackgroundedNativeAuthLoggingUtil";
                if (str.equals(str20)) {
                }
            case 930984577:
                str43 = "com.facebook.messaging.followup.sessiontracker.InboxFollowupAppStateTrackerAppJob";
                if (str.equals(str43)) {
                }
            case 944377938:
                str5 = "com.facebook.messaging.analytics.perf.MessagingPerformanceLogger.Companion";
                if (str.equals(str5)) {
                }
            case 946429181:
                str24 = "com.meta.fb.fborphansignalprovider.FBScreenshotDetectorAppJob.Companion";
                if (str.equals(str24)) {
                }
            case 949658718:
                str32 = "com.facebook.inspiration.messenger.editor.appjob.MessengerInspirationAppJob";
                if (str.equals(str32)) {
                }
            case 960872431:
                if (str.equals("com.facebook.privacyflowtrigger.PrivacyFlowTriggerAppJob")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36315009344611657L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 981511628:
                if (str.equals("com.facebook.battery.pie.RestrictedModeLogger")) {
                    C28061Ce c28061Ce = RestrictedModeLogger.A06;
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 2342153818083231202L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case 988767677:
                str67 = "com.facebook.fxcal.upsell.common.PymkUnitUpsellAppStartNativeAuthUtil.PymkUnitUpsell";
                if (str.equals(str67)) {
                }
            case 1019759033:
                str51 = "com.facebook.darts.MLDWDartsLoggerAppJob";
                if (str.equals(str51)) {
                }
            case 1021082725:
                str22 = "com.meta.fb.fborphansignalprovider.FBAppSessionForegroundTimeMarkAppJob";
                if (str.equals(str22)) {
                }
            case 1022310844:
                str17 = "com.facebook.messaging.archivedchats.subscription.ArchivedFolderStartupSubscriber.Companion";
                if (str.equals(str17)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA033 = C1CO.A08();
                    j3 = 36320704471253735L;
                    c1do = C1DO.A0A;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA033).AcD(c1do, j3);
                    if (zAcD) {
                    }
                }
            case 1031290669:
                str36 = "com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig.Companion";
                if (str.equals(str36)) {
                    zAc42 = ((C4MQ) C272118f.A01(131090)).Ac4(18310940231817502L);
                    if (!zAc42) {
                    }
                    break;
                }
            case 1036734006:
                str26 = "com.facebook.messaging.cutover.secretconversations.appjob.SecretConversationBackgroundLogger.Companion";
                if (str.equals(str26)) {
                }
            case 1037128914:
                str2 = "com.facebook.debug.saddataoverlay.SadDataOverlayAppJob.Companion";
                if (str.equals(str2)) {
                }
            case 1039594726:
                str74 = "com.facebook.messaging.sup.appjob.SUPVideoCallingAppJob";
                if (str.equals(str74)) {
                }
            case 1042560545:
                str60 = "com.facebook.messaging.push.dedup.appjob.MuteStatusUpdateAppJob.Companion";
                if (str.equals(str60)) {
                }
            case 1047253904:
                str48 = "com.facebook.messaging.inbox.jewel.appjob.JewelClientNotificationGeneratorAppJob";
                if (str.equals(str48)) {
                }
            case 1059956982:
                str19 = "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.actions.inboxfolderrollback.MessageRequestFolderInboxRollbackHandler";
                if (str.equals(str19)) {
                }
            case 1070688471:
                str16 = "com.facebook.messaging.business.plugins.adcreation.data.MessagingAdsWarmUpAppJob";
                if (str.equals(str16)) {
                    C24750yX.A0G(c94974cW, 0);
                    C271918d c271918d = new C271918d(68082);
                    Context contextA006 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA006);
                    InterfaceC90234Iy interfaceC90234Iy5 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA006, 65552);
                    FbUserSession fbUserSession5 = C19p.A07;
                    FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy5);
                    z = false;
                    if (c94974cW.A00 == C02P.A0Q) {
                        zAc4 = ((C1tP) c271918d.get()).A03(fbUserSessionA062, false);
                        if (!zAc4) {
                        }
                    }
                    return z;
                }
            case 1071306246:
                str14 = "com.facebook.messaging.logout.appjob.MessengerLogoutAppJob";
                if (str.equals(str14)) {
                    C24750yX.A0G(c94974cW, 0);
                    ((C19p) C272118f.A01(66011)).A02();
                    if (c94974cW.A00 != C02P.A0Q) {
                        return false;
                    }
                    interfaceC88924CqA032 = C1CO.A03();
                    j2 = 72342629542536156L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case 1073705085:
                str13 = "com.facebook.fbavatar.avatarstatusjob.FBAvatarStatusAppJob";
                if (str.equals(str13)) {
                    Context contextA007 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA007);
                    InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA007, 65552);
                    FbUserSession fbUserSession6 = C19p.A07;
                    FbUserSession fbUserSessionA063 = C1BN.A06(interfaceC90234Iy6);
                    AbstractC272018e.A05(68672);
                    C24750yX.A0G(fbUserSessionA063, 0);
                    InterfaceC90164Io interfaceC90164IoA085 = C1CO.A08();
                    C1DO c1do3 = C1DO.A0A;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA085).AcD(c1do3, 36326468317437044L)) {
                        zAcD = ((MobileConfigUnsafeContext) C1CO.A03()).AcD(c1do3, 72342307420840552L);
                        if (zAcD) {
                        }
                    }
                }
            case 1073920477:
                str12 = "com.facebook.messaging.familycenter.scheduledbreaks.appjob.ScheduledBreaksManagerAppJob";
                if (str.equals(str12)) {
                    return ((Boolean) AnonymousClass016.A01(new C22832AsQ(((C19p) C272118f.A01(66011)).A02(), 12)).getValue()).booleanValue();
                }
            case 1089232574:
                str73 = "com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger";
                if (str.equals(str73)) {
                }
            case 1108659089:
                str11 = "com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger";
                if (str.equals(str11)) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36313287066524646L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 1138137719:
                str5 = "com.facebook.messaging.messengerprefs.sync.NotificationPreferenceLoginSync";
                if (str.equals(str5)) {
                }
            case 1225600836:
                str23 = "com.facebook.messaging.lockchat.auth.AuthLockChatState.Companion";
                if (str.equals(str23)) {
                }
            case 1231354918:
                str30 = "com.facebook.odinusecases.metaai.ner.m4a.M4ANERAppJob.Companion";
                if (str.equals(str30)) {
                }
            case 1244425712:
                str18 = "com.facebook.quickpromotion.QpClientMetadataAppJob.Companion";
                if (str.equals(str18)) {
                }
            case 1248837075:
                if (str.equals("com.facebook.resources.impl.loading.downloader.voltron.VoltronResourcePreloader")) {
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36319738104069676L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 1279150304:
                str65 = "com.facebook.rtc.helpers.rtcinitializer.dgwplatformizedsignalingproxyinit.DgwPlatformizedSignalingProxyInitializerAppJob.Companion";
                if (str.equals(str65)) {
                }
            case 1304642485:
                str10 = "com.facebook.messaging.notify.logging.conditionalworkerimpl.PushSettingsReporter.Companion";
                if (str.equals(str10)) {
                    C24750yX.A0G(c94974cW, 0);
                    obj = c94974cW.A00;
                    if (obj != C02P.A0Q) {
                        obj2 = C02P.A0j;
                        if (obj == obj2) {
                        }
                    }
                }
            case 1333676876:
                str46 = "com.facebook.feedback.reactions.info.FeedbackReactionsDownloader";
                if (str.equals(str46)) {
                }
            case 1388862119:
                str6 = "com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage.Companion";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case 1408763255:
                str25 = "com.facebook.messaging.banner.datafetch.connectivity.datasource.ConnectionStatusAppJob.Companion";
                if (str.equals(str25)) {
                }
            case 1425822198:
                str9 = "com.facebook.common.memory.frameworkoemleakfix.di.FrameworkOemLeakFixHelper.Companion";
                if (str.equals(str9)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A08();
                    j = 36319570600017357L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 1444204903:
                str6 = "com.facebook.messaging.accountswitch.appjobs.SwitchAccountUnseenFetchJob";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case 1453982605:
                str63 = "com.facebook.messenger.app.update.InAppUpdater.Companion";
                if (str.equals(str63)) {
                }
            case 1456400784:
                str5 = "com.facebook.messaging.screensignaldetection.ScreenSecureActionRegistrationAppJob";
                if (str.equals(str5)) {
                }
            case 1468862139:
                str13 = "com.facebook.fbavatar.avatarstatusjob.FBAvatarStatusAppJob.Companion";
                if (str.equals(str13)) {
                }
            case 1479162046:
                str17 = "com.facebook.messaging.archivedchats.subscription.ArchivedFolderStartupSubscriber";
                if (str.equals(str17)) {
                }
            case 1479733862:
                str44 = "com.facebook.messaging.nativepagereply.filters.appjob.BusinessInboxFiltersResetAppJob";
                if (str.equals(str44)) {
                }
            case 1516948047:
                if (str.equals("com.facebook.sync.SyncInitializer")) {
                    break;
                }
            case 1519297855:
                str45 = "com.facebook.mqttbypass.implementation.di.MqttBypassAppJobDi.Companion";
                if (str.equals(str45)) {
                }
            case 1535408214:
                str77 = "com.facebook.messaging.peopletab.segments.activenow.loader.ActiveNowPrefetcher.Companion";
                if (str.equals(str77)) {
                }
            case 1538297901:
                str56 = "com.facebook.storage.analytics.FBFileMonitorScheduler.Companion";
                if (str.equals(str56)) {
                }
            case 1539621874:
                str8 = "com.facebook.audience.wearable.cache.WearablesDeviceInfoCacheAppJob";
                if (str.equals(str8)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    interfaceC88924CqA03 = C1CO.A03();
                    j = 72343050449593807L;
                    return ((MobileConfigUnsafeContext) interfaceC88924CqA03).Ac4(j);
                }
            case 1541498754:
                if (str.equals("com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobForeground")) {
                    C24750yX.A0G(c94974cW, 0);
                    c02p = c94974cW.A00;
                    c02p2 = C02P.A02;
                    if (c02p != c02p2) {
                    }
                }
            case 1566698401:
                str5 = "com.facebook.messaging.additionalprofiles.drawer.gating.appjob.AccountAwareDrawerGatingSharedPrefsWriter.Companion";
                if (str.equals(str5)) {
                }
            case 1590343159:
                str10 = "com.facebook.messaging.notify.logging.conditionalworkerimpl.PushSettingsReporter";
                if (str.equals(str10)) {
                }
            case 1605437514:
                str7 = "com.facebook.messaging.msys.thread.aibot.prefetcher.MetaAiBotInit";
                if (str.equals(str7)) {
                    ((C19p) C272118f.A01(66011)).A02();
                    InterfaceC90164Io interfaceC90164IoA086 = C1CO.A08();
                    C1DO c1do4 = C1DO.A0A;
                    boolean zAcD2 = ((MobileConfigUnsafeContext) interfaceC90164IoA086).AcD(c1do4, 36321052367733852L);
                    zAcD = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do4, 2342164061584835696L);
                    if (!zAcD2) {
                        return false;
                    }
                    if (zAcD) {
                    }
                }
            case 1620117619:
                if (str.equals("com.facebook.messaging.filelogger.MessagingFileLogger")) {
                    zAc5 = MessagingFileLogger.A01.booleanValue();
                    return !zAc5;
                }
            case 1647125350:
                str35 = "com.facebook.rp.platform.metaai.rsys.pregeneratesdp.appjob.PregenerateSdpAppJob";
                if (str.equals(str35)) {
                }
            case 1676404886:
                if (str.equals("com.facebook.battery.cpuspin.di.FbCpuSpinScheduler")) {
                    if (FbCpuSpinScheduler.A05) {
                        return FbCpuSpinScheduler.A04;
                    }
                    boolean zAc47 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310615593059245L);
                    FbCpuSpinScheduler.A04 = zAc47;
                    FbCpuSpinScheduler.A05 = true;
                    return zAc47;
                }
            case 1680832528:
                str47 = "com.facebook.xapp.messaging.wellbeing.unknowncontact.advancedspamfilteringcontrols.sync.AdvancedSpamFilteringControlsSyncManager";
                if (str.equals(str47)) {
                }
            case 1703483220:
                str2 = "com.facebook.debug.saddataoverlay.SadDataOverlayAppJob";
                if (str.equals(str2)) {
                }
            case 1722059320:
                str5 = "com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob.Companion";
                if (str.equals(str5)) {
                }
            case 1787944196:
                str14 = "com.facebook.messaging.logout.appjob.MessengerLogoutAppJob.Companion";
                if (str.equals(str14)) {
                }
            case 1793647991:
                str50 = "com.facebook.partneranalytics.simcarrier.SimCarrierInfoLogWorkerAppJob";
                if (str.equals(str50)) {
                }
            case 1796502889:
                str58 = "com.facebook.messaging.familycenter.dailytimelimit.appjob.DailyTimeLimitManagerAppJob.Companion";
                if (str.equals(str58)) {
                }
            case 1804910383:
                str6 = "com.facebook.messaging.highlightstab.logging.HTSessionManager";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case 1806687893:
                str16 = "com.facebook.messaging.business.plugins.adcreation.data.MessagingAdsWarmUpAppJob.Companion";
                if (str.equals(str16)) {
                }
            case 1807562403:
                str5 = "com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupAutoOnboardingJob";
                if (str.equals(str5)) {
                }
            case 1814700388:
                str4 = "com.facebook.messaging.advancedcrypto.thread.events.handler.disappearingmessage.adminmessage.CleanDisappearingMessagePrefKeyAppJob";
                if (str.equals(str4)) {
                    C24750yX.A0G(c94974cW, 0);
                    C271918d c271918d2 = new C271918d(67734);
                    FbUserSession fbUserSessionA024 = ((C19p) C272118f.A01(66011)).A02();
                    C02P c02p5 = c94974cW.A00;
                    if (c02p5 != C02P.A0D && c02p5 != C02P.A0Q) {
                        return false;
                    }
                    c271918d2.get();
                    C24750yX.A0G(fbUserSessionA024, 0);
                    interfaceC88924CqA032 = C1CO.A08();
                    j2 = 36314927744033894L;
                    zAcD = ((MobileConfigUnsafeContext) interfaceC88924CqA032).Ac4(j2);
                    if (zAcD) {
                    }
                }
            case 1819871970:
                str4 = "com.facebook.messaging.advancedcrypto.thread.events.handler.disappearingmessage.adminmessage.CleanDisappearingMessagePrefKeyAppJob.Companion";
                if (str.equals(str4)) {
                }
            case 1842811061:
                str38 = "com.facebook.messaging.newfriendbump.turnonsetting.appjob.NewFriendBumpTurnOnSettingAppJob";
                if (str.equals(str38)) {
                }
            case 1854999112:
                str7 = "com.facebook.messaging.msys.thread.aibot.prefetcher.MetaAiBotInit.Companion";
                if (str.equals(str7)) {
                }
            case 1863319302:
                if (str.equals("com.facebook.resources.impl.OptionalStringResourcesAppJob")) {
                    Context contextA008 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0G(contextA008, 0);
                    return C16320gt.A01(contextA008).AAH;
                }
            case 1892327631:
                str11 = "com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger.Companion";
                if (str.equals(str11)) {
                }
            case 1915974008:
                str9 = "com.facebook.common.memory.frameworkoemleakfix.di.FrameworkOemLeakFixHelper";
                if (str.equals(str9)) {
                }
            case 1938576368:
                str8 = "com.facebook.audience.wearable.cache.WearablesDeviceInfoCacheAppJob.Companion";
                if (str.equals(str8)) {
                }
            case 1979796981:
                str3 = "com.facebook.crossposting.configManager.FBUnifiedXpostingConfigsInit";
                if (str.equals(str3)) {
                }
            case 2005308918:
                str79 = "com.facebook.quickpromotion.interstitialondemand.QpBatchFetchAppJob";
                if (str.equals(str79)) {
                }
            case 2013674165:
                str6 = "com.facebook.video.plugins.AutoplayIntentSignalMonitor.Companion";
                zAc42 = str.equals(str6);
                if (!zAc42) {
                }
                break;
            case 2046743430:
                str5 = "com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.impl.MsgrBackgroundSyncAppJob";
                if (str.equals(str5)) {
                }
            case 2060174038:
                str76 = "com.facebook.messaging.games.emojipong.emojipongappjob.EmojiPongLoadAvatarJob";
                if (str.equals(str76)) {
                }
            case 2067917237:
                str3 = "com.facebook.fbshorts.analytics.interruption.FbShortsInterruptionStateManager";
                if (str.equals(str3)) {
                }
            case 2087527104:
                str49 = "com.facebook.zero.trigger.ZeroBalanceForegroundTrigger.Companion";
                if (str.equals(str49)) {
                }
            case 2089558043:
                str12 = "com.facebook.messaging.familycenter.scheduledbreaks.appjob.ScheduledBreaksManagerAppJob.Companion";
                if (str.equals(str12)) {
                }
            case 2091919694:
                str42 = "com.facebook.workchat.tagbots.loader.TagBotsLoader.Companion";
                if (str.equals(str42)) {
                }
            case 2104704108:
                str57 = "com.facebook.messaging.rtc.logging.connectfunnel.appjob.xplat.OrcaConnectFunnelXplatAppJob.Companion";
                if (str.equals(str57)) {
                }
            case 2143398763:
                str15 = "com.facebook.messaging.wearable.plugins.appjob.WarpPluginAppJob";
                if (str.equals(str15)) {
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:1114:0x043d, code lost:
    
        r17 = java.lang.Long.valueOf(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:967:0x00b5, code lost:
    
        if (p000X.C1GO.A05() != false) goto L968;
     */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:1080:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:1150:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:1152:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:1153:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:1154:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:1155:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:1156:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:1334:0x0d18  */
    /* JADX WARN: Removed duplicated region for block: B:1335:0x0d1d  */
    /* JADX WARN: Removed duplicated region for block: B:1612:0x1b60 A[PHI: r4
      0x1b60: PHI (r4v34 java.util.List) = (r4v33 java.util.List), (r4v28 java.util.List) binds: [B:1622:0x1bfb, B:1611:0x1b5e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:982:0x0126 A[PHI: r2
      0x0126: PHI (r2v308 com.facebook.appperf.timeout.apps.M4aTimeoutConfigInitializer) = 
      (r2v307 com.facebook.appperf.timeout.apps.M4aTimeoutConfigInitializer)
      (r2v311 com.facebook.appperf.timeout.apps.M4aTimeoutConfigInitializer)
     binds: [B:981:0x0124, B:978:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C3CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0j(int i) throws Exception {
        AbstractC63672uT c22w;
        AbstractC63672uT c22w2;
        C0M4 c0m4;
        EnumC100504mj enumC100504mj;
        int iOrdinal;
        C9YC c9yc;
        C101914pP c101914pPA00;
        String str;
        Integer num;
        C118465hl c118465hl;
        String strA0Z;
        C5XT c5xt;
        C5XU c5xu;
        C28301Dr c28301DrA02;
        C1CI c1ciA07;
        Runnable runnableC36100HEq;
        List list;
        int i2;
        Object obj;
        C48c c48cEdit;
        long j;
        Handler handlerA0I;
        Runnable runnableC114205Xp;
        InterfaceC90164Io interfaceC90164IoA0L;
        long j2;
        long jA0B;
        BackgroundAudioStateManager backgroundAudioStateManager;
        C99994lh c99994lh;
        C5KB c100034ll;
        FBPayMessengerConfig fBPayMessengerConfig;
        File parentFile;
        String str2;
        int length;
        final NetChecker netChecker;
        int i3;
        String strA00;
        boolean z;
        String path;
        InputStream fileInputStream;
        M4aTimeoutConfigInitializer m4aTimeoutConfigInitializer;
        try {
        } catch (Exception e) {
            C18960nH.A0I("EncryptedBackupAutoOnboardingJob", "Error in onLoginComplete AppJob", e);
        }
        switch (i) {
            case 0:
                AccountSwitchPerfLogger accountSwitchPerfLogger = (AccountSwitchPerfLogger) C272118f.A01(131476);
                if (((C39511nr) accountSwitchPerfLogger.A05.A00.get()).A00.Ac4(18311940959263792L) && accountSwitchPerfLogger.A06()) {
                    AccountSwitchPerfLogger.A00(accountSwitchPerfLogger).markerPoint(2293791, "app_backgrounded");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 1:
                AcraCriticalDataController acraCriticalDataController = (AcraCriticalDataController) C272118f.A01(131472);
                String str3 = (String) acraCriticalDataController.A04.get();
                Context context = acraCriticalDataController.A00;
                C24750yX.A0B(context);
                String str4 = (String) acraCriticalDataController.A03.get();
                if (str3 == null) {
                    str3 = "-5";
                }
                CriticalAppData.setUserAndDeviceId(context, str4, str3, ((C30851Pw) acraCriticalDataController.A02.A00.get()).A03(), TriState.YES == acraCriticalDataController.A01);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 2:
                ApkTestingExposureLogger apkTestingExposureLogger = (ApkTestingExposureLogger) AbstractC272018e.A05(68636);
                C0M4 c0m42 = apkTestingExposureLogger.A00.A00;
                c0m42.get();
                if (!C1GO.A04()) {
                    c0m42.get();
                    break;
                }
                A0H(apkTestingExposureLogger, c0m42);
                return;
            case 3:
                C272118f.A01(279);
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341530035100687L)) {
                    try {
                        File fileA0F = AnonymousClass001.A0F(AnonymousClass030.A02(contextA00), Integer.toString(BuildConstants.A00()));
                        if (fileA0F.exists() && fileA0F.lastModified() == 1) {
                            fileA0F.delete();
                        }
                    } catch (Throwable unused) {
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 4:
                m4aTimeoutConfigInitializer = (M4aTimeoutConfigInitializer) C272118f.A01(68637);
                if (m4aTimeoutConfigInitializer.A01) {
                    ((C19p) C272118f.A01(66011)).A02();
                    if (!M4aTimeoutConfigInitializer.A02) {
                        M4aTimeoutConfigInitializer.A02 = true;
                        InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) m4aTimeoutConfigInitializer.A00.A00.get();
                        final Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA002);
                        if (((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36317294268461324L)) {
                            if (!AbstractC13920cd.A00) {
                                AbstractC13920cd.A00 = true;
                                final HandlerThread handlerThreadA08 = AbstractC93744aC.A08("SystemConfigReader", 10);
                                AnonymousClass001.A0A(handlerThreadA08).postDelayed(new Runnable() { // from class: X.0cc
                                    public static final String __redex_internal_original_name = "SystemConfigReader$1";

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Context context2 = contextA002;
                                        AbstractC13920cd.A00(context2, "anr_timeout_setting", true);
                                        AbstractC13920cd.A00(context2, "lmk_minfree_setting", true);
                                        File fileA0F2 = AnonymousClass001.A0F(context2.getCacheDir(), "temp_service_jar_dex");
                                        if (!fileA0F2.exists()) {
                                            fileA0F2.mkdir();
                                        }
                                        if (fileA0F2.exists()) {
                                            File[] fileArrListFiles = fileA0F2.listFiles();
                                            if (fileArrListFiles != null) {
                                                for (File file : fileArrListFiles) {
                                                    file.deleteOnExit();
                                                }
                                            }
                                            fileA0F2.deleteOnExit();
                                        }
                                        handlerThreadA08.quitSafely();
                                    }
                                }, 180000L);
                            }
                            C114795aY.A01 = true;
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 5:
                m4aTimeoutConfigInitializer = (M4aTimeoutConfigInitializer) C272118f.A01(68637);
                if (!m4aTimeoutConfigInitializer.A01) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 6:
                C272118f.A01(69338);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340387572945753L)) {
                    C94794cD.A05.A00().A01();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 7:
                ReportAndroidDexInfoAppJob reportAndroidDexInfoAppJob = (ReportAndroidDexInfoAppJob) C272118f.A01(68638);
                Context context2 = FbInjector.A02;
                C24750yX.A0C(context2);
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) reportAndroidDexInfoAppJob.A00.A00.get();
                C24750yX.A0G(interfaceC17960lN, 1);
                PackageManager packageManager = context2.getPackageManager();
                if (packageManager != null) {
                    C114185Xm c114185Xm = new C114185Xm(context2, packageManager, interfaceC17960lN);
                    C114195Xn c114195Xn = C114195Xn.A01;
                    InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(reportAndroidDexInfoAppJob.A01);
                    C24750yX.A0G(interfaceC12540aGA03, 0);
                    synchronized (c114195Xn) {
                        z = C114195Xn.A00;
                        C114195Xn.A00 = false;
                    }
                    if (z) {
                        C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA03, C1OD.A02, "android_dex_info");
                        if (c62112rgA00.isSampled()) {
                            C0T6.A01("android_dex_info", -1319331948);
                            try {
                                c62112rgA00.A7f("name", "base");
                                C0K4 c0k4 = c114185Xm.A0A;
                                c62112rgA00.A6X("art_version_code", Long.valueOf(((Number) c0k4.getValue()).longValue()));
                                File file = c114185Xm.A09;
                                c62112rgA00.A6X(C18M.A00(2220), Long.valueOf((file == null || !file.exists()) ? 0L : file.lastModified()));
                                Context context3 = c114185Xm.A01;
                                c62112rgA00.A6X("time_after_install_or_update", Long.valueOf(DexStoreUtils.getLastAppInstallOrUpdateTime(context3) != -1 ? (c114185Xm.A03.now() - DexStoreUtils.getLastAppInstallOrUpdateTime(context3)) / 1000 : -1L));
                                String baseOdexDex2OatCmdLine = OreoFileUtils.getBaseOdexDex2OatCmdLine(context3);
                                C24750yX.A0C(baseOdexDex2OatCmdLine);
                                c62112rgA00.A7f("dex2oat_cmdline", baseOdexDex2OatCmdLine);
                                File file2 = c114185Xm.A04;
                                c62112rgA00.A6X("art_image_size", Long.valueOf((file2 == null || !file2.exists()) ? 0L : file2.length()));
                                c62112rgA00.A6X("art_image_last_modified", Long.valueOf((file2 == null || !file2.exists()) ? 0L : file2.lastModified()));
                                File file3 = c114185Xm.A08;
                                c62112rgA00.A6X("odex_size", Long.valueOf((file3 == null || !file3.exists()) ? 0L : file3.length()));
                                c62112rgA00.A6X(C18M.A00(1931), Long.valueOf((file3 == null || !file3.exists()) ? 0L : file3.lastModified()));
                                c62112rgA00.A6X("vdex_size", Long.valueOf((file == null || !file.exists()) ? 0L : file.length()));
                                if (c114185Xm.A00 == -1) {
                                    ((Number) c0k4.getValue()).longValue();
                                }
                                c62112rgA00.A6X("get_art_version_code_ms", Long.valueOf(c114185Xm.A00));
                                File file4 = c114185Xm.A05;
                                if (file4 == null || (path = file4.getPath()) == null) {
                                    path = "";
                                }
                                c62112rgA00.A7f("apk_dir", path);
                                Long vDexFileInDMSize = DexStoreUtils.getVDexFileInDMSize(context3);
                                c62112rgA00.A6X(C18M.A00(1235), Long.valueOf(vDexFileInDMSize != null ? vDexFileInDMSize.longValue() : 0L));
                                Long baselineProfileInDMSize = DexStoreUtils.getBaselineProfileInDMSize(context3);
                                c62112rgA00.A6X("baseline_profile_size", Long.valueOf(baselineProfileInDMSize != null ? baselineProfileInDMSize.longValue() : 0L));
                                c62112rgA00.A6X("baseline_profile_crc", DexStoreUtils.getBaselineProfileInDMCrc(context3));
                                File file5 = c114185Xm.A06;
                                c62112rgA00.A6X("dm_size", Long.valueOf((file5 == null || !file5.exists()) ? 0L : file5.length()));
                                c62112rgA00.A7f("installer_name", c114185Xm.A01());
                                long j3 = C17E.A01;
                                if (j3 != -1) {
                                    long jA00 = j3 - AbstractC18730mj.A00();
                                    Long lValueOf = jA00 != -1 ? Long.valueOf(jA00) : null;
                                    c62112rgA00.A6X("app_component_factory_load_ms", lValueOf);
                                    long j4 = C17E.A02;
                                    if (j4 != -1) {
                                        long jA002 = j4 - AbstractC18730mj.A00();
                                        Long lValueOf2 = jA002 != -1 ? Long.valueOf(jA002) : null;
                                        c62112rgA00.A6X("application_load_ms", lValueOf2);
                                        String str5 = System.getenv("BOOTCLASSPATH");
                                        C24750yX.A0C(str5);
                                        c62112rgA00.A7f("bootclasspath", str5);
                                        c62112rgA00.A6X("start_requested_to_bind_ms", C114185Xm.A00());
                                        Long lValueOf3 = null;
                                        Long lValueOf4 = null;
                                        try {
                                            fileInputStream = new FileInputStream(new File(AbstractC10760Rg.A0i("/proc/", "/stat", Process.myPid())));
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                                            int i4 = 0;
                                            while (true) {
                                                int i5 = bufferedInputStream.read();
                                                if (i5 == -1 || i5 == 32) {
                                                    i4++;
                                                    if (i4 >= 21) {
                                                        int i6 = bufferedInputStream.read();
                                                        Long lValueOf5 = null;
                                                        if (i6 != -1 && i6 != 48 && 49 <= i6 && i6 < 58) {
                                                            long j5 = i6;
                                                            while (true) {
                                                                long j6 = j5 - 48;
                                                                int i7 = bufferedInputStream.read();
                                                                if (i7 == -1 || i7 == 32) {
                                                                    break;
                                                                } else if (48 <= i7 && i7 < 58) {
                                                                    j5 = (j6 * 10) + i7;
                                                                }
                                                            }
                                                        }
                                                        fileInputStream.close();
                                                        if (lValueOf5 != null) {
                                                            lValueOf4 = Long.valueOf((lValueOf5.longValue() * 1000) / Os.sysconf(OsConstants._SC_CLK_TCK));
                                                            if (lValueOf4 != null) {
                                                                lValueOf3 = Long.valueOf(Process.getStartElapsedRealtime() - lValueOf4.longValue());
                                                            }
                                                        }
                                                        c62112rgA00.A6X("fork_to_bind_ms", lValueOf3);
                                                        String[] strArr = context3.getApplicationInfo().sharedLibraryFiles;
                                                        C24750yX.A0B(strArr);
                                                        List listAsList = Arrays.asList(strArr);
                                                        C24750yX.A0C(listAsList);
                                                        c62112rgA00.A7u("shared_libraries", listAsList);
                                                        String[] strArr2 = context3.getApplicationInfo().splitNames;
                                                        c62112rgA00.A7u("splits", strArr2 != null ? AbstractC061004r.A0D(strArr2) : C17700kr.A00);
                                                        c62112rgA00.A6X("application_info_flags", Long.valueOf(context3.getApplicationInfo().flags));
                                                        c62112rgA00.A6X("rlimit_memlock_soft", Long.valueOf(DalvikInternals.getMemlockLimit(true)));
                                                        c62112rgA00.A6X("rlimit_memlock_hard", Long.valueOf(DalvikInternals.getMemlockLimit(false)));
                                                        c62112rgA00.Beo();
                                                        C0T6.A00(-641482921);
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                C0GM.A00(fileInputStream, th);
                                                throw th2;
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                C0T6.A00(-1293120192);
                                throw th3;
                            }
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 8:
                C272118f.A01(132753);
                ((C170227xF) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 131272)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 9:
                EarlyInjectionReporterImpl earlyInjectionReporterImpl = (EarlyInjectionReporterImpl) C272118f.A01(66012);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                CopyOnWriteArrayList copyOnWriteArrayList = earlyInjectionReporterImpl.A00;
                if (copyOnWriteArrayList != null) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        C1BQ c1bq = (C1BQ) it.next();
                        int iIntValue = c1bq.A00.intValue();
                        switch (iIntValue) {
                            case 0:
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36319836888055503L)) {
                                    i3 = 817903983;
                                    Throwable th4 = c1bq.A01;
                                    switch (iIntValue) {
                                        case 0:
                                            strA00 = "Qpl";
                                            break;
                                        case 1:
                                            strA00 = AnonymousClass000.A00(181);
                                            break;
                                        case 2:
                                            strA00 = "SessionlessMobileConfig";
                                            break;
                                        case 3:
                                            strA00 = C18M.A00(781);
                                            break;
                                        case 4:
                                            strA00 = "CombinedThreadPool";
                                            break;
                                        default:
                                            strA00 = "AnalyticsLogger";
                                            break;
                                    }
                                    C18960nH.A0L("EarlyInjectionReporterImpl", "%s was first injected outside of its dedicated AppInit. Is the calling code missing an AppInit dependency?", th4, strA00);
                                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(earlyInjectionReporterImpl.A02), "tooEarly", th4, i3);
                                    break;
                                } else {
                                    break;
                                }
                            case 1:
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36319836888252112L)) {
                                    i3 = 817897897;
                                    Throwable th42 = c1bq.A01;
                                    switch (iIntValue) {
                                    }
                                    C18960nH.A0L("EarlyInjectionReporterImpl", "%s was first injected outside of its dedicated AppInit. Is the calling code missing an AppInit dependency?", th42, strA00);
                                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(earlyInjectionReporterImpl.A02), "tooEarly", th42, i3);
                                    break;
                                } else {
                                    break;
                                }
                            case 2:
                                if (C18N.A1X(interfaceC90164IoA08, 36319836888317649L)) {
                                    i3 = 817899926;
                                    Throwable th422 = c1bq.A01;
                                    switch (iIntValue) {
                                    }
                                    C18960nH.A0L("EarlyInjectionReporterImpl", "%s was first injected outside of its dedicated AppInit. Is the calling code missing an AppInit dependency?", th422, strA00);
                                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(earlyInjectionReporterImpl.A02), "tooEarly", th422, i3);
                                    break;
                                } else {
                                    break;
                                }
                            case 3:
                                if (C18N.A1X(interfaceC90164IoA08, 36319836888383186L)) {
                                    i3 = 817903434;
                                    Throwable th4222 = c1bq.A01;
                                    switch (iIntValue) {
                                    }
                                    C18960nH.A0L("EarlyInjectionReporterImpl", "%s was first injected outside of its dedicated AppInit. Is the calling code missing an AppInit dependency?", th4222, strA00);
                                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(earlyInjectionReporterImpl.A02), "tooEarly", th4222, i3);
                                    break;
                                } else {
                                    break;
                                }
                            case 4:
                                if (C18N.A1X(interfaceC90164IoA08, 36319836888448723L)) {
                                    i3 = 817902931;
                                    Throwable th42222 = c1bq.A01;
                                    switch (iIntValue) {
                                    }
                                    C18960nH.A0L("EarlyInjectionReporterImpl", "%s was first injected outside of its dedicated AppInit. Is the calling code missing an AppInit dependency?", th42222, strA00);
                                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(earlyInjectionReporterImpl.A02), "tooEarly", th42222, i3);
                                    break;
                                } else {
                                    break;
                                }
                            default:
                                if (C18N.A1X(interfaceC90164IoA08, 36319836888514260L)) {
                                    i3 = 817895723;
                                    Throwable th422222 = c1bq.A01;
                                    switch (iIntValue) {
                                    }
                                    C18960nH.A0L("EarlyInjectionReporterImpl", "%s was first injected outside of its dedicated AppInit. Is the calling code missing an AppInit dependency?", th422222, strA00);
                                    AbstractC93754aD.A1H((C0NX) C273418w.A0D(earlyInjectionReporterImpl.A02), "tooEarly", th422222, i3);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                earlyInjectionReporterImpl.A00 = null;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 10:
                FbAnimatorLeakDetector fbAnimatorLeakDetector = (FbAnimatorLeakDetector) C272118f.A01(49444);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313862588407676L)) {
                    C5ZH c5zh = ((C5ZG) C273418w.A0D(fbAnimatorLeakDetector.A00)).A00;
                    try {
                        ReadWriteLock readWriteLock = C0IH.A01;
                        readWriteLock.writeLock().lock();
                        C0IH.A00.add(c5zh);
                        readWriteLock.writeLock().unlock();
                        FbAnimatorLeakDetector.A01.set(true);
                    } catch (Throwable th5) {
                        C0IH.A01.writeLock().unlock();
                        throw th5;
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 11:
                FbAnimatorLeakDetector fbAnimatorLeakDetector2 = (FbAnimatorLeakDetector) C272118f.A01(49444);
                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession3 = C19p.A07;
                C1BN.A06(interfaceC90234Iy3);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313862588407676L) && FbAnimatorLeakDetector.A01.get()) {
                    final C5ZG c5zg = (C5ZG) C273418w.A0D(fbAnimatorLeakDetector2.A00);
                    c5zg.A02.schedule(new Runnable() { // from class: X.5gm
                        public static final String __redex_internal_original_name = "AnimatorLeakDetectorImpl$detectBackgroundAnimator$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            List<C140776iG> listUnmodifiableList;
                            Animator animator;
                            C5ZG c5zg2 = c5zg;
                            synchronized (c5zg2) {
                                if (C14310dO.A04.A01()) {
                                    C5ZH c5zh2 = c5zg2.A00;
                                    synchronized (c5zh2) {
                                        listUnmodifiableList = Collections.unmodifiableList(AnonymousClass001.A0v(c5zh2.A00.values()));
                                        C24750yX.A0C(listUnmodifiableList);
                                    }
                                    for (C140776iG c140776iG : listUnmodifiableList) {
                                        if (c140776iG != null) {
                                            WeakReference weakReference = c140776iG.A01;
                                            if (((Animator) weakReference.get()) != null && (animator = (Animator) weakReference.get()) != null && animator.isRunning()) {
                                                Throwable th6 = c140776iG.A00;
                                                C18960nH.A0H("AnimatorLeakDetector", "Found a Animator Leak", th6);
                                                Iterator it2 = c5zg2.A01.iterator();
                                                while (it2.hasNext()) {
                                                    it2.next();
                                                    C24750yX.A0H(C0RG.A00, 1, th6);
                                                    C155727Ot c155727Ot = new C155727Ot();
                                                    c155727Ot.A00 = th6;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    String strA0Z2 = AbstractC10760Rg.A0Z("AnimatorLeak:", "RUNNING_IN_BACKGROUND");
                                                    String string = c155727Ot.toString();
                                                    C24750yX.A0G(string, 1);
                                                    C155137Mj c155137Mj = new C155137Mj(string);
                                                    c155137Mj.setStackTrace(c155727Ot.A00.getStackTrace());
                                                    C24750yX.A0G(strA0Z2, 0);
                                                    AbstractC93754aD.A1H(C18P.A0X(), strA0Z2, c155137Mj, 213324174);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 12:
                SamsungWarningNotificationLogger samsungWarningNotificationLogger = (SamsungWarningNotificationLogger) C272118f.A01(68640);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314313559974251L)) {
                    C1Dq c1Dq = new C1Dq((C4DX) samsungWarningNotificationLogger.A06.get());
                    c1Dq.A05(samsungWarningNotificationLogger, "com.samsung.android.action.WARNING_NOTIFICATION");
                    c1Dq.A04(AbstractC93754aD.A0I(samsungWarningNotificationLogger.A01));
                    c28301DrA02 = c1Dq.A02();
                    c28301DrA02.Cm1();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 13:
                Object obj2 = ((SamsungWarningNotificationLogger) C272118f.A01(68640)).A05;
                obj = obj2;
                synchronized (obj2) {
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 14:
                FBAutofillDataManagerInit fBAutofillDataManagerInit = (FBAutofillDataManagerInit) C272118f.A01(68644);
                FbUserSession fbUserSessionA02 = ((C19p) C273518x.A00(66011).A00.get()).A02();
                fBAutofillDataManagerInit.A01.get();
                A0M(new C99414kg(fBAutofillDataManagerInit.A00, fbUserSessionA02, "AutofillDataManagerInit_app_job_session_id"));
                return;
            case 15:
                ((FbColdStartExperimentsWriter) C272118f.A01(99506)).A00.A0b();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 16:
                ZawgyiFontDetectorIntegration zawgyiFontDetectorIntegration = (ZawgyiFontDetectorIntegration) C272118f.A01(68649);
                FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C33071bG) AbstractC272018e.A05(67680)).A00.A00.get())).Ac4(36311414457502772L)) {
                    A0I(fbUserSessionA022, zawgyiFontDetectorIntegration);
                    return;
                }
                C62112rg c62112rgA002 = C1NF.A00((C1NF) ((InterfaceC12540aG) C272118f.A01(16518)), C1OD.A02, "myanmar_zawgyi_detection_v2");
                if (c62112rgA002.isSampled()) {
                    A0E(c62112rgA002, zawgyiFontDetectorIntegration);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 17:
                ((C77413if) ((ZawgyiFontDetectorIntegration) C272118f.A01(68649)).A00.A00.get()).A02 = null;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 18:
                FbSharedPreferenceInitializer fbSharedPreferenceInitializer = (FbSharedPreferenceInitializer) AbstractC272018e.A05(66835);
                if (((C19A) fbSharedPreferenceInitializer.A00.A00.get()).A01()) {
                    ((C3T2) C273418w.A0D(fbSharedPreferenceInitializer.A02)).A05();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 19:
                C272118f.A01(147611);
                C1Y5.A00++;
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 20:
                FrameworkOemLeakFixHelper frameworkOemLeakFixHelper = (FrameworkOemLeakFixHelper) C272118f.A01(68650);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319570600017357L)) {
                    C24750yX.A0G(frameworkOemLeakFixHelper.A00, 1);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 21:
            case 22:
                C272118f.A01(69483);
                ((C19p) C272118f.A01(66011)).A02();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 23:
                netChecker = (NetChecker) C272118f.A01(69482);
                final FbUserSession fbUserSessionA023 = ((C19p) C272118f.A01(66011)).A02();
                C24750yX.A0G(fbUserSessionA023, 0);
                C30201ECu c30201ECu = new C30201ECu(netChecker, 0);
                C4DX c4dx = (C4DX) netChecker.A00;
                C1Dq c1Dq2 = new C1Dq(c4dx);
                c1Dq2.A05(c30201ECu, "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                c1Dq2.A02().Cm1();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287067114475L)) {
                    netChecker.A05.A00(new InterfaceC90274Jd() { // from class: X.4Wa
                        @Override // p000X.InterfaceC90274Jd
                        public void Bu8(String str6, int i8, String str7) {
                        }

                        @Override // p000X.InterfaceC90274Jd
                        public void Bu9() {
                        }

                        @Override // p000X.InterfaceC90274Jd
                        public void BuA(String str6, String str7, int i8, int i9, int i10, int i11, int i12) {
                        }

                        @Override // p000X.InterfaceC90274Jd
                        public void BuB(int i8, int i9, int i10) {
                        }

                        @Override // p000X.InterfaceC90274Jd
                        public void BuC(int i8, int i9, String str6, int i10, String str7) {
                            NetChecker netChecker2 = netChecker;
                            netChecker2.A0B = netChecker2.A03.now();
                            NetChecker.A00(EnumC82853sp.A03, netChecker2);
                            netChecker2.A0D.cancel(true);
                            netChecker2.A0D = NetChecker.A0E;
                        }
                    });
                } else {
                    C1Dq c1Dq3 = new C1Dq(c4dx);
                    c1Dq3.A05(new C187628sF(netChecker, 0), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
                    c1Dq3.A02().Cm1();
                    Integer num2 = C0RG.A0N;
                    int iOrdinal2 = netChecker.A09.A01().ordinal();
                    if (iOrdinal2 == 2) {
                        num2 = C0RG.A01;
                    } else if (iOrdinal2 == 0) {
                        num2 = C0RG.A00;
                    } else if (iOrdinal2 == 3) {
                        num2 = C0RG.A0C;
                    }
                    NetChecker.A01(netChecker, num2);
                }
                netChecker.A03();
                netChecker.A02();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 24:
                netChecker = (NetChecker) C272118f.A01(69482);
                if (netChecker.A0C == EnumC82853sp.A02 && netChecker.A0D == NetChecker.A0E) {
                    netChecker.A02();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 25:
                final FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
                FbNetworkManager.A03(FbNetworkManager.A01(fbNetworkManager, false), fbNetworkManager);
                C5Ze c5Ze = new C5Ze(fbNetworkManager);
                C1Dq c1Dq4 = new C1Dq((C4DX) ((C49Y) fbNetworkManager.A0H.A00.get()));
                c1Dq4.A05(c5Ze, "android.net.conn.CONNECTIVITY_CHANGE");
                c1Dq4.A05(c5Ze, "android.net.conn.INET_CONDITION_ACTION");
                c1Dq4.A05(new InterfaceC09450Kv() { // from class: X.5Zf
                    @Override // p000X.InterfaceC09450Kv
                    public void CO9(Context context4, Intent intent, C0NL c0nl) {
                        int iA00 = C0D8.A00(1699540552);
                        C24750yX.A0G(c0nl, 2);
                        boolean zIsInitialStickyBroadcast = c0nl.isInitialStickyBroadcast();
                        FbNetworkManager fbNetworkManager2 = fbNetworkManager;
                        FbNetworkManager.A01(fbNetworkManager2, AnonymousClass001.A1O(zIsInitialStickyBroadcast ? 1 : 0));
                        boolean zIsDeviceIdleMode = ((PowerManager) C273418w.A0D(fbNetworkManager2.A0J)).isDeviceIdleMode();
                        synchronized (fbNetworkManager2.A0O) {
                            try {
                                fbNetworkManager2.A03 = Boolean.valueOf(zIsDeviceIdleMode);
                            } catch (Throwable th6) {
                                C0D8.A01(-1114957652, iA00);
                                throw th6;
                            }
                        }
                        C0D8.A01(859894015, iA00);
                    }
                }, "android.os.action.DEVICE_IDLE_MODE_CHANGED");
                c1Dq4.A05(new InterfaceC09450Kv() { // from class: X.5Zg
                    @Override // p000X.InterfaceC09450Kv
                    public void CO9(Context context4, Intent intent, C0NL c0nl) {
                        int iA00 = C0D8.A00(-1985459904);
                        FbNetworkManager fbNetworkManager2 = fbNetworkManager;
                        synchronized (fbNetworkManager2.A0P) {
                            try {
                                fbNetworkManager2.A04 = Boolean.valueOf(((PowerManager) C273418w.A0D(fbNetworkManager2.A0J)).isPowerSaveMode());
                            } catch (Throwable th6) {
                                C0D8.A01(-980074610, iA00);
                                throw th6;
                            }
                        }
                        C0D8.A01(-1030051018, iA00);
                    }
                }, "android.os.action.POWER_SAVE_MODE_CHANGED");
                c1Dq4.A02().Cm1();
                ((C49Y) fbNetworkManager.A0I.A00.get()).Cus("com.facebook.ocra.ACTION_NETWORK_MANAGER_INITIALIZED");
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 26:
                NetworkConnectionMonitor networkConnectionMonitor = (NetworkConnectionMonitor) C272118f.A01(100376);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310345011101964L) || networkConnectionMonitor.A00 == null) {
                    networkConnectionMonitor.A00 = new C64332vm(networkConnectionMonitor, 0);
                    Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    if (contextA003 == null) {
                        C24750yX.A0F(contextA003);
                    }
                    C273418w c273418wA00 = C27791Ba.A00(contextA003, 131195);
                    ConnectivityManager.NetworkCallback networkCallback = networkConnectionMonitor.A00;
                    if (networkCallback != null) {
                        ((ConnectivityManager) c273418wA00.A00.get()).registerDefaultNetworkCallback(networkCallback);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 27:
                StartupConfigsIniter startupConfigsIniter = (StartupConfigsIniter) C272118f.A01(68647);
                ((C19p) C272118f.A01(66011)).A02();
                startupConfigsIniter.A00.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 28:
                ((IGGalleryCardBackgroundedAppJob) C272118f.A01(213002)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 29:
                ((SfvToReelsRetrieveOptInStateAppJob) C272118f.A01(196944)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 30:
                ((SfvToReelsRetrieveOptInStateAppJob) C272118f.A01(196944)).A02();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 31:
                ((PendingStoryRestoreCoordinator) C272118f.A01(196867)).A02();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 32:
                ((PendingStoryRestoreCoordinator) C272118f.A01(196867)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((PendingStoryRestoreCoordinator) C272118f.A01(196867)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 34:
                ((StoriesTrayVisibilityChangeLogger) C272118f.A01(196945)).A00();
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((StoriesTrayVisibilityChangeLogger) C272118f.A01(196945)).A01();
                throw C0RU.createAndThrow();
            case 36:
                ((PendingStoryStoreAppJobForMessenger) C272118f.A01(196868)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C272118f.A01(68635);
                ((C19p) C272118f.A01(66011)).A02();
                ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318539807799226L);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((FBUnifiedXpostingConfigsInit) C272118f.A01(180543)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC272018e.A05(131958);
                DartsLoggerAppJob.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC272018e.A05(131959);
                FileDartsLoggerAppJob.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC272018e.A05(131959);
                ((N12) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 131956)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC272018e.A05(131960);
                MLDWDartsLoggerAppJob.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                OldDatabasesCleaner oldDatabasesCleaner = (OldDatabasesCleaner) C272118f.A01(68634);
                oldDatabasesCleaner.A01.A00.get();
                if (C1GO.A05()) {
                    C1BN.A09();
                    ImmutableList immutableList = OldDatabasesCleaner.A05;
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(c4ggA0e);
                        try {
                            oldDatabasesCleaner.A00.deleteDatabase(strA0h);
                        } catch (Throwable th6) {
                            C273418w.A06(oldDatabasesCleaner.A02).softReport("old_databases_cleaner", AbstractC10760Rg.A0Z("OldDatabasesCleaner: cannot delete old db: ", strA0h), th6);
                        }
                    }
                    try {
                        parentFile = oldDatabasesCleaner.A00.getDatabasePath(EntityEnrichmentPluginPostmailbox.DB_FILE_EXTENSION).getParentFile();
                    } catch (Throwable th7) {
                        C273418w.A06(oldDatabasesCleaner.A02).softReport("old_databases_cleaner", "OldDatabasesCleaner: Could not find databases folder", th7);
                        parentFile = null;
                    }
                    if (parentFile == null) {
                        str2 = "OldDatabasesCleaner: Databases folder doesn't exist";
                    } else {
                        File[] fileArrListFiles = parentFile.listFiles();
                        if (fileArrListFiles == null || (length = fileArrListFiles.length) == 0) {
                            str2 = "OldDatabasesCleaner: No Files in Database";
                        } else {
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            int i8 = 0;
                            do {
                                String name = fileArrListFiles[i8].getName();
                                C24750yX.A0C(name);
                                hashSetA0x.add(name);
                                i8++;
                            } while (i8 < length);
                            C4GG c4ggA0e2 = C18N.A0e(immutableList);
                            while (c4ggA0e2.hasNext()) {
                                String strA0h2 = AnonymousClass001.A0h(c4ggA0e2);
                                C4GG c4ggA0e3 = C18N.A0e(OldDatabasesCleaner.A04);
                                while (c4ggA0e3.hasNext()) {
                                    String strA0h3 = AnonymousClass001.A0h(c4ggA0e3);
                                    if (hashSetA0x.contains(AbstractC10760Rg.A0Z(strA0h2, strA0h3))) {
                                        File fileA01 = AbstractC10760Rg.A01(strA0h2, strA0h3, parentFile);
                                        if (fileA01.exists()) {
                                            try {
                                                fileA01.delete();
                                            } catch (Throwable th8) {
                                                C273418w.A06(oldDatabasesCleaner.A02).softReport("old_databases_cleaner", AbstractC10760Rg.A0Z("OldDatabasesCleaner: cannot delete old db file ", fileA01.getName()), th8);
                                            }
                                        }
                                    }
                                }
                            }
                            int i9 = 0;
                            do {
                                File file6 = fileArrListFiles[i9];
                                C4GG c4ggA0e4 = C18N.A0e(OldDatabasesCleaner.A03);
                                while (c4ggA0e4.hasNext()) {
                                    String strA0h4 = AnonymousClass001.A0h(c4ggA0e4);
                                    String name2 = file6.getName();
                                    C24750yX.A0C(name2);
                                    C24750yX.A0F(strA0h4);
                                    C24750yX.A0G(strA0h4, 1);
                                    if (name2.endsWith(strA0h4) && file6.exists()) {
                                        try {
                                            file6.delete();
                                        } catch (Throwable th9) {
                                            C273418w.A06(oldDatabasesCleaner.A02).softReport("old_databases_cleaner", AbstractC10760Rg.A0Z("OldDatabasesCleaner: cannot delete invalid db file ", file6.getName()), th9);
                                        }
                                    }
                                }
                                i9++;
                            } while (i9 < length);
                        }
                    }
                    C273418w.A06(oldDatabasesCleaner.A02).DBI("old_databases_cleaner", str2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 44:
                PerfOverlayAppJob perfOverlayAppJob = (PerfOverlayAppJob) C272118f.A01(67641);
                FbUserSession fbUserSessionA024 = ((C19p) C272118f.A01(66011)).A02();
                C104954w8 c104954w8 = (C104954w8) perfOverlayAppJob.A00.get();
                C24750yX.A0G(fbUserSessionA024, 0);
                if (((C30941Qn) c104954w8.A04.A00.get()).A00(fbUserSessionA024)) {
                    A0P(c104954w8);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 45:
                PerfOverlayAppJob perfOverlayAppJob2 = (PerfOverlayAppJob) C272118f.A01(67641);
                ((C19p) C272118f.A01(66011)).A02();
                C104954w8 c104954w82 = (C104954w8) perfOverlayAppJob2.A00.get();
                handlerA0I = (Handler) c104954w82.A03.A00.get();
                runnableC114205Xp = new RunnableC114205Xp(c104954w82);
                handlerA0I.post(runnableC114205Xp);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 46:
                SadDataOverlayAppJob sadDataOverlayAppJob = (SadDataOverlayAppJob) C272118f.A01(132313);
                FbUserSession fbUserSessionA025 = ((C19p) C272118f.A01(66011)).A02();
                C48378N0w c48378N0w = (C48378N0w) sadDataOverlayAppJob.A00.A00.get();
                C24750yX.A0G(fbUserSessionA025, 0);
                c48378N0w.A04.A00.get();
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 47:
                SadDataOverlayAppJob sadDataOverlayAppJob2 = (SadDataOverlayAppJob) C272118f.A01(132313);
                ((C19p) C272118f.A01(66011)).A02();
                ((C48378N0w) sadDataOverlayAppJob2.A00.A00.get()).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                UniqueFamilyDeviceIdBroadcastSender uniqueFamilyDeviceIdBroadcastSender = (UniqueFamilyDeviceIdBroadcastSender) C272118f.A01(65562);
                uniqueFamilyDeviceIdBroadcastSender.A00(((C19p) C272118f.A01(66011)).A02());
                C1LI c1li = (C1LI) AbstractC272018e.A05(16562);
                if (!"1348564698517390".equals(c1li.A01())) {
                    A0G(c1li, uniqueFamilyDeviceIdBroadcastSender);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 49:
                CarrierInsightsDialog carrierInsightsDialog = (CarrierInsightsDialog) C272118f.A01(98702);
                carrierInsightsDialog.A00 = new C36503HVx(carrierInsightsDialog, 0);
                ((C41771sF) carrierInsightsDialog.A03.A00.get()).A0M(carrierInsightsDialog.A00);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                FBAvatarStatusAppJob fBAvatarStatusAppJob = (FBAvatarStatusAppJob) C272118f.A01(99491);
                FbUserSession fbUserSessionA026 = ((C19p) C272118f.A01(66011)).A02();
                fBAvatarStatusAppJob.A00.A00.get();
                C33695Ftx c33695Ftx = new C33695Ftx(fBAvatarStatusAppJob);
                C24750yX.A0G(fbUserSessionA026, 0);
                GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
                C84783ws c84783ws = new C84783ws(C7HB.class, null, "FBAvatarAssetsConfigQuery", null, "fbandroid", null, 541474167, 0, 1160874995L, 1160874995L, false, true);
                c84783ws.A00 = graphQlQueryParamSet;
                C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
                C24750yX.A0F(c84793wtA00);
                Executor executor = (Executor) C272118f.A01(16436);
                FbInjector.A00();
                C1E6.A0E(new EG8(c33695Ftx, 0), C1O9.A02(fbUserSessionA026).A06(c84793wtA00), executor);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 51:
                fBPayMessengerConfig = (FBPayMessengerConfig) C272118f.A01(132011);
                AtomicReference atomicReference = fBPayMessengerConfig.A06;
                if (atomicReference.get() != null) {
                    synchronized (fBPayMessengerConfig) {
                        atomicReference.set(null);
                        C95914eP.A0G(C273418w.A0E(fBPayMessengerConfig.A02));
                    }
                }
                FbUserSession fbUserSessionA0K = C18P.A0K();
                if (((C4MQ) C273418w.A0D(fBPayMessengerConfig.A03)).Ac4(18310940231883039L)) {
                    FBPayMessengerConfig.A00(fbUserSessionA0K, fBPayMessengerConfig);
                } else {
                    C1I7 c1i7A0M = C18P.A0M();
                    C1IT c1it = (C1IT) C273418w.A0D(fBPayMessengerConfig.A00);
                    c1i7A0M.A03("PayConfigInit");
                    c1i7A0M.A02("Background");
                    c1i7A0M.A01 = new OB6(fbUserSessionA0K, fBPayMessengerConfig);
                    c1it.A03(c1i7A0M.A01(), "KeepExisting");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 52:
                fBPayMessengerConfig = (FBPayMessengerConfig) C272118f.A01(132011);
                FbUserSession fbUserSessionA0K2 = C18P.A0K();
                if (((C4MQ) C273418w.A0D(fBPayMessengerConfig.A03)).Ac4(18310940231883039L)) {
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 53:
                FbShortsInterruptionStateManager fbShortsInterruptionStateManager = (FbShortsInterruptionStateManager) C272118f.A01(115332);
                ((C19p) C272118f.A01(66011)).A02();
                if (fbShortsInterruptionStateManager.A03.compareAndSet(true, false)) {
                    A0R(fbShortsInterruptionStateManager);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 54:
                FontPrefetcher fontPrefetcher = (FontPrefetcher) C272118f.A01(68651);
                FbUserSession fbUserSessionA027 = ((C19p) C272118f.A01(66011)).A02();
                for (EnumC99894lW enumC99894lW : EnumC99894lW.values()) {
                    if (enumC99894lW != EnumC99894lW.A09) {
                        if (enumC99894lW == EnumC99894lW.A0M) {
                            c99994lh = (C99994lh) fontPrefetcher.A00.A00.get();
                            c100034ll = new C100034ll(fbUserSessionA027, enumC99894lW, fontPrefetcher);
                        } else if (enumC99894lW._fileDescriptor != null) {
                            c99994lh = (C99994lh) fontPrefetcher.A00.A00.get();
                            c100034ll = null;
                        }
                        c99994lh.A03(enumC99894lW, c100034ll);
                    } else if (AbstractC100134lv.A00()) {
                        c99994lh = (C99994lh) C273418w.A0D(fontPrefetcher.A00);
                        c100034ll = new C55e(fbUserSessionA027, enumC99894lW, fontPrefetcher);
                        c99994lh.A03(enumC99894lW, c100034ll);
                    }
                }
                String str6 = Build.BRAND;
                C24750yX.A0D(str6);
                Locale locale = Locale.US;
                C24750yX.A0D(locale);
                String lowerCase = str6.toLowerCase(locale);
                C24750yX.A0C(lowerCase);
                if (lowerCase.equals("xiaomi") && C18N.A1X(C1CO.A03(), 72341839271632665L)) {
                    Typeface.create("sans-serif", 0);
                    Typeface.create("sans-serif", 1);
                    Typeface.create(AbstractC36434HSp.A00(24), 0);
                    Typeface.create(AbstractC22351AkC.A00(14), 0);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 55:
                ((InterfaceC163517ka) ((UITrackerLoggingInitializer) C272118f.A01(115368)).A00.get()).BpM();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                ((InterfaceC163517ka) ((UITrackerLoggingInitializer) C272118f.A01(115368)).A00.get()).BpK();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 57:
                AbstractC272018e.A05(68652);
                Context context4 = FbInjector.A02;
                C24750yX.A0C(context4);
                Resources resources = context4.getResources();
                C24750yX.A0C(resources);
                InterfaceC75643dO interfaceC75643dO = AbstractC57862iU.A00;
                AbstractC57862iU.A00(resources, interfaceC75643dO, C01925.error_page_illustrations_fds_failedloadingstate_generalerror);
                Context context5 = FbInjector.A02;
                C24750yX.A0C(context5);
                Resources resources2 = context5.getResources();
                C24750yX.A0C(resources2);
                AbstractC57862iU.A00(resources2, interfaceC75643dO, C01925.error_page_illustrations_fds_failedloadingstate_interneterror);
                Context context6 = FbInjector.A02;
                C24750yX.A0C(context6);
                Resources resources3 = context6.getResources();
                C24750yX.A0C(resources3);
                AbstractC57862iU.A00(resources3, interfaceC75643dO, C01925.error_page_illustrations_fds_failedloadingstate_404error);
                Context context7 = FbInjector.A02;
                C24750yX.A0C(context7);
                Resources resources4 = context7.getResources();
                C24750yX.A0C(resources4);
                AbstractC57862iU.A00(resources4, interfaceC75643dO, C01925.error_page_illustrations_fds_failedloadingstate_permissionserror);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 58:
                final VpvWaterfallLogger vpvWaterfallLogger = (VpvWaterfallLogger) C272118f.A01(101338);
                synchronized (vpvWaterfallLogger) {
                    synchronized (vpvWaterfallLogger) {
                        if (vpvWaterfallLogger.A00) {
                            C1BN.A09();
                            ((C4C8) C273418w.A0D(vpvWaterfallLogger.A04)).Chn(new Runnable() { // from class: X.3WF
                                public static final String __redex_internal_original_name = "VpvWaterfallLogger$sendWaterfallToMarauder$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strA0T;
                                    VpvWaterfallLogger vpvWaterfallLogger2 = vpvWaterfallLogger;
                                    try {
                                        strA0T = ((C47P) C273418w.A0D(vpvWaterfallLogger2.A02)).A0T(Collections.synchronizedList(vpvWaterfallLogger2.A06));
                                    } catch (AbstractC79203mA e2) {
                                        C0NH c0nhA06 = C273418w.A06(vpvWaterfallLogger2.A01);
                                        C09E c09eA01 = C09D.A01("JSON exception in VpvWaterfall aggregation", "");
                                        c09eA01.A04 = e2;
                                        c0nhA06.DBH(new C09D(c09eA01));
                                        strA0T = null;
                                    }
                                    C2R7 c2r7 = new C2R7("viewport_waterfall");
                                    c2r7.A0E("par", strA0T);
                                    c2r7.A0E("pigeon_reserved_keyword_module", "native_newsfeed");
                                    boolean zA1X = C18N.A1X(vpvWaterfallLogger2.A05, 2342153921162708701L);
                                    C35291fi c35291fi = (C35291fi) C273418w.A0D(vpvWaterfallLogger2.A03);
                                    if (C66222zC.A00 == null) {
                                        synchronized (C66222zC.class) {
                                            if (C66222zC.A00 == null) {
                                                C66222zC.A00 = new C66222zC(c35291fi);
                                            }
                                        }
                                    }
                                    C66222zC c66222zC = C66222zC.A00;
                                    if (zA1X) {
                                        c66222zC.A00.Bgj(c2r7);
                                    } else {
                                        c66222zC.A02(c2r7);
                                    }
                                }
                            });
                            Collections.synchronizedList(vpvWaterfallLogger.A06).clear();
                        }
                    }
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 59:
                backgroundAudioStateManager = (BackgroundAudioStateManager) C272118f.A01(115081);
                synchronized (backgroundAudioStateManager) {
                    ((InterfaceC44587Kz7) backgroundAudioStateManager.A00.A00.get()).Ccw();
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 60:
                backgroundAudioStateManager = (BackgroundAudioStateManager) C272118f.A01(115081);
                synchronized (backgroundAudioStateManager) {
                    ((InterfaceC44587Kz7) C273418w.A0D(backgroundAudioStateManager.A00)).Cd4();
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 61:
                ((FeedbackReactionsCleaner) AbstractC272018e.A05(180544)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 62:
                ((FeedbackReactionsDownloader) C272118f.A01(180545)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                MessengerFixieOps messengerFixieOps = (MessengerFixieOps) C272118f.A01(67318);
                if (((C19Z) AbstractC272018e.A05(67317)).A03()) {
                    ((AbstractC23580vO) messengerFixieOps.A01.get()).A03(C0RG.A0C);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 64:
                FxFbAppBackgroundedNativeAuthLoggingUtil fxFbAppBackgroundedNativeAuthLoggingUtil = (FxFbAppBackgroundedNativeAuthLoggingUtil) C272118f.A01(101221);
                C273418w c273418wA002 = C273518x.A00(66011);
                C273418w c273418wA01 = C273318u.A01(fxFbAppBackgroundedNativeAuthLoggingUtil.A00, 101214);
                C273418w c273418wA003 = C273318u.A00(16425);
                ((C19p) C272118f.A01(66011)).A02();
                C4C8 c4c8 = (C4C8) c273418wA003.A00.get();
                HDX hdx = new HDX(fxFbAppBackgroundedNativeAuthLoggingUtil, c273418wA01, c273418wA002);
                C273418w c273418wA004 = C273518x.A00(131091);
                int iOrdinal3 = ((C02P) fxFbAppBackgroundedNativeAuthLoggingUtil.A01.A00.get()).ordinal();
                if (iOrdinal3 == 1) {
                    interfaceC90164IoA0L = AbstractC93744aC.A0L(c273418wA004);
                    j2 = 36600740634695203L;
                } else {
                    if (iOrdinal3 != 0) {
                        jA0B = 0;
                        c4c8.Cht(hdx, jA0B * 1000);
                        ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                        return;
                    }
                    interfaceC90164IoA0L = AbstractC93744aC.A0L(c273418wA004);
                    j2 = 36600740634564130L;
                }
                jA0B = C18N.A0B(interfaceC90164IoA0L, j2);
                c4c8.Cht(hdx, jA0B * 1000);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 65:
                FxFbAppStartNativeAuthLoggingUtil fxFbAppStartNativeAuthLoggingUtil = (FxFbAppStartNativeAuthLoggingUtil) AbstractC272018e.A05(101222);
                C19p c19p = (C19p) C272118f.A01(66011);
                Context context8 = fxFbAppStartNativeAuthLoggingUtil.A00;
                ((GRZ) C273318u.A05(context8, 101214)).A04(c19p.A02(), context8);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 66:
                AbstractC272018e.A05(101223);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321245638444443L)) {
                    C100264mA c100264mA = (C100264mA) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 82129);
                    ArrayList arrayList = new ArrayList();
                    for (String str7 : AbstractC16250gj.A1H("FB_LOG_OUT", "FB_IG_FEED_CROSS_POSTING_AFTER_POST_CHAINING_UPSELL", "FB_IG_STORY_CROSS_POSTING_AFTER_SHARE_CHAINING_UPSELL", "FB_PROFILE_PHOTO_CHANGE")) {
                        if (c100264mA.A02(str7) && !C273418w.A0B(c100264mA.A02).Ac7(C100264mA.A00(c100264mA, str7), false)) {
                            arrayList.add(str7);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        A0S(c100264mA, arrayList);
                        return;
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 67:
                AbstractC272018e.A05(101224);
                FYS fys = (FYS) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 101220);
                ((GRZ) fys.A03.A00.get()).A08 = C0RG.A0Y;
                GRZ.A02(fys.A00, fys.A01, fys.A02, (GRZ) fys.A03.A00.get());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 68:
                FXFBAccessLibrarySSOAndRegFlagAppJob fXFBAccessLibrarySSOAndRegFlagAppJob = (FXFBAccessLibrarySSOAndRegFlagAppJob) C272118f.A01(83307);
                FbUserSession fbUserSessionA028 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164933455661492L)) {
                    fXFBAccessLibrarySSOAndRegFlagAppJob.A01(fbUserSessionA028, null, false);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 69:
                FXFBWaffleHoldoutGatingAppJob fXFBWaffleHoldoutGatingAppJob = (FXFBWaffleHoldoutGatingAppJob) C272118f.A01(83308);
                C24750yX.A0G(((C19p) C272118f.A01(66011)).A02(), 0);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324389553198614L)) {
                    A0U(fXFBWaffleHoldoutGatingAppJob);
                    return;
                } else {
                    A0T(fXFBWaffleHoldoutGatingAppJob);
                    return;
                }
            case 70:
                GatekeeperUsageReporterAppJob gatekeeperUsageReporterAppJob = (GatekeeperUsageReporterAppJob) AbstractC272018e.A05(68655);
                ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340366100992816L)) {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = ((C19T) C273418w.A0D(gatekeeperUsageReporterAppJob.A00)).A00;
                    List listA0m = AbstractC12100Xa.A0m(copyOnWriteArrayList2);
                    copyOnWriteArrayList2.clear();
                    Iterator it2 = listA0m.iterator();
                    while (it2.hasNext()) {
                        AbstractC93754aD.A1H((C0NX) C273418w.A0D(gatekeeperUsageReporterAppJob.A01), "usedTooEarly", (Throwable) it2.next(), 817898550);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 71:
                SemColdStartLogger semColdStartLogger = (SemColdStartLogger) AbstractC272018e.A05(131508);
                ((C19p) C272118f.A01(66011)).A02();
                ((C105064wO) semColdStartLogger.A02.A00.get()).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 72:
                CacheEmergencyDeleter cacheEmergencyDeleter = (CacheEmergencyDeleter) AbstractC272018e.A05(32964);
                int iA00 = C1Vd.A00(AbstractC100294mE.A00, cacheEmergencyDeleter.A02, 0);
                FbSharedPreferences fbSharedPreferences = cacheEmergencyDeleter.A03;
                C28051Cd c28051Cd = CacheEmergencyDeleter.A04;
                if (iA00 > fbSharedPreferences.Atr(c28051Cd, 0)) {
                    cacheEmergencyDeleter.A01.A0F();
                    cacheEmergencyDeleter.A00.DBH(C09D.A00("ImagePipelineModule", "cache_deletion"));
                }
                c48cEdit = fbSharedPreferences.edit();
                c48cEdit.Ck8(c28051Cd, iA00);
                c48cEdit.commit();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 73:
                AbstractC272018e.A05(68658);
                Set set = C1BR.A00;
                C24750yX.A0D(set);
                Set setA0x = AbstractC12100Xa.A0x(set);
                set.clear();
                if (!setA0x.isEmpty()) {
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                    Iterator it3 = setA0x.iterator();
                    while (it3.hasNext()) {
                        quickPerformanceLogger.markEvent(452669548, String.valueOf(it3.next()), 5);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 74:
                ((InspirationSproutSurfaceDiskStorage) C272118f.A01(99492)).A06();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 75:
                InspirationSproutSurfaceDiskStorage inspirationSproutSurfaceDiskStorage = (InspirationSproutSurfaceDiskStorage) C272118f.A01(99492);
                ((C5GY) C272118f.A01(99357)).A00((HMT) inspirationSproutSurfaceDiskStorage.A07.getValue());
                AbstractC35491g3.A01((InterfaceC90234Iy) inspirationSproutSurfaceDiskStorage.A05.A00.get());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 76:
                MessengerInspirationAppJob messengerInspirationAppJob = (MessengerInspirationAppJob) AbstractC272018e.A05(98754);
                FbUserSession fbUserSessionA029 = ((C19p) C272118f.A01(66011)).A02();
                if (!((MZQ) messengerInspirationAppJob.A01.A00.get()).A02(fbUserSessionA029, 1000L)) {
                    C02A.A03.A00().A03(new C49837O0p(fbUserSessionA029, messengerInspirationAppJob), AbstractC93734aB.A1F(16422));
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 77:
                C272118f.A01(131785);
                ((C19p) C272118f.A01(66011)).A02();
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314781714490172L);
                C2pS c2pS = new C2pS((C60842pM) C272118f.A01(16880), EnumC60882pR.A08);
                c2pS.A01("fb4a_stories_homebase");
                c2pS.A01("fb4a_stories_editor");
                if (zAc4) {
                    c2pS.A01("fb4a_stories_camera_launcher");
                }
                c2pS.A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 78:
                final ForegroundLocationFrameworkController foregroundLocationFrameworkController = (ForegroundLocationFrameworkController) C272118f.A01(147538);
                if (((C61442qW) foregroundLocationFrameworkController.A0F.A00.get()).A02()) {
                    final FbUserSession fbUserSessionA0210 = C1BN.A02();
                    handlerA0I = AbstractC93754aD.A0I(foregroundLocationFrameworkController.A0K);
                    runnableC114205Xp = new Runnable() { // from class: X.4Xn
                        public static final String __redex_internal_original_name = "ForegroundLocationFrameworkController$onUserEnteredApp$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            ForegroundLocationFrameworkController foregroundLocationFrameworkController2 = foregroundLocationFrameworkController;
                            FbUserSession fbUserSession4 = fbUserSessionA0210;
                            Context contextA0D = C18N.A0D();
                            synchronized (foregroundLocationFrameworkController2) {
                                if (!foregroundLocationFrameworkController2.A05) {
                                    foregroundLocationFrameworkController2.A05 = true;
                                    foregroundLocationFrameworkController2.A04 = false;
                                    C273418w.A0G(foregroundLocationFrameworkController2.A0M);
                                    foregroundLocationFrameworkController2.A03 = String.valueOf(AbstractC09130Jc.A00());
                                    C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(foregroundLocationFrameworkController2.A07);
                                    long jA003 = ForegroundLocationFrameworkController.A00(foregroundLocationFrameworkController2);
                                    C24750yX.A0G(fbUserSession4, 0);
                                    try {
                                        C54046Qn1.A04(c54046Qn1, false);
                                        C54046Qn1.A02(c54046Qn1, false);
                                        C54046Qn1.A03(c54046Qn1, false);
                                        C54046Qn1.A05(c54046Qn1, false);
                                        c54046Qn1.A09 = c54046Qn1.A0B.now();
                                        c54046Qn1.A00 = 0;
                                        c54046Qn1.A01 = 0;
                                        c54046Qn1.A02 = 0;
                                        c54046Qn1.A03 = 0;
                                        c54046Qn1.A04 = 0;
                                        c54046Qn1.A05 = 0;
                                        c54046Qn1.A06 = 0;
                                        AbstractC62122ri abstractC62122riA00 = C54046Qn1.A00(c54046Qn1, "fgl_app_foreground");
                                        if (abstractC62122riA00 != null) {
                                            abstractC62122riA00.A08("next_request_delay_ms", jA003);
                                            abstractC62122riA00.A03();
                                        }
                                    } catch (IllegalStateException unused3) {
                                    }
                                    ForegroundLocationFrameworkController.A04(contextA0D, fbUserSession4, foregroundLocationFrameworkController2, ForegroundLocationFrameworkController.A00(foregroundLocationFrameworkController2));
                                    ((AnonymousClass451) C273418w.A0D(foregroundLocationFrameworkController2.A0J)).execute(new RQX(fbUserSession4, foregroundLocationFrameworkController2));
                                    if (foregroundLocationFrameworkController2.A01 == null) {
                                        C1Dq c1Dq5 = new C1Dq((C4DX) ((C49Y) C273418w.A0D(foregroundLocationFrameworkController2.A0H)));
                                        c1Dq5.A04((Handler) C273418w.A0D(foregroundLocationFrameworkController2.A0K));
                                        c1Dq5.A05(new AbstractC35704GzX(fbUserSession4, foregroundLocationFrameworkController2) { // from class: X.4QT
                                            public final /* synthetic */ FbUserSession A00;
                                            public final /* synthetic */ ForegroundLocationFrameworkController A01;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(foregroundLocationFrameworkController2);
                                                this.A01 = foregroundLocationFrameworkController2;
                                            }

                                            @Override // p000X.AbstractC35704GzX
                                            public void A00(Context context9, Intent intent) {
                                                ForegroundLocationFrameworkController foregroundLocationFrameworkController3 = this.A01;
                                                FbUserSession fbUserSession5 = this.A00;
                                                synchronized (foregroundLocationFrameworkController3) {
                                                    if (ForegroundLocationFrameworkController.A07(foregroundLocationFrameworkController3)) {
                                                        C273418w.A0G(foregroundLocationFrameworkController3.A0F);
                                                        C1BN.A09();
                                                        if (!C18N.A1X(C1CO.A08(), 36310671431894161L)) {
                                                            ForegroundLocationFrameworkController.A03(context9, fbUserSession5, foregroundLocationFrameworkController3);
                                                        }
                                                    } else {
                                                        ForegroundLocationFrameworkController.A05(foregroundLocationFrameworkController3);
                                                        ((C54376R3b) C273418w.A0D(foregroundLocationFrameworkController3.A0L)).A00();
                                                    }
                                                }
                                            }
                                        }, FbLocationStatusMonitor.A09);
                                        c1Dq5.A05(new C42664KGi(foregroundLocationFrameworkController2, fbUserSession4, 2), C41563Jjf.A04);
                                        C28301Dr c28301DrA022 = c1Dq5.A02();
                                        foregroundLocationFrameworkController2.A01 = c28301DrA022;
                                        c28301DrA022.Cm1();
                                    }
                                    C1Dq c1Dq6 = new C1Dq((C4DX) ((C49Y) C273418w.A0D(foregroundLocationFrameworkController2.A0G)));
                                    c1Dq6.A05(new AbstractC35704GzX(fbUserSession4, foregroundLocationFrameworkController2) { // from class: X.4QS
                                        public final /* synthetic */ FbUserSession A00;
                                        public final /* synthetic */ ForegroundLocationFrameworkController A01;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(foregroundLocationFrameworkController2);
                                            this.A01 = foregroundLocationFrameworkController2;
                                        }

                                        @Override // p000X.AbstractC35704GzX
                                        public void A00(Context context9, Intent intent) {
                                            int intExtra = intent.getIntExtra("previous_wifi_state", -1);
                                            int intExtra2 = intent.getIntExtra("wifi_state", -1);
                                            if (intExtra2 != 3 || intExtra == -1 || intExtra2 == intExtra) {
                                                return;
                                            }
                                            ForegroundLocationFrameworkController foregroundLocationFrameworkController3 = this.A01;
                                            FbUserSession fbUserSession5 = this.A00;
                                            synchronized (foregroundLocationFrameworkController3) {
                                                ForegroundLocationFrameworkController.A03(context9, fbUserSession5, foregroundLocationFrameworkController3);
                                            }
                                        }
                                    }, AbstractC93724aA.A00(27));
                                    C28301Dr c28301DrA023 = c1Dq6.A02();
                                    foregroundLocationFrameworkController2.A02 = c28301DrA023;
                                    c28301DrA023.Cm1();
                                }
                            }
                        }
                    };
                    handlerA0I.post(runnableC114205Xp);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 79:
                final ForegroundLocationFrameworkController foregroundLocationFrameworkController2 = (ForegroundLocationFrameworkController) C272118f.A01(147538);
                if (!AbstractC83983vH.A00() && ((C61442qW) C273418w.A0D(foregroundLocationFrameworkController2.A0F)).A02()) {
                    final FbUserSession fbUserSessionA0K3 = C18P.A0K();
                    handlerA0I = AbstractC93754aD.A0I(foregroundLocationFrameworkController2.A0K);
                    runnableC114205Xp = new Runnable() { // from class: X.4Xo
                        public static final String __redex_internal_original_name = "ForegroundLocationFrameworkController$onUserLeftApp$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            ForegroundLocationFrameworkController.A06(foregroundLocationFrameworkController2);
                        }
                    };
                    handlerA0I.post(runnableC114205Xp);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 80:
                ((MultiStepResumeJob) C272118f.A01(196946)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 81:
                ((C85323yF) ((FetchSOAPAccountsAppJob) AbstractC272018e.A05(101096)).A00.A00.get()).A00(((C19p) C272118f.A01(66011)).A02(), C0RG.A00);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 82:
                AccountSwitchAppJob accountSwitchAppJob = (AccountSwitchAppJob) AbstractC272018e.A05(98817);
                C273418w c273418wA005 = C27791Ba.A00((Context) AbstractC272018e.A09(accountSwitchAppJob.A00.A00.A00, 66026), 67024);
                InterfaceC056402f interfaceC056402fA00 = ((C056302e) accountSwitchAppJob.A03.A00.get()).A00("recent_log_timestamp");
                long j7 = interfaceC056402fA00.getLong("recent_log_timestamp", 0L);
                Iterator it4 = ((C85423yP) accountSwitchAppJob.A04.A00.get()).AX6().iterator();
                C24750yX.A0C(it4);
                while (true) {
                    if (it4.hasNext()) {
                        String str8 = ((MessengerAccountInfo) C18N.A0o(it4)).A0A;
                        if (str8 != null) {
                            if (C273418w.A00(accountSwitchAppJob.A01) - j7 > TimeUnit.HOURS.toMillis(6L)) {
                                boolean zA1S = AnonymousClass001.A1S(((C37981kX) C273418w.A0D(accountSwitchAppJob.A02)).A01(str8));
                                C18P.A0v();
                                C207529t5 c207529t5 = (C207529t5) C273418w.A0D(c273418wA005);
                                Set set2 = c207529t5.A01;
                                if (!set2.contains(str8)) {
                                    set2.add(str8);
                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c207529t5.A00), C18M.A00(1274));
                                    if (c62112rgA0A.isSampled()) {
                                        c62112rgA0A.A7f("subevent_name", "msgr_sso_account_shown_with_password_saved");
                                        try {
                                            j = Long.parseLong(str8);
                                        } catch (NumberFormatException e2) {
                                            AbstractC19000nL.A04("FacebookBlueAppSsoLogger", AbstractC10760Rg.A0Z("Failed to parse ID: ", str8), e2);
                                            j = 0;
                                        }
                                        c62112rgA0A.A6X("msgr_sso_uid", Long.valueOf(j));
                                        c62112rgA0A.A5N("password_saved", Boolean.valueOf(zA1S));
                                        c62112rgA0A.Beo();
                                    }
                                }
                            }
                        }
                    } else {
                        C06F c06fAQD = interfaceC056402fA00.AQD();
                        c06fAQD.A09("recent_log_timestamp", ((InterfaceC17960lN) accountSwitchAppJob.A01.A00.get()).now());
                        c06fAQD.A0D();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 83:
                SwitchAccountUnseenFetchJob switchAccountUnseenFetchJob = (SwitchAccountUnseenFetchJob) AbstractC272018e.A05(98818);
                FbUserSession fbUserSessionA0211 = ((C19p) C272118f.A01(66011)).A02();
                C34663GdH c34663GdH = (C34663GdH) switchAccountUnseenFetchJob.A00.A00.get();
                C24750yX.A0G(fbUserSessionA0211, 0);
                C0M4 c0m43 = c34663GdH.A02.A00;
                ((C34368GKe) c0m43.get()).A01("mswitchaccounts_unseen_fetch");
                C47g c47gA00 = c34663GdH.A00(fbUserSessionA0211);
                try {
                    ((C34368GKe) c0m43.get()).A01("mswitchaccounts_unseen_fetch_success");
                    C1FZ.A00(c47gA00);
                } catch (ExecutionException unused3) {
                    ((C34368GKe) c0m43.get()).A01("mswitchaccounts_unseen_fetch_failure");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 84:
                AccountAwareDrawerGatingSharedPrefsWriter.A00(((C19p) C272118f.A01(66011)).A02(), (AccountAwareDrawerGatingSharedPrefsWriter) C272118f.A01(68661));
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 85:
                CleanDisappearingMessagePrefKeyAppJob cleanDisappearingMessagePrefKeyAppJob = (CleanDisappearingMessagePrefKeyAppJob) C272118f.A01(148170);
                c48cEdit = ((FbSharedPreferences) cleanDisappearingMessagePrefKeyAppJob.A00.A00.get()).edit();
                c48cEdit.Cph(C28061Ce.A01.A03(AbstractC113395Tp.A05, ((FbUserSessionImpl) ((C19p) cleanDisappearingMessagePrefKeyAppJob.A01.A00.get()).A02()).A00));
                c48cEdit.commit();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 86:
                AbstractC47179Mdl.A00(C44L.A00(((M4APsiIndexingScheduler) C272118f.A01(148162)).A00), ((C19p) C272118f.A01(66011)).A02());
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 87:
                AnonymousClass033 anonymousClass033 = ((MessagingInteractionStateManager) AbstractC272018e.A05(66914)).A00;
                synchronized (anonymousClass033) {
                    anonymousClass033.A08();
                    obj = anonymousClass033;
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 88:
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
                if (EndToEnd.A05()) {
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStart(164041751);
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerEnd(164041751, (short) 2);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 89:
                MessagingStateChangePerformanceLogger.A04((MessagingStateChangePerformanceLogger) C272118f.A01(67796), "on_app_init");
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                final MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) C272118f.A01(67796);
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerEnd(5512674, (short) 4);
                MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger).markerEnd(5520009, (short) 4);
                if (!messagingStateChangePerformanceLogger.A0W) {
                    messagingStateChangePerformanceLogger.A0V = false;
                }
                ScheduledFuture scheduledFuture = messagingStateChangePerformanceLogger.A0S;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                messagingStateChangePerformanceLogger.A0S = null;
                if (C24750yX.areEqual(messagingStateChangePerformanceLogger.A0R, "Cold Start")) {
                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "on_app_foregrounded");
                    messagingStateChangePerformanceLogger.A0R = "Warm Start";
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                } else {
                    final FbUserSession fbUserSessionA0K4 = C18P.A0K();
                    c1ciA07 = C273418w.A07(messagingStateChangePerformanceLogger.A0B);
                    runnableC36100HEq = new Runnable() { // from class: X.3Xr
                        public static final String __redex_internal_original_name = "MessagingStateChangePerformanceLogger$onEnterForeground$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger2 = messagingStateChangePerformanceLogger;
                            if (((C1GO) C273418w.A0D(messagingStateChangePerformanceLogger2.A0C)).A0I()) {
                                return;
                            }
                            FbUserSession fbUserSession4 = fbUserSessionA0K4;
                            String str9 = messagingStateChangePerformanceLogger2.A0R;
                            if (C2UG.A00()) {
                                C157757aZ c157757aZ = C157757aZ.A01;
                                synchronized (c157757aZ) {
                                    c157757aZ.A00 = AnonymousClass001.A0w();
                                }
                            }
                            MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerStart(5509469);
                            MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(5509469, TraceFieldType.SessionType, str9);
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA01 = MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2);
                            long j8 = messagingStateChangePerformanceLogger2.A05;
                            lightweightQuickPerformanceLoggerA01.markerAnnotate(5509469, "event_duration", j8);
                            MessagingStateChangePerformanceLogger.A03(messagingStateChangePerformanceLogger2, 5509469);
                            MessagingStateChangePerformanceLogger.A01(messagingStateChangePerformanceLogger2).markerAnnotate(5509469, "push_during_background", messagingStateChangePerformanceLogger2.A02);
                            messagingStateChangePerformanceLogger2.A0T = MessagingStateChangePerformanceLogger.A02(fbUserSession4, messagingStateChangePerformanceLogger2, 5509469, j8, (short) 2);
                        }
                    };
                    c1ciA07.A06(runnableC36100HEq);
                    ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                    return;
                }
            case 91:
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger2 = (MessagingStateChangePerformanceLogger) C272118f.A01(67796);
                if (C2UG.A00()) {
                    A0Z(messagingStateChangePerformanceLogger2);
                    return;
                } else {
                    A0a(messagingStateChangePerformanceLogger2);
                    return;
                }
            case 92:
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) C272118f.A01(67118);
                if (messagingConnectionBlackoutLogger.A0K) {
                    A0b(messagingConnectionBlackoutLogger);
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 93:
                MessagingConnectionTimelineLogger messagingConnectionTimelineLogger = (MessagingConnectionTimelineLogger) C272118f.A01(67798);
                if (messagingConnectionTimelineLogger.A0C) {
                    ((NetworkInfoProxy) C272118f.A01(68207)).start(messagingConnectionTimelineLogger.A0A);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 94:
                if (((MessagingConnectionTimelineLogger) C272118f.A01(67798)).A0C) {
                    ((NetworkInfoProxy) C272118f.A01(68207)).stop();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 95:
                AbstractC272018e.A05(67825);
                list = null;
                i2 = 10000004;
                TraceLogger.broadcastEvent(i2, 0, list);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 96:
                AbstractC272018e.A05(67825);
                list = null;
                i2 = 10000003;
                TraceLogger.broadcastEvent(i2, 0, list);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 97:
                AbstractC272018e.A05(68674);
                AbstractC070609f.A00.add(C114625a6.A00);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 98:
                ArchivedFolderStartupSubscriber archivedFolderStartupSubscriber = (ArchivedFolderStartupSubscriber) C272118f.A01(131348);
                ((C27971Bt) archivedFolderStartupSubscriber.A01.A00.get()).A00(((C19p) C272118f.A01(66011)).A02(), CallerContext.A09(ArchivedFolderStartupSubscriber.class, "fg_archived_prefetch"), (BlueServiceOperationFactory) archivedFolderStartupSubscriber.A00.A00.get(), EnumC28011By.A09);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 99:
                ConnectionStatusAppJob.A00((ConnectionStatusAppJob) C272118f.A01(67748), false);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 100:
                ConnectionStatusAppJob.A00((ConnectionStatusAppJob) C272118f.A01(67748), true);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 101:
                Context context9 = ((BaselineProfileAppJob) C272118f.A01(68669)).A00;
                InterfaceC880948m interfaceC880948m = AbstractC114635a8.A00;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                AbstractC114635a8.A00 = AbstractC42681u7.A02(null, null, new C8q5(context9, null, 3), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 102:
                ((BubblesSettingsManager) C272118f.A01(98885)).A01();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 103:
                AbstractC272018e.A05(98460);
                C100454mZ c100454mZ = (C100454mZ) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 98459);
                C1Dq c1Dq5 = new C1Dq((C4DX) c100454mZ.A01);
                c1Dq5.A05(new C30201ECu(c100454mZ, 1), "com.facebook.common.appstate.AppStateManager.USER_LEFT_APP");
                c28301DrA02 = c1Dq5.A02();
                c100454mZ.A00 = c28301DrA02;
                C24750yX.A0F(c28301DrA02);
                c28301DrA02.Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                C272118f.A01(132480);
                FbUserSession fbUserSessionA0212 = ((C19p) C272118f.A01(66011)).A02();
                Context contextA004 = FbInjector.A00();
                C24750yX.A0C(contextA004);
                C48707NLu c48707NLu = (C48707NLu) AbstractC29061Hl.A06(fbUserSessionA0212, 132479);
                c48707NLu.A05(contextA004, CLQ.A09);
                c48707NLu.A05(contextA004, CLQ.A04);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 105:
                BiiMActorIdFetchJob biiMActorIdFetchJob = (BiiMActorIdFetchJob) AbstractC272018e.A05(67122);
                FbUserSession fbUserSessionA0213 = ((C19p) C272118f.A01(66011)).A02();
                InterfaceC76673fl interfaceC76673fl = biiMActorIdFetchJob.A00.A00.A00;
                if (((C100464mb) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA0213, 67837)).A00() == null) {
                    boolean z2 = C1CL.A00(fbUserSessionA0213).mIsPageContext;
                    if (Boolean.valueOf(z2) == null || z2) {
                        FYe fYe = (FYe) AbstractC272018e.A09(interfaceC76673fl, 99500);
                        G04 g04 = new G04(fbUserSessionA0213, C18N.A0L());
                        String str9 = ((FbUserSessionImpl) fbUserSessionA0213).A00;
                        C34873Ggo c34873Ggo = new C34873Ggo();
                        c34873Ggo.A01.A06("page_id", str9);
                        c1ciA07 = (C1CI) C272118f.A01(16424);
                        runnableC36100HEq = new RunnableC36100HEq(fbUserSessionA0213, g04, fYe, c34873Ggo, str9);
                        c1ciA07.A06(runnableC36100HEq);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 106:
                CaptivePortalNotificationManager captivePortalNotificationManager = (CaptivePortalNotificationManager) C272118f.A01(99684);
                FbUserSession fbUserSessionA0214 = ((C19p) C272118f.A01(66011)).A02();
                C1Dq c1Dq6 = new C1Dq((C4DX) ((C49Y) captivePortalNotificationManager.A03.A00.get()));
                c1Dq6.A05(new C30203ECw(fbUserSessionA0214, captivePortalNotificationManager, 3), "com.facebook.common.netchecker.ACTION_NETCHECK_STATE_CHANGED");
                c1Dq6.A02().Cm1();
                CaptivePortalNotificationManager.A00(fbUserSessionA0214, captivePortalNotificationManager);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 107:
                GroupMCSubscriptionJob groupMCSubscriptionJob = (GroupMCSubscriptionJob) AbstractC272018e.A05(67358);
                FbUserSession fbUserSessionA0215 = ((C19p) C272118f.A01(66011)).A02();
                if (!((FbUserSessionImpl) fbUserSessionA0215).A04) {
                    groupMCSubscriptionJob.A00.A00.get();
                    if (!BackgroundStartupDetector.Companion.A07()) {
                        ((C2X2) C1C7.A05(fbUserSessionA0215, 67357)).A01();
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                AbstractC272018e.A05(67358);
                FbUserSession fbUserSessionA0216 = ((C19p) C272118f.A01(66011)).A02();
                if (!((FbUserSessionImpl) fbUserSessionA0216).A04) {
                    ((C2X2) C1C7.A05(fbUserSessionA0216, 67357)).A02();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 109:
                ContactsServiceListener contactsServiceListener = (ContactsServiceListener) AbstractC272018e.A05(81993);
                C1Dq c1Dq7 = new C1Dq((C4DX) contactsServiceListener.A03);
                c1Dq7.A05(new C30201ECu(contactsServiceListener, 3), "com.facebook.contacts.CONTACT_BULK_DELETE");
                InterfaceC09450Kv interfaceC09450Kv = contactsServiceListener.A05;
                c1Dq7.A05(interfaceC09450Kv, "com.facebook.contacts.ACTION_CONTACT_ADDED");
                c1Dq7.A05(interfaceC09450Kv, "com.facebook.contacts.ACTION_CONTACT_DELETED");
                c28301DrA02 = c1Dq7.A02();
                contactsServiceListener.A01 = c28301DrA02;
                c28301DrA02.Cm1();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 110:
                ContactObserversRegistrationHandler contactObserversRegistrationHandler = (ContactObserversRegistrationHandler) AbstractC272018e.A05(68687);
                if (contactObserversRegistrationHandler.A00 != C02P.A0D) {
                    C105124wY c105124wY = (C105124wY) contactObserversRegistrationHandler.A01.A00.get();
                    Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA005);
                    if (contextA005.getApplicationInfo().targetSdkVersion < 26 || contextA005.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
                        ((ContentResolver) C273418w.A0D(c105124wY.A04)).registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, c105124wY.A01);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 111:
                ContactObserversRegistrationHandler contactObserversRegistrationHandler2 = (ContactObserversRegistrationHandler) AbstractC272018e.A05(68687);
                if (contactObserversRegistrationHandler2.A00 != C02P.A0D) {
                    C105124wY c105124wY2 = (C105124wY) C273418w.A0D(contactObserversRegistrationHandler2.A01);
                    c105124wY2.A02.removeCallbacks(c105124wY2.A06);
                    ((ContentResolver) C273418w.A0D(c105124wY2.A04)).unregisterContentObserver(c105124wY2.A01);
                    c105124wY2.A00 = 0L;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 112:
                FeatureFetchScheduler featureFetchScheduler = (FeatureFetchScheduler) C272118f.A01(99474);
                FbUserSession fbUserSession4 = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) featureFetchScheduler.A03.A00.get());
                C0M4 c0m44 = featureFetchScheduler.A02.A00;
                if (((MobileConfigUnsafeContext) C104234uA.A00((C104234uA) c0m44.get())).Ac4(72341444131560347L)) {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA06;
                    if (fbUserSessionImpl.A04) {
                        strA0Z = "Not scheduling odml_feature_fetch_task, user is logged out";
                    } else {
                        c101914pPA00 = C44L.A00(featureFetchScheduler.A00);
                        str = "odml_feature_fetch_task";
                        List list2 = (List) c101914pPA00.A04("odml_feature_fetch_task").get();
                        C24750yX.A0F(list2);
                        if (list2.isEmpty() || ((C123915sQ) list2.get(0)).A09 != EnumC101844pI.ENQUEUED) {
                            C101784pC c101784pC = new C101784pC();
                            num = C0RG.A01;
                            c101784pC.A02(num);
                            C101884pM c101884pMA00 = c101784pC.A00();
                            C101864pK c101864pK = new C101864pK();
                            int i10 = ((C104234uA) c0m44.get()).A03;
                            String strA002 = ECE.A00(66);
                            Integer numValueOf = Integer.valueOf(i10);
                            Map map = c101864pK.A00;
                            map.put(strA002, numValueOf);
                            String str10 = fbUserSessionImpl.A00;
                            map.put("viewer_id", str10);
                            C101854pJ c101854pJA00 = c101864pK.A00();
                            long j8 = ((C104234uA) c0m44.get()).A07;
                            C101894pN c101894pN = new C101894pN(FeatureFetchWorker.class);
                            c101894pN.A01(j8, TimeUnit.DAYS);
                            C101824pG c101824pG = c101894pN.A00;
                            c101824pG.A0B = c101884pMA00;
                            c101824pG.A0C = c101854pJA00;
                            c118465hl = (C118465hl) c101894pN.A00();
                            C5XT c5xt2 = (C5XT) C273418w.A0D(featureFetchScheduler.A01);
                            String strA0i = C18P.A0i();
                            C28061Ce c28061CeA0N = AbstractC93744aC.A0N(C28061Ce.A01, AbstractC122935qb.A00, "feature_fetch_batch_id", str10);
                            C48c c48cA0A = C273418w.A0A(c5xt2.A01);
                            c48cA0A.CkF(c28061CeA0N, strA0i);
                            c48cA0A.commit();
                            C5XT.A00(C5XU.FEATURE_BANK_SYNC_SCHEDULED, c5xt2, null, null, null, null);
                            c101914pPA00.A02(c118465hl, num, str);
                        } else {
                            strA0Z = AbstractC10760Rg.A0Z("odml_feature_fetch_task is already scheduled to run on ", DateFormat.getDateTimeInstance(3, 3, Locale.US).format(Long.valueOf(((C123915sQ) list2.get(0)).A04)));
                        }
                    }
                    c5xt = (C5XT) C273418w.A0D(featureFetchScheduler.A01);
                    C24750yX.A0G(strA0Z, 1);
                    c5xu = C5XU.FEATURE_BANK_SYNC_SCHEDULED;
                    C5XT.A01(c5xu, c5xt, strA0Z);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 113:
                ((OdmlBackgroundScheduler) C272118f.A01(99475)).A00();
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 114:
                OdmlRankingScheduler odmlRankingScheduler = (OdmlRankingScheduler) C272118f.A01(99476);
                FbUserSession fbUserSession5 = C19p.A07;
                FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) odmlRankingScheduler.A03.A00.get());
                C0M4 c0m45 = odmlRankingScheduler.A02.A00;
                if (((MobileConfigUnsafeContext) C104234uA.A00((C104234uA) c0m45.get())).Ac4(72341444132150174L)) {
                    FbUserSessionImpl fbUserSessionImpl2 = (FbUserSessionImpl) fbUserSessionA062;
                    if (fbUserSessionImpl2.A04) {
                        C5XT.A01(C5XU.CONTACT_RANKING_SCHEDULED, (C5XT) C273418w.A0D(odmlRankingScheduler.A01), "Not scheduling odml_contact_score_ranking_task, user is logged out");
                    }
                    c101914pPA00 = C44L.A00(odmlRankingScheduler.A00);
                    str = "odml_contact_score_ranking_task";
                    List list3 = (List) c101914pPA00.A04("odml_contact_score_ranking_task").get();
                    C24750yX.A0F(list3);
                    if (list3.isEmpty() || ((C123915sQ) list3.get(0)).A09 != EnumC101844pI.ENQUEUED) {
                        C101784pC c101784pC2 = new C101784pC();
                        num = C0RG.A01;
                        c101784pC2.A02(num);
                        C101884pM c101884pMA002 = c101784pC2.A00();
                        C101864pK c101864pK2 = new C101864pK();
                        Map map2 = c101864pK2.A00;
                        map2.put("score_type", "CONTACT_SEARCH_KEY_PRESS");
                        map2.put("user_id", fbUserSessionImpl2.A00);
                        C101854pJ c101854pJA002 = c101864pK2.A00();
                        long j9 = ((C104234uA) c0m45.get()).A0B;
                        C101894pN c101894pN2 = new C101894pN(OdmlRankingWorker.class);
                        c101894pN2.A01(j9, TimeUnit.DAYS);
                        C101824pG c101824pG2 = c101894pN2.A00;
                        c101824pG2.A0B = c101884pMA002;
                        c101824pG2.A0C = c101854pJA002;
                        c118465hl = (C118465hl) c101894pN2.A00();
                        ((C5XT) C273418w.A0D(odmlRankingScheduler.A01)).A02(fbUserSessionA062);
                        c101914pPA00.A02(c118465hl, num, str);
                    } else {
                        strA0Z = AbstractC10760Rg.A0Z("odml_contact_score_ranking_task is already scheduled to run on ", DateFormat.getDateTimeInstance(3, 3, Locale.US).format(Long.valueOf(((C123915sQ) list3.get(0)).A04)));
                        c5xt = (C5XT) C273418w.A0D(odmlRankingScheduler.A01);
                        C24750yX.A0G(strA0Z, 1);
                        c5xu = C5XU.CONTACT_RANKING_SCHEDULED;
                        C5XT.A01(c5xu, c5xt, strA0Z);
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 115:
                OdmlRerankerScheduler odmlRerankerScheduler = (OdmlRerankerScheduler) C272118f.A01(99477);
                FbUserSession fbUserSession6 = C19p.A07;
                FbUserSession fbUserSessionA063 = C1BN.A06((InterfaceC90234Iy) odmlRerankerScheduler.A02.A00.get());
                C0M4 c0m46 = odmlRerankerScheduler.A01.A00;
                if (((C104234uA) c0m46.get()).A0J) {
                    C101914pP c101914pPA002 = C44L.A00(odmlRerankerScheduler.A00);
                    List list4 = (List) c101914pPA002.A04("OdmlReranker").get();
                    C24750yX.A0F(list4);
                    if (list4.isEmpty() || ((C123915sQ) list4.get(0)).A09 != EnumC101844pI.ENQUEUED) {
                        C101864pK c101864pK3 = new C101864pK();
                        Map map3 = c101864pK3.A00;
                        map3.put("score_type", "CONTACT_SEARCH_KEY_PRESS");
                        map3.put("user_id", ((FbUserSessionImpl) fbUserSessionA063).A00);
                        C101854pJ c101854pJA003 = c101864pK3.A00();
                        long j10 = ((C104234uA) c0m46.get()).A09 / 3600000;
                        C101784pC c101784pC3 = new C101784pC();
                        if (((C104234uA) c0m46.get()).A0L) {
                            c101784pC3.A07 = true;
                        }
                        if (((C104234uA) c0m46.get()).A0K) {
                            c101784pC3.A05 = true;
                        }
                        C101894pN c101894pN3 = new C101894pN(OdmlRerankerWorker.class);
                        c101894pN3.A01(j10, TimeUnit.HOURS);
                        C101884pM c101884pMA003 = c101784pC3.A00();
                        C101824pG c101824pG3 = c101894pN3.A00;
                        c101824pG3.A0B = c101884pMA003;
                        c101824pG3.A0C = c101854pJA003;
                        c101914pPA002.A02((C118465hl) c101894pN3.A00(), C0RG.A01, "OdmlReranker");
                        list4 = (List) c101914pPA002.A04("OdmlReranker").get();
                        C24750yX.A0F(list4);
                        if (!list4.isEmpty() && ((C123915sQ) list4.get(0)).A09 == EnumC101844pI.ENQUEUED) {
                            DateFormat.getDateTimeInstance(3, 3, Locale.US).format(Long.valueOf(((C123915sQ) list4.get(0)).A04));
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 116:
                OdmlRerankerScheduler odmlRerankerScheduler2 = (OdmlRerankerScheduler) C272118f.A01(99477);
                C0M4 c0m47 = odmlRerankerScheduler2.A01.A00;
                if (((C104234uA) c0m47.get()).A0J && ((C104234uA) c0m47.get()).A0E) {
                    C44L.A00(odmlRerankerScheduler2.A00).A05("OdmlReranker");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 117:
                C272118f.A01(68689);
                FbUserSession fbUserSessionA0217 = ((C19p) C272118f.A01(66011)).A02();
                if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A07, 36324758920386430L)) {
                    C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(fbUserSessionA0217, 65700);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kC.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
                    int iA02 = AbstractC62092re.A02(c1070751eA07, "runTamTransportRescheduleSecretConversationLoggingTaskIfNeeded");
                    C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new EDH(c1070751eA07, c37781kC, iA02, 7), false), iA02);
                } else {
                    C18960nH.A0F("SecretConversationBackgroundLogger", "enableOptionE2EEThreadLogging is false");
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 118:
                C272118f.A01(67210);
                if (((C462121l) C272118f.A01(67915)).A01() == C21n.A06) {
                    A04();
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 119:
                DefaultEbStartupJob defaultEbStartupJob = (DefaultEbStartupJob) AbstractC272018e.A05(67211);
                InterfaceC90164Io interfaceC90164IoA06 = ((AnonymousClass223) defaultEbStartupJob.A06.A00.get()).A06();
                C1DO c1do = C1DO.A07;
                C24750yX.A0D(c1do);
                if (((MobileConfigUnsafeContext) interfaceC90164IoA06).AcD(c1do, 2342158735833180232L)) {
                    C100494mi c100494mi = (C100494mi) AbstractC29061Hl.A06(((C19p) defaultEbStartupJob.A04.A00.get()).A02(), 68695);
                    C463021w c463021w = new C463021w();
                    try {
                        c0m4 = c100494mi.A03.A00;
                    } catch (AbstractC79343mQ e3) {
                        c463021w.A00();
                        c22w2 = new C22W(C22V.A00(c463021w, e3));
                    } catch (Throwable th10) {
                        c463021w.A00();
                        Ma7.A00(th10);
                        throw th10;
                    }
                    if (!((MobileConfigUnsafeContext) ((AnonymousClass223) c0m4.get()).A06()).AcD(c1do, 36315726623811686L)) {
                        c463021w.Cka(EnumC100504mj.A04);
                    } else if (((C066807l) C273418w.A0D(c100494mi.A01)).A00(C18N.A0D())) {
                        C0M4 c0m48 = c100494mi.A04.A00;
                        if (((C22F) c0m48.get()).A0L()) {
                            C0M4 c0m49 = c100494mi.A00.A00;
                            C21y c21y = (C21y) c0m49.get();
                            C21y.A04(c21y);
                            EnumC463221z enumC463221z = (EnumC463221z) c21y.A02.getValue();
                            if (enumC463221z == null || (iOrdinal = enumC463221z.ordinal()) == -1 || iOrdinal == 2) {
                                enumC100504mj = EnumC100504mj.A0B;
                            } else if (iOrdinal == 0) {
                                enumC100504mj = EnumC100504mj.A02;
                            } else {
                                if (iOrdinal != 1) {
                                    throw C18N.A16();
                                }
                                if (AbstractC77113i3.A00((AnonymousClass223) c0m4.get())) {
                                    C21y c21y2 = (C21y) c0m49.get();
                                    C21y.A04(c21y2);
                                    InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) c21y2.A0G.getValue();
                                    if (interfaceC89114Dn instanceof C463522c) {
                                        if (AnonymousClass001.A1U(((C463522c) interfaceC89114Dn).A00)) {
                                            if (!C3KC.A00((InterfaceC17960lN) C273418w.A0D(c100494mi.A02), (C22F) c0m48.get(), (AnonymousClass223) c0m4.get())) {
                                                c9yc = C9YC.A04;
                                            } else if (C3KC.A01((C22F) c0m48.get(), (AnonymousClass223) c0m4.get())) {
                                                c463021w.Cka(EnumC100504mj.A0D);
                                            } else {
                                                c9yc = C9YC.A03;
                                            }
                                            c463021w.A00();
                                            c22w2 = new C22X(c9yc);
                                            boolean z3 = c22w2 instanceof C22X;
                                            C0M4 c0m410 = defaultEbStartupJob.A05.A00;
                                            C100514mk c100514mk = (C100514mk) c0m410.get();
                                            if ((C100514mk.A01(c100514mk).Ac7(AbstractC462821t.A01(C100514mk.A00(c100514mk), C1DM.A6U), false) || ((C100514mk) c0m410.get()).A05() || z3) && ((C462121l) C273418w.A0D(defaultEbStartupJob.A02)).A01() == C21n.A06 && ((C105194wj) C273418w.A0D(defaultEbStartupJob.A08)).A00(defaultEbStartupJob.A00)) {
                                                AbstractC42681u7.A02(null, null, new C29046Dm8(C18P.A0K(), defaultEbStartupJob, null, 32), AbstractC93754aD.A10(), 3);
                                            }
                                        } else {
                                            enumC100504mj = EnumC100504mj.A07;
                                        }
                                    } else if (C24750yX.areEqual(interfaceC89114Dn, C28107DMd.A00)) {
                                        enumC100504mj = EnumC100504mj.A09;
                                    } else if (C24750yX.areEqual(interfaceC89114Dn, AnonymousClass222.A00)) {
                                        if (AbstractC77113i3.A00((AnonymousClass223) c0m4.get())) {
                                            ((C21y) c0m49.get()).A05("DefaultEbCreateBackupHelper");
                                        }
                                        enumC100504mj = EnumC100504mj.A0A;
                                    } else {
                                        if (!C24750yX.areEqual(interfaceC89114Dn, C28106DMc.A00)) {
                                            throw C18N.A16();
                                        }
                                        enumC100504mj = EnumC100504mj.A08;
                                    }
                                } else {
                                    c463021w.Cka(EnumC100504mj.A05);
                                }
                            }
                            c463021w.Cka(enumC100504mj);
                        } else {
                            c463021w.Cka(EnumC100504mj.A0C);
                        }
                    } else {
                        c463021w.Cka(EnumC100504mj.A03);
                    }
                    throw C0RU.createAndThrow();
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                C272118f.A01(67212);
                AbstractC105154wd.A00.A01(((C19p) C272118f.A01(66011)).A02(), C160587fk.A00);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 121:
                C272118f.A01(67212);
                AbstractC105154wd.A00.A01(((C19p) C272118f.A01(66011)).A02(), C160577fj.A00);
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 122:
                C272118f.A01(67213);
                if (((AnonymousClass223) C272118f.A01(67219)).A0G()) {
                    A05();
                    return;
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 123:
                EncryptedBackupOmnistoreRegisterJob encryptedBackupOmnistoreRegisterJob = (EncryptedBackupOmnistoreRegisterJob) C272118f.A01(67214);
                C0M4 c0m411 = encryptedBackupOmnistoreRegisterJob.A00.A00;
                if (((AnonymousClass223) c0m411.get()).A0G()) {
                    ((MobileConfigUnsafeContext) ((AnonymousClass223) c0m411.get()).A06()).Ac4(36315726620141642L);
                    FbUserSession fbUserSessionA0218 = ((C19p) C272118f.A01(66011)).A02();
                    C21y c21y3 = (C21y) AbstractC29061Hl.A06(fbUserSessionA0218, 82163);
                    C21y.A04(c21y3);
                    C100564mr c100564mr = C100564mr.A00;
                    C24750yX.A0G(c100564mr, 0);
                    C22B c22b = ((C22A) c21y3.A06.A00.get()).A00;
                    c22b.A00 = new C100574ms("fetch_encrypted_backups_reenrollment_trigger", c100564mr);
                    C22C c22c = c22b.A04;
                    C64252vc c64252vc = new C64252vc(c22b, 0);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c22c.mMailboxApiHandleMetaProvider.ARm(2);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                    mailboxFutureImpl.D4A(c64252vc);
                    if (!interfaceExecutorC879147rARm2.CtE(new C56257Rz9(c22c, mailboxFutureImpl, 7))) {
                        mailboxFutureImpl.cancel(false);
                    }
                    if (((InterfaceC89114Dn) c21y3.A06().getValue()).BeV() == C21n.A04) {
                        InterfaceC90164Io interfaceC90164IoA01 = AnonymousClass223.A01(c0m411);
                        C1DO c1do2 = C1DO.A07;
                        C24750yX.A0D(c1do2);
                        if (C18N.A1V(c1do2, interfaceC90164IoA01, 36315726617389110L)) {
                            FbInjector.A00();
                            C5LH c5lh = (C5LH) AbstractC29061Hl.A06(fbUserSessionA0218, 82245);
                            EnumC118325hV enumC118325hV = EnumC118325hV.A03;
                            final C29677DwW c29677DwW = new C29677DwW(15, encryptedBackupOmnistoreRegisterJob, fbUserSessionA0218);
                            c5lh.A01 = new InterfaceC76223ei() { // from class: X.5hW
                                @Override // p000X.InterfaceC76223ei
                                public final void CXC(Set set3) {
                                    if (set3.contains("code_requested")) {
                                        c29677DwW.invoke();
                                    }
                                }

                                @Override // p000X.InterfaceC76223ei
                                public /* synthetic */ void CXD(Set set3, Map map4) {
                                }
                            };
                            C5LI c5li = c5lh.A02;
                            int i11 = enumC118325hV.f384id;
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c5li, 2);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                            C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C123795sE(mailboxFutureImplA04, c5li, i11));
                            mailboxFutureImplA04.addResultCallback(new C22406Al6(c5lh, 5));
                        }
                    }
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case 124:
                EncryptedBackupsAutoRestoreStartupJob encryptedBackupsAutoRestoreStartupJob = (EncryptedBackupsAutoRestoreStartupJob) AbstractC272018e.A05(67215);
                InterfaceC90164Io interfaceC90164IoA062 = ((AnonymousClass223) encryptedBackupsAutoRestoreStartupJob.A06.A00.get()).A06();
                C1DO c1do3 = C1DO.A07;
                C24750yX.A0D(c1do3);
                if (((MobileConfigUnsafeContext) interfaceC90164IoA062).AcD(c1do3, 36315726617847867L)) {
                    AbstractC42681u7.A02(null, null, new C8q5(encryptedBackupsAutoRestoreStartupJob, null, 7), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                EncryptedBackupsTriggerOtcDialogJob encryptedBackupsTriggerOtcDialogJob = (EncryptedBackupsTriggerOtcDialogJob) AbstractC272018e.A05(67216);
                ((C19p) C272118f.A01(66011)).A02();
                C463021w c463021w2 = new C463021w();
                try {
                } catch (AbstractC79343mQ e4) {
                    c463021w2.A00();
                    c22w = new C22W(C22V.A00(c463021w2, e4));
                } catch (Throwable th11) {
                    c463021w2.A00();
                    Ma7.A00(th11);
                    throw th11;
                }
                if (((C462121l) encryptedBackupsTriggerOtcDialogJob.A00.A00.get()).A01() == C21n.A04) {
                    C0M4 c0m412 = encryptedBackupsTriggerOtcDialogJob.A02.A00;
                    C5H1 c5h1 = (C5H1) c0m412.get();
                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c5h1.A01);
                    C28061Ce c28061Ce = C1DM.A5V;
                    fbSharedPreferencesA0B.AxM(AbstractC93754aD.A0a(c5h1.A02, c28061Ce), 0L);
                    long jA003 = C273418w.A00(encryptedBackupsTriggerOtcDialogJob.A01);
                    C5H1 c5h12 = (C5H1) c0m412.get();
                    if (jA003 - C273418w.A0B(c5h12.A01).AxM(AbstractC93754aD.A0a(c5h12.A02, c28061Ce), 0L) <= 60000) {
                        InterfaceC90164Io interfaceC90164IoA012 = AnonymousClass223.A01(encryptedBackupsTriggerOtcDialogJob.A03.A00);
                        C1DO c1do4 = C1DO.A07;
                        C24750yX.A0D(c1do4);
                        if (C18N.A1V(c1do4, interfaceC90164IoA012, 36315726617389110L)) {
                            C0Es c0Es = C0Es.A00;
                            c463021w2.A00();
                            c22w = new C22X(c0Es);
                            if (c22w instanceof C22X) {
                                Context contextA006 = FbInjector.A00();
                                C5H1 c5h13 = (C5H1) C273418w.A0D(encryptedBackupsTriggerOtcDialogJob.A02);
                                C48c c48cA0A2 = C273418w.A0A(c5h13.A01);
                                c48cA0A2.Co4(AbstractC93754aD.A0a(c5h13.A02, C1DM.A5V));
                                c48cA0A2.commitImmediately();
                                AbstractC93754aD.A0c(encryptedBackupsTriggerOtcDialogJob.A04).A0B(contextA006, AbstractC93744aC.A04(AbstractC93734aB.A0C(), "fb-messenger-secure://encrypted_backup/one_time_code?source=OMNISTORE").addFlags(65536));
                            } else {
                                if (!(c22w instanceof C22W)) {
                                    throw C18N.A16();
                                }
                                if (((C22W) c22w).A00 == EnumC105184wi.A04) {
                                    C5H1 c5h14 = (C5H1) C273418w.A0D(encryptedBackupsTriggerOtcDialogJob.A02);
                                    C48c c48cA0A3 = C273418w.A0A(c5h14.A01);
                                    c48cA0A3.Co4(AbstractC93754aD.A0a(c5h14.A02, C1DM.A5V));
                                    c48cA0A3.commitImmediately();
                                }
                            }
                            ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                            return;
                        }
                        c463021w2.Cka(EnumC105184wi.A03);
                    } else {
                        c463021w2.Cka(EnumC105184wi.A04);
                    }
                } else {
                    c463021w2.Cka(EnumC105184wi.A02);
                }
                throw C0RU.createAndThrow();
            case 126:
                IntegrityCheckStartupJob integrityCheckStartupJob = (IntegrityCheckStartupJob) AbstractC272018e.A05(67218);
                InterfaceC90164Io interfaceC90164IoA063 = ((AnonymousClass223) integrityCheckStartupJob.A05.A00.get()).A06();
                C1DO c1do5 = C1DO.A07;
                C24750yX.A0D(c1do5);
                if (((MobileConfigUnsafeContext) interfaceC90164IoA063).AcD(c1do5, 2342158735829903406L)) {
                    AbstractC42681u7.A02(null, null, new C186478q6(integrityCheckStartupJob, ((C19p) C272118f.A01(66011)).A02(), null, 7), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                }
                ((C1HN) AbstractC272018e.A05(66455)).A04.getAndAdd(1);
                return;
            default:
                A09(i);
                return;
        }
    }
}
