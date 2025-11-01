package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.PowerManager;
import android.provider.CalendarContract;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.lifecycle.MutableLiveData;
import com.facebook.account.login.annotations.LoginViaBrowserComponentHelper;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.businessintegrity.cloakingdetection.browserresourceextractor.logging.CloakingDetectionFeaturesLogger;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.perftest.DrawFrameLogger;
import com.facebook.common.util.TriState;
import com.facebook.dialtone.common.DialtoneExtraStatusData;
import com.facebook.dialtone.whitelist.DialtoneWhitelistRegexes;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.fbavatar.sticker.fetch.MsgrAvatarStickerDataSource;
import com.facebook.fbshorts.analytics.interruption.FbShortsInterruptionStateManager;
import com.facebook.fbui.uitracker.logger.UITrackerLoggingInitializer;
import com.facebook.feed.video.inline.sound.api.BackgroundAudioStateManager;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.maps.GenericMapsUriMapHelper;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.messaging.business.plugins.suggestedreply.control.UserSuggestedReplyPrefetchAppJob;
import com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.AcceptFriendRequestIntentHandler;
import com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.DeleteFriendRequestIntentHandler;
import com.facebook.messaging.friending.intent.FriendRequestHomeIntentHandler;
import com.facebook.messaging.friending.intent.FriendingBannerMoreInfoIntentHandler;
import com.facebook.messaging.friending.intent.MoreOptionsInSmallGroupRequestIntentHandler;
import com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler;
import com.facebook.messaging.friending.intent.TurnOnNewFriendChatsRequestHandler;
import com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl;
import com.facebook.messaging.montage.util.customimage.MontageFriendsTabMomentsBackgroundCoordinator;
import com.facebook.messaging.rtc.crossprofile.handler.CrossProfileIncomingCallNotificationIntentHandler;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mqtt.debug.MqttStats;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.pages.app.activity.helper.BizAppHideTitleBarComponentHelper;
import com.facebook.payments.chromecustomtabs.CustomTabMainActivityComponentHelper;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.video.plugins.AutoplayIntentSignalMonitor;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.whitehatoverlay.WhitehatOverlay;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.facebook.zero.settings.MobileCenterURLHandler;
import com.facebook.zero.zerobalance.ZeroBalanceResultForPreFetchRecommendationsController;
import com.facebook.zero.zerobalance.p122ui.ZeroOptInPrefetchManager;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class HT0 {
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.JXO, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.facebook.zero.settings.MobileCenterURLHandler, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.KFE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [X.KFC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.J2J, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13, types: [X.KFF, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14, types: [X.J78, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15, types: [X.JUP, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [X.J6C, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17, types: [X.9el, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18, types: [X.Hyb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19, types: [X.J8q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.J7R, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20, types: [X.J8T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v21, types: [X.JUX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v22, types: [X.Icc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23, types: [X.Ica, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24, types: [X.IcZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25, types: [X.IcY, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v252 */
    /* JADX WARN: Type inference failed for: r2v253 */
    /* JADX WARN: Type inference failed for: r2v254 */
    /* JADX WARN: Type inference failed for: r2v255 */
    /* JADX WARN: Type inference failed for: r2v26, types: [X.IcX, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27, types: [X.IcW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v28, types: [X.IcV, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v29, types: [X.IcS, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.JuN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v30, types: [X.IcR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v31, types: [X.IcQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v32, types: [X.IcP, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33, types: [X.IcO, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v34, types: [X.Icb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v35, types: [X.IcU, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v36, types: [X.IcT, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v37, types: [X.IcN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v38, types: [X.JYE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.Jlt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v42, types: [X.JmU, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v43, types: [X.J4u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v44, types: [X.Ja8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v46, types: [X.Id8, X.Mtr] */
    /* JADX WARN: Type inference failed for: r2v47, types: [X.KF4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v48, types: [X.Icu, X.N3y] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.JXH, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v50, types: [X.Ict, X.N3y] */
    /* JADX WARN: Type inference failed for: r2v51, types: [X.Icv, X.N3y] */
    /* JADX WARN: Type inference failed for: r2v52, types: [X.J3X, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v53, types: [X.J4X, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v54, types: [X.J4Y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v55, types: [X.KER, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v56, types: [X.JX0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v57, types: [X.J5j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v58, types: [X.J44, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v59, types: [X.J1d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.JUE, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v60, types: [X.Jkk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v63, types: [X.JlT, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v64, types: [X.JWx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v65, types: [X.J4W, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v66, types: [X.J2U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v67, types: [X.KFL, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v68, types: [X.Hvn, X.Jn6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.J7H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v70, types: [X.Jra, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.J4T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [X.KFD, java.lang.Object] */
    public static Object A00(int i, int i2, C45U c45u, Object obj) throws Resources.NotFoundException {
        Object jxo;
        try {
            switch (i) {
                case 486:
                    return new C70393Ku();
                case 487:
                    return new C5F2();
                case 488:
                    return new JWM();
                case 489:
                    return new JG1();
                case 490:
                    return new C40943JYy();
                case 491:
                    return new C41712JmH();
                case 492:
                    return new C41697Jlz();
                case 493:
                    jxo = new JXO();
                    C271918d c271918dA0F = ECG.A0F(66026);
                    jxo.A05 = c271918dA0F;
                    jxo.A01 = C271818c.A00(16436);
                    jxo.A00 = (AbstractC90794Lp) C272118f.A01(98397);
                    jxo.A08 = ECF.A0W(null, 16826);
                    jxo.A03 = AbstractC93744aC.A0F();
                    jxo.A09 = C271818c.A00(49240);
                    jxo.A07 = C271818c.A00(16674);
                    jxo.A04 = C271818c.A00(49161);
                    jxo.A02 = AbstractC93744aC.A0G();
                    jxo.A06 = ECF.A0W(null, 163977);
                    jxo.A0B = (C84883x4) C272118f.A01(81950);
                    jxo.A0A = c45u.BBz();
                    jxo.A0C = (J7H) C28231Dh.A01((Context) c271918dA0F.get(), 115202);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 494:
                    return new JXG();
                case 495:
                    jxo = new MobileCenterURLHandler();
                    jxo.A00 = FbInjector.A00();
                    jxo.A01 = AbstractC36436HSr.A0d();
                    jxo.A02 = AbstractC93744aC.A0G();
                    jxo.A04 = C271818c.A00(49240);
                    jxo.A03 = ECG.A0F(16826);
                    jxo.A05 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 496:
                    return new GenericMapsUriMapHelper();
                case 497:
                    jxo = new J7R();
                    jxo.A01 = ECF.A0W(null, 16826);
                    jxo.A00 = ECF.A0W(null, 49262);
                    jxo.A02 = c45u.BBz();
                    jxo.A03 = AnonymousClass001.A0x();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 498:
                    return new JSF();
                case 499:
                    Context context = (Context) obj;
                    jxo = new C42039JuN();
                    jxo.A0L = AbstractC36436HSr.A0Z();
                    jxo.A0C = AbstractC93744aC.A0F();
                    jxo.A0H = C271818c.A00(65723);
                    jxo.A06 = C271918d.A00(49251);
                    jxo.A08 = AbstractC36436HSr.A0d();
                    jxo.A0D = C271818c.A00(16702);
                    jxo.A0R = AbstractC36437HSs.A0g();
                    jxo.A0K = C271918d.A00(65780);
                    jxo.A0J = AbstractC36436HSr.A0b();
                    jxo.A0I = C271818c.A00(101306);
                    jxo.A0V = false;
                    jxo.A0B = AbstractC93744aC.A0G();
                    jxo.A0U = AnonymousClass001.A0x();
                    jxo.A0N = C271818c.A00(115155);
                    jxo.A0E = AbstractC36436HSr.A0Y();
                    jxo.A0P = C271818c.A00(16676);
                    jxo.A0G = C271918d.A00(163960);
                    jxo.A0M = C271818c.A00(49240);
                    jxo.A0Q = C271818c.A00(16582);
                    jxo.A00 = context;
                    jxo.A0A = ECF.A0U(context, 115109);
                    jxo.A0O = AbstractC22352AkD.A0J(context, 16826);
                    C49Y c49y = (C49Y) C28231Dh.A01(context, 65619);
                    jxo.A03 = c49y;
                    jxo.A0F = C271918d.A00(115192);
                    FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
                    jxo.A05 = new JPW(fbUserSessionA0N, jxo);
                    jxo.A02 = AbstractC93734aB.A0N(new C1Dq((C4DX) c49y), new C42664KGi(fbUserSessionA0N, jxo, 1), C18M.A00(82));
                    jxo.A0S = C5HO.A00(C50h.A03, (U8Y) jxo.A0G.get(), ((ZeroSDKServiceProvider) jxo.A0Q.get()).A07, new C59339Tmb(fbUserSessionA0N, jxo, 0));
                    jxo.A07 = ECF.A0U(context, 115188);
                    jxo.A09 = ECF.A0U(context, 115189);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 500:
                    jxo = new C41692Jlt();
                    jxo.A02 = AbstractC93744aC.A0F();
                    jxo.A05 = AbstractC36437HSs.A0g();
                    jxo.A03 = AbstractC36436HSr.A0Z();
                    jxo.A04 = AbstractC36436HSr.A0b();
                    jxo.A01 = C271818c.A00(98701);
                    jxo.mLogger = AbstractC36436HSr.A0Y();
                    jxo.A00 = (Context) obj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 501:
                    jxo = new JXH();
                    jxo.A05 = AbstractC36436HSr.A0Z();
                    jxo.A02 = AbstractC93744aC.A0F();
                    jxo.A04 = C271818c.A00(65752);
                    jxo.A03 = C271818c.A00(16702);
                    jxo.A07 = C271918d.A00(69206);
                    jxo.A01 = C271818c.A00(115173);
                    jxo.A06 = AbstractC36437HSs.A0g();
                    jxo.A00 = (Context) obj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 502:
                    return new C41752Jmx();
                case 503:
                    AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(98397);
                    boolean zA0S = abstractC90794Lp.A0S();
                    C0M4 c0m4 = ((C41801sJ) abstractC90794Lp).A0B;
                    boolean zA06 = AbstractC93734aB.A0t(c0m4).A06("video_screencap");
                    boolean zA062 = AbstractC93734aB.A0t(c0m4).A06("dialtone_photo_interstitial");
                    boolean zA063 = AbstractC93734aB.A0t(c0m4).A06("dialtone_video_interstitial");
                    boolean zA064 = AbstractC93734aB.A0t(c0m4).A06("dialtone_toggle_interstitial");
                    DialtoneExtraStatusData dialtoneExtraStatusData = new DialtoneExtraStatusData();
                    dialtoneExtraStatusData.A03 = zA0S;
                    dialtoneExtraStatusData.A04 = zA06;
                    dialtoneExtraStatusData.A00 = zA062;
                    dialtoneExtraStatusData.A02 = zA063;
                    dialtoneExtraStatusData.A01 = zA064;
                    return dialtoneExtraStatusData;
                case 504:
                    return new C40925JYe();
                case 505:
                    return new C42345K3y();
                case 506:
                    return new C41894JrF();
                case 507:
                    return new C41671JlV();
                case 508:
                    return new KH0();
                case 509:
                    return new C42681KGz();
                case 510:
                    return new C40733JQc();
                case 511:
                    FbUserSession fbUserSession = (FbUserSession) obj;
                    jxo = new JUE();
                    jxo.A05 = (C178148Ze) C272118f.A01(115201);
                    jxo.A02 = C271818c.A00(101175);
                    jxo.A04 = C271918d.A00(49277);
                    jxo.A00 = FbInjector.A00();
                    jxo.A03 = C271818c.A00(99259);
                    jxo.A07 = AnonymousClass001.A0w();
                    jxo.A06 = (C48332Ba) C1C7.A04(fbUserSession, 65744);
                    jxo.A01 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 512:
                    return new JOB();
                case 513:
                    return new C178148Ze();
                case 514:
                    Context context2 = (Context) obj;
                    jxo = new J7H();
                    jxo.A00 = AbstractC93744aC.A0G();
                    jxo.A01 = ECF.A0U(context2, 114764);
                    jxo.A02 = AbstractC22352AkD.A0J(context2, 115203);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 515:
                    jxo = new J4T();
                    jxo.A00 = ECG.A0F(65552);
                    jxo.A01 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 516:
                    return new C209899yk();
                case 517:
                    return new JET();
                case 518:
                    return new JYK();
                case 519:
                    jxo = new KFD();
                    jxo.A00 = ECG.A0F(66026);
                    jxo.A01 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 520:
                    jxo = new KFE();
                    jxo.A03 = ECF.A0W(null, 132039);
                    jxo.A01 = ECF.A0W(null, 115209);
                    jxo.A02 = ECF.A0W(null, 115216);
                    jxo.A00 = ECF.A0W(null, 115207);
                    jxo.A04 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 521:
                    jxo = new KFC();
                    jxo.A00 = ECH.A03();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 522:
                    return new C38956Id0();
                case 523:
                    return new C38958Id2();
                case 524:
                    return new C38954Icy();
                case 525:
                    jxo = new J2J();
                    jxo.A00 = ECH.A03();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 526:
                    return new C42148JyT();
                case 527:
                    return TRk.A00();
                case 528:
                    jxo = new KFF();
                    jxo.A00 = ECH.A03();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 529:
                    jxo = new J78();
                    jxo.A00 = ECH.A03();
                    jxo.A01 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 530:
                    return new C38953Icx();
                case 531:
                    return new C46347Lxd();
                case 532:
                    Context contextA0C = AbstractC165647oU.A0C(obj);
                    jxo = new JUP();
                    jxo.A01 = contextA0C;
                    jxo.A03 = (C41880Jr0) AbstractC272018e.A07(contextA0C, 114841);
                    jxo.A04 = (NPR) C272118f.A01(132785);
                    jxo.A06 = (User) AbstractC272018e.A05(66265);
                    jxo.A07 = new RunnableC42953KSf(jxo);
                    jxo.A05 = new JOR(jxo);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 533:
                    jxo = new J6C();
                    jxo.A04 = ECF.A0W(null, 99189);
                    jxo.A03 = C271818c.A00(65892);
                    jxo.A05 = c45u.BBz();
                    jxo.A02 = ECF.A0U(ECF.A0A(null), 99535);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 534:
                    return new C38959Id3();
                case 535:
                    return new C40671JNo();
                case 536:
                    return new C179048bI();
                case 537:
                    return new C179038bH((FbUserSession) obj);
                case 538:
                    return new C184108lM();
                case 539:
                    Context contextA0C2 = AbstractC165647oU.A0C(obj);
                    jxo = new C200509el();
                    jxo.A00 = ECF.A0X();
                    jxo.A01 = C27791Ba.A00(contextA0C2, 115223);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 540:
                    return new C37840Hya();
                case 541:
                    AbstractC272018e.A09(null, 66026);
                    C271918d c271918dA0W = ECF.A0W(null, 67100);
                    C271918d c271918dA0W2 = ECF.A0W(null, 16675);
                    Set setA0C = AbstractC272018e.A0C(null, 380);
                    C40691qE c40691qEA0o = AbstractC36438HSt.A0o();
                    C0NH c0nhA0O = C18P.A0O();
                    jxo = new C37841Hyb();
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    jxo.A00 = c271918dA0W;
                    jxo.A06 = c271918dA0W2;
                    jxo.A05 = setA0C;
                    jxo.A04 = c40691qEA0o;
                    C83953vD c83953vD = new C83953vD(c0nhA0O, "ZeroAwareExternalIntentHandler");
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                    jxo.A03 = new C070809h(C070309c.A00(mobileConfigUnsafeContext.AxI(36592653211010089L)), c83953vD);
                    jxo.A02 = new C0FK(C070309c.A00(mobileConfigUnsafeContext.AxI(36592653210944552L)), c83953vD);
                    jxo.A01 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 542:
                    return new KIS();
                case 543:
                    return new L6W() { // from class: X.3Uf
                        public final C0M4 A02 = C271918d.A00(115174);
                        public final C0M4 A01 = C271818c.A00(16702);
                        public final ImmutableList A03 = ImmutableList.m412of((Object) new ZeroUrlRewriteRule("^(https?)://api\\.([0-9a-zA-Z\\.-]*)?facebook\\.com\\/method\\/mobile\\.zeroBalanceDetection", ""), (Object) new ZeroUrlRewriteRule("^(https?)://([0-9a-zA-Z\\.-]*)?facebook\\.com\\/zero\\/balance\\/pixel/", ""));
                        public Map A00 = AnonymousClass001.A0w();

                        private JSE A00(String str) {
                            String strA00;
                            JSE jse;
                            if (C18P.A1Q(16675) || AnonymousClass001.A1U(C1C7.A04(C1BN.A06(C18Q.A09()), 98318)) || C18P.A1Q(98824)) {
                                FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
                                C0M4 c0m42 = this.A01;
                                ImmutableList immutableListA0E = ((C41771sF) c0m42.get()).A0E(fbUserSessionA06);
                                C4GG it = this.A03.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (C18O.A1V(str, ((ZeroUrlRewriteRule) it.next()).A01)) {
                                            break;
                                        }
                                    } else if (immutableListA0E != null) {
                                        C4GG it2 = immutableListA0E.iterator();
                                        while (it2.hasNext()) {
                                            ZeroUrlRewriteRule zeroUrlRewriteRule = (ZeroUrlRewriteRule) it2.next();
                                            if (C18O.A1V(str, zeroUrlRewriteRule.A01)) {
                                                strA00 = zeroUrlRewriteRule.A00(str);
                                                C70393Ku c70393Ku = (C70393Ku) this.A02.get();
                                                C41771sF c41771sF = (C41771sF) c0m42.get();
                                                C1O2 c1o2A00 = AbstractC41861sQ.A00();
                                                C0M4 c0m43 = c41771sF.A0C;
                                                String strA0I = C18N.A0b(c0m43).A0I(c1o2A00, XplatRemoteAsset.UNKNOWN);
                                                String strA0H = C18N.A0b(c0m43).A0H(c1o2A00, XplatRemoteAsset.UNKNOWN);
                                                String strA0J = C18N.A0b(c0m43).A0J(c1o2A00, "unavailable");
                                                String strA03 = C19F.A03(C18N.A0S(C36881iW.A01(c1o2A00), "campaign"), C18N.A0Q(C18N.A0b(c0m43).A01));
                                                HashMap mapA0w = AnonymousClass001.A0w();
                                                String strA002 = AbstractC50862Ofx.A00(15);
                                                mapA0w.put(strA002, strA03);
                                                String strA003 = AbstractC56223RyW.A00(237);
                                                mapA0w.put(strA003, strA0I);
                                                mapA0w.put("registration_status", strA0H);
                                                mapA0w.put("unregistered_reason", strA0J);
                                                mapA0w.put("zero_unknown_state", Boolean.valueOf(((C59282m8) c41771sF.A09.get()).A03()));
                                                boolean zA0V = C24750yX.A0V(str, strA00);
                                                if (str.compareTo(strA00) != 0 && !C18O.A1V(str, C70393Ku.A01)) {
                                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c70393Ku.A00), "zero_url_rewrite");
                                                    if (c62112rgA0A.isSampled()) {
                                                        c62112rgA0A.A7f(AnonymousClass000.A00(142), str);
                                                        c62112rgA0A.A7f("rewritten_uri", strA00);
                                                        c62112rgA0A.A7f("registration_status", mapA0w.containsKey("registration_status") ? C18O.A0m("registration_status", mapA0w) : null);
                                                        c62112rgA0A.A7f("unregistered_reason", mapA0w.containsKey("unregistered_reason") ? C18O.A0m("unregistered_reason", mapA0w) : null);
                                                        c62112rgA0A.A7f(strA002, mapA0w.containsKey(strA002) ? C18O.A0m(strA002, mapA0w) : null);
                                                        c62112rgA0A.A7f("request_name", "");
                                                        c62112rgA0A.A7f(strA003, mapA0w.containsKey(strA003) ? C18O.A0m(strA003, mapA0w) : null);
                                                        c62112rgA0A.A7f("zero_unknown_state", mapA0w.containsKey("zero_unknown_state") ? C18O.A0m("zero_unknown_state", mapA0w) : null);
                                                        c62112rgA0A.Beo();
                                                    }
                                                }
                                                jse = new JSE();
                                                jse.A02 = zA0V;
                                                jse.A00 = str;
                                            }
                                        }
                                    }
                                }
                                jse = new JSE();
                                jse.A02 = false;
                                jse.A00 = str;
                                strA00 = "";
                            } else {
                                jse = new JSE();
                                jse.A02 = false;
                                jse.A00 = str;
                                strA00 = "";
                            }
                            jse.A01 = strA00;
                            return jse;
                        }

                        @Override // p000X.L6W
                        public boolean ADb(Uri uri, FbUserSession fbUserSession2) {
                            String string = uri.toString();
                            C4GG it = ((C41771sF) this.A01.get()).A0E(fbUserSession2).iterator();
                            while (it.hasNext()) {
                                if (C18O.A1V(string, ((ZeroUrlRewriteRule) it.next()).A01)) {
                                    return true;
                                }
                            }
                            return false;
                        }

                        @Override // p000X.InterfaceC89504Fm
                        public boolean CQz(FbUserSession fbUserSession2, ImmutableList immutableList) {
                            return false;
                        }

                        @Override // p000X.L6W
                        public JSE Csr(Uri uri) {
                            return A00(uri.toString());
                        }

                        @Override // p000X.L6W
                        public JSE Css(String str) {
                            return A00(str);
                        }
                    };
                case 544:
                    return new L7A() { // from class: X.30n
                        public final C0M4 A00;

                        {
                            C271818c.A00(16702);
                            C49527Nq1 c49527Nq1 = C49527Nq1.A00;
                            this.A00 = C271818c.A00(16494);
                        }

                        @Override // p000X.L7A
                        public /* bridge */ /* synthetic */ void A01(Context context3, Intent intent, Object obj2) {
                            C41771sF c41771sF = (C41771sF) obj2;
                            if (intent != null) {
                                String stringExtra = intent.getStringExtra(AbstractC36434HSp.A00(381));
                                int i3 = stringExtra != null ? Integer.parseInt(stringExtra) : 0;
                                String action = intent.getAction();
                                if (!"com.facebook.zero.ZERO_RATING_CLEAR_SETTINGS".equals(action)) {
                                    if ("com.facebook.zero.ACTION_ZERO_REFRESH_TOKEN".equals(action)) {
                                        String stringExtra2 = intent.getStringExtra(AbstractC36434HSp.A00(10));
                                        if (stringExtra2 == null) {
                                            C18N.A0V(this.A00).markerPoint(238950528, i3, "REQUEST_REASON_IS_NULL");
                                            stringExtra2 = "unknown_reason";
                                        }
                                        C0M4 c0m42 = this.A00;
                                        C18N.A0V(c0m42).markerPoint(238950528, i3, "SEND_REFRESH_TOKEN_REQUEST");
                                        C18N.A0V(c0m42).markerEnd(238950528, i3, (short) 2);
                                        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A08(context3, null, 65552));
                                        if (stringExtra == null) {
                                            stringExtra = "";
                                        }
                                        C41771sF.A07(fbUserSessionA08, AbstractC41861sQ.A00(), c41771sF, stringExtra2, stringExtra, false);
                                        return;
                                    }
                                    return;
                                }
                                ((C41791sH) c41771sF.A0B.get()).A01();
                                FbUserSession fbUserSessionA01 = C1BN.A01();
                                C48c c48cA0V = C18P.A0V(C18N.A0b(c41771sF.A0C).A01);
                                for (C1O2 c1o2 : C1O2.values()) {
                                    c48cA0V.Cph(C36881iW.A01(c1o2));
                                }
                                c48cA0V.commitImmediately();
                                if (AbstractC272018e.A05(16675) != AbstractC272018e.A05(16675)) {
                                    C41771sF.A0A(c41771sF, null, null);
                                }
                                c41771sF.A0K(fbUserSessionA01, "debug");
                                C18N.A0V(this.A00).markerPoint(238950528, i3, "ZERO_RATING_CLEAR_SETTINGS_ACTION");
                            }
                        }
                    };
                case 545:
                    return new C40701JOt();
                case 546:
                    return new C31T();
                case 547:
                    return new C37838HyY();
                case 548:
                    return new C37839HyZ();
                case 549:
                    return new LoginViaBrowserComponentHelper();
                case 550:
                    return new C41758Jn3();
                case 551:
                    return new C40920JXz();
                case 552:
                    return new C40806JTh();
                case 553:
                    FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                    jxo = new C40295J8q();
                    jxo.A01 = fbUserSessionA0A;
                    jxo.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 131790);
                    jxo.A06 = C273518x.A00(67682);
                    jxo.A05 = C273318u.A00(148198);
                    jxo.A07 = C273318u.A00(101283);
                    jxo.A00 = new MutableLiveData(TriState.UNSET);
                    jxo.A08 = C18N.A0L();
                    MZZ mzz = ((C46894MVb) C273418w.A0D(jxo.A04)).A01;
                    jxo.A02 = mzz;
                    EnumC40006IyV enumC40006IyV = mzz.A04;
                    if (enumC40006IyV == null) {
                        enumC40006IyV = EnumC40006IyV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    }
                    jxo.A00(enumC40006IyV);
                    jxo.A02.A01.add(new C42300K2f(jxo, 0));
                    jxo.A03 = new K43(jxo);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 554:
                    jxo = new J8T();
                    jxo.A01 = AbstractC36439HSu.A0Q();
                    jxo.A00 = ECH.A03();
                    jxo.A02 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 555:
                    jxo = new JUX();
                    jxo.A01 = C271818c.A00(101259);
                    jxo.A02 = c45u.BBz();
                    jxo.A00 = ECG.A0F(49152);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 556:
                    return new C36453HTn((FbUserSession) obj);
                case 557:
                    return AbstractC671232e.A00(obj);
                case 558:
                    return new JUN();
                case 559:
                    return new JRX();
                case 560:
                    return new JWU();
                case 561:
                    return new C36941id();
                case 562:
                    JO6 jo6 = new JO6();
                    jo6.A00 = Collections.synchronizedMap(AnonymousClass001.A0w());
                    return jo6;
                case 563:
                    return new JQM();
                case 564:
                    Context contextA0C3 = AbstractC165647oU.A0C(obj);
                    jxo = new C38932Icc();
                    jxo.A00 = contextA0C3;
                    jxo.A01 = AbstractC22355AkG.A0H(747);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 565:
                    jxo = new C38930Ica();
                    jxo.A00 = AbstractC22355AkG.A0H(763);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 566:
                    jxo = new C38929IcZ();
                    jxo.A00 = C273318u.A00(762);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 567:
                    jxo = new C38928IcY();
                    jxo.A00 = AbstractC22355AkG.A0H(761);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 568:
                    jxo = new C38927IcX();
                    jxo.A00 = AbstractC22355AkG.A0H(760);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 569:
                    jxo = new C38926IcW();
                    jxo.A00 = AbstractC22355AkG.A0H(759);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 570:
                    jxo = new C38925IcV();
                    jxo.A00 = AbstractC22355AkG.A0H(758);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 571:
                    jxo = new C38922IcS();
                    jxo.A00 = AbstractC22355AkG.A0H(754);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 572:
                    jxo = new C38921IcR();
                    jxo.A00 = C273318u.A00(746);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 573:
                    jxo = new C38920IcQ();
                    jxo.A00 = AbstractC22355AkG.A0H(743);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 574:
                    jxo = new C38919IcP();
                    jxo.A00 = AbstractC22355AkG.A0H(742);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 575:
                    jxo = new C38918IcO();
                    jxo.A00 = C273318u.A00(741);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 576:
                    jxo = new C38931Icb();
                    jxo.A01 = AbstractC36435HSq.A0s(422);
                    jxo.A00 = (Context) obj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 577:
                    jxo = new C38924IcU();
                    jxo.A00 = AbstractC36435HSq.A0s(756);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 578:
                    jxo = new C38923IcT();
                    jxo.A00 = AbstractC36435HSq.A0s(755);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 579:
                    return new C38942Icm();
                case 580:
                    return new C38941Icl();
                case 581:
                    jxo = new C38917IcN();
                    jxo.A00 = AbstractC36435HSq.A0s(740);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 582:
                    J2F j2f = new J2F();
                    j2f.A00 = AbstractC36435HSq.A0s(764);
                    return j2f;
                case 583:
                    return new C38938Ici();
                case 584:
                    return new C40443JEm();
                case 585:
                    return new C38937Ich();
                case 586:
                    return new C38936Icg();
                case 587:
                    Context contextA0C4 = AbstractC165647oU.A0C(obj);
                    jxo = new JYE();
                    jxo.A01 = C27791Ba.A00(contextA0C4, 132790);
                    jxo.A02 = C273518x.A00(132789);
                    jxo.A00 = FbInjector.A00();
                    jxo.A03 = AbstractC36436HSr.A0f(contextA0C4);
                    LT8 lt8A00 = ((C48285Myc) C273418w.A0D(jxo.A01)).A00();
                    Context contextA00 = ((C48412N3v) C273418w.A0D(jxo.A02)).A00();
                    if (lt8A00 != null) {
                        contextA00 = lt8A00.getContext();
                    }
                    if (contextA00 != null) {
                        jxo.A04 = new C40813JTo(contextA00);
                    } else {
                        Context context3 = jxo.A00;
                        C24750yX.A0B(context3);
                        jxo.A04 = new C40813JTo(context3);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 588:
                    return new C38943Icn();
                case 589:
                    return new C38940Ick();
                case 590:
                    return new C38939Icj();
                case 591:
                    Context contextA0C5 = AbstractC165647oU.A0C(obj);
                    C38934Ice c38934Ice = new C38934Ice();
                    c38934Ice.A00 = contextA0C5;
                    c38934Ice.A01 = C273318u.A00(752);
                    jxo = c38934Ice;
                    AbstractC272018e.A05(115348);
                    C3KM.A00();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 592:
                    Context contextA0C6 = AbstractC165647oU.A0C(obj);
                    C38933Icd c38933Icd = new C38933Icd();
                    c38933Icd.A00 = contextA0C6;
                    c38933Icd.A01 = C273318u.A00(750);
                    jxo = c38933Icd;
                    AbstractC272018e.A05(115348);
                    C3KM.A00();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 593:
                    return new C38908IcE();
                case 594:
                    return new C40905JXi();
                case 595:
                    return new C40444JEn();
                case 596:
                    return new C42344K3x();
                case 597:
                    return new JO4();
                case 598:
                    return C41158Jd8.A00;
                case 599:
                    return new C4QR();
                case 600:
                    return new C42010Jtj();
                case 601:
                    return new C41855Jqa();
                case 602:
                    Context contextA0C7 = AbstractC165647oU.A0C(obj);
                    jxo = new C41724JmU();
                    jxo.A01 = contextA0C7;
                    jxo.A05 = C27791Ba.A00(contextA0C7, 115097);
                    jxo.A0C = C273318u.A00(49277);
                    jxo.A0D = AbstractC165607oQ.A0K();
                    Context contextA002 = FbInjector.A00();
                    jxo.A00 = contextA002;
                    C24750yX.A0C(contextA002);
                    jxo.A07 = C27791Ba.A00(contextA002, 114764);
                    C273418w c273418wA00 = C27791Ba.A00(contextA0C7, 132801);
                    jxo.A08 = c273418wA00;
                    jxo.A06 = AbstractC165607oQ.A0O();
                    jxo.A09 = C273518x.A00(81950);
                    NH0 nh0 = ((C47838Mp9) C273418w.A0D(c273418wA00)).A00;
                    C24750yX.A0C(nh0);
                    jxo.A0F = nh0;
                    jxo.A0B = C273518x.A00(132785);
                    jxo.A0A = C273318u.A00(115307);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 603:
                    jxo = new C40206J4u();
                    jxo.A00 = (K4Q) AbstractC272018e.A06(114919);
                    jxo.A03 = AnonymousClass001.A0w();
                    jxo.A02 = c45u.BBz();
                    jxo.A01 = ECF.A0U(ECH.A03(), 114764);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 604:
                    jxo = new C40978Ja8();
                    jxo.A03 = AbstractC93744aC.A0G();
                    jxo.A06 = ECF.A0W(null, 49277);
                    jxo.A05 = ECF.A0W(null, 115291);
                    jxo.A04 = ECF.A0W(null, 114919);
                    jxo.A01 = -1;
                    jxo.A00 = -1;
                    jxo.A07 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 605:
                    return new C41927Jrs();
                case 606:
                    return new C40879JWh();
                case 607:
                    return C28231Dh.A01((Context) obj, 115303);
                case 608:
                    MGg mGg = MGg.A02;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    AbstractC36436HSr.A1N(null, builderA0x, 115222);
                    AbstractC36436HSr.A1N(null, builderA0x, 132095);
                    AbstractC36436HSr.A1N(null, builderA0x, 132037);
                    AbstractC36436HSr.A1N(null, builderA0x, 115210);
                    return new C38961Id5(ECF.A0W(null, 114938), ECF.A0W(null, 115318), mGg, builderA0x.build());
                case 609:
                    MGg mGg2 = MGg.A06;
                    ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                    AbstractC36436HSr.A1N(null, builderA0x2, 115218);
                    AbstractC36436HSr.A1N(null, builderA0x2, 115219);
                    AbstractC36436HSr.A1N(null, builderA0x2, 115222);
                    AbstractC36436HSr.A1N(null, builderA0x2, 114861);
                    AbstractC36436HSr.A1N(null, builderA0x2, 163914);
                    AbstractC36436HSr.A1N(null, builderA0x2, 114954);
                    AbstractC36436HSr.A1N(null, builderA0x2, 132094);
                    AbstractC36436HSr.A1N(null, builderA0x2, 132037);
                    AbstractC36436HSr.A1N(null, builderA0x2, 115211);
                    return new C38962Id6(ECF.A0W(null, 114937), ECF.A0W(null, 132099), mGg2, builderA0x2.build());
                case 610:
                    return new C38963Id7(ECF.A0W(null, 114938), ECF.A0W(null, 132109), MGg.A09, ImmutableList.m413of(AbstractC272018e.A09(null, 114884), AbstractC272018e.A09(null, 132094), AbstractC272018e.A09(null, 132037)));
                case 611:
                    C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                    MGg mGg3 = MGg.A04;
                    ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                    InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                    AbstractC36436HSr.A1N(interfaceC76673fl, builderA0x3, 115306);
                    AbstractC36436HSr.A1N(interfaceC76673fl, builderA0x3, 115212);
                    AbstractC36436HSr.A1N(interfaceC76673fl, builderA0x3, 115312);
                    AbstractC36436HSr.A1N(interfaceC76673fl, builderA0x3, 115313);
                    AbstractC36436HSr.A1N(interfaceC76673fl, builderA0x3, 115314);
                    jxo = new C38964Id8(C273318u.A03(interfaceC76673fl, 115301), C273318u.A03(interfaceC76673fl, 115300), mGg3, builderA0x3.build());
                    jxo.A00 = c1AeA0D;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 612:
                    C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                    jxo = new KF4();
                    jxo.A00 = c1AeA0D2;
                    InterfaceC76673fl interfaceC76673fl2 = c1AeA0D2.A00.A00;
                    jxo.A02 = C273318u.A03(interfaceC76673fl2, 99069);
                    C273318u.A03(interfaceC76673fl2, 765);
                    jxo.A01 = AbstractC165607oQ.A0O();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 613:
                    return new KF6();
                case 614:
                    return NOF.A00();
                case 615:
                    return N0I.A00(obj);
                case 616:
                    return NxQ.A00();
                case 617:
                    return new NxP();
                case 618:
                    jxo = new C38950Icu();
                    jxo.A01 = ECG.A0F(115315);
                    jxo.A02 = ECK.A0N();
                    jxo.A03 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 619:
                    return new C40864JVq();
                case 620:
                    return C48621NCt.A00();
                case 621:
                    C40826JUd c40826JUd = new C40826JUd();
                    c40826JUd.A0B = Arrays.asList("frx_flow_show_loading_indicator", "frx_flow_hide_loading_indicator", "frx_flow_close", "frx_flow_feedback_submitted", "frx_flow_done", "frx_send_message_action", "frx_flow_show_error_state", "frx_dismiss_uf");
                    c40826JUd.A0C = new C43226KbD(c40826JUd, 23);
                    c40826JUd.A04 = ECF.A0W(null, 115378);
                    c40826JUd.A05 = ECF.A0W(null, 115334);
                    c40826JUd.A06 = C271818c.A00(115140);
                    c40826JUd.A07 = ECF.A0W(null, 115141);
                    new C271918d((InterfaceC76673fl) null, 164033);
                    c40826JUd.A02 = new C42354K4i(c40826JUd, 2);
                    c40826JUd.A08 = c45u.BBz();
                    AbstractC272018e.A0F((C4MP) AbstractC272018e.A09(null, 722));
                    DialogInterfaceOnDismissListenerC42100JvT dialogInterfaceOnDismissListenerC42100JvT = new DialogInterfaceOnDismissListenerC42100JvT();
                    dialogInterfaceOnDismissListenerC42100JvT.A02 = c40826JUd;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c40826JUd.A0A = dialogInterfaceOnDismissListenerC42100JvT;
                    jxo = c40826JUd;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 622:
                    return new C41708JmD();
                case 623:
                    return new C47362Mgr();
                case 624:
                    jxo = new C38949Ict();
                    jxo.A00 = ECG.A0F(66203);
                    jxo.A01 = AbstractC36439HSu.A0Q();
                    jxo.A02 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 625:
                    C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                    jxo = new C38951Icv();
                    jxo.A00 = c1AeA0D3;
                    InterfaceC76673fl interfaceC76673fl3 = c1AeA0D3.A00.A00;
                    jxo.A02 = C273318u.A03(interfaceC76673fl3, 82393);
                    jxo.A01 = C273318u.A03(interfaceC76673fl3, 66203);
                    jxo.A03 = C273518x.A00(3);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 626:
                    return new C38957Id1();
                case 627:
                    C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                    jxo = new J3X();
                    jxo.A00 = c1AeA0D4;
                    jxo.A01 = AbstractC165647oU.A0L(c1AeA0D4, 66026);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 628:
                    C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                    jxo = new J4X();
                    jxo.A02 = c1AeA0D5;
                    jxo.A00 = ECJ.A04(c1AeA0D5);
                    jxo.A01 = AbstractC165607oQ.A0J();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 629:
                    C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                    jxo = new J4Y();
                    jxo.A02 = c1AeA0D6;
                    jxo.A00 = ECJ.A04(c1AeA0D6);
                    jxo.A01 = AbstractC165607oQ.A0J();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 630:
                    return new KF5();
                case 631:
                    jxo = new KER();
                    jxo.A01 = AbstractC93744aC.A0G();
                    jxo.A03 = C271818c.A00(115320);
                    jxo.A05 = C271918d.A00(66216);
                    jxo.A02 = AbstractC36436HSr.A0Y();
                    jxo.A04 = C271818c.A00(131902);
                    jxo.A06 = true;
                    jxo.A00 = (Context) obj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 632:
                    return new RunnableC43194Kac();
                case 633:
                    return new C159927eb();
                case 634:
                    return new C40721JPp();
                case 635:
                    return new C40839JUq();
                case 636:
                    return new JLW();
                case 637:
                    return new C41736Jmh();
                case 638:
                    return new C40840JUr();
                case 639:
                    return new UserSuggestedReplyPrefetchAppJob();
                case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT /* 640 */:
                    return new C40910JXn();
                case 641:
                    return new JLB();
                case 642:
                    return new C40707JPa();
                case 643:
                    return new C41639Jkv();
                case 644:
                    return new FbShortsInterruptionStateManager();
                case 645:
                    return new C40698JOq();
                case 646:
                    jxo = new JX0();
                    jxo.A01 = ECF.A0W(null, 66026);
                    jxo.A02 = ECF.A0W(null, 49277);
                    jxo.A00 = AbstractC93744aC.A0G();
                    jxo.A03 = ECG.A0B();
                    jxo.A05 = (C84883x4) C272118f.A01(81950);
                    jxo.A04 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 647:
                    return new JWG();
                case 648:
                    return new C41586Jk2();
                case 649:
                    return new IYA();
                case 650:
                    return new IYB();
                case 651:
                    return new C41664JlN();
                case 652:
                    return new C40722JPq();
                case 653:
                    return new C41858Jqd();
                case 654:
                    return new C41863Jqj();
                case 655:
                    return new JDZ();
                case 656:
                    return new C95N((FbUserSession) obj);
                case 657:
                    return new JLX();
                case 658:
                    return new JLY();
                case 659:
                    return new JVH();
                case 660:
                    return new C3KM();
                case 661:
                    return new NLB();
                case 662:
                    return new C40453JEw();
                case 663:
                    return new C40454JEx();
                case 664:
                    return NFC.A01(c45u);
                case 665:
                    C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                    jxo = new C40220J5j();
                    jxo.A00 = c1AeA0D7;
                    InterfaceC76673fl interfaceC76673fl4 = c1AeA0D7.A00.A00;
                    jxo.A04 = C273318u.A03(interfaceC76673fl4, 49243);
                    jxo.A02 = C273318u.A03(interfaceC76673fl4, 66026);
                    jxo.A05 = C273518x.A00(65777);
                    jxo.A01 = C273318u.A03(interfaceC76673fl4, 132679);
                    jxo.A03 = AbstractC93734aB.A0c();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 666:
                    C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                    jxo = new J44();
                    jxo.A00 = c1AeA0D8;
                    String property = System.getProperty(C18M.A00(28));
                    jxo.A02 = property == null ? "" : AbstractC10760Rg.A0Z(property, property);
                    jxo.A01 = AbstractC165647oU.A0L(c1AeA0D8, 66026);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 667:
                    C1Ae c1AeA0D9 = AbstractC93764aE.A0D(c45u);
                    jxo = new C40114J1d();
                    jxo.A00 = c1AeA0D9;
                    C273318u.A03(c1AeA0D9.A00.A00, 66026);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 668:
                    C1Ae c1AeA0D10 = AbstractC93764aE.A0D(c45u);
                    jxo = new C41629Jkk();
                    jxo.A02 = c1AeA0D10;
                    InterfaceC76673fl interfaceC76673fl5 = c1AeA0D10.A00.A00;
                    jxo.A04 = C273318u.A03(interfaceC76673fl5, 66026);
                    C273318u.A03(interfaceC76673fl5, 115355);
                    jxo.A03 = C273318u.A03(interfaceC76673fl5, 115353);
                    jxo.A05 = C273318u.A03(interfaceC76673fl5, 115354);
                    jxo.A01 = CallerContext.A0B("EventExportUtil");
                    jxo.A00 = CalendarContract.Calendars.CONTENT_URI;
                    jxo.A06 = new String[]{"_id", "calendar_displayName", "calendar_color", C18M.A00(153), "(account_name=ownerAccount) AS \"primary\""};
                    jxo.A07 = new String[]{"title"};
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 669:
                    return NCL.A00();
                case 670:
                    return new K5F();
                case 671:
                    return new C37851Hyq();
                case 672:
                    return new K5C();
                case 673:
                    return new JZT();
                case 674:
                    return new C38766IYd();
                case 675:
                    return new ViewOnTouchListenerC42245K0c();
                case 676:
                    return C48702NLo.A00();
                case 677:
                    return new DialtoneWhitelistRegexes();
                case 678:
                    return new C104974wB();
                case 679:
                    return new C42383K5l();
                case 680:
                    return new UITrackerLoggingInitializer();
                case 681:
                    return NDI.A01(c45u);
                case 682:
                    return new N61();
                case 683:
                    return new C94894cO();
                case 684:
                    return new C70133Jl();
                case 685:
                    return new C92364Tn();
                case 686:
                    C41800Jnn c41800Jnn = new C41800Jnn();
                    c41800Jnn.A03 = AbstractC93744aC.A0G();
                    c41800Jnn.A04 = ECF.A0W(c41800Jnn.A09, 115378);
                    c41800Jnn.A06 = ECF.A0W(c41800Jnn.A09, 115334);
                    c41800Jnn.A0D = new C43226KbD(c41800Jnn, 24);
                    c41800Jnn.A05 = ECF.A0W(c41800Jnn.A09, 115309);
                    c41800Jnn.A07 = C271818c.A00(115140);
                    c41800Jnn.A08 = ECF.A0W(c41800Jnn.A09, 115141);
                    c41800Jnn.A02 = new C42354K4i(c41800Jnn, 3);
                    c41800Jnn.A09 = c45u.BBz();
                    C4MP c4mp = (C4MP) AbstractC272018e.A06(723);
                    C4MP c4mp2 = (C4MP) AbstractC272018e.A06(724);
                    Context contextA03 = ECH.A03();
                    AbstractC272018e.A0F(c4mp);
                    J5G j5g = new J5G();
                    j5g.A02 = (JL2) AbstractC272018e.A05(115378);
                    j5g.A01 = contextA03;
                    j5g.A03 = c41800Jnn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c41800Jnn.A0B = j5g;
                    AbstractC272018e.A0F(c4mp2);
                    DialogInterfaceOnDismissListenerC42099JvS dialogInterfaceOnDismissListenerC42099JvS = new DialogInterfaceOnDismissListenerC42099JvS();
                    dialogInterfaceOnDismissListenerC42099JvS.A02 = c41800Jnn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c41800Jnn.A0C = dialogInterfaceOnDismissListenerC42099JvS;
                    jxo = c41800Jnn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 687:
                    jxo = new C41670JlT();
                    AbstractC272018e.A0E(66026);
                    AbstractC272018e.A0E(49277);
                    jxo.A01 = (C41800Jnn) AbstractC272018e.A06(115374);
                    AbstractC272018e.A0E(131706);
                    jxo.A00 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 688:
                    jxo = new C40894JWx();
                    jxo.A03 = ECF.A0W(null, 66026);
                    jxo.A01 = C271818c.A00(101175);
                    jxo.A04 = ECF.A0W(null, 49277);
                    jxo.A00 = ECG.A0B();
                    jxo.A02 = C271818c.A00(66011);
                    jxo.A05 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 689:
                    return new C41017Jao();
                case 690:
                    return new JL2();
                case 691:
                    return new NoV();
                case 692:
                    return new JKH();
                case 693:
                    return new Nm6();
                case 694:
                    return QPG.A00(c45u);
                case 695:
                    return new JOI();
                case 696:
                    C1Ae c1AeA0D11 = AbstractC93764aE.A0D(c45u);
                    jxo = new J4W();
                    jxo.A00 = c1AeA0D11;
                    jxo.A02 = AbstractC165607oQ.A0K();
                    jxo.A01 = AbstractC165647oU.A0L(c1AeA0D11, 66026);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 697:
                    return Integer.valueOf(C01932._name_removed__res_0x7f1e0193);
                case 698:
                    Context contextA0C8 = AbstractC165647oU.A0C(obj);
                    jxo = new J2U();
                    jxo.A00 = contextA0C8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 699:
                    return new C40678JNv();
                case 700:
                    return new C40774JRt();
                case 701:
                    return new C40455JEy();
                case 702:
                    jxo = new KFL();
                    jxo.A00 = ECG.A0F(132111);
                    jxo.A02 = AbstractC36440HSv.A0Q();
                    jxo.A01 = c45u.BBz();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 703:
                    return N0J.A00(c45u);
                case 704:
                    return new JW6();
                case 705:
                    return new K5G();
                case 706:
                    return LJJ.A00(c45u);
                case 707:
                    return new JL7();
                case 708:
                    return new JPU();
                case 709:
                    DecimalFormat decimalFormat = C41882Jr2.A04;
                    return new C41882Jr2(Runtime.getRuntime());
                case 710:
                    return new C41581Jjx();
                case 711:
                    return new C4UR();
                case 712:
                    return NwH.A00();
                case 713:
                    return new JZC();
                case 714:
                    return new C48314Mz8();
                case 715:
                    return new JFS();
                case 716:
                    return new C41683Jli();
                case 717:
                    return AbstractC272018e.A05(115404);
                case 718:
                    return new JEN();
                case 719:
                    return new C40851JVd();
                case 720:
                    return new C183868ky((FbUserSession) obj);
                case 721:
                    return new JMV();
                case 722:
                    return new C41816Jo9();
                case 723:
                    return new JDM();
                case 724:
                    return new JRU();
                case 725:
                    Context context4 = (Context) obj;
                    CharSequence text = context4.getResources().getText(2132025136);
                    CharSequence text2 = context4.getResources().getText(2132025138);
                    C42322K3b c42322K3b = new C42322K3b(context4);
                    K3X k3x = new K3X(context4);
                    jxo = new C37736Hvn();
                    jxo.A00 = context4;
                    jxo.A04 = text;
                    jxo.A03 = text2;
                    jxo.A02 = c42322K3b;
                    jxo.A01 = k3x;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Resources resources = context4.getResources();
                    resources.getString(2132035696);
                    jxo.A01 = (C79Y) AbstractC272018e.A05(65780);
                    jxo.A06 = resources.getString(2132025112);
                    jxo.A05 = resources.getString(2132025111);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                case 726:
                    return new C37628Hu1();
                case 727:
                    return new C3Q1();
                case 728:
                    Context context5 = (Context) obj;
                    jxo = new C41911Jra();
                    jxo.A03 = C271818c.A00(132785);
                    jxo.A07 = AnonymousClass001.A0w();
                    jxo.A00 = context5;
                    C27801Bb c27801BbA0U = ECF.A0U(context5, 132801);
                    jxo.A04 = ECF.A0U(context5, 132782);
                    jxo.A02 = ECF.A0U(context5, 132680);
                    jxo.A05 = ((C47838Mp9) c27801BbA0U.get()).A00;
                    jxo.A01 = AbstractC22352AkD.A0J(context5, 98750);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jxo;
                default:
                    return A06(obj, c45u, i2, i);
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static Object A01(int i, int i2, C45U c45u, Object obj) throws Resources.NotFoundException {
        switch (i) {
            case 243:
                return IEQ.A00(c45u);
            case 244:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him = new ViewOnTouchListenerC37115Him();
                viewOnTouchListenerC37115Him.A0E = c1AeA0D;
                Paint paintA0V = AbstractC36435HSq.A0V(1);
                viewOnTouchListenerC37115Him.A0B = paintA0V;
                viewOnTouchListenerC37115Him.A0C = AbstractC36435HSq.A0V(1);
                viewOnTouchListenerC37115Him.A0D = AbstractC36435HSq.A0a();
                InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
                Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
                C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A09(interfaceC76673fl, 49282);
                C37123Hiu c37123Hiu = (C37123Hiu) C273318u.A05(context, 114929);
                viewOnTouchListenerC37115Him.A0F = c37123Hiu;
                c37123Hiu.setCallback(viewOnTouchListenerC37115Him);
                C113475Ty c113475Ty = new C113475Ty(c113465Tw);
                c113475Ty.A09(C865641e.A02(10.0d, 20.0d));
                c113475Ty.A03();
                c113475Ty.A0A(viewOnTouchListenerC37115Him);
                viewOnTouchListenerC37115Him.A0I = c113475Ty;
                C37084HiH c37084HiH = new C37084HiH(context);
                viewOnTouchListenerC37115Him.A0G = c37084HiH;
                c37084HiH.setCallback(viewOnTouchListenerC37115Him);
                C113475Ty c113475Ty2 = new C113475Ty(c113465Tw);
                c113475Ty2.A09(C865641e.A02(10.0d, 20.0d));
                c113475Ty2.A03();
                c113475Ty2.A0A(viewOnTouchListenerC37115Him);
                viewOnTouchListenerC37115Him.A0K = c113475Ty2;
                C113475Ty c113475Ty3 = new C113475Ty(c113465Tw);
                c113475Ty3.A0A(viewOnTouchListenerC37115Him);
                c113475Ty3.A06(0.0d);
                c113475Ty3.A09(C865641e.A01());
                viewOnTouchListenerC37115Him.A0J = c113475Ty3;
                int color = context.getColor(C01872._name_removed__res_0x7f180266);
                viewOnTouchListenerC37115Him.A04 = color;
                int color2 = context.getColor(C01872._name_removed__res_0x7f180398);
                viewOnTouchListenerC37115Him.A06 = color2;
                int color3 = context.getColor(C01872._name_removed__res_0x7f180397);
                viewOnTouchListenerC37115Him.A05 = color3;
                viewOnTouchListenerC37115Him.A08 = color;
                viewOnTouchListenerC37115Him.A0A = color2;
                viewOnTouchListenerC37115Him.A09 = color3;
                paintA0V.setColor(color);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return viewOnTouchListenerC37115Him;
            case 245:
                return new C40762JRh();
            case 246:
                return new C181048fV(AbstractC93764aE.A0D(c45u));
            case 247:
                return new C41849JqU();
            case 248:
                return new C41606JkM();
            case 249:
                return new KF7();
            case 250:
                return new KF8();
            case 251:
                return new JOM();
            case 252:
                return new ComponentName(ECH.A03(), "com.facebook.messenger.intents.IntentHandlerActivity");
            case 253:
                return new WhitehatOverlay();
            case 254:
                return new C28341Dv();
            case 255:
                return new C40457JFa();
            case 256:
                J22 j22 = new J22();
                AudioManager audioManager = (AudioManager) C28231Dh.A01(ECH.A03(), 131211);
                J21 j21 = new J21();
                j21.A00 = audioManager;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                j22.A00 = j21;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j22;
            case 257:
                return new C40785JSf();
            case 258:
                return new C39169Ihq();
            case 259:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C38817IaW c38817IaW = new C38817IaW("MediaSyncSeekBarPresenter");
                c38817IaW.A02 = c1AeA0D2;
                c38817IaW.A03 = AbstractC165647oU.A0L(c1AeA0D2, 114961);
                c38817IaW.A00 = -1;
                c38817IaW.A01 = new C42269K1a(c38817IaW);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38817IaW;
            case 260:
                return new C40418JDn();
            case 261:
                return new C40419JDo();
            case 262:
                return new C40420JDp();
            case 263:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                C37524HsJ c37524HsJ = new C37524HsJ();
                c37524HsJ.A03 = c1AeA0D3;
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D3.A00.A00;
                c37524HsJ.A0E = C273318u.A03(interfaceC76673fl2, 65552);
                c37524HsJ.A06 = C273318u.A03(interfaceC76673fl2, 164187);
                c37524HsJ.A09 = C273318u.A03(interfaceC76673fl2, 164189);
                c37524HsJ.A08 = C273318u.A03(interfaceC76673fl2, 164188);
                c37524HsJ.A0C = C273518x.A00(101089);
                c37524HsJ.A0B = C273318u.A03(interfaceC76673fl2, 101091);
                c37524HsJ.A0D = C273318u.A03(interfaceC76673fl2, 101088);
                c37524HsJ.A07 = C273318u.A03(interfaceC76673fl2, 147835);
                c37524HsJ.A05 = C273318u.A03(interfaceC76673fl2, 101090);
                c37524HsJ.A04 = C273318u.A03(interfaceC76673fl2, 68401);
                c37524HsJ.A0A = AbstractC165607oQ.A0K();
                c37524HsJ.A0H = C18N.A0c();
                c37524HsJ.A0I = C0RG.A00;
                c37524HsJ.A0K = AnonymousClass001.A0t();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37524HsJ;
            case 264:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                J4I j4i = new J4I();
                j4i.A00 = c1AeA0D4;
                j4i.A01 = AbstractC165647oU.A0L(c1AeA0D4, 99388);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j4i;
            case 265:
                return CloakingDetectionFeaturesLogger.A00();
            case 266:
                return new C38960Id4();
            case 267:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                J5X j5x = new J5X();
                j5x.A00 = contextA0C;
                C27791Ba.A00(contextA0C, 131345);
                j5x.A02 = C273518x.A00(67682);
                j5x.A04 = new ReentrantLock();
                j5x.A03 = Capabilities.A02;
                j5x.A01 = new C23J(AbstractC22357AkI.A13(null, false));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j5x;
            case 268:
                return new C41873Jqt();
            case 269:
                return new C50931OhD();
            case 270:
                return new C53894QiA();
            case 271:
                return new C41881Jr1();
            case 272:
                return new C41667JlQ();
            case 273:
                return new C118295hQ(AbstractC93764aE.A0D(c45u));
            case 274:
                return new C27492Cw2();
            case 275:
                return new C209769yX();
            case 276:
                return new C190588yF((FbUserSession) obj);
            case 277:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                JB7 jb7 = new JB7();
                jb7.A05 = c1AeA0D5;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D5.A00.A00;
                FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A09(interfaceC76673fl3, 65552));
                jb7.A01 = AbstractC29061Hl.A01(interfaceC76673fl3, fbUserSessionA08, 68144);
                jb7.A00 = AbstractC29061Hl.A01(interfaceC76673fl3, fbUserSessionA08, 100687);
                jb7.A04 = AbstractC29061Hl.A01(interfaceC76673fl3, fbUserSessionA08, 100202);
                jb7.A03 = AbstractC29061Hl.A01(interfaceC76673fl3, fbUserSessionA08, 65713);
                jb7.A02 = AbstractC29061Hl.A01(interfaceC76673fl3, fbUserSessionA08, 68177);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jb7;
            case 278:
                return new JYB();
            case 279:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                J6D j6d = new J6D();
                j6d.A03 = AbstractC93734aB.A0X();
                j6d.A04 = AbstractC165607oQ.A0P();
                j6d.A05 = AbstractC29061Hl.A02(anonymousClass473A0V, 114966);
                j6d.A02 = AbstractC93754aD.A0Q(114965);
                j6d.A06 = AnonymousClass001.A0w();
                j6d.A07 = AnonymousClass001.A0w();
                j6d.A01 = Integer.MIN_VALUE;
                j6d.A00 = Integer.MIN_VALUE;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j6d;
            case 280:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                J6E j6e = new J6E();
                j6e.A03 = c1AeA0D6;
                j6e.A01 = AbstractC165647oU.A0L(c1AeA0D6, 114965);
                j6e.A02 = AbstractC165607oQ.A0P();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j6e;
            case 281:
                return new C207349sk();
            case 282:
                C1Ae c1AeA0D7 = AbstractC93764aE.A0D(c45u);
                JX5 jx5 = new JX5();
                jx5.A00 = c1AeA0D7;
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D7.A00.A00;
                jx5.A03 = C273318u.A03(interfaceC76673fl4, 66026);
                jx5.A05 = C273518x.A00(67978);
                jx5.A06 = C273518x.A00(3);
                jx5.A02 = C273318u.A03(interfaceC76673fl4, 69312);
                jx5.A01 = C273518x.A00(67762);
                jx5.A04 = C273318u.A03(interfaceC76673fl4, 82473);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jx5;
            case 283:
                return new C41179JdT();
            case 284:
                C1Ae c1AeA0D8 = AbstractC93764aE.A0D(c45u);
                J8R j8r = new J8R();
                j8r.A00 = c1AeA0D8;
                InterfaceC76673fl interfaceC76673fl5 = c1AeA0D8.A00.A00;
                j8r.A01 = C273318u.A03(interfaceC76673fl5, 114975);
                j8r.A02 = new C43226KbD(ECI.A09(interfaceC76673fl5), 6);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j8r;
            case 285:
                return new C40858JVk();
            case 286:
                C1Ae c1AeA0D9 = AbstractC93764aE.A0D(c45u);
                InterfaceC76673fl interfaceC76673fl6 = c1AeA0D9.A00.A00;
                J65 j65 = (J65) AbstractC165627oS.A12((Context) AbstractC272018e.A09(interfaceC76673fl6, 66026), 114976);
                C37625Hty c37625Hty = new C37625Hty();
                c37625Hty.A0C = AnonymousClass001.A0w();
                c37625Hty.A0B = AnonymousClass001.A0w();
                c37625Hty.A08 = new C40736JQf(c37625Hty);
                c37625Hty.A09 = j65;
                c37625Hty.A00 = c1AeA0D9;
                c37625Hty.A01 = C273318u.A03(interfaceC76673fl6, 65552);
                c37625Hty.A06 = (J8R) AbstractC272018e.A09(interfaceC76673fl6, 114972);
                Context context2 = (Context) AbstractC272018e.A09(interfaceC76673fl6, 66026);
                c37625Hty.A0A = ImmutableList.m410of();
                c37625Hty.A07 = new C39203Ij9(context2);
                c37625Hty.A0D = new int[4];
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37625Hty;
            case 287:
                return new JO1();
            case 288:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                J65 j652 = new J65();
                Set setA02 = C272118f.A02(410);
                C24750yX.A0C(setA02);
                j652.A04 = setA02;
                Set setA0A = AbstractC272018e.A0A(356);
                C24750yX.A0C(setA0A);
                j652.A03 = setA0A;
                C41882Jr2 c41882Jr2 = (C41882Jr2) AbstractC272018e.A05(115397);
                Set setA022 = C28231Dh.A02(contextA0C2, 411);
                C24750yX.A0C(setA022);
                j652.A02 = setA022;
                j652.A00 = new ArrayListMultimap();
                j652.A06 = ECH.A1Z((c41882Jr2.A01 > 45088768L ? 1 : (c41882Jr2.A01 == 45088768L ? 0 : -1)));
                j652.A01 = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j652;
            case 289:
                return new JKZ();
            case 290:
                return C47950Mr1.A00(obj);
            case 291:
                return new C40431JEa();
            case 292:
                return new C140916iU();
            case 293:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                C40257J6u c40257J6u = new C40257J6u();
                c40257J6u.A00 = fbUserSessionA0A;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40257J6u;
            case 294:
                return new C37515HsA();
            case 295:
                return new C30410ELx();
            case 296:
                return new JEZ();
            case 297:
                return new C41659JlI();
            case 298:
                return new C4UG();
            case 299:
                return new C41932Jry();
            case MapboxConstants.ANIMATION_DURATION /* 300 */:
                C38834Ias c38834Ias = new C38834Ias();
                Context contextA03 = ECH.A03();
                C30851Pw c30851Pw = (C30851Pw) C272118f.A01(114698);
                c38834Ias.A00 = contextA03;
                c38834Ias.A01 = c30851Pw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38834Ias;
            case 301:
                C38833Iar c38833Iar = new C38833Iar();
                c38833Iar.A00 = ECH.A03();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38833Iar;
            case 302:
                return new JVA();
            case 303:
                return new C41574Jjq();
            case 304:
                return new C40435JEe();
            case 305:
                C37498Hrt c37498Hrt = new C37498Hrt();
                c37498Hrt.A02 = false;
                c37498Hrt.A00 = (FbUserSession) obj;
                return c37498Hrt;
            case 306:
                return new JLQ();
            case 307:
                return new JLP();
            case 308:
                return new JV9();
            case 309:
                return new C39175Ihw();
            case 310:
                return new C36519HWw();
            case 311:
                return new C39174Ihv();
            case 312:
                return new C39170Ihr();
            case 313:
                return new K4V();
            case 314:
                return new C40688JOf();
            case 315:
                return new C40689JOg();
            case 316:
                return new JWZ();
            case 317:
                return new AutoplayIntentSignalMonitor();
            case 318:
                return new IEZ();
            case 319:
                return new C98574j7();
            case 320:
                return new JTV();
            case 321:
                C1Ae c1AeA0D10 = AbstractC93764aE.A0D(c45u);
                InterfaceC76673fl interfaceC76673fl7 = c1AeA0D10.A00.A00;
                C39102Iga c39102Iga = new C39102Iga((Context) AbstractC272018e.A09(interfaceC76673fl7, 66026));
                c39102Iga.A00 = c1AeA0D10;
                c39102Iga.A01 = C273318u.A03(interfaceC76673fl7, 66026);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c39102Iga;
            case 322:
                C1Ae c1AeA0D11 = AbstractC93764aE.A0D(c45u);
                KH9 kh9 = new KH9();
                kh9.A00 = c1AeA0D11;
                kh9.A01 = (C39102Iga) AbstractC93744aC.A0f(c1AeA0D11, 115009);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return kh9;
            case 323:
                return new KHH();
            case 324:
                return new C97694he();
            case 325:
                return new C97704hf();
            case 326:
                return new C39173Ihu();
            case 327:
                return new C36469HUk((Context) obj);
            case 328:
                return new JFX();
            case 329:
                C39164Ihl c39164Ihl = new C39164Ihl();
                c39164Ihl.A01 = AbstractC165627oS.A0z();
                c39164Ihl.A00 = (C189168vh) C272118f.A01(114768);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c39164Ihl;
            case 330:
                return new C98584j8();
            case 331:
                return new C98594j9();
            case 332:
                return new C98604jA();
            case 333:
                return new C98614jB();
            case 334:
                return new C39176Ihx();
            case 335:
                return new C41589Jk5();
            case 336:
                return new JL1();
            case 337:
                return new C40686JOd();
            case 338:
                return new JSA();
            case 339:
                return new HVM();
            case 340:
                return new C39172Iht();
            case 341:
                return new C97724hh();
            case 342:
                return new C97734hi();
            case 343:
                return new C41687Jlo();
            case 344:
                return new C40866JVs();
            case 345:
                return new JSB();
            case 346:
                return new JRC();
            case 347:
                return new JL0();
            case 348:
                return new C42390K5s();
            case 349:
                return new C42389K5r();
            case 350:
                return new C42387K5p();
            case 351:
                return new C42388K5q();
            case 352:
                return new JCE();
            case 353:
                return new C41850JqV();
            case 354:
                return new C3M7();
            case 355:
                return new C41662JlL();
            case 356:
                return new QG3();
            case 357:
                return AbstractC165607oQ.A11();
            case 358:
                Context context3 = (Context) obj;
                C24750yX.A0G(context3, 0);
                C4MP c4mp = (C4MP) AbstractC272018e.A05(115485);
                int iA01 = AnonymousClass001.A01(AbstractC272018e.A05(115045));
                FbUserSession fbUserSessionA082 = AbstractC93764aE.A08(context3);
                J2S j2s = new J2S();
                j2s.A00 = iA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0F(c4mp);
                try {
                    C24750yX.A0G(fbUserSessionA082, 1);
                    JS9 js9 = new JS9();
                    js9.A00 = fbUserSessionA082;
                    js9.A01 = j2s;
                    js9.A02 = AnonymousClass001.A0w();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return js9;
                } finally {
                    AbstractC272018e.A0D();
                }
            case 359:
                return new K1E();
            case HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH /* 360 */:
                return new C37549Hsi();
            case 361:
                return new C40469JFo();
            case 362:
                return new C40695JOm();
            case 363:
                return C48648NEk.A00();
            case 364:
                return new C39168Ihp();
            case 365:
                return new C39171Ihs();
            case 366:
                return new C41621Jkb();
            case 367:
                JYH jyh = new JYH();
                jyh.A06 = C18N.A11();
                jyh.A07 = false;
                jyh.A04 = AbstractC93744aC.A0F();
                jyh.A03 = (FbNetworkManager) C272118f.A01(65824);
                Context contextA032 = ECH.A03();
                jyh.A00 = contextA032;
                jyh.A01 = (PowerManager) C28231Dh.A01(contextA032, 131204);
                jyh.A02 = (C99234kL) C272118f.A01(115534);
                jyh.A05 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jyh;
            case 368:
                return new C48786Nay();
            case 369:
                return new HVO();
            case 370:
                return new C98324ii();
            case 371:
                return new C98334ij();
            case 372:
                return new C98344ik();
            case 373:
                return new C98354il();
            case 374:
                return new C41577Jjt();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DELAY_MS /* 375 */:
                return new C53674QWg();
            case 376:
                return new C98314ih();
            case 377:
                return new C42628KEx();
            case 378:
                return new C42629KEy();
            case 379:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                J74 j74 = new J74();
                j74.A00 = fbUserSessionA0A2;
                j74.A01 = C273318u.A00(68513);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j74;
            case 380:
                return C48653NEr.A00();
            case 381:
                return new JQT();
            case 382:
                return new C41677Jlc();
            case 383:
                return new C99994lh();
            case 384:
                return C272118f.A01(115071);
            case 385:
                return new C41615JkV();
            case 386:
                return new N6T();
            case 387:
                return new C41719JmP();
            case 388:
                C37811Hxt c37811Hxt = new C37811Hxt("QuicksilverBannerNotification");
                Context contextA033 = ECH.A03();
                c37811Hxt.A02 = contextA033;
                c37811Hxt.A04 = ECF.A0U(contextA033, 131212);
                c37811Hxt.A05 = C271818c.A00(132785);
                c37811Hxt.A06 = c45u.BBz();
                c37811Hxt.A01 = 0;
                c37811Hxt.A00 = C01872._name_removed__res_0x7f1801b0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37811Hxt;
            case 389:
                C37810Hxs c37810Hxs = new C37810Hxs("BusinessRequestErrorBannerNotification");
                LayoutInflater layoutInflater = (LayoutInflater) C28231Dh.A01(ECF.A0A(null), 131212);
                Context contextA00 = FbInjector.A00();
                c37810Hxs.A00 = layoutInflater;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                String string = contextA00.getResources().getString(2132019562);
                Drawable drawable = contextA00.getResources().getDrawable(C01872._name_removed__res_0x7f180039);
                Integer num = C0RG.A00;
                Preconditions.checkNotNull(string);
                c37810Hxs.A01 = new C79693n5(drawable, null, immutableListM410of2, immutableListM410of, string, num, 0.0f, 0, 0);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37810Hxs;
            case 390:
                C41684Jll c41684Jll = C41684Jll.A04;
                C24750yX.A0C(c41684Jll);
                return c41684Jll;
            case 391:
                return new C41582Jjy();
            case 392:
                return new K7Q();
            case 393:
                return new BackgroundAudioStateManager();
            case 394:
                return new K4L();
            case 395:
                return new K4K();
            case 396:
                return C272118f.A01(115083);
            case 397:
                AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                C41994JtP c41994JtP = new C41994JtP();
                C43201Kaj c43201Kaj = C43201Kaj.A00;
                c41994JtP.A09 = c43201Kaj;
                c41994JtP.A08 = new KGU(c41994JtP);
                c41994JtP.A07 = new C38814IaT(c41994JtP, 3);
                c41994JtP.A06 = new C42589KDj(c41994JtP, 4);
                c41994JtP.A02 = AbstractC29061Hl.A02(anonymousClass473A0V2, 65714);
                c41994JtP.A05 = AbstractC29061Hl.A02(anonymousClass473A0V2, 67457);
                c41994JtP.A04 = AbstractC29061Hl.A02(anonymousClass473A0V2, 66477);
                c41994JtP.A01 = AbstractC29061Hl.A02(anonymousClass473A0V2, 68177);
                c41994JtP.A03 = AbstractC29061Hl.A02(anonymousClass473A0V2, 68192);
                c41994JtP.A0B = new TreeSet(c43201Kaj);
                c41994JtP.A0A = AnonymousClass001.A0u(7);
                c41994JtP.A0C = new CopyOnWriteArraySet();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41994JtP;
            case 398:
                return new DialogInterfaceOnDismissListenerC42105JvY();
            case 399:
                return NCG.A00();
            case 400:
                return new C70503Lh();
            case 401:
                return new N23();
            case 402:
                return new JC8();
            case 403:
                C273418w c273418wA00 = C273518x.A00(16440);
                C273418w c273418wA002 = C273518x.A00(115092);
                C273418w c273418wA003 = C273518x.A00(32785);
                C273418w c273418wA004 = C273318u.A00(115090);
                K4Z k4z = new K4Z();
                k4z.A05 = c273418wA00;
                k4z.A03 = c273418wA002;
                k4z.A04 = c273418wA003;
                k4z.A02 = c273418wA004;
                k4z.A06 = AnonymousClass001.A0S();
                k4z.A07 = AnonymousClass001.A0S();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return k4z;
            case 404:
                return new C41645Jl1();
            case 405:
                return new C40812JTn();
            case 406:
                return AbstractC272018e.A05(82363);
            case 407:
                return AbstractC272018e.A05(82362);
            case 408:
                return AbstractC272018e.A05(82360);
            case 409:
                return new C41717JmN(AbstractC165607oQ.A0O());
            case 410:
                return AbstractC272018e.A05(82358);
            case 411:
                return AbstractC272018e.A05(82359);
            case 412:
                Context context4 = (Context) obj;
                C24750yX.A0G(context4, 0);
                return AbstractC272018e.A07(context4, 115103);
            case 413:
                return new C41093Jc2();
            case 414:
                return AbstractC272018e.A05(82361);
            case 415:
                C1Ae c1AeA0D12 = AbstractC93764aE.A0D(c45u);
                C38984Idi c38984Idi = new C38984Idi();
                c38984Idi.A02 = c1AeA0D12;
                InterfaceC76673fl interfaceC76673fl8 = c1AeA0D12.A00.A00;
                C273318u.A03(interfaceC76673fl8, 65552);
                c38984Idi.A03 = C273318u.A03(interfaceC76673fl8, 101229);
                C18U c18u = FbInjector.A00;
                C24750yX.A0C(c18u);
                c38984Idi.A01 = c18u;
                c38984Idi.A00 = (Context) AbstractC272018e.A09(interfaceC76673fl8, 66026);
                c38984Idi.A04 = ((C47838Mp9) C273418w.A0D(C27791Ba.A00((Context) AbstractC272018e.A09(interfaceC76673fl8, 66026), 132801))).A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38984Idi;
            case 416:
                return new JRY();
            case 417:
                return new JRZ();
            case 418:
                return new C41955JsQ();
            case 419:
                return new C41584Jk0();
            case 420:
                return new JLK();
            case 421:
                return new C41878Jqy();
            case 422:
                CallerContext callerContext = K4W.A0B;
                C1Ae c1AeA0D13 = AbstractC93764aE.A0D(c45u);
                K4W k4w = new K4W();
                k4w.A02 = c1AeA0D13;
                InterfaceC76673fl interfaceC76673fl9 = c1AeA0D13.A00.A00;
                k4w.A08 = C273318u.A03(interfaceC76673fl9, 101283);
                k4w.A04 = C273318u.A03(interfaceC76673fl9, 114961);
                k4w.A06 = C273518x.A00(67900);
                k4w.A07 = C273318u.A03(interfaceC76673fl9, 65696);
                Context contextA09 = ECI.A09(interfaceC76673fl9);
                k4w.A00 = contextA09;
                k4w.A09 = C27791Ba.A00(contextA09, 65901);
                k4w.A03 = C273518x.A00(131190);
                k4w.A05 = C273318u.A03(interfaceC76673fl9, 67899);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return k4w;
            case 423:
                return new JWF();
            case 424:
                C1Ae c1AeA0D14 = AbstractC93764aE.A0D(c45u);
                JB4 jb4 = new JB4();
                jb4.A05 = c1AeA0D14;
                jb4.A00 = ECJ.A04(c1AeA0D14);
                jb4.A03 = (C78543ks) C272118f.A01(82004);
                jb4.A04 = (C41705Jm8) C272118f.A01(114728);
                jb4.A02 = (C78543ks) C272118f.A01(32777);
                jb4.A01 = (C56862gg) C272118f.A01(65554);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jb4;
            case 425:
                return new JQO();
            case 426:
                TimeZone timeZone = TimeZone.getDefault();
                C24750yX.A0C(timeZone);
                return timeZone;
            case 427:
                C38836Iau c38836Iau = new C38836Iau();
                c38836Iau.A00 = ECH.A03();
                c38836Iau.A01 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38836Iau;
            case 428:
                return new JEU();
            case 429:
                return new C40452JEv();
            case 430:
                return new C41711JmG();
            case 431:
                JQS jqs = new JQS();
                jqs.A01 = new C43226KbD(jqs, 21);
                jqs.A00 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jqs;
            case 432:
                return new C40863JVp();
            case 433:
                J7Q j7q = new J7Q();
                C271918d c271918dA0W = ECF.A0W(null, 115124);
                C27801Bb c27801BbA0U = ECF.A0U(ECF.A0A(null), 115126);
                C271918d c271918dA0W2 = ECF.A0W(null, 115125);
                C0NH c0nhA0D = C18O.A0D();
                j7q.A01 = c271918dA0W;
                j7q.A02 = c27801BbA0U;
                j7q.A03 = c271918dA0W2;
                j7q.A00 = c0nhA0D;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7q;
            case 434:
                C41884Jr5 c41884Jr5 = new C41884Jr5();
                c41884Jr5.A03 = c45u.BBz();
                Context contextA034 = ECH.A03();
                String str = (String) AbstractC272018e.A06(66270);
                C1D3 c1d3A0J = AbstractC36440HSv.A0J();
                C0NH c0nhA0D2 = C18O.A0D();
                c41884Jr5.A00 = contextA034;
                c41884Jr5.A04 = str;
                c41884Jr5.A02 = c1d3A0J;
                c41884Jr5.A01 = c0nhA0D2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41884Jr5;
            case 435:
                Context context5 = (Context) obj;
                C41856Jqb c41856Jqb = new C41856Jqb();
                String str2 = (String) AbstractC272018e.A07(context5, 66270);
                C1D3 c1d3A0J2 = AbstractC36440HSv.A0J();
                C0NH c0nhA0D3 = C18O.A0D();
                InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
                c41856Jqb.A00 = context5;
                c41856Jqb.A04 = str2;
                c41856Jqb.A02 = c1d3A0J2;
                c41856Jqb.A01 = c0nhA0D3;
                c41856Jqb.A03 = interfaceC17960lNA09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41856Jqb;
            case 436:
                J5F j5f = new J5F();
                j5f.A00 = c45u.BBz();
                Context contextA035 = ECH.A03();
                j5f.A01 = (C41884Jr5) AbstractC272018e.A06(115122);
                j5f.A03 = (String) AbstractC272018e.A06(66270);
                j5f.A02 = (C46982MZc) C28231Dh.A01(contextA035, 132089);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j5f;
            case 437:
                J2I j2i = new J2I();
                j2i.A00 = (C46982MZc) C28231Dh.A01(ECH.A03(), 132089);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j2i;
            case 438:
                Context context6 = (Context) obj;
                J4Z j4z = new J4Z();
                j4z.A00 = context6;
                C41856Jqb c41856Jqb2 = (C41856Jqb) C28231Dh.A01(context6, 115123);
                C46982MZc c46982MZc = (C46982MZc) C28231Dh.A01(context6, 132089);
                j4z.A01 = c41856Jqb2;
                j4z.A02 = c46982MZc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j4z;
            case 439:
                return C28231Dh.A01((Context) obj, 132088);
            case 440:
                return new C100704n9();
            case 441:
                return new C41174JdO();
            case 442:
                return new C41674JlY();
            case 443:
                return new AcceptFriendInSmallGroupRequestIntentHandler();
            case 444:
                return new AcceptFriendRequestIntentHandler();
            case 445:
                return new AddFriendInSmallGroupRequestIntentHandler();
            case 446:
                return new DeleteFriendRequestIntentHandler();
            case 447:
                return new FriendRequestHomeIntentHandler();
            case 448:
                C1Ae c1AeA0D15 = AbstractC93764aE.A0D(c45u);
                FriendingBannerMoreInfoIntentHandler friendingBannerMoreInfoIntentHandler = new FriendingBannerMoreInfoIntentHandler();
                friendingBannerMoreInfoIntentHandler.A00 = c1AeA0D15;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return friendingBannerMoreInfoIntentHandler;
            case 449:
                return new MoreOptionsInSmallGroupRequestIntentHandler();
            case 450:
                return new SendFriendRequestIntentHandler();
            case 451:
                return new TurnOnNewFriendChatsRequestHandler();
            case 452:
                return new C41885Jr6();
            case 453:
                return new JV6();
            case 454:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                C40168J3h c40168J3h = new C40168J3h();
                c40168J3h.A00 = fbUserSessionA0A3;
                c40168J3h.A01 = C18N.A0L();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40168J3h;
            case 455:
                return new C157737aX();
            case 456:
                C1Ae c1AeA0D16 = AbstractC93764aE.A0D(c45u);
                C41695Jlw c41695Jlw = new C41695Jlw();
                c41695Jlw.A01 = c1AeA0D16;
                c41695Jlw.A02 = C273518x.A00(16433);
                InterfaceC76673fl interfaceC76673fl10 = c1AeA0D16.A00.A00;
                c41695Jlw.A00 = (Context) AbstractC272018e.A09(interfaceC76673fl10, 66026);
                c41695Jlw.A04 = AbstractC165607oQ.A0K();
                c41695Jlw.A03 = C273318u.A03(interfaceC76673fl10, 49277);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41695Jlw;
            case 457:
                C1Ae c1AeA0D17 = AbstractC93764aE.A0D(c45u);
                J4V j4v = new J4V();
                j4v.A00 = c1AeA0D17;
                j4v.A02 = AbstractC165607oQ.A0K();
                j4v.A01 = AbstractC165647oU.A0L(c1AeA0D17, 66026);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j4v;
            case 458:
                return new JKK();
            case 459:
                return C48694NKw.A00();
            case 460:
                return new NCY();
            case 461:
                return new JY0();
            case 462:
                return new C41851JqW();
            case 463:
                return new C50394OQe();
            case 464:
                return new JL4();
            case 465:
                return N29.A00(c45u);
            case 466:
                return new JUR();
            case 467:
                return new C42024Ju1();
            case 468:
                return new C40799JSz();
            case 469:
                return new C55U();
            case 470:
                return new C41704Jm7();
            case 471:
                return new C55T();
            case 472:
                return new C41622Jkc();
            case 473:
                return new JXJ();
            case 474:
                return new JX2();
            case 475:
                return new C55X();
            case 476:
                return new C55Y();
            case 477:
                return new C55R();
            case 478:
                return new C55W();
            case 479:
                return new C55S();
            case 480:
                return new ZeroBalanceResultForPreFetchRecommendationsController();
            case 481:
                return new RDC();
            case 482:
                return new ZeroOptInPrefetchManager();
            case 483:
                return new C37823Hy5();
            case 484:
                return new C37822Hy4();
            case 485:
                return new C40745JQo();
            default:
                return A00(i, i2, c45u, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A02(int i, int i2, C45U c45u, Object obj) {
        C40154J2t c40154J2t;
        C41880Jr0 c41880Jr0;
        C52448PnY c52448PnY;
        switch (i) {
            case 151:
                return new C41753Jmy();
            case 152:
                return new JXW();
            case 153:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                C41880Jr0 c41880Jr02 = new C41880Jr0();
                c41880Jr02.A02 = c1AeA0D;
                C273418w c273418wA0L = AbstractC165647oU.A0L(c1AeA0D, 66026);
                c41880Jr02.A03 = c273418wA0L;
                ((Context) C273418w.A0D(c273418wA0L)).getResources().getDisplayMetrics();
                c41880Jr02.A00 = C18O.A08((Context) C273418w.A0D(c41880Jr02.A03)).heightPixels;
                c41880Jr02.A01 = new AccelerateDecelerateInterpolator();
                c41880Jr0 = c41880Jr02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 154:
                return new S18();
            case 155:
                return new C34668GdM();
            case 156:
                J43 j43 = new J43();
                LayoutInflater layoutInflater = (LayoutInflater) C28231Dh.A01(ECH.A03(), 131212);
                Context contextA00 = FbInjector.A00();
                C45801zo c45801zo = (C45801zo) C272118f.A01(67699);
                j43.A01 = layoutInflater;
                j43.A00 = contextA00.getResources();
                j43.A02 = c45801zo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j43;
            case 157:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C40154J2t c40154J2t2 = new C40154J2t();
                c40154J2t2.A01 = c1AeA0D2;
                DisplayMetrics displayMetricsA08 = C18O.A08(ECJ.A04(c1AeA0D2));
                c40154J2t2.A00 = 400.0f / Math.min(displayMetricsA08.widthPixels, displayMetricsA08.heightPixels);
                c40154J2t = c40154J2t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40154J2t;
            case 158:
                return new K1B();
            case 159:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                InterfaceC76673fl interfaceC76673fl = c1AeA0D3.A00.A00;
                C37344HoK c37344HoK = new C37344HoK((Context) AbstractC272018e.A09(interfaceC76673fl, 66026), (Interpolator) AbstractC272018e.A09(interfaceC76673fl, 114848));
                c37344HoK.A00 = c1AeA0D3;
                c41880Jr0 = c37344HoK;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 160:
                return AbstractC272018e.A05(114846);
            case 161:
                return new C30288EGs((Context) AbstractC272018e.A06(66026));
            case 162:
                return AbstractC272018e.A06(114847);
            case 163:
                return AbstractC272018e.A06(114845);
            case 164:
                return new C41962JsX();
            case 165:
                return new C37099HiW();
            case 166:
                C42689KHh c42689KHh = new C42689KHh();
                c42689KHh.A00 = ECH.A03();
                c42689KHh.A02 = (C125455vP) AbstractC272018e.A06(66390);
                c42689KHh.A01 = c45u.BBz();
                c41880Jr0 = c42689KHh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 167:
                return new C37161Hjf();
            case 168:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                J5E j5e = new J5E();
                j5e.A00 = contextA0C;
                j5e.A01 = C43226KbD.A00(j5e, 19);
                j5e.A02 = C43226KbD.A00(j5e, 20);
                j5e.A03 = C27791Ba.A00(contextA0C, 147633);
                c41880Jr0 = j5e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 169:
                return new HUK(AbstractC93764aE.A0D(c45u));
            case 170:
                return new JOT();
            case 171:
                return new C37522HsH();
            case 172:
                C37500Hrv c37500Hrv = new C37500Hrv();
                c37500Hrv.A01 = K09.A00(c37500Hrv, 30);
                c37500Hrv.A04 = AnonymousClass001.A0t();
                c37500Hrv.A02 = c45u.BBz();
                c37500Hrv.A00 = ECH.A03();
                c41880Jr0 = c37500Hrv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 173:
                C38955Icz c38955Icz = new C38955Icz();
                c38955Icz.A00 = ECG.A0F(66203);
                c38955Icz.A01 = c45u.BBz();
                c41880Jr0 = c38955Icz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 174:
                return new C40657JMz();
            case 175:
                C1Ae c1AeA0D4 = AbstractC93764aE.A0D(c45u);
                C40346JAp c40346JAp = new C40346JAp();
                c40346JAp.A00 = c1AeA0D4;
                c40346JAp.A01 = ECF.A0X();
                InterfaceC76673fl interfaceC76673fl2 = c1AeA0D4.A00.A00;
                c40346JAp.A02 = C273318u.A03(interfaceC76673fl2, 114882);
                c40346JAp.A07 = C273518x.A00(68224);
                c40346JAp.A08 = C27791Ba.A00(ECI.A09(interfaceC76673fl2), 69572);
                c40346JAp.A05 = C273518x.A00(99625);
                c40346JAp.A06 = C273518x.A00(16436);
                c40346JAp.A04 = C273318u.A03(interfaceC76673fl2, 83179);
                c40346JAp.A03 = C273518x.A00(49287);
                c40154J2t = c40346JAp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40154J2t;
            case 176:
                return new C40702JOu();
            case 177:
                return new C208649vm();
            case 178:
                return new C40728JPx();
            case 179:
                return new C40755JRa();
            case 180:
                return new C40913JXq();
            case 181:
                return new JQC();
            case 182:
                return new C40912JXp();
            case 183:
                return new C157857ak();
            case 184:
                return new C41572Jjo();
            case 185:
                return new C41883Jr4();
            case 186:
                return new JEG();
            case 187:
                return new KCU();
            case 188:
                return new KCT();
            case 189:
                return new C40426JDv();
            case 190:
                return new C48249Mxx();
            case 191:
                return new KDB();
            case 192:
                return new JEF();
            case 193:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                C40265J7g c40265J7g = new C40265J7g();
                c40265J7g.A02 = AbstractC93734aB.A0d();
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                C24750yX.A0C(setNewSetFromMap);
                c40265J7g.A07 = setNewSetFromMap;
                WindowManager windowManager = (WindowManager) AbstractC22360AkL.A0o(contextA0C2);
                c40265J7g.A00 = contextA0C2;
                Display defaultDisplay = windowManager.getDefaultDisplay();
                c40265J7g.A01 = defaultDisplay;
                c40265J7g.A04 = AbstractC41092Jc1.A01(defaultDisplay.getRotation());
                c40265J7g.A05 = new C37223Hkf(contextA0C2, c40265J7g);
                c40265J7g.A06 = new Jv1(c40265J7g);
                c41880Jr0 = c40265J7g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 194:
                JTO jto = new JTO();
                jto.A03 = c45u.BBz();
                jto.A01 = (C1CI) C272118f.A01(16424);
                jto.A00 = C18O.A0D();
                jto.A04 = (C5VN) C272118f.A01(49287);
                jto.A02 = (QPG) AbstractC272018e.A06(115382);
                c41880Jr0 = jto;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 195:
                return new C41799Jnm();
            case 196:
                return new C38952Icw();
            case 197:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                C41747Jms c41747Jms = new C41747Jms();
                c41747Jms.A00 = contextA0C3;
                c41747Jms.A01 = C273518x.A00(16407);
                c41747Jms.A02 = C273318u.A00(49277);
                c41880Jr0 = c41747Jms;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 198:
                return new JVI();
            case 199:
                return new C40379JBw();
            case 200:
                return new C36474HUq();
            case 201:
                return AbstractC40427JDw.A00();
            case 202:
                return JE5.A00();
            case 203:
                return new JE6();
            case 204:
                return new C41709JmE();
            case 205:
                return N22.A00(obj);
            case 206:
                return new JE4();
            case 207:
                return new C41095Jc4();
            case 208:
                C1Ae c1AeA0D5 = AbstractC93764aE.A0D(c45u);
                C52448PnY c52448PnY2 = new C52448PnY();
                c52448PnY2.A00 = c1AeA0D5;
                InterfaceC76673fl interfaceC76673fl3 = c1AeA0D5.A00.A00;
                c52448PnY2.A01 = C273318u.A03(interfaceC76673fl3, 100770);
                C273318u.A03(interfaceC76673fl3, 16396);
                c52448PnY = c52448PnY2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52448PnY;
            case 209:
                return new JE7();
            case 210:
                return C272118f.A01(114897);
            case 211:
                return new KH8();
            case 212:
                return new C42113Jvg();
            case 213:
                return new KEJ();
            case 214:
                C1Ae c1AeA0D6 = AbstractC93764aE.A0D(c45u);
                C40290J8l c40290J8l = new C40290J8l();
                c40290J8l.A00 = c1AeA0D6;
                c40290J8l.A05 = AnonymousClass001.A0w();
                InterfaceC76673fl interfaceC76673fl4 = c1AeA0D6.A00.A00;
                c40290J8l.A03 = C273318u.A03(interfaceC76673fl4, 16396);
                c40290J8l.A01 = C273318u.A03(interfaceC76673fl4, 131077);
                c40290J8l.A02 = C273318u.A03(interfaceC76673fl4, 68171);
                c40290J8l.A04 = AnonymousClass001.A0t();
                ((MY6) C273418w.A0D(c40290J8l.A01)).A00(new K44(c40290J8l));
                c52448PnY = c40290J8l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52448PnY;
            case 215:
                IYt iYt = new IYt((C175698Hy) C1C7.A05(AbstractC165647oU.A0V(obj), 114750), (AbstractC186918qp) AbstractC272018e.A05(100811));
                iYt.A00 = C273518x.A00(16406);
                c41880Jr0 = iYt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 216:
                C28051Cd c28051Cd = K57.A0E;
                return new K57(AbstractC93764aE.A0D(c45u));
            case 217:
                return new C65652yB();
            case 218:
                return new C70413Kw();
            case 219:
                return new C41868Jqo();
            case 220:
                return new JWV();
            case 221:
                return new C41646Jl3();
            case 222:
                return new C42386K5o();
            case 223:
                return AbstractC272018e.A07((Context) obj, 114765);
            case 224:
                C37869HzJ c37869HzJ = new C37869HzJ((Context) AbstractC272018e.A06(66026), (C111595Lc) C272118f.A01(114915), (C46K) C272118f.A01(32794), (C2EL) C272118f.A01(32970), (C186188pa) AbstractC272018e.A06(66360), AbstractC93734aB.A1F(16440));
                c37869HzJ.A03 = (AbstractC90794Lp) C272118f.A01(98397);
                c37869HzJ.A04 = AbstractC36436HSr.A0Y();
                c37869HzJ.A05 = c45u.BBz();
                c41880Jr0 = c37869HzJ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 225:
                Context context = (Context) AbstractC272018e.A09(null, 66026);
                NullPointerException nullPointerException = AbstractC41776JnM.A09;
                C271818c c271818cA00 = C271818c.A00(32785);
                C43226KbD c43226KbD = new C43226KbD(context, 0);
                FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
                C271918d c271918dA0W = ECF.A0W(null, 114733);
                C43226KbD c43226KbD2 = new C43226KbD(context, 1);
                HTL htl = (HTL) AbstractC272018e.A09(null, 115477);
                C4KP c4kp = (C4KP) C272118f.A01(32822);
                C0NH c0nhA0O = C18P.A0O();
                InterfaceC44428KwW interfaceC44428KwW = (InterfaceC44428KwW) C272118f.A01(114916);
                C37855Hyu c37855Hyu = new C37855Hyu(context, C272118f.A02(48), C28961Hb.A00(C272118f.A02(49), AbstractC272018e.A0A(131)));
                c37855Hyu.A06 = c271818cA00;
                c37855Hyu.A08 = c43226KbD2;
                c37855Hyu.A07 = fbSharedPreferencesA0W;
                c37855Hyu.A0A = c271918dA0W;
                c37855Hyu.A09 = c43226KbD;
                c37855Hyu.A05 = htl;
                c37855Hyu.A04 = c4kp;
                c37855Hyu.A00 = c0nhA0O;
                c37855Hyu.A03 = interfaceC44428KwW;
                c37855Hyu.A02 = new C8W8();
                c41880Jr0 = c37855Hyu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41880Jr0;
            case 226:
                Context context2 = (Context) AbstractC272018e.A06(66026);
                C2CI c2ci = (C2CI) C272118f.A01(32795);
                C111595Lc c111595Lc = (C111595Lc) C272118f.A01(114915);
                C46K c46k = (C46K) C272118f.A01(32794);
                c2ci.A0D.AnL();
                return new C37852Hyr(context2, c111595Lc, c46k, (C2EL) C272118f.A01(32970), (C186188pa) AbstractC272018e.A06(66360), AbstractC93734aB.A1F(16440));
            case 227:
                return C111595Lc.A00();
            case 228:
                AbstractC36437HSs.A1Q(null);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C4A5 c4a5A03 = C1CO.A03();
                HWP.A03 = new C62712sf(interfaceC90164IoA08, 4);
                HWP.A04 = new C62712sf(c4a5A03, 5);
                HWP.A02 = new C62712sf(c4a5A03, 6);
                if (C18N.A1X(interfaceC90164IoA08, 36313699379650108L)) {
                    return null;
                }
                Set setA02 = C272118f.A02(56);
                Set setA0C = AbstractC272018e.A0C(null, 388);
                HashSet hashSet = new HashSet(setA02);
                hashSet.addAll(setA0C);
                K7T k7t = new K7T();
                k7t.A00 = hashSet;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return k7t;
            case 229:
                return new HWR(FbInjector.A00().getResources());
            case 230:
                return new C41893JrE();
            case 231:
                K4Q k4q = new K4Q();
                k4q.A00 = (C2DT) C272118f.A01(32785);
                k4q.A01 = c45u.BBz();
                Context contextA03 = ECH.A03();
                C27801Bb c27801BbA0U = ECF.A0U(contextA03, 114764);
                FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(contextA03);
                C36705Hbs c36705Hbs = (C36705Hbs) c27801BbA0U.get();
                k4q.A02 = c36705Hbs.A01(fbUserSessionA0N, "GDPRNTContextCache").A00(c36705Hbs.A00);
                c52448PnY = k4q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52448PnY;
            case 232:
                return new C40897JXa();
            case 233:
                return new C37850Hyp();
            case 234:
                return new C36552HYf();
            case 235:
                return new MqttStats();
            case 236:
                return new KDP();
            case 237:
                return new JEO();
            case 238:
                return new C41099Jc8();
            case 239:
                return new C40822JTy();
            case 240:
                return new C63L();
            case 241:
                C1Ae c1Ae = new C1Ae(c45u, new int[0]);
                C37123Hiu c37123Hiu = new C37123Hiu();
                c37123Hiu.A01 = c1Ae;
                InterfaceC76673fl interfaceC76673fl5 = c1Ae.A00.A00;
                c37123Hiu.A02 = C273318u.A03(interfaceC76673fl5, 65552);
                Context contextA09 = ECI.A09(interfaceC76673fl5);
                C37116Hin c37116Hin = (C37116Hin) AbstractC272018e.A09(interfaceC76673fl5, 114930);
                C113475Ty c113475Ty = new C113475Ty((C113465Tw) AbstractC272018e.A09(interfaceC76673fl5, 49282));
                c113475Ty.A0A(c37123Hiu);
                c113475Ty.A03();
                c113475Ty.A09(C865641e.A03(5.0d, 12.0d));
                c37123Hiu.A06 = c113475Ty;
                C24750yX.A0G(contextA09, 0);
                C37097HiU c37097HiU = new C37097HiU(contextA09, C18O.A08(contextA09).widthPixels);
                c37123Hiu.A03 = c37097HiU;
                c37097HiU.setCallback(c37123Hiu);
                C37084HiH c37084HiH = new C37084HiH(contextA09);
                c37123Hiu.A04 = c37084HiH;
                c37084HiH.setCallback(c37123Hiu);
                c37123Hiu.A05 = c37116Hin;
                c37116Hin.setCallback(c37123Hiu);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37123Hiu;
            case 242:
                return new C37116Hin();
            default:
                return A01(i, i2, c45u, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A03(int i, int i2, C45U c45u, Object obj) {
        C40172J3l c40172J3l;
        switch (i) {
            case 137:
                C40172J3l c40172J3l2 = new C40172J3l();
                c40172J3l2.A00 = (C4KU) AbstractC36436HSr.A0p();
                c40172J3l2.A01 = c45u.BBz();
                c40172J3l = c40172J3l2;
                break;
            case 138:
                return new C40432JEb();
            case 139:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                C37133Hj4 c37133Hj4 = new C37133Hj4();
                c37133Hj4.A03 = c1AeA0D;
                c37133Hj4.A05 = (C53472Zx) AbstractC93744aC.A0f(c1AeA0D, 16802);
                c37133Hj4.A02 = AbstractC36435HSq.A0U();
                c40172J3l = c37133Hj4;
                break;
            case 140:
                return new C40433JEc();
            case 141:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C37132Hj3 c37132Hj3 = new C37132Hj3();
                c37132Hj3.A02 = c1AeA0D2;
                c37132Hj3.A03 = AbstractC165647oU.A0L(c1AeA0D2, 16802);
                c40172J3l = c37132Hj3;
                break;
            case 142:
                C37120Hir c37120Hir = new C37120Hir();
                c37120Hir.A06 = (C184108lM) AbstractC272018e.A06(115226);
                c37120Hir.A07 = (C53472Zx) AbstractC272018e.A06(16802);
                c37120Hir.A05 = c45u.BBz();
                c40172J3l = c37120Hir;
                break;
            case 143:
                return new C70153Jn();
            case 144:
                return AbstractC272018e.A05(114833);
            case 145:
                return new K4U();
            case 146:
                return NjI.A00();
            case 147:
                return new C40777JRw();
            case 148:
                return new JEQ();
            case 149:
                return AbstractC272018e.A05(114836);
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new C41879Jqz();
            default:
                return A02(i, i2, c45u, obj);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40172J3l;
    }

    public static Object A04(int i, C45U c45u, Object obj) {
        C5LW c5lw;
        boolean zAcD;
        int i2 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i2) {
            case 0:
                return new C80963pR();
            case 1:
                return C272118f.A01(49283);
            case 2:
                return C05E.A01();
            case 3:
                final C1Ae c1Ae = new C1Ae(c45u, new int[0]);
                return new InterfaceC93454Zf(c1Ae) { // from class: X.4z7
                    public static final String __redex_internal_original_name = "MontageArtPrefetcherWorkerInfo";
                    public final C106134yn A00;
                    public final C1Ae A01;
                    public final InterfaceC12750aj A02;

                    {
                        this.A01 = c1Ae;
                        this.A02 = new C187298rX(c1Ae, 20);
                        C106094yj c106094yj = new C106094yj();
                        C106094yj.A00(c106094yj, EnumC106114yl.BACKGROUND);
                        C106094yj.A00(c106094yj, EnumC106124ym.A01);
                        C106094yj.A00(c106094yj, EnumC106204yu.A01);
                        C106094yj.A00(c106094yj, EnumC106214yv.CONNECTED_UNMETERED);
                        this.A00 = c106094yj.A01();
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public InterfaceC12750aj Afg() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public long AuI(FbUserSession fbUserSession) {
                        return 86400000L;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C53582a8 B7b() {
                        return AbstractC93734aB.A0P(366696498039554L);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public C106134yn BAc(FbUserSession fbUserSession) {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public AnonymousClass501 BL6() {
                        return AnonymousClass501.INTERVAL;
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public boolean D7l(FbUserSession fbUserSession) {
                        C24750yX.A0G(fbUserSession, 0);
                        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36323938587333585L, false);
                    }

                    @Override // p000X.InterfaceC93454Zf
                    public String getFriendlyName() {
                        return __redex_internal_original_name;
                    }
                };
            case 4:
                return C3DL.A00();
            case 5:
                return new C54N();
            case 6:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                final C46K c46k = (C46K) C272118f.A01(32794);
                final Resources resources = contextA00.getResources();
                return new InterfaceC163537kc(resources, c46k) { // from class: X.54P
                    public final InterfaceC163537kc A00;

                    {
                        C24750yX.A0G(resources, 2);
                        C24750yX.A0G(c46k, 3);
                        this.A00 = new C54Q(resources, c46k.AZ6());
                    }

                    @Override // p000X.InterfaceC163537kc
                    public Drawable AK8(C4LQ c4lq) {
                        throw AnonymousClass001.A0R("getOriginalImage");
                    }

                    @Override // p000X.InterfaceC163537kc
                    public boolean DEH(C4LQ c4lq) {
                        return false;
                    }
                };
            case 7:
                return new C6TL();
            case 8:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                return C28231Dh.A01(context, 114695);
            case 9:
                return new C30851Pw();
            case 10:
                return C272118f.A01(114697);
            case 11:
                return new InterfaceC44428KwW() { // from class: X.5Ls
                    public final /* synthetic */ C111765Lt A00 = new C111765Lt((AbstractC1519879f) AbstractC272018e.A05(114700));

                    @Override // p000X.InterfaceC44428KwW
                    public void C8s(C111815Ly c111815Ly, Integer num) {
                        C24750yX.A0G(c111815Ly, 0);
                        C24750yX.A0G(num, 1);
                        this.A00.C8s(c111815Ly, num);
                    }

                    @Override // p000X.InterfaceC44428KwW
                    public void C90(C111815Ly c111815Ly, Integer num) {
                        C24750yX.A0G(c111815Ly, 0);
                        C24750yX.A0G(num, 1);
                        this.A00.C90(c111815Ly, num);
                    }
                };
            case 12:
                return new C54X();
            case 13:
                return C272118f.A01(114717);
            case 14:
                C4HZ c4hz = (C4HZ) C272118f.A01(32824);
                C1076553s c1076553s = (C1076553s) C272118f.A01(114704);
                InterfaceC60151UAv interfaceC60151UAv = (InterfaceC60151UAv) C272118f.A01(114722);
                HTa hTa = (HTa) C272118f.A01(114710);
                C1077954h c1077954h = (C1077954h) C272118f.A01(114707);
                C5LS c5ls = (C5LS) C272118f.A01(114708);
                C271918d c271918d = new C271918d(114716);
                C5LT c5lt = (C5LT) C272118f.A01(69517);
                final C273418w c273418wA00 = C273318u.A00(114719);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                final C273418w c273418wA002 = C273318u.A00(114700);
                C5LU c5lu = new C5LU();
                c5lu.A04 = interfaceC60151UAv;
                C5LL.A00 = new HV6(interfaceC90164IoA08, 26);
                C5LL.A01 = true;
                C113455Tv c113455Tv = new C113455Tv();
                Set setA02 = C272118f.A02(49);
                C24750yX.A0C(setA02);
                Set setA0A = AbstractC272018e.A0A(131);
                C24750yX.A0C(setA0A);
                for (InterfaceC90284Je interfaceC90284Je : C28961Hb.A00(setA02, setA0A)) {
                    if (interfaceC90284Je == null) {
                        C24750yX.A0K(interfaceC90284Je, "null cannot be cast to non-null type com.facebook.fresco.ui.common.ControllerListener2<com.facebook.imagepipeline.image.ImageInfo>");
                        throw C0RU.createAndThrow();
                    }
                    c113455Tv.A00(interfaceC90284Je);
                }
                c5lu.A00 = c113455Tv;
                InterfaceC90384Js interfaceC90384Js = new InterfaceC90384Js() { // from class: X.5LV
                    @Override // p000X.InterfaceC90384Js
                    public /* bridge */ /* synthetic */ Object get() {
                        AbstractC1519879f abstractC1519879f = (AbstractC1519879f) c273418wA002.A00.get();
                        return new C1077354a((C54W) c273418wA00.A00.get(), new C54Z(C0RG.A00), abstractC1519879f);
                    }
                };
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                if (mobileConfigUnsafeContext.Ac4(36313016483256744L)) {
                    final AbstractC1519879f abstractC1519879f = (AbstractC1519879f) C273418w.A0D(c273418wA002);
                    final C62712sf c62712sf = new C62712sf(interfaceC90164IoA08, 7);
                    c5lw = new C5LW(c62712sf, abstractC1519879f) { // from class: X.31Q
                        public final int A00;
                        public final InterfaceC90384Js A01;
                        public final AbstractC1519879f A02;

                        {
                            C24750yX.A0G(abstractC1519879f, 1);
                            this.A02 = abstractC1519879f;
                            this.A00 = 42679587;
                            this.A01 = c62712sf;
                        }

                        private final void A00(C7n7 c7n7, String str) {
                            CallerContext callerContext;
                            ContextChain contextChain;
                            CallerContext callerContext2;
                            if (C18P.A1U(this.A01)) {
                                int iA00 = C18O.A00(c7n7.AsQ());
                                AbstractC1519879f abstractC1519879f2 = this.A02;
                                C54Y c54yB8H = abstractC1519879f2.B8H();
                                int i3 = this.A00;
                                QuickPerformanceLogger quickPerformanceLogger = c54yB8H.A00;
                                if (!quickPerformanceLogger.isMarkerOn(i3, iA00)) {
                                    quickPerformanceLogger.markerStart(i3, iA00);
                                    C5M5 c5m5A00 = c54yB8H.A00(i3, iA00);
                                    Object objAdS = c7n7.AdS();
                                    c5m5A00.A03(AbstractC93724aA.A00(67), (!(objAdS instanceof CallerContext) || (callerContext2 = (CallerContext) objAdS) == null) ? "" : callerContext2.A0G());
                                    c5m5A00.A03("mountSurface", C19510oB.A01());
                                    Object objAdS2 = c7n7.AdS();
                                    if ((objAdS2 instanceof CallerContext) && (callerContext = (CallerContext) objAdS2) != null && (contextChain = callerContext.A01) != null) {
                                        ContextChain contextChainA00 = contextChain.A00();
                                        String str2 = contextChainA00 != null ? contextChainA00.A04 : null;
                                        c5m5A00.A03("contextChain", contextChain.toString());
                                        c5m5A00.A03("mountSubsurface", abstractC1519879f2.A03(contextChain, str2));
                                    }
                                    c5m5A00.A00.markerEditingCompleted();
                                }
                                c54yB8H.A01(i3, iA00, str, quickPerformanceLogger.currentMonotonicTimestamp(), TimeUnit.MILLISECONDS);
                            }
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C0F(C7n7 c7n7) {
                            A00(c7n7, "detached");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C25(C7n7 c7n7) {
                            A00(c7n7, "drawableReconfigured");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8h(C7n7 c7n7) {
                            A00(c7n7, "ignoreFailure");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8k(C7n7 c7n7) {
                            A00(c7n7, "ignoreResult");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8l(C7n7 c7n7) {
                            C24750yX.A0G(c7n7, 0);
                            A00(c7n7, "bind");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8n(C7n7 c7n7) {
                            A00(c7n7, "error");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8o(C7n7 c7n7) {
                            A00(c7n7, "fetch");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8u(C7n7 c7n7) {
                            A00(c7n7, "mount");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8w(C7n7 c7n7) {
                            if (C18P.A1U(this.A01)) {
                                A00(c7n7, "release");
                                C54Y c54yB8H = this.A02.B8H();
                                c54yB8H.A00.markerEnd(this.A00, C18O.A00(c7n7.AsQ()), (short) 2);
                            }
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8x(C7n7 c7n7) {
                            A00(c7n7, "success");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8y(C7n7 c7n7) {
                            C24750yX.A0G(c7n7, 0);
                            A00(c7n7, "unbind");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void C8z(C7n7 c7n7) {
                            A00(c7n7, "unmount");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void COr(C7n7 c7n7) {
                            A00(c7n7, "releaseImmediately");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void CRY(C7n7 c7n7) {
                            A00(c7n7, "scheduleReleaseDelayed");
                        }

                        @Override // p000X.C5LW, p000X.InterfaceC164987n6
                        public void CRZ(C7n7 c7n7) {
                            A00(c7n7, "scheduleReleaseNextFrame");
                        }
                    };
                } else {
                    c5lw = new C5LW();
                }
                if (mobileConfigUnsafeContext.Ac4(36313016481028499L)) {
                    return A05(c4hz, c5lt, c5ls, c1077954h, c5lw, interfaceC90384Js, c5lu, hTa, c1076553s);
                }
                C5LY c5ly = new C5LY(interfaceC90384Js, hTa, c5lw, c5lu, (C36446HTd) C272118f.A01(114713), c1076553s, (InterfaceC162177iJ) c271918d.get(), c4hz.AVG(), C4aJ.A00);
                C1078054i.A03 = true;
                C1078054i.A02 = C5LZ.A00;
                return new C111575La(c5ly, c1077954h, c5ls, c5lt);
            case 15:
                return C272118f.A01(114718);
            case 16:
                return new C1076553s((HTa) C272118f.A01(114710), (C1076453r) C272118f.A01(114706), (C2DT) C272118f.A01(32785));
            case 17:
                return new C1075153d();
            case 18:
                return new C1076453r((C1076353q) C272118f.A01(114715));
            case 19:
                return new C1077954h();
            case 20:
                return new C5LS();
            case 21:
                InterfaceC60151UAv interfaceC60151UAv2 = (InterfaceC60151UAv) C272118f.A01(114722);
                C2FC c2fc = (C2FC) C272118f.A01(114711);
                final AnonymousClass549 anonymousClass549 = (AnonymousClass549) AbstractC272018e.A05(114721);
                C2CI c2ci = (C2CI) C272118f.A01(32795);
                final C36446HTd c36446HTd = (C36446HTd) C272118f.A01(114713);
                C1075953m c1075953m = (C1075953m) C272118f.A01(114724);
                final AbstractC90794Lp abstractC90794Lp = (AbstractC90794Lp) C272118f.A01(98397);
                final C54U c54u = (C54U) C272118f.A01(69516);
                C1076053n c1076053n = (C1076053n) C272118f.A01(114720);
                C4HZ c4hz2 = (C4HZ) C272118f.A01(32824);
                final C113445Tu c113445Tu = (C113445Tu) AbstractC272018e.A05(114712);
                C1076353q c1076353q = (C1076353q) C272118f.A01(114715);
                C1076053n c1076053n2 = new C1076053n(c1075953m);
                C4aJ c4aJ = C4aJ.A00;
                final C54c c54c = new C54c(c1076353q, c1076053n2, interfaceC60151UAv2, c2fc, c4aJ, c4hz2.AVG());
                final InterfaceC161417h5 interfaceC161417h5 = new InterfaceC161417h5(c113445Tu, c36446HTd, anonymousClass549, c54c) { // from class: X.54d
                    public static final Map A04 = C52792Wy.A00("component_tag", "vito1");
                    public static final Map A05;
                    public final InterfaceC90284Je A00;
                    public final C36446HTd A01;
                    public final AnonymousClass549 A02;
                    public final C54c A03;

                    static {
                        HashMap map = new HashMap(2);
                        map.put("origin", "memory_bitmap");
                        map.put("origin_sub", "shortcut");
                        A05 = Collections.unmodifiableMap(map);
                    }

                    {
                        this.A03 = c54c;
                        this.A01 = c36446HTd;
                        this.A02 = anonymousClass549;
                        this.A00 = c113445Tu;
                    }
                };
                c54c.A01 = new InterfaceC161417h5(abstractC90794Lp, c54u, interfaceC161417h5) { // from class: X.54e
                    public final AbstractC90794Lp A00;
                    public final C54U A01;
                    public final InterfaceC161417h5 A02;

                    {
                        C24750yX.A0G(abstractC90794Lp, 2);
                        C24750yX.A0G(c54u, 3);
                        this.A02 = interfaceC161417h5;
                        this.A00 = abstractC90794Lp;
                        this.A01 = c54u;
                    }
                };
                final C54c c54c2 = new C54c(c1076353q, c1076053n, interfaceC60151UAv2, c2fc, c4aJ, c4hz2.AVG());
                final InterfaceC161417h5 interfaceC161417h52 = new InterfaceC161417h5(c113445Tu, c36446HTd, anonymousClass549, c54c2) { // from class: X.54d
                    public static final Map A04 = C52792Wy.A00("component_tag", "vito1");
                    public static final Map A05;
                    public final InterfaceC90284Je A00;
                    public final C36446HTd A01;
                    public final AnonymousClass549 A02;
                    public final C54c A03;

                    static {
                        HashMap map = new HashMap(2);
                        map.put("origin", "memory_bitmap");
                        map.put("origin_sub", "shortcut");
                        A05 = Collections.unmodifiableMap(map);
                    }

                    {
                        this.A03 = c54c2;
                        this.A01 = c36446HTd;
                        this.A02 = anonymousClass549;
                        this.A00 = c113445Tu;
                    }
                };
                c54c2.A01 = new InterfaceC161417h5(abstractC90794Lp, c54u, interfaceC161417h52) { // from class: X.54e
                    public final AbstractC90794Lp A00;
                    public final C54U A01;
                    public final InterfaceC161417h5 A02;

                    {
                        C24750yX.A0G(abstractC90794Lp, 2);
                        C24750yX.A0G(c54u, 3);
                        this.A02 = interfaceC161417h52;
                        this.A00 = abstractC90794Lp;
                        this.A01 = c54u;
                    }
                };
                c54c2.A02 = c2ci;
                return new C1077754f(c54c, c54c2);
            case 22:
                return C272118f.A01(114705);
            case 23:
                return null;
            case 24:
                C54W c54w = (C54W) AbstractC272018e.A05(114719);
                Set setA022 = C272118f.A02(49);
                C24750yX.A0C(setA022);
                Set setA0A2 = AbstractC272018e.A0A(131);
                C24750yX.A0C(setA0A2);
                C28961Hb c28961HbA00 = C28961Hb.A00(setA022, setA0A2);
                C1077354a c1077354a = new C1077354a(c54w, new C54Z(C0RG.A01), (AbstractC1519879f) AbstractC272018e.A05(114700));
                C1077454b c1077454b = new C1077454b();
                Iterator<T> it = c28961HbA00.iterator();
                while (it.hasNext()) {
                    c1077454b.A00((InterfaceC90284Je) it.next());
                }
                c1077454b.A00(c1077354a);
                return c1077454b;
            case 25:
                InterfaceC162187iK interfaceC162187iK = (InterfaceC162187iK) C272118f.A01(114723);
                C24750yX.A0G(interfaceC162187iK, 1);
                return new C54T(interfaceC162187iK);
            case 26:
                final C1076053n c1076053n3 = (C1076053n) C272118f.A01(114720);
                if (((MobileConfigUnsafeContext) c1076053n3.A00).Ac4(2342153684942455986L)) {
                    return new C1076253p(new InterfaceC90384Js() { // from class: X.53o
                        @Override // p000X.InterfaceC90384Js
                        public /* bridge */ /* synthetic */ Object get() {
                            return false;
                        }
                    });
                }
                return null;
            case 27:
                return new C1076353q((C1076253p) C272118f.A01(114714));
            case 28:
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                return new AbstractC36451HTl(new AnonymousClass548(fbSharedPreferences, AbstractC28031Ca.A03), new AnonymousClass548(fbSharedPreferences, AbstractC28031Ca.A04), new AnonymousClass548(fbSharedPreferences, AbstractC28031Ca.A06), new AnonymousClass548(fbSharedPreferences, AbstractC28031Ca.A05)) { // from class: X.5LX
                    public final InterfaceC90384Js A00;
                    public final InterfaceC90384Js A01;
                    public final InterfaceC90384Js A02;

                    {
                        this.A00 = interfaceC90384Js;
                        this.A02 = interfaceC90384Js;
                        this.A01 = interfaceC90384Js;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:132:0x0260  */
                    /* JADX WARN: Removed duplicated region for block: B:134:0x0268  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0086  */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
                    @Override // p000X.AbstractC36451HTl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void A01(C111725Lp c111725Lp, C7n7 c7n7, C37100HiX c37100HiX) {
                        Map map;
                        String string;
                        Map map2;
                        AbstractC36450HTk abstractC36450HTk;
                        PointF pointF;
                        C4LQ c4lq;
                        Object obj2;
                        String string2;
                        Object obj3;
                        AbstractC36450HTk abstractC36450HTk2;
                        C4LQ c4lq2;
                        Uri uri;
                        String queryParameter;
                        Uri uri2;
                        C2CD c2cd;
                        Object obj4;
                        Object objAdS = c7n7.AdS();
                        if (objAdS instanceof CallerContext) {
                            CallerContext callerContext = (CallerContext) objAdS;
                            String strA0G = callerContext.A0G();
                            InterfaceC90384Js interfaceC90384Js2 = this.A00;
                            c37100HiX.A03(C18P.A1U(interfaceC90384Js2) ? "cc" : "callingClass", strA0G, -1);
                            c37100HiX.A03(C18P.A1U(interfaceC90384Js2) ? "cchn" : "contextChain", String.valueOf(callerContext.A01), -1);
                        }
                        if (C18P.A1U(this.A02)) {
                            if (c111725Lp != null && (obj4 = c111725Lp.A0A) != null) {
                                c37100HiX.A03("smart-strat", String.valueOf(obj4), -1);
                            }
                            C1075753k c1075753kAsX = c7n7.AsX();
                            String queryParameter2 = null;
                            if (c1075753kAsX == null || (c2cd = c1075753kAsX.A05) == null) {
                                uri = null;
                            } else {
                                uri = c2cd.A05;
                                if (uri != null && uri.isHierarchical()) {
                                    queryParameter = uri.getQueryParameter("cstp");
                                }
                                String queryParameter3 = (uri == null && uri.isHierarchical()) ? uri.getQueryParameter("ctp") : null;
                                if (c111725Lp != null && (uri2 = c111725Lp.A03) != null && uri2.isHierarchical()) {
                                    queryParameter2 = uri2.getQueryParameter("ctp");
                                }
                                if (queryParameter != null) {
                                    c37100HiX.A03("cstp", queryParameter, -1);
                                }
                                if (queryParameter2 == null) {
                                    if (queryParameter3 != null) {
                                        c37100HiX.A03("ctp", AbstractC10760Rg.A0k(queryParameter2, " \u2192 ", queryParameter3), -1);
                                    }
                                } else if (queryParameter3 != null) {
                                    c37100HiX.A03("ctp", queryParameter3, -1);
                                }
                            }
                            queryParameter = null;
                            if (uri == null) {
                                if (c111725Lp != null) {
                                    queryParameter2 = uri2.getQueryParameter("ctp");
                                }
                                if (queryParameter != null) {
                                }
                                if (queryParameter2 == null) {
                                }
                            }
                        }
                        boolean z = c7n7 instanceof AbstractC36450HTk;
                        if (z && (abstractC36450HTk2 = (AbstractC36450HTk) c7n7) != null) {
                            if (c111725Lp != null) {
                                c37100HiX.A03(C18P.A1U(this.A00) ? "V" : "View Dims", C18N.A0x(Locale.US, "%dx%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(c111725Lp.A01), c111725Lp.A00), 2)), -1);
                            }
                            String str = C18P.A1U(this.A00) ? "I" : "Image Dims";
                            C2D2 c2d2 = ((C111585Lb) abstractC36450HTk2).A02;
                            c37100HiX.A03(str, C18N.A0x(Locale.US, "%dx%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf((c2d2 == null || !C2D2.A06(c2d2) || (c4lq2 = (C4LQ) c2d2.A09()) == null) ? -1 : c4lq2.getWidth()), abstractC36450HTk2.A07()), 2)), -1);
                        }
                        if (c111725Lp != null) {
                            map = c111725Lp.A0E;
                            if (map == null) {
                                map = c111725Lp.A0H;
                            }
                        } else {
                            map = null;
                        }
                        String str2 = XplatRemoteAsset.UNKNOWN;
                        if (map == null || (obj3 = map.get("origin")) == null || (string = obj3.toString()) == null) {
                            string = XplatRemoteAsset.UNKNOWN;
                        }
                        if (map != null && (obj2 = map.get("origin_sub")) != null && (string2 = obj2.toString()) != null) {
                            str2 = string2;
                        }
                        InterfaceC90384Js interfaceC90384Js3 = this.A00;
                        if (C18P.A1U(interfaceC90384Js3)) {
                            c37100HiX.A03(MDq.__redex_internal_original_name, AbstractC10760Rg.A0k(string, " | ", str2), AbstractC41168JdI.A00(string));
                        } else {
                            c37100HiX.A03("origin", string, AbstractC41168JdI.A00(string));
                            c37100HiX.A03("origin_sub", str2, -7829368);
                        }
                        if (C18P.A1U(this.A01)) {
                            c37100HiX.A02 = true;
                            c37100HiX.A03("ID", AbstractC111705Ln.A00(c7n7.AsQ()), -1);
                            if (z && (abstractC36450HTk = (AbstractC36450HTk) c7n7) != null) {
                                C24750yX.A0C(abstractC36450HTk.getBounds());
                                c37100HiX.A03(C18P.A1U(interfaceC90384Js3) ? "VAR" : "View W/H Ratio", String.valueOf(r7.width() / r7.height()), -1);
                                if (abstractC36450HTk.A07() > 0) {
                                    String str3 = C18P.A1U(interfaceC90384Js3) ? "IAR" : "Image W/H Ratio";
                                    C2D2 c2d22 = ((C111585Lb) abstractC36450HTk).A02;
                                    c37100HiX.A03(str3, String.valueOf(((c2d22 == null || !C2D2.A06(c2d22) || (c4lq = (C4LQ) c2d22.A09()) == null) ? -1 : c4lq.getWidth()) / abstractC36450HTk.A07()), -1);
                                }
                                Drawable drawableA02 = abstractC36450HTk.A02(1);
                                if ((drawableA02 instanceof C111675Lk) && (pointF = ((C111675Lk) drawableA02).A03) != null) {
                                    String str4 = C18P.A1U(interfaceC90384Js3) ? "FP" : "Focus Point";
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append(pointF.x);
                                    sbA0k.append('x');
                                    sbA0k.append(pointF.y);
                                    c37100HiX.A03(str4, sbA0k.toString(), -1);
                                }
                            }
                            C1075753k c1075753kAsX2 = c7n7.AsX();
                            if (c1075753kAsX2 != null) {
                                String strAjd = ((HTG) c1075753kAsX2.A03).A01.Ajd();
                                C24750yX.A0C(strAjd);
                                c37100HiX.A03("scale", strAjd, -1);
                            }
                            if (c111725Lp == null || (map2 = c111725Lp.A0G) == null) {
                                return;
                            }
                            Iterator itA12 = AnonymousClass001.A12(map2);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                c37100HiX.A03((String) entryA13.getKey(), entryA13.getValue().toString(), -1);
                            }
                        }
                    }
                };
            case 29:
                return new C4E0() { // from class: X.1c6
                    public final C0M4 A00 = C273518x.A00(114702);
                    public final C0M4 A02 = C273518x.A00(114703);
                    public final C0M4 A01 = C273518x.A00(114704);
                    public final C0M4 A03 = C273518x.A00(114705);

                    @Override // p000X.C4E0
                    public HTa Afj() {
                        Object obj2 = this.A03.get();
                        C24750yX.A0C(obj2);
                        return (HTa) obj2;
                    }

                    @Override // p000X.C4E0
                    public InterfaceC164557mN Agd() {
                        Object obj2 = this.A00.get();
                        C24750yX.A0C(obj2);
                        return (InterfaceC164557mN) obj2;
                    }

                    @Override // p000X.C4E0
                    public C1076553s AsV() {
                        Object obj2 = this.A01.get();
                        C24750yX.A0C(obj2);
                        return (C1076553s) obj2;
                    }

                    @Override // p000X.C4E0
                    public InterfaceC164697mc B6s() {
                        Object obj2 = this.A02.get();
                        C24750yX.A0C(obj2);
                        return (InterfaceC164697mc) obj2;
                    }
                };
            case 30:
                return new InterfaceC164697mc() { // from class: X.543
                    public final C0M4 A00;
                    public final C0M4 A01;
                    public final InterfaceC164697mc A02;
                    public final C0M4 A03;

                    {
                        C273418w c273418wA003 = C273518x.A00(114709);
                        C273418w c273418wA004 = C273518x.A00(66025);
                        this.A00 = C273518x.A00(114707);
                        this.A03 = C273518x.A00(114708);
                        this.A01 = C273518x.A00(131091);
                        ((C1c5) c273418wA004.A00.get()).A00();
                        C54c c54c3 = ((C1077754f) c273418wA003.A00.get()).A00;
                        InterfaceC164697mc c1077854g = c54c3.A00;
                        if (c1077854g == null) {
                            C2CI c2ciA00 = c54c3.A02;
                            if (c2ciA00 == null) {
                                c2ciA00 = C2CI.A00();
                                c54c3.A02 = c2ciA00;
                            }
                            c1077854g = new C1077854g(c54c3.A04, c54c3.A05, c2ciA00.A0A());
                            c54c3.A00 = c1077854g;
                        }
                        this.A02 = c1077854g;
                    }

                    public static final CallerContext A00(Object obj2, String str) {
                        CallerContext callerContext;
                        ContextChain contextChain;
                        if (obj2 instanceof CallerContext) {
                            callerContext = (CallerContext) obj2;
                            contextChain = callerContext.A01;
                        } else {
                            callerContext = null;
                            contextChain = null;
                        }
                        return CallerContext.A01(callerContext, new ContextChain(new ContextChain(contextChain, "callsite", str), "prefetcher", "FrescoVito"));
                    }

                    @Override // p000X.InterfaceC164697mc
                    public C4AG CiE(Uri uri, C53F c53f, Integer num, Object obj2) {
                        C24750yX.A0I(num, uri);
                        return this.A02.CiE(uri, c53f, num, A00(obj2, "ImmersiveImagePrefetcher"));
                    }

                    @Override // p000X.InterfaceC164697mc
                    public C4AG CiF(ContextChain contextChain, C1075753k c1075753k, InterfaceC90054Ia interfaceC90054Ia, Integer num, Object obj2, String str) {
                        C24750yX.A0G(num, 0);
                        C24750yX.A0G(c1075753k, 1);
                        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A01.get())).Ac4(36313016482011545L);
                        this.A00.get();
                        return CiG(c1075753k, interfaceC90054Ia, num, zAc4 ? C1077954h.A01(contextChain, obj2) : C1077954h.A00(contextChain, obj2), str);
                    }

                    @Override // p000X.InterfaceC164697mc
                    public C4AG CiG(C1075753k c1075753k, InterfaceC90054Ia interfaceC90054Ia, Integer num, Object obj2, String str) {
                        C24750yX.A0G(num, 0);
                        return this.A02.CiG(c1075753k, interfaceC90054Ia, num, A00(obj2, str), str);
                    }

                    @Override // p000X.InterfaceC164697mc
                    public C4AG CiJ(Uri uri, HTG htg, Object obj2, String str) {
                        return this.A02.CiJ(uri, htg, A00(obj2, str), str);
                    }

                    @Override // p000X.InterfaceC164697mc
                    public void CiK(Uri uri, ContextChain contextChain, HTG htg, Object obj2) {
                        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A01.get())).Ac4(36313016482011545L);
                        this.A00.get();
                        Object objA01 = zAc4 ? C1077954h.A01(contextChain, obj2) : C1077954h.A00(contextChain, obj2);
                        if (((C5LS) this.A03.get()).A00(objA01 instanceof CallerContext ? (CallerContext) objA01 : null) && htg != null) {
                            HTF htf = new HTF(htg);
                            ((J4C) htf).A01 = EnumC49252Fb.DYNAMIC;
                            ((J4C) htf).A02 = "logged_out_disk_cache_config_id";
                            htg = new HTG(htf);
                        }
                        CiJ(uri, htg, objA01, "BloksImageComponent");
                    }

                    @Override // p000X.InterfaceC164697mc
                    public C4AG CiL(Uri uri, C53F c53f, Object obj2) {
                        return this.A02.CiL(uri, c53f, A00(obj2, "EmojiPongLoadAvatarJob"));
                    }
                };
            case 31:
                return new InterfaceC163527kb() { // from class: X.54W
                    public final Set A00;

                    {
                        Set setA023 = C272118f.A02(56);
                        C24750yX.A0C(setA023);
                        this.A00 = setA023;
                    }

                    @Override // p000X.InterfaceC163527kb
                    public void Bmk(C54Z c54z, Integer num) {
                        C24750yX.A0G(c54z, 0);
                        C24750yX.A0G(num, 1);
                        Iterator it2 = this.A00.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC44428KwW) it2.next()).C8s(c54z.A00(), num);
                        }
                    }

                    @Override // p000X.InterfaceC163527kb
                    public void Bmp(C54Z c54z, Integer num) {
                        C24750yX.A0G(num, 1);
                        Iterator it2 = this.A00.iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC44428KwW) it2.next()).C90(c54z.A00(), num);
                        }
                    }
                };
            case 32:
                return new C1076053n((C1075953m) C272118f.A01(114724));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                final AnonymousClass548 anonymousClass548 = new AnonymousClass548((FbSharedPreferences) C272118f.A01(65663), AbstractC28031Ca.A03);
                return new Object(anonymousClass548) { // from class: X.549
                    public final InterfaceC90384Js A00;

                    {
                        this.A00 = anonymousClass548;
                    }
                };
            case 34:
                Set setA023 = C272118f.A02(48);
                C24750yX.A0C(setA023);
                AnonymousClass544 anonymousClass544 = new AnonymousClass544();
                Iterator it2 = setA023.iterator();
                while (it2.hasNext()) {
                    anonymousClass544.A01((InterfaceC44586Kz6) it2.next());
                }
                return new AnonymousClass547(anonymousClass544);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C54A());
                C2CI c2ci2 = (C2CI) C272118f.A01(32795);
                Set setA024 = C272118f.A02(44);
                C24750yX.A0C(setA024);
                InterfaceC163537kc interfaceC163537kcA0B = c2ci2.A0B();
                if (interfaceC163537kcA0B == null) {
                    throw AnonymousClass001.A0O();
                }
                arrayList.add(C54K.A00(interfaceC163537kcA0B));
                c2ci2.A0D.AnL();
                ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(setA024, 10));
                Iterator it3 = setA024.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(C54K.A00((InterfaceC163537kc) it3.next()));
                }
                arrayList.addAll(arrayList2);
                InterfaceC162187iK[] interfaceC162187iKArr = (InterfaceC162187iK[]) arrayList.toArray(new InterfaceC162187iK[0]);
                return new C54S((InterfaceC162187iK[]) Arrays.copyOf(interfaceC162187iKArr, interfaceC162187iKArr.length));
            case 36:
                return new C1075953m();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new C52U();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new C52Q((Context) obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new C105014wG();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            case 52:
            case 58:
            case 60:
            default:
                return A07(obj, c45u, i2, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return C84933x9.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return IEW.A00(obj);
            case 44:
                C41801sJ c41801sJ = (C41801sJ) ((AbstractC90794Lp) C272118f.A01(98397));
                AbstractC93744aC.A17(c41801sJ.A04);
                return Boolean.valueOf(!((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36314244840497329L, true) ? false : c41801sJ.A06.A02());
            case 45:
                return Boolean.valueOf(((AbstractC90794Lp) C272118f.A01(98397)).A0U());
            case 46:
                return C272118f.A01(98397);
            case 47:
                return Boolean.valueOf(((AbstractC90794Lp) C272118f.A01(98397)).A0Q());
            case 49:
                return new C1XE();
            case 51:
                return Boolean.valueOf(C00F.A00(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).A6W);
            case 53:
                return new HTL(c45u, 6);
            case 54:
                return new HTL(c45u, 65);
            case 55:
                return new HTL(c45u, 301);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return C1C7.A03(null, (AnonymousClass473) obj, 82895);
            case 57:
                TelephonyManager telephonyManager = (TelephonyManager) C28231Dh.A01((Context) AbstractC272018e.A06(66026), 131203);
                String simCountryIso = telephonyManager.getSimCountryIso();
                if (Platform.stringIsNullOrEmpty(simCountryIso)) {
                    simCountryIso = telephonyManager.getNetworkCountryIso();
                }
                if (Platform.stringIsNullOrEmpty(simCountryIso)) {
                    simCountryIso = ((Locale) AbstractC272018e.A06(98392)).getCountry();
                }
                if (Platform.stringIsNullOrEmpty(simCountryIso)) {
                    C18960nH.A03(C40374JBr.class, "No ISO country code detected!");
                    return "";
                }
                String upperCase = simCountryIso.toUpperCase(Locale.US);
                return upperCase != null ? upperCase : "";
            case 59:
                return IES.A00(obj);
            case 61:
                return new C80633of();
            case 62:
                return new C175698Hy((FbUserSession) obj);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass473, 1);
                C175698Hy c175698Hy = (C175698Hy) C1C7.A05(anonymousClass473, 114750);
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                return new C8I0(c175698Hy, (AbstractC186918qp) AbstractC272018e.A07(contextA002, 100814));
            case 64:
                return new C5M4();
            case 65:
                return new C104984wD();
            case 66:
                return IET.A00(obj);
            case 67:
                return new C36559HYm();
            case 68:
                return new C104964wA();
            case 69:
                InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
                C7TG c7tg = (C7TG) C272118f.A01(114749);
                MemoryTimeline memoryTimeline = (MemoryTimeline) C272118f.A01(32855);
                C0Js c0Js = (C0Js) C272118f.A01(65750);
                Set setA025 = C272118f.A02(215);
                C24750yX.A0C(setA025);
                return new C114515Zu(interfaceC12540aG, c0Js, memoryTimeline, new C114505Zt(c7tg), setA025);
            case 70:
                return new C36492HVl(c45u);
            case 71:
                return new C1072952e();
            case 72:
                return new C94D(new C1Ae(c45u, new int[0])) { // from class: X.6GY
                    public final C1Ae A00;

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        C6GL c6gl = C6GL.A0M;
                        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
                        super(c6gl, C273318u.A03(interfaceC76673fl, 66743), C273318u.A03(interfaceC76673fl, 114761), false);
                        this.A00 = c1Ae;
                    }
                };
            case 73:
                final C1Ae c1Ae2 = new C1Ae(c45u, new int[0]);
                return new InterfaceC22120Ag2(c1Ae2) { // from class: X.8lZ
                    public final Context A00;
                    public final C1Ae A01;

                    {
                        this.A01 = c1Ae2;
                        this.A00 = (Context) AbstractC272018e.A09(c1Ae2.A00.A00, 66026);
                    }

                    @Override // p000X.InterfaceC22120Ag2
                    public String ALs(C184128lO c184128lO) {
                        C118265hN c118265hNBG0;
                        C24750yX.A0G(c184128lO, 0);
                        String str = c184128lO.A02;
                        if (str == null || (c118265hNBG0 = c184128lO.A01.BG0()) == null || c118265hNBG0.BHs() == null) {
                            return "";
                        }
                        String strA0t = c118265hNBG0.A0t(-2061635299);
                        return (strA0t == null || strA0t.length() == 0) ? AbstractC165627oS.A14(this.A00, str, 2132035618) : strA0t;
                    }

                    @Override // p000X.InterfaceC22120Ag2
                    public boolean D7L() {
                        return false;
                    }
                };
            case 74:
                return new C190978yv((Context) obj);
            case 75:
                return new C41967Jsc();
            case 76:
                return new C36705Hbs((Context) obj);
            case 77:
                return new C36600HaB(c45u);
            case 78:
                return new HTL(c45u, 290);
            case 79:
                return new C119065j5();
            case 80:
                return new C189168vh();
            case 81:
                return new HVS();
            case 82:
                return new HVT();
            case 83:
                return HVR.A04;
            case 84:
                return new C36481HUy();
            case 85:
                return new HVP();
            case 86:
                C104984wD c104984wD = (C104984wD) C272118f.A01(114753);
                if (c104984wD.A01) {
                    zAcD = c104984wD.A00;
                } else {
                    zAcD = ((MobileConfigUnsafeContext) c104984wD.A04).AcD(C1DO.A09, 36322697336802610L);
                    c104984wD.A00 = zAcD;
                    c104984wD.A01 = true;
                }
                return C272118f.A01(zAcD ? 115080 : 114775);
            case 87:
                return new C104994wE();
            case 88:
                return new C5EX();
            case 89:
                return new C5EY();
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new C38840Iay();
            case 91:
                return new C6IW();
            case 92:
                return new C117335fO();
            case 93:
                return AbstractC272018e.A05(114780);
            case 94:
                return new HUN();
            case 95:
                return new HUQ();
            case 96:
                return LFt.A00(c45u);
        }
    }

    public static Object A05(C4HZ c4hz, C5LT c5lt, C5LS c5ls, C1077954h c1077954h, InterfaceC164987n6 interfaceC164987n6, InterfaceC90384Js interfaceC90384Js, InterfaceC164837mq interfaceC164837mq, HTa hTa, C1076553s c1076553s) {
        List listA1H = AbstractC16250gj.A1H(AbstractC40581JJx.A04, AbstractC40581JJx.A03, AbstractC40581JJx.A02, AbstractC40581JJx.A00, AbstractC40581JJx.A01);
        C4aJ c4aJ = C4aJ.A00;
        Executor executorAVG = c4hz.AVG();
        InterfaceC162187iK interfaceC162187iK = (InterfaceC162187iK) C272118f.A01(114723);
        C18Q.A0W(hTa, c1076553s, c4aJ);
        C24750yX.A0G(executorAVG, 4);
        K7W k7w = new K7W();
        k7w.A01 = hTa;
        k7w.A05 = c1076553s;
        k7w.A08 = c4aJ;
        k7w.A07 = executorAVG;
        k7w.A03 = interfaceC164837mq;
        k7w.A00 = interfaceC90384Js;
        k7w.A02 = interfaceC164987n6;
        k7w.A06 = interfaceC162187iK;
        k7w.A09 = new HT6(k7w, 4);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass548 anonymousClass548 = new AnonymousClass548((FbSharedPreferences) C272118f.A01(65663), AbstractC28031Ca.A03);
        J73 j73 = new J73();
        j73.A00 = anonymousClass548;
        j73.A01 = listA1H;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        k7w.A04 = j73;
        C1078054i.A03 = true;
        C1078054i.A02 = C5LZ.A00;
        return new C111575La(k7w, c1077954h, c5ls, c5lt);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A06(Object obj, C45U c45u, int i, int i2) {
        int i3;
        C40890JWt c40890JWt;
        C42504KAc c42504KAc;
        C42504KAc c42504KAc2;
        Object c40248J6l;
        J7E j7e;
        switch (i2) {
            case 729:
                Context contextA0C = AbstractC165647oU.A0C(obj);
                J3Y j3y = new J3Y();
                j3y.A00 = contextA0C;
                j3y.A01 = C273518x.A00(16436);
                c40248J6l = j3y;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 730:
                return new JRQ();
            case 731:
                return C48351Mzo.A00(c45u);
            case 732:
                J7E j7e2 = new J7E();
                Context contextA03 = ECH.A03();
                j7e2.A00 = contextA03;
                j7e2.A01 = ECF.A0U(contextA03, 131196);
                j7e2.A02 = c45u.BBz();
                j7e = j7e2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7e;
            case 733:
                return new C48656NEv();
            case 734:
                return new C41888Jr9();
            case 735:
                Context contextA0C2 = AbstractC165647oU.A0C(obj);
                JKV jkv = new JKV();
                jkv.A00 = contextA0C2;
                c40248J6l = jkv;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 736:
                return new QLM();
            case 737:
                return new C38268IEb();
            case 738:
                return new C38269IEc();
            case 739:
                return new C40692JOj();
            case 740:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                IEY iey = new IEY();
                iey.A00 = fbUserSessionA0A;
                c40248J6l = iey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 741:
                C38270IEd c38270IEd = new C38270IEd();
                c38270IEd.A06 = (JLJ) C272118f.A01(115431);
                c38270IEd.A02 = AbstractC93744aC.A0F();
                c38270IEd.A00 = AbstractC93744aC.A0G();
                c38270IEd.A04 = C271818c.A00(114698);
                c38270IEd.A01 = C271818c.A00(131236);
                c38270IEd.A03 = ECG.A0F(99100);
                c38270IEd.A05 = c45u.BBz();
                c40248J6l = c38270IEd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 742:
                C38271IEe c38271IEe = new C38271IEe();
                c38271IEe.A08 = (JLJ) C272118f.A01(115431);
                c38271IEe.A04 = AbstractC93744aC.A0F();
                c38271IEe.A03 = AbstractC93744aC.A0G();
                c38271IEe.A07 = (C99214kJ) C272118f.A01(131236);
                c38271IEe.A05 = ECF.A0W(null, 99100);
                Context contextA0A = ECF.A0A(null);
                c38271IEe.A00 = contextA0A;
                c38271IEe.A02 = (C49Y) C28231Dh.A01(contextA0A, 65619);
                c38271IEe.A06 = c45u.BBz();
                j7e = c38271IEe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7e;
            case 743:
                return new JLJ();
            case 744:
                return C272118f.A01(98847);
            case 745:
                return Boolean.TRUE;
            case 746:
                C272118f.A01(16474);
                Object objA06 = AbstractC272018e.A06(66263);
                C1A9 c1a9 = (C1A9) C272118f.A01(66220);
                boolean z = false;
                if (!AbstractC28351Dx.A01) {
                    TriState triState = TriState.YES;
                    if (triState.equals(objA06) || triState.equals(c1a9.A03(12))) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 747:
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) obj);
                String str = fbUserSessionImpl.A00;
                if (fbUserSessionImpl.A04) {
                    return null;
                }
                return C0DI.A01(str);
            case 748:
                JXP jxp = new JXP();
                jxp.A01 = new C37808Hxq(jxp);
                jxp.A07 = (J4E) AbstractC272018e.A09(null, 115437);
                jxp.A05 = ECK.A0N();
                jxp.A04 = ECF.A0W(null, 49277);
                jxp.A08 = (C40135J1z) C272118f.A01(115439);
                jxp.A03 = ECF.A0W(null, 99047);
                jxp.A02 = C271818c.A00(131236);
                jxp.A0B = false;
                jxp.A06 = c45u.BBz();
                j7e = jxp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7e;
            case 749:
                J4E j4e = new J4E();
                j4e.A02 = (MWO) AbstractC272018e.A06(132854);
                j4e.A00 = ECH.A03();
                j4e.A01 = c45u.BBz();
                c40248J6l = j4e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 750:
                return C272118f.A01(114996);
            case 751:
                JV9 jv9 = (JV9) C272118f.A01(115438);
                C40135J1z c40135J1z = new C40135J1z();
                c40135J1z.A00 = jv9;
                c40248J6l = c40135J1z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 752:
                return new C41660JlJ();
            case 753:
                return new C41785JnV();
            case 754:
                return AbstractC272018e.A06(115451);
            case 755:
                return 2132032491;
            case 756:
                return 2132032510;
            case 757:
                return AbstractC36436HSr.A0m();
            case 758:
                return 2132032516;
            case 759:
                return 2132032519;
            case 760:
                return 2132032484;
            case 761:
                return 2132032496;
            case 762:
                return 2132032483;
            case 763:
                return new JFF();
            case 764:
                return C48369N0m.A00(c45u);
            case 765:
                return C48620NCs.A00();
            case 766:
                return C48980NeR.A00();
            case 767:
                return new C41654JlD();
            case 768:
                return new CustomTabMainActivityComponentHelper();
            case 769:
                return new C40360JBd();
            case 770:
                return new C36710Hby();
            case 771:
                return new C40362JBf();
            case 772:
                return new C36711Hbz((FbUserSession) obj);
            case 773:
                return new C40361JBe();
            case 774:
                return new DrawFrameLogger();
            case 775:
                return new C39011Iej();
            case 776:
                return LM6.A00(c45u);
            case 777:
                return C47796MoP.A00(obj);
            case 778:
                return C28231Dh.A01((Context) obj, 115465);
            case 779:
                return new KB7();
            case 780:
                return new C41876Jqw();
            case 781:
                C37509Hs4 c37509Hs4 = new C37509Hs4();
                c37509Hs4.A04 = AbstractC36436HSr.A0a();
                c37509Hs4.A00 = FbInjector.A00();
                c37509Hs4.A03 = ECG.A0F(66203);
                c37509Hs4.A02 = C271818c.A00(101072);
                c37509Hs4.A01 = K09.A00(c37509Hs4, 50);
                c37509Hs4.A05 = c45u.BBz();
                c37509Hs4.A08 = ImmutableList.m410of();
                c37509Hs4.A07 = ((C84443wC) C272118f.A01(68315)).A01();
                j7e = c37509Hs4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7e;
            case 782:
                return new C41571Jjn();
            case 783:
                return new C40610JLb();
            case 784:
                return new KB0();
            case 785:
                return new C44801xy();
            case 786:
                return new JDP();
            case 787:
                return new JDQ();
            case 788:
                return new C40723JPr();
            case 789:
                return new HTL(c45u, 21);
            case 790:
                return new HTL(c45u, 2);
            case 791:
                return new HTL(c45u, 409);
            case 792:
                return new HTL(c45u, 408);
            case 793:
                return new HTL(c45u, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
            case 794:
                return new HTL(c45u, 306);
            case 795:
                return new HTL(c45u, 401);
            case 796:
                return new HTL(c45u, 402);
            case 797:
                return new HTL(c45u, 404);
            case 798:
                return new HTL(c45u, 237);
            case 799:
                return new HTL(c45u, 25);
            case 800:
                return new HTL(c45u, 19);
            case 801:
                return new HTL(c45u, 212);
            case 802:
                return new HTL(c45u, 291);
            case 803:
                return new HTL(c45u, 272);
            case 804:
                return new HTL(c45u, 285);
            case 805:
                return new HTL(c45u, 390);
            case 806:
                return new HTL(c45u, 32);
            case 807:
                return new HTL(c45u, 282);
            case 808:
                return new HTL(c45u, 252);
            case 809:
                return new HTL(c45u, 297);
            case 810:
                return new HTL(c45u, 88);
            case 811:
                return new HTL(c45u, 405);
            case 812:
                return new HTL(c45u, 302);
            case 813:
                return C7E4.A00(obj);
            case 814:
                return new C41698Jm0();
            case 815:
                return new JPR();
            case 816:
                return new C125235ux();
            case 817:
                return new C145346qT();
            case 818:
                return new C40370JBn();
            case 819:
                return new C100904nT();
            case 820:
                return new C64T();
            case 821:
                Context contextA0C3 = AbstractC165647oU.A0C(obj);
                C40161J3a c40161J3a = new C40161J3a();
                c40161J3a.A00 = contextA0C3;
                c40161J3a.A01 = AbstractC165607oQ.A0L();
                c40248J6l = c40161J3a;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 822:
                return new C48300Mys();
            case 823:
                return new C40377JBu();
            case 824:
                return new C31R();
            case 825:
                Context contextA00 = FbInjector.A00();
                C28061Ce c28061Ce = C118655iP.A05;
                SharedPreferences sharedPreferences = contextA00.getSharedPreferences("papaya", 0);
                C118655iP c118655iP = new C118655iP();
                c118655iP.A00 = sharedPreferences;
                c118655iP.A02 = true;
                c40248J6l = c118655iP;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 826:
                FbUserSession fbUserSession = (FbUserSession) obj;
                C118655iP c118655iP2 = (C118655iP) AbstractC272018e.A06(115513);
                AbstractC272018e.A09(null, 49721);
                String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                File fileA01 = AbstractC10760Rg.A01("papaya_store_", str2, C118665iQ.A00(fbUserSession));
                File file = new File(C118665iQ.A00(fbUserSession), AbstractC10760Rg.A0k(C18N.A0v(C1CO.A08(), 36875743097324126L), "_", str2));
                if (!file.exists()) {
                    file.mkdirs();
                }
                String absolutePath = file.getAbsolutePath();
                String absolutePath2 = fileA01.getAbsolutePath();
                synchronized (c118655iP2) {
                    String strA01 = C118655iP.A04.A01();
                    SharedPreferences sharedPreferences2 = c118655iP2.A00;
                    String string = sharedPreferences2.getString(strA01, absolutePath2);
                    if (!TextUtils.equals(string, absolutePath)) {
                        if (string != null) {
                            File fileA0G = AnonymousClass001.A0G(string);
                            if (fileA0G.exists()) {
                                C0PT.A02(fileA0G);
                            }
                        }
                        sharedPreferences2.edit().putString(strA01, absolutePath).commit();
                    }
                }
                return file;
            case 827:
                FbUserSession fbUserSession2 = (FbUserSession) obj;
                C118655iP c118655iP3 = (C118655iP) AbstractC272018e.A09(null, 115513);
                AbstractC272018e.A09(null, 49721);
                File fileA012 = AbstractC10760Rg.A01(C18N.A0v(C1CO.A08(), 36875743097324126L), "_shared", C118665iQ.A00(fbUserSession2));
                if (!fileA012.exists()) {
                    fileA012.mkdirs();
                }
                File file2 = (File) C1C7.A03(null, fbUserSession2, 115514);
                String absolutePath3 = fileA012.getAbsolutePath();
                String absolutePath4 = file2.getAbsolutePath();
                synchronized (c118655iP3) {
                    String strA012 = C118655iP.A05.A01();
                    SharedPreferences sharedPreferences3 = c118655iP3.A00;
                    String string2 = sharedPreferences3.getString(strA012, null);
                    if (!TextUtils.equals(string2, absolutePath3)) {
                        if (string2 != null) {
                            File fileA0G2 = AnonymousClass001.A0G(string2);
                            if (fileA0G2.exists()) {
                                C0PT.A02(fileA0G2);
                            }
                        }
                        String string3 = sharedPreferences3.getString(C118655iP.A04.A01(), absolutePath4);
                        if (string3 != null) {
                            File fileA0G3 = AnonymousClass001.A0G(string3);
                            if (fileA0G3.exists()) {
                                C0PT.A02(fileA0G3);
                            }
                        }
                        sharedPreferences3.edit().putString(strA012, absolutePath3).commit();
                    }
                }
                return fileA012;
            case 828:
                return new C41847JqS();
            case 829:
                return new C41113JcM();
            case 830:
                return C59155TjJ.A00();
            case 831:
                return C48100Mth.A00(c45u);
            case 832:
                return C48312Mz6.A00(c45u);
            case 833:
                C40890JWt c40890JWt2 = new C40890JWt();
                Context contextA032 = ECH.A03();
                Resources resources = contextA032.getResources();
                c40890JWt2.A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
                Context applicationContext = contextA032.getApplicationContext();
                AbstractC41948JsI.A02 = applicationContext;
                AbstractC41948JsI.A00 = AbstractC36438HSt.A05(applicationContext);
                c40890JWt2.A04 = AbstractC41948JsI.A01(C01892.tracking_location);
                c40890JWt2.A03 = AbstractC41948JsI.A01(C01892.msgr_map_pin);
                c40890JWt2.A00 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
                c40890JWt = c40890JWt2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40890JWt;
            case 834:
                return new C38759IXw();
            case 835:
                return new C40413JDi();
            case 836:
                C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
                J3C j3c = new J3C();
                j3c.A00 = c1AeA0D;
                j3c.A01 = C273518x.A00(67424);
                c40248J6l = j3c;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 837:
                return new C41175JdP();
            case 838:
                return new JBY();
            case 839:
                return new C42335K3o();
            case 840:
                return new JFL();
            case 841:
                FbUserSession fbUserSession3 = (FbUserSession) obj;
                C42504KAc c42504KAc3 = new C42504KAc();
                C119495kE c119495kEALp = ((InterfaceC162377id) C1C7.A04(fbUserSession3, 114744)).ALp();
                C18P.A1I(fbUserSession3, c119495kEALp);
                C42505KAd c42505KAd = new C42505KAd();
                c42505KAd.A00 = fbUserSession3;
                c42505KAd.A02 = c42504KAc3;
                c42505KAd.A01 = new C119525kH(new KAR(), c119495kEALp);
                c42505KAd.A04 = new ConcurrentHashMap();
                c42505KAd.A03 = new ConcurrentHashMap();
                i3 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c42504KAc3.A00 = c42505KAd;
                c42504KAc = c42504KAc3;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                return c42504KAc;
            case 842:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                if (J1O.A00 == null) {
                    J1O.A00 = (C30301Nb) C272118f.A01(67424);
                }
                return C1C7.A03(null, anonymousClass473, 82897);
            case 843:
                return new C4UV();
            case 844:
                return new C78873lZ();
            case 845:
                TelephonyManager telephonyManager = (TelephonyManager) C28231Dh.A01(ECH.A03(), 131203);
                String simCountryIso = telephonyManager.getSimCountryIso();
                if (AbstractC29281Ij.A0A(simCountryIso)) {
                    simCountryIso = telephonyManager.getNetworkCountryIso();
                }
                if (!AbstractC29281Ij.A0A(simCountryIso)) {
                    return simCountryIso.toUpperCase(Locale.US);
                }
                C18960nH.A03(C40375JBs.class, "No ISO country code detected!");
                return "";
            case 846:
                return C272118f.A01(49167);
            case 847:
                return new C37876HzS();
            case 848:
                return new JSC();
            case 849:
                return new C41996JtR();
            case 850:
                return new TIK();
            case 851:
                return new C40480JFz();
            case 852:
                return new C41848JqT();
            case 853:
                FbUserSession fbUserSessionA0A2 = AbstractC93764aE.A0A(obj);
                C40173J3m c40173J3m = new C40173J3m();
                c40173J3m.A00 = fbUserSessionA0A2;
                c40173J3m.A01 = AbstractC29061Hl.A02(fbUserSessionA0A2, 65699);
                c40248J6l = c40173J3m;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 854:
                FbUserSession fbUserSessionA0A3 = AbstractC93764aE.A0A(obj);
                J2W j2w = new J2W();
                j2w.A00 = fbUserSessionA0A3;
                c40248J6l = j2w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 855:
                FbUserSession fbUserSessionA0A4 = AbstractC93764aE.A0A(obj);
                J3n j3n = new J3n();
                j3n.A00 = fbUserSessionA0A4;
                j3n.A01 = AbstractC29061Hl.A02(fbUserSessionA0A4, 65699);
                c40248J6l = j3n;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 856:
                return new C48262MyE();
            case 857:
                return new C23Q((FbUserSession) obj);
            case 858:
                return new C52882Xj();
            case 859:
                return new JBZ();
            case 860:
                return new JG0();
            case 861:
                return new C36848HeJ();
            case 862:
                return new JQY();
            case 863:
                return new C40742JQl();
            case 864:
                return new C41710JmF();
            case 865:
                return new CPD();
            case 866:
                return new BizAppHideTitleBarComponentHelper();
            case 867:
                return new C141816kF();
            case 868:
                FbUserSession fbUserSessionA0A5 = AbstractC93764aE.A0A(obj);
                J7T j7t = new J7T();
                j7t.A00 = fbUserSessionA0A5;
                j7t.A01 = C273318u.A00(115555);
                j7t.A02 = C273318u.A00(115578);
                j7t.A03 = new AtomicReference(null);
                j7e = j7t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7e;
            case 869:
                FbUserSession fbUserSessionA0A6 = AbstractC93764aE.A0A(obj);
                C41700Jm2 c41700Jm2 = new C41700Jm2();
                c41700Jm2.A00 = fbUserSessionA0A6;
                c41700Jm2.A04 = C273318u.A00(115555);
                c41700Jm2.A05 = AbstractC93754aD.A0Q(100758);
                c41700Jm2.A06 = AbstractC93754aD.A0Q(115559);
                c41700Jm2.A07 = AbstractC93744aC.A10();
                c41700Jm2.A01 = C41700Jm2.A09;
                c41700Jm2.A08 = AnonymousClass016.A01(new C50366OOc(c41700Jm2, 11));
                j7e = c41700Jm2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7e;
            case 870:
                FbUserSession fbUserSessionA0A7 = AbstractC93764aE.A0A(obj);
                C40233J5w c40233J5w = new C40233J5w();
                c40233J5w.A00 = fbUserSessionA0A7;
                c40233J5w.A04 = C273318u.A00(115555);
                c40233J5w.A03 = AbstractC93754aD.A0Q(100758);
                c40233J5w.A06 = C273318u.A00(115579);
                c40233J5w.A05 = AbstractC29061Hl.A02(fbUserSessionA0A7, 115556);
                c40233J5w.A01 = new C34200GCd("", 0.0f, 0.0f, 4);
                ((JTG) C273418w.A0D(c40233J5w.A06)).A00 = new HV6(c40233J5w, 2);
                c42504KAc2 = c40233J5w;
                i3 = 0;
                c42504KAc = c42504KAc2;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                return c42504KAc;
            case 871:
                C1Ae c1AeA0D2 = AbstractC93764aE.A0D(c45u);
                C200959g8 c200959g8 = new C200959g8();
                c200959g8.A00 = c1AeA0D2;
                c200959g8.A01 = AbstractC165647oU.A0L(c1AeA0D2, 99300);
                c40248J6l = c200959g8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 872:
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) obj;
                C24750yX.A0G(anonymousClass4732, 1);
                C40979Ja9 c40979Ja9 = new C40979Ja9();
                c40979Ja9.A02 = C273318u.A00(115555);
                c40979Ja9.A05 = AbstractC29061Hl.A02(anonymousClass4732, 115556);
                c40979Ja9.A00 = AbstractC29061Hl.A02(anonymousClass4732, 67685);
                c40979Ja9.A01 = AbstractC29061Hl.A02(anonymousClass4732, 82543);
                c40979Ja9.A06 = AbstractC29061Hl.A02(anonymousClass4732, 115558);
                c40979Ja9.A09 = AnonymousClass001.A0x();
                c40979Ja9.A07 = new ConcurrentHashMap();
                c40979Ja9.A04 = AbstractC29061Hl.A02(anonymousClass4732, 115557);
                c40979Ja9.A03 = AbstractC29061Hl.A02(anonymousClass4732, 115567);
                C40233J5w c40233J5w2 = (C40233J5w) C273418w.A0D(c40979Ja9.A06);
                C118805ie c118805ie = c40233J5w2.A02;
                if (c118805ie != null) {
                    c118805ie.A00();
                }
                MsgrAvatarStickerDataSource msgrAvatarStickerDataSource = (MsgrAvatarStickerDataSource) C273418w.A0D(c40233J5w2.A03);
                FbUserSession fbUserSession4 = c40233J5w2.A00;
                C34200GCd c34200GCd = c40233J5w2.A01;
                C273418w.A0G(c40233J5w2.A04);
                boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSession4, 0), 36317483246957137L);
                C40598JKp c40598JKp = new C40598JKp(c40233J5w2);
                C24750yX.A0G(c34200GCd, 1);
                LAK lak = (LAK) C1C7.A03(msgrAvatarStickerDataSource.A00.A00.A00, fbUserSession4, 131277);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((FbUserSessionImpl) fbUserSession4).A02, "user_id"), graphQlQueryParamSetA0U, "input");
                graphQlQueryParamSetA0U.A05(AbstractC22351AkC.A00(78), Integer.valueOf(JC6.A00((Resources) C273418w.A0D(msgrAvatarStickerDataSource.A03), (C113595Um) C273418w.A0D(msgrAvatarStickerDataSource.A04), 4.0f, 0.0f, c34200GCd.A02)));
                graphQlQueryParamSetA0U.A04(ECE.A00(518), Boolean.valueOf(zA1X));
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C85253y2(C30694EaT.class, ECE.A00(255), ECE.A00(422), -2130321579, 2970785274L, 2970785274L));
                C24750yX.A0F(c84793wtA0F);
                c40233J5w2.A02 = lak.A00(c84793wtA0F, K92.A00, new KJI(msgrAvatarStickerDataSource, c40598JKp, 2));
                AbstractC42681u7.A02(null, null, new C22672ApY(c40979Ja9, null, 0), AbstractC93754aD.A10(), 3);
                ((J7T) C273418w.A0D(c40979Ja9.A05)).A04 = new HV6(c40979Ja9, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40979Ja9;
            case 873:
                J45 j45 = new J45();
                j45.A02 = AbstractC165607oQ.A0P();
                c40248J6l = j45;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 874:
                Context contextA0C4 = AbstractC165647oU.A0C(obj);
                C42028Ju8 c42028Ju8 = new C42028Ju8();
                c42028Ju8.A00 = contextA0C4;
                c42028Ju8.A01 = new AvatarScubaLoggerParams(XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN);
                c42028Ju8.A05 = AbstractC93734aB.A0X();
                c42028Ju8.A03 = C27791Ba.A00(contextA0C4, 115561);
                c42028Ju8.A02 = (C41600JkG) C41600JkG.A02.getValue();
                c42028Ju8.A04 = AbstractC93734aB.A0d();
                j7e = c42028Ju8;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j7e;
            case 875:
                return new C48160Muu();
            case 876:
                Context contextA0C5 = AbstractC165647oU.A0C(obj);
                C40151J2p c40151J2p = new C40151J2p();
                c40151J2p.A00 = contextA0C5;
                c40151J2p.A01 = C27791Ba.A00(contextA0C5, 115562);
                c40248J6l = c40151J2p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 877:
                Context contextA0C6 = AbstractC165647oU.A0C(obj);
                J2r j2r = new J2r();
                j2r.A00 = contextA0C6;
                j2r.A01 = C27791Ba.A00(contextA0C6, 115562);
                c40248J6l = j2r;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 878:
                Context contextA0C7 = AbstractC165647oU.A0C(obj);
                C40152J2q c40152J2q = new C40152J2q();
                c40152J2q.A00 = contextA0C7;
                c40152J2q.A01 = C27791Ba.A00(contextA0C7, 115562);
                c40248J6l = c40152J2q;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 879:
                AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
                C41790Jnc c41790Jnc = new C41790Jnc();
                c41790Jnc.A01 = AbstractC165607oQ.A0L();
                c41790Jnc.A00 = AbstractC29061Hl.A02(anonymousClass473A0V, 67685);
                c41790Jnc.A03 = new ConcurrentHashMap();
                c41790Jnc.A02 = AbstractC165607oQ.A1B();
                c40248J6l = c41790Jnc;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 880:
                AnonymousClass473 anonymousClass473A0V2 = AbstractC165647oU.A0V(obj);
                JXy jXy = new JXy();
                jXy.A01 = AbstractC165607oQ.A0L();
                jXy.A00 = AbstractC29061Hl.A02(anonymousClass473A0V2, 67685);
                jXy.A02 = AbstractC165607oQ.A1B();
                c40248J6l = jXy;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 881:
                FbUserSession fbUserSessionA0A8 = AbstractC93764aE.A0A(obj);
                J68 j68 = new J68();
                j68.A00 = fbUserSessionA0A8;
                j68.A01 = C273318u.A00(115570);
                j68.A05 = C273318u.A00(115572);
                j68.A04 = C273518x.A00(115606);
                j68.A02 = C273518x.A00(115608);
                j68.A03 = C273518x.A00(115563);
                j68.A07 = AbstractC165607oQ.A1B();
                AbstractC29061Hl.A02(fbUserSessionA0A8, 115571);
                j68.A06 = C18P.A0i();
                c40248J6l = j68;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 882:
                return new C40973Ja3();
            case 883:
                return new JC4();
            case 884:
                return new JXZ();
            case 885:
                return new C40593JKj();
            case 886:
                return new JC3();
            case 887:
                return new JC5();
            case 888:
                return new C40594JKk();
            case 889:
                return new C40595JKl();
            case 890:
                return new C41009Jag();
            case 891:
                return new JTG();
            case 892:
                return new C37490Hrl();
            case 893:
                return new JRL();
            case 894:
                return new C207319sg();
            case 895:
                FbUserSession fbUserSessionA0A9 = AbstractC93764aE.A0A(obj);
                C40988JaI c40988JaI = new C40988JaI();
                c40988JaI.A00 = fbUserSessionA0A9;
                c40988JaI.A03 = C273318u.A00(115570);
                c40988JaI.A02 = C273318u.A00(115574);
                c40988JaI.A01 = AbstractC29061Hl.A02(fbUserSessionA0A9, 67685);
                c40988JaI.A05 = AbstractC165607oQ.A1B();
                c40988JaI.A04 = C18O.A0e();
                c40248J6l = c40988JaI;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 896:
                FbUserSession fbUserSessionA0A10 = AbstractC93764aE.A0A(obj);
                C41792Jnf c41792Jnf = new C41792Jnf();
                c41792Jnf.A00 = fbUserSessionA0A10;
                c41792Jnf.A05 = C273318u.A00(115576);
                c41792Jnf.A04 = C273318u.A00(115575);
                c41792Jnf.A01 = C273518x.A00(115599);
                c41792Jnf.A02 = C273518x.A00(115600);
                c41792Jnf.A06 = C273318u.A00(69268);
                c41792Jnf.A03 = AbstractC29061Hl.A02(fbUserSessionA0A10, 67685);
                c41792Jnf.A08 = AnonymousClass001.A0x();
                c41792Jnf.A07 = C18O.A0e();
                c40248J6l = c41792Jnf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 897:
                return new C41954JsP();
            case 898:
                return new C41864Jqk();
            case 899:
                return new C41576Jjs();
            case 900:
                return AbstractC36435HSq.A0s(145).A1R(FbInjector.A00().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900b7));
            case 901:
                return new C40734JQd();
            case 902:
                J5L j5l = new J5L();
                j5l.A01 = (JS6) AbstractC272018e.A05(115592);
                j5l.A03 = (ScheduledExecutorService) C272118f.A01(16426);
                j5l.A02 = Collections.newSetFromMap(new WeakHashMap());
                j5l.A00 = (Context) obj;
                c40248J6l = j5l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 903:
                return new C37529HsO();
            case 904:
                return new JS6();
            case 905:
                C42361K4p c42361K4p = new C42361K4p();
                c42361K4p.A00 = CallerContext.A06(C42361K4p.class);
                c42361K4p.A03 = ECG.A0F(65947);
                c42361K4p.A04 = ECK.A0N();
                c42361K4p.A05 = c45u.BBz();
                c40248J6l = c42361K4p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 906:
                FbUserSession fbUserSessionA0A11 = AbstractC93764aE.A0A(obj);
                C41620Jka c41620Jka = new C41620Jka();
                c41620Jka.A00 = fbUserSessionA0A11;
                c41620Jka.A03 = "";
                c41620Jka.A01 = C273318u.A00(69205);
                c41620Jka.A02 = C273318u.A00(69152);
                c41620Jka.A04 = AbstractC165607oQ.A1B();
                c40248J6l = c41620Jka;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 907:
                FbUserSession fbUserSessionA0A12 = AbstractC93764aE.A0A(obj);
                JZB jzb = new JZB();
                jzb.A00 = fbUserSessionA0A12;
                jzb.A02 = AbstractC29061Hl.A02(fbUserSessionA0A12, 115584);
                jzb.A01 = C273318u.A00(69267);
                jzb.A03 = AbstractC29061Hl.A02(fbUserSessionA0A12, 115594);
                c40248J6l = jzb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 908:
                FbUserSession fbUserSessionA0A13 = AbstractC93764aE.A0A(obj);
                C40226J5p c40226J5p = new C40226J5p();
                c40226J5p.A01 = fbUserSessionA0A13;
                c40226J5p.A02 = C273318u.A00(83238);
                c40226J5p.A03 = AbstractC165607oQ.A0P();
                c40226J5p.A05 = ECI.A19();
                c40248J6l = c40226J5p;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 909:
                return new C37834HyT();
            case 910:
                return new C147596uV((FbUserSession) obj);
            case 911:
                return new C209329xN();
            case 912:
                return new C1719780x();
            case 913:
                return new C41101JcA();
            case 914:
                return new C143486nD((FbUserSession) obj);
            case 915:
                return new C41186Jda();
            case 916:
                return BPX.A00(obj);
            case 917:
                return BPX.A01(c45u);
            case 918:
                return new D90();
            case 919:
                return new JPY();
            case 920:
                return new C41604JkK();
            case 921:
                C46753MOh c46753MOh = new C46753MOh();
                c46753MOh.A00 = AbstractC165607oQ.A0L();
                c40248J6l = c46753MOh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 922:
                return new C40592JKi();
            case 923:
                return new C85863zD();
            case 924:
                Context context = (Context) obj;
                C24750yX.A0G(context, 1);
                C41681Jlg c41681Jlg = new C41681Jlg();
                c41681Jlg.A00 = context;
                C36857HeS c36857HeS = new C36857HeS(c41681Jlg, 1);
                c41681Jlg.A02 = c36857HeS;
                JSS jss = new JSS();
                jss.A00 = context;
                jss.A03 = c36857HeS;
                jss.A01 = AnonymousClass001.A09();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41681Jlg.A01 = jss;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41681Jlg;
            case 925:
                C1Ae c1AeA0D3 = AbstractC93764aE.A0D(c45u);
                NNI nni = new NNI();
                nni.A00 = c1AeA0D3;
                nni.A04 = C273518x.A00(16683);
                nni.A05 = C18N.A0L();
                InterfaceC76673fl interfaceC76673fl = c1AeA0D3.A00.A00;
                nni.A03 = C273318u.A03(interfaceC76673fl, 115616);
                nni.A0B = ECG.A0M();
                nni.A0A = AbstractC165607oQ.A0L();
                nni.A07 = C273318u.A03(interfaceC76673fl, 131282);
                nni.A02 = C273318u.A03(interfaceC76673fl, 135);
                nni.A01 = C273318u.A03(interfaceC76673fl, 114784);
                nni.A06 = C273318u.A03(interfaceC76673fl, 67863);
                nni.A0C = C273518x.A00(16407);
                nni.A0E = AnonymousClass001.A0t();
                nni.A09 = C273318u.A03(interfaceC76673fl, 131822);
                nni.A08 = C273318u.A03(interfaceC76673fl, 82644);
                c40248J6l = nni;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 926:
                Context contextA0C8 = AbstractC165647oU.A0C(obj);
                JXA jxa = new JXA();
                jxa.A00 = contextA0C8;
                jxa.A01 = AnonymousClass001.A09();
                jxa.A05 = AbstractC165607oQ.A0L();
                jxa.A02 = C27791Ba.A00(contextA0C8, 115612);
                jxa.A04 = ECG.A0M();
                jxa.A03 = C273318u.A00(115611);
                c40248J6l = jxa;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 927:
                K55 k55 = new K55();
                C271918d c271918dA0W = ECF.A0W(null, 66026);
                k55.A02 = c271918dA0W;
                k55.A05 = C271818c.A00(65777);
                k55.A01 = ECF.A0W(null, 115421);
                k55.A03 = C271818c.A00(16661);
                k55.A00 = C271818c.A00(67365);
                k55.A06 = c45u.BBz();
                k55.A04 = ECF.A0U((Context) c271918dA0W.get(), 49242);
                c40890JWt = k55;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40890JWt;
            case 928:
                return new C41796Jnj();
            case 929:
                return new C41599JkF();
            case 930:
                return new C41596JkC(0);
            case 931:
                return new N6U();
            case 932:
                return new C57442hm();
            case 933:
                return new C41597JkD();
            case 934:
                return new N24();
            case 935:
                FbUserSession fbUserSessionA0A14 = AbstractC93764aE.A0A(obj);
                J3B j3b = new J3B();
                j3b.A00 = fbUserSessionA0A14;
                j3b.A01 = (CWX) C1C7.A05(fbUserSessionA0A14, 131895);
                c40248J6l = j3b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 936:
                FbUserSession fbUserSessionA0A15 = AbstractC93764aE.A0A(obj);
                J3A j3a = new J3A();
                j3a.A00 = fbUserSessionA0A15;
                j3a.A01 = (J3B) C1C7.A05(fbUserSessionA0A15, 115623);
                c40248J6l = j3a;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 937:
                return new C27071CoO();
            case 938:
                return IEL.A00(obj);
            case 939:
                return new JL3();
            case 940:
                return new JVK();
            case 941:
                return new C3JB();
            case 942:
                return new C41588Jk4();
            case 943:
                return new C3Q0();
            case 944:
                return new JNn();
            case 945:
                return new JEW();
            case 946:
                return new C119205jg();
            case 947:
                c40248J6l = new C40248J6l();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 948:
                return new JQU();
            case 949:
                Context contextA0C9 = AbstractC165647oU.A0C(obj);
                C40340JAj c40340JAj = new C40340JAj();
                c40340JAj.A00 = contextA0C9;
                c40340JAj.A03 = C273318u.A01(contextA0C9, 114841);
                c40340JAj.A05 = AbstractC165607oQ.A0K();
                c40340JAj.A04 = C27791Ba.A00(contextA0C9, 114764);
                c40340JAj.A06 = C273518x.A00(81950);
                c40248J6l = c40340JAj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 950:
                return new KBO();
            case 951:
                return new K66();
            case 952:
                return new JF7();
            case 953:
                return new JF6();
            case 954:
                Context contextA0C10 = AbstractC165647oU.A0C(obj);
                C41679Jle c41679Jle = new C41679Jle();
                c41679Jle.A00 = contextA0C10;
                c41679Jle.A02 = (NP2) C28231Dh.A01(contextA0C10, 132782);
                c41679Jle.A01 = C273518x.A00(131136);
                c40248J6l = c41679Jle;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 955:
                Context contextA0C11 = AbstractC165647oU.A0C(obj);
                MX1 mx1 = new MX1();
                mx1.A01 = C27791Ba.A00(contextA0C11, 132782);
                mx1.A00 = C273518x.A00(131136);
                c40248J6l = mx1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 956:
                return new C41843JqO();
            case 957:
                return new JWA();
            case 958:
                return new C40898JXb();
            case 959:
                J6N j6n = new J6N();
                j6n.A02 = ECF.A0W(null, 66026);
                j6n.A03 = c45u.BBz();
                ExecutorService executorService = (ExecutorService) C272118f.A01(16421);
                C41174JdO c41174JdO = (C41174JdO) AbstractC272018e.A09(null, 115129);
                C40898JXb c40898JXb = (C40898JXb) AbstractC272018e.A09(null, 115646);
                C0Js c0Js = (C0Js) C272118f.A01(65750);
                j6n.A08 = executorService;
                j6n.A04 = c41174JdO;
                j6n.A05 = c40898JXb;
                j6n.A00 = c0Js;
                c42504KAc2 = j6n;
                i3 = 0;
                c42504KAc = c42504KAc2;
                C$StoreFenceHelper.DUMMY_VOLATILE = i3;
                return c42504KAc;
            case AppLinksTransportProvider.DATAX_OUTGOING_MTU /* 960 */:
                return new KB8();
            case 961:
                return new KB9();
            case 962:
                return new KBA();
            case 963:
                J20 j20 = new J20();
                j20.A00 = ECH.A03();
                c40248J6l = j20;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40248J6l;
            case 964:
                return new C40974Ja4();
            case 965:
                return new C34351GJl();
            case 966:
                return new KIK();
            case 967:
                return new JU4();
            case 968:
                return new JKI();
            case 969:
                return new HYX((FbUserSession) obj);
            case 970:
                return new LBW();
            case 971:
                return new C36727HcF();
            default:
                throw new RuntimeException(AnonymousClass000.A00(5).concat(String.valueOf(i)));
        }
    }

    public static Object A07(Object obj, C45U c45u, int i, int i2) {
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C41705Jm8();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C41567Jjj();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new JKF();
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new C48305Myy();
            case 52:
                return new C4UO();
            case 58:
                return new C40744JQn();
            case 60:
                return new MontageInspirationAppSwitchLauncherImpl();
            case 97:
                return new JE3();
            case 98:
                return AbstractC272018e.A05(114785);
            case 99:
                return new C41094Jc3();
            case 100:
                return new C41718JmO();
            case 101:
                return new JOS();
            case 102:
                return new C3L7();
            case 103:
                return new RAK();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return new QXP();
            case 105:
                return new C40693JOk();
            case 106:
                return new C42346K3z();
            case 107:
                return new C41685Jlm();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
                MontageFriendsTabMomentsBackgroundCoordinator montageFriendsTabMomentsBackgroundCoordinator = new MontageFriendsTabMomentsBackgroundCoordinator();
                montageFriendsTabMomentsBackgroundCoordinator.A01 = fbUserSessionA0A;
                AbstractC29061Hl.A02(fbUserSessionA0A, 82701);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return montageFriendsTabMomentsBackgroundCoordinator;
            case 109:
                return new JEJ();
            case 110:
                return new C36508HWj();
            case 111:
                return new C40429JDy();
            case 112:
                return new C37517HsC();
            case 113:
                return new C37516HsB();
            case 114:
                C37528HsN c37528HsN = new C37528HsN();
                c37528HsN.A01 = C273518x.A00(100729);
                c37528HsN.A02 = AbstractC22354AkF.A0D();
                c37528HsN.A05 = C273318u.A00(100774);
                c37528HsN.A00 = FbInjector.A00();
                c37528HsN.A04 = AbstractC165607oQ.A0M();
                c37528HsN.A03 = AbstractC165607oQ.A0O();
                c37528HsN.A07 = AnonymousClass001.A0u(20);
                c37528HsN.A08 = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37528HsN;
            case 115:
                return new C37491Hrm();
            case 116:
                return new C42528KBa();
            case 117:
                return new C40430JDz();
            case 118:
                return new JNO();
            case 119:
                return new KBZ();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return new C41951JsL();
            case 121:
                J3P j3p = new J3P();
                j3p.A01 = (JWD) AbstractC272018e.A06(101325);
                j3p.A00 = c45u.BBz();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j3p;
            case 122:
                return new JED();
            case 123:
                return new ViewOnTouchListenerC37125Hiw();
            case 124:
                return new JEC();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return new JEA();
            case 126:
                return new JE9();
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return AbstractC272018e.A05(114810);
            case 128:
                return new JEB();
            case 129:
                return new JVG();
            case 130:
                return AbstractC272018e.A05(114817);
            case 131:
                return new C41690Jlr();
            case 132:
                C37505Hs0 c37505Hs0 = new C37505Hs0();
                c37505Hs0.A00 = (FbUserSession) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c37505Hs0;
            case 133:
                return new JE1();
            case 134:
                return new JE2();
            case 135:
                return new CrossProfileIncomingCallNotificationIntentHandler();
            case 136:
                return new C41594JkA();
            default:
                return A03(i, i2, c45u, obj);
        }
    }
}
