package p000X;

import android.accounts.Account;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.NotificationManager;
import android.app.usage.UsageStatsManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Animatable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import androidx.fragment.app.Fragment;
import com.facebook.abtest.p003qe.cache.QuickExperimentMemoryCacheObserverManager;
import com.facebook.accessibility.logging.TouchExplorationStateChangeDetector;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.acra.util.CrashTimeDataCollectorHelper;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.analytics.ClientPeriodicEventReporterManager;
import com.facebook.analytics.NavigationLoggerChatHeadCoreController;
import com.facebook.analytics.analyticsmodule.DeviceInfoHelper;
import com.facebook.attribution.AttributionStateSerializer;
import com.facebook.attribution.LatStatusJob;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.protocol.GetLoggedInUserGraphQLResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.battery.animatorleakdetector.fbimpl.FbAnimatorLeakDetector;
import com.facebook.battery.cpuspin.p007di.FbCpuSpinScheduler;
import com.facebook.battery.instrumentation.BatteryMetricsController;
import com.facebook.battery.instrumentation.BatteryMetricsReporter;
import com.facebook.battery.pie.RestrictedModeLogger;
import com.facebook.breakpad.BreakpadFlagsController;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.chipset.ChipsetInfoUtil;
import com.facebook.common.combinedthreadpool.asyncinit.CombinedThreadPoolAsyncInit;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.dextricksdi.ColdstartExperimentsController;
import com.facebook.common.dextricksdi.ErrorReporter;
import com.facebook.common.lyradi.LyraFlagsController;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.userinteraction.UserInteractionHistory;
import com.facebook.common.util.TriState;
import com.facebook.conditionalworker.ConditionalWorkerJobScheduler;
import com.facebook.conditionalworker.ConditionalWorkerManager;
import com.facebook.config.background.impl.ConfigurationConditionalWorker;
import com.facebook.config.background.impl.ConfigurationConditionalWorkerInfo;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.graphql.FlatbufferContact;
import com.facebook.contacts.properties.CollationChangedTracker;
import com.facebook.deadcode.DeadCodeConfigSync;
import com.facebook.delayedworker.DelayedWorkerExecutionTimeManager;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.device.resourcemonitor.ResourceManager;
import com.facebook.device.resourcemonitor.ResourceMonitor;
import com.facebook.dialtone.ZeroToggleStickyModeManager;
import com.facebook.dialtone.activity.DialtoneUnsupportedCarrierInterstitialActivity;
import com.facebook.dialtone.activity.DialtoneWifiInterstitialActivity;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.p012di.AppStateSyncerProvider;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.http.config.proxies.ProxyDetector;
import com.facebook.inject.FbInjector;
import com.facebook.ixt.mqtt.helper.IXTTriggerTopicData;
import com.facebook.jni.HybridData;
import com.facebook.livequery.auxiliary.LiveQueryClientInfo;
import com.facebook.livequery.core.requeststream.LiveQueryServiceRSImpl;
import com.facebook.location.providers.FbLocationStatusMonitor;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.memory.fbmemorymanager.FBMemoryManagerHooks;
import com.facebook.memory.surfacemetrics.enabler.m4a.M4aMemoryProgramInitializer;
import com.facebook.memorytimeline.p020di.enabler.MemoryTimelineEnabler;
import com.facebook.messaging.analytics.reliability.AggregatedReliabilityLogger;
import com.facebook.messaging.app.init.OrcaCrashLoopDrill;
import com.facebook.messaging.connectivity.ConnectionStatusMonitorInitializer;
import com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.database.analytics.DatabaseDeltaLogger;
import com.facebook.messaging.database.analytics.DatabaseStatsLogger;
import com.facebook.messaging.database.threads.MessageCursorUtil;
import com.facebook.messaging.filelogger.MessagingFileLogger;
import com.facebook.messaging.growth.logging.MsgrGrowthChatHeadsEnabledLogger;
import com.facebook.messaging.ipc.MessengerUserUtilsCacheInvalidator;
import com.facebook.messaging.livelocation.bindings.MessengerLiveLocationInitializer;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator;
import com.facebook.messaging.msys.core.MsysThreadListObserverAppStateManager;
import com.facebook.messaging.msys.errornotifications.MsysErrorNotificationHandlerAppJob;
import com.facebook.messaging.msys.facebookmessaging.extensions.datatranslator.MsysFacebookMessagingTempMessageAttachmentListUtil;
import com.facebook.messaging.nativepagereply.badgeupdate.logging.ProfileBadgeImpressionLogger;
import com.facebook.messaging.nativepagereply.notification.logging.BusinessInboxNotificationLoggerInitJob;
import com.facebook.messaging.nativepagereply.shortcuts.updatereciever.CurrentAccountInboxBadgeUpdateReceiver;
import com.facebook.messaging.neo.threadviewbannerentrypoint.KidThreadBannerNotificationsManager;
import com.facebook.messaging.read.ReadThreadInitializer;
import com.facebook.messaging.send.client.SendFailureNotificationsCleaner;
import com.facebook.messaging.send.client.StartupRetryInitializer;
import com.facebook.messaging.sync.MessagesSyncLogger;
import com.facebook.messaging.sync.connection.MessagesSyncLoggedInUserFetcher;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.wellbeing.ixt.model.MessengerIXTEnrolmentInputType;
import com.facebook.messenger.app.OrcaLibPhoneNumberInitializer;
import com.facebook.messenger.app.accountcustomdata.MessengerAccountCustomDataListener;
import com.facebook.messenger.msys.logging.MessengerMsysBackgroundLoggerAppJob;
import com.facebook.messenger.orca.ChildResultSetUtils;
import com.facebook.mobileboost.apps.extra.BoostAppJob;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.models.DefaultVoltronModuleLoaderImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.CQLResultSetImpl;
import com.facebook.msys.mci.JQLResultSet;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.multiusermqtt.utils.ClientSubscriptionCollector;
import com.facebook.nativetemplates.p080fb.state.NTStateJSVM;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.offlineexperimentbase.fdid.p081fb.FdidOfflineExperimentAATester;
import com.facebook.omnistore.mqtt.OmnistoreMqttTopicsSetProvider;
import com.facebook.orca.R;
import com.facebook.orca.notify.MessagesNotificationManager;
import com.facebook.orca.notify.MessengerLauncherBadgesControllerAppJob;
import com.facebook.p014gk.store.GatekeeperWriter;
import com.facebook.p116ui.choreographer.DefaultChoreographerWrapper_API16;
import com.facebook.p116ui.media.cache.FileCacheDelayedWorkerScheduler;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaBackgroundJob;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.dcp.DcpColdStartSynchronization;
import com.facebook.platformlogger.PlatformLoggerInit;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.privacyflowtrigger.PrivacyFlowTriggerAppJob;
import com.facebook.profilo.blackbox.breakpad.BreakpadDumpProcessJob;
import com.facebook.profilo.mmapbuf.MmapBufferProcessJob;
import com.facebook.profilo.module.AfterColdStartInitializer;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.constants.PushProperty;
import com.facebook.push.init.PushInitializer;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickEventImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.module.QPLOnAppBackgroundedJob;
import com.facebook.quicklog.module.QPLOnApplicationInit;
import com.facebook.quicklog.module.QplHealthCountersLifecycleJob;
import com.facebook.realtime.common.appstate.AppStateGetter;
import com.facebook.realtime.common.appstate.AppStateSyncer;
import com.facebook.realtime.common.streamid.RSStreamIdProvider;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.realtime.mqttprotocol.MQTTProtocolImp;
import com.facebook.realtime.mqttprotocol.SubscribeCallback;
import com.facebook.realtime.requeststream.E2ELogging;
import com.facebook.realtime.requeststream.RequestStreamClient;
import com.facebook.realtime.requeststream.StreamGroupSelector;
import com.facebook.realtime.requeststream.network.NetworkDetailedStateGetter;
import com.facebook.redex.dynamicanalysis.support.DynamicAnalysisConfigSync;
import com.facebook.resources.impl.loading.downloader.voltron.VoltronResourcePreloader;
import com.facebook.rtc.expression.RtcVideoExpressionInitializer;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerCapabilities;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.model.StickerSuggestionRule;
import com.facebook.stickers.model.StickerSuggestionsRuleModel;
import com.facebook.stickers.model.StickerTag;
import com.facebook.stickers.selfiestickers.model.SelfieStickerItem;
import com.facebook.stickers.service.models.DownloadStickerSuggestionsRuleModelParams;
import com.facebook.stickers.service.models.FetchRecentStickersResult;
import com.facebook.stickers.service.models.FetchSelfieStickersParams;
import com.facebook.stickers.service.models.FetchSelfieStickersResult;
import com.facebook.stickers.service.models.FetchStickerPackIdsParams;
import com.facebook.stickers.service.models.FetchStickerPackIdsResult;
import com.facebook.stickers.service.models.FetchStickerPacksAndStickersParams;
import com.facebook.stickers.service.models.FetchStickerPacksAndStickersResult;
import com.facebook.stickers.service.models.FetchStickerPacksApiParams;
import com.facebook.stickers.service.models.FetchStickerPacksByIdParams;
import com.facebook.stickers.service.models.FetchStickerPacksParams;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.facebook.stickers.service.models.FetchStickerSuggestionsParams;
import com.facebook.stickers.service.models.FetchStickerSuggestionsRuleModelResult;
import com.facebook.stickers.service.models.FetchStickerTagsParams;
import com.facebook.stickers.service.models.FetchStickerTagsResult;
import com.facebook.stickers.service.models.FetchStickersByPackIdParams;
import com.facebook.stickers.service.models.FetchStickersByPackIdResult;
import com.facebook.stickers.service.models.FetchStickersByPackIdsParams;
import com.facebook.stickers.service.models.FetchStickersByPackIdsResult;
import com.facebook.stickers.service.models.FetchStickersParams;
import com.facebook.stickers.service.models.FetchStickersResult;
import com.facebook.stickers.service.models.FetchTrendingStickersMessengerResult;
import com.facebook.stickers.service.models.RemoveExpiredPackRecentStickersParams;
import com.facebook.stickers.service.models.SaveStickerAssetParams;
import com.facebook.stickers.service.models.StickerSearchParams;
import com.facebook.stickers.service.models.StickerSearchResult;
import com.facebook.stickers.service.models.StickerSuggestionsResult;
import com.facebook.storage.bigfoot.apps.fbapps.FBAppsAvailableSpaceMonitor;
import com.facebook.surfaces.p112fb.PrewarmingJobsQueue;
import com.facebook.sync.SyncInitializer;
import com.facebook.tigon.analyticslog.AppNetSessionIdLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.traffic.ttrc.TrafficTtrcEventListener;
import com.facebook.traffic.ttrc.TrafficTtrcMobileConfigParser;
import com.facebook.user.model.User;
import com.facebook.video.exoserviceclient.FbVpsController;
import com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobForeground;
import com.facebook.video.exoserviceclient.HeroServiceInitializerAppJobInit;
import com.facebook.video.heroplayer.setting.FbAutogeneratedSettings;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xanalytics.XAnalyticsHolder;
import com.facebook.xanalytics.provider.NativeXAnalyticsLowPriorityInit;
import com.facebook.xanalytics.provider.NativeXAnalyticsProvider;
import com.facebook.zero.LocalZeroTokenManagerReceiverRegistration;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.common.zerobalance.ZeroBalanceConfigs;
import com.facebook.zero.service.ZeroInterstitialEligibilityManager;
import com.facebook.zero.zerobalance.ping.ZeroPaidPingManager;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Absent;
import com.google.common.base.Charsets;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.LinkedHashMultimap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Proxy;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.HttpHost;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;
import v2signature.V2SignatureNotFoundException;
import v2signature.V2SignatureUtils;
import v2signature.ZipFormatException;
import v2signature.ZipSection;

/* renamed from: X.78i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1517878i {
    public static Object A00(int i, int i2, C45U c45u, Object obj) {
        switch (i) {
            case 204:
                return new C6WT((Context) obj);
            case 205:
                return new C6WV();
            case 206:
                return new C6WZ(c45u);
            case 207:
                return new C135326Wc();
            case 208:
                return new KidThreadBannerNotificationsManager((Context) obj);
            case 209:
                return new C135486Wt();
            case 210:
                return new C6XN();
            case 211:
                return new C136376aO();
            case 212:
                return new C136886bG();
            case 213:
                return new C136906bI(c45u);
            case 214:
                return new C136916bJ(c45u);
            case 215:
                return new C137266bz(c45u);
            case 216:
                return new C137606cY((AbstractC90674Kz) obj);
            case 217:
                return new C137946dB((FbUserSession) obj);
            case 218:
                return new C137956dC();
            case 219:
                return new C139996gs();
            case 220:
                return new C145216qE();
            case 221:
                return new C145246qI();
            case 222:
                return new C145286qN();
            case 223:
                return new C145356qU();
            case 224:
                return new TrafficTtrcEventListener();
            case 225:
                return new TrafficTtrcMobileConfigParser();
            case 226:
                return new C145596qx(0);
            case 227:
                return new C145626r0();
            case 228:
                return new C145986rb();
            case 229:
                return new C1517578f();
            case 230:
                return new C100654n3((FbUserSession) obj);
            case 231:
                return new C100774nG();
            case 232:
                return new C100784nH();
            case 233:
                return new C100814nK();
            case 234:
                return new C100824nL();
            case 235:
                return new C100834nM();
            case 236:
                return new C100864nP();
            case 237:
                return new C100914nU((FbUserSession) obj);
            case 238:
                return new C100924nV();
            case 239:
                return new C100984nb();
            case 240:
                return new C100994nc((FbUserSession) obj);
            case 241:
                return new C101004nd();
            case 242:
                return new C101014ne();
            case 243:
                return new C101024nf((FbUserSession) obj);
            case 244:
                return new QuickExperimentMemoryCacheObserverManager();
            case 245:
                return new C103794tI();
            case 246:
                return new C103814tK();
            case 247:
                return new C103824tL();
            case 248:
                return new CollationChangedTracker();
            case 249:
                return new C103844tP((FbUserSession) obj);
            case 250:
                return new ZeroToggleStickyModeManager();
            case 251:
                return new C104034tl();
            case 252:
                return new ProxyDetector();
            case 253:
                return new InterfaceC56075RvP() { // from class: X.4tr
                    public final C59062lc A00 = (C59062lc) C272118f.A01(65731);

                    @Override // p000X.InterfaceC56075RvP
                    public C4u5 Ckr() {
                        HttpHost httpHostA01 = this.A00.A01();
                        if (httpHostA01 == null) {
                            return null;
                        }
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        C111425Kk c111425Kk = new C111425Kk(httpHostA01.getHostName(), Proxy.Type.HTTP, AbstractC93764aE.A0e("type", hashSetA0x, hashSetA0x), httpHostA01.getPort());
                        C4u4 c4u4 = new C4u4();
                        c4u4.A01(C0RG.A01);
                        c4u4.A00(C0RG.A0C);
                        c4u4.A01 = c111425Kk;
                        c4u4.A00 = c111425Kk;
                        return new C4u5(c4u4);
                    }
                };
            case 254:
                return new C104094ts();
            case 255:
                return new C104104tt();
            case 256:
                return new C104114tu();
            case 257:
                return new AggregatedReliabilityLogger();
            case 258:
                return new C104134tx();
            case 259:
                return new C104144ty();
            case 260:
                return new C104174u1();
            case 261:
                return new PpmlInitializer();
            case 262:
                return new DatabaseDeltaLogger();
            case 263:
                return new DatabaseStatsLogger();
            case 264:
                return new SendFailureNotificationsCleaner();
            case 265:
                return new OrcaLibPhoneNumberInitializer();
            case 266:
                return new NTStateJSVM();
            case 267:
                return new C104284ub();
            case 268:
                return new DcpColdStartSynchronization();
            case 269:
                return new PlatformLoggerInit();
            case 270:
                return new C104804vY();
            case 271:
                return new RtcVideoExpressionInitializer();
            case 272:
                return new C104844vi();
            case 273:
                return new FBAppsAvailableSpaceMonitor();
            case 274:
                return new L7A() { // from class: X.4xC
                    {
                        new C271818c(9);
                        new C271818c(49427);
                    }

                    @Override // p000X.L7A
                    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj2) {
                        C0M4 c0m4;
                        EnumC57652i8 enumC57652i8A06;
                        boolean z;
                        C105414xD c105414xD = (C105414xD) obj2;
                        if (!((Boolean) AbstractC272018e.A05(66467)).booleanValue() || intent == null || intent.getExtras() == null) {
                            return;
                        }
                        Bundle extras = intent.getExtras();
                        Object obj3 = extras.get(C18M.A00(351));
                        Object obj4 = extras.get("com.facebook.common.connectionstatus.FbDataConnectionManager.LATENCY_STATE");
                        EnumC57652i8 enumC57652i8 = c105414xD.A00;
                        if (enumC57652i8.equals(obj3) && c105414xD.A01.equals(obj4)) {
                            return;
                        }
                        EnumC57652i8 enumC57652i82 = EnumC57652i8.A07;
                        if (enumC57652i82.equals(obj3) || enumC57652i82.equals(obj4) || !(enumC57652i82.equals(enumC57652i8) || enumC57652i82.equals(c105414xD.A01))) {
                            c0m4 = c105414xD.A04;
                            enumC57652i8A06 = ((FbDataConnectionManager) c0m4.get()).A06();
                            if (enumC57652i8A06.equals(c105414xD.A02)) {
                                return;
                            } else {
                                z = false;
                            }
                        } else {
                            c0m4 = c105414xD.A04;
                            enumC57652i8A06 = ((FbDataConnectionManager) c0m4.get()).A06();
                            z = true;
                        }
                        FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) c0m4.get();
                        c105414xD.A02 = enumC57652i8A06;
                        c105414xD.A00 = fbDataConnectionManager.A04();
                        c105414xD.A01 = fbDataConnectionManager.A05();
                        C2R7 c2r7 = new C2R7("quality_change");
                        c2r7.A0E("pigeon_reserved_keyword_module", "device");
                        ((C99284kQ) c105414xD.A03.get()).A03(c2r7);
                        c2r7.A0A(c105414xD.A02, "quality");
                        c2r7.A0A(c105414xD.A00, "bandwidth");
                        c2r7.A0A(c105414xD.A01, "latency");
                        if (z) {
                            c2r7.A0B("raw_kbps", fbDataConnectionManager.A02());
                            c2r7.A0B("raw_rtt", fbDataConnectionManager.A03());
                        }
                        C35291fi c35291fi = (C35291fi) c105414xD.A05.get();
                        if (C7CP.A00 == null) {
                            synchronized (C7CP.class) {
                                if (C7CP.A00 == null) {
                                    C7CP.A00 = new C7CP(c35291fi);
                                }
                            }
                        }
                        C7CP.A00.A02(c2r7);
                    }
                };
            case 275:
                return new C105414xD();
            case 276:
                return new TouchExplorationStateChangeDetector(c45u);
            case 277:
                return new FBMemoryManagerHooks();
            case 278:
                return new C106704zl();
            case 279:
                return new ProfileBadgeImpressionLogger();
            case 280:
                return new MessagesSyncLogger();
            case 281:
                return new MessengerMsysBackgroundLoggerAppJob();
            case 282:
                return new C50F((FbUserSession) obj);
            case 283:
                return new QplHealthCountersLifecycleJob();
            case 284:
                return new VoltronResourcePreloader();
            case 285:
                return new LocalZeroTokenManagerReceiverRegistration();
            case 286:
                return new ZeroInterstitialEligibilityManager();
            case 287:
                return new C5GK();
            case 288:
                return new C5R9();
            case 289:
                return new C113655Uv();
            case 290:
                return new C113675Ux((Context) obj);
            case 291:
                return new DefaultVoltronModuleLoaderImpl();
            case 292:
                return new FbAnimatorLeakDetector();
            case 293:
                return new HeroServiceInitializerAppJobForeground();
            case 294:
                return new C120385ls(c45u);
            case 295:
                return new C121685oA(c45u);
            case 296:
                return new C121695oB(c45u);
            case 297:
                return new C123635rw();
            case 298:
                return new C138186da();
            case 299:
                return new MsysThreadListObserverAppStateManager();
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                return new C97244gu();
            case 301:
                return new C97284gy();
            case 302:
                return new C124695ty((FbUserSession) obj);
            case 303:
                return AbstractC95184cx.A00(C0RG.A0Y);
            case 304:
                return AbstractC95184cx.A00(C0RG.A09);
            case 305:
                return new C56S();
            case 306:
                return new InterfaceC76233en() { // from class: X.5Fn
                    public final C47P A02 = (C47P) C272118f.A01(98421);
                    public final C4BJ A01 = (C4BJ) C272118f.A01(66262);
                    public final C110435Fq A00 = (C110435Fq) C272118f.A01(49459);

                    @Override // p000X.InterfaceC76233en
                    public String getHandlerName() {
                        return "ContactsMqttPushHandler";
                    }

                    @Override // p000X.InterfaceC76233en
                    public void onMessage(String str, byte[] bArr, int i3, long j, Long l) {
                        if (this.A01.BYw()) {
                            try {
                                if ("/messaging_events".equals(str)) {
                                    try {
                                        AbstractC38141kx abstractC38141kxA0F = this.A02.A0F(new String(bArr, Charsets.UTF_8.name()));
                                        if (C18960nH.A01.BYv(2)) {
                                            abstractC38141kxA0F.toString();
                                        }
                                        FbUserSession fbUserSessionA01 = C1BN.A01();
                                        if (C0FA.A0J(abstractC38141kxA0F.A0G("event"), null).equals("messenger_status")) {
                                            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0F, "from_fbid", null);
                                            if (abstractC38141kxA0F.A0d("is_messenger_user")) {
                                                this.A00.A00(fbUserSessionA01, C0FA.A0L(abstractC38141kxA0F.A0G("is_messenger_user"), false), strA0q);
                                            }
                                        }
                                    } catch (UnsupportedEncodingException unused) {
                                        throw AnonymousClass001.A0T(AnonymousClass000.A00(107));
                                    }
                                }
                            } catch (IOException e) {
                                C18960nH.A05(C5Fn.class, "IOException", e);
                            }
                        }
                    }
                };
            case 307:
                return new C110435Fq();
            case 308:
                return new InterfaceC76233en() { // from class: X.5Fw
                    public final C58632jz A00 = (C58632jz) C272118f.A01(16841);

                    @Override // p000X.InterfaceC76233en
                    public String getHandlerName() {
                        return "SynchronousOmnistoreMqttPushHandler";
                    }

                    @Override // p000X.InterfaceC76233en
                    public void onMessage(String str, byte[] bArr, int i3, long j, Long l) {
                        C24750yX.A0G(str, 0);
                        if (OmnistoreMqttTopicsSetProvider.OMNISTORE_SYNC_TOPIC.equals(str) || OmnistoreMqttTopicsSetProvider.OMNISTORE_SYNC_LOW_PRI_TOPIC.equals(str)) {
                            this.A00.A02.handleOmnistoreSyncMessage(bArr);
                        }
                    }
                };
            case 309:
                return new InterfaceC76233en() { // from class: X.5Fx
                    public final C0M4 A00 = new C271818c(49467);

                    @Override // p000X.InterfaceC76233en
                    public String getHandlerName() {
                        return "BRMqttPushHandler";
                    }

                    @Override // p000X.InterfaceC76233en
                    public void onMessage(String str, byte[] bArr, int i3, long j, Long l) {
                        SubscribeCallback subscribeCallback = (SubscribeCallback) ((MQTTProtocolImp) this.A00.get()).mMessageCallback.get(str);
                        if (subscribeCallback != null) {
                            subscribeCallback.onResponse(bArr);
                        }
                    }
                };
            case 310:
                return new InterfaceC76233en() { // from class: X.5G0
                    public final Context A00;
                    public final C0M4 A02;
                    public final C0M4 A03;
                    public final C5G2 A05;
                    public final C47P A06 = (C47P) C272118f.A01(98421);
                    public final C5G1 A04 = (C5G1) C272118f.A01(49463);
                    public final C82873sr A01 = (C82873sr) C272118f.A01(32872);

                    {
                        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        this.A02 = new C271818c(131160);
                        this.A03 = new C271818c(65750);
                        this.A05 = (C5G2) C272118f.A01(66323);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    private void A00(FbUserSession fbUserSession, byte[] bArr) {
                        String strA0l = null;
                        Boolean boolValueOf = null;
                        String strA0l2 = null;
                        HashMap map = null;
                        Long lValueOf = null;
                        Long lValueOf2 = null;
                        String strA0l3 = null;
                        String strA0l4 = null;
                        Integer numValueOf = null;
                        C58952lF c58952lF = new C58952lF();
                        C58982lI c58982lI = C58972lH.A02;
                        AbstractC30253EFc abstractC30253EFcA0N = AbstractC93764aE.A0N(c58952lF, bArr, 0, bArr.length);
                        try {
                            abstractC30253EFcA0N.A0n();
                            while (true) {
                                C58942lE c58942lEA0h = abstractC30253EFcA0N.A0h();
                                byte b = c58942lEA0h.A00;
                                if (b == 0) {
                                    abstractC30253EFcA0N.A0p();
                                    C47P c47p = this.A06;
                                    C2L6 c2l6A0H = c47p.A0H();
                                    c2l6A0H.A0r("type", strA0l4);
                                    c2l6A0H.A0k(lValueOf2, "time");
                                    c2l6A0H.A0r("message", strA0l2);
                                    c2l6A0H.A0j(numValueOf, "unread_count");
                                    c2l6A0H.A0k(lValueOf, "target_uid");
                                    c2l6A0H.A0p("is_logged_out_push", boolValueOf);
                                    if (!AbstractC29281Ij.A0A(strA0l)) {
                                        c2l6A0H.A0r("href", strA0l);
                                    }
                                    if (!AbstractC29281Ij.A0A(strA0l3)) {
                                        c2l6A0H.A0r("title", strA0l3);
                                    }
                                    C2L6 c2l6A0H2 = c47p.A0H();
                                    Iterator itA10 = AnonymousClass001.A10(map);
                                    while (itA10.hasNext()) {
                                        AbstractC93764aE.A11(c2l6A0H2, itA10);
                                    }
                                    c2l6A0H.A0i(c2l6A0H2, "params");
                                    AbstractC38141kx abstractC38141kxA0G = c2l6A0H2.A0G("PushNotifID");
                                    String strA0K = abstractC38141kxA0G != null ? abstractC38141kxA0G.A0K() : Long.toString(C18P.A0D(this.A02));
                                    String string = c2l6A0H.toString();
                                    C82873sr c82873sr = this.A01;
                                    EnumC110885Ia enumC110885Ia = EnumC110885Ia.A0E;
                                    c82873sr.A04(null, enumC110885Ia.toString(), strA0K, null, null);
                                    Intent intentA00 = AbstractC156357Uv.A00((C0Js) this.A03.get(), enumC110885Ia, new PushInfraMetaData(), null, string, this.A00.getPackageName(), strA0K, null);
                                    C5G1 c5g1 = this.A04;
                                    C259713h c259713hA02 = c5g1.A02(intentA00.getPackage());
                                    C11N c11nA01 = C11L.A01(AnonymousClass001.A0K());
                                    synchronized (c259713hA02) {
                                        C072009u c072009u = C072009u.A00;
                                        c259713hA02.A03(intentA00, c11nA01, c072009u, c072009u, c072009u, strA0K, "", "");
                                    }
                                    ((C5G2) c5g1.A01.get()).A00(c5g1.A00, intentA00, fbUserSession);
                                    return;
                                }
                                if (c58942lEA0h.A03 == 1 && b == 12) {
                                    abstractC30253EFcA0N.A0n();
                                    strA0l3 = null;
                                    strA0l4 = null;
                                    lValueOf2 = null;
                                    strA0l2 = null;
                                    numValueOf = null;
                                    lValueOf = null;
                                    strA0l = null;
                                    map = null;
                                    boolValueOf = null;
                                    while (true) {
                                        C58942lE c58942lEA0h2 = abstractC30253EFcA0N.A0h();
                                        byte b2 = c58942lEA0h2.A00;
                                        if (b2 == 0) {
                                            abstractC30253EFcA0N.A0p();
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        } else {
                                            switch (c58942lEA0h2.A03) {
                                                case 1:
                                                    if (b2 == 11) {
                                                        strA0l4 = abstractC30253EFcA0N.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 2:
                                                    if (b2 == 10) {
                                                        lValueOf2 = Long.valueOf(abstractC30253EFcA0N.A0g());
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 3:
                                                    if (b2 == 11) {
                                                        strA0l2 = abstractC30253EFcA0N.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 4:
                                                    if (b2 == 8) {
                                                        numValueOf = Integer.valueOf(abstractC30253EFcA0N.A0f());
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 5:
                                                    if (b2 == 10) {
                                                        lValueOf = Long.valueOf(abstractC30253EFcA0N.A0g());
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 6:
                                                    if (b2 == 11) {
                                                        strA0l = abstractC30253EFcA0N.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 7:
                                                    if (b2 == 13) {
                                                        int i3 = abstractC30253EFcA0N.A0j().A02;
                                                        map = new HashMap(Math.max(0, i3 * 2));
                                                        if (i3 < 0) {
                                                            AbstractC30253EFc.A0E();
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        for (int i4 = 0; i4 < i3; i4++) {
                                                            map.put(abstractC30253EFcA0N.A0l(), abstractC30253EFcA0N.A0l());
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 8:
                                                    if (b2 == 2) {
                                                        boolValueOf = Boolean.valueOf(abstractC30253EFcA0N.A16());
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                case 9:
                                                    if (b2 == 11) {
                                                        strA0l3 = abstractC30253EFcA0N.A0l();
                                                    } else {
                                                        TIF.A00(abstractC30253EFcA0N, b2);
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFcA0N, b2);
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFcA0N, b);
                                }
                            }
                        } catch (C79233mE e) {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            AbstractC93744aC.A1M(e, "exception", mapA0w);
                            bArr.A01.A08(AbstractC93744aC.A0u("messaging_push_notif_", EnumC110885Ia.A0E), "MqttParseException", mapA0w);
                        }
                    }

                    @Override // p000X.InterfaceC76233en
                    public String getHandlerName() {
                        return "FbPushDataOverMqttHandler";
                    }

                    @Override // p000X.InterfaceC76233en
                    public void onMessage(String str, byte[] bArr, int i3, long j, Long l) {
                        if ("/t_push".equals(str)) {
                            A00(C1BN.A01(), bArr);
                        }
                    }
                };
            case 311:
                return new C5G1();
            case 312:
                return new InterfaceC76233en() { // from class: X.5G5
                    public final C0M4 A00 = new C271818c(98633);
                    public final C0M4 A01 = new C271818c(131656);

                    @Override // p000X.InterfaceC76233en
                    public String getHandlerName() {
                        return "IXTTriggerMqttPushHandler";
                    }

                    @Override // p000X.InterfaceC76233en
                    public void onMessage(String str, byte[] bArr, int i3, long j, Long l) {
                        String str2;
                        if ("/ixt_trigger".equals(str)) {
                            try {
                                IXTTriggerTopicData iXTTriggerTopicData = (IXTTriggerTopicData) C37991kY.A00().A0R(IXTTriggerTopicData.class, bArr);
                                if (iXTTriggerTopicData == null) {
                                    C18960nH.A02(C5G5.class, "Received null topic data");
                                    return;
                                }
                                String str3 = iXTTriggerTopicData.mQuickPromotionId;
                                FbUserSession fbUserSessionA01 = C1BN.A01();
                                if (!AbstractC29281Ij.A0A(str3)) {
                                    ((LCU) this.A01.get()).A00(fbUserSessionA01, bArr);
                                    return;
                                }
                                C34050G1w c34050G1w = (C34050G1w) this.A00.get();
                                if (((C1GO) C272118f.A01(65725)).A0I()) {
                                    return;
                                }
                                C18960nH.A02(C34050G1w.class, "parsing message");
                                try {
                                    IXTTriggerTopicData iXTTriggerTopicData2 = (IXTTriggerTopicData) C37991kY.A00().A0R(IXTTriggerTopicData.class, bArr);
                                    if (iXTTriggerTopicData2 == null) {
                                        str2 = "Received null topic data";
                                    } else {
                                        String str4 = iXTTriggerTopicData2.mSerializedState;
                                        String str5 = iXTTriggerTopicData2.mTriggerEventType;
                                        String str6 = iXTTriggerTopicData2.mSessionID;
                                        if (!AbstractC29281Ij.A0A(str4) && !AbstractC29281Ij.A0A(str5) && !AbstractC29281Ij.A0A(str6)) {
                                            C48345Mzi c48345Mzi = (C48345Mzi) C1C7.A04(fbUserSessionA01, 131657);
                                            if (!c48345Mzi.A02.compareAndSet(false, true)) {
                                                C18960nH.A03(C34050G1w.class, "A new experience is pushed while the previous one is active");
                                                return;
                                            }
                                            HXU.A00(c34050G1w.A00);
                                            C48625NCy c48625NCy = (C48625NCy) AbstractC272018e.A05(131708);
                                            C2N6.A07(str4, AbstractC44809L6o.A00(400));
                                            if (C7NF.A00 == null) {
                                                if (C7NF.A00 == null) {
                                                    C7NF.A00 = new C47237Mek();
                                                }
                                            }
                                            C24750yX.A0G(str5, 0);
                                            String strA04 = C24750yX.A04(str5);
                                            C2N6.A07(strA04, "triggerEventType");
                                            C2N6.A07(str6, "triggerSessionId");
                                            c48625NCy.A00 = new MessengerIXTEnrolmentInputType(str4, strA04, str6);
                                            C48625NCy.A00(EnumC46650MKc.FETCHING_START, c48625NCy);
                                            C58472je c58472je = new C58472je(8);
                                            c58472je.A0A("app_id", "com.bloks.www.msg.ixt.trigger.enrollment");
                                            c58472je.A0A("bloks_versioning_id", "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093");
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            mapA0w.put("session_id", str6);
                                            mapA0w.put(AbstractC44809L6o.A00(50), str4);
                                            mapA0w.put(AbstractC44809L6o.A00(30), str5);
                                            c58472je.A0A("params", new JSONObject(C3K5.A01(mapA0w)).toString());
                                            C64352vo c64352vo = new C64352vo(4);
                                            c64352vo.A02(c58472je, "params");
                                            c64352vo.A02(AbstractC84903x6.A00(), "nt_context");
                                            C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                                            AbstractC93754aD.A1B(c84793wtA00, false);
                                            C85303yD c85303yDA03 = C1O9.A02(fbUserSessionA01).A03(c84793wtA00);
                                            C1E6.A0C(c34050G1w.A02, new H8O(0, c34050G1w, c48345Mzi, fbUserSessionA01, c48625NCy), c85303yDA03);
                                            return;
                                        }
                                        str2 = "At least one of the received params is empty";
                                    }
                                    C18960nH.A02(C34050G1w.class, str2);
                                } catch (IOException e) {
                                    C18960nH.A05(C34050G1w.class, "Exception in topic data reading", e);
                                }
                            } catch (IOException e2) {
                                C18960nH.A05(C5G5.class, "Exception in topic data reading", e2);
                            }
                        }
                    }
                };
            case 313:
                return new C5G9();
            case 314:
                C105104wU c105104wU = (C105104wU) AbstractC272018e.A09(null, 49205);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                TraceLogger.setThrottlingStringConfig(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36882623632508290L));
                TraceLogger.setMCITraceIdNonNullEnforcement(true);
                C105114wV c105114wV = C105114wV.A01;
                if (c105114wV == null) {
                    c105114wV = new C105114wV(c105104wU, new C2Ws());
                    C105114wV.A01 = c105114wV;
                }
                int i3 = C5GB.A00;
                c105114wV.A00(60, i3);
                c105114wV.A00(61, i3);
                c105114wV.A00(19, i3);
                c105114wV.A00(14, i3);
                c105114wV.A00(319, i3);
                c105114wV.A00(318, i3);
                c105114wV.A00(320, i3);
                c105114wV.A00(0, i3);
                return c105114wV;
            case 315:
                return new MQTTProtocolImp();
            case 316:
                return new C117695g7();
            case 317:
                return new C121735oG();
            case 318:
                return new C121745oH();
            case 319:
                return new C124675tw();
            case 320:
                return new C131356Ge(C6GL.A13, new C271918d((InterfaceC76673fl) null, 49735), new C271918d((InterfaceC76673fl) null, 66546));
            case 321:
                return new C131366Gf(C6GL.A11, new C271918d((InterfaceC76673fl) null, 114988), new C271918d((InterfaceC76673fl) null, 66547));
            case 322:
                return new C131376Gg(C6GL.A10, new C271918d((InterfaceC76673fl) null, 49735), new C271918d((InterfaceC76673fl) null, 66548));
            case 323:
                return new C131386Gh(C6GL.A14, new C271918d((InterfaceC76673fl) null, 49736), new C271918d((InterfaceC76673fl) null, 66549));
            case 324:
                return new C131396Gi(C6GL.A15, new C271918d((InterfaceC76673fl) null, 49736), new C271918d((InterfaceC76673fl) null, 66549));
            case 325:
                return new C6Gj(C6GL.A18, new C271918d((InterfaceC76673fl) null, 49736), new C271918d((InterfaceC76673fl) null, 66549));
            case 326:
                return new C6Gk(C6GL.A19, new C271918d((InterfaceC76673fl) null, 49736), new C271918d((InterfaceC76673fl) null, 66549));
            case 327:
                return new C131406Gl(C6GL.A16, new C271918d((InterfaceC76673fl) null, 49736), new C271918d((InterfaceC76673fl) null, 66549));
            case 328:
                return new C131416Gm(C6GL.A1A, new C271918d((InterfaceC76673fl) null, 49736), new C271918d((InterfaceC76673fl) null, 66549));
            case 329:
                return new C131426Gn(C6GL.A17, new C271918d((InterfaceC76673fl) null, 49736), new C271918d((InterfaceC76673fl) null, 66549));
            case 330:
                return new C131436Go(C6GL.A12, new C271918d((InterfaceC76673fl) null, 114989), new C271918d((InterfaceC76673fl) null, 66550));
            case 331:
                return new C131516Gw(C6GL.A0r, new C271918d((InterfaceC76673fl) null, 115115), new C271918d((InterfaceC76673fl) null, 66551));
            case 332:
                return new C131526Gx(C6GL.A0s, new C271918d((InterfaceC76673fl) null, 101320), new C271918d((InterfaceC76673fl) null, 66552));
            case 333:
                return new C131536Gy(C6GL.A0v, new C271918d((InterfaceC76673fl) null, 69145), new C271918d((InterfaceC76673fl) null, 66553));
            case 334:
                return new C94D() { // from class: X.6H1
                    {
                        C6GL c6gl = C6GL.A0i;
                        new C271918d(49739);
                        C6H2 c6h2 = C6H2.A00;
                    }
                };
            case 335:
                return new C94D() { // from class: X.6H3
                    {
                        C6GL c6gl = C6GL.A0j;
                        new C271918d(49740);
                        C6H2 c6h2 = C6H2.A00;
                    }
                };
            case 336:
                return new C94D() { // from class: X.6H4
                    {
                        C6GL c6gl = C6GL.A0d;
                        new C271918d(49738);
                        new C271918d(66579);
                    }
                };
            case 337:
                return new C94D() { // from class: X.6H5
                    {
                        C6GL c6gl = C6GL.A0h;
                        new C271918d(49737);
                        C6H2 c6h2 = C6H2.A00;
                    }
                };
            case 338:
                return new C6H6(C6GL.A0A, new C271918d((InterfaceC76673fl) null, 101103), new C271918d((InterfaceC76673fl) null, 66555), !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585236409L));
            case 339:
                return new C6H9(C6GL.A0L, new C271918d((InterfaceC76673fl) null, 49741), new C271918d((InterfaceC76673fl) null, 66556));
            case 340:
                return new C94D() { // from class: X.6HA
                    {
                        C6GL c6gl = C6GL.A0q;
                        new C271918d(114778);
                        new C271918d(66557);
                    }
                };
            case 341:
                return new C94D() { // from class: X.6HB
                    {
                        C6GL c6gl = C6GL.A0o;
                        new C271918d(114778);
                        new C271918d(66557);
                    }
                };
            case 342:
                return new C133746Pz((Context) obj);
            default:
                return A04(obj, c45u, i2, i);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0d9e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(int i, int i2, C45U c45u, Object obj) {
        int i3;
        String str;
        switch (i) {
            case 3:
                return new C94944cT();
            case 4:
                return new C95194cy(c45u);
            case 6:
                return C96754g1.A00(c45u);
            case 16:
                return new C99834lM();
            case 53:
                return new C105104wU();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return new C1079655a();
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C113125Sf c113125Sf = new C113125Sf(fbUserSession);
                c113125Sf.A04 = C271918d.A00(66525);
                c113125Sf.A02 = AbstractC93744aC.A0I(49497);
                c113125Sf.A01 = C271818c.A00(284);
                c113125Sf.A03 = C271818c.A00(67853);
                c113125Sf.A00 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c113125Sf;
            case 128:
                final FbUserSession fbUserSession2 = (FbUserSession) obj;
                return new AbstractMsysMessagesCollectionTranslator(fbUserSession2) { // from class: X.5Sw
                    public final C0M4 A00;
                    public final FbUserSession A01;
                    public final C0M4 A02;
                    public final C0M4 A03;

                    {
                        super(fbUserSession2);
                        this.A03 = new C271918d(66525);
                        this.A02 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49497);
                        this.A00 = new C271818c(284);
                        this.A01 = fbUserSession2;
                    }

                    public static int A00(Integer num) {
                        int iIntValue = num.intValue();
                        int i4 = 1;
                        if (iIntValue == 1) {
                            return 2;
                        }
                        if (iIntValue != 2) {
                            if (iIntValue == 3) {
                                return 3;
                            }
                            if (iIntValue != 4) {
                                if (iIntValue == 6) {
                                    return 2;
                                }
                                i4 = 16;
                                if (iIntValue != 16) {
                                    switch (iIntValue) {
                                        case 9:
                                            break;
                                        case 10:
                                            return 5;
                                        case 11:
                                            return 2;
                                        case 12:
                                            break;
                                        default:
                                            return 0;
                                    }
                                }
                            }
                            return i4;
                        }
                        return 4;
                    }

                    public static InterfaceC165277nf A01(C130766Df c130766Df) {
                        return c130766Df.BPU().AgD().A0E().A0H();
                    }

                    public static String A02(C130766Df c130766Df) {
                        C9DX c9dxA0D;
                        C9DW c9dwA0D;
                        C153777Gq c153777GqA0D;
                        if (c130766Df.BPU() == null || c130766Df.BPU().AgD() == null || c130766Df.BPU().AgD().A0E() == null || c130766Df.BPU().AgD().A0E().A0H() == null || A01(c130766Df) == null || A01(c130766Df).AAJ() == null || A01(c130766Df).AAJ().A0D() == null) {
                            return null;
                        }
                        C9DC c9dcA0D = A01(c130766Df).AAJ().A0D();
                        C24750yX.A0G(c9dcA0D, 0);
                        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) AbstractC12100Xa.A0V(c9dcA0D.A07("sections", C9DB.class));
                        if (abstractC187648sH == null || (c9dxA0D = new C9DY(abstractC187648sH.A00).A0D()) == null || (c9dwA0D = c9dxA0D.A0D()) == null || (c153777GqA0D = c9dwA0D.A0D()) == null || AbstractC93754aD.A01(c153777GqA0D) != -1802682238) {
                            return null;
                        }
                        return new C03L("(\\{\\{/?)\\w+(\\}\\})").A01(new C7ED(c153777GqA0D.A00).A0B("text"), "").toString();
                    }

                    @Override // com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator
                    public void A09(C5QF c5qf, C112385Of c112385Of, int i4) {
                        boolean z;
                        C130766Df orcaTempMessageAttachmentListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageList(c112385Of, i4);
                        if (orcaTempMessageAttachmentListFromOrcaTempMessageList == null || orcaTempMessageAttachmentListFromOrcaTempMessageList.mResultSet.getCount() == 0) {
                            return;
                        }
                        if (orcaTempMessageAttachmentListFromOrcaTempMessageList.AZp(0) != 7) {
                            ((MsysFacebookMessagingTempMessageAttachmentListUtil) this.A03.get()).A05(this.A01, c5qf, orcaTempMessageAttachmentListFromOrcaTempMessageList);
                            return;
                        }
                        C6S2 orcaTempMessageAttachmentItemListFromOrcaTempMessageList = ChildResultSetUtils.getOrcaTempMessageAttachmentItemListFromOrcaTempMessageList(c112385Of, i4);
                        if (orcaTempMessageAttachmentListFromOrcaTempMessageList.mResultSet.getString(0, 218) != null) {
                            ((MsysFacebookMessagingTempMessageAttachmentListUtil) this.A03.get()).A05(this.A01, c5qf, orcaTempMessageAttachmentListFromOrcaTempMessageList);
                            z = true;
                        } else if (orcaTempMessageAttachmentListFromOrcaTempMessageList.BPU() != null && A02(orcaTempMessageAttachmentListFromOrcaTempMessageList) != null) {
                            c5qf.A08 = orcaTempMessageAttachmentListFromOrcaTempMessageList.BPU();
                            C5QF.A00(c5qf, A02(orcaTempMessageAttachmentListFromOrcaTempMessageList));
                            return;
                        } else {
                            C6GM c6gmA07 = ((C138696eb) this.A02.get()).A07(orcaTempMessageAttachmentItemListFromOrcaTempMessageList, orcaTempMessageAttachmentListFromOrcaTempMessageList);
                            c5qf.A02(c6gmA07);
                            z = !c6gmA07.getBooleanValue(105921034);
                        }
                        c5qf.A2D = z;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x013b  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x0196  */
                    @Override // com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void A0A(C8WK c8wk, C112385Of c112385Of, String str2, int i4) {
                        C54982cl c54982cl;
                        boolean z;
                        CQLResultSet cQLResultSet = null;
                        Integer numB9x = c112385Of.B9x(i4);
                        String strBA3 = c112385Of.BA3(i4);
                        C0M4 c0m4 = this.A00;
                        String strA04 = ((C0C9) c0m4.get()).A04(c112385Of.B9y(i4), c112385Of.BA1(i4), c112385Of.BA2(i4), false);
                        if (numB9x == null) {
                            c54982cl = new C54982cl("tempReplyAttachmentIdStr", str2);
                            c54982cl.A04 = EnumC55002cn.VIDEO;
                        } else {
                            int iIntValue = numB9x.intValue();
                            if (iIntValue == 4) {
                                ChildResultSetUtils childResultSetUtils = ChildResultSetUtils.sInstance;
                                CQLResultSet cQLResultSet2 = c112385Of.mResultSet;
                                CQLResultSet cQLResultSetA02 = cQLResultSet2 instanceof JQLResultSet ? ((JQLResultSet) cQLResultSet2).A02("attachments", i4) : ChildResultSetUtils.getOrcaTempMessageAttachmentListFromOrcaTempMessageListNative((CQLResultSetImpl) cQLResultSet2, i4);
                                z = false;
                                if (cQLResultSetA02 != null) {
                                    z = true;
                                    cQLResultSet = cQLResultSetA02;
                                }
                            } else {
                                z = false;
                                if (iIntValue == 16) {
                                    c54982cl = MsysFacebookMessagingTempMessageAttachmentListUtil.A00(false, false, false, c112385Of.BA0(i4), c112385Of.B9z(i4), null, null, null, null, null, null, null, String.valueOf(c112385Of.B9w(i4)), str2, null, strBA3, strA04, null, null, null, null, null, null, null, null, null, null, null, null, null, String.valueOf(c112385Of.B9v(i4)), null, null, A00(numB9x));
                                }
                            }
                            if (strA04 != null) {
                                if (iIntValue == 4 && z && cQLResultSet.getCount() > 0) {
                                    int iA00 = A00(numB9x);
                                    String string = cQLResultSet.getString(0, 9);
                                    String string2 = cQLResultSet.getString(0, 1);
                                    String string3 = cQLResultSet.getString(0, 11);
                                    Long nullableLong = cQLResultSet.getNullableLong(0, 12);
                                    String string4 = cQLResultSet.getString(0, 21);
                                    String string5 = cQLResultSet.getString(0, 25);
                                    String string6 = cQLResultSet.getString(0, 29);
                                    String strA042 = ((C0C9) c0m4.get()).A04(cQLResultSet.getNullableLong(0, 28), cQLResultSet.getString(0, 26), cQLResultSet.getString(0, 27), false);
                                    Integer nullableInteger = cQLResultSet.getNullableInteger(0, 33);
                                    Integer nullableInteger2 = cQLResultSet.getNullableInteger(0, 34);
                                    String string7 = cQLResultSet.getString(0, 30);
                                    Long nullableLong2 = cQLResultSet.getNullableLong(0, 22);
                                    String string8 = cQLResultSet.getString(0, 188);
                                    Integer nullableInteger3 = cQLResultSet.getNullableInteger(0, 189);
                                    Long nullableLong3 = cQLResultSet.getNullableLong(0, 213);
                                    String string9 = cQLResultSet.getString(0, 208);
                                    String string10 = cQLResultSet.getString(0, 209);
                                    String string11 = cQLResultSet.getString(0, 210);
                                    String string12 = cQLResultSet.getString(0, 211);
                                    String string13 = cQLResultSet.getString(0, 212);
                                    c54982cl = MsysFacebookMessagingTempMessageAttachmentListUtil.A00(false, false, cQLResultSet.getNullableBoolean(0, 221), nullableInteger, nullableInteger2, nullableInteger3, null, nullableLong, nullableLong2, nullableLong3, cQLResultSet.getNullableLong(0, 145), cQLResultSet.getNullableLong(0, 157), string, string2, string3, string4, strA04, string5, string6, strA042, string7, string8, string9, string10, string11, string12, string13, cQLResultSet.getString(0, 92), cQLResultSet.getString(0, 93), cQLResultSet.getString(0, 8), null, null, cQLResultSet.getString(0, 218), iA00);
                                }
                            }
                        }
                        c8wk.A07 = ImmutableList.m411of((Object) new Attachment(c54982cl));
                    }
                };
            case 168:
                return new C6JC();
            case 400:
                return new BatteryMetricsController();
            case 401:
                return new C95074ch();
            case 402:
                return new BatteryMetricsReporter();
            case 403:
                return new L7A() { // from class: X.4cl
                    {
                        C271818c.A00(9);
                        C271818c.A00(16711);
                    }

                    @Override // p000X.L7A
                    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj2) {
                        long j;
                        int i4;
                        C461020s c461020s = (C461020s) obj2;
                        if (intent == null || !"com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP".equals(intent.getAction())) {
                            j = AbstractC93734aB.A0O(c461020s.A01).A0h;
                            i4 = 2;
                        } else {
                            j = AbstractC93734aB.A0O(c461020s.A01).A0c;
                            i4 = 0;
                        }
                        C461020s.A00(c461020s, i4, j);
                    }
                };
            case 404:
                return new C3HA();
            case 405:
                return AbstractC95184cx.A00(C0RG.A1G);
            case 406:
                return AbstractC95184cx.A00(C0RG.A00);
            case 407:
                return AbstractC95184cx.A00(C0RG.A01);
            case 408:
                return AbstractC95184cx.A00(C0RG.A0j);
            case 409:
                return AbstractC95184cx.A00(C0RG.A0u);
            case 410:
                return new C95824eE();
            case 411:
                return new NavigationLoggerChatHeadCoreController();
            case 412:
                return new C96344fG();
            case 413:
                return new PrivacyFlowTriggerAppJob();
            case 414:
                C96464fU c96464fU = new C96464fU();
                c96464fU.A00 = FbInjector.A00();
                c96464fU.A02 = AbstractC93744aC.A0H();
                c96464fU.A03 = AbstractC93744aC.A0F();
                c96464fU.A01 = (FbUserSession) obj;
                return c96464fU;
            case 415:
                return new C96474fV();
            case 416:
                return new SyncInitializer();
            case 417:
                return new C96534fd();
            case 418:
                return new C96544ff();
            case 419:
                return new C96554fg();
            case 420:
                return new C96564fh();
            case 421:
                return new C96624fn();
            case 422:
                return new ResourceManager();
            case 423:
                return new ResourceMonitor();
            case 424:
                return new C96864gE();
            case 425:
                return new C97004gW();
            case 426:
                return new C97014gX();
            case 427:
                return new C97064gc();
            case 428:
                return new C97164gm();
            case 429:
                return new C97314h2();
            case 430:
                return new C97344h5();
            case 431:
                return new C99084k1();
            case 432:
                return new C99094k2();
            case 433:
                return new ClientPeriodicEventReporterManager();
            case 434:
                return new C99124k7();
            case 435:
                return new C99144kA();
            case 436:
                return new InterfaceC76633fh() { // from class: X.4kB
                    public String A00;
                    public final ActivityManager A01;
                    public final Context A02;
                    public final PackageManager A03;
                    public final NetworkInfo A04;
                    public final WifiManager A05;
                    public final PowerManager A06;
                    public final TelephonyManager A07;
                    public final DeviceInfoHelper A08;
                    public final C99164kC A09;
                    public final ChipsetInfoUtil A0A;
                    public final C27851Bg A0B;
                    public final C45661za A0C;
                    public final C30841Pv A0D;
                    public final C28601Fl A0E;
                    public final C0M4 A0F;
                    public final C0M4 A0G;
                    public final C0M4 A0H;
                    public final C0M4 A0I;
                    public final C0M4 A0J;
                    public final C0M4 A0K;
                    public final C0M4 A0L;
                    public final C0M4 A0M;
                    public final C0M4 A0N;
                    public final C4Cr A0O;
                    public final C99214kJ A0P;
                    public final String A0Q;
                    public final Set A0R;
                    public final Set A0S;
                    public final Context A0T;

                    {
                        Context contextA00 = FbInjector.A00();
                        this.A02 = contextA00;
                        this.A0I = AbstractC93744aC.A0F();
                        this.A03 = (PackageManager) C272118f.A01(131194);
                        Context contextA002 = FbInjector.A00();
                        this.A0T = contextA002;
                        this.A01 = (ActivityManager) C28231Dh.A01(contextA002, 131196);
                        this.A06 = (PowerManager) C28231Dh.A01(contextA002, 131204);
                        this.A07 = (TelephonyManager) C28231Dh.A01(contextA002, 131203);
                        this.A09 = (C99164kC) AbstractC272018e.A05(49589);
                        this.A05 = (WifiManager) C28231Dh.A01(contextA002, 132496);
                        this.A0B = (C27851Bg) C272118f.A01(131228);
                        this.A0A = (ChipsetInfoUtil) C272118f.A01(132748);
                        this.A0F = C271918d.A00(114784);
                        this.A0R = C272118f.A02(348);
                        this.A0S = AbstractC272018e.A0A(357);
                        this.A0Q = (String) C272118f.A01(131198);
                        this.A0O = (C4Cr) C272118f.A01(82125);
                        this.A08 = (DeviceInfoHelper) C272118f.A01(49590);
                        this.A0H = AbstractC93744aC.A0G();
                        this.A0P = (C99214kJ) C272118f.A01(131236);
                        this.A0E = (C28601Fl) C272118f.A01(65567);
                        this.A0C = (C45661za) C272118f.A01(16709);
                        this.A0M = C273518x.A00(131090);
                        this.A04 = (NetworkInfo) AbstractC272018e.A05(131206);
                        this.A0D = (C30841Pv) C272118f.A01(65570);
                        this.A0N = C271818c.A00(114698);
                        this.A0L = new C27801Bb(contextA002, 131207);
                        this.A0G = C271918d.A00(131245);
                        this.A0K = C271918d.A00(99099);
                        this.A0J = new C27801Bb(contextA00, 49242);
                    }

                    private C7QS A00(List list) throws PackageManager.NameNotFoundException {
                        Integer num;
                        String strA0h;
                        int i4;
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                num = C0RG.A0N;
                                strA0h = "";
                                i4 = -1;
                                break;
                            }
                            strA0h = AnonymousClass001.A0h(it);
                            try {
                                PackageManager packageManager = this.A03;
                                PackageInfo packageInfo = packageManager.getPackageInfo(strA0h, 64);
                                num = !packageManager.getApplicationInfo(strA0h, 0).enabled ? C0RG.A01 : C0RG.A00;
                                i4 = packageInfo.versionCode;
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                        }
                        C7QS c7qs = new C7QS();
                        c7qs.A02 = strA0h;
                        c7qs.A00 = i4;
                        c7qs.A01 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c7qs;
                    }

                    public static String A01(Integer num) {
                        int i4;
                        switch (num.intValue()) {
                            case 1:
                                return AbstractC44809L6o.A00(35);
                            case 2:
                                i4 = 836;
                                break;
                            case 3:
                                i4 = 837;
                                break;
                            default:
                                return "SERVICE_ENABLED";
                        }
                        return C18M.A00(i4);
                    }

                    public static String A02(String str2) throws Throwable {
                        FileReader fileReader;
                        String strA00 = C18M.A00(710);
                        String strA002 = C18M.A00(703);
                        String line = null;
                        try {
                            fileReader = new FileReader(str2);
                            try {
                                line = new BufferedReader(fileReader, 128).readLine();
                            } catch (IOException unused) {
                                if (fileReader == null) {
                                    return line;
                                }
                                fileReader.close();
                                return line;
                            } catch (Throwable th) {
                                th = th;
                                if (fileReader != null) {
                                    try {
                                        fileReader.close();
                                        throw th;
                                    } catch (IOException e) {
                                        C18960nH.A0M(strA002, strA00, e, str2);
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            fileReader = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileReader = null;
                        }
                        try {
                            fileReader.close();
                            return line;
                        } catch (IOException e2) {
                            C18960nH.A0M(strA002, strA00, e2, str2);
                            return line;
                        }
                    }

                    public static void A03(C2R7 c2r7, C27851Bg c27851Bg, String str2, String str3) throws Throwable {
                        c2r7.A0E(str2, str3);
                        if (c27851Bg.A0K) {
                            return;
                        }
                        C27851Bg.A04(c27851Bg);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:246:0x0920, code lost:
                    
                        if (r1 != 0) goto L247;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:193:0x0872  */
                    /* JADX WARN: Removed duplicated region for block: B:198:0x0887  */
                    /* JADX WARN: Removed duplicated region for block: B:217:0x08e6 A[Catch: IOException -> 0x08f8, 5K4 -> 0x08fb, UnsupportedEncodingException -> 0x08fd, ZipFormatException -> 0x08ff, V2SignatureNotFoundException -> 0x0901, all -> 0x0ab2, TryCatch #18 {5K4 -> 0x08fb, UnsupportedEncodingException -> 0x08fd, IOException -> 0x08f8, V2SignatureNotFoundException -> 0x0901, ZipFormatException -> 0x08ff, all -> 0x0ab2, blocks: (B:207:0x08ae, B:209:0x08cb, B:210:0x08cf, B:212:0x08d5, B:214:0x08db, B:215:0x08df, B:217:0x08e6, B:220:0x08ef), top: B:342:0x08ae }] */
                    /* JADX WARN: Removed duplicated region for block: B:271:0x0986 A[Catch: Exception -> 0x09ac, TryCatch #3 {Exception -> 0x09ac, blocks: (B:269:0x0974, B:271:0x0986, B:274:0x098b, B:276:0x0990, B:278:0x099a, B:279:0x09a2), top: B:314:0x0974 }] */
                    /* JADX WARN: Removed duplicated region for block: B:276:0x0990 A[Catch: Exception -> 0x09ac, TRY_LEAVE, TryCatch #3 {Exception -> 0x09ac, blocks: (B:269:0x0974, B:271:0x0986, B:274:0x098b, B:276:0x0990, B:278:0x099a, B:279:0x09a2), top: B:314:0x0974 }] */
                    /* JADX WARN: Removed duplicated region for block: B:285:0x09e3 A[LOOP:5: B:283:0x09dd->B:285:0x09e3, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:289:0x09f7 A[LOOP:6: B:287:0x09f1->B:289:0x09f7, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:292:0x0a10  */
                    /* JADX WARN: Removed duplicated region for block: B:355:0x09a2 A[EDGE_INSN: B:355:0x09a2->B:279:0x09a2 BREAK  A[LOOP:4: B:274:0x098b->B:278:0x099a], SYNTHETIC] */
                    /* JADX WARN: Type inference failed for: r1v112, types: [boolean] */
                    /* JADX WARN: Type inference failed for: r1v113 */
                    /* JADX WARN: Type inference failed for: r1v114 */
                    /* JADX WARN: Type inference failed for: r1v115 */
                    /* JADX WARN: Type inference failed for: r1v116 */
                    /* JADX WARN: Type inference failed for: r1v117 */
                    /* JADX WARN: Type inference failed for: r1v118 */
                    /* JADX WARN: Type inference failed for: r1v119, types: [java.io.RandomAccessFile] */
                    /* JADX WARN: Type inference failed for: r1v120 */
                    /* JADX WARN: Type inference failed for: r1v121 */
                    /* JADX WARN: Type inference failed for: r1v122 */
                    /* JADX WARN: Type inference failed for: r1v123 */
                    /* JADX WARN: Type inference failed for: r1v124 */
                    /* JADX WARN: Type inference failed for: r1v125 */
                    /* JADX WARN: Type inference failed for: r1v126 */
                    /* JADX WARN: Type inference failed for: r1v127 */
                    /* JADX WARN: Type inference failed for: r1v133, types: [java.io.RandomAccessFile] */
                    /* JADX WARN: Type inference failed for: r1v134 */
                    /* JADX WARN: Type inference failed for: r1v135 */
                    /* JADX WARN: Type inference failed for: r1v172 */
                    /* JADX WARN: Type inference failed for: r1v173 */
                    /* JADX WARN: Type inference failed for: r1v174 */
                    /* JADX WARN: Type inference failed for: r1v175 */
                    /* JADX WARN: Type inference failed for: r1v176 */
                    /* JADX WARN: Type inference failed for: r1v177 */
                    /* JADX WARN: Type inference failed for: r1v181 */
                    /* JADX WARN: Type inference failed for: r1v182 */
                    @Override // p000X.InterfaceC161947hw
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C2R7 AVk(String str2, long j) throws Throwable {
                        boolean zA1V;
                        String str3;
                        String str4;
                        String string;
                        String deviceId;
                        C7QS c7qs;
                        String installerPackageName;
                        C28601Fl c28601Fl;
                        Iterator it;
                        Iterator it2;
                        C2L6 c2l6A0w;
                        PackageInfo packageInfoA01;
                        int i4;
                        String[] strArr;
                        Long lValueOf;
                        long jLongValue;
                        NetworkInfo networkInfo;
                        RandomAccessFile randomAccessFile;
                        List listA0x;
                        List listA0t;
                        int length;
                        PackageManager packageManager;
                        PackageInfo packageInfo;
                        C1BN.A0G(AbstractC272018e.A05(65552));
                        if (!AbstractC29281Ij.A0D(str2)) {
                            C48c c48cA0V = C18P.A0V(this.A0I);
                            C28051Cd c28051Cd = AbstractC56222fA.A05;
                            C24750yX.A0G(str2, 0);
                            c48cA0V.Co4(C18O.A0K(AbstractC56222fA.A0A, str2));
                            c48cA0V.commit();
                        }
                        C2R7 c2r7A01 = this.A08.A01(str2, j);
                        c2r7A01.A0E("supported_fb4a_locales", TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, this.A0O.A00().toArray()));
                        Context context = this.A02;
                        DisplayMetrics displayMetricsA08 = C18O.A08(context);
                        Point point = new Point();
                        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
                        Iterator it3 = this.A0R.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC161957hx) it3.next()).Cjw(c2r7A01);
                        }
                        Iterator it4 = this.A0S.iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC161957hx) it4.next()).Cjw(c2r7A01);
                        }
                        c2r7A01.A0E("cpu_abi", Build.CPU_ABI);
                        c2r7A01.A0E("cpu_abi2", Build.CPU_ABI2);
                        C27851Bg c27851Bg = this.A0B;
                        int iMax = c27851Bg.A02;
                        if (iMax == 0) {
                            iMax = Math.max(Runtime.getRuntime().availableProcessors(), 1);
                            c27851Bg.A02 = iMax;
                        }
                        c2r7A01.A0C("unreliable_core_count", iMax);
                        c2r7A01.A0C("reliable_core_count", c27851Bg.A08());
                        if (c27851Bg.A00 == 0) {
                            C27851Bg.A03(c27851Bg);
                        }
                        c2r7A01.A0A(Integer.valueOf(c27851Bg.A00), "cpu_max_freq");
                        if (c27851Bg.A00 == 0) {
                            C27851Bg.A03(c27851Bg);
                        }
                        if (c27851Bg.A01 != -1) {
                            if (c27851Bg.A00 == 0) {
                                C27851Bg.A03(c27851Bg);
                            }
                            c2r7A01.A0A(Integer.valueOf(c27851Bg.A01), "low_power_cpu_max_freq");
                        }
                        if (!c27851Bg.A0M) {
                            C27851Bg.A05(c27851Bg);
                        }
                        c2r7A01.A0E("cpu_proc_details", c27851Bg.A06);
                        if (!c27851Bg.A0M) {
                            C27851Bg.A05(c27851Bg);
                        }
                        c2r7A01.A0E("cpu_proc_msm_details", c27851Bg.A07);
                        if (!c27851Bg.A0M) {
                            C27851Bg.A05(c27851Bg);
                        }
                        c2r7A01.A0E("cpu_proc_model", c27851Bg.A05);
                        if (!c27851Bg.A0M) {
                            C27851Bg.A05(c27851Bg);
                        }
                        c2r7A01.A0E("cpu_proc_cpuid", c27851Bg.A03);
                        if (!c27851Bg.A0M) {
                            C27851Bg.A05(c27851Bg);
                        }
                        c2r7A01.A0E("cpu_isa_features", c27851Bg.A04);
                        A03(c2r7A01, c27851Bg, "cpu_build_board", Build.BOARD);
                        A03(c2r7A01, c27851Bg, "cpu_board_platform", c27851Bg.A09);
                        A03(c2r7A01, c27851Bg, "cpu_mediatek_platform", c27851Bg.A0F);
                        A03(c2r7A01, c27851Bg, "cpu_product_platform", c27851Bg.A0I);
                        A03(c2r7A01, c27851Bg, "cpu_boot_hardware", c27851Bg.A0A);
                        A03(c2r7A01, c27851Bg, "cpu_mtk_hardware", c27851Bg.A0G);
                        A03(c2r7A01, c27851Bg, "cpu_hardware", c27851Bg.A0D);
                        A03(c2r7A01, c27851Bg, "cpu_hardware_alter", c27851Bg.A0E);
                        A03(c2r7A01, c27851Bg, "cpu_chip_name", c27851Bg.A0B);
                        A03(c2r7A01, c27851Bg, "cpu_exynos_arch", c27851Bg.A08);
                        A03(c2r7A01, c27851Bg, "cpu_info_display", c27851Bg.A0C);
                        c2r7A01.A0E("cpu_abilist", c27851Bg.A0H);
                        c2r7A01.A0E("cpu_kernel_max", A02("/sys/devices/system/cpu/kernel_max"));
                        c2r7A01.A0E("cpu_possible", A02(AnonymousClass000.A00(271)));
                        c2r7A01.A0E("cpu_present", A02(AnonymousClass000.A00(165)));
                        c2r7A01.A0E("cpu_cache_index0", c27851Bg.A09(0));
                        c2r7A01.A0E("cpu_cache_index1", c27851Bg.A09(1));
                        c2r7A01.A0E("cpu_cache_index2", c27851Bg.A09(2));
                        c2r7A01.A0E("cpu_cache_index3", c27851Bg.A09(3));
                        c2r7A01.A0E("cpu_cache_index4", c27851Bg.A09(4));
                        c2r7A01.A0E("cpu_soc0_chip_family", A02("/sys/devices/soc0/chip_family"));
                        c2r7A01.A0E("cpu_soc0_chip_name", A02("/sys/devices/soc0/chip_name"));
                        c2r7A01.A0E("cpu_soc0_family", A02("/sys/devices/soc0/family"));
                        c2r7A01.A0E("cpu_soc0_foundry_id", A02("/sys/devices/soc0/foundry_id"));
                        c2r7A01.A0E("cpu_soc0_hw_platform", A02("/sys/devices/soc0/hw_platform"));
                        c2r7A01.A0E("cpu_soc0_machine", A02("/sys/devices/soc0/machine"));
                        c2r7A01.A0E("cpu_soc0_vendor", A02("/sys/devices/soc0/vendor"));
                        c2r7A01.A0E("cpu_soc0_nproduct_id", A02("/sys/devices/soc0/nproduct_id"));
                        c2r7A01.A0E("cpu_soc0_raw_id", A02("/sys/devices/soc0/raw_id"));
                        c2r7A01.A0E("cpu_soc0_raw_version", A02("/sys/devices/soc0/raw_version"));
                        c2r7A01.A0E("cpu_soc0_revision", A02("/sys/devices/soc0/revision"));
                        c2r7A01.A0E("cpu_soc0_soc_id", A02("/sys/devices/soc0/soc_id"));
                        try {
                            zA1V = AnonymousClass001.A1V("/dev/cpuctl/tasks");
                        } catch (Exception unused) {
                            zA1V = false;
                        }
                        c2r7A01.A0G("cgroups_supported", zA1V);
                        ChipsetInfoUtil chipsetInfoUtil = this.A0A;
                        c2r7A01.A0C("chipset_info_version", 8);
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        if (mobileConfigUnsafeContext.Ac4(36314511129125397L)) {
                            C2R7.A03(c2r7A01, chipsetInfoUtil.getOpenGLInfo(), false);
                        }
                        if (mobileConfigUnsafeContext.Ac4(36314511129059860L)) {
                            C2R7.A03(c2r7A01, chipsetInfoUtil.getOpenCLInfo(), false);
                        }
                        if (mobileConfigUnsafeContext.Ac4(36314511129190934L)) {
                            C2R7.A03(c2r7A01, chipsetInfoUtil.getVulkanInfo(), false);
                        }
                        if (mobileConfigUnsafeContext.Ac4(36314511128928786L)) {
                            C2R7.A03(c2r7A01, chipsetInfoUtil.getCpuinfoInfo(), false);
                        }
                        if (mobileConfigUnsafeContext.Ac4(36314511128994323L)) {
                            C2R7.A03(c2r7A01, chipsetInfoUtil.getIsaInfo(), false);
                        }
                        if (mobileConfigUnsafeContext.Ac4(2342157520342426129L)) {
                            C0M4 c0m4 = this.A0L;
                            List<Sensor> sensorList = ((SensorManager) c0m4.get()).getSensorList(1);
                            if (sensorList != null) {
                                c2r7A01.A0C("accelerometers_count", sensorList.size());
                            }
                            Sensor defaultSensor = ((SensorManager) c0m4.get()).getDefaultSensor(1);
                            if (defaultSensor != null) {
                                c2r7A01.A0E("accelerometer_name", defaultSensor.getName());
                                c2r7A01.A0E("accelerometer_vendor", defaultSensor.getVendor());
                                c2r7A01.A0C("accelerometer_version", defaultSensor.getVersion());
                                c2r7A01.A0B("accelerometer_resolution", defaultSensor.getResolution());
                                c2r7A01.A0C("accelerometer_min_delay", defaultSensor.getMinDelay());
                                c2r7A01.A0B("accelerometer_max_range", defaultSensor.getMaximumRange());
                            }
                            Sensor defaultSensor2 = ((SensorManager) c0m4.get()).getDefaultSensor(4);
                            if (defaultSensor2 != null) {
                                c2r7A01.A0E("gyroscope_name", defaultSensor2.getName());
                                c2r7A01.A0E("gyroscope_vendor", defaultSensor2.getVendor());
                            }
                        }
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            c2r7A01.A0G("is_debuggable", true);
                        }
                        try {
                            PackageInfo packageInfo2 = this.A03.getPackageInfo(this.A0Q, 0);
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CrashTimeDataCollectorHelper.TIME_STAMP_FORMAT, Locale.US);
                            str4 = simpleDateFormat.format(new Date(packageInfo2.firstInstallTime));
                            str3 = simpleDateFormat.format(new Date(packageInfo2.lastUpdateTime));
                            try {
                                String str5 = (String) Class.forName(AnonymousClass000.A00(200)).getMethod(AnonymousClass000.A00(235), null).invoke(null, null);
                                if (str5 != null && (packageManager = context.getPackageManager()) != null && (packageInfo = packageManager.getPackageInfo(str5, 0)) != null) {
                                    c2r7A01.A0E("webview_package", packageInfo.packageName);
                                    String str6 = packageInfo.versionName;
                                    if (str6 != null) {
                                        c2r7A01.A0E(AnonymousClass000.A00(267), str6);
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                            }
                        } catch (PackageManager.NameNotFoundException unused3) {
                            str3 = XplatRemoteAsset.UNKNOWN;
                            str4 = str3;
                        }
                        c2r7A01.A0E(C18M.A00(433), str4);
                        c2r7A01.A0E(C18M.A00(1454), str3);
                        if (((FbUserSessionImpl) AbstractC93754aD.A0L()).A04) {
                            c2r7A01.A0E("default_input_method", "LOGGED_OUT");
                            c2r7A01.A0E("keyboard_locales", "LOGGED_OUT");
                        } else {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            try {
                                string = Settings.Secure.getString(context.getContentResolver(), "default_input_method");
                            } catch (Exception e) {
                                C18N.A0I(this.A0H).DBT("fb4a_device_info_input_methods_error", e);
                                string = XplatRemoteAsset.UNKNOWN;
                            }
                            c2r7A01.A0E("default_input_method", string);
                            try {
                                InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
                                Preconditions.checkNotNull(inputMethodManager);
                                for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
                                    for (InputMethodSubtype inputMethodSubtype : inputMethodManager.getEnabledInputMethodSubtypeList(inputMethodInfo, true)) {
                                        if (inputMethodSubtype.getMode().equals("keyboard")) {
                                            String locale = inputMethodSubtype.getLocale();
                                            if (mapA0w.containsKey(locale)) {
                                                mapA0w.put(locale, AbstractC10760Rg.A0k(AbstractC93734aB.A17(locale, mapA0w), ";", inputMethodInfo.getId()));
                                            } else {
                                                mapA0w.put(locale, inputMethodInfo.getId());
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                mapA0w.clear();
                                C18N.A0I(this.A0H).DBT("fb4a_device_info_keyboard_locales_error", e2);
                            }
                            c2r7A01.A0A(mapA0w, "keyboard_locales");
                        }
                        PackageManager packageManager2 = this.A03;
                        if (packageManager2.checkPermission("android.permission.READ_PHONE_STATE", context.getPackageName()) == 0) {
                            c2r7A01.A0E("GID1", this.A07.getGroupIdLevel1());
                        }
                        c2r7A01.A0B("density", displayMetricsA08.density);
                        c2r7A01.A0C(C18M.A00(22), point.x);
                        c2r7A01.A0C(C18M.A00(34), point.y);
                        c2r7A01.A0G("front_camera", packageManager2.hasSystemFeature(AbstractC50862Ofx.A00(65)));
                        c2r7A01.A0G("rear_camera", packageManager2.hasSystemFeature(AbstractC50862Ofx.A00(64)));
                        c2r7A01.A0E("allows_non_market_installs", Settings.Secure.getString(context.getContentResolver(), "install_non_market_apps"));
                        c2r7A01.A0E("android_id", Settings.Secure.getString(context.getContentResolver(), "android_id"));
                        C51Y c51y = (C51Y) this.A0J.get();
                        C51Y.A03(c51y);
                        if (c51y.A04.A08("android.permission.READ_PHONE_STATE")) {
                            try {
                                deviceId = c51y.A02.A00.getDeviceId();
                            } catch (SecurityException unused4) {
                                deviceId = null;
                            }
                        } else {
                            deviceId = null;
                        }
                        c2r7A01.A0E("hardware_id", deviceId);
                        ActivityManager activityManager = this.A01;
                        ConfigurationInfo deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo();
                        if (deviceConfigurationInfo != null) {
                            c2r7A01.A0C(AnonymousClass000.A00(254), deviceConfigurationInfo.reqGlEsVersion);
                        }
                        c2r7A01.A0G(C18M.A00(463), activityManager.isBackgroundRestricted());
                        PowerManager powerManager = this.A06;
                        c2r7A01.A0G("is_battery_optimized", !powerManager.isIgnoringBatteryOptimizations(context.getPackageName()));
                        c2r7A01.A0G("is_power_save_mode", powerManager.isPowerSaveMode());
                        String strA0V = "NA";
                        UsageStatsManager usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
                        if (usageStatsManager != null) {
                            int appStandbyBucket = usageStatsManager.getAppStandbyBucket();
                            strA0V = appStandbyBucket != 10 ? appStandbyBucket != 20 ? appStandbyBucket != 30 ? appStandbyBucket != 40 ? appStandbyBucket != 45 ? AbstractC10760Rg.A0V("STANDBY_BUCKET_UNKNOWN_", appStandbyBucket) : "STANDBY_BUCKET_RESTRICTED" : "STANDBY_BUCKET_RARE" : "STANDBY_BUCKET_FREQUENT" : "STANDBY_BUCKET_WORKING_SET" : "STANDBY_BUCKET_ACTIVE";
                        }
                        c2r7A01.A0E(C18M.A00(948), strA0V);
                        try {
                            WifiManager wifiManager = this.A05;
                            Method declaredMethod = wifiManager.getClass().getDeclaredMethod("isWifiApEnabled", null);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(wifiManager, null);
                            c2r7A01.A0G("wifi_hotspot_supported", true);
                        } catch (Throwable unused5) {
                            c2r7A01.A0G("wifi_hotspot_supported", false);
                        }
                        try {
                            packageManager2.getPackageInfo("com.android.vending", 64);
                            c7qs = A00(AbstractC29301Ir.A03(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE));
                        } catch (PackageManager.NameNotFoundException unused6) {
                            Integer num = C0RG.A0N;
                            c7qs = new C7QS();
                            c7qs.A02 = "com.android.vending";
                            c7qs.A00 = -1;
                            c7qs.A01 = num;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        c2r7A01.A0E("google_play_services_installation", A01(c7qs.A01));
                        c2r7A01.A0C("google_play_services_version", c7qs.A00);
                        C38941mF c38941mF = C38941mF.A00;
                        C77173i9 c77173i9 = new C77173i9(c38941mF);
                        Iterator it5 = Arrays.asList("com.android.vending", "com.google.market", "com.google.android.finsky").iterator();
                        while (it5.hasNext()) {
                            C7QS c7qsA00 = A00(AbstractC93744aC.A0y(AnonymousClass001.A0h(it5)));
                            if (c7qsA00.A01 != C0RG.A0N) {
                                C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                                c2l6A0w2.A0r("package_name", c7qsA00.A02);
                                c2l6A0w2.A0n(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, c7qsA00.A00);
                                c2l6A0w2.A0r("installation_status", A01(c7qsA00.A01));
                                c77173i9.A0h(c2l6A0w2);
                            }
                        }
                        c2r7A01.A09(c77173i9, "google_play_store");
                        C7QS c7qsA002 = A00(AbstractC93744aC.A0y("com.google.android.gsf"));
                        C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
                        c2l6A0w3.A0r("package_name", c7qsA002.A02);
                        c2l6A0w3.A0n(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, c7qsA002.A00);
                        c2l6A0w3.A0r("installation_status", A01(c7qsA002.A01));
                        c2r7A01.A09(c2l6A0w3, "gsf_installation_status");
                        if (context.checkCallingOrSelfPermission("android.permission.GET_ACCOUNTS") == 0) {
                            List listA01 = LFt.A01(AnonymousClass391.A01, (LFt) this.A0F.get(), null, false);
                            c2r7A01.A0C("google_accounts", ((Account[]) listA01.toArray(new Account[listA01.size()])).length);
                        }
                        if (!((FbUserSessionImpl) AbstractC93754aD.A0L()).A04) {
                            c2r7A01.A0E("google_advertiser_id", ((C48281MyY) this.A0G.get()).A00());
                        }
                        String strA04 = this.A0D.A04(C1QL.A0b);
                        String strA03 = ((C30851Pw) this.A0N.get()).A03();
                        if (strA04 != null) {
                            c2r7A01.A0E("family_device_id", strA04);
                        }
                        c2r7A01.A0E(ECE.A00(50), strA03);
                        try {
                            installerPackageName = packageManager2.getInstallerPackageName(this.A0Q);
                            if (installerPackageName == null) {
                                installerPackageName = "";
                            }
                            C0M4 c0m42 = this.A0I;
                            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
                            C28051Cd c28051Cd2 = AbstractC56222fA.A0B;
                            if (!fbSharedPreferencesA0Q.BRj(c28051Cd2)) {
                                C48c c48cA0V2 = C18P.A0V(c0m42);
                                c48cA0V2.CkF(c28051Cd2, installerPackageName);
                                c48cA0V2.commit();
                            }
                        } catch (IllegalArgumentException unused7) {
                            installerPackageName = XplatRemoteAsset.UNKNOWN;
                        }
                        c2r7A01.A0E("installer", installerPackageName);
                        C0M4 c0m43 = this.A0I;
                        c2r7A01.A0E("oldest_known_installer", C18N.A0Q(c0m43).BGI(AbstractC56222fA.A0B, XplatRemoteAsset.UNKNOWN));
                        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m43);
                        C28051Cd c28051Cd3 = AbstractC56222fA.A08;
                        String strBGI = fbSharedPreferencesA0Q2.BGI(c28051Cd3, null);
                        int iA01 = BuildConstants.A01();
                        FbSharedPreferences fbSharedPreferencesA0Q3 = C18N.A0Q(c0m43);
                        C28051Cd c28051Cd4 = AbstractC56222fA.A09;
                        int iAtr = fbSharedPreferencesA0Q3.Atr(c28051Cd4, -1);
                        if (strBGI == null || iAtr != iA01) {
                            C0M4 c0m44 = this.A0M;
                            strBGI = this.A09.A03(C18N.A1X(C18N.A0N(c0m44), 18296826969000885L), C18N.A1X(C18N.A0N(c0m44), 18296826969131959L));
                            C48c c48cA0V3 = C18P.A0V(c0m43);
                            c48cA0V3.CkF(c28051Cd3, strBGI);
                            c48cA0V3.Ck8(c28051Cd4, iA01);
                            c48cA0V3.commit();
                        }
                        if (!strBGI.isEmpty()) {
                            c2r7A01.A0E(AbstractC44809L6o.A00(467), strBGI);
                        }
                        Object systemService = context.getSystemService("notification");
                        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                        c2r7A01.A0A(((NotificationManager) systemService).areNotificationsEnabled() ? TriState.YES : TriState.NO, "notifications_system_setting");
                        c2r7A01.A0C(ECE.A00(437), 1 - (C273418w.A0B(((C33984FzN) this.A0K.get()).A00).Ac7(AbstractC83223tV.A06, true) ? C0RG.A0C : C0RG.A01).intValue() != 0 ? 2 : 1);
                        String strA01 = this.A00;
                        if (strA01 == null) {
                            C0M4 c0m45 = this.A0M;
                            boolean zA1X = C18N.A1X(C18N.A0N(c0m45), 18296826969000885L);
                            C99164kC c99164kC = this.A09;
                            ?? A1X = C18N.A1X(C18N.A0N(c0m45), 18296826969131959L);
                            strA01 = C99164kC.A01(c99164kC);
                            if (strA01 == null) {
                                strA01 = "V2_NO_FILE";
                            } else if (!V2SignatureUtils.A05(strA01)) {
                                strA01 = C99164kC.A02(c99164kC, "META-INF/cid", zA1X);
                            } else if (A1X != 0) {
                                A1X = 0;
                                A1X = 0;
                                A1X = 0;
                                A1X = 0;
                                A1X = 0;
                                A1X = 0;
                                A1X = 0;
                                try {
                                    try {
                                        try {
                                            randomAccessFile = new RandomAccessFile(strA01, "r");
                                        } catch (C5K4 unused8) {
                                        } catch (UnsupportedEncodingException unused9) {
                                        } catch (IOException e3) {
                                            e = e3;
                                        } catch (V2SignatureNotFoundException unused10) {
                                        } catch (ZipFormatException unused11) {
                                        }
                                        try {
                                            ZipSection zipSectionA03 = V2SignatureUtils.A03(randomAccessFile, V2SignatureUtils.A01(randomAccessFile));
                                            C24750yX.A0F(zipSectionA03);
                                            strA01 = "V2_MALFORM_TAG";
                                            listA0x = AbstractC93744aC.A0x(C7Zg.A01(zipSectionA03), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                                        } catch (C5K4 unused12) {
                                            A1X = randomAccessFile;
                                            strA01 = "V2_UNTAGGED";
                                            if (A1X != 0) {
                                                A1X.close();
                                                A1X = A1X;
                                            }
                                            this.A00 = strA01;
                                            c2r7A01.A0E("channel_id", strA01);
                                            if (mobileConfigUnsafeContext.Ac4(36314511128666640L)) {
                                                c2r7A01.A0E(AnonymousClass000.A00(315), networkInfo.getExtraInfo());
                                            }
                                            c28601Fl = this.A0E;
                                            if (c28601Fl != null) {
                                            }
                                            c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                            packageInfoA01 = A01(context.getPackageName(), 4096);
                                            if (packageInfoA01 != null) {
                                                i4 = 0;
                                                while (true) {
                                                    strArr = packageInfoA01.requestedPermissions;
                                                    if (i4 < strArr.length) {
                                                    }
                                                    c2l6A0w.A0s(strArr[i4], AnonymousClass001.A1N(packageInfoA01.requestedPermissionsFlags[i4] & 2));
                                                    i4++;
                                                }
                                                c2r7A01.A09(c2l6A0w, AnonymousClass000.A00(143));
                                            }
                                            C112915Rb c112915RbA02 = this.A0P.A02(C0RG.A0C, false);
                                            c2r7A01.A0E("location_status", AbstractC47171Mdb.A00(c112915RbA02.A01).toLowerCase(Locale.US));
                                            C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF);
                                            it = c112915RbA02.A03.iterator();
                                            while (it.hasNext()) {
                                            }
                                            it2 = c112915RbA02.A02.iterator();
                                            while (it2.hasNext()) {
                                            }
                                            c2r7A01.A09(c2l6A0w4, "location_providers");
                                            if (mobileConfigUnsafeContext.Ac4(36314511129322007L)) {
                                            }
                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                            C05E c05eA01 = C05E.A01();
                                            c05eA01.A08();
                                            long jA07 = c05eA01.A07(C0RG.A00);
                                            long jA06 = c05eA01.A06();
                                            Long lValueOf2 = Long.valueOf(jA07);
                                            mapA0w2.put("device_free_space", lValueOf2);
                                            mapA0w2.put("device_available_space", lValueOf2);
                                            AbstractC93734aB.A1T("device_total_space", mapA0w2, jA06);
                                            C2R7.A03(c2r7A01, mapA0w2, false);
                                            c2r7A01.A0G("android_one", packageManager2.hasSystemFeature("com.google.android.feature.ANDROID_ONE_EXPERIENCE"));
                                            Configuration configuration = context.getResources().getConfiguration();
                                            C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF);
                                            c2l6A0w5.A0m("font_scale", configuration.fontScale);
                                            c2r7A01.A09(c2l6A0w5, AnonymousClass000.A00(191));
                                            return c2r7A01;
                                        } catch (UnsupportedEncodingException unused13) {
                                            A1X = randomAccessFile;
                                            strA01 = "V2_ENCODE_ERROR";
                                            if (A1X != 0) {
                                                A1X.close();
                                                A1X = A1X;
                                            }
                                            this.A00 = strA01;
                                            c2r7A01.A0E("channel_id", strA01);
                                            if (mobileConfigUnsafeContext.Ac4(36314511128666640L)) {
                                            }
                                            c28601Fl = this.A0E;
                                            if (c28601Fl != null) {
                                            }
                                            c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                            packageInfoA01 = A01(context.getPackageName(), 4096);
                                            if (packageInfoA01 != null) {
                                            }
                                            C112915Rb c112915RbA022 = this.A0P.A02(C0RG.A0C, false);
                                            c2r7A01.A0E("location_status", AbstractC47171Mdb.A00(c112915RbA022.A01).toLowerCase(Locale.US));
                                            C2L6 c2l6A0w42 = AbstractC93734aB.A0w(c38941mF);
                                            it = c112915RbA022.A03.iterator();
                                            while (it.hasNext()) {
                                            }
                                            it2 = c112915RbA022.A02.iterator();
                                            while (it2.hasNext()) {
                                            }
                                            c2r7A01.A09(c2l6A0w42, "location_providers");
                                            if (mobileConfigUnsafeContext.Ac4(36314511129322007L)) {
                                            }
                                            HashMap mapA0w22 = AnonymousClass001.A0w();
                                            C05E c05eA012 = C05E.A01();
                                            c05eA012.A08();
                                            long jA072 = c05eA012.A07(C0RG.A00);
                                            long jA062 = c05eA012.A06();
                                            Long lValueOf22 = Long.valueOf(jA072);
                                            mapA0w22.put("device_free_space", lValueOf22);
                                            mapA0w22.put("device_available_space", lValueOf22);
                                            AbstractC93734aB.A1T("device_total_space", mapA0w22, jA062);
                                            C2R7.A03(c2r7A01, mapA0w22, false);
                                            c2r7A01.A0G("android_one", packageManager2.hasSystemFeature("com.google.android.feature.ANDROID_ONE_EXPERIENCE"));
                                            Configuration configuration2 = context.getResources().getConfiguration();
                                            C2L6 c2l6A0w52 = AbstractC93734aB.A0w(c38941mF);
                                            c2l6A0w52.A0m("font_scale", configuration2.fontScale);
                                            c2r7A01.A09(c2l6A0w52, AnonymousClass000.A00(191));
                                            return c2r7A01;
                                        } catch (IOException e4) {
                                            e = e4;
                                            A1X = randomAccessFile;
                                            strA01 = e instanceof FileNotFoundException ? "V2_NO_FILE" : "V2_IO_FAILED";
                                        } catch (V2SignatureNotFoundException unused14) {
                                            A1X = randomAccessFile;
                                            strA01 = "V2_SIGN_NOT_FOUND";
                                            if (A1X != 0) {
                                                A1X.close();
                                                A1X = A1X;
                                            }
                                            this.A00 = strA01;
                                            c2r7A01.A0E("channel_id", strA01);
                                            if (mobileConfigUnsafeContext.Ac4(36314511128666640L)) {
                                            }
                                            c28601Fl = this.A0E;
                                            if (c28601Fl != null) {
                                            }
                                            c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                            packageInfoA01 = A01(context.getPackageName(), 4096);
                                            if (packageInfoA01 != null) {
                                            }
                                            C112915Rb c112915RbA0222 = this.A0P.A02(C0RG.A0C, false);
                                            c2r7A01.A0E("location_status", AbstractC47171Mdb.A00(c112915RbA0222.A01).toLowerCase(Locale.US));
                                            C2L6 c2l6A0w422 = AbstractC93734aB.A0w(c38941mF);
                                            it = c112915RbA0222.A03.iterator();
                                            while (it.hasNext()) {
                                            }
                                            it2 = c112915RbA0222.A02.iterator();
                                            while (it2.hasNext()) {
                                            }
                                            c2r7A01.A09(c2l6A0w422, "location_providers");
                                            if (mobileConfigUnsafeContext.Ac4(36314511129322007L)) {
                                            }
                                            HashMap mapA0w222 = AnonymousClass001.A0w();
                                            C05E c05eA0122 = C05E.A01();
                                            c05eA0122.A08();
                                            long jA0722 = c05eA0122.A07(C0RG.A00);
                                            long jA0622 = c05eA0122.A06();
                                            Long lValueOf222 = Long.valueOf(jA0722);
                                            mapA0w222.put("device_free_space", lValueOf222);
                                            mapA0w222.put("device_available_space", lValueOf222);
                                            AbstractC93734aB.A1T("device_total_space", mapA0w222, jA0622);
                                            C2R7.A03(c2r7A01, mapA0w222, false);
                                            c2r7A01.A0G("android_one", packageManager2.hasSystemFeature("com.google.android.feature.ANDROID_ONE_EXPERIENCE"));
                                            Configuration configuration22 = context.getResources().getConfiguration();
                                            C2L6 c2l6A0w522 = AbstractC93734aB.A0w(c38941mF);
                                            c2l6A0w522.A0m("font_scale", configuration22.fontScale);
                                            c2r7A01.A09(c2l6A0w522, AnonymousClass000.A00(191));
                                            return c2r7A01;
                                        } catch (ZipFormatException unused15) {
                                            A1X = randomAccessFile;
                                            strA01 = "V2_MALFORM_ZIP_FORMAT";
                                            if (A1X != 0) {
                                                A1X.close();
                                                A1X = A1X;
                                            }
                                            this.A00 = strA01;
                                            c2r7A01.A0E("channel_id", strA01);
                                            if (mobileConfigUnsafeContext.Ac4(36314511128666640L)) {
                                            }
                                            c28601Fl = this.A0E;
                                            if (c28601Fl != null) {
                                            }
                                            c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                                            packageInfoA01 = A01(context.getPackageName(), 4096);
                                            if (packageInfoA01 != null) {
                                            }
                                            C112915Rb c112915RbA02222 = this.A0P.A02(C0RG.A0C, false);
                                            c2r7A01.A0E("location_status", AbstractC47171Mdb.A00(c112915RbA02222.A01).toLowerCase(Locale.US));
                                            C2L6 c2l6A0w4222 = AbstractC93734aB.A0w(c38941mF);
                                            it = c112915RbA02222.A03.iterator();
                                            while (it.hasNext()) {
                                            }
                                            it2 = c112915RbA02222.A02.iterator();
                                            while (it2.hasNext()) {
                                            }
                                            c2r7A01.A09(c2l6A0w4222, "location_providers");
                                            if (mobileConfigUnsafeContext.Ac4(36314511129322007L)) {
                                            }
                                            HashMap mapA0w2222 = AnonymousClass001.A0w();
                                            C05E c05eA01222 = C05E.A01();
                                            c05eA01222.A08();
                                            long jA07222 = c05eA01222.A07(C0RG.A00);
                                            long jA06222 = c05eA01222.A06();
                                            Long lValueOf2222 = Long.valueOf(jA07222);
                                            mapA0w2222.put("device_free_space", lValueOf2222);
                                            mapA0w2222.put("device_available_space", lValueOf2222);
                                            AbstractC93734aB.A1T("device_total_space", mapA0w2222, jA06222);
                                            C2R7.A03(c2r7A01, mapA0w2222, false);
                                            c2r7A01.A0G("android_one", packageManager2.hasSystemFeature("com.google.android.feature.ANDROID_ONE_EXPERIENCE"));
                                            Configuration configuration222 = context.getResources().getConfiguration();
                                            C2L6 c2l6A0w5222 = AbstractC93734aB.A0w(c38941mF);
                                            c2l6A0w5222.A0m("font_scale", configuration222.fontScale);
                                            c2r7A01.A09(c2l6A0w5222, AnonymousClass000.A00(191));
                                            return c2r7A01;
                                        } catch (Throwable th) {
                                            th = th;
                                            A1X = randomAccessFile;
                                            try {
                                                A1X.close();
                                                throw th;
                                            } catch (IOException unused16) {
                                                throw th;
                                            }
                                        }
                                        if (listA0x.isEmpty()) {
                                            listA0t = C17700kr.A00;
                                            String[] strArrA1b = C18N.A1b(listA0t, 0);
                                            length = strArrA1b.length;
                                            String[] strArr2 = strArrA1b;
                                            if (length > 0) {
                                            }
                                            randomAccessFile.close();
                                            A1X = strArr2;
                                        } else {
                                            ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                                            while (listIteratorA0z.hasPrevious()) {
                                                if (C18P.A09(listIteratorA0z) != 0) {
                                                    listA0t = C18P.A0t(listA0x, listIteratorA0z);
                                                    break;
                                                }
                                            }
                                            listA0t = C17700kr.A00;
                                            String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                                            length = strArrA1b2.length;
                                            String[] strArr22 = strArrA1b2;
                                            if (length > 0) {
                                                String str7 = strArrA1b2[0];
                                                int length2 = str7.length();
                                                strArr22 = str7;
                                                if (length2 > 0) {
                                                    strA01 = str7;
                                                    strArr22 = str7;
                                                }
                                            }
                                            randomAccessFile.close();
                                            A1X = strArr22;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (A1X == 0) {
                                            throw th;
                                        }
                                    }
                                } catch (IOException unused17) {
                                }
                            } else {
                                strA01 = C7Zg.A00(strA01);
                            }
                            this.A00 = strA01;
                        }
                        c2r7A01.A0E("channel_id", strA01);
                        if (mobileConfigUnsafeContext.Ac4(36314511128666640L) && (networkInfo = this.A04) != null) {
                            c2r7A01.A0E(AnonymousClass000.A00(315), networkInfo.getExtraInfo());
                        }
                        c28601Fl = this.A0E;
                        if (c28601Fl != null) {
                            c2r7A01.A0E("phone_id_src_app", c28601Fl.A03());
                            Object obj2 = c28601Fl.A0B;
                            synchronized (obj2) {
                                C1G8 c1g8A00 = c28601Fl.A00();
                                lValueOf = c1g8A00 != null ? Long.valueOf(c1g8A00.A00) : null;
                            }
                            c2r7A01.A0A(lValueOf, "phone_id_src_generated_ts");
                            synchronized (obj2) {
                                Long lValueOf3 = c28601Fl.A01;
                                if (lValueOf3 == null) {
                                    lValueOf3 = Long.valueOf(c28601Fl.A07.getLong("phone_id_sync_ts", 0L));
                                    c28601Fl.A01 = lValueOf3;
                                }
                                jLongValue = lValueOf3.longValue();
                            }
                            c2r7A01.A0D("phone_id_sync_ts", jLongValue);
                        }
                        try {
                            c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                            packageInfoA01 = A01(context.getPackageName(), 4096);
                            if (packageInfoA01 != null && packageInfoA01.requestedPermissionsFlags != null) {
                                i4 = 0;
                                while (true) {
                                    strArr = packageInfoA01.requestedPermissions;
                                    if (i4 < strArr.length) {
                                        break;
                                    }
                                    c2l6A0w.A0s(strArr[i4], AnonymousClass001.A1N(packageInfoA01.requestedPermissionsFlags[i4] & 2));
                                    i4++;
                                }
                                c2r7A01.A09(c2l6A0w, AnonymousClass000.A00(143));
                            }
                        } catch (Exception e5) {
                            C18N.A0I(this.A0H).DBT("android_messenger_device_info_permissions", e5);
                        }
                        C112915Rb c112915RbA022222 = this.A0P.A02(C0RG.A0C, false);
                        c2r7A01.A0E("location_status", AbstractC47171Mdb.A00(c112915RbA022222.A01).toLowerCase(Locale.US));
                        C2L6 c2l6A0w42222 = AbstractC93734aB.A0w(c38941mF);
                        it = c112915RbA022222.A03.iterator();
                        while (it.hasNext()) {
                            c2l6A0w42222.A0s(AnonymousClass001.A0h(it), true);
                        }
                        it2 = c112915RbA022222.A02.iterator();
                        while (it2.hasNext()) {
                            c2l6A0w42222.A0s(AnonymousClass001.A0h(it2), false);
                        }
                        c2r7A01.A09(c2l6A0w42222, "location_providers");
                        if (mobileConfigUnsafeContext.Ac4(36314511129322007L)) {
                            C54051Qn7 c54051Qn7 = new C54051Qn7();
                            C2L6 c2l6A0w6 = AbstractC93734aB.A0w(c38941mF);
                            Map mapA03 = C54051Qn7.A03(c54051Qn7);
                            Iterator itA0v = C18O.A0v(mapA03);
                            while (itA0v.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(itA0v);
                                c2l6A0w6.A0j((Integer) mapA03.get(strA0h), strA0h);
                            }
                            c2l6A0w6.A0n("andorid_battery", c54051Qn7.A08(context));
                            c2l6A0w6.A0n("android_cpu", c54051Qn7.A06());
                            c2l6A0w6.A0n("android_gpu", c54051Qn7.A07());
                            c2r7A01.A09(c2l6A0w6, "thermal_info");
                        }
                        HashMap mapA0w22222 = AnonymousClass001.A0w();
                        C05E c05eA012222 = C05E.A01();
                        c05eA012222.A08();
                        long jA072222 = c05eA012222.A07(C0RG.A00);
                        long jA062222 = c05eA012222.A06();
                        Long lValueOf22222 = Long.valueOf(jA072222);
                        mapA0w22222.put("device_free_space", lValueOf22222);
                        mapA0w22222.put("device_available_space", lValueOf22222);
                        AbstractC93734aB.A1T("device_total_space", mapA0w22222, jA062222);
                        C2R7.A03(c2r7A01, mapA0w22222, false);
                        c2r7A01.A0G("android_one", packageManager2.hasSystemFeature("com.google.android.feature.ANDROID_ONE_EXPERIENCE"));
                        Configuration configuration2222 = context.getResources().getConfiguration();
                        C2L6 c2l6A0w52222 = AbstractC93734aB.A0w(c38941mF);
                        c2l6A0w52222.A0m("font_scale", configuration2222.fontScale);
                        c2r7A01.A09(c2l6A0w52222, AnonymousClass000.A00(191));
                        return c2r7A01;
                    }

                    @Override // p000X.InterfaceC76633fh
                    public long AsE() {
                        C0M4 c0m4 = this.A0I;
                        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                        C28051Cd c28051Cd = AbstractC56222fA.A07;
                        if (!fbSharedPreferencesA0Q.BRj(c28051Cd)) {
                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) C1BN.A01();
                            if (!fbUserSessionImpl.A04) {
                                if (C18N.A0Q(c0m4).Ac7(C18O.A0K(AbstractC56222fA.A0A, fbUserSessionImpl.A00), false)) {
                                    return LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                }
                            }
                        }
                        FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m4);
                        AbstractC93764aE.A0i();
                        return fbSharedPreferencesA0Q2.AxM(c28051Cd, (C18N.A1X(C1CO.A08(), 36314511128470031L) ? 12 : 24) * 3600000);
                    }
                };
            case 437:
                Context context = (Context) AbstractC272018e.A06(66026);
                C24750yX.A0G(context, 1);
                C99164kC c99164kC = new C99164kC();
                c99164kC.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c99164kC;
            case 438:
                return new DeviceInfoHelper();
            case 439:
                return new InterfaceC76633fh() { // from class: X.4kK
                    public final Context A00 = FbInjector.A00();
                    public final DeviceConditionHelper A06 = (DeviceConditionHelper) C272118f.A01(16809);
                    public final C0M4 A09 = C271818c.A00(49644);
                    public final C28441Es A0A = (C28441Es) C272118f.A01(98396);
                    public final C99234kL A03 = (C99234kL) C272118f.A01(115534);
                    public final C99274kP A02 = (C99274kP) C272118f.A01(49592);
                    public final C99284kQ A01 = (C99284kQ) C272118f.A01(49503);
                    public final C86093zc A07 = (C86093zc) C272118f.A01(131129);
                    public final C0Js A05 = (C0Js) C272118f.A01(65751);
                    public final C17890lF A04 = (C17890lF) AbstractC272018e.A05(66299);
                    public final C0M4 A08 = C271818c.A00(131773);

                    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
                    /* JADX WARN: Removed duplicated region for block: B:9:0x0055  */
                    @Override // p000X.InterfaceC161947hw
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C2R7 AVk(String str2, long j) throws Settings.SettingNotFoundException {
                        Integer num;
                        String str3;
                        boolean z;
                        Optional optionalM407of;
                        Optional optionalM407of2;
                        ImmutableMap immutableMapBuild;
                        double d;
                        C2R7 c2r7 = new C2R7(C18M.A00(399));
                        c2r7.A01 = j;
                        Object obj2 = this.A08.get();
                        if (obj2 != null) {
                            c2r7.A0E("boot_id", obj2.toString());
                        }
                        C99234kL c99234kL = this.A03;
                        c2r7.A0B("battery", c99234kL.A01());
                        String strA00 = AbstractC110565Gk.A00(c99234kL.A02());
                        Locale locale = Locale.US;
                        c2r7.A0E("charge_state", strA00.toLowerCase(locale));
                        Intent intentA00 = C99234kL.A00(c99234kL);
                        if (intentA00 != null) {
                            switch (intentA00.getIntExtra("health", 1)) {
                                case 2:
                                    num = C0RG.A01;
                                    break;
                                case 3:
                                    num = C0RG.A0C;
                                    break;
                                case 4:
                                    num = C0RG.A0N;
                                    break;
                                case 5:
                                    num = C0RG.A0Y;
                                    break;
                                case 6:
                                    num = C0RG.A0j;
                                    break;
                                case 7:
                                    num = C0RG.A0u;
                                    break;
                                default:
                                    num = C0RG.A00;
                                    break;
                            }
                        }
                        switch (num.intValue()) {
                            case 0:
                                str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                break;
                            case 1:
                                str3 = "GOOD";
                                break;
                            case 2:
                                str3 = "OVERHEAT";
                                break;
                            case 3:
                                str3 = "DEAD";
                                break;
                            case 4:
                                str3 = "OVER_VOLTAGE";
                                break;
                            case 5:
                                str3 = "UNSPECIFIED_FAILURE";
                                break;
                            default:
                                str3 = "COLD";
                                break;
                        }
                        c2r7.A0E("battery_health", str3.toLowerCase(locale));
                        DeviceConditionHelper deviceConditionHelper = this.A06;
                        C0M4 c0m4 = deviceConditionHelper.A07;
                        if (c0m4.get() != null) {
                            z = ((WifiManager) c0m4.get()).isWifiEnabled();
                        }
                        c2r7.A0G("wifi_enabled", z);
                        c2r7.A0G("wifi_connected", deviceConditionHelper.A02(false));
                        C0M4 c0m42 = this.A09;
                        try {
                            optionalM407of = Optional.m407of(Boolean.valueOf(Settings.Global.getInt(((C110575Gl) c0m42.get()).A00.getContentResolver(), "mobile_data") != 0));
                        } catch (Settings.SettingNotFoundException unused) {
                            optionalM407of = Absent.INSTANCE;
                        }
                        if (optionalM407of.isPresent()) {
                            c2r7.A0A(optionalM407of.get(), "mobile_data_enabled");
                        }
                        try {
                            optionalM407of2 = Optional.m407of(Boolean.valueOf(Settings.Global.getInt(((C110575Gl) c0m42.get()).A00.getContentResolver(), "airplane_mode_on") != 0));
                        } catch (Settings.SettingNotFoundException unused2) {
                            optionalM407of2 = Absent.INSTANCE;
                        }
                        if (optionalM407of2.isPresent()) {
                            c2r7.A0A(optionalM407of2.get(), "airplane_mode_on");
                        }
                        c2r7.A0D("time_since_boot_ms", this.A05.now());
                        try {
                            Context context2 = this.A00;
                            int i4 = Settings.System.getInt(context2.getContentResolver(), "screen_brightness_mode");
                            if (i4 == 0) {
                                c2r7.A0C("screen_brightness_raw_value", Settings.System.getInt(context2.getContentResolver(), "screen_brightness"));
                            } else {
                                if (i4 == 1) {
                                    d = -1.0d;
                                } else {
                                    C18960nH.A03(C99224kK.class, "system brightness mode is unknown");
                                    d = -2.0d;
                                }
                                c2r7.A0B("screen_brightness_raw_value", d);
                            }
                        } catch (Settings.SettingNotFoundException e) {
                            C18960nH.A06(C99224kK.class, "Failed to get system brightness setting", e);
                        }
                        C99284kQ c99284kQ = this.A01;
                        c99284kQ.A03(c2r7);
                        Runtime runtime = Runtime.getRuntime();
                        long jMaxMemory = runtime.maxMemory();
                        c2r7.A0D("free_mem", (jMaxMemory - (runtime.totalMemory() - runtime.freeMemory())) / 1048576);
                        c2r7.A0D("total_mem", jMaxMemory / 1048576);
                        c2r7.A0D("total_mem_device", this.A07.A00().A00);
                        C99274kP c99274kP = this.A02;
                        ((AbstractC63452u2) c99274kP.A09.get()).A05(c2r7);
                        synchronized (c99284kQ) {
                            C99284kQ.A01(c99284kQ);
                            C0M4 c0m43 = c99284kQ.A0C;
                            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m43);
                            C28051Cd c28051Cd = C99284kQ.A0F;
                            long jAxM = fbSharedPreferencesA0Q.AxM(c28051Cd, 0L);
                            FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m43);
                            C28051Cd c28051Cd2 = C99284kQ.A0E;
                            long jAxM2 = fbSharedPreferencesA0Q2.AxM(c28051Cd2, 0L);
                            FbSharedPreferences fbSharedPreferencesA0Q3 = C18N.A0Q(c0m43);
                            C28051Cd c28051Cd3 = C99284kQ.A0H;
                            long jAxM3 = fbSharedPreferencesA0Q3.AxM(c28051Cd3, 0L);
                            FbSharedPreferences fbSharedPreferencesA0Q4 = C18N.A0Q(c0m43);
                            C28051Cd c28051Cd4 = C99284kQ.A0G;
                            long jAxM4 = fbSharedPreferencesA0Q4.AxM(c28051Cd4, 0L);
                            C99284kQ.A02(c99284kQ, "total_bytes_received_foreground", c99284kQ.A01, jAxM);
                            C99284kQ.A02(c99284kQ, "total_bytes_received_background", c99284kQ.A00, jAxM2);
                            C99284kQ.A02(c99284kQ, "total_bytes_sent_foreground", c99284kQ.A03, jAxM3);
                            C99284kQ.A02(c99284kQ, "total_bytes_sent_background", c99284kQ.A02, jAxM4);
                            C48c c48cA0V = C18P.A0V(c0m43);
                            c48cA0V.CkB(c28051Cd, c99284kQ.A01);
                            c48cA0V.CkB(c28051Cd2, c99284kQ.A00);
                            c48cA0V.CkB(c28051Cd3, c99284kQ.A03);
                            c48cA0V.CkB(c28051Cd4, c99284kQ.A02);
                            c48cA0V.commit();
                            ((C86173zn) c99284kQ.A0A.get()).A05(c2r7);
                            c99284kQ.A03(c2r7);
                        }
                        String strA0E = ((FbNetworkManager) c99284kQ.A0B.get()).A0E();
                        if (!XplatRemoteAsset.UNKNOWN.equals(strA0E)) {
                            c2r7.A0E("background_data_restriction_status", strA0E);
                        }
                        ((AbstractC63452u2) c99274kP.A05.get()).A05(c2r7);
                        C28441Es c28441Es = this.A0A;
                        if (c28441Es.A00 == null) {
                            C28441Es.A00(c28441Es);
                        }
                        if (c28441Es.A00 == C0RG.A0C) {
                            ((AbstractC63452u2) c99274kP.A06.get()).A05(c2r7);
                            ((AbstractC63452u2) c99274kP.A02.get()).A05(c2r7);
                            ((AbstractC63452u2) c99274kP.A0A.get()).A05(c2r7);
                            C46788MPu c46788MPu = (C46788MPu) c99274kP.A03.get();
                            synchronized (c46788MPu) {
                                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                                FbSharedPreferences fbSharedPreferences = c46788MPu.A01;
                                C48c c48cEdit = fbSharedPreferences.edit();
                                C28051Cd c28051Cd5 = C70553Ls.A00;
                                Iterator itA10 = AnonymousClass001.A10(fbSharedPreferences.AmS(c28051Cd5));
                                String str4 = null;
                                ImmutableMap.Builder builder2 = null;
                                while (itA10.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                    C28051Cd c28051Cd6 = (C28051Cd) entryA13.getKey();
                                    C0M4 c0m44 = c46788MPu.A00;
                                    c0m44.get();
                                    if (c28051Cd6.A03(c28051Cd5) && c28051Cd6.A01().endsWith("data")) {
                                        c0m44.get();
                                        Preconditions.checkArgument(c28051Cd6.A03(c28051Cd5), "Invalid counters prefkey");
                                        String[] strArrSplit = c28051Cd6.A02(c28051Cd5).split("/", 3);
                                        if (strArrSplit.length > 2) {
                                            String str5 = strArrSplit[0];
                                            String str6 = strArrSplit[1];
                                            if (!str5.equals(str4)) {
                                                if (str4 != null && builder2 != null) {
                                                    builder.put(str4, builder2.build());
                                                }
                                                builder2 = new ImmutableMap.Builder(4);
                                                str4 = str5;
                                            }
                                            builder2.put(str6, entryA13.getValue());
                                            c48cEdit.Co4(c28051Cd6);
                                        }
                                    }
                                }
                                if (str4 != null && builder2 != null) {
                                    builder.put(str4, builder2.build());
                                }
                                c48cEdit.commit();
                                immutableMapBuild = builder.build();
                            }
                            C4GG c4ggA0S = AbstractC93744aC.A0S(immutableMapBuild);
                            while (c4ggA0S.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(c4ggA0S);
                                String strA0j = AnonymousClass001.A0j(entryA132);
                                C4GG c4ggA0S2 = AbstractC93744aC.A0S((ImmutableMap) entryA132.getValue());
                                while (c4ggA0S2.hasNext()) {
                                    Map.Entry entryA133 = AnonymousClass001.A13(c4ggA0S2);
                                    String strA0k = AbstractC10760Rg.A0k(strA0j, "_", AnonymousClass001.A0j(entryA133));
                                    String string = entryA133.getValue().toString();
                                    C7MP c7mp = new C7MP();
                                    c7mp.rawJSON = string;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c2r7.A09(c7mp, strA0k);
                                }
                            }
                        }
                        c2r7.A0E("process", this.A04.A03());
                        c2r7.A0E("pigeon_reserved_keyword_module", "device");
                        return c2r7;
                    }

                    @Override // p000X.InterfaceC76633fh
                    public long AsE() {
                        return AnonymousClass001.A07(AbstractC272018e.A05(16982));
                    }
                };
            case 440:
                return new C99274kP();
            case 441:
                return new C48Q() { // from class: X.4mG
                    public final C0M4 A00;

                    {
                        this.A00 = C271818c.A00(49594);
                    }

                    @Override // p000X.C48Q
                    public /* bridge */ /* synthetic */ C36801iO A02(Object obj2) {
                        boolean zA1T;
                        C100324mI c100324mI = (C100324mI) obj2;
                        Preconditions.checkNotNull(c100324mI);
                        if (c100324mI.A01 != C0RG.A00) {
                            C0M4 c0m4 = this.A00;
                            C100344mK c100344mK = (C100344mK) c0m4.get();
                            synchronized (c100344mK) {
                                zA1T = C18O.A1T((c100344mK.A00 > 0L ? 1 : (c100344mK.A00 == 0L ? 0 : -1)));
                            }
                            if (zA1T) {
                                boolean zA02 = ((C100344mK) c0m4.get()).A02(C1BN.A01());
                                C100394mP c100394mPA01 = ((C100344mK) c0m4.get()).A01();
                                if (c100394mPA01 != null) {
                                    return new C36801iO(zA02 ? C0RG.A01 : C0RG.A0C, c100394mPA01);
                                }
                            }
                        }
                        return C48Q.A03;
                    }

                    @Override // p000X.C48Q
                    public /* bridge */ /* synthetic */ ListenableFuture A04(Object obj2) {
                        ListenableFuture listenableFutureA00;
                        C100344mK c100344mK = (C100344mK) this.A00.get();
                        FbUserSession fbUserSession3 = ((C100324mI) obj2).A00;
                        synchronized (c100344mK) {
                            C100354mL c100354mL = c100344mK.A03;
                            listenableFutureA00 = c100354mL == null ? C100344mK.A00(fbUserSession3, c100344mK) : C1E6.A07(c100354mL.A00);
                        }
                        return listenableFutureA00;
                    }
                };
            case 442:
                return new C100344mK();
            case 443:
                C100384mO c100384mO = new C100384mO();
                c100384mO.A00 = C271818c.A00(68228);
                c100384mO.A01 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c100384mO;
            case 444:
                C101624oe c101624oe = new C101624oe();
                c101624oe.A00 = AbstractC93734aB.A0L((AnonymousClass473) obj, 32933);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c101624oe;
            case 445:
                return new FileCacheDelayedWorkerScheduler();
            case 446:
                return new C104874vn();
            case 447:
                return new DelayedWorkerExecutionTimeManager();
            case 448:
                return new NativeXAnalyticsLowPriorityInit();
            case 449:
                return new NativeXAnalyticsProvider();
            case 450:
                return new ZeroCmsUtil();
            case 451:
                return new LatStatusJob();
            case 452:
                return new C105834yD();
            case 453:
                return new AttributionStateSerializer();
            case 454:
                return new FbCpuSpinScheduler();
            case 455:
                return new C105854yI();
            case 456:
                return new InterfaceC161977hz() { // from class: X.4yJ
                    public final C105874yK A00;
                    public final C0M4 A01;

                    {
                        final C105874yK c105874yK;
                        C271818c c271818cA00 = C271818c.A00(49607);
                        this.A01 = c271818cA00;
                        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
                        AbstractC93744aC.A17(FbInjector.A00());
                        c271818cA00.get();
                        c271818cA00.get();
                        if (C18N.A1X(C1CO.A08(), 2342153624807539630L)) {
                            c271818cA00.get();
                            long jA0B = C18N.A0B(AbstractC93764aE.A0K(), 36592090569834985L) * 1000;
                            c105874yK = new C105874yK();
                            c105874yK.A02 = new Runnable() { // from class: X.4yL
                                public static final String __redex_internal_original_name = "QplCpuSpinReporter$1";

                                @Override // java.lang.Runnable
                                public void run() {
                                    c105874yK.A01.markerEnd(7209008, (short) 2);
                                }
                            };
                            c105874yK.A01 = quickPerformanceLogger;
                            c105874yK.A03 = scheduledExecutorService;
                            c105874yK.A00 = jA0B;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            c105874yK = null;
                        }
                        this.A00 = c105874yK;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
                    @Override // p000X.InterfaceC161977hz
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CqQ(C105894yM c105894yM, C7TD c7td) {
                        int i4;
                        int i5;
                        C055401p c055401p;
                        if (TriState.YES.equals(AbstractC272018e.A05(66263))) {
                            this.A01.get();
                        }
                        String strA02 = AbstractC055901z.A02();
                        C105874yK c105874yK = this.A00;
                        if (c105874yK != null) {
                            C14310dO c14310dO = C14310dO.A04;
                            boolean zA01 = c14310dO.A01();
                            int i6 = 1;
                            if (c14310dO.A00 < 1 && AbstractC14300dN.A00() > 200) {
                                i6 = 0;
                            }
                            byte b = (byte) i6;
                            if (c14310dO.A00 < 2) {
                                i4 = AbstractC14300dN.A01(AbstractC14300dN.A00()) ? 1 : 0;
                            }
                            byte b2 = (byte) (b | (i4 << 1));
                            if (c14310dO.A00 < 3) {
                                int iA00 = AbstractC14300dN.A00();
                                i5 = (!AbstractC14300dN.A01(iA00) || iA00 > 100) ? 0 : 1;
                            }
                            String strA0v = AbstractC93744aC.A0v("0x%04X", Arrays.copyOf(new Object[]{Byte.valueOf((byte) (((byte) (((byte) (b2 | (i5 << 2))) | ((C14310dO.A00(c14310dO) ? 1 : 0) << 3))) | ((c14310dO.A01() ? 1 : 0) << 4)))}, 1));
                            c105874yK.CqQ(c105894yM, c7td);
                            if (AbstractC055801y.A00 && (c055401p = C055401p.A0C) != null) {
                                C055401p.A03(c055401p, 7209008);
                            }
                            c105874yK.A00("navigation_module", C19510oB.A04 == null ? "" : C19510oB.A04.A04);
                            c105874yK.A00("endpoint", C19510oB.A01());
                            if (strA02 != null) {
                                c105874yK.A00("blackbox_trace_id", strA02);
                            }
                            c105874yK.A01.markerAnnotate(7209008, "app_backgrounded", zA01);
                            c105874yK.A00("app_backgrounded_stats", strA0v);
                        }
                    }
                };
            case 457:
                return new ConditionalWorkerManager();
            case 458:
                return new C51D();
            case 459:
                return new C51H();
            case 460:
                C51L c51l = new C51L();
                c51l.A00 = C271818c.A00(132346);
                c51l.A01 = C271818c.A00(132347);
                c51l.A02 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c51l;
            case 461:
                return new QPLOnAppBackgroundedJob();
            case 462:
                C1080055g c1080055g = new C1080055g((Executor) C272118f.A01(16398));
                c1080055g.A03 = (C85413yO) C272118f.A01(32898);
                c1080055g.A01 = AbstractC93744aC.A0H();
                c1080055g.A02 = (C2AO) C272118f.A01(66068);
                c1080055g.A00 = (FbUserSession) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c1080055g;
            case 463:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C1080455k c1080455k = new C1080455k();
                c1080455k.A00 = FbInjector.A00();
                c1080455k.A03 = (C2AO) C272118f.A01(66068);
                c1080455k.A01 = fbUserSession3;
                c1080455k.A02 = (C1080155h) C1C7.A04(fbUserSession3, 100859);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c1080455k;
            case 464:
                return new C1080755n();
            case 465:
                return new C1081555x();
            case 466:
                return new AbstractC88994Cz() { // from class: X.55y
                    {
                        ImmutableList.m411of((Object) new C1081755z());
                    }
                };
            case 467:
                return new AnonymousClass561(((C36651i7) C272118f.A01(65991)).A02((FbUserSession) obj, new C36771iL(204800, null, "offline_mode_db", false), ImmutableList.m411of(C272118f.A01(49618)), 1702417767));
            case 468:
                return new C58I();
            case 469:
                return new C1085858f();
            case 470:
                return new C1086558m();
            case 471:
                return new C1086958q();
            case 472:
                return new C5A9();
            case 473:
                return new C5AL();
            case 474:
                return new C109235As();
            case 475:
                return new C5C4();
            case 476:
                return new C5C6();
            case 477:
                return new C109775Cu();
            case 478:
                return new C109785Cv();
            case 479:
                return new C5DD();
            case 480:
                return new C5DR();
            case 481:
                return new C5DV();
            case 482:
                return new C109985Dp();
            case 483:
                return new C110085Dz();
            case 484:
                return new E2ELogging();
            case 485:
                return new C5FF();
            case 486:
                StreamGroupSelector streamGroupSelector = new StreamGroupSelector();
                streamGroupSelector.A01 = C271818c.A00(65635);
                streamGroupSelector.A00 = (FbUserSession) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return streamGroupSelector;
            case 487:
                RequestStreamClient requestStreamClient = RequestStreamClient.$redex_init_class;
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                C1VO c1vo = (C1VO) C272118f.A01(65938);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) AbstractC272018e.A05(16417);
                AppStateSyncerProvider appStateSyncerProvider = (AppStateSyncerProvider) C272118f.A01(16648);
                NetworkDetailedStateGetter networkDetailedStateGetter = (NetworkDetailedStateGetter) C272118f.A01(99154);
                RSStreamIdProvider rSStreamIdProvider = (RSStreamIdProvider) C272118f.A01(69563);
                C272118f.A01(65663);
                C5FF c5ff = (C5FF) AbstractC272018e.A05(49637);
                E2ELogging e2ELogging = (E2ELogging) C1C7.A04(fbUserSession4, 49636);
                StreamGroupSelector streamGroupSelector2 = (StreamGroupSelector) C1C7.A04(fbUserSession4, 49638);
                C29561Jx c29561Jx = (C29561Jx) C272118f.A01(67657);
                C29931Lm c29931Lm = new C29931Lm(fbUserSession4, 131370);
                AppStateGetter appStateGetter = appStateSyncerProvider.A05;
                AppStateSyncer appStateSyncer = appStateSyncerProvider.A06;
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                DGWClient dGWClientA00 = c1vo.A00();
                ViewerContext viewerContextA02 = C1CL.A02(fbUserSession4);
                Preconditions.checkNotNull(viewerContextA02);
                String str2 = viewerContextA02.mAuthToken;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                if (mobileConfigUnsafeContext.Ac4(36313132448488237L)) {
                    ViewerContext viewerContextA022 = C1CL.A02(fbUserSession4);
                    Preconditions.checkNotNull(viewerContextA022);
                    String str3 = viewerContextA022.mAuthToken;
                    if (str3 == null) {
                        i3 = 1;
                    } else if (str3.startsWith("PL")) {
                        i3 = 10;
                    } else {
                        i3 = 3;
                        if (!str3.startsWith("FRL")) {
                        }
                    }
                }
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession4;
                String str4 = fbUserSessionImpl.A00;
                String str5 = str4;
                boolean zEquals = str4.equals(ConstantsKt.CAMERA_ID_FRONT);
                if (zEquals) {
                    str4 = fbUserSessionImpl.A02;
                    if (str4.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                        str4 = "";
                    }
                }
                if (mobileConfigUnsafeContext.Ac4(36313132447111975L)) {
                    str = fbUserSessionImpl.A02;
                    if (str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                        str = "";
                    }
                } else {
                    str = null;
                }
                C5FH c5fh = new C5FH(RequestStreamClient.initHybridDGW(dGWClientA00, str2, i3, str4, str, scheduledExecutorService, appStateGetter, appStateSyncer, mobileConfigUnsafeContext.Ac4(36313132447636265L), networkDetailedStateGetter, rSStreamIdProvider, e2ELogging, mobileConfigUnsafeContext.Ac4(36313132446915366L) ? streamGroupSelector2 : null, mobileConfigUnsafeContext.BGD(36876082398102222L), c5ff.A00(), c5ff.A01(), mobileConfigUnsafeContext.AxI(36594607422507412L), mobileConfigUnsafeContext.Ac4(36313132445997860L), mobileConfigUnsafeContext.Ac4(2342156141660543781L), true, true, mobileConfigUnsafeContext.BGD(36876082401641170L), false, true, mobileConfigUnsafeContext.Ac4(36313132448553774L), mobileConfigUnsafeContext.BGD(36876082402558676L), mobileConfigUnsafeContext.Ac4(36313132449471286L), mobileConfigUnsafeContext.Ac4(2342156141663099701L)));
                c5fh.mStreamOptionsProvider = c29931Lm;
                if (zEquals) {
                    str5 = fbUserSessionImpl.A02;
                    if (str5.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                        str5 = "";
                    }
                }
                c5fh.mAccountId = str5;
                String str6 = fbUserSessionImpl.A02;
                if (str6.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                    str6 = "";
                }
                c5fh.mActorId = str6;
                C5FI.A00(c5fh);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c29561Jx.A00(c5fh);
                return c5fh;
            case 488:
                return new C5FI();
            case 489:
                C105104wU c105104wU = (C105104wU) AbstractC272018e.A06(49205);
                C159157dB c159157dB = new C159157dB();
                C105114wV c105114wV = C105114wV.A01;
                if (c105114wV == null) {
                    c105114wV = new C105114wV(c105104wU, new C2Ws());
                    C105114wV.A01 = c105114wV;
                }
                c159157dB.A00 = c105114wV;
                return c159157dB;
            case 490:
                return new InterfaceC162087iA() { // from class: X.5GZ
                    public final PushInitializer A00 = (PushInitializer) C272118f.A01(49643);

                    @Override // p000X.InterfaceC162087iA
                    public boolean CtB(C51K c51k) {
                        if (!c51k.A01()) {
                            return false;
                        }
                        PushInitializer pushInitializer = this.A00;
                        c51k.A00();
                        pushInitializer.A02();
                        c51k.A00();
                        if (C18N.A1X(C1CO.A08(), 36318758851131839L)) {
                            pushInitializer.A03("PushRegisterConditionalWorker.runOnRequiredStates");
                            return true;
                        }
                        c51k.A00();
                        pushInitializer.A01();
                        return true;
                    }
                };
            case 491:
                return new PushInitializer();
            case 492:
                return new C110575Gl();
            case 493:
                return new AbstractC63452u2() { // from class: X.5Gm
                    @Override // p000X.AbstractC63452u2
                    public String A03() {
                        return "timeline_disk_cache_eviction_counters";
                    }
                };
            case 494:
                return new ZeroPaidPingManager();
            case 495:
                return new C7ZN();
            case 496:
                return new InterfaceC161947hw() { // from class: X.3NY
                    public final C111195Jh A00 = (C111195Jh) C272118f.A01(49507);

                    @Override // p000X.InterfaceC161947hw
                    public C2R7 AVk(String str7, long j) {
                        C2R7 c2r7 = new C2R7("video_cache_counters");
                        c2r7.A0E("pigeon_reserved_keyword_module", "video");
                        A05(c2r7);
                        return c2r7;
                    }
                };
            case 497:
                return new C48978NeP();
            case 498:
                return new HOH() { // from class: X.5Ks
                    public final C0M4 A01 = AbstractC93744aC.A0F();
                    public final GatekeeperWriter A00 = (GatekeeperWriter) AbstractC272018e.A05(69102);

                    @Override // p000X.HOH
                    public void C7T(Bundle bundle) {
                        if (bundle != null) {
                            boolean[] booleanArray = bundle.getBooleanArray(AbstractC76793hO.A00(167));
                            C1A9 c1a9 = (C1A9) this.A00;
                            int iB2l = c1a9.A06.B2l();
                            TriState[] triStateArr = new TriState[iB2l];
                            TriState[] triStateArr2 = new TriState[iB2l];
                            if (booleanArray.length == iB2l) {
                                for (int i4 = 0; i4 < iB2l; i4++) {
                                    triStateArr[i4] = TriState.valueOf(booleanArray[i4]);
                                }
                            }
                            C1A9.A02(c1a9, triStateArr, triStateArr2, true);
                            C0M4 c0m4 = this.A01;
                            C48c c48cA0V = C18P.A0V(c0m4);
                            c48cA0V.CkB(C51C.A02, System.currentTimeMillis());
                            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                            C28051Cd c28051Cd = C51C.A04;
                            if (fbSharedPreferencesA0Q.Atr(c28051Cd, 0) != 1) {
                                c48cA0V.Ck8(c28051Cd, 1);
                            }
                            c48cA0V.commit();
                        }
                    }
                };
            case 499:
                return new AbstractC90724Lf() { // from class: X.5P5
                    {
                        C36651i7 c36651i7 = (C36651i7) C272118f.A01(65991);
                        ImmutableList immutableListM411of = ImmutableList.m411of(C272118f.A01(49618));
                        C36771iL c36771iL = new C36771iL(204800, null, "offline_mode_db", false);
                        C24750yX.A0G(immutableListM411of, 2);
                        c36651i7.A03(c36771iL, immutableListM411of, 1702417767);
                    }
                };
            case 500:
                C112595Pn c112595Pn = new C112595Pn();
                c112595Pn.A00 = C271818c.A00(49270);
                c112595Pn.A01 = new C271918d((InterfaceC76673fl) null, 66026);
                c112595Pn.A02 = C271818c.A00(66302);
                c112595Pn.A03 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c112595Pn;
            case 501:
                FbUserSession fbUserSession5 = (FbUserSession) obj;
                final C5QQ c5qq = new C5QQ();
                c5qq.A0Q = C271818c.A00(16587);
                c5qq.A07 = C271918d.A00(65947);
                c5qq.A0o = C271818c.A00(16426);
                c5qq.A0e = C271818c.A00(16959);
                c5qq.A06 = C271918d.A00(16447);
                c5qq.A0K = C271918d.A00(100118);
                c5qq.A0T = C271918d.A00(147682);
                c5qq.A0W = C271818c.A00(65750);
                c5qq.A0F = C271818c.A00(100291);
                c5qq.A0P = C271818c.A00(16759);
                Context contextA00 = FbInjector.A00();
                c5qq.A00 = contextA00;
                C27801Bb c27801Bb = new C27801Bb(contextA00, 65619);
                c5qq.A0S = C271918d.A00(67794);
                c5qq.A0p = C271818c.A00(65723);
                c5qq.A09 = C271818c.A00(98315);
                c5qq.A0U = C271818c.A00(66918);
                c5qq.A0X = C271918d.A00(83179);
                c5qq.A0R = C271818c.A00(82986);
                c5qq.A0H = C271818c.A00(49287);
                c5qq.A05 = C271818c.A00(49409);
                c5qq.A0I = C271818c.A00(132635);
                c5qq.A0a = C271818c.A00(99625);
                c5qq.A0g = C271918d.A00(69571);
                c5qq.A0E = C271818c.A00(131140);
                c5qq.A0N = C271818c.A00(100829);
                c5qq.A0C = C271918d.A00(451);
                c5qq.A0n = C271818c.A00(99991);
                c5qq.A0L = C271918d.A00(99884);
                c5qq.A0m = C271918d.A00(100975);
                c5qq.A0O = C271918d.A00(100026);
                c5qq.A0V = C271918d.A00(66097);
                c5qq.A0G = C271918d.A00(81982);
                c5qq.A0d = C271818c.A00(65608);
                c5qq.A0A = C271818c.A00(67425);
                c5qq.A0k = C271818c.A00(68201);
                c5qq.A0D = C271818c.A00(67424);
                c5qq.A0c = C271918d.A00(66038);
                c5qq.A0q = C271818c.A00(98438);
                AbstractC272018e.A05(452);
                c5qq.A0r = null;
                c5qq.A10 = AnonymousClass001.A0x();
                c5qq.A11 = AnonymousClass001.A0x();
                c5qq.A0z = AnonymousClass001.A0w();
                c5qq.A0B = AbstractC93744aC.A0G();
                c5qq.A01 = fbUserSession5;
                ((C29561Jx) C272118f.A01(67657)).A00(c5qq);
                c5qq.A0M = new C27801Bb(FbInjector.A00(), 68629);
                c5qq.A08 = C271818c.A00(66247);
                c5qq.A0Y = C271818c.A00(100974);
                c5qq.A0Z = AbstractC93734aB.A0L(fbUserSession5, 100806);
                c5qq.A0f = new C29931Lm(fbUserSession5, 100420);
                c5qq.A0l = new C29931Lm(fbUserSession5, 69477);
                c5qq.A0h = new C29931Lm(fbUserSession5, 100391);
                c5qq.A0J = new C29931Lm(fbUserSession5, 132652);
                c5qq.A0b = new C29931Lm(fbUserSession5, 65767);
                c5qq.A0i = new C29931Lm(fbUserSession5, 99886);
                C29931Lm c29931Lm2 = new C29931Lm(fbUserSession5, 16796);
                c5qq.A0j = c29931Lm2;
                c5qq.A0v = LinkedHashMultimap.A00();
                c5qq.A0w = LinkedHashMultimap.A00();
                c5qq.A15 = ((C2U5) c29931Lm2.get()).A04;
                c5qq.A0s = ((C2U5) c29931Lm2.get()).A02;
                c5qq.A12 = ((C2U5) c29931Lm2.get()).A03;
                C31701Wa c31701Wa = new C31701Wa();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c31701Wa.A05(300L, timeUnit);
                c5qq.A0u = c31701Wa.A02();
                C31701Wa c31701Wa2 = new C31701Wa();
                c31701Wa2.A05(600L, timeUnit);
                c5qq.A0t = c31701Wa2.A02();
                c5qq.A04 = AbstractC93734aB.A0N(C1Dq.A00(c27801Bb.get()), new C30201ECu(c5qq, 8), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
                C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(c27801Bb.get()), new C30201ECu(c5qq, 9), "com.facebook.orca.media.upload.MEDIA_UPLOAD_STATUS_CHANGED");
                c5qq.A02 = c28301DrA0N;
                c28301DrA0N.Cm1();
                C28301Dr c28301DrA0N2 = AbstractC93734aB.A0N(C1Dq.A00(c27801Bb.get()), new C30201ECu(c5qq, 10), C18M.A00(1153));
                c5qq.A03 = c28301DrA0N2;
                c28301DrA0N2.Cm1();
                c5qq.A0x = new Runnable() { // from class: X.5QU
                    public static final String __redex_internal_original_name = "SendMessageManager$4";

                    @Override // java.lang.Runnable
                    public void run() throws Throwable {
                        C5QQ c5qq2 = c5qq;
                        if (((C4F2) c5qq2.A08.get()).isConnected()) {
                            C18N.A0I(c5qq2.A0B).DBI(C5QQ.__redex_internal_original_name, "Backoff timer triggered retry but mqtt is connected.");
                        }
                        C5QQ.A0F(c5qq2, false);
                        C5QQ.A0E(c5qq2);
                    }
                };
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5qq;
            case 502:
                return new C112885Qy();
            case 503:
                return new C112895Qz();
            case 504:
                return new C5R0();
            case 505:
                return new C5R3();
            case 506:
                return new C5R4();
            case 507:
                return new C5R5();
            case 508:
                return new C5R6();
            case 509:
                return new C5R7();
            case 510:
                return new C5R8();
            case 511:
                return new C5RB();
            case 512:
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                HOL hol = (HOL) C28231Dh.A01(FbInjector.A00(), 16843);
                C187288rW c187288rW = new C187288rW(5);
                C112895Qz c112895Qz = (C112895Qz) C272118f.A01(49655);
                C0NH c0nhA0O = C18P.A0O();
                C105114wV c105114wV2 = (C105114wV) C272118f.A01(49466);
                HQN hqn = (HQN) AbstractC272018e.A05(98849);
                C5RD c5rd = new C5RD();
                ((GED) c5rd).A07 = Collections.newSetFromMap(new ConcurrentHashMap());
                ((GED) c5rd).A00 = Integer.MIN_VALUE;
                ((GED) c5rd).A03 = fbSharedPreferences;
                ((GED) c5rd).A04 = hol;
                ((GED) c5rd).A08 = c187288rW;
                ((GED) c5rd).A06 = c112895Qz;
                ((GED) c5rd).A01 = c0nhA0O;
                ((GED) c5rd).A02 = c105114wV2;
                ((GED) c5rd).A05 = hqn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5rd.A00 = Integer.MIN_VALUE;
                c5rd.A02 = (C02P) AbstractC93734aB.A11();
                c5rd.A05 = (FbSharedPreferences) C272118f.A01(65663);
                c5rd.A07 = (C5R5) C272118f.A01(49659);
                c5rd.A06 = (C5R3) C272118f.A01(49657);
                c5rd.A03 = (C5R1) C272118f.A01(66644);
                c5rd.A04 = (C84883x4) C272118f.A01(81950);
                c5rd.A08 = (C2A6) C272118f.A01(16758);
                c5rd.A01 = (FbUserSession) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5rd;
            case 513:
                return new C5RK();
            case 514:
                FbUserSession fbUserSession6 = (FbUserSession) obj;
                C112885Qy c112885Qy = (C112885Qy) C272118f.A01(49654);
                GED ged = (GED) C1C7.A04(fbUserSession6, 49664);
                C96554fg c96554fg = (C96554fg) C272118f.A01(49571);
                C5R6 c5r6 = (C5R6) C272118f.A01(49660);
                C1XE c1xe = (C1XE) C272118f.A01(114737);
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                C5R7 c5r7 = (C5R7) C272118f.A01(49661);
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) C272118f.A01(16427);
                String str7 = ((FbUserSessionImpl) fbUserSession6).A02;
                C105114wV c105114wV3 = (C105114wV) C272118f.A01(49466);
                C5R8 c5r8 = (C5R8) C272118f.A01(49662);
                C96544ff c96544ff = (C96544ff) C272118f.A01(49570);
                HQN hqn2 = (HQN) AbstractC272018e.A05(98849);
                C5RR c5rr = new C5RR();
                ((GE1) c5rr).A07 = c112885Qy;
                ((GE1) c5rr).A08 = ged;
                ((GE1) c5rr).A06 = c96554fg;
                ((GE1) c5rr).A04 = c5r6;
                ((GE1) c5rr).A01 = c1xe;
                ((GE1) c5rr).A00 = interfaceC17960lNA0P;
                ((GE1) c5rr).A0A = c5r7;
                ((GE1) c5rr).A0C = scheduledExecutorService2;
                ((GE1) c5rr).A0B = str7;
                ((GE1) c5rr).A02 = c105114wV3;
                ((GE1) c5rr).A03 = c5r8;
                ((GE1) c5rr).A09 = c96544ff;
                ((GE1) c5rr).A05 = hqn2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5rr.A01 = fbUserSession6;
                C29931Lm c29931Lm3 = new C29931Lm(fbUserSession6, 49664);
                C96554fg c96554fg2 = (C96554fg) C272118f.A01(49571);
                C5R6 c5r62 = (C5R6) C272118f.A01(49660);
                C112885Qy c112885Qy2 = (C112885Qy) C272118f.A01(49654);
                C0NH c0nhA0D = C18O.A0D();
                C271818c c271818cA00 = C271818c.A00(49661);
                GC5 gc5 = (GC5) AbstractC272018e.A05(100418);
                ExecutorService executorService = (ExecutorService) C272118f.A01(16422);
                C35261ff c35261ff = (C35261ff) C272118f.A01(16661);
                BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
                C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
                C101084nm c101084nm = (C101084nm) C272118f.A01(49187);
                C35719Gzn c35719Gzn = (C35719Gzn) AbstractC272018e.A05(98849);
                C5R8 c5r82 = (C5R8) C272118f.A01(49662);
                C271818c c271818cA002 = C271818c.A00(67813);
                C29931Lm c29931Lm4 = new C29931Lm(fbUserSession6, 100357);
                C35718Gzm c35718Gzm = (C35718Gzm) C1C7.A04(fbUserSession6, 100361);
                N2G n2g = (N2G) C1C7.A04(fbUserSession6, 131905);
                c5rr.A07 = C271918d.A00(98511);
                c5rr.A08 = c29931Lm3;
                c5rr.A0I = c96554fg2;
                c5rr.A0C = c35718Gzm;
                c5rr.A09 = c29931Lm4;
                c5rr.A0H = c5r62;
                c5rr.A0J = c112885Qy2;
                c5rr.A05 = FbInjector.A00;
                c5rr.A03 = c0nhA0D;
                c5rr.A06 = c271818cA00;
                c5rr.A0F = gc5;
                c5rr.A0K = executorService;
                c5rr.A00 = c35261ff;
                c5rr.A02 = c49y;
                c5rr.A0D = n2g;
                c5rr.A04 = blueServiceOperationFactory;
                c5rr.A0B = c101084nm;
                c5rr.A0E = c35719Gzn;
                c5rr.A0G = c5r82;
                c5rr.A0A = c271818cA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5rr;
            case 515:
                return new ConfigurationConditionalWorker();
            case 516:
                return new C113605Un();
            case 517:
                CallableC113815Vn callableC113815Vn = new CallableC113815Vn();
                callableC113815Vn.A00 = new C271918d((InterfaceC76673fl) null, 65773);
                callableC113815Vn.A01 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return callableC113815Vn;
            case 518:
                C5XH c5xh = new C5XH();
                c5xh.A02 = C271818c.A00(16436);
                c5xh.A05 = C271818c.A00(49616);
                c5xh.A03 = C271818c.A00(66011);
                c5xh.A04 = C271818c.A00(66068);
                c5xh.A00 = 0;
                c5xh.A06 = c45u.BBz();
                c5xh.A01 = new C271918d((InterfaceC76673fl) null, 66026);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5xh;
            case 519:
                return AbstractC272018e.A05(49672);
            case 520:
                C1BN.A0A();
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                C273418w c273418wA00 = C273318u.A00(49673);
                ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) C272118f.A01(16431);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (C18N.A1X(interfaceC90164IoA082, 36313862588407676L)) {
                    arrayListA0t.add(c273418wA00.A00.get());
                }
                C24750yX.A0G(scheduledExecutorService3, 3);
                C5ZG c5zg = new C5ZG();
                c5zg.A01 = arrayListA0t;
                c5zg.A02 = scheduledExecutorService3;
                c5zg.A00 = new C5ZH();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5zg;
            case 521:
                return new C5ZF();
            case 522:
                return new C44994LIl();
            case 523:
                return new HeroServiceInitializerAppJobInit();
            case 524:
                return new RestrictedModeLogger();
            case 525:
                return new C115535c1();
            case 526:
                BreakpadFlagsController breakpadFlagsController = new BreakpadFlagsController();
                breakpadFlagsController.A00 = (Context) AbstractC272018e.A06(66026);
                breakpadFlagsController.A01 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return breakpadFlagsController;
            case 527:
                return new CombinedThreadPoolAsyncInit();
            case 528:
                return new C117005ed();
            case 529:
                return new RunnableC117025ef();
            case 530:
                LyraFlagsController lyraFlagsController = new LyraFlagsController();
                lyraFlagsController.A00 = (Context) AbstractC272018e.A06(66026);
                lyraFlagsController.A01 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lyraFlagsController;
            case 531:
                return new FbLocationStatusMonitor();
            case 532:
                return new M4aMemoryProgramInitializer();
            case 533:
                return new C117055el();
            case 534:
                return new C117065em();
            case 535:
                return new C117175ex();
            case 536:
                return new MemoryTimelineEnabler();
            case 537:
                return new OrcaCrashLoopDrill();
            case 538:
                return new ConnectionStatusMonitorInitializer();
            case 539:
                MessengerUserUtilsCacheInvalidator messengerUserUtilsCacheInvalidator = new MessengerUserUtilsCacheInvalidator();
                Context context2 = (Context) AbstractC272018e.A06(66026);
                messengerUserUtilsCacheInvalidator.A00 = context2;
                messengerUserUtilsCacheInvalidator.A01 = new C27801Bb(context2, 65621);
                messengerUserUtilsCacheInvalidator.A02 = C271818c.A00(101247);
                messengerUserUtilsCacheInvalidator.A03 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return messengerUserUtilsCacheInvalidator;
            case 540:
                return new MessengerLiveLocationInitializer();
            case 541:
                return new BusinessInboxNotificationLoggerInitJob();
            case 542:
                return new CurrentAccountInboxBadgeUpdateReceiver();
            case 543:
                return new ReadThreadInitializer();
            case 544:
                C117585fq c117585fq = new C117585fq();
                c117585fq.A01 = new C0SJ(0);
                c117585fq.A00 = -1;
                return c117585fq;
            case 545:
                return new StartupRetryInitializer();
            case 546:
                return new C117595fs();
            case 547:
                return new MessagesSyncLoggedInUserFetcher();
            case 548:
                return new C4ZB() { // from class: X.5fu
                    public final AnonymousClass497 A00;
                    public final C117635fx A01;
                    public final C117615fv A02;
                    public final C0M4 A03;

                    {
                        AnonymousClass497 anonymousClass497 = (AnonymousClass497) C272118f.A01(65648);
                        C117615fv c117615fv = (C117615fv) AbstractC272018e.A05(131621);
                        C117635fx c117635fx = (C117635fx) AbstractC272018e.A05(131646);
                        C271818c c271818cA003 = C271818c.A00(99729);
                        this.A00 = anonymousClass497;
                        this.A02 = c117615fv;
                        this.A01 = c117635fx;
                        this.A03 = c271818cA003;
                    }

                    @Override // p000X.C4ZB
                    public Iterable B3O() {
                        C117615fv c117615fv = this.A02;
                        TriState triState = TriState.UNSET;
                        return ImmutableList.m412of((Object) new C43S(triState, c117615fv, null, null, "user"), (Object) new C43S(triState, this.A01, null, null, ECE.A00(158)));
                    }

                    @Override // p000X.C4ZB
                    public void CIa(Map map) {
                        Object obj2 = map.get("user");
                        Preconditions.checkNotNull(obj2);
                        Boolean bool = (Boolean) map.get(ECE.A00(158));
                        C1CP c1cp = new C1CP();
                        c1cp.A02(((GetLoggedInUserGraphQLResult) obj2).A00);
                        if (bool != null) {
                            c1cp.A1c = bool.booleanValue();
                        }
                        if (c1cp.A2D) {
                            GDV gdv = (GDV) this.A03.get();
                            boolean z = c1cp.A2D;
                            gdv.A02(c1cp.A0c, c1cp.A0x, z);
                        }
                        this.A00.Ctk(new User(c1cp));
                    }
                };
            case 549:
                return new C117655fz();
            case 550:
                return BoostAppJob.A00();
            case 551:
                return new ClientSubscriptionCollector();
            case 552:
                return new MessengerLauncherBadgesControllerAppJob();
            case 553:
                return new C117805gL();
            case 554:
                return new QPLOnApplicationInit();
            case 555:
                return new AppNetSessionIdLogger();
            case 556:
                return new BreakpadDumpProcessJob();
            case 557:
                return new MmapBufferProcessJob();
            case 558:
                return new AfterColdStartInitializer();
            case 559:
                return new MessengerAccountCustomDataListener();
            case 560:
                return new ErrorReporter();
            case 561:
                return new MessagingFileLogger();
            case 562:
                return new MsysErrorNotificationHandlerAppJob();
            case 563:
                return new FdidOfflineExperimentAATester();
            case 564:
                return new MessengerPapayaBackgroundJob();
            case 565:
                FbUserSession fbUserSession7 = (FbUserSession) obj;
                C118115h4 c118115h4 = new C118115h4();
                c118115h4.A01 = AbstractC93744aC.A0F();
                c118115h4.A05 = C271918d.A00(68938);
                c118115h4.A04 = C271918d.A00(68937);
                c118115h4.A03 = C271918d.A00(68936);
                c118115h4.A09 = C271918d.A00(131953);
                c118115h4.A0A = C271918d.A00(68939);
                c118115h4.A00 = fbUserSession7;
                c118115h4.A02 = AbstractC93734aB.A0L(fbUserSession7, 131937);
                c118115h4.A06 = new C29931Lm(fbUserSession7, 49718);
                c118115h4.A07 = new C29931Lm(fbUserSession7, 49300);
                c118115h4.A08 = new C29931Lm(fbUserSession7, 49719);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c118115h4;
            case 566:
                return AbstractC118165h9.A00(obj);
            case 567:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass473, 0);
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
                C1C7.A02(null, anonymousClass473, 49300);
                C7QJ c7qj = new C7QJ();
                c7qj.A00 = quickPerformanceLogger;
                c7qj.A01 = MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7qj;
            case 568:
                return new C118215hG();
            case 569:
                return new C118665iQ();
            case 570:
                return new C118755iZ();
            case 571:
                FbUserSession fbUserSession8 = (FbUserSession) obj;
                C119795ko c119795ko = new C119795ko();
                c119795ko.A03 = AbstractC93744aC.A0G();
                c119795ko.A04 = C271918d.A00(49469);
                c119795ko.A06 = C271918d.A00(49724);
                c119795ko.A08 = C271818c.A00(114698);
                c119795ko.A02 = C271818c.A00(16824);
                Context contextA002 = FbInjector.A00();
                c119795ko.A00 = contextA002;
                c119795ko.A07 = new C27801Bb(contextA002, 65619);
                c119795ko.A05 = C271818c.A00(16947);
                c119795ko.A01 = fbUserSession8;
                HTL htl = (HTL) AbstractC272018e.A05(715);
                C4MP c4mp = (C4MP) AbstractC272018e.A05(115498);
                c119795ko.A09 = AbstractC93734aB.A0L(fbUserSession8, 98505);
                c119795ko.A0C = htl.A0V(fbUserSession8, "MESSENGER_INBOX2_ADS");
                AbstractC272018e.A0F(c4mp);
                try {
                    C119975lA c119975lA = new C119975lA();
                    c119975lA.A01 = "MESSENGER_INBOX2_ADS";
                    c119975lA.A00 = "";
                    c119975lA.A02 = "";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c119795ko.A0B = c119975lA;
                    c119795ko.A0A = new C29931Lm(fbUserSession8, 100650);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c119795ko;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            case 572:
                return new C120005lD();
            case 573:
                return new C122315pN();
            case 574:
                return new C122325pO();
            case 575:
                return new C60262oM() { // from class: X.5pP
                    {
                        FbInjector.A00();
                        C271818c.A00(49259);
                    }
                };
            case 576:
                return new L8R() { // from class: X.5pQ
                    {
                        C18P.A0P();
                        C18P.A0O();
                        C122355pR c122355pR = new C122355pR();
                        c122355pR.A01 = "custom_fonts";
                        c122355pR.A00 = "custom_fonts";
                        new InterfaceC161567hK() { // from class: X.5pS
                        };
                        ((C29561Jx) C272118f.A01(67657)).A00.add(this);
                    }
                };
            case 577:
                return new C123825sH();
            case 578:
                return new C126525xY();
            case 579:
                return new C126535xZ();
            case 580:
                return new C126605xg();
            case 581:
                return new C126705xq();
            case 582:
                C127425zQ c127425zQ = new C127425zQ();
                Object objA06 = AbstractC272018e.A06(66026);
                Preconditions.checkNotNull(objA06);
                c127425zQ.A00 = (Context) objA06;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c127425zQ;
            case 583:
                C140246hI c140246hI = new C140246hI();
                Context context3 = (Context) AbstractC272018e.A06(66026);
                C40898JXb c40898JXb = (C40898JXb) AbstractC272018e.A06(115646);
                C06I c06i = (C06I) C272118f.A01(3);
                c140246hI.A00 = context3;
                c140246hI.A01 = c40898JXb;
                c140246hI.A02 = c06i;
                return c140246hI;
            case 584:
                C140256hJ c140256hJ = new C140256hJ();
                Context context4 = (Context) AbstractC272018e.A06(66026);
                C40898JXb c40898JXb2 = (C40898JXb) AbstractC272018e.A06(115646);
                C06I c06i2 = (C06I) C272118f.A01(3);
                c140256hJ.A00 = context4;
                c140256hJ.A01 = c40898JXb2;
                c140256hJ.A02 = c06i2;
                return c140256hJ;
            case 585:
                return new C140266hK();
            case 586:
                return new C140276hL();
            case 587:
                return new C140286hM();
            case 588:
                return new C140296hN();
            case 589:
                C140316hP c140316hP = new C140316hP();
                c140316hP.A00 = (Context) AbstractC272018e.A06(66026);
                return c140316hP;
            case 590:
                return new C140966iZ();
            default:
                throw new RuntimeException(AnonymousClass000.A00(5).concat(String.valueOf(i2)));
        }
    }

    public static Object A02(int i, final C45U c45u, Object obj) {
        int i2 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i2) {
            case 0:
                return new C93774aF();
            case 1:
                return new C93824aL(c45u);
            case 2:
                return new C94834cI();
            case 3:
            case 4:
            case 6:
            case 16:
            case 53:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            case 168:
            default:
                return A00(i2, i, c45u, obj);
            case 5:
                return new C96114ek();
            case 7:
                return new C97074gd();
            case 8:
                return AbstractC97264gw.A00();
            case 9:
                return new C97454hG();
            case 10:
                return new ColdstartExperimentsController();
            case 11:
                return new C46a() { // from class: X.4jU
                    public final C0M4 A00 = new C271818c(49193);

                    @Override // p000X.C46a
                    public int Afn() {
                        return 1555;
                    }

                    @Override // p000X.C46a
                    public void Bwy(int i3) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        ((DeadCodeConfigSync) this.A00.get()).A00();
                    }
                };
            case 12:
                return new C46a() { // from class: X.4jV
                    public final C0M4 A00 = new C271818c(49193);

                    @Override // p000X.C46a
                    public int Afn() {
                        return 6112;
                    }

                    @Override // p000X.C46a
                    public void Bwy(int i3) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        ((DeadCodeConfigSync) this.A00.get()).A00();
                    }
                };
            case 13:
                return new C98784jW();
            case 14:
                return AbstractC99204kI.A00(obj);
            case 15:
                return new C99234kL();
            case 17:
                return new C100664n4();
            case 18:
                return new C100674n6();
            case 19:
                return new C100684n7();
            case 20:
                return new C100694n8();
            case 21:
                return new C100714nA();
            case 22:
                return new Object() { // from class: X.4nB
                    public final C4n5 A00 = (C4n5) C272118f.A01(98422);
                };
            case 23:
                return new C100734nC();
            case 24:
                return new C100744nD();
            case 25:
                return new C100754nE();
            case 26:
                return new C100764nF();
            case 27:
                return new C100794nI();
            case 28:
                return new C100804nJ();
            case 29:
                return new C100844nN();
            case 30:
                return new C100884nR();
            case 31:
                return new C101034ng((FbUserSession) obj);
            case 32:
                return new C101044nh(c45u);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C101054ni((FbUserSession) obj);
            case 34:
                return new MessageCursorUtil();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C101084nm();
            case 36:
                return new C101524oU();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new AbstractC88994Cz() { // from class: X.4tQ
                    {
                        ImmutableList.m415of((Object) new AbstractC877546r() { // from class: X.4tR
                            public static final ImmutableList A00 = ImmutableList.m412of((Object) C41J.A02, (Object) C41J.A03);

                            {
                                ImmutableList immutableList = A00;
                            }
                        }, (Object) new C103874tS(), (Object) new AbstractC877546r() { // from class: X.4tU
                            public static final ImmutableList A00;
                            public static final String A01;
                            public static final String A02;

                            static {
                                C275219w c275219w = AbstractC103904tV.A02;
                                C275219w c275219w2 = AbstractC103904tV.A00;
                                C275219w c275219w3 = AbstractC103904tV.A01;
                                A00 = ImmutableList.m413of((Object) c275219w, (Object) c275219w2, (Object) c275219w3);
                                A02 = AbstractC877546r.A03(ImmutableList.m412of((Object) c275219w, (Object) c275219w2), "contacts_indexed_data", "contacts_type_index");
                                A01 = AbstractC877546r.A03(ImmutableList.m412of((Object) c275219w, (Object) c275219w3), "contacts_indexed_data", "contacts_data_index");
                            }

                            {
                                ImmutableList immutableList = A00;
                            }

                            @Override // p000X.AbstractC877546r
                            public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
                                super.A07(sQLiteDatabase);
                                String str = A02;
                                AbstractC058503g.A00(847199386);
                                sQLiteDatabase.execSQL(str);
                                AbstractC058503g.A00(-1546394127);
                                String str2 = A01;
                                AbstractC058503g.A00(-2114632649);
                                sQLiteDatabase.execSQL(str2);
                                AbstractC058503g.A00(1899117632);
                            }
                        }, (Object) new AbstractC877546r() { // from class: X.4tW
                            public static final C4AK A00;
                            public static final ImmutableList A01;

                            static {
                                C275219w c275219w = AbstractC103924tX.A01;
                                A01 = ImmutableList.m413of((Object) c275219w, (Object) AbstractC103924tX.A02, (Object) AbstractC103924tX.A00);
                                A00 = new C36701iC(ImmutableList.m411of((Object) c275219w));
                            }

                            {
                                ImmutableList immutableList = A01;
                                C4AK c4ak = A00;
                            }
                        }, (Object) new C103934tY());
                    }

                    public static void A00(SQLiteDatabase sQLiteDatabase) throws SQLException {
                        String strA0Z = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "contact_summaries");
                        AbstractC058503g.A00(1133912823);
                        sQLiteDatabase.execSQL(strA0Z);
                        AbstractC058503g.A00(1283594089);
                        String strA0Z2 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "contact_details");
                        AbstractC058503g.A00(-303237712);
                        sQLiteDatabase.execSQL(strA0Z2);
                        AbstractC058503g.A00(811210320);
                        String strA0Z3 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "contacts_db_properties");
                        AbstractC058503g.A00(-1502710743);
                        sQLiteDatabase.execSQL(strA0Z3);
                        AbstractC058503g.A00(112419578);
                        String strA0Z4 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "contacts");
                        AbstractC058503g.A00(2106372038);
                        sQLiteDatabase.execSQL(strA0Z4);
                        AbstractC058503g.A00(933718781);
                        String strA0Z5 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "contacts_indexed_data");
                        AbstractC058503g.A00(641876285);
                        sQLiteDatabase.execSQL(strA0Z5);
                        AbstractC058503g.A00(-2051018404);
                        String strA0Z6 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "ephemeral_data");
                        AbstractC058503g.A00(2079875175);
                        sQLiteDatabase.execSQL(strA0Z6);
                        AbstractC058503g.A00(2083277082);
                        String strA0Z7 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", "favorite_sms_contacts");
                        AbstractC058503g.A00(-1804364925);
                        sQLiteDatabase.execSQL(strA0Z7);
                        AbstractC058503g.A00(1165887775);
                    }

                    @Override // p000X.C44x
                    public void A06(SQLiteDatabase sQLiteDatabase) {
                    }

                    @Override // p000X.AbstractC88994Cz, p000X.C44x
                    public void A09(SQLiteDatabase sQLiteDatabase, int i3, int i4) throws SQLException, IllegalArgumentException {
                        int i5;
                        int i6 = i3;
                        if (i6 > i4) {
                            A00(sQLiteDatabase);
                            i6 = 67;
                        }
                        while (i6 < i4) {
                            int i7 = i4;
                            int i8 = i6 + 1;
                            if (i6 == 68) {
                                ImmutableList immutableList = C103874tS.A00;
                                new C103934tY().A07(sQLiteDatabase);
                            } else {
                                if (i6 == 69) {
                                    ImmutableList immutableList2 = C103874tS.A00;
                                    AbstractC058503g.A00(-1191262311);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN messenger_invite_priority REAL");
                                    i5 = -1443395123;
                                } else if (i6 == 70) {
                                    ImmutableList immutableList3 = C103874tS.A00;
                                    AbstractC058503g.A00(-1395500876);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_memorialized INTEGER");
                                    i5 = -257140620;
                                } else if (i6 == 71) {
                                    ImmutableList immutableList4 = C103874tS.A00;
                                    AbstractC058503g.A00(-1612207360);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN viewer_connection_status TEXT");
                                    i5 = 1358683002;
                                } else if (i6 == 72) {
                                    ImmutableList immutableList5 = C103874tS.A00;
                                    AbstractC058503g.A00(-700079730);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_broadcast_recipient_holdout INTEGER");
                                    i5 = -164391435;
                                } else if (i6 == 73) {
                                    ImmutableList immutableList6 = C103874tS.A00;
                                    AbstractC058503g.A00(-940301049);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN add_source TEXT");
                                    i5 = -1511266755;
                                } else if (i6 == 74) {
                                    ImmutableList immutableList7 = C103874tS.A00;
                                    AbstractC058503g.A00(-1805479494);
                                    sQLiteDatabase.execSQL("DROP TABLE favorite_contacts");
                                    i5 = -129137443;
                                } else if (i6 == 75) {
                                    ImmutableList immutableList8 = C103874tS.A00;
                                    AbstractC058503g.A00(1413756461);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_aloha_proxy_confirmed INTEGER");
                                    i5 = -2064769572;
                                } else if (i6 == 76) {
                                    ImmutableList immutableList9 = C103874tS.A00;
                                    AbstractC058503g.A00(1974723757);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN aloha_proxy_user_owners TEXT");
                                    i5 = 975094899;
                                } else if (i6 == 77) {
                                    ImmutableList immutableList10 = C103874tS.A00;
                                    AbstractC058503g.A00(-1054173997);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_message_ignored_by_viewer INTEGER");
                                    i5 = 442035338;
                                } else if (i6 == 78) {
                                    ImmutableList immutableList11 = C103874tS.A00;
                                    AbstractC058503g.A00(952118923);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN favorite_color TEXT");
                                    i5 = 1542117003;
                                } else if (i6 == 79) {
                                    ImmutableList immutableList12 = C103874tS.A00;
                                    AbstractC058503g.A00(1440622011);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_viewer_managing_parent INTEGER");
                                    i5 = -1146082232;
                                } else if (i6 == 80) {
                                    ImmutableList immutableList13 = C103874tS.A00;
                                    AbstractC058503g.A00(-867018334);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN work_info TEXT");
                                    i5 = -1050267095;
                                } else if (i6 == 81) {
                                    ImmutableList immutableList14 = C103874tS.A00;
                                    AbstractC058503g.A00(1562138337);
                                    sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_managing_parent_approved_user INTEGER");
                                    i5 = -1232097450;
                                } else {
                                    if (i6 == 82) {
                                        ImmutableList immutableList15 = C103874tS.A00;
                                        C37991kY c37991kYA00 = C37991kY.A00();
                                        Cursor cursorQuery = sQLiteDatabase.query("contacts", new String[]{"contact_id", "data"}, null, null, null, null, null);
                                        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("contact_id");
                                        int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("data");
                                        cursorQuery.moveToFirst();
                                        try {
                                            AbstractC058503g.A01(sQLiteDatabase, -1731131319);
                                            while (!cursorQuery.isAfterLast()) {
                                                String string = cursorQuery.getString(columnIndexOrThrow);
                                                String string2 = cursorQuery.getString(columnIndexOrThrow2);
                                                if (string2 != null && string != null) {
                                                    FlatbufferContact flatbufferContact = (FlatbufferContact) c37991kYA00.A0S(string2, FlatbufferContact.class);
                                                    C176728My c176728My = new C176728My();
                                                    c176728My.A0H = flatbufferContact.mAccountClaimStatus;
                                                    c176728My.A0a = flatbufferContact.mContactId;
                                                    c176728My.A0n = flatbufferContact.mProfileFbid;
                                                    c176728My.A0d = flatbufferContact.mGraphApiWriteId;
                                                    c176728My.A0P = flatbufferContact.mName;
                                                    c176728My.A0Q = flatbufferContact.mPhoneticName;
                                                    c176728My.A0o = flatbufferContact.mSmallPictureUrl;
                                                    c176728My.A0Z = flatbufferContact.mBigPictureUrl;
                                                    c176728My.A0e = flatbufferContact.mHugePictureUrl;
                                                    c176728My.A0B = flatbufferContact.mSmallPictureSize;
                                                    c176728My.A05 = flatbufferContact.mBigPictureSize;
                                                    c176728My.A06 = flatbufferContact.mHugePictureSize;
                                                    c176728My.A00 = flatbufferContact.mCommunicationRank;
                                                    c176728My.A04 = flatbufferContact.mWithTaggingRank;
                                                    c176728My.A0Y = flatbufferContact.mPhones;
                                                    c176728My.A0r = flatbufferContact.mIsMessageBlockedByViewer;
                                                    c176728My.A0p = flatbufferContact.mCanMessage;
                                                    c176728My.A0M = flatbufferContact.mIsMobilePushable;
                                                    c176728My.A0t = flatbufferContact.mIsMessengerUser;
                                                    c176728My.A0G = flatbufferContact.mMessengerInstallTimeInMS;
                                                    c176728My.A0q = flatbufferContact.mIsMemorialized;
                                                    c176728My.A0y = flatbufferContact.mIsBroadcastRecipientHoldout;
                                                    c176728My.A0J = flatbufferContact.mFriendshipStatus;
                                                    c176728My.A0A = flatbufferContact.mMutualFriendsCount;
                                                    c176728My.A0O = flatbufferContact.mContactProfileType;
                                                    c176728My.A0X = flatbufferContact.mNameSearchTokens;
                                                    c176728My.A0C = flatbufferContact.mAddedTimeInMS;
                                                    int i9 = flatbufferContact.mBirthdayMonth;
                                                    int i10 = flatbufferContact.mBirthdayDay;
                                                    c176728My.A08 = i9;
                                                    c176728My.A07 = i10;
                                                    c176728My.A0j = flatbufferContact.mCityName;
                                                    c176728My.A14 = flatbufferContact.mIsPartial;
                                                    c176728My.A0D = flatbufferContact.mLastFetchTime;
                                                    c176728My.A0F = flatbufferContact.mMontageThreadFBID;
                                                    c176728My.A03 = flatbufferContact.mPhatRank;
                                                    c176728My.A0m = flatbufferContact.mUsername;
                                                    c176728My.A02 = flatbufferContact.mMessengerInvitePriority;
                                                    c176728My.A0v = flatbufferContact.mCanViewerSendMoney;
                                                    c176728My.A0N = flatbufferContact.mViewerIGFollowStatus;
                                                    c176728My.A12 = flatbufferContact.mIsIgCreatorAccount;
                                                    c176728My.A11 = flatbufferContact.mIsIgBusinessAccount;
                                                    c176728My.A0w = flatbufferContact.mIsAlohaProxyConfirmed;
                                                    c176728My.A0U = flatbufferContact.mAlohaProxyUserOwners;
                                                    c176728My.A0V = flatbufferContact.mAlohaProxyUsersOwned;
                                                    c176728My.A0s = flatbufferContact.mIsMessageIgnoredByViewer;
                                                    c176728My.A0k = flatbufferContact.mFavoriteColor;
                                                    c176728My.A0S = flatbufferContact.mWorkUserInfo;
                                                    c176728My.A15 = flatbufferContact.mIsViewerManagingParent;
                                                    c176728My.A0L = flatbufferContact.mUnifiedStoriesConnectionType;
                                                    c176728My.A13 = flatbufferContact.mIsManagingParentApprovedUser;
                                                    c176728My.A0W = ImmutableList.m410of();
                                                    String strA0T = c37991kYA00.A0T(new Contact(c176728My));
                                                    ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                                    contentValuesA0A.put("data", strA0T);
                                                    sQLiteDatabase.update("contacts", contentValuesA0A, AbstractC10760Rg.A0Z("contact_id", "=?"), new String[]{string});
                                                }
                                                cursorQuery.moveToNext();
                                            }
                                            sQLiteDatabase.setTransactionSuccessful();
                                            AbstractC058503g.A03(sQLiteDatabase, -1947877776);
                                            cursorQuery.close();
                                        } finally {
                                            try {
                                            } catch (Throwable th) {
                                            }
                                        }
                                    } else if (i6 == 83) {
                                        ImmutableList immutableList16 = C103874tS.A00;
                                        AbstractC058503g.A00(1155472830);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN viewer_ig_follow_status TEXT");
                                        i5 = -1016909792;
                                    } else if (i6 == 84) {
                                        ImmutableList immutableList17 = C103874tS.A00;
                                        AbstractC058503g.A00(460630356);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN nickname_for_viewer TEXT");
                                        i5 = -2017885793;
                                    } else if (i6 == 85) {
                                        ImmutableList immutableList18 = C103874tS.A00;
                                        AbstractC058503g.A00(1160323231);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_interop_eligible INTEGER");
                                        i5 = 578088544;
                                    } else if (i6 == 86) {
                                        ImmutableList immutableList19 = C103874tS.A00;
                                        AbstractC058503g.A00(-2079623216);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN contact_relationship_status TEXT");
                                        i5 = 1832952381;
                                    } else if (i6 == 87) {
                                        ImmutableList immutableList20 = C103874tS.A00;
                                        AbstractC058503g.A00(1951347974);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN restriction_type INTEGER");
                                        i5 = -1294362009;
                                    } else if (i6 == 88) {
                                        ImmutableList immutableList21 = C103874tS.A00;
                                        AbstractC058503g.A00(-1449391626);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN mentions_messenger_sharing_score DOUBLE DEFAULT 0.0");
                                        i5 = 59283015;
                                    } else if (i6 == 89) {
                                        ImmutableList immutableList22 = C103874tS.A00;
                                        AbstractC058503g.A00(1758573624);
                                        sQLiteDatabase.execSQL("UPDATE contacts SET mentions_messenger_sharing_score = 0.0 WHERE mentions_messenger_sharing_score IS NULL");
                                        i5 = 97379872;
                                    } else if (i6 == 90) {
                                        ImmutableList immutableList23 = C103874tS.A00;
                                        AbstractC058503g.A00(901836343);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN avatar_id TEXT");
                                        AbstractC058503g.A00(-2118215790);
                                        AbstractC058503g.A00(817362346);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN is_avatar_public_and_usable_by_viewer INTEGER");
                                        AbstractC058503g.A00(-249873820);
                                        AbstractC058503g.A00(-445322993);
                                        sQLiteDatabase.execSQL("ALTER TABLE contacts ADD COLUMN avatar_preview_uri TEXT");
                                        i5 = -1661694924;
                                    }
                                    A00(sQLiteDatabase);
                                    A05(sQLiteDatabase);
                                    i6 = i7;
                                }
                                AbstractC058503g.A00(i5);
                            }
                            i7 = i8;
                            i6 = i7;
                        }
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C44x() { // from class: X.4ta
                    @Override // p000X.C44x
                    public void A05(SQLiteDatabase sQLiteDatabase) throws SQLException {
                        AbstractC058503g.A00(1065247146);
                        sQLiteDatabase.execSQL("CREATE TABLE phone_address_book_snapshot (local_contact_id INTEGER PRIMARY KEY, contact_hash TEXT)");
                        AbstractC058503g.A00(1736731148);
                    }

                    @Override // p000X.C44x
                    public void A06(SQLiteDatabase sQLiteDatabase) {
                        sQLiteDatabase.delete(AbstractC44809L6o.A00(518), null, null);
                    }

                    @Override // p000X.C44x
                    public void A09(SQLiteDatabase sQLiteDatabase, int i3, int i4) throws SQLException {
                        AbstractC058503g.A00(-538941706);
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS phone_address_book_snapshot");
                        AbstractC058503g.A00(1323068826);
                        A05(sQLiteDatabase);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new C44x() { // from class: X.4tb
                    @Override // p000X.C44x
                    public void A05(SQLiteDatabase sQLiteDatabase) throws SQLException {
                        AbstractC058503g.A00(-1344629641);
                        sQLiteDatabase.execSQL("CREATE TABLE contacts_upload_snapshot (local_contact_id INTEGER PRIMARY KEY, contact_hash TEXT, contact_extra_fields_hash TEXT);");
                        AbstractC058503g.A00(-211676562);
                    }

                    @Override // p000X.C44x
                    public void A06(SQLiteDatabase sQLiteDatabase) {
                        sQLiteDatabase.delete(AbstractC56223RyW.A00(StringTreeSet.OFFSET_BASE_ENCODING), null, null);
                    }

                    @Override // p000X.C44x
                    public void A09(SQLiteDatabase sQLiteDatabase, int i3, int i4) throws SQLException {
                        if (i3 == 1) {
                            AbstractC058503g.A00(-1951427704);
                            sQLiteDatabase.execSQL("ALTER TABLE contacts_upload_snapshot ADD COLUMN contact_extra_fields_hash TEXT;");
                            AbstractC058503g.A00(31054244);
                        } else {
                            AbstractC058503g.A00(-484979387);
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS contacts_upload_snapshot");
                            AbstractC058503g.A00(-957834505);
                            A05(sQLiteDatabase);
                        }
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C103974tc(((C36651i7) C272118f.A01(65991)).A02((FbUserSession) obj, new C36771iL(102400, null, "contacts_db2", false), ImmutableList.m413of(C272118f.A01(49189), C272118f.A01(49190), C272118f.A01(49191)), 684666470));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new DeadCodeConfigSync();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new MsgrGrowthChatHeadsEnabledLogger(c45u);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new MessagesNotificationManager();
            case 44:
                return new C4uf((FbUserSession) obj);
            case 45:
                return C272118f.A01(49199);
            case 46:
                return C1C7.A03(null, (AnonymousClass473) obj, 49196);
            case 47:
                return new C104334ui();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new C104344uj();
            case 49:
                return new DynamicAnalysisConfigSync();
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new C104864vl();
            case 51:
                return new C104884vo();
            case 52:
                return new C104894vt();
            case 54:
                return new UserInteractionHistory();
            case 55:
                return new C105944yT();
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new C105964yV();
            case 57:
                return new C105974yX();
            case 58:
                return new C105984yY();
            case 59:
                return new C105994yZ();
            case 60:
                return new InterfaceC93454Zf() { // from class: X.4yh
                    public static final String __redex_internal_original_name = "FosHeaderPingConditionalWorkerInfo";
                    public final InterfaceC12750aj A01 = new C187298rX(this, 54);
                    public final C0M4 A00 = new C271818c(49240);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 7200000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return null;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.FOREGROUND_OR_BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        c106094yj.A01.A00 = C0RG.A01;
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return (((C50e) this.A00.get()).A0H() || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314300675006824L) || !((Boolean) AbstractC272018e.A05(98316)).booleanValue()) ? false : true;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 61:
                return new InterfaceC93454Zf() { // from class: X.4yi
                    public static final C106134yn A02;
                    public static final String __redex_internal_original_name = "TempFileCleanupConditionalWorkerInfo";
                    public final InterfaceC12750aj A01 = new C187298rX(this, 1);
                    public final C0M4 A00 = new C271818c(131140);

                    static {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        A02 = c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(881081412356415L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        return A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        this.A00.get();
                        return false;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return "TempFileCleanup";
                    }
                };
            case 62:
                return new C106144yo(c45u);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new InterfaceC93454Zf() { // from class: X.4yp
                    public static final String __redex_internal_original_name = "AddressBookSyncConditionalWorkerInfo";
                    public final C0M4 A01 = new C271818c(16469);
                    public final C0M4 A00 = new C271918d(16926);
                    public final C0M4 A02 = new C271918d(67644);
                    public final InterfaceC12750aj A03 = new C187298rX(this, 2);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A03;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return TimeUnit.HOURS.toMillis(4L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(3154899401446273L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        EnumC106114yl enumC106114yl;
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        if (AbstractC272018e.A05(66265) != null) {
                            C0M4 c0m4 = this.A00;
                            if (((C61612qq) c0m4.get()).A00(fbUserSession).A00(AbstractC103994te.A02, -1L) != -1) {
                                String string = ((C1D3) this.A01.get()).A04().toString();
                                String strA01 = ((C61612qq) c0m4.get()).A00(fbUserSession).A01(AbstractC103994te.A01);
                                if (strA01 == null) {
                                    strA01 = "default_locale";
                                }
                                if (!strA01.equals(string)) {
                                }
                                enumC106114yl = EnumC106114yl.BACKGROUND;
                                C106094yj.A00(c106094yj, enumC106114yl);
                                return c106094yj.A01();
                            }
                        }
                        enumC106114yl = EnumC106114yl.FOREGROUND_OR_BACKGROUND;
                        C106094yj.A00(c106094yj, enumC106114yl);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        if (!((Boolean) AbstractC272018e.A05(66008)).booleanValue()) {
                            return false;
                        }
                        this.A02.get();
                        return false;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 64:
                return new C106164yq(c45u);
            case 65:
                return new C106194yt(c45u);
            case 66:
                return new InterfaceC93454Zf() { // from class: X.4yx
                    public static final String __redex_internal_original_name = "GraphCursorDatabaseConditionalWorkerInfo";
                    public final InterfaceC12750aj A00 = new C187298rX(this, 7);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36593125657019633L) * 3600000;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(2418343911797181L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.STATE_CHANGE;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return true;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 67:
                return new InterfaceC93454Zf() { // from class: X.4yy
                    public static final String __redex_internal_original_name = "ZeroCmsConditionalWorkerInfo";
                    public long A00 = Long.MAX_VALUE;
                    public final C0M4 A01 = new C271818c(16674);
                    public final InterfaceC12750aj A02 = new C187298rX(this, 53);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        long j = this.A00;
                        if (j != Long.MAX_VALUE) {
                            return j;
                        }
                        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592107751145979L) * 3600000;
                        this.A00 = jAxI;
                        return jAxI;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(453586272481763L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        C0M4 c0m4 = this.A01;
                        return c0m4.get() != null && ((C40691qE) c0m4.get()).A06("zero_cms_read_for_fb4a");
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 68:
                return new InterfaceC93454Zf() { // from class: X.4yz
                    public static final String __redex_internal_original_name = "OxygenLoggedInTosAcceptConditionalWorkerInfo";
                    public final Context A00;
                    public final C0M4 A01 = new C271918d(82006);
                    public final InterfaceC12750aj A02;

                    {
                        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        this.A02 = new C187288rW(6);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return TimeUnit.HOURS.toMillis(24L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return null;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        try {
                            if (C18N.A1X(C1CO.A03(), 72342728326784052L) && ((C60002nv) this.A01.get()).A00().A06) {
                                if (C50c.A00(this.A00).A01) {
                                    return true;
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            AbstractC19000nL.A04(__redex_internal_original_name, "Error in shouldExecuteConditionalWorker", th);
                            return false;
                        }
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return "OxygenLoggedInTosAcceptConditionalWorker";
                    }
                };
            case 69:
                return new InterfaceC93454Zf() { // from class: X.4z0
                    public static final String __redex_internal_original_name = "PushRegisterConditionalWorkerInfo";
                    public final InterfaceC12750aj A00 = new C187298rX(this, 40);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36600233827898656L);
                        if (jAxI > 0) {
                            return jAxI * 86400000;
                        }
                        return 14400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(301578351120862L);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
                    @Override // p000X.InterfaceC93454Zf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        Integer num = C0RG.A0C;
                        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36881708804474130L);
                        if (!AbstractC29281Ij.A0A(strBGD)) {
                            if (strBGD == null || strBGD.equals("dap")) {
                                num = C0RG.A01;
                            } else if (!strBGD.equals("wap")) {
                                if (strBGD.equals("map")) {
                                    num = C0RG.A0N;
                                } else if (strBGD.equals("non_map")) {
                                    num = C0RG.A0Y;
                                } else if (strBGD.equals("active")) {
                                    num = C0RG.A00;
                                }
                            }
                        }
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        c106094yj.A01.A00 = num;
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return true;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 70:
                return new InterfaceC93454Zf() { // from class: X.4z8
                    public static final String __redex_internal_original_name = "VerifyRemoteUserConditionalWorkerInfo";
                    public final C0M4 A00 = new C271818c(131141);
                    public final InterfaceC12750aj A01 = new C187298rX(this, 26);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(798981217579266L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return this.A00.get() == C02P.A0Q;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 71:
                return new InterfaceC93454Zf() { // from class: X.4z9
                    public static final String __redex_internal_original_name = "FetchIncomingPaymentRequestsConditionalWorkerInfo";
                    public final InterfaceC12750aj A00 = new C187298rX(this, 39);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 21600000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return null;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        ImmutableList immutableList;
                        if (((C1A9) C272118f.A01(66220)).A06(32, false)) {
                            NG1 ng1 = (NG1) C1C7.A04(fbUserSession, 101201);
                            synchronized (ng1) {
                                immutableList = ng1.A00;
                            }
                            if (immutableList == null) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 72:
                return new C106374zC(c45u);
            case 73:
                return new InterfaceC93454Zf() { // from class: X.4zG
                    public static final String __redex_internal_original_name = "GkSessionlessConditionalWorkerInfo";
                    public final C0M4 A00 = new C271818c(65663);
                    public final C0M4 A01 = new C271818c(66298);
                    public final InterfaceC12750aj A03 = new C187298rX(this, 6);
                    public final C0M4 A02 = new C271818c(66222);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A03;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(881081412356415L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        C106094yj.A00(c106094yj, 1 == ((FbSharedPreferences) this.A00.get()).Atr(C51C.A04, 0) ? EnumC106114yl.BACKGROUND : EnumC106114yl.FOREGROUND_OR_BACKGROUND);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        this.A02.get();
                        this.A01.get();
                        C17890lF c17890lFA00 = C17890lF.A00();
                        C24750yX.A0C(c17890lFA00);
                        return c17890lFA00.A05();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 74:
                return new C106424zH(c45u);
            case 75:
                return new C106434zI(c45u);
            case 76:
                return new C106444zJ();
            case 77:
                return new C106454zK(c45u);
            case 78:
                return new C106464zL(c45u);
            case 79:
                return new C106504zP(c45u);
            case 80:
                return new C106574zW(c45u);
            case 81:
                return new InterfaceC93454Zf() { // from class: X.4zX
                    public static final C106134yn A02;
                    public static final String __redex_internal_original_name = "ProfileBadgeMessageRequestsSummaryLoggerConditionalWorkerInfo";
                    public final C0M4 A00 = new C271818c(100111);
                    public final InterfaceC12750aj A01 = new C187298rX(this, 18);

                    static {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        A02 = c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(1006295696494426L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        return A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        this.A00.get();
                        return C18N.A1X(C1CO.A0A(fbUserSession), 36313995732721671L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 82:
                return new InterfaceC93454Zf() { // from class: X.4za
                    public static final String __redex_internal_original_name = "FBAppsBigFootReporterConditionalWorkerInfo";
                    public final InterfaceC12750aj A01 = new C187298rX(this, 48);
                    public final C0M4 A00 = new C271918d(49202);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 43200000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(2290718554416090L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        this.A00.get();
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311921263186009L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 83:
                return new InterfaceC93454Zf() { // from class: X.4zd
                    public static final String __redex_internal_original_name = "DynamicAnalysisUploadConditionalWorkerInfo";
                    public final InterfaceC12750aj A02 = new C187298rX(this, 41);
                    public final DynamicAnalysisConfigSync A01 = (DynamicAnalysisConfigSync) C272118f.A01(49201);
                    public final C0M4 A00 = C273518x.A00(131091);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get())).AxU(C1DO.A0A, 36591832871796914L) * 60000;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return null;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get())).AcD(C1DO.A0A, 36310357895217426L) ? EnumC106214yv.CONNECTED : EnumC106214yv.CONNECTED_UNMETERED);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.STATE_CHANGE;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return false;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 84:
                return new InterfaceC93454Zf() { // from class: X.4ze
                    public static final String __redex_internal_original_name = "DynamicAnalysisUploadRegularConditionalWorkerInfo";
                    public final InterfaceC12750aj A02 = new C187298rX(this, 42);
                    public final DynamicAnalysisConfigSync A01 = (DynamicAnalysisConfigSync) C272118f.A01(49201);
                    public final C0M4 A00 = C273518x.A00(131091);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 14400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return null;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get())).AcD(C1DO.A0A, 36310357895217426L) ? EnumC106214yv.CONNECTED : EnumC106214yv.CONNECTED_UNMETERED);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        return false;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 85:
                return new ConfigurationConditionalWorkerInfo();
            case 86:
                return new InterfaceC93454Zf() { // from class: X.4zm
                    public static final String __redex_internal_original_name = "UnifiedScoreSyncWorkerInfo";
                    public final InterfaceC12750aj A03 = new C187298rX(this, 16);
                    public final C0M4 A01 = new C271818c(67888);
                    public final C0M4 A00 = new C271818c(99369);
                    public final C0M4 A02 = new C271818c(68690);

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A03;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return ((C35991gy) this.A01.get()).A00 * 60000;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(802523197203077L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        c106094yj.A01.A00 = C0RG.A00;
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        C0M4 c0m4 = this.A02;
                        C0M4 c0m42 = ((C111475Kp) c0m4.get()).A00.A00;
                        ((QuickPerformanceLogger) c0m42.get()).markerStart(913972818, false);
                        ((QuickPerformanceLogger) c0m42.get()).markerPoint(913972818, "ranking_sync_conditional_worker_triggered");
                        C0M4 c0m43 = this.A01;
                        if (!((MobileConfigUnsafeContext) ((InterfaceC90164Io) ((C35991gy) c0m43.get()).A01.A00.get())).Ac4(36315288517617264L) || !((C48248Mxu) this.A00.get()).A00()) {
                            c0m43.get();
                            return true;
                        }
                        C111475Kp c111475Kp = (C111475Kp) c0m4.get();
                        C24750yX.A0G(fbUserSession, 0);
                        C0M4 c0m44 = c111475Kp.A00.A00;
                        if (C18N.A0W(c0m44).isMarkerOn(913972818)) {
                            C18N.A0W(c0m44).markerEnd(913972818, (short) 4);
                        }
                        return false;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 87:
                return new C1068650b(c45u);
            case 88:
                return new C50e();
            case 89:
                return new C51E();
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new C51Y();
            case 91:
                return new C51p();
            case 92:
                return new C1072752b((FbUserSession) obj);
            case 93:
                return new C1073252j();
            case 94:
                return new C1073352k();
            case 95:
                return new C1073752o();
            case 96:
                return new C1073852p();
            case 97:
                return new C1073952q(c45u);
            case 98:
                return new L7A() { // from class: X.538
                    {
                        new C271818c(9);
                        new C271818c(98397);
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // p000X.L7A
                    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj2) {
                        String string;
                        Activity activityA0B;
                        Intent intentA0E;
                        C0M4 c0m4;
                        AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) obj2;
                        String action = intent.getAction();
                        switch (action.hashCode()) {
                            case -1597338953:
                                if (action.equals("com.facebook.zero.UI_STRINGS_CHANGED")) {
                                    abstractC90794Lp.A0C().A02();
                                    break;
                                }
                                break;
                            case -174424988:
                                if (action.equals("com.facebook.zero.ZERO_RATING_STATE_UNREGISTERED_REASON") && (string = intent.getExtras().getString("unregistered_reason")) != null) {
                                    C41801sJ c41801sJ = (C41801sJ) abstractC90794Lp;
                                    if (c41801sJ.A00.isPresent() && !((C461520y) c41801sJ.A00.get()).A00()) {
                                        activityA0B = c41801sJ.A0B();
                                        if (activityA0B != null) {
                                            intentA0E = C18N.A0E(activityA0B, DialtoneUnsupportedCarrierInterstitialActivity.class);
                                            intentA0E.addFlags(67108864);
                                            char c = '\uffff';
                                            switch (string.hashCode()) {
                                                case -843027230:
                                                    if (string.equals("not_in_region")) {
                                                        c = 0;
                                                        break;
                                                    }
                                                    break;
                                                case 862561006:
                                                    if (string.equals("unsupported_carrier")) {
                                                        c = 1;
                                                        break;
                                                    }
                                                    break;
                                                case 1014790088:
                                                    if (string.equals("unsupported_category")) {
                                                        c = 2;
                                                        break;
                                                    }
                                                    break;
                                            }
                                            String str = "dialtone_wrong_carrier_flag";
                                            switch (c) {
                                                case 0:
                                                    str = "dialtone_not_in_region_flag";
                                                case 1:
                                                case 2:
                                                    intentA0E.putExtra(str, true);
                                                    break;
                                                default:
                                                    intentA0E.putExtra("dialtone_wrong_carrier_flag", false);
                                                    break;
                                            }
                                            C18O.A0M().A0A(activityA0B, intentA0E, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                            break;
                                        } else {
                                            AbstractC93744aC.A17(c41801sJ.A04);
                                            c0m4 = c41801sJ.A0C;
                                            C18N.A0I(c0m4).DBI("dialtone", "currentAcitvity is null");
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 1640433616:
                                if (action.equals("com.facebook.zero.ZERO_RATING_STATE_CHANGED")) {
                                    abstractC90794Lp.A0C().A02();
                                    C19510oB.A06(AbstractC19630oQ.A08, String.valueOf(abstractC90794Lp.A0T()));
                                    break;
                                }
                                break;
                            case 1819750232:
                                if (action.equals("com.facebook.orca.login.AuthStateMachineMonitor.LOGIN_COMPLETE")) {
                                    C41801sJ c41801sJ2 = (C41801sJ) abstractC90794Lp;
                                    if (c41801sJ2.A0R()) {
                                        c41801sJ2.A0a(null, true);
                                        break;
                                    }
                                }
                                break;
                            case 1953612648:
                                if (action.equals("com.facebook.zero.ZERO_RATING_DISABLED_ON_WIFI")) {
                                    C41801sJ c41801sJ3 = (C41801sJ) abstractC90794Lp;
                                    if (c41801sJ3.A00.isPresent() && !((C461520y) c41801sJ3.A00.get()).A00() && !((C50e) c41801sJ3.A0N.get()).A0I()) {
                                        activityA0B = c41801sJ3.A0B();
                                        if (activityA0B != null) {
                                            intentA0E = C18N.A0E(activityA0B, DialtoneWifiInterstitialActivity.class);
                                            intentA0E.addFlags(67108864);
                                            C18O.A0M().A0A(activityA0B, intentA0E, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                            break;
                                        } else {
                                            AbstractC93744aC.A17(c41801sJ3.A04);
                                            c0m4 = c41801sJ3.A0C;
                                            C18N.A0I(c0m4).DBI("dialtone", "currentAcitvity is null");
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                };
            case 99:
                return new AnonymousClass539();
            case 100:
                return new C53A();
            case 101:
                return new AbstractC37856Hyv() { // from class: X.545
                    public final C0M4 A01 = new C271818c(65725);
                    public final C0M4 A00 = new C271818c(16494);

                    @Override // p000X.C36444HTb, p000X.InterfaceC44586Kz6
                    public void C4d(String str, Throwable th) {
                        if (C86133zg.A04.A03.get()) {
                            C18N.A0V(this.A00).markerEnd(983042, System.identityHashCode(str), (short) 3);
                        }
                    }

                    @Override // p000X.C36444HTb, p000X.InterfaceC44586Kz6
                    public /* bridge */ /* synthetic */ void C5i(Animatable animatable, Object obj2, String str) {
                        if (C86133zg.A04.A03.get()) {
                            C18N.A0V(this.A00).markerEnd(983042, System.identityHashCode(str), (short) 306);
                        }
                    }

                    @Override // p000X.C36444HTb, p000X.InterfaceC44586Kz6
                    public void CXT(String str, Object obj2) {
                        if (C86133zg.A04.A03.get() && (obj2 instanceof CallerContext)) {
                            int iIdentityHashCode = System.identityHashCode(str);
                            C0M4 c0m4 = this.A00;
                            C18N.A0V(c0m4).markerStart(983042, iIdentityHashCode);
                            C0M4 c0m42 = this.A01;
                            String str2 = AbstractC93734aB.A0O(c0m42).A01 == null ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : AbstractC93734aB.A0O(c0m42).A01;
                            CallerContext callerContext = (CallerContext) obj2;
                            MarkerEditor markerEditorWithMarker = C18N.A0V(c0m4).withMarker(983042, iIdentityHashCode);
                            markerEditorWithMarker.annotate("session_id", str2);
                            markerEditorWithMarker.annotate("drawee_id", str);
                            markerEditorWithMarker.annotate("caller_context_class", callerContext.A0G());
                            String str3 = callerContext.A04;
                            if (str3 == null) {
                                str3 = XplatRemoteAsset.UNKNOWN;
                            }
                            markerEditorWithMarker.annotate("caller_context_feature_tag", str3);
                            String str4 = callerContext.A02;
                            if (str4 == null) {
                                str4 = XplatRemoteAsset.UNKNOWN;
                            }
                            markerEditorWithMarker.annotate("caller_context_analytics_tag", str4);
                            String str5 = callerContext.A05;
                            if (str5 == null) {
                                str5 = XplatRemoteAsset.UNKNOWN;
                            }
                            markerEditorWithMarker.annotate("caller_context_module_analytics_tag", str5);
                            markerEditorWithMarker.markerEditingCompleted();
                        }
                    }
                };
            case 102:
                return new C55M();
            case 103:
                return new C55O();
            case 105:
                return new C1079855d();
            case 106:
                return new C5EP();
            case 107:
                return new C110605Go();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return new C5H5();
            case 109:
                return new C5H7();
            case 110:
                return new C5H9(c45u);
            case 111:
                return new C4N4() { // from class: X.5HD
                    public static final String __redex_internal_original_name = "FacebookPushServerFinishNotifiedJobLogic";
                    public final C0M4 A00;
                    public final Map A01;

                    {
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        this.A00 = new C271818c(49264);
                        this.A01 = new HashMap(2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
                    @Override // p000X.C4N4
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean A03(int i3) {
                        boolean z;
                        if (i3 != R.id.jobscheduler_push_server_register_best_effort_service) {
                            z = i3 == R.id.jobscheduler_push_server_register_best_effort_fbns_service;
                        }
                        if (z) {
                            return false;
                        }
                        Map map = this.A01;
                        Integer numValueOf = Integer.valueOf(i3);
                        EnumC32161Yh enumC32161Yh = (EnumC32161Yh) map.get(numValueOf);
                        if (enumC32161Yh == null) {
                            return false;
                        }
                        C1BN.A0B();
                        boolean zA0D = ((C5HH) this.A00.get()).A00(enumC32161Yh).A0D();
                        if (zA0D) {
                            map.remove(numValueOf);
                        }
                        return !zA0D;
                    }

                    @Override // p000X.C4N4
                    public boolean A04(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i3) {
                        InterfaceC50466OUd interfaceC50466OUdAdO;
                        String string = null;
                        if (bundle != null && (string = bundle.getString("serviceType")) != null) {
                            AtomicInteger atomicInteger = AbstractC58892l4.A01;
                        }
                        if (string != null) {
                            try {
                                EnumC32161Yh enumC32161YhValueOf = EnumC32161Yh.valueOf(string);
                                if (enumC32161YhValueOf != null && ((C83233tX) C272118f.A01(32877)).A05(enumC32161YhValueOf)) {
                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                                    FbUserSession fbUserSession = C19p.A07;
                                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                    if (((C5HH) this.A00.get()).A00(enumC32161YhValueOf).A0D()) {
                                        AbstractC58892l4.A02();
                                        return false;
                                    }
                                    this.A01.put(Integer.valueOf(i3), enumC32161YhValueOf);
                                    InterfaceC50539OXn interfaceC50539OXnA00 = ((L8V) C272118f.A01(131157)).A00(enumC32161YhValueOf);
                                    if (interfaceC50539OXnA00 != null && (interfaceC50466OUdAdO = interfaceC50539OXnA00.AdO()) != null) {
                                        C4MP c4mp = (C4MP) AbstractC272018e.A05(65540);
                                        if (FbInjector.A02 == null) {
                                            FbInjector.A00();
                                        }
                                        AbstractC272018e.A0F(c4mp);
                                        try {
                                            RunnableC44848L8i runnableC44848L8i = new RunnableC44848L8i(fbUserSessionA06, interfaceC50450OTf, interfaceC50466OUdAdO, enumC32161YhValueOf);
                                            AbstractC272018e.A0D();
                                            ((Executor) runnableC44848L8i.A05.get()).execute(C0w1.A01(runnableC44848L8i, RunnableC44848L8i.__redex_internal_original_name, 0));
                                        } catch (Throwable th) {
                                            AbstractC272018e.A0D();
                                            throw th;
                                        }
                                    }
                                    AbstractC58892l4.A02();
                                    return true;
                                }
                            } catch (IllegalArgumentException unused) {
                                AbstractC58892l4.A01();
                                return false;
                            }
                        }
                        AbstractC58892l4.A01();
                        return false;
                    }
                };
            case 112:
                return new C5HH();
            case 113:
                return new C5HI();
            case 114:
                return new C5HL();
            case 115:
                return new C5J9();
            case 116:
                return new C5JA();
            case 117:
                return new C5JB();
            case 118:
                return new C5JG();
            case 119:
                return new C5JM();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return new C5JV();
            case 121:
                return new InterfaceC875245n() { // from class: X.1QR
                    public final C273418w A00 = C273318u.A00(49275);

                    @Override // p000X.InterfaceC875245n
                    public C1Qe ALh() {
                        return ((C1QS) C273418w.A0D(this.A00)).ALh();
                    }

                    @Override // p000X.InterfaceC875245n
                    public boolean isEnabled() {
                        Context contextA00 = FbInjector.A00();
                        C24750yX.A0C(contextA00);
                        if (C16320gt.A01(contextA00).ABi) {
                            return ((C1QS) this.A00.A00.get()).A00;
                        }
                        return false;
                    }
                };
            case 122:
                return new C52R();
            case 123:
                return new C1QS();
            case 124:
                return new InterfaceC162087iA() { // from class: X.5Kr
                    public final C0M4 A01 = new C271818c(49240);
                    public final C0M4 A00 = new C271918d(131174);

                    @Override // p000X.InterfaceC162087iA
                    public boolean CtB(C51K c51k) {
                        C5Hb c5Hb;
                        String str;
                        try {
                            if (!c51k.A01()) {
                                return false;
                            }
                            ((C50e) this.A01.get()).A0F("periodic_ping");
                            return true;
                        } catch (CancellationException e) {
                            e = e;
                            c5Hb = (C5Hb) this.A00.get();
                            str = "FosHeaderPingConditionalWorker-Cancel";
                            c5Hb.A00(str, e.getMessage(), e);
                            return false;
                        } catch (Exception e2) {
                            e = e2;
                            c5Hb = (C5Hb) this.A00.get();
                            str = "FosHeaderPingConditionalWorker-Exception";
                            c5Hb.A00(str, e.getMessage(), e);
                            return false;
                        }
                    }
                };
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return new C5LB();
            case 126:
                return new C5RA();
            case 129:
                return new C5TV((FbUserSession) obj);
            case 130:
                return new C113465Tw();
            case 131:
                return new DefaultChoreographerWrapper_API16();
            case 132:
                return new C50887OgO() { // from class: X.5UM
                    public final C0M4 A05 = new C271818c(115155);
                    public final C0M4 A00 = new C271818c(98397);
                    public final C0M4 A04 = new C271918d(148496);
                    public final C0M4 A03 = new C271818c(3);
                    public final C0M4 A02 = new C271818c(16518);
                    public final C02P A01 = (C02P) C272118f.A01(131141);
                    public final C40691qE A06 = (C40691qE) C272118f.A01(16674);

                    private void A00(String str) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A02), C18M.A00(1457));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("carrier_id", AbstractC93734aB.A0S(this.A00).A0E());
                            c62112rgA0A.A7f("feature_key", str);
                            c62112rgA0A.Beo();
                        }
                    }

                    @Override // p000X.C79Y
                    public C09Z A09(Context context, C0X0 c0x0, Object obj2, String str) {
                        L0J l0j;
                        Context context2 = context;
                        if (context == null) {
                            C0M4 c0m4 = this.A00;
                            if (AbstractC93754aD.A0C(c0m4) != null) {
                                context2 = AbstractC93754aD.A0C(c0m4);
                            } else if (c0x0 != null) {
                                C07L c07l = c0x0.A0U;
                                if (!c07l.A0B().isEmpty()) {
                                    context2 = ((Fragment) C18N.A0p(c07l.A0B())).getContext();
                                }
                            }
                        }
                        AbstractC93744aC.A17(context2);
                        C40691qE c40691qE = this.A06;
                        if (!c40691qE.A06(str) || context2 == null) {
                            A00(str);
                            return super.A0A(c0x0, obj2, str);
                        }
                        if (c40691qE.A05("autoflex_upgrade_disable_detection") && c40691qE.A05("open_carrier_portal_from_placeholder")) {
                            ZeroBalanceConfigs zeroBalanceConfigsA00 = ((C57462ho) this.A04.get()).A00();
                            if (zeroBalanceConfigsA00 != null) {
                                Intent intentA0D = AbstractC93734aB.A0D(C0C4.A04(zeroBalanceConfigsA00.mPortalUrl));
                                intentA0D.putExtra(AbstractC44809L6o.A00(22), "carrier_portal_upsell");
                                ((C06I) this.A03.get()).A05().A0B(context2, intentA0D);
                                C5UP c5up = (C5UP) ((C79Y) this).A00.get(str);
                                if (c5up != null && (l0j = c5up.A01) != null) {
                                    l0j.Bt5();
                                }
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A02), "carrier_portal_upsell_impression");
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A7f("carrier_id", AbstractC93734aB.A0S(this.A00).A0E());
                                    C62112rg.A06(c62112rgA0A, "Placeholder");
                                    c62112rgA0A.Beo();
                                }
                            }
                            return null;
                        }
                        C5UP c5up2 = (C5UP) ((C79Y) this).A00.get(str);
                        if (c5up2 == null || c5up2.A01 == null) {
                            A00(str);
                            return super.A0A(c0x0, obj2, str);
                        }
                        C02P c02p = this.A01;
                        C02P c02p2 = C02P.A0Q;
                        C42024Ju1 c42024Ju1 = (C42024Ju1) this.A05.get();
                        L0J l0j2 = c5up2.A01;
                        if (c02p == c02p2) {
                            c42024Ju1.A09(context2, l0j2, obj2, str);
                            return null;
                        }
                        String str2 = str;
                        C36881iW c36881iW = (C36881iW) AbstractC272018e.A05(65997);
                        C39294IlS c39294IlS = new C39294IlS("", true, true);
                        c39294IlS.A00 = 451354851;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(114734);
                        c39294IlS.A01();
                        String str3 = str;
                        if (str == null) {
                            str3 = "";
                        }
                        c39294IlS.A5J("location", str3);
                        c39294IlS.A5J("is_free_mode", String.valueOf(abstractC90794Lp.A0T()));
                        if (str == null) {
                            str2 = "";
                        }
                        c39294IlS.A02(c36881iW, str2);
                        c39294IlS.BiQ("placeholder_click");
                        c42024Ju1.A08(context2, l0j2, c39294IlS, obj2, str);
                        return null;
                    }

                    @Override // p000X.C79Y
                    public C09Z A0A(C0X0 c0x0, Object obj2, String str) {
                        return A09(null, c0x0, obj2, str);
                    }
                };
            case 133:
                return new C5UN();
            case 134:
                return new C47U() { // from class: X.5Uj
                    {
                        new AbstractC882549g() { // from class: X.5Uk
                            public C7YM A00 = null;
                            public Boolean A01 = null;

                            /* JADX WARN: Removed duplicated region for block: B:13:0x0032 A[PHI: r1
                              0x0032: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v9 java.lang.String) binds: [B:10:0x0029, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:18:0x0047 A[PHI: r2
                              0x0047: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:15:0x003e, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // p000X.AbstractC882549g
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public /* bridge */ /* synthetic */ Object A02() {
                                String str;
                                String str2;
                                if (this.A01 != null) {
                                    return this.A00;
                                }
                                synchronized (this) {
                                    boolean zA05 = EndToEnd.A05();
                                    this.A01 = Boolean.valueOf(zA05);
                                    if (!zA05) {
                                        return null;
                                    }
                                    this.A00 = new C7YM();
                                    String strA02 = AbstractC12590aM.A02("fb.sapienz_config_name");
                                    if (strA02.equals("")) {
                                        strA02 = System.getProperty("fb.sapienz_config_name");
                                        str = strA02 != null ? strA02 : "";
                                    }
                                    String strA022 = AbstractC12590aM.A02("fb.sapienz_request_id");
                                    if (strA022.equals("")) {
                                        strA022 = System.getProperty("fb.sapienz_request_id");
                                        str2 = strA022 != null ? strA022 : "";
                                    }
                                    C7YM c7ym = this.A00;
                                    if (str.equals("")) {
                                        str = c7ym.A00;
                                    }
                                    c7ym.A00 = str;
                                    if (str2.equals("")) {
                                        str2 = c7ym.A01;
                                    }
                                    c7ym.A01 = str2;
                                    return c7ym;
                                }
                            }

                            @Override // p000X.C4J1
                            public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj2, Object obj3) {
                                C7YM c7ym = (C7YM) obj2;
                                if (c7ym != null) {
                                    quickEventImpl.B04().A07("config_name", c7ym.A00);
                                    quickEventImpl.B04().A07(TraceFieldType.RequestID, c7ym.A01);
                                }
                                return C1FJ.A01;
                            }

                            @Override // p000X.C4J1
                            public String B84() {
                                return "sapienz";
                            }

                            @Override // p000X.C4J1
                            public int B85() {
                                return 37;
                            }

                            @Override // p000X.C4J1
                            public Class BEY() {
                                return C7YM.class;
                            }

                            @Override // p000X.C4J1
                            public boolean BWv(C31081Rc c31081Rc) {
                                return c31081Rc.A07 || EndToEnd.A05();
                            }
                        };
                    }
                };
            case 135:
                return new C5VN();
            case 136:
                return new C114085Wt();
            case 137:
                return new C114285Ys((FbUserSession) obj);
            case 138:
                return new ConditionalWorkerJobScheduler();
            case 139:
                return new FbVpsController();
            case 140:
                return new C111465Ko((FbUserSession) obj);
            case 141:
                C28061Ce c28061Ce = C1070250x.A07;
                return new C1070250x(new C1Ae(c45u, new int[0]));
            case 142:
                C28061Ce c28061Ce2 = C51J.A04;
                return new C51J(new C1Ae(c45u, new int[0]));
            case 143:
                return new C31521Uo();
            case 144:
                return new C117245fE(c45u);
            case 145:
                return new C117575fp((FbUserSession) obj);
            case 146:
                return new C117945gg();
            case 147:
                return new C117975gj();
            case 148:
                return C118175hA.A02(obj);
            case 149:
                return new C119265jm();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new C119585kO();
            case 151:
                return new C120045lH();
            case 152:
                return new C120215la();
            case 153:
                return new C120225lb();
            case 154:
                return new C120235lc();
            case 155:
                return new C122035or();
            case 156:
                return new C124835uD();
            case 157:
                return new C125865w9((Context) obj);
            case 158:
                return new C125875wA(c45u);
            case 159:
                return new C126195wk();
            case 160:
                return new InterfaceC164297lu() { // from class: X.5wl
                    public Context A00;
                    public final C83233tX A01;
                    public final C49Y A02;
                    public final C0M4 A03;

                    {
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        this.A00 = contextA00;
                        this.A02 = (C49Y) C28231Dh.A01(contextA00, 65622);
                        this.A01 = (C83233tX) C272118f.A01(32877);
                        this.A03 = new C271818c(49272);
                    }

                    @Override // p000X.InterfaceC164297lu
                    public /* synthetic */ boolean BR9(C186418px c186418px, String str) {
                        return false;
                    }

                    @Override // p000X.InterfaceC164297lu
                    public void CHr(Context context, C186418px c186418px, PushProperty pushProperty, PushInfraMetaData pushInfraMetaData) {
                        AbstractC38141kx abstractC38141kxA0G;
                        EnumC32161Yh enumC32161Yh;
                        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c186418px.A01;
                        if (EnumC110885Ia.A04.equals(pushProperty.A04)) {
                            String strA0J = C0FA.A0J(abstractC38141kx.A0G("type"), null);
                            if (NotificationType.A6U.A00(strA0J)) {
                                return;
                            }
                            if (!NotificationType.A6n.A00(strA0J)) {
                                C83233tX c83233tX = this.A01;
                                synchronized (c83233tX) {
                                    enumC32161Yh = c83233tX.A00;
                                }
                                if (enumC32161Yh == null && !NotificationType.A6P.A00(strA0J)) {
                                    return;
                                }
                            }
                            Intent intent = new Intent();
                            intent.setAction("com.facebook.rti.mqtt.intent.ACTION_WAKEUP");
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                            FbUserSession fbUserSession = C19p.A07;
                            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                            if (NotificationType.A6P.A00(strA0J) && (abstractC38141kxA0G = abstractC38141kx.A0G("params").A0G("exp_mqtt_sid")) != null) {
                                String strA0K = abstractC38141kxA0G.A0K();
                                AnonymousClass066.A00(strA0K);
                                intent.putExtra("EXPIRED_SESSION", Long.parseLong(strA0K));
                            }
                            C5JV c5jv = (C5JV) this.A03.get();
                            String string = C126205wl.class.toString();
                            C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "messenger_business_notif_push_handler_impression");
                            if (C5JV.A04(c5jv)) {
                                String str = pushProperty.A0D;
                                if (C5JV.A05(c5jv, str != null ? str : "") && c62112rgA00.isSampled()) {
                                    c62112rgA00.A7f("event_location", "business_inbox_notification");
                                    C7DF c7df = new C7DF();
                                    c7df.A07("notification_push_handler", string);
                                    String str2 = pushProperty.A0A;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    c7df.A07("notification_message_id", str2);
                                    if (str == null) {
                                        str = "";
                                    }
                                    c7df.A07("notification_type", str);
                                    String str3 = pushProperty.A08;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    c7df.A07("notification_delivery_id", str3);
                                    c7df.A07("notification_state", "success");
                                    c62112rgA00.A7h(c7df, "event_data");
                                    c62112rgA00.A6X("page_id", C5JV.A00(fbUserSessionA06));
                                    c62112rgA00.Beo();
                                }
                            }
                            this.A02.Cur(intent);
                        }
                    }

                    @Override // p000X.InterfaceC164297lu
                    public boolean CjR() {
                        return true;
                    }
                };
            case 161:
                return new InterfaceC164297lu(c45u) { // from class: X.5wn
                    public Context A00;
                    public InterfaceC76673fl A01;
                    public final C49Y A02;
                    public final C0M4 A03;

                    {
                        Context context = (Context) AbstractC272018e.A09(null, 66026);
                        this.A00 = context;
                        this.A02 = (C49Y) C28231Dh.A01(context, 65619);
                        this.A03 = new C271818c(65727);
                        this.A01 = c45u.BBz();
                    }

                    @Override // p000X.InterfaceC164297lu
                    public boolean BR9(C186418px c186418px, String str) {
                        return NotificationType.A5u.A00(str);
                    }

                    @Override // p000X.InterfaceC164297lu
                    public void CHr(Context context, C186418px c186418px, PushProperty pushProperty, PushInfraMetaData pushInfraMetaData) throws JSONException {
                        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u((AbstractC38141kx) c186418px.A01, "params");
                        String strA0L = AbstractC93734aB.A0u(abstractC38141kxA0u, "payments_banner").A0L();
                        AbstractC93734aB.A0u(abstractC38141kxA0u, "display_location").A0L();
                        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0u.A0G("thread_id");
                        if (abstractC38141kxA0G != null) {
                            abstractC38141kxA0G.A0L();
                        }
                        try {
                            JSONObject jSONObjectA18 = C18N.A18(strA0L);
                            String string = jSONObjectA18.getString("title");
                            String string2 = jSONObjectA18.getString("subtitle");
                            String strA00 = AbstractC165597oP.A00(96);
                            String string3 = jSONObjectA18.getString(strA00);
                            Intent intentA08 = AnonymousClass001.A08("com.facebook.messaging.payment.ACTION_PAYMENT_BANNER_RECEIVED");
                            Object obj2 = HTY.A01;
                            TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(AbstractC36434HSp.A00(237), C64Z.class, -1680232930);
                            TreeBuilderJNI treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("TextWithEntities", C64Z.class, -516810980);
                            treeBuilderJNI2.setString("text", string);
                            treeBuilderJNI.setTree(AbstractC56223RyW.A00(47), treeBuilderJNI2.getResult(I2N.class, -516810980));
                            TreeBuilderJNI treeBuilderJNI3 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("TextWithEntities", C64Z.class, -516810980);
                            treeBuilderJNI3.setString("text", string2);
                            treeBuilderJNI.setTree("subtitle_with_entities", treeBuilderJNI3.getResult(I2N.class, -516810980));
                            treeBuilderJNI.setString(strA00, string3);
                            treeBuilderJNI.getResult(C58462jc.class, -1680232930);
                            this.A02.Cur(intentA08);
                        } catch (JSONException e) {
                            C18N.A0I(this.A03).softReport("payment_banner_push_failure", e);
                        }
                    }

                    @Override // p000X.InterfaceC164297lu
                    public /* synthetic */ boolean CjR() {
                        return false;
                    }
                };
            case 162:
                return new C126265wr();
            case 163:
                return new C126275ws();
            case 164:
                return new C126285wt();
            case 165:
                return new C126295wu();
            case 166:
                return new FriendsTabFragment(c45u);
            case 167:
                return new AnonymousClass649();
            case 169:
                return new C6Q3();
            case 170:
                return new C134436Sr();
            case 171:
                return new C134756Tx();
            case 172:
                return new C6UO();
            case 173:
                return new Object() { // from class: X.6UP
                    public final C35291fi A00 = (C35291fi) C272118f.A01(65723);
                };
            case 174:
                return new C134906Um();
            case 175:
                return new C134976Ut();
            case 176:
                return new C135236Vt(c45u);
            case 177:
                return new C135246Vu();
            case 178:
                return new C135266Vw(c45u);
            case 179:
                return new C6W1(c45u);
            case 180:
                return new C6W2(c45u);
            case 181:
                return new C6W3(c45u);
            case 182:
                return new C6W4(c45u);
            case 183:
                return new C6W5(c45u);
            case 184:
                return new C6W7(c45u);
            case 185:
                return new C6W8(c45u);
            case 186:
                return new C6W9();
            case 187:
                return new C6WA();
            case 188:
                return new AbstractC1518678r() { // from class: X.6WB
                    public final C0M4 A00 = new C271918d(98361);

                    @Override // p000X.InterfaceC164787ml
                    public int BK5() {
                        return 2132025161;
                    }

                    @Override // p000X.InterfaceC164787ml
                    public String BLV() {
                        return "FIND_SIMILAR";
                    }

                    @Override // p000X.InterfaceC164787ml
                    public void Cgy(FbUserSession fbUserSession, Context context) {
                        TreeJNI treeJNIA0L;
                        C58462jc c58462jc = super.A00;
                        if (c58462jc == null || c58462jc.A0L(1014244451, C58462jc.class, -1765368210) == null || (treeJNIA0L = c58462jc.A0L(1414741612, C58462jc.class, 1945036183)) == null) {
                            return;
                        }
                        context.getPackageManager();
                        ((C45611zV) this.A00.get()).A0C(context, AbstractC93734aB.A0H(StringFormatUtil.formatStrLocaleSafe(C33651cP.A0a, Uri.encode(treeJNIA0L.getIntValue(94851343) > 0 ? C18N.A0J(c58462jc, C58462jc.class, 1014244451, -1765368210).A0l() : c58462jc.A0t(1296072073)), "MESSENGER_BANNER_FIND_MORE_ITEMS")), null, fbUserSession, C0RG.A05);
                    }
                };
            case 189:
                return new AbstractC46230LuO(c45u) { // from class: X.6WC
                    public InterfaceC76673fl A00;
                    public final C6WD A01 = (C6WD) AbstractC272018e.A09(null, 65746);

                    {
                        this.A00 = c45u.BBz();
                    }

                    @Override // p000X.InterfaceC164787ml
                    public int BK5() {
                        return 2132025197;
                    }

                    @Override // p000X.InterfaceC164787ml
                    public String BLV() {
                        return "SEND_PAYMENT";
                    }

                    @Override // p000X.InterfaceC164787ml
                    public void Cgy(FbUserSession fbUserSession, Context context) {
                        C58462jc c58462jc = ((AbstractC1518678r) this).A00;
                        if (((AbstractC46230LuO) this).A00 == null || c58462jc == null) {
                            return;
                        }
                        CurrencyAmount currencyAmountA00 = AbstractC46230LuO.A00(c58462jc);
                        C6WD c6wd = this.A01;
                        LBG lbg = LBG.A0B;
                        ThreadSummary threadSummary = ((AbstractC46230LuO) this).A00;
                        c58462jc.A0t(-923592624);
                        LBH lbh = LBH.A0Y;
                        AbstractC93754aD.A1L(fbUserSession, threadSummary);
                        C6WD.A01(fbUserSession, threadSummary, currencyAmountA00, lbg, lbh, c6wd, "SEND");
                    }
                };
            case 190:
                return new AbstractC46230LuO(c45u) { // from class: X.6WF
                    public InterfaceC76673fl A00;
                    public final C6WD A01 = (C6WD) AbstractC272018e.A09(null, 65746);

                    {
                        this.A00 = c45u.BBz();
                    }

                    @Override // p000X.InterfaceC164787ml
                    public int BK5() {
                        return 2132025207;
                    }

                    @Override // p000X.InterfaceC164787ml
                    public String BLV() {
                        return "REQUEST_PAYMENT";
                    }

                    @Override // p000X.InterfaceC164787ml
                    public void Cgy(FbUserSession fbUserSession, Context context) {
                        C58462jc c58462jc = ((AbstractC1518678r) this).A00;
                        if (((AbstractC46230LuO) this).A00 == null || c58462jc == null) {
                            return;
                        }
                        CurrencyAmount currencyAmountA00 = AbstractC46230LuO.A00(c58462jc);
                        C6WD c6wd = this.A01;
                        LBG lbg = LBG.A0B;
                        ThreadSummary threadSummary = ((AbstractC46230LuO) this).A00;
                        c58462jc.A0t(-923592624);
                        LBH lbh = LBH.A0Y;
                        AbstractC93754aD.A1L(fbUserSession, threadSummary);
                        C6WD.A01(fbUserSession, threadSummary, currencyAmountA00, lbg, lbh, c6wd, "REQUEST");
                    }
                };
            case 191:
                return new C6WG(c45u);
            case 192:
                return new C6WH(c45u);
            case 193:
                return new C6WI();
            case 194:
                return new C6WJ();
            case 195:
                return new C6WK(c45u);
            case 196:
                C6WL c6wl = new C6WL();
                c6wl.A00 = (Context) AbstractC272018e.A09(null, 66026);
                c6wl.A01 = c45u.BBz();
                return c6wl;
            case 197:
                return new C6WM(c45u);
            case 198:
                return new C6WN(c45u);
            case 199:
                return new C6WO(c45u);
            case 200:
                return new C6WP(c45u);
            case 201:
                return new C6WQ();
            case 202:
                return new C6WR();
            case 203:
                return new C6WS(c45u);
        }
    }

    public static Object A03(C111255Jn c111255Jn, InterfaceC51007OiR interfaceC51007OiR, C111225Jk c111225Jk, ExecutorService executorService, C111215Jj c111215Jj, C52R c52r, C0Js c0Js, C99284kQ c99284kQ, C476427v c476427v, C57662i9 c57662i9, FbNetworkManager fbNetworkManager, C111205Ji c111205Ji, C35291fi c35291fi, C111195Jh c111195Jh) {
        C02M.A05("CacheInstrumentationEventHandler.init", 709182393);
        try {
            c111215Jj.A01 = new C056602h(new C44825L7h(c111215Jj, 15));
            C1BN.A0A();
            c111215Jj.A00 = C18N.A08(C1CO.A08(), 36592339710378770L);
            c111215Jj.A07.set(true);
            C02M.A00(956995169);
            C111265Jo c111265Jo = new C111265Jo(c35291fi, c99284kQ, fbNetworkManager, c0Js, c476427v, c111225Jk, c57662i9, c111205Ji, c111255Jn, c111195Jh, c52r, c111215Jj, interfaceC51007OiR, executorService);
            synchronized (c111265Jo) {
                C111255Jn c111255Jn2 = c111265Jo.A0K;
                c111255Jn2.A01.execute(new C5K1(c111255Jn2, new C5K0(c111265Jo)));
            }
            return c111265Jo;
        } catch (Throwable th) {
            C02M.A00(-1928798740);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:366:0x1926  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x197e  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x19a7  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x19fb  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x1bfe  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x19b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x1974 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:508:0x196f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(Object obj, C45U c45u, int i, int i2) throws NumberFormatException {
        boolean z;
        List listA0p;
        int length;
        int i3;
        int iAxI;
        String str;
        Object[] objArr;
        Object objValueOf;
        List listA0p2;
        String[] strArr;
        int length2;
        int i4;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Number number;
        Number number2;
        Number number3;
        Number number4;
        Number number5;
        boolean z2;
        switch (i2) {
            case 343:
                return new C138246dg();
            case 344:
                return new C138526eC();
            case 345:
                return new C138696eb(c45u);
            case 346:
                return new C140826iL();
            case 347:
                return new C140836iM();
            case 348:
                return new C140946iX();
            case 349:
                return new C143076mW();
            case 350:
                if (((Boolean) C28231Dh.A01((Context) obj, 49166)).booleanValue()) {
                    C272118f.A01(131140);
                    z = "256002347743983".equals(String.valueOf(350685531728L)) ^ true;
                }
                return Boolean.valueOf(z);
            case 351:
                return new C99284kQ();
            case 352:
                return new C6JB();
            case 353:
                return new C188788v4();
            case 354:
                return new C111205Ji();
            case 355:
                return new AbstractC63452u2() { // from class: X.5Jh
                    @Override // p000X.AbstractC63452u2
                    public String A03() {
                        return "video_cachecounters";
                    }
                };
            case 356:
                return new C111245Jm();
            case 357:
                return new InterfaceC51007OiR() { // from class: X.5Jl
                    public final C111245Jm A01 = (C111245Jm) C272118f.A01(49508);
                    public final C273418w A00 = C273518x.A00(16494);
                    public final Set A02 = Collections.newSetFromMap(new ConcurrentHashMap());

                    private final QuickPerformanceLogger A00() {
                        return (QuickPerformanceLogger) this.A00.A00.get();
                    }

                    private final void A01(String str2, String str3, short s) {
                        if (A00().isMarkerOn(1902195)) {
                            MarkerEditor markerEditorWithMarker = A00().withMarker(1902195);
                            markerEditorWithMarker.annotate("end_reason_video_id", str2);
                            markerEditorWithMarker.annotate("end_reason", str3);
                            markerEditorWithMarker.markerEditingCompleted();
                            A00().markerEnd(1902195, s);
                            this.A02.clear();
                        }
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public synchronized void Bi9(String str2, Map map) {
                        C24750yX.A0G(map, 1);
                        this.A01.Bi9(str2, map);
                        if (A00().isMarkerOn(1902195)) {
                            MarkerEditor markerEditorWithMarker = A00().withMarker(1902195);
                            Iterator itA12 = AnonymousClass001.A12(map);
                            while (itA12.hasNext()) {
                                AbstractC93764aE.A0y(markerEditorWithMarker, itA12);
                            }
                            markerEditorWithMarker.markerEditingCompleted();
                        }
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public /* synthetic */ void BiA(C156997Xk c156997Xk, String str2) {
                        Bi9(str2, (Map) c156997Xk.A00.invoke());
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public synchronized void BiB(String str2, Map map) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(map, 1);
                        this.A01.BiB(str2, map);
                        if (A00().isMarkerOn(1902195)) {
                            MarkerEditor markerEditorWithMarker = A00().withMarker(1902195);
                            Iterator itA12 = AnonymousClass001.A12(map);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                markerEditorWithMarker.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                            }
                            markerEditorWithMarker.markerEditingCompleted();
                        }
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public synchronized void BiC(String str2, String str3, String str4) {
                        C24750yX.A0G(str2, 0);
                        this.A01.BiC(str2, str3, str4);
                        if (A00().isMarkerOn(1902195)) {
                            A00().markerAnnotate(1902195, str3, str4);
                        }
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public synchronized void BiM(String str2) {
                        this.A01.BiM(str2);
                        this.A02.remove(str2);
                        C1BN.A09();
                        A01(str2, "autoplay_cancelled", (short) 4);
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public synchronized void BiN(String str2, String str3) {
                        this.A01.BiN(str2, str3);
                        if (str3 == null) {
                            str3 = "autoplay_failed";
                        }
                        this.A02.remove(str2);
                        C1BN.A09();
                        A01(str2, str3, (short) 3);
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public void BiO(String str2, String str3) {
                        C24750yX.A0G(str2, 0);
                        this.A01.BiO(str2, str3);
                        if (A00().isMarkerOn(1902195)) {
                            A00().markerPoint(1902195, "play_request_received");
                        }
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public synchronized void BiP(String str2) {
                        this.A01.BiP(str2);
                        this.A02.remove(str2);
                        C1BN.A09();
                        A01(str2, "autoplay_succeeded", (short) 2);
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public synchronized void BiR(String str2, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 1);
                        this.A01.BiR(str2, str3);
                        if (A00().isMarkerOn(1902195)) {
                            A00().markerPoint(1902195, str3);
                        }
                    }

                    @Override // p000X.InterfaceC51007OiR
                    public void D6L(String str2, int i5) {
                        C24750yX.A0G(str2, 0);
                        this.A01.D6L(str2, i5);
                    }
                };
            case 358:
                C272118f.A01(147566);
                return C272118f.A01(49509);
            case 359:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C111195Jh c111195Jh = (C111195Jh) C272118f.A01(49507);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
                ExecutorService executorService = (ExecutorService) AbstractC272018e.A05(16419);
                C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
                C111205Ji c111205Ji = (C111205Ji) C272118f.A01(49506);
                FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
                C57662i9 c57662i9 = (C57662i9) C272118f.A01(16832);
                C0NH c0nh = (C0NH) C272118f.A01(65727);
                C476427v c476427v = (C476427v) C272118f.A01(67668);
                C99284kQ c99284kQ = (C99284kQ) C272118f.A01(49503);
                C0Js c0Js = (C0Js) C272118f.A01(65750);
                C52R c52r = (C52R) C272118f.A01(49274);
                C103434sb c103434sb = (C103434sb) C272118f.A01(147566);
                C111215Jj c111215Jj = (C111215Jj) C272118f.A01(131791);
                C111225Jk c111225Jk = (C111225Jk) C272118f.A01(66161);
                InterfaceC51007OiR interfaceC51007OiR = (InterfaceC51007OiR) C272118f.A01(49510);
                C111255Jn c111255Jn = new C111255Jn(c0nh, scheduledExecutorService, new C44825L7h(contextA00, 14));
                if (((MobileConfigUnsafeContext) C103434sb.A01(c103434sb)).Ac4(36310864733734509L) || ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb)).Ac4(36310864734062190L)) {
                    return A03(c111255Jn, interfaceC51007OiR, c111225Jk, executorService, c111215Jj, c52r, c0Js, c99284kQ, c476427v, c57662i9, fbNetworkManager, c111205Ji, c35291fi, c111195Jh);
                }
                C111265Jo c111265Jo = new C111265Jo(c35291fi, c99284kQ, fbNetworkManager, c0Js, c476427v, c111225Jk, c57662i9, c111205Ji, c111255Jn, c111195Jh, c52r, c111215Jj, interfaceC51007OiR, executorService);
                synchronized (c111265Jo) {
                    C111255Jn c111255Jn2 = c111265Jo.A0K;
                    c111255Jn2.A01.execute(new C5K1(c111255Jn2, new C5K0(c111265Jo)));
                }
                return c111265Jo;
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return new C50962Ohi();
            case 361:
                return new C188978vO();
            case 362:
                return new C6JA();
            case 363:
                return new C7n8() { // from class: X.6JO
                    public final C273418w A00 = C273518x.A00(16494);

                    private final EventBuilder A00(String str2, String str3, String str4, long j) {
                        EventBuilder level = C273418w.A0C(this.A00).markEventBuilder(1900624, str2).annotate("hero_player", str3).annotate("player_id", j).annotate(TraceFieldType.VideoId, str4).setLevel(7);
                        C24750yX.A0C(level);
                        return level;
                    }

                    @Override // p000X.C7n8
                    public void BgI(String str2, long j, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_cancelled", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BgJ(String str2, long j, String str3) {
                        AbstractC93754aD.A1K(str2, str3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_error", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BgK(String str2, long j, String str3) {
                        AbstractC93754aD.A1K(str2, str3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_paused", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BgL(String str2, long j, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_prepared", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BgM(String str2, long j, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_started_playing", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BgO(long j, String str2, long j2, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_pause", str2, str3, j).annotate("positionMs", j2).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BgQ(long j, String str2, long j2, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_play", str2, str3, j).annotate("positionMs", j2).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void Bgd(C132016Je c132016Je, String str2, String str3, long j) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        C24750yX.A0G(c132016Je, 3);
                        if (AbstractC131976Ja.A00()) {
                            EventBuilder eventBuilderAnnotate = A00("hero_prepare", str2, str3, j).annotate("is_groot_player", c132016Je.A0t);
                            C131986Jb c131986Jb = c132016Je.A0R;
                            eventBuilderAnnotate.annotate("video_type", c131986Jb.A08.toString()).annotate("play_origin", c131986Jb.A0C).annotate("play_subOrigin", c131986Jb.A0D).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void Bgz(String str2, long j, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_release", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void Bh1(String str2, long j, String str3) {
                        AbstractC93754aD.A1K(str2, str3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_releasesurface", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void Bh5(String str2, long j, String str3) {
                        AbstractC93754aD.A1K(str2, str3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_reset", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BhD(long j, String str2, int i5, String str3) {
                        AbstractC93754aD.A1K(str2, str3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_seekto", str2, str3, j).annotate("seek_time_ms", i5).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BhF(String str2, long j, String str3) {
                        AbstractC93754aD.A1K(str2, str3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_serviceconnected", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BhG(String str2, long j, String str3) {
                        AbstractC93754aD.A1K(str2, str3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_servicedisconnected", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BhH(String str2, long j, String str3) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_serviceplayerrelease", str2, str3, j).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BhI(String str2, long j, String str3, String str4) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        C24750yX.A0G(str4, 3);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_setsurface", str2, str3, j).annotate("surface", str4).report();
                        }
                    }

                    @Override // p000X.C7n8
                    public void BhJ(String str2, String str3, String str4, float f, long j, long j2) {
                        C24750yX.A0G(str2, 0);
                        C24750yX.A0G(str3, 2);
                        C24750yX.A0G(str4, 4);
                        if (AbstractC131976Ja.A00()) {
                            A00("hero_setvolume", str2, str3, j).annotate("volume", f).annotate("trigger", str4).annotate("positionMs", j2).report();
                        }
                    }
                };
            case 364:
                return new CallableC113585Ul();
            case 365:
                return new C5YX();
            case 366:
                Context contextA002 = FbInjector.A00();
                C272118f.A01(147563);
                C103434sb c103434sb2 = (C103434sb) C272118f.A01(147566);
                C115115bI c115115bI = (C115115bI) C272118f.A01(147564);
                C115135bK c115135bK = (C115135bK) C272118f.A01(147573);
                C115165bN c115165bN = (C115165bN) C272118f.A01(147569);
                Object objA01 = C272118f.A01(147570);
                Object objA05 = AbstractC272018e.A05(147568);
                C115195bQ c115195bQ = (C115195bQ) AbstractC272018e.A05(147567);
                Object objA052 = AbstractC272018e.A05(147572);
                C115215bS c115215bS = (C115215bS) AbstractC272018e.A05(147571);
                String str2 = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A00;
                String str3 = (String) AbstractC272018e.A05(98450);
                Context contextA003 = FbInjector.A00();
                C24750yX.A0C(contextA003);
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA003, 65552));
                C24750yX.A0F(contextA002);
                C115225bT c115225bT = new C115225bT();
                C24750yX.A0G(fbUserSessionA06, 0);
                C24750yX.A0G(contextA002, 3);
                C24750yX.A0G(c115165bN, 4);
                C24750yX.A0G(objA01, 5);
                C24750yX.A0G(c115215bS, 8);
                C24750yX.A0G(objA05, 9);
                C24750yX.A0G(c115195bQ, 10);
                C24750yX.A0G(objA052, 11);
                C1DO c1doA01 = C1DO.A01(new C1DO());
                c1doA01.A06 = true;
                Pair pair = new Pair(true, c1doA01.A04.A00.toString());
                String string = (C103434sb.A02(c103434sb2) ? contextA002.getCacheDir() : contextA002.getFilesDir()).toString();
                C24750yX.A0C(string);
                String string2 = (C103434sb.A02(c103434sb2) ? contextA002.getFilesDir() : contextA002.getCacheDir()).toString();
                C24750yX.A0C(string2);
                C115235bU c115235bU = new C115235bU();
                c115235bU.A0A = string;
                c115235bU.A0B = string2;
                c115235bU.A0L = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547740000560L);
                c115235bU.A0Q = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36311620617833946L);
                c115235bU.A05 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593095594476761L);
                c115235bU.A01 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AkJ(37156045547831535L);
                c115235bU.A0P = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36311620616261080L);
                boolean zAc4 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36311620617375193L);
                InterfaceC90164Io interfaceC90164IoA01 = C103434sb.A01(c103434sb2);
                if (zAc4) {
                    if (((MobileConfigUnsafeContext) interfaceC90164IoA01).Ac4(36323547741114680L)) {
                        String strBGD = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).BGD(36886497694451370L);
                        C24750yX.A0C(strBGD);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = AbstractC18130li.A0N(strBGD, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0).iterator();
                        while (it.hasNext()) {
                            List listA0N = AbstractC18130li.A0N((String) it.next(), new String[]{":"}, 0);
                            if (listA0N.size() == 2) {
                                arrayList.add(new Pair(Integer.valueOf(Integer.parseInt(AbstractC18130li.A0A((String) listA0N.get(0)).toString())), Integer.valueOf(Integer.parseInt(AbstractC18130li.A0A((String) listA0N.get(1)).toString()))));
                            }
                        }
                        AbstractC116675e3.A0F = C160467fY.A00;
                        C08540Fu c08540FuA0E = C05A.A0E();
                        EnumC116765eC enumC116765eC = EnumC116765eC.A03;
                        C24750yX.A0G(c08540FuA0E, 2);
                        EnumC116775eD enumC116775eD = EnumC116775eD.A0G;
                        EnumC116935eV enumC116935eV = EnumC116935eV.A0E;
                        Pair pair2 = (Pair) AbstractC12100Xa.A0a(arrayList, 1);
                        int iIntValue5 = -1;
                        C03R c03r = new C03R(enumC116935eV, Integer.valueOf((pair2 == null || (number5 = (Number) pair2.first) == null) ? -1 : number5.intValue()));
                        EnumC116935eV enumC116935eV2 = EnumC116935eV.A0F;
                        Pair pair3 = (Pair) AbstractC12100Xa.A0a(arrayList, 2);
                        AbstractC116675e3.A05 = new C116785eE(enumC116765eC, enumC116775eD, C05A.A0D(c03r, new C03R(enumC116935eV2, Integer.valueOf((pair3 == null || (number4 = (Number) pair3.first) == null) ? -1 : number4.intValue()))));
                        Pair pair4 = (Pair) AbstractC12100Xa.A0a(arrayList, 0);
                        C03R c03r2 = new C03R(enumC116935eV, Integer.valueOf(((pair4 == null || (number3 = (Number) pair4.second) == null) ? -1 : number3.intValue()) * Constants.LOAD_RESULT_NEED_REOPTIMIZATION));
                        Pair pair5 = (Pair) AbstractC12100Xa.A0a(arrayList, 1);
                        C03R c03r3 = new C03R(enumC116935eV2, Integer.valueOf(((pair5 == null || (number2 = (Number) pair5.second) == null) ? -1 : number2.intValue()) * Constants.LOAD_RESULT_NEED_REOPTIMIZATION));
                        EnumC116935eV enumC116935eV3 = EnumC116935eV.A0D;
                        Pair pair6 = (Pair) AbstractC12100Xa.A0a(arrayList, 2);
                        if (pair6 != null && (number = (Number) pair6.second) != null) {
                            iIntValue5 = number.intValue();
                        }
                        AbstractC116675e3.A00 = new C116785eE(enumC116765eC, enumC116775eD, C05A.A0D(c03r2, c03r3, new C03R(enumC116935eV3, Integer.valueOf(iIntValue5 * Constants.LOAD_RESULT_NEED_REOPTIMIZATION))));
                        iAxI = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593095592903895L);
                        Number number6 = (Number) AbstractC116675e3.A00.A02.get(enumC116935eV);
                        int i5 = -1;
                        if (number6 == null || (iIntValue = number6.intValue()) < -1) {
                            iIntValue = -1;
                        }
                        Number number7 = (Number) AbstractC116675e3.A00.A02.get(enumC116935eV2);
                        if (number7 == null || (iIntValue2 = number7.intValue()) < -1) {
                            iIntValue2 = -1;
                        }
                        Number number8 = (Number) AbstractC116675e3.A00.A02.get(enumC116935eV3);
                        if (number8 == null || (iIntValue3 = number8.intValue()) < -1) {
                            iIntValue3 = -1;
                        }
                        Number number9 = (Number) AbstractC116675e3.A05.A02.get(enumC116935eV);
                        if (number9 == null || (iIntValue4 = number9.intValue()) < -1) {
                            iIntValue4 = -1;
                        }
                        Number number10 = (Number) AbstractC116675e3.A05.A02.get(enumC116935eV2);
                        if (number10 != null) {
                            int iIntValue6 = number10.intValue();
                            if (iIntValue6 < -1) {
                                iIntValue6 = -1;
                            }
                            i5 = iIntValue6;
                        }
                        long jLongValue = ((Number) AbstractC116675e3.A0F.invoke()).longValue() / 1048576;
                        long j = iIntValue4;
                        if (jLongValue <= j) {
                            iAxI = iIntValue;
                        } else if (j < jLongValue && jLongValue <= i5) {
                            iAxI = iIntValue2;
                        } else if (jLongValue > i5) {
                            iAxI = iIntValue3;
                        }
                        str = "FbHeroPlayerConfig";
                        objArr = new Object[2];
                        objValueOf = AbstractC116675e3.A0C.invoke();
                    } else {
                        long jA07 = C05E.A01().A07(C0RG.A00);
                        int i6 = (int) (jA07 / 1048576);
                        String strBGD2 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).BGD(36874570570727793L);
                        C24750yX.A0C(strBGD2);
                        List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD2, 0);
                        if (listA04.isEmpty()) {
                            listA0p = C17700kr.A00;
                            String[] strArr2 = (String[]) listA0p.toArray(new String[0]);
                            TreeMap treeMap = new TreeMap();
                            length = strArr2.length;
                            i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                }
                                i3++;
                            }
                            Map.Entry entryFloorEntry = treeMap.floorEntry(Integer.valueOf(i6));
                            iAxI = (int) (entryFloorEntry == null ? ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593095592903895L) : ((Number) entryFloorEntry.getValue()).longValue() * 1048576);
                            str = "FbHeroPlayerConfig";
                            objArr = new Object[2];
                            objValueOf = Long.valueOf(jA07);
                        } else {
                            ListIterator listIterator = listA04.listIterator(listA04.size());
                            while (listIterator.hasPrevious()) {
                                if (((String) listIterator.previous()).length() != 0) {
                                    listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                                    String[] strArr22 = (String[]) listA0p.toArray(new String[0]);
                                    TreeMap treeMap2 = new TreeMap();
                                    length = strArr22.length;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < length) {
                                            String str4 = strArr22[i3];
                                            if (str4.length() != 0) {
                                                List listA042 = new C03L(":").A04(str4, 0);
                                                if (listA042.isEmpty()) {
                                                    listA0p2 = C17700kr.A00;
                                                    strArr = (String[]) listA0p2.toArray(new String[0]);
                                                    if (strArr.length != 2) {
                                                    }
                                                } else {
                                                    ListIterator listIterator2 = listA042.listIterator(listA042.size());
                                                    while (listIterator2.hasPrevious()) {
                                                        if (((String) listIterator2.previous()).length() != 0) {
                                                            listA0p2 = AbstractC12100Xa.A0p(listA042, listIterator2.nextIndex() + 1);
                                                            strArr = (String[]) listA0p2.toArray(new String[0]);
                                                            if (strArr.length != 2) {
                                                                treeMap2 = new TreeMap();
                                                            } else {
                                                                try {
                                                                    String str5 = strArr[0];
                                                                    int length3 = str5.length() - 1;
                                                                    int i7 = 0;
                                                                    boolean z3 = false;
                                                                    while (i7 <= length3) {
                                                                        int i8 = length3;
                                                                        if (!z3) {
                                                                            i8 = i7;
                                                                        }
                                                                        boolean z4 = C24750yX.A00(str5.charAt(i8), 32) <= 0;
                                                                        if (z3) {
                                                                            if (z4) {
                                                                                length3--;
                                                                            } else {
                                                                                int i9 = Integer.parseInt(str5.subSequence(i7, length3 + 1).toString());
                                                                                String str6 = strArr[1];
                                                                                length2 = str6.length() - 1;
                                                                                i4 = 0;
                                                                                boolean z5 = false;
                                                                                while (i4 <= length2) {
                                                                                    int i10 = length2;
                                                                                    if (!z5) {
                                                                                        i10 = i4;
                                                                                    }
                                                                                    boolean z6 = C24750yX.A00(str6.charAt(i10), 32) <= 0;
                                                                                    if (z5) {
                                                                                        if (z6) {
                                                                                            length2--;
                                                                                        } else {
                                                                                            treeMap2.put(Integer.valueOf(i9), Integer.valueOf(Integer.parseInt(str6.subSequence(i4, length2 + 1).toString())));
                                                                                        }
                                                                                    } else if (z6) {
                                                                                        i4++;
                                                                                    } else {
                                                                                        z5 = true;
                                                                                    }
                                                                                }
                                                                                treeMap2.put(Integer.valueOf(i9), Integer.valueOf(Integer.parseInt(str6.subSequence(i4, length2 + 1).toString())));
                                                                            }
                                                                        } else if (z4) {
                                                                            i7++;
                                                                        } else {
                                                                            z3 = true;
                                                                        }
                                                                    }
                                                                    int i92 = Integer.parseInt(str5.subSequence(i7, length3 + 1).toString());
                                                                    String str62 = strArr[1];
                                                                    length2 = str62.length() - 1;
                                                                    i4 = 0;
                                                                    boolean z52 = false;
                                                                    while (i4 <= length2) {
                                                                    }
                                                                    treeMap2.put(Integer.valueOf(i92), Integer.valueOf(Integer.parseInt(str62.subSequence(i4, length2 + 1).toString())));
                                                                } catch (NumberFormatException unused) {
                                                                    treeMap2 = new TreeMap();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    listA0p2 = C17700kr.A00;
                                                    strArr = (String[]) listA0p2.toArray(new String[0]);
                                                    if (strArr.length != 2) {
                                                    }
                                                }
                                            }
                                            i3++;
                                        }
                                    }
                                    Map.Entry entryFloorEntry2 = treeMap2.floorEntry(Integer.valueOf(i6));
                                    iAxI = (int) (entryFloorEntry2 == null ? ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593095592903895L) : ((Number) entryFloorEntry2.getValue()).longValue() * 1048576);
                                    str = "FbHeroPlayerConfig";
                                    objArr = new Object[2];
                                    objValueOf = Long.valueOf(jA07);
                                }
                            }
                            listA0p = C17700kr.A00;
                            String[] strArr222 = (String[]) listA0p.toArray(new String[0]);
                            TreeMap treeMap22 = new TreeMap();
                            length = strArr222.length;
                            i3 = 0;
                            while (true) {
                                if (i3 < length) {
                                }
                                i3++;
                            }
                            Map.Entry entryFloorEntry22 = treeMap22.floorEntry(Integer.valueOf(i6));
                            iAxI = (int) (entryFloorEntry22 == null ? ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593095592903895L) : ((Number) entryFloorEntry22.getValue()).longValue() * 1048576);
                            str = "FbHeroPlayerConfig";
                            objArr = new Object[2];
                            objValueOf = Long.valueOf(jA07);
                        }
                    }
                    objArr[0] = objValueOf;
                    objArr[1] = Integer.valueOf(iAxI);
                    AbstractC103564sq.A02(str, "availableStorageBytes: %s, cacheSizeInBytes %s", objArr);
                } else {
                    iAxI = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA01).AxI(36593095592903895L);
                }
                c115235bU.A03 = iAxI;
                c115235bU.A00 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AkJ(37156045546520814L);
                c115235bU.A04 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593095593034968L);
                c115235bU.A0K = true;
                c115235bU.A0J = ((MobileConfigUnsafeContext) C103434sb.A00(c103434sb2)).Ac4(2378186880001779952L);
                c115235bU.A0M = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36311629226315296L);
                c115235bU.A09 = 604800000L;
                c115235bU.A08 = 2400000L;
                c115235bU.A07 = 7200000L;
                c115235bU.A0F = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36310864733734509L);
                c115235bU.A0I = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36310864734062190L);
                c115235bU.A02 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592339710706451L);
                c115235bU.A06 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36594422740682955L);
                c115235bU.A0C = true;
                c115235bU.A0H = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36310864734258799L);
                c115235bU.A0O = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547739607341L);
                c115235bU.A0N = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547739935023L);
                c115235bU.A0E = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547740262706L);
                c115235bU.A0R = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547740393779L);
                c115235bU.A0M = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547740655925L);
                c115235bU.A0G = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547741442361L);
                c115235bU.A0D = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547741770042L);
                C115245bV c115245bVA00 = c115235bU.A00();
                int iA00 = C063805w.A00(contextA002);
                if (iA00 == 2011 || iA00 == 2012) {
                    z2 = true;
                } else {
                    z2 = false;
                    if (iA00 == 2013) {
                    }
                }
                C115255bW c115255bW = new C115255bW();
                c115255bW.A00 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36594469994498286L);
                c115255bW.A02 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36311556214754644L);
                String strBGD3 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).BGD(36875944971666062L);
                C24750yX.A0C(strBGD3);
                c115255bW.A01 = strBGD3;
                FbAutogeneratedSettings fbAutogeneratedSettings = new FbAutogeneratedSettings(c115255bW);
                C115265bY c115265bY = new C115265bY();
                c115265bY.A2v = fbAutogeneratedSettings;
                c115265bY.A7g = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36312947760437403L);
                c115265bY.A3n = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(2342154565425302863L);
                String strBGD4 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).BGD(36875897714049670L);
                C24750yX.A0C(strBGD4);
                c115265bY.A3L = AbstractC115455bs.A03(strBGD4);
                String strBGD5 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).BGD(36875897713984133L);
                C24750yX.A0C(strBGD5);
                c115265bY.A3K = AbstractC115455bs.A03(strBGD5);
                String strBGD6 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).BGD(36875897714115207L);
                C24750yX.A0C(strBGD6);
                c115265bY.A3M = AbstractC115455bs.A03(strBGD6);
                c115265bY.A1c = 4;
                c115265bY.A1q = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
                c115265bY.A3C = str3;
                c115265bY.A3D = str2;
                c115265bY.A1r = 0;
                c115265bY.A7q = false;
                c115265bY.A2s = c115245bVA00;
                c115265bY.A4c = true;
                c115265bY.A8O = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36323547740721462L);
                c115265bY.A8N = true;
                c115265bY.A1w = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593104185066720L);
                c115265bY.A24 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36593104199025893L);
                boolean zAc42 = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36311384394501157L);
                boolean z7 = false;
                int iAxI2 = ProcessErrorMonitorANRDetector.START_DELAY_MS;
                int i11 = 7000;
                float fAkJ = 1.5f;
                int iAxI3 = 5000;
                int iAxI4 = 8000;
                float fAkJ2 = 1.5f;
                int iAxI5 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859369047129L);
                int iAxI6 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859369112666L);
                float fAkJ3 = (float) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AkJ(37155809322402007L);
                int iAxI7 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859369178203L);
                int iAxI8 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859369243740L);
                int iAxI9 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859369309277L);
                float fAkJ4 = (float) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AkJ(37155809322860760L);
                int iAxI10 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859369374814L);
                float f = c103434sb2.A08;
                float f2 = c103434sb2.A07;
                if (zAc42) {
                    z7 = true;
                    iAxI2 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859371144288L);
                    i11 = 6000;
                    fAkJ = (float) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AkJ(37155809324695770L);
                    iAxI3 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859371340897L);
                    iAxI4 = (int) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AxI(36592859371013215L);
                    fAkJ2 = (float) ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).AkJ(37155809324499161L);
                }
                c115265bY.A2x = new C115295bc(fAkJ3, fAkJ4, f, f2, fAkJ, fAkJ2, iAxI5, iAxI6, iAxI7, iAxI8, iAxI9, iAxI10, iAxI2, i11, iAxI3, iAxI4, z7);
                c115265bY.A7m = ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb2)).Ac4(36311629210455570L);
                C115305bd c115305bd = new C115305bd();
                c115305bd.A0z = C1Vd.A00(AbstractC115465bt.A00, C115165bN.A00(c115165bN), Integer.MAX_VALUE);
                c115305bd.A10 = C1Vd.A00(AbstractC115465bt.A01, C115165bN.A00(c115165bN), Integer.MAX_VALUE);
                c115305bd.A0x = 100000000;
                c115305bd.A0y = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                c115305bd.A0w = C1Vd.A00(AbstractC115465bt.A03, C115165bN.A00(c115165bN), 50000);
                c115305bd.A0v = C1Vd.A00(AbstractC115465bt.A02, C115165bN.A00(c115165bN), 25000);
                c115305bd.A16 = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266677125792L);
                c115305bd.A17 = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266677191329L);
                c115305bd.A0K = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216631660642L);
                c115305bd.A0M = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216632905828L);
                c115305bd.A0T = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216633036901L);
                c115305bd.A0N = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216618291293L);
                c115305bd.A0X = 8000;
                c115305bd.A1B = 7000;
                c115305bd.A0W = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266665067163L);
                c115305bd.A1Q = true;
                c115305bd.A12 = 30;
                c115305bd.A1F = true;
                c115305bd.A14 = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266679222946L);
                c115305bd.A0U = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216627073121L);
                c115305bd.A1K = true;
                c115305bd.A1L = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(2342153800914306462L);
                c115305bd.A1T = true;
                c115305bd.A1k = true;
                c115165bN.A00.A00.get();
                c115305bd.A1X = true;
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                C0M4 c0m4 = c115165bN.A01.A00;
                c115305bd.A0O = (float) ((MobileConfigUnsafeContext) ((C115145bL) c0m4.get()).A01).AkJ(37155319702814880L);
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                c115305bd.A0P = (float) ((MobileConfigUnsafeContext) ((C115145bL) c0m4.get()).A01).AkJ(37155319702880417L);
                c0m4.get();
                c115305bd.A0L = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155319735189666L);
                c115305bd.A0R = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216624582750L);
                c115305bd.A0S = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216626286687L);
                c115305bd.A1R = true;
                c115305bd.A1S = true;
                c115305bd.A1O = true;
                c115305bd.A1P = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791716799927L);
                c115305bd.A1U = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791716931001L);
                c115305bd.A1G = true;
                c115305bd.A1N = true;
                c115305bd.A01 = 0.02f;
                c115305bd.A00 = 0.02f;
                c115305bd.A02 = 0.02f;
                c115305bd.A1l = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36323938583270303L);
                c115305bd.A0J = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216627007584L);
                c115305bd.A11 = 6000;
                c115305bd.A19 = 2000;
                c115305bd.A1h = true;
                c115305bd.A03 = 3.5f;
                c115305bd.A04 = 0.9f;
                c115305bd.A0u = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266677060255L);
                c115305bd.A18 = 6000;
                c115305bd.A1o = true;
                c115305bd.A1A = 30;
                c115305bd.A13 = 30;
                c115305bd.A15 = 25;
                c115305bd.A1q = true;
                c115305bd.A0Q = 6.5f;
                c115305bd.A1n = true;
                c115305bd.A1i = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791707559335L);
                C115165bN.A01(c115165bN);
                c115305bd.A0d = 100000000;
                C115165bN.A01(c115165bN);
                c115305bd.A0e = 100000000;
                C115165bN.A01(c115165bN);
                c115305bd.A0f = 720;
                C115165bN.A01(c115165bN);
                c115305bd.A0g = 720;
                C115165bN.A01(c115165bN);
                C115165bN.A01(c115165bN);
                c115305bd.A0c = 15000;
                C115165bN.A01(c115165bN);
                C115165bN.A01(c115165bN);
                c115305bd.A0q = 55;
                c115305bd.A0r = 35;
                c115305bd.A0E = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220932001938L);
                c115305bd.A0C = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220932591766L);
                c115305bd.A0D = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220931936401L);
                c115305bd.A0F = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220932657303L);
                c115305bd.A1e = true;
                c115305bd.A1f = true;
                c115305bd.A0H = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220931018896L);
                c115305bd.A1a = true;
                c115305bd.A0a = 350000;
                c115305bd.A0n = 7000;
                c115305bd.A0j = 1100;
                c115305bd.A0p = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                c115305bd.A0m = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
                c115305bd.A0i = 2100;
                c115305bd.A0o = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                c115305bd.A0l = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                c115305bd.A0k = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592270975959758L);
                c115305bd.A0G = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220929446030L);
                c115305bd.A1d = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(2342153805214778827L);
                c115305bd.A0I = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220930429071L);
                c115305bd.A1g = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36323938583139230L);
                c115305bd.A1D = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266675618460L);
                c115305bd.A1E = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266675683997L);
                C115165bN.A01(c115165bN);
                c115305bd.A05 = 0.5f;
                C115165bN.A01(c115165bN);
                c115305bd.A06 = 0.75f;
                C115165bN.A01(c115165bN);
                c115305bd.A0Y = 6;
                c115305bd.A1H = true;
                c115305bd.A1I = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36323547740852535L);
                c115305bd.A0V = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                c115305bd.A0h = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266676077214L);
                c115305bd.A0t = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592270978122447L);
                c115305bd.A1V = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36323938583073693L);
                c115305bd.A1m = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791701464479L);
                c115305bd.A0A = 3.5f;
                c115305bd.A0B = 0.5f;
                c115305bd.A0b = ProcessErrorMonitorANRDetector.START_DELAY_MS;
                c115305bd.A0s = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592270978319056L);
                c115305bd.A1c = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310796002198988L);
                c115305bd.A1b = true;
                c115305bd.A1Z = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310796002264525L);
                c115305bd.A0Z = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592270978777809L);
                c115305bd.A08 = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220932133012L);
                c115305bd.A07 = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220932067475L);
                c115305bd.A09 = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220932264085L);
                c115305bd.A1J = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791702644128L);
                c115305bd.A1j = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791704282530L);
                c115305bd.A1Y = true;
                c115305bd.A1C = 10000L;
                c115305bd.A1M = true;
                c115305bd.A1W = true;
                c115305bd.A1r = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791713654191L);
                c115305bd.A1p = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791713719728L);
                C115315be c115315be = new C115315be(c115305bd);
                c115315be.systemicRiskEnable = true;
                c115315be.systemicRiskEnableForStories = true;
                c115315be.systemicRiskEnableForPrefetch = true;
                c115315be.systemicRiskLowMosFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216634347624L);
                c115315be.systemicRiskFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216634282087L);
                c115315be.systemicRiskAvgSegmentDurationMs = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266680533667L);
                c115315be.liveSystemicRiskEnable = true;
                c115315be.liveSystemicRiskAvgSegmentDurationMs = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592270979629779L);
                c115315be.liveSystemicRiskFactor = 2.4d;
                c115315be.liveSystemicRiskLowMosFactor = 1.2d;
                c115315be.systemicRiskMaxLookaheadDurationMs = 0;
                c115315be.liveSystemicRiskMaxLookaheadDurationMs = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592270980088532L);
                c115315be.enableDynamicClientSignalBasedABRTuning = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717389755L);
                c115315be.signalBasedStallRiskFactorUpperBound = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216647389320L);
                c115315be.stallRiskFactorForCongestionOnCell = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216648568972L);
                c115315be.stallRiskFactorForCongestionOnWifi = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216648634509L);
                c115315be.systemicRiskAudioEnable = true;
                c115315be.systemicRiskAudioEnableABR = true;
                c115315be.systemicRiskAudioEnableDynOtherBitrate = true;
                c115315be.systemicRiskAudioFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216639787126L);
                c115315be.systemicRiskAudioLowMosFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216639852663L);
                c115315be.systemicRiskAudioBitrateBoostFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216639918200L);
                c115315be.systemicRiskAudioOtherBitrate = 0;
                c115315be.liveSystemicRiskAudioEnable = true;
                c115315be.liveSystemicRiskAudioEnableABR = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791710049706L);
                c115315be.liveSystemicRiskAudioEnableDynOtherBitrate = true;
                c115315be.liveSystemicRiskAudioFactor = 3.0d;
                c115315be.liveSystemicRiskAudioLowMosFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216640376953L);
                c115315be.liveSystemicRiskAudioBitrateBoostFactor = 3.0d;
                c115315be.liveSystemicRiskAudioOtherBitrate = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266687152814L);
                c115315be.enableAudioBandwidthSamples = false;
                c115315be.shouldDeprecateLiveInitialABR = true;
                c115315be.shouldUseLowPassWithWeightedEMAForBWEstimation = true;
                c115315be.shouldUseLowPassEMAForBWEstimation = false;
                c115315be.maxAlphaLowPassEMABwUp = 0.5d;
                c115315be.maxAlphaLowPassEMABwDown = 2.4d;
                c115315be.maxAlphaLowPassEMATtfbUp = 1.2d;
                c115315be.maxAlphaLowPassEMATtfbDown = 0.5d;
                c115315be.shouldUseLowPassEMAAsymmetryForBWEstimation = true;
                c115315be.maxAlphaLowPassEMABwVol = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216635134057L);
                c115315be.maxAlphaLowPassEMATtfbVol = 0.0d;
                c115315be.liveShouldUseLowPassWithWeightedEMAForBWEstimation = true;
                c115315be.liveShouldUseLowPassEMAForBWEstimation = false;
                c115315be.liveMaxAlphaLowPassEMABwUp = 0.5d;
                c115315be.liveMaxAlphaLowPassEMABwDown = 1.2d;
                c115315be.liveMaxAlphaLowPassEMATtfbUp = 3.2d;
                c115315be.liveMaxAlphaLowPassEMATtfbDown = 0.5d;
                c115315be.liveShouldUseLowPassEMAAsymmetryForBWEstimation = true;
                c115315be.liveMaxAlphaLowPassEMABwVol = 0.0d;
                c115315be.liveMaxAlphaLowPassEMATtfbVol = 0.0d;
                c115315be.virtualBufferPercent = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216635527274L);
                c115315be.liveVirtualBufferPercent = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155220934754457L);
                c115315be.liveLSBVirtualBufferPercent = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155023357411399L);
                c115315be.liveULSBVirtualBufferPercent = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155023370059850L);
                c115315be.shouldUseFreshAbrEvaluatorPerLivePrefetch = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791705462180L);
                c115315be.liveUseRiskRewardRatio = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791705789862L);
                c115315be.liveSelectIntermediateFormatRiskRewardBased = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791705658789L);
                c115315be.liveRiskRewardRatioLowerBound = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216635854955L);
                c115315be.liveRiskRewardRatioUpperBound = (float) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216635986028L);
                c115315be.liveRiskRewardRatioBufferLimitMs = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266682630820L);
                c115315be.liveRiskAdjFactor = 1.6d;
                c115315be.liveAudioRiskAdjFactor = 2.0d;
                c115315be.riskAdjFactor = 0.0d;
                c115315be.audioRiskAdjFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216641425530L);
                c115315be.liveUserLowLatencyRiskAdjFactor = 0.0d;
                c115315be.liveUserUltraLowLatencyRiskAdjFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216642867324L);
                c115315be.liveUserLowLatencySystemicRiskFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216639524981L);
                c115315be.liveUserUltraLowLatencySystemicRiskFactor = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216642932861L);
                c115315be.ultraLowLatencyAdjustedLowestQualityIndex = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266689708722L);
                c115315be.liveUseMaxBitrateForAOCIfLower = true;
                c115315be.liveUseMaxBitrateForABRIfLower = true;
                c115315be.abrDurationForIntentional = 0L;
                c115315be.liveAbrDurationForIntentional = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                c115315be.updateFormatsWithIntentionChange = false;
                c115315be.liveUpdateFormatsWithIntentionChange = true;
                c115315be.usePersonalizedVirtualBuffer = false;
                c115315be.liveUsePersonalizedVirtualBuffer = true;
                c115315be.personalizedVirtualBufferPercent = 0.1d;
                c115315be.livePersonalizedVirtualBufferPercent = 0.1d;
                c115315be.usePersonalizedRiskMultipliers = false;
                c115315be.liveUsePersonalizedRiskMultipliers = false;
                c115315be.personalizedRiskMultiplierVeryConservative = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216636903536L);
                c115315be.personalizedRiskMultiplierConservative = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216636575853L);
                c115315be.personalizedRiskMultiplierAggressive = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216637624436L);
                c115315be.personalizedRiskMultiplierVeryAggressive = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216636641390L);
                c115315be.livePersonalizedRiskMultiplierVeryConservative = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216636969073L);
                c115315be.livePersonalizedRiskMultiplierConservative = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216637493363L);
                c115315be.livePersonalizedRiskMultiplierAggressive = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216637034610L);
                c115315be.livePersonalizedRiskMultiplierVeryAggressive = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216636837999L);
                c115315be.personalizedAggressiveStallDuration = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266683744935L);
                c115315be.personalizedVeryAggressiveStallDuration = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266683286181L);
                c115315be.personalizedConservativeStallDuration = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266683351718L);
                c115315be.usePersonalizedBWRiskConfPcts = false;
                c115315be.personalizedBWRiskConfPctVeryConservative = 85;
                c115315be.personalizedBWRiskConfPctConservative = 80;
                c115315be.personalizedBWRiskConfPctNormal = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266684662441L);
                c115315be.personalizedBWRiskConfPctAggressive = 70;
                c115315be.personalizedBWRiskConfPctVeryAggressive = 65;
                c115315be.liveUsePersonalizedBWRiskConfPcts = false;
                c115315be.livePersonalizedBWRiskConfPctVeryConservative = 85;
                c115315be.livePersonalizedBWRiskConfPctConservative = 80;
                c115315be.livePersonalizedBWRiskConfPctNormal = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266684596904L);
                c115315be.livePersonalizedBWRiskConfPctAggressive = 70;
                c115315be.livePersonalizedBWRiskConfPctVeryAggressive = 65;
                c115315be.liveDefaultBwRiskConfPct = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266685711019L);
                c115315be.defaultBwRiskConfPct = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266685842093L);
                c115315be.liveHighBwRiskConfPct = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266685645482L);
                c115315be.liveHighBwRiskConfPctUltraLowLatency = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266689577649L);
                c115315be.highBwRiskConfPct = (int) ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266685776556L);
                c115315be.shouldUseServerSideGoodput = false;
                c115315be.ttfbMsecWithServerSideGoodput = -1;
                c115315be.shouldLogInbandTelemetryBweDebugString = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791708870056L);
                c115315be.maxNumberSmallBwSamplesIgnored = 0;
                c115315be.enableInitialBWStdDevFix = true;
                c115315be.bwWeightLimitForBWEDampening = 800.0f;
                c115315be.ttfbWeightLimitForBWEDampening = 300.0f;
                c115315be.enableConfRiskBwCache = true;
                c115315be.shouldDeleteNonSR = true;
                c115315be.systemicRiskModMosFactor = 1.3d;
                c115315be.modBwRiskConfPct = 75;
                c115315be.enableSmartCacheOverride = false;
                c115315be.smartCacheOverrideThreshold = 0.4d;
                c115315be.enableSmartCachePrefetchOverride = false;
                c115315be.smartCacheOverridePrefetchThreshold = 0.4d;
                c115315be.overrideCacheWhenHighMos = false;
                c115315be.highOrBetterMosThreshold = 66.0d;
                c115315be.overrideCacheWhenHighMosForPrefetch = false;
                c115315be.enableDelayedPrefetchQualitySelection = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310894794114718L);
                c115315be.riskRewardRatioUpperBoundSfv = 5.0f;
                c115315be.enableMosOverride = true;
                c115315be.enableMosOverrideLive = true;
                c115315be.xplatUseLowPassFilter = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(2342153800926823854L);
                c115315be.xplatLowPassFilterAlphaMultiplier = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216643326078L);
                c115315be.xplatWindowSizeSeconds = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266689970867L);
                c115315be.xplatWindowMinSamples = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266690036404L);
                c115315be.xplatSizeThreshBytes = 10000L;
                c115315be.xplatAlphaBitrate = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216643653759L);
                c115315be.xplatAlphaLatency = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216643719296L);
                c115315be.xplatMaxNumSmallSamplesIgnored = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266690167478L);
                c115315be.modWatchableMos = 85;
                c115315be.honorDefaultBandwidthWhenNoEstimate = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791718634950L);
                c115315be.defaultInitialBitrateWhenNoEstimate = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266695279304L);
                c115315be.enableQoERationalGamblerABR = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791713785265L);
                c115315be.enableQoERationalGamblerABRForAudio = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791713850802L);
                c115315be.minRationalGamblerMultiplier = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216644046977L);
                c115315be.maxRationalGamblerMultiplier = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216644112514L);
                c115315be.minBufferDurationMsRationalGambler = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                c115315be.maxRationalGamblerABREvaluationDurationMs = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266691216055L);
                if (c115315be.enableQoERationalGamblerABR || c115315be.enableQoERationalGamblerABRForAudio) {
                    c115315be.enableManifestBasedABRTuning = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717193146L);
                    c115315be.enableManifestBasedABRQualityRewardCurveTuning = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717586366L);
                    c115315be.enableAudioManifestBasedABRTuning = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717520829L);
                    c115315be.enableWifiBasedSidneeRewardTuning = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791716603317L);
                    C116145dC c116145dC = new C116145dC();
                    c115315be.rationalGamblerConfig = c116145dC;
                    c116145dC.A0A = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692526786L);
                    C116145dC c116145dC2 = c115315be.rationalGamblerConfig;
                    if (c116145dC2 != null) {
                        c116145dC2.A08 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266691871418L);
                    }
                    C116145dC c116145dC3 = c115315be.rationalGamblerConfig;
                    if (c116145dC3 != null) {
                        c116145dC3.A07 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692068028L);
                    }
                    C116145dC c116145dC4 = c115315be.rationalGamblerConfig;
                    if (c116145dC4 != null) {
                        c116145dC4.A04 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216645161093L);
                    }
                    C116145dC c116145dC5 = c115315be.rationalGamblerConfig;
                    if (c116145dC5 != null) {
                        c116145dC5.A05 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692330176L);
                    }
                    C116145dC c116145dC6 = c115315be.rationalGamblerConfig;
                    if (c116145dC6 != null) {
                        c116145dC6.A0C = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692133565L);
                    }
                    C116145dC c116145dC7 = c115315be.rationalGamblerConfig;
                    if (c116145dC7 != null) {
                        c116145dC7.A0B = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692395713L);
                    }
                    C116145dC c116145dC8 = c115315be.rationalGamblerConfig;
                    if (c116145dC8 != null) {
                        c116145dC8.A0N = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741668319419L);
                    }
                    C116145dC c116145dC9 = c115315be.rationalGamblerConfig;
                    if (c116145dC9 != null) {
                        c116145dC9.A0H = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266691412665L);
                    }
                    C116145dC c116145dC10 = c115315be.rationalGamblerConfig;
                    if (c116145dC10 != null) {
                        c116145dC10.A06 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692199102L);
                    }
                    C116145dC c116145dC11 = c115315be.rationalGamblerConfig;
                    if (c116145dC11 != null) {
                        c116145dC11.A09 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692002491L);
                    }
                    C116145dC c116145dC12 = c115315be.rationalGamblerConfig;
                    if (c116145dC12 != null) {
                        c116145dC12.A0J = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669171389L);
                    }
                    C116145dC c116145dC13 = c115315be.rationalGamblerConfig;
                    if (c116145dC13 != null) {
                        c116145dC13.A0K = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741668188346L);
                    }
                    C116145dC c116145dC14 = c115315be.rationalGamblerConfig;
                    if (c116145dC14 != null) {
                        c116145dC14.A0L = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741668384956L);
                    }
                    C116145dC c116145dC15 = c115315be.rationalGamblerConfig;
                    if (c116145dC15 != null) {
                        c116145dC15.A0D = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266691347128L);
                    }
                    C116145dC c116145dC16 = c115315be.rationalGamblerConfig;
                    if (c116145dC16 != null) {
                        c116145dC16.A01 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216644702339L);
                    }
                    C116145dC c116145dC17 = c115315be.rationalGamblerConfig;
                    if (c116145dC17 != null) {
                        c116145dC17.A02 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216645226630L);
                    }
                    C116145dC c116145dC18 = c115315be.rationalGamblerConfig;
                    if (c116145dC18 != null) {
                        c116145dC18.A00 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216645357703L);
                    }
                    C116145dC c116145dC19 = c115315be.rationalGamblerConfig;
                    if (c116145dC19 != null) {
                        c116145dC19.A03 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216644964484L);
                    }
                    C116145dC c116145dC20 = c115315be.rationalGamblerConfig;
                    if (c116145dC20 != null) {
                        c116145dC20.A0F = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692264639L);
                    }
                    C116145dC c116145dC21 = c115315be.rationalGamblerConfig;
                    if (c116145dC21 != null) {
                        c116145dC21.A0G = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266693771972L);
                    }
                    C116145dC c116145dC22 = c115315be.rationalGamblerConfig;
                    if (c116145dC22 != null) {
                        c116145dC22.A0I = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669302462L);
                    }
                    C116145dC c116145dC23 = c115315be.rationalGamblerConfig;
                    if (c116145dC23 != null) {
                        c116145dC23.A0E = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266693837509L);
                    }
                    C116145dC c116145dC24 = c115315be.rationalGamblerConfig;
                    if (c116145dC24 != null) {
                        c116145dC24.A0M = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669826753L);
                    }
                    C116145dC c116145dC25 = c115315be.rationalGamblerConfig;
                    if (c116145dC25 != null) {
                        c116145dC25.A0O = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669957826L);
                    }
                    C116145dC c116145dC26 = c115315be.rationalGamblerConfig;
                    if (c116145dC26 != null) {
                        c116145dC26.A0Q = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717455292L);
                    }
                    C116145dC c116145dC27 = c115315be.rationalGamblerConfig;
                    if (c116145dC27 != null) {
                        c116145dC27.A0P = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717651903L);
                    }
                    c115315be.enableOverallMOSBasedRewardSidnee = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791716341172L);
                    c115315be.enableDeviceHealthPenalty = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791716668854L);
                    c115315be.deviceAwareAbrConfig = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741670154435L);
                    c115315be.enableAdsTuningSidnee = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791716275635L);
                    C116145dC c116145dC28 = new C116145dC();
                    c115315be.adsRationalGamblerConfig = c116145dC28;
                    c116145dC28.A0A = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692526786L);
                    C116145dC c116145dC29 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC29 != null) {
                        c116145dC29.A08 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266691871418L);
                    }
                    C116145dC c116145dC30 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC30 != null) {
                        c116145dC30.A07 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692068028L);
                    }
                    C116145dC c116145dC31 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC31 != null) {
                        c116145dC31.A04 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216645161093L);
                    }
                    C116145dC c116145dC32 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC32 != null) {
                        c116145dC32.A05 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692330176L);
                    }
                    C116145dC c116145dC33 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC33 != null) {
                        c116145dC33.A0C = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692133565L);
                    }
                    C116145dC c116145dC34 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC34 != null) {
                        c116145dC34.A0B = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692395713L);
                    }
                    C116145dC c116145dC35 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC35 != null) {
                        c116145dC35.A0N = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741668319419L);
                    }
                    C116145dC c116145dC36 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC36 != null) {
                        c116145dC36.A0H = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266691412665L);
                    }
                    C116145dC c116145dC37 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC37 != null) {
                        c116145dC37.A06 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692199102L);
                    }
                    C116145dC c116145dC38 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC38 != null) {
                        c116145dC38.A09 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692002491L);
                    }
                    C116145dC c116145dC39 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC39 != null) {
                        c116145dC39.A0J = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669171389L);
                    }
                    C116145dC c116145dC40 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC40 != null) {
                        c116145dC40.A0D = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266691347128L);
                    }
                    C116145dC c116145dC41 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC41 != null) {
                        c116145dC41.A01 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216644702339L);
                    }
                    C116145dC c116145dC42 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC42 != null) {
                        c116145dC42.A02 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216645226630L);
                    }
                    C116145dC c116145dC43 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC43 != null) {
                        c116145dC43.A00 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216645357703L);
                    }
                    C116145dC c116145dC44 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC44 != null) {
                        c116145dC44.A03 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216644964484L);
                    }
                    C116145dC c116145dC45 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC45 != null) {
                        c116145dC45.A0I = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669302462L);
                    }
                    C116145dC c116145dC46 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC46 != null) {
                        c116145dC46.A0F = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266692788931L);
                    }
                    C116145dC c116145dC47 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC47 != null) {
                        c116145dC47.A0K = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669564607L);
                    }
                    C116145dC c116145dC48 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC48 != null) {
                        c116145dC48.A0L = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669630144L);
                    }
                    C116145dC c116145dC49 = c115315be.adsRationalGamblerConfig;
                    if (c116145dC49 != null) {
                        c116145dC49.A0O = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).BGD(36873741669957826L);
                    }
                    c115315be.viewportAwareAbrConfig = new C7Z7();
                    ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791718700487L);
                    C7Z7 c7z7 = c115315be.viewportAwareAbrConfig;
                    if (c7z7 != null) {
                        c7z7.A05 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717717440L);
                    }
                    C7Z7 c7z72 = c115315be.viewportAwareAbrConfig;
                    if (c7z72 != null) {
                        c7z72.A04 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717782977L);
                    }
                    C7Z7 c7z73 = c115315be.viewportAwareAbrConfig;
                    if (c7z73 != null) {
                        c7z73.A00 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216648372361L);
                    }
                    if (c115315be.viewportAwareAbrConfig != null) {
                        ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717848514L);
                    }
                    if (c115315be.viewportAwareAbrConfig != null) {
                        ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717914051L);
                    }
                    if (c115315be.viewportAwareAbrConfig != null) {
                        ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216648437898L);
                    }
                    C7Z7 c7z74 = c115315be.viewportAwareAbrConfig;
                    if (c7z74 != null) {
                        c7z74.A06 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791717979588L);
                    }
                    C7Z7 c7z75 = c115315be.viewportAwareAbrConfig;
                    if (c7z75 != null) {
                        c7z75.A04 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791718045125L);
                    }
                    C7Z7 c7z76 = c115315be.viewportAwareAbrConfig;
                    if (c7z76 != null) {
                        c7z76.A01 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AkJ(37155216648503435L);
                    }
                    C7Z7 c7z77 = c115315be.viewportAwareAbrConfig;
                    if (c7z77 != null) {
                        c7z77.A02 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266694820550L);
                    }
                    C7Z7 c7z78 = c115315be.viewportAwareAbrConfig;
                    if (c7z78 != null) {
                        c7z78.A03 = ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).AxI(36592266694886087L);
                    }
                    if (c115315be.viewportAwareAbrConfig != null) {
                        ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(36310791718766024L);
                    }
                    if (c115315be.viewportAwareAbrConfig != null) {
                        ((MobileConfigUnsafeContext) C115165bN.A00(c115165bN)).Ac4(2342153800932525513L);
                    }
                }
                return AbstractC115475bu.A00(pair, c115195bQ, c103434sb2, c115215bS, c115115bI, c115135bK, c115315be, c115265bY, c115225bT, z2);
            case 367:
                C115115bI c115115bI2 = (C115115bI) C272118f.A01(147564);
                C115135bK c115135bK2 = (C115135bK) C272118f.A01(147573);
                C115145bL c115145bL = (C115145bL) C272118f.A01(147565);
                HashMap map = new HashMap();
                map.put("dash.live_max_dash_segments_per_video_buffered", String.valueOf(c115115bI2.A00));
                map.put("dash.live_num_segments_prefetch", "4");
                map.put("dash.live_prefetch_max_retries", String.valueOf(0));
                map.put("progressive.throttling_buffer_low", String.valueOf(c115135bK2.A01));
                map.put("progressive.throttling_buffer_high", String.valueOf(c115135bK2.A00));
                if (FbInjector.A02 == null) {
                    return A05(map, c115135bK2, c115145bL);
                }
                Context context = FbInjector.A02;
                C24750yX.A0C(context);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                map.put("prefetch.prefetch_max_cache_file_size", String.valueOf(((MobileConfigUnsafeContext) c115145bL.A01).AxI(36592369768268585L)));
                map.put("prefetch.block_on_same_cache_key_timeout_ms", String.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36605022717025732L)));
                map.put("dash.use_liger_for_live", String.valueOf(c115135bK2.A03 ? 1 : 0));
                map.put("dash.use_liger_for_vod", String.valueOf(c115135bK2.A04 ? 1 : 0));
                map.put("dash.use_play_when_ready_for_load_control", ConstantsKt.CAMERA_ID_BACK);
                map.put("update_prefetch_priority", ConstantsKt.CAMERA_ID_BACK);
                map.put("dummy_default_setting", ConstantsKt.CAMERA_ID_BACK);
                return map;
            case 368:
                return new C1288265b(c45u);
            case 369:
                return AbstractC95184cx.A00(C0RG.A0C);
            case 370:
                return new AnonymousClass565(c45u);
            case 371:
                return new C5EW();
            case 372:
                return new C6IA();
            case 373:
                return new C117285fJ(c45u);
            case 374:
                return new C117365fR();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return new LAI() { // from class: X.5iz
                    public static final String __redex_internal_original_name = "FetchStickersMethod";
                    public final C142786m3 A00;

                    {
                        this.A00 = (C142786m3) C272118f.A01(49534);
                    }

                    @Override // p000X.LAF
                    public /* bridge */ /* synthetic */ C84783ws A09(Object obj2) {
                        FetchStickersParams fetchStickersParams = (FetchStickersParams) obj2;
                        if (fetchStickersParams == null) {
                            Preconditions.checkNotNull(fetchStickersParams);
                            throw C0RU.createAndThrow();
                        }
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        C142786m3 c142786m3 = this.A00;
                        C64352vo c64352vo = new C64352vo(124);
                        c142786m3.A06(c64352vo);
                        c64352vo.A05(fetchStickersParams.A01, "sticker_ids");
                        c64352vo.A05(Boolean.valueOf(fetchStickersParams.A00), "sticker_state_enabled");
                        return c64352vo;
                    }

                    @Override // p000X.LAI
                    public /* bridge */ /* synthetic */ Object A0A(Object obj2, Object obj3) {
                        HT4 ht4 = (HT4) obj3;
                        ImmutableList.Builder builder = new ImmutableList.Builder();
                        if (ht4 != null) {
                            C4GG it2 = ht4.A0c(104993457, C7IY.class, -1135955198).iterator();
                            while (it2.hasNext()) {
                                try {
                                    builder.add((Object) this.A00.A04((C7IY) it2.next()));
                                } catch (Exception e) {
                                    C18960nH.A05(C119005iz.class, "Error parsing sticker node", e);
                                }
                            }
                        }
                        return new FetchStickersResult(builder.build());
                    }
                };
            case 376:
                return new LAI() { // from class: X.5j0
                    public static final String __redex_internal_original_name = "FetchStickerPacksMethod";
                    public final C0M4 A00;
                    public final C142786m3 A01;

                    {
                        this.A00 = new C271918d(69152);
                        this.A01 = (C142786m3) C272118f.A01(49534);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
                    @Override // p000X.LAF
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ GraphQlQueryParamSet A08(Object obj2) {
                        boolean z8;
                        FetchStickerPacksApiParams fetchStickerPacksApiParams = (FetchStickerPacksApiParams) obj2;
                        HashMap mapA0w = AnonymousClass001.A0w();
                        AnonymousClass066.A00(fetchStickerPacksApiParams);
                        FetchStickerPacksParams fetchStickerPacksParams = fetchStickerPacksApiParams.A02;
                        if (!fetchStickerPacksParams.A04) {
                            z8 = fetchStickerPacksParams.A01.equals(EnumC142416lP.A02);
                        }
                        mapA0w.put("is_auto_downloadable", Boolean.valueOf(z8));
                        FetchStickerPacksParams fetchStickerPacksParams2 = fetchStickerPacksApiParams.A02;
                        mapA0w.put("is_promoted", Boolean.valueOf(fetchStickerPacksParams2.A07));
                        mapA0w.put("is_featured", Boolean.valueOf(fetchStickerPacksParams2.A05));
                        mapA0w.put("sticker_store_version", "M4");
                        String str7 = fetchStickerPacksApiParams.A03;
                        if (str7 != null) {
                            mapA0w.put("after", str7);
                        }
                        int i12 = fetchStickerPacksApiParams.A00;
                        if (i12 > 0) {
                            mapA0w.put("first", Integer.valueOf(i12));
                        }
                        if (fetchStickerPacksParams2.A06) {
                            mapA0w.put("update_time", Long.valueOf(fetchStickerPacksApiParams.A01));
                        }
                        C142786m3 c142786m3 = this.A01;
                        mapA0w.put("media_type", c142786m3.A02.booleanValue() ? "image/webp" : "image/png");
                        mapA0w.put("scaling_factor", c142786m3.A05());
                        String str8 = fetchStickerPacksParams2.A03;
                        if (str8 != null) {
                            mapA0w.put("interface", str8);
                        }
                        FbUserSession fbUserSessionA01 = C1BN.A01();
                        this.A00.get();
                        if (C18N.A1X(C1CO.A0A(fbUserSessionA01), 36310757328422231L) && fetchStickerPacksParams2.A01.equals(EnumC142416lP.A03)) {
                            AbstractC93734aB.A1U("include_invalid_packs", mapA0w, true);
                        }
                        return new GraphQlQueryParamSet(mapA0w);
                    }

                    @Override // p000X.LAF
                    public /* bridge */ /* synthetic */ C84783ws A09(Object obj2) {
                        int i12;
                        FetchStickerPacksApiParams fetchStickerPacksApiParams = (FetchStickerPacksApiParams) obj2;
                        AnonymousClass066.A00(fetchStickerPacksApiParams);
                        EnumC142416lP enumC142416lP = fetchStickerPacksApiParams.A02.A01;
                        int iOrdinal = enumC142416lP.ordinal();
                        if (iOrdinal == 0) {
                            i12 = 117;
                        } else if (iOrdinal == 1) {
                            i12 = 119;
                        } else {
                            if (iOrdinal != 2 && iOrdinal != 3) {
                                throw AnonymousClass002.A05(enumC142416lP, "Unrecognized sticker pack type: ", AnonymousClass001.A0k());
                            }
                            i12 = 126;
                        }
                        return new C64352vo(i12);
                    }

                    @Override // p000X.LAI
                    public /* bridge */ /* synthetic */ Object A0A(Object obj2, Object obj3) {
                        HT4 ht4;
                        HT4 ht4A0J;
                        HT4 ht4A0J2;
                        HT4 ht4A0J3;
                        HT4 ht4A0J4;
                        HT4 ht4A0J5;
                        HT4 ht4A0J6;
                        ImmutableList immutableListM410of = ImmutableList.m410of();
                        if (C58462jc.A07(-386812106, obj3)) {
                            HT4 ht42 = (HT4) ((HT4) obj3).A0O(C58462jc.class, 1052385908);
                            if (ht42 != null && (ht4A0J5 = C18N.A0J(ht42, C58462jc.class, 1462616927, -598273816)) != null && (ht4A0J6 = C18N.A0J(ht4A0J5, C58462jc.class, -1118243023, 597804162)) != null) {
                                immutableListM410of = ht4A0J6.A0a(-730789209, C7HF.class);
                            }
                        } else if (C58462jc.A07(-1858281759, obj3)) {
                            HT4 ht43 = (HT4) ((HT4) obj3).A0O(C58462jc.class, 1192900507);
                            if (ht43 != null && (ht4A0J3 = C18N.A0J(ht43, C58462jc.class, 1462616927, -1247457851)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, 552527712, 381803288)) != null) {
                                immutableListM410of = ht4A0J4.A0a(-730789209, C7HF.class);
                            }
                        } else if (C58462jc.A07(-1952596979, obj3) && (ht4 = (HT4) ((HT4) obj3).A0O(C58462jc.class, -2006986163)) != null && (ht4A0J = C18N.A0J(ht4, C58462jc.class, 1462616927, -1865555554)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 749393028, -1280743659)) != null) {
                            immutableListM410of = ht4A0J2.A0a(-730789209, C7HF.class);
                        }
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        C4GG it2 = immutableListM410of.iterator();
                        while (it2.hasNext()) {
                            try {
                                builderA0x.add((Object) C142786m3.A03((C7HF) it2.next()));
                            } catch (C160167f2 e) {
                                C18960nH.A06(C119015j0.class, "Invalid sticker pack received from server. Probably safe to ignore this.", e);
                            }
                        }
                        FetchStickerPacksResult fetchStickerPacksResult = FetchStickerPacksResult.A03;
                        return new FetchStickerPacksResult(builderA0x.build(), null);
                    }
                };
            case 377:
                return new C125095ue();
            case 378:
                return new C131226Fj(c45u);
            case 379:
                return new LAI() { // from class: X.6lO
                    public static final String __redex_internal_original_name = "FetchStickerPacksByIdMethod";
                    public final C142786m3 A00;

                    {
                        this.A00 = (C142786m3) C272118f.A01(49534);
                    }

                    @Override // p000X.LAF
                    public /* bridge */ /* synthetic */ C84783ws A09(Object obj2) {
                        FetchStickerPacksByIdParams fetchStickerPacksByIdParams = (FetchStickerPacksByIdParams) obj2;
                        Preconditions.checkNotNull(fetchStickerPacksByIdParams);
                        C64352vo c64352vo = new C64352vo(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                        ImmutableList immutableList = fetchStickerPacksByIdParams.A00;
                        C24750yX.A0G(immutableList, 0);
                        c64352vo.A04(immutableList, "pack_ids");
                        C142786m3 c142786m3 = this.A00;
                        c64352vo.A08("media_type", c142786m3.A02.booleanValue() ? "image/webp" : "image/png");
                        c64352vo.A07("scaling_factor", Double.valueOf(c142786m3.A05()));
                        return c64352vo;
                    }

                    @Override // p000X.LAI
                    public /* bridge */ /* synthetic */ Object A0A(Object obj2, Object obj3) {
                        HT4 ht4 = (HT4) obj3;
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        ImmutableMap.Builder builderA0O = C18O.A0O();
                        if (ht4 != null) {
                            C4GG it2 = ht4.A0a(-1650789265, C7HF.class).iterator();
                            while (it2.hasNext()) {
                                C7HF c7hf = (C7HF) it2.next();
                                if (c7hf != null) {
                                    try {
                                        StickerPack stickerPackA03 = C142786m3.A03(c7hf);
                                        builderA0x.add((Object) stickerPackA03);
                                        boolean booleanValue = c7hf.getBooleanValue(-237239854);
                                        boolean booleanValue2 = c7hf.getBooleanValue(-1234615273);
                                        FKn fKn = FKn.A04;
                                        if (booleanValue) {
                                            fKn = FKn.A02;
                                        } else if (booleanValue2) {
                                            fKn = FKn.A03;
                                        }
                                        builderA0O.put(stickerPackA03.A0B, fKn);
                                    } catch (C160167f2 e) {
                                        C18960nH.A06(C142406lO.class, "Invalid sticker pack received from server. Probably safe to ignore this.", e);
                                    }
                                }
                            }
                        }
                        FetchStickerPacksResult fetchStickerPacksResult = FetchStickerPacksResult.A03;
                        return new FetchStickerPacksResult(builderA0x.build(), builderA0O.build());
                    }
                };
            case 380:
                final FbUserSession fbUserSession2 = (FbUserSession) obj;
                return new C4G0(fbUserSession2) { // from class: X.6m1
                    public final FbUserSession A00;
                    public final C0M4 A01;
                    public final C0M4 A02;
                    public final C0M4 A03;
                    public final C139266fc A04;
                    public final C143396n3 A05;
                    public final C142776m2 A06;
                    public final C143366n0 A07;
                    public final C143316mv A08;
                    public final C143426n6 A09;
                    public final C0M4 A0A;
                    public final C0M4 A0B;
                    public final C0M4 A0C;

                    {
                        this.A06 = (C142776m2) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49533);
                        this.A08 = (C143316mv) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49535);
                        this.A02 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66772);
                        this.A05 = (C143396n3) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49542);
                        this.A07 = (C143366n0) C272118f.A01(49540);
                        this.A0B = new C271818c(101196);
                        this.A03 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 49545);
                        this.A01 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 69126);
                        this.A0A = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 99201);
                        this.A0C = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 67091);
                        this.A00 = fbUserSession2;
                        this.A04 = (C139266fc) C1C7.A04(fbUserSession2, 66663);
                        AbstractC272018e.A05(49544);
                        this.A09 = new C143426n6(fbUserSession2, FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    private OperationResult A00() {
                        GraphQLResult graphQLResult;
                        ImmutableList immutableListBuild;
                        C157837ah c157837ah = (C157837ah) this.A0A.get();
                        FbUserSession fbUserSession3 = this.A00;
                        synchronized (C1C7.A03(c157837ah.A02, fbUserSession3, 66663)) {
                        }
                        AbstractC272018e.A09(c157837ah.A02, 66026);
                        if (C19510oB.A09() || !C18N.A1X(C1CO.A08(), 36315288517486191L)) {
                            try {
                                C1OB c1obA02 = C1O9.A02(fbUserSession3);
                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                graphQlQueryParamSetA0U.A05("limit", 40);
                                graphQlQueryParamSetA0U.A05("num_ranks", 1);
                                graphQlQueryParamSetA0U.A07(ECE.A00(199), ImmutableList.m411of((Object) "MESSENGER_TRENDING_STICKERS"));
                                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30894Edj.class, null, C18M.A00(295), null, "fbandroid", null, -681094718, 0, 1315557270L, 1315557270L, false, true));
                                AbstractC93734aB.A1N(c84793wtA0F, 313698419837672L);
                                graphQLResult = (GraphQLResult) c1obA02.A06(c84793wtA0F).get();
                            } catch (Exception e) {
                                C18960nH.A05(C157837ah.class, "Exception fetching trending sticker ids", e);
                            }
                            if (graphQLResult != null) {
                                C30894Edj c30894Edj = (C30894Edj) ((AbstractC1519679d) graphQLResult).A03;
                                AnonymousClass066.A00(c30894Edj);
                                C30893Edi c30893Edi = (C30893Edi) c30894Edj.A0O(C30893Edi.class, -1892941202);
                                AnonymousClass066.A00(c30893Edi);
                                C30892Edh c30892Edh = (C30892Edh) c30893Edi.A0L(1432815320, C30892Edh.class, -843292644);
                                AnonymousClass066.A00(c30892Edh);
                                ImmutableList immutableListA0b = c30892Edh.A0b(-734024658, C30891Edg.class);
                                C24750yX.A0C(immutableListA0b);
                                AnonymousClass066.A04(C0DB.A00(immutableListA0b));
                                AnonymousClass066.A04(AbstractC93754aD.A1T(immutableListA0b.size(), 1));
                                C31642Eq5 c31642Eq5 = (C31642Eq5) ((C30891Edg) immutableListA0b.get(0)).A0T(C31642Eq5.class, -212466043);
                                AnonymousClass066.A00(c31642Eq5);
                                AnonymousClass066.A04("MESSENGER_TRENDING_STICKERS".equals(c31642Eq5.A0v(GraphQLStringDefUtil.A00(), "GraphQLMNetRankType", -1451977730)));
                                C157837ah.A03 = c31642Eq5.A0t(37109963);
                                C31641Eq4 c31641Eq4A0w = c31642Eq5.A0w();
                                AnonymousClass066.A00(c31641Eq4A0w);
                                C31640Eq3 c31640Eq3A0w = c31641Eq4A0w.A0w();
                                AnonymousClass066.A00(c31640Eq3A0w);
                                ImmutableList immutableListA0w = c31640Eq3A0w.A0w();
                                ImmutableList.Builder builder = ImmutableList.builder();
                                ArrayList arrayListA0v = AnonymousClass001.A0v(immutableListA0w);
                                Collections.sort(arrayListA0v, C157837ah.A04);
                                for (int i12 = 0; i12 < immutableListA0w.size(); i12++) {
                                    C31638Eq1 c31638Eq1A0w = ((C31639Eq2) arrayListA0v.get(i12)).A0w();
                                    AnonymousClass066.A00(c31638Eq1A0w);
                                    C30890Edf c30890EdfA0w = c31638Eq1A0w.A0w();
                                    AnonymousClass066.A00(c30890EdfA0w);
                                    String strA0t = c30890EdfA0w.A0t(-147132913);
                                    AnonymousClass066.A00(strA0t);
                                    builder.add((Object) strA0t);
                                }
                                immutableListBuild = builder.build();
                            } else {
                                immutableListBuild = ImmutableList.m410of();
                            }
                        } else {
                            C0M4 c0m42 = c157837ah.A00;
                            if (c0m42.get() == null || !((C48248Mxu) c0m42.get()).A00()) {
                            }
                        }
                        if (immutableListBuild.isEmpty()) {
                            return OperationResult.A02(EnumC37701k2.API_ERROR);
                        }
                        FetchStickersResult fetchStickersResultA04 = ((C143436n7) c157837ah.A01.get()).A04(fbUserSession3, new FetchStickersParams(C0RG.A01, immutableListBuild));
                        ImmutableList.m410of();
                        ImmutableList immutableList = fetchStickersResultA04.A00;
                        String strA00 = AbstractC36434HSp.A00(131);
                        C2N6.A07(immutableList, strA00);
                        String str7 = C157837ah.A03;
                        if (str7 == null) {
                            str7 = "";
                        }
                        FetchTrendingStickersMessengerResult fetchTrendingStickersMessengerResult = new FetchTrendingStickersMessengerResult();
                        fetchTrendingStickersMessengerResult.A01 = str7;
                        C2N6.A07(immutableList, strA00);
                        fetchTrendingStickersMessengerResult.A00 = immutableList;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return OperationResult.A05(fetchTrendingStickersMessengerResult);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:55:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    private OperationResult A01(C1NL c1nl) {
                        ImmutableList immutableListM410of;
                        C156987Xj c156987Xj;
                        GraphQLResult graphQLResult;
                        Object obj2;
                        boolean zA1S;
                        ImmutableList immutableListA0c;
                        FetchSelfieStickersParams fetchSelfieStickersParams = (FetchSelfieStickersParams) c1nl.A00.getParcelable("fetchSelfieStickers");
                        C7YN c7yn = (C7YN) this.A0C.get();
                        FbUserSession fbUserSession3 = this.A00;
                        if (fetchSelfieStickersParams == null) {
                            return OperationResult.A02(EnumC37701k2.API_ERROR);
                        }
                        Object objA03 = C1C7.A03(c7yn.A01, fbUserSession3, 66663);
                        C139266fc c139266fc = (C139266fc) objA03;
                        if (!fetchSelfieStickersParams.A00) {
                            synchronized (objA03) {
                                zA1S = AnonymousClass001.A1S(c139266fc.A03);
                            }
                            if (zA1S) {
                                c156987Xj = new C156987Xj();
                                synchronized (objA03) {
                                    immutableListA0c = c139266fc.A03;
                                    if (immutableListA0c == null) {
                                        immutableListA0c = C18N.A0c();
                                    }
                                }
                                c156987Xj.A00 = immutableListA0c;
                            } else {
                                try {
                                    c7yn.A00.get();
                                    C1OB c1obA02 = C1O9.A02(fbUserSession3);
                                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                    graphQlQueryParamSetA0U.A05("limit", 30);
                                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7I6.class, null, "FetchSelfieStickersInTrayQuery", null, "fbandroid", null, 1018736721, 0, 1751857098L, 1751857098L, false, true));
                                    AbstractC93734aB.A1N(c84793wtA0F, 313698419837672L);
                                    graphQLResult = (GraphQLResult) c1obA02.A03(c84793wtA0F).get();
                                } catch (Exception e) {
                                    C18960nH.A05(C7YN.class, "Exception fetching selfie stickers in tray", e);
                                }
                                if (graphQLResult == null || (obj2 = ((AbstractC1519679d) graphQLResult).A03) == null) {
                                    immutableListM410of = ImmutableList.m410of();
                                } else {
                                    ImmutableList immutableListA0c2 = ((C7I6) obj2).A0c(523125662, C7I5.class, -489766306);
                                    C24750yX.A0C(immutableListA0c2);
                                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                    Iterator<E> it2 = immutableListA0c2.iterator();
                                    while (it2.hasNext()) {
                                        C7I5 c7i5 = (C7I5) it2.next();
                                        if (c7i5.A0m() != null && ((C7I4) c7i5.A0L(696777252, C7I4.class, 1616330447)) != null && ((C7I4) c7i5.A0L(696777252, C7I4.class, 1616330447)).A0n() != null) {
                                            HashSet hashSetA0x = AnonymousClass001.A0x();
                                            String strA0m = c7i5.A0m();
                                            C2N6.A07(strA0m, "id");
                                            Uri uriA04 = C0C4.A04(((C7I4) c7i5.A0L(696777252, C7I4.class, 1616330447)).A0n());
                                            String strA00 = AbstractC50862Ofx.A00(275);
                                            C2N6.A07(uriA04, strA00);
                                            HashSet hashSetA0e = AbstractC93764aE.A0e(strA00, hashSetA0x, hashSetA0x);
                                            SelfieStickerItem selfieStickerItem = new SelfieStickerItem();
                                            C2N6.A07(strA0m, "id");
                                            selfieStickerItem.A01 = strA0m;
                                            selfieStickerItem.A00 = uriA04;
                                            selfieStickerItem.A02 = Collections.unmodifiableSet(hashSetA0e);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            builderA0x.add((Object) selfieStickerItem);
                                        }
                                    }
                                    immutableListM410of = builderA0x.build();
                                }
                                synchronized (objA03) {
                                    C24750yX.A0G(immutableListM410of, 0);
                                    c139266fc.A03 = immutableListM410of;
                                }
                                c156987Xj = new C156987Xj();
                                c156987Xj.A00 = immutableListM410of;
                            }
                        }
                        FetchSelfieStickersResult fetchSelfieStickersResult = new FetchSelfieStickersResult();
                        ImmutableList immutableList = c156987Xj.A00;
                        C2N6.A07(immutableList, "selfieStickers");
                        fetchSelfieStickersResult.A00 = immutableList;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return OperationResult.A05(fetchSelfieStickersResult);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    private OperationResult A02(C1NL c1nl) throws Exception {
                        Parcelable parcelable = c1nl.A00.getParcelable("fetchStickerPacksAndStickersParams");
                        Preconditions.checkNotNull(parcelable);
                        FetchStickerPacksAndStickersParams fetchStickerPacksAndStickersParams = (FetchStickerPacksAndStickersParams) parcelable;
                        EnumC142416lP enumC142416lP = fetchStickerPacksAndStickersParams.A01;
                        EnumC28211Dd enumC28211Dd = fetchStickerPacksAndStickersParams.A00;
                        C18P.A1I(enumC142416lP, enumC28211Dd);
                        FetchStickerPacksParams fetchStickerPacksParams = new FetchStickerPacksParams(enumC28211Dd, enumC142416lP, C0RG.A0C, null);
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("fetchStickerPacksParams", fetchStickerPacksParams);
                        String str7 = c1nl.A05;
                        C30261Mx c30261Mx = c1nl.A04;
                        CallerContext callerContext = c1nl.A02;
                        FbUserSession fbUserSession3 = c1nl.A01;
                        C30281Mz c30281Mz = c1nl.A03;
                        OperationResult operationResultBQf = BQf(new C1NL("fetch_sticker_packs", bundleA0G, str7, c30261Mx, callerContext, fbUserSession3, c30281Mz));
                        if (operationResultBQf.success) {
                            FetchStickerPacksResult fetchStickerPacksResult = (FetchStickerPacksResult) operationResultBQf.A0A();
                            if (fetchStickerPacksResult != null) {
                                Optional optional = fetchStickerPacksResult.A01;
                                ImmutableCollection immutableCollectionM410of = optional.isPresent() ? (ImmutableCollection) optional.get() : ImmutableList.m410of();
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                C4GG it2 = immutableCollectionM410of.iterator();
                                while (it2.hasNext()) {
                                    arrayListA0t.addAll(((StickerPack) it2.next()).A08);
                                }
                                FetchStickersParams fetchStickersParams = new FetchStickersParams(C0RG.A01, arrayListA0t);
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putParcelable("fetchStickersParams", fetchStickersParams);
                                operationResultBQf = BQf(new C1NL("fetch_stickers", bundleA0G2, str7, c30261Mx, callerContext, fbUserSession3, c30281Mz));
                                if (operationResultBQf.success) {
                                    FetchStickersResult fetchStickersResult = (FetchStickersResult) operationResultBQf.A0A();
                                    ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
                                    if (fetchStickersResult != null) {
                                        C4GG it3 = fetchStickersResult.A00.iterator();
                                        while (it3.hasNext()) {
                                            Sticker sticker = (Sticker) it3.next();
                                            arrayListMultimap.Cjv(sticker.A0F, sticker);
                                        }
                                    }
                                    ImmutableMap.Builder builderA0O = C18O.A0O();
                                    C4GG it4 = immutableCollectionM410of.iterator();
                                    while (it4.hasNext()) {
                                        String str8 = ((StickerPack) it4.next()).A0B;
                                        builderA0O.put(str8, ImmutableList.copyOf((Collection) arrayListMultimap.AWR(str8)));
                                    }
                                    Parcelable.Creator creator = FetchStickerPacksAndStickersResult.CREATOR;
                                    ImmutableMap immutableMapBuild = builderA0O.build();
                                    FetchStickerPacksAndStickersResult fetchStickerPacksAndStickersResult = new FetchStickerPacksAndStickersResult();
                                    fetchStickerPacksAndStickersResult.A00 = ImmutableList.copyOf((Collection) immutableCollectionM410of);
                                    fetchStickerPacksAndStickersResult.A01 = immutableMapBuild != null ? ImmutableMap.copyOf((Map) immutableMapBuild) : RegularImmutableMap.A03;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return OperationResult.A05(fetchStickerPacksAndStickersResult);
                                }
                            }
                        }
                        return operationResultBQf;
                    }

                    private OperationResult A03(C1NL c1nl) {
                        Object obj2;
                        HT4 ht4A0J;
                        C7Z0 c7z0 = (C7Z0) this.A02.get();
                        FbUserSession fbUserSession3 = this.A00;
                        FetchStickerSuggestionsParams fetchStickerSuggestionsParams = (FetchStickerSuggestionsParams) c1nl.A00.getParcelable("fetchStickerSuggestionsParams");
                        if (fetchStickerSuggestionsParams != null) {
                            C142786m3 c142786m3 = (C142786m3) c7z0.A01.get();
                            C64352vo c64352vo = new C64352vo(121);
                            String str7 = fetchStickerSuggestionsParams.A00;
                            if (str7 == null) {
                                str7 = "";
                            }
                            c64352vo.A08("locale", str7);
                            String str8 = fetchStickerSuggestionsParams.A01;
                            if (str8 == null) {
                                str8 = "";
                            }
                            c64352vo.A08("category", str8);
                            c64352vo.A08("media_type", c142786m3.A02.booleanValue() ? "image/webp" : "image/png");
                            c64352vo.A07("preview_size", Integer.valueOf(C142786m3.A00(c142786m3)));
                            c64352vo.A07("scaling_factor", Double.valueOf(Double.parseDouble(c142786m3.A05())));
                            c142786m3.A06(c64352vo);
                            C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                            c7z0.A02.get();
                            AbstractC1519679d abstractC1519679dA0C = AbstractC93764aE.A0C(fbUserSession3, c84793wtA00);
                            if (abstractC1519679dA0C != null && (obj2 = abstractC1519679dA0C.A03) != null && (ht4A0J = C18N.A0J((HT4) obj2, C58462jc.class, 675932909, 707847763)) != null && ht4A0J.A0c(-270511881, C7IY.class, -1833168549) != null) {
                                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                C4GG it2 = ht4A0J.A0c(-270511881, C7IY.class, -1833168549).iterator();
                                while (it2.hasNext()) {
                                    try {
                                        builderA0x.add((Object) ((C142786m3) c7z0.A01.get()).A04((C7IY) it2.next()));
                                    } catch (C160167f2 e) {
                                        C18960nH.A05(C7Z0.class, "Invalid sticker pack received from server. Probably safe to ignore this.", e);
                                    }
                                }
                                String strA0t = ht4A0J.A0t(1912933712);
                                String strA0t2 = ht4A0J.A0t(338683180);
                                ImmutableList immutableListBuild = builderA0x.build();
                                StickerSuggestionsResult stickerSuggestionsResult = new StickerSuggestionsResult();
                                stickerSuggestionsResult.A01 = strA0t;
                                stickerSuggestionsResult.A02 = strA0t2;
                                stickerSuggestionsResult.A00 = AbstractC93764aE.A0S(immutableListBuild);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return OperationResult.A05(stickerSuggestionsResult);
                            }
                        }
                        return OperationResult.A02(EnumC37701k2.API_ERROR);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    private OperationResult A04(C1NL c1nl) throws Throwable {
                        int i12;
                        int i13;
                        StickerPack stickerPack;
                        ImmutableList immutableListBuild;
                        C143316mv c143316mv = this.A08;
                        FbUserSession fbUserSession3 = this.A00;
                        FetchStickersByPackIdParams fetchStickersByPackIdParams = (FetchStickersByPackIdParams) c1nl.A00.getParcelable("fetchStickersByPackIdParams");
                        if (fetchStickersByPackIdParams == null) {
                            return OperationResult.A03(EnumC37701k2.OTHER, "Invalid parcelable key parameter");
                        }
                        String str7 = fetchStickersByPackIdParams.A00;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C139266fc c139266fc = (C139266fc) C1C7.A03(c143316mv.A00, fbUserSession3, 66663);
                        TriState triStateA01 = c139266fc.A01(str7);
                        C142846m9 c142846m9 = c143316mv.A05;
                        C24750yX.A0G(str7, 0);
                        EnumC142416lP enumC142416lP = EnumC142416lP.A03;
                        TriState triState = c142846m9.A0K(enumC142416lP) ? C142846m9.A05(c142846m9, enumC142416lP, str7) ? TriState.YES : TriState.NO : TriState.UNSET;
                        if (c139266fc.A0F(str7) && triStateA01.isSet() && triStateA01.asBoolean()) {
                            synchronized (c139266fc) {
                                if (c139266fc.A0F(str7)) {
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    StickerPack stickerPackA03 = c139266fc.A03(str7);
                                    if (stickerPackA03 != null) {
                                        C4GG c4ggA0e = C18N.A0e(stickerPackA03.A08);
                                        while (c4ggA0e.hasNext()) {
                                            Sticker stickerA02 = c139266fc.A02(AnonymousClass001.A0h(c4ggA0e));
                                            if (stickerA02 != null) {
                                                builder2.add((Object) stickerA02);
                                            }
                                        }
                                    }
                                    immutableListBuild = builder2.build();
                                } else {
                                    immutableListBuild = ImmutableList.m410of();
                                }
                                C24750yX.A0C(immutableListBuild);
                            }
                            builder.addAll(immutableListBuild);
                        } else if (c142846m9.A0L(str7) && triState.isSet() && triState.asBoolean()) {
                            C02M.A05("StickerPacksHandler handleFetchStickersByPackId fetch from db", 1603784954);
                            try {
                                C38171l0 c38171l0 = new C38171l0("pack_id", str7);
                                Cursor cursorRawQuery = AbstractC93734aB.A0E(c142846m9).rawQuery(AbstractC10760Rg.A0k(C142846m9.A05, "WHERE s.", c38171l0.A01()), c38171l0.A02());
                                C24750yX.A0C(cursorRawQuery);
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                try {
                                    int columnIndex = cursorRawQuery.getColumnIndex("sticker_id");
                                    int columnIndex2 = cursorRawQuery.getColumnIndex("label");
                                    int columnIndex3 = cursorRawQuery.getColumnIndex("sticker_pack_id");
                                    int columnIndex4 = cursorRawQuery.getColumnIndex("static_uri");
                                    int columnIndex5 = cursorRawQuery.getColumnIndex("animated_uri");
                                    int columnIndex6 = cursorRawQuery.getColumnIndex("keyframe2_uri");
                                    int columnIndex7 = cursorRawQuery.getColumnIndex("static_asset");
                                    int columnIndex8 = cursorRawQuery.getColumnIndex("animated_asset");
                                    int columnIndex9 = cursorRawQuery.getColumnIndex("preview_uri");
                                    int columnIndex10 = cursorRawQuery.getColumnIndex("preview_asset");
                                    int columnIndex11 = cursorRawQuery.getColumnIndex("is_comments_capable");
                                    int columnIndex12 = cursorRawQuery.getColumnIndex("is_composer_capable");
                                    int columnIndex13 = cursorRawQuery.getColumnIndex("is_messenger_capable");
                                    int columnIndex14 = cursorRawQuery.getColumnIndex("is_sms_capable");
                                    int columnIndex15 = cursorRawQuery.getColumnIndex("is_posts_capable");
                                    int columnIndex16 = cursorRawQuery.getColumnIndex("is_montage_capable");
                                    int columnIndex17 = cursorRawQuery.getColumnIndex("is_messenger_kids_capable");
                                    int columnIndex18 = cursorRawQuery.getColumnIndex("sticker_type");
                                    int columnIndex19 = cursorRawQuery.getColumnIndex("lottie_uri");
                                    int columnIndex20 = cursorRawQuery.getColumnIndex("is_avatar_studio_sticker");
                                    C143476nB c143476nB = new C143476nB();
                                    while (cursorRawQuery.moveToNext()) {
                                        builder3.add((Object) C89V.A00(cursorRawQuery, c143476nB, columnIndex8, columnIndex5, columnIndex, columnIndex20, columnIndex11, columnIndex12, columnIndex13, columnIndex17, columnIndex16, columnIndex15, columnIndex14, columnIndex6, columnIndex2, columnIndex19, columnIndex3, columnIndex10, columnIndex9, columnIndex7, columnIndex4, columnIndex18));
                                    }
                                    cursorRawQuery.close();
                                    builder.addAll(C1C4.A01(builder3));
                                    i13 = -1821694576;
                                    C02M.A00(i13);
                                } catch (Throwable th) {
                                    cursorRawQuery.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i12 = -721517072;
                                C02M.A00(i12);
                                throw th;
                            }
                        } else {
                            C02M.A05("StickerPacksHandler handleFetchStickersByPackId server request", -689338446);
                            try {
                                C143386n2 c143386n2 = c143316mv.A0A;
                                C5RA c5ra = c143386n2.A00;
                                FetchStickerPacksResult fetchStickerPacksResult = (FetchStickerPacksResult) c5ra.A00(c143386n2.A02, null, new FetchStickerPacksByIdParams(ImmutableList.m411of((Object) str7)));
                                if (fetchStickerPacksResult != null) {
                                    Optional optional = fetchStickerPacksResult.A01;
                                    if (!((AbstractCollection) optional.get()).isEmpty() && (stickerPack = (StickerPack) ((ImmutableList) optional.get()).get(0)) != null) {
                                        FetchStickersResult fetchStickersResult = (FetchStickersResult) c5ra.A00(c143386n2.A03, null, new FetchStickersParams(C0RG.A01, stickerPack.A08));
                                        if (fetchStickersResult != null) {
                                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) fetchStickersResult.A00);
                                            c143386n2.A01.A0I(immutableListCopyOf);
                                            ((C139266fc) C1C7.A04(fbUserSession3, 66663)).A0B(immutableListCopyOf);
                                            if (immutableListCopyOf != null) {
                                                builder.addAll(immutableListCopyOf);
                                            }
                                        }
                                    }
                                }
                                i13 = -712445737;
                                C02M.A00(i13);
                            } catch (Throwable th3) {
                                th = th3;
                                i12 = 2014823343;
                                C02M.A00(i12);
                                throw th;
                            }
                        }
                        ImmutableList immutableListBuild2 = builder.build();
                        FetchStickersByPackIdResult fetchStickersByPackIdResult = new FetchStickersByPackIdResult();
                        fetchStickersByPackIdResult.A00 = AbstractC93764aE.A0S(immutableListBuild2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return OperationResult.A05(fetchStickersByPackIdResult);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    private OperationResult A05(C1NL c1nl) throws Throwable {
                        HT4 ht4A0J;
                        HT4 ht4A0J2;
                        HT4 ht4;
                        EnumC143496nE enumC143496nE;
                        InterfaceC165317nj interfaceC165317njB47;
                        String strA0m;
                        Throwable c160167f2;
                        Sticker sticker;
                        String strA0l;
                        String strA0m2;
                        Parcelable parcelable = c1nl.A00.getParcelable("stickerSearchParams");
                        Preconditions.checkNotNull(parcelable);
                        StickerSearchParams stickerSearchParams = (StickerSearchParams) parcelable;
                        C143426n6 c143426n6 = this.A09;
                        FbUserSession fbUserSession3 = this.A00;
                        C64352vo c64352vo = new C64352vo(StringTreeSet.OFFSET_BASE_ENCODING);
                        c64352vo.A0A(stickerSearchParams.A01, "search_query");
                        c64352vo.A08("interface", stickerSearchParams.A00);
                        C0M4 c0m42 = c143426n6.A01;
                        ((C142786m3) c0m42.get()).A06(c64352vo);
                        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                        c84793wtA00.A04 = 0L;
                        c84793wtA00.A0F(false);
                        AbstractC1519679d abstractC1519679dA0C = AbstractC93764aE.A0C(fbUserSession3, c84793wtA00);
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        Object obj2 = abstractC1519679dA0C.A03;
                        if (obj2 != null && (ht4A0J = C18N.A0J((HT4) obj2, C58462jc.class, -1917785366, -1626087320)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -192585996, -1205483634)) != null) {
                            C4GG it2 = ht4A0J2.A0a(1809586391, C154157Ic.class).iterator();
                            while (it2.hasNext()) {
                                InterfaceC165297nh interfaceC165297nh = (InterfaceC165297nh) it2.next();
                                try {
                                    C142786m3 c142786m3 = (C142786m3) c0m42.get();
                                    ht4 = (HT4) interfaceC165297nh;
                                    enumC143496nE = (EnumC143496nE) ht4.A0h(EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2030994180);
                                    interfaceC165317njB47 = interfaceC165297nh.B47();
                                    if (interfaceC165317njB47 == null && enumC143496nE == EnumC143496nE.PAIR_AI_GENERATED) {
                                        interfaceC165317njB47 = new O0D(c142786m3);
                                    }
                                    strA0m = ht4.A0m();
                                } catch (Exception e) {
                                    C18960nH.A05(C143426n6.class, "Error parsing sticker node", e);
                                }
                                if (strA0m != null) {
                                    C58462jc c58462jcA0K = C18N.A0K(ht4, -277615898, -60314278);
                                    if (C142786m3.A01(c58462jcA0K) != null) {
                                        EnumC143496nE enumC143496nE2 = EnumC143496nE.AVATAR;
                                        if (enumC143496nE != enumC143496nE2) {
                                            if (interfaceC165317njB47 != null) {
                                                String id = interfaceC165317njB47.getId();
                                                Preconditions.checkNotNull(id);
                                                C24750yX.A0G(id, 0);
                                                String strA0s = ht4.A0s();
                                                Uri uriA01 = C142786m3.A01(c58462jcA0K);
                                                Preconditions.checkNotNull(uriA01);
                                                Uri uriA012 = C142786m3.A01(C18N.A0K(ht4, -1421463617, -60314278));
                                                String strA0t = ht4.A0t(-852058268);
                                                Uri uriA04 = strA0t != null ? C0C4.A04(strA0t) : null;
                                                String strA0t2 = ht4.A0t(468458700);
                                                Uri uriA042 = strA0t2 != null ? C0C4.A04(strA0t2) : null;
                                                StickerCapabilities stickerCapabilitiesA02 = C142786m3.A02(interfaceC165317njB47);
                                                if (uriA01 != null) {
                                                    sticker = new Sticker(uriA01, null, uriA012, null, null, null, null, uriA04, uriA042, null, enumC143496nE, null, stickerCapabilitiesA02, strA0m, id, strA0s, null, false, false);
                                                    builderA0x.add((Object) sticker);
                                                } else {
                                                    c160167f2 = AnonymousClass001.A0P("Required value was null.");
                                                }
                                            } else {
                                                c160167f2 = new C160167f2("node pack is missing");
                                            }
                                            throw c160167f2;
                                        }
                                        C7HG c7hgAak = interfaceC165297nh.Aak();
                                        if (c7hgAak == null) {
                                            strA0l = null;
                                            strA0m2 = null;
                                        } else {
                                            strA0l = c7hgAak.A0l();
                                            strA0m2 = c7hgAak.A0m();
                                        }
                                        AvatarStickerMetadata avatarStickerMetadata = new AvatarStickerMetadata(strA0l, 1, strA0m2, null, false);
                                        String strA0m3 = ht4.A0m();
                                        Preconditions.checkNotNull(strA0m3);
                                        C24750yX.A0G(strA0m3, 0);
                                        String strA0s2 = ht4.A0s();
                                        Uri uriA013 = C142786m3.A01(c58462jcA0K);
                                        Preconditions.checkNotNull(uriA013);
                                        Uri uriA014 = C142786m3.A01(C18N.A0K(ht4, -1421463617, -60314278));
                                        String strA0t3 = ht4.A0t(-852058268);
                                        Uri uriA043 = strA0t3 != null ? C0C4.A04(strA0t3) : null;
                                        String strA0t4 = ht4.A0t(468458700);
                                        Uri uriA044 = strA0t4 != null ? C0C4.A04(strA0t4) : null;
                                        TriState triStateValueOf = TriState.valueOf(true);
                                        StickerCapabilities stickerCapabilities = new StickerCapabilities(triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf, triStateValueOf);
                                        boolean booleanValue = ((TreeJNI) interfaceC165297nh).getBooleanValue(1371047461);
                                        if (uriA013 == null) {
                                            c160167f2 = AnonymousClass001.A0P("Required value was null.");
                                            throw c160167f2;
                                        }
                                        sticker = new Sticker(uriA013, null, uriA014, null, null, null, null, uriA043, uriA044, null, enumC143496nE2, avatarStickerMetadata, stickerCapabilities, strA0m3, "2191329907595522", strA0s2, null, booleanValue, false);
                                        builderA0x.add((Object) sticker);
                                    }
                                }
                                c160167f2 = new C160167f2("Either sticker id or static web uri is missing");
                                throw c160167f2;
                            }
                        }
                        ImmutableList immutableListBuild = builderA0x.build();
                        StickerSearchResult stickerSearchResult = new StickerSearchResult();
                        stickerSearchResult.A00 = AbstractC93764aE.A0S(immutableListBuild);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return OperationResult.A05(stickerSearchResult);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:337:0x09ce A[Catch: Exception -> 0x0e3c, PHI: r6
                      0x09ce: PHI (r6v11 X.6fd) = (r6v10 X.6fd), (r6v10 X.6fd), (r6v10 X.6fd), (r6v13 X.6fd), (r6v13 X.6fd), (r6v13 X.6fd) binds: [B:331:0x09ba, B:333:0x09c0, B:335:0x09ca, B:359:0x0a67, B:361:0x0a6d, B:363:0x0a77] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {Exception -> 0x0e3c, blocks: (B:2:0x0000, B:4:0x000f, B:6:0x0038, B:509:0x0e35, B:510:0x0e3b, B:8:0x003f, B:10:0x0048, B:12:0x0065, B:14:0x0069, B:15:0x006b, B:32:0x00fb, B:33:0x00fc, B:34:0x0102, B:20:0x0081, B:22:0x009a, B:24:0x00a2, B:26:0x00a6, B:27:0x00ae, B:29:0x00bd, B:31:0x00f1, B:36:0x0107, B:38:0x0110, B:40:0x0119, B:42:0x0122, B:44:0x012b, B:46:0x0130, B:48:0x0139, B:50:0x0146, B:52:0x014f, B:54:0x0164, B:56:0x016f, B:58:0x0178, B:60:0x0181, B:62:0x0186, B:64:0x018f, B:67:0x01c7, B:69:0x01cf, B:71:0x01d7, B:72:0x01e0, B:73:0x01e8, B:75:0x01ee, B:77:0x01ff, B:79:0x0223, B:81:0x0230, B:82:0x0236, B:84:0x023c, B:85:0x0248, B:86:0x0250, B:88:0x0256, B:89:0x026a, B:76:0x01fa, B:91:0x027a, B:93:0x0283, B:95:0x02a7, B:96:0x02b1, B:99:0x02b8, B:101:0x02bb, B:104:0x02c6, B:107:0x02cb, B:111:0x02d4, B:112:0x02d5, B:161:0x0418, B:162:0x0419, B:163:0x041e, B:123:0x02e6, B:125:0x02f8, B:128:0x030a, B:138:0x03e7, B:139:0x03e9, B:141:0x03f0, B:142:0x03f1, B:143:0x03f3, B:145:0x03f9, B:129:0x0325, B:135:0x039d, B:137:0x03e1, B:462:0x0d1b, B:297:0x08cc, B:160:0x0413, B:165:0x0423, B:167:0x042c, B:172:0x04d0, B:174:0x04e0, B:175:0x04e3, B:177:0x04e9, B:178:0x04ec, B:181:0x0507, B:182:0x050f, B:184:0x0518, B:186:0x052a, B:188:0x0533, B:189:0x0543, B:192:0x054a, B:194:0x054d, B:195:0x054f, B:199:0x0558, B:215:0x05e3, B:204:0x055f, B:206:0x0576, B:207:0x057a, B:208:0x05b3, B:210:0x05b9, B:212:0x05d1, B:214:0x05dc, B:213:0x05d5, B:220:0x05f2, B:222:0x05fb, B:224:0x0605, B:226:0x060e, B:228:0x0643, B:229:0x064e, B:231:0x065d, B:232:0x0664, B:234:0x066a, B:236:0x067e, B:238:0x0684, B:240:0x068a, B:241:0x068c, B:243:0x0690, B:244:0x0693, B:245:0x0696, B:246:0x06a1, B:248:0x06a7, B:250:0x06bf, B:252:0x06cb, B:254:0x06d7, B:255:0x0704, B:257:0x0710, B:258:0x0721, B:259:0x0725, B:261:0x0731, B:263:0x073d, B:264:0x076e, B:266:0x07fc, B:268:0x080b, B:270:0x0814, B:272:0x082d, B:273:0x0831, B:282:0x088a, B:284:0x08a7, B:285:0x08b3, B:286:0x08bc, B:289:0x08c0, B:290:0x08c1, B:298:0x08d1, B:300:0x08da, B:302:0x08df, B:304:0x08e8, B:305:0x0917, B:307:0x091d, B:309:0x0929, B:311:0x0933, B:312:0x0937, B:314:0x094b, B:316:0x0954, B:318:0x097b, B:320:0x098d, B:322:0x0996, B:350:0x0a48, B:352:0x0a50, B:354:0x0a56, B:358:0x0a63, B:337:0x09ce, B:339:0x09ee, B:341:0x09fa, B:349:0x0a45, B:345:0x0a22, B:342:0x0a14, B:344:0x0a1c, B:346:0x0a39, B:348:0x0a41, B:360:0x0a69, B:362:0x0a6f, B:356:0x0a60, B:329:0x09ad, B:332:0x09bc, B:334:0x09c2, B:330:0x09b4, B:365:0x0a7a, B:366:0x0a80, B:368:0x0a89, B:370:0x0a91, B:372:0x0a9a, B:373:0x0ac5, B:375:0x0acb, B:376:0x0aea, B:377:0x0b00, B:379:0x0b06, B:380:0x0b17, B:382:0x0b1a, B:384:0x0b23, B:386:0x0b3a, B:388:0x0b42, B:391:0x0b4c, B:401:0x0b9a, B:403:0x0bac, B:405:0x0bb2, B:406:0x0bbd, B:408:0x0bc0, B:409:0x0bc1, B:416:0x0bda, B:415:0x0bd1, B:419:0x0be3, B:422:0x0bf6, B:424:0x0c0e, B:426:0x0c12, B:428:0x0c22, B:429:0x0c34, B:431:0x0c3a, B:432:0x0c57, B:433:0x0c5f, B:435:0x0c65, B:436:0x0c82, B:438:0x0ca6, B:441:0x0cad, B:443:0x0cb1, B:446:0x0cb8, B:448:0x0cd8, B:449:0x0ce9, B:451:0x0cec, B:452:0x0ced, B:455:0x0cf3, B:418:0x0bdc, B:463:0x0d20, B:465:0x0d27, B:467:0x0d30, B:469:0x0d35, B:471:0x0d3e, B:484:0x0da7, B:474:0x0d60, B:475:0x0d70, B:477:0x0d76, B:479:0x0d84, B:480:0x0d88, B:482:0x0d8e, B:483:0x0d91, B:486:0x0dac, B:488:0x0db5, B:490:0x0dba, B:492:0x0dc3, B:494:0x0dc8, B:496:0x0dd1, B:498:0x0de2, B:500:0x0dee, B:502:0x0e00, B:503:0x0e07, B:505:0x0e1f, B:507:0x0e28, B:168:0x04bd, B:170:0x04c7, B:171:0x04ca, B:5:0x0022), top: B:538:0x0000, inners: #3, #11, #18 }] */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x01fa A[Catch: Exception -> 0x0e3c, TryCatch #12 {Exception -> 0x0e3c, blocks: (B:2:0x0000, B:4:0x000f, B:6:0x0038, B:509:0x0e35, B:510:0x0e3b, B:8:0x003f, B:10:0x0048, B:12:0x0065, B:14:0x0069, B:15:0x006b, B:32:0x00fb, B:33:0x00fc, B:34:0x0102, B:20:0x0081, B:22:0x009a, B:24:0x00a2, B:26:0x00a6, B:27:0x00ae, B:29:0x00bd, B:31:0x00f1, B:36:0x0107, B:38:0x0110, B:40:0x0119, B:42:0x0122, B:44:0x012b, B:46:0x0130, B:48:0x0139, B:50:0x0146, B:52:0x014f, B:54:0x0164, B:56:0x016f, B:58:0x0178, B:60:0x0181, B:62:0x0186, B:64:0x018f, B:67:0x01c7, B:69:0x01cf, B:71:0x01d7, B:72:0x01e0, B:73:0x01e8, B:75:0x01ee, B:77:0x01ff, B:79:0x0223, B:81:0x0230, B:82:0x0236, B:84:0x023c, B:85:0x0248, B:86:0x0250, B:88:0x0256, B:89:0x026a, B:76:0x01fa, B:91:0x027a, B:93:0x0283, B:95:0x02a7, B:96:0x02b1, B:99:0x02b8, B:101:0x02bb, B:104:0x02c6, B:107:0x02cb, B:111:0x02d4, B:112:0x02d5, B:161:0x0418, B:162:0x0419, B:163:0x041e, B:123:0x02e6, B:125:0x02f8, B:128:0x030a, B:138:0x03e7, B:139:0x03e9, B:141:0x03f0, B:142:0x03f1, B:143:0x03f3, B:145:0x03f9, B:129:0x0325, B:135:0x039d, B:137:0x03e1, B:462:0x0d1b, B:297:0x08cc, B:160:0x0413, B:165:0x0423, B:167:0x042c, B:172:0x04d0, B:174:0x04e0, B:175:0x04e3, B:177:0x04e9, B:178:0x04ec, B:181:0x0507, B:182:0x050f, B:184:0x0518, B:186:0x052a, B:188:0x0533, B:189:0x0543, B:192:0x054a, B:194:0x054d, B:195:0x054f, B:199:0x0558, B:215:0x05e3, B:204:0x055f, B:206:0x0576, B:207:0x057a, B:208:0x05b3, B:210:0x05b9, B:212:0x05d1, B:214:0x05dc, B:213:0x05d5, B:220:0x05f2, B:222:0x05fb, B:224:0x0605, B:226:0x060e, B:228:0x0643, B:229:0x064e, B:231:0x065d, B:232:0x0664, B:234:0x066a, B:236:0x067e, B:238:0x0684, B:240:0x068a, B:241:0x068c, B:243:0x0690, B:244:0x0693, B:245:0x0696, B:246:0x06a1, B:248:0x06a7, B:250:0x06bf, B:252:0x06cb, B:254:0x06d7, B:255:0x0704, B:257:0x0710, B:258:0x0721, B:259:0x0725, B:261:0x0731, B:263:0x073d, B:264:0x076e, B:266:0x07fc, B:268:0x080b, B:270:0x0814, B:272:0x082d, B:273:0x0831, B:282:0x088a, B:284:0x08a7, B:285:0x08b3, B:286:0x08bc, B:289:0x08c0, B:290:0x08c1, B:298:0x08d1, B:300:0x08da, B:302:0x08df, B:304:0x08e8, B:305:0x0917, B:307:0x091d, B:309:0x0929, B:311:0x0933, B:312:0x0937, B:314:0x094b, B:316:0x0954, B:318:0x097b, B:320:0x098d, B:322:0x0996, B:350:0x0a48, B:352:0x0a50, B:354:0x0a56, B:358:0x0a63, B:337:0x09ce, B:339:0x09ee, B:341:0x09fa, B:349:0x0a45, B:345:0x0a22, B:342:0x0a14, B:344:0x0a1c, B:346:0x0a39, B:348:0x0a41, B:360:0x0a69, B:362:0x0a6f, B:356:0x0a60, B:329:0x09ad, B:332:0x09bc, B:334:0x09c2, B:330:0x09b4, B:365:0x0a7a, B:366:0x0a80, B:368:0x0a89, B:370:0x0a91, B:372:0x0a9a, B:373:0x0ac5, B:375:0x0acb, B:376:0x0aea, B:377:0x0b00, B:379:0x0b06, B:380:0x0b17, B:382:0x0b1a, B:384:0x0b23, B:386:0x0b3a, B:388:0x0b42, B:391:0x0b4c, B:401:0x0b9a, B:403:0x0bac, B:405:0x0bb2, B:406:0x0bbd, B:408:0x0bc0, B:409:0x0bc1, B:416:0x0bda, B:415:0x0bd1, B:419:0x0be3, B:422:0x0bf6, B:424:0x0c0e, B:426:0x0c12, B:428:0x0c22, B:429:0x0c34, B:431:0x0c3a, B:432:0x0c57, B:433:0x0c5f, B:435:0x0c65, B:436:0x0c82, B:438:0x0ca6, B:441:0x0cad, B:443:0x0cb1, B:446:0x0cb8, B:448:0x0cd8, B:449:0x0ce9, B:451:0x0cec, B:452:0x0ced, B:455:0x0cf3, B:418:0x0bdc, B:463:0x0d20, B:465:0x0d27, B:467:0x0d30, B:469:0x0d35, B:471:0x0d3e, B:484:0x0da7, B:474:0x0d60, B:475:0x0d70, B:477:0x0d76, B:479:0x0d84, B:480:0x0d88, B:482:0x0d8e, B:483:0x0d91, B:486:0x0dac, B:488:0x0db5, B:490:0x0dba, B:492:0x0dc3, B:494:0x0dc8, B:496:0x0dd1, B:498:0x0de2, B:500:0x0dee, B:502:0x0e00, B:503:0x0e07, B:505:0x0e1f, B:507:0x0e28, B:168:0x04bd, B:170:0x04c7, B:171:0x04ca, B:5:0x0022), top: B:538:0x0000, inners: #3, #11, #18 }] */
                    @Override // p000X.C4G0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public OperationResult BQf(C1NL c1nl) throws Exception {
                        FetchRecentStickersResult fetchRecentStickersResult;
                        Object obj2;
                        C58462jc c58462jcA0K;
                        String strA00;
                        SQLiteDatabase sQLiteDatabaseA0E;
                        int i12;
                        String strA002;
                        C139276fd c139276fd;
                        Uri uriA09;
                        Uri uriFromFile;
                        Uri uriA07;
                        Uri uriA092;
                        SQLiteDatabase sQLiteDatabaseA0E2;
                        int i13;
                        boolean zA1S;
                        ImmutableList immutableListBuild;
                        OperationResult operationResultBQf;
                        FetchStickerTagsResult fetchStickerTagsResultA00;
                        boolean zA1S2;
                        boolean zA1T;
                        ImmutableList immutableListA0c;
                        String str7;
                        ImmutableList immutableListM410of;
                        FetchStickerPacksResult fetchStickerPacksResult;
                        ImmutableList immutableListA00;
                        try {
                            String str8 = c1nl.A06;
                            if ("fetch_sticker_pack_ids".equals(str8)) {
                                C143316mv c143316mv = this.A08;
                                Parcelable parcelable = c1nl.A00.getParcelable("fetchStickerPackIdsParams");
                                C02M.A05("StickerPacksHandler handleFetchStickerPackIds", -360348549);
                                try {
                                    OperationResult operationResultA05 = OperationResult.A05(new FetchStickerPackIdsResult(((FetchStickerPackIdsResult) c143316mv.A01.A00(c143316mv.A07, null, parcelable)).A00));
                                    C02M.A00(-1945748229);
                                    return operationResultA05;
                                } catch (Throwable th) {
                                    C02M.A00(-1994580059);
                                    throw th;
                                }
                            }
                            if ("fetch_sticker_packs".equals(str8)) {
                                Bundle bundle = c1nl.A00;
                                Parcelable parcelable2 = bundle.getParcelable("fetchStickerPacksParams");
                                Preconditions.checkNotNull(parcelable2);
                                FetchStickerPacksParams fetchStickerPacksParams = (FetchStickerPacksParams) parcelable2;
                                EnumC142416lP enumC142416lP = fetchStickerPacksParams.A01;
                                Preconditions.checkNotNull(enumC142416lP);
                                EnumC28211Dd enumC28211Dd = fetchStickerPacksParams.A00;
                                C139266fc c139266fc = this.A04;
                                if (!c139266fc.A0E(enumC142416lP) || enumC28211Dd == EnumC28211Dd.A02) {
                                    C143316mv c143316mv2 = this.A08;
                                    FbUserSession fbUserSession3 = this.A00;
                                    Parcelable parcelable3 = bundle.getParcelable("fetchStickerPacksParams");
                                    Preconditions.checkNotNull(parcelable3);
                                    fetchStickerPacksResult = (FetchStickerPacksResult) C143316mv.A00(fbUserSession3, c143316mv2, (FetchStickerPacksParams) parcelable3).A0A();
                                    if (fetchStickerPacksResult == null) {
                                        return OperationResult.A03(EnumC37701k2.OTHER, "Sticker pack results is null");
                                    }
                                    Optional optional = fetchStickerPacksResult.A01;
                                    if (optional.isPresent()) {
                                        c139266fc.A0A(enumC142416lP, (List) optional.get());
                                        Integer num = fetchStickerPacksParams.A02;
                                        Integer num2 = C0RG.A0C;
                                        if (num != num2) {
                                            EnumC142416lP enumC142416lP2 = EnumC142416lP.A03;
                                            FetchStickerPacksParams fetchStickerPacksParams2 = new FetchStickerPacksParams(EnumC28211Dd.A03, enumC142416lP2, num2, fetchStickerPacksParams.A03);
                                            Bundle bundleA0G = C18N.A0G();
                                            bundleA0G.putParcelable("fetchStickerPacksParams", fetchStickerPacksParams2);
                                            Parcelable parcelable4 = new C1NL(bundleA0G, fbUserSession3, "fetch_sticker_packs").A00.getParcelable("fetchStickerPacksParams");
                                            Preconditions.checkNotNull(parcelable4);
                                            Optional optional2 = ((FetchStickerPacksResult) C143316mv.A00(fbUserSession3, c143316mv2, (FetchStickerPacksParams) parcelable4).A09()).A01;
                                            if (optional2.isPresent()) {
                                                c139266fc.A0A(enumC142416lP2, (List) optional2.get());
                                            }
                                        }
                                    } else if (enumC28211Dd != EnumC28211Dd.A03) {
                                        throw AnonymousClass001.A0P("Undefined sticker pack fetch results from server, this should never happen!");
                                    }
                                } else {
                                    FetchStickerPacksResult fetchStickerPacksResult2 = FetchStickerPacksResult.A03;
                                    synchronized (c139266fc) {
                                        try {
                                            C24750yX.A0G(enumC142416lP, 0);
                                            immutableListA00 = C139266fc.A00(c139266fc, (LinkedHashSet) c139266fc.A08.get(enumC142416lP));
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    fetchStickerPacksResult = new FetchStickerPacksResult(immutableListA00, null);
                                }
                                return OperationResult.A05(fetchStickerPacksResult);
                            }
                            if ("fetch_sticker_packs_by_id".equals(str8)) {
                                return this.A08.A02(this.A00, c1nl);
                            }
                            if ("fetch_stickers_by_pack_id".equals(str8)) {
                                return A04(c1nl);
                            }
                            if ("fetch_recent_stickers".equals(str8)) {
                                return OperationResult.A05(this.A06.A00(this.A00));
                            }
                            if ("fetch_stickers".equals(str8)) {
                                Parcelable parcelable5 = c1nl.A00.getParcelable("fetchStickersParams");
                                C143436n7 c143436n7 = (C143436n7) this.A03.get();
                                FbUserSession fbUserSession4 = this.A00;
                                if (parcelable5 != null) {
                                    return OperationResult.A05(c143436n7.A04(fbUserSession4, (FetchStickersParams) parcelable5));
                                }
                                Preconditions.checkNotNull(parcelable5);
                                throw C0RU.createAndThrow();
                            }
                            if ("fetch_sticker_packs_and_stickers".equals(str8)) {
                                return A02(c1nl);
                            }
                            if ("fetch_stickers_by_pack_ids".equals(str8)) {
                                Parcelable parcelable6 = c1nl.A00.getParcelable("fetchStickersByPackIdsParams");
                                Preconditions.checkNotNull(parcelable6);
                                FetchStickerPacksByIdParams fetchStickerPacksByIdParams = new FetchStickerPacksByIdParams(((FetchStickersByPackIdsParams) parcelable6).A00);
                                Bundle bundle2 = new Bundle();
                                bundle2.putParcelable("fetchStickerPacksByIdParams", fetchStickerPacksByIdParams);
                                String str9 = c1nl.A05;
                                C30261Mx c30261Mx = c1nl.A04;
                                CallerContext callerContext = c1nl.A02;
                                FbUserSession fbUserSession5 = c1nl.A01;
                                C30281Mz c30281Mz = c1nl.A03;
                                OperationResult operationResultBQf2 = BQf(new C1NL("fetch_sticker_packs_by_id", bundle2, str9, c30261Mx, callerContext, fbUserSession5, c30281Mz));
                                if (!operationResultBQf2.success) {
                                    return operationResultBQf2;
                                }
                                FetchStickerPacksResult fetchStickerPacksResult3 = (FetchStickerPacksResult) operationResultBQf2.A0A();
                                if (fetchStickerPacksResult3 != null) {
                                    Optional optional3 = fetchStickerPacksResult3.A01;
                                    if (optional3.isPresent()) {
                                        Object obj3 = optional3.get();
                                        Preconditions.checkNotNull(obj3);
                                        immutableListM410of = (ImmutableList) obj3;
                                    } else {
                                        immutableListM410of = ImmutableList.m410of();
                                    }
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    C4GG it2 = immutableListM410of.iterator();
                                    while (it2.hasNext()) {
                                        arrayListA0t.addAll(((StickerPack) it2.next()).A08);
                                    }
                                    FetchStickersParams fetchStickersParams = new FetchStickersParams(C0RG.A01, arrayListA0t);
                                    Bundle bundleA0G2 = C18N.A0G();
                                    bundleA0G2.putParcelable("fetchStickersParams", fetchStickersParams);
                                    operationResultBQf = BQf(new C1NL("fetch_stickers", bundleA0G2, str9, c30261Mx, callerContext, fbUserSession5, c30281Mz));
                                    if (operationResultBQf.success) {
                                        FetchStickersResult fetchStickersResult = (FetchStickersResult) operationResultBQf.A0A();
                                        ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
                                        if (fetchStickersResult != null) {
                                            C4GG it3 = fetchStickersResult.A00.iterator();
                                            while (it3.hasNext()) {
                                                Sticker sticker = (Sticker) it3.next();
                                                arrayListMultimap.Cjv(sticker.A0F, sticker);
                                            }
                                        }
                                        ImmutableMap.Builder builderA0O = C18O.A0O();
                                        C4GG it4 = immutableListM410of.iterator();
                                        while (it4.hasNext()) {
                                            Object obj4 = ((StickerPack) it4.next()).A0B;
                                            builderA0O.put(obj4, ImmutableList.copyOf((Collection) arrayListMultimap.AWR(obj4)));
                                        }
                                        Parcelable.Creator creator = FetchStickersByPackIdsResult.CREATOR;
                                        return OperationResult.A05(new FetchStickersByPackIdsResult(immutableListM410of, builderA0O.build()));
                                    }
                                }
                            } else {
                                if ("fetch_sticker_tags".equals(str8)) {
                                    Parcelable parcelable7 = c1nl.A00.getParcelable("fetchStickerTagsParam");
                                    Preconditions.checkNotNull(parcelable7);
                                    FetchStickerTagsParams fetchStickerTagsParams = (FetchStickerTagsParams) parcelable7;
                                    C143426n6 c143426n6 = this.A09;
                                    FbUserSession fbUserSession6 = this.A00;
                                    boolean zEquals = fetchStickerTagsParams.A00.equals(EnumC28211Dd.A02);
                                    if (fetchStickerTagsParams.A01.equals(C0RG.A01)) {
                                        Object objA04 = C1C7.A04(fbUserSession6, 66663);
                                        C139266fc c139266fc2 = (C139266fc) objA04;
                                        synchronized (objA04) {
                                            try {
                                                zA1S2 = AnonymousClass001.A1S(c139266fc2.A04);
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        if (zA1S2) {
                                            synchronized (objA04) {
                                                try {
                                                    zA1T = C18O.A1T(c139266fc2.A05.length());
                                                } catch (Throwable th4) {
                                                    throw th4;
                                                }
                                            }
                                            if (zA1T && !zEquals) {
                                                synchronized (objA04) {
                                                    try {
                                                        immutableListA0c = c139266fc2.A04;
                                                        if (immutableListA0c == null) {
                                                            immutableListA0c = C18N.A0c();
                                                        }
                                                    } catch (Throwable th5) {
                                                        throw th5;
                                                    }
                                                }
                                                synchronized (objA04) {
                                                    try {
                                                        str7 = c139266fc2.A05;
                                                    } catch (Throwable th6) {
                                                        throw th6;
                                                    }
                                                }
                                                fetchStickerTagsResultA00 = new FetchStickerTagsResult(str7, immutableListA0c);
                                            }
                                        }
                                        C0M4 c0m42 = c143426n6.A02;
                                        if (((C142846m9) c0m42.get()).A09().isEmpty() || TextUtils.isEmpty(((C142846m9) c0m42.get()).A0C()) || zEquals) {
                                            fetchStickerTagsResultA00 = C143426n6.A00(fbUserSession6, c143426n6, fetchStickerTagsParams);
                                            C142846m9 c142846m9 = (C142846m9) c0m42.get();
                                            ImmutableList immutableList = fetchStickerTagsResultA00.A00;
                                            C24750yX.A0G(immutableList, 0);
                                            sQLiteDatabaseA0E2 = AbstractC93734aB.A0E(c142846m9);
                                            AbstractC058503g.A01(sQLiteDatabaseA0E2, 858656878);
                                            try {
                                                sQLiteDatabaseA0E2.delete("sticker_tags", null, null);
                                                C4GG c4ggA0e = C18N.A0e(immutableList);
                                                while (c4ggA0e.hasNext()) {
                                                    StickerTag stickerTag = (StickerTag) c4ggA0e.next();
                                                    ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                                    contentValuesA0A.put("id", stickerTag.A02);
                                                    contentValuesA0A.put(FalcoACSProvider.TAG, stickerTag.A03);
                                                    contentValuesA0A.put("color_code", stickerTag.A01);
                                                    C18N.A1B(contentValuesA0A, "is_featured", stickerTag.A05 ? 1 : 0);
                                                    C18N.A1B(contentValuesA0A, "display_order", stickerTag.A00);
                                                    contentValuesA0A.put("thumbnail_uri", stickerTag.A04);
                                                    AbstractC058503g.A00(1145427554);
                                                    sQLiteDatabaseA0E2.insertOrThrow("sticker_tags", null, contentValuesA0A);
                                                    AbstractC058503g.A00(-1623278942);
                                                }
                                                sQLiteDatabaseA0E2.setTransactionSuccessful();
                                                AbstractC058503g.A03(sQLiteDatabaseA0E2, 102954004);
                                                C142846m9 c142846m92 = (C142846m9) c0m42.get();
                                                String str10 = fetchStickerTagsResultA00.A01;
                                                C24750yX.A0G(str10, 0);
                                                sQLiteDatabaseA0E = AbstractC93734aB.A0E(c142846m92);
                                                AbstractC058503g.A01(sQLiteDatabaseA0E, 1690044220);
                                                try {
                                                    sQLiteDatabaseA0E.delete("sticker_tags_ranking_id", null, null);
                                                    ContentValues contentValuesA0A2 = AbstractC93734aB.A0A();
                                                    contentValuesA0A2.put(((C275219w) C143226mm.A00.get(0)).A00, str10);
                                                    AbstractC058503g.A00(-1559465994);
                                                    sQLiteDatabaseA0E.insertOrThrow("sticker_tags_ranking_id", null, contentValuesA0A2);
                                                    AbstractC058503g.A00(1080263612);
                                                    sQLiteDatabaseA0E.setTransactionSuccessful();
                                                    AbstractC058503g.A03(sQLiteDatabaseA0E, 1480499740);
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    i12 = 948695903;
                                                    AbstractC058503g.A03(sQLiteDatabaseA0E, i12);
                                                    throw th;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                i13 = 1859533927;
                                                AbstractC058503g.A03(sQLiteDatabaseA0E2, i13);
                                                throw th;
                                            }
                                        } else {
                                            fetchStickerTagsResultA00 = new FetchStickerTagsResult(((C142846m9) c0m42.get()).A0C(), ((C142846m9) c0m42.get()).A09());
                                        }
                                        ImmutableList immutableList2 = fetchStickerTagsResultA00.A00;
                                        synchronized (objA04) {
                                            try {
                                                C24750yX.A0G(immutableList2, 0);
                                                c139266fc2.A04 = immutableList2;
                                            } catch (Throwable th9) {
                                                throw th9;
                                            }
                                        }
                                        String str11 = fetchStickerTagsResultA00.A01;
                                        synchronized (objA04) {
                                            try {
                                                C24750yX.A0G(str11, 0);
                                                c139266fc2.A05 = str11;
                                            } catch (Throwable th10) {
                                                throw th10;
                                            }
                                        }
                                    } else {
                                        fetchStickerTagsResultA00 = C143426n6.A00(fbUserSession6, c143426n6, fetchStickerTagsParams);
                                    }
                                    return OperationResult.A05(fetchStickerTagsResultA00);
                                }
                                if (!"add_sticker_pack".equals(str8)) {
                                    if ("fetch_closed_download_preview_pack_ids".equals(str8)) {
                                        return OperationResult.A05(new FetchStickerPackIdsResult(this.A05.A01.A07()));
                                    }
                                    if ("fetch_download_preview_sticker_packs".equals(str8)) {
                                        C143396n3 c143396n3 = this.A05;
                                        FbUserSession fbUserSession7 = this.A00;
                                        Object objA03 = C1C7.A03(c143396n3.A00, fbUserSession7, 66663);
                                        C139266fc c139266fc3 = (C139266fc) objA03;
                                        synchronized (objA03) {
                                            try {
                                                zA1S = AnonymousClass001.A1S(c139266fc3.A01);
                                            } catch (Throwable th11) {
                                                throw th11;
                                            }
                                        }
                                        if (zA1S) {
                                            FetchStickerPacksResult fetchStickerPacksResult4 = FetchStickerPacksResult.A03;
                                            synchronized (objA03) {
                                                try {
                                                    immutableListBuild = c139266fc3.A01;
                                                    if (immutableListBuild == null) {
                                                        immutableListBuild = C18N.A0c();
                                                    }
                                                } catch (Throwable th12) {
                                                    throw th12;
                                                }
                                            }
                                        } else {
                                            String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873711575826616L, "");
                                            List listA0t = strBGE.isEmpty() ? AnonymousClass001.A0t() : AbstractC29281Ij.A07(strBGE, ',');
                                            listA0t.removeAll(c143396n3.A01.A07());
                                            FetchStickerPacksByIdParams fetchStickerPacksByIdParams2 = new FetchStickerPacksByIdParams(listA0t);
                                            Bundle bundleA0G3 = C18N.A0G();
                                            bundleA0G3.putParcelable("fetchStickerPacksByIdParams", fetchStickerPacksByIdParams2);
                                            C1NL c1nl2 = new C1NL(bundleA0G3, fbUserSession7, "fetch_sticker_packs_by_id");
                                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                            FetchStickerPacksResult fetchStickerPacksResult5 = (FetchStickerPacksResult) c143396n3.A02.A02(fbUserSession7, c1nl2).A09();
                                            for (StickerPack stickerPack : (List) fetchStickerPacksResult5.A01.get()) {
                                                if (((FKn) fetchStickerPacksResult5.A00(stickerPack).get()).equals(FKn.A03)) {
                                                    builderA0x.add((Object) stickerPack);
                                                }
                                            }
                                            immutableListBuild = builderA0x.build();
                                            c139266fc3.A0C(immutableListBuild);
                                        }
                                        return OperationResult.A05(new FetchStickerPacksResult(immutableListBuild, null));
                                    }
                                    if ("add_closed_download_preview_sticker_pack".equals(str8)) {
                                        this.A05.A00(this.A00, c1nl);
                                        return OperationResult.A00;
                                    }
                                    if ("download_sticker_pack_assets".equals(str8)) {
                                        C21143A9z c21143A9z = (C21143A9z) this.A01.get();
                                        FbUserSession fbUserSession8 = this.A00;
                                        StickerPack stickerPack2 = (StickerPack) c1nl.A00.getParcelable("stickerPack");
                                        CallerContext callerContext2 = c1nl.A02;
                                        AnonymousClass066.A00(stickerPack2);
                                        FetchStickersResult fetchStickersResultA04 = ((C143436n7) c21143A9z.A01.get()).A04(fbUserSession8, new FetchStickersParams(C0RG.A01, stickerPack2.A08));
                                        C30281Mz c30281Mz2 = c1nl.A03;
                                        if (c30281Mz2 != null) {
                                            c30281Mz2.A00(new OperationResult(ConstantsKt.CAMERA_ID_FRONT, null));
                                        }
                                        if (!AnonymousClass001.A1U(AbstractC272018e.A09(c21143A9z.A02, 66279))) {
                                            C18960nH.A03(C21143A9z.class, "cannot save assets to disk");
                                            return OperationResult.A02(EnumC37701k2.CACHE_DISK_ERROR);
                                        }
                                        ImmutableList immutableList3 = fetchStickersResultA04.A00;
                                        C4GG it5 = immutableList3.iterator();
                                        int i14 = 0;
                                        while (it5.hasNext()) {
                                            Sticker sticker2 = (Sticker) it5.next();
                                            C206329qY c206329qY = c21143A9z.A04;
                                            C24750yX.A0G(sticker2, 0);
                                            C139276fd c139276fd2 = c206329qY.A00;
                                            if (c139276fd2.A09(sticker2) == null) {
                                                if (((c139276fd2.A08(sticker2) == null || c139276fd2.A07(sticker2) != null) ? TriState.NO : TriState.YES) != TriState.NO) {
                                                    i14++;
                                                }
                                            }
                                        }
                                        double d = i14;
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        C143476nB c143476nB = new C143476nB();
                                        for (int i15 = 0; i15 < immutableList3.size(); i15++) {
                                            Sticker sticker3 = (Sticker) immutableList3.get(i15);
                                            c143476nB.A02(sticker3);
                                            C0M4 c0m43 = c21143A9z.A00;
                                            if (((C139276fd) c0m43.get()).A08(sticker3) != null && ((C139276fd) c0m43.get()).A07(sticker3) == null && ((C139276fd) c0m43.get()).A09(sticker3) == null) {
                                                C143446n8 c143446n8 = c21143A9z.A03;
                                                String str12 = sticker3.A0F;
                                                String str13 = sticker3.A0D;
                                                EnumC142866mB enumC142866mB = EnumC142866mB.A04;
                                                File fileA01 = c143446n8.A01(((C139276fd) c0m43.get()).A08(sticker3), fbUserSession8, callerContext2, enumC142866mB, str12, str13);
                                                c21143A9z.A05.A0D(enumC142866mB, fileA01, str13);
                                                c143476nB.A05 = Uri.fromFile(fileA01);
                                            } else if (((C139276fd) c0m43.get()).A08(sticker3) == null && ((C139276fd) c0m43.get()).A09(sticker3) == null) {
                                                C143446n8 c143446n82 = c21143A9z.A03;
                                                String str14 = sticker3.A0F;
                                                String str15 = sticker3.A0D;
                                                EnumC142866mB enumC142866mB2 = EnumC142866mB.A05;
                                                Uri uriA0A = ((C139276fd) c0m43.get()).A0A(sticker3);
                                                AnonymousClass066.A00(uriA0A);
                                                File fileA012 = c143446n82.A01(uriA0A, fbUserSession8, callerContext2, enumC142866mB2, str14, str15);
                                                c21143A9z.A05.A0D(enumC142866mB2, fileA012, str15);
                                                c143476nB.A07 = Uri.fromFile(fileA012);
                                            }
                                            builder.add((Object) c143476nB.A00());
                                            c143476nB.A01();
                                            if (c30281Mz2 != null) {
                                                c30281Mz2.A00(new OperationResult(String.valueOf((i15 + 1) / d), null));
                                            }
                                        }
                                        FetchStickersResult fetchStickersResult2 = new FetchStickersResult(builder.build());
                                        C139266fc c139266fc4 = (C139266fc) C1C7.A03(c21143A9z.A02, fbUserSession8, 66663);
                                        c139266fc4.A0B(fetchStickersResult2.A00);
                                        String str16 = stickerPack2.A0B;
                                        String str17 = stickerPack2.A0C;
                                        String str18 = stickerPack2.A09;
                                        String str19 = stickerPack2.A0A;
                                        Uri uri = stickerPack2.A05;
                                        StickerPack stickerPack3 = new StickerPack(stickerPack2.A02, stickerPack2.A03, stickerPack2.A04, uri, stickerPack2.A06, str18, str19, str16, str17, stickerPack2.A07, stickerPack2.A08, stickerPack2.A00, stickerPack2.A01, stickerPack2.A0D, true, stickerPack2.A0F, stickerPack2.A0G, stickerPack2.A0H, stickerPack2.A0I, stickerPack2.A0J, stickerPack2.A0K);
                                        c21143A9z.A05.A0F(stickerPack3);
                                        c139266fc4.A08(stickerPack3);
                                        return OperationResult.A05(fetchStickersResult2);
                                    }
                                    if ("set_downloaded_sticker_packs".equals(str8)) {
                                        Bundle bundle3 = c1nl.A00;
                                        ArrayList parcelableArrayList = bundle3.getParcelableArrayList("stickerPacks");
                                        Preconditions.checkNotNull(parcelableArrayList);
                                        List parcelableArrayList2 = bundle3.getParcelableArrayList("deletedStickerPacks");
                                        C143316mv c143316mv3 = this.A08;
                                        FbUserSession fbUserSession9 = this.A00;
                                        if (parcelableArrayList2 == null) {
                                            parcelableArrayList2 = ImmutableList.m410of();
                                        }
                                        InterfaceC76673fl interfaceC76673fl = c143316mv3.A00;
                                        C139266fc c139266fc5 = (C139266fc) C1C7.A03(interfaceC76673fl, fbUserSession9, 66663);
                                        EnumC142416lP enumC142416lP3 = EnumC142416lP.A03;
                                        c139266fc5.A0A(enumC142416lP3, parcelableArrayList);
                                        sQLiteDatabaseA0E2 = ((AbstractC90724Lf) C1C7.A03(interfaceC76673fl, fbUserSession9, 66704)).get();
                                        AbstractC058503g.A01(sQLiteDatabaseA0E2, -1887869826);
                                        try {
                                            C142846m9 c142846m93 = c143316mv3.A05;
                                            c142846m93.A0H(enumC142416lP3, parcelableArrayList);
                                            C24750yX.A0G(parcelableArrayList2, 0);
                                            if (!parcelableArrayList2.isEmpty()) {
                                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                                Iterator it6 = parcelableArrayList2.iterator();
                                                while (it6.hasNext()) {
                                                    builder2.addAll(((StickerPack) it6.next()).A08);
                                                }
                                                ImmutableList immutableListBuild2 = builder2.build();
                                                C24750yX.A0F(immutableListBuild2);
                                                C142846m9.A03(c142846m93, immutableListBuild2);
                                            }
                                            sQLiteDatabaseA0E2.setTransactionSuccessful();
                                            AbstractC058503g.A03(sQLiteDatabaseA0E2, 1342950180);
                                            c143316mv3.A09.A00();
                                            C863740i c863740i = new C863740i();
                                            if (AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98344))) {
                                                c863740i.A07 = ((ViewerContext) c143316mv3.A03.get()).mAuthToken;
                                            }
                                            c143316mv3.A01.A00(c143316mv3.A08, c863740i, parcelableArrayList);
                                            C139266fc c139266fc6 = this.A04;
                                            synchronized (c139266fc6) {
                                                try {
                                                    c139266fc6.A01 = null;
                                                } catch (Throwable th13) {
                                                    throw th13;
                                                }
                                            }
                                            return OperationResult.A00;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            i13 = 394442898;
                                            AbstractC058503g.A03(sQLiteDatabaseA0E2, i13);
                                            throw th;
                                        }
                                    }
                                    if ("sticker_search".equals(str8)) {
                                        return A05(c1nl);
                                    }
                                    if ("update_recent_stickers".equals(str8)) {
                                        Parcelable parcelable8 = c1nl.A00.getParcelable("sticker");
                                        Preconditions.checkNotNull(parcelable8);
                                        Sticker sticker4 = (Sticker) parcelable8;
                                        C142776m2 c142776m2 = this.A06;
                                        FbUserSession fbUserSession10 = this.A00;
                                        C142846m9 c142846m94 = c142776m2.A01;
                                        ImmutableList immutableListA08 = c142846m94.A08();
                                        ArrayList arrayListA00 = AbstractC29301Ir.A00(Math.min(immutableListA08.size() + 1, 16));
                                        arrayListA00.add(sticker4);
                                        Iterator<E> it7 = immutableListA08.iterator();
                                        while (it7.hasNext()) {
                                            Sticker sticker5 = (Sticker) it7.next();
                                            if (arrayListA00.size() >= 16) {
                                                break;
                                            }
                                            if (!sticker5.A0D.equals(sticker4.A0D)) {
                                                arrayListA00.add(sticker5);
                                            }
                                        }
                                        c142846m94.A0J(arrayListA00);
                                        ((C139266fc) C1C7.A03(c142776m2.A00, fbUserSession10, 66663)).A0D(arrayListA00);
                                        return OperationResult.A00;
                                    }
                                    if ("download_sticker_asset".equals(str8)) {
                                        Parcelable parcelable9 = c1nl.A00.getParcelable("SaveStickerAssetParams");
                                        Preconditions.checkNotNull(parcelable9);
                                        SaveStickerAssetParams saveStickerAssetParams = (SaveStickerAssetParams) parcelable9;
                                        CallerContext callerContext3 = c1nl.A02;
                                        C143436n7 c143436n72 = (C143436n7) this.A03.get();
                                        FbUserSession fbUserSession11 = this.A00;
                                        String str20 = saveStickerAssetParams.A02;
                                        Uri uri2 = saveStickerAssetParams.A00;
                                        Object obj5 = EnumC142866mB.A00.get(saveStickerAssetParams.A01);
                                        if (obj5 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        EnumC142866mB enumC142866mB3 = (EnumC142866mB) obj5;
                                        C142846m9 c142846m95 = c143436n72.A03;
                                        ImmutableList immutableListA0B = c142846m95.A0B(ImmutableList.m411of((Object) str20));
                                        if (immutableListA0B.isEmpty()) {
                                            return OperationResult.A03(EnumC37701k2.CANCELLED, "The given sticker id is not valid");
                                        }
                                        Sticker sticker6 = (Sticker) immutableListA0B.get(0);
                                        AbstractC143466nA abstractC143466nA = AbstractC143466nA.$redex_init_class;
                                        int iOrdinal = enumC142866mB3.ordinal();
                                        if (iOrdinal == 0) {
                                            c139276fd = c143436n72.A05;
                                            uriA09 = c139276fd.A09(sticker6);
                                        } else {
                                            if (iOrdinal != 1) {
                                                if (iOrdinal == 2 && (((uriA07 = (c139276fd = c143436n72.A05).A07(sticker6)) == null || uriA07.getPath() == null || !AnonymousClass001.A1V(uriA07.getPath())) && ((uriA092 = c139276fd.A09(sticker6)) == null || uriA092.getPath() == null || !AnonymousClass001.A1V(uriA092.getPath())))) {
                                                    C143476nB c143476nB2 = new C143476nB();
                                                    c143476nB2.A02(sticker6);
                                                    C143446n8 c143446n83 = c143436n72.A02;
                                                    String str21 = sticker6.A0F;
                                                    String str22 = sticker6.A0D;
                                                    Preconditions.checkNotNull(uri2);
                                                    File fileA013 = c143446n83.A01(uri2, fbUserSession11, callerContext3, enumC142866mB3, str21, str22);
                                                    c142846m95.A0D(enumC142866mB3, fileA013, str22);
                                                    if (enumC142866mB3.equals(EnumC142866mB.A05)) {
                                                        c143476nB2.A07 = Uri.fromFile(fileA013);
                                                        if (c139276fd.A07(sticker6) != null) {
                                                            c142846m95.A0E(EnumC142866mB.A04, str22);
                                                            Uri uriA072 = c139276fd.A07(sticker6);
                                                            C24750yX.A0G(uriA072, 0);
                                                            AnonymousClass001.A0G(uriA072.getPath()).delete();
                                                            uriFromFile = null;
                                                            c143476nB2.A05 = uriFromFile;
                                                        }
                                                        ((C139266fc) C1C7.A03(c143436n72.A00, fbUserSession11, 66663)).A0B(ImmutableList.m411of((Object) c143476nB2.A00()));
                                                    } else {
                                                        if (enumC142866mB3.equals(EnumC142866mB.A03)) {
                                                            c143476nB2.A00 = Uri.fromFile(fileA013);
                                                        } else if (enumC142866mB3.equals(EnumC142866mB.A04)) {
                                                            uriFromFile = Uri.fromFile(fileA013);
                                                            c143476nB2.A05 = uriFromFile;
                                                        }
                                                        ((C139266fc) C1C7.A03(c143436n72.A00, fbUserSession11, 66663)).A0B(ImmutableList.m411of((Object) c143476nB2.A00()));
                                                    }
                                                }
                                                return OperationResult.A00;
                                            }
                                            c139276fd = c143436n72.A05;
                                            uriA09 = c139276fd.A03(sticker6);
                                        }
                                        if (uriA09 == null || uriA09.getPath() == null || !AnonymousClass001.A1V(uriA09.getPath())) {
                                        }
                                        return OperationResult.A00;
                                    }
                                    if ("clear_sticker_cache".equals(str8)) {
                                        this.A04.A07();
                                        return OperationResult.A00;
                                    }
                                    if ("update_sticker_packs_by_id".equals(str8)) {
                                        C143316mv c143316mv4 = this.A08;
                                        FbUserSession fbUserSession12 = this.A00;
                                        ImmutableList immutableList4 = (ImmutableList) C143316mv.A01(c143316mv4, new FetchStickerPacksByIdParams(((FetchStickerPacksByIdParams) c1nl.A00.getParcelable("fetchStickerPacksByIdParams")).A00)).A01.get();
                                        ImmutableList.Builder builder3 = new ImmutableList.Builder();
                                        C4GG it8 = immutableList4.iterator();
                                        while (it8.hasNext()) {
                                            StickerPack stickerPack4 = (StickerPack) it8.next();
                                            ((C139266fc) C1C7.A03(c143316mv4.A00, fbUserSession12, 66663)).A08(stickerPack4);
                                            c143316mv4.A05.A0F(stickerPack4);
                                            builder3.addAll(stickerPack4.A08);
                                        }
                                        C143436n7 c143436n73 = (C143436n7) c143316mv4.A04.get();
                                        Iterator it9 = AbstractC29301Ir.A06(builder3.build(), 100).iterator();
                                        while (it9.hasNext()) {
                                            C143436n7.A00(fbUserSession12, c143436n73, new FetchStickersParams(C0RG.A00, (Collection) it9.next()));
                                        }
                                        return OperationResult.A00;
                                    }
                                    if (!"download_sticker_suggestions_rule_model".equals(str8)) {
                                        if ("fetch_sticker_suggestions".equals(str8)) {
                                            return A03(c1nl);
                                        }
                                        if (!"remove_expired_pack_recent_stickers".equals(str8)) {
                                            if ("fetch_trending_stickers_messenger".equals(str8)) {
                                                return A00();
                                            }
                                            if ("fetch_selfie_stickers".equals(str8)) {
                                                return A01(c1nl);
                                            }
                                            if (!"remove_sticker_by_id".equals(str8)) {
                                                throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Unknown operation type: ", str8));
                                            }
                                            Sticker sticker7 = (Sticker) c1nl.A00.getParcelable("removeRecentSticker");
                                            C142776m2 c142776m22 = this.A06;
                                            FbUserSession fbUserSession13 = this.A00;
                                            if (sticker7 != null) {
                                                C142846m9 c142846m96 = c142776m22.A01;
                                                ImmutableList immutableListA082 = c142846m96.A08();
                                                if (!immutableListA082.isEmpty()) {
                                                    ArrayList arrayListA02 = AbstractC29301Ir.A02(immutableListA082);
                                                    arrayListA02.remove(sticker7);
                                                    c142846m96.A0J(arrayListA02);
                                                    if (AbstractC184588mE.A01(sticker7.A0F)) {
                                                        c142846m96.A0E(EnumC142866mB.A05, sticker7.A0D);
                                                    }
                                                    ((C139266fc) C1C7.A03(c142776m22.A00, fbUserSession13, 66663)).A0D(arrayListA02);
                                                    return OperationResult.A05(new FetchRecentStickersResult(arrayListA02));
                                                }
                                            }
                                            return OperationResult.A03(EnumC37701k2.OTHER, "Recent sticker results is null");
                                        }
                                        Parcelable parcelable10 = c1nl.A00.getParcelable("removeExpiredPackRecentStickersParams");
                                        Preconditions.checkNotNull(parcelable10);
                                        ImmutableList immutableList5 = ((RemoveExpiredPackRecentStickersParams) parcelable10).A00;
                                        C142776m2 c142776m23 = this.A06;
                                        FbUserSession fbUserSession14 = this.A00;
                                        C142846m9 c142846m97 = c142776m23.A01;
                                        ImmutableList immutableListA083 = c142846m97.A08();
                                        if (immutableListA083.isEmpty()) {
                                            fetchRecentStickersResult = null;
                                        } else {
                                            ArrayList arrayListA022 = AbstractC29301Ir.A02(immutableListA083);
                                            HashSet hashSetA0y = C18N.A0y(immutableList5);
                                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                            Iterator it10 = arrayListA022.iterator();
                                            while (it10.hasNext()) {
                                                Sticker sticker8 = (Sticker) it10.next();
                                                if (hashSetA0y.contains(sticker8.A0F)) {
                                                    arrayListA0t2.add(sticker8);
                                                }
                                            }
                                            if (!arrayListA0t2.isEmpty()) {
                                                arrayListA022.removeAll(arrayListA0t2);
                                            }
                                            c142846m97.A0J(arrayListA022);
                                            ((C139266fc) C1C7.A03(c142776m23.A00, fbUserSession14, 66663)).A0D(arrayListA022);
                                            fetchRecentStickersResult = new FetchRecentStickersResult(arrayListA022);
                                        }
                                        return OperationResult.A05(fetchRecentStickersResult);
                                    }
                                    C7Z0 c7z0 = (C7Z0) this.A02.get();
                                    FbUserSession fbUserSession15 = this.A00;
                                    DownloadStickerSuggestionsRuleModelParams downloadStickerSuggestionsRuleModelParams = (DownloadStickerSuggestionsRuleModelParams) c1nl.A00.getParcelable("fetchStickerSuggestionsRuleModelParams");
                                    if (downloadStickerSuggestionsRuleModelParams != null) {
                                        String str23 = downloadStickerSuggestionsRuleModelParams.A01;
                                        if (downloadStickerSuggestionsRuleModelParams.A00 == EnumC28211Dd.A04) {
                                            try {
                                                C0M4 c0m44 = c7z0.A03;
                                                if (c0m44.get() != null && str23 != null) {
                                                    C142846m9 c142846m98 = (C142846m9) c0m44.get();
                                                    SQLiteDatabase sQLiteDatabaseA0E3 = AbstractC93734aB.A0E(c142846m98);
                                                    Cursor cursorRawQuery = sQLiteDatabaseA0E3.rawQuery(C142846m9.A04, new String[]{str23});
                                                    C24750yX.A0C(cursorRawQuery);
                                                    AbstractC058503g.A01(sQLiteDatabaseA0E3, 1650625085);
                                                    String strA0m = null;
                                                    ImmutableList immutableListA01 = null;
                                                    try {
                                                        if (cursorRawQuery.moveToFirst()) {
                                                            strA0m = AbstractC93744aC.A0m(cursorRawQuery, "locale");
                                                            String strA0m2 = AbstractC93744aC.A0m(cursorRawQuery, "sender_rule_list");
                                                            immutableListA01 = strA0m2 != null ? c142846m98.A00.A01(strA0m2) : null;
                                                            String strA0m3 = AbstractC93744aC.A0m(cursorRawQuery, "recipient_rule_list");
                                                            if (strA0m3 != null) {
                                                                immutableListA01 = c142846m98.A00.A01(strA0m3);
                                                            }
                                                        }
                                                        sQLiteDatabaseA0E3.setTransactionSuccessful();
                                                        cursorRawQuery.close();
                                                        AbstractC058503g.A03(sQLiteDatabaseA0E3, 965821204);
                                                        StickerSuggestionsRuleModel stickerSuggestionsRuleModel = new StickerSuggestionsRuleModel(strA0m, immutableListA01, immutableListA01);
                                                        ImmutableList immutableList6 = stickerSuggestionsRuleModel.A01;
                                                        if (immutableList6 != null && !immutableList6.isEmpty()) {
                                                            C139266fc c139266fc7 = (C139266fc) C1C7.A03(c7z0.A04, fbUserSession15, 66663);
                                                            synchronized (c139266fc7) {
                                                                try {
                                                                    c139266fc7.A00 = stickerSuggestionsRuleModel;
                                                                } finally {
                                                                }
                                                            }
                                                            return OperationResult.A05(new FetchStickerSuggestionsRuleModelResult(immutableList6, stickerSuggestionsRuleModel.A00));
                                                        }
                                                    } catch (Throwable th15) {
                                                        cursorRawQuery.close();
                                                        AbstractC058503g.A03(sQLiteDatabaseA0E3, -2057568230);
                                                        throw th15;
                                                    }
                                                }
                                            } catch (IOException e) {
                                                C18960nH.A05(C7Z0.class, "IOException", e);
                                            }
                                        }
                                        C142786m3 c142786m3 = (C142786m3) c7z0.A01.get();
                                        C64352vo c64352vo = new C64352vo(122);
                                        if (str23 == null) {
                                            str23 = "";
                                        }
                                        c64352vo.A0A(str23, "locale");
                                        c142786m3.A06(c64352vo);
                                        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                                        c7z0.A02.get();
                                        AbstractC1519679d abstractC1519679dA0C = AbstractC93764aE.A0C(fbUserSession15, c84793wtA00);
                                        if (abstractC1519679dA0C != null && (obj2 = abstractC1519679dA0C.A03) != null && (c58462jcA0K = C18N.A0K((C58462jc) obj2, 1679900094, 1601823413)) != null) {
                                            ImmutableList.Builder builder4 = ImmutableList.builder();
                                            ImmutableList immutableListA0c2 = c58462jcA0K.A0c(1007941574, C58462jc.class, -2002721798);
                                            C4GG it11 = immutableListA0c2.iterator();
                                            while (it11.hasNext()) {
                                                C58462jc c58462jc = (C58462jc) it11.next();
                                                builder4.add((Object) new StickerSuggestionRule(c58462jc.A0t(338683180), c58462jc.A0t(-429802172)));
                                            }
                                            ImmutableList.Builder builder5 = ImmutableList.builder();
                                            C4GG it12 = immutableListA0c2.iterator();
                                            while (it12.hasNext()) {
                                                C58462jc c58462jc2 = (C58462jc) it12.next();
                                                builder5.add((Object) new StickerSuggestionRule(c58462jc2.A0t(338683180), c58462jc2.A0t(-429802172)));
                                            }
                                            StickerSuggestionsRuleModel stickerSuggestionsRuleModel2 = new StickerSuggestionsRuleModel(c58462jcA0K.A0t(1912933712), builder5.build(), builder4.build());
                                            C142846m9 c142846m99 = (C142846m9) c7z0.A03.get();
                                            String str24 = stickerSuggestionsRuleModel2.A02;
                                            ImmutableList immutableList7 = stickerSuggestionsRuleModel2.A01;
                                            String str25 = "";
                                            if (immutableList7 == null || (strA00 = C143306mu.A00(immutableList7)) == null) {
                                                strA00 = "";
                                            }
                                            ImmutableList immutableList8 = stickerSuggestionsRuleModel2.A00;
                                            if (immutableList8 != null && (strA002 = C143306mu.A00(immutableList8)) != null) {
                                                str25 = strA002;
                                            }
                                            sQLiteDatabaseA0E = AbstractC93734aB.A0E(c142846m99);
                                            AbstractC058503g.A01(sQLiteDatabaseA0E, 1549644078);
                                            try {
                                                ContentValues contentValuesA0A3 = AbstractC93734aB.A0A();
                                                contentValuesA0A3.put("locale", str24);
                                                contentValuesA0A3.put("sender_rule_list", strA00);
                                                contentValuesA0A3.put("recipient_rule_list", str25);
                                                sQLiteDatabaseA0E.setTransactionSuccessful();
                                                AbstractC058503g.A03(sQLiteDatabaseA0E, -1260337457);
                                                C139266fc c139266fc8 = (C139266fc) C1C7.A03(c7z0.A04, fbUserSession15, 66663);
                                                synchronized (c139266fc8) {
                                                    try {
                                                        c139266fc8.A00 = stickerSuggestionsRuleModel2;
                                                    } catch (Throwable th16) {
                                                        throw th16;
                                                    }
                                                }
                                                ImmutableList immutableList9 = stickerSuggestionsRuleModel2.A01;
                                                ImmutableList immutableList10 = immutableList9 != null ? immutableList9 : null;
                                                FetchStickerSuggestionsRuleModelResult fetchStickerSuggestionsRuleModelResult = new FetchStickerSuggestionsRuleModelResult(immutableList10, immutableList10);
                                                ((FbSharedPreferences) c7z0.A00.get()).edit().putBoolean(C1DM.A2Y, true).commit();
                                                return OperationResult.A05(fetchStickerSuggestionsRuleModelResult);
                                            } catch (Throwable th17) {
                                                th = th17;
                                                i12 = 1540481265;
                                                AbstractC058503g.A03(sQLiteDatabaseA0E, i12);
                                                throw th;
                                            }
                                        }
                                    }
                                    return OperationResult.A02(EnumC37701k2.API_ERROR);
                                }
                                Bundle bundle4 = c1nl.A00;
                                Parcelable parcelable11 = bundle4.getParcelable("stickerPack");
                                Preconditions.checkNotNull(parcelable11);
                                StickerPack stickerPack5 = (StickerPack) parcelable11;
                                C143316mv c143316mv5 = this.A08;
                                FbUserSession fbUserSession16 = this.A00;
                                Parcelable parcelable12 = bundle4.getParcelable("stickerPack");
                                Preconditions.checkNotNull(parcelable12);
                                StickerPack stickerPack6 = (StickerPack) parcelable12;
                                ImmutableList immutableListM411of = ImmutableList.m411of((Object) stickerPack6);
                                EnumC142416lP enumC142416lP4 = EnumC142416lP.A03;
                                FetchStickerPacksResult fetchStickerPacksResult6 = (FetchStickerPacksResult) C143316mv.A00(fbUserSession16, c143316mv5, new FetchStickerPacksParams(EnumC28211Dd.A04, enumC142416lP4, C0RG.A0C, null)).A09();
                                ImmutableList.Builder builder6 = new ImmutableList.Builder();
                                builder6.addAll(immutableListM411of);
                                builder6.addAll((Iterable) fetchStickerPacksResult6.A01.get());
                                ImmutableList immutableListBuild3 = builder6.build();
                                C43O c43o = new C43O(c143316mv5.A01.A00);
                                C143346my c143346my = c143316mv5.A06;
                                TriState triState = TriState.UNSET;
                                c43o.A02(new C43S(triState, c143346my, stickerPack6, null, "add-sticker-pack"));
                                c43o.A02(new C43S(triState, c143316mv5.A08, immutableListBuild3, "add-sticker-pack", "set-downloaded-packs"));
                                c43o.A01(C143316mv.A0G, "add-packs");
                                SQLiteDatabase sQLiteDatabase = ((AbstractC90724Lf) C1C7.A03(c143316mv5.A00, fbUserSession16, 66704)).get();
                                AbstractC058503g.A01(sQLiteDatabase, 583759175);
                                try {
                                    C142846m9 c142846m910 = c143316mv5.A05;
                                    EnumC142416lP enumC142416lP5 = EnumC142416lP.A04;
                                    if (c142846m910.A0K(enumC142416lP5)) {
                                        c142846m910.A0G(enumC142416lP5, immutableListM411of);
                                    }
                                    c142846m910.A0G(enumC142416lP4, immutableListM411of);
                                    sQLiteDatabase.setTransactionSuccessful();
                                    AbstractC058503g.A03(sQLiteDatabase, 1412010711);
                                    operationResultBQf = OperationResult.A00;
                                    C139266fc c139266fc9 = this.A04;
                                    if (c139266fc9.A0E(enumC142416lP5)) {
                                        c139266fc9.A09(stickerPack5, enumC142416lP5);
                                    }
                                    if (c139266fc9.A0E(enumC142416lP4)) {
                                        c139266fc9.A09(stickerPack5, enumC142416lP4);
                                    }
                                    Bundle bundleA0G4 = C18N.A0G();
                                    bundleA0G4.putParcelable("stickerPack", stickerPack5);
                                    this.A05.A00(fbUserSession16, new C1NL(bundleA0G4, fbUserSession16, "add_closed_download_preview_sticker_pack"));
                                    this.A07.A00();
                                } catch (Throwable th18) {
                                    AbstractC058503g.A03(sQLiteDatabase, -1191619610);
                                    throw th18;
                                }
                            }
                            return operationResultBQf;
                        } catch (Exception e2) {
                            ((G82) this.A0B.get()).A00(this.A00, e2);
                            throw e2;
                        }
                        ((G82) this.A0B.get()).A00(this.A00, e2);
                        throw e2;
                    }
                };
            case 381:
                return new C142776m2(c45u);
            case 382:
                return new C142786m3();
            case 383:
                return new C143316mv(c45u);
            case 384:
                return new C143326mw();
            case 385:
                return new LAI() { // from class: X.6mx
                    public static final String __redex_internal_original_name = "FetchStickerPackIdsMethod";

                    @Override // p000X.LAF
                    public /* bridge */ /* synthetic */ C84783ws A09(Object obj2) {
                        int i12;
                        FetchStickerPackIdsParams fetchStickerPackIdsParams = (FetchStickerPackIdsParams) obj2;
                        AnonymousClass066.A06(AnonymousClass001.A1S(fetchStickerPackIdsParams), "Cannot dereference null fetchParams");
                        EnumC142416lP enumC142416lP = fetchStickerPackIdsParams.A01;
                        int iOrdinal = enumC142416lP.ordinal();
                        if (iOrdinal == 0) {
                            i12 = 116;
                        } else if (iOrdinal == 1) {
                            i12 = 118;
                        } else {
                            if (iOrdinal != 2 && iOrdinal != 3) {
                                throw AnonymousClass002.A05(enumC142416lP, "Unrecognized sticker pack type: ", AnonymousClass001.A0k());
                            }
                            i12 = AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS;
                        }
                        C64352vo c64352vo = new C64352vo(i12);
                        c64352vo.A07("update_time", Long.valueOf(fetchStickerPackIdsParams.A00));
                        c64352vo.A08("sticker_store_version", "M4");
                        return c64352vo;
                    }

                    @Override // p000X.LAI
                    public /* bridge */ /* synthetic */ Object A0A(Object obj2, Object obj3) {
                        ImmutableList immutableListM410of;
                        HT4 ht4;
                        HT4 ht4A0J;
                        HT4 ht4A0J2;
                        HT4 ht42;
                        HT4 ht4A0J3;
                        HT4 ht4A0J4;
                        HT4 ht43;
                        HT4 ht4A0J5;
                        HT4 ht4A0J6;
                        HT4 ht44;
                        HT4 ht4A0J7;
                        HT4 ht4A0J8;
                        FetchStickerPackIdsParams fetchStickerPackIdsParams = (FetchStickerPackIdsParams) obj2;
                        C1BN.A0B();
                        AnonymousClass066.A00(fetchStickerPackIdsParams);
                        try {
                            EnumC142416lP enumC142416lP = fetchStickerPackIdsParams.A01;
                            int iOrdinal = enumC142416lP.ordinal();
                            if (iOrdinal == 0) {
                                HT4 ht45 = (HT4) obj3;
                                immutableListM410of = (ht45 == null || (ht4 = (HT4) ht45.A0O(C58462jc.class, 255389048)) == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, 1462616927, 474734313)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, -1118243023, -162991145)) == null) ? ImmutableList.m410of() : ht4A0J2.A0a(-1158327733, C58462jc.class);
                            } else if (iOrdinal == 1) {
                                HT4 ht46 = (HT4) obj3;
                                immutableListM410of = (ht46 == null || (ht42 = (HT4) ht46.A0O(C58462jc.class, 245699349)) == null || (ht4A0J3 = C18N.A0J(ht42, C58462jc.class, 1462616927, -1396535926)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, 552527712, -476634998)) == null) ? ImmutableList.m410of() : ht4A0J4.A0a(-1158327733, C58462jc.class);
                            } else if (iOrdinal == 2) {
                                HT4 ht47 = (HT4) obj3;
                                immutableListM410of = (ht47 == null || (ht43 = (HT4) ht47.A0O(C58462jc.class, -352004911)) == null || (ht4A0J5 = C18N.A0J(ht43, C58462jc.class, 1462616927, 1283017470)) == null || (ht4A0J6 = C18N.A0J(ht4A0J5, C58462jc.class, 749393028, 11149620)) == null) ? ImmutableList.m410of() : ht4A0J6.A0a(-1158327733, C58462jc.class);
                            } else {
                                if (iOrdinal != 3) {
                                    throw AnonymousClass002.A05(enumC142416lP, "Unrecognized sticker pack type: ", AnonymousClass001.A0k());
                                }
                                HT4 ht48 = (HT4) obj3;
                                immutableListM410of = (ht48 == null || (ht44 = (HT4) ht48.A0O(C58462jc.class, -352004911)) == null || (ht4A0J7 = C18N.A0J(ht44, C58462jc.class, 1462616927, 1283017470)) == null || (ht4A0J8 = C18N.A0J(ht4A0J7, C58462jc.class, 749393028, 11149620)) == null) ? ImmutableList.m410of() : ht4A0J8.A0a(-1158327733, C58462jc.class);
                            }
                        } catch (NullPointerException e) {
                            C18960nH.A0H(__redex_internal_original_name, "StickerPack Model access returned invalid data ", e);
                            immutableListM410of = ImmutableList.m410of();
                        }
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        C4GG it2 = immutableListM410of.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                            if (!fetchStickerPackIdsParams.A02 || ht4A0V.getTimeValue(-472881199) != ht4A0V.getTimeValue(615083646)) {
                                String strA0m = ht4A0V.A0m();
                                AnonymousClass066.A00(strA0m);
                                builderA0x.add((Object) strA0m);
                            }
                        }
                        ImmutableList immutableListBuild = builderA0x.build();
                        C24750yX.A0G(immutableListBuild, 1);
                        FetchStickerPackIdsResult fetchStickerPackIdsResult = new FetchStickerPackIdsResult();
                        fetchStickerPackIdsResult.A00 = immutableListBuild;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return fetchStickerPackIdsResult;
                    }
                };
            case 386:
                return new C143346my();
            case 387:
                return new C143356mz();
            case 388:
                return new C143366n0();
            case 389:
                return new C143376n1();
            case 390:
                return new C143396n3(c45u);
            case 391:
                return new C143406n4();
            case 392:
                return new C143416n5();
            case 393:
                return new C143436n7(c45u);
            case 394:
                return new C5UK(c45u);
            case 395:
                return new C113795Vl();
            case 396:
                return AbstractC95184cx.A00(C0RG.A15);
            case 397:
                Context context2 = (Context) AbstractC272018e.A09(null, 66026);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) C273318u.A05(context2, 65552);
                FbUserSession fbUserSession3 = C19p.A07;
                FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy2);
                C5F1 c5f1 = LiveQueryServiceRSImpl.Companion;
                C24750yX.A0G(context2, 1);
                C24750yX.A0G(fbUserSessionA062, 2);
                LiveQueryClientInfo liveQueryClientInfo = (LiveQueryClientInfo) AbstractC272018e.A07(context2, 66864);
                RealtimeConfigSourceProxy realtimeConfigSourceProxy = (RealtimeConfigSourceProxy) AbstractC272018e.A05(32897);
                XAnalyticsHolder xAnalyticsHolderBP9 = ((InterfaceC873644t) AbstractC272018e.A05(66224)).BP9();
                C24750yX.A0C(xAnalyticsHolderBP9);
                HybridData hybridDataInitHybrid = LiveQueryServiceRSImpl.initHybrid(liveQueryClientInfo, realtimeConfigSourceProxy, xAnalyticsHolderBP9, (RequestStreamClient) C1C7.A02(null, fbUserSessionA062, 49639), ((C5FJ) C1C7.A02(null, fbUserSessionA062, 132579)).A00);
                C24750yX.A0F(hybridDataInitHybrid);
                return new LiveQueryServiceRSImpl(hybridDataInitHybrid);
            case 398:
                return new PrewarmingJobsQueue();
            case 399:
                return new C142136ks((FbUserSession) obj);
            default:
                return A01(i2, i, c45u, obj);
        }
    }

    public static Object A05(AbstractMap abstractMap, C115135bK c115135bK, C115145bL c115145bL) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        abstractMap.put("prefetch.prefetch_max_cache_file_size", String.valueOf(((MobileConfigUnsafeContext) c115145bL.A01).AxI(36592369768268585L)));
        abstractMap.put("prefetch.block_on_same_cache_key_timeout_ms", String.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36605022717025732L)));
        abstractMap.put("dash.use_liger_for_live", String.valueOf(c115135bK.A03 ? 1 : 0));
        abstractMap.put("dash.use_liger_for_vod", String.valueOf(c115135bK.A04 ? 1 : 0));
        abstractMap.put("dash.use_play_when_ready_for_load_control", ConstantsKt.CAMERA_ID_BACK);
        abstractMap.put("update_prefetch_priority", ConstantsKt.CAMERA_ID_BACK);
        abstractMap.put("dummy_default_setting", ConstantsKt.CAMERA_ID_BACK);
        return abstractMap;
    }
}
