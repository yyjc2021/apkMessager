package p000X;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ogl */
/* loaded from: classes10.dex */
public final class C50905Ogl implements InterfaceC22337Ajy {
    public static final Handler A0o = AnonymousClass001.A09();
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public AudioManager A04;
    public View A05;
    public ViewGroup A06;
    public C50990OiA A07;
    public HandlerC50988Oi8 A08;
    public C50984Oi4 A09;
    public C6JZ A0A;
    public C118835ih A0B;
    public QXJ A0C;
    public C132016Je A0D;
    public InterfaceC56095Rvk A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public C50994OiE A0I;
    public final Context A0J;
    public final Handler A0K;
    public final Looper A0L;
    public final InterfaceC56079RvU A0M;
    public final InterfaceC22269Aip A0N;
    public final AnonymousClass890 A0O;
    public final InterfaceC56021RuR A0P;
    public final InterfaceC56030Ruc A0Q;
    public final InterfaceC56087Rvc A0R;
    public final P5C A0S;
    public final C7n8 A0T;
    public final InterfaceC51007OiR A0U;
    public final C6JN A0V;
    public final HeroPlayerSetting A0W;
    public final HashMap A0X;
    public final HashMap A0Y;
    public final AtomicBoolean A0Z;
    public final AtomicBoolean A0a;
    public final AtomicBoolean A0b;
    public final AtomicInteger A0c;
    public final AtomicReference A0d;
    public final AtomicReference A0e;
    public final AtomicReference A0f;
    public final boolean A0g;
    public final Looper A0h;
    public final InterfaceC56084RvZ A0i;
    public final Long A0j;
    public final AtomicBoolean A0k;
    public volatile int A0l;
    public volatile long A0m;
    public volatile C50993OiD A0n;

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C50905Ogl(Context context, Handler handler, Looper looper, C82513sD c82513sD, InterfaceC56079RvU interfaceC56079RvU, InterfaceC22269Aip interfaceC22269Aip, AnonymousClass890 anonymousClass890, InterfaceC55813Rq9 interfaceC55813Rq9, InterfaceC56021RuR interfaceC56021RuR, InterfaceC56084RvZ interfaceC56084RvZ, InterfaceC56030Ruc interfaceC56030Ruc, InterfaceC56087Rvc interfaceC56087Rvc, C6JZ c6jz, C7n8 c7n8, InterfaceC51007OiR interfaceC51007OiR, C6JN c6jn, HeroPlayerSetting heroPlayerSetting, InterfaceC56095Rvk interfaceC56095Rvk, Long l) {
        boolean z;
        AbstractC22360AkL.A1O(looper, interfaceC56030Ruc);
        AbstractC165617oR.A1V(handler, 8, interfaceC55813Rq9);
        C24750yX.A0G(interfaceC56095Rvk, 17);
        C24750yX.A0G(interfaceC22269Aip, 20);
        this.A0J = context;
        this.A0L = looper;
        this.A0Q = interfaceC56030Ruc;
        this.A0P = interfaceC56021RuR;
        this.A0i = interfaceC56084RvZ;
        this.A0M = interfaceC56079RvU;
        this.A0W = heroPlayerSetting;
        this.A0T = c7n8;
        this.A0O = anonymousClass890;
        this.A0U = interfaceC51007OiR;
        this.A0R = interfaceC56087Rvc;
        this.A0V = c6jn;
        this.A0E = interfaceC56095Rvk;
        this.A0j = l;
        this.A0A = c6jz;
        this.A0N = interfaceC22269Aip;
        AtomicLong atomicLong = C118835ih.A0h;
        this.A0B = new C118835ih(handler, looper, c7n8, interfaceC51007OiR, new C50983Oi3(this), null, c6jn, heroPlayerSetting, AnonymousClass001.A0x());
        this.A0a = AbstractC36435HSq.A1K(false);
        this.A0b = AbstractC36435HSq.A1K(false);
        this.A0f = AbstractC50863Ofy.A19(AbstractC22355AkG.A0o());
        this.A0k = AbstractC36435HSq.A1K(false);
        this.A0e = AbstractC50863Ofy.A19("Unset");
        this.A0d = AbstractC50863Ofy.A19("Unset");
        this.A0c = AbstractC50863Ofy.A18(0);
        this.A0Z = AbstractC36435HSq.A1K(false);
        this.A01 = -1L;
        this.A02 = -1L;
        this.A03 = -1L;
        this.A00 = -1L;
        this.A0S = new P5C();
        this.A0F = "NOT_IN_REUSE";
        this.A0Y = AnonymousClass001.A0w();
        this.A0X = AnonymousClass001.A0w();
        if (!interfaceC22269Aip.equals(C189118vc.A00)) {
            z = heroPlayerSetting.gen.player_recovery_max_num_retries > 0;
        }
        this.A0g = z;
        if (interfaceC56079RvU != null) {
            interfaceC56079RvU.ABp(this.A0B);
        }
        Looper looper2 = handler.getLooper();
        this.A0h = looper2;
        if (!heroPlayerSetting.moveFlytrapIPCAudioCall) {
            this.A04 = (AudioManager) context.getSystemService("audio");
        }
        if (!heroPlayerSetting.disableAudioFocusInGroot) {
            this.A09 = new C50984Oi4(new Handler(looper), c82513sD, this, interfaceC55813Rq9, heroPlayerSetting);
        }
        this.A0K = handler;
        if (!heroPlayerSetting.disableThreeSecondsDetector) {
            this.A08 = new HandlerC50988Oi8(looper2, this, this);
        }
        if (heroPlayerSetting.smartGcEnabled) {
            interfaceC56087Rvc.AHb(context, heroPlayerSetting.smartGcTimeout);
        }
        if (anonymousClass890.A06) {
            this.A07 = new C50990OiA(A0o, new C50991OiB(this), heroPlayerSetting);
        }
        C6JZ c6jz2 = this.A0A;
        if (c6jz2 != null) {
            AnonymousClass890 anonymousClass8902 = this.A0O;
            if (anonymousClass8902.A00 || anonymousClass8902.A01 || anonymousClass8902.A02) {
                P5C p5c = this.A0S;
                C24750yX.A0G(p5c, 0);
                p5c.A00 = c6jz2;
            }
            this.A0A = c6jz2;
        }
        synchronized (this) {
            this.A0m = 0L;
            this.A0l = 0;
        }
    }

    public static final String A00(C50905Ogl c50905Ogl) {
        C131986Jb c131986Jb;
        String str;
        C132016Je c132016Je = c50905Ogl.A0D;
        return (c132016Je == null || (c131986Jb = c132016Je.A0R) == null || (str = c131986Jb.A0K) == null) ? StrictModeDI.empty : str;
    }

    public static final void A01(C50905Ogl c50905Ogl) {
        ViewGroup viewGroup;
        View view = c50905Ogl.A05;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                viewGroup.removeView(view);
            }
        }
        if (c50905Ogl.A0g) {
            c50905Ogl.A06 = null;
        }
    }

    public static final void A02(C50905Ogl c50905Ogl, String str, String str2, long j, long j2) {
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(j2);
        String strA00 = AbstractC93724aA.A00(1611);
        HashMap map = new HashMap(3);
        map.put(strA00, str2);
        map.put("exo_start_stall", strValueOf);
        map.put("start_stall", strValueOf2);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        C24750yX.A0C(mapUnmodifiableMap);
        InterfaceC51007OiR interfaceC51007OiR = c50905Ogl.A0U;
        interfaceC51007OiR.BiB(str, mapUnmodifiableMap);
        C50888OgQ c50888OgQ = new C50888OgQ(c50905Ogl, 32);
        if (c50905Ogl.A0W.disablePlaybackStartPerfAnnotation) {
            interfaceC51007OiR.BiA(new C156997Xk(c50888OgQ), str);
        } else {
            interfaceC51007OiR.Bi9(str, (Map) c50888OgQ.invoke());
        }
    }

    public static final void A03(C50905Ogl c50905Ogl, String str, boolean z) {
        C50993OiD c50993OiD = c50905Ogl.A0n;
        if (c50993OiD != null) {
            c50993OiD.A01("pause");
        }
        C118835ih c118835ih = c50905Ogl.A0B;
        c118835ih.A0U(str);
        boolean z2 = c50905Ogl.A0a.get();
        A05(c50905Ogl, z);
        if (z2) {
            InterfaceC56030Ruc interfaceC56030Ruc = c50905Ogl.A0Q;
            long jA0E = (int) c118835ih.A0E();
            QXJ qxj = c50905Ogl.A0C;
            if (qxj == null) {
                qxj = QXJ.A09;
            }
            C24750yX.A0F(qxj);
            interfaceC56030Ruc.Cdg(jA0E, false);
        }
        C50990OiA c50990OiA = c50905Ogl.A07;
        if (c50990OiA != null) {
            c50990OiA.A00();
        }
    }

    public static final void A04(C50905Ogl c50905Ogl, boolean z) {
        if (c50905Ogl.A0k.compareAndSet(!z, z)) {
            A0o.post(new RRU(c50905Ogl, z));
        }
    }

    public static final void A05(C50905Ogl c50905Ogl, boolean z) {
        C50984Oi4 c50984Oi4;
        c50905Ogl.A0a.set(false);
        if (z && (c50984Oi4 = c50905Ogl.A09) != null) {
            c50984Oi4.A00();
        }
        A04(c50905Ogl, false);
        HandlerC50988Oi8 handlerC50988Oi8 = c50905Ogl.A08;
        if (handlerC50988Oi8 != null) {
            HandlerC50988Oi8.A00(handlerC50988Oi8);
            handlerC50988Oi8.removeMessages(2);
            handlerC50988Oi8.A03 = 0;
            handlerC50988Oi8.A01.set(EnumC51005OiP.A04);
        }
    }

    public void A06() {
        C50990OiA c50990OiA;
        if (!this.A0O.A06 || (c50990OiA = this.A07) == null) {
            return;
        }
        HeroPlayerSetting heroPlayerSetting = c50990OiA.A02;
        if (heroPlayerSetting.enableBlackscreenDetector) {
            c50990OiA.A00();
            c50990OiA.A00.postDelayed(c50990OiA.A03, heroPlayerSetting.blackscreenSampleIntervalMs);
        }
    }

    @Override // p000X.InterfaceC22337Ajy
    public void A66(InterfaceC56032Rue interfaceC56032Rue) {
        this.A0B.A0I.A00.add(interfaceC56032Rue);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void AAX(ViewGroup viewGroup) {
        InterfaceC56095Rvk interfaceC56095Rvk = this.A0E;
        Context context = viewGroup.getContext();
        C24750yX.A0C(context);
        View viewALO = interfaceC56095Rvk.ALO(context, viewGroup, this, this);
        this.A05 = viewALO;
        if (viewALO != null) {
            AbstractC22359AkK.A19(viewALO);
        }
        if (this.A0W.cleanUpSfvBeforeAttaching) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                if (!(viewGroup.getChildAt(i) instanceof SurfaceView)) {
                    i++;
                } else if (i >= 0) {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        A01(this);
        View view = this.A05;
        if (view != null) {
            viewGroup.addView(view);
        }
        if (this.A0g) {
            this.A06 = viewGroup;
        }
    }

    @Override // p000X.InterfaceC22337Ajy
    public void AFs() {
        this.A0Y.clear();
        this.A0X.clear();
    }

    @Override // p000X.InterfaceC22337Ajy
    public void AO4(ViewGroup viewGroup) {
        C50990OiA c50990OiA = this.A07;
        if (c50990OiA != null) {
            c50990OiA.A00();
        }
        View view = this.A05;
        if (view != null && view.getParent() != viewGroup) {
            this.A0Q.Cei(new C53860QhX(EnumC51000OiK.A10, EnumC51121OkR.A0I, StringFormatUtil.formatStrLocaleSafe("mPlayerView's parent %s is not consistent with viewGroup %s passed in detachPlayerView", AbstractC18990nK.A00(view.getParent()), AbstractC18990nK.A00(viewGroup))));
        }
        View view2 = this.A05;
        if ((view2 != null ? view2.getParent() : null) == viewGroup) {
            A01(this);
        }
        this.A0E.C0E();
        if (this.A0g) {
            this.A06 = null;
        }
    }

    @Override // p000X.InterfaceC22337Ajy
    public int AWm() {
        return (int) this.A0B.A0D();
    }

    @Override // p000X.InterfaceC22337Ajy
    public int AWn() {
        C118835ih c118835ih = this.A0B;
        return (int) (c118835ih.A0W() ? Math.max(0L, c118835ih.A0D() - c118835ih.A0F()) : 0L);
    }

    @Override // p000X.InterfaceC22337Ajy
    public List AZ1() {
        return this.A0B.A0I();
    }

    @Override // p000X.InterfaceC22337Ajy
    public int AZv() {
        C118835ih c118835ih = this.A0B;
        return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0d(c118835ih).A0D : 0L);
    }

    @Override // p000X.InterfaceC22337Ajy
    public EnumC51010OiU Aa1() {
        C50984Oi4 c50984Oi4 = this.A09;
        if (c50984Oi4 != null) {
            Object obj = c50984Oi4.A06.get();
            C24750yX.A0C(obj);
            EnumC51010OiU enumC51010OiU = (EnumC51010OiU) obj;
            if (enumC51010OiU != null) {
                return enumC51010OiU;
            }
        }
        return EnumC51010OiU.A08;
    }

    @Override // p000X.InterfaceC22337Ajy
    public String Aep() {
        C118835ih c118835ih = this.A0B;
        if (c118835ih.A0W()) {
            return AbstractC50864Ofz.A0d(c118835ih).A0q;
        }
        return null;
    }

    @Override // p000X.InterfaceC22337Ajy
    public int Ahp() {
        return (int) this.A0B.A0E();
    }

    @Override // p000X.InterfaceC22337Ajy
    public int Akm() {
        return (int) this.A0B.A0G();
    }

    @Override // p000X.InterfaceC22337Ajy
    public List Apv() {
        C50994OiE c50994OiE;
        if (!this.A0W.enableFrameBasedLogging || (c50994OiE = this.A0I) == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        c50994OiE.A00.drainTo(arrayListA0t);
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC22337Ajy
    public String ArT() {
        C118835ih c118835ih = this.A0B;
        String strA0v = c118835ih != null ? AbstractC165617oR.A0v(c118835ih) : "nullHeroPlayer";
        C24750yX.A0C(strA0v);
        return strA0v;
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Avc() {
    }

    @Override // p000X.InterfaceC22337Ajy
    public int AwS() {
        C118835ih c118835ih = this.A0B;
        return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0c(c118835ih).A02 : 0L);
    }

    @Override // p000X.InterfaceC22337Ajy
    public int AwT() {
        C118835ih c118835ih = this.A0B;
        return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0c(c118835ih).A05 : 0L);
    }

    @Override // p000X.InterfaceC22337Ajy
    public long AwV() {
        return this.A0B.A0F();
    }

    @Override // p000X.InterfaceC22337Ajy
    public Long AwW() {
        C118835ih c118835ih = this.A0B;
        C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ih);
        if (!c118835ih.A0W()) {
            return null;
        }
        long j = c6jqA0c.A06;
        if (j > 0) {
            return Long.valueOf(j);
        }
        return null;
    }

    @Override // p000X.InterfaceC22337Ajy
    public Long AwX() {
        C118835ih c118835ih = this.A0B;
        C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ih);
        if (!c118835ih.A0W()) {
            return null;
        }
        long j = c6jqA0c.A07;
        if (j > 0) {
            return Long.valueOf(j);
        }
        return null;
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean AxW() {
        return this.A0B.A0b;
    }

    @Override // p000X.InterfaceC22337Ajy
    public String B1A() {
        C118835ih c118835ih = this.A0B;
        C6JQ c6jqA0c = AbstractC50864Ofz.A0c(c118835ih);
        if (!c118835ih.A0W() || c6jqA0c == null) {
            return null;
        }
        return c6jqA0c.A0A;
    }

    @Override // p000X.InterfaceC22337Ajy
    public long B64() {
        C118835ih c118835ih = this.A0B;
        if (c118835ih.A0W()) {
            return AbstractC50864Ofz.A0d(c118835ih).A0T;
        }
        return 0L;
    }

    @Override // p000X.InterfaceC22337Ajy
    public float B65() {
        return this.A0B.A0T;
    }

    @Override // p000X.InterfaceC22337Ajy
    public float B66() {
        C118835ih c118835ih = this.A0B;
        if (c118835ih.A0W()) {
            return AbstractC50864Ofz.A0d(c118835ih).A00;
        }
        return 1.0f;
    }

    @Override // p000X.InterfaceC22337Ajy
    public long B6I() {
        Long l = this.A0j;
        return l != null ? l.longValue() : this.A0B.A0W;
    }

    @Override // p000X.InterfaceC22337Ajy
    public View B6O() {
        return this.A05;
    }

    @Override // p000X.InterfaceC22337Ajy
    public C6JP BDK() {
        return AbstractC50864Ofz.A0d(this.A0B);
    }

    @Override // p000X.InterfaceC22337Ajy
    public String BDO() {
        C132016Je c132016Je = this.A0D;
        if (c132016Je != null) {
            return c132016Je.A0Z;
        }
        return null;
    }

    @Override // p000X.InterfaceC22337Ajy
    public int BG4() {
        return this.A0B.A0C();
    }

    @Override // p000X.InterfaceC22337Ajy
    public String BHL() {
        C50918Oh0 c50918Oh0Aqe = this.A0E.Aqe();
        return c50918Oh0Aqe != null ? c50918Oh0Aqe.A00 : XplatRemoteAsset.UNKNOWN;
    }

    @Override // p000X.InterfaceC22337Ajy
    public int BKO() {
        C118835ih c118835ih = this.A0B;
        return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0d(c118835ih).A0Q : 0L);
    }

    @Override // p000X.InterfaceC22337Ajy
    public Float BLp() {
        C132016Je c132016Je = this.A0B.A0H.A07;
        if (c132016Je == null) {
            return null;
        }
        return c132016Je.A0T;
    }

    @Override // p000X.InterfaceC22337Ajy
    public int BN5() {
        C118835ih c118835ih = this.A0B;
        return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0d(c118835ih).A0E : 0L);
    }

    @Override // p000X.InterfaceC22337Ajy
    public int BN6() {
        C118835ih c118835ih = this.A0B;
        return (int) (c118835ih.A0W() ? AbstractC50864Ofz.A0d(c118835ih).A0R : 0L);
    }

    @Override // p000X.InterfaceC22337Ajy
    public String BNd() {
        String strA00 = AbstractC18990nK.A00(this.A0E.Aqd());
        C24750yX.A0C(strA00);
        return strA00;
    }

    @Override // p000X.InterfaceC22337Ajy
    public float BOO() {
        return this.A0B.A0U;
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean BVe() {
        return this.A0Z.get();
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean BYh() {
        C131986Jb c131986Jb;
        C132016Je c132016Je = this.A0D;
        return (c132016Je == null || (c131986Jb = c132016Je.A0R) == null || !c131986Jb.A0R) ? false : true;
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean Ba1() {
        return this.A0b.get();
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean Ba3() {
        return this.A0B.A0W();
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean Ba4(ViewGroup viewGroup) {
        View view = this.A05;
        return view == null || view.getParent() != viewGroup;
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean BaK() {
        return this.A0B.A0Y();
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean Bah() {
        return AbstractC50864Ofz.A0d(this.A0B).A0l;
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean Bbe() {
        Surface surfaceAqd = this.A0E.Aqd();
        return surfaceAqd != null && surfaceAqd.isValid();
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean Bbl() {
        return this.A0a.get();
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean BcQ() {
        View view = this.A05;
        return view != null && (view instanceof TextureView);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Bfo() {
        if (this.A0W.enableFrameBasedLogging) {
            C118835ih c118835ih = this.A0B;
            long jA0E = (int) c118835ih.A0E();
            long jA0E2 = (int) c118835ih.A0E();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jA0E3 = (int) c118835ih.A0E();
            C50994OiE c50994OiE = this.A0I;
            if (c50994OiE != null) {
                C53492QJz c53492QJz = new C53492QJz(jA0E, jA0E2, jCurrentTimeMillis);
                if (c118835ih.A0U > 0.0f) {
                    c53492QJz.A00 = jA0E3 * 100;
                }
                c50994OiE.A00(c53492QJz);
            }
        }
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cge(String str) {
        C115445br c115445br = this.A0W.gen;
        boolean z = false;
        if (!c115445br.hold_audio_focus_on_pause && (!c115445br.hold_audio_focus_on_user_pause || !AbstractC93724aA.A00(1684).equals(str))) {
            z = true;
        }
        A03(this, str, z);
    }

    @Override // p000X.InterfaceC22337Ajy
    @Deprecated(message = "")
    public void Cgi() {
        this.A0B.A0U(null);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void ChI() {
        C50984Oi4 c50984Oi4;
        if (C18N.A00(this.A0f.get()) > 0.0f && (c50984Oi4 = this.A09) != null) {
            c50984Oi4.A01();
        }
        this.A0B.A0J();
        this.A0a.set(true);
        if (this.A0W.blockDRMScreenCapture) {
            this.A0K.postDelayed(new RunnableC54788RNg(this), 3000L);
        }
        this.A0b.set(false);
        if (!C24750yX.areEqual(BHL(), "updated") || this.A05 == null) {
            return;
        }
        InterfaceC56095Rvk interfaceC56095Rvk = this.A0E;
        String str = interfaceC56095Rvk.Aqd() != null ? "created" : "view_attached";
        C50918Oh0 c50918Oh0Aqe = interfaceC56095Rvk.Aqe();
        if (c50918Oh0Aqe != null) {
            c50918Oh0Aqe.A00 = str;
        }
    }

    @Override // p000X.InterfaceC22337Ajy
    @Deprecated(message = "")
    public void ChP() {
        this.A0B.A0J();
    }

    @Override // p000X.InterfaceC55869RrO
    public void Cn4(Runnable runnable) {
        if (runnable == null) {
            C118835ih c118835ih = this.A0B;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Object obj = c118835ih.A0K;
            synchronized (obj) {
                c118835ih.A0T(new RunnableC54800RNs(c118835ih));
                if (!c118835ih.A08.skipReleaseSurfaceBlock) {
                    try {
                        obj.wait(r1.releaseSurfaceBlockTimeoutMS);
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                    }
                }
            }
            C118835ih.A0A(c118835ih, "releaseSurface time: %d", C18N.A1a(AbstractC50863Ofy.A0I(jElapsedRealtime)));
        } else {
            this.A0B.A0T(new RunnableC54790RNi(runnable));
        }
        if (this.A0O.A05) {
            this.A05 = null;
        }
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cqg(C6G2 c6g2) {
        String strA00;
        AudioDeviceInfo[] devices;
        String str;
        Integer num = C0RG.A0X;
        C50918Oh0 c50918Oh0Aqe = this.A0E.Aqe();
        if (c50918Oh0Aqe != null) {
            strA00 = c50918Oh0Aqe.A03.A00();
            C24750yX.A0C(strA00);
        } else {
            strA00 = "";
        }
        c6g2.A02(num, strA00);
        Integer num2 = C0RG.A1K;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (this.A0W.moveFlytrapIPCAudioCall && this.A04 == null) {
            this.A04 = (AudioManager) this.A0J.getSystemService("audio");
        }
        AudioManager audioManager = this.A04;
        if (audioManager != null && (devices = audioManager.getDevices(2)) != null) {
            C09U c09u = new C09U(devices);
            while (c09u.hasNext()) {
                int type = ((AudioDeviceInfo) c09u.next()).getType();
                if (type != 3) {
                    if (type == 4) {
                        str = "WiredHeadphone;";
                    } else if (type == 7) {
                        sbA0k.append("BluetoothSco;");
                    } else if (type == 8) {
                        sbA0k.append("BluetoothA2dp;");
                    } else if (type == 22) {
                        str = "UsbHeadset;";
                    } else if (type == 26) {
                        str = "BleHeadset;";
                    } else if (type == 27) {
                        str = "BleSpeaker;";
                    }
                    sbA0k.append(str);
                } else {
                    sbA0k.append("WiredHeadset;");
                }
            }
        }
        c6g2.A02(num2, C24750yX.A03(sbA0k));
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cqh(C6G2 c6g2) {
        C24750yX.A0G(c6g2, 0);
        c6g2.A02(C0RG.A0U, Aa1().name());
        synchronized (this) {
            c6g2.A02(C0RG.A0o, String.valueOf(this.A0l > 0 ? this.A0m / this.A0l : -1L));
            c6g2.A02(C0RG.A0p, String.valueOf(this.A0l));
        }
        View view = this.A05;
        String string = null;
        if (view != null) {
            ViewParent parent = view.getParent();
            ViewParent viewParent = null;
            while (parent != null && (parent instanceof View)) {
                View view2 = (View) parent;
                if (view2.getVisibility() != 0) {
                    viewParent = parent;
                }
                parent = view2.getParent();
            }
            if (viewParent != null) {
                string = viewParent.toString();
            }
        }
        c6g2.A02(C0RG.A0f, String.valueOf(AnonymousClass001.A1S(string)));
        if (string != null) {
            c6g2.A05("GrootPlayer", "InvisibleParentView", string);
        }
        c6g2.A02(C0RG.A0g, BHL());
        c6g2.A02(C0RG.A0h, this.A05 == null ? "Unknown" : BcQ() ? AbstractC93724aA.A00(276) : "SurfaceView");
        c6g2.A02(C0RG.A0i, String.valueOf(Bbe()));
        c6g2.A05("BlackScreenDuration", "durationMs", String.valueOf(this.A01));
        C118835ih c118835ih = this.A0B;
        List list = c6g2.A02;
        C24750yX.A0G(list, 1);
        R9H r9h = new R9H();
        r9h.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c118835ih.A0R(r9h);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cua(C201019gE c201019gE, String str) {
        C24750yX.A0G(str, 1);
        this.A0B.A0Q(c201019gE, str);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cuc(int i, String str, boolean z) {
        C24750yX.A0G(str, 2);
        this.A0B.A0M(i, str, z);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cud(int i) {
        this.A0B.A0M(i, "", false);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cy5(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        C118835ih c118835ih = this.A0B;
        C118835ih.A0A(c118835ih, "setCustomQuality: %s", str);
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, str, 13);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void Cza(InterfaceC56095Rvk interfaceC56095Rvk) {
        this.A0E = interfaceC56095Rvk;
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D0u(boolean z) {
        C118835ih c118835ih = this.A0B;
        C118835ih.A0A(c118835ih, "liveLatencyMode %d", AnonymousClass001.A1Z(z ? 1 : 0));
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, Boolean.valueOf(z), 22);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D0v(boolean z) {
        C118835ih c118835ih = this.A0B;
        C118835ih.A0A(c118835ih, "should use live low latency optimization %d", AnonymousClass001.A1Z(z ? 1 : 0));
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, Boolean.valueOf(z), 30);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D16(boolean z) {
        C118835ih c118835ih = this.A0B;
        Boolean boolValueOf = Boolean.valueOf(z);
        C118835ih.A0A(c118835ih, "setLooping: %s", boolValueOf);
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, boolValueOf, 19);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D2z(float f) {
        this.A0B.A0L(f);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D39(String str) {
        this.A0F = str;
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D3v(int i) {
        if (i >= 0) {
            C118835ih c118835ih = this.A0B;
            C118835ih.A0A(c118835ih, "setRelativePosition: relativePositionMs: %d", Integer.valueOf(i));
            C118835ih.A02(c118835ih.A0F.obtainMessage(18, i, 0), c118835ih);
        }
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D4m(C50914Ogu c50914Ogu) {
        this.A0B.A0P(c50914Ogu);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D4s(QXJ qxj) {
        this.A0C = qxj;
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D55() {
        this.A0H = true;
    }

    @Override // p000X.InterfaceC55869RrO
    public void D56(Surface surface) {
        this.A0B.A0O(surface);
    }

    @Override // p000X.InterfaceC55869RrO
    public void D6O(int i, int i2) {
        C118835ih c118835ih = this.A0B;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        C118835ih.A0A(c118835ih, "setVideoOutputResolution width=%d height=%d", numValueOf, numValueOf2);
        AbstractC50863Ofy.A1I(c118835ih.A0F, c118835ih, new Object[]{numValueOf, numValueOf2}, 43);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D6P(C132016Je c132016Je) throws JSONException {
        C133586Pj c133586PjA0H;
        this.A0D = c132016Je;
        String str = c132016Je.A0R.A0K;
        this.A0n = new C50993OiD(this.A0h, this, this.A0P, this.A0i, str, this.A0W.cleanUpHeartbeatMessagesIfNotPlaying);
        this.A0I = new C50994OiE();
        AnonymousClass890 anonymousClass890 = this.A0O;
        if (anonymousClass890.A03 && str != null && (c133586PjA0H = this.A0B.A0H(c132016Je, this.A0E.BXk())) != null) {
            this.A0E.A9M(c133586PjA0H);
            C50993OiD c50993OiD = this.A0n;
            if (c50993OiD != null) {
                C50993OiD.A00(c50993OiD, new RRW(c50993OiD, c133586PjA0H));
            }
        }
        this.A0U.BiR(A00(this), "groot_set_video_params");
        this.A0B.A0S(c132016Je);
        C50984Oi4 c50984Oi4 = this.A09;
        if (c50984Oi4 != null) {
            c50984Oi4.A05.set(c132016Je.A02);
        }
        C50918Oh0 c50918Oh0Aqe = this.A0E.Aqe();
        if (c50918Oh0Aqe != null) {
            c50918Oh0Aqe.A01 = A00(this);
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C82N c82n = c132016Je.A0N;
        if (c82n != null && anonymousClass890.A00) {
            mapA0w.putAll(c82n.A00());
        }
        if (anonymousClass890.A01) {
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.put("gp_isSwitchToWarmupInGroot", Boolean.valueOf(anonymousClass890.A03));
            mapA0w2.put("gp_useBlackscreenDetector", Boolean.valueOf(anonymousClass890.A06));
            mapA0w2.put("gp_startHeartbeatAfterVideoComplete", false);
            mapA0w2.put("gp_notifyVideoSizeChangedOnUIThread", Boolean.valueOf(anonymousClass890.A04));
            mapA0w2.put("gp_resetPlayerViewOnReleasingSurface", Boolean.valueOf(anonymousClass890.A05));
            mapA0w2.put("gp_addTransparentViewOverPlayerView", false);
            mapA0w.putAll(mapA0w2);
        }
        if (anonymousClass890.A02) {
            C50968Oho c50968OhoAfk = this.A0E.Afk();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            mapA0w3.put("sc_releaseSurfaceAsync", Boolean.valueOf(c50968OhoAfk.A0e));
            mapA0w3.put("sc_allowSurfaceControlGlobalLayoutListener", Boolean.valueOf(c50968OhoAfk.A08));
            mapA0w3.put("sc_asyncReleaseSurfaceOnMainThread", Boolean.valueOf(c50968OhoAfk.A0A));
            mapA0w3.put("sc_releaseOldSurfaceOnSurfaceCreate", Boolean.valueOf(c50968OhoAfk.A0S));
            mapA0w3.put("sc_destroySurfaceOnGrootPlayerDetach", Boolean.valueOf(c50968OhoAfk.A0C));
            mapA0w3.put("sc_destroySurfaceOnGrootPlayerRelease", Boolean.valueOf(c50968OhoAfk.A0D));
            mapA0w3.put("sc_enableVideoEffectsGrootSurfaceViewSupport", Boolean.valueOf(c50968OhoAfk.A0K));
            mapA0w3.put("sc_tryReusingSurface", Boolean.valueOf(c50968OhoAfk.A0Y));
            mapA0w3.put("sc_saveForReuseOnDestroy", Boolean.valueOf(c50968OhoAfk.A0W));
            mapA0w3.put("sc_releaseSurfaceIfNotReuse", Boolean.valueOf(c50968OhoAfk.A0T));
            mapA0w3.put("sc_resetSaveForReuseOnDestroy", Boolean.valueOf(c50968OhoAfk.A0V));
            mapA0w3.put("sc_forceViewZOrderOnTop", Boolean.valueOf(c50968OhoAfk.A0L));
            mapA0w3.put("sc_safeSurfaceViewAndroidR", false);
            mapA0w3.put("sc_scaleType", Integer.valueOf(C18P.A03(c50968OhoAfk.A05)));
            mapA0w3.put("sc_ignoreInvalidStateExceptionInSafeTransaction", Boolean.valueOf(c50968OhoAfk.A0O));
            mapA0w3.put("sc_ignoreAllExceptionsInSafeTransaction", Boolean.valueOf(c50968OhoAfk.A0N));
            mapA0w3.put("sc_reparentOnSurfaceChange", Boolean.valueOf(c50968OhoAfk.A0U));
            mapA0w3.put("sc_allowPlayerReuse", Boolean.valueOf(c50968OhoAfk.A07));
            mapA0w3.put("sc_playerReuseTTL", Long.valueOf(c50968OhoAfk.A02));
            mapA0w3.put("sc_useDummyResue", false);
            mapA0w3.put("sc_useReusePool", Boolean.valueOf(c50968OhoAfk.A0c));
            mapA0w3.put("sc_enableCropToFitOnSurfaceView", Boolean.valueOf(c50968OhoAfk.A0E));
            mapA0w3.put("sc_usePlayerViewContainerSizeInReparent", Boolean.valueOf(c50968OhoAfk.A0b));
            mapA0w3.put("sc_recreateSurfaceWhenInvalid", Boolean.valueOf(c50968OhoAfk.A0P));
            mapA0w3.put("sc_enableGLSurfaceView", false);
            mapA0w3.put("sc_enableGLSurfaceViewOnUnknownRenderer", Boolean.valueOf(c50968OhoAfk.A0G));
            mapA0w3.put("sc_glSurfaceViewBlocklist", c50968OhoAfk.A06);
            mapA0w3.put("sc_glSurfaceViewDisableDepthBuffer", Boolean.valueOf(c50968OhoAfk.A0M));
            mapA0w3.put("sc_enableLanczosFilterInGLSurfaceView", Boolean.valueOf(c50968OhoAfk.A0H));
            mapA0w3.put("sc_lanczosMinUpscaleFactor", Double.valueOf(c50968OhoAfk.A00));
            mapA0w3.put("sc_enableOpenGLDebugForGLSurfaceView", Boolean.valueOf(c50968OhoAfk.A0I));
            mapA0w3.put("sc_enableGLSurfaceViewDirtyRenderMode", Boolean.valueOf(c50968OhoAfk.A0F));
            mapA0w3.put("sc_skipReparentForSameSurfaceControls", Boolean.valueOf(c50968OhoAfk.A0X));
            mapA0w3.put("sc_cropAfterSetBufferSize", false);
            mapA0w3.put("sc_useLayoutParamsForReparent", Boolean.valueOf(c50968OhoAfk.A0Z));
            mapA0w3.put("sc_recycleSurfaceView", Boolean.valueOf(c50968OhoAfk.A0Q));
            mapA0w3.put("sc_cleanGrootControlSurfaceViewListenerAggressively", Boolean.valueOf(c50968OhoAfk.A0B));
            mapA0w3.put("sc_applyDesiredHdrSdrRatio", false);
            mapA0w3.put("sc_desiredHdrSdrRatio", Float.valueOf(1.5f));
            mapA0w3.put("sc_releaseListenerOnReuseTextureView", Boolean.valueOf(c50968OhoAfk.A0R));
            mapA0w3.put("use_opaque_pixel_format", Boolean.valueOf(c50968OhoAfk.A0a));
            mapA0w3.put("lifecycle_strategy", Integer.valueOf(c50968OhoAfk.A01));
            mapA0w3.put("enable_release_on_post_frame", -1L);
            mapA0w3.put("viewTreeObserverLeakFix", Boolean.valueOf(c50968OhoAfk.A0d));
            mapA0w3.put("sc_enableSurfaceViewTransparencyFix", Boolean.valueOf(c50968OhoAfk.A0J));
            mapA0w.putAll(mapA0w3);
        }
        if (mapA0w.isEmpty()) {
            return;
        }
        P5C p5c = this.A0S;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            try {
                jSONObjectA15.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
            } catch (JSONException unused) {
            }
        }
        String strA03 = C24750yX.A03(jSONObjectA15);
        C6Jh c6Jh = new C6Jh();
        c6Jh.A07("player_config", strA03);
        p5c.A01(c6Jh);
    }

    @Override // p000X.InterfaceC22337Ajy
    public void D6m(String str, float f) {
        C50984Oi4 c50984Oi4;
        C24750yX.A0G(str, 1);
        if (f <= 0.0f) {
            C50984Oi4 c50984Oi42 = this.A09;
            if (c50984Oi42 != null) {
                c50984Oi42.A00();
            }
            f = 0.0f;
        } else if (this.A0a.get() && (c50984Oi4 = this.A09) != null) {
            c50984Oi4.A01();
        }
        this.A0f.set(Float.valueOf(f));
        this.A0B.A0V(str, f);
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean DLW() {
        return this.A0B.A0Z();
    }

    @Override // p000X.InterfaceC22337Ajy
    public boolean isPlaying() {
        return this.A0B.A0X();
    }

    @Override // p000X.InterfaceC22337Ajy
    public void release() {
        C131986Jb c131986Jb;
        String str;
        C131986Jb c131986Jb2;
        String str2;
        C53680QWn c53680QWnB6K = this.A0E.B6K();
        boolean z = c53680QWnB6K.A01;
        R9J r9j = null;
        Object objBHI = z ? this.A0E.BHI() : null;
        R9I r9i = objBHI instanceof R9I ? (R9I) objBHI : null;
        if (Build.VERSION.SDK_INT >= 29 && (objBHI instanceof R9J)) {
            r9j = (R9J) objBHI;
        }
        C50990OiA c50990OiA = this.A07;
        if (c50990OiA != null) {
            c50990OiA.A00();
        }
        C50993OiD c50993OiD = this.A0n;
        if (c50993OiD != null) {
            c50993OiD.A01("release");
            AbstractC103564sq.A02("GrootPlayerLogger", "PlayerId %d disableHeartbeat for vid %s ", AbstractC50864Ofz.A0s(c50993OiD.A01), c50993OiD.A04);
            c50993OiD.A05.set(true);
        }
        HeroPlayerSetting heroPlayerSetting = this.A0W;
        if (heroPlayerSetting.cancelPrefetchOnPlayerRelease) {
            C118835ih c118835ih = this.A0B;
            C132016Je c132016Je = c118835ih.A0H.A07;
            if (c132016Je != null && (c131986Jb2 = c132016Je.A0R) != null && (str2 = c131986Jb2.A0K) != null) {
                c118835ih.A06.A00().A0K(str2, "CANCELED_ON_PLAYER_RELEASE", true);
            }
        }
        C118835ih c118835ih2 = this.A0B;
        if (c118835ih2.A0X() || this.A0a.get()) {
            AbstractC103564sq.A02("GrootPlayer", "Calling release while state is playing", new Object[0]);
            this.A0P.Bh0();
        }
        InterfaceC56079RvU interfaceC56079RvU = this.A0M;
        if (interfaceC56079RvU != null) {
            interfaceC56079RvU.DGQ();
        }
        if (z) {
            C50950OhW c50950OhW = c118835ih2.A0H;
            C132016Je c132016Je2 = c50950OhW.A07;
            if (c132016Je2 != null && (c131986Jb = c132016Je2.A0R) != null && (str = c131986Jb.A0K) != null) {
                String strA01 = C116605dw.A01(c132016Je2, heroPlayerSetting);
                C24750yX.A0C(strA01);
                long j = c118835ih2.A0W;
                C131986Jb c131986Jb3 = c132016Je2.A0R;
                C133586Pj c133586Pj = new C133586Pj(null, r9j, strA01, str, c131986Jb3.A0C, c131986Jb3.A0D, c132016Je2.A0X, c132016Je2.A0a, (int) c118835ih2.A0E(), j, c53680QWnB6K.A00, c131986Jb3.A0Q, C18O.A1W(c131986Jb3.A08, EnumC131996Jc.DASH_LIVE), c132016Je2.A1C);
                c133586Pj.A00 = r9i;
                c133586Pj.A01 = c53680QWnB6K.A02;
                C118835ih.A0A(c118835ih2, "moveToWarmupPool", new Object[0]);
                AbstractC50863Ofy.A1I(c118835ih2.A0F, c118835ih2, c133586Pj, 38);
                synchronized (c118835ih2.A0L) {
                    C50914Ogu c50914Ogu = c118835ih2.A02;
                    if (c50914Ogu != null) {
                        long jA0E = c118835ih2.A0E();
                        C132016Je c132016Je3 = c50950OhW.A07;
                        c50914Ogu.A0J(jA0E, null, c132016Je3 != null ? c132016Je3.A0Z : null);
                    }
                }
            }
        } else {
            c118835ih2.A0K();
        }
        A05(this, true);
        this.A0b.set(false);
        this.A0f.set(AbstractC22355AkG.A0o());
        C50984Oi4 c50984Oi4 = this.A09;
        if (c50984Oi4 != null) {
            c50984Oi4.A05.set(1);
            c50984Oi4.A00();
        }
        AFs();
        this.A0E.COs();
    }
}
