package p000X;

import android.accounts.AccountManager;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.location.LocationManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.abtest.gkprefs.GkSettingsListActivityLike;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerConfigHelper;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerFetchHelper;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerGatingHelper;
import com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.acradi.criticaldata.setter.AcraCriticalDataController;
import com.facebook.audience.wearable.cache.WearablesDeviceInfoCacheAppJob;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.protocol.GetLoggedInUserGraphQLResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.xplatcache.ARDFileCache;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.chipset.ChipsetInfoUtil;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.common.util.TriState;
import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.contacts.interfaces.model.ContactsUploadVisibility;
import com.facebook.contacts.server.UploadContactsResult;
import com.facebook.contacts.upload.ContactsUploadRunner;
import com.facebook.contacts.upload.ContactsUploadServiceHandler;
import com.facebook.contacts.upload.MessengerNewCcuServiceHandler;
import com.facebook.contacts.upload.messenger.MessengerContactUploadHelper;
import com.facebook.crypto.module.LoggedInUserCrypto;
import com.facebook.darts.DartsLoggerAppJob;
import com.facebook.darts.FileDartsLoggerAppJob;
import com.facebook.darts.MLDWDartsLoggerAppJob;
import com.facebook.debug.saddataoverlay.SadDataOverlayAppJob;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.rtc.holder.gen.DgwAuth;
import com.facebook.distribgw.rtc.holder.gen.DgwConfig;
import com.facebook.distribgw.rtc.holder.gen.DgwLoggerConfig;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.navigation.NavigationParams;
import com.facebook.fbpay.platforms.messenger.config.FBPayMessengerConfig;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fury.context.ReqContext;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.rtgql.graphqllivequeriessdk.p015di.GraphQLLiveQueriesSDKProviderDI;
import com.facebook.graphqlrealtimeservice.fbsubscription.FbGraphQLRealtimeSubscriptionService;
import com.facebook.graphqlrealtimeservice.fbsubscription.FbGraphQLRealtimeSubscriptionServiceBase;
import com.facebook.graphqlrealtimeservice.interfaces.GraphQLRealtimeService;
import com.facebook.graphservice.asset.GraphServiceAsset;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.loggedoutservice.LoggedOutGraphQLServiceJNI;
import com.facebook.graphservice.p016fb.GraphQLConsistencyDecorator;
import com.facebook.graphservice.p016fb.GraphQLConsistencyJNI;
import com.facebook.graphservice.p016fb.GraphQLObserverExecutor;
import com.facebook.graphservice.p016fb.GraphQLServiceDecorator;
import com.facebook.graphservice.p016fb.GraphQLServiceJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.growth.attribution.AttributionUriMapper;
import com.facebook.growth.sem.SemColdStartLogger;
import com.facebook.http.debug.NetworkStats;
import com.facebook.inject.FbInjector;
import com.facebook.inspiration.messenger.prefetch.InspirationMessengerAppJob;
import com.facebook.interstitial.configuration.InterstitialConfigurationComponent;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.location.platform.api.Location;
import com.facebook.mantle.messenger.voltronmanager.MantleVoltronManager;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.archivedchats.subscription.ArchivedFolderStartupSubscriber;
import com.facebook.messaging.authapplock.AuthAppLockActivity;
import com.facebook.messaging.authapplock.DeviceCredentialAuthActivity;
import com.facebook.messaging.business.plugins.adcreation.data.MessagingAdsIntentHandler;
import com.facebook.messaging.business.plugins.adcreation.data.MessagingAdsWarmUpAppJob;
import com.facebook.messaging.database.threads.switchaccountcacher.ThreadsDbCacherCryptoHelper;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.inbox.jewel.appjob.JewelClientNotificationGeneratorAppJob;
import com.facebook.messaging.integrity.csom.CSOMIntentHandler;
import com.facebook.messaging.media.upload.MediaUploadManagerAppJob;
import com.facebook.messaging.media.upload.apis.ResumableUploadCallableFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;
import com.facebook.messaging.msys.core.MsysMultiCacheAdapter;
import com.facebook.messaging.neue.nux.messenger.ndx.M4ANDXEligibilityFetcher;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.messaging.presence.plugins.msysmessenger.messengermailbox.MsysMessengerMailboxImplementation;
import com.facebook.messaging.rtc.rsys.videoscore.VideoScoreProxyImpl;
import com.facebook.messaging.screensignaldetection.ScreenSecureActionRegistrationAppJob;
import com.facebook.messaging.threadcapabilities.graphql.cache.impl.ThreadKeyCapabilitiesGraphQLState;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.impl.MsgrBackgroundSyncAppJob;
import com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager;
import com.facebook.mobileconfig.MobileConfigManagerParamsHolder;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.models.DefaultVoltronModuleLoaderImpl;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TaskTracker;
import com.facebook.notifications.channels.NotificationChannelsManager;
import com.facebook.odinusecases.metaai.ner.m4a.M4ANERAppJob;
import com.facebook.odinusecases.metaai.psi.m4a.M4APSIAppJob;
import com.facebook.onecamera.components.logging.functionalcorrectness.cppimpl.QPLUserFlowImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p014gk.store.GatekeeperWriter;
import com.facebook.pando.ConnectionManager;
import com.facebook.pando.primaryexecution.async.PandoAsyncManager;
import com.facebook.papaya.hash.DefaultHasher;
import com.facebook.papaya.log.LogSink;
import com.facebook.papaya.mldw.Host;
import com.facebook.papaya.mldw.Manager;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFADoubleLoggingBackgroundJob;
import com.facebook.payments.contactinfo.protocol.model.GetEmailContactInfoResult;
import com.facebook.payments.contactinfo.protocol.model.GetPhoneNumberContactInfoResult;
import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.payments.invoice.protocol.InvoiceConfigResult;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.protocol.model.ValidatePaymentCardBinResult;
import com.facebook.payments.picker.model.PickerScreenStyle;
import com.facebook.payments.receipt.PaymentsReceiptActivityComponentHelper;
import com.facebook.payments.shipping.model.ShippingStyle;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.preloader.ExperimentalPreloadManagerAppJob;
import com.facebook.preloader.PreloadManagerAppJob;
import com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowDeeplinkHandler;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacyflowtrigger.messenger.CABTriggerTopicData;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowIntentHandler;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.quickpromotion.QpClientMetadataAppJob;
import com.facebook.quickpromotion.interstitialondemand.QpBatchFetchAppJob;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.quickpromotion.ondemand.OnDemandControllerManager;
import com.facebook.quickpromotion.ondemand.PushOnDemandControllerManager;
import com.facebook.quickpromotion.p100ui.QuickPromotionInterstitialActivity;
import com.facebook.quickpromotion.tooltip.QPTooltipImpl;
import com.facebook.quicksilver.InstantGamePlayIntentHandler;
import com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.realtime.requeststream.RSStreamOptions;
import com.facebook.resources.impl.p102qt.loading.QTLanguagePackPreloader;
import com.facebook.rssignalingtransportplatform.dgw.gen.DgwSignalingTransportProxyFactory;
import com.facebook.rtc.activities.CallPermissionsActivity;
import com.facebook.runtimepermissions.RequestPermissionsActivity;
import com.facebook.screenshot.ScreenRecordContentObserver;
import com.facebook.screenshot.ScreenshotContentObserver;
import com.facebook.silverstone.deeplink.FbSilverstoneUriHandler;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.smartcapture.experimentation.DefaultIdCaptureExperimentConfigProvider;
import com.facebook.smartcapture.flow.C0249x2b6f93b6;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.logging.CardDataLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLoggerProvider;
import com.facebook.smartcapture.logging.GeneratedLoggingModule_07dc249c;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import com.facebook.smartcapture.p109ui.FbCreditCardUi;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.stash.core.FileStash;
import com.facebook.storage.analytics.FBFileMonitorScheduler;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.storage.cask.fbapps.adhoc.FBAppAdHocCaskRegisters;
import com.facebook.storage.trash.fbapps.FbTrashManager;
import com.facebook.systrace.Systrace;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.nativeservice.NativeTigonServiceHolder;
import com.facebook.tigon.nativeservice.authed.p114fb.NativeFBAuthedWithClientTokenTigonServiceHolder;
import com.facebook.tigon.reliablemedia.FBReliableMediaMonitor;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.traffic.rsys.C0263MC;
import com.facebook.traffic.ttrc.C0265MC;
import com.facebook.user.model.AlohaProxyUser;
import com.facebook.user.model.User;
import com.facebook.user.model.UserPhoneNumber;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.model.WorkUserInfo;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.EvictingQueue;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class L75 {
    public static C1NV A00(C4LR c4lr) {
        return new C1NV(c4lr, new C1NU());
    }

    public static C70473Ld A01(C49Q c49q) {
        return new C70473Ld(c49q.Axm(), (MobileConfigUnsafeContext) C272118f.A01(16391), (MobileConfigUnsafeContext) C272118f.A01(16392), (MobileConfigUnsafeContext) C272118f.A01(65775));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.NM9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v10, types: [X.MVk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v11, types: [X.Nxg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v12, types: [X.NDj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v13, types: [X.NLQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v14, types: [X.MWA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v15, types: [X.Lxf, X.N3y] */
    /* JADX WARN: Type inference failed for: r14v16, types: [X.Nm2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v17, types: [X.Nm4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v18, types: [X.NwA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v19, types: [X.Nw8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.MYl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v20, types: [X.N2b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v21, types: [X.NwB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v22, types: [X.Nw9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v23, types: [X.MVB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v24, types: [X.MVB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v25, types: [X.MVB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v26, types: [X.MVB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v27, types: [X.MSk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v28, types: [X.Nvy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v29, types: [X.3Pu, X.Lxu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v3, types: [X.N2D, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v30, types: [X.Lxj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v31, types: [X.Lxi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v32, types: [X.Lxh, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v33, types: [X.MXr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v34, types: [X.NG7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v35, types: [X.Niy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v36, types: [X.NvZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v37, types: [X.MZc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v38, types: [com.facebook.payments.receipt.PaymentsReceiptActivityComponentHelper, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v39, types: [X.MZF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v4, types: [X.MXN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v40, types: [X.Lxe, X.N3y] */
    /* JADX WARN: Type inference failed for: r14v41, types: [X.Nuo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v42, types: [X.NvW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v43, types: [X.NvY, X.OUF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v44, types: [X.NoP, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v45, types: [X.NxT, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v46, types: [X.NoK, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v47, types: [X.Nvm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v48, types: [X.Nix, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v49, types: [X.Niu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v5, types: [X.Nxi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v50, types: [X.MTu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v51, types: [X.MXQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v52, types: [X.NxR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v53, types: [X.MTw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v54, types: [X.NvP, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v55, types: [X.NvR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v56, types: [X.NvQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v57, types: [X.NvT, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v58, types: [X.Nvz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v59, types: [X.Nu0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6, types: [X.Nxh, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v60, types: [X.Ntz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v61, types: [X.Mzm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v62, types: [X.MPD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v63, types: [X.ND0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v64, types: [X.LJG, android.widget.ArrayAdapter] */
    /* JADX WARN: Type inference failed for: r14v65, types: [X.Msd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v66, types: [X.NuB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v67, types: [X.NuD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v68, types: [X.NuH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v69, types: [X.NKq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7, types: [X.MWw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v70, types: [X.NxU, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v71, types: [X.MPI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v72, types: [X.MTv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v73, types: [X.MTv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v74, types: [X.Nu9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v75, types: [X.LJM, android.widget.BaseAdapter] */
    /* JADX WARN: Type inference failed for: r14v76, types: [X.N0x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v77, types: [X.Lxm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v78, types: [X.MYD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v79, types: [X.MYI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8, types: [X.MYt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v80, types: [X.Lxn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v81, types: [X.N2R, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v82, types: [X.Lxk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v83, types: [X.Lxl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v84, types: [X.N28, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v85, types: [X.N2t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v86, types: [X.MYZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v87, types: [X.MWx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v88, types: [X.MPF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v89, types: [X.Nvd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9, types: [X.N2O, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v90, types: [X.Nvf, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v91, types: [X.Nve, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v92, types: [X.Mtt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v93, types: [X.Nvg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v94, types: [X.MTt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v95, types: [X.MSi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v97, types: [X.MR8, java.lang.Object] */
    public static Object A02(int i, int i2, C45U c45u, Object obj) throws Resources.NotFoundException {
        C46839MSe c46839MSe;
        switch (i) {
            case 898:
                return new C48979NeQ();
            case 899:
                C46839MSe c46839MSe2 = new C46839MSe();
                C271918d c271918dA0F = ECG.A0F(66026);
                c46839MSe2.A00 = c271918dA0F;
                c46839MSe2.A01 = c45u.BBz();
                c46839MSe2.A02 = new C3MW((Context) c271918dA0F.get());
                c46839MSe = c46839MSe2;
                break;
            case 900:
                return new C49514Npn();
            case 901:
                return new MaJ();
            case 902:
                return new C58887TeS();
            case 903:
                return new C47071Mbp();
            case 904:
                return new C58365TBr();
            case 905:
                return new C5PQ();
            case 906:
                return new FbW3CGraphApi();
            case 907:
                return new C48645NEf();
            case 908:
                return new LX4();
            case 909:
                return new LX3();
            case 910:
                return new Ny0();
            case 911:
                return new C49294NlV();
            case 912:
                return new C49293NlU();
            case 913:
                Context context = (Context) obj;
                ?? nm9 = new NM9();
                nm9.A04 = C271818c.A00(16407);
                nm9.A03 = C271818c.A00(65736);
                nm9.A00 = context;
                C0NH c0nhA0D = C18O.A0D();
                ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A07(context, 66264);
                nm9.A02 = c0nhA0D;
                nm9.A01 = viewerContext;
                c46839MSe = nm9;
                break;
            case 914:
                return new Lx9(AbstractC44812L6r.A0S(), (AbstractC864840v) C1C7.A03(null, ECI.A0F(null), 132242));
            case 915:
                return new Lx7(AbstractC44812L6r.A0S(), (AbstractC864840v) AbstractC272018e.A06(131889));
            case 916:
                return new Lx8(AbstractC44812L6r.A0S(), (AbstractC864840v) AbstractC272018e.A06(131888));
            case 917:
                return new Lx6(AbstractC44812L6r.A0S(), (AbstractC864840v) AbstractC272018e.A06(131886), (AbstractC864840v) AbstractC272018e.A06(131887));
            case 918:
                return new N1O();
            case 919:
                return new N2U();
            case 920:
                return new C48368N0l();
            case 921:
                C02S c02sA0N = AbstractC44812L6r.A0N();
                Context contextA00 = FbInjector.A00();
                ?? c46966MYl = new C46966MYl();
                c46966MYl.A01 = c02sA0N;
                c46966MYl.A00 = contextA00;
                c46839MSe = c46966MYl;
                break;
            case 922:
                return new C47791MoK();
            case 923:
                return new C49606NrL();
            case 924:
                return new C47988Mrd();
            case 925:
                ?? n2d = new N2D();
                n2d.A00 = AbstractC93744aC.A0F();
                n2d.A02 = (C46974MYt) AbstractC272018e.A06(132012);
                n2d.A01 = c45u.BBz();
                c46839MSe = n2d;
                break;
            case 926:
                ?? mxn = new MXN();
                mxn.A02 = (C47307Mfu) C272118f.A01(131448);
                mxn.A01 = (N2D) AbstractC272018e.A06(131997);
                mxn.A00 = c45u.BBz();
                c46839MSe = mxn;
                break;
            case 927:
                return new MR7();
            case 928:
                return new C47803MoW();
            case 929:
                return new O1L((InterfaceC12540aG) C272118f.A01(16518));
            case 930:
                return new NMB();
            case 931:
                MXO mxo = new MXO();
                mxo.A00 = (Context) obj;
                return mxo;
            case 932:
                return new A53();
            case 933:
                return new C47815Moi();
            case 934:
                ?? c49755Nxi = new C49755Nxi();
                c49755Nxi.A00 = FbInjector.A00();
                c49755Nxi.A0B = ECF.A0W(null, 49277);
                c49755Nxi.A0A = C271818c.A00(132002);
                c49755Nxi.A08 = C271818c.A00(131448);
                c49755Nxi.A09 = C271818c.A00(82286);
                c49755Nxi.A0C = ECK.A0N();
                c49755Nxi.A07 = ECF.A0W(null, 131514);
                c49755Nxi.A0D = c45u.BBz();
                c46839MSe = c49755Nxi;
                break;
            case 935:
                Context context2 = (Context) obj;
                ?? c49754Nxh = new C49754Nxh();
                c49754Nxh.A04 = AbstractC44814L6t.A0G();
                c49754Nxh.A03 = (C5EU) AbstractC272018e.A05(67704);
                c49754Nxh.A00 = context2;
                c49754Nxh.A05 = (C46843MSl) AbstractC272018e.A07(context2, 131514);
                c46839MSe = c49754Nxh;
                break;
            case 936:
                ?? c46932MWw = new C46932MWw();
                c46932MWw.A00 = ECH.A03();
                c46932MWw.A01 = c45u.BBz();
                c46839MSe = c46932MWw;
                break;
            case 937:
                return new C49192Niz();
            case 938:
                return new NNb();
            case 939:
                return new FBPayMessengerConfig();
            case 940:
                C47791MoK c47791MoK = (C47791MoK) C272118f.A01(131994);
                C27801Bb c27801BbA0Y = AbstractC44812L6r.A0Y(131201);
                N2O n2o = (N2O) AbstractC272018e.A09(null, 132013);
                C271918d c271918dA0W = ECF.A0W(null, 131997);
                ?? c46974MYt = new C46974MYt();
                c46974MYt.A01 = c27801BbA0Y;
                c46974MYt.A02 = c47791MoK;
                c46974MYt.A03 = n2o;
                c46974MYt.A00 = c271918dA0W;
                c46839MSe = c46974MYt;
                break;
            case 941:
                ?? n2o2 = new N2O();
                n2o2.A04 = (C47300Mfn) AbstractC272018e.A09(null, 132014);
                n2o2.A01 = ECF.A0W(null, 132039);
                n2o2.A00 = ECF.A0W(null, 132324);
                n2o2.A03 = c45u.BBz();
                n2o2.A02 = new C056602h(new C44858L8u(ECI.A0F(null), n2o2, 7));
                c46839MSe = n2o2;
                break;
            case 942:
                return new C47300Mfn();
            case 943:
                return new C46335Lwv();
            case 944:
                ?? c46899MVk = new C46899MVk();
                c46899MVk.A01 = ECF.A0W(null, 132010);
                c46899MVk.A04 = ECK.A0N();
                c46899MVk.A03 = ECF.A0W(null, 132039);
                c46899MVk.A05 = c45u.BBz();
                c46899MVk.A02 = ECF.A0U(ECF.A0A(null), 131985);
                c46839MSe = c46899MVk;
                break;
            case 945:
                return new N17();
            case 946:
                Context context3 = (Context) obj;
                ?? c49753Nxg = new C49753Nxg();
                c49753Nxg.A01 = AbstractC44814L6t.A0G();
                c49753Nxg.A03 = AbstractC44814L6t.A0X();
                c49753Nxg.A00 = context3;
                c49753Nxg.A04 = (C46843MSl) AbstractC272018e.A07(context3, 131514);
                c49753Nxg.A02 = (N2J) AbstractC272018e.A07(context3, 132299);
                c46839MSe = c49753Nxg;
                break;
            case 947:
                ?? c48633NDj = new C48633NDj();
                c48633NDj.A00 = ECH.A03();
                c48633NDj.A01 = ECK.A0N();
                c48633NDj.A04 = AbstractC44814L6t.A0X();
                c48633NDj.A03 = (N2J) AbstractC272018e.A06(132299);
                c48633NDj.A02 = c45u.BBz();
                c46839MSe = c48633NDj;
                break;
            case 948:
                return new C46338Lwy();
            case 949:
                return new C48164Mv3();
            case 950:
                return new C46330Lwq();
            case 951:
                return new C46327Lwn();
            case 952:
                return new C46337Lwx();
            case 953:
                return new C46336Lww();
            case 954:
                return new C46328Lwo();
            case 955:
                return new C46334Lwu();
            case 956:
                return new C46332Lws();
            case 957:
                return new C46333Lwt();
            case 958:
                return new C46331Lwr();
            case 959:
                return new C46329Lwp();
            case AppLinksTransportProvider.DATAX_OUTGOING_MTU /* 960 */:
                return new NG5();
            case 961:
                return new NjG();
            case 962:
                return new C46339Lwz();
            case 963:
                ?? nlq = new NLQ();
                nlq.A03 = (MWA) AbstractC272018e.A06(132036);
                nlq.A04 = (NOr) AbstractC272018e.A06(132039);
                nlq.A02 = c45u.BBz();
                c46839MSe = nlq;
                break;
            case 964:
                ?? mwa = new MWA();
                mwa.A07 = (NNb) AbstractC272018e.A06(132010);
                mwa.A05 = ECK.A0N();
                mwa.A0C = (NOr) AbstractC272018e.A06(132039);
                mwa.A06 = c45u.BBz();
                mwa.A00 = FbInjector.A00();
                mwa.A0A = (N2D) AbstractC272018e.A06(131997);
                mwa.A0B = (N2O) AbstractC272018e.A06(132013);
                c46839MSe = mwa;
                break;
            case 965:
                ?? c46349Lxf = new C46349Lxf();
                c46349Lxf.A0A = C18N.A0f();
                c46349Lxf.A05 = new NEb(c46349Lxf);
                c46349Lxf.A0B = "";
                c46349Lxf.A0E = false;
                c46349Lxf.A0D = false;
                c46349Lxf.A04 = c45u.BBz();
                HTL htl = (HTL) AbstractC272018e.A06(644);
                NjN njNA0b = AbstractC44814L6t.A0b();
                C49Y c49y = (C49Y) C28231Dh.A01(ECH.A03(), 65619);
                Executor executorA17 = ECH.A17();
                c46349Lxf.A03 = htl;
                c46349Lxf.A01 = c49y;
                c46349Lxf.A09 = njNA0b;
                c46349Lxf.A0C = executorA17;
                c46839MSe = c46349Lxf;
                break;
            case 966:
                return new C48315Mz9();
            case 967:
                return new NOr();
            case 968:
                return new GkSettingsListActivityLike();
            case 969:
                return new C48247Mxs();
            case 970:
                ?? nm2 = new Nm2();
                nm2.A02 = C271918d.A00(101003);
                nm2.A03 = C271818c.A00(65733);
                nm2.A01 = AbstractC93744aC.A0G();
                nm2.A00 = (Context) obj;
                c46839MSe = nm2;
                break;
            case 971:
                ?? c49322Nm4 = new C49322Nm4();
                c49322Nm4.A04 = C271918d.A00(101002);
                c49322Nm4.A03 = AbstractC93744aC.A0G();
                c49322Nm4.A05 = C271818c.A00(65733);
                c49322Nm4.A02 = AbstractC44811L6q.A0D();
                c49322Nm4.A00 = (Context) obj;
                c49322Nm4.A01 = ECK.A0P();
                c46839MSe = c49322Nm4;
                break;
            case 972:
                return new C48066Mt0();
            case 973:
                return new C49742Nwe();
            case 974:
                return new C49743Nwf();
            case 975:
                ?? nwA = new NwA();
                nwA.A02 = c45u.BBz();
                nwA.A00 = ECH.A03();
                nwA.A04 = (NwB) AbstractC272018e.A06(132050);
                nwA.A01 = C18O.A0D();
                nwA.A03 = AbstractC44814L6t.A0b();
                nwA.A06 = ECH.A17();
                c46839MSe = nwA;
                break;
            case 976:
                ?? nw8 = new Nw8();
                nw8.A01 = (NwB) AbstractC272018e.A06(132050);
                nw8.A00 = c45u.BBz();
                c46839MSe = nw8;
                break;
            case 977:
                ?? c48388N2b = new C48388N2b();
                c48388N2b.A08 = (ND2) AbstractC272018e.A06(132213);
                c48388N2b.A04 = c45u.BBz();
                C0NH c0nhA0D2 = C18O.A0D();
                NjG njGA0i = AbstractC44812L6r.A0i();
                NjN njNA0b2 = AbstractC44814L6t.A0b();
                Context context4 = (Context) AbstractC272018e.A06(66026);
                C35291fi c35291fiA0C = AbstractC44814L6t.A0C();
                Activity activityA04 = C0DE.A04((Context) AbstractC272018e.A06(66026));
                Executor executorA172 = ECH.A17();
                C06I c06iA0p = AbstractC44812L6r.A0p();
                C44818L6z c44818L6z = new C44818L6z((Object) c48388N2b, 32);
                N2D n2d2 = (N2D) AbstractC272018e.A06(131997);
                C46974MYt c46974MYt2 = (C46974MYt) AbstractC272018e.A06(132012);
                C6UO c6uoA0Q = AbstractC36440HSv.A0Q();
                c48388N2b.A03 = c0nhA0D2;
                c48388N2b.A07 = njGA0i;
                c48388N2b.A0A = njNA0b2;
                c48388N2b.A01 = context4;
                c48388N2b.A02 = c35291fiA0C;
                c48388N2b.A00 = activityA04;
                c48388N2b.A0H = executorA172;
                c48388N2b.A0D = c06iA0p;
                c48388N2b.A0I = c44818L6z;
                c48388N2b.A06 = n2d2;
                c48388N2b.A05 = c46974MYt2;
                c48388N2b.A09 = c6uoA0Q;
                c46839MSe = c48388N2b;
                break;
            case 978:
                ?? nwB = new NwB();
                Context contextA03 = ECH.A03();
                nwB.A00 = contextA03;
                nwB.A04 = ECK.A0N();
                nwB.A03 = AbstractC93744aC.A0G();
                nwB.A05 = AbstractC44811L6q.A0E();
                nwB.A0B = (C46842MSk) AbstractC272018e.A06(132052);
                nwB.A08 = AbstractC44814L6t.A0X();
                nwB.A01 = AbstractC44812L6r.A0S();
                nwB.A0D = (AnonymousClass469) C272118f.A01(16407);
                nwB.A09 = (LaZ) AbstractC272018e.A06(131527);
                nwB.A0A = (C45245Lab) AbstractC272018e.A06(131528);
                nwB.A07 = (N2J) AbstractC272018e.A06(132299);
                nwB.A06 = c45u.BBz();
                nwB.A02 = ECF.A0U(contextA03, 132003);
                c46839MSe = nwB;
                break;
            case 979:
                ?? nw9 = new Nw9();
                nw9.A02 = c45u.BBz();
                nw9.A00 = ECF.A0A(null);
                nw9.A04 = (NwB) AbstractC272018e.A09(null, 132050);
                nw9.A06 = ECH.A17();
                nw9.A03 = AbstractC44814L6t.A0b();
                nw9.A01 = ECF.A0W(null, 68401);
                c46839MSe = nw9;
                break;
            case 980:
                return AbstractC272018e.A06(132057);
            case 981:
                CardFormStyle cardFormStyle = CardFormStyle.P2P_PAY_EDIT;
                C271918d c271918dA0W2 = ECF.A0W(null, 132137);
                C271918d c271918dA0W3 = ECF.A0W(null, 132319);
                C271918d c271918dA0W4 = ECF.A0W(null, 132138);
                C271918d c271918dA0W5 = ECF.A0W(null, 132060);
                C271918d c271918dA0W6 = ECF.A0W(null, 132047);
                ?? ly1 = new Ly1();
                ly1.A05 = cardFormStyle;
                ly1.A03 = c271918dA0W2;
                ly1.A00 = c271918dA0W3;
                ly1.A01 = c271918dA0W4;
                ly1.A04 = c271918dA0W5;
                ly1.A02 = c271918dA0W6;
                c46839MSe = ly1;
                break;
            case 982:
                CardFormStyle cardFormStyle2 = CardFormStyle.SIMPLE;
                C271918d c271918dA0W7 = ECF.A0W(null, 132136);
                C271918d c271918dA0W8 = ECF.A0W(null, 132320);
                C271918d c271918dA0W9 = ECF.A0W(null, 132140);
                C271918d c271918dA0W10 = ECF.A0W(null, 132060);
                C271918d c271918dA0W11 = ECF.A0W(null, 132050);
                ?? ly2 = new Ly2();
                ly2.A05 = cardFormStyle2;
                ly2.A03 = c271918dA0W7;
                ly2.A00 = c271918dA0W8;
                ly2.A01 = c271918dA0W9;
                ly2.A04 = c271918dA0W10;
                ly2.A02 = c271918dA0W11;
                c46839MSe = ly2;
                break;
            case 983:
                CardFormStyle cardFormStyle3 = CardFormStyle.CONFIRM_CSC;
                C271918d c271918dA0W12 = ECF.A0W(null, 132136);
                C271918d c271918dA0W13 = ECF.A0W(null, 132320);
                C271918d c271918dA0W14 = ECF.A0W(null, 132141);
                C271918d c271918dA0W15 = ECF.A0W(null, 132060);
                C271918d c271918dA0W16 = ECF.A0W(null, 132048);
                ?? ly3 = new Ly3();
                ly3.A05 = cardFormStyle3;
                ly3.A03 = c271918dA0W12;
                ly3.A00 = c271918dA0W13;
                ly3.A01 = c271918dA0W14;
                ly3.A04 = c271918dA0W15;
                ly3.A02 = c271918dA0W16;
                c46839MSe = ly3;
                break;
            case 984:
                CardFormStyle cardFormStyle4 = CardFormStyle.P2P_PAY_ADD;
                C271918d c271918dA0W17 = ECF.A0W(null, 115400);
                C271918d c271918dA0W18 = ECF.A0W(null, 132318);
                C271918d c271918dA0W19 = ECF.A0W(null, 132139);
                C271918d c271918dA0W20 = ECF.A0W(null, 132060);
                C271918d c271918dA0W21 = ECF.A0W(null, 132051);
                ?? ly0 = new Ly0();
                ly0.A05 = cardFormStyle4;
                ly0.A03 = c271918dA0W17;
                ly0.A00 = c271918dA0W18;
                ly0.A01 = c271918dA0W19;
                ly0.A04 = c271918dA0W20;
                ly0.A02 = c271918dA0W21;
                c46839MSe = ly0;
                break;
            case 985:
                ?? c46842MSk = new C46842MSk();
                c46842MSk.A00 = ECF.A0W(null, 132238);
                c46842MSk.A01 = c45u.BBz();
                Set<MVB> setA0C = AbstractC272018e.A0C(null, 349);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                for (MVB mvb : setA0C) {
                    builderA0O.put(mvb.A05, mvb);
                }
                c46842MSk.A02 = builderA0O.build();
                c46839MSe = c46842MSk;
                break;
            case 986:
                return new C47956Mr7();
            case 987:
                return new C49488Np9();
            case 988:
                ?? c49738Nvy = new C49738Nvy();
                c49738Nvy.A00 = ECH.A03();
                c49738Nvy.A03 = (C47816Moj) C272118f.A01(131890);
                c49738Nvy.A01 = ECK.A0N();
                c49738Nvy.A02 = c45u.BBz();
                c46839MSe = c49738Nvy;
                break;
            case 989:
                return new C49509Npi();
            case 990:
                return new C49468Noo();
            case 991:
                return new C49466Nom();
            case 992:
                return new C49465Nol();
            case 993:
                return new Nwd();
            case 994:
                return new C49463Noj();
            case 995:
                ?? c46363Lxu = new C46363Lxu();
                c46363Lxu.A00 = "PaymentWebServiceHandler";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C5RA c5raA0S = AbstractC44812L6r.A0S();
                C44818L6z c44818L6z2 = new C44818L6z((Object) c46363Lxu, 29);
                C49468Noo c49468Noo = (C49468Noo) C272118f.A01(132062);
                C49509Npi c49509Npi = (C49509Npi) C272118f.A01(132061);
                C45250Lah c45250Lah = (C45250Lah) C272118f.A01(132080);
                C49467Non c49467Non = (C49467Non) AbstractC272018e.A06(131820);
                C49461Noh c49461Noh = (C49461Noh) AbstractC272018e.A06(132104);
                C49463Noj c49463Noj = (C49463Noj) AbstractC272018e.A06(132066);
                C49462Noi c49462Noi = (C49462Noi) C272118f.A01(131818);
                C49464Nok c49464Nok = (C49464Nok) AbstractC272018e.A06(131814);
                C49465Nol c49465Nol = (C49465Nol) C272118f.A01(132064);
                C49469Nop c49469Nop = (C49469Nop) C272118f.A01(100901);
                C45251Lai c45251Lai = (C45251Lai) C272118f.A01(132081);
                C46366Lxx c46366Lxx = (C46366Lxx) C272118f.A01(132087);
                C46367Lxy c46367Lxy = (C46367Lxy) C272118f.A01(132086);
                C46368Lxz c46368Lxz = (C46368Lxz) C272118f.A01(132085);
                C49438NoH c49438NoH = (C49438NoH) AbstractC272018e.A06(131882);
                C49487Np8 c49487Np8 = (C49487Np8) AbstractC272018e.A06(132069);
                C49446NoP c49446NoP = (C49446NoP) AbstractC272018e.A06(132100);
                C49488Np9 c49488Np9 = (C49488Np9) AbstractC272018e.A06(132059);
                C49497NpQ c49497NpQ = (C49497NpQ) AbstractC272018e.A06(132103);
                C49441NoK c49441NoK = (C49441NoK) AbstractC272018e.A06(132102);
                C45248Lae c45248Lae = (C45248Lae) C272118f.A01(131884);
                C45249Laf c45249Laf = (C45249Laf) AbstractC272018e.A06(132076);
                NoE noE = (NoE) AbstractC272018e.A06(131812);
                NoD noD = (NoD) AbstractC272018e.A06(131813);
                C49436NoF c49436NoF = (C49436NoF) AbstractC272018e.A06(131819);
                C49437NoG c49437NoG = (C49437NoG) AbstractC272018e.A06(131815);
                C45253Lak c45253Lak = (C45253Lak) C272118f.A01(101079);
                C9D0 c9d0 = (C9D0) C272118f.A01(69241);
                N1Z n1z = (N1Z) C272118f.A01(132079);
                c46363Lxu.A00 = c5raA0S;
                c46363Lxu.A0U = c44818L6z2;
                c46363Lxu.A0O = c49468Noo;
                c46363Lxu.A05 = c49509Npi;
                c46363Lxu.A0M = c45250Lah;
                c46363Lxu.A0I = c49467Non;
                c46363Lxu.A02 = c49461Noh;
                c46363Lxu.A04 = c49463Noj;
                c46363Lxu.A03 = c49462Noi;
                c46363Lxu.A06 = c49464Nok;
                c46363Lxu.A07 = c49465Nol;
                c46363Lxu.A0S = c49469Nop;
                c46363Lxu.A0N = c45251Lai;
                c46363Lxu.A0J = c46366Lxx;
                c46363Lxu.A0K = c46367Lxy;
                c46363Lxu.A0L = c46368Lxz;
                c46363Lxu.A0Q = c49438NoH;
                c46363Lxu.A09 = c49487Np8;
                c46363Lxu.A0R = c49446NoP;
                c46363Lxu.A0T = c49488Np9;
                c46363Lxu.A0C = c49497NpQ;
                c46363Lxu.A0B = c49441NoK;
                c46363Lxu.A0E = c45248Lae;
                c46363Lxu.A0F = c45249Laf;
                c46363Lxu.A0D = noE;
                c46363Lxu.A0A = noD;
                c46363Lxu.A0H = c49436NoF;
                c46363Lxu.A0P = c49437NoG;
                c46363Lxu.A0G = c45253Lak;
                c46363Lxu.A08 = c9d0;
                c46363Lxu.A01 = n1z;
                c46839MSe = c46363Lxu;
                break;
            case 996:
                return new NjN();
            case 997:
                return new C49487Np8();
            case 998:
                FbUserSession fbUserSession = (FbUserSession) obj;
                ?? c46353Lxj = new C46353Lxj();
                c46353Lxj.A00 = fbUserSession;
                GatekeeperWriter gatekeeperWriter = (GatekeeperWriter) AbstractC272018e.A05(69098);
                LZQ lzq = (LZQ) C1C7.A04(fbUserSession, 100648);
                N1Z n1zA0c = AbstractC44814L6t.A0c();
                c46353Lxj.A01 = gatekeeperWriter;
                c46353Lxj.A02 = lzq;
                c46353Lxj.A03 = n1zA0c;
                c46839MSe = c46353Lxj;
                break;
            case 999:
                ?? c46352Lxi = new C46352Lxi();
                c46352Lxi.A00 = (FbUserSession) obj;
                N1Z n1zA0c2 = AbstractC44814L6t.A0c();
                C48271MyO c48271MyO = (C48271MyO) C272118f.A01(132175);
                c46352Lxi.A02 = n1zA0c2;
                c46352Lxi.A01 = c48271MyO;
                c46839MSe = c46352Lxi;
                break;
            case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                ?? c46351Lxh = new C46351Lxh();
                c46351Lxh.A00 = fbUserSession2;
                c46351Lxh.A02 = AbstractC44814L6t.A0c();
                c46351Lxh.A01 = (C49191Niy) C1C7.A04(fbUserSession2, 132077);
                c46839MSe = c46351Lxh;
                break;
            case 1001:
                ?? c46950MXr = new C46950MXr();
                c46950MXr.A04 = "p2p_payments";
                c46950MXr.A03 = AbstractC44814L6t.A0b();
                c46950MXr.A02 = (C6WE) AbstractC272018e.A06(67084);
                c46950MXr.A00 = ECK.A0N();
                c46950MXr.A01 = c45u.BBz();
                c46839MSe = c46950MXr;
                break;
            case 1002:
                ?? ng7 = new NG7();
                ng7.A00 = ECF.A0A(null);
                ng7.A05 = C271818c.A00(101306);
                ng7.A01 = AbstractC93744aC.A0G();
                ng7.A03 = ECF.A0W(null, 68409);
                ng7.A08 = (C6WE) AbstractC272018e.A09(null, 67084);
                ng7.A07 = (C46949MXq) AbstractC272018e.A09(null, 131834);
                ng7.A09 = AbstractC36440HSv.A0Q();
                ng7.A0B = (MZF) AbstractC272018e.A09(null, 132091);
                ng7.A02 = ECF.A0W(null, 115352);
                ng7.A0A = (J78) AbstractC272018e.A09(null, 115217);
                ng7.A04 = C271818c.A00(32774);
                ng7.A06 = c45u.BBz();
                c46839MSe = ng7;
                break;
            case 1003:
                return new C47955Mr6();
            case 1004:
                return new C45249Laf();
            case 1005:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                ?? c49191Niy = new C49191Niy();
                c49191Niy.A00 = fbUserSession3;
                C48271MyO c48271MyO2 = (C48271MyO) C272118f.A01(132175);
                NMf nMf = (NMf) AbstractC272018e.A05(132174);
                N0x n0x = (N0x) C1C7.A04(fbUserSession3, 132166);
                N2R n2r = (N2R) C1C7.A04(fbUserSession3, 132171);
                C49459Nof c49459Nof = (C49459Nof) C272118f.A01(131829);
                C49509Npi c49509Npi2 = (C49509Npi) C272118f.A01(132061);
                C45250Lah c45250Lah2 = (C45250Lah) C272118f.A01(132080);
                C45251Lai c45251Lai2 = (C45251Lai) C272118f.A01(132081);
                C45249Laf c45249Laf2 = (C45249Laf) AbstractC272018e.A05(132076);
                C49466Nom c49466Nom = (C49466Nom) C272118f.A01(132063);
                N1Z n1zA0c3 = AbstractC44814L6t.A0c();
                C5RA c5raA0S2 = AbstractC44812L6r.A0S();
                NG1 ng1 = (NG1) C1C7.A04(fbUserSession3, 101201);
                C48316MzA c48316MzA = (C48316MzA) C1C7.A04(fbUserSession3, 132082);
                c49191Niy.A02 = c48271MyO2;
                c49191Niy.A05 = c48316MzA;
                c49191Niy.A04 = ng1;
                c49191Niy.A06 = nMf;
                c49191Niy.A08 = n0x;
                c49191Niy.A07 = n2r;
                c49191Niy.A03 = c49459Nof;
                c49191Niy.A0A = c49509Npi2;
                c49191Niy.A0D = c45250Lah2;
                c49191Niy.A0E = c45251Lai2;
                c49191Niy.A0B = c45249Laf2;
                c49191Niy.A0C = c49466Nom;
                c49191Niy.A09 = n1zA0c3;
                c49191Niy.A01 = c5raA0S2;
                c46839MSe = c49191Niy;
                break;
            case 1006:
                return new C46364Lxv();
            case 1007:
                return new N1Z();
            case 1008:
                return new C45250Lah();
            case 1009:
                return new C45251Lai();
            case 1010:
                return new C48316MzA();
            case 1011:
                return new C47807Moa();
            case 1012:
                return new C47808Mob();
            case 1013:
                return new C46368Lxz();
            case 1014:
                return new C46367Lxy();
            case 1015:
                return new C46366Lxx();
            case 1016:
                Context context5 = (Context) obj;
                ?? nvZ = new NvZ();
                nvZ.A07 = AbstractC44814L6t.A0b();
                nvZ.A05 = (C48663NFh) C272118f.A01(132092);
                nvZ.A06 = AbstractC36440HSv.A0Q();
                nvZ.A01 = C271818c.A00(101175);
                nvZ.A03 = ECK.A0N();
                nvZ.A00 = context5;
                nvZ.A02 = ECF.A0U(context5, 99519);
                nvZ.A04 = (C46949MXq) AbstractC272018e.A07(context5, 131834);
                nvZ.A08 = (C48388N2b) AbstractC272018e.A07(context5, 132049);
                c46839MSe = nvZ;
                break;
            case 1017:
                Context context6 = (Context) obj;
                ?? c46982MZc = new C46982MZc();
                c46982MZc.A03 = AbstractC36440HSv.A0Q();
                c46982MZc.A06 = (C40863JVp) C272118f.A01(115120);
                c46982MZc.A00 = context6;
                C44858L8u c44858L8u = new C44858L8u(context6, c46982MZc, 9);
                C48663NFh c48663NFh = (C48663NFh) C272118f.A01(132092);
                C46949MXq c46949MXq = (C46949MXq) AbstractC272018e.A07(context6, 131834);
                NvZ nvZ2 = (NvZ) C28231Dh.A01(context6, 132088);
                c46982MZc.A04 = (NvZ) C28231Dh.A01(context6, 132088);
                c46982MZc.A07 = c44858L8u;
                c46982MZc.A02 = c48663NFh;
                c46982MZc.A01 = c46949MXq;
                c46982MZc.A05 = nvZ2;
                c46839MSe = c46982MZc;
                break;
            case 1018:
                ?? paymentsReceiptActivityComponentHelper = new PaymentsReceiptActivityComponentHelper();
                paymentsReceiptActivityComponentHelper.A00 = ECH.A03();
                paymentsReceiptActivityComponentHelper.A01 = (ViewerContext) AbstractC272018e.A06(66264);
                paymentsReceiptActivityComponentHelper.A02 = c45u.BBz();
                c46839MSe = paymentsReceiptActivityComponentHelper;
                break;
            case 1019:
                ?? mzf = new MZF();
                Context contextA032 = ECH.A03();
                ViewerContext viewerContext2 = (ViewerContext) AbstractC272018e.A06(66264);
                mzf.A00 = contextA032;
                mzf.A01 = viewerContext2;
                c46839MSe = mzf;
                break;
            case 1020:
                return new C48663NFh();
            case 1021:
                return new NxS((Context) obj);
            case 1022:
                ?? c46348Lxe = new C46348Lxe();
                c46348Lxe.A05 = new C48275MyS(c46348Lxe);
                c46348Lxe.A02 = c45u.BBz();
                C46350Lxg c46350Lxg = (C46350Lxg) AbstractC272018e.A06(132095);
                C48388N2b c48388N2b2 = (C48388N2b) AbstractC272018e.A06(132049);
                c46348Lxe.A03 = c46350Lxg;
                c46348Lxe.A07 = c48388N2b2;
                c46839MSe = c46348Lxe;
                break;
            case 1023:
                return new C46350Lxg();
            case 1024:
                return new C47954Mr5();
            case 1025:
                ?? c49704Nuo = new C49704Nuo();
                c49704Nuo.A00 = ECF.A0A(null);
                c49704Nuo.A01 = (ViewerContext) AbstractC272018e.A09(null, 66264);
                c49704Nuo.A08 = (C47307Mfu) C272118f.A01(131448);
                c49704Nuo.A04 = C271818c.A00(101175);
                c49704Nuo.A09 = (NOr) AbstractC272018e.A09(null, 132039);
                c49704Nuo.A06 = C271818c.A00(101306);
                c49704Nuo.A05 = C271818c.A00(132002);
                c49704Nuo.A02 = ECF.A0W(null, 131998);
                c49704Nuo.A03 = AbstractC93744aC.A0G();
                c49704Nuo.A07 = c45u.BBz();
                c46839MSe = c49704Nuo;
                break;
            case 1026:
                ?? nvW = new NvW();
                nvW.A04 = C271818c.A00(132068);
                nvW.A07 = C271818c.A00(32774);
                nvW.A00 = ECF.A0W(null, 66026);
                nvW.A03 = C271818c.A00(49324);
                nvW.A05 = ECK.A0N();
                nvW.A01 = ECF.A0W(null, 132306);
                nvW.A06 = AbstractC44811L6q.A0F();
                nvW.A02 = AbstractC93744aC.A0F();
                nvW.A09 = new C49718Nvc(nvW);
                nvW.A08 = c45u.BBz();
                c46839MSe = nvW;
                break;
            case 1027:
                ?? nvY = new NvY();
                nvY.A06 = AbstractC36440HSv.A0Q();
                nvY.A02 = ECK.A0N();
                nvY.A03 = c45u.BBz();
                Context contextA033 = ECH.A03();
                NjN njNA0b3 = AbstractC44814L6t.A0b();
                C77713jH c77713jH = (C77713jH) C272118f.A01(32774);
                C48663NFh c48663NFh2 = (C48663NFh) C272118f.A01(132092);
                NvW nvW2 = (NvW) AbstractC272018e.A06(132098);
                nvY.A00 = contextA033;
                nvY.A07 = njNA0b3;
                nvY.A01 = c77713jH;
                nvY.A04 = c48663NFh2;
                nvY.A05 = nvW2;
                nvW2.A09 = nvY;
                c46839MSe = nvY;
                break;
            case 1028:
                ?? c49446NoP2 = new C49446NoP();
                c49446NoP2.A03 = AbstractC36440HSv.A0Q();
                c49446NoP2.A00 = ECH.A03();
                c49446NoP2.A02 = c45u.BBz();
                c49446NoP2.A05 = AbstractC44812L6r.A0r();
                c49446NoP2.A01 = AbstractC44812L6r.A0P();
                c49446NoP2.A04 = (NF1) C272118f.A01(100995);
                c46839MSe = c49446NoP2;
                break;
            case 1029:
                ?? nxT = new NxT();
                nxT.A09 = (NEc) C272118f.A01(132108);
                nxT.A02 = ECF.A0W(null, 66203);
                nxT.A04 = C271818c.A00(32774);
                nxT.A05 = c45u.BBz();
                String str = (String) AbstractC272018e.A09(null, 66270);
                C1D3 c1d3A0J = AbstractC36440HSv.A0J();
                NxU nxU = (NxU) AbstractC272018e.A09(null, 132156);
                C27801Bb c27801BbA0Y2 = AbstractC44812L6r.A0Y(132093);
                Executor executorA173 = ECH.A17();
                C0NH c0nhA0D3 = C18O.A0D();
                nxT.A0B = str;
                nxT.A01 = c1d3A0J;
                nxT.A0A = nxU;
                nxT.A03 = c27801BbA0Y2;
                nxT.A0C = executorA173;
                nxT.A00 = c0nhA0D3;
                N0I n0i = (N0I) C28231Dh.A01(ECF.A0A(null), 115295);
                MGg mGg = MGg.A09;
                nxT.A07 = n0i.A01(mGg);
                ImmutableMap immutableMap = ((N0I) C28231Dh.A01(ECF.A0A(null), 115295)).A02;
                if (!immutableMap.containsKey(mGg)) {
                    mGg = MGg.A02;
                }
                nxT.A06 = (InterfaceC50841OfB) ((AbstractC48107Mtr) immutableMap.get(mGg)).A00.get();
                c46839MSe = nxT;
                break;
            case 1030:
                ?? c49441NoK2 = new C49441NoK();
                c49441NoK2.A02 = (String) AbstractC272018e.A06(66270);
                c49441NoK2.A00 = (NF1) C272118f.A01(100995);
                c49441NoK2.A01 = AbstractC44812L6r.A0r();
                c46839MSe = c49441NoK2;
                break;
            case 1031:
                return new C49497NpQ();
            case 1032:
                return new C49461Noh();
            case 1033:
                ?? c49728Nvm = new C49728Nvm();
                c49728Nvm.A00 = FbInjector.A00();
                c49728Nvm.A04 = AbstractC36440HSv.A0Q();
                c49728Nvm.A01 = ECK.A0N();
                c49728Nvm.A06 = false;
                c49728Nvm.A02 = c45u.BBz();
                c46839MSe = c49728Nvm;
                break;
            case 1034:
                ?? c49190Nix = new C49190Nix();
                c49190Nix.A00 = FbInjector.A00();
                c49190Nix.A04 = C271818c.A00(49403);
                c49190Nix.A03 = AbstractC44811L6q.A0D();
                c49190Nix.A01 = (FbUserSession) obj;
                c46839MSe = c49190Nix;
                break;
            case 1035:
                return new C49730Nvo();
            case 1036:
                return new NEc();
            case 1037:
                NvX nvX = new NvX();
                NvW nvW3 = (NvW) AbstractC272018e.A06(132098);
                nvX.A00 = nvW3;
                nvW3.A09 = nvX;
                return nvX;
            case 1038:
                return new C46362Lxt();
            case 1039:
                return new KFM();
            case 1040:
                return new C49731Nvp();
            case 1041:
                return new C49729Nvn();
            case 1042:
                return new NLC();
            case 1043:
                ?? c49187Niu = new C49187Niu();
                c49187Niu.A00 = FbInjector.A00();
                c49187Niu.A01 = (FbUserSession) obj;
                c46839MSe = c49187Niu;
                break;
            case 1044:
                return new NCQ();
            case 1045:
                return new C48698NLi();
            case 1046:
                return new C47813Mog();
            case 1047:
                EnumC46558MFl enumC46558MFl = EnumC46558MFl.A03;
                C49728Nvm c49728Nvm2 = (C49728Nvm) AbstractC272018e.A06(132105);
                C49730Nvo c49730Nvo = (C49730Nvo) AbstractC272018e.A06(132107);
                KFL kfl = (KFL) AbstractC272018e.A06(115390);
                ?? c46361Lxs = new C46361Lxs();
                c46361Lxs.A00 = enumC46558MFl;
                c46361Lxs.A01 = c49728Nvm2;
                c46361Lxs.A03 = c49730Nvo;
                c46361Lxs.A02 = kfl;
                c46839MSe = c46361Lxs;
                break;
            case 1048:
                return new C48052Msm();
            case 1049:
                return new C48053Msn();
            case 1050:
                C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                C0NH c0nhA0D4 = C18O.A0D();
                C27801Bb c27801BbA0U = ECF.A0U(ECH.A03(), 132183);
                ?? mxq = new MXQ();
                mxq.A01 = c45761zk;
                mxq.A02 = (MPF) c27801BbA0U.get();
                mxq.A00 = c0nhA0D4;
                c46839MSe = mxq;
                break;
            case 1051:
                ?? nxR = new NxR();
                nxR.A00 = ECH.A03();
                nxR.A01 = (C41876Jqw) C272118f.A01(115468);
                nxR.A05 = (C47951Mr2) AbstractC272018e.A06(132124);
                nxR.A03 = ECG.A0B();
                nxR.A02 = AbstractC36439HSu.A0Q();
                nxR.A04 = c45u.BBz();
                c46839MSe = nxR;
                break;
            case 1052:
                return new C47951Mr2();
            case 1053:
                return new N0W();
            case 1054:
                return new C48051Msl();
            case 1055:
                Context context7 = (Context) obj;
                ?? c46872MTw = new C46872MTw();
                c46872MTw.A02 = AbstractC44814L6t.A0I();
                c46872MTw.A00 = ECF.A0U(context7, 132007);
                c46872MTw.A03 = AbstractC22352AkD.A0J(context7, 132006);
                c46872MTw.A01 = ECF.A0U(context7, 132018);
                c46839MSe = c46872MTw;
                break;
            case 1056:
                return new NvS();
            case 1057:
                ?? nvP = new NvP();
                nvP.A00 = (Context) obj;
                nvP.A02 = (N1X) AbstractC272018e.A05(132135);
                c46839MSe = nvP;
                break;
            case 1058:
                Context context8 = (Context) obj;
                ?? nvR = new NvR();
                nvR.A01 = context8;
                nvR.A02 = (N1X) AbstractC272018e.A05(132135);
                nvR.A00 = context8.getResources().getDimensionPixelSize(2132344837);
                PaymentFormEditTextView paymentFormEditTextView = new PaymentFormEditTextView(context8, null);
                nvR.A06 = paymentFormEditTextView;
                paymentFormEditTextView.A0Z(nvR.A01.getString(2132033128));
                Context context9 = paymentFormEditTextView.getContext();
                int dimensionPixelSize = context9.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                int iA09 = AbstractC36437HSs.A09(context9, C01882._name_removed__res_0x7f19000e);
                int i3 = nvR.A00;
                paymentFormEditTextView.setPadding(dimensionPixelSize, iA09, i3, i3);
                PaymentFormEditTextView paymentFormEditTextView2 = new PaymentFormEditTextView(context8, null);
                nvR.A05 = paymentFormEditTextView2;
                paymentFormEditTextView2.A0Z(nvR.A01.getString(2132030957));
                AbstractC44813L6s.A16(paymentFormEditTextView2, 8194);
                int i4 = nvR.A00;
                Context context10 = paymentFormEditTextView2.getContext();
                paymentFormEditTextView2.setPadding(i4, AbstractC36437HSs.A09(context10, C01882._name_removed__res_0x7f19000e), AbstractC36437HSs.A09(context10, C01882._name_removed__res_0x7f19000e), i4);
                c46839MSe = nvR;
                break;
            case 1059:
                ?? nvQ = new NvQ();
                nvQ.A01 = (C183928l4) C272118f.A01(66545);
                nvQ.A00 = (Context) obj;
                c46839MSe = nvQ;
                break;
            case 1060:
                return new NuY();
            case 1061:
                ?? nvT = new NvT();
                nvT.A01 = AbstractC76803hP.A03();
                nvT.A00 = (Context) obj;
                nvT.A02 = (N1X) AbstractC272018e.A05(132135);
                c46839MSe = nvT;
                break;
            case 1062:
                return new NuO();
            case 1063:
                return new N1X();
            case 1064:
                return new NwF();
            case 1065:
                return new NwG();
            case 1066:
                return new Nw0();
            case 1067:
                ?? c49739Nvz = new C49739Nvz();
                Nw1 nw1 = (Nw1) AbstractC272018e.A06(132140);
                Context contextA034 = ECH.A03();
                c49739Nvz.A01 = nw1;
                c49739Nvz.A00 = contextA034;
                c46839MSe = c49739Nvz;
                break;
            case 1068:
                return new Nw1();
            case 1069:
                return new Nw2();
            case 1070:
                Context context11 = (Context) obj;
                ?? nu0 = new Nu0();
                C5LB c5lbA0d = AbstractC44814L6t.A0d();
                LxB lxB = (LxB) AbstractC272018e.A07(context11, 131889);
                C47951Mr2 c47951Mr2 = (C47951Mr2) AbstractC272018e.A07(context11, 132124);
                C49690Ntz c49690Ntz = (C49690Ntz) C28231Dh.A01(context11, 132143);
                nu0.A04 = c5lbA0d;
                nu0.A01 = lxB;
                nu0.A03 = c47951Mr2;
                nu0.A00 = c49690Ntz;
                c46839MSe = nu0;
                break;
            case 1071:
                ?? c49690Ntz2 = new C49690Ntz();
                c49690Ntz2.A00 = AnonymousClass001.A0t();
                c46839MSe = c49690Ntz2;
                break;
            case 1072:
                ?? c48349Mzm = new C48349Mzm();
                c48349Mzm.A00 = ECH.A03();
                c46839MSe = c48349Mzm;
                break;
            case 1073:
                ?? mpd = new MPD();
                mpd.A00 = AbstractC44814L6t.A0U();
                c46839MSe = mpd;
                break;
            case 1074:
                ?? nd0 = new ND0();
                Context contextA035 = ECH.A03();
                C06I c06iA0p2 = AbstractC44812L6r.A0p();
                nd0.A00 = contextA035;
                nd0.A01 = c06iA0p2;
                c46839MSe = nd0;
                break;
            case 1075:
                return AbstractC272018e.A06(132144);
            case 1076:
                ?? ljg = new LJG(ECH.A03(), 0);
                ljg.A00 = c45u.BBz();
                ljg.A01 = (C48043Msd) AbstractC272018e.A06(132149);
                c46839MSe = ljg;
                break;
            case 1077:
                ?? c48043Msd = new C48043Msd();
                C183928l4 c183928l4 = (C183928l4) C272118f.A01(66545);
                C48349Mzm c48349Mzm2 = (C48349Mzm) AbstractC272018e.A06(132144);
                c48043Msd.A01 = c183928l4;
                c48043Msd.A00 = c48349Mzm2;
                c46839MSe = c48043Msd;
                break;
            case 1078:
                return new C48273MyQ();
            case 1079:
                return new N6G();
            case 1080:
                ?? nuB = new NuB();
                nuB.A00 = AbstractC44814L6t.A0U();
                c46839MSe = nuB;
                break;
            case 1081:
                ?? nuD = new NuD();
                nuD.A00 = AbstractC44814L6t.A0U();
                c46839MSe = nuD;
                break;
            case 1082:
                ?? nuH = new NuH();
                nuH.A00 = AbstractC44814L6t.A0U();
                c46839MSe = nuH;
                break;
            case 1083:
                ?? c48689NKq = new C48689NKq();
                c48689NKq.A03 = (C183928l4) C272118f.A01(66545);
                c48689NKq.A00 = ECF.A0A(null);
                c48689NKq.A01 = ECF.A0W(null, 132039);
                c48689NKq.A02 = c45u.BBz();
                c46839MSe = c48689NKq;
                break;
            case 1084:
                ?? nxU2 = new NxU();
                nxU2.A02 = AbstractC36440HSv.A0J();
                Context contextA0A = ECF.A0A(null);
                nxU2.A01 = contextA0A;
                nxU2.A00 = (ClipboardManager) C28231Dh.A01(contextA0A, 132499);
                nxU2.A03 = ECF.A0W(null, 66203);
                nxU2.A04 = c45u.BBz();
                c46839MSe = nxU2;
                break;
            case 1085:
                return new LJI(ECH.A03(), 0);
            case 1086:
                ?? mpi = new MPI();
                Set<AbstractC46871MTv> setA0B = AbstractC272018e.A0B((Context) obj, 355);
                ImmutableMap.Builder builderA0O2 = C18O.A0O();
                for (AbstractC46871MTv abstractC46871MTv : setA0B) {
                    builderA0O2.put(abstractC46871MTv.A03, abstractC46871MTv);
                }
                mpi.A00 = builderA0O2.build();
                c46839MSe = mpi;
                break;
            case 1087:
                MG5 mg5 = MG5.P2P;
                C27801Bb c27801BbA0Y3 = AbstractC44812L6r.A0Y(132093);
                C271918d c271918dA0W22 = ECF.A0W(null, 132101);
                C271918d c271918dA0W23 = ECF.A0W(null, 115304);
                ?? lyP = new LyP();
                lyP.A03 = mg5;
                lyP.A01 = c27801BbA0Y3;
                lyP.A02 = c271918dA0W22;
                lyP.A00 = c271918dA0W23;
                c46839MSe = lyP;
                break;
            case 1088:
                MG5 mg52 = MG5.SIMPLE;
                C271918d c271918dA0W24 = ECF.A0W(null, 132123);
                C271918d c271918dA0W25 = ECF.A0W(null, 132156);
                C271918d c271918dA0W26 = ECF.A0W(null, 115305);
                ?? lyQ = new LyQ();
                lyQ.A03 = mg52;
                lyQ.A01 = c271918dA0W24;
                lyQ.A02 = c271918dA0W25;
                lyQ.A00 = c271918dA0W26;
                c46839MSe = lyQ;
                break;
            case 1089:
                return C28231Dh.A01((Context) obj, 132158);
            case 1090:
                ?? nu9 = new Nu9();
                nu9.A00 = AbstractC44814L6t.A0U();
                c46839MSe = nu9;
                break;
            case 1091:
                return new C49206Njk();
            case 1092:
                ?? ljm = new LJM();
                ljm.A01 = ImmutableList.m410of();
                ljm.A00 = (C49722Nvg) AbstractC272018e.A06(132188);
                c46839MSe = ljm;
                break;
            case 1093:
                return new C46365Lxw();
            case 1094:
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                ?? n0x2 = new N0x();
                n0x2.A00 = fbUserSession4;
                M1Z m1zA0Z = AbstractC44814L6t.A0Z(fbUserSession4);
                LZQ lzq2 = (LZQ) C1C7.A04(fbUserSession4, 100648);
                C48381N1j c48381N1j = (C48381N1j) AbstractC272018e.A05(132181);
                C48380N1i c48380N1i = (C48380N1i) AbstractC272018e.A05(132182);
                C47953Mr4 c47953Mr4 = (C47953Mr4) AbstractC272018e.A05(132192);
                C47952Mr3 c47952Mr3 = (C47952Mr3) AbstractC272018e.A05(132193);
                C0NH c0nhA0D5 = C18O.A0D();
                n0x2.A03 = m1zA0Z;
                n0x2.A02 = lzq2;
                n0x2.A08 = (MPF) AbstractC44811L6q.A0S(132183);
                n0x2.A07 = c48381N1j;
                n0x2.A05 = c48380N1i;
                n0x2.A06 = c47953Mr4;
                n0x2.A04 = c47952Mr3;
                n0x2.A01 = c0nhA0D5;
                c46839MSe = n0x2;
                break;
            case 1095:
                FbUserSession fbUserSession5 = (FbUserSession) obj;
                ?? c46356Lxm = new C46356Lxm();
                c46356Lxm.A01 = fbUserSession5;
                N0x n0x3 = (N0x) C1C7.A04(fbUserSession5, 132166);
                N1Z n1zA0c4 = AbstractC44814L6t.A0c();
                AA6 aa6 = (AA6) C272118f.A01(69559);
                C35291fi c35291fiA0C2 = AbstractC44814L6t.A0C();
                C49191Niy c49191Niy2 = (C49191Niy) C1C7.A04(fbUserSession5, 132077);
                C48316MzA c48316MzA2 = (C48316MzA) C1C7.A04(fbUserSession5, 132082);
                c46356Lxm.A03 = n0x3;
                c46356Lxm.A02 = c48316MzA2;
                c46356Lxm.A06 = n1zA0c4;
                c46356Lxm.A07 = (MPF) AbstractC44811L6q.A0S(132183);
                c46356Lxm.A05 = c49191Niy2;
                c46356Lxm.A04 = aa6;
                c46356Lxm.A00 = c35291fiA0C2;
                c46839MSe = c46356Lxm;
                break;
            case 1096:
                FbUserSession fbUserSession6 = (FbUserSession) obj;
                ?? myd = new MYD();
                myd.A00 = fbUserSession6;
                LZQ lzq3 = (LZQ) C1C7.A04(fbUserSession6, 100648);
                AA6 aa62 = (AA6) C272118f.A01(69559);
                M1Z m1zA0Z2 = AbstractC44814L6t.A0Z(fbUserSession6);
                C48381N1j c48381N1j2 = (C48381N1j) AbstractC272018e.A05(132181);
                C48380N1i c48380N1i2 = (C48380N1i) AbstractC272018e.A05(132182);
                C47953Mr4 c47953Mr42 = (C47953Mr4) AbstractC272018e.A05(132192);
                C47952Mr3 c47952Mr32 = (C47952Mr3) AbstractC272018e.A05(132193);
                C0NH c0nhA0D6 = C18O.A0D();
                myd.A02 = lzq3;
                myd.A04 = aa62;
                myd.A03 = m1zA0Z2;
                myd.A08 = c48381N1j2;
                myd.A06 = c48380N1i2;
                myd.A07 = c47953Mr42;
                myd.A05 = c47952Mr32;
                myd.A01 = c0nhA0D6;
                c46839MSe = myd;
                break;
            case 1097:
                FbUserSession fbUserSession7 = (FbUserSession) obj;
                ?? myi = new MYI();
                myi.A00 = fbUserSession7;
                LZQ lzq4 = (LZQ) C1C7.A04(fbUserSession7, 100648);
                M1Z m1zA0Z3 = AbstractC44814L6t.A0Z(fbUserSession7);
                C48381N1j c48381N1j3 = (C48381N1j) AbstractC272018e.A05(132181);
                C48380N1i c48380N1i3 = (C48380N1i) AbstractC272018e.A05(132182);
                C0NH c0nhA0D7 = C18O.A0D();
                AA6 aa63 = (AA6) C272118f.A01(69559);
                MYD myd2 = (MYD) C1C7.A04(fbUserSession7, 132168);
                myi.A02 = lzq4;
                myi.A03 = m1zA0Z3;
                myi.A07 = c48381N1j3;
                myi.A06 = c48380N1i3;
                myi.A01 = c0nhA0D7;
                myi.A05 = aa63;
                myi.A08 = (C48401N2t) AbstractC44811L6q.A0S(132177);
                myi.A09 = ((FbUserSessionImpl) fbUserSession7).A02;
                myi.A04 = myd2;
                c46839MSe = myi;
                break;
            case 1098:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                ?? c46357Lxn = new C46357Lxn();
                C0NH c0nhA0D8 = C18O.A0D();
                C45248Lae c45248Lae2 = (C45248Lae) C272118f.A01(131884);
                N1Z n1zA0c5 = AbstractC44814L6t.A0c();
                C5RA c5raA0S3 = AbstractC44812L6r.A0S();
                C35291fi c35291fiA0C3 = AbstractC44814L6t.A0C();
                AA6 aa64 = (AA6) C272118f.A01(69559);
                N2R n2r2 = (N2R) C1C7.A04(anonymousClass473, 132171);
                NG1 ng12 = (NG1) C1C7.A04(anonymousClass473, 101201);
                c46357Lxn.A01 = c0nhA0D8;
                c46357Lxn.A07 = c45248Lae2;
                c46357Lxn.A06 = n1zA0c5;
                c46357Lxn.A02 = c5raA0S3;
                c46357Lxn.A03 = ng12;
                c46357Lxn.A00 = c35291fiA0C3;
                c46357Lxn.A08 = (C48401N2t) AbstractC44811L6q.A0S(132177);
                c46357Lxn.A05 = aa64;
                c46357Lxn.A04 = n2r2;
                c46839MSe = c46357Lxn;
                break;
            case 1099:
                FbUserSession fbUserSession8 = (FbUserSession) obj;
                ?? n2r3 = new N2R();
                n2r3.A00 = fbUserSession8;
                LZQ lzq5 = (LZQ) C1C7.A04(fbUserSession8, 100648);
                M1Z m1zA0Z4 = AbstractC44814L6t.A0Z(fbUserSession8);
                C48381N1j c48381N1j4 = (C48381N1j) AbstractC272018e.A05(132181);
                C48380N1i c48380N1i4 = (C48380N1i) AbstractC272018e.A05(132182);
                C0NH c0nhA0D9 = C18O.A0D();
                n2r3.A02 = lzq5;
                n2r3.A03 = m1zA0Z4;
                n2r3.A05 = c48381N1j4;
                n2r3.A04 = c48380N1i4;
                n2r3.A01 = c0nhA0D9;
                c46839MSe = n2r3;
                break;
            case 1100:
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) obj;
                ?? c46354Lxk = new C46354Lxk();
                N1Z n1zA0c6 = AbstractC44814L6t.A0c();
                MYD myd3 = (MYD) C1C7.A04(anonymousClass4732, 132168);
                MYI myi2 = (MYI) C1C7.A04(anonymousClass4732, 132169);
                N2R n2r4 = (N2R) C1C7.A04(anonymousClass4732, 132171);
                NG1 ng13 = (NG1) C1C7.A04(anonymousClass4732, 101201);
                c46354Lxk.A04 = n1zA0c6;
                c46354Lxk.A05 = (C48401N2t) AbstractC44811L6q.A0S(132177);
                c46354Lxk.A02 = myd3;
                c46354Lxk.A01 = myi2;
                c46354Lxk.A03 = n2r4;
                c46354Lxk.A00 = ng13;
                c46839MSe = c46354Lxk;
                break;
            case 1101:
                AnonymousClass473 anonymousClass4733 = (AnonymousClass473) obj;
                ?? c46355Lxl = new C46355Lxl();
                N1Z n1zA0c7 = AbstractC44814L6t.A0c();
                MYD myd4 = (MYD) C1C7.A04(anonymousClass4733, 132168);
                N0x n0x4 = (N0x) C1C7.A04(anonymousClass4733, 132166);
                C35291fi c35291fiA0C4 = AbstractC44814L6t.A0C();
                C49191Niy c49191Niy3 = (C49191Niy) C1C7.A04(anonymousClass4733, 132077);
                C48316MzA c48316MzA3 = (C48316MzA) C1C7.A04(anonymousClass4733, 132082);
                c46355Lxl.A05 = n1zA0c7;
                c46355Lxl.A01 = c48316MzA3;
                c46355Lxl.A04 = c49191Niy3;
                c46355Lxl.A06 = (MPF) AbstractC44811L6q.A0S(132183);
                c46355Lxl.A02 = myd4;
                c46355Lxl.A03 = n0x4;
                c46355Lxl.A00 = c35291fiA0C4;
                c46839MSe = c46355Lxl;
                break;
            case 1102:
                return new NMf();
            case 1103:
                return new C48271MyO();
            case 1104:
                AnonymousClass473 anonymousClass4734 = (AnonymousClass473) obj;
                ?? n28 = new N28();
                M1Z m1zA0Z5 = AbstractC44814L6t.A0Z(anonymousClass4734);
                C0NH c0nhA0D10 = C18O.A0D();
                MYZ myz = (MYZ) C1C7.A04(anonymousClass4734, 132178);
                n28.A01 = m1zA0Z5;
                n28.A00 = c0nhA0D10;
                n28.A02 = myz;
                c46839MSe = n28;
                break;
            case 1105:
                C44818L6z c44818L6z3 = new C44818L6z((Context) obj, 30);
                ?? c48401N2t = new C48401N2t();
                c48401N2t.A00 = new LAc(c48401N2t, 5);
                c48401N2t.A01 = c44818L6z3;
                c46839MSe = c48401N2t;
                break;
            case 1106:
                ?? myz2 = new MYZ();
                myz2.A00 = AbstractC44814L6t.A0Z((AnonymousClass473) obj);
                c46839MSe = myz2;
                break;
            case 1107:
                ?? c46933MWx = new C46933MWx();
                M1Z m1zA0Z6 = AbstractC44814L6t.A0Z((AnonymousClass473) obj);
                C0NH c0nhA0D11 = C18O.A0D();
                c46933MWx.A01 = m1zA0Z6;
                c46933MWx.A00 = c0nhA0D11;
                c46839MSe = c46933MWx;
                break;
            case 1108:
                return new C48350Mzn();
            case 1109:
                return new C48381N1j();
            case 1110:
                return new C48380N1i();
            case 1111:
                C44818L6z c44818L6z4 = new C44818L6z((Context) obj, 31);
                ?? mpf = new MPF();
                mpf.A00 = c44818L6z4;
                c46839MSe = mpf;
                break;
            case 1112:
                LayoutInflater layoutInflater = (LayoutInflater) C28231Dh.A01(ECH.A03(), 131212);
                C46868MTs c46868MTs = (C46868MTs) AbstractC272018e.A06(131452);
                ?? c49719Nvd = new C49719Nvd();
                c49719Nvd.A00 = layoutInflater;
                c49719Nvd.A02 = c46868MTs;
                c49719Nvd.A01 = c45u.BBz();
                c46839MSe = c49719Nvd;
                break;
            case 1113:
                LayoutInflater layoutInflater2 = (LayoutInflater) C28231Dh.A01(ECH.A03(), 131212);
                C46869MTt c46869MTt = (C46869MTt) AbstractC272018e.A06(132189);
                ?? c49721Nvf = new C49721Nvf();
                c49721Nvf.A00 = layoutInflater2;
                c49721Nvf.A02 = c46869MTt;
                c49721Nvf.A01 = c45u.BBz();
                c46839MSe = c49721Nvf;
                break;
            case 1114:
                LayoutInflater layoutInflater3 = (LayoutInflater) C28231Dh.A01(ECH.A03(), 131212);
                C48109Mtt c48109Mtt = (C48109Mtt) AbstractC272018e.A06(132187);
                ?? c49720Nve = new C49720Nve();
                c49720Nve.A00 = layoutInflater3;
                c49720Nve.A02 = c48109Mtt;
                c49720Nve.A01 = c45u.BBz();
                c46839MSe = c49720Nve;
                break;
            case 1115:
                Context contextA002 = FbInjector.A00();
                C2VJ c2vj = (C2VJ) C28231Dh.A01((Context) AbstractC272018e.A06(66026), 68519);
                C27801Bb c27801BbA0U2 = ECF.A0U((Context) AbstractC272018e.A06(66026), 132183);
                ?? c48109Mtt2 = new C48109Mtt();
                c48109Mtt2.A00 = contextA002.getResources();
                c48109Mtt2.A03 = c2vj;
                c48109Mtt2.A02 = (MPF) c27801BbA0U2.get();
                c48109Mtt2.A01 = c45u.BBz();
                c46839MSe = c48109Mtt2;
                break;
            case 1116:
                C49720Nve c49720Nve2 = (C49720Nve) AbstractC272018e.A06(132186);
                C49721Nvf c49721Nvf2 = (C49721Nvf) AbstractC272018e.A06(132185);
                C49719Nvd c49719Nvd2 = (C49719Nvd) AbstractC272018e.A06(132184);
                ?? c49722Nvg = new C49722Nvg();
                c49722Nvg.A02 = c49720Nve2;
                c49722Nvg.A03 = c49721Nvf2;
                c49722Nvg.A00 = c49719Nvd2;
                c46839MSe = c49722Nvg;
                break;
            case 1117:
                L70 l70 = new L70(12);
                Context contextA003 = FbInjector.A00();
                C0NH c0nhA0D12 = C18O.A0D();
                ?? c46869MTt2 = new C46869MTt();
                c46869MTt2.A03 = l70;
                c46869MTt2.A00 = contextA003.getResources();
                c46869MTt2.A01 = c0nhA0D12;
                c46869MTt2.A02 = c45u.BBz();
                c46839MSe = c46869MTt2;
                break;
            case 1118:
                AnonymousClass473 anonymousClass4735 = (AnonymousClass473) obj;
                ?? mSi = new MSi();
                M1Z m1zA0Z7 = AbstractC44814L6t.A0Z(anonymousClass4735);
                C46933MWx c46933MWx2 = (C46933MWx) C1C7.A04(anonymousClass4735, 132179);
                C0NH c0nhA0D13 = C18O.A0D();
                mSi.A01 = m1zA0Z7;
                mSi.A00 = c0nhA0D13;
                mSi.A02 = c46933MWx2;
                c46839MSe = mSi;
                break;
            case 1119:
                ?? mr8 = new MR8();
                C0NH c0nhA0D14 = C18O.A0D();
                M1Z m1zA0Z8 = AbstractC44814L6t.A0Z((AnonymousClass473) obj);
                mr8.A00 = c0nhA0D14;
                mr8.A01 = m1zA0Z8;
                c46839MSe = mr8;
                break;
            case 1120:
                return new C47953Mr4();
            default:
                return A0A(obj, c45u, i2, i);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46839MSe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:399:0x087c  */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.MWp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [X.MXi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11, types: [X.MXB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12, types: [X.MSC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13, types: [X.Nlw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14, types: [X.Nm5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15, types: [X.3MX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16, types: [X.NlG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v17, types: [X.Nlu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18, types: [X.N0r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v19, types: [X.NoL, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.MVW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v20, types: [X.NoO, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v21, types: [X.MWF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v22, types: [X.3Ck, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v23, types: [X.NmB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v24, types: [X.MUH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v25, types: [X.MUV, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v26, types: [X.Nm7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v27, types: [com.facebook.interstitial.configuration.InterstitialConfigurationComponent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v271 */
    /* JADX WARN: Type inference failed for: r7v272 */
    /* JADX WARN: Type inference failed for: r7v273 */
    /* JADX WARN: Type inference failed for: r7v28, types: [X.MZ4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v29, types: [X.NDa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.NFL, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v30, types: [X.3Pv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v31, types: [X.FfS, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v32, types: [X.MPO, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v33, types: [X.357, X.5mF] */
    /* JADX WARN: Type inference failed for: r7v35, types: [X.MUz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v36, types: [X.NoA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v37, types: [X.NoB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v38, types: [X.4UW] */
    /* JADX WARN: Type inference failed for: r7v39, types: [X.NDl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v41, types: [android.preference.Preference] */
    /* JADX WARN: Type inference failed for: r7v43, types: [X.MvB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v44, types: [X.MOm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v45, types: [X.MQg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v46, types: [X.MQo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v48, types: [X.MXo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.MXJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [X.L7A, X.LWu] */
    /* JADX WARN: Type inference failed for: r7v8, types: [X.MSt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v9, types: [X.MRE, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(int i, int i2, C45U c45u, Object obj) {
        int i3;
        ?? r7;
        NhO nhO;
        switch (i) {
            case 449:
                return new C49148NhY();
            case 450:
                return new C49142NhS();
            case 451:
                return new C45241LaV();
            case 452:
                return new C45242LaW();
            case 453:
                return new C45243LaX();
            case 454:
                return new LaY();
            case 455:
                return new LaZ();
            case 456:
                return new C45245Lab();
            case 457:
                NhO nhO2 = new NhO();
                nhO2.A00 = ECH.A03();
                nhO2.A01 = (C47671MmH) C272118f.A01(131530);
                nhO2.A02 = AbstractC93744aC.A0G();
                nhO2.A03 = c45u.BBz();
                nhO = nhO2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 458:
                return new C47671MmH();
            case 459:
                ?? c46926MWp = new C46926MWp();
                c46926MWp.A00 = (HTL) AbstractC272018e.A06(405);
                c46926MWp.A01 = c45u.BBz();
                nhO = c46926MWp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 460:
                C46755MOj c46755MOj = new C46755MOj();
                c46755MOj.A00 = c45u.BBz();
                return c46755MOj;
            case 461:
                return new C47859MpU();
            case 462:
                return new C45244Laa();
            case 463:
                return new C49150Nha();
            case 464:
                return C272118f.A01(131537);
            case 465:
                return new C47082Mc0();
            case 466:
                return new C48268MyL();
            case 467:
                ?? mvw = new MVW();
                mvw.A06 = AbstractC272018e.A0C(null, 310);
                mvw.A03 = AbstractC93744aC.A0G();
                mvw.A00 = (C46926MWp) AbstractC272018e.A09(null, 131531);
                mvw.A05 = (C47262MfB) AbstractC272018e.A09(null, 131540);
                mvw.A02 = (HTL) AbstractC272018e.A09(null, 405);
                mvw.A04 = c45u.BBz();
                nhO = mvw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 468:
                return new C47262MfB();
            case 469:
                return new C48242Mxj();
            case 470:
                return new Nj4();
            case 471:
                return new N20();
            case 472:
                ?? nfl = new NFL();
                C271918d c271918dA0W = ECF.A0W(null, 131543);
                nfl.A03 = c271918dA0W;
                C271918d c271918dA0W2 = ECF.A0W(null, 131542);
                nfl.A02 = c271918dA0W2;
                C271918d c271918dA0W3 = ECF.A0W(null, 131541);
                nfl.A00 = (C02P) AbstractC93734aB.A11();
                nfl.A01 = ECF.A0W(null, 131826);
                C273418w c273418wA0M = ECG.A0M();
                nfl.A04 = c273418wA0M;
                nfl.A05 = c45u.BBz();
                boolean zA00 = ((C48242Mxj) c271918dA0W3.get()).A00();
                N20 n20 = (N20) c271918dA0W.get();
                Nj4 nj4 = (Nj4) c271918dA0W2.get();
                Integer num = nfl.A00 == C02P.A0Q ? C0RG.A0j : C0RG.A01;
                boolean zA1X = C18N.A1X(AbstractC44812L6r.A0e(c273418wA0M), 2324153494178912225L);
                if (!zA00) {
                    NOB.A04 = 1;
                }
                nfl.A06 = NOB.A01(nj4, n20, num, zA1X);
                nhO = nfl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 473:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                ?? nudityModelDownloadManager = new NudityModelDownloadManager();
                nudityModelDownloadManager.A00 = fbUserSessionA0A;
                nudityModelDownloadManager.A06 = AnonymousClass016.A00(C0RG.A0C, OOA.A00);
                nudityModelDownloadManager.A03 = C273518x.A00(131927);
                nudityModelDownloadManager.A02 = C273518x.A00(131872);
                nudityModelDownloadManager.A05 = AbstractC93744aC.A10();
                nudityModelDownloadManager.A01 = C18N.A0L();
                nudityModelDownloadManager.A04 = ((C29071Hm) C1C7.A05(fbUserSessionA0A, 131496)).A00("odnc_model_path");
                nhO = nudityModelDownloadManager;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 474:
                Context contextA00 = FbInjector.A00();
                AbstractC93764aE.A0i();
                DU3 du3 = new DU3(C272118f.A01(65727), 0);
                C60342oW c60342oW = new C60342oW();
                c60342oW.A00 = du3;
                ContentResolver contentResolver = contextA00.getContentResolver();
                C60002nv c60002nv = (C60002nv) AbstractC272018e.A06(82006);
                Integer numValueOf = Integer.valueOf(C18N.A08(AbstractC44812L6r.A0e(ECG.A0M()), 18588798845721241L));
                MP9 mp9 = new MP9();
                mp9.A00 = numValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C48144Mud(contentResolver, contextA00, mp9, c60342oW, c60002nv);
            case 475:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                ?? mxj = new MXJ();
                mxj.A00 = fbUserSessionA0A2;
                mxj.A02 = C273318u.A00(66216);
                mxj.A01 = ECF.A0a();
                nhO = mxj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 476:
                return new NEn();
            case 477:
                FbUserSession fbUserSession = (FbUserSession) obj;
                ?? c45198LWu = new C45198LWu(C271818c.A00(9), AbstractC93734aB.A0L(fbUserSession, 98630));
                c45198LWu.A00 = fbUserSession;
                nhO = c45198LWu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 478:
                return new C47966MrH();
            case 479:
                return new MessengerPrivacyFlowIntentHandler();
            case 480:
                return new C46391LzJ();
            case 481:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                ?? c46849MSt = new C46849MSt();
                c46849MSt.A01 = AbstractC93744aC.A0H();
                c46849MSt.A02 = ((FbUserSessionImpl) fbUserSession2).A02;
                c46849MSt.A00 = AbstractC93734aB.A0L(fbUserSession2, 131554);
                nhO = c46849MSt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 482:
                ?? mre = new MRE();
                mre.A00 = AbstractC93744aC.A0F();
                mre.A01 = ((FbUserSessionImpl) ((FbUserSession) obj)).A02;
                nhO = mre;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 483:
                ?? mXi = new MXi();
                mXi.A00 = C271818c.A00(16424);
                mXi.A02 = C271818c.A00(16479);
                mXi.A03 = C271818c.A00(16900);
                mXi.A01 = C271818c.A00(66262);
                mXi.A04 = c45u.BBz();
                nhO = mXi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 484:
                return new LBl((Context) obj);
            case 485:
                return new C44914LBx((Context) obj);
            case 486:
                return new NF8();
            case 487:
                ?? mxb = new MXB();
                mxb.A00 = c45u.BBz();
                mxb.A02 = (InterfaceC12750aj) C272118f.A01(131299);
                mxb.A01 = new C44858L8u(AbstractC272018e.A06(65552), mxb, 3);
                nhO = mxb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 488:
                return new C45202LWy();
            case 489:
                return new C45201LWx();
            case 490:
                ?? msc = new MSC();
                msc.A01 = ECF.A0W(null, 99534);
                msc.A00 = ECF.A0W(null, 99533);
                msc.A02 = c45u.BBz();
                nhO = msc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 491:
                return NjO.A0Q();
            case 492:
                Context context = (Context) obj;
                ?? c49317Nlw = new C49317Nlw();
                c49317Nlw.A01 = (NjO) C272118f.A01(131563);
                c49317Nlw.A02 = (NjF) C272118f.A01(131577);
                c49317Nlw.A03 = C271818c.A00(131476);
                c49317Nlw.A05 = (C39511nr) C272118f.A01(67322);
                c49317Nlw.A00 = context;
                c49317Nlw.A04 = AbstractC22352AkD.A0J(context, 131473);
                nhO = c49317Nlw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 493:
                Context context2 = (Context) obj;
                ?? c49323Nm5 = new C49323Nm5();
                c49323Nm5.A00 = context2;
                C37981kX c37981kX = (C37981kX) C272118f.A01(16683);
                C44858L8u c44858L8u = new C44858L8u(context2, c49323Nm5, 2);
                C1UK c1ukA0W = AbstractC44812L6r.A0W();
                C271918d c271918dA0J = AbstractC22352AkD.A0J(context2, 131798);
                C271918d c271918dA00 = C271918d.A00(131800);
                C271918d c271918dA002 = C271918d.A00(131471);
                c49323Nm5.A06 = (C59362mL) C272118f.A01(67732);
                c49323Nm5.A01 = c37981kX;
                c49323Nm5.A07 = c44858L8u;
                c49323Nm5.A02 = c1ukA0W;
                c49323Nm5.A04 = c271918dA0J;
                c49323Nm5.A05 = c271918dA00;
                c49323Nm5.A03 = c271918dA002;
                nhO = c49323Nm5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 494:
                return new C49325Nm9();
            case 495:
                return new C49328NmC();
            case 496:
                L70 l70 = new L70(6);
                L70 l702 = new L70(7);
                L70 l703 = new L70(8);
                L70 l704 = new L70(9);
                L70 l705 = new L70(10);
                L70 l706 = new L70(11);
                ?? c3mx = new C3MX();
                c3mx.A03 = l70;
                c3mx.A05 = l702;
                c3mx.A01 = l703;
                c3mx.A02 = l704;
                c3mx.A04 = l705;
                c3mx.A00 = l706;
                nhO = c3mx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 497:
                return new C27631Aj();
            case 498:
                C49Q c49q = (C49Q) C272118f.A01(131086);
                C272118f.A01(131092);
                return A01(c49q);
            case 499:
                return A01((C49Q) C272118f.A01(131088));
            case 500:
                ?? c49280NlG = new C49280NlG();
                c49280NlG.A05 = (C49Q) C272118f.A01(131086);
                c49280NlG.A06 = (C49Q) C272118f.A01(131088);
                c49280NlG.A04 = (C3MX) AbstractC272018e.A09(null, 131568);
                c49280NlG.A02 = ECF.A0W(null, 99371);
                c49280NlG.A00 = C271818c.A00(131764);
                c49280NlG.A01 = C271818c.A00(131765);
                c49280NlG.A03 = c45u.BBz();
                nhO = c49280NlG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 501:
                return new C49450NoW();
            case 502:
                return new C49319Nly();
            case 503:
                return new Nm8();
            case 504:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                ?? c49315Nlu = new C49315Nlu();
                c49315Nlu.A00 = (C49443NoM) AbstractC272018e.A07(contextA0C, 131807);
                c49315Nlu.A01 = (C49510Npj) AbstractC272018e.A05(69581);
                nhO = c49315Nlu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 505:
                return new NjF();
            case 506:
                ?? c48374N0r = new C48374N0r();
                c48374N0r.A06 = C28961Hb.A00(AbstractC272018e.A0C(null, 303), C272118f.A02(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH));
                c48374N0r.A00 = C271818c.A00(32921);
                c48374N0r.A04 = AbstractC36436HSr.A0X();
                c48374N0r.A01 = AbstractC93744aC.A0G();
                c48374N0r.A03 = C271818c.A00(131478);
                c48374N0r.A02 = ECF.A0W(null, 114905);
                c48374N0r.A07 = (ExecutorService) C272118f.A01(16423);
                new C271918d((InterfaceC76673fl) null, 16441);
                c48374N0r.A05 = c45u.BBz();
                nhO = c48374N0r;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 507:
                return new C47957Mr8();
            case 508:
                return new C47958Mr9();
            case 509:
                return new C45143LQj();
            case 510:
                return new C47248Mev();
            case 511:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                ?? c49442NoL = new C49442NoL();
                c49442NoL.A02 = c1AeA0D;
                Context contextA002 = AbstractC272018e.A00();
                C24750yX.A0C(contextA002);
                c49442NoL.A00 = contextA002;
                c49442NoL.A03 = AbstractC22354AkF.A0M();
                c49442NoL.A01 = (N06) AbstractC93744aC.A0f(c1AeA0D, 131617);
                nhO = c49442NoL;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 512:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                ?? c49445NoO = new C49445NoO();
                c49445NoO.A04 = c1AeA0D2;
                Context contextA003 = AbstractC272018e.A00();
                C24750yX.A0C(contextA003);
                c49445NoO.A00 = contextA003;
                c49445NoO.A01 = (N06) AbstractC93744aC.A0f(c1AeA0D2, 131617);
                c49445NoO.A02 = (C30841Pv) C272118f.A01(65570);
                c49445NoO.A05 = AbstractC22354AkF.A0M();
                c49445NoO.A03 = (C44965LEo) AbstractC272018e.A07(contextA003, 66710);
                nhO = c49445NoO;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 513:
                return new C48014Ms6();
            case 514:
                return new NF6();
            case 515:
                return new LX2();
            case 516:
                return new C48064Msy();
            case 517:
                ?? mwf = new MWF();
                mwf.A0B = ECF.A0W(null, 49347);
                mwf.A0P = ECF.A0W(null, 49330);
                mwf.A0O = ECF.A0W(null, 49331);
                mwf.A0G = ECF.A0W(null, 49332);
                mwf.A0H = ECF.A0W(null, 49333);
                mwf.A0U = ECF.A0W(null, 49333);
                mwf.A0L = ECF.A0W(null, 49334);
                mwf.A07 = ECF.A0W(null, 49335);
                mwf.A06 = ECF.A0W(null, 49336);
                mwf.A05 = ECF.A0W(null, 49337);
                mwf.A0C = ECF.A0W(null, 49350);
                mwf.A0A = ECF.A0W(null, 49338);
                mwf.A0D = ECF.A0W(null, 49351);
                mwf.A0E = ECF.A0W(null, 49352);
                mwf.A0R = ECF.A0W(null, 49354);
                mwf.A0Q = ECF.A0W(null, 49339);
                mwf.A09 = ECF.A0W(null, 49340);
                mwf.A0T = ECF.A0W(null, 49341);
                mwf.A0M = ECF.A0W(null, 49342);
                mwf.A08 = ECF.A0W(null, 49349);
                mwf.A04 = ECF.A0W(null, 49348);
                mwf.A0I = ECF.A0W(null, 49343);
                mwf.A0K = ECF.A0W(null, 49344);
                mwf.A0J = ECF.A0W(null, 49345);
                mwf.A0N = ECF.A0W(null, 49346);
                mwf.A0F = ECF.A0W(null, 49353);
                mwf.A0S = ECF.A0W(null, 49355);
                mwf.A03 = ECF.A0W(null, 65696);
                mwf.A0V = c45u.BBz();
                nhO = mwf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 518:
                Boolean bool = (Boolean) AbstractC272018e.A06(16395);
                AbstractC272018e.A09(null, 66194);
                MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder = new MobileConfigManagerParamsHolder();
                if (bool.booleanValue()) {
                    mobileConfigManagerParamsHolder.setQueryHashOptimization(false);
                }
                C272118f.A01(68926);
                mobileConfigManagerParamsHolder.setFamilyDeviceId(AbstractC97224gs.A00());
                mobileConfigManagerParamsHolder.setUniverseType(0);
                mobileConfigManagerParamsHolder.setEnableBlnSchema(true);
                return mobileConfigManagerParamsHolder;
            case 519:
                return AnonymousClass001.A0K();
            case 520:
                Boolean bool2 = (Boolean) AbstractC272018e.A06(16395);
                MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder2 = new MobileConfigManagerParamsHolder();
                AbstractC272018e.A09(null, 111);
                if (!bool2.booleanValue()) {
                    return mobileConfigManagerParamsHolder2;
                }
                mobileConfigManagerParamsHolder2.setQueryHashOptimization(false);
                return mobileConfigManagerParamsHolder2;
            case 521:
                return new InterfaceC93454Zf() { // from class: X.4yw
                    public static final String __redex_internal_original_name = "MobileConfigPageIdConditionalWorkerInfo";
                    public final InterfaceC12750aj A00 = new InterfaceC12750aj() { // from class: X.7et
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return AbstractC272018e.A05(131595);
                        }
                    };

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession3) {
                        return 14400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return new C53582a8(357833938572702L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession3) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.FOREGROUND_OR_BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED);
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession3) {
                        return true;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 522:
                return new Object() { // from class: X.5Nl
                };
            case 523:
                return new InterfaceC162087iA() { // from class: X.51M
                    public final C0M4 A00 = new C271818c(131092);

                    @Override // p000X.InterfaceC162087iA
                    public boolean CtB(C51K c51k) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        ReqContext reqContextA04 = C03H.A04("MobileConfigPageIdConditionalWorker", 0);
                        try {
                            this.A00.get();
                            boolean zA002 = AbstractC156257Ul.A00(C17700kr.A00);
                            if (reqContextA04 != null) {
                                reqContextA04.close();
                            }
                            return zA002;
                        } catch (Throwable th) {
                            if (reqContextA04 != null) {
                                try {
                                    reqContextA04.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    }
                };
            case 524:
                InterfaceC76703fo interfaceC76703foA00 = AbstractC93734aB.A11() == C02P.A0X ? ((C3Ck) C1C7.A04((AnonymousClass473) obj, 131597)).A00() : new C112215Nm();
                C24750yX.A0G(interfaceC76703foA00, 1);
                return new C4GY(interfaceC76703foA00);
            case 525:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                ?? c3Ck = new C3Ck();
                c3Ck.A01 = C271818c.A00(65919);
                c3Ck.A04 = C1F0.A00(new Object[]{C02P.A0X, C02P.A0Q});
                c3Ck.A00 = C271818c.A00(114759);
                c3Ck.A02 = C271818c.A00(131128);
                c3Ck.A03 = ((FbUserSessionImpl) fbUserSession3).A02;
                c3Ck.A05 = new C44818L6z(fbUserSession3, 24);
                nhO = c3Ck;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 526:
                C273418w c273418wA0M2 = ECG.A0M();
                Boolean bool3 = (Boolean) AbstractC272018e.A05(16395);
                MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder3 = new MobileConfigManagerParamsHolder();
                if (bool3.booleanValue()) {
                    mobileConfigManagerParamsHolder3.setQueryHashOptimization(false);
                }
                C0M4 c0m4 = c273418wA0M2.A00;
                if (c0m4.get() == null) {
                    return mobileConfigManagerParamsHolder3;
                }
                mobileConfigManagerParamsHolder3.setConsistencyLoggingEveryNSec(C18N.A0B((InterfaceC88924Cq) c0m4.get(), 18592926309359813L));
                return mobileConfigManagerParamsHolder3;
            case 527:
                return new C48691NKs();
            case 528:
                return new NmE();
            case 529:
                ?? c49327NmB = new C49327NmB();
                c49327NmB.A00 = (Context) obj;
                C1UK c1ukA0W2 = AbstractC44812L6r.A0W();
                NpU npU = (NpU) AbstractC272018e.A05(131797);
                c49327NmB.A01 = c1ukA0W2;
                c49327NmB.A02 = npU;
                nhO = c49327NmB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 530:
                return new C48256My8();
            case 531:
                return new Lw9();
            case 532:
                return new C50225OHl();
            case 533:
                return new C50223OHj();
            case 534:
                return new C50224OHk();
            case 535:
                return new C48138MuQ();
            case 536:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                ?? muh = new MUH();
                muh.A00 = c1AeA0D3;
                InterfaceC76673fl interfaceC76673fl = c1AeA0D3.A00.A00;
                muh.A04 = C273318u.A03(interfaceC76673fl, 65552);
                muh.A01 = C273318u.A03(interfaceC76673fl, 65932);
                muh.A02 = C273318u.A03(interfaceC76673fl, 67419);
                muh.A03 = C273318u.A03(interfaceC76673fl, 98833);
                nhO = muh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 537:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                ?? muv = new MUV();
                muv.A00 = c1AeA0D4;
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D4.A00.A00;
                muv.A04 = C273318u.A03(interfaceC76673fl2, 65552);
                muv.A01 = C273318u.A03(interfaceC76673fl2, 65932);
                muv.A02 = C273318u.A03(interfaceC76673fl2, 67419);
                muv.A03 = C273318u.A03(interfaceC76673fl2, 98833);
                nhO = muv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 538:
                return new C49332NmH();
            case 539:
                return new C47184Mds();
            case 540:
                return new C44984LFy();
            case 541:
                return new C118965iu();
            case 542:
                return new C47930Mqf();
            case 543:
                return new C118945is();
            case 544:
                return new C47929Mqe();
            case 545:
                return new N06();
            case 546:
                return new C49483Np3();
            case 547:
                return new L9N();
            case 548:
                return new C49481Np1();
            case 549:
                return new LAI() { // from class: X.5fv
                    public static final String __redex_internal_original_name = "GetLoggedInUserGraphQLMethod";
                    public final C02S A00;
                    public final C0M4 A01;
                    public final C0M4 A02;
                    public final C117625fw A03;

                    {
                        this.A01 = AbstractC93744aC.A0H();
                        this.A00 = (C02S) C272118f.A01(131140);
                        this.A03 = (C117625fw) C272118f.A01(83104);
                        this.A02 = C271918d.A00(114905);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static PicSquareUrlWithSize A00(L6A l6a) {
                        if (l6a != 0) {
                            return new PicSquareUrlWithSize(((TreeJNI) l6a).getIntValue(113126854), l6a.getUri());
                        }
                        return null;
                    }

                    public static void A01(HT4 ht4, C1CP c1cp) {
                        c1cp.A0h = new PicSquare(A00((C119085j7) ht4.A0L(-424480887, C119085j7.class, 537206042)), A00((C119085j7) ht4.A0L(-1998221310, C119085j7.class, 537206042)), A00((C119085j7) ht4.A0L(-1815128087, C119085j7.class, 537206042)));
                    }

                    @Override // p000X.LAF
                    public /* bridge */ /* synthetic */ C84783ws A09(Object obj2) {
                        C64352vo c64352vo = new C64352vo(3);
                        c64352vo.A07(ECE.A00(196), Integer.valueOf((AbstractC84813wv.A00() * 40) / 160));
                        c64352vo.A07(ECE.A00(195), Integer.valueOf((AbstractC84813wv.A00() * 94) / 160));
                        c64352vo.A07(ECE.A00(194), Integer.valueOf(Resources.getSystem().getDisplayMetrics().widthPixels));
                        C02P c02p = C02P.A0Q;
                        C02P c02p2 = this.A00.A02;
                        c64352vo.A06("is_for_messenger", Boolean.valueOf(c02p.equals(c02p2)));
                        c64352vo.A06("fetch_story_holdout", Boolean.valueOf(C02P.A0D.equals(c02p2)));
                        return c64352vo;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Removed duplicated region for block: B:131:0x03a3  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x0259  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x026f  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x0284  */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x0299  */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x02ae  */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x02c3  */
                    @Override // p000X.LAI
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ Object A0A(Object obj2, Object obj3) {
                        HT4 ht4;
                        User user;
                        Integer num2;
                        boolean z;
                        boolean z2;
                        boolean z3;
                        boolean z4;
                        boolean z5;
                        ImmutableList immutableListM410of;
                        HT4 ht4A0J;
                        String strA0t;
                        String strA0t2;
                        C7H8 c7h8A0w;
                        C7H8 c7h8A0w2;
                        C7H8 c7h8A0w3;
                        C7H8 c7h8A0w4;
                        C7H8 c7h8A0w5;
                        HT4 ht42;
                        HT4 ht43 = (HT4) obj3;
                        if (ht43 == null || (ht4 = (HT4) ht43.A0O(C58462jc.class, -2014881614)) == null) {
                            ((C65652yB) this.A02.get()).A00();
                            return null;
                        }
                        C1CP c1cp = new C1CP();
                        c1cp.A18 = __redex_internal_original_name;
                        HT4 ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 92645877, 1937328596);
                        Preconditions.checkNotNull(ht4A0J2);
                        c1cp.A0S = C117625fw.A00(C18N.A0K(ht4A0J2, 1254546617, -1003936475), ht4A0J2.A0l());
                        c1cp.A1O = ht4A0J2.A0t(-265713450);
                        int iOrdinal = ((AnonymousClass390) ht4A0J2.A0h(AnonymousClass390.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1249512767)).ordinal();
                        int i4 = 1;
                        if (iOrdinal != 2) {
                            i4 = 2;
                            if (iOrdinal != 3) {
                                i4 = 0;
                            }
                        }
                        c1cp.A02 = i4;
                        c1cp.A04(ht4A0J2.A0m());
                        TreeJNI treeJNIA0L = ht4A0J2.A0L(-1209078547, C58462jc.class, -1821938473);
                        if (treeJNIA0L != null) {
                            int intValue = treeJNIA0L.getIntValue(3704893);
                            int intValue2 = treeJNIA0L.getIntValue(104080000);
                            int intValue3 = treeJNIA0L.getIntValue(99228);
                            c1cp.A06 = intValue;
                            c1cp.A05 = intValue2;
                            c1cp.A04 = intValue3;
                        }
                        HT4 ht4A0J3 = C18N.A0J(ht4A0J2, C58462jc.class, -1147692044, 1004296624);
                        if (ht4A0J3 != null) {
                            c1cp.A13 = ht4A0J3.A0t(3053931);
                            c1cp.A1I = ht4A0J3.A0t(-2053263135);
                            c1cp.A1K = ht4A0J3.A0t(-934795532);
                        }
                        HT4 ht4A0J4 = C18N.A0J(ht4A0J2, C58462jc.class, -1541614698, 749451013);
                        if (ht4A0J4 != null) {
                            c1cp.A17 = ht4A0J4.A0t(435953555);
                        }
                        String strA0n = null;
                        String strA0l = null;
                        C7IW c7iw = (C7IW) ht4.A0K(-460682278, C7IW.class, 1898546557);
                        if (c7iw != null) {
                            if (c7iw.A0w() != null && c7iw.A0w().A0l() != null) {
                                strA0l = c7iw.A0w().A0l();
                            }
                            if (c7iw.A0w() != null && c7iw.A0w().A0L(1090288153, C7H9.class, -516688463) != null && C18N.A0J(c7iw.A0w(), C7H9.class, 1090288153, -516688463).A0n() != null) {
                                strA0n = C18N.A0J(c7iw.A0w(), C7H9.class, 1090288153, -516688463).A0n();
                            }
                        }
                        TreeJNI treeJNIA0L2 = ht4A0J2.A0L(1442975032, C58462jc.class, -112782494);
                        if (treeJNIA0L2 != null) {
                            c1cp.A0f = new WorkUserForeignEntityInfo(treeJNIA0L2.getBooleanValue(-1315512514) ? EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC28091Ch.LIMITED, null);
                        }
                        c1cp.A0g = new WorkUserInfo(strA0n, strA0l, null, false, false);
                        c1cp.A1V = ht4.A0t(-194661601);
                        c1cp.A1Y = AbstractC29301Ir.A04(new C187488rs(1), ht4A0J2.A0Z(-765530433));
                        c1cp.A1Z = AbstractC29301Ir.A02(AbstractC53412Zr.A00(new Predicate() { // from class: X.7ea
                            @Override // com.google.common.base.Predicate
                            public /* bridge */ /* synthetic */ boolean apply(Object obj4) {
                                return obj4 != null;
                            }
                        }, AbstractC29301Ir.A04(new Function() { // from class: X.7eX
                            @Override // com.google.common.base.Function
                            public /* bridge */ /* synthetic */ Object apply(Object obj4) {
                                HT4 ht4A0J5;
                                HT4 ht44 = (HT4) obj4;
                                if (ht44 == null || (ht4A0J5 = C18N.A0J(ht44, C58462jc.class, -612351174, -1550807411)) == null) {
                                    return null;
                                }
                                String strA0t3 = ht4A0J5.A0t(1633468774);
                                String strA0t4 = ht4A0J5.A0t(-1057996867);
                                return new UserPhoneNumber(AbstractC93744aC.A0D(ht44, 1565553213), strA0t3, strA0t4, strA0t4, 0);
                            }
                        }, ht4A0J2.A0c(1445858595, C58462jc.class, -123630339))));
                        A01(ht4A0J2, c1cp);
                        c1cp.A0N = ht4A0J2.getBooleanValue(-644010660) ? TriState.YES : TriState.NO;
                        c1cp.A1e = ht4A0J2.getBooleanValue(-220546204);
                        c1cp.A2H = ht4A0J2.getBooleanValue(707375980);
                        c1cp.A2O = ht4A0J2.getBooleanValue(1396718445);
                        Enum enumA0h = ht4A0J2.A0h(EL6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2123609235);
                        if (enumA0h != null) {
                            c1cp.A0z = enumA0h.toString();
                        }
                        c1cp.A2G = ht4A0J2.getBooleanValue(118870112);
                        c1cp.A0O = AbstractC93744aC.A0D(ht4A0J2, -2143630922);
                        c1cp.A1c = ht4.getBooleanValue(-947610820);
                        c1cp.A1v = ht4A0J2.getBooleanValue(1659787470);
                        c1cp.A2D = ht4A0J2.getBooleanValue(177515070);
                        HT4 ht4A0J5 = C18N.A0J(ht4A0J2, C58462jc.class, 922912892, -1677654998);
                        if (ht4A0J5 == null) {
                            user = null;
                        } else {
                            C1CP c1cp2 = new C1CP();
                            c1cp2.A04(ht4A0J5.A0m());
                            c1cp2.A0v = ht4A0J5.A0l();
                            A01(ht4A0J5, c1cp2);
                            user = new User(c1cp2);
                        }
                        c1cp.A0c = user;
                        String strA0t3 = ht4A0J2.A0t(-875324);
                        c1cp.A0K = strA0t3 != null ? Long.parseLong(strA0t3) : 0L;
                        C58462jc c58462jcA0K = C18N.A0K(ht4, -374028873, -2100359130);
                        if (c58462jcA0K != null && (ht42 = (HT4) c58462jcA0K.A0K(-489420056, C30664EZz.class, -1825626676)) != null && ht42.A0v(GraphQLStringDefUtil.A00(), "GraphQLUnifiedStoriesAudienceMode", -2015581442) != null) {
                            String strA0v = ht42.A0v(GraphQLStringDefUtil.A00(), "GraphQLUnifiedStoriesAudienceMode", -2015581442);
                            switch (strA0v.hashCode()) {
                                case -1924094359:
                                    if (strA0v.equals("PUBLIC")) {
                                        num2 = C0RG.A01;
                                        break;
                                    }
                                    break;
                                case -492629021:
                                    if (strA0v.equals(C18M.A00(726))) {
                                        num2 = C0RG.A0C;
                                        break;
                                    }
                                    break;
                                case 80904969:
                                    if (strA0v.equals("UNSET")) {
                                        num2 = C0RG.A00;
                                        break;
                                    }
                                    break;
                                case 117888373:
                                    if (strA0v.equals("FRIENDS")) {
                                        num2 = C0RG.A0N;
                                        break;
                                    }
                                    break;
                                case 1999208305:
                                    if (strA0v.equals("CUSTOM")) {
                                        num2 = C0RG.A0Y;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            num2 = null;
                        }
                        c1cp.A0r = num2;
                        if (c58462jcA0K == null || (c7h8A0w5 = c58462jcA0K.A0w()) == null) {
                            z = false;
                        } else {
                            z = true;
                            if (!c7h8A0w5.getBooleanValue(-456642002)) {
                            }
                        }
                        c1cp.A2P = z;
                        if (c58462jcA0K == null || (c7h8A0w4 = c58462jcA0K.A0w()) == null) {
                            z2 = false;
                        } else {
                            z2 = true;
                            if (!c7h8A0w4.getBooleanValue(-456642002)) {
                            }
                        }
                        c1cp.A1k = z2;
                        if (c58462jcA0K == null || (c7h8A0w3 = c58462jcA0K.A0w()) == null) {
                            z3 = false;
                        } else {
                            z3 = true;
                            if (!c7h8A0w3.getBooleanValue(-252895190)) {
                            }
                        }
                        c1cp.A1k = z3;
                        if (c58462jcA0K == null || (c7h8A0w2 = c58462jcA0K.A0w()) == null) {
                            z4 = false;
                        } else {
                            z4 = true;
                            if (!c7h8A0w2.getBooleanValue(-252895190)) {
                            }
                        }
                        c1cp.A1j = z4;
                        if (c58462jcA0K == null || (c7h8A0w = c58462jcA0K.A0w()) == null) {
                            z5 = false;
                        } else {
                            z5 = true;
                            if (!c7h8A0w.getBooleanValue(2059318991)) {
                            }
                        }
                        c1cp.A1j = z5;
                        HT4 ht4A0J6 = C18N.A0J(ht4A0J2, C58462jc.class, -1364336706, 1761488000);
                        c1cp.A14 = ht4A0J6 != null ? ht4A0J6.A0t(-265713450) : null;
                        c1cp.A07 = ht4A0J2.getIntValue(1748084709);
                        c1cp.A1E = ht4.A0t(1635016956);
                        c1cp.A1n = ht4A0J2.getBooleanValue(715993815);
                        C58462jc c58462jcA0K2 = C18N.A0K(ht4A0J2, 1044789589, -1953155130);
                        if (c58462jcA0K2 != null) {
                            ImmutableList immutableListA1J = c58462jcA0K2.A1J(1717462351);
                            if (immutableListA1J.isEmpty()) {
                                immutableListM410of = ImmutableList.m410of();
                            } else {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                C4GG it = immutableListA1J.iterator();
                                while (it.hasNext()) {
                                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                                    String strA0m = ht4A0V.A0m();
                                    if (strA0m != null && (strA0t2 = ht4A0V.A0t(114423389)) != null) {
                                        builder.add((Object) new AlohaProxyUser(strA0m, strA0t2));
                                    }
                                }
                                immutableListM410of = builder.build();
                            }
                        }
                        c1cp.A0m = immutableListM410of;
                        c1cp.A2M = ht4A0J2.getBooleanValue(1565553213);
                        c1cp.A0L = ht4A0J2.getTimeValue(-1345409389);
                        c1cp.A1G = ht4A0J2.A0t(1756497156);
                        if (C02P.A0D.equals(this.A00.A02)) {
                            c1cp.A09 = ht4A0J2.getBooleanValue(1695642048) ? 2 : 1;
                        } else {
                            c1cp.A09 = 0;
                        }
                        c1cp.A03 = ht4A0J2.getIntValue(352830019);
                        HT4 ht4A0J7 = C18N.A0J(ht4A0J2, C58462jc.class, 330295561, 2016342371);
                        c1cp.A19 = ht4A0J7 != null ? ht4A0J7.A0m() : null;
                        HT4 ht44 = (HT4) ht43.A0O(C58462jc.class, -2014881614);
                        if (ht44 != null && (ht4A0J = C18N.A0J(ht44, C58462jc.class, 92645877, 1937328596)) != null && (strA0t = ht4A0J.A0t(-1843381686)) != null) {
                            c1cp.A1P = strA0t;
                        }
                        TreeJNI treeJNIA0L3 = ht4A0J2.A0L(-600094315, C58462jc.class, -334595239);
                        c1cp.A08 = treeJNIA0L3 != null ? treeJNIA0L3.getIntValue(94851343) : 0;
                        EnumC94414bQ enumC94414bQ = EnumC94414bQ.A06;
                        User user2 = new User(c1cp);
                        GetLoggedInUserGraphQLResult getLoggedInUserGraphQLResult = new GetLoggedInUserGraphQLResult(enumC94414bQ, C18P.A0D(this.A01));
                        getLoggedInUserGraphQLResult.A00 = user2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return getLoggedInUserGraphQLResult;
                    }
                };
            case 550:
                return new C49502Npb();
            case 551:
                return new C49501Npa();
            case 552:
                return new NpD();
            case 553:
                return new C49482Np2();
            case 554:
                return new C49505Npe();
            case 555:
                return new C49491NpE();
            case 556:
                return new C49506Npf();
            case 557:
                return new C49508Nph();
            case 558:
                return new C49499NpS();
            case 559:
                return new C49503Npc();
            case 560:
                return new C49504Npd();
            case 561:
                return new C45252Laj();
            case 562:
                return new C49513Npm();
            case 563:
                return new C49451NoX();
            case 564:
                return new C49507Npg();
            case 565:
                return new NpF();
            case 566:
                return new NpG();
            case 567:
                return new NpH();
            case 568:
                return new NpI();
            case 569:
                return new C49492NpJ();
            case 570:
                return new C49452NoY();
            case 571:
                return new NpV();
            case 572:
                return new NpW();
            case 573:
                return new C47650Mlv();
            case 574:
                return new LAI() { // from class: X.5fx
                    public static final String __redex_internal_original_name = "FetchEmployeeStatusGraphqlMethod";

                    @Override // p000X.LAF
                    public /* bridge */ /* synthetic */ C84783ws A09(Object obj2) {
                        return new C64352vo(2);
                    }

                    @Override // p000X.LAI
                    public /* bridge */ /* synthetic */ Object A0A(Object obj2, Object obj3) {
                        TreeJNI treeJNIA0O = ((HT4) obj3).A0O(C58462jc.class, 2110130744);
                        if (treeJNIA0O == null) {
                            return null;
                        }
                        return Boolean.valueOf(treeJNIA0O.getBooleanValue(-947610820));
                    }
                };
            case 575:
                return new L8P();
            case 576:
                return new NjD();
            case 577:
                return new C64272ve();
            case 578:
                ?? c49324Nm7 = new C49324Nm7();
                c49324Nm7.A00 = C271918d.A00(131618);
                nhO = c49324Nm7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 579:
                return new L9L((Context) obj);
            case 580:
                return new C48030MsO();
            case 581:
                return new C47209MeI();
            case 582:
                return new C47719Mn4();
            case 583:
                return new C118995iy();
            case 584:
                return new LCU();
            case 585:
                return new C48345Mzi();
            case 586:
                return AbstractC46058Lp7.A00(obj);
            case 587:
                return new C48254My6();
            case 588:
                return new C47804MoX();
            case 589:
                return new AbstractC120575mF() { // from class: X.358
                    public static final InterstitialTrigger A01 = new InterstitialTrigger(1088, (String) null);
                    public final ImmutableList A00;

                    {
                        C18N.A0D();
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) A01);
                        C24750yX.A0C(immutableListM411of);
                        this.A00 = immutableListM411of;
                    }

                    @Override // p000X.AbstractC120575mF
                    public long A01() {
                        return 0L;
                    }

                    @Override // p000X.AbstractC120575mF
                    public Intent A02(Context context3) {
                        C24750yX.A0G(context3, 0);
                        return C18N.A0E(context3, QuickPromotionInterstitialActivity.class);
                    }

                    @Override // p000X.AbstractC120575mF
                    public String A04() {
                        return "in context unit of comment permalink";
                    }

                    @Override // p000X.AbstractC120575mF
                    public boolean A07() {
                        return true;
                    }

                    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
                    public String AuD() {
                        return "6972";
                    }

                    @Override // p000X.AbstractC120575mF, p000X.InterfaceC58382jU
                    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
                        return EnumC1288965i.A02;
                    }

                    @Override // p000X.AbstractC120575mF, p000X.InterfaceC58382jU
                    public ImmutableList BLB() {
                        return this.A00;
                    }
                };
            case 590:
                return new C3MM();
            case 591:
                return new C70073Jb();
            case 592:
                return new C48192Mvg();
            case 593:
                return new QpBatchFetchAppJob();
            case 594:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                ?? interstitialConfigurationComponent = new InterstitialConfigurationComponent();
                interstitialConfigurationComponent.A00 = c1AeA0D5;
                interstitialConfigurationComponent.A0B = C273518x.A00(131141);
                interstitialConfigurationComponent.A0A = C273518x.A00(101382);
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D5.A00.A00;
                interstitialConfigurationComponent.A05 = C273318u.A03(interfaceC76673fl3, 131667);
                interstitialConfigurationComponent.A07 = C273518x.A00(131098);
                interstitialConfigurationComponent.A06 = C273318u.A03(interfaceC76673fl3, 16989);
                if (C273418w.A0D(interstitialConfigurationComponent.A0B) == C02P.A0D || ((C34101G5h) C273418w.A0D(interstitialConfigurationComponent.A0A)).A04) {
                    boolean z = EndToEnd.A06("fetch_all_interstitials_data") ? false : true;
                    interstitialConfigurationComponent.A0G = z;
                    interstitialConfigurationComponent.A0C = C273318u.A03(interfaceC76673fl3, 65552);
                    interstitialConfigurationComponent.A04 = C18N.A0L();
                    interstitialConfigurationComponent.A09 = C273518x.A00(66309);
                    interstitialConfigurationComponent.A08 = C273318u.A03(interfaceC76673fl3, 131668);
                    interstitialConfigurationComponent.A03 = AbstractC93734aB.A0d();
                    interstitialConfigurationComponent.A01 = C273518x.A00(16423);
                    interstitialConfigurationComponent.A0E = new C118915ip();
                    interstitialConfigurationComponent.A0D = new NOi();
                    interstitialConfigurationComponent.A02 = C273318u.A03(interfaceC76673fl3, 131655);
                    interstitialConfigurationComponent.A0F = "InterstitialConfigurationComponent";
                    nhO = interstitialConfigurationComponent;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 595:
                return new C45247Lad();
            case 596:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                ?? mz4 = new MZ4();
                mz4.A00 = c1AeA0D6;
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D6.A00.A00;
                mz4.A02 = C273318u.A03(interfaceC76673fl4, 65947);
                C273318u.A03(interfaceC76673fl4, 16989);
                mz4.A04 = C273518x.A00(16397);
                mz4.A05 = C273318u.A03(interfaceC76673fl4, 131666);
                mz4.A01 = C273518x.A00(32921);
                mz4.A07 = C273518x.A00(81950);
                mz4.A09 = AbstractC22354AkF.A0M();
                mz4.A08 = C273518x.A00(67301);
                mz4.A06 = C273518x.A00(16469);
                mz4.A03 = AbstractC44810L6p.A0I();
                nhO = mz4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 597:
                return new NDN();
            case 598:
                return new C121635o5();
            case 599:
                return new C49486Np7();
            case 600:
                return new NjE();
            case 601:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                ?? c48626NDa = new C48626NDa();
                c48626NDa.A01 = C273318u.A00(98420);
                c48626NDa.A02 = C18N.A0L();
                c48626NDa.A00 = AbstractC165607oQ.A0O();
                c48626NDa.A03 = AbstractC29061Hl.A02(anonymousClass473A0V, 131100);
                c48626NDa.A04 = C50366OOc.A00(c48626NDa, 44);
                nhO = c48626NDa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 602:
                return new C45199LWv();
            case 603:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                ?? c71353Pv = new C71353Pv();
                c71353Pv.A00 = contextA0C2;
                c71353Pv.A02 = C273518x.A00(131098);
                c71353Pv.A03 = C273318u.A01(contextA0C2, 131668);
                c71353Pv.A01 = C273318u.A00(131655);
                c71353Pv.A04 = new NOi();
                nhO = c71353Pv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 604:
                return new C159127d7();
            case 605:
                return new EXr();
            case 606:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                ?? c32936FfS = new C32936FfS();
                c32936FfS.A00 = contextA0C3;
                c32936FfS.A02 = AbstractC165607oQ.A0O();
                c32936FfS.A05 = C273518x.A00(101306);
                c32936FfS.A04 = AbstractC22354AkF.A09();
                c32936FfS.A03 = C273518x.A00(131141);
                c32936FfS.A01 = ECF.A0Z();
                nhO = c32936FfS;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 607:
                return new C47343MgX();
            case 608:
                return new NF0();
            case 609:
                return new C47353Mgh();
            case 610:
                return new C48056Msq();
            case 611:
                return new C48283Mya();
            case 612:
                return new C47351Mgf();
            case 613:
                return new NLf();
            case 614:
                return new NGT();
            case 615:
                return new C47350Mge();
            case 616:
                return C28231Dh.A01(AbstractC44811L6q.A02(obj), 131678);
            case 617:
                return new C47349Mgd();
            case 618:
                AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                ?? mpo = new MPO();
                mpo.A00 = AbstractC29061Hl.A02(anonymousClass473A0V2, 49308);
                nhO = mpo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 619:
                return new C47354Mgi();
            case 620:
                return new C48284Myb();
            case 621:
                return new Mp2();
            case 622:
                return new QpClientMetadataAppJob();
            case 623:
                C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                ?? anonymousClass357 = new AnonymousClass357(ECJ.A04(c1AeA0D7));
                anonymousClass357.A00 = c1AeA0D7;
                nhO = anonymousClass357;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 624:
                return new C46407Lzc();
            case 625:
                return new C46408Lzd();
            case 626:
                return new C121195nM();
            case 627:
                return new AbstractC120575mF() { // from class: X.359
                    public static final InterstitialTrigger A00 = new InterstitialTrigger(1057, (String) null);

                    {
                        C18N.A0D();
                    }

                    @Override // p000X.AbstractC120575mF
                    public long A01() {
                        return 0L;
                    }

                    @Override // p000X.AbstractC120575mF
                    public Intent A02(Context context3) {
                        return new Intent();
                    }

                    @Override // p000X.AbstractC120575mF
                    public String A04() {
                        return "Thin_Footer";
                    }

                    @Override // p000X.AbstractC120575mF
                    public Set A05() {
                        return C18N.A13(QuickPromotionDefinition.TemplateType.A0L);
                    }

                    @Override // p000X.AbstractC120575mF
                    public boolean A06() {
                        return true;
                    }

                    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
                    public String AuD() {
                        return "11213";
                    }

                    @Override // p000X.AbstractC120575mF, p000X.InterfaceC58382jU
                    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
                        return EnumC1288965i.A02;
                    }

                    @Override // p000X.AbstractC120575mF, p000X.InterfaceC58382jU
                    public ImmutableList BLB() {
                        ImmutableList immutableListM411of = ImmutableList.m411of((Object) A00);
                        C24750yX.A0C(immutableListM411of);
                        return immutableListM411of;
                    }
                };
            case 628:
                return new NyM();
            case 629:
                LIR lir = new LIR((Context) AbstractC272018e.A06(66026));
                C48773Nai.A00(lir, AbstractC272018e.A06(66026), 15);
                lir.setTitle(2132030699);
                return lir;
            case 630:
                LIU liu = new LIU(ECH.A03());
                liu.A00 = C271818c.A00(49240);
                liu.A01 = c45u.BBz();
                C48773Nai.A00(liu, C1BN.A08(AbstractC272018e.A06(65552)), 14);
                i3 = 2132030914;
                r7 = liu;
                r7.setTitle(i3);
                nhO = r7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 631:
                return new C46418Lzn();
            case 632:
                C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                ?? c46892MUz = new C46892MUz();
                c46892MUz.A02 = c1AeA0D8;
                c46892MUz.A04 = AbstractC165647oU.A0L(c1AeA0D8, 65552);
                c46892MUz.A05 = AnonymousClass016.A01(new C29673DwS(c46892MUz, 42));
                c46892MUz.A03 = C273518x.A00(67682);
                c46892MUz.A00 = new MutableLiveData();
                nhO = c46892MUz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 633:
                ?? noA = new NoA();
                noA.A02 = ECF.A0W(null, 66026);
                noA.A04 = ECF.A0W(null, 49277);
                noA.A03 = C271818c.A00(81950);
                noA.A00 = ECF.A0W(null, 115086);
                noA.A01 = ECF.A0W(null, 131707);
                noA.A05 = c45u.BBz();
                nhO = noA;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 634:
                ?? c49434NoB = new C49434NoB();
                c49434NoB.A02 = ECF.A0W(null, 66026);
                c49434NoB.A04 = ECF.A0W(null, 49277);
                c49434NoB.A03 = C271818c.A00(81950);
                c49434NoB.A00 = ECF.A0W(null, 115086);
                c49434NoB.A01 = ECF.A0W(null, 131707);
                c49434NoB.A05 = c45u.BBz();
                nhO = c49434NoB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 635:
                return new NG4();
            case 636:
                return new C48625NCy();
            case 637:
                return new C49033NfO();
            case 638:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                ?? c4uw = new C4UW();
                c4uw.A00 = fbUserSessionA0A3;
                nhO = c4uw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 639:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                ?? nDl = new NDl();
                nDl.A01 = fbUserSessionA0A4;
                nDl.A02 = ECF.A0a();
                nDl.A04 = AbstractC165607oQ.A0K();
                nDl.A03 = C273318u.A00(49419);
                nDl.A05 = AnonymousClass001.A0w();
                nDl.A00 = FbInjector.A00();
                nhO = nDl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT /* 640 */:
                return new C47829Mow();
            case 641:
                return new MessengerPrivacyFlowDeeplinkHandler();
            case 642:
                return new C44827L7j();
            case 643:
                return new LEM();
            case 644:
                return new C48264MyG();
            case 645:
                LIV liv = new LIV(ECH.A03());
                liv.A00 = C271818c.A00(49240);
                liv.A01 = c45u.BBz();
                C48772Nah.A00(liv, 17);
                i3 = 2132030917;
                r7 = liv;
                r7.setTitle(i3);
                nhO = r7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 646:
                C44990LIb c44990LIb = new C44990LIb((Context) AbstractC272018e.A06(66026));
                c44990LIb.A01 = C271818c.A00(131719);
                c44990LIb.A02 = c45u.BBz();
                c44990LIb.A00 = (C49Y) C28231Dh.A01((Context) AbstractC272018e.A06(66026), 65622);
                C48772Nah.A00(c44990LIb, 16);
                i3 = 2132030915;
                r7 = c44990LIb;
                r7.setTitle(i3);
                nhO = r7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 647:
                return new C47860MpV();
            case 648:
                return new C45144LQk();
            case 649:
                return new C47649Mlu();
            case 650:
                return new C3NZ();
            case 651:
                return new InterfaceC89954Hn() { // from class: X.3Na
                    public final InterfaceC12540aG A00 = (InterfaceC12540aG) C272118f.A01(16518);
                    public final Set A03 = new LinkedHashSet();
                    public final Map A01 = C18N.A10();
                    public final Map A02 = C18N.A10();

                    @Override // p000X.InterfaceC89954Hn
                    public void A84(C48442Bl c48442Bl) {
                        Object objA02;
                        C24750yX.A0G(c48442Bl, 0);
                        C1BN.A0A();
                        if (C18N.A1X(C1CO.A08(), 36323921402745718L)) {
                            String strValueOf = String.valueOf(c48442Bl.A02("dest_fragment_hash_value"));
                            Long l = c48442Bl.A01;
                            Set set = this.A03;
                            if (!set.contains(strValueOf)) {
                                if (!C24750yX.areEqual(c48442Bl.A02("hasAdsData"), AnonymousClass001.A0K()) || (objA02 = c48442Bl.A02("source_fragment_hash_value")) == null) {
                                    return;
                                }
                                set.add(objA02.toString());
                                this.A01.put(objA02.toString(), l);
                                this.A02.put(objA02.toString(), c48442Bl);
                                return;
                            }
                            Map map = this.A01;
                            Number numberA0m = C18N.A0m(strValueOf, map);
                            Map map2 = this.A02;
                            C48442Bl c48442Bl2 = (C48442Bl) map2.get(strValueOf);
                            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) (c48442Bl2 != null ? c48442Bl2.A02("tracking") : null);
                            if (l != null && numberA0m != null && abstractC38141kx != null) {
                                try {
                                    long jLongValue = l.longValue() - numberA0m.longValue();
                                    if (jLongValue <= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                                        AbstractC38141kx abstractC38141kxA0E = abstractC38141kx.A0E(0);
                                        JSONObject jSONObjectA18 = C18N.A18(String.valueOf(abstractC38141kxA0E != null ? abstractC38141kxA0E.A0L() : null));
                                        String string = jSONObjectA18.has("adid") ? jSONObjectA18.getString("adid") : "";
                                        String string2 = jSONObjectA18.has("ei") ? jSONObjectA18.getString("ei") : "";
                                        C62112rg c62112rgA00 = C1NF.A00((C1NF) this.A00, C1OD.A03, "click_with_regret");
                                        if (c62112rgA00.isSampled()) {
                                            c62112rgA00.A7f("ad_id", string);
                                            c62112rgA00.A7f("imp_client_token", string2);
                                            c62112rgA00.A7f("dest_module", c48442Bl2.A03);
                                            c62112rgA00.A7f("src_module", c48442Bl2.A05);
                                            c62112rgA00.A5g("client_ts", Double.valueOf(r6 / 1000));
                                            c62112rgA00.A5g("dwell_time_ms", Double.valueOf(jLongValue));
                                            Object objA022 = c48442Bl2.A02("nav_attribution_id_v2");
                                            c62112rgA00.A7f("nav_chain", objA022 != null ? objA022.toString() : null);
                                            c62112rgA00.Beo();
                                        }
                                    }
                                } catch (Exception e) {
                                    InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("newsfeed_unit_litho_error", 25967339);
                                    interfaceC09250JqACl.A8c("destModule", c48442Bl2 != null ? c48442Bl2.A03 : null);
                                    interfaceC09250JqACl.A8c("srcModule", c48442Bl2 != null ? c48442Bl2.A05 : null);
                                    interfaceC09250JqACl.CxF(e);
                                    interfaceC09250JqACl.report();
                                }
                            }
                            set.remove(strValueOf);
                            map.remove(strValueOf);
                            map2.remove(strValueOf);
                        }
                    }
                };
            case 652:
                return new MessengerPapayaFADoubleLoggingBackgroundJob();
            case 653:
                return new C47982MrX();
            case 654:
                ?? c48169MvB = new C48169MvB();
                Integer num2 = C0RG.A0C;
                c48169MvB.A04 = AnonymousClass016.A00(num2, new C50888OgQ(c48169MvB, 25));
                c48169MvB.A02 = C18N.A0L();
                c48169MvB.A05 = AnonymousClass016.A00(num2, new C50888OgQ(c48169MvB, 26));
                c48169MvB.A03 = AbstractC93734aB.A0b();
                c48169MvB.A01 = AbstractC22354AkF.A0M();
                c48169MvB.A00 = C18N.A0D();
                nhO = c48169MvB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 655:
                return new C47851MpM();
            case 656:
                return new C49285NlL();
            case 657:
                return new FBFileMonitorScheduler();
            case 658:
                return new ThreadsDbCacherCryptoHelper();
            case 659:
                ?? c46758MOm = new C46758MOm();
                c46758MOm.A00 = ECH.A03().getApplicationContext();
                nhO = c46758MOm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 660:
                return new C48276MyT();
            case 661:
                return new C47750MnZ();
            case 662:
                return new FiB();
            case 663:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                ?? c46795MQg = new C46795MQg();
                c46795MQg.A00 = contextA0C4;
                nhO = c46795MQg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 664:
                Context contextA0C5 = AbstractC165647oU.A0C(obj);
                ?? c46801MQo = new C46801MQo();
                c46801MQo.A00 = contextA0C5;
                nhO = c46801MQo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 665:
                return new C47713Mmy();
            case 666:
                return new C105634xf((FbUserSession) obj);
            case 667:
                return new C120405lw(AbstractC93764aE.A0D(c45u));
            case 668:
                return new C48662NFe();
            case 669:
                AnonymousClass473 anonymousClass473A0V3 = AbstractC165647oU.A0V(obj);
                ?? c46947MXo = new C46947MXo();
                c46947MXo.A01 = C18N.A0L();
                c46947MXo.A02 = AbstractC29061Hl.A02(anonymousClass473A0V3, 66407);
                c46947MXo.A03 = AbstractC22354AkF.A0A();
                c46947MXo.A04 = C273318u.A00(67220);
                c46947MXo.A00 = AbstractC93734aB.A0d();
                nhO = c46947MXo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nhO;
            case 670:
                return new C47708Mms();
            case 671:
                return new FbSilverstoneUriHandler();
            case 672:
                return new NiQ();
            default:
                return A0B(obj, c45u, i2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0dc2 A[Catch: all -> 0x0e3e, TRY_LEAVE, TryCatch #11 {all -> 0x0e3e, blocks: (B:411:0x0d23, B:413:0x0d27, B:433:0x0d92, B:449:0x0db9, B:446:0x0dac, B:465:0x0e3a, B:466:0x0e3d, B:450:0x0dbc, B:452:0x0dc2, B:454:0x0dd7, B:462:0x0e2f, B:414:0x0d33, B:416:0x0d37, B:418:0x0d3d, B:432:0x0d7f, B:434:0x0d94, B:436:0x0d9b, B:435:0x0d99, B:419:0x0d42, B:421:0x0d48, B:423:0x0d4c, B:424:0x0d51, B:430:0x0d77, B:427:0x0d57, B:429:0x0d74, B:440:0x0da1, B:441:0x0da4, B:443:0x0da6, B:444:0x0daa, B:453:0x0dca, B:460:0x0e2d), top: B:520:0x0d23, inners: #4, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A04(int i, int i2, C45U c45u, Object obj) {
        C1YE c1ye;
        C1YE c1ye2;
        String str;
        long j;
        int i3;
        boolean zBooleanValue;
        Boolean bool;
        Object obj2;
        Boolean boolBZU;
        Context contextA0C;
        int i4;
        MXy mXy;
        MXy mXy2;
        try {
            switch (i) {
                case 224:
                    return C272118f.A01(131297);
                case 225:
                    return new C47388MhJ();
                case 226:
                    AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                    MXy mXy3 = new MXy();
                    mXy3.A03 = AbstractC29061Hl.A02(anonymousClass473A0V, 16838);
                    mXy3.A05 = AbstractC165607oQ.A1B();
                    mXy2 = mXy3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 227:
                    return new C50227OHn();
                case 228:
                    return new C47989Mre();
                case 229:
                    return new C34030G0x();
                case 230:
                    return new C34352GJm();
                case 231:
                    return new C47225MeY();
                case 232:
                    C47700Mmk c47700Mmk = (C47700Mmk) C1Y5.A00("com_facebook_messaging_rtc_plugins_interfaces_launcher_RtcLauncherFactoryInterfaceSpec", "All", new Object[]{FbInjector.A00()});
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C48137MuP c48137MuP = c47700Mmk.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    c1ye = c48137MuP.A02;
                    c1ye.A05("messaging.rtc.launcher.RtcLauncherFactoryInterfaceSpec", "getRoomsLauncher");
                    if (C48137MuP.A00(c48137MuP)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.rtc.launcher.mobile.impl.RtcLauncherFactoryImpl", "getRoomsLauncher");
                        try {
                            try {
                                C34030G0x c34030G0x = (C34030G0x) AbstractC272018e.A05(131301);
                                if (c34030G0x != null) {
                                    return c34030G0x;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    return (C34030G0x) AbstractC272018e.A05(131301);
                case 233:
                    Context contextA0C2 = AbstractC165647oU.A0C(obj);
                    MTY mty = new MTY();
                    mty.A00 = contextA0C2;
                    mty.A01 = AbstractC165607oQ.A0K();
                    mty.A02 = AnonymousClass001.A0t();
                    mXy2 = mty;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 234:
                    AnonymousClass473 anonymousClass473A0i = AbstractC165617oR.A0i(obj);
                    C47700Mmk c47700Mmk2 = (C47700Mmk) C1Y5.A00("com_facebook_messaging_rtc_plugins_interfaces_launcher_RtcLauncherFactoryInterfaceSpec", "All", new Object[]{C18N.A0D()});
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C48137MuP c48137MuP2 = c47700Mmk2.A00;
                    AtomicInteger atomicIntegerA152 = C18N.A15();
                    c1ye = c48137MuP2.A02;
                    c1ye.A05("messaging.rtc.launcher.RtcLauncherFactoryInterfaceSpec", "getRtcSignalingLauncher");
                    if (C48137MuP.A00(c48137MuP2)) {
                        atomicIntegerA152.getAndIncrement();
                        c1ye.A04("messaging.rtc.launcher.mobile.impl.RtcLauncherFactoryImpl", "getRtcSignalingLauncher");
                        try {
                            try {
                                LCi lCi = (LCi) C1C7.A05(anonymousClass473A0i, 131307);
                                C18P.A18(c1ye);
                                if (lCi != null) {
                                    return lCi;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    }
                    return (LCi) C1C7.A05(anonymousClass473A0i, 131307);
                case 235:
                    FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                    LCi lCi2 = new LCi();
                    lCi2.A00 = fbUserSessionA0A;
                    Integer num = C0RG.A01;
                    lCi2.A0I = AnonymousClass016.A00(num, new C191228zL(lCi2, 45));
                    lCi2.A0H = AnonymousClass016.A00(num, new C191228zL(lCi2, 44));
                    C125145uo c125145uo = (C125145uo) C272118f.A01(66729);
                    lCi2.A0F = c125145uo;
                    lCi2.A05 = AbstractC165607oQ.A0P();
                    lCi2.A0E = c125145uo.A00();
                    lCi2.A06 = C273318u.A00(147520);
                    lCi2.A0A = C273518x.A00(67805);
                    lCi2.A04 = C273318u.A00(66155);
                    lCi2.A0D = C273518x.A00(67567);
                    lCi2.A0C = C273318u.A00(132603);
                    lCi2.A09 = AbstractC93754aD.A0Q(132602);
                    lCi2.A07 = C273318u.A00(67575);
                    lCi2.A08 = C273518x.A00(67574);
                    lCi2.A0B = C273318u.A00(100750);
                    lCi2.A03 = C273518x.A00(67474);
                    lCi2.A02 = AbstractC29061Hl.A02(fbUserSessionA0A, 67478);
                    lCi2.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 66841);
                    mXy2 = lCi2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 236:
                    C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                    MSK msk = new MSK();
                    msk.A00 = c1AeA0D;
                    msk.A02 = C273518x.A00(16691);
                    msk.A01 = C273518x.A00(65574);
                    mXy2 = msk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 237:
                    return new LFj(AbstractC93764aE.A0D(c45u));
                case 238:
                    return new LCW(AbstractC93764aE.A0D(c45u));
                case 239:
                    C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                    MQU mqu = new MQU();
                    mqu.A00 = c1AeA0D2;
                    mqu.A01 = C273518x.A00(16469);
                    mXy2 = mqu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 240:
                    C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                    MPT mpt = new MPT();
                    mpt.A00 = c1AeA0D3;
                    mXy2 = mpt;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 241:
                    FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                    O15 o15 = new O15();
                    o15.A01 = fbUserSessionA0A2;
                    o15.A02 = C273318u.A00(83238);
                    o15.A03 = AbstractC165607oQ.A0P();
                    o15.A05 = ECI.A19();
                    mXy2 = o15;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 242:
                    return new C47894Mq4();
                case 243:
                    return new C47099McH();
                case 244:
                    return C272118f.A01(131315);
                case 245:
                    FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                    AnonymousClass651 anonymousClass651 = new AnonymousClass651();
                    anonymousClass651.A00 = fbUserSessionA0A3;
                    anonymousClass651.A04 = AbstractC29061Hl.A02(fbUserSessionA0A3, 16671);
                    anonymousClass651.A01 = AbstractC93734aB.A0W();
                    anonymousClass651.A02 = C273518x.A00(147528);
                    anonymousClass651.A03 = C273318u.A00(65947);
                    anonymousClass651.A05 = C273518x.A00(16398);
                    mXy2 = anonymousClass651;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 246:
                    return new JewelClientNotificationGeneratorAppJob();
                case 247:
                    C46787MPt c46787MPt = new C46787MPt();
                    c46787MPt.A01 = AbstractC36436HSr.A0Y();
                    c46787MPt.A00 = (MaM) AbstractC272018e.A05(131320);
                    mXy2 = c46787MPt;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 248:
                    return new MaM();
                case 249:
                    return new LX1();
                case 250:
                    return new C47761Mnl();
                case 251:
                    return new C47848MpJ();
                case 252:
                    return C272118f.A01(68226);
                case 253:
                    C48667NFt c48667NFt = (C48667NFt) AbstractC272018e.A05(131326);
                    C48113Mty c48113Mty = new C48113Mty();
                    c48113Mty.A00 = c48667NFt;
                    c48113Mty.A02 = C47231Mee.class;
                    mXy2 = c48113Mty;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 254:
                    return new C48667NFt();
                case 255:
                    return new C3lR();
                case 256:
                    return C272118f.A01(131331);
                case 257:
                    return C1C7.A05(AbstractC165617oR.A0i(obj), 131332);
                case 258:
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                    C24750yX.A0G(anonymousClass473, 1);
                    C46847MSr c46847MSr = new C46847MSr();
                    C69653Gu c69653Gu = (C69653Gu) AbstractC272018e.A05(131328);
                    c46847MSr.A01 = c69653Gu;
                    MYL myl = (MYL) C1C7.A05(anonymousClass473, 131329);
                    c46847MSr.A02 = myl;
                    C24750yX.A0H(myl, 1, c69653Gu);
                    C3B8 c3b8 = new C3B8();
                    c3b8.A01 = myl;
                    c3b8.A00 = c69653Gu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c46847MSr.A00 = c3b8;
                    mXy2 = c46847MSr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 259:
                    return new C69653Gu();
                case 260:
                    FbUserSession fbUserSession = (FbUserSession) obj;
                    C24750yX.A0G(fbUserSession, 1);
                    MYL myl2 = new MYL();
                    myl2.A02 = fbUserSession;
                    Context contextA0D = C18N.A0D();
                    myl2.A01 = contextA0D;
                    C273418w c273418wA00 = C273518x.A00(131141);
                    myl2.A06 = c273418wA00;
                    myl2.A04 = AbstractC93734aB.A0d();
                    myl2.A03 = C273518x.A00(66262);
                    if (C273418w.A0D(c273418wA00) == C02P.A0Q) {
                        C47704Mmo c47704Mmo = (C47704Mmo) C1Y5.A00("com_facebook_presence_plugins_interfaces_msysmessenger_UnifiedPresenceMsysMessengerMailboxInterfaceSpec", "All", new Object[]{contextA0D, fbUserSession});
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C46885MUr c46885MUr = c47704Mmo.A00;
                        AtomicInteger atomicIntegerA153 = C18N.A15();
                        c1ye2 = c46885MUr.A03;
                        String strA00 = C18M.A00(194);
                        c1ye2.A05("presence.msysmessenger.UnifiedPresenceMsysMessengerMailboxInterfaceSpec", strA00);
                        try {
                            if (c46885MUr.A05 == null) {
                                atomicIntegerA153.getAndIncrement();
                                C1YE c1ye3 = c46885MUr.A03;
                                c1ye3.A02("messaging.presence.msysmessenger.messengermailbox.MsysMessengerMailboxImplementation");
                                try {
                                    try {
                                        C4H2 c4h2 = c46885MUr.A02;
                                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.presence.plugins.msysmessenger.MsysMessengerMailboxKillSwitch")) == null) {
                                            int i5 = C1Y5.A00;
                                            int i6 = AbstractC46737MNr.A00;
                                            if (i6 != i5 || (bool = AbstractC46737MNr.A01) == null) {
                                                if (AbstractC46737MNr.A01 == null || i6 != i5) {
                                                    atomicIntegerA153.getAndIncrement();
                                                    c1ye3.A03("messaging.presence.msysmessenger.MsysMessengerMailboxKillSwitch");
                                                    try {
                                                        try {
                                                            AbstractC46737MNr.A01 = Boolean.valueOf(((C21G) C272118f.A01(68423)).A01());
                                                            AbstractC46737MNr.A00 = i5;
                                                        } catch (Exception e3) {
                                                            throw e3;
                                                        }
                                                    } finally {
                                                        c1ye3.A01();
                                                    }
                                                }
                                                zBooleanValue = AbstractC46737MNr.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        } else {
                                            zBooleanValue = boolBZU.booleanValue();
                                        }
                                        if (zBooleanValue) {
                                            Context context = c46885MUr.A00;
                                            FbUserSession fbUserSession2 = c46885MUr.A01;
                                            C24750yX.A0G(context, 1);
                                            C24750yX.A0G(fbUserSession2, 2);
                                            MsysMessengerMailboxImplementation msysMessengerMailboxImplementation = new MsysMessengerMailboxImplementation();
                                            msysMessengerMailboxImplementation.A00 = context;
                                            msysMessengerMailboxImplementation.A01 = fbUserSession2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c46885MUr.A04 = msysMessengerMailboxImplementation;
                                            obj2 = C1Y5.A02;
                                        } else {
                                            obj2 = C1Y5.A03;
                                        }
                                        c46885MUr.A05 = obj2;
                                        C18P.A17(c1ye3);
                                        if (c46885MUr.A05 == C1Y5.A03) {
                                            atomicIntegerA153.getAndIncrement();
                                            c1ye2.A04("messaging.presence.msysmessenger.messengermailbox.MsysMessengerMailboxImplementation", strA00);
                                            try {
                                                try {
                                                    C46803MQr c46803MQr = (C46803MQr) AbstractC29061Hl.A06(c46885MUr.A04.A01, 131334);
                                                    C18P.A18(c1ye2);
                                                    if (c46803MQr != null) {
                                                        myl2.A07 = c46803MQr;
                                                        myl2.A0B = (C2OJ) C273418w.A0D(c46803MQr.A01);
                                                        myl2.A05 = C273518x.A00(67398);
                                                        myl2.A0C = AbstractC36435HSq.A1K(false);
                                                        myl2.A0D = AbstractC36435HSq.A1K(false);
                                                        myl2.A00 = -1L;
                                                        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", C18M.A00(264));
                                                        C24750yX.A0C(privacyContextNewPrivacyContextNative);
                                                        myl2.A09 = privacyContextNewPrivacyContextNative;
                                                        myl2.A0E = AnonymousClass016.A01(new C29681Dwa(myl2, 17));
                                                        myl2.A08 = new LCT(myl2);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        return myl2;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j = c1ye2.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i3 = 820237276;
                                                    C0CT.A00(j, i3);
                                                    throw th;
                                                }
                                            } catch (Exception e4) {
                                                throw e4;
                                            }
                                        }
                                    } catch (Exception e5) {
                                        c46885MUr.A05 = C1Y5.A03;
                                        throw e5;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j = c1ye3.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i3 = -1763805368;
                                    C0CT.A00(j, i3);
                                    throw th;
                                }
                            } else if (c46885MUr.A05 == C1Y5.A03) {
                            }
                            throw AnonymousClass001.A0O();
                        } finally {
                            c1ye2.A00();
                        }
                    }
                    if (C273418w.A0D(myl2.A06) == C02P.A02) {
                        C47705Mmp c47705Mmp = (C47705Mmp) C1Y5.A00("com_facebook_presence_plugins_interfaces_msysportal_UnifiedPresenceMsysPortalMailboxInterfaceSpec", "All", new Object[]{contextA0D, fbUserSession});
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        MTT mtt = c47705Mmp.A00;
                        C18N.A19();
                        c1ye2 = mtt.A03;
                        str = "presence.msysportal.UnifiedPresenceMsysPortalMailboxInterfaceSpec";
                    } else {
                        C47703Mmn c47703Mmn = (C47703Mmn) C1Y5.A00("com_facebook_presence_plugins_interfaces_msysmessaginginblue_UnifiedPresenceMsysMessagingInBlueMailboxInterfaceSpec", "All", new Object[]{contextA0D});
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        MS6 ms6 = c47703Mmn.A00;
                        C18N.A19();
                        c1ye2 = ms6.A02;
                        str = "presence.msysmessaginginblue.UnifiedPresenceMsysMessagingInBlueMailboxInterfaceSpec";
                    }
                    c1ye2.A05(str, C18M.A00(194));
                    throw AnonymousClass001.A0O();
                case 261:
                    return C1C7.A05(AbstractC165617oR.A0i(obj), 131330);
                case 262:
                    AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                    C46803MQr c46803MQr2 = new C46803MQr();
                    c46803MQr2.A00 = AbstractC29061Hl.A02(anonymousClass473A0V2, 16585);
                    c46803MQr2.A01 = AbstractC29061Hl.A02(anonymousClass473A0V2, 65695);
                    mXy2 = c46803MQr2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 263:
                    return new C83423u4();
                case 264:
                    return new C2W8();
                case 265:
                    return new C47228Meb();
                case 266:
                    return AbstractC154367Ix.A00(obj);
                case 267:
                    return new C48608NCa();
                case 268:
                    return BPT.A00(obj);
                case 269:
                    return new C5T6();
                case 270:
                    Context contextA0C3 = AbstractC165647oU.A0C(obj);
                    MSU msu = new MSU();
                    msu.A00 = contextA0C3;
                    msu.A01 = C27791Ba.A00(contextA0C3, 67428);
                    msu.A02 = AnonymousClass016.A00(C0RG.A0C, OO9.A00);
                    mXy2 = msu;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 271:
                    contextA0C = AbstractC165647oU.A0C(obj);
                    C46746MOa c46746MOa = new C46746MOa();
                    c46746MOa.A00 = contextA0C;
                    i4 = 115423;
                    mXy = c46746MOa;
                    C27791Ba.A00(contextA0C, i4);
                    mXy2 = mXy;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 272:
                    contextA0C = AbstractC165647oU.A0C(obj);
                    MP5 mp5 = new MP5();
                    mp5.A00 = contextA0C;
                    i4 = 99101;
                    mXy = mp5;
                    C27791Ba.A00(contextA0C, i4);
                    mXy2 = mXy;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 273:
                    return new C48028MsM();
                case 274:
                    return new C3OE();
                case 275:
                    return new Nj2();
                case 276:
                    return new ArchivedFolderStartupSubscriber();
                case 277:
                    return C7J8.A00(obj);
                case 278:
                    return new C113665Uw();
                case 279:
                    return new C48175MvK();
                case 280:
                    return new C47199Me8();
                case 281:
                    return new C47198Me7();
                case 282:
                    return new C47200Me9();
                case 283:
                    return new C48458N5y();
                case 284:
                    C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                    C5YQ c5yq = new C5YQ();
                    c5yq.A00 = c1AeA0D4;
                    c5yq.A01 = C273518x.A00(131359);
                    c5yq.A02 = C273518x.A00(131357);
                    mXy2 = c5yq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 285:
                    return new C5JN();
                case 286:
                    return new C5YK();
                case 287:
                    return new C5JO();
                case 288:
                    return new C5YN();
                case 289:
                    return AbstractC46062LpB.A00(c45u);
                case 290:
                    return new QTLanguagePackPreloader();
                case 291:
                    return new C5VM();
                case 292:
                    return new TEY();
                case 293:
                    return SGk.A00(c45u);
                case 294:
                    return AbstractC46066LpF.A00(c45u);
                case 295:
                    return AbstractC46066LpF.A01(c45u);
                case 296:
                    return new C47983MrY();
                case 297:
                    C46824MRo c46824MRo = new C46824MRo();
                    c46824MRo.A02 = new C44818L6z(c46824MRo, 3);
                    c46824MRo.A00 = C271818c.A00(16684);
                    c46824MRo.A01 = c45u.BBz();
                    mXy2 = c46824MRo;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 298:
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    String strBGD = mobileConfigUnsafeContext.BGD(36876082398102222L);
                    long jAxI = mobileConfigUnsafeContext.AxI(36594607421458832L);
                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(36313132445866787L);
                    RSStreamOptions rSStreamOptions = new RSStreamOptions();
                    rSStreamOptions.A01 = strBGD;
                    rSStreamOptions.A00 = jAxI;
                    rSStreamOptions.A02 = zAc4;
                    mXy2 = rSStreamOptions;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 299:
                    return new Mv7();
                case MapboxConstants.ANIMATION_DURATION /* 300 */:
                    return new C47334MgM();
                case 301:
                    FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                    C48165Mv5 c48165Mv5 = new C48165Mv5();
                    c48165Mv5.A00 = fbUserSessionA0A4;
                    c48165Mv5.A01 = AbstractC93734aB.A0b();
                    c48165Mv5.A04 = AnonymousClass001.A0t();
                    c48165Mv5.A05 = AbstractC16250gj.A1H("eid", "apcm_eid", "iab");
                    c48165Mv5.A03 = C24750yX.A07("OnDeviceIABPixelEventHandler");
                    try {
                        if (!C18N.A1X(AbstractC93744aC.A0L(c48165Mv5.A01), 2342165672190364942L)) {
                            c48165Mv5.A02 = (MPK) C1C7.A05(fbUserSessionA0A4, 131796);
                        }
                        C47334MgM c47334MgM = (C47334MgM) C272118f.A01(131372);
                        C24750yX.A0G(c47334MgM, 0);
                        List list = c48165Mv5.A04;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            list.add(c47334MgM);
                        } else {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (((C47334MgM) it.next()).getClass() == c47334MgM.getClass()) {
                                }
                            }
                            list.add(c47334MgM);
                        }
                    } catch (Exception unused) {
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c48165Mv5;
                case 302:
                    return new C48185MvW();
                case 303:
                    return new LAH();
                case 304:
                    return new C48020MsD();
                case 305:
                    return new C47138Mcy();
                case 306:
                    return new C47139Mcz();
                case 307:
                    return AbstractC272018e.A05(131377);
                case 308:
                    return C272118f.A01(131376);
                case 309:
                    return AbstractC272018e.A05(131378);
                case 310:
                    FbUserSession fbUserSession3 = (FbUserSession) obj;
                    C28061Ce c28061Ce = C48167Mv9.A06;
                    C24750yX.A0G(fbUserSession3, 1);
                    C48167Mv9 c48167Mv9 = new C48167Mv9();
                    c48167Mv9.A00 = fbUserSession3;
                    c48167Mv9.A04 = C273518x.A00(16587);
                    c48167Mv9.A01 = C18N.A0L();
                    c48167Mv9.A02 = AbstractC29061Hl.A02(fbUserSession3, 82744);
                    c48167Mv9.A03 = AbstractC29061Hl.A02(fbUserSession3, 66145);
                    c48167Mv9.A05 = new LCT(c48167Mv9);
                    mXy2 = c48167Mv9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 311:
                    return AbstractC154277Io.A00(obj);
                case 312:
                    return new NetworkStats();
                case 313:
                    C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                    C46397LzS c46397LzS = new C46397LzS(ECJ.A04(c1AeA0D5));
                    c46397LzS.A00 = c1AeA0D5;
                    mXy2 = c46397LzS;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 314:
                    C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                    AnonymousClass356 anonymousClass356 = new AnonymousClass356(ECJ.A04(c1AeA0D6));
                    anonymousClass356.A00 = c1AeA0D6;
                    mXy2 = anonymousClass356;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 315:
                    C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                    C46398LzT c46398LzT = new C46398LzT(ECJ.A04(c1AeA0D7));
                    c46398LzT.A00 = c1AeA0D7;
                    mXy2 = c46398LzT;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 316:
                    C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                    C46399LzU c46399LzU = new C46399LzU(ECJ.A04(c1AeA0D8));
                    c46399LzU.A00 = c1AeA0D8;
                    mXy2 = c46399LzU;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 317:
                    C1Ae c1AeA0D9 = AbstractC93764aE.A0D(c45u);
                    C46400LzV c46400LzV = new C46400LzV(ECJ.A04(c1AeA0D9));
                    c46400LzV.A00 = c1AeA0D9;
                    mXy2 = c46400LzV;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 318:
                    C1Ae c1AeA0D10 = AbstractC93764aE.A0D(c45u);
                    C46401LzW c46401LzW = new C46401LzW(ECJ.A04(c1AeA0D10));
                    c46401LzW.A00 = c1AeA0D10;
                    mXy2 = c46401LzW;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 319:
                    C1Ae c1AeA0D11 = AbstractC93764aE.A0D(c45u);
                    C46402LzX c46402LzX = new C46402LzX(ECJ.A04(c1AeA0D11));
                    c46402LzX.A00 = c1AeA0D11;
                    mXy2 = c46402LzX;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 320:
                    C1Ae c1AeA0D12 = AbstractC93764aE.A0D(c45u);
                    C46403LzY c46403LzY = new C46403LzY(ECJ.A04(c1AeA0D12));
                    c46403LzY.A00 = c1AeA0D12;
                    mXy2 = c46403LzY;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 321:
                    return new AbstractC120575mF() { // from class: X.2ph
                        {
                            C24750yX.A0C(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
                        }

                        @Override // p000X.AbstractC120575mF
                        public long A01() {
                            return 86400000L;
                        }

                        @Override // p000X.AbstractC120575mF
                        public Intent A02(Context context2) {
                            C24750yX.A0G(context2, 0);
                            return C18N.A0E(context2, QuickPromotionInterstitialActivity.class);
                        }

                        @Override // p000X.AbstractC120575mF
                        public String A04() {
                            return "Messenger Full Screen Interstitial";
                        }

                        @Override // p000X.AbstractC120575mF
                        public boolean A08() {
                            return true;
                        }

                        @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
                        public String AuD() {
                            return "2415";
                        }
                    };
                case 322:
                    C1Ae c1AeA0D13 = AbstractC93764aE.A0D(c45u);
                    C46404LzZ c46404LzZ = new C46404LzZ(ECJ.A04(c1AeA0D13));
                    c46404LzZ.A00 = c1AeA0D13;
                    mXy2 = c46404LzZ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 323:
                    C1Ae c1AeA0D14 = AbstractC93764aE.A0D(c45u);
                    C46405Lza c46405Lza = new C46405Lza(ECJ.A04(c1AeA0D14));
                    c46405Lza.A00 = c1AeA0D14;
                    mXy2 = c46405Lza;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 324:
                    final C1Ae c1AeA0D15 = AbstractC93764aE.A0D(c45u);
                    return new AbstractC120575mF(c1AeA0D15) { // from class: X.5k1
                        public final C1Ae A00;

                        {
                            super((Context) AbstractC272018e.A09(c1AeA0D15.A00.A00, 66026));
                            this.A00 = c1AeA0D15;
                        }

                        @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
                        public String AuD() {
                            return "3545";
                        }
                    };
                case 325:
                    final C1Ae c1AeA0D16 = AbstractC93764aE.A0D(c45u);
                    return new AbstractC120575mF(c1AeA0D16) { // from class: X.5k8
                        public final C1Ae A00;

                        {
                            super((Context) AbstractC272018e.A09(c1AeA0D16.A00.A00, 66026));
                            this.A00 = c1AeA0D16;
                        }

                        @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
                        public String AuD() {
                            return "10896";
                        }
                    };
                case 326:
                    C1Ae c1AeA0D17 = AbstractC93764aE.A0D(c45u);
                    C46406Lzb c46406Lzb = new C46406Lzb(ECJ.A04(c1AeA0D17));
                    c46406Lzb.A00 = c1AeA0D17;
                    mXy2 = c46406Lzb;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 327:
                    C1Ae c1AeA0D18 = AbstractC93764aE.A0D(c45u);
                    MXF mxf = new MXF();
                    mxf.A00 = c1AeA0D18;
                    InterfaceC76673fl interfaceC76673fl = c1AeA0D18.A00.A00;
                    mxf.A01 = C273318u.A03(interfaceC76673fl, 131716);
                    mxf.A02 = (C5Rw) AbstractC272018e.A09(interfaceC76673fl, 99300);
                    mXy2 = mxf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 328:
                    C1Ae c1AeA0D19 = AbstractC93764aE.A0D(c45u);
                    C46858MTe c46858MTe = new C46858MTe();
                    c46858MTe.A00 = c1AeA0D19;
                    InterfaceC76673fl interfaceC76673fl2 = c1AeA0D19.A00.A00;
                    c46858MTe.A03 = C273318u.A03(interfaceC76673fl2, 67054);
                    c46858MTe.A02 = C273318u.A03(interfaceC76673fl2, 100516);
                    c46858MTe.A01 = C273318u.A03(interfaceC76673fl2, 100503);
                    mXy2 = c46858MTe;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 329:
                    C1Ae c1AeA0D20 = AbstractC93764aE.A0D(c45u);
                    NjM njM = new NjM();
                    njM.A01 = c1AeA0D20;
                    njM.A03 = AbstractC44810L6p.A0I();
                    njM.A06 = AbstractC22354AkF.A0M();
                    InterfaceC76673fl interfaceC76673fl3 = c1AeA0D20.A00.A00;
                    njM.A04 = C273318u.A03(interfaceC76673fl3, 101381);
                    njM.A00 = C18N.A0D();
                    njM.A05 = C273318u.A03(interfaceC76673fl3, 392);
                    njM.A02 = C273318u.A03(interfaceC76673fl3, 99738);
                    mXy2 = njM;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 330:
                    C1Ae c1AeA0D21 = AbstractC93764aE.A0D(c45u);
                    MV4 mv4 = new MV4();
                    mv4.A00 = c1AeA0D21;
                    InterfaceC76673fl interfaceC76673fl4 = c1AeA0D21.A00.A00;
                    mv4.A03 = C273318u.A03(interfaceC76673fl4, 100516);
                    mv4.A02 = C273318u.A03(interfaceC76673fl4, 67056);
                    mv4.A04 = C273518x.A00(81983);
                    mv4.A01 = AbstractC93734aB.A0d();
                    mv4.A05 = C273318u.A03(interfaceC76673fl4, 67054);
                    mXy2 = mv4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 331:
                    C1Ae c1AeA0D22 = AbstractC93764aE.A0D(c45u);
                    MV1 mv1 = new MV1();
                    mv1.A00 = c1AeA0D22;
                    InterfaceC76673fl interfaceC76673fl5 = c1AeA0D22.A00.A00;
                    mv1.A05 = C273318u.A03(interfaceC76673fl5, 100503);
                    mv1.A02 = C273518x.A00(98402);
                    mv1.A01 = C273318u.A03(interfaceC76673fl5, 83077);
                    mv1.A03 = C273318u.A03(interfaceC76673fl5, 82161);
                    mv1.A04 = C273518x.A00(81927);
                    mXy2 = mv1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 332:
                    C1Ae c1AeA0D23 = AbstractC93764aE.A0D(c45u);
                    MY7 my7 = new MY7();
                    my7.A01 = c1AeA0D23;
                    InterfaceC76673fl interfaceC76673fl6 = c1AeA0D23.A00.A00;
                    my7.A00 = AbstractC165607oQ.A07(interfaceC76673fl6);
                    my7.A07 = C273518x.A00(16398);
                    my7.A02 = C273518x.A00(16397);
                    my7.A03 = C273318u.A03(interfaceC76673fl6, 68401);
                    my7.A06 = C273318u.A03(interfaceC76673fl6, 65926);
                    my7.A04 = C273518x.A00(67425);
                    my7.A05 = C273518x.A00(67835);
                    mXy2 = my7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 333:
                    return P09.A00(c45u);
                case 334:
                    return new C4VE();
                case 335:
                    C1Ae c1AeA0D24 = AbstractC93764aE.A0D(c45u);
                    MST mst = new MST();
                    mst.A00 = c1AeA0D24;
                    InterfaceC76673fl interfaceC76673fl7 = c1AeA0D24.A00.A00;
                    mst.A01 = C273318u.A03(interfaceC76673fl7, 67054);
                    mst.A02 = C273318u.A03(interfaceC76673fl7, 131406);
                    mXy2 = mst;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 336:
                    C1Ae c1AeA0D25 = AbstractC93764aE.A0D(c45u);
                    C49139NhN c49139NhN = new C49139NhN();
                    c49139NhN.A00 = c1AeA0D25;
                    c49139NhN.A01 = AbstractC165647oU.A0L(c1AeA0D25, 131410);
                    mXy2 = c49139NhN;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 337:
                    return new C49147NhX();
                case 338:
                    C1Ae c1AeA0D26 = AbstractC93764aE.A0D(c45u);
                    MSM msm = new MSM();
                    msm.A01 = c1AeA0D26;
                    msm.A02 = AbstractC165607oQ.A0O();
                    msm.A00 = ECJ.A04(c1AeA0D26);
                    mXy2 = msm;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 339:
                    Context context2 = (Context) obj;
                    C28051Cd c28051Cd = C48076MtD.A05;
                    C24750yX.A0G(context2, 1);
                    FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                    C24750yX.A0G(fbSharedPreferencesA0W, 2);
                    C48076MtD c48076MtD = new C48076MtD();
                    c48076MtD.A01 = context2;
                    c48076MtD.A02 = fbSharedPreferencesA0W;
                    c48076MtD.A00 = context2;
                    mXy2 = c48076MtD;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 340:
                    return new C60992pd();
                case 341:
                    C1Ae c1AeA0D27 = AbstractC93764aE.A0D(c45u);
                    C46411Lzg c46411Lzg = new C46411Lzg();
                    c46411Lzg.A01 = c1AeA0D27;
                    InterfaceC76673fl interfaceC76673fl8 = c1AeA0D27.A00.A00;
                    c46411Lzg.A03 = C273318u.A03(interfaceC76673fl8, 65552);
                    Context contextA09 = ECI.A09(interfaceC76673fl8);
                    c46411Lzg.A00 = contextA09;
                    c46411Lzg.A02 = C27791Ba.A00(contextA09, 131411);
                    mXy2 = c46411Lzg;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 342:
                    return new C48615NCj();
                case 343:
                    return P0H.A00(c45u);
                case 344:
                    return new C53818Qgh();
                case 345:
                    return P0H.A01();
                case 346:
                    return new C3LN();
                case 347:
                    return new C115615cB();
                case 348:
                    return new C3I4();
                case 349:
                    return new NFQ();
                case 350:
                    return new C48266MyJ();
                case 351:
                    return new NOp();
                case 352:
                    return new C47932Mqi();
                case 353:
                    C1BN.A0G(AbstractC272018e.A06(65552));
                    return Executors.newFixedThreadPool(1, new OHZ(C18N.A08(C1CO.A08(), 36594762040936895L)));
                case 354:
                    Nj3 nj3 = new Nj3();
                    AbstractC272018e.A0E(49611);
                    AbstractC272018e.A0E(65947);
                    AbstractC272018e.A0E(668);
                    AbstractC272018e.A0E(98685);
                    nj3.A00 = c45u.BBz();
                    nj3.A01 = new C44858L8u(AbstractC272018e.A06(66026), nj3, 1);
                    mXy2 = nj3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 355:
                    return Executors.newFixedThreadPool(MNR.A00, new ThreadFactoryC50215OHa("ImageTranscode"));
                case 356:
                    return Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors(), new ThreadFactoryC50215OHa("VideoTranscode"));
                case 357:
                    MQK mqk = new MQK();
                    mqk.A00 = c45u.BBz();
                    mqk.A01 = new C44858L8u(AbstractC272018e.A06(66026), mqk, 0);
                    mXy2 = mqk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 358:
                    return AbstractC272018e.A06(131431);
                case 359:
                    return new C47135Mcv();
                case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                    return AbstractC272018e.A06(131433);
                case 361:
                    return new C47233Meg();
                case 362:
                    return AbstractC272018e.A06(131435);
                case 363:
                    return new C47241Meo();
                case 364:
                    return AbstractC272018e.A06(49652);
                case 365:
                    return P0B.A00();
                case 366:
                    return new C48693NKv();
                case 367:
                    FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                    NLa nLa = new NLa();
                    nLa.A03 = fbUserSessionA0A5;
                    Context contextA0D2 = C18N.A0D();
                    nLa.A02 = contextA0D2;
                    nLa.A04 = C273518x.A00(66262);
                    nLa.A05 = C18N.A0L();
                    nLa.A07 = C273318u.A01(contextA0D2, 99053);
                    nLa.A08 = C273518x.A00(16429);
                    nLa.A06 = C273318u.A01(contextA0D2, 101366);
                    mXy2 = nLa;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 368:
                    return new C48035MsV();
                case 369:
                    FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                    MUQ muq = new MUQ();
                    Context contextA00 = FbInjector.A00();
                    FbSharedPreferences fbSharedPreferencesA0W2 = C18P.A0W();
                    ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
                    C30301Nb c30301Nb = (C30301Nb) C272118f.A01(67424);
                    muq.A01 = fbUserSessionA0A6;
                    muq.A00 = contextA00;
                    muq.A03 = fbSharedPreferencesA0W2;
                    AbstractC29061Hl.A02(fbUserSessionA0A6, 163899);
                    muq.A04 = executorService;
                    muq.A02 = c30301Nb;
                    mXy2 = muq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 370:
                    return new C3IO();
                case 371:
                    C46834MRz c46834MRz = new C46834MRz();
                    c46834MRz.A00 = (C46926MWp) AbstractC272018e.A06(131531);
                    c46834MRz.A01 = AbstractC36439HSu.A0Q();
                    c46834MRz.A02 = c45u.BBz();
                    mXy2 = c46834MRz;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 372:
                    C48975NeM c48975NeM = new C48975NeM();
                    c48975NeM.A02 = (C60002nv) AbstractC272018e.A06(82006);
                    c48975NeM.A01 = (C46839MSe) AbstractC272018e.A06(131971);
                    c48975NeM.A00 = c45u.BBz();
                    mXy2 = c48975NeM;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 373:
                    return new C47920MqV();
                case 374:
                    return C58527TKy.A00();
                case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                    C46866MTq c46866MTq = new C46866MTq();
                    c46866MTq.A00 = ECH.A03();
                    c46866MTq.A01 = AbstractC36439HSu.A0Q();
                    c46866MTq.A03 = (C47307Mfu) C272118f.A01(131448);
                    c46866MTq.A02 = c45u.BBz();
                    mXy2 = c46866MTq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 376:
                    return new C47307Mfu();
                case 377:
                    return new NFH();
                case 378:
                    Context contextA0C4 = AbstractC165647oU.A0C(obj);
                    ND5 nd5 = new ND5();
                    nd5.A00 = contextA0C4;
                    nd5.A01 = new C41886Jr7(contextA0C4, null);
                    mXy2 = nd5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 379:
                    C1Ae c1AeA0D28 = AbstractC93764aE.A0D(c45u);
                    MX2 mx2 = new MX2();
                    mx2.A00 = c1AeA0D28;
                    mx2.A01 = C273518x.A00(65777);
                    C273318u.A03(c1AeA0D28.A00.A00, 115436);
                    mXy2 = mx2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 380:
                    Context contextA002 = FbInjector.A00();
                    C2VJ c2vj = (C2VJ) C28231Dh.A01((Context) AbstractC272018e.A06(66026), 68519);
                    C27801Bb c27801BbA0U = ECF.A0U((Context) AbstractC272018e.A06(66026), 132183);
                    C46868MTs c46868MTs = new C46868MTs();
                    c46868MTs.A00 = contextA002.getResources();
                    c46868MTs.A03 = c2vj;
                    c46868MTs.A02 = (MPF) c27801BbA0U.get();
                    c46868MTs.A01 = c45u.BBz();
                    mXy2 = c46868MTs;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 381:
                    return new NCn();
                case 382:
                    return new NCm();
                case 383:
                    return new C48609NCd();
                case 384:
                    return new C48610NCe();
                case 385:
                    FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                    C80373oC c80373oC = new C80373oC();
                    c80373oC.A00 = fbUserSessionA0A7;
                    c80373oC.A03 = new C49571Nqm(c80373oC);
                    c80373oC.A01 = C273518x.A00(100111);
                    c80373oC.A02 = C273518x.A00(67043);
                    mXy2 = c80373oC;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 386:
                    return new C46221Lu6();
                case 387:
                    return new NCH();
                case 388:
                    return new C48027MsL();
                case 389:
                    return new C47749MnY();
                case 390:
                    return new LoggedInUserCrypto.AuthListener();
                case 391:
                    return new C49281NlH();
                case 392:
                    FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                    TS7 ts7 = new TS7();
                    ts7.A00 = fbUserSessionA0A8;
                    ts7.A01 = AbstractC29061Hl.A02(fbUserSessionA0A8, 16585);
                    ts7.A05 = AnonymousClass016.A01(new C29674DwT(ts7, 4));
                    ts7.A06 = AnonymousClass016.A00(C0RG.A01, new C29674DwT(ts7, 5));
                    mXy2 = ts7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 393:
                    FbUserSession fbUserSessionA0A9 = AbstractC93764aE.A0A(obj);
                    C46766MOy c46766MOy = new C46766MOy();
                    c46766MOy.A00 = fbUserSessionA0A9;
                    mXy2 = c46766MOy;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 394:
                    return new C47212MeL();
                case 395:
                    return new C3OF();
                case 396:
                    return new L8F();
                case 397:
                    return new L8O((Context) obj);
                case 398:
                    return new FBReliableMediaMonitor();
                case 399:
                    return new C48367N0k();
                case 400:
                    return new AcraCriticalDataController();
                case 401:
                    return N1A.A00(c45u);
                case 402:
                    return new C47786MoE();
                case 403:
                    return new NotificationChannelsManager();
                case 404:
                    return new AccountSwitchPerfLogger();
                case 405:
                    return new C103804tJ();
                case 406:
                    return new C48390N2d();
                case 407:
                    return new C48241Mxi();
                case 408:
                    C1Ae c1AeA0D29 = AbstractC93764aE.A0D(c45u);
                    InterfaceC76673fl interfaceC76673fl9 = c1AeA0D29.A00.A00;
                    Context contextA07 = AbstractC165607oQ.A07(interfaceC76673fl9);
                    C02P c02p = (C02P) AbstractC93734aB.A11();
                    C44818L6z c44818L6z = new C44818L6z(c1AeA0D29, 21);
                    AccountManager accountManager = (AccountManager) AbstractC93744aC.A0c(AbstractC165607oQ.A07(interfaceC76673fl9), 1, 132498);
                    C1DI c1di = (C1DI) C272118f.A01(131484);
                    C4BJ c4bj = (C4BJ) C272118f.A01(66262);
                    C273418w c273418wA002 = C273518x.A00(16433);
                    C24750yX.A0G(contextA07, 1);
                    AbstractC22363AkO.A0u(2, c02p, accountManager, c1di, c4bj);
                    C5H2 c5h2 = new C5H2();
                    c5h2.A01 = contextA07;
                    c5h2.A04 = c02p;
                    c5h2.A06 = c44818L6z;
                    c5h2.A00 = accountManager;
                    c5h2.A03 = c1di;
                    c5h2.A02 = c4bj;
                    c5h2.A05 = c273418wA002;
                    mXy2 = c5h2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 409:
                    C1Ae c1AeA0D30 = AbstractC93764aE.A0D(c45u);
                    InterfaceC76673fl interfaceC76673fl10 = c1AeA0D30.A00.A00;
                    LGW lgw = new LGW(AbstractC165607oQ.A07(interfaceC76673fl10));
                    lgw.A01 = c1AeA0D30;
                    Context contextA072 = AbstractC165607oQ.A07(interfaceC76673fl10);
                    C44818L6z c44818L6z2 = new C44818L6z(contextA072, 20);
                    C5H2 c5h22 = (C5H2) C273318u.A05(contextA072, 131480);
                    ExecutorService executorServiceA19 = ECI.A19();
                    lgw.A00 = contextA072;
                    lgw.A04 = c44818L6z2;
                    lgw.A02 = c5h22;
                    lgw.A03 = executorServiceA19;
                    mXy2 = lgw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 410:
                    return new C48034MsU();
                case 411:
                    return new C47651Mlw();
                case 412:
                    return new C1DI();
                case 413:
                    C1Ae c1AeA0D31 = AbstractC93764aE.A0D(c45u);
                    C46955MXx c46955MXx = new C46955MXx();
                    c46955MXx.A01 = c1AeA0D31;
                    InterfaceC76673fl interfaceC76673fl11 = c1AeA0D31.A00.A00;
                    c46955MXx.A02 = C273318u.A03(interfaceC76673fl11, 131245);
                    c46955MXx.A00 = C18N.A0D();
                    c46955MXx.A05 = C273318u.A03(interfaceC76673fl11, 49589);
                    c46955MXx.A03 = AbstractC44810L6p.A0I();
                    c46955MXx.A04 = AbstractC165607oQ.A0O();
                    mXy2 = c46955MXx;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 414:
                    return new C47161MdQ();
                case 415:
                    return new C47162MdR();
                case 416:
                    return new C48375N0t();
                case 417:
                    return new C105064wO();
                case 418:
                    return new C47917MqS();
                case 419:
                    return new AttributionUriMapper();
                case 420:
                    C48411N3u c48411N3u = new C48411N3u();
                    c48411N3u.A09 = AbstractC36436HSr.A0X();
                    c48411N3u.A03 = ECF.A0W(null, 131473);
                    c48411N3u.A04 = AbstractC44811L6q.A0C();
                    c48411N3u.A0A = ECF.A0W(null, 16441);
                    c48411N3u.A0B = C271818c.A00(16423);
                    c48411N3u.A05 = C271818c.A00(16407);
                    c48411N3u.A08 = C271818c.A00(131493);
                    c48411N3u.A06 = ECF.A0W(null, 101392);
                    Context contextA0A = ECF.A0A(null);
                    c48411N3u.A00 = contextA0A;
                    c48411N3u.A07 = ECF.A0U(contextA0A, 131479);
                    c48411N3u.A02 = C271818c.A00(131476);
                    c48411N3u.A01 = ECF.A0W(null, 101383);
                    c48411N3u.A0C = c45u.BBz();
                    mXy2 = c48411N3u;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 421:
                    return new C84003vK();
                case 422:
                    return new C3I5();
                case 423:
                    return new C29081Hn();
                case 424:
                    return new C29071Hm((FbUserSession) obj);
                case 425:
                    return new C676835d();
                case 426:
                    return new C47852MpN();
                case 427:
                    return new C104854vj();
                case 428:
                    return new NLW();
                case 429:
                    return new C49020Nf8();
                case 430:
                    return new C47764Mno();
                case 431:
                    return new C48593NBj();
                case 432:
                    return new C48104Mtn();
                case 433:
                    MRW mrw = new MRW();
                    mrw.A00 = AbstractC44811L6q.A0D();
                    mrw.A01 = c45u.BBz();
                    mXy2 = mrw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 434:
                    FbUserSession fbUserSessionA0A10 = AbstractC93764aE.A0A(obj);
                    MSP msp = new MSP();
                    msp.A01 = fbUserSessionA0A10;
                    msp.A00 = FbInjector.A00();
                    msp.A02 = AbstractC22354AkF.A0A();
                    mXy2 = msp;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 435:
                    return new C48340Mzb();
                case 436:
                    return new SemColdStartLogger();
                case 437:
                    return C58519TKp.A00();
                case 438:
                    return C41591Jk7.A00();
                case 439:
                    return TCA.A00(c45u);
                case 440:
                    Nj5 nj5 = new Nj5();
                    nj5.A01 = ECG.A0F(132849);
                    nj5.A00 = ECG.A0B();
                    nj5.A02 = c45u.BBz();
                    mXy2 = nj5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 441:
                    return new C48687NKk();
                case 442:
                    C46843MSl c46843MSl = new C46843MSl();
                    c46843MSl.A00 = ECG.A0F(66026);
                    c46843MSl.A01 = ECK.A0N();
                    c46843MSl.A02 = c45u.BBz();
                    mXy2 = c46843MSl;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 443:
                    return new C49141NhQ();
                case 444:
                    return new NhR();
                case 445:
                    C1Ae c1AeA0D32 = AbstractC93764aE.A0D(c45u);
                    C49138NhM c49138NhM = new C49138NhM();
                    c49138NhM.A00 = c1AeA0D32;
                    c49138NhM.A01 = AbstractC165647oU.A0L(c1AeA0D32, 131520);
                    mXy2 = c49138NhM;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 446:
                    C1Ae c1AeA0D33 = AbstractC93764aE.A0D(c45u);
                    C49140NhP c49140NhP = new C49140NhP();
                    c49140NhP.A03 = c1AeA0D33;
                    InterfaceC76673fl interfaceC76673fl12 = c1AeA0D33.A00.A00;
                    Context contextA073 = AbstractC165607oQ.A07(interfaceC76673fl12);
                    c49140NhP.A00 = contextA073;
                    c49140NhP.A05 = C273318u.A01(contextA073, 131520);
                    c49140NhP.A06 = AbstractC22354AkF.A09();
                    c49140NhP.A04 = C273518x.A00(131519);
                    c49140NhP.A02 = (HTL) AbstractC272018e.A09(interfaceC76673fl12, 405);
                    mXy2 = c49140NhP;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                case 447:
                    return new C49149NhZ();
                case 448:
                    C1Ae c1AeA0D34 = AbstractC93764aE.A0D(c45u);
                    MXC mxc = new MXC();
                    mxc.A00 = c1AeA0D34;
                    mxc.A02 = AbstractC165607oQ.A0O();
                    mxc.A01 = AbstractC165647oU.A0L(c1AeA0D34, 66026);
                    mXy2 = mxc;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mXy2;
                default:
                    return A03(i, i2, c45u, obj);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A05(int i, int i2, C45U c45u, Object obj) {
        LinkedHashMap linkedHashMapA10;
        String strBGH;
        C46751MOf c46751MOf;
        switch (i) {
            case 0:
                C24750yX.A0G(obj, 1);
                C46751MOf c46751MOf2 = new C46751MOf();
                c46751MOf2.A00 = C1CO.A08();
                c46751MOf = c46751MOf2;
                break;
            case 5:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                MY6 my6 = new MY6();
                my6.A01 = c1AeA0D;
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                my6.A06 = C273318u.A03(interfaceC76673fl, 65552);
                my6.A03 = C273518x.A00(16413);
                my6.A00 = C18N.A0D();
                my6.A05 = AbstractC165607oQ.A0L();
                my6.A02 = C273318u.A03(interfaceC76673fl, 67992);
                my6.A04 = C273318u.A03(interfaceC76673fl, 131777);
                c46751MOf = my6;
                break;
            case 9:
                return new C3GG();
            case 10:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                C110175Ei c110175Ei = new C110175Ei();
                c110175Ei.A00 = fbUserSessionA0A;
                c110175Ei.A05 = C273518x.A00(101382);
                c110175Ei.A03 = C273518x.A00(131730);
                c110175Ei.A04 = C273518x.A00(16587);
                Context contextA00 = FbInjector.A00();
                c110175Ei.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 100363);
                c110175Ei.A02 = AbstractC29061Hl.A02(fbUserSessionA0A, 100364);
                c110175Ei.A06 = contextA00.getDatabasePath("threads_db2").getPath();
                AbstractC29061Hl.A02(fbUserSessionA0A, 98845);
                c46751MOf = c110175Ei;
                break;
            case 12:
                return new N1R();
            case 45:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                C46861MTk c46861MTk = new C46861MTk();
                c46861MTk.A00 = contextA0C;
                c46861MTk.A01 = C273518x.A00(100027);
                c46861MTk.A03 = AbstractC22354AkF.A09();
                c46861MTk.A02 = C273518x.A00(131200);
                c46751MOf = c46861MTk;
                break;
            case 52:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                TVh tVh = new TVh();
                tVh.A00 = fbUserSessionA0A2;
                tVh.A01 = AbstractC93734aB.A0d();
                tVh.A02 = C18N.A0L();
                tVh.A03 = C273518x.A00(83197);
                tVh.A04 = ECF.A0a();
                tVh.A05 = C273318u.A00(67220);
                c46751MOf = tVh;
                break;
            case 53:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                CZS czs = new CZS();
                czs.A00 = c1AeA0D2;
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D2.A00.A00;
                C273318u.A03(interfaceC76673fl2, 65552);
                czs.A01 = C18N.A0L();
                czs.A04 = C273318u.A03(interfaceC76673fl2, 67220);
                czs.A03 = C273518x.A00(67421);
                czs.A02 = C273318u.A03(interfaceC76673fl2, 82130);
                c46751MOf = czs;
                break;
            case 54:
                return new C22K((FbUserSession) obj);
            case 76:
                return new QPTooltipImpl();
            case 77:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession, 1);
                C49615NrU c49615NrU = new C49615NrU();
                c49615NrU.A00 = fbUserSession;
                c49615NrU.A01 = C18N.A0L();
                c49615NrU.A03 = C1DM.A6u.A06("threadCapabilitiesGraphqlHistory");
                C273418w c273418wA00 = C273518x.A00(68236);
                c49615NrU.A02 = c273418wA00;
                C273418w.A0G(c273418wA00);
                if (!C18N.A1X(AbstractC93734aB.A0o(c49615NrU.A00, 0), 72341392592214912L) || (strBGH = C273418w.A0B(c49615NrU.A01).BGH(c49615NrU.A03)) == null) {
                    linkedHashMapA10 = C18N.A10();
                } else {
                    try {
                        C5I5 c5i5 = C5I4.A03;
                        C5IV c5iv = C5IV.A01;
                        Set setEntrySet = ((Map) c5i5.A00(strBGH, new C111075It(c5iv, c5iv))).entrySet();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it);
                            ThreadKey threadKeyA0Q = ThreadKey.A0Q(AnonymousClass001.A0j(entryA13), true);
                            C5I4 c5i4 = AbstractC47506MjG.A00;
                            String strA0i = AnonymousClass001.A0i(entryA13);
                            C24750yX.A0G(strA0i, 0);
                            C5I4 c5i42 = AbstractC47506MjG.A00;
                            C47R[] c47rArr = ThreadKeyCapabilitiesGraphQLState.A02;
                            ThreadKeyCapabilitiesGraphQLState threadKeyCapabilitiesGraphQLState = (ThreadKeyCapabilitiesGraphQLState) c5i42.A00(strA0i, OIS.A00);
                            if (threadKeyA0Q != null && threadKeyCapabilitiesGraphQLState != null) {
                                AbstractC22356AkH.A1V(threadKeyA0Q, threadKeyCapabilitiesGraphQLState, arrayListA0t);
                            }
                        }
                        int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayListA0t, 10));
                        if (iA00 < 16) {
                            iA00 = 16;
                        }
                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            C03R c03rA12 = AbstractC22353AkE.A12(it2);
                            linkedHashMapA0s.put(c03rA12.first, c03rA12.second);
                        }
                        linkedHashMapA10 = C05A.A04(linkedHashMapA0s);
                    } catch (Exception e) {
                        e.getMessage();
                        linkedHashMapA10 = C18N.A10();
                    }
                }
                c49615NrU.A04 = linkedHashMapA10;
                c46751MOf = c49615NrU;
                break;
            case 119:
                return new NPT();
            case 142:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                C28061Ce c28061Ce = N02.A04;
                C24750yX.A0G(fbUserSession2, 1);
                N02 n02 = new N02();
                n02.A00 = fbUserSession2;
                n02.A02 = C18N.A0L();
                n02.A01 = AbstractC93734aB.A0d();
                c46751MOf = n02;
                break;
            case 147:
                return new C49664Nsy();
            case 149:
                return new C104554v5();
            case 161:
                return new C105614xb();
            case 162:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                C46797MQj c46797MQj = new C46797MQj();
                c46797MQj.A00 = contextA0C2;
                c46797MQj.A01 = (MXX) C28231Dh.A01(contextA0C2, 132784);
                c46751MOf = c46797MQj;
                break;
            case 163:
                return new C47843MpE();
            case 212:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                C48101Mti c48101Mti = new C48101Mti();
                c48101Mti.A00 = fbUserSessionA0A3;
                c48101Mti.A01 = AbstractC165607oQ.A0K();
                c48101Mti.A02 = C18N.A10();
                c48101Mti.A03 = AbstractC165607oQ.A1B();
                c46751MOf = c48101Mti;
                break;
            case 213:
                return new C47757Mng();
            case 214:
                return AbstractC272018e.A05(131285);
            case 215:
                return new NKa();
            case 216:
                return new NEV();
            case 217:
                return new C70383Kt();
            case 218:
                return new C3Hj();
            case 219:
            case 220:
            case 221:
                return C272118f.A01(148483);
            case 222:
                return C272118f.A01(131295);
            case 223:
                return new C47165MdV();
            default:
                return A04(i, i2, c45u, obj);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46751MOf;
    }

    public static Object A06(int i, C45U c45u, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i2;
        String str;
        Object obj2;
        int i3 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i3) {
            case 1:
                i2 = 49269;
                return C272118f.A01(i2);
            case 2:
                return new C49798Nzb();
            case 3:
                i2 = 131327;
                return C272118f.A01(i2);
            case 4:
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C271818c c271818c = new C271818c(131090);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                if (mobileConfigUnsafeContext.Ac4(2342160754452476759L)) {
                    if (((FbUserSessionImpl) fbUserSessionA06).A04) {
                        if (!((C4MQ) c271818c.get()).Ac4(18303170635641522L)) {
                            str = "Session-less policy Zone is disabled. No-op Zone is returned";
                        }
                        return new NyE(new NLR(new C47339MgS(), AnonymousClass016.A01(new C22464Am4(C273318u.A00(66216), 33)), AnonymousClass016.A01(new C22464Am4(C273518x.A00(131128), 34)), C18N.A03((C4MQ) c271818c.get(), 18584645612409617L)));
                    }
                    if (!mobileConfigUnsafeContext.Ac4(36317204072968343L)) {
                        str = "Policy Zone is disabled. No-op Zone is returned";
                    }
                    return new NyE(new NLR(new C47339MgS(), AnonymousClass016.A01(new C22464Am4(C273318u.A00(66216), 33)), AnonymousClass016.A01(new C22464Am4(C273518x.A00(131128), 34)), C18N.A03((C4MQ) c271818c.get(), 18584645612409617L)));
                }
                str = "Fury is disabled. No-op Zone is returned";
                C18960nH.A0F("ZoneModule", str);
                return C130936Dx.A00;
            case 5:
            case 9:
            case 10:
            case 12:
            case 45:
            case 52:
            case 53:
            case 54:
            case 76:
            case 77:
            case 119:
            default:
                return A07(obj, c45u, i3, i);
            case 6:
                return new C4CN() { // from class: X.1Hc
                    {
                        C273518x.A00(131442);
                        C28051Cd c28051Cd = C1DM.A3a;
                    }

                    @Override // p000X.C4CN
                    public /* bridge */ /* synthetic */ void A00(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd, Object obj3) {
                        ExecutorService executorService;
                        Runnable lwz;
                        InterfaceC90984Mo interfaceC90984MoCjs;
                        C3IO c3io = (C3IO) obj3;
                        C18P.A1I(c28051Cd, c3io);
                        C28051Cd c28051Cd2 = C1DM.A4D;
                        final ThreadKey threadKeyA00 = C5S3.A00(c28051Cd);
                        if (threadKeyA00 != null) {
                            if (ThreadKey.A0u(threadKeyA00)) {
                                return;
                            }
                            if (C273418w.A0D(c3io.A02) != C02P.A0X) {
                                interfaceC90984MoCjs = InterfaceC90984Mo.A01;
                            } else {
                                InterfaceC90234Iy interfaceC90234Iy2 = c3io.A00;
                                Parcelable.Creator creator = ViewerContext.CREATOR;
                                C1B5 c1b5 = new C1B5();
                                c1b5.A0A = true;
                                c1b5.A05 = String.valueOf(threadKeyA00.A05);
                                c1b5.A01 = "";
                                ViewerContext viewerContextA00 = c1b5.A00();
                                C24750yX.A0C(viewerContextA00);
                                interfaceC90984MoCjs = interfaceC90234Iy2.Cjs(viewerContextA00);
                            }
                            try {
                                final MUQ muq = (MUQ) c3io.A04.get();
                                muq.A04.execute(new Runnable() { // from class: X.3Y9
                                    public static final String __redex_internal_original_name = "ThreadNotificationPrefsSyncUtil$synchronizeAfterClientChange$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                    }
                                });
                                interfaceC90984MoCjs.close();
                                return;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(interfaceC90984MoCjs, th);
                                    throw th2;
                                }
                            }
                        }
                        if (c28051Cd.equals(C18P.A1P(98344) ? C1DM.A3O : C1DM.A3I)) {
                            boolean zA1P = C18P.A1P(98344);
                            C100874nQ c100874nQ = c3io.A03;
                            executorService = c100874nQ.A02;
                            lwz = zA1P ? new LWY(c100874nQ) : new LWX(c100874nQ);
                        } else {
                            if (!c28051Cd.equals(C1DM.A3A)) {
                                C28051Cd c28051Cd3 = C1DM.A3P;
                                if (c28051Cd.equals(c28051Cd3)) {
                                    FbUserSession fbUserSession2 = C19p.A07;
                                    FbUserSession fbUserSessionA062 = C1BN.A06(c3io.A00);
                                    G41 g41 = (G41) C273418w.A0D(c3io.A01);
                                    C24750yX.A0G(fbUserSessionA062, 0);
                                    MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSessionA062, 81924);
                                    long jA06 = C18O.A06(C273418w.A0B(g41.A03), c28051Cd3);
                                    C71953Sg c71953Sg = new C71953Sg(1);
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c71953Sg);
                                    if (interfaceExecutorC879147rA0P.CtE(new C56245Ryu(12, jA06, mailboxFeature, mailboxFutureImplA06))) {
                                        return;
                                    }
                                    mailboxFutureImplA06.cancel(false);
                                    return;
                                }
                                return;
                            }
                            C100874nQ c100874nQ2 = c3io.A03;
                            executorService = c100874nQ2.A02;
                            lwz = new LWZ(c100874nQ2);
                        }
                        executorService.execute(lwz);
                    }
                };
            case 7:
                return new C29051Hk();
            case 8:
                return new L89();
            case 11:
                return new C474526t();
            case 13:
                return new L9F((Context) obj);
            case 14:
            case 15:
            case 16:
                return new C27631Aj();
            case 17:
                InterfaceC88754Bt interfaceC88754Bt = (InterfaceC88754Bt) C272118f.A01(65775);
                C24750yX.A0G(interfaceC88754Bt, 1);
                return new C28281Dm(interfaceC88754Bt);
            case 18:
                InterfaceC88754Bt interfaceC88754Bt2 = (InterfaceC88754Bt) C272118f.A01(16392);
                C24750yX.A0G(interfaceC88754Bt2, 1);
                return new C1Ed(interfaceC88754Bt2);
            case 19:
                InterfaceC88754Bt interfaceC88754Bt3 = (InterfaceC88754Bt) C272118f.A01(16391);
                C24750yX.A0G(interfaceC88754Bt3, 1);
                return new C1DN(interfaceC88754Bt3);
            case 20:
                return new C51N();
            case 21:
                return new C106174yr();
            case 22:
                i2 = 131096;
                return C272118f.A01(i2);
            case 23:
                return new C1D4();
            case 24:
                return new C94884cN();
            case 25:
                return AbstractC272018e.A05(131095);
            case 26:
                return new C58342jQ();
            case 27:
                return new C59882nj((FbUserSession) obj);
            case 28:
                return new C58452jb((FbUserSession) obj);
            case 29:
                return new C58392jV();
            case 30:
                return new C58352jR(true);
            case 31:
                return new C58422jY((FbUserSession) obj);
            case 32:
                return new C45X() { // from class: X.43C
                    public final C273418w A00 = C273518x.A00(131098);

                    @Override // p000X.C45X
                    public String BEC() {
                        return "UpgradeInterstitialOnAppUpgrade";
                    }

                    @Override // p000X.C45X
                    public void init() {
                        int iA03 = C0DX.A03(953107693);
                        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA002);
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        ((C58342jQ) this.A00.A00.get()).A0a(C1BN.A06(interfaceC90234Iy2));
                        C0DX.A09(124674534, iA03);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new C26Y();
            case 34:
                return new C119125jD();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C121175nK();
            case 36:
                return new C121215nP();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new C121275nV();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C121205nN((FbUserSession) obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new C121385ng();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C121235nR();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C121395nh();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C121255nT();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C121265nU();
            case 44:
                return new C121245nS();
            case 46:
                return new C135316Wb();
            case 47:
                return new InterfaceC93454Zf() { // from class: X.4zY
                    public static final String __redex_internal_original_name = "UpdateMonitoringPathConditionalWorkerInfo";
                    public final C273418w A00 = C273518x.A00(131091);
                    public final InterfaceC12750aj A01 = new InterfaceC12750aj() { // from class: X.4zZ
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return AbstractC272018e.A05(131728);
                        }
                    };

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession2) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return null;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession2) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession2) {
                        return C18N.A1X(AbstractC93744aC.A0L(this.A00), 36311109514496777L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new C29541Jv();
            case 49:
                return new C29551Jw();
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new C95934eS((FbUserSession) obj);
            case 51:
                return new C48650NEo();
            case 55:
                AssetManager assets = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getAssets();
                byte[] bArrA04 = C1ZM.A04(assets, "params_map_v4_u0.txt");
                if (bArrA04 == null) {
                    bArrA04 = C1ZM.A04(assets, AbstractC10760Rg.A0k("params_map", "", ".txt"));
                }
                C32341Zl c32341Zl = new C32341Zl();
                c32341Zl.A0B = true;
                c32341Zl.A06(bArrA04, 2);
                int i4 = c32341Zl.A02.A04;
                int[] iArr = c32341Zl.A0D;
                if (iArr == null) {
                    iArr = new int[0];
                }
                C1ZF c1zf = new C1ZF();
                c1zf.A00 = i4;
                c1zf.A01 = iArr;
                return c1zf;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return AbstractC25100zr.A00;
            case 57:
                ActivityManager activityManager = (ActivityManager) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131196);
                C24750yX.A0G(activityManager, 0);
                obj2 = AbstractC86083zb.A00;
                if (obj2 == null) {
                    C86093zc c86093zc = new C86093zc(activityManager);
                    AbstractC86083zb.A00 = c86093zc;
                    return c86093zc;
                }
                return obj2;
            case 58:
                return new InterfaceC93454Zf() { // from class: X.4yd
                    public static final String __redex_internal_original_name = "FBAppsCaskConditionalWorkerInfo";
                    public final InterfaceC12750aj A00 = new InterfaceC12750aj() { // from class: X.4ye
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return AbstractC272018e.A05(131849);
                        }
                    };

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession2) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(881081412356415L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession2) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession2) {
                        return true;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 59:
                return new FBCask();
            case 60:
                return new C2OZ();
            case 61:
                return new C103254sC();
            case 62:
                return new C50732Lk();
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new C1HD();
            case 64:
                i2 = 131131;
                return C272118f.A01(i2);
            case 65:
                return new Random();
            case 66:
                return new C106664zg();
            case 67:
                return new AnonymousClass516();
            case 68:
                obj2 = C02S.A07;
                if (obj2 == null) {
                    AbstractC056702i.A00();
                    throw AnonymousClass001.A0P("Application did not provide its own FbAppType");
                }
                return obj2;
            case 69:
                return ((C02S) C272118f.A01(131140)).A02;
            case 70:
            case 73:
                return false;
            case 71:
                return ((C02S) C272118f.A01(131140)).A00;
            case 72:
                i2 = 131140;
                return C272118f.A01(i2);
            case 74:
                return new C6UZ();
            case 75:
                C271918d c271918d = new C271918d(131920);
                C1Ed c1EdA06 = C1CO.A06();
                if (!AbstractC112465Ov.A00) {
                    AbstractC112465Ov.A01 = c1EdA06.Ac4(18305120550796669L);
                    AbstractC112465Ov.A00 = true;
                }
                if (!AbstractC112465Ov.A01) {
                    C5Ow c5Ow = (C5Ow) c271918d.get();
                    C24750yX.A0G(c5Ow, 0);
                    return c5Ow.A00(597024465);
                }
                C50722Lj c50722Lj = (C50722Lj) C272118f.A01(67578);
                C24750yX.A0G(c50722Lj, 0);
                Context contextA002 = FbInjector.A00();
                C24750yX.A0C(contextA002);
                final FileStash fileStashA09 = c50722Lj.A09(AbstractC35491g3.A01((InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552)), 1691298673);
                final C49002Eb c49002Eb = new C49002Eb(((C2EZ) C272118f.A01(16768)).A00("audio_file"));
                return new InterfaceC76643fi(c49002Eb, fileStashA09) { // from class: X.3O7
                    public final InterfaceC90494Kf A00;
                    public final FileStash A01;

                    {
                        C24750yX.A0G(fileStashA09, 1);
                        this.A01 = fileStashA09;
                        this.A00 = c49002Eb;
                    }

                    private final boolean A00(InterfaceC90034Hy interfaceC90034Hy) {
                        ArrayList arrayListA01 = AbstractC54102b9.A01(interfaceC90034Hy);
                        if (!(arrayListA01 instanceof Collection) || !arrayListA01.isEmpty()) {
                            Iterator it = arrayListA01.iterator();
                            while (it.hasNext()) {
                                if (this.A01.hasKey(AnonymousClass001.A0h(it))) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }

                    @Override // p000X.InterfaceC76643fi
                    public void AFG() {
                        this.A01.removeAll();
                        this.A00.Bua();
                    }

                    @Override // p000X.InterfaceC76643fi
                    public long AFk() {
                        return 0L;
                    }

                    @Override // p000X.InterfaceC76643fi
                    public String B0B(InterfaceC90034Hy interfaceC90034Hy) {
                        return null;
                    }

                    @Override // p000X.InterfaceC76643fi
                    public InterfaceC76133eY BAh(InterfaceC90034Hy interfaceC90034Hy) {
                        C24750yX.A0G(interfaceC90034Hy, 0);
                        ArrayList arrayListA01 = AbstractC54102b9.A01(interfaceC90034Hy);
                        C54112bA c54112bAA00 = C54112bA.A00();
                        c54112bAA00.A01 = interfaceC90034Hy;
                        Iterator it = arrayListA01.iterator();
                        while (it.hasNext()) {
                            File file = this.A01.getFile(AnonymousClass001.A0h(it));
                            if (file != null && file.exists()) {
                                this.A00.C8U(c54112bAA00);
                                return new C114045Wp(file);
                            }
                        }
                        this.A00.CFY(c54112bAA00);
                        return null;
                    }

                    @Override // p000X.InterfaceC76643fi
                    public long BEF() {
                        return this.A01.getSizeBytes();
                    }

                    @Override // p000X.InterfaceC76643fi
                    public boolean BRV(InterfaceC90034Hy interfaceC90034Hy) {
                        C24750yX.A0G(interfaceC90034Hy, 0);
                        return A00(interfaceC90034Hy);
                    }

                    @Override // p000X.InterfaceC76643fi
                    public boolean BRW(InterfaceC90034Hy interfaceC90034Hy) {
                        return A00(interfaceC90034Hy);
                    }

                    @Override // p000X.InterfaceC76643fi
                    public InterfaceC76133eY BUE(InterfaceC90034Hy interfaceC90034Hy, InterfaceC75553dF interfaceC75553dF) throws IOException {
                        String strA00 = AbstractC54102b9.A00(interfaceC90034Hy);
                        C54112bA c54112bAA00 = C54112bA.A00();
                        c54112bAA00.A01 = interfaceC90034Hy;
                        InterfaceC90494Kf interfaceC90494Kf = this.A00;
                        interfaceC90494Kf.Cez(c54112bAA00);
                        try {
                            interfaceC75553dF.DM5(this.A01.write(strA00));
                            interfaceC90494Kf.Cf3(c54112bAA00);
                            return null;
                        } catch (IOException e) {
                            c54112bAA00.A02 = e;
                            interfaceC90494Kf.Cf0(c54112bAA00);
                            throw e;
                        }
                    }

                    @Override // p000X.InterfaceC76643fi
                    public void Cnz(InterfaceC90034Hy interfaceC90034Hy) {
                        Iterator it = AbstractC54102b9.A01(interfaceC90034Hy).iterator();
                        while (it.hasNext()) {
                            this.A01.remove(AnonymousClass001.A0h(it));
                        }
                        AbstractC54102b9.A00(interfaceC90034Hy);
                        C54112bA c54112bAA00 = C54112bA.A00();
                        c54112bAA00.A01 = interfaceC90034Hy;
                        c54112bAA00.A03 = C0RG.A0C;
                        this.A00.C3k(c54112bAA00);
                    }

                    @Override // p000X.InterfaceC76643fi
                    public void D1M(InterfaceC90034Hy interfaceC90034Hy, String str2) {
                    }

                    @Override // p000X.InterfaceC76653fj
                    public void trimToMinimum() {
                    }

                    @Override // p000X.InterfaceC76653fj
                    public void trimToNothing() {
                    }
                };
            case 78:
                return new InterfaceC93454Zf() { // from class: X.4zU
                    public static final String __redex_internal_original_name = "ChatHeadsSettingsStatusConditionalWorkerInfo";
                    public final C273418w A00 = C273518x.A00(131141);
                    public final InterfaceC12750aj A01 = new InterfaceC12750aj() { // from class: X.4zV
                        @Override // p000X.InterfaceC12750aj
                        public /* bridge */ /* synthetic */ Object get() {
                            return AbstractC272018e.A05(131974);
                        }
                    };

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession2) {
                        C24750yX.A0G(fbUserSession2, 0);
                        return ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594701910084019L) * 3600000;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(3719985438017145L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession2) {
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        c106094yj.A01.A00 = C0RG.A0N;
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        return c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession2) {
                        C24750yX.A0G(fbUserSession2, 0);
                        return this.A00.A00.get() == C02P.A0Q && ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36594701910084019L) > 0;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 79:
                return new C44851L8l(c45u);
            case 80:
                return new C5JC();
            case 81:
                return new C5JD();
            case 82:
                return new C4G1() { // from class: X.1Z4
                    public static final C28051Cd A00;
                    public static final C28051Cd A01;

                    static {
                        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("messenger/");
                        C24750yX.A0C(c4jcA06);
                        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
                        A01 = c28051Cd;
                        C4JC c4jcA062 = c28051Cd.A06("fcm/");
                        C24750yX.A0C(c4jcA062);
                        A00 = (C28051Cd) c4jcA062;
                    }

                    {
                        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FCM;
                    }

                    @Override // p000X.C4G1
                    public C28051Cd A00() {
                        return A00;
                    }
                };
            case 83:
                return new C44857L8t();
            case 84:
                i2 = 131153;
                return C272118f.A01(i2);
            case 85:
                return new L8V();
            case 86:
                return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C19q("ErrorReportingThread-", 10));
            case 87:
                return new C1KD();
            case 88:
                return C17980lP.A00;
            case 89:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                return new C1NV((MsysMultiCacheAdapter) C1C7.A03(null, anonymousClass473, 16580), new C1NV((AbstractC89044Df) C1C7.A03(null, anonymousClass473, 16578), new C1NU()));
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new C1NV((AbstractC89044Df) C1C7.A03(null, (AnonymousClass473) obj, 16575), new C1NU());
            case 91:
                return C272118f.A01(131141) == C02P.A0Q ? EnumC275419y.A08 : EnumC275419y.A04;
            case 92:
                return C1C7.A03(null, (AnonymousClass473) obj, 131162);
            case 93:
                return new L9G();
            case 94:
                return new C44849L8j();
            case 95:
                return new L9H();
            case 96:
                PhoneNumberUtil phoneNumberUtil = PhoneNumberUtil.getInstance(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
                C24750yX.A0C(phoneNumberUtil);
                return phoneNumberUtil;
            case 97:
                return new C94204az();
            case 98:
                return new C4N9();
            case 99:
                i2 = 131180;
                return C272118f.A01(i2);
            case 100:
                i2 = 131181;
                return C272118f.A01(i2);
            case 101:
                i2 = 131182;
                return C272118f.A01(i2);
            case 102:
                return AbstractC272018e.A05(131179);
            case 103:
                return AbstractC272018e.A05(131183);
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return AbstractC272018e.A05(131184);
            case 105:
                return new C110755Hi((InterfaceC17960lN) C272118f.A01(131160), (C5Hb) AbstractC272018e.A05(131174), (C110705Hd) C272118f.A01(131173));
            case 106:
                C5Hb c5Hb = (C5Hb) AbstractC272018e.A05(131174);
                C5Hc c5Hc = (C5Hc) AbstractC272018e.A05(131176);
                C110705Hd c110705Hd = (C110705Hd) C272118f.A01(131173);
                return new C110765Hj((InterfaceC17960lN) C272118f.A01(131160), (C110755Hi) C272118f.A01(131177), c5Hb, (C110725Hf) C272118f.A01(131171), (C110715He) C272118f.A01(131172), c110705Hd, (C110745Hh) AbstractC272018e.A05(131175), c5Hc);
            case 107:
                return new C5Hb();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return new C110725Hf();
            case 109:
                return new C110715He();
            case 110:
                return new C110705Hd();
            case 111:
                return new C110745Hh();
            case 112:
                return new C5Hc();
            case 113:
                i2 = 131178;
                return C272118f.A01(i2);
            case 114:
                return new C1079755c();
            case 115:
                return new C40371pX();
            case 116:
                return new C56062et();
            case 117:
                return new C466523m();
            case 118:
                return new C52W();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return "msgr";
        }
    }

    public static Object A07(Object obj, C45U c45u, int i, int i2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        switch (i) {
            case 121:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C273418w c273418wA00 = C273518x.A00(65625);
                Object systemService = contextA00.getSystemService("phone");
                if (systemService != null) {
                    return new C56952gp((TelephonyManager) systemService, new C56942go(), new C56932gn(), c273418wA00, new C056602h(new C44818L6z(contextA00, 9)));
                }
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                throw C0RU.createAndThrow();
            case 122:
                return (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getApplicationContext().getPackageManager();
            case 123:
                try {
                    return (ConnectivityManager) (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getSystemService("connectivity");
                } catch (Exception unused) {
                    return null;
                }
            case 124:
                return ((Context) obj).getSystemService("activity");
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return ((Context) obj).getSystemService("alarm");
            case 126:
                return (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getPackageName();
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return ((Context) AbstractC272018e.A06(66026)).getApplicationInfo();
            case 128:
                return C28291Dn.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
            case 129:
                return ((Context) obj).getSystemService("keyguard");
            case 130:
                return ((Context) obj).getSystemService("location");
            case 131:
                return ((Context) obj).getSystemService("phone");
            case 132:
                return ((Context) obj).getSystemService("power");
            case 133:
                return ((Context) obj).getContentResolver();
            case 134:
                ConnectivityManager connectivityManager = (ConnectivityManager) C28231Dh.A01((Context) AbstractC272018e.A09(null, 66026), 131195);
                if (connectivityManager != null) {
                    try {
                        return connectivityManager.getActiveNetworkInfo();
                    } catch (Exception unused2) {
                    }
                }
                return null;
            case 135:
                return ((Context) obj).getSystemService("sensor");
            case 136:
                return ((Context) obj).getSystemService("window");
            case 137:
                return ((Context) obj).getSystemService("input_method");
            case 138:
                return ((Context) obj).getSystemService("notification");
            case 139:
                return ((Context) obj).getSystemService("audio");
            case 140:
                return ((Context) obj).getSystemService("layout_inflater");
            case 141:
                return new C105954yU();
            case 142:
            case 147:
            case 149:
            case 161:
            case 162:
            case 163:
            default:
                return A05(i, i2, c45u, obj);
            case 143:
                return new L8W();
            case 144:
                return new C4DR();
            case 145:
                return new C5J8();
            case 146:
                return new C4G1() { // from class: X.1Yo
                    public static final C28051Cd A00 = (C28051Cd) AbstractC28041Cc.A04.A06("fbns_lite/");

                    {
                        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS_LITE;
                    }

                    @Override // p000X.C4G1
                    public C28051Cd A00() {
                        return A00;
                    }
                };
            case 148:
                return new C47944Mqv();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new PandoAsyncManager();
            case 151:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass473, 0);
                return C1C7.A05(anonymousClass473, 131225);
            case 152:
                C1AL c1alA00 = ((C1AX) C272118f.A01(16450)).A00(EnumC275319x.A01, "GraphServicesFlipperIntegration");
                C24750yX.A0C(c1alA00);
                return new GraphQLObserverExecutor(c1alA00);
            case 153:
                return new C1PV((FbUserSession) obj);
            case 154:
                return new C4C7() { // from class: X.252
                    public final C273418w A03 = C273518x.A00(66262);
                    public final C273418w A00 = C273518x.A00(67647);
                    public final C273418w A01 = C273318u.A00(99351);
                    public final C273418w A04 = C273318u.A00(98311);
                    public final C273418w A02 = C273518x.A00(67665);
                    public final C273418w A05 = C273318u.A00(147679);

                    @Override // p000X.C4C7
                    public Integer Abn() {
                        return C0RG.A15;
                    }

                    @Override // p000X.C4C7
                    public Intent Au5(Activity activity, FbUserSession fbUserSession) {
                        C24750yX.A0G(activity, 0);
                        return C18N.A0E(activity, AuthAppLockActivity.class);
                    }

                    @Override // p000X.C4C7
                    public boolean BVg(Context context, FbUserSession fbUserSession) {
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C0M4 c0m4 = this.A02.A00;
                        if (!((C1UO) c0m4.get()).A01() || !((C4BJ) C273418w.A0D(this.A03)).BYw() || !((C78233kH) C273418w.A0D(this.A04)).A00(context) || (((C1UO) c0m4.get()).A01() && ((C78273kL) C273418w.A0D(this.A01)).A02(null, context))) {
                            return false;
                        }
                        if (AbstractC31971Xk.A00(context)) {
                            ((C461120t) C273418w.A0D(this.A00)).A03();
                        }
                        return ((C461120t) C273418w.A0D(this.A00)).A05();
                    }

                    @Override // p000X.C4C7
                    public boolean D7m() {
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
                    @Override // p000X.C4C7
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean D80(Activity activity, FbUserSession fbUserSession) {
                        String str;
                        C24750yX.A0G(activity, 0);
                        if (((C461120t) C273418w.A0D(this.A00)).A07.get()) {
                            str = "In shouldInterceptActivity, the app is in unlock state.";
                        } else if ((activity instanceof CallPermissionsActivity) || (activity instanceof DeviceCredentialAuthActivity) || (activity instanceof OmnipickerActivity) || (activity instanceof MontageViewerActivity) || (activity instanceof RequestPermissionsActivity)) {
                            str = "In shouldInterceptActivity, special activities not intercepted.";
                        } else {
                            C273418w.A0G(this.A05);
                            PackageManager packageManager = activity.getPackageManager();
                            boolean zA0V = false;
                            if (packageManager != null) {
                                try {
                                    String str2 = ((PackageItemInfo) packageManager.getActivityInfo(activity.getComponentName(), 0)).name;
                                    C24750yX.A0F(str2);
                                    zA0V = AbstractC18130li.A0V(str2, "InCallActivity", false);
                                } catch (PackageManager.NameNotFoundException unused3) {
                                }
                                if (zA0V) {
                                }
                            }
                            C78273kL c78273kL = (C78273kL) C273418w.A0D(this.A01);
                            Context applicationContext = activity.getApplicationContext();
                            C24750yX.A0C(applicationContext);
                            if (!c78273kL.A02(activity, applicationContext)) {
                                return true;
                            }
                            str = "In shouldInterceptActivity, biometric data removed.";
                        }
                        C18960nH.A0E("AuthAppLockBlockingFlowLauncher", str);
                        return false;
                    }
                };
            case 155:
                C272118f.A01(66298);
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                C271818c c271818c = new C271818c(98654);
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
                L70 l70 = new L70(0);
                C17890lF c17890lFA00 = C17890lF.A00();
                C24750yX.A0C(c17890lFA00);
                if (c17890lFA00.A05()) {
                    return null;
                }
                return new C2EJ(interfaceC17960lN, c271818c, fbSharedPreferences, c17890lFA00.A04(), l70);
            case 156:
                C27851Bg c27851Bg = C27851Bg.A0Q;
                C24750yX.A0C(c27851Bg);
                return c27851Bg;
            case 157:
                return ((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC96184ey.A00, false) ? C272118f.A01(132758) : C272118f.A01(131230);
            case 158:
                return new C96194ez();
            case 159:
                return new C96214f1();
            case 160:
                return new ScreenshotContentObserver();
            case 164:
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                LocationManager locationManager = (LocationManager) C28231Dh.A01(contextA002, 131202);
                C40691qE c40691qE = (C40691qE) C272118f.A01(16674);
                boolean z = true;
                if (c40691qE != null && c40691qE.A06("location_interstitial")) {
                    z = false;
                }
                return new C99214kJ(contextA002, locationManager, z);
            case 165:
                C0Kd c0Kd = (C0Kd) ((C0JF) AbstractC272018e.A05(131240)).A00.get(C0Ix.class);
                if (c0Kd != null) {
                    return c0Kd;
                }
                C24750yX.A0K(c0Kd, "null cannot be cast to non-null type com.facebook.battery.metrics.location.LocationMetricsCollector");
                throw C0RU.createAndThrow();
            case 166:
                return new C42B();
            case 167:
                return AbstractC272018e.A05(131238);
            case 168:
                C0JF c0jfA00 = C42C.A00();
                C24750yX.A0C(c0jfA00);
                return c0jfA00;
            case 169:
                return new C8BE();
            case 170:
                return new C8BC(new C1Ae(c45u, new int[0]));
            case 171:
                return AbstractC272018e.A06(49439);
            case 172:
                return new C100874nQ();
            case 173:
                return new C48281MyY();
            case 174:
                return new ExperimentalPreloadManagerAppJob();
            case 175:
                return new PreloadManagerAppJob();
            case 176:
                AssetManager assets = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getAssets();
                byte[] bArrA04 = C1ZM.A04(assets, C1ZM.A02(4));
                if (bArrA04 == null) {
                    bArrA04 = C1ZM.A04(assets, AbstractC10760Rg.A0k("params_map", C18M.A00(898), ".txt"));
                }
                C32341Zl c32341Zl = new C32341Zl();
                c32341Zl.A0B = true;
                c32341Zl.A06(bArrA04, 4);
                int i3 = c32341Zl.A02.A04;
                int[] iArr = c32341Zl.A0D;
                if (iArr == null) {
                    iArr = new int[0];
                }
                C1ZF c1zf = new C1ZF();
                c1zf.A00 = i3;
                c1zf.A01 = iArr;
                return c1zf;
            case 177:
                return new FBAppAdHocCaskRegisters();
            case 178:
                return new SecureRandom();
            case 179:
                return new SecureRandom() { // from class: X.65A
                    public final C273418w delegate$delegate = C273318u.A00(131250);

                    private final SecureRandom A00() {
                        return (SecureRandom) this.delegate$delegate.A00.get();
                    }

                    @Override // java.security.SecureRandom
                    public byte[] generateSeed(int i4) {
                        byte[] bArrGenerateSeed = A00().generateSeed(i4);
                        C24750yX.A0C(bArrGenerateSeed);
                        return bArrGenerateSeed;
                    }

                    @Override // java.security.SecureRandom
                    public String getAlgorithm() {
                        String algorithm = A00().getAlgorithm();
                        C24750yX.A0C(algorithm);
                        return algorithm;
                    }

                    public int hashCode() {
                        return A00().hashCode();
                    }

                    @Override // java.util.Random
                    public boolean nextBoolean() {
                        return A00().nextBoolean();
                    }

                    @Override // java.security.SecureRandom, java.util.Random
                    public synchronized void nextBytes(byte[] bArr) {
                        C24750yX.A0G(bArr, 0);
                        A00().nextBytes(bArr);
                    }

                    @Override // java.util.Random
                    public double nextDouble() {
                        return A00().nextDouble();
                    }

                    @Override // java.util.Random
                    public float nextFloat() {
                        return A00().nextFloat();
                    }

                    @Override // java.util.Random
                    public synchronized double nextGaussian() {
                        return A00().nextGaussian();
                    }

                    @Override // java.util.Random
                    public int nextInt(int i4) {
                        return A00().nextInt(i4);
                    }

                    @Override // java.util.Random
                    public long nextLong() {
                        return A00().nextLong();
                    }

                    @Override // java.security.SecureRandom
                    public synchronized void setSeed(byte[] bArr) {
                        C24750yX.A0G(bArr, 0);
                        A00().setSeed(bArr);
                    }

                    public String toString() {
                        return C24750yX.A03(A00());
                    }

                    @Override // java.util.Random
                    public int nextInt() {
                        return A00().nextInt();
                    }

                    @Override // java.security.SecureRandom, java.util.Random
                    public void setSeed(long j) {
                        if (j != 0) {
                            A00().setSeed(j);
                        }
                    }
                };
            case 180:
                return C272118f.A01(131251);
            case 181:
                final FbUserSession fbUserSession = (FbUserSession) obj;
                return new InAppPurchasesPrefetchCacheCoro(fbUserSession) { // from class: X.4v8
                    public final FbUserSession A00;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("QuoteInputCache");
                        C24750yX.A0G(fbUserSession, 1);
                        this.A00 = fbUserSession;
                    }
                };
            case 182:
                final FbUserSession fbUserSession2 = (FbUserSession) obj;
                return new InAppPurchasesPrefetchCacheCoro(fbUserSession2) { // from class: X.4v6
                    public final FbUserSession A00;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("TransactionHistoryCache");
                        C24750yX.A0G(fbUserSession2, 1);
                        this.A00 = fbUserSession2;
                    }
                };
            case 183:
                return new C104504v0((Context) obj);
            case 184:
                Context context = (Context) AbstractC272018e.A09(null, 66026);
                AbstractC272018e.A09(null, 83194);
                C1BN.A0A();
                if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36314262024036571L)) {
                    return ((MPC) AbstractC29061Hl.A05(null, AbstractC93754aD.A0M(context), 132568)).A00;
                }
                C24750yX.A0G(context, 1);
                return ((C104504v0) C28231Dh.A01(context, 131255)).A00;
            case 185:
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4732, 0);
                C1PV c1pv = (C1PV) C1C7.A05(anonymousClass4732, 131225);
                String defaultConfigName = GraphServiceAsset.getDefaultConfigName();
                C24750yX.A0C(defaultConfigName);
                GraphQLServiceJNI graphQLServiceJNIA03 = c1pv.A03(defaultConfigName);
                if (graphQLServiceJNIA03 != null) {
                    return new GraphQLServiceDecorator(graphQLServiceJNIA03);
                }
                throw AnonymousClass001.A0P("Got null GraphQLServiceJNI in Session Scoped GraphQLService provider");
            case 186:
                return AbstractC46060Lp9.A00(obj);
            case 187:
                return new M4APSIAppJob();
            case 188:
                return new ScreenRecordContentObserver();
            case 189:
                return ((Context) obj).getSystemService("vibrator");
            case 190:
                return new InterfaceC76233en() { // from class: X.5G7
                    public final Context A00;

                    {
                        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA003);
                        this.A00 = contextA003;
                    }

                    @Override // p000X.InterfaceC76233en
                    public String getHandlerName() {
                        return "CABMqttPushHandler";
                    }

                    @Override // p000X.InterfaceC76233en
                    public void onMessage(String str, byte[] bArr, int i4, long j, Long l) {
                        if (str == null || !"/cab_trigger".equals(str)) {
                            return;
                        }
                        try {
                            CABTriggerTopicData cABTriggerTopicData = (CABTriggerTopicData) C37991kY.A00().A0R(CABTriggerTopicData.class, bArr);
                            if (cABTriggerTopicData == null) {
                                C18960nH.A02(C5G7.class, "Received null topic data");
                                return;
                            }
                            if (((C1GO) C272118f.A01(65725)).A0I()) {
                                return;
                            }
                            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A00);
                            String str2 = cABTriggerTopicData.flowName;
                            String str3 = cABTriggerTopicData.mobileDeeplink;
                            String str4 = cABTriggerTopicData.mobileWebUri;
                            C96464fU c96464fU = (C96464fU) AbstractC29061Hl.A06(fbUserSessionA0M, 49566);
                            FbUserSession fbUserSession3 = c96464fU.A01;
                            if (fbUserSession3 == null || !((FbUserSessionImpl) fbUserSession3).A04) {
                                ((C97244gu) AbstractC272018e.A05(49452)).A02(new NyI(c96464fU, str2, str3, str4), ((LD1) c96464fU).A00);
                            }
                        } catch (IOException e) {
                            C18960nH.A05(C5G7.class, "Exception in topic data reading", e);
                        }
                    }
                };
            case 191:
                return new C1288665f();
            case 192:
                return new C121165nJ();
            case 193:
                return new L9X();
            case 194:
                return new C188628un();
            case 195:
                return new C44894LAn();
            case 196:
                return ((Context) obj).getSystemService("accessibility");
            case 197:
                return new GraphQLLiveQueriesSDKProviderDI();
            case 198:
                return new C5s1();
            case 199:
                return new C44876L9q();
            case 200:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession3, 0);
                return new C170227xF(fbUserSession3);
            case 201:
                return new AnonymousClass677();
            case 202:
                AbstractC272018e.A09(null, 68233);
                return new C1NU();
            case 203:
                return C272118f.A01(49539);
            case 204:
                return new Handler();
            case 205:
                AnonymousClass473 anonymousClass4733 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4733, 0);
                return new LAK((GraphQLRealtimeService) C1C7.A05(anonymousClass4733, 131278), new LAJ(GraphServiceAsset.getInstance()), (ExecutorService) AbstractC272018e.A05(16420));
            case 206:
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                FbInjector.A00();
                LAX lax = (LAX) C1C7.A03(null, fbUserSession4, 69246);
                GraphQLConsistencyJNI graphQLConsistencyJNI = (GraphQLConsistencyJNI) C1C7.A03(null, fbUserSession4, 132590);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
                NzV nzV = (NzV) C272118f.A01(132580);
                C47159MdO c47159MdO = FbGraphQLRealtimeSubscriptionServiceBase.Companion;
                return new FbGraphQLRealtimeSubscriptionService(((FbUserSessionImpl) fbUserSession4).A00, lax.A00, GraphServiceAsset.getInstance(), scheduledExecutorService, new RealtimeConfigSourceProxy(nzV), graphQLConsistencyJNI);
            case 207:
                return AbstractC46059Lp8.A00(obj);
            case 208:
                return new L9S();
            case 209:
                return new L9O();
            case 210:
                return new C44955LEa();
            case 211:
                return new C65602y5();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A08(Object obj, C45U c45u, int i, int i2) {
        InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro;
        InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro2;
        C104794vW c104794vW;
        ScheduledExecutorService scheduledExecutorServiceA00;
        C49186Nit c49186Nit;
        switch (i2) {
            case 1349:
                return new C49493NpK();
            case 1350:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                C49186Nit c49186Nit2 = new C49186Nit();
                c49186Nit2.A00 = c1AeA0D;
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                c49186Nit2.A01 = C273318u.A03(interfaceC76673fl, 132419);
                c49186Nit2.A02 = C273318u.A03(interfaceC76673fl, 132420);
                c49186Nit = c49186Nit2;
                break;
            case 1351:
                return new NP9();
            case 1352:
                return new NN1();
            case C0265MC.android_traffic_qoe.__CONFIG__ /* 1353 */:
                return new C3O3();
            case 1354:
                return AbstractC272018e.A05(132430);
            case 1355:
                return AbstractC272018e.A05(132431);
            case 1356:
                return AbstractC272018e.A05(132432);
            case 1357:
                return AbstractC272018e.A05(132433);
            case 1358:
                return new C47087Mc5();
            case 1359:
                return new C47088Mc6();
            case 1360:
                return new C47089Mc7();
            case 1361:
                return new C47090Mc8();
            case 1362:
                return new C47092McA();
            case 1363:
                return AbstractC272018e.A05(132434);
            case 1364:
                return new C47904MqE();
            case 1365:
                return new C47672MmI();
            case 1366:
                return new N19();
            case 1367:
                return new C47673MmJ();
            case 1368:
                return new C47091Mc9();
            case 1369:
                return new OGV();
            case 1370:
                return new LJN();
            case 1371:
                return new N0R();
            case 1372:
                return new C49454Noa();
            case 1373:
                return new C48013Ms5();
            case 1374:
                return new C49195Nj8();
            case 1375:
                return new NNX();
            case 1376:
                return AbstractC272018e.A05(132452);
            case 1377:
                return new C47906MqG();
            case 1378:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C49515Npo c49515Npo = new C49515Npo();
                c49515Npo.A04 = c1AeA0D2;
                c49515Npo.A07 = C273518x.A00(16469);
                c49515Npo.A02 = AnonymousClass067.A00();
                c49515Npo.A03 = AbstractC93734aB.A0b();
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D2.A00.A00;
                Context contextA07 = AbstractC165607oQ.A07(interfaceC76673fl2);
                c49515Npo.A01 = contextA07;
                c49515Npo.A0A = C27791Ba.A00(contextA07, 131203);
                c49515Npo.A06 = C273318u.A03(interfaceC76673fl2, 132449);
                c49515Npo.A09 = C273318u.A03(interfaceC76673fl2, 132448);
                c49515Npo.A0D = C273518x.A00(65648);
                c49515Npo.A0C = AbstractC22354AkF.A0M();
                c49515Npo.A05 = AbstractC44810L6p.A0I();
                c49515Npo.A00 = C18N.A0D();
                c49515Npo.A08 = C273518x.A00(65857);
                c49515Npo.A0B = C273318u.A03(interfaceC76673fl2, 66216);
                c49186Nit = c49515Npo;
                break;
            case 1379:
                return AbstractC272018e.A05(66263) == TriState.YES ? AbstractC272018e.A05(132405) : new C49172Nhw();
            case 1380:
                return new C47674MmK();
            case 1381:
                return new C46214Ltz();
            case 1382:
                return new C46215Lu0();
            case 1383:
                return new C46219Lu4();
            case 1384:
                return new C48703NLp();
            case 1385:
                return new C46216Lu1();
            case 1386:
                return new C46217Lu2();
            case 1387:
                return new C46218Lu3();
            case 1388:
                return new C48670NFy();
            case 1389:
                return new NMI();
            case 1390:
                return new C77413if();
            case 1391:
                return new C94134as();
            case 1392:
                return new N2y();
            case 1393:
                C49283NlJ c49283NlJ = new C49283NlJ();
                c49283NlJ.A01 = C271818c.A00(16422);
                c49283NlJ.A02 = ECF.A0W(null, 132471);
                c49283NlJ.A03 = ECF.A0W(null, 131426);
                c49283NlJ.A00 = 0;
                c49283NlJ.A04 = c45u.BBz();
                c49283NlJ.A05 = new C44818L6z(ECF.A0A(null), 11);
                c49186Nit = c49283NlJ;
                break;
            case 1394:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                C50393OQd c50393OQd = new C50393OQd();
                c50393OQd.A01 = C273518x.A00(67719);
                c50393OQd.A02 = anonymousClass473A0V;
                c50393OQd.A00 = EnumC46651MKd.MESSENGER;
                c49186Nit = c50393OQd;
                break;
            case 1395:
                return new C47891Mq1();
            case 1396:
                return new C47897Mq7();
            case 1397:
                return new LGI();
            case 1398:
                return new C47756Mnf();
            case 1399:
                return new C51G();
            case 1400:
                Context context = (Context) obj;
                NN4 nn4 = new NN4();
                nn4.A08 = new String[]{"My Info"};
                nn4.A05 = ECG.A0M();
                nn4.A04 = C271818c.A00(16962);
                nn4.A06 = (PhoneNumberUtil) C272118f.A01(131168);
                nn4.A00 = -1;
                nn4.A01 = context;
                nn4.A02 = (C46758MOm) AbstractC272018e.A07(context, 131731);
                nn4.A03 = (C48690NKr) AbstractC272018e.A07(context, 132473);
                nn4.A07 = (String) AbstractC272018e.A07(context, 114745);
                c49186Nit = nn4;
                break;
            case 1401:
                C48690NKr c48690NKr = new C48690NKr();
                Locale locale = Locale.US;
                DateFormat[] dateFormatArr = {new SimpleDateFormat("yy-MM-dd", locale), new SimpleDateFormat("yyyy-MM-dd", locale), new SimpleDateFormat("--MM-dd", locale), DateFormat.getDateInstance(), new SimpleDateFormat("yyyy/MM/dd", locale), new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", locale), new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", locale)};
                c48690NKr.A04 = dateFormatArr;
                c48690NKr.A02 = dateFormatArr[2];
                Context contextA03 = ECH.A03();
                ContentResolver contentResolver = (ContentResolver) C28231Dh.A01(contextA03, 131205);
                c48690NKr.A01 = contextA03;
                c48690NKr.A00 = contentResolver;
                c48690NKr.A03 = AnonymousClass001.A0x();
                c49186Nit = c48690NKr;
                break;
            case 1402:
                return new C48006Mrx();
            case 1403:
                return new C48293Myk();
            case 1404:
                return new C48321MzF();
            case 1405:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                MPP mpp = new MPP();
                mpp.A00 = contextA0C;
                c49186Nit = mpp;
                break;
            case 1406:
                return new C48072Mt7();
            case 1407:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                C48707NLu c48707NLu = new C48707NLu();
                c48707NLu.A00 = fbUserSessionA0A;
                c48707NLu.A02 = C273318u.A00(68082);
                c48707NLu.A05 = C273318u.A00(67912);
                c48707NLu.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 82258);
                c48707NLu.A03 = C273318u.A00(67683);
                c48707NLu.A04 = C273518x.A00(131194);
                c48707NLu.A06 = AbstractC165607oQ.A0L();
                c48707NLu.A07 = AbstractC165607oQ.A1B();
                c49186Nit = c48707NLu;
                break;
            case 1408:
                return new MessagingAdsWarmUpAppJob();
            case 1409:
                return new MessagingAdsIntentHandler();
            case 1410:
                MVR mvr = new MVR();
                mvr.A00 = ECH.A03();
                mvr.A01 = (C45661za) C272118f.A01(16709);
                mvr.A02 = ECG.A0M();
                mvr.A04 = (C39011Iej) AbstractC272018e.A06(115463);
                mvr.A05 = C272118f.A02(364);
                mvr.A03 = c45u.BBz();
                c49186Nit = mvr;
                break;
            case 1411:
                C56952gp c56952gp = (C56952gp) C272118f.A01(131193);
                C52365Pm3 c52365Pm3 = new C52365Pm3();
                c52365Pm3.A00 = c56952gp;
                c49186Nit = c52365Pm3;
                break;
            case 1412:
                return AbstractC272018e.A05(132485);
            case 1413:
                return new C48263MyF();
            case 1414:
                return new N21();
            case 1415:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                MZH mzh = new MZH();
                mzh.A00 = contextA0C2;
                mzh.A01 = AbstractC93734aB.A0X();
                c49186Nit = mzh;
                break;
            case 1416:
                return GeneratedLoggingModule_07dc249c.m320x29fc6639(i, c45u, obj);
            case 1417:
                return new CardDataLogger(AbstractC93764aE.A0D(c45u));
            case 1418:
                return new DefaultSmartCaptureLogger(AbstractC93764aE.A0D(c45u));
            case 1419:
                return new C41788JnZ(AbstractC93764aE.A0D(c45u));
            case 1420:
                return GeneratedLoggingModule_07dc249c.m325x21f630cb(i, c45u, obj);
            case 1421:
                return new O03();
            case 1422:
                return new SmartCaptureQpl();
            case 1423:
                return AbstractC47120Mcg.A00();
            case 1424:
                return ((Context) obj).getApplicationContext().getSystemService("wifi");
            case 1425:
                return Runtime.getRuntime();
            case 1426:
                return ((Context) obj).getSystemService(AnonymousClass000.A00(192));
            case 1427:
                return ((Context) obj).getSystemService("clipboard");
            case 1428:
                return new MediaPlayer();
            case 1429:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                NDF ndf = new NDF();
                ndf.A00 = contextA0C3;
                ndf.A01 = AbstractC93734aB.A0d();
                c49186Nit = ndf;
                break;
            case 1430:
                return new C5AT();
            case 1431:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                C46976MYv c46976MYv = new C46976MYv();
                c46976MYv.A00 = contextA0C4;
                FbUserSession fbUserSessionA0B = AbstractC22362AkN.A0B(contextA0C4);
                c46976MYv.A01 = fbUserSessionA0B;
                c46976MYv.A04 = (MV5) AbstractC29061Hl.A06(fbUserSessionA0B, 132504);
                c46976MYv.A03 = (C30841Pv) C272118f.A01(65570);
                c46976MYv.A02 = (C48403N2z) AbstractC272018e.A05(98685);
                c49186Nit = c46976MYv;
                break;
            case 1432:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                MV5 mv5 = new MV5();
                mv5.A00 = fbUserSessionA0A2;
                mv5.A02 = AbstractC93734aB.A0d();
                mv5.A04 = (N02) C1C7.A05(fbUserSessionA0A2, 131214);
                mv5.A01 = (C48403N2z) AbstractC272018e.A05(98685);
                mv5.A03 = C273518x.A00(66943);
                c49186Nit = mv5;
                break;
            case 1433:
                return new NCp();
            case 1434:
                return new C49817Nzu();
            case 1435:
                return new NDX();
            case 1436:
                return new NCE();
            case 1437:
                return new MessengerContactUploadHelper();
            case 1438:
                return new N3V();
            case 1439:
                C47099McH c47099McH = (C47099McH) C272118f.A01(131316);
                LVS lvs = new LVS();
                ((MOS) lvs).A00 = c47099McH;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lvs.A06 = AbstractC93744aC.A0G();
                lvs.A01 = (C48336MzW) C272118f.A01(132537);
                lvs.A02 = (C48425N4n) C272118f.A01(98692);
                lvs.A0B = (N3V) C272118f.A01(132510);
                lvs.A0A = (C47168MdY) AbstractC272018e.A06(132521);
                lvs.A0C = (MQU) AbstractC272018e.A06(131311);
                lvs.A05 = (C32895FeF) AbstractC272018e.A06(98842);
                lvs.A07 = C271818c.A00(16959);
                lvs.A08 = ECK.A0N();
                lvs.A0D = (User) AbstractC272018e.A06(66265);
                lvs.A04 = (C47099McH) C272118f.A01(131316);
                lvs.A09 = c45u.BBz();
                c49186Nit = lvs;
                break;
            case 1440:
                C47099McH c47099McH2 = (C47099McH) C272118f.A01(131316);
                LVR lvr = new LVR();
                ((MOS) lvr).A00 = c47099McH2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lvr.A01 = (C48336MzW) C272118f.A01(132537);
                lvr.A02 = (C48425N4n) C272118f.A01(98692);
                N3V n3v = (N3V) C272118f.A01(132510);
                lvr.A0A = n3v;
                C47168MdY c47168MdY = (C47168MdY) AbstractC272018e.A06(132521);
                lvr.A09 = c47168MdY;
                lvr.A06 = AbstractC93744aC.A0G();
                lvr.A05 = (C32895FeF) AbstractC272018e.A06(98842);
                C271818c c271818cA00 = C271818c.A00(16959);
                lvr.A07 = c271818cA00;
                lvr.A04 = (C47099McH) C272118f.A01(131316);
                lvr.A08 = c45u.BBz();
                Executor executorA1F = AbstractC93734aB.A1F(16398);
                Executor executor = (Executor) c271818cA00.get();
                AbstractC22363AkO.A1U(executorA1F, executor, n3v, c47168MdY);
                C48086MtO c48086MtO = new C48086MtO();
                c48086MtO.A03 = executorA1F;
                c48086MtO.A02 = executor;
                c48086MtO.A01 = n3v;
                c48086MtO.A00 = c47168MdY;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lvr.A00 = c48086MtO;
                c49186Nit = lvr;
                break;
            case 1441:
                C47099McH c47099McH3 = (C47099McH) C272118f.A01(131316);
                LVQ lvq = new LVQ();
                ((MOS) lvq).A00 = c47099McH3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0E(66026);
                lvq.A00 = (C32895FeF) AbstractC272018e.A06(98842);
                lvq.A01 = c45u.BBz();
                c49186Nit = lvq;
                break;
            case 1442:
                C49560Nqb c49560Nqb = new C49560Nqb();
                c49560Nqb.A01 = c45u.BBz();
                c49560Nqb.A00 = ECG.A0F(98655);
                c49186Nit = c49560Nqb;
                break;
            case 1443:
                return new C48683NKe();
            case 1444:
                return new C47669MmF();
            case 1445:
                return new C48181MvR();
            case 1446:
                return new C48149Mui();
            case 1447:
                return new C34184GBi();
            case 1448:
                return new C47760Mnk();
            case 1449:
                return new C47168MdY();
            case 1450:
                return new C48114Mtz();
            case 1451:
                return new C47123Mcj();
            case 1452:
                return new C48970NeH();
            case 1453:
                return new C47234Meh();
            case 1454:
                return new C48974NeL();
            case 1455:
                return new MsgrBackgroundSyncAppJob();
            case 1456:
                return new NyK();
            case 1457:
                return new N2S();
            case 1458:
                return C272118f.A01(131217);
            case 1459:
                return new C48195Mvk();
            case 1460:
                return new C48090MtS();
            case 1461:
                return new C47832Moz();
            case 1462:
                C46850MSu c46850MSu = new C46850MSu();
                c46850MSu.A02 = (C47832Moz) C272118f.A01(132533);
                c46850MSu.A00 = ECH.A03();
                c46850MSu.A01 = c45u.BBz();
                c49186Nit = c46850MSu;
                break;
            case 1463:
                return new NNH();
            case 1464:
                return new C48623NCv();
            case 1465:
                return new C48336MzW();
            case 1466:
                return new C59240Tkj();
            case 1467:
                return AbstractC272018e.A05(132543);
            case 1468:
                return new C57682StH();
            case 1469:
                return C272118f.A01(132540);
            case 1470:
                return new C59243Tkm();
            case 1471:
                return new C49826O0e();
            case 1472:
                return new C48148Muh();
            case 1473:
                return new C49825O0d();
            case 1474:
                return AbstractC272018e.A05(132542);
            case 1475:
                return new C47391MhM();
            case 1476:
                return new C47392MhN();
            case 1477:
                return AbstractC272018e.A05(132547);
            case 1478:
                return AbstractC272018e.A05(132548);
            case 1479:
                return new C49320Nm0();
            case 1480:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                MQV mqv = new MQV();
                mqv.A00 = fbUserSessionA0A3;
                mqv.A01 = AbstractC22354AkF.A0B();
                c49186Nit = mqv;
                break;
            case 1481:
                return new NPS();
            case 1482:
                Context contextA0C5 = AbstractC165647oU.A0C(obj);
                C46807MQx c46807MQx = new C46807MQx();
                c46807MQx.A00 = contextA0C5;
                c46807MQx.A01 = AbstractC93734aB.A0b();
                c49186Nit = c46807MQx;
                break;
            case 1483:
                return new C47252Mez();
            case 1484:
                return new Nt1();
            case 1485:
                return new C47781Mo9();
            case 1486:
                return new C47646Mlp();
            case 1487:
                return new C48246Mxr();
            case 1488:
                FbUserSession fbUserSession = (FbUserSession) obj;
                ContactsUploadServiceHandler contactsUploadServiceHandler = new ContactsUploadServiceHandler();
                contactsUploadServiceHandler.A07 = (NDX) C272118f.A01(132507);
                contactsUploadServiceHandler.A0H = C271818c.A00(65733);
                contactsUploadServiceHandler.A0G = AbstractC93744aC.A0F();
                contactsUploadServiceHandler.A0F = AbstractC93744aC.A0G();
                contactsUploadServiceHandler.A0D = (C48403N2z) AbstractC272018e.A05(98685);
                contactsUploadServiceHandler.A0J = false;
                contactsUploadServiceHandler.A01 = fbUserSession;
                Context contextA00 = FbInjector.A00();
                contactsUploadServiceHandler.A00 = contextA00;
                contactsUploadServiceHandler.A02 = (C49Y) AbstractC93734aB.A12(contextA00);
                contactsUploadServiceHandler.A06 = (C103974tc) C1C7.A04(fbUserSession, 49192);
                contactsUploadServiceHandler.A0B = (C47880Mpp) C1C7.A04(fbUserSession, 132564);
                contactsUploadServiceHandler.A0A = ((HTL) AbstractC93744aC.A0a(668)).A06(fbUserSession);
                contactsUploadServiceHandler.A05 = (C21117A8z) C1C7.A04(fbUserSession, 69544);
                contactsUploadServiceHandler.A0E = C271918d.A00(49611);
                contactsUploadServiceHandler.A03 = new NjP(contactsUploadServiceHandler);
                contactsUploadServiceHandler.A04 = new NjQ(contactsUploadServiceHandler);
                contactsUploadServiceHandler.A0I = new LAc(contactsUploadServiceHandler, 1);
                contactsUploadServiceHandler.A0C = (C51E) C28231Dh.A01(contextA00, 49241);
                contactsUploadServiceHandler.A09 = (MessengerNewCcuServiceHandler) AbstractC272018e.A07(contextA00, 132561);
                contactsUploadServiceHandler.A08 = (C49516Npp) AbstractC272018e.A07(contextA00, 132738);
                c49186Nit = contactsUploadServiceHandler;
                break;
            case 1489:
                MessengerNewCcuServiceHandler messengerNewCcuServiceHandler = new MessengerNewCcuServiceHandler();
                messengerNewCcuServiceHandler.A00 = (C57218Sj3) AbstractC272018e.A06(164013);
                messengerNewCcuServiceHandler.A04 = c45u.BBz();
                messengerNewCcuServiceHandler.A01 = new UploadContactsResult("dummy_import_id", AnonymousClass001.A0t());
                c49186Nit = messengerNewCcuServiceHandler;
                break;
            case 1490:
                return new C47707Mmr();
            case 1491:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                MS7 ms7 = new MS7();
                ms7.A00 = fbUserSessionA0A4;
                ms7.A01 = C273318u.A00(132562);
                ms7.A02 = C273518x.A00(131140);
                c49186Nit = ms7;
                break;
            case 1492:
                C47880Mpp c47880Mpp = new C47880Mpp();
                c47880Mpp.A00 = (C103974tc) C1C7.A04((AnonymousClass473) obj, 49192);
                c49186Nit = c47880Mpp;
                break;
            case 1493:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                C46840MSf c46840MSf = new C46840MSf();
                c46840MSf.A00 = fbUserSessionA0A5;
                c49186Nit = c46840MSf;
                break;
            case 1494:
                Context context2 = (Context) obj;
                C48407N3n c48407N3n = new C48407N3n();
                c48407N3n.A03 = C271918d.A00(132567);
                c48407N3n.A01 = AbstractC93744aC.A0G();
                c48407N3n.A00 = context2;
                c48407N3n.A04 = ECF.A0U(context2, 132782);
                c48407N3n.A02 = AbstractC22352AkD.A0J(context2, 132687);
                c48407N3n.A05 = AbstractC22352AkD.A0J(context2, 131256);
                c48407N3n.A06 = ((C47838Mp9) ECF.A0U(context2, 132801).get()).A00;
                c49186Nit = c48407N3n;
                break;
            case 1495:
                return new NPc();
            case 1496:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                MPC mpc = new MPC();
                C104494uz c104494uz = (C104494uz) AbstractC272018e.A05(83194);
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 36314262024495329L)) {
                    C48046Msg c48046Msg = new C48046Msg();
                    c104794vW = new C104794vW(c48046Msg.A00, Mg1.A00(c48046Msg));
                } else {
                    Context contextA0D = C18N.A0D();
                    AbstractC272018e.A05(68934);
                    C43081up c43081upA10 = AbstractC93754aD.A10();
                    C104524v2 c104524v2 = new C104524v2(contextA0D, (InterfaceC12540aG) C272118f.A01(16518), c104494uz);
                    C104544v4 c104544v4 = new C104544v4();
                    C104554v5 c104554v5 = (C104554v5) AbstractC272018e.A05(131221);
                    if (c104494uz.A04()) {
                        inAppPurchasesPrefetchCacheCoro = C7LV.A00;
                    } else {
                        inAppPurchasesPrefetchCacheCoro = (InAppPurchasesPrefetchCacheCoro) C1C7.A05(fbUserSessionA0A6, 131254);
                        inAppPurchasesPrefetchCacheCoro.A01 = c104524v2;
                        ((InAppPurchasesPrefetchCache) inAppPurchasesPrefetchCacheCoro).A00 = c104544v4;
                    }
                    if (c104494uz.A04()) {
                        inAppPurchasesPrefetchCacheCoro2 = C7LU.A00;
                    } else {
                        inAppPurchasesPrefetchCacheCoro2 = (InAppPurchasesPrefetchCacheCoro) C1C7.A05(fbUserSessionA0A6, 131253);
                        inAppPurchasesPrefetchCacheCoro2.A01 = c104524v2;
                        ((InAppPurchasesPrefetchCache) inAppPurchasesPrefetchCacheCoro2).A00 = c104544v4;
                    }
                    c104794vW = new C104794vW(contextA0D, AbstractC104624vD.A00(contextA0D, c104494uz, c104544v4, c104524v2, c104554v5, new C104614vC(), inAppPurchasesPrefetchCacheCoro, inAppPurchasesPrefetchCacheCoro2, new Nv4(fbUserSessionA0A6), new C104594vA(contextA0D), c43081upA10));
                }
                mpc.A00 = c104794vW;
                c49186Nit = mpc;
                break;
            case 1497:
                return new Nf9();
            case 1498:
                return new C100064lo();
            case 1499:
                return new C100044lm();
            case 1500:
                return new C47828Mov();
            case 1501:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                NE4 ne4 = new NE4();
                ne4.A01 = c1AeA0D3;
                ne4.A02 = AbstractC165647oU.A0L(c1AeA0D3, 16995);
                ne4.A06 = EnumC34121dP.A02;
                ne4.A04 = new C49616NrV(ne4);
                c49186Nit = ne4;
                break;
            case 1502:
                return new C49382Nn8(null, C273518x.A00(132584));
            case 1503:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                C46954MXw c46954MXw = new C46954MXw();
                c46954MXw.A00 = fbUserSessionA0A7;
                c46954MXw.A01 = AbstractC93734aB.A0d();
                c46954MXw.A05 = AbstractC29061Hl.A02(fbUserSessionA0A7, 132586);
                c46954MXw.A04 = C273318u.A00(66228);
                c46954MXw.A02 = C273318u.A00(66227);
                c46954MXw.A03 = C273518x.A00(132582);
                c49186Nit = c46954MXw;
                break;
            case 1504:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession2, 0);
                AbstractC29061Hl.A02(fbUserSession2, 65655);
                return new C49382Nn8(fbUserSession2, AbstractC29061Hl.A02(fbUserSession2, 132585));
            case 1505:
                return new C84993xF();
            case 1506:
                return new InterfaceC93444Ze() { // from class: X.5FQ
                    public final C273418w A00 = C273318u.A00(32895);

                    @Override // p000X.InterfaceC93444Ze
                    public boolean Ac3(String str, String str2, boolean z) {
                        return z;
                    }

                    @Override // p000X.InterfaceC93444Ze
                    public double AkP(String str, String str2, double d) {
                        return d;
                    }

                    @Override // p000X.InterfaceC93444Ze
                    public boolean AqI(String str, boolean z) {
                        return z;
                    }

                    @Override // p000X.InterfaceC93444Ze
                    public int AqJ(String str, int i3) {
                        return i3;
                    }

                    @Override // p000X.InterfaceC93444Ze
                    public String AqK(String str, String str2) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        return str.equals("kGraphQLLiveQuerySandboxUrl") ? ((C85123xV) this.A00.A00.get()).AqK("liveQuerySandboxOverride", str2) : str2;
                    }

                    @Override // p000X.InterfaceC93444Ze
                    public int Att(String str, String str2, int i3) {
                        return i3;
                    }

                    @Override // p000X.InterfaceC93444Ze
                    public String BGN(String str, String str2, String str3) {
                        C24750yX.A0G(str3, 2);
                        return str3;
                    }
                };
            case 1507:
                return AbstractC154217Ii.A00(obj);
            case 1508:
                return new M0T();
            case 1509:
                return new ConnectionManager();
            case 1510:
                AbstractC47508MjR.A00 = AnonymousClass016.A01(new C29681Dwa(C18N.A0D(), 15));
                return AbstractC47508MjR.A00().A00("fbandroid");
            case 1511:
                return AbstractC46067LpG.A03(obj);
            case 1512:
                return AbstractC46067LpG.A00();
            case 1513:
                return AbstractC46067LpG.A01(obj);
            case 1514:
                return AbstractC46067LpG.A02(obj);
            case 1515:
                return new C49160Nhk();
            case 1516:
                GraphQLConsistencyJNI graphQLConsistencyJNI = (GraphQLConsistencyJNI) C1C7.A05(AbstractC165617oR.A0i(obj), 132590);
                C24750yX.A0G(graphQLConsistencyJNI, 1);
                GraphQLConsistencyDecorator graphQLConsistencyDecorator = new GraphQLConsistencyDecorator();
                graphQLConsistencyDecorator.A00 = graphQLConsistencyJNI;
                c49186Nit = graphQLConsistencyDecorator;
                break;
            case 1517:
                GraphQLConsistencyJNI graphQLConsistencyJNI2 = (GraphQLConsistencyJNI) C1C7.A05(AbstractC165617oR.A0i(obj), 132590);
                C24750yX.A0G(graphQLConsistencyJNI2, 1);
                C91594Pk c91594Pk = new C91594Pk();
                c91594Pk.A00 = graphQLConsistencyJNI2;
                c49186Nit = c91594Pk;
                break;
            case 1518:
                C1PV c1pv = (C1PV) C1C7.A05(AbstractC165617oR.A0i(obj), 131225);
                String defaultConfigName = GraphServiceAsset.getDefaultConfigName();
                C24750yX.A0C(defaultConfigName);
                return c1pv.A01(defaultConfigName);
            case 1519:
                TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C272118f.A01(131883);
                ScheduledExecutorService scheduledExecutorServiceA10 = AbstractC44810L6p.A10(66229);
                C47160MdP c47160MdP = LoggedOutGraphQLServiceJNI.Companion;
                GraphServiceAsset graphServiceAsset = GraphServiceAsset.getInstance();
                C24750yX.A0C(graphServiceAsset);
                return new LoggedOutGraphQLServiceJNI(graphServiceAsset, tigonServiceHolder, scheduledExecutorServiceA10);
            case 1520:
                return new C85193xm();
            case 1521:
                return new NjT();
            case 1522:
                Context contextA0C6 = AbstractC165647oU.A0C(obj);
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                C2EZ c2ez = (C2EZ) C272118f.A01(16768);
                C60212oG c60212oG = (C60212oG) C272118f.A01(16901);
                C0NH c0nhA0O = C18P.A0O();
                C122355pR c122355pR = new C122355pR();
                String strA00 = AbstractC93724aA.A00(141);
                c122355pR.A01 = strA00;
                c122355pR.A00 = strA00;
                return new M1q(c2ez, c60212oG, (InterfaceC89704Gj) C272118f.A01(65994), (InterfaceC76643fi) C28231Dh.A01(contextA0C6, 132597), c0nhA0O, (AnonymousClass456) C272118f.A01(65878), interfaceC17960lNA0P, c122355pR, new O0X());
            case 1523:
                return new C48112Mtw();
            case 1524:
                Context contextA0C7 = AbstractC165647oU.A0C(obj);
                C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
                return new C46444M1s(contextA0C7, (C60212oG) C272118f.A01(16901), (OZF) C272118f.A01(65870), c60192oE, (C60222oI) C272118f.A01(16903), C273518x.A00(49259), "instant_article_fonts");
            case 1525:
                return ((C5Ow) AbstractC272018e.A05(131920)).A00(50089195);
            case 1526:
                Context context3 = (Context) obj;
                String str = C49193Nj6.__redex_internal_original_name;
                C24750yX.A0G(context3, 1);
                C49193Nj6 c49193Nj6 = new C49193Nj6();
                c49193Nj6.A00 = context3;
                c49193Nj6.A01 = C27791Ba.A00(context3, 132596);
                c49193Nj6.A04 = C273518x.A00(132595);
                c49193Nj6.A03 = C27791Ba.A00(context3, 132594);
                c49193Nj6.A02 = AbstractC165607oQ.A0O();
                c49186Nit = c49193Nj6;
                break;
            case 1527:
                Context contextA0C8 = AbstractC165647oU.A0C(obj);
                NNN nnn = new NNN();
                nnn.A00 = contextA0C8;
                C273318u.A01(contextA0C8, 65552);
                nnn.A06 = C273518x.A00(132595);
                nnn.A04 = C27791Ba.A00(contextA0C8, 132598);
                nnn.A05 = C27791Ba.A00(contextA0C8, 132594);
                nnn.A03 = C273518x.A00(16831);
                nnn.A02 = C18P.A0O();
                nnn.A01 = new LruCache(20);
                c49186Nit = nnn;
                break;
            case 1528:
                return new C48269MyM();
            case 1529:
                C47938Mqp c47938Mqp = new C47938Mqp();
                c47938Mqp.A01 = "executorch";
                c47938Mqp.A00 = C273518x.A00(16880);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MWW mww = new MWW();
                mww.A00 = c47938Mqp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MWV mwv = new MWV();
                mwv.A00 = mww;
                c49186Nit = mwv;
                break;
            case 1530:
                return AbstractC46064LpD.A00(c45u);
            case 1531:
                return new C48058Mss();
            case 1532:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession3, 0);
                C21116A8y c21116A8y = new C21116A8y();
                c21116A8y.A00 = fbUserSession3;
                DGWClient dGWClientA00 = ((C1VO) C272118f.A01(65938)).A00();
                if (C18N.A1X(C1CO.A08(), 36321121088128325L)) {
                    scheduledExecutorServiceA00 = AbstractC44810L6p.A10(16940);
                } else {
                    scheduledExecutorServiceA00 = ((C1VQ) C272118f.A01(65939)).A00();
                    C24750yX.A0C(scheduledExecutorServiceA00);
                }
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                Integer numA00 = AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596063713636L);
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36321121087276350L);
                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36321121087210813L);
                boolean zAc43 = mobileConfigUnsafeContext.Ac4(36321121087145276L);
                boolean zAc44 = mobileConfigUnsafeContext.Ac4(36321121086948666L);
                int iA03 = C18N.A03(mobileConfigUnsafeContext, 36602596063320417L);
                Integer numValueOf = iA03 != 0 ? Integer.valueOf(iA03) : null;
                Integer numA002 = AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596063582563L);
                Integer numA003 = AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596063189343L);
                boolean zAc45 = mobileConfigUnsafeContext.Ac4(36321121086817593L);
                int iA032 = C18N.A03(mobileConfigUnsafeContext, 36602596063254880L);
                Integer numValueOf2 = Integer.valueOf(iA032);
                if (iA032 == 0) {
                    numValueOf2 = null;
                }
                Integer numA004 = AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596064303463L);
                Integer numA005 = AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596062992733L);
                boolean zAc46 = mobileConfigUnsafeContext.Ac4(36321121087079739L);
                Integer numA006 = AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596063451490L);
                boolean zAc47 = mobileConfigUnsafeContext.Ac4(36321121086686520L);
                boolean zAc48 = mobileConfigUnsafeContext.Ac4(36321121086424375L);
                Integer numA007 = AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596063058270L);
                boolean zAc49 = mobileConfigUnsafeContext.Ac4(36321121086227766L);
                DgwConfig dgwConfig = new DgwConfig(numA00, Boolean.valueOf(zAc4), Boolean.valueOf(zAc42), null, Boolean.valueOf(zAc43), new DgwLoggerConfig(Boolean.valueOf(zAc44), null, null, null, null, true, numValueOf, numValueOf, null), numA002, numA003, Boolean.valueOf(zAc45), numValueOf2, numA004, numA005, Boolean.valueOf(zAc46), null, numA006, Boolean.valueOf(zAc47), Boolean.valueOf(zAc48), numA007, Boolean.valueOf(zAc49), AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596064106854L), AbstractC46063LpC.A00(mobileConfigUnsafeContext, 36602596064041317L), null);
                C46431M0g c46431M0g = new C46431M0g();
                String str2 = C1CL.A02(fbUserSession3).mAuthToken;
                if (str2 == null) {
                    throw AnonymousClass001.A0O();
                }
                c21116A8y.A01 = DgwSignalingTransportProxyFactory.CProxy.createProxy(c46431M0g, dGWClientA00, scheduledExecutorServiceA00, dgwConfig, new DgwAuth(1, str2, ((FbUserSessionImpl) fbUserSession3).A02));
                if (C18N.A1X(C1CO.A08(), 36321121088062788L)) {
                    ((C29561Jx) C272118f.A01(67657)).A00(c21116A8y);
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c21116A8y.A01;
            case 1533:
                return new M1N();
            case 1534:
                return new C49347NmX();
            case 1535:
                Context contextA0C9 = AbstractC165647oU.A0C(obj);
                ViewOnAttachStateChangeListenerC48795Nb8 viewOnAttachStateChangeListenerC48795Nb8 = new ViewOnAttachStateChangeListenerC48795Nb8();
                viewOnAttachStateChangeListenerC48795Nb8.A00 = contextA0C9;
                viewOnAttachStateChangeListenerC48795Nb8.A06 = C273318u.A01(contextA0C9, 65765);
                viewOnAttachStateChangeListenerC48795Nb8.A05 = C273518x.A00(67647);
                c49186Nit = viewOnAttachStateChangeListenerC48795Nb8;
                break;
            case 1536:
                return new C21059A0m();
            case 1537:
                return new C48370N0n();
            case 1538:
                return new C46235LuT();
            case 1539:
                return new C46236LuU();
            case 1540:
                return new C46241LuZ();
            case 1541:
                return new C46239LuX();
            case 1542:
                return new C46238LuW();
            case 1543:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                C49307Nlm c49307Nlm = new C49307Nlm();
                c49307Nlm.A01 = c1AeA0D4;
                c49307Nlm.A02 = C273518x.A00(67668);
                c49186Nit = c49307Nlm;
                break;
            case 1544:
                return new C49305Nlk();
            case 1545:
                return new C473926n();
            case 1546:
                return new G84();
            case 1547:
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                C46906MVt c46906MVt = new C46906MVt();
                Context contextA002 = FbInjector.A00();
                c46906MVt.A00 = contextA002;
                c46906MVt.A02 = (C49Y) AbstractC93734aB.A12(contextA002);
                c46906MVt.A03 = AbstractC44811L6q.A0C();
                NNH nnh = (NNH) C272118f.A01(132535);
                c46906MVt.A04 = nnh;
                c46906MVt.A05 = (C117485fd) C272118f.A01(132635);
                c46906MVt.A08 = (C48370N0n) C272118f.A01(132609);
                c46906MVt.A01 = fbUserSession4;
                c46906MVt.A06 = (ResumableUploadCallableFactory) C1C7.A04(fbUserSession4, 132636);
                c46906MVt.A09 = (N3R) C1C7.A04(fbUserSession4, 132661);
                c46906MVt.A07 = (C49021NfA) C1C7.A04(fbUserSession4, 132637);
                C24750yX.A0G(fbUserSession4, 0);
                nnh.A02.DDo(C0RG.A0N, C0RG.A01, new OBX(fbUserSession4, nnh), "SetupPurgeNetworkBandwidthSharedPrefsBroadcastReceiver");
                c49186Nit = c46906MVt;
                break;
            case 1548:
                return new C117235fD((FbUserSession) obj);
            case 1549:
                return new C117415fW();
            case 1550:
                return new C117405fV();
            case 1551:
                return new C117425fX((FbUserSession) obj);
            case 1552:
                return new C5fG();
            case 1553:
                return new C117255fF();
            case 1554:
                return new C117495fe();
            case 1555:
                return new C117515fg((FbUserSession) obj);
            case 1556:
                return new C117265fH();
            case 1557:
                return new C117395fU();
            case 1558:
                return new C117475fc((FbUserSession) obj);
            case 1559:
                return new C117455fa((FbUserSession) obj);
            case 1560:
                return new C34918GhX();
            case 1561:
                return new GPI();
            case 1562:
                return new C49457Nod();
            case 1563:
                return new C117485fd();
            case 1564:
                return new ResumableUploadCallableFactory();
            case 1565:
                return new C49021NfA();
            case 1566:
                return new C34431GRk();
            case 1567:
                return new C117295fK();
            case 1568:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                MWC mwc = new MWC();
                mwc.A01 = fbUserSessionA0A8;
                mwc.A03 = AbstractC165627oS.A0N();
                mwc.A04 = (C5RA) C272118f.A01(65736);
                mwc.A0F = (C34931Ghk) AbstractC272018e.A05(132647);
                mwc.A05 = AbstractC93734aB.A0d();
                Context contextA0D2 = C18N.A0D();
                mwc.A00 = contextA0D2;
                mwc.A02 = (C49Y) AbstractC93734aB.A12(contextA0D2);
                mwc.A07 = C273518x.A00(16397);
                mwc.A0I = (N3R) C1C7.A05(fbUserSessionA0A8, 132661);
                mwc.A0E = (MYH) C1C7.A05(fbUserSessionA0A8, 132646);
                mwc.A0D = (NNH) C272118f.A01(132535);
                mwc.A0G = (C48370N0n) C272118f.A01(132609);
                mwc.A0H = (C117295fK) C272118f.A01(132639);
                mwc.A0C = (C104134tx) C272118f.A01(49410);
                mwc.A0B = C273318u.A00(66038);
                mwc.A09 = C273518x.A00(100973);
                mwc.A06 = AbstractC165607oQ.A0O();
                mwc.A08 = C273518x.A00(132635);
                mwc.A0A = C273518x.A00(65825);
                c49186Nit = mwc;
                break;
            case 1569:
                return new EFZ();
            case 1570:
                return new NDS();
            case 1571:
                return new C117435fY();
            case 1572:
                return new C117445fZ((FbUserSession) obj);
            default:
                return A09(obj, c45u, i, i2);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49186Nit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0133, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A08(), 36314347919712634L) != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0141, code lost:
    
        if (((p000X.C40691qE) p000X.C272118f.A01(16674)).A06("location_interstitial") != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x014b, code lost:
    
        if (p000X.AbstractC44810L6p.A00(r5.A00, com.google.android.gms.common.GoogleApiAvailability.A00) != 0) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x014d, code lost:
    
        r0 = p000X.EnumC46554MFf.GOOGLE_PLAY;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A09(Object obj, C45U c45u, int i, int i2) {
        int i3;
        int i4;
        C49274Nl5 c49274Nl5;
        C49334NmJ c49334NmJ;
        C49335NmK c49335NmK;
        MYH myh;
        C49331NmG c49331NmG;
        Gg2 gg2;
        EnumC46554MFf enumC46554MFf;
        int i5;
        EnumC46554MFf enumC46554MFf2;
        int i6;
        switch (i2) {
            case 1573:
                return new C34314GHu();
            case 1574:
                FbUserSession fbUserSession = (FbUserSession) obj;
                MYH myh2 = new MYH();
                myh2.A03 = C271818c.A00(16424);
                myh2.A06 = (G84) AbstractC272018e.A05(132618);
                myh2.A08 = (C54492bp) C272118f.A01(66076);
                myh2.A04 = C271818c.A00(131281);
                myh2.A05 = C271818c.A00(65825);
                myh2.A02 = fbUserSession;
                myh2.A07 = (C46906MVt) C1C7.A04(fbUserSession, 132619);
                myh2.A09 = AbstractC44815L6u.A0Y();
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                myh2.A00 = C1Vd.A00(AbstractC47576Mkg.A00, interfaceC90164IoA08, 40);
                myh2.A01 = C1Vd.A00(AbstractC47576Mkg.A01, interfaceC90164IoA08, 65);
                myh = myh2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1575:
                return new C34931Ghk();
            case 1576:
                return new C117275fI();
            case 1577:
                return new C34338GIu();
            case 1578:
                return new Mz5();
            case 1579:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                MWD mwd = new MWD();
                mwd.A0C = C271818c.A00(65733);
                Context contextA00 = FbInjector.A00();
                mwd.A01 = contextA00;
                mwd.A0B = C271918d.A00(148398);
                mwd.A08 = C271818c.A00(132639);
                mwd.A02 = new C0SJ(0);
                mwd.A06 = C271918d.A00(443);
                mwd.A05 = AbstractC44811L6q.A0C();
                Context contextA002 = FbInjector.A00();
                mwd.A00 = contextA002;
                mwd.A07 = ECF.A0U(contextA002, 65619);
                mwd.A0D = C271818c.A00(132638);
                mwd.A09 = C271918d.A00(132624);
                mwd.A0E = C271918d.A00(69586);
                mwd.A04 = C271818c.A00(131281);
                mwd.A0A = C271818c.A00(148399);
                C117345fP c117345fP = AbstractC53315QBw.A00;
                C24750yX.A0G(c117345fP, 2);
                mwd.A0H = new C54553RAo(contextA00, c117345fP, false);
                mwd.A0I = new C54549RAk();
                mwd.A0J = new RBP(c117345fP);
                mwd.A03 = fbUserSession2;
                mwd.A0G = AbstractC36435HSq.A0s(441).A0h(fbUserSession2);
                mwd.A0F = AbstractC36435HSq.A0s(440).A0g(fbUserSession2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mwd;
            case 1580:
                return C1C7.A04((AnonymousClass473) obj, 132620);
            case 1581:
                return new MediaUploadManagerAppJob();
            case 1582:
                Gg2 gg22 = new Gg2();
                Context contextA003 = FbInjector.A00();
                gg22.A00 = contextA003;
                gg22.A02 = (C49Y) AbstractC93734aB.A12(contextA003);
                gg22.A03 = (C117295fK) C272118f.A01(132639);
                gg22.A05 = (HOL) C28231Dh.A01(gg22.A00, 16843);
                gg22.A04 = (C117365fR) C272118f.A01(49526);
                gg22.A01 = (FbUserSession) obj;
                gg2 = gg22;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1583:
                C49331NmG c49331NmG2 = new C49331NmG();
                c49331NmG2.A02 = (C48657NEw) C272118f.A01(132662);
                c49331NmG2.A04 = (C5VN) C272118f.A01(49287);
                c49331NmG2.A01 = AbstractC93744aC.A0G();
                c49331NmG2.A03 = (C117295fK) C272118f.A01(132639);
                c49331NmG2.A00 = (FbUserSession) obj;
                c49331NmG = c49331NmG2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1584:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C49333NmI c49333NmI = new C49333NmI();
                Context contextA004 = FbInjector.A00();
                c49333NmI.A00 = contextA004;
                c49333NmI.A01 = ECF.A0U(contextA004, 65619);
                c49333NmI.A02 = C271918d.A00(132624);
                c49333NmI.A03 = (MWC) C1C7.A04(anonymousClass473, 132640);
                c49333NmI.A04 = (N3R) C1C7.A04(anonymousClass473, 132661);
                gg2 = c49333NmI;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1585:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C49334NmJ c49334NmJ2 = new C49334NmJ();
                c49334NmJ2.A0D = C271918d.A00(132669);
                c49334NmJ2.A0E = C271818c.A00(148416);
                c49334NmJ2.A0F = C271818c.A00(148406);
                Context contextA005 = FbInjector.A00();
                c49334NmJ2.A00 = contextA005;
                c49334NmJ2.A03 = C271818c.A00(131281);
                c49334NmJ2.A04 = ECF.A0U(contextA005, 65619);
                c49334NmJ2.A07 = C271818c.A00(132639);
                c49334NmJ2.A06 = C271818c.A00(49287);
                c49334NmJ2.A05 = C271918d.A00(132641);
                c49334NmJ2.A0B = C271918d.A00(115479);
                C271818c c271818cA00 = C271818c.A00(132642);
                c49334NmJ2.A0C = c271818cA00;
                c49334NmJ2.A0A = C271818c.A00(16437);
                c49334NmJ2.A08 = C271918d.A00(132624);
                c49334NmJ2.A09 = C271918d.A00(131322);
                c49334NmJ2.A01 = fbUserSession3;
                c49334NmJ2.A02 = (N22) C1C7.A04(fbUserSession3, 114893);
                c49334NmJ2.A0G = new N1V();
                c49334NmJ2.A0H = Boolean.valueOf(AbstractC1277960g.A00(fbUserSession3));
                NNH nnh = ((NDS) c271818cA00.get()).A03;
                C24750yX.A0G(fbUserSession3, 0);
                nnh.A02.DDo(C0RG.A0N, C0RG.A01, new OBX(fbUserSession3, nnh), "SetupPurgeNetworkBandwidthSharedPrefsBroadcastReceiver");
                i3 = 0;
                c49334NmJ = c49334NmJ2;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                return c49334NmJ;
            case 1586:
                FbUserSession fbUserSession4 = (FbUserSession) obj;
                C49335NmK c49335NmK2 = new C49335NmK();
                c49335NmK2.A05 = (C5VN) C272118f.A01(49287);
                c49335NmK2.A02 = (EFZ) AbstractC272018e.A05(132641);
                c49335NmK2.A03 = (Mz5) AbstractC272018e.A05(132650);
                c49335NmK2.A01 = AbstractC36435HSq.A0s(442);
                c49335NmK2.A00 = fbUserSession4;
                c49335NmK2.A04 = (N3R) C1C7.A04(fbUserSession4, 132661);
                C31701Wa c31701Wa = new C31701Wa();
                c31701Wa.A05(2L, TimeUnit.DAYS);
                c49335NmK2.A06 = c31701Wa.A02();
                c49335NmK = c49335NmK2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49335NmK;
            case 1587:
                R4S r4s = new R4S();
                Context contextA006 = FbInjector.A00();
                r4s.A00 = contextA006;
                r4s.A02 = ECF.A0U(contextA006, 65619);
                r4s.A01 = (FbUserSession) obj;
                gg2 = r4s;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1588:
                FbUserSession fbUserSession5 = (FbUserSession) obj;
                R4T r4t = new R4T();
                Context contextA007 = FbInjector.A00();
                r4t.A00 = contextA007;
                r4t.A04 = ECF.A0U(contextA007, 65619);
                r4t.A02 = C271818c.A00(49410);
                r4t.A05 = C271818c.A00(132639);
                r4t.A01 = fbUserSession5;
                r4t.A06 = AbstractC93734aB.A0L(fbUserSession5, 132661);
                r4t.A03 = new C29931Lm(fbUserSession5, 132651);
                gg2 = r4t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1589:
                return new N3R();
            case 1590:
                return new C48657NEw();
            case 1591:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                C46897MVf c46897MVf = new C46897MVf();
                c46897MVf.A03 = c1AeA0D;
                c46897MVf.A05 = (InterfaceC55713RnE) C272118f.A01(114781);
                c46897MVf.A07 = (C53519QMg) C272118f.A01(148416);
                c46897MVf.A01 = AbstractC44814L6t.A0F();
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                c46897MVf.A02 = (HTL) AbstractC272018e.A09(interfaceC76673fl, 115479);
                c46897MVf.A06 = (FgH) AbstractC272018e.A09(interfaceC76673fl, 99068);
                c46897MVf.A00 = ECI.A09(interfaceC76673fl);
                c46897MVf.A04 = C1CO.A08();
                myh = c46897MVf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1592:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C46857MTc c46857MTc = new C46857MTc();
                c46857MTc.A01 = c1AeA0D2;
                c46857MTc.A02 = C273518x.A00(16397);
                c46857MTc.A03 = new ConcurrentHashMap();
                c46857MTc.A00 = (HTL) AbstractC93744aC.A0f(c1AeA0D2, 400);
                c49331NmG = c46857MTc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1593:
                return new C48259MyB();
            case 1594:
                return new C47164MdT();
            case 1595:
                return new NjH();
            case 1596:
                return new C117465fb();
            case 1597:
                return new QNJ();
            case 1598:
                return new AbstractC44836L7t() { // from class: X.4NV
                    public final C0M4 A00 = C273518x.A00(131091);

                    @Override // p000X.C44837L7u, p000X.AbstractC50878OgF
                    public C83373ty A01() {
                        C0M4 c0m4 = this.A00;
                        int iA00 = C1Vd.A00(AbstractC91294Nz.A03, C18N.A0N(c0m4), HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
                        return new C83373ty(C1Vd.A00(AbstractC91294Nz.A01, C18N.A0N(c0m4), 30), iA00, 737280, C1Vd.A00(AbstractC91294Nz.A02, C18N.A0N(c0m4), 2), -1, false);
                    }
                };
            case 1599:
                return new C46240LuY();
            case 1600:
                return new C46451M1z();
            case 1601:
                NOx nOx = new NOx();
                nOx.A08 = C0RG.A00;
                nOx.A01 = (FbUserSession) obj;
                C47775Mnz c47775Mnz = (C47775Mnz) AbstractC272018e.A05(132675);
                NDA nda = (NDA) AbstractC93744aC.A0b(132674);
                Executor executorA17 = ECH.A17();
                C1CI c1ci = (C1CI) C272118f.A01(16424);
                C2NI c2ni = (C2NI) AbstractC93744aC.A0b(67092);
                C44818L6z c44818L6z = new C44818L6z(nOx, 23);
                C35291fi c35291fiA0C = AbstractC44814L6t.A0C();
                nOx.A05 = c47775Mnz;
                nOx.A04 = nda;
                nOx.A09 = executorA17;
                nOx.A02 = c1ci;
                nOx.A07 = c2ni;
                nOx.A0A = c44818L6z;
                nOx.A03 = AbstractC93744aC.A0I(66317);
                nOx.A00 = c35291fiA0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return nOx;
            case 1602:
                return new NDA();
            case 1603:
                return new C47775Mnz();
            case 1604:
                LIT lit = new LIT((Context) AbstractC272018e.A06(66026));
                Context context = (Context) AbstractC272018e.A06(66026);
                C06I c06iA0p = AbstractC44812L6r.A0p();
                lit.A00 = context;
                lit.A01 = c06iA0p;
                C48772Nah.A00(lit, 15);
                lit.setTitle(2132030916);
                gg2 = lit;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1605:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                MY8 my8 = new MY8();
                my8.A00 = c1AeA0D3;
                my8.A01 = AbstractC165607oQ.A0K();
                my8.A07 = C273518x.A00(81950);
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D3.A00.A00;
                my8.A03 = C273318u.A03(interfaceC76673fl2, 147496);
                my8.A05 = C273318u.A03(interfaceC76673fl2, 66265);
                my8.A06 = AbstractC44813L6s.A0G();
                my8.A02 = C273318u.A03(interfaceC76673fl2, 49419);
                my8.A04 = C273318u.A03(interfaceC76673fl2, 66026);
                myh = my8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1606:
                return new C47964MrF();
            case 1607:
                return new N6J();
            case 1608:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                C41721JmR c41721JmR = new C41721JmR();
                c41721JmR.A00 = contextA0C;
                c41721JmR.A03 = C27791Ba.A00(contextA0C, 132801);
                c41721JmR.A04 = C27791Ba.A00(contextA0C, 115417);
                c41721JmR.A01 = AbstractC165627oS.A0N();
                c41721JmR.A02 = ECF.A0Y();
                c41721JmR.A05 = ((C47838Mp9) C273418w.A0D(c41721JmR.A03)).A00;
                c49331NmG = c41721JmR;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1609:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                MU1 mu1 = new MU1();
                mu1.A00 = c1AeA0D4;
                mu1.A02 = AbstractC22354AkF.A0A();
                mu1.A01 = ECF.A0Y();
                mu1.A03 = AbstractC165647oU.A0L(c1AeA0D4, 132476);
                c49331NmG = mu1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1610:
                return new C47840MpB();
            case 1611:
                return new C47975MrQ();
            case 1612:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                MUY muy = new MUY();
                muy.A01 = c1AeA0D5;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D5.A00.A00;
                muy.A04 = C273318u.A03(interfaceC76673fl3, 66265);
                muy.A03 = C273318u.A03(interfaceC76673fl3, 132476);
                muy.A02 = AbstractC22354AkF.A0A();
                muy.A00 = C273318u.A03(interfaceC76673fl3, 66026);
                myh = muy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1613:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                C46876MUa c46876MUa = new C46876MUa();
                c46876MUa.A01 = c1AeA0D6;
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D6.A00.A00;
                Context contextA07 = AbstractC165607oQ.A07(interfaceC76673fl4);
                c46876MUa.A00 = contextA07;
                c46876MUa.A03 = C273318u.A03(interfaceC76673fl4, 49277);
                c46876MUa.A02 = AbstractC93734aB.A0W();
                c46876MUa.A04 = C47838Mp9.A00(contextA07);
                myh = c46876MUa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1614:
                C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                C46877MUb c46877MUb = new C46877MUb();
                c46877MUb.A01 = c1AeA0D7;
                InterfaceC76673fl interfaceC76673fl5 = c1AeA0D7.A00.A00;
                c46877MUb.A00 = AbstractC165607oQ.A07(interfaceC76673fl5);
                c46877MUb.A04 = C273318u.A03(interfaceC76673fl5, 49277);
                c46877MUb.A02 = AbstractC93734aB.A0W();
                c46877MUb.A03 = C273318u.A03(interfaceC76673fl5, 66265);
                gg2 = c46877MUb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1615:
                C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                MUZ muz = new MUZ();
                muz.A01 = c1AeA0D8;
                InterfaceC76673fl interfaceC76673fl6 = c1AeA0D8.A00.A00;
                Context contextA072 = AbstractC165607oQ.A07(interfaceC76673fl6);
                muz.A00 = contextA072;
                muz.A03 = C273318u.A03(interfaceC76673fl6, 49277);
                muz.A02 = AbstractC93734aB.A0W();
                muz.A04 = C47838Mp9.A00(contextA072);
                myh = muz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1616:
                return new C47363Mgs();
            case 1617:
                return new C47841MpC();
            case 1618:
                return new C34060G2l();
            case 1619:
                C1Ae c1AeA0D9 = AbstractC93764aE.A0D(c45u);
                C46938MXc c46938MXc = new C46938MXc();
                c46938MXc.A00 = c1AeA0D9;
                InterfaceC76673fl interfaceC76673fl7 = c1AeA0D9.A00.A00;
                c46938MXc.A03 = (User) AbstractC272018e.A09(interfaceC76673fl7, 66265);
                c46938MXc.A01 = AbstractC44813L6s.A0G();
                c46938MXc.A02 = C47838Mp9.A00(ECI.A09(interfaceC76673fl7));
                myh = c46938MXc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1620:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                MX0 mx0 = new MX0();
                mx0.A00 = contextA0C2;
                mx0.A01 = AbstractC22354AkF.A0A();
                c49331NmG = mx0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1621:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                C26179CWi c26179CWi = new C26179CWi();
                c26179CWi.A00 = contextA0C3;
                c26179CWi.A01 = AbstractC22354AkF.A0A();
                c49331NmG = c26179CWi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1622:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                C46935MWz c46935MWz = new C46935MWz();
                c46935MWz.A00 = contextA0C4;
                c46935MWz.A01 = AbstractC22354AkF.A0A();
                c49331NmG = c46935MWz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1623:
                return new C5Fa();
            case 1624:
                return new C57412hj();
            case 1625:
                return new C48646NEg();
            case 1626:
                return new C5F5();
            case 1627:
                C46890MUw c46890MUw = new C46890MUw();
                c46890MUw.A04 = C271818c.A00(131804);
                c46890MUw.A03 = C271818c.A00(115238);
                c46890MUw.A02 = C271818c.A00(115240);
                c46890MUw.A01 = AbstractC93744aC.A0F();
                c46890MUw.A00 = ECG.A0F(66203);
                c46890MUw.A05 = c45u.BBz();
                c49331NmG = c46890MUw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1628:
                return new C46212Ltp();
            case 1629:
                return new C46213Ltq();
            case 1630:
                return new C47677MmN();
            case 1631:
                return new NFS();
            case 1632:
                return new NLV();
            case 1633:
                return new C48174MvI();
            case 1634:
                return new C48631NDf();
            case 1635:
                return new C47918MqT();
            case 1636:
                return new LM7();
            case 1637:
                return new C47181Mdo();
            case 1638:
                return new C49539NqG();
            case 1639:
                return new C49538NqF();
            case 1640:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                C48197Mvm c48197Mvm = new C48197Mvm();
                c48197Mvm.A01 = fbUserSessionA0A;
                c48197Mvm.A00 = FbInjector.A00();
                c48197Mvm.A09 = (InterfaceC873644t) AbstractC272018e.A05(66224);
                c48197Mvm.A08 = (NativeTigonServiceHolder) C272118f.A01(49160);
                GraphQLService graphQLService = (GraphQLService) C1C7.A05(fbUserSessionA0A, 131257);
                c48197Mvm.A04 = graphQLService;
                c48197Mvm.A02 = (AndroidAsyncExecutorFactory) C272118f.A01(65786);
                c48197Mvm.A07 = AbstractC44812L6r.A0q();
                c48197Mvm.A06 = (DefaultVoltronModuleLoaderImpl) C272118f.A01(49443);
                c48197Mvm.A0A = C18N.A10();
                c48197Mvm.A05 = AbstractC29061Hl.A02(fbUserSessionA0A, 132714);
                C24750yX.A0K(graphQLService, "null cannot be cast to non-null type com.facebook.graphservice.fb.GraphQLServiceDecorator");
                GraphQLService graphQLService2 = ((GraphQLServiceDecorator) graphQLService).A00;
                C24750yX.A0K(graphQLService2, "null cannot be cast to non-null type com.facebook.graphservice.fb.GraphQLServiceJNI");
                c48197Mvm.A03 = (GraphQLServiceJNI) graphQLService2;
                gg2 = c48197Mvm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1641:
                C48197Mvm c48197Mvm2 = (C48197Mvm) C1C7.A05(AbstractC165617oR.A0i(obj), 132712);
                InterfaceC056402f interfaceC056402fA00 = ((C32451Zy) C272118f.A01(65673)).A00(1706177295);
                C5GU c5gu = new C5GU((LightweightQuickPerformanceLogger) C272118f.A01(131128), 1011494143);
                C24750yX.A0G(interfaceC056402fA00, 1);
                MR2 mr2 = new MR2();
                mr2.A00 = interfaceC056402fA00;
                mr2.A01 = "dcp_pytorch_manager";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C24750yX.A0G(c48197Mvm2, 1);
                N25 n25 = new N25();
                n25.A00 = c48197Mvm2;
                n25.A02 = mr2;
                n25.A01 = c5gu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return n25;
            case 1642:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                C46809MQz c46809MQz = new C46809MQz();
                c46809MQz.A00 = fbUserSessionA0A2;
                c46809MQz.A01 = C1CO.A03();
                c49331NmG = c46809MQz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1643:
                return new C47256Mf5();
            case 1644:
                FbUserSession fbUserSession6 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession6, 0);
                MV8 mv8 = new MV8();
                mv8.A01 = fbUserSession6;
                mv8.A04 = new Nt6(fbUserSession6);
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                if (qPLInstance == null) {
                    throw AnonymousClass001.A0O();
                }
                mv8.A05 = qPLInstance;
                NtR ntR = new NtR();
                ntR.A00 = fbUserSession6;
                NtT ntT = new NtT();
                ntT.A00 = fbUserSession6;
                ntT.A01 = C1CO.A03();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ntR.A01 = ntT;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C46965MYk c46965MYk = new C46965MYk();
                c46965MYk.A00 = ntR;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mv8.A03 = c46965MYk;
                mv8.A00 = C18N.A0D();
                mv8.A02 = AbstractC29061Hl.A02(fbUserSession6, 83268);
                i4 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C49274Nl5 c49274Nl52 = new C49274Nl5();
                c49274Nl52.A02 = mv8;
                c49274Nl5 = c49274Nl52;
                C$StoreFenceHelper.DUMMY_VOLATILE = i4;
                ((AnonymousClass456) C272118f.A01(65878)).CmS(c49274Nl5);
                return c49274Nl5;
            case 1645:
                return new M4ANERAppJob();
            case 1646:
                FbUserSession fbUserSession7 = (FbUserSession) obj;
                C24750yX.A0G(fbUserSession7, 0);
                C46864MTo c46864MTo = new C46864MTo();
                c46864MTo.A01 = fbUserSession7;
                c46864MTo.A02 = new Nt7(fbUserSession7);
                QuickPerformanceLogger qPLInstance2 = QuickPerformanceLoggerProvider.getQPLInstance();
                if (qPLInstance2 == null) {
                    throw AnonymousClass001.A0O();
                }
                c46864MTo.A03 = qPLInstance2;
                c46864MTo.A00 = C18N.A0D();
                i4 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C49275Nl7 c49275Nl7 = new C49275Nl7();
                c49275Nl7.A01 = c46864MTo;
                c49274Nl5 = c49275Nl7;
                C$StoreFenceHelper.DUMMY_VOLATILE = i4;
                ((AnonymousClass456) C272118f.A01(65878)).CmS(c49274Nl5);
                return c49274Nl5;
            case 1647:
                return new C168547uP();
            case 1648:
                return new C47783MoB();
            case 1649:
                return new C48031MsQ();
            case 1650:
                return new C48981NeS();
            case 1651:
                C272118f.A01(66298);
                FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
                C271818c c271818cA002 = C271818c.A00(98654);
                C17890lF c17890lFA00 = C17890lF.A00();
                C24750yX.A0C(c17890lFA00);
                if (!c17890lFA00.A05()) {
                    return null;
                }
                C46788MPu c46788MPu = new C46788MPu();
                c46788MPu.A01 = fbSharedPreferencesA0W;
                c46788MPu.A00 = c271818cA002;
                c49331NmG = c46788MPu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1652:
                return new C52572Vr();
            case 1653:
                return new N2W();
            case 1654:
                return new GSm();
            case 1655:
                return new NLS();
            case 1656:
                return new C49182Nio();
            case 1657:
                return C53673QWf.A00();
            case 1658:
                C22A c22a = (C22A) AbstractC29061Hl.A06(C18P.A0K(), 66213);
                C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
                C48456N5w c48456N5w = (C48456N5w) AbstractC272018e.A05(132732);
                C48302Myu c48302Myu = (C48302Myu) C272118f.A01(82324);
                AbstractC22363AkO.A1U(c22a, c30851Pw, c48456N5w, c48302Myu);
                EbPasskeyRestoreApi ebPasskeyRestoreApi = new EbPasskeyRestoreApi();
                ebPasskeyRestoreApi.A00 = c22a;
                ebPasskeyRestoreApi.A02 = c30851Pw;
                ebPasskeyRestoreApi.A04 = c48456N5w;
                ebPasskeyRestoreApi.A01 = c48302Myu;
                c49331NmG = ebPasskeyRestoreApi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1659:
                C22A c22a2 = (C22A) AbstractC29061Hl.A06(C18P.A0K(), 66213);
                C30851Pw c30851Pw2 = (C30851Pw) C272118f.A01(114698);
                C48456N5w c48456N5w2 = (C48456N5w) AbstractC272018e.A05(132732);
                C48302Myu c48302Myu2 = (C48302Myu) C272118f.A01(82324);
                AbstractC22363AkO.A1U(c22a2, c30851Pw2, c48456N5w2, c48302Myu2);
                EbPasskeySetupApi ebPasskeySetupApi = new EbPasskeySetupApi();
                ebPasskeySetupApi.A00 = c22a2;
                ebPasskeySetupApi.A02 = c30851Pw2;
                ebPasskeySetupApi.A03 = c48456N5w2;
                ebPasskeySetupApi.A01 = c48302Myu2;
                c49331NmG = ebPasskeySetupApi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1660:
                return new C48456N5w();
            case 1661:
                return new ND7();
            case 1662:
                FbUserSession fbUserSession8 = (FbUserSession) obj;
                C46980MZa c46980MZa = new C46980MZa();
                c46980MZa.A02 = C271818c.A00(132735);
                c46980MZa.A03 = C271818c.A00(99793);
                C271818c c271818cA003 = C271818c.A00(98700);
                c46980MZa.A04 = c271818cA003;
                c46980MZa.A01 = C271818c.A00(164249);
                c46980MZa.A00 = fbUserSession8;
                c271818cA003.get();
                c46980MZa.A05 = NLM.A03.A06(AbstractC10760Rg.A0Z(((FbUserSessionImpl) fbUserSession8).A02, "/"));
                myh = c46980MZa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1663:
                return new C47715Mn0();
            case 1664:
                LIQ liq = new LIQ(ECH.A03());
                C48773Nai.A00(liq, C272118f.A01(132737), 13);
                liq.setTitle(2132030685);
                return liq;
            case 1665:
                return new C55Z();
            case 1666:
                C49516Npp c49516Npp = new C49516Npp();
                Context contextA03 = ECH.A03();
                c49516Npp.A00 = contextA03;
                c49516Npp.A02 = (C47709Mmt) AbstractC272018e.A06(132739);
                c49516Npp.A04 = (C38441lR) AbstractC272018e.A06(98423);
                c49516Npp.A01 = (TelephonyManager) C28231Dh.A01(contextA03, 131203);
                c49516Npp.A03 = c45u.BBz();
                gg2 = c49516Npp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1667:
                return new C47709Mmt();
            case 1668:
                return new C99314kT();
            case 1669:
                return new NOJ();
            case 1670:
                return new N0M();
            case 1671:
                NON non = new NON();
                non.A06 = AnonymousClass001.A0S();
                non.A07 = C18N.A11();
                non.A0B = C0RG.A00;
                non.A04 = c45u.BBz();
                C48J c48j = (C48J) AbstractC272018e.A06(16442);
                C1CI c1ci2 = (C1CI) C272118f.A01(16424);
                C48672NGb c48672NGb = (C48672NGb) AbstractC272018e.A06(132745);
                C48204Mvt c48204Mvt = (C48204Mvt) AbstractC272018e.A06(132744);
                non.A01 = c48j;
                non.A00 = c1ci2;
                non.A02 = c48672NGb;
                non.A03 = c48204Mvt;
                c49335NmK = non;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49335NmK;
            case 1672:
                C48204Mvt c48204Mvt2 = new C48204Mvt();
                c48204Mvt2.A0C = false;
                c48204Mvt2.A09 = new AtomicBoolean();
                c48204Mvt2.A0A = new AtomicBoolean();
                ExecutorService executorService = (ExecutorService) C272118f.A01(16421);
                L9S l9s = (L9S) C272118f.A01(131280);
                C0NH c0nhA0D = C18O.A0D();
                C47130Mcq c47130Mcq = (C47130Mcq) AbstractC272018e.A06(132746);
                C133746Pz c133746Pz = (C133746Pz) C28231Dh.A01(ECH.A03(), 49494);
                C47129Mcp c47129Mcp = (C47129Mcp) AbstractC272018e.A06(132747);
                c48204Mvt2.A08 = executorService;
                c48204Mvt2.A05 = l9s;
                c48204Mvt2.A02 = c0nhA0D;
                c48204Mvt2.A04 = c47130Mcq;
                c48204Mvt2.A06 = c133746Pz;
                c48204Mvt2.A03 = c47129Mcp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c48204Mvt2;
            case 1673:
                C48672NGb c48672NGb2 = new C48672NGb();
                c48672NGb2.A02 = -1;
                c48672NGb2.A00 = -1;
                c48672NGb2.A01 = -1;
                c48672NGb2.A05 = EnumC46550MFa.A02;
                c48672NGb2.A0C = c45u.BBz();
                C93824aL c93824aL = (C93824aL) AbstractC272018e.A06(49153);
                C0NH c0nhA0D2 = C18O.A0D();
                FbSharedPreferences fbSharedPreferencesA0W2 = ECH.A0W();
                C133746Pz c133746Pz2 = (C133746Pz) C28231Dh.A01(ECH.A03(), 49494);
                HTL htl = (HTL) AbstractC272018e.A06(544);
                C47129Mcp c47129Mcp2 = (C47129Mcp) AbstractC272018e.A06(132747);
                Executor executorA172 = ECH.A17();
                c48672NGb2.A09 = c93824aL;
                c48672NGb2.A06 = c0nhA0D2;
                c48672NGb2.A0D = fbSharedPreferencesA0W2;
                c48672NGb2.A0E = c133746Pz2;
                c48672NGb2.A0B = htl;
                c48672NGb2.A07 = c47129Mcp2;
                c48672NGb2.A0F = executorA172;
                return c48672NGb2;
            case 1674:
                return new C47130Mcq();
            case 1675:
                return new C47129Mcp();
            case 1676:
                return ChipsetInfoUtil.THE_ONE;
            case 1677:
                return new ScreenSecureActionRegistrationAppJob();
            case 1678:
                C1Ae c1AeA0D10 = AbstractC93764aE.A0D(c45u);
                C46943MXk c46943MXk = new C46943MXk();
                c46943MXk.A02 = c1AeA0D10;
                InterfaceC76673fl interfaceC76673fl8 = c1AeA0D10.A00.A00;
                c46943MXk.A04 = C273318u.A03(interfaceC76673fl8, 65552);
                Handler handler = (Handler) AbstractC272018e.A09(interfaceC76673fl8, 16396);
                c46943MXk.A00 = handler;
                c46943MXk.A03 = C273318u.A03(interfaceC76673fl8, 66216);
                C273418w c273418wA0O = ECG.A0O(ECI.A09(interfaceC76673fl8));
                FbUserSession fbUserSession9 = C19p.A07;
                AbstractC93754aD.A1E(c46943MXk.A04);
                FbUserSession fbUserSessionA04 = C273418w.A04(c46943MXk.A04);
                C48220MwF c48220MwF = new C48220MwF();
                C133746Pz c133746PzA0e = ECH.A0e(c273418wA0O);
                C0NX c0nx = (C0NX) C273418w.A0D(c46943MXk.A03);
                C18Q.A0W(fbUserSessionA04, c133746PzA0e, c0nx);
                MS0 ms0 = new MS0();
                ms0.A00 = fbUserSessionA04;
                ms0.A02 = c133746PzA0e;
                ms0.A01 = c0nx;
                i3 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C48734NOj c48734NOj = new C48734NOj();
                c48734NOj.A03 = c48220MwF;
                c48734NOj.A02 = ms0;
                c48734NOj.A00 = handler;
                c48734NOj.A01 = fbUserSessionA04;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46943MXk.A01 = c48734NOj;
                c49334NmJ = c46943MXk;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                return c49334NmJ;
            case 1679:
                NFF nff = new NFF();
                nff.A02 = (JRU) C272118f.A01(115412);
                nff.A03 = (C47722Mn7) C272118f.A01(132752);
                nff.A00 = (C60192oE) C272118f.A01(16900);
                nff.A01 = c45u.BBz();
                ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A06(66264);
                AbstractC44812L6r.A0N();
                nff.A04 = viewerContext != null ? viewerContext.mAuthToken : AbstractC10760Rg.A0k("256002347743983", "|", AnonymousClass000.A00(8));
                myh = nff;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1680:
                return new C47722Mn7();
            case 1681:
                return new WearablesDeviceInfoCacheAppJob();
            case 1682:
                LIg lIg = new LIg(ECH.A03());
                lIg.A00 = c45u.BBz();
                lIg.A01 = ECH.A0W();
                C48772Nah.A00(lIg, 18);
                LIg.A00(lIg);
                c49331NmG = lIg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1683:
                LIS lis = new LIS((Context) AbstractC272018e.A06(66026));
                C48773Nai.A00(lis, AbstractC272018e.A06(66026), 16);
                lis.setTitle("Zero Rating Gatekeepers");
                return lis;
            case 1684:
                Context contextA0C5 = AbstractC165647oU.A0C(obj);
                C48171MvD c48171MvD = new C48171MvD();
                c48171MvD.A00 = contextA0C5;
                new Bundle();
                c48171MvD.A02 = new C47661Mm7();
                c48171MvD.A01 = new C47030Max();
                C08540Fu c08540FuA0E = C05A.A0E();
                c48171MvD.A04 = c08540FuA0E;
                Object obj2 = c08540FuA0E.get("lifetimeConfig");
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Pair<kotlin.String, com.facebook.analytics.structuredlogger.enums.IABAttentionFrameworkLevers>, kotlin.Int>");
                c48171MvD.A05 = C07260Aa.A02(obj2);
                Object obj3 = c08540FuA0E.get("perLeverConfig");
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Pair<kotlin.String, com.facebook.analytics.structuredlogger.enums.IABAttentionFrameworkLevers>, kotlin.Int>");
                c48171MvD.A06 = C07260Aa.A02(obj3);
                c48171MvD.A03 = AbstractC16250gj.A1H(AbstractC22356AkH.A1b("product_tracker", MKP.PRE_EXIT_HOOK, C18N.A17("autofill", MKP.AUTO_ENRTY_BOTTOM_SHEET)));
                C24750yX.A0K(c08540FuA0E.get("perSessionConfig"), "null cannot be cast to non-null type kotlin.Int");
                myh = c48171MvD;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1685:
                return new C48331MzR();
            case 1686:
                return new C49805Nzi();
            case 1687:
                return new C48010Ms1();
            case 1688:
                return new M0p();
            case 1689:
                C46939MXd c46939MXd = new C46939MXd();
                c46939MXd.A00 = ECH.A03();
                c46939MXd.A01 = (Handler) AbstractC272018e.A06(16396);
                c46939MXd.A03 = c45u.BBz();
                c49331NmG = c46939MXd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1690:
                C49559Nqa c49559Nqa = new C49559Nqa();
                c49559Nqa.A00 = (C46893MVa) AbstractC272018e.A06(132764);
                c49559Nqa.A01 = c45u.BBz();
                c49331NmG = c49559Nqa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1691:
                return new GKD();
            case 1692:
                C1Ae c1AeA0D11 = AbstractC93764aE.A0D(c45u);
                C46893MVa c46893MVa = new C46893MVa();
                c46893MVa.A02 = c1AeA0D11;
                InterfaceC76673fl interfaceC76673fl9 = c1AeA0D11.A00.A00;
                c46893MVa.A07 = C273318u.A03(interfaceC76673fl9, 65552);
                C273418w c273418wA03 = C273318u.A03(interfaceC76673fl9, 66026);
                c46893MVa.A04 = c273418wA03;
                c46893MVa.A05 = C27791Ba.A00((Context) C273418w.A0D(c273418wA03), 49494);
                c46893MVa.A03 = C273518x.A00(132537);
                c46893MVa.A06 = C273518x.A00(101252);
                FbUserSession fbUserSession10 = C19p.A07;
                FbUserSession fbUserSessionA042 = C273418w.A04(c46893MVa.A07);
                c46893MVa.A00 = fbUserSessionA042;
                Looper mainLooper = Looper.getMainLooper();
                C24750yX.A0C(mainLooper);
                c46893MVa.A01 = new HandlerC51361Orh(mainLooper, fbUserSessionA042, c46893MVa);
                myh = c46893MVa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1693:
                return new C47670MmG();
            case 1694:
                return new C45206LZj();
            case 1695:
                return new NDm();
            case 1696:
                return new C48628NDc();
            case 1697:
                return new NE1();
            case 1698:
                return new C48194Mvi();
            case 1699:
                return new C98644jE();
            case 1700:
                return new NGl();
            case 1701:
                return new NE5();
            case 1702:
                return new C48642NDx();
            case 1703:
                return new NDG();
            case 1704:
                return new NDH();
            case 1705:
                return new C48635NDn();
            case 1706:
                return new C48661NFd();
            case 1707:
                return new C47711Mmw();
            case 1708:
                Context context2 = (Context) obj;
                MRJ mrj = new MRJ();
                C271818c c271818cA004 = C271818c.A00(16469);
                C271818c c271818cA005 = C271818c.A00(16424);
                C271818c c271818cA006 = C271818c.A00(132785);
                FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context2);
                C47838Mp9 c47838Mp9 = (C47838Mp9) C28231Dh.A01(context2, 132801);
                mrj.A00 = c47838Mp9;
                C271918d c271918dA00 = C271918d.A00(132799);
                C271918d c271918dA0J = AbstractC22352AkD.A0J(context2, 132685);
                C271918d c271918dA0J2 = AbstractC22352AkD.A0J(context2, 132686);
                C271918d c271918dA002 = C271918d.A00(132683);
                C271918d c271918dA003 = C271918d.A00(132682);
                C271918d c271918dA0J3 = AbstractC22352AkD.A0J(context2, 132681);
                C271918d c271918dA0J4 = AbstractC22352AkD.A0J(context2, 132684);
                C27801Bb c27801BbA0U = ECF.A0U(context2, 132782);
                C27801Bb c27801BbA0U2 = ECF.A0U(context2, 115416);
                NH0 nh0 = c47838Mp9.A00;
                NQ6 nq6 = new NQ6();
                nq6.A0Q = AnonymousClass001.A0x();
                nq6.A0O = AnonymousClass001.A0t();
                nq6.A0P = AnonymousClass001.A0t();
                nq6.A0W = false;
                nq6.A0U = false;
                nq6.A00 = fbUserSessionA0N;
                nq6.A0D = nh0;
                nq6.A09 = c27801BbA0U;
                nq6.A06 = c27801BbA0U2;
                nq6.A05 = c271918dA00;
                nq6.A03 = c271918dA0J;
                nq6.A0B = c271918dA0J2;
                nq6.A04 = c271918dA002;
                nq6.A0C = c271918dA003;
                nq6.A02 = c271918dA0J3;
                nq6.A08 = c271818cA004;
                nq6.A01 = c271818cA005;
                nq6.A07 = c271918dA0J4;
                nq6.A0A = c271818cA006;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mrj.A01 = nq6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mrj;
            case 1709:
                return new C49151Nhb();
            case 1710:
                Context contextA0C6 = AbstractC165647oU.A0C(obj);
                NP2 np2 = new NP2();
                np2.A03 = contextA0C6;
                np2.A0B = C273518x.A00(65723);
                np2.A05 = AbstractC165607oQ.A0O();
                np2.A09 = C273318u.A00(115307);
                np2.A07 = AbstractC44813L6s.A0G();
                np2.A04 = C273518x.A00(16709);
                np2.A06 = AbstractC93734aB.A0X();
                np2.A0A = C273518x.A00(132781);
                np2.A08 = AbstractC165607oQ.A0P();
                np2.A0C = C273518x.A00(131979);
                np2.A0E = AnonymousClass001.A0w();
                np2.A0D = C47838Mp9.A00(contextA0C6);
                c49331NmG = np2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1711:
                return new C48288Myf();
            case 1712:
                Context contextA0C7 = AbstractC165647oU.A0C(obj);
                MXX mxx = new MXX();
                mxx.A00 = contextA0C7;
                mxx.A02 = AbstractC165607oQ.A0K();
                c49331NmG = mxx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1713:
                return new NPR();
            case 1714:
                return new C125685vp();
            case 1715:
                Context contextA0C8 = AbstractC165647oU.A0C(obj);
                MRI mri = new MRI();
                mri.A00 = contextA0C8;
                c49331NmG = mri;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1716:
                return new C48286Myd();
            case 1717:
                return new C48412N3v();
            case 1718:
                return new C48285Myc();
            case 1719:
                C1Ae c1AeA0D12 = AbstractC93764aE.A0D(c45u);
                GAR gar = new GAR();
                gar.A00 = c1AeA0D12;
                InterfaceC76673fl interfaceC76673fl10 = c1AeA0D12.A00.A00;
                gar.A02 = C273318u.A03(interfaceC76673fl10, 132690);
                gar.A01 = C273318u.A03(interfaceC76673fl10, 132788);
                myh = gar;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1720:
                Context context3 = (Context) obj;
                N11 n11 = new N11();
                n11.A03 = null;
                n11.A09 = false;
                n11.A08 = null;
                n11.A00 = context3;
                C47838Mp9 c47838Mp92 = (C47838Mp9) C28231Dh.A01(context3, 132801);
                n11.A02 = ECF.A0U(context3, 132680);
                n11.A04 = c47838Mp92.A00;
                LJT ljt = new LJT(context3, null, 0);
                View.inflate(ljt.getContext(), C01932._name_removed__res_0x7f1e069c, ljt);
                ljt.A00 = AbstractC22352AkD.A0R(ljt, R.id._name_removed__res_0x7f0b128a);
                n11.A07 = ljt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return n11;
            case 1721:
                return new C47355Mgk();
            case 1722:
                return new NFN();
            case 1723:
                Context contextA0C9 = AbstractC165647oU.A0C(obj);
                C46952MXu c46952MXu = new C46952MXu();
                c46952MXu.A00 = contextA0C9;
                c46952MXu.A02 = C27791Ba.A00(contextA0C9, 132782);
                c49331NmG = c46952MXu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1724:
                return new C48322MzG();
            case 1725:
                Context contextA0C10 = AbstractC165647oU.A0C(obj);
                LID lid = new LID(Looper.getMainLooper());
                lid.A00 = contextA0C10;
                lid.A0C = AbstractC93734aB.A0W();
                lid.A0G = C27791Ba.A00(contextA0C10, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                lid.A0F = AbstractC44813L6s.A0G();
                lid.A0H = C273518x.A00(131792);
                lid.A0D = C273318u.A00(16425);
                lid.A0E = C27791Ba.A00(contextA0C10, 65622);
                lid.A0J = C273518x.A00(132789);
                lid.A0I = C273518x.A00(132781);
                lid.A02 = C27791Ba.A00(contextA0C10, 132811);
                C27801Bb c27801BbA0U3 = ECF.A0U(contextA0C10, 132780);
                lid.A09 = C27791Ba.A00(contextA0C10, 132803);
                C27801Bb c27801BbA0U4 = ECF.A0U(contextA0C10, 132801);
                lid.A08 = C27791Ba.A00(contextA0C10, 132782);
                lid.A0B = C27791Ba.A00(contextA0C10, 132795);
                lid.A04 = C27791Ba.A00(contextA0C10, 115416);
                lid.A07 = C27791Ba.A00(contextA0C10, 132566);
                lid.A06 = C27791Ba.A00(contextA0C10, 132804);
                lid.A01 = C27791Ba.A00(contextA0C10, 115310);
                lid.A05 = C27791Ba.A00(contextA0C10, 132694);
                lid.A0A = C27791Ba.A00(contextA0C10, 115509);
                lid.A0K = ((C47838Mp9) c27801BbA0U4.get()).A00;
                lid.A0L = ((MRJ) c27801BbA0U3.get()).A01;
                lid.A03 = C273518x.A00(131140);
                c49331NmG = lid;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1726:
                return new InstantGamePlayIntentHandler();
            case 1727:
                return new C48382N1l();
            case 1728:
                Context context4 = (Context) obj;
                MZ2 mz2 = new MZ2();
                mz2.A00 = context4;
                mz2.A01 = AbstractC22352AkD.A0J(context4, 115153);
                mz2.A02 = ((C47838Mp9) C28231Dh.A01(context4, 132801)).A00;
                mz2.A03 = ((MRJ) C28231Dh.A01(context4, 132780)).A01;
                return mz2;
            case 1729:
                Context context5 = (Context) obj;
                C47838Mp9 c47838Mp93 = new C47838Mp9();
                C271818c c271818cA007 = C271818c.A00(16424);
                C27801Bb c27801BbA0U5 = ECF.A0U(context5, 132782);
                C271918d c271918dA0J5 = AbstractC22352AkD.A0J(context5, 132809);
                C271918d c271918dA0J6 = AbstractC22352AkD.A0J(context5, 98773);
                FbUserSession fbUserSessionA0N2 = AbstractC93754aD.A0N(context5);
                NH0 nh02 = new NH0();
                nh02.A03 = C271818c.A00(132781);
                Integer num = C0RG.A00;
                nh02.A0E = num;
                nh02.A0P = false;
                nh02.A0Q = false;
                nh02.A0L = null;
                nh02.A00 = fbUserSessionA0N2;
                nh02.A02 = c271918dA0J5;
                nh02.A05 = c271918dA0J6;
                nh02.A01 = c271818cA007;
                nh02.A04 = c27801BbA0U5;
                nh02.A0E = num;
                nh02.A0B = new N36(new N00());
                nh02.A0O = AnonymousClass001.A0w();
                nh02.A0C = false;
                nh02.A08 = new C49790Nyt(nh02);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c47838Mp93.A00 = nh02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c47838Mp93;
            case 1730:
                Context context6 = (Context) obj;
                CallerContext callerContext = NjA.A04;
                C24750yX.A0G(context6, 1);
                NjA njA = new NjA();
                njA.A01 = C273518x.A00(32785);
                njA.A03 = C18N.A0L();
                njA.A02 = AbstractC44813L6s.A0G();
                njA.A00 = C273318u.A01(context6, 49448);
                c49331NmG = njA;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1731:
                Context contextA0C11 = AbstractC165647oU.A0C(obj);
                NjB njB = new NjB();
                njB.A00 = contextA0C11;
                njB.A05 = C27791Ba.A00(contextA0C11, 132802);
                njB.A01 = C27791Ba.A00(contextA0C11, 132801);
                njB.A03 = C27791Ba.A00(contextA0C11, 132782);
                njB.A04 = C18N.A0L();
                njB.A02 = AbstractC44813L6s.A0G();
                NH0 nh03 = ((C47838Mp9) C273418w.A0D(njB.A01)).A00;
                C24750yX.A0C(nh03);
                njB.A06 = nh03;
                c49331NmG = njB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1732:
                Context contextA0C12 = AbstractC165647oU.A0C(obj);
                C48290Myh c48290Myh = new C48290Myh();
                c48290Myh.A00 = ((C47838Mp9) C28231Dh.A01(contextA0C12, 132801)).A00;
                c49331NmG = c48290Myh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1733:
                return new C47366Mgv();
            case 1734:
                Context contextA0C13 = AbstractC165647oU.A0C(obj);
                MPQ mpq = new MPQ();
                mpq.A00 = contextA0C13;
                c49331NmG = mpq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1735:
                MUX mux = new MUX();
                C271918d c271918dA0W = ECF.A0W(null, 66026);
                mux.A01 = c271918dA0W;
                mux.A00 = C271818c.A00(16436);
                mux.A04 = (User) AbstractC272018e.A09(null, 66265);
                mux.A02 = c45u.BBz();
                mux.A03 = ((C47838Mp9) ECF.A0U((Context) c271918dA0W.get(), 132801).get()).A00;
                myh = mux;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1736:
                return new C47361Mgq();
            case 1737:
                C1Ae c1AeA0D13 = AbstractC93764aE.A0D(c45u);
                C48377N0v c48377N0v = new C48377N0v();
                c48377N0v.A02 = c1AeA0D13;
                InterfaceC76673fl interfaceC76673fl11 = c1AeA0D13.A00.A00;
                c48377N0v.A06 = C273318u.A03(interfaceC76673fl11, 65552);
                c48377N0v.A05 = C273318u.A03(interfaceC76673fl11, 49277);
                c48377N0v.A03 = AbstractC93734aB.A0W();
                c48377N0v.A04 = AbstractC44813L6s.A0G();
                c48377N0v.A00 = C273318u.A03(interfaceC76673fl11, 98762);
                c48377N0v.A01 = C273318u.A03(interfaceC76673fl11, 147459);
                myh = c48377N0v;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1738:
                C46900MVl c46900MVl = new C46900MVl();
                c46900MVl.A03 = ECF.A0W(null, 16686);
                c46900MVl.A05 = ECF.A0W(null, 115076);
                c46900MVl.A04 = C271818c.A00(115082);
                c46900MVl.A01 = (HTL) AbstractC272018e.A09(null, 114742);
                c46900MVl.A02 = C271818c.A00(16424);
                c46900MVl.A00 = ECF.A0A(null);
                c46900MVl.A06 = c45u.BBz();
                gg2 = c46900MVl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1739:
                Context contextA0C14 = AbstractC165647oU.A0C(obj);
                MSx mSx = new MSx();
                mSx.A00 = contextA0C14;
                NH0 nh04 = ((C47838Mp9) ECF.A0U(contextA0C14, 132801).get()).A00;
                mSx.A01 = nh04;
                mSx.A02 = nh04.A09;
                c49331NmG = mSx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1740:
                return new C47358Mgn();
            case 1741:
                C1Ae c1AeA0D14 = AbstractC93764aE.A0D(c45u);
                MUW muw = new MUW();
                muw.A01 = c1AeA0D14;
                muw.A00 = ECJ.A04(c1AeA0D14);
                muw.A04 = new C44818L6z(muw, 37);
                gg2 = muw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1742:
                return new NCS();
            case 1743:
                return new ND4();
            case 1744:
                return new N1m();
            case 1745:
                return new C47151MdE();
            case 1746:
                return new QuicksilverScreenshotDetector();
            case 1747:
                return new C47367Mgw();
            case 1748:
                C1Ae c1AeA0D15 = AbstractC93764aE.A0D(c45u);
                C48738NPt c48738NPt = new C48738NPt();
                c48738NPt.A04 = c1AeA0D15;
                c48738NPt.A05 = AbstractC93734aB.A0W();
                InterfaceC76673fl interfaceC76673fl12 = c1AeA0D15.A00.A00;
                c48738NPt.A06 = C273318u.A03(interfaceC76673fl12, 132689);
                c48738NPt.A08 = (C41880Jr0) AbstractC272018e.A09(interfaceC76673fl12, 114841);
                c48738NPt.A0B = (User) AbstractC272018e.A09(interfaceC76673fl12, 66265);
                c48738NPt.A09 = C47838Mp9.A00(ECI.A09(interfaceC76673fl12));
                myh = c48738NPt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1749:
                C1Ae c1AeA0D16 = AbstractC93764aE.A0D(c45u);
                M1I m1i = new M1I();
                m1i.A00 = c1AeA0D16;
                C0249x2b6f93b6 c0249x2b6f93b6 = new C0249x2b6f93b6();
                m1i.A01 = c0249x2b6f93b6;
                InterfaceC76673fl interfaceC76673fl13 = c1AeA0D16.A00.A00;
                C32371Zp c32371Zp = (C32371Zp) AbstractC29061Hl.A05(interfaceC76673fl13, C1BN.A08(AbstractC272018e.A09(interfaceC76673fl13, 65552)), 67005);
                m1i.A09 = new FbCreditCardUi();
                boolean zA06 = c32371Zp.A06();
                int i7 = C01942._name_removed__res_0x7f1f033f;
                if (zA06) {
                    i7 = C01942._name_removed__res_0x7f1f033c;
                }
                ((QRL) m1i).A00 = i7;
                m1i.A06 = new DefaultSmartCaptureLoggerProvider();
                m1i.A07 = new DefaultResourcesProvider();
                m1i.A04 = new FbVoltronAndNmlModulesDownloader();
                m1i.A05 = c0249x2b6f93b6;
                c49335NmK = m1i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49335NmK;
            case 1750:
                C1Ae c1AeA0D17 = AbstractC93764aE.A0D(c45u);
                M1H m1h = new M1H();
                m1h.A02 = c1AeA0D17;
                InterfaceC76673fl interfaceC76673fl14 = c1AeA0D17.A00.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl14, 65552);
                m1h.A01 = interfaceC90234Iy;
                FbUserSession fbUserSession11 = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                m1h.A00 = fbUserSessionA06;
                C32371Zp c32371Zp2 = (C32371Zp) AbstractC29061Hl.A05(interfaceC76673fl14, fbUserSessionA06, 67005);
                m1h.A03 = c32371Zp2;
                m1h.A09 = new DefaultIdCaptureUi();
                boolean zA062 = c32371Zp2.A06();
                int i8 = C01942._name_removed__res_0x7f1f033f;
                if (zA062) {
                    i8 = C01942._name_removed__res_0x7f1f033c;
                }
                ((QRL) m1h).A00 = i8;
                m1h.A06 = new DefaultSmartCaptureLoggerProvider();
                m1h.A07 = new DefaultResourcesProvider();
                m1h.A04 = new FbVoltronAndNmlModulesDownloader();
                m1h.A05 = new DefaultIdCaptureExperimentConfigProvider();
                myh = m1h;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1751:
                return new C47378Mh9();
            case 1752:
                Context contextA0C15 = AbstractC165647oU.A0C(obj);
                C46887MUt c46887MUt = new C46887MUt();
                c46887MUt.A00 = contextA0C15;
                c46887MUt.A01 = C273518x.A00(131991);
                c46887MUt.A02 = C273518x.A00(131990);
                c46887MUt.A03 = C273518x.A00(131380);
                c46887MUt.A04 = C273518x.A00(16426);
                c46887MUt.A05 = AnonymousClass001.A0x();
                c49331NmG = c46887MUt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1753:
                Context contextA0C16 = AbstractC165647oU.A0C(obj);
                C48674NGj c48674NGj = new C48674NGj();
                c48674NGj.A01 = contextA0C16;
                c48674NGj.A00 = contextA0C16;
                c48674NGj.A04 = C27791Ba.A00(contextA0C16, 115562);
                c48674NGj.A03 = C273518x.A00(131991);
                c48674NGj.A05 = C273518x.A00(131990);
                c48674NGj.A08 = C27791Ba.A00(contextA0C16, 132827);
                c48674NGj.A09 = C273318u.A00(131381);
                c48674NGj.A0A = C27791Ba.A00(contextA0C16, 132840);
                c48674NGj.A07 = C27791Ba.A00(contextA0C16, 99750);
                c48674NGj.A06 = C27791Ba.A00(contextA0C16, 100591);
                c48674NGj.A02 = new NavigationParams(new C48182MvS());
                ((C48393N2k) C273418w.A0D(c48674NGj.A07)).A00 = new C47914MqP(c48674NGj, c48674NGj);
                C273418w.A0G(c48674NGj.A09);
                C273418w.A0G(c48674NGj.A0A);
                gg2 = c48674NGj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1754:
                Context contextA0C17 = AbstractC165647oU.A0C(obj);
                C46752MOg c46752MOg = new C46752MOg();
                c46752MOg.A00 = contextA0C17;
                c49331NmG = c46752MOg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1755:
                Context contextA0C18 = AbstractC165647oU.A0C(obj);
                C48392N2j c48392N2j = new C48392N2j();
                c48392N2j.A00 = contextA0C18;
                c49331NmG = c48392N2j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1756:
                Context contextA0C19 = AbstractC165647oU.A0C(obj);
                C46953MXv c46953MXv = new C46953MXv();
                c46953MXv.A02 = C27791Ba.A00(contextA0C19, 115562);
                c46953MXv.A01 = C273518x.A00(131991);
                c46953MXv.A05 = C273518x.A00(115563);
                c46953MXv.A04 = C273318u.A01(contextA0C19, 132832);
                c46953MXv.A03 = C273318u.A01(contextA0C19, 132833);
                c46953MXv.A00 = (C41600JkG) C41600JkG.A02.getValue();
                c49331NmG = c46953MXv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1757:
                Context contextA0C20 = AbstractC165647oU.A0C(obj);
                C49312Nlr c49312Nlr = new C49312Nlr();
                c49312Nlr.A00 = contextA0C20;
                c49312Nlr.A07 = C27791Ba.A00(contextA0C20, 100591);
                c49312Nlr.A08 = C27791Ba.A00(contextA0C20, 147617);
                c49312Nlr.A05 = C273518x.A00(81949);
                c49312Nlr.A09 = C273518x.A00(67689);
                c49312Nlr.A06 = C27791Ba.A00(contextA0C20, 115562);
                c49312Nlr.A04 = C27791Ba.A00(contextA0C20, 132828);
                c49312Nlr.A01 = MGE.A04;
                c49312Nlr.A02 = new C45208LZs(c49312Nlr, 2);
                gg2 = c49312Nlr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1758:
                return new C41961JsW();
            case 1759:
                return new C64B(AbstractC93764aE.A0D(c45u));
            case 1760:
                return new C6XW(AbstractC93764aE.A0D(c45u));
            case 1761:
                C1Ae c1AeA0D18 = AbstractC93764aE.A0D(c45u);
                MQN mqn = new MQN();
                mqn.A00 = c1AeA0D18;
                mqn.A01 = AbstractC165647oU.A0L(c1AeA0D18, 132831);
                c49331NmG = mqn;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1762:
                return new C47143Md3();
            case 1763:
                return new C47140Md0();
            case 1764:
                return new C47141Md1();
            case 1765:
                return new C47142Md2();
            case 1766:
                return AbstractC272018e.A05(132835);
            case 1767:
                return AbstractC272018e.A05(132837);
            case 1768:
                return C28231Dh.A01(AbstractC44811L6q.A02(obj), 132836);
            case 1769:
                C99214kJ c99214kJ = (C99214kJ) C272118f.A01(131236);
                LocationManager locationManager = (LocationManager) C28231Dh.A01(ECH.A03(), 131202);
                boolean z = !((C40691qE) C272118f.A01(16674)).A06("location_interstitial");
                C49541NqI c49541NqI = new C49541NqI();
                c49541NqI.A01 = c99214kJ;
                c49541NqI.A00 = locationManager;
                c49541NqI.A02 = z;
                c49331NmG = c49541NqI;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1770:
                return new C49542NqJ();
            case 1771:
                Context contextA008 = FbInjector.A00();
                C46761MOp c46761MOp = new C46761MOp();
                c46761MOp.A00 = contextA008;
                c49331NmG = c46761MOp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1772:
                C99214kJ c99214kJ2 = (C99214kJ) C272118f.A01(131236);
                MWO mwo = (MWO) AbstractC93744aC.A0b(132854);
                FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A06(65552));
                C49543NqK c49543NqK = new C49543NqK();
                c49543NqK.A00 = fbUserSessionA08;
                c49543NqK.A01 = c99214kJ2;
                c49543NqK.A02 = mwo;
                c49331NmG = c49543NqK;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1773:
                C99214kJ c99214kJ3 = (C99214kJ) C272118f.A01(131236);
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                C0Js c0Js = (C0Js) C272118f.A01(65751);
                ScheduledExecutorService scheduledExecutorServiceA10 = AbstractC44810L6p.A10(16427);
                MWO mwo2 = (MWO) AbstractC93744aC.A0b(132854);
                ExecutorService executorServiceA19 = ECI.A19();
                Handler handler2 = (Handler) AbstractC272018e.A06(16418);
                C46175Lsk c46175Lsk = new C46175Lsk(interfaceC17960lNA0P, c0Js, c99214kJ3, (C59542mx) C272118f.A01(66869), (C59512ms) C272118f.A01(65624), (C59522mu) C272118f.A01(65625), (C42B) AbstractC272018e.A06(131239), (C47173Mdd) AbstractC272018e.A06(132861), (NNS) C272118f.A01(132848), (MWP) C272118f.A01(132852), (LightweightQuickPerformanceLogger) C272118f.A01(131128), executorServiceA19, scheduledExecutorServiceA10);
                c46175Lsk.A02 = new O2E(c46175Lsk);
                c46175Lsk.A00 = handler2;
                c46175Lsk.A03 = mwo2;
                c46175Lsk.A05 = scheduledExecutorServiceA10;
                c49335NmK = c46175Lsk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49335NmK;
            case 1774:
                C99214kJ c99214kJ4 = (C99214kJ) C272118f.A01(131236);
                InterfaceC17960lN interfaceC17960lNA0P2 = C18P.A0P();
                C0Js c0Js2 = (C0Js) C272118f.A01(65751);
                ScheduledExecutorService scheduledExecutorServiceA102 = AbstractC44810L6p.A10(16427);
                ExecutorService executorServiceA192 = ECI.A19();
                LocationManager locationManager2 = (LocationManager) C28231Dh.A01(ECH.A03(), 131202);
                NNS nns = (NNS) C272118f.A01(132848);
                C42B c42b = (C42B) AbstractC272018e.A06(131239);
                C47173Mdd c47173Mdd = (C47173Mdd) AbstractC272018e.A06(132861);
                C59512ms c59512ms = (C59512ms) C272118f.A01(65624);
                C59522mu c59522mu = (C59522mu) C272118f.A01(65625);
                MWP mwp = (MWP) C272118f.A01(132852);
                C59542mx c59542mx = (C59542mx) C272118f.A01(66869);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                AbstractC22363AkO.A1U(c99214kJ4, interfaceC17960lNA0P2, c0Js2, scheduledExecutorServiceA102);
                C18O.A1P(executorServiceA192, 5, nns);
                C24750yX.A0G(c47173Mdd, 9);
                C46174Lsj c46174Lsj = new C46174Lsj(interfaceC17960lNA0P2, c0Js2, c99214kJ4, c59542mx, c59512ms, c59522mu, c42b, c47173Mdd, nns, mwp, lightweightQuickPerformanceLogger, executorServiceA192, scheduledExecutorServiceA102);
                c46174Lsj.A02 = c99214kJ4;
                c46174Lsj.A05 = scheduledExecutorServiceA102;
                c46174Lsj.A00 = locationManager2;
                c46174Lsj.A06 = new AtomicBoolean();
                c46174Lsj.A03 = new NRK(c46174Lsj);
                gg2 = c46174Lsj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gg2;
            case 1775:
                C99214kJ c99214kJ5 = (C99214kJ) C272118f.A01(131236);
                InterfaceC17960lN interfaceC17960lNA0P3 = C18P.A0P();
                C0Js c0Js3 = (C0Js) C272118f.A01(65751);
                ScheduledExecutorService scheduledExecutorServiceA103 = AbstractC44810L6p.A10(16427);
                ExecutorService executorServiceA193 = ECI.A19();
                NNS nns2 = (NNS) C272118f.A01(132848);
                C59512ms c59512ms2 = (C59512ms) C272118f.A01(65624);
                C59522mu c59522mu2 = (C59522mu) C272118f.A01(65625);
                MWP mwp2 = (MWP) C272118f.A01(132852);
                C59542mx c59542mx2 = (C59542mx) C272118f.A01(66869);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                C24750yX.A0G(c99214kJ5, 1);
                AbstractC22363AkO.A1V(interfaceC17960lNA0P3, c0Js3, scheduledExecutorServiceA103, executorServiceA193, nns2);
                C46173Lsi c46173Lsi = new C46173Lsi(interfaceC17960lNA0P3, c0Js3, c99214kJ5, c59542mx2, c59512ms2, c59522mu2, null, new C47173Mdd(), nns2, mwp2, lightweightQuickPerformanceLogger2, executorServiceA193, scheduledExecutorServiceA103);
                c46173Lsi.A01 = interfaceC17960lNA0P3;
                c46173Lsi.A02 = scheduledExecutorServiceA103;
                c46173Lsi.A04 = new AtomicBoolean();
                c49331NmG = c46173Lsi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1776:
                C99214kJ c99214kJ6 = (C99214kJ) C272118f.A01(131236);
                LocationManager locationManager3 = (LocationManager) C28231Dh.A01(FbInjector.A00(), 131202);
                C48308Mz1 c48308Mz1 = (C48308Mz1) C272118f.A01(132853);
                MWP mwp3 = (MWP) C272118f.A01(132852);
                C59522mu c59522mu3 = (C59522mu) C272118f.A01(65625);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                NNS nns3 = new NNS();
                nns3.A01 = c99214kJ6;
                nns3.A00 = locationManager3;
                nns3.A03 = c48308Mz1;
                nns3.A05 = mwp3;
                nns3.A04 = c59522mu3;
                nns3.A06 = lightweightQuickPerformanceLogger3;
                nns3.A07 = new EvictingQueue(mwp3 != null ? C18N.A08(C1CO.A08(), 36592146407817780L) : 10);
                myh = nns3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return myh;
            case 1777:
                Context contextA032 = ECH.A03();
                AbstractC44812L6r.A1F(contextA032);
                C272118f.A01(16474);
                if (AbstractC28351Dx.A01 && AbstractC47490Miz.A00) {
                    enumC46554MFf = EnumC46554MFf.MOCK_MPK_STATIC;
                } else {
                    FbSharedPreferences fbSharedPreferencesA0W3 = ECH.A0W();
                    C46761MOp c46761MOp2 = (C46761MOp) C272118f.A01(132843);
                    C28051Cd c28051Cd = AbstractC47566MkW.A00;
                    MFB mfb = MFB.A02;
                    int iAtr = fbSharedPreferencesA0W3.Atr(c28051Cd, mfb.key);
                    MFB[] mfbArrValues = MFB.values();
                    int length = mfbArrValues.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            break;
                        } else {
                            MFB mfb2 = mfbArrValues[i9];
                            if (mfb2.key != iAtr) {
                                i9++;
                            } else if (mfb2 != mfb) {
                                if (AbstractC44810L6p.A00(c46761MOp2.A00, GoogleApiAvailability.A00) != 0) {
                                    if (mfb2 == MFB.A03) {
                                    }
                                }
                                enumC46554MFf = mfb2.locationImplementation;
                                Preconditions.checkNotNull(enumC46554MFf);
                            }
                        }
                    }
                    enumC46554MFf = EnumC46554MFf.ANDROID_PLATFORM;
                }
                int iOrdinal = enumC46554MFf.ordinal();
                if (iOrdinal == 0) {
                    return AbstractC272018e.A07(contextA032, 132846);
                }
                if (iOrdinal == 1) {
                    i5 = 132845;
                } else {
                    if (iOrdinal != 2) {
                        throw new IllegalStateException();
                    }
                    i5 = 132847;
                }
                return AbstractC272018e.A05(i5);
            case 1778:
                NNS nns4 = (NNS) C272118f.A01(132848);
                C46760MOo c46760MOo = new C46760MOo();
                c46760MOo.A00 = nns4;
                c49331NmG = c46760MOo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1779:
                return new C48617NCl();
            case 1780:
                FbUserSession fbUserSessionA082 = C1BN.A08(AbstractC272018e.A06(65552));
                MWP mwp4 = new MWP();
                mwp4.A00 = fbUserSessionA082;
                c49331NmG = mwp4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1781:
                InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
                C0Js c0Js4 = (C0Js) C272118f.A01(65751);
                C48308Mz1 c48308Mz12 = new C48308Mz1();
                c48308Mz12.A00 = interfaceC17960lNA09;
                c48308Mz12.A01 = c0Js4;
                c49331NmG = c48308Mz12;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1782:
                Context contextA033 = ECH.A03();
                MWO mwo3 = new MWO();
                mwo3.A00 = contextA033;
                c49331NmG = mwo3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1783:
                C99214kJ c99214kJ7 = (C99214kJ) C272118f.A01(131236);
                NPn nPn = (NPn) AbstractC93744aC.A0b(132849);
                NNS nns5 = (NNS) C272118f.A01(132848);
                InterfaceC17960lN interfaceC17960lNA0P4 = C18P.A0P();
                ScheduledExecutorService scheduledExecutorServiceA104 = AbstractC44810L6p.A10(16427);
                C45197LWs c45197LWs = new C45197LWs();
                c45197LWs.A01 = new C49545NqM(c45197LWs);
                c45197LWs.A03 = c99214kJ7;
                c45197LWs.A06 = nPn;
                c45197LWs.A05 = nns5;
                c45197LWs.A00 = interfaceC17960lNA0P4;
                c45197LWs.A07 = scheduledExecutorServiceA104;
                c49331NmG = c45197LWs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1784:
                Context contextA034 = ECH.A03();
                C272118f.A01(16474);
                if (AbstractC28351Dx.A01 && AbstractC47490Miz.A00) {
                    enumC46554MFf2 = EnumC46554MFf.MOCK_MPK_STATIC;
                } else {
                    AbstractC44812L6r.A1F(contextA034);
                    if (C18N.A1X(C1CO.A08(), 36314347919712634L) || ((C40691qE) C272118f.A01(16674)).A06("location_interstitial")) {
                        enumC46554MFf2 = EnumC46554MFf.ANDROID_PLATFORM;
                    } else {
                        try {
                            if (AbstractC44810L6p.A00(((C46761MOp) C272118f.A01(132843)).A00, GoogleApiAvailability.A00) == 0) {
                                enumC46554MFf2 = EnumC46554MFf.GOOGLE_PLAY;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                int iOrdinal2 = enumC46554MFf2.ordinal();
                if (iOrdinal2 == 0) {
                    i6 = 132841;
                } else {
                    if (iOrdinal2 != 1) {
                        return AbstractC272018e.A05(132842);
                    }
                    i6 = 132844;
                }
                return AbstractC272018e.A07(contextA034, i6);
            case 1785:
                Resources resources = FbInjector.A00().getResources();
                TBS tbs = new TBS();
                tbs.A00 = resources;
                c49331NmG = tbs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1786:
                C99214kJ c99214kJ8 = (C99214kJ) C272118f.A01(131236);
                LocationManager locationManager4 = (LocationManager) AbstractC44811L6q.A0S(131202);
                C0Js c0Js5 = (C0Js) C272118f.A01(65751);
                ScheduledExecutorService scheduledExecutorServiceA105 = AbstractC44810L6p.A10(16427);
                NNS nns6 = (NNS) C272118f.A01(132848);
                C42B c42b2 = (C42B) AbstractC272018e.A06(131239);
                C59522mu c59522mu4 = (C59522mu) C272118f.A01(65625);
                C48617NCl c48617NCl = (C48617NCl) C272118f.A01(132851);
                Object objA01 = C272118f.A01(132850);
                MYM mym = new MYM();
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                mym.A0C = copyOnWriteArrayList;
                mym.A05 = c99214kJ8;
                mym.A03 = locationManager4;
                mym.A04 = c0Js5;
                mym.A0D = scheduledExecutorServiceA105;
                mym.A0A = nns6;
                mym.A09 = c42b2;
                mym.A08 = c59522mu4;
                mym.A0B = AnonymousClass001.A0t();
                mym.A0G = false;
                mym.A07 = mym;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                copyOnWriteArrayList.add(c48617NCl);
                c48617NCl.A00.add(objA01);
                return mym;
            case 1787:
                C49948O5i c49948O5i = new C49948O5i();
                c49948O5i.A03 = AbstractC93734aB.A0b();
                c49948O5i.A01 = C271818c.A00(132848);
                c49948O5i.A02 = C271818c.A00(131236);
                c49948O5i.A00 = FbInjector.A00();
                c49948O5i.A04 = C271818c.A00(16411);
                c49948O5i.mRequests = AnonymousClass001.A0w();
                c49948O5i.A05 = c45u.BBz();
                c49331NmG = c49948O5i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49331NmG;
            case 1788:
                return new C46170Lsf();
            case 1789:
                return AbstractC272018e.A05(132860);
            case 1790:
                return new C47856MpR();
            case 1791:
                return new C70373Ks();
            case 1792:
                return new C46176Lsl();
            case 1793:
                return new NFR();
            case 1794:
                return new C49171Nhv();
            case 1795:
                return new C44877L9r((FbUserSession) obj);
            case C0263MC.rp_ctm_network_throttling.__CONFIG__ /* 1796 */:
                return new C98974jq();
            default:
                throw AnonymousClass001.A0T(AnonymousClass000.A00(5).concat(String.valueOf(i)));
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [X.Nwv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11, types: [X.MWb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v12, types: [X.Nwm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v13, types: [X.Nwl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14, types: [X.Nx0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [X.Nxc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v16, types: [X.NwE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17, types: [X.Nxd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v18, types: [X.MVv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v19, types: [X.MWy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v20, types: [X.Nxr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v21, types: [X.MVA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v22, types: [X.MVA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v23, types: [X.MVA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v24, types: [X.MUU, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v25, types: [X.MR9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v26, types: [X.MPG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v27, types: [X.MSm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v28, types: [X.MPB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v29, types: [X.NuL, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v30, types: [X.NuJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v31, types: [X.NuN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v32, types: [X.MWE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v33, types: [X.NuM, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v34, types: [X.NuK, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v35, types: [X.NuA, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v36, types: [X.Nu8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v37, types: [X.NuE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v38, types: [X.NuG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v39, types: [X.NuF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v40, types: [X.NuC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v41, types: [X.N2J, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v42, types: [X.NuI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v43, types: [X.Mue, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v44, types: [X.Mqr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v45, types: [X.NOl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v46, types: [X.Nlx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v47, types: [X.MYj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v48, types: [X.N3U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v49, types: [X.MSV, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [X.MPH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v50, types: [X.NQE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v51, types: [X.Nmm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v52, types: [X.MSW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v53, types: [X.Njl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v54, types: [X.MXK, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v55, types: [com.facebook.contacts.upload.ContactsUploadRunner, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v56, types: [com.facebook.account.login.helper.credentialmanager.CredentialManagerSaveHelper, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v57, types: [X.NOz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v58, types: [X.NfE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [X.Nwx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v60, types: [X.NfD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [X.Nww, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [X.Nwi, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9, types: [X.Nwp, java.lang.Object] */
    public static Object A0A(Object obj, C45U c45u, int i, int i2) {
        C49747Nwj c49747Nwj;
        switch (i2) {
            case 1121:
                return new C47952Mr3();
            case 1122:
                return new C47319Mg7();
            case 1123:
                return new C47318Mg6();
            case 1124:
                return new C47317Mg5();
            case 1125:
                return new C45207LZk();
            case 1126:
                C49747Nwj c49747Nwj2 = new C49747Nwj();
                c49747Nwj2.A01 = ECF.A0W(null, 49277);
                c49747Nwj2.A00 = AbstractC93744aC.A0G();
                c49747Nwj2.A03 = AbstractC44814L6t.A0X();
                c49747Nwj2.A04 = (C47957Mr8) AbstractC272018e.A09(null, 131579);
                c49747Nwj2.A05 = (C47958Mr9) AbstractC272018e.A09(null, 131580);
                c49747Nwj2.A02 = c45u.BBz();
                c49747Nwj = c49747Nwj2;
                break;
            case 1127:
                return new Nwk();
            case 1128:
                ?? mph = new MPH();
                Set<AbstractC48176MvM> setA0B = AbstractC272018e.A0B((Context) obj, 350);
                ImmutableMap.Builder builderA0O = C18O.A0O();
                for (AbstractC48176MvM abstractC48176MvM : setA0B) {
                    builderA0O.put(abstractC48176MvM.A06, abstractC48176MvM);
                }
                mph.A00 = builderA0O.build();
                c49747Nwj = mph;
                break;
            case 1129:
                return new C48111Mtv();
            case 1130:
                return new LyJ();
            case 1131:
                return new Nwo();
            case 1132:
                return new Nwn();
            case 1133:
                return new Nx2();
            case 1134:
                return new C49751Nwy();
            case 1135:
                return C28231Dh.A01((Context) obj, 132200);
            case 1136:
                return new LyH(ECF.A0W(null, 132199), ECF.A0W(null, 132236), ECF.A0W(null, 132225), ECF.A0W(null, 132203), AbstractC44812L6r.A0Y(132215), ECF.A0W(null, 132233), PickerScreenStyle.SIMPLE_SHIPPING_OPTION_PICKER);
            case 1137:
                return new LyC(ECF.A0W(null, 132220), ECF.A0W(null, 132224), ECF.A0W(null, 132222), ECF.A0W(null, 132227), AbstractC44812L6r.A0Y(132217), ECF.A0W(null, 132235), PickerScreenStyle.MESSENGER_COMMERCE_PAYMENT_METHODS);
            case 1138:
                return new LyF(ECF.A0W(null, 132199), ECF.A0W(null, 132205), ECF.A0W(null, 132206), ECF.A0W(null, 132204), AbstractC44812L6r.A0Y(132202), ECF.A0W(null, 132230), PickerScreenStyle.SIMPLE);
            case 1139:
                return new LyE(ECF.A0W(null, 132220), ECF.A0W(null, 132224), ECF.A0W(null, 132218), ECF.A0W(null, 132221), AbstractC44812L6r.A0Y(132217), ECF.A0W(null, 132234), PickerScreenStyle.PAYMENT_METHODS);
            case 1140:
                return new LyD(ECF.A0W(null, 132220), ECF.A0W(null, 132224), ECF.A0W(null, 132219), ECF.A0W(null, 132221), AbstractC44812L6r.A0Y(132217), ECF.A0W(null, 132234), PickerScreenStyle.P2P_PAYMENT_METHODS);
            case 1141:
                return new ND2();
            case 1142:
                return new LyK();
            case 1143:
                return new LyL();
            case 1144:
                return new LyG(ECF.A0W(null, 132198), ECF.A0W(null, 132228), ECF.A0W(null, 132231), ECF.A0W(null, 132226), AbstractC44812L6r.A0Y(132214), ECF.A0W(null, 132232), PickerScreenStyle.SIMPLE_SHIPPING_ADDRESS);
            case 1145:
                return new LyI();
            case 1146:
                ?? c49750Nwx = new C49750Nwx();
                c49750Nwx.A00 = ECF.A0A(null);
                c49750Nwx.A03 = (NjI) AbstractC272018e.A09(null, 114834);
                c49750Nwx.A01 = ECF.A0W(null, 132039);
                c49750Nwx.A02 = c45u.BBz();
                c49747Nwj = c49750Nwx;
                break;
            case 1147:
                ?? c49749Nww = new C49749Nww();
                c49749Nww.A00 = ECF.A0A(null);
                c49749Nww.A03 = (C49750Nwx) AbstractC272018e.A09(null, 132218);
                c49749Nww.A01 = ECF.A0W(null, 68409);
                c49749Nww.A02 = c45u.BBz();
                c49747Nwj = c49749Nww;
                break;
            case 1148:
                ?? c49746Nwi = new C49746Nwi();
                c49746Nwi.A00 = AbstractC93744aC.A0G();
                c49746Nwi.A01 = ECF.A0W(null, 49277);
                c49746Nwi.A02 = c45u.BBz();
                c49746Nwi.A04 = new C44858L8u(AbstractC272018e.A09(null, 65552), c49746Nwi, 11);
                c49747Nwj = c49746Nwi;
                break;
            case 1149:
                ?? nwp = new Nwp();
                nwp.A00 = AbstractC93744aC.A0G();
                nwp.A03 = AbstractC44814L6t.A0X();
                nwp.A04 = (C49746Nwi) AbstractC272018e.A09(null, 132220);
                nwp.A01 = ECF.A0W(null, 49277);
                nwp.A05 = (C46843MSl) AbstractC272018e.A09(null, 131514);
                nwp.A09 = new C44818L6z((Object) nwp, 33);
                nwp.A02 = c45u.BBz();
                nwp.A08 = new C44858L8u(AbstractC272018e.A09(null, 66026), nwp, 12);
                c49747Nwj = nwp;
                break;
            case 1150:
                ?? c49748Nwv = new C49748Nwv();
                c49748Nwv.A00 = (C49750Nwx) AbstractC272018e.A06(132218);
                c49747Nwj = c49748Nwv;
                break;
            case 1151:
                ?? c46913MWb = new C46913MWb();
                C29931Lm c29931LmA0L = AbstractC93734aB.A0L((AnonymousClass473) obj, 132242);
                C31701Wa c31701Wa = new C31701Wa();
                c31701Wa.A05(10L, TimeUnit.MINUTES);
                AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(641));
                try {
                    AnonymousClass469 anonymousClass469 = (AnonymousClass469) C272118f.A01(16397);
                    C1CI c1ci = (C1CI) C272118f.A01(16424);
                    ME0 me0 = new ME0();
                    me0.A01 = c29931LmA0L;
                    me0.A03 = anonymousClass469;
                    me0.A00 = c1ci;
                    me0.A02 = c31701Wa.A01(new LBD(me0, 2));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c46913MWb.A00 = me0;
                    c49747Nwj = c46913MWb;
                    break;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            case 1152:
                return new Nx1();
            case 1153:
                return new C49752Nwz();
            case 1154:
                ?? nwm = new Nwm();
                nwm.A01 = new C44818L6z((Object) nwm, 34);
                nwm.A00 = c45u.BBz();
                c49747Nwj = nwm;
                break;
            case 1155:
                ?? nwl = new Nwl();
                nwl.A00 = (Nwp) AbstractC272018e.A06(132221);
                c49747Nwj = nwl;
                break;
            case 1156:
                return new Nx4();
            case 1157:
                LJH ljh = new LJH(ECH.A03(), 0);
                ljh.A00 = c45u.BBz();
                return ljh;
            case 1158:
                return new Nwr();
            case 1159:
                ?? nx0 = new Nx0();
                nx0.A00 = ECF.A0A(null);
                nx0.A01 = ECF.A0W(null, 132039);
                nx0.A02 = c45u.BBz();
                c49747Nwj = nx0;
                break;
            case 1160:
                return new Nwu();
            case 1161:
                return new Nws();
            case 1162:
                return new Nwt();
            case 1163:
                return new Nwq();
            case 1164:
                return new Nx3();
            case 1165:
                ?? nxc = new Nxc();
                nxc.A00 = ECF.A0W(null, 66026);
                nxc.A01 = ECF.A0W(null, 132039);
                nxc.A02 = c45u.BBz();
                c49747Nwj = nxc;
                break;
            case 1166:
                ?? nwE = new NwE();
                nwE.A00 = ECG.A0F(66026);
                nwE.A01 = c45u.BBz();
                c49747Nwj = nwE;
                break;
            case 1167:
                ?? nxd = new Nxd();
                nxd.A01 = DialogInterfaceOnClickListenerC48749NQv.A01(nxd, 59);
                nxd.A00 = DialogInterfaceOnClickListenerC48749NQv.A01(nxd, 60);
                nxd.A03 = C271818c.A00(132002);
                nxd.A02 = ECG.A0F(66026);
                nxd.A04 = c45u.BBz();
                c49747Nwj = nxd;
                break;
            case C0251MC.android_payment.CONFIG_ID /* 1168 */:
                return new NwX();
            case 1169:
                return new C49768Nxw();
            case 1170:
                return new LxE();
            case 1171:
                return new C48632NDi();
            case 1172:
                return new C49700Nuk();
            case 1173:
                return new NwV();
            case 1174:
                ?? c46908MVv = new C46908MVv();
                c46908MVv.A00 = ECH.A03();
                c46908MVv.A04 = AbstractC44814L6t.A0X();
                TitleBarButtonSpec titleBarButtonSpec = TitleBarButtonSpec.A0Q;
                JUQ juq = new JUQ();
                juq.A00 = 2;
                juq.A08 = false;
                c46908MVv.A09 = juq;
                c46908MVv.A02 = c45u.BBz();
                c49747Nwj = c46908MVv;
                break;
            case 1175:
                Context context = (Context) obj;
                ?? c46934MWy = new C46934MWy();
                c46934MWy.A00 = AbstractC22352AkD.A0J(context, 132239);
                Set<MUU> setA0B2 = AbstractC272018e.A0B(context, 367);
                ImmutableMap.Builder builderA0O2 = C18O.A0O();
                for (MUU muu : setA0B2) {
                    builderA0O2.put(muu.A04, muu);
                }
                c46934MWy.A01 = builderA0O2.build();
                c49747Nwj = c46934MWy;
                break;
            case 1176:
                return new NwZ();
            case 1177:
                return new C49741Nwb();
            case 1178:
                return new C49740Nwa();
            case 1179:
                return new C49770Nxy();
            case 1180:
                return new C49765Nxt();
            case 1181:
                ?? c49763Nxr = new C49763Nxr();
                c49763Nxr.A00 = (C46842MSk) AbstractC272018e.A06(132052);
                c49747Nwj = c49763Nxr;
                break;
            case 1182:
                return new NwY();
            case 1183:
                return new NuU();
            case 1184:
                return new NuV();
            case 1185:
                return new NuW();
            case 1186:
                return new Nwc();
            case 1187:
                return new C49769Nxx();
            case 1188:
                return new C48785Nax();
            case 1189:
                return new C49764Nxs();
            case 1190:
                EnumC46578MGf enumC46578MGf = EnumC46578MGf.TETRA_SIMPLE;
                C27801Bb c27801BbA0Y = AbstractC44812L6r.A0Y(132278);
                C271918d c271918dA0W = ECF.A0W(null, 132097);
                C271918d c271918dA0W2 = ECF.A0W(null, 132276);
                C271918d c271918dA0W3 = ECF.A0W(null, 115066);
                C271918d c271918dA0W4 = ECF.A0W(null, 132280);
                ?? lxH = new LxH();
                lxH.A05 = enumC46578MGf;
                lxH.A00 = c27801BbA0Y;
                lxH.A04 = c271918dA0W;
                lxH.A01 = c271918dA0W2;
                lxH.A02 = c271918dA0W3;
                lxH.A03 = c271918dA0W4;
                c49747Nwj = lxH;
                break;
            case 1191:
                EnumC46578MGf enumC46578MGf2 = EnumC46578MGf.SIMPLE;
                C27801Bb c27801BbA0Y2 = AbstractC44812L6r.A0Y(132278);
                C271918d c271918dA0W5 = ECF.A0W(null, 132097);
                C271918d c271918dA0W6 = ECF.A0W(null, 132276);
                C271918d c271918dA0W7 = ECF.A0W(null, 115065);
                C271918d c271918dA0W8 = ECF.A0W(null, 132279);
                ?? lxG = new LxG();
                lxG.A05 = enumC46578MGf2;
                lxG.A00 = c27801BbA0Y2;
                lxG.A04 = c271918dA0W5;
                lxG.A01 = c271918dA0W6;
                lxG.A02 = c271918dA0W7;
                lxG.A03 = c271918dA0W8;
                c49747Nwj = lxG;
                break;
            case 1192:
                EnumC46578MGf enumC46578MGf3 = EnumC46578MGf.MESSENGER_COMMERCE;
                C27801Bb c27801BbA0Y3 = AbstractC44812L6r.A0Y(132278);
                C271918d c271918dA0W9 = ECF.A0W(null, 98768);
                C271918d c271918dA0W10 = ECF.A0W(null, 132276);
                C271918d c271918dA0W11 = ECF.A0W(null, 115065);
                C271918d c271918dA0W12 = ECF.A0W(null, 132279);
                ?? lxF = new LxF();
                lxF.A05 = enumC46578MGf3;
                lxF.A00 = c27801BbA0Y3;
                lxF.A04 = c271918dA0W9;
                lxF.A01 = c271918dA0W10;
                lxF.A02 = c271918dA0W11;
                lxF.A03 = c271918dA0W12;
                c49747Nwj = lxF;
                break;
            case 1193:
                return new C49767Nxv();
            case 1194:
                return new C49766Nxu();
            case 1195:
                ShippingStyle shippingStyle = ShippingStyle.SIMPLE;
                C271918d c271918dA0W13 = ECF.A0W(null, 132237);
                C271918d c271918dA0W14 = ECF.A0W(null, 132019);
                C271918d c271918dA0W15 = ECF.A0W(null, 164137);
                C271918d c271918dA0W16 = ECF.A0W(null, 132259);
                ?? muu2 = new MUU();
                muu2.A04 = shippingStyle;
                muu2.A02 = c271918dA0W13;
                muu2.A00 = c271918dA0W14;
                muu2.A01 = c271918dA0W15;
                muu2.A03 = c271918dA0W16;
                c49747Nwj = muu2;
                break;
            case 1196:
                ?? mr9 = new MR9();
                mr9.A00 = c45u.BBz();
                mr9.A01 = (C46844MSm) C28231Dh.A01(ECH.A03(), 132274);
                c49747Nwj = mr9;
                break;
            case 1197:
                return new C48045Msf();
            case 1198:
                return new C49762Nxq();
            case 1199:
                return new C46458M2p();
            case 1200:
                ?? mpg = new MPG();
                mpg.A00 = (C46844MSm) C28231Dh.A01(ECH.A03(), 132274);
                c49747Nwj = mpg;
                break;
            case 1201:
                return new NwW();
            case 1202:
                ?? c46844MSm = new C46844MSm();
                c46844MSm.A02 = AbstractC272018e.A0A(345);
                c46844MSm.A01 = AbstractC272018e.A0A(347);
                c46844MSm.A00 = AbstractC272018e.A0A(346);
                c49747Nwj = c46844MSm;
                break;
            case 1203:
                return new C47817Mok();
            case 1204:
                ?? mpb = new MPB();
                mpb.A00 = new C44858L8u(AbstractC272018e.A06(66026), mpb, 8);
                c49747Nwj = mpb;
                break;
            case 1205:
                return C28231Dh.A01((Context) obj, 132247);
            case 1206:
                return new MPA();
            case 1207:
                return new C49702Num();
            case 1208:
                return new C49701Nul();
            case 1209:
                M2g m2g = new M2g(ECH.A03());
                C273418w c273418wA0b = AbstractC93734aB.A0b();
                m2g.A01(C18N.A0T(((C28991He) AbstractC272018e.A06(69206)).A0B));
                m2g.setTitle(2132030683);
                m2g.setSummaryOn("Enabled");
                m2g.setSummaryOff(AbstractC76793hO.A00(114));
                m2g.setDefaultValue(C18P.A0b(AbstractC44812L6r.A0e(c273418wA0b), 36316624252382490L));
                return m2g;
            case 1210:
                return new C48139MuR();
            case 1211:
                ?? nuL = new NuL();
                nuL.A01 = AbstractC44814L6t.A0U();
                nuL.A02 = (NuJ) AbstractC272018e.A06(132284);
                nuL.A00 = c45u.BBz();
                c49747Nwj = nuL;
                break;
            case 1212:
                ?? nuJ = new NuJ();
                NuN nuN = (NuN) AbstractC272018e.A06(132285);
                nuJ.A00 = AbstractC44814L6t.A0U();
                nuJ.A01 = nuN;
                c49747Nwj = nuJ;
                break;
            case 1213:
                ?? nuN2 = new NuN();
                nuN2.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuN2;
                break;
            case 1214:
                ?? mwe = new MWE();
                AbstractC272018e.A0E(132289);
                mwe.A0A = ECF.A0W(null, 132291);
                mwe.A0C = ECF.A0W(null, 132292);
                mwe.A02 = ECF.A0W(null, 132287);
                mwe.A05 = ECF.A0W(null, 132152);
                mwe.A04 = ECF.A0W(null, 132301);
                mwe.A03 = ECF.A0W(null, 132134);
                mwe.A00 = ECF.A0W(null, 132290);
                mwe.A01 = ECF.A0W(null, 132162);
                mwe.A0B = ECF.A0W(null, 132285);
                mwe.A0D = ECF.A0W(null, 132304);
                mwe.A06 = ECF.A0W(null, 132296);
                mwe.A07 = ECF.A0W(null, 132153);
                mwe.A08 = ECF.A0W(null, 132293);
                mwe.A09 = ECF.A0W(null, 132302);
                mwe.A0G = ECF.A0W(null, 132284);
                mwe.A0F = ECF.A0W(null, 132294);
                mwe.A0H = ECF.A0W(null, 132255);
                mwe.A0I = ECF.A0W(null, 132154);
                mwe.A0E = ECF.A0W(null, 132295);
                mwe.A0J = ECF.A0W(null, 132256);
                mwe.A0K = ECF.A0W(null, 132288);
                mwe.A0M = ECF.A0W(null, 132283);
                mwe.A0L = ECF.A0W(null, 132300);
                mwe.A0O = ECF.A0W(null, 132303);
                mwe.A0N = ECF.A0W(null, 132257);
                mwe.A0P = ECF.A0W(null, 132132);
                mwe.A0Q = c45u.BBz();
                c49747Nwj = mwe;
                break;
            case 1215:
                ?? nuM = new NuM();
                nuM.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuM;
                break;
            case 1216:
                ?? nuK = new NuK();
                NuM nuM2 = (NuM) AbstractC272018e.A06(132287);
                nuK.A00 = AbstractC44814L6t.A0U();
                nuK.A01 = nuM2;
                c49747Nwj = nuK;
                break;
            case 1217:
                ?? nuA = new NuA();
                nuA.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuA;
                break;
            case 1218:
                ?? nu8 = new Nu8();
                nu8.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nu8;
                break;
            case 1219:
                return new NuR();
            case 1220:
                return new NuS();
            case 1221:
                ?? nuE = new NuE();
                nuE.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuE;
                break;
            case 1222:
                ?? nuG = new NuG();
                nuG.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuG;
                break;
            case 1223:
                ?? nuF = new NuF();
                nuF.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuF;
                break;
            case 1224:
                ?? nuC = new NuC();
                nuC.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuC;
                break;
            case 1225:
                return new C48044Mse();
            case 1226:
                return new C47794MoN();
            case 1227:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                ?? n2j = new N2J();
                n2j.A01 = c1AeA0D;
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                n2j.A02 = (C48044Mse) AbstractC272018e.A09(interfaceC76673fl, 132297);
                n2j.A00 = ECI.A09(interfaceC76673fl);
                n2j.A03 = (NMB) C272118f.A01(132002);
                c49747Nwj = n2j;
                break;
            case 1228:
                ?? nuI = new NuI();
                nuI.A00 = AbstractC44814L6t.A0U();
                c49747Nwj = nuI;
                break;
            case 1229:
                return new NuP();
            case 1230:
                return new NuQ();
            case 1231:
                return new NuX();
            case 1232:
                return new NuT();
            case 1233:
                ?? c48145Mue = new C48145Mue();
                c48145Mue.A01 = ECG.A0B();
                c48145Mue.A03 = false;
                c48145Mue.A04 = false;
                c48145Mue.A00 = (Context) obj;
                c49747Nwj = c48145Mue;
                break;
            case 1234:
                ?? c47940Mqr = new C47940Mqr();
                c47940Mqr.A01 = new C44818L6z((Object) c47940Mqr, 25);
                c47940Mqr.A00 = c45u.BBz();
                c49747Nwj = c47940Mqr;
                break;
            case 1235:
                C46453M2i c46453M2i = new C46453M2i(ECH.A03());
                C273418w c273418wA0b2 = AbstractC93734aB.A0b();
                c46453M2i.A01(C18N.A0T(((C28991He) AbstractC272018e.A06(69206)).A0H));
                c46453M2i.setTitle(2132030716);
                c46453M2i.setSummaryOn(2132030912);
                c46453M2i.setSummaryOff(2132030911);
                c46453M2i.setDefaultValue(C18P.A0b(AbstractC44812L6r.A0e(c273418wA0b2), 36310632785118203L));
                return c46453M2i;
            case 1236:
                C46454M2j c46454M2j = new C46454M2j(ECH.A03());
                c46454M2j.A01(C18N.A0T(((C28991He) AbstractC272018e.A06(69206)).A0M));
                A0C(c46454M2j, 2132030918);
                return c46454M2j;
            case 1237:
                M2h m2h = new M2h(ECH.A03());
                m2h.A01(C18N.A0T(((C28991He) AbstractC272018e.A06(69206)).A0C));
                A0C(m2h, 2132030684);
                return m2h;
            case 1238:
                M2f m2f = new M2f(ECH.A03());
                m2f.A01(C18N.A0T(((C28991He) AbstractC272018e.A06(69206)).A02));
                A0C(m2f, 2132030913);
                return m2f;
            case 1239:
                M2e m2e = new M2e(ECH.A03());
                m2e.A01(C18N.A0T(((C28991He) AbstractC272018e.A06(69206)).A01));
                m2e.setTitle(2132030910);
                m2e.setSummaryOn(2132030909);
                m2e.setSummaryOff(2132030908);
                m2e.setDefaultValue(Boolean.valueOf(m2e.A00.A03(false)));
                return m2e;
            case 1240:
                return new C48378N0w();
            case 1241:
                return new SadDataOverlayAppJob();
            case 1242:
                return new C3LF();
            case 1243:
                ?? nOl = new NOl();
                nOl.A00 = ECH.A03();
                nOl.A05 = AbstractC93744aC.A0F();
                nOl.A04 = AbstractC93744aC.A0G();
                nOl.A06 = AbstractC36436HSr.A0Y();
                nOl.A03 = AbstractC44811L6q.A0C();
                nOl.A07 = ECG.A0B();
                nOl.A0K = C18N.A1X(AbstractC44812L6r.A0e(AbstractC93734aB.A0b()), 36323938589365227L);
                nOl.A08 = c45u.BBz();
                c49747Nwj = nOl;
                break;
            case 1244:
                return new C47827Mou();
            case 1245:
                return new QXL();
            case 1246:
                return new C49736Nvw();
            case 1247:
                return new C49737Nvx();
            case 1248:
                return new Nvv();
            case 1249:
                return new C47720Mn5();
            case 1250:
                return new NNG();
            case 1251:
                return new C43D();
            case 1252:
                return new C48685NKi();
            case 1253:
                try {
                    return KeyFactory.getInstance("RSA");
                } catch (NoSuchAlgorithmException e) {
                    throw C18N.A0r("Failed to get an instance of KeyFactory", e);
                }
            case 1254:
                try {
                    return KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                } catch (NoSuchAlgorithmException | NoSuchProviderException e2) {
                    throw C18N.A0r("Failed to get an instance of KeyPairGenerator", e2);
                }
            case 1255:
                try {
                    return KeyStore.getInstance("AndroidKeyStore");
                } catch (KeyStoreException e3) {
                    throw C18N.A0r("Failed to get an instance of KeyStore", e3);
                }
            case 1256:
                try {
                    return Cipher.getInstance("RSA/ECB/PKCS1Padding");
                } catch (GeneralSecurityException e4) {
                    throw C18N.A0r("Failed to get an instance of Cipher", e4);
                }
            case 1257:
                return new C1NV((AbstractC49313Nls) AbstractC272018e.A06(132034), A00((AbstractC49313Nls) AbstractC93744aC.A0b(101304)));
            case 1258:
                return C28231Dh.A01((Context) obj, 132142);
            case 1259:
                return A00((AbstractC49314Nlt) AbstractC93744aC.A0b(131987));
            case 1260:
                return A00((AbstractC49314Nlt) AbstractC93744aC.A0b(131986));
            case 1261:
                return A00((AbstractC49314Nlt) AbstractC93744aC.A0b(131988));
            case 1262:
                return new C1NV((AbstractC71343Pu) AbstractC93744aC.A0b(132078), new C1NV((AbstractC71343Pu) AbstractC93744aC.A0b(132165), A00((AbstractC71343Pu) AbstractC93744aC.A0b(132067))));
            case 1263:
                return A00((AbstractC49314Nlt) AbstractC93744aC.A0b(131989));
            case 1264:
            case 1265:
                return AbstractC93734aB.A11() == C02P.A0Q ? EnumC275419y.A08 : EnumC275419y.A04;
            case 1266:
            case 1267:
            case 1268:
            case 1269:
                return C1C7.A03(null, (AnonymousClass473) obj, 131162);
            case 1270:
                return A00((AbstractC89044Df) C1C7.A05(AbstractC165617oR.A0i(obj), 100321));
            case 1271:
                return new C48255My7();
            case 1272:
                return new CSOMIntentHandler();
            case 1273:
                return new C48251My1();
            case 1274:
                return new C49500NpT();
            case 1275:
                return new NpX();
            case 1276:
                return new Mp0();
            case 1277:
                return new C49490NpC();
            case 1278:
                ?? c49318Nlx = new C49318Nlx();
                c49318Nlx.A07 = ECF.A0W(null, 131828);
                c49318Nlx.A08 = ECF.A0W(null, 131823);
                c49318Nlx.A09 = ECF.A0W(null, 132349);
                c49318Nlx.A0A = ECF.A0W(null, 131811);
                c49318Nlx.A03 = ECF.A0W(null, 131810);
                c49318Nlx.A05 = ECF.A0W(null, 131816);
                c49318Nlx.A02 = ECF.A0W(null, 100893);
                c49318Nlx.A01 = ECF.A0W(null, 131808);
                c49318Nlx.A00 = ECF.A0W(null, 131809);
                c49318Nlx.A04 = ECF.A0W(null, 131541);
                c49318Nlx.A06 = ECF.A0W(null, 131544);
                c49318Nlx.A0B = c45u.BBz();
                c49747Nwj = c49318Nlx;
                break;
            case 1279:
                return new C45205LZi();
            case 1280:
                return new LZZ();
            case 1281:
                return new Object() { // from class: X.5Kt
                    public final Context A04 = FbInjector.A00();
                    public final C273418w A00 = C273518x.A00(65991);
                    public final C273418w A02 = C273318u.A00(132351);
                    public final WeakHashMap A03 = new WeakHashMap();
                    public final C273418w A01 = C273518x.A00(131128);
                };
            case 1282:
                return new Object() { // from class: X.4VO
                    public final C273418w A00 = C273518x.A00(16518);

                    public static final void A00(EnumC26022CNw enumC26022CNw, Pip pip, C4PQ c4pq, C4VO c4vo, String str, String str2, String str3, String str4) {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c4vo.A00), "music_picker_event");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("session_id", str);
                            c62112rgA0A.A5q(enumC26022CNw, "product");
                            c62112rgA0A.A7f("action", str3);
                            c62112rgA0A.A7f(AbstractC44809L6o.A00(41), str2);
                            c62112rgA0A.A7h(c4pq, Location.EXTRAS);
                            c62112rgA0A.A7f("section", str4);
                            c62112rgA0A.A5q(pip, "product_surface");
                            c62112rgA0A.Beo();
                        }
                    }

                    public final void A01(C4PQ c4pq, String str, String str2) {
                        C24750yX.A0G(str, 1);
                        A00(EnumC26022CNw.A03, Pip.FEED, c4pq, this, str, str2, "auto_add_track_remove", null);
                    }
                };
            case 1283:
                return new NF7();
            case 1284:
                return new NFA();
            case 1285:
                return new C47230Med();
            case 1286:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                ?? c46964MYj = new C46964MYj();
                c46964MYj.A00 = c1AeA0D2;
                c46964MYj.A01 = (MVR) AbstractC93744aC.A0f(c1AeA0D2, 132482);
                c49747Nwj = c46964MYj;
                break;
            case 1287:
                return new C49155Nhf();
            case 1288:
                return new C47921MqW();
            case 1289:
                return new C48310Mz3();
            case 1290:
                return new C47919MqU();
            case 1291:
                return new NPK();
            case 1292:
                return new NM3();
            case 1293:
                return new C48669NFw();
            case 1294:
                return new C47879Mpo();
            case 1295:
                return new NMC();
            case 1296:
                return new LZJ();
            case 1297:
                ?? n3u = new N3U();
                C271818c c271818cA00 = C271818c.A00(16618);
                n3u.A01 = (NQE) C28231Dh.A01(ECH.A03(), 132370);
                n3u.A00 = c271818cA00;
                c49747Nwj = n3u;
                break;
            case 1298:
                return C28231Dh.A01((Context) obj, 132374);
            case 1299:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                ?? msv = new MSV();
                msv.A01 = c1AeA0D3;
                msv.A00 = C18N.A0D();
                msv.A02 = C273518x.A00(66220);
                c49747Nwj = msv;
                break;
            case 1300:
                return new C48033MsT();
            case 1301:
                return new C48637NDp();
            case 1302:
                ?? nqe = new NQE();
                nqe.A04 = C271818c.A00(66220);
                nqe.A06 = C271818c.A00(132373);
                nqe.A05 = C271918d.A00(67724);
                nqe.A02 = C271818c.A00(67365);
                nqe.A01 = (C34421dv) C272118f.A01(67655);
                nqe.A03 = AbstractC93744aC.A0F();
                nqe.A00 = (Context) obj;
                C18960nH.A0N("NeueNuxNextStepManager", "NeueNuxNextStepManagerImpl created %1$s", nqe);
                nqe.A08 = C271918d.A00(82185);
                nqe.A07 = C271918d.A00(131282);
                c49747Nwj = nqe;
                break;
            case 1303:
                return new C48099Mtg();
            case 1304:
                return new C49523Npw();
            case 1305:
                return new M4ANDXEligibilityFetcher();
            case 1306:
                ?? c49362Nmm = new C49362Nmm();
                c49362Nmm.A03 = (C48256My8) AbstractC272018e.A06(131602);
                c49362Nmm.A00 = (C273618z) C272118f.A01(67309);
                c49362Nmm.A01 = AbstractC44811L6q.A0E();
                c49362Nmm.A04 = (C48624NCx) AbstractC272018e.A06(132381);
                c49362Nmm.A02 = c45u.BBz();
                c49747Nwj = c49362Nmm;
                break;
            case 1307:
                return new C47780Mo8();
            case 1308:
                return new Mo7();
            case 1309:
                return new C48624NCx();
            case 1310:
                return new C47936Mqn();
            case 1311:
                return new C48103Mtk();
            case 1312:
                return new NGg();
            case 1313:
                ?? msw = new MSW();
                msw.A02 = new C44858L8u(AbstractC272018e.A06(66026), msw, 6);
                c49747Nwj = msw;
                break;
            case 1314:
                ?? c49207Njl = new C49207Njl();
                c49207Njl.A02 = ECG.A0F(65947);
                c49207Njl.A03 = ECK.A0N();
                c49207Njl.A04 = c45u.BBz();
                c49747Nwj = c49207Njl;
                break;
            case 1315:
                return C58832TdQ.A00(c45u);
            case 1316:
                ?? mxk = new MXK();
                mxk.A01 = (N3U) AbstractC272018e.A06(132369);
                mxk.A02 = (NMC) C272118f.A01(132367);
                mxk.A00 = c45u.BBz();
                c49747Nwj = mxk;
                break;
            case 1317:
                return new LZ5();
            case 1318:
                return new C47769Mnt();
            case 1319:
                return new C48977NeO();
            case 1320:
                BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
                C49Y c49y = (C49Y) AbstractC44811L6q.A0S(65619);
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
                C02S c02s = (C02S) C272118f.A01(131140);
                InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                Set setA0A = AbstractC272018e.A0A(16974);
                C48403N2z c48403N2z = (C48403N2z) AbstractC272018e.A05(98685);
                ?? contactsUploadRunner = new ContactsUploadRunner();
                contactsUploadRunner.A05 = new ContactsUploadState(EnumC46566MFt.NOT_STARTED, null, null, 0, 0, 0);
                contactsUploadRunner.A06 = ContactsUploadVisibility.HIDE;
                ((C29561Jx) C272118f.A01(67657)).A00.add(contactsUploadRunner);
                contactsUploadRunner.A09 = blueServiceOperationFactory;
                contactsUploadRunner.A02 = c49y;
                contactsUploadRunner.A0A = fbSharedPreferencesA0W;
                contactsUploadRunner.A00 = c35291fi;
                contactsUploadRunner.A04 = c02s;
                contactsUploadRunner.A03 = interfaceC17960lNA0P;
                contactsUploadRunner.A0B = setA0A;
                contactsUploadRunner.A07 = c48403N2z;
                contactsUploadRunner.A01 = (FbUserSession) obj;
                c49747Nwj = contactsUploadRunner;
                break;
            case 1321:
                return new CredentialManagerConfigHelper();
            case 1322:
                return new C44957LEe();
            case 1323:
                return new CredentialManagerGatingHelper();
            case 1324:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                ?? credentialManagerSaveHelper = new CredentialManagerSaveHelper();
                credentialManagerSaveHelper.A00 = contextA0C;
                credentialManagerSaveHelper.A03 = C273318u.A00(132394);
                credentialManagerSaveHelper.A02 = C273318u.A00(131826);
                C46786MPs c46786MPs = new C46786MPs();
                c46786MPs.A01 = "";
                c46786MPs.A00 = "";
                credentialManagerSaveHelper.A01 = c46786MPs;
                c49747Nwj = credentialManagerSaveHelper;
                break;
            case 1325:
                return new CredentialManagerFetchHelper();
            case 1326:
                return new N1W();
            case 1327:
                return new C4UJ();
            case 1328:
                return new N2P();
            case 1329:
                return new NCI();
            case 1330:
                return new C47746MnV();
            case 1331:
                return new C47676MmM();
            case 1332:
                ?? nOz = new NOz();
                nOz.A0E = C271818c.A00(16477);
                nOz.A0B = EnumC46567MFu.INIT;
                nOz.A0F = c45u.BBz();
                Context contextA03 = ECH.A03();
                ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A06(65552);
                C1BZ c1bz = (C1BZ) C272118f.A01(66298);
                nOz.A00 = contextA03;
                nOz.A09 = new NR1(nOz);
                nOz.A0I = executorService;
                nOz.A05 = interfaceC90234Iy;
                C24750yX.A0G(contextA03, 0);
                if (contextA03 instanceof Activity) {
                    Activity activity = (Activity) contextA03;
                    if (activity.getParent() != null) {
                        contextA03 = activity.getParent();
                    }
                }
                C24750yX.A0C(contextA03);
                nOz.A01 = contextA03;
                nOz.A07 = c1bz;
                nOz.A04 = C19p.A07;
                c49747Nwj = nOz;
                break;
            case 1333:
                return new C49173Nhx();
            case 1334:
                return new Nj9();
            case 1335:
                return new NFE();
            case 1336:
                return new C49194Nj7();
            case 1337:
                return new C48306Myz();
            case 1338:
                return new C49485Np6();
            case 1339:
                return new G34();
            case 1340:
                return new C157827ag();
            case 1341:
                return new C49326NmA();
            case 1342:
                return new C3T9();
            case 1343:
                return new C47675MmL();
            case 1344:
                return new NKY();
            case 1345:
                return new NNL();
            case 1346:
                return new C48409N3p();
            case 1347:
                C1Ae c1Ae = new C1Ae(c45u, new int[0]);
                ?? c49024NfE = new C49024NfE();
                c49024NfE.A00 = c1Ae;
                InterfaceC76673fl interfaceC76673fl2 = c1Ae.A00.A00;
                c49024NfE.A05 = C273318u.A03(interfaceC76673fl2, 65552);
                c49024NfE.A02 = AbstractC165607oQ.A0O();
                c49024NfE.A04 = C273518x.A00(65733);
                c49024NfE.A01 = C273318u.A03(interfaceC76673fl2, 132421);
                c49024NfE.A03 = C273318u.A03(interfaceC76673fl2, 132494);
                AbstractC63382tr abstractC63382trA05 = AbstractC43031uk.A05(false);
                c49024NfE.A07 = abstractC63382trA05;
                c49024NfE.A06 = AbstractC43031uk.A02(C0RG.A0N);
                c49024NfE.A08 = AbstractC42831uN.A02(C0AQ.A02(abstractC63382trA05, new C2tq(null)));
                c49747Nwj = c49024NfE;
                break;
            case 1348:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                ?? c49023NfD = new C49023NfD();
                c49023NfD.A01 = c1AeA0D4;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D4.A00.A00;
                c49023NfD.A05 = C273318u.A03(interfaceC76673fl3, 65552);
                c49023NfD.A03 = C273318u.A03(interfaceC76673fl3, 132494);
                c49023NfD.A02 = AbstractC165607oQ.A0O();
                c49023NfD.A04 = C273518x.A00(49403);
                c49747Nwj = c49023NfD;
                break;
            default:
                return A08(obj, c45u, i, i2);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49747Nwj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x05d0: INVOKE (r0 I:X.1Zo) = (r2v0 ?? I:java.lang.String), (r1v0 ?? I:java.lang.String), (r3 I:int), (r0 I:boolean) STATIC call: X.3KH.A00(java.lang.String, java.lang.String, int, boolean):X.1Zo A[MD:(java.lang.String, java.lang.String, int, boolean):X.1Zo (m)], block:B:367:0x05c9 */
    /* JADX WARN: Type inference failed for: r1v109, types: [com.facebook.quickpromotion.ondemand.PushOnDemandControllerManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v110, types: [com.facebook.quickpromotion.ondemand.OnDemandControllerManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v113, types: [X.NFW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v117, types: [X.Mv1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v35, types: [X.NoM, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v37, types: [X.NoE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v39, types: [X.NoD, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v41, types: [X.NoG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v43, types: [X.NoF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v44, types: [X.NoN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v45, types: [X.Mvs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v53, types: [X.MZR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v59, types: [X.MSJ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v62, types: [X.MVO, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v63, types: [X.NFK, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v64, types: [X.5sU, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v66, types: [X.NoH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v67, types: [X.40v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v68, types: [X.40v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v69, types: [X.40v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v74, types: [X.CWX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v76, types: [X.4Lf, X.4Qk] */
    /* JADX WARN: Type inference failed for: r1v77, types: [X.52I, X.M1a] */
    /* JADX WARN: Type inference failed for: r1v78, types: [X.NeT, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v79, types: [X.N2G, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.LVw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v82, types: [X.M1d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v83, types: [X.M1b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v84, types: [X.Niv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v85, types: [X.MYs, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v99, types: [X.3L2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v58, types: [X.Msc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12, types: [X.MXq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [X.LIj, android.preference.Preference, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v33, types: [X.CSw, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14, types: [X.NOk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16, types: [X.Nlv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v21, types: [X.N12, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.4g6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.Mql, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.Nm3, java.lang.Object] */
    public static Object A0B(Object obj, C45U c45u, int i, int i2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ?? A00;
        ?? nOk;
        Host host;
        Host host2;
        LxB lxB;
        Host host3;
        Host host4;
        Host host5;
        C49439NoI c49439NoI;
        NiR niR;
        N2M n2m;
        String strA00;
        try {
            try {
                switch (i2) {
                    case 673:
                        Ni5 ni5 = (Ni5) AbstractC272018e.A05(131747);
                        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                        MYQ myq = (MYQ) AbstractC272018e.A05(131777);
                        C49158Nhi c49158Nhi = (C49158Nhi) C272118f.A01(131746);
                        QPLUserFlowImpl qPLUserFlowImpl = null;
                        if (!((FbUserSessionImpl) C1BN.A03()).A04) {
                            AbstractC272018e.A05(66334);
                            qPLUserFlowImpl = new QPLUserFlowImpl(false);
                        }
                        MZV mzv = new MZV();
                        C47678MmO c47678MmO = new C47678MmO();
                        mzv.A01 = c47678MmO;
                        mzv.A03 = AbstractC44812L6r.A1D();
                        mzv.A02 = AbstractC44812L6r.A1D();
                        MUn mUn = new MUn();
                        mUn.A05 = quickPerformanceLoggerA0m;
                        mUn.A00 = ni5;
                        MQB mqb = new MQB();
                        mqb.A01 = c47678MmO.A00;
                        mqb.A00 = c47678MmO;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mUn.A02 = mqb;
                        C48188Mva c48188Mva = new C48188Mva();
                        mUn.A01 = c48188Mva;
                        if (c49158Nhi != null) {
                            c49158Nhi.A00 = c48188Mva;
                        }
                        mUn.A03 = myq;
                        mUn.A04 = qPLUserFlowImpl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mzv.A00 = mUn;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return mzv;
                    case 674:
                        return new C49158Nhi();
                    case 675:
                        return new Ni5();
                    case 676:
                        return new C49161Nhl();
                    case 677:
                        return new C49169Nht();
                    case 678:
                        return new C49162Nhm();
                    case 679:
                        return new C49168Nhs();
                    case 680:
                        return new C49167Nhr();
                    case 681:
                        return new C49170Nhu();
                    case 682:
                        return new InterfaceC876346d() { // from class: X.3O2
                            public final C0M4 A01 = C271818c.A00(68348);
                            public final C0M4 A00 = C271818c.A00(132455);

                            @Override // p000X.InterfaceC876346d
                            public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                this.A01.get();
                                boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36315477496506184L);
                                C0M4 c0m4 = this.A00;
                                C46219Lu4 c46219Lu4 = (C46219Lu4) c0m4.get();
                                if (!zA1X) {
                                    c46219Lu4.A0A("SkipUploadTaskTrackerFlytrap", "msys_bug_reporter");
                                    return new LVO("TaskTracker upload to flytrap is disabled");
                                }
                                c46219Lu4.A09("MsysTaskTracker");
                                PrintWriter printWriter = new PrintWriter(file);
                                try {
                                    TaskTracker taskTracker = TaskTracker.TRACKER_UTILITY;
                                    synchronized (TaskTracker.class) {
                                        try {
                                            TaskTracker.printTaskTracker(printWriter, TaskTracker.TRACKER_MAIN);
                                            TaskTracker.printTaskTracker(printWriter, TaskTracker.TRACKER_DATABASE);
                                            TaskTracker.printTaskTracker(printWriter, TaskTracker.TRACKER_NETWORK);
                                            TaskTracker.printTaskTracker(printWriter, TaskTracker.TRACKER_UTILITY);
                                            TaskTracker.printTaskTracker(printWriter, TaskTracker.TRACKER_CRYPTO);
                                            TaskTracker.printTaskTracker(printWriter, TaskTracker.TRACKER_DATABASE_READ_ONLY);
                                            TaskTracker.printTaskTracker(printWriter, TaskTracker.TRACKER_MPS);
                                        } catch (IOException e) {
                                            C18960nH.A0J("TaskTracker", "TaskTracker failed to dump state", e);
                                        }
                                    }
                                    printWriter.flush();
                                    printWriter.close();
                                    ((C46219Lu4) c0m4.get()).A08("MsysTaskTracker");
                                    return LVP.A00;
                                } catch (Throwable th) {
                                    try {
                                        printWriter.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        throw th;
                                    }
                                }
                            }

                            @Override // p000X.InterfaceC876346d
                            public String getFilename() {
                                return "task_trackers.txt";
                            }

                            @Override // p000X.InterfaceC876346d
                            public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
                                C1BN.A06(C18Q.A09());
                                return !((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36310581239612061L, false);
                            }

                            @Override // p000X.InterfaceC876346d
                            public String getTag() {
                                return "MsysTaskTrackerFileProvider";
                            }

                            @Override // p000X.InterfaceC876346d
                            public boolean isMemoryIntensive() {
                                return false;
                            }

                            @Override // p000X.InterfaceC876346d
                            public boolean isUserIdentifiable() {
                                return false;
                            }

                            @Override // p000X.InterfaceC876346d
                            public void prepareDataForWriting(FbUserSession fbUserSession) {
                            }
                        };
                    case 683:
                        return new C46249Lut();
                    case 684:
                        return new C46248Lus();
                    case 685:
                        return new C46250Luu();
                    case 686:
                        return new C46251Luv();
                    case 687:
                        return new C46252Luw();
                    case 688:
                        return new N65();
                    case 689:
                        return new C49159Nhj();
                    case 690:
                        Context contextA00 = FbInjector.A00();
                        C32341Zl c32341Zl = new C32341Zl();
                        c32341Zl.A05(contextA00.getAssets(), 2);
                        return new C3LT(c32341Zl.A03.A02);
                    case 691:
                        Context contextA002 = FbInjector.A00();
                        C32341Zl c32341Zl2 = new C32341Zl();
                        c32341Zl2.A05(contextA002.getAssets(), 4);
                        return new C3LT(c32341Zl2.A03.A02);
                    case 692:
                        return C3EK.A00(2, false);
                    case 693:
                        Context contextA003 = FbInjector.A00();
                        AbstractC272018e.A05(111);
                        String strA01 = C32341Zl.A01(contextA003.getAssets(), 2);
                        C24750yX.A0F(strA01);
                        return strA01;
                    case 694:
                        return C3EK.A00(2, true);
                    case 695:
                        try {
                            try {
                                BufferedReader bufferedReaderA0y = AbstractC44812L6r.A0y(FbInjector.A00().getAssets().open(AbstractC10760Rg.A0k("params_map", "", ".txt")));
                                try {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    boolean z = true;
                                    while (true) {
                                        String line = bufferedReaderA0y.readLine();
                                        if (line == null) {
                                            strA00 = stringBuffer.toString();
                                            bufferedReaderA0y.close();
                                            break;
                                        } else {
                                            if (z) {
                                                if (!line.startsWith("v2,")) {
                                                    throw AnonymousClass001.A0T("ParamsMap currently only supports version 2");
                                                }
                                                z = false;
                                            }
                                            stringBuffer.append(line);
                                            stringBuffer.append('\n');
                                        }
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedReaderA0y.close();
                                    } catch (Throwable th2) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException | RuntimeException e) {
                                if (e instanceof RuntimeException) {
                                    throw C18N.A0r("ParamsMap currently only supports version 2", e);
                                }
                                throw C18N.A0r("IOException encountered while reading asset", e);
                            }
                        } catch (IOException unused) {
                            strA00 = C157507a9.A00();
                            break;
                        }
                    case 696:
                        return C3EK.A00(4, false);
                    case 697:
                        return C3EK.A00(3, false);
                    case 698:
                        Context contextA004 = FbInjector.A00();
                        AbstractC272018e.A05(111);
                        String strA012 = C32341Zl.A01(contextA004.getAssets(), 4);
                        C24750yX.A0F(strA012);
                        return strA012;
                    case 699:
                        Context contextA005 = FbInjector.A00();
                        AbstractC272018e.A05(111);
                        String strA013 = C32341Zl.A01(contextA005.getAssets(), 3);
                        C24750yX.A0F(strA013);
                        return strA013;
                    case 700:
                        return C3EK.A00(4, true);
                    case 701:
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/sys/kernel/random/boot_id"));
                            try {
                                UUID uuidFromString = UUID.fromString(bufferedReader.readLine());
                                bufferedReader.close();
                                return uuidFromString;
                            } finally {
                            }
                        } catch (Exception e2) {
                            C18960nH.A0H("BootIdReader", "Error reading boot_id from procfs", e2);
                            return null;
                        }
                    case 702:
                        N2M n2m2 = new N2M();
                        n2m2.A02 = C271818c.A00(67578);
                        n2m2.A01 = C271918d.A00(131777);
                        n2m2.A00 = (FbUserSession) obj;
                        n2m = n2m2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 703:
                        return new NCZ();
                    case 704:
                        return new C47680MmQ();
                    case 705:
                        C02S c02sA0N = AbstractC44812L6r.A0N();
                        ?? lVw = new LVw();
                        lVw.A00 = c02sA0N;
                        n2m = lVw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 706:
                        FbUserSession fbUserSession = (FbUserSession) obj;
                        NiR niR2 = new NiR();
                        niR2.A02 = C271918d.A00(131794);
                        C271918d c271918dA00 = C271918d.A00(390);
                        C271918d c271918dA002 = C271918d.A00(131777);
                        C271918d c271918dA003 = C271918d.A00(67667);
                        niR2.A03 = C271918d.A00(69211);
                        LVw lVw2 = (LVw) ((MYQ) c271918dA002.get());
                        AbstractC93764aE.A0g();
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        if (lVw2.A00.A02 == C02P.A0Q && C18N.A1X(interfaceC90164IoA08, 36312655703512463L)) {
                            NiR.A04.put(EnumC52240Phk.A06, Arrays.asList("pytorch", "arservicesoptional"));
                        }
                        Map map = NiR.A04;
                        C8Ea c8Ea = (C8Ea) c271918dA003.get();
                        MS1 ms1 = new MS1();
                        ms1.A02 = map;
                        ms1.A01 = AnonymousClass001.A0v(map.keySet());
                        ms1.A00 = c8Ea;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        niR2.A00 = ms1;
                        niR2.A01 = ((HTL) c271918dA00.get()).A03(FbInjector.A00(), fbUserSession);
                        niR = niR2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return niR;
                    case 707:
                        FbUserSession fbUserSession2 = (FbUserSession) obj;
                        NiS niS = new NiS();
                        C271918d c271918dA004 = C271918d.A00(390);
                        niS.A02 = C271918d.A00(131795);
                        C271918d c271918dA005 = C271918d.A00(131777);
                        C271918d c271918dA006 = C271918d.A00(67667);
                        niS.A03 = C271918d.A00(67992);
                        Map map2 = ((LVw) c271918dA005.get()).A00.A02 == C02P.A0Q ? NiS.A04 : NiS.A05;
                        C8Ea c8Ea2 = (C8Ea) c271918dA006.get();
                        MS1 ms12 = new MS1();
                        ms12.A02 = map2;
                        ms12.A01 = AnonymousClass001.A0v(map2.keySet());
                        ms12.A00 = c8Ea2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        niS.A00 = ms12;
                        niS.A01 = ((HTL) c271918dA004.get()).A03(FbInjector.A00(), fbUserSession2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return niS;
                    case 708:
                        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                        ?? c96804g6 = new C96804g6();
                        c96804g6.A03 = fbUserSessionA0A;
                        c96804g6.A00 = 4096;
                        c96804g6.A01 = 4;
                        c96804g6.A06 = "LogcatFbSdcardLogger";
                        Context contextA006 = FbInjector.A00();
                        FBCask fBCaskA0q = AbstractC44812L6r.A0q();
                        c96804g6.A02 = contextA006;
                        c96804g6.A05 = fBCaskA0q.A03(fbUserSessionA0A, new C2OR(fBCaskA0q.BOp(null, 1262895494)), 887820177);
                        ((C29561Jx) C272118f.A01(67657)).A02.add(c96804g6);
                        c96804g6.A00 = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36592056215929200L, OdexSchemeArtXdex.STATE_PGO_NEEDED);
                        niR = c96804g6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return niR;
                    case 709:
                        return new C48427N4p();
                    case 710:
                        return new C47242Mep();
                    case 711:
                        return new C3JQ();
                    case 712:
                        return new Ca1();
                    case 713:
                        return new InspirationMessengerAppJob();
                    case 714:
                        return new C47718Mn3();
                    case 715:
                        return new C48618NCq();
                    case 716:
                        FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                        ?? c47934Mql = new C47934Mql();
                        c47934Mql.A00 = fbUserSessionA0A2;
                        C273418w c273418wA0Q = AbstractC93754aD.A0Q(131789);
                        c47934Mql.A01 = c273418wA0Q;
                        VersionedCapability versionedCapability = VersionedCapability.FaceExpressionFitting;
                        C22538AnI c22538AnI = new C22538AnI(2, fbUserSessionA0A2, c47934Mql);
                        MOX mox = (MOX) C273418w.A0D(c273418wA0Q);
                        NiF niF = new NiF(versionedCapability, c22538AnI);
                        InterfaceC76673fl interfaceC76673fl = mox.A00;
                        ((NiS) C1C7.A03(interfaceC76673fl, ECI.A0F(interfaceC76673fl), 131779)).AlB(new Ni1(niF, mox));
                        niR = c47934Mql;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return niR;
                    case 717:
                        MOX mox2 = new MOX();
                        mox2.A00 = c45u.BBz();
                        return mox2;
                    case 718:
                        FbUserSession fbUserSession3 = (FbUserSession) obj;
                        C24750yX.A0G(fbUserSession3, 1);
                        C46894MVb c46894MVb = new C46894MVb();
                        c46894MVb.A00 = fbUserSession3;
                        c46894MVb.A06 = C273518x.A00(16427);
                        c46894MVb.A03 = C273318u.A00(131777);
                        c46894MVb.A05 = AbstractC29061Hl.A02(fbUserSession3, 99378);
                        c46894MVb.A04 = AbstractC29061Hl.A02(fbUserSession3, 131774);
                        c46894MVb.A02 = AbstractC165607oQ.A0O();
                        C95214d3 c95214d3 = (C95214d3) AbstractC93754aD.A0l(49559);
                        C24750yX.A0G(c95214d3, 2);
                        MQC mqc = new MQC();
                        mqc.A00 = fbUserSession3;
                        mqc.A01 = c95214d3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C46927MWq c46927MWq = new C46927MWq();
                        c46927MWq.A00 = mqc;
                        c46927MWq.A01 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C273418w.A0G(c46894MVb.A03);
                        AbstractC93764aE.A0g();
                        boolean zA1X = C18N.A1X(C1CO.A08(), 2342161209719010868L);
                        ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(c46894MVb.A06);
                        C24750yX.A0G(scheduledExecutorServiceA0z, 2);
                        MZZ mzz = new MZZ();
                        mzz.A00 = c46927MWq;
                        mzz.A02 = scheduledExecutorServiceA0z;
                        mzz.A04 = zA1X ? null : EnumC40006IyV.NOT_APPLICABLE;
                        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
                        C24750yX.A0C(listSynchronizedList);
                        mzz.A01 = listSynchronizedList;
                        mzz.A03 = new ReentrantLock();
                        int i3 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46894MVb.A01 = mzz;
                        if (zA1X) {
                            NCC ncc = (NCC) C273418w.A0D(c46894MVb.A05);
                            C95214d3 c95214d32 = (C95214d3) AbstractC93754aD.A0l(49559);
                            C24750yX.A0G(c95214d32, 2);
                            MQC mqc2 = new MQC();
                            mqc2.A00 = fbUserSession3;
                            mqc2.A01 = c95214d32;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ARDFileCache aRDFileCacheA01 = ((N2M) C273418w.A0D(c46894MVb.A04)).A01();
                            C0NH c0nhA06 = C273418w.A06(c46894MVb.A02);
                            C24750yX.A0G(ncc, 2);
                            C24750yX.A0G(c0nhA06, 5);
                            C46944MXl c46944MXl = new C46944MXl();
                            c46944MXl.A00 = mzz;
                            c46944MXl.A03 = ncc;
                            c46944MXl.A02 = mqc2;
                            c46944MXl.A01 = aRDFileCacheA01;
                            c46944MXl.A04 = c0nhA06;
                            mzz.A01.add(LBf.A00(c46944MXl, 5));
                            EnumC40006IyV enumC40006IyV = mzz.A04;
                            if (enumC40006IyV == null) {
                                enumC40006IyV = EnumC40006IyV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            }
                            if (enumC40006IyV == EnumC40006IyV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) {
                                mzz.A00();
                            } else {
                                c46944MXl.A00(enumC40006IyV);
                            }
                            i3 = 0;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c46894MVb.flmEffectsDeletionManager = c46944MXl;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                        return c46894MVb;
                    case 719:
                        return new C111215Jj();
                    case 720:
                        return new C48352Mzq();
                    case 721:
                        return new NFB();
                    case 722:
                        return new NiU();
                    case 723:
                        return new NiV();
                    case 724:
                        return AbstractC46061LpA.A00(obj);
                    case 725:
                        return new NpU();
                    case 726:
                        C49439NoI c49439NoI2 = new C49439NoI();
                        C0L4 c0l4 = (C0L4) AbstractC272018e.A06(131144);
                        C44818L6z c44818L6z = new C44818L6z(c49439NoI2, 12);
                        c49439NoI2.A00 = c0l4;
                        c49439NoI2.A01 = c44818L6z;
                        c49439NoI = c49439NoI2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c49439NoI;
                    case 727:
                        return new C49479Noz();
                    case 728:
                        return new Np4();
                    case 729:
                        return new C49471Nor();
                    case 730:
                        return new NoU();
                    case 731:
                        return new C48323MzH();
                    case 732:
                        return new NKn();
                    case 733:
                        return new C49494NpN();
                    case 734:
                        return new C47893Mq3();
                    case 735:
                        ?? c49443NoM = new C49443NoM();
                        c49443NoM.A04 = (String) C272118f.A01(99107);
                        c49443NoM.A00 = (LFt) AbstractC272018e.A06(114784);
                        c49443NoM.A01 = (C97454hG) C272118f.A01(49161);
                        c49443NoM.A02 = C271818c.A00(49240);
                        c49443NoM.A03 = c45u.BBz();
                        n2m = c49443NoM;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 736:
                        return new C49489NpB();
                    case 737:
                        return new C49498NpR();
                    case 738:
                        return new NoQ();
                    case 739:
                        return new C49448NoS();
                    case 740:
                        L70 l70 = new L70(14);
                        ?? noE = new NoE();
                        noE.A00 = l70;
                        n2m = noE;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 741:
                        L70 l702 = new L70(13);
                        ?? noD = new NoD();
                        noD.A00 = l702;
                        n2m = noD;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 742:
                        return new C49464Nok();
                    case 743:
                        L70 l703 = new L70(16);
                        ?? c49437NoG = new C49437NoG();
                        c49437NoG.A00 = l703;
                        n2m = c49437NoG;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 744:
                        return new C49480Np0();
                    case 745:
                        return new C49449NoT();
                    case 746:
                        return new C49462Noi();
                    case 747:
                        L70 l704 = new L70(15);
                        ?? c49436NoF = new C49436NoF();
                        c49436NoF.A00 = l704;
                        n2m = c49436NoF;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 748:
                        return new C49467Non();
                    case 749:
                        return new C48969NeG();
                    case 750:
                        return new C37951kU();
                    case 751:
                        ?? c49444NoN = new C49444NoN();
                        c49444NoN.A01 = ECG.A0F(114784);
                        c49444NoN.A03 = C271818c.A00(65777);
                        c49444NoN.A02 = C271818c.A00(65570);
                        c49444NoN.A04 = c45u.BBz();
                        c49444NoN.A00 = AbstractC44812L6r.A0P();
                        n2m = c49444NoN;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 752:
                        return new L9I();
                    case 753:
                        return new C126135wd();
                    case 754:
                        return new L8B();
                    case 755:
                        ?? c48203Mvs = new C48203Mvs();
                        c48203Mvs.A04 = ECF.A0W(null, 66026);
                        c48203Mvs.A02 = ECF.A0W(null, 65947);
                        c48203Mvs.A07 = C271818c.A00(66262);
                        c48203Mvs.A05 = C271818c.A00(16683);
                        c48203Mvs.A06 = AbstractC93744aC.A0F();
                        c48203Mvs.A03 = AbstractC93744aC.A0H();
                        c48203Mvs.A0A = C271818c.A00(16474);
                        c48203Mvs.A00 = ECF.A0W(null, 101383);
                        c48203Mvs.A09 = C271818c.A00(132367);
                        c48203Mvs.A08 = ECF.A0W(null, 67863);
                        c48203Mvs.A0C = (C2LH) C272118f.A01(67321);
                        c48203Mvs.A0B = c45u.BBz();
                        c48203Mvs.A01 = ECF.A0W(null, 68401);
                        n2m = c48203Mvs;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 756:
                        return new NpY();
                    case 757:
                        return new C49459Nof();
                    case 758:
                        return new N2H();
                    case 759:
                        return new C46309Lw8();
                    case 760:
                        return new C48684NKh();
                    case 761:
                        return new N27();
                    case 762:
                        ?? c46949MXq = new C46949MXq();
                        c46949MXq.A02 = ECF.A0W(null, 132039);
                        c46949MXq.A00 = C271818c.A00(131098);
                        c46949MXq.A01 = ECF.A0W(null, 68409);
                        c46949MXq.A03 = c45u.BBz();
                        c46949MXq.A04 = new C44818L6z((Object) c46949MXq, 26);
                        c49439NoI = c46949MXq;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c49439NoI;
                    case 763:
                        return new C47806MoZ();
                    case 764:
                        return new C47942Mqt();
                    case 765:
                        Context context = (Context) obj;
                        ?? c49321Nm3 = new C49321Nm3();
                        c49321Nm3.A00 = context;
                        C43N c43n = (C43N) C272118f.A01(65732);
                        C49478Noy c49478Noy = (C49478Noy) AbstractC272018e.A05(131842);
                        C44818L6z c44818L6z2 = new C44818L6z((Object) c49321Nm3, 2);
                        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 131840);
                        c49321Nm3.A02 = c43n;
                        c49321Nm3.A01 = c49478Noy;
                        c49321Nm3.A04 = c44818L6z2;
                        c49321Nm3.A03 = c271918dA0J;
                        niR = c49321Nm3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return niR;
                    case 766:
                        MW2 mw2 = new MW2();
                        mw2.A09 = ECF.A0W(null, 131414);
                        mw2.A0A = c45u.BBz();
                        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
                        C49514Npn c49514Npn = (C49514Npn) AbstractC272018e.A09(null, 131972);
                        AbstractC272018e.A0E(66744);
                        C44818L6z c44818L6z3 = new C44818L6z(mw2, 1);
                        C34066G2z c34066G2z = (C34066G2z) AbstractC272018e.A09(null, 115432);
                        Ft5 ft5 = (Ft5) AbstractC272018e.A09(null, 99414);
                        FWH fwh = (FWH) AbstractC272018e.A09(null, 98647);
                        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
                        MaK maK = (MaK) AbstractC272018e.A09(null, 131841);
                        C47890Mq0 c47890Mq0 = (C47890Mq0) C272118f.A01(131839);
                        C271918d c271918dA0W = ECF.A0W(null, 69508);
                        C30851Pw c30851PwA0P = AbstractC44812L6r.A0P();
                        mw2.A0B = fbSharedPreferencesA0W;
                        mw2.A04 = c49514Npn;
                        mw2.A0C = c44818L6z3;
                        mw2.A00 = c34066G2z;
                        mw2.A01 = ft5;
                        mw2.A03 = fwh;
                        mw2.A06 = interfaceC17960lNA09;
                        mw2.A05 = maK;
                        mw2.A02 = c47890Mq0;
                        mw2.A08 = c271918dA0W;
                        mw2.A07 = c30851PwA0P;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return mw2;
                    case 767:
                        return new C47890Mq0();
                    case 768:
                        return AbstractC272018e.A06(131838);
                    case 769:
                        return new MaK();
                    case 770:
                        return new C49478Noy();
                    case 771:
                        return new MaI();
                    case 772:
                        return new LCG();
                    case 773:
                        return new C5PI();
                    case 774:
                        return new C5PB();
                    case 775:
                        return new C53B();
                    case 776:
                        return new M1W();
                    case 777:
                        return new C49282NlI();
                    case 778:
                        FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                        C72203Tm c72203Tm = new C72203Tm();
                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0A3;
                        C32471a2 c32471a2 = new C32471a2(fbUserSessionImpl.A02, fbUserSessionImpl.A01);
                        c72203Tm.A03 = c32471a2;
                        C2OQ c2oq = new C2OQ();
                        c2oq.A02("__scope__", c32471a2.A01);
                        c2oq.A00 = c32471a2;
                        c72203Tm.A02 = new C2OR(c2oq);
                        c72203Tm.A00 = C273518x.A00(131131);
                        c72203Tm.A01 = new O0N(c72203Tm);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c72203Tm;
                    case 779:
                        return new FbTrashManager();
                    case 780:
                        return new ND3();
                    case 781:
                        return new C47962MrD();
                    case 782:
                        FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                        ?? mzr = new MZR();
                        mzr.A00 = fbUserSessionA0A4;
                        mzr.A02 = (C2Vc) C1C7.A05(fbUserSessionA0A4, 66676);
                        mzr.A01 = C273318u.A00(65674);
                        n2m = mzr;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 783:
                        return new C46386LzE();
                    case 784:
                        return new C47883Mpt();
                    case 785:
                        Map map3 = NOk.A0M;
                        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                        nOk = new NOk();
                        nOk.A06 = c1AeA0D;
                        nOk.A0I = AnonymousClass001.A0w();
                        nOk.A08 = AbstractC165607oQ.A0O();
                        nOk.A0A = C273518x.A00(66262);
                        InterfaceC76673fl interfaceC76673fl2 = c1AeA0D.A00.A00;
                        nOk.A09 = C273318u.A03(interfaceC76673fl2, 67074);
                        nOk.A07 = C27791Ba.A00((Context) ECF.A0W(interfaceC76673fl2, 66026).get(), 65622);
                        nOk.A0E = C273518x.A00(131856);
                        nOk.A0B = C273318u.A03(interfaceC76673fl2, 131852);
                        nOk.A0C = C273518x.A00(132316);
                        nOk.A0D = C273518x.A00(65678);
                        Set<AbstractC46967MYm> setA0C = AbstractC272018e.A0C(interfaceC76673fl2, 372);
                        C24750yX.A0C(setA0C);
                        for (AbstractC46967MYm abstractC46967MYm : setA0C) {
                            nOk.A0I.put(abstractC46967MYm.A01, abstractC46967MYm);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return nOk;
                    case 786:
                        Context contextA0C = AbstractC165647oU.A0C(obj);
                        nOk = new C49316Nlv();
                        nOk.A00 = contextA0C;
                        nOk.A01 = AnonymousClass001.A0w();
                        for (AbstractC46914MWc abstractC46914MWc : C273318u.A08(contextA0C, 341)) {
                            nOk.A01.put(abstractC46914MWc.A00, abstractC46914MWc);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return nOk;
                    case 787:
                        return new C47654Mlz();
                    case 788:
                        FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                        ?? msj = new MSJ();
                        msj.A00 = C18N.A0D();
                        msj.A01 = fbUserSessionA0A5;
                        msj.A02 = (GQ9) AbstractC272018e.A05(100765);
                        n2m = msj;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 789:
                        return new C136166Zx();
                    case 790:
                        return new C136196a0();
                    case 791:
                        C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                        C37161Hjf c37161Hjf = (C37161Hjf) C272118f.A01(114855);
                        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
                        InterfaceC76673fl interfaceC76673fl3 = c1AeA0D2.A00.A00;
                        Context contextA07 = AbstractC165607oQ.A07(interfaceC76673fl3);
                        C273418w c273418wA00 = C27791Ba.A00(AbstractC165607oQ.A07(interfaceC76673fl3), 49309);
                        FbSharedPreferences fbSharedPreferencesA0W2 = C18P.A0W();
                        C136166Zx c136166Zx = (C136166Zx) C272118f.A01(131861);
                        C18Q.A0W(c37161Hjf, interfaceC17960lNA0P, contextA07);
                        AbstractC93754aD.A1M(fbSharedPreferencesA0W2, c136166Zx);
                        ?? mvo = new MVO();
                        mvo.A06 = c37161Hjf;
                        mvo.A02 = interfaceC17960lNA0P;
                        mvo.A00 = contextA07;
                        Object objA0D = C273418w.A0D(c273418wA00);
                        C24750yX.A0C(objA0D);
                        mvo.A05 = (C125865w9) objA0D;
                        mvo.A04 = fbSharedPreferencesA0W2;
                        mvo.A03 = c136166Zx;
                        Resources resources = contextA07.getResources();
                        C24750yX.A0C(resources);
                        mvo.A01 = resources;
                        n2m = mvo;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 792:
                        return new C136176Zy(AbstractC93764aE.A0D(c45u));
                    case 793:
                        return new C136186Zz();
                    case 794:
                        ?? nfk = new NFK();
                        nfk.A00 = AbstractC93734aB.A0W();
                        nfk.A01 = AbstractC93734aB.A0d();
                        nfk.A02 = C18N.A0L();
                        nfk.A03 = (SecureRandom) AbstractC272018e.A05(131250);
                        n2m = nfk;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 795:
                        return new C136146Zv(AbstractC93764aE.A0D(c45u));
                    case 796:
                        return new C178128Zc();
                    case 797:
                        return new C178138Zd();
                    case 798:
                        return new C178168Zg();
                    case 799:
                        FbUserSession fbUserSession4 = (FbUserSession) obj;
                        C24750yX.A0G(fbUserSession4, 1);
                        ?? c123945sU = new C123945sU();
                        c123945sU.A00 = fbUserSession4;
                        c123945sU.A04 = AbstractC29061Hl.A02(fbUserSession4, 16585);
                        c123945sU.A02 = C273318u.A00(131873);
                        c123945sU.A01 = C273318u.A00(16415);
                        c123945sU.A05 = C273518x.A00(16431);
                        c123945sU.A06 = C273318u.A00(66224);
                        c123945sU.A03 = AbstractC29061Hl.A02(fbUserSession4, 131258);
                        c123945sU.A08 = AbstractC36435HSq.A1K(true);
                        n2m = c123945sU;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 800:
                        return new C48394N2l();
                    case 801:
                        return new C123955sV();
                    case 802:
                        return new C49808Nzl();
                    case 803:
                        return new C49286NlM();
                    case 804:
                        return new N10();
                    case 805:
                        return new C49456Noc();
                    case 806:
                        return new C117385fT();
                    case 807:
                        return new C49163Nhn();
                    case 808:
                        return new N2B();
                    case 809:
                        return new NLJ();
                    case 810:
                        L70 l705 = new L70(17);
                        ?? c49438NoH = new C49438NoH();
                        c49438NoH.A00 = l705;
                        n2m = c49438NoH;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 811:
                        return new NativeFBAuthedWithClientTokenTigonServiceHolder();
                    case 812:
                        return new C45248Lae();
                    case 813:
                        return new C48140MuS();
                    case 814:
                        C92724Vx c92724Vx = (C92724Vx) AbstractC272018e.A06(99048);
                        ?? c46343Lx4 = new C46343Lx4();
                        c46343Lx4.A00 = c92724Vx;
                        c46343Lx4.A01 = GetEmailContactInfoResult.class;
                        n2m = c46343Lx4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 815:
                        C92724Vx c92724Vx2 = (C92724Vx) AbstractC272018e.A06(99048);
                        ?? lx5 = new Lx5();
                        lx5.A00 = c92724Vx2;
                        lx5.A01 = GetPhoneNumberContactInfoResult.class;
                        n2m = lx5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 816:
                        C92724Vx c92724Vx3 = (C92724Vx) AbstractC272018e.A06(99048);
                        ?? lxA = new LxA();
                        lxA.A00 = c92724Vx3;
                        lxA.A01 = ValidatePaymentCardBinResult.class;
                        n2m = lxA;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 817:
                        C92724Vx c92724Vx4 = (C92724Vx) AbstractC272018e.A06(99048);
                        LxB lxB2 = new LxB();
                        ((AbstractC864840v) lxB2).A00 = c92724Vx4;
                        ((AbstractC864840v) lxB2).A01 = InvoiceConfigResult.class;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A06(66264);
                        MPD mpd = (MPD) AbstractC272018e.A06(132145);
                        lxB2.A00 = viewerContext;
                        lxB2.A01 = mpd;
                        lxB = lxB2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return lxB;
                    case 818:
                        return new C47816Moj();
                    case 819:
                        return new C48309Mz2();
                    case 820:
                        return new LZh();
                    case 821:
                        FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                        C36651i7 c36651i7 = (C36651i7) C272118f.A01(65991);
                        M1Y m1y = AbstractC47505MjE.A00;
                        C24750yX.A0D(m1y);
                        ImmutableList immutableListA0y = AbstractC93734aB.A0y(AbstractC272018e.A05(131892));
                        int i4 = m1y.A00;
                        C1S3 c1s3A00 = AbstractC36791iN.A00(i4);
                        C24750yX.A0C(c1s3A00);
                        if (c1s3A00.A02) {
                            C32441Zx.A00.A00(fbUserSessionA0A6, C32411Zu.A00((C32411Zu) C273418w.A0D(c36651i7.A03)), ((C32461a0) C272118f.A01(67164)).A00, C18M.A00(724), AbstractC36791iN.A02(i4));
                        }
                        FbUserSessionImpl fbUserSessionImpl2 = (FbUserSessionImpl) fbUserSessionA0A6;
                        C32471a2 c32471a22 = new C32471a2(fbUserSessionImpl2.A02, fbUserSessionImpl2.A01);
                        int i5 = m1y.A00;
                        String strA02 = AbstractC36791iN.A02(i5);
                        if (strA02 == null) {
                            throw AnonymousClass001.A0P(C18M.A00(699));
                        }
                        C1S3 c1s3A002 = AbstractC36791iN.A00(i5);
                        if (c1s3A002 != null && c1s3A002.A02 && c1s3A002.A00) {
                            C273418w.A0G(c36651i7.A02);
                            String str = C47D.A02(c32471a22, c1s3A002).A01;
                            if (str != null) {
                                c36651i7.A04.getValue();
                                String strA0n = AbstractC10760Rg.A0n("ssus.", str, strA02, '.');
                                if (strA0n != null) {
                                    strA02 = strA0n;
                                }
                            }
                        }
                        C4F0 c37521jf = new C37521jf(c36651i7.A00, (InterfaceC75613dL) C273418w.A0D(c36651i7.A01), null, immutableListA0y, strA02);
                        int i6 = m1y.A00;
                        C1S3 c1s3A003 = AbstractC36791iN.A00(i6);
                        C24750yX.A0C(c1s3A003);
                        if (c1s3A003.A02) {
                            C0M4 c0m4 = c36651i7.A02.A00;
                            C4F0 c37551ji = new C37551ji(c37521jf, new C22687Apn(26, c32471a22, c36651i7, m1y, ((C37381jQ) c0m4.get()).A08(c32471a22, strA02, i6)), new C22534AnD(25, m1y, null, immutableListA0y, c36651i7, null));
                            c37521jf = c37551ji;
                            WeakHashMap weakHashMap = ((C37381jQ) c0m4.get()).A02;
                            synchronized (weakHashMap) {
                                weakHashMap.put(c37551ji, strA02);
                            }
                        }
                        return new CEv(c37521jf);
                    case 822:
                        FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                        ?? cwx = new CWX();
                        cwx.A00 = fbUserSessionA0A7;
                        cwx.A01 = (CEv) C1C7.A05(fbUserSessionA0A7, 131893);
                        n2m = cwx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 823:
                        return C1C7.A05(AbstractC165617oR.A0i(obj), 131894);
                    case 824:
                        FbUserSession fbUserSession5 = (FbUserSession) obj;
                        C36651i7 c36651i72 = (C36651i7) C272118f.A01(65991);
                        ImmutableList immutableListM411of = ImmutableList.m411of(C272118f.A01(32942));
                        AbstractC272018e.A05(98314);
                        ?? c91824Qk = new C91824Qk(c36651i72.A02(fbUserSession5, new C36771iL(null, null, "threads_db2", false), immutableListM411of, 1804463098));
                        c91824Qk.A01 = (C4G7) C272118f.A01(32950);
                        c91824Qk.A00 = fbUserSession5;
                        n2m = c91824Qk;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 825:
                        FBCask fBCaskA0q2 = AbstractC44812L6r.A0q();
                        C1HD c1hd = (C1HD) AbstractC272018e.A05(131135);
                        C18P.A1I(fBCaskA0q2, c1hd);
                        ?? c46437M1a = new C46437M1a(fBCaskA0q2, c1hd);
                        c46437M1a.A02 = fBCaskA0q2;
                        c46437M1a.A01 = C273518x.A00(67163);
                        c46437M1a.A00 = C273518x.A00(131134);
                        n2m = c46437M1a;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 826:
                        return new C49164Nho();
                    case 827:
                        return new C49165Nhp();
                    case 828:
                        return new C47213MeM();
                    case 829:
                        ?? c48982NeT = new C48982NeT();
                        c48982NeT.A01 = AbstractC93744aC.A0G();
                        c48982NeT.A00 = ECH.A03();
                        c48982NeT.A02 = c45u.BBz();
                        n2m = c48982NeT;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 830:
                    case 840:
                        return C18N.A0g();
                    case 831:
                        C47P c47pA0r = AbstractC44812L6r.A0r();
                        return new C82973t2(c47pA0r, c47pA0r._serializationConfig);
                    case 832:
                        C47P c47pA0r2 = AbstractC44812L6r.A0r();
                        return new C83013t6(c47pA0r2._deserializationConfig, null, c47pA0r2);
                    case 833:
                        ?? n2g = new N2G();
                        n2g.A00 = AbstractC93744aC.A0H();
                        n2g.A01 = C18N.A11();
                        n2g.A02 = AnonymousClass001.A0w();
                        n2g.A03 = new ConcurrentLinkedQueue();
                        n2m = n2g;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 834:
                        return new N0N();
                    case 835:
                        return new C157297Zl();
                    case 836:
                        return new NjJ();
                    case 837:
                        return new Mp1();
                    case 838:
                        return C272118f.A01(131909);
                    case 839:
                        return AbstractC44812L6r.A0N().A01;
                    case 841:
                        ?? lIj = new LIj((Context) AbstractC272018e.A06(66026));
                        lIj.A01 = AbstractC36439HSu.A0Q();
                        lIj.A02 = c45u.BBz();
                        L70 l706 = new L70(24);
                        C49Y c49y = (C49Y) AbstractC93734aB.A12((Context) AbstractC272018e.A06(66026));
                        lIj.A03 = l706;
                        lIj.A00 = AbstractC93734aB.A0N(new C1Dq((C4DX) c49y), new LAW(lIj, 20), C18M.A00(82));
                        C48772Nah.A00(lIj, 19);
                        lIj.setTitle(2132030920);
                        LIj.A00(lIj);
                        c49439NoI = lIj;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c49439NoI;
                    case 842:
                        return new C49455Nob();
                    case 843:
                        ?? c46440M1d = new C46440M1d();
                        c46440M1d.A00 = FbInjector.A00();
                        c46440M1d.A05 = (NGN) AbstractC272018e.A06(131918);
                        c46440M1d.A04 = (C46438M1b) AbstractC272018e.A06(131916);
                        c46440M1d.A02 = AbstractC36440HSv.A0J();
                        c46440M1d.A03 = c45u.BBz();
                        c46440M1d.A01 = AnonymousClass001.A09();
                        n2m = c46440M1d;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 844:
                        ?? c46438M1b = new C46438M1b();
                        c46438M1b.A03 = (OSC) AbstractC272018e.A06(196676);
                        c46438M1b.A04 = (NGN) AbstractC272018e.A06(131918);
                        c46438M1b.A00 = (InterfaceC90234Iy) AbstractC272018e.A06(65552);
                        c46438M1b.A01 = C271818c.A00(131142);
                        c46438M1b.A02 = c45u.BBz();
                        n2m = c46438M1b;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 845:
                        return new C46439M1c();
                    case 846:
                        return new NGN();
                    case 847:
                        return ((C5Ow) AbstractC272018e.A06(131920)).A00(50089195);
                    case 848:
                        return new C5Ow();
                    case 849:
                        ?? c49188Niv = new C49188Niv();
                        c49188Niv.A04 = AbstractC93744aC.A0H();
                        c49188Niv.A00 = FbInjector.A00();
                        c49188Niv.A02 = CallerContext.A0B(C49188Niv.__redex_internal_original_name);
                        c49188Niv.A03 = ECK.A0P();
                        c49188Niv.A05 = AbstractC44814L6t.A0G();
                        c49188Niv.A01 = (FbUserSession) obj;
                        n2m = c49188Niv;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 850:
                        C46828MRt c46828MRt = new C46828MRt();
                        c46828MRt.A00 = (C49188Niv) C1C7.A04((AnonymousClass473) obj, 131921);
                        C49Y c49y2 = (C49Y) AbstractC44811L6q.A0S(65619);
                        c46828MRt.A02 = c49y2;
                        AbstractC93734aB.A0N(new C1Dq((C4DX) c49y2), new LAW(c46828MRt, 0), C18M.A00(1130)).Cm1();
                        return c46828MRt;
                    case 851:
                        return new C47969MrK();
                    case 852:
                        return new C47348Mgc();
                    case 853:
                        return new C48629NDd();
                    case 854:
                        FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                        ?? c46973MYs = new C46973MYs();
                        c46973MYs.A00 = fbUserSessionA0A8;
                        c46973MYs.A02 = AnonymousClass001.A0w();
                        c46973MYs.A01 = AnonymousClass001.A0w();
                        c46973MYs.A03 = AnonymousClass001.A0w();
                        n2m = c46973MYs;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 855:
                        return new MantleVoltronManager();
                    case 856:
                        return new NOo();
                    case 857:
                        return new C49829O0h();
                    case 858:
                        FbUserSession fbUserSession6 = (FbUserSession) obj;
                        synchronized (C47295Mfi.class) {
                            C24750yX.A0G(fbUserSession6, 0);
                            if (Manager.getHost(8) == null) {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                String strBGD = mobileConfigUnsafeContext.BGD(36883267879241131L);
                                C24750yX.A0C(strBGD);
                                int iA03 = C18N.A03(mobileConfigUnsafeContext, 36601792902600632L);
                                if (strBGD.length() <= 0 || iA03 <= 0) {
                                    C18960nH.A0N("MLDWDIModule", "Got invalid feature group id %s and version %d for FAM", strBGD, Integer.valueOf(iA03));
                                } else {
                                    C118255hM c118255hM = (C118255hM) AbstractC272018e.A05(131938);
                                    ScheduledExecutorService scheduledExecutorServiceA10 = AbstractC44810L6p.A10(16431);
                                    FBCask fBCaskA0q3 = AbstractC44812L6r.A0q();
                                    NativeTigonServiceHolder nativeTigonServiceHolder = (NativeTigonServiceHolder) C272118f.A01(49160);
                                    ViewerContext viewerContextA02 = C1CL.A02(fbUserSession6);
                                    Manager.nativeAddLogSink("mldw_falco_log_sink", EnumC118635iH.VERBOSE.value, c118255hM);
                                    Manager.registerHost(8, scheduledExecutorServiceA10, AbstractC10760Rg.A0Z(fBCaskA0q3.A03(fbUserSession6, null, 1553278242).getAbsolutePath(), "/fam_mldw_store.db"), AbstractC44812L6r.A0h(viewerContextA02, nativeTigonServiceHolder), null).registerFeatures(mobileConfigUnsafeContext.BGD(36883267879241131L), C18N.A03(mobileConfigUnsafeContext, 36601792902600632L));
                                }
                            }
                            host = Manager.getHost(8);
                        }
                        return host;
                    case 859:
                        FbUserSession fbUserSession7 = (FbUserSession) obj;
                        synchronized (C47295Mfi.class) {
                            C24750yX.A0G(fbUserSession7, 0);
                            if (Manager.getHost(6) == null) {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                                String strBGD2 = mobileConfigUnsafeContext2.BGD(36875743102632550L);
                                C24750yX.A0C(strBGD2);
                                int iA032 = C18N.A03(mobileConfigUnsafeContext2, 36594268125595756L);
                                if (strBGD2.length() <= 0 || iA032 <= 0) {
                                    C18960nH.A0N("MLDWDIModule", "Got invalid feature group id %s and version %d for D4G", strBGD2, Integer.valueOf(iA032));
                                } else {
                                    C118255hM c118255hM2 = (C118255hM) AbstractC272018e.A05(131938);
                                    ScheduledExecutorService scheduledExecutorServiceA102 = AbstractC44810L6p.A10(16431);
                                    FBCask fBCaskA0q4 = AbstractC44812L6r.A0q();
                                    NativeTigonServiceHolder nativeTigonServiceHolder2 = (NativeTigonServiceHolder) C272118f.A01(49160);
                                    ViewerContext viewerContextA022 = C1CL.A02(fbUserSession7);
                                    Manager.nativeAddLogSink("mldw_falco_log_sink", EnumC118635iH.VERBOSE.value, c118255hM2);
                                    Manager.registerHost(6, scheduledExecutorServiceA102, AbstractC10760Rg.A0Z(fBCaskA0q4.A03(fbUserSession7, null, 1351418644).getAbsolutePath(), "/mldw_d4g_store.db"), AbstractC44812L6r.A0h(viewerContextA022, nativeTigonServiceHolder2), null).registerFeatures(strBGD2, iA032);
                                }
                            }
                            host2 = Manager.getHost(6);
                        }
                        return host2;
                    case 860:
                        return new C47294Mfh();
                    case 861:
                        ?? c48042Msc = new C48042Msc();
                        c48042Msc.A00 = AbstractC93734aB.A0b();
                        c48042Msc.A02 = AnonymousClass001.A0S();
                        c48042Msc.A01 = AbstractC93744aC.A0R(C18O.A0O());
                        C48042Msc.A00(c48042Msc);
                        AbstractC44812L6r.A0e(c48042Msc.A00).A5Y(new C49629Nrp(c48042Msc));
                        lxB = c48042Msc;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return lxB;
                    case 862:
                        FbUserSession fbUserSession8 = (FbUserSession) obj;
                        synchronized (C47293Mfg.class) {
                            C24750yX.A0G(fbUserSession8, 0);
                            if (Manager.getHost(10) == null) {
                                C118255hM c118255hM3 = (C118255hM) AbstractC272018e.A05(131938);
                                ScheduledExecutorService scheduledExecutorServiceA103 = AbstractC44810L6p.A10(16431);
                                FBCask fBCaskA0q5 = AbstractC44812L6r.A0q();
                                NativeTigonServiceHolder nativeTigonServiceHolder3 = (NativeTigonServiceHolder) C272118f.A01(49160);
                                ViewerContext viewerContextA023 = C1CL.A02(fbUserSession8);
                                Manager.nativeAddLogSink("mldw_falco_log_sink", EnumC118635iH.VERBOSE.value, c118255hM3);
                                Manager.registerHost(10, scheduledExecutorServiceA103, AbstractC10760Rg.A0Z(fBCaskA0q5.A03(fbUserSession8, null, 866422773).getCanonicalPath(), "/falco.db"), AbstractC44812L6r.A0h(viewerContextA023, nativeTigonServiceHolder3), null);
                            }
                            host3 = Manager.getHost(10);
                        }
                        return host3;
                    case 863:
                        AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                        ?? c3l2 = new C3L2();
                        c3l2.A02 = AbstractC29061Hl.A02(anonymousClass473A0V, 131934);
                        c3l2.A00 = AbstractC29061Hl.A02(anonymousClass473A0V, 131933);
                        C47297Mfk c47297Mfk = DefaultHasher.Companion;
                        c3l2.A01 = C273518x.A00(66211);
                        n2m = c3l2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 864:
                        FbUserSession fbUserSession9 = (FbUserSession) obj;
                        synchronized (C47296Mfj.class) {
                            C24750yX.A0G(fbUserSession9, 0);
                            if (Manager.getHost(9) == null) {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) C1CO.A08();
                                String strBGD3 = mobileConfigUnsafeContext3.BGD(36879840496387048L);
                                C24750yX.A0C(strBGD3);
                                int iA033 = C18N.A03(mobileConfigUnsafeContext3, 36598365519745559L);
                                if (strBGD3.length() <= 0 || iA033 <= 0) {
                                    C18960nH.A0E("MLDWDIModule", AbstractC10760Rg.A0J(iA033, "Got invalid feature group id ", strBGD3, " and version ", " for Messenger_Wellbeing"));
                                } else {
                                    C118255hM c118255hM4 = (C118255hM) AbstractC272018e.A05(131938);
                                    ScheduledExecutorService scheduledExecutorServiceA104 = AbstractC44810L6p.A10(16431);
                                    FBCask fBCaskA0q6 = AbstractC44812L6r.A0q();
                                    NativeTigonServiceHolder nativeTigonServiceHolder4 = (NativeTigonServiceHolder) C272118f.A01(49160);
                                    ViewerContext viewerContext2 = (ViewerContext) AbstractC93754aD.A0l(66264);
                                    Manager.nativeAddLogSink("mldw_falco_log_sink", EnumC118635iH.VERBOSE.value, c118255hM4);
                                    C24750yX.A0F(Manager.registerHost(9, scheduledExecutorServiceA104, AbstractC10760Rg.A0Z(fBCaskA0q6.A03(fbUserSession9, null, 866422773).getAbsolutePath(), AbstractC93724aA.A00(553)), AbstractC44812L6r.A0h(viewerContext2, nativeTigonServiceHolder4), null).registerFeatures(strBGD3, iA033));
                                }
                            }
                            host4 = Manager.getHost(9);
                        }
                        return host4;
                    case 865:
                        FbUserSession fbUserSession10 = (FbUserSession) obj;
                        synchronized (C47296Mfj.class) {
                            C24750yX.A0G(fbUserSession10, 0);
                            if (Manager.getHost(0) == null) {
                                MobileConfigUnsafeContext mobileConfigUnsafeContext4 = (MobileConfigUnsafeContext) C1CO.A08();
                                String strBGD4 = mobileConfigUnsafeContext4.BGD(36879840496714729L);
                                C24750yX.A0C(strBGD4);
                                int iA034 = C18N.A03(mobileConfigUnsafeContext4, 36598365520138776L);
                                if (strBGD4.length() <= 0 || iA034 <= 0) {
                                    C18960nH.A0E("MLDWDIModule", AbstractC10760Rg.A0J(iA034, "Got invalid feature group id ", strBGD4, " and version ", " for MLDW_TEST"));
                                } else {
                                    C118255hM c118255hM5 = (C118255hM) AbstractC272018e.A05(131938);
                                    ScheduledExecutorService scheduledExecutorServiceA105 = AbstractC44810L6p.A10(16431);
                                    FBCask fBCaskA0q7 = AbstractC44812L6r.A0q();
                                    NativeTigonServiceHolder nativeTigonServiceHolder5 = (NativeTigonServiceHolder) C272118f.A01(49160);
                                    ViewerContext viewerContext3 = (ViewerContext) AbstractC93754aD.A0l(66264);
                                    Manager.nativeAddLogSink("mldw_falco_log_sink", EnumC118635iH.VERBOSE.value, c118255hM5);
                                    C24750yX.A0F(Manager.registerHost(0, scheduledExecutorServiceA105, AbstractC10760Rg.A0Z(fBCaskA0q7.A03(fbUserSession10, null, 866422773).getAbsolutePath(), AbstractC93724aA.A00(552)), AbstractC44812L6r.A0h(viewerContext3, nativeTigonServiceHolder5), null).registerFeatures(strBGD4, iA034));
                                }
                            }
                            host5 = Manager.getHost(0);
                        }
                        return host5;
                    case 866:
                        return new LogSink() { // from class: X.5hM
                            public final C273418w A00 = AbstractC93734aB.A0X();

                            @Override // com.facebook.papaya.log.LogSink
                            public void event(long j, long j2, long j3, int i7, Map map4, String str2) {
                            }

                            @Override // com.facebook.papaya.log.LogSink
                            public void log(long j, long j2, long j3, int i7, String str2, int i8, String str3) {
                                C24750yX.A0G(str2, 4);
                                C24750yX.A0G(str3, 6);
                                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A00.A00.get()), C1OD.A02, "mldw_client_debug");
                                if (c62112rgA00.isSampled()) {
                                    c62112rgA00.A6X("counter", Long.valueOf(j));
                                    c62112rgA00.A6X("timestamp", Long.valueOf(j2));
                                    c62112rgA00.A6X("thread_id", Long.valueOf(j3));
                                    c62112rgA00.A6X("level", C18N.A0l(i7));
                                    c62112rgA00.A7f("file_name", str2);
                                    c62112rgA00.A6X("file_line", C18N.A0l(i8));
                                    c62112rgA00.A7f("message", str3);
                                    c62112rgA00.Beo();
                                }
                            }
                        };
                    case 867:
                        return new VideoScoreProxyImpl();
                    case 868:
                        return new C66172z7();
                    case 869:
                        return new C47833Mp3();
                    case 870:
                        return new C47345MgZ();
                    case 871:
                        return new C47344MgY();
                    case 872:
                        return new NyZ();
                    case 873:
                        FbUserSession fbUserSessionA0A9 = AbstractC93764aE.A0A(obj);
                        ?? c26125CSw = new C26125CSw();
                        c26125CSw.A00 = fbUserSessionA0A9;
                        c26125CSw.A01 = AnonymousClass016.A00(C0RG.A00, new C22464Am4(c26125CSw, 38));
                        c49439NoI = c26125CSw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c49439NoI;
                    case 874:
                        return new C47347Mgb();
                    case 875:
                        return new C47346Mga();
                    case 876:
                        return new Nya();
                    case 877:
                        FbUserSession fbUserSessionA0A10 = AbstractC93764aE.A0A(obj);
                        ?? pushOnDemandControllerManager = new PushOnDemandControllerManager();
                        pushOnDemandControllerManager.A00 = fbUserSessionA0A10;
                        pushOnDemandControllerManager.A02 = AbstractC165607oQ.A0O();
                        pushOnDemandControllerManager.A04 = AnonymousClass001.A0w();
                        pushOnDemandControllerManager.A01 = C273518x.A00(131941);
                        pushOnDemandControllerManager.A03 = C273518x.A00(131947);
                        n2m = pushOnDemandControllerManager;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 878:
                        FbUserSession fbUserSessionA0A11 = AbstractC93764aE.A0A(obj);
                        ?? onDemandControllerManager = new OnDemandControllerManager();
                        onDemandControllerManager.A00 = fbUserSessionA0A11;
                        onDemandControllerManager.A02 = AbstractC165607oQ.A0O();
                        onDemandControllerManager.A04 = AnonymousClass001.A0w();
                        onDemandControllerManager.A01 = C273518x.A00(131941);
                        onDemandControllerManager.A03 = C273518x.A00(131942);
                        n2m = onDemandControllerManager;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 879:
                        return new D10();
                    case 880:
                        return new N2Q();
                    case 881:
                        return new C48270MyN();
                    case 882:
                        FbUserSession fbUserSessionA0A12 = AbstractC93764aE.A0A(obj);
                        C48208Mvx c48208Mvx = new C48208Mvx();
                        c48208Mvx.A02 = new C48245Mxq();
                        c48208Mvx.A06 = AbstractC29061Hl.A02(fbUserSessionA0A12, 131957);
                        c48208Mvx.A04 = AbstractC29061Hl.A02(fbUserSessionA0A12, 131955);
                        c48208Mvx.A08 = C273518x.A00(131128);
                        c48208Mvx.A07 = AbstractC93734aB.A0b();
                        C273418w c273418wA0d = AbstractC93734aB.A0d();
                        c48208Mvx.A03 = c273418wA0d;
                        long jA00 = C273418w.A00(c273418wA0d);
                        c48208Mvx.A00 = jA00;
                        c48208Mvx.A0B = new AtomicLong(jA00);
                        c48208Mvx.A0C = new AtomicLong(jA00);
                        c48208Mvx.A0A = AnonymousClass001.A0t();
                        AbstractC44810L6p.A1K(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317930225894L);
                        boolean zA1X2 = C18N.A1X(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317927407827L);
                        c48208Mvx.A0E = zA1X2;
                        c48208Mvx.A0F = C18N.A1X(C1CO.A08(), 36320317924458685L);
                        AbstractC44810L6p.A1K(C1CO.A08(), 36320317924655294L);
                        c48208Mvx.A01 = zA1X2 ? (N12) C1C7.A05(fbUserSessionA0A12, 131956) : null;
                        c48208Mvx.A0G = C18N.A1X(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317925048513L);
                        AbstractC44810L6p.A1K(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317924393148L);
                        AbstractC44810L6p.A1K(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317924196538L);
                        c48208Mvx.A0D = C18N.A1X(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317924262075L);
                        AbstractC44810L6p.A1K(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317926359241L);
                        c48208Mvx.A05 = C273518x.A00(66309);
                        c48208Mvx.A09 = AbstractC10760Rg.A0Z("DARTS_FEED_HEAD_LOAD_", ((FbUserSessionImpl) fbUserSessionA0A12).A02);
                        AbstractC44810L6p.A1K(AbstractC93744aC.A0L(c48208Mvx.A07), 36320317930946792L);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c48208Mvx;
                    case 883:
                        FbUserSession fbUserSession11 = (FbUserSession) obj;
                        C5I4 c5i4 = NFW.A0E;
                        C24750yX.A0G(fbUserSession11, 1);
                        ?? nfw = new NFW();
                        nfw.A00 = fbUserSession11;
                        nfw.A05 = AbstractC46055Lp4.A00(nfw, 28);
                        nfw.A09 = AbstractC46055Lp4.A00(nfw, 32);
                        nfw.A0A = AbstractC46055Lp4.A00(nfw, 33);
                        nfw.A06 = AbstractC46055Lp4.A00(nfw, 29);
                        nfw.A08 = AnonymousClass016.A00(C0RG.A0C, new C55321RfK(nfw, 31));
                        nfw.A01 = AbstractC46055Lp4.A00(nfw, 24);
                        nfw.A04 = AbstractC46055Lp4.A00(nfw, 27);
                        nfw.A0B = AbstractC46055Lp4.A00(nfw, 34);
                        nfw.A0D = AbstractC46055Lp4.A00(nfw, 36);
                        nfw.A0C = AbstractC46055Lp4.A00(nfw, 35);
                        nfw.A03 = AbstractC46055Lp4.A00(nfw, 26);
                        nfw.A02 = AbstractC46055Lp4.A00(nfw, 25);
                        nfw.A07 = AbstractC46055Lp4.A00(nfw, 30);
                        n2m = nfw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 884:
                        FbUserSession fbUserSessionA0A13 = AbstractC93764aE.A0A(obj);
                        ?? n12 = new N12();
                        n12.A00 = fbUserSessionA0A13;
                        C273418w c273418wA0b = AbstractC93734aB.A0b();
                        n12.A05 = c273418wA0b;
                        n12.A0A = C18N.A1X(AbstractC93744aC.A0L(c273418wA0b), 36320317925048513L);
                        n12.A06 = C273518x.A00(131128);
                        n12.A03 = AbstractC93734aB.A0d();
                        n12.A04 = AbstractC29061Hl.A02(fbUserSessionA0A13, 131955);
                        n12.A02 = C273518x.A00(131131);
                        n12.A01 = C273518x.A00(65725);
                        n12.A07 = C273518x.A00(16429);
                        n12.A08 = C18N.A10();
                        n12.A09 = new AtomicBoolean();
                        boolean zA1X3 = C18N.A1X(AbstractC93744aC.A0L(n12.A05), 36320317927407827L);
                        niR = n12;
                        if (zA1X3) {
                            long jA0B = C18N.A0B(AbstractC93744aC.A0L(n12.A05), 36601792904632251L);
                            niR = n12;
                            if (jA0B > 0) {
                                AbstractC93754aD.A0z(n12.A07).scheduleWithFixedDelay(new RunnableC49992O7m(n12), C18N.A0B(AbstractC93744aC.A0L(n12.A05), 36601792905353151L), C18N.A0B(AbstractC93744aC.A0L(n12.A05), 36601792904632251L), TimeUnit.SECONDS);
                                niR = n12;
                            }
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return niR;
                    case 885:
                        FbUserSession fbUserSessionA0A14 = AbstractC93764aE.A0A(obj);
                        MW7 mw7 = new MW7();
                        mw7.A01 = fbUserSessionA0A14;
                        mw7.A03 = AbstractC165607oQ.A0L();
                        mw7.A04 = AbstractC93734aB.A0d();
                        mw7.A0D = C18N.A1X(C1CO.A08(), 36320317925048513L);
                        boolean zA1X4 = C18N.A1X(C1CO.A08(), 36320317924458685L);
                        mw7.A0C = zA1X4;
                        boolean zA1X5 = C18N.A1X(C1CO.A08(), 36320317924655294L);
                        mw7.A00 = C18N.A0B(C1CO.A08(), 36601792902600632L);
                        AbstractC44810L6p.A1K(C1CO.A08(), 36320317927735508L);
                        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36601792904894398L);
                        mw7.A0B = new AtomicLong(0L);
                        mw7.A09 = new ConcurrentLinkedQueue();
                        mw7.A08 = AnonymousClass001.A0x();
                        mw7.A07 = C18N.A10();
                        mw7.A0A = new AtomicBoolean();
                        mw7.A06 = AnonymousClass001.A0t();
                        mw7.A05 = AbstractC29061Hl.A02(fbUserSessionA0A14, 131955);
                        mw7.A02 = (zA1X4 || zA1X5) ? AbstractC29061Hl.A02(fbUserSessionA0A14, 131930) : null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return mw7;
                    case 886:
                        return new DartsLoggerAppJob();
                    case 887:
                        return new FileDartsLoggerAppJob();
                    case 888:
                        return new MLDWDartsLoggerAppJob();
                    case 889:
                        return new QIh();
                    case 890:
                        FbUserSession fbUserSessionA0A15 = AbstractC93764aE.A0A(obj);
                        ?? c48163Mv1 = new C48163Mv1();
                        c48163Mv1.A01 = fbUserSessionA0A15;
                        c48163Mv1.A00 = FbInjector.A00();
                        c48163Mv1.A03 = C273518x.A00(68236);
                        c48163Mv1.A04 = (InterfaceC93464Zg) C1C7.A05(fbUserSessionA0A15, 131149);
                        c48163Mv1.A05 = Collections.synchronizedSet(AbstractC165607oQ.A1B());
                        c48163Mv1.A02 = AbstractC22354AkF.A0A();
                        n2m = c48163Mv1;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return n2m;
                    case 891:
                        return new C46247Luo();
                    case 892:
                        return new C48222MwI();
                    case 893:
                        return new C49475Nov();
                    case 894:
                        return new NpA();
                    case 895:
                        return new C49474Nou();
                    case 896:
                        return new C49473Not();
                    case 897:
                        return new C48976NeN();
                    default:
                        return A02(i2, i, c45u, obj);
                }
                C24750yX.A0C(strA00);
                return new C3LT(Collections.unmodifiableList(C3KH.A00(strA00, "", 3, false).A02));
            } catch (IOException unused2) {
                String strA014 = C3KH.A01(C157507a9.A00());
                C24750yX.A0F(strA014);
                return strA014;
            }
        } catch (IOException unused3) {
            return new C3LT(Collections.unmodifiableList(C3KH.A00(C157507a9.A00(), "", A00, false).A02));
        }
    }

    public static void A0C(LIL lil, int i) {
        lil.setTitle(i);
        lil.setSummaryOn(2132030912);
        lil.setSummaryOff(2132030911);
        lil.setDefaultValue(Boolean.valueOf(lil.A00.A03(false)));
    }
}
