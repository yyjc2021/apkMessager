package p000X;

import android.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Toast;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.AutoplayIntentSignalMonitor;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.OjJ */
/* loaded from: classes10.dex */
public final class C51056OjJ implements L6Q, InterfaceC164327ly, InterfaceC162907ja {
    public float A00;
    public int A01;
    public int A02;
    public Context A03;
    public C0Js A04;
    public C08100Dq A05;
    public C6I3 A06;
    public EnumC105054wK A07;
    public EnumC105054wK A08;
    public InterfaceC56173RxD A09;
    public C115545c3 A0A;
    public C51061OjO A0B;
    public AbstractC51089Ojq A0C;
    public C51058OjL A0D;
    public HandlerC51060OjN A0E;
    public C51057OjK A0F;
    public C6IX A0G;
    public C6IC A0H;
    public C52385PmR A0I;
    public C6G0 A0J;
    public String A0K;
    public List A0L;
    public List A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public AudioAttributesCompat A0Q;
    public C125335vC A0R;
    public C51059OjM A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public final C4C8 A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final C273418w A0g;
    public final C273418w A0h;
    public final C273418w A0i;
    public final C273418w A0j;
    public final C273418w A0k;
    public final C6JT A0l;
    public final C209639xz A0m;
    public final AtomicReference A0n;
    public final AtomicReference A0o;
    public final AtomicReference A0p;
    public final boolean A0q;
    public final Context A0r;
    public final AudioManager A0s;
    public final C0M4 A0t;
    public final C0M4 A0u;
    public final C6JA A0v;
    public final C6JB A0w;
    public final C6JC A0x;
    public final C52Q A0y;
    public final C51105OkB A0z;
    public final boolean A10;
    public volatile int A11;

    /* JADX WARN: Removed duplicated region for block: B:40:0x021a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C51056OjJ(FbUserSession fbUserSession, Context context) throws Throwable {
        int i;
        boolean z;
        C24750yX.A0G(context, 1);
        this.A0z = (C51105OkB) C272118f.A01(148474);
        C6JA c6ja = (C6JA) C272118f.A01(49514);
        this.A0v = c6ja;
        this.A0x = (C6JC) C272118f.A01(49320);
        this.A0a = C273318u.A00(16396);
        this.A0r = context;
        this.A0s = (AudioManager) C28231Dh.A01(context, 131211);
        this.A0X = C273318u.A01(context, 65726);
        this.A0c = C273518x.A00(148473);
        this.A0Y = C273518x.A00(147566);
        this.A0h = C273318u.A01(context, 69070);
        this.A0Z = C273518x.A00(66698);
        this.A0e = C273518x.A00(16431);
        this.A0b = AbstractC93734aB.A0X();
        this.A0k = C273518x.A00(49274);
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A0t = c273418wA0b;
        this.A0O = true;
        this.A00 = -1.0f;
        this.A0W = (C4C8) AbstractC272018e.A05(16425);
        this.A0j = C273518x.A00(49511);
        boolean zA1U = AnonymousClass001.A1U(AbstractC272018e.A07(context, 98486));
        this.A0g = C273518x.A00(131880);
        this.A0f = C273518x.A00(69201);
        this.A0d = C273518x.A00(115044);
        this.A0i = C273518x.A00(69304);
        this.A0p = new AtomicReference();
        this.A0o = new AtomicReference();
        AtomicReference atomicReferenceA19 = AbstractC50863Ofy.A19(EnumC51010OiU.A08);
        this.A0n = atomicReferenceA19;
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C51061OjO c51061OjO = (C51061OjO) C272118f.A01(69279);
        C115545c3 c115545c3 = (C115545c3) C272118f.A01(66680);
        AutoplayIntentSignalMonitor autoplayIntentSignalMonitor = (AutoplayIntentSignalMonitor) C272118f.A01(115005);
        this.A0u = C27791Ba.A00(context, 147526);
        this.A0y = (C52Q) C28231Dh.A01(context, 114726);
        C27791Ba.A00(context, 164051);
        C02M.A05("PlaybackControllerImpl.simpleInits", -2093163932);
        try {
            this.A03 = context;
            this.A0B = c51061OjO;
            this.A0A = c115545c3;
            this.A0F = new C51057OjK(this);
            this.A0D = new C51058OjL(this);
            this.A04 = c0Js;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            this.A0M = arrayListA0t;
            arrayListA0t.add(new C39140IhC(this, 40));
            A0A(this, this.A0M, 39);
            A0A(this, this.A0M, 42);
            A0A(this, this.A0M, 41);
            A0A(this, this.A0M, 43);
            A0A(this, this.A0M, 36);
            A0A(this, this.A0M, 38);
            A0A(this, this.A0M, 37);
            A0A(this, this.A0M, 35);
            this.A0L = AnonymousClass001.A0t();
            this.A0S = new C51059OjM(atomicReferenceA19);
            this.A0J = ((C131306Fz) C273418w.A0D(this.A0i)).A00();
            boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(c273418wA0b), 36314283495399671L);
            Looper mainLooper = Looper.getMainLooper();
            C6G0 c6g0 = this.A0J;
            C24750yX.A0F(mainLooper);
            this.A0E = new HandlerC51060OjN(mainLooper, fbUserSession, c0Js, this, autoplayIntentSignalMonitor, c6g0, zA1X);
            A09(this, -1);
            C02M.A00(-151645031);
            C02M.A05("VideoPlayerManager.createVideoPlayer", 1385464061);
        } catch (Throwable th) {
            th = th;
            i = -1614990563;
        }
        try {
            this.A09 = this.A0B.A00(context, fbUserSession, this.A0F, this.A0A, this.A0J);
            C02M.A00(-1673393232);
            this.A0G = C6IX.A0C;
            this.A11 = 1;
            this.A0w = c6ja.A00;
            if (!zA1U) {
                z = ((TriState) AbstractC272018e.A05(66263)).asBoolean(false);
            }
            this.A0q = z;
            this.A0m = !z ? null : new C209639xz(this.A04);
            if (z) {
                A0A(this, this.A0M, 44);
            }
            this.A10 = true;
            this.A0l = new C6JT();
        } catch (Throwable th2) {
            th = th2;
            i = -634578925;
            C02M.A00(i);
            throw th;
        }
    }

    private final void A00() {
        VideoPlayerParams videoPlayerParamsAi8;
        String str = this.A0K;
        if (str == null || str.length() == 0 || (videoPlayerParamsAi8 = this.A09.Ai8()) == null || videoPlayerParamsAi8.A1i) {
            return;
        }
        this.A0x.A01(str);
    }

    private final void A01() {
        for (InterfaceC21895AcF interfaceC21895AcF : this.A0L) {
            if (interfaceC21895AcF != null) {
                if (interfaceC21895AcF instanceof AH6) {
                    ((AH6) interfaceC21895AcF).A00();
                } else if (interfaceC21895AcF instanceof AbstractRunnableC21667AVn) {
                    AbstractC93754aD.A0I(this.A0a).removeCallbacks((Runnable) interfaceC21895AcF);
                } else {
                    C6G0 c6g0 = this.A0J;
                    String strA0Z = AbstractC10760Rg.A0Z(AbstractC165597oP.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH), AnonymousClass001.A0Y(interfaceC21895AcF));
                    String str = this.A0K;
                    C24750yX.A0G(strA0Z, 1);
                    c6g0.A00.DBR("PlaybackControllerImpl", strA0Z);
                    C6G0.A01(c6g0, "PlaybackControllerImpl", strA0Z, str);
                }
            }
        }
    }

    public static void A02(C62112rg c62112rg, PlayerOrigin playerOrigin, C51056OjJ c51056OjJ, String str, String str2) {
        c62112rg.A7f(str, str2);
        c62112rg.A7f("player_origin", playerOrigin.A00);
        c62112rg.A7f("player_suborigin", playerOrigin.A01);
        c62112rg.A7f(AbstractC93724aA.A00(441), c51056OjJ.B6N().value);
        c62112rg.A5g("video_time_position", Double.valueOf(c51056OjJ.Ahp()));
        c62112rg.Beo();
    }

    public static final void A03(FbUserSession fbUserSession, VideoPlayerParams videoPlayerParams, C51056OjJ c51056OjJ, boolean z, boolean z2, boolean z3) {
        String str;
        ExecutorService executorService;
        ExecutorService executorService2;
        if (z3) {
            A07(c51056OjJ);
        }
        InterfaceC56173RxD interfaceC56173RxD = c51056OjJ.A09;
        if (interfaceC56173RxD != null && (interfaceC56173RxD instanceof InterfaceC165417nv)) {
            C6JT c6jt = c51056OjJ.A0l;
            c6jt.A00();
            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65831);
            InterfaceC56173RxD interfaceC56173RxD2 = c51056OjJ.A09;
            C24750yX.A0K(interfaceC56173RxD2, "null cannot be cast to non-null type com.facebook.video.grootplayer.loggersdk.common.player.FbLoggerSDKMetadataProviderPlayer");
            C6JY c6jy = new C6JY(c273418wA02, c51056OjJ.A0B.A0C, c6jt, (InterfaceC165417nv) interfaceC56173RxD2, "heroplayer2");
            C6JZ c6jz = new C6JZ();
            c6jz.A01 = c6jy;
            c51056OjJ.A09.D11(c6jz);
        }
        try {
            C51071OjY c51071OjY = new C51071OjY(videoPlayerParams, c51056OjJ);
            C111265Jo c111265Jo = null;
            c51056OjJ.A0p.set(null);
            c51056OjJ.A0o.set(null);
            c51056OjJ.A0D.A00 = false;
            HandlerC51060OjN handlerC51060OjN = c51056OjJ.A0E;
            HandlerC51060OjN.A00(handlerC51060OjN);
            handlerC51060OjN.removeMessages(2);
            handlerC51060OjN.A08 = C0RG.A0C;
            c51056OjJ.A09.AC0(videoPlayerParams, c51071OjY);
            String str2 = c51056OjJ.A0K;
            String str3 = videoPlayerParams.A0u;
            if (!C24750yX.areEqual(str2, str3)) {
                c51056OjJ.A00();
            }
            String str4 = c51056OjJ.A0K;
            c51056OjJ.A0K = str3;
            c51056OjJ.A0N = z;
            c51056OjJ.A11 = videoPlayerParams.A06;
            c51056OjJ.A0Q = videoPlayerParams.A0V;
            c51056OjJ.A09.D2z(videoPlayerParams.A04);
            c51056OjJ.A09.CwV(videoPlayerParams.A07);
            if (c51056OjJ.A0q) {
                c111265Jo = (C111265Jo) C273418w.A0D(c51056OjJ.A0j);
                C0M4 c0m4 = c51056OjJ.A0g.A00;
                ((N2B) c0m4.get()).A00(ImmutableMap.m424of((Object) "PBC", (Object) AbstractC165617oR.A0v(c51056OjJ)), c51056OjJ.A0K);
                ((N2B) c0m4.get()).A00(ImmutableMap.m424of((Object) "FbHero", (Object) AbstractC18990nK.A00(Integer.valueOf(c51056OjJ.A09.B6H()))), c51056OjJ.A0K);
            }
            if (!z2) {
                A09(c51056OjJ, -1);
                A04(EnumC105054wK.A2f, c51056OjJ, C6IX.A09);
                if (c111265Jo != null) {
                    if (str4 != null && (executorService2 = c111265Jo.A0P) != null) {
                        executorService2.execute(new AUP(c111265Jo, c51056OjJ, str4));
                    }
                    str = c51056OjJ.A0K;
                    executorService = c111265Jo.A0P;
                    if (executorService != null && str != null) {
                        executorService.execute(new AUO(c111265Jo, c51056OjJ, str));
                    }
                }
            } else if (c111265Jo != null) {
                str = c51056OjJ.A0K;
                executorService = c111265Jo.A0P;
                if (executorService != null) {
                    executorService.execute(new AUO(c111265Jo, c51056OjJ, str));
                }
            }
            c51056OjJ.A02 = 0;
        } catch (IOException e) {
            A04(EnumC105054wK.A2f, c51056OjJ, C6IX.A04);
            String strA0Z = AnonymousClass001.A0Z(e, "Error setting video path. ", AnonymousClass001.A0k());
            C115545c3 c115545c3 = c51056OjJ.A0A;
            C6I3 c6i3 = C6I3.A09;
            String str5 = videoPlayerParams.A0u;
            VideoDataSource videoDataSource = videoPlayerParams.A0a;
            InterfaceC56173RxD interfaceC56173RxD3 = c51056OjJ.A09;
            PlayerOrigin playerOriginB6J = interfaceC56173RxD3.B6J();
            if (playerOriginB6J == null) {
                playerOriginB6J = PlayerOrigin.A0m;
            }
            EnumC51121OkR enumC51121OkR = EnumC51121OkR.A0T;
            Present present = new Present(enumC51121OkR);
            EnumC51000OiK enumC51000OiK = EnumC51000OiK.A1c;
            c115545c3.A0b(fbUserSession, c6i3, playerOriginB6J, videoDataSource, videoPlayerParams, null, null, present, new Present(enumC51000OiK), e, strA0Z, str5, null, null, interfaceC56173RxD3.AZF(), "", String.valueOf(interfaceC56173RxD3.B6H()), null, "", "", "", "", 0, 0, 0, 0L, -1L, false, false, false, false);
            c51056OjJ.A0J.A04(enumC51000OiK, enumC51121OkR, "PlaybackControllerImpl", str5, strA0Z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x005b A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #1 {all -> 0x0177, blocks: (B:113:0x0010, B:115:0x0018, B:122:0x0041, B:174:0x014a, B:175:0x014d, B:123:0x0044, B:125:0x004c, B:127:0x0054, B:128:0x0057, B:130:0x005b, B:162:0x0113, B:164:0x0120, B:166:0x0126, B:168:0x012a, B:170:0x0136, B:171:0x0142, B:180:0x016f, B:182:0x0173, B:177:0x0150, B:179:0x0162), top: B:190:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0173 A[Catch: all -> 0x0177, TRY_LEAVE, TryCatch #1 {all -> 0x0177, blocks: (B:113:0x0010, B:115:0x0018, B:122:0x0041, B:174:0x014a, B:175:0x014d, B:123:0x0044, B:125:0x004c, B:127:0x0054, B:128:0x0057, B:130:0x005b, B:162:0x0113, B:164:0x0120, B:166:0x0126, B:168:0x012a, B:170:0x0136, B:171:0x0142, B:180:0x016f, B:182:0x0173, B:177:0x0150, B:179:0x0162), top: B:190:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(EnumC105054wK enumC105054wK, C51056OjJ c51056OjJ, C6IX c6ix) {
        C6IX c6ix2;
        int i;
        View viewA05;
        int iBNC;
        C6IX c6ix3 = c51056OjJ.A0G;
        if (c6ix3 != c6ix) {
            C02M.A05("PlaybackControllerImpl.setAndPostPlayerStateChanged", -1169691189);
            try {
                c51056OjJ.A0G = c6ix;
                c51056OjJ.A07 = enumC105054wK;
                if (c51056OjJ.A0H == null) {
                    if (!c51056OjJ.A0G.A00()) {
                        A05(c51056OjJ);
                    }
                    c6ix2 = C6IX.A08;
                    if (c6ix != c6ix2) {
                    }
                    if (c6ix == C6IX.A06) {
                    }
                    C02M.A00(-1057652280);
                    return;
                }
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("PlaybackControllerImpl.setAndPostPlayerStateChanged.post.%s", c6ix.value);
                C24750yX.A0C(strLocaleSafe);
                C02M.A05(strLocaleSafe, 333356671);
                try {
                    C6IC c6ic = c51056OjJ.A0H;
                    if (c6ic != null) {
                        c6ic.A0A(new C6IN(enumC105054wK, c6ix, c51056OjJ.A0K));
                    }
                    C02M.A00(-1603696467);
                    if (!c51056OjJ.A0G.A00() && !c51056OjJ.A09.Bbl()) {
                        A05(c51056OjJ);
                    }
                    c6ix2 = C6IX.A08;
                    if (c6ix != c6ix2) {
                        C02M.A05("PlaybackControllerImpl.postPlayerTasks", 136651735);
                        Handler handlerA0I = AbstractC93754aD.A0I(c51056OjJ.A0a);
                        try {
                            c51056OjJ.A01();
                            int iAhp = c51056OjJ.Ahp();
                            float fBNC = iAhp / c51056OjJ.A09.BNC();
                            for (InterfaceC21895AcF interfaceC21895AcF : c51056OjJ.A0L) {
                                if (interfaceC21895AcF == null) {
                                    C6G0 c6g0 = c51056OjJ.A0J;
                                    String str = c51056OjJ.A0K;
                                    c6g0.A00.DBR("playback", "RichVideoPlayerTask is null");
                                    C6G0.A01(c6g0, "playback", "RichVideoPlayerTask is null", str);
                                } else if (interfaceC21895AcF instanceof AH6) {
                                    AH6 ah6 = (AH6) interfaceC21895AcF;
                                    ah6.A00 = ((ScheduledExecutorService) C273418w.A0D(c51056OjJ.A0e)).scheduleAtFixedRate(new RunnableC54893RRs(c51056OjJ, ah6), 0L, 100L, TimeUnit.MILLISECONDS);
                                } else {
                                    AbstractRunnableC21667AVn abstractRunnableC21667AVn = (AbstractRunnableC21667AVn) interfaceC21895AcF;
                                    Integer num = abstractRunnableC21667AVn.A01;
                                    if (num != C0RG.A01) {
                                        if (num != C0RG.A0C) {
                                            Integer num2 = C0RG.A00;
                                            if (num != num2) {
                                                throw C18N.A0k();
                                            }
                                            if (fBNC < 0.0f) {
                                                float fBNC2 = c51056OjJ.A09.BNC();
                                                if (abstractRunnableC21667AVn.A01 != num2) {
                                                    throw C18N.A0k();
                                                }
                                                iBNC = (int) (fBNC2 * 0.0f);
                                            } else {
                                                continue;
                                            }
                                        } else if (iAhp < 0) {
                                            iBNC = 0;
                                        } else {
                                            handlerA0I.post(abstractRunnableC21667AVn);
                                        }
                                        handlerA0I.postDelayed(abstractRunnableC21667AVn, iBNC - iAhp);
                                    } else if (abstractRunnableC21667AVn.A00() + iAhp < c51056OjJ.A09.BNC()) {
                                        iBNC = c51056OjJ.A09.BNC() - abstractRunnableC21667AVn.A00();
                                        handlerA0I.postDelayed(abstractRunnableC21667AVn, iBNC - iAhp);
                                    } else {
                                        handlerA0I.post(abstractRunnableC21667AVn);
                                    }
                                }
                            }
                            C02M.A00(1709761073);
                            A08(c51056OjJ);
                            AbstractC51089Ojq abstractC51089Ojq = c51056OjJ.A0C;
                            if (abstractC51089Ojq != null && (viewA05 = abstractC51089Ojq.A05()) != null && !(viewA05 instanceof SurfaceView)) {
                                C52R c52r = (C52R) C273418w.A0D(c51056OjJ.A0k);
                                if (c52r.A0I) {
                                    c52r.A0F.markerStart(44826627, System.identityHashCode(c51056OjJ));
                                }
                            }
                            c51056OjJ.A0P = true;
                        } catch (Throwable th) {
                            th = th;
                            i = -87063904;
                        }
                    } else if (c6ix3 == c6ix2) {
                        c51056OjJ.A01();
                        C1BN.A0A();
                        C52R c52r2 = (C52R) C273418w.A0D(c51056OjJ.A0k);
                        if (c52r2.A0I) {
                            c52r2.A0F.markerEnd(44826627, System.identityHashCode(c51056OjJ), (short) 2);
                        }
                    }
                    if (c6ix == C6IX.A06) {
                        c51056OjJ.A0P = false;
                    }
                    C02M.A00(-1057652280);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    i = 1158194365;
                }
                C02M.A00(i);
                throw th;
            } catch (Throwable th3) {
                C02M.A00(528918999);
                throw th3;
            }
        }
    }

    public static final void A05(C51056OjJ c51056OjJ) {
        synchronized (c51056OjJ.A0s) {
            if (c51056OjJ.A0T && c51056OjJ.A0R != null) {
                C82513sD c82513sD = (C82513sD) C273418w.A0D(c51056OjJ.A0X);
                C125335vC c125335vC = c51056OjJ.A0R;
                if (c125335vC == null) {
                    C24750yX.A0O("audioFocusRequestCompat");
                    throw C0RU.createAndThrow();
                }
                if (c82513sD.A00(c125335vC) != 1) {
                    C115545c3 c115545c3 = c51056OjJ.A0A;
                    String str = c51056OjJ.A0K;
                    EnumC51121OkR enumC51121OkR = EnumC51121OkR.A02;
                    EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0E;
                    c115545c3.A0r(enumC51000OiK, enumC51121OkR, str, "Failed to release audio focus");
                    c51056OjJ.A0J.A03(enumC51000OiK, enumC51121OkR, c51056OjJ.A0K, "Failed to release audio focus");
                }
            }
            c51056OjJ.A0T = false;
        }
    }

    public static final void A06(C51056OjJ c51056OjJ) {
        AtomicReference atomicReference;
        EnumC51010OiU enumC51010OiU;
        synchronized (c51056OjJ.A0s) {
            if (!c51056OjJ.A0T) {
                C51059OjM c51059OjM = c51056OjJ.A0S;
                c51059OjM.A00 = AbstractC93734aB.A1C(c51056OjJ);
                AudioAttributesCompat audioAttributesCompat = c51056OjJ.A0Q;
                if (audioAttributesCompat == null) {
                    SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
                    C5v9 c5v9 = new C5v9();
                    AudioAttributes.Builder builder = c5v9.A00;
                    builder.setLegacyStreamType(3);
                    builder.setContentType(2);
                    builder.setUsage(1);
                    AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
                    audioAttributesCompat = new AudioAttributesCompat();
                    audioAttributesCompat.A00 = audioAttributesImplApi26A00;
                }
                C125345vD c125345vD = new C125345vD(c51056OjJ.A11);
                c125345vD.A01(c51059OjM);
                c125345vD.A03 = audioAttributesCompat;
                c51056OjJ.A0R = c125345vD.A00();
                C82513sD c82513sD = (C82513sD) C273418w.A0D(c51056OjJ.A0X);
                C125335vC c125335vC = c51056OjJ.A0R;
                if (c125335vC == null) {
                    C24750yX.A0O("audioFocusRequestCompat");
                    throw C0RU.createAndThrow();
                }
                int iA01 = c82513sD.A01(c125335vC);
                if (iA01 != 1) {
                    C115545c3 c115545c3 = c51056OjJ.A0A;
                    String str = c51056OjJ.A0K;
                    EnumC51121OkR enumC51121OkR = EnumC51121OkR.A02;
                    EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0A;
                    c115545c3.A0r(enumC51000OiK, enumC51121OkR, str, "Failed to acquire audio focus");
                    c51056OjJ.A0J.A03(enumC51000OiK, enumC51121OkR, c51056OjJ.A0K, "Failed to acquire audio focus");
                    atomicReference = c51056OjJ.A0n;
                    enumC51010OiU = iA01 == 2 ? EnumC51010OiU.A03 : EnumC51010OiU.A04;
                } else {
                    atomicReference = c51056OjJ.A0n;
                    enumC51010OiU = EnumC51010OiU.A02;
                }
                atomicReference.set(enumC51010OiU);
            }
            c51056OjJ.A0T = true;
        }
    }

    public static final void A07(C51056OjJ c51056OjJ) {
        C52385PmR c52385PmR;
        if (!C18N.A1X(AbstractC165637oT.A0e(c51056OjJ.A0Y), 36323938583991209L) || (c52385PmR = c51056OjJ.A0I) == null) {
            return;
        }
        c52385PmR.A00.cancel(true);
        c51056OjJ.A0I = null;
    }

    public static final void A08(C51056OjJ c51056OjJ) {
        VideoPlayerParams videoPlayerParamsAi8;
        String str = c51056OjJ.A0K;
        if (str == null || str.length() == 0 || (videoPlayerParamsAi8 = c51056OjJ.A09.Ai8()) == null || videoPlayerParamsAi8.A1i) {
            return;
        }
        C1BN.A0A();
        c51056OjJ.A0x.A00(str);
    }

    public static final void A09(C51056OjJ c51056OjJ, int i) {
        String str;
        C17340kF c17340kF;
        int iValueOf;
        if (i >= 0 || i == -1) {
            c51056OjJ.A01 = i;
            str = c51056OjJ.A0K;
            if (str == null) {
                return;
            }
            c17340kF = ((C189188vj) C273418w.A0D(c51056OjJ.A0f)).A00;
            iValueOf = Integer.valueOf(i);
        } else {
            C6G0 c6g0 = c51056OjJ.A0J;
            String strA0Z = AbstractC10760Rg.A0Z("PlaybackControllerImpl", ".setLastPlayPositionSafely");
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Invalid lastPlayPosition: %d", Integer.valueOf(i));
            C24750yX.A0C(strLocaleSafe);
            c6g0.A05(strA0Z, strLocaleSafe, c51056OjJ.A0K);
            c51056OjJ.A01 = -1;
            str = c51056OjJ.A0K;
            if (str == null) {
                return;
            }
            c17340kF = ((C189188vj) C273418w.A0D(c51056OjJ.A0f)).A00;
            iValueOf = -1;
        }
        c17340kF.A05(str, iValueOf);
    }

    public static void A0A(C51056OjJ c51056OjJ, List list, int i) {
        list.add(new C39140IhC(c51056OjJ, i));
    }

    private final boolean A0B() {
        VideoDataSource videoDataSource;
        VideoDataSource videoDataSource2;
        VideoPlayerParams videoPlayerParamsAi8 = this.A09.Ai8();
        if (C18N.A1X((InterfaceC88924Cq) this.A0t.get(), 36313141033900856L)) {
            if (videoPlayerParamsAi8 != null && (videoDataSource2 = videoPlayerParamsAi8.A0a) != null) {
                if (videoDataSource2.A07 != null) {
                    return true;
                }
                String str = videoDataSource2.A0B;
                if (str != null && str.length() != 0) {
                    return true;
                }
            }
        } else if (videoPlayerParamsAi8 != null && (videoDataSource = videoPlayerParamsAi8.A0a) != null && videoDataSource.A07 != null) {
            return true;
        }
        return false;
    }

    public static final boolean A0C(EnumC105054wK enumC105054wK, C51056OjJ c51056OjJ, boolean z) {
        C6I3 c6i3 = C6I3.A09;
        C6I3 c6i3B6N = c51056OjJ.A06;
        if (c6i3B6N == null) {
            c6i3B6N = c51056OjJ.B6N();
        }
        if (c6i3 != c6i3B6N || !z || EnumC131616Hn.A0d.equals(c51056OjJ.B6J().A00)) {
            return true;
        }
        if (AbstractC93724aA.A00(1224).equals(c51056OjJ.B6J().A01) || EnumC105054wK.A2d == enumC105054wK || EnumC105054wK.A1c == enumC105054wK || EnumC105054wK.A1y == enumC105054wK || EnumC105054wK.A2g == enumC105054wK || EnumC105054wK.A1L == enumC105054wK) {
            return true;
        }
        ((C1070450z) c51056OjJ.A0u.get()).A01();
        return true;
    }

    public int A0D() {
        return this.A09.AWn();
    }

    public final void A0E(FbUserSession fbUserSession, EnumC105054wK enumC105054wK) {
        C6IX c6ix;
        C6IX c6ix2;
        boolean zA1V;
        AbstractC51089Ojq abstractC51089Ojq;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, enumC105054wK);
        if (this.A0U || (c6ix = this.A0G) == C6IX.A08 || c6ix == (c6ix2 = C6IX.A03) || c6ix == C6IX.A0A || !A0B()) {
            return;
        }
        C209639xz c209639xz = this.A0m;
        if (c209639xz != null) {
            c209639xz.A01(zA0Q, Ahp());
        }
        if (this.A0A.A0p && (abstractC51089Ojq = this.A0C) != null) {
            C18960nH.A0O("PlaybackControllerImpl", "Play requested with video surface [%s]", AbstractC18990nK.A00(abstractC51089Ojq.A00));
        }
        if (((TriState) AbstractC272018e.A05(66263)).asBoolean(false)) {
            C0M4 c0m4 = this.A0Z.A00;
            C51119OkP c51119OkP = (C51119OkP) c0m4.get();
            Boolean boolA0b = c51119OkP.A00;
            if (boolA0b == null) {
                boolA0b = C18P.A0b(AbstractC93744aC.A0L(c51119OkP.A09), 36312423778751660L);
                c51119OkP.A00 = boolA0b;
            }
            if (C18O.A1Y(boolA0b, zA0Q)) {
                c0m4.get();
                ImmutableList immutableList = ((C51119OkP) c0m4.get()).A0B;
                PlayerOrigin playerOriginB6J = this.A09.B6J();
                if (!immutableList.contains(playerOriginB6J != null ? playerOriginB6J.A00 : null)) {
                    C51119OkP c51119OkP2 = (C51119OkP) c0m4.get();
                    if (c51119OkP2.A06) {
                        zA1V = c51119OkP2.A05;
                    } else {
                        zA1V = C18N.A1V(C1DO.A09, c51119OkP2.A0A, 36312423776785573L);
                        c51119OkP2.A05 = zA1V;
                        c51119OkP2.A06 = zA0Q;
                    }
                    if (zA1V) {
                        VideoPlayerParams videoPlayerParamsAi8 = this.A09.Ai8();
                        String str = videoPlayerParamsAi8 != null ? videoPlayerParamsAi8.A0u : StrictModeDI.empty;
                        C1BN.A0A();
                        QG3 qg3 = (QG3) C273418w.A0D(this.A0d);
                        Context context = this.A03;
                        C24750yX.A0G(str, 2);
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        Long l = qg3.A00;
                        if (l == null || jUptimeMillis - l.longValue() >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                            Toast toastMakeText = Toast.makeText(context.getApplicationContext(), StringFormatUtil.formatStrLocaleSafe("[FB-Employee-Only] Video ID [%s] Rich Video Player (RVP) will be deprecated end of H2 2020. Please visit fburl.com/rvp-deprecation for info on disabling the alert and migrating your video player to Groot.", str), zA0Q ? 1 : 0);
                            View view = toastMakeText.getView();
                            if (view != null) {
                                view.getBackground().setColorFilter(-65536, PorterDuff.Mode.SRC_IN);
                                ECI.A0C(view, R.id.message).setTextColor(-1);
                                toastMakeText.show();
                            }
                            qg3.A00 = Long.valueOf(jUptimeMillis);
                        }
                    }
                }
            }
        }
        A04(enumC105054wK, this, c6ix2);
        C52Q c52q = this.A0y;
        EnumC105054wK enumC105054wK2 = EnumC105054wK.A09;
        boolean z = enumC105054wK != enumC105054wK2;
        synchronized (c52q) {
            C0M4 c0m42 = c52q.A06.A00;
            ((C52U) c0m42.get()).A05(c52q);
            if (C6I3.A0S != B6N() && C6I3.A0T != B6N() && C6I3.A0B != B6N()) {
                c0m42.get();
                Iterator it = C52Q.A00(c52q, c52q.A0C).iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    RichVideoPlayer richVideoPlayer = (RichVideoPlayer) weakReference.get();
                    if (richVideoPlayer != null) {
                        PlayerOrigin playerOrigin = richVideoPlayer.A0l;
                        if (playerOrigin != null) {
                            if (playerOrigin != PlayerOrigin.A04) {
                                String str2 = playerOrigin.A01;
                                if (!"lasso_previews".equals(str2) && (!"kototoro".equals(playerOrigin.A00) || !"main_feed".equals(str2))) {
                                }
                            } else {
                                continue;
                            }
                        }
                        L6Q l6qB5z = richVideoPlayer.B5z();
                        if (l6qB5z == null) {
                            continue;
                        } else if (l6qB5z == this) {
                            c52q.A0G = weakReference;
                            C131276Fw c131276Fw = (C131276Fw) c52q.A09.A00.get();
                            c131276Fw.A0M = new WeakReference(null);
                            c131276Fw.A0I.set(null);
                        } else if (!l6qB5z.Bbl()) {
                            continue;
                        } else {
                            if (!z) {
                                hashCode();
                                richVideoPlayer.hashCode();
                                l6qB5z.hashCode();
                                A04(EnumC105054wK.A2f, this, C6IX.A04);
                                return;
                            }
                            l6qB5z.Cgd("".equals(richVideoPlayer.BNI()) ? EnumC105054wK.A0K : EnumC105054wK.A1h);
                        }
                    }
                }
                if (C18N.A1X(C1CO.A08(), 2342161063690122563L)) {
                    C52Q.A05(enumC105054wK2, c52q, zA0Q, false);
                }
            }
            if (!this.A0O) {
                A06(this);
            }
            this.A09.ChJ(enumC105054wK);
            this.A0W.Chn(new HWe(C1BN.A02(), this));
            A08(this);
        }
    }

    public void A0F(EnumC105054wK enumC105054wK, float f) {
        A0C(enumC105054wK, this, AnonymousClass001.A1O((f > 0.0d ? 1 : (f == 0.0d ? 0 : -1))));
        if (f != this.A09.BOO()) {
            this.A09.D6l(f);
            this.A00 = f;
        }
    }

    public final void A0G(EnumC105054wK enumC105054wK, int i) {
        C24750yX.A0G(enumC105054wK, 1);
        if (i >= 0) {
            if (this.A0G != C6IX.A06 || i <= 0 || this.A09.getCurrentPosition() <= 0 || Math.abs(i - this.A09.getCurrentPosition()) >= 200.0d) {
                this.A09.D3x(enumC105054wK, i);
                A09(this, i);
            }
        }
    }

    @Override // p000X.L6Q
    public int AWo() {
        return this.A09.AWp();
    }

    @Override // p000X.L6Q
    public List Aah() {
        return this.A09.Aae();
    }

    @Override // p000X.InterfaceC44592KzC
    public int Ahp() {
        C6IX c6ix = this.A0G;
        if (c6ix == C6IX.A08 || c6ix == C6IX.A02 || c6ix == C6IX.A07 || c6ix == C6IX.A03) {
            return this.A09.getCurrentPosition();
        }
        int i = this.A01;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // p000X.L6Q
    public int Ava() {
        return this.A09.Ava();
    }

    @Override // p000X.InterfaceC44592KzC
    public PlayerOrigin B6J() {
        PlayerOrigin playerOriginB6J = this.A09.B6J();
        return playerOriginB6J == null ? PlayerOrigin.A0m : playerOriginB6J;
    }

    @Override // p000X.InterfaceC44592KzC
    public C6IX B6L() {
        return this.A0G;
    }

    @Override // p000X.InterfaceC44592KzC
    public C6I3 B6N() {
        C6I3 c6i3 = this.A06;
        if (c6i3 != null) {
            return c6i3;
        }
        C24750yX.A0O("requestedPlayerType");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44592KzC
    public int BND() {
        return this.A09.BNC();
    }

    @Override // p000X.L6Q
    public int BNG() {
        C188798v6 c188798v6B05 = this.A09.B05();
        if (c188798v6B05 != null) {
            return c188798v6B05.A00;
        }
        return 0;
    }

    @Override // p000X.L6Q
    public InterfaceC56173RxD BNQ() {
        return this.A09;
    }

    @Override // p000X.L6Q
    public VideoPlayerParams BNR() {
        return this.A09.Ai8();
    }

    @Override // p000X.L6Q
    public int BNS() {
        return this.A09.B6H();
    }

    @Override // p000X.L6Q
    public Integer BNU() {
        return this.A09.BNU();
    }

    @Override // p000X.L6Q
    public int BNm() {
        C188798v6 c188798v6B05 = this.A09.B05();
        if (c188798v6B05 != null) {
            return c188798v6B05.A01;
        }
        return 0;
    }

    @Override // p000X.L6Q
    public boolean BYm() {
        return false;
    }

    @Override // p000X.L6Q
    public boolean Ba0() {
        return this.A0G == C6IX.A07;
    }

    @Override // p000X.L6Q
    public boolean BaE() {
        return this.A09.BaE();
    }

    @Override // p000X.L6Q
    public boolean Bbd() {
        return this.A09.Bbd();
    }

    @Override // p000X.L6Q
    public boolean Bbl() {
        return this.A09.Bbl();
    }

    @Override // p000X.L6T
    public void Cgd(EnumC105054wK enumC105054wK) {
        C6IX c6ix;
        AbstractC51089Ojq abstractC51089Ojq;
        C24750yX.A0G(enumC105054wK, 0);
        C6IX c6ix2 = this.A0G;
        if (c6ix2 == C6IX.A06 || c6ix2 == (c6ix = C6IX.A02) || c6ix2 == C6IX.A07 || !A0B()) {
            return;
        }
        if (this.A0A.A0p && (abstractC51089Ojq = this.A0C) != null) {
            C18960nH.A0O("PlaybackControllerImpl", "Pause requested with video surface [%s]", AbstractC18990nK.A00(abstractC51089Ojq.A00));
        }
        this.A0p.set(null);
        this.A0o.set(null);
        A04(enumC105054wK, this, c6ix);
        this.A09.Cgd(enumC105054wK);
        this.A0W.Chn(new RunnableC51124OkU(this));
        A00();
    }

    @Override // p000X.L6T
    public void ChJ(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        A0E(C1BN.A02(), enumC105054wK);
    }

    @Override // p000X.InterfaceC164327ly
    public void Cj8(P5M p5m) {
        C6PD[] c6pdArr;
        String str;
        if (this.A0H == null || !this.A0q || (c6pdArr = p5m.formats) == null || c6pdArr.length <= 0 || (str = c6pdArr[0].mimeType) == null) {
            return;
        }
        String str2 = C24750yX.A0W("video", 1, str) ? "ABR" : "Audio ABR";
        C6IC c6ic = this.A0H;
        if (c6ic != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            C6PD[] c6pdArr2 = p5m.formats;
            if (c6pdArr2 != null) {
                for (C6PD c6pd : c6pdArr2) {
                    if (c6pd.mimeType != null) {
                        sbA0k.append(c6pd.mimeType.startsWith("video") ? c6pd.fbQualityLabel : AbstractC10760Rg.A0D(c6pd.bitrate / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, "kbps"));
                    }
                    AnonymousClass001.A1G(sbA0k);
                }
            }
            AbstractC50864Ofz.A1O(c6ic, str2, AbstractC10760Rg.A0k(sbA0k.length() >= 2 ? sbA0k.substring(0, sbA0k.length() - 2) : "Unknown", ", Reasons= ", p5m.decisionReasons));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0024  */
    @Override // p000X.InterfaceC164327ly
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CjF(C139656gF c139656gF) {
        int i;
        boolean z;
        C6IC c6ic = this.A0H;
        if (c6ic == null || !this.A0q || (i = c139656gF.streamType) == EnumC132956Mw.LIVE_MANIFEST.value) {
            return;
        }
        if (i == EnumC132956Mw.DASH_VIDEO.value || i == EnumC132956Mw.PROGRESSIVE.value) {
            z = true;
        } else {
            z = false;
            if (i == EnumC132956Mw.LIVE_VIDEO.value) {
            }
        }
        AbstractC50864Ofz.A1O(c6ic, z ? "net-video" : "net-audio", StringFormatUtil.formatStrLocaleSafe(AbstractC165597oP.A00(240), Long.valueOf(AbstractC93734aB.A07(c139656gF.startVideoBandwidth)), Boolean.valueOf(c139656gF.cacheType == EnumC139586g8.CACHED)));
        C209639xz c209639xz = this.A0m;
        if (c209639xz != null) {
            c209639xz.A00(Ahp() - this.A09.Ava());
        }
    }

    @Override // p000X.InterfaceC164327ly
    public void CjI(C132196Jx c132196Jx) {
    }

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        String strValueOf = String.valueOf(this.A01);
        String strA00 = AbstractC36434HSp.A00(83);
        c6g2.A05(strA00, "mLastPlayPosition", strValueOf);
        c6g2.A05(strA00, "mWasPlayingBeforeSeek", String.valueOf(this.A0V));
        c6g2.A05(strA00, "isMute", String.valueOf(this.A0O));
        c6g2.A05(strA00, "mAudioFocusAcquired", String.valueOf(this.A0T));
        String strValueOf2 = String.valueOf(false);
        c6g2.A05(strA00, "mIsLiveRewound", strValueOf2);
        C6I3 c6i3 = this.A06;
        if (c6i3 != null) {
            c6g2.A05(strA00, "mRequestedPlayerType", c6i3.toString());
        }
        C6IC c6ic = this.A0H;
        if (c6ic != null) {
            c6g2.A05(strA00, "mRichVideoPlayerEventBus", String.valueOf(c6ic.hashCode()));
        } else {
            c6g2.A05(strA00, "Error", "PlaybackControllerEventButNotSet");
            c6g2.A03("PlaybackControllerEventButNotSet", C0RG.A00);
        }
        AbstractC51089Ojq abstractC51089Ojq = this.A0C;
        if (abstractC51089Ojq != null) {
            c6g2.A05(strA00, "surfaceId", AbstractC18990nK.A00(abstractC51089Ojq.A00));
        } else {
            c6g2.A05(strA00, "Error", "SurfaceNotSet");
            c6g2.A03("SurfaceNotSet", C0RG.A00);
        }
        c6g2.A05(strA00, "mCurrentlyBoundVideoId", this.A0K);
        c6g2.A05(strA00, "mCurrentlyBoundVideoHasNoAudio", String.valueOf(this.A0N));
        c6g2.A05(strA00, "mIsInstreamVideoAdPlayer", strValueOf2);
        c6g2.A05(strA00, "mHostVideoId", null);
        c6g2.A05(strA00, "mShouldCalculateTotalTimeSpent", strValueOf2);
        EnumC105054wK enumC105054wK = this.A08;
        if (enumC105054wK != null) {
            c6g2.A05(strA00, "mOriginalPlayReason", String.valueOf(enumC105054wK));
        }
        c6g2.A05(strA00, "mAudioFocusType", String.valueOf(this.A11));
        c6g2.A05(strA00, "isAllowDelayedSeekWhenPlaying", String.valueOf(this.A10));
        c6g2.A05(strA00, "mState", this.A0G.toString());
        EnumC105054wK enumC105054wK2 = this.A07;
        if (enumC105054wK2 != null) {
            c6g2.A05(strA00, "mEventTriggerType", enumC105054wK2.toString());
        }
        c6g2.A05(strA00, "mRefreshUrlNumRetries", String.valueOf(this.A02));
        this.A09.Cqg(c6g2);
    }

    @Override // p000X.L6T
    public void Cub(EnumC105054wK enumC105054wK, int i) {
        boolean z;
        int currentPosition;
        C24750yX.A0G(enumC105054wK, 1);
        this.A0p.set(null);
        this.A0o.set(null);
        InterfaceC56173RxD interfaceC56173RxD = this.A09;
        VideoPlayerParams videoPlayerParamsAi8 = interfaceC56173RxD.Ai8();
        if (videoPlayerParamsAi8 == null || !videoPlayerParamsAi8.A1a || enumC105054wK == EnumC105054wK.A1V) {
            z = false;
            currentPosition = interfaceC56173RxD.getCurrentPosition();
        } else {
            z = true;
            currentPosition = interfaceC56173RxD.AWp();
        }
        C6IX c6ix = this.A0G;
        C6IX c6ix2 = C6IX.A06;
        if (c6ix != c6ix2 || i <= 0 || currentPosition <= 0 || Math.abs(i - currentPosition) >= 200.0d) {
            C6IX c6ix3 = C6IX.A0A;
            if (c6ix != c6ix3) {
                this.A0V = c6ix == C6IX.A08;
            }
            C6IX c6ix4 = C6IX.A03;
            if (c6ix != c6ix4) {
                A04(EnumC105054wK.A2f, this, c6ix3);
            }
            if (this.A0V) {
                this.A09.Cgd(EnumC105054wK.A2M);
                A00();
            }
            if (enumC105054wK != EnumC105054wK.A1V && enumC105054wK != EnumC105054wK.A1s) {
                InterfaceC56173RxD interfaceC56173RxD2 = this.A09;
                VideoPlayerParams videoPlayerParamsAi82 = interfaceC56173RxD2.Ai8();
                if (videoPlayerParamsAi82 == null || !videoPlayerParamsAi82.A1a) {
                    if (interfaceC56173RxD2.BNC() > 0 && this.A09.BNC() - i < 500) {
                        i -= 1000;
                    } else if (i < 0) {
                        this.A0J.A05("playback", AbstractC93744aC.A0v("Negative seekTime is passed: %d, %d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(i), this.A09.BNC()), 2)), this.A0K);
                    }
                }
                i = (int) Math.max(0.0d, i);
            }
            if (!this.A0V) {
                this.A09.Cub(enumC105054wK, i);
            }
            if (z) {
                A09(this, this.A09.getCurrentPosition());
            } else {
                A09(this, i);
            }
            if (this.A0V) {
                A04(EnumC105054wK.A2f, this, c6ix4);
                this.A09.ChL(new C51118OkO(i, -1), EnumC105054wK.A2M);
                A08(this);
            } else if (this.A0G != c6ix4) {
                A04(enumC105054wK, this, c6ix2);
            }
        }
    }

    @Override // p000X.L6Q
    public void D0L(EnumC105054wK enumC105054wK, boolean z) {
        C24750yX.A0G(enumC105054wK, 1);
        this.A0U = z;
        if (z) {
            this.A09.Cgd(enumC105054wK);
        }
    }

    @Override // p000X.L6Q
    public void D3z(AbstractC51089Ojq abstractC51089Ojq) {
        this.A0C = abstractC51089Ojq;
        this.A09.D3z(abstractC51089Ojq);
    }

    @Override // p000X.InterfaceC44592KzC
    public boolean isPlaying() {
        return this.A09.isPlaying();
    }
}
