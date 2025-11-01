package p000X;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewManager;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.analytics.AnalyticsClientModule;
import com.facebook.analytics.NewAnalyticsSamplingPolicyConfig;
import com.facebook.analytics.counterlogger.CommunicationScheduler;
import com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.auth.credentials.UserTokenCredentials;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.checkpoint.CheckpointMetadata;
import com.facebook.cloudseeder.TransientNetworkTraceLateInit;
import com.facebook.common.activitycleaner.ActivityStackManager;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DexErrorRecoveryInfo;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.perftest.PerfTestConfig;
import com.facebook.common.perftest.base.PerfTestConfigBase;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.common.util.TriState;
import com.facebook.contacts.graphql.Contact;
import com.facebook.crypto.module.LoggedInUserCrypto;
import com.facebook.debug.activitytracer.ActivityTracer;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.distribgw.client.p012di.AppStateSyncerProvider;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.BlueServiceLogic;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.http.internal.tigonengine.TigonHttpClientAdapterImpl;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.location.foreground.ForegroundLocationFrameworkController;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityPause;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityResume;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStart;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.ActivityStop;
import com.facebook.messaging.analytics.ttrc.surface.appstart.events.BeforeActivityCreate;
import com.facebook.messaging.blockingflows.TaskRunningInBlockingFlowContext;
import com.facebook.messaging.library.PandoBlobCache;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.omnistore.storedprocedures.MontageMarkReadStoredProcedureComponent;
import com.facebook.messaging.montage.omnistore.storedprocedures.MontageMoreBucketsStoredProcedureComponent;
import com.facebook.messaging.montage.omnistore.storedprocedures.MontageNewsfeedRefreshStoredProcedureComponent;
import com.facebook.messaging.montage.omnistore.storedprocedures.MontageNonUserRefreshStoredProcedureComponent;
import com.facebook.messaging.montage.omnistore.storedprocedures.MontageReactionStoredProcedureComponent;
import com.facebook.messaging.msys.core.MsysMultiCacheAdapter;
import com.facebook.messaging.nativepagereply.analytics.BusinessInboxMessagingUserFlowLogger;
import com.facebook.messaging.neue.nux.NeueNuxActivity;
import com.facebook.messaging.sync.common.MessagesSyncQueue;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.zombification.MessengerOnlyPhoneReconfirmationActivity;
import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;
import com.facebook.messenger.msys.filemanager.implementations.DeviceEncryptionKeyProviderImpl;
import com.facebook.messenger.msys.filemanager.implementations.FileEncryptionProviderImpl;
import com.facebook.messenger.msys.provider.MessengerMsysMailbox;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.MobileConfigCoreParams;
import com.facebook.mobileconfig.MobileConfigManagerParamsHolder;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.MobileConfigInit;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.mobileconfig.init.applifecycle.p077fb.FbMobileConfigLifecycleRegistrar;
import com.facebook.omnistore.CollectionName;
import com.facebook.omnistore.Delta;
import com.facebook.omnistore.IndexedFields;
import com.facebook.omnistore.Omnistore;
import com.facebook.omnistore.OmnistoreIOException;
import com.facebook.omnistore.OmnistoreMqtt;
import com.facebook.omnistore.module.OmnistoreComponent;
import com.facebook.omnistore.sqlite.AndroidSqliteOmnistoreDatabaseCreator;
import com.facebook.omnistore.sqlite.Database;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.platform.common.annotations.TaskRunningInPlatformContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.profilo.blackbox.manager.BlackBoxAppStateAwareManager;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.BufferLogger;
import com.facebook.profilo.mmapbuf.core.Buffer;
import com.facebook.profilo.module.NotificationControls;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.proxygen.ClientTransportMonitor;
import com.facebook.proxygen.FizzSettings;
import com.facebook.proxygen.HTTPClient;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.PersistentSSLCacheSettings;
import com.facebook.proxygen.QuicSettings;
import com.facebook.proxygen.RootCACallbacks;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.mqtt.service.ClientSubscriptionAutoSubscriber;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import com.facebook.quicklog.dataproviders.IoStatsProvider;
import com.facebook.quicklog.xplat.QPLXplatInitializerImpl;
import com.facebook.resources.impl.WaitingForStringsActivity;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.facebook.secure.intentswitchoff.ActivityIntentSwitchOffDI;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.storage.trash.fbapps.FbTrashManager;
import com.facebook.systrace.Systrace;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.nativeservice.authed.p114fb.NativeFBAuthedTigonServiceHolder;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.voltron.fbdownloader.FbAppJobScheduledPrefetcher;
import com.facebook.voltron.fbdownloader.LanguagePackCleanJob;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.zero.rewritenative.ZeroNativeRequestInterceptor;
import com.facebook.zero.sdk.fb4a.AppStateListener;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.base.Charsets;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.p123io.Files;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.regex.Pattern;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.protocol.HttpContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.2rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC62072rc {
    @NeverInline
    public static C1AX A00() {
        C1AS c1as = C1AS.$redex_init_class;
        return (C1AX) C272118f.A01(16450);
    }

    public static Object A01(int i, int i2, final C45U c45u, Object obj) {
        switch (i) {
            case 285:
                return new C36551hx();
            case 286:
                return new C36571hz((FbUserSession) obj);
            case 287:
                return new C36611i3((FbUserSession) obj);
            case 288:
                return new C36641i6();
            case 289:
                return new AbstractC88994Cz() { // from class: X.1i8
                    {
                        ImmutableList.m412of((Object) new C36671i9(), (Object) new C36751iI());
                    }
                };
            case 290:
                return C272118f.A01(16691);
            case 291:
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                return AbstractC36871iV.A00();
            case 292:
                C77193iB c77193iB = new C77193iB();
                C3iD c3iD = (C3iD) c77193iB.A01.get();
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C3iD.A01(C1BN.A06(interfaceC90234Iy2), c3iD, C0RG.A00);
                ((AbstractC90794Lp) c3iD.A04.get()).A0K(c3iD);
                c77193iB.A00.get();
                return c77193iB;
            case 293:
                return new C36881iW();
            case 294:
                return new C37171j4(c45u);
            case 295:
                return new C36841iS();
            case 296:
                return new C37561jj(((C36651i7) C272118f.A01(65991)).A02((FbUserSession) obj, new C36771iL(null, null, "contact_ranking_db", false), ImmutableList.m411of(C272118f.A01(16673)), 1106136952));
            case 297:
                return new C37761kA((FbUserSession) obj);
            case 298:
                return new C37931kS(c45u);
            case 299:
                return new C37981kX();
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                return new DeviceBasedLoginSessionPersister();
            case 301:
                return new C40151p8();
            case 302:
                return new C40191pC(c45u);
            case 303:
                return new C40201pD(c45u);
            case 304:
                return new C1pJ();
            case 305:
                return new C40321pS(c45u);
            case 306:
                return new C40461pg();
            case 307:
                return new C40691qE();
            case 308:
                return new C40961qg();
            case 309:
                return new C40981qi();
            case 310:
                return new C40991qj((FbUserSession) obj);
            case 311:
                return new C1rN();
            case 312:
                return new C41351rP();
            case 313:
                return new C41361rQ((FbUserSession) obj);
            case 314:
                return new ActivityStackManager();
            case 315:
                return new C41461ri();
            case 316:
                return new C41471rj();
            case 317:
                return new C41481rk();
            case 318:
                return new C41771sF();
            case 319:
                return new C41791sH();
            case 320:
                return new AppStateListener();
            case 321:
                return new C41801sJ();
            case 322:
                return new C41821sL();
            case 323:
                return new C41831sN(c45u);
            case 324:
                return new LightColorScheme();
            case 325:
                return new AbstractC18840mw() { // from class: X.1za
                };
            case 326:
                return new C45761zk();
            case 327:
                return new C461020s();
            case 328:
                return new C461520y();
            case 329:
                return new C21L();
            case 330:
                return new C23L();
            case 331:
            case 383:
            case 385:
            case 389:
            default:
                return A06(obj, c45u, i2, i);
            case 332:
                return new C467823z();
            case 333:
                return new AnonymousClass240();
            case 334:
                return new AnonymousClass241();
            case 335:
                return new C24P();
            case 336:
                return new C24Q();
            case 337:
                return new C24S();
            case 338:
                return new C24T();
            case 339:
                return new C24U();
            case 340:
                return new C24V((FbUserSession) obj);
            case 341:
                return new C4C7() { // from class: X.24b
                    public boolean A00;
                    public final FbSharedPreferences A03;
                    public final InterfaceC12750aj A04;
                    public final InterfaceC12750aj A05;
                    public final InterfaceC12750aj A06;
                    public final InterfaceC12750aj A07;
                    public final InterfaceC12750aj A08;
                    public final InterfaceC12750aj A09;
                    public final InterfaceC12750aj A0A;
                    public final InterfaceC12750aj A0B;
                    public final C4BJ A0C;
                    public final C34331dm A0F;
                    public final InterfaceC12750aj A0G;
                    public final InterfaceC12750aj A0H;
                    public final C0M4 A01 = new C271818c(67219);
                    public final C0M4 A02 = new C271918d(98307);
                    public final C0M4 A0E = new C271818c(66068);
                    public final C0M4 A0D = new C271818c(100545);

                    {
                        C62302s0 c62302s0 = new C62302s0(this, 15);
                        C62302s0 c62302s02 = new C62302s0(this, 16);
                        C62302s0 c62302s03 = new C62302s0(this, 17);
                        C62302s0 c62302s04 = new C62302s0(this, 18);
                        C62302s0 c62302s05 = new C62302s0(this, 19);
                        C62302s0 c62302s06 = new C62302s0(this, 20);
                        C62302s0 c62302s07 = new C62302s0(this, 21);
                        C62302s0 c62302s08 = new C62302s0(this, 22);
                        C62302s0 c62302s09 = new C62302s0(this, 23);
                        C62302s0 c62302s010 = new C62302s0(this, 14);
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                        C4BJ c4bj = (C4BJ) C272118f.A01(66262);
                        C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
                        this.A0H = c62302s0;
                        this.A09 = c62302s04;
                        this.A04 = c62302s02;
                        this.A0B = c62302s03;
                        this.A07 = c62302s05;
                        this.A08 = c62302s06;
                        this.A0G = c62302s07;
                        this.A06 = c62302s08;
                        this.A03 = fbSharedPreferences;
                        this.A0C = c4bj;
                        this.A0F = c34331dm;
                        this.A05 = c62302s09;
                        this.A0A = c62302s010;
                    }

                    @Override // p000X.C4C7
                    public Integer Abn() {
                        return C0RG.A0j;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:60:0x0118, code lost:
                    
                        if (p000X.C18P.A1Y(r8.A0B) != false) goto L61;
                     */
                    @Override // p000X.C4C7
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public Intent Au5(Activity activity, FbUserSession fbUserSession3) {
                        Bundle extras;
                        int i3;
                        String strA00;
                        String str;
                        if (C18P.A1Y(this.A0G)) {
                            return null;
                        }
                        Intent intentA0E = C18N.A0E(activity, NeueNuxActivity.class);
                        if (activity.getIntent() != null) {
                            extras = activity.getIntent().getExtras();
                            if (extras != null && "pick_media_surface".equals(extras.getString("pick_media_dialog_surface", ""))) {
                                this.A00 = true;
                                return null;
                            }
                        } else {
                            extras = null;
                        }
                        if (this.A00 && extras != null && extras.containsKey(AbstractC76793hO.A00(165))) {
                            this.A00 = false;
                            return null;
                        }
                        if (!C18P.A1Q(98344)) {
                            if (C18P.A1Y(this.A09)) {
                                C69843Hr c69843Hr = (C69843Hr) this.A02.get();
                                FbSharedPreferences fbSharedPreferences = this.A03;
                                InterfaceC12750aj interfaceC12750aj = this.A08;
                                C24750yX.A0G(fbUserSession3, 0);
                                C18P.A1I(fbSharedPreferences, interfaceC12750aj);
                                C0M4 c0m4 = c69843Hr.A01.A00;
                                if (fbSharedPreferences.Ac7(((C30721Ph) c0m4.get()).A01(), false)) {
                                    i3 = 301;
                                } else if (fbSharedPreferences.Ac7(((C29051Hk) C273418w.A0D(((C30721Ph) c0m4.get()).A00)).A04(AbstractC28041Cc.A0B, "orca_accounts/short_nux_after_reg_needed"), false)) {
                                    i3 = 557;
                                } else if (fbSharedPreferences.Ac7(C34317GHx.A02, false)) {
                                    i3 = 522;
                                } else {
                                    boolean zA1X = C18N.A1X(C1CO.A08(), 36316873360551632L);
                                    strA00 = AbstractC44809L6o.A00(503);
                                    String strA002 = AbstractC44809L6o.A00(430);
                                    boolean zA1Y = C18P.A1Y(interfaceC12750aj);
                                    if (zA1X) {
                                        if (!zA1Y) {
                                            boolean zA1S = AnonymousClass001.A1S(((C48637NDp) C273418w.A0D(c69843Hr.A02)).A00);
                                            C273418w.A0G(c69843Hr.A00);
                                            if (zA1S) {
                                                str = "ndx_eligibility_fetched";
                                                strA002 = "ndx_flow";
                                            } else {
                                                str = "ndx_no_eligible_steps";
                                            }
                                            N61.A00(strA002, str, "");
                                            strA00 = strA002;
                                        }
                                    } else if (!zA1Y) {
                                        strA00 = strA002;
                                    }
                                }
                            } else if (C18P.A1Y(this.A05)) {
                                i3 = 133;
                            } else if (C18P.A1Y(this.A07)) {
                                i3 = 389;
                            } else {
                                if (C18P.A1Y(this.A04)) {
                                    if (((AnonymousClass223) this.A01.get()).A0G()) {
                                        i3 = 117;
                                    }
                                    return null;
                                }
                                if (!C18P.A1Y(this.A0B)) {
                                    if (C18P.A1Y(this.A0A)) {
                                        i3 = 151;
                                    }
                                    return null;
                                }
                                i3 = 60;
                            }
                            strA00 = AbstractC44809L6o.A00(i3);
                        } else if (C18P.A1Q(69464)) {
                            strA00 = "biim_catalog_flow";
                        } else if (C18P.A1Y(this.A06)) {
                            i3 = 102;
                            strA00 = AbstractC44809L6o.A00(i3);
                        }
                        intentA0E.putExtra("flow_param", strA00);
                        return intentA0E;
                    }

                    @Override // p000X.C4C7
                    public boolean BVg(Context context, final FbUserSession fbUserSession3) {
                        int i3;
                        C02M.A05("NeueNuxActivityHelper.isBlockingFlowPending", -1964354574);
                        try {
                            boolean zBooleanValue = false;
                            if (!this.A0C.BYw() || !this.A0F.A03(fbUserSession3, 41)) {
                                i3 = 1509515394;
                            } else if (EndToEnd.isRunningEndToEndTest() && !EndToEnd.A06(AbstractC22351AkC.A00(StringTreeSet.OFFSET_BASE_ENCODING))) {
                                i3 = 914413547;
                            } else if (((Boolean) AbstractC272018e.A05(98344)).booleanValue() && C18N.A1X(C18N.A0N(((C2AO) this.A0E.get()).A00), 18298927209192470L)) {
                                i3 = -568489681;
                            } else {
                                zBooleanValue = ((Boolean) this.A0H.get()).booleanValue();
                                boolean z = false;
                                if (((AnonymousClass223) this.A01.get()).A0G()) {
                                    boolean zBooleanValue2 = ((Boolean) this.A04.get()).booleanValue();
                                    if (zBooleanValue2) {
                                        C48c c48cEdit = this.A03.edit();
                                        (zBooleanValue ? c48cEdit.putBoolean(C1DM.A6g, false) : c48cEdit.putBoolean(C1DM.A6g, true)).commit();
                                    }
                                    z = zBooleanValue2;
                                }
                                boolean zBooleanValue3 = ((Boolean) this.A05.get()).booleanValue();
                                boolean zBooleanValue4 = ((Boolean) this.A0A.get()).booleanValue();
                                if (zBooleanValue) {
                                    final C3IX c3ix = (C3IX) this.A0D.get();
                                    C24750yX.A0G(fbUserSession3, 0);
                                    ((ExecutorService) c3ix.A00.A00.get()).execute(new Runnable() { // from class: X.2yR
                                        public static final String __redex_internal_original_name = "NuxPerfHandler$onNuxFlowPending$1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C3IX c3ix2 = c3ix;
                                            ((AbstractC63092tJ) C273418w.A0D(c3ix2.A02)).A0F("nux_flow");
                                            ((AbstractC63092tJ) C273418w.A0D(c3ix2.A03)).A0F("nux_flow");
                                            ((AbstractC63092tJ) C273418w.A0D(c3ix2.A05)).A0X("show_nux_flow", true);
                                            ((MessagingPerformanceLogger) C273418w.A0D(c3ix2.A01)).A0n("show_nux_flow", "true");
                                            C31461Sv c31461Sv = (C31461Sv) C273418w.A0D(c3ix2.A04);
                                            synchronized (c31461Sv) {
                                                if (c31461Sv.A04 && c31461Sv.A05) {
                                                    C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "show_nux_flow", "true");
                                                }
                                            }
                                        }
                                    });
                                } else if (z || zBooleanValue3 || zBooleanValue4) {
                                    final C3IX c3ix2 = (C3IX) this.A0D.get();
                                    C24750yX.A0G(fbUserSession3, 0);
                                    ((ExecutorService) C273418w.A0D(c3ix2.A00)).execute(new Runnable() { // from class: X.2yR
                                        public static final String __redex_internal_original_name = "NuxPerfHandler$onNuxFlowPending$1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C3IX c3ix22 = c3ix2;
                                            ((AbstractC63092tJ) C273418w.A0D(c3ix22.A02)).A0F("nux_flow");
                                            ((AbstractC63092tJ) C273418w.A0D(c3ix22.A03)).A0F("nux_flow");
                                            ((AbstractC63092tJ) C273418w.A0D(c3ix22.A05)).A0X("show_nux_flow", true);
                                            ((MessagingPerformanceLogger) C273418w.A0D(c3ix22.A01)).A0n("show_nux_flow", "true");
                                            C31461Sv c31461Sv = (C31461Sv) C273418w.A0D(c3ix22.A04);
                                            synchronized (c31461Sv) {
                                                if (c31461Sv.A04 && c31461Sv.A05) {
                                                    C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "show_nux_flow", "true");
                                                }
                                            }
                                        }
                                    });
                                    C02M.A00(-465170440);
                                    return true;
                                }
                                i3 = -1904046659;
                            }
                            C02M.A00(i3);
                            return zBooleanValue;
                        } catch (Throwable th) {
                            C02M.A00(-2015165227);
                            throw th;
                        }
                    }

                    @Override // p000X.C4C7
                    public boolean D7m() {
                        return false;
                    }

                    @Override // p000X.C4C7
                    public boolean D80(Activity activity, FbUserSession fbUserSession3) {
                        if (activity instanceof InterfaceC33671cR) {
                            return false;
                        }
                        C24750yX.A0G(activity, 0);
                        return !InterfaceC75383cx.class.isAssignableFrom(activity.getClass());
                    }
                };
            case 342:
                return new AnonymousClass253();
            case 343:
                return new AnonymousClass256();
            case 344:
                return new C4C7() { // from class: X.25G
                    public final C4BJ A00;
                    public final InterfaceC12750aj A01;

                    {
                        C62302s0 c62302s0 = new C62302s0(this, 26);
                        C4BJ c4bj = (C4BJ) C272118f.A01(66262);
                        this.A01 = c62302s0;
                        this.A00 = c4bj;
                    }

                    @Override // p000X.C4C7
                    public Integer Abn() {
                        return C0RG.A0Y;
                    }

                    @Override // p000X.C4C7
                    public Intent Au5(Activity activity, FbUserSession fbUserSession3) {
                        return C18N.A0E(activity, MessengerOnlyPhoneReconfirmationActivity.class);
                    }

                    @Override // p000X.C4C7
                    public boolean BVg(Context context, FbUserSession fbUserSession3) {
                        if (this.A00.BYw()) {
                            return ((Boolean) this.A01.get()).booleanValue();
                        }
                        return false;
                    }

                    @Override // p000X.C4C7
                    public boolean D7m() {
                        return false;
                    }

                    @Override // p000X.C4C7
                    public boolean D80(Activity activity, FbUserSession fbUserSession3) {
                        if (activity instanceof InterfaceC33671cR) {
                            return false;
                        }
                        C24750yX.A0G(activity, 0);
                        return !InterfaceC75383cx.class.isAssignableFrom(activity.getClass());
                    }
                };
            case 345:
                return new C25H();
            case 346:
                return new C25U();
            case 347:
                return new C472025r(c45u);
            case 348:
                return new C472225t();
            case 349:
                return new C472625x();
            case 350:
                return new AnonymousClass267();
            case 351:
                return new C26Q();
            case 352:
                return new C26R();
            case 353:
                return new ClientSubscriptionAutoSubscriber();
            case 354:
                return new C26V();
            case 355:
                return new C26X();
            case 356:
                return new C472926b();
            case 357:
                return new InterfaceC89244Ed() { // from class: X.26c
                    public final C26Q A00 = (C26Q) C272118f.A01(16735);

                    @Override // p000X.InterfaceC89244Ed
                    public ImmutableMap get() {
                        ImmutableSet immutableSetA08;
                        HashMap map = new HashMap();
                        C26Q c26q = this.A00;
                        synchronized (c26q) {
                            immutableSetA08 = ImmutableSet.A08(c26q.A00);
                        }
                        C4GG it = immutableSetA08.iterator();
                        while (it.hasNext()) {
                            C26P c26p = (C26P) it.next();
                            if (c26p.A00) {
                                map.put(c26p.A02, c26p.A01);
                            }
                        }
                        return ImmutableMap.copyOf((Map) map);
                    }
                };
            case 358:
                return new C473126d();
            case 359:
                return new C473426h();
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return new C473726k();
            case 361:
                return new C26m();
            case 362:
                return new C474026o();
            case 363:
                return new C474426s();
            case 364:
                return new InterfaceC89244Ed() { // from class: X.26w
                    public final InterfaceC12750aj A00;
                    public final InterfaceC12750aj A01;
                    public final InterfaceC12750aj A02;

                    {
                        C62302s0 c62302s0 = new C62302s0(this, 11);
                        C62302s0 c62302s02 = new C62302s0(this, 12);
                        C62302s0 c62302s03 = new C62302s0(this, 13);
                        this.A00 = c62302s0;
                        this.A01 = c62302s02;
                        this.A02 = c62302s03;
                    }

                    @Override // p000X.InterfaceC89244Ed
                    public ImmutableMap get() {
                        C26O c26o;
                        HashMap map = new HashMap();
                        if (((Boolean) this.A00.get()).booleanValue()) {
                            SubscribeTopic subscribeTopic = new SubscribeTopic("/t_ms", 0);
                            c26o = C26O.A02;
                            map.put(subscribeTopic, c26o);
                        } else {
                            SubscribeTopic subscribeTopic2 = new SubscribeTopic("/mercury", 0);
                            C26O c26o2 = C26O.A02;
                            c26o = c26o2;
                            map.put(subscribeTopic2, c26o2);
                            map.put(new SubscribeTopic("/orca_message_notifications", 0), c26o2);
                            map.put(new SubscribeTopic("/delete_messages_notification", 0), c26o2);
                        }
                        if (((Boolean) this.A02.get()).booleanValue()) {
                            map.put(new SubscribeTopic("/t_ps", 0), c26o);
                        }
                        if (!((Boolean) this.A01.get()).booleanValue()) {
                            map.put(new SubscribeTopic("/t_tn", 0), C26O.A03);
                        }
                        C272118f.A01(66953);
                        InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        C24750yX.A0G(C1BN.A06(interfaceC90234Iy3), 0);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36310482449924477L)) {
                            map.put(new SubscribeTopic("/t_thread_typing", 0), C26O.A03);
                        }
                        map.put(new SubscribeTopic("/t_dr_response", 0), c26o);
                        map.put(new SubscribeTopic("/t_rtc_log", 0), c26o);
                        map.put(new SubscribeTopic("/t_trace", 0), c26o);
                        return ImmutableMap.copyOf((Map) map);
                    }
                };
            case 365:
                return new C27P();
            case 366:
                return new C27U();
            case 367:
                return new C475527g((FbUserSession) obj);
            case 368:
                return new AnonymousClass280((FbUserSession) obj);
            case 369:
                return new C28N();
            case 370:
                return new C477628h();
            case 371:
                return new C478028m();
            case 372:
                return new C29S();
            case 373:
                return new C481029x();
            case 374:
                return new C2A6();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return new C2A7();
            case 376:
                return new C2AB();
            case 377:
                return new C48162Af();
            case 378:
                return new C48332Ba((FbUserSession) obj);
            case 379:
                return new AnonymousClass452() { // from class: X.2Bj
                    public final C0M4 A00 = new C271818c(16723);

                    @Override // p000X.AnonymousClass452
                    public void C6p(Fragment fragment, boolean z) {
                        List listA0B;
                        if (z) {
                            C24U c24u = (C24U) this.A00.get();
                            ((C1CI) c24u.A01.get()).A01();
                            if (fragment instanceof HRL) {
                                Iterator it = c24u.A03.iterator();
                                if (it.hasNext()) {
                                    throw C18P.A0e(it);
                                }
                                return;
                            }
                            if (fragment.isAdded()) {
                                try {
                                    listA0B = (fragment.mHost != null ? fragment.mChildFragmentManager : fragment.getChildFragmentManager()).A0U.A0B();
                                    C24750yX.A0C(listA0B);
                                } catch (IllegalStateException unused) {
                                }
                            } else {
                                listA0B = C17700kr.A00;
                            }
                            boolean z2 = false;
                            if (!listA0B.isEmpty() && (!(listA0B instanceof Collection) || !listA0B.isEmpty())) {
                                Iterator it2 = listA0B.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    } else if (it2.next() instanceof C4Le) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                            Iterator it3 = c24u.A03.iterator();
                            boolean zHasNext = it3.hasNext();
                            if (z2) {
                                if (zHasNext) {
                                    throw C18P.A0e(it3);
                                }
                            } else {
                                if (zHasNext) {
                                    throw C18P.A0e(it3);
                                }
                                Iterator it4 = c24u.A02.iterator();
                                if (it4.hasNext()) {
                                    it4.next();
                                    throw AnonymousClass001.A0R("onNavigationEvent");
                                }
                                ((C48432Bk) c24u.A00.get()).A02(fragment);
                            }
                        }
                    }
                };
            case 380:
                return new C48432Bk();
            case 381:
                return new C4LJ() { // from class: X.2Bn
                    public final C0M4 A01 = new C271818c(67292);
                    public final C0M4 A00 = new C271818c(16816);

                    public static final boolean A00(C48442Bl c48442Bl) {
                        C24750yX.A0G(c48442Bl, 0);
                        String str = c48442Bl.A05;
                        String str2 = c48442Bl.A03;
                        String str3 = c48442Bl.A04;
                        String str4 = c48442Bl.A02;
                        String str5 = (String) c48442Bl.A02("dest_type");
                        if (str2 != null || str4 != null) {
                            boolean zEquals = "webview".equals(str2);
                            String str6 = (String) c48442Bl.A02("dest_module_uri");
                            if (zEquals && str6 != null && (str6.equals(AbstractC44809L6o.A00(9)) || str6.equals(AbstractC44809L6o.A00(54)))) {
                                return false;
                            }
                            return C3D2.A00(str, str2, str3, str4, str5);
                        }
                        return false;
                    }

                    @Override // p000X.C4LJ
                    public Integer AnA() {
                        return 1;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:62:0x0119 A[DONT_GENERATE] */
                    @Override // p000X.C4LJ
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CGq(C48442Bl c48442Bl) {
                        Object obj2;
                        boolean z;
                        Object obj3;
                        C0M4 c0m4 = this.A01;
                        if (!((C1SY) c0m4.get()).A05) {
                            if (((C1SY) c0m4.get()).A01) {
                                C55872ea c55872ea = (C55872ea) this.A00.get();
                                synchronized (c55872ea) {
                                    C55872ea.A05(c55872ea, c48442Bl);
                                    if (c55872ea.A01 != null) {
                                        C1BN.A0E(FbInjector.A00());
                                        if (A00(c48442Bl) && C55872ea.A0A(c55872ea)) {
                                            C55872ea.A04(c55872ea);
                                            if (C55872ea.A0A(c55872ea)) {
                                                String strA00 = C55872ea.A00();
                                                c55872ea.A01.A0D = strA00;
                                                if (c48442Bl.A02("dest_module_uri") == null && (obj2 = c55872ea.A01.A0K) != null) {
                                                    c48442Bl.A06(obj2, "dest_module_uri");
                                                }
                                                C672332t c672332t = c55872ea.A01;
                                                Object obj4 = c672332t != null ? c672332t.A00 : null;
                                                C2L6 c2l6 = new C2L6(C38941mF.A00);
                                                c2l6.A0r("event_trace_id", strA00);
                                                c48442Bl.A06(obj4, "tracking");
                                                c48442Bl.A06(c2l6, "last_event_context");
                                                if (c55872ea.A01 == null) {
                                                    c48442Bl.A06(true, "null_batch_event");
                                                }
                                                c55872ea.A01 = null;
                                            }
                                        }
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        C55872ea c55872ea2 = (C55872ea) this.A00.get();
                        synchronized (c55872ea2) {
                            C55872ea.A05(c55872ea2, c48442Bl);
                            if (c55872ea2.A00 != null) {
                                C1BN.A0E(FbInjector.A00());
                                z = true;
                                if (A00(c48442Bl) && C55872ea.A09(c55872ea2)) {
                                    HandlerC55882eb handlerC55882eb = c55872ea2.A04;
                                    handlerC55882eb.removeCallbacks(c55872ea2.A0C);
                                    handlerC55882eb.removeCallbacks(c55872ea2.A0E);
                                    if (C55872ea.A09(c55872ea2)) {
                                        String strA002 = C55872ea.A00();
                                        c55872ea2.A00.A0D = strA002;
                                        if (c48442Bl.A02("dest_module_uri") == null && (obj3 = c55872ea2.A00.A0K) != null) {
                                            c48442Bl.A06(obj3, "dest_module_uri");
                                        }
                                        C672332t c672332t2 = c55872ea2.A00;
                                        Object obj5 = c672332t2 != null ? c672332t2.A00 : null;
                                        C55872ea.A03(c55872ea2);
                                        C2L6 c2l62 = new C2L6(C38941mF.A00);
                                        c2l62.A0r("event_trace_id", strA002);
                                        c48442Bl.A06(obj5, "tracking");
                                        c48442Bl.A06(c2l62, "last_event_context");
                                        if (c55872ea2.A00 == null) {
                                            c48442Bl.A06(true, "null_batch_event");
                                        }
                                        c55872ea2.A00 = null;
                                        c55872ea2.A02 = null;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                        c48442Bl.A06(Boolean.valueOf(z), "hasAdsData");
                    }
                };
            case 382:
                return new InterfaceC89704Gj() { // from class: X.2EV
                    public final C0M4 A01 = new C271818c(65727);
                    public final C0M4 A00 = new C271818c(132593);
                    public final C0M4 A02 = new C271818c(67587);

                    @Override // p000X.InterfaceC89704Gj
                    public void Bfd(Class cls, Integer num, String str, Throwable th) {
                        String str2;
                        switch (num.intValue()) {
                            case 3:
                                str2 = "READ_INVALID_ENTRY";
                                break;
                            case 4:
                                str2 = "WRITE_ENCODE";
                                break;
                            case 5:
                                str2 = "WRITE_CREATE_TEMPFILE";
                                break;
                            case 6:
                                str2 = "WRITE_UPDATE_FILE_NOT_FOUND";
                                break;
                            case 7:
                                str2 = "WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND";
                                break;
                            case 8:
                                str2 = "WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND";
                                break;
                            case 9:
                                str2 = "WRITE_RENAME_FILE_OTHER";
                                break;
                            case 10:
                                str2 = "WRITE_CREATE_DIR";
                                break;
                            case 11:
                                str2 = "WRITE_CALLBACK_ERROR";
                                break;
                            case 12:
                                str2 = "WRITE_INVALID_ENTRY";
                                break;
                            case 13:
                                str2 = "DELETE_FILE";
                                break;
                            case 14:
                                str2 = "EVICTION";
                                break;
                            case 15:
                                str2 = "GENERIC_IO";
                                break;
                            default:
                                str2 = "OTHER";
                                break;
                        }
                        C09E c09eA01 = C09D.A01(AbstractC10760Rg.A0Z("MEDIACACHE_ERROR_", str2), AbstractC10760Rg.A0k(cls.getName(), ":", str));
                        if (th != null) {
                            c09eA01.A04 = th;
                        }
                        C09D c09d = new C09D(c09eA01);
                        C18N.A0I(this.A01).DBH(c09d);
                        ((NjT) this.A00.get()).A00.A00(StringFormatUtil.formatStrLocaleSafe("%s %s %s", c09d.A02, c09d.A01.get(), c09d.A03));
                        C1BN.A0B();
                        C206369qc c206369qc = (C206369qc) this.A02.get();
                        if (num == C0RG.A0N && cls == C5P0.class) {
                            C35291fi c35291fi = c206369qc.A00;
                            if (C66272zH.A00 == null) {
                                synchronized (C66272zH.class) {
                                    if (C66272zH.A00 == null) {
                                        C66272zH.A00 = new C66272zH(c35291fi);
                                    }
                                }
                            }
                            AbstractC62122ri abstractC62122riA3q = C66272zH.A00.A00.A3q("disk_storage_cache_read_invalid_entry_event");
                            if (abstractC62122riA3q.A0C()) {
                                abstractC62122riA3q.A09("message", str);
                                abstractC62122riA3q.A03();
                            }
                        }
                    }
                };
            case 384:
                return new C2EZ();
            case 386:
                return new C50242Je();
            case 387:
                return new C50252Jf();
            case 388:
                return new C50272Jh();
            case 390:
                return new C2NJ((FbUserSession) obj);
            case 391:
                return new C2NK((FbUserSession) obj);
            case 392:
                return new C2NL();
            case 393:
                return new ECT() { // from class: X.2NO
                    public final C0M4 A00 = new C271818c(16424);

                    @Override // p000X.ECT
                    public void A00(Intent intent, Context context) {
                        InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy3);
                        ViewerContext viewerContextBO8 = ((InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552)).BO8();
                        if (viewerContextBO8 != null) {
                            if (!((C1CI) this.A00.get()).A0A()) {
                                intent = new Intent(intent);
                            }
                            intent.putExtra("overridden_viewer_context", viewerContextBO8);
                        }
                        super.A00(intent, context);
                    }
                };
            case 394:
                return new C2NQ();
            case 395:
                return new C50992Nk();
            case 396:
                return new C51002Nl();
            case 397:
                return new C51022Nn();
            case 398:
                return new C51182Of();
            case 399:
                return new C51222Ok((FbUserSession) obj);
            case 400:
                return new C51272Or((FbUserSession) obj);
            case 401:
                return new C51282Os((FbUserSession) obj);
            case 402:
                return new C2PE();
            case 403:
                return new C51412Ph((FbUserSession) obj);
            case 404:
                return new C51482Pr((FbUserSession) obj);
            case 405:
                return new C51662Qn();
            case 406:
                return new BusinessInboxMessagingUserFlowLogger();
            case 407:
                return new C51672Qp();
            case 408:
                return new C51832Rj();
            case 409:
                return new C52142St();
            case 410:
                return new C2TP();
            case 411:
                return new C2TX();
            case 412:
                return new C2U5((FbUserSession) obj);
            case 413:
                return new C52532Vl(c45u);
            case 414:
                return new C2W3((FbUserSession) obj);
            case 415:
                return new C52702Wk((FbUserSession) obj);
            case 416:
                return new C2XD((FbUserSession) obj);
            case 417:
                return new PandoBlobCache();
            case 418:
                return new C53472Zx(c45u);
            case 419:
                return new C53652aF();
            case 420:
                return new C53882ac();
            case 421:
                return new C53932ah();
            case 422:
                return new C53992an();
            case 423:
                return new C0K1() { // from class: X.2bn
                    public final C0M4 A00 = new C271818c(65663);
                    public final C0M4 A01 = new C271918d(16988);

                    @Override // p000X.C0K1
                    public void AFR() {
                        C48c c48cA0V = C18P.A0V(this.A00);
                        c48cA0V.Co4(((C51042Np) this.A01.get()).A00());
                        c48cA0V.commit();
                    }

                    @Override // p000X.C0K1
                    public String Aev() {
                        return "";
                    }

                    @Override // p000X.C0K1
                    public String Afu() {
                        return C19F.A03(((C51042Np) this.A01.get()).A00(), C18N.A0Q(this.A00));
                    }

                    @Override // p000X.C0K1
                    public C0DL Av8() {
                        UserTokenCredentials userTokenCredentials = (UserTokenCredentials) AbstractC272018e.A05(66273);
                        return userTokenCredentials == null ? C0DL.A00 : C0DL.A00(userTokenCredentials.A00, userTokenCredentials.A01);
                    }

                    @Override // p000X.C0K1
                    public void Cxc(String str) {
                        C48c c48cA0V = C18P.A0V(this.A00);
                        c48cA0V.CkF(((C51042Np) this.A01.get()).A00(), str);
                        c48cA0V.commit();
                    }

                    @Override // p000X.C0K1
                    public boolean DHQ(C0DL c0dl) {
                        return false;
                    }

                    @Override // p000X.C0K1
                    public void clear() {
                    }
                };
            case 424:
                return new C54482bo();
            case 425:
                return new DeviceConditionHelper();
            case 426:
                return new C55132dK();
            case 427:
                return new C55162dN();
            case 428:
                return new C55572e4();
            case 429:
                return new C55582e5();
            case 430:
                return new C55842eX();
            case 431:
                return new AbstractC88684Bk() { // from class: X.2eY
                    public Boolean A00 = null;

                    @Override // p000X.AbstractC88684Bk
                    public Integer A00() {
                        return C0RG.A00;
                    }

                    @Override // p000X.C46U
                    public boolean BXT() {
                        Boolean bool = this.A00;
                        if (bool == null) {
                            bool = (Boolean) AbstractC272018e.A05(114732);
                            this.A00 = bool;
                        }
                        return bool.booleanValue();
                    }
                };
            case 432:
                return new C55872ea();
            case 433:
                return new C56042er();
            case 434:
                return new C56092ew();
            case 435:
                return new C56192f7();
            case 436:
                return new C56212f9();
            case 437:
                return new C56302fI();
            case 438:
                return new C56362fT();
            case 439:
                return new C56532fv((FbUserSession) obj);
            case 440:
                return new C56662gH();
            case 441:
                return new ZeroBalancePingController();
            case 442:
                return new C57422hk(c45u);
            case 443:
                return new C57452hn();
            case 444:
                return new C57482hq();
            case 445:
                return new C57622i4();
            case 446:
                return new C57632i5();
            case 447:
                return new FbDataConnectionManager();
            case 448:
                return new C57662i9();
            case 449:
                return new C57832iR();
            case 450:
                return new C57902iY();
            case 451:
                return new C58092iu();
            case 452:
                return new C58172j3();
            case 453:
                return new C58212jB();
            case 454:
                return new C58402jW();
            case 455:
                return new C58592jv();
            case 456:
                return new C58622jy();
            case 457:
                return new C58632jz();
            case 458:
                return new OmnistoreMqtt.Publisher() { // from class: X.2k0
                    public Context A00;
                    public final HOL A01;

                    {
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        this.A00 = contextA00;
                        this.A01 = (HOL) C28231Dh.A01(contextA00, 16843);
                    }

                    @Override // com.facebook.omnistore.OmnistoreMqtt.Publisher
                    public void ensureConnection() {
                    }

                    @Override // com.facebook.omnistore.OmnistoreMqtt.Publisher
                    public void publishMessage(String str, byte[] bArr, final OmnistoreMqtt.PublishCallback publishCallback) {
                        final C81243pv c81243pvCfH = this.A01.CfH();
                        try {
                            if (c81243pvCfH.A03(new C4ZH() { // from class: X.3TG
                                @Override // p000X.C4ZH
                                public void C4R() {
                                    c81243pvCfH.A07();
                                    publishCallback.onFailure();
                                }

                                @Override // p000X.C4ZH
                                public void CXd(long j) {
                                    c81243pvCfH.A07();
                                    publishCallback.onSuccess();
                                }
                            }, C0RG.A01, str, bArr) == -1) {
                                c81243pvCfH.A07();
                                publishCallback.onFailure();
                            }
                        } catch (RemoteException unused) {
                            c81243pvCfH.A07();
                            publishCallback.onFailure();
                        }
                    }
                };
            case 459:
                final C4CA c4ca = (C4CA) C272118f.A01(66106);
                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession3 = C19p.A07;
                final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy3);
                return new HOL(fbUserSessionA06, c4ca) { // from class: X.2k2
                    public final FbUserSession A00;
                    public final /* synthetic */ C4CA A01;

                    {
                        this.A01 = c4ca;
                        this.A00 = fbUserSessionA06;
                    }

                    @Override // p000X.HOL
                    public C81243pv CfH() {
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA00);
                        return ((HOL) C28231Dh.A01(contextA00, 32863)).CfH();
                    }
                };
            case 460:
                C272118f.A01(66106);
                return C272118f.A01(16668);
            case 461:
                return new C58662k3();
            case 462:
                return new C58672k4(c45u);
            case 463:
                return new C58682k5();
            case 464:
                return new AndroidSqliteOmnistoreDatabaseCreator.DatabaseOpener(c45u) { // from class: X.2k7
                    public InterfaceC76673fl A00;
                    public final C58672k4 A01 = (C58672k4) AbstractC272018e.A08(null, null, 16846);

                    {
                        this.A00 = c45u.BBz();
                    }

                    private Database A00() {
                        C58672k4 c58672k4 = this.A01;
                        StringBuilder sb = new StringBuilder();
                        Context context = c58672k4.A01;
                        sb.append(context.getDatabasePath(AbstractC10760Rg.A0Z(C58672k4.A00(c58672k4), ".db")));
                        sb.append(".toreset");
                        File file = new File(sb.toString());
                        if (file.exists()) {
                            file.delete();
                            c58672k4.A01();
                        }
                        return new Database(context.openOrCreateDatabase(AbstractC10760Rg.A0Z(C58672k4.A00(c58672k4), ".db"), 8, null));
                    }

                    @Override // com.facebook.omnistore.sqlite.AndroidSqliteOmnistoreDatabaseCreator.DatabaseOpener
                    public void deleteDatabaseFiles() {
                        this.A01.A01();
                    }

                    @Override // com.facebook.omnistore.sqlite.AndroidSqliteOmnistoreDatabaseCreator.DatabaseOpener
                    public String getHealthTrackerAbsoluteFilename() {
                        C58672k4 c58672k4 = this.A01;
                        return c58672k4.A01.getDatabasePath(AbstractC10760Rg.A0Z(C58672k4.A00(c58672k4), "_status.dat")).getAbsolutePath();
                    }

                    @Override // com.facebook.omnistore.sqlite.AndroidSqliteOmnistoreDatabaseCreator.DatabaseOpener
                    public AndroidSqliteOmnistoreDatabaseCreator.PreparedDatabase openDatabase(AndroidSqliteOmnistoreDatabaseCreator.SchemaUpdater schemaUpdater) {
                        try {
                            return schemaUpdater.ensureDbSchema(A00());
                        } catch (AbstractC79513mj | OmnistoreIOException e) {
                            C18960nH.A08(C58692k7.class, "Omnistore must delete database", e, C18N.A1Z());
                            this.A01.A01();
                            try {
                                return schemaUpdater.ensureDbSchema(A00());
                            } catch (Exception e2) {
                                throw C18N.A0r(AbstractC10760Rg.A1C("Failed to create DB after forced Delete: ", e), e2);
                            }
                        }
                    }
                };
            case 465:
                return new C58702k9();
            case 466:
                return new C58712kA();
            case 467:
                return new NativeFBAuthedTigonServiceHolder((FbUserSession) obj);
            case 468:
                return new C58812ki();
            case 469:
                return new C59012lW();
            case 470:
                return new C59062lc();
            case 471:
                return new C59192lq();
        }
    }

    public static Object A02(int i, int i2, final C45U c45u, Object obj) {
        switch (i) {
            case 159:
                return new C4CN() { // from class: X.1Hd
                    {
                        new C271818c(32773);
                    }

                    @Override // p000X.C4CN
                    public /* bridge */ /* synthetic */ void A00(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd, Object obj2) {
                        C77543iv c77543iv = (C77543iv) obj2;
                        Boolean boolValueOf = Boolean.valueOf(fbSharedPreferences.Ac7(c28051Cd, true));
                        synchronized (c77543iv) {
                            C77543iv.A00(c77543iv);
                            c77543iv.A02.put(c28051Cd, boolValueOf);
                        }
                    }
                };
            case 160:
                return new C29121Hs();
            case 161:
                return new C29131Ht();
            case 162:
                return new FileEncryptionProviderImpl();
            case 163:
                return new C1JY();
            case 164:
                return new C4I6() { // from class: X.1JZ
                    public final ConcurrentHashMap A01 = new ConcurrentHashMap();
                    public final C0M4 A00 = new C271818c(66011);

                    @Override // p000X.InterfaceC09520Lc
                    public AnonymousClass055 getListenerMarkers() {
                        return ((InterfaceC09520Lc) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 65686)).getListenerMarkers();
                    }

                    @Override // p000X.InterfaceC09520Lc
                    public String getName() {
                        return ((InterfaceC09520Lc) C1C7.A04(((C19p) C272118f.A01(66011)).A02(), 65686)).getName();
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkEvent(InterfaceC09780Mr interfaceC09780Mr) {
                        ((InterfaceC09520Lc) C1C7.A04(C18O.A0C().A02(), 65686)).onMarkEvent(interfaceC09780Mr);
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
                        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                        this.A01.put(Integer.valueOf(interfaceC09780Mr.BLs()), ((FbUserSessionImpl) fbUserSessionA02).A02);
                        ((InterfaceC09520Lc) C1C7.A04(fbUserSessionA02, 65686)).onMarkerStart(interfaceC09780Mr);
                    }

                    @Override // p000X.InterfaceC09520Lc
                    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
                        AnonymousClass473 anonymousClass473A02;
                        ConcurrentHashMap concurrentHashMap = this.A01;
                        String str = (String) concurrentHashMap.get(Integer.valueOf(interfaceC09780Mr.BLs()));
                        concurrentHashMap.remove(Integer.valueOf(interfaceC09780Mr.BLs()));
                        if (str == null || (anonymousClass473A02 = (AnonymousClass473) ((C19p) this.A00.get()).A02.A00(str)) == null) {
                            anonymousClass473A02 = C18O.A0C().A02();
                        }
                        ((InterfaceC09520Lc) C1C7.A04(anonymousClass473A02, 65686)).onMarkerStop(interfaceC09780Mr);
                    }
                };
            case 165:
                return new C29381Jd();
            case 166:
                return new C29431Ji();
            case 167:
                return new C29441Jj();
            case 168:
                return new C1Js();
            case 169:
                return new C29521Jt();
            case 170:
                return new C1K2();
            case 171:
                return new TransientNetworkTraceLateInit();
            case 172:
                return new C1K6();
            case 173:
                return new C1K7();
            case 174:
                return new C1KF();
            case 175:
                return new C1KG();
            case 176:
                return new C1KH();
            case 177:
                return new C1KR();
            case 178:
                return new C1LI();
            case 179:
                return new InterfaceC878847n() { // from class: X.1LK
                    public long A00 = 0;
                    public boolean A01 = false;
                    public final C0Js A02;
                    public final C1A9 A03;
                    public final C1LL A04;
                    public final C0M4 A05;

                    {
                        C271818c c271818c = new C271818c(68411);
                        C1LL c1ll = (C1LL) C272118f.A01(16564);
                        C1A9 c1a9 = (C1A9) C272118f.A01(66220);
                        C0Js c0Js = (C0Js) C272118f.A01(65750);
                        this.A05 = c271818c;
                        this.A04 = c1ll;
                        this.A03 = c1a9;
                        this.A02 = c0Js;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:22:0x009f A[Catch: all -> 0x0103, TryCatch #2 {, blocks: (B:15:0x005c, B:17:0x0077, B:19:0x007f, B:21:0x0093, B:33:0x00c7, B:36:0x00d0, B:38:0x00d8, B:39:0x00e2, B:41:0x00e7, B:42:0x00f3, B:43:0x00fa, B:22:0x009f, B:24:0x00a7, B:26:0x00ad, B:30:0x00be, B:29:0x00b8), top: B:63:0x005c, outer: #4, inners: #0 }] */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8 A[Catch: all -> 0x0103, TryCatch #2 {, blocks: (B:15:0x005c, B:17:0x0077, B:19:0x007f, B:21:0x0093, B:33:0x00c7, B:36:0x00d0, B:38:0x00d8, B:39:0x00e2, B:41:0x00e7, B:42:0x00f3, B:43:0x00fa, B:22:0x009f, B:24:0x00a7, B:26:0x00ad, B:30:0x00be, B:29:0x00b8), top: B:63:0x005c, outer: #4, inners: #0 }] */
                    @Override // p000X.InterfaceC878847n
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public synchronized void AC7(Integer num) {
                        long j;
                        long j2;
                        this.A04.AC7(num);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C1BN.A06(interfaceC90234Iy);
                        try {
                            long jNow = this.A02.now();
                            if (jNow - this.A00 > 600000) {
                                this.A01 = this.A03.A06(5, this.A01);
                                this.A00 = jNow;
                            }
                            if (this.A01) {
                                C0M4 c0m4 = this.A05;
                                C1cU c1cU = (C1cU) c0m4.get();
                                if (C1cU.A02(c1cU, C1cU.A00(c1cU).now())) {
                                    C02M.A05("MessengerStartupCompletedLock-waitForWarmStart", 1295031915);
                                    try {
                                        C1cU c1cU2 = (C1cU) c0m4.get();
                                        synchronized (c1cU2) {
                                            ((C1CI) c1cU2.A07.A00.get()).A00();
                                            long jNow2 = C1cU.A00(c1cU2).now();
                                            if (C1cU.A02(c1cU2, jNow2)) {
                                                if (c1cU2.A03 == 0) {
                                                    C0M4 c0m42 = c1cU2.A09.A00;
                                                    if (jNow2 - ((C1GO) c0m42.get()).A0Y < 15000) {
                                                        j = jNow2 - ((C1GO) c0m42.get()).A0Y;
                                                        j2 = 15000;
                                                    } else {
                                                        long j3 = c1cU2.A00;
                                                        if (j3 <= 0 || j3 <= c1cU2.A03 || j3 - c1cU2.A02 <= 1000) {
                                                            j = jNow2 - c1cU2.A01;
                                                            j2 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                                        } else {
                                                            long j4 = jNow2 - j3;
                                                            j2 = 10000;
                                                            if (j4 < 10000) {
                                                                j = j4;
                                                            }
                                                        }
                                                    }
                                                    long j5 = j2 - j;
                                                    boolean z = j5 > 0;
                                                    Long lValueOf = Long.valueOf(j5);
                                                    if (!z) {
                                                        AnonymousClass066.A08(z, "remaining time < 0: %d", lValueOf);
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    C95854eH c95854eH = (C95854eH) c1cU2.A08.A00.get();
                                                    try {
                                                        c1cU2.wait(j5);
                                                    } catch (InterruptedException e) {
                                                        C273418w.A06(c95854eH.A00).softReport("AppStartupNotifier", e);
                                                    }
                                                }
                                            }
                                        }
                                        C02M.A00(1958360309);
                                    } catch (Throwable th) {
                                        C02M.A00(2141132801);
                                        throw th;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                        }
                    }
                };
            case 180:
                return new C1LL();
            case 181:
                return new C1LM();
            case 182:
                return new C30021Lv();
            case 183:
                return new C30041Ly();
            case 184:
                return new C1ME();
            case 185:
                return new C30091Md();
            case 186:
                return new C30241Mt();
            case 187:
                return new C4E3() { // from class: X.1N0
                    public final C0M4 A00 = new C271818c(66303);

                    @Override // p000X.C4E3
                    public void CIX(C30251Mw c30251Mw, ImmutableList immutableList, Class cls, long j, long j2, long j3) {
                        C63082tI c63082tIA02 = C1MV.A02((C1MV) this.A00.get(), C0RG.A00, null, "blue_service_queue_elapsed_time", false);
                        if (c63082tIA02.A0F()) {
                            c63082tIA02.A0D("operation_type", c30251Mw.A05);
                            c63082tIA02.A0D("caller_context", c30251Mw.A03.toString());
                            c63082tIA02.A0D("pending_operations", immutableList.subList(Math.max(immutableList.size() - 5, 0), immutableList.size()).toString());
                            c63082tIA02.A0C("execution_time_ms", Long.valueOf(j3 - j2));
                            c63082tIA02.A0C("queue_elapsed_time_ms", Long.valueOf(j2 - j));
                            c63082tIA02.A0D("queue_name", cls.toString());
                            c63082tIA02.A09();
                        }
                    }

                    @Override // p000X.C4E3
                    public void CIZ(C30251Mw c30251Mw, Class cls) {
                    }

                    @Override // p000X.C4E3
                    public void CNf() {
                    }
                };
            case 188:
                return new C1N1();
            case 189:
                return new C4E3() { // from class: X.1N4
                    public final InterfaceC12750aj A00 = new C62302s0(this, 25);

                    @Override // p000X.C4E3
                    public void CIX(C30251Mw c30251Mw, ImmutableList immutableList, Class cls, long j, long j2, long j3) {
                    }

                    @Override // p000X.C4E3
                    public void CIZ(C30251Mw c30251Mw, Class cls) {
                        if (cls == MessagesSyncQueue.class) {
                            ((N2G) this.A00.get()).A02(c30251Mw.A01);
                        }
                    }

                    @Override // p000X.C4E3
                    public void CNf() {
                    }
                };
            case 190:
                return new DeviceEncryptionKeyProviderImpl();
            case 191:
                return new C1NO((FbUserSession) obj);
            case 192:
                C1NT c1nt = (C1NT) C272118f.A01(16577);
                C0NH c0nh = (C0NH) C272118f.A01(65727);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                return new LoggedInUserCrypto(C1BN.A06(interfaceC90234Iy), c0nh, c1nt, (C30381Nj) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16579));
            case 193:
                return new C1NT();
            case 194:
                return C30361Nh.A03(obj);
            case 195:
                return new C30381Nj(c45u);
            case 196:
                return new MsysMultiCacheAdapter((FbUserSession) obj);
            case 197:
                return new C30401Np((FbUserSession) obj);
            case 198:
            case 201:
            case 260:
            case 262:
            case 263:
            default:
                return A01(i, i2, c45u, obj);
            case 199:
                return new C30461Ny();
            case 200:
                return new C1O4();
            case 202:
                return new C1OB((FbUserSession) obj);
            case 203:
                return new C1OF();
            case 204:
                return new C1OG();
            case 205:
                return new C30601Or();
            case 206:
                return new C30631Ou();
            case 207:
                return new C30641Ov();
            case 208:
                return new C30661Ox(c45u);
            case 209:
                return new OfflineMutationsManager();
            case 210:
                return new C1P2();
            case 211:
                return new C1P3();
            case 212:
                return new C1PC(c45u);
            case 213:
                return new MessengerMsysMailbox();
            case 214:
                return new C30761Pn((FbUserSession) obj);
            case 215:
                return new C30771Po();
            case 216:
                return new C30821Pt((FbUserSession) obj);
            case 217:
                return new InterfaceC875245n() { // from class: X.1QT
                    public final C0M4 A00 = new C271918d(16602);

                    @Override // p000X.InterfaceC875245n
                    public C1Qe ALh() {
                        return ((C1QU) this.A00.get()).ALh();
                    }

                    @Override // p000X.InterfaceC875245n
                    public boolean isEnabled() {
                        Context contextA00 = FbInjector.A00();
                        C24750yX.A0G(contextA00, 0);
                        if (C16320gt.A01(contextA00).A80) {
                            return ((C1QU) this.A00.get()).A00;
                        }
                        return false;
                    }
                };
            case 218:
                return new C1QU();
            case 219:
                return new C30971Qq();
            case 220:
                return new StartupStateMachine();
            case 221:
                return new C1R6();
            case 222:
                return new C1R9((Context) obj, (Handler) C272118f.A01(65617), String.format("com.facebook.permission.%s.FB_APP_COMMUNICATION", ((C02R) AbstractC272018e.A05(131143)).name().toLowerCase()));
            case 223:
                final Context context = (Context) obj;
                return new C4DX(context) { // from class: X.1RB
                    public final C0M4 A00;
                    public final C0M4 A01;
                    public final Context A02;

                    {
                        super((Handler) C272118f.A01(65617));
                        this.A01 = new C271918d(82743);
                        this.A00 = C273518x.A00(131091);
                        if (context != null) {
                            this.A02 = context;
                        } else {
                            Preconditions.checkNotNull(context);
                            throw C0RU.createAndThrow();
                        }
                    }

                    @Override // p000X.C4DX
                    public void A00(BroadcastReceiver broadcastReceiver) {
                        if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get())).Ac4(36320871975175092L)) {
                            this.A02.unregisterReceiver(broadcastReceiver);
                            return;
                        }
                        C97114gh c97114gh = (C97114gh) this.A01.get();
                        c97114gh.A00(broadcastReceiver);
                        if (c97114gh.A03()) {
                            Context context2 = this.A02;
                            C24750yX.A0G(context2, 0);
                            context2.unregisterReceiver(c97114gh);
                        }
                    }

                    @Override // p000X.C4DX
                    public void A01(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
                        if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A00.get())).Ac4(36320871975175092L)) {
                            C03Z.A01(broadcastReceiver, this.A02, intentFilter, handler, null, true);
                            return;
                        }
                        C97114gh c97114gh = (C97114gh) this.A01.get();
                        c97114gh.A02(this.A02, intentFilter, null);
                        c97114gh.A01(broadcastReceiver, handler);
                    }

                    @Override // p000X.C49Y
                    public void Cur(Intent intent) {
                        this.A02.sendBroadcast(intent, null);
                    }
                };
            case 224:
                return new C1RI();
            case 225:
                return new C1RO();
            case 226:
                return new C1RP();
            case 227:
                return new C1RV(c45u);
            case 228:
                return new C1RY();
            case 229:
                return new C31091Rd();
            case 230:
                return new C31121Rg();
            case 231:
                return new C31131Rh();
            case 232:
                return new C31151Rk();
            case 233:
                return new C31201Rs(c45u);
            case 234:
                return new C1SJ();
            case 235:
                return new C31281Sc();
            case 236:
                return new C31331Si();
            case 237:
                return new L7A() { // from class: X.1TE
                    {
                        new C271818c(9);
                        new C271818c(101317);
                    }

                    @Override // p000X.L7A
                    public /* bridge */ /* synthetic */ void A01(Context context2, Intent intent, Object obj2) {
                        String stringExtra;
                        C34176GAx c34176GAx = (C34176GAx) obj2;
                        if (intent == null || !AnonymousClass001.A1W("com.facebook.http.protocol.CHECKPOINT_API_EXCEPTION", intent) || (stringExtra = intent.getStringExtra("checkpoint_flow_id")) == null) {
                            return;
                        }
                        boolean booleanExtra = intent.getBooleanExtra("show_native_checkpoints", false);
                        CheckpointMetadata checkpointMetadata = new CheckpointMetadata();
                        checkpointMetadata.A00 = stringExtra;
                        checkpointMetadata.A01 = booleanExtra;
                        c34176GAx.A00(checkpointMetadata);
                    }
                };
            case 238:
                return new C0JP(c45u) { // from class: X.1Tl
                    public C3AJ A00;
                    public InterfaceC76673fl A01;
                    public final C0M4 A02;
                    public final C0M4 A03;
                    public final C0M4 A04;
                    public final C0M4 A05;
                    public final C0M4 A06;
                    public final C0M4 A07;
                    public final C0M4 A08;
                    public final C0M4 A09 = new C271818c(16624);

                    {
                        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 66026);
                        this.A02 = c271918d;
                        this.A06 = new C271818c(16831);
                        this.A07 = new C271818c(65824);
                        this.A04 = new C271818c(16474);
                        this.A05 = new C27801Bb((Context) c271918d.get(), 131204);
                        this.A08 = new C271818c(65727);
                        this.A03 = new C271818c(716);
                        this.A01 = c45u.BBz();
                        A01(C19510oB.A02());
                    }

                    public static void A00(Buffer buffer, String str, Map map, int i3) {
                        Object obj2;
                        String string;
                        if (!map.containsKey(str) || (obj2 = map.get(str)) == null || (string = obj2.toString()) == null) {
                            return;
                        }
                        BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, i3, 0, 0L), str), string);
                    }

                    public static void A01(String str) {
                        Buffer buffer;
                        C055401p c055401p = C055401p.A0C;
                        if (c055401p != null) {
                            for (TraceContext traceContext : c055401p.A0B()) {
                                if ((traceContext.A03 & 2) != 0 && (buffer = traceContext.A09) != null) {
                                    buffer.updateId(String.valueOf(traceContext.A06), str);
                                }
                            }
                        }
                    }

                    @Override // p000X.C0JP, p000X.C01a
                    public void Cao(TraceContext traceContext) {
                        NotificationControls notificationControls = (NotificationControls) this.A09.get();
                        Integer num = C0RG.A00;
                        synchronized (notificationControls) {
                            notificationControls.A04(num, 0);
                        }
                    }

                    @Override // p000X.C0JP, p000X.C0NV
                    public void Cav(TraceContext traceContext, Throwable th) {
                        C18N.A0I(this.A08).DBT("profilo-handled-exception", th);
                    }

                    @Override // p000X.C0JP, p000X.C0Kt
                    public void Ccd(File file, int i3) {
                        ((NotificationControls) this.A09.get()).A04(C0RG.A0C, i3);
                    }

                    @Override // p000X.C0JP, p000X.C0Kt
                    public void Cck(File file) {
                        NotificationControls notificationControls = (NotificationControls) this.A09.get();
                        Integer num = C0RG.A01;
                        synchronized (notificationControls) {
                            notificationControls.A04(num, 0);
                        }
                    }

                    @Override // p000X.C0JP, p000X.C01a
                    public void onTraceAbort(TraceContext traceContext) {
                        ((NotificationControls) this.A09.get()).A03(traceContext, false);
                        Systrace.A00 = 0L;
                    }

                    @Override // p000X.C0JP, p000X.C01a
                    public void onTraceStart(TraceContext traceContext) {
                        A01(C19510oB.A02());
                        ((NotificationControls) this.A09.get()).A03(traceContext, true);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:53:0x01a5 A[PHI: r6
                      0x01a5: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v5 java.lang.String) binds: [B:28:0x0137, B:52:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // p000X.C0JP, p000X.C01a
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onTraceStop(TraceContext traceContext) {
                        C3AJ c3aj;
                        File fileA0F;
                        Buffer buffer = traceContext.A09;
                        boolean zA1N = AnonymousClass001.A1N(traceContext.A03 & 2);
                        BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8126475, 0, !DexErrorRecoveryInfo.sDeoptTaint ? 1L : 0L);
                        FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) this.A06.get();
                        FbNetworkManager fbNetworkManager = (FbNetworkManager) this.A07.get();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        if (fbDataConnectionManager != null) {
                            mapA0w.put("connection_class", fbDataConnectionManager.A04().name());
                        }
                        if (fbNetworkManager != null) {
                            mapA0w.put(TraceFieldType.NetworkType, fbNetworkManager.A0J());
                            mapA0w.put("network_subtype", fbNetworkManager.A0I());
                        }
                        A00(buffer, "connection_class", mapA0w, 8126484);
                        A00(buffer, TraceFieldType.NetworkType, mapA0w, 8126485);
                        A00(buffer, "network_subtype", mapA0w, 8126486);
                        PowerManager powerManager = (PowerManager) this.A05.get();
                        C24750yX.A0G(powerManager, 0);
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        mapA0w2.put("low_power_state", powerManager.isPowerSaveMode() ? "true" : "false");
                        A00(buffer, "low_power_state", mapA0w2, 9240611);
                        C05E c05eA01 = C05E.A01();
                        HashMap mapA0w3 = AnonymousClass001.A0w();
                        long jA05 = c05eA01.A05();
                        long jA06 = c05eA01.A06();
                        if (jA05 >= 0 && jA06 > 0) {
                            mapA0w3.put("free_disk_percent", Integer.valueOf((int) ((jA05 * 100) / jA06)));
                        }
                        A00(buffer, "free_disk_percent", mapA0w3, 8126497);
                        C0M4 c0m4 = this.A03;
                        if (c0m4.get() != null) {
                            c0m4.get();
                            this.A02.get();
                            throw AnonymousClass001.A0R("getReactBundleVersion");
                        }
                        BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8137900, 0, (System.currentTimeMillis() * 1000) - (System.nanoTime() / 1000));
                        BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8136064, 0, BuildConstants.A01());
                        if (zA1N) {
                            BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 0, 0, 0L), "Is Foreground"), AbstractC10760Rg.A1D("", buffer.isForeground()));
                        }
                        this.A04.get();
                        String str = PerfTestConfigBase.A00;
                        if (str == null) {
                            synchronized (this) {
                                if (this.A00 == null) {
                                    String strA00 = null;
                                    try {
                                        fileA0F = AnonymousClass001.A0F(((Context) this.A02.get()).getFilesDir(), "mobilelab_test_info");
                                    } catch (SecurityException e) {
                                        C18960nH.A0Q("MobileLabTestInfo", e, "Failed to check file existance.");
                                        c3aj = new C3AJ();
                                    }
                                    if (fileA0F.exists() && fileA0F.canRead()) {
                                        try {
                                            strA00 = Files.A00(fileA0F, Charsets.UTF_8);
                                        } catch (IOException e2) {
                                            C18960nH.A0Q("MobileLabTestInfo", e2, "Failed to read mobile lab test info.");
                                            strA00 = "{}";
                                        }
                                        c3aj = new C3AJ();
                                        c3aj.A00 = strA00;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A00 = c3aj;
                                    } else {
                                        C18960nH.A0O("MobileLabTestInfo", "File %s does not exist or can not be read", fileA0F.getPath());
                                        c3aj = new C3AJ();
                                        c3aj.A00 = null;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A00 = c3aj;
                                    }
                                }
                            }
                            str = this.A00.A00;
                            if (str != null) {
                                BufferLogger.writeBytesEntry(buffer, 0, 57, BufferLogger.writeBytesEntry(buffer, 0, 56, BufferLogger.writeStandardEntry(buffer, 6, 52, 0L, 0, 8126489, 0, 0L), "PERF_TEST_INFO"), str);
                            }
                        }
                        ((NotificationControls) this.A09.get()).A03(traceContext, false);
                    }
                };
            case 239:
                return new BlackBoxAppStateAwareManager();
            case 240:
                return new NotificationControls();
            case 241:
                return new IoStatsProvider();
            case 242:
                return new C1U2();
            case 243:
                return new C1U6();
            case 244:
                return new C1U9();
            case 245:
                return new C1UI();
            case 246:
                return new C4J0() { // from class: X.1UJ
                    public final C0M4 A00 = new C271918d(132414);

                    @Override // p000X.C4J0
                    public boolean BRF() {
                        return ((C3T9) this.A00.get()).BRF();
                    }

                    @Override // p000X.C4J0
                    public Integer BcG() {
                        C1BN.A0D(FbInjector.A00());
                        if (C18N.A1V(C1DO.A07, C1CO.A08(), 36315477496244037L)) {
                            return C0RG.A01;
                        }
                        this.A00.get();
                        return C0RG.A00;
                    }
                };
            case 247:
                return new C1UK();
            case 248:
                return new InterfaceC93664a3() { // from class: X.1UM
                    public static final String __redex_internal_original_name = "ProfiloUploadMethod";
                    public final C30851Pw A00 = (C30851Pw) C272118f.A01(114698);

                    /* JADX WARN: Type inference failed for: r0v2, types: [X.3Gv] */
                    @Override // p000X.InterfaceC93664a3
                    public /* bridge */ /* synthetic */ C864740u BAG(Object obj2) {
                        File file = (File) obj2;
                        String str = file.getName().contains(".zip") ? "application/zip" : "application/x-gzip";
                        String name = file.getName();
                        ?? r0 = new Object() { // from class: X.3Gv
                        };
                        C46047Loa c46047Loa = new C46047Loa(file, str, name);
                        c46047Loa.A00 = r0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        List listAsList = Arrays.asList(new BasicNameValuePair("type", "loom"), new BasicNameValuePair("device_id", C30851Pw.A00(this.A00).A01));
                        C864240o c864240o = new C864240o(c46047Loa, "file");
                        C864640t c864640t = new C864640t();
                        c864640t.A0D = "profiloUpload";
                        c864640t.A0F = "me/traces";
                        c864640t.A0E = "POST";
                        Integer num = C0RG.A01;
                        c864640t.A06 = num;
                        c864640t.A0I = Arrays.asList(c864240o);
                        c864640t.A0J = listAsList;
                        c864640t.A07 = num;
                        return c864640t.A01();
                    }

                    @Override // p000X.InterfaceC93664a3
                    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj2) {
                        File file = (File) obj2;
                        c867842a.A03();
                        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
                        int i3 = c867842a.A00;
                        boolean z = false;
                        if (i3 == 200 && abstractC38141kxA01.A0e("success") && abstractC38141kxA01.A0G("success").A0f(false)) {
                            z = true;
                        } else {
                            C01Z.A01().A02(file.getName(), Boolean.valueOf(file.exists()), Integer.valueOf(i3), __redex_internal_original_name, "Response code for trace %s (file still exists? - %b): %d");
                        }
                        return Boolean.valueOf(z);
                    }
                };
            case 249:
                return new C1UN();
            case 250:
                return new C1VS();
            case 251:
                return new C1XB();
            case 252:
                return new C1XU();
            case 253:
                return new C32051Xu();
            case 254:
                return new C32061Xv();
            case 255:
                return new C32141Yf();
            case 256:
                return new C32151Yg();
            case 257:
                return new C4G1() { // from class: X.1Yj
                    public static final C28051Cd A00 = (C28051Cd) AbstractC28041Cc.A04.A06("adm/");

                    {
                        EnumC32161Yh enumC32161Yh = EnumC32161Yh.ADM;
                    }

                    @Override // p000X.C4G1
                    public C28051Cd A00() {
                        return A00;
                    }
                };
            case 258:
                return new C4G1() { // from class: X.1Ym
                    public static final C28051Cd A00 = (C28051Cd) AbstractC28041Cc.A04.A06("fbns/");

                    {
                        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FBNS;
                    }

                    @Override // p000X.C4G1
                    public C28051Cd A00() {
                        return A00;
                    }
                };
            case 259:
                return new C4G1() { // from class: X.1Yx
                    public static final C28051Cd A00 = (C28051Cd) AbstractC28041Cc.A04.A06("nna/");

                    {
                        EnumC32161Yh enumC32161Yh = EnumC32161Yh.NNA;
                    }

                    @Override // p000X.C4G1
                    public C28051Cd A00() {
                        return A00;
                    }
                };
            case 261:
                return new C1ZH();
            case 264:
                return new AppStateSyncerProvider();
            case 265:
                return new C33261bZ();
            case 266:
                return new DarkColorScheme();
            case 267:
                return new C33691cT();
            case 268:
                return new C33921d1();
            case 269:
                return new C33971d8();
            case 270:
                return new C33981d9();
            case 271:
                return new C33991dA();
            case 272:
                return new C34311dk();
            case 273:
                return new C34471e0();
            case 274:
                return new C35221fa();
            case 275:
                return new C35231fb();
            case 276:
                return new ActivityTracer();
            case 277:
                return new C35261ff();
            case 278:
                return new C35271fg();
            case 279:
                return new C35971gw(c45u);
            case 280:
                return new C35981gx(c45u);
            case 281:
                return new C36001gz((FbUserSession) obj);
            case 282:
                return new C36151hG();
            case 283:
                return new C36281hV();
            case 284:
                return new C36331ha();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(int i, int i2, final C45U c45u, Object obj) throws Throwable {
        final C0K3 c1im;
        switch (i) {
            case 0:
                return new MobileConfigSessionlessInit();
            case 82:
                return new C1CA();
            case 96:
                return new C1Ej();
            case 105:
                return new MobileConfigInit();
            case 198:
                return new ZeroSDKServiceProvider();
            case 201:
                return new MessengerPerUserMsysMailbox((FbUserSession) obj);
            case 260:
                return new C1Z9();
            case 262:
                return new C1ZL((Context) obj);
            case 263:
                return new C46G(c45u) { // from class: X.1Zh
                    public InterfaceC76673fl A00;
                    public final Context A01;
                    public final FbUserSession A02;
                    public final InterfaceC90234Iy A03;
                    public final C0M4 A04;
                    public final C0M4 A05;
                    public final C0M4 A06;
                    public final C0M4 A07;
                    public final C0M4 A08;
                    public final C0M4 A09;
                    public final C0M4 A0A;
                    public final C0M4 A0B;
                    public final C0M4 A0C;
                    public final C0M4 A0D;
                    public final C0M4 A0E;
                    public final C0M4 A0F;
                    public final C0M4 A0G;
                    public final C0M4 A0H;
                    public final C0M4 A0I;
                    public final C0M4 A0J;
                    public final C0M4 A0K;
                    public final C0M4 A0L;
                    public final C0M4 A0M;
                    public final C0M4 A0N;
                    public final C0M4 A0O;
                    public final C0M4 A0P;
                    public final C0M4 A0Q;
                    public final C0M4 A0R;
                    public final C0M4 A0S;
                    public final C0M4 A0T;
                    public final C0M4 A0U;
                    public final C0M4 A0V;
                    public final C0M4 A0W;
                    public final C0M4 A0X;
                    public final C0M4 A0Y;
                    public final C0M4 A0Z;
                    public final C0M4 A0a;
                    public final C0M4 A0b;
                    public final C0M4 A0c;

                    {
                        Context context = (Context) AbstractC272018e.A08(null, null, 66026);
                        this.A01 = context;
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, null, 65552);
                        this.A03 = interfaceC90234Iy;
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        this.A02 = fbUserSessionA06;
                        this.A0C = new C271818c(67647);
                        this.A0b = new C271818c(98443);
                        this.A0a = new C271818c(66254);
                        this.A06 = new C271918d((InterfaceC76673fl) null, 66277);
                        this.A0Y = new C271818c(131189);
                        this.A08 = new C271918d((InterfaceC76673fl) null, 67670);
                        this.A0B = new C271818c(65725);
                        this.A0c = new C271818c(67702);
                        this.A0K = new C271818c(67703);
                        this.A0N = new C271818c(147538);
                        Integer num = C1C7.A00;
                        this.A0S = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA06, 67339);
                        this.A0F = new C271818c(67861);
                        this.A0O = new C271818c(65766);
                        this.A0T = new C271918d((InterfaceC76673fl) null, 68350);
                        this.A0L = new C271818c(68924);
                        this.A0X = new C271818c(66195);
                        this.A0Z = new C271818c(65580);
                        this.A0W = new C27801Bb(context, 114726);
                        this.A07 = new C271818c(16719);
                        this.A0D = new C271818c(32886);
                        this.A0P = new C271818c(16721);
                        this.A0U = new C271818c(16722);
                        this.A0G = new C271918d((InterfaceC76673fl) null, 98523);
                        this.A05 = new C271818c(16698);
                        this.A0H = new C271918d((InterfaceC76673fl) null, 16699);
                        this.A0R = new C271818c(16653);
                        this.A0I = new C271818c(16464);
                        this.A0J = new C271818c(16712);
                        this.A0E = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA06, 16724);
                        this.A0A = new C271818c(16651);
                        this.A0Q = new C271818c(4);
                        this.A0M = new C271818c(16701);
                        this.A0V = new C271818c(32888);
                        this.A09 = new C271918d((InterfaceC76673fl) null, 66874);
                        this.A04 = new C271918d((InterfaceC76673fl) null, 65885);
                        this.A00 = c45u.BBz();
                    }

                    public static final Integer A00(Intent intent) {
                        Set<String> categories = intent.getCategories();
                        return (categories == null || !categories.contains("android.intent.category.LAUNCHER")) ? intent.getBooleanExtra("from_notification", false) ? C0RG.A0C : intent.getBooleanExtra("is_from_fb4a", false) ? C0RG.A0N : C0RG.A00 : C0RG.A01;
                    }

                    @Override // p000X.C49N
                    public void AUc(Activity activity) {
                        C41461ri c41461ri = (C41461ri) this.A0H.get();
                        if (!c41461ri.A00) {
                            ((C41471rj) c41461ri.A01.get()).A00(activity.getClass());
                            c41461ri.A00 = true;
                        }
                        ((C1HN) this.A04.get()).A00(1);
                    }

                    @Override // p000X.C4GX
                    public int B7X() {
                        return 1;
                    }

                    @Override // p000X.C49N
                    public void Bni() {
                        this.A04.get();
                    }

                    @Override // p000X.C4GX
                    public void Bnp(final Activity activity) throws Throwable {
                        int i3;
                        C273418w c273418w;
                        View viewFindViewById;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onActivityCreate[TTSTListener.onActivityCreate]", 369531202);
                        try {
                            final C41401rU c41401rU = (C41401rU) this.A0a.get();
                            C24750yX.A0G(activity, 0);
                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                            C24750yX.A0C(contextA00);
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                            FbUserSession fbUserSession = C19p.A07;
                            C1BN.A06(interfaceC90234Iy);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156876097068925L) && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                                final View rootView = viewFindViewById.getRootView();
                                C24750yX.A0F(rootView);
                                rootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.2y8
                                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                    public void onGlobalLayout() {
                                        rootView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                        C41401rU c41401rU2 = c41401rU;
                                        ((Handler) C273418w.A0D(c41401rU2.A01)).postAtFrontOfQueue((Runnable) c41401rU2.A00.get());
                                    }
                                });
                            }
                            C02M.A00(-469645827);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onActivityCreate[MessengerAuthenticatedActivityHelper.onActivityCreate]", -31109326);
                            try {
                                final C33641cN c33641cN = (C33641cN) ((C33621cL) this.A0T.get()).A00.A00.get();
                                if (!(activity instanceof InterfaceC33671cR)) {
                                    final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) C273318u.A05(c33641cN.A08, 65552));
                                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340387572814680L)) {
                                        c33641cN.A0N.set(true);
                                        c273418w = c33641cN.A0J;
                                    } else {
                                        c273418w = c33641cN.A0G;
                                    }
                                    ((ExecutorService) c273418w.A00.get()).execute(new Runnable() { // from class: X.1rW
                                        public static final String __redex_internal_original_name = "AuthenticationHelper$onActivityCreate$1";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            IntentFilter intentFilter = new IntentFilter();
                                            intentFilter.addAction("com.facebook.orca.login.AuthStateMachineMonitor.LOGOUT_COMPLETE");
                                            final C33641cN c33641cN2 = c33641cN;
                                            final Activity activity2 = activity;
                                            C41581ru c41581ru = new C41581ru(activity2, intentFilter, c33641cN2);
                                            Set set = C33641cN.A0P;
                                            c33641cN2.A05 = c41581ru;
                                            c41581ru.A00();
                                            C0M4 c0m4 = c33641cN2.A0D.A00;
                                            C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c0m4.get()));
                                            final FbUserSession fbUserSession2 = fbUserSessionA06;
                                            final int i4 = 0;
                                            c1Dq.A05(new InterfaceC09450Kv(activity2, c33641cN2, fbUserSession2, i4) { // from class: X.2sS

                                                /* renamed from: $t */
                                                public final int f178$t;
                                                public final Object A00;
                                                public final Object A01;
                                                public final Object A02;

                                                {
                                                    this.f178$t = i4;
                                                    this.A02 = c33641cN2;
                                                    this.A01 = fbUserSession2;
                                                    this.A00 = activity2;
                                                }

                                                @Override // p000X.InterfaceC09450Kv
                                                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                                    int iA00;
                                                    int i5;
                                                    switch (this.f178$t) {
                                                        case 0:
                                                            iA00 = C0D8.A00(1685833050);
                                                            C24750yX.A0G(intent, 1);
                                                            C33641cN c33641cN3 = (C33641cN) this.A02;
                                                            Set set2 = C33641cN.A0P;
                                                            if (!c33641cN3.A0N.get()) {
                                                                i5 = 1640164807;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                                                                DBLFacebookCredentials dBLFacebookCredentialsCsg = ((InterfaceC76423fI) C273418w.A0D(c33641cN3.A0E)).Csg(c33641cN3.A07);
                                                                if (dBLFacebookCredentialsCsg != null && C18O.A1Y(dBLFacebookCredentialsCsg.mIsPrimaryTestUser, true)) {
                                                                    i5 = 1928423643;
                                                                    break;
                                                                } else {
                                                                    Activity activity3 = (Activity) this.A00;
                                                                    new C3D7();
                                                                    intent.getStringExtra("SVR_RESULT");
                                                                    C33641cN.A01(activity3, c33641cN3, fbUserSession3, "ACTION_MQTT_NO_AUTH", 1);
                                                                    i5 = 1136004338;
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 1:
                                                            iA00 = C0D8.A00(1289829255);
                                                            C33641cN c33641cN4 = (C33641cN) this.A02;
                                                            Set set3 = C33641cN.A0P;
                                                            if (!c33641cN4.A0N.get()) {
                                                                i5 = 1718649823;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                                                                Activity activity4 = (Activity) this.A00;
                                                                new C3D7();
                                                                C33641cN.A01(activity4, c33641cN4, fbUserSession4, BlueServiceOperationFactory.BLUESERVICE_NO_AUTH, 1);
                                                                i5 = -213514821;
                                                                break;
                                                            }
                                                        default:
                                                            iA00 = C0D8.A00(-1125479419);
                                                            C33641cN c33641cN5 = (C33641cN) this.A02;
                                                            Set set4 = C33641cN.A0P;
                                                            if (!c33641cN5.A0N.get()) {
                                                                i5 = -541827770;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession5 = (FbUserSession) this.A01;
                                                                Activity activity5 = (Activity) this.A00;
                                                                new C3D7();
                                                                C33641cN.A01(activity5, c33641cN5, fbUserSession5, "TIGON_RESPONSE_NO_AUTH", 1);
                                                                i5 = -546561910;
                                                                break;
                                                            }
                                                    }
                                                    C0D8.A01(i5, iA00);
                                                }
                                            }, "ACTION_MQTT_NO_AUTH");
                                            C28301Dr c28301DrA02 = c1Dq.A02();
                                            c33641cN2.A03 = c28301DrA02;
                                            c28301DrA02.Cm1();
                                            C1Dq c1Dq2 = new C1Dq((C4DX) ((C49Y) c0m4.get()));
                                            final int i5 = 1;
                                            c1Dq2.A05(new InterfaceC09450Kv(activity2, c33641cN2, fbUserSession2, i5) { // from class: X.2sS

                                                /* renamed from: $t */
                                                public final int f178$t;
                                                public final Object A00;
                                                public final Object A01;
                                                public final Object A02;

                                                {
                                                    this.f178$t = i5;
                                                    this.A02 = c33641cN2;
                                                    this.A01 = fbUserSession2;
                                                    this.A00 = activity2;
                                                }

                                                @Override // p000X.InterfaceC09450Kv
                                                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                                    int iA00;
                                                    int i52;
                                                    switch (this.f178$t) {
                                                        case 0:
                                                            iA00 = C0D8.A00(1685833050);
                                                            C24750yX.A0G(intent, 1);
                                                            C33641cN c33641cN3 = (C33641cN) this.A02;
                                                            Set set2 = C33641cN.A0P;
                                                            if (!c33641cN3.A0N.get()) {
                                                                i52 = 1640164807;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                                                                DBLFacebookCredentials dBLFacebookCredentialsCsg = ((InterfaceC76423fI) C273418w.A0D(c33641cN3.A0E)).Csg(c33641cN3.A07);
                                                                if (dBLFacebookCredentialsCsg != null && C18O.A1Y(dBLFacebookCredentialsCsg.mIsPrimaryTestUser, true)) {
                                                                    i52 = 1928423643;
                                                                    break;
                                                                } else {
                                                                    Activity activity3 = (Activity) this.A00;
                                                                    new C3D7();
                                                                    intent.getStringExtra("SVR_RESULT");
                                                                    C33641cN.A01(activity3, c33641cN3, fbUserSession3, "ACTION_MQTT_NO_AUTH", 1);
                                                                    i52 = 1136004338;
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 1:
                                                            iA00 = C0D8.A00(1289829255);
                                                            C33641cN c33641cN4 = (C33641cN) this.A02;
                                                            Set set3 = C33641cN.A0P;
                                                            if (!c33641cN4.A0N.get()) {
                                                                i52 = 1718649823;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                                                                Activity activity4 = (Activity) this.A00;
                                                                new C3D7();
                                                                C33641cN.A01(activity4, c33641cN4, fbUserSession4, BlueServiceOperationFactory.BLUESERVICE_NO_AUTH, 1);
                                                                i52 = -213514821;
                                                                break;
                                                            }
                                                        default:
                                                            iA00 = C0D8.A00(-1125479419);
                                                            C33641cN c33641cN5 = (C33641cN) this.A02;
                                                            Set set4 = C33641cN.A0P;
                                                            if (!c33641cN5.A0N.get()) {
                                                                i52 = -541827770;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession5 = (FbUserSession) this.A01;
                                                                Activity activity5 = (Activity) this.A00;
                                                                new C3D7();
                                                                C33641cN.A01(activity5, c33641cN5, fbUserSession5, "TIGON_RESPONSE_NO_AUTH", 1);
                                                                i52 = -546561910;
                                                                break;
                                                            }
                                                    }
                                                    C0D8.A01(i52, iA00);
                                                }
                                            }, BlueServiceOperationFactory.BLUESERVICE_NO_AUTH);
                                            C28301Dr c28301DrA022 = c1Dq2.A02();
                                            c33641cN2.A01 = c28301DrA022;
                                            c28301DrA022.Cm1();
                                            C1Dq c1Dq3 = new C1Dq((C4DX) ((C49Y) c0m4.get()));
                                            final int i6 = 2;
                                            c1Dq3.A05(new InterfaceC09450Kv(activity2, c33641cN2, fbUserSession2, i6) { // from class: X.2sS

                                                /* renamed from: $t */
                                                public final int f178$t;
                                                public final Object A00;
                                                public final Object A01;
                                                public final Object A02;

                                                {
                                                    this.f178$t = i6;
                                                    this.A02 = c33641cN2;
                                                    this.A01 = fbUserSession2;
                                                    this.A00 = activity2;
                                                }

                                                @Override // p000X.InterfaceC09450Kv
                                                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                                                    int iA00;
                                                    int i52;
                                                    switch (this.f178$t) {
                                                        case 0:
                                                            iA00 = C0D8.A00(1685833050);
                                                            C24750yX.A0G(intent, 1);
                                                            C33641cN c33641cN3 = (C33641cN) this.A02;
                                                            Set set2 = C33641cN.A0P;
                                                            if (!c33641cN3.A0N.get()) {
                                                                i52 = 1640164807;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                                                                DBLFacebookCredentials dBLFacebookCredentialsCsg = ((InterfaceC76423fI) C273418w.A0D(c33641cN3.A0E)).Csg(c33641cN3.A07);
                                                                if (dBLFacebookCredentialsCsg != null && C18O.A1Y(dBLFacebookCredentialsCsg.mIsPrimaryTestUser, true)) {
                                                                    i52 = 1928423643;
                                                                    break;
                                                                } else {
                                                                    Activity activity3 = (Activity) this.A00;
                                                                    new C3D7();
                                                                    intent.getStringExtra("SVR_RESULT");
                                                                    C33641cN.A01(activity3, c33641cN3, fbUserSession3, "ACTION_MQTT_NO_AUTH", 1);
                                                                    i52 = 1136004338;
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 1:
                                                            iA00 = C0D8.A00(1289829255);
                                                            C33641cN c33641cN4 = (C33641cN) this.A02;
                                                            Set set3 = C33641cN.A0P;
                                                            if (!c33641cN4.A0N.get()) {
                                                                i52 = 1718649823;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                                                                Activity activity4 = (Activity) this.A00;
                                                                new C3D7();
                                                                C33641cN.A01(activity4, c33641cN4, fbUserSession4, BlueServiceOperationFactory.BLUESERVICE_NO_AUTH, 1);
                                                                i52 = -213514821;
                                                                break;
                                                            }
                                                        default:
                                                            iA00 = C0D8.A00(-1125479419);
                                                            C33641cN c33641cN5 = (C33641cN) this.A02;
                                                            Set set4 = C33641cN.A0P;
                                                            if (!c33641cN5.A0N.get()) {
                                                                i52 = -541827770;
                                                                break;
                                                            } else {
                                                                FbUserSession fbUserSession5 = (FbUserSession) this.A01;
                                                                Activity activity5 = (Activity) this.A00;
                                                                new C3D7();
                                                                C33641cN.A01(activity5, c33641cN5, fbUserSession5, "TIGON_RESPONSE_NO_AUTH", 1);
                                                                i52 = -546561910;
                                                                break;
                                                            }
                                                    }
                                                    C0D8.A01(i52, iA00);
                                                }
                                            }, "TIGON_RESPONSE_NO_AUTH");
                                            C28301Dr c28301DrA023 = c1Dq3.A02();
                                            c33641cN2.A04 = c28301DrA023;
                                            c28301DrA023.Cm1();
                                            C1Dq c1Dq4 = new C1Dq((C4DX) ((C49Y) c0m4.get()));
                                            c1Dq4.A05(new C63292tg(c33641cN2, 0), "com.facebook.auth.activity.DISMiSS_REAUTH_DIALOG");
                                            C28301Dr c28301DrA024 = c1Dq4.A02();
                                            c33641cN2.A02 = c28301DrA024;
                                            c28301DrA024.Cm1();
                                        }
                                    });
                                }
                                C02M.A00(-799217774);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onActivityCreate[ActivityStackManager.onActivityCreate]", 1440329456);
                                try {
                                    ((ActivityStackManager) this.A05.get()).A01();
                                    C02M.A00(-1271050570);
                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onActivityCreate[ChoreographedActivityListener.onActivityCreate]", 1200752557);
                                    try {
                                        C41461ri c41461ri = (C41461ri) this.A0H.get();
                                        if (!c41461ri.A00) {
                                            ((C41471rj) c41461ri.A01.get()).A00(activity.getClass());
                                            c41461ri.A00 = true;
                                        }
                                        C02M.A00(-517739229);
                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onActivityCreate[FirstFrameTracker.onActivityCreate]", -480818568);
                                    } catch (Throwable th) {
                                        th = th;
                                        i3 = -449750453;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i3 = 1108324423;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                i3 = -27972535;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i3 = -338706931;
                        }
                        try {
                            C41481rk c41481rk = (C41481rk) this.A0M.get();
                            C0M4 c0m4 = c41481rk.A01;
                            ((LightweightQuickPerformanceLogger) c0m4.get()).markerStart(44826634);
                            if (((LightweightQuickPerformanceLogger) c0m4.get()).isMarkerOn(44826634, true)) {
                                View viewFindViewById2 = activity.findViewById(R.id.content);
                                if (viewFindViewById2 != null) {
                                    C41481rk.A00(viewFindViewById2, c41481rk, c41481rk.A02);
                                } else {
                                    C18N.A0U(c0m4).markerEnd(44826634, (short) 4);
                                }
                            }
                            C02M.A00(-751631403);
                            ((C1HN) this.A04.get()).A00(5);
                        } catch (Throwable th5) {
                            th = th5;
                            i3 = 548781353;
                            C02M.A00(i3);
                            throw th;
                        }
                    }

                    @Override // p000X.C46G
                    public void Bo2(Activity activity, Intent intent, int i3, int i4) {
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onActivityResult[CheckpointActivityListener.onActivityResult]", 760807591);
                        try {
                            this.A0G.get();
                            C02M.A00(895435004);
                            ((C1HN) this.A04.get()).A00(1);
                        } catch (Throwable th) {
                            C02M.A00(-51363606);
                            throw th;
                        }
                    }

                    @Override // p000X.C49N
                    public void BpU() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void Bph(Activity activity, Fragment fragment) throws Throwable {
                        int i3;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onAttachFragment[MemoryLeakListener.onAttachFragment]", -1578514063);
                        try {
                            C33971d8 c33971d8 = (C33971d8) this.A0R.get();
                            if (!((C33981d9) c33971d8.A06.get()).A01()) {
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                                FbUserSession fbUserSession = C19p.A07;
                                C1BN.A06(interfaceC90234Iy);
                                C33971d8.A06(fragment, c33971d8);
                            }
                            C02M.A00(1183661988);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onAttachFragment[IncomingIntentLifetimeActivityListener.onAttachFragment]", 82836372);
                            try {
                                AnonymousClass098 anonymousClass098 = (AnonymousClass098) this.A0Q.get();
                                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                                FbUserSession fbUserSession2 = C19p.A07;
                                C1BN.A06(interfaceC90234Iy2);
                                ActivityIntentSwitchOffDI activityIntentSwitchOffDI = anonymousClass098.A01;
                                C17I c17i = ((AnonymousClass114) activityIntentSwitchOffDI).A00;
                                if (c17i != null && c17i.D7X()) {
                                    for (C09C c09c : c17i.AiG()) {
                                        Pattern pattern = c09c.A03;
                                        if (pattern == null || C18O.A1V(AnonymousClass001.A0Y(fragment), pattern)) {
                                            activityIntentSwitchOffDI.A06(activity, activity.getIntent());
                                            break;
                                        }
                                    }
                                }
                                C02M.A00(1754980348);
                                ((C1HN) this.A04.get()).A00(2);
                            } catch (Throwable th) {
                                th = th;
                                i3 = 170034085;
                                C02M.A00(i3);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i3 = -348382610;
                        }
                    }

                    @Override // p000X.C49N
                    public boolean Bqs(Activity activity) {
                        this.A0S.get();
                        final C24P c24p = (C24P) this.A07.get();
                        final FbUserSession fbUserSessionA04 = C1BN.A04(activity);
                        if (C18N.A1X(C1CO.A08(), 36323938583008156L)) {
                            ((C4C8) c24p.A01.get()).Chn(new Runnable() { // from class: X.5GV
                                public static final String __redex_internal_original_name = "AnalyticsActivityListener$3";

                                @Override // java.lang.Runnable
                                public void run() {
                                    C24P.A01(c24p, fbUserSessionA04);
                                }
                            });
                        } else {
                            C24P.A01(c24p, fbUserSessionA04);
                        }
                        C24U c24u = (C24U) ((C24T) this.A0U.get()).A00.get();
                        ((C1CI) c24u.A01.get()).A01();
                        ((C48432Bk) c24u.A00.get()).A01.A07("tap_back_button", "click_point");
                        ((C1HN) this.A04.get()).A00(3);
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:112:0x0306 A[PHI: r13
                      0x0306: PHI (r13v17 java.lang.String) = (r13v15 java.lang.String), (r13v19 java.lang.String) binds: [B:109:0x0301, B:111:0x0304] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:127:0x0371 A[Catch: all -> 0x072f, TryCatch #6 {all -> 0x072f, blocks: (B:36:0x0118, B:38:0x0147, B:41:0x015f, B:45:0x017c, B:49:0x0186, B:51:0x018c, B:171:0x059a, B:172:0x059b, B:173:0x059c, B:175:0x05b1, B:176:0x05b5, B:53:0x0193, B:55:0x01d5, B:58:0x01dd, B:60:0x01e8, B:62:0x01ee, B:64:0x01f4, B:65:0x0201, B:67:0x020b, B:69:0x0211, B:71:0x0217, B:72:0x021c, B:74:0x0226, B:76:0x022c, B:78:0x0232, B:79:0x0237, B:81:0x0246, B:82:0x0250, B:84:0x0260, B:85:0x026a, B:87:0x0277, B:89:0x027d, B:92:0x0287, B:94:0x028f, B:95:0x0295, B:98:0x0299, B:99:0x029a, B:101:0x02ae, B:103:0x02bc, B:105:0x02c7, B:106:0x02d0, B:108:0x02f7, B:116:0x030d, B:117:0x0316, B:119:0x0321, B:120:0x0328, B:169:0x0583, B:121:0x032b, B:123:0x0346, B:125:0x0356, B:127:0x0371, B:129:0x038e, B:131:0x03a6, B:132:0x03aa, B:166:0x0575, B:133:0x03ee, B:135:0x0409, B:137:0x041a, B:139:0x0432, B:140:0x0436, B:168:0x057f, B:141:0x0445, B:151:0x0537, B:153:0x053d, B:155:0x0543, B:157:0x0549, B:162:0x0554, B:159:0x054f, B:164:0x0564, B:170:0x0584, B:147:0x0475, B:149:0x04c0, B:167:0x057a, B:144:0x0465, B:40:0x0150), top: B:226:0x0118 }] */
                    /* JADX WARN: Removed duplicated region for block: B:135:0x0409 A[Catch: all -> 0x072f, TryCatch #6 {all -> 0x072f, blocks: (B:36:0x0118, B:38:0x0147, B:41:0x015f, B:45:0x017c, B:49:0x0186, B:51:0x018c, B:171:0x059a, B:172:0x059b, B:173:0x059c, B:175:0x05b1, B:176:0x05b5, B:53:0x0193, B:55:0x01d5, B:58:0x01dd, B:60:0x01e8, B:62:0x01ee, B:64:0x01f4, B:65:0x0201, B:67:0x020b, B:69:0x0211, B:71:0x0217, B:72:0x021c, B:74:0x0226, B:76:0x022c, B:78:0x0232, B:79:0x0237, B:81:0x0246, B:82:0x0250, B:84:0x0260, B:85:0x026a, B:87:0x0277, B:89:0x027d, B:92:0x0287, B:94:0x028f, B:95:0x0295, B:98:0x0299, B:99:0x029a, B:101:0x02ae, B:103:0x02bc, B:105:0x02c7, B:106:0x02d0, B:108:0x02f7, B:116:0x030d, B:117:0x0316, B:119:0x0321, B:120:0x0328, B:169:0x0583, B:121:0x032b, B:123:0x0346, B:125:0x0356, B:127:0x0371, B:129:0x038e, B:131:0x03a6, B:132:0x03aa, B:166:0x0575, B:133:0x03ee, B:135:0x0409, B:137:0x041a, B:139:0x0432, B:140:0x0436, B:168:0x057f, B:141:0x0445, B:151:0x0537, B:153:0x053d, B:155:0x0543, B:157:0x0549, B:162:0x0554, B:159:0x054f, B:164:0x0564, B:170:0x0584, B:147:0x0475, B:149:0x04c0, B:167:0x057a, B:144:0x0465, B:40:0x0150), top: B:226:0x0118 }] */
                    /* JADX WARN: Removed duplicated region for block: B:147:0x0475 A[Catch: all -> 0x072f, TryCatch #6 {all -> 0x072f, blocks: (B:36:0x0118, B:38:0x0147, B:41:0x015f, B:45:0x017c, B:49:0x0186, B:51:0x018c, B:171:0x059a, B:172:0x059b, B:173:0x059c, B:175:0x05b1, B:176:0x05b5, B:53:0x0193, B:55:0x01d5, B:58:0x01dd, B:60:0x01e8, B:62:0x01ee, B:64:0x01f4, B:65:0x0201, B:67:0x020b, B:69:0x0211, B:71:0x0217, B:72:0x021c, B:74:0x0226, B:76:0x022c, B:78:0x0232, B:79:0x0237, B:81:0x0246, B:82:0x0250, B:84:0x0260, B:85:0x026a, B:87:0x0277, B:89:0x027d, B:92:0x0287, B:94:0x028f, B:95:0x0295, B:98:0x0299, B:99:0x029a, B:101:0x02ae, B:103:0x02bc, B:105:0x02c7, B:106:0x02d0, B:108:0x02f7, B:116:0x030d, B:117:0x0316, B:119:0x0321, B:120:0x0328, B:169:0x0583, B:121:0x032b, B:123:0x0346, B:125:0x0356, B:127:0x0371, B:129:0x038e, B:131:0x03a6, B:132:0x03aa, B:166:0x0575, B:133:0x03ee, B:135:0x0409, B:137:0x041a, B:139:0x0432, B:140:0x0436, B:168:0x057f, B:141:0x0445, B:151:0x0537, B:153:0x053d, B:155:0x0543, B:157:0x0549, B:162:0x0554, B:159:0x054f, B:164:0x0564, B:170:0x0584, B:147:0x0475, B:149:0x04c0, B:167:0x057a, B:144:0x0465, B:40:0x0150), top: B:226:0x0118 }] */
                    /* JADX WARN: Removed duplicated region for block: B:164:0x0564 A[Catch: all -> 0x072f, TryCatch #6 {all -> 0x072f, blocks: (B:36:0x0118, B:38:0x0147, B:41:0x015f, B:45:0x017c, B:49:0x0186, B:51:0x018c, B:171:0x059a, B:172:0x059b, B:173:0x059c, B:175:0x05b1, B:176:0x05b5, B:53:0x0193, B:55:0x01d5, B:58:0x01dd, B:60:0x01e8, B:62:0x01ee, B:64:0x01f4, B:65:0x0201, B:67:0x020b, B:69:0x0211, B:71:0x0217, B:72:0x021c, B:74:0x0226, B:76:0x022c, B:78:0x0232, B:79:0x0237, B:81:0x0246, B:82:0x0250, B:84:0x0260, B:85:0x026a, B:87:0x0277, B:89:0x027d, B:92:0x0287, B:94:0x028f, B:95:0x0295, B:98:0x0299, B:99:0x029a, B:101:0x02ae, B:103:0x02bc, B:105:0x02c7, B:106:0x02d0, B:108:0x02f7, B:116:0x030d, B:117:0x0316, B:119:0x0321, B:120:0x0328, B:169:0x0583, B:121:0x032b, B:123:0x0346, B:125:0x0356, B:127:0x0371, B:129:0x038e, B:131:0x03a6, B:132:0x03aa, B:166:0x0575, B:133:0x03ee, B:135:0x0409, B:137:0x041a, B:139:0x0432, B:140:0x0436, B:168:0x057f, B:141:0x0445, B:151:0x0537, B:153:0x053d, B:155:0x0543, B:157:0x0549, B:162:0x0554, B:159:0x054f, B:164:0x0564, B:170:0x0584, B:147:0x0475, B:149:0x04c0, B:167:0x057a, B:144:0x0465, B:40:0x0150), top: B:226:0x0118 }] */
                    /* JADX WARN: Removed duplicated region for block: B:172:0x059b A[Catch: all -> 0x072f, DONT_GENERATE, TryCatch #6 {all -> 0x072f, blocks: (B:36:0x0118, B:38:0x0147, B:41:0x015f, B:45:0x017c, B:49:0x0186, B:51:0x018c, B:171:0x059a, B:172:0x059b, B:173:0x059c, B:175:0x05b1, B:176:0x05b5, B:53:0x0193, B:55:0x01d5, B:58:0x01dd, B:60:0x01e8, B:62:0x01ee, B:64:0x01f4, B:65:0x0201, B:67:0x020b, B:69:0x0211, B:71:0x0217, B:72:0x021c, B:74:0x0226, B:76:0x022c, B:78:0x0232, B:79:0x0237, B:81:0x0246, B:82:0x0250, B:84:0x0260, B:85:0x026a, B:87:0x0277, B:89:0x027d, B:92:0x0287, B:94:0x028f, B:95:0x0295, B:98:0x0299, B:99:0x029a, B:101:0x02ae, B:103:0x02bc, B:105:0x02c7, B:106:0x02d0, B:108:0x02f7, B:116:0x030d, B:117:0x0316, B:119:0x0321, B:120:0x0328, B:169:0x0583, B:121:0x032b, B:123:0x0346, B:125:0x0356, B:127:0x0371, B:129:0x038e, B:131:0x03a6, B:132:0x03aa, B:166:0x0575, B:133:0x03ee, B:135:0x0409, B:137:0x041a, B:139:0x0432, B:140:0x0436, B:168:0x057f, B:141:0x0445, B:151:0x0537, B:153:0x053d, B:155:0x0543, B:157:0x0549, B:162:0x0554, B:159:0x054f, B:164:0x0564, B:170:0x0584, B:147:0x0475, B:149:0x04c0, B:167:0x057a, B:144:0x0465, B:40:0x0150), top: B:226:0x0118 }] */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x0150 A[Catch: all -> 0x072f, TryCatch #6 {all -> 0x072f, blocks: (B:36:0x0118, B:38:0x0147, B:41:0x015f, B:45:0x017c, B:49:0x0186, B:51:0x018c, B:171:0x059a, B:172:0x059b, B:173:0x059c, B:175:0x05b1, B:176:0x05b5, B:53:0x0193, B:55:0x01d5, B:58:0x01dd, B:60:0x01e8, B:62:0x01ee, B:64:0x01f4, B:65:0x0201, B:67:0x020b, B:69:0x0211, B:71:0x0217, B:72:0x021c, B:74:0x0226, B:76:0x022c, B:78:0x0232, B:79:0x0237, B:81:0x0246, B:82:0x0250, B:84:0x0260, B:85:0x026a, B:87:0x0277, B:89:0x027d, B:92:0x0287, B:94:0x028f, B:95:0x0295, B:98:0x0299, B:99:0x029a, B:101:0x02ae, B:103:0x02bc, B:105:0x02c7, B:106:0x02d0, B:108:0x02f7, B:116:0x030d, B:117:0x0316, B:119:0x0321, B:120:0x0328, B:169:0x0583, B:121:0x032b, B:123:0x0346, B:125:0x0356, B:127:0x0371, B:129:0x038e, B:131:0x03a6, B:132:0x03aa, B:166:0x0575, B:133:0x03ee, B:135:0x0409, B:137:0x041a, B:139:0x0432, B:140:0x0436, B:168:0x057f, B:141:0x0445, B:151:0x0537, B:153:0x053d, B:155:0x0543, B:157:0x0549, B:162:0x0554, B:159:0x054f, B:164:0x0564, B:170:0x0584, B:147:0x0475, B:149:0x04c0, B:167:0x057a, B:144:0x0465, B:40:0x0150), top: B:226:0x0118 }] */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0193 A[Catch: all -> 0x072f, TryCatch #6 {all -> 0x072f, blocks: (B:36:0x0118, B:38:0x0147, B:41:0x015f, B:45:0x017c, B:49:0x0186, B:51:0x018c, B:171:0x059a, B:172:0x059b, B:173:0x059c, B:175:0x05b1, B:176:0x05b5, B:53:0x0193, B:55:0x01d5, B:58:0x01dd, B:60:0x01e8, B:62:0x01ee, B:64:0x01f4, B:65:0x0201, B:67:0x020b, B:69:0x0211, B:71:0x0217, B:72:0x021c, B:74:0x0226, B:76:0x022c, B:78:0x0232, B:79:0x0237, B:81:0x0246, B:82:0x0250, B:84:0x0260, B:85:0x026a, B:87:0x0277, B:89:0x027d, B:92:0x0287, B:94:0x028f, B:95:0x0295, B:98:0x0299, B:99:0x029a, B:101:0x02ae, B:103:0x02bc, B:105:0x02c7, B:106:0x02d0, B:108:0x02f7, B:116:0x030d, B:117:0x0316, B:119:0x0321, B:120:0x0328, B:169:0x0583, B:121:0x032b, B:123:0x0346, B:125:0x0356, B:127:0x0371, B:129:0x038e, B:131:0x03a6, B:132:0x03aa, B:166:0x0575, B:133:0x03ee, B:135:0x0409, B:137:0x041a, B:139:0x0432, B:140:0x0436, B:168:0x057f, B:141:0x0445, B:151:0x0537, B:153:0x053d, B:155:0x0543, B:157:0x0549, B:162:0x0554, B:159:0x054f, B:164:0x0564, B:170:0x0584, B:147:0x0475, B:149:0x04c0, B:167:0x057a, B:144:0x0465, B:40:0x0150), top: B:226:0x0118 }] */
                    @Override // p000X.C49N
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void BrL(Activity activity) throws Throwable {
                        int i3;
                        String action;
                        C1WP c1wp;
                        C1WQ c1wq;
                        C1RX c1rx;
                        Set<String> categories;
                        String scheme;
                        String authority;
                        Set<String> categories2;
                        String str;
                        Intent intent;
                        Intent intent2;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeActivityCreate[ActivityViewerContextListener.onBeforeActivityCreate]", -976815637);
                        try {
                            this.A06.get();
                            C24750yX.A0G(activity, 0);
                            try {
                                ViewerContext viewerContext = (ViewerContext) activity.getIntent().getParcelableExtra("com.facebook.orca.auth.OVERRIDDEN_VIEWER_CONTEXT");
                                if (viewerContext != null) {
                                    ((InterfaceC90234Iy) C18N.A0n(activity, 65552)).D2S(viewerContext);
                                }
                            } catch (RuntimeException e) {
                                activity.getApplicationContext();
                                C18O.A0D().softReport("ViewerContextManagerImpl", StringFormatUtil.formatStrLocaleSafe(AbstractC76793hO.A00(294), e.toString()), e);
                            }
                            C02M.A00(673710212);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeActivityCreate[AppFalseRelaunchActivityListener.onBeforeActivityCreate]", 1209648874);
                            try {
                                C40901qZ c40901qZ = (C40901qZ) this.A08.get();
                                Class<?> cls = activity.getClass();
                                if (InterfaceC83553uI.class.isAssignableFrom(cls) && !activity.isTaskRoot() && (intent2 = activity.getIntent()) != null && !intent2.getBooleanExtra("com.facebook.fromSplashScreen", false) && intent2.hasCategory("android.intent.category.LAUNCHER") && AnonymousClass001.A1W("android.intent.action.MAIN", intent2)) {
                                    C18960nH.A03(C40901qZ.class, AbstractC10760Rg.A0Z(cls.getSimpleName(), " is not the root. Finishing activity instead of launching."));
                                    activity.finish();
                                    C35291fi c35291fi = c40901qZ.A00;
                                    if (C66192z9.A00 == null) {
                                        synchronized (C66192z9.class) {
                                            if (C66192z9.A00 == null) {
                                                C66192z9.A00 = new C66192z9(c35291fi);
                                            }
                                        }
                                    }
                                    C66192z9 c66192z9 = C66192z9.A00;
                                    Intent intent3 = activity.getIntent();
                                    C2R7 c2r7 = new C2R7("app_false_relaunch_finish");
                                    c2r7.A0E("pigeon_reserved_keyword_module", "app_false_relaunch");
                                    c2r7.A0A(activity.getCallingActivity(), "calling_activity");
                                    c2r7.A0A(intent3.getComponent(), "intent_component");
                                    c2r7.A0C("intent_flags", intent3.getFlags());
                                    c2r7.A0A(intent3.getData(), "intent_data");
                                    c2r7.A0A(intent3.getExtras(), AbstractC76793hO.A00(72));
                                    c66192z9.A03(c2r7);
                                }
                                C02M.A00(-222727337);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeActivityCreate[MessagingLoggerActivityListener.onBeforeActivityCreate]", -171829033);
                                try {
                                    C40911qa c40911qa = (C40911qa) this.A0S.get();
                                    C40921qb c40921qb = c40911qa.A01;
                                    FbUserSession fbUserSession = c40911qa.A00;
                                    C0Js c0Js = c40921qb.A04;
                                    long jNow = c0Js.now();
                                    C14370dU c14370dU = new C14370dU();
                                    c14370dU.AVm();
                                    c40921qb.A00 = jNow;
                                    MessagingPerformanceLogger messagingPerformanceLogger = c40921qb.A0H;
                                    C0M4 c0m4 = messagingPerformanceLogger.A0C.A00;
                                    c0m4.get();
                                    if (!C1GO.A04()) {
                                        c0m4.get();
                                        if (C1GO.A05()) {
                                            MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "first_cold_start", true);
                                            messagingPerformanceLogger.A0c = true;
                                        }
                                        long j = c40921qb.A00 - c40921qb.A01;
                                        long j2 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322993690136236L) ? 0L : LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                                        long j3 = c40921qb.A01;
                                        if (j3 == 0) {
                                            C1R1 c1r1 = (C1R1) c40921qb.A05.A00.get();
                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                                            FbUserSession fbUserSession2 = C19p.A07;
                                            C1BN.A06(interfaceC90234Iy);
                                            C1R1.A00(c1r1, C0RG.A0C);
                                            C1Oq c1Oq = (C1Oq) c40921qb.A06.A00.get();
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            String simpleName = cls.getSimpleName();
                                            C24750yX.A0C(simpleName);
                                            linkedHashMap.put("activity_name", simpleName);
                                            Intent intent4 = activity.getIntent();
                                            if (intent4 == null || (action = intent4.getAction()) == null) {
                                                action = "";
                                            }
                                            linkedHashMap.put("intent_action", action);
                                            Intent intent5 = activity.getIntent();
                                            if (intent5 != null && (categories2 = intent5.getCategories()) != null && !categories2.isEmpty()) {
                                                String string = categories2.toString();
                                                C24750yX.A0G(string, 1);
                                                linkedHashMap.put("intent_categoires", string);
                                            }
                                            Uri data = activity.getIntent().getData();
                                            if (data != null && (authority = data.getAuthority()) != null && authority.length() != 0) {
                                                linkedHashMap.put("intent_data_authority", authority);
                                            }
                                            Uri data2 = activity.getIntent().getData();
                                            if (data2 != null && (scheme = data2.getScheme()) != null && scheme.length() != 0) {
                                                linkedHashMap.put("intent_data_scheme", scheme);
                                            }
                                            AwakeTimeSinceBootClock.INSTANCE.now();
                                            C30651Ow c30651Ow = (C30651Ow) c1Oq.A0G.get();
                                            if (c30651Ow != null) {
                                                MarkerEditor markerEditorA07 = c1Oq.A07(c30651Ow);
                                                markerEditorA07.point("possible_lukewarm_start");
                                                markerEditorA07.markerEditingCompleted();
                                            }
                                            if (!((StartupStateMachine) c40921qb.A0D.A00.get()).A03()) {
                                                c40921qb.A07.A00.get();
                                                C1CO.A08();
                                            }
                                            c40921qb.A03 = c0Js.now();
                                            Intent intent6 = activity.getIntent();
                                            String str2 = null;
                                            if (intent6 != null && (categories = intent6.getCategories()) != null && categories.contains("android.intent.category.LAUNCHER")) {
                                                str2 = "launcher";
                                            }
                                            if (!messagingPerformanceLogger.A0t()) {
                                                messagingPerformanceLogger.A01 = jNow;
                                                StartupStateMachine startupStateMachineA08 = MessagingPerformanceLogger.A08(messagingPerformanceLogger);
                                                synchronized (startupStateMachineA08) {
                                                    try {
                                                        startupStateMachineA08.A02 = 3;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStartForLegacy(5505028, jNow, TimeUnit.MILLISECONDS, c14370dU);
                                                if (messagingPerformanceLogger.A0a) {
                                                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505028, "background_cold_start", true);
                                                    if (messagingPerformanceLogger.A0c) {
                                                        MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505028, "first_cold_start", true);
                                                    }
                                                }
                                                if (str2 != null) {
                                                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505028, "nav_source", str2);
                                                }
                                                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505028, "activity", simpleName);
                                                MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505028, "applock_enabled", ((C1UO) messagingPerformanceLogger.A0D.A00.get()).A01());
                                                Intent intent7 = activity.getIntent();
                                                String str3 = null;
                                                if (intent7 != null) {
                                                    String action2 = intent7.getAction();
                                                    if (!"com.facebook.orca.notify.ACTION_LIKE".equals(action2)) {
                                                        str3 = action2;
                                                        if (action2 == null) {
                                                            action2 = "";
                                                        }
                                                        MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505028, "action", action2);
                                                    }
                                                }
                                                MessagingPerformanceLogger.A01(messagingPerformanceLogger);
                                                if ("android.intent.action.MAIN".equalsIgnoreCase(str3)) {
                                                    MessagingPerformanceLogger.A01(messagingPerformanceLogger).A04(5505028);
                                                }
                                                MessagingPerformanceLogger.A0G(messagingPerformanceLogger);
                                            }
                                            C1WM c1wm = (C1WM) c40921qb.A08.A00.get();
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702358430271L)) {
                                                if (((C1R1) c1wm.A05.A00.get()).A00 != C0RG.A01) {
                                                    boolean zA0F = ((C30341Nf) c1wm.A08.A00.get()).A0F(fbUserSession);
                                                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318827570805371L);
                                                    ((C1VI) c1wm.A04.A00.get()).A00(c1wm.A09);
                                                    c1wm.A00 = 0;
                                                    c1wm.A01 = "";
                                                    c1wm.A09(544418229);
                                                    c1wm.A0E(new C62192rp(c1wm, 1), jNow);
                                                    QuickPerformanceLogger quickPerformanceLoggerA04 = AbstractC63092tJ.A04(c1wm);
                                                    Integer num = ((AbstractC63092tJ) c1wm).A02;
                                                    if (num == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    MarkerEditor markerEditorWithMarker = quickPerformanceLoggerA04.withMarker(num.intValue());
                                                    markerEditorWithMarker.point("on_luke_warm_start");
                                                    markerEditorWithMarker.annotate("dolphin_enabled", true);
                                                    markerEditorWithMarker.annotate("armadillo_enabled", zA0F);
                                                    markerEditorWithMarker.annotate("armadillo_m3", zAc4);
                                                    markerEditorWithMarker.annotate("applock_enabled", ((C1UO) c1wm.A03.A00.get()).A01());
                                                    markerEditorWithMarker.annotate("bsdColdStartMode", BackgroundStartupDetector._coldStartMode);
                                                    markerEditorWithMarker.annotate("bsdIsBackground", BackgroundStartupDetector.Companion.A07());
                                                    C08600Gd c08600Gd = C08600Gd.A00;
                                                    markerEditorWithMarker.annotate("first_component_name", c08600Gd.A09);
                                                    markerEditorWithMarker.annotate("first_component_type", c08600Gd.A0A);
                                                    markerEditorWithMarker.annotate("first_intent_action", c08600Gd.A0B);
                                                    markerEditorWithMarker.annotate("start_reason", c08600Gd.A0C);
                                                    markerEditorWithMarker.markerEditingCompleted();
                                                    c1wm.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                                                    c1wm.A0M("thread_list");
                                                }
                                                c1wp = (C1WP) c40921qb.A09.A00.get();
                                                if (!((StartupStateMachine) c1wp.A06.A00.get()).A03()) {
                                                    c1wp.A01 = false;
                                                    c1wp.A00 = "";
                                                    c1wp.A09(544409900);
                                                    c1wp.A0E(new C62192rp(c1wp, 4), jNow);
                                                    QuickPerformanceLogger quickPerformanceLoggerA042 = AbstractC63092tJ.A04(c1wp);
                                                    Integer num2 = ((AbstractC63092tJ) c1wp).A02;
                                                    if (num2 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    MarkerEditor markerEditorWithMarker2 = quickPerformanceLoggerA042.withMarker(num2.intValue());
                                                    markerEditorWithMarker2.annotate("navigation_surface", str2);
                                                    markerEditorWithMarker2.annotate("activity", simpleName);
                                                    Intent intent8 = activity.getIntent();
                                                    markerEditorWithMarker2.annotate("action", intent8 != null ? intent8.getAction() : null);
                                                    markerEditorWithMarker2.annotate("applock_enabled", ((C1UO) c1wp.A04.A00.get()).A01());
                                                    markerEditorWithMarker2.markerEditingCompleted();
                                                    c1wp.A0Q("thread_view", 1, 0L);
                                                    c1wp.A0Q("thread_view", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 0L);
                                                    c1wp.A0M("thread_view");
                                                    ((C29321Iv) c1wp.A05.A00.get()).A04(544409900);
                                                    ((C1SK) c1wp.A02.A00.get()).A00(c1wp.A07);
                                                }
                                                c1wq = (C1WQ) c40921qb.A0F.A00.get();
                                                if (!((StartupStateMachine) c1wq.A01.A00.get()).A03()) {
                                                    c1wq.A09(114428993);
                                                    c1wq.A0D(jNow);
                                                    QuickPerformanceLogger quickPerformanceLoggerA043 = AbstractC63092tJ.A04(c1wq);
                                                    Integer num3 = ((AbstractC63092tJ) c1wq).A02;
                                                    if (num3 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    MarkerEditor markerEditorWithMarker3 = quickPerformanceLoggerA043.withMarker(num3.intValue());
                                                    markerEditorWithMarker3.annotate("navigation_surface", str2);
                                                    markerEditorWithMarker3.annotate("activity", simpleName);
                                                    Intent intent9 = activity.getIntent();
                                                    markerEditorWithMarker3.annotate("action", intent9 != null ? intent9.getAction() : null);
                                                    markerEditorWithMarker3.markerEditingCompleted();
                                                    c1wq.A0Q("thread_view", 1, 0L);
                                                    c1wq.A00 = false;
                                                }
                                                c1rx = (C1RX) c40921qb.A0A.A00.get();
                                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702359544388L) && !C1RX.A03(c1rx) && ((!EndToEnd.A05() && !EndToEnd.A04() && !EndToEnd.isRunningEndToEndTest()) || ((AbstractC63092tJ) c1rx).A02 == null)) {
                                                    C1RX.A01(fbUserSession, c1rx, "on_luke_warm_start", 544421695, jNow);
                                                }
                                                if (str2 != null) {
                                                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerAnnotate(5505027, "nav_source", str2);
                                                }
                                                C31941Xh c31941Xh = (C31941Xh) C1C7.A01(null, null, fbUserSession, 67406);
                                                Context baseContext = activity.getBaseContext();
                                                C24750yX.A0C(baseContext);
                                                c31941Xh.A05(baseContext, Long.valueOf(jNow));
                                                synchronized (c40921qb) {
                                                }
                                                InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                                                String simpleName2 = cls.getSimpleName();
                                                C24750yX.A0C(simpleName2);
                                                Uri data3 = activity.getIntent().getData();
                                                String authority2 = data3 != null ? data3.getAuthority() : null;
                                                Intent intent10 = activity.getIntent();
                                                C24750yX.A0C(intent10);
                                                interfaceC875945wA00.Cjl(new BeforeActivityCreate(A00(intent10), simpleName2, authority2, activity.getIntent().getStringExtra("trigger"), activity.getIntent().getStringExtra("fb_app_switch_to_messenger_qpl_join_id"), activity.getIntent().getBooleanExtra("is_from_fb4a", false)));
                                                C02M.A00(-996596716);
                                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeActivityCreate[StringResourcesActivityListener.onBeforeActivityCreate]", -1072779137);
                                                try {
                                                    C40931qd c40931qd = (C40931qd) this.A0Z.get();
                                                    try {
                                                        if (activity.getResources() instanceof C1GN) {
                                                            C0M4 c0m42 = c40931qd.A04;
                                                            ((C1Ct) c0m42.get()).A02();
                                                            C0M4 c0m43 = c40931qd.A01;
                                                            c0m43.get();
                                                            str = "skipActivity";
                                                            if (!(InterfaceC40951qf.class.isAssignableFrom(cls)) && !InterfaceC33671cR.class.isAssignableFrom(cls)) {
                                                                if (!((C1Ct) c0m42.get()).A0D.isDone()) {
                                                                    C1070050v c1070050v = (C1070050v) c40931qd.A00.get();
                                                                    C24750yX.A0G(activity.getApplicationContext(), 0);
                                                                    C273418w.A0G(c1070050v.A00);
                                                                    C0M4 c0m44 = c40931qd.A03;
                                                                    ((InterfaceC16420iF) c0m44.get()).Bif("StringResourcesOutcome", "fail");
                                                                    ((InterfaceC16420iF) c0m44.get()).Big("StringResourcesDidReset", false);
                                                                    C1BN.A0D(activity);
                                                                    ((InterfaceC16420iF) c0m44.get()).markerPoint("StringResourcesActivityListener:StartedWaitingActivity");
                                                                    Intent intentA0E = C18N.A0E(activity, WaitingForStringsActivity.class);
                                                                    intentA0E.putExtra("return_intent", activity.getIntent());
                                                                    ((C06I) c40931qd.A02.get()).A06().A0B(activity, intentA0E);
                                                                    activity.finish();
                                                                    C02M.A00(-534115109);
                                                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeActivityCreate[IncomingIntentLifetimeActivityListener.onBeforeActivityCreate]", 1895520443);
                                                                    AnonymousClass098 anonymousClass098 = (AnonymousClass098) this.A0Q.get();
                                                                    InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                                                                    FbUserSession fbUserSession3 = C19p.A07;
                                                                    C1BN.A06(interfaceC90234Iy2);
                                                                    anonymousClass098.A01.A08(activity, anonymousClass098.A00.A06(activity));
                                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323521969803550L) && (intent = activity.getIntent()) != null) {
                                                                        C0XB.A00(activity, intent);
                                                                    }
                                                                    C02M.A00(-690099557);
                                                                    ((C1HN) this.A04.get()).A00(5);
                                                                    return;
                                                                }
                                                                if (!InterfaceC33671cR.class.isAssignableFrom(cls)) {
                                                                    c0m43.get();
                                                                }
                                                                str = "success";
                                                            }
                                                        } else {
                                                            str = "skipResources";
                                                        }
                                                        AnonymousClass098 anonymousClass0982 = (AnonymousClass098) this.A0Q.get();
                                                        InterfaceC90234Iy interfaceC90234Iy22 = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                                                        FbUserSession fbUserSession32 = C19p.A07;
                                                        C1BN.A06(interfaceC90234Iy22);
                                                        anonymousClass0982.A01.A08(activity, anonymousClass0982.A00.A06(activity));
                                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323521969803550L)) {
                                                            C0XB.A00(activity, intent);
                                                        }
                                                        C02M.A00(-690099557);
                                                        ((C1HN) this.A04.get()).A00(5);
                                                        return;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        i3 = -2016292602;
                                                    }
                                                    C0M4 c0m45 = c40931qd.A03;
                                                    ((InterfaceC16420iF) c0m45.get()).Bif("StringResourcesOutcome", str);
                                                    ((InterfaceC16420iF) c0m45.get()).Big("StringResourcesDidReset", false);
                                                    C02M.A00(-534115109);
                                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeActivityCreate[IncomingIntentLifetimeActivityListener.onBeforeActivityCreate]", 1895520443);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i3 = 397166458;
                                                }
                                            } else {
                                                if (((StartupStateMachine) C273418w.A0D(c1wm.A07)).A03()) {
                                                }
                                                c1wp = (C1WP) c40921qb.A09.A00.get();
                                                if (!((StartupStateMachine) c1wp.A06.A00.get()).A03()) {
                                                }
                                                c1wq = (C1WQ) c40921qb.A0F.A00.get();
                                                if (!((StartupStateMachine) c1wq.A01.A00.get()).A03()) {
                                                }
                                                c1rx = (C1RX) c40921qb.A0A.A00.get();
                                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323702359544388L)) {
                                                    C1RX.A01(fbUserSession, c1rx, "on_luke_warm_start", 544421695, jNow);
                                                }
                                                if (str2 != null) {
                                                }
                                                C31941Xh c31941Xh2 = (C31941Xh) C1C7.A01(null, null, fbUserSession, 67406);
                                                Context baseContext2 = activity.getBaseContext();
                                                C24750yX.A0C(baseContext2);
                                                c31941Xh2.A05(baseContext2, Long.valueOf(jNow));
                                                synchronized (c40921qb) {
                                                }
                                            }
                                        } else {
                                            if (j > j2) {
                                                long j4 = c40921qb.A03;
                                                if (j4 <= j3 && c40921qb.A00 - j4 > j2) {
                                                }
                                            }
                                            synchronized (c40921qb) {
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i3 = -1786976395;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i3 = 246810078;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i3 = -1172925051;
                        }
                        C02M.A00(i3);
                        throw th;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
                    
                        p000X.C1GO.A00(r3).now();
                     */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x00f7 A[Catch: all -> 0x015d, TRY_ENTER, TryCatch #5 {all -> 0x015d, blocks: (B:22:0x008e, B:28:0x00e1, B:31:0x00f7, B:32:0x00fe, B:41:0x0159, B:42:0x015c), top: B:63:0x008e }] */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe A[Catch: all -> 0x015d, TRY_LEAVE, TryCatch #5 {all -> 0x015d, blocks: (B:22:0x008e, B:28:0x00e1, B:31:0x00f7, B:32:0x00fe, B:41:0x0159, B:42:0x015c), top: B:63:0x008e }] */
                    @Override // p000X.C49N
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Brd(Activity activity, Bundle bundle) throws Throwable {
                        int i3;
                        String string;
                        int i4;
                        Set<String> categories;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeSuperOnCreate[AppStateManager.onBeforeSuperOnCreate]", 1203684767);
                        try {
                            C1GO c1go = (C1GO) this.A0B.get();
                            if (c1go.A0Z == 0) {
                                long jNow = C1GO.A00(c1go).now();
                                c1go.A0Z = jNow;
                                AbstractC32191Yk.A01 = jNow;
                            }
                            if (activity != null && activity.getIntent() != null && (categories = activity.getIntent().getCategories()) != null) {
                                Iterator<String> it = categories.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    } else if (C24750yX.areEqual(it.next(), "android.intent.category.LAUNCHER")) {
                                        break;
                                    }
                                }
                            }
                            C02M.A00(2114336367);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeSuperOnCreate[FragmentFactoryAutoInstaller.installFragmentFactory]", -1908018502);
                            try {
                                C33581cH c33581cH = (C33581cH) this.A0O.get();
                                if (activity instanceof FragmentActivity) {
                                    ((FragmentActivity) activity).BH4().A04 = (C33601cJ) c33581cH.A00.A00.get();
                                }
                                C02M.A00(282994659);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeSuperOnCreate[MessengerAuthenticatedActivityHelper.onBeforeSuperOnCreate]", 1146337819);
                                try {
                                    C33621cL c33621cL = (C33621cL) this.A0T.get();
                                    C24750yX.A0G(activity, 0);
                                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                                    FbUserSession fbUserSession = C19p.A07;
                                    FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                    C33641cN c33641cN = (C33641cN) c33621cL.A00.A00.get();
                                    C24750yX.A0G(fbUserSessionA06, 0);
                                    C02M.A05("AuthenticatedActivityHelper.getLoggedInUser", 1532105236);
                                    try {
                                        try {
                                            if (bundle != null) {
                                                try {
                                                    if (bundle.containsKey("loggedInUser")) {
                                                        string = bundle.getString("loggedInUser");
                                                    }
                                                    C02M.A00(-1571055215);
                                                    c33641cN.A07 = string;
                                                    C02M.A05("AuthenticatedActivityHelper.isAuthenticated", -1383557417);
                                                    if (C33641cN.A02(activity, c33641cN)) {
                                                        C02M.A00(-1888605831);
                                                        ((C30781Pp) C273418w.A0D(c33641cN.A0A)).A00(activity);
                                                        activity.finish();
                                                    } else {
                                                        C02M.A00(-1145599083);
                                                    }
                                                    C02M.A00(-1102378357);
                                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeSuperOnCreate[AppStartupNotifierActivityListener.onCreated]", 2112782555);
                                                    C1cU c1cU = (C1cU) ((C33691cT) this.A0A.get()).A00.get();
                                                    long jNow2 = C1cU.A00(c1cU).now();
                                                    c1cU.A00 = jNow2;
                                                    C1cU.A01(c1cU, jNow2);
                                                    C02M.A00(469446530);
                                                    ((C1HN) this.A04.get()).A00(4);
                                                    return;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    i4 = -1983614944;
                                                    C02M.A00(i4);
                                                    throw th;
                                                }
                                            }
                                            C1cU c1cU2 = (C1cU) ((C33691cT) this.A0A.get()).A00.get();
                                            long jNow22 = C1cU.A00(c1cU2).now();
                                            c1cU2.A00 = jNow22;
                                            C1cU.A01(c1cU2, jNow22);
                                            C02M.A00(469446530);
                                            ((C1HN) this.A04.get()).A00(4);
                                            return;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i3 = 458593458;
                                            C02M.A00(i3);
                                            throw th;
                                        }
                                        if (C33641cN.A02(activity, c33641cN)) {
                                        }
                                        C02M.A00(-1102378357);
                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onBeforeSuperOnCreate[AppStartupNotifierActivityListener.onCreated]", 2112782555);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i4 = -882302040;
                                        C02M.A00(i4);
                                        throw th;
                                    }
                                    string = ((FbUserSessionImpl) ((C19p) c33641cN.A0H.A00.get()).A02()).A00;
                                    C02M.A00(-1571055215);
                                    c33641cN.A07 = string;
                                    C02M.A05("AuthenticatedActivityHelper.isAuthenticated", -1383557417);
                                } catch (Throwable th4) {
                                    th = th4;
                                    i3 = 1203232910;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i3 = 639088622;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i3 = -653822360;
                        }
                    }

                    @Override // p000X.C49N
                    public void BxB() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void Bxt() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void Byb() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void Bye(Menu menu) {
                        C200309e0 c200309e0 = (C200309e0) this.A09.get();
                        ((C32991Fgp) c200309e0.A01.get()).A00(menu, c200309e0.A00.getMenuInflater());
                        ((C1HN) this.A04.get()).A00(1);
                    }

                    @Override // p000X.C4GX
                    public void C03(Activity activity) {
                        C33621cL c33621cL = (C33621cL) this.A0T.get();
                        C24750yX.A0G(activity, 0);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        final C33641cN c33641cN = (C33641cN) c33621cL.A00.A00.get();
                        C24750yX.A0G(fbUserSessionA06, 0);
                        if (!(activity instanceof InterfaceC33671cR)) {
                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340387572814680L)) {
                                c33641cN.A0N.set(false);
                                ((Executor) c33641cN.A0J.A00.get()).execute(new Runnable() { // from class: X.4ap
                                    public static final String __redex_internal_original_name = "AuthenticationHelper$onDestroy$1";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C33641cN c33641cN2 = c33641cN;
                                        Set set = C33641cN.A0P;
                                        AbstractC63282tf abstractC63282tf = c33641cN2.A05;
                                        if (abstractC63282tf != null) {
                                            if (abstractC63282tf.A00) {
                                                abstractC63282tf.A03.A01(abstractC63282tf.A01);
                                                abstractC63282tf.A00 = false;
                                            }
                                            c33641cN2.A05 = null;
                                        }
                                        C4EB c4eb = c33641cN2.A03;
                                        if (c4eb != null) {
                                            c4eb.DGl();
                                            c33641cN2.A03 = null;
                                        }
                                        C4EB c4eb2 = c33641cN2.A01;
                                        if (c4eb2 != null) {
                                            c4eb2.DGl();
                                            c33641cN2.A01 = null;
                                        }
                                        C4EB c4eb3 = c33641cN2.A04;
                                        if (c4eb3 != null) {
                                            c4eb3.DGl();
                                            c33641cN2.A04 = null;
                                        }
                                        C4EB c4eb4 = c33641cN2.A02;
                                        if (c4eb4 != null) {
                                            c4eb4.DGl();
                                            c33641cN2.A02 = null;
                                        }
                                    }
                                });
                            } else {
                                AbstractC63282tf abstractC63282tf = c33641cN.A05;
                                if (abstractC63282tf != null) {
                                    if (abstractC63282tf.A00) {
                                        abstractC63282tf.A03.A01(abstractC63282tf.A01);
                                        abstractC63282tf.A00 = false;
                                    }
                                    c33641cN.A05 = null;
                                }
                                C4EB c4eb = c33641cN.A03;
                                if (c4eb != null) {
                                    c4eb.DGl();
                                    c33641cN.A03 = null;
                                }
                                C4EB c4eb2 = c33641cN.A01;
                                if (c4eb2 != null) {
                                    c4eb2.DGl();
                                    c33641cN.A01 = null;
                                }
                                C4EB c4eb3 = c33641cN.A04;
                                if (c4eb3 != null) {
                                    c4eb3.DGl();
                                    c33641cN.A04 = null;
                                }
                                C4EB c4eb4 = c33641cN.A02;
                                if (c4eb4 != null) {
                                    c4eb4.DGl();
                                }
                            }
                        }
                        ActivityStackManager activityStackManager = (ActivityStackManager) this.A05.get();
                        activityStackManager.A02(activity);
                        activityStackManager.A01();
                        C33971d8 c33971d8 = (C33971d8) this.A0R.get();
                        if (!((C33981d9) c33971d8.A06.get()).A01()) {
                            C33971d8.A02(activity, C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552)), c33971d8);
                        }
                        this.A0V.get();
                        C84213vm c84213vm = AbstractC84203vl.A00;
                        ((C1HN) this.A04.get()).A00(4);
                    }

                    @Override // p000X.C49N
                    public Boolean CAm(Activity activity, KeyEvent keyEvent, int i3) {
                        this.A04.get();
                        return null;
                    }

                    @Override // p000X.C49N
                    public void CAr() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public Boolean CAs(Activity activity, KeyEvent keyEvent, int i3) {
                        C81033pY.A00((C81033pY) this.A0b.get(), keyEvent.getEventTime());
                        C52Q c52q = (C52Q) this.A0W.get();
                        synchronized (c52q) {
                            if (i3 == 25 || i3 == 24 || i3 == 164) {
                                Iterator it = C52Q.A00(c52q, c52q.A0C).iterator();
                                while (it.hasNext()) {
                                    RichVideoPlayer richVideoPlayer = (RichVideoPlayer) ((WeakReference) it.next()).get();
                                    FbUserSession fbUserSessionA08 = C1BN.A08(C273318u.A05(c52q.A02, 65552));
                                    if (richVideoPlayer != null) {
                                        C24750yX.A0G(fbUserSessionA08, 0);
                                        if (richVideoPlayer.isPlaying()) {
                                            KVK kvk = new KVK(richVideoPlayer, i3);
                                            if (C18N.A1X(C1CO.A08(), 36310950662637390L)) {
                                                ((C4C8) C273418w.A0D(richVideoPlayer.A0Q)).Chn(kvk);
                                            } else {
                                                kvk.run();
                                            }
                                        }
                                    }
                                }
                                c52q.A0A.A0G(new C62532sN(c52q, 4));
                            }
                        }
                        ((C1HN) this.A04.get()).A00(2);
                        return null;
                    }

                    @Override // p000X.C49N
                    public void CHE(Activity activity, Intent intent) {
                        ((ActivityStackManager) this.A05.get()).A01();
                        C461520y c461520y = (C461520y) this.A0J.get();
                        c461520y.A06 = c461520y.A02.A0V(activity, intent);
                        this.A0Q.get();
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C1BN.A06(interfaceC90234Iy);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323521969803550L)) {
                            C0XB.A00(activity, intent);
                        }
                        ((C1HN) this.A04.get()).A00(3);
                    }

                    @Override // p000X.C49N
                    public boolean CIi(MenuItem menuItem) {
                        C200309e0 c200309e0 = (C200309e0) this.A09.get();
                        C1BN.A0D(c200309e0.A00);
                        boolean zA01 = ((C32991Fgp) c200309e0.A01.get()).A01(menuItem);
                        C1HN c1hn = (C1HN) this.A04.get();
                        if (zA01) {
                            c1hn.A00(1);
                            return true;
                        }
                        c1hn.A00(1);
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:54:0x0239  */
                    @Override // p000X.C4GX
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CJK(final Activity activity) throws Throwable {
                        int i3;
                        C84023vM c84023vM;
                        C02P c02p;
                        boolean z;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[RageShakeDetector.onPause]", 688404168);
                        try {
                            C466523m c466523m = (C466523m) this.A0Y.get();
                            C18960nH.A0O("RageShakeDetector", "onPause: %s", activity);
                            c466523m.A03 = null;
                            C466523m.A02(c466523m);
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                            FbUserSession fbUserSession = C19p.A07;
                            ((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0C, C0RG.A01, new RunnableC466823p(C1BN.A06(interfaceC90234Iy), c466523m), "logRageShakeStatusImpl");
                            C02M.A00(75252309);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[AppStateManager.onPause]", 1213641275);
                            try {
                                ((C1GO) this.A0B.get()).A0F(activity);
                                C02M.A00(-1871356552);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[UITrackerActivityListener.onActivityPaused]", -397269517);
                                try {
                                    AnonymousClass246 anonymousClass246 = (AnonymousClass246) this.A0c.get();
                                    C24750yX.A0G(activity, 0);
                                    AnonymousClass246.A00(activity, anonymousClass246);
                                    C02M.A00(-1087353959);
                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[FDSGridOverlayActivityListener.pause]", 1207379595);
                                    try {
                                        AnonymousClass248 anonymousClass248 = (AnonymousClass248) this.A0K.get();
                                        if (((FbSharedPreferences) C272118f.A01(65663)).Ac7(AnonymousClass249.A00, false) && AbstractC272018e.A05(66263) == TriState.YES) {
                                            AnonymousClass248.A00(activity, anonymousClass248);
                                        }
                                        C02M.A00(-99155332);
                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[ForegroundLocationFrameworkController.onPause]", -2067763361);
                                        try {
                                            final ForegroundLocationFrameworkController foregroundLocationFrameworkController = (ForegroundLocationFrameworkController) this.A0N.get();
                                            if (AbstractC83983vH.A00()) {
                                                final FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                                ((Handler) foregroundLocationFrameworkController.A0K.A00.get()).postDelayed(new Runnable() { // from class: X.3vI
                                                    public static final String __redex_internal_original_name = "ForegroundLocationFrameworkController$onPause$1";

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        ForegroundLocationFrameworkController foregroundLocationFrameworkController2 = foregroundLocationFrameworkController;
                                                        if (((C1GO) foregroundLocationFrameworkController2.A08.A00.get()).A0J()) {
                                                            return;
                                                        }
                                                        ForegroundLocationFrameworkController.A06(foregroundLocationFrameworkController2);
                                                    }
                                                }, 500L);
                                            }
                                            C02M.A00(-426679538);
                                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[MessagingLoggerActivityListener.onPause]", -1598958861);
                                            try {
                                                C40911qa c40911qa = (C40911qa) this.A0S.get();
                                                C40921qb c40921qb = c40911qa.A01;
                                                c40921qb.A01 = c40921qb.A04.now();
                                                Set set = c40911qa.A03;
                                                String simpleName = activity.getClass().getSimpleName();
                                                set.remove(simpleName);
                                                Intent intent = activity.getIntent();
                                                if (intent != null) {
                                                    C07260Aa.A00(c40911qa.A02).remove(intent.getAction());
                                                }
                                                InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                                                C24750yX.A0C(simpleName);
                                                interfaceC875945wA00.Cjl(new ActivityPause(AbstractC10760Rg.A0Z(simpleName, "/activity/pause")));
                                                C02M.A00(340459978);
                                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[ProfileSwitcherTTRCSessionLogger.onPause]", 900191838);
                                                try {
                                                    C79423mY c79423mY = (C79423mY) this.A0X.get();
                                                    if (((C84003vK) c79423mY.A02.A00.get()).A01) {
                                                        synchronized (((C1GO) C273418w.A0D(c79423mY.A01))) {
                                                        }
                                                        if (c79423mY.A00 != null) {
                                                            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                                            AnonymousClass398 anonymousClass398 = AnonymousClass398.SESSION_END;
                                                            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "profile_switcher_analytics_event");
                                                            if (c62112rgA0A.isSampled()) {
                                                                if (c79423mY.A00 == null) {
                                                                    c79423mY.A00 = C18P.A0i();
                                                                }
                                                                new ImmutableMap.Builder(4).put("device_os", "android");
                                                                c62112rgA0A.A5q(anonymousClass398, "event");
                                                                c62112rgA0A.A7f("qpl_session_id", c79423mY.A00);
                                                                c62112rgA0A.Beo();
                                                            }
                                                            c79423mY.A00 = null;
                                                        }
                                                    }
                                                    C02M.A00(-1101920364);
                                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[AnalyticsActivityListener.onPause]", 787147540);
                                                    try {
                                                        final C24P c24p = (C24P) this.A07.get();
                                                        final FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552));
                                                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938583008156L)) {
                                                            ((C4C8) c24p.A01.get()).Chn(new Runnable() { // from class: X.3vL
                                                                public static final String __redex_internal_original_name = "AnalyticsActivityListener$2";

                                                                @Override // java.lang.Runnable
                                                                public void run() {
                                                                    C24P c24p2 = c24p;
                                                                    FbUserSession fbUserSession2 = fbUserSessionA062;
                                                                    ((C1SJ) c24p2.A00.get()).A06(activity, fbUserSession2);
                                                                }
                                                            });
                                                        } else {
                                                            ((C1SJ) c24p.A00.get()).A06(activity, fbUserSessionA062);
                                                        }
                                                        C02M.A00(1860846197);
                                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[AutomatedLoggingActivityListener.onActivityPause]", 2140354817);
                                                        try {
                                                            c84023vM = (C84023vM) this.A0D.get();
                                                            c02p = c84023vM.A00;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            i3 = 913577803;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        i3 = -1819404045;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i3 = -1480567062;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                i3 = 1508408054;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            i3 = -9354444;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        i3 = 1031867167;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    i3 = 1076929649;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                i3 = -1003326120;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            i3 = 382941132;
                        }
                        if (c02p != C02P.A0j && c02p != C02P.A0Q) {
                            C0M4 c0m4 = c84023vM.A01;
                            C55872ea c55872ea = (C55872ea) c0m4.get();
                            synchronized (c55872ea) {
                                C672332t c672332t = c55872ea.A00;
                                if (c672332t != null) {
                                    z = c672332t.A0P;
                                }
                                C02M.A00(i3);
                                throw th;
                            }
                            if (z) {
                                ((C55872ea) c0m4.get()).A0C();
                            }
                        }
                        C02M.A00(-1083569546);
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[DefaultUserInteractionController.onPause]", -1252955135);
                        try {
                            C27961Bs c27961Bs = (C27961Bs) this.A0I.get();
                            synchronized (c27961Bs.A06) {
                                Iterator it = c27961Bs.A08.keySet().iterator();
                                while (it.hasNext()) {
                                    if (((View) it.next()).getContext() == activity) {
                                        it.remove();
                                    }
                                }
                            }
                            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552));
                            C27961Bs.A00(c27961Bs);
                            C02M.A00(-552144343);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onPause[DialtoneActivityListenerImpl.onPause]", -867017414);
                            try {
                                ((C461520y) this.A0J.get()).A01 = null;
                                C02M.A00(-745981949);
                                ((C1HN) this.A04.get()).A00(11);
                            } catch (Throwable th10) {
                                th = th10;
                                i3 = -62551641;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            i3 = -1987903262;
                        }
                    }

                    @Override // p000X.C49N
                    public void CK5(Activity activity, boolean z) {
                        int i3;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onPictureInPictureModeChanged[AuthAppLockState.onPipModeChanged]", -19031500);
                        try {
                            C461120t c461120t = (C461120t) this.A0C.get();
                            if (z) {
                                c461120t.A03 = true;
                                i3 = c461120t.A00 - 1;
                            } else {
                                c461120t.A03 = false;
                                i3 = c461120t.A00 + 1;
                            }
                            c461120t.A00 = i3;
                            C02M.A00(1817136401);
                            ((C1HN) this.A04.get()).A00(1);
                        } catch (Throwable th) {
                            C02M.A00(-471746336);
                            throw th;
                        }
                    }

                    @Override // p000X.C49N
                    public void CLN(Bundle bundle) {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void CLm() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void CLv() {
                        this.A04.get();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0213  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x0252 A[Catch: all -> 0x05a0, TryCatch #0 {all -> 0x05a0, blocks: (B:40:0x01d6, B:42:0x01e4, B:44:0x01e8, B:47:0x01f5, B:49:0x0203, B:52:0x0214, B:54:0x0220, B:56:0x022b, B:60:0x0240, B:62:0x0252, B:64:0x0258), top: B:229:0x01d6 }] */
                    /* JADX WARN: Removed duplicated region for block: B:64:0x0258 A[Catch: all -> 0x05a0, TRY_LEAVE, TryCatch #0 {all -> 0x05a0, blocks: (B:40:0x01d6, B:42:0x01e4, B:44:0x01e8, B:47:0x01f5, B:49:0x0203, B:52:0x0214, B:54:0x0220, B:56:0x022b, B:60:0x0240, B:62:0x0252, B:64:0x0258), top: B:229:0x01d6 }] */
                    @Override // p000X.C4GX
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CQZ(final Activity activity) throws Throwable {
                        int i3;
                        Integer num;
                        C24E c24e;
                        SparseArray sparseArray;
                        boolean zContains;
                        boolean zContains2;
                        int i4;
                        char c;
                        boolean z;
                        String action;
                        ViewManager viewManager;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[RageShakeDetector.onResume]", -589615764);
                        try {
                            C466523m c466523m = (C466523m) this.A0Y.get();
                            C18960nH.A0O("RageShakeDetector", "onResume: %s", activity);
                            c466523m.A03 = new WeakReference(activity);
                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                            FbUserSession fbUserSession = C19p.A07;
                            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                            C466523m.A01(fbUserSessionA06, c466523m);
                            InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) C272118f.A01(147528);
                            RunnableC466823p runnableC466823p = new RunnableC466823p(fbUserSessionA06, c466523m);
                            Integer num2 = C0RG.A0C;
                            num = C0RG.A01;
                            interfaceC88614Az.DDo(num2, num, runnableC466823p, "logRageShakeStatusImpl");
                            C02M.A00(-298065200);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[AppStateManager.onResume]", 938996818);
                            try {
                                ((C1GO) this.A0B.get()).A0G(activity);
                                C02M.A00(2026118441);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[UITrackerActivityListener.onActivityResumed]", -243765788);
                                try {
                                    final AnonymousClass246 anonymousClass246 = (AnonymousClass246) this.A0c.get();
                                    C24750yX.A0G(activity, 0);
                                    if (((FbSharedPreferences) anonymousClass246.A02.A00.get()).Ac7(AnonymousClass247.A00, false)) {
                                        AbstractC28731Ga.A00 = true;
                                        C78193kC c78193kC = new C78193kC(activity, (C2TX) C273418w.A0D(anonymousClass246.A03));
                                        anonymousClass246.A01 = c78193kC;
                                        c78193kC.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b0848);
                                        ViewManager viewManager2 = (ViewManager) activity.getSystemService("window");
                                        if (viewManager2 != null) {
                                            viewManager2.addView(anonymousClass246.A01, new WindowManager.LayoutParams(-1, -1, 2, 24, -3));
                                            Window window = activity.getWindow();
                                            if (window != null) {
                                                final View decorView = window.getDecorView();
                                                C24750yX.A0C(decorView);
                                                final ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
                                                C24750yX.A0C(viewTreeObserver);
                                                ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: X.3NE
                                                    @Override // android.view.ViewTreeObserver.OnDrawListener
                                                    public void onDraw() {
                                                        C78193kC c78193kC2 = anonymousClass246.A01;
                                                        if (c78193kC2 != null) {
                                                            c78193kC2.postInvalidateDelayed(0L);
                                                            return;
                                                        }
                                                        ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                                                        if (!viewTreeObserver2.isAlive()) {
                                                            viewTreeObserver2 = decorView.getViewTreeObserver();
                                                        }
                                                        viewTreeObserver2.removeOnDrawListener(this);
                                                    }
                                                };
                                                anonymousClass246.A00 = onDrawListener;
                                                viewTreeObserver.addOnDrawListener(onDrawListener);
                                            }
                                        }
                                    } else {
                                        AnonymousClass246.A00(activity, anonymousClass246);
                                    }
                                    C02M.A00(1115449225);
                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[FDSGridOverlayActivityListener.resume]", -149009033);
                                    try {
                                        AnonymousClass248 anonymousClass248 = (AnonymousClass248) this.A0K.get();
                                        if (((FbSharedPreferences) C272118f.A01(65663)).Ac7(AnonymousClass249.A00, false) && AbstractC272018e.A05(66263) == TriState.YES) {
                                            if (Settings.canDrawOverlays(activity) && anonymousClass248.A00 == null) {
                                                Object systemService = activity.getSystemService("window");
                                                if ((systemService instanceof WindowManager) && (viewManager = (ViewManager) systemService) != null) {
                                                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 24, -3);
                                                    View view = new View(activity);
                                                    float fA00 = JCC.A00(activity, 1.0f);
                                                    view.setBackground(new C37080HiD(fA00 * 12.0f, fA00 * 8.0f, fA00 * 4.0f, fA00 * 40.0f, fA00));
                                                    viewManager.addView(view, layoutParams);
                                                    anonymousClass248.A00 = view;
                                                }
                                            }
                                        } else if (anonymousClass248.A00 != null) {
                                            AnonymousClass248.A00(activity, anonymousClass248);
                                        }
                                        C02M.A00(-457514270);
                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[MessagingLoggerActivityListener.onResume]", -1611551091);
                                        try {
                                            C40911qa c40911qa = (C40911qa) this.A0S.get();
                                            Set set = c40911qa.A03;
                                            String simpleName = activity.getClass().getSimpleName();
                                            C24750yX.A0C(simpleName);
                                            set.add(simpleName);
                                            Intent intent = activity.getIntent();
                                            if (intent != null && (action = intent.getAction()) != null) {
                                                c40911qa.A02.add(action);
                                            }
                                            c40911qa.A01.A00(activity, c40911qa.A00);
                                            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                                            List list = ActivityResume.A01;
                                            C24750yX.A0C(simpleName);
                                            interfaceC875945wA00.Cjl(new ActivityResume(AbstractC10760Rg.A0Z(simpleName, "/activity/resume")));
                                            C02M.A00(564786852);
                                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[ChatHeadsActivityListener.onResume]", -536290021);
                                            try {
                                                c24e = (C24E) this.A0F.get();
                                            } catch (Throwable th) {
                                                th = th;
                                                i3 = -2119523034;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i3 = 120347289;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i3 = 1289586999;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i3 = -936520800;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i3 = -414989287;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i3 = -720049966;
                        }
                        if (activity.getParent() == null && (!((z = activity instanceof InterfaceC75773db)) || ((InterfaceC75773db) activity).AeP() != C0RG.A0N)) {
                            if (((C02P) c24e.A02.A00.get()) == C02P.A0Q) {
                                boolean z2 = ((Boolean) AbstractC272018e.A05(65682)).booleanValue() ? false : true;
                                FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552));
                                if (z) {
                                    Integer numAeP = ((InterfaceC75773db) activity).AeP();
                                    if (numAeP == C0RG.A00) {
                                        z2 = !((Boolean) AbstractC272018e.A05(65682)).booleanValue();
                                    } else {
                                        if (numAeP == num) {
                                        }
                                        if (((Activity) ((C24J) C273418w.A0D(c24e.A00)).A00.get()) != null) {
                                            C24E.A00(fbUserSessionA062, c24e);
                                        }
                                    }
                                    if (z2) {
                                        ((C24J) c24e.A00.A00.get()).A00 = new WeakReference(activity);
                                        C24K c24k = (C24K) c24e.A01.A00.get();
                                        C24750yX.A0G(fbUserSessionA062, 0);
                                        C24K.A02(c24k, "activityResumed", false);
                                    } else if (((Activity) ((C24J) C273418w.A0D(c24e.A00)).A00.get()) != null) {
                                    }
                                } else if (z2) {
                                }
                            }
                            C02M.A00(i3);
                            throw th;
                        }
                        C02M.A00(1426722961);
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[MessengerAuthenticatedActivityHelper.onResume]", -271828767);
                        try {
                            C33621cL c33621cL = (C33621cL) this.A0T.get();
                            FbUserSession fbUserSessionA063 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552));
                            C33641cN c33641cN = (C33641cN) c33621cL.A00.A00.get();
                            C24750yX.A0G(fbUserSessionA063, 0);
                            if (!C33641cN.A02(activity, c33641cN)) {
                                ((C30781Pp) C273418w.A0D(c33641cN.A0A)).A00(activity);
                                activity.finish();
                            }
                            C02M.A00(-1603699002);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[StringResourcesActivityListener.onResume]", -1805933953);
                            try {
                                C40931qd c40931qd = (C40931qd) this.A0Z.get();
                                if (activity instanceof WaitingForStringsActivity) {
                                    try {
                                        C0M4 c0m4 = c40931qd.A04;
                                        C1Ct c1Ct = (C1Ct) c0m4.get();
                                        C1Ct.A01(c1Ct, "listenForInit");
                                        SettableFuture settableFuture = c1Ct.A0C;
                                        if (settableFuture != null && settableFuture.isDone()) {
                                            C28551Ff c28551Ff = (C28551Ff) settableFuture.get(100L, TimeUnit.MILLISECONDS);
                                            Preconditions.checkNotNull(c28551Ff);
                                            if (!c28551Ff.A01) {
                                                C1BN.A0F(activity, null);
                                                ((C1Ct) c0m4.get()).A04(C0RG.A0Y);
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        C18960nH.A0I(C40931qd.A05, "Unexpected failure at auto retry", th7);
                                    }
                                }
                                C02M.A00(1844100102);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[AnalyticsActivityListener.onResume]", -607282750);
                                try {
                                    final C24P c24p = (C24P) this.A07.get();
                                    final FbUserSession fbUserSessionA064 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552));
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938583008156L)) {
                                        ((C4C8) c24p.A01.get()).Chn(new Runnable() { // from class: X.24R
                                            public static final String __redex_internal_original_name = "AnalyticsActivityListener$1";

                                            @Override // java.lang.Runnable
                                            public void run() {
                                                C24P.A00(activity, c24p, fbUserSessionA064);
                                            }
                                        });
                                    } else {
                                        C24P.A00(activity, c24p, fbUserSessionA064);
                                    }
                                    C02M.A00(-1092799099);
                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[ImpressionManager.generateNewImpressionId]", 1326674198);
                                    try {
                                        WeakHashMap weakHashMap = ((C24S) this.A0P.get()).A00;
                                        synchronized (weakHashMap) {
                                            weakHashMap.put(activity, "");
                                        }
                                        C02M.A00(-1389242540);
                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[NavigationActivityListener.onResume]", 2039054695);
                                        try {
                                            C24U c24u = (C24U) ((C24T) this.A0U.get()).A00.get();
                                            ((C1CI) c24u.A01.get()).A01();
                                            if (activity instanceof HRL) {
                                                Iterator it = c24u.A03.iterator();
                                                if (it.hasNext()) {
                                                    throw C18P.A0e(it);
                                                }
                                            } else if (!(activity instanceof FragmentActivity) || ((FragmentActivity) activity).BH4().A0U.A0B().isEmpty()) {
                                                Iterator it2 = c24u.A03.iterator();
                                                if (it2.hasNext()) {
                                                    throw C18P.A0e(it2);
                                                }
                                                Iterator it3 = c24u.A02.iterator();
                                                if (it3.hasNext()) {
                                                    it3.next();
                                                    throw AnonymousClass001.A0R("onNavigationEvent");
                                                }
                                                ((C48432Bk) c24u.A00.get()).A01(activity);
                                            } else {
                                                Iterator it4 = c24u.A03.iterator();
                                                if (it4.hasNext()) {
                                                    throw C18P.A0e(it4);
                                                }
                                            }
                                            C02M.A00(-1037685500);
                                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[MemoryLeakListener.onResume]", -96236768);
                                            try {
                                                C33971d8 c33971d8 = (C33971d8) this.A0R.get();
                                                if (!((C33981d9) c33971d8.A06.get()).A01()) {
                                                    C33971d8.A03(activity, c33971d8);
                                                }
                                                C02M.A00(-680685254);
                                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[DialtoneActivityListenerImpl.onResume]", 1410321803);
                                                try {
                                                    C461520y c461520y = (C461520y) this.A0J.get();
                                                    c461520y.A01 = activity;
                                                    Iterator it5 = c461520y.A03.iterator();
                                                    while (it5.hasNext()) {
                                                        ((InterfaceC75623dM) it5.next()).Bno();
                                                    }
                                                    C02M.A00(746818001);
                                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onResume[BlockingFlowsManager.chooseBestBlockingFlowToShow]", -1324943233);
                                                    try {
                                                        C24V c24v = (C24V) this.A0E.get();
                                                        C02M.A05("BlockingFlowsManager.chooseBestBlockingFlowToShow", 23996577);
                                                        try {
                                                            C4C7 c4c7 = null;
                                                            char c2 = '\uffff';
                                                            for (C4C7 c4c72 : c24v.A03) {
                                                                C02M.A05("Checking BlockingFlowLauncher", -1080869524);
                                                                try {
                                                                    switch (c4c72.Abn().intValue()) {
                                                                        case 1:
                                                                            c = 0;
                                                                            break;
                                                                        case 2:
                                                                            c = 1;
                                                                            break;
                                                                        case 3:
                                                                            c = 2;
                                                                            break;
                                                                        case 4:
                                                                            c = 3;
                                                                            break;
                                                                        case 5:
                                                                            c = 4;
                                                                            break;
                                                                        case 6:
                                                                            c = 5;
                                                                            break;
                                                                        case 7:
                                                                            c = 6;
                                                                            break;
                                                                        case 8:
                                                                            c = 7;
                                                                            break;
                                                                        case 9:
                                                                            c = '\b';
                                                                            break;
                                                                        case 10:
                                                                            c = '\t';
                                                                            break;
                                                                        case 11:
                                                                            c = '\n';
                                                                            break;
                                                                        default:
                                                                            c = '\uffff';
                                                                            break;
                                                                    }
                                                                    if (c < c2) {
                                                                        FbUserSession fbUserSession2 = c24v.A00;
                                                                        if (c4c72.BVg(activity, fbUserSession2) && c4c72.D80(activity, fbUserSession2)) {
                                                                            c2 = c;
                                                                            c4c7 = c4c72;
                                                                        }
                                                                    }
                                                                    C02M.A00(68094504);
                                                                } catch (Throwable th8) {
                                                                    C02M.A00(1301170440);
                                                                    throw th8;
                                                                }
                                                            }
                                                            if (c4c7 == null) {
                                                                i4 = 1618867308;
                                                            } else if (activity instanceof InterfaceC89714Gk) {
                                                                i4 = -1715365296;
                                                            } else if (activity instanceof InterfaceC78293kN) {
                                                                i4 = -665686345;
                                                            } else {
                                                                C24W c24w = c24v.A01;
                                                                synchronized (c24w) {
                                                                    try {
                                                                        sparseArray = c24w.A00;
                                                                        List list2 = (List) sparseArray.get(activity.getTaskId());
                                                                        zContains = list2 != null ? list2.contains(TaskRunningInBlockingFlowContext.class) : false;
                                                                    } finally {
                                                                    }
                                                                }
                                                                if (zContains) {
                                                                    i4 = 1383602783;
                                                                } else {
                                                                    synchronized (c24w) {
                                                                        try {
                                                                            List list3 = (List) sparseArray.get(activity.getTaskId());
                                                                            zContains2 = list3 != null ? list3.contains(TaskRunningInPlatformContext.class) : false;
                                                                        } finally {
                                                                        }
                                                                    }
                                                                    if (zContains2) {
                                                                        i4 = 1564397715;
                                                                    } else {
                                                                        Intent intentAu5 = c4c7.Au5(activity, c24v.A00);
                                                                        if (intentAu5 != null) {
                                                                            c24v.A02.A06().A0B(activity, intentAu5);
                                                                            if (c4c7.D7m()) {
                                                                                activity.finish();
                                                                            }
                                                                        }
                                                                        i4 = -1450787190;
                                                                    }
                                                                }
                                                            }
                                                            C02M.A00(i4);
                                                            C02M.A00(533836832);
                                                            ((C1HN) this.A04.get()).A00(14);
                                                        } catch (Throwable th9) {
                                                            C02M.A00(-596546994);
                                                            throw th9;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        i3 = -499922799;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    i3 = -1040754115;
                                                }
                                            } catch (Throwable th12) {
                                                th = th12;
                                                i3 = -1231128047;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            i3 = 288382951;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        i3 = 1175521200;
                                    }
                                } catch (Throwable th15) {
                                    th = th15;
                                    i3 = -455768430;
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                i3 = -1465647295;
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            i3 = -2100433344;
                        }
                    }

                    @Override // p000X.C49N
                    public void CQf() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void CSI() {
                        this.A04.get();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
                    @Override // p000X.C49N
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean CTb(Activity activity, Throwable th) {
                        int iA00;
                        ApiErrorResult apiErrorResult;
                        C33621cL c33621cL = (C33621cL) this.A0T.get();
                        C24750yX.A0G(activity, 0);
                        FbUserSession fbUserSessionA04 = C1BN.A04(activity);
                        C33641cN c33641cN = (C33641cN) C273418w.A0D(c33621cL.A00);
                        boolean z = false;
                        C24750yX.A0G(fbUserSessionA04, 0);
                        if (!(activity instanceof InterfaceC33671cR)) {
                            C0M4 c0m4 = c33641cN.A0F.A00;
                            c0m4.get();
                            if (C64952ws.A00(th)) {
                                new C3D7();
                                c0m4.get();
                                if (th instanceof ServiceException) {
                                    ServiceException serviceException = (ServiceException) th;
                                    iA00 = (serviceException.errorCode != EnumC37701k2.API_ERROR || (apiErrorResult = (ApiErrorResult) serviceException.result.A0A()) == null) ? 1 : apiErrorResult.A00();
                                    C33641cN.A01(activity, c33641cN, fbUserSessionA04, th.getMessage(), iA00);
                                    z = true;
                                } else {
                                    if (th.getCause() != null && th.getCause().getCause() != null && (th.getCause().getCause() instanceof TigonErrorException)) {
                                        iA00 = ((TigonErrorException) th.getCause().getCause()).tigonError.domainErrorCode;
                                    }
                                    C33641cN.A01(activity, c33641cN, fbUserSessionA04, th.getMessage(), iA00);
                                    z = true;
                                }
                            }
                        }
                        C1HN c1hn = (C1HN) this.A04.get();
                        if (z) {
                            c1hn.A00(1);
                            return true;
                        }
                        c1hn.A00(1);
                        return false;
                    }

                    @Override // p000X.C4GX
                    public void CVj(Activity activity) throws Throwable {
                        int i3;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onStart[AuthAppLockState.onStart]", 1613198036);
                        try {
                            C461120t c461120t = (C461120t) this.A0C.get();
                            C24750yX.A0G(activity, 0);
                            c461120t.A04(activity);
                            C461120t.A00(activity, c461120t, true);
                            if (c461120t.A01) {
                                c461120t.A00++;
                                c461120t.A01 = false;
                            } else {
                                if (!c461120t.A02) {
                                    if (c461120t.A00 == 0) {
                                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                                        FbUserSession fbUserSession = C19p.A07;
                                        C1BN.A06(interfaceC90234Iy);
                                        c461120t.A03();
                                    }
                                    c461120t.A00++;
                                }
                                c461120t.A02 = false;
                            }
                            C02M.A00(1438490773);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onStart[MessagingLoggerActivityListener.onStart]", 423990672);
                            try {
                                C40911qa c40911qa = (C40911qa) this.A0S.get();
                                C40921qb c40921qb = c40911qa.A01;
                                c40921qb.A00(activity, c40911qa.A00);
                                synchronized (c40921qb) {
                                }
                                InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                                String simpleName = activity.getClass().getSimpleName();
                                C24750yX.A0C(simpleName);
                                Uri data = activity.getIntent().getData();
                                String authority = data != null ? data.getAuthority() : null;
                                Intent intent = activity.getIntent();
                                C24750yX.A0C(intent);
                                interfaceC875945wA00.Cjl(new ActivityStart(A00(intent), simpleName, authority, activity.getIntent().getStringExtra("trigger"), activity.getIntent().getStringExtra("fb_app_switch_to_messenger_qpl_join_id"), activity.getIntent().getBooleanExtra("is_from_fb4a", false)));
                                C02M.A00(1996657029);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onStart[ActivityStackManager.onStart]", -1164079362);
                                try {
                                    ActivityStackManager activityStackManager = (ActivityStackManager) this.A05.get();
                                    long jNow = ((InterfaceC17960lN) activityStackManager.A02.get()).now();
                                    LinkedList linkedList = activityStackManager.A04;
                                    synchronized (linkedList) {
                                        Map map = activityStackManager.A05;
                                        C461220v c461220v = (C461220v) map.get(activity);
                                        if (c461220v == null) {
                                            c461220v = new C461220v(activity);
                                            map.put(activity, c461220v);
                                            linkedList.add(c461220v);
                                        }
                                        if (jNow != Long.MIN_VALUE) {
                                            synchronized (c461220v) {
                                                c461220v.A00 = jNow;
                                            }
                                        }
                                        Collections.sort(linkedList, C461220v.A02);
                                    }
                                    activityStackManager.A01();
                                    C02M.A00(1691689716);
                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onStart[DialtoneActivityListenerImpl.onStart]", 1372697950);
                                    try {
                                        C461520y c461520y = (C461520y) this.A0J.get();
                                        synchronized (c461520y) {
                                            if (c461520y.A02.A0R() && !c461520y.A05 && (!c461520y.A04 || !c461520y.A06)) {
                                                synchronized (c461520y) {
                                                }
                                            }
                                            c461520y.A06 = false;
                                            c461520y.A00++;
                                        }
                                        C02M.A00(-1232817636);
                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onStart[AppStartupNotifierActivityListener.onStarted]", -1256571950);
                                        try {
                                            C1cU c1cU = (C1cU) ((C33691cT) this.A0A.get()).A00.get();
                                            long jNow2 = C1cU.A00(c1cU).now();
                                            c1cU.A01 = jNow2;
                                            C1cU.A01(c1cU, jNow2);
                                            C02M.A00(674120517);
                                            ((C1HN) this.A04.get()).A00(5);
                                        } catch (Throwable th) {
                                            th = th;
                                            i3 = 1451665579;
                                            C02M.A00(i3);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i3 = -1620543539;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    i3 = -30836935;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                i3 = -774846185;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            i3 = 50106337;
                        }
                    }

                    @Override // p000X.C4GX
                    public void CWu(Activity activity) throws Throwable {
                        int i3;
                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onStop[AuthAppLockState.onStop]", 1277612113);
                        try {
                            C461120t c461120t = (C461120t) this.A0C.get();
                            C24750yX.A0G(activity, 0);
                            C461120t.A00(activity, c461120t, false);
                            if (c461120t.A01) {
                                c461120t.A00--;
                            } else {
                                if (c461120t.A03) {
                                    try {
                                        PackageManager packageManager = activity.getPackageManager();
                                        if (packageManager != null) {
                                            String str = ((PackageItemInfo) packageManager.getActivityInfo(activity.getComponentName(), 0)).name;
                                            C24750yX.A0F(str);
                                            if (AbstractC18130li.A0V(str, "InCallActivity", false)) {
                                                c461120t.A00++;
                                            }
                                        }
                                    } catch (PackageManager.NameNotFoundException unused) {
                                    }
                                }
                                boolean zIsChangingConfigurations = activity.isChangingConfigurations();
                                c461120t.A02 = zIsChangingConfigurations;
                                if (!zIsChangingConfigurations) {
                                    int i4 = c461120t.A00 - 1;
                                    c461120t.A00 = i4;
                                    if (i4 == 0) {
                                        c461120t.A02();
                                    }
                                }
                            }
                            C02M.A00(-1028763674);
                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onStop[MessagingLoggerActivityListener.onStop]", -382905318);
                            try {
                                C40921qb c40921qb = ((C40911qa) this.A0S.get()).A01;
                                c40921qb.A01 = c40921qb.A04.now();
                                InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                                String simpleName = activity.getClass().getSimpleName();
                                C24750yX.A0C(simpleName);
                                interfaceC875945wA00.Cjl(new ActivityStop(AbstractC10760Rg.A0Z(simpleName, "/activity/stop")));
                                C02M.A00(1797843461);
                                C02M.A05("CollectiveLifetimeActivityListenerImpl.onStop[ChatHeadsActivityListener.onStop]", 1810862662);
                                try {
                                    C24E c24e = (C24E) this.A0F.get();
                                    C0M4 c0m4 = c24e.A00.A00;
                                    if (((Activity) ((C24J) c0m4.get()).A00.get()) == activity) {
                                        if (activity.isChangingConfigurations()) {
                                            ((C24J) c0m4.get()).A00 = new WeakReference(null);
                                        } else {
                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(activity, null, 65552);
                                            FbUserSession fbUserSession = C19p.A07;
                                            C24E.A00(C1BN.A06(interfaceC90234Iy), c24e);
                                        }
                                    }
                                    C02M.A00(517933926);
                                    C02M.A05("CollectiveLifetimeActivityListenerImpl.onStop[FbMobileConfigLifecycleRegistrar.onEnterBackground]", 706001840);
                                    try {
                                        ((C84143vc) ((FbMobileConfigLifecycleRegistrar) this.A0L.get()).A00.A00.get()).A00.A00.get();
                                        if (!C19510oB.A09()) {
                                            C94884cN.A00((C94884cN) C272118f.A01(131094), "Background Emergency Push Restart");
                                        }
                                        C02M.A00(1485727761);
                                        C02M.A05("CollectiveLifetimeActivityListenerImpl.onStop[DialtoneActivityListenerImpl.onStop]", -2077594550);
                                        try {
                                            C461520y c461520y = (C461520y) this.A0J.get();
                                            synchronized (c461520y) {
                                                c461520y.A05 = false;
                                                int i5 = c461520y.A00 - 1;
                                                c461520y.A00 = i5;
                                                if (i5 < 1) {
                                                    c461520y.A04 = c461520y.A02.A0R();
                                                }
                                            }
                                            C02M.A00(1348317971);
                                            C02M.A05("CollectiveLifetimeActivityListenerImpl.onStop[AppStartupNotifierActivityListener.onStopped]", 1239735573);
                                        } catch (Throwable th) {
                                            th = th;
                                            i3 = -1888354126;
                                        }
                                        try {
                                            C1cU c1cU = (C1cU) ((C33691cT) this.A0A.get()).A00.get();
                                            long jNow = C1cU.A00(c1cU).now();
                                            c1cU.A02 = jNow;
                                            C1cU.A01(c1cU, jNow);
                                            C02M.A00(903058701);
                                            ((C1HN) this.A04.get()).A00(6);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i3 = 1216460725;
                                            C02M.A00(i3);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i3 = 31419749;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i3 = 1706068567;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i3 = -1453184994;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i3 = 320374657;
                        }
                    }

                    @Override // p000X.C49N
                    public void CaI() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void Cbm() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void Cd0(Activity activity) {
                        ((C1GO) this.A0B.get()).A0H(activity);
                        ((C1HN) this.A04.get()).A00(1);
                    }

                    @Override // p000X.C49N
                    public void Cd3(Activity activity) {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void Ceu() {
                        this.A04.get();
                    }

                    @Override // p000X.C49N
                    public void onSaveInstanceState(Bundle bundle) {
                        String str = ((C33641cN) ((C33621cL) this.A0T.get()).A00.A00.get()).A07;
                        if (str != null && !str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                            bundle.putString("loggedInUser", str);
                        }
                        ((C1HN) this.A04.get()).A00(1);
                    }
                };
            case 331:
                return new C467223t();
            case 383:
                return new InterfaceC76653fj() { // from class: X.2EY
                    public final C0M4 A00 = new C271818c(65727);

                    private synchronized ArrayList A00() {
                        ArrayList arrayListA0t;
                        arrayListA0t = AnonymousClass001.A0t();
                        C2OZ c2oz = (C2OZ) C272118f.A01(131132);
                        if (c2oz instanceof InterfaceC76653fj) {
                            arrayListA0t.add(c2oz);
                        } else {
                            C18N.A0I(this.A00).DBR("LowSpaceAware", "LowSpaceAware annotation used without implementing DiskTrimmable");
                        }
                        FbTrashManager fbTrashManager = (FbTrashManager) C272118f.A01(131851);
                        if (fbTrashManager instanceof InterfaceC76653fj) {
                            arrayListA0t.add(fbTrashManager);
                        } else {
                            C18N.A0I(this.A00).DBR("LowSpaceAware", "LowSpaceAware annotation used without implementing DiskTrimmable");
                        }
                        return arrayListA0t;
                    }

                    @Override // p000X.InterfaceC76653fj
                    public synchronized void trimToMinimum() {
                        Iterator it = A00().iterator();
                        while (it.hasNext()) {
                            try {
                                ((InterfaceC76653fj) it.next()).trimToMinimum();
                            } catch (Exception e) {
                                C18N.A0I(this.A00).softReport("GlobalLowSpaceAwareRegistry", e);
                            }
                        }
                    }

                    @Override // p000X.InterfaceC76653fj
                    public synchronized void trimToNothing() {
                        Iterator it = A00().iterator();
                        while (it.hasNext()) {
                            try {
                                ((InterfaceC76653fj) it.next()).trimToNothing();
                            } catch (Exception e) {
                                C18N.A0I(this.A00).softReport("GlobalLowSpaceAwareRegistry", e);
                            }
                        }
                    }
                };
            case 385:
                return new C2Ee();
            case 389:
                final FbUserSession fbUserSession = (FbUserSession) obj;
                return new C45G(fbUserSession) { // from class: X.2M6
                    public FbUserSession A00;
                    public final C0M4 A01;

                    {
                        super((C0C9) C272118f.A01(284), (HT1) C272118f.A01(65574), new C62752sj(1));
                        this.A00 = fbUserSession;
                        Integer num = C1C7.A00;
                        this.A01 = new C29931Lm(fbUserSession, 66053);
                    }

                    private C2N5 A00(ThreadKey threadKey, C2N5 c2n5) {
                        ThreadSummary threadSummary = c2n5.A00;
                        C2MQ c2mq = new C2MQ(threadSummary);
                        ThreadRtcCallInfoData threadRtcCallInfoDataBJ5 = threadSummary.BJ5();
                        C2N8 c2n8 = (C2N8) ((C2N7) this.A01.get()).A04.get(Long.valueOf(threadKey.A0w()));
                        if (c2n8 == null) {
                            return c2n5;
                        }
                        C24750yX.A0G(threadRtcCallInfoDataBJ5, 0);
                        String str = threadRtcCallInfoDataBJ5.A01;
                        String str2 = threadRtcCallInfoDataBJ5.A02;
                        boolean z = c2n8.A02;
                        c2mq.A08(new ThreadRtcCallInfoData(c2n8.A00, str, str2, c2n8.A01, z));
                        return new C2N5(new ThreadSummary(c2mq), c2n5.A01, c2n5.A02);
                    }

                    @Override // p000X.C45G
                    public ThreadKey A05(C5SN c5sn) throws NumberFormatException {
                        Integer num = c5sn.A0p;
                        if (num == null) {
                            Preconditions.checkNotNull(num);
                            throw C0RU.createAndThrow();
                        }
                        int iIntValue = num.intValue();
                        long j = Long.parseLong(c5sn.A1K);
                        Long l = c5sn.A0t;
                        Long lValueOf = Long.valueOf(j);
                        return C2M7.A01(lValueOf, l, lValueOf, iIntValue, Long.parseLong(((FbUserSessionImpl) this.A00).A02));
                    }

                    @Override // p000X.C45G
                    public ThreadKey A06(C50802Ls c50802Ls) throws NumberFormatException {
                        int i3 = c50802Ls.A0C;
                        Integer numValueOf = Integer.valueOf(i3);
                        if (numValueOf == null) {
                            Preconditions.checkNotNull(numValueOf);
                            throw C0RU.createAndThrow();
                        }
                        long j = Long.parseLong(c50802Ls.A1V);
                        Long l = c50802Ls.A0m;
                        Long lValueOf = Long.valueOf(j);
                        return C2M7.A01(lValueOf, l, lValueOf, i3, Long.parseLong(((FbUserSessionImpl) this.A00).A02));
                    }

                    @Override // p000X.C45G
                    public C2N5 A08(C5SN c5sn, Map map) {
                        return A00(A05(c5sn), super.A08(c5sn, map));
                    }

                    @Override // p000X.C45G
                    public C2N5 A09(C50802Ls c50802Ls, List list, Map map) {
                        return A00(A06(c50802Ls), super.A09(c50802Ls, list, map));
                    }
                };
            case 565:
                return C272118f.A01(49582);
            case 566:
                return C272118f.A01(147518);
            case 567:
                return C272118f.A01(16489);
            case 568:
                return A00().A02(EnumC275319x.A01, "Background", 1);
            case 569:
                return A00().A02(EnumC275319x.A02, "BlockingUI", 1);
            case 570:
                C1AS c1as = C1AS.$redex_init_class;
                boolean z = C18P.A0N(FbInjector.A00()).A51;
                C1AX c1ax = (C1AX) C272118f.A01(16450);
                return z ? c1ax.A02(EnumC275319x.A03, "Foreground", 1) : c1ax.A01(EnumC275319x.A03, "Foreground");
            case 571:
                return A00().A02(EnumC275319x.A05, "Normal", 1);
            case 572:
                return A00().A02(EnumC275319x.A04, "Important", 1);
            case 573:
                return A00().A02(EnumC275319x.A07, "Urgent", 1);
            case 574:
                C1AS c1as2 = C1AS.$redex_init_class;
                Executor executor = (Executor) C272118f.A01(16413);
                if (executor instanceof C1AL) {
                    return ((C1AL) executor).A02.Cvf((C4H7) executor);
                }
                return new LWQ("SerialExecutor", new LinkedBlockingQueue(), executor, 1);
            case 575:
                C1AS c1as3 = C1AS.$redex_init_class;
                return C272118f.A01(16939);
            case 576:
                C1AS c1as4 = C1AS.$redex_init_class;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C19q("BugReport-", EnumC275319x.A03.A02()));
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                return MoreExecutors.listeningDecorator(threadPoolExecutor);
            case 577:
                C1AS c1as5 = C1AS.$redex_init_class;
                return (AnonymousClass469) C272118f.A01(16397);
            case 578:
                C1AS c1as6 = C1AS.$redex_init_class;
                return (AnonymousClass469) C272118f.A01(16406);
            case 579:
                return A00().A02(EnumC275319x.A03, "TypeaheadSearch", 2);
            case 580:
                C1AS c1as7 = C1AS.$redex_init_class;
                return AbstractC272018e.A06(16958);
            case 581:
                C1AS c1as8 = C1AS.$redex_init_class;
                C1BT c1bt = (C1BT) C18N.A0n(FbInjector.A00(), 16460);
                C0Js c0Js = (C0Js) C272118f.A01(65750);
                C1BU c1bu = new C1BU(AnonymousClass001.A09(), c1bt);
                C4W1 c4w1 = new C4W1();
                c4w1.A00 = c1bu;
                c4w1.A01 = c0Js;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c4w1;
            case 582:
                return new C27561Aa();
            case 583:
                return new C27611Ah(c45u, AbstractC27601Af.A0f);
            case 584:
                return new C27611Ah(c45u, AbstractC27601Af.A0U);
            case 585:
                return new C27611Ah(c45u, AbstractC27601Af.A2l);
            case 586:
                return new C27611Ah(c45u, AbstractC27601Af.A15);
            case 587:
                return new C27611Ah(c45u, AbstractC27601Af.A2P);
            case 588:
                return new C27611Ah(c45u, AbstractC27601Af.A1Y);
            case 589:
                return new C27611Ah(c45u, AbstractC27601Af.A2c);
            case 590:
                return new C27611Ah(c45u, AbstractC27601Af.A1A);
            case 591:
                return new C27611Ah(c45u, AbstractC27601Af.A2R);
            case 592:
                return new C27611Ah(c45u, AbstractC27601Af.A36);
            case 593:
                boolean z2 = C1FS.A00;
                return C272118f.A01(163986);
            case 594:
                boolean z3 = C1FS.A00;
                C271818c c271818cA00 = C271818c.A00(16422);
                final C271818c c271818cA002 = C271818c.A00(16509);
                final C271818c c271818cA003 = C271818c.A00(16503);
                final C271818c c271818cA004 = C271818c.A00(16504);
                final C271818c c271818cA005 = C271818c.A00(16498);
                C271818c c271818cA006 = C271818c.A00(66262);
                final C271818c c271818cA007 = C271818c.A00(65727);
                final C1FT c1ft = (C1FT) C272118f.A01(16513);
                final C77953jk c77953jk = null;
                final Random random = (Random) AbstractC272018e.A08(null, null, 131137);
                final AwakeTimeSinceBootClock awakeTimeSinceBootClock = (AwakeTimeSinceBootClock) C272118f.A01(65755);
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                C271818c c271818cA008 = C271818c.A00(16521);
                final C4US c4us = new C4US(c271818cA006);
                boolean zUseEnhancedInit = quickPerformanceLoggerGKs.useEnhancedInit();
                if (zUseEnhancedInit) {
                    C0K3 c0k3 = C3TI.A00;
                    c1im = c0k3;
                    if (c0k3 == null) {
                        C3TI c3ti = new C3TI();
                        C3TI.A00 = c3ti;
                        c1im = c3ti;
                    }
                } else {
                    c1im = new C1IM(c271818cA00, (ScheduledExecutorService) C272118f.A01(16429));
                }
                if (quickPerformanceLoggerGKs.isAppIdBasedConfigWithSamplingFallbackEnabled() && quickPerformanceLoggerGKs.isSamplingFallbackEnabled() && C18P.A1Z(C77953jk.A01)) {
                    c77953jk = new C77953jk();
                }
                final C63462u4 c63462u4 = new C63462u4(c271818cA008, 5);
                final C51281OpF c51281OpFA00 = C3KY.A00();
                C3TR c3tr = new C3TR();
                c3tr.A03 = new Callable() { // from class: X.4YA
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C0K3 c0k32 = c1im;
                        InterfaceC12750aj interfaceC12750aj = c271818cA002;
                        InterfaceC12750aj interfaceC12750aj2 = c271818cA003;
                        InterfaceC12750aj interfaceC12750aj3 = c271818cA004;
                        InterfaceC12750aj interfaceC12750aj4 = c271818cA005;
                        InterfaceC12750aj interfaceC12750aj5 = c271818cA007;
                        InterfaceC12750aj interfaceC12750aj6 = c63462u4;
                        C4US c4us2 = c4us;
                        C1FT c1ft2 = c1ft;
                        Random random2 = random;
                        AwakeTimeSinceBootClock awakeTimeSinceBootClock2 = awakeTimeSinceBootClock;
                        C51281OpF c51281OpF = c51281OpFA00;
                        C77953jk c77953jk2 = c77953jk;
                        C91764Qe c91764Qe = new C91764Qe();
                        c91764Qe.A07 = new AtomicReference();
                        c91764Qe.A02 = c0k32;
                        c91764Qe.A08 = interfaceC12750aj;
                        c91764Qe.A0A = interfaceC12750aj2;
                        c91764Qe.A0C = interfaceC12750aj3;
                        c91764Qe.A0B = interfaceC12750aj4;
                        c91764Qe.A09 = interfaceC12750aj5;
                        c91764Qe.A0D = interfaceC12750aj6;
                        c91764Qe.A04 = c4us2;
                        c91764Qe.A05 = c1ft2;
                        c91764Qe.A06 = random2;
                        c91764Qe.A00 = awakeTimeSinceBootClock2;
                        c91764Qe.A01 = c51281OpF;
                        c91764Qe.A03 = c77953jk2;
                        c0k32.execute(new RunnableC92994Xk(c91764Qe));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c91764Qe;
                    }
                };
                if (!zUseEnhancedInit) {
                    c3tr.A00();
                }
                C63462u4 c63462u42 = new C63462u4(c3tr, 4);
                C70713Nd c70713Nd = new C70713Nd();
                C4VP c4vp = new C4VP();
                c4vp.A00 = c1ft;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c70713Nd.A00 = c4vp;
                c70713Nd.A01 = c63462u42;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c3tr.A02 = c70713Nd;
                c3tr.A01 = new C70703Nc();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (quickPerformanceLoggerGKs.isHealthMonitoringEnabled()) {
                    final C271818c c271818cA009 = C271818c.A00(16501);
                    C4D9 c4d9 = new C4D9() { // from class: X.3TP
                        @Override // p000X.C4D9
                        public void AHP(long j, int i3, boolean z4) {
                            ((InterfaceC25060zl) c271818cA009.get()).CqU(j, i3, z4);
                        }

                        @Override // p000X.C4D9
                        public void AHQ(long j, int i3, boolean z4) {
                            ((InterfaceC25060zl) c271818cA009.get()).CqV(j, i3, z4);
                        }
                    };
                    if (c3tr.A05 == null) {
                        synchronized (c3tr) {
                            if (c3tr.A05 == null) {
                                c3tr.A00 = c4d9;
                            } else {
                                c3tr.A05.A01(c4d9);
                            }
                        }
                        InterfaceC88944Cu interfaceC88944Cu = new InterfaceC88944Cu() { // from class: X.3TQ
                            @Override // p000X.InterfaceC88944Cu
                            public void Bwx() {
                                QPLXplatInitializerImpl.initHybrid();
                                QPLXplatInitializerImpl.onConfigBeenUpdatedNative();
                            }
                        };
                        if (c3tr.A05 == null) {
                            synchronized (c3tr) {
                                if (c3tr.A05 == null) {
                                    c3tr.A04 = interfaceC88944Cu;
                                    return c3tr;
                                }
                            }
                        }
                        c3tr.A05.A0J = interfaceC88944Cu;
                    } else {
                        c3tr.A05.A01(c4d9);
                        InterfaceC88944Cu interfaceC88944Cu2 = new InterfaceC88944Cu() { // from class: X.3TQ
                            @Override // p000X.InterfaceC88944Cu
                            public void Bwx() {
                                QPLXplatInitializerImpl.initHybrid();
                                QPLXplatInitializerImpl.onConfigBeenUpdatedNative();
                            }
                        };
                        if (c3tr.A05 == null) {
                        }
                        c3tr.A05.A0J = interfaceC88944Cu2;
                    }
                }
                return c3tr;
            case 595:
                boolean z4 = C1FS.A00;
                return ((C3TR) C272118f.A01(16978)).A02;
            case 596:
                boolean z5 = C1FS.A00;
                return C272118f.A01(16511);
            case 597:
                boolean z6 = C1FS.A00;
                C271818c c271818cA0010 = C271818c.A00(16510);
                MRF mrf = new MRF();
                mrf.A00 = C271818c.A00(16494);
                mrf.A01 = c271818cA0010;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mrf;
            case 598:
                return Long.valueOf(((FbSharedPreferences) C272118f.A01(65663)).AxM(AbstractC56222fA.A0C, 3600000L));
            case 599:
                return ((C28361Dy) C272118f.A01(66015)).A00((ExecutorService) C272118f.A01(16432));
            case 600:
                return C272118f.A01(16983);
            case 601:
                C33851ct c33851ct = new C33851ct();
                c33851ct.A00 = c45u.BBz();
                return c33851ct;
            case 602:
                C42431th c42431th = new C42431th();
                AbstractC272018e.A0E(82569);
                c42431th.A00 = c45u.BBz();
                return c42431th;
            case 603:
                return new C23A();
            case 604:
                return new C51042Np();
            case 605:
                return new C59902nl(c45u);
            case 606:
                C02I c02i = (C02I) C272118f.A01(65599);
                C59952nq c59952nq = (C59952nq) C18N.A0n(C18N.A0D(), 65915);
                C60802pI c60802pI = (C60802pI) C272118f.A01(16885);
                C272118f.A01(65933);
                C056302e c056302e = (C056302e) C272118f.A01(66309);
                C1BN.A09();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                String str = mobileConfigUnsafeContext.Ac4(2342159955588558763L) ? "control" : mobileConfigUnsafeContext.Ac4(36316946374930348L) ? "treatment" : null;
                C18Q.A0W(c02i, c59952nq, c60802pI);
                C24750yX.A0G(c056302e, 5);
                C3By c3By = new C3By();
                c3By.A03 = c02i;
                c3By.A01 = c59952nq;
                c3By.A02 = c60802pI;
                c3By.A04 = BuildConfig.VERSION_NAME;
                c3By.A00 = c056302e;
                c3By.A05 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C70693Nb c70693Nb = new C70693Nb();
                c70693Nb.A00 = c3By;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c70693Nb;
            case 607:
                Context contextA00 = FbInjector.A00();
                C59952nq c59952nq2 = (C59952nq) C18N.A0n(C18N.A0D(), 65915);
                C02I c02i2 = (C02I) C272118f.A01(65599);
                C24750yX.A0F(contextA00);
                Object systemService = contextA00.getSystemService("connectivity");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                return new C60862pP(contextA00, (ConnectivityManager) systemService, c59952nq2, c02i2);
            case 608:
                C60862pP c60862pP = (C60862pP) C272118f.A01(16991);
                C60812pJ c60812pJ = (C60812pJ) C272118f.A01(16884);
                Executor executor2 = (Executor) C272118f.A01(16422);
                InterfaceC76383fE interfaceC76383fE = (InterfaceC76383fE) C272118f.A01(16886);
                C59952nq c59952nq3 = (C59952nq) AbstractC272018e.A08(C18N.A0D(), null, 65915);
                AbstractC272018e.A08(C18N.A0D(), null, 65915);
                C02I c02i3 = (C02I) C272118f.A01(65599);
                C056302e c056302e2 = (C056302e) C272118f.A01(66309);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                Object objA01 = C272118f.A01(16894);
                C1GO c1go = (C1GO) C272118f.A01(65725);
                C0NH c0nhA0O = C18P.A0O();
                C60802pI c60802pI2 = (C60802pI) C272118f.A01(16885);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(new C60822pK(c0nhA0O));
                linkedHashSet.add(new C60832pL(c056302e2, c59952nq3, lightweightQuickPerformanceLogger, interfaceC76383fE, new C3H0(c1go), c02i3));
                linkedHashSet.add(objA01);
                linkedHashSet.add(new C2pN(c056302e2, c60802pI2));
                linkedHashSet.add(new C60852pO());
                C24750yX.A0J(c60862pP, c60812pJ);
                C18P.A1K(executor2, interfaceC76383fE);
                C24750yX.A0G(c59952nq3, 6);
                C3IZ c3iz = new C3IZ();
                c3iz.A04 = linkedHashSet;
                c3iz.A01 = c60862pP;
                c3iz.A03 = c60812pJ;
                c3iz.A05 = executor2;
                c3iz.A02 = interfaceC76383fE;
                c3iz.A00 = c59952nq3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3iz;
            case 609:
                Context contextA002 = FbInjector.A00();
                C24750yX.A0F(contextA002);
                C60282oO c60282oO = (C60282oO) C272118f.A01(16895);
                C18P.A1I(contextA002, c60282oO);
                C49838O0q c49838O0q = new C49838O0q();
                c49838O0q.A00 = contextA002;
                c49838O0q.A01 = c60282oO;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c49838O0q;
            case 610:
                return new LanguagePackCleanJob();
            case 611:
                return new C61612qq(c45u, 18);
            default:
                throw new RuntimeException(AnonymousClass000.A00(5).concat(String.valueOf(i2)));
        }
    }

    public static Object A04(int i, C45U c45u, Object obj) throws Throwable {
        int i2;
        int i3 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i3) {
            case 1:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0G(contextA00, 0);
                C16390h0 c16390h0A01 = C16320gt.A01(contextA00);
                C16390h0 c16390h0A012 = C16320gt.A01(contextA00);
                C16390h0 c16390h0A013 = C16320gt.A01(contextA00);
                if (!c16390h0A01.A3Q && !c16390h0A012.A3P && !c16390h0A013.A4c) {
                    return null;
                }
                C57832iR c57832iR = (C57832iR) C272118f.A01(16833);
                c57832iR.getClass();
                return new C77933ji(new C79583mt(c57832iR));
            case 2:
                C02M.A05("CombinedThreadPoolModule.provideCombinedThreadPoolCreate", 391522061);
                try {
                    InterfaceC89034De interfaceC89034De = (InterfaceC89034De) AnonymousClass192.A00.A01();
                    C02M.A00(-1343620689);
                    return interfaceC89034De;
                } catch (Throwable th) {
                    th = th;
                    i2 = 177847523;
                    break;
                }
            case 3:
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0G(contextA002, 0);
                if (!C16320gt.A01(contextA002).A3P) {
                    return null;
                }
                Object objA01 = C272118f.A01(16385);
                if (objA01 != null) {
                    return objA01;
                }
                Preconditions.checkNotNull(objA01);
                throw C0RU.createAndThrow();
            case 4:
                return new AnonymousClass193();
            case 5:
                return new AnonymousClass197();
            case 6:
                return new MessengerSessionlessMCPContext();
            case 7:
                C02M.A05("MobileConfigInitModule.provideMobileConfig", 842112255);
                try {
                    InterfaceC76703fo interfaceC76703fo = (InterfaceC76703fo) C1AI.A00.A01();
                    C02M.A00(-962383555);
                    return interfaceC76703fo;
                } catch (Throwable th2) {
                    th = th2;
                    i2 = -157268414;
                    break;
                }
            case 8:
                C02M.A05("MobileConfigInitModule.provideSessionlessMobileConfig", -803532258);
                try {
                    InterfaceC76703fo interfaceC76703fo2 = (InterfaceC76703fo) C1AI.A01.A01();
                    C02M.A00(296107878);
                    return interfaceC76703fo2;
                } catch (Throwable th3) {
                    th = th3;
                    i2 = -881697545;
                    break;
                }
            case 9:
                Boolean bool = (Boolean) AbstractC272018e.A08(null, null, 16395);
                AbstractC272018e.A08(null, null, 111);
                AbstractC272018e.A08(null, null, 66194);
                AbstractC272018e.A08(null, null, 66103);
                Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA003);
                long j = C16320gt.A01(contextA003).A1s;
                boolean z = C272118f.A01(131141) == C02P.A0D;
                AbstractC272018e.A08(null, null, 66103);
                Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA004);
                boolean z2 = C16320gt.A01(contextA004).A8M;
                MobileConfigManagerParamsHolder mobileConfigManagerParamsHolder = new MobileConfigManagerParamsHolder();
                mobileConfigManagerParamsHolder.setConsistencyLoggingEveryNSec(j);
                mobileConfigManagerParamsHolder.setShouldUseOTAResource(z);
                mobileConfigManagerParamsHolder.setUsePartialAndFullSyncFetch(true);
                mobileConfigManagerParamsHolder.setShouldIncludeStableSpecWithExposure(z2);
                mobileConfigManagerParamsHolder.setEnableBlnSchema(true);
                new MobileConfigCoreParams().setMCListEnabled(false);
                if (bool.booleanValue()) {
                    mobileConfigManagerParamsHolder.setQueryHashOptimization(false);
                }
                mobileConfigManagerParamsHolder.setUniverseType(0);
                return mobileConfigManagerParamsHolder;
            case 10:
                String strA04 = C17890lF.A00().A04();
                if (strA04 != null) {
                    if (strA04.equals("vr_calling")) {
                        return EnumC27731Au.VR_CALLING;
                    }
                    if (strA04.equals("vr_orca_push")) {
                        return EnumC27731Au.VR_PUSH;
                    }
                }
                return EnumC27731Au.NONE;
            case 11:
                return false;
            case 12:
                C1AS c1as = C1AS.$redex_init_class;
                return new Handler((Looper) AbstractC272018e.A08(null, null, 16402));
            case 13:
                C1AS c1as2 = C1AS.$redex_init_class;
                C1AX c1ax = (C1AX) C272118f.A01(16450);
                C272118f.A01(16451);
                return c1ax.A02(EnumC275319x.A05, RunnableC119325ju.__redex_internal_original_name, 8);
            case 14:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C1AS c1as3 = C1AS.$redex_init_class;
                return C272118f.A01(16399);
            case 15:
                C1AS c1as4 = C1AS.$redex_init_class;
                return new C1BU(new Handler(Looper.getMainLooper()), (C1BT) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16460));
            case 16:
                C1AS c1as5 = C1AS.$redex_init_class;
                HandlerThread handlerThreadA01 = ((C1BC) C272118f.A01(16458)).A01("BgHandler");
                handlerThreadA01.start();
                return handlerThreadA01;
            case 17:
                C1AS c1as6 = C1AS.$redex_init_class;
                return ((HandlerThread) C272118f.A01(16400)).getLooper();
            case 18:
                C1AS c1as7 = C1AS.$redex_init_class;
                return Looper.getMainLooper();
            case 19:
                C1AS c1as8 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A01(EnumC275319x.A02, "BlockingUI");
            case 20:
                C1AS c1as9 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A02, "BlockingUISingleThreadExecutorService", 1);
            case 21:
                C1AS c1as10 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A07, "UrgentSingleThreadExecutorService", 1);
            case 22:
                C1AS c1as11 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A01, "BackgroundExecutor", ((C1AZ) C272118f.A01(16451)).A00);
            case 23:
                C1AS c1as12 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A03, "ForegroundExecutor", ((C1AZ) C272118f.A01(16451)).A01);
            case 24:
                C1AS c1as13 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A04, "ImportantExecutor", ((C1AZ) C272118f.A01(16451)).A02);
            case 25:
            case 31:
                C1AS c1as14 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A03(EnumC275319x.A01, "SingleBackgdSch");
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C1AS c1as15 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A03(EnumC275319x.A05, "SingleSch");
            case 27:
                C1AS c1as16 = C1AS.$redex_init_class;
                return new C1BU(new Handler((Looper) AbstractC272018e.A08(null, null, 16401)), (C1BT) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16460));
            case 28:
                C1AS c1as17 = C1AS.$redex_init_class;
                return new C36811iP(new Handler(Looper.getMainLooper()), (C1BT) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16460));
            case 29:
                C1AS c1as18 = C1AS.$redex_init_class;
                return C272118f.A01(16408);
            case 30:
                C1AS c1as19 = C1AS.$redex_init_class;
                return C272118f.A01(16397);
            case 32:
                C1AS c1as20 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A03(EnumC275319x.A03, "ForegroundSingleSch");
            case 34:
                C1AS c1as21 = C1AS.$redex_init_class;
                return new Handler((Looper) AbstractC272018e.A08(null, null, 16401));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C1AS c1as22 = C1AS.$redex_init_class;
                return AbstractC272018e.A08(null, null, 16415);
            case 36:
                C1AS c1as23 = C1AS.$redex_init_class;
                return AbstractC272018e.A08(null, null, 16417);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 61:
                C1AS c1as24 = C1AS.$redex_init_class;
                return C272118f.A01(16406);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C1AS c1as25 = C1AS.$redex_init_class;
                return C272118f.A01(16407);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C1AS c1as26 = C1AS.$redex_init_class;
                return C272118f.A01(16467);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C1AS c1as27 = C1AS.$redex_init_class;
                Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0G(contextA005, 0);
                return C16320gt.A01(contextA005).A3D ? AbstractC272018e.A06(67181) : AbstractC272018e.A08(null, null, 16720);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 49:
            case 52:
            case 53:
                C1AS c1as28 = C1AS.$redex_init_class;
                return C272118f.A01(16411);
            case 44:
                C1AS c1as29 = C1AS.$redex_init_class;
                return AbstractC272018e.A08(null, null, 16416);
            case 45:
                C1AS c1as30 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A01(EnumC275319x.A05, "Shared");
            case 46:
                C1AS c1as31 = C1AS.$redex_init_class;
                return AbstractC272018e.A08(null, null, 16405);
            case 47:
                C1AS c1as32 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A01(EnumC275319x.A01, "Shared");
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C1AS c1as33 = C1AS.$redex_init_class;
                C1AX c1ax2 = (C1AX) C272118f.A01(16450);
                EnumC275319x enumC275319x = EnumC275319x.A01;
                C02M.A05("ExecutorFactory.createSerialNonUserAwareExecutor", -205639550);
                try {
                    C1JL c1jlALn = ((InterfaceC89034De) c1ax2.A00.get()).ALn(null, enumC275319x, "AnalyticsThread");
                    C02M.A00(181632389);
                    return c1jlALn;
                } catch (Throwable th4) {
                    th = th4;
                    i2 = -246600497;
                    break;
                }
            case 51:
                C1AS c1as34 = C1AS.$redex_init_class;
                return C272118f.A01(16481);
            case 54:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 65:
                C1AS c1as35 = C1AS.$redex_init_class;
                return C272118f.A01(16412);
            case 55:
                C1AS c1as36 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A01(EnumC275319x.A03, "Shared");
            case 57:
                C1AS c1as37 = C1AS.$redex_init_class;
                return C272118f.A01(16403);
            case 58:
                C1AS c1as38 = C1AS.$redex_init_class;
                Executor executor = (Executor) C272118f.A01(16414);
                if (executor instanceof C1AL) {
                    return ((C1AL) executor).A02.Cvf((C4H7) executor);
                }
                return new LWQ("SerialExecutor", new LinkedBlockingQueue(), executor, 1);
            case 59:
                C1AS c1as39 = C1AS.$redex_init_class;
                return AbstractC272018e.A08(null, null, 16409);
            case 60:
                C1AS c1as40 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A03(EnumC275319x.A07, "MqttClientSingleThreadExecutorService");
            case 62:
                C1AS c1as41 = C1AS.$redex_init_class;
                return AbstractC272018e.A08(null, null, 16404);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C1AS c1as42 = C1AS.$redex_init_class;
                return AbstractC272018e.A08(null, null, 16410);
            case 64:
                C1AS c1as43 = C1AS.$redex_init_class;
                return (ScheduledExecutorService) AbstractC272018e.A08(null, null, 16416);
            case 66:
                return new C1AX();
            case 67:
                return new C1AZ();
            case 68:
                return new C27611Ah(c45u, AbstractC27601Af.A1g);
            case 69:
                return new C27611Ah(c45u, AbstractC27601Af.A3A);
            case 70:
                return new C27611Ah(c45u, AbstractC27601Af.A0w);
            case 71:
                return new C27611Ah(c45u, AbstractC27601Af.A1N);
            case 72:
                return new C27611Ah(c45u, AbstractC27601Af.A1d);
            case 73:
                return new C27611Ah(c45u, AbstractC27601Af.A2Q);
            case 74:
                return new C1BC();
            case 75:
                return new C1BI();
            case 76:
                C1BT c1bt = new C1BT();
                c1bt.A00 = c45u.BBz();
                return c1bt;
            case 77:
                return new C27821Bd();
            case 78:
                return new C27911Bm();
            case 79:
                return new C27951Br();
            case 80:
                return new C27961Bs();
            case 81:
                return new BlueServiceOperationFactory() { // from class: X.1Bx
                    public final C61612qq A00;

                    {
                        AbstractC056702i.A00();
                        this.A00 = (C61612qq) AbstractC272018e.A05(16920);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.facebook.fbservice.ops.BlueServiceOperationFactory
                    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
                    public C1ER newInstance(String str, Bundle bundle, int i4, CallerContext callerContext, FbUserSession fbUserSession) {
                        FbUserSession fbUserSessionA06 = fbUserSession;
                        if (str == null) {
                            Preconditions.checkNotNull(str);
                        } else if (bundle != null) {
                            Integer numValueOf = Integer.valueOf(i4);
                            if (numValueOf != null) {
                                Context contextA006 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) (fbUserSession == null ? C18N.A0n(contextA006, 65552) : C1C7.A04(fbUserSession, 65655));
                                if (fbUserSession == null) {
                                    FbUserSession fbUserSession2 = C19p.A07;
                                    fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                }
                                AbstractC272018e.A0F(this.A00);
                                try {
                                    return new C1ER(contextA006, bundle, fbUserSessionA06, interfaceC90234Iy, callerContext, str, i4);
                                } finally {
                                    AbstractC272018e.A0D();
                                }
                            }
                            Preconditions.checkNotNull(numValueOf);
                        } else {
                            Preconditions.checkNotNull(bundle);
                        }
                        throw C0RU.createAndThrow();
                    }

                    @Override // com.facebook.fbservice.ops.BlueServiceOperationFactory
                    public /* bridge */ /* synthetic */ C1ER newInstance(String str, Bundle bundle, int i4, FbUserSession fbUserSession) {
                        return newInstance(str, bundle, i4, null, fbUserSession);
                    }

                    @Override // com.facebook.fbservice.ops.BlueServiceOperationFactory
                    public /* bridge */ /* synthetic */ C1ER newInstance_DEPRECATED(String str, Bundle bundle, int i4, CallerContext callerContext) {
                        return newInstance(str, bundle, i4, callerContext, null);
                    }

                    @Override // com.facebook.fbservice.ops.BlueServiceOperationFactory
                    public /* bridge */ /* synthetic */ C1ER newInstance(String str, Bundle bundle, FbUserSession fbUserSession) {
                        return newInstance(str, bundle, 0, null, fbUserSession);
                    }

                    @Override // com.facebook.fbservice.ops.BlueServiceOperationFactory
                    public /* bridge */ /* synthetic */ C1ER newInstance(String str, Bundle bundle, CallerContext callerContext, FbUserSession fbUserSession) {
                        return newInstance(str, bundle, 0, callerContext, fbUserSession);
                    }
                };
            case 82:
            default:
                return A07(obj, c45u, i3, i);
            case 83:
                return new C1CI();
            case 84:
                return new C28101Ck();
            case 85:
                return new C1D3();
        }
        C02M.A00(i2);
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0680  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(final C45U c45u, int i, int i2, Object obj) {
        boolean z;
        String str;
        String strBGE;
        ArrayList arrayListA0t;
        String lowerCase;
        switch (i) {
            case 472:
                return new C59202lr();
            case 473:
                return new C59222lx();
            case 474:
                return new ZeroNativeRequestInterceptor();
            case 475:
                return new C59252m5();
            case 476:
                return new C59282m8();
            case 477:
                return new C59322mE();
            case 478:
                return new C59342mG();
            case 479:
                return new OmnistoreComponent() { // from class: X.2n4
                    public C51192Og A00;
                    public CollectionName A01;
                    public final C59562n5 A02;
                    public final C59592n8 A03;
                    public final C59582n7 A04;
                    public final C0M4 A05 = new C271918d(67297);
                    public final C0M4 A06;
                    public final C0M4 A07;

                    {
                        this.A06 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 69514);
                        this.A02 = (C59562n5) AbstractC272018e.A05(67644);
                        this.A04 = (C59582n7) C272118f.A01(16864);
                        this.A03 = (C59592n8) C272118f.A01(16865);
                        this.A07 = new C271818c(16494);
                    }

                    private void A00(FbUserSession fbUserSession, List list) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Delta delta = (Delta) it.next();
                            int type = delta.getType();
                            String primaryKey = delta.getPrimaryKey();
                            Preconditions.checkNotNull(primaryKey);
                            if (type == 2) {
                                builder2.add((Object) C18N.A0a(primaryKey));
                            } else {
                                ByteBuffer blob = delta.getBlob();
                                Preconditions.checkNotNull(blob);
                                try {
                                    builder.add((Object) ((A6I) C1C7.A04(fbUserSession, 100803)).A06(primaryKey, blob));
                                } catch (NullPointerException e) {
                                    C18960nH.A09(C2n4.class, "Failed adding user primaryKey: %s", e, primaryKey);
                                }
                            }
                        }
                        C59592n8 c59592n8 = this.A03;
                        ImmutableList immutableListBuild = builder.build();
                        ImmutableList immutableListBuild2 = builder2.build();
                        for (C3L8 c3l8 : c59592n8.A00) {
                            synchronized (c3l8) {
                                Preconditions.checkNotNull(immutableListBuild);
                                Preconditions.checkNotNull(immutableListBuild2);
                                c3l8.A01.get();
                                Preconditions.checkNotNull(immutableListBuild);
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                C48332Ba c48332Ba = (C48332Ba) C1C7.A01(null, c3l8.A04, fbUserSession, 65744);
                                C4GG it2 = immutableListBuild.iterator();
                                while (it2.hasNext()) {
                                    User userA0Z = C18N.A0Z(it2);
                                    User userA00 = c48332Ba.A00(userA0Z.A0n);
                                    if (userA00 != null) {
                                        String[] strArr = C3L8.A06;
                                        int i3 = 0;
                                        do {
                                            String str2 = strArr[i3];
                                            if (("profile_pic_square".equals(str2) && !Objects.equal(userA0Z.A04(), userA00.A04())) || (("aloha_proxy_users_owned".equals(str2) && !Objects.equal(userA0Z.A0w, userA00.A0w)) || (("display_name".equals(str2) && !Objects.equal(userA00.A0a.displayName, userA0Z.A0a.displayName)) || (("is_ig_creator_account".equals(str2) && !Objects.equal(Boolean.valueOf(userA00.A24), Boolean.valueOf(userA0Z.A24))) || (("is_ig_business_account".equals(str2) && !Objects.equal(Boolean.valueOf(userA00.A23), Boolean.valueOf(userA0Z.A23))) || (("first_name".equals(str2) && !Objects.equal(userA00.A0a.firstName, userA0Z.A0a.firstName)) || (("last_name".equals(str2) && !Objects.equal(userA00.A0a.lastName, userA0Z.A0a.lastName)) || (("requires_multiway".equals(str2) && userA00.A2K != userA0Z.A2K) || (("restriction_type".equals(str2) && !Objects.equal(userA00.A0s, userA0Z.A0s)) || (("is_blocked_by_viewer".equals(str2) && !Objects.equal(Boolean.valueOf(userA00.A1v), Boolean.valueOf(userA0Z.A1v))) || (("is_message_blocked_by_viewer".equals(str2) && !Objects.equal(Boolean.valueOf(userA00.A28), Boolean.valueOf(userA0Z.A28))) || (("capabilities".equals(str2) && !Objects.equal(Long.valueOf(userA00.A0N), Long.valueOf(userA0Z.A0N))) || (("capabilities2".equals(str2) && !Objects.equal(Long.valueOf(userA00.A0O), Long.valueOf(userA0Z.A0O))) || ("fb_unblocked_since_timestamp_seconds".equals(str2) && userA00.A0Q != userA0Z.A0Q)))))))))))))) {
                                                builder3.add((Object) userA0Z);
                                                break;
                                            }
                                            i3++;
                                        } while (i3 < 14);
                                    }
                                }
                                ImmutableList immutableListBuild3 = builder3.build();
                                c48332Ba.A02(immutableListBuild3, C3L8.A06);
                                Preconditions.checkNotNull(immutableListBuild3);
                                if (!immutableListBuild3.isEmpty()) {
                                    ImmutableSet immutableSetA08 = ImmutableSet.A08(AbstractC29301Ir.A04(C3L8.A05, immutableListBuild3));
                                    if (!immutableSetA08.isEmpty()) {
                                        ((C2NI) c3l8.A03.get()).A02(AbstractC29301Ir.A02(immutableSetA08));
                                        c3l8.A00.get();
                                    }
                                }
                                C1F6 c1f6 = new C1F6();
                                c1f6.A07(AbstractC29301Ir.A04(C3L8.A05, immutableListBuild));
                                c1f6.A07(immutableListBuild2);
                                ImmutableSet immutableSetBuild = c1f6.build();
                                ((C8ND) C1C7.A01(null, c3l8.A04, fbUserSession, 66355)).A01(immutableSetBuild);
                                C1OF c1of = (C1OF) c3l8.A02.get();
                                ImmutableList immutableListAsList = immutableSetBuild.asList();
                                Intent intentA08 = AnonymousClass001.A08(ECE.A00(457));
                                intentA08.putParcelableArrayListExtra("multiple_user_keys", AnonymousClass001.A0v(immutableListAsList));
                                intentA08.putExtra("calling_class", "UsersUpdatedListenerImpl");
                                C1OF.A02(intentA08, c1of);
                            }
                        }
                    }

                    @Override // p000X.InterfaceC76413fH
                    public IndexedFields BT6(String str2, ByteBuffer byteBuffer) {
                        IndexedFields indexedFields;
                        int i3;
                        int i4;
                        C02M.A07("ContactsOmnistoreComponent#indexObject", str2, 824900421);
                        try {
                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) C1BN.A08(AbstractC272018e.A05(65552));
                            if (fbUserSessionImpl.A04) {
                                C18960nH.A02(C2n4.class, "Trying to index contacts without a logged in users");
                                indexedFields = new IndexedFields();
                                i4 = -1955652553;
                            } else {
                                C205309oe c205309oe = (C205309oe) this.A05.get();
                                String str3 = fbUserSessionImpl.A00;
                                C02M.A05("ContactCollectionIndexer#getAllIndexedFields", 1076993600);
                                try {
                                    indexedFields = new IndexedFields();
                                    C02M.A05("ContactCollectionIndexer#contactFromBlob", -644720043);
                                    try {
                                        Contact contactA04 = A6M.A04(byteBuffer);
                                        C02M.A00(1850039060);
                                        C02M.A05("ContactCollectionIndexer#getAllIndexedFields:writeAllIndexesForContact", -1623750553);
                                        try {
                                            C176568Mi c176568Mi = c205309oe.A00;
                                            AAK aak = new AAK();
                                            aak.A00 = indexedFields;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c176568Mi.A03(contactA04, aak);
                                            C02M.A00(1421622191);
                                            C02M.A05("ContactCollectionIndexer#addOmnistoreSpecificIndexes", -624065920);
                                        } catch (Throwable th) {
                                            th = th;
                                            i3 = 684698593;
                                        }
                                        try {
                                            indexedFields.addFieldValue(AbstractC93724aA.A00(444), Integer.toString(contactA04.mContactProfileType.dbValue));
                                            int iOrdinal = EnumC32504FMx.A00(contactA04, str3).ordinal();
                                            int i5 = 1;
                                            if (iOrdinal != 0) {
                                                int i6 = 2;
                                                if (iOrdinal == 1) {
                                                    i5 = i6;
                                                } else {
                                                    if (iOrdinal != 2) {
                                                        i5 = 4;
                                                        if (iOrdinal == 4) {
                                                            i6 = 5;
                                                        }
                                                    } else {
                                                        i6 = 3;
                                                    }
                                                    i5 = i6;
                                                }
                                            }
                                            indexedFields.addFieldValue("link_type", Integer.toString(i5));
                                            indexedFields.addFieldValue("fbid", contactA04.mProfileFbid);
                                            indexedFields.addFieldValue("pushable_tristate", Integer.toString(contactA04.mIsMobilePushable.getDbValue()));
                                            boolean z2 = contactA04.mIsMessengerUser;
                                            String str4 = ConstantsKt.CAMERA_ID_BACK;
                                            String str5 = ConstantsKt.CAMERA_ID_FRONT;
                                            if (z2) {
                                                str5 = ConstantsKt.CAMERA_ID_BACK;
                                            }
                                            indexedFields.addFieldValue("messenger_user", str5);
                                            indexedFields.addFieldValue("in_contact_list", ConstantsKt.CAMERA_ID_FRONT);
                                            indexedFields.addFieldValue(AnonymousClass000.A00(124), contactA04.mContactRelationshipStatus.name());
                                            float f = contactA04.mCommunicationRank;
                                            String str6 = ConstantsKt.CAMERA_ID_FRONT;
                                            if (f == 0.0f) {
                                                str6 = ConstantsKt.CAMERA_ID_BACK;
                                            }
                                            indexedFields.addFieldValue("zero_communication_rank", str6);
                                            String strA00 = AnonymousClass000.A00(134);
                                            boolean z3 = contactA04.mIsMemorialized;
                                            String str7 = ConstantsKt.CAMERA_ID_FRONT;
                                            if (z3) {
                                                str7 = ConstantsKt.CAMERA_ID_BACK;
                                            }
                                            indexedFields.addFieldValue(strA00, str7);
                                            indexedFields.addFieldValue("viewer_connection_status", "UNSET_OR_UNRECOGNIZED_ENUM_VALUE");
                                            indexedFields.addFieldValue(AnonymousClass000.A00(149), contactA04.mViewerIGFollowStatus.name());
                                            boolean z4 = contactA04.mIsPartial;
                                            String str8 = ConstantsKt.CAMERA_ID_FRONT;
                                            if (z4) {
                                                str8 = ConstantsKt.CAMERA_ID_BACK;
                                            }
                                            indexedFields.addFieldValue("is_partial", str8);
                                            indexedFields.addFieldValue(AnonymousClass000.A00(193), Byte.toString((byte) 0));
                                            C26W c26w = contactA04.mContactProfileType;
                                            C26W c26w2 = C26W.A0D;
                                            String str9 = ConstantsKt.CAMERA_ID_FRONT;
                                            if (c26w == c26w2) {
                                                str9 = ConstantsKt.CAMERA_ID_BACK;
                                            }
                                            indexedFields.addFieldValue("is_parent_approved_user", str9);
                                            String strA002 = AnonymousClass000.A00(135);
                                            boolean z5 = contactA04.mIsViewerManagingParent;
                                            String str10 = ConstantsKt.CAMERA_ID_FRONT;
                                            if (z5) {
                                                str10 = ConstantsKt.CAMERA_ID_BACK;
                                            }
                                            indexedFields.addFieldValue(strA002, str10);
                                            if (!contactA04.mIsFavoriteMessengerContact) {
                                                str4 = ConstantsKt.CAMERA_ID_FRONT;
                                            }
                                            indexedFields.addFieldValue("is_favorite_messenger_contact", str4);
                                            indexedFields.addFieldValue(AbstractC93724aA.A00(995), String.valueOf(contactA04.mBirthdayDay));
                                            indexedFields.addFieldValue(AbstractC93724aA.A00(996), String.valueOf(contactA04.mBirthdayMonth));
                                            C02M.A00(-1230629694);
                                            C02M.A00(-1111792902);
                                            i4 = 2013404115;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i3 = 366933467;
                                            C02M.A00(i3);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i3 = 1598665874;
                                    }
                                } catch (Throwable th4) {
                                    C02M.A00(-458532582);
                                    throw th4;
                                }
                            }
                            C02M.A00(i4);
                            return indexedFields;
                        } catch (Throwable th5) {
                            C02M.A00(2128014171);
                            throw th5;
                        }
                    }

                    @Override // p000X.InterfaceC76413fH
                    public void Bzx() {
                        Preconditions.checkNotNull(this.A00, "mDeltas should have been init in onDeltaClusterStarted()");
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf(this.A00.values());
                        this.A00 = null;
                        A00(C1BN.A01(), immutableListCopyOf);
                    }

                    @Override // p000X.InterfaceC76413fH
                    public void Bzy() {
                        this.A00 = new C51192Og(4);
                    }

                    @Override // p000X.InterfaceC76413fH
                    public void Bzz(List list) {
                        list.size();
                        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
                        if (((FbUserSessionImpl) fbUserSessionA08).A04) {
                            C18960nH.A02(C2n4.class, "Recevied contacts deltas without a logged in user.");
                            return;
                        }
                        MQK mqk = (MQK) AbstractC272018e.A08(FbInjector.A00(), null, 131429);
                        Iterator it = list.iterator();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        while (it.hasNext()) {
                            Delta delta = (Delta) it.next();
                            if (delta.getType() == 1) {
                                arrayListA0t2.add(delta.getPrimaryKey());
                            } else if (delta.getType() == 2) {
                                arrayListA0t3.add(delta.getPrimaryKey());
                            }
                        }
                        C1BN.A0F(null, mqk.A00);
                        if (!arrayListA0t2.isEmpty()) {
                            Intent intentA08 = AnonymousClass001.A08("com.facebook.contacts.ACTION_CONTACT_ADDED");
                            intentA08.putExtra("user_ids", arrayListA0t2);
                            ((C28251Dj) mqk.A01.get()).Cur(intentA08);
                        }
                        if (!arrayListA0t3.isEmpty()) {
                            Intent intentA082 = AnonymousClass001.A08(AbstractC93724aA.A00(134));
                            intentA082.putExtra("user_ids", arrayListA0t3);
                            ((C28251Dj) mqk.A01.get()).Cur(intentA082);
                        }
                        if (this.A00 == null) {
                            A00(fbUserSessionA08, list);
                            return;
                        }
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            Delta delta2 = (Delta) it2.next();
                            this.A00.put(delta2.getPrimaryKey(), delta2);
                        }
                    }

                    @Override // p000X.InterfaceC76413fH
                    public void CUz(int i3) {
                        if (i3 == 2) {
                            C18N.A0V(this.A07).markerStart(26427217);
                        }
                        synchronized (this.A04) {
                        }
                        if (i3 == 2) {
                            C18N.A0V(this.A07).markerEnd(26427217, (short) 2);
                        }
                    }

                    @Override // com.facebook.omnistore.module.OmnistoreComponent
                    public String getCollectionLabel() {
                        return "messenger_contacts_android_v2";
                    }

                    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
                    @Override // com.facebook.omnistore.module.OmnistoreComponent
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void onCollectionAvailable(com.facebook.omnistore.Collection collection) {
                        String strA01;
                        FbUserSession fbUserSessionA01 = C1BN.A01();
                        C59722nQ c59722nQ = (C59722nQ) C1C7.A04(fbUserSessionA01, 16872);
                        synchronized (c59722nQ) {
                            c59722nQ.A00.set(collection);
                        }
                        C0M4 c0m4 = this.A02.A00.A00;
                        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                        C28051Cd c28051Cd = C59562n5.A01;
                        boolean z2 = false;
                        if (fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
                            C18P.A14(c0m4, c28051Cd, false);
                            z2 = true;
                        }
                        C34676GdU c34676GdU = (C34676GdU) this.A06.get();
                        if (!z2 && (strA01 = ((C61612qq) c34676GdU.A00.get()).A00(fbUserSessionA01).A01(AbstractC103994te.A04)) != null) {
                            if (Integer.parseInt(strA01) != 13) {
                                c34676GdU.A01(fbUserSessionA01);
                            }
                        }
                        C59582n7 c59582n7 = this.A04;
                        collection.getSnapshotState();
                        synchronized (c59582n7) {
                        }
                    }

                    @Override // com.facebook.omnistore.module.OmnistoreComponent
                    public synchronized void onCollectionInvalidated() {
                        synchronized (this.A04) {
                        }
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C59722nQ c59722nQ = (C59722nQ) C1C7.A04(C1BN.A06(interfaceC90234Iy), 16872);
                        synchronized (c59722nQ) {
                            if (!c59722nQ.A00.isDone()) {
                                c59722nQ.A00.cancel(false);
                            }
                            c59722nQ.A00 = new SettableFuture();
                        }
                    }

                    @Override // com.facebook.omnistore.module.OmnistoreComponent
                    public C59712nP provideSubscriptionInfo(Omnistore omnistore) {
                        CollectionName.Builder builderCreateCollectionNameBuilder = omnistore.createCollectionNameBuilder(getCollectionLabel());
                        builderCreateCollectionNameBuilder.addSegment((String) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 66270));
                        builderCreateCollectionNameBuilder.addDeviceId();
                        CollectionName collectionNameBuild = builderCreateCollectionNameBuilder.build();
                        this.A01 = collectionNameBuild;
                        Integer num = C0RG.A01;
                        if (collectionNameBuild != null) {
                            return new C59712nP(collectionNameBuild, num);
                        }
                        AnonymousClass066.A00(collectionNameBuild);
                        throw C0RU.createAndThrow();
                    }
                };
            case 480:
                return new C59582n7();
            case 481:
                return new C59592n8();
            case 482:
                return new MontageMarkReadStoredProcedureComponent();
            case 483:
                return new MontageReactionStoredProcedureComponent();
            case 484:
                return new MontageNonUserRefreshStoredProcedureComponent();
            case 485:
                return new Object(c45u) { // from class: X.2nK
                    public InterfaceC76673fl A00;
                    public final Context A01 = (Context) AbstractC272018e.A08(null, null, 66026);

                    {
                        this.A00 = c45u.BBz();
                    }
                };
            case 486:
                return new MontageNewsfeedRefreshStoredProcedureComponent();
            case 487:
                return new MontageMoreBucketsStoredProcedureComponent();
            case 488:
                return new C59722nQ();
            case 489:
                return new C59732nR();
            case 490:
                return new C59742nS();
            case 491:
                return AbstractC272018e.A08(null, null, 16852);
            case 492:
                return C272118f.A01(16853);
            case 493:
                final C0NX c0nx = (C0NX) AbstractC272018e.A08(null, null, 66216);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C272118f.A01(98398);
                C272118f.A01(66162);
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C17380kK c17380kK = (C17380kK) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 18);
                C59062lc c59062lc = (C59062lc) C272118f.A01(65731);
                C272118f.A01(65663);
                final C59092lf c59092lf = (C59092lf) C272118f.A01(66128);
                final C0NH c0nh = (C0NH) C272118f.A01(65727);
                C1E2 c1e2 = (C1E2) AbstractC272018e.A08(null, null, 67710);
                HTTPClient.Builder builder = new HTTPClient.Builder(new HTTPClient.UnexpectedErrorReporter() { // from class: X.2lg
                    @Override // com.facebook.proxygen.HTTPClient.UnexpectedErrorReporter
                    public void report(String str2, String str3) {
                        InterfaceC09250Jq interfaceC09250JqACl = c0nx.ACl(str2, 879363050);
                        interfaceC09250JqACl.A8c("error", str3);
                        interfaceC09250JqACl.report();
                    }
                });
                PersistentSSLCacheSettings persistentSSLCacheSettings = new PersistentSSLCacheSettings(new File(contextA00.getFilesDir(), "fbtlsx.store").toString(), 50, MapboxConstants.ANIMATION_DURATION_SHORT, true);
                persistentSSLCacheSettings.syncInterval = MapboxConstants.ANIMATION_DURATION_SHORT;
                builder.mPersistentSSLCacheSettings = persistentSSLCacheSettings;
                boolean z2 = c59062lc.A00;
                if (builder.mIsSandbox != z2) {
                    builder.setIsSandbox(z2);
                }
                builder.mIsHTTPSEnforced = !z2;
                builder.setMaxIdleHTTP2Sessions(2);
                PersistentSSLCacheSettings persistentSSLCacheSettings2 = new PersistentSSLCacheSettings(new File(contextA00.getFilesDir(), "fbdns.store").toString(), 200, MapboxConstants.ANIMATION_DURATION_SHORT, false);
                persistentSSLCacheSettings2.syncInterval = MapboxConstants.ANIMATION_DURATION_SHORT;
                builder.mPersistentDNSCacheSettings = persistentSSLCacheSettings2;
                builder.mDnsCacheEnabled = true;
                builder.mAppBuildTime = C17380kK.A00(c17380kK, c17380kK.A01).A00 / 1000;
                builder.mEnableLigerPreconnect = false;
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552));
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                boolean zA01 = c1e2.A01();
                boolean z3 = !zA01;
                PersistentSSLCacheSettings persistentSSLCacheSettings3 = null;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA082;
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310641367647290L);
                boolean zAc5 = mobileConfigUnsafeContext.Ac5(2342153650587763776L, false);
                String strBGE2 = mobileConfigUnsafeContext.BGE(36873591329718406L, "zstd");
                boolean zAc52 = mobileConfigUnsafeContext.Ac5(36310641376822339L, false);
                int iAxJ = (int) mobileConfigUnsafeContext.AxJ(36592116353139208L, -1L);
                int iAxJ2 = (int) mobileConfigUnsafeContext.AxJ(36592116362379793L, 0L);
                boolean zAc53 = mobileConfigUnsafeContext.Ac5(36310641389601898L, false);
                String strBGE3 = mobileConfigUnsafeContext.BGE(36873591341383824L, "");
                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36310641389208680L);
                int iAxI = (int) mobileConfigUnsafeContext.AxI(36592116365984282L);
                int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36592116366049819L);
                int iAxJ3 = (int) mobileConfigUnsafeContext.AxJ(36592116365263385L, 0L);
                boolean zAc43 = mobileConfigUnsafeContext.Ac4(36310641388946533L);
                int iAxI3 = (int) mobileConfigUnsafeContext.AxI(36592116366443037L);
                int iAxI4 = (int) mobileConfigUnsafeContext.AxI(36592116366508574L);
                int iAxJ4 = (int) mobileConfigUnsafeContext.AxJ(36592116366574111L, 0L);
                if (iAxJ4 == 0 && mobileConfigUnsafeContext.Ac5(36310641387504733L, false)) {
                    iAxJ4 = 3;
                }
                if (zA01) {
                    z = false;
                } else {
                    z = true;
                    persistentSSLCacheSettings3 = new PersistentSSLCacheSettings(new File(contextA00.getFilesDir(), "fbfizz.store").toString(), 30, MapboxConstants.ANIMATION_DURATION_SHORT, false);
                }
                builder.mFizzSettings = new FizzSettings(z3, 0, z, persistentSSLCacheSettings3, zAc4, true, 5, false, zAc5, strBGE2, iAxJ, zAc52, iAxJ2, zAc53, iAxJ4, strBGE3, zAc42, iAxI, iAxI2, iAxJ3, zAc43, iAxI3, iAxI4);
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552));
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                builder.mQuicFizzSettings = new FizzSettings(true, 0, true, new PersistentSSLCacheSettings(new File(contextA00.getFilesDir(), "fbquic-fizz.store").toString(), 30, MapboxConstants.ANIMATION_DURATION_SHORT, false), mobileConfigUnsafeContext2.Ac4(2342153650586649662L), false, 5, false, mobileConfigUnsafeContext2.Ac5(2342153650594972746L, true), mobileConfigUnsafeContext2.BGE(36873591329718406L, "zstd"), -1, false, 0, false, 0, null, mobileConfigUnsafeContext2.Ac4(36310641389208680L), (int) mobileConfigUnsafeContext2.AxI(36592116365984282L), (int) mobileConfigUnsafeContext2.AxI(36592116366049819L), (int) mobileConfigUnsafeContext2.AxJ(36592116365263385L, 0L), mobileConfigUnsafeContext2.Ac4(36310641388946533L), (int) mobileConfigUnsafeContext2.AxI(36592116366443037L), (int) mobileConfigUnsafeContext2.AxI(36592116366508574L));
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552));
                MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) C1CO.A08();
                String strBGE4 = mobileConfigUnsafeContext3.BGE(36873591328473221L, "graph.facebook.com,graph.alpha.facebook.com");
                String strBGE5 = mobileConfigUnsafeContext3.BGE(36873591332470919L, "");
                String strBGE6 = mobileConfigUnsafeContext3.BGE(36873591341908114L, "");
                if (mobileConfigUnsafeContext3.BGE(36873591337451660L, "").isEmpty()) {
                    str = "";
                    strBGE = mobileConfigUnsafeContext3.BGE(36873591337320587L, str);
                } else {
                    str = "";
                    strBGE = mobileConfigUnsafeContext3.BGE(36873591337451660L, str);
                }
                String strBGE7 = mobileConfigUnsafeContext3.BGE(36873591342170259L, str);
                boolean zAc54 = mobileConfigUnsafeContext3.Ac5(36310641385079888L, false);
                int iAxJ5 = (int) mobileConfigUnsafeContext3.AxJ(36592116364739096L, 0L);
                boolean zAc55 = mobileConfigUnsafeContext3.Ac5(36310641388094560L, false);
                boolean zAc56 = mobileConfigUnsafeContext3.Ac5(36310641388160097L, false);
                boolean zAc57 = mobileConfigUnsafeContext3.Ac5(36310641388422242L, false);
                boolean zAc58 = mobileConfigUnsafeContext3.Ac5(36310641386718297L, false);
                int i3 = zAc58 ? 50 : 5;
                boolean zAc59 = mobileConfigUnsafeContext3.Ac5(36310641383834702L, false);
                String strA12 = AbstractC10760Rg.A12(strBGE4, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, strBGE5, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, strBGE6);
                boolean zAc510 = mobileConfigUnsafeContext3.Ac5(36310641383441484L, true);
                boolean zAc44 = mobileConfigUnsafeContext3.Ac4(2342153650595759179L);
                int iAxJ6 = (int) mobileConfigUnsafeContext3.AxJ(36592116348486151L, 200L);
                int i4 = iAxJ6;
                if (30000 < iAxJ6) {
                    i4 = HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS;
                }
                boolean zAc45 = mobileConfigUnsafeContext3.Ac4(36310641386980443L);
                boolean zAc511 = mobileConfigUnsafeContext3.Ac5(36310641372693565L, false);
                String strBGE8 = mobileConfigUnsafeContext3.BGE(36873591334633610L, "cubic");
                int iAxJ7 = (int) mobileConfigUnsafeContext3.AxJ(36592116348355077L, 6291456L);
                int i5 = iAxJ7;
                if (65536 > iAxJ7) {
                    i5 = 65536;
                }
                int iAxI5 = (int) mobileConfigUnsafeContext3.AxI(36592116348420614L);
                int iAxJ8 = (int) mobileConfigUnsafeContext3.AxJ(36592116354318860L, 32L);
                int i6 = iAxJ8;
                if (1000 < iAxJ8) {
                    i6 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                }
                int iAxJ9 = (int) mobileConfigUnsafeContext3.AxJ(36592116354056714L, 2L);
                if (1000 < iAxJ9) {
                    iAxJ9 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                }
                int iAxJ10 = (int) mobileConfigUnsafeContext3.AxJ(36592116353991177L, 10L);
                if (1000 < iAxJ10) {
                    iAxJ10 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                }
                builder.mQuicSettings = new QuicSettings(strBGE, zAc59, strA12, zAc510, false, false, 1452, false, 11, zAc44, i5, iAxI5, i4, zAc45, 2000, 30, zAc511, i3, strBGE8, i6, iAxJ9, iAxJ10, (int) mobileConfigUnsafeContext3.AxJ(36592116354187787L, 100L), false, false, 2, mobileConfigUnsafeContext3.Ac5(2342153650592678982L, true), mobileConfigUnsafeContext3.BGE(36873591333060744L, ""), Integer.MAX_VALUE, false, "", mobileConfigUnsafeContext3.Ac5(36310641383769165L, false), true, (int) mobileConfigUnsafeContext3.AxJ(36592116361658895L, 0L), null, zAc54 ? new PersistentSSLCacheSettings(AnonymousClass001.A0F(contextA00.getFilesDir(), "fbquic-token.store").toString(), 50, MapboxConstants.ANIMATION_DURATION_SHORT, false) : null, zAc54, mobileConfigUnsafeContext3.Ac5(36310641385407569L, false), mobileConfigUnsafeContext3.Ac5(36310641385931861L, false), (int) mobileConfigUnsafeContext3.AxJ(36592116362707474L, 0L), (int) mobileConfigUnsafeContext3.AxJ(36592116362773011L, 3L), (int) mobileConfigUnsafeContext3.AxJ(36592116363493908L, 10L), mobileConfigUnsafeContext3.BGE(36873591340007566L, ""), zAc58, (int) mobileConfigUnsafeContext3.AxJ(36592116364018198L, 0L), (int) mobileConfigUnsafeContext3.AxJ(36592116364083735L, 1L), strBGE7, mobileConfigUnsafeContext3.Ac5(36310641387897951L, false), iAxJ5 > 0, iAxJ5, zAc55, zAc56, zAc57, mobileConfigUnsafeContext3.Ac5(2342153650602312803L, true), mobileConfigUnsafeContext3.Ac4(36310641389012070L), mobileConfigUnsafeContext3.Ac4(36310641389536361L), mobileConfigUnsafeContext3.Ac4(36310641389077607L), mobileConfigUnsafeContext3.Ac5(2342153650604016749L, true));
                MobileConfigUnsafeContext mobileConfigUnsafeContext4 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                builder.mQuicVersion = mobileConfigUnsafeContext4.AxI(36592116355826189L);
                builder.useMNSCertificateVerifier(mobileConfigUnsafeContext4.Ac4(36310641379705927L));
                builder.mCertificateRevocationListJSON = mobileConfigUnsafeContext4.Ac4(36310641390060651L) ? mobileConfigUnsafeContext4.BGD(36873591343546516L) : "";
                builder.mAttemptEarlyDataInQuicPreconnect = mobileConfigUnsafeContext4.Ac4(36310641374331969L);
                builder.mInlinePersistenceLoading = false;
                builder.mSupportH2PubSub = false;
                builder.mH2PubSubHostnames = "localhost";
                builder.setFlowControl(mobileConfigUnsafeContext4.Ac4(2342153650590581828L), 163840, 163840);
                builder.mPreConnects = "";
                builder.mEnableZstd = mobileConfigUnsafeContext4.Ac4(36312775961745122L);
                builder.mEnableDzCompression = mobileConfigUnsafeContext4.Ac4(36310641376691266L);
                builder.mStaleAnswersEnabled = mobileConfigUnsafeContext4.Ac4(2342153650599232594L);
                builder.setDnsCacheTtlSecs((int) mobileConfigUnsafeContext4.AxI(36592116362314256L));
                builder.mDnsCacheTtlEnabledHosts = mobileConfigUnsafeContext4.BGD(36873591339286669L);
                builder.mCloseConnectionOnDnsChange = mobileConfigUnsafeContext4.Ac4(36310641386390614L);
                builder.mDoNotForceShutdownClosePendingSessions = mobileConfigUnsafeContext4.Ac4(36310641386521688L);
                builder.mLeaveClosePendingQuicSessionsAlone = mobileConfigUnsafeContext4.Ac4(36310641386914906L);
                builder.setCloseStaleSessionsDelayMs((int) mobileConfigUnsafeContext4.AxI(36592116363559445L));
                builder.mPreemptBeforeCloseStaleSessions = mobileConfigUnsafeContext4.Ac4(36310641387177052L);
                if (mobileConfigUnsafeContext4.Ac4(36310641373611071L)) {
                    String strBGH = C273418w.A0B(c1e2.A00).BGH(C1E9.A0A);
                    if (strBGH == null || strBGH.isEmpty()) {
                        lowerCase = null;
                        builder.mCdnOverride = lowerCase;
                    } else {
                        lowerCase = strBGH.toLowerCase(Locale.ROOT);
                        if (!lowerCase.matches("^[a-z]{3}([0-9]+-[0-9]+)?$") && !lowerCase.matches("^fna:f[a-z]{3}[0-9]+-[0-9]+$")) {
                            if (lowerCase.matches("^f[a-z]{3}[0-9]+-[0-9]+$")) {
                                lowerCase = AbstractC10760Rg.A0Z("fna:", lowerCase);
                            }
                        }
                        builder.mCdnOverride = lowerCase;
                    }
                }
                builder.mRootCACallbacks = new RootCACallbacks() { // from class: X.2lm
                    @Override // com.facebook.proxygen.RootCACallbacks
                    public byte[][] getSystemRootCAs() {
                        byte[][] bArrA01 = c59092lf.A01();
                        if (bArrA01.length == 0) {
                            c0nh.DBI(AbstractC59852nf.class.getSimpleName(), "Could not get system root CAs from device.");
                        }
                        return bArrA01;
                    }
                };
                if (c1e2.A00()) {
                    synchronized (C59092lf.class) {
                        arrayListA0t = AnonymousClass001.A0t();
                        try {
                            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                            keyStore.load(null, null);
                            Enumeration<String> enumerationAliases = keyStore.aliases();
                            while (enumerationAliases.hasMoreElements()) {
                                String strNextElement = enumerationAliases.nextElement();
                                Preconditions.checkNotNull(strNextElement);
                                if (strNextElement.startsWith("user:")) {
                                    try {
                                        Certificate certificate = keyStore.getCertificate(strNextElement);
                                        if (certificate instanceof X509Certificate) {
                                            arrayListA0t.add((X509Certificate) certificate);
                                        }
                                    } catch (KeyStoreException e) {
                                        C18960nH.A06(C59092lf.class, "Failed to get user Root CA", e);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            C18960nH.A06(C59092lf.class, "Failed to load AndroidCAStore", th);
                        }
                    }
                    builder.mUserInstalledCertificates = C59092lf.A00(arrayListA0t);
                }
                builder.setTcpNotsentLowat(Constants.LOAD_RESULT_PGO);
                builder.setSessionManagerConnectTimeoutExtra((int) mobileConfigUnsafeContext4.AxI(36592116358971918L));
                builder.mEnableClientConnectionUuidHeader = mobileConfigUnsafeContext4.Ac4(36310641388815460L);
                return builder;
            case 494:
                return new ClientTransportMonitor();
            case 495:
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                return Integer.valueOf((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592116343439876L));
            case 496:
                return AbstractC59972ns.A00();
            default:
                return A03(i, i2, c45u, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0578  */
    /* JADX WARN: Type inference failed for: r0v103, types: [X.2oa] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A06(Object obj, final C45U c45u, int i, int i2) {
        boolean zEquals;
        boolean z;
        C60742pC c60742pC;
        InterfaceC76383fE c60782pG;
        int i3;
        switch (i2) {
            case 497:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36314266315530469L);
                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36314266315727079L);
                boolean zAc43 = mobileConfigUnsafeContext.Ac4(36314266316710122L);
                z = true;
                if (zAc42 || ((Boolean) AbstractC272018e.A05(16896)).booleanValue()) {
                    if (contextA00 != null) {
                        boolean z2 = AbstractC59982nt.A00(contextA00, zAc43);
                        if (zAc4 || !z2) {
                            z = false;
                        }
                    }
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                return Boolean.valueOf(z);
            case 498:
                return new C60182oD();
            case 499:
                Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                final C0NH c0nh = (C0NH) C272118f.A01(65727);
                Handler handler = (Handler) AbstractC272018e.A05(16418);
                C49V c49v = new C49V() { // from class: X.2ux
                    @Override // p000X.C49V
                    public void CqS(Throwable th) {
                        String strA00 = AbstractC22351AkC.A00(331);
                        String message = th.getMessage();
                        C0NH c0nh2 = c0nh;
                        if (message == null) {
                            message = "";
                        }
                        c0nh2.DBH(C09D.A00(strA00, message));
                    }
                };
                C60342oW c60342oW = new C60342oW();
                c60342oW.A00 = c49v;
                return new C59992nu(contextA003.getContentResolver(), contextA003, handler, c60342oW);
            case 500:
                return new C60812pJ((C02I) C272118f.A01(65599));
            case 501:
                return new C60802pI((AnonymousClass027) C272118f.A01(65644), (Executor) C272118f.A01(16422));
            case 502:
                Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA005);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA005, null, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                ExecutorService executorService = (ExecutorService) C272118f.A01(16429);
                boolean zBooleanValue = ((Boolean) C272118f.A01(16881)).booleanValue();
                boolean zBooleanValue2 = ((Boolean) C272118f.A01(16897)).booleanValue();
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                boolean zAc44 = mobileConfigUnsafeContext2.Ac4(36314266315464932L);
                C60312oR c60312oR = (C60312oR) C272118f.A01(16888);
                c60312oR.A01 = new C60322oT(lightweightQuickPerformanceLogger);
                if (zBooleanValue2) {
                    C59992nu c59992nu = (C59992nu) C272118f.A01(16883);
                    C24750yX.A0G(c59992nu, 0);
                    c60312oR.A00 = c59992nu;
                }
                if (!zBooleanValue || !zAc44) {
                    if ((!mobileConfigUnsafeContext2.Ac4(36314266316382441L) && !zBooleanValue) || !((Boolean) C272118f.A01(16898)).booleanValue() || !zBooleanValue) {
                        c60742pC = null;
                        if (zBooleanValue) {
                        }
                        C056302e c056302e = (C056302e) C272118f.A01(66309);
                        C60762pE c60762pE = (C60762pE) C272118f.A01(16890);
                        boolean zBooleanValue3 = ((Boolean) AbstractC272018e.A05(16896)).booleanValue();
                        String str = (String) AbstractC272018e.A05(16899);
                        C60772pF c60772pF = (C60772pF) C272118f.A01(16887);
                        if (contextA004 != null) {
                        }
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                    c60742pC = (C60742pC) C272118f.A01(16889);
                    if (c60742pC == null) {
                        C18960nH.A0G("FbDownloaderModule", "googlePlayDownloader is unexpectedly null");
                        c60742pC = (C60742pC) C272118f.A01(16889);
                    }
                    C056302e c056302e2 = (C056302e) C272118f.A01(66309);
                    C60762pE c60762pE2 = (C60762pE) C272118f.A01(16890);
                    boolean zBooleanValue32 = ((Boolean) AbstractC272018e.A05(16896)).booleanValue();
                    String str2 = (String) AbstractC272018e.A05(16899);
                    C60772pF c60772pF2 = (C60772pF) C272118f.A01(16887);
                    if (contextA004 != null) {
                        C60762pE c60762pE3 = zBooleanValue2 ? c60762pE2 : null;
                        if (str2 == null) {
                            str2 = "";
                        }
                        c60782pG = new C60782pG(contextA004, c056302e2, c60772pF2, c60312oR, c60742pC, c60762pE3, str2, executorService, zBooleanValue32);
                    }
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                c60782pG = new C677935s();
                InterfaceC76383fE interfaceC76383fE = c60782pG;
                interfaceC76383fE.getName();
                return interfaceC76383fE;
            case 503:
                boolean zBooleanValue4 = ((Boolean) AbstractC272018e.A05(16896)).booleanValue();
                boolean zBooleanValue5 = ((Boolean) C272118f.A01(16898)).booleanValue();
                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession3 = C19p.A07;
                C1BN.A06(interfaceC90234Iy3);
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                return new C60772pF(new C60732pA(new C61792r9(interfaceC90164IoA082, 43)), new C60732pA(new C61792r9(interfaceC90164IoA082, 44)), zBooleanValue4, zBooleanValue5);
            case 504:
                Context contextA006 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C60172oC c60172oC = (C60172oC) C272118f.A01(16892);
                C08240Eg c08240Eg = (C08240Eg) C272118f.A01(16893);
                AbstractC19810oj abstractC19810oj = (AbstractC19810oj) C272118f.A01(65645);
                AnonymousClass027 anonymousClass027 = (AnonymousClass027) C272118f.A01(65644);
                Executor executor = (Executor) C272118f.A01(16429);
                if (contextA006 != null) {
                    return new C60312oR(contextA006, c60172oC, anonymousClass027, abstractC19810oj, c08240Eg, executor);
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 505:
                final Context contextA007 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C08240Eg c08240Eg2 = (C08240Eg) C272118f.A01(16893);
                AbstractC19810oj abstractC19810oj2 = (AbstractC19810oj) C272118f.A01(65645);
                AnonymousClass027 anonymousClass0272 = (AnonymousClass027) C272118f.A01(65644);
                Executor executor2 = (Executor) C272118f.A01(16429);
                final C0NH c0nh2 = (C0NH) C272118f.A01(65727);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                C056302e c056302e3 = (C056302e) C272118f.A01(66309);
                Context contextA008 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA008);
                InterfaceC90234Iy interfaceC90234Iy4 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA008, null, 65552);
                FbUserSession fbUserSession4 = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy4);
                if (contextA007 != null) {
                    C24750yX.A0G(fbUserSessionA06, 0);
                    C24750yX.A0G(c0nh2, 2);
                    C24750yX.A0G(lightweightQuickPerformanceLogger2, 3);
                    C24750yX.A0G(c056302e3, 4);
                    C24750yX.A0G(abstractC19810oj2, 5);
                    C24750yX.A0G(anonymousClass0272, 6);
                    C24750yX.A0G(c08240Eg2, 7);
                    C24750yX.A0G(executor2, 8);
                    InterfaceC90164Io interfaceC90164IoA083 = C1CO.A08();
                    C60372oZ c60372oZ = new C60372oZ((InterfaceC17960lN) C272118f.A01(131160));
                    final ?? r0 = new Object() { // from class: X.2oa
                    };
                    C60722p9 c60722p9 = new C60722p9(new AbstractC677835r(contextA007, r0) { // from class: X.2ob
                        public final C60382oa A00;
                        public final InterfaceC76513fS A01;

                        {
                            this.A00 = r0;
                            this.A01 = C60402oc.A00(contextA007);
                        }
                    }, new C60712p7(lightweightQuickPerformanceLogger2), new C2p8(c056302e3), c60372oZ);
                    String str3 = (String) AbstractC272018e.A05(16899);
                    C60732pA c60732pA = new C60732pA(new C61792r9(interfaceC90164IoA083, 41));
                    C18960nH.A0F("FbDownloaderModule", "Using GooglePlayDownloader");
                    MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) interfaceC90164IoA083;
                    return new C60742pC(contextA007, new C2pB(mobileConfigUnsafeContext3.Ac4(36319411686358317L), mobileConfigUnsafeContext3.Ac4(36319411686423854L)), c60372oZ, c60722p9, c60732pA, anonymousClass0272, abstractC19810oj2, c08240Eg2, str3, executor2, mobileConfigUnsafeContext3.Ac4(2342162420901494073L));
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 506:
                Context contextA009 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C59992nu c59992nu2 = (C59992nu) C272118f.A01(16883);
                Executor executor3 = (Executor) C272118f.A01(16429);
                C60752pD c60752pD = (C60752pD) C272118f.A01(16891);
                if (contextA009 != null) {
                    return new C60762pE(contextA009, c59992nu2, c60752pD, executor3);
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 507:
                return new C60752pD((LightweightQuickPerformanceLogger) C272118f.A01(131128));
            case 508:
                return new C60172oC();
            case 509:
                Context contextA0010 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                AnonymousClass027 anonymousClass0273 = (AnonymousClass027) C272118f.A01(65644);
                C49838O0q c49838O0q = (C49838O0q) C272118f.A01(16993);
                if (contextA0010 != null) {
                    return new C08240Eg(contextA0010, anonymousClass0273, c49838O0q);
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 510:
                return new C60792pH((C056302e) C272118f.A01(66309));
            case 511:
                Context contextA0011 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                if (contextA0011 != null) {
                    return new C60282oO(contextA0011);
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 512:
                Object objA05 = AbstractC272018e.A05(16899);
                ArrayList arrayList = AbstractC59982nt.A00;
                if (objA05 != null) {
                    zEquals = "com.android.vending".equals(objA05);
                    z = true;
                    if (!zEquals) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 513:
                Context contextA0012 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                if (contextA0012.getPackageManager() != null) {
                    zEquals = C59992nu.A02(contextA0012, contextA0012.getPackageManager());
                    z = true;
                    if (!zEquals) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 514:
                Context contextA0013 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                Context contextA0014 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA0014);
                InterfaceC90234Iy interfaceC90234Iy5 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA0014, null, 65552);
                FbUserSession fbUserSession5 = C19p.A07;
                C1BN.A06(interfaceC90234Iy5);
                boolean zAc45 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314266316710122L);
                if (contextA0013 != null) {
                    return Boolean.valueOf(AbstractC59982nt.A00(contextA0013, zAc45));
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 515:
                return AbstractC59972ns.A01();
            case 516:
                return new C60192oE();
            case 517:
                return new C60212oG();
            case 518:
                return new TigonHttpClientAdapterImpl();
            case 519:
                return new C60222oI();
            case 520:
                return new C60252oL();
            case 521:
                return new AbstractC62102rf() { // from class: X.2pm
                    public final C0M4 A00 = new C271818c(101317);
                    public final C0M4 A02 = new C271918d(147523);
                    public final C0M4 A01 = new C271918d(101318);

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void ClK(HttpResponse httpResponse, HttpContext httpContext) {
                        super.ClK(httpResponse, httpContext);
                        if (httpResponse != null) {
                            AbstractC272018e.A05(115611);
                            StatusLine statusLine = httpResponse.getStatusLine();
                            if (statusLine == null) {
                                Preconditions.checkNotNull(statusLine);
                                throw C0RU.createAndThrow();
                            }
                            if (statusLine.getStatusCode() == 401 && httpResponse.containsHeader("X-FB-Blocking-Checkpoint")) {
                                String value = httpResponse.getFirstHeader("X-FB-Blocking-Checkpoint").getValue();
                                if (httpResponse.getStatusLine() == null || httpResponse.getStatusLine().getStatusCode() != 401 || !httpResponse.containsHeader("x-fb-blocking-checkpoint-is-work-accounts")) {
                                    if (AbstractC29281Ij.A0A(value) || value.equals("383337742365513")) {
                                        return;
                                    }
                                    ((C34187GBo) this.A01.get()).A00(value);
                                    C34176GAx c34176GAx = (C34176GAx) this.A00.get();
                                    boolean z3 = !httpResponse.containsHeader("X-FB-Blocking-Checkpoint-Is-Native") ? false : Boolean.parseBoolean(httpResponse.getFirstHeader("X-FB-Blocking-Checkpoint-Is-Native").getValue());
                                    CheckpointMetadata checkpointMetadata = new CheckpointMetadata();
                                    checkpointMetadata.A00 = value;
                                    checkpointMetadata.A01 = z3;
                                    c34176GAx.A00(checkpointMetadata);
                                    return;
                                }
                                C69913Ie c69913Ie = (C69913Ie) this.A02.get();
                                Preconditions.checkNotNull(value);
                                C24750yX.A0G(value, 0);
                                if (c69913Ie.A01) {
                                    return;
                                }
                                c69913Ie.A01 = true;
                                Intent intent = new Intent();
                                intent.setAction(c69913Ie.A06.Ac4(18308917301891207L) ? "com.facebook.checkpoint.BLOKS_WORK_ACCOUNT_CHECKPOINT" : "com.facebook.checkpoint.USER_IN_WORK_ACCOUNT_CHECKPOINT");
                                intent.putExtra("arg_checkpoint_id", value);
                                ((C49Y) C273418w.A0D(c69913Ie.A03)).Cur(intent);
                                C1BN.A0G(C273318u.A05(c69913Ie.A02, 65552));
                                C48326MzL c48326MzL = (C48326MzL) C273418w.A0D(((C47857MpS) C273418w.A0D(c69913Ie.A05)).A00);
                                AnonymousClass397 anonymousClass397 = AnonymousClass397.POST_LOGIN_CHECKPOINT;
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c48326MzL.A00), AbstractC44809L6o.A00(473));
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, "ERROR");
                                    c62112rgA0A.A7f(TraceFieldType.RequestID, c48326MzL.A01);
                                    c62112rgA0A.A7f("sdk_name", "NATIVE");
                                    c62112rgA0A.A5q(anonymousClass397, "screen_name");
                                    c62112rgA0A.A7f(TraceFieldType.ErrorCode, String.valueOf((Object) null));
                                    c62112rgA0A.A7f("error_subcode", String.valueOf((Object) null));
                                    c62112rgA0A.A7f(AnonymousClass000.A00(69), String.valueOf((Object) null));
                                    c62112rgA0A.A7f("error_name", "CHECKPOINT_REQUIRED_ERROR");
                                    c62112rgA0A.A7f(AbstractC44809L6o.A00(344), value);
                                    c62112rgA0A.Beo();
                                }
                            }
                        }
                    }
                };
            case 522:
                return new C61092pp();
            case 523:
                return new C61102pq();
            case 524:
                return new AbstractC62102rf(c45u) { // from class: X.2pt
                    public InterfaceC76673fl A00;
                    public final C0M4 A01 = C273518x.A00(131091);

                    {
                        this.A00 = c45u.BBz();
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void ClK(HttpResponse httpResponse, HttpContext httpContext) {
                        String value;
                        super.ClK(httpResponse, httpContext);
                        InterfaceC76673fl interfaceC76673fl = this.A00;
                        InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A08(null, interfaceC76673fl, 65552);
                        FbUserSession fbUserSession6 = C19p.A07;
                        FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy6);
                        if (httpResponse != null && ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A01.get())).Ac4(36318556987602891L) && httpResponse.containsHeader("X-FB-Privacy-Flow-Trigger")) {
                            C69893Hy c69893Hy = (C69893Hy) C1C7.A01(null, interfaceC76673fl, fbUserSessionA062, 98630);
                            String value2 = httpResponse.getFirstHeader("X-FB-Privacy-Flow-Trigger").getValue();
                            if (httpResponse.containsHeader("X-FB-Trigger-Flow-User")) {
                                Header firstHeader = httpResponse.getFirstHeader("X-FB-Trigger-Flow-User");
                                C06D.A02(firstHeader);
                                value = firstHeader.getValue();
                            } else {
                                value = null;
                            }
                            if (c69893Hy.A00) {
                                return;
                            }
                            c69893Hy.A01.get();
                            Lock lock = C48593NBj.A01.readLock();
                            lock.lock();
                            try {
                                if (AnonymousClass001.A1O(C48593NBj.A00.isEmpty() ? 1 : 0)) {
                                    return;
                                }
                                C0M4 c0m4 = c69893Hy.A02;
                                if (((C4BJ) c0m4.get()).BYw()) {
                                    if (value == null || !(((C4BJ) c0m4.get()).Awz() == null || AbstractC62102rf.A02(c0m4) == null || AbstractC62102rf.A02(c0m4).getId() == null || !AbstractC62102rf.A02(c0m4).getId().equalsIgnoreCase(value))) {
                                        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
                                        c69893Hy.A00 = true;
                                        c49y.Cur(new Intent().setAction("com.facebook.privacyflowtrigger.USER_IN_CONSENTS_FLOW").putExtra("com.facebook.privacyflowtrigger.URL", value2));
                                    }
                                }
                            } finally {
                                lock.unlock();
                            }
                        }
                    }
                };
            case 525:
                return new AbstractC62102rf() { // from class: X.2pu
                    public final C0M4 A00 = new C271818c(32900);

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void C3T(IOException iOException, String str4, HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) {
                        super.C3T(iOException, str4, httpRequest, httpResponse, httpContext);
                        InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
                        FbUserSession fbUserSession6 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy6);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585760700L) && httpRequest.containsHeader("X-ZERO-STATE")) {
                            Iterator it = ((C85593yk) this.A00.get()).A00.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC76273es) it.next()).C8I();
                            }
                        }
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void ClK(HttpResponse httpResponse, HttpContext httpContext) {
                        super.ClK(httpResponse, httpContext);
                        InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
                        FbUserSession fbUserSession6 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy6);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938585760700L)) {
                            HashMap map = new HashMap();
                            C4GG it = AbstractC85853zC.A00.iterator();
                            while (it.hasNext()) {
                                String str4 = (String) it.next();
                                if (httpResponse.containsHeader(str4)) {
                                    String value = httpResponse.getFirstHeader(str4).getValue();
                                    if (!AbstractC29281Ij.A0A(value)) {
                                        map.put(str4, value);
                                    }
                                }
                            }
                            if (!map.isEmpty() || !(A03() instanceof HttpUriRequest)) {
                                Iterator it2 = ((C85593yk) this.A00.get()).A00.iterator();
                                while (it2.hasNext()) {
                                    ((InterfaceC76273es) it2.next()).C8H(map);
                                }
                            } else if (((HttpUriRequest) A03()).containsHeader("X-ZERO-STATE")) {
                                Iterator it3 = ((C85593yk) this.A00.get()).A00.iterator();
                                while (it3.hasNext()) {
                                    ((InterfaceC76273es) it3.next()).C8I();
                                }
                            }
                        }
                    }
                };
            case 526:
                C61152pv c61152pv = new C61152pv();
                c61152pv.A00 = c45u.BBz();
                return c61152pv;
            case 527:
                return new AbstractC62102rf(c45u) { // from class: X.2pw
                    public InterfaceC76673fl A00;
                    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 131559);
                    public final C0M4 A03 = new C271918d((InterfaceC76673fl) null, 131084);
                    public final C0M4 A01 = new C271818c(66262);

                    {
                        this.A00 = c45u.BBz();
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void ClK(HttpResponse httpResponse, HttpContext httpContext) {
                        super.ClK(httpResponse, httpContext);
                        InterfaceC90234Iy interfaceC90234Iy6 = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A00, 65552);
                        FbUserSession fbUserSession6 = C19p.A07;
                        FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy6);
                        if (httpResponse != null) {
                            Header firstHeader = httpResponse.getFirstHeader("X-FB-Quick-Promotion-ID");
                            Header firstHeader2 = httpResponse.getFirstHeader("X-FB-Quick-Promotion-Deeplink");
                            if (firstHeader2 != null && firstHeader != null) {
                                String value = firstHeader2.getValue();
                                String value2 = firstHeader.getValue();
                                if (!AbstractC29281Ij.A0A(value) && !AbstractC29281Ij.A0A(value2)) {
                                    ((N1R) this.A03.get()).A01(fbUserSessionA062, value, value2);
                                    return;
                                }
                            }
                            if (httpResponse.containsHeader("X-FB-Integrity-Required") && httpResponse.containsHeader("X-FB-Integrity-Enrollment") && httpResponse.containsHeader("X-FB-Integrity-Session-ID") && httpResponse.containsHeader("X-FB-Integrity-Render-Mode")) {
                                Header firstHeader3 = httpResponse.getFirstHeader("X-FB-Integrity-Required");
                                Header firstHeader4 = httpResponse.getFirstHeader("X-FB-Integrity-Session-ID");
                                Header firstHeader5 = httpResponse.getFirstHeader("X-FB-Integrity-Enrollment");
                                if (firstHeader3 == null || firstHeader4 == null || firstHeader5 == null) {
                                    return;
                                }
                                String value3 = firstHeader3.getValue();
                                String value4 = firstHeader4.getValue();
                                String value5 = firstHeader5.getValue();
                                if (AbstractC29281Ij.A0A(value3) || AbstractC29281Ij.A0A(value4) || AbstractC29281Ij.A0A(value5)) {
                                    return;
                                }
                                Header firstHeader6 = httpResponse.getFirstHeader("X-FB-Integrity-Render-Mode");
                                if (firstHeader6 != null) {
                                    String value6 = firstHeader6.getValue();
                                    if (!AbstractC29281Ij.A0A(value6)) {
                                        Header firstHeader7 = httpResponse.getFirstHeader("X-FB-Integrity-Requires-Login");
                                        if (firstHeader7 == null || firstHeader7.getValue() == null || !firstHeader7.getValue().equals(ConstantsKt.CAMERA_ID_BACK) || ((C4BJ) this.A01.get()).BYw()) {
                                            C24750yX.A0G(value6, 0);
                                            MH9 mh9 = (MH9) ((Map) MH9.A00.getValue()).get(C24750yX.A04(AbstractC18130li.A0B(value6).toString()));
                                            if (mh9 == null) {
                                                C18O.A0D().CqM(EnumC16870jG.FAIL_FUNCTIONAL, "ixt", AbstractC10760Rg.A0k("Failed to trigger enrollment experience because the rendering mode sent is invalid (", value6, ")"));
                                                return;
                                            }
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext4 = (MobileConfigUnsafeContext) C1CO.A08();
                                            if ((mobileConfigUnsafeContext4.Ac4(36314854726968216L) || mobileConfigUnsafeContext4.Ac4(36315202618598981L)) && firstHeader != null) {
                                                String value7 = firstHeader.getValue();
                                                if (!AbstractC29281Ij.A0A(value7)) {
                                                    ((N1R) this.A03.get()).A00(fbUserSessionA062, mh9, value3, value4, value5, value7);
                                                    return;
                                                }
                                            }
                                            ((MXB) this.A02.get()).A00(mh9, value3, value4, value5);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                C18O.A0D().CqM(EnumC16870jG.FAIL_FUNCTIONAL, "ixt", "Failed to trigger enrollment experience because no rendering mode header was sent");
                            }
                        }
                    }
                };
            case 528:
                return new AbstractC62102rf() { // from class: X.2py
                    public final C61432qV A00 = (C61432qV) C272118f.A01(16916);

                    private void A00() {
                        C61432qV c61432qV = this.A00;
                        URI uriCreate = URI.create(A03().getRequestLine().getUri());
                        c61432qV.A00(super.A00, uriCreate, A04(), A05());
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void C3T(IOException iOException, String str4, HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) {
                        super.C3T(iOException, str4, httpRequest, httpResponse, httpContext);
                        if (this.A00 != null) {
                            A00();
                        }
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void ClJ(HttpResponse httpResponse, HttpContext httpContext) {
                        super.ClJ(httpResponse, httpContext);
                        if (this.A00 != null) {
                            A00();
                        }
                    }
                };
            case 529:
                return new InterfaceC76393fF() { // from class: X.2qH
                    public final C0M4 A01 = new C271818c(16906);
                    public final C0M4 A02 = new C271818c(98421);
                    public final C0M4 A03 = new C271818c(16474);
                    public final C61202q3 A00 = new C61202q3((C0Js) C272118f.A01(65750), (C60222oI) C272118f.A01(16903));

                    private void A00() {
                        this.A03.get();
                        if (AbstractC28351Dx.A01) {
                            try {
                                C18960nH.A03(C61322qH.class, ((C47P) this.A02.get()).A0T(this.A00));
                            } catch (AbstractC79203mA e) {
                                C18960nH.A05(C61322qH.class, "failed ", e);
                            }
                        }
                    }

                    @Override // p000X.InterfaceC76393fF
                    public void ABJ(C61462qZ c61462qZ, HttpRequest httpRequest, HttpContext httpContext) {
                        C61202q3 c61202q3 = this.A00;
                        c61202q3.A01(c61462qZ, httpRequest, httpContext);
                        ((C61092pp) this.A01.get()).A01.put(c61202q3, c61202q3);
                    }

                    @Override // p000X.InterfaceC76393fF
                    public void C3T(IOException iOException, String str4, HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) {
                        C61202q3 c61202q3 = this.A00;
                        c61202q3.A02(iOException, httpResponse);
                        C61092pp c61092pp = (C61092pp) this.A01.get();
                        c61092pp.A01.remove(c61202q3);
                        c61092pp.A00.A04(c61202q3);
                        A00();
                    }

                    @Override // p000X.InterfaceC76393fF
                    public void Ci7(HttpRequest httpRequest, HttpContext httpContext) {
                    }

                    @Override // p000X.InterfaceC76393fF
                    public void ClJ(HttpResponse httpResponse, HttpContext httpContext) {
                        C61202q3 c61202q3 = this.A00;
                        c61202q3.A05 = "success";
                        c61202q3.A01 = c61202q3.A0A.now();
                        C61092pp c61092pp = (C61092pp) this.A01.get();
                        c61092pp.A01.remove(c61202q3);
                        c61092pp.A00.A04(c61202q3);
                        A00();
                    }

                    @Override // p000X.InterfaceC76393fF
                    public void ClK(HttpResponse httpResponse, HttpContext httpContext) {
                        this.A00.A03(httpResponse);
                    }
                };
            case 530:
                return new C61352qL();
            case 531:
                return new C61382qP();
            case 532:
                return new C61432qV();
            case 533:
                return new AbstractC62102rf(c45u) { // from class: X.2qk
                    public InterfaceC76673fl A00;
                    public final C0M4 A02 = new C271818c(65723);
                    public final C0M4 A01 = new C271818c(49259);

                    {
                        this.A00 = c45u.BBz();
                    }

                    public static void A00(C2R7 c2r7, String str4, StringBuilder sb) {
                        String strA08 = c2r7.A08(str4);
                        if (AbstractC29281Ij.A0A(strA08)) {
                            return;
                        }
                        sb.append('_');
                        sb.append(strA08);
                    }

                    private void A01(IOException iOException, String str4, HttpRequest httpRequest, HttpContext httpContext) {
                        C2R7 c2r7 = new C2R7("http_error");
                        c2r7.A0E("stage", str4);
                        c2r7.A0E("error", iOException != null ? iOException.getClass().getSimpleName() : "none");
                        NetworkInfo networkInfo = (NetworkInfo) AbstractC272018e.A08(null, this.A00, 131206);
                        if (networkInfo != null) {
                            c2r7.A0E("network", networkInfo.getTypeName());
                            c2r7.A0E("network_state", networkInfo.getDetailedState().toString());
                        } else {
                            c2r7.A0E("network", "none");
                        }
                        c2r7.A0E("request_name", C61582qn.A00(httpContext).A01);
                        URI uri = httpRequest instanceof HttpUriRequest ? ((HttpUriRequest) httpRequest).getURI() : URI.create(httpRequest.getRequestLine().getUri());
                        c2r7.A0E(TraceFieldType.Uri, uri.toString());
                        c2r7.A0E("method", httpRequest.getRequestLine().getMethod());
                        Object attribute = httpContext.getAttribute("http.proxy_host");
                        if (attribute != null) {
                            c2r7.A0E("proxy", attribute.toString());
                        } else {
                            List list = (List) httpContext.getAttribute("fb_http_retried_exceptions");
                            if (list != null) {
                                C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    c77173i9.A0i(AnonymousClass001.A0h(it));
                                }
                                c2r7.A09(c77173i9, "retried_exceptions");
                                c2r7.A0C(TraceFieldType.RetryCount, list.size());
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(uri.getScheme());
                        sb.append('_');
                        sb.append(uri.getHost());
                        A00(c2r7, "stage", sb);
                        A00(c2r7, "error", sb);
                        A00(c2r7, "network", sb);
                        A00(c2r7, "network_state", sb);
                        A00(c2r7, "category", sb);
                        A00(c2r7, "method", sb);
                        A00(c2r7, "proxy", sb);
                        if (((C110605Go) this.A01.get()).A00(sb.toString())) {
                            return;
                        }
                        C35291fi c35291fi = (C35291fi) this.A02.get();
                        if (C110615Gp.A00 == null) {
                            synchronized (C110615Gp.class) {
                                if (C110615Gp.A00 == null) {
                                    C110615Gp.A00 = new C110615Gp(c35291fi);
                                }
                            }
                        }
                        C110615Gp.A00.A03(c2r7);
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void C3T(IOException iOException, String str4, HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) {
                        A01(iOException, str4, httpRequest, httpContext);
                    }

                    @Override // p000X.AbstractC62102rf, p000X.InterfaceC76393fF
                    public void ClJ(HttpResponse httpResponse, HttpContext httpContext) {
                        super.ClJ(httpResponse, httpContext);
                        if (httpContext.getAttribute("fb_http_retried_exceptions") != null) {
                            A01(null, "http_client_execute", A03(), httpContext);
                            httpContext.removeAttribute("fb_http_retried_exceptions");
                        }
                    }
                };
            case 534:
                return new C61562ql();
            case 535:
                return new C61572qm();
            case 536:
                i3 = 6;
                return new C61612qq(c45u, i3);
            case 537:
                i3 = 0;
                return new C61612qq(c45u, i3);
            case 538:
                i3 = 10;
                return new C61612qq(c45u, i3);
            case 539:
                i3 = 9;
                return new C61612qq(c45u, i3);
            case 540:
                i3 = 1;
                return new C61612qq(c45u, i3);
            case 541:
                i3 = 2;
                return new C61612qq(c45u, i3);
            case 542:
                i3 = 4;
                return new C61612qq(c45u, i3);
            case 543:
                i3 = 22;
                return new C61612qq(c45u, i3);
            case 544:
                i3 = 5;
                return new C61612qq(c45u, i3);
            case 545:
                i3 = 20;
                return new C61612qq(c45u, i3);
            case 546:
                i3 = 21;
                return new C61612qq(c45u, i3);
            case 547:
                i3 = 14;
                return new C61612qq(c45u, i3);
            case 548:
                i3 = 16;
                return new C61612qq(c45u, i3);
            case 549:
                i3 = 13;
                return new C61612qq(c45u, i3);
            case 550:
                i3 = 12;
                return new C61612qq(c45u, i3);
            case 551:
                i3 = 3;
                return new C61612qq(c45u, i3);
            case 552:
                i3 = 23;
                return new C61612qq(c45u, i3);
            case 553:
                i3 = 19;
                return new C61612qq(c45u, i3);
            case 554:
                i3 = 11;
                return new C61612qq(c45u, i3);
            case 555:
                C1AS c1as = C1AS.$redex_init_class;
                return new C85283yB();
            case 556:
                C1AS c1as2 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A01(EnumC275319x.A04, "Shared");
            case 557:
                return new C27611Ah(c45u, AbstractC27601Af.A3b);
            case 558:
                return new C1JX(c45u);
            case 559:
                final Context contextA0015 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                final C056302e c056302e4 = (C056302e) C272118f.A01(66309);
                C272118f.A01(16881);
                if (contextA0015 != null) {
                    return new InterfaceC252610j(contextA0015, c056302e4) { // from class: X.4sv
                        public final C056302e A00;
                        public final C2p8 A01;
                        public final InterfaceC76513fS A02;

                        {
                            C24750yX.A0G(c056302e4, 2);
                            this.A00 = c056302e4;
                            this.A02 = C60402oc.A00(contextA0015);
                            this.A01 = new C2p8(c056302e4);
                        }
                    };
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 560:
                return new FbAppJobScheduledPrefetcher();
            case 561:
                return new C27611Ah(c45u, AbstractC27601Af.A3L);
            case 562:
                return new C27611Ah(c45u, AbstractC27601Af.A3a);
            case 563:
                C1AS c1as3 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A03(EnumC275319x.A07, "InboxLoader");
            case 564:
                C1AS c1as4 = C1AS.$redex_init_class;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A03, "RichMediaUpload", ((C1AZ) C272118f.A01(16451)).A00);
            default:
                return A05(c45u, i2, i, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0281  */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.3Ha] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(Object obj, C45U c45u, int i, int i2) throws Throwable {
        int i3;
        int i4;
        int orangeBoxV3EventsTableSize;
        int orangeBoxV3AnnotationsTableSize;
        final int[] iArr;
        final C05S[] c05sArr;
        final InterfaceC09320Kb interfaceC09320Kb;
        final C29951Lo c29951Lo;
        Object obj2;
        C0K3 c1im;
        switch (i) {
            case 86:
                return new C1D5();
            case 87:
                return new C1DL();
            case 88:
                return new MobileConfigSampledAccessListenerImpl();
            case 89:
                return new C28251Dj();
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new PerfTestConfig();
            case 91:
                return new C1E1();
            case 92:
                Context context = (Context) obj;
                return new C1EX(context, (Handler) C272118f.A01(65617), AbstractC10760Rg.A0Z(context.getPackageName(), ".permission.CROSS_PROCESS_BROADCAST_MANAGER"));
            case 93:
                return new C1Ef();
            case 94:
                return new BlueServiceLogic();
            case 95:
                return new C1Ei();
            case 96:
            case 105:
            default:
                return A02(i, i2, c45u, obj);
            case 97:
                return new C28391En();
            case 98:
                return new C28401Eo();
            case 99:
                return new C28431Er();
            case 100:
                return new C28441Es();
            case 101:
                return new C28511Ez();
            case 102:
                return new C1F7();
            case 103:
                return new C1FB();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return new C1FC();
            case 106:
                boolean z = C1FS.A00;
                final AnonymousClass455 anonymousClass455 = (AnonymousClass455) C272118f.A01(65889);
                final C271818c c271818c = new C271818c(16499);
                final C28921Gw c28921Gw = new C28921Gw();
                return new InterfaceC30961Qp(anonymousClass455, c28921Gw, c271818c) { // from class: X.1Qr
                    public final AnonymousClass455 A00;
                    public final C28921Gw A01;
                    public final List A02 = new ArrayList(Arrays.asList(27792138));
                    public final InterfaceC12750aj A03;

                    {
                        this.A00 = anonymousClass455;
                        this.A03 = c271818c;
                        this.A01 = c28921Gw;
                    }

                    public static String A00(Object obj3) {
                        if (obj3 == null) {
                            return null;
                        }
                        return obj3.toString().replace("\\", "\\\\").replace("\"", "\\\"").replace("\b", "\\b").replace("\f", "\\f").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
                    }

                    public static void A01(String str, StringBuilder sb, List list) {
                        sb.append('\"');
                        sb.append(str);
                        sb.append("\":[");
                        boolean z2 = true;
                        for (Object obj3 : list) {
                            if (!z2) {
                                sb.append(',');
                            }
                            sb.append('\"');
                            sb.append(A00(obj3));
                            sb.append('\"');
                            z2 = false;
                        }
                        sb.append("]");
                    }

                    public static void A02(String str, StringBuilder sb, Map map) {
                        sb.append('\"');
                        sb.append(str);
                        sb.append("\":{");
                        Iterator itA12 = AnonymousClass001.A12(map);
                        boolean z2 = true;
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            if (!z2) {
                                sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            }
                            if (entryA13.getValue() instanceof Map) {
                                A02(entryA13.getKey().toString(), sb, (Map) entryA13.getValue());
                            } else {
                                sb.append('\"');
                                sb.append(entryA13.getKey());
                                sb.append("\":\"");
                                sb.append(A00(entryA13.getValue()));
                                sb.append('\"');
                            }
                            z2 = false;
                        }
                        sb.append("}");
                    }

                    @Override // p000X.InterfaceC30961Qp
                    public int B7X() {
                        return Integer.MAX_VALUE;
                    }

                    @Override // p000X.InterfaceC30961Qp
                    public void DKy(InterfaceC09780Mr interfaceC09780Mr) {
                        if (EndToEnd.isRunningEndToEndTest() || this.A00.BZl() == TriState.YES) {
                            InterfaceC12750aj interfaceC12750aj = this.A03;
                            StringBuilder sbA0o = AnonymousClass001.A0o("QPLSent - ");
                            sbA0o.append("{\"id\":");
                            sbA0o.append(interfaceC09780Mr.getMarkerId());
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0o.append("\"event\":\"");
                            interfaceC12750aj.get();
                            sbA0o.append(AbstractC105524xO.A00(interfaceC09780Mr.getMarkerId()));
                            sbA0o.append("\",");
                            sbA0o.append("\"action\":\"");
                            interfaceC12750aj.get();
                            sbA0o.append(AbstractC065906w.A00(interfaceC09780Mr.AXC()));
                            sbA0o.append("\",");
                            sbA0o.append("\"unique_marker_debug_id\":");
                            sbA0o.append(AbstractC10760Rg.A0k("\"", interfaceC09780Mr.BLt(), "\""));
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0o.append("\"timestamp\":");
                            sbA0o.append(interfaceC09780Mr.getTimestamp());
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0o.append("\"duration\":");
                            sbA0o.append(interfaceC09780Mr.Akm());
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0o.append("\"duration_nano\":");
                            sbA0o.append(interfaceC09780Mr.Akn());
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            A01(QplEventsProvider.TAG_IDENTIFIER, sbA0o, interfaceC09780Mr.BHq());
                            sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            A01("extra", sbA0o, interfaceC09780Mr.AnV());
                            if (!interfaceC09780Mr.B04().A00.isEmpty()) {
                                sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                A02("metadata", sbA0o, interfaceC09780Mr.B04().A01());
                            }
                            C06R c06rB6V = interfaceC09780Mr.B6V();
                            if (c06rB6V != null) {
                                sbA0o.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                sbA0o.append("\"points\":[");
                                boolean z2 = true;
                                for (int i5 = 0; i5 < c06rB6V.A01; i5++) {
                                    long millis = TimeUnit.NANOSECONDS.toMillis(c06rB6V.A03[i5]);
                                    String str = c06rB6V.A06[i5];
                                    C06S c06s = c06rB6V.A04[i5];
                                    if (z2) {
                                        z2 = false;
                                    } else {
                                        sbA0o.append(',');
                                    }
                                    sbA0o.append("{\"name\":\"");
                                    sbA0o.append(A00(str));
                                    sbA0o.append('\"');
                                    sbA0o.append(",\"value\":");
                                    sbA0o.append(millis);
                                    if (c06s != null) {
                                        sbA0o.append(",\"data\":{");
                                        boolean z3 = true;
                                        int i6 = 0;
                                        int i7 = 0;
                                        while (i6 < c06s.A00) {
                                            String[] strArr = c06s.A02;
                                            String str2 = strArr[i7];
                                            String str3 = strArr[i7 + 1];
                                            if (z3) {
                                                z3 = false;
                                            } else {
                                                sbA0o.append(',');
                                            }
                                            sbA0o.append('\"');
                                            sbA0o.append(A00(str2));
                                            sbA0o.append("\":\"");
                                            sbA0o.append(A00(str3));
                                            sbA0o.append('\"');
                                            i6++;
                                            i7 += 2;
                                        }
                                        sbA0o.append("}");
                                    }
                                    sbA0o.append("}");
                                }
                                sbA0o.append("]");
                            }
                            String strA0n = C18O.A0n(sbA0o);
                            synchronized (this) {
                                int length = strA0n.length();
                                int i8 = ((length + SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) - 1) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                int i9 = 0;
                                while (i9 < i8) {
                                    C18960nH.A0F("QuickPerformanceLoggerImpl", AbstractC10760Rg.A0Z(i9 > 0 ? "..." : "", strA0n.substring(i9 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, Math.min((i9 + 1) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, length))));
                                    i9++;
                                }
                            }
                            C18960nH.A0F("QuickPerformanceLoggerImpl", "EndQPLSentJson");
                            if (EndToEnd.isRunningEndToEndTest()) {
                                synchronized (this) {
                                }
                                this.A02.contains(Integer.valueOf(interfaceC09780Mr.getMarkerId()));
                            }
                        }
                    }
                };
            case 107:
                boolean z2 = C1FS.A00;
                return ((C4HM) C272118f.A01(16510)).B5c();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                boolean z3 = C1FS.A00;
                return ((C4HM) C272118f.A01(16510)).B5d();
            case 109:
                boolean z4 = C1FS.A00;
                return C30951Qo.A01;
            case 110:
                boolean z5 = C1FS.A00;
                C02M.A05("QuickPerformanceLoggerModule.provideQuickPerformanceLogger", 910903202);
                try {
                    i4 = -1029439381;
                    obj2 = (QuickPerformanceLogger) C1FS.A01.A01();
                    C02M.A00(i4);
                    return obj2;
                } catch (Throwable th) {
                    th = th;
                    i3 = -2069192669;
                    C02M.A00(i3);
                    throw th;
                }
            case 111:
                boolean z6 = C1FS.A00;
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                InterfaceC76683fm c271818c2 = new C271818c(16432);
                InterfaceC76683fm c271918d = new C271918d((InterfaceC76673fl) null, 16984);
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16429);
                if (quickPerformanceLoggerGKs.shouldProcessPerfEventsOnIdle()) {
                    c271818c2 = c271918d;
                }
                return new C1IM(c271818c2, scheduledExecutorService);
            case 112:
                boolean z7 = C1FS.A00;
                final C62302s0 c62302s0 = new C62302s0(C272118f.A01(66011), 37);
                return new QuickPerformanceLoggerGKs(c62302s0) { // from class: X.1FU
                    public final int A00;
                    public final int A01;
                    public final int A02;
                    public final int A03;
                    public final int A04;
                    public final int A05;
                    public final int A06;
                    public final int A07;
                    public final long A08;
                    public final long A09;
                    public final C0M4 A0A;
                    public final InterfaceC12750aj A0B;
                    public final boolean A0C;
                    public final boolean A0D;
                    public final boolean A0E;
                    public final boolean A0F;
                    public final boolean A0G;
                    public final boolean A0H;
                    public final boolean A0I;
                    public final boolean A0J;
                    public final boolean A0K;
                    public final boolean A0L;
                    public final boolean A0M;
                    public final boolean A0N;
                    public final boolean A0O;
                    public final boolean A0P;
                    public final boolean A0Q;
                    public final boolean A0R;
                    public final boolean A0S;
                    public final boolean A0T;
                    public final boolean A0U;
                    public final boolean A0V;
                    public final int[] A0W;
                    public final String[] A0X;
                    public volatile C31081Rc A0Y;

                    {
                        int iAxI;
                        int length;
                        C273418w c273418wA00 = C273518x.A00(131090);
                        C273418w c273418wA002 = C273518x.A00(131089);
                        this.A0A = c273418wA002;
                        int[] iArr2 = null;
                        this.A0B = c62302s0;
                        c62302s0.get();
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        InterfaceC88924Cq interfaceC88924Cq = (InterfaceC88924Cq) c273418wA00.A00.get();
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                        this.A0P = mobileConfigUnsafeContext.Ac4(2342155274074264266L);
                        this.A0Q = mobileConfigUnsafeContext.Ac4(2342155274074329803L);
                        this.A0H = mobileConfigUnsafeContext.Ac4(36312664292529552L);
                        MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC88924Cq;
                        this.A0K = mobileConfigUnsafeContext2.Ac4(2324141287881643417L);
                        int iAxI2 = (int) mobileConfigUnsafeContext2.AxI(18579753644722193L);
                        this.A02 = iAxI2 == 0 ? (int) mobileConfigUnsafeContext.AxI(36601913160046567L) : iAxI2;
                        this.A0D = mobileConfigUnsafeContext.Ac4(36313398731938958L);
                        this.A04 = (int) mobileConfigUnsafeContext.AxI(36594873708775940L);
                        this.A03 = (int) mobileConfigUnsafeContext.AxI(36594873708841477L);
                        this.A07 = (int) mobileConfigUnsafeContext.AxI(36594873708710403L);
                        this.A06 = (int) mobileConfigUnsafeContext.AxI(36594873708972550L);
                        this.A05 = (int) mobileConfigUnsafeContext.AxI(36594873709038087L);
                        mobileConfigUnsafeContext.Ac4(36313398732397711L);
                        mobileConfigUnsafeContext.Ac4(36313398732463248L);
                        mobileConfigUnsafeContext.AxI(36594873709234696L);
                        this.A0E = mobileConfigUnsafeContext.Ac4(36313398732594321L);
                        String strBGD = mobileConfigUnsafeContext.BGD(36878204111160188L);
                        if (strBGD != null && (length = strBGD.length()) != 0) {
                            int i5 = 1;
                            for (int iIndexOf = strBGD.indexOf(44); iIndexOf >= 0; iIndexOf = strBGD.indexOf(44, iIndexOf + 1)) {
                                i5++;
                            }
                            iArr2 = new int[i5];
                            int i6 = 0;
                            int i7 = 0;
                            for (int i8 = 0; i8 < length; i8++) {
                                char cCharAt = strBGD.charAt(i8);
                                if (Character.isDigit(cCharAt)) {
                                    i7 = (i7 * 10) + (cCharAt - '0');
                                } else if (cCharAt == ',') {
                                    iArr2[i6] = i7;
                                    i6++;
                                    i7 = 0;
                                }
                            }
                            if (i5 > 0) {
                                iArr2[i6] = i7;
                            }
                        }
                        this.A0W = iArr2;
                        this.A0S = mobileConfigUnsafeContext.Ac4(36315597755197323L);
                        this.A0I = mobileConfigUnsafeContext.Ac4(36316315014671376L);
                        this.A0U = mobileConfigUnsafeContext.Ac4(36316641432186146L);
                        this.A08 = mobileConfigUnsafeContext.AxI(36598116408955216L) * 1000;
                        if (mobileConfigUnsafeContext.Ac4(36316907720159133L)) {
                            this.A0X = mobileConfigUnsafeContext.BGD(36879857673634805L).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            mobileConfigUnsafeContext.BGD(36879857673765878L);
                        } else {
                            this.A0X = new String[0];
                        }
                        this.A0F = mobileConfigUnsafeContext.Ac4(36317693699175180L);
                        this.A0J = mobileConfigUnsafeContext.Ac4(36317693699765007L);
                        this.A01 = (int) mobileConfigUnsafeContext.AxI(36599168676533114L);
                        mobileConfigUnsafeContext.Ac4(36317766713684834L);
                        this.A0V = mobileConfigUnsafeContext.Ac4(2342160775927444323L);
                        this.A0R = mobileConfigUnsafeContext.Ac4(36317693699502862L);
                        if (C272118f.A01(131141) == C02P.A0D) {
                            iAxI = 1;
                            this.A0T = true;
                        } else {
                            this.A0T = mobileConfigUnsafeContext.Ac4(36320867680011181L);
                            iAxI = (int) mobileConfigUnsafeContext.AxI(36602342656841901L);
                        }
                        this.A00 = iAxI;
                        this.A0O = mobileConfigUnsafeContext.Ac4(36323165487517669L);
                        this.A09 = mobileConfigUnsafeContext.AxI(36604640464280842L);
                        this.A0G = mobileConfigUnsafeContext.Ac4(36323165487714279L);
                        this.A0M = mobileConfigUnsafeContext.Ac4(36323165487648742L);
                        this.A0N = mobileConfigUnsafeContext.Ac4(36323165487779816L);
                        this.A0C = mobileConfigUnsafeContext.Ac4(36320408118706499L);
                        this.A0L = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA002.A00.get())).Ac4(72342101261557996L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean aggregateCrashEvents() {
                        return this.A0C;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public long aggregationCachingIntervalMs() {
                        return this.A08;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableCrashReporting() {
                        return this.A0D;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableCrashResiliencyHigherGuaranteeStorage() {
                        return this.A0E;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableHealthCounters() {
                        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0A.get())).Ac4(72341779139010240L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableHealthCountersBgUpdate() {
                        return C18N.A1X(C18N.A0N(this.A0A), 2378184788353031873L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableInstrumentationErrorDetection() {
                        return this.A0F;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableInstrumentationErrorDetectionV2() {
                        return this.A0J;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableSamplingBasisFixForNonRandomSampleMethod() {
                        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0A.get())).Ac4(72340207180976602L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean enableTracing() {
                        this.A0B.get();
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320867680469934L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getEnhancedInitStageTransitStrategy() {
                        return this.A00;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getHealthCountersBufferSize() {
                        return C18N.A08(C18N.A0N(this.A0A), 72623254115779913L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getHealthCountersInitStage() {
                        return (int) ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0A.get())).AxI(72623254115910986L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getHealthCountersSessionSamplingRate() {
                        return C18N.A08(C18N.A0N(this.A0A), 72623254116173132L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int[] getHoldoutAllowedMarkerIds() {
                        String strA0v = C18N.A0v(C18N.A0N(this.A0A), 72903324638183667L);
                        if (TextUtils.isEmpty(strA0v)) {
                            return new int[0];
                        }
                        String[] strArrSplit = strA0v.split(", ");
                        int length = strArrSplit.length;
                        int[] iArr2 = new int[length];
                        for (int i5 = 0; i5 < length; i5++) {
                            try {
                                iArr2[i5] = Integer.parseInt(strArrSplit[i5]);
                            } catch (NumberFormatException unused) {
                                return new int[0];
                            }
                        }
                        return iArr2;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getInstrumentationMistakesStackTraceSamplingRate() {
                        return this.A01;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int[] getMarkerLossTrackingOverrides() {
                        return this.A0W;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public C31081Rc getMetadataGKs() {
                        if (this.A0Y == null) {
                            synchronized (this) {
                                if (this.A0Y == null) {
                                    this.A0Y = new C31081Rc();
                                }
                            }
                        }
                        return this.A0Y;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getOrangeBoxV2DataBufferSize() {
                        return this.A03;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getOrangeBoxV2EventsTableSize() {
                        return this.A04;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getOrangeBoxV3AnnotationsTableSize() {
                        return this.A05;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getOrangeBoxV3EventsTableSize() {
                        return this.A06;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int getOrangeBoxVersion() {
                        return this.A07;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public long getScrollHealthSampleRate() {
                        return this.A09;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public long getUpdatePeriodMs() {
                        return C18N.A0B(C18N.A0N(this.A0A), 72623254115976523L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isAggregationDiskCacheEnabled() {
                        return this.A0U;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isAppIdBasedConfigWithSamplingFallbackEnabled() {
                        return true;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isFrameCounterEnabled() {
                        return this.A0G;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isHealthMonitoringEnabled() {
                        return this.A0H;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isLocalAggregationEnabled() {
                        return this.A0K;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isMetadataProvidersFixEnabled() {
                        this.A0B.get();
                        return C18N.A1X(C1CO.A08(), 36322830480067986L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isMethodTracerEnabled() {
                        return this.A0M;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isMethodTracerInjectionEnabled() {
                        return this.A0N;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isSamplingFallbackEnabled() {
                        return this.A0L;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean isScrollHealthTracingEnabled() {
                        return this.A0O;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public int localAggregationEventLimit() {
                        return this.A02;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean replayEarlyEventsToCrashResiliency() {
                        return false;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean setLoggerOnMarkerStart() {
                        return true;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean shouldAllowTracer() {
                        return this.A0P;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean shouldCheckIsTracing() {
                        return this.A0Q;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean shouldDelayXplatQPL() {
                        return this.A0R;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean shouldProcessPerfEventsOnIdle() {
                        return this.A0I;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean shouldReportTriggerSourceAsCrucial() {
                        return this.A0V;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean shouldSendAggregatedEventsOnBackground() {
                        return true;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean shouldTrackOrangeBoxDataLossRatio() {
                        return this.A0S;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean useEarlyConfiguration() {
                        this.A0B.get();
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320867680928689L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean useEnhancedInit() {
                        return this.A0T;
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean useLazyAnalytics2LoggerForQplEvent() {
                        return ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0A.get())).Ac4(72340366098830117L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean useNativeHealthCounters() {
                        return C18N.A1X(C18N.A0N(this.A0A), 2378184788353097410L);
                    }

                    @Override // com.facebook.quicklog.QuickPerformanceLoggerGKs
                    public boolean useSelectedMarkersHoldout() {
                        if ("robolectric".equals(Build.FINGERPRINT)) {
                            return false;
                        }
                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0G(contextA00, 0);
                        return C16320gt.A01(contextA00).ABZ;
                    }
                };
            case 113:
                boolean z8 = C1FS.A00;
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs2 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                final C271818c c271818c3 = new C271818c(16494);
                final C271818c c271818c4 = new C271818c(16432);
                if (!quickPerformanceLoggerGKs2.isScrollHealthTracingEnabled()) {
                    return new C1J7();
                }
                ?? r0 = new Object(c271818c3, c271818c4) { // from class: X.3Ha
                    public final InterfaceC12750aj A00;
                    public final InterfaceC12750aj A01;

                    {
                        this.A01 = c271818c3;
                        this.A00 = c271818c4;
                    }
                };
                quickPerformanceLoggerGKs2.getScrollHealthSampleRate();
                quickPerformanceLoggerGKs2.isFrameCounterEnabled();
                return new C59140Tj4(r0);
            case 114:
                boolean z9 = C1FS.A00;
                return new C1JV();
            case 115:
                boolean z10 = C1FS.A00;
                return new C29831Kz();
            case 116:
                boolean z11 = C1FS.A00;
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs3 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                return (quickPerformanceLoggerGKs3.enableHealthCounters() && ((Random) AbstractC272018e.A06(131137)).nextInt(quickPerformanceLoggerGKs3.getHealthCountersSessionSamplingRate()) == 0) ? quickPerformanceLoggerGKs3.useNativeHealthCounters() ? C54498R8g.A03 : C54497R8f.A03 : C1JO.A01;
            case 117:
                boolean z12 = C1FS.A00;
                AwakeTimeSinceBootClock awakeTimeSinceBootClock = (AwakeTimeSinceBootClock) C272118f.A01(65755);
                C4HM c4hm = (C4HM) C272118f.A01(16510);
                C0K3 c0k3 = (C0K3) C272118f.A01(16495);
                C62752sj c62752sj = new C62752sj(8);
                InterfaceC89204Dz interfaceC89204DzAfp = c4hm.Afp();
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
                Random random = new Random();
                C271818c c271818c5 = new C271818c(16506);
                C271918d c271918d2 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16942);
                C1FT c1ft = (C1FT) C272118f.A01(16513);
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs4 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                AbstractC28911Gu.A00 = (AnonymousClass444) C272118f.A01(16512);
                return new C1JT(awakeTimeSinceBootClock, interfaceC89204DzAfp, new C1JQ(awakeTimeSinceBootClock, interfaceC17960lN, c0k3, interfaceC89204DzAfp, (InterfaceC89454Ff) C272118f.A01(16500), random, c62752sj, c271818c5, c271918d2), c1ft, random, quickPerformanceLoggerGKs4.getMarkerLossTrackingOverrides());
            case 118:
                boolean z13 = C1FS.A00;
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs5 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                C1MQ c1mq = (C1MQ) C272118f.A01(66308);
                C1RQ c1rq = (C1RQ) C272118f.A01(16506);
                boolean zUseLazyAnalytics2LoggerForQplEvent = quickPerformanceLoggerGKs5.useLazyAnalytics2LoggerForQplEvent();
                C1PK c1pkA00 = C1ND.A00((FbUserSession) obj);
                return zUseLazyAnalytics2LoggerForQplEvent ? new C1RR(c1pkA00, c1mq, c1rq) : new C1RR(c1mq.A01(c1pkA00), c1rq);
            case 119:
                boolean z14 = C1FS.A00;
                return new C4J8();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                boolean z15 = C1FS.A00;
                return new C31011Qu();
            case 121:
                boolean z16 = C1FS.A00;
                return ((C4HM) C272118f.A01(16510)).Afp();
            case 122:
                boolean z17 = C1FS.A00;
                return new C1RQ((C0NH) C272118f.A01(65727));
            case 123:
                boolean z18 = C1FS.A00;
                return new C1HO((C1HN) C272118f.A01(65883), new C271818c(16506));
            case 124:
                boolean z19 = C1FS.A00;
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs6 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                final C271818c c271818c6 = quickPerformanceLoggerGKs6.isHealthMonitoringEnabled() ? new C271818c(16501) : null;
                if (!quickPerformanceLoggerGKs6.enableCrashResiliencyHigherGuaranteeStorage()) {
                    return new C0E9(c271818c6, C04f.A00().A01, quickPerformanceLoggerGKs6.getOrangeBoxV2EventsTableSize(), quickPerformanceLoggerGKs6.getOrangeBoxV2DataBufferSize(), quickPerformanceLoggerGKs6.shouldTrackOrangeBoxDataLossRatio());
                }
                int orangeBoxVersion = quickPerformanceLoggerGKs6.getOrangeBoxVersion();
                if (orangeBoxVersion == 3 || orangeBoxVersion == 4) {
                    orangeBoxV3EventsTableSize = quickPerformanceLoggerGKs6.getOrangeBoxV3EventsTableSize();
                    orangeBoxV3AnnotationsTableSize = quickPerformanceLoggerGKs6.getOrangeBoxV3AnnotationsTableSize();
                } else {
                    orangeBoxV3EventsTableSize = quickPerformanceLoggerGKs6.getOrangeBoxV2EventsTableSize();
                    orangeBoxV3AnnotationsTableSize = quickPerformanceLoggerGKs6.getOrangeBoxV2DataBufferSize();
                }
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324174804964713L);
                ArrayList arrayList = new ArrayList(C1JG.A00(new Object[]{C05I.A03, C05I.A01, C05I.A00}));
                if (zAc4) {
                    arrayList.add(C05I.A02);
                }
                C04f c04fA00 = C04f.A00();
                boolean zShouldTrackOrangeBoxDataLossRatio = quickPerformanceLoggerGKs6.shouldTrackOrangeBoxDataLossRatio();
                final C05M[] c05mArr = (C05M[]) arrayList.toArray(new C05M[0]);
                if (c05mArr != null) {
                    int length = c05mArr.length;
                    iArr = new int[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        iArr[i5] = c05mArr[i5].A00;
                    }
                } else {
                    iArr = new int[0];
                }
                Arrays.sort(iArr);
                if (orangeBoxVersion != 3) {
                    c05sArr = new C05S[2];
                    InterfaceC12750aj interfaceC12750aj = c04fA00.A01;
                    if (orangeBoxVersion != 4) {
                        c05sArr[0] = new C0E9(c271818c6, interfaceC12750aj, orangeBoxV3EventsTableSize, orangeBoxV3AnnotationsTableSize, zShouldTrackOrangeBoxDataLossRatio);
                        if (c05mArr == null) {
                            c05mArr = new C05M[0];
                        }
                        c05sArr[1] = new C05S(c271818c6, c05mArr) { // from class: X.05W
                            public final SparseArray A00 = new SparseArray();
                            public final InterfaceC12750aj A01;
                            public final List A02;

                            @Override // p000X.C05S
                            public void BU5(File file, String str) throws IOException {
                                C24750yX.A0G(file, 0);
                                try {
                                    RandomAccessFile randomAccessFile = new RandomAccessFile(AbstractC10760Rg.A0k(file.getCanonicalPath(), "/qpl_higher_guarantee_", str), "rw");
                                    try {
                                        A00(randomAccessFile, 0L);
                                        randomAccessFile.close();
                                    } finally {
                                    }
                                } catch (IOException unused) {
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void D3k(C0N2 c0n2) {
                                C24750yX.A0G(c0n2, 0);
                                SparseArray sparseArray = this.A00;
                                int size = sparseArray.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    sparseArray.get(sparseArray.keyAt(i6));
                                }
                            }

                            private final void A00(RandomAccessFile randomAccessFile, long j) throws IOException {
                                try {
                                    try {
                                        randomAccessFile.seek(j);
                                        randomAccessFile.writeInt(2);
                                        long j2 = j + 4;
                                        for (C05P c05p : this.A02) {
                                            randomAccessFile.seek(j2);
                                            int i6 = c05p.A01;
                                            randomAccessFile.writeInt(i6);
                                            randomAccessFile.writeInt(c05p.A03);
                                            randomAccessFile.writeInt(0);
                                            randomAccessFile.writeInt(0);
                                            FileChannel channel = randomAccessFile.getChannel();
                                            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                                            IntBuffer intBufferAsIntBuffer = channel.map(mapMode, j2 + 8, 8L).asIntBuffer();
                                            long j3 = j2 + 16;
                                            int i7 = c05p.A00 * c05p.A02;
                                            long j4 = i7;
                                            MappedByteBuffer map = randomAccessFile.getChannel().map(mapMode, j3, j4);
                                            j2 = j3 + j4;
                                            if (map != null) {
                                                C062705j c062705j = new C062705j(c05p, map, i7);
                                                if (intBufferAsIntBuffer != null) {
                                                    this.A00.put(i6, new C062905l(c062705j, c05p, intBufferAsIntBuffer, this.A01));
                                                }
                                            }
                                            C24750yX.A08();
                                            throw C0RU.createAndThrow();
                                        }
                                        randomAccessFile.close();
                                    } finally {
                                    }
                                } catch (IOException unused) {
                                }
                            }

                            @Override // p000X.C05S
                            public long BFt() {
                                int i6 = 0;
                                for (C05P c05p : this.A02) {
                                    C24750yX.A0G(c05p, 0);
                                    i6 += (c05p.A00 * c05p.A02) + 16;
                                }
                                return i6 + 4;
                            }

                            @Override // p000X.C05S
                            public Integer BFv() {
                                return AbstractC062605i.A00;
                            }

                            @Override // p000X.C05S
                            public int BFw() {
                                return 1;
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void Cn7(int i6, int i7, String str, int i8) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.Cn7(i6, i7, str, i8);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void Cn8(int i6, int i7, String str, String str2) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.Cn8(i6, i7, str, str2);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void Cn9(int i6, int i7) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.Cn9(i6, i7);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnA(int i6, int i7) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnA(i6, i7);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnB(int i6, int i7, String str, long j) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnB(i6, i7, str, j);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnC(int i6, int i7, boolean z20) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnC(i6, i7, z20);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnD() {
                                SparseArray sparseArray = this.A00;
                                int size = sparseArray.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    ((C062905l) sparseArray.get(sparseArray.keyAt(i6))).CnD();
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnE(int i6, int i7, boolean z20) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnE(i6, i7, z20);
                                }
                            }

                            {
                                this.A01 = c271818c6;
                                ArrayList arrayList2 = new ArrayList();
                                for (C05M c05m : c05mArr) {
                                    arrayList2.add(c05m.A04.getValue());
                                }
                                this.A02 = AbstractC12100Xa.A0m(arrayList2);
                            }

                            @Override // p000X.C05S
                            public void BU6(RandomAccessFile randomAccessFile, long j) throws IOException {
                                A00(randomAccessFile, j);
                            }
                        };
                        interfaceC09320Kb = new InterfaceC09320Kb() { // from class: X.0EA
                            @Override // p000X.InterfaceC09320Kb
                            public final int BFu(int i6) {
                                return Arrays.binarySearch(iArr, i6) >= 0 ? 1 : 0;
                            }
                        };
                    } else {
                        c05sArr[0] = new C05T(c271818c6, interfaceC12750aj, orangeBoxV3EventsTableSize, orangeBoxV3AnnotationsTableSize, zShouldTrackOrangeBoxDataLossRatio);
                        if (c05mArr == null) {
                            c05mArr = new C05M[0];
                        }
                        c05sArr[1] = new C05S(c271818c6, c05mArr) { // from class: X.05W
                            public final SparseArray A00 = new SparseArray();
                            public final InterfaceC12750aj A01;
                            public final List A02;

                            @Override // p000X.C05S
                            public void BU5(File file, String str) throws IOException {
                                C24750yX.A0G(file, 0);
                                try {
                                    RandomAccessFile randomAccessFile = new RandomAccessFile(AbstractC10760Rg.A0k(file.getCanonicalPath(), "/qpl_higher_guarantee_", str), "rw");
                                    try {
                                        A00(randomAccessFile, 0L);
                                        randomAccessFile.close();
                                    } finally {
                                    }
                                } catch (IOException unused) {
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void D3k(C0N2 c0n2) {
                                C24750yX.A0G(c0n2, 0);
                                SparseArray sparseArray = this.A00;
                                int size = sparseArray.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    sparseArray.get(sparseArray.keyAt(i6));
                                }
                            }

                            private final void A00(RandomAccessFile randomAccessFile, long j) throws IOException {
                                try {
                                    try {
                                        randomAccessFile.seek(j);
                                        randomAccessFile.writeInt(2);
                                        long j2 = j + 4;
                                        for (C05P c05p : this.A02) {
                                            randomAccessFile.seek(j2);
                                            int i6 = c05p.A01;
                                            randomAccessFile.writeInt(i6);
                                            randomAccessFile.writeInt(c05p.A03);
                                            randomAccessFile.writeInt(0);
                                            randomAccessFile.writeInt(0);
                                            FileChannel channel = randomAccessFile.getChannel();
                                            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                                            IntBuffer intBufferAsIntBuffer = channel.map(mapMode, j2 + 8, 8L).asIntBuffer();
                                            long j3 = j2 + 16;
                                            int i7 = c05p.A00 * c05p.A02;
                                            long j4 = i7;
                                            MappedByteBuffer map = randomAccessFile.getChannel().map(mapMode, j3, j4);
                                            j2 = j3 + j4;
                                            if (map != null) {
                                                C062705j c062705j = new C062705j(c05p, map, i7);
                                                if (intBufferAsIntBuffer != null) {
                                                    this.A00.put(i6, new C062905l(c062705j, c05p, intBufferAsIntBuffer, this.A01));
                                                }
                                            }
                                            C24750yX.A08();
                                            throw C0RU.createAndThrow();
                                        }
                                        randomAccessFile.close();
                                    } finally {
                                    }
                                } catch (IOException unused) {
                                }
                            }

                            @Override // p000X.C05S
                            public long BFt() {
                                int i6 = 0;
                                for (C05P c05p : this.A02) {
                                    C24750yX.A0G(c05p, 0);
                                    i6 += (c05p.A00 * c05p.A02) + 16;
                                }
                                return i6 + 4;
                            }

                            @Override // p000X.C05S
                            public Integer BFv() {
                                return AbstractC062605i.A00;
                            }

                            @Override // p000X.C05S
                            public int BFw() {
                                return 1;
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void Cn7(int i6, int i7, String str, int i8) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.Cn7(i6, i7, str, i8);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void Cn8(int i6, int i7, String str, String str2) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.Cn8(i6, i7, str, str2);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void Cn9(int i6, int i7) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.Cn9(i6, i7);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnA(int i6, int i7) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnA(i6, i7);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnB(int i6, int i7, String str, long j) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnB(i6, i7, str, j);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnC(int i6, int i7, boolean z20) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnC(i6, i7, z20);
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnD() {
                                SparseArray sparseArray = this.A00;
                                int size = sparseArray.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    ((C062905l) sparseArray.get(sparseArray.keyAt(i6))).CnD();
                                }
                            }

                            @Override // p000X.InterfaceC09760Mm
                            public void CnE(int i6, int i7, boolean z20) {
                                C062905l c062905l = (C062905l) this.A00.get(i6);
                                if (c062905l != null) {
                                    c062905l.CnE(i6, i7, z20);
                                }
                            }

                            {
                                this.A01 = c271818c6;
                                ArrayList arrayList2 = new ArrayList();
                                for (C05M c05m : c05mArr) {
                                    arrayList2.add(c05m.A04.getValue());
                                }
                                this.A02 = AbstractC12100Xa.A0m(arrayList2);
                            }

                            @Override // p000X.C05S
                            public void BU6(RandomAccessFile randomAccessFile, long j) throws IOException {
                                A00(randomAccessFile, j);
                            }
                        };
                        interfaceC09320Kb = new InterfaceC09320Kb() { // from class: X.05X
                            @Override // p000X.InterfaceC09320Kb
                            public final int BFu(int i6) {
                                return Arrays.binarySearch(iArr, i6) >= 0 ? 1 : 0;
                            }
                        };
                    }
                } else {
                    C10D c10d = new C10D(c271818c6, c04fA00.A01, orangeBoxV3EventsTableSize, orangeBoxV3AnnotationsTableSize, zShouldTrackOrangeBoxDataLossRatio);
                    if (c05mArr == null) {
                        c05mArr = new C05M[0];
                    }
                    c05sArr = new C05S[]{c10d, new C05S(c271818c6, c05mArr) { // from class: X.05W
                        public final SparseArray A00 = new SparseArray();
                        public final InterfaceC12750aj A01;
                        public final List A02;

                        @Override // p000X.C05S
                        public void BU5(File file, String str) throws IOException {
                            C24750yX.A0G(file, 0);
                            try {
                                RandomAccessFile randomAccessFile = new RandomAccessFile(AbstractC10760Rg.A0k(file.getCanonicalPath(), "/qpl_higher_guarantee_", str), "rw");
                                try {
                                    A00(randomAccessFile, 0L);
                                    randomAccessFile.close();
                                } finally {
                                }
                            } catch (IOException unused) {
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void D3k(C0N2 c0n2) {
                            C24750yX.A0G(c0n2, 0);
                            SparseArray sparseArray = this.A00;
                            int size = sparseArray.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                sparseArray.get(sparseArray.keyAt(i6));
                            }
                        }

                        private final void A00(RandomAccessFile randomAccessFile, long j) throws IOException {
                            try {
                                try {
                                    randomAccessFile.seek(j);
                                    randomAccessFile.writeInt(2);
                                    long j2 = j + 4;
                                    for (C05P c05p : this.A02) {
                                        randomAccessFile.seek(j2);
                                        int i6 = c05p.A01;
                                        randomAccessFile.writeInt(i6);
                                        randomAccessFile.writeInt(c05p.A03);
                                        randomAccessFile.writeInt(0);
                                        randomAccessFile.writeInt(0);
                                        FileChannel channel = randomAccessFile.getChannel();
                                        FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                                        IntBuffer intBufferAsIntBuffer = channel.map(mapMode, j2 + 8, 8L).asIntBuffer();
                                        long j3 = j2 + 16;
                                        int i7 = c05p.A00 * c05p.A02;
                                        long j4 = i7;
                                        MappedByteBuffer map = randomAccessFile.getChannel().map(mapMode, j3, j4);
                                        j2 = j3 + j4;
                                        if (map != null) {
                                            C062705j c062705j = new C062705j(c05p, map, i7);
                                            if (intBufferAsIntBuffer != null) {
                                                this.A00.put(i6, new C062905l(c062705j, c05p, intBufferAsIntBuffer, this.A01));
                                            }
                                        }
                                        C24750yX.A08();
                                        throw C0RU.createAndThrow();
                                    }
                                    randomAccessFile.close();
                                } finally {
                                }
                            } catch (IOException unused) {
                            }
                        }

                        @Override // p000X.C05S
                        public long BFt() {
                            int i6 = 0;
                            for (C05P c05p : this.A02) {
                                C24750yX.A0G(c05p, 0);
                                i6 += (c05p.A00 * c05p.A02) + 16;
                            }
                            return i6 + 4;
                        }

                        @Override // p000X.C05S
                        public Integer BFv() {
                            return AbstractC062605i.A00;
                        }

                        @Override // p000X.C05S
                        public int BFw() {
                            return 1;
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void Cn7(int i6, int i7, String str, int i8) {
                            C062905l c062905l = (C062905l) this.A00.get(i6);
                            if (c062905l != null) {
                                c062905l.Cn7(i6, i7, str, i8);
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void Cn8(int i6, int i7, String str, String str2) {
                            C062905l c062905l = (C062905l) this.A00.get(i6);
                            if (c062905l != null) {
                                c062905l.Cn8(i6, i7, str, str2);
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void Cn9(int i6, int i7) {
                            C062905l c062905l = (C062905l) this.A00.get(i6);
                            if (c062905l != null) {
                                c062905l.Cn9(i6, i7);
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void CnA(int i6, int i7) {
                            C062905l c062905l = (C062905l) this.A00.get(i6);
                            if (c062905l != null) {
                                c062905l.CnA(i6, i7);
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void CnB(int i6, int i7, String str, long j) {
                            C062905l c062905l = (C062905l) this.A00.get(i6);
                            if (c062905l != null) {
                                c062905l.CnB(i6, i7, str, j);
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void CnC(int i6, int i7, boolean z20) {
                            C062905l c062905l = (C062905l) this.A00.get(i6);
                            if (c062905l != null) {
                                c062905l.CnC(i6, i7, z20);
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void CnD() {
                            SparseArray sparseArray = this.A00;
                            int size = sparseArray.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                ((C062905l) sparseArray.get(sparseArray.keyAt(i6))).CnD();
                            }
                        }

                        @Override // p000X.InterfaceC09760Mm
                        public void CnE(int i6, int i7, boolean z20) {
                            C062905l c062905l = (C062905l) this.A00.get(i6);
                            if (c062905l != null) {
                                c062905l.CnE(i6, i7, z20);
                            }
                        }

                        {
                            this.A01 = c271818c6;
                            ArrayList arrayList2 = new ArrayList();
                            for (C05M c05m : c05mArr) {
                                arrayList2.add(c05m.A04.getValue());
                            }
                            this.A02 = AbstractC12100Xa.A0m(arrayList2);
                        }

                        @Override // p000X.C05S
                        public void BU6(RandomAccessFile randomAccessFile, long j) throws IOException {
                            A00(randomAccessFile, j);
                        }
                    }};
                    interfaceC09320Kb = new InterfaceC09320Kb() { // from class: X.104
                        @Override // p000X.InterfaceC09320Kb
                        public final int BFu(int i6) {
                            return Arrays.binarySearch(iArr, i6) >= 0 ? 1 : 0;
                        }
                    };
                }
                return new C05S(interfaceC09320Kb, c05sArr) { // from class: X.05Y
                    public final InterfaceC09320Kb A00;
                    public final C05S[] A01;

                    @Override // p000X.C05S
                    public long BFt() {
                        long jBFt = 0;
                        int i6 = 0;
                        while (true) {
                            C05S[] c05sArr2 = this.A01;
                            if (i6 >= 2) {
                                return jBFt;
                            }
                            jBFt += c05sArr2[i6].BFt();
                            i6++;
                        }
                    }

                    @Override // p000X.C05S
                    public Integer BFv() {
                        return C0RG.A0C;
                    }

                    @Override // p000X.C05S
                    public int BFw() {
                        return 0;
                    }

                    @Override // p000X.C05S
                    public void BU5(File file, String str) {
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, AbstractC10760Rg.A0Z("qpl_resilience_storage", str)), "rw");
                            try {
                                BU6(randomAccessFile, 0L);
                                randomAccessFile.close();
                            } finally {
                            }
                        } catch (Throwable th2) {
                            th2.getMessage();
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void Cn7(int i6, int i7, String str, int i8) {
                        this.A01[this.A00.BFu(i6)].Cn7(i6, i7, str, i8);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void Cn8(int i6, int i7, String str, String str2) {
                        this.A01[this.A00.BFu(i6)].Cn8(i6, i7, str, str2);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void Cn9(int i6, int i7) {
                        this.A01[this.A00.BFu(i6)].Cn9(i6, i7);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnA(int i6, int i7) {
                        this.A01[this.A00.BFu(i6)].CnA(i6, i7);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnB(int i6, int i7, String str, long j) {
                        this.A01[this.A00.BFu(i6)].CnB(i6, i7, str, j);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnC(int i6, int i7, boolean z20) {
                        this.A01[this.A00.BFu(i6)].CnC(i6, i7, z20);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnD() {
                        C05S[] c05sArr2 = this.A01;
                        int i6 = 0;
                        do {
                            c05sArr2[i6].CnD();
                            i6++;
                        } while (i6 < 2);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnE(int i6, int i7, boolean z20) {
                        this.A01[this.A00.BFu(i6)].CnE(i6, i7, z20);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void D3k(C0N2 c0n2) {
                        C05S[] c05sArr2 = this.A01;
                        int i6 = 0;
                        do {
                            c05sArr2[i6].D3k(c0n2);
                            i6++;
                        } while (i6 < 2);
                    }

                    {
                        this.A00 = interfaceC09320Kb;
                        this.A01 = c05sArr;
                    }

                    @Override // p000X.C05S
                    public void BU6(RandomAccessFile randomAccessFile, long j) throws IOException {
                        try {
                            randomAccessFile.seek(j);
                            C05S[] c05sArr2 = this.A01;
                            randomAccessFile.writeInt(2);
                            long jBFt = j + 4 + 32;
                            int i6 = 0;
                            do {
                                randomAccessFile.seek((i6 * 16) + 4);
                                randomAccessFile.writeLong(jBFt);
                                randomAccessFile.writeInt(c05sArr2[i6].BFv().intValue());
                                randomAccessFile.writeInt(c05sArr2[i6].BFw());
                                c05sArr2[i6].BU6(randomAccessFile, jBFt);
                                jBFt += c05sArr2[i6].BFt();
                                i6++;
                            } while (i6 < 2);
                        } catch (IOException unused) {
                        }
                    }
                };
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                boolean z20 = C1FS.A00;
                return new C1J3(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
            case 126:
                boolean z21 = C1FS.A00;
                C272118f.A01(16485);
                C77953jk c77953jk = null;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310564057383366L)) {
                    return (C4HM) C272118f.A01(16978);
                }
                C271818c c271818c7 = new C271818c(16422);
                C271818c c271818c8 = new C271818c(16509);
                C271818c c271818c9 = new C271818c(16503);
                C271818c c271818c10 = new C271818c(16504);
                C271818c c271818c11 = new C271818c(16498);
                C271818c c271818c12 = new C271818c(66262);
                C271818c c271818c13 = new C271818c(65727);
                C1FT c1ft2 = (C1FT) C272118f.A01(16513);
                Random random2 = (Random) AbstractC272018e.A08(null, null, 131137);
                AwakeTimeSinceBootClock awakeTimeSinceBootClock2 = (AwakeTimeSinceBootClock) C272118f.A01(65755);
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs7 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                C271918d c271918d3 = new C271918d((InterfaceC76673fl) null, 98423);
                C1GL c1gl = new C1GL(c271818c12);
                boolean zUseEnhancedInit = quickPerformanceLoggerGKs7.useEnhancedInit();
                if (zUseEnhancedInit) {
                    C0K3 c0k32 = C3TI.A00;
                    c1im = c0k32;
                    if (c0k32 == null) {
                        C3TI c3ti = new C3TI();
                        C3TI.A00 = c3ti;
                        c1im = c3ti;
                    }
                } else {
                    c1im = new C1IM(c271818c7, (ScheduledExecutorService) C272118f.A01(16429));
                }
                if (quickPerformanceLoggerGKs7.isAppIdBasedConfigWithSamplingFallbackEnabled() && quickPerformanceLoggerGKs7.isSamplingFallbackEnabled() && C18P.A1Z(C77953jk.A01)) {
                    c77953jk = new C77953jk();
                }
                C1IN c1in = new C1IN(awakeTimeSinceBootClock2, c1im, c77953jk, c1gl, c1ft2, random2, c271818c8, c271818c9, c271818c10, c271818c11, c271818c13, c271918d3, zUseEnhancedInit);
                if (!quickPerformanceLoggerGKs7.isHealthMonitoringEnabled()) {
                    return c1in;
                }
                final C271818c c271818c14 = new C271818c(16501);
                C4D9 c4d9 = new C4D9() { // from class: X.1Iq
                    @Override // p000X.C4D9
                    public void AHP(long j, int i6, boolean z22) {
                        ((InterfaceC25060zl) c271818c14.get()).CqU(j, i6, z22);
                    }

                    @Override // p000X.C4D9
                    public void AHQ(long j, int i6, boolean z22) {
                        ((InterfaceC25060zl) c271818c14.get()).CqV(j, i6, z22);
                    }
                };
                if (c1in.A05 == null) {
                    synchronized (c1in) {
                        if (c1in.A05 == null) {
                            c1in.A00 = c4d9;
                        } else {
                            c1in.A05.A00(c4d9);
                        }
                    }
                } else {
                    c1in.A05.A00(c4d9);
                }
                InterfaceC88944Cu interfaceC88944Cu = new InterfaceC88944Cu() { // from class: X.1J4
                    @Override // p000X.InterfaceC88944Cu
                    public final void Bwx() {
                        boolean z22 = C1FS.A00;
                        QPLXplatInitializerImpl.initHybrid();
                        QPLXplatInitializerImpl.onConfigBeenUpdatedNative();
                    }
                };
                if (c1in.A05 == null) {
                    synchronized (c1in) {
                        if (c1in.A05 == null) {
                            c1in.A04 = interfaceC88944Cu;
                            return c1in;
                        }
                    }
                }
                c1in.A05.A0H = interfaceC88944Cu;
                return c1in;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                boolean z22 = C1FS.A00;
                return new C28761Gd();
            case 128:
                boolean z23 = C1FS.A00;
                QuickPerformanceLoggerGKs quickPerformanceLoggerGKs8 = (QuickPerformanceLoggerGKs) C272118f.A01(16496);
                final AwakeTimeSinceBootClock awakeTimeSinceBootClock3 = (AwakeTimeSinceBootClock) C272118f.A01(65755);
                final C49S c49s = (C49S) C272118f.A01(16497);
                if (!quickPerformanceLoggerGKs8.isScrollHealthTracingEnabled() || !quickPerformanceLoggerGKs8.isMethodTracerInjectionEnabled()) {
                    return new C1J9();
                }
                quickPerformanceLoggerGKs8.isMethodTracerEnabled();
                return new AnonymousClass444(awakeTimeSinceBootClock3, c49s) { // from class: X.3TS
                    public final AwakeTimeSinceBootClock A00;
                    public final C49S A01;
                    public final Thread A02;

                    {
                        C18P.A1I(c49s, awakeTimeSinceBootClock3);
                        this.A01 = c49s;
                        this.A00 = awakeTimeSinceBootClock3;
                        Thread thread = Looper.getMainLooper().getThread();
                        C24750yX.A0C(thread);
                        this.A02 = thread;
                    }
                };
            case 129:
                boolean z24 = C1FS.A00;
                return new C1FT();
            case 130:
                boolean z25 = C1FS.A00;
                final C1FT c1ft3 = (C1FT) C272118f.A01(16513);
                return new InterfaceC09760Mm(c1ft3) { // from class: X.3sH
                    public static final List A02 = AbstractC16250gj.A1H(0, 485102895, 485110533, 917442790, 917445959);
                    public final InterfaceC93434Zd A00;
                    public volatile QuickPerformanceLogger A01;

                    {
                        C24750yX.A0G(c1ft3, 1);
                        this.A00 = new C82563sI();
                    }

                    public static final long A00(int i6, int i7) {
                        return (i6 & KeyPairVersion.UINT32MAX) | (i7 << 32);
                    }

                    private final void A01(int i6, int i7, String str) {
                        boolean z26;
                        if (A02.contains(Integer.valueOf(i6))) {
                            return;
                        }
                        long jA00 = A00(i6, i7);
                        synchronized (this) {
                            z26 = this.A00.indexOfKey(jA00) < 0;
                        }
                        if (z26) {
                            if (str == null) {
                                str = StrictModeDI.empty;
                            }
                            A02(i6, (short) 10087, "annotation_name", str);
                        }
                    }

                    private final void A02(int i6, short s, String str, String str2) {
                        QuickPerformanceLogger quickPerformanceLogger = this.A01;
                        if (quickPerformanceLogger != null) {
                            EventBuilder actionId = quickPerformanceLogger.markEventBuilder(i6, C18M.A00(2030)).setActionId(s);
                            if (str != null) {
                                actionId.annotate(str, str2);
                            }
                            actionId.report();
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void Cn7(int i6, int i7, String str, int i8) {
                        A01(i6, i7, str);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void Cn8(int i6, int i7, String str, String str2) {
                        A01(i6, i7, str);
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void Cn9(int i6, int i7) {
                        long jA00 = A00(i6, i7);
                        synchronized (this) {
                            this.A00.remove(jA00);
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnA(int i6, int i7) {
                        boolean z26;
                        if (A02.contains(Integer.valueOf(i6))) {
                            return;
                        }
                        long jA00 = A00(i6, i7);
                        synchronized (this) {
                            InterfaceC93434Zd interfaceC93434Zd = this.A00;
                            int iIndexOfKey = interfaceC93434Zd.indexOfKey(jA00);
                            if (iIndexOfKey >= 0) {
                                interfaceC93434Zd.removeAt(iIndexOfKey);
                                z26 = false;
                            } else {
                                z26 = true;
                            }
                        }
                        if (z26) {
                            A02(i6, (short) 10294, null, null);
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnB(int i6, int i7, String str, long j) {
                        boolean z26;
                        C24750yX.A0G(str, 2);
                        if (A02.contains(Integer.valueOf(i6))) {
                            return;
                        }
                        long jA00 = A00(i6, i7);
                        synchronized (this) {
                            z26 = this.A00.indexOfKey(jA00) < 0;
                        }
                        if (z26) {
                            A02(i6, (short) 10088, "point_name", str);
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void CnC(int i6, int i7, boolean z26) {
                        boolean z27;
                        if (A02.contains(Integer.valueOf(i6))) {
                            return;
                        }
                        long jA00 = A00(i6, i7);
                        synchronized (this) {
                            InterfaceC93434Zd interfaceC93434Zd = this.A00;
                            if (interfaceC93434Zd.indexOfKey(jA00) < 0) {
                                interfaceC93434Zd.append(jA00, Boolean.valueOf(z26));
                                z27 = false;
                            } else {
                                z27 = true;
                            }
                        }
                        if (z27) {
                            A02(i6, (short) 10086, null, null);
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public synchronized void CnD() {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        InterfaceC93434Zd interfaceC93434Zd = this.A00;
                        int size = interfaceC93434Zd.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            if (AnonymousClass001.A1U(interfaceC93434Zd.valueAt(i6))) {
                                arrayListA0t.add(Integer.valueOf(i6));
                            }
                        }
                        int size2 = arrayListA0t.size();
                        for (int i7 = 0; i7 < size2; i7++) {
                            interfaceC93434Zd.removeAt(AnonymousClass001.A01(arrayListA0t.get(i7)));
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public synchronized void CnE(int i6, int i7, boolean z26) {
                        long jA00 = A00(i6, i7);
                        InterfaceC93434Zd interfaceC93434Zd = this.A00;
                        int iIndexOfKey = interfaceC93434Zd.indexOfKey(jA00);
                        if (iIndexOfKey >= 0) {
                            interfaceC93434Zd.setValueAt(iIndexOfKey, Boolean.valueOf(z26));
                        }
                    }

                    @Override // p000X.InterfaceC09760Mm
                    public void D3k(C0N2 c0n2) {
                        C24750yX.A0G(c0n2, 0);
                        this.A01 = c0n2;
                    }
                };
            case 131:
                boolean z26 = C1FS.A00;
                return new C1HU();
            case 132:
            case 133:
                C271818c c271818c15 = new C271818c(49583);
                C29841La c29841La = new C29841La();
                c29841La.A00 = c271818c15;
                return c29841La;
            case 134:
                return AnalyticsClientModule.A00.A01();
            case 135:
                C02M.A05("AnalyticsClientModule.provideAnalyticsLogger", -814377388);
                try {
                    i4 = -337552027;
                    obj2 = (C35271fg) C272118f.A01(16662);
                    C02M.A00(i4);
                    return obj2;
                } catch (Throwable th2) {
                    th = th2;
                    i3 = 1901674752;
                    C02M.A00(i3);
                    throw th;
                }
            case 136:
                return new Object() { // from class: X.1cg
                };
            case 137:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                final C4L1 c4l1 = (C4L1) C272118f.A01(16482);
                C1Lg c1Lg = C29881Lf.A01;
                C24750yX.A0G(contextA00, 0);
                C29881Lf c29881Lf = C29881Lf.A02;
                if (c29881Lf != null) {
                    C29971Lq c29971Lq = C29951Lo.A02;
                    C24750yX.A0G(c29881Lf, 0);
                    c29951Lo = C29951Lo.A03;
                    if (c29951Lo == null) {
                    }
                    return new InterfaceC80933pM(c4l1, c29951Lo) { // from class: X.1Lt
                        public C4L1 A01;
                        public C29951Lo A03;
                        public Integer A02 = null;
                        public C1PS A00 = null;
                        public final AnonymousClass497 A04 = (AnonymousClass497) C272118f.A01(65648);

                        {
                            this.A03 = c29951Lo;
                            this.A01 = c4l1;
                        }

                        @Override // p000X.InterfaceC80933pM
                        public C1PS BMR() {
                            C1PS c1ps;
                            synchronized (this) {
                                C1PS c1ps2 = new C1PS();
                                C29951Lo c29951Lo2 = this.A03;
                                boolean zBRa = this.A04.BRa();
                                Integer num = c29951Lo2.A00;
                                if (num == C0RG.A00 && zBRa) {
                                    C74933cD c74933cD = C74933cD.A00;
                                    C24750yX.A0G(c74933cD, 0);
                                    Integer num2 = c29951Lo2.A00;
                                    num = C0RG.A0C;
                                    if (num2 != num) {
                                        C29881Lf c29881Lf2 = c29951Lo2.A01;
                                        HZE hze = new HZE(19, c29951Lo2, c74933cD);
                                        C24750yX.A0G(num, 0);
                                        C06F c06fAQD = c29881Lf2.A00.AQD();
                                        c06fAQD.A08("pretos_state", AbstractC29981Lr.A00(num));
                                        c06fAQD.A0D();
                                        hze.invoke();
                                    }
                                }
                                if (num == this.A02) {
                                    c1ps = this.A00;
                                } else {
                                    int iIntValue = num.intValue();
                                    if (iIntValue == 1) {
                                        c1ps2.A00 |= AbstractC98964jp.A00(C0RG.A01);
                                    } else if (iIntValue == 2) {
                                        long jA00 = c1ps2.A00 | AbstractC98964jp.A00(C0RG.A01);
                                        c1ps2.A00 = jA00;
                                        c1ps2.A00 = jA00 | AbstractC98964jp.A00(C0RG.A0C);
                                    }
                                    this.A00 = c1ps2;
                                    C4L1 c4l12 = this.A01;
                                    synchronized (c4l12) {
                                        c4l12.A02.A03();
                                    }
                                    this.A02 = num;
                                    c1ps = this.A00;
                                }
                            }
                            return c1ps;
                        }
                    };
                }
                synchronized (c1Lg) {
                    Context applicationContext = contextA00.getApplicationContext();
                    C24750yX.A0C(applicationContext);
                    c29881Lf = new C29881Lf(applicationContext);
                    C29881Lf.A02 = c29881Lf;
                }
                C29971Lq c29971Lq2 = C29951Lo.A02;
                C24750yX.A0G(c29881Lf, 0);
                c29951Lo = C29951Lo.A03;
                if (c29951Lo == null) {
                    synchronized (c29971Lq2) {
                        c29951Lo = C29951Lo.A03;
                        if (c29951Lo == null) {
                            c29951Lo = new C29951Lo(c29881Lf);
                            C29951Lo.A03 = c29951Lo;
                        }
                    }
                }
                return new InterfaceC80933pM(c4l1, c29951Lo) { // from class: X.1Lt
                    public C4L1 A01;
                    public C29951Lo A03;
                    public Integer A02 = null;
                    public C1PS A00 = null;
                    public final AnonymousClass497 A04 = (AnonymousClass497) C272118f.A01(65648);

                    {
                        this.A03 = c29951Lo;
                        this.A01 = c4l1;
                    }

                    @Override // p000X.InterfaceC80933pM
                    public C1PS BMR() {
                        C1PS c1ps;
                        synchronized (this) {
                            C1PS c1ps2 = new C1PS();
                            C29951Lo c29951Lo2 = this.A03;
                            boolean zBRa = this.A04.BRa();
                            Integer num = c29951Lo2.A00;
                            if (num == C0RG.A00 && zBRa) {
                                C74933cD c74933cD = C74933cD.A00;
                                C24750yX.A0G(c74933cD, 0);
                                Integer num2 = c29951Lo2.A00;
                                num = C0RG.A0C;
                                if (num2 != num) {
                                    C29881Lf c29881Lf2 = c29951Lo2.A01;
                                    HZE hze = new HZE(19, c29951Lo2, c74933cD);
                                    C24750yX.A0G(num, 0);
                                    C06F c06fAQD = c29881Lf2.A00.AQD();
                                    c06fAQD.A08("pretos_state", AbstractC29981Lr.A00(num));
                                    c06fAQD.A0D();
                                    hze.invoke();
                                }
                            }
                            if (num == this.A02) {
                                c1ps = this.A00;
                            } else {
                                int iIntValue = num.intValue();
                                if (iIntValue == 1) {
                                    c1ps2.A00 |= AbstractC98964jp.A00(C0RG.A01);
                                } else if (iIntValue == 2) {
                                    long jA00 = c1ps2.A00 | AbstractC98964jp.A00(C0RG.A01);
                                    c1ps2.A00 = jA00;
                                    c1ps2.A00 = jA00 | AbstractC98964jp.A00(C0RG.A0C);
                                }
                                this.A00 = c1ps2;
                                C4L1 c4l12 = this.A01;
                                synchronized (c4l12) {
                                    c4l12.A02.A03();
                                }
                                this.A02 = num;
                                c1ps = this.A00;
                            }
                        }
                        return c1ps;
                    }
                };
            case 138:
                C1Ed c1EdA06 = C1CO.A06();
                C1BC c1bc = (C1BC) C272118f.A01(16458);
                if (c1EdA06.Ac4(18297677372723626L)) {
                    return C58784Tcc.A00(c1bc.A00(EnumC275419y.A06, "event-throttler"), C18N.A03(c1EdA06, 18579152349300309L), c1EdA06.AxI(18579152349365846L), c1EdA06.Ac4(18297677372527017L));
                }
                return new C1K4();
            case 139:
                C02M.A05("AnalyticsClientModule.provideSessionManager", 1807287130);
                try {
                    C28401Eo c28401Eo = (C28401Eo) C272118f.A01(16482);
                    c28401Eo.A00 = ((C47l) C272118f.A01(16526)).BUz();
                    i4 = 760216663;
                    obj2 = c28401Eo;
                    C02M.A00(i4);
                    return obj2;
                } catch (Throwable th3) {
                    th = th3;
                    i3 = 218269126;
                    C02M.A00(i3);
                    throw th;
                }
            case 140:
                return C272118f.A01(16483);
            case 141:
                final C47l c47l = (C47l) C272118f.A01(16526);
                final C271818c c271818c16 = new C271818c(16485);
                return new C4J7(c47l, c271818c16) { // from class: X.1LB
                    public final C47l A00;
                    public final C0M4 A01;

                    {
                        this.A00 = c47l;
                        this.A01 = c271818c16;
                    }

                    @Override // p000X.C4J7
                    public int A8G() {
                        C1BN.A0D(FbInjector.A00());
                        return C18N.A08(C1CO.A09(this.A01), 36592039033307475L);
                    }

                    @Override // p000X.C4J7
                    public long Ams(String str) {
                        return this.A00.Ams(str);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x005f A[Catch: JSONException -> 0x0067, TryCatch #1 {JSONException -> 0x0067, blocks: (B:21:0x0057, B:23:0x005f), top: B:33:0x0057 }] */
                    @Override // p000X.C4J7
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public long Ara(String str) {
                        String str2;
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        C28511Ez c28511Ez = (C28511Ez) this.A01.get();
                        long j = -1;
                        if (c28511Ez.A05 == null) {
                            try {
                                synchronized (c28511Ez) {
                                    if (c28511Ez.A05 == null) {
                                        JSONObject jSONObject = new JSONObject();
                                        String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514009886802L, "");
                                        if (!strBGE.equals("")) {
                                            jSONObject = C18N.A18(strBGE);
                                        }
                                        c28511Ez.A05 = jSONObject;
                                    }
                                }
                            } catch (JSONException e) {
                                e = e;
                                str2 = "Exception when de-serializing high pri event latency overrides";
                                C18960nH.A0I("MobileConfigAnalyticsConfig", str2, e);
                                return j;
                            }
                            try {
                                if (c28511Ez.A05.has(str)) {
                                    j = (long) c28511Ez.A05.getDouble(str);
                                    return j;
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                str2 = "Exception when getting value for high pri event latency override";
                                C18960nH.A0I("MobileConfigAnalyticsConfig", str2, e);
                                return j;
                            }
                        } else if (c28511Ez.A05.has(str)) {
                        }
                        return j;
                    }

                    @Override // p000X.C4J7
                    public long Avh() {
                        return this.A00.Avi();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x005f A[Catch: JSONException -> 0x0067, TryCatch #1 {JSONException -> 0x0067, blocks: (B:21:0x0057, B:23:0x005f), top: B:33:0x0057 }] */
                    @Override // p000X.C4J7
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public long B2K(String str) {
                        String str2;
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        C28511Ez c28511Ez = (C28511Ez) this.A01.get();
                        long j = -1;
                        if (c28511Ez.A06 == null) {
                            try {
                                synchronized (c28511Ez) {
                                    if (c28511Ez.A06 == null) {
                                        JSONObject jSONObject = new JSONObject();
                                        String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514009952339L, "");
                                        if (!strBGE.equals("")) {
                                            jSONObject = C18N.A18(strBGE);
                                        }
                                        c28511Ez.A06 = jSONObject;
                                    }
                                }
                            } catch (JSONException e) {
                                e = e;
                                str2 = "Exception when de-serializing normal pri event latency overrides";
                                C18960nH.A0I("MobileConfigAnalyticsConfig", str2, e);
                                return j;
                            }
                            try {
                                if (c28511Ez.A06.has(str)) {
                                    j = (long) c28511Ez.A06.getDouble(str);
                                    return j;
                                }
                            } catch (JSONException e2) {
                                e = e2;
                                str2 = "Exception when getting value for normal pri event latency override";
                                C18960nH.A0I("MobileConfigAnalyticsConfig", str2, e);
                                return j;
                            }
                        } else if (c28511Ez.A06.has(str)) {
                        }
                        return j;
                    }

                    @Override // p000X.C4J7
                    public long B8v() {
                        return this.A00.Arb();
                    }

                    @Override // p000X.C4J7
                    public long B9G() {
                        return this.A00.B2L();
                    }

                    @Override // p000X.C4J7
                    public boolean BX9(String str, boolean z27) {
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        C28511Ez c28511Ez = (C28511Ez) this.A01.get();
                        if (c28511Ez.A01 == null) {
                            synchronized (c28511Ez) {
                                if (c28511Ez.A01 == null) {
                                    HashSet hashSet = new HashSet();
                                    HashSet hashSet2 = new HashSet();
                                    String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514009755729L, "");
                                    if (strBGE.equals("")) {
                                        c28511Ez.A01 = hashSet;
                                        c28511Ez.A03 = hashSet2;
                                    } else {
                                        try {
                                            JSONObject jSONObject = new JSONObject(strBGE);
                                            JSONArray jSONArray = jSONObject.getJSONArray("realtime_channel_exempt_list");
                                            JSONArray jSONArray2 = jSONObject.getJSONArray("regular_channel_exempt_list");
                                            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                                                hashSet.add(jSONArray.getString(i6));
                                            }
                                            for (int i7 = 0; i7 < jSONArray2.length(); i7++) {
                                                hashSet2.add(jSONArray2.getString(i7));
                                            }
                                        } catch (JSONException e) {
                                            C18960nH.A0I("MobileConfigAnalyticsConfig", "Exception when de-serializing event latency overrides", e);
                                        }
                                        c28511Ez.A01 = hashSet;
                                        c28511Ez.A03 = hashSet2;
                                    }
                                }
                            }
                        }
                        Set set = z27 ? c28511Ez.A01 : c28511Ez.A03;
                        return set != null && set.contains(str);
                    }

                    @Override // p000X.C4J7
                    public boolean BXA(String str) {
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        C28511Ez c28511Ez = (C28511Ez) this.A01.get();
                        if (c28511Ez.A02 == null) {
                            synchronized (c28511Ez) {
                                if (c28511Ez.A02 == null) {
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873514009690192L, "");
                                    if (strBGE.equals("")) {
                                        c28511Ez.A02 = hashSetA0x;
                                    } else {
                                        try {
                                            JSONArray jSONArray = new JSONArray(strBGE);
                                            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                                                hashSetA0x.add(jSONArray.getString(i6));
                                            }
                                        } catch (JSONException e) {
                                            C18960nH.A0I("MobileConfigAnalyticsConfig", "Exception when de-serializing event batching exceptions", e);
                                        }
                                        c28511Ez.A02 = hashSetA0x;
                                    }
                                }
                            }
                        }
                        return c28511Ez.A02.contains(str);
                    }

                    @Override // p000X.C4J7
                    public boolean BZH() {
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312350759916569L);
                    }

                    @Override // p000X.C4J7
                    public int Bkk() {
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        return (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36593825736689517L);
                    }

                    @Override // p000X.C4J7
                    public Executor Cjb() {
                        return (Executor) C272118f.A01(16422);
                    }

                    @Override // p000X.C4J7
                    public boolean D8C() {
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155359973741594L);
                    }

                    @Override // p000X.C4J7
                    public boolean DJy() {
                        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
                        FbUserSession fbUserSession2 = C19p.A07;
                        C1BN.A06(interfaceC90234Iy2);
                        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340366097716001L);
                    }
                };
            case 142:
                return new C28421Eq();
            case 143:
                final C28441Es c28441Es = (C28441Es) C272118f.A01(98396);
                return new InterfaceC09680Lz(c28441Es) { // from class: X.1K0
                    public final C28441Es A00;

                    {
                        this.A00 = c28441Es;
                    }

                    @Override // p000X.InterfaceC09680Lz
                    public SamplingResult D86(String str) {
                        return this.A00.A01(str);
                    }
                };
            case 144:
                return Boolean.valueOf(((C31331Si) ((C1SJ) C272118f.A01(16618)).A0K.get()).A03);
            case 145:
                return NewAnalyticsSamplingPolicyConfig.class;
            case 146:
                C02M.A05("AnalyticsClientModule.provideStructuredLoggerFactory", -787020675);
                try {
                    C1ND c1nd = new C1ND((C1MQ) C272118f.A01(66308), (C47l) C272118f.A01(16526));
                    C02M.A00(683798542);
                    return c1nd;
                } catch (Throwable th4) {
                    th = th4;
                    i3 = -645160781;
                    C02M.A00(i3);
                    throw th;
                }
            case 147:
                return new CommunicationScheduler((C35291fi) C272118f.A01(65723), (C0Js) C272118f.A01(65754), (C0Js) C272118f.A01(65751));
            case 148:
                return new C28541Fd();
            case 149:
                return new C28591Fj();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new C28641Fp();
            case 151:
                return new C28681Ft();
            case 152:
                return new C1GI();
            case 153:
                return new C28881Gr();
            case 154:
                return new C1Gv();
            case 155:
                return new C1HI();
            case 156:
                return new C1HT();
            case 157:
                return new C1HV();
            case 158:
                return new C4I6() { // from class: X.1HW
                    public final QplEventsProvider A00 = QplEventsProvider.sInstance;

                    @Override // p000X.InterfaceC09520Lc
                    public AnonymousClass055 getListenerMarkers() {
                        return this.A00.getListenerMarkers();
                    }

                    @Override // p000X.InterfaceC09520Lc
                    public String getName() {
                        return "profilo";
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkEvent(InterfaceC09780Mr interfaceC09780Mr) {
                        this.A00.onMarkEvent(interfaceC09780Mr);
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkerAnnotate(InterfaceC09780Mr interfaceC09780Mr) {
                        this.A00.onMarkerAnnotate(interfaceC09780Mr);
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkerDrop(InterfaceC09780Mr interfaceC09780Mr) {
                        this.A00.onMarkerDrop(interfaceC09780Mr);
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkerPoint(InterfaceC09780Mr interfaceC09780Mr, String str, C06S c06s, long j, long j2, boolean z27, int i6) {
                        this.A00.onMarkerPoint(interfaceC09780Mr, str, c06s, j, j2, z27, i6);
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkerRestart(InterfaceC09780Mr interfaceC09780Mr) {
                        this.A00.onMarkerRestart(interfaceC09780Mr);
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
                        this.A00.onMarkerStart(interfaceC09780Mr);
                    }

                    @Override // p000X.InterfaceC09520Lc
                    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
                        this.A00.onMarkerStop(interfaceC09780Mr);
                    }

                    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
                    public void setQuickPerformanceLogger(QuickPerformanceLogger quickPerformanceLogger) {
                        this.A00.mQPL = quickPerformanceLogger;
                    }
                };
        }
    }
}
