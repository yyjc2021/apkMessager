package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Vibrator;
import android.telephony.PhoneStateListener;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media.AudioAttributesCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.crypto.gen.CryptoParticipantIdentity;
import com.facebook.rsys.crypto.gen.ParticipantIdentityInfo;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContext;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.activities.CallPermissionsActivity;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.rtc.interfaces.WebrtcUiHandlerListenerParams;
import com.facebook.rtc.launch.model.CollisionContext;
import com.facebook.rtc.plugins.calllifecycle.callaudio.CallAudioCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.expression.RtcExpressionCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.fetchthreadmodel.FetchThreadModelCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.moderatorcontrols.ModeratorControlsCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.preinflation.PreinflationCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.rsys.RsysCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.voicemail.VoicemailCallLifecycle;
import com.facebook.rtc.receivers.RtcDeviceStateBroadcastReceiver;
import com.facebook.rtcactivity.interfaces.DataSender;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.facebook.webrtc.models.FbWebrtcDataMessageHeader;
import com.facebook.webrtc.models.FbWebrtcGenericDataMessage;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.nio.charset.Charset;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import p000X.AbstractC63092tJ;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.C8BY;
import p000X.InterfaceC21888Ac7;
import p000X.InterfaceC75773db;
import redex.C$StoreFenceHelper;

/* renamed from: X.8BY */
/* loaded from: classes5.dex */
public final class C8BY implements InterfaceC22092Afa, DataSender, C4H3 {
    public static final Integer A1p = C0RG.A01;
    public long A00;
    public PhoneStateListener A01;
    public Pair A02;
    public C4EB A03;
    public C4EB A04;
    public C176318La A05;
    public InterfaceC186898qn A06;
    public AbstractC191318zU A07;
    public InterfaceC22021AeJ A08;
    public C4H8 A09;
    public InterfaceC22240AiK A0A;
    public List A0B;
    public ScheduledFuture A0C;
    public ScheduledFuture A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public C8Lf A0K;
    public final Application.ActivityLifecycleCallbacks A0L;
    public final Context A0M;
    public final Pair A0N;
    public final FbUserSession A0O;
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
    public final C0M4 A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final C273418w A0g;
    public final C273418w A0h;
    public final C273418w A0i;
    public final C273418w A0j;
    public final C273418w A0k;
    public final C273418w A0l;
    public final C273418w A0m;
    public final C273418w A0n;
    public final C273418w A0o;
    public final C273418w A0p;
    public final C273418w A0q;
    public final C273418w A0r;
    public final C273418w A0s;
    public final C273418w A0t;
    public final C273418w A0u;
    public final C273418w A0v;
    public final C273418w A0w;
    public final C273418w A0x;
    public final C273418w A0y;
    public final C273418w A0z;
    public final C273418w A10;
    public final C273418w A11;
    public final C273418w A12;
    public final C273418w A13;
    public final C273418w A14;
    public final C273418w A15;
    public final C273418w A16;
    public final C273418w A17;
    public final C273418w A18;
    public final C273418w A19;
    public final C273418w A1A;
    public final C273418w A1B;
    public final C273418w A1C;
    public final C273418w A1D;
    public final C273418w A1E;
    public final C273418w A1F;
    public final C273418w A1G;
    public final C273418w A1H;
    public final C273418w A1I;
    public final C273418w A1J;
    public final C273418w A1K;
    public final C273418w A1L;
    public final C273418w A1M;
    public final C273418w A1N;
    public final C273418w A1O;
    public final C273418w A1P;
    public final C273418w A1Q;
    public final InterfaceC22288Aj8 A1R;
    public final InterfaceC22017AeF A1S;
    public final C8CC A1T;
    public final C8BZ A1U;
    public final C174138Be A1V;
    public final C40531pn A1W;
    public final InterfaceC88954Cv A1X;
    public final RtcDeviceStateBroadcastReceiver A1Y;
    public final Runnable A1Z;
    public final Runnable A1a;
    public final Set A1b;
    public final AtomicInteger A1c;
    public final FbUserSession A1d;
    public final C0M4 A1e;
    public final C0M4 A1f;
    public final C0M4 A1g;
    public final C0M4 A1h;
    public final C0M4 A1i;
    public final C0M4 A1j;
    public final C273418w A1k;
    public final C273418w A1l;
    public final C174108Ba A1m;
    public final Runnable A1n;
    public final Runnable A1o;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.8Ba, X.AeG] */
    public C8BY(FbUserSession fbUserSession) {
        InterfaceC186898qn interfaceC186898qnA00;
        C4AN c4an;
        C24750yX.A0G(fbUserSession, 1);
        this.A1d = fbUserSession;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A0M = contextA00;
        this.A0l = C27791Ba.A00(contextA00, 65621);
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        this.A1A = C273318u.A01(contextA002, 66373);
        this.A0k = C273518x.A00(66450);
        this.A1E = C273518x.A00(67281);
        this.A1S = new C191288zR(this, 2);
        this.A1N = C273518x.A00(16399);
        this.A0r = C273318u.A00(66461);
        this.A0e = C273518x.A00(148438);
        this.A0t = C273518x.A00(98454);
        this.A0i = C273518x.A00(65681);
        Context contextA003 = FbInjector.A00();
        C24750yX.A0C(contextA003);
        this.A0j = C273318u.A01(contextA003, 66403);
        this.A0n = C273518x.A00(131140);
        this.A0u = C27791Ba.A00(contextA00, 65619);
        this.A0o = C273518x.A00(65727);
        this.A0q = C273518x.A00(65663);
        this.A1M = C273318u.A00(16396);
        this.A0s = C273518x.A00(68440);
        this.A15 = C273518x.A00(68449);
        this.A12 = C273518x.A00(65751);
        this.A19 = C273518x.A00(32776);
        this.A1B = C273518x.A00(66502);
        this.A1k = C273518x.A00(66371);
        this.A17 = C273318u.A00(67572);
        C40531pn c40531pn = (C40531pn) C1C7.A02(null, fbUserSession, 65715);
        this.A1W = c40531pn;
        this.A0v = C273518x.A00(66262);
        this.A1C = C273318u.A00(66513);
        Context contextA004 = FbInjector.A00();
        C24750yX.A0C(contextA004);
        this.A1b = C273318u.A08(contextA004, 217);
        Context contextA005 = FbInjector.A00();
        C24750yX.A0C(contextA005);
        this.A1D = C273318u.A01(contextA005, 65804);
        this.A16 = C273518x.A00(66457);
        this.A1F = C273518x.A00(66506);
        this.A1G = C273518x.A00(65777);
        this.A1H = C273518x.A00(3);
        this.A1K = C273518x.A00(131193);
        this.A0m = C273518x.A00(82058);
        this.A1O = C27791Ba.A00(contextA00, 131261);
        Context contextA006 = FbInjector.A00();
        C24750yX.A0C(contextA006);
        this.A1P = C273318u.A01(contextA006, 66264);
        this.A14 = C273518x.A00(100382);
        this.A1L = C273318u.A00(66518);
        this.A0g = C273318u.A00(482);
        Context contextA007 = FbInjector.A00();
        C24750yX.A0C(contextA007);
        this.A18 = C273318u.A01(contextA007, 66979);
        this.A0f = C273518x.A00(66335);
        this.A0x = C273518x.A00(67796);
        this.A0h = C273318u.A00(226);
        this.A1Q = C27791Ba.A00(contextA00, 131208);
        this.A0p = C273318u.A00(98420);
        C8BZ c8bz = new C8BZ();
        this.A1U = c8bz;
        this.A1J = C273518x.A00(66853);
        this.A0w = C273518x.A00(66918);
        this.A0y = C273518x.A00(66919);
        this.A0z = C273518x.A00(67347);
        this.A10 = C273518x.A00(67348);
        this.A11 = C273518x.A00(66920);
        this.A13 = C273518x.A00(67814);
        this.A1l = C273318u.A00(66519);
        this.A1I = C273318u.A00(16442);
        this.A0O = fbUserSession;
        this.A1c = new AtomicInteger(0);
        ?? r4 = new InterfaceC22018AeG() { // from class: X.8Ba
            public final C273418w A00 = C273518x.A00(66371);

            @Override // p000X.InterfaceC22018AeG
            public void CwT(C8C9 c8c9) {
                AudioDeviceApi audioDeviceApiAZz;
                if (c8c9 != null) {
                    AbstractC272018e.A05(66462);
                    C8MU c8mu = ((C8RG) C272118f.A01(66667)).A00;
                    if (c8mu == null || (audioDeviceApiAZz = c8mu.A02.AZz()) == null) {
                        return;
                    }
                    audioDeviceApiAZz.setAudioOutputRoute(C8N8.A00(c8c9));
                    C176398Lm c176398Lm = (C176398Lm) this.A00.A00.get();
                    synchronized (c176398Lm) {
                        c176398Lm.A03.AMZ("RtcAudioHandler", "Audio output route changed to %s", c8c9.toString());
                        ((AbstractC191438zg) c176398Lm.A06).A00 = c8c9;
                    }
                }
            }
        };
        this.A1m = r4;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A0B = immutableListM410of;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.rtc.fbwebrtc.messenger.MessengerWebrtcUiHandler$activityLifecycleCallbacks$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                C24750yX.A0G(activity, 0);
                if (!((activity instanceof InterfaceC75773db) && ((InterfaceC75773db) activity).AeP() == C0RG.A0N) && (activity instanceof InCallActivity)) {
                    C8BY c8by = this.A00;
                    MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c8by.A0w.A00.get();
                    FbUserSession fbUserSession2 = c8by.A0O;
                    C24750yX.A0G(fbUserSession2, 0);
                    MessagingPerformanceLogger.A0C(fbUserSession2, messagingPerformanceLogger, "join_video_chat");
                    synchronized (c8by.A0y.A00.get()) {
                    }
                    synchronized (c8by.A11.A00.get()) {
                    }
                    synchronized (c8by.A0z.A00.get()) {
                    }
                    synchronized (c8by.A10.A00.get()) {
                    }
                    ((AbstractC63092tJ) c8by.A13.A00.get()).A0F("join_rtc_call");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                C24750yX.A0G(activity, 0);
                if (!((activity instanceof InterfaceC75773db) && ((InterfaceC75773db) activity).AeP() == C0RG.A0N) && (activity instanceof InterfaceC21888Ac7)) {
                    C8BY c8by = this.A00;
                    c8by.A0I = true;
                    C4GG it = C8BY.A06(c8by).iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        C24750yX.A0C(it.next());
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                C24750yX.A0G(activity, 0);
                if (!((activity instanceof InterfaceC75773db) && ((InterfaceC75773db) activity).AeP() == C0RG.A0N) && (activity instanceof InterfaceC21888Ac7)) {
                    C8BY c8by = this.A00;
                    c8by.A0I = false;
                    C4GG c4ggA0e = C18N.A0e(C8BY.A06(c8by));
                    while (c4ggA0e.hasNext()) {
                        C24750yX.A0C(c4ggA0e.next());
                    }
                }
            }
        };
        this.A0L = activityLifecycleCallbacks;
        Pair pair = new Pair(false, null);
        this.A02 = pair;
        Runnable runnable = new Runnable() { // from class: X.8Bc
            public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$_audioRouteSelfHealer$1";

            /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                boolean z;
                C8BY c8by = this.A00;
                InterfaceC186898qn interfaceC186898qn = c8by.A06;
                if (interfaceC186898qn == null) {
                    throw AnonymousClass001.A0O();
                }
                C40531pn c40531pn2 = c8by.A1W;
                if (c40531pn2.BVJ(true)) {
                    z = c40531pn2.A0V;
                }
                interfaceC186898qn.AEo(z);
                AbstractC93754aD.A0I(c8by.A1M).postDelayed(c8by.A1Z, 1000L);
            }
        };
        this.A1n = runnable;
        this.A1Z = runnable;
        Runnable runnable2 = new Runnable() { // from class: X.8Bd
            public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$_statusBroadcastRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C8BY c8by = this.A00;
                C0M4 c0m4 = c8by.A1M.A00;
                Handler handler = (Handler) c0m4.get();
                Runnable runnable3 = c8by.A1a;
                handler.removeCallbacks(runnable3);
                C8BY.A0K(c8by);
                ((Handler) c0m4.get()).postDelayed(runnable3, 500L);
            }
        };
        this.A1o = runnable2;
        this.A1a = runnable2;
        this.A0N = pair;
        ((C29561Jx) C272118f.A01(67657)).A00(this);
        this.A0a = AbstractC29061Hl.A02(fbUserSession, 66877);
        InterfaceC88954Cv interfaceC88954Cv = (InterfaceC88954Cv) C1C7.A02(null, fbUserSession, 65712);
        this.A1X = interfaceC88954Cv;
        this.A0Y = AbstractC29061Hl.A02(fbUserSession, 65628);
        this.A0U = AbstractC29061Hl.A02(fbUserSession, 66446);
        this.A0S = AbstractC29061Hl.A02(fbUserSession, 66451);
        this.A0X = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0Q = AbstractC29061Hl.A02(fbUserSession, 66841);
        this.A0Z = AbstractC29061Hl.A02(fbUserSession, 66083);
        this.A0b = C27791Ba.A00(contextA00, 49494);
        C174138Be c174138Be = (C174138Be) C1C7.A02(null, fbUserSession, 68443);
        this.A1V = c174138Be;
        this.A0P = AbstractC29061Hl.A02(fbUserSession, 66475);
        this.A0W = AbstractC29061Hl.A02(fbUserSession, 66472);
        this.A1e = AbstractC29061Hl.A02(fbUserSession, 65988);
        this.A1h = AbstractC29061Hl.A02(fbUserSession, 65989);
        this.A1R = (InterfaceC22288Aj8) C1C7.A02(null, fbUserSession, 65971);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66479);
        this.A0d = c273418wA02;
        this.A0c = AbstractC29061Hl.A02(fbUserSession, 68187);
        this.A0V = AbstractC29061Hl.A02(fbUserSession, 67478);
        this.A1f = AbstractC29061Hl.A02(fbUserSession, 68446);
        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 66400);
        this.A0T = c273418wA022;
        this.A1i = AbstractC29061Hl.A02(fbUserSession, 68457);
        this.A1j = AbstractC29061Hl.A02(fbUserSession, 66443);
        this.A1g = AbstractC29061Hl.A02(fbUserSession, 67079);
        this.A0R = AbstractC29061Hl.A02(fbUserSession, 68174);
        if (((C174148Bf) this.A1J.A00.get()).A01()) {
            C273418w.A0G(this.A1A);
            interfaceC186898qnA00 = C174228Bp.A00();
        } else {
            boolean z = ((C174218Bn) c273418wA022.A00.get()).A08;
            C174228Bp c174228Bp = (C174228Bp) this.A1A.A00.get();
            Context contextA008 = FbInjector.A00();
            if (z) {
                InterfaceC76673fl interfaceC76673fl = c174228Bp.A00.A00.A00;
                C174248Br c174248Br = (C174248Br) AbstractC272018e.A09(interfaceC76673fl, 66370);
                Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
                C24750yX.A0G(context, 1);
                AudioManager audioManager = (AudioManager) C28231Dh.A01(context, 131211);
                InterfaceC22218Ahv interfaceC22218Ahv = (InterfaceC22218Ahv) C272118f.A01(66365);
                C174218Bn c174218Bn = (C174218Bn) C1C7.A03(interfaceC76673fl, fbUserSession, 66400);
                InterfaceC22175Ah3 interfaceC22175Ah3 = (InterfaceC22175Ah3) C272118f.A01(66424);
                ExecutorService executorService = (ExecutorService) AbstractC272018e.A09(interfaceC76673fl, 16420);
                C174278Bu c174278Bu = (C174278Bu) C272118f.A01(66450);
                C24750yX.A0F(contextA008);
                C174238Bq c174238Bq = c174228Bp.A01;
                C174298Bw c174298Bw = new C174298Bw(contextA008, audioManager, c174278Bu, c174238Bq, interfaceC22175Ah3, interfaceC22218Ahv, AbstractC43031uk.A02(C0RG.A00));
                Context context2 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
                C24750yX.A0G(context2, 1);
                AbstractC190368xq c8cl = new C8CL(contextA008, audioManager, c174278Bu, c174298Bw, c174238Bq, interfaceC22175Ah3, interfaceC22218Ahv, new C174328Bz((AudioManager) C28231Dh.A01(context2, 131211), null), c174248Br, c174218Bn, executorService);
                c8cl.A02 = r4;
                C8C9 c8c9 = c8cl.A01;
                interfaceC186898qnA00 = c8cl;
                if (c8c9 != null) {
                    r4.CwT(c8c9);
                    interfaceC186898qnA00 = c8cl;
                }
            } else {
                InterfaceC76673fl interfaceC76673fl2 = c174228Bp.A00.A00.A00;
                C174248Br c174248Br2 = (C174248Br) AbstractC272018e.A09(interfaceC76673fl2, 66370);
                Context context3 = (Context) AbstractC272018e.A09(interfaceC76673fl2, 66026);
                C24750yX.A0G(context3, 1);
                AudioManager audioManager2 = (AudioManager) C28231Dh.A01(context3, 131211);
                C8C1 c8c1 = (C8C1) AbstractC272018e.A09(interfaceC76673fl2, 66369);
                InterfaceC22218Ahv interfaceC22218Ahv2 = (InterfaceC22218Ahv) C272118f.A01(66365);
                InterfaceC22175Ah3 interfaceC22175Ah32 = (InterfaceC22175Ah3) C272118f.A01(66424);
                C174278Bu c174278Bu2 = (C174278Bu) C272118f.A01(66450);
                C24750yX.A0F(contextA008);
                C174238Bq c174238Bq2 = c174228Bp.A01;
                ExecutorService executorService2 = (ExecutorService) c174238Bq2.A00.A00.get();
                Context context4 = (Context) AbstractC272018e.A09(interfaceC76673fl2, 66026);
                C24750yX.A0G(context4, 1);
                AbstractC190368xq c8c3 = new C8C3(contextA008, audioManager2, c174278Bu2, c8c1, c174238Bq2, interfaceC22175Ah32, interfaceC22218Ahv2, new C174328Bz((AudioManager) C28231Dh.A01(context4, 131211), c174278Bu2), c174248Br2, executorService2, AbstractC43031uk.A02(C0RG.A00));
                c8c3.A02 = r4;
                C8C9 c8c92 = c8c3.A01;
                interfaceC186898qnA00 = c8c3;
                if (c8c92 != null) {
                    r4.CwT(c8c92);
                    interfaceC186898qnA00 = c8c3;
                }
            }
        }
        this.A06 = interfaceC186898qnA00;
        C4H8 c187788sY = this.A09;
        if (c187788sY == null) {
            c187788sY = new C187788sY(this, 11);
            this.A09 = c187788sY;
        }
        interfaceC88954Cv.A6Q(c187788sY);
        C4MP c4mp = (C4MP) this.A0h.A00.get();
        Context contextA009 = FbInjector.A00();
        C8CB c8cb = new C8CB(this);
        AbstractC272018e.A0F(c4mp);
        try {
            C8CC c8cc = new C8CC(contextA009, fbUserSession, c8cb);
            AbstractC272018e.A0D();
            this.A1T = c8cc;
            c40531pn.A02(0);
            c40531pn.A07(C0RG.A01);
            ((C97354h6) this.A14.A00.get()).A00(c40531pn.BV1());
            ((Application) contextA00).registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
            ((C4N0) this.A19.A00.get()).A03(c174138Be);
            ((C40561pr) C1C7.A02(null, fbUserSession, 68177)).A03(((C191208zJ) this.A1B.A00.get()).A01, C18170lm.A00);
            ((C4N0) this.A19.A00.get()).A03(c40531pn);
            C0M4 c0m4 = c273418wA02.A00;
            Object obj = c0m4.get();
            if ((obj instanceof C4AN) && (c4an = (C4AN) obj) != null) {
                ((C4N0) C273418w.A0D(this.A19)).A03(c4an);
            }
            A0i((C4I1) this.A18.A00.get(), null);
            C4I1 c4i1 = ((C40611px) c0m4.get()).A0M;
            C24750yX.A0C(c4i1);
            A0i(c4i1, null);
            Context contextA0010 = FbInjector.A00();
            C24750yX.A0C(contextA0010);
            c40531pn.A7U(new C8CG((C8CF) AbstractC272018e.A07(contextA0010, 67061), this));
            C187298rX c187298rX = new C187298rX(this, 45);
            C8CI c8ci = c8bz.A01;
            if (c8ci == null) {
                AbstractC272018e.A05(68442);
                c8ci = new C8CI(contextA00, c187298rX);
                c8bz.A01 = c8ci;
            }
            this.A07 = c8ci;
            this.A1Y = new RtcDeviceStateBroadcastReceiver();
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static final C176398Lm A00(C8BY c8by) {
        return (C176398Lm) c8by.A1k.A00.get();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0036, code lost:
    
        if (r1 != 4) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CollisionContext A01(InterfaceC22266Aim interfaceC22266Aim, C8BY c8by) {
        int i;
        C185138nF c185138nF;
        c8by.A0p.A00.get();
        AbstractC186988qx abstractC186988qx = ((C8LA) interfaceC22266Aim).A01;
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s);
        if (callModel != null) {
            CallingAppContext callingAppContextCreateFromMcfType = CallingAppContext.createFromMcfType(callModel.callContext.appContext);
            C24750yX.A0C(callingAppContextCreateFromMcfType);
            String str = callingAppContextCreateFromMcfType.threadID;
            if (str != null && (i = callingAppContextCreateFromMcfType.threadType) != 0) {
                if (i == 1) {
                    c185138nF = new C185138nF();
                    c185138nF.A02 = str;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                        }
                        c185138nF = new C185138nF();
                        c185138nF.A02 = str;
                    }
                    c185138nF = new C185138nF();
                    c185138nF.A00 = str;
                }
                return new CollisionContext(c185138nF);
            }
        }
        return null;
    }

    public static final C8oM A02(C8BY c8by) {
        return (C8oM) c8by.A1l.A00.get();
    }

    public static final C8Lf A03(C8BY c8by) {
        C8Lf c8Lf = c8by.A0K;
        if (c8Lf != null) {
            return c8Lf;
        }
        C8Lf c8Lf2 = new C8Lf((C176348Ld) C1Y5.A00("com_facebook_rtc_plugins_interfaces_calllifecycle_CallLifecyclePluginInterfaceSpec", "All", new Object[]{c8by.A0M, c8by.A0O}));
        c8by.A0K = c8Lf2;
        return c8Lf2;
    }

    public static final InterfaceC22235AiE A04(C8BY c8by) {
        InterfaceC22235AiE interfaceC22235AiEAyM;
        InterfaceC22240AiK interfaceC22240AiK = c8by.A0A;
        if (interfaceC22240AiK != null && (interfaceC22235AiEAyM = interfaceC22240AiK.AyM()) != null) {
            return interfaceC22235AiEAyM;
        }
        C78343kV.A03.A06("MessengerWebrtcUiHandler", "MediaCaptureSink is null.", C18N.A1Z());
        return null;
    }

    public static FbWebrtcDataMessage A05(String str, Collection collection, byte[] bArr) {
        return new FbWebrtcDataMessage(new FbWebrtcDataMessageHeader(collection, null), new FbWebrtcGenericDataMessage(str, bArr));
    }

    public static final ImmutableList A06(C8BY c8by) {
        return ((C40591pv) c8by.A0Y.get()).A00();
    }

    public static final SettableFuture A07(Activity activity, C8BY c8by, C4LW c4lw, Integer num, String str, boolean z) {
        SettableFuture settableFuture = new SettableFuture();
        if (c4lw != null) {
            C1E6.A0D(new AnonymousClass949(c4lw, c4lw, 9), settableFuture);
        }
        C8CU c8cu = new C8CU(activity, c8by, settableFuture, num, str, z);
        if (c8by.A0w(true)) {
            c8cu.onPermissionsGranted();
            return settableFuture;
        }
        if (activity == null) {
            c8cu.onPermissionsCheckCanceled();
            return settableFuture;
        }
        C8BP c8bp = CallPermissionsActivity.A09;
        if (c8by.A1W.A00 == 2) {
            C0M4 c0m4 = c8by.A1G.A00;
            if (((L77) c0m4.get()).A09((String[]) c8bp.A01(false).keySet().toArray(new String[0])) && ((L77) c0m4.get()).A05(activity, "android.permission.CAMERA")) {
                A0P(c8by, settableFuture, C0RG.A01, str, z);
                return settableFuture;
            }
        }
        A4V a4vA1J = ((HTL) C273418w.A0D(c8by.A0g)).A1J(activity);
        boolean zA0V = A0V(activity, c8by, CallPermissionsActivity.A0B);
        Context context = a4vA1J.A00;
        String strA0l = AbstractC93744aC.A0l(context.getResources(), a4vA1J.A04.getValue(), 2132032255);
        C24750yX.A0C(strA0l);
        String strA0l2 = AbstractC93744aC.A0l(context.getResources(), a4vA1J.A04.getValue(), 2132032048);
        C24750yX.A0C(strA0l2);
        AbstractC93754aD.A13(activity);
        A4V.A00(activity, a4vA1J, c8cu, strA0l, strA0l2, A4V.A06, true, zA0V);
        return settableFuture;
    }

    private final HashMap A08() {
        C40531pn c40531pn = this.A1W;
        AbstractC272018e.A05(68461);
        FbUserSession fbUserSession = this.A0O;
        boolean z = c40531pn.A0Q;
        C24750yX.A0G(fbUserSession, 0);
        HashMap map = new HashMap();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314635682456195L)) {
            C8JX c8jx = (C8JX) C1C7.A02(null, fbUserSession, 68460);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313136738933559L)) {
                String strA00 = ((C175928Jc) C273418w.A0D(c8jx.A01)).A00(new C21316AGy(Integer.valueOf(new Random().nextInt())));
                map.put(EnumC175938Jd.A0J.topicName, strA00.length() == 0 ? Absent.INSTANCE : new Present(strA00));
            }
            C8MN c8mn = (C8MN) C1C7.A02(null, fbUserSession, 66074);
            if (z || C8MN.A03(c8mn)) {
                c8mn.A01.A08 = new SingletonImmutableSet(EnumC198569Zn.SOFT_MUTE);
            }
            if (!c8mn.A02) {
                C8JY c8jy = (C8JY) c8mn.A05.A00.get();
                C8MP c8mp = c8mn.A0G;
                C24750yX.A0G(c8mp, 0);
                c8jy.A01.add(c8mp);
                c8mn.A02 = true;
            }
            String strA002 = C8MN.A00(c8mn);
            map.put(EnumC175938Jd.A0E.topicName, strA002.length() == 0 ? Absent.INSTANCE : new Present(strA002));
            if (((C175328Gg) C1C7.A02(null, fbUserSession, 68128)).A02()) {
                map.put(EnumC175938Jd.A06.topicName, Absent.INSTANCE);
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.LinkedHashMap, java.util.Map] */
    public static final HashMap A09(C8C9 c8c9, C8BY c8by) {
        char c;
        String[] strArr;
        ArrayList arrayList;
        C23951BSo c23951BSoAfw;
        if (c8c9 == C8C9.A02) {
            if (Build.VERSION.SDK_INT <= 30) {
                InterfaceC186898qn interfaceC186898qn = c8by.A06;
                if (interfaceC186898qn != null && (c23951BSoAfw = interfaceC186898qn.Afw()) != null) {
                    ?? A10 = C18N.A10();
                    String str = c23951BSoAfw.A01;
                    if (str != null) {
                        A10.put("address", str);
                    }
                    String str2 = c23951BSoAfw.A02;
                    if (str2 != null) {
                        A10.put("name", str2);
                    }
                    String str3 = c23951BSoAfw.A00;
                    if (str3 != null) {
                        A10.put("class", str3);
                    }
                    String str4 = c23951BSoAfw.A03;
                    if (str4 != null) {
                        A10.put("type", str4);
                    }
                    strArr = new String[2];
                    strArr[0] = "bluetooth_devices";
                    c = 1;
                    arrayList = A10;
                    strArr[c] = arrayList.toString();
                    return AbstractC185028n2.A00(strArr);
                }
            } else {
                AudioManager audioManager = (AudioManager) c8by.A0M.getSystemService("audio");
                if (audioManager != null) {
                    AudioDeviceInfo[] devices = audioManager.getDevices(2);
                    C24750yX.A0C(devices);
                    c = 1;
                    ArrayList arrayList2 = new ArrayList(1);
                    for (AudioDeviceInfo audioDeviceInfo : devices) {
                        if (audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 8) {
                            CharSequence productName = audioDeviceInfo.getProductName();
                            HashMap mapA00 = AbstractC185028n2.A00("address", audioDeviceInfo.getAddress(), "audioDeviceType", String.valueOf(audioDeviceInfo.getType()));
                            if (productName != null) {
                                mapA00.put("name", productName.toString());
                            }
                            arrayList2.add(mapA00);
                        }
                    }
                    strArr = new String[2];
                    strArr[0] = "bluetooth_devices";
                    arrayList = arrayList2;
                    strArr[c] = arrayList.toString();
                    return AbstractC185028n2.A00(strArr);
                }
            }
        }
        return null;
    }

    private final void A0A() {
        if (((C174148Bf) this.A1J.A00.get()).A01() || !((C174218Bn) this.A0T.get()).A08) {
            return;
        }
        ((Handler) this.A1M.A00.get()).removeCallbacks(this.A1Z);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0B(ThreadKey threadKey, C8BY c8by, ImmutableList immutableList, String str, long j, boolean z) {
        Object obj;
        ListenableFuture listenableFutureA08;
        C4LW anonymousClass949;
        String string = StrictModeDI.empty;
        if (threadKey == null) {
            if (z) {
                C184908mo c184908mo = new C184908mo(c8by);
                if (str == null || str.length() == 0 || str.equals(StrictModeDI.empty)) {
                    C184918mp c184918mp = (C184918mp) c8by.A1e.get();
                    User userA00 = ((C8BU) c8by.A1F.A00.get()).A00(c8by.A0O, UserKey.A00(Long.valueOf(j)));
                    if (userA00 != null) {
                        listenableFutureA08 = ((C5Q4) c184918mp.A01.A00.get()).A08(new SingletonImmutableSet(userA00), null);
                        anonymousClass949 = new AnonymousClass949(c184908mo, c184918mp, 8);
                    }
                } else {
                    C184918mp c184918mp2 = (C184918mp) c8by.A1e.get();
                    listenableFutureA08 = ((C176938Pv) C273418w.A0D(c184918mp2.A03)).A00(c184918mp2.A00, Long.parseLong(str));
                    anonymousClass949 = new C8sM(c184908mo, 12);
                }
                C1E6.A0E(anonymousClass949, listenableFutureA08, C1E5.A01);
            } else if (str != null && str.length() != 0) {
                threadKey = ThreadKey.A0A(Long.parseLong(str));
            } else if (j > 0) {
                if (C0DB.A01(immutableList)) {
                    String str2 = ((ViewerContext) c8by.A1P.A00.get()).mUserId;
                    C24750yX.A0C(str2);
                    threadKey = ThreadKey.A0N(j, Long.parseLong(str2));
                } else {
                    if (immutableList == null) {
                        C24750yX.A0F(immutableList);
                    }
                    if (immutableList.size() <= 2) {
                        String strValueOf = String.valueOf(j);
                        String str3 = ((ViewerContext) c8by.A1P.A00.get()).mUserId;
                        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                            Iterator<E> it = immutableList.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (!C24750yX.areEqual(next, strValueOf) && !C24750yX.areEqual(next, str3)) {
                                    break;
                                }
                            }
                            String str22 = ((ViewerContext) c8by.A1P.A00.get()).mUserId;
                            C24750yX.A0C(str22);
                            threadKey = ThreadKey.A0N(j, Long.parseLong(str22));
                        }
                    }
                }
            }
        }
        C78353kW c78353kW = C78343kV.A03;
        Long lValueOf = Long.valueOf(j);
        if (threadKey != null) {
            string = threadKey.toString();
        }
        c78353kW.A05("MessengerWebrtcUiHandler", "Updating Peer and ThreadKey fields. PeerId %d. ThreadKey: %s.", lValueOf, string);
        C40531pn c40531pn = c8by.A1W;
        c40531pn.A03(j);
        if (threadKey != null) {
            c40531pn.A04(threadKey);
        }
        C0M4 c0m4 = c8by.A16.A00;
        C8LL c8ll = (C8LL) c0m4.get();
        FbUserSession fbUserSession = c8by.A0O;
        C24750yX.A0G(fbUserSession, 0);
        String strValueOf2 = String.valueOf(j);
        if (!c8ll.A03 || strValueOf2 == null || strValueOf2.length() == 0) {
            return;
        }
        boolean z2 = false;
        if (C18P.A1O()) {
            HashMap map = c8ll.A02;
            synchronized (map) {
                obj = map.get(strValueOf2);
            }
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
            String str4 = fbUserSessionImpl.A00;
            if (obj != null && !fbUserSessionImpl.A04) {
                C200389eC c200389eC = (C200389eC) obj;
                if (C24750yX.areEqual(str4, c200389eC.A03) && C24750yX.areEqual(c200389eC.A02, strValueOf2) && c200389eC.A00 > C273418w.A01(c8ll.A00)) {
                    z2 = true;
                }
            }
            C200389eC c200389eC2 = (C200389eC) obj;
            String str5 = c200389eC2 != null ? c200389eC2.A01 : null;
            if (z2) {
                C187478rr c187478rr = (C187478rr) C273418w.A0D(c8ll.A01);
                if (C187478rr.A01(c187478rr)) {
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c187478rr.A00), "page_rtc_notification_auto_connected");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("page_id", str4);
                        c62112rgA0A.A7f("call_id", C187478rr.A00(c187478rr, str5));
                        c62112rgA0A.Beo();
                    }
                }
                c40531pn.A0k = true;
                ((C8LL) c0m4.get()).A00(strValueOf2);
            }
        }
    }

    private final void A0C(final InterfaceC22266Aim interfaceC22266Aim, final String str, final int i, final boolean z) {
        C78343kV.A03.A05("MessengerWebrtcUiHandler", "CallUpdateReceived: hideCallUI", new Object[0]);
        A0Q(this, new Runnable() { // from class: X.98p
            public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$hideCallUI$1";

            @Override // java.lang.Runnable
            public final void run() {
                String strAwk;
                C8BY c8by = this;
                C40531pn c40531pn = c8by.A1W;
                if (!c40531pn.A0S && c40531pn.A02 <= 0) {
                    C24K c24k = (C24K) C273418w.A0D(c8by.A0i);
                    C24750yX.A0G(c8by.A0O, 0);
                    C24K.A02(c24k, null, true);
                }
                if (z) {
                    C174278Bu.A00(c8by.A0k).markerAnnotate(887560851, "remote_ended", true);
                    ((C186958qt) c8by.A0Q.get()).A0D(false);
                }
                c40531pn.A01 = i;
                String str2 = str;
                c40531pn.A0C = str2;
                C191158zE c191158zE = (C191158zE) c8by.A0V.get();
                if (C18P.A1Z(c191158zE.A09)) {
                    C0M4 c0m4 = c191158zE.A06.A00;
                    if (AbstractC165627oS.A0u(c0m4).A0H || C24750yX.areEqual(AbstractC165627oS.A0u(c0m4).A0C, "Cancelled group call from safety warning interstitial")) {
                        C191158zE.A01(c191158zE);
                    }
                }
                c191158zE.A00 = 0;
                InterfaceC22266Aim interfaceC22266Aim2 = interfaceC22266Aim;
                if (interfaceC22266Aim2 == null || (strAwk = ((C8LA) interfaceC22266Aim2).A00.Awk()) == null || (C8r5.A00(AbstractC79973nY.A02(strAwk)) && C18N.A1X(C1CO.A08(), 36326176259726309L))) {
                    c8by.A0d();
                } else {
                    C8BY.A0S(c8by, str2, strAwk, c40531pn.A01);
                }
            }
        });
    }

    public static final void A0D(C8LM c8lm, C8BY c8by, boolean z) {
        C176318La c176318La;
        if (c8by.A1W.A0Q && (c176318La = c8by.A05) != null) {
            C176318La.A01(c176318La);
            C40611px c40611pxA0j = AbstractC165627oS.A0j(c176318La.A08);
            if (!c40611pxA0j.A05) {
                c40611pxA0j.A05 = true;
                C40611px.A02(c40611pxA0j);
            }
            c176318La.A01 = AbstractC93754aD.A0z(c176318La.A09).schedule(c176318La.A0B, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        }
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c8by.A0X.get()).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        String str = ((State) abstractC186988qxA01.A06(interfaceC881448s)).localCallId;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        A0Q(c8by, new C8JT(c8by, str));
        HashMap mapA08 = c8by.A08();
        C175948Je c175948Je = new C175948Je();
        Absent absent = Absent.INSTANCE;
        c175948Je.A05 = absent;
        c175948Je.A0A = Collections.emptySet();
        c175948Je.A08 = Collections.emptyList();
        c175948Je.A00 = absent;
        c175948Je.A07 = absent;
        c175948Je.A04 = absent;
        c175948Je.A0B = Collections.emptyMap();
        c175948Je.A09 = Collections.emptySet();
        c175948Je.A02 = absent;
        c175948Je.A06 = absent;
        c175948Je.A03 = absent;
        c175948Je.A0B = mapA08;
        c175948Je.A03 = Optional.m407of(Boolean.valueOf(!r4.A0R));
        c175948Je.A01 = Optional.m407of(Boolean.valueOf(z));
        c175948Je.A09 = ImmutableList.m410of();
        C8LM.A00(c8lm, new C190778yY(c8lm, c175948Je, 4));
    }

    public static final void A0E(C8ML c8ml, C8BY c8by, String str) {
        C78343kV.A03.A05("MessengerWebrtcUiHandler", AbstractC10760Rg.A0Z("launchInCallActivity: ", str), new Object[0]);
        C8oM.A01(A02(c8by)).BKZ(c8by.A1W.A0A).Bin("WebrtcUiHandler_launchInCallActivity", null);
        try {
            C070909i c070909iA06 = ((C06I) c8by.A1H.A00.get()).A06();
            c8ml.A03 = str;
            c070909iA06.A0B(c8by.A0M, c8ml.A00());
        } catch (ActivityNotFoundException unused) {
            C18960nH.A0G("MessengerWebrtcUiHandler", "InCallActivity was not found");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0F(CryptoE2eeModel cryptoE2eeModel, C8BY c8by) {
        boolean z;
        C8BX c8bx = (C8BX) c8by.A1h.get();
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = cryptoE2eeModel.participantIdentities.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            CryptoParticipantIdentity cryptoParticipantIdentity = (CryptoParticipantIdentity) it.next();
            if (cryptoParticipantIdentity == null) {
                C24750yX.A0F(cryptoParticipantIdentity);
            }
            Map map = c8bx.A03;
            Set set = (Set) map.get(cryptoParticipantIdentity.participantId);
            if (set != null) {
                byte[] bArr = cryptoParticipantIdentity.publicIdentityKey;
                C24750yX.A0B(bArr);
                StringBuilder sb = new StringBuilder();
                for (byte b : bArr) {
                    sb.append(StringFormatUtil.formatStrLocaleSafe("%02X", Byte.valueOf(b)));
                }
                String string = sb.toString();
                C24750yX.A0C(string);
                z = set.contains(string);
            }
            if (cryptoParticipantIdentity.isNewIdentityKey && !z) {
                C8M9 c8m9 = new C8M9();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                String str = cryptoParticipantIdentity.participantId;
                if (str == null) {
                    C2N6.A07(str, "id");
                    throw C0RU.createAndThrow();
                }
                c8m9.A03 = new C8MA(null, null, null, str, null, hashSetA0x, false, false, false, false, false);
                c8m9.A02 = C273418w.A01(c8bx.A02);
                c8m9.A01(C0RG.A01);
                c8m9.A0D = cryptoParticipantIdentity.publicIdentityKey;
                builder.add((Object) new C8MC(c8m9));
            }
            String str2 = cryptoParticipantIdentity.participantId;
            C24750yX.A0B(str2);
            byte[] bArr2 = cryptoParticipantIdentity.publicIdentityKey;
            C24750yX.A0B(bArr2);
            Set set2 = (Set) (map.containsKey(str2) ? map.get(str2) : new HashSet());
            if (set2 != null) {
                StringBuilder sb2 = new StringBuilder();
                for (byte b2 : bArr2) {
                    sb2.append(StringFormatUtil.formatStrLocaleSafe("%02X", Byte.valueOf(b2)));
                }
                String string2 = sb2.toString();
                C24750yX.A0C(string2);
                set2.add(string2);
            }
            map.put(str2, set2);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        C17700kr c17700kr = C17700kr.A00;
        C8p8 c8p8 = new C8p8(c17700kr, c17700kr, c17700kr, c17700kr, c17700kr, c17700kr, immutableListBuild, 0);
        if (c8p8.A00()) {
            List<C8MC> list = c8p8.A03;
            C8LM c8lm = c8by.A1W.A07;
            if (c8lm != null && !list.isEmpty()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (C8MC c8mc : list) {
                    byte[] bArr3 = c8mc.A0D;
                    if (bArr3 != null) {
                        arrayListA0t.add(new ParticipantIdentityInfo(c8mc.A03.A03, bArr3));
                    }
                }
                C8LM.A00(c8lm, new C190778yY(c8lm, arrayListA0t, 7));
            }
        }
        A0N(c8by, c8p8);
    }

    public static final void A0G(C8BY c8by) {
        List listA07 = C8R2.A07(C8QN.A01(((C40561pr) AbstractC29061Hl.A06(c8by.A0O, 68177)).A01()));
        if (listA07.size() == c8by.A0B.size() && listA07.containsAll(c8by.A0B)) {
            return;
        }
        c8by.A0q(listA07);
        c8by.A0B = listA07;
    }

    public static final void A0H(C8BY c8by) {
        c8by.A0C = ((AnonymousClass451) C273418w.A0D(c8by.A1N)).schedule(new RunnableC21537AQn(c8by), TimeUnit.MILLISECONDS, 1500L);
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x01b2 A[PHI: r0
      0x01b2: PHI (r0v42 X.8La) = (r0v41 X.8La), (r0v146 X.8La) binds: [B:202:0x01a3, B:204:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0378 A[Catch: Exception -> 0x043e, all -> 0x0440, TryCatch #1 {Exception -> 0x043e, blocks: (B:224:0x0232, B:226:0x0242, B:227:0x0256, B:229:0x0266, B:231:0x027a, B:234:0x0280, B:236:0x0290, B:237:0x0294, B:239:0x02a1, B:240:0x02a5, B:241:0x02a8, B:242:0x02b2, B:244:0x02b8, B:248:0x02bc, B:255:0x02d9, B:262:0x032f, B:264:0x0359, B:266:0x035d, B:268:0x0361, B:270:0x0367, B:273:0x0371, B:275:0x0378, B:277:0x037d, B:276:0x037b, B:284:0x03a7, B:291:0x03da, B:298:0x03fa, B:301:0x0424), top: B:322:0x0232, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x037b A[Catch: Exception -> 0x043e, all -> 0x0440, TryCatch #1 {Exception -> 0x043e, blocks: (B:224:0x0232, B:226:0x0242, B:227:0x0256, B:229:0x0266, B:231:0x027a, B:234:0x0280, B:236:0x0290, B:237:0x0294, B:239:0x02a1, B:240:0x02a5, B:241:0x02a8, B:242:0x02b2, B:244:0x02b8, B:248:0x02bc, B:255:0x02d9, B:262:0x032f, B:264:0x0359, B:266:0x035d, B:268:0x0361, B:270:0x0367, B:273:0x0371, B:275:0x0378, B:277:0x037d, B:276:0x037b, B:284:0x03a7, B:291:0x03da, B:298:0x03fa, B:301:0x0424), top: B:322:0x0232, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0I(final C8BY c8by) {
        boolean z;
        InterfaceC12750aj c8sZ;
        boolean zA1X;
        InterfaceC12750aj c187298rX;
        String str;
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A07("MessengerWebrtcUiHandler", "initCall", new Object[0]);
        Context context = c8by.A0M;
        C55322dd c55322dd = new C55322dd(context);
        C40531pn c40531pn = c8by.A1W;
        String strValueOf = String.valueOf(c40531pn.A03);
        c55322dd.A00.cancel(strValueOf, 10010);
        C28051Cd c28051Cd = C1DM.A5F;
        C28051Cd c28051CdA09 = C5S3.A09(strValueOf);
        C48c c48cEdit = ((FbSharedPreferences) c8by.A0q.A00.get()).edit();
        c48cEdit.Co4(c28051CdA09);
        c48cEdit.commit();
        C8LN c8ln = c40531pn.A0Q ? C8LN.A03 : C8LN.A02;
        c78353kW.A05("MessengerWebrtcUiHandler", "Product capability chosen: %s", c8ln.toString());
        C8LO c8lo = (C8LO) AbstractC272018e.A05(66130);
        FbUserSession fbUserSession = c8by.A0O;
        C24750yX.A0G(fbUserSession, 0);
        Map map = c8lo.A00;
        C40551pq c40551pq = (C40551pq) map.get(c8ln);
        if (c40551pq == null) {
            boolean zA1X2 = false;
            Integer num = null;
            HashSet hashSet = new HashSet();
            Object objA05 = AbstractC272018e.A05(66515);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (c8ln.ordinal() != 2) {
                zA1X = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36313265587952517L);
                c187298rX = new InterfaceC12750aj() { // from class: X.8LQ
                    @Override // p000X.InterfaceC12750aj
                    public /* bridge */ /* synthetic */ Object get() {
                        return AnonymousClass001.A0K();
                    }
                };
                if (!hashSet.contains("isVideoEscalationEnabled")) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    hashSet = hashSet2;
                    hashSet2.add("isVideoEscalationEnabled");
                }
                c8sZ = new InterfaceC12750aj() { // from class: X.8LR
                    @Override // p000X.InterfaceC12750aj
                    public /* bridge */ /* synthetic */ Object get() {
                        return AnonymousClass001.A0K();
                    }
                };
                str = "isRemoteParticipantMuteStateEnabled";
            } else {
                zA1X2 = C18N.A1X(C1CO.A08(), 36313471746383061L);
                c8sZ = c8ln == C8LN.A03 ? new C8sZ(objA05, fbUserSession, 6) : AW6.A00;
                hashSet = AbstractC93764aE.A0e("isRemoteParticipantMuteStateEnabled", hashSet, hashSet);
                zA1X = C18N.A1X(interfaceC90164IoA08, 36313265587952517L);
                num = C0RG.A01;
                String strA00 = C18M.A00(1481);
                C2N6.A07(num, strA00);
                if (!hashSet.contains(strA00)) {
                    hashSet = C18N.A0y(hashSet);
                    hashSet.add(strA00);
                }
                c187298rX = new C187298rX(interfaceC90164IoA08, 47);
                str = "isVideoEscalationEnabled";
            }
            if (!hashSet.contains(str)) {
                HashSet hashSet3 = new HashSet(hashSet);
                hashSet = hashSet3;
                hashSet3.add(str);
            }
            c40551pq = new C40551pq(num, hashSet, c8sZ, c187298rX, zA1X, true, zA1X2, true);
            map.put(c8ln, c40551pq);
        }
        c40531pn.A05(c40551pq);
        A0M(c8by, 1);
        ((C97354h6) c8by.A14.A00.get()).A00(c40531pn.BV1());
        c40531pn.A01 = 0;
        c40531pn.A0C = null;
        if (c40531pn.A03 != 0) {
            if (c8by.A08 == null) {
                c8by.A08 = new InterfaceC22021AeJ() { // from class: X.8LU
                    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
                    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[ORIG_RETURN, RETURN] */
                    @Override // p000X.InterfaceC22021AeJ
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void CGh(Name name) {
                        boolean z2;
                        C40531pn c40531pn2 = this.A00.A1W;
                        String str2 = name.firstName;
                        String strA002 = name.A00();
                        C24750yX.A0C(strA002);
                        if (str2 == null) {
                            str2 = "";
                        }
                        boolean zAreEqual = C24750yX.areEqual(str2, c40531pn2.A0D);
                        boolean z3 = !zAreEqual;
                        if (!zAreEqual) {
                            c40531pn2.A0D = str2;
                        }
                        boolean zEquals = strA002.equals(c40531pn2.A0E);
                        boolean z4 = !zEquals;
                        if (!zEquals) {
                            c40531pn2.A0E = strA002;
                        }
                        boolean z5 = z3 | z4;
                        String str3 = c40531pn2.A0D;
                        if (str3 != null && str3.length() != 0) {
                            String str4 = c40531pn2.A0E;
                            if (str4 == null || str4.length() == 0) {
                                boolean zAreEqual2 = C24750yX.areEqual(str3, str4);
                                z2 = !zAreEqual2;
                                if (!zAreEqual2) {
                                    c40531pn2.A0E = str3;
                                }
                            }
                            if (z5) {
                                return;
                            }
                            for (AbstractC191298zS abstractC191298zS : c40531pn2.A0g) {
                                C24750yX.A0G(abstractC191298zS, 0);
                                abstractC191298zS.A03();
                            }
                            return;
                        }
                        String str5 = c40531pn2.A0E;
                        boolean zAreEqual3 = C24750yX.areEqual(str5, str3);
                        z2 = !zAreEqual3;
                        if (!zAreEqual3) {
                            c40531pn2.A0D = str5;
                        }
                        z5 |= z2;
                        if (z5) {
                        }
                    }
                };
                C8LV c8lv = (C8LV) c8by.A0j.A00.get();
                InterfaceC22021AeJ interfaceC22021AeJ = c8by.A08;
                if (interfaceC22021AeJ == null) {
                    throw AnonymousClass001.A0O();
                }
                c8lv.A04.add(interfaceC22021AeJ);
            }
            ((C8LV) c8by.A0j.A00.get()).A01(fbUserSession, c40531pn.A03);
        }
        if (c40531pn.A0V) {
            c8by.A1T.A00();
        }
        C8LM c8lm = c40531pn.A07;
        if (c8lm != null) {
            C8LM.A00(c8lm, new C191308zT(0, c8lm, !c40531pn.A0R));
        }
        C4EB c4eb = c8by.A04;
        if (c4eb != null) {
            c4eb.DGl();
        }
        c8by.A04 = null;
        C4EB c4eb2 = c8by.A03;
        if (c4eb2 != null) {
            c4eb2.DGl();
        }
        c8by.A03 = null;
        C03Z.A00(c8by.A1Y, context, new IntentFilter("android.intent.action.ACTION_SHUTDOWN"));
        C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c8by.A0u.A00.get()));
        c1Dq.A05(new C187628sF(c8by, 14), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        C28301Dr c28301DrA02 = c1Dq.A02();
        c8by.A04 = c28301DrA02;
        c28301DrA02.Cm1();
        C1Dq c1Dq2 = new C1Dq((C4DX) ((C49Y) c8by.A0l.A00.get()));
        c1Dq2.A05(new C187628sF(c8by, 15), "android.intent.action.SCREEN_ON");
        c1Dq2.A05(new C187628sF(c8by, 16), "android.intent.action.SCREEN_OFF");
        C28301Dr c28301DrA022 = c1Dq2.A02();
        c8by.A03 = c28301DrA022;
        c28301DrA022.Cm1();
        C176318La c176318La = c8by.A05;
        if (c176318La == null) {
            c176318La = (C176318La) AbstractC29061Hl.A06(fbUserSession, 68125);
            c8by.A05 = c176318La;
            if (c176318La != null) {
                c176318La.A03();
            }
        }
        synchronized (C8BV.A03) {
            C8BV.A02 = null;
        }
        C8Lf c8LfA03 = A03(c8by);
        RtcCallStartParams rtcCallStartParams = c40531pn.A08;
        C8Le c8Le = c8LfA03.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c8Le.A0c;
        c1ye.A05("rtc.calllifecycle.CallLifecyclePluginInterfaceSpec", "onInitCall");
        try {
            try {
                if (C8Le.A00(c8Le)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.callaudio.CallAudioCallLifecycle", "onInitCall");
                    try {
                        CallAudioCallLifecycle callAudioCallLifecycle = c8Le.A01;
                        if (((Boolean) callAudioCallLifecycle.A0L.getValue()).booleanValue()) {
                            C8NE c8ne = (C8NE) callAudioCallLifecycle.A0C.A00.get();
                            C176358Li c176358Li = callAudioCallLifecycle.A0K;
                            C24750yX.A0G(c176358Li, 0);
                            c8ne.A00.add(c176358Li);
                        }
                        if (!((C174148Bf) callAudioCallLifecycle.A0H.A00.get()).A01()) {
                            CallModel callModelA01 = C8QN.A01(((C40561pr) callAudioCallLifecycle.A0F.A00.get()).A01());
                            if (callModelA01 != null) {
                                boolean z2 = callModelA01.initialDirection == 1;
                                boolean z3 = !z2;
                                C0M4 c0m4 = callAudioCallLifecycle.A07.A00;
                                C8BY c8by2 = (C8BY) c0m4.get();
                                InterfaceC186898qn interfaceC186898qnA0Y = c8by2.A06;
                                if (interfaceC186898qnA0Y == null) {
                                    interfaceC186898qnA0Y = c8by2.A0Y();
                                }
                                interfaceC186898qnA0Y.AF7(false, z3);
                                C8BY c8by3 = (C8BY) c0m4.get();
                                InterfaceC186898qn interfaceC186898qnA0Y2 = c8by3.A06;
                                if (interfaceC186898qnA0Y2 == null) {
                                    interfaceC186898qnA0Y2 = c8by3.A0Y();
                                }
                                interfaceC186898qnA0Y2.reset();
                            }
                        }
                        C176398Lm c176398Lm = (C176398Lm) callAudioCallLifecycle.A05.A00.get();
                        synchronized (c176398Lm) {
                            c176398Lm.A05.A03();
                        }
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C8Le.A04(c8Le)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.fetchthreadmodel.FetchThreadModelCallLifecycle", "onInitCall");
                    FetchThreadModelCallLifecycle fetchThreadModelCallLifecycle = c8Le.A08;
                    ((C40531pn) fetchThreadModelCallLifecycle.A02.A00.get()).A7U(fetchThreadModelCallLifecycle.A03);
                    C1Dq c1Dq3 = new C1Dq((C4DX) ((C49Y) fetchThreadModelCallLifecycle.A01.A00.get()));
                    c1Dq3.A05(new C187628sF(fetchThreadModelCallLifecycle, 17), "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI");
                    C28301Dr c28301DrA023 = c1Dq3.A02();
                    fetchThreadModelCallLifecycle.A00 = c28301DrA023;
                    c28301DrA023.Cm1();
                    FetchThreadModelCallLifecycle.A00(fetchThreadModelCallLifecycle);
                    long j2 = c1ye.A00;
                    if (Systrace.A0F(j2)) {
                        C0CT.A00(j2, 820237276);
                    }
                }
                if (C8Le.A08(c8Le)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.rsys.RsysCallLifecycle", "onInitCall");
                    RsysCallLifecycle rsysCallLifecycle = c8Le.A0F;
                    C0M4 c0m42 = rsysCallLifecycle.A06.A00;
                    AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m42.get()).A01();
                    InterfaceC881448s interfaceC881448s = State.CONVERTER;
                    C24750yX.A0D(interfaceC881448s);
                    State state = (State) abstractC186988qxA01.A06(interfaceC881448s);
                    ((C40561pr) c0m42.get()).A03(rsysCallLifecycle.A07, C18170lm.A00);
                    if (rtcCallStartParams != null && state.callState == 0) {
                        if (rtcCallStartParams.A0P && rtcCallStartParams.A00 == 0) {
                            z = true;
                            if (rtcCallStartParams.A00() != C0RG.A01) {
                            }
                            String str2 = rtcCallStartParams.A0E;
                            C24750yX.A0C(str2);
                            AbstractC79973nY.A01(null, str2, false).A00.invoke(new C4M8(!z ? C1920693j.A00 : C93A.A00));
                        } else {
                            z = false;
                            String str22 = rtcCallStartParams.A0E;
                            C24750yX.A0C(str22);
                            AbstractC79973nY.A01(null, str22, false).A00.invoke(new C4M8(!z ? C1920693j.A00 : C93A.A00));
                        }
                    }
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, 820237276);
                    }
                }
                if (C8Le.A02(c8Le)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.cowatchad.CowatchAdControllerManager", "onInitCall");
                    ((C205649pF) c8Le.A04.A00.A00.get()).A00 = (C202469j0) AbstractC272018e.A05(66473);
                    long j4 = c1ye.A00;
                    if (Systrace.A0F(j4)) {
                        C0CT.A00(j4, 820237276);
                    }
                }
                if (C8Le.A01(c8Le)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.callsurfacelogger.CallSurfaceLoggingLifecycyle", "onInitCall");
                    c8Le.A03.A00 = rtcCallStartParams;
                    long j5 = c1ye.A00;
                    if (Systrace.A0F(j5)) {
                        C0CT.A00(j5, 820237276);
                    }
                }
                if (C8Le.A05(c8Le)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.logging.LoggingCallLifecycle", "onInitCall");
                    C0M4 c0m43 = c8Le.A09.A02.A00;
                    ((C174278Bu) c0m43.get()).A01().A00.A00.markerStart(887567994, false);
                    ((C174278Bu) c0m43.get()).A01().A00.A00.markerAnnotate(887567994, "call_type", rtcCallStartParams == null ? "incoming" : "outgoing");
                    long j6 = c1ye.A00;
                    if (Systrace.A0F(j6)) {
                        C0CT.A00(j6, 820237276);
                    }
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    public static final void A0J(C8BY c8by) {
        Class clsA01 = ((C8MG) c8by.A0r.A00.get()).A01();
        Context context = c8by.A0M;
        ComponentName componentName = new ComponentName(context, (Class<?>) clsA01);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            C78343kV.A03.A08("MessengerWebrtcUiHandler", "Package manager is null, not enabling in-call activity", C18N.A1Z());
            return;
        }
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
        if (componentEnabledSetting != 1) {
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
            C273418w.A06(c8by.A0o).DBI("MessengerWebrtcUiHandler", AbstractC10760Rg.A0G(componentEnabledSetting, clsA01.getName(), " has not been enabled [enabledSetting = ", "], attempting to enable it"));
        }
    }

    public static final void A0K(C8BY c8by) {
        C40531pn c40531pn = c8by.A1W;
        if (c40531pn.A00 != 4 || c40531pn.A02 <= 0) {
            return;
        }
        C4GG c4ggA0e = C18N.A0e(A06(c8by));
        while (c4ggA0e.hasNext()) {
            ((C4I1) C18N.A0o(c4ggA0e)).A08();
        }
    }

    public static final void A0L(C8BY c8by, int i) {
        try {
            String string = AnonymousClass001.A15().put("device_orientation", (i % 2) + 1 == 2 ? "device_orientation_landscape" : "device_orientation_portrait").toString();
            C24750yX.A0F(string);
            Charset charsetForName = Charset.forName("UTF-8");
            C24750yX.A0C(charsetForName);
            byte[] bytes = string.getBytes(charsetForName);
            C24750yX.A0C(bytes);
            c8by.sendDataMessageToPeersTransacted("device_orientation_updated", bytes);
        } catch (JSONException e) {
            C18960nH.A0H("RtcDataChannelConstants", "Failed to parse JSON", e);
        }
    }

    public static final void A0M(C8BY c8by, int i) {
        c8by.A1W.A02(i);
        if (i != 2) {
            ((C8CD) c8by.A0s.A00.get()).A01();
        }
        Intent intent = new Intent();
        intent.setAction("com.facebook.rtc.fbwebrtc.CALL_STATUS_AND_DURATION_UPDATE");
        ((C49Y) c8by.A0u.A00.get()).Cur(intent);
    }

    public static final void A0N(C8BY c8by, C8p8 c8p8) {
        if (c8p8.A00()) {
            C4GG c4ggA0e = C18N.A0e(A06(c8by));
            while (c4ggA0e.hasNext()) {
                ((C4I1) C18N.A0o(c4ggA0e)).A09(c8p8);
            }
        }
    }

    public static final void A0O(C8BY c8by, RtcCallStartParams rtcCallStartParams, String str) {
        ScheduledFuture scheduledFuture;
        String str2;
        C78343kV.A03.A05("MessengerWebrtcUiHandler", "Reset Variables", new Object[0]);
        C40531pn c40531pn = c8by.A1W;
        C8LM c8lm = c40531pn.A07;
        if (c8lm != null && !c8lm.A03.A00.isDone()) {
            C06A c06a = new C06A(0);
            RtcCallStartParams rtcCallStartParams2 = c40531pn.A08;
            Boolean boolValueOf = Boolean.valueOf(AnonymousClass001.A1S(rtcCallStartParams2));
            Boolean boolValueOf2 = Boolean.valueOf(AnonymousClass001.A1S(rtcCallStartParams));
            c06a.put("old_outgoing", String.valueOf(boolValueOf));
            c06a.put("new_outgoing", String.valueOf(boolValueOf2));
            if (rtcCallStartParams2 != null) {
                str2 = rtcCallStartParams2.A0E;
                C24750yX.A0C(str2);
            } else {
                str2 = "";
            }
            c06a.put("overwritten_local_call_id", str2);
            AbstractC78323kT.A01("conference_call_overwrite", str, null, C24750yX.A07("error"), c06a, true);
        }
        C40531pn.A01(c40531pn);
        c40531pn.A01 = -1;
        c40531pn.A0C = null;
        c8by.A0J = false;
        c8by.A1X.reset();
        if (!((L77) c8by.A1G.A00.get()).A09(new String[]{"android.permission.CAMERA"})) {
            c40531pn.A0C(true);
        }
        InterfaceC22021AeJ interfaceC22021AeJ = c8by.A08;
        if (interfaceC22021AeJ != null) {
            ((C8LV) c8by.A0j.A00.get()).A02(interfaceC22021AeJ);
        }
        c8by.A08 = null;
        c8by.A00 = 0L;
        c8by.A0G = false;
        C24750yX.A0G(A1p, 0);
        ScheduledFuture scheduledFuture2 = c8by.A0C;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
            c8by.A0C = null;
        }
        c8by.A0H = false;
        C8CC c8cc = c8by.A1T;
        c8cc.A00 = null;
        c8cc.A01 = false;
        C8LI c8li = (C8LI) c8by.A1j.get();
        c8li.A02 = null;
        c8li.A01 = null;
        c8li.A00 = null;
        C8LJ c8lj = (C8LJ) c8by.A1i.get();
        c8lj.A02 = 0L;
        c8lj.A01 = 0L;
        C176318La c176318La = c8by.A05;
        if (c176318La != null && (scheduledFuture = c176318La.A00) != null) {
            scheduledFuture.cancel(false);
            c176318La.A00 = null;
        }
        C4GG it = A06(c8by).iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            ((C4I1) next).A04();
        }
    }

    public static final void A0P(C8BY c8by, SettableFuture settableFuture, Integer num, String str, boolean z) {
        C40531pn c40531pn = c8by.A1W;
        c40531pn.A0C(num == C0RG.A01);
        Integer num2 = C0RG.A00;
        if (num == num2) {
            c8by.A0X();
        }
        settableFuture.set(num == num2 ? C8FE.A04 : C8FE.A03);
        c8by.A0U(num, str, z);
        C8oM.A01(A02(c8by)).BKZ(c40531pn.A0A).AHB("video_toggle_set_video_state_step");
        c8by.A1E.A00.get();
    }

    public static final void A0Q(C8BY c8by, Runnable runnable) {
        Future futureSubmit = ((ExecutorService) c8by.A1N.A00.get()).submit(runnable, null);
        C24750yX.A0C(futureSubmit);
        C1E6.A0E(new C190358xp(6), (ListenableFuture) futureSubmit, C1E5.A01);
    }

    public static final void A0R(C8BY c8by, String str) {
        C0M4 c0m4 = c8by.A0X;
        State stateA03 = AbstractC186988qx.A03(c0m4.get());
        CallModel callModelA00 = C8QN.A00(c0m4);
        AbstractC78323kT.A00(EnumC78313kS.A02, null, stateA03.localCallId, callModelA00 != null ? callModelA00.sharedCallId : null, C5YT.A00(new Map.Entry[]{new AbstractMap.SimpleEntry("abort_reason", str)}));
    }

    /* JADX WARN: Removed duplicated region for block: B:393:0x031e A[Catch: all -> 0x0655, TRY_LEAVE, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0366 A[Catch: all -> 0x0655, TRY_LEAVE, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03d7 A[Catch: all -> 0x0655, TRY_LEAVE, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0461 A[Catch: all -> 0x0655, TRY_LEAVE, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0542 A[Catch: all -> 0x0655, TRY_LEAVE, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x055f A[Catch: all -> 0x0655, TRY_LEAVE, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x058a A[Catch: all -> 0x0655, TRY_LEAVE, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x05a2 A[Catch: all -> 0x0655, TRY_ENTER, TryCatch #0 {all -> 0x0655, blocks: (B:331:0x01ea, B:333:0x01f0, B:356:0x0280, B:501:0x062b, B:504:0x0636, B:505:0x0639, B:357:0x0283, B:359:0x0289, B:364:0x02a9, B:365:0x02ac, B:367:0x02b0, B:379:0x02f8, B:390:0x0315, B:387:0x030b, B:391:0x0318, B:393:0x031e, B:397:0x035d, B:398:0x0360, B:400:0x0366, B:411:0x03d0, B:412:0x03d3, B:414:0x03d7, B:426:0x043c, B:437:0x045a, B:434:0x044d, B:438:0x045d, B:440:0x0461, B:465:0x0539, B:466:0x053c, B:468:0x0542, B:470:0x0556, B:471:0x0559, B:473:0x055f, B:475:0x0581, B:476:0x0584, B:478:0x058a, B:481:0x05a2, B:483:0x05a8, B:487:0x05e3, B:488:0x05e6, B:490:0x05ec, B:492:0x060e, B:493:0x0611, B:495:0x0617, B:497:0x0624, B:368:0x02ba, B:370:0x02c2, B:378:0x02de, B:380:0x02fa, B:382:0x0301, B:381:0x02ff, B:371:0x02c7, B:373:0x02cd, B:375:0x02d1, B:376:0x02d6, B:384:0x0305, B:385:0x0309, B:334:0x01f8, B:336:0x0202, B:337:0x0214, B:339:0x0222, B:341:0x0230, B:343:0x023a, B:345:0x024b, B:346:0x024d, B:347:0x025e, B:348:0x0261, B:349:0x0274, B:351:0x0277, B:352:0x0278, B:480:0x05a1, B:499:0x0629, B:360:0x0291, B:362:0x02a4, B:363:0x02a7, B:394:0x0326, B:396:0x0349, B:401:0x036e, B:403:0x0372, B:404:0x0382, B:406:0x0399, B:408:0x03b7, B:410:0x03cd, B:441:0x0469, B:443:0x0476, B:445:0x047e, B:446:0x0483, B:448:0x04ab, B:450:0x04be, B:452:0x04ca, B:453:0x04cd, B:455:0x04e0, B:457:0x04e8, B:458:0x052b, B:460:0x0534, B:454:0x04d5, B:469:0x054a, B:474:0x0567, B:479:0x0592, B:484:0x05b0, B:486:0x05c3, B:491:0x05f4, B:496:0x061f, B:415:0x03e1, B:417:0x03e9, B:425:0x0405, B:428:0x0441, B:429:0x0445, B:418:0x03ee, B:420:0x03f4, B:422:0x03f8, B:423:0x03fd, B:431:0x0449, B:432:0x044b), top: B:514:0x01ea, inners: #4, #5, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0S(C8BY c8by, String str, String str2, int i) {
        long j;
        boolean zA0F;
        int i2;
        Object obj;
        Object obj2;
        boolean zA00;
        Boolean bool;
        Object obj3;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        String str3 = str2;
        InterfaceC22288Aj8 interfaceC22288Aj8 = c8by.A1R;
        C191188zH.A03((C191188zH) interfaceC22288Aj8, "ENGINE", "ENDED", null);
        ScheduledFuture scheduledFuture = c8by.A0C;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c8by.A0C = null;
        }
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A07("MessengerWebrtcUiHandler", "hideCallUIInternal local_call_id=%s: %d", str3, Integer.valueOf(i));
        if (i == 11) {
            ((C133746Pz) c8by.A0b.get()).A02(new C152387Av(2132035432));
        }
        C40531pn c40531pn = c8by.A1W;
        if (c40531pn.A00 != 0) {
            if (c8by.A00 != 0) {
                c78353kW.A05("MessengerWebrtcUiHandler", "unsetPeerVideoRenderer %s", null);
                synchronized (c8by) {
                }
                c8by.A00 = 0L;
            }
            if (i != 0 && i != 3) {
                ((C82503sC) C273418w.A0D(c8by.A0e)).A02 = true;
            }
            c8by.A0d();
            InterfaceC22021AeJ interfaceC22021AeJ = c8by.A08;
            if (interfaceC22021AeJ != null) {
                ((C8LV) C273418w.A0D(c8by.A0j)).A02(interfaceC22021AeJ);
            }
            C4EB c4eb = c8by.A04;
            if (c4eb != null) {
                c4eb.DGl();
            }
            c8by.A04 = null;
            C4EB c4eb2 = c8by.A03;
            if (c4eb2 != null) {
                c4eb2.DGl();
            }
            c8by.A03 = null;
            ((C8CD) C273418w.A0D(c8by.A0s)).A00();
            if (c8by.A0F && c8by.A01 != null) {
                C56952gp c56952gp = (C56952gp) C273418w.A0D(c8by.A1K);
                if (c56952gp != null) {
                    c56952gp.A09(c8by.A01, 0);
                }
                c8by.A0F = false;
            }
            C176318La c176318La = c8by.A05;
            if (c176318La != null) {
                AbstractC165627oS.A0j(c176318La.A08).A0B();
            }
            c8by.A05 = null;
            c8by.A07.A02(false);
            if (c40531pn.A0U) {
                c40531pn.A0U = false;
                C40531pn.A00(AG4.A00, c40531pn);
            }
            c40531pn.A01 = i;
            c40531pn.A0C = str;
            ((AGZ) c8by.A1g.get()).A05.onCallEnded();
            MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) C273418w.A0D(c8by.A0x);
            FbUserSession fbUserSession = c8by.A0O;
            C24750yX.A0G(fbUserSession, 0);
            messagingStateChangePerformanceLogger.A0W = false;
            MessagingStateChangePerformanceLogger.A08(messagingStateChangePerformanceLogger, (short) 3);
            MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, C18M.A00(2085));
            C8MR c8mr = (C8MR) C273418w.A0D(c8by.A0f);
            if (C18N.A1X((InterfaceC88924Cq) ((C95074ch) c8mr.A06.get()).A00.get(), 36310808870716903L)) {
                C18N.A14(c8mr.A07).execute(new ARA(fbUserSession, c8mr));
            }
            ((C8BX) c8by.A1h.get()).A03.clear();
            c8by.A0B = ImmutableList.m410of();
            ((C8GQ) c8by.A0R.get()).A02(AbstractC10760Rg.A0Z("MessengerWebrtcUiHandler", "_hide_call_ui"));
            AbstractC93754aD.A0I(c8by.A1M).removeCallbacks(c8by.A1a);
            Intent intent = new Intent();
            intent.setAction("com.facebook.rtc.fbwebrtc.CALL_STATUS_AND_DURATION_UPDATE");
            ((C49Y) C273418w.A0D(c8by.A0u)).Cur(intent);
            c8by.A0A();
            A0M(c8by, 0);
            ((C97354h6) C273418w.A0D(c8by.A14)).A00(c40531pn.BV1());
            ImmutableList immutableListA06 = A06(c8by);
            if (!immutableListA06.isEmpty()) {
                C4GG c4ggA0e = C18N.A0e(immutableListA06);
                loop0: while (true) {
                    while (c4ggA0e.hasNext()) {
                        boolean z = ((C4I1) C18N.A0o(c4ggA0e)).A0C(str == null ? "" : str, i) || z;
                    }
                }
            }
            if (str3 == null) {
                str3 = AbstractC186988qx.A03(c8by.A0X.get()).localCallId;
            }
            C8Le c8Le = A03(c8by).A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c8Le.A0c;
            c1ye.A05("rtc.calllifecycle.CallLifecyclePluginInterfaceSpec", "onCallEnded");
            try {
                try {
                    if (C8Le.A00(c8Le)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("rtc.calllifecycle.callaudio.CallAudioCallLifecycle", "onCallEnded");
                        try {
                            CallAudioCallLifecycle callAudioCallLifecycle = c8Le.A01;
                            if (C18P.A1Z(callAudioCallLifecycle.A0L)) {
                                C8NE c8ne = (C8NE) C273418w.A0D(callAudioCallLifecycle.A0C);
                                C176358Li c176358Li = callAudioCallLifecycle.A0K;
                                C24750yX.A0G(c176358Li, 0);
                                c8ne.A00.remove(c176358Li);
                            }
                            C0M4 c0m4 = callAudioCallLifecycle.A08.A00;
                            if (AbstractC165627oS.A0u(c0m4).A02 <= 0 || C24750yX.areEqual(AbstractC165627oS.A0u(c0m4).A0j, "") || AbstractC165627oS.A0u(c0m4).A01 == 22) {
                                C0M4 c0m42 = callAudioCallLifecycle.A05.A00;
                                ((C176398Lm) c0m42.get()).A06();
                                C176398Lm c176398Lm = (C176398Lm) c0m42.get();
                                synchronized (c176398Lm) {
                                    try {
                                        c176398Lm.A00 = null;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                CallAudioCallLifecycle.A00(callAudioCallLifecycle);
                            } else {
                                int i3 = AbstractC165627oS.A0u(c0m4).A01;
                                C8o0 c8o0 = (C8o0) C273418w.A0D(callAudioCallLifecycle.A0I);
                                ((C176398Lm) C273418w.A0D(callAudioCallLifecycle.A05)).A08(i3 == 7 ? c8o0.A04 : c8o0.A05, new C50888OgQ(callAudioCallLifecycle, 3));
                            }
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if (C8Le.A04(c8Le)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("rtc.calllifecycle.fetchthreadmodel.FetchThreadModelCallLifecycle", "onCallEnded");
                        FetchThreadModelCallLifecycle fetchThreadModelCallLifecycle = c8Le.A08;
                        ((C40531pn) C273418w.A0D(fetchThreadModelCallLifecycle.A02)).CpX(fetchThreadModelCallLifecycle.A03);
                        C4EB c4eb3 = fetchThreadModelCallLifecycle.A00;
                        if (c4eb3 != null) {
                            c4eb3.DGl();
                        }
                        fetchThreadModelCallLifecycle.A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (c8Le.A0M == null) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A02("rtc.calllifecycle.moderatorcontrols.ModeratorControlsCallLifecycle");
                        try {
                            try {
                                Boolean boolBZU = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                                if (boolBZU != null) {
                                    zA002 = boolBZU.booleanValue();
                                } else {
                                    int i4 = C1Y5.A00;
                                    zA002 = (C8Lg.A00 != i4 || (bool2 = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicIntegerA15, i4) : bool2.booleanValue();
                                }
                                if (zA002) {
                                    Context context = c8Le.A0Z;
                                    FbUserSession fbUserSession2 = c8Le.A0a;
                                    C24750yX.A0G(context, 1);
                                    C24750yX.A0G(fbUserSession2, 2);
                                    ModeratorControlsCallLifecycle moderatorControlsCallLifecycle = new ModeratorControlsCallLifecycle();
                                    moderatorControlsCallLifecycle.A00 = AbstractC29061Hl.A00(context, fbUserSession2, 66074);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c8Le.A0B = moderatorControlsCallLifecycle;
                                    obj4 = C1Y5.A02;
                                } else {
                                    obj4 = C1Y5.A03;
                                }
                                c8Le.A0M = obj4;
                                C18P.A17(c1ye);
                                obj = c8Le.A0M;
                                obj2 = C1Y5.A03;
                                if (obj != obj2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.moderatorcontrols.ModeratorControlsCallLifecycle", "onCallEnded");
                                    C8MN c8mn = (C8MN) C273418w.A0D(c8Le.A0B.A00);
                                    c8mn.A03 = false;
                                    c8mn.A01 = new C8MO();
                                    ((C200919g4) C273418w.A0D(c8mn.A06)).A00 = RegularImmutableMap.A03;
                                    if (c8mn.A02) {
                                        C8JY c8jy = (C8JY) C273418w.A0D(c8mn.A05);
                                        C8MP c8mp = c8mn.A0G;
                                        C24750yX.A0G(c8mp, 0);
                                        c8jy.A01.remove(c8mp);
                                        c8mn.A02 = false;
                                    }
                                    C18P.A18(c1ye);
                                }
                                if (C8Le.A08(c8Le)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.rsys.RsysCallLifecycle", "onCallEnded");
                                    RsysCallLifecycle rsysCallLifecycle = c8Le.A0F;
                                    if (str3 != null) {
                                        AbstractC79973nY.A01(null, str3, false).A00.invoke(new C8J2(C93O.A02));
                                    }
                                    C0M4 c0m43 = rsysCallLifecycle.A06.A00;
                                    AbstractC186988qx abstractC186988qxA0s = AbstractC165627oS.A0s(c0m43);
                                    C24750yX.A0G(abstractC186988qxA0s, 0);
                                    if (C24750yX.areEqual(str3, C8QV.A00(abstractC186988qxA0s).localCallId)) {
                                        ((C40561pr) c0m43.get()).A02(rsysCallLifecycle.A07);
                                        if (!C18P.A1Z(((C199939cn) AbstractC29061Hl.A06(rsysCallLifecycle.A03, 66907)).A01)) {
                                            CallApi callApi = (CallApi) AbstractC272018e.A05(66764);
                                            c78353kW.A05("RsysCallLifecycle", "onCallEnded: Removing rsys call", new Object[0]);
                                            if (callApi != null) {
                                                callApi.removeWhenEnded();
                                            }
                                        }
                                    }
                                    C18P.A18(c1ye);
                                }
                                if (c8Le.A0K == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A02("rtc.calllifecycle.expression.RtcExpressionCallLifecycle");
                                    try {
                                        try {
                                            Boolean boolBZU2 = c8Le.A0b.BZU("com.facebook.rtc.plugins.calllifecycle.CalllifecycleKillSwitch");
                                            if (boolBZU2 != null) {
                                                zA00 = boolBZU2.booleanValue();
                                            } else {
                                                int i5 = C1Y5.A00;
                                                zA00 = (C8Lg.A00 != i5 || (bool = C8Lg.A01) == null) ? C8Lg.A00(c1ye, atomicIntegerA15, i5) : bool.booleanValue();
                                            }
                                            if (zA00) {
                                                Context context2 = c8Le.A0Z;
                                                FbUserSession fbUserSession3 = c8Le.A0a;
                                                C24750yX.A0G(context2, 1);
                                                C24750yX.A0G(fbUserSession3, 2);
                                                RtcExpressionCallLifecycle rtcExpressionCallLifecycle = new RtcExpressionCallLifecycle();
                                                rtcExpressionCallLifecycle.A00 = fbUserSession3;
                                                rtcExpressionCallLifecycle.A04 = C273318u.A00(66454);
                                                rtcExpressionCallLifecycle.A01 = AbstractC29061Hl.A02(fbUserSession3, 66451);
                                                rtcExpressionCallLifecycle.A02 = C273318u.A01(context2, 66397);
                                                rtcExpressionCallLifecycle.A03 = C273318u.A01(context2, 66872);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c8Le.A07 = rtcExpressionCallLifecycle;
                                                obj3 = C1Y5.A02;
                                            } else {
                                                obj3 = obj2;
                                            }
                                            c8Le.A0K = obj3;
                                            C18P.A17(c1ye);
                                        } finally {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                            }
                                            i2 = -1763805368;
                                            C0CT.A00(j, i2);
                                            throw th;
                                        }
                                    } catch (Exception e2) {
                                        c8Le.A0K = obj2;
                                        throw e2;
                                    }
                                }
                                if (c8Le.A0K != obj2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.expression.RtcExpressionCallLifecycle", "onCallEnded");
                                    RtcExpressionCallLifecycle rtcExpressionCallLifecycle2 = c8Le.A07;
                                    C273418w.A0G(rtcExpressionCallLifecycle2.A04);
                                    if (C123995sc.A00()) {
                                        InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(rtcExpressionCallLifecycle2.A01);
                                        if (interfaceC22260AigA00 != null) {
                                            interfaceC22260AigA00.CoE(C0RG.A15);
                                        }
                                        C209659yG c209659yG = (C209659yG) C273418w.A0D(rtcExpressionCallLifecycle2.A03);
                                        C24750yX.A0G(rtcExpressionCallLifecycle2.A00, 0);
                                        InterfaceC76673fl interfaceC76673fl = c209659yG.A03;
                                        C205379ol c205379ol = (C205379ol) AbstractC272018e.A09(interfaceC76673fl, 67101);
                                        C1BN.A0G(AbstractC272018e.A09(interfaceC76673fl, 65552));
                                        if (!c209659yG.A06() || C18N.A1X((InterfaceC88924Cq) c205379ol.A00.get(), 36316577007938790L)) {
                                            C207309sf c207309sf = c209659yG.A01;
                                            if (c207309sf.A02 > 0) {
                                                c209659yG.A02.A01(c209659yG.A02(), null, Boolean.valueOf(c209659yG.A06()), null, null, null, null, c209659yG.A03(), AbstractC202019iG.A00(C0RG.A03), "", "", "", "", "", "", null, "", null, c209659yG.A01(), -1, c207309sf.A02);
                                            }
                                            synchronized (c207309sf) {
                                                try {
                                                    c207309sf.A00 = 0;
                                                    c207309sf.A02 = 0L;
                                                    c207309sf.A01 = -1L;
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                        }
                                        C8QT c8qt = (C8QT) C273418w.A0D(rtcExpressionCallLifecycle2.A01);
                                        InterfaceC22250AiV interfaceC22250AiV = c8qt.A01;
                                        if (interfaceC22250AiV != null) {
                                            interfaceC22250AiV.destroy();
                                        }
                                        c8qt.A01 = null;
                                        c8qt.A02 = null;
                                        c8qt.A00 = null;
                                        c8qt.A03 = null;
                                    }
                                    ((C177158Rg) C273418w.A0D(rtcExpressionCallLifecycle2.A02)).A00 = null;
                                    C18P.A18(c1ye);
                                }
                                if (C8Le.A02(c8Le)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.cowatchad.CowatchAdControllerManager", "onCallEnded");
                                    ((C205649pF) C273418w.A0D(c8Le.A04.A00)).A00 = null;
                                    C18P.A18(c1ye);
                                }
                                if (C8Le.A05(c8Le)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.logging.LoggingCallLifecycle", "onCallEnded");
                                    ((C174278Bu) C273418w.A0D(c8Le.A09.A02)).A01().A00.A00.markerEnd(887567994, (short) 2);
                                    C18P.A18(c1ye);
                                }
                                if (!C8Le.A06(c8Le)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.mediastream.SUPVideoCallingCallLifecycle", "onCallEnded");
                                    AbstractC95744e2.A01.A00("SUPVideoCallingCallLifecycle", "onCallEnd - tear down shared state");
                                    throw AnonymousClass001.A0R("mediaStreamSharedState$delegate");
                                }
                                if (C8Le.A07(c8Le)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.preinflation.PreinflationCallLifecycle", "onCallEnded");
                                    PreinflationCallLifecycle preinflationCallLifecycle = c8Le.A0E;
                                    FbUserSession fbUserSession4 = preinflationCallLifecycle.A01;
                                    if (C18N.A1X(C1CO.A08(), 36323895632286550L)) {
                                        AbstractC29061Hl.A04(preinflationCallLifecycle.A00, fbUserSession4, 164043);
                                        c78353kW.A05("RtcPreInflateHelper", "clearing cache", new Object[0]);
                                        ((SparseArray) AbstractC41558Jja.A02.A00.getValue()).clear();
                                    }
                                    C18P.A18(c1ye);
                                }
                                if (C8Le.A03(c8Le)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.criticalpath.CriticalPathCallLifecycle", "onCallEnded");
                                    ((C29321Iv) C273418w.A0D(((C205959pq) C273418w.A0D(c8Le.A05.A00)).A00)).A05(144192964, (short) 2);
                                    C18P.A18(c1ye);
                                }
                                if (C8Le.A09(c8Le)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("rtc.calllifecycle.voicemail.VoicemailCallLifecycle", "onCallEnded");
                                    VoicemailCallLifecycle.A00(c8Le.A0G);
                                    C18P.A18(c1ye);
                                }
                                c1ye.A00();
                                c8by.A0K = null;
                                c40531pn.A06(null);
                                c40531pn.A07(C0RG.A01);
                                if (c8by.A0v()) {
                                    return;
                                }
                                interfaceC22288Aj8.ARU("BACKGROUND");
                                return;
                            } catch (Exception e3) {
                                c8Le.A0M = C1Y5.A03;
                                throw e3;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i2 = -1763805368;
                            C0CT.A00(j, i2);
                            throw th;
                        }
                    }
                    obj = c8Le.A0M;
                    obj2 = C1Y5.A03;
                    if (obj != obj2) {
                    }
                    if (C8Le.A08(c8Le)) {
                    }
                    if (c8Le.A0K == null) {
                    }
                    if (c8Le.A0K != obj2) {
                    }
                    if (C8Le.A02(c8Le)) {
                    }
                    if (C8Le.A05(c8Le)) {
                    }
                    if (!C8Le.A06(c8Le)) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (!zA0F) {
                        throw th;
                    }
                    i2 = 820237276;
                }
                C0CT.A00(j, i2);
                throw th;
            } catch (Throwable th5) {
                c1ye.A00();
                throw th5;
            }
        }
    }

    public static final void A0T(C8BY c8by, boolean z) {
        A00(c8by).A07();
        InterfaceC186898qn interfaceC186898qn = c8by.A06;
        if (interfaceC186898qn == null) {
            throw AnonymousClass001.A0O();
        }
        C8CA c8ca = C8CA.A03;
        interfaceC186898qn.DHc(c8ca);
        C0M4 c0m4 = c8by.A1M.A00;
        ((Handler) c0m4.get()).post(c8by.A1a);
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A07("MessengerWebrtcUiHandler", "starting audio route healer", new Object[0]);
        c8by.A0A();
        if (!((C174148Bf) c8by.A1J.A00.get()).A01() && ((C174218Bn) c8by.A0T.get()).A08) {
            ((Handler) c0m4.get()).postDelayed(c8by.A1Z, 1000L);
        }
        A0M(c8by, 4);
        c78353kW.A07("MessengerWebrtcUiHandler", "SwitchToStreamingUI", new Object[0]);
        C191188zH.A03((C191188zH) c8by.A1R, "ENGINE", "CONNECTING", null);
        C40531pn c40531pn = c8by.A1W;
        ((C97354h6) c8by.A14.A00.get()).A00(c40531pn.BV1());
        if (c8by.A0F) {
            C273418w.A06(c8by.A0o).DBI("MessengerWebrtcUiHandler", "Missed unregistering PhoneStateListener.");
        }
        if (!C5VI.A01(c8by.A0M)) {
            PhoneStateListener c191498zt = c8by.A01;
            if (c191498zt == null) {
                c191498zt = new C191498zt(c8by, 1);
                c8by.A01 = c191498zt;
            }
            C56952gp c56952gp = (C56952gp) c8by.A1K.A00.get();
            if (c56952gp != null) {
                c56952gp.A09(c191498zt, 288);
            }
            c8by.A0F = true;
        }
        ThreadKey threadKey = c40531pn.A05;
        if (threadKey != null) {
            C0M4 c0m42 = c8by.A0U;
            if (c0m42.get() != null) {
                C0M4 c0m43 = ((C8KX) c0m42.get()).A02.A00;
                ((AnonymousClass531) c0m43.get()).A09(threadKey.toString(), 10041);
                ((AnonymousClass531) c0m43.get()).A09(String.valueOf(threadKey.A0w()), 10088);
            }
        }
        c40531pn.A0E(z);
        if (!c40531pn.A0S) {
            c8by.A0d();
            interfaceC186898qn.DHc(c8ca);
            if (!z) {
                ((C8CD) C273418w.A0D(c8by.A0s)).A04("MessengerWebrtcUiHandler");
            }
            CallModel callModelA01 = C8QN.A01(((C40561pr) c8by.A0X.get()).A01());
            if (callModelA01 == null || !C8R2.A0G(callModelA01)) {
                final C176398Lm c176398LmA00 = A00(c8by);
                final C185568o1 c185568o1 = ((C8o0) c8by.A1L.A00.get()).A0B;
                synchronized (c176398LmA00) {
                    C24750yX.A0G(c185568o1, 0);
                    Runnable runnable = c176398LmA00.A01;
                    if (runnable != null) {
                        c176398LmA00.A02.removeCallbacks(runnable);
                        c176398LmA00.A01 = null;
                    }
                    Runnable runnable2 = new Runnable() { // from class: X.98t
                        public static final String __redex_internal_original_name = "RtcAudioHandler$playDelayed$$inlined$Runnable$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C176398Lm c176398Lm = c176398LmA00;
                            C185568o1 c185568o12 = c185568o1;
                            AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                            c176398Lm.A09(c185568o12, true);
                        }
                    };
                    c176398LmA00.A01 = runnable2;
                    c176398LmA00.A02.postDelayed(runnable2, 2000L);
                }
            }
        }
        C4GG it = A06(c8by).iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            ((C4I1) next).A05();
        }
    }

    @Deprecated(message = "")
    private void A0U(Integer num, String str, boolean z) {
        Function1 function1;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(str, 1);
        C40531pn c40531pn = this.A1W;
        if (c40531pn.A09 != num) {
            Integer num2 = C0RG.A00;
            if (num == num2 && (!((C8GQ) this.A0R.get()).A02.isEmpty())) {
                return;
            }
            if (num == num2) {
                C0M4 c0m4 = this.A1G.A00;
                if (!((L77) c0m4.get()).A09(new String[]{"android.permission.CAMERA"})) {
                    AbstractC165607oQ.A1T(C78343kV.A03, "MessengerWebrtcUiHandler", "requestSetLocalVideoState STARTED without camera permission granted.");
                    return;
                }
                if ((!A0v() || !c40531pn.BV1()) && !z) {
                    if (((L77) c0m4.get()).A09(new String[]{"android.permission.CAMERA"})) {
                        A0j(C0RG.A0C, str);
                        return;
                    }
                    return;
                }
                A0X();
            }
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 != null && (function1 = c80113nmA00.A00) != null) {
                int iIntValue = num.intValue();
                function1.invoke(new C8J2(iIntValue != 0 ? iIntValue != 2 ? C93O.A02 : C93O.A04 : C93O.A03));
            }
            C8QT c8qt = (C8QT) this.A0S.get();
            boolean z2 = num == num2;
            InterfaceC22250AiV interfaceC22250AiV = c8qt.A01;
            if (interfaceC22250AiV != null) {
                if (z2) {
                    interfaceC22250AiV.start();
                } else {
                    interfaceC22250AiV.stop();
                }
            }
            Integer num3 = c40531pn.A09;
            c40531pn.A07(num);
            C78343kV.A03.A05("MessengerWebrtcUiHandler", "requestSetLocalVideoState: %s->%s (%s)", C8FG.A00(num3), C8FG.A00(num), str);
        }
    }

    public static final boolean A0V(Activity activity, C8BY c8by, String[] strArr) {
        for (String str : strArr) {
            C0M4 c0m4 = c8by.A1G.A00;
            if (!((L77) c0m4.get()).A08(str) && !((L77) c0m4.get()).A05(activity, str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A0W(C8BY c8by) {
        InterfaceC22240AiK interfaceC22240AiK = c8by.A0A;
        return (interfaceC22240AiK != null ? interfaceC22240AiK.AmN() : null) == C0RG.A0C;
    }

    private final synchronized InterfaceC22250AiV A0X() {
        InterfaceC22250AiV interfaceC22250AiV;
        InterfaceC22250AiV aau;
        InterfaceC22250AiV r4g;
        C0M4 c0m4 = this.A0S;
        interfaceC22250AiV = ((C8QT) c0m4.get()).A01;
        if (interfaceC22250AiV == null) {
            CallModel callModelA01 = C8QN.A01(((C40561pr) this.A0X.get()).A01());
            C8QT c8qt = (C8QT) c0m4.get();
            int size = C8R2.A0A(callModelA01, true).size();
            C02M.A05("RtcCameraViewCoordinatorManager.init", -2015572858);
            c8qt.A00 = this;
            c8qt.A03 = this;
            FbUserSession fbUserSession = c8qt.A05;
            ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36313587710500254L);
            C0M4 c0m42 = c8qt.A06.A00;
            if (((C177158Rg) c0m42.get()).A08()) {
                AbstractC272018e.A05(148431);
                Context context = c8qt.A04;
                C24750yX.A0B(context);
                r4g = QSk.A00(context, fbUserSession, this, this, size);
            } else {
                c0m42.get();
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                AbstractC272018e.A05(66454);
                if (C123995sc.A00()) {
                    if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36322620026670248L)) {
                        C273418w.A0G(c8qt.A07);
                        r4g = new R4G(c8qt.A04, fbUserSession, this, size);
                    }
                }
                c0m42.get();
                AbstractC272018e.A05(66454);
                if (C123995sc.A00()) {
                    Context context2 = c8qt.A04;
                    C24750yX.A0B(context2);
                    aau = new C8CV(context2, fbUserSession, this, this, size);
                } else {
                    aau = new AAU(c8qt.A04, fbUserSession, this, this, size);
                }
                r4g = aau;
            }
            c8qt.A01 = r4g;
            C02M.A00(76622158);
            interfaceC22250AiV = c8qt.A01;
            if (interfaceC22250AiV == null) {
                throw AnonymousClass001.A0O();
            }
        }
        return interfaceC22250AiV;
    }

    public InterfaceC186898qn A0Y() {
        InterfaceC186898qn interfaceC186898qn = this.A06;
        if (interfaceC186898qn != null) {
            return interfaceC186898qn;
        }
        throw AnonymousClass001.A0O();
    }

    public ListenableFuture A0Z() {
        ListenableFuture listenableFutureDEN;
        int i;
        C8CC c8cc = this.A1T;
        boolean z = false;
        if (c8cc.A01()) {
            FbUserSession fbUserSession = c8cc.A03;
            CallModel callModelA01 = AbstractC186988qx.A01(AbstractC165627oS.A0t(fbUserSession));
            if (C8R2.A0K(callModelA01) && callModelA01 != null && ((i = callModelA01.inCallState) == 1 || i == 4 || i == 2)) {
                z = true;
            }
            c8cc.A01 = !c8cc.A01;
            C273418w c273418wA0S = AbstractC165607oQ.A0S(fbUserSession);
            if (z || AbstractC165637oT.A1Y(c273418wA0S)) {
                C8BY c8by = c8cc.A04.A00;
                C4GG c4ggA0e = C18N.A0e(((C40591pv) AbstractC165617oR.A0o(c8by.A0Y)).A00());
                while (c4ggA0e.hasNext()) {
                    ((C4I1) C18N.A0o(c4ggA0e)).A02();
                }
                listenableFutureDEN = c8by.A0X().DEN(null);
            } else {
                listenableFutureDEN = C1E6.A06();
            }
        } else {
            listenableFutureDEN = AbstractC165617oR.A0h(new CameraStateException(0, "Device does not have multiple cameras"));
        }
        C24750yX.A0C(listenableFutureDEN);
        return listenableFutureDEN;
    }

    public ListenableFuture A0a(Collection collection) {
        C40531pn c40531pn = this.A1W;
        if (c40531pn.A07 == null) {
            C78343kV.A03.A08("MessengerWebrtcUiHandler", "Trying to remove participants from a null conference call object", new Object[0]);
            return AbstractC165617oR.A0h(AnonymousClass001.A0P("Trying to remove participants from a null conference call object"));
        }
        boolean zA01 = C0DB.A01(collection);
        C78353kW c78353kW = C78343kV.A03;
        if (zA01) {
            c78353kW.A08("MessengerWebrtcUiHandler", "Attempted to remove an empty list of userIds", new Object[0]);
            return C1E6.A06();
        }
        c78353kW.A05("MessengerWebrtcUiHandler", "Removing %s from conference call", collection.toString());
        C8LM c8lm = c40531pn.A07;
        if (c8lm != null) {
            return C8LM.A01(c8lm, new AOC(c8lm, AnonymousClass001.A0v(collection)));
        }
        throw AnonymousClass001.A0O();
    }

    public void A0b() {
        InterfaceC22336Ajx interfaceC22336AjxA03;
        String str;
        InterfaceC22224Ai1 interfaceC22224Ai1A01 = C8oM.A01(A02(this));
        C40531pn c40531pn = this.A1W;
        interfaceC22224Ai1A01.BKZ(c40531pn.A0A).Bir("WebrtcUiHandler_acceptCallWithoutVideo");
        if (c40531pn.A00 != 2) {
            interfaceC22336AjxA03 = C8oM.A03(c40531pn, this);
            str = "accept_call_without_video_no_call_to_accept";
        } else {
            C0M4 c0m4 = this.A0Z;
            if (!((C8JU) c0m4.get()).A03()) {
                C191188zH.A03((C191188zH) this.A1R, "ENGINE", "CALL_ANSWERED", null);
                A0M(this, 3);
                C8LM c8lm = c40531pn.A07;
                if (c8lm == null) {
                    A0R(this, "join audio conference call: no conference");
                    C8oM.A03(c40531pn, this).ATA("joinAudioConferenceCall_no_conference");
                } else {
                    C8LM.A00(c8lm, new C191328zV(c8lm, false));
                    A0D(c8lm, this, false);
                    A0T(this, c40531pn.A0V);
                }
                C8oM.A03(c40531pn, this).Bip("WebrtcUiHandler_acceptCallWithoutVideo", null);
                return;
            }
            interfaceC22336AjxA03 = C8oM.A03(c40531pn, this);
            Integer num = ((C8JU) c0m4.get()).A01;
            C24750yX.A0G(num, 0);
            int iIntValue = num.intValue();
            str = iIntValue != 1 ? iIntValue != 0 ? "accept_call_without_video_failed_safety_warning_controller" : "accept_call_without_video_failed_blocked_user" : "accept_call_with_video_failed_restricted_user";
        }
        interfaceC22336AjxA03.ATA(str);
    }

    public void A0c() {
        C40531pn c40531pn = this.A1W;
        c40531pn.A0H = true;
        c40531pn.A0B(false);
        A0e(1, "Cancelled delayed group call");
        RtcCallStartParams rtcCallStartParams = c40531pn.A08;
        if (rtcCallStartParams != null) {
            C174218Bn c174218Bn = (C174218Bn) this.A0T.get();
            String str = rtcCallStartParams.A0E;
            C24750yX.A0C(str);
            c174218Bn.A0A(str);
        }
        A0H(this);
    }

    @NeverInline
    public void A0d() {
        C78343kV.A03.A07("MessengerWebrtcUiHandler", "Stop ring or vibrate", new Object[0]);
        A00(this).A07();
        ((Vibrator) this.A1O.A00.get()).cancel();
    }

    @Deprecated(message = "")
    public void A0e(int i, String str) {
        ScheduledFuture scheduledFuture;
        C24750yX.A0G(str, 1);
        FbUserSession fbUserSession = this.A0O;
        if (C18N.A1X(C1CO.A08(), 36321073838638337L)) {
            ((C176998Qn) AbstractC29061Hl.A06(fbUserSession, 68193)).A02();
        }
        InterfaceC22288Aj8 interfaceC22288Aj8 = this.A1R;
        C191188zH.A03((C191188zH) interfaceC22288Aj8, "ENGINE", "REQUEST_END", null);
        C176318La c176318La = this.A05;
        if (c176318La != null && (scheduledFuture = c176318La.A00) != null) {
            scheduledFuture.cancel(false);
            c176318La.A00 = null;
        }
        C40531pn c40531pn = this.A1W;
        C8LM c8lm = c40531pn.A07;
        if (c8lm != null) {
            C8LM.A00(c8lm, new AO6(c8lm, str, i));
        } else if (c40531pn.A0T) {
            A0C(null, "call ended while pending start", i, false);
        } else {
            InterfaceC22240AiK interfaceC22240AiK = this.A0A;
            if (interfaceC22240AiK != null) {
                interfaceC22240AiK.ARJ(str, i);
            }
        }
        if ("Auto end call is true".equals(str) && !AbstractC186988qx.A03(this.A0X.get()).isActive) {
            interfaceC22288Aj8.ARU("END_CALL_REQUESTED");
        }
        ((C175468Ha) this.A0W.get()).A0I.clear();
    }

    public void A0f(Activity activity) {
        C1E6.A0D(new C8sM(this, 13), A07(activity, this, null, C0RG.A00, AbstractC10760Rg.A0Z("MessengerWebrtcUiHandler", "_accept_call_with_video"), false));
    }

    public void A0g(InterfaceC22266Aim interfaceC22266Aim, String str, int i, boolean z) {
        C78343kV.A03.A05("MessengerWebrtcUiHandler", AbstractC10760Rg.A0Z("CallUpdateReceived.onCallEnded: ", ((C8LA) interfaceC22266Aim).A00.Awk()), new Object[0]);
        A0C(interfaceC22266Aim, str, i, z);
        ((InterfaceC186898qn) this.A07.A05.get()).BsZ();
    }

    public void A0h(C4I1 c4i1) {
        C24750yX.A0G(c4i1, 0);
        ((C40591pv) this.A0Y.get()).A02(c4i1);
    }

    public void A0i(C4I1 c4i1, WebrtcUiHandlerListenerParams webrtcUiHandlerListenerParams) {
        C80113nm c80113nmA00;
        CryptoE2eeModel cryptoE2eeModel;
        C24750yX.A0G(c4i1, 0);
        ((C40591pv) this.A0Y.get()).A01(c4i1);
        if (webrtcUiHandlerListenerParams == null || !webrtcUiHandlerListenerParams.A00 || (c80113nmA00 = AbstractC79973nY.A00()) == null || (cryptoE2eeModel = (CryptoE2eeModel) ((C80023nd) c80113nmA00.AqB().invoke()).A00(CryptoE2eeModel.class)) == null || cryptoE2eeModel.mode != 2) {
            return;
        }
        A0F(cryptoE2eeModel, this);
    }

    public void A0j(Integer num, String str) {
        C24750yX.A0G(num, 0);
        A0U(num, str, false);
    }

    public void A0k(Integer num, String str, Collection collection) {
        C24750yX.A0G(num, 1);
        C8LM c8lm = this.A1W.A07;
        if (c8lm == null) {
            C78343kV.A03.A08("MessengerWebrtcUiHandler", "Trying to respond to approval for a participant from a null conference call object", new Object[0]);
            return;
        }
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("MessengerWebrtcUiHandler", "Responding to approval request from users: %s", collection.toString());
        Integer num2 = C0RG.A01;
        C8JM c8jm = (C8JM) this.A0c.get();
        String str2 = num == num2 ? "tapped_approve_join_request" : "tapped_decline_join_request";
        C56332fO c56332fOA00 = C8JM.A00(c8jm, str2);
        String strA02 = C8JM.A02(c8jm);
        if (c56332fOA00 != null) {
            c56332fOA00.A0C("links_link_url", strA02);
            c56332fOA00.A0D("targeted_user_ids", ImmutableList.copyOf(collection));
            c56332fOA00.A0C("links_surface", str);
            c56332fOA00.Beo();
        }
        c78353kW.A05("VideoChatLinksAnalyticsLogger", "Event: %s., Link: %s, UserIds: %s", str2, strA02, collection);
        C8LM.A01(c8lm, new AOE(2, AnonymousClass001.A0v(collection), num, c8lm));
    }

    public void A0l(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(str);
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("MessengerWebrtcUiHandler", "Adding / Ringing users %s to call", immutableListA0y.toString());
        C40531pn c40531pn = this.A1W;
        if (c40531pn.A07 == null) {
            str2 = "Trying to invite participants to a null conference call object";
        } else {
            if (!C0DB.A01(immutableListA0y)) {
                c78353kW.A05("MessengerWebrtcUiHandler", "Inviting %s to conference call", immutableListA0y.toString());
                this.A1X.CgH(immutableListA0y);
                C8LM c8lm = c40531pn.A07;
                if (c8lm != null) {
                    C8LM.A00(c8lm, new AOA(3, c8lm, immutableListA0y, AnonymousClass001.A0t()));
                    return;
                }
                return;
            }
            str2 = "Invalid invitees list";
        }
        c78353kW.A08("MessengerWebrtcUiHandler", str2, new Object[0]);
    }

    public void A0m(String str) {
        A0o(AbstractC186988qx.A03(this.A0X.get()).localCallId, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0n(String str, String str2) {
        String str3;
        C8LM c8lm;
        ScheduledFuture scheduledFuture;
        FbUserSession fbUserSession = this.A0O;
        if (C18N.A1X(C1CO.A08(), 36321073838638337L)) {
            ((C176998Qn) AbstractC29061Hl.A06(fbUserSession, 68193)).A02();
        }
        boolean z = true;
        C191158zE c191158zE = (C191158zE) this.A0V.get();
        String strA00 = str;
        if (C18P.A1Z(c191158zE.A09)) {
            if (str == null) {
                strA00 = C191158zE.A00(c191158zE);
            }
            c191158zE.A04(strA00, 27);
        }
        InterfaceC22288Aj8 interfaceC22288Aj8 = this.A1R;
        C191188zH.A03((C191188zH) interfaceC22288Aj8, "ENGINE", "REQUEST_END", null);
        C176318La c176318La = this.A05;
        if (c176318La != null && (scheduledFuture = c176318La.A00) != null) {
            scheduledFuture.cancel(false);
            c176318La.A00 = null;
        }
        boolean zA1T = AnonymousClass001.A1T(str);
        if (str == null) {
            C06A c06a = new C06A(0);
            str3 = "MessengerWebrtcUiHandler";
            c06a.put(FalcoACSProvider.TAG, "MessengerWebrtcUiHandler");
            c06a.put("end_call_reason", String.valueOf(1));
            c06a.put("end_call_subreason", str2);
            c06a.put("pending_call_start", String.valueOf(this.A1W.A0T));
            AbstractC78323kT.A00(EnumC78313kS.A16, null, null, null, c06a);
        } else {
            InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str);
            if (interfaceC186928qqA0U == null) {
                if (!"Cancelled delayed group call".equals(str2) && !"Cancelled group call from safety warning interstitial".equals(str2)) {
                    C06A c06a2 = new C06A(0);
                    c06a2.put(FalcoACSProvider.TAG, AbstractC10760Rg.A0Z("MessengerWebrtcUiHandler", "-endCall"));
                    c06a2.put("end_call_reason", String.valueOf(1));
                    c06a2.put("end_call_subreason", str2);
                    c06a2.put("pending_call_start", String.valueOf(this.A1W.A0T));
                    AbstractC78323kT.A00(EnumC78313kS.A09, null, str, null, c06a2);
                }
                str3 = "MessengerWebrtcUiHandler";
                AbstractC165607oQ.A1T(C78343kV.A03, "MessengerWebrtcUiHandler", "rsys Call not found. Falling back to legacy end call flow.");
                C40531pn c40531pn = this.A1W;
                c8lm = c40531pn.A07;
                if (c8lm == null) {
                    if (z) {
                        AbstractC165607oQ.A1T(C78343kV.A03, str3, "Ending call via ConferenceCall");
                        C8LM.A00(c8lm, new AO6(c8lm, str2, 1));
                    }
                } else if (c40531pn.A0T) {
                    A0C(null, "call ended while pending start", 1, false);
                } else {
                    InterfaceC22240AiK interfaceC22240AiK = this.A0A;
                    if (interfaceC22240AiK != null) {
                        interfaceC22240AiK.ARJ(str2, 1);
                    }
                }
                if ("Auto end call is true".equals(str2) && !AbstractC186988qx.A03(this.A0X.get()).isActive) {
                    interfaceC22288Aj8.ARU("END_CALL_REQUESTED");
                }
                ((C175468Ha) this.A0W.get()).A0I.clear();
            }
            str3 = "MessengerWebrtcUiHandler";
            AbstractC165607oQ.A1T(C78343kV.A03, "MessengerWebrtcUiHandler", "Ending call via rsys Call");
            interfaceC186928qqA0U.AZD().end(1, str2, true);
            C174278Bu.A00(this.A0k).markerPoint(887560851, "call_api_end_call");
        }
        z = zA1T;
        C40531pn c40531pn2 = this.A1W;
        c8lm = c40531pn2.A07;
        if (c8lm == null) {
        }
        if ("Auto end call is true".equals(str2)) {
            interfaceC22288Aj8.ARU("END_CALL_REQUESTED");
        }
        ((C175468Ha) this.A0W.get()).A0I.clear();
    }

    @NeverInline
    public void A0o(String str, String str2, boolean z) {
        if (this.A1W.A00 != 0) {
            A0J(this);
            C8ML c8mlA00 = ((C8MG) C273418w.A0D(this.A0r)).A00(this.A0M, C8MK.A03, str);
            c8mlA00.A06 = z;
            A0E(c8mlA00, this, str2);
        }
    }

    public void A0p(String str, boolean z) {
        InterfaceC88954Cv interfaceC88954Cv;
        C8MC c8mcB4a;
        if (C8R2.A0N(C8QN.A00(this.A0X)).length != 0 && (c8mcB4a = (interfaceC88954Cv = this.A1X).B4a(str)) != null) {
            C40531pn c40531pn = this.A1W;
            if (C24750yX.areEqual(c40531pn.AkI(), c8mcB4a) && c40531pn.A0M == z) {
                return;
            }
            C8MC c8mcDIi = interfaceC88954Cv.DIi(str);
            if (c8mcDIi != null) {
                C78343kV.A03.A05("MessengerWebrtcUiHandler", "Updated current dominant speaker: %s", str);
                c40531pn.A0M = z;
                C273418w.A0G(this.A0m);
                c40531pn.A08(c8mcDIi.A03.A03);
                this.A00 = AnonymousClass001.A07(c8mcB4a.A03.A02().mo10or((Object) (-1L)));
                C4GG c4ggA0e = C18N.A0e(A06(this));
                while (c4ggA0e.hasNext()) {
                    ((C4I1) C18N.A0o(c4ggA0e)).A07();
                }
                return;
            }
        }
        C273418w.A0G(this.A0m);
    }

    @NeverInline
    public void A0q(List list) {
        C8LM c8lm = this.A1W.A07;
        if (c8lm != null) {
            C8LM.A00(c8lm, new C190778yY(c8lm, new ArrayList(list), 3));
        }
    }

    public void A0r(boolean z) {
        this.A1W.A0C(z);
        if (z) {
            return;
        }
        InterfaceC186898qn interfaceC186898qn = this.A06;
        if (interfaceC186898qn == null) {
            throw AnonymousClass001.A0O();
        }
        interfaceC186898qn.DGC();
    }

    public void A0s(boolean z) {
        C78353kW c78353kW;
        String str;
        String str2;
        InterfaceC22224Ai1 interfaceC22224Ai1A01 = C8oM.A01(A02(this));
        C40531pn c40531pn = this.A1W;
        interfaceC22224Ai1A01.BKZ(c40531pn.A0A).Bir("WebrtcUiHandler_startOrJoinGroupCall");
        RtcCallStartParams rtcCallStartParams = c40531pn.A08;
        if (c40531pn.A07 == null || rtcCallStartParams == null) {
            C78343kV.A03.A06("MessengerWebrtcUiHandler", "Unable to startOrJoinGroupCall", new Object[0]);
            A0S(this, null, null, 1);
            return;
        }
        String str3 = rtcCallStartParams.A0E;
        C24750yX.A0C(str3);
        AbstractC79973nY.A01(null, str3, false).A00.invoke(new C4M8(C93A.A00));
        C8LM c8lm = c40531pn.A07;
        if (c8lm == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableListM410of = rtcCallStartParams.A06;
        if (immutableListM410of == null || immutableListM410of.isEmpty()) {
            if (!z || rtcCallStartParams.A00() == C0RG.A0C) {
                immutableListM410of = ImmutableList.m410of();
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C4GG c4ggA0e = C18N.A0e(rtcCallStartParams.A04);
                while (c4ggA0e.hasNext()) {
                    Object objA0o = C18N.A0o(c4ggA0e);
                    if (!objA0o.equals(((ViewerContext) C273418w.A0D(this.A1P)).mUserId)) {
                        arrayListA0t.add(objA0o);
                    }
                }
                immutableListM410of = ImmutableList.copyOf((Collection) arrayListA0t);
            }
        }
        String strValueOf = String.valueOf(ThreadKey.A0h(c40531pn.A05) ? rtcCallStartParams.A0D : Long.valueOf(rtcCallStartParams.A00));
        ThreadKey threadKey = rtcCallStartParams.A01;
        C0M4 c0m4 = this.A0d;
        VideoChatLink videoChatLink = ((C40611px) c0m4.get()).A01;
        boolean zA0Y = videoChatLink != null ? videoChatLink.A0W : ThreadKey.A0Y(threadKey);
        HashMap mapA08 = A08();
        C175948Je c175948Je = new C175948Je();
        Absent absent = Absent.INSTANCE;
        c175948Je.A05 = absent;
        c175948Je.A0A = Collections.emptySet();
        c175948Je.A08 = Collections.emptyList();
        c175948Je.A00 = absent;
        c175948Je.A07 = absent;
        c175948Je.A04 = absent;
        c175948Je.A0B = Collections.emptyMap();
        c175948Je.A09 = Collections.emptySet();
        c175948Je.A02 = absent;
        c175948Je.A06 = absent;
        c175948Je.A03 = absent;
        ThreadKey threadKey2 = c40531pn.A05;
        if (threadKey2 != null) {
            c175948Je.A07 = new Present(threadKey2);
        }
        c175948Je.A06 = Optional.m407of(strValueOf);
        c175948Je.A08 = rtcCallStartParams.A05;
        c175948Je.A0B = mapA08;
        c175948Je.A02 = Optional.m407of(Boolean.valueOf(zA0Y));
        if (immutableListM410of.isEmpty()) {
            String str4 = rtcCallStartParams.A0G;
            if (str4 == null || str4.length() == 0) {
                c175948Je.A0A = immutableListM410of;
                String strA09 = ((C40611px) c0m4.get()).A09();
                if (strA09 != null) {
                    c175948Je.A04 = new Present(strA09);
                }
                C8LM.A00(c8lm, new C190778yY(c8lm, c175948Je, 4));
                c78353kW = C78343kV.A03;
                str = "MessengerWebrtcUiHandler";
                str2 = "Group call started without server info data.";
            } else {
                c175948Je.A05 = new Present(str4);
                C8LM.A00(c8lm, new C190778yY(c8lm, c175948Je, 4));
                c78353kW = C78343kV.A03;
                str = "MessengerWebrtcUiHandler";
                str2 = "Group call joined with server info data.";
            }
        } else {
            this.A1X.DIj(immutableListM410of);
            c175948Je.A0A = immutableListM410of;
            String strA092 = ((C40611px) c0m4.get()).A09();
            if (strA092 != null) {
                c175948Je.A04 = new Present(strA092);
            }
            C8LM.A00(c8lm, new C190778yY(c8lm, c175948Je, 4));
            c78353kW = C78343kV.A03;
            str = "MessengerWebrtcUiHandler";
            str2 = "Group call started.";
        }
        c78353kW.A05(str, str2, new Object[0]);
        c40531pn.A0B(false);
        this.A0H = true;
        c40531pn.A0K = true;
        C8oM.A01(A02(this)).BKZ(c40531pn.A0A).Bip("WebrtcUiHandler_startOrJoinGroupCall", null);
    }

    public final void A0t(boolean z) {
        C78343kV.A03.A05("MessengerWebrtcUiHandler", "Sending escalation response accepted:%b", Boolean.valueOf(z));
        A00(this).A07();
        C191188zH c191188zH = (C191188zH) this.A1R;
        if (z) {
            c191188zH.BfQ("ACCEPT_VIDEO_REQUEST", ImmutableMap.m424of((Object) "auto_accept", (Object) String.valueOf(true)));
        } else {
            c191188zH.BfP("DECLINE_VIDEO_REQUEST");
        }
        A0Q(this, new RunnableC21593ASr(this, z));
        ScheduledFuture scheduledFuture = this.A0D;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.A0D = null;
    }

    public boolean A0u() {
        C174858Ef c174858Ef;
        C8CC c8cc = this.A1T;
        FbUserSession fbUserSession = this.A0O;
        C24750yX.A0G(fbUserSession, 0);
        c8cc.A00();
        if (!((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A0W || (c174858Ef = c8cc.A00) == null) {
            return false;
        }
        return c174858Ef.A01 >= 0 || c174858Ef.A00 >= 0;
    }

    public boolean A0v() {
        B6B b6b;
        if (this.A0I) {
            return true;
        }
        C4Z1 c4z1 = ((C176878Pi) this.A1f.get()).A00;
        return c4z1 != null && (b6b = ((InCallActivity) c4z1).A07) != null && b6b.isVisible() && b6b.mUserVisibleHint && b6b.isResumed();
    }

    public boolean A0w(boolean z) {
        return ((L77) this.A1G.A00.get()).A09((String[]) CallPermissionsActivity.A09.A01(z).keySet().toArray(new String[0]));
    }

    @Override // p000X.C4H3
    public void AG0() {
        A0Q(this, new RunnableC21538AQo(this));
    }

    @Override // p000X.InterfaceC22092Afa
    public void BtU() {
        EnumC78313kS enumC78313kS = EnumC78313kS.A0A;
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        AbstractC78323kT.A00(enumC78313kS, null, c80113nmA00 != null ? c80113nmA00.A04 : null, null, null);
        A0Q(this, new RunnableC21541AQr(this));
        InterfaceC22250AiV interfaceC22250AiV = ((C8QT) this.A0S.get()).A01;
        if (interfaceC22250AiV != null) {
            interfaceC22250AiV.D3U(null);
        }
    }

    @Override // p000X.InterfaceC22092Afa
    public void Btj() {
        this.A1W.A0C(false);
    }

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeers(String str, byte[] bArr, Collection collection) {
        AbstractC93764aE.A13(str, bArr, collection);
        C40531pn c40531pn = this.A1W;
        C8LM c8lm = c40531pn.A07;
        if (c8lm != null) {
            if (collection.isEmpty()) {
                return;
            } else {
                C8LM.A00(c8lm, new C190778yY(c8lm, A05(str, collection, bArr), 5));
            }
        } else if (this.A0A != null) {
            FbWebrtcDataMessage fbWebrtcDataMessageA05 = A05(str, C24750yX.A07(String.valueOf(c40531pn.A03)), bArr);
            InterfaceC22240AiK interfaceC22240AiK = this.A0A;
            if (interfaceC22240AiK != null) {
                interfaceC22240AiK.Cuv(fbWebrtcDataMessageA05);
            }
        }
        AbstractC165637oT.A0n().A01(((C191188zH) this.A1R).A01, new AGL(str, bArr.length, 0), "SEND_DATA_MESSAGE");
    }

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeersTransacted(String str, byte[] bArr, Collection collection) {
        AbstractC93764aE.A13(str, bArr, collection);
        C40531pn c40531pn = this.A1W;
        C8LM c8lm = c40531pn.A07;
        if (c8lm != null) {
            if (collection.isEmpty()) {
                return;
            } else {
                C8LM.A00(c8lm, new C190778yY(c8lm, A05(str, collection, bArr), 6));
            }
        } else if (this.A0A != null) {
            FbWebrtcDataMessage fbWebrtcDataMessageA05 = A05(str, C24750yX.A07(String.valueOf(c40531pn.A03)), bArr);
            InterfaceC22240AiK interfaceC22240AiK = this.A0A;
            if (interfaceC22240AiK != null) {
                interfaceC22240AiK.Cux(fbWebrtcDataMessageA05);
            }
        }
        AbstractC165637oT.A0n().A01(((C191188zH) this.A1R).A01, new AGL(str, bArr.length, 1), "SEND_TRANSACTED_DATA_MESSAGE");
    }

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeers(String str, byte[] bArr) {
        C24750yX.A0I(str, bArr);
        sendDataMessageToPeers(str, bArr, C8R2.A06(C8QN.A00(this.A0X)));
    }

    @Override // com.facebook.rtcactivity.interfaces.DataSender
    public void sendDataMessageToPeersTransacted(String str, byte[] bArr) {
        C24750yX.A0I(str, bArr);
        sendDataMessageToPeersTransacted(str, bArr, C8R2.A06(C8QN.A00(this.A0X)));
    }
}
