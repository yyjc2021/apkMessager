package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.fbgrootplayer.FbGrootDebugDataModel;
import com.facebook.video.heroplayer.common.MosScoreCalculation;
import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import redex.C$StoreFenceHelper;

/* renamed from: X.7sI */
/* loaded from: classes5.dex */
public final class C167327sI implements InterfaceC165417nv, L6S, InterfaceC165437nx, InterfaceC164327ly {
    public static int A2f = -1;
    public static final Set A2g = new HashSet(AbstractC16250gj.A1H(EnumC51000OiK.A1A, EnumC51000OiK.A1B, EnumC51000OiK.A1C, EnumC51000OiK.A1H));
    public float A00;
    public int A01;
    public int A02;
    public Handler A03;
    public ViewGroup A04;
    public C115585c8 A05;
    public AnonymousClass893 A06;
    public RunnableC21545AQv A07;
    public C89L A08;
    public AnonymousClass890 A09;
    public AnonymousClass894 A0A;
    public C6JZ A0B;
    public C6JY A0C;
    public C53860QhX A0D;
    public C6PD A0E;
    public C132016Je A0F;
    public AbstractRunnableC21667AVn A0G;
    public C209639xz A0H;
    public C52385PmR A0I;
    public C50968Oho A0J;
    public Boolean A0K;
    public Boolean A0L;
    public Long A0M;
    public Object A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public List A0S;
    public AtomicBoolean A0T;
    public AtomicBoolean A0U;
    public AtomicReference A0V;
    public AtomicReference A0W;
    public AtomicReference A0X;
    public AtomicReference A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public float A0g;
    public C56522SCd A0h;
    public C6JT A0i;
    public AH2 A0j;
    public AtomicReference A0k;
    public AtomicReference A0l;
    public final int A0m;
    public final int A0n;
    public final Context A0o;
    public final Handler A0p;
    public final InterfaceC12540aG A0q;
    public final C30041Ly A0r;
    public final C1CI A0s;
    public final C113595Um A0t;
    public final InterfaceC44587Kz7 A0u;
    public final C0M4 A0v;
    public final C0M4 A0w;
    public final C0M4 A0x;
    public final C0M4 A0y;
    public final C273418w A0z;
    public final C273418w A10;
    public final C273418w A11;
    public final C273418w A12;
    public final InterfaceC90164Io A13;
    public final C103434sb A14;
    public final C6JG A15;
    public final C188978vO A16;
    public final C52R A17;
    public final C6JJ A18;
    public final C115545c3 A19;
    public final C206419qh A1A;
    public final AnonymousClass898 A1B;
    public final C1734988i A1C;
    public final AnonymousClass897 A1D;
    public final C131276Fw A1E;
    public final C6JS A1F;
    public final C1736088u A1G;
    public final C1735988t A1H;
    public final C88n A1I;
    public final AnonymousClass895 A1J;
    public final C1735288l A1K;
    public final C1735788r A1L;
    public final C1736288w A1M;
    public final C1735888s A1N;
    public final HeroPlayerSetting A1O;
    public final C188968vN A1P;
    public final C6G0 A1Q;
    public final Runnable A1R;
    public final Set A1S;
    public final ScheduledExecutorService A1T;
    public final AtomicBoolean A1U;
    public final AtomicBoolean A1V;
    public final AtomicBoolean A1W;
    public final AtomicBoolean A1X;
    public final AtomicBoolean A1Y;
    public final AtomicBoolean A1Z;
    public final AtomicBoolean A1a;
    public final AtomicBoolean A1b;
    public final AtomicBoolean A1c;
    public final AtomicBoolean A1d;
    public final AtomicBoolean A1e;
    public final AtomicBoolean A1f;
    public final AtomicBoolean A1g;
    public final AtomicBoolean A1h;
    public final AtomicBoolean A1i;
    public final AtomicBoolean A1j;
    public final AtomicBoolean A1k;
    public final AtomicBoolean A1l;
    public final AtomicBoolean A1m;
    public final AtomicBoolean A1n;
    public final AtomicBoolean A1o;
    public final AtomicInteger A1p;
    public final AtomicInteger A1q;
    public final AtomicInteger A1r;
    public final AtomicInteger A1s;
    public final AtomicReference A1t;
    public final AtomicReference A1u;
    public final AtomicReference A1v;
    public final AtomicReference A1w;
    public final AtomicReference A1x;
    public final AtomicReference A1y;
    public final AtomicReference A1z;
    public final AtomicReference A20;
    public final AtomicReference A21;
    public final AtomicReference A22;
    public final AtomicReference A23;
    public final AtomicReference A24;
    public final AtomicReference A25;
    public final AtomicReference A26;
    public final AtomicReference A27;
    public final AtomicReference A28;
    public final AtomicReference A29;
    public final boolean A2A;
    public final boolean A2B;
    public final boolean A2C;
    public final Looper A2D;
    public final C82513sD A2E;
    public final CallerContext A2F;
    public final C0Js A2G;
    public final C0M4 A2H;
    public final C0M4 A2I;
    public final C119055j4 A2J;
    public final C6JO A2K;
    public final C6JB A2L;
    public final C6JC A2M;
    public final C143506nH A2N;
    public final C132036Jg A2O;
    public final InterfaceC55813Rq9 A2P;
    public final InterfaceC56030Ruc A2Q;
    public final C1735588p A2R;
    public final C1735388m A2S;
    public final C1735488o A2T;
    public final C1735688q A2U;
    public final C1736188v A2V;
    public final InterfaceC51007OiR A2W;
    public final C6JN A2X;
    public final C188958vM A2Y;
    public final AnonymousClass891 A2Z;
    public final C1071251k A2a;
    public final Set A2b;
    public final AtomicBoolean A2c;
    public final AtomicBoolean A2d;
    public final AtomicReference A2e;
    public final AtomicBoolean ignoreSurfaceDestroy;

    /* JADX WARN: Type inference failed for: r0v171, types: [X.898] */
    public C167327sI(Context context, Looper looper, InterfaceC12540aG interfaceC12540aG, C30041Ly c30041Ly, C82513sD c82513sD, CallerContext callerContext, C1CI c1ci, C0Js c0Js, C113595Um c113595Um, InterfaceC44587Kz7 interfaceC44587Kz7, C0M4 c0m4, C0M4 c0m42, C0M4 c0m43, C0M4 c0m44, C0M4 c0m45, C103434sb c103434sb, C6JG c6jg, C119055j4 c119055j4, C188978vO c188978vO, C6JO c6jo, C6JB c6jb, C52R c52r, C6JC c6jc, C6JJ c6jj, C115545c3 c115545c3, C143506nH c143506nH, C132036Jg c132036Jg, C206419qh c206419qh, C1734988i c1734988i, C131276Fw c131276Fw, C6JS c6js, InterfaceC51007OiR interfaceC51007OiR, C6JN c6jn, HeroPlayerSetting heroPlayerSetting, C188958vM c188958vM, C188968vN c188968vN, C6G0 c6g0, C1071251k c1071251k, ScheduledExecutorService scheduledExecutorService, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean zAcD;
        boolean zAcD2;
        boolean zAcD3;
        C55592e6 c55592e6;
        C24750yX.A0G(c131276Fw, 2);
        C24750yX.A0G(looper, 4);
        C24750yX.A0G(heroPlayerSetting, 5);
        C24750yX.A0G(c103434sb, 6);
        C24750yX.A0G(c6jg, 7);
        C24750yX.A0G(c115545c3, 8);
        C24750yX.A0G(c143506nH, 9);
        C24750yX.A0G(c52r, 10);
        C24750yX.A0G(c6jj, 11);
        C24750yX.A0G(c0Js, 12);
        C24750yX.A0G(c0m4, 13);
        C24750yX.A0G(c6g0, 14);
        C24750yX.A0G(c1ci, 16);
        C24750yX.A0G(c0m42, 17);
        C24750yX.A0G(c6jb, 18);
        C24750yX.A0G(c6jc, 19);
        C24750yX.A0G(c188958vM, 20);
        C24750yX.A0G(scheduledExecutorService, 21);
        C24750yX.A0G(c0m43, 23);
        C24750yX.A0G(c119055j4, 28);
        C24750yX.A0G(context, 30);
        C24750yX.A0G(interfaceC12540aG, 33);
        C24750yX.A0G(c188968vN, 34);
        C24750yX.A0G(c6jo, 35);
        C24750yX.A0G(c188978vO, 36);
        C24750yX.A0G(c113595Um, 37);
        C24750yX.A0G(c0m44, 38);
        C24750yX.A0G(c30041Ly, 39);
        C24750yX.A0G(c132036Jg, 40);
        C24750yX.A0G(interfaceC51007OiR, 44);
        C24750yX.A0G(interfaceC44587Kz7, 45);
        C24750yX.A0G(c6js, 49);
        C24750yX.A0G(c1071251k, 50);
        this.A1E = c131276Fw;
        this.A1A = c206419qh;
        this.A2D = looper;
        this.A1O = heroPlayerSetting;
        this.A14 = c103434sb;
        this.A15 = c6jg;
        this.A19 = c115545c3;
        this.A2N = c143506nH;
        this.A17 = c52r;
        this.A18 = c6jj;
        this.A2G = c0Js;
        this.A2I = c0m4;
        this.A1Q = c6g0;
        this.A2E = c82513sD;
        this.A0s = c1ci;
        this.A0x = c0m42;
        this.A2L = c6jb;
        this.A2M = c6jc;
        this.A2Y = c188958vM;
        this.A1T = scheduledExecutorService;
        this.A2C = z;
        this.A0y = c0m43;
        this.A2J = c119055j4;
        this.A1C = c1734988i;
        this.A0o = context;
        this.A2F = callerContext;
        this.A0q = interfaceC12540aG;
        this.A1P = c188968vN;
        this.A2K = c6jo;
        this.A16 = c188978vO;
        this.A0t = c113595Um;
        this.A2H = c0m44;
        this.A0r = c30041Ly;
        this.A2O = c132036Jg;
        this.A0n = i;
        this.A0v = c0m45;
        this.A2W = interfaceC51007OiR;
        this.A0u = interfaceC44587Kz7;
        this.A2X = c6jn;
        this.A2B = z5;
        this.A1F = c6js;
        this.A2a = c1071251k;
        this.A13 = C1CO.A08();
        this.A1K = new C1735288l();
        this.A2S = new C1735388m();
        this.A1I = new C88n();
        this.A2T = new C1735488o();
        this.A2R = new C1735588p();
        this.A2U = new C1735688q();
        this.A1L = new C1735788r();
        this.A1N = new C1735888s();
        this.A1H = new C1735988t();
        this.A1G = new AbstractC50904Ogj(this.A0o) { // from class: X.88u
            public final Context A00;

            public C1736088u(Context context2) {
                this.A00 = context2;
            }
        };
        this.A2V = new C1736188v();
        this.A1M = new C1736288w();
        this.A1z = new AtomicReference(null);
        this.A1x = new AtomicReference(null);
        this.A0U = new AtomicBoolean(false);
        this.A0p = new Handler(this.A2D);
        this.A0g = -1.0f;
        this.A1w = new AtomicReference(Collections.emptyList());
        this.A1v = new AtomicReference("");
        this.A29 = new AtomicReference("");
        this.A2Q = new C1736388x(this);
        this.A2P = new InterfaceC55813Rq9() { // from class: X.88y
            @Override // p000X.InterfaceC55813Rq9
            public void C4L(int i2) {
                C6JZ c6jz;
                C167327sI c167327sI = this.A00;
                String strBNI = c167327sI.BNI();
                String strA0Z = AbstractC10760Rg.A0Z(i2 == 2 ? "Delayed" : "Failed", " to acquire audio focus");
                C115545c3 c115545c32 = c167327sI.A19;
                EnumC51121OkR enumC51121OkR = EnumC51121OkR.A02;
                EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0A;
                c115545c32.A0r(enumC51000OiK, enumC51121OkR, strBNI, strA0Z);
                c167327sI.A1Q.A03(enumC51000OiK, enumC51121OkR, strBNI, strA0Z);
                C115415bo c115415bo = c167327sI.A1O.loggerSDKConfig;
                if (c115415bo == null || !c115415bo.mEnableWarningFromGrootPlayer || (c6jz = c167327sI.A0B) == null) {
                    return;
                }
                c6jz.A01(enumC51000OiK, enumC51121OkR, strA0Z);
            }

            @Override // p000X.InterfaceC55813Rq9
            public void C4P(int i2) {
                C6JZ c6jz;
                String strA0Z = AbstractC10760Rg.A0Z(i2 == 2 ? "Delayed" : "Failed", " to release audio focus");
                C167327sI c167327sI = this.A00;
                String strBNI = c167327sI.BNI();
                C115545c3 c115545c32 = c167327sI.A19;
                EnumC51121OkR enumC51121OkR = EnumC51121OkR.A02;
                EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0E;
                c115545c32.A0r(enumC51000OiK, enumC51121OkR, strBNI, strA0Z);
                c167327sI.A1Q.A03(enumC51000OiK, enumC51121OkR, strBNI, strA0Z);
                C115415bo c115415bo = c167327sI.A1O.loggerSDKConfig;
                if (c115415bo == null || !c115415bo.mEnableWarningFromGrootPlayer || (c6jz = c167327sI.A0B) == null) {
                    return;
                }
                c6jz.A01(enumC51000OiK, enumC51121OkR, strA0Z);
            }
        };
        this.A11 = C273518x.A00(66886);
        this.A1r = new AtomicInteger(1);
        this.A1X = new AtomicBoolean(false);
        this.A1c = new AtomicBoolean(false);
        this.A1j = new AtomicBoolean(false);
        this.A1h = new AtomicBoolean(false);
        this.A1f = new AtomicBoolean(false);
        this.A0z = C273518x.A00(16691);
        this.A0W = new AtomicReference(null);
        this.A25 = new AtomicReference(null);
        this.A1t = new AtomicReference(false);
        this.A1S = Collections.synchronizedSet(new HashSet());
        this.A1U = new AtomicBoolean(false);
        this.A1V = new AtomicBoolean(false);
        this.A1o = new AtomicBoolean(false);
        this.A1d = new AtomicBoolean(false);
        this.A1W = new AtomicBoolean(false);
        this.A2c = new AtomicBoolean(false);
        this.A2d = new AtomicBoolean(true);
        this.A23 = new AtomicReference(EnumC1736588z.A03);
        this.A2e = new AtomicReference(null);
        this.A24 = new AtomicReference(null);
        this.A00 = -1.0f;
        this.A0T = new AtomicBoolean(false);
        this.ignoreSurfaceDestroy = new AtomicBoolean(false);
        this.A1s = new AtomicInteger(0);
        this.A09 = new AnonymousClass890();
        this.A1g = new AtomicBoolean(false);
        this.A1e = new AtomicBoolean(false);
        this.A1Y = new AtomicBoolean(false);
        this.A1u = new AtomicReference(null);
        this.A1m = new AtomicBoolean(false);
        this.A1q = new AtomicInteger(0);
        this.A12 = C273518x.A00(67622);
        this.A10 = C273518x.A00(67633);
        this.A1Z = new AtomicBoolean(false);
        this.A0R = "";
        this.A0Q = "";
        this.A1p = new AtomicInteger(0);
        this.A2A = ((MobileConfigUnsafeContext) this.A13).Ac4(36315799618922777L);
        this.A0w = C273518x.A00(66151);
        this.A1b = new AtomicBoolean(false);
        this.A1a = new AtomicBoolean();
        this.A2Z = new AnonymousClass891(AbstractC10760Rg.A0V("_UniqueKey_", AnonymousClass891.A01.incrementAndGet()));
        this.A1y = new AtomicReference(AnonymousClass892.A04);
        this.A1i = new AtomicBoolean(false);
        C02M.A05("FbGrootPlayer.ctor", -639962680);
        try {
            C188978vO c188978vO2 = this.A16;
            String hexString = Integer.toHexString(hashCode());
            if (AbstractC131976Ja.A00()) {
                C273418w.A0C(c188978vO2.A00).markEventBuilder(1900625, "fbgroot_initialized").annotate("fbgroot_player", hexString).setLevel(7).report();
            }
            this.A22 = new AtomicReference(PlayerOrigin.A0m);
            this.A0Y = new AtomicReference(C6I3.A0N);
            this.A0X = new AtomicReference(EnumC105054wK.A2g);
            this.A0l = new AtomicReference(null);
            this.A0k = new AtomicReference(null);
            this.A0V = new AtomicReference(C6I4.A05);
            this.A05 = AbstractC203929mD.A00();
            this.A0U = new AtomicBoolean();
            this.A03 = new Handler(this.A2D);
            if (this.A2C) {
                this.A0H = new C209639xz(this.A2G);
            }
            this.A0U.set(((C105724xx) this.A0x.get()).A00 == 0);
            this.A06 = new AnonymousClass893(this);
            this.A09 = new AnonymousClass890();
            this.A0A = new AnonymousClass894(this.A1Q);
            C6JT c6jt = new C6JT();
            this.A0i = c6jt;
            this.A0C = new C6JY(this.A0v, this.A14.A0b ? this.A18 : null, c6jt, this, "groot");
            C115585c8 c115585c8 = this.A05;
            if (c115585c8.A0x) {
                zAcD = c115585c8.A0w;
            } else {
                zAcD = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36312995009009873L);
                c115585c8.A0w = zAcD;
                c115585c8.A0x = true;
            }
            this.A0f = zAcD;
            C115415bo c115415bo = this.A1O.loggerSDKConfig;
            if (c115415bo != null && c115415bo.mEnableNavChainTagsAnnouncer && !((MobileConfigUnsafeContext) C103434sb.A01(this.A14)).Ac4(36323131131056079L) && (c55592e6 = (C55592e6) this.A0v.get()) != null) {
                c55592e6.A0D(this.A1G);
            }
            C6JY c6jy = this.A0C;
            C6JZ c6jz = new C6JZ();
            c6jz.A01 = c6jy;
            this.A0B = c6jz;
            C1735288l c1735288l = this.A1K;
            C24750yX.A0G(c1735288l, 0);
            ((AbstractC50904Ogj) c1735288l).A00 = c6jz;
            C6JZ c6jz2 = this.A0B;
            C1735388m c1735388m = this.A2S;
            C24750yX.A0G(c1735388m, 0);
            c1735388m.A00 = c6jz2;
            C6JZ c6jz3 = this.A0B;
            C88n c88n = this.A1I;
            C24750yX.A0G(c88n, 0);
            c88n.A00 = c6jz3;
            C6JZ c6jz4 = this.A0B;
            C1735488o c1735488o = this.A2T;
            C24750yX.A0G(c1735488o, 0);
            c1735488o.A00 = c6jz4;
            C6JZ c6jz5 = this.A0B;
            C1735588p c1735588p = this.A2R;
            C24750yX.A0G(c1735588p, 0);
            c1735588p.A00 = c6jz5;
            C6JZ c6jz6 = this.A0B;
            C1735788r c1735788r = this.A1L;
            C24750yX.A0G(c1735788r, 0);
            c1735788r.A00 = c6jz6;
            C6JZ c6jz7 = this.A0B;
            C1735888s c1735888s = this.A1N;
            C24750yX.A0G(c1735888s, 0);
            c1735888s.A00 = c6jz7;
            C6JZ c6jz8 = this.A0B;
            C1735988t c1735988t = this.A1H;
            C24750yX.A0G(c1735988t, 0);
            c1735988t.A00 = c6jz8;
            C6JZ c6jz9 = this.A0B;
            C1736088u c1736088u = this.A1G;
            C24750yX.A0G(c1736088u, 0);
            ((AbstractC50904Ogj) c1736088u).A00 = c6jz9;
            C6JZ c6jz10 = this.A0B;
            C1736188v c1736188v = this.A2V;
            C24750yX.A0G(c1736188v, 0);
            c1736188v.A00 = c6jz10;
            C6JZ c6jz11 = this.A0B;
            C1735688q c1735688q = this.A2U;
            C24750yX.A0G(c1735688q, 0);
            ((AbstractC50904Ogj) c1735688q).A00 = c6jz11;
            C6JZ c6jz12 = this.A0B;
            C1736288w c1736288w = this.A1M;
            C24750yX.A0G(c1736288w, 0);
            c1736288w.A00 = c6jz12;
            C115585c8 c115585c82 = this.A05;
            if (c115585c82.A18) {
                zAcD2 = c115585c82.A17;
            } else {
                zAcD2 = ((MobileConfigUnsafeContext) c115585c82.A4q).AcD(C1DO.A09, 36322632912555225L);
                c115585c82.A17 = zAcD2;
                c115585c82.A18 = true;
            }
            AnonymousClass895 anonymousClass895 = zAcD2 ? new AnonymousClass895() : null;
            this.A1J = anonymousClass895;
            if (anonymousClass895 != null) {
                anonymousClass895.A00 = this.A0B;
            }
            C02M.A00(1539739926);
            this.A1l = new AtomicBoolean(z2);
            this.A1k = new AtomicBoolean(z3);
            this.A1n = new AtomicBoolean(z4);
            this.A20 = new AtomicReference(null);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A0o, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C6J8 c6j8 = new C6J8(C1BN.A06(interfaceC90234Iy));
            c6j8.A02 = new VideoPlayerParams(new C6J1());
            c6j8.A02(this.A2F);
            AtomicReference atomicReference = new AtomicReference(c6j8.A01());
            this.A27 = atomicReference;
            this.A26 = new AtomicReference(atomicReference.get());
            this.A28 = new AtomicReference(null);
            this.A21 = new AtomicReference(new Pair("", ""));
            C115585c8 c115585c83 = this.A05;
            if (c115585c83.A0v) {
                zAcD3 = c115585c83.A0u;
            } else {
                zAcD3 = ((MobileConfigUnsafeContext) c115585c83.A4q).AcD(C1DO.A09, 36312995030636850L);
                c115585c83.A0u = zAcD3;
                c115585c83.A0v = true;
            }
            this.A1R = zAcD3 ? null : new Runnable() { // from class: X.896
                public static final String __redex_internal_original_name = "FbGrootPlayer$2";

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    String strName;
                    C167327sI c167327sI = this.A00;
                    C6J9 c6j9BB3 = c167327sI.BB3();
                    String strA03 = c6j9BB3 != null ? c6j9BB3.A03() : null;
                    AtomicReference atomicReference2 = c167327sI.A1z;
                    Object obj = atomicReference2.get();
                    if (c167327sI.A1W.get() || !c167327sI.B6L().A00() || obj == null) {
                        return;
                    }
                    if (strA03 == null) {
                        strA03 = "nullVideoId";
                    }
                    C188978vO c188978vO3 = c167327sI.A16;
                    String strA16 = AbstractC165627oS.A16(c167327sI);
                    String strA17 = AbstractC165627oS.A17(atomicReference2);
                    String strA172 = c167327sI.A17();
                    HashMap mapA0F = C167327sI.A0F(null, c167327sI, C167327sI.A03(c167327sI));
                    if (AbstractC131976Ja.A00()) {
                        mapA0F.put("blackscreen_time_in_ms", String.valueOf(MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS));
                        C188978vO.A01(c188978vO3, strA16, strA17, strA172, "fbgroot_blackscreenDetected", mapA0F);
                    }
                    PlayerOrigin playerOriginB6J = c167327sI.B6J();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("EventName", "BlackscreenDetected");
                    mapA0w.put("VideoId", strA03);
                    C6I3 c6i3 = (C6I3) c167327sI.A0Y.get();
                    String str2 = StrictModeDI.empty;
                    if (c6i3 == null || (str = c6i3.value) == null) {
                        str = StrictModeDI.empty;
                    }
                    mapA0w.put(AbstractC93724aA.A00(824), str);
                    AbstractC93744aC.A1M(playerOriginB6J, "PlayerOrigin", mapA0w);
                    EnumC1736588z enumC1736588z = (EnumC1736588z) c167327sI.A23.get();
                    if (enumC1736588z != null && (strName = enumC1736588z.name()) != null) {
                        str2 = strName;
                    }
                    mapA0w.put("PlayerReuseState", str2);
                    PlayerOrigin playerOriginB6J2 = c167327sI.B6J();
                    C24750yX.A0G(playerOriginB6J2, 1);
                    ((C188988vP) C28231Dh.A01(C18N.A0D(), 66888)).A00(playerOriginB6J2, strA03, mapA0w, 1900627);
                    C1BN.A0A();
                    C273418w.A0C(((C188988vP) C28231Dh.A01(C18N.A0D(), 66888)).A00).markerEnd(1900627, strA03.length() == 0 ? 0 : strA03.hashCode(), (short) 2);
                }
            };
            this.A2b = Collections.newSetFromMap(new WeakHashMap());
            if (this.A1O.enableBusySignalToFramework) {
                this.A0N = new Object();
            }
            this.A1D = new AnonymousClass897(this.A19, this, this.A1Q);
            this.A0m = 3;
            this.A1B = new Object() { // from class: X.898
                public final DateFormat A00 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSSS", Locale.US);
                public final List A01;

                {
                    List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                    C24750yX.A0C(listSynchronizedList);
                    this.A01 = listSynchronizedList;
                }
            };
        } catch (Throwable th) {
            C02M.A00(-1903161441);
            throw th;
        }
    }

    public static final float A00(C6I3 c6i3, C167327sI c167327sI) {
        boolean zA1V;
        C115585c8 c115585c8 = c167327sI.A05;
        if (!c115585c8.A0I()) {
            return -1.0f;
        }
        if (C6I3.A0F == c6i3) {
            if (c115585c8.A3R) {
                zA1V = c115585c8.A3Q;
            } else {
                zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995031095606L);
                c115585c8.A3Q = zA1V;
                c115585c8.A3R = true;
            }
            if (zA1V && c167327sI.A00 >= 0.0f) {
                return c167327sI.A0u.BbM() ? 1.0f : 0.0f;
            }
        }
        AbstractC93754aD.A14(c167327sI.A0o);
        C4A5 c4a5A03 = C1CO.A03();
        if (c167327sI.A0g >= 0.0f && ((MobileConfigUnsafeContext) c4a5A03).Ac4(72343973867366683L)) {
            c167327sI.A00 = c167327sI.A0g;
        }
        return c167327sI.A00;
    }

    public static final int A01(List list, int i) {
        if (list == null) {
            return i;
        }
        Iterator it = list.iterator();
        int i2 = i;
        while (it.hasNext()) {
            C200059d8 c200059d8 = (C200059d8) it.next();
            long j = i;
            long j2 = c200059d8.A01;
            if (j < j2) {
                return i2;
            }
            if (j2 <= j && j < c200059d8.A00) {
                C18960nH.A0O("FbGrootPlayer", "getPositionWithoutGaps called for position within the gaps %s", AnonymousClass001.A1Z(i));
                return i2 - (i - ((int) j2));
            }
            i2 -= (int) (c200059d8.A00 - j2);
        }
        return i2;
    }

    public static final FrameLayout.LayoutParams A02(View view, C167327sI c167327sI) {
        Object tag;
        PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
        if (playerOrigin == null || !C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin.A00) || (tag = view.getTag()) == null || !(tag instanceof FrameLayout.LayoutParams)) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            return (FrameLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public static final C167227rv A03(C167327sI c167327sI) {
        String strBNI = c167327sI.BNI();
        PlayerOrigin playerOriginB6J = c167327sI.B6J();
        if (strBNI == null || strBNI.length() <= 0 || playerOriginB6J == null) {
            return null;
        }
        return c167327sI.A1E.A07(playerOriginB6J, strBNI);
    }

    public static final AudioFocusLossSettings A04(C167327sI c167327sI, AudioFocusLossSettings audioFocusLossSettings) {
        boolean zAcD;
        C115585c8 c115585c8 = c167327sI.A05;
        if (c115585c8.A16) {
            zAcD = c115585c8.A15;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36312995028998436L);
            c115585c8.A15 = zAcD;
            c115585c8.A16 = true;
        }
        if (!zAcD) {
            return audioFocusLossSettings;
        }
        C6J6 c6j6 = C6J6.PAUSE;
        return new AudioFocusLossSettings(c6j6, c6j6);
    }

    /* JADX WARN: Removed duplicated region for block: B:304:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x029f A[Catch: all -> 0x0312, TryCatch #1 {all -> 0x0312, blocks: (B:367:0x0255, B:369:0x0260, B:371:0x0264, B:372:0x0266, B:374:0x026a, B:375:0x026e, B:377:0x0276, B:379:0x027c, B:381:0x0287, B:391:0x02a4, B:392:0x02ab, B:393:0x02af, B:390:0x029f), top: B:429:0x0255 }] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x02c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C132016Je A05(VideoPlayerParams videoPlayerParams) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean zA05;
        boolean zA052;
        int i2;
        float fA00;
        boolean z4;
        boolean z5;
        boolean z6;
        long j;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        C82N c82n;
        String str;
        String strBNI;
        String str2;
        C7YO c7yoA0o;
        VideoPlayerParams videoPlayerParams2;
        VideoPlayerParams videoPlayerParams3;
        ImmutableMap immutableMap;
        C6J9 c6j9BB3;
        VideoPlayerParams videoPlayerParams4;
        String strA1A;
        C02M.A05("FbGrootPlayer.getVideoPlayRequest", -465981674);
        try {
            C02M.A05("FbGrootPlayer.getVideoPlayRequestBuilder", 26736042);
            try {
                PlayerOrigin playerOrigin = (PlayerOrigin) this.A22.get();
                AtomicReference atomicReference = this.A0Y;
                C6I3 c6i3 = (C6I3) atomicReference.get();
                C24750yX.A0F(playerOrigin);
                C131986Jb c131986JbA01 = AbstractC50925Oh7.A01(playerOrigin, videoPlayerParams, this.A0b);
                boolean zA0o = A0o(this);
                boolean zA0p = A0p(this);
                boolean zA0i = A0i(videoPlayerParams, this);
                boolean z11 = false;
                if (zA0o || zA0p || zA0i) {
                    z = A0l(this) ? false : true;
                }
                int i3 = -1;
                try {
                    ImmutableMap immutableMap2 = videoPlayerParams.A0e;
                    if (immutableMap2 != null && (strA1A = AbstractC165607oQ.A1A(immutableMap2, "position_in_unit")) != null) {
                        i3 = Integer.parseInt(strA1A);
                    }
                } catch (NumberFormatException unused) {
                }
                C6J9 c6j9 = (C6J9) this.A27.get();
                if (A0m(this) || ((c6j9BB3 = BB3()) != null && (videoPlayerParams4 = c6j9BB3.A03) != null && videoPlayerParams4.A1R)) {
                    z2 = this.A1O.enableNeedCenteringIndependentlyGroot;
                }
                boolean zA0m = A0m(this);
                C115585c8 c115585c8 = this.A05;
                boolean zA00 = AbstractC188388uP.A00(c115585c8, playerOrigin, zA0m);
                if (!this.A1l.get()) {
                    z3 = zA00;
                }
                C6I3 c6i32 = (C6I3) atomicReference.get();
                String str3 = c6i32 != null ? c6i32.value : null;
                EnumC115975cr enumC115975cr = EnumC115975cr.IN_PLAY;
                int i4 = videoPlayerParams.A0b.mValue;
                String strA1A2 = null;
                C103414sZ c103414sZ = new C103414sZ();
                Integer num = C0RG.A00;
                List list = null;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                boolean z12 = videoPlayerParams.A1J;
                Float f = videoPlayerParams.A0h;
                boolean z13 = videoPlayerParams.A1e;
                boolean zA0j = A0j(videoPlayerParams, this, z);
                int iA00 = this.A15.A00(playerOrigin, videoPlayerParams.A0I);
                boolean zA0s = A0s(this, c131986JbA01, videoPlayerParams.A15);
                int i5 = videoPlayerParams.A06;
                boolean z14 = videoPlayerParams.A00;
                boolean z15 = videoPlayerParams.A1N;
                try {
                    C02M.A05("FbGrootPlayer.setPlayRequestSessionId", -891228691);
                    String strA0e = C18O.A0e();
                    C02M.A00(-1071095298);
                    int i6 = videoPlayerParams.A0F;
                    int i7 = videoPlayerParams.A0G;
                    int i8 = this.A0n;
                    boolean z16 = videoPlayerParams.A1j;
                    AudioFocusLossSettings audioFocusLossSettingsA04 = A04(this, videoPlayerParams.A0c);
                    Boolean bool = videoPlayerParams.A0f;
                    if (z2 && this.A1k.get()) {
                        z11 = true;
                    }
                    boolean z17 = videoPlayerParams.A2G;
                    String str4 = videoPlayerParams.A0r;
                    AbstractC189078vY abstractC189078vY = AbstractC189078vY.$redex_init_class;
                    AbstractC188398uQ.A00(c115585c8, playerOrigin.A01, A0m(this));
                    boolean z18 = this.A2B;
                    AbstractC189068vX.A01.A00(c115585c8, c6i3, playerOrigin, c6j9);
                    C02M.A05("FbGrootPlayer.maybeGetVideoEffects", 438015511);
                    try {
                        C17700kr c17700kr = C17700kr.A00;
                        C24750yX.A0C(c17700kr);
                        C02M.A00(-1939267344);
                        arrayListA0t.clear();
                        arrayListA0t.addAll(c17700kr);
                        Float fA09 = A09(this);
                        int i9 = videoPlayerParams.A09;
                        int i10 = videoPlayerParams.A08;
                        InterfaceC55596RlJ interfaceC55596RlJ = videoPlayerParams.A0W;
                        boolean z19 = videoPlayerParams.A2F ? true : c115585c8.A0N() ? !videoPlayerParams.A1S : false;
                        int i11 = videoPlayerParams.A0K;
                        boolean z20 = videoPlayerParams.A13;
                        boolean z21 = videoPlayerParams.A16;
                        List list2 = videoPlayerParams.A0v;
                        boolean z22 = videoPlayerParams.A1p;
                        int i12 = videoPlayerParams.A0J;
                        boolean z23 = videoPlayerParams.A1n;
                        boolean z24 = videoPlayerParams.A1o;
                        try {
                            C02M.A05("FbGrootPlayer.setFOSPlayLowestQuality", 1527387926);
                            C0M4 c0m4 = this.A0z.A00;
                            zA05 = ((C40691qE) c0m4.get()).A05("freels_lowest_video_quality");
                            C02M.A00(607562148);
                            try {
                                C02M.A05("FbGrootPlayer.setFOSPreloadDisabled", 780646659);
                                zA052 = ((C40691qE) c0m4.get()).A05("disable_video_autoplay");
                                C02M.A00(507408701);
                                i2 = videoPlayerParams.A0H;
                                fA00 = A00(c6i3, this);
                                z4 = videoPlayerParams.A1r;
                                z5 = videoPlayerParams.A1B;
                                z6 = videoPlayerParams.A23;
                                j = videoPlayerParams.A0R;
                                z7 = videoPlayerParams.A2B;
                                z8 = videoPlayerParams.A1E;
                                z9 = videoPlayerParams.A1D;
                                z10 = videoPlayerParams.A2D;
                                mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A13;
                                if (mobileConfigUnsafeContext.Ac4(2342156004242233631L) && (immutableMap = videoPlayerParams.A0e) != null) {
                                    strA1A2 = AbstractC165607oQ.A1A(immutableMap, "upstream_player_source");
                                }
                                C82N c82n2 = (C82N) this.A28.get();
                                c82n = c82n2 != null ? c82n2 : null;
                                str = (!mobileConfigUnsafeContext.Ac4(2342157301300863243L) || c6j9 == null || (videoPlayerParams3 = c6j9.A03) == null) ? null : videoPlayerParams3.A0k;
                                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A0o);
                                strBNI = BNI();
                                C24750yX.A0G(fbUserSessionA0M, 1);
                                C02M.A05("AudioAndPlayerUtil.setAudioLangPreferenceInVideoPlayRequest", 892500473);
                            } catch (Throwable th) {
                                th = th;
                                i = 289388656;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 1253844220;
                        }
                        try {
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            ArrayList arrayListA0f = AbstractC165647oU.A0f();
                            String str5 = null;
                            if (c6j9 == null || (videoPlayerParams2 = c6j9.A03) == null) {
                                str2 = null;
                                if (c6j9 != null) {
                                }
                                String strA00 = C116885eQ.A02.A00();
                                if (list != null || list.isEmpty()) {
                                    if (str != null) {
                                        c7yoA0o = AbstractC165637oT.A0o(str, strA00, arrayListA0f);
                                        arrayListA0f.add(c7yoA0o);
                                    }
                                } else if (C18N.A1X(interfaceC90164IoA08, 2342168343659895058L)) {
                                    String strA01 = C3MD.A00.A01(str2, str5, strBNI, list);
                                    if (!C24750yX.areEqual(strA01, "original_language")) {
                                        if (strA01 != null) {
                                            arrayListA0f.add(AbstractC165617oR.A0c(strA01));
                                        }
                                        c7yoA0o = AbstractC165617oR.A0c(strA00);
                                        arrayListA0f.add(c7yoA0o);
                                    }
                                }
                                C02M.A00(-696575169);
                                boolean z25 = c115585c8.A0K();
                                boolean z26 = (B6N() != C6I3.A0F && mobileConfigUnsafeContext.Ac4(36312947766597813L)) || videoPlayerParams.A11;
                                C02M.A00(-1742774294);
                                C132016Je c132016JeA00 = AbstractC132006Jd.A00(interfaceC55596RlJ, c82n, audioFocusLossSettingsA04, enumC115975cr, c103414sZ, c131986JbA01, bool, fA09, f, num, "original_language", str3, str4, strA0e, strA1A2, list2, arrayListA0f, arrayListA0t, 1.5f, fA00, i5, i10, i9, 45000, 33000, i6, i7, i12, iA00, i11, i2, i3, i4, 0, i8, -1, j, false, false, false, z26, z20, zA0s, z21, zA05, zA052, z5, z9, z8, z12, z14, z15, true, z13, z16, z18, z25, z, z11, z23, z24, z22, zA0j, z4, false, z3, z6, z7, z10, z17, z19);
                                C02M.A00(-1112765836);
                                return c132016JeA00;
                            }
                            str2 = videoPlayerParams2.A0q;
                            VideoPlayerParams videoPlayerParams5 = c6j9.A03;
                            if (videoPlayerParams5 != null) {
                                list = videoPlayerParams5.A0w;
                                str5 = videoPlayerParams5.A0k;
                            }
                            String strA002 = C116885eQ.A02.A00();
                            if (list != null) {
                                if (str != null) {
                                }
                            }
                            C02M.A00(-696575169);
                            if (c115585c8.A0K()) {
                            }
                            if (B6N() != C6I3.A0F) {
                            }
                            C02M.A00(-1742774294);
                            C132016Je c132016JeA002 = AbstractC132006Jd.A00(interfaceC55596RlJ, c82n, audioFocusLossSettingsA04, enumC115975cr, c103414sZ, c131986JbA01, bool, fA09, f, num, "original_language", str3, str4, strA0e, strA1A2, list2, arrayListA0f, arrayListA0t, 1.5f, fA00, i5, i10, i9, 45000, 33000, i6, i7, i12, iA00, i11, i2, i3, i4, 0, i8, -1, j, false, false, false, z26, z20, zA0s, z21, zA05, zA052, z5, z9, z8, z12, z14, z15, true, z13, z16, z18, z25, z, z11, z23, z24, z22, zA0j, z4, false, z3, z6, z7, z10, z17, z19);
                            C02M.A00(-1112765836);
                            return c132016JeA002;
                        } catch (Throwable th3) {
                            th = th3;
                            i = 1306429709;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i = -1702715518;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    i = 2063870818;
                }
            } catch (Throwable th6) {
                C02M.A00(1247928802);
                throw th6;
            }
        } catch (Throwable th7) {
            C02M.A00(-1631982342);
            throw th7;
        }
    }

    private final InterfaceC56095Rvk A06(VideoPlayerParams videoPlayerParams, C50968Oho c50968Oho) {
        boolean zA1V;
        boolean zA1V2;
        boolean zA1V3;
        boolean zA1V4;
        boolean zA1V5;
        boolean zA1V6;
        boolean zA1V7;
        String strA19;
        boolean zA1V8;
        boolean zA1V9;
        double dAkV;
        boolean zA1V10;
        boolean zA1V11;
        boolean zA1V12;
        boolean zA1V13;
        Object objA00;
        boolean zA1V14;
        boolean zA1V15;
        boolean zA1V16;
        boolean zA1V17;
        boolean zA1V18;
        boolean zA1V19;
        VideoDataSource videoDataSource;
        String str;
        int i;
        boolean z = videoPlayerParams.A0x;
        c50968Oho.A07 = z;
        long j = videoPlayerParams.A0U;
        c50968Oho.A02 = j;
        C115585c8 c115585c8 = this.A05;
        if (c115585c8.A4M) {
            zA1V = c115585c8.A4L;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413143742034L);
            c115585c8.A4L = zA1V;
            c115585c8.A4M = true;
        }
        c50968Oho.A0c = zA1V;
        c50968Oho.A0L = A0n(this);
        if (c115585c8.A2d) {
            zA1V2 = c115585c8.A2c;
        } else {
            zA1V2 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413142038080L);
            c115585c8.A2c = zA1V2;
            c115585c8.A2d = true;
        }
        c50968Oho.A0C = zA1V2;
        if (c115585c8.A2f) {
            zA1V3 = c115585c8.A2e;
        } else {
            zA1V3 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413142103617L);
            c115585c8.A2e = zA1V3;
            c115585c8.A2f = true;
        }
        c50968Oho.A0D = zA1V3;
        if (c115585c8.A2n) {
            zA1V4 = c115585c8.A2m;
        } else {
            zA1V4 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413142169154L);
            c115585c8.A2m = zA1V4;
            c115585c8.A2n = true;
        }
        c50968Oho.A0S = zA1V4;
        c50968Oho.A0K = C18N.A1X(C103434sb.A01(this.A14), 36311556219080034L);
        c50968Oho.A0b = c115585c8.A0P();
        if (c115585c8.A36) {
            zA1V5 = c115585c8.A35;
        } else {
            zA1V5 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995028080924L);
            c115585c8.A35 = zA1V5;
            c115585c8.A36 = true;
        }
        c50968Oho.A0P = zA1V5;
        if (c115585c8.A3A) {
            zA1V6 = c115585c8.A39;
        } else {
            zA1V6 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995033127248L);
            c115585c8.A39 = zA1V6;
            c115585c8.A3A = true;
        }
        c50968Oho.A0R = zA1V6;
        int i2 = videoPlayerParams.A0Q;
        if (i2 > 0 && (i = videoPlayerParams.A0P) > 0) {
            c50968Oho.A04 = Double.valueOf(i2 / i);
        }
        c50968Oho.A05 = Integer.valueOf(AbstractC165627oS.A00(this.A1l.get() ? 1 : 0));
        if (c115585c8.A1E) {
            zA1V7 = c115585c8.A1D;
        } else {
            zA1V7 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292087038217L);
            c115585c8.A1D = zA1V7;
            c115585c8.A1E = true;
        }
        c50968Oho.A0G = zA1V7;
        if (c115585c8.A2D) {
            strA19 = c115585c8.A0D;
        } else {
            strA19 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36877242040386341L);
            c115585c8.A0D = strA19;
            c115585c8.A2D = true;
        }
        List listA00 = C115585c8.A00(strA19);
        C24750yX.A0G(listA00, 0);
        c50968Oho.A06 = listA00;
        if (c115585c8.A2F) {
            zA1V8 = c115585c8.A2E;
        } else {
            zA1V8 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292087103754L);
            c115585c8.A2E = zA1V8;
            c115585c8.A2F = true;
        }
        c50968Oho.A0M = zA1V8;
        if (!c115585c8.A2J) {
            c115585c8.A2I = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292088807709L);
            c115585c8.A2J = true;
        }
        if (!c115585c8.A2L) {
            c115585c8.A2K = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292088873246L);
            c115585c8.A2L = true;
        }
        if (!c115585c8.A2H) {
            c115585c8.A2G = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292088938783L);
            c115585c8.A2H = true;
        }
        if (c115585c8.A1I) {
            zA1V9 = c115585c8.A1H;
        } else {
            zA1V9 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292086907144L);
            c115585c8.A1H = zA1V9;
            c115585c8.A1I = true;
        }
        c50968Oho.A0H = zA1V9;
        if (c115585c8.A2q) {
            dAkV = c115585c8.A00;
        } else {
            dAkV = ((MobileConfigUnsafeContext) c115585c8.A4q).AkV(C1DO.A09, 37158717017686443L);
            c115585c8.A00 = dAkV;
            c115585c8.A2q = true;
        }
        c50968Oho.A00 = dAkV;
        if (c115585c8.A1M) {
            zA1V10 = c115585c8.A1L;
        } else {
            zA1V10 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292086841607L);
            c115585c8.A1L = zA1V10;
            c115585c8.A1M = true;
        }
        c50968Oho.A0I = zA1V10;
        if (c115585c8.A1C) {
            zA1V11 = c115585c8.A1B;
        } else {
            zA1V11 = C18N.A1V(C1DO.A09, c115585c8.A4q, 2342157301300928780L);
            c115585c8.A1B = zA1V11;
            c115585c8.A1C = true;
        }
        c50968Oho.A0F = zA1V11;
        if (c115585c8.A43) {
            zA1V12 = c115585c8.A42;
        } else {
            zA1V12 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413143873107L);
            c115585c8.A42 = zA1V12;
            c115585c8.A43 = true;
        }
        c50968Oho.A0X = zA1V12;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A13;
        c50968Oho.A09 = mobileConfigUnsafeContext.Ac4(36314292092019011L);
        if (c115585c8.A1k) {
            zA1V13 = c115585c8.A1j;
        } else {
            zA1V13 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995032799563L);
            c115585c8.A1j = zA1V13;
            c115585c8.A1k = true;
        }
        c50968Oho.A0a = zA1V13 && (videoDataSource = videoPlayerParams.A0a) != null && ((str = videoDataSource.A0B) == null || !AbstractC18130li.A0V(str, "hdr", false));
        c50968Oho.A0Z = mobileConfigUnsafeContext.Ac4(36314292090249518L);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            c50968Oho.A07 = z;
            c50968Oho.A02 = j;
            if (c115585c8.A2Z) {
                zA1V14 = c115585c8.A2Y;
            } else {
                zA1V14 = C18N.A1V(C1DO.A09, c115585c8.A4q, 2342164422356518474L);
                c115585c8.A2Y = zA1V14;
                c115585c8.A2Z = true;
            }
            c50968Oho.A08 = zA1V14;
            if (c115585c8.A2X) {
                zA1V15 = c115585c8.A2W;
            } else {
                zA1V15 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413143086669L);
                c115585c8.A2W = zA1V15;
                c115585c8.A2X = true;
            }
            c50968Oho.A0U = zA1V15;
            if (c115585c8.A0a) {
                zA1V16 = c115585c8.A0Z;
            } else {
                zA1V16 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36322632912227541L);
                c115585c8.A0Z = zA1V16;
                c115585c8.A0a = true;
            }
            c50968Oho.A0B = zA1V16;
            if (c115585c8.A4O) {
                zA1V17 = c115585c8.A4N;
            } else {
                zA1V17 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36322632912882910L);
                c115585c8.A4N = zA1V17;
                c115585c8.A4O = true;
            }
            c50968Oho.A0d = zA1V17;
            if (c115585c8.A1m) {
                zA1V18 = c115585c8.A1l;
            } else {
                zA1V18 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292092543302L);
                c115585c8.A1l = zA1V18;
                c115585c8.A1m = true;
            }
            c50968Oho.A0J = zA1V18;
            if (c115585c8.A4F) {
                zA1V19 = c115585c8.A4E;
            } else {
                zA1V19 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292093067598L);
                c115585c8.A4E = zA1V19;
                c115585c8.A4F = true;
            }
            if (zA1V19 && i3 >= 34) {
                c50968Oho.A01 = 2;
            }
            C53602QRc c53602QRc = new C53602QRc(c50968Oho);
            c53602QRc.A02(c115585c8.A07() ? this.A0p.getLooper() : null, this.A2Q);
            c53602QRc.A03(c115585c8.A0H() ? this.A0p.getLooper() : null, this.A2W);
            c53602QRc.A01(this.A0p);
            objA00 = c53602QRc.A00();
        } else {
            C200449eS c200449eS = new C200449eS();
            c200449eS.A01 = c50968Oho;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC56030Ruc interfaceC56030Ruc = this.A2Q;
            C24750yX.A0G(interfaceC56030Ruc, 0);
            c200449eS.A00 = interfaceC56030Ruc;
            InterfaceC51007OiR interfaceC51007OiR = this.A2W;
            Looper looper = c115585c8.A0H() ? this.A0p.getLooper() : null;
            P5v p5v = new P5v(looper, interfaceC51007OiR);
            p5v.A00 = looper != null ? new Handler(looper, p5v) : null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c200449eS.A03 = p5v;
            c200449eS.A02 = ((AbstractC54527R9o) p5v).A00;
            InterfaceC56030Ruc interfaceC56030Ruc2 = c200449eS.A00;
            C54526R9n c54526R9n = null;
            if (interfaceC56030Ruc2 != null) {
                c54526R9n = new C54526R9n();
                c54526R9n.A00 = interfaceC56030Ruc2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            InterfaceC55870RrP[] interfaceC55870RrPArr = (InterfaceC55870RrP[]) Arrays.copyOf(new InterfaceC55870RrP[]{c54526R9n, c200449eS.A03}, 2);
            C24750yX.A0G(interfaceC55870RrPArr, 1);
            C54525R9m c54525R9m = new C54525R9m();
            c54525R9m.A00 = interfaceC55870RrPArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C50968Oho c50968Oho2 = c200449eS.A01;
            C50918Oh0 c50918Oh0 = c200449eS.A02;
            C54522R9j c54522R9j = new C54522R9j();
            c54522R9j.A00 = c50968Oho2;
            c54522R9j.A02 = c54525R9m;
            c54522R9j.A01 = c50918Oh0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            objA00 = c54522R9j;
        }
        return (InterfaceC56095Rvk) objA00;
    }

    private final C50934OhG A07(VideoPlayerParams videoPlayerParams, C50968Oho c50968Oho) {
        c50968Oho.A07 = videoPlayerParams.A0x;
        c50968Oho.A02 = videoPlayerParams.A0U;
        InterfaceC56030Ruc interfaceC56030Ruc = this.A2Q;
        C115585c8 c115585c8 = this.A05;
        Looper looper = c115585c8.A07() ? this.A0p.getLooper() : null;
        C24750yX.A0G(interfaceC56030Ruc, 0);
        C50982Oi2 c50982Oi2 = new C50982Oi2(c115585c8.A0H() ? this.A0p.getLooper() : null, this.A2W);
        C50918Oh0 c50918Oh0 = c50982Oi2.A01;
        Handler handler = this.A0p;
        C24750yX.A0G(handler, 0);
        C167227rv c167227rvA03 = A03(this);
        return new C50934OhG(handler, c167227rvA03 != null ? (InterfaceC162837jT) c167227rvA03.A05.get() : null, c50968Oho, c50918Oh0, new C50980Oi0((InterfaceC55969RtS[]) Arrays.copyOf(new InterfaceC56178RxI[]{new C50979Ohz(looper, interfaceC56030Ruc), c50982Oi2}, 2)));
    }

    private final InterfaceC44617Kzb A08() {
        if (C18N.A1X(C1CO.A08(), 36314292094116185L) && this.A20.get() == null) {
            return null;
        }
        QLl qLl = JJE.A00;
        boolean zA1W = C18O.A1W(B6N(), C6I3.A0Q);
        PlayerOrigin playerOrigin = (PlayerOrigin) this.A22.get();
        if (playerOrigin == null) {
            playerOrigin = PlayerOrigin.A0m;
        }
        return qLl.A00(playerOrigin, (String) this.A20.get(), zA1W);
    }

    public static final Float A09(C167327sI c167327sI) {
        ImmutableMap immutableMap;
        String str;
        VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
        if (videoPlayerParamsBNR == null || (immutableMap = videoPlayerParamsBNR.A0e) == null || (str = (String) immutableMap.get("unified_upload_mos_client_side")) == null) {
            return null;
        }
        return AbstractC18190lo.A0k(str);
    }

    private final String A0A() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        View viewB6O = interfaceC22337AjyA0a != null ? interfaceC22337AjyA0a.B6O() : null;
        return viewB6O != null ? viewB6O instanceof TextureView ? AbstractC93724aA.A00(276) : viewB6O instanceof GLSurfaceView ? "GLSurfaceView" : viewB6O instanceof SurfaceView ? "SurfaceView" : StrictModeDI.empty : StrictModeDI.empty;
    }

    public static final String A0B(C188798v6 c188798v6, C167327sI c167327sI) {
        StringBuilder sbA0n;
        Iterator it = ((List) AbstractC165617oR.A0p(c167327sI.A1w)).iterator();
        String strA0M = "";
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (c188798v6 == null || !C24750yX.areEqual(strA0h, c188798v6.A05)) {
                sbA0n = AnonymousClass001.A0n(strA0M);
                sbA0n.append(strA0h);
            } else {
                sbA0n = AnonymousClass001.A0n(strA0M);
                sbA0n.append("[[");
                sbA0n.append(strA0h);
                sbA0n.append("]]");
            }
            strA0M = AbstractC10760Rg.A0M(sbA0n.toString(), ' ');
        }
        if (c167327sI.A2B) {
            strA0M = AbstractC10760Rg.A0M(strA0M, '\u2197');
        }
        return AbstractC10760Rg.A0Z(strA0M, "- ");
    }

    public static final String A0C(C167327sI c167327sI) {
        VideoDataSource videoDataSource;
        Uri uri;
        String string;
        VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
        return (videoPlayerParamsBNR == null || (videoDataSource = videoPlayerParamsBNR.A0a) == null || (uri = videoDataSource.A07) == null || (string = uri.toString()) == null) ? "" : string;
    }

    public static final String A0D(C167327sI c167327sI, String str) throws NumberFormatException {
        InterfaceC22337Ajy interfaceC22337AjyA0v;
        AtomicReference atomicReference = c167327sI.A1z;
        View viewB6O = null;
        if (atomicReference.get() != null && (interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference)) != null) {
            viewB6O = interfaceC22337AjyA0v.B6O();
        }
        if (viewB6O == null) {
            return "";
        }
        float fA01 = MosScoreCalculation.A01(str, viewB6O.getWidth(), viewB6O.getHeight());
        if (fA01 == -1.0f) {
            return "";
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.1f", Float.valueOf(fA01));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    public static final String A0E(C167327sI c167327sI, String str, String str2) throws NumberFormatException {
        InterfaceC22337Ajy interfaceC22337AjyA0v;
        View viewB6O;
        if (AbstractC29281Ij.A0A(str) || AbstractC29281Ij.A0A(str2)) {
            return "";
        }
        AtomicReference atomicReference = c167327sI.A1z;
        if (atomicReference.get() == null || (interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference)) == null || (viewB6O = interfaceC22337AjyA0v.B6O()) == null) {
            return "";
        }
        float fA01 = MosScoreCalculation.A01(str, viewB6O.getWidth(), viewB6O.getHeight());
        if (fA01 == -1.0f) {
            return "";
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.1f", Float.valueOf(fA01));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    public static final HashMap A0F(EnumC105054wK enumC105054wK, C167327sI c167327sI, C167227rv c167227rv) {
        String strName;
        String str;
        String strA1A = c167327sI.A1A();
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
        String strBNd = interfaceC22337AjyA0a != null ? interfaceC22337AjyA0a.BNd() : null;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str2 = StrictModeDI.empty;
        if (enumC105054wK == null || (strName = enumC105054wK.name()) == null) {
            strName = StrictModeDI.empty;
        }
        mapA0w.put("event_trigger_type", strName);
        PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
        if (playerOrigin != null && (str = playerOrigin.A00) != null) {
            str2 = str;
        }
        mapA0w.put("player_origin", str2);
        mapA0w.put("player_type", c167327sI.B6N().name());
        mapA0w.put(AbstractC56223RyW.A00(13), c167327sI.B6L().name());
        mapA0w.put("surface_state", strA1A);
        mapA0w.put("surface_id", String.valueOf(strBNd));
        mapA0w.put("player_view_container", AbstractC18990nK.A00(c167327sI.A04));
        mapA0w.put("hero_player_id", String.valueOf(c167327sI.A13()));
        mapA0w.put(TraceFieldType.VideoId, String.valueOf(c167327sI.BNI()));
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        mapA0w.put(AbstractC93724aA.A00(495), String.valueOf(c50977OhxA0Z != null ? c50977OhxA0Z.A0U : -1));
        if (c167227rv != null) {
            mapA0w.put("state_id", AbstractC165617oR.A0v(c167227rv));
        }
        return mapA0w;
    }

    private final void A0G() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        C89L c89l = this.A08;
        if (c89l != null) {
            c89l.CWs(AnonymousClass001.A0t());
        }
        if (interfaceC22337AjyA0a != null) {
            interfaceC22337AjyA0a.AFs();
        }
        C131276Fw c131276Fw = this.A1E;
        String strBNI = BNI();
        if (strBNI != null) {
            c131276Fw.A0F.remove(strBNI);
        }
    }

    private final void A0H() {
        FbGrootDebugDataModel.Player playerA00 = AbstractC203909mB.A00(this);
        C24750yX.A0C(StringFormatUtil.formatStrLocaleSafe("this=%s, grootPlayer=%s, heroPlayer=%s, vid=%s, origin=%s, playerType=%s, playbackState=%s, playerContainer=%s, playerViewState=%s, surfaceId=%s, surfaceState=%s, mReleased=%s", playerA00.playerId, playerA00.grootPlayerId, playerA00.heroPlayerId, playerA00.videoId, playerA00.playerOrigin, playerA00.playerFormat, playerA00.playbackState, playerA00.playerContainer, playerA00.playerViewState, playerA00.surfaceId, playerA00.surfaceState, playerA00.playerReleased));
    }

    /* JADX WARN: Removed duplicated region for block: B:366:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0086 A[Catch: all -> 0x03e9, PHI: r9
      0x0086: PHI (r9v12 boolean) = (r9v0 boolean), (r9v13 boolean) binds: [B:367:0x0084, B:365:0x0081] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x03e9, blocks: (B:343:0x000a, B:347:0x002f, B:350:0x004f, B:351:0x005a, B:353:0x0064, B:355:0x006a, B:360:0x0072, B:364:0x007c, B:368:0x0086, B:379:0x00a0, B:383:0x00b4, B:385:0x010c, B:390:0x0171, B:391:0x017c, B:392:0x01ae, B:395:0x01b8, B:401:0x01cd, B:404:0x01d6, B:408:0x01fc, B:409:0x0200, B:400:0x01c9, B:410:0x0203, B:412:0x0212, B:413:0x0215, B:415:0x021d, B:418:0x0224, B:419:0x0237, B:421:0x0244, B:423:0x024a, B:425:0x024e, B:428:0x0256, B:429:0x025c, B:430:0x0278, B:432:0x0283, B:433:0x0285, B:435:0x028b, B:437:0x028f, B:444:0x02af, B:446:0x02b5, B:448:0x02cf, B:451:0x02d5, B:453:0x02db, B:438:0x02a3, B:447:0x02bc, B:458:0x02eb, B:462:0x02fb, B:463:0x02ff, B:465:0x0309, B:466:0x0325, B:468:0x0337, B:472:0x0341, B:473:0x034c, B:475:0x0352, B:477:0x035a, B:479:0x0360, B:482:0x0391, B:484:0x0397, B:486:0x03b5, B:487:0x03b7, B:492:0x03cd, B:496:0x03d1, B:497:0x03d2, B:498:0x03d7, B:500:0x03df, B:372:0x0090, B:346:0x0029, B:488:0x03b8, B:490:0x03c0, B:491:0x03c8), top: B:507:0x000a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x008d A[PHI: r9
      0x008d: PHI (r9v11 boolean) = (r9v0 boolean), (r9v12 boolean) binds: [B:367:0x0084, B:369:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0090 A[Catch: all -> 0x03e9, PHI: r3 r9
      0x0090: PHI (r3v3 boolean) = (r3v21 boolean), (r3v22 boolean) binds: [B:371:0x008e, B:369:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r9v1 boolean) = (r9v11 boolean), (r9v12 boolean) binds: [B:371:0x008e, B:369:0x008b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x03e9, blocks: (B:343:0x000a, B:347:0x002f, B:350:0x004f, B:351:0x005a, B:353:0x0064, B:355:0x006a, B:360:0x0072, B:364:0x007c, B:368:0x0086, B:379:0x00a0, B:383:0x00b4, B:385:0x010c, B:390:0x0171, B:391:0x017c, B:392:0x01ae, B:395:0x01b8, B:401:0x01cd, B:404:0x01d6, B:408:0x01fc, B:409:0x0200, B:400:0x01c9, B:410:0x0203, B:412:0x0212, B:413:0x0215, B:415:0x021d, B:418:0x0224, B:419:0x0237, B:421:0x0244, B:423:0x024a, B:425:0x024e, B:428:0x0256, B:429:0x025c, B:430:0x0278, B:432:0x0283, B:433:0x0285, B:435:0x028b, B:437:0x028f, B:444:0x02af, B:446:0x02b5, B:448:0x02cf, B:451:0x02d5, B:453:0x02db, B:438:0x02a3, B:447:0x02bc, B:458:0x02eb, B:462:0x02fb, B:463:0x02ff, B:465:0x0309, B:466:0x0325, B:468:0x0337, B:472:0x0341, B:473:0x034c, B:475:0x0352, B:477:0x035a, B:479:0x0360, B:482:0x0391, B:484:0x0397, B:486:0x03b5, B:487:0x03b7, B:492:0x03cd, B:496:0x03d1, B:497:0x03d2, B:498:0x03d7, B:500:0x03df, B:372:0x0090, B:346:0x0029, B:488:0x03b8, B:490:0x03c0, B:491:0x03c8), top: B:507:0x000a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0097 A[PHI: r3 r9
      0x0097: PHI (r3v20 boolean) = (r3v3 boolean), (r3v21 boolean) binds: [B:373:0x0095, B:371:0x008e] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r9v10 boolean) = (r9v1 boolean), (r9v11 boolean) binds: [B:373:0x0095, B:371:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x03d2 A[Catch: all -> 0x03e9, TryCatch #0 {all -> 0x03e9, blocks: (B:343:0x000a, B:347:0x002f, B:350:0x004f, B:351:0x005a, B:353:0x0064, B:355:0x006a, B:360:0x0072, B:364:0x007c, B:368:0x0086, B:379:0x00a0, B:383:0x00b4, B:385:0x010c, B:390:0x0171, B:391:0x017c, B:392:0x01ae, B:395:0x01b8, B:401:0x01cd, B:404:0x01d6, B:408:0x01fc, B:409:0x0200, B:400:0x01c9, B:410:0x0203, B:412:0x0212, B:413:0x0215, B:415:0x021d, B:418:0x0224, B:419:0x0237, B:421:0x0244, B:423:0x024a, B:425:0x024e, B:428:0x0256, B:429:0x025c, B:430:0x0278, B:432:0x0283, B:433:0x0285, B:435:0x028b, B:437:0x028f, B:444:0x02af, B:446:0x02b5, B:448:0x02cf, B:451:0x02d5, B:453:0x02db, B:438:0x02a3, B:447:0x02bc, B:458:0x02eb, B:462:0x02fb, B:463:0x02ff, B:465:0x0309, B:466:0x0325, B:468:0x0337, B:472:0x0341, B:473:0x034c, B:475:0x0352, B:477:0x035a, B:479:0x0360, B:482:0x0391, B:484:0x0397, B:486:0x03b5, B:487:0x03b7, B:492:0x03cd, B:496:0x03d1, B:497:0x03d2, B:498:0x03d7, B:500:0x03df, B:372:0x0090, B:346:0x0029, B:488:0x03b8, B:490:0x03c0, B:491:0x03c8), top: B:507:0x000a, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0I(final ViewGroup viewGroup, final EnumC1736588z enumC1736588z, final C167327sI c167327sI, C167227rv c167227rv, final Integer num, final Integer num2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        InterfaceC22337Ajy interfaceC22337Ajy;
        View viewB6O;
        boolean zA1V;
        C50968Oho c50968Oho;
        C167227rv c167227rvA07 = c167227rv;
        C02M.A05("FbGrootPlayer.attachPlayerViewInternal", -1650833371);
        try {
            C188378uO c188378uO = AbstractC189068vX.A01;
            PlayerOrigin playerOriginB6J = c167327sI.B6J();
            C6I3 c6i3B6N = c167327sI.B6N();
            C6J9 c6j9BB3 = c167327sI.BB3();
            C115585c8 c115585c8 = c167327sI.A05;
            boolean zA00 = c188378uO.A00(c115585c8, c6i3B6N, playerOriginB6J, c6j9BB3);
            final C0BN c0bn = new C0BN();
            c0bn.element = zA00 ? false : c167327sI.A2d.get();
            AtomicReference atomicReference = c167327sI.A1z;
            final InterfaceC22337Ajy interfaceC22337Ajy2 = (InterfaceC22337Ajy) atomicReference.get();
            AtomicReference atomicReference2 = c167327sI.A22;
            PlayerOrigin playerOrigin = (PlayerOrigin) atomicReference2.get();
            if (c167327sI.B6N() == C6I3.A09 && playerOrigin != null) {
                C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin.A00);
            }
            boolean z4 = !c115585c8.A09() && (enumC1736588z == EnumC1736588z.A02 || enumC1736588z == EnumC1736588z.A04);
            boolean z5 = viewGroup == c167327sI.A04;
            if (interfaceC22337Ajy2 != null) {
                z = true;
                if (!interfaceC22337Ajy2.Ba3()) {
                    z = false;
                    if (interfaceC22337Ajy2 != null) {
                        z2 = true;
                        if (interfaceC22337Ajy2.Ba4(viewGroup)) {
                            z2 = false;
                            if (interfaceC22337Ajy2 != null) {
                                z3 = interfaceC22337Ajy2.Bbe();
                            }
                        }
                    }
                }
            }
            boolean z6 = z5 && z && z2 && (z3 || !((MobileConfigUnsafeContext) c167327sI.A13).Ac4(36314292092674376L));
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c167327sI.A0o, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C188978vO c188978vO = c167327sI.A16;
            String hexString = Integer.toHexString(c167327sI.hashCode());
            C24750yX.A0C(hexString);
            String strA00 = AbstractC18990nK.A00(interfaceC22337Ajy2);
            C24750yX.A0C(strA00);
            String strA17 = c167327sI.A17();
            String strValueOf = String.valueOf(c167327sI.BNI());
            String hexString2 = Integer.toHexString(viewGroup.hashCode());
            C24750yX.A0C(hexString2);
            String strValueOf2 = String.valueOf(c0bn.element);
            String strName = enumC1736588z.name();
            String strValueOf3 = String.valueOf(z4);
            String strA18 = c167327sI.A18();
            C24750yX.A0G(strName, 7);
            if (AbstractC131976Ja.A00()) {
                C188978vO.A00(c188978vO, "fbgroot_attachPlayerView", hexString, strA00, strA17).annotate(TraceFieldType.VideoId, strValueOf).annotate("player_view_container", hexString2).annotate("prefer_texture_view", strValueOf2).annotate(AbstractC93724aA.A00(440), strName).annotate("is_no_op", String.valueOf(z6)).annotate("is_for_transitioned_player", strValueOf3).annotate("player_view_state", strA18).annotate("is_view_group_eq_player_container", z5).annotate("is_groot_player_valid", z).annotate("is_groot_player_view_valid", z2).report();
            }
            if (z6) {
                if (num != null && num2 != null) {
                    A0a(c167327sI, interfaceC22337Ajy2, num.intValue(), num2.intValue());
                }
                c188978vO.A02(EnumC51000OiK.A0U, Integer.toHexString(c167327sI.hashCode()), AbstractC18990nK.A00(interfaceC22337Ajy2), c167327sI.A17(), String.valueOf(c167327sI.BNI()), AbstractC10760Rg.A0Z("SkipAttach PlayerViewState: ", c167327sI.A18()));
                C18960nH.A0F("FbGrootPlayer", "Force skipping attach");
                i = -857131196;
            } else {
                final C6J9 c6j9BB32 = c167327sI.BB3();
                ViewGroup viewGroup2 = c167327sI.A04;
                if (viewGroup2 != null && viewGroup != viewGroup2) {
                    String hexString3 = Integer.toHexString(c167327sI.hashCode());
                    String str = StrictModeDI.empty;
                    String strA03 = c6j9BB32 != null ? c6j9BB32.A03() : StrictModeDI.empty;
                    String str2 = c167327sI.B6N().value;
                    if (str2 != null) {
                        str = str2;
                    }
                    C09D c09dA00 = C09D.A00("FbGrootPlayerAlreadyAttached", StringFormatUtil.formatStrLocaleSafe("Attach called without a detach. FbGrootPlayer [%s], VideoId [%s], PlayerFormat [%s], PreviousContainer [%s], NewContainer [%s]", hexString3, strA03, str, AbstractC18990nK.A00(c167327sI.A04), Integer.toHexString(viewGroup.hashCode())));
                    C6G0 c6g0 = c167327sI.A1Q;
                    C24750yX.A0F(c09dA00);
                    c6g0.A02(c09dA00, c6j9BB32 != null ? c6j9BB32.A03() : null);
                }
                c167327sI.A23.set(enumC1736588z);
                InterfaceC22337Ajy interfaceC22337Ajy3 = (InterfaceC22337Ajy) atomicReference.get();
                if (interfaceC22337Ajy3 != null) {
                    interfaceC22337Ajy3.D39(strName);
                }
                if (A0q(c167327sI, interfaceC22337Ajy2, "Unable to grootPlayer.attachPlayerView")) {
                    A0n(c167327sI);
                    if (c6j9BB32 != null) {
                        if (c167227rv == null) {
                            C131276Fw c131276Fw = c167327sI.A1E;
                            String strA032 = c6j9BB32.A03();
                            Object obj = atomicReference2.get();
                            C24750yX.A0C(obj);
                            c167227rvA07 = c131276Fw.A07((PlayerOrigin) obj, strA032);
                        }
                        AtomicBoolean atomicBoolean = c167327sI.A1l;
                        atomicBoolean.compareAndSet(!c167227rvA07.A0e, c167227rvA07.A0e);
                        if (z4 && c115585c8.A0P() && (c50968Oho = c167327sI.A0J) != null) {
                            c50968Oho.A05 = Integer.valueOf(atomicBoolean.get() ? 1 : 2);
                        }
                        c167327sI.A1k.compareAndSet(!c167227rvA07.A0d, c167227rvA07.A0d);
                        c167327sI.A1n.compareAndSet(!c167227rvA07.A0f, c167227rvA07.A0f);
                        c167327sI.A20.set(null);
                    }
                    c167327sI.A2d.set(c0bn.element);
                    C50968Oho c50968Oho2 = c167327sI.A0J;
                    if (c50968Oho2 != null) {
                        c50968Oho2.A0Y = z4;
                    }
                    VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
                    if (z4) {
                        if (c115585c8.A3T) {
                            zA1V = c115585c8.A3S;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995024541960L);
                            c115585c8.A3S = zA1V;
                            c115585c8.A3T = true;
                        }
                        if (zA1V && c50968Oho2 != null && videoPlayerParamsBNR != null) {
                            if (zA00 && interfaceC22337Ajy2 != null && interfaceC22337Ajy2.BcQ()) {
                                interfaceC22337Ajy2.Cza(c167327sI.A06(videoPlayerParamsBNR, c50968Oho2));
                            } else if (c0bn.element && interfaceC22337Ajy2 != null && !interfaceC22337Ajy2.BcQ()) {
                                interfaceC22337Ajy2.Cza(c167327sI.A07(videoPlayerParamsBNR, c50968Oho2));
                            }
                        }
                    }
                    c167327sI.A0s.A06(new Runnable() { // from class: X.8vF
                        public static final String __redex_internal_original_name = "FbGrootPlayer$attachPlayerViewInternal$1";

                        /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
                        /* JADX WARN: Removed duplicated region for block: B:25:0x0048 A[PHI: r12
                          0x0048: PHI (r12v2 boolean) = (r12v0 boolean), (r12v0 boolean), (r12v3 boolean) binds: [B:21:0x003f, B:24:0x0046, B:19:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x00c8  */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x0135  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            boolean z7;
                            boolean z8;
                            boolean zA1V2;
                            FrameLayout.LayoutParams layoutParamsA02;
                            int iA00;
                            C209599xv c209599xvA00;
                            boolean z9;
                            int iA03;
                            int iA02;
                            C03R c03r;
                            double d;
                            InterfaceC22337Ajy interfaceC22337Ajy4;
                            if (enumC1736588z != EnumC1736588z.A04 || (interfaceC22337Ajy4 = interfaceC22337Ajy2) == null || interfaceC22337Ajy4.Ba3()) {
                                InterfaceC22337Ajy interfaceC22337Ajy5 = interfaceC22337Ajy2;
                                if (interfaceC22337Ajy5 != null) {
                                    interfaceC22337Ajy5.AAX(viewGroup);
                                }
                                C167327sI c167327sI2 = c167327sI;
                                ViewGroup viewGroup3 = viewGroup;
                                C6J9 c6j9 = c6j9BB32;
                                boolean z10 = c0bn.element;
                                Integer num3 = num2;
                                Integer num4 = num;
                                View viewB6O2 = interfaceC22337Ajy5 != null ? interfaceC22337Ajy5.B6O() : null;
                                VideoPlayerParams videoPlayerParamsBNR2 = c167327sI2.BNR();
                                if (z10) {
                                    z7 = false;
                                    if (!z10) {
                                        z8 = false;
                                        if (videoPlayerParamsBNR2 == null) {
                                            return;
                                        }
                                    } else {
                                        if (videoPlayerParamsBNR2 == null) {
                                            return;
                                        }
                                        z8 = true;
                                        if (!videoPlayerParamsBNR2.A1u) {
                                        }
                                    }
                                } else {
                                    if (videoPlayerParamsBNR2 == null) {
                                        return;
                                    }
                                    z7 = true;
                                    if (!videoPlayerParamsBNR2.A1t) {
                                    }
                                }
                                if (c6j9 != null) {
                                    C115585c8 c115585c82 = c167327sI2.A05;
                                    if (c115585c82.A0U) {
                                        zA1V2 = c115585c82.A0T;
                                    } else {
                                        zA1V2 = C18N.A1V(C1DO.A09, c115585c82.A4q, 36312995031619901L);
                                        c115585c82.A0T = zA1V2;
                                        c115585c82.A0U = true;
                                    }
                                    if ((zA1V2 || z7 || z8) && viewB6O2 != null) {
                                        if (c115585c82.A0O()) {
                                            iA03 = C18P.A03(num3);
                                            iA02 = C18P.A03(num4);
                                            layoutParamsA02 = C167327sI.A02(viewGroup3, c167327sI2);
                                            double d2 = c6j9.A00;
                                            boolean z11 = c167327sI2.A1l.get();
                                            boolean z12 = c167327sI2.A1n.get();
                                            AtomicBoolean atomicBoolean2 = c167327sI2.A1k;
                                            iA00 = (!z12 || atomicBoolean2.get()) ? AbstractC165627oS.A00(z11 ? 1 : 0) : 3;
                                            boolean z13 = atomicBoolean2.get();
                                            VideoPlayerParams videoPlayerParams = c6j9.A03;
                                            Double dValueOf = Double.valueOf(videoPlayerParams.A01);
                                            Double dValueOf2 = Double.valueOf(videoPlayerParams.A02);
                                            ImmutableMap immutableMap = c6j9.A04;
                                            Object obj2 = immutableMap != null ? immutableMap.get("video_ui_vertical_offset") : null;
                                            c209599xvA00 = AbstractC203919mC.A00(dValueOf, dValueOf2, obj2 instanceof Integer ? (Integer) obj2 : null, z13);
                                            if (videoPlayerParams.A2G) {
                                                z9 = viewB6O2 instanceof SurfaceView;
                                                c03r = new C03R(-1L, -1L);
                                                d = d2;
                                            }
                                        } else {
                                            layoutParamsA02 = C167327sI.A02(viewGroup3, c167327sI2);
                                            double d3 = c6j9.A00;
                                            boolean z14 = c167327sI2.A1l.get();
                                            boolean z15 = c167327sI2.A1n.get();
                                            AtomicBoolean atomicBoolean3 = c167327sI2.A1k;
                                            iA00 = (!z15 || atomicBoolean3.get()) ? AbstractC165627oS.A00(z14 ? 1 : 0) : 3;
                                            boolean z16 = atomicBoolean3.get();
                                            VideoPlayerParams videoPlayerParams2 = c6j9.A03;
                                            Double dValueOf3 = Double.valueOf(videoPlayerParams2.A01);
                                            Double dValueOf4 = Double.valueOf(videoPlayerParams2.A02);
                                            ImmutableMap immutableMap2 = c6j9.A04;
                                            Object obj3 = immutableMap2 != null ? immutableMap2.get("video_ui_vertical_offset") : null;
                                            c209599xvA00 = AbstractC203919mC.A00(dValueOf3, dValueOf4, obj3 instanceof Integer ? (Integer) obj3 : null, z16);
                                            if (videoPlayerParams2.A2G) {
                                                z9 = viewB6O2 instanceof SurfaceView;
                                                iA03 = AbstractC165637oT.A03(viewGroup3);
                                                iA02 = AbstractC165637oT.A02(viewGroup3);
                                                c03r = new C03R(-1L, -1L);
                                                d = d3;
                                            }
                                        }
                                        AbstractC203969mH.A00(viewB6O2, layoutParamsA02, c209599xvA00, c03r, d, iA03, iA02, iA00, z9);
                                        C167327sI.A0S(c167327sI2);
                                    }
                                }
                            }
                        }
                    });
                    if (z4 && num != null && num2 != null && c6j9BB32 != null) {
                        A0a(c167327sI, interfaceC22337Ajy2, num.intValue(), num2.intValue());
                    }
                    View viewB6O2 = interfaceC22337Ajy2 != null ? interfaceC22337Ajy2.B6O() : null;
                    C131296Fy c131296Fy = c167327sI.A1E.A01;
                    String strBNI = c167327sI.BNI();
                    if (strBNI != null) {
                        String strA002 = AbstractC18990nK.A00(viewB6O2);
                        C24750yX.A0C(strA002);
                        c131296Fy.A01.put(strA002, strBNI);
                        String hexString4 = Integer.toHexString(c167327sI.hashCode());
                        C24750yX.A0C(hexString4);
                        c131296Fy.A00.put(hexString4, strBNI);
                    }
                    c167327sI.A04 = viewGroup;
                    C50977Ohx c50977Ohx = (C50977Ohx) c167327sI.A1x.get();
                    InterfaceC22337Ajy interfaceC22337Ajy4 = (InterfaceC22337Ajy) atomicReference.get();
                    View viewB6O3 = interfaceC22337Ajy4 != null ? interfaceC22337Ajy4.B6O() : null;
                    if (c50977Ohx != null && viewB6O3 != null) {
                        c50977Ohx.A0A(viewB6O3.getWidth(), viewB6O3.getHeight());
                    }
                }
                if (c167327sI.A0h() && (interfaceC22337Ajy = (InterfaceC22337Ajy) atomicReference.get()) != null && (viewB6O = interfaceC22337Ajy.B6O()) != null) {
                    C9Xm c9Xm = new C9Xm(viewB6O);
                    C1735688q c1735688q = c167327sI.A2U;
                    AnonymousClass891 anonymousClass891 = c167327sI.A2Z;
                    String string = anonymousClass891.toString();
                    C36509HWk c36509HWk = C36509HWk.A07;
                    C28541DcV c28541DcV = new C28541DcV();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(c28541DcV);
                    C36509HWk c36509HWk2 = new C36509HWk(c36509HWk, c1735688q, null, string, arrayList);
                    C1071251k c1071251k = c167327sI.A2a;
                    c1071251k.A05(viewB6O, c9Xm);
                    C191108z8 c191108z8A00 = AnonymousClass998.A00(viewB6O);
                    HXA hxa = c1071251k.A01;
                    if (hxa != null && c191108z8A00 != null) {
                        if (c1071251k.A02.A00) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(c191108z8A00.hashCode());
                            sbA0k.append("_");
                            c36509HWk2.A00 = AnonymousClass001.A0Z(anonymousClass891, c36509HWk2.A05, sbA0k);
                            if (hxa.A00.A00) {
                                HX9 hx9 = hxa.A01;
                                synchronized (hx9) {
                                    Map map = hx9.A01;
                                    Object weakHashMap = map.get(c191108z8A00);
                                    if (weakHashMap == null) {
                                        weakHashMap = new WeakHashMap();
                                        map.put(c191108z8A00, weakHashMap);
                                    }
                                    ((Map) weakHashMap).put(anonymousClass891, c36509HWk2);
                                }
                            } else {
                                hxa.A01.A00(c36509HWk2, c191108z8A00);
                            }
                        }
                    }
                    if (c9Xm.A00.isAttachedToWindow()) {
                        c9Xm.A01();
                    }
                }
                i = 884355690;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1712119245);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0J(ViewGroup viewGroup, C167327sI c167327sI, C6J9 c6j9, float f) {
        boolean z = true;
        c167327sI.ignoreSurfaceDestroy.set(true);
        if (c167327sI.A1z.get() != null && viewGroup != null) {
            A0K(viewGroup, c167327sI, false);
        }
        c167327sI.A0g(false, false);
        c167327sI.A0f(c6j9, false);
        if (viewGroup != null) {
            A0I(viewGroup, EnumC1736588z.A03, c167327sI, null, null, null);
        }
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        boolean zA1W = C18O.A1W(videoPlayerParams != null ? videoPlayerParams.A0b : null, C6J3.VIDEO_ONLY);
        if (c167327sI.A00 > 0.0f) {
            if (zA1W) {
                c167327sI.A1I(EnumC105054wK.A24, 0.0f);
            } else {
                z = false;
            }
        } else if (zA1W) {
        }
        if (f <= 0.0f || z) {
            return;
        }
        c167327sI.A1I(EnumC105054wK.A24, f);
    }

    public static final void A0K(ViewGroup viewGroup, C167327sI c167327sI, boolean z) {
        int i;
        C02M.A05("FbGrootPlayer.detachPlayerViewInternal", 527420677);
        try {
            if (c167327sI.A05.A09()) {
                z = false;
            }
            C188978vO c188978vO = c167327sI.A16;
            String strA16 = AbstractC165627oS.A16(c167327sI);
            AtomicReference atomicReference = c167327sI.A1z;
            String strA17 = AbstractC165627oS.A17(atomicReference);
            String strA172 = c167327sI.A17();
            String strA00 = AbstractC18990nK.A00(c167327sI.A04);
            String strValueOf = String.valueOf(z);
            if (AbstractC131976Ja.A00()) {
                C188978vO.A00(c188978vO, "fbgroot_detachPlayerView", strA16, strA17, strA172).annotate("player_view_container", strA00).annotate("is_for_transitioned_player", strValueOf).report();
            }
            if (z && c167327sI.A04 == null) {
                c188978vO.A02(EnumC51000OiK.A0V, AbstractC165617oR.A0v(c167327sI), AbstractC18990nK.A00(atomicReference.get()), c167327sI.A17(), AbstractC18990nK.A00(c167327sI.A04), "PlayerContainer already detached");
                i = 1949069850;
            } else {
                InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
                if (A0q(c167327sI, interfaceC22337AjyA0v, "Unable to grootPlayer.detachPlayerView")) {
                    C50968Oho c50968Oho = c167327sI.A0J;
                    if (c50968Oho != null) {
                        c50968Oho.A0W = z;
                    }
                    c167327sI.A0s.A06(new AT3(viewGroup, interfaceC22337AjyA0v));
                }
                if (c167327sI.A0h()) {
                    C1071251k c1071251k = c167327sI.A2a;
                    InterfaceC22337Ajy interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference);
                    c1071251k.A03(interfaceC22337AjyA0v2 != null ? interfaceC22337AjyA0v2.B6O() : null, c167327sI.A2Z);
                }
                c167327sI.A04 = null;
                i = -1142604652;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-476148344);
            throw th;
        }
    }

    public static final void A0L(C6I4 c6i4, C6I3 c6i3, EnumC105054wK enumC105054wK, PlayerOrigin playerOrigin, C167327sI c167327sI, C82N c82n, C89L c89l, C6J9 c6j9, boolean z, boolean z2, boolean z3, boolean z4) {
        Boolean bool;
        boolean zBooleanValue = z3;
        boolean z5 = z4;
        boolean z6 = z2;
        C82N c82nA00 = (c82n == null || (c167327sI.A05.A0A() && (c82n.A04 == null || c82n.A05))) ? AbstractC1734788e.A00(new BTQ()) : c82n;
        c167327sI.A28.set(c82nA00);
        C116955eX.A09.set(c82nA00);
        String str = c82nA00.A04;
        AtomicReference atomicReference = c167327sI.A1x;
        C50977Ohx c50977Ohx = (C50977Ohx) atomicReference.get();
        if (c50977Ohx != null) {
            c50977Ohx.A1A = str;
        }
        c167327sI.A24.set(str);
        if (c6i3 != null) {
            c167327sI.A1F(c6i3);
        }
        if (enumC105054wK != null) {
            c167327sI.A0X.set(enumC105054wK);
            C50977Ohx c50977Ohx2 = (C50977Ohx) atomicReference.get();
            if (c50977Ohx2 != null) {
                c50977Ohx2.A15 = enumC105054wK;
            }
        }
        c167327sI.A0a = z;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c167327sI.A0o, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C189108vb c189108vb = (C189108vb) c167327sI.A11.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312995027949851L)) {
            c189108vb.A02.set(null);
            AtomicBoolean atomicBoolean = c189108vb.A00;
            if (atomicBoolean.get()) {
                c189108vb.A01.set(0);
                atomicBoolean.set(false);
            }
        }
        if (c89l != c167327sI.A08) {
            c167327sI.A1L(c89l);
        }
        C24750yX.A0G(playerOrigin, 0);
        c167327sI.A22.set(playerOrigin);
        c167327sI.A1D.A00 = playerOrigin;
        C50977Ohx c50977Ohx3 = (C50977Ohx) atomicReference.get();
        if (c50977Ohx3 != null) {
            c50977Ohx3.A17 = playerOrigin;
        }
        c167327sI.A0Q(playerOrigin);
        C24750yX.A0G(c6i4, 0);
        c167327sI.A0V.set(c6i4);
        C50977Ohx c50977Ohx4 = (C50977Ohx) atomicReference.get();
        if (c50977Ohx4 != null) {
            c50977Ohx4.A12 = c6i4;
        }
        if (c82n != null) {
            z6 = c82n.A00.A08;
        }
        c167327sI.A0Z = z6;
        if (c82n != null) {
            z5 = c82n.A03.A02;
        }
        c167327sI.A0d = z5;
        if (c6j9 != null) {
            if (c6j9.A04()) {
                if (c82n != null && (bool = c82n.A02.A01) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
                if (interfaceC22337AjyA0a != null) {
                    ((MobileConfigUnsafeContext) c167327sI.A13).Ac4(36314292093460819L);
                    interfaceC22337AjyA0a.D0v(zBooleanValue);
                }
            }
            c167327sI.A1Y.set(c6j9.A03.A1P);
        }
        C132036Jg c132036Jg = c167327sI.A2O;
        C55592e6 c55592e6 = (C55592e6) C1C7.A02(null, fbUserSessionA06, 65831);
        C1PD c1pd = (C1PD) C272118f.A01(67713);
        c132036Jg.A00.set(c55592e6.A0A());
        c132036Jg.A01.set(c1pd.A04(20));
    }

    private final void A0M(EnumC105054wK enumC105054wK) {
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (!((videoPlayerParamsBNR != null ? videoPlayerParamsBNR.A0b : null) == C6J3.VIDEO_ONLY && C18N.A1X(this.A13, 36312995031816512L)) && EnumC105054wK.A2g == enumC105054wK) {
            this.A0p.post(new AT5(this, this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0N(EnumC105054wK enumC105054wK, C167327sI c167327sI) {
        boolean z;
        boolean z2;
        C6J9 c6j9BB3;
        InterfaceC22337Ajy interfaceC22337AjyA0v;
        boolean z3;
        C89L c89l;
        VideoPlayerParams videoPlayerParams;
        EnumC51010OiU enumC51010OiUAa1;
        VideoPlayerParams videoPlayerParamsBNR;
        VideoPlayerParams videoPlayerParams2;
        AtomicReference atomicReference = c167327sI.A1z;
        InterfaceC22337Ajy interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference);
        AtomicBoolean atomicBoolean = c167327sI.A1U;
        if (atomicBoolean.get() || interfaceC22337AjyA0v2 == null || interfaceC22337AjyA0v2.isPlaying()) {
            z = false;
        } else {
            z = true;
            if (interfaceC22337AjyA0v2.Bbl()) {
            }
        }
        if (A0q(c167327sI, interfaceC22337AjyA0v2, "Unable to grootPlayer.pause")) {
            String str = null;
            if (z && C18N.A1X(c167327sI.A13, 36314292086579461L)) {
                c167327sI.A22.get().toString();
                return;
            }
            C89L c89l2 = c167327sI.A08;
            if (c89l2 != null) {
                C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
                c89l2.CL3(enumC105054wK, EnumC189138ve.A02, (c6j9A0d == null || (videoPlayerParams2 = c6j9A0d.A03) == null) ? null : videoPlayerParams2.A0u);
            }
            if (interfaceC22337AjyA0v2 != null && interfaceC22337AjyA0v2.Bbl() && !interfaceC22337AjyA0v2.isPlaying()) {
                c167327sI.A22.get().toString();
            }
            if (c167327sI.A1T() && (videoPlayerParamsBNR = c167327sI.BNR()) != null && videoPlayerParamsBNR.A1b) {
                z2 = true;
                if (enumC105054wK != EnumC105054wK.A2g) {
                }
                String strBNI = c167327sI.BNI();
                c6j9BB3 = c167327sI.BB3();
                if (c6j9BB3 != null) {
                    C131276Fw c131276Fw = c167327sI.A1E;
                    int iAhp = c167327sI.Ahp();
                    int iA0z = c167327sI.A0z();
                    int iA0y = c167327sI.A0y();
                    if (z2) {
                    }
                }
                if (interfaceC22337AjyA0v2 != null) {
                }
                c167327sI.A0k.set(enumC105054wK);
                if (z2) {
                }
                C131276Fw c131276Fw2 = c167327sI.A1E;
                PlayerOrigin playerOriginB6J = c167327sI.B6J();
                C6I3 c6i3B6N = c167327sI.B6N();
                C6J9 c6j9BB32 = c167327sI.BB3();
                interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
                z3 = false;
                if (interfaceC22337AjyA0v != null) {
                    z3 = true;
                }
                c131276Fw2.A0F(c6i3B6N, playerOriginB6J, c6j9BB32, strBNI, false, z3);
                c167327sI.A1H(enumC105054wK);
                c89l = c167327sI.A08;
                if (c89l != null) {
                }
                A0X(c167327sI);
                c131276Fw2.A0A(c167327sI.B6J(), strBNI);
            } else {
                z2 = false;
                String strBNI2 = c167327sI.BNI();
                c6j9BB3 = c167327sI.BB3();
                if (c6j9BB3 != null && c6j9BB3.A04() && c167327sI.B6J() != null && strBNI2 != null) {
                    C131276Fw c131276Fw3 = c167327sI.A1E;
                    int iAhp2 = c167327sI.Ahp();
                    int iA0z2 = c167327sI.A0z();
                    int iA0y2 = c167327sI.A0y();
                    if (z2) {
                        boolean z4 = AnonymousClass001.A1U(AbstractC165617oR.A0p(c167327sI.A1t));
                        c131276Fw3.A0L(strBNI2, iAhp2, iA0z2, iA0y2, z4);
                    }
                }
                if (interfaceC22337AjyA0v2 != null) {
                    interfaceC22337AjyA0v2.Cge(enumC105054wK.value);
                }
                c167327sI.A0k.set(enumC105054wK);
                if (z2) {
                    c167327sI.A1P(true);
                }
                C131276Fw c131276Fw22 = c167327sI.A1E;
                PlayerOrigin playerOriginB6J2 = c167327sI.B6J();
                C6I3 c6i3B6N2 = c167327sI.B6N();
                C6J9 c6j9BB322 = c167327sI.BB3();
                interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
                z3 = false;
                if (interfaceC22337AjyA0v != null && ((enumC51010OiUAa1 = interfaceC22337AjyA0v.Aa1()) == EnumC51010OiU.A05 || enumC51010OiUAa1 == EnumC51010OiU.A06 || enumC51010OiUAa1 == EnumC51010OiU.A07)) {
                    z3 = true;
                }
                c131276Fw22.A0F(c6i3B6N2, playerOriginB6J2, c6j9BB322, strBNI2, false, z3);
                c167327sI.A1H(enumC105054wK);
                c89l = c167327sI.A08;
                if (c89l != null) {
                    C6J9 c6j9A0d2 = AbstractC165617oR.A0d(c167327sI);
                    if (c6j9A0d2 != null && (videoPlayerParams = c6j9A0d2.A03) != null) {
                        str = videoPlayerParams.A0u;
                    }
                    c89l.CL3(enumC105054wK, EnumC189138ve.A06, str);
                }
                A0X(c167327sI);
                c131276Fw22.A0A(c167327sI.B6J(), strBNI2);
            }
        }
        atomicBoolean.set(false);
        c167327sI.A0K = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0147 A[Catch: all -> 0x0286, TryCatch #0 {all -> 0x0286, blocks: (B:251:0x000a, B:253:0x002b, B:254:0x002f, B:256:0x0039, B:257:0x0058, B:259:0x0060, B:262:0x0072, B:286:0x00ca, B:288:0x00ce, B:290:0x00d2, B:292:0x00d9, B:294:0x00dd, B:296:0x00e1, B:298:0x00e5, B:300:0x00eb, B:301:0x00ed, B:302:0x00f1, B:308:0x0101, B:310:0x0107, B:324:0x0147, B:329:0x0153, B:331:0x015d, B:343:0x0190, B:334:0x0167, B:336:0x0171, B:337:0x0175, B:339:0x017b, B:341:0x0188, B:344:0x01e6, B:346:0x01ee, B:347:0x021d, B:349:0x0223, B:352:0x023b, B:353:0x025d, B:355:0x0265, B:357:0x026b, B:359:0x0273, B:360:0x0278, B:350:0x0234, B:311:0x0119, B:312:0x011c, B:314:0x0122, B:315:0x0134, B:316:0x0137, B:318:0x013d, B:264:0x007a, B:266:0x0081, B:269:0x0087, B:272:0x0092, B:273:0x0096, B:275:0x00a1, B:283:0x00b2, B:271:0x008e), top: B:368:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0O(EnumC105054wK enumC105054wK, C167327sI c167327sI, int i) {
        int i2;
        int iAhp;
        int iIntValue;
        boolean zA1V;
        C6J9 c6j9A0d;
        VideoPlayerParams videoPlayerParams;
        int i3;
        int iAwV = i;
        C02M.A05("FbGrootPlayer.seekToWithSafeSeek", 1284603648);
        try {
            AtomicReference atomicReference = c167327sI.A1z;
            InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) atomicReference.get();
            C188978vO c188978vO = c167327sI.A16;
            String strA16 = AbstractC165627oS.A16(c167327sI);
            String strA00 = AbstractC18990nK.A00(interfaceC22337Ajy);
            C24750yX.A0C(strA00);
            String strA17 = c167327sI.A17();
            String str = enumC105054wK.value;
            boolean zBbl = interfaceC22337Ajy != null ? interfaceC22337Ajy.Bbl() : false;
            String strValueOf = String.valueOf(iAwV);
            if (AbstractC131976Ja.A00()) {
                C188978vO.A00(c188978vO, "fbgroot_seekTo", strA16, strA00, strA17).annotate("seekTo", strValueOf).annotate("trigger_type", str).annotate("is_target_state_play", String.valueOf(zBbl)).report();
            }
            if (A0q(c167327sI, interfaceC22337Ajy, "Unable to grootPlayer.seek")) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
                if (mobileConfigUnsafeContext.Ac4(36314292093264209L) || c167327sI.B6L() == C6IX.A06) {
                    Integer numValueOf = null;
                    if (!c167327sI.A1T() || enumC105054wK == EnumC105054wK.A1V) {
                        if (interfaceC22337Ajy != null) {
                            iAhp = interfaceC22337Ajy.Ahp();
                            numValueOf = Integer.valueOf(iAhp);
                        }
                        i2 = (i > 0 && (numValueOf == null && ((iIntValue = numValueOf.intValue()) > 0 || (mobileConfigUnsafeContext.Ac4(36314292093329746L) && iIntValue >= 0))) && Math.abs(i - numValueOf.intValue()) < ((int) mobileConfigUnsafeContext.AxI(36595767070100320L))) ? 493870008 : 529287690;
                    } else {
                        if (interfaceC22337Ajy != null) {
                            iAhp = interfaceC22337Ajy.AWm();
                            numValueOf = Integer.valueOf(iAhp);
                        }
                        if (numValueOf == null) {
                            if (i > 0) {
                            }
                        }
                    }
                }
                if (enumC105054wK != EnumC105054wK.A1V && enumC105054wK != EnumC105054wK.A1s) {
                    C6J9 c6j9A0d2 = AbstractC165617oR.A0d(c167327sI);
                    if (c6j9A0d2 != null && (videoPlayerParams = c6j9A0d2.A03) != null && !videoPlayerParams.A1a && (i3 = videoPlayerParams.A0O) > 0 && i3 - i < 500) {
                        iAwV -= 1000;
                    }
                    iAwV = Math.max(0, iAwV);
                }
                C7V8 c7v8 = C7V8.$redex_init_class;
                int iOrdinal = enumC105054wK.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal == 6) {
                        C115585c8 c115585c8 = c167327sI.A05;
                        if (c115585c8.A1O) {
                            zA1V = c115585c8.A1N;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292090118444L);
                            c115585c8.A1N = zA1V;
                            c115585c8.A1O = true;
                        }
                    } else if (iOrdinal == 59) {
                        C115585c8 c115585c82 = c167327sI.A05;
                        if (c115585c82.A1Q) {
                            zA1V = c115585c82.A1P;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c115585c82.A4q, 36314292090183981L);
                            c115585c82.A1P = zA1V;
                            c115585c82.A1Q = true;
                        }
                    } else {
                        zA1V = false;
                    }
                    if (interfaceC22337Ajy != null) {
                        if (enumC105054wK != EnumC105054wK.A05) {
                            if (iAwV == -1) {
                                iAwV = -1;
                            } else {
                                InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
                                if ((c167327sI.A1T() || c167327sI.A1h.get()) && interfaceC22337AjyA0v != null) {
                                    iAwV += (int) interfaceC22337AjyA0v.AwV();
                                    List<C200059d8> list = c167327sI.A0S;
                                    if (list != null) {
                                        for (C200059d8 c200059d8 : list) {
                                            long j = iAwV;
                                            long j2 = c200059d8.A01;
                                            if (j < j2) {
                                                break;
                                            } else {
                                                iAwV += (int) (c200059d8.A00 - j2);
                                            }
                                        }
                                    }
                                }
                                if (iAwV < 0) {
                                    C18960nH.A0O("FbGrootPlayer", "seekTo's mediaTimeMsWithPreview is negative: %d. Forcing to 0", Integer.valueOf(iAwV));
                                    C6G0 c6g0 = c167327sI.A1Q;
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("seekTo's mediaTimeMsWithPreview is negative: ");
                                    sbA0k.append(iAwV);
                                    sbA0k.append(" videoId=");
                                    sbA0k.append(c167327sI.BNI());
                                    sbA0k.append(AbstractC50862Ofx.A00(135));
                                    sbA0k.append(c167327sI.A22.get());
                                    sbA0k.append(AbstractC93724aA.A00(531));
                                    c6g0.A05("FbGrootPlayer_seekTo", AnonymousClass001.A0e(c167327sI.B6N().value, sbA0k), c167327sI.BNI());
                                    iAwV = 0;
                                }
                            }
                        }
                        boolean zBbl2 = interfaceC22337Ajy.Bbl();
                        if (zBbl2) {
                            C18960nH.A0O("FbGrootPlayer", "Seek issued by trigger type [%s] while video was playing", enumC105054wK.value);
                            C188978vO.A01(c188978vO, AbstractC165627oS.A16(c167327sI), AbstractC165627oS.A17(atomicReference), c167327sI.A17(), "fbgroot_pause", A0F(EnumC105054wK.A2L, c167327sI, null));
                            c167327sI.A1U.set(false);
                            interfaceC22337Ajy.Cgi();
                            c167327sI.A1H(enumC105054wK);
                        }
                        if (c167327sI.A1O.enableBufferAwareJumpSeek) {
                            C201019gE c201019gE = new C201019gE();
                            c201019gE.A00 = iAwV;
                            c201019gE.A01 = zA1V;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC22337Ajy.Cua(c201019gE, enumC105054wK.value);
                        } else {
                            interfaceC22337Ajy.Cuc(iAwV, enumC105054wK.value, zA1V);
                        }
                        if (zBbl2) {
                            C188978vO.A01(c188978vO, AbstractC165627oS.A16(c167327sI), AbstractC165627oS.A17(atomicReference), c167327sI.A17(), "fbgroot_play", A0F(EnumC105054wK.A2L, c167327sI, null));
                            c167327sI.A1U.set(true);
                            interfaceC22337Ajy.ChP();
                            A0U(c167327sI);
                        }
                        if (c167327sI.B6L() != C6IX.A03 && (c6j9A0d = AbstractC165617oR.A0d(c167327sI)) != null) {
                            String strA03 = c6j9A0d.A03();
                            C89L c89l = c167327sI.A08;
                            if (c89l != null) {
                                c89l.CL3(enumC105054wK, EnumC189138ve.A0A, strA03);
                            }
                        }
                        c167327sI.A0G();
                    }
                } else {
                    VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
                    if (videoPlayerParamsBNR == null || !videoPlayerParamsBNR.A14) {
                        zA1V = true;
                        if (interfaceC22337Ajy != null) {
                        }
                    } else {
                        zA1V = false;
                        if (interfaceC22337Ajy != null) {
                        }
                    }
                }
            }
            C02M.A00(i2);
        } catch (Throwable th) {
            C02M.A00(-1123135449);
            throw th;
        }
    }

    public static final void A0P(EnumC105054wK enumC105054wK, C167327sI c167327sI, String str) {
        C02M.A05("FbGrootPlayer.releaseInternal", -367651626);
        try {
            try {
                C188978vO c188978vO = c167327sI.A16;
                String strA16 = AbstractC165627oS.A16(c167327sI);
                AtomicReference atomicReference = c167327sI.A1z;
                String strA17 = AbstractC165627oS.A17(atomicReference);
                String strA172 = c167327sI.A17();
                HashMap mapA0F = A0F(enumC105054wK, c167327sI, null);
                if (str != null) {
                    mapA0F.put(AbstractC76793hO.A00(149), str);
                }
                C188978vO.A01(c188978vO, strA16, strA17, strA172, "fbgroot_release", mapA0F);
                c167327sI.A1E.A0A(c167327sI.B6J(), c167327sI.BNI());
                c167327sI.A02 = 0;
                c167327sI.A0g(true, false);
                c167327sI.A1U.set(false);
                c167327sI.A23.set(EnumC1736588z.A03);
                InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
                if (interfaceC22337AjyA0v != null) {
                    interfaceC22337AjyA0v.D39("NOT_IN_REUSE");
                }
                EnumC105054wK enumC105054wK2 = EnumC105054wK.A04;
                c167327sI.A22.set(PlayerOrigin.A0m);
                c167327sI.A0Y.set(C6I3.A0N);
                c167327sI.A0V.set(C6I4.A05);
                c167327sI.A1r.set(1);
                c167327sI.A0b = false;
                c167327sI.A0O = null;
                c167327sI.A0P = null;
                c167327sI.A1y.set(AnonymousClass892.A04);
                c167327sI.A1p.set(0);
                if (C18N.A1X(C103434sb.A01(c167327sI.A14), 36323131131056079L)) {
                    C55592e6 c55592e6 = (C55592e6) c167327sI.A0v.get();
                    C1736088u c1736088u = c167327sI.A1G;
                    synchronized (c55592e6) {
                        C24750yX.A0G(c1736088u, 0);
                        c55592e6.A0B.A01("AttributionIdV2ManagerListenerManager", c1736088u);
                    }
                }
                if (c167327sI.A0h()) {
                    C1071251k c1071251k = c167327sI.A2a;
                    InterfaceC22337Ajy interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference);
                    c1071251k.A03(interfaceC22337AjyA0v2 != null ? interfaceC22337AjyA0v2.B6O() : null, c167327sI.A2Z);
                }
                C02M.A00(1715106271);
            } finally {
                if (c167327sI.A0L != null) {
                    c167327sI.A0L = true;
                }
            }
        } catch (Throwable th) {
            C02M.A00(89320048);
            throw th;
        }
    }

    private final void A0Q(PlayerOrigin playerOrigin) {
        ImmutableMap immutableMapA00;
        Object orDefault;
        String str = playerOrigin.A00;
        if (str == null) {
            str = "";
        }
        String str2 = playerOrigin.A01;
        if (str2 == null) {
            str2 = "";
        }
        C115545c3 c115545c3 = this.A19;
        String strBNI = BNI();
        Object obj = "";
        if (strBNI != null && (immutableMapA00 = ((C188788v4) c115545c3.A0Z.A00.get()).A00(strBNI)) != null && (orDefault = immutableMapA00.getOrDefault("player_interface_type", "")) != null) {
            obj = orDefault;
        }
        ImmutableMap immutableMapM427of = ImmutableMap.m427of((Object) "player_origin", (Object) str, (Object) "player_sub_origin", (Object) str2, (Object) "player_interface_type", obj, (Object) "player_type", (Object) B6N().name());
        InterfaceC51007OiR interfaceC51007OiR = this.A2W;
        String strBNI2 = BNI();
        if (strBNI2 == null) {
            strBNI2 = "";
        }
        interfaceC51007OiR.BiB(strBNI2, immutableMapM427of);
    }

    public static final void A0R(PlayerOrigin playerOrigin, C167327sI c167327sI, String str) {
        if (str == null || playerOrigin == null) {
            return;
        }
        c167327sI.A1E.A09(playerOrigin, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0S(C167327sI c167327sI) {
        boolean zA1V;
        int i;
        C89L c89l;
        C115585c8 c115585c8 = c167327sI.A05;
        if (c115585c8.A1z) {
            zA1V = c115585c8.A1y;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995029850410L);
            c115585c8.A1y = zA1V;
            c115585c8.A1z = true;
        }
        if (zA1V) {
            InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
            View viewB6O = interfaceC22337AjyA0a != null ? interfaceC22337AjyA0a.B6O() : null;
            ViewGroup viewGroup = c167327sI.A04;
            if (viewB6O == null || viewGroup == null) {
                i = 0;
            } else {
                int iA03 = AbstractC165637oT.A03(viewB6O);
                int iA02 = AbstractC165637oT.A02(viewB6O);
                int iA032 = AbstractC165637oT.A03(viewGroup);
                int iA022 = AbstractC165637oT.A02(viewGroup);
                if (iA03 > 0 && iA02 > 0 && iA032 > 0 && iA022 > 0) {
                    i = (int) ((((iA03 * iA02) * 1.0f) * 100.0f) / (iA032 * iA022));
                }
            }
            C1736188v c1736188v = c167327sI.A2V;
            C6Jh c6Jh = new C6Jh();
            if (i >= 0) {
                c6Jh.A06("video_to_view_ratio", C18N.A0l(i));
            }
            c1736188v.A01(c6Jh);
            if (c167327sI.A2C) {
                C89L c89l2 = c167327sI.A08;
                if (c89l2 != null) {
                    c89l2.Cdu("v2vr", String.valueOf(i));
                }
                if (viewB6O == null || (c89l = c167327sI.A08) == null) {
                    return;
                }
                c89l.Cdu("PlayerViewport", AbstractC10760Rg.A0A('x', AbstractC165637oT.A03(viewB6O), AbstractC165637oT.A02(viewB6O)));
            }
        }
    }

    public static final void A0T(C167327sI c167327sI) {
        C89L c89l;
        if (c167327sI.A1g.get()) {
            if (!(C18N.A1X(c167327sI.A13, 36314292093002061L) ? c167327sI.A1V() : c167327sI.A1e.get()) || (c89l = c167327sI.A08) == null) {
                return;
            }
            c89l.C68();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:228:0x01c2, code lost:
    
        if (r7 >= p000X.C18N.A0B(p000X.C1CO.A0A(r9), 36593649645586080L)) goto L221;
     */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0U(C167327sI c167327sI) {
        InterfaceC90164Io interfaceC90164IoA0A;
        long j;
        VideoPlayerParams videoPlayerParamsBNR;
        View viewB6O;
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
        if (interfaceC22337AjyA0a != null && (viewB6O = interfaceC22337AjyA0a.B6O()) != null && !(viewB6O instanceof SurfaceView)) {
            C52R c52r = c167327sI.A17;
            if (c52r.A0I) {
                c52r.A0F.markerStart(44826627, System.identityHashCode(c167327sI));
            }
        }
        if (c167327sI.A0Z) {
            c167327sI.A2L.A02(c167327sI.BNI());
        }
        String strBNI = c167327sI.BNI();
        if (strBNI != null && strBNI.length() != 0 && (videoPlayerParamsBNR = c167327sI.BNR()) != null && !videoPlayerParamsBNR.A1i) {
            AbstractC93754aD.A14(c167327sI.A0o);
            C6JC c6jc = c167327sI.A2M;
            c6jc.A00(strBNI);
            if (c167327sI.A0Z) {
                c6jc.A00.A00.A02(strBNI);
            }
        }
        C188958vM c188958vM = c167327sI.A2Y;
        C6J9 c6j9BB3 = c167327sI.BB3();
        PlayerOrigin playerOriginB6J = c167327sI.B6J();
        if (c6j9BB3 == null || playerOriginB6J == null) {
            return;
        }
        String strA03 = c6j9BB3.A03();
        if (strA03.length() != 0) {
            if (!C188958vM.A00(C1BN.A08(AbstractC272018e.A05(65552)), c188958vM, c6j9BB3)) {
                HVB.A02(c6j9BB3);
                HVB.A02(c6j9BB3);
                ((C209099wo) C273418w.A0D(c188958vM.A06)).A00 = 0;
                C273418w.A0G(c188958vM.A04);
                AbstractC165637oT.A12(C18P.A0H());
                c188958vM.A02 = C18N.A1X(C1CO.A08(), 36312174670254618L);
                C273418w.A0G(c188958vM.A03);
                return;
            }
            EnumC131616Hn enumC131616HnA00 = C7V6.A00(playerOriginB6J.A00);
            C273418w c273418w = c188958vM.A04;
            C273418w.A0G(c273418w);
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 2342155183882048018L)) {
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                C201429hB c201429hB = c188958vM.A00;
                if (c201429hB != null) {
                    if (enumC131616HnA00 != c201429hB.A00) {
                        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                        Integer num = C0RG.A00;
                        C201429hB c201429hB2 = c188958vM.A00;
                        if (c201429hB2 != null) {
                            ((C6JB) C273418w.A0D(c188958vM.A07)).A01(c201429hB2.A01);
                            c188958vM.A00 = null;
                        }
                        ((C209099wo) C273418w.A0D(c188958vM.A06)).A00(num);
                        C273418w.A0G(c273418w);
                        AbstractC165637oT.A12(C18P.A0H());
                        c188958vM.A02 = C18N.A1X(C1CO.A08(), 36312174670254618L);
                        C273418w.A0G(c188958vM.A03);
                    } else if (!strA03.equals(c201429hB.A01)) {
                        ((C6JB) C273418w.A0D(c188958vM.A07)).A01(c201429hB.A01);
                        c188958vM.A00 = null;
                    }
                }
                if (c188958vM.A00 == null) {
                    C201429hB c201429hB3 = new C201429hB();
                    c201429hB3.A02 = false;
                    C2N6.A07(enumC131616HnA00, "playerOriginSource");
                    c201429hB3.A00 = enumC131616HnA00;
                    c201429hB3.A01 = strA03;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c188958vM.A00 = c201429hB3;
                }
                ((C6JB) C273418w.A0D(c188958vM.A07)).A02(strA03);
            }
            ImmutableMap immutableMap = c6j9BB3.A04;
            if (immutableMap != null && immutableMap.containsKey("VideoChannelCurationType")) {
                immutableMap.get("VideoChannelCurationType");
            }
            C273418w.A0G(c188958vM.A03);
            FbUserSession fbUserSessionA04 = C273418w.A04(c188958vM.A08);
            C273418w.A0G(c273418w);
            AbstractC93764aE.A0h();
            if (C18N.A1X(C1CO.A08(), 36312174668616211L)) {
                long j2 = ((C209099wo) C273418w.A0D(c188958vM.A06)).A01;
                C201429hB c201429hB4 = c188958vM.A00;
                if (c188958vM.A09.contains(c201429hB4 != null ? c201429hB4.A00 : null)) {
                    C273418w.A0G(c273418w);
                    AbstractC93764aE.A0h();
                    interfaceC90164IoA0A = C1CO.A08();
                    j = 36593649646569123L;
                } else {
                    C273418w.A0G(c273418w);
                    interfaceC90164IoA0A = C1CO.A0A(fbUserSessionA04);
                    j = 36593649645389470L;
                }
                if (j2 < C18N.A0B(interfaceC90164IoA0A, j)) {
                    C273418w.A0G(c273418w);
                    AbstractC93764aE.A0h();
                    if (C18N.A1X(C1CO.A08(), 2342155183883817496L)) {
                        long j3 = ((C209099wo) C273418w.A0D(c188958vM.A06)).A00;
                        C273418w.A0G(c273418w);
                    }
                    C273418w.A0G(c273418w);
                    return;
                }
            }
            c188958vM.A01 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00a6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0V(C167327sI c167327sI) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        C02M.A05("FbGrootPlayer.postPlayerTasks", -482385600);
        try {
            A0X(c167327sI);
            int iAhp = c167327sI.Ahp();
            float fBND = iAhp / c167327sI.BND();
            Set<InterfaceC21895AcF> set = c167327sI.A1S;
            C24750yX.A0B(set);
            synchronized (set) {
                for (InterfaceC21895AcF interfaceC21895AcF : set) {
                    if (interfaceC21895AcF instanceof AH6) {
                        AH6 ah6 = (AH6) interfaceC21895AcF;
                        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = c167327sI.A1T.scheduleAtFixedRate(new AT6(c167327sI, ah6), 0L, 100L, TimeUnit.MILLISECONDS);
                        C24750yX.A0C(scheduledFutureScheduleAtFixedRate);
                        ah6.A00 = scheduledFutureScheduleAtFixedRate;
                    } else {
                        C24750yX.A0K(interfaceC21895AcF, "null cannot be cast to non-null type com.facebook.video.player.common.RichVideoPlayerScheduledRunnable");
                        AbstractRunnableC21667AVn abstractRunnableC21667AVn = (AbstractRunnableC21667AVn) interfaceC21895AcF;
                        Integer num = abstractRunnableC21667AVn.A01;
                        C7V8 c7v8 = C7V8.$redex_init_class;
                        int iIntValue = num.intValue();
                        int iBND = 0;
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                Integer num2 = abstractRunnableC21667AVn.A01;
                                Integer num3 = C0RG.A00;
                                if (num2 != num3) {
                                    throw C18N.A0k();
                                }
                                if (fBND < 0.0f) {
                                    float fBND2 = c167327sI.BND();
                                    if (abstractRunnableC21667AVn.A01 != num3) {
                                        throw C18N.A0k();
                                    }
                                    iBND = (int) (fBND2 * 0.0f);
                                } else {
                                    continue;
                                }
                            } else {
                                if (abstractRunnableC21667AVn.A01 != C0RG.A0C) {
                                    throw C18N.A0k();
                                }
                                if (iAhp >= 0) {
                                }
                                mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
                                if (mobileConfigUnsafeContext.Ac4(36314292089921833L)) {
                                    ((C4C8) AbstractC272018e.A05(16425)).Cht(abstractRunnableC21667AVn, iBND);
                                } else if (mobileConfigUnsafeContext.Ac4(36314292089987370L)) {
                                    c167327sI.A1T.schedule(abstractRunnableC21667AVn, iBND, TimeUnit.MILLISECONDS);
                                } else {
                                    c167327sI.A0s.A08(abstractRunnableC21667AVn, iBND);
                                }
                            }
                            iBND -= iAhp;
                            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
                            if (mobileConfigUnsafeContext.Ac4(36314292089921833L)) {
                            }
                        } else {
                            if (abstractRunnableC21667AVn.A00() + iAhp < c167327sI.BND()) {
                                iBND = c167327sI.BND() - abstractRunnableC21667AVn.A00();
                                iBND -= iAhp;
                            }
                            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
                            if (mobileConfigUnsafeContext.Ac4(36314292089921833L)) {
                            }
                        }
                    }
                }
            }
            C02M.A00(-1227548446);
        } catch (Throwable th) {
            C02M.A00(-951420245);
            throw th;
        }
    }

    public static final void A0W(C167327sI c167327sI) {
        C50914Ogu c50914Ogu;
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(c167327sI);
        if (interfaceC22337AjyA0a != null) {
            interfaceC22337AjyA0a.D55();
        }
        C6JZ c6jz = c167327sI.A0B;
        if (c6jz == null || (c50914Ogu = c6jz.A00) == null || !c50914Ogu.A0E.mEnableSuppressingError) {
            return;
        }
        c50914Ogu.A0G.set(true);
    }

    public static final void A0X(C167327sI c167327sI) {
        Set<InterfaceC21895AcF> set = c167327sI.A1S;
        C24750yX.A0B(set);
        synchronized (set) {
            for (InterfaceC21895AcF interfaceC21895AcF : set) {
                if (interfaceC21895AcF != null) {
                    if (interfaceC21895AcF instanceof AH6) {
                        ((AH6) interfaceC21895AcF).A00();
                    } else if (interfaceC21895AcF instanceof AbstractRunnableC21667AVn) {
                        c167327sI.A0s.A05((Runnable) interfaceC21895AcF);
                    } else {
                        C6G0 c6g0 = c167327sI.A1Q;
                        String strA0Z = AbstractC10760Rg.A0Z("No current support for task instance called", AnonymousClass001.A0Y(interfaceC21895AcF));
                        String strBNI = c167327sI.BNI();
                        C24750yX.A0G(strA0Z, 1);
                        c6g0.A00.DBR("FbGrootPlayer_stopTaskExecuting", strA0Z);
                        C6G0.A01(c6g0, "FbGrootPlayer_stopTaskExecuting", strA0Z, strBNI);
                    }
                }
            }
        }
    }

    public static final void A0Y(C167327sI c167327sI, float f) {
        VideoPlayerParams videoPlayerParams;
        String str;
        C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
        if (c167327sI.A1O.enableLastPlaybackSpeedCacheUpdate) {
            C131276Fw c131276Fw = c167327sI.A1E;
            if (c6j9A0d == null || (videoPlayerParams = c6j9A0d.A03) == null || (str = videoPlayerParams.A0u) == null) {
                return;
            }
            ((C206409qg) C273418w.A0D(c131276Fw.A07)).A00.A05(str, Float.valueOf(f));
        }
    }

    public static final void A0Z(C167327sI c167327sI, InterfaceC22337Ajy interfaceC22337Ajy) {
        C6JZ c6jz;
        EnumC51010OiU enumC51010OiUAa1;
        if (interfaceC22337Ajy.B6O() == null || interfaceC22337Ajy.BcQ()) {
            c167327sI.A1W.set(false);
            c167327sI.A1s.set(0);
        }
        interfaceC22337Ajy.ChI();
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c167327sI.A0o);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
        if (!mobileConfigUnsafeContext.Ac4(36314292091691330L) || !HVB.A03(fbUserSessionA0M, c167327sI.BB3(), true)) {
            PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
            if (!C24750yX.areEqual(PlayerOrigin.A0j, playerOrigin)) {
                AtomicReference atomicReference = c167327sI.A27;
                C6J9 c6j9 = (C6J9) atomicReference.get();
                VideoPlayerParams videoPlayerParams = c6j9 != null ? c6j9.A03 : null;
                boolean z = c167327sI.A0a;
                C6I3 c6i3 = C6I3.A06;
                AtomicReference atomicReference2 = c167327sI.A0Y;
                boolean zA1W = C18O.A1W(c6i3, atomicReference2.get());
                C6J9 c6j92 = (C6J9) atomicReference.get();
                boolean z2 = C6I3.A09 == atomicReference2.get() && (c6j92 == null || A0u(c167327sI, c6j92));
                c167327sI.A0a = false;
                if (playerOrigin != null && videoPlayerParams != null) {
                    C131276Fw c131276Fw = c167327sI.A1E;
                    String str = videoPlayerParams.A0u;
                    if (str == null) {
                        str = "";
                    }
                    C167227rv c167227rvA07 = c131276Fw.A07(playerOrigin, str);
                    if (c167227rvA07 != null) {
                        c167227rvA07.A0h = false;
                    }
                }
                InterfaceC44617Kzb interfaceC44617KzbA08 = c167327sI.A08();
                if (!z2 && interfaceC44617KzbA08 != null && interfaceC44617KzbA08.AQa()) {
                    c167327sI.A1I(EnumC105054wK.A24, c167327sI.A0u.BbM() ? 1.0f : 0.0f);
                } else if (z || zA1W || z2) {
                    c167327sI.A0p.post(new RunnableC21646AUs(playerOrigin, videoPlayerParams, c167327sI, interfaceC22337Ajy));
                } else {
                    C115545c3 c115545c3 = c167327sI.A19;
                    String str2 = videoPlayerParams != null ? videoPlayerParams.A0u : null;
                    EnumC51121OkR enumC51121OkR = EnumC51121OkR.A0I;
                    EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0t;
                    c115545c3.A0r(enumC51000OiK, enumC51121OkR, str2, "not enforcing sound on");
                    C115415bo c115415bo = c167327sI.A1O.loggerSDKConfig;
                    if (c115415bo != null && c115415bo.mEnableWarningFromGrootPlayer && (c6jz = c167327sI.A0B) != null) {
                        c6jz.A01(enumC51000OiK, enumC51121OkR, "not enforcing sound on");
                    }
                }
            }
        }
        C131276Fw c131276Fw2 = c167327sI.A1E;
        String strBNI = c167327sI.BNI();
        PlayerOrigin playerOriginB6J = c167327sI.B6J();
        C6I3 c6i3B6N = c167327sI.B6N();
        C6J9 c6j9BB3 = c167327sI.BB3();
        AtomicReference atomicReference3 = c167327sI.A1z;
        InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference3);
        boolean z3 = false;
        if (interfaceC22337AjyA0v != null && ((enumC51010OiUAa1 = interfaceC22337AjyA0v.Aa1()) == EnumC51010OiU.A05 || enumC51010OiUAa1 == EnumC51010OiU.A06 || enumC51010OiUAa1 == EnumC51010OiU.A07)) {
            z3 = true;
        }
        c131276Fw2.A0F(c6i3B6N, playerOriginB6J, c6j9BB3, strBNI, true, z3);
        A0U(c167327sI);
        if (mobileConfigUnsafeContext.Ac4(36311058025482813L) && A0m(c167327sI)) {
            VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
            Float fValueOf = videoPlayerParamsBNR != null ? Float.valueOf(videoPlayerParamsBNR.A04) : null;
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                if (AbstractC165607oQ.A01(fFloatValue, 1.0f) > 0.01f && c167327sI.B6N() == C6I3.A0F) {
                    InterfaceC22337Ajy interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference3);
                    if (interfaceC22337AjyA0v2 != null) {
                        interfaceC22337AjyA0v2.D2z(fFloatValue);
                        return;
                    }
                    return;
                }
            }
            InterfaceC22337Ajy interfaceC22337AjyA0v3 = AbstractC165607oQ.A0v(atomicReference3);
            if (interfaceC22337AjyA0v3 != null) {
                interfaceC22337AjyA0v3.D2z(1.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0a(C167327sI c167327sI, InterfaceC22337Ajy interfaceC22337Ajy, int i, int i2) {
        boolean z;
        int i3;
        int i4;
        View viewB6O = interfaceC22337Ajy != null ? interfaceC22337Ajy.B6O() : null;
        C6J9 c6j9BB3 = c167327sI.BB3();
        if (c6j9BB3 == null || viewB6O == null) {
            return;
        }
        double d = c6j9BB3.A00;
        C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
        if (c188798v6A0Y != null && (i3 = c188798v6A0Y.A01) != 0 && (i4 = c188798v6A0Y.A00) != 0) {
            d = i3 / i4;
        }
        boolean z2 = c167327sI.A1l.get();
        AtomicBoolean atomicBoolean = c167327sI.A1k;
        int iA00 = AbstractC165627oS.A00(z2 ? 1 : 0);
        C209599xv c209599xv = atomicBoolean.get() ? C209599xv.A04 : C209599xv.A05;
        VideoPlayerParams videoPlayerParams = c6j9BB3.A03;
        if (videoPlayerParams == null || !videoPlayerParams.A2G) {
            z = false;
        } else {
            z = true;
            if (!(viewB6O instanceof SurfaceView)) {
            }
        }
        AbstractC203969mH.A00(viewB6O, null, c209599xv, new C03R(-1L, -1L), d, i2, i, iA00, z);
        A0S(c167327sI);
    }

    public static final void A0b(C167327sI c167327sI, QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp) {
        String str;
        C50977Ohx c50977Ohx = (C50977Ohx) c167327sI.A1x.get();
        if (c50977Ohx == null) {
            c167327sI.A0H();
            c167327sI.A1Q.A02(new C09D(C09D.A01("FbGrootPlayer_fbGrootLoggingImpl", "bindVideoSources is expected to be invoked before hand")), c167327sI.BNI());
            return;
        }
        boolean z = c167327sI.A0c;
        C132016Je c132016Je = c167327sI.A0F;
        if (c132016Je == null || (str = c132016Je.A0Z) == null) {
            str = "";
        }
        c50977Ohx.Bff(qxj, c53860QhX, c6jq, c6jp, str, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0c(C167327sI c167327sI, C53860QhX c53860QhX) {
        boolean z;
        C6J9 c6j9BB3;
        C52385PmR c52385PmR = c167327sI.A0I;
        if (c52385PmR == null || !c52385PmR.A00.isCancelled()) {
            Boolean bool = true;
            z = bool.equals(c167327sI.A0L);
        }
        if (c167327sI.BNI() != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("errorCode", c53860QhX.A01.value);
            mapA0w.put("errorMessage", c53860QhX.A02);
            c167327sI.A1O(mapA0w);
            C6J9 c6j9A0d = AbstractC165617oR.A0d(c167327sI);
            if (c6j9A0d != null) {
                c167327sI.A1E.A0I(c6j9A0d.A03());
            }
        }
        if (z) {
            return;
        }
        C1734988i c1734988i = c167327sI.A1C;
        if (c1734988i != null && ((c6j9BB3 = c167327sI.BB3()) == null || !c6j9BB3.A04())) {
            C1734988i.A00(c1734988i);
        }
        C18960nH.A0O("FbGrootPlayer", "postSilentRetryOnPlaybackError: error %s", c53860QhX.A02);
        c167327sI.A0e(c53860QhX);
    }

    public static final void A0d(C167327sI c167327sI, C6J9 c6j9) {
        C115425bp c115425bp;
        ImmutableMap immutableMap;
        String strA1A;
        AtomicReference atomicReference = c167327sI.A27;
        C6J9 c6j92 = (C6J9) atomicReference.get();
        if (c6j92 == null || c6j92.equals(c6j9)) {
            return;
        }
        VideoPlayerParams videoPlayerParams = c6j92.A03;
        C6J8 c6j8 = new C6J8(c6j92.A01);
        c6j8.A03(c6j92);
        C24750yX.A0F(videoPlayerParams);
        VideoPlayerParams videoPlayerParams2 = c6j9 != null ? c6j9.A03 : null;
        C6J1 c6j1 = new C6J1();
        c6j1.A00(videoPlayerParams);
        c6j1.A0C = videoPlayerParams2 != null ? videoPlayerParams2.A0D : videoPlayerParams.A0D;
        c6j1.A27 = videoPlayerParams2 != null ? videoPlayerParams2.A26 : videoPlayerParams.A26;
        c6j1.A03 = videoPlayerParams2 != null ? videoPlayerParams2.A04 : videoPlayerParams.A04;
        c6j1.A15 = videoPlayerParams2 != null ? videoPlayerParams2.A14 : videoPlayerParams.A14;
        c6j1.A2G.clear();
        c6j1.A01(videoPlayerParams2 != null ? videoPlayerParams2.A0e : null);
        c6j1.A0q = videoPlayerParams2 != null ? videoPlayerParams2.A0s : null;
        if (C18N.A1X(c167327sI.A13, 36314292094247258L) && videoPlayerParams2 != null) {
            C77173i9 c77173i9 = videoPlayerParams2.A0d;
            if (c77173i9 != null) {
                c6j1.A0c = c77173i9;
            }
            VideoDataSource videoDataSource = videoPlayerParams2.A0a;
            if (videoDataSource != null) {
                c6j1.A0Z = videoDataSource;
            }
        }
        c6j8.A02 = new VideoPlayerParams(c6j1);
        C6J9 c6j9A01 = c6j8.A01();
        atomicReference.set(c6j9A01);
        c167327sI.A26.set(c6j9A01);
        c167327sI.A1D.A01 = c6j9A01;
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z != null) {
            VideoPlayerParams videoPlayerParams3 = c6j9A01.A03;
            C24750yX.A0G(videoPlayerParams3, 0);
            c50977OhxA0Z.A08 = videoPlayerParams3;
        }
        C115415bo c115415bo = c167327sI.A1O.loggerSDKConfig;
        if (c115415bo == null || (c115425bp = c115415bo.gen) == null || !c115425bp.enable_ups_tags_announcer) {
            return;
        }
        C1736288w c1736288w = c167327sI.A1M;
        VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
        if (videoPlayerParamsBNR == null || (immutableMap = videoPlayerParamsBNR.A0e) == null || (strA1A = AbstractC165607oQ.A1A(immutableMap, "upstream_player_source")) == null) {
            return;
        }
        C6Jh c6Jh = new C6Jh();
        c6Jh.A07("upstream_player_source", strA1A);
        c1736288w.A01(c6Jh);
    }

    private final void A0e(C53860QhX c53860QhX) {
        VideoPlayerParams videoPlayerParams;
        String str;
        if (this.A08 != null) {
            if (C24750yX.areEqual(EnumC131616Hn.A0d.toString(), B6J().A00) && (str = c53860QhX.A02) != null && AbstractC18130li.A0V(str, "Error occurs while creating player", false)) {
                return;
            }
            EnumC51000OiK enumC51000OiK = c53860QhX.A00;
            if (enumC51000OiK != EnumC51000OiK.A03 || this.A1O.enableRebootDeviceErrorUIForAudioTrackInitFailed) {
                if (enumC51000OiK != EnumC51000OiK.A0F || this.A1O.enableRebootDeviceErrorUIForCodecInitFailed) {
                    if (enumC51000OiK != EnumC51000OiK.A0Y || this.A1O.enableRebootDeviceErrorUIForIllegalStateException) {
                        C89L c89l = this.A08;
                        if (c89l != null) {
                            C6J9 c6j9A0d = AbstractC165617oR.A0d(this);
                            c89l.CL3(null, EnumC189138ve.A04, (c6j9A0d == null || (videoPlayerParams = c6j9A0d.A03) == null) ? null : videoPlayerParams.A0u);
                        }
                        C89L c89l2 = this.A08;
                        if (c89l2 != null) {
                            c89l2.C3W(EnumC52206Pfv.A00.A00(enumC51000OiK), enumC51000OiK, enumC51000OiK.name(), c53860QhX.A02);
                        }
                    }
                }
            }
        }
    }

    private final void A0f(C6J9 c6j9, boolean z) {
        int i;
        C111265Jo c111265Jo;
        ExecutorService executorService;
        ExecutorService executorService2;
        VideoPlayerParams videoPlayerParams;
        C6JT c6jt = this.A0i;
        if (c6jt != null) {
            c6jt.A00();
        }
        if (A0v(c6j9, z)) {
            C02M.A05("FbGrootPlayer.setVideoParamInternal", -230714679);
            try {
                String strBNI = BNI();
                C132016Je c132016JeA05 = this.A0F;
                if (c132016JeA05 == null) {
                    VideoPlayerParams videoPlayerParams2 = c6j9.A03;
                    C24750yX.A0B(videoPlayerParams2);
                    c132016JeA05 = A05(videoPlayerParams2);
                }
                InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
                if (interfaceC22337AjyA0a == null) {
                    i = -898150922;
                } else {
                    try {
                        C02M.A05("FbGrootPlayer.setGrootPlayerPlaybackParams", -359661880);
                        interfaceC22337AjyA0a.D6P(c132016JeA05);
                        C02M.A00(-1570248090);
                        this.A1j.set(false);
                        try {
                            C02M.A05("FbGrootPlayer.dispatchOnPlayerPrepared", 52856942);
                            C89L c89l = this.A08;
                            if (c89l != null) {
                                C6J9 c6j9A0d = AbstractC165617oR.A0d(this);
                                c89l.CL3(null, EnumC189138ve.A09, (c6j9A0d == null || (videoPlayerParams = c6j9A0d.A03) == null) ? null : videoPlayerParams.A0u);
                            }
                            C02M.A00(-779483804);
                            if (this.A2C && (c111265Jo = (C111265Jo) this.A0y.get()) != null) {
                                String strBNI2 = BNI();
                                if (strBNI != null && !strBNI.equalsIgnoreCase(strBNI2) && (executorService2 = c111265Jo.A0P) != null) {
                                    executorService2.execute(new AUP(c111265Jo, this, strBNI));
                                }
                                if (strBNI2 != null && (executorService = c111265Jo.A0P) != null) {
                                    executorService.execute(new AUO(c111265Jo, this, strBNI2));
                                }
                            }
                            this.A0L = false;
                            i = -454575568;
                        } catch (Throwable th) {
                            C02M.A00(113764272);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        C02M.A00(-1605957686);
                        throw th2;
                    }
                }
                C02M.A00(i);
            } catch (Throwable th3) {
                C02M.A00(19734742);
                throw th3;
            }
        }
    }

    private final void A0g(boolean z, boolean z2) {
        Handler handler;
        AtomicReference atomicReference = this.A1z;
        InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
        if (interfaceC22337AjyA0v != null) {
            if (z) {
                A0N(EnumC105054wK.A24, this);
            }
            C52385PmR c52385PmR = this.A0I;
            if (c52385PmR != null) {
                c52385PmR.A00.cancel(true);
            }
            C89L c89l = this.A08;
            if (c89l != null) {
                c89l.COq(EnumC105054wK.A2g);
            }
            interfaceC22337AjyA0v.release();
            A0G();
            if (z2) {
                A0K(this.A04, this, false);
            }
            C24750yX.A0C(Collections.emptyList());
        }
        C1734988i c1734988i = this.A1C;
        if (c1734988i != null) {
            C1734988i.A00(c1734988i);
        }
        AnonymousClass893 anonymousClass893 = this.A06;
        if (anonymousClass893 != null) {
            anonymousClass893.A00.set(false);
            anonymousClass893.A01.set(false);
        }
        Runnable runnable = this.A1R;
        if (runnable != null) {
            this.A0p.removeCallbacks(runnable);
        }
        RunnableC21545AQv runnableC21545AQv = this.A07;
        if (runnableC21545AQv != null && (handler = this.A03) != null) {
            handler.removeCallbacks(runnableC21545AQv);
        }
        this.A0K = false;
        this.A0J = null;
        atomicReference.set(null);
        this.A1x.set(null);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A0o);
        AtomicReference atomicReference2 = this.A27;
        C6J8 c6j8 = new C6J8(fbUserSessionA0M);
        c6j8.A02 = new VideoPlayerParams(new C6J1());
        c6j8.A02(this.A2F);
        atomicReference2.set(c6j8.A01());
        this.A1f.set(false);
        this.A1j.set(false);
        if (!this.A05.A0I()) {
            this.A00 = -1.0f;
        }
        this.A1w.set(Collections.emptyList());
        this.A1v.set("");
        this.A29.set("");
        this.A0S = null;
        this.A1o.set(false);
        this.A2d.set(true);
        this.A1p.set(0);
    }

    private final boolean A0h() {
        C115415bo c115415bo;
        C115425bp c115425bp;
        return A0m(this) && (c115415bo = this.A1O.loggerSDKConfig) != null && (c115425bp = c115415bo.gen) != null && c115425bp.enable_viewpoint_viewability_logging;
    }

    public static final boolean A0i(VideoPlayerParams videoPlayerParams, C167327sI c167327sI) {
        String strA19;
        EnumC116775eD enumC116775eD;
        C116785eE c116785eEA04;
        if (!videoPlayerParams.A10) {
            C6I3 c6i3 = (C6I3) c167327sI.A0Y.get();
            if (!videoPlayerParams.A1a && c6i3 != null) {
                C115585c8 c115585c8 = c167327sI.A05;
                if (c115585c8.A34) {
                    strA19 = c115585c8.A0G;
                } else {
                    strA19 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36875944979858068L);
                    c115585c8.A0G = strA19;
                    c115585c8.A34 = true;
                }
                if (strA19 != null && strA19.length() != 0 && (c116785eEA04 = AbstractC116675e3.A04((enumC116775eD = EnumC116775eD.A05), strA19)) != null && c116785eEA04.A01 == enumC116775eD) {
                    String str = c6i3.value;
                    C24750yX.A0G(str, 1);
                    EnumC116765eC enumC116765eCA00 = AbstractC132266Ke.A00(str);
                    if (enumC116765eCA00 == null) {
                        enumC116765eCA00 = EnumC116765eC.A03;
                    }
                    if (AbstractC116675e3.A01(enumC116765eCA00, c116785eEA04, true) < 0) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0j(VideoPlayerParams videoPlayerParams, C167327sI c167327sI, boolean z) {
        boolean z2;
        PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
        if (playerOrigin == null || !"fb_stories".equals(playerOrigin.A00)) {
            z2 = false;
        } else {
            z2 = true;
            if (videoPlayerParams.A1a) {
            }
        }
        return z || z2 || videoPlayerParams.A1a || videoPlayerParams.A1q;
    }

    public static final boolean A0k(C167327sI c167327sI) {
        boolean zAcD;
        boolean zAcD2;
        PlayerOrigin playerOrigin;
        C115585c8 c115585c8 = c167327sI.A05;
        if (c115585c8.A3K) {
            zAcD = c115585c8.A3J;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36312995031423291L);
            c115585c8.A3J = zAcD;
            c115585c8.A3K = true;
        }
        if (zAcD || !C24750yX.areEqual(PlayerOrigin.A08, c167327sI.B6J()) || C6I3.A0F != c167327sI.B6N() || !A0m(c167327sI)) {
            if (c115585c8.A3L) {
                zAcD2 = c115585c8.A3I;
            } else {
                zAcD2 = ((MobileConfigUnsafeContext) c115585c8.A4q).AcD(C1DO.A09, 36312995030440240L);
                c115585c8.A3I = zAcD2;
                c115585c8.A3L = true;
            }
            if (!zAcD2 && (playerOrigin = (PlayerOrigin) c167327sI.A22.get()) != null) {
                if (!C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin.A00) && !C24750yX.areEqual(PlayerOrigin.A0A, playerOrigin) && !C24750yX.areEqual(PlayerOrigin.A0F, playerOrigin)) {
                    if (C24750yX.areEqual(PlayerOrigin.A0r, playerOrigin) && C6I3.A0F == c167327sI.B6N() && A0m(c167327sI)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean A0l(C167327sI c167327sI) {
        C02M.A05("FbGrootPlayer.isPreloadDisabledInZeroMode", -860493919);
        try {
            if (!((C40691qE) C273418w.A0D(c167327sI.A0z)).A05("disable_video_autoplay")) {
                C02M.A00(1254167473);
                return false;
            }
            AbstractC93754aD.A14(c167327sI.A0o);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36310632786494473L);
            C02M.A00(197348017);
            return zA1X;
        } catch (Throwable th) {
            C02M.A00(-406606349);
            throw th;
        }
    }

    @NeverInline
    public static final boolean A0m(C167327sI c167327sI) {
        VideoPlayerParams videoPlayerParams;
        C6J9 c6j9BB3 = c167327sI.BB3();
        return (c6j9BB3 == null || (videoPlayerParams = c6j9BB3.A03) == null || !videoPlayerParams.A1i) ? false : true;
    }

    public static final boolean A0n(C167327sI c167327sI) {
        PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
        return playerOrigin != null && C24750yX.areEqual(EnumC131616Hn.A0d.toString(), playerOrigin.A00);
    }

    public static final boolean A0o(C167327sI c167327sI) {
        PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
        if (c167327sI.A14.A0Y) {
            return AbstractC18140lj.A0c(EnumC131616Hn.A1q.toString(), playerOrigin != null ? playerOrigin.A01 : null, true);
        }
        return false;
    }

    public static final boolean A0p(C167327sI c167327sI) {
        PlayerOrigin playerOrigin = (PlayerOrigin) c167327sI.A22.get();
        if (c167327sI.A14.A0Z) {
            return AbstractC18140lj.A0c(EnumC131616Hn.A1r.toString(), playerOrigin != null ? playerOrigin.A01 : null, true);
        }
        return false;
    }

    public static final boolean A0q(C167327sI c167327sI, InterfaceC22337Ajy interfaceC22337Ajy, String str) {
        C6J9 c6j9BB3;
        boolean zAc4 = ((MobileConfigUnsafeContext) c167327sI.A13).Ac4(36314292093460819L);
        if (interfaceC22337Ajy == null) {
            if (!zAc4 || (c6j9BB3 = c167327sI.BB3()) == null) {
                c167327sI.A0H();
                c167327sI.A1Q.A04(EnumC51000OiK.A0u, EnumC51121OkR.A0T, "FbGrootPlayer", c167327sI.BNI(), str);
                c167327sI.A0O = str;
                C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
                if (c50977OhxA0Z == null) {
                    return false;
                }
                c50977OhxA0Z.A1B = c167327sI.A0O;
                return false;
            }
            c167327sI.A1M(c6j9BB3);
            c167327sI.A0H();
        }
        return true;
    }

    public static final boolean A0r(C167327sI c167327sI, QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp) throws NumberFormatException {
        C115425bp c115425bp;
        C6JZ c6jz;
        C18960nH.A0O("FbGrootPlayer", "urlRefreshStart: numRetries: %d", Integer.valueOf(c167327sI.A02));
        String strBNI = c167327sI.BNI();
        HeroPlayerSetting heroPlayerSetting = c167327sI.A1O;
        boolean z = heroPlayerSetting.enableRetriesOnPlaybackErrorsMsgr;
        if (!z) {
            if (strBNI != null) {
            }
            C18960nH.A0O("FbGrootPlayer", "urlRefreshStart: numRetries >= max_num_retries:%d", AnonymousClass001.A1Z(c167327sI.A02));
            return false;
        }
        if (strBNI == null || c167327sI.A02 >= heroPlayerSetting.numberOfRetriesOnPlaybackErrorMsgr) {
            C18960nH.A0O("FbGrootPlayer", "urlRefreshStart: for msgr, numRetries >= max_num_retries:%d", AnonymousClass001.A1Z(c167327sI.A02));
            if (!c167327sI.A0e) {
                c167327sI.A02 = 0;
            }
            return false;
        }
        if (c167327sI.A02 < 3) {
            c167327sI.A1y.set(AnonymousClass892.A06);
            c167327sI.A0P = AbstractC10760Rg.A0V("GraphQlUrlRefresh:", c167327sI.A02);
            C62112rg c62112rgA0A = C18O.A0A(c167327sI.A0q, C18M.A00(609));
            if (c62112rgA0A.isSampled()) {
                PlayerOrigin playerOriginB6J = c167327sI.B6J();
                C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(c167327sI);
                c62112rgA0A.A7f("player_origin", playerOriginB6J.A00);
                String str = playerOriginB6J.A01;
                String str2 = StrictModeDI.empty;
                if (str == null) {
                    str = StrictModeDI.empty;
                }
                c62112rgA0A.A7f("player_suborigin", str);
                c62112rgA0A.A7f("player_type", c167327sI.B6N().value);
                c62112rgA0A.A7f("reason", c167327sI.A0P);
                c62112rgA0A.A6X(TraceFieldType.ErrorCode, C18N.A0l(c53860QhX.A00.errorCode));
                if (c188798v6A0Y != null) {
                    str2 = c188798v6A0Y.A08;
                }
                String strA0X = AbstractC165647oU.A0X(c62112rgA0A, c167327sI, str2);
                long j = 0;
                if (strA0X != null) {
                    try {
                        j = Long.parseLong(strA0X);
                    } catch (NumberFormatException unused) {
                    }
                }
                c62112rgA0A.A6X(TraceFieldType.VideoId, Long.valueOf(j));
                c62112rgA0A.A7f("video_url", A0C(c167327sI));
                c62112rgA0A.A5g("video_time_position", Double.valueOf(c167327sI.Ahp()));
                c62112rgA0A.Beo();
            }
            C115415bo c115415bo = heroPlayerSetting.loggerSDKConfig;
            if (c115415bo != null && (c115425bp = c115415bo.gen) != null && c115425bp.enable_cdn_url_logging_in_fb_groot_player && (c6jz = c167327sI.A0B) != null) {
                Pie pie = Pie.CDN_URL_EXPIRED;
                C9ZU c9zu = C9ZU.TRIGGERED;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA0C = A0C(c167327sI);
                C50914Ogu c50914Ogu = c6jz.A00;
                if (c50914Ogu != null) {
                    C50914Ogu.A04(pie, c9zu, c50914Ogu, c53860QhX, null, strA0C);
                }
            }
            AVY avy = new AVY(c167327sI, qxj, c53860QhX, c6jq, c6jp, strBNI, z);
            VideoPlayerParams videoPlayerParamsBNR = c167327sI.BNR();
            if (videoPlayerParamsBNR == null || !videoPlayerParamsBNR.A1a || c167327sI.A02 == 0) {
                avy.run();
            } else {
                c167327sI.A0p.postDelayed(avy, 0L);
            }
            A0W(c167327sI);
            return true;
        }
        C18960nH.A0O("FbGrootPlayer", "urlRefreshStart: numRetries >= max_num_retries:%d", AnonymousClass001.A1Z(c167327sI.A02));
        return false;
    }

    public static final boolean A0s(C167327sI c167327sI, C131986Jb c131986Jb, boolean z) {
        if (z) {
            return true;
        }
        if (!((MobileConfigUnsafeContext) C103434sb.A01(c167327sI.A14)).Ac4(36310791694779805L)) {
            return false;
        }
        EnumC131996Jc enumC131996Jc = c131986Jb.A08;
        return (enumC131996Jc == EnumC131996Jc.DASH_VOD || enumC131996Jc == EnumC131996Jc.PROGRESSIVE) && C6I3.A0F == c167327sI.A0Y.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0t(C167327sI c167327sI, C6J9 c6j9) {
        boolean z;
        VideoDataSource videoDataSource;
        VideoDataSource videoDataSource2;
        C02M.A05("FbGrootPlayer.canSkipBindVideoSource", -2133533541);
        try {
            Pair pair = (Pair) c167327sI.A1E.A0G.peekLast();
            C167227rv c167227rv = pair != null ? (C167227rv) pair.second : null;
            boolean zA1Q = c167327sI.A1Q();
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            C6J9 c6j92 = (C6J9) c167327sI.A27.get();
            VideoPlayerParams videoPlayerParams2 = c6j92 != null ? c6j92.A03 : null;
            boolean z2 = false;
            if (videoPlayerParams2 == null || (videoDataSource = videoPlayerParams2.A0a) == null || (videoDataSource2 = videoPlayerParams.A0a) == null || !C24750yX.areEqual(videoPlayerParams.A0u, videoPlayerParams2.A0u)) {
                z = false;
            } else {
                boolean z3 = videoPlayerParams2.A1a;
                if (VideoDataSource.A00(videoDataSource, videoDataSource2, null, false, !z3, false) && C24750yX.areEqual(videoPlayerParams.A0d, videoPlayerParams2.A0d) && videoPlayerParams.A1a == z3 && videoPlayerParams.A1b == videoPlayerParams2.A1b && videoPlayerParams.A1M == videoPlayerParams2.A1M && videoPlayerParams.A1i == videoPlayerParams2.A1i && videoPlayerParams.A09 == videoPlayerParams2.A09 && videoPlayerParams.A08 == videoPlayerParams2.A08 && videoPlayerParams.A04 == videoPlayerParams2.A04) {
                    boolean z4 = videoPlayerParams.A00;
                    z = true;
                    if (z4 != videoPlayerParams2.A00) {
                    }
                }
            }
            if ((c167227rv != null ? c167227rv.A0U : null) == C0RG.A01) {
                if (!zA1Q) {
                    c167227rv.A0B("invalid_player", c167327sI.A0O);
                }
                if (!z) {
                    c167227rv.A0B("unequal_video_player_params", null);
                }
            }
            if (zA1Q && z) {
                z2 = true;
            }
            C02M.A00(412104326);
            return z2;
        } catch (Throwable th) {
            C02M.A00(-849863246);
            throw th;
        }
    }

    public static final boolean A0u(C167327sI c167327sI, C6J9 c6j9) {
        c167327sI.A22.get();
        InterfaceC44617Kzb interfaceC44617KzbA08 = c167327sI.A08();
        if (interfaceC44617KzbA08 == null || !interfaceC44617KzbA08.AQZ() || interfaceC44617KzbA08.AQa()) {
            return C18N.A0g().equals(c6j9.A02("MuteOnEnterFullscreenKey"));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:588:0x006c A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0085 A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0210 A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0235 A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x04c8 A[Catch: all -> 0x0715, TryCatch #3 {all -> 0x0715, blocks: (B:742:0x04be, B:744:0x04c8, B:745:0x04cd), top: B:834:0x04be }] */
    /* JADX WARN: Removed duplicated region for block: B:745:0x04cd A[Catch: all -> 0x0715, TryCatch #3 {all -> 0x0715, blocks: (B:742:0x04be, B:744:0x04c8, B:745:0x04cd), top: B:834:0x04be }] */
    /* JADX WARN: Removed duplicated region for block: B:754:0x04ed A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:757:0x0504 A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:760:0x051b A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:762:0x052f A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:763:0x0532 A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:764:0x0535 A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:768:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0722 A[Catch: all -> 0x0779, TryCatch #4 {all -> 0x0779, blocks: (B:567:0x0008, B:569:0x0012, B:571:0x0016, B:572:0x001c, B:574:0x0022, B:575:0x0034, B:577:0x003c, B:579:0x0040, B:581:0x004a, B:583:0x0050, B:585:0x0056, B:593:0x0085, B:595:0x0099, B:597:0x009d, B:598:0x00a7, B:600:0x00ad, B:601:0x00c0, B:603:0x00c4, B:605:0x00d3, B:607:0x00e2, B:610:0x00ee, B:612:0x00f4, B:614:0x00fc, B:615:0x00ff, B:617:0x0109, B:641:0x01d5, B:813:0x071e, B:814:0x0721, B:642:0x01db, B:644:0x01e1, B:647:0x01f0, B:649:0x0210, B:650:0x021c, B:652:0x0235, B:654:0x0239, B:656:0x023f, B:660:0x025a, B:662:0x02bb, B:664:0x02cb, B:666:0x02e2, B:667:0x0300, B:670:0x030c, B:672:0x0315, B:674:0x031b, B:675:0x031f, B:677:0x0325, B:679:0x0335, B:680:0x033c, B:681:0x0342, B:683:0x035e, B:684:0x0361, B:686:0x0375, B:687:0x0377, B:690:0x038b, B:692:0x038f, B:697:0x0399, B:699:0x039f, B:700:0x03b0, B:702:0x03b6, B:703:0x03c7, B:705:0x03cd, B:706:0x03de, B:708:0x03e2, B:709:0x03f5, B:711:0x03f9, B:712:0x040a, B:714:0x040e, B:715:0x041f, B:717:0x0423, B:718:0x0434, B:720:0x0438, B:721:0x0449, B:735:0x0480, B:737:0x0484, B:740:0x049f, B:741:0x04a5, B:747:0x04d4, B:749:0x04dd, B:751:0x04e1, B:752:0x04e9, B:754:0x04ed, B:755:0x04fe, B:757:0x0504, B:758:0x0515, B:760:0x051b, B:761:0x052c, B:776:0x05fa, B:778:0x0605, B:780:0x0609, B:785:0x0661, B:786:0x0669, B:821:0x074b, B:822:0x075b, B:762:0x052f, B:763:0x0532, B:764:0x0535, B:738:0x049b, B:733:0x0478, B:724:0x0458, B:725:0x045b, B:726:0x045e, B:727:0x0461, B:728:0x0464, B:729:0x0469, B:730:0x046d, B:731:0x0471, B:815:0x0722, B:817:0x0735, B:608:0x00e7, B:586:0x0068, B:588:0x006c, B:590:0x0074, B:592:0x007c), top: B:835:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:828:0x05aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:830:0x0677 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A0v(C6J9 c6j9, boolean z) {
        int i;
        boolean zA1V;
        boolean z2;
        AtomicReference atomicReference;
        C53896QiC c53896QiC;
        int i2;
        boolean zA1V2;
        boolean zA1V3;
        boolean zA1V4;
        boolean zA1V5;
        boolean zA1V6;
        boolean zA1V7;
        boolean zA1V8;
        boolean zA1V9;
        boolean z3;
        boolean zA1V10;
        boolean zA1V11;
        boolean zA1V12;
        C6JZ c6jz;
        C50905Ogl c50905Ogl;
        int i3;
        C115415bo c115415bo;
        int i4;
        C55592e6 c55592e6;
        String str;
        boolean zA1V13;
        int i5;
        ImmutableList immutableListA0N;
        C56523SCf c56523SCf;
        C56523SCf c56523SCf2;
        boolean zA1V14;
        int i6;
        C167227rv c167227rv;
        C167327sI c167327sIA04;
        boolean zA1V15;
        C52385PmR c52385PmR;
        C02M.A05("FbGrootPlayer.createGrootPlayer", -2000323174);
        try {
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            if (z && (c52385PmR = this.A0I) != null) {
                c52385PmR.A00.cancel(true);
            }
            boolean z4 = videoPlayerParams.A1i;
            boolean z5 = false;
            if (z4) {
                String str2 = videoPlayerParams.A0u;
                A0R(B6J(), this, str2);
                this.A1E.A0A(B6J(), str2);
            }
            if (A0t(this, c6j9)) {
                AnonymousClass893 anonymousClass893 = this.A06;
                if (anonymousClass893 != null) {
                    anonymousClass893.A01.set(false);
                }
                i = -1275539181;
            } else if (!c6j9.A04()) {
                C119055j4 c119055j4 = this.A2J;
                if (c119055j4.A09) {
                    zA1V15 = c119055j4.A08;
                } else {
                    zA1V15 = C18N.A1V(C1DO.A09, c119055j4.A0I, 36312140312023509L);
                    c119055j4.A08 = zA1V15;
                    c119055j4.A09 = true;
                }
                if (zA1V15) {
                    if (this.A1d.get() || this.A1z.get() == null) {
                        AtomicReference atomicReference2 = this.A22;
                        PlayerOrigin playerOrigin = (PlayerOrigin) AbstractC165617oR.A0p(atomicReference2);
                        String strA03 = c6j9.A03();
                        if (strA03.length() > 0 && playerOrigin != PlayerOrigin.A0m) {
                            this.A2e.set(new C167207rt(playerOrigin, strA03));
                        }
                        C115585c8 c115585c8 = this.A05;
                        if (c115585c8.A38) {
                            zA1V = c115585c8.A37;
                        } else {
                            zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995033520466L);
                            c115585c8.A37 = zA1V;
                            c115585c8.A38 = true;
                        }
                        if (videoPlayerParams.A12) {
                            C131276Fw c131276Fw = this.A1E;
                            C24750yX.A0G(playerOrigin, 0);
                            PlayerOrigin playerOrigin2 = (PlayerOrigin) C131276Fw.A0N.get(playerOrigin);
                            if (playerOrigin2 != null && (c167227rv = (C167227rv) c131276Fw.A0D.A03(new C167207rt(playerOrigin2, strA03))) != null && (c167327sIA04 = c167227rv.A04()) != null && c167327sIA04.A1Q() && !C18O.A1Y(c167327sIA04.A0L, true)) {
                                c167327sIA04.A0g(true, true);
                            }
                        }
                        AtomicReference atomicReference3 = this.A1z;
                        if (atomicReference3.get() != null) {
                            C02M.A05("FbGrootPlayer.handleDoubleBoundGrootPlayer", -1980190200);
                            try {
                                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("FbGrootPlayer [%s] is calling bind more than once. Two Groot Players now exist for the same FbGrootPlayer. IsPlayerPlaying [%s], isFailover [%s], playerOrigin [%s]", AbstractC165617oR.A0v(this), Boolean.valueOf(isPlaying()), Boolean.valueOf(this.A1d.get()), playerOrigin.toString());
                                String strLocaleSafe2 = "";
                                if (c115585c8.A2u) {
                                    zA1V14 = c115585c8.A2t;
                                } else {
                                    zA1V14 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36311624950877695L);
                                    c115585c8.A2t = zA1V14;
                                    c115585c8.A2u = true;
                                }
                                if (zA1V14) {
                                    String strA00 = AbstractC18990nK.A00(atomicReference3.get());
                                    InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference3);
                                    strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe(", GrootPlayer [%s], HeroPlayer [%s] was released for rebind.", strA00, interfaceC22337AjyA0v != null ? interfaceC22337AjyA0v.ArT() : null);
                                    zA1V = false;
                                    if (c115585c8.A0l) {
                                        i6 = c115585c8.A0k;
                                    } else {
                                        boolean zA1V16 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995030374703L);
                                        c115585c8.A0k = zA1V16;
                                        c115585c8.A0l = true;
                                        i6 = zA1V16;
                                    }
                                    A0g(false, AnonymousClass001.A1N(i6));
                                } else if (B6L().A00()) {
                                    C188978vO c188978vO = this.A16;
                                    C24750yX.A0B(c6j9.A01);
                                    String strA16 = AbstractC165627oS.A16(this);
                                    String strA17 = AbstractC165627oS.A17(atomicReference3);
                                    String strA172 = A17();
                                    String strValueOf = String.valueOf(BNI());
                                    if (AbstractC131976Ja.A00()) {
                                        C188978vO.A00(c188978vO, "fbgroot_doubleBindWhilePlaying", strA16, strA17, strA172).annotate(TraceFieldType.VideoId, strValueOf).report();
                                    }
                                }
                                this.A1D.A00(AbstractC10760Rg.A0Z(strLocaleSafe, strLocaleSafe2));
                                C02M.A00(-1164468350);
                            } catch (Throwable th) {
                                th = th;
                                i2 = 138350041;
                                C02M.A00(i2);
                                throw th;
                            }
                        }
                        if (HVB.A04(c6j9)) {
                            z2 = false;
                            if (!C18N.A1X(this.A13, 36314292085465342L)) {
                            }
                            AtomicReference atomicReference4 = this.A28;
                            atomicReference4.get();
                            AnonymousClass890 anonymousClass890 = this.A09;
                            anonymousClass890.A06 = z2;
                            anonymousClass890.A03 = true;
                            this.A27.set(c6j9);
                            atomicReference = this.A0Y;
                            if (((C6I3) atomicReference.get()) != null) {
                                AnonymousClass897 anonymousClass897 = this.A1D;
                                C24750yX.A0G(playerOrigin, 2);
                                anonymousClass897.A01 = c6j9;
                                anonymousClass897.A00 = playerOrigin;
                            }
                            this.A26.set(c6j9);
                            this.A1r.set(1);
                            this.A1f.set(false);
                            if (this.A1d.get()) {
                                if (videoPlayerParams.A1c && this.A14.A0b) {
                                    C115545c3 c115545c3 = this.A19;
                                    C6JJ c6jj = this.A18;
                                    c53896QiC = new C53896QiC();
                                    c53896QiC.A00 = 0L;
                                    c53896QiC.A02 = videoPlayerParams;
                                    c53896QiC.A03 = c115545c3;
                                    c53896QiC.A01 = c6jj;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c53896QiC = null;
                                }
                                Context context = this.A0o;
                                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                                try {
                                    C02M.A05("FbGrootPlayerImpl.createFbGrootLoggingImpl", -1882991488);
                                    C115545c3 c115545c32 = this.A19;
                                    C143506nH c143506nH = this.A2N;
                                    C52R c52r = this.A17;
                                    InterfaceC51007OiR interfaceC51007OiR = this.A2W;
                                    HeroPlayerSetting heroPlayerSetting = this.A1O;
                                    boolean z6 = heroPlayerSetting.enableDebugLogs;
                                    boolean zBooleanValue = BNW().booleanValue();
                                    boolean zBooleanValue2 = BNX().booleanValue();
                                    C0Js c0Js = this.A2G;
                                    C103434sb c103434sb = this.A14;
                                    C50977Ohx c50977Ohx = new C50977Ohx(fbUserSessionA0M, c0Js, this.A2I, c103434sb, c52r, videoPlayerParams, c115545c32, c143506nH, c53896QiC, this, interfaceC51007OiR, heroPlayerSetting, this.A1Q, z6, zBooleanValue, zBooleanValue2);
                                    C02M.A00(-46717105);
                                    if (C18N.A1X(this.A13, 36314292086055169L)) {
                                        c6j9.A02("GraphQLStoryProps");
                                        C56522SCd c56522SCd = (C56522SCd) c6j9.A02(AbstractC93724aA.A00(709));
                                        if (c56522SCd != null) {
                                            immutableListA0N = c56522SCd.A0N(-1087806254, C56523SCf.class, 162951166);
                                            c56523SCf = (C56523SCf) c56522SCd.A0M(C56523SCf.class, -168910330, 162951166);
                                            c56523SCf2 = (C56523SCf) c56522SCd.A0M(C56523SCf.class, 559446729, 162951166);
                                        } else {
                                            immutableListA0N = null;
                                            c56523SCf = null;
                                            c56523SCf2 = null;
                                        }
                                        JSONArray jSONArray = new JSONArray();
                                        if (c56523SCf2 != null) {
                                            jSONArray.put(C50977Ohx.A04(c56523SCf2));
                                        }
                                        if (immutableListA0N != null && !immutableListA0N.isEmpty()) {
                                            Iterator<E> it = immutableListA0N.iterator();
                                            while (it.hasNext()) {
                                                jSONArray.put(C50977Ohx.A04((C56523SCf) it.next()));
                                            }
                                        }
                                        if (c56523SCf != null) {
                                            jSONArray.put(C50977Ohx.A04(c56523SCf));
                                        }
                                        c50977Ohx.A0C = jSONArray.toString();
                                    }
                                    PlayerOrigin playerOrigin3 = (PlayerOrigin) AbstractC165617oR.A0p(atomicReference2);
                                    C24750yX.A0G(playerOrigin3, 0);
                                    c50977Ohx.A17 = playerOrigin3;
                                    A0Q((PlayerOrigin) AbstractC165617oR.A0p(atomicReference2));
                                    C6I3 c6i3 = (C6I3) atomicReference.get();
                                    if (c6i3 != null) {
                                        c50977Ohx.A0C(c6i3);
                                    }
                                    c50977Ohx.A15 = (EnumC105054wK) this.A0X.get();
                                    C6I4 c6i4 = (C6I4) this.A0V.get();
                                    if (c6i4 != null) {
                                        c50977Ohx.A12 = c6i4;
                                    }
                                    c50977Ohx.A11 = videoPlayerParams.A0L;
                                    c50977Ohx.A1B = this.A0O;
                                    c50977Ohx.A1C = this.A0P;
                                    if (heroPlayerSetting.enableFrameBasedLogging && (z4 || (!videoPlayerParams.A1a && (i5 = videoPlayerParams.A0O) > 0 && i5 < 300000))) {
                                        z5 = true;
                                    }
                                    c50977Ohx.A0D = z5;
                                    if (c115585c8.A30) {
                                        zA1V2 = c115585c8.A2z;
                                    } else {
                                        zA1V2 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413143414352L);
                                        c115585c8.A2z = zA1V2;
                                        c115585c8.A30 = true;
                                    }
                                    anonymousClass890.A04 = zA1V2;
                                    if (c115585c8.A3N) {
                                        zA1V3 = c115585c8.A3M;
                                    } else {
                                        zA1V3 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995026573591L);
                                        c115585c8.A3M = zA1V3;
                                        c115585c8.A3N = true;
                                    }
                                    anonymousClass890.A05 = zA1V3;
                                    if (c115585c8.A2b) {
                                        zA1V4 = c115585c8.A2a;
                                    } else {
                                        zA1V4 = C18N.A1V(C1DO.A09, c115585c8.A4q, 2342164422355928643L);
                                        c115585c8.A2a = zA1V4;
                                        c115585c8.A2b = true;
                                    }
                                    if (c115585c8.A4H) {
                                        zA1V5 = c115585c8.A4G;
                                    } else {
                                        zA1V5 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36321413142300228L);
                                        c115585c8.A4G = zA1V5;
                                        c115585c8.A4H = true;
                                    }
                                    if (c115585c8.A2R) {
                                        zA1V6 = c115585c8.A2Q;
                                    } else {
                                        zA1V6 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995022182653L);
                                        c115585c8.A2Q = zA1V6;
                                        c115585c8.A2R = true;
                                    }
                                    if (c115585c8.A2N) {
                                        zA1V7 = c115585c8.A2M;
                                    } else {
                                        zA1V7 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995023624450L);
                                        c115585c8.A2M = zA1V7;
                                        c115585c8.A2N = true;
                                    }
                                    if (c115585c8.A2B) {
                                        zA1V8 = c115585c8.A2A;
                                    } else {
                                        zA1V8 = C18N.A1V(C1DO.A09, c115585c8.A4q, 2342156004240988440L);
                                        c115585c8.A2A = zA1V8;
                                        c115585c8.A2B = true;
                                    }
                                    if (c115585c8.A3C) {
                                        zA1V9 = c115585c8.A3B;
                                    } else {
                                        zA1V9 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995035552108L);
                                        c115585c8.A3B = zA1V9;
                                        c115585c8.A3C = true;
                                    }
                                    try {
                                        if (AbstractC189068vX.A01.A00(c115585c8, B6N(), playerOrigin, c6j9)) {
                                            z3 = false;
                                        } else {
                                            z3 = this.A2d.get();
                                            if (!z3) {
                                            }
                                            C50968Oho c50968Oho = new C50968Oho(true);
                                            c50968Oho.A0A = zA1V4;
                                            c50968Oho.A0Q = zA1V;
                                            c50968Oho.A0O = zA1V6;
                                            c50968Oho.A0N = zA1V7;
                                            c50968Oho.A0E = videoPlayerParams.A2G;
                                            c50968Oho.A0V = zA1V8;
                                            c50968Oho.A0T = zA1V9;
                                            this.A0J = c50968Oho;
                                            C02M.A05("FbGrootPlayer.createGrootSurfaceController", -783476878);
                                            InterfaceC56095Rvk interfaceC56095RvkA07 = !z3 ? A07(videoPlayerParams, c50968Oho) : A06(videoPlayerParams, c50968Oho);
                                            C02M.A00(190269549);
                                            C115445br c115445br = heroPlayerSetting.gen;
                                            Long lA0l = (c115445br == null && c115445br.use_groot_player_id_as_player_instance_id) ? C18N.A0l(hashCode()) : null;
                                            if (c115585c8.A1U) {
                                                zA1V10 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36322632912162004L);
                                                c115585c8.A1T = zA1V10;
                                                c115585c8.A1U = true;
                                            } else {
                                                zA1V10 = c115585c8.A1T;
                                            }
                                            anonymousClass890.A00 = zA1V10;
                                            if (c115585c8.A1G) {
                                                zA1V11 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36322632912424151L);
                                                c115585c8.A1F = zA1V11;
                                                c115585c8.A1G = true;
                                            } else {
                                                zA1V11 = c115585c8.A1F;
                                            }
                                            anonymousClass890.A01 = zA1V11;
                                            if (c115585c8.A1i) {
                                                zA1V12 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36322632912489688L);
                                                c115585c8.A1h = zA1V12;
                                                c115585c8.A1i = true;
                                            } else {
                                                zA1V12 = c115585c8.A1h;
                                            }
                                            anonymousClass890.A02 = zA1V12;
                                            if (zA1V5) {
                                                try {
                                                    C02M.A05("FbGrootPlayer.createGrootPlayerImpl", -1787791858);
                                                    Looper looper = this.A2D;
                                                    InterfaceC56030Ruc interfaceC56030Ruc = this.A2Q;
                                                    AnonymousClass894 anonymousClass894 = this.A0A;
                                                    Handler handler = this.A0p;
                                                    C82513sD c82513sD = this.A2E;
                                                    InterfaceC55813Rq9 interfaceC55813Rq9 = this.A2P;
                                                    C6JO c6jo = this.A2K;
                                                    S0P s0p = new S0P(new Handler(looper));
                                                    C6JN c6jn = this.A2X;
                                                    c6jz = this.A0B;
                                                    c50905Ogl = new C50905Ogl(context, handler, looper, c82513sD, anonymousClass894, C189118vc.A00, anonymousClass890, interfaceC55813Rq9, c50977Ohx, c50977Ohx, interfaceC56030Ruc, s0p, c6jz, c6jo, interfaceC51007OiR, c6jn, heroPlayerSetting, interfaceC56095RvkA07, lA0l);
                                                    i3 = 1631789520;
                                                    C02M.A00(i3);
                                                    if (c103434sb.A0g) {
                                                        this.A0h = HVB.A01(c6j9);
                                                        C02M.A05("FbGrootPlayer.createVideoPlaybackSurveyController", -1020337964);
                                                        Object obj = this.A2H.get();
                                                        C24750yX.A0C(obj);
                                                        C21L c21l = (C21L) obj;
                                                        boolean zAreEqual = C24750yX.areEqual(EnumC131616Hn.A26.toString(), playerOrigin.A00);
                                                        C24750yX.A0J(c21l, atomicReference3);
                                                        AH2 ah2 = new AH2();
                                                        ah2.A03 = context;
                                                        ah2.A05 = c21l;
                                                        ah2.A08 = atomicReference3;
                                                        ah2.A06 = c103434sb;
                                                        ah2.A0B = zAreEqual;
                                                        ah2.A07 = str;
                                                        ah2.A04 = C273318u.A01(context, 65552);
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        C02M.A00(-1838005096);
                                                        this.A0j = ah2;
                                                        c50905Ogl.A66(ah2);
                                                    }
                                                    c115415bo = heroPlayerSetting.loggerSDKConfig;
                                                    C02M.A05("FbGrootPlayer.maybeConfigureSnaplLoggerSDK", 416079561);
                                                    if (c115415bo != null) {
                                                    }
                                                    C02M.A00(-319452290);
                                                    atomicReference3.set(c50905Ogl);
                                                    this.A1x.set(c50977Ohx);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    i2 = 1946665715;
                                                    C02M.A00(i2);
                                                    throw th;
                                                }
                                            } else {
                                                try {
                                                    C02M.A05("FbGrootPlayer.createGrootPlayerImpl", 1296493006);
                                                    Looper looper2 = this.A2D;
                                                    InterfaceC56030Ruc interfaceC56030Ruc2 = this.A2Q;
                                                    C24750yX.A0G(interfaceC56030Ruc2, 0);
                                                    InterfaceC56079RvU interfaceC56079RvU = this.A0A;
                                                    Handler handler2 = this.A0p;
                                                    C24750yX.A0G(handler2, 0);
                                                    C82513sD c82513sD2 = this.A2E;
                                                    InterfaceC55813Rq9 interfaceC55813Rq92 = this.A2P;
                                                    C24750yX.A0G(interfaceC55813Rq92, 0);
                                                    C6JO c6jo2 = this.A2K;
                                                    S0P s0p2 = new S0P(new Handler(looper2));
                                                    C6JN c6jn2 = this.A2X;
                                                    c6jz = this.A0B;
                                                    if (interfaceC56079RvU == null) {
                                                        interfaceC56079RvU = InterfaceC56079RvU.A01;
                                                    }
                                                    c50905Ogl = new C50905Ogl(context, handler2, looper2, c82513sD2, interfaceC56079RvU, C189118vc.A00, anonymousClass890, interfaceC55813Rq92, c50977Ohx, c50977Ohx, interfaceC56030Ruc2, s0p2, c6jz, c6jo2, interfaceC51007OiR, c6jn2, heroPlayerSetting, interfaceC56095RvkA07, lA0l);
                                                    i3 = -1998502712;
                                                    C02M.A00(i3);
                                                    if (c103434sb.A0g && (str = videoPlayerParams.A0u) != null) {
                                                        this.A0h = HVB.A01(c6j9);
                                                        try {
                                                            C02M.A05("FbGrootPlayer.createVideoPlaybackSurveyController", -1020337964);
                                                            Object obj2 = this.A2H.get();
                                                            C24750yX.A0C(obj2);
                                                            C21L c21l2 = (C21L) obj2;
                                                            boolean zAreEqual2 = C24750yX.areEqual(EnumC131616Hn.A26.toString(), playerOrigin.A00);
                                                            C24750yX.A0J(c21l2, atomicReference3);
                                                            AH2 ah22 = new AH2();
                                                            ah22.A03 = context;
                                                            ah22.A05 = c21l2;
                                                            ah22.A08 = atomicReference3;
                                                            ah22.A06 = c103434sb;
                                                            ah22.A0B = zAreEqual2;
                                                            ah22.A07 = str;
                                                            ah22.A04 = C273318u.A01(context, 65552);
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            C02M.A00(-1838005096);
                                                            this.A0j = ah22;
                                                            c50905Ogl.A66(ah22);
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            i2 = -518617133;
                                                            C02M.A00(i2);
                                                            throw th;
                                                        }
                                                    }
                                                    c115415bo = heroPlayerSetting.loggerSDKConfig;
                                                    C02M.A05("FbGrootPlayer.maybeConfigureSnaplLoggerSDK", 416079561);
                                                    try {
                                                        if (c115415bo != null) {
                                                            try {
                                                                C02M.A05("FbGrootPlayer.createLoggerSDKPlayerListener", 137268000);
                                                                C50914Ogu c50914Ogu = new C50914Ogu(this.A0q, new C50935OhH(this.A1T), c50905Ogl, this.A1F, new C50992OiC(c52r.A0F), c115415bo, (InterfaceC90244Iz) this.A0w.get());
                                                                C02M.A00(-1971554043);
                                                                c50905Ogl.A66(c50914Ogu);
                                                                c50905Ogl.D4m(c50914Ogu);
                                                                long jA00 = C7AL.A00(videoPlayerParams.A0u, c115585c8.A0E());
                                                                try {
                                                                    C02M.A05("FbGrootPlayer.initVideoPlayerSessionLogger", 2123544167);
                                                                    c50914Ogu.A0L(null, this.A0C, jA00, A0m(this));
                                                                    C02M.A00(669560385);
                                                                    if (c6jz != null) {
                                                                        c6jz.A00 = c50914Ogu;
                                                                        c50914Ogu.A03 = c6jz.A01;
                                                                    }
                                                                    if (C18N.A1X(C103434sb.A01(c103434sb), 36323131131056079L) && (c55592e6 = (C55592e6) this.A0v.get()) != null) {
                                                                        c55592e6.A0D(this.A1G);
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    i4 = 2075874512;
                                                                    C02M.A00(i4);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                i4 = 1879274533;
                                                            }
                                                        }
                                                        C02M.A00(-319452290);
                                                        atomicReference3.set(c50905Ogl);
                                                        this.A1x.set(c50977Ohx);
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        i2 = -1853220891;
                                                        C02M.A00(i2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    i2 = 1259879813;
                                                    C02M.A00(i2);
                                                    throw th;
                                                }
                                            }
                                        }
                                        C02M.A05("FbGrootPlayer.createGrootSurfaceController", -783476878);
                                        if (!z3) {
                                        }
                                        C02M.A00(190269549);
                                        C115445br c115445br2 = heroPlayerSetting.gen;
                                        if (c115445br2 == null) {
                                        }
                                        if (c115585c8.A1U) {
                                        }
                                        anonymousClass890.A00 = zA1V10;
                                        if (c115585c8.A1G) {
                                        }
                                        anonymousClass890.A01 = zA1V11;
                                        if (c115585c8.A1i) {
                                        }
                                        anonymousClass890.A02 = zA1V12;
                                        if (zA1V5) {
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        i2 = 1451702389;
                                    }
                                    if (c115585c8.A0t) {
                                        zA1V13 = c115585c8.A0s;
                                    } else {
                                        zA1V13 = C18N.A1V(C1DO.A09, c115585c8.A4q, 36314292086644998L);
                                        c115585c8.A0s = zA1V13;
                                        c115585c8.A0t = true;
                                    }
                                    if (zA1V13) {
                                        atomicReference4.get();
                                        anonymousClass890.A06 = false;
                                    }
                                    C50968Oho c50968Oho2 = new C50968Oho(true);
                                    c50968Oho2.A0A = zA1V4;
                                    c50968Oho2.A0Q = zA1V;
                                    c50968Oho2.A0O = zA1V6;
                                    c50968Oho2.A0N = zA1V7;
                                    c50968Oho2.A0E = videoPlayerParams.A2G;
                                    c50968Oho2.A0V = zA1V8;
                                    c50968Oho2.A0T = zA1V9;
                                    this.A0J = c50968Oho2;
                                } catch (Throwable th9) {
                                    th = th9;
                                    i2 = -1946233854;
                                }
                            } else {
                                InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) atomicReference3.get();
                                String strA002 = EnumC51000OiK.A0u.reliabilityLabel.A00();
                                C24750yX.A0C(strA002);
                                if (interfaceC22337Ajy == null) {
                                    this.A1Q.A05(strA002, "null GrootPlayer when attempting Live failover", BNI());
                                    i = 908031982;
                                }
                            }
                            C132016Je c132016JeA05 = A05(videoPlayerParams);
                            this.A0F = c132016JeA05;
                            C24750yX.A0B(c132016JeA05.A0R);
                            this.A25.set(new C188798v6(videoPlayerParams.A0O));
                            C02M.A00(781699695);
                            return true;
                        }
                        z2 = true;
                        AtomicReference atomicReference42 = this.A28;
                        atomicReference42.get();
                        AnonymousClass890 anonymousClass8902 = this.A09;
                        anonymousClass8902.A06 = z2;
                        anonymousClass8902.A03 = true;
                        this.A27.set(c6j9);
                        atomicReference = this.A0Y;
                        if (((C6I3) atomicReference.get()) != null) {
                        }
                        this.A26.set(c6j9);
                        this.A1r.set(1);
                        this.A1f.set(false);
                        if (this.A1d.get()) {
                        }
                        C132016Je c132016JeA052 = A05(videoPlayerParams);
                        this.A0F = c132016JeA052;
                        C24750yX.A0B(c132016JeA052.A0R);
                        this.A25.set(new C188798v6(videoPlayerParams.A0O));
                        C02M.A00(781699695);
                        return true;
                    }
                    this.A1D.A00("Mitigating double bind for live");
                    i = 397695089;
                }
            }
            C02M.A00(i);
            return false;
        } catch (Throwable th10) {
            C02M.A00(1197238939);
            throw th10;
        }
    }

    public float A0w() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return 0.0f;
        }
        return interfaceC22337AjyA0a.BOO();
    }

    public final float A0x() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a != null) {
            return interfaceC22337AjyA0a.B66();
        }
        return 1.0f;
    }

    public final int A0y() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return 0;
        }
        List list = this.A0S;
        if (list == null || list.isEmpty()) {
            return interfaceC22337AjyA0a.AWn();
        }
        return Math.max(0, (int) (A01(this.A0S, interfaceC22337AjyA0a.AWm()) - interfaceC22337AjyA0a.AwV()));
    }

    public final int A0z() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return 0;
        }
        return interfaceC22337AjyA0a.AWm();
    }

    public final int A10() {
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(this);
        if (c50977OhxA0Z != null) {
            return c50977OhxA0Z.A00;
        }
        return 0;
    }

    public final int A11() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return 0;
        }
        return (int) (A01(this.A0S, interfaceC22337AjyA0a.AwS()) - interfaceC22337AjyA0a.AwV());
    }

    public final int A12() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return 0;
        }
        return interfaceC22337AjyA0a.BN6();
    }

    public final long A13() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a != null) {
            return interfaceC22337AjyA0a.B6I();
        }
        return 0L;
    }

    public final C6IC A14() {
        C167227rv c167227rvA03 = A03(this);
        if (c167227rvA03 != null) {
            return c167227rvA03.A07();
        }
        return null;
    }

    public final Long A15() {
        Long l;
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null || (l = this.A0M) == null) {
            return null;
        }
        long jB64 = interfaceC22337AjyA0a.B64() + l.longValue();
        Long lAwX = interfaceC22337AjyA0a.AwX();
        Long lAwW = interfaceC22337AjyA0a.AwW();
        long jA0z = A0z();
        if (lAwX == null || lAwW == null) {
            return null;
        }
        return Long.valueOf((jB64 - lAwX.longValue()) - (jA0z - lAwW.longValue()));
    }

    public final String A16() {
        String str;
        C6JT c6jt = this.A0i;
        if (c6jt == null) {
            return null;
        }
        synchronized (c6jt) {
            str = c6jt.A00;
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public final String A17() {
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
        return interfaceC22337Ajy != null ? interfaceC22337Ajy.ArT() : "nullHeroPlayer";
    }

    public final String A18() {
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
        if (interfaceC22337Ajy == null) {
            return "nullGrootPlayer";
        }
        if (interfaceC22337Ajy.B6O() == null) {
            return "nullPlayerView";
        }
        ViewGroup viewGroup = this.A04;
        return viewGroup == null ? "nullPlayerContainer" : interfaceC22337Ajy.Ba4(viewGroup) ? "PlayerViewIncorrectlyAttached" : "Valid";
    }

    public final String A19() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return null;
        }
        return interfaceC22337AjyA0a.BDO();
    }

    public final String A1A() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        return interfaceC22337AjyA0a != null ? interfaceC22337AjyA0a.BHL() : XplatRemoteAsset.UNKNOWN;
    }

    public final List A1B() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a != null) {
            return interfaceC22337AjyA0a.AZ1();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1C() {
        String strName;
        View viewB6O;
        C02M.A05("FbGrootPlayer.updateVideoSpec", -2038023814);
        try {
            if (this.A2C && this.A08 != null) {
                C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(this);
                if (c188798v6A0Y != null) {
                    C89L c89l = this.A08;
                    if (c89l != null) {
                        c89l.Cdu(AbstractC36434HSp.A00(91), StringFormatUtil.formatStrLocaleSafe("%s; %s=%s", "", "Protected Content", c188798v6A0Y.A0C ? "Yes" : "No"));
                    }
                    C89L c89l2 = this.A08;
                    if (c89l2 != null) {
                        c89l2.Cdu("Mime", C24750yX.A03(AnonymousClass001.A0k()));
                    }
                    C89L c89l3 = this.A08;
                    if (c89l3 != null) {
                        c89l3.Cdu(AbstractC36434HSp.A00(86), c188798v6A0Y.A08);
                    }
                    C89L c89l4 = this.A08;
                    if (c89l4 != null) {
                        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
                        if (interfaceC22337AjyA0a != null) {
                            ((MobileConfigUnsafeContext) this.A13).Ac4(36314292093460819L);
                            String str = interfaceC22337AjyA0a.Bah() ? "Y" : "N";
                            c89l4.Cdu("sr", str);
                        }
                    }
                    C89L c89l5 = this.A08;
                    if (c89l5 != null) {
                        c89l5.Cdu("MCM", c188798v6A0Y.A0B ? "Yes" : "No");
                    }
                    C89L c89l6 = this.A08;
                    if (c89l6 != null) {
                        c89l6.Cdu("VideoCodecChanged", c188798v6A0Y.A0D ? "Yes" : "No");
                    }
                    C89L c89l7 = this.A08;
                    if (c89l7 != null) {
                        c89l7.Cdu(AbstractC36434HSp.A00(85), "");
                    }
                    C89L c89l8 = this.A08;
                    if (c89l8 != null) {
                        c89l8.Cdu("Format", c188798v6A0Y.A03 == null ? StrictModeDI.empty : AbstractC10760Rg.A0Z(A0B(c188798v6A0Y, this), c188798v6A0Y.A03));
                    }
                    EnumC51013OiX enumC51013OiX = c188798v6A0Y.A02;
                    if (enumC51013OiX.isSpatial) {
                        C89L c89l9 = this.A08;
                        if (c89l9 != null) {
                            c89l9.Cdu("Audio Channel Layout", enumC51013OiX.toString());
                        }
                    } else {
                        C89L c89l10 = this.A08;
                        if (c89l10 != null) {
                            c89l10.Cdu("Audio Channel Layout", "");
                        }
                    }
                }
                InterfaceC22337Ajy interfaceC22337AjyA0a2 = AbstractC165617oR.A0a(this);
                if (interfaceC22337AjyA0a2 != null && (viewB6O = interfaceC22337AjyA0a2.B6O()) != null) {
                    String strA0A = A0A();
                    C89L c89l11 = this.A08;
                    if (c89l11 != null) {
                        c89l11.Cdu("Video view type", AbstractC10760Rg.A0c(strA0A, AbstractC165617oR.A0v(viewB6O), '[', ']'));
                    }
                    if (c188798v6A0Y != null) {
                        C89L c89l12 = this.A08;
                        if (c89l12 != null) {
                            c89l12.Cdu("mos", A0E(this, c188798v6A0Y.A07, c188798v6A0Y.A04));
                        }
                        C89L c89l13 = this.A08;
                        if (c89l13 != null) {
                            c89l13.Cdu("csvqm", A0D(this, c188798v6A0Y.A06));
                        }
                        C89L c89l14 = this.A08;
                        if (c89l14 != null) {
                            c89l14.Cdu("uuMos", A0D(this, c188798v6A0Y.A09));
                        }
                        C89L c89l15 = this.A08;
                        if (c89l15 != null) {
                            c89l15.Cdu("uumos_cs", String.valueOf(A09(this)));
                        }
                    }
                }
                C89L c89l16 = this.A08;
                if (c89l16 != null) {
                    EnumC1736588z enumC1736588z = (EnumC1736588z) this.A23.get();
                    if (enumC1736588z == null || (strName = enumC1736588z.name()) == null) {
                        strName = "NOT_IN_REUSE";
                    }
                    c89l16.Cdu("PlayerReuseState", strName);
                }
            }
            C02M.A00(-671365100);
        } catch (Throwable th) {
            C02M.A00(2047556209);
            throw th;
        }
    }

    public void A1D(int i) {
        InterfaceC22337Ajy interfaceC22337AjyA0a;
        if (i < 0 || (interfaceC22337AjyA0a = AbstractC165617oR.A0a(this)) == null) {
            return;
        }
        if (i <= 0 || Ahp() <= 0 || Math.abs(i - Ahp()) >= 200 || B6L() != C6IX.A06) {
            interfaceC22337AjyA0a.D3v(i);
            C6J9 c6j9A0d = AbstractC165617oR.A0d(this);
            if (c6j9A0d != null) {
                AbstractC93754aD.A14(this.A0o);
                this.A1E.A0J(c6j9A0d.A03.A0u, i);
            }
        }
    }

    public void A1E(C6I4 c6i4, C6I3 c6i3, EnumC105054wK enumC105054wK, PlayerOrigin playerOrigin, C82N c82n, C89L c89l, C6J9 c6j9, boolean z, boolean z2, boolean z3) {
        C18O.A1N(playerOrigin, 1, c6i4);
        A0L(c6i4, c6i3, enumC105054wK, playerOrigin, this, c82n, c89l, c6j9, z, z2, z3, false);
    }

    public final void A1F(C6I3 c6i3) {
        this.A0Y.set(c6i3);
        C50977Ohx c50977Ohx = (C50977Ohx) this.A1x.get();
        if (c50977Ohx != null) {
            c50977Ohx.A0C(c6i3);
        }
        C1735388m c1735388m = this.A2S;
        String str = c6i3.value;
        C24750yX.A0G(str, 0);
        String strA01 = C7AL.A01(str);
        C6Jh c6Jh = new C6Jh();
        c6Jh.A07("player_format", strA01);
        c1735388m.A01(c6Jh);
    }

    public void A1G(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        C02M.A05("FbGrootPlayer.release", -470219938);
        try {
            A1K(enumC105054wK, null);
            C02M.A00(804636844);
        } catch (Throwable th) {
            C02M.A00(219692475);
            throw th;
        }
    }

    public final void A1H(EnumC105054wK enumC105054wK) {
        VideoPlayerParams videoPlayerParamsBNR;
        AbstractC93754aD.A14(this.A0o);
        C52R c52r = this.A17;
        if (c52r.A0I) {
            c52r.A0F.markerEnd(44826627, System.identityHashCode(this), (short) 2);
        }
        if (this.A0Z) {
            this.A2L.A03(BNI());
        }
        String strBNI = BNI();
        if (strBNI != null && strBNI.length() != 0 && (videoPlayerParamsBNR = BNR()) != null && !videoPlayerParamsBNR.A1i) {
            C6JC c6jc = this.A2M;
            c6jc.A01(strBNI);
            if (this.A0Z) {
                c6jc.A00.A00.A03(strBNI);
            }
        }
        C188958vM c188958vM = this.A2Y;
        C6J9 c6j9BB3 = BB3();
        if (c6j9BB3 != null) {
            String strA03 = c6j9BB3.A03();
            if (strA03.length() != 0) {
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                if (!C188958vM.A00(fbUserSessionA06, c188958vM, c6j9BB3)) {
                    HVB.A02(c6j9BB3);
                    HVB.A02(c6j9BB3);
                    return;
                }
                C201429hB c201429hB = c188958vM.A00;
                if (enumC105054wK != EnumC105054wK.A0K && c188958vM.A01 && c201429hB != null) {
                    C273418w.A0G(c188958vM.A05);
                    EnumC131616Hn enumC131616Hn = c201429hB.A00;
                    C0M4 c0m4 = c188958vM.A06.A00;
                    int i = ((C209099wo) c0m4.get()).A01;
                    int i2 = ((C209099wo) c0m4.get()).A00;
                    C24750yX.A0G(fbUserSessionA06, 0);
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "pmv_interruptions_events");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("event", "error");
                        c62112rgA0A.A7f("error_callsite", "Invalid View");
                        c62112rgA0A.A7f("error_message", "Played a video despite being in a restricted state.");
                        c62112rgA0A.A6X("consecutive_view_count", C18N.A0l(i2));
                        c62112rgA0A.A6X("non_consecutive_view_count", C18N.A0l(i));
                        c62112rgA0A.A7f("player_origin", C7VC.A00(enumC131616Hn));
                        c62112rgA0A.A7f(TraceFieldType.VideoId, strA03);
                        c62112rgA0A.Beo();
                    }
                }
                c188958vM.A01 = false;
                C273418w c273418w = c188958vM.A04;
                C273418w.A0G(c273418w);
                C1BN.A0A();
                if (C18N.A1X(C1CO.A08(), 2342155183882048018L)) {
                    C0M4 c0m42 = c188958vM.A07.A00;
                    ((C6JB) c0m42.get()).A03(strA03);
                    C201429hB c201429hB2 = c188958vM.A00;
                    if (c201429hB2 != null && !c201429hB2.A02) {
                        long jA00 = ((C6JB) c0m42.get()).A00(strA03);
                        C273418w.A0G(c273418w);
                        AbstractC93764aE.A0h();
                        if (jA00 > C18N.A0B(C1CO.A08(), 36593649645258397L)) {
                            C0M4 c0m43 = c188958vM.A06.A00;
                            C209099wo c209099wo = (C209099wo) c0m43.get();
                            EnumC131616Hn enumC131616Hn2 = c201429hB2.A00;
                            C24750yX.A0C(enumC131616Hn2);
                            EnumC131616Hn enumC131616Hn3 = c209099wo.A02;
                            if (enumC131616Hn3 != null && enumC131616Hn3 != enumC131616Hn2) {
                                c209099wo.A00(C0RG.A00);
                            }
                            c209099wo.A02 = enumC131616Hn2;
                            c209099wo.A01++;
                            c209099wo.A00++;
                            FbUserSession fbUserSessionA04 = C273418w.A04(c188958vM.A08);
                            C273418w.A0G(c188958vM.A05);
                            String str = c201429hB2.A01;
                            int i3 = ((C209099wo) c0m43.get()).A01;
                            int i4 = ((C209099wo) c0m43.get()).A00;
                            C24750yX.A0G(fbUserSessionA04, 0);
                            C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "pmv_interruptions_events");
                            if (c62112rgA0A2.isSampled()) {
                                c62112rgA0A2.A7f("event", "view");
                                c62112rgA0A2.A7f("player_origin", C7VC.A00(enumC131616Hn2));
                                c62112rgA0A2.A6X("non_consecutive_view_count", C18N.A0l(i3));
                                c62112rgA0A2.A6X("consecutive_view_count", C18N.A0l(i4));
                                c62112rgA0A2.A7f(TraceFieldType.VideoId, str);
                                c62112rgA0A2.Beo();
                            }
                            C201429hB c201429hB3 = new C201429hB();
                            c201429hB3.A02 = true;
                            c201429hB3.A00 = enumC131616Hn2;
                            C2N6.A07(str, "videoId");
                            c201429hB3.A01 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c188958vM.A00 = c201429hB3;
                            if (c188958vM.A02) {
                                c188958vM.A02 = false;
                            }
                        }
                    }
                }
                AbstractC165617oR.A19(c188958vM.A03, fbUserSessionA06, 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:367:0x009b A[Catch: all -> 0x02bd, TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0125 A[Catch: all -> 0x02bd, TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0145 A[Catch: all -> 0x02bd, TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0167 A[Catch: all -> 0x02bd, TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x021b A[Catch: all -> 0x02bd, TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0288 A[PHI: r3
      0x0288: PHI (r3v15 boolean) = (r3v12 boolean), (r3v13 boolean), (r3v11 boolean) binds: [B:468:0x029d, B:461:0x0286, B:457:0x0281] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x028a A[Catch: all -> 0x02bd, PHI: r3
      0x028a: PHI (r3v12 boolean) = (r3v11 boolean), (r3v13 boolean) binds: [B:459:0x0284, B:461:0x0286] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0293 A[Catch: all -> 0x02bd, TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:472:0x02a7 A[Catch: all -> 0x02bd, TryCatch #0 {all -> 0x02bd, blocks: (B:336:0x0018, B:338:0x001e, B:340:0x0022, B:343:0x0033, B:345:0x003f, B:348:0x0055, B:351:0x0061, B:353:0x0067, B:355:0x006b, B:356:0x006d, B:358:0x0071, B:363:0x0086, B:365:0x0093, B:370:0x00aa, B:372:0x00b2, B:373:0x00c3, B:375:0x00c7, B:381:0x00e3, B:382:0x00eb, B:384:0x00f1, B:386:0x00fd, B:388:0x0103, B:390:0x0109, B:392:0x010f, B:395:0x0117, B:377:0x00dc, B:376:0x00d9, B:346:0x0051, B:367:0x009b, B:403:0x015c, B:405:0x0167, B:407:0x016d, B:409:0x017a, B:412:0x0181, B:413:0x0184, B:415:0x0193, B:445:0x0229, B:447:0x0236, B:449:0x023c, B:450:0x023f, B:470:0x029f, B:472:0x02a7, B:463:0x028a, B:466:0x0293, B:453:0x0259, B:427:0x01ae, B:429:0x01bb, B:431:0x01c1, B:433:0x01de, B:434:0x01e0, B:436:0x01e4, B:437:0x01e6, B:439:0x01ed, B:441:0x01f9, B:442:0x021b, B:444:0x0226, B:400:0x0125, B:402:0x0145), top: B:481:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1I(EnumC105054wK enumC105054wK, float f) {
        boolean zA1V;
        boolean zA1V2;
        boolean zA1V3;
        C167327sI c167327sIA04;
        int i;
        VideoPlayerParams videoPlayerParams;
        ImmutableMap immutableMap;
        InterfaceC22337Ajy interfaceC22337Ajy;
        boolean zA0n;
        int i2;
        C24750yX.A0G(enumC105054wK, 1);
        C02M.A05("FbGrootPlayer.setVolume", -1872980753);
        if (f > 0.0f) {
            try {
                C6J9 c6j9BB3 = BB3();
                if (c6j9BB3 == null || (immutableMap = c6j9BB3.A04) == null || !C18O.A1Y(immutableMap.get("IsForceMute"), true)) {
                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A0o);
                    C115585c8 c115585c8 = this.A05;
                    if (c115585c8.A45) {
                        zA1V = c115585c8.A44;
                    } else {
                        zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312947765876909L);
                        c115585c8.A44 = zA1V;
                        c115585c8.A45 = true;
                    }
                    if (zA1V && HVB.A03(fbUserSessionA0M, BB3(), true)) {
                        i = -420410587;
                    } else {
                        C6J9 c6j9A0d = AbstractC165617oR.A0d(this);
                        if (((c6j9A0d == null || (videoPlayerParams = c6j9A0d.A03) == null) ? null : videoPlayerParams.A0b) == C6J3.VIDEO_ONLY && C18N.A1X(this.A13, 36312995031685438L)) {
                            i = 478231702;
                        } else if (!C18N.A1X(this.A13, 36312995033717077L) || B6N() == C6I3.A0F) {
                            C131276Fw c131276Fw = this.A1E;
                            C115585c8 c115585c82 = c131276Fw.A00;
                            if (c115585c82.A2w) {
                                zA1V2 = c115585c82.A2v;
                            } else {
                                zA1V2 = C18N.A1V(C1DO.A09, c115585c82.A4q, 36312995033586003L);
                                c115585c82.A2v = zA1V2;
                                c115585c82.A2w = true;
                            }
                            if (c115585c82.A2y) {
                                zA1V3 = c115585c82.A2x;
                            } else {
                                zA1V3 = C18N.A1V(C1DO.A09, c115585c82.A4q, 36312995033651540L);
                                c115585c82.A2x = zA1V3;
                                c115585c82.A2y = true;
                            }
                            if (zA1V2 || zA1V3) {
                                C4GG c4ggA0e = C18N.A0e(c131276Fw.A0B());
                                while (c4ggA0e.hasNext()) {
                                    C167227rv c167227rv = (C167227rv) c4ggA0e.next();
                                    C6IX c6ixA06 = c167227rv.A06();
                                    if (c6ixA06 == null || !c6ixA06.A00() || (c167327sIA04 = c167227rv.A04()) == null || c167327sIA04.equals(this) || c167327sIA04.BZT() || (!zA1V3 && !A0m(c167327sIA04))) {
                                    }
                                    i = 1551900357;
                                }
                            }
                            this.A00 = f;
                            interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
                            if (f > 0.0f || f >= 1.0f) {
                                AbstractC93754aD.A14(this.A0o);
                                C188978vO c188978vO = this.A16;
                                String strA16 = AbstractC165627oS.A16(this);
                                String strA00 = AbstractC18990nK.A00(interfaceC22337Ajy);
                                C24750yX.A0C(strA00);
                                String strA17 = A17();
                                String strValueOf = String.valueOf(f);
                                if (AbstractC131976Ja.A00()) {
                                    C188978vO.A00(c188978vO, "fbgroot_setVolume", strA16, strA00, strA17).annotate("setVolume", strValueOf).annotate("trigger_type", enumC105054wK.value).report();
                                }
                            }
                            Context context = this.A0o;
                            AbstractC93754aD.A14(context);
                            C4A5 c4a5A03 = C1CO.A03();
                            if (interfaceC22337Ajy == null) {
                                EnumC105054wK enumC105054wK2 = EnumC105054wK.A04;
                                if (f > 0.0f && C18N.A1X(this.A13, 36312995031882049L)) {
                                    EnumC105054wK enumC105054wKB5w = B5w();
                                    if (enumC105054wKB5w == null) {
                                        enumC105054wKB5w = enumC105054wK;
                                    }
                                    A0M(enumC105054wKB5w);
                                }
                                float fBOO = interfaceC22337Ajy.BOO();
                                interfaceC22337Ajy.D6m(enumC105054wK.value, f);
                                C6J9 c6j9A0d2 = AbstractC165617oR.A0d(this);
                                VideoPlayerParams videoPlayerParams2 = c6j9A0d2 != null ? c6j9A0d2.A03 : null;
                                if (f <= 1.0E-4f || fBOO > 1.0E-4f || videoPlayerParams2 == null) {
                                    if (f <= 1.0E-4f && fBOO > 1.0E-4f && videoPlayerParams2 != null) {
                                        if (C18N.A1X(this.A13, 36314292086120706L)) {
                                            C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(this);
                                            if (c50977OhxA0Z != null) {
                                                C115545c3 c115545c3 = c50977OhxA0Z.A0c;
                                                FbUserSession fbUserSession = c50977OhxA0Z.A0V;
                                                C77173i9 c77173i9 = c50977OhxA0Z.A18;
                                                C6I3 c6i3 = c50977OhxA0Z.A13;
                                                String str = enumC105054wK.value;
                                                int iAhp = c50977OhxA0Z.A0d.Ahp();
                                                String str2 = c50977OhxA0Z.A08.A0u;
                                                PlayerOrigin playerOrigin = c50977OhxA0Z.A17;
                                                VideoPlayerParams videoPlayerParams3 = c50977OhxA0Z.A08;
                                                C6PD c6pd = c50977OhxA0Z.A0A;
                                                String str3 = c6pd != null ? c6pd.f385id : null;
                                                C6PD c6pd2 = c50977OhxA0Z.A09;
                                                c115545c3.A0g(fbUserSession, c6i3, playerOrigin, videoPlayerParams3, c77173i9, str, str2, str3, c6pd2 != null ? c6pd2.f385id : null, iAhp);
                                                if (c50977OhxA0Z.A0f) {
                                                    c50977OhxA0Z.A0e.A00(EnumC96304fB.A0d, "muted");
                                                }
                                            }
                                        } else {
                                            FbUserSession fbUserSessionA0M2 = AbstractC93754aD.A0M(context);
                                            C115545c3 c115545c32 = this.A19;
                                            C77173i9 c77173i92 = videoPlayerParams2.A0d;
                                            C6I3 c6i3B6N = B6N();
                                            String str4 = enumC105054wK.value;
                                            int iAhp2 = interfaceC22337Ajy.Ahp();
                                            String str5 = videoPlayerParams2.A0u;
                                            PlayerOrigin playerOriginB6J = B6J();
                                            Set set = C115545c3.A1B;
                                            c115545c32.A0g(fbUserSessionA0M2, c6i3B6N, playerOriginB6J, videoPlayerParams2, c77173i92, str4, str5, null, null, iAhp2);
                                        }
                                    }
                                } else if (C18N.A1X(this.A13, 36314292086120706L)) {
                                    C50977Ohx c50977OhxA0Z2 = AbstractC165617oR.A0Z(this);
                                    if (c50977OhxA0Z2 != null) {
                                        c50977OhxA0Z2.A0D(enumC105054wK);
                                    }
                                } else {
                                    FbUserSession fbUserSessionA0M3 = AbstractC93754aD.A0M(context);
                                    C115545c3 c115545c33 = this.A19;
                                    C77173i9 c77173i93 = videoPlayerParams2.A0d;
                                    C6I3 c6i3B6N2 = B6N();
                                    String str6 = enumC105054wK.value;
                                    int iAhp3 = interfaceC22337Ajy.Ahp();
                                    String str7 = videoPlayerParams2.A0u;
                                    PlayerOrigin playerOriginB6J2 = B6J();
                                    Set set2 = C115545c3.A1B;
                                    c115545c33.A0h(fbUserSessionA0M3, c6i3B6N2, playerOriginB6J2, videoPlayerParams2, c77173i93, str6, str7, null, null, iAhp3);
                                }
                            } else if (C18N.A1X(c4a5A03, 72343973867366683L)) {
                                this.A0g = f;
                            }
                            C1735288l c1735288l = this.A1K;
                            float f2 = ((C105724xx) this.A0x.get()).A00;
                            zA0n = A0n(this);
                            String str8 = enumC105054wK.value;
                            boolean z = true;
                            if (zA0n) {
                                if (f > 0.0f) {
                                }
                                if (C24750yX.areEqual(str8, "autoplay_initiated")) {
                                    i2 = Integer.MIN_VALUE;
                                    if (C24750yX.areEqual(str8, "user_initiated")) {
                                        i2 = 2;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                if (c1735288l.A00.getAndSet(z) != z) {
                                }
                                i = 1434862723;
                            } else {
                                if (f <= 0.0f || f2 <= 0.0f) {
                                }
                                i2 = 2;
                                if (c1735288l.A00.getAndSet(z) != z) {
                                    c1735288l.A01(AbstractC165647oU.A0J(i2, z));
                                }
                                i = 1434862723;
                            }
                            z = false;
                            if (zA0n) {
                                if (C24750yX.areEqual(str8, "autoplay_initiated")) {
                                }
                                if (c1735288l.A00.getAndSet(z) != z) {
                                }
                                i = 1434862723;
                            } else {
                                i2 = 2;
                                if (c1735288l.A00.getAndSet(z) != z) {
                                }
                                i = 1434862723;
                            }
                        } else {
                            this.A00 = f;
                            interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
                            if (f > 0.0f) {
                                AbstractC93754aD.A14(this.A0o);
                                C188978vO c188978vO2 = this.A16;
                                String strA162 = AbstractC165627oS.A16(this);
                                String strA002 = AbstractC18990nK.A00(interfaceC22337Ajy);
                                C24750yX.A0C(strA002);
                                String strA172 = A17();
                                String strValueOf2 = String.valueOf(f);
                                if (AbstractC131976Ja.A00()) {
                                }
                                Context context2 = this.A0o;
                                AbstractC93754aD.A14(context2);
                                C4A5 c4a5A032 = C1CO.A03();
                                if (interfaceC22337Ajy == null) {
                                }
                                C1735288l c1735288l2 = this.A1K;
                                float f22 = ((C105724xx) this.A0x.get()).A00;
                                zA0n = A0n(this);
                                String str82 = enumC105054wK.value;
                                boolean z2 = true;
                                if (zA0n) {
                                }
                                z2 = false;
                                if (zA0n) {
                                }
                            }
                        }
                    }
                } else {
                    i = -1887727976;
                }
            } catch (Throwable th) {
                C02M.A00(-733026034);
                throw th;
            }
        }
        C02M.A00(i);
    }

    public final void A1J(EnumC105054wK enumC105054wK, int i) {
        C24750yX.A0G(enumC105054wK, 1);
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (videoPlayerParamsBNR == null || !videoPlayerParamsBNR.A1a || AnonymousClass001.A1U(AbstractC165617oR.A0p(this.A1t))) {
            A0O(enumC105054wK, this, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0082 A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #0 {all -> 0x008c, blocks: (B:59:0x0008, B:61:0x000e, B:63:0x0012, B:65:0x0023, B:66:0x002c, B:68:0x0030, B:70:0x003f, B:72:0x004a, B:73:0x005b, B:75:0x0066, B:76:0x0077, B:77:0x0082), top: B:83:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1K(EnumC105054wK enumC105054wK, String str) {
        C02M.A05("FbGrootPlayer.release", 1749310602);
        try {
            C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(this);
            if (c50977OhxA0Z != null && c50977OhxA0Z.A0f && C18N.A1X(AbstractC93744aC.A0L(c50977OhxA0Z.A0Y), 36324247819670971L)) {
                c50977OhxA0Z.A0e.A00(EnumC96304fB.A0a, ConstantsKt.CAMERA_ID_FRONT);
            }
            if (enumC105054wK == EnumC105054wK.A14) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A13;
                if (!mobileConfigUnsafeContext.Ac4(36312995032471878L)) {
                    A0P(enumC105054wK, this, str);
                } else if (mobileConfigUnsafeContext.Ac4(36312995032668489L)) {
                    ((ExecutorService) AbstractC272018e.A05(16419)).execute(new AUR(enumC105054wK, this, str));
                } else if (mobileConfigUnsafeContext.Ac4(36312995032734026L)) {
                    ((C4C8) AbstractC272018e.A05(16425)).Chn(new AUS(enumC105054wK, this, str));
                } else {
                    this.A0p.post(new AUT(enumC105054wK, this, str));
                }
            }
            C02M.A00(166114042);
        } catch (Throwable th) {
            C02M.A00(1757569479);
            throw th;
        }
    }

    public final void A1L(C89L c89l) {
        this.A08 = c89l;
        C209639xz c209639xz = this.A0H;
        if (c209639xz != null) {
            c209639xz.A08.set(c89l);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x012d A[Catch: all -> 0x0194, TRY_LEAVE, TryCatch #1 {all -> 0x0194, blocks: (B:180:0x009b, B:182:0x00b4, B:184:0x00ba, B:186:0x00c9, B:188:0x00cf, B:190:0x00d9, B:191:0x00db, B:193:0x00e8, B:195:0x00ee, B:197:0x00f4, B:199:0x00ff, B:201:0x010a, B:203:0x0119, B:207:0x012d, B:204:0x0123, B:206:0x0129), top: B:238:0x009b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1M(C6J9 c6j9) {
        int i;
        int i2;
        C131276Fw c131276Fw;
        C167227rv c167227rvA07;
        C167207rt c167207rt;
        C167227rv c167227rvA08;
        ViewGroup viewGroupA03;
        int height;
        C167227rv c167227rv;
        C02M.A05("FbGrootPlayer.bindVideoSources", -1089497793);
        try {
            String strA03 = c6j9.A03();
            PlayerOrigin playerOrigin = (PlayerOrigin) this.A22.get();
            C188978vO c188978vO = this.A16;
            String hexString = Integer.toHexString(hashCode());
            C24750yX.A0C(hexString);
            String strA00 = AbstractC18990nK.A00(this.A1z.get());
            C24750yX.A0C(strA00);
            String strA17 = A17();
            C186698qT c186698qT = new C186698qT(0, c6j9, this);
            C02M.A05("FbGrootPlayerLifecycleMarkerLogger.logBindVideoSources", -8350492);
            try {
                if (AbstractC131976Ja.A00()) {
                    EventBuilder eventBuilderAnnotate = C188978vO.A00(c188978vO, "fbgroot_bindVideoSources", hexString, strA00, strA17).annotate(TraceFieldType.VideoId, strA03);
                    Iterator itA12 = AnonymousClass001.A12((Map) c186698qT.invoke());
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        eventBuilderAnnotate.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                    }
                    eventBuilderAnnotate.report();
                    i2 = -1426912975;
                } else {
                    i2 = 744315597;
                }
                C02M.A00(i2);
                c131276Fw = this.A1E;
                if (playerOrigin == null) {
                    C24750yX.A0F(playerOrigin);
                }
                c167227rvA07 = c131276Fw.A07(playerOrigin, strA03);
                C24750yX.A0B(c6j9.A01);
                C24750yX.A0G(playerOrigin, 2);
                C02M.A05("VideoStateManager.activateFbGrootPlayer", -1299677884);
                try {
                    hashCode();
                    c167207rt = new C167207rt(playerOrigin, strA03);
                    c167227rvA08 = c131276Fw.A08(c167207rt);
                    c167227rvA08.A0A(this);
                    Pair pair = (Pair) c131276Fw.A0G.peekLast();
                    if (pair != null && (c167227rv = (C167227rv) pair.second) != null && C18N.A1X(C1CO.A03(), 72339885073894845L) && c167227rv.A0U == C0RG.A01 && C24750yX.areEqual(c167227rv.A04(), this)) {
                        c167227rv.A0J = c167207rt;
                    }
                    c131276Fw.A0M = new WeakReference(this);
                    viewGroupA03 = c167227rvA08.A03();
                } catch (Throwable th) {
                    th = th;
                    i = -745052873;
                }
            } catch (Throwable th2) {
                th = th2;
                i = 2080042856;
            }
            if (viewGroupA03 != null) {
                if (viewGroupA03.getVisibility() != 0 || viewGroupA03.getParent() == null) {
                    hashCode();
                } else {
                    Rect rect = new Rect();
                    if (viewGroupA03.getGlobalVisibleRect(rect) && (height = viewGroupA03.getHeight() * viewGroupA03.getWidth()) > 0 && rect.height() * rect.width() * 100 >= height * 90) {
                        c131276Fw.A0I.set(new C167207rt(playerOrigin, strA03));
                    }
                }
                C02M.A00(i);
                throw th;
            }
            c131276Fw.A0L = c167227rvA08;
            if (c131276Fw.A03) {
                C131276Fw.A02(c167207rt, c131276Fw);
            }
            C02M.A00(861407710);
            A0f(c6j9, true);
            C02M.A05("FbGrootPlayer.dispatchOnceBound", 1205085680);
            try {
                AnonymousClass061 anonymousClass061 = c167227rvA07.A06;
                List listA00 = anonymousClass061.A00();
                C24750yX.A0C(listA00);
                ArrayList arrayListA0v = AnonymousClass001.A0v(listA00);
                anonymousClass061.A01();
                synchronized (anonymousClass061) {
                    if (anonymousClass061.A00 > 0) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        anonymousClass061.A01 = arrayListA0t;
                        anonymousClass061.A02 = Collections.unmodifiableList(arrayListA0t);
                    } else {
                        anonymousClass061.A01.clear();
                    }
                }
                Iterator it = arrayListA0v.iterator();
                while (it.hasNext()) {
                    ((C4FJ) it.next()).ADG(this, c6j9);
                }
                C02M.A00(-902564121);
                C02M.A00(50381336);
            } catch (Throwable th3) {
                th = th3;
                i = 1929928319;
            }
        } catch (Throwable th4) {
            C02M.A00(-1714533258);
            throw th4;
        }
    }

    public void A1N(InterfaceC21895AcF interfaceC21895AcF) {
        this.A1S.add(interfaceC21895AcF);
        if (isPlaying()) {
            A0V(this);
        }
    }

    public final void A1O(Map map) {
        String strA0Z = AbstractC10760Rg.A0Z("End", "GrootPlayerId");
        Object obj = this.A1z.get();
        String strA0v = obj != null ? AbstractC165617oR.A0v(obj) : "nullGrootPlayer";
        C24750yX.A0C(strA0v);
        map.put(strA0Z, strA0v);
        map.put(AbstractC10760Rg.A0Z("End", "FbGrootPlayerId"), AbstractC165617oR.A0v(this));
    }

    public final void A1P(boolean z) {
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(this);
        if (c50977OhxA0Z != null) {
            c50977OhxA0Z.A1D = z;
        }
        AtomicReference atomicReference = this.A1t;
        atomicReference.set(Boolean.valueOf(z));
        if (A1T()) {
            boolean zA1U = AnonymousClass001.A1U(AbstractC165617oR.A0p(atomicReference));
            C89L c89l = this.A08;
            if (c89l != null) {
                c89l.CBq(zA1U);
            }
            A0G();
        }
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (!A0q(this, interfaceC22337AjyA0a, "Unable to grootPlayer.setLiveLatencyMode") || interfaceC22337AjyA0a == null) {
            return;
        }
        interfaceC22337AjyA0a.D0u(!z);
    }

    public boolean A1Q() {
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
        return (interfaceC22337Ajy == null || !interfaceC22337Ajy.Ba3() || interfaceC22337Ajy.Ba1()) ? false : true;
    }

    public boolean A1R() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        return interfaceC22337AjyA0a != null && interfaceC22337AjyA0a.Bbl();
    }

    public final boolean A1S() {
        boolean z;
        if (this.A05.A0F()) {
            AnonymousClass893 anonymousClass893 = this.A06;
            if (anonymousClass893 == null) {
                return false;
            }
            z = true;
            if (!anonymousClass893.A00.get()) {
                return false;
            }
        } else {
            AnonymousClass893 anonymousClass8932 = this.A06;
            z = false;
            if (anonymousClass8932 != null && anonymousClass8932.A01.get()) {
                return true;
            }
        }
        return z;
    }

    public final boolean A1T() {
        VideoPlayerParams videoPlayerParams;
        C6J9 c6j9BB3 = BB3();
        return (c6j9BB3 == null || (videoPlayerParams = c6j9BB3.A03) == null || !videoPlayerParams.A1a) ? false : true;
    }

    public final boolean A1U() {
        C02M.A05("FbGrootPlayer.isProtectedContent", 2024484146);
        try {
            InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
            boolean zBaK = interfaceC22337AjyA0a != null ? interfaceC22337AjyA0a.BaK() : false;
            C02M.A00(73021457);
            return zBaK;
        } catch (Throwable th) {
            C02M.A00(554355490);
            throw th;
        }
    }

    public final boolean A1V() {
        return this.A05.A08() ? this.A1o.get() && this.A1b.get() : this.A1b.get();
    }

    @Override // p000X.InterfaceC165417nv
    public C6I4 AeN() {
        C6I4 c6i4 = (C6I4) this.A0V.get();
        return c6i4 == null ? C6I4.A05 : c6i4;
    }

    @Override // p000X.InterfaceC44592KzC
    @NeverInline
    public int Ahp() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return 0;
        }
        return interfaceC22337AjyA0a.Ahp();
    }

    @Override // p000X.InterfaceC165417nv
    public String Akh() {
        C6JP c6jpBDK;
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null || (c6jpBDK = interfaceC22337AjyA0a.BDK()) == null) {
            return null;
        }
        return c6jpBDK.A0b;
    }

    @Override // p000X.InterfaceC165417nv
    public boolean AuT() {
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
        if (interfaceC22337Ajy == null) {
            return false;
        }
        return interfaceC22337Ajy.BYh();
    }

    @Override // p000X.InterfaceC55706Rn7
    public C115415bo Ax4() {
        return this.A1O.loggerSDKConfig;
    }

    @Override // p000X.InterfaceC165417nv
    public Integer Ayk() {
        ImmutableMap immutableMap;
        String str;
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (videoPlayerParamsBNR == null || (immutableMap = videoPlayerParamsBNR.A0e) == null || (str = (String) immutableMap.get("media_viewer_chaining_depth")) == null) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(str));
    }

    @Override // p000X.InterfaceC165417nv
    public String B32() {
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (videoPlayerParamsBNR != null) {
            return videoPlayerParamsBNR.A0p;
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC105054wK B3f() {
        EnumC105054wK enumC105054wK = (EnumC105054wK) this.A0X.get();
        return enumC105054wK == null ? EnumC105054wK.A2g : enumC105054wK;
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC105054wK B5w() {
        return (EnumC105054wK) this.A0l.get();
    }

    @Override // p000X.InterfaceC165417nv
    public float B65() {
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
        if (interfaceC22337Ajy == null) {
            return 1.0f;
        }
        return interfaceC22337Ajy.B65();
    }

    @Override // p000X.InterfaceC165417nv, p000X.InterfaceC44592KzC
    public PlayerOrigin B6J() {
        Object obj = this.A22.get();
        C24750yX.A0C(obj);
        return (PlayerOrigin) obj;
    }

    @Override // p000X.InterfaceC44592KzC
    public C6IX B6L() {
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
        return interfaceC22337Ajy == null ? C6IX.A0C : (this.A05.A0B() && interfaceC22337Ajy.Ba1()) ? C6IX.A04 : interfaceC22337Ajy.isPlaying() ? C6IX.A08 : interfaceC22337Ajy.Bbl() ? C6IX.A03 : C6IX.A06;
    }

    @Override // p000X.InterfaceC165417nv, p000X.InterfaceC44592KzC
    public C6I3 B6N() {
        C6I3 c6i3 = (C6I3) this.A0Y.get();
        return c6i3 == null ? C6I3.A0N : c6i3;
    }

    @Override // p000X.InterfaceC165417nv
    public C44877L9r B8z() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return (C44877L9r) AbstractC29061Hl.A06(C1BN.A06(interfaceC90234Iy), 132867);
    }

    @Override // p000X.L6S
    public C6J9 BB3() {
        return (C6J9) this.A27.get();
    }

    @Override // p000X.InterfaceC165417nv
    public int BG5() {
        C02M.A05("FbGrootPlayer.getStreamLatencyToggleState", 426379652);
        try {
            InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
            if (interfaceC22337Ajy == null) {
                C02M.A00(-1795236577);
                return 0;
            }
            int iBG4 = interfaceC22337Ajy.BG4();
            C02M.A00(-1163137005);
            return iBG4;
        } catch (Throwable th) {
            C02M.A00(2055245471);
            throw th;
        }
    }

    @Override // p000X.InterfaceC165417nv
    public String BIt() {
        ImmutableMap immutableMap;
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (videoPlayerParamsBNR == null || (immutableMap = videoPlayerParamsBNR.A0e) == null) {
            return null;
        }
        return (String) immutableMap.get("thread_id");
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC132026Jf BKy() {
        ImmutableMap immutableMap;
        String str;
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (videoPlayerParamsBNR == null || (immutableMap = videoPlayerParamsBNR.A0e) == null || (str = (String) immutableMap.get(TraceFieldType.TransportType)) == null) {
            return null;
        }
        return C7B8.A00(str);
    }

    @Override // p000X.InterfaceC44592KzC
    public int BND() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a == null) {
            return 0;
        }
        return interfaceC22337AjyA0a.Akm();
    }

    @Override // p000X.InterfaceC165437nx
    public InterfaceC164627mV BNF() {
        return this.A1Q;
    }

    @Override // p000X.InterfaceC165417nv, p000X.L6S, p000X.InterfaceC165437nx
    public String BNI() {
        C6J9 c6j9BB3 = BB3();
        if (c6j9BB3 != null) {
            return c6j9BB3.A03();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public String BNJ() {
        return (String) this.A24.get();
    }

    @Override // p000X.InterfaceC165417nv
    public VideoPlayerParams BNR() {
        C6J9 c6j9 = (C6J9) this.A27.get();
        if (c6j9 == null) {
            return null;
        }
        return c6j9.A03;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BNW() {
        return Boolean.valueOf(((MobileConfigUnsafeContext) this.A13).Ac4(36314292085137659L));
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BNX() {
        return Boolean.valueOf(((MobileConfigUnsafeContext) this.A13).Ac4(36314292085334268L));
    }

    @Override // p000X.InterfaceC165417nv
    public EnumC131996Jc BNi() {
        C131986Jb c131986Jb;
        C132016Je c132016Je = this.A0F;
        if (c132016Je == null || (c131986Jb = c132016Je.A0R) == null) {
            return null;
        }
        return c131986Jb.A08;
    }

    @Override // p000X.InterfaceC165437nx
    public View BNl() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        if (interfaceC22337AjyA0a != null) {
            return interfaceC22337AjyA0a.B6O();
        }
        return null;
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BZL() {
        ImmutableMap immutableMap;
        String str;
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (videoPlayerParamsBNR == null || (immutableMap = videoPlayerParamsBNR.A0e) == null || (str = (String) immutableMap.get("is_msg_self_sent")) == null) {
            return null;
        }
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override // p000X.InterfaceC165417nv
    public Boolean BZM() {
        ImmutableMap immutableMap;
        String str;
        VideoPlayerParams videoPlayerParamsBNR = BNR();
        if (videoPlayerParamsBNR == null || (immutableMap = videoPlayerParamsBNR.A0e) == null || (str = (String) immutableMap.get("is_msg_sent_by_device")) == null) {
            return null;
        }
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override // p000X.L6S
    @NeverInline
    public boolean BZT() {
        return A0w() == 0.0f;
    }

    @Override // p000X.InterfaceC165417nv
    public boolean Ba2() {
        return this.A1z.get() != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0017  */
    @Override // p000X.InterfaceC165417nv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean Bbf() {
        boolean z;
        InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) this.A1z.get();
        if (interfaceC22337Ajy == null || interfaceC22337Ajy.B6O() == null) {
            z = false;
        } else {
            z = true;
            if (interfaceC22337Ajy.BcQ()) {
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.L6T
    public void Cgd(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        C02M.A05("FbGrootPlayer.pause", 2030950209);
        try {
            C188978vO.A01(this.A16, AbstractC165627oS.A16(this), AbstractC165627oS.A17(this.A1z), A17(), "fbgroot_pause", A0F(enumC105054wK, this, A03(this)));
            C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(this);
            if (c50977OhxA0Z != null) {
                c50977OhxA0Z.A16 = enumC105054wK;
            }
            A0N(enumC105054wK, this);
            C02M.A00(555255740);
        } catch (Throwable th) {
            C02M.A00(-1850225395);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:317:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x00a6 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x00c6 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x01a6 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x01b6 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x01dc A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x01ef A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x01fa A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0212 A[Catch: all -> 0x02a2, TryCatch #0 {all -> 0x02a2, blocks: (B:299:0x000e, B:301:0x0014, B:303:0x0021, B:304:0x0026, B:306:0x0042, B:308:0x0046, B:310:0x0053, B:327:0x007d, B:328:0x0087, B:330:0x00a6, B:331:0x00c6, B:333:0x00d5, B:334:0x00df, B:336:0x00e5, B:338:0x00f1, B:340:0x00f7, B:342:0x00fb, B:344:0x0101, B:346:0x0109, B:348:0x010f, B:350:0x0115, B:351:0x011b, B:353:0x0121, B:357:0x012d, B:359:0x0133, B:361:0x013b, B:363:0x015c, B:365:0x01a6, B:367:0x01b6, B:368:0x01cf, B:373:0x01e1, B:376:0x01e9, B:378:0x01ef, B:379:0x01f2, B:381:0x01fa, B:382:0x01fc, B:383:0x0205, B:385:0x0212, B:387:0x0216, B:388:0x021d, B:391:0x0224, B:393:0x022a, B:395:0x022e, B:396:0x0230, B:397:0x0235, B:399:0x0239, B:401:0x0241, B:405:0x0252, B:407:0x0262, B:409:0x0268, B:410:0x0276, B:412:0x027c, B:416:0x0289, B:418:0x0294, B:415:0x0286, B:371:0x01dc, B:314:0x0067, B:323:0x0076), top: B:426:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0220  */
    @Override // p000X.L6T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ChJ(EnumC105054wK enumC105054wK) {
        boolean z;
        C50977Ohx c50977OhxA0Z;
        int i;
        VideoPlayerParams videoPlayerParams;
        C6J9 c6j9BB3;
        VideoPlayerParams videoPlayerParamsBNR;
        C167327sI c167327sIA04;
        C167327sI c167327sIA042;
        int i2;
        C24750yX.A0G(enumC105054wK, 0);
        C02M.A05("FbGrootPlayer.play", 60187762);
        try {
            C53860QhX c53860QhX = this.A0D;
            if (c53860QhX == null || !C18N.A1X(this.A13, 36312995016612076L)) {
                C167227rv c167227rvA03 = A03(this);
                AtomicReference atomicReference = this.A1z;
                InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference);
                Object obj = this.A0N;
                VideoPlayerParams videoPlayerParamsBNR2 = BNR();
                Context context = this.A0o;
                AbstractC93754aD.A14(context);
                C4A5 c4a5A03 = C1CO.A03();
                if (videoPlayerParamsBNR2 == null || !videoPlayerParamsBNR2.A26) {
                    z = false;
                    if (obj != null && !z) {
                        this.A0r.A03(obj);
                        this.A1X.set(true);
                    }
                    C188978vO c188978vO = this.A16;
                    C188978vO.A01(c188978vO, AbstractC165627oS.A16(this), AbstractC165627oS.A17(atomicReference), A17(), "fbgroot_play", A0F(enumC105054wK, this, c167227rvA03));
                    if (this.A2c.get()) {
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A13;
                        if (mobileConfigUnsafeContext.Ac4(36312995035421034L)) {
                            C4GG c4ggA0e = C18N.A0e(this.A1E.A0B());
                            while (c4ggA0e.hasNext()) {
                                C167227rv c167227rv = (C167227rv) c4ggA0e.next();
                                C167327sI c167327sIA043 = c167227rv.A04();
                                if (c167327sIA043 != null && (videoPlayerParamsBNR = c167327sIA043.BNR()) != null && videoPlayerParamsBNR.A1X && (((c167327sIA04 = c167227rv.A04()) != null && c167327sIA04.A1U.get()) || ((c167327sIA042 = c167227rv.A04()) != null && c167327sIA042.isPlaying()))) {
                                    C167327sI c167327sIA044 = c167227rv.A04();
                                    if (c167327sIA044 != null && !c167327sIA044.equals(this)) {
                                        this.A0T.set(true);
                                        i = -1194811536;
                                        break;
                                    }
                                }
                            }
                            if (A1R() || this.A1d.get()) {
                                this.A1d.set(false);
                                this.A1U.set(true);
                                c50977OhxA0Z = AbstractC165617oR.A0Z(this);
                                if (c50977OhxA0Z != null) {
                                    A0H();
                                    this.A1Q.A02(new C09D(C09D.A01("FbGrootPlayer_fbGrootLoggingImpl", "bindVideoSources is expected to be invoked before hand")), BNI());
                                } else {
                                    c50977OhxA0Z.A14 = enumC105054wK;
                                }
                                String str = null;
                                if (mobileConfigUnsafeContext.Ac4(36312995034437982L) && ((interfaceC22337AjyA0v == null || !interfaceC22337AjyA0v.Ba3()) && c167227rvA03 != null)) {
                                    c6j9BB3 = BB3();
                                    if (c6j9BB3 != null) {
                                        A1M(c6j9BB3);
                                    }
                                    C115545c3 c115545c3 = this.A19;
                                    VideoPlayerParams videoPlayerParamsBNR3 = BNR();
                                    c115545c3.A0r(EnumC51000OiK.A0u, EnumC51121OkR.A0T, videoPlayerParamsBNR3 == null ? videoPlayerParamsBNR3.A0u : null, "no valid player before play");
                                }
                                this.A0l.set(enumC105054wK);
                                if (A0q(this, interfaceC22337AjyA0v, "Unable to grootPlayer.play")) {
                                    C209639xz c209639xz = this.A0H;
                                    if (c209639xz != null) {
                                        c209639xz.A01(true, Ahp());
                                    }
                                    C89L c89l = this.A08;
                                    if (c89l != null) {
                                        C6J9 c6j9A0d = AbstractC165617oR.A0d(this);
                                        if (c6j9A0d != null && (videoPlayerParams = c6j9A0d.A03) != null) {
                                            str = videoPlayerParams.A0u;
                                        }
                                        c89l.CL3(enumC105054wK, EnumC189138ve.A03, str);
                                    }
                                    C132016Je c132016Je = this.A0F;
                                    if (c132016Je != null) {
                                        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
                                        C206419qh c206419qh = this.A1A;
                                        if (c206419qh != null) {
                                            C24750yX.A0G(fbUserSessionA0M, 0);
                                            C131986Jb c131986Jb = c132016Je.A0R;
                                            String str2 = c131986Jb.A0K;
                                            String str3 = c131986Jb.A0C;
                                            String str4 = c131986Jb.A0D;
                                            if (str2 != null && str3 != null && str4 != null) {
                                                C207599tC c207599tC = (C207599tC) C273418w.A0D(c206419qh.A00);
                                                if (AbstractC202079iM.A00(str3, str4) == C9YB.A04 && str2.length() != 0) {
                                                    C199809cQ c199809cQ = c207599tC.A00.A01;
                                                    c199809cQ.A00.Chn(new RMR(c199809cQ));
                                                }
                                            }
                                        }
                                    }
                                    if ((!A0k(this) || this.A1o.get()) && interfaceC22337AjyA0v != null) {
                                        A0Z(this, interfaceC22337AjyA0v);
                                    }
                                    if (!mobileConfigUnsafeContext.Ac4(36312995031882049L)) {
                                        A0M(enumC105054wK);
                                    }
                                }
                                i = 580673468;
                            } else {
                                AbstractC93754aD.A14(context);
                                String strA0v = AbstractC165617oR.A0v(this);
                                String strA00 = AbstractC18990nK.A00(interfaceC22337AjyA0v);
                                String strA17 = A17();
                                String strValueOf = String.valueOf(BNI());
                                EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0W;
                                if (AbstractC131976Ja.A00()) {
                                    C273418w.A0C(c188978vO.A00).markEventBuilder(1909315, "groot_error").annotate("fbgroot_player", strA0v).annotate("groot_player", strA00).annotate("hero_player", strA17).annotate("report_video_id", strValueOf).annotate("error_details", "playTarget without failover").annotate(AnonymousClass000.A00(69), "GROOT_INFRA").annotate(TraceFieldType.ErrorCode, enumC51000OiK.errorCode).setLevel(3);
                                }
                                i = 159014712;
                            }
                        } else if (A1R()) {
                            this.A1d.set(false);
                            this.A1U.set(true);
                            c50977OhxA0Z = AbstractC165617oR.A0Z(this);
                            if (c50977OhxA0Z != null) {
                            }
                            String str5 = null;
                            if (mobileConfigUnsafeContext.Ac4(36312995034437982L)) {
                                c6j9BB3 = BB3();
                                if (c6j9BB3 != null) {
                                }
                                C115545c3 c115545c32 = this.A19;
                                VideoPlayerParams videoPlayerParamsBNR32 = BNR();
                                c115545c32.A0r(EnumC51000OiK.A0u, EnumC51121OkR.A0T, videoPlayerParamsBNR32 == null ? videoPlayerParamsBNR32.A0u : null, "no valid player before play");
                            }
                            this.A0l.set(enumC105054wK);
                            if (A0q(this, interfaceC22337AjyA0v, "Unable to grootPlayer.play")) {
                            }
                            i = 580673468;
                        }
                    } else {
                        c188978vO.A02(EnumC51000OiK.A0W, AbstractC165617oR.A0v(this), AbstractC18990nK.A00(interfaceC22337AjyA0v), A17(), String.valueOf(BNI()), "playback Restricted");
                        i = 2067915138;
                    }
                } else {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A03;
                    if (mobileConfigUnsafeContext2.Ac4(72339885073960382L)) {
                        int iAxI = (int) mobileConfigUnsafeContext2.AxI(72621360050733638L);
                        int i3 = videoPlayerParamsBNR2.A08 - videoPlayerParamsBNR2.A09;
                        if ((i3 > 0 && i3 <= iAxI) || (((i2 = videoPlayerParamsBNR2.A0G) > 0 && i2 <= iAxI) || (videoPlayerParamsBNR2.A0A > 0 && i2 <= iAxI))) {
                            z = true;
                        }
                        if (obj != null) {
                            this.A0r.A03(obj);
                            this.A1X.set(true);
                        }
                        C188978vO c188978vO2 = this.A16;
                        C188978vO.A01(c188978vO2, AbstractC165627oS.A16(this), AbstractC165627oS.A17(atomicReference), A17(), "fbgroot_play", A0F(enumC105054wK, this, c167227rvA03));
                        if (this.A2c.get()) {
                        }
                    }
                }
            } else {
                A0e(c53860QhX);
                i = -851280616;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-359040984);
            throw th;
        }
    }

    @Override // p000X.InterfaceC164327ly
    public void Cj8(P5M p5m) {
        C6PD[] c6pdArr;
        C89L c89l;
        if (!this.A2C || (c6pdArr = p5m.formats) == null || c6pdArr.length == 0) {
            return;
        }
        String str = c6pdArr[0].mimeType;
        C24750yX.A0B(str);
        String str2 = C24750yX.A0W("video", 1, str) ? "ABR" : "Audio ABR";
        C89L c89l2 = this.A08;
        if (c89l2 != null) {
            c89l2.Cdu(str2, AbstractC10760Rg.A0x(" Reasons= ", p5m.decisionReasons, ", details=", p5m.decisionReasonDetails));
        }
        long j = p5m.bandwidthEstimate;
        if (j <= 0 || (c89l = this.A08) == null) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(j / 1000);
        sbA0k.append("kbps, client_bwe=");
        sbA0k.append(p5m.clientBandwidthBps / 1000);
        sbA0k.append("kbps, server_bwe=agr:");
        sbA0k.append(p5m.serverBandwidthBpsAggressive / 1000);
        sbA0k.append(",mean:");
        sbA0k.append(p5m.serverBandwidthBpsMean / 1000);
        sbA0k.append(",cons:");
        sbA0k.append(AbstractC93734aB.A07(p5m.serverBandwidthBpsConservative));
        c89l.Cdu("BWE", sbA0k.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0026  */
    @Override // p000X.InterfaceC164327ly
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CjF(C139656gF c139656gF) {
        int i;
        boolean z;
        Long l = c139656gF.clientWallClockOffsetMs;
        if (l != null) {
            this.A0M = l;
        }
        if (!this.A2C || (i = c139656gF.streamType) == EnumC132956Mw.LIVE_MANIFEST.value) {
            return;
        }
        if (i == EnumC132956Mw.DASH_VIDEO.value || i == EnumC132956Mw.PROGRESSIVE.value) {
            z = true;
        } else {
            z = false;
            if (i == EnumC132956Mw.LIVE_VIDEO.value) {
            }
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%dkbps, cached:%b", Long.valueOf(AbstractC93734aB.A07(c139656gF.startVideoBandwidth)), Boolean.valueOf(c139656gF.cacheType == EnumC139586g8.CACHED));
        String str = z ? "net-video" : "net-audio";
        C89L c89l = this.A08;
        if (c89l != null) {
            c89l.Cdu(str, strLocaleSafe);
        }
        C209639xz c209639xz = this.A0H;
        if (c209639xz != null) {
            c209639xz.A00(Ahp() - A10());
        }
    }

    @Override // p000X.InterfaceC164327ly
    public void CjI(C132196Jx c132196Jx) {
        this.A0W.set(c132196Jx);
    }

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        Long lValueOf;
        String string;
        Integer num;
        VideoDataSource videoDataSource;
        String strValueOf;
        C24750yX.A0G(c6g2, 0);
        C6G2 c6g22 = this.A1Q.A02;
        boolean z = false;
        C24750yX.A0G(c6g22, 0);
        c6g22.A00();
        Context context = this.A0o;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        C131276Fw c131276Fw = this.A1E;
        C24750yX.A0G(fbUserSessionA0M, 0);
        c131276Fw.A0K = new FbGrootDebugDataModel(c131276Fw);
        c6g22.A02(C0RG.A00, B6J().toString());
        Integer num2 = C0RG.A01;
        c6g22.A02(num2, B6N().toString());
        Integer num3 = C0RG.A0C;
        Object obj = this.A0X.get();
        if (obj == null) {
            obj = EnumC105054wK.A2g;
        }
        c6g22.A02(num3, obj.toString());
        c6g22.A05("FbGrootPlayer", "RefreshUrlNumRetries", String.valueOf(this.A02));
        C0M4 c0m4 = this.A0x;
        c6g22.A05("FbGrootPlayer", "AudioVolume", String.valueOf(((C105724xx) c0m4.get()).A00));
        AtomicReference atomicReference = this.A23;
        c6g22.A05("FbGrootPlayer", "PlayerReuseState", ((EnumC1736588z) atomicReference.get()).name());
        c6g22.A02(C0RG.A0m, ((EnumC1736588z) atomicReference.get()).name());
        c6g22.A02(C0RG.A0J, String.valueOf(((C105724xx) c0m4.get()).A00));
        if (((C105724xx) c0m4.get()).A00 == 0 && !BZT()) {
            c6g22.A03(AbstractC93724aA.A00(921), num2);
        }
        ViewGroup viewGroup = this.A04;
        if (viewGroup != null) {
            AbstractC40458JFb.A00(viewGroup, c6g22, "FbGrootPlayer");
            ViewGroup viewGroup2 = this.A04;
            if (viewGroup2 != null) {
                C113595Um c113595Um = this.A0t;
                int iA07 = c113595Um.A07();
                int iA05 = c113595Um.A05();
                int i = viewGroup2.getResources().getConfiguration().orientation;
                c6g22.A02(C0RG.A16, String.valueOf(viewGroup2.getWidth()));
                c6g22.A02(C0RG.A17, String.valueOf(viewGroup2.getHeight()));
                c6g22.A02(C0RG.A18, String.valueOf(iA07));
                c6g22.A02(C0RG.A19, String.valueOf(iA05));
                c6g22.A02(C0RG.A1A, String.valueOf(i));
            }
        }
        C188798v6 c188798v6A0Y = AbstractC165617oR.A0Y(this);
        if (c188798v6A0Y != null) {
            List list = c6g22.A02;
            C24750yX.A0G(list, 1);
            R9H r9h = new R9H();
            r9h.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c188798v6A0Y.A00(r9h);
        }
        AtomicReference atomicReference2 = this.A1z;
        InterfaceC22337Ajy interfaceC22337AjyA0v = AbstractC165607oQ.A0v(atomicReference2);
        if (interfaceC22337AjyA0v != null) {
            Integer num4 = C0RG.A0k;
            ViewGroup viewGroup3 = this.A04;
            if (viewGroup3 == null || (strValueOf = String.valueOf(interfaceC22337AjyA0v.Ba4(viewGroup3))) == null) {
                strValueOf = "nullPlayerContainer";
            }
            c6g22.A02(num4, strValueOf);
            Boolean bool = this.A0K;
            if (bool != null) {
                c6g22.A02(C0RG.A0t, String.valueOf(bool));
                c6g22.A02(C0RG.A0v, String.valueOf(this.A01));
            }
            AnonymousClass894 anonymousClass894 = this.A0A;
            if (anonymousClass894.A00 != null) {
                c6g22.A02(C0RG.A0l, String.valueOf(C118835ih.A00()));
                Integer num5 = C0RG.A0K;
                C118835ih c118835ih = anonymousClass894.A00;
                c6g22.A02(num5, String.valueOf(c118835ih != null ? Float.valueOf(c118835ih.A0U) : null));
                C118835ih c118835ih2 = anonymousClass894.A00;
                c6g22.A05("VideoFlytrapLogger", "Muted", String.valueOf(C24750yX.A0R(c118835ih2 != null ? Float.valueOf(c118835ih2.A0U) : null, 0.0f)));
            }
            interfaceC22337AjyA0v.Cqh(c6g22);
        }
        c6g22.A05("FbGrootPlayer", "ViewType", A0A());
        c6g22.A01(c6g2);
        c6g22.A00();
        String strA0D = c131276Fw.A0D(C1BN.A06((InterfaceC90234Iy) C273318u.A05(context, 65552)));
        if (strA0D != null && strA0D.length() != 0) {
            c6g2.A04(AbstractC93724aA.A00(1179), strA0D);
        }
        c6g2.A02(C0RG.A0n, "PostCollect");
        c6g2.A02(C0RG.A0d, String.valueOf(this.A0L));
        c6g2.A02(C0RG.A0c, AbstractC165617oR.A0v(this));
        c6g2.A02(C0RG.A1B, String.valueOf(this.A0c));
        c6g2.A02(C0RG.A1D, String.valueOf(this.A0b));
        Integer num6 = C0RG.A1E;
        Uri uri = null;
        if (!A1T()) {
            VideoPlayerParams videoPlayerParamsBNR = BNR();
            if (videoPlayerParamsBNR != null && (videoDataSource = videoPlayerParamsBNR.A0a) != null) {
                uri = videoDataSource.A07;
            }
            if (C131986Jb.A02(uri)) {
                z = true;
            }
        }
        c6g2.A02(num6, String.valueOf(z));
        Integer num7 = C0RG.A1F;
        AtomicReference atomicReference3 = this.A21;
        c6g2.A02(num7, (String) ((Pair) atomicReference3.get()).first);
        c6g2.A02(C0RG.A1H, (String) ((Pair) atomicReference3.get()).second);
        c6g2.A02(C0RG.A1I, ((AnonymousClass892) this.A1y.get()).name());
        C6J9 c6j9 = (C6J9) this.A26.get();
        if (c6j9 != null) {
            c6j9.Cqg(c6g2);
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            if (videoPlayerParams != null && videoPlayerParams.A0a != null) {
                C131986Jb c131986Jb = A05(videoPlayerParams).A0R;
                C24750yX.A0F(c131986Jb);
                C24750yX.A0G(c131986Jb, 1);
                Integer num8 = C0RG.A05;
                EnumC131996Jc enumC131996Jc = c131986Jb.A08;
                String strName = StrictModeDI.empty;
                c6g2.A02(num8, enumC131996Jc == null ? StrictModeDI.empty : enumC131996Jc.name());
                Integer num9 = C0RG.A06;
                String str = c131986Jb.A0D;
                c6g2.A02(num9, str == null ? StrictModeDI.empty : String.valueOf(str));
                c6g2.A02(C0RG.A0D, String.valueOf(c131986Jb.A0U));
                c6g2.A02(C0RG.A0E, String.valueOf(c131986Jb.A0O));
                c6g2.A02(C0RG.A0F, String.valueOf(c131986Jb.A05()));
                Integer num10 = C0RG.A0H;
                EnumC115985cs enumC115985cs = c131986Jb.A07;
                if (enumC115985cs != null) {
                    strName = enumC115985cs.name();
                }
                c6g2.A02(num10, strName);
            }
        }
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(this);
        String str2 = "NullfbGrootLoggingImpl";
        c6g2.A02(C0RG.A0I, (c50977OhxA0Z == null || (num = c50977OhxA0Z.A19) == null) ? "NullfbGrootLoggingImpl" : AbstractC132046Ji.A02(num));
        Integer num11 = C0RG.A07;
        if (c50977OhxA0Z != null && (string = Integer.valueOf(c50977OhxA0Z.A0U).toString()) != null) {
            str2 = string;
        }
        c6g2.A02(num11, str2);
        InterfaceC22337Ajy interfaceC22337AjyA0v2 = AbstractC165607oQ.A0v(atomicReference2);
        if (interfaceC22337AjyA0v2 == null) {
            c6g2.A02(C0RG.A0X, "NullGrootPlayer");
        } else {
            interfaceC22337AjyA0v2.Cqg(c6g2);
        }
        Iterator it = this.A2b.iterator();
        while (it.hasNext()) {
            ((InterfaceC162907ja) it.next()).Cqg(c6g2);
        }
        AnonymousClass894 anonymousClass8942 = this.A0A;
        AbstractC18990nK.A00(anonymousClass8942.A03);
        AbstractC18990nK.A00(anonymousClass8942.A00);
        anonymousClass8942.hashCode();
        C118835ih c118835ih3 = anonymousClass8942.A00;
        if (c118835ih3 != null) {
            c6g2.A02(C0RG.A0a, AbstractC165617oR.A0q(c118835ih3.A0W));
            Integer num12 = C0RG.A0O;
            C118835ih c118835ih4 = anonymousClass8942.A00;
            c6g2.A02(num12, String.valueOf(c118835ih4 != null ? Long.valueOf(c118835ih4.A0G()) : null));
            Integer num13 = C0RG.A0P;
            C118835ih c118835ih5 = anonymousClass8942.A00;
            if (c118835ih5 != null) {
                long j = ((C6JP) c118835ih5.A0P.get()).A0C;
                if (j < 0) {
                    j = -1;
                }
                lValueOf = Long.valueOf(j);
            } else {
                lValueOf = null;
            }
            c6g2.A02(num13, String.valueOf(lValueOf));
            Integer num14 = C0RG.A13;
            C118835ih c118835ih6 = anonymousClass8942.A00;
            c6g2.A02(num14, String.valueOf(c118835ih6 != null ? Boolean.valueOf(c118835ih6.A0Z()) : null));
            Integer num15 = C0RG.A0Z;
            C118835ih c118835ih7 = anonymousClass8942.A00;
            c6g2.A02(num15, String.valueOf(c118835ih7 != null ? c118835ih7.A05.A00() : null));
        }
        c6g2.A02(C0RG.A03, (String) anonymousClass8942.A05.get());
        c6g2.A02(C0RG.A04, (String) anonymousClass8942.A04.get());
        Integer num16 = C0RG.A0S;
        C6PD c6pd = anonymousClass8942.A02;
        c6g2.A02(num16, c6pd == null ? "Unset" : String.valueOf(c6pd.fbEncodingTag));
        Integer num17 = C0RG.A0T;
        C6PD c6pd2 = anonymousClass8942.A01;
        c6g2.A02(num17, c6pd2 == null ? "Unset" : String.valueOf(c6pd2.fbEncodingTag));
        Integer num18 = C0RG.A0Q;
        C6PD c6pd3 = anonymousClass8942.A02;
        c6g2.A02(num18, c6pd3 == null ? "Unset" : String.valueOf(c6pd3.f385id));
        Integer num19 = C0RG.A0R;
        C6PD c6pd4 = anonymousClass8942.A01;
        c6g2.A02(num19, c6pd4 == null ? "Unset" : String.valueOf(c6pd4.f385id));
        Integer num20 = C0RG.A08;
        C6PD c6pd5 = anonymousClass8942.A02;
        c6g2.A02(num20, c6pd5 == null ? "Unset" : String.valueOf(c6pd5.codecs));
        Integer num21 = C0RG.A09;
        C6PD c6pd6 = anonymousClass8942.A01;
        c6g2.A02(num21, c6pd6 != null ? String.valueOf(c6pd6.codecs) : "Unset");
    }

    @Override // p000X.L6T
    public void Cub(EnumC105054wK enumC105054wK, int i) {
        C24750yX.A0G(enumC105054wK, 1);
        A1J(enumC105054wK, i);
    }

    @Override // p000X.InterfaceC165417nv
    public Context getContext() {
        return this.A0o;
    }

    @Override // p000X.InterfaceC44592KzC
    public boolean isPlaying() {
        InterfaceC22337Ajy interfaceC22337AjyA0a = AbstractC165617oR.A0a(this);
        return interfaceC22337AjyA0a != null && interfaceC22337AjyA0a.isPlaying();
    }
}
